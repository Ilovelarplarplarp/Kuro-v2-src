package kuro.neo.lambda.context;

import kotlin.jvm.internal.Intrinsics;
import kuro.neo.lambda.config.blocks.PathingConfig;
import kuro.neo.lambda.config.blocks.PathingRenderConfig;
import kuro.neo.lambda.config.blocks.RotationConfig;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.world.ClientWorld;
import org.jetbrains.annotations.NotNull;

public final class AutomatedSafeContext implements SafeContext, Automated {
   @NotNull
   public final SafeContext ref;
   @NotNull
   public final Automated refAlt;

   public AutomatedSafeContext(@NotNull SafeContext arg, @NotNull Automated arg2) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      this.ref = arg;
      this.refAlt = arg2;
   }

   @NotNull
   public final SafeContext getMain() {
      return this.ref;
   }

   @NotNull
   public final Automated getNext() {
      return this.refAlt;
   }

   @NotNull
   @Override
   public MinecraftClient getMinecraftClient() {
      return this.ref.getMinecraftClient();
   }

   @NotNull
   @Override
   public ClientWorld getClientWorld() {
      return this.ref.getClientWorld();
   }

   @NotNull
   @Override
   public ClientPlayerEntity getClientPlayerEntity() {
      return this.ref.getClientPlayerEntity();
   }

   @NotNull
   @Override
   public ClientPlayerInteractionManager getClientPlayerInteractionManager() {
      return this.ref.getClientPlayerInteractionManager();
   }

   @NotNull
   @Override
   public ClientPlayNetworkHandler getClientPlayNetworkHandler() {
      return this.ref.getClientPlayNetworkHandler();
   }

   @NotNull
   @Override
   public RotationConfig getAlt() {
      return this.refAlt.getAlt();
   }

   @NotNull
   @Override
   public PathingConfig get() {
      return this.refAlt.get();
   }

   @NotNull
   @Override
   public PathingRenderConfig getSub() {
      return this.refAlt.getSub();
   }
}
