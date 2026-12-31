package kuro.ui.screen;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.entity.player.ItemCooldownManager;
import net.minecraft.util.Identifier;

public final class ScreenComponent27 {
   public static final Map<ItemCooldownManager, ScreenComponent27.Part> aaC = new WeakHashMap<>();

   public static synchronized void apply(ItemCooldownManager itemCooldownManager) {
      ScreenComponent27.Part part = aaC.get(itemCooldownManager);
      if (part != null) {
         part.count++;
         part.aaH.values().removeIf(integer -> integer <= part.count);
      }
   }

   public static synchronized void apply(ItemCooldownManager itemCooldownManager, Identifier identifier, int i) {
      ScreenComponent27.Part part = aaC.computeIfAbsent(itemCooldownManager, itemCooldownManagerx -> new ScreenComponent27.Part());
      part.aaH.put(identifier, part.count + i);
      part.aaG.put(identifier, i);
   }

   public static synchronized void apply(ItemCooldownManager itemCooldownManager, Identifier identifier) {
      ScreenComponent27.Part part = aaC.get(itemCooldownManager);
      if (part != null) {
         part.aaH.remove(identifier);
      }
   }

   public static synchronized List<ScreenComponent27.Entry> computeList(ItemCooldownManager itemCooldownManager) {
      ScreenComponent27.Part part = aaC.get(itemCooldownManager);
      return part == null
         ? List.of()
         : part.aaH
            .entrySet()
            .stream()
            .filter(entry -> entry.getValue() > part.count)
            .map(entry -> new ScreenComponent27.Entry(entry.getKey(), entry.getValue() - part.count, part.aaG.getOrDefault(entry.getKey(), 1)))
            .toList();
   }

   public record Entry(Identifier aaD, int aaE, int aaF) {

      public Identifier aaDAlt() {
         return this.aaD;
      }

      public int aaFAlt() {
         return this.aaE;
      }

      public int getInt() {
         return this.aaF;
      }
   }

   public static final class Part {
      public int count;
      public final Map<Identifier, Integer> aaG = new HashMap<>();
      public final Map<Identifier, Integer> aaH = new LinkedHashMap<>();
   }
}
