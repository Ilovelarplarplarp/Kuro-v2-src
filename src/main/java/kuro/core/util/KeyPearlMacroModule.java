package kuro.core.util;

import dev.kuroplus.api.GameplayService.PearlThrow;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Map;
import kuro.core.cfg.CfgComponent9;
import kuro.core.world.WorldComponent;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent2;
import kuro.module.registry.RegistryComponent3;
import kuro.module.registry.RegistryMode;
import kuro.render.gui.GuiComponent12;
import kuro.render.gui.GuiComponent18;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;

public final class KeyPearlMacroModule extends RegistryComponent3 {
   public final WorldComponent8 ref = new WorldComponent8("Swap Back", true);
   public final WorldComponent10 refAlt = new WorldComponent10("Swap Delay", 1.0, 0.0, 10.0, 1.0);
   public final WorldComponent10 refNext = new WorldComponent10("Throw Delay", 0.0, 0.0, 10.0, 1.0);
   public final WorldComponent refMain = new WorldComponent("Activate Key", -1);
   public boolean flag;
   public boolean flagAlt;
   public KeyPearlMacroModule.Part refSub;

   public KeyPearlMacroModule() {
      super("KeyPearlMacro", "keypearlmacro", RegistryMode.REFNext, "Throws a hotbar pearl with the activation key");
      this.refAlt.compute(this.ref::getBoolean);
      this.apply(this.ref, this.refAlt, this.refNext, this.refMain);
   }

   @KuroEvent6
   public void applyAlt(CfgComponent9 arg) {
      if (arg.checkNext()) {
         boolean flag2 = this.refMain.check();
         this.flagAlt = flag2 && !this.flag && !GuiComponent18.matches(this.mc);
         this.flag = flag2;
         if (this.refSub != null) {
            if (!this.refSub.check()
               || RegistryComponent2.getGameplayService() == null
               || GuiComponent18.matches(this.mc)
               || this.refSub.longVal <= Instant.now().getEpochSecond()
               || this.mc.interactionManager == null
               || GuiComponent12.getInt() != this.refSub.pearlThrow.slot()) {
               this.updateNext();
            } else if (this.refSub.clientPlayerEntity.age - this.refSub.countAlt >= 0) {
               if (this.refSub.flag) {
                  this.updateNext();
               } else if (this.matches(this.refSub.pearlThrow.slot())) {
                  this.mc.interactionManager.interactItem(this.mc.player, Hand.MAIN_HAND);
                  this.refSub.flag = true;
                  if (this.refSub.pearlThrow.restoreDelay() != null && this.refSub.pearlThrow.restoreDelay() != 0) {
                     this.refSub.countAlt = this.refSub.clientPlayerEntity.age + this.refSub.pearlThrow.restoreDelay();
                  } else {
                     this.updateNext();
                  }
               } else {
                  this.updateNext();
               }
            }
         }
      }
   }

   @Override
   public RegistryComponent3.Entry get() {
      if (this.flagAlt && this.refSub == null && this.mc.interactionManager != null) {
         this.flagAlt = false;
         ArrayList list = new ArrayList();

         for (int num = 0; num < 9; num++) {
            if (this.mc.player.getInventory().getStack(num).isOf(Items.ENDER_PEARL)) {
               list.add(num);
            }
         }

         if (list.isEmpty()) {
            return null;
         }

         int num2 = GuiComponent12.getInt();
         return new RegistryComponent3.Entry(
            Map.of(
               "slots",
               list,
               "onCooldown",
               !this.matches((Integer)list.getFirst()),
               "swapBack",
               this.ref.getBoolean(),
               "restoreDelay",
               this.refAlt.getInt(),
               "throwDelay",
               this.refNext.getInt()
            ),
            decision -> {
               PearlThrow pearlThrow2 = decision.pearl();
               if (pearlThrow2 != null
                  && list.contains(pearlThrow2.slot())
                  && pearlThrow2.throwDelay() >= 0
                  && pearlThrow2.throwDelay() <= 10
                  && (pearlThrow2.restoreDelay() == null || pearlThrow2.restoreDelay() >= 0 && pearlThrow2.restoreDelay() <= 10)
                  && !GuiComponent18.matches(this.mc)
                  && this.mc.interactionManager != null
                  && GuiComponent12.getInt() == num2
                  && this.matches(pearlThrow2.slot())) {
                  this.refSub = new KeyPearlMacroModule.Part(pearlThrow2, num2, decision.expiresAt());
                  GuiComponent12.applyAlt(pearlThrow2.slot());
               }
            }
         );
      } else {
         return null;
      }
   }

   public boolean matches(int i) {
      ItemStack stack = this.mc.player.getInventory().getStack(i);
      return stack.isOf(Items.ENDER_PEARL) && !this.mc.player.getItemCooldownManager().isCoolingDown(stack);
   }

   public void updateNext() {
      if (this.refSub.check() && this.refSub.pearlThrow.restoreDelay() != null && GuiComponent12.getInt() == this.refSub.pearlThrow.slot()) {
         GuiComponent12.applyAlt(this.refSub.count);
      }

      this.refSub = null;
   }

   @Override
   public void updateAlt() {
      super.updateAlt();
      if (this.refSub != null) {
         this.updateNext();
      }

      this.flagAlt = false;
   }

   public final class Part {
      public kuro.core.util.KeyPearlMacroModule ref;

      public final ClientPlayerEntity clientPlayerEntity = KeyPearlMacroModule.this.mc.player;
      public final ClientWorld clientWorld = KeyPearlMacroModule.this.mc.world;
      public final ClientPlayNetworkHandler clientPlayNetworkHandler = KeyPearlMacroModule.this.mc.getNetworkHandler();
      public final PearlThrow pearlThrow;
      public final int count;
      public final long longVal;
      public int countAlt;
      public boolean flag;

      public Part(PearlThrow pearlThrow, int i, long l) {
         this.pearlThrow = pearlThrow;
         this.count = i;
         this.longVal = l;
         this.countAlt = this.clientPlayerEntity.age + pearlThrow.throwDelay();
      }

      public boolean check() {
         return this.clientPlayerEntity == KeyPearlMacroModule.this.mc.player
            && this.clientWorld == KeyPearlMacroModule.this.mc.world
            && this.clientPlayNetworkHandler == KeyPearlMacroModule.this.mc.getNetworkHandler();
      }
   }
}
