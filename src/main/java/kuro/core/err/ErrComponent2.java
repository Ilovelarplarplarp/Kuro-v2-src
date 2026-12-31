package kuro.core.err;

import java.util.ArrayList;
import java.util.List;

public final class ErrComponent2 {
   public transient boolean flag = false;
   public String text = "rtp";
   public int count = -1;
   public int countAlt = 12;
   public int countNext = 96;
   public int countMain = 40;
   public boolean flagAlt = true;
   public boolean flagNext = true;
   public List<String> list = new ArrayList<>(
      List.of("minecraft:cobblestone", "minecraft:cobbled_deepslate", "minecraft:deepslate", "minecraft:stone", "minecraft:dirt", "minecraft:netherrack")
   );
   public boolean flagMain = true;
   public boolean flagSub = true;
   public int countSub = 64;
   public boolean flagExtra = true;
   public int countExtra = 3;
   public boolean flagCore = true;
   public int countCore = 8;
   public boolean flagAux = true;
   public int countAux = 14;
   public boolean flag_8 = false;
   public String textAlt = "2";
   public String textNext = "15";
   public boolean flag_9 = false;
   public boolean flag_10 = true;
   public String textMain = "sell";
   public boolean flag_11 = false;
   public boolean flag_12 = true;

   public long getLongAlt() {
      return Math.round(computeDouble(this.textAlt, 0.0, 48.0) * 3600000.0);
   }

   public long getLong() {
      return Math.round(Math.max(1.0, computeDouble(this.textNext, 1.0, 1440.0)) * 60000.0);
   }

   public static double computeDouble(String string, double d, double e) {
      try {
         double dVal = Double.parseDouble(string.strip().replace(',', '.'));
         return Double.isFinite(dVal) ? Math.clamp(dVal, d, e) : 0.0;
      } catch (RuntimeException err2) {
         return 0.0;
      }
   }

   public static String formatTextAlt(String string, String string2) {
      if (string == null) {
         return string2;
      }

      String str = string.replaceAll("[^0-9.,]", "");
      return str.length() > 5 ? str.substring(0, 5) : str;
   }

   public String getTextAlt() {
      return formatText(this.text, "rtp");
   }

   public String getText() {
      return formatText(this.textMain, "sell");
   }

   public static String formatText(String string, String string2) {
      String str = string == null ? "" : string.strip().replaceAll("\\s+", " ");
      if (str.startsWith("/")) {
         str = str.substring(1).strip();
      }

      return str.isEmpty() ? string2 : str;
   }

   public void update() {
      if (this.text == null) {
         this.text = "rtp";
      }

      this.text = this.text.stripLeading();
      if (this.text.startsWith("/")) {
         this.text = this.text.substring(1);
      }

      if (this.text.length() > 32) {
         this.text = this.text.substring(0, 32);
      }

      if (this.textMain == null) {
         this.textMain = "sell";
      }

      this.textMain = this.textMain.stripLeading();
      if (this.textMain.length() > 32) {
         this.textMain = this.textMain.substring(0, 32);
      }

      this.count = Math.clamp(this.count, -1, 53);
      this.countAlt = Math.clamp(this.countAlt, 3, 120);
      this.countNext = Math.clamp(this.countNext, 8, 256);
      this.countMain = Math.clamp(this.countMain, 0, 128);
      this.countSub = Math.clamp(this.countSub, 8, 256);
      this.countExtra = Math.clamp(this.countExtra, 1, 10);
      this.countCore = Math.clamp(this.countCore, 0, 19);
      this.countAux = Math.clamp(this.countAux, 1, 19);
      this.textAlt = formatTextAlt(this.textAlt, "2");
      this.textNext = formatTextAlt(this.textNext, "15");
      if (this.list == null) {
         this.list = new ArrayList<>();
      }

      this.list.removeIf(string -> string == null || string.isBlank());
   }
}
