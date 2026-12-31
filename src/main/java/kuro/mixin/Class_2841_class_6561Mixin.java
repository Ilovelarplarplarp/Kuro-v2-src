package kuro.mixin;

import kuro.util.rotation.RotationApi;
import net.minecraft.util.collection.PaletteStorage;
import net.minecraft.world.chunk.Palette;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(targets = "net/minecraft/class_2841$class_6561")
public abstract class Class_2841_class_6561Mixin<T> implements RotationApi<T> {
   @Shadow
   @Final
   private PaletteStorage comp_118;
   @Shadow
   @Final
   private Palette<T> comp_119;

   @Override
   public PaletteStorage kuroStorage() {
      return this.comp_118;
   }

   @Override
   public Palette<T> kuroPalette() {
      return this.comp_119;
   }
}
