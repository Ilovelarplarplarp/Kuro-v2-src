package kuro.core.util;

import kuro.core.cfg.CfgComponent16;
import kuro.core.cfg.CfgComponent19;
import kuro.core.cfg.CfgComponent21;
import kuro.core.cfg.CfgComponent8;
import kuro.core.cfg.CfgComponent9;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent3;
import kuro.event.KuroEvent6;
import kuro.module.combat.KillAuraModule;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gui.GuiComponent12;
import kuro.render.gui.GuiComponent18;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.SlotActionType;

public final class UtilComponent7 extends RegistryComponent4 {
   public static final int COUNT = 6;
   public static final int COUNTAlt = 10;
   public static final int COUNTNext = 2;
   public final WorldComponent8 ref = new WorldComponent8(
      "Stand Straight", "Keep your model upright on your screen while the server flags you as gliding", true
   );
   public final WorldComponent8 refAlt = new WorldComponent8(
      "Auto Equip Elytra", "Swap an elytra from your hotbar into the chest slot when you are not wearing one", true
   );
   public int count;
   public int countAlt;
   public boolean flag;

   public UtilComponent7() {
      super("Minemen Disabler", "Elytra start-flying disabler for minemen.club. Unlocks the Minemen category while enabled", RegistryMode.REFNext);
      this.apply(this.ref, this.refAlt);
   }

   public static boolean check() {
      UtilComponent7 utilComponent7 = RegistryComponent.REF.compute(UtilComponent7.class);
      return utilComponent7 != null && utilComponent7.check_36();
   }

   @Override
   public void update() {
      this.count = 0;
      this.countAlt = 0;
      this.flag = false;
   }

   @Override
   public void updateAlt() {
      this.updateMain();
   }

   @KuroEvent6
   public void apply(CfgComponent19 arg) {
      this.updateSub();
   }

   @KuroEvent6
   public void apply(CfgComponent21 arg) {
      this.updateSub();
   }

   @KuroEvent6(get = KuroEvent3.REF)
   public void apply(CfgComponent8 arg) {
      if (this.mc.player != null) {
         this.apply(this.mc.player);
      }
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      ClientPlayerEntity player2 = this.mc.player;
      if (player2 != null) {
         this.apply(player2);
         if (arg.checkNext() && this.mc.world != null) {
            this.applyAlt(player2);
            if (matches(player2)) {
               this.flag = true;
               this.countAlt = 0;
            } else if (++this.countAlt >= 2) {
               this.updateMain();
               if (this.flag) {
                  this.flag = false;
                  this.updateNext();
               }
            }
         }
      }
   }

   @KuroEvent6
   public void apply(CfgComponent16 arg) {
      ClientPlayerEntity player2 = this.mc.player;
      if (player2 != null && this.mc.world != null && GuiComponent12.check()) {
         if (arg.get() == CfgComponent16.Mode.REFAlt) {
            this.apply(player2);
         } else if (!player2.hasVehicle() && !player2.isSpectator() && matches(player2)) {
            GuiComponent12.updateNext();
         }
      }
   }

   public static boolean matches(ClientPlayerEntity clientPlayerEntity) {
      return clientPlayerEntity.getEquippedStack(EquipmentSlot.CHEST).isOf(Items.ELYTRA);
   }

   public void applyAlt(ClientPlayerEntity clientPlayerEntity) {
      if (this.count > 0) {
         this.count--;
      } else if (this.refAlt.getBoolean() && !GuiComponent18.matches(this.mc)) {
         if (clientPlayerEntity.currentScreenHandler == clientPlayerEntity.playerScreenHandler
            && !clientPlayerEntity.isSpectator()
            && !matches(clientPlayerEntity)) {
            for (int num = 0; num < 9; num++) {
               if (clientPlayerEntity.getInventory().getStack(num).isOf(Items.ELYTRA)) {
                  GuiComponent12.apply(clientPlayerEntity.playerScreenHandler, 6, num, SlotActionType.SWAP);
                  this.count = 10;
                  return;
               }
            }
         }
      }
   }

   public void apply(ClientPlayerEntity clientPlayerEntity) {
      if (this.ref.getBoolean()) {
         if (clientPlayerEntity.isGliding()) {
            clientPlayerEntity.stopGliding();
         }

         if (clientPlayerEntity.getPose() == EntityPose.GLIDING) {
            clientPlayerEntity.setPose(EntityPose.STANDING);
         }
      }
   }

   public void updateSub() {
      this.flag = false;
      this.countAlt = 0;
      this.count = 0;
      this.updateMain();
      this.updateNext();
   }

   public void updateMain() {
      UtilComponent utilComponent = RegistryComponent.REF.compute(UtilComponent.class);
      if (utilComponent != null && utilComponent.check_36()) {
         utilComponent.applyExt(false);
      }

      for (RegistryComponent4 registryComponent4 : RegistryComponent.REF.computeListAlt(RegistryMode.REF_11)) {
         if (registryComponent4.check_36()) {
            registryComponent4.applyExt(false);
         }
      }
   }

   public void updateNext() {
      KillAuraModule killAuraModule = RegistryComponent.REF.compute(KillAuraModule.class);
      if (killAuraModule != null && killAuraModule.check_36()) {
         killAuraModule.applyExt(false);
      }
   }
}
