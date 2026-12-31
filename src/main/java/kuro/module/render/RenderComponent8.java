package kuro.module.render;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.EntityRenderManager;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;

public final class RenderComponent8 {
   public static final List<RenderComponent8.Entry> Ed = new CopyOnWriteArrayList<>();
   public static int Ee;

   public static boolean checkAlt() {
      return false;
   }

   public static void apply(LivingEntity livingEntity, float f, float g, float h, int i) {
      if (checkAlt() && check()) {
         if (MinecraftClient.getInstance().getEntityRenderDispatcher().getAndUpdateRenderState(livingEntity, f) instanceof LivingEntityRenderState livingEntityRenderState) {
            livingEntityRenderState.displayName = null;
            livingEntityRenderState.leashDatas = null;
            livingEntityRenderState.shadowPieces.clear();
            livingEntityRenderState.shadowRadius = 0.0F;
            livingEntityRenderState.onFire = false;
            livingEntityRenderState.outlineColor = 0;
            livingEntityRenderState.invisible = false;
            livingEntityRenderState.hurt = false;
            livingEntityRenderState.deathTime = 0.0F;
            if (livingEntityRenderState instanceof PlayerEntityRenderState playerEntityRenderState) {
               playerEntityRenderState.id = -1;
            }

            Ed.add(new RenderComponent8.Entry(livingEntityRenderState, Ee++, System.currentTimeMillis(), g, h, i));
         }
      }
   }

   public static RenderComponent8.Entry compute(EntityRenderState entityRenderState) {
      if (Ed.isEmpty()) {
         return null;
      }

      for (RenderComponent8.Entry mapEntry : Ed) {
         if (mapEntry.EfAlt() == entityRenderState) {
            return mapEntry;
         }
      }

      return null;
   }

   public static void apply(MatrixStack matrixStack, CameraRenderState cameraRenderState, OrderedRenderCommandQueue orderedRenderCommandQueue) {
      if (!Ed.isEmpty()) {
         long longVal = System.currentTimeMillis();
         Ed.removeIf(arg -> {
            if ((float)(longVal - arg.EhAlt()) < arg.EjAlt()) {
               return false;
            }

            apply(arg);
            return true;
         });
         EntityRenderManager entityRenderManager = MinecraftClient.getInstance().getEntityRenderDispatcher();
         Vec3d vec = cameraRenderState.pos;

         for (RenderComponent8.Entry mapEntry : Ed) {
            entityRenderManager.render(
               mapEntry.EfAlt(),
               cameraRenderState,
               mapEntry.EfAlt().x - vec.getX(),
               mapEntry.EfAlt().y - vec.getY(),
               mapEntry.EfAlt().z - vec.getZ(),
               matrixStack,
               orderedRenderCommandQueue
            );
         }
      }
   }

   public static void update() {
      Ed.clear();
   }

   public static void apply(RenderComponent8.Entry arg) {
   }

   public static boolean check() {
      return false;
   }

   public static Object computeObject(Identifier identifier, RenderComponent8.Entry arg) {
      return null;
   }

   public record Entry(LivingEntityRenderState Ef, int Eg, long Eh, float Ei, float Ej, int Ek) {

      public float computeFloat(long l) {
         return Math.clamp((float)(l - this.Eh) / this.Ei, 0.0F, 1.0F);
      }

      public LivingEntityRenderState EfAlt() {
         return this.Ef;
      }

      public int EkAlt() {
         return this.Eg;
      }

      public long EhAlt() {
         return this.Eh;
      }

      public float EjAlt() {
         return this.Ei;
      }

      public float getFloat() {
         return this.Ej;
      }

      public int getInt() {
         return this.Ek;
      }
   }
}
