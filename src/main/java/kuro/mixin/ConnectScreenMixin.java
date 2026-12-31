package kuro.mixin;

import io.netty.channel.ChannelFuture;
import kuro.render.gui.GuiComponent18;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.multiplayer.ConnectScreen;
import net.minecraft.network.ClientConnection;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ConnectScreen.class)
public abstract class ConnectScreenMixin extends Screen {
   @Shadow
   private volatile boolean field_2409;
   @Shadow
   private ChannelFuture field_44971;
   @Shadow
   private volatile ClientConnection field_2411;
   @Shadow
   @Final
   private Screen field_2412;
   @Shadow
   @Final
   public static Text field_44970;

   protected ConnectScreenMixin(Text text) {
      super(text);
   }

   @Inject(method = "method_25422", at = @At("HEAD"), cancellable = true)
   private void kuro$escCancels(CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
      callbackInfoReturnable.setReturnValue(true);
   }

   public void close() {
      this.field_2409 = true;
      if (this.field_44971 != null) {
         this.field_44971.cancel(true);
         this.field_44971 = null;
      }

      if (this.field_2411 != null) {
         this.field_2411.disconnect(field_44970);
      }

      GuiComponent18.apply(this.field_2412);
   }
}
