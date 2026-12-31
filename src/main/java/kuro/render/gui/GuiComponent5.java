package kuro.render.gui;

public final class GuiComponent5 {
   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static float[] compute(int i, int j, int k, float[] fs) {
      if (fs == null) {
         fs = new float[3];
      }

      float fVal;
      float fVal2;
      float fVal3;
      label73: {
         label72: {
            int num = Math.max(i, Math.max(j, k));
            int num2 = Math.min(i, Math.min(j, k));
            fVal = num / 255.0F;
            int num3;
            if (num != 0) {
               fVal2 = (float)(num - num2) / num;
               num3 = 399314900 ^ -867203298;
            } else {
               fVal2 = 0.0F;
               if (fVal2 == 0.0F) {
                  fVal3 = 0.0F;
                  label64:
                  switch (1499546478 - 1592883777) {
                     case -93337299:
                     default:
                        break label73;
                     case 338939909:
                        break label72;
                  }
               }

               num3 = 2000814592 ^ 1038660298;
            }

            label69:
            while (true) {
               switch (num3) {
                  case -612202294:
                  default:
                     if (fVal2 == 0.0F) {
                        fVal3 = 0.0F;
                        label44:
                        switch (1499546478 - 1592883777) {
                           case -93337299:
                           default:
                              break label73;
                           case 338939909:
                              break label69;
                        }
                     }

                     num3 = 2000814592 ^ 1038660298;
                     break;
                  case 1252700362:
                     float fVal4 = (float)(num - i) / (num - num2);
                     float fVal5 = (float)(num - j) / (num - num2);
                     float fVal6 = (float)(num - k) / (num - num2);
                     if (i == num) {
                        fVal3 = fVal6 - fVal5;
                     } else {
                        if (j != num) {
                           fVal3 = 4.0F + fVal5 - fVal4;
                           break label69;
                        }

                        fVal3 = 2.0F + fVal4 - fVal6;
                     }

                     label31:
                     switch (345845633 + -6905724) {
                        case -93337299:
                        default:
                           break label73;
                        case 338939909:
                           break label69;
                     }
               }
            }
         }

         label49:
         while (true) {
            fVal3 /= 6.0F;
            if (fVal3 < 0.0F) {
               fVal3++;
               break;
            }

            switch (1499546478 - 1592883777) {
               case -93337299:
               default:
                  break label49;
               case 338939909:
            }
         }
      }

      fs[0] = fVal3;
      fs[1] = fVal2;
      fs[2] = fVal;
      return fs;
   }

   public static int computeInt(float f, float g, float h) {
      int num = 0;
      int num2 = 0;
      int num3 = 0;
      if (g == 0.0F) {
         num = num2 = num3 = (int)(h * 255.0F + 0.5F);
      } else {
         float fVal;
         float fVal2;
         int num4;
         label27: {
            float fVal3 = (f - (float)Math.floor(f)) * 6.0F;
            float fVal4 = fVal3 - (float)Math.floor(fVal3);
            fVal = h * (1.0F - g);
            fVal2 = h * (1.0F - g * fVal4);
            float fVal5 = h * (1.0F - g * (1.0F - fVal4));
            switch ((int)fVal3) {
               case 0:
                  num4 = 332113167 + 9787182;
                  break;
               case 1:
                  num4 = 1086384802 + 1571684549;
                  break label27;
               case 2:
                  num4 = 602299654 - 937855771;
                  break;
               case 3:
                  num4 = 1422960758 - 1268744077;
                  break label27;
               case 4:
                  num4 = -1228635919 ^ -228472273;
                  break;
               default:
                  num4 = -322678571 ^ -1184763433;
                  break label27;
            }

            switch (num4) {
               case -335556117:
               default:
                  num = (int)(fVal * 255.0F + 0.5F);
                  num2 = (int)(h * 255.0F + 0.5F);
                  num3 = (int)(fVal5 * 255.0F + 0.5F);
                  return 0xFF000000 | num << 16 | num2 << 8 | num3;
               case 341900349:
                  num = (int)(h * 255.0F + 0.5F);
                  num2 = (int)(fVal5 * 255.0F + 0.5F);
                  num3 = (int)(fVal * 255.0F + 0.5F);
                  return 0xFF000000 | num << 16 | num2 << 8 | num3;
               case 1151683294:
                  num = (int)(fVal5 * 255.0F + 0.5F);
                  num2 = (int)(fVal * 255.0F + 0.5F);
                  num3 = (int)(h * 255.0F + 0.5F);
                  return 0xFF000000 | num << 16 | num2 << 8 | num3;
            }
         }

         switch (num4) {
            case -1636897945:
            default:
               num = (int)(fVal2 * 255.0F + 0.5F);
               num2 = (int)(h * 255.0F + 0.5F);
               num3 = (int)(fVal * 255.0F + 0.5F);
               break;
            case 154216681:
               num = (int)(fVal * 255.0F + 0.5F);
               num2 = (int)(fVal2 * 255.0F + 0.5F);
               num3 = (int)(h * 255.0F + 0.5F);
               break;
            case 1436918018:
               num = (int)(h * 255.0F + 0.5F);
               num2 = (int)(fVal * 255.0F + 0.5F);
               num3 = (int)(fVal2 * 255.0F + 0.5F);
         }
      }

      return 0xFF000000 | num << 16 | num2 << 8 | num3;
   }
}
