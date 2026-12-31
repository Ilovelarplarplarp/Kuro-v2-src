package kuro.ui.screen;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kuro.core.world.WorldComponent;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent11;
import kuro.core.world.WorldComponent12;
import kuro.core.world.WorldComponent3;
import kuro.core.world.WorldComponent5;
import kuro.core.world.WorldComponent6;
import kuro.core.world.WorldComponent7;
import kuro.core.world.WorldComponent8;
import kuro.core.world.WorldComponent9;
import kuro.module.registry.RegistryApi;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.Util;

public final class ScreenComponent11 extends ScreenComponent21 {
   public static final int afm = 17;
   public static final int afn = 12;
   public static final int afo = 12;
   public static final int afp = 4;
   public static final int afq = 9;
   public static final String[] afr = new String[]{"Hue", "Saturation", "Brightness", "Alpha"};
   public final RegistryMode afs;
   public final List<ScreenComponent11.Part> aft = new ArrayList<>();
   public int afu;
   public int afv;

   public ScreenComponent11(RegistryMode arg) {
      super(arg == RegistryMode.REFCore ? "HUD" : arg.getText());
      this.afs = arg;

      for (RegistryComponent4 registryComponent4 : RegistryComponent.REF.computeListAlt(arg)) {
         this.aft.add(new ScreenComponent11.Part(registryComponent4));
      }

      this.aft.sort((argVal, arg2) -> argVal.afF.getTextNext().compareToIgnoreCase(arg2.afF.getTextNext()));
   }

   public void update() {
      for (ScreenComponent11.Part part : this.aft) {
         part.flag = false;
         part.afG.apply(0.0F);
         part.afJ.clear();
         part.afK.clear();
      }
   }

   public static boolean matches(ScreenComponent11.Part arg, String string) {
      return string.isEmpty() || arg.afF.getTextNext().toLowerCase(Locale.ROOT).contains(string);
   }

   public int computeInt(String string) {
      int num = 0;

      for (ScreenComponent11.Part part : this.aft) {
         if (!string.isEmpty() && matches(part, string)) {
            num++;
         }
      }

      return num;
   }

   public RegistryComponent4 compute(String string) {
      for (ScreenComponent11.Part part : this.aft) {
         if (matches(part, string)) {
            return part.afF;
         }
      }

      return null;
   }

   public static List<ScreenComponent11.Entry> computeList(ScreenComponent11.Part arg) {
      ArrayList list = new ArrayList();

      for (WorldComponent9 worldComponent9 : arg.afF.getListNext()) {
         if (worldComponent9.checkNext()) {
            list.add(new ScreenComponent11.Entry(worldComponent9, -1, 17));
            if (worldComponent9 instanceof WorldComponent6 worldComponent6 && arg.afJ.contains(worldComponent6)) {
               for (int num = 0; num < afr.length; num++) {
                  list.add(new ScreenComponent11.Entry(worldComponent9, num, 12));
               }
            }

            if (worldComponent9 instanceof WorldComponent11 && arg.afK.contains(worldComponent9)) {
               for (int num2 = 0; num2 < 4; num2++) {
                  list.add(new ScreenComponent11.Entry(worldComponent9, num2, 17));
               }
            }

            if ((worldComponent9 instanceof WorldComponent12 || worldComponent9 instanceof WorldComponent3) && arg.afK.contains(worldComponent9)) {
               List list2 = computeList(worldComponent9);

               for (int num3 = 0; num3 < list2.size(); num3++) {
                  list.add(new ScreenComponent11.Entry(worldComponent9, -5, 12, num3));
               }
            }
         }
      }

      if (arg.afF instanceof RegistryApi registryApi) {
         for (int num4 = 0; num4 < registryApi.getIntAlt(); num4++) {
            list.add(new ScreenComponent11.Entry(null, -3, 17, num4));
         }

         String str = registryApi.getTextAlt();
         if (str != null && !str.isEmpty()) {
            list.add(new ScreenComponent11.Entry(null, -4, 12));
         }
      }

      list.add(new ScreenComponent11.Entry(null, -2, 17));
      return list;
   }

   @Override
   public int computeInt(ScreenScreen3 arg) {
      float fVal = arg.getFloat();
      float fVal2 = 0.0F;

      for (ScreenComponent11.Part part : this.aft) {
         part.afH.apply(matches(part, arg.getText()) ? 1.0F : 0.0F);
         float fVal3 = part.afH.getFloat();
         part.afG.apply(part.flag);
         float fVal4 = part.afG.computeFloat(fVal, 90.0F);
         part.afL = fVal4 > 0.0F ? computeList(part) : List.of();
         int num = 4;

         for (ScreenComponent11.Entry mapEntry : part.afL) {
            num += mapEntry.afy;
         }

         part.aaL = fVal2;
         part.afN = 28.0F * fVal3;
         part.afO = num * fVal4 * fVal3;
         fVal2 += part.afN + part.afO;
      }

      return Math.round(fVal2);
   }

   @Override
   public void apply(DrawContext drawContext, TextRenderer textRenderer, ScreenScreen3 arg, int i, int j, int k) {
      this.afu = j;
      this.afv = k;

      for (ScreenComponent11.Part part : this.aft) {
         part.count = i + Math.round(part.aaL);
         part.Wp = Math.round(part.afN);
         part.afP = part.count + part.Wp;
         part.afQ = Math.round(part.aaL + part.afN + part.afO) - Math.round(part.aaL + part.afN);
         if (part.Wp > 0) {
            RegistryComponent4 registryComponent4 = part.afF;
            boolean flag2 = part.Wp < 28;
            if (flag2) {
               ScreenComponent.apply(drawContext, this.count, part.count, this.count + 150, part.count + part.Wp);
            }

            boolean flag3 = !flag2 && j >= this.count && j < this.count + 150 && k >= part.count && k < part.count + part.Wp;
            if (flag3) {
               arg.apply(registryComponent4.getText());
            }

            ScreenComponent.apply(
               drawContext,
               this.count + 4,
               part.count + 2,
               this.count + 150 - 4,
               part.count + part.Wp - 2,
               5.0F,
               registryComponent4.check_36() ? ScreenComponent20.computeInt(-15000539, ScreenComponent20.count, 0.14F) : -1071965147
            );
            if (flag3) {
               ScreenComponent.apply(drawContext, this.count + 4, part.count + 2, this.count + 150 - 4, part.count + part.Wp - 2, 5.0F, ScreenComponent20.abq);
            }

            ScreenComponent.apply(drawContext, this.count + 10, part.count + 14.0F, 1.6F, registryComponent4.check_36() ? ScreenComponent20.count : -9671560);
            int num = registryComponent4.check_36() ? -1184270 : -3881778;
            float fVal = part.count + 14.0F;
            float fVal2 = this.count + 150 - 6;
            if (matches(registryComponent4)) {
               ScreenComponent20.applyAlt(drawContext, fVal2 - 1.5F, fVal, part.afG.getFloat(), registryComponent4.check_36() ? -1184270 : -9671560);
               fVal2 -= 9.0F;
            }

            if (arg.getObject() == registryComponent4) {
               fVal2 = ScreenComponent20.computeFloat(drawContext, textRenderer, "...", fVal2, fVal) - 3.0F;
            } else if (registryComponent4.getInt() != -1) {
               fVal2 = ScreenComponent20.computeFloat(drawContext, textRenderer, ScreenComponent22.formatText(registryComponent4.getInt()), fVal2, fVal) - 3.0F;
            }

            ScreenComponent20.apply(
               drawContext,
               textRenderer,
               ScreenComponent20.formatText(textRenderer, registryComponent4.getTextNext(), (int)(fVal2 - this.count - 18.0F)),
               this.count + 16,
               part.count + 8 + 0.5F,
               9.5F,
               num,
               false,
               false
            );
            if (flag2) {
               ScreenComponent.apply(drawContext);
            }

            part.afM.clear();
            if (part.afQ > 0) {
               ScreenComponent.apply(drawContext, this.count, part.afP, this.count + 150, part.afP + part.afQ);
               ScreenComponent.apply(drawContext, this.count + 3, part.afP, this.count + 150 - 3, part.afP + part.afQ - 1, 5.0F, -14606548);
               int num2 = part.afP + 1;

               for (ScreenComponent11.Entry mapEntry : part.afL) {
                  part.afM.add(num2);
                  if (k >= num2 && k < num2 + mapEntry.afy && j >= this.count && j < this.count + 150 && mapEntry.afw != null) {
                     arg.apply(mapEntry.afw.getTextNext());
                  }

                  this.apply(drawContext, textRenderer, arg, part, mapEntry, num2);
                  num2 += mapEntry.afy;
               }

               ScreenComponent.apply(drawContext);
            }
         }
      }
   }

   public static boolean matches(RegistryComponent4 arg) {
      if (arg instanceof RegistryApi) {
         return true;
      }

      for (WorldComponent9 worldComponent9 : arg.getListNext()) {
         if (worldComponent9.checkNext()) {
            return true;
         }
      }

      return false;
   }

   public void apply(DrawContext drawContext, TextRenderer textRenderer, ScreenScreen3 arg, ScreenComponent11.Part arg2, ScreenComponent11.Entry arg3, int i) {
      int num = this.count + 9;
      int num2 = this.count + 150 - 9;
      int num3 = num2 - num;
      float fVal = i + arg3.afy / 2.0F;
      if (arg3.afx == -2) {
         RegistryComponent4 registryComponent4 = arg2.afF;
         String str = arg.getObject() == registryComponent4 ? "..." : ScreenComponent22.formatText(registryComponent4.getInt());
         if (registryComponent4.checkCore()) {
            str = str + " HOLD";
         }

         ScreenComponent20.applyAlt(drawContext, textRenderer, "Bind", num, i + 5, -7434596);
         ScreenComponent20.computeFloat(drawContext, textRenderer, str, num2 - 14, fVal);
         ScreenComponent20.applyAlt(drawContext, textRenderer, "×", num2 - 8, i + 5, -7434596);
      } else if (arg3.afx == -5) {
         List list = computeList(arg3.afw);
         if (arg3.afz < list.size()) {
            boolean flag2 = arg3.afz == computeInt(arg3.afw);
            boolean flag3 = this.matches(num, i, num2, i + arg3.afy);
            if (flag3) {
               ScreenComponent.apply(drawContext, num + 2, i, num2, i + arg3.afy, 2.0F, ScreenComponent20.abq);
            }

            ScreenComponent20.apply(
               drawContext,
               textRenderer,
               ScreenComponent20.formatText(textRenderer, (String)list.get(arg3.afz), 8.5F, false, num3 - 6),
               num + 5,
               i + 2.5F,
               8.5F,
               flag2 ? ScreenComponent20.count : (flag3 ? -1184270 : -7434596),
               false,
               false
            );
         }
      } else if (arg3.afx == -3) {
         this.apply(drawContext, textRenderer, (RegistryApi)arg2.afF, arg3.afz, i, num);
      } else if (arg3.afx == -4) {
         String str2 = ((RegistryApi)arg2.afF).getTextAlt();
         ScreenComponent20.apply(
            drawContext,
            textRenderer,
            ScreenComponent20.formatText(textRenderer, str2, 8.0F, false, num3),
            num,
            i + 1.5F,
            8.0F,
            ScreenComponent20.computeInt(-7434596, 0.75F),
            false,
            false
         );
      } else {
         WorldComponent9 worldComponent9 = arg3.afw;
         if (arg3.afx >= 0) {
            if (worldComponent9 instanceof WorldComponent11 worldComponent11) {
               this.apply(drawContext, worldComponent11, arg3.afx, i);
            } else {
               this.apply(drawContext, arg, arg2, (WorldComponent6)worldComponent9, arg3.afx, i);
            }
         } else {
            String str3 = worldComponent9.getTextAlt();
            if (worldComponent9 instanceof WorldComponent8 worldComponent8) {
               ScreenComponent20.applyAlt(drawContext, textRenderer, ScreenComponent20.formatText(textRenderer, str3, num3 - 18), num, i + 5, -2565920);
               ScreenComponent20.apply(drawContext, num2, fVal, worldComponent8.getBoolean() ? 1.0F : 0.0F);
            } else if (worldComponent9 instanceof WorldComponent10 worldComponent10) {
               String str4 = formatText(worldComponent10.getDoubleMain(), worldComponent10.getDouble()) + formatText(worldComponent10);
               int num4 = ScreenComponent20.computeInt(textRenderer, str4);
               ScreenComponent20.applyAlt(drawContext, textRenderer, ScreenComponent20.formatText(textRenderer, str3, num3 - num4 - 4), num, i + 2, -2302748);
               ScreenComponent20.apply(drawContext, textRenderer, str4, num2, i + 2, -1184270);
               float fVal2 = computeFloat(arg, arg2, worldComponent10, 0, computeDouble(worldComponent10.getDoubleMain(), worldComponent10.getDoubleNext(), worldComponent10.getDoubleAlt()));
               float fVal3 = num + (num2 - num) * fVal2;
               float fVal4 = i + 13.5F;
               ScreenComponent.apply(drawContext, num, fVal4 - 1.0F, num2, fVal4 + 1.0F, 1.0F, 587202559);
               if (fVal3 > num) {
                  ScreenComponent.apply(drawContext, num, fVal4 - 1.0F, fVal3, fVal4 + 1.0F, 1.0F, ScreenComponent20.count);
               }

               ScreenComponent.apply(drawContext, fVal3, fVal4, 2.6F, ScreenComponent20.count);
               ScreenComponent.apply(drawContext, fVal3, fVal4, 1.1F, -723720);
            } else if (worldComponent9 instanceof WorldComponent7 worldComponent7) {
               String str5 = formatText(worldComponent7.getDouble(), worldComponent7.getDoubleExtra()) + "-" + formatText(worldComponent7.getDoubleMain(), worldComponent7.getDoubleExtra());
               int num5 = ScreenComponent20.computeInt(textRenderer, str5);
               ScreenComponent20.applyAlt(drawContext, textRenderer, ScreenComponent20.formatText(textRenderer, str3, num3 - num5 - 4), num, i + 2, -2302748);
               ScreenComponent20.apply(drawContext, textRenderer, str5, num2, i + 2, -1184270);
               float fVal5 = computeFloat(arg, arg2, worldComponent7, 0, computeDouble(worldComponent7.getDouble(), worldComponent7.getDoubleNext(), worldComponent7.getDoubleAlt()));
               float fVal6 = computeFloat(arg, arg2, worldComponent7, 1, computeDouble(worldComponent7.getDoubleMain(), worldComponent7.getDoubleNext(), worldComponent7.getDoubleAlt()));
               float fVal7 = num + (num2 - num) * fVal5;
               float fVal8 = num + (num2 - num) * fVal6;
               float fVal9 = i + 13.5F;
               ScreenComponent.apply(drawContext, num, fVal9 - 1.0F, num2, fVal9 + 1.0F, 1.0F, 587202559);
               ScreenComponent.apply(drawContext, fVal7, fVal9 - 1.0F, Math.max(fVal7 + 0.5F, fVal8), fVal9 + 1.0F, 1.0F, ScreenComponent20.count);
               ScreenComponent.apply(drawContext, fVal7, fVal9, 2.6F, ScreenComponent20.count);
               ScreenComponent.apply(drawContext, fVal8, fVal9, 2.6F, ScreenComponent20.count);
            } else if (!(worldComponent9 instanceof WorldComponent12) && !(worldComponent9 instanceof WorldComponent3)) {
               if (worldComponent9 instanceof WorldComponent6 worldComponent6) {
                  ScreenComponent20.applyAlt(drawContext, textRenderer, ScreenComponent20.formatText(textRenderer, str3, num3 - 18), num, i + 5, -7434596);
                  float fVal10 = num2 - 14;
                  float fVal11 = i + 4;
                  ScreenComponent.apply(drawContext, fVal10, fVal11, num2, fVal11 + 9.0F, 2.0F, worldComponent6.getInteger() | 0xFF000000);
                  ScreenComponent.applyAlt(drawContext, fVal10, fVal11, num2, fVal11 + 9.0F, 2.0F, 0.5F, ScreenComponent20.computeInt(-1184270, 0.4F));
               } else if (worldComponent9 instanceof WorldComponent5 worldComponent5) {
                  boolean flag4 = arg.get() == worldComponent5;
                  String str6 = flag4 ? arg.getTextAlt() : worldComponent5.getText();
                  int num6 = ScreenComponent20.computeInt(textRenderer, str3) + 6;
                  ScreenComponent20.applyAlt(drawContext, textRenderer, str3, num, i + 5, -7434596);
                  String str7 = ScreenComponent20.formatText(textRenderer, str6.isEmpty() && !flag4 ? "-" : str6, num3 - num6 - 6);
                  float fVal12 = num2 - ScreenComponent20.computeInt(textRenderer, str7) - 6;
                  ScreenComponent.apply(
                     drawContext,
                     fVal12,
                     fVal - 5.0F,
                     num2,
                     fVal + 5.0F,
                     2.5F,
                     flag4 ? ScreenComponent20.computeInt(ScreenComponent20.count, 0.25F) : -1071634893
                  );
                  ScreenComponent20.apply(drawContext, textRenderer, str7, num2 - 3, i + 5, flag4 ? ScreenComponent20.count : -1184270);
                  if (flag4 && Util.getMeasuringTimeMs() / 530L % 2L == 0L) {
                     ScreenComponent.apply(drawContext, 0.5F, ScreenComponent20.count, num2 - 1.5F, i + 4.5F, num2 - 1.5F, i + 13);
                  }
               } else if (worldComponent9 instanceof WorldComponent worldComponent) {
                  String str8 = arg.getObject() == worldComponent ? "..." : ScreenComponent22.formatText(worldComponent.getInteger());
                  ScreenComponent20.applyAlt(
                     drawContext,
                     textRenderer,
                     ScreenComponent20.formatText(textRenderer, str3, num3 - ScreenComponent20.computeInt(textRenderer, str8) - 24),
                     num,
                     i + 5,
                     -7434596
                  );
                  ScreenComponent20.computeFloat(drawContext, textRenderer, str8, num2 - 14, fVal);
                  ScreenComponent20.applyAlt(drawContext, textRenderer, "×", num2 - 8, i + 5, -7434596);
               } else if (worldComponent9 instanceof WorldComponent11 worldComponent112) {
                  ScreenComponent20.applyAlt(drawContext, textRenderer, ScreenComponent20.formatText(textRenderer, str3, num3 - 36), num, i + 5, -7434596);
                  float fVal13 = num2 - 30;
                  float fVal14 = i + 3;
                  float fVal15 = 30.0F;
                  float fVal16 = 11.0F;
                  ScreenComponent.applyAlt(drawContext, fVal13, fVal14, fVal13 + fVal15, fVal14 + fVal16, 2.0F, 0.5F, ScreenComponent20.computeInt(-7434596, 0.6F));
                  float[] fValArr = new float[24];

                  for (int num7 = 0; num7 < 12; num7++) {
                     double dVal = num7 / 11.0;
                     double dVal2 = WorldComponent11.computeDouble(worldComponent112.get(), dVal);
                     fValArr[num7 * 2] = fVal13 + 1.5F + (float)dVal * (fVal15 - 3.0F);
                     fValArr[num7 * 2 + 1] = fVal14 + fVal16 - 1.5F - (float)Math.max(0.0, Math.min(1.0, dVal2)) * (fVal16 - 3.0F);
                  }

                  ScreenComponent.apply(drawContext, 1.0F, ScreenComponent20.count, fValArr);
               } else {
                  ScreenComponent20.applyAlt(drawContext, textRenderer, ScreenComponent20.formatText(textRenderer, str3, num3), num, i + 5, -7434596);
               }
            } else {
               String str9 = worldComponent9 instanceof WorldComponent12 worldComponent12 ? worldComponent12.getTextMain() : formatText(((WorldComponent3)worldComponent9).getEnum());
               boolean flag5 = arg2.afK.contains(worldComponent9);
               str9 = ScreenComponent20.formatText(textRenderer, str9, 8.5F, false, num3 * 0.5F);
               float fVal17 = ScreenComponent20.computeInt(textRenderer, str9, 8.5F, false) + 15;
               float fVal18 = num2 - fVal17;
               ScreenComponent20.applyAlt(
                  drawContext, textRenderer, ScreenComponent20.formatText(textRenderer, str3, (int)(fVal18 - num - 4.0F)), num, i + 5, -7434596
               );
               ScreenComponent.apply(drawContext, fVal18, fVal - 5.0F, num2, fVal + 5.0F, 2.5F, -1071634893);
               ScreenComponent20.apply(drawContext, textRenderer, str9, fVal18 + 4.0F, fVal - 4.0F, 8.5F, -1184270, false, false);
               ScreenComponent20.apply(drawContext, num2 - 5, fVal, flag5 ? -1.0F : 1.0F, -7434596);
            }
         }
      }
   }

   public float[] compute(TextRenderer textRenderer, int i) {
      float fVal = this.count + 150 - 5;
      float fVal2 = ScreenComponent20.computeInt(textRenderer, "Clear") + 8;
      float fVal3 = ScreenComponent20.computeInt(textRenderer, "Import") + 8;
      float fVal4 = fVal - fVal2;
      float fVal5 = fVal4 - 3.0F;
      float fVal6 = fVal5 - fVal3;
      return new float[]{fVal6, fVal5, fVal4, fVal, i + 3, i + 14};
   }

   public void apply(DrawContext drawContext, TextRenderer textRenderer, RegistryApi arg, int i, int j, int k) {
      float[] fValArr = this.compute(textRenderer, j);
      String str = arg.formatText(i);
      if (str == null || str.isEmpty()) {
         str = "File";
      }

      ScreenComponent20.applyAlt(drawContext, textRenderer, str, k, j + 5, -7434596);
      String str2 = arg.formatTextAlt(i);
      if (str2 != null && !str2.isEmpty()) {
         int num = k + ScreenComponent20.computeInt(textRenderer, str) + 4;
         String str3 = ScreenComponent20.formatText(textRenderer, str2, 8.0F, false, fValArr[0] - 4.0F - num);
         ScreenComponent20.apply(drawContext, textRenderer, str3, num, j + 5.5F, 8.0F, ScreenComponent20.computeInt(-7434596, 0.7F), false, false);
      }

      boolean flag2 = this.matches(fValArr[0], fValArr[4], fValArr[1], fValArr[5]);
      boolean flag3 = this.matches(fValArr[2], fValArr[4], fValArr[3], fValArr[5]);
      ScreenComponent.apply(
         drawContext,
         fValArr[0],
         fValArr[4],
         fValArr[1],
         fValArr[5],
         2.0F,
         flag2 ? ScreenComponent20.computeInt(ScreenComponent20.count, -1, 0.18F) : ScreenComponent20.count
      );
      ScreenComponent20.applyNext(drawContext, textRenderer, "Import", Math.round((fValArr[0] + fValArr[1]) / 2.0F), j + 5, ScreenComponent20.abn);
      if (flag3) {
         ScreenComponent.apply(drawContext, fValArr[2], fValArr[4], fValArr[3], fValArr[5], 2.0F, ScreenComponent20.computeInt(-1184270, 0.12F));
      }

      ScreenComponent.applyAlt(drawContext, fValArr[2], fValArr[4], fValArr[3], fValArr[5], 2.0F, 0.75F, ScreenComponent20.computeInt(-7434596, flag3 ? 0.9F : 0.5F));
      ScreenComponent20.applyNext(drawContext, textRenderer, "Clear", Math.round((fValArr[2] + fValArr[3]) / 2.0F), j + 5, flag3 ? -1184270 : -7434596);
   }

   public boolean matches(float f, float g, float h, float i) {
      return this.afu >= f && this.afu < h && this.afv >= g && this.afv < i;
   }

   public static void apply(WorldComponent11 arg, int i, double d) {
      double[] dValArr = (double[])arg.get().clone();
      dValArr[i] = i % 2 == 0 ? d : -0.25 + d * 1.75;
      arg.apply(dValArr);
   }

   public void apply(DrawContext drawContext, WorldComponent11 arg, int i, int j) {
      float fVal = this.count + 9;
      float fVal2 = this.count + 150 - 9;
      double dVal = arg.get()[i];
      String str = "P" + (i / 2 + 1) + (i % 2 == 0 ? " X" : " Y");
      ScreenComponent20.applyAlt(drawContext, MinecraftClient.getInstance().textRenderer, str, (int)fVal, j + 2, -7434596);
      ScreenComponent20.apply(drawContext, MinecraftClient.getInstance().textRenderer, formatText(dVal, 0.01), (int)fVal2, j + 2, -1184270);
      float fVal3 = (float)(i % 2 == 0 ? dVal : (dVal + 0.25) / 1.75);
      float fVal4 = j + 14;
      ScreenComponent.apply(drawContext, fVal, fVal4 - 1.0F, fVal2, fVal4 + 1.0F, 1.0F, 587202559);
      ScreenComponent.apply(drawContext, fVal, fVal4 - 1.0F, fVal + (fVal2 - fVal) * fVal3, fVal4 + 1.0F, 1.0F, ScreenComponent20.count);
      ScreenComponent.apply(drawContext, fVal + (fVal2 - fVal) * fVal3, fVal4, 2.6F, ScreenComponent20.count);
   }

   public void apply(DrawContext drawContext, ScreenScreen3 arg, ScreenComponent11.Part arg2, WorldComponent6 arg3, int i, int j) {
      float[] fValArr = ScreenComponent14.compute(arg3);
      float fVal = this.count + 9;
      float fVal2 = this.count + 150 - 9;
      float fVal3 = j + 6.0F;
      float fVal4 = 2.5F;
      if (i == 0) {
         float fVal5 = (fVal2 - fVal) / 6.0F;

         for (int num = 0; num < 6; num++) {
            ScreenComponent.apply(
               drawContext,
               fVal + fVal5 * num,
               fVal3 - fVal4,
               fVal + fVal5 * (num + 1) + (num < 5 ? 0.5F : 0.0F),
               fVal3 + fVal4,
               0.0F,
               ScreenComponent14.computeInt(num / 6.0F, 1.0F, 1.0F, 1.0F),
               ScreenComponent14.computeInt((num + 1) / 6.0F, 1.0F, 1.0F, 1.0F)
            );
         }
      } else if (i == 1) {
         ScreenComponent.apply(
            drawContext,
            fVal,
            fVal3 - fVal4,
            fVal2,
            fVal3 + fVal4,
            fVal4,
            ScreenComponent14.computeInt(fValArr[0], 0.0F, fValArr[2], 1.0F),
            ScreenComponent14.computeInt(fValArr[0], 1.0F, fValArr[2], 1.0F)
         );
      } else if (i == 2) {
         ScreenComponent.apply(
            drawContext, fVal, fVal3 - fVal4, fVal2, fVal3 + fVal4, fVal4, -16777216, ScreenComponent14.computeInt(fValArr[0], fValArr[1], 1.0F, 1.0F)
         );
      } else {
         int num2 = ScreenComponent14.computeInt(fValArr[0], fValArr[1], fValArr[2], 1.0F);
         ScreenComponent.apply(drawContext, fVal, fVal3 - fVal4, fVal2, fVal3 + fVal4, fVal4, -12961222);
         ScreenComponent.apply(drawContext, fVal, fVal3 - fVal4, fVal2, fVal3 + fVal4, fVal4, num2 & 16777215, num2);
      }

      float fVal6 = computeFloat(arg, arg2, arg3, i, fValArr[i]);
      float fVal7 = fVal + (fVal2 - fVal) * fVal6;
      ScreenComponent.apply(drawContext, fVal7, fVal3, 3.0F, -1);
      ScreenComponent.apply(drawContext, fVal7, fVal3, 3.0F, 0.75F, -14671840);
   }

   public static float computeFloat(ScreenScreen3 arg, ScreenComponent11.Part arg2, WorldComponent9<?> arg3, int i, double d) {
      float[] fValArr = arg2.afI.computeIfAbsent(arg3, argVal -> new float[]{Float.NaN, Float.NaN, Float.NaN, Float.NaN});
      float fVal = (float)d;
      fValArr[i] = fVal;
      return fValArr[i];
   }

   @Override
   public void apply(ScreenScreen3 arg, double d, double e, int i, int j) {
      for (ScreenComponent11.Part part : this.aft) {
         if (part.Wp >= 28) {
            RegistryComponent4 registryComponent4 = part.afF;
            if (e >= part.count && e < part.count + part.Wp) {
               switch (i) {
                  case 0:
                     if (d >= this.count + 150 - 15 && matches(registryComponent4)) {
                        part.flag = !part.flag;
                     } else {
                        registryComponent4.updateAux();
                     }
                     break;
                  case 1:
                     part.flag = !part.flag;
                     break;
                  case 2:
                     arg.apply(registryComponent4);
               }

               return;
            }

            if (part.flag && part.afG.check() && !(e < part.afP) && !(e >= part.afP + part.afQ)) {
               for (int num = 0; num < part.afL.size() && num < part.afM.size(); num++) {
                  ScreenComponent11.Entry mapEntry = part.afL.get(num);
                  int num2 = part.afM.get(num);
                  if (e >= num2 && e < num2 + mapEntry.afy) {
                     this.apply(arg, part, mapEntry, d, e, num2, i);
                     return;
                  }
               }

               return;
            }
         }
      }
   }

   public void apply(ScreenScreen3 arg, ScreenComponent11.Part arg2, ScreenComponent11.Entry arg3, double d, double e, int i, int j) {
      if (arg3.afx == -2) {
         RegistryComponent4 registryComponent4 = arg2.afF;
         switch (j) {
            case 0:
               if (d >= this.count + 150 - 9 - 14) {
                  registryComponent4.applyMain(-1);
               } else {
                  arg.apply(registryComponent4);
               }
               break;
            case 1:
               registryComponent4.applyMain(-1);
               break;
            case 2:
               registryComponent4.applyMain(!registryComponent4.checkCore());
         }
      } else if (arg3.afx == -3) {
         if (j == 0) {
            RegistryApi registryApi = (RegistryApi)arg2.afF;
            float[] fValArr = this.compute(MinecraftClient.getInstance().textRenderer, i);
            if (!(e < fValArr[4]) && !(e >= fValArr[5])) {
               if (d >= fValArr[2] && d < fValArr[3]) {
                  registryApi.applyNext(arg3.afz);
               } else if (d >= fValArr[0] && d < fValArr[1]) {
                  registryApi.apply(arg3.afz);
               }
            }
         }
      } else if (arg3.afx != -4) {
         if (arg3.afx == -5) {
            if (j == 0) {
               apply(arg3.afw, arg3.afz);
               arg2.afK.remove(arg3.afw);
            }
         } else {
            WorldComponent9 worldComponent9 = arg3.afw;
            double dVal = this.count + 9;
            double dVal2 = this.count + 150 - 9;
            if (arg3.afx >= 0) {
               if (j == 0) {
                  int num = arg3.afx;
                  if (worldComponent9 instanceof WorldComponent11 worldComponent11) {
                     arg.apply(f -> apply(worldComponent11, num, computeDouble(f, dVal, dVal2)));
                     apply(worldComponent11, num, computeDouble(d, dVal, dVal2));
                  } else {
                     WorldComponent6 worldComponent6 = (WorldComponent6)worldComponent9;
                     arg.apply(f -> ScreenComponent14.apply(worldComponent6, num, (float)computeDouble(f, dVal, dVal2)));
                     ScreenComponent14.apply(worldComponent6, num, (float)computeDouble(d, dVal, dVal2));
                  }
               }
            } else {
               if (worldComponent9 instanceof WorldComponent8 worldComponent8 && j <= 1) {
                  worldComponent8.update();
               } else if (worldComponent9 instanceof WorldComponent10 worldComponent10 && j == 0) {
                  arg.apply(f -> apply(worldComponent10, computeDouble(f, dVal, dVal2)));
                  apply(worldComponent10, computeDouble(d, dVal, dVal2));
               } else if (worldComponent9 instanceof WorldComponent7 worldComponent7 && j == 0) {
                  double dVal3 = computeDouble(d, dVal, dVal2);
                  boolean flag2 = Math.abs(dVal3 - computeDouble(worldComponent7.getDouble(), worldComponent7.getDoubleNext(), worldComponent7.getDoubleAlt()))
                     <= Math.abs(dVal3 - computeDouble(worldComponent7.getDoubleMain(), worldComponent7.getDoubleNext(), worldComponent7.getDoubleAlt()));
                  arg.apply(f -> apply(worldComponent7, flag2, computeDouble(f, dVal, dVal2)));
                  apply(worldComponent7, flag2, dVal3);
               } else if ((worldComponent9 instanceof WorldComponent12 || worldComponent9 instanceof WorldComponent3) && j == 0) {
                  if (!arg2.afK.remove(worldComponent9)) {
                     arg2.afK.add(worldComponent9);
                  }
               } else if (worldComponent9 instanceof WorldComponent12 worldComponent12 && j == 1) {
                  worldComponent12.updateAlt();
               } else if (worldComponent9 instanceof WorldComponent3 worldComponent3 && j == 1) {
                  worldComponent3.update();
               } else if (worldComponent9 instanceof WorldComponent6 worldComponent62 && j <= 1) {
                  if (!arg2.afJ.remove(worldComponent62)) {
                     arg2.afJ.add(worldComponent62);
                  }
               } else if (worldComponent9 instanceof WorldComponent5 worldComponent5 && j == 0) {
                  arg.apply(worldComponent5);
               } else if (worldComponent9 instanceof WorldComponent worldComponent) {
                  if (j == 0) {
                     if (d >= this.count + 150 - 9 - 14) {
                        worldComponent.apply(-1);
                     } else {
                        arg.apply(worldComponent);
                     }
                  } else if (j == 1) {
                     worldComponent.apply(-1);
                  }
               } else if (worldComponent9 instanceof WorldComponent11 worldComponent112) {
                  if (j == 0) {
                     if (!arg2.afK.remove(worldComponent112)) {
                        arg2.afK.add(worldComponent112);
                     }
                  } else if (j == 1) {
                     worldComponent112.update();
                  }
               }
            }
         }
      }
   }

   public static <E extends Enum<E>> void apply(WorldComponent3<E> arg) {
      List list = arg.getList();
      int num = list.indexOf(arg.getEnum());
      arg.apply((E)list.get(Math.floorMod(num - 1, list.size())));
   }

   public static List<String> computeList(WorldComponent9<?> arg) {
      if (arg instanceof WorldComponent12 worldComponent12) {
         return worldComponent12.getList();
      } else if (!(arg instanceof WorldComponent3 worldComponent3)) {
         return List.of();
      } else {
         ArrayList list = new ArrayList();

         for (Enum localVal : (Iterable<Enum>)worldComponent3.getList()) {
            list.add(formatText(localVal));
         }

         return list;
      }
   }

   public static int computeInt(WorldComponent9<?> arg) {
      if (arg instanceof WorldComponent12 worldComponent12) {
         return worldComponent12.getList().indexOf(worldComponent12.getTextMain());
      } else {
         return arg instanceof WorldComponent3 worldComponent3 ? worldComponent3.getList().indexOf(worldComponent3.getEnum()) : -1;
      }
   }

   public static void apply(WorldComponent9<?> arg, int i) {
      if (arg instanceof WorldComponent12 worldComponent12) {
         if (i >= 0 && i < worldComponent12.getList().size()) {
            worldComponent12.apply(worldComponent12.getList().get(i));
         }
      } else if (arg instanceof WorldComponent3 worldComponent3) {
         List list = worldComponent3.getList();
         if (i >= 0 && i < list.size()) {
            worldComponent3.apply((Enum)list.get(i));
         }
      }
   }

   public static void apply(WorldComponent10 arg, double d) {
      arg.apply(computeDouble(arg.getDoubleNext() + (arg.getDoubleAlt() - arg.getDoubleNext()) * d, arg.getDoubleNext(), arg.getDoubleAlt(), arg.getDouble()));
   }

   public static void apply(WorldComponent7 arg, boolean bl, double d) {
      double dVal = computeDouble(
         arg.getDoubleNext() + (arg.getDoubleAlt() - arg.getDoubleNext()) * d, arg.getDoubleNext(), arg.getDoubleAlt(), arg.getDoubleExtra()
      );
      if (bl) {
         arg.apply(Math.min(dVal, arg.getDoubleMain()));
      } else {
         arg.applyAlt(Math.max(dVal, arg.getDouble()));
      }
   }

   public static double computeDouble(double d, double e, double f, double g) {
      if (g > 0.0) {
         d = e + Math.round((d - e) / g) * g;
      }

      return Math.max(e, Math.min(f, d));
   }

   public static double computeDouble(double d, double e, double f) {
      return f <= e ? 0.0 : Math.max(0.0, Math.min(1.0, (d - e) / (f - e)));
   }

   public static String formatText(double d, double e) {
      if (e >= 1.0) {
         return String.valueOf(Math.round(d));
      }

      int num = (int)Math.max(1.0, Math.min(3.0, Math.ceil(-Math.log10(e) - 1.0E-9)));
      return String.format(Locale.ROOT, "%." + num + "f", d);
   }

   public static String formatText(WorldComponent10 arg) {
      String str = arg.getText();
      return str == null ? "" : str;
   }

   public static String formatText(Enum<?> enum_) {
      String[] strArr = enum_.name().toLowerCase(Locale.ROOT).split("_");
      StringBuilder sb = new StringBuilder();

      for (String str : strArr) {
         if (!str.isEmpty()) {
            if (!sb.isEmpty()) {
               sb.append(' ');
            }

            sb.append(Character.toUpperCase(str.charAt(0))).append(str.substring(1));
         }
      }

      return sb.toString();
   }

   public record Entry(WorldComponent9<?> afw, int afx, int afy, int afz) {
      public static final int afA = -1;
      public static final int afB = -2;
      public static final int afC = -3;
      public static final int afD = -4;
      public static final int afE = -5;

      public Entry(WorldComponent9<?> arg, int i, int j) {
         this(arg, i, j, 0);
      }

      public WorldComponent9<?> afwAlt() {
         return this.afw;
      }

      public int afzAlt() {
         return this.afx;
      }

      public int getInt() {
         return this.afy;
      }

      public int getIntAlt() {
         return this.afz;
      }
   }

   public static final class Part {
      public final RegistryComponent4 afF;
      public boolean flag;
      public final ScreenComponent24 afG = new ScreenComponent24(0.0F);
      public final ScreenComponent24 afH = new ScreenComponent24(1.0F);
      public final Map<WorldComponent9<?>, float[]> afI = new HashMap<>();
      public final Set<WorldComponent6> afJ = new HashSet<>();
      public final Set<WorldComponent9<?>> afK = new HashSet<>();
      public List<ScreenComponent11.Entry> afL = List.of();
      public final List<Integer> afM = new ArrayList<>();
      public float aaL;
      public float afN;
      public float afO;
      public int count = -1;
      public int Wp;
      public int afP;
      public int afQ;

      public Part(RegistryComponent4 arg) {
         this.afF = arg;
      }
   }
}
