package kuro.module.combat;

import kuro.core.cfg.CfgComponent15;
import kuro.core.cfg.CfgComponent9;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gl.GlComponent5;
import kuro.render.gui.GuiComponent12;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.Hand;

public final class SwapHitModule extends RegistryComponent4 {
   public final WorldComponent8 ref = new WorldComponent8("Totem Only", "Only swap when holding a totem", false);
   public final WorldComponent8 refAlt = new WorldComponent8("Shield Aware", "Use an axe against a raised shield", true);
   public final WorldComponent10 refNext = new WorldComponent10("Swap Back", "Milliseconds before the slot is restored", 150.0, 50.0, 500.0, 10.0);
   public int count = -1;
   public long longVal = 0L;

   public SwapHitModule() {
      super("Swap Hit", "Swaps to a weapon for the hit, then back", RegistryMode.REF);
      this.apply(this.ref, this.refAlt, this.refNext);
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
   public void apply(CfgComponent15 arg) {
      if (this.check_36() && this.mc.player != null) {
         if (arg.getLivingEntity() instanceof PlayerEntity player2) {
            ItemStack stack = this.mc.player.getMainHandStack();
            if (!matches(stack)) {
               if (!this.ref.getBoolean() || stack.isOf(Items.TOTEM_OF_UNDYING)) {
                  boolean flag = player2.isBlocking();
                  int num = flag && this.refAlt.getBoolean() ? this.getIntAlt() : this.getIntNext();
                  if (num != -1) {
                     if (this.count == -1) {
                        this.count = GuiComponent12.getInt();
                     }

                     GuiComponent12.applyAlt(num);
                     arg.check();
                     this.mc.interactionManager.attackEntity(this.mc.player, player2);
                     GlComponent5.apply(this.mc.player, Hand.MAIN_HAND);
                     this.longVal = System.currentTimeMillis() + this.refNext.getLong();
                  }
               }
            }
         }
      }
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (arg.checkNext() && this.count != -1) {
         if (System.currentTimeMillis() >= this.longVal) {
            GuiComponent12.applyAlt(this.count);
            this.count = -1;
         }
      }
   }

   public static boolean matches(ItemStack itemStack) {
      return itemStack.isIn(ItemTags.SWORDS) || itemStack.isIn(ItemTags.AXES);
   }

   public int getIntNext() {
      for (int num = 0; num < 9; num++) {
         if (this.mc.player.getInventory().getStack(num).isIn(ItemTags.SWORDS)) {
            return num;
         }
      }

      return -1;
   }

   public int getIntAlt() {
      for (int num = 0; num < 9; num++) {
         if (this.mc.player.getInventory().getStack(num).isIn(ItemTags.AXES)) {
            return num;
         }
      }

      return -1;
   }
}
