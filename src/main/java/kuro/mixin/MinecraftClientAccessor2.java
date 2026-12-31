package kuro.mixin;

import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(MinecraftClient.class)
public interface MinecraftClientAccessor2 {
   @Accessor("field_1771")
   int getMissTime();

   @Accessor("field_1771")
   void setMissTime(int i);

   @Accessor("field_1752")
   int getRightClickDelay();

   @Accessor("field_1752")
   void setRightClickDelay(int i);

   @Invoker("method_1583")
   void invokeStartUseItem();

   @Invoker("method_1536")
   boolean invokeStartAttack();
}
