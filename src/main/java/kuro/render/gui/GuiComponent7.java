package kuro.render.gui;

import kuro.mixin.MinecraftClientAccessor2;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

public final class GuiComponent7 {
   public static final MinecraftClient azc = MinecraftClient.getInstance();
   public static int azd = 0;

   public static boolean check() {
      return azd > 0;
   }

   public static void update() {
      if (azc.player != null && azc.interactionManager != null) {
         HitResult hitResult = azc.crosshairTarget;
         if (hitResult == null || hitResult.getType() != Type.MISS) {
            Vec3d vec = azc.player.getEyePos();
            azc.crosshairTarget = BlockHitResult.createMissed(vec, azc.player.getHorizontalFacing(), BlockPos.ofFloored(vec));
         }

         azd++;

         try {
            ((MinecraftClientAccessor2)azc).invokeStartUseItem();
         } finally {
            azd--;
            if (hitResult != null) {
               azc.crosshairTarget = hitResult;
            }
         }
      }
   }
}
