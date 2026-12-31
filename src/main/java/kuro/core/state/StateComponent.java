package kuro.core.state;

import kuro.core.util.UtilComponent8;
import kuro.module.misc.MiscComponent;
import kuro.render.gui.GuiComponent12;
import kuro.render.gui.GuiComponent16;
import kuro.render.gui.GuiComponent3;
import kuro.render.gui.GuiComponent7;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

public class StateComponent {
   public static final MinecraftClient MC = MinecraftClient.getInstance();
   public final UtilComponent8 ref;
   public StateComponent.Mode refAlt = StateComponent.Mode.REF;
   public int count = -1;
   public int countAlt = -1;
   public int countNext = -1;
   public boolean flag = false;
   public int countMain = 0;
   public int countSub = 0;

   public StateComponent(UtilComponent8 arg) {
      this.ref = arg;
   }

   public boolean checkAlt() {
      return this.refAlt == StateComponent.Mode.REF;
   }

   public void updateNext() {
      if (this.ref.getExtra().checkAlt() && this.refAlt == StateComponent.Mode.REF) {
         if (!this.checkNext()) {
            this.count = GuiComponent12.getInt();
            this.flag = !MC.player.getOffHandStack().isOf(Items.WIND_CHARGE);
            this.countAlt = GuiComponent16.computeIntNext(itemStack -> itemStack.getItem() == Items.WIND_CHARGE);
            this.countNext = GuiComponent16.computeIntNext(itemStack -> itemStack.getItem() == Items.ENDER_PEARL);
            if (this.checkMain()) {
               MiscComponent.flag = true;
               this.countSub = 1;
               this.apply(StateComponent.Mode.REF_8);
            } else if (this.countNext == -1) {
               this.updateAlt();
            } else if (this.flag && this.countAlt == -1) {
               this.updateAlt();
            } else if (this.flag) {
               MiscComponent.flag = true;
               this.apply(StateComponent.Mode.REFAlt);
            } else {
               MiscComponent.flag = true;
               this.apply(StateComponent.Mode.REFExtra);
            }
         }
      }
   }

   public void updateMain() {
      if (this.refAlt != StateComponent.Mode.REF) {
         this.update();
      }
   }

   public boolean check() {
      if (this.countSub > 0) {
         this.countSub--;
         GuiComponent7.update();
         return true;
      } else {
         return this.refAlt != StateComponent.Mode.REF;
      }
   }

   public void update() {
      if (this.countMain > 10) {
         this.updateAlt();
      } else {
         this.countMain++;
         switch (this.refAlt) {
            case REFAlt:
               GuiComponent12.applyAlt(this.countAlt);
               this.apply(StateComponent.Mode.REFNext);
               break;
            case REFNext:
               if (GuiComponent12.getInt() != this.countAlt) {
                  return;
               }

               this.apply(StateComponent.Mode.REFMain);
               break;
            case REFMain:
               GuiComponent3.apply(MC.options.swapHandsKey);
               this.apply(StateComponent.Mode.REFSub);
               break;
            case REFSub:
               if (!MC.player.getOffHandStack().isOf(Items.WIND_CHARGE)) {
                  return;
               }

               this.apply(StateComponent.Mode.REFExtra);
               break;
            case REFExtra:
               GuiComponent12.applyAlt(this.countNext);
               this.apply(StateComponent.Mode.REFCore);
               break;
            case REFCore:
               if (!MC.player.getMainHandStack().isOf(Items.ENDER_PEARL)) {
                  return;
               }

               this.apply(StateComponent.Mode.REFAux);
               break;
            case REFAux:
               if (this.checkNext()) {
                  this.updateAlt();
                  return;
               }

               this.countSub = 2;
               this.apply(StateComponent.Mode.REF_8);
               break;
            case REF_8:
               if (this.countSub > 0) {
                  return;
               }

               if (!this.flag) {
                  this.updateAlt();
                  return;
               }

               this.apply(StateComponent.Mode.REF_9);
               break;
            case REF_9:
               GuiComponent12.applyAlt(this.countAlt);
               this.apply(StateComponent.Mode.REF_10);
               break;
            case REF_10:
               if (GuiComponent12.getInt() != this.countAlt) {
                  return;
               }

               this.apply(StateComponent.Mode.REF_11);
               break;
            case REF_11:
               GuiComponent3.apply(MC.options.swapHandsKey);
               this.apply(StateComponent.Mode.REF_12);
               break;
            case REF_12:
               if (MC.player.getOffHandStack().isOf(Items.WIND_CHARGE)) {
                  return;
               }

               this.apply(StateComponent.Mode.REF_13);
               break;
            case REF_13:
               if (this.count != -1) {
                  GuiComponent12.applyAlt(this.count);
               }

               this.updateAlt();
         }
      }
   }

   public void apply(StateComponent.Mode arg) {
      this.refAlt = arg;
      this.countMain = 0;
   }

   public boolean checkMain() {
      return MC.player.getMainHandStack().isOf(Items.ENDER_PEARL) && MC.player.getOffHandStack().isOf(Items.WIND_CHARGE);
   }

   public boolean checkNext() {
      return MC.player.getItemCooldownManager().isCoolingDown(new ItemStack(Items.ENDER_PEARL))
         || MC.player.getItemCooldownManager().isCoolingDown(new ItemStack(Items.WIND_CHARGE));
   }

   public void updateAlt() {
      MiscComponent.flag = false;
      this.refAlt = StateComponent.Mode.REF;
      this.countMain = 0;
      this.countSub = 0;
      this.count = -1;
      this.countAlt = -1;
      this.countNext = -1;
      this.flag = false;
   }

   public enum Mode {
      REF,
      REFAlt,
      REFNext,
      REFMain,
      REFSub,
      REFExtra,
      REFCore,
      REFAux,
      REF_8,
      REF_9,
      REF_10,
      REF_11,
      REF_12,
      REF_13;
   }
}
