package kuro.module.render;

import com.mojang.blaze3d.buffers.Std140Builder;
import kuro.module.registry.RegistryComponent;
import kuro.render.gui.GuiComponent27;
import kuro.render.gui.GuiComponent30;
import kuro.render.particle.ParticleComponent3;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.MappableRingBuffer;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.LightType;
import org.joml.Matrix4f;
import org.joml.Vector4f;

public final class RenderComponent14 {
   public static SimpleFramebuffer Cp;
   public static SimpleFramebuffer Cq;
   public static Object Cr;
   public static Object Cs;
   public static MappableRingBuffer Ct;
   public static boolean Cu;
   public static final long Cv = System.nanoTime();
   public static long longVal = Cv;
   public static float Cw;
   public static final int Cx = 272;

   public static void apply(Framebuffer framebuffer) {
      RenderComponent18.apply(framebuffer);
      ParticleComponent3 particleComponent3 = RegistryComponent.REF.compute(ParticleComponent3.class);
      MinecraftClient minecraftClient2 = MinecraftClient.getInstance();
      if (particleComponent3 != null && particleComponent3.check_36() && !Cu && framebuffer != null && minecraftClient2.world != null && minecraftClient2.player != null) {
         try {
            if (getObject() == null) {
               return;
            }

            Matrix4f mat = GuiComponent30.getMatrix4f();
            Matrix4f mat2 = GuiComponent30.getMatrix4fAlt();
            Vec3d vec = GuiComponent30.getVec3d();
            if (vec == null) {
               return;
            }

            Cp = RenderComponent6.computeSimpleFramebuffer(Cp, "Kuro atmosphere copy", framebuffer, false);
            RenderComponent6.applyAlt(framebuffer, Cp);
            Cq = RenderComponent6.computeSimpleFramebuffer(Cq, "Kuro atmosphere sky", framebuffer, false, 2);
            RenderComponent6.apply(Ct, std140Builder -> apply(std140Builder, particleComponent3, minecraftClient2, mat, mat2, vec, framebuffer));
            RenderComponent6.apply("Kuro atmosphere sky", Cr, Cq, "AtmosphereConfig", Ct, new RenderComponent6.Entry("DepthSampler", framebuffer, true, false));
            RenderComponent6.apply(Ct, std140Builder -> apply(std140Builder, particleComponent3, minecraftClient2, mat, mat2, vec, framebuffer));
            RenderComponent6.apply(
               "Kuro atmosphere",
               Cs,
               framebuffer,
               "AtmosphereConfig",
               Ct,
               new RenderComponent6.Entry("SceneSampler", Cp, false, true),
               new RenderComponent6.Entry("DepthSampler", framebuffer, true, false),
               new RenderComponent6.Entry("SkySampler", Cq, false, true)
            );
         } catch (Throwable err) {
            Cu = true;
            GuiComponent27.applyAlt("Atmosphere turned off: " + err);
         }
      }
   }

   public static void apply(
      Std140Builder std140Builder,
      ParticleComponent3 arg,
      MinecraftClient minecraftClient,
      Matrix4f matrix4f,
      Matrix4f matrix4f2,
      Vec3d vec3d,
      Framebuffer framebuffer
   ) {
      ParticleComponent3.Entry2 entry2 = arg.compute(computeLong(minecraftClient));
      Matrix4f mat = new Matrix4f(matrix4f).mul(matrix4f2);
      Matrix4f mat2 = new Matrix4f(mat).invert();
      boolean flag = minecraftClient.world.getDimension().hasSkyLight();
      float fVal = flag ? minecraftClient.world.getLightLevel(LightType.SKY, BlockPos.ofFloored(vec3d)) / 15.0F : 0.0F;
      int num = entry2.countAlt();
      boolean flag2 = flag && num != 2 && num != 6;
      float fVal2 = arg.getFloatMain();
      float fVal3 = flag2 && (num == 0 || num == 5 || num == 4) ? entry2.getFloatAlt() * fVal2 * (num == 4 ? 1.0F : fVal) : 0.0F;
      float[] fValArr = entry2.getSub();
      Vector4f vector4f = mat.transform(new Vector4f(fValArr[0], fValArr[1], fValArr[2], 0.0F));
      float fVal4 = 0.5F;
      float fVal5 = 0.5F;
      float fVal6 = 0.0F;
      if (flag2 && vector4f.w > 1.0E-4F) {
         fVal4 = vector4f.x / vector4f.w * 0.5F + 0.5F;
         fVal5 = vector4f.y / vector4f.w * 0.5F + 0.5F;
         float fVal7 = Math.max(Math.abs(fVal4 - 0.5F), Math.abs(fVal5 - 0.5F)) - 0.5F;
         fVal6 = Math.clamp(1.0F - fVal7 * 8.0F, 0.0F, 1.0F);
      }

      float fVal8 = Math.max(32, minecraftClient.options.getClampedViewDistance() * 16);
      float fVal9 = (float)(System.nanoTime() - Cv) / 1.0E9F % 3600.0F;
      std140Builder.putMat4f(mat2);
      apply(std140Builder, entry2.amountArrayExtraAlt(), num);
      apply(std140Builder, entry2.getMain(), fVal9);
      apply(std140Builder, entry2.get(), fVal8);
      apply(std140Builder, entry2.getNext(), fVal);
      apply(std140Builder, entry2.getAlt(), flag ? 1.0F : 0.0F);
      apply(std140Builder, fValArr, entry2.amountExtraAlt());
      std140Builder.putVec4(fVal4, fVal5, (float)framebuffer.textureWidth / Math.max(1, framebuffer.textureHeight), entry2.getFloatSub());
      std140Builder.putVec4(fVal3 * fVal6, (float)vec3d.y, fVal2, entry2.getFloat());
      std140Builder.putVec4(entry2.getFloatNext(), entry2.getFloatMain(), arg.getFloat(), arg.getFloatAlt());
      std140Builder.putVec4(RenderComponent6.check() ? 1.0F : 0.0F, fVal8 * 0.82F, fVal8, 1.0F);
      long longVal2 = System.nanoTime();
      Cw = (Cw + Math.min(0.1F, (float)(longVal2 - longVal) / 1.0E9F) * arg.getFloatNext()) % 3600.0F;
      longVal = longVal2;
      float[] fValArr2 = arg.getAlt();
      std140Builder.putVec4(fValArr2[0], fValArr2[1], fValArr2[2], fValArr2[3]);
      float fVal10 = 0.0F;
      std140Builder.putVec4(Cw, arg.getIntAlt(), fVal10, 0.0F);
      apply(std140Builder, arg.get(), 0.0F);
   }

   public static long computeLong(MinecraftClient minecraftClient) {
      return minecraftClient.world.getTimeOfDay();
   }

   public static void apply(Std140Builder std140Builder, float[] fs, float f) {
      std140Builder.putVec4(fs[0], fs[1], fs[2], f);
   }

   public static boolean check() {
      return getObject() != null;
   }

   public static Object getObject() {
      if (Cs == null && !Cu) {
         Object obj = RenderComponent6.computeObjectAlt(
            "pipeline/atmosphere", "post/atmosphere", "AtmosphereConfig", "SceneSampler", "DepthSampler", "SkySampler"
         );
         Cr = RenderComponent6.computeObject("pipeline/atmosphere_sky", "post/atmosphere_sky", "AtmosphereConfig", "DepthSampler");
         if (obj == null || Cr == null) {
            Cu = true;
            GuiComponent27.applyAlt("Atmosphere turned off: its shader did not compile");
            return null;
         }

         Cs = obj;
         Ct = RenderComponent6.computeMappableRingBuffer("Kuro atmosphere config", 272);
      }

      return Cs;
   }

   public static void update() {
      Cu = false;
      if (Cq != null) {
         Cq.delete();
         Cq = null;
      }

      if (Cp != null) {
         Cp.delete();
         Cp = null;
      }
   }
}
