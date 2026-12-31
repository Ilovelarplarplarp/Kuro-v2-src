package kuro.core.format;

import kuro.core.math.MathApi;
import kuro.core.math.MathApi2;
import kuro.core.math.MathComponent2;
import kuro.core.math.MathComponent3;
import kuro.core.math.MathComponent4;
import kuro.core.math.MathComponent6;
import kuro.core.math.MathMode;

public class FormatComponent6 extends MathComponent4 {
   public static final float AMOUNT = 9.0F;
   public static final float AMOUNTAlt = 30.0F;
   public static final float AMOUNTNext = 48.0F;
   public static final float AMOUNTMain = 11.0F;
   public static final float AMOUNTSub = 14.0F;
   public static final float AMOUNTExtra = 190.0F;
   public static final float AMOUNTCore = 58.0F;
   public MathComponent2.Part ref;
   public String text;
   public String textAlt;
   public String textNext;
   public float amount = -1.0F;
   public float amountAlt;
   public float amountNext;
   public Object obj;
   public float amountMain;

   public FormatComponent6() {
      this.compute(MathComponent4.Mode2.REFAlt, MathComponent4.Mode.REFAlt, 0.0F, -232.0F);
   }

   @Override
   public void apply(MathApi2 arg, MathApi arg2) {
      this.ref = arg2.getAlt();
      if (this.ref == null) {
         this.amountNext = 0.0F;
         this.obj = null;
      } else {
         float fVal = Float.isNaN(this.ref.amount)
            ? 1.0F
            : (this.ref.amountAlt <= 0.0F ? 0.0F : Math.max(0.0F, Math.min(1.0F, this.ref.amount / this.ref.amountAlt)));
         if (this.ref.obj != this.obj) {
            this.amount = this.amountAlt = fVal;
            this.amountNext = 0.0F;
            this.obj = this.ref.obj;
            this.amountMain = this.ref.amount;
         }

         if (this.ref.amount < this.amountMain - 0.01F) {
            this.amountNext = 1.0F;
         }

         this.amountMain = this.ref.amount;
         this.amount = MathComponent6.computeFloat(this.amount, fVal, 14.0F);
         this.amountAlt = this.amountAlt < this.amount ? this.amount : MathComponent6.computeFloat(this.amountAlt, this.amount, 2.5F);
         this.amountNext = Math.max(0.0F, this.amountNext - MathComponent6.amount / 0.35F);
         this.text = Float.isNaN(this.ref.amount) ? "?" : MathComponent6.formatText(Math.max(0.0F, this.ref.amount));
         this.textAlt = this.ref.amountNext < 0.0F ? null : MathComponent6.formatText(this.ref.amountNext) + "m";
         this.textNext = !(this.ref.amountMain < 0.0F) && !Float.isNaN(this.ref.amount)
            ? (this.ref.amountMain - this.ref.amount >= 0.0F ? "+" : "") + MathComponent6.formatText(this.ref.amountMain - this.ref.amount)
            : null;
         float fVal2 = 48.0F
            + arg.computeFloat(MathMode.REFNext, this.ref.text, 11.5F)
            + 16.0F
            + MathComponent6.computeFloat(arg, MathMode.REFNext, this.text, " hp", 11.5F, 8.6F)
            + 9.0F;
         float fVal3 = 148.0F
            + (this.textAlt == null ? 0.0F : arg.computeFloat(MathMode.REF, this.textAlt, 8.6F) + 8.0F)
            + (this.textNext == null ? 0.0F : MathComponent6.computeFloat(arg, this.textNext))
            + 9.0F;
         this.amountNext = Math.max(190.0F, Math.max(fVal2, fVal3));
         this.amountMain = 58.0F;
      }
   }

   public static int computeInt(float f) {
      return f <= 0.25F ? -1089702 : (f <= 0.5F ? -871094 : -7502088);
   }

   @Override
   public void apply(MathApi2 arg, MathApi arg2, float f, float g) {
      MathComponent6.apply(arg, f, g, this.amountNext, this.amountMain);
      if (this.amountNext > 0.0F) {
         arg.apply(f, g, this.amountNext, this.amountMain, 9.0F, MathComponent6.computeInt(-1089702, 0.16F * this.amountNext));
      }

      float fVal = 1.5F * this.amountNext;
      arg.apply(this.ref.obj, f + 9.0F + fVal, g + 9.0F + fVal, 30.0F - fVal * 2.0F, 6.0F);
      float fVal2 = g + 9.0F + 7.0F;
      float fVal3 = g + 9.0F + 30.0F - 6.0F;
      float fVal4 = f + this.amountNext - 9.0F;
      float fVal5 = MathComponent6.computeFloat(arg, MathMode.REFNext, this.text, " hp", 11.5F, 8.6F);
      float fVal6 = fVal4 - fVal5 - 12.0F - (f + 48.0F);
      arg.apply(MathMode.REFNext, MathComponent6.formatText(arg, MathMode.REFNext, this.ref.text, 11.5F, fVal6), f + 48.0F, fVal2, 11.5F, -1);
      float fVal7 = Float.isNaN(this.ref.amount)
         ? 1.0F
         : (this.ref.amountAlt <= 0.0F ? 0.0F : Math.max(0.0F, Math.min(1.0F, this.ref.amount / this.ref.amountAlt)));
      MathComponent6.computeFloat(arg, MathMode.REFNext, this.text, " hp", fVal4 - fVal5, fVal2, 11.5F, fVal7 <= 0.25F ? -1089702 : -1, 8.6F);

      for (int num = 0; num < 6; num++) {
         Object obj2 = this.ref.objArray != null && num < this.ref.objArray.length ? this.ref.objArray[num] : null;
         float fVal8 = f + 48.0F + 14.0F * num + 5.5F;
         if (obj2 != null) {
            arg.applyNext(obj2, fVal8, fVal3, 11.0F);
         } else {
            arg.apply(fVal8 - 1.5F, fVal3 - 1.5F, 3.0F, 3.0F, 1.5F, MathComponent3.COUNT_11);
         }
      }

      float fVal9 = fVal4;
      if (this.textNext != null) {
         fVal9 = MathComponent6.computeFloat(arg, this.textNext, fVal9, fVal3, this.ref.amountMain >= this.ref.amount ? -10497139 : -1089702) - 8.0F;
      }

      if (this.textAlt != null) {
         arg.apply(MathMode.REF, this.textAlt, fVal9 - arg.computeFloat(MathMode.REF, this.textAlt, 8.6F), fVal3, 8.6F, -6907749);
      }

      float fVal10 = f + 9.0F;
      float fVal11 = g + this.amountMain - 9.0F - 1.0F;
      float fVal12 = this.amountNext - 18.0F;
      MathComponent6.apply(arg, fVal10, fVal11, fVal12, this.amountAlt, MathComponent6.computeInt(-1, 0.35F));
      MathComponent6.applyAlt(arg, fVal10, fVal11, fVal12, this.amount, computeInt(this.amount));
   }
}
