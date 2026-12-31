package kuro.ui.screen;

import java.util.ArrayDeque;
import java.util.Deque;
import kuro.core.math.MathApi2;
import kuro.core.math.MathComponent3;
import kuro.core.math.MathMode;
import kuro.core.math.MathMode2;
import kuro.module.registry.RegistryComponent;
import kuro.ui.model.TargetModule;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;

public final class ScreenComponent12 implements MathApi2 {
   public final DrawContext aaq;
   public final Deque<Float> aar = new ArrayDeque<>();
   public float aas = 1.0F;

   public ScreenComponent12(DrawContext drawContext) {
      this.aaq = drawContext;
   }

   @Override
   public void apply(float f) {
      this.aaq.getMatrices().pushMatrix();
      this.aaq.getMatrices().scale(f, f);
   }

   @Override
   public void updateAlt() {
      this.aaq.getMatrices().popMatrix();
   }

   @Override
   public void applyAlt(float f) {
      this.aar.push(this.aas);
      this.aas *= f;
   }

   @Override
   public void update() {
      this.aas = this.aar.pop();
   }

   public int computeInt(int i) {
      TargetModule targetModule = RegistryComponent.REF.compute(TargetModule.class);
      if (targetModule != null && (i == MathComponent3.COUNT_8 || i == MathComponent3.COUNT_9 || i == MathComponent3.COUNT_10)) {
         if (!targetModule.refAlt.getBoolean()) {
            return 0;
         }

         i = targetModule.getIntAlt();
      }

      if (i == -1) {
         i = RegionmapModule.count;
      } else if (i == -2104346) {
         i = RegionmapModule.adW;
      } else if (i == -6907749) {
         i = RegionmapModule.countAlt;
      } else if (i == -11315364) {
         i = ScreenComponent20.computeInt(RegionmapModule.countAlt, 0.6F);
      } else if (i == MathComponent3.COUNT_11 || i == MathComponent3.COUNT_12 || i == MathComponent3.COUNT_13) {
         i = i & 0xFF000000 | RegionmapModule.count & 16777215;
      }

      if ((i & 16777215) == 9275128) {
         i = i & 0xFF000000 | ScreenComponent20.count & 16777215;
      }

      return ScreenComponent20.computeInt(i, this.aas);
   }

   @Override
   public void apply(float f, float g, float h, float i, int j) {
      ScreenComponent.applyNext(this.aaq, f, g, f + h, g + i, this.computeInt(j));
   }

   @Override
   public void apply(float f, float g, float h, float i, float j, int k) {
      if (k != MathComponent3.COUNT_8 && k != MathComponent3.COUNT_9 && k != MathComponent3.COUNT_10) {
         ScreenComponent.apply(this.aaq, f, g, f + h, g + i, j, this.computeInt(k));
      } else {
         int num = this.computeInt(k);
         if (num >>> 24 != 0) {
            ScreenComponent20.apply(this.aaq, f, g, h, i, this.aas);
            ScreenComponent.apply(this.aaq, f, g, f + h, g + i, Math.min(j, 10.0F), num);
            TargetModule targetModule = RegistryComponent.REF.compute(TargetModule.class);
            if (targetModule != null) {
               ScreenComponent.applyAlt(this.aaq, f, g, f + h, g + i, Math.min(j, 10.0F), 0.65F, ScreenComponent20.computeInt(targetModule.getIntNext(), this.aas));
            }
         }
      }
   }

   @Override
   public void apply(float f, float g, float h, float i, float j, float k, int l) {
      if (!(k <= 0.0F)) {
         int num = Math.max(2, (int)(Math.abs(k) / 6.0F));
         float[] fValArr = new float[(num + 1) * 2];

         for (int num2 = 0; num2 <= num; num2++) {
            double dVal = Math.toRadians(j + k * num2 / num);
            fValArr[2 * num2] = f + (float)Math.cos(dVal) * h;
            fValArr[2 * num2 + 1] = g + (float)Math.sin(dVal) * h;
         }

         ScreenComponent.apply(this.aaq, i, this.computeInt(l), fValArr);
      }
   }

   public int computeInt(MathMode arg) {
      return arg == MathMode.REF ? 400 : (arg == MathMode.REFAlt ? 500 : 600);
   }

   public static MathMode compute(MathMode arg, String string) {
      if (string.length() > 14) {
         return arg;
      }

      for (int num = 0; num < string.length(); num++) {
         if (Character.isDigit(string.charAt(num))) {
            return MathMode.REFNext;
         }
      }

      return arg;
   }

   @Override
   public void apply(MathMode arg, String string, float f, float g, float h, int i) {
      arg = compute(arg, string);
      if (ScreenComponent.check()) {
         ScreenComponent.apply(this.aaq, string, f, g + h * -0.43687618F, h, this.computeInt(i), this.computeInt(arg));
      } else {
         ScreenComponent20.apply(
            this.aaq, MinecraftClient.getInstance().textRenderer, string, f, g - h / 2.0F, h, this.computeInt(i), arg == MathMode.REFNext, false
         );
      }
   }

   @Override
   public float computeFloat(MathMode arg, String string, float f) {
      arg = compute(arg, string);
      return ScreenComponent.check()
         ? ScreenComponent.computeFloat(string, f, this.computeInt(arg))
         : ScreenComponent20.computeInt(MinecraftClient.getInstance().textRenderer, string, f, arg == MathMode.REFNext);
   }

   @Override
   public void apply(MathMode2 arg, float f, float g, float h, int i) {
      int num = this.computeInt(i);
      float fVal = h / 2.0F;

      String str = switch (arg) {
         case REFAlt -> "fps";
         case REFSub, REF_11, REFMain -> "clock";
         case REFAux -> "potion";
         case REFCore -> "key";
         case REFExtra -> "pin";
         case REF_9 -> "tag";
         case REF_8 -> "totem";
         case REFNext -> "bolt";
         default -> null;
      };
      if (str != null) {
         ScreenComponent10.apply(this.aaq, str, f, g, h, num);
      } else {
         switch (arg) {
            case REFAlt:
               ScreenComponent.apply(this.aaq, f - fVal * 0.9F, g - fVal * 0.65F, f + fVal * 0.9F, g + fVal * 0.35F, 1.0F, num);
               ScreenComponent.applyNext(this.aaq, f - fVal * 0.2F, g, f + fVal * 0.2F, g + fVal * 0.8F, num);
               ScreenComponent.applyNext(this.aaq, f - fVal * 0.6F, g + fVal * 0.6F, f + fVal * 0.6F, g + fVal * 0.85F, num);
               break;
            case REFSub:
            case REF_11:
            case REFMain:
               ScreenComponent.apply(this.aaq, f, g, fVal * 0.85F, num);
               ScreenComponent.apply(this.aaq, 1.0F, -14935002, f, g - fVal * 0.5F, f, g, f + fVal * 0.45F, g + fVal * 0.2F);
               break;
            case REFAux:
               ScreenComponent.apply(
                  this.aaq,
                  num,
                  f - fVal * 0.25F,
                  g - fVal * 0.9F,
                  f + fVal * 0.25F,
                  g - fVal * 0.9F,
                  f + fVal * 0.25F,
                  g - fVal * 0.25F,
                  f + fVal * 0.75F,
                  g + fVal * 0.6F,
                  f + fVal * 0.6F,
                  g + fVal * 0.9F,
                  f - fVal * 0.6F,
                  g + fVal * 0.9F,
                  f - fVal * 0.75F,
                  g + fVal * 0.6F,
                  f - fVal * 0.25F,
                  g - fVal * 0.25F
               );
               break;
            case REFCore:
               ScreenComponent.apply(this.aaq, f - fVal, g - fVal * 0.5F, f + fVal, g + fVal * 0.65F, fVal * 0.4F, num);
               ScreenComponent.apply(this.aaq, 1.0F, -14671829, f - fVal * 0.7F, g, f - fVal * 0.2F, g);
               ScreenComponent.apply(this.aaq, 1.0F, -14671829, f - fVal * 0.45F, g - fVal * 0.25F, f - fVal * 0.45F, g + fVal * 0.25F);
               ScreenComponent.apply(this.aaq, f + fVal * 0.5F, g, 1.0F, -14671829);
               break;
            case REFExtra:
               ScreenComponent.apply(this.aaq, f, g - fVal * 0.25F, fVal * 0.65F, num);
               ScreenComponent.apply(this.aaq, num, f - fVal * 0.55F, g, f + fVal * 0.55F, g, f, g + fVal);
               break;
            case REF_9:
               ScreenComponent.apply(this.aaq, f - fVal, g - fVal * 0.65F, f + fVal, g + fVal * 0.65F, 1.0F, num);
               ScreenComponent.apply(this.aaq, f - fVal * 0.4F, g - fVal * 0.1F, fVal * 0.2F, -14671829);
               break;
            case REF_8:
               ScreenComponent.apply(this.aaq, f, g, fVal * 0.85F, num);
               ScreenComponent.apply(this.aaq, f - fVal * 0.3F, g - fVal * 0.2F, 0.7F, -14671829);
               ScreenComponent.apply(this.aaq, f + fVal * 0.3F, g - fVal * 0.2F, 0.7F, -14671829);
               ScreenComponent.apply(this.aaq, 0.8F, -14671829, f - fVal * 0.3F, g + fVal * 0.25F, f, g + fVal * 0.4F, f + fVal * 0.3F, g + fVal * 0.25F);
               break;
            case REFNext:
               ScreenComponent20.apply(this.aaq, "Movement", f, g, num);
               break;
            case REF_13:
               ScreenComponent.apply(this.aaq, Math.max(0.8F, h / 9.0F), num, f - fVal * 0.6F, g - fVal * 0.6F, f + fVal * 0.6F, g + fVal * 0.6F);
               ScreenComponent.apply(this.aaq, Math.max(0.8F, h / 9.0F), num, f - fVal * 0.6F, g + fVal * 0.6F, f + fVal * 0.6F, g - fVal * 0.6F);
               break;
            case REF:
               ScreenComponent.apply(
                  this.aaq,
                  num,
                  f - fVal * 0.9F,
                  g + fVal * 0.8F,
                  f - fVal * 0.6F,
                  g - fVal * 0.8F,
                  f - fVal * 0.2F,
                  g - fVal * 0.8F,
                  f - fVal * 0.4F,
                  g + fVal * 0.8F
               );
               ScreenComponent.apply(
                  this.aaq,
                  num,
                  f - fVal * 0.3F,
                  g,
                  f + fVal * 0.3F,
                  g - fVal * 0.8F,
                  f + fVal * 0.8F,
                  g - fVal * 0.8F,
                  f + fVal * 0.1F,
                  g,
                  f + fVal * 0.5F,
                  g + fVal * 0.8F,
                  f,
                  g + fVal * 0.8F
               );
               ScreenComponent.apply(this.aaq, 1.5F, num, f + fVal * 0.7F, g - fVal * 0.2F, f + fVal * 1.3F, g - fVal * 0.2F);
               ScreenComponent.apply(this.aaq, 1.5F, num, f + fVal, g - fVal * 0.5F, f + fVal, g + fVal * 0.1F);
               break;
            case REF_10:
               ScreenComponent20.apply(this.aaq, "Combat", f, g, num);
               break;
            default:
               ScreenComponent.apply(this.aaq, f, g, fVal * 0.65F, Math.max(1.0F, h / 5.0F), num);
         }
      }
   }

   @Override
   public void applyNext(Object object, float f, float g, float h) {
      if (object instanceof ItemStack stack && !stack.isEmpty()) {
         this.aaq.getMatrices().pushMatrix();

         try {
            this.aaq.getMatrices().translate(f - h / 2.0F, g - h / 2.0F);
            this.aaq.getMatrices().scale(h / 16.0F, h / 16.0F);
            this.aaq.drawItem(stack, 0, 0);
         } finally {
            this.aaq.getMatrices().popMatrix();
         }
      }
   }

   @Override
   public void applyAlt(Object object, float f, float g, float h) {
      if (object instanceof ItemStack stack && !stack.isEmpty()) {
         this.aaq.getMatrices().pushMatrix();

         try {
            this.aaq.getMatrices().translate(f - h / 2.0F, g - h / 2.0F);
            this.aaq.getMatrices().scale(h / 16.0F, h / 16.0F);
            this.aaq.drawStackOverlay(MinecraftClient.getInstance().textRenderer, stack, 0, 0);
         } finally {
            this.aaq.getMatrices().popMatrix();
         }
      }
   }

   @Override
   public void apply(Object object, float f, float g, float h) {
      if (object instanceof RegistryEntry registryEntry && registryEntry.value() instanceof StatusEffect statusEffect) {
         Identifier id = Registries.STATUS_EFFECT.getId(statusEffect);
         if (id != null) {
            this.aaq
               .drawTexture(
                  RenderPipelines.GUI_TEXTURED,
                  Identifier.of(id.getNamespace(), "textures/mob_effect/" + id.getPath() + ".png"),
                  Math.round(f - h / 2.0F),
                  Math.round(g - h / 2.0F),
                  0.0F,
                  0.0F,
                  Math.round(h),
                  Math.round(h),
                  18,
                  18,
                  18,
                  18
               );
         }
      }
   }

   @Override
   public void apply(Object object, float f, float g, float h, float i) {
      if (object instanceof AbstractClientPlayerEntity abstractClientPlayerEntity) {
         RegionmapModule.apply(this.aaq, abstractClientPlayerEntity, Math.round(f), Math.round(g), Math.round(h), ScreenComponent20.computeInt(-1, this.aas));
      } else if (object instanceof LivingEntity living) {
         RegionmapModule.apply(this.aaq, living, f, g, h);
      }
   }

   @Override
   public void apply(Object object, float f, float g, float h, float i, float j) {
   }
}
