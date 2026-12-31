package kuro.core.select;

import java.lang.reflect.Field;
import java.util.function.Predicate;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;

public final class SelectComponent {
   public static final MinecraftClient MC = MinecraftClient.getInstance();
   public static final Field FIELD = getField();
   public static final int COUNT = 0;
   public static final int COUNTAlt = 1;
   public static final int COUNTNext = 2;

   public static Field getField() {
      try {
         Field field = PlayerInventory.class.getDeclaredField("selected");
         field.setAccessible(true);
         return field;
      } catch (ReflectiveOperationException reflectiveOperationException) {
         return null;
      }
   }

   public static int getSelected() {
      ClientPlayerEntity player2 = MC.player;
      if (player2 == null) {
         return 0;
      }

      try {
         return player2.getInventory().getSelectedSlot();
      } catch (NoSuchMethodError noSuchMethodError) {
         try {
            return FIELD != null ? FIELD.getInt(player2.getInventory()) : 0;
         } catch (IllegalAccessException illegalAccessException) {
            return 0;
         }
      }
   }

   public static void apply(int i) {
      ClientPlayerEntity player2 = MC.player;
      if (player2 != null && i >= 0 && i <= 8) {
         try {
            player2.getInventory().setSelectedSlot(i);
         } catch (NoSuchMethodError noSuchMethodError) {
            try {
               if (FIELD != null) {
                  FIELD.setInt(player2.getInventory(), i);
               }
            } catch (IllegalAccessException illegalAccessException) {
            }
         }
      }
   }

   public static void applyAlt(int i) {
      apply(i);
      if (MC.getNetworkHandler() != null && i >= 0 && i <= 8) {
         MC.getNetworkHandler().sendPacket(new UpdateSelectedSlotC2SPacket(i));
      }
   }

   public static int computeInt(Predicate<ItemStack> predicate) {
      ClientPlayerEntity player2 = MC.player;
      if (player2 == null) {
         return -1;
      }

      for (int num = 0; num < 9; num++) {
         ItemStack stack = player2.getInventory().getStack(num);
         if (!stack.isEmpty() && predicate.test(stack)) {
            return num;
         }
      }

      return -1;
   }

   public static int computeInt(ItemStack itemStack) {
      ClientPlayerEntity player2 = MC.player;
      if (player2 != null && itemStack != null) {
         for (int num = 0; num < 9; num++) {
            ItemStack stack = player2.getInventory().getStack(num);
            if (!stack.isEmpty() && stack.getItem() == itemStack.getItem()) {
               return num;
            }
         }

         return -1;
      } else {
         return -1;
      }
   }

   public static int computeInt(int i, boolean bl, Predicate<ItemStack> predicate) {
      ClientPlayerEntity player2 = MC.player;
      if (player2 == null) {
         return 0;
      }

      boolean flag = player2.getAbilities().creativeMode;
      byte byteVal = 0;
      ItemStack stack = player2.getOffHandStack();
      if (!stack.isEmpty() && predicate.test(stack)) {
         byteVal += flag && !bl ? 64 : stack.getCount();
      }

      if (i == 0) {
         ItemStack stack2 = player2.getMainHandStack();
         if (!stack2.isEmpty() && predicate.test(stack2)) {
            byteVal += flag && !bl ? 64 : stack2.getCount();
         }
      } else {
         int num = i == 1 ? 9 : 36;

         for (int num2 = 0; num2 < num; num2++) {
            ItemStack stack3 = player2.getInventory().getStack(num2);
            if (!stack3.isEmpty() && predicate.test(stack3)) {
               byteVal += flag && !bl ? 64 : stack3.getCount();
            }
         }
      }

      return byteVal;
   }
}
