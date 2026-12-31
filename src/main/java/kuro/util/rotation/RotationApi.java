package kuro.util.rotation;

import net.minecraft.util.collection.PaletteStorage;
import net.minecraft.world.chunk.Palette;

public interface RotationApi<T> {
   PaletteStorage kuroStorage();

   Palette<T> kuroPalette();
}
