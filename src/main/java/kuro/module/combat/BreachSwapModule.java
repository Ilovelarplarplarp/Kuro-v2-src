package kuro.module.combat;

import kuro.core.cfg.CfgComponent15;
import kuro.core.cfg.CfgComponent9;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gui.GuiComponent12;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.entry.RegistryEntry;

public final class BreachSwapModule extends RegistryComponent4 {
   public final WorldComponent8 ref = new WorldComponent8("Swap Back", "Restore the previous slot after the hit", true);
   public final WorldComponent10 refAlt = new WorldComponent10("Restore Ticks", "Ticks before the slot is restored", 2.0, 1.0, 6.0, 1.0);
   public final WorldComponent10 refNext = new WorldComponent10("Delay", "Milliseconds between swaps", 150.0, 0.0, 500.0, 10.0);
   public int count = -1;
   public long longVal = 0L;
   public long longValAlt = 0L;

   public BreachSwapModule() {
      super("Breach Swap", "Swaps to a Breach mace for the hit", RegistryMode.REF);
      this.apply(this.ref, this.refAlt, this.refNext);
   }

   @Override
   public void update() {
      this.count = -1;
      this.longVal = 0L;
      this.longValAlt = 0L;
   }

   @Override
   public void updateAlt() {
      if (this.count != -1) {
         GuiComponent12.applyAlt(this.count);
         this.count = -1;
      }
   }

   @KuroEvent6
   public void apply(CfgComponent15 arg) {
      if (this.check_36() && this.mc.player != null && arg.getLivingEntity() != null) {
         long longVal2 = System.currentTimeMillis();
         if (longVal2 >= this.longValAlt) {
            ItemStack stack = this.mc.player.getMainHandStack();
            if (stack.isOf(Items.MACE)) {
               if (!matches(stack)) {
                  int num = this.getIntAlt();
                  if (num != -1) {
                     if (this.count == -1) {
                        this.count = GuiComponent12.getInt();
                     }

                     GuiComponent12.applyAlt(num);
                     this.longValAlt = longVal2 + this.refNext.getLong();
                     this.longVal = longVal2 + this.refAlt.getLong() * 50L;
                  }
               }
            }
         }
      }
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (arg.checkNext() && this.ref.getBoolean() && this.count != -1) {
         if (System.currentTimeMillis() >= this.longVal) {
            GuiComponent12.applyAlt(this.count);
            this.count = -1;
         }
      }
   }

   public static boolean matches(ItemStack itemStack) {
      if (itemStack.getEnchantments().isEmpty()) {
         return false;
      }

      for (it.unimi.dsi.fastutil.objects.Object2IntMap.Entry mapEntry : itemStack.getEnchantments().getEnchantmentEntries()) {
         if ((Boolean)((RegistryEntry)mapEntry.getKey()).getKey().map(registryKey -> registryKey.equals(Enchantments.BREACH)).orElse(false)) {
            return true;
         }
      }

      return false;
   }

   public int getIntAlt() {
      for (int num = 0; num < 9; num++) {
         ItemStack stack = this.mc.player.getInventory().getStack(num);
         if (!stack.isEmpty() && stack.isOf(Items.MACE) && matches(stack)) {
            return num;
         }
      }

      return -1;
   }
}
