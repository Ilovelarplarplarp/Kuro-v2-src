package kuro.module.render;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import kuro.module.registry.RegistryComponent;
import kuro.module.world.WorldComponent;
import kuro.render.gui.GuiComponent27;
import kuro.render.gui.GuiComponent30;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.MappableRingBuffer;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.render.BufferBuilderStorage;
import net.minecraft.client.render.command.RenderDispatcher;
import net.minecraft.client.render.entity.EntityRenderManager;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;

public final class RenderComponent11 {
   public static final float ER = 300.0F;
   public static final int ES = 128;
   public static SimpleFramebuffer Dw;
   public static Object Cs;
   public static MappableRingBuffer Ct;
   public static boolean Cu;
   public static volatile boolean Dv;
   public static LivingEntity ET;
   public static float EU;
   public static long EV;
   public static volatile float EW = 0.5F;
   public static volatile float EX = 1.0F;
   public static volatile float EY = 0.0F;
   public static volatile float EZ = 0.0F;
   public static final Matrix4f Fa = new Matrix4f();
   public static final Matrix4f Fb = new Matrix4f();

   public static Framebuffer getFramebuffer() {
      return Dw;
   }

   public static float getFloat() {
      return EW;
   }

   public static float getFloatMain() {
      return EX;
   }

   public static float getFloatNext() {
      return EY;
   }

   public static float getFloatAlt() {
      return EZ;
   }

   public static boolean check() {
      if (Cu) {
         return false;
      }

      WorldComponent worldComponent = RegistryComponent.REF.compute(WorldComponent.class);
      if (worldComponent != null && worldComponent.check_36() && worldComponent.refMain.getBoolean()) {
         return true;
      }

      ET = null;
      EU = 0.0F;
      EZ = 0.0F;
      return false;
   }

   public static void apply(Framebuffer framebuffer, RenderDispatcher renderDispatcher, BufferBuilderStorage bufferBuilderStorage) {
      if (!Cu && framebuffer != null) {
         MinecraftClient minecraftClient = MinecraftClient.getInstance();
         if (minecraftClient.player != null && minecraftClient.world != null && minecraftClient.gameRenderer != null) {
            WorldComponent worldComponent = RegistryComponent.REF.compute(WorldComponent.class);
            if (worldComponent != null && worldComponent.check_36() && worldComponent.refMain.getBoolean()) {
               long longVal = System.currentTimeMillis();
               float fVal = EV == 0L ? 16.0F : Math.min(80.0F, Math.max(0.0F, (float)(longVal - EV)));
               EV = longVal;
               LivingEntity living = worldComponent.getLivingEntity();
               if (living != null && living.isAlive() && !living.isRemoved()) {
                  ET = living;
                  EU = Math.min(1.0F, EU + fVal / 300.0F);
               } else {
                  EU = Math.max(0.0F, EU - fVal / 300.0F);
                  if (EU <= 0.001F) {
                     ET = null;
                     EZ = 0.0F;
                     return;
                  }
               }

               LivingEntity living2 = ET;
               if (living2 != null && !living2.isRemoved()) {
                  CameraRenderState cameraRenderState = GuiComponent30.getCameraRenderState();
                  Matrix4f mat = GuiComponent30.getMatrix4f();
                  Matrix4f mat2 = GuiComponent30.getMatrix4fAlt();
                  Vec3d vec = GuiComponent30.getVec3d();
                  if (cameraRenderState != null && vec != null && mat != null && mat2 != null) {
                     try {
                        if (getObject() == null) {
                           return;
                        }

                        Dw = RenderComponent6.computeSimpleFramebuffer(Dw, "Kuro target scan", framebuffer, true);
                        RenderComponent6.apply(Dw);
                        GpuTextureView gpuTextureView = RenderSystem.outputColorTextureOverride;
                        GpuTextureView gpuTextureView2 = RenderSystem.outputDepthTextureOverride;
                        Matrix4fStack matrix4fStack = RenderSystem.getModelViewStack();
                        matrix4fStack.pushMatrix();
                        matrix4fStack.identity();
                        RenderSystem.outputColorTextureOverride = Dw.getColorAttachmentView();
                        RenderSystem.outputDepthTextureOverride = Dw.getDepthAttachmentView();

                        try {
                           float fVal2 = minecraftClient.getRenderTickCounter().getTickProgress(true);
                           EntityRenderManager entityRenderManager = minecraftClient.getEntityRenderDispatcher();
                           EntityRenderState entityRenderState = entityRenderManager.getAndUpdateRenderState(living2, fVal2);
                           entityRenderState.outlineColor = 0;
                           MatrixStack matrixStack = new MatrixStack();
                           matrixStack.peek().getPositionMatrix().set(mat2);
                           double dVal = entityRenderState.x - vec.x;
                           double dVal2 = entityRenderState.y - vec.y;
                           double dVal3 = entityRenderState.z - vec.z;
                           entityRenderManager.render(entityRenderState, cameraRenderState, dVal, dVal2, dVal3, matrixStack, renderDispatcher.getQueue());
                           renderDispatcher.render();
                           bufferBuilderStorage.getEntityVertexConsumers().draw();
                        } finally {
                           RenderSystem.outputColorTextureOverride = gpuTextureView;
                           RenderSystem.outputDepthTextureOverride = gpuTextureView2;
                           matrix4fStack.popMatrix();
                        }

                        float fVal3 = minecraftClient.getRenderTickCounter().getTickProgress(true);
                        Fa.set(mat).mul(mat2);
                        Fb.set(Fa).invert();
                        Vec3d vec2 = GuiComponent30.computeVec3d(living2, fVal3);
                        float fVal4 = (float)(vec2.x - vec.x);
                        float fVal5 = (float)(vec2.y - vec.y);
                        float fVal6 = (float)(vec2.z - vec.z);
                        float fVal7 = Math.max(0.2F, living2.getHeight());
                        double dVal4 = (minecraftClient.player.age + fVal3) / 20.0 * Math.max(0.1, worldComponent.refSub.getDoubleMain());
                        double dVal5 = dVal4 % 2.0 * 0.5 * (Math.PI * 2);
                        float fVal8 = fVal7 * 0.5F + 0.1F;
                        float fVal9 = fVal5 + fVal7 * 0.5F + (float)Math.sin(dVal5) * fVal8;
                        float fVal10 = (float)Math.cos(dVal5);
                        float fVal11 = fVal10 > 0.0F ? 1.0F : -1.0F;
                        float fVal12 = Math.abs(fVal10);
                        float fVal13 = (float)(dVal4 % (Math.PI * 10));
                        float fVal14 = 1.0F - (1.0F - EU) * (1.0F - EU) * (1.0F - EU);
                        EW = Math.clamp(0.5F + 0.5F * (float)Math.sin(dVal5), 0.0F, 1.0F);
                        EX = fVal11;
                        EY = fVal12;
                        EZ = fVal14;
                        int num = worldComponent.getIntAlt() | 0xFF000000;
                        float fVal15 = (num >> 16 & 0xFF) / 255.0F;
                        float fVal16 = (num >> 8 & 0xFF) / 255.0F;
                        float fVal17 = (num & 0xFF) / 255.0F;
                        float fVal18 = worldComponent.refExtra.getFloat();
                        float fVal19 = RenderComponent6.check() ? 1.0F : 0.0F;
                        float fVal20 = worldComponent.refCore.getBoolean() ? 1.0F : 0.0F;
                        float fVal21 = 0.0F;
                        RenderComponent6.apply(Ct, std140Builder -> {
                           std140Builder.putMat4f(Fb);
                           std140Builder.putVec4(fVal15, fVal16, fVal17, fVal18);
                           std140Builder.putVec4(fVal4, fVal5, fVal6, fVal9);
                           std140Builder.putVec4(fVal11, fVal12, fVal13, fVal14);
                           std140Builder.putVec4(fVal19, fVal20, fVal21, 0.0F);
                        });
                        RenderComponent6.apply(
                           "Kuro target scan",
                           Cs,
                           framebuffer,
                           "TargetScanConfig",
                           Ct,
                           new RenderComponent6.Entry("TargetSampler", Dw, false, true),
                           new RenderComponent6.Entry("DepthSampler", Dw, true, false),
                           new RenderComponent6.Entry("WorldDepthSampler", framebuffer, true, false)
                        );
                     } catch (Throwable err) {
                        apply(err);
                     }
                  }
               }
            } else {
               ET = null;
               EU = 0.0F;
            }
         }
      }
   }

   public static Object getObject() {
      if (Cs == null && !Cu) {
         Object obj = RenderComponent6.computeObjectAlt(
            "pipeline/target_scan", "post/target_scan", "TargetScanConfig", "TargetSampler", "DepthSampler", "WorldDepthSampler"
         );
         if (obj == null) {
            apply(new IllegalStateException("target_scan shader did not compile"));
            return null;
         }

         Cs = obj;
         Ct = RenderComponent6.computeMappableRingBuffer("Kuro target scan config", 128);
      }

      return Cs;
   }

   public static void apply(Throwable throwable) {
      if (!Cu) {
         Cu = true;
         GuiComponent27.applyAlt("Target Scan turned off: " + throwable);
      }
   }

   public static void update() {
      ET = null;
      EU = 0.0F;
      EZ = 0.0F;
      Cu = false;
      if (Dw != null) {
         Dw.delete();
         Dw = null;
      }
   }
}
