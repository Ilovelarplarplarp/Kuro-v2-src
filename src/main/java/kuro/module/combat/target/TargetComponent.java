package kuro.module.combat.target;

import kuro.input.InputComponent11;
import kuro.module.combat.KillAuraModule;
import kuro.render.gui.GuiComponent12;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ShieldItem;
import net.minecraft.item.consume.UseAction;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public class TargetComponent {
   public static final MinecraftClient MC = MinecraftClient.getInstance();
   public final KillAuraModule ref;
   public boolean flag = false;
   public int count = 0;

   public TargetComponent(KillAuraModule arg) {
      this.ref = arg;
   }

   public boolean check() {
      return this.flag;
   }

   public void update() {
      this.flag = false;
      this.count = 0;
   }

   public void applyMain(ClientPlayerEntity clientPlayerEntity) {
      KillAuraModule.Mode3 mode3 = this.ref.get_14();
      if (mode3 != KillAuraModule.Mode3.REF && MC.interactionManager != null) {
         switch (mode3) {
            case REFMain:
               if (this.flag) {
                  this.applySub(clientPlayerEntity);
                  this.applyAlt(clientPlayerEntity);
               }
               break;
            case REFCore:
               if (this.count > 0) {
                  this.count--;
                  if (this.count == 0) {
                     this.apply(clientPlayerEntity);
                  }
               }
               break;
            case REFAlt:
            case REFNext:
               if (!this.flag) {
                  this.apply(clientPlayerEntity);
               }
         }
      }
   }

   public void apply(ClientPlayerEntity clientPlayerEntity, boolean bl) {
      KillAuraModule.Mode3 mode3 = this.ref.get_14();
      if (mode3 != KillAuraModule.Mode3.REF && MC.interactionManager != null) {
         switch (mode3) {
            case REFMain:
            case REFAux:
               if (bl) {
                  this.apply(clientPlayerEntity);
               }
               break;
            case REFCore:
               if (bl) {
                  this.count = 2;
                  this.applySub(clientPlayerEntity);
               }
            case REFAlt:
            case REFNext:
            default:
               break;
            case REFSub:
               if (bl) {
                  this.applyNext(clientPlayerEntity);
               }
               break;
            case REFExtra:
               if (bl) {
                  this.applyAlt(clientPlayerEntity);
                  this.apply(clientPlayerEntity);
               }
         }
      }
   }

   public void apply(ClientPlayerEntity clientPlayerEntity) {
      if (this.ref.get_14() != KillAuraModule.Mode3.REF && MC.interactionManager != null) {
         Hand hand = this.computeHand(clientPlayerEntity);
         if (hand != null) {
            if (this.ref.get_14() == KillAuraModule.Mode3.REFNext) {
               float fVal = InputComponent11.getFloatAux();
               float fVal2 = InputComponent11.getFloatSub();
               if (clientPlayerEntity.networkHandler != null) {
                  clientPlayerEntity.networkHandler.sendPacket(new PlayerInteractItemC2SPacket(hand, 0, fVal, fVal2));
               }
            } else {
               MC.interactionManager.interactItem(clientPlayerEntity, hand);
            }

            this.flag = true;
         }
      }
   }

   public void applySub(ClientPlayerEntity clientPlayerEntity) {
      if (MC.interactionManager != null) {
         if (this.flag) {
            if (clientPlayerEntity.isUsingItem()) {
               MC.interactionManager.stopUsingItem(clientPlayerEntity);
            } else if (clientPlayerEntity.networkHandler != null) {
               clientPlayerEntity.networkHandler.sendPacket(new PlayerActionC2SPacket(Action.RELEASE_USE_ITEM, BlockPos.ORIGIN, Direction.DOWN));
            }

            this.flag = false;
         }
      }
   }

   public void applyAlt(ClientPlayerEntity clientPlayerEntity) {
      int num = clientPlayerEntity.getInventory().getSelectedSlot();
      int num2 = (num + 1) % 9;
      GuiComponent12.applyAlt(num2);
      GuiComponent12.applyAlt(num);
   }

   public void applyNext(ClientPlayerEntity clientPlayerEntity) {
      int num = clientPlayerEntity.getInventory().getSelectedSlot();
      int num2 = -1;

      for (int num3 = 0; num3 < 9; num3++) {
         if (num3 != num) {
            num2 = num3;
            break;
         }
      }

      if (num2 != -1) {
         GuiComponent12.applyAlt(num2);
         this.apply(clientPlayerEntity);
         GuiComponent12.applyAlt(num);
      }
   }

   public Hand computeHand(ClientPlayerEntity clientPlayerEntity) {
      for (Hand hand : Hand.values()) {
         ItemStack stack = clientPlayerEntity.getStackInHand(hand);
         if (!stack.isEmpty() && (stack.getItem().getUseAction(stack) == UseAction.BLOCK || stack.getItem() instanceof ShieldItem)) {
            return hand;
         }
      }

      return null;
   }
}
