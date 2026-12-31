package kuro;

import kuro.module.render.RenderComponent14;
import kuro.module.render.RenderComponent19;
import kuro.module.render.RenderComponent3;
import kuro.module.render.RenderComponent4;
import kuro.module.render.RenderComponent8;
import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.MixinEnvironment;

public final class KuroBootstrap {
   public static void update() {
      try {
         MixinEnvironment.getCurrentEnvironment().audit();
         System.out.println("[Kuro+] SELFTEST mixins applied");
      } catch (Throwable err) {
         apply("mixin audit", err);
      }

      Thread thread = new Thread(() -> {
         try {
            Thread.sleep(25000L);
         } catch (InterruptedException elem) {
         }

         MinecraftClient elem2 = MinecraftClient.getInstance();
         elem2.execute(() -> {
            try {
               RenderComponent4.update();
               RenderComponent19.update();
               RenderComponent3.update();
               if (RenderComponent8.checkAlt() && !RenderComponent8.check()) {
                  throw new IllegalStateException("spirit shader did not compile");
               }

               if (!RenderComponent14.check()) {
                  throw new IllegalStateException("atmosphere shaders did not compile");
               }

               System.out.println("[Kuro+] SELFTEST OK");
            } catch (Throwable err2) {
               apply("shaders", err2);
            }

            elem2.scheduleStop();
         });
      }, "kuro-selftest");
      thread.setDaemon(true);
      thread.start();
   }

   public static void apply(String string, Throwable throwable) {
      System.out.println("[Kuro+] SELFTEST FAILED: " + string);
      throwable.printStackTrace(System.out);
   }
}
