package kuro.neo.pathing.launch;

import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.world.CoarseVoxelView;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Probed {
   public static final int COUNT = 128;
   public static final double VALUE = 0.2;
   public static final double VALUEAlt = 0.5;
   public static final double VALUENext = 1.8F;
   public static final double VALUEMain = 0.3F;
   public static final double VALUESub = 0.40000001192092893;

   @Nullable
   public static final <S> Probed2<S> compute(@NotNull Function1<? super LongOpenHashSet, ? extends S> function1) {
      Intrinsics.checkNotNullParameter(function1, "");
      boolean flag = false;
      Object obj = function1.invoke(null);
      if (obj == null) {
         return null;
      }

      Object obj2 = obj;
      return new Probed2<>((S)obj2, new Probed.Part(function1));
   }

   public static final void apply(
      @NotNull ArcSample arg,
      @NotNull ArcPath arg2,
      double d,
      double e,
      @NotNull Function4<? super Integer, ? super Integer, ? super Integer, ? super Box, Unit> function4
   ) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(function4, "");
      boolean flag = false;
      ArcSample arcSample = arg;
      ArcPath arcPath = arg2;
      double dVal = d;
      double dVal2 = e;
      boolean flag2 = false;
      double[] dValArr = arcSample.get();
      double[] dValArr2 = arcSample.getNext();
      Box box2 = computeBox(arcPath.computeDoubleAlt(0.0), dVal, arcPath.computeDouble(0.0), dVal2);
      double dVal3 = 0.0;
      double dVal4 = 0.0;
      int num = 0;

      for (int num2 = dValArr.length; num < num2; num++) {
         double dVal5 = dValArr2[num];
         double dVal6 = dValArr[num];
         if (dVal3 < arcPath.getDouble() && arcPath.getDouble() < dVal5) {
            double dVal7 = dVal4 + (dVal6 - dVal4) * (arcPath.getDouble() - dVal3) / (dVal5 - dVal3);
            Box box3 = computeBox(arcPath.computeDoubleAlt(arcPath.getDouble()), dVal + dVal7, arcPath.computeDouble(arcPath.getDouble()), dVal2);
            Box box4 = box2.union(box3);
            Intrinsics.checkNotNullExpressionValue(box4, "");
            Box box5 = box4;
            boolean flag3 = false;
            Box box6 = box5;
            boolean flag4 = false;
            int num3 = MathHelper.floor(box6.minY - 0.5);

            for (int num4 = MathHelper.ceil(box6.maxY); num3 < num4; num3++) {
               int num5 = MathHelper.floor(box6.minZ);

               for (int num6 = MathHelper.ceil(box6.maxZ); num5 < num6; num5++) {
                  int num7 = MathHelper.floor(box6.minX);

                  for (int num8 = MathHelper.ceil(box6.maxX); num7 < num8; num7++) {
                     function4.invoke(num7, num3, num5, box6);
                  }
               }
            }

            box2 = box3;
         }

         Box box7 = computeBox(arcPath.computeDoubleAlt(dVal5), dVal + dVal6, arcPath.computeDouble(dVal5), dVal2);
         Box box8 = box2.union(box7);
         Intrinsics.checkNotNullExpressionValue(box8, "");
         Box box9 = box8;
         boolean flag5 = false;
         Box box10 = box9;
         boolean flag6 = false;
         int num9 = MathHelper.floor(box10.minY - 0.5);

         for (int num10 = MathHelper.ceil(box10.maxY); num9 < num10; num9++) {
            int num11 = MathHelper.floor(box10.minZ);

            for (int num12 = MathHelper.ceil(box10.maxZ); num11 < num12; num11++) {
               int num13 = MathHelper.floor(box10.minX);

               for (int num14 = MathHelper.ceil(box10.maxX); num13 < num14; num13++) {
                  function4.invoke(num13, num9, num11, box10);
               }
            }
         }

         box2 = box7;
         dVal3 = dVal5;
         dVal4 = dVal6;
      }
   }

   public static final void apply(@NotNull ArcSample arg, @NotNull ArcPath arg2, double d, double e, @NotNull Function1<? super Box, Unit> function1) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(function1, "");
      boolean flag = false;
      double[] dValArr = arg.get();
      double[] dValArr2 = arg.getNext();
      Box box2 = computeBox(arg2.computeDoubleAlt(0.0), d, arg2.computeDouble(0.0), e);
      double dVal = 0.0;
      double dVal2 = 0.0;
      int num = 0;

      for (int num2 = dValArr.length; num < num2; num++) {
         double dVal3 = dValArr2[num];
         double dVal4 = dValArr[num];
         if (dVal < arg2.getDouble() && arg2.getDouble() < dVal3) {
            double dVal5 = dVal2 + (dVal4 - dVal2) * (arg2.getDouble() - dVal) / (dVal3 - dVal);
            Box box3 = computeBox(arg2.computeDoubleAlt(arg2.getDouble()), d + dVal5, arg2.computeDouble(arg2.getDouble()), e);
            Box box4 = box2.union(box3);
            Intrinsics.checkNotNullExpressionValue(box4, "");
            function1.invoke(box4);
            box2 = box3;
         }

         Box box5 = computeBox(arg2.computeDoubleAlt(dVal3), d + dVal4, arg2.computeDouble(dVal3), e);
         Box box6 = box2.union(box5);
         Intrinsics.checkNotNullExpressionValue(box6, "");
         function1.invoke(box6);
         box2 = box5;
         dVal = dVal3;
         dVal2 = dVal4;
      }
   }

   @NotNull
   public static final Sweep compute(
      @NotNull CoarseVoxelView arg,
      @NotNull double[] ds,
      @NotNull double[] es,
      @NotNull double[] fs,
      int i,
      @Nullable LongOpenHashSet longOpenHashSet,
      double d
   ) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(ds, "");
      Intrinsics.checkNotNullParameter(es, "");
      Intrinsics.checkNotNullParameter(fs, "");
      Box box2 = computeBox(ds[0], es[0], fs[0], d);

      for (int num = 1; num < i; num++) {
         Box box3 = computeBox(ds[num], es[num], fs[num], d);
         Box box4 = box2.union(box3);
         Intrinsics.checkNotNullExpressionValue(box4, "");
         Box box5 = box4;
         boolean flag = false;
         int num2 = MathHelper.floor(box5.minY - 0.5);

         for (int num3 = MathHelper.ceil(box5.maxY); num2 < num3; num2++) {
            int num4 = MathHelper.floor(box5.minZ);

            for (int num5 = MathHelper.ceil(box5.maxZ); num4 < num5; num4++) {
               int num6 = MathHelper.floor(box5.minX);

               for (int num7 = MathHelper.ceil(box5.maxX); num6 < num7; num6++) {
                  Box box6 = box5;
                  int num8 = num4;
                  int num9 = num2;
                  int num10 = num6;
                  boolean flag2 = false;
                  if (longOpenHashSet != null) {
                     longOpenHashSet.add(BlockPos.asLong(num10, num9, num8));
                  }

                  switch (arg.computeMain(num10, num9, num8)) {
                     case sc:
                        break;
                     case sf:
                        return Sweep.Blocked.REF;
                     case sd:
                        if (box6.intersects(num10, num9, num8, num10 + 1.0, num9 + 1.0, num8 + 1.0)) {
                           return new Sweep.Clipped(num10, num8);
                        }
                        break;
                     case se:
                        double[] dValArr = arg.computeAux(num10, num9, num8);
                        if (dValArr == null) {
                           return Sweep.Blocked.REF;
                        }

                        double[] dValArr2 = dValArr;
                        int num11 = 0;

                        for (int num12 = dValArr2.length / 6; num11 < num12; num11++) {
                           int num13 = 6 * num11;
                           if (box6.intersects(
                              num10 + dValArr2[num13],
                              num9 + dValArr2[num13 + 1],
                              num8 + dValArr2[num13 + 2],
                              num10 + dValArr2[num13 + 3],
                              num9 + dValArr2[num13 + 4],
                              num8 + dValArr2[num13 + 5]
                           )) {
                              return Sweep.Partial.REF;
                           }
                        }
                        break;
                     default:
                        throw new NoWhenBranchMatchedException();
                  }
               }
            }
         }

         box2 = box3;
      }

      return Sweep.Clear.REF;
   }

   public static Sweep compute(
      CoarseVoxelView arg, double[] ds, double[] es, double[] fs, int i, LongOpenHashSet longOpenHashSet, double d, int j, Object object
   ) {
      if ((j & 64) != 0) {
         d = 0.2;
      }

      return compute(arg, ds, es, fs, i, longOpenHashSet, d);
   }

   public static final void apply(@NotNull Box box, @NotNull Function4<? super Integer, ? super Integer, ? super Integer, ? super Box, Unit> function4) {
      Intrinsics.checkNotNullParameter(box, "");
      Intrinsics.checkNotNullParameter(function4, "");
      boolean flag = false;
      int num = MathHelper.floor(box.minY - 0.5);

      for (int num2 = MathHelper.ceil(box.maxY); num < num2; num++) {
         int num3 = MathHelper.floor(box.minZ);

         for (int num4 = MathHelper.ceil(box.maxZ); num3 < num4; num3++) {
            int num5 = MathHelper.floor(box.minX);

            for (int num6 = MathHelper.ceil(box.maxX); num5 < num6; num5++) {
               function4.invoke(num5, num, num3, box);
            }
         }
      }
   }

   @NotNull
   public static final Box computeBox(double d, double e, double f, double g) {
      return new Box(d - g, e, f - g, d + g, e + 1.8F, f + g);
   }

   public static Box computeBox(double d, double e, double f, double g, int i, Object object) {
      if ((i & 8) != 0) {
         g = 0.2;
      }

      return computeBox(d, e, f, g);
   }

   public static final class Part implements Function0<LongOpenHashSet> {
      public kotlin.jvm.functions.Function1 function1;

      public Part(Function1<? super LongOpenHashSet, ?> function1) {
         this.function1 = function1;
      }

      @Override
      public final LongOpenHashSet invoke() {
         return this.getLongOpenHashSet();
      }

      public final LongOpenHashSet getLongOpenHashSet() {
         LongOpenHashSet longOpenHashSet2 = new LongOpenHashSet();
         Function1 fn = this.function1;
         LongOpenHashSet longOpenHashSet3 = longOpenHashSet2;
         boolean flag = false;
         fn.invoke(longOpenHashSet3);
         return longOpenHashSet2;
      }
   }
}
