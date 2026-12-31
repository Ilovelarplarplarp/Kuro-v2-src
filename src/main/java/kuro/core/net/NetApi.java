package kuro.core.net;

import net.minecraft.entity.LivingEntity;

public interface NetApi {
   void apply(LivingEntity livingEntity, boolean bl);

   void update();

   boolean check();

   static NetApi get() {
      return NetApi.Part.ref;
   }

   static void apply(NetApi arg) {
      NetApi.Part.ref = arg;
   }

   final class Part {
      public static volatile NetApi ref;
   }
}
