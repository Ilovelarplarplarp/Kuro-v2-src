package kuro.ui.screen;

import java.util.Locale;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;
import net.minecraft.client.gui.DrawContext;

public final class ScreenComponent10 {
   public static final float adh = 1.2F;

   public static void apply(DrawContext drawContext, String string, float f, float g, float h, int i) {
      float fVal = h / 2.0F;
      float fVal2 = 1.2F;
      switch (string) {
         case "fps":
            ScreenComponent.applyAlt(drawContext, f - fVal, g - fVal * 0.75F, f + fVal, g + fVal * 0.4F, 1.5F, fVal2, i);
            ScreenComponent.apply(drawContext, fVal2, i, f, g + fVal * 0.4F, f, g + fVal * 0.8F);
            ScreenComponent.apply(drawContext, fVal2, i, f - fVal * 0.5F, g + fVal * 0.85F, f + fVal * 0.5F, g + fVal * 0.85F);
            break;
         case "clock":
            ScreenComponent.apply(drawContext, f, g, fVal * 0.85F, fVal2, i);
            ScreenComponent.apply(drawContext, fVal2, i, f, g - fVal * 0.5F, f, g, f + fVal * 0.4F, g + fVal * 0.25F);
            break;
         case "potion":
            ScreenComponent.apply(
               drawContext,
               fVal2,
               i,
               f - fVal * 0.25F,
               g - fVal * 0.9F,
               f - fVal * 0.25F,
               g - fVal * 0.3F,
               f - fVal * 0.75F,
               g + fVal * 0.6F,
               f - fVal * 0.6F,
               g + fVal * 0.9F,
               f + fVal * 0.6F,
               g + fVal * 0.9F,
               f + fVal * 0.75F,
               g + fVal * 0.6F,
               f + fVal * 0.25F,
               g - fVal * 0.3F,
               f + fVal * 0.25F,
               g - fVal * 0.9F
            );
            ScreenComponent.apply(drawContext, fVal2, i, f - fVal * 0.4F, g - fVal * 0.9F, f + fVal * 0.4F, g - fVal * 0.9F);
            break;
         case "key":
            ScreenComponent.applyAlt(drawContext, f - fVal, g - fVal * 0.55F, f + fVal, g + fVal * 0.6F, fVal * 0.3F, fVal2, i);
            ScreenComponent.apply(drawContext, fVal2, i, f - fVal * 0.45F, g + fVal * 0.1F, f + fVal * 0.45F, g + fVal * 0.1F);
            break;
         case "pin":
            ScreenComponent.apply(drawContext, f, g - fVal * 0.3F, fVal * 0.55F, fVal2, i);
            ScreenComponent.apply(drawContext, fVal2, i, f - fVal * 0.45F, g + fVal * 0.05F, f, g + fVal * 0.9F, f + fVal * 0.45F, g + fVal * 0.05F);
            break;
         case "tag":
            ScreenComponent.applyAlt(drawContext, f - fVal, g - fVal * 0.6F, f + fVal, g + fVal * 0.6F, 1.5F, fVal2, i);
            ScreenComponent.apply(drawContext, fVal2, i, f - fVal * 0.5F, g, f + fVal * 0.5F, g);
            break;
         case "totem":
            ScreenComponent.apply(drawContext, f, g - fVal * 0.5F, fVal * 0.38F, fVal2, i);
            ScreenComponent.applyAlt(drawContext, f - fVal * 0.4F, g - fVal * 0.05F, f + fVal * 0.4F, g + fVal * 0.9F, 1.2F, fVal2, i);
            ScreenComponent.apply(drawContext, fVal2, i, f - fVal * 0.95F, g + fVal * 0.15F, f - fVal * 0.4F, g + fVal * 0.15F);
            ScreenComponent.apply(drawContext, fVal2, i, f + fVal * 0.4F, g + fVal * 0.15F, f + fVal * 0.95F, g + fVal * 0.15F);
            break;
         case "crystal":
            ScreenComponent.apply(drawContext, fVal2, i, f, g - fVal, f + fVal * 0.75F, g, f, g + fVal, f - fVal * 0.75F, g, f, g - fVal);
            ScreenComponent.apply(drawContext, fVal2, i, f - fVal * 0.75F, g, f + fVal * 0.75F, g);
            break;
         case "obsidian":
            ScreenComponent.applyAlt(drawContext, f - fVal * 0.8F, g - fVal * 0.8F, f + fVal * 0.8F, g + fVal * 0.8F, 1.5F, fVal2, i);
            ScreenComponent.apply(drawContext, fVal2, i, f - fVal * 0.35F, g - fVal * 0.1F, f + fVal * 0.1F, g + fVal * 0.35F);
            break;
         case "anchor":
            ScreenComponent.apply(drawContext, f, g - fVal * 0.7F, fVal * 0.25F, fVal2, i);
            ScreenComponent.apply(drawContext, fVal2, i, f, g - fVal * 0.45F, f, g + fVal * 0.9F);
            ScreenComponent.apply(
               drawContext,
               fVal2,
               i,
               f - fVal * 0.8F,
               g + fVal * 0.2F,
               f - fVal * 0.6F,
               g + fVal * 0.65F,
               f,
               g + fVal * 0.9F,
               f + fVal * 0.6F,
               g + fVal * 0.65F,
               f + fVal * 0.8F,
               g + fVal * 0.2F
            );
            ScreenComponent.apply(drawContext, fVal2, i, f - fVal * 0.45F, g - fVal * 0.15F, f + fVal * 0.45F, g - fVal * 0.15F);
            break;
         case "glow":
            ScreenComponent.apply(drawContext, fVal2, i, f, g - fVal, f, g + fVal);
            ScreenComponent.apply(drawContext, fVal2, i, f - fVal, g, f + fVal, g);
            ScreenComponent.apply(drawContext, fVal2, i, f - fVal * 0.55F, g - fVal * 0.55F, f + fVal * 0.55F, g + fVal * 0.55F);
            ScreenComponent.apply(drawContext, fVal2, i, f - fVal * 0.55F, g + fVal * 0.55F, f + fVal * 0.55F, g - fVal * 0.55F);
            break;
         case "person":
            ScreenComponent.apply(drawContext, f, g - fVal * 0.4F, fVal * 0.38F, fVal2, i);
            ScreenComponent.apply(
               drawContext,
               fVal2,
               i,
               f - fVal * 0.8F,
               g + fVal * 0.9F,
               f - fVal * 0.6F,
               g + fVal * 0.35F,
               f - fVal * 0.2F,
               g + fVal * 0.15F,
               f + fVal * 0.2F,
               g + fVal * 0.15F,
               f + fVal * 0.6F,
               g + fVal * 0.35F,
               f + fVal * 0.8F,
               g + fVal * 0.9F
            );
            break;
         case "bolt":
            ScreenComponent.apply(
               drawContext,
               fVal2,
               i,
               f + fVal * 0.2F,
               g - fVal,
               f - fVal * 0.6F,
               g + fVal * 0.15F,
               f,
               g + fVal * 0.15F,
               f - fVal * 0.2F,
               g + fVal,
               f + fVal * 0.6F,
               g - fVal * 0.15F,
               f,
               g - fVal * 0.15F,
               f + fVal * 0.2F,
               g - fVal
            );
            break;
         case "signal":
            ScreenComponent.apply(drawContext, fVal2, i, f - fVal * 0.7F, g + fVal * 0.8F, f - fVal * 0.7F, g + fVal * 0.3F);
            ScreenComponent.apply(drawContext, fVal2, i, f, g + fVal * 0.8F, f, g - fVal * 0.2F);
            ScreenComponent.apply(drawContext, fVal2, i, f + fVal * 0.7F, g + fVal * 0.8F, f + fVal * 0.7F, g - fVal * 0.8F);
            break;
         case "sun":
            ScreenComponent.apply(drawContext, f, g, fVal * 0.42F, fVal2, i);

            for (int num = 0; num < 8; num++) {
               double dVal = (Math.PI / 4) * num;
               ScreenComponent.apply(
                  drawContext,
                  fVal2,
                  i,
                  f + (float)Math.cos(dVal) * fVal * 0.7F,
                  g + (float)Math.sin(dVal) * fVal * 0.7F,
                  f + (float)Math.cos(dVal) * fVal * 0.95F,
                  g + (float)Math.sin(dVal) * fVal * 0.95F
               );
            }
            break;
         case "moon":
            float[] fValArr = new float[30];

            for (int num2 = 0; num2 < 15; num2++) {
               double dVal2 = Math.toRadians(40.0 + 280.0 * num2 / 14.0);
               fValArr[2 * num2] = f + (float)Math.cos(dVal2) * fVal * 0.85F;
               fValArr[2 * num2 + 1] = g + (float)Math.sin(dVal2) * fVal * 0.85F;
            }

            ScreenComponent.apply(drawContext, fVal2, i, fValArr);
            float[] fValArr2 = new float[18];

            for (int num3 = 0; num3 < 9; num3++) {
               double dVal3 = Math.toRadians(-60.0 + 120.0 * num3 / 8.0);
               fValArr2[2 * num3] = f + fVal * 0.55F - (float)Math.cos(dVal3) * fVal * 0.55F;
               fValArr2[2 * num3 + 1] = g + (float)Math.sin(dVal3) * fVal * 0.72F;
            }

            ScreenComponent.apply(drawContext, fVal2, i, fValArr2);
            break;
         case "cross":
            ScreenComponent.apply(drawContext, fVal2 * 1.2F, i, f - fVal * 0.55F, g - fVal * 0.55F, f + fVal * 0.55F, g + fVal * 0.55F);
            ScreenComponent.apply(drawContext, fVal2 * 1.2F, i, f - fVal * 0.55F, g + fVal * 0.55F, f + fVal * 0.55F, g - fVal * 0.55F);
            break;
         case "coords":
            ScreenComponent.apply(drawContext, f, g - fVal * 0.25F, fVal * 0.45F, fVal2, i);
            ScreenComponent.apply(drawContext, fVal2, i, f - fVal * 0.4F, g + fVal * 0.05F, f, g + fVal * 0.85F, f + fVal * 0.4F, g + fVal * 0.05F);
            break;
         default:
            ScreenComponent.apply(drawContext, f, g, fVal * 0.65F, fVal2, i);
      }
   }

   public static int computeInt(int i, float f) {
      return ScreenComponent20.computeInt(i, f);
   }

   public static void apply(DrawContext drawContext, String string, float f, float g, float h, float i) {
      String str = string == null ? "" : string.toLowerCase(Locale.ROOT).replace(" ", "");
      RegistryComponent4 registryComponent4 = RegistryComponent.REF.compute(string);

      String str2 = switch (str) {
         case "chunkfinder", "primechunkfinder" -> "chunk";
         case "stashfinder", "storageesp" -> "chest";
         case "antivanish" -> "ghost";
         case "waypoints", "regionmap" -> "pin";
         case "config" -> "gear";
         case "gamblerigger" -> "dice";
         case "scripts" -> "code";
         case "friends", "teams" -> "heart";
         case "autototem", "invtotem", "totemoffhand", "hovertotem" -> "totem";
         case "crystalaura", "autocrystal" -> "crystal";
         case "anchor", "autoanchor", "anchormacro" -> "anchor";
         default -> {
            if (registryComponent4 == null) {
               yield "spark";
            } else {
               switch (registryComponent4.getMain()) {
                  case REF:
                     yield "sword";
                  case REFAlt:
                     yield "donut";
                  case REFNext:
                     yield "wing";
                  case REFMain:
                     yield "eye";
                  case REFSub:
                     yield "cube";
                  case REFCore:
                     yield "fps";
                  default:
                     yield "spark";
               }
            }
         }
      };
      float fVal = h / 2.0F;
      switch (str2) {
         case "chunk":
            float fVal2 = fVal * 0.62F;

            for (int num = -1; num <= 1; num++) {
               for (int num2 = -1; num2 <= 1; num2++) {
                  boolean flag = num == 1 && num2 == -1;
                  ScreenComponent.apply(
                     drawContext,
                     f + num * fVal2 - fVal2 * 0.42F,
                     g + num2 * fVal2 - fVal2 * 0.42F,
                     f + num * fVal2 + fVal2 * 0.42F,
                     g + num2 * fVal2 + fVal2 * 0.42F,
                     1.2F,
                     computeInt(flag ? -8592476 : -11840157, i)
                  );
               }
            }

            ScreenComponent.apply(drawContext, f + fVal2, g - fVal2, fVal2 * 0.75F, 1.1F, computeInt(-8592476, i * 0.6F));
            break;
         case "chest":
            ScreenComponent.apply(drawContext, f - fVal, g - fVal * 0.55F, f + fVal, g + fVal * 0.8F, 2.0F, computeInt(-4753090, i));
            ScreenComponent.apply(drawContext, f - fVal, g - fVal * 0.55F, f + fVal, g - fVal * 0.05F, 2.0F, computeInt(-3042478, i));
            ScreenComponent.apply(drawContext, 1.0F, computeInt(-9747421, i), f - fVal, g - fVal * 0.05F, f + fVal, g - fVal * 0.05F);
            ScreenComponent.apply(drawContext, f - fVal * 0.18F, g - fVal * 0.25F, f + fVal * 0.18F, g + fVal * 0.2F, 1.0F, computeInt(-667541, i));
            break;
         case "ghost":
            ScreenComponent.apply(
               drawContext,
               computeInt(-1512204, i),
               f - fVal * 0.8F,
               g + fVal * 0.9F,
               f - fVal * 0.8F,
               g - fVal * 0.1F,
               f - fVal * 0.55F,
               g - fVal * 0.7F,
               f,
               g - fVal * 0.95F,
               f + fVal * 0.55F,
               g - fVal * 0.7F,
               f + fVal * 0.8F,
               g - fVal * 0.1F,
               f + fVal * 0.8F,
               g + fVal * 0.9F,
               f + fVal * 0.4F,
               g + fVal * 0.6F,
               f,
               g + fVal * 0.9F,
               f - fVal * 0.4F,
               g + fVal * 0.6F
            );
            ScreenComponent.apply(drawContext, f - fVal * 0.3F, g - fVal * 0.2F, fVal * 0.15F, computeInt(-14736336, i));
            ScreenComponent.apply(drawContext, f + fVal * 0.3F, g - fVal * 0.2F, fVal * 0.15F, computeInt(-14736336, i));
            break;
         case "pin":
            ScreenComponent.apply(drawContext, computeInt(-1023378, i), f - fVal * 0.62F, g - fVal * 0.3F, f, g + fVal, f + fVal * 0.62F, g - fVal * 0.3F);
            ScreenComponent.apply(drawContext, f, g - fVal * 0.32F, fVal * 0.62F, computeInt(-1023378, i));
            ScreenComponent.apply(drawContext, f, g - fVal * 0.32F, fVal * 0.24F, computeInt(-1, i));
            break;
         case "gear":
            for (int num3 = 0; num3 < 8; num3++) {
               double dVal = (Math.PI / 4) * num3;
               ScreenComponent.apply(
                  drawContext,
                  fVal * 0.38F,
                  computeInt(-6642510, i),
                  f + (float)Math.cos(dVal) * fVal * 0.5F,
                  g + (float)Math.sin(dVal) * fVal * 0.5F,
                  f + (float)Math.cos(dVal) * fVal * 0.92F,
                  g + (float)Math.sin(dVal) * fVal * 0.92F
               );
            }

            ScreenComponent.apply(drawContext, f, g, fVal * 0.66F, computeInt(-6642510, i));
            ScreenComponent.apply(drawContext, f, g, fVal * 0.28F, computeInt(-14736336, i));
            break;
         case "dice":
            ScreenComponent.apply(drawContext, f - fVal * 0.85F, g - fVal * 0.85F, f + fVal * 0.85F, g + fVal * 0.85F, 2.5F, computeInt(-723722, i));
            int num4 = computeInt(-2079142, i);
            ScreenComponent.apply(drawContext, f - fVal * 0.4F, g - fVal * 0.4F, fVal * 0.16F, num4);
            ScreenComponent.apply(drawContext, f, g, fVal * 0.16F, num4);
            ScreenComponent.apply(drawContext, f + fVal * 0.4F, g + fVal * 0.4F, fVal * 0.16F, num4);
            break;
         case "code":
            int num5 = computeInt(-7358224, i);
            ScreenComponent.apply(drawContext, 1.6F, num5, f - fVal * 0.3F, g - fVal * 0.6F, f - fVal * 0.9F, g, f - fVal * 0.3F, g + fVal * 0.6F);
            ScreenComponent.apply(drawContext, 1.6F, num5, f + fVal * 0.3F, g - fVal * 0.6F, f + fVal * 0.9F, g, f + fVal * 0.3F, g + fVal * 0.6F);
            ScreenComponent.apply(drawContext, 1.4F, computeInt(-667541, i), f + fVal * 0.15F, g - fVal * 0.8F, f - fVal * 0.15F, g + fVal * 0.8F);
            break;
         case "heart":
            int num6 = computeInt(-1023378, i);
            ScreenComponent.apply(drawContext, f - fVal * 0.38F, g - fVal * 0.2F, fVal * 0.45F, num6);
            ScreenComponent.apply(drawContext, f + fVal * 0.38F, g - fVal * 0.2F, fVal * 0.45F, num6);
            ScreenComponent.apply(
               drawContext, num6, f - fVal * 0.8F, g - fVal * 0.02F, f, g + fVal * 0.85F, f + fVal * 0.8F, g - fVal * 0.02F, f, g - fVal * 0.2F
            );
            break;
         case "totem":
            ScreenComponent.apply(drawContext, f - fVal * 0.42F, g - fVal * 0.95F, f + fVal * 0.42F, g - fVal * 0.15F, 1.5F, computeInt(-667541, i));
            ScreenComponent.apply(drawContext, f - fVal * 0.5F, g - fVal * 0.1F, f + fVal * 0.5F, g + fVal * 0.95F, 1.5F, computeInt(-1920193, i));
            ScreenComponent.apply(drawContext, f - fVal, g, f - fVal * 0.5F, g + fVal * 0.35F, 1.0F, computeInt(-1920193, i));
            ScreenComponent.apply(drawContext, f + fVal * 0.5F, g, f + fVal, g + fVal * 0.35F, 1.0F, computeInt(-1920193, i));
            ScreenComponent.apply(drawContext, f - fVal * 0.18F, g - fVal * 0.55F, fVal * 0.09F, computeInt(-13931713, i));
            ScreenComponent.apply(drawContext, f + fVal * 0.18F, g - fVal * 0.55F, fVal * 0.09F, computeInt(-13931713, i));
            break;
         case "crystal":
            ScreenComponent.apply(drawContext, computeInt(-4158219, i), f, g - fVal, f + fVal * 0.75F, g, f, g + fVal, f - fVal * 0.75F, g);
            ScreenComponent.apply(drawContext, computeInt(-1649921, i), f, g - fVal, f + fVal * 0.75F, g, f, g - fVal * 0.1F);
            break;
         case "anchor":
            ScreenComponent.apply(drawContext, f - fVal * 0.85F, g - fVal * 0.85F, f + fVal * 0.85F, g + fVal * 0.85F, 2.0F, computeInt(-12964516, i));
            ScreenComponent.apply(drawContext, f - fVal * 0.5F, g - fVal * 0.5F, f + fVal * 0.5F, g + fVal * 0.5F, 1.5F, computeInt(-4952833, i));
            ScreenComponent.apply(drawContext, f, g, fVal * 0.2F, computeInt(-667541, i));
            break;
         case "sword":
            ScreenComponent.apply(drawContext, fVal * 0.32F, computeInt(-2628620, i), f - fVal * 0.55F, g + fVal * 0.55F, f + fVal * 0.8F, g - fVal * 0.8F);
            ScreenComponent.apply(drawContext, fVal * 0.26F, computeInt(-7509436, i), f - fVal * 0.85F, g + fVal * 0.85F, f - fVal * 0.5F, g + fVal * 0.5F);
            ScreenComponent.apply(
               drawContext, fVal * 0.24F, computeInt(-667541, i), f - fVal * 0.75F, g + fVal * 0.15F, f - fVal * 0.15F, g + fVal * 0.75F
            );
            break;
         case "donut":
            ScreenComponent.apply(drawContext, f, g, fVal * 0.62F, fVal * 0.58F, computeInt(-1727637, i));
            ScreenComponent.apply(drawContext, f, g - fVal * 0.06F, fVal * 0.6F, fVal * 0.38F, computeInt(-1012299, i));
            ScreenComponent.apply(drawContext, f - fVal * 0.35F, g - fVal * 0.45F, fVal * 0.07F, computeInt(-1, i));
            ScreenComponent.apply(drawContext, f + fVal * 0.45F, g - fVal * 0.15F, fVal * 0.07F, computeInt(-7347984, i));
            break;
         case "wing":
            int num7 = computeInt(-7347984, i);
            ScreenComponent.apply(drawContext, 1.6F, num7, f - fVal, g + fVal * 0.3F, f + fVal * 0.2F, g + fVal * 0.3F);
            ScreenComponent.apply(drawContext, 1.6F, num7, f - fVal * 0.7F, g - fVal * 0.1F, f + fVal * 0.6F, g - fVal * 0.1F);
            ScreenComponent.apply(drawContext, 1.6F, num7, f - fVal * 0.3F, g - fVal * 0.5F, f + fVal, g - fVal * 0.5F);
            break;
         case "eye":
            ScreenComponent.apply(
               drawContext,
               computeInt(-723722, i),
               f - fVal,
               g,
               f - fVal * 0.5F,
               g - fVal * 0.5F,
               f + fVal * 0.5F,
               g - fVal * 0.5F,
               f + fVal,
               g,
               f + fVal * 0.5F,
               g + fVal * 0.5F,
               f - fVal * 0.5F,
               g + fVal * 0.5F
            );
            ScreenComponent.apply(drawContext, f, g, fVal * 0.4F, computeInt(-10777105, i));
            ScreenComponent.apply(drawContext, f, g, fVal * 0.17F, computeInt(-15723496, i));
            break;
         case "cube":
            ScreenComponent.apply(
               drawContext, computeInt(-8600725, i), f, g - fVal, f + fVal * 0.85F, g - fVal * 0.5F, f, g, f - fVal * 0.85F, g - fVal * 0.5F
            );
            ScreenComponent.apply(
               drawContext, computeInt(-7643588, i), f - fVal * 0.85F, g - fVal * 0.5F, f, g, f, g + fVal, f - fVal * 0.85F, g + fVal * 0.5F
            );
            ScreenComponent.apply(
               drawContext, computeInt(-9549265, i), f + fVal * 0.85F, g - fVal * 0.5F, f, g, f, g + fVal, f + fVal * 0.85F, g + fVal * 0.5F
            );
            break;
         case "fps":
            apply(drawContext, "fps", f, g, h, computeInt(-7358224, i));
            break;
         default:
            int num8 = computeInt(-667541, i);
            ScreenComponent.apply(
               drawContext,
               num8,
               f,
               g - fVal,
               f + fVal * 0.25F,
               g - fVal * 0.25F,
               f + fVal,
               g,
               f + fVal * 0.25F,
               g + fVal * 0.25F,
               f,
               g + fVal,
               f - fVal * 0.25F,
               g + fVal * 0.25F,
               f - fVal,
               g,
               f - fVal * 0.25F,
               g - fVal * 0.25F
            );
      }
   }
}
