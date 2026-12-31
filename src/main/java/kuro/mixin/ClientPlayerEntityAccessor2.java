package kuro.mixin;

import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ClientPlayerEntity.class)
public interface ClientPlayerEntityAccessor2 {
   @Accessor("field_3935")
   int lambda$getTicksLeftToDoubleTapSprint();
}
