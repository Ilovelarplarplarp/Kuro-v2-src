package kuro.ui.model;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kuro.core.cfg.CfgComponent9;
import kuro.core.world.WorldComponent;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent12;
import kuro.core.world.WorldComponent5;
import kuro.core.world.WorldComponent6;
import kuro.core.world.WorldComponent8;
import kuro.core.world.WorldComponent9;
import kuro.event.KuroEvent6;
import kuro.module.client.ArrayListsModule;
import kuro.module.misc.NotificationsModule;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gui.GuiComponent18;
import kuro.ui.screen.ScreenComponent23;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;

public class TargetModule extends RegistryComponent4 {
   public static final DateTimeFormatter DATETIMEFORMATTER = DateTimeFormatter.ofPattern("HH:mm:ss");
   public static final DateTimeFormatter DATETIMEFORMATTERAlt = DateTimeFormatter.ofPattern("h:mm a", Locale.ENGLISH);
   public final WorldComponent12 ref = new WorldComponent12(
      "Layout", "One bar, or every piece on its own (drag them in HUD Editor)", "Bar", List.of("Bar", "Separate")
   );
   public final WorldComponent8 refAlt = new WorldComponent8("Background", "Plate behind the HUD elements", true);
   public final WorldComponent6 refNext = new WorldComponent6("Background Color", "Click to edit the HUD background: show, Glass/Solid and colour", -15987697);
   public final WorldComponent12 refMain = new WorldComponent12("Surface", "HUD plate colour", "Dark", List.of("Dark", "Light", "Custom"));
   public final WorldComponent12 refSub = new WorldComponent12(
      "Style", "Glass: see-through plates. Solid: fully opaque plates", "Glass", List.of("Glass", "Solid")
   );
   public final WorldComponent8 refExtra = new WorldComponent8("Keybinds", "Active bound modules", true);
   public final WorldComponent8 refCore = new WorldComponent8("Potions", "Active potion effects and remaining durations", true);
   public final WorldComponent8 refAux = new WorldComponent8("Equipment", "Live inventory counts and equipment", true);
   public final WorldComponent8 ref_8 = new WorldComponent8("Cooldowns", "Live item cooldowns", true);
   public final WorldComponent8 ref_9 = new WorldComponent8("Watermark", "Kuro+ logo", true);
   public final WorldComponent8 ref_10 = new WorldComponent8("FPS", "Frames per second", true);
   public final WorldComponent8 ref_11 = new WorldComponent8("TPS", "Measured server ticks per second", true);
   public final WorldComponent8 ref_12 = new WorldComponent8("Ping", "Server latency (hidden in singleplayer)", true);
   public final WorldComponent8 ref_13 = new WorldComponent8("Coordinates", "Where you are", true);
   public final WorldComponent8 ref_14 = new WorldComponent8("Dimension", "Append the current dimension", false);
   public final WorldComponent8 ref_15 = new WorldComponent8("Nether Coords", "Matching spot in the nether or overworld", false);
   public final WorldComponent8 ref_16 = new WorldComponent8("Speed", "Blocks per second", true);
   public final WorldComponent8 ref_17 = new WorldComponent8("Time", "Local clock", true);
   public final WorldComponent12 ref_18 = new WorldComponent12(
      "Tracker slots", "Which inventory slots the tracker displays", "Inventory + hotbar", List.of("Inventory + hotbar", "Inventory only", "Hotbar only")
   );
   public final WorldComponent8 ref_19 = new WorldComponent8("Show during gameplay", "Show Kuro overlays while playing; the HUD overview stays visible", true);
   public final WorldComponent8 ref_20 = new WorldComponent8("Snap HUD", "Align HUD pieces to each other and screen edges while dragging", true);
   public final WorldComponent8 ref_21 = new WorldComponent8("Totem Counter", "Totems left; flashes at one, and lists totem pops near you", true);
   public final WorldComponent8 ref_22 = new WorldComponent8("Crystal Counter", "End crystals, obsidian, anchors and glowstone left", false);
   public final WorldComponent8 ref_23 = new WorldComponent8("Combo Counter", "Current combo and the reach of your last hit", false);
   public final WorldComponent8 ref_24 = new WorldComponent8("Armor Warnings", "Blinks armor that is under 15% durability", true);
   public final WorldComponent8 ref_25 = new WorldComponent8("Armor Tracker", "Durability bar for each armour piece", false);
   public final WorldComponent8 ref_26 = new WorldComponent8("Nearby Players", "Players within 50 blocks: distance, health, held item", false);
   public final WorldComponent8 ref_27 = new WorldComponent8("Session Stats", "Time played, kills, deaths and money earned this session", false);
   public final WorldComponent8 ref_28 = new WorldComponent8("Find Tracker", "ChunkFinder finds this session and an arrow to the last one", false);
   public final WorldComponent8 ref_29 = new WorldComponent8("Day & Weather", "Time of day and the weather", false);
   public final WorldComponent8 ref_30 = new WorldComponent8("Speed Graph", "Blocks per second with a graph of the last few seconds", false);
   public final WorldComponent8 ref_31 = new WorldComponent8("Ping & TPS Graph", "Ping and server TPS as small graphs", false);
   public final WorldComponent8 ref_32 = new WorldComponent8("Compass Bar", "Heading bar with waypoints and your death point", false);
   public final WorldComponent8 ref_33 = new WorldComponent8("Death Coords", "Where you last died and how far away it is", false);
   public final WorldComponent8 ref_34 = new WorldComponent8("Shulker Preview", "Hover a shulker box in an inventory to see what is inside", true);
   public final WorldComponent8 ref_35 = new WorldComponent8(
      "Custom Chat", "Rounded chat box and text bar, player heads next to names, new messages slide in", false
   );
   public final WorldComponent8 ref_36 = new WorldComponent8("Name in watermark", "Your name next to the logo", false);
   public final WorldComponent8 ref_37 = new WorldComponent8("Whole coordinates", "Coordinates without decimals", true);
   public final WorldComponent8 ref_38 = new WorldComponent8("Facing direction", "The side of the world you are facing", true);
   public final WorldComponent8 ref_39 = new WorldComponent8("Biome", "The biome you are standing in", false);
   public final WorldComponent8 ref_40 = new WorldComponent8("Chunk", "The chunk you are standing in", false);
   public final WorldComponent8 ref_41 = new WorldComponent8("Light", "Light level at your feet", false);
   public final WorldComponent8 ref_42 = new WorldComponent8("Hide the game's icons", "Hide Minecraft's own effect icons in the corner", false);
   public final WorldComponent10 ref_43 = new WorldComponent10("How many", "Most players listed", 6.0, 1.0, 10.0, 1.0);
   public final WorldComponent10 ref_44 = new WorldComponent10("Radius", "How far away a player is still listed, in blocks", 50.0, 10.0, 100.0, 5.0);
   public final WorldComponent8 ref_45 = new WorldComponent8("Faces", "The player's face in front of their name", true);
   public final WorldComponent8 ref_46 = new WorldComponent8("Keystrokes", "Your movement keys, space and mouse buttons as they are pressed", false);
   public final WorldComponent12 ref_47 = new WorldComponent12(
      "Look", "Glass: HUD plates. Neon: outlined keys that light up", "Glass", List.of("Glass", "Neon")
   );
   public final WorldComponent8 ref_48 = new WorldComponent8("Mouse buttons and CPS", "Left and right button with clicks per second", true);
   public final WorldComponent8 ref_49 = new WorldComponent8("Space", "The jump key", true);
   public final WorldComponent8 ref_50 = new WorldComponent8("Shift", "The sneak key", false);
   public final List<TargetModule.Entry2> list = new ArrayList<>();
   public List<TargetModule.Entry2> listAlt;
   public final Map<WorldComponent, Boolean> map = new IdentityHashMap<>();
   public final WorldComponent8 ref_51 = new WorldComponent8("Auto-hide Idle", "Extra elements fade out after 5 seconds without changes", false);
   public final WorldComponent5 ref_52 = new WorldComponent5("Element Colours", "", "");
   public final WorldComponent8 ref_53 = new WorldComponent8("12 Hour", "Use a 12 hour clock", false);

   public void apply(String string, String string2, WorldComponent8 arg, WorldComponent9<?>... args) {
      WorldComponent worldComponent = null;
      if (arg != null) {
         worldComponent = new WorldComponent(string + " Key", "Switches " + string + " on and off in game", -1);
         worldComponent.compute(() -> false);
         this.apply(worldComponent);
      }

      this.list.add(new TargetModule.Entry2(string, string2, arg, null, worldComponent, List.of(args)));
   }

   public List<TargetModule.Entry2> getList() {
      if (this.listAlt == null) {
         ArrayList list2 = new ArrayList<>(this.list);
         RegistryComponent4 registryComponent4 = RegistryComponent.REF.compute(ModelComponent.class);
         if (registryComponent4 != null) {
            list2.add(3, new TargetModule.Entry2("Target", "The one you fight: face, health, armour and distance", null, registryComponent4, null, registryComponent4.getListMain()));
         }

         RegistryComponent4 registryComponent42 = RegistryComponent.REF.compute(ArrayListsModule.class);
         if (registryComponent42 != null) {
            list2.add(4, new TargetModule.Entry2("Module list", "The modules you have switched on, listed on screen", null, registryComponent42, null, registryComponent42.getListMain()));
         }

         RegistryComponent4 registryComponent43 = RegistryComponent.REF.compute(NotificationsModule.class);
         if (registryComponent43 != null) {
            list2.add(
               5,
               new TargetModule.Entry2("Notifications", "Pop-ups when a module is switched or something needs your eye", null, registryComponent43, null, registryComponent43.getListMain())
            );
         }

         list2.add(0, new TargetModule.Entry2("HUD", "The whole HUD: off hides every element at once", null, this, null, List.of()));
         this.listAlt = list2;
      }

      return this.listAlt;
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (arg.checkNext() && GuiComponent18.getScreen() == null) {
         for (TargetModule.Entry2 entry2 : this.list) {
            if (entry2.refNextAlt() != null) {
               boolean flag = entry2.refNextAlt().getInteger() > 0 && entry2.refNextAlt().check();
               if (flag && !Boolean.TRUE.equals(this.map.put(entry2.refNextAlt(), flag))) {
                  entry2.refMain().update();
               } else {
                  this.map.put(entry2.refNextAlt(), flag);
               }
            }
         }
      }
   }

   public TargetModule() {
      super("HUD", "Watermark, stats, module list, target HUD and notifications", RegistryMode.REFCore);
      this.refNext.compute(() -> true);
      this.refAlt.compute(() -> false);
      this.refMain.compute(() -> false);
      this.refSub.compute(() -> false);
      this.apply(
         this.refMain,
         this.refSub,
         this.refExtra,
         this.refCore,
         this.refAux,
         this.ref_8,
         this.ref,
         this.refAlt,
         this.refNext,
         this.ref_9,
         this.ref_10,
         this.ref_11,
         this.ref_12,
         this.ref_13,
         this.ref_14,
         this.ref_15,
         this.ref_16,
         this.ref_17,
         this.ref_53,
         this.ref_19,
         this.ref_18,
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
         this.ref_51,
         this.ref_35,
         this.ref_52,
         this.ref_36,
         this.ref_37,
         this.ref_38,
         this.ref_39,
         this.ref_40,
         this.ref_41,
         this.ref_42,
         this.ref_43,
         this.ref_44,
         this.ref_45,
         this.ref_46,
         this.ref_47,
         this.ref_48,
         this.ref_49,
         this.ref_50
      );
      this.apply("Watermark", "The Kuro+ mark in the corner, with your name if you like", this.ref_9, this.ref_36);
      this.apply(
         "Stats",
         "FPS, server TPS, ping, speed and the clock, as one bar or as separate pieces",
         null,
         this.ref,
         this.ref_10,
         this.ref_11,
         this.ref_12,
         this.ref_16,
         this.ref_17,
         this.ref_53
      );
      this.apply(
         "Coordinates",
         "Where you are, and as much about the spot as you want to see",
         this.ref_13,
         this.ref_37,
         this.ref_14,
         this.ref_15,
         this.ref_38,
         this.ref_39,
         this.ref_40,
         this.ref_41
      );
      this.apply(
         "Inventory & armour", "Your inventory as a grid, and the armour you wear with its durability", this.refAux, this.ref_18, this.ref_25, this.ref_24
      );
      this.apply("Effects", "Active potion effects and how long each has left", this.refCore, this.ref_42);
      this.apply("Cooldowns", "Item cooldowns as they run, and how much you have left of what matters", this.ref_8, this.ref_22);
      this.apply("Totems", "Totems left; flashes at one, and lists totem pops near you", this.ref_21);
      this.apply("Binds", "The modules you have on keys, and whether they are on", this.refExtra);
      this.apply(
         "Keystrokes",
         "Your movement keys, space and mouse buttons with clicks per second; a pressed key lights up",
         this.ref_46,
         this.ref_47,
         this.ref_48,
         this.ref_49,
         this.ref_50
      );
      this.apply("Nearby players", "Players near you, the nearest on top: face, name, health and distance", this.ref_26, this.ref_43, this.ref_44, this.ref_45);
      this.apply("Combo", "Your current combo and the reach of your last hit", this.ref_23);
      this.apply("Session", "Time played, kills, deaths and money earned this session", this.ref_27);
      this.apply("Day & Weather", "Time of day and the weather", this.ref_29);
      this.apply("Speed graph", "Blocks per second, with the last few seconds as a graph", this.ref_30);
      this.apply("Ping & TPS graph", "Ping and server TPS as small graphs", this.ref_31);
      this.apply("Compass", "A heading bar with your waypoints and death point", this.ref_32);
      this.apply("Death coords", "Where you last died and how far away it is", this.ref_33);
      this.apply("Find tracker", "ChunkFinder finds this session and an arrow to the last one", this.ref_28);
      this.apply("Shulker preview", "Hover a shulker box in an inventory to see what is inside", this.ref_34);
      this.apply("Custom chat", "A rounded chat box and text bar, heads next to names, new messages slide in", this.ref_35);
      this.apply("Appearance", "The plate behind every element, and when the HUD shows", null, this.refNext, this.ref_51, this.ref_20, this.ref_19);

      for (WorldComponent8 worldComponent8 : this.getListAlt()) {
         worldComponent8.compute(() -> false);
      }

      this.ref_52.compute(() -> false);

      for (WorldComponent9 worldComponent9 : List.of(
         this.ref_36,
         this.ref_37,
         this.ref_38,
         this.ref_39,
         this.ref_40,
         this.ref_41,
         this.ref_42,
         this.ref_43,
         this.ref_44,
         this.ref_45,
         this.ref_46,
         this.ref_47,
         this.ref_48,
         this.ref_49,
         this.ref_50
      )) {
         worldComponent9.compute(() -> false);
      }

      this.ref_14.compute(this.ref_13::getBoolean);
      this.ref_15.compute(this.ref_13::getBoolean);
      this.ref_53.compute(this.ref_17::getBoolean);
      this.applyExt(true);
   }

   public List<WorldComponent8> getListAlt() {
      return List.of(
         this.refExtra,
         this.refCore,
         this.refAux,
         this.ref_8,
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
         this.ref_51
      );
   }

   public int getIntAlt() {
      int num = this.refMain.matches("Custom") ? this.refNext.getInteger() & 16777215 : (this.refMain.matches("Light") ? 16777215 : 1053725);
      int num2 = this.refSub.matches("Solid") ? 255 : (this.refMain.matches("Light") ? 208 : 192);
      return num2 << 24 | num;
   }

   public int getIntNext() {
      return this.refSub.matches("Solid") ? 352321535 : 788529151;
   }

   public List<TargetModule.Entry> getListSub() {
      ArrayList list2 = new ArrayList(6);
      if (this.ref_10.getBoolean()) {
         list2.add(new TargetModule.Entry("hud.fps", "FPS", String.valueOf(this.mc.getCurrentFps())));
      }

      if (this.ref_12.getBoolean() && this.mc.player != null && this.mc.getNetworkHandler() != null && this.mc.getServer() == null) {
         PlayerListEntry playerListEntry = this.mc.getNetworkHandler().getPlayerListEntry(this.mc.player.getUuid());
         if (playerListEntry != null && playerListEntry.getLatency() >= 0) {
            list2.add(new TargetModule.Entry("hud.ping", "Ping", playerListEntry.getLatency() + "ms"));
         }
      }

      Double dObj = ScreenComponent23.computeDouble(this.mc.getNetworkHandler(), System.nanoTime());
      if (this.ref_11.getBoolean() && dObj != null) {
         list2.add(new TargetModule.Entry("hud.tps", "TPS", String.format(Locale.ROOT, "%.1f", dObj)));
      }

      if (this.ref_13.getBoolean() && this.mc.player != null) {
         String str = this.ref_37.getBoolean()
            ? this.mc.player.getBlockX() + " " + this.mc.player.getBlockY() + " " + this.mc.player.getBlockZ()
            : String.format(Locale.ROOT, "%.3f %d %.3f", this.mc.player.getX(), this.mc.player.getBlockY(), this.mc.player.getZ());
         if (this.ref_38.getBoolean()) {
            str = str + "  " + this.mc.player.getHorizontalFacing().getId().substring(0, 1).toUpperCase(Locale.ROOT);
         }

         String str2 = this.ref_15.getBoolean() ? this.getTextMain() : null;
         if (str2 != null) {
            str = str + "  " + str2;
         }

         String str3 = this.getTextAlt();
         if (str3 != null) {
            str = str + "  " + str3;
         }

         list2.add(new TargetModule.Entry("hud.coordinates", "XYZ", str));
      }

      if (this.ref_16.getBoolean() && this.mc.player != null) {
         double dVal = this.mc.player.getX() - this.mc.player.lastX;
         double dVal2 = this.mc.player.getZ() - this.mc.player.lastZ;
         list2.add(new TargetModule.Entry("hud.bps", "BPS", String.format(Locale.ROOT, "%.1f", Math.sqrt(dVal * dVal + dVal2 * dVal2) * 20.0)));
      }

      if (this.ref_17.getBoolean()) {
         list2.add(
            new TargetModule.Entry(
               "hud.time", "", LocalTime.now().format(this.ref_53.getBoolean() ? DATETIMEFORMATTERAlt : DATETIMEFORMATTER).toLowerCase(Locale.ROOT)
            )
         );
      }

      return list2;
   }

   public String getTextAlt() {
      if (this.mc.world != null && this.mc.player != null) {
         BlockPos blockPos = this.mc.player.getBlockPos();
         ArrayList list2 = new ArrayList(4);
         if (this.ref_14.getBoolean()) {
            list2.add(formatText(this.mc.world.getRegistryKey().getValue().getPath()));
         }

         if (this.ref_39.getBoolean()) {
            list2.add(this.mc.world.getBiome(blockPos).getKey().map(registryKey -> registryKey.getValue().getPath().replace('_', ' ')).orElse("?"));
         }

         if (this.ref_40.getBoolean()) {
            list2.add("chunk " + (blockPos.getX() >> 4) + " " + (blockPos.getZ() >> 4));
         }

         if (this.ref_41.getBoolean()) {
            list2.add("light " + this.mc.world.getLightLevel(blockPos));
         }

         return list2.isEmpty() ? null : String.join("  ", list2);
      } else {
         return null;
      }
   }

   public String getTextMain() {
      if (this.mc.world != null && this.mc.player != null) {
         double dVal;
         if (this.mc.world.getRegistryKey().equals(World.OVERWORLD)) {
            dVal = 0.125;
         } else {
            if (!this.mc.world.getRegistryKey().equals(World.NETHER)) {
               return null;
            }

            dVal = 8.0;
         }

         return "(" + MathHelper.floor(this.mc.player.getX() * dVal) + " " + MathHelper.floor(this.mc.player.getZ() * dVal) + ")";
      } else {
         return null;
      }
   }

   public static String formatText(String string) {
      return switch (string) {
         case "overworld" -> "Overworld";
         case "the_nether" -> "Nether";
         case "the_end" -> "End";
         default -> string.replace('_', ' ');
      };
   }

   public record Entry(String text, String textAlt, String textNext) {

      public String textNextAlt() {
         return this.text;
      }

      public String getTextAlt() {
         return this.textAlt;
      }

      public String getText() {
         return this.textNext;
      }
   }

   public record Entry2(String text, String textAlt, WorldComponent8 ref, RegistryComponent4 refAlt, WorldComponent refNext, List<WorldComponent9<?>> list) {

      public boolean checkAlt() {
         return this.ref != null || this.refAlt != null;
      }

      public boolean check() {
         return this.refAlt != null ? this.refAlt.check_36() : this.ref == null || this.ref.getBoolean();
      }

      public String textAltAlt() {
         return this.text;
      }

      public String getText() {
         return this.textAlt;
      }

      public WorldComponent8 refMain() {
         return this.ref;
      }

      public RegistryComponent4 refAltAlt() {
         return this.refAlt;
      }

      public WorldComponent refNextAlt() {
         return this.refNext;
      }

      public List<WorldComponent9<?>> listAlt() {
         return this.list;
      }
   }
}
