package kuro.render.gl;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.potion.Potion;
import net.minecraft.potion.Potions;
import net.minecraft.registry.entry.RegistryEntry;

public final class HEALING {
   public static final Map<String, RegistryEntry<Potion>> MAP = new ConcurrentHashMap<>();

   public static RegistryEntry<Potion> computeRegistryEntry(String string) {
      if (string == null) {
         return null;
      }

      RegistryEntry registryEntry = MAP.get(string);
      if (registryEntry != null) {
         return registryEntry;
      }

      try {
         if (Potions.class.getField(string).get(null) instanceof RegistryEntry registryEntry2) {
            MAP.put(string, registryEntry2);
            return registryEntry2;
         }
      } catch (Throwable err) {
      }

      return null;
   }

   public static RegistryEntry<Potion> getRegistryEntry() {
      return computeRegistryEntry("HEALING");
   }

   public static RegistryEntry<Potion> getRegistryEntryNext() {
      return computeRegistryEntry("STRONG_HEALING");
   }

   public static RegistryEntry<Potion> getRegistryEntryExtra() {
      return computeRegistryEntry("SWIFTNESS");
   }

   public static RegistryEntry<Potion> getRegistryEntrySub() {
      return computeRegistryEntry("STRONG_SWIFTNESS");
   }

   public static RegistryEntry<Potion> getRegistryEntryMain() {
      return computeRegistryEntry("STRENGTH");
   }

   public static RegistryEntry<Potion> getRegistryEntryAlt() {
      return computeRegistryEntry("STRONG_STRENGTH");
   }
}
