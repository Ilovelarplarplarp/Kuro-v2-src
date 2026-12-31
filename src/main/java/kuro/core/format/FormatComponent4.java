package kuro.core.format;

import kuro.core.math.MathApi;
import kuro.core.math.MathApi2;
import kuro.core.math.MathComponent2;
import kuro.core.math.MathComponent3;
import kuro.core.math.MathComponent4;
import kuro.core.math.MathComponent6;

public class FormatComponent4 extends MathComponent4 {
   public static final int COUNT = 4;
   public static final float AMOUNT = 7.0F;
   public static final float AMOUNTAlt = 20.0F;
   public static final float AMOUNTNext = 2.0F;
   public static final float AMOUNTMain = 14.0F;
   public static final float AMOUNTSub = 4.0F;
   public MathComponent2.Part3[][] refArrayArray;
   public int count;

   public FormatComponent4() {
      this.compute(MathComponent4.Mode2.REFNext, MathComponent4.Mode.REF, 24.0F, 24.0F);
   }

   @Override
   public void apply(MathApi2 arg, MathApi arg2) {
      this.refArrayArray = arg2.get();
      this.count = this.refArrayArray == null ? 0 : Math.min(4, this.refArrayArray.length);
      if (this.count == 0) {
         this.amountNext = 0.0F;
      } else {
         this.amountNext = 210.0F;
         this.amountMain = 14.0F + this.count * 20.0F + (this.count - 1) * 2.0F + (this.count > 1 ? 4.0F : 0.0F);
      }
   }

   public float computeFloat(float f, int i) {
      return f + 7.0F + i * 22.0F + (this.count > 1 && i == this.count - 1 ? 4.0F : 0.0F);
   }

   @Override
   public void apply(MathApi2 arg, MathApi arg2, float f, float g) {
      MathComponent6.apply(arg, f, g, this.amountNext, this.amountMain);

      for (int num = 0; num < this.count; num++) {
         float fVal = this.computeFloat(g, num);

         for (int num2 = 0; num2 < 9; num2++) {
            float fVal2 = f + 7.0F + num2 * 22.0F;
            arg.apply(fVal2, fVal, 20.0F, 20.0F, 4.0F, MathComponent3.COUNT_11);
            MathComponent2.Part3 part3 = this.refArrayArray[num] != null && num2 < this.refArrayArray[num].length ? this.refArrayArray[num][num2] : null;
            if (part3 != null && part3.obj != null) {
               arg.applyNext(part3.obj, fVal2 + 10.0F, fVal + 10.0F, 14.0F);
               arg.applyAlt(part3.obj, fVal2 + 10.0F, fVal + 10.0F, 14.0F);
            }
         }
      }
   }
}
