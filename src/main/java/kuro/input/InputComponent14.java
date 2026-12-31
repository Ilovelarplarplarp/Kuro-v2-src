package kuro.input;

import java.util.Random;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class InputComponent14 extends InputComponent18 implements InputApi {
   public static final InputComponent5 Iv = new InputComponent5(0.0F, 0.0F);
   public Vec3d vec3d;
   public InputComponent5 Iw;
   public float Ix;
   public boolean Iy;
   public boolean Iz = true;
   public float IA;
   public float IB;
   public ClientPlayerEntity IC;
   public Float ID;
   public float IE;
   public float amount;
   public float IG;
   public float IH;
   public float II;
   public float IJ;
   public long IK;
   public final Random IL = new Random();

   public InputComponent14(float f, float g) {
      super(f, g);
      ClientPlayerEntity player2 = MinecraftClient.getInstance().player;
      this.IA = player2 != null ? player2.getYaw() : f;
      this.IB = player2 != null ? player2.getPitch() : g;
      this.IC = player2;
   }

   public InputComponent14() {
      this(InputComponent6.KK.getFloat(), InputComponent6.KK.getFloatMain());
   }

   public InputComponent14(Vec3d vec3d) {
      this(0.0F, 0.0F);
      this.apply(vec3d);
   }

   public float getFloatExtra() {
      ClientPlayerEntity player2 = this.IC != null ? this.IC : MinecraftClient.getInstance().player;
      return this.ID != null ? this.ID : (player2 != null ? player2.getYaw() : 0.0F);
   }

   public float getFloat_12() {
      return this.Ix;
   }

   public void applyMain(float f) {
      this.Ix = f;
   }

   public boolean check_13() {
      return this.Iy;
   }

   public boolean check_12() {
      return this.Iz;
   }

   public void applyAlt(boolean bl) {
      this.Iz = bl;
   }

   public void applyAlt(ClientPlayerEntity clientPlayerEntity) {
      this.IC = clientPlayerEntity;
   }

   public void apply(Float float_) {
      this.ID = float_;
   }

   @Override
   public float getFloatMain() {
      return this.IA;
   }

   @Override
   public float getFloatCore() {
      return this.IB;
   }

   public void apply(float f) {
      this.IA = f;
   }

   public void applyNext(float f) {
      this.IB = f;
   }

   @Override
   public Vec3d getVec3d() {
      return this.vec3d;
   }

   @Override
   public void apply(Vec3d vec3d) {
      this.Iw = null;
      this.vec3d = vec3d;
      this.applyEx(false);
   }

   @Override
   public void apply(float f, float g) {
      this.vec3d = null;
      super.apply(f, g);
   }

   public InputComponent5 compute(Vec3d vec3d) {
      ClientPlayerEntity player2 = this.IC != null ? this.IC : MinecraftClient.getInstance().player;
      return player2 == null ? new InputComponent5(0.0F, 0.0F) : InputComponent13.computeAlt(player2.getEyePos(), vec3d, this.getFloatMain(), false);
   }

   public void update() {
      if (this.Iy) {
         this.apply(Iv);
      } else {
         InputComponent5 inputComponent5 = null;
         if (this.vec3d != null) {
            inputComponent5 = this.compute(this.vec3d);
         } else if (this.Iw != null) {
            inputComponent5 = this.Iw;
         }

         if (inputComponent5 != null) {
            if (this.Ix != 0.0F) {
               this.apply(inputComponent5.getFloatMain() + this.Ix, inputComponent5.getFloatNext());
            } else {
               this.apply(inputComponent5);
            }
         }
      }
   }

   public void applyAlt(ClientPlayerEntity clientPlayerEntity, boolean bl) {
      if (clientPlayerEntity != null && !bl) {
         this.update();
         boolean flag = this.checkAlt();
         boolean flag2 = this.checkSub();
         boolean flag3 = flag && flag2 && Math.abs(this.amountSub) < 1.0F && Math.abs(this.amountExtra) < 1.0F;
         if (!this.Iy && flag3 && !this.checkNext()) {
            this.applyExtra(true);
         } else {
            this.applyEx(flag3);
         }
      }
   }

   public void applyNext(float f, float g) {
      this.IA += f * 0.15F;
      this.IB = Math.clamp(this.IB - g * 0.15F, -90.0F, 90.0F);
      this.JN = this.IA;
      this.JO = this.IB;
   }

   public float getFloatAlt() {
      ClientPlayerEntity player2 = this.IC != null ? this.IC : MinecraftClient.getInstance().player;
      return this.Iy ? (player2 != null ? player2.getYaw() : 0.0F) + this.IA : this.IA;
   }

   public float getFloat_13() {
      ClientPlayerEntity player2 = this.IC != null ? this.IC : MinecraftClient.getInstance().player;
      float fVal = this.Iy ? (player2 != null ? player2.getPitch() : 0.0F) + this.IB : this.IB;
      return Math.clamp(fVal, -90.0F, 90.0F);
   }

   public boolean checkNext() {
      return !this.Iy;
   }

   public void applyExtra(boolean bl) {
      if (this.Iy != bl) {
         ClientPlayerEntity player2 = this.IC != null ? this.IC : MinecraftClient.getInstance().player;
         if (player2 != null) {
            if (!bl) {
               this.IA = this.IA + player2.getYaw();
               this.IB = Math.clamp(this.IB + player2.getPitch(), -90.0F, 90.0F);
            } else {
               this.ID = null;
               float fVal = player2.getYaw() - this.IA;
               float fVal2 = player2.getPitch() - this.IB;
               float fVal3 = 0.0F;

               while (fVal + fVal3 > 180.0F) {
                  fVal3 -= 360.0F;
               }

               while (fVal + fVal3 < -180.0F) {
                  fVal3 += 360.0F;
               }

               if (fVal3 != 0.0F) {
                  player2.setYaw(player2.getYaw() + fVal3);
                  player2.headYaw += fVal3;
                  player2.lastYaw += fVal3;
                  player2.bodyYaw += fVal3;
               }

               this.IA = MathHelper.wrapDegrees(-fVal);
               this.IB = Math.clamp(-fVal2, -90.0F, 90.0F);
            }
         }

         this.applyEx(false);
      }

      this.Iy = bl;
   }

   public void updateSub() {
      if (this.Iy && this.IC == null) {
         ClientPlayerEntity player2 = MinecraftClient.getInstance().player;
         if (player2 == null) {
            return;
         }

         float fVal = player2.getYaw() - this.amountNext;
         float fVal2 = player2.getPitch() - this.amountMain;
         float fVal3 = Math.abs(this.IA - fVal);
         if (fVal3 < Math.abs(this.IA)) {
            this.IA -= fVal;
         }

         float fVal4 = Math.abs(this.IB - fVal2);
         if (fVal4 < Math.abs(this.IB)) {
            this.IB -= fVal2;
         }
      }
   }

   public void updateExtra() {
      long longVal = System.currentTimeMillis();
      if (longVal - this.IK > 200 + this.IL.nextInt(300)) {
         this.IK = longVal;
         this.IG = 0.05F + this.IL.nextFloat() * 0.15F;
         this.IH = 0.04F + this.IL.nextFloat() * 0.12F;
         this.II = 0.15F + this.IL.nextFloat() * 0.25F;
         this.IJ = 0.1F + this.IL.nextFloat() * 0.2F;
      }

      this.IE = this.IE + this.IG;
      this.amount = this.amount + this.IH;
      if (this.IE > (float) (Math.PI * 2)) {
         this.IE -= (float) (Math.PI * 2);
      }

      if (this.amount > (float) (Math.PI * 2)) {
         this.amount -= (float) (Math.PI * 2);
      }
   }

   public void applyAlt(float f) {
      this.updateExtra();
      this.IA = this.IA + this.getFloat_10() * f;
      this.IB = Math.clamp(this.IB + this.getFloat_11() * f, -90.0F, 90.0F);
   }

   public float getFloat_10() {
      float fVal = (float)(Math.sin(this.IE) * this.II);
      float fVal2 = (float)(Math.sin(this.IE * 2.7F + 1.3F) * this.II * 0.3);
      return fVal + fVal2;
   }

   public float getFloat_11() {
      float fVal = (float)(Math.sin(this.amount) * this.IJ);
      float fVal2 = (float)(Math.sin(this.amount * 3.1F + 0.7F) * this.IJ * 0.25);
      return fVal + fVal2;
   }

   public void apply(InputComponent14 arg) {
      this.IA = arg.IA;
      this.IB = arg.IB;
      this.amount = arg.amount;
      this.amountAlt = arg.amountAlt;
      this.amountSub = arg.amountSub;
      this.amountExtra = arg.amountExtra;
      this.amountCore = arg.amountCore;
      this.amountAux = arg.amountAux;
      this.applySub(arg.checkAux());
      this.applyAux(arg.check_10());
      this.applyMain(arg.checkEx());
      this.apply_10(arg.checkExtra());
      this.applyNext(arg.checkMain());
      this.apply(arg.checkExt());
      this.apply_11(arg.checkNext());
      this.applyEx(arg.check_11());
      this.amountAlt = arg.amountAlt;
      this.amount = arg.amount;
      this.Iy = arg.Iy;
      this.ID = arg.ID;
   }
}
