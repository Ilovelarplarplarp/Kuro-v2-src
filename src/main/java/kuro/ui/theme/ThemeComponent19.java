package kuro.ui.theme;

import kuro.module.registry.RegistryComponent4;
import kuro.render.gl.GlComponent8;
import kuro.render.gui.GuiComponent18;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.util.ScreenshotRecorder;

public final class ThemeComponent19 {
   public static final boolean asg = Boolean.getBoolean("kuroplus.uitest");
   public static int nS = -1;
   public static long ash;
   public static int asi;

   public static void update() {
      if (asg) {
         int num = 1714902117 - 1403488327;

         label109:
         while (true) {
            label104:
            switch (num) {
               case -1613756902:
               default:
                  return;
               case -1565284907:
                  ThemeScreen.update();
               case -1339985575:
               case 662023779:
               case 1206410125:
                  break;
               case 311413790:
                  MinecraftClient minecraftClient2 = MinecraftClient.getInstance();
                  if (nS < 0) {
                     if (!(GuiComponent18.computeScreen(minecraftClient2) instanceof TitleScreen)) {
                        num = -1923986552 + -484089377;
                        continue;
                     }

                     if (ThemeComponent6.computeAlt("ClickGUI") == null) {
                        return;
                     }

                     num = 446621485 + -836055063;
                  } else {
                     num = 1109517190 ^ 1415570953;
                  }

                  while (true) {
                     switch (num) {
                        case -1306612651:
                           apply(minecraftClient2, "configs_add");
                           break label104;
                        case -389433578:
                           nS = 0;
                        case 377357711:
                           nS++;
                           ThemeComponent15 themeComponent15 = ThemeComponent15.aki;
                           switch (nS) {
                              case 30:
                                 num = 1996564991 ^ -709718998;
                                 continue label109;
                              case 150:
                                 num = 289067892 - -344989524;
                                 continue;
                              case 160:
                                 num = 1811400387 - -542505922;
                                 break;
                              case 260:
                                 num = -497606116 + -1900783274;
                                 continue;
                              case 270:
                                 num = -1507725719 - 718917348;
                                 break;
                              case 370:
                                 num = -477146986 - 829465665;
                                 continue;
                              case 380:
                                 num = -1147115825 - 487709522;
                                 break;
                              case 480:
                                 num = -740416088 + 771205514;
                                 continue;
                              case 490:
                                 num = 1996639380 + 80075714;
                                 break;
                              case 560:
                                 num = 1494710084 - 213421397;
                                 continue label109;
                              default:
                                 num = -34885038 + 2041362934;
                                 continue;
                           }

                           switch (num) {
                              case -1941060987:
                              default:
                                 themeComponent15.applyMain("interface");
                                 RegistryComponent4 registryComponent4 = ThemeComponent6.computeAlt("ClickGUI");
                                 if (registryComponent4 == null) {
                                    num = -1901763538 ^ -917684317;
                                    continue label109;
                                 }

                                 themeComponent15.apply(registryComponent4);
                                 break label104;
                              case -1634825347:
                                 themeComponent15.matchesAlt(257, 0, 0);
                                 themeComponent15.applyMain("combat");
                                 RegistryComponent4 registryComponent42 = ThemeComponent6.computeAlt("AimAssist");
                                 if (registryComponent42 == null) {
                                    num = -468481878 + -871503697;
                                    continue label109;
                                 }

                                 themeComponent15.apply(registryComponent42);
                                 break label104;
                              case 2068324229:
                                 themeComponent15.update_19();
                                 themeComponent15.akB.aqa.updateMain();

                                 for (char ch : "pvp".toCharArray()) {
                                    themeComponent15.matches(ch);
                                 }

                                 num = -1976787615 ^ -1386663166;
                                 continue label109;
                              case 2076715094:
                                 themeComponent15.applyNext("pvp");
                                 System.out
                                    .println("[Kuro+] uitest configs after delete: " + ThemeComponent20.getList() + " active=" + ThemeComponent20.getText());
                                 themeComponent15.update_18();
                                 break label104;
                           }
                        case 30789426:
                           apply(minecraftClient2, "aimassist");
                           break label104;
                        case 634057416:
                           apply(minecraftClient2, "default");
                           break label104;
                        case 1896577906:
                           apply(minecraftClient2, "clickgui_settings");
                           break label104;
                        case 2006477896:
                           if (nS <= 560 || ash == 0L || System.nanoTime() - ash <= 3000000000L) {
                              num = -1798679998 + -76664204;
                              break;
                           } else {
                              RegistryComponent4 registryComponent43 = ThemeComponent6.computeAlt("DiscordRPC");
                              long longVal = System.nanoTime();
                              if (registryComponent43 != null) {
                                 registryComponent43.applyExt(false);
                              }

                              System.out.printf("[Kuro+] uitest discord rpc disable took %.2f ms%n", (System.nanoTime() - longVal) / 1000000.0);
                              ash = 0L;
                              asi = nS + 120;
                           }
                        case -1875344202:
                        default:
                           if (asi > 0 && nS == asi) {
                              minecraftClient2.scheduleStop();
                              return;
                           }
                           break label104;
                     }
                  }
               case 1281288687:
                  RegistryComponent4 registryComponent44 = ThemeComponent6.computeAlt("DiscordRPC");
                  if (registryComponent44 == null) {
                     num = 115136518 ^ 337239963;
                     continue;
                  }

                  registryComponent44.applyExt(true);
               case 314902429:
                  ash = System.nanoTime();
                  break;
               case 1886891367:
                  return;
            }

            num = -1664232730 ^ 52286716;
         }
      }
   }

   public static void apply(MinecraftClient minecraftClient, String string) {
      ScreenshotRecorder.saveScreenshot(
         minecraftClient.runDirectory,
         "uitest_" + string + ".png",
         GlComponent8.computeFramebuffer(minecraftClient),
         1,
         text -> System.out.println("[Kuro+] uitest " + text.getString())
      );
   }
}
