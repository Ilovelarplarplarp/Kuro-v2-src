package kuro.core.perf;

import java.util.Random;
import kuro.core.cfg.CfgComponent12;
import kuro.render.gui.GuiComponent18;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public final class PerfComponent3 {
   public final Random random = new Random();
   public float amount;
   public float amountAlt;
   public float amountNext = this.random.nextFloat() * 100.0F;
   public float amountMain;
   public float amountSub;
   public long longVal;
   public long longValAlt;

   public float computeFloat(ClientPlayerEntity clientPlayerEntity, Vec3d vec3d, float f) {
      Vec3d vec = clientPlayerEntity.getEyePos();
      double dVal = vec3d.x - vec.x;
      double dVal2 = vec3d.y - vec.y;
      double dVal3 = vec3d.z - vec.z;
      double dVal4 = Math.sqrt(dVal * dVal + dVal3 * dVal3);
      float fVal = (float)(-Math.toDegrees(Math.atan2(dVal2, dVal4)));
      float fVal2 = (float)Math.toDegrees(Math.atan2(dVal3, dVal)) - 90.0F;
      boolean flag = dVal4 < 0.45 && Math.abs(dVal2) > dVal4 * 2.0;
      if (flag && dVal4 < 0.15) {
         fVal2 = clientPlayerEntity.getYaw();
      }

      return this.computeFloat(clientPlayerEntity, fVal2, fVal, flag ? Math.min(f, 12.0F) : f, f);
   }

   public float computeFloat(ClientPlayerEntity clientPlayerEntity, float f, float g, float h) {
      return this.computeFloat(clientPlayerEntity, f, g, h, h);
   }

   public float computeFloat(ClientPlayerEntity clientPlayerEntity, float f, float g, float h, float i) {
      float fVal = MathHelper.wrapDegrees(f - clientPlayerEntity.getYaw());
      float fVal2 = Math.clamp(g, -90.0F, 90.0F) - clientPlayerEntity.getPitch();
      float fVal3 = Math.clamp(fVal * 0.3F, -h, h);
      float fVal4 = Math.clamp(fVal2 * 0.26F, -i * 0.7F, i * 0.7F);
      this.amount = this.amount + (fVal3 - this.amount) * (0.38F + this.random.nextFloat() * 0.14F);
      this.amountAlt = this.amountAlt + (fVal4 - this.amountAlt) * (0.34F + this.random.nextFloat() * 0.14F);
      this.amountNext += 0.09F;
      float fVal5 = (float)Math.sin(this.amountNext) * 0.05F + (this.random.nextFloat() - 0.5F) * 0.06F;
      float fVal6 = this.amount + fVal5;
      float fVal7 = this.amountAlt + fVal5 * 0.6F;
      if (Math.abs(fVal) < 0.3F && Math.abs(this.amount) < 0.35F) {
         fVal6 = 0.0F;
         this.amount = 0.0F;
      }

      if (Math.abs(fVal2) < 0.3F && Math.abs(this.amountAlt) < 0.35F) {
         fVal7 = 0.0F;
         this.amountAlt = 0.0F;
      }

      if (GuiComponent18.matches(MinecraftClient.getInstance())) {
         return Math.max(Math.abs(fVal), Math.abs(fVal2));
      }

      float fVal8 = computeFloat(clientPlayerEntity);
      float fVal9 = MinecraftClient.getInstance().options.getInvertMouseX().getValue() ? -1.0F : 1.0F;
      float fVal10 = MinecraftClient.getInstance().options.getInvertMouseY().getValue() ? -1.0F : 1.0F;
      this.amountMain += fVal6 / fVal8 * fVal9;
      this.amountSub += fVal7 / fVal8 * fVal10;
      long longVal2 = (long)this.amountMain;
      long longVal3 = (long)this.amountSub;
      this.amountMain -= (float)longVal2;
      this.amountSub -= (float)longVal3;
      this.longVal += longVal2;
      this.longValAlt += longVal3;
      float fVal11 = (float)longVal2 * fVal8 * fVal9;
      float fVal12 = (float)longVal3 * fVal8 * fVal10;
      return Math.max(Math.abs(fVal - fVal11), Math.abs(fVal2 - fVal12));
   }

   public void apply(CfgComponent12 arg) {
      if (this.longVal != 0L) {
         arg.apply(arg.getDoubleAlt() + this.longVal);
      }

      if (this.longValAlt != 0L) {
         arg.applyAlt(arg.getDouble() + this.longValAlt);
      }

      this.longVal = 0L;
      this.longValAlt = 0L;
   }

   public void update() {
      this.amount = this.amountAlt = 0.0F;
      this.amountMain = this.amountSub = 0.0F;
      this.longVal = this.longValAlt = 0L;
   }

   public static float computeFloat(ClientPlayerEntity clientPlayerEntity) {
      MinecraftClient minecraftClient = MinecraftClient.getInstance();
      double dVal = (Double)minecraftClient.options.getMouseSensitivity().getValue() * 0.6 + 0.2;
      boolean flag = minecraftClient.options.getPerspective().isFirstPerson() && clientPlayerEntity != null && clientPlayerEntity.isUsingSpyglass();
      return (float)Math.max(0.01, dVal * dVal * dVal * 8.0 * (flag ? 0.01875 : 0.15));
   }
}
