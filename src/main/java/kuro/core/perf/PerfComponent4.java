package kuro.core.perf;

import java.util.Set;
import kuro.core.err.ErrComponent;
import kuro.core.err.ErrComponent3;
import kuro.render.gui.GuiComponent18;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.HitResult.Type;

public final class PerfComponent4 {
   public static final Set<Item> SET = Set.of(
      Items.ROTTEN_FLESH, Items.SPIDER_EYE, Items.POISONOUS_POTATO, Items.PUFFERFISH, Items.CHORUS_FRUIT, Items.SUSPICIOUS_STEW, Items.CHICKEN
   );
   public static final int COUNT = 80;
   public static PerfComponent4 ref;
   public final ErrComponent refAlt;
   public boolean flag;
   public int count;
   public int countAlt = -1;
   public Hand hand;

   public PerfComponent4(ErrComponent arg) {
      this.refAlt = arg;
      ref = this;
   }

   public static boolean checkAlt() {
      PerfComponent4 perfComponent4 = ref;
      return perfComponent4 != null && perfComponent4.refAlt.ref.flag && !PerfComponent5.checkAlt();
   }

   public static boolean check() {
      PerfComponent4 perfComponent4 = ref;
      if (perfComponent4 != null && perfComponent4.refAlt.ref.flagMain && !perfComponent4.flag && !PerfComponent5.checkAlt()) {
         MinecraftClient minecraftClient2 = MinecraftClient.getInstance();
         return minecraftClient2.player != null
               && GuiComponent18.computeScreen(minecraftClient2) == null
               && minecraftClient2.crosshairTarget != null
               && minecraftClient2.crosshairTarget.getType() == Type.BLOCK
            ? !perfComponent4.matches(minecraftClient2.player.getMainHandStack())
            : false;
      } else {
         return false;
      }
   }

   public boolean checkNext() {
      return this.flag;
   }

   public boolean matches(MinecraftClient minecraftClient) {
      if (this.flag) {
         return true;
      } else {
         ClientPlayerEntity player2 = minecraftClient.player;
         if (player2 != null && minecraftClient.interactionManager != null && !player2.isUsingItem()) {
            this.apply(minecraftClient, player2, this.refAlt.ref);
            return this.flag;
         } else {
            return false;
         }
      }
   }

   public void apply(MinecraftClient minecraftClient) {
      ClientPlayerEntity player2 = minecraftClient.player;
      if (player2 != null && minecraftClient.interactionManager != null) {
         ErrComponent3 errComponent3 = this.refAlt.ref;
         if (this.flag) {
            this.applyAlt(minecraftClient, player2, errComponent3);
         } else if (errComponent3.flagAlt
            && GuiComponent18.computeScreen(minecraftClient) == null
            && !player2.isUsingItem()
            && !player2.getAbilities().invulnerable
            && player2.getHungerManager().getFoodLevel() <= errComponent3.count
            && !minecraftClient.options.useKey.isPressed()
            && !minecraftClient.options.attackKey.isPressed()) {
            this.apply(minecraftClient, player2, errComponent3);
         }
      } else {
         this.apply(minecraftClient, false);
      }
   }

   public void apply(MinecraftClient minecraftClient, ClientPlayerEntity clientPlayerEntity, ErrComponent3 arg) {
      PlayerInventory playerInventory = clientPlayerEntity.getInventory();
      int num = -1;
      int num2 = 0;
      Hand hand2 = Hand.MAIN_HAND;
      if (matches(clientPlayerEntity.getOffHandStack(), arg)) {
         hand2 = Hand.OFF_HAND;
      } else {
         for (int num3 = 0; num3 < PlayerInventory.getHotbarSize(); num3++) {
            ItemStack stack = playerInventory.getStack(num3);
            if (matches(stack, arg)) {
               int num4 = ((FoodComponent)stack.get(DataComponentTypes.FOOD)).nutrition();
               if (num4 > num2) {
                  num = num3;
                  num2 = num4;
               }
            }
         }

         if (num < 0) {
            return;
         }
      }

      this.countAlt = playerInventory.getSelectedSlot();
      if (hand2 == Hand.MAIN_HAND) {
         playerInventory.setSelectedSlot(num);
      }

      this.hand = hand2;
      this.flag = true;
      this.count = 0;
      minecraftClient.interactionManager.interactItem(clientPlayerEntity, hand2);
      minecraftClient.options.useKey.setPressed(true);
   }

   public void applyAlt(MinecraftClient minecraftClient, ClientPlayerEntity clientPlayerEntity, ErrComponent3 arg) {
      this.count++;
      boolean flag2 = matches(clientPlayerEntity.getStackInHand(this.hand), arg) || clientPlayerEntity.isUsingItem();
      if ((clientPlayerEntity.isUsingItem() || this.count <= 2) && flag2 && GuiComponent18.computeScreen(minecraftClient) == null && this.count <= 80) {
         minecraftClient.options.useKey.setPressed(true);
      } else {
         this.apply(minecraftClient, arg.flagNext);
      }
   }

   public void apply(MinecraftClient minecraftClient, boolean bl) {
      if (this.flag) {
         this.flag = false;
         minecraftClient.options.useKey.setPressed(false);
         if (bl && minecraftClient.player != null && this.countAlt >= 0 && this.hand == Hand.MAIN_HAND) {
            minecraftClient.player.getInventory().setSelectedSlot(this.countAlt);
         }

         this.countAlt = -1;
      }
   }

   public static boolean matches(ItemStack itemStack, ErrComponent3 arg) {
      FoodComponent foodComponent = (FoodComponent)itemStack.get(DataComponentTypes.FOOD);
      return foodComponent != null && !SET.contains(itemStack.getItem());
   }

   public boolean matches(ItemStack itemStack) {
      ErrComponent3 errComponent3 = this.refAlt.ref;
      return errComponent3.flagSub && itemStack.isDamageable() && itemStack.getMaxDamage() - itemStack.getDamage() <= errComponent3.countAlt;
   }

   public void applyAlt(MinecraftClient minecraftClient) {
      this.apply(minecraftClient, false);
   }
}
