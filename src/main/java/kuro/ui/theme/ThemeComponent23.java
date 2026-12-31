package kuro.ui.theme;

import dev.kuroplus.api.ThemeCatalog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import kuro.render.draw.DrawData;
import kuro.render.draw.DrawData2;
import org.slf4j.LoggerFactory;

public final class ThemeComponent23 {
   public static DrawData aqM;
   public static DrawData aqN;
   public static DrawData aqO;
   public static DrawData Sb;
   public static DrawData aqP;
   public static DrawData aqQ;
   public static DrawData Sc;
   public static DrawData aqR;
   public static DrawData RN;
   public static DrawData RZ;
   public static DrawData aqS;
   public static DrawData aqT;
   public static final DrawData aqU = DrawData.asL;
   public static final DrawData aqV = DrawData.asK;
   public static final String aqW = "Custom";
   public static final String aqX = "Kuro";
   public static final List<Integer> aqY = List.of(
      461330, 790813, 593175, 988450, 1251881, 1581361, 1844278, 2634311, 15265531, 12569052, 9674936, 7042960, 6986712
   );
   public static final Map<Integer, List<Integer>> aqZ = new HashMap<>();
   public static ThemeCatalog ara;
   public static DrawData Se;
   public static DrawData arb;
   public static String ajg = "Kuro";
   public static int CH;
   public static int arc = -1;
   public static int ard = -1;
   public static long are;
   public static final DrawData2 arf = DrawData2.compute(14.0, 700).computeAlt(-0.01);
   public static final DrawData2 arg = DrawData2.compute(11.5, 500);
   public static final DrawData2 arh = DrawData2.compute(11.5, 500);
   public static final DrawData2 ari = DrawData2.compute(11.5, 600);
   public static final DrawData2 arj = DrawData2.compute(13.0, 400);
   public static final DrawData2 ark = DrawData2.compute(13.0, 600);
   public static final DrawData2 arl = DrawData2.compute(11.5, 500);
   public static final DrawData2 arm = DrawData2.compute(13.0, 400);
   public static final DrawData2 arn = DrawData2.compute(11.5, 500);
   public static final DrawData2 aro = DrawData2.compute(12.5, 400);
   public static final DrawData2 arp = DrawData2.compute(11.0, 500);
   public static final DrawData2 arq = DrawData2.compute(13.0, 600);
   public static final DrawData2 arr = DrawData2.compute(11.5, 500);
   public static final DrawData2 ars = DrawData2.compute(12.5, 500);
   public static final DrawData2 art = DrawData2.compute(11.0, 500);
   public static final DrawData2 aru = DrawData2.compute(11.0, 500);
   public static final DrawData2 arv = DrawData2.compute(12.0, 400);
   public static final DrawData2 arw = DrawData2.compute(16.0, 700).computeAlt(-0.015);
   public static final DrawData2 arx = DrawData2.compute(12.0, 400);
   public static final DrawData2 ary = DrawData2.compute(11.0, 600);
   public static final DrawData2 arz = DrawData2.compute(12.5, 400);
   public static final DrawData2 arA = DrawData2.compute(12.0, 400);
   public static final DrawData2 arB = DrawData2.compute(12.0, 500);
   public static final DrawData2 arC = DrawData2.compute(11.5, 500);
   public static final DrawData2 arD = DrawData2.compute(11.5, 400);
   public static final DrawData2 arE = DrawData2.compute(11.5, 500);
   public static final DrawData2 arF = DrawData2.compute(11.5, 500);
   public static final DrawData2 arG = DrawData2.compute(11.5, 400);
   public static final DrawData2 arH = DrawData2.compute(11.5, 500);
   public static final DrawData2 arI = DrawData2.compute(11.0, 500);
   public static final DrawData2 arJ = DrawData2.compute(12.0, 400);
   public static final DrawData2 arK = DrawData2.compute(13.0, 700);
   public static final DrawData2 arL = DrawData2.compute(11.5, 500);
   public static final DrawData2 arM = DrawData2.compute(12.5, 500);
   public static final DrawData2 arN = DrawData2.compute(12.0, 400);

   public static void apply(ThemeCatalog themeCatalog) {
      ara = themeCatalog;
      aqZ.clear();
      arc = -1;
      are = 0L;
      arb = null;
      if (themeCatalog == null) {
         ard = -1;
         ajg = "Kuro";
         apply(aqY);
      } else {
         ard = themeCatalog.defaultIndex();
         aqZ.put(ard, themeCatalog.colors());
         ajg = (String)themeCatalog.names().get(ard);
         apply(themeCatalog.colors());
      }
   }

   public static List<String> getList() {
      ArrayList list2 = new ArrayList<>(ara == null ? List.of("Kuro") : ara.names());
      if (!list2.contains("Custom")) {
         list2.add("Custom");
      }

      return List.copyOf(list2);
   }

   public static boolean check() {
      return ara != null && !"Custom".equals(ajg) && arc == -1 && !((String)ara.names().get(ard)).equals(ajg);
   }

   public static void apply(String string, Executor executor) {
      if ("Custom".equals(string)) {
         ajg = "Custom";
      } else {
         int num = -1597840092 ^ -264084312;

         while (true) {
            switch (num) {
               case -719355439:
               default:
                  int num2 = ara.names().indexOf(string);
                  if (num2 < 0) {
                     return;
                  } else {
                     num = -1636474157 ^ 1540475820;

                     while (true) {
                        switch (num) {
                           case -1809608771:
                           default:
                              List list2 = aqZ.get(num2);
                              if (list2 != null) {
                                 apply(list2);
                                 ard = num2;
                                 return;
                              }

                              num = -429657519 ^ -1209038514;
                              continue;
                           case -979064449:
                              if (ajg.equals(string)) {
                                 num = -530401811 + -244431191;
                                 continue;
                              }

                              ajg = string;
                              are = 0L;
                           case -774833002:
                              if (ard == num2) {
                                 return;
                              }

                              num = 1996464142 - -488894383;
                              continue;
                           case 474352785:
                              ThemeCatalog themeCatalog2 = ara;
                              arc = num2;
                              ((CompletionStage)themeCatalog2.request().apply(num2)).whenCompleteAsync((list, throwable) -> {
                                 if (ara == themeCatalog2) {
                                    arc = -1;
                                    int elem;
                                    if (throwable != null) {
                                       if (ajg.equals(string)) {
                                          are = System.nanoTime() + TimeUnit.SECONDS.toNanos(5L);
                                          return;
                                       }

                                       elem = 1283103082 ^ 1850019570;
                                    } else {
                                       aqZ.put(num2, (List<Integer>)list);
                                       if (ajg.equals(string)) {
                                          apply((List<Integer>)list);
                                          ard = num2;
                                          LoggerFactory.getLogger("KuroPlus").info("Applied an authenticated server theme");
                                          return;
                                       }

                                       elem = 502362532 - 481127186;
                                    }

                                    switch (elem) {
                                       case 21235346:
                                       default:
                                          return;
                                       case 574592920:
                                    }
                                 }
                              }, executor);
                              return;
                           case 1368161055:
                        }

                        if (arc != -1 || are != 0L && System.nanoTime() - are < 0L) {
                           return;
                        }

                        num = 235283329 + 239069456;
                     }
                  }
               case 1350599052:
                  if (ara == null) {
                     return;
                  }

                  num = 1643303373 + 1932308484;
            }
         }
      }
   }

   public static void apply(List<Integer> list) {
      aqM = compute((Integer)list.get(0));
      aqN = compute((Integer)list.get(1));
      aqO = compute((Integer)list.get(2));
      Sb = compute((Integer)list.get(3));
      aqP = compute((Integer)list.get(4));
      aqQ = compute((Integer)list.get(5));
      Sc = compute((Integer)list.get(6));
      aqR = compute((Integer)list.get(7));
      RN = compute((Integer)list.get(8));
      RZ = compute((Integer)list.get(9));
      aqS = compute((Integer)list.get(10));
      aqT = compute((Integer)list.get(11));
      CH = 0xFF000000 | (Integer)list.get(12);
      Se = compute(CH);
   }

   public static DrawData compute(int i) {
      return DrawData.compute(i >>> 16 & 0xFF, i >>> 8 & 0xFF, i & 0xFF, 1.0);
   }

   public static int getInt() {
      return CH;
   }

   public static DrawData getAlt() {
      return "Custom".equals(ajg) && arb != null ? arb : Se;
   }

   public static int getIntAlt() {
      DrawData drawData = getAlt();
      return 0xFF000000
         | (int)Math.round(drawData.asJAlt() * 255.0) << 16
         | (int)Math.round(drawData.getDoubleNext() * 255.0) << 8
         | (int)Math.round(drawData.getDouble() * 255.0);
   }

   public static void apply(DrawData arg) {
      arb = arg;
   }

   public static DrawData getMain() {
      return getAlt().computeAlt(0.12);
   }

   public static DrawData getNext() {
      return getAlt().computeAlt(0.4);
   }

   public static DrawData compute(double d) {
      return getAlt().computeAlt(d);
   }

   public static DrawData get() {
      return getAlt().compute(DrawData.compute("#000000"), 0.75);
   }

   public static DrawData compute(String string) {
      return DrawData.compute(string);
   }

   static {
      apply(aqY);
   }
}
