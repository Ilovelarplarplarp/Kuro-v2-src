package kuro.core.io;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.text.OrderedText;
import net.minecraft.text.Style;

public final class IoComponent8 {
   public static volatile IoComponent8.Contract ref;

   public static void applyAlt(IoComponent8.Contract arg) {
      ref = arg;
   }

   public static void apply(IoComponent8.Contract arg) {
      if (ref == arg) {
         ref = null;
      }
   }

   public static IoComponent8.Contract get() {
      return ref;
   }

   public static OrderedText computeOrderedText(OrderedText orderedText) {
      IoComponent8.Contract contract = ref;
      if (contract != null && contract.check() && orderedText != null) {
         String str = contract.getTextAlt();
         String str2 = contract.getText();
         return str != null && !str.isEmpty() && str2 != null && !str2.isEmpty() ? computeOrderedText(orderedText, str, str2) : orderedText;
      } else {
         return orderedText;
      }
   }

   public static String formatText(String string) {
      IoComponent8.Contract contract = ref;
      if (contract != null && contract.check() && string != null && !string.isEmpty()) {
         String str = contract.getTextAlt();
         String str2 = contract.getText();
         if (str == null || str.isEmpty() || str2 == null || str2.isEmpty()) {
            return string;
         } else {
            return computeInt(string, str, 0) < 0 ? string : formatText(string, str, str2);
         }
      } else {
         return string;
      }
   }

   public static OrderedText computeOrderedText(OrderedText orderedText, String string, String string2) {
      ArrayList list2 = new ArrayList();
      ArrayList list3 = new ArrayList();
      StringBuilder sb = new StringBuilder();
      orderedText.accept((i, style, j) -> {
         list2.add(style);
         list3.add(j);
         sb.appendCodePoint(j);
         return true;
      });
      String str = sb.toString();
      if (computeInt(str, string, 0) < 0) {
         return orderedText;
      }

      int[] numArr = new int[str.length() + 1];
      int num = 0;

      for (int num2 = 0; num2 < str.length(); num++) {
         numArr[num2] = num;
         int num3 = str.codePointAt(num2);
         num2 += Character.charCount(num3);
      }

      numArr[str.length()] = num;
      ArrayList list4 = new ArrayList();
      int num4 = 0;

      while ((num4 = computeInt(str, string, num4)) >= 0) {
         list4.add(new int[]{num4, string.length()});
         num4 += string.length();
      }

      ArrayList list5 = new ArrayList(list3.size() + 8);
      ArrayList list6 = new ArrayList(list2.size() + 8);
      int num5 = 0;

      while (num5 < str.length()) {
         int[] numArr2 = compute(list4, num5);
         if (numArr2 != null) {
            Style style2 = computeStyle(list2, numArr[num5]);
            string2.codePoints().forEach(i -> {
               list5.add(i);
               list6.add(style2);
            });
            num5 += numArr2[1];
         } else {
            int num6 = str.codePointAt(num5);
            list5.add(num6);
            list6.add(computeStyle(list2, numArr[num5]));
            num5 += Character.charCount(num6);
         }
      }

      return characterVisitor -> {
         int elem = 0;

         for (int elem2 = 0; elem2 < list5.size(); elem2++) {
            if (!characterVisitor.accept(elem++, (Style)list6.get(elem2), (Integer)list5.get(elem2))) {
               return false;
            }
         }

         return true;
      };
   }

   public static Style computeStyle(List<Style> list, int i) {
      if (list.isEmpty()) {
         return Style.EMPTY;
      }

      int num = Math.max(0, Math.min(i, list.size() - 1));
      return (Style)list.get(num);
   }

   public static int[] compute(List<int[]> list, int i) {
      for (int[] numArr : list) {
         if (numArr[0] == i) {
            return numArr;
         }
      }

      return null;
   }

   public static int computeInt(String string, String string2, int i) {
      int num = string.length() - string2.length();

      for (int num2 = Math.max(0, i); num2 <= num; num2++) {
         if (string.regionMatches(true, num2, string2, 0, string2.length())) {
            return num2;
         }
      }

      return -1;
   }

   public static String formatText(String string, String string2, String string3) {
      StringBuilder sb = new StringBuilder(string.length() + 16);
      int num = 0;

      while (num < string.length()) {
         if (string.regionMatches(true, num, string2, 0, string2.length())) {
            sb.append(string3);
            num += string2.length();
         } else {
            sb.append(string.charAt(num));
            num++;
         }
      }

      return sb.toString();
   }

   public interface Contract {
      boolean check();

      String getTextAlt();

      String getText();
   }
}
