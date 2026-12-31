package kuro.neo.pathing.actions;

import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.coarse.SpeedClass;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.launch.ArcSample;
import kuro.neo.pathing.launch.BallisticProfile;
import kuro.neo.pathing.launch.BounceSolver;
import kuro.neo.pathing.launch.LaunchMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class CoarseMoveCosts {
   @NotNull
   public static final CoarseMoveCosts.Companion REF = new CoarseMoveCosts.Companion();
   public final double value;
   public final double valueAlt;
   public final double valueNext;
   @NotNull
   public final Function1<Integer, Double> function1;
   @NotNull
   public final Function2<Double, Integer, Double> function2;
   @NotNull
   public final Function2<Double, Integer, Double> function2Alt;
   public final double valueMain;
   public final double valueSub;
   @NotNull
   public final Function1<Integer, Double> function1Alt;

   public CoarseMoveCosts(
      double d,
      double e,
      double f,
      @NotNull Function1<? super Integer, Double> function1,
      @NotNull Function2<? super Double, ? super Integer, Double> function2,
      @NotNull Function2<? super Double, ? super Integer, Double> function22,
      double g,
      double h,
      @NotNull Function1<? super Integer, Double> function12
   ) {
      super();
      Intrinsics.checkNotNullParameter(function1, "");
      Intrinsics.checkNotNullParameter(function2, "");
      Intrinsics.checkNotNullParameter(function22, "");
      Intrinsics.checkNotNullParameter(function12, "");
      this.value = d;
      this.valueAlt = e;
      this.valueNext = f;
      this.function1 = (Function1)function1;
      this.function2 = (Function2)function2;
      this.function2Alt = (Function2)function22;
      this.valueMain = g;
      this.valueSub = h;
      this.function1Alt = (Function1)function12;
      this.apply("cardinalWalk", this.value);
      this.apply("diagonalWalk", this.valueAlt);
      this.apply("stepUp", this.valueNext);
      this.apply("swim", this.valueMain);
      this.apply("diagonalSwim", this.valueSub);
   }

   public CoarseMoveCosts(
      double d,
      double e,
      double f,
      Function1 function1,
      Function2 function2,
      Function2 function22,
      double g,
      double h,
      Function1 function12,
      int i,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(d, e, f, function1, function2, ((i & 32) != 0 ? (dVal, iVal) -> CoarseMoveCosts.Companion.computeDouble((double)dVal, (int)iVal) : function22), ((i & 64) != 0 ? 1.0 / CoarseMoveRates.REF.getDoubleAlt() : g), ((i & 128) != 0 ? Math.sqrt(2.0) * g : h), ((i & 256) != 0 ? (iVal -> CoarseMoveCosts.Companion.computeDouble((int)iVal)) : function12));
   }

   public final double getDoubleMain() {
      return this.value;
   }

   public final double getDoubleNext() {
      return this.valueAlt;
   }

   public final double getDoubleSub() {
      return this.valueNext;
   }

   @NotNull
   public final Function1<Integer, Double> getFunction1Alt() {
      return this.function1;
   }

   @NotNull
   public final Function2<Double, Integer, Double> getFunction2() {
      return this.function2;
   }

   @NotNull
   public final Function2<Double, Integer, Double> getFunction2Alt() {
      return this.function2Alt;
   }

   public final double getDouble() {
      return this.valueMain;
   }

   public final double getDoubleAlt() {
      return this.valueSub;
   }

   @NotNull
   public final Function1<Integer, Double> getFunction1() {
      return this.function1Alt;
   }

   @Nullable
   public final Double computeDouble(double d, int i) {
      if (!(d >= 2.0) && i >= 0 && i < 2) {
         boolean flag = false;
         String str = "a level jump candidate must reach past the adjacent stance: " + d;
         throw new IllegalArgumentException(str.toString());
      }

      Double dObj = (Double)this.function2.invoke(d, i);
      if (dObj != null) {
         Double dObj2 = dObj;
         double dVal2 = dObj2.doubleValue();
         boolean flag2 = false;
         this.apply("jumpCandidate(" + d + ", " + i + ")", dVal2);
         dObj = dObj2;
      } else {
         dObj = null;
      }

      return dObj;
   }

   public final double computeDouble(int i) {
      if (i <= 0) {
         boolean flag = false;
         String str = "walk-off depth must be positive";
         throw new IllegalArgumentException(str.toString());
      } else {
         Object obj = this.function1.invoke(i);
         double dVal2 = ((Number)obj).doubleValue();
         boolean flag2 = false;
         this.apply("walkOff(" + i + ")", dVal2);
         return ((Number)obj).doubleValue();
      }
   }

   @Nullable
   public final Double computeDouble(int i, int j, double d, int k, double e) {
      if (i <= 0) {
         boolean flag = false;
         String str = "a bounce must fall onto something: " + i;
         throw new IllegalArgumentException(str.toString());
      } else {
         Integer numObj = BounceSolver.REF.computeInteger(i, j, d, k, e);
         return numObj != null ? (double)numObj.intValue() : null;
      }
   }

   public static Double computeDouble(CoarseMoveCosts arg, int i, int j, double d, int k, double e, int l, Object object) {
      if ((l & 8) != 0) {
         k = 1;
      }

      if ((l & 16) != 0) {
         e = 0.0;
      }

      return arg.computeDouble(i, j, d, k, e);
   }

   @Nullable
   public final Double computeDoubleAlt(double d, int i) {
      if (!(d >= 1.0)) {
         boolean flag = false;
         String str = "a drop must cross at least the adjacent stance";
         throw new IllegalArgumentException(str.toString());
      }

      if (i <= 0) {
         boolean flag2 = false;
         String str2 = "drop depth must be positive";
         throw new IllegalArgumentException(str2.toString());
      }

      Double dObj = (Double)this.function2Alt.invoke(d, i);
      if (dObj != null) {
         Double dObj2 = dObj;
         double dVal2 = dObj2.doubleValue();
         boolean flag3 = false;
         this.apply("drop(" + d + ", " + i + ")", dVal2);
         dObj = dObj2;
      } else {
         dObj = null;
      }

      return dObj;
   }

   public final void apply(String string, double d) {
      if (!(Math.abs(d) <= Double.MAX_VALUE) || !(d > 0.0)) {
         boolean flag = false;
         String str = string + " must be finite and positive: " + d;
         throw new IllegalArgumentException(str.toString());
      }
   }

   public static final Double computeDouble(Function1 function1, double d, int i) {
      return (Double)function1.invoke(i);
   }

   public static final class Companion {
      public Companion() {
      }

      @NotNull
      public final CoarseMoveCosts get() {
         BallisticProfile ballisticProfile = BallisticProfile.REF.get();
         double dVal2 = 1.0 / CoarseMoveRates.REF.getDouble();
         Double dObj = computeDouble(ballisticProfile, true, 1);
         if (dObj == null) {
            boolean flag = false;
            String str = "no jump reaches a block up";
            throw new IllegalStateException(str.toString());
         } else {
            double dVal3 = dObj.doubleValue();
            double dVal4 = Math.sqrt(2.0) * dVal2;
            double dVal5 = 1.0 / CoarseMoveRates.REF.getDoubleAlt();
            double dVal6 = Math.sqrt(2.0) / CoarseMoveRates.REF.getDoubleAlt();
            return new CoarseMoveCosts(
               dVal2,
               dVal4,
               dVal3,
               CoarseMoveCosts.Companion::computeDouble,
               (dVal, iVal) -> CoarseMoveCosts.Companion.computeDoubleAlt(ballisticProfile, (Double)dVal, (Integer)iVal),
               CoarseMoveCosts.Companion::computeDouble,
               dVal5,
               dVal6,
               CoarseMoveCosts.Companion::computeDouble
            );
         }
      }

      public static final Double computeDouble(BallisticProfile arg, boolean bl, int i) {
         double dVal7 = Math.min(i, 1.25);
         Iterable dVal4 = (Iterable)LaunchMode.getEnumEntries();
         int flag = 0;
         Iterable dVal5 = dVal4;
         ArrayList list = new ArrayList();
         boolean dVal6 = false;

         for (Object str : dVal5) {
            LaunchMode launchMode = (LaunchMode)str;
            boolean flag2 = false;
            if (launchMode.checkNext() == bl && launchMode.matches(dVal7)) {
               list.add(str);
            }
         }

         dVal4 = list;
         boolean var7Flag = false;
         dVal5 = dVal4;
         list = new ArrayList();
         dVal6 = false;
         Iterable items = dVal5;
         boolean flag3 = false;

         for (Object obj : items) {
            Object obj2 = obj;
            boolean flag4 = false;
            LaunchMode launchMode2 = (LaunchMode)obj2;
            boolean flag5 = false;
            ArcSample dObj = BallisticProfile.compute(arg, launchMode2, arg.computeDouble(launchMode2.checkAlt()), dVal7, false, 0, 0, 0.0, 120, null);
            Integer numObj = dObj != null ? dObj.getInt() : null;
            if (numObj != null) {
               Integer numObj2 = numObj;
               boolean flag6 = false;
               list.add(numObj2);
            }
         }

         Integer numObj3 = (Integer)CollectionsKt.minOrNull((Iterable<Integer>)list);
         Double dObj2;
         if (numObj3 != null) {
            int var7Count = numObj3.intValue();
            boolean flag7 = false;
            dObj2 = (double)(var7Count + 1);
         } else {
            dObj2 = null;
         }

         return dObj2;
      }

      public static final Double computeDoubleNext(BallisticProfile arg, double d, int i) {
         Double dObj = computeDouble(arg, true, i);
         if (dObj != null) {
            double dVal3 = dObj.doubleValue();
            boolean dVal4 = false;
            dObj = Math.max(dVal3, d / CoarseMoveRates.REF.getDoubleNext());
         } else {
            dObj = null;
         }

         return dObj;
      }

      public static final double computeDouble(double d, int i) {
         return Math.max(d, CoarseMoveRates.REF.computeDoubleAlt(i));
      }

      public static final Double computeDoubleAlt(BallisticProfile arg, double d, int i) {
         return computeDoubleNext(arg, d, i);
      }

      public static final Double computeDouble(BallisticProfile arg, double d, int i) {
         Double dObj = computeDouble(arg, false, -i);
         if (dObj != null) {
            double dVal3 = dObj.doubleValue();
            boolean dVal4 = false;
            dObj = Math.max(dVal3, d / CoarseMoveRates.REF.getDouble());
         } else {
            dObj = null;
         }

         return dObj;
      }

      public static final double computeDouble(int i) {
         return CoarseMoveRates.REF.computeDouble(i);
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
