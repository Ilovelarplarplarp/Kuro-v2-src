package kuro.module.combat;

import kuro.core.cfg.CfgComponent18;
import kuro.core.cfg.CfgComponent2;
import kuro.core.cfg.CfgComponent9;
import kuro.core.util.BlinkModule;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent3;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gl.GlComponent10;
import kuro.render.gui.GuiComponent12;
import net.minecraft.block.CobwebBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.PositionAndOnGround;
import net.minecraft.util.hit.EntityHitResult;

public final class CriticalsModule extends RegistryComponent4 {
   public final WorldComponent3<CriticalsModule.Mode> ref = new WorldComponent3<>("Mode", CriticalsModule.Mode.REFAlt);
   public final WorldComponent8 refAlt = new WorldComponent8("Only With Enemy", "Only crit when an enemy is in range (Jump mode)", true);
   public final WorldComponent10 refNext = new WorldComponent10("Enemy Range", 4.0, 0.0, 10.0, 0.5);
   public static final double VALUE = 0.0625;
   public static final MinecraftClient MC = MinecraftClient.getInstance();
   public boolean flag;
   public boolean flagAlt;

   public CriticalsModule() {
      super("Criticals", "Makes all your hits do critical damage", RegistryMode.REF);
      this.refNext.compute(() -> this.refAlt.getBoolean());
      this.apply(this.ref, this.refAlt, this.refNext);
   }

   @Override
   public void updateAlt() {
      this.flag = false;
      this.flagAlt = false;
      if (MC.player != null) {
         GuiComponent12.updateExtra();
      }
   }

   @KuroEvent6
   public void apply(CfgComponent18 arg) {
      if (MC.player != null && MC.world != null) {
         if (this.ref.getEnum() == CriticalsModule.Mode.REFAlt) {
            if (MC.player.isOnGround()) {
               if (!(MC.player.getAttackCooldownProgress(0.5F) < 0.9F)) {
                  if (!this.refAlt.getBoolean() || this.checkNext()) {
                     if (this.checkAlt()) {
                        MC.player.setSprinting(false);
                        MC.player.jump();
                     }
                  }
               }
            }
         }
      }
   }

   @KuroEvent6
   public void apply(CfgComponent2 arg) {
      if (this.ref.getEnum() == CriticalsModule.Mode.REFNext) {
         if (arg.checkNext() && !arg.checkSub()) {
            if (arg.getPacket() instanceof PlayerInteractEntityC2SPacket playerInteractEntityC2SPacket) {
               if (GlComponent10.computeHand(playerInteractEntityC2SPacket) == null) {
                  this.updateNext();
               }
            }
         }
      }
   }

   public void updateNext() {
      ClientPlayerEntity player2 = MC.player;
      if (player2 != null && MC.world != null) {
         if (!this.flag) {
            if (player2.isOnGround()) {
               if (!this.check()) {
                  if (this.checkAlt()) {
                     boolean flag2 = player2.isSprinting();
                     if (flag2) {
                        GuiComponent12.apply(false);
                        player2.setSprinting(false);
                        this.flagAlt = true;
                     }

                     double dVal = player2.getX();
                     double dVal2 = player2.getY();
                     double dVal3 = player2.getZ();
                     GuiComponent12.apply(new PositionAndOnGround(dVal, dVal2 + 0.0625, dVal3, false, false));
                     GuiComponent12.apply(new PositionAndOnGround(dVal, dVal2, dVal3, false, false));
                     this.flag = true;
                  }
               }
            }
         }
      }
   }

   public boolean check() {
      FakeLagModule fakeLagModule = RegistryComponent.REF.compute(FakeLagModule.class);
      if (fakeLagModule != null && fakeLagModule.check_36()) {
         return true;
      }

      BlinkModule blinkModule = RegistryComponent.REF.compute(BlinkModule.class);
      return blinkModule != null && blinkModule.check_36();
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (arg.checkNext()) {
         if (this.flag || this.flagAlt) {
            if (MC.player != null) {
               if (this.flag) {
                  this.flag = false;
                  GuiComponent12.updateExtra();
               }

               if (this.flagAlt) {
                  this.flagAlt = false;
                  if (MC.options.forwardKey.isPressed() && !MC.player.isSprinting()) {
                     MC.player.setSprinting(true);
                     GuiComponent12.apply(true);
                  }
               }
            }
         }
      }
   }

   public boolean checkNext() {
      return MC.crosshairTarget instanceof EntityHitResult entityHitResult && this.matches(entityHitResult.getEntity())
         ? MC.player.squaredDistanceTo(entityHitResult.getEntity()) <= this.refNext.getDoubleMain() * this.refNext.getDoubleMain()
         : false;
   }

   public boolean matches(Entity entity) {
      return entity instanceof LivingEntity living && living != MC.player && living.isAlive() && !AntiBotModule.matches(living);
   }

   public boolean checkAlt() {
      if (MC.player == null) {
         return false;
      } else if (MC.player.isInFluid() || MC.player.hasVehicle()) {
         return false;
      } else if (MC.player.isClimbing() || MC.player.hasNoGravity()) {
         return false;
      } else if (MC.player.getAbilities().flying) {
         return false;
      } else if (MC.player.isRiding()) {
         return false;
      } else {
         return !MC.player.hasStatusEffect(StatusEffects.LEVITATION)
               && !MC.player.hasStatusEffect(StatusEffects.BLINDNESS)
               && !MC.player.hasStatusEffect(StatusEffects.SLOW_FALLING)
            ? MC.world == null || !(MC.world.getBlockState(MC.player.getBlockPos().up()).getBlock() instanceof CobwebBlock)
            : false;
      }
   }

   public enum Mode {
      REF,
      REFAlt,
      REFNext;
   }
}
