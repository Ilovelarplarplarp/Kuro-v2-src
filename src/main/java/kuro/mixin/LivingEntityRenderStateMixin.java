package kuro.mixin;

import kuro.module.render.RenderComponent4;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(LivingEntityRenderState.class)
public class LivingEntityRenderStateMixin implements RenderComponent4.Contract {
   @Unique
   private RenderComponent4.Entry kuro$death;

   @Override
   public RenderComponent4.Entry kuro$death() {
      return this.kuro$death;
   }

   @Override
   public void kuro$death(RenderComponent4.Entry arg) {
      this.kuro$death = arg;
   }
}
