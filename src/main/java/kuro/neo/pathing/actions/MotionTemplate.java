package kuro.neo.pathing.actions;

import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.core.Via;
import kuro.neo.pathing.core.VoxelPos;
import kuro.neo.pathing.launch.BallisticProfile;
import kuro.neo.pathing.launch.BounceArcProbe;
import kuro.neo.pathing.launch.BounceSolution;
import kuro.neo.pathing.launch.JumpArcProbe;
import kuro.neo.pathing.launch.LaunchMode;
import kuro.neo.pathing.launch.LaunchSolution;
import kuro.neo.pathing.launch.LaunchSolver;
import kuro.neo.pathing.launch.Probed2;
import kuro.neo.pathing.world.CellClass;
import kuro.neo.pathing.world.CoarseVoxelView;
import kuro.neo.pathing.world.CoarseVoxelView2;
import kuro.neo.pathing.world.Footing;
import kuro.neo.pathing.world.Medium;
import kuro.neo.pathing.world.edit.Flips;
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MotionTemplate {
   @NotNull
   public static final MotionTemplate.Companion REF = new MotionTemplate.Companion();
   public final int count;
   public final int countAlt;
   public final int countNext;
   public final int countMain;
   @NotNull
   public final String text;
   public final double value;
   @NotNull
   public final List<CellCondition> list;
   @Nullable
   public final MotionTemplate.ArcSpec ref;
   @Nullable
   public final Double doubleVal;
   @Nullable
   public final Via refAlt;
   public final double valueAlt;
   public final double valueNext;
   public final double valueMain;
   public final double valueSub;
   @NotNull
   public final Lazy lazy;
   @NotNull
   public final Lazy lazyAlt;
   @NotNull
   public final Lazy lazyNext;
   @NotNull
   public final Lazy lazyMain;
   public static final double VALUE = 0.05;
   public static final double VALUEAlt = 0.6;
   public static final double VALUENext = 1.8;
   public static final double VALUEMain = 0.7;
   public static final double VALUESub = 0.3;
   public static final double VALUEExtra = 0.7;
   public static final int COUNT = 24;
   @NotNull
   public static final List<VoxelPos> LIST;
   public static final int COUNTAlt = 4;

   public MotionTemplate(
      int i, int j, int k, int l, String string, double d, List<CellCondition> list, MotionTemplate.ArcSpec arg, Double double_, Via arg2, double e
   ) {
      super();
      Intrinsics.checkNotNullParameter(string, "");
      Intrinsics.checkNotNullParameter(list, "");
      this.count = i;
      this.countAlt = j;
      this.countNext = k;
      this.countMain = l;
      this.text = string;
      this.value = d;
      this.list = list;
      this.ref = arg;
      this.doubleVal = double_;
      this.refAlt = arg2;
      this.valueAlt = e;
      if (this.countAlt == 0 && this.countNext == 0 && this.countMain == 0) {
         boolean flag2 = false;
         String str = "Motion template cannot be stationary";
         throw new IllegalArgumentException(str.toString());
      }

      if (!(Math.abs(this.value) <= Double.MAX_VALUE) || !(this.value > 0.0)) {
         boolean flag3 = false;
         String str2 = "Template lower bound must be finite and positive: " + this.value;
         throw new IllegalArgumentException(str2.toString());
      }

      double dVal = this.value;
      double dVal2 = this.doubleVal != null ? this.doubleVal : this.value;
      this.valueNext = Math.min(dVal, dVal2);
      this.valueMain = this.doubleVal != null && this.countNext <= 0.6F ? this.doubleVal : this.value;
      this.valueSub = this.ref == null ? this.valueMain : this.value;
      this.lazy = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> compute(this));
      this.lazyAlt = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> computeList(this));
      this.lazyNext = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> computeAlt(this));
      this.lazyMain = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> computeListAlt(this));
   }

   public MotionTemplate(
      int i,
      int j,
      int k,
      int l,
      String string,
      double d,
      List list,
      MotionTemplate.ArcSpec arg,
      Double double_,
      Via arg2,
      double e,
      int m,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(i, j, k, l, string, d, list, arg, double_, arg2, ((m & 1024) != 0 ? Double.POSITIVE_INFINITY : e), null);
   }

   public final int getIntMain() {
      return this.count;
   }

   public final int getInt() {
      return this.countAlt;
   }

   public final int getIntNext() {
      return this.countNext;
   }

   public final int getIntAlt() {
      return this.countMain;
   }

   @NotNull
   public final String getText() {
      return this.text;
   }

   public final double getDouble() {
      return this.value;
   }

   public final Stance compute(Stance arg) {
      return arg.computeAlt(this.countAlt, this.countNext, this.countMain);
   }

   public final double getDoubleNext() {
      return this.valueNext;
   }

   @Nullable
   public final Integer getInteger() {
      return this.ref != null ? this.ref.getIntegerAlt() : null;
   }

   public final boolean check() {
      return this.ref != null ? this.ref.checkMain() : false;
   }

   public final double computeDoubleAlt(CoarseVoxelView arg, Stance arg2) {
      return arg.computeDouble(arg2.getIntExtra(), arg2.getIntSub() - 1, arg2.getInt());
   }

   public final double computeDoubleNext(CoarseVoxelView arg, Stance arg2) {
      return this.countNext + this.computeDoubleAlt(arg, this.compute(arg2)) - this.computeDoubleAlt(arg, arg2);
   }

   public final boolean matches(CoarseVoxelView arg, Stance arg2) {
      List<CellCondition> list2 = this.list;
      boolean flag2 = false;
      boolean flag3;
      if (list2 instanceof Collection && ((Collection)list2).isEmpty()) {
         flag3 = true;
      } else {
         Iterator iter = list2.iterator();

         while (true) {
            if (!iter.hasNext()) {
               flag3 = true;
               break;
            }

            Object obj = iter.next();
            CellCondition cellCondition = (CellCondition)obj;
            boolean flag4 = false;
            if (!cellCondition.matches(arg, arg2.getIntExtra(), arg2.getIntSub(), arg2.getInt())) {
               flag3 = false;
               break;
            }
         }
      }

      return flag3;
   }

   @Nullable
   public final CoarseEdge computeAlt(@NotNull CoarseVoxelView arg, @NotNull Stance arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      List list2 = Flips.ul.computeList(arg, arg2.getIntExtra(), arg2.getIntSub(), arg2.getInt(), this.getListAlt(), this.getAlt());
      if (list2.isEmpty()) {
         return compute(this, arg, arg2, false, 4, null);
      }

      CoarseEdge coarseEdge = compute(this, arg, arg2, false, 4, null);
      if (coarseEdge != null) {
         CoarseEdge coarseEdge2 = coarseEdge;
         boolean flag2 = false;
         CoarseEdge coarseEdge3 = this.matchesAlt(arg, arg2) ? coarseEdge2 : null;
         if (coarseEdge3 != null) {
            CoarseEdge coarseEdge4 = coarseEdge3;
            flag2 = false;
            return coarseEdge4;
         }
      }

      Flips.Flipped flipped = Flips.ul.compute(arg, list2, this.ref == null, cv -> compute(this, arg2, cv));
      if (flipped == null) {
         return null;
      }

      Flips.Flipped flipped2 = flipped;
      CoarseEdge coarseEdge5 = (CoarseEdge)flipped2.getObject();
      return CoarseEdge.compute(
         coarseEdge5,
         0,
         null,
         null,
         null,
         coarseEdge5.getDoubleAlt() + 0.05 * flipped2.getInt(),
         SetsKt.plus(coarseEdge5.getSetAlt(), flipped2.getMap().keySet()),
         null,
         null,
         false,
         null,
         flipped2.getMap(),
         975,
         null
      );
   }

   public final CoarseEdge compute(CoarseVoxelView arg, Stance arg2, boolean bl) {
      if (!this.matches(arg, arg2)) {
         return bl && this.matchesNext(arg, arg2) ? this.compute(arg, arg2) : null;
      }

      if (this.ref == null) {
         return this.computeDoubleNext(arg, arg2) > this.valueAlt
            ? null
            : compute(this, arg2, this.computeDouble(arg, arg2), null, null, null, false, 56, null);
      }

      MotionTemplate.ArcSpec arcSpec = this.ref;
      double dVal = this.computeDoubleAlt(arg, arg2);
      Integer numObj = arcSpec.getIntegerAlt();
      if (numObj != null) {
         int num = numObj.intValue();
         boolean flag2 = false;
         Probed2 probed2 = BounceArcProbe.compute(
            BounceArcProbe.REF, arg, arg2, this.countAlt, this.countMain, num, this.countNext, arg2.getIntSub() + dVal, arcSpec.getInt(), 0.0, null, 768, null
         );
         if (probed2 == null) {
            return null;
         }

         Probed2 probed22 = probed2;
         return compute(this, arg2, this.value, probed22.getFunction0(), null, (BounceSolution)probed22.getObject(), false, 40, null);
      } else {
         double dVal2 = this.computeDoubleNext(arg, arg2);
         Function1 fn = arcSpec.getFunction1Alt();
         if (fn != null) {
            Function1 fn2 = fn;
            boolean flag3 = false;
            if (!(Boolean)fn2.invoke(dVal2)) {
               return bl ? this.compute(arg, arg2) : null;
            }
         }

         fn = arcSpec.getFunction1();
         boolean flag4 = fn != null ? (Boolean)fn.invoke(dVal2) : false;
         Probed2 probed23 = JumpArcProbe.REF.compute(arg, arg2, this.countAlt, this.countMain, dVal2, arcSpec.getList(), arg2.getIntSub() + dVal, !flag4);
         if (probed23 == null) {
            return bl ? this.compute(arg, arg2) : null;
         }

         Probed2 probed24 = probed23;
         if (((LaunchSolution)probed24.getObject()).getMain().checkNext()
            && Footing.sz.matches(arg, arg2.getIntExtra(), arg2.getIntSub(), arg2.getInt())
            && !this.matches(arg, arg2, (LaunchSolution)probed24.getObject())) {
            return bl ? this.compute(arg, arg2) : null;
         }

         Via via = ((LaunchSolution)probed24.getObject()).getExtra();
         double dVal3 = via != null ? via.computeDouble(this.countAlt, this.countMain, ((LaunchSolution)probed24.getObject()).getDoubleSub()) : 0.0;
         Integer numObj2;
         if (flag4) {
            Integer numObj3 = this.computeInteger(arg, arg2, (LaunchSolution)probed24.getObject());
            if (numObj3 == null) {
               return null;
            }

            numObj2 = numObj3;
         } else {
            numObj2 = null;
         }

         Integer numObj4 = numObj2;
         return compute(
            this,
            arg2,
            this.value + dVal3 / CoarseMoveRates.REF.getDoubleNext() + (numObj4 != null ? numObj4 : 0),
            probed24.getFunction0(),
            (LaunchSolution)probed24.getObject(),
            null,
            numObj4 != null || this.matches(arg, arg2, arcSpec.getList(), (LaunchSolution)probed24.getObject(), dVal2),
            16,
            null
         );
      }
   }

   public static CoarseEdge compute(MotionTemplate arg, CoarseVoxelView arg2, Stance arg3, boolean bl, int i, Object object) {
      if ((i & 4) != 0) {
         bl = true;
      }

      return arg.compute(arg2, arg3, bl);
   }

   public final Integer computeInteger(CoarseVoxelView arg, Stance arg2, LaunchSolution arg3) {
      if (Footing.sz.matches(arg, arg2.getIntExtra(), arg2.getIntSub(), arg2.getInt())
         && !CoarseVoxelView2.matches(arg, arg2.getIntExtra() - Integer.signum(this.countAlt), arg2.getIntSub(), arg2.getInt() - Integer.signum(this.countMain))
         )
       {
         return null;
      }

      BallisticProfile ballisticProfile = BallisticProfile.REF.get();
      int num = ballisticProfile.computeInt(0.0, 0.7, arg3.getMain().checkAlt(), 24);
      Integer numObj = num;
      int num2 = numObj.intValue();
      boolean flag2 = false;
      return ballisticProfile.computeDouble(0.0, num2, arg3.getMain().checkAlt()) >= arg3.getDouble_10() - arg3.getDoubleCore() ? numObj : null;
   }

   public final boolean matchesNext(CoarseVoxelView arg, Stance arg2) {
      List<CellCondition> list2 = this.list;
      boolean flag2 = false;
      boolean flag3;
      if (list2 instanceof Collection && ((Collection)list2).isEmpty()) {
         flag3 = true;
      } else {
         Iterator iter = list2.iterator();

         while (true) {
            if (!iter.hasNext()) {
               flag3 = true;
               break;
            }

            label48: {
               Object obj = iter.next();
               CellCondition cellCondition = (CellCondition)obj;
               boolean flag4 = false;
               if (!cellCondition.matches(arg, arg2.getIntExtra(), arg2.getIntSub(), arg2.getInt())) {
                  List list3 = cellCondition.getListAlt();
                  boolean flag5 = false;
                  if (list3 instanceof Collection && ((Collection)list3).isEmpty()) {
                     flag3 = false;
                  } else {
                     label64: {
                        for (Object obj2 : list3) {
                           VoxelPos voxelPos = (VoxelPos)obj2;
                           boolean flag6 = false;
                           if (arg.computeSub(arg2.getIntExtra() + voxelPos.getIntExtra(), arg2.getIntSub() + voxelPos.getIntAlt(), arg2.getInt() + voxelPos.getInt())
                              == CellClass.rz) {
                              flag3 = true;
                              break label64;
                           }
                        }

                        flag3 = false;
                     }
                  }

                  if (!flag3) {
                     flag3 = false;
                     break label48;
                  }
               }

               flag3 = true;
            }

            if (!flag3) {
               flag3 = false;
               break;
            }
         }
      }

      return flag3;
   }

   public final boolean matches(CoarseVoxelView arg, Stance arg2, LaunchSolution arg3) {
      Footing.Holds holds = Footing.sz.compute(arg, arg2);
      if (holds.check()) {
         return false;
      }

      Via via = arg3.getExtra();
      double dVal = via != null ? via.getDoubleNext() : this.countAlt;
      via = arg3.getExtra();
      double dVal2 = via != null ? via.getDoubleAlt() : this.countMain;
      double dVal3 = Math.hypot(dVal, dVal2);
      if (dVal3 == 0.0) {
         return true;
      }

      double dVal4 = dVal / dVal3;
      double dVal5 = dVal2 / dVal3;
      double dVal6 = arg2.getIntExtra() + 0.5 + dVal4 * arg3.getDoubleEx() - dVal5 * arg3.getDoubleSub();
      double dVal7 = arg2.getInt() + 0.5 + dVal5 * arg3.getDoubleEx() + dVal4 * arg3.getDoubleSub();
      return !Double.isNaN(holds.computeDouble(dVal6, dVal7));
   }

   public final CoarseEdge compute(CoarseVoxelView arg, Stance arg2) {
      if (this.ref != null) {
         MotionTemplate.ArcSpec arcSpec = this.ref;
         MotionTemplate.ArcSpec arcSpec2 = arcSpec;
         boolean flag2 = false;
         MotionTemplate.ArcSpec arcSpec3 = arcSpec2.getIntegerAlt() == null ? arcSpec : null;
         if (arcSpec3 != null) {
            MotionTemplate.ArcSpec arcSpec4 = arcSpec3;
            Stance stance = this.compute(arg2);
            if (!Footing.sz.matches(arg, arg2.getIntExtra(), arg2.getIntSub(), arg2.getInt())
               && !Footing.sz.matches(arg, stance.getIntExtra(), stance.getIntSub(), stance.getInt())) {
               return null;
            }

            JumpArcProbe jumpArcProbe = JumpArcProbe.REF;
            List list2 = arcSpec4.getList();
            Function1 fn = arcSpec4.getFunction1Alt();
            if (fn == null) {
               fn = val -> matches((Double)val);
            }

            Probed2 probed2 = jumpArcProbe.compute(arg, arg2, stance, list2, fn);
            if (probed2 == null) {
               return null;
            }

            Probed2 probed22 = probed2;
            Function1 fn2 = arcSpec4.getFunction1();
            Integer numObj;
            if (fn2 != null ? (Boolean)fn2.invoke(this.computeDoubleNext(arg, arg2)) : false) {
               Integer numObj2 = this.computeInteger(arg, arg2, (LaunchSolution)probed22.getObject());
               if (numObj2 == null) {
                  return null;
               }

               numObj = numObj2;
            } else {
               numObj = null;
            }

            Integer numObj3 = numObj;
            return compute(
               this,
               arg2,
               this.value + (numObj3 != null ? numObj3 : 0),
               probed22.getFunction0(),
               (LaunchSolution)probed22.getObject(),
               null,
               numObj3 != null || this.matches(arg, arg2, arcSpec4.getList(), (LaunchSolution)probed22.getObject(), this.countNext),
               16,
               null
            );
         }
      }

      return null;
   }

   public final double computeDouble(CoarseVoxelView arg, Stance arg2) {
      return this.doubleVal != null && this.computeDoubleNext(arg, arg2) <= 0.6F ? this.doubleVal : this.value;
   }

   public final CoarseEdge compute(Stance arg, double d, Function0<? extends LongOpenHashSet> function0, LaunchSolution arg2, BounceSolution arg3, boolean bl) {
      CoarseEdge coarseEdge;
      int num = this.count;
      Stance stance = this.compute(arg);
      String str = this.text;
      Set set2 = (Set)(new LazyReadSet(() -> computeSet(this, function0, arg)));
      Via via = this.refAlt;
      if (this.refAlt == null) {
         via = arg2 != null ? arg2.getExtra() : null;
      }

      coarseEdge = new CoarseEdge(num, arg, stance, str, d, set2, arg2, arg3, bl, via, null, 1024, null);
      return coarseEdge;
   }

   public static CoarseEdge compute(
      MotionTemplate arg, Stance arg2, double d, Function0 function0, LaunchSolution arg3, BounceSolution arg4, boolean bl, int i, Object object
   ) {
      if ((i & 8) != 0) {
         arg3 = null;
      }

      if ((i & 16) != 0) {
         arg4 = null;
      }

      if ((i & 32) != 0) {
         bl = true;
      }

      return arg.compute(arg2, d, function0, arg3, arg4, bl);
   }

   public final boolean matches(CoarseVoxelView arg, Stance arg2, List<? extends LaunchMode> list, LaunchSolution arg3, double d) {
      return this.matches(
         CoarseVoxelView2.matches(arg, arg2.getIntExtra() - Integer.signum(this.countAlt), arg2.getIntSub(), arg2.getInt() - Integer.signum(this.countMain)),
         arg2,
         list,
         arg3,
         d
      );
   }

   public final boolean matches(boolean bl, Stance arg, List<? extends LaunchMode> list, LaunchSolution arg2, double d) {
      if (this.ref != null ? this.ref.checkMain() : false) {
         return false;
      }

      BallisticProfile ballisticProfile = BallisticProfile.REF.get();
      double dVal = 0.7 + (bl ? 1.0 : 0.0);
      return arg2.getDouble_10() - arg2.getDoubleCore() <= computeDouble(ballisticProfile, dVal, arg2.getMain().checkAlt())
         ? true
         : !LaunchSolver.computeList(
               LaunchSolver.REF,
               arg,
               this.compute(arg),
               list,
               lm -> computeDouble(ballisticProfile, dVal, (LaunchMode)lm),
               null,
               d,
               null,
               false,
               null,
               0.0,
               arg2.getDouble_12(),
               null,
               null,
               0,
               false,
               31696,
               null
            )
            .isEmpty();
   }

   public final double getDoubleMain() {
      return this.valueMain;
   }

   public final double getDoubleAlt() {
      return this.valueSub;
   }

   @Nullable
   public final StampProgram getNext() {
      MotionTemplate.ArcSpec arcSpec = this.ref;
      if ((arcSpec != null ? arcSpec.getIntegerAlt() : null) == null && (arcSpec != null ? !arcSpec.checkAlt() : true)) {
         Set set2 = new java.util.HashSet(this.list);
         boolean flag2 = false;
         Iterable items = set2;
         ArrayList list2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(set2, 10));
         int num = 0;

         for (Object obj : items) {
            CellCondition cellCondition = (CellCondition)obj;
            ArrayList list3 = list2;
            boolean flag3 = false;
            StampProgram.Clause clause = StampProgram.Clause.REF.compute(CollectionsKt.distinct(cellCondition.getListAlt()), view -> matches(cellCondition, (CoarseVoxelView)view));
            if (clause == null) {
               return null;
            }

            list3.add(clause);
         }

         List list4 = list2;
         set2 = new LinkedHashSet();
         VoxelPos[] voxelPosArr = new VoxelPos[]{
            new VoxelPos(0, -1, 0),
            new VoxelPos(0, -2, 0),
            new VoxelPos(this.countAlt, this.countNext - 1, this.countMain),
            new VoxelPos(this.countAlt, this.countNext - 2, this.countMain)
         };
         List list5 = CollectionsKt.listOf(voxelPosArr);
         if (arcSpec == null) {
            if (this.doubleVal != null || Math.abs(this.valueAlt) <= Double.MAX_VALUE) {
               set2.addAll(list5);
            }

            return new StampProgram(list4, set2, null, null, new int[0], CollectionsKt.emptyList());
         } else {
            set2.addAll(list5);
            double dVal = this.countNext;
            Function1 fn = arcSpec.getFunction1();
            if (fn != null ? (Boolean)fn.invoke(dVal) : false) {
               return null;
            }

            fn = arcSpec.getFunction1Alt();
            if (fn != null ? !(Boolean)fn.invoke(dVal) : false) {
               return new StampProgram(list4, set2, CollectionsKt.emptyList(), null, new int[0], CollectionsKt.emptyList());
            }

            num = -Integer.signum(this.countAlt);
            int num2 = -Integer.signum(this.countMain);
            Iterable items2 = (Iterable)(new IntRange(-2, 1));
            boolean flag4 = false;
            Iterable items3 = items2;
            ArrayList list6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items2, 10));
            boolean flag5 = false;
            Iterator iter = items3.iterator();

            while (iter.hasNext()) {
               int num3 = ((IntIterator)iter).nextInt();
               int num4 = num3;
               ArrayList list7 = list6;
               boolean flag6 = false;
               list7.add(new VoxelPos(num, num4, num2));
            }

            List list8 = list6;
            final int capDx = num;
            StampProgram.Clause clause2 = StampProgram.Clause.REF.compute(list8, view -> matches(capDx, num2, (CoarseVoxelView)view));
            if (clause2 == null) {
               return null;
            }

            StampProgram.Clause clause3 = clause2;
            set2.addAll(list8);
            Stance stance = new Stance(0, 0, 0);
            items3 = JumpArcProbe.REF.computeList(this.countAlt, this.countMain, dVal, arcSpec.getList());
            List list9 = ((List)items3).isEmpty() ? CollectionsKt.emptyList() : JumpArcProbe.REF.computeListNext(this.countAlt, this.countMain, dVal, arcSpec.getList());
            Iterable items4 = CollectionsKt.plus(
               CollectionsKt.plus(items3, list9), JumpArcProbe.REF.computeListAlt(this.countAlt, this.countMain, dVal, arcSpec.getList())
            );
            boolean flag7 = false;
            Iterable items5 = items4;
            ArrayList obj2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items4, 10));
            int num5 = 0;

            for (Object obj3 : items5) {
               JumpArcProbe.Footprint footprint = (JumpArcProbe.Footprint)obj3;
               ArrayList list10 = obj2;
               boolean flag8 = false;
               list10.add(compute(this, stance, arcSpec, dVal, footprint));
            }

            List list11 = obj2;
            JumpArcProbe.Footprint footprint2 = (JumpArcProbe.Footprint)CollectionsKt.firstOrNull(items3);
            List list12 = footprint2 != null ? footprint2.getListNext() : null;
            if (list12 == null) {
               list12 = CollectionsKt.emptyList();
            }

            List list13 = list12;
            LinkedHashMap map = new LinkedHashMap();
            int num6 = 0;
            num5 = list13.size();
            int[] numArr = new int[num5];

            while (num6 < num5) {
               int num7 = num6;
               int[] numArr2 = numArr;
               int num8 = num7;
               Map map2 = map;
               Pair pair = TuplesKt.to(((VoxelPos)list13.get(num7)).getIntExtra(), ((VoxelPos)list13.get(num7)).getInt());
               boolean flag9 = false;
               Object obj4 = map2.get(pair);
               Object obj5;
               if (obj4 == null) {
                  int num9 = num7;
                  int[] numArr3 = numArr;
                  boolean flag10 = false;
                  Integer numObj = map.size();
                  numArr2 = numArr3;
                  num8 = num9;
                  Integer numObj2 = numObj;
                  map2.put(pair, numObj2);
                  obj5 = numObj2;
               } else {
                  obj5 = obj4;
               }

               numArr2[num8] = ((Number)obj5).intValue();
               num6++;
            }

            int[] numArr4 = numArr;
            Set set3 = map.keySet();
            Intrinsics.checkNotNullExpressionValue(set3, "");
            Iterable items6 = set3;
            boolean flag11 = false;
            Iterable items7 = items6;
            ArrayList list14 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items6, 10));
            boolean flag12 = false;

            for (Object obj6 : items7) {
               Pair pair2 = (Pair)obj6;
               ArrayList list15 = list14;
               boolean flag13 = false;
               int num10 = ((Number)pair2.component1()).intValue();
               int num11 = ((Number)pair2.component2()).intValue();
               Iterable items8 = JumpArcProbe.REF.computeList(this.countAlt, this.countMain, dVal, arcSpec.getList(), num10, num11);
               boolean flag14 = false;
               Iterable items9 = items8;
               ArrayList list16 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items8, 10));
               boolean flag15 = false;

               for (Object obj7 : items9) {
                  JumpArcProbe.Footprint footprint3 = (JumpArcProbe.Footprint)obj7;
                  ArrayList list17 = list16;
                  boolean flag16 = false;
                  list17.add(compute(this, stance, arcSpec, dVal, footprint3));
               }

               list15.add(list16);
            }

            obj2 = list14;
            return new StampProgram(list4, set2, list11, clause3, numArr4, obj2);
         }
      } else {
         return null;
      }
   }

   @NotNull
   public final CoarseEdge compute(@NotNull CoarseVoxelView arg, @NotNull Stance arg2, @Nullable StampProgram.Candidate arg3, boolean bl) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      MotionTemplate.ArcSpec arcSpec = this.ref;
      if (arcSpec != null && arg3 != null) {
         double dVal = this.countNext;
         return compute(this, arg2, arg3.getDouble(), () -> computeLongOpenHashSet(arg, arg2, this, dVal, arcSpec), arg3.get(), null, bl ? arg3.check() : arg3.checkAlt(), 16, null);
      } else {
         return compute(this, arg2, this.valueMain, null, null, null, false, 56, null);
      }
   }

   @NotNull
   public final int[] get() {
      Lazy lazy2 = this.lazy;
      return (int[])lazy2.getValue();
   }

   public final List<VoxelPos> getListAlt() {
      Lazy lazy2 = this.lazyAlt;
      return (List<VoxelPos>)lazy2.getValue();
   }

   public final boolean matchesAlt(CoarseVoxelView arg, Stance arg2) {
      if ((this.countAlt == 0 || this.countMain == 0) && (this.countAlt != 0 || this.countMain != 0)) {
         Stance stance = this.compute(arg2);
         double dVal = Math.max(arg2.getIntSub(), stance.getIntSub()) + 0.6;
         double dVal2 = Math.min(arg2.getIntSub(), stance.getIntSub()) + 1.8;
         if (dVal >= dVal2) {
            return true;
         }

         boolean flag2 = this.countAlt != 0;
         double dVal3 = (flag2 ? Math.min(arg2.getIntExtra(), stance.getIntExtra()) : Math.min(arg2.getInt(), stance.getInt())) + 0.5 - 0.3;
         double dVal4 = (flag2 ? Math.max(arg2.getIntExtra(), stance.getIntExtra()) : Math.max(arg2.getInt(), stance.getInt())) + 0.5 + 0.3;
         int num = flag2 ? arg2.getInt() : arg2.getIntExtra();
         ArrayList list2 = new ArrayList();
         int num2 = (int)Math.floor(dVal3);
         int num3 = (int)Math.floor(dVal4);
         if (num2 <= num3) {
            while (true) {
               int num4 = num - 1;
               int num5 = num + 1;
               if (num4 <= num5) {
                  while (true) {
                     int num6 = (int)Math.floor(dVal);
                     int num7 = (int)Math.floor(dVal2);
                     if (num6 <= num7) {
                        while (true) {
                           int num8 = flag2 ? num2 : num4;
                           int num9 = flag2 ? num4 : num2;
                           if (arg.compute(num8, num6, num9) != Medium.tB) {
                              double[] dValArr = arg.computeAux(num8, num6, num9);
                              if (dValArr != null) {
                                 double[] dValArr2 = dValArr;
                                 int num10 = dValArr2.length + -1;
                                 byte byteVal = 0;
                                 int num11 = ProgressionUtilKt.getProgressionLastElement(0, num10, 6);
                                 if (byteVal <= num11) {
                                    while (true) {
                                       double dVal5 = flag2 ? dValArr2[byteVal] + num8 : dValArr2[byteVal + 2] + num9;
                                       double dVal6 = flag2 ? dValArr2[byteVal + 3] + num8 : dValArr2[byteVal + 5] + num9;
                                       if (!(dVal6 <= dVal3) && !(dVal5 >= dVal4) && !(dValArr2[byteVal + 4] + num6 <= dVal) && !(dValArr2[byteVal + 1] + num6 >= dVal2)) {
                                          Collection coll = list2;
                                          if (flag2) {
                                             double[] dValArr3 = new double[]{dValArr2[byteVal + 2] + num9, dValArr2[byteVal + 5] + num9};
                                             dValArr = dValArr3;
                                          } else {
                                             double[] dValArr4 = new double[]{dValArr2[byteVal] + num8, dValArr2[byteVal + 3] + num8};
                                             dValArr = dValArr4;
                                          }

                                          coll.add(dValArr);
                                       }

                                       if (byteVal == num11) {
                                          break;
                                       }

                                       byteVal += 6;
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

                     if (num4 == num5) {
                        break;
                     }

                     num4++;
                  }
               }

               if (num2 == num3) {
                  break;
               }

               num2++;
            }
         }

         List list3 = list2;
         boolean flag3 = false;
         if (list3.size() > 1) {
            CollectionsKt.sortWith(list3, new MotionTemplate$Part());
         }

         Collection coll2 = list2;
         double[] dValArr5 = new double[]{num + 2.0, num + 3.0};
         coll2.add(dValArr5);
         double dVal7 = num - 1.0;
         Iterator iter = list2.iterator();
         Intrinsics.checkNotNullExpressionValue(iter, "");

         while (iter.hasNext()) {
            double[] dValArr6 = (double[])iter.next();
            Intrinsics.checkNotNullExpressionValue(dValArr6, "");
            double[] dValArr7 = dValArr6;
            double dVal8 = dValArr7[0] - dVal7;
            if (dVal8 >= 0.7 && dValArr7[0] - 0.35 >= num && dVal7 + 0.35 <= num + 1) {
               return true;
            }

            dVal7 = Math.max(dVal7, dValArr7[1]);
         }

         return false;
      } else {
         return true;
      }
   }

   @NotNull
   public final List<VoxelPos> computeList(@NotNull Stance arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      Iterable items = this.getListAlt();
      boolean flag2 = false;
      Iterable items2 = items;
      ArrayList list2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
      boolean flag3 = false;

      for (Object obj : items2) {
         VoxelPos voxelPos = (VoxelPos)obj;
         ArrayList list3 = list2;
         boolean flag4 = false;
         list3.add(new VoxelPos(arg.getIntExtra() + voxelPos.getIntExtra(), arg.getIntSub() + voxelPos.getIntAlt(), arg.getInt() + voxelPos.getInt()));
      }

      return list2;
   }

   @NotNull
   public final List<VoxelPos> computeList(@NotNull Stance arg, @NotNull Set<VoxelPos> set) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(set, "");
      Iterable items = this.computeList(arg);
      boolean flag2 = false;
      Iterable items2 = items;
      ArrayList list2 = new ArrayList();
      boolean flag3 = false;

      for (Object obj : items2) {
         VoxelPos voxelPos = (VoxelPos)obj;
         boolean flag4 = false;
         if (set.contains(voxelPos)) {
            list2.add(obj);
         }
      }

      return list2;
   }

   public final int[] getAlt() {
      Lazy lazy2 = this.lazyNext;
      return (int[])lazy2.getValue();
   }

   @NotNull
   public final List<VoxelPos> getList() {
      Lazy lazy2 = this.lazyMain;
      return (List<VoxelPos>)lazy2.getValue();
   }

   public static final double computeDouble(BallisticProfile arg, double d, boolean bl) {
      return arg.computeDouble(0.0, arg.computeInt(0.0, d, bl, 24), bl);
   }

   public static final StampProgram.Candidate compute(MotionTemplate arg, Stance arg2, MotionTemplate.ArcSpec arg3, double d, JumpArcProbe.Footprint arg4) {
      LaunchSolution launchSolution = arg4.get();
      List list2 = arg4.getListAlt();
      List list3 = arg4.getListNext();
      double dVal = arg.value;
      Via via = arg4.get().getExtra();
      return new StampProgram.Candidate(
         launchSolution,
         list2,
         list3,
         dVal
            + (via != null ? via.computeDouble(arg.countAlt, arg.countMain, arg4.get().getDoubleSub()) : 0.0) / CoarseMoveRates.REF.getDoubleNext(),
         arg.matches(false, arg2, arg3.getList(), arg4.get(), d),
         arg.matches(true, arg2, arg3.getList(), arg4.get(), d),
         arg4.getList()
      );
   }

   public static final void apply(int[] is, int i, int j, int k) {
      is[0] = Math.min(is[0], i);
      is[1] = Math.min(is[1], j);
      is[2] = Math.min(is[2], k);
      is[3] = Math.max(is[3], i);
      is[4] = Math.max(is[4], j);
      is[5] = Math.max(is[5], k);
   }

   public static final CoarseEdge compute(MotionTemplate arg, Stance arg2, CoarseVoxelView arg3) {
      Intrinsics.checkNotNullParameter(arg3, "");
      CoarseEdge coarseEdge = arg.compute(arg3, arg2, false);
      if (coarseEdge != null) {
         CoarseEdge coarseEdge2 = coarseEdge;
         boolean flag2 = false;
         coarseEdge = arg.matchesAlt(arg3, arg2) ? coarseEdge2 : null;
      } else {
         coarseEdge = null;
      }

      return coarseEdge;
   }

   public static final boolean matches(double d) {
      return true;
   }

   public static final Set computeSet(MotionTemplate arg, Function0 function0, Stance arg2) {
      Set set2 = SetsKt.createSetBuilder();
      Set set3 = set2;
      boolean flag2 = false;
      Iterable items = arg.getList();
      boolean flag3 = false;

      for (Object obj : items) {
         VoxelPos voxelPos = (VoxelPos)obj;
         boolean flag4 = false;
         set3.add(new VoxelPos(arg2.getIntExtra() + voxelPos.getIntExtra(), arg2.getIntSub() + voxelPos.getIntAlt(), arg2.getInt() + voxelPos.getInt()));
      }

      if (function0 != null) {
         Function0 function02 = function0;
         boolean flag5 = false;
         LongIterator longIterator = ((LongOpenHashSet)function02.invoke()).iterator();
         Intrinsics.checkNotNullExpressionValue(longIterator, "");
         LongIterator longIterator2 = longIterator;

         while (longIterator2.hasNext()) {
            long longVal = longIterator2.nextLong();
            set3.add(new VoxelPos(BlockPos.unpackLongX(longVal), BlockPos.unpackLongY(longVal), BlockPos.unpackLongZ(longVal)));
         }
      }

      return SetsKt.build(set2);
   }

   public static final double computeDouble(BallisticProfile arg, double d, LaunchMode arg2) {
      Intrinsics.checkNotNullParameter(arg2, "");
      return computeDouble(arg, d, arg2.checkAlt());
   }

   public static final boolean matches(CellCondition arg, CoarseVoxelView arg2) {
      Intrinsics.checkNotNullParameter(arg2, "");
      return arg.matches(arg2, 0, 0, 0);
   }

   public static final boolean matches(int i, int j, CoarseVoxelView arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return CoarseVoxelView2.matches(arg, i, 0, j);
   }

   public static final LongOpenHashSet computeLongOpenHashSet(CoarseVoxelView arg, Stance arg2, MotionTemplate arg3, double d, MotionTemplate.ArcSpec arg4) {
      Probed2 probed2 = JumpArcProbe.compute(JumpArcProbe.REF, arg, arg2, arg3.countAlt, arg3.countMain, d, arg4.getList(), arg2.getIntSub(), false, 128, null);
      if (probed2 != null) {
         Function0 function02 = probed2.getFunction0();
         if (function02 != null) {
            LongOpenHashSet longOpenHashSet = (LongOpenHashSet)function02.invoke();
            if (longOpenHashSet != null) {
               return longOpenHashSet;
            }
         }
      }

      return new LongOpenHashSet();
   }

   public static final int[] compute(MotionTemplate arg) {
      int[] numArr = new int[]{0, -1, 0, 0, 1, 0};
      int[] numArr2 = numArr;
      Iterable items = arg.list;
      boolean flag2 = false;

      for (Object obj : items) {
         CellCondition cellCondition = (CellCondition)obj;
         boolean flag3 = false;
         Iterable items2 = cellCondition.getListAlt();
         boolean flag4 = false;

         for (Object obj2 : items2) {
            VoxelPos voxelPos = (VoxelPos)obj2;
            boolean flag5 = false;
            apply(numArr2, voxelPos.getIntExtra(), voxelPos.getIntAlt(), voxelPos.getInt());
         }

         items2 = cellCondition.getList();
         flag4 = false;

         for (Object obj3 : items2) {
            VoxelPos voxelPos2 = (VoxelPos)obj3;
            boolean flag6 = false;
            apply(numArr2, voxelPos2.getIntExtra(), voxelPos2.getIntAlt(), voxelPos2.getInt());
         }
      }

      if (arg.ref != null) {
         MotionTemplate.ArcSpec arcSpec = arg.ref;
         boolean flag7 = false;
         int num = Math.min(0, arg.countAlt) - 1;
         int num2 = arg.countNext;
         Integer numObj = arcSpec.getIntegerAlt();
         int num3 = -(numObj != null ? numObj : 0);
         byte byteVal = 0;
         apply(numArr2, num, Math.min(num2, Math.min(num3, byteVal)) - 2, Math.min(0, arg.countMain) - 1);
         apply(numArr2, Math.max(0, arg.countAlt) + 1, 4, Math.max(0, arg.countMain) + 1);
      }

      return numArr2;
   }

   public static final List computeList(MotionTemplate arg) {
      int num = Math.max(Math.abs(arg.countAlt), Math.abs(arg.countMain));
      LinkedHashSet set2 = new LinkedHashSet();
      int num2 = 0;
      if (num2 <= num) {
         while (true) {
            set2.add(
               TuplesKt.to(
                  num == 0 ? 0 : MathKt.roundToInt((double)arg.countAlt * num2 / num), num == 0 ? 0 : MathKt.roundToInt((double)arg.countMain * num2 / num)
               )
            );
            if (num2 == num) {
               break;
            }

            num2++;
         }
      }

      if (Math.abs(arg.countAlt) == 1 && Math.abs(arg.countMain) == 1) {
         set2.add(TuplesKt.to(arg.countAlt, 0));
         set2.add(TuplesKt.to(0, arg.countMain));
      }

      num2 = Math.max(0, arg.countNext) + (arg.ref == null ? 1 : 2);
      Iterable items = set2;
      boolean flag2 = false;
      Iterable items2 = items;
      ArrayList list2 = new ArrayList();
      boolean flag3 = false;

      for (Object obj : items2) {
         Pair pair = (Pair)obj;
         boolean flag4 = false;
         int num3 = ((Number)pair.component1()).intValue();
         int num4 = ((Number)pair.component2()).intValue();
         Iterable items3 = (Iterable)(new IntRange(Math.min(0, arg.countNext) - 1, num2));
         boolean flag5 = false;
         Iterable items4 = items3;
         ArrayList list3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items3, 10));
         boolean flag6 = false;
         Iterator iter = items4.iterator();

         while (iter.hasNext()) {
            int num5 = ((IntIterator)iter).nextInt();
            int num6 = num5;
            ArrayList list4 = list3;
            boolean flag7 = false;
            list4.add(new VoxelPos(num3, num6, num4));
         }

         ArrayList list5 = list3;
         CollectionsKt.addAll(list2, list5);
      }

      return list2;
   }

   public static final int[] computeAlt(MotionTemplate arg) {
      int[] numArr = new int[6];
      Iterable items = arg.getListAlt();
      byte byteVal = 0;
      int[] numArr2 = numArr;
      Iterator iter = items.iterator();
      if (!iter.hasNext()) {
         throw new NoSuchElementException();
      }

      VoxelPos voxelPos = (VoxelPos)iter.next();
      int num = 0;
      int num2 = voxelPos.getIntExtra();

      while (iter.hasNext()) {
         VoxelPos voxelPos2 = (VoxelPos)iter.next();
         boolean flag2 = false;
         num = voxelPos2.getIntExtra();
         if (num2 > num) {
            num2 = num;
         }
      }

      int num3 = num2;
      numArr2[byteVal] = num3;
      items = arg.getListAlt();
      byteVal = 1;
      numArr2 = numArr;
      iter = items.iterator();
      if (!iter.hasNext()) {
         throw new NoSuchElementException();
      }

      voxelPos = (VoxelPos)iter.next();
      int num4 = 0;
      int num5 = voxelPos.getIntAlt();

      while (iter.hasNext()) {
         VoxelPos voxelPos3 = (VoxelPos)iter.next();
         boolean flag3 = false;
         num4 = voxelPos3.getIntAlt();
         if (num5 > num4) {
            num5 = num4;
         }
      }

      num3 = num5;
      numArr2[byteVal] = num3;
      items = arg.getListAlt();
      byteVal = 2;
      numArr2 = numArr;
      iter = items.iterator();
      if (!iter.hasNext()) {
         throw new NoSuchElementException();
      }

      voxelPos = (VoxelPos)iter.next();
      int num6 = 0;
      int num7 = voxelPos.getInt();

      while (iter.hasNext()) {
         VoxelPos voxelPos4 = (VoxelPos)iter.next();
         boolean flag4 = false;
         num6 = voxelPos4.getInt();
         if (num7 > num6) {
            num7 = num6;
         }
      }

      num3 = num7;
      numArr2[byteVal] = num3;
      items = arg.getListAlt();
      byteVal = 3;
      numArr2 = numArr;
      iter = items.iterator();
      if (!iter.hasNext()) {
         throw new NoSuchElementException();
      }

      voxelPos = (VoxelPos)iter.next();
      int num8 = 0;
      int num9 = voxelPos.getIntExtra();

      while (iter.hasNext()) {
         VoxelPos voxelPos5 = (VoxelPos)iter.next();
         boolean flag5 = false;
         num8 = voxelPos5.getIntExtra();
         if (num9 < num8) {
            num9 = num8;
         }
      }

      num3 = num9;
      numArr2[byteVal] = num3;
      items = arg.getListAlt();
      byteVal = 4;
      numArr2 = numArr;
      iter = items.iterator();
      if (!iter.hasNext()) {
         throw new NoSuchElementException();
      }

      voxelPos = (VoxelPos)iter.next();
      int num10 = 0;
      int num11 = voxelPos.getIntAlt();

      while (iter.hasNext()) {
         VoxelPos voxelPos6 = (VoxelPos)iter.next();
         boolean flag6 = false;
         num10 = voxelPos6.getIntAlt();
         if (num11 < num10) {
            num11 = num10;
         }
      }

      num3 = num11;
      numArr2[byteVal] = num3;
      items = arg.getListAlt();
      byteVal = 5;
      numArr2 = numArr;
      iter = items.iterator();
      if (!iter.hasNext()) {
         throw new NoSuchElementException();
      }

      voxelPos = (VoxelPos)iter.next();
      int num12 = 0;
      int num13 = voxelPos.getInt();

      while (iter.hasNext()) {
         VoxelPos voxelPos7 = (VoxelPos)iter.next();
         boolean flag7 = false;
         num12 = voxelPos7.getInt();
         if (num13 < num12) {
            num13 = num12;
         }
      }

      num3 = num13;
      numArr2[byteVal] = num3;
      return numArr;
   }

   public static final List computeListAlt(MotionTemplate arg) {
      List list2 = CollectionsKt.createListBuilder();
      List list3 = list2;
      boolean flag2 = false;
      list3.addAll(LIST);
      Iterable items = arg.list;
      boolean flag3 = false;

      for (Object obj : items) {
         CellCondition cellCondition = (CellCondition)obj;
         boolean flag4 = false;
         list3.addAll(cellCondition.getListAlt());
         list3.addAll(cellCondition.getList());
      }

      if (arg.ref != null) {
         MotionTemplate.ArcSpec arcSpec = arg.ref;
         boolean flag5 = false;
         int num = Math.max(Math.abs(arg.countAlt), Math.abs(arg.countMain));
         int num2 = 0;
         if (num2 <= num) {
            while (true) {
               int num3 = num == 0 ? 0 : MathKt.roundToInt((double)arg.countAlt * num2 / num);
               int num4 = num == 0 ? 0 : MathKt.roundToInt((double)arg.countMain * num2 / num);
               int num5 = arg.countNext;
               Integer numObj = arcSpec.getIntegerAlt();
               int num6 = -(numObj != null ? numObj : 0);
               byte byteVal = 0;
               int num7 = Math.min(num5, Math.min(num6, byteVal)) - 2;

               for (int num8 = num7; num8 < 5; num8++) {
                  for (int num9 = -1; num9 < 2; num9++) {
                     for (int num10 = -1; num10 < 2; num10++) {
                        list3.add(new VoxelPos(num3 + num9, num8, num4 + num10));
                     }
                  }
               }

               if (num2 == num) {
                  break;
               }

               num2++;
            }
         }
      }

      return CollectionsKt.build(list2);
   }

   public MotionTemplate(
      int i,
      int j,
      int k,
      int l,
      String string,
      double d,
      List list,
      MotionTemplate.ArcSpec arg,
      Double double_,
      Via arg2,
      double e,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(i, j, k, l, string, d, list, arg, double_, arg2, e);
   }

   static {
      VoxelPos[] voxelPosArr = new VoxelPos[]{new VoxelPos(0, -1, 0), new VoxelPos(0, 0, 0), new VoxelPos(0, 1, 0)};
      LIST = CollectionsKt.listOf(voxelPosArr);
   }

   public static final class ArcSpec {
      @NotNull
      public final List<LaunchMode> list;
      @Nullable
      public final Integer integer;
      public final int count;
      @Nullable
      public final Function1<Double, Boolean> function1;
      public final boolean flag;
      @Nullable
      public final Function1<Double, Boolean> function1Alt;
      public final boolean flagAlt;

      public ArcSpec(
         @NotNull List<? extends LaunchMode> list,
         @Nullable Integer integer,
         int i,
         @Nullable Function1<? super Double, Boolean> function1,
         boolean bl,
         @Nullable Function1<? super Double, Boolean> function12,
         boolean bl2
      ) {
         super();
         Intrinsics.checkNotNullParameter(list, "");
         this.list = (List<LaunchMode>)list;
         this.integer = integer;
         this.count = i;
         this.function1 = (Function1<Double,Boolean>)function1;
         this.flag = bl;
         this.function1Alt = (Function1<Double,Boolean>)function12;
         this.flagAlt = bl2;
      }

      public ArcSpec(
         List list,
         Integer integer,
         int i,
         Function1 function1,
         boolean bl,
         Function1 function12,
         boolean bl2,
         int j,
         DefaultConstructorMarker defaultConstructorMarker
      ) {
         this(((j & 1) != 0 ? (List)LaunchMode.getEnumEntries() : list), ((j & 2) != 0 ? null : integer), ((j & 4) != 0 ? 1 : i), ((j & 8) != 0 ? null : function1), ((j & 16) != 0 ? false : bl), ((j & 32) != 0 ? null : function12), ((j & 64) != 0 ? false : bl2));
      }

      @NotNull
      public final List<LaunchMode> getList() {
         return this.list;
      }

      @Nullable
      public final Integer getIntegerAlt() {
         return this.integer;
      }

      public final int getInt() {
         return this.count;
      }

      @Nullable
      public final Function1<Double, Boolean> getFunction1Alt() {
         return this.function1;
      }

      public final boolean checkMain() {
         return this.flag;
      }

      @Nullable
      public final Function1<Double, Boolean> getFunction1() {
         return this.function1Alt;
      }

      public final boolean checkAlt() {
         return this.flagAlt;
      }

      @NotNull
      public final List<LaunchMode> getListAlt() {
         return this.list;
      }

      @Nullable
      public final Integer getInteger() {
         return this.integer;
      }

      public final int getIntAlt() {
         return this.count;
      }

      @Nullable
      public final Function1<Double, Boolean> getFunction1Main() {
         return this.function1;
      }

      public final boolean checkNext() {
         return this.flag;
      }

      @Nullable
      public final Function1<Double, Boolean> getFunction1Next() {
         return this.function1Alt;
      }

      public final boolean check() {
         return this.flagAlt;
      }

      @NotNull
      public final MotionTemplate.ArcSpec compute(
         @NotNull List<? extends LaunchMode> list,
         @Nullable Integer integer,
         int i,
         @Nullable Function1<? super Double, Boolean> function1,
         boolean bl,
         @Nullable Function1<? super Double, Boolean> function12,
         boolean bl2
      ) {
         Intrinsics.checkNotNullParameter(list, "");
         return new MotionTemplate.ArcSpec(list, integer, i, function1, bl, function12, bl2);
      }

      public static MotionTemplate.ArcSpec compute(
         MotionTemplate.ArcSpec arg,
         List list,
         Integer integer,
         int i,
         Function1 function1,
         boolean bl,
         Function1 function12,
         boolean bl2,
         int j,
         Object object
      ) {
         if ((j & 1) != 0) {
            list = arg.list;
         }

         if ((j & 2) != 0) {
            integer = arg.integer;
         }

         if ((j & 4) != 0) {
            i = arg.count;
         }

         if ((j & 8) != 0) {
            function1 = arg.function1;
         }

         if ((j & 16) != 0) {
            bl = arg.flag;
         }

         if ((j & 32) != 0) {
            function12 = arg.function1Alt;
         }

         if ((j & 64) != 0) {
            bl2 = arg.flagAlt;
         }

         return arg.compute(list, integer, i, function1, bl, function12, bl2);
      }

      @NotNull
      @Override
      public String toString() {
         return "ArcSpec(modes="
            + this.list
            + ", bounceDrop="
            + this.integer
            + ", bounces="
            + this.count
            + ", riseAdmission="
            + this.function1
            + ", momentumOnly="
            + this.flag
            + ", runUpNeeded="
            + this.function1Alt
            + ", exactOnly="
            + this.flagAlt
            + ")";
      }

      @Override
      public int hashCode() {
         int num = this.list.hashCode();
         num = num * 31 + (this.integer == null ? 0 : this.integer.hashCode());
         num = num * 31 + Integer.hashCode(this.count);
         num = num * 31 + (this.function1 == null ? 0 : this.function1.hashCode());
         num = num * 31 + Boolean.hashCode(this.flag);
         num = num * 31 + (this.function1Alt == null ? 0 : this.function1Alt.hashCode());
         return num * 31 + Boolean.hashCode(this.flagAlt);
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else if (!(object instanceof MotionTemplate.ArcSpec arcSpec)) {
            return false;
         } else if (!Intrinsics.areEqual(this.list, arcSpec.list)) {
            return false;
         } else if (!Intrinsics.areEqual(this.integer, arcSpec.integer)) {
            return false;
         } else if (this.count != arcSpec.count) {
            return false;
         } else if (!Intrinsics.areEqual(this.function1, arcSpec.function1)) {
            return false;
         } else if (this.flag != arcSpec.flag) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.function1Alt, arcSpec.function1Alt) ? false : this.flagAlt == arcSpec.flagAlt;
         }
      }

      public ArcSpec() {
         this(null, null, 0, null, false, null, false, 127, null);
      }
   }

   public static final class Companion {
      public Companion() {
      }

      @NotNull
      public final List<VoxelPos> getList() {
         return MotionTemplate.LIST;
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
