package kuro.input;

import kuro.core.io.IoComponent12;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public final class InputComponent20 {
   public static final MinecraftClient Mi = MinecraftClient.getInstance();
   public float IA;
   public float IB;
   public float amount;
   public float amountAlt;
   public float Mj;
   public float Mk;
   public float Ml;
   public float Mm;
   public boolean Mn;
   public double IO = Double.NaN;
   public double IP;
   public double IQ;
   public float amountNext = 180.0F;
   public float Mo = 3.0F;
   public float amountMain = 1.5F;
   public long longVal = -1L;

   public InputComponent20() {
      this.updateMain();
   }

   public InputComponent20 compute(float f) {
      this.amountNext = Math.max(1.0F, f);
      return this;
   }

   public InputComponent20 computeAlt(float f) {
      this.Mo = Math.max(0.1F, f);
      return this;
   }

   public InputComponent20 computeNext(float f) {
      this.amountMain = Math.max(0.05F, f);
      return this;
   }

   public void updateMain() {
      if (Mi.player != null) {
         this.IA = Mi.player.getYaw();
         this.IB = Mi.player.getPitch();
      }

      this.amount = this.IA;
      this.amountAlt = this.IB;
      this.Mj = this.IA;
      this.Mk = this.IB;
      this.Ml = 1.0F;
      this.Mm = 0.1F;
      this.Mn = false;
      this.IO = Double.NaN;
      this.longVal = -1L;
   }

   public void apply(Vec3d vec3d) {
      this.IO = vec3d.x;
      this.IP = vec3d.y;
      this.IQ = vec3d.z;
      this.updateNext();
   }

   public void apply(float f, float g) {
      this.IO = Double.NaN;
      this.amount = f;
      this.amountAlt = Math.clamp(g, -90.0F, 90.0F);
      this.update();
   }

   public void updateNext() {
      if (!Double.isNaN(this.IO) && Mi.player != null) {
         float[] fValArr = InputComponent8.compute(Mi.player.getEyePos(), new Vec3d(this.IO, this.IP, this.IQ));
         this.amount = fValArr[0];
         this.amountAlt = Math.clamp(fValArr[1], -90.0F, 90.0F);
         this.update();
      }
   }

   public void update() {
      this.Mj = this.IA;
      this.Mk = this.IB;
      float fVal = Math.abs(MathHelper.wrapDegrees(this.amount - this.Mj));
      float fVal2 = Math.abs(this.amountAlt - this.Mk);
      this.Mm = (float)Math.sqrt(fVal * fVal + fVal2 * fVal2);
      if (this.Mm < 0.1F) {
         this.Mm = 0.1F;
      }

      this.Ml = 0.0F;
      this.Mn = true;
   }

   public void updateAlt() {
      long longVal2 = System.nanoTime();
      float fVal = this.longVal == -1L ? 0.016666668F : (float)(longVal2 - this.longVal) / 1.0E9F;
      this.longVal = longVal2;
      this.apply(fVal);
   }

   public void apply(float f) {
      if (this.Mn) {
         float fVal = Math.min(f, 0.05F);
         this.updateNext();
         float fVal2 = this.amountNext * fVal / this.Mm;
         this.Ml = Math.min(this.Ml + fVal2, 1.0F);
         float fVal3 = 1.0F - (float)Math.pow(1.0F - this.Ml, this.Mo);
         float fVal4 = MathHelper.wrapDegrees(this.amount - this.Mj);
         this.IA = MathHelper.wrapDegrees(this.Mj + fVal4 * fVal3);
         this.IB = Math.clamp(this.Mk + (this.amountAlt - this.Mk) * fVal3, -90.0F, 90.0F);
      }
   }

   public boolean checkAlt() {
      return this.Mn;
   }

   public boolean check() {
      return !this.Mn || Math.abs(MathHelper.wrapDegrees(this.amount - this.IA)) < this.amountMain && Math.abs(this.amountAlt - this.IB) < this.amountMain;
   }

   public float getFloat() {
      return this.IA;
   }

   public float getFloatAlt() {
      return this.IB;
   }

   public void updateSub() {
      if (Mi.player != null) {
         Mi.player.setYaw(this.IA);
         Mi.player.lastYaw = this.IA;
         Mi.player.setPitch(this.IB);
         Mi.player.lastPitch = this.IB;
         IoComponent12.apply(this.IA, this.IB);
      }
   }
}
