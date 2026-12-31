package kuro.core.format;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kuro.core.math.MathApi;
import kuro.core.math.MathApi2;
import kuro.core.math.MathComponent2;
import kuro.core.math.MathComponent4;
import kuro.core.math.MathComponent6;
import kuro.core.math.MathMode;
import kuro.core.math.MathMode2;

public class Effects extends MathComponent4 {
   public static final float AMOUNT = 18.0F;
   public static final float AMOUNTAlt = 20.0F;
   public List<MathComponent2.Part6> list = List.of();
   public float[] amountArray = new float[0];
   public final Map<String, Integer> map = new HashMap<>();
   public final Map<String, Float> mapAlt = new HashMap<>();

   public Effects() {
      this.compute(MathComponent4.Mode2.REFNext, MathComponent4.Mode.REF, 24.0F, 120.0F);
   }

   public static boolean matches(MathComponent2.Part6 arg) {
      return arg.countAlt == Integer.MAX_VALUE;
   }

   public static String formatTextNext(MathComponent2.Part6 arg) {
      return matches(arg) ? "∞" : MathComponent6.formatText(arg.countAlt);
   }

   public static String formatText(MathComponent2.Part6 arg) {
      String str = MathComponent6.formatTextAlt(arg.count);
      return str.isEmpty() ? arg.text : arg.text + " " + str;
   }

   public static int computeInt(MathComponent2.Part6 arg) {
      if (matches(arg)) {
         return -2104346;
      } else {
         return arg.countAlt <= 10 ? -1089702 : (arg.countAlt <= 30 ? -871094 : -2104346);
      }
   }

   @Override
   public void apply(MathApi2 arg, MathApi arg2) {
      this.list = arg2.getListMain();
      if (this.list == null) {
         this.list = List.of();
      }

      if (this.list.isEmpty()) {
         this.map.clear();
         if (!arg2.check()) {
            this.amountNext = 0.0F;
            return;
         }
      }

      this.map.keySet().retainAll(this.list.stream().map(argVal -> argVal.text).toList());
      this.mapAlt.keySet().retainAll(this.map.keySet());
      this.amountArray = new float[this.list.size()];
      float fVal = MathComponent6.computeFloat(arg, "Effects", this.list.isEmpty() ? null : String.valueOf(this.list.size()));

      for (int num = 0; num < this.list.size(); num++) {
         MathComponent2.Part6 part6 = this.list.get(num);
         if (!matches(part6)) {
            this.map.merge(part6.text, part6.countAlt, Math::max);
         }

         this.amountArray[num] = arg.computeFloat(MathMode.REFNext, formatTextNext(part6), 10.3F);
         fVal = Math.max(fVal, 29.0F + arg.computeFloat(MathMode.REFAlt, formatText(part6), 10.3F) + 20.0F + this.amountArray[num] + 11.0F);
      }

      if (this.list.isEmpty()) {
         fVal = Math.max(fVal, arg.computeFloat(MathMode.REF, "No active effects", 10.3F) + 22.0F);
      }

      this.amountNext = fVal;
      this.amountMain = MathComponent6.computeFloat(this.list.size());
   }

   @Override
   public void apply(MathApi2 arg, MathApi arg2, float f, float g) {
      MathComponent6.apply(arg, f, g, this.amountNext, this.amountMain);
      float fVal = MathComponent6.computeFloat(
         arg, MathMode2.REFAux, "Effects", this.list.isEmpty() ? null : String.valueOf(this.list.size()), f, g, this.amountNext
      );
      if (this.list.isEmpty()) {
         MathComponent6.apply(arg, "No active effects", f, fVal);
      } else {
         for (int num = 0; num < this.list.size(); num++) {
            MathComponent2.Part6 part6 = this.list.get(num);
            float fVal2 = fVal + 11.0F - 1.5F;
            arg.apply(part6.obj, f + 11.0F + 5.5F, fVal2, 11.0F);
            arg.apply(MathMode.REFAlt, formatText(part6), f + 11.0F + 18.0F, fVal2, 10.3F, -1);
            arg.apply(MathMode.REFNext, formatTextNext(part6), f + this.amountNext - 11.0F - this.amountArray[num], fVal2, 10.3F, computeInt(part6));
            if (!matches(part6)) {
               int num2 = this.map.getOrDefault(part6.text, part6.countAlt);
               float fVal3 = f + 11.0F + 18.0F;
               float fVal4 = this.amountNext - 22.0F - 18.0F;
               float fVal5 = num2 <= 0 ? 0.0F : (float)part6.countAlt / num2;
               float fVal6 = MathComponent6.computeFloat(this.mapAlt.getOrDefault(part6.text, fVal5), fVal5, 3.0F);
               this.mapAlt.put(part6.text, fVal6);
               MathComponent6.apply(arg, fVal3, fVal + 22.0F - 4.0F, fVal4, fVal6, part6.countAlt <= 10 ? -1089702 : -7502088);
            }

            fVal += 22.0F;
         }
      }
   }
}
