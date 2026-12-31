package kuro.core.format;

import java.util.ArrayList;
import java.util.Locale;
import kuro.core.math.MathApi;
import kuro.core.math.MathApi2;
import kuro.core.math.MathComponent4;
import kuro.core.math.MathComponent6;
import kuro.core.math.MathMode;
import kuro.core.math.MathMode2;

public class FormatComponent3 extends MathComponent4 {
   public static final float AMOUNT = 9.0F;
   public static final float AMOUNTAlt = 6.0F;
   public FormatComponent3.Part2[] refArray = new FormatComponent3.Part2[0];
   public FormatComponent3.Part2[] refArrayAlt = new FormatComponent3.Part2[0];
   public float amount;
   public float amountAlt;

   public FormatComponent3() {
      this.compute(MathComponent4.Mode2.REF, MathComponent4.Mode.REF, 24.0F, 24.0F);
   }

   public static FormatComponent3.Part computeAlt(String string) {
      return new FormatComponent3.Part(string, true, -1);
   }

   public static FormatComponent3.Part compute(String string, int i) {
      return new FormatComponent3.Part(string, true, i);
   }

   public static FormatComponent3.Part compute(String string) {
      return new FormatComponent3.Part(string, false, -6907749);
   }

   public static int computeInt(float f, float g, float h, boolean bl) {
      if (bl ? !(f >= h) : !(f <= h)) {
         return (bl ? !(f >= g) : !(f <= g)) ? -1 : -871094;
      } else {
         return -1089702;
      }
   }

   @Override
   public void apply(MathApi2 arg, MathApi arg2) {
      ArrayList list = new ArrayList();
      ArrayList list2 = new ArrayList();
      if (arg2.matches("watermark")) {
         list.add(new FormatComponent3.Part2(MathMode2.REF, computeAlt(arg2.getTextNext())));
      }

      if (arg2.matches("fps")) {
         list.add(new FormatComponent3.Part2(null, compute(String.valueOf(arg2.getInt()), computeInt(arg2.getInt(), 45.0F, 25.0F, false)), compute(" fps")));
      }

      if (arg2.matches("speed")) {
         list.add(new FormatComponent3.Part2(null, computeAlt(String.format(Locale.US, "%.1f", arg2.getFloat())), compute(" bps")));
      }

      if (arg2.matches("tps")) {
         list.add(
            new FormatComponent3.Part2(
               null, compute(String.format(Locale.US, "%.1f", arg2.getFloatAlt()), computeInt(arg2.getFloatAlt(), 17.0F, 12.0F, false)), compute(" tps")
            )
         );
      }

      if (arg2.matches("ping") && arg2.getIntAlt() >= 0) {
         list.add(
            new FormatComponent3.Part2(null, compute(String.valueOf(arg2.getIntAlt()), computeInt(arg2.getIntAlt(), 120.0F, 250.0F, true)), compute(" ms"))
         );
      }

      if (arg2.matches("time")) {
         list2.add(new FormatComponent3.Part2(MathMode2.REFSub, computeAlt(arg2.getTextSub())));
      }

      if (arg2.matches("coords")) {
         list2.add(
            new FormatComponent3.Part2(
               MathMode2.REFExtra,
               compute("x "),
               computeAlt(arg2.checkAlt() ? String.valueOf((long)Math.floor(arg2.getDouble())) : String.format(Locale.US, "%.1f", arg2.getDouble())),
               compute("  y "),
               computeAlt(String.valueOf((long)Math.floor(arg2.getDoubleNext()))),
               compute("  z "),
               computeAlt(arg2.checkAlt() ? String.valueOf((long)Math.floor(arg2.getDoubleAlt())) : String.format(Locale.US, "%.1f", arg2.getDoubleAlt()))
            )
         );
         String str = arg2.getText();
         if (str != null) {
            list2.add(new FormatComponent3.Part2(null, compute(str)));
         }

         String str2 = arg2.getTextMain();
         if (str2 != null) {
            list2.add(new FormatComponent3.Part2(null, compute(str2)));
         }
      }

      String str3 = arg2.getTextAlt();
      if (str3 != null && arg2.matches("coords")) {
         list2.add(new FormatComponent3.Part2(null, computeAlt(str3)));
      }

      this.refArray = (FormatComponent3.Part2[])list.toArray(new FormatComponent3.Part2[0]);
      this.refArrayAlt = (FormatComponent3.Part2[])list2.toArray(new FormatComponent3.Part2[0]);
      if (this.refArray.length == 0 && this.refArrayAlt.length == 0) {
         this.amountNext = 0.0F;
      } else {
         float fVal = this.computeFloat(arg, this.refArray);
         float fVal2 = this.computeFloat(arg, this.refArrayAlt);
         this.amount = !(this.amount <= 0.0F) && !(fVal <= 0.0F) ? MathComponent6.computeFloat(this.amount, fVal, 14.0F) : fVal;
         this.amountAlt = !(this.amountAlt <= 0.0F) && !(fVal2 <= 0.0F) ? MathComponent6.computeFloat(this.amountAlt, fVal2, 14.0F) : fVal2;
         this.amountNext = Math.max(this.amount, this.amountAlt);
         this.amountMain = 61.0F;
      }
   }

   public static MathMode compute(FormatComponent3.Part arg) {
      return arg.flag ? MathMode.REFNext : MathMode.REF;
   }

   public static float computeFloat(FormatComponent3.Part arg) {
      return arg.flag ? 11.0F : 9.200001F;
   }

   public float computeFloat(MathApi2 arg, FormatComponent3.Part2[] args) {
      if (args.length == 0) {
         return 0.0F;
      }

      float fVal = 22.0F;

      for (int num = 0; num < args.length; num++) {
         FormatComponent3.Part2 part2 = args[num];
         float fVal2 = 0.0F;

         for (FormatComponent3.Part part : part2.refArray) {
            fVal2 += arg.computeFloat(compute(part), part.text, computeFloat(part));
         }

         part2.amount = (part2.ref == null ? 0.0F : 17.0F) + fVal2;
         fVal += part2.amount + (num > 0 ? 19.0F : 0.0F);
      }

      return fVal;
   }

   @Override
   public void apply(MathApi2 arg, MathApi arg2, float f, float g) {
      this.apply(arg, this.refArray, f, g, this.amount);
      this.apply(arg, this.refArrayAlt, f, g + 28.0F + 5.0F, this.amountAlt);
   }

   public float computeFloat(int i) {
      return i == 0 ? this.amount : this.amountAlt;
   }

   public void apply(MathApi2 arg, int i, float f, float g) {
      this.apply(arg, i == 0 ? this.refArray : this.refArrayAlt, f, g, i == 0 ? this.amount : this.amountAlt);
   }

   public void apply(MathApi2 arg, FormatComponent3.Part2[] args, float f, float g, float h) {
      if (args.length != 0) {
         MathComponent6.apply(arg, f, g, h, 28.0F);
         float fVal = g + 14.0F;
         float fVal2 = f + 11.0F;

         for (int num = 0; num < args.length; num++) {
            FormatComponent3.Part2 part2 = args[num];
            if (num > 0) {
               MathComponent6.apply(arg, fVal2 + 9.0F, fVal);
               fVal2 += 19.0F;
            }

            float fVal3 = fVal2;
            if (part2.ref != null) {
               arg.apply(part2.ref, fVal2 + 5.5F, fVal, 11.0F, -7502088);
               fVal3 += 17.0F;
            }

            for (FormatComponent3.Part part : part2.refArray) {
               arg.apply(compute(part), part.text, fVal3, fVal, computeFloat(part), part.count);
               fVal3 += arg.computeFloat(compute(part), part.text, computeFloat(part));
            }

            fVal2 += part2.amount;
         }
      }
   }

   public static final class Part {
      public final String text;
      public final boolean flag;
      public final int count;

      public Part(String string, boolean bl, int i) {
         this.text = string;
         this.flag = bl;
         this.count = i;
      }
   }

   public static final class Part2 {
      public final MathMode2 ref;
      public final FormatComponent3.Part[] refArray;
      public float amount;

      public Part2(MathMode2 arg, FormatComponent3.Part... args) {
         this.ref = arg;
         this.refArray = args;
      }
   }
}
