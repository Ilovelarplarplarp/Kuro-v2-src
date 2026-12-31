package kuro.module.combat;

import kuro.core.cfg.CfgComponent15;
import kuro.core.cfg.CfgComponent2;
import kuro.core.cfg.CfgComponent9;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent3;
import kuro.core.world.WorldComponent7;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gl.GlComponent10;
import kuro.render.gl.GlComponent3;
import kuro.render.gui.GuiComponent12;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult.Type;

public final class WTapModule extends RegistryComponent4 {
   public final WorldComponent3<WTapModule.Mode> ref = new WorldComponent3<>("Tap Type", WTapModule.Mode.REF);
   public final WorldComponent3<WTapModule.Mode2> refAlt = new WorldComponent3<>("Mode", WTapModule.Mode2.REF);
   public final WorldComponent7 refNext = new WorldComponent7("Keyboard Delay", 1.0, 10.0, 2.0, 4.0, 1.0);
   public final WorldComponent7 refMain = new WorldComponent7("Range", 0.0, 6.0, 0.0, 3.5, 0.1);
   public final WorldComponent10 refSub = new WorldComponent10(
      "S-Tap Distance", "Distance threshold below which S-Tap is used in Dynamic mode", 2.2, 0.5, 4.0, 0.1
   );
   public final WorldComponent8 refExtra = new WorldComponent8("Only Sprinting", "Only trigger if currently sprinting", true);
   public final WorldComponent8 refCore = new WorldComponent8("Only Ground", "Only trigger if on ground", false);
   public static final MinecraftClient MC = MinecraftClient.getInstance();
   public int count = -1;
   public int countAlt = 0;
   public boolean flag = false;
   public int countNext = 0;
   public boolean flagAlt = false;
   public int countMain = 0;

   public WTapModule() {
      super("WTap", "Resets your sprint when hitting to deal more knockback", RegistryMode.REF);
      this.ref.compute(() -> this.refAlt.getEnum() == WTapModule.Mode2.REFAlt);
      this.refNext.compute(() -> this.refAlt.getEnum() == WTapModule.Mode2.REFAlt);
      this.refSub.compute(() -> this.refAlt.getEnum() == WTapModule.Mode2.REFAlt && this.ref.getEnum() == WTapModule.Mode.REFNext);
      this.apply(this.ref, this.refAlt, this.refNext, this.refMain, this.refSub, this.refExtra, this.refCore);
   }

   @Override
   public void update() {
      this.count = -1;
      this.countAlt = 0;
      this.flag = false;
      this.flagAlt = false;
   }

   @Override
   public void updateAlt() {
      if (this.flagAlt && MC.player != null) {
         this.updateNext();
      }

      this.flag = false;
      this.flagAlt = false;
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (arg.checkNext()) {
         if (MC.player != null) {
            this.countAlt++;
            if (this.flag) {
               this.countNext--;
               if (this.countNext <= 0) {
                  if (MC.player.isSprinting() || this.check()) {
                     GuiComponent12.apply(
                        new ClientCommandC2SPacket(MC.player, net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode.START_SPRINTING)
                     );
                  }

                  this.flag = false;
               }
            }

            if (this.flagAlt) {
               this.countMain--;
               if (this.countMain <= 0) {
                  this.updateNext();
                  this.flagAlt = false;
               }
            }
         }
      }
   }

   @KuroEvent6
   public void apply(CfgComponent15 arg) {
      if (this.check_36()) {
         this.apply(arg.getLivingEntity());
      }
   }

   @KuroEvent6
   public void apply(CfgComponent2 arg) {
      if (this.check_36()) {
         if (arg.checkNext()
            && arg.getPacket() instanceof PlayerInteractEntityC2SPacket playerInteractEntityC2SPacket
            && GlComponent10.computeHand(playerInteractEntityC2SPacket) == null
            && MC.crosshairTarget instanceof EntityHitResult entityHitResult
            && MC.crosshairTarget.getType() == Type.ENTITY
            && entityHitResult.getEntity() instanceof LivingEntity living) {
            this.apply(living);
         }
      }
   }

   public void apply(LivingEntity livingEntity) {
      if (MC.player != null && livingEntity != null) {
         if (this.count != this.countAlt) {
            double dVal = MC.player.distanceTo(livingEntity);
            if (!(dVal < this.refMain.getDouble()) && !(dVal > this.refMain.getDoubleMain())) {
               this.count = this.countAlt;
               if (!this.refExtra.getBoolean() || MC.player.isSprinting()) {
                  if (!this.refCore.getBoolean() || MC.player.isOnGround()) {
                     if (this.refAlt.getEnum() == WTapModule.Mode2.REF) {
                        GuiComponent12.apply(
                           new ClientCommandC2SPacket(MC.player, net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode.STOP_SPRINTING)
                        );
                        this.flag = true;
                        this.countNext = 1;
                     } else if (this.refAlt.getEnum() == WTapModule.Mode2.REFAlt) {
                        int num = this.refNext.getInt();
                        WTapModule.Mode mode = this.ref.getEnum();
                        if (mode == WTapModule.Mode.REFNext) {
                           mode = dVal <= this.refSub.getDoubleMain() ? WTapModule.Mode.REFAlt : WTapModule.Mode.REF;
                        }

                        if (mode == WTapModule.Mode.REF) {
                           if (this.check()) {
                              MC.options.forwardKey.setPressed(false);
                              this.flagAlt = true;
                              this.countMain = num;
                           }
                        } else if (mode == WTapModule.Mode.REFAlt) {
                           if (this.check()) {
                              MC.options.forwardKey.setPressed(false);
                           }

                           MC.options.backKey.setPressed(true);
                           this.flagAlt = true;
                           this.countMain = num;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public boolean check() {
      long longVal = MC.getWindow().getHandle();
      return GlComponent3.computeIntAlt(longVal, 87) == 1;
   }

   public boolean checkAlt() {
      long longVal = MC.getWindow().getHandle();
      return GlComponent3.computeIntAlt(longVal, 83) == 1;
   }

   public void updateNext() {
      MC.options.forwardKey.setPressed(this.check());
      MC.options.backKey.setPressed(this.checkAlt());
   }

   public enum Mode {
      REF,
      REFAlt,
      REFNext;
   }

   public enum Mode2 {
      REF,
      REFAlt;
   }
}
