package kuro.ui.screen;

import java.util.Map;
import java.util.WeakHashMap;
import kuro.core.world.WorldComponent6;

public final class ScreenComponent14 {
   public static final Map<WorldComponent6, float[]> adk = new WeakHashMap<>();

   public static float[] compute(WorldComponent6 arg) {
      int num = arg.getInteger();
      float[] fValArr = adk.get(arg);
      if (fValArr == null || Float.floatToRawIntBits(fValArr[4]) != num) {
         fValArr = compute(num, fValArr);
         adk.put(arg, fValArr);
      }

      return fValArr;
   }

   public static void apply(WorldComponent6 arg, int i, float f) {
      float[] fValArr = compute(arg);
      fValArr[i] = Math.max(0.0F, Math.min(1.0F, f));
      int num = computeInt(fValArr[0], fValArr[1], fValArr[2], fValArr[3]);
      fValArr[4] = Float.intBitsToFloat(num);
      arg.apply(num);
   }

   public static int computeInt(float f, float g, float h, float i) {
      float fVal = h;
      float fVal2 = h;
      float fVal3 = h;
      if (g > 0.0F) {
         float fVal4 = (f - (float)Math.floor(f)) * 6.0F;
         int num = (int)fVal4;
         float fVal5 = fVal4 - num;
         float fVal6 = h * (1.0F - g);
         float fVal7 = h * (1.0F - g * fVal5);
         float fVal8 = h * (1.0F - g * (1.0F - fVal5));
         switch (num) {
            case 0:
               fVal = h;
               fVal2 = fVal8;
               fVal3 = fVal6;
               break;
            case 1:
               fVal = fVal7;
               fVal2 = h;
               fVal3 = fVal6;
               break;
            case 2:
               fVal = fVal6;
               fVal2 = h;
               fVal3 = fVal8;
               break;
            case 3:
               fVal = fVal6;
               fVal2 = fVal7;
               fVal3 = h;
               break;
            case 4:
               fVal = fVal8;
               fVal2 = fVal6;
               fVal3 = h;
               break;
            default:
               fVal = h;
               fVal2 = fVal6;
               fVal3 = fVal7;
         }
      }

      return Math.round(i * 255.0F) << 24 | Math.round(fVal * 255.0F) << 16 | Math.round(fVal2 * 255.0F) << 8 | Math.round(fVal3 * 255.0F);
   }

   public static float[] compute(int i, float[] fs) {
      float fVal = (i >> 16 & 0xFF) / 255.0F;
      float fVal2 = (i >> 8 & 0xFF) / 255.0F;
      float fVal3 = (i & 0xFF) / 255.0F;
      float fVal4 = (i >>> 24) / 255.0F;
      float fVal5 = Math.max(fVal, Math.max(fVal2, fVal3));
      float fVal6 = Math.min(fVal, Math.min(fVal2, fVal3));
      float fVal7 = fVal5 - fVal6;
      float fVal8;
      if (fVal7 == 0.0F) {
         fVal8 = fs != null ? fs[0] : 0.0F;
      } else if (fVal5 == fVal) {
         fVal8 = (fVal2 - fVal3) / fVal7 / 6.0F;
      } else if (fVal5 == fVal2) {
         fVal8 = ((fVal3 - fVal) / fVal7 + 2.0F) / 6.0F;
      } else {
         fVal8 = ((fVal - fVal2) / fVal7 + 4.0F) / 6.0F;
      }

      if (fVal8 < 0.0F) {
         fVal8++;
      }

      float fVal9 = fVal5 == 0.0F ? (fs != null ? fs[1] : 0.0F) : fVal7 / fVal5;
      return new float[]{fVal8, fVal9, fVal5, fVal4, Float.intBitsToFloat(i)};
   }
}
