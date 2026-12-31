package kuro.mixin;

import net.minecraft.entity.player.PlayerInventory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(PlayerInventory.class)
public interface PlayerInventoryAccessor {
   @Accessor("field_7545")
   int getSelected();

   @Accessor("field_7545")
   void setSelected(int i);
}
