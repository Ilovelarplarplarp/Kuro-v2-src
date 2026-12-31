package kuro.util.rotation;

import kuro.mixin.PalettedContainerAccessor;
import net.minecraft.world.chunk.PalettedContainer;
import net.minecraft.world.chunk.PalettedContainer.Data;

public final class RotationComponent3 {
   public static <T> RotationApi<T> compute(PalettedContainer<T> palettedContainer) {
      Data data = ((PalettedContainerAccessor)palettedContainer).kuroData();
      return (RotationApi<T>)(Object)data;
   }
}
