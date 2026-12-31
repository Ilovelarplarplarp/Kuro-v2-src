package kuro.core.format;

import java.util.List;
import kuro.core.math.MathApi;
import kuro.core.math.MathApi2;
import kuro.core.math.MathComponent2;
import kuro.core.math.MathComponent4;
import kuro.core.math.MathComponent6;
import kuro.core.math.MathMode;
import kuro.core.math.MathMode2;

public class Keybinds extends MathComponent4 {
   public static final int COUNT = 12;
   public static final float AMOUNT = 2.6F;
   public static final float AMOUNTAlt = 16.0F;
   public static final float AMOUNTNext = 18.0F;
   public List<MathComponent2.Part4> list = List.of();
   public String text;

   public Keybinds() {
      this.compute(MathComponent4.Mode2.REF, MathComponent4.Mode.REF, 24.0F, 120.0F);
   }

   @Override
   public void apply(MathApi2 arg, MathApi arg2) {
      List list2 = arg2.getList();
      if (list2 == null) {
         list2 = List.of();
      }

      if (list2.isEmpty() && !arg2.check()) {
         this.amountNext = 0.0F;
      } else {
         this.list = list2.size() > 12 ? list2.subList(0, 12) : list2;
         long longVal = list2.stream().filter(argVal -> ((MathComponent2.Part4)argVal).flag).count();
         this.text = longVal + "/" + list2.size();
         float fVal = MathComponent6.computeFloat(arg, "Keybinds", this.text);

         for (MathComponent2.Part4 part4 : this.list) {
            fVal = Math.max(fVal, 27.0F + arg.computeFloat(MathMode.REFAlt, part4.text, 10.3F) + 18.0F + MathComponent6.computeFloat(arg, part4.textAlt) + 11.0F);
         }

         if (this.list.isEmpty()) {
            fVal = Math.max(fVal, arg.computeFloat(MathMode.REF, "No keybinds assigned", 10.3F) + 22.0F);
         }

         this.amountNext = fVal;
         this.amountMain = MathComponent6.computeFloat(this.list.size());
      }
   }

   @Override
   public void apply(MathApi2 arg, MathApi arg2, float f, float g) {
      MathComponent6.apply(arg, f, g, this.amountNext, this.amountMain);
      float fVal = MathComponent6.computeFloat(arg, MathMode2.REFCore, "Keybinds", this.text, f, g, this.amountNext);
      if (this.list.isEmpty()) {
         MathComponent6.apply(arg, "No keybinds assigned", f, fVal);
      } else {
         for (MathComponent2.Part4 part4 : this.list) {
            float fVal2 = fVal + 11.0F;
            arg.apply(f + 11.0F + 3.0F - 2.6F, fVal2 - 2.6F, 5.2F, 5.2F, 2.6F, part4.flag ? -7502088 : -11315364);
            arg.apply(MathMode.REFAlt, part4.text, f + 11.0F + 16.0F, fVal2, 10.3F, part4.flag ? -1 : -6907749);
            MathComponent6.computeFloat(arg, part4.textAlt, f + this.amountNext - 11.0F, fVal2, part4.flag ? -2104346 : -6907749);
            fVal += 22.0F;
         }
      }
   }
}
