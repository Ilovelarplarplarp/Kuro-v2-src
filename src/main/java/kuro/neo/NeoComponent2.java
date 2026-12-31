package kuro.neo;

import kuro.core.geom.GeomComponent;
import kuro.core.nav.NavComponent;
import kuro.core.net.NetApi;
import kuro.core.status.StatusComponent;
import kuro.neo.lambda.event.EventFlow;
import kuro.neo.lambda.event.events.ConnectionEvent;
import kuro.neo.lambda.event.events.TickEvent;
import kuro.neo.lambda.event.events.WorldEvent;
import kuro.neo.pathing.render.PathLines;
import kuro.ui.screen.ScreenComponent19;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents.Load;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents.Unload;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.StartTick;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.Disconnect;
import net.minecraft.client.MinecraftClient;

public final class NeoComponent2 {
   public static final String TEXT = "neopathfinder";
   public static boolean flag;

   public static MinecraftClient getMinecraftClient() {
      return MinecraftClient.getInstance();
   }

   public static synchronized void update() {
      if (!flag) {
         flag = true;
         GeomComponent.apply(StatusComponent.get()::apply);
         ClientTickEvents.END_CLIENT_TICK.register((EndTick)minecraftClient -> {
            if (minecraftClient.world != null && minecraftClient.player != null) {
               StatusComponent.get().updateMain();
            }
         });
         ClientTickEvents.START_CLIENT_TICK.register((StartTick)minecraftClient -> EventFlow.REF.apply(TickEvent.Pre.REF));
         ClientTickEvents.END_CLIENT_TICK.register((EndTick)minecraftClient -> EventFlow.REF.apply(TickEvent.Post.REF));
         ClientChunkEvents.CHUNK_LOAD.register((Load)(clientWorld, worldChunk) -> EventFlow.REF.apply(new WorldEvent.ChunkEvent.Load(worldChunk)));
         ClientChunkEvents.CHUNK_UNLOAD.register((Unload)(clientWorld, worldChunk) -> EventFlow.REF.apply(new WorldEvent.ChunkEvent.Unload(worldChunk)));
         ClientPlayConnectionEvents.DISCONNECT
            .register((Disconnect)(clientPlayNetworkHandler, minecraftClient) -> EventFlow.REF.apply(new ConnectionEvent.Disconnect(null)));
         ScreenComponent19.abK.add(PathLines::apply);
         NetApi.apply(NeoDriver.REF);
         ClientCommandRegistrationCallback.EVENT
            .register((ClientCommandRegistrationCallback)(commandDispatcher, commandRegistryAccess) -> NavComponent.apply(commandDispatcher));
      }
   }
}
