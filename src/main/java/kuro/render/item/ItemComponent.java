package kuro.render.item;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kuro.render.draw.DrawComponent9;
import kuro.render.draw.DrawData;
import kuro.render.draw.DrawData2;
import net.minecraft.client.MinecraftClient;

public final class ItemComponent {
   public static final DrawData2 awm = DrawData2.computeNext(12.5);
   public static final double awn = 19.0;
   public static final double awo = 46.0;
   public static final double awp = 10.0;
   public static final Set<String> awq = Set.of(
      "var",
      "let",
      "const",
      "function",
      "return",
      "if",
      "else",
      "for",
      "while",
      "do",
      "break",
      "continue",
      "new",
      "true",
      "false",
      "null",
      "undefined",
      "typeof",
      "instanceof",
      "in",
      "of",
      "this",
      "switch",
      "case",
      "default",
      "try",
      "catch",
      "finally",
      "throw",
      "delete"
   );
   public static final Set<String> awr = Set.of(
      "Chat",
      "Player",
      "KeyBind",
      "Client",
      "World",
      "Time",
      "GlobalVars",
      "JsMacros",
      "JavaWrapper",
      "Kuro",
      "console",
      "event",
      "Math",
      "String",
      "Number",
      "JSON",
      "Array",
      "Object",
      "print"
   );
   public static final DrawData aws = new DrawData(0.86, 0.88, 0.92, 1.0);
   public static final DrawData awt = new DrawData(0.78, 0.6, 0.98, 1.0);
   public static final DrawData awu = new DrawData(0.6, 0.85, 0.58, 1.0);
   public static final DrawData awv = new DrawData(0.96, 0.7, 0.45, 1.0);
   public static final DrawData aww = new DrawData(0.5, 0.53, 0.6, 1.0);
   public static final DrawData awx = new DrawData(0.55, 0.78, 0.98, 1.0);
   public StringBuilder ahe = new StringBuilder();
   public int apO;
   public int apP;
   public boolean awy;
   public boolean flag;
   public boolean flagAlt = true;
   public double awz;
   public double apR;
   public int Oy = -1;
   public long awA = System.nanoTime();
   public boolean ajh;
   public final List<ItemComponent.Entry> awB = new ArrayList<>();
   public final List<ItemComponent.Entry> awC = new ArrayList<>();
   public long awD;
   public double value;
   public double valueAlt;
   public double RG;
   public double valueNext;

   public void apply(String string) {
      this.ahe = new StringBuilder(string.replace("\r\n", "\n").replace("\t", "  "));
      this.apO = this.apP = 0;
      this.awz = this.apR = 0.0;
      this.awB.clear();
      this.awC.clear();
      this.flag = false;
   }

   public String getText() {
      return this.ahe.toString();
   }

   public int computeIntNext(int i) {
      return i <= 0 ? 0 : this.ahe.lastIndexOf("\n", i - 1) + 1;
   }

   public int computeIntAlt(int i) {
      int num = this.ahe.indexOf("\n", i);
      return num < 0 ? this.ahe.length() : num;
   }

   public int computeInt(int i) {
      int num = 0;

      for (int num2 = 0; num2 < i && num2 < this.ahe.length(); num2++) {
         if (this.ahe.charAt(num2) == '\n') {
            num++;
         }
      }

      return num;
   }

   public int computeInt(int i, int j) {
      int num = 0;

      for (int num2 = 0; num2 < i; num2++) {
         int num3 = this.ahe.indexOf("\n", num);
         if (num3 < 0) {
            return this.ahe.length();
         }

         num = num3 + 1;
      }

      return Math.min(num + Math.max(0, j), this.computeIntAlt(num));
   }

   public double getDouble() {
      return awm.computeDouble("M");
   }

   public int getIntAlt() {
      return Math.min(this.apO, this.apP);
   }

   public int getInt() {
      return Math.max(this.apO, this.apP);
   }

   public boolean check() {
      return this.apO != this.apP;
   }

   public void apply(double d, double e, double f, double g, double h, double i, DrawData arg) {
      this.value = d;
      this.valueAlt = e;
      this.RG = f;
      this.valueNext = g;
      String[] strArr = this.ahe.toString().split("\n", -1);
      double dVal = this.getDouble();
      double dVal2 = Math.max(0.0, strArr.length * 19.0 + 20.0 - g + 57.0);
      this.awz = Math.max(0.0, Math.min(this.awz, dVal2));
      DrawComponent9.apply(d, e, f, g, 10.0, new DrawData(0.03, 0.035, 0.045, 0.92));
      DrawComponent9.updateAlt();
      DrawComponent9.applyAlt(d, e, f, g);
      DrawComponent9.apply(d, e, 46.0, g, 0.0, new DrawData(1.0, 1.0, 1.0, 0.02));
      int num = this.computeInt(this.apO);
      int num2 = (int)Math.max(0.0, Math.floor((this.awz - 10.0) / 19.0));
      int num3 = (int)Math.min(strArr.length - 1, Math.ceil((this.awz + g) / 19.0));
      DrawData2 drawData2 = DrawData2.computeNext(11.0);
      boolean flag2 = matches(strArr, num2);
      double dVal3 = d + 46.0 + 10.0 - this.apR;
      int num4 = this.getIntAlt();
      int num5 = this.getInt();
      int num6 = 0;

      for (int num7 = 0; num7 < num2; num7++) {
         num6 += strArr[num7].length() + 1;
      }

      for (int num8 = num2; num8 <= num3; num8++) {
         String str = strArr[num8];
         double dVal4 = e + 10.0 + num8 * 19.0 - this.awz;
         boolean flag3 = num8 + 1 == this.Oy;
         if (flag3) {
            DrawComponent9.apply(d, dVal4, f, 19.0, 0.0, new DrawData(1.0, 0.36, 0.42, 0.14));
         } else if (num8 == num && this.flagAlt && !this.awy) {
            DrawComponent9.apply(d + 46.0, dVal4, f - 46.0, 19.0, 0.0, new DrawData(1.0, 1.0, 1.0, 0.03));
         }

         if (this.check() && num5 >= num6 && num4 <= num6 + str.length()) {
            int num9 = Math.max(num4, num6) - num6;
            int num10 = Math.min(num5, num6 + str.length()) - num6;
            double dVal5 = dVal3 + num9 * dVal;
            double dVal6 = dVal3 + num10 * dVal + (num5 > num6 + str.length() ? dVal * 0.5 : 0.0);
            DrawComponent9.apply(dVal5, dVal4 + 1.0, Math.max(2.0, dVal6 - dVal5), 17.0, 3.0, arg.computeAlt(0.28));
         }

         String str2 = String.valueOf(num8 + 1);
         DrawComponent9.computeDouble(
            drawData2,
            str2,
            d + 46.0 - 10.0 - drawData2.computeDouble(str2),
            dVal4 + drawData2.computeDoubleAlt(19.0),
            flag3 ? new DrawData(1.0, 0.45, 0.5, 1.0) : (num8 == num ? aws.computeAlt(0.8) : aws.computeAlt(0.28))
         );
         DrawComponent9.updateAlt();
         DrawComponent9.applyAlt(d + 46.0, e, f - 46.0, g);
         flag2 = this.matches(str, dVal3, dVal4, flag2);
         DrawComponent9.updateMain();
         num6 += str.length() + 1;
      }

      if (this.flagAlt && !this.awy && (System.nanoTime() - this.awA) / 530000000L % 2L == 0L) {
         int num11 = num;
         int num12 = this.apO - this.computeIntNext(this.apO);
         double dVal7 = dVal3 + num12 * dVal;
         double dVal8 = e + 10.0 + num11 * 19.0 - this.awz;
         if (dVal7 >= d + 46.0 - 1.0) {
            DrawComponent9.apply(dVal7 - 0.75, dVal8 + 2.0, 1.6, 15.0, 0.8, arg);
         }
      }

      DrawComponent9.updateMain();
      if (this.ajh) {
         this.apply(h, i);
      }
   }

   public static boolean matches(String[] strings, int i) {
      boolean flag2 = false;

      for (int num = 0; num < i; num++) {
         String str = strings[num];

         for (int num2 = 0; num2 < str.length() - 1 && (flag2 || str.charAt(num2) != '/' || str.charAt(num2 + 1) != '/'); num2++) {
            if (!flag2 && str.charAt(num2) == '/' && str.charAt(num2 + 1) == '*') {
               flag2 = true;
               num2++;
            } else if (flag2 && str.charAt(num2) == '*' && str.charAt(num2 + 1) == '/') {
               flag2 = false;
               num2++;
            }
         }
      }

      return flag2;
   }

   public boolean matches(String string, double d, double e, boolean bl) {
      double dVal = this.getDouble();
      double dVal2 = e + awm.computeDoubleAlt(19.0);
      int num = 0;
      int num2 = string.length();

      while (num < num2) {
         int num3 = num;
         char ch = string.charAt(num);
         DrawData drawData;
         if (bl) {
            int num4 = string.indexOf("*/", num);
            num = num4 < 0 ? num2 : num4 + 2;
            if (num4 >= 0) {
               bl = false;
            }

            drawData = aww;
         } else if (ch == '/' && num + 1 < num2 && string.charAt(num + 1) == '/') {
            num = num2;
            drawData = aww;
         } else if (ch == '/' && num + 1 < num2 && string.charAt(num + 1) == '*') {
            int num5 = string.indexOf("*/", num + 2);
            num = num5 < 0 ? num2 : num5 + 2;
            bl = num5 < 0;
            drawData = aww;
         } else if (ch == '"' || ch == '\'' || ch == '`') {
            num++;

            while (num < num2 && string.charAt(num) != ch) {
               num += string.charAt(num) == '\\' ? 2 : 1;
            }

            num = Math.min(num2, num + 1);
            drawData = awu;
         } else if (Character.isDigit(ch)) {
            while (num < num2 && (Character.isLetterOrDigit(string.charAt(num)) || string.charAt(num) == '.')) {
               num++;
            }

            drawData = awv;
         } else if (Character.isJavaIdentifierStart(ch)) {
            while (num < num2 && Character.isJavaIdentifierPart(string.charAt(num))) {
               num++;
            }

            String str = string.substring(num3, num);
            int num6 = num;

            while (num6 < num2 && string.charAt(num6) == ' ') {
               num6++;
            }

            drawData = awq.contains(str) ? awt : (awr.contains(str) ? awx.compute(awv, 0.65) : (num6 < num2 && string.charAt(num6) == '(' ? awx : aws));
         } else {
            num++;

            while (num < num2 && !Character.isLetterOrDigit(string.charAt(num)) && "\"'`/ ".indexOf(string.charAt(num)) < 0) {
               num++;
            }

            drawData = aws.computeAlt(0.75);
         }

         String str2 = string.substring(num3, num);
         if (!str2.isBlank()) {
            DrawComponent9.computeDouble(awm, str2, d + num3 * dVal, dVal2, drawData);
         }
      }

      return bl;
   }

   public boolean matches(double d, double e) {
      return d >= this.value && d < this.value + this.RG && e >= this.valueAlt && e < this.valueAlt + this.valueNext;
   }

   public int computeInt(double d, double e) {
      int num = (int)Math.floor((e - this.valueAlt - 10.0 + this.awz) / 19.0);
      String[] strArr = this.ahe.toString().split("\n", -1);
      num = Math.max(0, Math.min(strArr.length - 1, num));
      int num2 = (int)Math.round((d - (this.value + 46.0 + 10.0 - this.apR)) / this.getDouble());
      return this.computeInt(num, Math.min(num2, strArr[num].length()));
   }

   public void apply(double d, double e, boolean bl, boolean bl2) {
      this.flagAlt = true;
      int num = this.computeInt(d, e);
      if (!bl2) {
         this.apO = num;
         if (!bl) {
            this.apP = num;
         }

         this.ajh = true;
         this.awA = System.nanoTime();
      } else {
         int num2 = num;
         int num3 = num;

         while (num2 > 0 && Character.isJavaIdentifierPart(this.ahe.charAt(num2 - 1))) {
            num2--;
         }

         while (num3 < this.ahe.length() && Character.isJavaIdentifierPart(this.ahe.charAt(num3))) {
            num3++;
         }

         this.apP = num2;
         this.apO = num3;
      }
   }

   public void apply(double d, double e) {
      if (e < this.valueAlt) {
         this.awz -= 6.0;
      }

      if (e > this.valueAlt + this.valueNext) {
         this.awz += 6.0;
      }

      this.apO = this.computeInt(d, e);
      this.updateNext();
   }

   public void update() {
      this.ajh = false;
   }

   public void apply(double d) {
      this.awz -= d * 19.0 * 3.0;
   }

   public void updateNext() {
      double dVal = 10.0 + this.computeInt(this.apO) * 19.0;
      if (dVal - this.awz < 19.0) {
         this.awz = dVal - 19.0;
      }

      if (dVal - this.awz > this.valueNext - 38.0) {
         this.awz = dVal - this.valueNext + 38.0;
      }

      this.awz = Math.max(0.0, this.awz);
      double dVal2 = (this.apO - this.computeIntNext(this.apO)) * this.getDouble();
      double dVal3 = this.RG - 46.0 - 20.0;
      if (dVal2 - this.apR > dVal3 - 20.0) {
         this.apR = dVal2 - dVal3 + 40.0;
      }

      if (dVal2 - this.apR < 0.0) {
         this.apR = Math.max(0.0, dVal2 - 40.0);
      }
   }

   public void apply(boolean bl) {
      long longVal = System.currentTimeMillis();
      if (bl && longVal - this.awD < 900L && !this.awB.isEmpty()) {
         this.awD = longVal;
      } else {
         this.awD = bl ? longVal : 0L;
         this.awB.add(new ItemComponent.Entry(this.ahe.toString(), this.apO));
         if (this.awB.size() > 300) {
            this.awB.remove(0);
         }

         this.awC.clear();
      }
   }

   public void applyAlt(String string) {
      int num = this.getIntAlt();
      int num2 = this.getInt();
      this.ahe.replace(num, num2, string);
      this.apO = this.apP = num + string.length();
      this.flag = true;
      this.awA = System.nanoTime();
      this.updateNext();
   }

   public void applyMain(String string) {
      if (!this.awy) {
         this.apply(false);
         int num = this.computeIntNext(this.apO);
         String str = formatText(this.ahe.substring(num, this.computeIntAlt(num)));
         String str2 = string.replace("\n", "\n" + str);
         int num2 = str2.indexOf(124);
         str2 = str2.replace("|", "");
         boolean flag2 = string.contains("\n") || string.endsWith(";");
         if (flag2 && this.apO - num > 0 && !this.ahe.substring(num, this.apO).isBlank()) {
            this.apO = this.apP = this.computeIntAlt(this.apO);
            str2 = "\n" + str + str2;
            num2 += 1 + str.length();
         }

         int num3 = this.getIntAlt();
         this.applyAlt(str2);
         if (num2 >= 0) {
            this.apO = this.apP = num3 + num2;
         }

         this.flagAlt = true;
         this.updateNext();
      }
   }

   public static String formatText(String string) {
      int num = 0;

      while (num < string.length() && string.charAt(num) == ' ') {
         num++;
      }

      return string.substring(0, num);
   }

   public void applyNext(String string) {
      if (!this.awy && this.flagAlt) {
         this.apply(true);
         char ch = string.length() == 1 ? string.charAt(0) : '\u0000';
         char ch2 = this.apO < this.ahe.length() ? this.ahe.charAt(this.apO) : '\u0000';
         if (!this.check() && (ch == ')' || ch == ']' || ch == '}' || ch == '"' || ch == '\'') && ch2 == ch) {
            this.apO = this.apP = this.apO + 1;
         } else {
            String str = switch (ch) {
               case '"', '\'' -> String.valueOf(ch);
               case '(' -> ")";
               case '[' -> "]";
               case '{' -> "}";
               default -> null;
            };
            boolean flag2 = ch2 == 0 || Character.isWhitespace(ch2) || ")]};,".indexOf(ch2) >= 0;
            if (str != null && this.check()) {
               String str2 = this.ahe.substring(this.getIntAlt(), this.getInt());
               int num = this.getIntAlt();
               this.applyAlt(string + str2 + str);
               this.apP = num + 1;
               this.apO = num + 1 + str2.length();
            } else if (str != null && flag2) {
               this.applyAlt(string + str);
               this.apO = this.apP = this.apO - 1;
            } else {
               this.applyAlt(string);
            }
         }
      }
   }

   public boolean matches(int i, boolean bl, boolean bl2) {
      if (!this.flagAlt) {
         return false;
      }

      this.awA = System.nanoTime();
      MinecraftClient minecraftClient = MinecraftClient.getInstance();
      if (bl) {
         switch (i) {
            case 47:
               this.updateMain();
               return true;
            case 65:
               this.apP = 0;
               this.apO = this.ahe.length();
               return true;
            case 67:
            case 88:
               if (!this.check()) {
                  this.apP = this.computeIntNext(this.apO);
                  this.apO = Math.min(this.ahe.length(), this.computeIntAlt(this.apO) + 1);
               }

               minecraftClient.keyboard.setClipboard(this.ahe.substring(this.getIntAlt(), this.getInt()));
               if (i == 88 && !this.awy) {
                  this.apply(false);
                  this.applyAlt("");
               } else if (i == 67) {
                  this.apP = this.apO;
               }

               return true;
            case 68:
               if (this.awy) {
                  return true;
               }

               this.apply(false);
               int num = this.computeIntNext(this.apO);
               int num2 = this.computeIntAlt(this.apO);
               String str = this.ahe.substring(num, num2);
               this.ahe.insert(num2, "\n" + str);
               this.apO = this.apP = this.apO + str.length() + 1;
               this.flag = true;
               return true;
            case 86:
               if (this.awy) {
                  return true;
               }

               this.apply(false);
               this.applyAlt(minecraftClient.keyboard.getClipboard().replace("\r\n", "\n").replace("\t", "  "));
               return true;
            case 89:
               this.updateSub();
               return true;
            case 90:
               if (bl2) {
                  this.updateSub();
               } else {
                  this.updateAlt();
               }

               return true;
            case 268:
               this.applyAlt(0, bl2);
               return true;
            case 269:
               this.applyAlt(this.ahe.length(), bl2);
               return true;
         }
      }

      int num3 = this.computeIntNext(this.apO);
      int num4 = this.computeIntAlt(this.apO);
      switch (i) {
         case 257:
         case 335:
            if (this.awy) {
               return true;
            }

            this.apply(false);
            String str2 = formatText(this.ahe.substring(num3, num4));
            char ch = this.apO > 0 ? this.ahe.charAt(this.apO - 1) : '\u0000';
            char ch2 = this.apO < this.ahe.length() ? this.ahe.charAt(this.apO) : '\u0000';
            boolean flag2 = ch == '{' || ch == '(' || ch == '[';
            if (flag2 && ch2 == compute(ch)) {
               this.applyAlt("\n" + str2 + "  \n" + str2);
               this.apO = this.apP = this.apO - str2.length() - 1;
            } else {
               this.applyAlt("\n" + str2 + (flag2 ? "  " : ""));
            }
            break;
         case 258:
            if (this.awy) {
               return true;
            }

            this.apply(false);
            if (bl2 || this.check() && this.ahe.substring(this.getIntAlt(), this.getInt()).contains("\n")) {
               this.applyAlt(!bl2);
            } else {
               this.applyAlt((this.apO - num3) % 2 == 1 ? " " : "  ");
            }
            break;
         case 259:
            if (this.awy) {
               return true;
            }

            this.apply(false);
            if (!this.check()) {
               if (this.apO == 0) {
                  return true;
               }

               char ch3 = this.ahe.charAt(this.apO - 1);
               char ch4 = this.apO < this.ahe.length() ? this.ahe.charAt(this.apO) : '\u0000';
               String str3 = this.ahe.substring(num3, this.apO);
               if (bl) {
                  this.apP = this.computeIntSub(this.apO);
               } else if (str3.length() >= 2 && str3.isBlank()) {
                  this.apP = this.apO - (str3.length() % 2 == 0 ? 2 : 1);
               } else {
                  this.apP = this.apO - 1;
               }

               if ("([{\"'".indexOf(ch3) >= 0 && ch4 == compute(ch3) && !bl) {
                  this.apO++;
               }
            }

            this.applyAlt("");
            break;
         case 261:
            if (this.awy) {
               return true;
            }

            this.apply(false);
            if (!this.check()) {
               if (this.apO >= this.ahe.length()) {
                  return true;
               }

               this.apO = bl ? this.computeIntMain(this.apO) : this.apO + 1;
            }

            this.applyAlt("");
            break;
         case 262:
            this.applyAlt(!bl2 && this.check() ? this.getInt() : (bl ? this.computeIntMain(this.apO) : Math.min(this.ahe.length(), this.apO + 1)), bl2);
            break;
         case 263:
            this.applyAlt(!bl2 && this.check() ? this.getIntAlt() : (bl ? this.computeIntSub(this.apO) : Math.max(0, this.apO - 1)), bl2);
            break;
         case 264:
            this.apply(1, bl2);
            break;
         case 265:
            this.apply(-1, bl2);
            break;
         case 266:
            this.apply(-((int)(this.valueNext / 19.0)) + 1, bl2);
            break;
         case 267:
            this.apply((int)(this.valueNext / 19.0) - 1, bl2);
            break;
         case 268:
            int num5 = num3 + formatText(this.ahe.substring(num3, num4)).length();
            this.applyAlt(this.apO == num5 ? num3 : num5, bl2);
            break;
         case 269:
            this.applyAlt(num4, bl2);
            break;
         default:
            return false;
      }

      return true;
   }

   public static char compute(char c) {
      return switch (c) {
         case '(' -> ')';
         case '[' -> ']';
         case '{' -> '}';
         default -> c;
      };
   }

   public void applyAlt(int i, boolean bl) {
      this.apO = Math.max(0, Math.min(this.ahe.length(), i));
      if (!bl) {
         this.apP = this.apO;
      }

      this.updateNext();
   }

   public void apply(int i, boolean bl) {
      int num = this.computeInt(this.apO);
      int num2 = this.apO - this.computeIntNext(this.apO);
      this.applyAlt(this.computeInt(Math.max(0, num + i), num2), bl);
   }

   public int computeIntSub(int i) {
      while (i > 0 && !Character.isJavaIdentifierPart(this.ahe.charAt(i - 1))) {
         i--;
      }

      while (i > 0 && Character.isJavaIdentifierPart(this.ahe.charAt(i - 1))) {
         i--;
      }

      return i;
   }

   public int computeIntMain(int i) {
      int num = this.ahe.length();

      while (i < num && !Character.isJavaIdentifierPart(this.ahe.charAt(i))) {
         i++;
      }

      while (i < num && Character.isJavaIdentifierPart(this.ahe.charAt(i))) {
         i++;
      }

      return i;
   }

   public void applyAlt(boolean bl) {
      int num = this.computeIntNext(this.getIntAlt());
      int num2 = this.computeIntAlt(this.getInt() > this.getIntAlt() && this.ahe.charAt(this.getInt() - 1) == '\n' ? this.getInt() - 1 : this.getInt());
      String[] strArr = this.ahe.substring(num, num2).split("\n", -1);
      StringBuilder sb = new StringBuilder();

      for (int num3 = 0; num3 < strArr.length; num3++) {
         String str = strArr[num3];
         if (bl) {
            str = "  " + str;
         } else {
            str = str.startsWith("  ") ? str.substring(2) : (str.startsWith(" ") ? str.substring(1) : str);
         }

         sb.append(str);
         if (num3 < strArr.length - 1) {
            sb.append('\n');
         }
      }

      this.ahe.replace(num, num2, sb.toString());
      this.apP = num;
      this.apO = num + sb.length();
      this.flag = true;
   }

   public void updateMain() {
      if (!this.awy) {
         this.apply(false);
         int num = this.computeIntNext(this.getIntAlt());
         int num2 = this.computeIntAlt(this.getInt());
         String[] strArr = this.ahe.substring(num, num2).split("\n", -1);
         boolean flag2 = true;

         for (String str : strArr) {
            if (!str.isBlank() && !str.trim().startsWith("//")) {
               flag2 = false;
            }
         }

         StringBuilder sb = new StringBuilder();

         for (int num3 = 0; num3 < strArr.length; num3++) {
            String str2 = strArr[num3];
            String str3 = formatText(str2);
            if (!str2.isBlank()) {
               str2 = flag2 ? str3 + str2.trim().replaceFirst("^// ?", "") : str3 + "// " + str2.substring(str3.length());
            }

            sb.append(str2);
            if (num3 < strArr.length - 1) {
               sb.append('\n');
            }
         }

         boolean flag3 = this.getIntAlt() == this.getInt();
         int num4 = this.apO - this.computeIntNext(this.apO);
         this.ahe.replace(num, num2, sb.toString());
         if (flag3) {
            this.apO = this.apP = Math.min(num + num4 + (flag2 ? -3 : 3), this.computeIntAlt(num));
         } else {
            this.apP = num;
            this.apO = num + sb.length();
         }

         this.apO = Math.max(num, this.apO);
         this.apP = Math.max(num, Math.min(this.apP, this.ahe.length()));
         this.flag = true;
      }
   }

   public void updateAlt() {
      if (!this.awB.isEmpty() && !this.awy) {
         this.awC.add(new ItemComponent.Entry(this.ahe.toString(), this.apO));
         ItemComponent.Entry mapEntry = this.awB.remove(this.awB.size() - 1);
         this.ahe = new StringBuilder(mapEntry.awE);
         this.apO = this.apP = Math.min(mapEntry.awF, this.ahe.length());
         this.flag = true;
         this.awD = 0L;
         this.updateNext();
      }
   }

   public void updateSub() {
      if (!this.awC.isEmpty() && !this.awy) {
         this.awB.add(new ItemComponent.Entry(this.ahe.toString(), this.apO));
         ItemComponent.Entry mapEntry = this.awC.remove(this.awC.size() - 1);
         this.ahe = new StringBuilder(mapEntry.awE);
         this.apO = this.apP = Math.min(mapEntry.awF, this.ahe.length());
         this.flag = true;
         this.updateNext();
      }
   }

   public record Entry(String awE, int awF) {

      public String awEAlt() {
         return this.awE;
      }

      public int awFAlt() {
         return this.awF;
      }
   }
}
