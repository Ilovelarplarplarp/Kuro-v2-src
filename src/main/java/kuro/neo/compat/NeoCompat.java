package kuro.neo.compat;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kuro.render.gui.GuiComponent27;
import net.minecraft.text.Text;
import net.minecraft.util.math.ChunkPos;
import org.jetbrains.annotations.NotNull;

public final class NeoCompat {
   @NotNull
   public static final NeoCompat REF = new NeoCompat();

   @JvmStatic
   public static final long computeLong(int i, int j) {
      return ChunkPos.toLong(i, j);
   }

   @JvmStatic
   public static final void apply(@NotNull Text text) {
      Intrinsics.checkNotNullParameter(text, "");
      GuiComponent27.apply(text);
   }
}
