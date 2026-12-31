package kuro.core.scan;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

public final class OpenModule {
   public static final int COUNT = 128;
   public static final int COUNTAlt = 256;
   public static final int COUNTNext = 8;
   public static final long LONGVAL = 1500L;
   public static final long LONGVALAlt = 10000L;
   public final LinkedHashMap<UUID, OpenModule.Part2> map = new LinkedHashMap<>();
   public final LinkedHashMap<String, OpenModule.Entry> mapAlt = new LinkedHashMap<>();

   public void update() {
      this.map.clear();
      this.mapAlt.clear();
   }

   public void apply(long l, Collection<OpenModule.Entry2> collection, long m) {
      long longVal2 = Math.max(1000L, m);
      this.map.entrySet().removeIf(entry -> l - entry.getValue().longVal >= longVal2);
      HashSet set2 = new HashSet();

      for (OpenModule.Entry2 entry2 : collection) {
         if (set2.size() >= 128) {
            break;
         }

         if (entry2 != null && entry2.uUID != null && matches(entry2.value, entry2.valueAlt, entry2.valueNext) && set2.add(entry2.uUID)) {
            OpenModule.Part2 part2 = this.map.get(entry2.uUID);
            if (part2 == null) {
               apply(this.map, 128);
               part2 = new OpenModule.Part2();
               part2.value = entry2.value;
               part2.valueAlt = entry2.valueAlt;
               part2.valueNext = entry2.valueNext;
               part2.longValAlt = l;
               this.map.put(entry2.uUID, part2);
            }

            if (!part2.flag || computeDouble(entry2.value, entry2.valueAlt, entry2.valueNext, part2.value, part2.valueAlt, part2.valueNext) > 0.5625) {
               part2.value = entry2.value;
               part2.valueAlt = entry2.valueAlt;
               part2.valueNext = entry2.valueNext;
               part2.longValAlt = l;
            }

            part2.ref = entry2;
            part2.longVal = l;
            part2.flag = true;

            for (OpenModule.Part part : part2.list) {
               if (computeDouble(entry2.value, entry2.valueAlt, entry2.valueNext, part.value, part.valueAlt, part.valueNext) >= 4096.0) {
                  part.flag = true;
               }
            }

            if (l - part2.longValAlt >= 1500L) {
               apply(part2, l);
            }
         }
      }

      for (Map.Entry mapEntry : this.map.entrySet()) {
         if (!set2.contains(mapEntry.getKey())) {
            ((OpenModule.Part2)mapEntry.getValue()).flag = false;
         }
      }

      this.mapAlt.entrySet().removeIf(entry -> l - entry.getValue().longVal >= longVal2);
   }

   public static void apply(OpenModule.Part2 arg, long l) {
      OpenModule.Entry2 entry2 = arg.ref;

      for (OpenModule.Part part : arg.list) {
         if (computeDouble(entry2.value, entry2.valueAlt, entry2.valueNext, part.value, part.valueAlt, part.valueNext) <= 9.0) {
            if (part.flag && l - part.longVal >= 10000L) {
               part.count++;
               part.longVal = l;
               part.value = entry2.value;
               part.valueAlt = entry2.valueAlt;
               part.valueNext = entry2.valueNext;
               part.flag = false;
            }

            return;
         }
      }

      if (arg.list.size() >= 8) {
         arg.list.remove(0);
      }

      OpenModule.Part part2 = new OpenModule.Part();
      part2.value = entry2.value;
      part2.valueAlt = entry2.valueAlt;
      part2.valueNext = entry2.valueNext;
      part2.longVal = l;
      part2.count = 1;
      arg.list.add(part2);
   }

   public static String formatText(String string) {
      if (string == null) {
         return null;
      }

      if (!string.startsWith("minecraft:block.")
         || !string.endsWith("_door.open")
            && !string.endsWith("_door.close")
            && !string.endsWith("_trapdoor.open")
            && !string.endsWith("_trapdoor.close")
            && !string.endsWith("fence_gate.open")
            && !string.endsWith("fence_gate.close")) {
         return switch (string) {
            case "minecraft:block.chest.open", "minecraft:block.chest.close", "minecraft:block.trapped_chest.open", "minecraft:block.trapped_chest.close" -> "Chest interaction";
            case "minecraft:block.ender_chest.open", "minecraft:block.ender_chest.close" -> "Ender chest interaction";
            case "minecraft:block.shulker_box.open", "minecraft:block.shulker_box.close" -> "Shulker interaction";
            case "minecraft:block.barrel.open", "minecraft:block.barrel.close" -> "Barrel interaction";
            case "minecraft:block.anvil.use" -> "Anvil use";
            default -> null;
         };
      } else {
         return "Door or gate interaction";
      }
   }

   public static String formatTextMain(String string) {
      if (string == null) {
         return null;
      }

      return switch (string) {
         case "minecraft:block.grindstone.use" -> "Grindstone use";
         case "minecraft:block.smithing_table.use" -> "Smithing table use";
         case "minecraft:block.enchantment_table.use" -> "Enchanting table use";
         case "minecraft:block.brewing_stand.brew" -> "Brewing activity";
         case "minecraft:item.axe.strip", "minecraft:item.axe.scrape", "minecraft:item.axe.wax_off" -> "Axe use";
         case "minecraft:item.shovel.flatten" -> "Shovel use";
         case "minecraft:item.hoe.till" -> "Hoe use";
         default -> null;
      };
   }

   public static String formatTextAlt(String string) {
      if (string == null) {
         return null;
      }

      if (!string.startsWith("minecraft:block.") || !string.endsWith(".step") && !string.endsWith(".fall")) {
         return switch (string) {
            case "minecraft:entity.player.swim", "minecraft:entity.generic.swim", "minecraft:entity.player.splash", "minecraft:entity.generic.splash" -> "Swimming or splash";
            default -> null;
         };
      } else {
         return "Footstep or landing";
      }
   }

   public static String formatTextNext(String string) {
      if (string == null) {
         return null;
      }

      return switch (string) {
         case "minecraft:ender_pearl" -> "Ender pearl flight";
         case "minecraft:fishing_bobber" -> "Fishing line";
         case "minecraft:experience_bottle" -> "Experience bottle flight";
         case "minecraft:potion", "minecraft:splash_potion", "minecraft:lingering_potion" -> "Potion flight";
         case "minecraft:firework_rocket" -> "Firework flight";
         default -> null;
      };
   }

   public static String formatText(String string, int i, int j) {
      if (string != null && i == 1 && j > 0) {
         return switch (string) {
            case "minecraft:chest", "minecraft:trapped_chest" -> "Chest viewer update";
            case "minecraft:ender_chest" -> "Ender chest viewer update";
            default -> !string.startsWith("minecraft:") || !string.equals("minecraft:shulker_box") && !string.endsWith("_shulker_box")
               ? null
               : "Shulker viewer update";
         };
      } else {
         return null;
      }
   }

   public void apply(long l, String string, double d, double e, double f) {
      this.apply(l, OpenModule.Mode.REF, string, d, e, f, "Received event location; actor and home are unconfirmed");
   }

   public void apply(long l, OpenModule.Mode arg, String string, double d, double e, double f, String string2) {
      if (arg != null
         && string != null
         && !string.isBlank()
         && string.length() <= 100
         && string2 != null
         && !string2.isBlank()
         && string2.length() <= 180
         && matches(d, e, f)) {
         String str = arg + ":" + string + ":" + computeInt(d) + ":" + computeInt(e) + ":" + computeInt(f);
         this.mapAlt.remove(str);
         apply(this.mapAlt, 256);
         this.mapAlt.put(str, new OpenModule.Entry(OpenModule.Mode2.REFAlt, string, d, e, f, l, false, 0, string2, arg));
      }
   }

   public List<OpenModule.Entry> computeList(long l, long m, boolean bl, boolean bl2, boolean bl3, int i, int j, double d, double e, double f) {
      return this.computeList(l, m, bl, bl2, bl3, i, j, d, e, f, EnumSet.allOf(OpenModule.Mode.class));
   }

   public List<OpenModule.Entry> computeList(
      long l, long m, boolean bl, boolean bl2, boolean bl3, int i, int j, double d, double e, double f, Set<OpenModule.Mode> set
   ) {
      ArrayList list2 = new ArrayList();
      long longVal2 = Math.max(1000L, m);

      for (OpenModule.Part2 part2 : this.map.values()) {
         OpenModule.Entry2 entry2 = part2.ref;
         if (entry2 != null && l - part2.longVal < longVal2) {
            if (bl) {
               list2.add(
                  new OpenModule.Entry(
                     OpenModule.Mode2.REF,
                     entry2.text,
                     entry2.value,
                     entry2.valueAlt,
                     entry2.valueNext,
                     part2.longVal,
                     part2.flag,
                     0,
                     part2.flag ? "Received player position" : "Last received player position"
                  )
               );
            }

            if (bl3) {
               for (OpenModule.Part part : part2.list) {
                  if (part.count >= Math.max(2, i) && l - part.longVal < longVal2) {
                     list2.add(
                        new OpenModule.Entry(
                           OpenModule.Mode2.REFNext,
                           entry2.text,
                           part.value,
                           part.valueAlt,
                           part.valueNext,
                           part.longVal,
                           false,
                           part.count,
                           "Repeated settled visits; a home is not confirmed"
                        )
                     );
                  }
               }
            }
         }
      }

      if (bl2) {
         for (OpenModule.Entry mapEntry : this.mapAlt.values()) {
            if (l - mapEntry.longVal < longVal2 && set.contains(mapEntry.refAlt)) {
               list2.add(mapEntry);
            }
         }
      }

      list2.sort(
         Comparator.<OpenModule.Entry>comparingInt(arg -> arg.ref == OpenModule.Mode2.REF ? 0 : (arg.ref == OpenModule.Mode2.REFNext ? 1 : 2))
            .thenComparingDouble(arg -> computeDouble(arg.value, arg.valueAlt, arg.valueNext, d, e, f))
            .thenComparing(Comparator.comparingLong(OpenModule.Entry::longValAlt).reversed())
      );
      return List.copyOf(list2.subList(0, Math.min(Math.max(1, Math.min(64, j)), list2.size())));
   }

   public static String formatText(OpenModule.Entry arg) {
      return computeInt(arg.value) + ", " + computeInt(arg.valueAlt) + ", " + computeInt(arg.valueNext);
   }

   public static String formatText(long l, long m) {
      long longVal2 = Math.max(0L, l - m) / 1000L;
      return longVal2 < 60L ? longVal2 + "s ago" : (longVal2 < 3600L ? longVal2 / 60L + "m ago" : longVal2 / 3600L + "h ago");
   }

   public String formatText(long l) {
      StringBuilder sb = new StringBuilder("Lucid Player Bypass r108\nReceived players: ")
         .append(this.map.size())
         .append("\nInteraction locations: ")
         .append(this.mapAlt.size())
         .append('\n');
      EnumMap enumMap = new EnumMap<>(OpenModule.Mode.class);

      for (OpenModule.Entry mapEntry : this.mapAlt.values()) {
         enumMap.merge(mapEntry.refAlt, 1, (a, b) -> (Integer)a + (Integer)b);
      }

      for (OpenModule.Mode mode : OpenModule.Mode.values()) {
         sb.append(mode.text).append(" clues: ").append(enumMap.getOrDefault(mode, 0)).append('\n');
      }

      for (OpenModule.Part2 part2 : this.map.values()) {
         if (part2.ref != null) {
            OpenModule.Entry2 entry2 = part2.ref;
            sb.append(entry2.text)
               .append(" | ")
               .append(computeInt(entry2.value))
               .append(' ')
               .append(computeInt(entry2.valueAlt))
               .append(' ')
               .append(computeInt(entry2.valueNext))
               .append(" | ")
               .append(part2.flag ? "received/loaded" : "last received")
               .append(" | ")
               .append(formatText(l, part2.longVal))
               .append('\n');
         }
      }

      sb.append("Recent activity (up to 64 stored locations):\n");
      this.mapAlt
         .values()
         .stream()
         .sorted(Comparator.comparingLong(OpenModule.Entry::longValAlt).reversed())
         .limit(64L)
         .forEach(
            arg -> sb.append(arg.refAlt.text)
               .append(" | ")
               .append(arg.text)
               .append(" | ")
               .append(formatText(arg))
               .append(" | ")
               .append(formatText(l, arg.longVal))
               .append(" | ")
               .append(arg.textAlt)
               .append('\n')
         );
      return sb.append("Entity-age areas remain estimates. Event positions do not identify their actor.\n")
         .append("Repeated locations are observed visits, not server /home records.\n")
         .toString();
   }

   public static int computeInt(double d) {
      return (int)Math.floor(d);
   }

   public static double computeDouble(double d, double e, double f, double g, double h, double i) {
      double dVal = d - g;
      double dVal2 = e - h;
      double dVal3 = f - i;
      return dVal * dVal + dVal2 * dVal2 + dVal3 * dVal3;
   }

   public static boolean matches(double d, double e, double f) {
      return Double.isFinite(d) && Double.isFinite(e) && Double.isFinite(f) && Math.abs(d) <= 3.0E7 && Math.abs(f) <= 3.0E7 && Math.abs(e) <= 2.0E7;
   }

   public static <K, V> void apply(LinkedHashMap<K, V> linkedHashMap, int i) {
      while (linkedHashMap.size() >= i) {
         linkedHashMap.remove(linkedHashMap.keySet().iterator().next());
      }
   }

   public record Entry(
      OpenModule.Mode2 ref,
      String text,
      double value,
      double valueAlt,
      double valueNext,
      long longVal,
      boolean flag,
      int count,
      String textAlt,
      OpenModule.Mode refAlt
   ) {

      public Entry(OpenModule.Mode2 arg, String string, double d, double e, double f, long l, boolean bl, int i, String string2) {
         this(arg, string, d, e, f, l, bl, i, string2, OpenModule.Mode.REF);
      }

      public OpenModule.Mode2 refNext() {
         return this.ref;
      }

      public String textAltAlt() {
         return this.text;
      }

      public double valueNextAlt() {
         return this.value;
      }

      public double getDoubleAlt() {
         return this.valueAlt;
      }

      public double getDouble() {
         return this.valueNext;
      }

      public long longValAlt() {
         return this.longVal;
      }

      public boolean flagAlt() {
         return this.flag;
      }

      public int countAlt() {
         return this.count;
      }

      public String getText() {
         return this.textAlt;
      }

      public OpenModule.Mode refAltAlt() {
         return this.refAlt;
      }
   }

   public record Entry2(UUID uUID, String text, double value, double valueAlt, double valueNext) {

      public UUID uUIDAlt() {
         return this.uUID;
      }

      public String textAlt() {
         return this.text;
      }

      public double valueNextAlt() {
         return this.value;
      }

      public double getDoubleAlt() {
         return this.valueAlt;
      }

      public double getDouble() {
         return this.valueNext;
      }
   }

   public enum Mode {
      REF("Interaction"),
      REFAlt("Tools and workstations"),
      REFNext("Movement"),
      REFMain("Projectiles"),
      REFSub("Storage events"),
      REFExtra("Player effects");

      public final String text;

      Mode(String string2) {
         this.text = string2;
      }
   }

   public enum Mode2 {
      REF,
      REFAlt,
      REFNext;
   }

   public static final class Part {
      public double value;
      public double valueAlt;
      public double valueNext;
      public long longVal;
      public int count;
      public boolean flag;
   }

   public static final class Part2 {
      public OpenModule.Entry2 ref;
      public long longVal;
      public long longValAlt;
      public double value;
      public double valueAlt;
      public double valueNext;
      public boolean flag;
      public final List<OpenModule.Part> list = new ArrayList<>();
   }
}
