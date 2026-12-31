package kuro.neo.pathing.launch;

import it.unimi.dsi.fastutil.doubles.DoubleArrayList;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.world.CoarseVoxelView;
import kuro.neo.pathing.world.CollisionClass;
import kuro.neo.pathing.world.Medium;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ArcSweep {
   @NotNull
   public final CoarseVoxelView ref;
   @NotNull
   public final Stance refAlt;
   public final int count;
   public final int countAlt;
   @Nullable
   public final LongOpenHashSet longOpenHashSet;
   public final double value;
   public final double valueAlt;
   public final double valueNext;
   @NotNull
   public final DoubleArrayList doubleArrayList;
   @NotNull
   public final long[] longValArray;
   @NotNull
   public final CollisionClass[] refArray;

   public ArcSweep(@NotNull CoarseVoxelView arg, @NotNull Stance arg2, int i, int j, @Nullable LongOpenHashSet longOpenHashSet) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      this.ref = arg;
      this.refAlt = arg2;
      this.count = i;
      this.countAlt = j;
      this.longOpenHashSet = longOpenHashSet;
      this.value = Math.hypot(this.count, this.countAlt);
      this.valueAlt = this.count / this.value;
      this.valueNext = this.countAlt / this.value;
      this.doubleArrayList = new DoubleArrayList();
      this.longValArray = new long[128];
      this.refArray = new CollisionClass[128];
   }

   @NotNull
   public final ArcPath compute(double d, double e) {
      return new ArcPath(
         this.refAlt.getIntExtra() + 0.5 + this.valueAlt * d - this.valueNext * e,
         this.refAlt.getInt() + 0.5 + this.valueNext * d + this.valueAlt * e,
         this.valueAlt,
         this.valueNext,
         0.0,
         0.0,
         0.0,
         0.0,
         0.0,
         496,
         null
      );
   }

   public static ArcPath compute(ArcSweep arg, double d, double e, int i, Object object) {
      if ((i & 2) != 0) {
         e = 0.0;
      }

      return arg.compute(d, e);
   }

   @NotNull
   public final Sweep compute(@NotNull ArcSample arg, double d, double e, double f, double g) {
      Intrinsics.checkNotNullParameter(arg, "");
      return this.compute(arg, this.compute(d, f), e, g, this.doubleArrayList);
   }

   public static Sweep compute(ArcSweep arg, ArcSample arg2, double d, double e, double f, double g, int i, Object object) {
      if ((i & 8) != 0) {
         f = 0.0;
      }

      if ((i & 16) != 0) {
         g = 0.2;
      }

      return arg.compute(arg2, d, e, f, g);
   }

   public final boolean matches(@NotNull ArcSample arg, @NotNull ArcPath arg2, double d, double e) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      return !this.matches(arg, arg2, d, e, this.doubleArrayList) && Intrinsics.areEqual(this.compute(arg, arg2, d, e, this.doubleArrayList), Sweep.Clear.REF);
   }

   public final CollisionClass compute(int i, int j, int k) {
      long longVal = BlockPos.asLong(i, j, k);
      int num = (int)(longVal ^ longVal >>> 21 ^ longVal >>> 42) & 127;
      CollisionClass collisionClass = this.refArray[num];
      if (collisionClass != null && this.longValArray[num] == longVal) {
         return collisionClass;
      }

      CollisionClass collisionClass2 = this.ref.computeMain(i, j, k);
      CollisionClass collisionClass3 = collisionClass2;
      boolean flag = false;
      this.longValArray[num] = longVal;
      this.refArray[num] = collisionClass3;
      return collisionClass2;
   }

   @NotNull
   public final Sweep compute(@NotNull ArcSample arg, @NotNull ArcPath arg2, double d, double e, @Nullable DoubleArrayList doubleArrayList) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      ArcSample arcSample = arg;
      ArcPath arcPath = arg2;
      double dVal = d;
      double dVal2 = e;
      boolean flag = false;
      ArcSample arcSample2 = arcSample;
      ArcPath arcPath2 = arcPath;
      double dVal3 = dVal;
      double dVal4 = dVal2;
      boolean flag2 = false;
      double[] dValArr = arcSample2.get();
      double[] dValArr2 = arcSample2.getNext();
      Box box = Probed.computeBox(arcPath2.computeDoubleAlt(0.0), dVal3, arcPath2.computeDouble(0.0), dVal4);
      double dVal5 = 0.0;
      double dVal6 = 0.0;
      int num = 0;

      for (int num2 = dValArr.length; num < num2; num++) {
         double dVal7 = dValArr2[num];
         double dVal8 = dValArr[num];
         if (dVal5 < arcPath2.getDouble() && arcPath2.getDouble() < dVal7) {
            double dVal9 = dVal6 + (dVal8 - dVal6) * (arcPath2.getDouble() - dVal5) / (dVal7 - dVal5);
            Box box2 = Probed.computeBox(arcPath2.computeDoubleAlt(arcPath2.getDouble()), dVal3 + dVal9, arcPath2.computeDouble(arcPath2.getDouble()), dVal4);
            Box box3 = box.union(box2);
            Intrinsics.checkNotNullExpressionValue(box3, "");
            Box box4 = box3;
            boolean flag3 = false;
            Box box5 = box4;
            boolean flag4 = false;
            int num3 = MathHelper.floor(box5.minY - 0.5);

            for (int num4 = MathHelper.ceil(box5.maxY); num3 < num4; num3++) {
               int num5 = MathHelper.floor(box5.minZ);

               for (int num6 = MathHelper.ceil(box5.maxZ); num5 < num6; num5++) {
                  int num7 = MathHelper.floor(box5.minX);

                  for (int num8 = MathHelper.ceil(box5.maxX); num7 < num8; num7++) {
                     Box box6 = box5;
                     int num9 = num5;
                     int num10 = num3;
                     int num11 = num7;
                     boolean flag5 = false;
                     if (this.longOpenHashSet != null) {
                        this.longOpenHashSet.add(BlockPos.asLong(num11, num10, num9));
                     }

                     switch (this.compute(num11, num10, num9)) {
                        case sc:
                           break;
                        case sf:
                           if (doubleArrayList != null) {
                              this.apply(doubleArrayList, num11, num10, num9, num11 + 1.0, num10 + 1.0 + 0.5, num9 + 1.0);
                           }

                           return Sweep.Blocked.REF;
                        case sd:
                           if (box6.intersects(num11, num10, num9, num11 + 1.0, num10 + 1.0, num9 + 1.0)) {
                              if (doubleArrayList != null) {
                                 this.apply(doubleArrayList, num11, num10, num9, num11 + 1.0, num10 + 1.0, num9 + 1.0);
                              }

                              return new Sweep.Clipped(num11, num9);
                           }
                           break;
                        case se:
                           double[] dValArr3 = this.ref.computeAux(num11, num10, num9);
                           if (dValArr3 == null) {
                              return Sweep.Blocked.REF;
                           }

                           double[] dValArr4 = dValArr3;
                           int num12 = 0;

                           for (int num13 = dValArr4.length / 6; num12 < num13; num12++) {
                              int num14 = 6 * num12;
                              if (box6.intersects(
                                 num11 + dValArr4[num14],
                                 num10 + dValArr4[num14 + 1],
                                 num9 + dValArr4[num14 + 2],
                                 num11 + dValArr4[num14 + 3],
                                 num10 + dValArr4[num14 + 4],
                                 num9 + dValArr4[num14 + 5]
                              )) {
                                 if (doubleArrayList != null) {
                                    this.apply(
                                       doubleArrayList,
                                       num11 + dValArr4[num14],
                                       num10 + dValArr4[num14 + 1],
                                       num9 + dValArr4[num14 + 2],
                                       num11 + dValArr4[num14 + 3],
                                       num10 + dValArr4[num14 + 4],
                                       num9 + dValArr4[num14 + 5]
                                    );
                                 }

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

            box = box2;
         }

         Box box7 = Probed.computeBox(arcPath2.computeDoubleAlt(dVal7), dVal3 + dVal8, arcPath2.computeDouble(dVal7), dVal4);
         Box box8 = box.union(box7);
         Intrinsics.checkNotNullExpressionValue(box8, "");
         Box box9 = box8;
         boolean flag6 = false;
         Box box10 = box9;
         boolean flag7 = false;
         int num15 = MathHelper.floor(box10.minY - 0.5);

         for (int num16 = MathHelper.ceil(box10.maxY); num15 < num16; num15++) {
            int num17 = MathHelper.floor(box10.minZ);

            for (int num18 = MathHelper.ceil(box10.maxZ); num17 < num18; num17++) {
               int num19 = MathHelper.floor(box10.minX);

               for (int num20 = MathHelper.ceil(box10.maxX); num19 < num20; num19++) {
                  Box box11 = box10;
                  int num21 = num17;
                  int num22 = num15;
                  int num23 = num19;
                  boolean flag8 = false;
                  if (this.longOpenHashSet != null) {
                     this.longOpenHashSet.add(BlockPos.asLong(num23, num22, num21));
                  }

                  switch (this.compute(num23, num22, num21)) {
                     case sc:
                        break;
                     case sf:
                        if (doubleArrayList != null) {
                           this.apply(doubleArrayList, num23, num22, num21, num23 + 1.0, num22 + 1.0 + 0.5, num21 + 1.0);
                        }

                        return Sweep.Blocked.REF;
                     case sd:
                        if (box11.intersects(num23, num22, num21, num23 + 1.0, num22 + 1.0, num21 + 1.0)) {
                           if (doubleArrayList != null) {
                              this.apply(doubleArrayList, num23, num22, num21, num23 + 1.0, num22 + 1.0, num21 + 1.0);
                           }

                           return new Sweep.Clipped(num23, num21);
                        }
                        break;
                     case se:
                        double[] dValArr5 = this.ref.computeAux(num23, num22, num21);
                        if (dValArr5 == null) {
                           return Sweep.Blocked.REF;
                        }

                        double[] dValArr6 = dValArr5;
                        int num24 = 0;

                        for (int num25 = dValArr6.length / 6; num24 < num25; num24++) {
                           int num26 = 6 * num24;
                           if (box11.intersects(
                              num23 + dValArr6[num26],
                              num22 + dValArr6[num26 + 1],
                              num21 + dValArr6[num26 + 2],
                              num23 + dValArr6[num26 + 3],
                              num22 + dValArr6[num26 + 4],
                              num21 + dValArr6[num26 + 5]
                           )) {
                              if (doubleArrayList != null) {
                                 this.apply(
                                    doubleArrayList,
                                    num23 + dValArr6[num26],
                                    num22 + dValArr6[num26 + 1],
                                    num21 + dValArr6[num26 + 2],
                                    num23 + dValArr6[num26 + 3],
                                    num22 + dValArr6[num26 + 4],
                                    num21 + dValArr6[num26 + 5]
                                 );
                              }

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

         box = box7;
         dVal5 = dVal7;
         dVal6 = dVal8;
      }

      return this.matches(arg, arg2, d) ? Sweep.Blocked.REF : Sweep.Clear.REF;
   }

   public static Sweep compute(ArcSweep arg, ArcSample arg2, ArcPath arg3, double d, double e, DoubleArrayList doubleArrayList, int i, Object object) {
      if ((i & 8) != 0) {
         e = 0.2;
      }

      if ((i & 16) != 0) {
         doubleArrayList = null;
      }

      return arg.compute(arg2, arg3, d, e, doubleArrayList);
   }

   public final boolean matches(@NotNull ArcSample arg, @NotNull ArcPath arg2, double d, double e, @NotNull DoubleArrayList doubleArrayList) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(doubleArrayList, "");
      if (doubleArrayList.isEmpty()) {
         return false;
      }

      double[] dValArr = doubleArrayList.elements();
      int num = doubleArrayList.size() / 6;
      ArcSample arcSample = arg;
      ArcPath arcPath = arg2;
      double dVal = d;
      double dVal2 = e;
      boolean flag = false;
      double[] dValArr2 = arcSample.get();
      double[] dValArr3 = arcSample.getNext();
      Box box = Probed.computeBox(arcPath.computeDoubleAlt(0.0), dVal, arcPath.computeDouble(0.0), dVal2);
      double dVal3 = 0.0;
      double dVal4 = 0.0;
      int num2 = 0;

      for (int num3 = dValArr2.length; num2 < num3; num2++) {
         double dVal5 = dValArr3[num2];
         double dVal6 = dValArr2[num2];
         if (dVal3 < arcPath.getDouble() && arcPath.getDouble() < dVal5) {
            double dVal7 = dVal4 + (dVal6 - dVal4) * (arcPath.getDouble() - dVal3) / (dVal5 - dVal3);
            Box box2 = Probed.computeBox(arcPath.computeDoubleAlt(arcPath.getDouble()), dVal + dVal7, arcPath.computeDouble(arcPath.getDouble()), dVal2);
            Box box3 = box.union(box2);
            Intrinsics.checkNotNullExpressionValue(box3, "");
            Box box4 = box3;
            boolean flag2 = false;

            for (int num4 = 0; num4 < num; num4++) {
               int num5 = 6 * num4;
               if (box4.intersects(dValArr[num5], dValArr[num5 + 1], dValArr[num5 + 2], dValArr[num5 + 3], dValArr[num5 + 4], dValArr[num5 + 5])) {
                  return true;
               }
            }

            box = box2;
         }

         Box box5 = Probed.computeBox(arcPath.computeDoubleAlt(dVal5), dVal + dVal6, arcPath.computeDouble(dVal5), dVal2);
         Box box6 = box.union(box5);
         Intrinsics.checkNotNullExpressionValue(box6, "");
         Box box7 = box6;
         boolean flag3 = false;

         for (int num6 = 0; num6 < num; num6++) {
            int num7 = 6 * num6;
            if (box7.intersects(dValArr[num7], dValArr[num7 + 1], dValArr[num7 + 2], dValArr[num7 + 3], dValArr[num7 + 4], dValArr[num7 + 5])) {
               return true;
            }
         }

         box = box5;
         dVal3 = dVal5;
         dVal4 = dVal6;
      }

      return false;
   }

   public final void apply(DoubleArrayList doubleArrayList, double d, double e, double f, double g, double h, double i) {
      doubleArrayList.add(d);
      doubleArrayList.add(e);
      doubleArrayList.add(f);
      doubleArrayList.add(g);
      doubleArrayList.add(h);
      doubleArrayList.add(i);
   }

   public final boolean matches(ArcSample arg, ArcPath arg2, double d) {
      int num = -1;

      for (int num2 = arg.get().length; num < num2; num++) {
         double dVal = num < 0 ? 0.0 : arg.getNext()[num];
         int num3 = MathHelper.floor(arg2.computeDoubleAlt(dVal));
         int num4 = MathHelper.floor(d + (num < 0 ? 0.0 : arg.get()[num]));
         int num5 = MathHelper.floor(arg2.computeDouble(dVal));
         if (num3 != this.refAlt.getIntExtra() + this.count || num5 != this.refAlt.getInt() + this.countAlt) {
            if (this.longOpenHashSet != null) {
               this.longOpenHashSet.add(BlockPos.asLong(num3, num4, num5));
            }

            if (this.ref.compute(num3, num4, num5) == Medium.tA) {
               return true;
            }
         }
      }

      return false;
   }
}
