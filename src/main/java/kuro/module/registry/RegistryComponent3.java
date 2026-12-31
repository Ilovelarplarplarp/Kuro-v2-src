package kuro.module.registry;

import dev.kuroplus.api.GameplayService;
import dev.kuroplus.api.GameplayService.Decision;
import java.time.Instant;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import kuro.core.cfg.CfgComponent9;
import kuro.event.KuroEvent6;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;

public abstract class RegistryComponent3 extends RegistryComponent4 {
   public static final long LONGVAL = 500000000L;
   public static final long LONGVALAlt = 750000000L;
   public final String text;
   public long longVal;
   public CompletableFuture<Decision> completableFuture;
   public long longValAlt;

   public RegistryComponent3(String string, String string2, RegistryMode arg, String string3) {
      super(string, string3, arg);
      this.text = string2;
   }

   public abstract RegistryComponent3.Entry get();

   @KuroEvent6
   public final void apply(CfgComponent9 arg) {
      if (arg.checkNext() && this.check_36() && this.completableFuture == null) {
         GameplayService gameplayService = RegistryComponent2.getGameplayService();
         if (gameplayService != null && this.mc.player != null && this.mc.world != null) {
            long longVal2 = System.nanoTime();
            if (this.longVal - longVal2 <= 0L) {
               RegistryComponent3.Entry mapEntry = this.get();
               if (mapEntry != null) {
                  this.longVal = longVal2 + 500000000L;
                  long longVal3 = this.longValAlt;
                  ClientPlayerEntity player2 = this.mc.player;
                  ClientWorld world2 = this.mc.world;
                  ClientPlayNetworkHandler clientPlayNetworkHandler = this.mc.getNetworkHandler();
                  this.completableFuture = gameplayService.decide(this.text, mapEntry.mapAlt()).toCompletableFuture();
                  this.completableFuture
                     .whenComplete(
                        (decision, throwable) -> this.mc
                           .execute(
                              () -> {
                                 this.completableFuture = null;
                                 if (throwable == null
                                    && decision != null
                                    && this.check_36()
                                    && this.longValAlt == longVal3
                                    && RegistryComponent2.getGameplayService() == gameplayService
                                    && player2 == this.mc.player
                                    && world2 == this.mc.world
                                    && clientPlayNetworkHandler == this.mc.getNetworkHandler()
                                    && System.nanoTime() - longVal2 < 750000000L
                                    && decision.expiresAt() > Instant.now().getEpochSecond()) {
                                    mapEntry.consumerAlt().accept(decision);
                                 }
                              }
                           )
                     );
               }
            }
         }
      }
   }

   @Override
   public void updateAlt() {
      this.longValAlt++;
   }

   public record Entry(Map<String, Object> map, Consumer<Decision> consumer) {

      public Map<String, Object> mapAlt() {
         return this.map;
      }

      public Consumer<Decision> consumerAlt() {
         return this.consumer;
      }
   }
}
