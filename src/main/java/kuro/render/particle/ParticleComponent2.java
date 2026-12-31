package kuro.render.particle;

import java.util.concurrent.ThreadLocalRandom;
import kuro.core.cfg.CfgComponent11;
import kuro.core.cfg.CfgComponent21;
import kuro.core.tween.TweenComponent;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent6;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.module.render.RenderComponent15;
import kuro.module.render.RenderComponent5;
import kuro.module.render.RenderComponent9;
import kuro.render.gl.GlComponent2;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.fog.FogData;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Heightmap.Type;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.Biome.Precipitation;
import org.joml.Vector3f;

public class ParticleComponent2 extends RegistryComponent4 {
   public static final int COUNT = 18000;
   public static final int COUNTAlt = 110;
   public static final float AMOUNT = 1.7F;
   public static final float AMOUNTAlt = 0.024F;
   public static final float AMOUNTNext = 22.0F;
   public static final float AMOUNTMain = 0.12F;
   public static final float AMOUNTSub = 1.1F;
   public static final double VALUE = 8.5;
   public static final double VALUEAlt = 6.0;
   public final WorldComponent10 ref = new WorldComponent10("Intensity", "Overall strength of the storm", 0.85, 0.1, 1.0, 0.05);
   public final WorldComponent10 refAlt = new WorldComponent10("Density", "How many flakes are around you", 1.0, 0.2, 3.0, 0.05);
   public final WorldComponent10 refNext = new WorldComponent10("Wind", "Sideways wind and gusts", 0.7, 0.0, 1.0, 0.05);
   public final WorldComponent10 refMain = new WorldComponent10("Turbulence", "How much the flakes swirl", 0.6, 0.0, 1.0, 0.05);
   public final WorldComponent10 refSub = new WorldComponent10("Flake Size", "Size of each flake", 1.0, 0.5, 2.5, 0.05);
   public final WorldComponent10 refExtra = new WorldComponent10("Radius", "How far around you flakes spawn", 12.0, 6.0, 24.0, 1.0);
   public final WorldComponent10 refCore = new WorldComponent10("Opacity", "Flake opacity", 0.8, 0.1, 1.0, 0.05);
   public final WorldComponent8 refAux = new WorldComponent8("Whiteout", "Thick snow fog that swallows the distance", true);
   public final WorldComponent10 ref_8 = new WorldComponent10("Visibility", "How far you can see through the storm", 28.0, 8.0, 128.0, 1.0);
   public final WorldComponent8 ref_9 = new WorldComponent8("Only When Snowing", "Only storm while it is snowing where you are", false);
   public final WorldComponent8 ref_10 = new WorldComponent8("Hide Vanilla Weather", "Remove the normal rain and snow", true);
   public final WorldComponent6 ref_11 = new WorldComponent6("Color", "Tint of the flakes and fog", -1248257);
   public final double[] valueArray = new double[18000];
   public final double[] valueArrayAlt = new double[18000];
   public final double[] valueArrayNext = new double[18000];
   public final float[] amountArray = new float[18000];
   public final float[] amountArrayAlt = new float[18000];
   public final float[] amountArrayNext = new float[18000];
   public final float[] amountArrayMain = new float[18000];
   public final float[] amountArraySub = new float[18000];
   public final float[] amountArrayExtra = new float[18000];
   public final float[] amountArrayCore = new float[18000];
   public final float[] amountArrayAux = new float[18000];
   public final float[] amountArray_8 = new float[18000];
   public final int[] countArray = new int[18000];
   public final int[] countArrayAlt = new int[18000];
   public int count;
   public final double[] valueArrayMain = new double[110];
   public final double[] valueArraySub = new double[110];
   public final double[] valueArrayExtra = new double[110];
   public final float[] amountArray_9 = new float[110];
   public final float[] amountArray_10 = new float[110];
   public final float[] amountArray_11 = new float[110];
   public final float[] amountArray_12 = new float[110];
   public int countAlt;
   public float amount;
   public float amountAlt;
   public long longVal;
   public double value;
   public double valueAlt;
   public double valueNext;
   public double valueMain;

   public ParticleComponent2() {
      super("Blizzard", "Snowstorm with swirling flakes, mist and a whiteout", RegistryMode.REFMain);
      this.apply(
         this.ref,
         this.refAlt,
         this.refNext,
         this.refMain,
         this.refSub,
         this.refExtra,
         this.refCore,
         this.refAux,
         this.ref_8,
         this.ref_9,
         this.ref_10,
         this.ref_11
      );
      this.ref_8.compute(this.refAux::getBoolean);
   }

   @Override
   public void updateAlt() {
      this.updateMain();
      RenderComponent9.apply(this);
   }

   @KuroEvent6
   public void apply(CfgComponent21 arg) {
      this.updateMain();
   }

   public void updateMain() {
      this.count = 0;
      this.countAlt = 0;
      this.amount = 0.0F;
      this.amountAlt = 0.0F;
      this.longVal = 0L;
   }

   public static ParticleComponent2 get() {
      ParticleComponent2 particleComponent2 = RegistryComponent.REF.compute(ParticleComponent2.class);
      return particleComponent2 != null && particleComponent2.check_36() ? particleComponent2 : null;
   }

   public boolean check() {
      return this.ref_10.getBoolean() && this.amount > 0.01F;
   }

   public void apply(FogData fogData) {
      if (this.refAux.getBoolean() && !(this.amount <= 0.01F)) {
         float fVal = Math.max(6.0F, this.ref_8.getFloat());
         float fVal2 = Math.min(1.0F, this.amount / Math.max(0.1F, this.ref.getFloat()));
         float fVal3 = Math.max(1.0F, fVal * 0.05F);
         fogData.environmentalStart = MathHelper.lerp(fVal2, fogData.environmentalStart, fVal3);
         fogData.environmentalEnd = MathHelper.lerp(fVal2, fogData.environmentalEnd, fVal);
         fogData.renderDistanceStart = MathHelper.lerp(fVal2, fogData.renderDistanceStart, fVal3);
         fogData.renderDistanceEnd = MathHelper.lerp(fVal2, fogData.renderDistanceEnd, fVal);
         fogData.skyEnd = MathHelper.lerp(fVal2, fogData.skyEnd, fVal * 0.6F);
         fogData.cloudEnd = MathHelper.lerp(fVal2, fogData.cloudEnd, fVal);
      }
   }

   @KuroEvent6
   public void apply(CfgComponent11 arg) {
      if (this.check_36() && this.mc.world != null && this.mc.player != null) {
         Camera camera = GlComponent2.computeCamera(this.mc.gameRenderer);
         if (camera != null) {
            Vec3d vec = camera.getCameraPos();
            long longVal2 = System.nanoTime();
            float fVal = this.longVal == 0L ? 0.0F : (float)Math.min((longVal2 - this.longVal) / 1.0E9, 0.1);
            this.longVal = longVal2;
            this.valueMain = System.currentTimeMillis() % 600000L / 1000.0;
            float fVal2 = this.computeFloat(arg.getFloat());
            this.amount = computeFloat(this.amount, fVal2, fVal2 > this.amount ? 0.45F : 0.6F, fVal);
            int num = this.mc.world.getTopY(Type.MOTION_BLOCKING, MathHelper.floor(vec.x), MathHelper.floor(vec.z));
            this.amountAlt = computeFloat(this.amountAlt, vec.y >= num ? 1.0F : 0.0F, 1.4F, fVal);
            boolean flag = this.amount > 0.01F;
            this.updateNext();
            if (!flag && this.count == 0 && this.countAlt == 0) {
               RenderComponent9.apply(this);
            } else {
               this.apply(vec, fVal, flag);
               this.applyAlt(vec, fVal, flag);
               RenderComponent5 renderComponent5 = new RenderComponent5();
               net.minecraft.client.util.math.MatrixStack.Entry mapEntry = new net.minecraft.client.util.math.MatrixStack.Entry();
               Vector3f vector3f3 = new Vector3f(1.0F, 0.0F, 0.0F).rotate(camera.getRotation());
               Vector3f vector3f4 = new Vector3f(0.0F, 1.0F, 0.0F).rotate(camera.getRotation());
               this.apply(renderComponent5, mapEntry, vec, vector3f3, vector3f4);
               RenderComponent9.apply(this, RenderComponent15.getRenderLayer(), renderComponent5);
               RenderComponent5 renderComponent52 = new RenderComponent5();
               this.apply(renderComponent52, mapEntry, vec);
               RenderComponent9.apply(this, RenderComponent15.computeRenderLayerAlt(false), renderComponent52);
            }
         }
      }
   }

   public float computeFloat(float f) {
      float fVal = this.ref.getFloat();
      if (!this.ref_9.getBoolean()) {
         return fVal;
      }

      float fVal2 = this.mc.world.getRainGradient(f);
      if (fVal2 <= 0.02F) {
         return 0.0F;
      }

      BlockPos blockPos = this.mc.player.getBlockPos();
      Biome biome2 = (Biome)this.mc.world.getBiome(blockPos).value();
      return biome2.getPrecipitation(blockPos, this.mc.world.getSeaLevel()) != Precipitation.SNOW ? 0.0F : TweenComponent.computeFloat(fVal2, 0.0F, 1.0F) * fVal;
   }

   public static float computeFloat(float f, float g, float h, float i) {
      float fVal = h * i;
      return Math.abs(g - f) <= fVal ? g : f + (g > f ? fVal : -fVal);
   }

   public void updateNext() {
      double dVal = this.valueMain * 0.02 + Math.sin(this.valueMain * 0.45) * 0.35;
      double dVal2 = 1.0 + Math.sin(this.valueMain * 0.9) * 0.35 + Math.sin(this.valueMain * 2.3) * 0.15;
      double dVal3 = this.refNext.getDoubleMain() * 22.0 * dVal2 * this.amount;
      this.value = Math.cos(dVal) * dVal3;
      this.valueNext = Math.sin(dVal) * dVal3;
      this.valueAlt = Math.sin(this.valueMain * 2.3) * dVal3 * 0.12F;
   }

   public int computeInt(int i, int j) {
      return this.mc.world.getTopY(Type.MOTION_BLOCKING, i, j);
   }

   public int computeInt(float f) {
      double dVal = Math.PI * f * f;
      return (int)Math.min(18000.0, dVal * this.refAlt.getDoubleMain() * 13.0 * (1.0 + this.refNext.getDoubleMain() * 0.45) * this.amount);
   }

   public boolean matches(Vec3d vec3d, float f, int i) {
      ThreadLocalRandom threadLocalRandom2 = ThreadLocalRandom.current();

      for (int num = 0; num < 3; num++) {
         double dVal = threadLocalRandom2.nextDouble() * Math.PI * 2.0;
         double dVal2 = f * Math.sqrt(threadLocalRandom2.nextDouble());
         double dVal3 = vec3d.x + Math.cos(dVal) * dVal2;
         double dVal4 = vec3d.z + Math.sin(dVal) * dVal2;
         int num2 = MathHelper.floor(dVal3);
         int num3 = MathHelper.floor(dVal4);
         float fVal = this.computeInt(num2, num3);
         double dVal5 = vec3d.y + 8.5;
         double dVal6 = Math.max(fVal, vec3d.y - 6.0);
         if (!(dVal5 <= dVal6)) {
            this.valueArray[i] = dVal3;
            this.valueArrayAlt[i] = dVal6 + threadLocalRandom2.nextDouble() * (dVal5 - dVal6);
            this.valueArrayNext[i] = dVal4;
            this.amountArray[i] = (float)threadLocalRandom2.nextDouble(0.6, 1.5);
            this.amountArrayAlt[i] = (float)threadLocalRandom2.nextDouble(0.55, 1.45);
            this.amountArrayNext[i] = (float)threadLocalRandom2.nextDouble(0.45, 1.0);
            this.amountArrayMain[i] = (float)(threadLocalRandom2.nextDouble() * Math.PI * 2.0);
            this.amountArraySub[i] = (float)threadLocalRandom2.nextDouble(1.2, 3.4);
            this.amountArrayExtra[i] = (float)this.value;
            this.amountArrayCore[i] = -1.7F;
            this.amountArrayAux[i] = (float)this.valueNext;
            this.amountArray_8[i] = fVal;
            this.countArray[i] = num2;
            this.countArrayAlt[i] = num3;
            return true;
         }
      }

      return false;
   }

   public void apply(int i, int j) {
      if (i != j) {
         this.valueArray[j] = this.valueArray[i];
         this.valueArrayAlt[j] = this.valueArrayAlt[i];
         this.valueArrayNext[j] = this.valueArrayNext[i];
         this.amountArray[j] = this.amountArray[i];
         this.amountArrayAlt[j] = this.amountArrayAlt[i];
         this.amountArrayNext[j] = this.amountArrayNext[i];
         this.amountArrayMain[j] = this.amountArrayMain[i];
         this.amountArraySub[j] = this.amountArraySub[i];
         this.amountArrayExtra[j] = this.amountArrayExtra[i];
         this.amountArrayCore[j] = this.amountArrayCore[i];
         this.amountArrayAux[j] = this.amountArrayAux[i];
         this.amountArray_8[j] = this.amountArray_8[i];
         this.countArray[j] = this.countArray[i];
         this.countArrayAlt[j] = this.countArrayAlt[i];
      }
   }

   public void apply(Vec3d vec3d, float f, boolean bl) {
      float fVal = this.refExtra.getFloat();
      int num = bl ? this.computeInt(fVal) : 0;
      double dVal = fVal * 1.25 * fVal * 1.25;
      float fVal2 = this.refMain.getFloat() * 1.1F;
      float fVal3 = (float)this.valueMain;

      for (int num2 = this.count - 1; num2 >= 0; num2--) {
         float fVal4 = MathHelper.sin(fVal3 * this.amountArraySub[num2] + this.amountArrayMain[num2]) * fVal2;
         float fVal5 = MathHelper.cos(fVal3 * this.amountArraySub[num2] * 0.83F + this.amountArrayMain[num2] * 1.7F) * fVal2;
         float fVal6 = (float)this.value + fVal4;
         float fVal7 = (float)this.valueAlt - 1.7F * this.amountArray[num2];
         float fVal8 = (float)this.valueNext + fVal5;
         double dVal2 = this.valueArray[num2] + fVal6 * f;
         double dVal3 = this.valueArrayAlt[num2] + fVal7 * f;
         double dVal4 = this.valueArrayNext[num2] + fVal8 * f;
         int num3 = MathHelper.floor(dVal2);
         int num4 = MathHelper.floor(dVal4);
         if (num3 != this.countArray[num2] || num4 != this.countArrayAlt[num2]) {
            this.countArray[num2] = num3;
            this.countArrayAlt[num2] = num4;
            this.amountArray_8[num2] = this.computeInt(num3, num4);
         }

         double dVal5 = dVal2 - vec3d.x;
         double dVal6 = dVal4 - vec3d.z;
         if (!(dVal3 <= this.amountArray_8[num2]) && !(dVal5 * dVal5 + dVal6 * dVal6 > dVal) && !(dVal3 > vec3d.y + 16.0)) {
            this.valueArray[num2] = dVal2;
            this.valueArrayAlt[num2] = dVal3;
            this.valueArrayNext[num2] = dVal4;
            this.amountArrayExtra[num2] = fVal6;
            this.amountArrayCore[num2] = fVal7;
            this.amountArrayAux[num2] = fVal8;
         } else if (num2 >= num || !this.matches(vec3d, fVal, num2)) {
            this.count--;
            this.apply(this.count, num2);
         }
      }

      while (this.count < num && this.matches(vec3d, fVal, this.count)) {
         this.count++;
      }
   }

   public void applyAlt(Vec3d vec3d, float f, boolean bl) {
      float fVal = this.refNext.getFloat();
      float fVal2 = TweenComponent.computeFloat(this.refAlt.getFloat() * 0.6F, 0.35F, 1.5F);
      float fVal3 = this.amount * (0.2F + 0.8F * fVal) * fVal2 * (this.refAux.getBoolean() ? 1.0F : 0.65F);
      int num = bl ? TweenComponent.computeInt(Math.round(110.0F * fVal3), 0, 110) : 0;
      float fVal4 = 24.0F;
      ThreadLocalRandom threadLocalRandom2 = ThreadLocalRandom.current();

      for (int num2 = this.countAlt - 1; num2 >= 0; num2--) {
         this.amountArray_11[num2] = this.amountArray_11[num2] + f;
         this.valueArrayMain[num2] = this.valueArrayMain[num2] + this.value * 0.58 * f;
         this.valueArrayExtra[num2] = this.valueArrayExtra[num2] + this.valueNext * 0.58 * f;
         double dVal = this.valueArrayMain[num2] - vec3d.x;
         double dVal2 = this.valueArrayExtra[num2] - vec3d.z;
         if (this.amountArray_11[num2] >= this.amountArray_12[num2] || dVal * dVal + dVal2 * dVal2 > fVal4 * fVal4 * 1.4) {
            if (num2 < num) {
               this.apply(vec3d, fVal4, num2, threadLocalRandom2);
            } else {
               this.countAlt--;
               this.valueArrayMain[num2] = this.valueArrayMain[this.countAlt];
               this.valueArraySub[num2] = this.valueArraySub[this.countAlt];
               this.valueArrayExtra[num2] = this.valueArrayExtra[this.countAlt];
               this.amountArray_9[num2] = this.amountArray_9[this.countAlt];
               this.amountArray_10[num2] = this.amountArray_10[this.countAlt];
               this.amountArray_11[num2] = this.amountArray_11[this.countAlt];
               this.amountArray_12[num2] = this.amountArray_12[this.countAlt];
            }
         }
      }

      while (this.countAlt < num) {
         this.apply(vec3d, fVal4, this.countAlt++, threadLocalRandom2);
      }
   }

   public void apply(Vec3d vec3d, float f, int i, ThreadLocalRandom threadLocalRandom) {
      double dVal = threadLocalRandom.nextDouble() * Math.PI * 2.0;
      double dVal2 = 2.5 + threadLocalRandom.nextDouble() * (f - 2.5);
      double dVal3 = vec3d.x + Math.cos(dVal) * dVal2;
      double dVal4 = vec3d.z + Math.sin(dVal) * dVal2;
      float fVal = this.computeInt(MathHelper.floor(dVal3), MathHelper.floor(dVal4));
      if (Math.abs(fVal - vec3d.y) > 12.0) {
         fVal = (float)vec3d.y - 1.5F;
      }

      this.valueArrayMain[i] = dVal3;
      this.valueArraySub[i] = fVal + 0.6 + threadLocalRandom.nextDouble() * 3.6;
      this.valueArrayExtra[i] = dVal4;
      this.amountArray_9[i] = (float)threadLocalRandom.nextDouble(2.4, 4.8);
      this.amountArray_10[i] = (float)threadLocalRandom.nextDouble(0.16, 0.34);
      this.amountArray_11[i] = 0.0F;
      this.amountArray_12[i] = (float)threadLocalRandom.nextDouble(2.6, 5.2);
   }

   public void apply(RenderComponent5 arg, net.minecraft.client.util.math.MatrixStack.Entry entry, Vec3d vec3d) {
      int num = this.ref_11.getInteger() & 16777215;
      float fVal = this.refCore.getFloat() * (0.35F + 0.65F * this.amountAlt);
      float fVal2 = 0.03F * this.refSub.getFloat();

      for (int num2 = 0; num2 < this.count; num2++) {
         float fVal3 = (float)(this.valueArray[num2] - vec3d.x);
         float fVal4 = (float)(this.valueArrayAlt[num2] - vec3d.y);
         float fVal5 = (float)(this.valueArrayNext[num2] - vec3d.z);
         float fVal6 = fVal3 * fVal3 + fVal4 * fVal4 + fVal5 * fVal5;
         if (!(fVal6 < 0.0625F)) {
            float fVal7 = TweenComponent.computeFloat((MathHelper.sqrt(fVal6) - 0.25F) / 0.65F, 0.0F, 1.0F);
            float fVal8 = this.amountArrayNext[num2] * fVal * fVal7 * Math.min(1.0F, this.amount * 1.5F);
            if (!(fVal8 <= 0.01F)) {
               float fVal9 = fVal2 * this.amountArrayAlt[num2];
               Vector3f vector3f3 = new Vector3f(this.amountArrayExtra[num2], this.amountArrayCore[num2], this.amountArrayAux[num2]).mul(0.024F);
               Vector3f vector3f4 = new Vector3f(fVal3, fVal4, fVal5);
               Vector3f vector3f5 = new Vector3f(vector3f3).cross(vector3f4);
               if (vector3f5.lengthSquared() < 1.0E-10F) {
                  vector3f5.set(0.0F, 1.0F, 0.0F).cross(vector3f4);
               }

               vector3f5.normalize(fVal9);
               Vector3f vector3f6 = new Vector3f(vector3f3).normalize(fVal9).add(new Vector3f(vector3f3).mul(0.3F));
               Vector3f vector3f7 = new Vector3f(vector3f3).mul(-0.7F).sub(new Vector3f(vector3f3).normalize(fVal9));
               int num3 = computeInt(num, fVal8);
               int num4 = computeInt(num, fVal8 * 0.35F);
               arg.vertex(entry, fVal3 + vector3f6.x, fVal4 + vector3f6.y, fVal5 + vector3f6.z).color(num4);
               arg.vertex(entry, fVal3 + vector3f5.x, fVal4 + vector3f5.y, fVal5 + vector3f5.z).color(num3);
               arg.vertex(entry, fVal3 + vector3f7.x, fVal4 + vector3f7.y, fVal5 + vector3f7.z).color(num4);
               arg.vertex(entry, fVal3 - vector3f5.x, fVal4 - vector3f5.y, fVal5 - vector3f5.z).color(num3);
               arg.vertex(entry, fVal3 - vector3f5.x, fVal4 - vector3f5.y, fVal5 - vector3f5.z).color(num3);
               arg.vertex(entry, fVal3 + vector3f7.x, fVal4 + vector3f7.y, fVal5 + vector3f7.z).color(num4);
               arg.vertex(entry, fVal3 + vector3f5.x, fVal4 + vector3f5.y, fVal5 + vector3f5.z).color(num3);
               arg.vertex(entry, fVal3 + vector3f6.x, fVal4 + vector3f6.y, fVal5 + vector3f6.z).color(num4);
            }
         }
      }
   }

   public void apply(RenderComponent5 arg, net.minecraft.client.util.math.MatrixStack.Entry entry, Vec3d vec3d, Vector3f vector3f, Vector3f vector3f2) {
      int num = this.ref_11.getInteger() & 16777215;
      float fVal = 0.35F + 0.65F * this.refNext.getFloat();

      for (int num2 = 0; num2 < this.countAlt; num2++) {
         float fVal2 = (float)(this.valueArrayMain[num2] - vec3d.x);
         float fVal3 = (float)(this.valueArraySub[num2] - vec3d.y);
         float fVal4 = (float)(this.valueArrayExtra[num2] - vec3d.z);
         float fVal5 = fVal2 * fVal2 + fVal3 * fVal3 + fVal4 * fVal4;
         if (!(fVal5 < 2.25F)) {
            float fVal6 = this.amountArray_11[num2] / this.amountArray_12[num2];
            float fVal7 = TweenComponent.computeFloat(fVal6 / 0.25F, 0.0F, 1.0F) * TweenComponent.computeFloat((1.0F - fVal6) / 0.3F, 0.0F, 1.0F);
            float fVal8 = TweenComponent.computeFloat((MathHelper.sqrt(fVal5) - 1.5F) / 3.5F, 0.0F, 1.0F);
            float fVal9 = this.amountArray_10[num2] * fVal7 * fVal8 * fVal * this.refCore.getFloat() * this.amount;
            if (!(fVal9 <= 0.012F)) {
               float fVal10 = this.amountArray_9[num2] * 0.65F;
               float fVal11 = this.amountArray_9[num2] * 0.36F;
               int num3 = computeInt(num, fVal9);
               int num4 = computeInt(num, 0.0F);
               byte byteVal = 10;
               float fVal12 = fVal2 + vector3f.x * fVal10;
               float fVal13 = fVal3 + vector3f.y * fVal10;
               float fVal14 = fVal4 + vector3f.z * fVal10;

               for (int num5 = 1; num5 <= byteVal; num5++) {
                  float fVal15 = (float)((Math.PI * 2) * num5 / byteVal);
                  float fVal16 = MathHelper.cos(fVal15);
                  float fVal17 = MathHelper.sin(fVal15);
                  float fVal18 = fVal2 + vector3f.x * fVal10 * fVal16 + vector3f2.x * fVal11 * fVal17;
                  float fVal19 = fVal3 + vector3f.y * fVal10 * fVal16 + vector3f2.y * fVal11 * fVal17;
                  float fVal20 = fVal4 + vector3f.z * fVal10 * fVal16 + vector3f2.z * fVal11 * fVal17;
                  arg.vertex(entry, fVal2, fVal3, fVal4).color(num3);
                  arg.vertex(entry, fVal12, fVal13, fVal14).color(num4);
                  arg.vertex(entry, fVal18, fVal19, fVal20).color(num4);
                  arg.vertex(entry, fVal2, fVal3, fVal4).color(num3);
                  arg.vertex(entry, fVal2, fVal3, fVal4).color(num3);
                  arg.vertex(entry, fVal18, fVal19, fVal20).color(num4);
                  arg.vertex(entry, fVal12, fVal13, fVal14).color(num4);
                  arg.vertex(entry, fVal2, fVal3, fVal4).color(num3);
                  fVal12 = fVal18;
                  fVal13 = fVal19;
                  fVal14 = fVal20;
               }
            }
         }
      }
   }

   public static int computeInt(int i, float f) {
      return Math.round(TweenComponent.computeFloat(f, 0.0F, 1.0F) * 255.0F) << 24 | i;
   }
}
