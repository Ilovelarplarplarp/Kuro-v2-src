package kuro.core.io;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Box;

public final class IoComponent {
   public static final double VALUE = 1.8;
   public static IoComponent.Contract ref;

   public static void apply(IoComponent.Contract arg) {
      ref = arg;
   }

   public static Box computeBox(Entity entity) {
      Box box = entity.getBoundingBox().expand(entity.getTargetingMargin());
      if (ref != null && ref.checkMain()) {
         MinecraftClient minecraftClient = MinecraftClient.getInstance();
         if (minecraftClient.player == null) {
            return box;
         }

         if (ref.checkNext() && !(entity instanceof PlayerEntity)) {
            return box;
         }

         if (!ref.matches(entity)) {
            return box;
         }

         if (minecraftClient.player.squaredDistanceTo(entity) > Math.pow(ref.getDoubleSub(), 2.0)) {
            return box;
         }

         Box box2 = entity.getBoundingBox();
         if (ref.checkAlt() && entity instanceof PlayerEntity player2 && player2.isGliding()) {
            box2 = new Box(box2.minX, box2.minY, box2.minZ, box2.maxX, box2.minY + 1.8, box2.maxZ);
         }

         Box box3 = box2.expand(entity.getTargetingMargin());
         if (ref.check()) {
            double dVal = ref.getDouble();
            return box3.expand(dVal, dVal, dVal);
         } else {
            return box3.expand(ref.getDoubleAlt(), ref.getDoubleNext(), ref.getDoubleMain());
         }
      } else {
         return box;
      }
   }

   public interface Contract {
      boolean checkMain();

      boolean checkNext();

      boolean matches(Entity entity);

      double getDoubleSub();

      boolean checkAlt();

      boolean check();

      double getDouble();

      double getDoubleAlt();

      double getDoubleNext();

      double getDoubleMain();
   }
}
