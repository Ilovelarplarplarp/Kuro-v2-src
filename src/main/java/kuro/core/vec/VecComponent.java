package kuro.core.vec;

import java.util.ArrayList;
import java.util.Arrays;
import kuro.core.cfg.CfgComponent12;
import kuro.core.cfg.CfgComponent13;
import kuro.core.err.ErrComponent;
import kuro.core.err.ErrComponent2;
import kuro.core.err.ErrComponent3;
import kuro.core.perf.PerfComponent;
import kuro.core.perf.PerfComponent4;
import kuro.core.perf.PerfComponent5;
import kuro.core.world.WorldComponent;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent5;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent2;
import kuro.event.KuroEvent6;
import kuro.module.combat.hunter.HunterComponent;
import kuro.module.combat.hunter.IdleModule;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gui.DebugModule;
import kuro.render.gui.GuiComponent18;
import kuro.render.gui.GuiComponent3;
import kuro.ui.screen.RegionmapModule;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents;
import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents.Game;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.Disconnect;
import net.minecraft.client.MinecraftClient;

public final class VecComponent extends RegistryComponent4 {
   public final ErrComponent ref = new ErrComponent();
   public final PerfComponent4 refAlt = new PerfComponent4(this.ref);
   public final PerfComponent5 refNext = new PerfComponent5(this.ref, this.refAlt);
   public final WorldComponent5 refMain = new WorldComponent5("RTP Command", "Command that teleports you somewhere random", "rtp");
   public final WorldComponent10 refSub = new WorldComponent10(
      "RTP Menu Slot", "Slot to click if the RTP command opens a menu; -1 for none", -1.0, -1.0, 53.0, 1.0
   );
   public final WorldComponent10 refExtra = new WorldComponent10("RTP Retry", "Seconds to wait before trying RTP again", 12.0, 3.0, 120.0, 1.0);
   public final WorldComponent10 refCore = new WorldComponent10("Max Distance", "How far away an anchor can be", 96.0, 8.0, 256.0, 1.0);
   public final WorldComponent10 refAux = new WorldComponent10("Max Depth", "How deep underground to look", 40.0, 0.0, 128.0, 1.0);
   public final WorldComponent8 ref_8 = new WorldComponent8("Dig Through", "Mine through blocks in the way", true);
   public final WorldComponent8 ref_9 = new WorldComponent8("Pillar Up", "Build up to reach anchors above", true);
   public final WorldComponent5 ref_10 = new WorldComponent5(
      "Pillar Blocks",
      "Blocks used to pillar, separated by commas",
      "minecraft:cobblestone, minecraft:cobbled_deepslate, minecraft:deepslate, minecraft:stone, minecraft:dirt, minecraft:netherrack"
   );
   public final WorldComponent8 ref_11 = new WorldComponent8("Waypoint", "Marker on the anchor being hunted", true);
   public final WorldComponent8 ref_12 = new WorldComponent8("Inventory HUD", "Show the inventory on the HUD card", true);
   public final WorldComponent8 ref_13 = new WorldComponent8("Player Logout", "Log out when a player comes near", true);
   public final WorldComponent10 ref_14 = new WorldComponent10("Player Range", "How near a player has to be", 64.0, 8.0, 256.0, 1.0);
   public final WorldComponent8 ref_15 = new WorldComponent8("Damage Logout", "Log out after being hit", true);
   public final WorldComponent10 ref_16 = new WorldComponent10("Damage Hits", "Hits before logging out", 3.0, 1.0, 10.0, 1.0);
   public final WorldComponent8 ref_17 = new WorldComponent8("Mob Escape", "Get away from mobs attacking you", true);
   public final WorldComponent10 ref_18 = new WorldComponent10("Logout Health", "Log out at or below this health; 0 for never", 8.0, 0.0, 19.0, 1.0);
   public final WorldComponent8 ref_19 = new WorldComponent8("Logout When Full", "Log out when the inventory is full", true);
   public final WorldComponent10 ref_20 = new WorldComponent10("Eat At Hunger", "Eat at or below this hunger while hunting", 14.0, 1.0, 19.0, 1.0);
   public final WorldComponent8 ref_21 = new WorldComponent8("Session Timer", "Stop after a set time", false);
   public final WorldComponent10 ref_22 = new WorldComponent10("Session Hours", "How long a session lasts", 2.0, 0.0, 48.0, 0.25);
   public final WorldComponent8 ref_23 = new WorldComponent8("Session Loop", "Take a break, then reconnect and carry on", false);
   public final WorldComponent10 ref_24 = new WorldComponent10("Break Minutes", "How long each break lasts", 15.0, 1.0, 1440.0, 1.0);
   public final WorldComponent8 ref_25 = new WorldComponent8("Auto Sell", "Sell when the inventory fills up", true);
   public final WorldComponent5 ref_26 = new WorldComponent5("Sell Command", "Command that opens the sell menu", "sell");
   public final WorldComponent8 ref_27 = new WorldComponent8("Auto Buy", "Buy supplies on the auction house (not part of this build)", false);
   public final WorldComponent8 ref_28 = new WorldComponent8("Auto Sprint", "Always sprint while not hunting", false);
   public final WorldComponent8 ref_29 = new WorldComponent8("Auto Eat", "Eat when hungry while not hunting", false);
   public final WorldComponent10 ref_30 = new WorldComponent10("Auto Eat Hunger", "Eat at or below this hunger", 14.0, 1.0, 19.0, 1.0);
   public final WorldComponent8 ref_31 = new WorldComponent8("Restore Slot", "Switch back after eating", true);
   public final WorldComponent8 ref_32 = new WorldComponent8("Auto Mine", "Keep mining the block you look at", false);
   public final WorldComponent8 ref_33 = new WorldComponent8("Tool Saver", "Stop mining when the tool is nearly broken", true);
   public final WorldComponent10 ref_34 = new WorldComponent10("Tool Saver Durability", "Uses left at which to stop", 10.0, 1.0, 100.0, 1.0);
   public final WorldComponent ref_35 = new WorldComponent("Release Mouse Key", "Frees the mouse while it hunts", 297);
   public final WorldComponent ref_36 = new WorldComponent("Force RTP Key", "Teleports somewhere new now", 296);
   public boolean flag;
   public boolean flagAlt;
   public long longVal;

   public VecComponent() {
      super("Anchor Hunter", "Finds, travels to and mines respawn anchors", RegistryMode.REFAlt, 298);
      this.ref_14.compute(this.ref_13::getBoolean);
      this.ref_16.compute(this.ref_15::getBoolean);
      this.ref_22.compute(this.ref_21::getBoolean);
      this.ref_23.compute(this.ref_21::getBoolean);
      this.ref_24.compute(() -> this.ref_21.getBoolean() && this.ref_23.getBoolean());
      this.ref_26.compute(this.ref_25::getBoolean);
      this.ref_30.compute(this.ref_29::getBoolean);
      this.ref_31.compute(this.ref_29::getBoolean);
      this.ref_33.compute(this.ref_32::getBoolean);
      this.ref_34.compute(() -> this.ref_32.getBoolean() && this.ref_33.getBoolean());
      this.ref_10.compute(this.ref_9::getBoolean);
      this.apply(
         this.refMain,
         this.refSub,
         this.refExtra,
         this.refCore,
         this.refAux,
         this.ref_8,
         this.ref_9,
         this.ref_10,
         this.ref_11,
         this.ref_12,
         this.ref_13,
         this.ref_14,
         this.ref_15,
         this.ref_16,
         this.ref_17,
         this.ref_18,
         this.ref_19,
         this.ref_20,
         this.ref_21,
         this.ref_22,
         this.ref_23,
         this.ref_24,
         this.ref_25,
         this.ref_26,
         this.ref_27,
         this.ref_28,
         this.ref_29,
         this.ref_30,
         this.ref_31,
         this.ref_32,
         this.ref_33,
         this.ref_34,
         this.ref_35,
         this.ref_36
      );
      ClientTickEvents.END_CLIENT_TICK.register(this::applyAlt);
      ClientPlayConnectionEvents.DISCONNECT.register((Disconnect)(clientPlayNetworkHandler, minecraftClient) -> {
         this.refNext.applyAlt(minecraftClient);
         HunterComponent.update();
      });
      ClientReceiveMessageEvents.GAME.register((Game)(text, bl) -> {
         if (!bl) {
            this.refNext.apply(text.getString());
         }
      });
      ClientLifecycleEvents.CLIENT_STOPPING.register(this.refNext::applyAlt);
      KuroEvent2.REF.applyAlt(new VecComponent.Part());
      KuroEvent2.REF.applyAlt(new VecComponent.Part2());
   }

   @Override
   public void update() {
      this.ref.refAlt.flag = true;
   }

   @Override
   public void updateAlt() {
      this.ref.refAlt.flag = false;
   }

   public void applyAlt(MinecraftClient minecraftClient) {
      try {
         this.apply(minecraftClient);
      } catch (Throwable err2) {
         long longVal2 = System.currentTimeMillis();
         if (longVal2 - this.longVal > 5000L) {
            this.longVal = longVal2;
            DebugModule.apply("Anchor Hunter tick failed", err2);
         }
      }
   }

   public void apply(MinecraftClient minecraftClient) {
      this.updateNext();
      boolean flag2 = GuiComponent18.computeScreen(minecraftClient) == null && GuiComponent3.matchesAlt(this.ref_35.getInteger());
      if (flag2 && !this.flag && minecraftClient.player != null && PerfComponent5.checkAlt()) {
         this.refNext.applySub(minecraftClient);
      }

      this.flag = flag2;
      boolean flag3 = GuiComponent18.computeScreen(minecraftClient) == null && GuiComponent3.matchesAlt(this.ref_36.getInteger());
      if (flag3 && !this.flagAlt) {
         this.refNext.applyNext(minecraftClient);
      }

      this.flagAlt = flag3;
      this.refAlt.apply(minecraftClient);
      this.refNext.applyMain(minecraftClient);
      PerfComponent.apply(minecraftClient, this.ref);
      if (this.check_36() != this.ref.refAlt.flag) {
         this.applyExt(this.ref.refAlt.flag);
      }
   }

   public void updateNext() {
      ErrComponent2 errComponent2 = this.ref.refAlt;
      errComponent2.text = this.refMain.getText();
      errComponent2.count = this.refSub.getInt();
      errComponent2.countAlt = this.refExtra.getInt();
      errComponent2.countNext = this.refCore.getInt();
      errComponent2.countMain = this.refAux.getInt();
      errComponent2.flagAlt = this.ref_8.getBoolean();
      errComponent2.flagNext = this.ref_9.getBoolean();
      errComponent2.list = new ArrayList<>(Arrays.stream(this.ref_10.getText().split(",")).map(String::strip).filter(string -> !string.isEmpty()).toList());
      errComponent2.flagMain = this.ref_11.getBoolean();
      errComponent2.flag_12 = this.ref_12.getBoolean();
      errComponent2.flagSub = this.ref_13.getBoolean();
      errComponent2.countSub = this.ref_14.getInt();
      errComponent2.flagExtra = this.ref_15.getBoolean();
      errComponent2.countExtra = this.ref_16.getInt();
      errComponent2.flagCore = this.ref_17.getBoolean();
      errComponent2.countCore = this.ref_18.getInt();
      errComponent2.flagAux = this.ref_19.getBoolean();
      errComponent2.countAux = this.ref_20.getInt();
      errComponent2.flag_8 = this.ref_21.getBoolean();
      errComponent2.textAlt = String.valueOf(this.ref_22.getDoubleMain());
      errComponent2.flag_9 = this.ref_23.getBoolean();
      errComponent2.textNext = String.valueOf(this.ref_24.getInt());
      errComponent2.flag_10 = this.ref_25.getBoolean();
      errComponent2.textMain = this.ref_26.getText();
      errComponent2.flag_11 = this.ref_27.getBoolean();
      ErrComponent3 errComponent3 = this.ref.ref;
      errComponent3.flag = this.ref_28.getBoolean();
      errComponent3.flagAlt = this.ref_29.getBoolean();
      errComponent3.count = this.ref_30.getInt();
      errComponent3.flagNext = this.ref_31.getBoolean();
      errComponent3.flagMain = this.ref_32.getBoolean();
      errComponent3.flagSub = this.ref_33.getBoolean();
      errComponent3.countAlt = this.ref_34.getInt();
      this.ref.update();
   }

   public String getTextAlt() {
      return GuiComponent3.formatText(this.getInt())
         + " stop   "
         + GuiComponent3.formatText(this.ref_35.getInteger())
         + " mouse   "
         + GuiComponent3.formatText(this.ref_36.getInteger())
         + " rtp";
   }

   public final class Part {
      public kuro.core.vec.VecComponent ref;

      @KuroEvent6
      public void apply(CfgComponent13 arg) {
         MinecraftClient minecraftClient2 = MinecraftClient.getInstance();
         if (minecraftClient2.player != null) {
            if (!GuiComponent18.matches(minecraftClient2) || RegionmapModule.matches(minecraftClient2)) {
               if (!minecraftClient2.options.hudHidden) {
                  int num = minecraftClient2.getWindow().getScaledWidth();
                  int num2 = minecraftClient2.getWindow().getScaledHeight();
                  if (VecComponent.this.check_36() || PerfComponent5.get() != null) {
                     IdleModule.apply(num, num2, VecComponent.this.ref, VecComponent.this.getTextAlt());
                  }

                  IdleModule.apply(num);
               }
            }
         }
      }
   }

   public final class Part2 {
      public kuro.core.vec.VecComponent ref;

      @KuroEvent6
      public void apply(CfgComponent12 arg) {
         if (arg.checkAlt()) {
            VecComponent.this.refNext.apply(arg);
         }
      }
   }
}
