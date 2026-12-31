package kuro.core.util;

import java.util.Optional;
import kuro.core.cfg.CfgComponent9;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.math.BlockPos;

public class UtilComponent6 extends RegistryComponent4 {
   public final WorldComponent10 ref = new WorldComponent10(
         "Min Charge", "Minimum ticks to charge Riptide before auto-release (vanilla is 10)", 10.0, 10.0, 30.0, 1.0
      )
      .computeAlt(" t");
   public final WorldComponent8 refAlt = new WorldComponent8("Include Water", "Also auto-release when entering water (not just rain)", true);
   public final WorldComponent8 refNext = new WorldComponent8(
      "Only After Dry", "Only auto-release if you were holding a charged Riptide outside rain/water first", true
   );
   public boolean flag = false;

   public UtilComponent6() {
      super("TridentHelper", "Auto-releases a charged Riptide trident as soon as you enter rain or water", RegistryMode.REFNext);
      this.apply(this.ref, this.refAlt, this.refNext);
   }

   @Override
   public void update() {
      this.flag = false;
   }

   @Override
   public void updateAlt() {
      this.flag = false;
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (this.mc.player == null || this.mc.world == null || this.mc.interactionManager == null) {
         this.flag = false;
      } else if (!this.mc.player.isUsingItem()) {
         this.flag = false;
      } else {
         ItemStack stack = this.mc.player.getActiveItem();
         if (stack.isOf(Items.TRIDENT) && this.matches(stack)) {
            int num = this.ref.getDoubleMain().intValue();
            int num2 = this.mc.player.getItemUseTime();
            boolean flag2 = this.check();
            if (!flag2) {
               if (num2 >= num) {
                  this.flag = true;
               }
            } else {
               if (num2 >= num && (!this.refNext.getBoolean() || this.flag)) {
                  this.mc.interactionManager.stopUsingItem(this.mc.player);
                  this.flag = false;
               }
            }
         } else {
            this.flag = false;
         }
      }
   }

   public boolean check() {
      if (this.refAlt.getBoolean()) {
         return this.mc.player.isTouchingWaterOrRain();
      }

      BlockPos blockPos = this.mc.player.getBlockPos();
      BlockPos blockPos2 = BlockPos.ofFloored(this.mc.player.getX(), this.mc.player.getBoundingBox().maxY, this.mc.player.getZ());
      return this.mc.world.hasRain(blockPos) || this.mc.world.hasRain(blockPos2);
   }

   public boolean matches(ItemStack itemStack) {
      Optional opt = this.mc.world.getRegistryManager().getOptionalEntry(Enchantments.RIPTIDE);
      return opt.isPresent() && EnchantmentHelper.getLevel((RegistryEntry)opt.get(), itemStack) > 0;
   }
}
