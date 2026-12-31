package kuro.core.util;

import kuro.core.cfg.CfgComponent8;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent3;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gui.GuiComponent12;
import kuro.render.gui.GuiComponent15;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.player.PlayerAbilities;
import net.minecraft.util.PlayerInput;

public final class UtilComponent extends RegistryComponent4 {
   public final WorldComponent3<UtilComponent.Mode> ref = new WorldComponent3<>("Mode", UtilComponent.Mode.REFAlt);
   public final WorldComponent10 refAlt = new WorldComponent10("Speed", 1.0, 0.1, 5.0, 0.05);
   public final WorldComponent10 refNext = new WorldComponent10("Vertical Speed", 1.0, 0.1, 5.0, 0.05);
   public final WorldComponent8 refMain = new WorldComponent8("AntiKick", "Nudge down periodically so the server's fly timer resets", true).get();
   public static final MinecraftClient MC = MinecraftClient.getInstance();
   public static final double VALUE = 2.5;
   public boolean flag = false;
   public float amount = 0.05F;
   public int count = 0;
   public ClientPlayerEntity clientPlayerEntity;

   public UtilComponent() {
      super("Fly", "Lets you fly around like in creative mode", RegistryMode.REFNext);
      this.apply(this.ref, this.refAlt, this.refNext, this.refMain);
   }

   @Override
   public void update() {
      this.count = 0;
      this.clientPlayerEntity = null;
   }

   @Override
   public void updateAlt() {
      if (this.clientPlayerEntity != null && MC.player == this.clientPlayerEntity) {
         PlayerAbilities playerAbilities = MC.player.getAbilities();
         boolean flag2 = this.flag && playerAbilities.allowFlying;
         if (playerAbilities.flying != flag2) {
            playerAbilities.flying = flag2;
            GuiComponent12.update();
         }

         playerAbilities.setFlySpeed(this.amount);
         this.clientPlayerEntity = null;
      } else {
         this.clientPlayerEntity = null;
      }
   }

   @KuroEvent6
   public void apply(CfgComponent8 arg) {
      if (MC.player != null && MC.world != null) {
         if (!MC.player.hasVehicle() && !MC.player.isGliding()) {
            if (this.clientPlayerEntity != MC.player) {
               this.clientPlayerEntity = MC.player;
               PlayerAbilities playerAbilities = MC.player.getAbilities();
               this.flag = playerAbilities.flying;
               this.amount = playerAbilities.getFlySpeed();
               this.count = 0;
            }

            if (this.ref.getEnum() == UtilComponent.Mode.REF) {
               this.updateMain();
            } else {
               this.updateNext();
            }
         }
      }
   }

   public void updateMain() {
      PlayerAbilities playerAbilities = MC.player.getAbilities();
      if (!playerAbilities.flying) {
         playerAbilities.flying = true;
         GuiComponent12.update();
      }

      playerAbilities.setFlySpeed((float)(this.refAlt.getDoubleMain() * 0.05));
   }

   public boolean matches(ClientPlayerEntity clientPlayerEntity) {
      return this.check_36() && this.clientPlayerEntity == clientPlayerEntity;
   }

   public void updateNext() {
      PlayerAbilities playerAbilities = MC.player.getAbilities();
      if (playerAbilities.flying) {
         playerAbilities.flying = false;
         GuiComponent12.update();
      }

      playerAbilities.setFlySpeed(this.amount);
      PlayerInput playerInput2 = MC.player.input.playerInput;
      double dVal;
      if (playerInput2.jump()) {
         dVal = this.refNext.getDoubleMain();
         this.count = 0;
      } else if (playerInput2.sneak()) {
         double dVal2 = this.refNext.getDoubleMain();
         NoFallModule noFallModule = RegistryComponent.REF.compute(NoFallModule.class);
         if (noFallModule != null && noFallModule.check_36()) {
            dVal2 = Math.min(dVal2, 2.5);
         }

         dVal = -dVal2;
         this.count = 0;
      } else if (this.refMain.getBoolean() && ++this.count > 20) {
         dVal = -0.04;
         this.count = 0;
      } else {
         dVal = 0.0;
      }

      double dVal3 = 0.0;
      double dVal4 = 0.0;
      if (GuiComponent15.matches(MC.player)) {
         double dVal5 = Math.toRadians(GuiComponent15.computeFloat(MC.player));
         dVal3 = -Math.sin(dVal5) * this.refAlt.getDoubleMain();
         dVal4 = Math.cos(dVal5) * this.refAlt.getDoubleMain();
      }

      MC.player.setVelocity(dVal3, dVal, dVal4);
   }

   public enum Mode {
      REF,
      REFAlt;
   }
}
