package kuro.core.time;

import kuro.core.cfg.CfgComponent9;
import kuro.core.tween.TweenComponent3;
import kuro.event.KuroEvent2;
import kuro.event.KuroEvent3;
import kuro.event.KuroEvent6;
import net.minecraft.client.MinecraftClient;

public final class TimeComponent2 {
   public static final TimeComponent2 REF = new TimeComponent2();
   public static final MinecraftClient MC = MinecraftClient.getInstance();
   public TimeComponent ref;

   public static TimeComponent2 get() {
      return REF;
   }

   public void applyAlt(TimeComponent arg) {
      this.ref = arg;
   }

   public TimeComponent getAlt() {
      return this.ref;
   }

   public boolean check() {
      return this.ref != null && !this.ref.checkSub();
   }

   public void apply(TimeComponent arg) {
      if (this.ref != null && this.ref.equals(arg)) {
         this.ref.applySub(true);
      }
   }

   @KuroEvent6(get = KuroEvent3.REFAlt)
   public void apply(CfgComponent9 arg) {
      if (arg.checkNext()) {
         TimeComponent timeComponent = this.ref;
         if (timeComponent != null && MC.player != null && MC.world != null) {
            timeComponent.update();
            if (timeComponent.checkSub()) {
               if (timeComponent.checkAux()) {
                  TimeComponent3.updateNext();
               } else {
                  TimeComponent3.update();
               }

               this.ref = null;
            } else {
               try {
                  timeComponent.updateAlt();
               } catch (RuntimeException err) {
                  TweenComponent3.apply("PlayerMovementTask failed, dropping task: " + err);
                  timeComponent.applySub(true);
                  this.ref = null;
               }
            }
         }
      }
   }

   static {
      KuroEvent2.REF.applyAlt(REF);
   }
}
