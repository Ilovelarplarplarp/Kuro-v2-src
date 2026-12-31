package kuro.neo.pathing.session;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.lambda.Lambda;
import net.minecraft.client.network.ClientPlayerEntity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class FlightPermissionHold {
   @NotNull
   public static final FlightPermissionHold mN = new FlightPermissionHold();
   @Nullable
   public static volatile ClientPlayerEntity mO;
   public static volatile int mP = Integer.MIN_VALUE;

   public final void update() {
      ClientPlayerEntity player2 = Lambda.REF.getMinecraftClient().player;
      if (player2 != null) {
         ClientPlayerEntity player3 = player2;
         mO = player3;
         mP = player3.age;
      }
   }

   @JvmStatic
   public static final boolean matches(@NotNull ClientPlayerEntity clientPlayerEntity) {
      Intrinsics.checkNotNullParameter(clientPlayerEntity, "");
      return clientPlayerEntity == mO && clientPlayerEntity.age == mP;
   }
}
