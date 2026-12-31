package kuro.util.rotation;

import java.util.HashMap;
import java.util.Map;
import kuro.neo.NeoComponent;
import kuro.render.gui.GuiComponent27;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

public abstract class RotationComponent8 {
   public static final MinecraftClient AO = MinecraftClient.getInstance();
   public static final Map<String, String> AP = new HashMap<>();
   public static volatile boolean AQ = false;
   public static volatile boolean AR = true;

   public static void apply(boolean bl) {
      AR = bl;
   }

   public static boolean check() {
      return AR;
   }

   public static void applyExtra(String string) {
      if (AR) {
         if (AO.player != null && AO.world != null) {
            AO.execute(() -> {
               if (AO.player != null && AO.world != null) {
                  GuiComponent27.apply(Text.of(string));
               } else {
                  NeoComponent.LOGGER.info("{}", Formatting.strip(string));
               }
            });
         } else {
            NeoComponent.LOGGER.info("{}", Formatting.strip(string));
         }
      }
   }

   public static void apply_10(String string) {
      applyExtra(formatText("§bNeoPathfinder", string));
      NeoComponent.LOGGER.info("{}", string == null ? "null" : Formatting.strip(string));
   }

   public static void apply_12(String string) {
      applyExtra("§c§l[WARNING] §8» §e" + string);
      NeoComponent.LOGGER.warn("{}", string == null ? "null" : Formatting.strip(string));
   }

   public static void applyAlt(String string) {
      applyExtra("§l§4§kZ§r§l§4[NeoPathfinder]§kH§r §8» §c" + string);
      NeoComponent.LOGGER.error("{}", string == null ? "null" : Formatting.strip(string));
   }

   public static void apply(String string) {
      apply_10(string);
   }

   public static void applyNext(String string) {
      if (!matches("debug", string)) {
         if (AQ && AO.player != null) {
            applyExtra("§l§2[NeoPathfinder] §8» §7" + string);
            NeoComponent.LOGGER.debug("{}", string == null ? "null" : Formatting.strip(string));
         } else {
            NeoComponent.LOGGER.info("{}", string == null ? "null" : Formatting.strip(string));
         }
      }
   }

   public static void applyExt(String string) {
      NeoComponent.LOGGER.info("{}", string == null ? "null" : Formatting.strip(string));
   }

   public static void applyEx(String string) {
      NeoComponent.LOGGER.info("{}", string == null ? "null" : Formatting.strip(string));
   }

   public static void apply(String string, String string2, Long long_) {
      if (!matches("notification", string2)) {
         applyNext("Notification: " + string + " - " + string2);
      }
   }

   public static boolean matches(String string, String string2) {
      if (AP.containsKey(string) && AP.get(string).equals(string2)) {
         return true;
      }

      AP.put(string, string2);
      return false;
   }

   public static String formatText(String string, String string2) {
      return Formatting.RED + "[" + Formatting.BLUE + string + Formatting.RED + "] §8» §e" + string2;
   }

   public abstract String getText();

   public void apply_11(String string) {
      applyNext(this.formatText(string));
   }

   public void applyMain(String string) {
      apply_10(this.formatText(string));
   }

   public void applyAux(String string) {
      applyAlt(this.formatText(string));
   }

   public void apply_13(String string) {
      apply_12(this.formatText(string));
   }

   public void applySub(String string) {
      apply(this.formatText(string));
   }

   public String formatText(String string) {
      return "[" + this.getText() + "] " + string;
   }
}
