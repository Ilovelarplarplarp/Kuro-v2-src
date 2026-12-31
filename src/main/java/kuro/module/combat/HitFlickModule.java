package kuro.module.combat;

import kuro.core.cfg.CfgComponent15;
import kuro.core.cfg.CfgComponent9;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent3;
import kuro.event.KuroEvent6;
import kuro.input.InputComponent11;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gl.GlComponent5;
import kuro.render.gui.GuiComponent18;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.Hand;

public final class HitFlickModule extends RegistryComponent4 {
   public final WorldComponent3<HitFlickModule.Mode2> ref = new WorldComponent3<>("Direction", "Which way the flick goes", HitFlickModule.Mode2.REFNext);
   public final WorldComponent10 refAlt = new WorldComponent10("Min Angle", "Smallest flick in degrees", 25.0, 1.0, 90.0, 1.0);
   public final WorldComponent10 refNext = new WorldComponent10("Max Angle", "Largest flick in degrees", 45.0, 1.0, 90.0, 1.0);
   public final WorldComponent10 refMain = new WorldComponent10("Hold", "Milliseconds the flick stays applied", 60.0, 10.0, 250.0, 5.0);
   public HitFlickModule.Mode refSub = HitFlickModule.Mode.REF;
   public Entity entity;
   public float amount;
   public long longVal = 0L;

   public HitFlickModule() {
      super("Hit Flick", "Flicks the hit direction for one tick", RegistryMode.REF);
      this.apply(this.ref, this.refAlt, this.refNext, this.refMain);
   }

   @Override
   public void update() {
      this.refSub = HitFlickModule.Mode.REF;
      this.entity = null;
   }

   @Override
   public void updateAlt() {
      InputComponent11.updateCore();
      this.refSub = HitFlickModule.Mode.REF;
      this.entity = null;
   }

   @KuroEvent6
   public void apply(CfgComponent15 arg) {
      if (this.check_36() && this.mc.player != null && this.refSub == HitFlickModule.Mode.REF) {
         if (!GuiComponent18.matches(this.mc) && !this.mc.player.isUsingItem()) {
            LivingEntity living = arg.getLivingEntity();
            if (living != null && living != this.mc.player) {
               float fVal = switch ((HitFlickModule.Mode2)this.ref.getEnum()) {
                  case REF -> -1.0F;
                  case REFAlt -> 1.0F;
                  case REFNext -> Math.random() < 0.5 ? -1.0F : 1.0F;
               };
               float fVal2 = Math.min(this.refAlt.getFloat(), this.refNext.getFloat());
               float fVal3 = Math.max(this.refAlt.getFloat(), this.refNext.getFloat());
               float fVal4 = fVal2 + (float)(Math.random() * (fVal3 - fVal2));
               this.amount = this.mc.player.getYaw() + fVal * fVal4;
               this.entity = living;
               this.refSub = HitFlickModule.Mode.REFAlt;
               arg.check();
            }
         }
      }
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (arg.checkNext() && this.check_36()) {
         if (this.refSub == HitFlickModule.Mode.REFAlt) {
            InputComponent11.apply(this.amount, this.mc.player.getPitch(), 80.0F);
            if (this.entity != null && this.mc.interactionManager != null) {
               this.mc.interactionManager.attackEntity(this.mc.player, this.entity);
               GlComponent5.apply(this.mc.player, Hand.MAIN_HAND);
            }

            this.refSub = HitFlickModule.Mode.REFNext;
            this.longVal = System.currentTimeMillis() + this.refMain.getLong();
         } else {
            if (this.refSub == HitFlickModule.Mode.REFNext && System.currentTimeMillis() >= this.longVal) {
               InputComponent11.updateCore();
               this.refSub = HitFlickModule.Mode.REF;
               this.entity = null;
            }
         }
      }
   }

   public enum Mode {
      REF,
      REFAlt,
      REFNext;
   }

   public enum Mode2 {
      REF,
      REFAlt,
      REFNext;
   }
}
