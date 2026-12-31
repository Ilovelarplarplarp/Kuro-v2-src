package kuro.module.combat;

import java.util.List;
import java.util.Random;
import kuro.core.cfg.CfgComponent15;
import kuro.core.cfg.CfgComponent9;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent12;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.mixin.MinecraftClientAccessor2;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gui.GuiComponent18;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public final class BlockHitModule extends RegistryComponent4 {
   public final WorldComponent12 ref = new WorldComponent12("Mode", "Block-hit hold timing preset", "Manual", List.of("Manual", "Predict", "Auto", "Lag"));
   public final WorldComponent10 refAlt = new WorldComponent10("Chance", "Probability to block-hit on each attack", 100.0, 0.0, 100.0, 1.0).computeAlt("%");
   public final WorldComponent8 refNext = new WorldComponent8("Require Mouse Down", "Only block-hit while holding the attack key", true);
   public final WorldComponent8 refMain = new WorldComponent8("Ignore Manual Block", "Prevent held right-click from blocking outside Block Hit", true);
   public final WorldComponent10 refSub = new WorldComponent10("Target Angle", "Maximum angle to target (degrees)", 360.0, 0.0, 360.0, 5.0).computeAlt("°");
   public final WorldComponent10 refExtra = new WorldComponent10("Target Distance", "Maximum distance to target (blocks)", 6.0, 0.0, 6.0, 0.1);
   public final Random random = new Random();
   public long longVal;
   public boolean flag;

   public BlockHitModule() {
      super("Block Hit", "Briefly blocks right after an attack to simulate block-hitting", RegistryMode.REF);
      this.apply(this.ref, this.refAlt, this.refNext, this.refMain, this.refSub, this.refExtra);
   }

   public boolean check() {
      return this.flag;
   }

   @Override
   public void updateAlt() {
      this.updateNext();
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (this.check_36() && arg.checkNext()) {
         if (this.mc.player != null && !GuiComponent18.matches(this.mc)) {
            if (this.flag && System.currentTimeMillis() >= this.longVal) {
               this.updateNext();
            }

            if (this.refMain.getBoolean() && !this.flag && this.mc.options.attackKey.isPressed() && this.checkAlt()) {
               this.mc.options.useKey.setPressed(false);
            }
         } else {
            this.updateNext();
         }
      }
   }

   @KuroEvent6
   public void apply(CfgComponent15 arg) {
      if (this.check_36() && this.mc.player != null) {
         LivingEntity living = arg.getLivingEntity();
         if (living != null && this.checkAlt()) {
            if (!this.refNext.getBoolean() || this.mc.options.attackKey.isPressed()) {
               double dVal = this.refSub.getDoubleMain();
               if (!(dVal > 0.0) || this.matches(living, dVal)) {
                  double dVal2 = this.refExtra.getDoubleMain();
                  if (!(dVal2 > 0.0) || !(this.mc.player.distanceTo(living) > dVal2)) {
                     if (!(this.refAlt.getDoubleMain() < 100.0) || !(this.random.nextDouble() * 100.0 >= this.refAlt.getDoubleMain())) {
                        long longVal2 = switch (this.ref.getTextMain()) {
                           case "Auto" -> 150L;
                           case "Lag" -> 300L;
                           default -> 100L;
                        };
                        this.mc.options.useKey.setPressed(true);
                        ((MinecraftClientAccessor2)this.mc).invokeStartUseItem();
                        this.flag = true;
                        this.longVal = System.currentTimeMillis() + longVal2;
                     }
                  }
               }
            }
         }
      }
   }

   public boolean checkAlt() {
      if (this.mc.player == null) {
         return false;
      }

      ItemStack stack = this.mc.player.getMainHandStack();
      return stack.isIn(ItemTags.SWORDS) || stack.isIn(ItemTags.AXES);
   }

   public boolean matches(Entity entity, double d) {
      if (this.mc.player == null) {
         return false;
      }

      Vec3d vec = this.mc.player.getEyePos();
      Vec3d vec2 = entity.getBoundingBox().getCenter().subtract(vec);
      double dVal = Math.hypot(vec2.x, vec2.z);
      float fVal = (float)(Math.toDegrees(Math.atan2(vec2.z, vec2.x)) - 90.0);
      float fVal2 = (float)(-Math.toDegrees(Math.atan2(vec2.y, Math.max(1.0E-5, dVal))));
      float fVal3 = Math.abs(MathHelper.wrapDegrees(fVal - this.mc.player.getYaw()));
      float fVal4 = Math.abs(fVal2 - this.mc.player.getPitch());
      return Math.hypot(fVal3, fVal4) <= d * 0.5;
   }

   public void updateNext() {
      if (this.flag) {
         if (this.mc.options != null) {
            this.mc.options.useKey.setPressed(false);
         }

         if (this.mc.player != null && this.mc.interactionManager != null && this.mc.player.isUsingItem()) {
            this.mc.interactionManager.stopUsingItem(this.mc.player);
         }
      }

      this.flag = false;
   }
}
