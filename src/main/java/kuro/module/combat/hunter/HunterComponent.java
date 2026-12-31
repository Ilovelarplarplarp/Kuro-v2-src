package kuro.module.combat.hunter;

import java.util.HashMap;
import java.util.Map;
import kuro.ui.notify.NotifyComponent;
import net.minecraft.item.ItemStack;

public final class HunterComponent {
   public static final long LONGVAL = 2500L;
   public static final Map<String, Long> MAP = new HashMap<>();
   public static final Map<String, String> MAPAlt = new HashMap<>();

   public static void apply(String string, String string2, int i, ItemStack itemStack) {
      apply(string, string2, i);
   }

   public static void apply(String string, String string2, int i) {
      NotifyComponent.apply(string, string2, compute(i));
   }

   public static void apply(String string, String string2, String string3, int i, ItemStack itemStack) {
      long longVal = System.currentTimeMillis();
      String str = string2 + "\n" + string3;
      Long longObj = MAP.get(string);
      if (longObj == null || longVal - longObj >= 2500L || !str.equals(MAPAlt.get(string))) {
         MAP.put(string, longVal);
         MAPAlt.put(string, str);
         apply(string2, string3, i);
      }
   }

   public static void update() {
      MAP.clear();
      MAPAlt.clear();
   }

   public static NotifyComponent.Mode compute(int i) {
      int num = i & 16777215;
      return num != 16761963 && num != 16743034 ? NotifyComponent.Mode.BT : NotifyComponent.Mode.BV;
   }
}
