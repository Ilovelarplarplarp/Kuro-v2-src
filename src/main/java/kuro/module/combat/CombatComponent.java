package kuro.module.combat;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class CombatComponent {
   public static final String TEXT = "time,opponent,result,seconds,myHits,theirHits,firstHit,myBestCombo,theirBestCombo,myMinHp,theirLifeAtEnd,holdTicks,myCrits,theirCrits,mySprintHits,mySweepHits,myScore,theirScore,measures";
   public String text;
   public long longVal;
   public int count;
   public int countAlt;
   public int countNext;
   public int countMain;
   public int countSub;
   public int countExtra;
   public int countCore;
   public int countAux;
   public String textAlt = "none";
   public int count_8;
   public int count_9;
   public int count_10;
   public int count_11;
   public float amount = Float.MAX_VALUE;
   public float amountAlt = Float.NaN;
   public final Map<String, Integer> map = new TreeMap<>();
   public final Map<String, Integer> mapAlt = new TreeMap<>();

   public boolean check() {
      return this.text != null;
   }

   public String getText() {
      return this.text;
   }

   public void apply(String string, long l) {
      this.text = string;
      this.longVal = l;
      this.count = this.countAlt = this.count_8 = this.count_9 = this.count_10 = this.count_11 = 0;
      this.countNext = this.countMain = this.countSub = this.countExtra = this.countCore = this.countAux = 0;
      this.textAlt = "none";
      this.amount = Float.MAX_VALUE;
      this.amountAlt = Float.NaN;
      this.map.clear();
      this.mapAlt.clear();
   }

   public void update() {
      this.apply(false, false, false);
   }

   public void apply(boolean bl, boolean bl2, boolean bl3) {
      if (this.check()) {
         if (this.count + this.countAlt == 0) {
            this.textAlt = "me";
         }

         this.count++;
         if (bl) {
            this.countNext++;
         }

         if (bl2) {
            this.countSub++;
         }

         if (bl3) {
            this.countExtra++;
         }

         this.count_9 = 0;
         this.count_10 = Math.max(this.count_10, ++this.count_8);
         this.countCore = this.countCore + (bl ? 2 : 1) + (this.count_8 >= 3 ? 1 : 0);
      }
   }

   public void updateAlt() {
      this.apply(false);
   }

   public void apply(boolean bl) {
      if (this.check()) {
         if (this.count + this.countAlt == 0) {
            this.textAlt = "them";
         }

         this.countAlt++;
         if (bl) {
            this.countMain++;
         }

         this.count_8 = 0;
         this.count_11 = Math.max(this.count_11, ++this.count_9);
         this.countAux = this.countAux + (bl ? 2 : 1) + (this.count_9 >= 3 ? 1 : 0);
      }
   }

   public int getIntAlt() {
      return this.countNext;
   }

   public int getIntNext() {
      return this.countMain;
   }

   public int getIntMain() {
      return this.countSub;
   }

   public int getIntExtra() {
      return this.countExtra;
   }

   public int getIntSub() {
      return this.countCore;
   }

   public int getInt() {
      return this.countAux;
   }

   public void apply(String string) {
      if (this.check()) {
         this.map.merge(string, 1, Integer::sum);
      }
   }

   public void apply(String string, int i) {
      if (this.check()) {
         this.mapAlt.merge(string, i, Integer::sum);
      }
   }

   public void apply(float f, float g) {
      if (this.check()) {
         this.amount = Math.min(this.amount, f);
         this.amountAlt = g;
      }
   }

   public String formatText(String string, long l) {
      if (!this.check()) {
         return null;
      }

      StringBuilder sb = new StringBuilder();
      this.map.forEach((stringx, integer) -> sb.append(sb.isEmpty() ? "" : " ").append(stringx).append('=').append(integer));
      StringBuilder sb2 = new StringBuilder();
      this.mapAlt.forEach((stringx, integer) -> sb2.append(sb2.isEmpty() ? "" : " ").append(stringx).append('=').append(integer));
      String str = String.join(
         ",",
         this.text,
         string,
         String.format(Locale.ROOT, "%.1f", (l - this.longVal) / 1000.0),
         Integer.toString(this.count),
         Integer.toString(this.countAlt),
         this.textAlt,
         Integer.toString(this.count_10),
         Integer.toString(this.count_11),
         this.amount == Float.MAX_VALUE ? "" : String.format(Locale.ROOT, "%.1f", this.amount),
         Float.isNaN(this.amountAlt) ? "" : String.format(Locale.ROOT, "%.1f", this.amountAlt),
         sb.toString(),
         Integer.toString(this.countNext),
         Integer.toString(this.countMain),
         Integer.toString(this.countSub),
         Integer.toString(this.countExtra),
         Integer.toString(this.countCore),
         Integer.toString(this.countAux),
         sb2.toString()
      );
      this.text = null;
      return str;
   }

   public static void apply(Path path, String string) {
      try {
         Files.createDirectories(path.getParent());
         String str = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
         String str2 = (
               Files.exists(path)
                  ? ""
                  : "time,opponent,result,seconds,myHits,theirHits,firstHit,myBestCombo,theirBestCombo,myMinHp,theirLifeAtEnd,holdTicks,myCrits,theirCrits,mySprintHits,mySweepHits,myScore,theirScore,measures"
                     + System.lineSeparator()
            )
            + str
            + ","
            + string
            + System.lineSeparator();
         Files.writeString(path, str2, StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
      } catch (IOException ioErr) {
      }
   }

   public static String formatText(String string, String string2, String string3) {
      if (string != null && string2 != null && string3 != null) {
         String str = string.strip().replaceFirst("^[^A-Za-z0-9_]+", "");
         Matcher matcher2 = Pattern.compile("(\\S+)\\s+WINNER!").matcher(str);
         if (matcher2.find()) {
            if (matcher2.group(1).equals(string2)) {
               return "win";
            }

            if (matcher2.group(1).equals(string3)) {
               return "loss";
            }
         }

         boolean flag = str.contains(" was ") || str.contains(" has been ") || str.contains(" died") || str.contains(" fell ");
         if (!flag) {
            return null;
         } else if (str.startsWith(string2 + " ")) {
            return "loss";
         } else {
            return str.startsWith(string3 + " ") ? "win" : null;
         }
      } else {
         return null;
      }
   }
}
