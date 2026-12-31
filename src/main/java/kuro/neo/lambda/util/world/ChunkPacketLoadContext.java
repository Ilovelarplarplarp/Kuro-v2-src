package kuro.neo.lambda.util.world;

import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

public final class ChunkPacketLoadContext {
   @NotNull
   public static final ChunkPacketLoadContext REF = new ChunkPacketLoadContext();

   @JvmStatic
   public static final boolean check() {
      return false;
   }
}
