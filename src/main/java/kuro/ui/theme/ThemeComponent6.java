package kuro.ui.theme;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kuro.hud.widget.WidgetComponent4;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.draw.DrawComponent;
import kuro.render.draw.DrawComponent7;

public final class ThemeComponent6 {
   public static final String amP = "–";
   public static final RegistryMode[] amQ = new RegistryMode[]{
      RegistryMode.REF,
      RegistryMode.REFAlt,
      RegistryMode.REFNext,
      RegistryMode.REFMain,
      RegistryMode.REFSub,
      RegistryMode.REFExtra,
      RegistryMode.REFCore,
      RegistryMode.REFAux,
      RegistryMode.REF_8,
      RegistryMode.REF_9
   };

   public static DrawComponent7 compute(RegistryMode arg) {
      return switch (switch (arg) {
         case REF -> 92911064 - 2131656861;
         case REFAlt -> -1045627562 ^ 423788172;
         case REFNext -> 1221657475 ^ 448372818;
         case REFMain -> -1613767384 ^ 442416156;
         case REFSub -> -1632294238 ^ -1175900521;
         case REFCore -> 1688173971 - 976522095;
         case REF_9 -> 425580610 - -454968151;
         default -> -368148503 - -1796173577;
      }) {
         default -> DrawComponent.atL;
         case -2038745797 -> DrawComponent.atJ;
         case -655457318 -> DrawComponent.aub;
         case 660341813 -> DrawComponent.atM;
         case 711651876 -> DrawComponent.atO;
         case 880548761 -> DrawComponent.aud;
         case 1382589393 -> DrawComponent.atK;
         case 1428025074 -> DrawComponent.atN;
      };
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static List<ThemeComponent6.Entry> getListAlt() {
      ArrayList list = new ArrayList();

      label28:
      for (RegistryMode registryMode : amQ) {
         if (!RegistryComponent.REF.computeListAlt(registryMode).isEmpty()) {
            list.add(new ThemeComponent6.Entry(registryMode.name().toLowerCase(Locale.ROOT), registryMode.getText(), registryMode, compute(registryMode)));
         } else {
            switch (970448526 ^ -939285295) {
               case -1630730825:
               default:
                  continue;
               case -237733281:
            }
         }

         label23:
         while (true) {
            label18:
            switch (-247527052 - 1383203773) {
               case -1630730825:
               default:
                  continue label28;
               case -237733281:
            }
         }
      }

      return list;
   }

   public static ThemeComponent6.Entry compute(String string) {
      label28:
      for (ThemeComponent6.Entry mapEntry : getListAlt()) {
         if (mapEntry.amTAlt().equals(string)) {
            return mapEntry;
         }

         int num = -91791987 ^ 1564118777;

         while (true) {
            switch (num) {
               case -2055195664:
               default:
                  continue label28;
               case -1480731788:
                  num = -318953709 - 1736241955;
            }
         }
      }

      List list = getListAlt();
      return list.isEmpty() ? null : (ThemeComponent6.Entry)list.get(0);
   }

   public static ThemeComponent6.Entry compute(RegistryComponent4 arg) {
      return new ThemeComponent6.Entry(arg.getMain().name().toLowerCase(Locale.ROOT), arg.getMain().getText(), arg.getMain(), compute(arg.getMain()));
   }

   public static int computeInt(String string) {
      List list = getListAlt();
      int num = 0;

      label23:
      while (num < list.size()) {
         if (((ThemeComponent6.Entry)list.get(num)).amTAlt().equals(string)) {
            return num;
         }

         int num2 = -808396163 + -1219011223;

         while (true) {
            switch (num2) {
               case -2027407386:
               default:
                  num++;
                  num2 = -398455049 - 1282826759;
                  break;
               case -1681281808:
                  continue label23;
            }
         }
      }

      return 0;
   }

   public static List<RegistryComponent4> computeList(String string) {
      ThemeComponent6.Entry mapEntry = compute(string);
      return mapEntry == null ? List.of() : RegistryComponent.REF.computeListAlt(mapEntry.amUAlt());
   }

   public static List<RegistryComponent4> getList() {
      ArrayList list = new ArrayList();

      for (ThemeComponent6.Entry mapEntry : getListAlt()) {
         list.addAll(RegistryComponent.REF.computeListAlt(mapEntry.amUAlt()));
      }

      return list;
   }

   public static RegistryComponent4 computeAlt(String string) {
      return RegistryComponent.REF.compute(string);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static int getInt() {
      int num = 0;

      label28:
      for (RegistryComponent4 registryComponent4 : RegistryComponent.REF.getList()) {
         if (registryComponent4.check_36()) {
            num++;
         } else {
            switch (2141520592 - 1195361596) {
               case 946158996:
               default:
                  break;
               case 1212327889:
                  continue;
            }
         }

         label23:
         while (true) {
            label18:
            switch (571055771 + 641272118) {
               case 946158996:
               default:
                  break;
               case 1212327889:
                  continue label28;
            }
         }
      }

      return num;
   }

   public static boolean matches(int i) {
      return i != -1 && i >= 0;
   }

   public static String formatText(int i) {
      if (!matches(i)) {
         return "–";
      }

      int num = 1511560256 ^ -1856054387;

      while (true) {
         switch (num) {
            case -884584499:
            default:
               if (i >= 1000) {
                  return "MB" + (i - 1000 + 1);
               }

               num = 289670545 - -350176115;
               break;
            case 639846660:
               return ThemeComponent17.formatText(i, 0);
         }
      }
   }

   public static String formatText(RegistryComponent4 arg) {
      return formatText(arg.getInt());
   }

   public static RegistryComponent4 compute(int i) {
      if (!matches(i)) {
         return null;
      }

      label27:
      for (RegistryComponent4 registryComponent4 : RegistryComponent.REF.getList()) {
         if (registryComponent4.getInt() == i) {
            return registryComponent4;
         }

         int num = 90836979 + 1748175374;

         while (true) {
            switch (num) {
               case 479091544:
               default:
                  continue label27;
               case 1839012353:
                  num = -1207340318 ^ -1534645830;
            }
         }
      }

      return null;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static void apply(RegistryComponent4 arg, int i) {
      if (matches(i)) {
         label34:
         for (RegistryComponent4 registryComponent4 : RegistryComponent.REF.getList()) {
            if (registryComponent4 != arg && registryComponent4.getInt() == i) {
               registryComponent4.applyMain(-1);
            } else {
               switch (-532132639 - 222771156) {
                  case -754903795:
                  default:
                     break;
                  case 2009066133:
                     continue;
               }
            }

            label24:
            while (true) {
               label19:
               switch (1189378869 - -819687264) {
                  case -754903795:
                  default:
                     break;
                  case 2009066133:
                     continue label34;
               }
            }
         }
      }

      arg.applyMain(i);
      update();
   }

   public static void update() {
      try {
         WidgetComponent4.get().updateExtra();
      } catch (Throwable err) {
      }
   }

   public record Entry(String amS, String amT, RegistryMode amU, DrawComponent7 amV) {

      public String amTAlt() {
         return this.amS;
      }

      public String getText() {
         return this.amT;
      }

      public RegistryMode amUAlt() {
         return this.amU;
      }

      public DrawComponent7 amVAlt() {
         return this.amV;
      }
   }
}
