package kuro.core.world;

import kuro.hud.widget.WidgetComponent4;
import kuro.render.gl.GlComponent3;
import kuro.render.gui.GuiComponent12;
import net.minecraft.client.MinecraftClient;

public class WorldComponent extends WorldComponent9<Integer> {
   public int count;
   public boolean flag;
   public static final int COUNT = 65536;
   public static final int COUNTAlt = 131072;
   public static final int COUNTNext = 262144;
   public static final int COUNTMain = 524288;
   public static final int COUNTSub = 983040;

   public WorldComponent(String string, int i) {
      super(string);
      this.count = i;
   }

   public WorldComponent(String string, String string2, int i) {
      super(string, string2);
      this.count = i;
   }

   public Integer getInteger() {
      return this.count;
   }

   public void apply(Integer integer) {
      if (integer != null && this.count != integer) {
         this.count = integer;
         WidgetComponent4.get().updateExtra();
         this.applyAlt(integer);
      }
   }

   public boolean check() {
      return GuiComponent12.matches(this.getInteger());
   }

   public boolean matches(int i) {
      if (!this.flag) {
         return false;
      } else if (i == 256) {
         this.flag = false;
         return true;
      } else if (i != 259 && i != 261) {
         this.apply(i);
         this.flag = false;
         return true;
      } else {
         this.apply(-1);
         this.flag = false;
         return true;
      }
   }

   public boolean checkMain() {
      return this.flag;
   }

   public void apply(boolean bl) {
      this.flag = bl;
   }

   public void update() {
      this.flag = !this.flag;
   }

   public String getText() {
      return formatText(this.getInteger());
   }

   public static int computeInt(int i) {
      return i > 0 ? i & -983041 : i;
   }

   public static int computeIntAlt(int i) {
      return i > 0 ? i & 983040 : 0;
   }

   public static int getInt() {
      MinecraftClient minecraftClient = MinecraftClient.getInstance();
      if (minecraftClient != null && minecraftClient.getWindow() != null) {
         long longVal = minecraftClient.getWindow().getHandle();
         int num = 0;
         if (matches(longVal, 340) || matches(longVal, 344)) {
            num |= 65536;
         }

         if (matches(longVal, 341) || matches(longVal, 345)) {
            num |= 131072;
         }

         if (matches(longVal, 342) || matches(longVal, 346)) {
            num |= 262144;
         }

         if (matches(longVal, 343) || matches(longVal, 347)) {
            num |= 524288;
         }

         return num;
      } else {
         return 0;
      }
   }

   public static boolean matches(long l, int i) {
      return GlComponent3.computeIntAlt(l, i) == 1;
   }

   public static boolean matchesAlt(int i) {
      return i == 340 || i == 344 || i == 341 || i == 345 || i == 342 || i == 346 || i == 343 || i == 347;
   }

   public static String formatText(int i) {
      int num = computeIntAlt(i);
      if (num != 0) {
         StringBuilder sb = new StringBuilder();
         if ((num & 131072) != 0) {
            sb.append("Ctrl+");
         }

         if ((num & 65536) != 0) {
            sb.append("Shift+");
         }

         if ((num & 262144) != 0) {
            sb.append("Alt+");
         }

         if ((num & 524288) != 0) {
            sb.append("Super+");
         }

         return sb + formatText(computeInt(i));
      } else {
         if (i == -1 || i == -1) {
            return "None";
         }

         if (i >= 1000 && i < 1008) {
            return switch (i - 1000) {
               case 0 -> "LClick";
               case 1 -> "RClick";
               case 2 -> "MClick";
               case 3 -> "M4";
               case 4 -> "M5";
               case 5 -> "M6";
               case 6 -> "M7";
               case 7 -> "M8";
               default -> "Mouse" + (i - 1000 + 1);
            };
         } else if (i >= 0 && i < 8) {
            return switch (i) {
               case 0 -> "LClick";
               case 1 -> "RClick";
               case 2 -> "MClick";
               case 3 -> "M4";
               case 4 -> "M5";
               case 5 -> "M6";
               case 6 -> "M7";
               case 7 -> "M8";
               default -> "Mouse" + (i + 1);
            };
         } else {
            if (i >= 65 && i <= 90) {
               return String.valueOf((char)(65 + (i - 65)));
            }

            if (i >= 48 && i <= 57) {
               return String.valueOf((char)(48 + (i - 48)));
            }

            if (i >= 290 && i <= 314) {
               return "F" + (i - 290 + 1);
            }

            return switch (i) {
               case 32 -> "SPACE";
               case 39 -> "'";
               case 44 -> ",";
               case 45 -> "-";
               case 46 -> ".";
               case 47 -> "/";
               case 59 -> ";";
               case 61 -> "=";
               case 91 -> "[";
               case 92 -> "\\";
               case 93 -> "]";
               case 96 -> "`";
               case 256 -> "ESC";
               case 257 -> "ENTER";
               case 258 -> "TAB";
               case 259 -> "BACKSPACE";
               case 260 -> "INS";
               case 261 -> "DELETE";
               case 262 -> "RIGHT";
               case 263 -> "LEFT";
               case 264 -> "DOWN";
               case 265 -> "UP";
               case 266 -> "PGUP";
               case 267 -> "PGDN";
               case 268 -> "HOME";
               case 269 -> "END";
               case 280 -> "CAPS";
               case 340 -> "L-SHIFT";
               case 341 -> "L-CTRL";
               case 342 -> "L-ALT";
               case 344 -> "R-SHIFT";
               case 345 -> "R-CTRL";
               case 346 -> "R-ALT";
               default -> "KEY-" + i;
            };
         }
      }
   }

   @Override
   public Integer getObject() {
      return this.getInteger();
   }
}
