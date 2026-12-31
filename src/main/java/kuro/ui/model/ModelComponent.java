package kuro.ui.model;

import com.mojang.blaze3d.textures.GpuTexture;
import java.lang.reflect.Method;
import java.util.List;
import kuro.core.cfg.CfgComponent13;
import kuro.core.cfg.CfgComponent15;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent12;
import kuro.core.world.WorldComponent6;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent3;
import kuro.event.KuroEvent6;
import kuro.hud.HudComponent;
import kuro.hud.HudScreen;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gui.GuiComponent18;
import kuro.render.gui.GuiComponent22;
import kuro.ui.widget.WidgetComponent;
import kuro.ui.widget.WidgetComponent6;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.texture.GlTexture;
import net.minecraft.client.texture.TextureManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.entity.player.SkinTextures;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.Vec3d;

public final class ModelComponent extends RegistryComponent4 {
   public static final String TEXT = "hud.targethud";
   public static final int COUNT = -619835887;
   public static final int COUNTAlt = -14869214;
   public static final int COUNTNext = -1184270;
   public static final int COUNTMain = -7697772;
   public static final int COUNTSub = -53634;
   public static final int COUNTExtra = -1728053248;
   public static final int COUNTCore = -15263972;
   public static final int COUNTAux = -14869214;
   public final WorldComponent12 ref = new WorldComponent12(
      "Position", "Screen anchor", "Top Left", List.of("Top Left", "Top Right", "Bottom Left", "Bottom Right")
   );
   public final WorldComponent10 refAlt = new WorldComponent10("Margin X", "Distance from the screen edge", 2.0, 0.0, 100.0, 1.0);
   public final WorldComponent10 refNext = new WorldComponent10("Margin Y", "Distance from the top/bottom edge", 120.0, 0.0, 200.0, 1.0);
   public final WorldComponent10 refMain = new WorldComponent10("Scale", "HUD scale multiplier", 1.0, 0.5, 2.0, 0.05);
   public final WorldComponent8 refSub = new WorldComponent8("Head", "Show the target's avatar", true);
   public final WorldComponent8 refExtra = new WorldComponent8("Details", "Show distance, held item and armor info", true);
   public final WorldComponent8 refCore = new WorldComponent8("Health Bar", "Show smooth health bar below the name", true);
   public final WorldComponent8 refAux = new WorldComponent8("Background", "Translucent background plate", true);
   public final WorldComponent8 ref_8 = new WorldComponent8("Outline", "Subtle outline around the card", true);
   public final WorldComponent8 ref_9 = new WorldComponent8("Accent Bar", "Coloured bar on the outer edge", false);
   public final WorldComponent6 ref_10 = new WorldComponent6("Accent", "Accent colour", -53634);
   public final WorldComponent8 ref_11 = new WorldComponent8("Text Shadow", "Draw a shadow behind the text", true).get();
   public final WorldComponent10 ref_12 = new WorldComponent10(
      "Target Hold", "How long the card stays up after your last hit (ms)", 3000.0, 500.0, 10000.0, 250.0
   );
   public final WorldComponent10 ref_13 = new WorldComponent10(
      "Crosshair Angle", "Degrees from the centre of the screen still counted as aiming at someone", 12.0, 2.0, 40.0, 1.0
   );
   public final WorldComponent10 ref_14 = new WorldComponent10("Range", "Maximum distance to a target", 48.0, 4.0, 128.0, 1.0);
   public LivingEntity livingEntity;
   public long longVal;
   public float amount = 1.0F;
   public long longValAlt = System.currentTimeMillis();

   public ModelComponent() {
      super("TargetHUD", "Target HUD: custom-rendered card with target avatar, name, health and details", RegistryMode.REFCore);
      this.apply(this.ref_12, this.ref_13, this.ref_14);
      this.applyExt(true);
   }

   @Override
   public void updateAlt() {
      HudComponent.applyAlt("hud.targethud");
      this.livingEntity = null;
      super.updateAlt();
   }

   public void apply(CfgComponent13 arg) {
      if (this.mc.getWindow() != null) {
         if (!GuiComponent18.matches(this.mc) || HudScreen.check()) {
            this.apply(this.mc.getWindow().getScaledWidth(), this.mc.getWindow().getScaledHeight());
         }
      }
   }

   public void apply(float f, float g) {
      HudComponent.Part part = HudComponent.computeAlt("hud.targethud");
      part.flag = true;
      boolean flag2 = HudScreen.check();
      LivingEntity living = this.getLivingEntityAlt();
      if (living == null && !flag2) {
         HudComponent.applyAlt("hud.targethud");
      } else {
         String str = living != null ? this.formatText(living) : "Target";
         float fVal = living != null ? GuiComponent22.computeFloatAlt(living) : 20.0F;
         boolean flag3 = Float.isNaN(fVal);
         float fVal2 = flag3 ? 20.0F : Math.max(0.0F, fVal);
         float fVal3 = living != null ? Math.max(1.0F, living.getMaxHealth()) : 20.0F;
         float fVal4 = living != null ? Math.max(0.0F, GuiComponent22.computeFloat(living)) : 0.0F;
         float fVal5 = fVal2 + fVal4;
         float fVal6 = Math.clamp(fVal2 / fVal3, 0.0F, 1.0F);
         long longVal2 = System.currentTimeMillis();
         float fVal7 = Math.min(0.1F, (float)(longVal2 - this.longValAlt) / 1000.0F);
         this.longValAlt = longVal2;
         this.amount = this.amount + (fVal6 - this.amount) * Math.min(1.0F, fVal7 * 12.0F);
         String str2 = flag3 ? "? HP" : Math.round(fVal2) + " HP" + (fVal4 > 0.0F ? " +" + Math.round(fVal4) : "");
         float fVal8 = this.refMain.getFloat() * part.amount;
         float fVal9 = 6.0F * fVal8;
         float fVal10 = this.ref_9.getBoolean() ? 2.5F * fVal8 : 0.0F;
         boolean flag4 = this.refSub.getBoolean();
         float fVal11 = 26.0F * fVal8;
         float fVal12 = flag4 ? 6.0F * fVal8 : 0.0F;
         float fVal13 = flag4 ? fVal11 + fVal12 : 0.0F;
         float fVal14 = 10.5F * fVal8;
         float fVal15 = 8.5F * fVal8;
         float fVal16 = 7.5F * fVal8;
         float fVal17 = WidgetComponent6.computeFloat(str, fVal14);
         float fVal18 = WidgetComponent6.computeFloat(str2, fVal15);
         boolean flag5 = this.refExtra.getBoolean();
         ItemStack stack = flag5 && living != null ? living.getMainHandStack() : ItemStack.EMPTY;
         ItemStack stack2 = flag5 && living != null ? living.getOffHandStack() : ItemStack.EMPTY;
         String str3 = stack.isEmpty() ? "-" : formatText(stack.getName().getString(), 10);
         String str4 = stack2.isEmpty() ? "-" : formatText(stack2.getName().getString(), 10);
         float fVal19 = 3.5F * fVal8;
         float fVal20 = WidgetComponent6.computeFloat(str3, fVal16) + fVal19 * 2.0F;
         float fVal21 = WidgetComponent6.computeFloat(str4, fVal16) + fVal19 * 2.0F;
         float fVal22 = flag5 ? fVal20 + 3.0F * fVal8 + fVal21 : 0.0F;
         String str5 = "";
         float fVal23 = 0.0F;
         if (flag5) {
            float fVal24 = living != null && this.mc.player != null ? this.mc.player.distanceTo(living) : 12.5F;
            String str6 = String.format("%.1fm", fVal24);
            String str7 = "";
            int num = living != null ? living.getArmor() : 20;
            str5 = str6 + (num > 0 ? " • " + num + " Armor" : "");
            fVal23 = WidgetComponent6.computeFloat(str5, fVal16);
         }

         float fVal25 = fVal13 + fVal17 + (fVal22 > 0.0F ? 6.0F * fVal8 + fVal22 : 0.0F) + 12.0F * fVal8 + fVal18;
         float fVal26 = fVal13 + fVal23;
         float fVal27 = Math.max(130.0F * fVal8, Math.max(fVal25, fVal26));
         float fVal28 = fVal9 * 2.0F + fVal27 + fVal10;
         boolean flag6 = this.refCore.getBoolean();
         int[] numArr = living instanceof PlayerEntity player2 ? compute(player2) : new int[0];
         float fVal29 = 7.8F * fVal8;
         float fVal30 = 1.5F * fVal8;
         byte byteVal = 9;
         int num2 = numArr.length == 0 ? 0 : (numArr.length + byteVal - 1) / byteVal;
         float fVal31 = byteVal * fVal29 + (byteVal - 1) * fVal30;
         float fVal32 = num2 == 0 ? 0.0F : num2 * fVal29 + (num2 - 1) * fVal30 + 5.0F * fVal8;
         float fVal33 = fVal9 * 2.0F + (flag4 ? Math.max(fVal11, 24.0F * fVal8) : 24.0F * fVal8) + fVal32;
         if (fVal31 + fVal9 * 2.0F + fVal10 > fVal28) {
            fVal28 = fVal31 + fVal9 * 2.0F + fVal10;
         }

         boolean flag7 = this.ref.getTextMain().endsWith("Right");
         boolean flag8 = this.ref.getTextMain().startsWith("Bottom");
         float fVal34 = this.refAlt.getFloat() * fVal8;
         float fVal35 = this.refNext.getFloat() * fVal8;
         float fVal36 = (flag7 ? f - fVal34 : fVal34) + part.ajQ;
         float fVal37 = flag7 ? fVal36 - fVal28 : fVal36;
         float fVal38 = (flag8 ? g - fVal35 - fVal33 : fVal35) + part.ajR;
         int num3 = this.ref_10.getInteger();
         boolean flag9 = this.ref_11.getBoolean();
         if (this.refAux.getBoolean()) {
            WidgetComponent6.apply(fVal37, fVal38, fVal28, fVal33, 8.0F * fVal8, 1711276032);
            WidgetComponent6.applyAlt(fVal37, fVal38, fVal28, fVal33, 8.0F * fVal8, -619835887);
         }

         if (this.ref_8.getBoolean()) {
            WidgetComponent6.apply(fVal37, fVal38, fVal28, fVal33, 8.0F * fVal8, 1.0F, -14869214);
         }

         if (fVal10 > 0.0F) {
            float fVal39 = flag7 ? fVal37 + fVal28 - fVal10 : fVal37;
            WidgetComponent6.applyAlt(fVal39, fVal38, fVal10, fVal33, num3);
         }

         float fVal40 = fVal37 + (flag7 ? fVal9 : fVal9 + fVal10);
         float fVal41 = fVal38 + fVal33 * 0.5F;
         float fVal42 = fVal40;
         float fVal43 = fVal41 - fVal11 * 0.5F;
         if (flag4) {
            WidgetComponent6.applyAlt(fVal42, fVal43, fVal11, fVal11, 6.0F * fVal8, -15263972);
            Object obj = living != null ? living : (flag2 ? this.mc.player : null);
            int num4 = this.computeInt((LivingEntity)obj);
            if (num4 > 0) {
               WidgetComponent6.apply(num4, fVal42, fVal43, fVal11, 6.0F * fVal8);
            } else {
               WidgetComponent.applyAlt(fVal42 + fVal11 * 0.5F, fVal43 + fVal11 * 0.5F, fVal11 * 0.85F, num3);
            }

            if (this.ref_8.getBoolean()) {
               WidgetComponent6.apply(fVal42, fVal43, fVal11, fVal11, 6.0F * fVal8, 1.0F, -14869214);
            }
         }

         float fVal44 = fVal40 + fVal13;
         float fVal45 = fVal37 + (flag7 ? fVal28 - fVal9 - fVal10 : fVal28 - fVal9);
         float fVal46 = fVal43 + 5.0F * fVal8;
         if (flag9) {
            WidgetComponent6.apply(str, fVal44 + 1.0F, fVal46 + 1.0F, fVal14, -1728053248, 17);
            WidgetComponent6.apply(str2, fVal45 + 1.0F, fVal46 + 1.0F, fVal15, -1728053248, 20);
         }

         WidgetComponent6.apply(str, fVal44, fVal46, fVal14, -1184270, 17);
         if (fVal22 > 0.0F) {
            float fVal47 = 11.0F * fVal8;
            float fVal48 = fVal44 + fVal17 + 6.0F * fVal8;
            float fVal49 = fVal46 - fVal47 * 0.5F;
            apply(fVal48, fVal49, fVal20, fVal47, str3, stack, fVal16, fVal8, flag9);
            apply(fVal48 + fVal20 + 3.0F * fVal8, fVal49, fVal21, fVal47, str4, stack2, fVal16, fVal8, flag9);
         }

         WidgetComponent6.apply(str2, fVal45, fVal46, fVal15, -7697772, 20);
         if (flag6) {
            float fVal50 = fVal46 + 6.5F * fVal8;
            float fVal51 = 3.0F * fVal8;
            float fVal52 = fVal45 - fVal44;
            WidgetComponent6.applyAlt(fVal44, fVal50, fVal52, fVal51, fVal51 * 0.5F, -14869214);
            float fVal53 = Math.max(0.0F, fVal52 * this.amount);
            if (fVal53 > 0.5F) {
               WidgetComponent6.apply(fVal44, fVal50, fVal53, fVal51, fVal51 * 0.5F, num3, WidgetComponent6.computeIntNext(num3, 0.3F), false);
            }
         }

         if (flag5) {
            float fVal54 = fVal43 + fVal11 - 3.5F * fVal8;
            if (flag9) {
               WidgetComponent6.apply(str5, fVal44 + 1.0F, fVal54 + 1.0F, fVal16, -1728053248, 17);
            }

            WidgetComponent6.apply(str5, fVal44, fVal54, fVal16, -7697772, 17);
         }

         if (num2 > 0) {
            float fVal55 = fVal38 + fVal33 - fVal9 - fVal32 + 4.0F * fVal8;
            float fVal56 = fVal40;
            PlayerEntity player3 = (PlayerEntity)living;

            for (int num5 = 0; num5 < numArr.length; num5++) {
               int num6 = num5 % byteVal;
               int num7 = num5 / byteVal;
               float fVal57 = fVal56 + num6 * (fVal29 + fVal30);
               float fVal58 = fVal55 + num7 * (fVal29 + fVal30);
               ItemStack stack3 = player3.getInventory().getStack(numArr[num5]);
               if (stack3.isEmpty()) {
                  WidgetComponent6.apply(fVal57, fVal58, fVal29, fVal29, 1.5F * fVal8, 1.0F, 587202559);
               } else {
                  WidgetComponent6.applyAlt(fVal57, fVal58, fVal29, fVal29, 1.5F * fVal8, computeInt(stack3));
                  if (stack3.getCount() > 1) {
                     WidgetComponent6.apply(String.valueOf(stack3.getCount()), fVal57 + fVal29 - 0.5F, fVal58 + fVal29 - 0.5F, 5.5F * fVal8, -15724524, 20);
                  }
               }
            }
         }

         HudComponent.apply("hud.targethud", fVal37, fVal38, fVal28, fVal33);
      }
   }

   public static void apply(float f, float g, float h, float i, String string, ItemStack itemStack, float j, float k, boolean bl) {
      int num = itemStack.isEmpty() ? 654311423 : computeInt(itemStack) & 16777215 | 1073741824;
      WidgetComponent6.applyAlt(f, g, h, i, i * 0.5F, num);
      if (bl) {
         WidgetComponent6.apply(string, f + h * 0.5F + 1.0F, g + i * 0.5F + 1.0F, j, -1728053248, 18);
      }

      WidgetComponent6.apply(string, f + h * 0.5F, g + i * 0.5F, j, -1184270, 18);
   }

   public static int[] compute(PlayerEntity playerEntity) {
      PlayerInventory playerInventory = playerEntity.getInventory();
      int num = Math.min(36, playerInventory.size());
      int[] numArr = new int[num];
      int num2 = 0;

      while (num2 < num) {
         numArr[num2] = num2++;
      }

      return numArr;
   }

   public static int computeInt(ItemStack itemStack) {
      String str = itemStack.getItem().toString();
      int num = str.hashCode();
      float fVal = Math.abs(num % 360) / 360.0F;
      return -1342177280 | computeInt(fVal, 0.55F, 0.95F);
   }

   public static int computeInt(float f, float g, float h) {
      int num = (int)(f * 6.0F) % 6;
      float fVal = f * 6.0F - (int)(f * 6.0F);
      float fVal2 = h * (1.0F - g);
      float fVal3 = h * (1.0F - fVal * g);
      float fVal4 = h * (1.0F - (1.0F - fVal) * g);
      float fVal5;
      float fVal6;
      float fVal7;
      switch (num) {
         case 0:
            fVal5 = h;
            fVal6 = fVal4;
            fVal7 = fVal2;
            break;
         case 1:
            fVal5 = fVal3;
            fVal6 = h;
            fVal7 = fVal2;
            break;
         case 2:
            fVal5 = fVal2;
            fVal6 = h;
            fVal7 = fVal4;
            break;
         case 3:
            fVal5 = fVal2;
            fVal6 = fVal3;
            fVal7 = h;
            break;
         case 4:
            fVal5 = fVal4;
            fVal6 = fVal2;
            fVal7 = h;
            break;
         default:
            fVal5 = h;
            fVal6 = fVal2;
            fVal7 = fVal3;
      }

      return (int)(fVal5 * 255.0F) << 16 | (int)(fVal6 * 255.0F) << 8 | (int)(fVal7 * 255.0F);
   }

   public static String formatText(String string, int i) {
      if (string == null) {
         return "";
      } else {
         return string.length() <= i ? string : string.substring(0, i - 1) + "…";
      }
   }

   public int computeInt(LivingEntity livingEntity) {
      if (livingEntity instanceof AbstractClientPlayerEntity abstractClientPlayerEntity) {
         try {
            SkinTextures skinTextures = abstractClientPlayerEntity.getSkin();
            if (skinTextures == null || skinTextures.body() == null) {
               return -1;
            }

            Identifier id = skinTextures.body().texturePath();
            if (id == null) {
               return -1;
            }

            TextureManager textureManager = this.mc.getTextureManager();
            if (textureManager == null) {
               return -1;
            }

            AbstractTexture abstractTexture = textureManager.getTexture(id);
            if (abstractTexture == null) {
               return -1;
            }

            GpuTexture gpuTexture = abstractTexture.getGlTexture();
            if (gpuTexture instanceof GlTexture glTexture) {
               return glTexture.getGlId();
            }

            if (gpuTexture != null) {
               try {
                  Method method = gpuTexture.getClass().getMethod("glId");
                  return (Integer)method.invoke(gpuTexture);
               } catch (Throwable err) {
               }
            }
         } catch (Throwable err2) {
         }

         return -1;
      } else {
         return -1;
      }
   }

   public String formatText(LivingEntity livingEntity) {
      String str = livingEntity.getName().getString();
      return str != null && !str.isBlank() ? str : "Target";
   }

   @KuroEvent6(get = KuroEvent3.REFSub)
   public void apply(CfgComponent15 arg) {
      LivingEntity living = arg.getLivingEntity();
      if (this.matches(living)) {
         this.livingEntity = living;
         this.longVal = Util.getMeasuringTimeMs();
      }
   }

   public LivingEntity getLivingEntityAlt() {
      if (this.mc.crosshairTarget instanceof EntityHitResult entityHitResult && entityHitResult.getEntity() instanceof LivingEntity living && this.matches(living)) {
         return living;
      } else {
         LivingEntity living2 = this.getLivingEntity();
         if (living2 != null) {
            return living2;
         }

         long longVal2 = Util.getMeasuringTimeMs();
         long longVal3 = Math.round(this.ref_12.getDoubleMain());
         if (longVal3 > 0L && this.livingEntity != null && longVal2 - this.longVal <= longVal3 && this.matches(this.livingEntity)) {
            return this.livingEntity;
         }

         this.livingEntity = null;
         return null;
      }
   }

   public LivingEntity getLivingEntity() {
      if (this.mc.player != null && this.mc.world != null) {
         Vec3d vec = this.mc.player.getEyePos();
         Vec3d vec2 = this.mc.player.getRotationVector();
         LivingEntity living = null;
         double dVal = this.ref_13.getDoubleMain();

         for (Entity entity2 : this.mc.world.getEntities()) {
            if (entity2 instanceof LivingEntity living2 && this.matches(living2)) {
               Vec3d vec3 = living2.getBoundingBox().getCenter().subtract(vec);
               double dVal2 = vec3.length();
               if (!(dVal2 < 1.0E-6)) {
                  double dVal3 = Math.toDegrees(Math.acos(Math.max(-1.0, Math.min(1.0, vec3.dotProduct(vec2) / dVal2))));
                  if (dVal3 <= dVal) {
                     dVal = dVal3;
                     living = living2;
                  }
               }
            }
         }

         return living;
      } else {
         return null;
      }
   }

   public boolean matches(LivingEntity livingEntity) {
      if (livingEntity == null || livingEntity.isRemoved() || !livingEntity.isAlive()) {
         return false;
      }

      if (livingEntity != this.mc.player && this.mc.player != null) {
         if (livingEntity.getEntityWorld() != this.mc.world) {
            return false;
         }

         double dVal = this.ref_14.getDoubleMain();
         return this.mc.player.squaredDistanceTo(livingEntity) <= dVal * dVal;
      } else {
         return false;
      }
   }
}
