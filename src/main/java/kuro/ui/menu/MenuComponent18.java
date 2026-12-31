package kuro.ui.menu;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.ShapeIndexBuffer;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import kuro.module.registry.RegistryComponent;
import kuro.module.render.RenderComponent6;
import kuro.render.gl.GlComponent8;
import kuro.render.particle.ParticleComponent3;
import kuro.ui.theme.ThemeComponent9;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.CandleBlock;
import net.minecraft.block.DoorBlock;
import net.minecraft.block.LeavesBlock;
import net.minecraft.block.SnowBlock;
import net.minecraft.block.StairsBlock;
import net.minecraft.block.SweetBerryBushBlock;
import net.minecraft.block.enums.DoubleBlockHalf;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.color.block.BlockColors;
import net.minecraft.client.gl.MappableRingBuffer;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.model.BakedQuad;
import net.minecraft.client.render.model.BlockModelPart;
import net.minecraft.client.render.model.BlockStateModel;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.util.math.Vector2f;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.EmptyBlockView;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector3fc;

public final class MenuComponent18 {
   public static final int Yt = 1;
   public static final int Yu = 7;
   public static final int Yv = 8;
   public static boolean Yw;
   public static final float[] Yx = new float[]{11.0F, 76.0F, 128.0F, 0.0F, -3.0F, 4.0F, 0.3F};
   public static final int Yy = 17;
   public static final int Yz = 16;
   public static final int YA = -16;
   public static final int YB = 15;
   public static final int YC = 3;
   public static final int[][] YD = new int[][]{null, {-16, 15, 3}, {11, 19, 1}};
   public static final float YE = 9.0F;
   public static final float YF = (float)Math.toRadians(10.0);
   public static final float YG = (float)Math.toRadians(7.0);
   public static final float YH = 1.0F;
   public static float YI = 1.0F;
   public static int YJ;
   public static final float[] YK = new float[4];
   public static final float[] YL = new float[13];
   public static final double YM = 1.1;
   public static final float[] YN = (float[])Yx.clone();
   public static final float[] YO = (float[])Yx.clone();
   public static final float[] YP = new float[8];
   public static int XY;
   public static long YQ = System.nanoTime();
   public static final long YR = System.nanoTime();
   public static final int YS = 132;
   public static final int YT = 96;
   public static final int YU = 66;
   public static final int YV = 24;
   public static final int YW = 57;
   public static final int YX = 64;
   public static final float YY = (float)Math.tan(Math.toRadians(19.0));
   public static final BlockState YZ = Blocks.AIR.getDefaultState();
   public static BlockState[] Za;
   public static byte[] Zb;
   public static final List<float[]> Zc = new ArrayList<>();
   public static final List<float[]> Zd = new ArrayList<>();
   public static Object Ze;
   public static final List<MenuComponent18.Entry> Zf = new ArrayList<>();
   public static Identifier Zg;
   public static Object Zh;
   public static Object Zi;
   public static MappableRingBuffer Zj;
   public static MappableRingBuffer Zk;
   public static SimpleFramebuffer Zl;
   public static boolean Cu;
   public static final int[][] Zm = compute(38.0F, 130, 155, 180, 202, 240, 300, 322, 345, 10);
   public static final List<float[]> Zn = new ArrayList<>();
   public static final float[] Zo = new float[]{0.0F, 12.0F};
   public static int Zp;
   public static int Zq;
   public static int Zr;
   public static float Zs;
   public static float Zt;
   public static final Map<Long, BlockState> Zu = new HashMap<>();
   public static final float[] Zv = new float[]{0.42F, 0.62F, 0.82F, 1.0F};
   public static final int Zw = 0;
   public static final int Zx = 1;
   public static final int Zy = 2;
   public static final int Zz = 24;
   public static final List<float[]> ZA = new ArrayList<>();
   public static final int ZB = 8;
   public static final int ZC = 72;
   public static final int ZD = 5;
   public static final double ZE = 27.6;
   public static final double ZF = 2.05;

   public static boolean checkAlt() {
      return Yw;
   }

   public static void apply(int i, float f, float g, float h, float j, float k) {
      YI = k;
      YJ = i > 0 && i < 3 ? i : 0;
      YK[0] = f;
      YK[1] = g;
      YK[2] = h;
      YK[3] = j;
   }

   public static float[] compute(int i) {
      float fVal = 9.0F;
      float fVal2 = fVal * YI;
      int[] numArr = YD[i];
      return new float[]{66 + numArr[0] - 4, 24 + numArr[2], 66 + numArr[1] + 1.01F, fVal, 0.0F, 0.0F, 0.0F, fVal2, 0.0F};
   }

   public static double[] compute(double d, double e, int i, int j) {
      if (YJ != 0 && Yw) {
         float[] fValArr = YL;
         float[] fValArr2 = compute(YJ);
         double dVal = 2.0 * d / Math.max(1, i) - 1.0 - fValArr[12];
         double dVal2 = 1.0 - 2.0 * e / Math.max(1, j);
         Vector3f vector3f = new Vector3f(
            fValArr[9] + (float)dVal * fValArr[3] + (float)dVal2 * fValArr[6],
            fValArr[10] + (float)dVal * fValArr[4] + (float)dVal2 * fValArr[7],
            fValArr[11] + (float)dVal * fValArr[5] + (float)dVal2 * fValArr[8]
         );
         Vector3f vector3f2 = new Vector3f(fValArr2[3], fValArr2[4], fValArr2[5]);
         Vector3f vector3f3 = new Vector3f(fValArr2[6], fValArr2[7], fValArr2[8]);
         Vector3f vector3f4 = new Vector3f(vector3f2).cross(vector3f3);
         float fVal = vector3f.dot(vector3f4);
         if (fVal >= 0.0F) {
            return null;
         }

         Vector3f vector3f5 = new Vector3f(fValArr2[0] - fValArr[0], fValArr2[1] - fValArr[1], fValArr2[2] - fValArr[2]);
         float fVal2 = vector3f5.dot(vector3f4) / fVal;
         vector3f5 = new Vector3f(vector3f).mul(fVal2).sub(vector3f5);
         double dVal3 = vector3f5.dot(vector3f2) / vector3f2.lengthSquared();
         double dVal4 = vector3f5.dot(vector3f3) / vector3f3.lengthSquared();
         return fVal2 > 0.0F && dVal3 >= 0.0 && dVal3 <= 1.0 && dVal4 >= 0.0 && dVal4 <= 1.0 ? new double[]{dVal3, dVal4} : null;
      } else {
         return null;
      }
   }

   public static void apply(int i) {
      if (i != XY && i >= 0 && i < 3) {
         System.arraycopy(YO, 0, YN, 0, YO.length);
         XY = i;
         YQ = System.nanoTime();
      }
   }

   public static void apply(int i, float f) {
      if (i >= 1 && i <= 8) {
         YP[i - 1] = f;
      }
   }

   public static float getFloat() {
      float fVal = (float)Math.min(1.0, (System.nanoTime() - YQ) / 1.0E9 / 1.1);
      fVal = fVal * fVal * fVal * (fVal * (fVal * 6.0F - 15.0F) + 10.0F);
      return XY == 0 ? 1.0F - fVal : fVal;
   }

   public static void apply(float f) {
      float fVal = (float)Math.min(1.0, (System.nanoTime() - YQ) / 1.0E9 / 1.1);
      fVal = fVal * fVal * fVal * (fVal * (fVal * 6.0F - 15.0F) + 10.0F);
      float[] fValArr = compute(XY, f);

      for (int num = 0; num < YO.length; num++) {
         YO[num] = YN[num] + (fValArr[num] - YN[num]) * fVal;
      }
   }

   public static float[] compute(int i, float f) {
      if (i != 0 && !(YK[2] <= YK[0])) {
         float[] fValArr = compute(i);
         Vector3f vector3f = new Vector3f(fValArr[0] + (fValArr[3] + fValArr[6]) / 2.0F, fValArr[1] + (fValArr[4] + fValArr[7]) / 2.0F, fValArr[2] + (fValArr[5] + fValArr[8]) / 2.0F);
         float fVal = (float)Math.sin(YG);
         float fVal2 = (float)Math.cos(YG);
         float fVal3 = (float)Math.sin(YF);
         float fVal4 = (float)Math.cos(YF);
         Vector3f vector3f2 = new Vector3f(fVal3 * fVal2, -fVal, -fVal4 * fVal2);
         Vector3f vector3f3 = new Vector3f(fVal4, 0.0F, fVal3);
         Vector3f vector3f4 = new Vector3f(vector3f3).cross(vector3f2);
         float fVal5 = (YK[2] - YK[0]) * 1.0F;
         float fVal6 = fValArr[3] / (fVal5 * 2.0F * YY * f);
         float fVal7 = 2.0F * YK[0] + fVal5 - 1.0F;
         float fVal8 = YK[1] + YK[3] - 1.0F;
         Vector3f vector3f5 = new Vector3f(vector3f)
            .sub(new Vector3f(vector3f2).mul(fVal6))
            .sub(new Vector3f(vector3f3).mul(fVal7 * fVal6 * YY * f))
            .sub(new Vector3f(vector3f4).mul(fVal8 * fVal6 * YY));
         Vector3f vector3f6 = new Vector3f(fValArr[0] + fValArr[6], fValArr[1] + fValArr[7], fValArr[2] + fValArr[8]).sub(vector3f5);
         float fVal9 = vector3f6.dot(vector3f2);
         float fVal10 = vector3f6.dot(vector3f3) / (fVal9 * YY * f);
         float fVal11 = vector3f6.dot(vector3f4) / (fVal9 * YY);
         vector3f5.add(new Vector3f(vector3f3).mul((fVal10 - (2.0F * YK[0] - 1.0F)) * fVal9 * YY * f))
            .add(new Vector3f(vector3f4).mul((fVal11 - (2.0F * YK[3] - 1.0F)) * fVal9 * YY));
         Vector3f vector3f7 = new Vector3f(vector3f5).add(new Vector3f(vector3f2).mul(fVal6));
         return new float[]{vector3f5.x - 66.0F, vector3f5.y - 24.0F, vector3f5.z - 66.0F, vector3f7.x - 66.0F, vector3f7.y - 24.0F, vector3f7.z - 66.0F, 0.0F};
      } else {
         return Yx;
      }
   }

   public static boolean check() {
      return !Cu;
   }

   public static boolean matches(ThemeComponent9 arg, ThemeComponent9 arg2, int i, int j) {
      Yw = false;
      if (Cu) {
         return false;
      }

      try {
         MinecraftClient minecraftClient2 = MinecraftClient.getInstance();
         BlockStateModel blockStateModel = minecraftClient2.getBakedModelManager().getBlockModels().getModel(Blocks.STONE.getDefaultState());
         if (blockStateModel != Ze) {
            Ze = blockStateModel;
            if (Za == null) {
               updateMain();
            }

            updateAlt();
         }

         if (Zh == null) {
            Object obj = getObject();
            Zi = RenderComponent6.computeObjectAlt("pipeline/menu_village", "post/menu_village", "MenuVillageConfig", "Scene", "Ui");
            if (Zi == null || obj == null) {
               throw new IllegalStateException("shader did not compile");
            }

            Zh = obj;
            Zj = RenderComponent6.computeMappableRingBuffer("Kuro village blocks config", 1920);
            Zk = RenderComponent6.computeMappableRingBuffer("Kuro village finish config", 160);
         }

         ImgModule.apply(arg, i, j);
         int num = (long)i * j <= 2304000L ? 2 : 1;
         int num2 = i * num;
         int num3 = j * num;
         Zl = RenderComponent6.computeSimpleFramebuffer(Zl, "Kuro village", GlComponent8.computeFramebuffer(minecraftClient2), true, num2, num3);
         float fVal = (float)((System.nanoTime() - YR) / 1.0E9);
         float fVal2 = (float)i / Math.max(1, j);
         apply(fVal2);
         float fVal3 = (float)Math.sin(fVal * 0.11) * 0.05F * (1.0F - getFloat());
         Vector3f vector3f = new Vector3f(66.0F + YO[3], 24.0F + YO[4], 66.0F + YO[5]);
         Vector3f vector3f2 = new Vector3f(YO[0] - YO[3], YO[1] - YO[4], YO[2] - YO[5]).rotateY(fVal3).add(vector3f);
         Matrix4f mat = new Matrix4f()
            .translation(YO[6], 0.0F, 0.0F)
            .mul(new Matrix4f().perspective(2.0F * (float)Math.atan(YY), fVal2, 1.0F, 500.0F, RenderComponent6.check()))
            .mul(new Matrix4f().lookAt(vector3f2, vector3f, new Vector3f(0.0F, 1.0F, 0.0F)));
         float[] fValArr = get();
         Zc.sort(Comparator.comparingDouble(fs -> (fs[0] - vector3f.x) * (fs[0] - vector3f.x) + (fs[2] - vector3f.z) * (fs[2] - vector3f.z)));
         RenderComponent6.apply(Zj, std140Builder -> {
            std140Builder.putMat4f(mat);
            std140Builder.putVec4(vector3f2.x, vector3f2.y, vector3f2.z, fVal);
            std140Builder.putVec4(YP[0], YP[1], YP[2], YP[3]);
            std140Builder.putVec4(YP[4], YP[5], YP[6], YP[7]);
            std140Builder.putVec4(fValArr[0], fValArr[1], fValArr[2], 24.0F);

            for (int elem = 0; elem < 64; elem++) {
               if (elem < Zc.size()) {
                  std140Builder.putVec4(Zc.get(elem)[0], Zc.get(elem)[1], Zc.get(elem)[2], Zc.get(elem)[3]);
               } else {
                  std140Builder.putVec4(0.0F, 0.0F, 0.0F, -1.0F);
               }
            }

            for (int elem2 = 0; elem2 < 24; elem2++) {
               float[] elem3 = elem2 < ZA.size() ? ZA.get(elem2) : new float[8];
               std140Builder.putVec4(elem3[0], elem3[1], elem3[2], elem3[3]);
               std140Builder.putVec4(elem3[4], elem3[5], elem3[6], elem3[7]);
            }
         });
         apply(minecraftClient2);
         Zj.rotate();
         Vector3f vector3f3 = new Vector3f(vector3f).sub(vector3f2).normalize();
         Vector3f vector3f4 = new Vector3f(vector3f3).cross(0.0F, 1.0F, 0.0F).normalize();
         Vector3f vector3f5 = new Vector3f(vector3f4).cross(vector3f3);
         RenderComponent6.apply(Zk, std140Builder -> {
            std140Builder.putVec4(fVal, fVal2, YO[6], getFloat());
            std140Builder.putVec4(fValArr[0], fValArr[1], fValArr[2], 1.0F);
            std140Builder.putVec4(vector3f4.x * YY * fVal2, vector3f4.y * YY * fVal2, vector3f4.z * YY * fVal2, 0.0F);
            std140Builder.putVec4(vector3f5.x * YY, vector3f5.y * YY, vector3f5.z * YY, 0.0F);
            std140Builder.putVec4(vector3f3.x, vector3f3.y, vector3f3.z, 0.0F);
            float[] elem4 = compute(Math.max(1, YJ));
            std140Builder.putVec4(vector3f2.x, vector3f2.y, vector3f2.z, YJ);
            std140Builder.putVec4(elem4[0], elem4[1], elem4[2], 0.0F);
            std140Builder.putVec4(elem4[3], elem4[4], elem4[5], 0.0F);
            std140Builder.putVec4(elem4[6], elem4[7], elem4[8], 0.0F);
            std140Builder.putVec4(YK[0], YK[1], YK[2], YK[3]);
         });
         float[] fValArr2 = new float[]{
            vector3f2.x,
            vector3f2.y,
            vector3f2.z,
            vector3f4.x * YY * fVal2,
            vector3f4.y * YY * fVal2,
            vector3f4.z * YY * fVal2,
            vector3f5.x * YY,
            vector3f5.y * YY,
            vector3f5.z * YY,
            vector3f3.x,
            vector3f3.y,
            vector3f3.z,
            YO[6]
         };
         System.arraycopy(fValArr2, 0, YL, 0, YL.length);
         return Yw = arg.matches("Kuro village finish", Zi, "MenuVillageConfig", Zk, new RenderComponent6.Entry("Scene", Zl, false, true), arg2.compute("Ui"));
      } catch (Throwable err) {
         Cu = true;
         System.out.println("[Kuro+] menu village turned off: " + err);
         err.printStackTrace();
         return false;
      }
   }

   public static Object getObject() {
      Identifier id = Identifier.of("kuroplus", "pipeline/menu_blocks");
      Identifier id2 = Identifier.of("kuroplus", "core/menu_blocks");
      RenderPipeline renderPipeline = RenderPipeline.builder(new Snippet[0])
         .withLocation(id)
         .withVertexShader(id2)
         .withFragmentShader(id2)
         .withSampler("Sampler0")
         .withUniform("MenuBlocksConfig", UniformType.UNIFORM_BUFFER)
         .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
         .withDepthWrite(true)
         .withCull(false)
         .withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR_NORMAL, DrawMode.QUADS)
         .build();
      return RenderSystem.getDevice().precompilePipeline(renderPipeline, MinecraftClient.getInstance().getShaderLoader()::getSource).isValid() ? renderPipeline : null;
   }

   public static void apply(MinecraftClient minecraftClient) {
      for (MenuComponent18.Entry mapEntry : Zf) {
         minecraftClient.getTextureManager().getTexture(mapEntry.ZIAlt());
      }

      CommandEncoder commandEncoder = RenderSystem.getDevice().createCommandEncoder();
      ShapeIndexBuffer shapeIndexBuffer = RenderSystem.getSequentialBuffer(DrawMode.QUADS);
      RenderPass renderPass = commandEncoder.createRenderPass(
         () -> "Kuro village", Zl.getColorAttachmentView(), OptionalInt.of(0), Zl.getDepthAttachmentView(), OptionalDouble.of(1.0)
      );

      try {
         renderPass.setPipeline((RenderPipeline)Zh);
         renderPass.setUniform("MenuBlocksConfig", Zj.getBlocking());

         for (MenuComponent18.Entry mapEntry2 : Zf) {
            renderPass.bindTexture(
               "Sampler0",
               minecraftClient.getTextureManager().getTexture(mapEntry2.ZIAlt()).getGlTextureView(),
               RenderSystem.getSamplerCache().get(FilterMode.NEAREST)
            );
            renderPass.setVertexBuffer(0, mapEntry2.ZGAlt());
            renderPass.setIndexBuffer(shapeIndexBuffer.getIndexBuffer(mapEntry2.ZHAlt()), shapeIndexBuffer.getIndexType());
            renderPass.drawIndexed(0, 0, mapEntry2.ZHAlt(), 1);
         }
      } catch (Throwable err) {
         if (renderPass != null) {
            try {
               renderPass.close();
            } catch (Throwable err2) {
               err.addSuppressed(err2);
            }
         }

         throw err;
      }

      if (renderPass != null) {
         renderPass.close();
      }
   }

   public static float[] get() {
      ParticleComponent3 particleComponent3 = RegistryComponent.REF.compute(ParticleComponent3.class);
      return particleComponent3 != null ? particleComponent3.getAlt() : new float[]{0.45F, 0.75F, 1.0F};
   }

   public static int computeInt(int i, int j, int k) {
      return (j * 132 + k) * 132 + i;
   }

   public static boolean matches(int i, int j, int k) {
      return i >= 0 && j >= 0 && k >= 0 && i < 132 && j < 96 && k < 132;
   }

   public static BlockState computeBlockState(int i, int j, int k) {
      return matches(i, j, k) ? Za[computeInt(i, j, k)] : YZ;
   }

   public static void applyAlt(int i, int j, int k, BlockState blockState, int l) {
      if (matches(i, j, k)) {
         Za[computeInt(i, j, k)] = blockState;
         Zb[computeInt(i, j, k)] = (byte)l;
      }
   }

   public static float computeFloatMain(int i, int j) {
      int num = i * 374761393 + j * 668265263;
      num = (num ^ num >>> 13) * 1274126177;
      return ((num ^ num >>> 16) & 65535) / 65535.0F;
   }

   public static float computeFloat(float f, float g) {
      int num = (int)Math.floor(f);
      int num2 = (int)Math.floor(g);
      float fVal = f - num;
      float fVal2 = g - num2;
      fVal = fVal * fVal * (3.0F - 2.0F * fVal);
      fVal2 = fVal2 * fVal2 * (3.0F - 2.0F * fVal2);
      float fVal3 = computeFloatMain(num, num2) + (computeFloatMain(num + 1, num2) - computeFloatMain(num, num2)) * fVal;
      float fVal4 = computeFloatMain(num, num2 + 1) + (computeFloatMain(num + 1, num2 + 1) - computeFloatMain(num, num2 + 1)) * fVal;
      return fVal3 + (fVal4 - fVal3) * fVal2;
   }

   public static float computeFloat(float f, float g, float h) {
      float fVal = Math.max(0.0F, Math.min(1.0F, (h - f) / (g - f)));
      return fVal * fVal * (3.0F - 2.0F * fVal);
   }

   public static void updateMain() throws Exception {
      Za = new BlockState[1672704];
      Arrays.fill(Za, YZ);
      Zb = new byte[Za.length];
      Zn.clear();
      ArrayList list2 = new ArrayList();
      BlockState state = Blocks.SNOW_BLOCK.getDefaultState();
      BlockState state2 = Blocks.DIRT.getDefaultState();
      BlockState state3 = Blocks.STONE.getDefaultState();
      BlockState state4 = computeBlockState("stone_bricks");
      BlockState state5 = Blocks.LANTERN.getDefaultState();
      BlockState state6 = Blocks.SPRUCE_FENCE.getDefaultState();
      BlockState state7 = Blocks.SPRUCE_LOG.getDefaultState();
      BlockState state8 = Blocks.BLUE_ICE.getDefaultState();

      for (int num = 0; num < 132; num++) {
         for (int num2 = 0; num2 < 132; num2++) {
            int num3 = num2 - 66;
            int num4 = num - 66;
            float fVal = (float)Math.sqrt(num3 * num3 + num4 * num4);
            float fVal2 = 57.0F - 3.0F * computeFloat(num3 * 0.15F + 40.0F, num4 * 0.15F);
            if (!(fVal > fVal2)) {
               float fVal3 = num4 < -9.0F - 2.0F * computeFloat(num3 * 0.2F, 3.0F) ? 2.0F : 0.0F;
               float fVal4 = computeFloatNext(num3, num4) + fVal3;
               int num5 = 24 + Math.round(fVal4);
               int num6 = 3 + (int)((1.0F - fVal / fVal2) * 20.0F + 4.0F * computeFloat(num3 * 0.2F, num4 * 0.2F + 70.0F));
               BlockState state9 = fVal4 > 8.0F && computeFloat(num3 * 0.9F, num4 * 0.9F) > 0.6F ? state3 : state;

               for (int num7 = Math.max(0, 24 - num6); num7 <= num5; num7++) {
                  BlockState state10 = num7 == num5
                     ? state9
                     : (fVal3 > 0.0F && fVal4 < 3.0F && num7 > 23 ? state4 : (num7 == num5 - 1 && fVal4 < 1.0F ? state2 : state3));
                  applyAlt(num2, num7, num, state10, 0);
               }

               if (fVal > fVal2 - 1.3F && fVal4 < 3.0F) {
                  applyAlt(num2, num5, num, computeFloatMain(num2, num) < 0.5F ? state4 : state3, 0);
                  if (computeFloatMain(num2, num + 7) > 0.55F) {
                     applyAlt(num2, num5 + 1, num, computeFloatMain(num2 + 3, num) < 0.5F ? state4 : state3, 0);
                  }
               }
            }
         }
      }

      for (int num8 = -9; num8 <= 9; num8++) {
         for (int num9 = -9; num9 <= 9; num9++) {
            if (num9 * num9 + num8 * num8 <= 74) {
               applyAlt(66 + num9, 66 + num8);
            }
         }
      }

      for (int num10 = 8; num10 <= 57; num10++) {
         double dVal = computeDoubleAlt(num10);

         for (int num11 = (int)Math.round(dVal - 1.6); num11 <= (int)Math.round(dVal + 1.6); num11++) {
            if (computeBlockState(66 + num11, 24, 66 + num10) != YZ) {
               for (int num12 = 25; num12 <= 26; num12++) {
                  applyAlt(66 + num11, num12, 66 + num10, YZ, 0);
               }

               applyAlt(66 + num11, 66 + num10);
            }
         }
      }

      BlockState state11 = (BlockState)computeBlockState("stone_brick_stairs").with(StairsBlock.FACING, Direction.NORTH);

      for (int num13 = -2; num13 <= 2; num13++) {
         for (int num14 = 0; num14 < 3; num14++) {
            int num15 = 121 + num14;

            for (int num16 = 24 - num14 + 1; num16 <= 26; num16++) {
               applyAlt(66 + num13, num16, num15, YZ, 0);
            }

            applyAlt(66 + num13, 24 - num14, num15, state11, 0);

            for (int num17 = 18; num17 < 24 - num14; num17++) {
               applyAlt(66 + num13, num17, num15, state3, 0);
            }
         }
      }

      for (int num18 = -2; num18 <= 30; num18++) {
         for (int num19 = -30; num19 <= -2; num19++) {
            float fVal5 = computeFloat(num19, num18);
            if (!(fVal5 < 0.12F) && computeBlockState(66 + num19, 24, 66 + num18).isOf(Blocks.SNOW_BLOCK)) {
               int num20 = (int)fVal5;
               int num21 = Math.round((fVal5 - num20) * 8.0F);

               for (int num22 = 1; num22 <= num20; num22++) {
                  applyAlt(66 + num19, 24 + num22, 66 + num18, state, 1);
               }

               if (num21 > 0) {
                  applyAlt(66 + num19, 24 + num20 + 1, 66 + num18, (BlockState)Blocks.SNOW.getDefaultState().with(SnowBlock.LAYERS, Math.min(8, num21)), 1);
               }
            }
         }
      }

      for (int num23 = 6; num23 <= 24; num23++) {
         for (int num24 : new int[]{-28, -4}) {
            if (computeBlockState(66 + num24, 24, 66 + num23).isOf(Blocks.SNOW_BLOCK)) {
               applyAlt(66 + num24, 25, 66 + num23, computeFloatMain(num24, num23) < 0.5F ? state4 : state3, 1);
            }
         }
      }

      for (int num25 = -12; num25 <= 12; num25++) {
         for (int num26 = -15; num26 <= 15; num26++) {
            float fVal6 = computeFloatAlt(num26, num25);
            int num27 = 83 + num26;
            int num28 = 82 + num25;
            if (fVal6 < 1.0F) {
               applyAlt(num27, 24, num28, state8, 7);
               applyAlt(num27, 25, num28, YZ, 0);
            } else if (fVal6 < 1.3F && computeBlockState(num27, 24, num28).isOf(Blocks.SNOW_BLOCK) && computeBlockState(num27, 25, num28) == YZ) {
               applyAlt(num27, 25, num28, computeFloatMain(num27, num28) < 0.5F ? state4 : state3, 7);
            }
         }
      }

      BlockState state12 = computeBlockState("spruce_planks");
      BlockState state13 = computeBlockState("spruce_slab");

      for (int num29 = -10; num29 <= 10; num29++) {
         double dVal2 = 1.9 * (1.0 - num29 / 10.5 * (num29 / 10.5));
         int num30 = 25 + (int)dVal2;
         int num31 = 83 + num29;
         boolean flag = dVal2 - (int)dVal2 >= 0.5;

         for (int num32 = -8; num32 <= -6; num32++) {
            int num33 = 82 + num32;

            for (int num34 = 25; num34 <= num30 + 2; num34++) {
               applyAlt(num31, num34, num33, YZ, 0);
            }

            applyAlt(num31, num30, num33, state12, 7);
            if (num32 == -7) {
               if (flag) {
                  applyAlt(num31, num30 + 1, num33, state13, 7);
               }
            } else {
               applyAlt(num31, num30 + 1, num33, state6, 7);
            }
         }

         if (Math.abs(num29) == 10) {
            applyAlt(num31, num30 + 2, 74, state5, 7);
            applyAlt(num31, num30 + 2, 76, state5, 7);
         }
      }

      for (int num35 = 1; num35 <= 5; num35++) {
         applyAlt(66, 24 + num35, 66, state7, 1);
      }

      String[] strArr = new String[]{"red_wool", "red_concrete", "green_wool", "white_wool", "red_wool", "yellow_wool", "red_terracotta"};

      for (int num36 = 0; num36 < 18; num36++) {
         double dVal3 = num36 * 2 * Math.PI / 18.0 + 0.1;
         double dVal4 = 6.4 + 1.3 * computeFloatMain(num36, 51);
         if (!(Math.sin(dVal3) > 0.93)) {
            int num37 = 66 + (int)Math.round(Math.cos(dVal3) * dVal4);
            int num38 = 66 + (int)Math.round(Math.sin(dVal3) * dVal4);
            applyAlt(num37, 25, num38, computeBlockState(strArr[num36 % strArr.length]), 1);
            if (computeFloatMain(num36, 53) > 0.55F) {
               applyAlt(num37, 26, num38, computeBlockState(strArr[(num36 + 3) % strArr.length]), 1);
            }
         }
      }

      apply(32, 42);

      for (int[] numArr : Zm) {
         apply(66 + numArr[0], 66 + numArr[1], list2);
      }

      apply(62, 118, 0);
      apply(70, 118, 0);

      for (byte byteVal = 14; byteVal <= 35; byteVal += 7) {
         for (byte byteVal2 = -1; byteVal2 <= 1; byteVal2 += 2) {
            int num39 = 66 + (int)Math.round(computeDoubleAlt(byteVal) + byteVal2 * 3.7);

            for (int num40 = 1; num40 <= 3; num40++) {
               applyAlt(num39, 24 + num40, 66 + byteVal, state6, 0);
            }

            applyAlt(num39, 28, 66 + byteVal, state5, 0);
         }
      }

      apply(41, 89, 1);
      apply(59, 89, 1);
      apply(93, 89, 7);
      BlockState state14 = (BlockState)Blocks.CANDLE.getDefaultState().with(CandleBlock.LIT, true);

      for (int num41 = 10; num41 <= 54; num41++) {
         apply(66 + (int)Math.round(computeDoubleAlt(num41) - 2.6), 66 + num41, state14);
         apply(66 + (int)Math.round(computeDoubleAlt(num41) + 2.6), 66 + num41, state14);
      }

      for (int num42 = 0; num42 < 64; num42++) {
         double dVal5 = num42 * 2 * Math.PI / 64.0;
         apply(66 + (int)Math.round(Math.cos(dVal5) * 9.6), 66 + (int)Math.round(Math.sin(dVal5) * 9.6), state14);
      }

      for (int num43 = 0; num43 < 1400; num43++) {
         double dVal6 = num43 * 2.399963;
         double dVal7 = 10.0 + 47.0 * Math.sqrt(computeFloatMain(num43, 5));
         int num44 = (int)Math.round(Math.cos(dVal6) * dVal7);
         int num45 = (int)Math.round(Math.sin(dVal6) * dVal7);
         int num46 = 66 + num44;
         int num47 = 66 + num45;
         int num48 = 24;

         while (num48 < 95 && computeBlockState(num46, num48 + 1, num47) != YZ) {
            num48++;
         }

         boolean flag2 = num44 * num44 + num45 * num45 < 150
            || num45 > 0 && dVal7 < 49.0
            || num45 > 6 && Math.abs(num44 - computeDoubleAlt(num45)) < 5.0
            || num44 > -32 && num44 < -1 && num45 > 1 && num45 < 29
            || computeFloatAlt(num44 - 17, num45 - 16) < 1.8F
            || num45 > 14 && num44 > 0 && num44 < 32
            || num45 > 25 && Math.abs(num44) < 15
            || matches(num44, num45);
         if (!flag2 && computeBlockState(num46, num48, num47).isOf(Blocks.SNOW_BLOCK) && !matches(num46, num48 + 2, num47, dVal7 > 46.0 ? 2 : 3)) {
            apply(num46, num47, 7 + (int)(7.0F * computeFloatMain(num43, 11)), false);
         }
      }

      for (int num49 = 0; num49 < 132; num49++) {
         for (int num50 = 0; num50 < 132; num50++) {
            int num51 = num50 - 66;
            int num52 = num49 - 66;
            float fVal7 = (float)Math.sqrt(num51 * num51 + num52 * num52);
            float fVal8 = 57.0F - 3.0F * computeFloat(num51 * 0.15F + 40.0F, num52 * 0.15F);
            if (!(fVal7 < fVal8 - 2.6F) && !(fVal7 > fVal8 - 1.4F) && num52 >= -20 && !(computeFloatMain(num50 + 11, num49) < 0.8F)) {
               int num53 = computeInt(num50, num49);
               if (computeBlockState(num50, num53, num49).isOf(Blocks.SNOW_BLOCK) && computeBlockState(num50, num53 + 1, num49) == YZ) {
                  applyAlt(num50, num53 + 1, num49, (BlockState)computeBlockState("sweet_berry_bush").with(SweetBerryBushBlock.AGE, 3), 0);
               }
            }
         }
      }

      BlockState state15 = Blocks.SNOW.getDefaultState();

      for (int num54 = 0; num54 < 132; num54++) {
         for (int num55 = 0; num55 < 132; num55++) {
            for (int num56 = 94; num56 >= 0; num56--) {
               BlockState state16 = Za[computeInt(num55, num56, num54)];
               if (state16 != YZ) {
                  boolean flag3 = state16.isSideSolidFullSquare(EmptyBlockView.INSTANCE, BlockPos.ORIGIN, Direction.UP)
                     && state16 != state
                     && state16.getLuminance() == 0
                     && !state16.isOf(Blocks.BLUE_ICE)
                     && !state16.isOf(Blocks.COBBLESTONE)
                     && !state16.isOf(Blocks.ANDESITE);
                  if (flag3 || state16.getBlock() instanceof LeavesBlock) {
                     applyAlt(num55, num56 + 1, num54, state15, Zb[computeInt(num55, num56, num54)]);
                  }
                  break;
               }
            }
         }
      }

      Zd.clear();

      for (int num57 = 0; num57 < 420; num57++) {
         if (!(computeFloatMain(num57, 41) < 0.4F)) {
            double dVal8 = num57 * 2 * Math.PI / 420.0;

            for (int num58 = 58; num58 > 45; num58--) {
               int num59 = 66 + (int)Math.round(Math.cos(dVal8) * num58);
               int num60 = 66 + (int)Math.round(Math.sin(dVal8) * num58);
               int num61 = 24;
               if (computeBlockState(num59, 24, num60) != YZ) {
                  while (
                     computeBlockState(num59, num61 + 1, num60).isOf(Blocks.SNOW_BLOCK)
                        || computeBlockState(num59, num61 + 1, num60).isOf(Blocks.STONE)
                        || computeBlockState(num59, num61 + 1, num60).isOf(Blocks.STONE_BRICKS)
                  ) {
                     num61++;
                  }

                  Zd.add(
                     new float[]{
                        (float)(66.5 + Math.cos(dVal8) * (num58 + 0.7)),
                        num61 + 0.2F,
                        (float)(66.5 + Math.sin(dVal8) * (num58 + 0.7)),
                        0.5F + 1.9F * computeFloatMain(num57, 43),
                        0.12F + 0.12F * computeFloatMain(num57, 47)
                     }
                  );
                  break;
               }
            }
         }
      }

      Zc.clear();

      for (int num62 = 0; num62 < Za.length; num62++) {
         if (Za[num62].getLuminance() >= 10) {
            Zc.add(new float[]{num62 % 132 + 0.5F, num62 / 17424 + 0.5F, num62 / 132 % 132 + 0.5F, Zb[num62] & 15});
         }
      }

      Zc.addAll(list2);
      Zc.add(new float[]{66.5F, 47.0F, 66.5F, 1.0F});

      for (int num63 = 0; num63 < 4; num63++) {
         Zc.add(
            new float[]{66.5F + 8.0F * (float)Math.cos(num63 * Math.PI / 2.0 + 0.8), 31.0F, 66.5F + 8.0F * (float)Math.sin(num63 * Math.PI / 2.0 + 0.8), 1.0F}
         );
      }

      ZA.clear();
   }

   public static int[][] compute(float f, int... is) {
      int[][] numArr = new int[is.length][];

      for (int num = 0; num < is.length; num++) {
         double dVal = Math.toRadians(is[num]);
         numArr[num] = new int[]{(int)Math.round(Math.cos(dVal) * f), 12 + (int)Math.round(Math.sin(dVal) * f)};
      }

      return numArr;
   }

   public static boolean matches(int i, int j) {
      for (int[] numArr : Zm) {
         if (Math.hypot(i - numArr[0], j - numArr[1]) < 11.0) {
            return true;
         }
      }

      return false;
   }

   public static float computeFloatAlt(int i, int j) {
      float fVal = i / 10.5F;
      float fVal2 = j / 8.5F;
      return fVal * fVal + fVal2 * fVal2 - 0.08F * computeFloat(i * 0.4F + 3.0F, j * 0.4F);
   }

   public static float computeFloat(int i, int j) {
      float fVal = (i - -16) / 11.0F;
      float fVal2 = (j - 15) / 10.0F;
      float fVal3 = (float)Math.sqrt(fVal * fVal + fVal2 * fVal2);
      return 2.4F * (1.0F - computeFloat(0.25F, 1.0F, fVal3));
   }

   public static float computeFloatNext(int i, int j) {
      double dVal = Math.hypot(i, j + 36);
      return (float)(30.0 * Math.pow(Math.max(0.0, 1.0 - dVal / 16.0), 1.35) * (0.8 + 0.4 * computeFloat(i * 0.3F, j * 0.3F + 3.0F)));
   }

   public static double computeDoubleAlt(int i) {
      return 1.4 * Math.sin((i - 8) / 5.5);
   }

   public static int computeInt(int i, int j) {
      int num = 94;

      while (num > 0 && (computeBlockState(i, num, j) == YZ || computeBlockState(i, num, j).isOf(Blocks.SNOW))) {
         num--;
      }

      return num;
   }

   public static void applyAlt(int i, int j) {
      if (computeBlockState(i, 24, j) != YZ) {
         applyAlt(i, 24, j, computeFloatMain(i, j + 5) < 0.72F ? Blocks.COBBLESTONE.getDefaultState() : Blocks.ANDESITE.getDefaultState(), 0);
      }
   }

   public static void apply(int i, int j, BlockState blockState) {
      BlockState state = computeBlockState(i, 24, j);
      if ((state.isOf(Blocks.SNOW_BLOCK) || state.isOf(Blocks.COBBLESTONE) || state.isOf(Blocks.ANDESITE)) && computeBlockState(i, 25, j) == YZ) {
         applyAlt(i, 25, j, blockState, 0);
      }
   }

   public static void apply(int i, int j, int k) {
      int num = computeInt(i, j);

      for (int num2 = 1; num2 <= 2; num2++) {
         applyAlt(i, num + num2, j, computeBlockState("stone_bricks"), k);
      }

      applyAlt(i, num + 3, j, Blocks.LANTERN.getDefaultState(), k);
   }

   public static void apply(int i, int j, List<float[]> list) {
      float fVal = Zo[0] - (i - 66);
      float fVal2 = Zo[1] - (j - 66);
      float fVal3 = (float)Math.hypot(fVal, fVal2);
      Zp = i;
      Zq = j;
      Zs = fVal / fVal3;
      Zt = fVal2 / fVal3;
      Zr = Math.abs(fVal) > Math.abs(fVal2) ? (fVal > 0.0F ? 1 : 3) : (fVal2 > 0.0F ? 0 : 2);
      Zu.clear();
      int num = i - 6;
      int num2 = i + 6;
      int num3 = j - 5;
      int num4 = j + 5;
      int num5 = 24;

      for (int num6 = j - 6; num6 <= j + 6; num6++) {
         for (int num7 = i - 6; num7 <= i + 6; num7++) {
            num5 = Math.max(num5, computeInt(num7, num6));
         }
      }

      num5 = Math.min(num5, 27);
      BlockState state = Blocks.COBBLESTONE.getDefaultState();
      BlockState state2 = computeBlockState("stone_bricks");
      BlockState state3 = computeBlockState("dark_oak_log");
      BlockState state4 = computeBlockState("white_terracotta");
      BlockState state5 = computeBlockState("dark_oak_planks");
      BlockState state6 = computeBlockState("honeycomb_block");
      BlockState state7 = computeBlockState("spruce_planks");
      BlockState state8 = computeBlockState("dark_oak_planks");
      BlockState state9 = computeBlockState("azalea_leaves");
      BlockState state10 = computeBlockState("spruce_slab");
      BlockState state11 = Blocks.LANTERN.getDefaultState();
      int num8 = num5 + 1;
      int num9 = num8 + 5;
      int num10 = num8 + 9;

      for (int num11 = num3 - 2; num11 <= num4 + 2; num11++) {
         for (int num12 = num - 2; num12 <= num2 + 2; num12++) {
            for (int num13 = num8; num13 <= num8 + 30; num13++) {
               apply(num12, num13, num11, YZ, 0);
            }
         }
      }

      for (int num14 = num3; num14 <= num4; num14++) {
         for (int num15 = num; num15 <= num2; num15++) {
            for (int num16 = 22; num16 < num8; num16++) {
               apply(num15, num16, num14, state, 0);
            }
         }
      }

      for (int num17 = num8; num17 < num10; num17++) {
         for (int num18 = num3; num18 <= num4; num18++) {
            for (int num19 = num; num19 <= num2; num19++) {
               boolean flag = num19 == num || num19 == num2;
               boolean flag2 = num18 == num3 || num18 == num4;
               if (flag || flag2) {
                  int num20 = flag2 ? num19 - num : num18 - num3;
                  BlockState state12 = num17 < num8 + 4
                     ? (flag && flag2 ? state : state2)
                     : (num17 == num8 + 4 ? state5 : ((!flag || !flag2) && num20 % 3 != 0 ? state4 : state3));
                  apply(num19, num17, num18, state12, 0);
               }
            }
         }
      }

      for (int num21 : new int[]{num8 + 1, num8 + 2, num9 + 1, num9 + 2}) {
         for (int num22 : new int[]{i - 4, i - 3, i + 3, i + 4}) {
            apply(num22, num21, num4, state6, 0);
            apply(num22, num21, num3, state6, 0);
         }

         for (int num23 : new int[]{j - 3, j - 2, j + 2, j + 3}) {
            apply(num, num21, num23, state6, 0);
            apply(num2, num21, num23, state6, 0);
         }
      }

      for (int num24 = i - 1; num24 <= i + 1; num24++) {
         apply(num24, num9 + 1, num4, state6, 0);
      }

      BlockState state13 = (BlockState)computeBlockState("spruce_door").with(DoorBlock.FACING, computeDirection(Direction.SOUTH));
      apply(i, num8, num4, state13, 0);
      apply(i, num8 + 1, num4, (BlockState)state13.with(DoorBlock.HALF, DoubleBlockHalf.UPPER), 0);

      for (int num25 = i - 1; num25 <= i + 1; num25++) {
         apply(num25, num8 + 3, num4 + 1, state10, 0);
      }

      apply(i - 2, num8 + 2, num4 + 1, state11, 0);
      apply(i + 2, num8 + 2, num4 + 1, state11, 0);
      apply(i, num8 + 2, num4 + 1, state9, 0);

      for (int num26 = num; num26 <= num2; num26++) {
         apply(num26, num8 + 4, num4 + 1, state9, 0);
      }

      int num27 = 0;

      while (true) {
         int num28 = num10 + num27;
         int num29 = num - 2 + num27;
         int num30 = num2 + 2 - num27;
         if (num29 > num30) {
            apply(i - 1, num10 + 2, num4, state6, 0);
            apply(i + 1, num10 + 2, num4, state6, 0);
            num27 = num2 - 3;
            num28 = num3 + 2;

            for (int num31 = num8; num31 <= num10 + 8; num31++) {
               apply(num27, num31, num28, state2, 0);
            }

            update();
            Zn.add(compute(num27 + 0.5F, num10 + 9.2F, num28 + 0.5F));
            float[] fValArr = compute(i + 0.5F, num8 + 1.5F, num4 + 2.2F);
            list.add(new float[]{fValArr[0], fValArr[1], fValArr[2], 0.0F});
            return;
         }

         for (int num32 = num3 - 1; num32 <= num4 + 1; num32++) {
            apply(num29, num28, num32, num30 - num29 <= 1 ? state8 : state7, 0);
            apply(num30, num28, num32, num30 - num29 <= 1 ? state8 : state7, 0);
            if (num32 == num3 || num32 == num4) {
               for (int num33 = num29 + 1; num33 < num30; num33++) {
                  apply(num33, num28, num32, num33 == i ? state3 : state4, 0);
               }
            }
         }

         num27++;
      }
   }

   public static long computeLong(int i, int j, int k) {
      return (long)(i + 512) << 40 | (long)(j + 512) << 20 | k + 512;
   }

   public static void apply(int i, int j, int k, BlockState blockState, int l) {
      Zu.put(computeLong(i - Zp, j, k - Zq), blockState);
   }

   public static void update() {
      float fVal = Zt;
      float fVal2 = -Zs;
      int num = Integer.MAX_VALUE;
      int num2 = Integer.MIN_VALUE;

      for (long longVal : Zu.keySet()) {
         int num3 = (int)(longVal >> 20 & 1048575L) - 512;
         num = Math.min(num, num3);
         num2 = Math.max(num2, num3);
      }

      for (int num4 = -9; num4 <= 9; num4++) {
         for (int num5 = -9; num5 <= 9; num5++) {
            int num6 = Math.round(num5 * fVal + num4 * fVal2);
            int num7 = Math.round(num5 * Zs + num4 * Zt);

            for (int num8 = num; num8 <= num2; num8++) {
               BlockState state = Zu.get(computeLong(num6, num8, num7));
               if (state != null) {
                  applyAlt(Zp + num5, num8, Zq + num4, state, 0);
               }
            }
         }
      }
   }

   public static float[] compute(float f, float g, float h) {
      float fVal = f - Zp - 0.5F;
      float fVal2 = h - Zq - 0.5F;
      return new float[]{Zp + 0.5F + fVal * Zt + fVal2 * Zs, g, Zq + 0.5F - fVal * Zs + fVal2 * Zt};
   }

   public static Direction computeDirection(Direction direction) {
      for (int num = 0; num < Zr; num++) {
         direction = direction.rotateYCounterclockwise();
      }

      return direction;
   }

   public static void apply(int i, int j) {
      BlockState state = computeBlockState("stone_bricks");
      BlockState state2 = computeBlockState("deepslate_tiles");
      BlockState state3 = computeBlockState("ochre_froglight");
      BlockState state4 = computeBlockState("polished_blackstone");
      BlockState state5 = computeBlockState("honeycomb_block");
      int num = 24;

      for (int num2 = 0; num2 < 5; num2++) {
         for (int num3 = 0; num3 < 5; num3++) {
            num = Math.max(num, computeInt(i + num3, j + num2));
         }
      }

      int num4 = num + 1;

      for (int num5 = 0; num5 < 5; num5++) {
         for (int num6 = 0; num6 < 5; num6++) {
            for (int num7 = 22; num7 < num4 + 15; num7++) {
               applyAlt(i + num6, num7, j + num5, state, 0);
            }
         }
      }

      for (int num8 : new int[]{num4 + 3, num4 + 4, num4 + 8, num4 + 9}) {
         applyAlt(i + 2, num8, j + 4, state5, 0);
         applyAlt(i + 4, num8, j + 2, state5, 0);
         applyAlt(i, num8, j + 2, state5, 0);
      }

      for (int num9 = -1; num9 <= 1; num9++) {
         for (int num10 = -1; num10 <= 1; num10++) {
            boolean flag = num9 == 0 && num10 >= 0 || num9 == 1 && num10 == 0;
            BlockState state6 = flag ? state4 : state3;
            int num11 = num4 + 12 + num10;
            applyAlt(i + 2 + num9, num11, j, state6, 0);
            applyAlt(i + 2 - num9, num11, j + 4, state6, 0);
            applyAlt(i, num11, j + 2 - num9, state6, 0);
            applyAlt(i + 4, num11, j + 2 + num9, state6, 0);
         }
      }

      for (int num12 = -1; num12 <= 5; num12++) {
         for (int num13 = -1; num13 <= 5; num13++) {
            if (num13 < 0 || num13 > 4 || num12 < 0 || num12 > 4) {
               applyAlt(i + num13, num4 + 14, j + num12, computeBlockState("stone_brick_slab"), 0);
            }
         }
      }

      int num14 = num4 + 15;

      for (int[] numArr : new int[][]{{0, 4, 2}, {1, 3, 3}, {2, 2, 4}}) {
         for (int num15 = 0; num15 < numArr[2]; num14++) {
            for (int num16 = numArr[0]; num16 <= numArr[1]; num16++) {
               for (int num17 = numArr[0]; num17 <= numArr[1]; num17++) {
                  applyAlt(i + num17, num14, j + num16, state2, 0);
               }
            }

            num15++;
         }
      }

      applyAlt(i + 2, num14, j + 2, computeBlockState("lightning_rod"), 0);
   }

   public static BlockState computeBlockState(String string) {
      return ((Block)Registries.BLOCK.get(Identifier.ofVanilla(string))).getDefaultState();
   }

   public static boolean matches(int i, int j, int k, int l) {
      for (int num = -l; num <= l; num++) {
         for (int num2 = -l; num2 <= l; num2++) {
            if (computeBlockState(i + num2, j, k + num) != YZ) {
               return true;
            }
         }
      }

      return false;
   }

   public static void apply(int i, int j, int k, boolean bl) {
      int num = 24;

      while (num < 95 && computeBlockState(i, num + 1, j) != YZ) {
         num++;
      }

      BlockState state = Blocks.SPRUCE_LOG.getDefaultState();
      BlockState state2 = Blocks.SPRUCE_LEAVES.getDefaultState();
      byte byteVal = 0;
      int num2 = num + k;

      for (int num3 = num + 1; num3 < num2; num3++) {
         applyAlt(i, num3, j, state, byteVal);
      }

      for (int num4 = num + (bl ? 4 : 2); num4 <= num2; num4++) {
         int num5 = num2 - num4;
         float fVal = (0.8F + num5 / 3 * 1.05F + num5 % 3 * 0.7F) * (bl ? 1.0F : 0.62F);
         int num6 = (int)Math.ceil(fVal);

         for (int num7 = -num6; num7 <= num6; num7++) {
            for (int num8 = -num6; num8 <= num6; num8++) {
               if (num8 * num8 + num7 * num7 <= fVal * fVal && computeBlockState(i + num8, num4, j + num7) == YZ) {
                  applyAlt(i + num8, num4, j + num7, state2, byteVal);
               }
            }
         }
      }
   }

   public static void updateAlt() {
      MinecraftClient minecraftClient2 = MinecraftClient.getInstance();
      BlockColors blockColors = minecraftClient2.getBlockColors();
      ArrayList list2 = new ArrayList();
      Random random2 = Random.create(42L);
      Direction[] dirArr = Direction.values();
      int num = 0;
      BufferAllocator bufferAllocator2 = new BufferAllocator(8388608);

      try {
         BufferBuilder bufferBuilder2 = computeBufferBuilder(bufferAllocator2);

         for (int num2 = 0; num2 < 96; num2++) {
            for (int num3 = 0; num3 < 132; num3++) {
               for (int num4 = 0; num4 < 132; num4++) {
                  BlockState state = Za[computeInt(num4, num2, num3)];
                  if (state != YZ) {
                     byte byteVal = Zb[computeInt(num4, num2, num3)];
                     int num5 = state.getLuminance() >= 10
                        ? 1
                        : (
                           state.isOf(Blocks.GLASS_PANE) || state.isOf(Blocks.HONEYCOMB_BLOCK)
                              ? 2
                              : (
                                 state.isOf(Blocks.CANDLE)
                                    ? 3
                                    : (state.isOf(Blocks.AZALEA_LEAVES) ? 11 : (!state.isOf(Blocks.BLUE_ICE) && !state.isOf(Blocks.PACKED_ICE) ? 0 : 9))
                              )
                        );
                     int num6 = num5 * 16 + (byteVal & 15);
                     list2.clear();
                     random2.setSeed(42L);
                     minecraftClient2.getBakedModelManager().getBlockModels().getModel(state).addParts(random2, list2);

                     for (BlockModelPart blockModelPart : (Iterable<BlockModelPart>)list2) {
                        for (int num7 = 0; num7 <= dirArr.length; num7++) {
                           Direction dir = num7 < dirArr.length ? dirArr[num7] : null;
                           if (dir == null
                              || Block.shouldDrawSide(
                                 state, computeBlockState(num4 + dir.getOffsetX(), num2 + dir.getOffsetY(), num3 + dir.getOffsetZ()), dir
                              )) {
                              for (BakedQuad bakedQuad : blockModelPart.getQuads(dir)) {
                                 int num8 = bakedQuad.hasTint() ? blockColors.getColor(state, null, null, bakedQuad.tintIndex()) : 16777215;
                                 if (Zg == null) {
                                    Zg = bakedQuad.sprite().getAtlasId();
                                 }

                                 Direction dir2 = bakedQuad.face();

                                 for (int num9 = 0; num9 < 4; num9++) {
                                    Vector3fc vector3fc = bakedQuad.getPosition(num9);
                                    float fVal = Zv[computeInt(num4, num2, num3, dir2, dir != null, vector3fc.x(), vector3fc.y(), vector3fc.z())];
                                    long longVal = bakedQuad.getTexcoords(num9);
                                    bufferBuilder2.vertex(num4 + vector3fc.x(), num2 + vector3fc.y(), num3 + vector3fc.z())
                                       .texture(Vector2f.getX(longVal), Vector2f.getY(longVal))
                                       .color((int)((num8 >> 16 & 0xFF) * fVal), (int)((num8 >> 8 & 0xFF) * fVal), (int)((num8 & 0xFF) * fVal), num6)
                                       .normal(dir2.getOffsetX(), dir2.getOffsetY(), dir2.getOffsetZ());
                                 }

                                 num++;
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

         num += computeInt(bufferBuilder2);
         num += computeIntNext(bufferBuilder2);
         num += computeIntAlt(bufferBuilder2);

         for (MenuComponent18.Entry mapEntry : Zf) {
            mapEntry.ZGAlt().close();
         }

         Zf.clear();
         Zf.add(compute(bufferBuilder2, Zg));
      } catch (Throwable err) {
         try {
            bufferAllocator2.close();
         } catch (Throwable err2) {
            err.addSuppressed(err2);
         }

         throw err;
      }

      bufferAllocator2.close();
      updateNext();
      System.out.println("[Kuro+] menu village: " + num + " faces, " + Zc.size() + " lights, " + ZA.size() + " villagers and animals");
   }

   public static BufferBuilder computeBufferBuilder(BufferAllocator bufferAllocator) {
      return new BufferBuilder(bufferAllocator, DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR_NORMAL);
   }

   public static MenuComponent18.Entry compute(BufferBuilder bufferBuilder, Identifier identifier) {
      BuiltBuffer builtBuffer = bufferBuilder.end();

      MenuComponent18.Entry mapEntry;
      try {
         GpuBuffer gpuBuffer = RenderSystem.getDevice().createBuffer(() -> "Kuro village", 32, builtBuffer.getBuffer());
         mapEntry = new MenuComponent18.Entry(gpuBuffer, builtBuffer.getDrawParameters().indexCount(), identifier);
      } catch (Throwable err) {
         if (builtBuffer != null) {
            try {
               builtBuffer.close();
            } catch (Throwable err2) {
               err.addSuppressed(err2);
            }
         }

         throw err;
      }

      if (builtBuffer != null) {
         builtBuffer.close();
      }

      return mapEntry;
   }

   public static void apply(int i, float f, float g, float h, float j, float k, float l, float m) {
      if (ZA.size() < 24) {
         boolean flag = computeBlockState((int)Math.floor(f + h * Math.cos(k)), 24, (int)Math.floor(g + h * Math.sin(k))).isOf(Blocks.DIRT_PATH);
         ZA.add(new float[]{f, g, h, j, k, l, m, 24.0F + (flag ? 0.9375F : 1.0F), i});
      }
   }

   public static void updateNext() {
      String str = "cow/temperate_cow";
      String str2 = "chicken/temperate_chicken";
      String[] strArr = new String[]{
         "villager/villager", "villager/type/snow", "villager/profession/farmer", "villager/profession/librarian", "villager/profession/cleric", str, str2
      };

      for (int num = 0; num < strArr.length; num++) {
         BufferAllocator bufferAllocator2 = new BufferAllocator(65536);

         try {
            BufferBuilder bufferBuilder2 = computeBufferBuilder(bufferAllocator2);
            boolean flag = false;

            for (int num2 = 0; num2 < ZA.size(); num2++) {
               int num3 = (int)ZA.get(num2)[8];
               if (num3 != 0 || num >= 5 || num >= 2 && num2 % 3 != num - 2) {
                  if (num3 == 1 && num == 5) {
                     apply(bufferBuilder2, num2);
                  } else {
                     if (num3 != 2 || num != 6) {
                        continue;
                     }

                     applyAlt(bufferBuilder2, num2);
                  }
               } else {
                  applyNext(bufferBuilder2, num2);
               }

               flag = true;
            }

            if (flag) {
               Zf.add(compute(bufferBuilder2, Identifier.ofVanilla("textures/entity/" + strArr[num] + ".png")));
            }
         } catch (Throwable err) {
            try {
               bufferAllocator2.close();
            } catch (Throwable err2) {
               err.addSuppressed(err2);
            }

            throw err;
         }

         bufferAllocator2.close();
      }
   }

   public static void applyNext(BufferBuilder bufferBuilder, int i) {
      apply(bufferBuilder, i, 3, 64, false, 0.0F, 0.0F, -4.0F, -10.0F, -4.0F, 8.0F, 10.0F, 8.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      apply(bufferBuilder, i, 3, 64, false, 32.0F, 0.0F, -4.0F, -10.0F, -4.0F, 8.0F, 10.0F, 8.0F, 0.51F, 0.0F, 0.0F, 0.0F, 0.0F);
      apply(bufferBuilder, i, 3, 64, false, 24.0F, 0.0F, -1.0F, -1.0F, -6.0F, 2.0F, 4.0F, 2.0F, 0.0F, 0.0F, -2.0F, 0.0F, 0.0F);
      apply(bufferBuilder, i, 0, 64, false, 16.0F, 20.0F, -4.0F, 0.0F, -3.0F, 8.0F, 12.0F, 6.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      apply(bufferBuilder, i, 0, 64, false, 0.0F, 38.0F, -4.0F, 0.0F, -3.0F, 8.0F, 20.0F, 6.0F, 0.5F, 0.0F, 0.0F, 0.0F, 0.0F);
      apply(bufferBuilder, i, 0, 64, false, 44.0F, 22.0F, -8.0F, -2.0F, -2.0F, 4.0F, 8.0F, 4.0F, 0.0F, 0.0F, 3.0F, -1.0F, -0.75F);
      apply(bufferBuilder, i, 0, 64, true, 44.0F, 22.0F, 4.0F, -2.0F, -2.0F, 4.0F, 8.0F, 4.0F, 0.0F, 0.0F, 3.0F, -1.0F, -0.75F);
      apply(bufferBuilder, i, 0, 64, false, 40.0F, 38.0F, -4.0F, 2.0F, -2.0F, 8.0F, 4.0F, 4.0F, 0.0F, 0.0F, 3.0F, -1.0F, -0.75F);
      apply(bufferBuilder, i, 1, 64, false, 0.0F, 22.0F, -2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, 0.0F, -2.0F, 12.0F, 0.0F, 0.0F);
      apply(bufferBuilder, i, 2, 64, true, 0.0F, 22.0F, -2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, 0.0F, 2.0F, 12.0F, 0.0F, 0.0F);
   }

   public static void apply(BufferBuilder bufferBuilder, int i) {
      float fVal = (float) (Math.PI / 2);
      apply(bufferBuilder, i, 3, 64, false, 0.0F, 0.0F, -4.0F, -4.0F, -6.0F, 8.0F, 8.0F, 6.0F, 0.0F, 0.0F, 4.0F, -8.0F, 0.0F);
      apply(bufferBuilder, i, 3, 64, false, 1.0F, 33.0F, -3.0F, 1.0F, -7.0F, 6.0F, 3.0F, 1.0F, 0.0F, 0.0F, 4.0F, -8.0F, 0.0F);
      apply(bufferBuilder, i, 3, 64, false, 22.0F, 0.0F, -5.0F, -5.0F, -5.0F, 1.0F, 3.0F, 1.0F, 0.0F, 0.0F, 4.0F, -8.0F, 0.0F);
      apply(bufferBuilder, i, 3, 64, false, 22.0F, 0.0F, 4.0F, -5.0F, -5.0F, 1.0F, 3.0F, 1.0F, 0.0F, 0.0F, 4.0F, -8.0F, 0.0F);
      apply(bufferBuilder, i, 0, 64, false, 18.0F, 4.0F, -6.0F, -10.0F, -7.0F, 12.0F, 18.0F, 10.0F, 0.0F, 0.0F, 5.0F, 2.0F, fVal);
      apply(bufferBuilder, i, 0, 64, false, 52.0F, 0.0F, -2.0F, 2.0F, -8.0F, 4.0F, 6.0F, 1.0F, 0.0F, 0.0F, 5.0F, 2.0F, fVal);
      apply(bufferBuilder, i, 1, 64, false, 0.0F, 16.0F, -2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, 0.0F, -4.0F, 12.0F, 7.0F, 0.0F);
      apply(bufferBuilder, i, 2, 64, true, 0.0F, 16.0F, -2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, 0.0F, 4.0F, 12.0F, 7.0F, 0.0F);
      apply(bufferBuilder, i, 2, 64, false, 0.0F, 16.0F, -2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, 0.0F, -4.0F, 12.0F, -5.0F, 0.0F);
      apply(bufferBuilder, i, 1, 64, true, 0.0F, 16.0F, -2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, 0.0F, 4.0F, 12.0F, -5.0F, 0.0F);
   }

   public static void applyAlt(BufferBuilder bufferBuilder, int i) {
      float fVal = (float) (Math.PI / 2);
      apply(bufferBuilder, i, 3, 32, false, 0.0F, 0.0F, -2.0F, -6.0F, -2.0F, 4.0F, 6.0F, 3.0F, 0.0F, 0.0F, 15.0F, -4.0F, 0.0F);
      apply(bufferBuilder, i, 3, 32, false, 14.0F, 0.0F, -2.0F, -4.0F, -4.0F, 4.0F, 2.0F, 2.0F, 0.0F, 0.0F, 15.0F, -4.0F, 0.0F);
      apply(bufferBuilder, i, 3, 32, false, 14.0F, 4.0F, -1.0F, -2.0F, -3.0F, 2.0F, 2.0F, 2.0F, 0.0F, 0.0F, 15.0F, -4.0F, 0.0F);
      apply(bufferBuilder, i, 0, 32, false, 0.0F, 9.0F, -3.0F, -4.0F, -3.0F, 6.0F, 8.0F, 6.0F, 0.0F, 0.0F, 16.0F, 0.0F, fVal);
      apply(bufferBuilder, i, 1, 32, false, 26.0F, 0.0F, -1.0F, 0.0F, -3.0F, 3.0F, 5.0F, 3.0F, 0.0F, -2.0F, 19.0F, 1.0F, 0.0F);
      apply(bufferBuilder, i, 2, 32, false, 26.0F, 0.0F, -1.0F, 0.0F, -3.0F, 3.0F, 5.0F, 3.0F, 0.0F, 1.0F, 19.0F, 1.0F, 0.0F);
      apply(bufferBuilder, i, 0, 32, false, 24.0F, 13.0F, 0.0F, 0.0F, -3.0F, 1.0F, 4.0F, 6.0F, 0.0F, -4.0F, 13.0F, 0.0F, 0.0F);
      apply(bufferBuilder, i, 0, 32, false, 24.0F, 13.0F, -1.0F, 0.0F, -3.0F, 1.0F, 4.0F, 6.0F, 0.0F, 4.0F, 13.0F, 0.0F, 0.0F);
   }

   public static void apply(
      BufferBuilder bufferBuilder,
      int i,
      int j,
      int k,
      boolean bl,
      float f,
      float g,
      float h,
      float l,
      float m,
      float n,
      float o,
      float p,
      float q,
      float r,
      float s,
      float t,
      float u
   ) {
      float fVal = h - q;
      float fVal2 = l - q;
      float fVal3 = m - q;
      float fVal4 = h + n + q;
      float fVal5 = l + o + q;
      float fVal6 = m + p + q;
      if (bl) {
         float fVal7 = fVal;
         fVal = fVal4;
         fVal4 = fVal7;
      }

      float[][] fValArr = new float[][]{
         {fVal, fVal2, fVal3},
         {fVal4, fVal2, fVal3},
         {fVal4, fVal5, fVal3},
         {fVal, fVal5, fVal3},
         {fVal, fVal2, fVal6},
         {fVal4, fVal2, fVal6},
         {fVal4, fVal5, fVal6},
         {fVal, fVal5, fVal6}
      };
      float fVal8 = f;
      float fVal9 = f + p;
      float fVal10 = f + p + n;
      float fVal11 = f + p + n + n;
      float fVal12 = f + p + n + p;
      float fVal13 = f + p + n + p + n;
      float fVal14 = g;
      float fVal15 = g + p;
      float fVal16 = g + p + o;
      int[][] numArr = new int[][]{{5, 4, 0, 1}, {2, 3, 7, 6}, {0, 4, 7, 3}, {1, 0, 3, 2}, {5, 1, 2, 6}, {4, 5, 6, 7}};
      float[][] fValArr2 = new float[][]{
         {fVal9, fVal14, fVal10, fVal15},
         {fVal10, fVal15, fVal11, fVal14},
         {fVal8, fVal15, fVal9, fVal16},
         {fVal9, fVal15, fVal10, fVal16},
         {fVal10, fVal15, fVal12, fVal16},
         {fVal12, fVal15, fVal13, fVal16}
      };
      float[][] fValArr3 = new float[][]{
         {0.0F, -1.0F, 0.0F}, {0.0F, 1.0F, 0.0F}, {bl ? 1.0F : -1.0F, 0.0F, 0.0F}, {0.0F, 0.0F, -1.0F}, {bl ? -1.0F : 1.0F, 0.0F, 0.0F}, {0.0F, 0.0F, 1.0F}
      };
      float fVal17 = (float)Math.cos(u);
      float fVal18 = (float)Math.sin(u);

      for (int num = 0; num < 6; num++) {
         float[] fValArr4 = fValArr3[num];
         float[] fValArr5 = fValArr2[num];

         for (int num2 = 0; num2 < 4; num2++) {
            float[] fValArr6 = fValArr[numArr[num][num2]];
            float fVal19 = fValArr6[1] * fVal17 - fValArr6[2] * fVal18 + s;
            float fVal20 = fValArr6[1] * fVal18 + fValArr6[2] * fVal17 + t;
            bufferBuilder.vertex(-(fValArr6[0] + r) / 16.0F, (24.0F - fVal19) / 16.0F, fVal20 / 16.0F)
               .texture((num2 != 0 && num2 != 3 ? fValArr5[0] : fValArr5[2]) / 64.0F, (num2 < 2 ? fValArr5[1] : fValArr5[3]) / k)
               .color(i, (int)(24.0F - s), (int)t + 128, 112 + j)
               .normal(-fValArr4[0], -(fValArr4[1] * fVal17 - fValArr4[2] * fVal18), fValArr4[1] * fVal18 + fValArr4[2] * fVal17);
         }
      }
   }

   public static double computeDouble(int i) {
      return 6.6 * (1.0 - i / 8.6);
   }

   public static double[] compute(int i, double d, double e) {
      double dVal = i == 7 ? 0.0 : computeDouble(i + 1) * 0.5;
      double dVal2 = 27.6 + i * 2.05;
      double dVal3 = dVal2 + (i == 7 ? 3.6 : 3.3);
      double dVal4 = Math.sin(d * 11.0 + i * 1.9);
      double dVal5 = (dVal + (computeDouble(i) - dVal) * Math.pow(e, 0.85)) * (1.0 + 0.09 * e * dVal4 + 0.04 * e * Math.sin(d * 23.0 + i));
      return new double[]{
         66.5 + Math.cos(d) * dVal5, dVal3 - (dVal3 - dVal2) * e - 0.35 * e * e * (0.5 + 0.5 * Math.sin(d * 11.0 + i * 1.9 + 1.2)), 66.5 + Math.sin(d) * dVal5
      };
   }

   public static void apply(BufferBuilder bufferBuilder, double[] ds, double d, double e, int i, int j, int k, int l, double f, double g, double h) {
      double dVal = Math.max(1.0E-6, Math.sqrt(f * f + g * g + h * h));
      bufferBuilder.vertex((float)ds[0], (float)ds[1], (float)ds[2])
         .texture((float)d, (float)e)
         .color(i, j, k, l * 16 + 1)
         .normal((float)(f / dVal), (float)(g / dVal), (float)(h / dVal));
   }

   public static int computeInt(BufferBuilder bufferBuilder) {
      int num = 0;

      for (int num2 = 0; num2 < 8; num2++) {
         int num3 = num2 * 16;
         int num4 = (int)(computeDouble(num2) * 32.0);
         double dVal = 3.3;
         double dVal2 = computeDouble(num2) - (num2 == 7 ? 0.0 : computeDouble(num2 + 1) * 0.5);

         for (int num5 = 0; num5 < 72; num5++) {
            for (int num6 = 0; num6 < 5; num6++) {
               for (int num7 = 0; num7 < 4; num7++) {
                  int num8 = num5 + (num7 != 1 && num7 != 2 ? 0 : 1);
                  int num9 = num6 + (num7 >= 2 ? 1 : 0);
                  double dVal3 = num8 * 2 * Math.PI / 72.0;
                  double dVal4 = num9 / 5.0;
                  apply(bufferBuilder, compute(num2, dVal3, dVal4), num8 / 72.0, dVal4, num3, num4, 0, 4, Math.cos(dVal3) * dVal, dVal2, Math.sin(dVal3) * dVal);
               }

               num++;
            }

            for (int num10 = 0; num10 < 4; num10++) {
               double dVal5 = (num5 + (num10 != 1 && num10 != 2 ? 0 : 1)) * 2 * Math.PI / 72.0;
               double[] dValArr = compute(num2, dVal5, 1.0);
               if (num10 >= 2) {
                  dValArr = new double[]{66.5 + Math.cos(dVal5) * computeDouble(num2) * 0.2, dValArr[1] + 1.3, 66.5 + Math.sin(dVal5) * computeDouble(num2) * 0.2};
               }

               apply(bufferBuilder, dValArr, 0.0, 1.0, num3, num4, 255, 4, 0.0, -1.0, 0.0);
            }

            num++;
         }

         int num11 = Math.max(3, (int)(computeDouble(num2) * 1.7));
         int[][] numArr = new int[][]{{215, 40, 45}, {240, 185, 70}, {90, 160, 255}, {225, 230, 240}};

         for (int num12 = 0; num12 < num11; num12++) {
            double dVal6 = num12 * 2 * Math.PI / num11 + num2 * 0.7 + computeFloatMain(num2 * 31 + num12, 3) * 0.5;
            double[] dValArr2 = compute(num2, dVal6, 0.86);
            double dVal7 = dValArr2[0] + Math.cos(dVal6) * 0.22;
            double dVal8 = dValArr2[1] - 0.42;
            double dVal9 = dValArr2[2] + Math.sin(dVal6) * 0.22;
            double dVal10 = 0.3 + 0.08 * computeFloatMain(num2 * 31 + num12, 7);
            int[] numArr2 = numArr[(num12 + num2) % numArr.length];

            for (int num13 = 0; num13 < 10; num13++) {
               for (int num14 = 0; num14 < 6; num14++) {
                  for (int num15 = 0; num15 < 4; num15++) {
                     double dVal11 = (num13 + (num15 != 1 && num15 != 2 ? 0 : 1)) * Math.PI / 5.0;
                     double dVal12 = (num14 + (num15 >= 2 ? 1 : 0)) * Math.PI / 6.0;
                     double dVal13 = Math.sin(dVal12) * Math.cos(dVal11);
                     double dVal14 = Math.cos(dVal12);
                     double dVal15 = Math.sin(dVal12) * Math.sin(dVal11);
                     apply(
                        bufferBuilder,
                        new double[]{dVal7 + dVal13 * dVal10, dVal8 + dVal14 * dVal10, dVal9 + dVal15 * dVal10},
                        0.0,
                        0.0,
                        numArr2[0],
                        numArr2[1],
                        numArr2[2],
                        6,
                        dVal13,
                        dVal14,
                        dVal15
                     );
                  }

                  num++;
               }
            }
         }
      }

      double dVal16 = 46.85;

      for (byte byteVal = -1; byteVal <= 1; byteVal += 2) {
         double[] dValArr3 = new double[]{66.5, dVal16, 66.5 + byteVal * 0.55};

         for (int num16 = 0; num16 < 10; num16++) {
            double dVal17 = num16 * Math.PI / 5.0;
            double dVal18 = (num16 + 1) * Math.PI / 5.0;
            double dVal19 = num16 % 2 == 0 ? 2.3 : 0.95;
            double dVal20 = num16 % 2 == 0 ? 0.95 : 2.3;
            double[] dValArr4 = new double[]{66.5 + Math.sin(dVal17) * dVal19, dVal16 + Math.cos(dVal17) * dVal19, 66.5};
            double[] dValArr5 = new double[]{66.5 + Math.sin(dVal18) * dVal20, dVal16 + Math.cos(dVal18) * dVal20, 66.5};
            double dVal21 = dValArr4[0] - dValArr3[0];
            double dVal22 = dValArr4[1] - dValArr3[1];
            double dVal23 = dValArr4[2] - dValArr3[2];
            double dVal24 = dValArr5[0] - dValArr3[0];
            double dVal25 = dValArr5[1] - dValArr3[1];
            double dVal26 = dValArr5[2] - dValArr3[2];
            double dVal27 = dVal22 * dVal26 - dVal23 * dVal25;
            double dVal28 = dVal23 * dVal24 - dVal21 * dVal26;
            double dVal29 = dVal21 * dVal25 - dVal22 * dVal24;
            if (dVal29 * byteVal < 0.0) {
               dVal27 = -dVal27;
               dVal28 = -dVal28;
               dVal29 = -dVal29;
            }

            apply(bufferBuilder, dValArr3, 0.0, 0.0, 255, 255, 255, 5, dVal27, dVal28, dVal29);
            apply(bufferBuilder, dValArr4, 0.0, 0.0, 255, 255, 255, 5, dVal27, dVal28, dVal29);
            apply(bufferBuilder, dValArr5, 0.0, 0.0, 255, 255, 255, 5, dVal27, dVal28, dVal29);
            apply(bufferBuilder, dValArr5, 0.0, 0.0, 255, 255, 255, 5, dVal27, dVal28, dVal29);
            num++;
         }
      }

      return num;
   }

   public static int computeIntNext(BufferBuilder bufferBuilder) {
      int num = 0;

      for (float[] fValArr : Zd) {
         double[] dValArr = new double[]{fValArr[0], fValArr[1] - fValArr[3], fValArr[2]};

         for (int num2 = 0; num2 < 4; num2++) {
            double dVal = num2 * Math.PI / 2.0 + 0.4;
            double dVal2 = dVal + (Math.PI / 2);
            double dVal3 = dVal + (Math.PI / 4);
            double[] dValArr2 = new double[]{fValArr[0] + Math.cos(dVal) * fValArr[4], fValArr[1], fValArr[2] + Math.sin(dVal) * fValArr[4]};
            double[] dValArr3 = new double[]{fValArr[0] + Math.cos(dVal2) * fValArr[4], fValArr[1], fValArr[2] + Math.sin(dVal2) * fValArr[4]};
            double dVal4 = Math.cos(dVal3);
            double dVal5 = Math.sin(dVal3);
            double dVal6 = fValArr[4] / fValArr[3];
            apply(bufferBuilder, dValArr2, 0.0, 0.0, 255, 255, 255, 8, dVal4, dVal6, dVal5);
            apply(bufferBuilder, dValArr3, 0.0, 0.0, 255, 255, 255, 8, dVal4, dVal6, dVal5);
            apply(bufferBuilder, dValArr, 0.0, 0.0, 255, 255, 255, 8, dVal4, dVal6, dVal5);
            apply(bufferBuilder, dValArr, 0.0, 0.0, 255, 255, 255, 8, dVal4, dVal6, dVal5);
            num++;
         }
      }

      return num;
   }

   public static int computeIntAlt(BufferBuilder bufferBuilder) {
      int num = 0;

      for (int num2 = 0; num2 < Zn.size(); num2++) {
         float[] fValArr = Zn.get(num2);

         for (int num3 = 0; num3 < 5; num3++) {
            int num4 = num3 * 51 + num2 * 37 & 0xFF;

            for (int num5 = 0; num5 < 3; num5++) {
               for (byte byteVal = -1; byteVal <= 1; byteVal += 2) {
                  for (int num6 = 0; num6 < 4; num6++) {
                     int[] numArr = new int[3];
                     numArr[num5] = byteVal;
                     numArr[(num5 + 1) % 3] = num6 != 1 && num6 != 2 ? -1 : 1;
                     numArr[(num5 + 2) % 3] = num6 >= 2 ? 1 : -1;
                     bufferBuilder.vertex(fValArr[0], fValArr[1], fValArr[2]).texture(0.0F, 0.0F).color(num4, 200, 200, 160).normal(numArr[0], numArr[1], numArr[2]);
                  }

                  num++;
               }
            }
         }
      }

      return num;
   }

   public static int computeInt(int i, int j, int k, Direction direction, boolean bl, float f, float g, float h) {
      int num = direction.getOffsetX();
      int num2 = direction.getOffsetY();
      int num3 = direction.getOffsetZ();
      if (bl) {
         i += num;
         j += num2;
         k += num3;
      }

      int num4 = num != 0 ? 0 : (f > 0.5F ? 1 : -1);
      int num5 = num != 0 ? (g > 0.5F ? 1 : -1) : 0;
      byte byteVal = 0;
      byte byteVal2 = 0;
      int num6 = num2 == 0 && num == 0 ? (g > 0.5F ? 1 : -1) : 0;
      int num7 = num3 != 0 ? 0 : (h > 0.5F ? 1 : -1);
      boolean flag = computeBlockState(i + num4, j + num5, k + byteVal).isOpaqueFullCube();
      boolean flag2 = computeBlockState(i + byteVal2, j + num6, k + num7).isOpaqueFullCube();
      return flag && flag2
         ? 0
         : 3 - (flag ? 1 : 0) - (flag2 ? 1 : 0) - (computeBlockState(i + num4 + byteVal2, j + num5 + num6, k + byteVal + num7).isOpaqueFullCube() ? 1 : 0);
   }

   public record Entry(GpuBuffer ZG, int ZH, Identifier ZI) {

      public GpuBuffer ZGAlt() {
         return this.ZG;
      }

      public int ZHAlt() {
         return this.ZH;
      }

      public Identifier ZIAlt() {
         return this.ZI;
      }
   }
}
