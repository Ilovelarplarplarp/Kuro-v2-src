package kuro.module.misc;

import kuro.core.world.WorldComponent8;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.text.TextColor;

public class TeamsModule extends RegistryComponent4 {
   public final WorldComponent8 ref = new WorldComponent8("Scoreboard Team", "Check Minecraft scoreboard team", true);
   public final WorldComponent8 refAlt = new WorldComponent8("Name Color", "Check player name color", true);
   public final WorldComponent8 refNext = new WorldComponent8("Prefix", "Check team prefix in display name", false);
   public final WorldComponent8 refMain = new WorldComponent8("Armor Color", "Check leather armor helmet color", true);

   public TeamsModule() {
      super("Teams", "Stops combat modules from attacking teammates", RegistryMode.REFExtra);
      this.apply(this.ref, this.refAlt, this.refNext, this.refMain);
   }

   public boolean matches(LivingEntity livingEntity) {
      if (!this.check_36() || livingEntity == null || this.mc.player == null) {
         return false;
      }

      if (livingEntity instanceof PlayerEntity player2) {
         if (this.ref.getBoolean() && this.mc.player.isTeammate(player2)) {
            return true;
         }

         if (this.refAlt.getBoolean()) {
            TextColor textColor = this.mc.player.getDisplayName().getStyle().getColor();
            TextColor textColor2 = player2.getDisplayName().getStyle().getColor();
            if (textColor != null && textColor2 != null && textColor.equals(textColor2)) {
               return true;
            }
         }

         if (this.refNext.getBoolean()) {
            String str = this.mc.player.getDisplayName().getString().replaceAll("§[0-9a-fk-or]", "").trim();
            String str2 = player2.getDisplayName().getString().replaceAll("§[0-9a-fk-or]", "").trim();
            String[] strArr = str.split(" ");
            String[] strArr2 = str2.split(" ");
            if (strArr.length > 1 && strArr2.length > 1 && strArr[0].equals(strArr2[0])) {
               return true;
            }
         }

         if (this.refMain.getBoolean()) {
            ItemStack stack = this.mc.player.getEquippedStack(EquipmentSlot.HEAD);
            ItemStack stack2 = player2.getEquippedStack(EquipmentSlot.HEAD);
            if (this.matches(stack) && this.matches(stack2)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public boolean matches(ItemStack itemStack) {
      return !itemStack.isEmpty() && itemStack.getItem().getTranslationKey().contains("leather_helmet");
   }
}
