package kuro.neo.pathing.actions.control;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kuro.neo.lambda.interaction.managers.rotating.MouseHand;
import kuro.neo.pathing.actions.NeoTerrain;
import kuro.neo.pathing.launch.BallisticProfile;
import org.jetbrains.annotations.NotNull;

public final class NeoPilot {
   @NotNull
   public static final NeoPilot.Companion REF = new NeoPilot.Companion();
   @NotNull
   public final NeoTerrain ref;
   public final int count;
   public final int countAlt;
   public final int countNext;
   public final double value;
   public final double valueAlt;
   public final double valueNext;
   public final double valueMain;
   public final double valueSub;
   public final double valueExtra;
   @NotNull
   public double[] valueArray;
   @NotNull
   public double[] valueArrayAlt;
   @NotNull
   public double[] valueArrayNext;
   @NotNull
   public final NeoPilot.Body refAlt;
   @NotNull
   public final NeoPilot.Body refNext;
   public final double valueCore;
   public static final double VALUE = BallisticProfile.REF.get().getDoubleSub();
   public static final double VALUEAlt = BallisticProfile.REF.get().getDoubleExtra();
   public static final double VALUENext = BallisticProfile.REF.get().getDouble_11();
   public static final double VALUEMain = 0.02547999919623134;
   public static final double VALUESub = 0.01959999994337558;
   public static final double VALUEExtra = 0.91F;
   public static final double VALUECore = BallisticProfile.REF.get().getDouble_12();
   public static final double VALUEAux = BallisticProfile.REF.get().getDoubleExt();
   public static final double VALUE_8 = 0.2;
   public static final double VALUE_9 = 0.98F;
   public static final double VALUE_10 = 0.3F;
   public static final double VALUE_11 = 1.8F;
   public static final double VALUE_12 = 1.0E-7;
   public static final double VALUE_13 = 1.0E-5;
   public static final double VALUE_14 = 1.0E-5F;
   public static final double VALUE_15 = 0.13962634F;
   public static final int COUNT = Integer.MIN_VALUE;
   public static final double VALUE_16 = 1.5;
   public static final int COUNTAlt = 40;
   public static final int COUNTNext = 19;
   public static final double VALUE_17 = 10.0;

   public NeoPilot(@NotNull NeoTerrain arg, int i, int j, int k, double d, double e, double f, double g, double h) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      this.ref = arg;
      this.count = i;
      this.countAlt = j;
      this.countNext = k;
      this.value = d;
      this.valueAlt = e;
      this.valueNext = f;
      this.valueMain = g;
      this.valueSub = h;
      this.valueExtra = Math.toDegrees(Math.atan2(this.countAlt, this.count));
      int num = 0;
      double[] dValArr = new double[19];
      NeoPilot neoPilot = this;

      while (num < 19) {
         int num2 = num;
         dValArr[num2] = this.valueExtra + (num2 - 9) * 10.0;
         num++;
      }

      neoPilot.valueArray = dValArr;
      num = 0;
      dValArr = new double[19];
      neoPilot = this;

      while (num < 19) {
         int num3 = num;
         dValArr[num3] = Math.cos(Math.toRadians(this.valueArray[num3]));
         num++;
      }

      neoPilot.valueArrayAlt = dValArr;
      num = 0;
      dValArr = new double[19];
      neoPilot = this;

      while (num < 19) {
         int num4 = num;
         dValArr[num4] = Math.sin(Math.toRadians(this.valueArray[num4]));
         num++;
      }

      neoPilot.valueArrayNext = dValArr;
      this.refAlt = new NeoPilot.Body();
      this.refNext = new NeoPilot.Body();
      this.valueCore = Math.min(0, this.countNext) - 1.5;
   }

   public NeoPilot(
      NeoTerrain arg, int i, int j, int k, double d, double e, double f, double g, double h, int l, DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(arg, i, j, k, d, e, f, ((l & 128) != 0 ? Double.POSITIVE_INFINITY : g), ((l & 256) != 0 ? 0.0 : h));
   }

   @NotNull
   public final NeoPilot.Command compute(double d, double e, double f, double g, double h, double i, double j, double k, boolean bl, boolean bl2, boolean bl3) {
      this.refAlt.apply(d);
      this.refAlt.applyMain(e);
      this.refAlt.applyExtra(f);
      this.refAlt.applyNext(g);
      this.refAlt.applyAux(h);
      this.refAlt.applyCore(i);
      this.refAlt.applySub(j);
      this.refAlt.applyAlt(k);
      this.refAlt.applyAlt(bl);
      this.refAlt.apply(bl2);
      if (bl3 && bl) {
         return new NeoPilot.Command(this.computeDouble(this.refAlt), false);
      }

      if (!bl3 && bl) {
         Double dObj = this.computeDouble(this.valueAlt);
         if (dObj != null) {
            double dVal = dObj.doubleValue();
            boolean flag2 = false;
            return new NeoPilot.Command(dVal, true);
         }

         if (!this.check()) {
            dObj = this.computeDouble(0.0);
            if (dObj != null) {
               double dVal2 = dObj.doubleValue();
               boolean flag3 = false;
               return new NeoPilot.Command(dVal2, true);
            }
         }

         return new NeoPilot.Command(this.value, false);
      } else {
      NeoPilot.Command command;
         Double dObj2 = this.computeDouble(bl3, this.valueAlt);
         double dVal3;
         if (dObj2 != null) {
            dVal3 = dObj2;
         } else {
            Double dObj3 = this.computeDouble(bl3, 0.0);
            dVal3 = dObj3 != null ? dObj3 : j;
         }

         command = new NeoPilot.Command(dVal3, false);
         return command;
      }
   }

   public final Double computeDouble(double d) {
      int num = Integer.MAX_VALUE;
      int num2 = -1;

      for (int num3 = 0; num3 < 19; num3++) {
         for (int num4 = 0; num4 < 19; num4++) {
            int num5 = this.computeInt(num3, num4, true, false, d, num - 1);
            if (0 <= num5 ? num5 < num : false) {
               num = num5;
               num2 = num3;
            }
         }
      }

      return num2 < 0 ? null : this.valueArray[num2];
   }

   public final Double computeDouble(boolean bl, double d) {
      int num = Integer.MAX_VALUE;
      int num2 = -1;

      for (int num3 = 0; num3 < 19; num3++) {
         int num4 = this.computeInt(num3, num3, false, bl, d, num - 1);
         if (0 <= num4 ? num4 < num : false) {
            num = num4;
            num2 = num3;
         }
      }

      return num2 < 0 ? null : this.valueArray[num2];
   }

   public final boolean check() {
      this.refNext.apply(this.refAlt);
      return this.matches(this.refNext.getDoubleAux(), this.refNext.getDouble(), (int)Math.floor(this.refNext.getDoubleNext() + 1.0E-7), 0.0)
         && this.matches(this.refNext, this.value, Double.NaN, Double.NaN, false, 0.0);
   }

   public final int computeInt(int i, int j, boolean bl, boolean bl2, double d, int k) {
      NeoPilot.Body body = this.refNext;
      body.apply(this.refAlt);
      boolean flag2 = bl2;
      int num = 1;
      int num2 = Math.min(40, k);
      if (num <= num2) {
         while (true) {
            boolean flag3 = bl && num == 1;
            boolean flag4 = body.checkAlt();
            boolean flag5 = flag3
               ? this.matches(body, this.valueArray[i], this.valueArrayAlt[i], this.valueArrayNext[i], true, d)
               : (
                  flag2 && body.checkAlt()
                     ? this.matches(body, this.computeDouble(body), Double.NaN, Double.NaN, false, d)
                     : this.matches(body, this.valueArray[j], this.valueArrayAlt[j], this.valueArrayNext[j], false, d)
               );
            if (!flag5) {
               return -1;
            }

            if (flag3) {
               flag2 = true;
            }

            if (flag2 && body.checkAlt()) {
               if (this.matches(body)) {
                  return num;
               }

               if (!flag4 && !this.matchesAlt(body, d)) {
                  return -1;
               }
            }

            if (body.getDoubleNext() < this.valueCore) {
               return -1;
            }

            if (num == num2) {
               break;
            }

            num++;
         }
      }

      return -1;
   }

   public final boolean matchesAlt(NeoPilot.Body arg, double d) {
      return Math.abs(arg.getDoubleNext() - this.countNext) < 1.0E-7
         && this.matches(arg.getDoubleAux(), this.count, d)
         && this.matches(arg.getDouble(), this.countAlt, d);
   }

   public final boolean matches(NeoPilot.Body arg) {
      return (int)Math.floor(arg.getDoubleAux()) == this.count
         && (int)Math.floor(arg.getDouble()) == this.countAlt
         && Math.abs(arg.getDoubleNext() - this.countNext) < 1.0E-7;
   }

   public final double computeDouble(NeoPilot.Body arg) {
      return Math.toDegrees(Math.atan2(this.countAlt + 0.5 - arg.getDouble(), this.count + 0.5 - arg.getDoubleAux()));
   }

   public final boolean matches(NeoPilot.Body arg, double d, double e, double f, boolean bl, double g) {
      double dVal = this.computeDoubleAlt(arg, d);
      double dVal2 = 0.0;
      double dVal3 = 0.0;
      if (dVal == d && !Double.isNaN(e)) {
         dVal2 = e;
         dVal3 = f;
      } else {
         double dVal4 = Math.toRadians(dVal);
         dVal2 = Math.cos(dVal4);
         dVal3 = Math.sin(dVal4);
      }

      arg.applySub(dVal);
      boolean flag2 = arg.checkAlt();
      boolean flag3 = arg.check();
      if (bl) {
         if (!flag2) {
            return false;
         }

         arg.applyCore(Math.max(VALUEAux, arg.getDoubleExtra()));
         if (flag3) {
            arg.applyNext(arg.getDoubleCore() + 0.2 * dVal2);
            arg.applyAux(arg.getDoubleAlt() + 0.2 * dVal3);
         }
      }

      double dVal5 = flag2 ? (flag3 ? VALUE : VALUEAlt) : (flag3 ? 0.02547999919623134 : 0.01959999994337558);
      arg.applyNext(arg.getDoubleCore() + dVal5 * dVal2);
      arg.applyAux(arg.getDoubleAlt() + dVal5 * dVal3);
      double dVal6 = arg.getDoubleExtra();
      boolean flag4 = false;
      if (dVal6 < 0.0) {
         int num = this.computeInt(arg, dVal6);
         if (num != Integer.MIN_VALUE) {
            if (!this.matches(arg.getDoubleAux(), arg.getDouble(), num, g)) {
               return false;
            }

            arg.applyExtra(num);
            flag4 = true;
         } else {
            arg.applyExtra(arg.getDoubleNext() + dVal6);
         }
      } else if (dVal6 > 0.0) {
         if (this.matches(arg, dVal6)) {
            return false;
         }

         arg.applyExtra(arg.getDoubleNext() + dVal6);
      }

      double dVal7 = arg.getDoubleCore();
      double dVal8 = arg.getDoubleAlt();
      double dVal9 = 0.0;
      double dVal10 = 0.0;
      if (Math.abs(dVal7) >= Math.abs(dVal8)) {
         dVal9 = this.computeDoubleNext(arg, dVal7);
         if (Double.isNaN(dVal9)) {
            return false;
         }

         arg.apply(arg.getDoubleAux() + dVal9);
         dVal10 = this.computeDouble(arg, dVal8);
         if (Double.isNaN(dVal10)) {
            return false;
         }

         arg.applyMain(arg.getDouble() + dVal10);
      } else {
         dVal10 = this.computeDouble(arg, dVal8);
         if (Double.isNaN(dVal10)) {
            return false;
         }

         arg.applyMain(arg.getDouble() + dVal10);
         dVal9 = this.computeDoubleNext(arg, dVal7);
         if (Double.isNaN(dVal9)) {
            return false;
         }

         arg.apply(arg.getDoubleAux() + dVal9);
      }

      boolean flag5 = Math.abs(dVal9 - dVal7) >= 1.0E-5;
      boolean flag6 = Math.abs(dVal10 - dVal8) >= 1.0E-5;
      if (flag5) {
         arg.applyNext(0.0);
      }

      if (flag6) {
         arg.applyAux(0.0);
      }

      arg.apply(!flag5 && !flag6 || this.matches(dVal2, dVal3, dVal9, dVal10));
      double dVal11 = flag2 ? VALUENext : 0.91F;
      arg.applyNext(arg.getDoubleCore() * dVal11);
      arg.applyAux(arg.getDoubleAlt() * dVal11);
      arg.applyCore(((flag4 ? 0.0 : dVal6) - VALUECore) * 0.98F);
      arg.applyAlt(flag4);
      return true;
   }

   public final boolean matches(double d, double e, double f, double g) {
      double dVal = f * f + g * g;
      if (dVal < 1.0E-5F) {
         return false;
      }

      double dVal2 = (d * f + e * g) / Math.sqrt(dVal);
      return Math.acos(RangesKt.coerceIn(dVal2, -1.0, 1.0)) < 0.13962634F;
   }

   public final double computeDoubleAlt(NeoPilot.Body arg, double d) {
      double dVal = (d - arg.getDoubleSub()) % 360.0;
      if (dVal > 180.0) {
         dVal -= 360.0;
      }

      if (dVal <= -180.0) {
         dVal += 360.0;
      }

      if (Double.isInfinite(this.valueMain)) {
         return arg.getDoubleSub() + RangesKt.coerceIn(dVal, -this.valueNext, this.valueNext);
      }

      double dVal2 = MouseHand.REF.compute(dVal, 0.0, arg.getDoubleMain(), 0.0, this.valueNext, this.valueMain).getDoubleNext();
      arg.applyAlt(this.valueSub > 0.0 ? MathKt.roundToInt(dVal2 / this.valueSub) * this.valueSub : dVal2);
      return arg.getDoubleSub() + arg.getDoubleMain();
   }

   public final int computeInt(NeoPilot.Body arg, double d) {
      double dVal = arg.getDoubleNext() + d;

      for (int num = (int)Math.floor(arg.getDoubleNext() + 1.0E-7); num >= dVal - 1.0E-7; num--) {
         if (this.matches(arg.getDoubleAux(), arg.getDouble(), num - 1)) {
            return num;
         }
      }

      return Integer.MIN_VALUE;
   }

   public final boolean matches(double d, double e, int i) {
      int num = this.computeInt(d - 0.3F + 1.0E-7);
      int num2 = this.computeInt(d + 0.3F - 1.0E-7);
      if (num <= num2) {
         while (true) {
            int num3 = this.computeInt(e - 0.3F + 1.0E-7);
            int num4 = this.computeInt(e + 0.3F - 1.0E-7);
            if (num3 <= num4) {
               while (true) {
                  if (this.ref.compute(num, num3, i) != 0) {
                     return true;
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

      return false;
   }

   public final boolean matches(double d, double e, int i, double f) {
      boolean flag2 = false;
      int num = this.computeInt(d - 0.3F + 1.0E-7);
      int num2 = this.computeInt(d + 0.3F - 1.0E-7);
      if (num <= num2) {
         while (true) {
            int num3 = this.computeInt(e - 0.3F + 1.0E-7);
            int num4 = this.computeInt(e + 0.3F - 1.0E-7);
            if (num3 <= num4) {
               while (true) {
                  byte byteVal = this.ref.compute(num, num3, i - 1);
                  if (byteVal == 2) {
                     return false;
                  }

                  if (byteVal == 1 && this.matches(d, num, f) && this.matches(e, num3, f)) {
                     flag2 = true;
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

      return flag2;
   }

   public final boolean matches(double d, int i, double e) {
      double dVal = 0.3F - Math.max(e, 1.0E-7);
      return d + dVal > i && d - dVal < i + 1;
   }

   public final boolean matches(NeoPilot.Body arg, double d) {
      int num = this.computeInt(arg.getDoubleNext() + 1.8F - 1.0E-7);
      int num2 = this.computeInt(arg.getDoubleNext() + d + 1.8F - 1.0E-7);
      if (num2 == num) {
         return false;
      }

      int num3 = this.computeInt(arg.getDouble() - 0.3F + 1.0E-7);
      int num4 = this.computeInt(arg.getDouble() + 0.3F - 1.0E-7);
      if (num3 <= num4) {
         while (true) {
            int num5 = this.computeInt(arg.getDoubleAux() - 0.3F + 1.0E-7);
            int num6 = this.computeInt(arg.getDoubleAux() + 0.3F - 1.0E-7);
            if (num5 <= num6) {
               while (true) {
                  if (this.ref.matches(num5, num3, num + 1, num2)) {
                     return true;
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

      return false;
   }

   public final double computeDoubleNext(NeoPilot.Body arg, double d) {
      if (d == 0.0) {
         return 0.0;
      }

      int num = this.computeInt(arg.getDouble() - 0.3F + 1.0E-7);
      int num2 = this.computeInt(arg.getDouble() + 0.3F - 1.0E-7);
      int num3 = this.computeInt(arg.getDoubleNext() + 1.0E-7);
      int num4 = this.computeInt(arg.getDoubleNext() + 1.8F - 1.0E-7);
      if (d > 0.0) {
         double dVal = arg.getDoubleAux() + 0.3F;
         int num5 = (int)Math.ceil(dVal - 1.0E-7);

         label67:
         for (int num6 = (int)Math.ceil(dVal + d); num5 < num6; num5++) {
            int num7 = num;
            if (num7 <= num2) {
               while (!this.ref.matches(num5, num7, num3, num4)) {
                  if (num7 == num2) {
                     continue label67;
                  }

                  num7++;
               }

               return this.matches(num5, num7, num3, num4) ? Double.NaN : num5 - dVal;
            }
         }
      } else {
         double dVal2 = arg.getDoubleAux() - 0.3F;
         int num8 = (int)Math.floor(dVal2 + 1.0E-7) - 1;
         int num9 = (int)Math.floor(dVal2 + d);
         if (num9 <= num8) {
            while (true) {
               int num10 = num;
               if (num10 <= num2) {
                  while (true) {
                     if (this.ref.matches(num8, num10, num3, num4)) {
                        return this.matches(num8, num10, num3, num4) ? Double.NaN : num8 + 1 - dVal2;
                     }

                     if (num10 == num2) {
                        break;
                     }

                     num10++;
                  }
               }

               if (num8 == num9) {
                  break;
               }

               num8--;
            }
         }
      }

      return d;
   }

   public final double computeDouble(NeoPilot.Body arg, double d) {
      if (d == 0.0) {
         return 0.0;
      }

      int num = this.computeInt(arg.getDoubleAux() - 0.3F + 1.0E-7);
      int num2 = this.computeInt(arg.getDoubleAux() + 0.3F - 1.0E-7);
      int num3 = this.computeInt(arg.getDoubleNext() + 1.0E-7);
      int num4 = this.computeInt(arg.getDoubleNext() + 1.8F - 1.0E-7);
      if (d > 0.0) {
         double dVal = arg.getDouble() + 0.3F;
         int num5 = (int)Math.ceil(dVal - 1.0E-7);

         label67:
         for (int num6 = (int)Math.ceil(dVal + d); num5 < num6; num5++) {
            int num7 = num;
            if (num7 <= num2) {
               while (!this.ref.matches(num7, num5, num3, num4)) {
                  if (num7 == num2) {
                     continue label67;
                  }

                  num7++;
               }

               return this.matches(num7, num5, num3, num4) ? Double.NaN : num5 - dVal;
            }
         }
      } else {
         double dVal2 = arg.getDouble() - 0.3F;
         int num8 = (int)Math.floor(dVal2 + 1.0E-7) - 1;
         int num9 = (int)Math.floor(dVal2 + d);
         if (num9 <= num8) {
            while (true) {
               int num10 = num;
               if (num10 <= num2) {
                  while (true) {
                     if (this.ref.matches(num10, num8, num3, num4)) {
                        return this.matches(num10, num8, num3, num4) ? Double.NaN : num8 + 1 - dVal2;
                     }

                     if (num10 == num2) {
                        break;
                     }

                     num10++;
                  }
               }

               if (num8 == num9) {
                  break;
               }

               num8--;
            }
         }
      }

      return d;
   }

   public final boolean matches(int i, int j, int k, int l) {
      return i < this.ref.getIntNext()
         || i >= this.ref.getIntNext() + this.ref.getIntMain()
         || j < this.ref.getIntExtra()
         || j >= this.ref.getIntExtra() + this.ref.getIntAlt()
         || k < this.ref.getIntSub()
         || l >= this.ref.getIntSub() + this.ref.getInt();
   }

   public final int computeInt(double d) {
      return (int)Math.floor(d);
   }

   public static final class Body {
      public double value;
      public double valueAlt;
      public double valueNext;
      public double valueMain;
      public double valueSub;
      public double valueExtra;
      public double valueCore;
      public double valueAux;
      public boolean flag;
      public boolean flagAlt = true;

      public final double getDoubleAux() {
         return this.value;
      }

      public final void apply(double d) {
         this.value = d;
      }

      public final double getDouble() {
         return this.valueAlt;
      }

      public final void applyMain(double d) {
         this.valueAlt = d;
      }

      public final double getDoubleNext() {
         return this.valueNext;
      }

      public final void applyExtra(double d) {
         this.valueNext = d;
      }

      public final double getDoubleCore() {
         return this.valueMain;
      }

      public final void applyNext(double d) {
         this.valueMain = d;
      }

      public final double getDoubleAlt() {
         return this.valueSub;
      }

      public final void applyAux(double d) {
         this.valueSub = d;
      }

      public final double getDoubleExtra() {
         return this.valueExtra;
      }

      public final void applyCore(double d) {
         this.valueExtra = d;
      }

      public final double getDoubleSub() {
         return this.valueCore;
      }

      public final void applySub(double d) {
         this.valueCore = d;
      }

      public final double getDoubleMain() {
         return this.valueAux;
      }

      public final void applyAlt(double d) {
         this.valueAux = d;
      }

      public final boolean checkAlt() {
         return this.flag;
      }

      public final void applyAlt(boolean bl) {
         this.flag = bl;
      }

      public final boolean check() {
         return this.flagAlt;
      }

      public final void apply(boolean bl) {
         this.flagAlt = bl;
      }

      public final void apply(@NotNull NeoPilot.Body arg) {
         Intrinsics.checkNotNullParameter(arg, "");
         this.value = arg.value;
         this.valueAlt = arg.valueAlt;
         this.valueNext = arg.valueNext;
         this.valueMain = arg.valueMain;
         this.valueSub = arg.valueSub;
         this.valueExtra = arg.valueExtra;
         this.valueCore = arg.valueCore;
         this.valueAux = arg.valueAux;
         this.flag = arg.flag;
         this.flagAlt = arg.flagAlt;
      }
   }

   public static final class Command {
      public final double value;
      public final boolean flag;

      public Command(double d, boolean bl) {
         this.value = d;
         this.flag = bl;
      }

      public final double getDouble() {
         return this.value;
      }

      public final boolean check() {
         return this.flag;
      }
   }

   public static final class Companion {
      public Companion() {
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
