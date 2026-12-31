package kuro.module.combat;

import kuro.core.cfg.CfgComponent9;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gui.GuiComponent12;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

public final class PredictDoubleHandModule extends RegistryComponent4 {
   public final WorldComponent10 ref = new WorldComponent10("Health", "Health (incl. absorption) that arms the swap", 12.0, 2.0, 20.0, 0.5);
   public final WorldComponent10 refAlt = new WorldComponent10("Range", "How close an enemy must be", 10.0, 2.0, 20.0, 0.5);
   public final WorldComponent8 refNext = new WorldComponent8("On Pearl", "Also swap to a totem when throwing a pearl", true);
   public final WorldComponent10 refMain = new WorldComponent10("Swap Back", "Milliseconds before restoring your slot", 400.0, 100.0, 2000.0, 50.0);
   public int count = -1;
   public long longVal = 0L;

   public PredictDoubleHandModule() {
      super("Predict Double Hand", "Holds a totem when a lethal hit is likely", RegistryMode.REF);
      this.apply(this.ref, this.refAlt, this.refNext, this.refMain);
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
   public void apply(CfgComponent9 arg) {
      if (arg.checkNext() && this.check_36() && this.mc.player != null && this.mc.world != null) {
         long longVal2 = System.currentTimeMillis();
         if (this.count != -1) {
            if (longVal2 >= this.longVal) {
               GuiComponent12.applyAlt(this.count);
               this.count = -1;
            }
         } else if (!this.mc.player.getMainHandStack().isOf(Items.TOTEM_OF_UNDYING)) {
            if (!this.mc.player.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING)) {
               float fVal = this.mc.player.getHealth() + this.mc.player.getAbsorptionAmount();
               boolean flag = this.refNext.getBoolean() && this.mc.player.getMainHandStack().isOf(Items.ENDER_PEARL);
               if (!(fVal > this.ref.getDoubleMain()) || flag) {
                  if (flag || this.getPlayerEntity() != null) {
                     int num = this.getIntAlt();
                     if (num != -1) {
                        this.count = GuiComponent12.getInt();
                        GuiComponent12.applyAlt(num);
                        this.longVal = longVal2 + this.refMain.getLong();
                     }
                  }
               }
            }
         }
      }
   }

   public PlayerEntity getPlayerEntity() {
      double dVal = this.refAlt.getDoubleMain() * this.refAlt.getDoubleMain();

      for (PlayerEntity player2 : this.mc.world.getPlayers()) {
         if (player2 != this.mc.player && player2.isAlive() && player2.squaredDistanceTo(this.mc.player) <= dVal) {
            return player2;
         }
      }

      return null;
   }

   public int getIntAlt() {
      for (int num = 0; num < 9; num++) {
         ItemStack stack = this.mc.player.getInventory().getStack(num);
         if (!stack.isEmpty() && stack.isOf(Items.TOTEM_OF_UNDYING)) {
            return num;
         }
      }

      return -1;
   }
}
