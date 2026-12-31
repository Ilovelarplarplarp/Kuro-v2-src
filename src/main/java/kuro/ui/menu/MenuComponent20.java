package kuro.ui.menu;

import com.mojang.authlib.minecraft.BanDetails;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import kuro.render.draw.DrawComponent7;
import kuro.render.draw.DrawComponent9;
import kuro.render.draw.DrawData;
import kuro.render.draw.DrawData2;
import kuro.render.gl.GlComponent3;
import kuro.render.gl.GlComponent4;
import kuro.render.gui.GuiComponent18;
import kuro.ui.theme.ThemeComponent9;
import kuro.ui.widget.WidgetComponent4;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.fabricmc.loader.api.metadata.ModOrigin.Kind;
import net.minecraft.SharedConstants;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.multiplayer.ConnectScreen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerWarningScreen;
import net.minecraft.client.gui.screen.option.OptionsScreen;
import net.minecraft.client.gui.screen.pack.PackScreen;
import net.minecraft.client.gui.screen.world.SelectWorldScreen;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.gui.widget.ContainerWidget;
import net.minecraft.client.gui.widget.PlayerSkinWidget;
import net.minecraft.client.gui.widget.PressableWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.input.MouseInput;
import net.minecraft.client.network.ServerAddress;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.client.network.ServerInfo.ServerType;
import net.minecraft.client.option.ServerList;
import net.minecraft.client.realms.gui.screen.RealmsMainScreen;
import net.minecraft.client.render.entity.model.LoadedEntityModels;
import net.minecraft.text.Text;
import net.minecraft.text.TranslatableTextContent;
import net.minecraft.world.level.storage.LevelSummary;

public final class MenuComponent20 extends MenuScreen2 {
   public static final double Ws = 64.0;
   public static final double Wt = 392.0;
   public static final double Wu = 240.0;
   public static final double Wv = 730.0;
   public static final double Ww = 0.17;
   public static final double Wx = 0.08;
   public static final double Wy = 104.0;
   public static final double Wz = 48.0;
   public static final double WA = 10.0;
   public static final double WB = 54.0;
   public static final double WC = 30.0;
   public static final double WD = 0.75;
   public static final String[] WE = new String[]{"The hacked client that gives a Fuck."};
   public static final DrawComponent7 WF = DrawComponent7.compute("M3 11L12 3L21 11M5 10V20H19V10");
   public static final DrawComponent7 WG = DrawComponent7.compute("M3 12H21M12 3C15.5 7 15.5 17 12 21M12 3C8.5 7 8.5 17 12 21").compute(12.0, 12.0, 9.0);
   public static final DrawComponent7 WH = DrawComponent7.compute(
      "M3.12 5.52L6.96 5.52L5.04 18.48L1.20 18.48ZM9.60 5.52L13.68 5.52L9.12 12.36L5.52 12.36ZM5.76 11.10L9.12 11.10L12.00 18.48L7.92 18.48ZM16.32 8.04L19.68 8.04L18.24 17.04L14.88 17.04ZM13.20 11.10L22.56 11.10L22.08 13.98L12.72 13.98Z"
   );
   public static final DrawComponent7 WI = DrawComponent7.compute("M5 20C5 15 19 15 19 20").compute(12.0, 8.5, 3.6);
   public static final DrawComponent7 WJ = DrawComponent7.compute(
         "M18.86 10.61L21.54 10.95L21.54 13.05L18.86 13.39L17.83 15.87L19.49 18.00L18.00 19.49L15.87 17.83L13.39 18.86L13.05 21.54L10.95 21.54L10.61 18.86L8.13 17.83L6.00 19.49L4.51 18.00L6.17 15.87L5.14 13.39L2.46 13.05L2.46 10.95L5.14 10.61L6.17 8.13L4.51 6.00L6.00 4.51L8.13 6.17L10.61 5.14L10.95 2.46L13.05 2.46L13.39 5.14L15.87 6.17L18.00 4.51L19.49 6.00L17.83 8.13Z"
      )
      .compute(12.0, 12.0, 3.2);
   public static final DrawComponent7 WK = new DrawComponent7()
      .compute(4.0, 4.0, 6.0, 6.0, 1.5)
      .compute(14.0, 4.0, 6.0, 6.0, 1.5)
      .compute(4.0, 14.0, 6.0, 6.0, 1.5)
      .compute(14.0, 14.0, 6.0, 6.0, 1.5);
   public static final DrawComponent7 WL = new DrawComponent7().compute(5.0, 12.0, 1.4).compute(12.0, 12.0, 1.4).compute(19.0, 12.0, 1.4);
   public static final DrawComponent7 WM = DrawComponent7.compute("M12 3V12M7.5 6.5A8 8 0 1 0 16.5 6.5");
   public static final DrawComponent7 WN = DrawComponent7.compute("M9 6L15 12L9 18");
   public static final DrawComponent7 WO = DrawComponent7.compute("M15 6L9 12L15 18");
   public static final DrawComponent7 WP = DrawComponent7.compute("M12 5V19M5 12H19");
   public static final DrawComponent7 WQ = DrawComponent7.compute("M9 6L18 12L9 18Z");
   public static final DrawComponent7 WR = new DrawComponent7()
      .compute(3.0, 4.0, 18.0, 7.0, 2.0)
      .compute(3.0, 13.0, 18.0, 7.0, 2.0)
      .compute(7.0, 7.5, 0.8)
      .compute(7.0, 16.5, 0.8);
   public static final String WS = "https://kuro.plus";
   public static final int WT = 0;
   public static final int WU = 1;
   public static final int WV = 2;
   public static final int WW = 5;
   public static int WX = 0;
   public static List<LevelSummary> WY = List.of();
   public static boolean WZ;
   public static List<List<MenuComponent20.Entry>> Xa;
   public MenuComponent17 Xb;
   public MenuComponent17 Xc;
   public PlayerSkinWidget Xd;
   public MenuComponent17 Xe;
   public MenuComponent17 Xf;
   public MenuComponent17 Xg;
   public final Set<MenuComponent17> Xh = new HashSet<>();
   public static final DrawComponent7 Xi = DrawComponent7.compute("M12 3L14.8 8.6L21 9.5L16.5 13.9L17.6 20L12 17.1L6.4 20L7.5 13.9L3 9.5L9.2 8.6Z");
   public String Xj;
   public byte[] Xk;
   public static final Map<String, Integer> Xl = new HashMap<>();
   public final List<MenuComponent20.Entry2> Xm = new ArrayList<>();
   public final List<MenuComponent20.Entry2> Xn = new ArrayList<>();
   public final List<MenuComponent20.Entry4> Xo = new ArrayList<>();
   public MenuComponent17 Xp;
   public int Xq = -1;
   public int Xr;
   public long Xs;
   public double value;
   public double Xt;
   public double Xu;
   public double Xv;
   public double Xw;
   public String Xx;
   public String Xy;
   public boolean Xz;
   public final String XA = WE[ThreadLocalRandom.current().nextInt(WE.length)];
   public static final long XB = System.nanoTime();
   public static boolean XC;
   public static final String[] XD = new String[]{
      "net.minecraft.client.gui.screens.worldselection.SelectWorldScreen",
      "net.minecraft.client.gui.screens.worldselection.WorldSelectionList",
      "net.minecraft.client.gui.screens.worldselection.WorldSelectionList$WorldListEntry",
      "net.minecraft.client.gui.screens.worldselection.WorldSelectionList$LoadingHeader",
      "net.minecraft.client.gui.screens.worldselection.WorldSelectionList$Entry",
      "net.minecraft.client.gui.screens.worldselection.CreateWorldScreen",
      "net.minecraft.client.gui.screens.FaviconTexture",
      "net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen",
      "net.minecraft.client.gui.screens.multiplayer.SafetyScreen",
      "net.minecraft.client.gui.screens.multiplayer.ServerSelectionList",
      "net.minecraft.client.gui.screens.multiplayer.ServerSelectionList$OnlineServerEntry",
      "net.minecraft.client.gui.screens.multiplayer.ServerSelectionList$NetworkServerEntry",
      "net.minecraft.client.gui.screens.multiplayer.ServerSelectionList$LANHeader",
      "net.minecraft.client.multiplayer.ServerList",
      "net.minecraft.client.multiplayer.ServerStatusPinger",
      "net.minecraft.client.server.LanServerDetection",
      "net.minecraft.client.server.LanServerDetection$LanServerDetector",
      "net.minecraft.client.server.LanServerDetection$LanServerList",
      "net.minecraft.client.gui.screens.ConnectScreen",
      "net.minecraft.client.gui.screens.LevelLoadingScreen",
      "net.minecraft.client.gui.screens.GenericMessageScreen",
      "net.minecraft.client.gui.screens.ProgressScreen",
      "net.minecraft.client.gui.layouts.HeaderAndFooterLayout",
      "net.minecraft.client.gui.components.EditBox"
   };
   public static final DrawData XE = new DrawData(0.9529411764705882, 0.9607843137254902, 0.9764705882352941, 1.0);
   public static final DrawData XF = new DrawData(1.0, 0.7843137254901961, 0.23921568627450981, 1.0);
   public static final double XG = 40.0;
   public static final double XH = 300.0;
   public static final double XI = 480.0;

   public static Screen computeScreen(Screen screen) {
      return screen instanceof TitleScreen && MenuComponent6.checkAlt() ? new MenuComponent20() : screen;
   }

   public static int computeInt(String string, byte[] bs) {
      return bs == null ? 0 : Xl.computeIfAbsent(string, stringx -> DrawComponent9.computeInt(bs));
   }

   public static void apply_12(MinecraftClient minecraftClient) {
      ServerInfo serverInfo2 = minecraftClient.getCurrentServerEntry();
      if (serverInfo2 != null && serverInfo2.address != null && !serverInfo2.address.equals(minecraftClient.options.lastServer)) {
         minecraftClient.options.lastServer = serverInfo2.address;
         minecraftClient.options.write();
      }
   }

   @Override
   public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
      this.renderPanoramaBackground(context, deltaTicks);
   }

   public MenuComponent20() {
      super("Kuro+");
   }

   public void init() {
      long longVal = MenuComponent7.getLong();
      MinecraftClient minecraftClient2 = MinecraftClient.getInstance();
      this.Wg.clear();
      this.Xm.clear();
      this.Xn.clear();
      this.Xo.clear();
      this.Xh.clear();
      this.value = Math.min(this.width / 1920.0, this.height / 1080.0);
      this.value = Math.max(this.value, Math.min(this.width / 1000.0, this.height / 760.0) * 0.72);
      String str = formatText(minecraftClient2);
      String str2 = minecraftClient2.options.lastServer;
      ServerList serverList = null;
      if (str == null) {
         try {
            serverList = new ServerList(minecraftClient2);
            serverList.loadFile();
         } catch (RuntimeException err) {
            serverList = null;
         }
      }

      this.Xz = str == null && str2 != null && !str2.isBlank();
      this.Xx = this.Xz ? str2 : "Your worlds";
      this.Xy = this.Xz ? "The server you last played on" : "Pick a world and carry on";
      this.Xj = str2;
      this.Xk = null;
      if (this.Xz && serverList != null) {
         for (int num = 0; num < serverList.size(); num++) {
            if (serverList.get(num).address.equalsIgnoreCase(str2)) {
               this.Xx = serverList.get(num).name;
               this.Xy = str2;
               this.Xk = serverList.get(num).getFavicon();
               break;
            }
         }
      }

      double dVal = 270.0;
      this.Xe = new MenuComponent17("Continue", () -> this.apply(() -> {
         if (this.Xz) {
            this.applyCore(minecraftClient2, str2);
         } else {
            GuiComponent18.apply(minecraftClient2, new SelectWorldScreen(this));
         }
      })).compute(computeDoubleAlt(dVal, 104.0) * this.value, dVal * this.value, computeDouble(dVal) * this.value, 104.0 * this.value);
      this.Wg.add(this.Xe);
      dVal += 114.0;
      dVal = this.computeDouble("Play", WQ, false, null, 0, this::updateSub, dVal);
      MenuComponent20.Entry4 entry4 = new MenuComponent20.Entry4("Play", null, 1, 1, new ArrayList<>(), new double[]{424.0});
      this.Xo.add(entry4);
      String str3 = Text.translatable("selectWorld.create").getString();
      this.apply(entry4, str3, "Start somewhere fresh", WP, null, null, 0, () -> this.applyAlt(new SelectWorldScreen(this), str3));
      Set set = MenuComponent6.computeSet("favouriteWorlds");
      ArrayList list2 = new ArrayList<>(WY);
      list2.sort(Comparator.comparing(levelSummary -> !set.contains(((net.minecraft.world.level.storage.LevelSummary)levelSummary).getName())));

      for (int num2 = 0; num2 < Math.min(5, list2.size()); num2++) {
         LevelSummary levelSummary2 = (LevelSummary)list2.get(num2);
         this.apply(
            entry4,
            levelSummary2.getDisplayName(),
            levelSummary2.getDetails().getString(),
            WF,
            null,
            null,
            0,
            () -> this.apply(() -> minecraftClient2.createIntegratedServerLoader().start(levelSummary2.getName(), () -> GuiComponent18.apply(minecraftClient2, this)))
         );
         if (set.contains(levelSummary2.getName())) {
            this.Xh.add(entry4.YaAlt().getLast().XJAlt());
         }
      }

      this.apply(
         entry4,
         WY.size() > 5 ? "View all " + WY.size() + " worlds" : "View all worlds",
         null,
         WK,
         null,
         null,
         0,
         () -> this.applyAlt(new SelectWorldScreen(this), null)
      );
      MenuComponent20.Entry4 entry42 = new MenuComponent20.Entry4("Play", null, 1, 1, new ArrayList<>(), new double[]{424.0});
      this.Xo.add(entry42);
      Set set2 = MenuComponent6.computeSet("favouriteServers");
      ArrayList list3 = new ArrayList();

      for (int num3 = 0; serverList != null && num3 < serverList.size(); num3++) {
         list3.add(serverList.get(num3));
      }

      list3.sort(Comparator.comparing(serverInfo -> !set2.contains(((ServerInfo)serverInfo).address)));

      for (int num4 = 0; num4 < Math.min(5, list3.size()); num4++) {
         String str4 = ((ServerInfo)list3.get(num4)).name;
         String str5 = ((ServerInfo)list3.get(num4)).address;
         this.apply(entry42, str4, str5, WR, str5, ((ServerInfo)list3.get(num4)).getFavicon(), 0, () -> this.apply(() -> this.applyCore(minecraftClient2, str5)));
         if (set2.contains(str5)) {
            this.Xh.add(entry42.YaAlt().getLast().XJAlt());
         }
      }

      String str6 = Text.translatable("selectServer.direct").getString();
      String str7 = Text.translatable("selectServer.add").getString();
      this.apply(entry42, str6, null, WG, null, null, 1, () -> this.applyAlt(this.computeScreen(minecraftClient2), str6));
      this.apply(entry42, str7, null, WP, null, null, 2, () -> this.applyAlt(this.computeScreen(minecraftClient2), str7));
      this.apply(
         entry42,
         serverList != null && serverList.size() > 5 ? "View all " + serverList.size() + " servers" : "View all servers",
         null,
         WK,
         null,
         null,
         0,
         () -> this.applyAlt(this.computeScreen(minecraftClient2), (String)null)
      );

      for (int num5 = 0; Xa != null && num5 <= 1; num5++) {
         int num6 = num5;
         List list4 = Xa.get(num5);

         for (int num7 = 0; num7 < list4.size(); num7++) {
            MenuComponent20.Entry mapEntry = (MenuComponent20.Entry)list4.get(num7);
            this.apply(
               this.Xo.get(num5),
               mapEntry.XPAlt(),
               null,
               WL,
               null,
               null,
               num7 % 2 == 1 ? 2 : (num7 == list4.size() - 1 ? 0 : 1),
               () -> this.apply((Screen)(num6 == 0 ? new SelectWorldScreen(this) : this.computeScreen(minecraftClient2)), mapEntry)
            );
         }
      }

      this.Xb = new MenuComponent17("Singleplayer", () -> this.applyAlt(0))
         .compute(68.0 * this.value, 368.0 * this.value, 150.0 * this.value, 38.0 * this.value);
      this.Xc = new MenuComponent17("Multiplayer", () -> this.applyAlt(1))
         .compute(226.0 * this.value, 368.0 * this.value, 150.0 * this.value, 38.0 * this.value);
      this.Xb.RJ = this.Xc.RJ = 0.0;
      if (str != null) {
         this.Xc.flag = false;
         this.Xc.RH = str;
         WX = 0;
      }

      this.Wg.add(this.Xb);
      this.Wg.add(this.Xc);
      dVal = this.computeDouble(
         "Options", WJ, false, "CLIENT", -1, () -> this.apply(() -> GuiComponent18.apply(minecraftClient2, this.computeScreenAlt(minecraftClient2))), dVal + 6.0
      );
      dVal = this.computeDouble("Website", WH, true, null, -1, () -> GlComponent4.apply("https://kuro.plus"), dVal);
      dVal += 4.0;
      double dVal2 = computeDoubleAlt(dVal, 54.0) * this.value;
      double dVal3 = computeDouble(dVal) * this.value;
      double dVal4 = (dVal3 - 8.0 * this.value) / 2.0;
      this.apply("More", WL, 2, () -> this.apply(2), dVal2, dVal * this.value, dVal4);
      this.apply("Quit", WM, -1, minecraftClient2::scheduleStop, dVal2 + dVal4 + 8.0 * this.value, dVal * this.value, dVal4);
      MenuComponent20.Entry4 entry43 = new MenuComponent20.Entry4("More", "Everything else the game has", 2, 7, new ArrayList<>(), new double[]{412.0});
      this.Xo.add(entry43);
      if (FabricLoader.getInstance().isModLoaded("modmenu")) {
         this.apply(entry43, "Mods", "Everything you have installed", WK, null, null, 0, () -> this.apply(() -> this.apply_17(minecraftClient2)));
      }

      this.apply(
         entry43,
         "Resource Packs",
         "Change how the game looks",
         WK,
         null,
         null,
         0,
         () -> this.apply(() -> GuiComponent18.apply(minecraftClient2, this.computeScreenNext(minecraftClient2)))
      );
      this.apply(entry43, "Accounts", "Switch who you play as", WI, null, null, 0, () -> this.apply(() -> GuiComponent18.apply(minecraftClient2, new MenuComponent3(this))));
      this.apply(entry43, "Realms", "Mojang's own servers", WG, null, null, 0, () -> this.apply(() -> GuiComponent18.apply(minecraftClient2, new RealmsMainScreen(this))));
      this.apply(entry43, "Classic menu", "The game's own title screen", WF, null, null, 0, this::updateCore);
      this.Xp = new MenuComponent17("Back", () -> this.apply(-1)).compute(68.0 * this.value, 258.0 * this.value, 104.0 * this.value, 38.0 * this.value);
      this.Xp.RJ = 0.0;
      this.Wg.add(this.Xp);
      if (this.Xq >= this.Xo.size()) {
         this.Xq = -1;
      }

      MenuComponent18.apply(this.Xq < 0 ? 0 : this.Xo.get(this.Xq).XZAlt());
      this.Xf = new MenuComponent17("Accounts", () -> this.apply(() -> GuiComponent18.apply(minecraftClient2, new MenuComponent3(this))))
         .compute(this.width - 182.0 * this.value, 24.0 * this.value, 142.0 * this.value, 44.0 * this.value);
      this.Wg.add(this.Xf);
      this.Xg = new MenuComponent17("Classic menu", this::updateCore)
         .compute(this.width - 364.0 * this.value, 24.0 * this.value, 170.0 * this.value, 44.0 * this.value);
      this.Wg.add(this.Xg);
      this.Xw = this.height * ((double)this.width / this.height < 1.5 ? 0.38 : 0.46);
      this.Xv = this.Xw * 0.62;
      this.Xt = Math.round(this.width * 0.72 - this.Xv / 2.0);
      this.Xu = Math.round(this.height * 0.79 - this.Xw);
      this.Xd = null;
      this.applyEx(minecraftClient2);
      MenuComponent7.apply("KuroTitleScreen init", longVal);
   }

   public static double computeDoubleAlt(double d, double e) {
      return 64.0 + 0.17 * (730.0 - d - e / 2.0);
   }

   public static double computeDouble(double d) {
      return 392.0 + 0.08 * (d - 240.0);
   }

   public double computeDouble(String string, DrawComponent7 arg, boolean bl, String string2, int i, Runnable runnable, double d) {
      if (string2 != null) {
         d += 30.0;
      }

      MenuComponent17 menuComponent17 = new MenuComponent17(string, runnable)
         .compute(computeDoubleAlt(d, 48.0) * this.value, d * this.value, computeDouble(d) * this.value, 48.0 * this.value);
      this.Xm.add(new MenuComponent20.Entry2(menuComponent17, arg, bl, string2, i));
      this.Wg.add(menuComponent17);
      return d + 48.0 + 10.0;
   }

   public void apply(String string, DrawComponent7 arg, int i, Runnable runnable, double d, double e, double f) {
      MenuComponent17 menuComponent17 = new MenuComponent17(string, runnable).compute(d, e, f, 54.0 * this.value);
      this.Xn.add(new MenuComponent20.Entry2(menuComponent17, arg, false, null, i));
      this.Wg.add(menuComponent17);
   }

   public void apply(MenuComponent20.Entry4 arg, String string, String string2, DrawComponent7 arg2, String string3, byte[] bs, int i, Runnable runnable) {
      double dVal = 430.0;
      double dVal2 = string2 == null ? 44.0 : 52.0;
      MenuComponent17 menuComponent17 = new MenuComponent17(string, runnable)
         .compute(
            (68.0 + (i == 2 ? dVal / 2.0 + 4.0 : 0.0)) * this.value,
            arg.YbAlt()[0] * this.value,
            (i == 0 ? dVal : dVal / 2.0 - 4.0) * this.value,
            dVal2 * this.value
         );
      if (i != 1) {
         arg.YbAlt()[0] += dVal2 + 8.0;
      }

      menuComponent17.RJ = 0.0;
      arg.YaAlt().add(new MenuComponent20.Entry3(menuComponent17, arg2, string2, string3, bs));
      this.Wg.add(menuComponent17);
   }

   public Screen computeScreen(MinecraftClient minecraftClient) {
      return (Screen)(minecraftClient.options.skipMultiplayerWarning ? new MultiplayerScreen(this) : new MultiplayerWarningScreen(this));
   }

   public void applyAlt(Screen screen, String string) {
      this.apply(() -> {
         GuiComponent18.apply(MinecraftClient.getInstance(), screen);
         if (string != null) {
            for (Element element2 : screen.children()) {
               if (element2 instanceof PressableWidget pressableWidget && pressableWidget.isInteractable() && pressableWidget.getMessage().getString().equals(string)) {
                  pressableWidget.onPress(new MouseInput(0, 0));
                  return;
               }
            }
         }
      });
   }

   public void apply(Screen screen, MenuComponent20.Entry arg) {
      this.apply(() -> {
         GuiComponent18.apply(MinecraftClient.getInstance(), screen);
         int num = 0;

         for (Element element2 : screen.children()) {
            if (matches(element2) && formatTextAlt(element2).equals(arg.getText()) && num++ == arg.XQAlt()) {
               ClickableWidget clickableWidget = (ClickableWidget)element2;
               MouseInput mouseInput = new MouseInput(0, 0);
               if (clickableWidget instanceof PressableWidget pressableWidget) {
                  pressableWidget.onPress(mouseInput);
               } else {
                  clickableWidget.mouseClicked(new Click(clickableWidget.getX() + clickableWidget.getWidth() / 2.0, clickableWidget.getY() + clickableWidget.getHeight() / 2.0, mouseInput), false);
               }

               return;
            }
         }

         System.out.println("[Kuro+] menu: \"" + arg.XPAlt() + "\" is not on " + screen.getClass().getSimpleName() + " right now");
      });
   }

   public static List<MenuComponent20.Entry> computeList(Screen screen, int i, int j) {
      ArrayList list2 = new ArrayList();

      try {
         screen.init(i, j);

         for (Element element2 : screen.children()) {
            if (matches(element2) && list2.size() < 6) {
               String str = formatTextAlt(element2);
               String str2 = ((ClickableWidget)element2).getMessage().getString().trim();
               if (str2.isEmpty()) {
                  str2 = formatText(element2);
               }

               list2.add(new MenuComponent20.Entry(str2, str, (int)list2.stream().filter(arg -> ((MenuComponent20.Entry)arg).getText().equals(str)).count()));
            }
         }

         screen.removed();
      } catch (Throwable err) {
         System.out.println("[Kuro+] could not read the buttons of " + screen.getClass().getSimpleName() + ": " + err);
      }

      return list2;
   }

   public static boolean matches(Element element) {
      if (!(element instanceof ClickableWidget clickableWidget && clickableWidget.isInteractable())) {
         return false;
      } else {
         if (clickableWidget instanceof PressableWidget) {
            return !matches(clickableWidget.getMessage());
         }

         String str = clickableWidget.getClass().getName();
         return !str.startsWith("net.minecraft.")
            && !str.startsWith("com.mojang.")
            && !(clickableWidget instanceof TextFieldWidget)
            && !(clickableWidget instanceof ContainerWidget);
      }
   }

   public static String formatTextAlt(Object object) {
      return object.getClass().getName() + "|" + ((ClickableWidget)object).getMessage().getString();
   }

   public static String formatText(Object object) {
      try {
         Path filePath = Paths.get(object.getClass().getProtectionDomain().getCodeSource().getLocation().toURI());

         for (ModContainer modContainer : FabricLoader.getInstance().getAllMods()) {
            if (!modContainer.getMetadata().getId().equals("minecraft") && modContainer.getOrigin().getKind() == Kind.PATH && modContainer.getOrigin().getPaths().contains(filePath)) {
               return modContainer.getMetadata().getName();
            }
         }
      } catch (Throwable err) {
      }

      return "Mod button";
   }

   public static boolean matches(Text text) {
      if (!(text.getContent() instanceof TranslatableTextContent translatableTextContent)) {
         return false;
      } else {
         String str = translatableTextContent.getKey();
         return str.startsWith("selectWorld.")
            || str.startsWith("selectServer.")
            || str.equals("gui.back")
            || str.equals("gui.cancel")
            || str.equals("gui.done");
      }
   }

   public void updateSub() {
      if (Xa == null && !WZ) {
         MinecraftClient minecraftClient2 = MinecraftClient.getInstance();
         Xa = List.of(
            WY.isEmpty() ? List.of() : computeList(new SelectWorldScreen(this), this.width, this.height),
            minecraftClient2.isMultiplayerEnabled() ? computeList(new MultiplayerScreen(this), this.width, this.height) : List.of()
         );
         System.out.println("[Kuro+] menu: mod buttons on the world and server screens: " + Xa);
         if (!Xa.get(0).isEmpty() || !Xa.get(1).isEmpty()) {
            this.clearAndInit();
         }
      }

      this.apply(WX);
   }

   public void applyAlt(int i) {
      if (this.Xq >= 0) {
         WX = i;
         this.Xq = this.Xr = i;
      }
   }

   public void applyMain(MinecraftClient minecraftClient) {
      if (!WZ) {
         WZ = true;

         try {
            minecraftClient.getLevelStorage().loadSummaries(minecraftClient.getLevelStorage().getLevelList()).whenCompleteAsync((list, throwable) -> {
               WZ = false;
               if (list != null) {
                  ArrayList list2 = new ArrayList(list);
                  list2.sort(Comparator.comparingLong(LevelSummary::getLastPlayed).reversed());
                  boolean flag2 = !formatText(list2).equals(formatText(WY));
                  WY = list2;
                  if (flag2 && GuiComponent18.computeScreen(minecraftClient) == this) {
                     this.clearAndInit();
                  }
               }
            }, minecraftClient);
         } catch (Exception err) {
            WZ = false;
         }
      }
   }

   public static String formatText(List<LevelSummary> list) {
      StringBuilder sb = new StringBuilder().append(list.size());

      for (int num = 0; num < Math.min(5, list.size()); num++) {
         sb.append('|').append(((LevelSummary)list.get(num)).getName()).append('|').append(((LevelSummary)list.get(num)).getDetails().getString());
      }

      return sb.toString();
   }

   public void apply(int i) {
      if (this.Xq != i) {
         if (i >= 0) {
            this.Xr = i;
         }

         this.Xq = i;
         this.Xs = System.nanoTime();
         MenuComponent18.apply(i < 0 ? 0 : this.Xo.get(i).XZAlt());
      }
   }

   public double getDoubleNext() {
      double dVal = ImgModule.computeDoubleMain(ImgModule.computeDouble((System.nanoTime() - this.Xs) / 1.0E9, 0.0, 0.75));
      return this.Xq >= 0 ? dVal : 1.0 - dVal;
   }

   public boolean keyPressed(KeyInput input) {
      if (this.Xq >= 0 && GlComponent3.computeIntNext(input.key()) == 256) {
         this.apply(-1);
         return true;
      } else {
         return super.keyPressed(input);
      }
   }

   public Screen computeScreenAlt(MinecraftClient minecraftClient) {
      return new OptionsScreen(this, minecraftClient.options);
   }

   public void applyCore(MinecraftClient minecraftClient, String string) {
      ConnectScreen.connect(this, minecraftClient, ServerAddress.parse(string), new ServerInfo(string, string, ServerType.OTHER), false, null);
   }

   public void tick() {
      super.tick();
      if (this.Xd == null) {
         this.applyEx(MinecraftClient.getInstance());
      }
   }

   public void applyEx(MinecraftClient minecraftClient) {
      LoadedEntityModels loadedEntityModels = minecraftClient.getLoadedEntityModels();
      if (loadedEntityModels != LoadedEntityModels.EMPTY) {
         this.Xd = (PlayerSkinWidget)this.addDrawableChild(
            new PlayerSkinWidget(
               (int)Math.ceil(this.Xv),
               (int)Math.ceil(this.Xw),
               loadedEntityModels,
               minecraftClient.getSkinProvider().supplySkinTextures(minecraftClient.getGameProfile(), false)
            )
         );
         this.Xd.setPosition((int)this.Xt, (int)this.Xu);
      }
   }

   public Screen computeScreenNext(MinecraftClient minecraftClient) {
      return new PackScreen(minecraftClient.getResourcePackManager(), resourcePackManager -> {
         minecraftClient.options.refreshResourcePacks(resourcePackManager);
         GuiComponent18.apply(minecraftClient, this);
      }, minecraftClient.getResourcePackDir(), Text.translatable("resourcePack.title"));
   }

   public void apply_17(MinecraftClient minecraftClient) {
      try {
         Class cls = Class.forName("com.terraformersmc.modmenu.gui.ModsScreen");
         GuiComponent18.apply(minecraftClient, (Screen)cls.getConstructor(Screen.class).newInstance(this));
      } catch (Throwable err) {
         System.out.println("[Kuro+] could not open Mod Menu: " + err);
      }
   }

   public static String formatText(MinecraftClient minecraftClient) {
      if (minecraftClient.isMultiplayerEnabled()) {
         return null;
      }

      if (minecraftClient.isUsernameBanned()) {
         return Text.translatable("title.multiplayer.disabled.banned.name").getString();
      }

      BanDetails banDetails = minecraftClient.getMultiplayerBanDetails();
      return banDetails != null
         ? Text.translatable(banDetails.expires() != null ? "title.multiplayer.disabled.banned.temporary" : "title.multiplayer.disabled.banned.permanent")
            .getString()
         : Text.translatable("title.multiplayer.disabled").getString();
   }

   public boolean shouldCloseOnEsc() {
      return false;
   }

   @Override
   public void onDisplayed() {
      super.onDisplayed();
      this.applyMain(MinecraftClient.getInstance());
      if (!XC) {
         XC = true;
         MinecraftClient minecraftClient2 = MinecraftClient.getInstance();
         Thread thread = new Thread(() -> {
            ClassLoader elem = MenuComponent20.class.getClassLoader();

            for (String str : XD) {
               try {
                  Class.forName(str, false, elem);
               } catch (Throwable err) {
               }
            }

            try {
               minecraftClient2.getLevelStorage().getLevelList();
            } catch (Throwable err2) {
            }
         }, "Kuro+ menu prewarm");
         thread.setDaemon(true);
         thread.setPriority(1);
         thread.start();
      }
   }

   public double computeDouble(double d, double e) {
      return ImgModule.computeDouble(ImgModule.computeDouble(this.getDoubleAlt(), d, d + e));
   }

   public double computeDoubleNext(double d, double e) {
      return ImgModule.computeDoubleMain(ImgModule.computeDouble(this.getDouble(), d, d + e));
   }

   public void applyAlt(String string) {
      for (MenuComponent17 menuComponent17 : this.Wg) {
         if (menuComponent17.RE.equals(string) && menuComponent17.flag) {
            menuComponent17.RF.run();
            return;
         }
      }
   }

   public void apply(double d, double e, double f, double g, double h, double i, double j) {
      if (ImgModule.check()) {
         DrawComponent9.apply(d, e, f, g, h, 0.0, 4.0 * j, 14.0 * j, 0.0, new DrawData(0.0, 0.0, 0.0, 0.3));
         DrawComponent9.apply(d, e, f, g, h, new DrawData(0.07, 0.09, 0.13, 0.66));
         MenuComponent10.applyAlt(d, e, f, g, h, j, i);
         DrawComponent9.apply(d, e, f, g, h, Math.max(1.0, 1.8 * j), new DrawData(0.8, 0.91, 1.0, 0.8 + 0.2 * i));
         MenuComponent10.applyAlt(d, e, f, j);
      } else {
         DrawComponent9.apply(d, e, f, g, h, 0.0, 5.0 * j, 16.0 * j, 0.0, new DrawData(0.0, 0.0, 0.0, 0.42));
         DrawComponent9.apply(d, e, f, g, h, new DrawData(0.0392156862745098, 0.043137254901960784, 0.06666666666666667, 0.8));
         if (i > 0.01) {
            DrawComponent9.apply(d, e, f, g, h, new DrawData(1.0, 1.0, 1.0, 0.04 * i));
         }

         DrawComponent9.apply(d, e, f, g, h, Math.max(1.0, 1.2 * j), new DrawData(1.0, 1.0, 1.0, 0.09 + 0.13 * i));
         if (i > 0.01 && i < 0.99) {
            DrawComponent9.updateAlt();
            DrawComponent9.applyAlt(d, e, f, g);
            double dVal = d - 0.2 * f + 1.4 * f * i;
            DrawComponent9.applyAlt(0.35, dVal, e + g / 2.0);
            DrawComponent9.apply(dVal - 12.0 * j, e - g, 24.0 * j, 3.0 * g, 0.0, new DrawData(1.0, 1.0, 1.0, 0.09 * Math.sin(Math.PI * i)));
            DrawComponent9.updateMain();
         }
      }
   }

   public void apply(String string, double d, double e, double f, double g, DrawData arg) {
      DrawData2 drawData2 = DrawData2.compute(10.5 * g, 700);
      double dVal = drawData2.computeDouble(string) + 20.0 * g;
      double dVal2 = 18.0 * g;
      double dVal3 = d + 0.17 * (f / 2.0 + 15.0 * g) + 2.0 * g;
      double dVal4 = e - 24.0 * g;
      double dVal5 = 0.299 * arg.asJAlt() + 0.587 * arg.getDoubleNext() + 0.114 * arg.getDouble();
      DrawComponent9.updateAlt();
      DrawComponent9.apply(-0.17, dVal3 + dVal / 2.0, dVal4 + dVal2 / 2.0);
      DrawComponent9.apply(dVal3, dVal4, dVal, dVal2, 4.0 * g, arg.computeAlt(0.92));
      DrawComponent9.computeDouble(drawData2, string, dVal3 + 10.0 * g, dVal4 + drawData2.computeDoubleAlt(dVal2), dVal5 > 0.6 ? new DrawData(0.0, 0.0, 0.0, 0.85) : XE);
      DrawComponent9.updateMain();
   }

   public static void apply(MenuComponent17 arg, double d, double e, double f, double g) {
      double dVal = 1.0 - 0.03 * arg.RL;
      DrawComponent9.apply(dVal, dVal, d + f / 2.0, e + g / 2.0);
   }

   @Override
   public boolean matches(ThemeComponent9 arg, int i, int j) {
      return ImgModule.matches(arg, i, j);
   }

   @Override
   public boolean checkAlt() {
      return MenuComponent18.check();
   }

   @Override
   public void apply(ThemeComponent9 arg, ThemeComponent9 arg2, int i, int j) {
      MenuComponent18.matches(arg2, arg, i, j);
   }

   public void updateCore() {
      MenuComponent6.apply(true);
      this.apply(() -> GuiComponent18.apply(MinecraftClient.getInstance(), new TitleScreen()));
   }

   public double computeDouble(int i) {
      double dVal = 0.0;

      for (MenuComponent20.Entry4 entry4 : this.Xo) {
         if (entry4.XZAlt() == i) {
            dVal = Math.max(dVal, entry4.YbAlt()[0]);
         }
      }

      return Math.max(150.0, dVal + 26.0 - 300.0);
   }

   public boolean check() {
      return MenuComponent18.checkAlt() && this.getDoubleNext() > 0.5 && this.Xo.get(this.Xr).XZAlt() > 0;
   }

   @Override
   public double[] compute(double d, double e) {
      if (!this.check()) {
         return super.compute(d, e);
      }

      double dVal = this.computeDouble(this.Xo.get(this.Xr).XZAlt());
      double dVal2 = 480.0;
      double[] dValArr = MenuComponent18.compute(d, e, this.width, this.height);
      if (dValArr != null) {
         return new double[]{(40.0 + dValArr[0] * dVal2) * this.value, (300.0 + (1.0 - dValArr[1]) * dVal) * this.value};
      }

      boolean flag2 = d >= 40.0 * this.value && d <= (40.0 + dVal2) * this.value && e >= 300.0 * this.value && e <= (300.0 + dVal) * this.value;
      return flag2 ? new double[]{-10000.0, -10000.0} : super.compute(d, e);
   }

   @Override
   public void apply(int i, int j, double d, double e, double f) {
      MenuComponent.apply(this, this.getDoubleAlt());
      MenuComponent10.apply(d / Math.max(1.0, this.width), f);
      boolean flag2 = MenuComponent18.checkAlt();
      double dVal = this.computeDouble(this.Xo.get(this.Xr).XZAlt());
      double dVal2 = 480.0;
      MenuComponent18.apply(
         this.check() ? this.Xo.get(this.Xr).XZAlt() : 0,
         (float)(40.0 * this.value / this.width),
         (float)(1.0 - (300.0 + dVal) * this.value / this.height),
         (float)((40.0 + dVal2) * this.value / this.width),
         (float)(1.0 - 300.0 * this.value / this.height),
         (float)(dVal / dVal2)
      );
      if (!flag2) {
         ImgModule.apply(i, j, (System.nanoTime() - XB) / 1.0E9);
      }

      int num = WidgetComponent4.getIntAlt();
      DrawData drawData = new DrawData((num >> 16 & 0xFF) / 255.0, (num >> 8 & 0xFF) / 255.0, (num & 0xFF) / 255.0, 1.0);
      double dVal3 = this.value * this.Wl;
      double dVal4 = 1.0 - this.computeDoubleNext(0.0, 0.5);
      double dVal5 = this.getDoubleNext();
      double dVal6 = 1.0 - ImgModule.computeDouble(dVal5, 0.0, 0.5);
      double dVal7 = ImgModule.computeDouble(ImgModule.computeDouble(dVal5, 0.5, 1.0));

      for (List list2 : List.of(this.Xm, this.Xn)) {
         for (MenuComponent20.Entry2 entry2 : (Iterable<MenuComponent20.Entry2>)list2) {
            if (entry2.XVAlt() >= 0) {
               int num2 = this.Xo.get(entry2.XVAlt()).getInt();
               double dVal8 = this.Xq >= 0 && this.Xo.get(this.Xq).getInt() == num2 ? dVal5 : 0.0;
               MenuComponent18.apply(num2, (float)Math.max(entry2.XRAlt().RK, dVal8));
            }
         }
      }

      double dVal9 = this.computeDouble(0.05, 0.7) * dVal4;
      this.apply(j, dVal9);

      for (MenuComponent17 menuComponent17 : new MenuComponent17[]{this.Xf, this.Xg}) {
         menuComponent17.RJ = this.computeDouble(0.1, 0.7) * dVal4;
         if (!(menuComponent17.RJ <= 0.003)) {
            double dVal10 = menuComponent17.value * this.Wl;
            double dVal11 = menuComponent17.valueAlt * this.Wl;
            double dVal12 = menuComponent17.RG * this.Wl;
            double dVal13 = menuComponent17.valueNext * this.Wl;
            double dVal14 = menuComponent17.RK;
            DrawComponent9.updateAlt();
            DrawComponent9.apply(menuComponent17.RJ);
            apply(menuComponent17, dVal10, dVal11, dVal12, dVal13);
            this.apply(dVal10, dVal11, dVal12, dVal13, dVal13 / 2.0, dVal14, dVal3);
            DrawComponent9.apply(
               menuComponent17 == this.Xf ? WI : WF,
               dVal10 + 18.0 * dVal3,
               dVal11 + dVal13 / 2.0 - 9.0 * dVal3,
               18.0 * dVal3,
               24.0,
               1.9,
               drawData.compute(XE, 0.5 + 0.5 * dVal14)
            );
            DrawData2 drawData2 = DrawData2.compute(13.5 * dVal3, 600);
            DrawComponent9.computeDouble(drawData2, menuComponent17.RE, dVal10 + 46.0 * dVal3, dVal11 + drawData2.computeDoubleAlt(dVal13), XE.computeAlt(0.8 + 0.2 * dVal14));
            DrawComponent9.updateMain();
         }
      }

      double dVal15 = this.computeDouble(0.12, 0.9);
      DrawComponent9.updateAlt();
      DrawComponent9.apply(dVal15 * dVal4);
      double dVal16 = (64.0 - 24.0 * (1.0 - dVal15)) * dVal3;
      ImgModule.computeDouble(dVal16, 150.0 * dVal3, 44.0 * dVal3, 1.0);
      DrawData2 drawData22 = DrawData2.compute(16.0 * dVal3, 400);
      DrawComponent9.computeDouble(drawData22, this.XA, dVal16 + 2.0 * dVal3, 222.0 * dVal3, XE.computeAlt(0.55));
      DrawComponent9.updateMain();
      double dVal17 = this.computeDouble(0.2, 0.7);
      double dVal18 = this.computeDoubleNext(0.02, 0.5);
      this.Xe.RJ = dVal17 * (1.0 - dVal18) * dVal6;
      this.Xe.RI = (-24.0 * (1.0 - dVal17) - 30.0 * dVal18 - 40.0 * (1.0 - dVal6)) * this.value;
      if (this.Xe.RJ > 0.003) {
         double dVal19 = (this.Xe.value + this.Xe.RI) * this.Wl;
         double dVal20 = this.Xe.valueAlt * this.Wl;
         double dVal21 = this.Xe.RG * this.Wl;
         double dVal22 = this.Xe.valueNext * this.Wl;
         double dVal23 = this.Xe.RK;
         DrawComponent9.updateAlt();
         DrawComponent9.apply(this.Xe.RJ);
         apply(this.Xe, dVal19, dVal20, dVal21, dVal22);
         DrawComponent9.apply(-0.17, dVal19 + dVal21 / 2.0, dVal20 + dVal22 / 2.0);
         this.apply(dVal19, dVal20, dVal21, dVal22, 20.0 * dVal3, dVal23, dVal3);
         double dVal24 = dVal19 + 16.0 * dVal3;
         double dVal25 = dVal20 + 16.0 * dVal3;
         double dVal26 = 128.0 * dVal3;
         double dVal27 = 72.0 * dVal3;
         DrawComponent9.apply(dVal24, dVal25, dVal26, dVal27, 10.0 * dVal3, drawData.computeAlt(0.25));
         DrawComponent9.apply(dVal24, dVal25, dVal26, dVal27, 10.0 * dVal3, Math.max(1.0, dVal3), drawData.computeAlt(0.35));
         int num3 = this.Xz ? computeInt(this.Xj, this.Xk) : 0;
         if (num3 != 0) {
            DrawComponent9.apply(num3, dVal24 + dVal26 / 2.0 - 28.0 * dVal3, dVal25 + dVal27 / 2.0 - 28.0 * dVal3, 56.0 * dVal3, 56.0 * dVal3, 1.0);
         } else {
            DrawComponent9.apply(
               this.Xz ? WR : WF, dVal24 + dVal26 / 2.0 - 14.0 * dVal3, dVal25 + dVal27 / 2.0 - 14.0 * dVal3, 28.0 * dVal3, 24.0, 1.8, XE.computeAlt(0.8)
            );
         }

         double dVal28 = dVal24 + dVal26 + 16.0 * dVal3;
         double dVal29 = dVal21 - (dVal28 - dVal19) - 14.0 * dVal3 - 40.0 * dVal3 - 10.0 * dVal3;
         DrawData2 drawData23 = DrawData2.compute(11.0 * dVal3, 700);
         DrawData2 drawData24 = DrawData2.compute(16.0 * dVal3, 700);
         DrawData2 drawData25 = DrawData2.compute(13.0 * dVal3, 400);
         DrawComponent9.computeDouble(drawData23, "CONTINUE", dVal28, dVal20 + 34.0 * dVal3, drawData.compute(XE, 0.8));
         DrawComponent9.computeDouble(drawData24, drawData24.formatText(this.Xx, dVal29), dVal28, dVal20 + 57.0 * dVal3, XE);
         DrawComponent9.computeDouble(drawData25, drawData25.formatText(this.Xy, dVal29), dVal28, dVal20 + 79.0 * dVal3, XE.computeAlt(0.6));
         double dVal30 = dVal19 + dVal21 - 14.0 * dVal3 - 40.0 * dVal3;
         double dVal31 = dVal20 + (dVal22 - 40.0 * dVal3) / 2.0;
         DrawComponent9.apply(dVal30 + 20.0 * dVal3, dVal31 + 20.0 * dVal3, 20.0 * dVal3, drawData.computeAlt(0.85 + 0.15 * dVal23));
         double dVal32 = 0.299 * drawData.asJAlt() + 0.587 * drawData.getDoubleNext() + 0.114 * drawData.getDouble();
         DrawComponent9.apply(
            WQ, dVal30 + 11.0 * dVal3 + 2.0 * dVal3 * dVal23, dVal31 + 11.0 * dVal3, 18.0 * dVal3, 24.0, 2.2, dVal32 > 0.6 ? new DrawData(0.0, 0.0, 0.0, 0.85) : XE
         );
         DrawComponent9.updateMain();
      }

      for (int num4 = 0; num4 < this.Xm.size(); num4++) {
         MenuComponent20.Entry2 entry22 = this.Xm.get(num4);
         MenuComponent17 menuComponent172 = entry22.XRAlt();
         double dVal33 = this.computeDouble(0.26 + 0.06 * num4, 0.7);
         double dVal34 = this.computeDoubleNext(0.07 + 0.06 * num4, 0.5);
         menuComponent172.RJ = dVal33 * (1.0 - dVal34) * dVal6;
         menuComponent172.RI = (-24.0 * (1.0 - dVal33) - 30.0 * dVal34 - 40.0 * (1.0 - dVal6)) * this.value;
         if (!(menuComponent172.RJ <= 0.003)) {
            double dVal35 = (menuComponent172.value + menuComponent172.RI) * this.Wl;
            double dVal36 = menuComponent172.valueAlt * this.Wl;
            double dVal37 = menuComponent172.RG * this.Wl;
            double dVal38 = menuComponent172.valueNext * this.Wl;
            double dVal39 = menuComponent172.RK;
            DrawComponent9.updateAlt();
            DrawComponent9.apply(menuComponent172.RJ);
            if (entry22.XUAlt() != null) {
               this.apply(entry22.XUAlt(), dVal35, dVal36, dVal38, dVal3, drawData);
            }

            apply(menuComponent172, dVal35, dVal36, dVal37, dVal38);
            DrawComponent9.apply(-0.17, dVal35 + dVal37 / 2.0, dVal36 + dVal38 / 2.0);
            this.apply(dVal35, dVal36, dVal37, dVal38, 16.0 * dVal3, dVal39, dVal3);
            if (entry22.XTAlt()) {
               DrawComponent9.apply(dVal35, dVal36, dVal37, dVal38, 16.0 * dVal3, 1.4 * dVal3, drawData.computeAlt(0.55 + 0.25 * dVal39));
            }

            DrawData drawData3 = !menuComponent172.flag ? XE.computeAlt(0.4) : (entry22.XTAlt() ? drawData.compute(XE, 0.85) : XE);
            if (entry22.XSAlt() == WH) {
               DrawComponent9.apply(WH, dVal35 + 16.0 * dVal3 + 2.0 * dVal3 * dVal39, dVal36 + dVal38 / 2.0 - 12.0 * dVal3, dVal3, drawData);
            } else {
               DrawComponent9.apply(
                  entry22.XSAlt(), dVal35 + 18.0 * dVal3 + 2.0 * dVal3 * dVal39, dVal36 + dVal38 / 2.0 - 10.0 * dVal3, 20.0 * dVal3, 24.0, 1.9, drawData3
               );
            }

            DrawData2 drawData26 = DrawData2.compute(15.0 * dVal3, 500);
            DrawComponent9.computeDouble(drawData26, menuComponent172.RE, dVal35 + 52.0 * dVal3, dVal36 + drawData26.computeDoubleAlt(dVal38), entry22.XTAlt() ? XE : drawData3);
            if (dVal39 > 0.01) {
               DrawComponent9.apply(
                  WN,
                  dVal35 + dVal37 - 32.0 * dVal3 + 4.0 * dVal3 * dVal39,
                  dVal36 + dVal38 / 2.0 - 7.0 * dVal3,
                  14.0 * dVal3,
                  24.0,
                  2.0,
                  XE.computeAlt(0.45 * dVal39)
               );
            }

            DrawComponent9.updateMain();
         }
      }

      double dVal40 = this.computeDouble(0.44, 0.7);
      double dVal41 = this.computeDoubleNext(0.26, 0.5);

      for (MenuComponent20.Entry2 entry23 : this.Xn) {
         MenuComponent17 menuComponent173 = entry23.XRAlt();
         menuComponent173.RJ = dVal40 * (1.0 - dVal41) * dVal6;
         menuComponent173.RI = (-24.0 * (1.0 - dVal40) - 30.0 * dVal41 - 40.0 * (1.0 - dVal6)) * this.value;
         if (!(menuComponent173.RJ <= 0.003)) {
            double dVal42 = (menuComponent173.value + menuComponent173.RI) * this.Wl;
            double dVal43 = menuComponent173.valueAlt * this.Wl;
            double dVal44 = menuComponent173.RG * this.Wl;
            double dVal45 = menuComponent173.valueNext * this.Wl;
            double dVal46 = menuComponent173.RK;
            DrawComponent9.updateAlt();
            DrawComponent9.apply(menuComponent173.RJ);
            apply(menuComponent173, dVal42, dVal43, dVal44, dVal45);
            DrawComponent9.apply(-0.17, dVal42 + dVal44 / 2.0, dVal43 + dVal45 / 2.0);
            this.apply(dVal42, dVal43, dVal44, dVal45, 14.0 * dVal3, dVal46, dVal3);
            DrawComponent9.apply(
               entry23.XSAlt(),
               dVal42 + dVal44 / 2.0 - 9.0 * dVal3,
               dVal43 + 10.0 * dVal3 - 1.5 * dVal3 * dVal46,
               18.0 * dVal3,
               24.0,
               1.9,
               XE.computeAlt(0.7 + 0.3 * dVal46)
            );
            DrawData2 drawData27 = DrawData2.compute(12.5 * dVal3, 500);
            DrawComponent9.computeDouble(
               drawData27, menuComponent173.RE, dVal42 + dVal44 / 2.0 - drawData27.computeDouble(menuComponent173.RE) / 2.0, dVal43 + 44.0 * dVal3, XE.computeAlt(0.7 + 0.3 * dVal46)
            );
            DrawComponent9.updateMain();
         }
      }

      MenuComponent20.Entry4 entry4 = this.Xo.get(this.Xr);
      double dVal47 = dVal7 * dVal4;
      double dVal48 = 40.0 * (1.0 - dVal7) * this.value;
      boolean flag3 = entry4.XZAlt() == 1;
      this.Xp.RJ = dVal47;
      this.Xp.RI = dVal48;
      this.Xb.RJ = this.Xc.RJ = flag3 ? dVal47 : 0.0;
      this.Xb.RI = this.Xc.RI = dVal48;

      for (MenuComponent20.Entry4 entry42 : this.Xo) {
         for (MenuComponent20.Entry3 entry3 : entry42.YaAlt()) {
            entry3.XJAlt().RJ = entry42 == entry4 ? dVal47 : 0.0;
            entry3.XJAlt().RI = dVal48;
         }
      }

      if (dVal47 > 0.003) {
         DrawComponent9.updateAlt();
         DrawComponent9.apply(dVal47);
         MenuComponent17 menuComponent174 = this.Xp;
         double dVal49 = (menuComponent174.value + menuComponent174.RI) * this.Wl;
         double dVal50 = menuComponent174.valueAlt * this.Wl;
         double dVal51 = menuComponent174.RG * this.Wl;
         double dVal52 = menuComponent174.valueNext * this.Wl;
         double dVal53 = menuComponent174.RK;
         DrawComponent9.updateAlt();
         apply(menuComponent174, dVal49, dVal50, dVal51, dVal52);
         this.apply(dVal49, dVal50, dVal51, dVal52, dVal52 / 2.0, dVal53, dVal3);
         DrawComponent9.apply(
            WO, dVal49 + 14.0 * dVal3 - 3.0 * dVal3 * dVal53, dVal50 + dVal52 / 2.0 - 8.0 * dVal3, 16.0 * dVal3, 24.0, 2.0, XE.computeAlt(0.7 + 0.3 * dVal53)
         );
         DrawData2 drawData28 = DrawData2.compute(13.5 * dVal3, 600);
         DrawComponent9.computeDouble(drawData28, menuComponent174.RE, dVal49 + 40.0 * dVal3, dVal50 + drawData28.computeDoubleAlt(dVal52), XE.computeAlt(0.8 + 0.2 * dVal53));
         DrawComponent9.updateMain();
         double dVal54 = 68.0 * dVal3 + dVal48 * this.Wl;
         DrawData2 drawData29 = DrawData2.compute(44.0 * dVal3, 700);
         DrawData2 drawData210 = DrawData2.compute(15.0 * dVal3, 400);
         DrawComponent9.computeDouble(drawData29, entry4.XXAlt(), dVal54, 350.0 * dVal3, XE);
         if (entry4.getText() != null) {
            DrawComponent9.computeDouble(drawData210, entry4.getText(), dVal54 + 2.0 * dVal3, 386.0 * dVal3, XE.computeAlt(0.6));
         }

         if (flag3) {
            for (MenuComponent17 menuComponent175 : new MenuComponent17[]{this.Xb, this.Xc}) {
               double dVal55 = (menuComponent175.value + menuComponent175.RI) * this.Wl;
               double dVal56 = menuComponent175.valueAlt * this.Wl;
               double dVal57 = menuComponent175.RG * this.Wl;
               double dVal58 = menuComponent175.valueNext * this.Wl;
               double dVal59 = menuComponent175.RK;
               boolean flag4 = menuComponent175 == (this.Xr == 0 ? this.Xb : this.Xc);
               DrawComponent9.updateAlt();
               apply(menuComponent175, dVal55, dVal56, dVal57, dVal58);
               this.apply(dVal55, dVal56, dVal57, dVal58, dVal58 / 2.0, flag4 ? 1.0 : dVal59, dVal3);
               if (flag4) {
                  DrawComponent9.apply(dVal55, dVal56, dVal57, dVal58, dVal58 / 2.0, drawData.computeAlt(0.3));
               }

               DrawData2 drawData211 = DrawData2.compute(13.5 * dVal3, 600);
               DrawComponent9.computeDouble(
                  drawData211,
                  menuComponent175.RE,
                  dVal55 + dVal57 / 2.0 - drawData211.computeDouble(menuComponent175.RE) / 2.0,
                  dVal56 + drawData211.computeDoubleAlt(dVal58),
                  XE.computeAlt(!menuComponent175.flag ? 0.35 : (flag4 ? 1.0 : 0.7 + 0.3 * dVal59))
               );
               DrawComponent9.updateMain();
            }
         }

         for (MenuComponent20.Entry3 entry32 : entry4.YaAlt()) {
            MenuComponent17 menuComponent176 = entry32.XJAlt();
            dVal52 = (menuComponent176.value + menuComponent176.RI) * this.Wl;
            dVal53 = menuComponent176.valueAlt * this.Wl;
            double dVal60 = menuComponent176.RG * this.Wl;
            double dVal61 = menuComponent176.valueNext * this.Wl;
            double dVal62 = menuComponent176.RK;
            DrawComponent9.updateAlt();
            apply(menuComponent176, dVal52, dVal53, dVal60, dVal61);
            this.apply(dVal52, dVal53, dVal60, dVal61, 14.0 * dVal3, dVal62, dVal3);
            int num5 = computeInt(entry32.getText(), entry32.XNAlt());
            if (num5 != 0) {
               DrawComponent9.apply(num5, dVal52 + 12.0 * dVal3, dVal53 + dVal61 / 2.0 - 15.0 * dVal3, 30.0 * dVal3, 30.0 * dVal3, 1.0);
            } else {
               DrawComponent9.apply(entry32.XKAlt(), dVal52 + 18.0 * dVal3, dVal53 + dVal61 / 2.0 - 9.0 * dVal3, 18.0 * dVal3, 24.0, 1.9, drawData.compute(XE, 0.7));
            }

            DrawData2 drawData212 = DrawData2.compute(14.5 * dVal3, 600);
            DrawData2 drawData213 = DrawData2.compute(11.5 * dVal3, 400);
            double dVal63 = dVal60 - 54.0 * dVal3 - 26.0 * dVal3;
            if (entry32.XMAlt() == null) {
               DrawComponent9.computeDouble(drawData212, drawData212.formatText(menuComponent176.RE, dVal63), dVal52 + 54.0 * dVal3, dVal53 + drawData212.computeDoubleAlt(dVal61), XE);
            } else {
               DrawComponent9.computeDouble(drawData212, drawData212.formatText(menuComponent176.RE, dVal63), dVal52 + 54.0 * dVal3, dVal53 + 22.0 * dVal3, XE);
               DrawComponent9.computeDouble(
                  drawData213, drawData213.formatText(entry32.XMAlt(), dVal63), dVal52 + 54.0 * dVal3, dVal53 + 39.0 * dVal3, XE.computeAlt(0.55)
               );
            }

            DrawComponent9.apply(
               WN,
               dVal52 + dVal60 - 30.0 * dVal3 + 4.0 * dVal3 * dVal62,
               dVal53 + dVal61 / 2.0 - 7.0 * dVal3,
               14.0 * dVal3,
               24.0,
               2.0,
               XE.computeAlt(0.3 + 0.5 * dVal62)
            );
            if (this.Xh.contains(menuComponent176)) {
               DrawComponent9.apply(Xi, dVal52 + dVal60 - 54.0 * dVal3, dVal53 + dVal61 / 2.0 - 8.0 * dVal3, 16.0 * dVal3, 24.0, 2.0, XF);
            }

            DrawComponent9.updateMain();
         }

         DrawComponent9.updateMain();
      }

      double dVal64 = flag2 ? 0.0 : this.computeDouble(0.35, 0.9) * dVal6;
      double dVal65 = this.computeDoubleNext(0.1, 0.6);
      double dVal66 = 24.0 * (1.0 - dVal64) + 46.0 * dVal65;
      double dVal67 = (this.Xt + this.Xv / 2.0 + dVal66) * this.Wl;
      double dVal68 = (this.Xu + this.Xw) * this.Wl;
      double dVal69 = this.Xw * 0.33 * this.Wl;
      double dVal70 = 0.85 + 0.15 * Math.sin((System.nanoTime() - XB) / 1.0E9 * 1.3);
      DrawComponent9.updateAlt();
      DrawComponent9.apply(dVal64 * (1.0 - dVal65));
      DrawComponent9.apply(dVal67, dVal68 + 2.0 * dVal3);
      DrawComponent9.applyAlt(1.0, 0.27);
      DrawComponent9.apply(0.0, 0.0, dVal69, new DrawData(0.054901960784313725, 0.058823529411764705, 0.0784313725490196, 0.5));
      DrawComponent9.apply(0.0, 0.0, dVal69 * 0.92, drawData.computeAlt(0.1 * dVal70));
      DrawComponent9.apply(0.0, 0.0, dVal69 * 0.62, drawData.computeAlt(0.14 * dVal70));
      DrawComponent9.apply(0.0, 0.0, dVal69 * 0.34, drawData.computeAlt(0.2 * dVal70));
      DrawComponent9.apply(0.0, 0.0, dVal69, 2.6 * dVal3 / 0.27 * 0.5, drawData.computeAlt(0.7 * dVal70));
      DrawComponent9.updateMain();
      if (this.Xd != null) {
         this.Xd.visible = dVal64 > 0.02 && dVal65 < 0.55;
         this.Xd.setX((int)Math.round(this.Xt + dVal66));
      }

      this.apply(dVal64 * (1.0 - dVal65), dVal66, drawData, dVal3);
      String str = "Kuro+  ·  Minecraft " + SharedConstants.getGameVersion().name();
      DrawData2 drawData214 = DrawData2.compute(11.5 * dVal3, 400);
      DrawComponent9.updateAlt();
      DrawComponent9.apply(this.computeDouble(0.5, 0.8) * dVal4);
      DrawComponent9.computeDouble(drawData214, str, 40.0 * dVal3, j - 20.0 * dVal3, XE.computeAlt(0.4));
      DrawComponent9.updateMain();

      for (MenuComponent17 menuComponent177 : this.Wg) {
         if (menuComponent177.RM && menuComponent177.RH != null) {
            MenuComponent17.apply(menuComponent177.RH, d * this.Wl, e * this.Wl, this.Wl, 1.0 - this.getDouble());
         }
      }
   }

   public void apply(int i, double d) {
      if (!(d <= 0.003)) {
         String str = MenuComponent14.getText();
         DrawData2 drawData2 = DrawData2.computeNext(10.5 * this.Wl);
         double dVal = 20.0 * this.Wl;
         double dVal2 = 14.0 * this.Wl;
         double dVal3 = 3.0 * this.Wl;
         double dVal4 = dVal3 + dVal2 + 7.0 * this.Wl + drawData2.computeDouble(str) + 9.0 * this.Wl;
         double dVal5 = 40.0 * this.value * this.Wl;
         double dVal6 = 24.0 * this.value * this.Wl + (44.0 * this.value * this.Wl - dVal) / 2.0;
         DrawComponent9.updateAlt();
         DrawComponent9.apply(d);
         DrawComponent9.apply(dVal5, dVal6, dVal4, dVal, dVal / 2.0, new DrawData(1.0, 1.0, 1.0, 0.05));
         DrawComponent9.apply(dVal5, dVal6, dVal4, dVal, dVal / 2.0, Math.max(1.0, this.Wl * 0.6), new DrawData(1.0, 1.0, 1.0, 0.1));
         double dVal7 = dVal5 + dVal3 + dVal2 / 2.0;
         double dVal8 = dVal6 + dVal / 2.0;
         DrawComponent9.apply(dVal7, dVal8, dVal2 / 2.0, new DrawData(1.0, 1.0, 1.0, 0.9));
         DrawData drawData = new DrawData(0.0, 0.0, 0.0, 0.85);
         double dVal9 = dVal2 / 2.0 - 2.2 * this.Wl;
         double dVal10 = Math.max(1.0, 1.2 * this.Wl);
         DrawComponent9.apply(dVal7, dVal8, dVal9, dVal10, drawData);
         DrawComponent9.applyAlt(dVal7, dVal8, dVal7, dVal8 - dVal9 * 0.7, dVal10, drawData);
         DrawComponent9.applyAlt(dVal7, dVal8, dVal7 + dVal9 * 0.55, dVal8, dVal10, drawData);
         DrawComponent9.apply(dVal7, dVal8, dVal10 * 0.8, drawData);
         DrawComponent9.computeDouble(drawData2, str, dVal5 + dVal3 + dVal2 + 7.0 * this.Wl, dVal6 + drawData2.computeDoubleAlt(dVal), new DrawData(1.0, 1.0, 1.0, 0.7));
         DrawComponent9.updateMain();
      }
   }

   public void apply(double d, double e, DrawData arg, double f) {
      if (!(d <= 0.003)) {
         String str = MinecraftClient.getInstance().getSession().getUsername();
         DrawData2 drawData2 = DrawData2.compute(14.0 * f, 600);
         double dVal = drawData2.computeDouble(str) + 46.0 * f;
         double dVal2 = 34.0 * f;
         double dVal3 = (this.Xt + this.Xv / 2.0 + e) * this.Wl - dVal / 2.0;
         double dVal4 = (this.Xu + this.Xw) * this.Wl + this.Xw * 0.33 * 0.27 * this.Wl + 14.0 * f;
         DrawComponent9.updateAlt();
         DrawComponent9.apply(d);
         this.apply(dVal3, dVal4, dVal, dVal2, 10.0 * f, 0.0, f);
         DrawComponent9.apply(dVal3 + 16.0 * f, dVal4 + dVal2 / 2.0, 3.5 * f, arg);
         DrawComponent9.computeDouble(drawData2, str, dVal3 + 28.0 * f, dVal4 + drawData2.computeDoubleAlt(dVal2), XE);
         DrawComponent9.updateMain();
      }
   }

   public record Entry(String XO, String XP, int XQ) {

      public String XPAlt() {
         return this.XO;
      }

      public String getText() {
         return this.XP;
      }

      public int XQAlt() {
         return this.XQ;
      }
   }

   public record Entry2(MenuComponent17 XR, DrawComponent7 XS, boolean XT, String XU, int XV) {

      public MenuComponent17 XRAlt() {
         return this.XR;
      }

      public DrawComponent7 XSAlt() {
         return this.XS;
      }

      public boolean XTAlt() {
         return this.XT;
      }

      public String XUAlt() {
         return this.XU;
      }

      public int XVAlt() {
         return this.XV;
      }
   }

   public record Entry3(MenuComponent17 XJ, DrawComponent7 XK, String XL, String XM, byte[] XN) {

      public MenuComponent17 XJAlt() {
         return this.XJ;
      }

      public DrawComponent7 XKAlt() {
         return this.XK;
      }

      public String XMAlt() {
         return this.XL;
      }

      public String getText() {
         return this.XM;
      }

      public byte[] XNAlt() {
         return this.XN;
      }
   }

   public record Entry4(String XW, String XX, int XY, int XZ, List<MenuComponent20.Entry3> Ya, double[] Yb) {

      public String XXAlt() {
         return this.XW;
      }

      public String getText() {
         return this.XX;
      }

      public int XZAlt() {
         return this.XY;
      }

      public int getInt() {
         return this.XZ;
      }

      public List<MenuComponent20.Entry3> YaAlt() {
         return this.Ya;
      }

      public double[] YbAlt() {
         return this.Yb;
      }
   }
}
