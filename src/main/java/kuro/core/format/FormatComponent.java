package kuro.core.format;

import java.util.List;
import kuro.core.math.MathApi;
import kuro.core.math.MathApi2;
import kuro.core.math.MathComponent2;
import kuro.core.math.MathComponent4;
import kuro.core.math.MathComponent6;
import kuro.core.math.MathMode;

public class FormatComponent extends MathComponent4 {
   public static final int COUNT = 4;
   public static final float AMOUNT = 5.0F;
   public static final float AMOUNTAlt = 14.0F;
   public static final float AMOUNTNext = 6.0F;
   public List<MathComponent2.Part2> list = List.of();
   public float[] amountArray = new float[0];
   public String[] textArray = new String[0];
   public String[] textArrayAlt = new String[0];

   public FormatComponent() {
      this.compute(MathComponent4.Mode2.REFAlt, MathComponent4.Mode.REF, 0.0F, 24.0F);
   }

   @Override
   public void apply(MathApi2 arg, MathApi arg2) {
      this.list = arg2.getListNext();
      int num = this.list == null ? 0 : Math.min(4, this.list.size());
      this.amountMain = 28.0F;
      this.amountArray = new float[num];
      this.textArray = new String[num];
      this.textArrayAlt = new String[num];
      if (num == 0) {
         this.amountNext = arg2.check() ? arg.computeFloat(MathMode.REF, "No active cooldowns", 10.3F) + 22.0F : 0.0F;
      } else {
         this.amountNext = (num - 1) * 5.0F;

         for (int num2 = 0; num2 < num; num2++) {
            MathComponent2.Part2 part2 = this.list.get(num2);
            if (part2.amount >= 60.0F) {
               this.textArray[num2] = MathComponent6.formatText((int)Math.ceil(part2.amount));
               this.textArrayAlt[num2] = "";
            } else if (part2.amount < 10.0F) {
               this.textArray[num2] = MathComponent6.formatText(part2.amount);
               this.textArrayAlt[num2] = "s";
            } else {
               this.textArray[num2] = String.valueOf((int)Math.ceil(part2.amount));
               this.textArrayAlt[num2] = "s";
            }

            this.amountArray[num2] = 29.0F
               + MathComponent6.computeFloat(arg, MathMode.REFNext, this.textArray[num2], this.textArrayAlt[num2], 11.0F, 8.6F)
               + 10.0F;
            this.amountNext = this.amountNext + this.amountArray[num2];
         }
      }
   }

   @Override
   public void apply(MathApi2 arg, MathApi arg2, float f, float g) {
      float fVal = g + 14.0F;
      if (this.amountArray.length == 0) {
         MathComponent6.apply(arg, f, g, this.amountNext, 28.0F);
         arg.apply(MathMode.REF, "No active cooldowns", f + 11.0F, fVal, 10.3F, -6907749);
      } else {
         for (int num = 0; num < this.amountArray.length; num++) {
            MathComponent2.Part2 part2 = this.list.get(num);
            MathComponent6.apply(arg, f, g, this.amountArray[num], 28.0F);
            arg.applyNext(part2.obj, f + 9.0F + 7.0F, fVal - 1.0F, 14.0F);
            MathComponent6.computeFloat(
               arg, MathMode.REFNext, this.textArray[num], this.textArrayAlt[num], f + 9.0F + 14.0F + 6.0F, fVal - 1.0F, 11.0F, -1, 8.6F
            );
            float fVal2 = part2.amountAlt <= 0.0F ? 0.0F : part2.amount / part2.amountAlt;
            MathComponent6.apply(arg, f + 7.0F, g + 28.0F - 5.0F, this.amountArray[num] - 14.0F, fVal2, -7502088);
            f += this.amountArray[num] + 5.0F;
         }
      }
   }
}
