package kuro.cosmetics.knife;

import kuro.core.track.TrackComponent2;
import kuro.core.track.TrackComponent4;
import kuro.core.track.TrackComponent5;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import org.joml.Vector3f;

public final class KnifeComponent3 {
   public static Hand Ir = Hand.MAIN_HAND;
   public static Arm Is = Arm.RIGHT;
   public static float It;

   public static void apply(AbstractClientPlayerEntity abstractClientPlayerEntity, Hand hand, float f, MatrixStack matrixStack) {
      matrixStack.push();
      Ir = hand;
      It = f;
      Is = hand == Hand.MAIN_HAND ? abstractClientPlayerEntity.getMainArm() : abstractClientPlayerEntity.getMainArm().getOpposite();
      TrackComponent5 trackComponent5 = TrackComponent5.get();
      if (trackComponent5 != null) {
         trackComponent5.apply(hand, Is, matrixStack);
      }
   }

   public static void apply(MatrixStack matrixStack) {
      matrixStack.pop();
   }

   public static void apply(MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue) {
      TrackComponent4 trackComponent4 = TrackComponent4.get();
      if (trackComponent4 != null) {
         Vector3f vector3f = matrixStack.peek().getPositionMatrix().transformPosition(0.0F, 0.28F, 0.0F, new Vector3f());
         vector3f.z -= 0.22F;
         float fVal = (float)(System.currentTimeMillis() % 1000000L) / 1000.0F;
         orderedRenderCommandQueue.submitCustom(
            new MatrixStack(), RenderLayers.debugQuads(), (entry, vertexConsumer) -> trackComponent4.apply(vertexConsumer, entry.getPositionMatrix(), vector3f, fVal)
         );
      }
   }

   public static boolean matches(
      LivingEntity livingEntity,
      ItemStack itemStack,
      ItemDisplayContext itemDisplayContext,
      MatrixStack matrixStack,
      OrderedRenderCommandQueue orderedRenderCommandQueue,
      int i
   ) {
      TrackComponent2 trackComponent2 = TrackComponent2.get();
      if (trackComponent2 == null || !trackComponent2.matches(itemStack)) {
         return false;
      }

      if (itemDisplayContext != ItemDisplayContext.FIRST_PERSON_RIGHT_HAND && itemDisplayContext != ItemDisplayContext.FIRST_PERSON_LEFT_HAND) {
         return false;
      }

      trackComponent2.apply(matrixStack, orderedRenderCommandQueue, Is, i, It, Ir == Hand.MAIN_HAND);
      return true;
   }
}
