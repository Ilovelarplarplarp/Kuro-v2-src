package kuro.core.format;

import java.util.List;
import kuro.core.math.MathApi;
import kuro.core.math.MathApi2;
import kuro.core.math.MathComponent;
import kuro.core.math.MathComponent4;
import kuro.core.math.MathComponent6;
import kuro.core.math.MathMode;

public class FormatComponent2 extends MathComponent4 {
   public final MathComponent ref;
   public List<MathComponent.Part> list = List.of();
   public float[] amountArray = new float[0];
   public static final float AMOUNT = 18.0F;
   public static final float AMOUNTAlt = 5.0F;
   public static final float AMOUNTNext = 6.0F;

   public FormatComponent2(MathComponent arg) {
      this.ref = arg;
      this.compute(MathComponent4.Mode2.REFAlt, MathComponent4.Mode.REFAlt, 0.0F, -1.0F);
   }

   public static String formatText(MathComponent.Part arg) {
      return arg.textAlt != null && arg.textAlt.length() != 0 ? "  " + arg.textAlt : null;
   }

   public static MathMode compute(MathComponent.Part arg) {
      return arg.flag ? MathMode.REFNext : MathMode.REFAlt;
   }

   @Override
   public void apply(MathApi2 arg, MathApi arg2) {
      this.list = this.ref.getList();
      int num = this.list.size();
      if (num == 0) {
         this.amountNext = 0.0F;
      } else {
         this.amountArray = new float[num];
         float fVal = 0.0F;

         for (int num2 = 0; num2 < num; num2++) {
            MathComponent.Part part = this.list.get(num2);
            this.amountArray[num2] = 29.0F + MathComponent6.computeFloat(arg, compute(part), part.text, formatText(part), 10.8F, 9.6F) + 11.0F + 2.0F;
            fVal = Math.max(fVal, this.amountArray[num2]);
         }

         this.amountNext = fVal;
         this.amountMain = num * 28.0F + (num - 1) * 5.0F;
      }
   }

   @Override
   public void apply(MathApi2 arg, MathApi arg2, float f, float g) {
      for (int num = 0; num < this.list.size(); num++) {
         MathComponent.Part part = this.list.get(num);
         float fVal = MathComponent.computeFloatAlt(part);
         float fVal2 = f + (this.amountNext - this.amountArray[num]) / 2.0F;
         float fVal3 = g + num * 33.0F + (1.0F - fVal) * 6.0F;
         float fVal4 = fVal3 + 14.0F - 0.5F;
         arg.applyAlt(fVal);
         MathComponent6.apply(arg, fVal2, fVal3, this.amountArray[num], 28.0F);
         float fVal5 = fVal2 + 11.0F + 6.0F;
         if (part.ref != null) {
            arg.apply(part.ref, fVal5, fVal4, 11.0F, -7502088);
         } else if (part.obj != null) {
            arg.applyNext(part.obj, fVal5, fVal4, 13.0F);
         } else if (part.objAlt != null) {
            arg.apply(part.objAlt, fVal5, fVal4, 12.0F);
         }

         MathComponent6.computeFloat(arg, compute(part), part.text, formatText(part), fVal2 + 11.0F + 18.0F, fVal4, 10.8F, part.flag ? -1 : -2104346, 9.6F);
         float fVal6 = 1.0F - MathComponent.computeFloat(part);
         if (fVal6 > 0.0F) {
            arg.apply(fVal2 + 8.0F, fVal3 + 28.0F - 3.0F, (this.amountArray[num] - 16.0F) * fVal6, 1.5F, 0.75F, MathComponent6.computeInt(-7502088, 0.7F));
         }

         arg.update();
      }
   }
}
