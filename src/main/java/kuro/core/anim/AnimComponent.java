package kuro.core.anim;

import kuro.core.cfg.CfgComponent11;
import kuro.core.cfg.CfgComponent21;
import kuro.core.cfg.CfgComponent9;
import kuro.core.event.EventComponent2;
import kuro.core.tween.TweenComponent2;
import kuro.core.tween.TweenComponent3;
import kuro.core.util.StrafeFixModule;
import kuro.event.KuroEvent2;
import kuro.event.KuroEvent3;
import kuro.event.KuroEvent6;
import kuro.input.InputComponent12;
import kuro.module.registry.RegistryComponent4;
import kuro.render.gui.GuiComponent18;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;

public final class AnimComponent {
   public static final AnimComponent REF = new AnimComponent();
   public static final MinecraftClient MC = MinecraftClient.getInstance();
   public AnimComponent2 ref;
   public float amount = 0.5F;
   public double value;
   public int count;
   public final TweenComponent2 refAlt = new TweenComponent2();
   public boolean flag;
   public boolean flagAlt;
   public float amountAlt;
   public float amountNext;

   public static AnimComponent get() {
      return REF;
   }

   public AnimComponent2 getAlt() {
      return this.ref;
   }

   public boolean checkMain() {
      return this.ref != null && !this.ref.check_10();
   }

   public boolean check() {
      return false;
   }

   public float getFloat() {
      return this.amount;
   }

   public float getFloatMain() {
      if (this.flag) {
         return this.amountAlt;
      } else {
         return MC.player != null ? MC.player.getYaw() : 0.0F;
      }
   }

   public float getFloatExtra() {
      if (this.flag) {
         return this.amountNext;
      } else {
         return MC.player != null ? MC.player.getPitch() : 0.0F;
      }
   }

   public float getFloatAlt() {
      if (this.flag) {
         return InputComponent12.getFloatSub();
      } else {
         return MC.player != null ? MC.player.lastYaw : 0.0F;
      }
   }

   public float getFloatNext() {
      if (this.flag) {
         return InputComponent12.getFloatNext();
      } else {
         return MC.player != null ? MC.player.lastPitch : 0.0F;
      }
   }

   public boolean checkAlt() {
      return this.flag;
   }

   public void apply(boolean bl) {
      if (bl != this.flag) {
         this.flag = bl;
         if (bl) {
            this.amountAlt = MC.player != null ? MC.player.getYaw() : 0.0F;
            this.amountNext = MC.player != null ? Math.clamp(MC.player.getPitch(), -90.0F, 90.0F) : 0.0F;
            if (this.ref != null) {
               this.updateAlt();
            }
         } else {
            this.updateNext();
         }
      }
   }

   public void applyAlt(float f, float g) {
      this.amountAlt += f * 0.15F;
      this.amountNext = Math.clamp(this.amountNext - g * 0.15F, -90.0F, 90.0F);
      this.updateAlt();
   }

   public void apply(float f, float g) {
      this.amountAlt = f;
      this.amountNext = Math.clamp(g, -90.0F, 90.0F);
      this.updateAlt();
   }

   public void updateAlt() {
      InputComponent12.apply(true);
      InputComponent12.applyAlt(this.amountAlt, this.amountNext);
      this.flagAlt = true;
      StrafeFixModule.apply(StrafeFixModule.Mode.REFNext);
   }

   public void updateNext() {
      if (this.flagAlt) {
         InputComponent12.apply(false);
         this.flagAlt = false;
      }

      StrafeFixModule.updateNext();
   }

   public float getFloatSub() {
      float fVal = this.amount * 0.6F + 0.2F;
      float fVal2 = fVal * fVal * fVal * 8.0F;
      float fVal3 = 0.5F;
      fVal3 = fVal3 * fVal3 * fVal3 * 8.0F;
      return fVal3 / fVal2;
   }

   public BlockHitResult getBlockHitResult() {
      ClientPlayerEntity player2 = MC.player;
      if (player2 != null && MC.world != null) {
         if (!(player2.getCrosshairTarget(1.0F, MC.getCameraEntity()) instanceof BlockHitResult blockHitResult && blockHitResult.getType() == Type.BLOCK)) {
            return null;
         } else {
            return blockHitResult.getPos().distanceTo(player2.getEyePos()) > 3.0 ? null : blockHitResult;
         }
      } else {
         return null;
      }
   }

   public void applyAlt(AnimComponent2 arg) {
      if (this.ref != arg) {
         this.ref = arg;
         if (this.flag && arg != null) {
            if (!this.flagAlt && MC.player != null) {
               this.amountAlt = MC.player.getYaw();
               this.amountNext = Math.clamp(MC.player.getPitch(), -90.0F, 90.0F);
            }

            this.updateAlt();
         }
      }
   }

   public void apply(AnimComponent2 arg) {
      if (this.ref != null && this.ref.equals(arg)) {
         this.ref.apply(false);
         this.ref.applyMain(true);
      }
   }

   public void updateMain() {
      this.apply(this.ref);
   }

   public void apply(RegistryComponent4 arg) {
      if (EventComponent2.REF.matchesMain(arg) && this.ref != null) {
         this.apply(this.ref);
      }

      EventComponent2.REF.matchesAlt(arg);
   }

   public void update() {
      this.value = 0.0;
      this.count = 0;
      this.refAlt.update();
   }

   public boolean checkNext() {
      if (this.ref != null && this.ref.check_10() && !this.ref.checkAlt()) {
         this.ref = null;
      }

      if (this.ref == null) {
         this.update();
         this.updateNext();
         return true;
      } else {
         return false;
      }
   }

   public void apply(double d, ClientPlayerEntity clientPlayerEntity) {
      this.value += d;
      int num = (int)Math.round(this.value);
      boolean flag2 = GuiComponent18.matches(MC);

      for (int num2 = 0; num2 < num; num2++) {
         try {
            this.ref.applyAlt(clientPlayerEntity, flag2);
            this.ref.applyExtra(flag2);
         } catch (RuntimeException err) {
            TweenComponent3.apply("rotation controller update failed", err);
         }

         this.count++;
      }

      this.value -= num;
   }

   @KuroEvent6(get = KuroEvent3.REFSub)
   public void apply(CfgComponent9 arg) {
      if (arg.checkNext()) {
         ClientPlayerEntity player2 = MC.player;
         if (MC.options != null) {
            this.amount = ((Double)MC.options.getMouseSensitivity().getValue()).floatValue();
         }

         if (this.ref == null || player2 == null) {
            this.ref = null;
            this.update();
         } else if (!this.checkNext()) {
            this.refAlt.update();
            double dVal = Math.round(50.0F * this.getFloatSub());
            double dVal2 = Math.max(dVal - this.count, 0.0);
            this.apply(dVal2, player2);
            this.count = 0;
         }
      }
   }

   @KuroEvent6
   public void apply(CfgComponent11 arg) {
      ClientPlayerEntity player2 = MC.player;
      if (this.ref == null || player2 == null) {
         this.ref = null;
         this.update();
      } else if (!this.checkNext()) {
         double dVal = this.refAlt.getDouble();
         this.refAlt.update();
         this.apply(dVal * this.getFloatSub(), player2);
      }
   }

   @KuroEvent6
   public void apply(CfgComponent21 arg) {
      this.ref = null;
      this.update();
      this.updateNext();
   }

   static {
      KuroEvent2.REF.applyAlt(REF);
   }
}
