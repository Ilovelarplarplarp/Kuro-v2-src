package kuro.core.math;

import java.util.ArrayList;
import java.util.List;
import kuro.core.format.Effects;
import kuro.core.format.FormatComponent;
import kuro.core.format.FormatComponent2;
import kuro.core.format.FormatComponent3;
import kuro.core.format.FormatComponent4;
import kuro.core.format.FormatComponent5;
import kuro.core.format.FormatComponent6;
import kuro.core.format.Keybinds;

public final class MathComponent5 {
   public final MathComponent5.Part ref = new MathComponent5.Part();
   public final MathComponent refAlt = new MathComponent();
   public final List<MathComponent4> list = new ArrayList<>();
   public final FormatComponent3 refNext = new FormatComponent3();
   public final FormatComponent refMain = new FormatComponent();
   public final FormatComponent4 refSub = new FormatComponent4();
   public final Keybinds refExtra = new Keybinds();
   public final Effects refCore = new Effects();
   public final FormatComponent6 refAux = new FormatComponent6();
   public final FormatComponent2 ref_8 = new FormatComponent2(this.refAlt);
   public final FormatComponent5 ref_9 = new FormatComponent5();

   public MathComponent5() {
      this.list.add(this.refNext);
      this.list.add(this.refMain);
      this.list.add(this.refSub);
      this.list.add(this.refExtra);
      this.list.add(this.refCore);
      this.list.add(this.refAux);
      this.list.add(this.ref_8);
      this.list.add(this.ref_9);
   }

   public void apply(MathApi2 arg, MathApi arg2, float f, float g) {
      float fVal = this.ref.amount > 0.0F ? this.ref.amount : f / 2048.0F;
      float fVal2 = f / fVal;
      float fVal3 = g / fVal;
      arg.apply(fVal);

      for (MathComponent4 mathComponent4 : this.list) {
         if (mathComponent4.flag) {
            mathComponent4.apply(arg, arg2);
            if (!(mathComponent4.amountNext <= 0.0F) && !(mathComponent4.amountMain <= 0.0F)) {
               mathComponent4.apply(arg, arg2, mathComponent4.computeFloat(fVal2), mathComponent4.computeFloatAlt(fVal3));
            }
         }
      }

      arg.updateAlt();
   }

   public static final class Part {
      public float amount = 0.0F;
   }
}
