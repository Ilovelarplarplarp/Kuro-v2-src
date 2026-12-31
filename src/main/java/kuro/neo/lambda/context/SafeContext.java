package kuro.neo.lambda.context;

import kotlin.jvm.internal.Intrinsics;
import kuro.neo.lambda.Lambda;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.world.ClientWorld;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface SafeContext {
   @NotNull
   SafeContext.Companion REF = SafeContext.Companion.REF;

   @NotNull
   MinecraftClient getMinecraftClient();

   @NotNull
   ClientWorld getClientWorld();

   @NotNull
   ClientPlayerEntity getClientPlayerEntity();

   @NotNull
   ClientPlayerInteractionManager getClientPlayerInteractionManager();

   @NotNull
   ClientPlayNetworkHandler getClientPlayNetworkHandler();

   final class Companion {
      public static final kuro.neo.lambda.context.SafeContext.Companion REF = new kuro.neo.lambda.context.SafeContext.Companion();

      @Nullable
      public final SafeContext get() {
         MinecraftClient minecraftClient = Lambda.REF.getMinecraftClient();
         ClientWorld world2 = minecraftClient.world;
         ClientWorld world3 = world2 instanceof ClientWorld ? world2 : null;
         if ((world2 instanceof ClientWorld ? world2 : null) == null) {
            return null;
         }

         ClientWorld world4 = world3;
         ClientPlayerEntity player2 = minecraftClient.player;
         ClientPlayerEntity player3 = player2 instanceof ClientPlayerEntity ? player2 : null;
         if ((player2 instanceof ClientPlayerEntity ? player2 : null) == null) {
            return null;
         }

         ClientPlayerEntity player4 = player3;
         if (minecraftClient.interactionManager == null) {
            return null;
         }

         ClientPlayerInteractionManager clientPlayerInteractionManager2 = minecraftClient.interactionManager;
         ClientPlayNetworkHandler clientPlayNetworkHandler2 = minecraftClient.getNetworkHandler();
         if (clientPlayNetworkHandler2 == null) {
            return null;
         }

         ClientPlayNetworkHandler clientPlayNetworkHandler3 = clientPlayNetworkHandler2;
         return new SafeContext.Companion.Part(world4, player4, clientPlayerInteractionManager2, clientPlayNetworkHandler3);
      }

      public static final class Part implements SafeContext {
      public net.minecraft.client.world.ClientWorld clientWorld;
      public net.minecraft.client.network.ClientPlayerEntity clientPlayerEntity;
      public net.minecraft.client.network.ClientPlayerInteractionManager clientPlayerInteractionManager;
      public net.minecraft.client.network.ClientPlayNetworkHandler clientPlayNetworkHandler;

         public Part(
            ClientWorld clientWorld,
            ClientPlayerEntity clientPlayerEntity,
            ClientPlayerInteractionManager clientPlayerInteractionManager,
            ClientPlayNetworkHandler clientPlayNetworkHandler
         ) {
            this.clientWorld = clientWorld;
            this.clientPlayerEntity = clientPlayerEntity;
            this.clientPlayerInteractionManager = clientPlayerInteractionManager;
            this.clientPlayNetworkHandler = clientPlayNetworkHandler;
         }

         @Override
         public MinecraftClient getMinecraftClient() {
            MinecraftClient world3 = MinecraftClient.getInstance();
            Intrinsics.checkNotNullExpressionValue(world3, "");
            return world3;
         }

         @Override
         public ClientWorld getClientWorld() {
            return this.clientWorld;
         }

         @Override
         public ClientPlayerEntity getClientPlayerEntity() {
            return this.clientPlayerEntity;
         }

         @Override
         public ClientPlayerInteractionManager getClientPlayerInteractionManager() {
            return this.clientPlayerInteractionManager;
         }

         @Override
         public ClientPlayNetworkHandler getClientPlayNetworkHandler() {
            return this.clientPlayNetworkHandler;
         }
      }
   }
}
