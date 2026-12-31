package kuro.module.combat;

import java.util.Optional;
import kuro.core.cfg.CfgComponent10;
import kuro.core.cfg.CfgComponent9;
import kuro.core.world.WorldComponent;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent12;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.mixin.MinecraftClientAccessor2;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gui.GuiComponent12;
import kuro.render.gui.GuiComponent18;
import kuro.render.gui.GuiComponent3;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.ItemTags;

public final class LungeAssistModule extends RegistryComponent4 {
   public final WorldComponent12 ref = new WorldComponent12("Mode", "Keypress", "Keypress", "Attack");
   public final WorldComponent refAlt = new WorldComponent("Trigger Key", -1);
   public final WorldComponent10 refNext = new WorldComponent10(
      "Cooldown %", "Only lunge once your attack is this charged; 0 lunges any time", 0.0, 0.0, 100.0, 5.0
   );
   public final WorldComponent8 refMain = new WorldComponent8("Switch Back", true);
   public final WorldComponent12 refSub = new WorldComponent12("Return To", "Original", "Original", "Slot");
   public final WorldComponent10 refExtra = new WorldComponent10("Return Slot", "Hotbar slot to go back to", 1.0, 1.0, 9.0, 1.0);
   public boolean flag = false;
   public boolean flagAlt = false;
   public int count = -1;
   public int countAlt = 0;

   public LungeAssistModule() {
      super("LungeAssist", "Lunges with your Lunge spear on a key or on every left click, then switches back", RegistryMode.REF);
      this.apply(this.ref, this.refAlt, this.refNext, this.refMain, this.refSub, this.refExtra);
      this.refAlt.compute(() -> this.ref.matches("Keypress"));
      this.refSub.compute(this.refMain::getBoolean);
      this.refExtra.compute(() -> this.refMain.getBoolean() && this.refSub.matches("Slot"));
   }

   @Override
   public void updateAlt() {
      if (this.count != -1 && this.mc.player != null) {
         GuiComponent12.applyAlt(this.count);
      }

      this.count = -1;
      this.countAlt = 0;
      this.flag = false;
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (arg.checkNext()) {
         if (this.mc.player != null && this.mc.world != null && this.mc.interactionManager != null && !GuiComponent18.matches(this.mc)) {
            if (this.countAlt > 0) {
               this.countAlt--;
               if (this.countAlt == 0 && this.count != -1) {
                  if (this.refMain.getBoolean()) {
                     int num = this.refSub.matches("Slot") ? this.refExtra.getDoubleMain().intValue() - 1 : this.count;
                     GuiComponent12.applyAlt(num);
                  }

                  this.count = -1;
               }
            }

            if (this.ref.matches("Keypress")) {
               boolean flag2 = this.refAlt.check() || GuiComponent3.matchesAlt(this.refAlt.getInteger());
               if (flag2 && !this.flag) {
                  this.check();
               }

               this.flag = flag2;
            }
         }
      }
   }

   @KuroEvent6
   public void apply(CfgComponent10 arg) {
      if (this.check_36() && !this.flagAlt && this.ref.matches("Attack") && this.mc.player != null && this.mc.world != null) {
         int num = this.getIntAlt();
         if (num != -1 && num != GuiComponent12.getInt()) {
            if (this.check()) {
               arg.check();
            }
         }
      }
   }

   public boolean check() {
      int num = this.getIntAlt();
      if (num != -1 && !this.mc.player.isUsingItem()) {
         if (this.mc.player.getAttackCooldownProgress(0.0F) < this.refNext.getDoubleMain() / 100.0) {
            return false;
         }

         if (GuiComponent12.getInt() != num) {
            this.count = GuiComponent12.getInt();
            GuiComponent12.applyAlt(num);
            this.countAlt = 1;
         }

         this.flagAlt = true;

         try {
            ((MinecraftClientAccessor2)this.mc).invokeStartAttack();
         } finally {
            this.flagAlt = false;
         }

         return true;
      } else {
         return false;
      }
   }

   public int getIntAlt() {
      Optional opt = this.mc.world.getRegistryManager().getOptionalEntry(Enchantments.LUNGE);
      if (opt.isEmpty()) {
         return -1;
      }

      PlayerInventory playerInventory = this.mc.player.getInventory();

      for (int num = 0; num < 9; num++) {
         ItemStack stack = playerInventory.getStack(num);
         if (stack.isIn(ItemTags.SPEARS) && EnchantmentHelper.getLevel((RegistryEntry)opt.get(), stack) > 0) {
            return num;
         }
      }

      return -1;
   }
}
