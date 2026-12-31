package kuro.neo.lambda;

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.MinecraftClient;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class Lambda {
   @NotNull
   public static final Lambda REF = new Lambda();
   @NotNull
   public static final String TEXT = "λ";
   @NotNull
   public static final Logger LOGGER;

   @NotNull
   public final MinecraftClient getMinecraftClient() {
      MinecraftClient minecraftClient = MinecraftClient.getInstance();
      Intrinsics.checkNotNullExpressionValue(minecraftClient, "");
      return minecraftClient;
   }

   @NotNull
   public final Logger getLogger() {
      return LOGGER;
   }

   static {
      Logger logger = LoggerFactory.getLogger("NeoPathfinder");
      Intrinsics.checkNotNullExpressionValue(logger, "");
      LOGGER = logger;
   }
}
