package kuro.input;

import kuro.core.cfg.CfgComponent2;
import kuro.core.io.IoComponent11;
import kuro.event.KuroEvent2;
import kuro.event.KuroEvent3;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent4;
import kuro.render.gui.GuiComponent18;
import kuro.render.gui.GuiComponent7;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.input.Input;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.MathHelper;

public class InputComponent6 {
   public static final InputComponent6 KK = new InputComponent6();
   public static final MinecraftClient KL = MinecraftClient.getInstance();
   public static final float KM = 0.075F;
   public static final float KN = 0.05F;
   public InputComponent19 KO;
   public float KP;
   public float KQ;
   public float amount = 0.5F;
   public final InputComponent16 KR = new InputComponent16();
   public boolean KS;
   public float KT;
   public float KU;
   public int KV = 0;
   public float KW;
   public float KX;
   public float KY;
   public float KZ;
   public float La;
   public HitResult Lb;
   public Entity Lc;
   public boolean Ld = true;
   public boolean Le;
   public boolean Lf;
   public InputComponent6.Mode Lg = InputComponent6.Mode.Lh;
   public double value;
   public int count;

   public void applyAlt(boolean bl) {
      this.Ld = bl;
   }

   public boolean checkExtra() {
      return this.Ld;
   }

   public float getFloatAlt() {
      return this.amount;
   }

   public InputComponent19 getAlt() {
      return this.KO;
   }

   public boolean checkSub() {
      return this.KO != null && !this.KO.check_11();
   }

   public boolean checkNext() {
      return this.KO instanceof InputComponent14;
   }

   public float getFloat() {
      return this.checkNext() ? this.KP : (KL.player != null ? KL.player.getYaw() : 0.0F);
   }

   public float getFloatMain() {
      return this.checkNext() ? this.KQ : (KL.player != null ? KL.player.getPitch() : 0.0F);
   }

   public static float[] get() {
      if (InputComponent12.check()) {
         return new float[]{InputComponent12.getFloat(), InputComponent12.getFloatAlt()};
      } else if (InputComponent11.checkAlt() || InputComponent11.checkNext()) {
         return new float[]{InputComponent11.getFloatAux(), InputComponent11.getFloatSub()};
      } else {
         return KK.checkSub() ? new float[]{KK.getFloat(), Math.clamp(KK.getFloatMain(), -90.0F, 90.0F)} : null;
      }
   }

   public boolean matches(MinecraftClient minecraftClient) {
      if (minecraftClient != null && minecraftClient.player != null && minecraftClient.world != null) {
         float[] fValArr = get();
         if (fValArr == null) {
            return false;
         }

         ClientPlayerEntity player2 = minecraftClient.player;
         if (this.KV == 0) {
            this.KW = player2.getYaw();
            this.KX = player2.getPitch();
            this.KY = player2.lastYaw;
            this.KZ = player2.lastPitch;
            this.La = player2.headYaw;
            this.Lb = minecraftClient.crosshairTarget;
            this.Lc = minecraftClient.targetedEntity;
         }

         this.KV++;
         float fVal = fValArr[0];
         float fVal2 = Math.clamp(fValArr[1], -90.0F, 90.0F);
         player2.setYaw(fVal);
         player2.setPitch(fVal2);
         player2.lastYaw = fVal;
         player2.lastPitch = fVal2;
         player2.headYaw = fVal;
         if (!GuiComponent7.check()) {
            Object obj = minecraftClient.getCameraEntity() != null ? minecraftClient.getCameraEntity() : player2;
            InputComponent10.apply(true);

            try {
               HitResult hitResult = player2.getCrosshairTarget(1.0F, (Entity)obj);
               minecraftClient.crosshairTarget = hitResult;
               minecraftClient.targetedEntity = hitResult instanceof EntityHitResult entityHitResult ? entityHitResult.getEntity() : null;
            } catch (Throwable err) {
               this.apply(minecraftClient);
               throw err;
            } finally {
               InputComponent10.apply(false);
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public void apply(MinecraftClient minecraftClient) {
      if (this.KV > 0) {
         this.KV--;
         if (this.KV <= 0 && minecraftClient != null && minecraftClient.player != null) {
            ClientPlayerEntity player2 = minecraftClient.player;
            player2.setYaw(this.KW);
            player2.setPitch(this.KX);
            player2.lastYaw = this.KY;
            player2.lastPitch = this.KZ;
            player2.headYaw = this.La;
            minecraftClient.crosshairTarget = this.Lb;
            minecraftClient.targetedEntity = this.Lc;
         }
      }
   }

   public float getFloatNext() {
      float fVal = this.amount * 0.6F + 0.2F;
      float fVal2 = fVal * fVal * fVal * 8.0F;
      return 1.0F / fVal2;
   }

   public void apply(InputComponent19 arg) {
      if (this.KO != arg) {
         if (this.KO instanceof InputComponent14 inputComponent14 && arg instanceof InputComponent14 inputComponent142) {
            inputComponent14.applyExtra(true);
            inputComponent14.applyEx(true);
            inputComponent142.applyExtra(false);
            inputComponent142.apply(inputComponent14.getFloatAlt());
            inputComponent142.applyNext(inputComponent14.getFloat_13());
         }

         if (this.KO == null && arg instanceof InputComponent14 inputComponent143) {
            this.KP = inputComponent143.getFloatAlt();
            this.KQ = inputComponent143.getFloat_13();
         }

         if (this.KO == null && !(arg instanceof InputComponent14) && KL.player != null) {
            arg.JN = KL.player.getYaw();
            arg.JO = KL.player.getPitch();
         }

         this.KO = arg;
      }
   }

   public void applyAlt(InputComponent19 arg) {
      if (this.KO != null && this.KO == arg) {
         if (this.KO instanceof InputComponent14 inputComponent14) {
            inputComponent14.applyExtra(true);
         } else {
            this.KO.apply_11(false);
            this.KO.applyEx(true);
         }
      }
   }

   public void applySub(boolean bl) {
      this.Lg = bl ? InputComponent6.Mode.Li : InputComponent6.Mode.Lh;
   }

   public void update() {
      this.Lg = InputComponent6.Mode.Lj;
   }

   public void apply(boolean bl) {
      this.Le = bl;
   }

   public boolean check() {
      return this.Le;
   }

   public void applyMain(boolean bl) {
      this.Lf = bl;
   }

   public boolean checkAlt() {
      return this.Lf;
   }

   public void apply(RegistryComponent4 arg) {
      if (this.KR.getNext() == arg && this.KO != null) {
         this.applyAlt(this.KO);
      }

      this.KR.matchesSub(arg);
   }

   public void applyAlt(RegistryComponent4 arg) {
      if (arg != null && this.KR.getNext() == arg) {
         this.KO = null;
         this.value = 0.0;
         this.count = 0;
         this.KS = false;
         this.KP = KL.player != null ? KL.player.getYaw() : 0.0F;
         this.KQ = KL.player != null ? KL.player.getPitch() : 0.0F;
      }

      this.KR.matchesSub(arg);
   }

   public boolean checkMain() {
      return this.KO instanceof InputComponent14 inputComponent14 && inputComponent14.check_13() && !inputComponent14.check_11();
   }

   public void applyAlt(ClientPlayerEntity clientPlayerEntity) {
      if (KL.options != null) {
         this.amount = ((Double)KL.options.getMouseSensitivity().getValue()).floatValue();
      }

      if (this.KO == null || clientPlayerEntity == null) {
         this.KO = null;
         this.value = 0.0;
         this.count = 0;
      } else if (this.KO.check_11() && !this.KO.check()) {
         this.KO = null;
         this.value = 0.0;
         this.count = 0;
      } else {
         double dVal = Math.round(50.0F * this.getFloatNext());
         double dVal2 = Math.max(dVal - this.count, 0.0);
         this.apply(dVal2, clientPlayerEntity);
         this.count = 0;
         if (this.checkNext()) {
            InputComponent14 inputComponent14 = (InputComponent14)this.KO;
            this.KP = inputComponent14.getFloatAlt();
            this.KQ = Math.clamp(inputComponent14.getFloat_13(), -90.0F, 90.0F);
         } else {
            this.KP = this.KO.JN;
            this.KQ = Math.clamp(this.KO.JO, -90.0F, 90.0F);
         }

         this.applyNext(true);
      }
   }

   public void apply(ClientPlayerEntity clientPlayerEntity) {
      if (!this.Lf && !IoComponent11.checkNext()) {
         this.applyNext(false);
      } else {
         this.KS = false;
      }
   }

   public void applyMain(ClientPlayerEntity clientPlayerEntity) {
      if (!this.Lf && !IoComponent11.checkNext()) {
         this.applyNext(false);
      } else {
         this.KS = false;
      }
   }

   public void updateNext() {
      if (this.checkNext()) {
         InputComponent14 inputComponent14 = (InputComponent14)this.KO;
         this.KP = inputComponent14.getFloatAlt();
         this.KQ = Math.clamp(inputComponent14.getFloat_13(), -90.0F, 90.0F);
      } else if (this.KO != null) {
         this.KP = this.KO.JN;
         this.KQ = Math.clamp(this.KO.JO, -90.0F, 90.0F);
      }
   }

   public void apply(int i) {
      if (this.KO != null && KL.player != null) {
         boolean flag = GuiComponent18.matches(KL);

         for (int num = 0; num < i; num++) {
            this.KO.apply(KL.player, flag);
            this.KO.applyExt(flag);
         }

         this.updateNext();
         this.applyNext(true);
      }
   }

   public void apply(float f, float g) {
      if (this.KO instanceof InputComponent14 inputComponent14) {
         inputComponent14.apply(f);
         inputComponent14.applyNext(Math.clamp(g, -90.0F, 90.0F));
         this.updateNext();
         this.applyNext(true);
      }
   }

   public void apply(double d, ClientPlayerEntity clientPlayerEntity) {
      this.value += d;
      int num = (int)Math.round(this.value);
      boolean flag = GuiComponent18.matches(KL);

      for (int num2 = 0; num2 < num; num2++) {
         try {
            this.KO.apply(clientPlayerEntity, flag);
            this.KO.applyExt(flag);
         } catch (Exception err) {
         }

         this.count++;
      }

      this.value -= num;
   }

   public void applyNext(boolean bl) {
      ClientPlayerEntity player2 = KL.player;
      if (player2 == null) {
         this.KS = false;
      } else {
         if (bl) {
            this.KT = player2.getYaw();
            this.KU = player2.getPitch();
            player2.setYaw(this.KP);
            player2.headYaw = this.KP;
            player2.setPitch(this.KQ);
            this.KS = true;
         } else if (this.KS && !IoComponent11.checkNext()) {
            player2.setYaw(this.KT);
            player2.headYaw = this.KT;
            player2.setPitch(this.KU);
            this.KS = false;
         }
      }
   }

   public void applyNext(ClientPlayerEntity clientPlayerEntity) {
      if (clientPlayerEntity != null && clientPlayerEntity.input instanceof Input input2) {
         if (this.Ld) {
            float[] fValArr = get();
            if (fValArr != null) {
               float fVal = InputComponent17.checkAlt() ? InputComponent17.getFloatAlt() : fValArr[0];
               if (!(Math.abs(MathHelper.wrapDegrees(fVal - clientPlayerEntity.getYaw())) < 0.05F)) {
                  if (!IoComponent11.checkMain()) {
                     PlayerInput playerInput2 = input2.playerInput;
                     if (playerInput2 != null && (playerInput2.forward() || playerInput2.backward() || playerInput2.left() || playerInput2.right())) {
                        float fVal2 = clientPlayerEntity.getYaw();
                        if (this.checkNext()) {
                           fVal2 = ((InputComponent14)this.KO).getFloatExtra();
                        }

                        float fVal3 = this.computeFloat(fVal2, playerInput2.forward(), playerInput2.left(), playerInput2.right(), playerInput2.backward());
                        float fVal4 = MathHelper.wrapDegrees(MathHelper.wrapDegrees(fVal) - fVal3);
                        float fVal5 = fVal4 * (float) (Math.PI / 180.0);
                        float fVal6 = (float)Math.cos(fVal5);
                        float fVal7 = (float)Math.sin(fVal5);
                        boolean flag = fVal6 >= 0.075F;
                        boolean flag2 = fVal7 >= 0.075F;
                        boolean flag3 = fVal7 <= -0.075F;
                        boolean flag4 = fVal6 <= -0.075F;
                        if (this.Lg == InputComponent6.Mode.Li) {
                           flag = true;
                           flag4 = false;
                        } else if (this.Lg == InputComponent6.Mode.Lj) {
                           flag = false;
                           flag4 = false;
                        }

                        if (this.Le) {
                           boolean flag5 = flag2;
                           flag2 = flag3;
                           flag3 = flag5;
                        }

                        input2.playerInput = new PlayerInput(flag, flag4, flag2, flag3, playerInput2.jump(), playerInput2.sneak(), playerInput2.sprint());
                     }
                  }
               }
            }
         }
      }
   }

   public float computeFloat(float f, boolean bl, boolean bl2, boolean bl3, boolean bl4) {
      float fVal = f;
      if (bl && bl2) {
         fVal -= 45.0F;
      } else if (bl4 && bl2) {
         fVal -= 135.0F;
      } else if (bl2) {
         fVal -= 90.0F;
      } else if (bl && bl3) {
         fVal += 45.0F;
      } else if (bl4 && bl3) {
         fVal += 135.0F;
      } else if (bl3) {
         fVal += 90.0F;
      } else if (bl4) {
         fVal += 180.0F;
      }

      return fVal;
   }

   public void updateAlt() {
      ClientPlayerEntity player2 = KL.player;
      if (player2 != null && this.checkNext()) {
         float fVal = player2.getYaw();
         float fVal2 = player2.getPitch();
         float fVal3 = player2.lastYaw;
         float fVal4 = player2.lastPitch;
         float fVal5 = player2.headYaw;
         player2.setYaw(this.KP);
         player2.headYaw = this.KP;
         player2.setPitch(this.KQ);
         player2.lastYaw = this.KP;
         player2.lastPitch = this.KQ;

         HitResult hitResult;
         try {
            hitResult = player2.getCrosshairTarget(1.0F, KL.getCameraEntity());
         } finally {
            player2.setYaw(fVal);
            player2.headYaw = fVal5;
            player2.setPitch(fVal2);
            player2.lastYaw = fVal3;
            player2.lastPitch = fVal4;
         }

         KL.crosshairTarget = hitResult;
         KL.targetedEntity = hitResult instanceof EntityHitResult entityHitResult ? entityHitResult.getEntity() : null;
      }
   }

   public Entity getEntity() {
      return this.getHitResult() instanceof EntityHitResult entityHitResult ? entityHitResult.getEntity() : null;
   }

   public HitResult getHitResult() {
      ClientPlayerEntity player2 = KL.player;
      if (player2 == null || KL.world == null) {
         return null;
      }

      if (!this.checkNext()) {
         return player2.getCrosshairTarget(1.0F, KL.getCameraEntity());
      }

      float fVal = player2.getYaw();
      float fVal2 = player2.getPitch();
      float fVal3 = player2.lastYaw;
      float fVal4 = player2.lastPitch;
      float fVal5 = player2.headYaw;
      player2.setYaw(this.KP);
      player2.headYaw = this.KP;
      player2.setPitch(this.KQ);
      player2.lastYaw = this.KP;
      player2.lastPitch = this.KQ;

      try {
         return player2.getCrosshairTarget(1.0F, KL.getCameraEntity());
      } finally {
         player2.setYaw(fVal);
         player2.headYaw = fVal5;
         player2.setPitch(fVal2);
         player2.lastYaw = fVal3;
         player2.lastPitch = fVal4;
      }
   }

   @KuroEvent6(get = KuroEvent3.REF)
   public void apply(CfgComponent2 arg) {
      if (arg.checkAlt() && !arg.checkSub() && this.checkNext()) {
         if (arg.getPacket() instanceof PlayerPositionLookS2CPacket) {
            ((InputComponent14)this.KO).applyEx(true);
         }
      }
   }

   static {
      KuroEvent2.REF.applyAlt(KK);
   }

   public enum Mode {
      Lh,
      Li,
      Lj;
   }
}
