package kuro.mixin;

import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil.Key;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(KeyBinding.class)
public interface KeyBindingAccessor2 {
   @Accessor("field_1655")
   Key getKey();

   @Accessor("field_1661")
   int getClickCount();

   @Accessor("field_1661")
   void setClickCount(int i);
}
