package kuro.ui.menu;

import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import kuro.core.world.WorldComponent;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent12;
import kuro.core.world.WorldComponent7;
import kuro.core.world.WorldComponent8;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gui.GuiComponent18;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.Screens;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents.AfterInit;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.GameMenuScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.gui.screen.world.SelectWorldScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import net.minecraft.world.level.storage.LevelStorage.LevelList;
import net.minecraft.world.level.storage.LevelStorage.LevelSave;
import org.lwjgl.opengl.GL33C;
import org.lwjgl.stb.STBImageWrite;
import org.lwjgl.system.MemoryUtil;

public final class MenuComponent {
   public static final double Ud = 80.0;
   public static final int Ue = 14;
   public static final double Uf = 0.09;
   public static long longVal = -1L;
   public static boolean Ug;
   public static String text;
   public static long Uh = -1L;
   public static int Ui;
   public static long Ck = -1L;
   public static long Uj = -1L;
   public static long Uk = -1L;
   public static int Ul;
   public static int Um;
   public static int Un;
   public static MenuComponent20 Uo;
   public static int Up;
   public static String Uq;
   public static final List<Double> Ur = new ArrayList<>();

   public static void apply(int i, int j) {
      long longVal2 = System.nanoTime();
      if (longVal >= 0L) {
         double dVal = (longVal2 - longVal) / 1000000.0;
         if (dVal > 80.0 && dVal < 5000.0) {
            Screen screen2 = GuiComponent18.computeScreen(MinecraftClient.getInstance());
            System.out.println("[Kuro+] frame stall " + Math.round(dVal) + " ms on " + (screen2 == null ? "no screen" : screen2.getClass().getSimpleName()));
         }
      }

      if (longVal >= 0L && text != null) {
         apply((longVal2 - longVal) / 1000000.0);
      }

      longVal = longVal2;
      if (Uh >= 0L
         && !text.endsWith("f")
         && !text.equals("ui")
         && !text.equals("gui")
         && !text.equals("village")
         && !text.equals("modbtn")
         && Ui < 14
         && (longVal2 - Uh) / 1.0E9 >= Ui * 0.09) {
         apply(i, j, Ui++);
      }

      if ("ui".equals(text) && Uh >= 0L) {
         double dVal2 = (longVal2 - Uh) / 1.0E9;
         MinecraftClient minecraftClient2 = MinecraftClient.getInstance();
         if (Um == 0) {
            apply(i, j, 300);
            Um++;
         } else if (Um == 1 && dVal2 > 0.3) {
            Uo.applyAlt("Resource Packs");
            Um++;
         } else if (Um == 2 && dVal2 > 1.6) {
            apply(i, j, 301);
            minecraftClient2.execute(() -> GuiComponent18.apply(minecraftClient2, Uo));
            Um++;
         } else if (Um == 3 && dVal2 > 3.0) {
            Uo.applyAlt("Classic menu");
            Um++;
         } else if (Um == 4 && dVal2 > 4.2) {
            apply(i, j, 302);
            Um++;
         } else if (Um == 5 && dVal2 > 4.4) {
            MenuComponent6.apply(false);
            minecraftClient2.execute(() -> GuiComponent18.apply(minecraftClient2, new MenuComponent20()));
            Um++;
         } else if (Um == 6 && dVal2 > 6.0) {
            apply(i, j, 303);
            Um++;
         }
      }

      if ("village".equals(text) && Uh >= 0L) {
         double dVal3 = (longVal2 - Uh) / 1.0E9;
         if (Um == 0 && dVal3 > 0.8) {
            apply(i, j, 500);
            Uo.applyAlt("Play");
            Um++;
         } else if (Um == 1 && dVal3 > 2.2) {
            apply(i, j, 501);
            Uo.applyAlt("Multiplayer");
            Um++;
         } else if (Um == 2 && dVal3 > 2.8) {
            apply(i, j, 502);
            Uo.applyAlt("Back");
            Um++;
         } else if (Um == 3 && dVal3 > 3.8) {
            Uo.applyAlt("More");
            Um++;
         } else if (Um == 4 && dVal3 > 5.2) {
            updateNext();
            apply(i, j, 503);
            Um++;
         } else if (Um == 5 && dVal3 > 7.0) {
            Um++;
            updateNext();
            MinecraftClient.getInstance().scheduleStop();
         }
      }

      if ("modbtn".equals(text) && Uh >= 0L) {
         double dVal4 = (longVal2 - Uh) / 1.0E9;
         MinecraftClient minecraftClient3 = MinecraftClient.getInstance();
         if (Um == 0 && dVal4 > 0.8) {
            Uo.applyAlt("Play");
            Um++;
         } else if (Um == 1 && dVal4 > 2.2) {
            apply(i, j, 510);
            Uo.applyAlt("Multiplayer");
            Um++;
         } else if (Um == 2 && dVal4 > 2.8) {
            apply(i, j, 511);
            int num = 0;
            int num2 = 0;

            label222:
            for (MenuComponent17 menuComponent17 : Uo.Wg) {
               if (menuComponent17.RE.startsWith("Extra ") || menuComponent17.RE.equals("Proxy Settings")) {
                  num2++;

                  for (byte byteVal = 0; byteVal < Uo.height; byteVal += 2) {
                     for (byte byteVal2 = 0; byteVal2 < Uo.width; byteVal2 += 2) {
                        double[] dValArr = Uo.compute(byteVal2, byteVal);
                        if (menuComponent17.matches(dValArr[0], dValArr[1])) {
                           num++;
                           continue label222;
                        }
                     }
                  }
               }
            }

            System.out.println("[Kuro+] modbtn: " + num + " of " + num2 + " mod buttons reachable on the board");
            Uo.applyAlt("Proxy Settings");
            Um++;
         } else if (Um == 3 && dVal4 > 4.5) {
            System.out.println("[Kuro+] modbtn: now on " + GuiComponent18.computeScreen(minecraftClient3).getClass().getSimpleName());
            GuiComponent18.apply(minecraftClient3, Uo);
            Um++;
         } else if (Um == 4 && dVal4 > 5.5) {
            Uo.applyAlt("Singleplayer");
            Uo.applyAlt("Mod button");
            Um++;
         } else if (Um == 5 && dVal4 > 7.2) {
            System.out.println("[Kuro+] modbtn: now on " + GuiComponent18.computeScreen(minecraftClient3).getClass().getSimpleName());
            Um++;
            minecraftClient3.scheduleStop();
         }
      }

      if ("gui".equals(text) && Uh >= 0L) {
         double dVal5 = (longVal2 - Uh) / 1.0E9;
         Screen screen3 = GuiComponent18.computeScreen(MinecraftClient.getInstance());
         if (Un == 0 && dVal5 > 1.4) {
            apply(i, j, 400);
            Un++;
         } else if (Un == 1 && dVal5 > 1.5 && screen3 instanceof MenuScreen menuScreen) {
            menuScreen.applyAlt(RegistryComponent.REF.computeListAlt(RegistryMode.REF).get(0));
            RegistryComponent.REF.computeListAlt(RegistryMode.REFNext).get(1).updateAux();
            Un++;
         } else if (Un == 2 && dVal5 > 2.5) {
            apply(i, j, 401);
            Un++;
         }
      }

      if (Ck < 0L
         && "join".equals(text)
         && Uh >= 0L
         && MinecraftClient.getInstance().world != null
         && GuiComponent18.computeScreen(MinecraftClient.getInstance()) == null) {
         Ck = longVal2;
         Up = 0;
      }

      if (Ck >= 0L && Up < 10 && (longVal2 - Ck) / 1.0E9 >= Up * 0.1) {
         apply(i, j, 100 + Up++);
      }

      MinecraftClient minecraftClient4 = MinecraftClient.getInstance();
      if (Ck >= 0L && Uj < 0L && (longVal2 - Ck) / 1.0E9 > 3.0) {
         Uj = longVal2;
         minecraftClient4.execute(() -> GuiComponent18.apply(minecraftClient4, new GameMenuScreen(true)));
      }

      if (Uj >= 0L && Uk < 0L && (longVal2 - Uj) / 1.0E9 > 0.5) {
         Uk = longVal2;
         System.out.println("[Kuro+] autotest: disconnecting");
         minecraftClient4.execute(() -> minecraftClient4.disconnect(Text.literal("Leaving")));
      }

      if (Uk >= 0L && Ul < 14 && (longVal2 - Uk) / 1.0E9 >= Ul * 0.09) {
         apply(i, j, 200 + Ul++);
      }
   }

   public static void apply(double d) {
      Screen screen2 = GuiComponent18.computeScreen(MinecraftClient.getInstance());
      String str = screen2 == null ? "world" : screen2.getClass().getSimpleName();
      if (!str.equals(Uq)) {
         updateNext();
         Uq = str;
      }

      if (d < 5000.0) {
         Ur.add(d);
      }

      if (Ur.size() >= 240) {
         updateNext();
      }
   }

   public static void updateNext() {
      if (Uq != null && Ur.size() >= 20) {
         ArrayList list = new ArrayList<>(Ur);
         Collections.sort(list);
         double dVal = list.stream().mapToDouble(val -> ((Double)val).doubleValue()).average().orElse(0.0);
         double dVal2 = (Double)list.get((int)(list.size() * 0.95) - 1);
         double dVal3 = (Double)list.get(list.size() - 1);
         System.out
            .printf("[Kuro+] frames on %s: %d frames, avg %.1f ms (%.0f fps), p95 %.1f ms, max %.1f ms%n", Uq, list.size(), dVal, 1000.0 / dVal, dVal2, dVal3);
      }

      Ur.clear();
   }

   public static void apply(MenuComponent20 arg, double d) {
      if (!Ug) {
         Ug = true;

         try {
            Path filePath = MinecraftClient.getInstance().runDirectory.toPath().resolve("kuro-autotest.txt");
            if (Files.exists(filePath)) {
               text = Files.readString(filePath).trim();
            }

            if ("modbtn".equals(text)) {
               updateAlt();
            }
         } catch (Throwable err) {
         }
      }

      if (text != null && Uh < 0L && !(d < 1.5) && MenuComponent11.check()) {
         if (text.equals("gui")) {
            Uh = System.nanoTime();
            update();
            MinecraftClient.getInstance().execute(MenuScreen::updateMain);
         } else if (text.equals("ui")) {
            Uh = System.nanoTime();
            Uo = arg;
         } else if (!text.equals("village") && !text.equals("modbtn")) {
            Uh = System.nanoTime();
            System.out.println("[Kuro+] autotest: clicking " + text);
            if (text.equals("join")) {
               try {
                  LevelList levelList = MinecraftClient.getInstance().getLevelStorage().getLevelList();
                  LevelSave levelSave = (LevelSave)levelList.iterator().next();
                  String str = levelSave.getRootPath();
                  Connecting.matches("Loading world", () -> MinecraftClient.getInstance().createIntegratedServerLoader().start(str, () -> {}));
               } catch (Throwable err2) {
                  System.out.println("[Kuro+] autotest join failed: " + err2);
               }
            } else {
               arg.applyAlt(text.startsWith("mp") ? "Multiplayer" : "Singleplayer");
            }
         } else {
            Uh = System.nanoTime();
            Uo = arg;
         }
      }
   }

   public static void updateAlt() {
      ScreenEvents.AFTER_INIT
         .register(
            (AfterInit)(minecraftClient, screen, i, j) -> {
               boolean flag = screen instanceof SelectWorldScreen;
               if (flag || screen instanceof MultiplayerScreen) {
                  try {
                     List list = (List)Arrays.stream(Screens.class.getMethods())
                        .filter(method -> method.getName().equals("getWidgets") || method.getName().equals("getButtons"))
                        .findFirst()
                        .orElseThrow()
                        .invoke(null, screen);
                     Text[] textArr = new Text[]{flag ? Text.empty() : Text.literal("Proxy Settings"), Text.translatable("gui.standin.open")};
                     if (!flag) {
                        ArrayList list2 = new ArrayList<>(List.of(textArr));

                        for (int num = 1; num <= 18; num++) {
                           list2.add(Text.literal("Extra " + num));
                        }

                        textArr = (Text[])list2.toArray(new Text[0]);
                     }

                     for (int num2 = 0; num2 < textArr.length; num2++) {
                        String str = textArr[num2].getString();
                        list.add(
                           ButtonWidget.builder(
                                 textArr[num2],
                                 buttonWidget -> System.out
                                    .println(
                                       "[Kuro+] modbtn pressed: \""
                                          + str
                                          + "\" on "
                                          + screen.getClass().getSimpleName()
                                          + ", on screen: "
                                          + (GuiComponent18.computeScreen(minecraftClient) == screen)
                                    )
                              )
                              .dimensions(4, 4 + num2 * 24, 90, 20)
                              .build()
                        );
                     }
                  } catch (Throwable err) {
                     System.out.println("[Kuro+] modbtn stand-in failed: " + err);
                  }
               }
            }
         );
   }

   public static void update() {
      RegistryComponent registryComponent = RegistryComponent.REF;
      if (registryComponent.getList().isEmpty()) {
         String[][] strArr = new String[][]{
            {"COMBAT", "Alpha", "Bravo", "Charlie", "Delta", "Echo", "Foxtrot", "Golf", "Hotel"},
            {"BLATANT", "India", "Juliet", "Kilo"},
            {"MOVEMENT", "Lima", "Mike", "November", "Oscar"},
            {"RENDER", "Papa", "Quebec", "Romeo", "Sierra", "Tango"},
            {"WORLD", "Uniform", "Victor"},
            {"MISC", "Whiskey", "Xray Test", "Yankee"},
            {"INTERFACE", "Zulu HUD", "Notifications"}
         };

         for (String[] strArr2 : strArr) {
            RegistryMode registryMode = RegistryMode.valueOf(strArr2[0]);

            for (int num = 1; num < strArr2.length; num++) {
               registryComponent.apply(new Part(strArr2[num], "Test module", registryMode));
            }
         }
      }
   }

   public static void apply(int i, int j, int k) {
      ByteBuffer byteBuffer = MemoryUtil.memAlloc(i * j * 4);

      try {
         GL33C.glBindFramebuffer(36008, 0);
         GL33C.glPixelStorei(3333, 1);
         GL33C.glReadPixels(0, 0, i, j, 6408, 5121, byteBuffer);
         STBImageWrite.stbi_flip_vertically_on_write(true);
         Path filePath = MinecraftClient.getInstance().runDirectory.toPath().resolve("kuro-probe-" + k + ".png");
         STBImageWrite.stbi_write_png(filePath.toString(), i, j, 4, byteBuffer, i * 4);
         Screen screen2 = GuiComponent18.computeScreen(MinecraftClient.getInstance());
         System.out
            .println(
               "[Kuro+] probe shot "
                  + k
                  + " at +"
                  + Math.round((System.nanoTime() - Uh) / 1000000.0)
                  + " ms on "
                  + (screen2 == null ? "no screen" : screen2.getClass().getSimpleName())
            );
      } catch (Throwable err) {
         System.out.println("[Kuro+] probe shot failed: " + err);
      } finally {
         MemoryUtil.memFree(byteBuffer);
      }
   }

   public static class Part extends RegistryComponent4 {
      public Part(String string, String string2, RegistryMode arg) {
         super(string, string2, arg);
         this.apply(
            new WorldComponent8("Only while sprinting", false),
            new WorldComponent10("Strength", 0.0, 10.0, 6.2, 0.1),
            new WorldComponent7("Delay", 0.0, 500.0, 120.0, 260.0, 10.0),
            new WorldComponent12("Mode", "Normal", "Normal", "Smooth", "Fast"),
            new WorldComponent12("Target", "Closest", "Closest", "Health", "Armor", "Angle"),
            new WorldComponent("Hold key", -1)
         );
      }
   }
}
