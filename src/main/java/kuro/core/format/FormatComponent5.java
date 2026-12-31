package kuro.core.format;

import java.util.List;
import kuro.core.math.MathApi;
import kuro.core.math.MathApi2;
import kuro.core.math.MathComponent2;
import kuro.core.math.MathComponent3;
import kuro.core.math.MathComponent4;
import kuro.core.math.MathComponent6;
import kuro.core.math.MathMode;

public class FormatComponent5 extends MathComponent4 {
   public static final float AMOUNT = 20.0F;
   public static final float AMOUNTAlt = 30.0F;
   public static final float AMOUNTNext = 6.0F;
   public static final float AMOUNTMain = 10.0F;
   public static final float AMOUNTSub = 7.0F;
   public static final float AMOUNTExtra = 4.0F;
   public static final float AMOUNTCore = 4.0F;
   public static final float AMOUNTAux = 3.0F;
   public static final float AMOUNT_8 = 7.5F;
   public static final float AMOUNT_9 = 6.0F;
   public static final float AMOUNT_10 = 51.5F;
   public List<MathComponent2.Part5> list = List.of();

   public FormatComponent5() {
      this.compute(MathComponent4.Mode2.REFAlt, MathComponent4.Mode.REFAlt, 0.0F, 225.5F);
   }

   @Override
   public void apply(MathApi2 arg, MathApi arg2) {
      this.list = arg2.getListAlt() == null ? List.of() : arg2.getListAlt();
      if (this.list.isEmpty()) {
         this.amountNext = 0.0F;
      } else {
         this.amountNext = 20.0F + this.list.size() * 30.0F + (this.list.size() - 1) * 6.0F;
         this.amountMain = 51.5F;
      }
   }

   @Override
   public void apply(MathApi2 arg, MathApi arg2, float f, float g) {
      MathComponent6.apply(arg, f, g, this.amountNext, this.amountMain);
      float fVal = f + 10.0F + 15.0F;

      for (MathComponent2.Part5 part5 : this.list) {
         arg.applyNext(part5.obj, fVal, g + 7.0F + 10.0F, 20.0F);
         float fVal2 = fVal - 15.0F;
         float fVal3 = g + 7.0F + 20.0F + 4.0F;
         arg.apply(fVal2, fVal3, 30.0F, 4.0F, 2.0F, MathComponent3.COUNT_11);
         if (part5.amount >= 0.0F) {
            int num = computeInt(part5.amount);
            arg.apply(fVal2 - 1.0F, fVal3 - 1.0F, Math.max(4.0F, 30.0F * part5.amount) + 2.0F, 6.0F, 3.0F, num & 16777215 | 855638016);
            arg.apply(fVal2, fVal3, Math.max(4.0F, 30.0F * part5.amount), 4.0F, 2.0F, num);
            String str = Integer.toString(part5.count);
            arg.apply(MathMode.REFNext, str, fVal - arg.computeFloat(MathMode.REFNext, str, 7.5F) / 2.0F, fVal3 + 4.0F + 3.0F + 3.75F, 7.5F, num);
         } else {
            arg.apply(fVal2, fVal3, 30.0F, 4.0F, 2.0F, -6907749);
         }

         fVal += 36.0F;
      }
   }

   public static int computeInt(float f) {
      return f > 0.5F ? -10497139 : (f > 0.2F ? -871094 : -1089702);
   }
}
