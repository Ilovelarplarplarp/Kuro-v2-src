package kuro.mixin;

import net.minecraft.client.network.ClientPlayerInteractionManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(ClientPlayerInteractionManager.class)
public interface ClientPlayerInteractionManagerAccessor {
   @Accessor("field_3721")
   int getCarriedIndex();

   @Accessor("field_3721")
   void setCarriedIndex(int i);

   @Invoker("method_2911")
   void invokeEnsureHasSentCarriedItem();
}
