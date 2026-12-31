package kuro.module.combat.crystal;

import net.minecraft.client.MinecraftClient;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.RegistryKey;

public final class CrystalComponent {
   public static final MinecraftClient MC = MinecraftClient.getInstance();

   public static int computeInt(ItemStack itemStack) {
      return computeInt(itemStack, Enchantments.KNOCKBACK);
   }

   public static int computeInt(ItemStack itemStack, RegistryKey<Enchantment> registryKey) {
      return MC.world != null && itemStack != null && !itemStack.isEmpty()
         ? MC.world.getRegistryManager().getOptionalEntry(registryKey).map(reference -> EnchantmentHelper.getLevel(reference, itemStack)).orElse(0)
         : 0;
   }
}
