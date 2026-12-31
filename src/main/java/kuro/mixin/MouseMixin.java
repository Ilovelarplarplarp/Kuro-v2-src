package kuro.mixin;

import kuro.core.cfg.CfgComponent12;
import kuro.core.io.IoApi;
import kuro.core.io.IoComponent2;
import kuro.core.perf.PerfComponent5;
import kuro.event.KuroEvent2;
import kuro.event.KuroEvent5;
import kuro.render.gl.GlComponent3;
import kuro.render.gui.GuiComponent18;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.Mouse;
import net.minecraft.client.input.MouseInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Mouse.class)
public class MouseMixin implements IoApi {
   @Shadow
   private double field_1789;
   @Shadow
   private double field_1787;
   @Shadow
   private boolean field_1784;
   @Unique
   private boolean kuro$away;
   @Unique
   private long kuro$lastMove = System.nanoTime();

   @Shadow
   private void method_1601(long l, MouseInput mouseInput, int i) {
   }

   @Override
   public void kuro$button(int i, int j) {
      this.method_1601(MinecraftClient.getInstance().getWindow().getHandle(), new MouseInput(i, 0), j);
   }

   @Inject(method = "method_55793", at = @At("HEAD"))
   private void kuro$mouseMovementPre(CallbackInfo callbackInfo) {
      long longVal = System.nanoTime();
      boolean flag = longVal - this.kuro$lastMove > 100000000L;
      this.kuro$lastMove = longVal;
      if (flag) {
         this.field_1789 = this.field_1787 = 0.0;
      }

      if (!MinecraftClient.getInstance().isWindowFocused()) {
         this.kuro$away = true;
         this.field_1789 = this.field_1787 = 0.0;
      } else if (this.kuro$away) {
         this.kuro$away = false;
         this.field_1784 = true;
         this.field_1789 = this.field_1787 = 0.0;
      }

      CfgComponent12 cfgComponent12 = new CfgComponent12(CfgComponent12.Mode.REF, this.field_1789, this.field_1787);
      KuroEvent2.REF.computeEvent(cfgComponent12);
      this.field_1789 = cfgComponent12.getDoubleAlt();
      this.field_1787 = cfgComponent12.getDouble();
   }

   @Inject(method = "method_1601", at = @At("HEAD"))
   private void onMouseClick(long l, MouseInput mouseInput, int i, CallbackInfo callbackInfo) {
      KuroEvent5.computeAlt(GlComponent3.computeIntAlt(mouseInput.button()), i);
   }

   @Inject(method = "method_1598", at = @At("HEAD"), cancellable = true)
   private void kuro$zoomScroll(long l, double d, double e, CallbackInfo callbackInfo) {
      if (!GuiComponent18.check() && IoComponent2.matches(e)) {
         callbackInfo.cancel();
      }
   }

   @Inject(method = "method_1612", at = @At("HEAD"), cancellable = true, require = 0)
   private void kuro$anchorHunterKeepReleased(CallbackInfo callbackInfo) {
      if (PerfComponent5.check()) {
         callbackInfo.cancel();
      }
   }
}
