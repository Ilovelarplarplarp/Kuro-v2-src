package kuro.module.combat;

import kuro.core.cfg.CfgComponent9;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gui.GuiComponent12;
import kuro.render.gui.GuiComponent18;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.potion.Potions;
import net.minecraft.util.Hand;

public final class MacePotModule extends RegistryComponent4 {
   public final WorldComponent8 ref = new WorldComponent8("Speed", "Drink speed when missing", true);
   public final WorldComponent8 refAlt = new WorldComponent8("Strength", "Drink strength when missing", true);
   public final WorldComponent10 refNext = new WorldComponent10("Delay", "Milliseconds between drinks", 400.0, 100.0, 2000.0, 50.0);
   public int count = -1;
   public long longVal = 0L;
   public long longValAlt = 0L;

   public MacePotModule() {
      super("Mace Pot", "Drinks speed or strength before a mace fight", RegistryMode.REF);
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
   public void apply(CfgComponent9 arg) {
      if (arg.checkNext() && this.check_36() && this.mc.player != null) {
         if (!GuiComponent18.matches(this.mc) && !this.mc.player.isUsingItem()) {
            long longVal2 = System.currentTimeMillis();
            if (this.count != -1) {
               if (longVal2 >= this.longVal) {
                  GuiComponent12.applyAlt(this.count);
                  this.count = -1;
               }
            } else if (longVal2 >= this.longValAlt) {
               boolean flag = this.ref.getBoolean() && !this.mc.player.hasStatusEffect(StatusEffects.SPEED);
               boolean flag2 = this.refAlt.getBoolean() && !this.mc.player.hasStatusEffect(StatusEffects.STRENGTH);
               if (flag || flag2) {
                  int num = this.computeInt(flag);
                  if (num != -1) {
                     this.count = GuiComponent12.getInt();
                     GuiComponent12.applyAlt(num);
                     GuiComponent12.applyAlt(Hand.MAIN_HAND);
                     this.longVal = longVal2 + 700L;
                     this.longValAlt = longVal2 + this.refNext.getLong() + 700L;
                  }
               }
            }
         }
      }
   }

   public int computeInt(boolean bl) {
      for (int num = 0; num < 9; num++) {
         ItemStack stack = this.mc.player.getInventory().getStack(num);
         if (!stack.isEmpty() && (stack.isOf(Items.POTION) || stack.isOf(Items.SPLASH_POTION))) {
            PotionContentsComponent potionContentsComponent = (PotionContentsComponent)stack.get(DataComponentTypes.POTION_CONTENTS);
            if (potionContentsComponent != null) {
               boolean flag = potionContentsComponent.matches(Potions.SWIFTNESS) || potionContentsComponent.matches(Potions.LONG_SWIFTNESS) || potionContentsComponent.matches(Potions.STRONG_SWIFTNESS);
               boolean flag2 = potionContentsComponent.matches(Potions.STRENGTH) || potionContentsComponent.matches(Potions.LONG_STRENGTH) || potionContentsComponent.matches(Potions.STRONG_STRENGTH);
               if (bl && flag) {
                  return num;
               }

               if (!bl && flag2) {
                  return num;
               }
            }
         }
      }

      return -1;
   }
}
