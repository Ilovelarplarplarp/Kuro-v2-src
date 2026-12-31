package kuro.module.economy;

import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import net.minecraft.item.Item;

public final class EconomyComponent {
   public boolean check() {
      return false;
   }

   public String getText() {
      return "Auto-buy unavailable";
   }

   public long getLong() {
      return 0L;
   }

   public void apply(List<EconomyComponent.Entry2> list, long l, Consumer<EconomyComponent.Entry> consumer) {
      if (consumer != null) {
         consumer.accept(new EconomyComponent.Entry(Map.of(), 0L, List.of("auto-buy is not part of this build (no money handling)")));
      }
   }

   public void update() {
   }

   public record Entry(Map<Item, Integer> map, long longVal, List<String> list) {

      public Map<Item, Integer> mapAlt() {
         return this.map;
      }

      public long longValAlt() {
         return this.longVal;
      }

      public List<String> listAlt() {
         return this.list;
      }
   }

   public record Entry2(Item item, int count) {

      public Item itemAlt() {
         return this.item;
      }

      public int countAlt() {
         return this.count;
      }
   }
}
