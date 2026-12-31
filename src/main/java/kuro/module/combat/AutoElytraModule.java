package kuro.module.combat;

import kuro.core.cfg.CfgComponent9;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gui.GuiComponent12;
import kuro.render.gui.GuiComponent18;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;

public final class AutoElytraModule extends RegistryComponent4 {
   public final WorldComponent8 ref = new WorldComponent8("Auto Glide", "Start gliding when airborne with an elytra equipped", true);
   public final WorldComponent8 refAlt = new WorldComponent8("Auto Firework", "Fire a rocket when forward speed drops", true);
   public final WorldComponent10 refNext = new WorldComponent10("Min Speed", "Horizontal speed below which a rocket is fired", 0.9, 0.2, 2.0, 0.05);
   public final WorldComponent10 refMain = new WorldComponent10("Cooldown", "Milliseconds between rockets", 1200.0, 200.0, 5000.0, 50.0);
   public long longVal = 0L;

   public AutoElytraModule() {
      super("Auto Elytra", "Glides and boosts without manual input", RegistryMode.REF);
      this.apply(this.ref, this.refAlt, this.refNext, this.refMain);
   }

   @Override
   public void update() {
      this.longVal = 0L;
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (arg.checkNext() && this.check_36() && this.mc.player != null) {
         if (!GuiComponent18.matches(this.mc)) {
            boolean flag = this.mc.player.getEquippedStack(EquipmentSlot.CHEST).isOf(Items.ELYTRA);
            if (this.ref.getBoolean()
               && flag
               && !this.mc.player.isOnGround()
               && !this.mc.player.isGliding()
               && !this.mc.player.isTouchingWater()
               && !this.mc.player.isClimbing()) {
               this.mc.options.jumpKey.setPressed(true);
            } else if (this.refAlt.getBoolean() && this.mc.player.isGliding()) {
               long longVal2 = System.currentTimeMillis();
               if (longVal2 >= this.longVal) {
                  double dVal = Math.hypot(this.mc.player.getVelocity().x, this.mc.player.getVelocity().z);
                  if (!(dVal > this.refNext.getDoubleMain())) {
                     int num = this.getIntAlt();
                     if (num != -1) {
                        int num2 = GuiComponent12.getInt();
                        GuiComponent12.applyAlt(num);
                        GuiComponent12.applyAlt(Hand.MAIN_HAND);
                        GuiComponent12.applyAlt(num2);
                        this.longVal = longVal2 + this.refMain.getLong();
                     }
                  }
               }
            }
         }
      }
   }

   public int getIntAlt() {
      for (int num = 0; num < 9; num++) {
         ItemStack stack = this.mc.player.getInventory().getStack(num);
         if (!stack.isEmpty() && stack.isOf(Items.FIREWORK_ROCKET)) {
            return num;
         }
      }

      return -1;
   }
}
