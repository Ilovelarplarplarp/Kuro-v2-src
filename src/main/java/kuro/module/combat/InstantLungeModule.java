package kuro.module.combat;

import kuro.core.cfg.CfgComponent9;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gl.GlComponent5;
import kuro.render.gui.GuiComponent12;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PiercingWeaponComponent;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.Hand;

public final class InstantLungeModule extends RegistryComponent4 {
   public final WorldComponent8 ref = new WorldComponent8("Swap Back", "Return to the previous slot after lunging", true);
   public final WorldComponent10 refAlt = new WorldComponent10("Swap Delay", "Milliseconds before the slot is restored", 120.0, 0.0, 500.0, 10.0);
   public int count = -1;
   public long longVal = 0L;

   public InstantLungeModule() {
      super("Instant Lunge", "Lunges with a spear in a single tick", RegistryMode.REF);
      this.apply(this.ref, this.refAlt);
   }

   @Override
   public void update() {
      this.count = -1;
      this.longVal = 0L;
   }

   @Override
   public void updateAlt() {
      if (this.count != -1) {
         GuiComponent12.applyAlt(this.count);
         this.count = -1;
      }
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (arg.checkNext() && this.check_36() && this.mc.player != null) {
         long longVal2 = System.currentTimeMillis();
         if (this.count != -1) {
            if (longVal2 >= this.longVal) {
               GuiComponent12.applyAlt(this.count);
               this.count = -1;
               if (this.ref.getBoolean()) {
                  this.applyExt(false);
               }
            }
         } else if (!this.mc.player.isUsingItem()) {
            if (this.mc.player.getHungerManager().getFoodLevel() >= 6) {
               int num = this.getIntAlt();
               if (num != -1) {
                  if (num != GuiComponent12.getInt()) {
                     this.count = GuiComponent12.getInt();
                     GuiComponent12.applyAlt(num);
                  }

                  ItemStack stack = this.mc.player.getMainHandStack();
                  PiercingWeaponComponent piercingWeaponComponent = (PiercingWeaponComponent)stack.get(DataComponentTypes.PIERCING_WEAPON);
                  if (piercingWeaponComponent != null && this.mc.interactionManager != null) {
                     this.mc.interactionManager.attackWithPiercingWeapon(piercingWeaponComponent);
                     GlComponent5.apply(this.mc.player, Hand.MAIN_HAND);
                  }

                  this.longVal = longVal2 + this.refAlt.getLong();
                  if (this.count == -1) {
                     this.applyExt(false);
                  }
               }
            }
         }
      }
   }

   public int getIntAlt() {
      for (int num = 0; num < 9; num++) {
         ItemStack stack = this.mc.player.getInventory().getStack(num);
         if (stack.isIn(ItemTags.SPEARS) && !stack.getEnchantments().isEmpty()) {
            for (it.unimi.dsi.fastutil.objects.Object2IntMap.Entry mapEntry : stack.getEnchantments().getEnchantmentEntries()) {
               if ((Boolean)((RegistryEntry)mapEntry.getKey()).getKey().map(registryKey -> registryKey.equals(Enchantments.LUNGE)).orElse(false)) {
                  return num;
               }
            }
         }
      }

      return -1;
   }
}
