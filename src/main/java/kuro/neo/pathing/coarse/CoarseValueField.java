package kuro.neo.pathing.coarse;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kuro.neo.pathing.actions.CoarseEdge;
import kuro.neo.pathing.actions.MotionTemplate;
import kuro.neo.pathing.actions.MotionTemplateId;
import kuro.neo.pathing.actions.families.DiveMovement;
import kuro.neo.pathing.core.HorizontalPoint3;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.core.VoxelPos;
import kuro.neo.pathing.world.CoarseVoxelView;
import kuro.neo.pathing.world.snapshot.DoorToggle;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class CoarseValueField implements ValueField {
   @NotNull
   public static final CoarseValueField.Companion REF = new CoarseValueField.Companion();
   @NotNull
   public final CoarseVoxelView ref;

   @Override
   public List<Stance> computeList(Stance arg, Stance arg2, int i) {
      return this.computeListAlt(arg, arg2, i);
   }
   @NotNull
   public final SimpleMoveLibrary refAlt;
   @NotNull
   public final Stance refNext;
   @NotNull
   public final Function2<Stance, SpeedClass, Double> function2;
   @NotNull
   public final Function1<Stance, List<CoarseEdge>> function1;
   @NotNull
   public final Function0<Long> function0;
   @NotNull
   public final HashMap<CoarseValueField.ChainKey, List<Stance>> map;
   public long longVal;
   @NotNull
   public final HashMap<Stance, CoarseValueField.Options> mapAlt;
   public long longValAlt;
   @NotNull
   public final HashMap<CoarseValueField.ReplanKey, CoarseValueField.Replanned> mapNext;
   public long longValNext;
   @Nullable
   public volatile Detours refMain;
   @NotNull
   public final HashMap<Stance, List<CoarseEdge>> mapMain;
   @Deprecated
   public static final double VALUE = 0.5;
   @Deprecated
   public static final int COUNT = 4096;
   @Deprecated
   public static final int COUNTAlt = 16384;

   public CoarseValueField(
      @NotNull CoarseVoxelView arg,
      @NotNull SimpleMoveLibrary arg2,
      @NotNull Stance arg3,
      @NotNull Function2<? super Stance, ? super SpeedClass, Double> function2,
      @NotNull Function1<? super Stance, ? extends List<CoarseEdge>> function1,
      @NotNull Function0<Long> function0
   ) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      Intrinsics.checkNotNullParameter(function2, "");
      Intrinsics.checkNotNullParameter(function1, "");
      Intrinsics.checkNotNullParameter(function0, "");
      this.ref = arg;
      this.refAlt = arg2;
      this.refNext = arg3;
      this.function2 = (Function2<Stance,SpeedClass,Double>)function2;
      this.function1 = (Function1)function1;
      this.function0 = function0;
      this.map = new HashMap<>();
      this.longVal = ((Number)this.function0.invoke()).longValue();
      this.mapAlt = new HashMap<>();
      this.longValAlt = ((Number)this.function0.invoke()).longValue();
      this.mapNext = new HashMap<>();
      this.longValNext = ((Number)this.function0.invoke()).longValue();
      this.mapMain = new HashMap<>();
   }

   @NotNull
   @Override
   public CoarseVoxelView get() {
      return this.ref;
   }

   @NotNull
   public final Stance getAlt() {
      return this.refNext;
   }

   @Override
   public void update() {
      this.map.clear();
      this.mapAlt.clear();
      this.mapNext.clear();
      this.mapMain.clear();
   }

   @Override
   public void apply(@NotNull long[] ls) {
      Intrinsics.checkNotNullParameter(ls, "");
      this.refMain = Detours.REF.compute(ls, st -> computeDouble(this, st), st -> computeList(this, st));
      this.map.clear();
      this.mapAlt.clear();
   }

   @Override
   public double computeDoubleAlt(@NotNull Stance arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return this.refAlt.computeDouble(arg, this.refNext);
   }

   @Override
   public double computeDouble(@NotNull Stance arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      CoarseValueField coarseValueField = this;
      Stance stance = arg;
      boolean flag = false;
      Detours detours = coarseValueField.refMain;
      Stance stance2 = stance;
      boolean flag2 = false;
      double dVal = Math.min(
         ((Number)this.function2.invoke(stance2, SpeedClass.REFNext)).doubleValue(), ((Number)this.function2.invoke(stance2, SpeedClass.REFAlt)).doubleValue()
      );
      double dVal2;
      if (Math.abs(dVal) <= Double.MAX_VALUE) {
         dVal2 = detours == null ? dVal : dVal + detours.computeDouble(stance);
      } else {
         double dVal3 = Double.POSITIVE_INFINITY;

         for (CoarseEdge coarseEdge : coarseValueField.computeList(stance)) {
            Stance stance3 = coarseEdge.get();
            double dVal4 = coarseEdge.getDouble();
            Stance stance4 = stance3;
            boolean flag3 = false;
            double dVal5 = Math.min(
               ((Number)this.function2.invoke(stance4, SpeedClass.REFNext)).doubleValue(),
               ((Number)this.function2.invoke(stance4, SpeedClass.REFAlt)).doubleValue()
            );
            if (Math.abs(dVal5) <= Double.MAX_VALUE) {
               double dVal6 = dVal4 + dVal5 + (detours != null ? detours.computeDouble(stance3) : 0.0);
               dVal3 = Math.min(dVal3, dVal6);
            }
         }

         dVal2 = dVal3;
      }

      return dVal2;
   }

   @Override
   public double computeDouble(@NotNull Stance arg, @NotNull SpeedClass arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      CoarseValueField coarseValueField = this;
      Stance stance = arg;
      boolean flag = false;
      Detours detours = coarseValueField.refMain;
      Stance stance2 = stance;
      boolean flag2 = false;
      double dVal = ((Number)this.function2.invoke(stance2, arg2)).doubleValue();
      double dVal2;
      if (Math.abs(dVal) <= Double.MAX_VALUE) {
         dVal2 = detours == null ? dVal : dVal + detours.computeDouble(stance);
      } else {
         double dVal3 = Double.POSITIVE_INFINITY;

         for (CoarseEdge coarseEdge : coarseValueField.computeList(stance)) {
            Stance stance3 = coarseEdge.get();
            double dVal4 = coarseEdge.getDouble();
            Stance stance4 = stance3;
            boolean flag3 = false;
            double dVal5 = ((Number)this.function2.invoke(stance4, arg2)).doubleValue();
            if (Math.abs(dVal5) <= Double.MAX_VALUE) {
               double dVal6 = dVal4 + dVal5 + (detours != null ? detours.computeDouble(stance3) : 0.0);
               dVal3 = Math.min(dVal3, dVal6);
            }
         }

         dVal2 = dVal3;
      }

      return dVal2;
   }

   public final double computeDouble(Stance arg, Function1<? super Stance, Double> function1) {
      boolean flag = false;
      Detours detours = this.refMain;
      double dVal = ((Number)function1.invoke(arg)).doubleValue();
      if (Math.abs(dVal) <= Double.MAX_VALUE) {
         return detours == null ? dVal : dVal + detours.computeDouble(arg);
      }

      double dVal2 = Double.POSITIVE_INFINITY;

      for (CoarseEdge coarseEdge : this.computeList(arg)) {
         Stance stance = coarseEdge.get();
         double dVal3 = coarseEdge.getDouble();
         double dVal4 = ((Number)function1.invoke(stance)).doubleValue();
         if (Math.abs(dVal4) <= Double.MAX_VALUE) {
            double dVal5 = dVal3 + dVal4 + (detours != null ? detours.computeDouble(stance) : 0.0);
            dVal2 = Math.min(dVal2, dVal5);
         }
      }

      return dVal2;
   }

   @Override
   public boolean matches(@NotNull Stance arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return Math.abs(this.computeDouble(arg)) <= Double.MAX_VALUE;
   }

   @NotNull
   public final List<CoarseEdge> computeList(@NotNull Stance arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return (List<CoarseEdge>)this.function1.invoke(arg);
   }

   @Override
   public boolean matchesAlt(@NotNull Stance arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return this.refAlt.matches(this.get(), arg)
         || DiveMovement.REF.matches(this.get(), this.refNext, arg)
         || DiveMovement.REF.matchesMain(this.get(), arg.getIntExtra(), arg.getIntSub(), arg.getInt());
   }

   @NotNull
   @Override
   public List<CoarseEdge> computeList(@NotNull Stance arg, int i, double d) {
      Intrinsics.checkNotNullParameter(arg, "");
      CoarseValueField.Options options = this.compute(arg);
      if (options.getList().isEmpty()) {
         return CollectionsKt.emptyList();
      }

      Pair pair2 = this.computePair(arg);
      ArrayList list2 = new ArrayList(options.getList().size());
      int num = 0;

      for (int num2 = options.getList().size(); num < num2; num++) {
         CoarseEdge coarseEdge = options.getList().get(num);
         Stance stance = coarseEdge.getCore();
         if (!this.get().matchesSub(stance.getIntExtra(), stance.getIntSub(), stance.getInt())
            && !this.get().matchesSub(stance.getIntExtra(), stance.getIntSub() + 1, stance.getInt())) {
            double dVal = options.get()[num];
            list2.add(new CoarseValueField.RankedStep(coarseEdge, dVal, Math.floor(dVal / 0.5), this.computeDouble(arg, stance, pair2)));
         }
      }

      if (list2.isEmpty()) {
         return CollectionsKt.emptyList();
      }

      Iterator iter = list2.iterator();
      if (!iter.hasNext()) {
         throw new NoSuchElementException();
      }

      CoarseValueField.RankedStep rankedStep = (CoarseValueField.RankedStep)iter.next();
      boolean flag = false;
      double dVal2 = rankedStep.getDouble();

      while (iter.hasNext()) {
         CoarseValueField.RankedStep rankedStep2 = (CoarseValueField.RankedStep)iter.next();
         boolean flag2 = false;
         double dVal3 = rankedStep2.getDouble();
         dVal2 = Math.min(dVal2, dVal3);
      }

      double dVal4 = dVal2;
      List list3 = i == 1 ? CollectionsKt.listOfNotNull(CollectionsKt.minOrNull((Iterable<CoarseValueField.RankedStep>)list2)) : CollectionsKt.sorted(list2);
      return SequencesKt.toList(
         SequencesKt.map(SequencesKt.take(SequencesKt.takeWhile(CollectionsKt.asSequence(list3), rs -> matches(dVal4, d, (CoarseValueField.RankedStep)rs)), i), rs -> compute((CoarseValueField.RankedStep)rs))
      );
   }

   @Nullable
   @Override
   public CoarseEdge compute(@NotNull Stance arg, @NotNull Stance arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Iterable items = this.compute(arg).getList();
      boolean flag = false;
      Iterator iter = items.iterator();

      Object obj;
      while (true) {
         if (iter.hasNext()) {
            Object obj2 = iter.next();
            CoarseEdge coarseEdge = (CoarseEdge)obj2;
            boolean flag2 = false;
            if (!Intrinsics.areEqual(coarseEdge.getCore(), arg2)) {
               continue;
            }

            obj = obj2;
            break;
         }

         obj = null;
         break;
      }

      return (CoarseEdge)obj;
   }

   @NotNull
   @Override
   public List<VoxelPos> computeList(@NotNull CoarseEdge arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      MotionTemplate motionTemplate = (MotionTemplate)CollectionsKt.getOrNull(this.refAlt.getListNext(), arg.getInt());
      if (motionTemplate != null) {
         MotionTemplate motionTemplate2 = motionTemplate;
         MotionTemplate motionTemplate3 = motionTemplate2;
         boolean flag = false;
         motionTemplate = MotionTemplateId.matches(motionTemplate3.getIntMain(), arg.getInt()) ? motionTemplate2 : null;
         if (motionTemplate != null) {
            List list2 = motionTemplate.computeList(arg.getSub());
            if (list2 != null) {
               return list2;
            }
         }
      }

      return CollectionsKt.emptyList();
   }

   @Nullable
   @Override
   public CoarseEdge compute(@NotNull CoarseEdge arg, @NotNull CoarseVoxelView arg2, @NotNull Set<VoxelPos> set) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(set, "");
      MotionTemplate motionTemplate = (MotionTemplate)CollectionsKt.getOrNull(this.refAlt.getListNext(), arg.getInt());
      if (motionTemplate != null) {
         MotionTemplate motionTemplate2 = motionTemplate;
         MotionTemplate motionTemplate3 = motionTemplate2;
         boolean flag = false;
         motionTemplate = MotionTemplateId.matches(motionTemplate3.getIntMain(), arg.getInt()) ? motionTemplate2 : null;
         if (motionTemplate != null) {
            MotionTemplate motionTemplate4 = motionTemplate;
            Iterable items = motionTemplate4.computeList(arg.getSub(), set);
            boolean flag2 = false;
            Iterable items2 = items;
            ArrayList list2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
            boolean flag3 = false;

            for (Object obj : items2) {
               VoxelPos voxelPos = (VoxelPos)obj;
               ArrayList list3 = list2;
               boolean flag4 = false;
               DoorToggle doorToggle = arg2.computeExtra(voxelPos.getIntExtra(), voxelPos.getIntAlt(), voxelPos.getInt());
               list3.add(TuplesKt.to(voxelPos, doorToggle != null ? doorToggle.check() : null));
            }

            List list4 = list2;
            items = list4;
            boolean flag5 = false;
            boolean flag6;
            if (items instanceof Collection && ((Collection)items).isEmpty()) {
               flag6 = true;
            } else {
               Iterator iter = items.iterator();

               while (true) {
                  if (!iter.hasNext()) {
                     flag6 = true;
                     break;
                  }

                  boolean flag7 = false;
                  label69: {
                     Object obj2 = iter.next();
                     Pair pair2 = (Pair)obj2;
                     boolean flag8 = false;
                     VoxelPos voxelPos2 = (VoxelPos)pair2.component1();
                     Boolean flagObj = (Boolean)pair2.component2();
                     if (!arg.getMapAlt().containsKey(voxelPos2)) {
                        DoorToggle doorToggle2 = this.get().computeExtra(voxelPos2.getIntExtra(), voxelPos2.getIntAlt(), voxelPos2.getInt());
                        if (!Intrinsics.areEqual(doorToggle2 != null ? doorToggle2.check() : null, flagObj)) {
                           flag7 = true;
                           break label69;
                        }
                     }

                     flag7 = false;
                  }

                  if (flag7) {
                     flag6 = false;
                     break;
                  }
               }
            }

            if (flag6) {
               return arg;
            }

            long longVal2 = ((Number)this.function0.invoke()).longValue();
            if (longVal2 != this.longValNext || this.mapNext.size() >= 16384) {
               this.mapNext.clear();
               this.longValNext = longVal2;
            }

            Map map2 = this.mapNext;
            CoarseValueField.ReplanKey replanKey = new CoarseValueField.ReplanKey(arg.getInt(), arg.getSub(), list4, null);
            flag3 = false;
            Object obj3 = map2.get(replanKey);
            Object obj4;
            if (obj3 == null) {
               boolean flag9 = false;
               CoarseEdge coarseEdge = motionTemplate4.computeAlt(arg2, arg.getSub());
               if (coarseEdge != null) {
                  CoarseEdge coarseEdge2 = coarseEdge;
                  CoarseEdge coarseEdge3 = coarseEdge2;
                  boolean flag10 = false;
                  coarseEdge = Intrinsics.areEqual(coarseEdge3.getCore(), arg.getCore()) ? coarseEdge2 : null;
               } else {
                  coarseEdge = null;
               }

               CoarseEdge coarseEdge4 = coarseEdge;
               CoarseValueField.Replanned replanned = new CoarseValueField.Replanned(coarseEdge4);
               map2.put(replanKey, replanned);
               obj4 = replanned;
            } else {
               obj4 = obj3;
            }

            return ((CoarseValueField.Replanned)obj4).get();
         }
      }

      return arg;
   }

   public final CoarseValueField.Options compute(Stance arg) {
      long longVal2 = ((Number)this.function0.invoke()).longValue();
      if (longVal2 != this.longValAlt) {
         this.mapAlt.clear();
         this.longValAlt = longVal2;
      }

      CoarseValueField.Options options = this.mapAlt.get(arg);
      if (options != null) {
         CoarseValueField.Options options2 = options;
         boolean flag = false;
         return options2;
      }

      HashMap map2 = new HashMap();

      for (CoarseEdge coarseEdge : this.computeList(arg)) {
         double dVal = this.computeDouble(coarseEdge.getCore(), MomentumRules.REF.compute(coarseEdge, this.get()));
         if (Math.abs(dVal) <= Double.MAX_VALUE) {
            double dVal2 = coarseEdge.getDoubleAlt() + dVal;
            Pair pair2 = (Pair)map2.get(coarseEdge.getCore());
            if (pair2 == null || dVal2 < ((Number)pair2.getSecond()).doubleValue()) {
               map2.put(coarseEdge.getCore(), TuplesKt.to(coarseEdge, dVal2));
            }
         }
      }

      ArrayList list2 = new ArrayList(map2.size());
      double[] dValArr = new double[map2.size()];

      for (Object obj : map2.values()) {
         Intrinsics.checkNotNullExpressionValue(obj, "");
         Pair pair3 = (Pair)obj;
         CoarseEdge coarseEdge2 = (CoarseEdge)pair3.component1();
         double dVal3 = ((Number)pair3.component2()).doubleValue();
         dValArr[list2.size()] = dVal3;
         list2.add(coarseEdge2);
      }

      if (this.mapAlt.size() >= 16384) {
         this.mapAlt.clear();
      }

      CoarseValueField.Options options3 = new CoarseValueField.Options(list2, dValArr);
      CoarseValueField.Options options4 = options3;
      boolean flag2 = false;
      this.mapAlt.put(arg, options4);
      return options3;
   }

   @NotNull
   public List<Stance> computeListAlt(@NotNull Stance arg, @Nullable Stance arg2, int i) {
      Intrinsics.checkNotNullParameter(arg, "");
      if (i <= 0) {
         boolean flag = false;
         String str = "A steering chain needs at least one node";
         throw new IllegalArgumentException(str.toString());
      }

      long longVal2 = ((Number)this.function0.invoke()).longValue();
      if (longVal2 != this.longVal) {
         this.map.clear();
         this.longVal = longVal2;
      }

      CoarseValueField.ChainKey chainKey = new CoarseValueField.ChainKey(arg, arg2, i);
      List list2 = (List)this.map.get(chainKey);
      if (list2 != null) {
         List list3 = list2;
         boolean flag2 = false;
         return list3;
      }

      list2 = new ArrayList(i + 1);
      list2.add(arg);
      HashSet set2 = new HashSet();
      set2.add(arg);
      if (arg2 != null) {
         Stance stance = arg2;
         boolean flag3 = false;
         list2.add(stance);
         set2.add(stance);
      }

      while (list2.size() <= i && !Intrinsics.areEqual(CollectionsKt.last(list2), this.refNext)) {
         Stance stance2 = this.compute((Stance)CollectionsKt.last(list2), set2);
         if (stance2 == null) {
            break;
         }

         Stance stance3 = stance2;
         list2.add(stance3);
         set2.add(stance3);
      }

      if (this.map.size() >= 4096) {
         this.map.clear();
      }

      this.map.put(chainKey, list2);
      return list2;
   }

   public final Stance compute(Stance arg, Set<Stance> set) {
      CoarseValueField.Options options = this.compute(arg);
      List list2 = options.getList();
      double dVal = Double.NaN;
      int num = 0;

      for (int num2 = list2.size(); num < num2; num++) {
         if (!set.contains(((CoarseEdge)list2.get(num)).getCore())) {
            double dVal2 = options.get()[num];
            dVal = Double.isNaN(dVal) ? dVal2 : Math.min(dVal, dVal2);
         }
      }

      if (Double.isNaN(dVal)) {
         return null;
      }

      Pair pair2 = this.computePair(arg);
      Stance stance = null;
      double dVal3 = 0.0;
      int num3 = 0;

      for (int num4 = list2.size(); num3 < num4; num3++) {
         Stance stance2 = ((CoarseEdge)list2.get(num3)).getCore();
         if (!set.contains(stance2) && options.get()[num3] <= dVal + 0.5) {
            double dVal4 = this.computeDouble(arg, stance2, pair2);
            if (stance == null || REF.computeInt(dVal4, stance2, dVal3, stance) < 0) {
               stance = stance2;
               dVal3 = dVal4;
            }
         }
      }

      return stance;
   }

   public final Pair<Double, Double> computePair(Stance arg) {
      return new Pair((double)(this.refNext.getIntExtra() - arg.getIntExtra()), (double)(this.refNext.getInt() - arg.getInt()));
   }

   public final double computeDouble(Stance arg, Stance arg2, Pair<Double, Double> pair) {
      return HorizontalPoint3.computeDouble(
         ((Number)pair.getFirst()).doubleValue(),
         ((Number)pair.getSecond()).doubleValue(),
         arg2.getIntExtra() - arg.getIntExtra(),
         arg2.getInt() - arg.getInt()
      );
   }

   @Override
   public boolean matches(@NotNull List<Stance> list) {
      Intrinsics.checkNotNullParameter(list, "");
      return Intrinsics.areEqual(CollectionsKt.lastOrNull(list), this.refNext);
   }

   public static final double computeDouble(CoarseValueField arg, Stance arg2) {
      Intrinsics.checkNotNullParameter(arg2, "");
      return Math.min(
         ((Number)arg.function2.invoke(arg2, SpeedClass.REFNext)).doubleValue(), ((Number)arg.function2.invoke(arg2, SpeedClass.REFAlt)).doubleValue()
      );
   }

   public static final List computeList(CoarseValueField arg, Stance arg2) {
      Intrinsics.checkNotNullParameter(arg2, "");
      Map map2 = arg.mapMain;
      Stance stance = arg2;
      boolean flag = false;
      Object obj = map2.get(stance);
      Object obj2;
      if (obj == null) {
         boolean flag2 = false;
         List list2 = arg.computeList(arg2);
         map2.put(stance, list2);
         obj2 = list2;
      } else {
         obj2 = obj;
      }

      return (List)obj2;
   }

   public static final boolean matches(double d, double e, CoarseValueField.RankedStep arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return arg.getDouble() <= d + e;
   }

   public static final CoarseEdge compute(CoarseValueField.RankedStep arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return arg.get();
   }

   public static final class ChainKey {
      @NotNull
      public final Stance ref;
      @Nullable
      public final Stance refAlt;
      public final int count;

      public ChainKey(@NotNull Stance arg, @Nullable Stance arg2, int i) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         this.ref = arg;
         this.refAlt = arg2;
         this.count = i;
      }

      @NotNull
      public final Stance get() {
         return this.ref;
      }

      @Nullable
      public final Stance getAlt() {
         return this.refAlt;
      }

      public final int getInt() {
         return this.count;
      }

      @NotNull
      public final Stance getNext() {
         return this.ref;
      }

      @Nullable
      public final Stance getMain() {
         return this.refAlt;
      }

      public final int getIntAlt() {
         return this.count;
      }

      @NotNull
      public final CoarseValueField.ChainKey compute(@NotNull Stance arg, @Nullable Stance arg2, int i) {
         Intrinsics.checkNotNullParameter(arg, "");
         return new CoarseValueField.ChainKey(arg, arg2, i);
      }

      public static CoarseValueField.ChainKey compute(CoarseValueField.ChainKey arg, Stance arg2, Stance arg3, int i, int j, Object object) {
         if ((j & 1) != 0) {
            arg2 = arg.ref;
         }

         if ((j & 2) != 0) {
            arg3 = arg.refAlt;
         }

         if ((j & 4) != 0) {
            i = arg.count;
         }

         return arg.compute(arg2, arg3, i);
      }

      @NotNull
      @Override
      public String toString() {
         return "ChainKey(stance=" + this.ref + ", firstStep=" + this.refAlt + ", length=" + this.count + ")";
      }

      @Override
      public int hashCode() {
         int num = this.ref.hashCode();
         num = num * 31 + (this.refAlt == null ? 0 : this.refAlt.hashCode());
         return num * 31 + Integer.hashCode(this.count);
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else if (!(object instanceof CoarseValueField.ChainKey chainKey)) {
            return false;
         } else if (!Intrinsics.areEqual(this.ref, chainKey.ref)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.refAlt, chainKey.refAlt) ? false : this.count == chainKey.count;
         }
      }
   }

   public static final class Companion {
      public Companion() {
      }

      public final int computeInt(double d, @NotNull Stance arg, double e, @NotNull Stance arg2) {
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(arg2, "");
         int num = Double.compare(e, d);
         if (num != 0) {
            return num;
         } else if (arg.getIntSub() != arg2.getIntSub()) {
            return Intrinsics.compare(arg.getIntSub(), arg2.getIntSub());
         } else {
            return arg.getIntExtra() != arg2.getIntExtra()
               ? Intrinsics.compare(arg.getIntExtra(), arg2.getIntExtra())
               : Intrinsics.compare(arg.getInt(), arg2.getInt());
         }
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }

   public static final class Options {
      @NotNull
      public final List<CoarseEdge> list;
      @NotNull
      public final double[] valueArray;

      public Options(@NotNull List<CoarseEdge> list, @NotNull double[] ds) {
         super();
         Intrinsics.checkNotNullParameter(list, "");
         Intrinsics.checkNotNullParameter(ds, "");
         this.list = list;
         this.valueArray = ds;
      }

      @NotNull
      public final List<CoarseEdge> getList() {
         return this.list;
      }

      @NotNull
      public final double[] get() {
         return this.valueArray;
      }
   }

   public static final class RankedStep implements Comparable<CoarseValueField.RankedStep> {
      @Override
      public int compareTo(CoarseValueField.RankedStep other) {
         return Double.compare(this.getDouble(), other.getDouble());
      }
      @NotNull
      public final CoarseEdge ref;
      public final double value;
      public final double valueAlt;
      public final double valueNext;

      public RankedStep(@NotNull CoarseEdge arg, double d, double e, double f) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         this.ref = arg;
         this.value = d;
         this.valueAlt = e;
         this.valueNext = f;
      }

      @NotNull
      public final CoarseEdge get() {
         return this.ref;
      }

      public final double getDouble() {
         return this.value;
      }

      public final double getDoubleAlt() {
         return this.valueAlt;
      }

      public final double getDoubleNext() {
         return this.valueNext;
      }

      public int computeInt(@NotNull CoarseValueField.RankedStep arg) {
         Intrinsics.checkNotNullParameter(arg, "");
         int num = Double.compare(this.valueAlt, arg.valueAlt);
         return num != 0 ? num : CoarseValueField.REF.computeInt(this.valueNext, this.ref.getCore(), arg.valueNext, arg.ref.getCore());
      }
   }

   public static final class ReplanKey {
      public final int count;
      @NotNull
      public final Stance ref;
      @NotNull
      public final List<Pair<VoxelPos, Boolean>> list;

      public ReplanKey(int i, Stance arg, List<Pair<VoxelPos, Boolean>> list) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(list, "");
         this.count = i;
         this.ref = arg;
         this.list = list;
      }

      public final int getIntAlt() {
         return this.count;
      }

      @NotNull
      public final Stance getAlt() {
         return this.ref;
      }

      @NotNull
      public final List<Pair<VoxelPos, Boolean>> getListAlt() {
         return this.list;
      }

      public final int getInt() {
         return this.count;
      }

      @NotNull
      public final Stance get() {
         return this.ref;
      }

      @NotNull
      public final List<Pair<VoxelPos, Boolean>> getList() {
         return this.list;
      }

      @NotNull
      public final CoarseValueField.ReplanKey compute(int i, @NotNull Stance arg, @NotNull List<Pair<VoxelPos, Boolean>> list) {
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(list, "");
         return new CoarseValueField.ReplanKey(i, arg, list, null);
      }

      public static CoarseValueField.ReplanKey compute(CoarseValueField.ReplanKey arg, int i, Stance arg2, List list, int j, Object object) {
         if ((j & 1) != 0) {
            i = arg.count;
         }

         if ((j & 2) != 0) {
            arg2 = arg.ref;
         }

         if ((j & 4) != 0) {
            list = arg.list;
         }

         return arg.compute(i, arg2, list);
      }

      @NotNull
      @Override
      public String toString() {
         return "ReplanKey(template=" + MotionTemplateId.formatText(this.count) + ", from=" + this.ref + ", states=" + this.list + ")";
      }

      @Override
      public int hashCode() {
         int num = MotionTemplateId.computeInt(this.count);
         num = num * 31 + this.ref.hashCode();
         return num * 31 + this.list.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else if (!(object instanceof CoarseValueField.ReplanKey replanKey)) {
            return false;
         } else if (!MotionTemplateId.matches(this.count, replanKey.count)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.ref, replanKey.ref) ? false : Intrinsics.areEqual(this.list, replanKey.list);
         }
      }

      public ReplanKey(int i, Stance arg, List list, DefaultConstructorMarker defaultConstructorMarker) {
         this(i, arg, list);
      }
   }

   public static final class Replanned {
      @Nullable
      public final CoarseEdge ref;

      public Replanned(@Nullable CoarseEdge arg) {
         this.ref = arg;
      }

      @Nullable
      public final CoarseEdge get() {
         return this.ref;
      }
   }
}
