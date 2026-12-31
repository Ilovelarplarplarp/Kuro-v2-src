package kuro.neo.pathing.coarse;

import it.unimi.dsi.fastutil.longs.Long2ObjectLinkedOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectBidirectionalIterator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kuro.neo.pathing.actions.CoarseEdge;
import kuro.neo.pathing.actions.CoarseMoveRates;
import kuro.neo.pathing.actions.MotionTemplate;
import kuro.neo.pathing.actions.families.DiveMovement;
import kuro.neo.pathing.core.CellBox;
import kuro.neo.pathing.core.MovementId;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.world.CoarseVoxelView;
import kuro.neo.pathing.world.Medium;
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class CoarseEdgeCache {
   @NotNull
   public static final CoarseEdgeCache.Companion REF = new CoarseEdgeCache.Companion();
   @NotNull
   public final CoarseVoxelView ref;
   @NotNull
   public final SimpleMoveLibrary refAlt;
   @NotNull
   public final Long2ObjectLinkedOpenHashMap<List<CoarseEdge>> long2ObjectLinkedOpenHashMap;
   @NotNull
   public final LongOpenHashSet longOpenHashSet;
   @NotNull
   public final LongOpenHashSet longOpenHashSetAlt;
   @NotNull
   public final StanceMemo refNext;
   @NotNull
   public final EdgeStamper refMain;
   @NotNull
   public final CoarseEdgeCache.RowCache refSub;
   @NotNull
   public final CoarseEdgeCache.RowCache refExtra;
   @NotNull
   public final long[] longValArray;
   @NotNull
   public final long[] longValArrayAlt;
   @NotNull
   public List<MotionTemplate> list;
   @NotNull
   public List<MotionTemplate> listAlt;
   @NotNull
   public final Long2ObjectOpenHashMap<CoarseEdgeCache.StanceEdges> long2ObjectOpenHashMap;
   @NotNull
   public final Long2ObjectOpenHashMap<CoarseEdgeCache.StanceEdges> long2ObjectOpenHashMapAlt;
   @NotNull
   public final BouncePads refCore;
   @Nullable
   public final BounceChains refAux;
   @Nullable
   public final FallEdges ref_8;
   @Nullable
   public WaterShafts ref_9;
   public long longVal;
   public long longValAlt;
   public static final int COUNT = 1024;
   @NotNull
   public static final Set<MovementId> SET;
   @NotNull
   public static final int[] COUNTARRAY = new int[0];

   public CoarseEdgeCache(@NotNull CoarseVoxelView arg, @NotNull SimpleMoveLibrary arg2, @NotNull List<Stance> list) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(list, "");
      this.ref = arg;
      this.refAlt = arg2;
      this.long2ObjectLinkedOpenHashMap = new Long2ObjectLinkedOpenHashMap();
      this.longOpenHashSet = new LongOpenHashSet();
      this.longOpenHashSetAlt = new LongOpenHashSet();
      this.refNext = new StanceMemo(this.ref, this.refAlt, list);
      this.refMain = new EdgeStamper(this.ref, this.refAlt, this.refNext);
      this.refSub = new CoarseEdgeCache.RowCache((a, b, c) -> this.refMain.computeAlt(a, b, c));
      this.refExtra = new CoarseEdgeCache.RowCache((a, b, c) -> this.compute(a, b, c));
      this.longValArray = new long[this.refAlt.getListNext().size() * 4];
      this.longValArrayAlt = new long[this.refAlt.getListNext().size() + 63 >>> 6];
      Iterable items = this.refAlt.getListNext();
      CoarseEdgeCache coarseEdgeCache = this;
      boolean flag = false;
      Iterable items2 = items;
      ArrayList list2 = new ArrayList();
      boolean flag2 = false;

      for (Object obj : items2) {
         MotionTemplate motionTemplate = (MotionTemplate)obj;
         boolean flag3 = false;
         if (MovementId.matches(motionTemplate.getText(), MovementId.REF.getTextMain())) {
            list2.add(obj);
         }
      }

      coarseEdgeCache.list = list2;
      items = this.refAlt.getListNext();
      coarseEdgeCache = this;
      flag = false;
      items2 = items;
      list2 = new ArrayList();
      flag2 = false;

      for (Object obj2 : items2) {
         MotionTemplate motionTemplate2 = (MotionTemplate)obj2;
         boolean flag4 = false;
         if (MovementId.matches(motionTemplate2.getText(), MovementId.REF.getTextAlt())) {
            list2.add(obj2);
         }
      }

      coarseEdgeCache.listAlt = list2;
      this.long2ObjectOpenHashMap = new Long2ObjectOpenHashMap();
      this.long2ObjectOpenHashMapAlt = new Long2ObjectOpenHashMap();
      this.refCore = new BouncePads(this.ref, this.refAlt.getMain());
      this.refAux = this.list.isEmpty()
         ? null
         : new BounceChains(this.ref, this.refNext, this.refCore, this.refAlt.getAlt().get().getIntAlt(), this.refAlt.getAlt().get().checkExt());
      this.ref_8 = this.refAlt.check() ? new FallEdges(this.ref, this.refAlt, this.refNext) : null;
      Iterable items3 = this.refAlt.getListNext();
      coarseEdgeCache = this;
      boolean flag5 = false;
      Iterator iter = items3.iterator();

      Object obj3;
      while (true) {
         if (!iter.hasNext()) {
            obj3 = null;
            break;
         }

         Object obj4 = iter.next();
         MotionTemplate motionTemplate3 = (MotionTemplate)obj4;
         boolean flag6 = false;
         if (MovementId.matches(motionTemplate3.getText(), MovementId.REF.getTextAlt()) && motionTemplate3.getInt() == 0 && motionTemplate3.getIntNext() == -1 && motionTemplate3.getIntAlt() == 0) {
            obj3 = obj4;
            break;
         }
      }

      CoarseEdgeCache coarseEdgeCache2 = coarseEdgeCache;
      MotionTemplate motionTemplate4 = (MotionTemplate)obj3;
      WaterShafts waterShafts;
      if (motionTemplate4 != null) {
         MotionTemplate motionTemplate5 = motionTemplate4;
         coarseEdgeCache = coarseEdgeCache;
         boolean flag7 = false;
         waterShafts = new WaterShafts(this.ref, this.refNext, motionTemplate5.getDouble());
         coarseEdgeCache2 = coarseEdgeCache;
      } else {
         waterShafts = null;
      }

      coarseEdgeCache2.ref_9 = waterShafts;
   }

   public CoarseEdgeCache(CoarseVoxelView arg, SimpleMoveLibrary arg2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
      this(arg, arg2, ((i & 4) != 0 ? CollectionsKt.emptyList() : list));
   }

   public final long getLongAlt() {
      return this.longVal;
   }

   public final long getLong() {
      return this.longValAlt;
   }

   public final boolean matchesAlt(@NotNull Stance arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return this.refNext.matches(arg);
   }

   public final double computeDouble(int i, int j, int k) {
      return CoarseMoveRates.REF.computeDouble(this.ref.computeNext(i, j - 1, k).getDoubleNext());
   }

   @NotNull
   public final List<CoarseEdge> computeList(long l) {
      long longVal2 = PackedStance.REF.computeLong(l);
      List list2 = (List)this.long2ObjectLinkedOpenHashMap.get(longVal2);
      if (list2 == null) {
         CoarseEdgeCache coarseEdgeCache = this;
         boolean flag = false;
         Stance stance = PackedStance.REF.compute(longVal2);
         coarseEdgeCache.apply(longVal2, stance);
         if (!coarseEdgeCache.refNext.matches(stance)) {
            list2 = coarseEdgeCache.ref_9 != null && DiveMovement.REF.matchesMain(coarseEdgeCache.ref, stance.getIntExtra(), stance.getIntSub(), stance.getInt())
               ? coarseEdgeCache.computeList(coarseEdgeCache.ref_9, stance)
               : CollectionsKt.emptyList();
         } else {
            double dVal = coarseEdgeCache.computeDouble(stance.getIntExtra(), stance.getIntSub(), stance.getInt());
            List list3 = coarseEdgeCache.computeList(stance);
            boolean flag2 = false;
            if (dVal == 1.0) {
               list2 = list3;
            } else {
               Iterable items = list3;
               boolean flag3 = false;
               Iterable items2 = items;
               ArrayList list4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
               boolean flag4 = false;

               for (Object obj : items2) {
                  CoarseEdge coarseEdge = (CoarseEdge)obj;
                  ArrayList list5 = list4;
                  boolean flag5 = false;
                  list5.add(CoarseEdge.compute(coarseEdge, 0, null, null, null, coarseEdge.getDoubleAlt() * dVal, null, null, null, false, null, null, 2031, null));
               }

               list2 = list4;
            }

            label98: {
               List list6 = list2;
               FallEdges fallEdges = coarseEdgeCache.ref_8;
               FallEdge[] fallEdgeArr = fallEdges != null ? fallEdges.compute(stance) : null;
               if (fallEdges != null) {
                  FallEdge[] fallEdgeArr2 = fallEdgeArr;
                  if (fallEdgeArr2 != null && fallEdgeArr2.length != 0) {
                     Collection coll = list6;
                     fallEdgeArr2 = fallEdgeArr;
                     Collection coll2 = coll;
                     boolean flag6 = false;
                     FallEdge[] fallEdgeArr3 = fallEdgeArr2;
                     ArrayList list7 = new ArrayList(fallEdgeArr2.length);
                     boolean flag7 = false;
                     int num = 0;

                     for (int num2 = fallEdgeArr3.length; num < num2; num++) {
                        FallEdge fallEdge = fallEdgeArr3[num];
                        FallEdge fallEdge2 = fallEdge;
                        ArrayList list8 = list7;
                        boolean flag8 = false;
                        list8.add(fallEdges.compute(stance, fallEdge2));
                     }

                     list2 = CollectionsKt.plus(coll2, list7);
                     break label98;
                  }
               }

               list2 = list6;
            }

            List list9 = list2;
            list2 = coarseEdgeCache.ref_9 != null ? coarseEdgeCache.ref_9.computeList(stance) : null;
            if (list2 == null) {
               list2 = CollectionsKt.emptyList();
            }

            List list10 = list2;
            if (coarseEdgeCache.refAux != null) {
               BounceChains bounceChains = coarseEdgeCache.refAux;
               boolean flag9 = false;
               Iterable items3 = bounceChains.computeListAlt(stance);
               boolean flag10 = false;
               Iterable items4 = items3;
               ArrayList list11 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items3, 10));
               boolean flag11 = false;

               for (Object obj2 : items4) {
                  ChainEdge chainEdge = (ChainEdge)obj2;
                  ArrayList list12 = list11;
                  boolean flag12 = false;
                  list12.add(bounceChains.compute(stance, chainEdge));
               }

               list2 = list11;
            } else {
               list2 = null;
            }

            if (list2 == null) {
               list2 = CollectionsKt.emptyList();
            }

            List list13 = list2;
            list2 = list10.isEmpty() && list13.isEmpty() ? list9 : CollectionsKt.plus(CollectionsKt.plus(list9, list10), list13);
         }

         List list14 = list2;
         if (coarseEdgeCache.long2ObjectLinkedOpenHashMap.size() >= 1024) {
            coarseEdgeCache.long2ObjectLinkedOpenHashMap.removeFirst();
         }

         coarseEdgeCache.long2ObjectLinkedOpenHashMap.put(longVal2, list14);
         list2 = list14;
      }

      return list2;
   }

   @NotNull
   public final List<CoarseEdge> computeListNext(@NotNull Stance arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return this.computeList(REF.computeLong(arg));
   }

   public final List<CoarseEdge> computeList(WaterShafts arg, Stance arg2) {
      Collection coll = arg.computeListAlt(arg2);
      Iterable items = this.listAlt;
      Collection coll2 = coll;
      boolean flag = false;
      Iterable items2 = items;
      ArrayList list2 = new ArrayList();
      boolean flag2 = false;
      Iterable items3 = items2;
      boolean flag3 = false;

      for (Object obj : items3) {
         Object obj2 = obj;
         boolean flag4 = false;
         MotionTemplate motionTemplate = (MotionTemplate)obj2;
         boolean flag5 = false;
         CoarseEdge coarseEdge = motionTemplate.computeAlt(this.ref, arg2);
         CoarseEdge coarseEdge2;
         if (coarseEdge != null) {
            CoarseEdge coarseEdge3 = coarseEdge;
            CoarseEdge coarseEdge4 = coarseEdge3;
            boolean flag6 = false;
            coarseEdge2 = this.refNext.matches(coarseEdge4.getCore()) ? coarseEdge3 : null;
         } else {
            coarseEdge2 = null;
         }

         if (coarseEdge2 != null) {
            CoarseEdge coarseEdge5 = coarseEdge2;
            boolean flag7 = false;
            list2.add(coarseEdge5);
         }
      }

      return CollectionsKt.plus(coll2, list2);
   }

   @Nullable
   public final List<CoarseEdge> computeListAlt(@NotNull Stance arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return (List<CoarseEdge>)this.long2ObjectLinkedOpenHashMap.get(REF.computeLong(arg));
   }

   public final void apply(long l, @Nullable PendingFilter arg, @NotNull EdgeVisitor arg2) {
      Intrinsics.checkNotNullParameter(arg2, "");
      long longVal2 = PackedStance.REF.computeLong(l);
      Stance stance = PackedStance.REF.compute(longVal2);
      this.apply(longVal2, stance);
      if (this.refNext.matches(stance)) {
         RowEdges rowEdges = this.compute(this.refSub, stance.getIntExtra() >> 6, stance.getIntSub(), stance.getInt());
         int num = stance.getIntExtra() & 63;
         int num2 = rowEdges.computeInt(num);
         if (num2 >= 0) {
            int num3 = 0;

            for (int num4 = rowEdges.getInt(); num3 < num4; num3++) {
               int num5 = rowEdges.computeIntMain(num3);
               if (rowEdges.matchesMain(num5, num2)) {
                  if (arg != null && !arg.wanted(this.refAlt.getListNext().get(rowEdges.computeIntSub(num5)))) {
                     continue;
                  }

                  this.apply(rowEdges, num5, num, stance);
               }

               if (rowEdges.matches(num5, num2)) {
                  this.apply(rowEdges, num5, num, num2, arg2, stance);
               }
            }
         }

         if (this.matches(stance)) {
            CoarseEdgeCache coarseEdgeCache = this;
            CoarseEdgeCache.StanceEdges stanceEdges = (CoarseEdgeCache.StanceEdges)this.long2ObjectOpenHashMap.get(longVal2);
            if (stanceEdges == null) {
               CoarseEdgeCache.StanceEdges stanceEdges2 = this.compute(stance);
               CoarseEdgeCache.StanceEdges stanceEdges3 = stanceEdges2;
               CoarseEdgeCache coarseEdgeCache2 = this;
               boolean flag = false;
               this.long2ObjectOpenHashMap.put(longVal2, stanceEdges3);
               coarseEdgeCache = coarseEdgeCache2;
               stanceEdges = stanceEdges2;
            }

            coarseEdgeCache.apply(stanceEdges, arg2);
         }
      }
   }

   public static void apply(CoarseEdgeCache arg, long l, PendingFilter arg2, EdgeVisitor arg3, int i, Object object) {
      if ((i & 2) != 0) {
         arg2 = null;
      }

      arg.apply(l, arg2, arg3);
   }

   public final void apply(long l, int i, @NotNull EdgeVisitor arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      Stance stance = PackedStance.REF.compute(PackedStance.REF.computeLong(l));
      RowEdges rowEdges = this.compute(this.refSub, stance.getIntExtra() >> 6, stance.getIntSub(), stance.getInt());
      int num = stance.getIntExtra() & 63;
      int num2 = rowEdges.computeInt(num);
      if (num2 >= 0) {
         int num3 = rowEdges.computeInt(i, this.refAlt.getNext().getSub());
         if (num3 >= 0) {
            if (rowEdges.matchesMain(num3, num2)) {
               this.apply(rowEdges, num3, num, stance);
            }

            if (rowEdges.matches(num3, num2)) {
               this.apply(rowEdges, num3, num, num2, arg, stance);
            }
         }
      }
   }

   public final void apply(int i, int j, int k, long l, @NotNull Function1<? super Integer, Unit> function1) {
      Intrinsics.checkNotNullParameter(function1, "");
      this.refMain.updateNext();
      long longVal2 = this.refMain.computeLongAlt(i, j, k) & l;

      while (longVal2 != 0L) {
         int num = (i << 6) + Long.numberOfTrailingZeros(longVal2);
         longVal2 &= longVal2 - 1L;
         if (this.refNext.matches(new Stance(num, j, k))) {
            function1.invoke(num);
         }
      }
   }

   public final void apply(long l, @NotNull EdgeVisitor arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      long longVal2 = PackedStance.REF.computeLong(l);
      Stance stance = PackedStance.REF.compute(longVal2);
      RowEdges rowEdges = this.refSub.compute(stance.getIntExtra() >> 6, stance.getIntSub(), stance.getInt());
      if (rowEdges != null) {
         RowEdges rowEdges2 = rowEdges;
         int num = stance.getIntExtra() & 63;
         int num2 = rowEdges2.computeInt(num);
         if (num2 >= 0) {
            int num3 = 0;

            for (int num4 = rowEdges2.getInt(); num3 < num4; num3++) {
               if (rowEdges2.matches(num3, num2)) {
                  this.apply(rowEdges2, num3, num, num2, arg, stance);
               }
            }
         }

         CoarseEdgeCache.StanceEdges stanceEdges = (CoarseEdgeCache.StanceEdges)this.long2ObjectOpenHashMap.get(longVal2);
         if (stanceEdges != null) {
            CoarseEdgeCache.StanceEdges stanceEdges2 = stanceEdges;
            boolean flag = false;
            this.apply(stanceEdges2, arg);
         }
      }
   }

   public final void applyAlt(long l, @Nullable PendingFilter arg, @NotNull EdgeVisitor arg2) {
      Intrinsics.checkNotNullParameter(arg2, "");
      Stance stance = PackedStance.REF.compute(l);
      if (this.refNext.matches(stance)) {
         RowEdges rowEdges = this.compute(this.refExtra, stance.getIntExtra() >> 6, stance.getIntSub(), stance.getInt());
         int num = stance.getIntExtra() & 63;
         int num2 = rowEdges.computeInt(num);
         if (num2 >= 0) {
            int num3 = 0;

            for (int num4 = rowEdges.getInt(); num3 < num4; num3++) {
               if (rowEdges.matchesMain(num3, num2)) {
                  if (arg != null && !arg.wanted(this.refAlt.getListNext().get(rowEdges.computeIntSub(num3)))) {
                     continue;
                  }

                  this.applyAlt(rowEdges, num3, num, stance);
               }

               if (rowEdges.matches(num3, num2)) {
                  apply(this, rowEdges, num3, num, num2, arg2, null, 32, null);
               }
            }
         }

         long longVal2 = PackedStance.REF.computeLong(l);
         if (this.matches(stance)) {
            CoarseEdgeCache coarseEdgeCache = this;
            CoarseEdgeCache.StanceEdges stanceEdges = (CoarseEdgeCache.StanceEdges)this.long2ObjectOpenHashMapAlt.get(longVal2);
            if (stanceEdges == null) {
               CoarseEdgeCache.StanceEdges stanceEdges2 = this.computeAlt(stance);
               CoarseEdgeCache.StanceEdges stanceEdges3 = stanceEdges2;
               CoarseEdgeCache coarseEdgeCache2 = this;
               boolean flag = false;
               this.long2ObjectOpenHashMapAlt.put(longVal2, stanceEdges3);
               coarseEdgeCache = coarseEdgeCache2;
               stanceEdges = stanceEdges2;
            }

            coarseEdgeCache.apply(stanceEdges, arg2);
         }
      }
   }

   public static void applyAlt(CoarseEdgeCache arg, long l, PendingFilter arg2, EdgeVisitor arg3, int i, Object object) {
      if ((i & 2) != 0) {
         arg2 = null;
      }

      arg.applyAlt(l, arg2, arg3);
   }

   public final void apply(long l, @NotNull FallVisitor arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      if (this.ref_8 != null) {
         FallEdges fallEdges = this.ref_8;
         Stance stance = PackedStance.REF.compute(l);
         if (this.refNext.matches(stance)) {
            FallEdge[] fallEdgeArr = fallEdges.compute(stance);
            int num = 0;

            for (int num2 = fallEdgeArr.length; num < num2; num++) {
               FallEdge fallEdge = fallEdgeArr[num];
               arg.visit(stance, fallEdge);
            }
         }
      }
   }

   public final void applyAlt(long l, @NotNull FallVisitor arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      if (this.ref_8 != null) {
         FallEdges fallEdges = this.ref_8;
         Stance stance = PackedStance.REF.compute(l);
         boolean flag = this.ref.compute(stance.getIntExtra(), stance.getIntSub(), stance.getInt()) == Medium.tB;
         if (flag == (PackedStance.REF.computeAlt(l) == SpeedClass.REFAlt)) {
            FallArrival[] fallArrivalArr = fallEdges.computeNext(stance);
            int num = 0;

            for (int num2 = fallArrivalArr.length; num < num2; num++) {
               FallArrival fallArrival = fallArrivalArr[num];
               arg.visit(fallArrival.get(), fallArrival.getAlt());
            }
         }
      }
   }

   public final void applyAlt(long l, @NotNull ChainVisitor arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      if (this.refAux != null) {
         BounceChains bounceChains = this.refAux;
         Stance stance = PackedStance.REF.compute(l);
         if (this.refNext.matches(stance)) {
            for (ChainEdge chainEdge : bounceChains.computeListAlt(stance)) {
               arg.visit(stance, chainEdge);
            }
         }
      }
   }

   public final void apply(long l, @NotNull ChainVisitor arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      if (this.refAux != null) {
         BounceChains bounceChains = this.refAux;
         Stance stance = PackedStance.REF.compute(l);
         if (this.refNext.matches(stance)) {
            for (ChainArrival chainArrival : bounceChains.computeList(stance)) {
               arg.visit(chainArrival.getAlt(), chainArrival.get());
            }
         }
      }
   }

   public final void apply(long l, @NotNull ShaftVisitor arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      if (this.ref_9 != null) {
         WaterShafts waterShafts = this.ref_9;
         Stance stance = PackedStance.REF.compute(l);
         if (this.refNext.matches(stance)) {
            waterShafts.apply(stance, arg);
         }
      }
   }

   @NotNull
   public final List<CellBox> computeListAlt(@NotNull List<CellBox> list) {
      Intrinsics.checkNotNullParameter(list, "");
      List list2;
      if (this.ref_9 == null) {
         list2 = CollectionsKt.emptyList();
      } else {
         Iterable items = list;
         WaterShafts.Companion companion = WaterShafts.REF;
         boolean flag = false;
         Iterable items2 = items;
         ArrayList list3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
         boolean flag2 = false;

         for (Object obj : items2) {
            CellBox cellBox = (CellBox)obj;
            ArrayList list4 = list3;
            boolean flag3 = false;
            list4.add(companion.compute(cellBox));
         }

         list2 = list3;
      }

      return list2;
   }

   public final boolean matches(@NotNull List<CellBox> list, long l) {
      Intrinsics.checkNotNullParameter(list, "");
      return this.ref_8 != null ? this.ref_8.matches(list, l) : false;
   }

   @NotNull
   public final List<CellBox> computeListNext(@NotNull List<CellBox> list) {
      Intrinsics.checkNotNullParameter(list, "");
      List list2;
      if (this.ref_8 != null) {
         FallEdges fallEdges = this.ref_8;
         boolean flag = false;
         Iterable items = list;
         boolean flag2 = false;
         Iterable items2 = items;
         ArrayList list3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
         boolean flag3 = false;

         for (Object obj : items2) {
            CellBox cellBox = (CellBox)obj;
            ArrayList list4 = list3;
            boolean flag4 = false;
            list4.add(fallEdges.compute(cellBox));
         }

         list2 = list3;
      } else {
         list2 = null;
      }

      if (list2 == null) {
         list2 = CollectionsKt.emptyList();
      }

      return list2;
   }

   public final boolean matchesAlt(@NotNull List<CellBox> list, long l) {
      Intrinsics.checkNotNullParameter(list, "");
      return this.refAux != null ? this.refAux.matches(list, l) : false;
   }

   @NotNull
   public final List<CellBox> computeList(@NotNull List<CellBox> list) {
      Intrinsics.checkNotNullParameter(list, "");
      List list2;
      if (this.refAux != null) {
         BounceChains bounceChains = this.refAux;
         boolean flag = false;
         Iterable items = list;
         boolean flag2 = false;
         Iterable items2 = items;
         ArrayList list3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
         boolean flag3 = false;

         for (Object obj : items2) {
            CellBox cellBox = (CellBox)obj;
            ArrayList list4 = list3;
            boolean flag4 = false;
            list4.add(bounceChains.compute(cellBox));
         }

         list2 = list3;
      } else {
         list2 = null;
      }

      if (list2 == null) {
         list2 = CollectionsKt.emptyList();
      }

      return list2;
   }

   public final boolean matches(Stance arg) {
      return !this.list.isEmpty() && this.refAlt.matches(this.ref, arg.getIntExtra(), arg.getIntSub(), arg.getInt());
   }

   public final List<CoarseEdge> computeList(Stance arg) {
      int[] numArr = this.matches(arg) ? this.refCore.compute(arg) : COUNTARRAY;
      ArrayList list2 = new ArrayList();
      int num = 0;

      for (MotionTemplate motionTemplate : this.refAlt.getList()) {
         while (num < numArr.length && numArr[num] < motionTemplate.getIntMain()) {
            CoarseEdge coarseEdge = this.refAlt.getListNext().get(numArr[num++]).computeAlt(this.ref, arg);
            if (coarseEdge != null) {
               CoarseEdge coarseEdge2 = coarseEdge;
               boolean flag = false;
               list2.add(coarseEdge2);
            }
         }

         CoarseEdge coarseEdge3 = this.refMain.compute(motionTemplate, arg);
         if (coarseEdge3 != null) {
            CoarseEdge coarseEdge4 = coarseEdge3;
            CoarseEdge coarseEdge5 = coarseEdge4;
            boolean flag2 = false;
            coarseEdge3 = this.matches(coarseEdge5) ? coarseEdge4 : null;
            if (coarseEdge3 != null) {
               coarseEdge5 = coarseEdge3;
               flag2 = false;
               list2.add(coarseEdge5);
            }
         }
      }

      while (num < numArr.length) {
         CoarseEdge coarseEdge6 = this.refAlt.getListNext().get(numArr[num++]).computeAlt(this.ref, arg);
         if (coarseEdge6 != null) {
            CoarseEdge coarseEdge7 = coarseEdge6;
            boolean flag3 = false;
            list2.add(coarseEdge7);
         }
      }

      return list2;
   }

   public final boolean matches(CoarseEdge arg) {
      return !SET.contains(MovementId.compute(arg.getText()))
         || this.refNext.matches(arg.getCore())
         || DiveMovement.REF.matchesMain(this.ref, arg.getCore().getIntExtra(), arg.getCore().getIntSub(), arg.getCore().getInt());
   }

   public final CoarseEdgeCache.StanceEdges compute(Stance arg) {
      CoarseEdgeCache.StanceEdges.Companion companion = CoarseEdgeCache.StanceEdges.REF;
      int[] numArr = this.refCore.compute(arg);
      boolean flag = false;
      int[] numArr2 = numArr;
      ArrayList list2 = new ArrayList(numArr.length);
      boolean flag2 = false;
      int num = 0;

      for (int num2 = numArr2.length; num < num2; num++) {
         int num3 = numArr2[num];
         int num4 = num3;
         ArrayList list3 = list2;
         boolean flag3 = false;
         list3.add(this.refAlt.getListNext().get(num4));
      }

      List list4 = list2;
      flag = false;
      Iterable items = list4;
      boolean flag4 = false;
      Iterable items2 = items;
      ArrayList list5 = new ArrayList();
      boolean flag5 = false;
      Iterable items3 = items2;
      boolean flag6 = false;

      for (Object obj : items3) {
         Object obj2 = obj;
         boolean flag7 = false;
         MotionTemplate motionTemplate = (MotionTemplate)obj2;
         boolean flag8 = false;
         MotionTemplate motionTemplate2 = motionTemplate;
         boolean flag9 = false;
         CoarseEdge coarseEdge = motionTemplate2.computeAlt(this.ref, arg);
         Pair pair;
         if (coarseEdge != null) {
            CoarseEdge coarseEdge2 = coarseEdge;
            boolean flag10 = false;
            pair = TuplesKt.to(motionTemplate, coarseEdge2);
         } else {
            pair = null;
         }

         if (pair != null) {
            Pair pair2 = pair;
            boolean flag11 = false;
            list5.add(pair2);
         }
      }

      List list6 = list5;
      int num5 = 0;
      int num6 = list6.size();
      int[] numArr3 = new int[num6];

      while (num5 < num6) {
         num = num5;
         numArr3[num] = ((MotionTemplate)((Pair)list6.get(num)).getFirst()).getIntMain();
         num5++;
      }

      int num7 = 0;
      int num8 = list6.size();
      double[] dValArr = new double[num8];
      int[] numArr4 = numArr3;

      while (num7 < num8) {
         num = num7;
         dValArr[num] = ((CoarseEdge)((Pair)list6.get(num)).getSecond()).getDoubleAlt();
         num7++;
      }

      int num9 = 0;
      int num10 = list6.size();
      boolean[] flagArr = new boolean[num10];
      double[] dValArr2 = dValArr;
      numArr4 = numArr4;

      while (num9 < num10) {
         num = num9;
         flagArr[num] = ((CoarseEdge)((Pair)list6.get(num)).getSecond()).checkAlt();
         num9++;
      }

      boolean[] flagArr2 = flagArr;
      double[] dValArr3 = dValArr2;
      int[] numArr5 = numArr4;
      return new CoarseEdgeCache.StanceEdges(numArr5, dValArr3, flagArr2);
   }

   public final CoarseEdgeCache.StanceEdges computeAlt(Stance arg) {
      CoarseEdgeCache.StanceEdges.Companion companion = CoarseEdgeCache.StanceEdges.REF;
      int[] numArr = this.refCore.computeAlt(arg);
      boolean flag = false;
      int[] numArr2 = numArr;
      ArrayList list2 = new ArrayList(numArr.length);
      boolean flag2 = false;
      int num = 0;

      for (int num2 = numArr2.length; num < num2; num++) {
         int num3 = numArr2[num];
         int num4 = num3;
         ArrayList list3 = list2;
         boolean flag3 = false;
         list3.add(this.refAlt.getListNext().get(num4));
      }

      List list4 = list2;
      flag = false;
      Iterable items = list4;
      boolean flag4 = false;
      Iterable items2 = items;
      ArrayList list5 = new ArrayList();
      boolean flag5 = false;
      Iterable items3 = items2;
      boolean flag6 = false;

      for (Object obj : items3) {
         Object obj2 = obj;
         boolean flag7 = false;
         MotionTemplate motionTemplate = (MotionTemplate)obj2;
         boolean flag8 = false;
         MotionTemplate motionTemplate2 = motionTemplate;
         boolean flag9 = false;
         Stance stance = arg.computeAlt(-motionTemplate2.getInt(), -motionTemplate2.getIntNext(), -motionTemplate2.getIntAlt());
         CoarseEdge coarseEdge = this.refNext.matches(stance) ? motionTemplate2.computeAlt(this.ref, stance) : null;
         Pair pair;
         if (coarseEdge != null) {
            CoarseEdge coarseEdge2 = coarseEdge;
            boolean flag10 = false;
            pair = TuplesKt.to(motionTemplate, coarseEdge2);
         } else {
            pair = null;
         }

         if (pair != null) {
            Pair pair2 = pair;
            boolean flag11 = false;
            list5.add(pair2);
         }
      }

      List list6 = list5;
      int num5 = 0;
      int num6 = list6.size();
      int[] numArr3 = new int[num6];

      while (num5 < num6) {
         num = num5;
         numArr3[num] = ((MotionTemplate)((Pair)list6.get(num)).getFirst()).getIntMain();
         num5++;
      }

      int num7 = 0;
      int num8 = list6.size();
      double[] dValArr = new double[num8];
      int[] numArr4 = numArr3;

      while (num7 < num8) {
         num = num7;
         dValArr[num] = ((CoarseEdge)((Pair)list6.get(num)).getSecond()).getDoubleAlt();
         num7++;
      }

      int num9 = 0;
      int num10 = list6.size();
      boolean[] flagArr = new boolean[num10];
      double[] dValArr2 = dValArr;
      numArr4 = numArr4;

      while (num9 < num10) {
         num = num9;
         flagArr[num] = ((CoarseEdge)((Pair)list6.get(num)).getSecond()).checkAlt();
         num9++;
      }

      boolean[] flagArr2 = flagArr;
      double[] dValArr3 = dValArr2;
      int[] numArr5 = numArr4;
      return new CoarseEdgeCache.StanceEdges(numArr5, dValArr3, flagArr2);
   }

   public final void apply(RowEdges arg, int i, int j, Stance arg2) {
      long longVal2 = this.longVal++;
      CoarseEdge coarseEdge = this.refAlt.getListNext().get(arg.computeIntSub(i)).computeAlt(this.ref, arg2);
      arg.apply(i, j, coarseEdge != null, coarseEdge != null ? coarseEdge.checkAlt() : false, coarseEdge != null ? coarseEdge.getDoubleAlt() : Double.NaN);
   }

   public final void applyAlt(RowEdges arg, int i, int j, Stance arg2) {
      long var5_cnt = this.longValAlt++;
      int num = arg.computeIntSub(i);
      MotionTemplate motionTemplate = this.refAlt.getListNext().get(num);
      Stance stance = arg2.computeAlt(-motionTemplate.getInt(), -motionTemplate.getIntNext(), -motionTemplate.getIntAlt());
      RowEdges rowEdges = this.compute(this.refSub, stance.getIntExtra() >> 6, stance.getIntSub(), stance.getInt());
      int num2 = rowEdges.computeInt(num, this.refAlt.getNext().getSub());
      if (num2 < 0) {
         arg.apply(i, j, false, false, Double.NaN);
      } else {
         int num3 = stance.getIntExtra() & 63;
         int num4 = rowEdges.computeInt(num3);
         if (rowEdges.matchesMain(num2, num4)) {
            this.apply(rowEdges, num2, num3, stance);
         }

         boolean flag = rowEdges.matches(num2, num4);
         double dVal = flag && rowEdges.matchesNext(num2, num4) ? rowEdges.computeDouble(num, num3) : Double.NaN;
         arg.apply(i, j, flag, rowEdges.matchesAlt(num2, num4), dVal);
      }
   }

   public final void apply(CoarseEdgeCache.StanceEdges arg, EdgeVisitor arg2) {
      int num = 0;

      for (int num2 = arg.getAlt().length; num < num2; num++) {
         arg2.visit(this.refAlt.getListNext().get(arg.getAlt()[num]), arg.get()[num], arg.getNext()[num]);
      }
   }

   public final void apply(RowEdges arg, int i, int j, int k, EdgeVisitor arg2, Stance arg3) {
      int num = arg.computeIntSub(i);
      MotionTemplate motionTemplate = this.refAlt.getListNext().get(num);
      if (arg3 == null || this.refNext.matches(arg3.computeAlt(motionTemplate.getInt(), motionTemplate.getIntNext(), motionTemplate.getIntAlt()))) {
         double dVal = arg.matchesNext(i, k) ? arg.computeDouble(num, j) : motionTemplate.getDoubleAlt();
         arg2.visit(motionTemplate, dVal, arg.matchesAlt(i, k));
      }
   }

   public static void apply(CoarseEdgeCache arg, RowEdges arg2, int i, int j, int k, EdgeVisitor arg3, Stance arg4, int l, Object object) {
      if ((l & 32) != 0) {
         arg4 = null;
      }

      arg.apply(arg2, i, j, k, arg3, arg4);
   }

   public final boolean matches(long l) {
      return this.longOpenHashSetAlt.contains(PackedStance.REF.computeLong(l));
   }

   public final void apply(long l, Stance arg) {
      if (this.ref.get() == null && this.longOpenHashSet.add(l) && !this.refAlt.matchesAlt(this.ref, arg)) {
         this.longOpenHashSetAlt.add(l);
      }
   }

   public final RowEdges compute(CoarseEdgeCache.RowCache arg, int i, int j, int k) {
      this.refMain.updateNext();
      return arg.computeAlt(i, j, k);
   }

   public final RowEdges compute(int i, int j, int k) {
      long longVal2 = this.refMain.computeLongAlt(i, j, k);
      if (longVal2 == 0L) {
         return RowEdges.REF.get();
      }

      TemplateGroups templateGroups = this.refAlt.getNext();
      RowEdges.Builder builder = new RowEdges.Builder();
      int num = i << 6;
      int num2 = 0;

      for (int num3 = templateGroups.getInt(); num2 < num3; num2++) {
         int num4 = j - templateGroups.getAlt()[num2];
         int num5 = k - templateGroups.getNext()[num2];
         int num6 = num - templateGroups.get()[num2] >> 6;
         int num7 = num + 63 - templateGroups.getMain()[num2] >> 6;
         if (num6 <= num7) {
            while (true) {
               RowEdges rowEdges = this.refSub.computeAlt(num6, num4, num5);
               if (rowEdges.getInt() != 0) {
                  int num8 = rowEdges.computeIntAlt(num2);

                  for (int num9 = rowEdges.computeIntAlt(num2 + 1); num8 < num9; num8++) {
                     int num10 = rowEdges.computeIntSub(num8);
                     int num11 = (num6 - i << 6) + this.refAlt.getListNext().get(num10).getInt();
                     long longVal3 = REF.computeLong(rowEdges.computeLongNext(num8), num11) & longVal2;
                     long longVal4 = REF.computeLong(rowEdges.computeLongAlt(num8), num11) & longVal2;
                     if (longVal3 != 0L || longVal4 != 0L) {
                        this.longValArrayAlt[num10 >>> 6] = this.longValArrayAlt[num10 >>> 6] | 1L << num10;
                        long longVal5 = REF.computeLong(rowEdges.computeLong(num8), num11) & longVal2;
                        this.longValArray[num10 * 4] = this.longValArray[num10 * 4] | longVal3;
                        this.longValArray[num10 * 4 + 1] = this.longValArray[num10 * 4 + 1] | REF.computeLong(rowEdges.computeLongMain(num8), num11) & longVal2;
                        this.longValArray[num10 * 4 + 2] = this.longValArray[num10 * 4 + 2] | longVal5;
                        this.longValArray[num10 * 4 + 3] = this.longValArray[num10 * 4 + 3] | longVal4;
                        long longVal6 = longVal5;
                        int num12 = longVal6 != 0L ? rowEdges.computeIntNext(num10) : 0;

                        while (longVal6 != 0L) {
                           int num13 = Long.numberOfTrailingZeros(longVal6);
                           longVal6 &= longVal6 - 1L;
                           builder.apply(num10, num13, rowEdges.computeDouble(num10, num13 - num11, num12));
                        }
                     }
                  }
               }

               if (num6 == num7) {
                  break;
               }

               num6++;
            }
         }
      }

      num2 = 0;

      for (int num14 = this.longValArrayAlt.length; num2 < num14; num2++) {
         long longVal7 = this.longValArrayAlt[num2];
         this.longValArrayAlt[num2] = 0L;

         while (longVal7 != 0L) {
            int num15 = (num2 << 6) + Long.numberOfTrailingZeros(longVal7);
            longVal7 &= longVal7 - 1L;
            builder.apply(
               num15, this.longValArray[num15 * 4], this.longValArray[num15 * 4 + 1], this.longValArray[num15 * 4 + 2], this.longValArray[num15 * 4 + 3]
            );
            ArraysKt.fill(this.longValArray, 0L, num15 * 4, num15 * 4 + 4);
         }
      }

      return RowEdges.Builder.compute(builder, null, 1, null);
   }

   public final void apply(@NotNull Iterable<Stance> iterable) {
      Intrinsics.checkNotNullParameter(iterable, "");

      for (Stance stance : iterable) {
         long longVal2 = REF.computeLong(stance);
         this.long2ObjectLinkedOpenHashMap.remove(longVal2);
         this.longOpenHashSet.remove(longVal2);
         this.longOpenHashSetAlt.remove(longVal2);
         this.refNext.apply(stance);
      }

      this.refMain.updateAlt();
      this.refSub.update();
      this.refExtra.update();
      this.long2ObjectOpenHashMap.clear();
      this.long2ObjectOpenHashMapAlt.clear();
      this.refCore.update();
      if (this.ref_8 != null) {
         this.ref_8.updateAlt();
      }

      if (this.refAux != null) {
         this.refAux.update();
      }

      if (this.ref_9 != null) {
         this.ref_9.update();
      }
   }

   public final void apply(@NotNull List<CellBox> list, boolean bl) {
      Intrinsics.checkNotNullParameter(list, "");
      if (!list.isEmpty()) {
         List list2 = list;
         boolean flag = false;
         Iterable items = list2;
         ArrayList list3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
         boolean flag2 = false;

         for (Object obj : items) {
            CellBox cellBox = (CellBox)obj;
            ArrayList list4 = list3;
            boolean flag3 = false;
            list4.add(this.refAlt.compute(cellBox, this.ref));
         }

         List list5 = list3;
         Iterable items2 = list;
         boolean flag4 = false;
         Iterable items3 = items2;
         ArrayList list6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items2, 10));
         boolean flag5 = false;

         for (Object obj2 : items3) {
            CellBox cellBox2 = (CellBox)obj2;
            ArrayList list7 = list6;
            boolean flag6 = false;
            list7.add(this.refAlt.computeAlt(cellBox2, this.ref));
         }

         list2 = list6;
         LongOpenHashSet longOpenHashSet2 = bl ? this.longOpenHashSetAlt : null;
         Set set = this.long2ObjectLinkedOpenHashMap.keySet();
         Intrinsics.checkNotNullExpressionValue(set, "");
         this.apply((LongSet)set, list5, (LongSet)longOpenHashSet2);
         if (this.ref_9 != null) {
            set = this.long2ObjectLinkedOpenHashMap.keySet();
            Intrinsics.checkNotNullExpressionValue(set, "");
            apply(this, (LongSet)set, this.computeListAlt(list), null, 4, null);
         }

         this.apply((LongSet)this.longOpenHashSet, list5, (LongSet)longOpenHashSet2);
         if (!bl) {
            apply(this, (LongSet)this.longOpenHashSetAlt, list5, null, 4, null);
         }

         this.refNext.apply(list2);
         this.refSub.apply(list5);
         this.refExtra.apply(list2);
         set = this.long2ObjectOpenHashMap.keySet();
         Intrinsics.checkNotNullExpressionValue(set, "");
         this.apply((LongSet)set, list5, (LongSet)longOpenHashSet2);
         set = this.long2ObjectOpenHashMapAlt.keySet();
         Intrinsics.checkNotNullExpressionValue(set, "");
         apply(this, (LongSet)set, list2, null, 4, null);
         if (this.refAux != null) {
            this.refAux.apply(list);
         }

         if (this.ref.get() == null) {
            this.refMain.updateAlt();
            this.refCore.update();
            if (this.ref_8 != null) {
               this.ref_8.updateAlt();
            }

            if (this.ref_9 != null) {
               this.ref_9.update();
            }
         }
      }
   }

   public final void apply(LongSet longSet, List<CellBox> list, LongSet longSet2) {
      CellBox cellBox = CellBox.REF.computeAlt(list);
      LongIterator longIterator = longSet.iterator();
      Intrinsics.checkNotNullExpressionValue(longIterator, "");
      LongIterator longIterator2 = longIterator;

      while (longIterator2.hasNext()) {
         long longVal2 = longIterator2.nextLong();
         if (cellBox.matches(PackedStance.REF.computeIntNext(longVal2), PackedStance.REF.computeInt(longVal2), PackedStance.REF.computeIntAlt(longVal2))
            && (longSet2 == null || !longSet2.contains(longVal2))
            && REF.matches(list, longVal2)) {
            longIterator2.remove();
         }
      }
   }

   public static void apply(CoarseEdgeCache arg, LongSet longSet, List list, LongSet longSet2, int i, Object object) {
      if ((i & 4) != 0) {
         longSet2 = null;
      }

      arg.apply(longSet, list, longSet2);
   }

   static {
      MovementId[] movementIdArr = new MovementId[]{MovementId.compute(MovementId.REF.getTextAlt()), MovementId.compute(MovementId.REF.getTextAux())};
      SET = SetsKt.setOf(movementIdArr);
   }

   public static final class Companion {
      public Companion() {
      }

      public final long computeLong(Stance arg) {
         return PackedStance.REF.computeLong(arg, SpeedClass.REFAlt);
      }

      public final long computeLong(long l, int i) {
         return i < 64 && i > -64 ? (i >= 0 ? l << i : l >>> -i) : 0L;
      }

      public final boolean matches(@NotNull List<CellBox> list, long l) {
         Intrinsics.checkNotNullParameter(list, "");
         int num = PackedStance.REF.computeIntNext(l);
         int num2 = PackedStance.REF.computeInt(l);
         int num3 = PackedStance.REF.computeIntAlt(l);
         List<CellBox> list2 = list;
         boolean flag = false;
         boolean flag2;
         if (list2 instanceof Collection && ((Collection)list2).isEmpty()) {
            flag2 = false;
         } else {
            Iterator iter = list2.iterator();

            while (true) {
               if (!iter.hasNext()) {
                  flag2 = false;
                  break;
               }

               Object obj = iter.next();
               CellBox cellBox = (CellBox)obj;
               boolean flag3 = false;
               if (cellBox.matches(num, num2, num3)) {
                  flag2 = true;
                  break;
               }
            }
         }

         return flag2;
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }

   public static final class RowCache {
      @NotNull
      public static final CoarseEdgeCache.RowCache.Companion REF = new CoarseEdgeCache.RowCache.Companion();
      @NotNull
      public final Function3<Integer, Integer, Integer, RowEdges> function3;
      @NotNull
      public final Long2ObjectLinkedOpenHashMap<RowEdges> long2ObjectLinkedOpenHashMap;
      public long longVal;
      @Deprecated
      public static final long LONGVAL = 134217728L;
      @Deprecated
      public static final int COUNT = -2048;
      @Deprecated
      public static final int COUNTAlt = 2047;

      public RowCache(@NotNull Function3<? super Integer, ? super Integer, ? super Integer, RowEdges> function3) {
         super();
         Intrinsics.checkNotNullParameter(function3, "");
         this.function3 = (Function3<Integer,Integer,Integer,RowEdges>)function3;
         this.long2ObjectLinkedOpenHashMap = new Long2ObjectLinkedOpenHashMap();
      }

      @NotNull
      public final RowEdges computeAlt(int i, int j, int k) {
         long longVal2 = BlockPos.asLong(i, j, k);
         RowEdges rowEdges = (RowEdges)this.long2ObjectLinkedOpenHashMap.get(longVal2);
         if (rowEdges != null) {
            RowEdges rowEdges2 = rowEdges;
            boolean flag = false;
            if (rowEdges2 != RowEdges.REF.get()) {
               rowEdges2.apply(true);
            }

            return rowEdges2;
         } else {
            rowEdges = (RowEdges)this.function3.invoke(i, j, k);
            this.long2ObjectLinkedOpenHashMap.putAndMoveToLast(longVal2, rowEdges);
            this.longVal = this.longVal + rowEdges.getIntAlt();

            while (this.longVal > 134217728L && this.long2ObjectLinkedOpenHashMap.size() > 1) {
               long longVal3 = this.long2ObjectLinkedOpenHashMap.firstLongKey();
               RowEdges rowEdges3 = (RowEdges)this.long2ObjectLinkedOpenHashMap.get(longVal3);
               if (rowEdges3.check()) {
                  rowEdges3.apply(false);
                  this.long2ObjectLinkedOpenHashMap.getAndMoveToLast(longVal3);
               } else {
                  this.longVal = this.longVal - ((RowEdges)this.long2ObjectLinkedOpenHashMap.removeFirst()).getIntAlt();
               }
            }

            return rowEdges;
         }
      }

      @Nullable
      public final RowEdges compute(int i, int j, int k) {
         return (RowEdges)this.long2ObjectLinkedOpenHashMap.get(BlockPos.asLong(i, j, k));
      }

      public final void update() {
         this.long2ObjectLinkedOpenHashMap.clear();
         this.longVal = 0L;
      }

      public final void apply(@NotNull List<CellBox> list) {
         Intrinsics.checkNotNullParameter(list, "");
         Iterable items = list;
         long longVal4 = 0L;

         for (Object rowEdges : items) {
            CellBox longVal3 = (CellBox)rowEdges;
            long longVal5 = longVal4;
            boolean rowEdges2 = false;
            long longVal6 = this.computeLong(longVal3);
            longVal4 = longVal5 + longVal6;
         }

         if (longVal4 <= this.long2ObjectLinkedOpenHashMap.size()) {
            for (CellBox cellBox : list) {
               IntRange intRange = cellBox.getIntRangeNext();
               int num = intRange.getFirst();
               int num2 = intRange.getLast();
               if (num <= num2) {
                  while (true) {
                     int num3 = Math.max(cellBox.getIntRangeAlt().getFirst(), -2048);
                     int num4 = Math.min(cellBox.getIntRangeAlt().getLast(), 2047);
                     if (num3 <= num4) {
                        while (true) {
                           int num5 = cellBox.getIntRange().getFirst() >> 6;
                           int num6 = cellBox.getIntRange().getLast() >> 6;
                           if (num5 <= num6) {
                              while (true) {
                                 RowEdges rowEdges4 = (RowEdges)this.long2ObjectLinkedOpenHashMap.remove(BlockPos.asLong(num5, num3, num));
                                 if (rowEdges4 != null) {
                                    RowEdges rowEdges5 = rowEdges4;
                                    boolean flag2 = false;
                                    this.longVal = this.longVal - rowEdges5.getIntAlt();
                                 }

                                 if (num5 == num6) {
                                    break;
                                 }

                                 num5++;
                              }
                           }

                           if (num3 == num4) {
                              break;
                           }

                           num3++;
                        }
                     }

                     if (num == num2) {
                        break;
                     }

                     num++;
                  }
               }
            }
         } else {
            ObjectBidirectionalIterator objectBidirectionalIterator = this.long2ObjectLinkedOpenHashMap.long2ObjectEntrySet().fastIterator();

            while (objectBidirectionalIterator.hasNext()) {
               Entry mapEntry = (Entry)objectBidirectionalIterator.next();
               int longVal2 = BlockPos.unpackLongX(mapEntry.getLongKey()) << 6;
               int num7 = BlockPos.unpackLongY(mapEntry.getLongKey());
               int num8 = BlockPos.unpackLongZ(mapEntry.getLongKey());
               List<CellBox> list2 = list;
               boolean flag3 = false;
               boolean flag4;
               if (list2 instanceof Collection && ((Collection)list2).isEmpty()) {
                  flag4 = true;
               } else {
                  Iterator rowEdges3 = list2.iterator();

                  while (true) {
                     if (!rowEdges3.hasNext()) {
                        flag4 = true;
                        break;
                     }

                     Object obj = rowEdges3.next();
                     CellBox flag = (CellBox)obj;
                     boolean flag5 = false;
                     if (flag.matches(longVal2, num7, num8, longVal2 + 63, num7, num8)) {
                        flag4 = false;
                        break;
                     }
                  }
               }

               if (!flag4) {
                  this.longVal = this.longVal - ((RowEdges)mapEntry.getValue()).getIntAlt();
                  objectBidirectionalIterator.remove();
               }
            }
         }
      }

      public final long computeLong(CellBox arg) {
         long items = (long)Math.min(arg.getIntRangeAlt().getLast(), 2047) - Math.max(arg.getIntRangeAlt().getFirst(), -2048) + 1L;
         return items <= 0L
            ? 0L
            : items
               * ((long)arg.getIntRangeNext().getLast() - arg.getIntRangeNext().getFirst() + 1L)
               * ((arg.getIntRange().getLast() >> 6) - (arg.getIntRange().getFirst() >> 6) + 1);
      }

      public static final class Companion {
         public Companion() {
         }

         public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
         }
      }
   }

   public static final class StanceEdges {
      @NotNull
      public static final CoarseEdgeCache.StanceEdges.Companion REF = new CoarseEdgeCache.StanceEdges.Companion();
      @NotNull
      public final int[] countArray;
      @NotNull
      public final double[] valueArray;
      @NotNull
      public final boolean[] flagArray;

      public StanceEdges(@NotNull int[] is, @NotNull double[] ds, @NotNull boolean[] bls) {
         super();
         Intrinsics.checkNotNullParameter(is, "");
         Intrinsics.checkNotNullParameter(ds, "");
         Intrinsics.checkNotNullParameter(bls, "");
         this.countArray = is;
         this.valueArray = ds;
         this.flagArray = bls;
      }

      @NotNull
      public final int[] getAlt() {
         return this.countArray;
      }

      @NotNull
      public final double[] get() {
         return this.valueArray;
      }

      @NotNull
      public final boolean[] getNext() {
         return this.flagArray;
      }

      public static final class Companion {
         public Companion() {
         }

         @NotNull
         public final CoarseEdgeCache.StanceEdges compute(@NotNull List<MotionTemplate> list, @NotNull Function1<? super MotionTemplate, CoarseEdge> function1) {
            Intrinsics.checkNotNullParameter(list, "");
            Intrinsics.checkNotNullParameter(function1, "");
            boolean flag = false;
            Iterable items = list;
            int num = 0;
            Iterable items2 = items;
            ArrayList list2 = new ArrayList();
            boolean flag2 = false;
            Iterable items3 = items2;
            boolean flag3 = false;

            for (Object obj : items3) {
               Object obj2 = obj;
               boolean flag4 = false;
               MotionTemplate motionTemplate = (MotionTemplate)obj2;
               boolean flag5 = false;
               CoarseEdge coarseEdge = (CoarseEdge)function1.invoke(motionTemplate);
               Pair pair;
               if (coarseEdge != null) {
                  CoarseEdge coarseEdge2 = coarseEdge;
                  boolean flag6 = false;
                  pair = TuplesKt.to(motionTemplate, coarseEdge2);
               } else {
                  pair = null;
               }

               if (pair != null) {
                  Pair pair2 = pair;
                  boolean flag7 = false;
                  list2.add(pair2);
               }
            }

            List list3 = list2;
            int num2 = 0;
            num = list3.size();
            int[] numArr = new int[num];

            while (num2 < num) {
               int num3 = num2;
               numArr[num3] = ((MotionTemplate)((Pair)list3.get(num3)).getFirst()).getIntMain();
               num2++;
            }

            int num4 = 0;
            num = list3.size();
            double[] dValArr = new double[num];
            int[] numArr2 = numArr;

            while (num4 < num) {
               int num5 = num4;
               dValArr[num5] = ((CoarseEdge)((Pair)list3.get(num5)).getSecond()).getDoubleAlt();
               num4++;
            }

            int num6 = 0;
            num = list3.size();
            boolean[] flagArr = new boolean[num];
            double[] dValArr2 = dValArr;
            numArr2 = numArr2;

            while (num6 < num) {
               int num7 = num6;
               flagArr[num7] = ((CoarseEdge)((Pair)list3.get(num7)).getSecond()).checkAlt();
               num6++;
            }

            boolean[] flagArr2 = flagArr;
            double[] dValArr3 = dValArr2;
            int[] numArr3 = numArr2;
            return new CoarseEdgeCache.StanceEdges(numArr3, dValArr3, flagArr2);
         }

         public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
         }
      }
   }
}
