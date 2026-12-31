package kuro.neo.lambda.util;

import java.nio.file.Path;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.lambda.Lambda;
import org.jetbrains.annotations.NotNull;

public final class FolderRegistry {
   @NotNull
   public static final FolderRegistry REF = new FolderRegistry();

   @NotNull
   public final Path getPath() {
      Path filePath = Lambda.REF.getMinecraftClient().runDirectory.toPath();
      Intrinsics.checkNotNullExpressionValue(filePath, "");
      return filePath;
   }

   @NotNull
   public final Path getPathAlt() {
      Path filePath = this.getPath().resolve("neopathfinder");
      Intrinsics.checkNotNullExpressionValue(filePath, "");
      return filePath;
   }

   @NotNull
   public final Path getPathMain() {
      Path filePath = this.getPathAlt().resolve("cache");
      Intrinsics.checkNotNullExpressionValue(filePath, "");
      return filePath;
   }

   @NotNull
   public final Path getPathNext() {
      Path filePath = this.getPathAlt().resolve("pathing-dumps");
      Intrinsics.checkNotNullExpressionValue(filePath, "");
      return filePath;
   }
}
