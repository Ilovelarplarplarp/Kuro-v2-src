package kuro.module.combat;

import java.util.List;
import java.util.Random;
import kuro.core.cfg.CfgComponent16;
import kuro.core.cfg.CfgComponent9;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent12;
import kuro.core.world.WorldComponent7;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.mixin.MinecraftClientAccessor2;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gui.GuiComponent18;
import kuro.render.gui.GuiComponent3;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.hit.HitResult.Type;

public final class AutoClickerModule extends RegistryComponent4 {
   public static final long LONGVAL = 50L;
   public static final long LONGVALAlt = 250L;
   public static final long LONGVALNext = 40L;
   public static final int COUNT = 3;
   public static final int COUNTAlt = 1;
   public static final float AMOUNT = 3.5F;
   public final WorldComponent12 ref = new WorldComponent12("Button", "Which mouse button to click", "Left", List.of("Left", "Right", "Both"));
   public final WorldComponent7 refAlt = new WorldComponent7("CPS", 1.0, 20.0, 6.0, 13.0, 0.5);
   public final WorldComponent12 refNext = new WorldComponent12("Randomization", "Click timing distribution", "Extra", List.of("Normal", "Extra", "Extra+"));
   public final WorldComponent8 refMain = new WorldComponent8("Jitter", "Apply subtle packet-only aim jitter on clicks", false);
   public final WorldComponent8 refSub = new WorldComponent8("Hold To Click", "Only click while holding the mouse button", true);
   public final WorldComponent8 refExtra = new WorldComponent8("Trigger Mode", "Left-click only when aiming at a living entity", false);
   public final WorldComponent8 refCore = new WorldComponent8("Break Blocks", "Pause left-clicking while mining a block", false);
   public final WorldComponent10 refAux = new WorldComponent10("Break Blocks Delay", "Milliseconds to wait after mining stops", 10.0, 0.0, 500.0, 5.0)
      .computeAlt("ms");
   public final WorldComponent8 ref_8 = new WorldComponent8("While Using Item", "Allow clicking while eating, blocking, or drawing a bow", false);
   public final Random random = new Random();
   public final AutoClickerModule.Part ref_9 = new AutoClickerModule.Part();
   public final AutoClickerModule.Part ref_10 = new AutoClickerModule.Part();
   public boolean flag;
   public float amount;
   public float amountAlt;

   public AutoClickerModule() {
      super("AutoClicker", "Humanized left and right clicker with Extra/Extra+ timing", RegistryMode.REF);
      this.refAux.compute(() -> this.checkNext() && this.refCore.getBoolean());
      this.refExtra.compute(this::checkNext);
      this.refCore.compute(this::checkNext);
      this.apply(this.ref, this.refAlt, this.refNext, this.refMain, this.refSub, this.refExtra, this.refCore, this.refAux, this.ref_8);
   }

   @Override
   public void updateAlt() {
      this.updateNext();
      this.ref_9.update();
      this.ref_10.update();
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (this.check_36() && arg.checkNext()) {
         ClientPlayerEntity player2 = this.mc.player;
         if (player2 == null || this.mc.world == null || this.mc.interactionManager == null || GuiComponent18.matches(this.mc) || this.mc.options == null) {
            this.updateNext();
         } else if (!this.mc.isWindowFocused() || this.mc.isPaused()) {
            this.updateNext();
         } else if (player2.isSpectator() || !player2.isAlive() || player2.hasVehicle()) {
            this.updateNext();
         } else if (player2.isUsingItem() && !this.ref_8.getBoolean()) {
            this.updateMain();
         } else {
            long longVal2 = System.currentTimeMillis();
            if (this.checkNext()) {
               this.apply(this.ref_9, false, longVal2);
            } else {
               this.ref_9.updateAlt();
            }

            if (this.check()) {
               this.apply(this.ref_10, true, longVal2);
            } else {
               this.ref_10.updateAlt();
            }
         }
      }
   }

   @KuroEvent6
   public void apply(CfgComponent16 arg) {
      if (this.check_36() && arg.get() == CfgComponent16.Mode.REF && this.flag) {
         arg.apply(arg.getFloat() + this.amount);
         arg.applyAlt(Math.clamp(arg.getFloatAlt() + this.amountAlt, -90.0F, 90.0F));
         this.updateMain();
      }
   }

   public void apply(AutoClickerModule.Part arg, boolean bl, long l) {
      boolean flag2 = !this.refSub.getBoolean() || this.matches(bl);
      if (!flag2) {
         arg.updateAlt();
      } else if (arg.longValAlt == 0L) {
         arg.longValAlt = l;
         arg.longVal = 0L;
      } else if (l - arg.longValAlt >= 50L) {
         if (bl) {
            if (!this.checkMain()) {
               return;
            }
         } else {
            if (this.refExtra.getBoolean() && !(this.mc.targetedEntity instanceof LivingEntity)) {
               return;
            }

            if (this.refCore.getBoolean() && this.checkAlt()) {
               arg.longValNext = l + Math.max(0L, this.refAux.getLong());
            }

            if (l < arg.longValNext) {
               return;
            }
         }

         if (arg.longVal == 0L || l - arg.longVal > 250L) {
            arg.longVal = l;
         }

         int num = bl ? 1 : 3;
         int num2 = this.getIntAlt();
         double dVal = this.refAlt.getDouble();
         double dVal2 = this.refAlt.getDoubleMain();

         for (int num3 = 0; num3 < num && l >= arg.longVal; num3++) {
            this.apply(bl);
            arg.longVal = arg.longVal + Math.max(40L, arg.ref.computeLong(num2, dVal, dVal2));
         }
      }
   }

   public void apply(boolean bl) {
      if (this.refMain.getBoolean()) {
         this.amount = (this.random.nextFloat() * 2.0F - 1.0F) * 3.5F;
         this.amountAlt = (this.random.nextFloat() * 2.0F - 1.0F) * 3.5F * 0.5F;
         this.flag = true;
      }

      if (bl) {
         GuiComponent3.applyMain(this.mc.options.useKey);
      } else {
         if (this.mc.player != null && this.mc.player.isUsingItem() && this.mc.interactionManager != null) {
            this.mc.interactionManager.stopUsingItem(this.mc.player);
         }

         ((MinecraftClientAccessor2)this.mc).setMissTime(0);
         ((MinecraftClientAccessor2)this.mc).invokeStartAttack();
      }
   }

   public boolean checkNext() {
      return this.ref.matches("Left") || this.ref.matches("Both");
   }

   public boolean check() {
      return this.ref.matches("Right") || this.ref.matches("Both");
   }

   public int getIntAlt() {
      if (this.refNext.matches("Normal")) {
         return 0;
      } else {
         return this.refNext.matches("Extra+") ? 2 : 1;
      }
   }

   public boolean matches(boolean bl) {
      KeyBinding keyBinding = bl ? this.mc.options.useKey : this.mc.options.attackKey;
      return keyBinding.isPressed() || GuiComponent3.matches(bl ? 1 : 0);
   }

   public boolean checkMain() {
      return this.mc.crosshairTarget != null && this.mc.crosshairTarget.getType() == Type.BLOCK;
   }

   public boolean checkAlt() {
      return this.matches(false) && this.checkMain();
   }

   public void updateMain() {
      this.flag = false;
      this.amount = 0.0F;
      this.amountAlt = 0.0F;
   }

   public void updateNext() {
      this.ref_9.updateAlt();
      this.ref_10.updateAlt();
      this.updateMain();
   }

   public static final class Part {
      public final CombatComponent2 ref = new CombatComponent2(new Random());
      public long longVal;
      public long longValAlt;
      public long longValNext;

      public void updateAlt() {
         this.longVal = 0L;
         this.longValAlt = 0L;
         this.longValNext = 0L;
      }

      public void update() {
         this.updateAlt();
         this.ref.update();
      }
   }
}
