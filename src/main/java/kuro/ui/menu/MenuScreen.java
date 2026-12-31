package kuro.ui.menu;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Predicate;
import kuro.config.QolConfig;
import kuro.core.id.IdComponent3;
import kuro.core.util.UtilComponent7;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent12;
import kuro.core.world.WorldComponent2;
import kuro.core.world.WorldComponent3;
import kuro.core.world.WorldComponent5;
import kuro.core.world.WorldComponent6;
import kuro.core.world.WorldComponent7;
import kuro.core.world.WorldComponent8;
import kuro.core.world.WorldComponent9;
import kuro.hud.widget.WidgetComponent2;
import kuro.module.client.ArrayListsModule;
import kuro.module.client.ClickGUIModule;
import kuro.module.misc.NotificationsModule;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.module.render.RenderComponent5;
import kuro.module.world.OffModule;
import kuro.module.world.WorldComponent;
import kuro.module.world.WorldComponent18;
import kuro.module.world.WorldComponent20;
import kuro.module.world.WorldComponent21;
import kuro.module.world.WorldComponent22;
import kuro.module.world.WorldComponent25;
import kuro.module.world.WorldComponent4;
import kuro.module.world.WorldComponent40;
import kuro.render.draw.DrawComponent7;
import kuro.render.draw.DrawComponent8;
import kuro.render.draw.DrawComponent9;
import kuro.render.draw.DrawData;
import kuro.render.draw.DrawData2;
import kuro.render.gl.GlComponent3;
import kuro.render.gui.GuiComponent18;
import kuro.render.item.ItemScreen;
import kuro.ui.model.ModelComponent;
import kuro.ui.model.TargetModule;
import kuro.ui.notify.NotifyComponent;
import kuro.ui.screen.ScreenComponent7;
import kuro.ui.screen.ScreenScreen2;
import kuro.ui.screen.ScreenScreen3;
import kuro.ui.screen.ScreenScreen5;
import kuro.ui.theme.ThemeComponent9;
import kuro.ui.widget.WidgetComponent4;
import kuro.ui.widget.WidgetComponent5;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.PlayerSkinWidget;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.render.entity.model.LoadedEntityModels;
import net.minecraft.text.Text;
import net.minecraft.util.Util;

public final class MenuScreen extends Screen {
   public static final ThemeComponent9 RP = new ThemeComponent9("clickgui");
   public static final double RQ = 198.0;
   public static final double RR = 12.0;
   public static final double RS = 46.0;
   public static final double RT = 34.0;
   public static final double RU = 6.0;
   public static final double RV = 16.0;
   public static final double RW = 9.0;
   public static final double RX = 0.26;
   public static final DrawData RY = new DrawData(0.9568627450980393, 0.9568627450980393, 0.9647058823529412, 1.0);
   public static final DrawData RZ = RY.computeAlt(0.62);
   public static final DrawData Sa = RY.computeAlt(0.38);
   public static final DrawData Sb = new DrawData(0.047058823529411764, 0.047058823529411764, 0.054901960784313725, 0.8);
   public static final DrawData Sc = new DrawData(1.0, 1.0, 1.0, 0.07);
   public static final DrawData Sd = new DrawData(1.0, 0.36470588235294116, 0.4235294117647059, 1.0);
   public DrawData Se = DrawData.asL;
   public DrawData Sf = new DrawData(0.0, 0.0, 0.0, 1.0);
   public static final DrawComponent7 Sg = DrawComponent7.compute("M6 9L12 15L18 9");
   public static final DrawComponent7 Sh = DrawComponent7.compute("M9 6L15 12L9 18");
   public static final DrawComponent7 Si = DrawComponent7.compute("M15 18L9 12L15 6");
   public static final DrawComponent7 Sj = DrawComponent7.compute("M12 3L14.8 8.6L21 9.5L16.5 13.9L17.6 20L12 17.1L6.4 20L7.5 13.9L3 9.5L9.2 8.6Z");
   public static final DrawComponent7 Sk = DrawComponent7.compute("M7 10H7.01M11 10H11.01M15 10H15.01M8 14H16").compute(2.0, 5.0, 20.0, 14.0, 2.0);
   public static final DrawComponent7 Sl = DrawComponent7.compute("M8 7L3 12L8 17M16 7L21 12L16 17M14 4L10 20");
   public static final DrawComponent7 Sm = DrawComponent7.compute("M20 20L16.5 16.5").compute(11.0, 11.0, 7.0);
   public static final Map<String, DrawComponent7> Sn = new HashMap<>();
   public static boolean So;
   public final List<MenuScreen.Entry> Sp = new ArrayList<>();
   public final Map<Object, double[]> Sq = new HashMap<>();
   public final Map<Object, Boolean> Sr = new IdentityHashMap<>();
   public final Map<Object, Boolean> Ss = new HashMap<>();
   public final Map<Object, double[]> St = new HashMap<>();
   public long Su;
   public final List<MenuScreen.Entry3> Sv = new ArrayList<>();
   public long Sw = -1L;
   public long Sx = -1L;
   public long longVal = -1L;
   public double Sy = 1.0;
   public double Sz = -1.0;
   public double SA = -1.0;
   public double SB;
   public final ScreenComponent7 SC = new ScreenComponent7(48);
   public boolean SD;
   public final StringBuilder SE = new StringBuilder();
   public Object SF;
   public WorldComponent5 SG;
   public final StringBuilder SH = new StringBuilder();
   public MenuScreen.Entry3 SI;
   public boolean SJ;
   public boolean SK;
   public boolean SL;
   public boolean SM;
   public boolean SN;
   public boolean SO;
   public WorldComponent9<?> SP;
   public final ArrayDeque<Runnable> SQ = new ArrayDeque<>();
   public final List<MenuScreen.Entry2> SR = new ArrayList<>();
   public String SS;
   public long ST;
   public double SU = -1.0E9;
   public double SV = 1.0E9;
   public int SW;
   public final List<RegistryComponent4> SX = new ArrayList<>();
   public double SY;
   public final Map<Object, double[]> SZ = new HashMap<>();
   public final Map<RegistryComponent4, Long> Ta = new HashMap<>();
   public final Map<RegistryComponent4, Boolean> Tb = new HashMap<>();
   public WorldComponent12 Tc;
   public double Td;
   public double Te;
   public long Tf;
   public static final Set<Class<?>> Tg = Set.of(
      WorldComponent20.class,
      WorldComponent.class,
      WorldComponent4.class,
      OffModule.class,
      WorldComponent25.class,
      WorldComponent18.class,
      WorldComponent21.class,
      WorldComponent22.class
   );
   public RegistryComponent4 Th;
   public double Ti;
   public double Tj;
   public double Tk;
   public long Tl;
   public PlayerSkinWidget Tm;
   public double[] Tn;
   public double To = Double.NaN;
   public double Tp;
   public double Tq;
   public double Tr;
   public double Ts = 30.0;
   public double Tt = -5.0;
   public long Tu = -1L;
   public boolean Tv;
   public boolean Tw;
   public static final double Tx = 12.0;
   public static final double Ty = 18.0;
   public boolean Tz;
   public int TA;
   public boolean TB;
   public List<WidgetComponent2.Entry> TC;
   public String TD;
   public int TE;

   public static void update() {
      So = true;
      updateMain();
   }

   public static void updateMain() {
      MinecraftClient minecraftClient = MinecraftClient.getInstance();
      minecraftClient.send(() -> {
         if (!MenuComponent6.checkNext()) {
            ScreenScreen3.updateCore();
         } else {
            if (!(GuiComponent18.computeScreen(minecraftClient) instanceof MenuScreen)) {
               GuiComponent18.apply(minecraftClient, new MenuScreen());
            }
         }
      });
   }

   public void applyAlt(RegistryComponent4 arg) {
      this.Sr.put(arg, true);
   }

   public MenuScreen() {
      super(Text.literal("Kuro+"));
      this.Tz = So;
      So = false;
      this.TD = "";
      this.TE = -1;
   }

   public void init() {
      this.Sp.clear();
      this.SX.clear();
      this.SX.addAll(QolConfig.get().getListAlt());
      this.Sp.add(new MenuScreen.Entry("FAVS", "Favourites", null, this.SX));

      for (RegistryMode registryMode : RegistryMode.REFARRAY) {
         List list2 = RegistryComponent.REF
            .computeListAlt(registryMode)
            .stream()
            .filter(
               arg -> !arg.check_10()
                  && !(arg instanceof TargetModule)
                  && !(arg instanceof ModelComponent)
                  && !(arg instanceof ArrayListsModule)
                  && !(arg instanceof NotificationsModule)
            )
            .toList();
         if (!list2.isEmpty()) {
            this.Sp.add(new MenuScreen.Entry(registryMode.name(), registryMode.getText(), registryMode, list2));
         }
      }

      this.Sp.add(new MenuScreen.Entry("CONFIGS", "Configs", null, List.of()));
      this.updateExtra();
      if (this.Sw < 0L) {
         this.Sw = System.nanoTime();
      }
   }

   public boolean shouldPause() {
      return false;
   }

   public boolean check() {
      return this.Sx < 0L && !this.SC.checkNext() && !this.SD && this.SG == null && this.SP == null && this.SF == null;
   }

   public void close() {
      if (this.Sx < 0L) {
         this.Sx = System.nanoTime();
      }
   }

   public int getInt() {
      ClickGUIModule clickGUIModule = RegistryComponent.REF.compute(ClickGUIModule.class);
      return clickGUIModule == null ? 344 : clickGUIModule.getInt();
   }

   public double computeDouble(Object object, double d, double e) {
      double[] dValArr = this.Sq.computeIfAbsent(object, objectx -> new double[]{d, -1.0});
      if (dValArr[1] == this.Su) {
         return dValArr[0];
      }

      dValArr[1] = this.Su;
      dValArr[0] += (d - dValArr[0]) * (1.0 - Math.exp(-this.SB * e));
      if (Math.abs(d - dValArr[0]) < 1.0E-4) {
         dValArr[0] = d;
      }

      return dValArr[0];
   }

   public double computeDouble(Object object, double d) {
      double[] dValArr = this.SZ.computeIfAbsent(object, objectx -> new double[]{d, 0.0, -1.0});
      if (dValArr[2] == this.Su) {
         return dValArr[0];
      }

      dValArr[2] = this.Su;
      double dVal = Math.min(this.SB, 0.05);

      for (int num = 0; num < 4; num++) {
         double dVal2 = dVal / 4.0;
         double dVal3 = 420.0 * (d - dValArr[0]) - 24.0 * dValArr[1];
         dValArr[1] += dVal3 * dVal2;
         dValArr[0] += dValArr[1] * dVal2;
      }

      if (Math.abs(d - dValArr[0]) < 1.0E-4 && Math.abs(dValArr[1]) < 0.001) {
         dValArr[0] = d;
         dValArr[1] = 0.0;
      }

      return dValArr[0];
   }

   public static double computeDoubleSub(double d) {
      return d < 0.0 ? 0.0 : (d > 1.0 ? 1.0 : d);
   }

   public static double computeDoubleMain(double d) {
      d = computeDoubleSub(d);
      return 1.0 - Math.pow(1.0 - d, 3.0);
   }

   public static DrawData compute(int i) {
      return new DrawData((i >> 16 & 0xFF) / 255.0, (i >> 8 & 0xFF) / 255.0, (i & 0xFF) / 255.0, (i >>> 24) / 255.0);
   }

   public void apply(double d, double e, double f, double g, String string, Object object, Object object2) {
      this.Sv.add(new MenuScreen.Entry3(d, e, f, g, string, object, object2));
   }

   public MenuScreen.Entry3 compute(double d, double e) {
      for (int num = this.Sv.size() - 1; num >= 0; num--) {
         if (this.Sv.get(num).matches(d, e)) {
            return this.Sv.get(num);
         }
      }

      return null;
   }

   public boolean matches(double d, double e, double f, double g) {
      return this.Sz >= d && this.Sz < d + f && this.SA >= e && this.SA < e + g;
   }

   public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
      this.apply(mouseX, mouseY);
      RP.apply(context);
      super.render(context, mouseX, mouseY, deltaTicks);
   }

   public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
      if (MinecraftClient.getInstance().world != null && this.Sx < 0L) {
         this.applyBlur(context);
      }
   }

   public void apply(int i, int j) {
      MinecraftClient minecraftClient = MinecraftClient.getInstance();
      int num = minecraftClient.getWindow().getFramebufferWidth();
      int num2 = minecraftClient.getWindow().getFramebufferHeight();
      long longVal2 = System.nanoTime();
      this.SB = this.longVal < 0L ? 0.0 : Math.min(0.1, (longVal2 - this.longVal) / 1.0E9);
      this.longVal = longVal2;
      this.Su++;
      int num3 = WidgetComponent4.getIntAlt();
      this.Se = new DrawData((num3 >> 16 & 0xFF) / 255.0, (num3 >> 8 & 0xFF) / 255.0, (num3 & 0xFF) / 255.0, 1.0);
      this.Sf = 0.299 * this.Se.asJAlt() + 0.587 * this.Se.getDoubleNext() + 0.114 * this.Se.getDouble() > 0.6
         ? new DrawData(0.0, 0.0, 0.0, 1.0)
         : DrawData.asL;
      this.updateAlt();
      int num4 = this.Sp.size();
      double dVal = (num4 - 1 + this.SY) * 210.0 - 12.0 + 48.0;
      this.Sy = Math.max(0.5, Math.min(num / dVal, num2 / 940.0));
      double dVal2 = num / Math.max(1.0, this.width);
      this.Sz = i * dVal2 / this.Sy;
      this.SA = j * dVal2 / this.Sy;
      double dVal3 = (longVal2 - this.Sw) / 1.0E9;
      double dVal4 = this.Sx < 0L ? 0.0 : computeDoubleSub((longVal2 - this.Sx) / 1.0E9 / 0.26);
      DrawComponent8 drawComponent8 = new DrawComponent8().get();

      try {
         DrawComponent9.updateNext();
         RP.apply(num, num2);
         RP.get().updateNext();
         DrawComponent9.apply(num, num2);
         DrawComponent9.updateSub();
         double dVal5 = (minecraftClient.world == null ? 1.0 : 0.58) * Math.min(1.0, dVal3 / 0.2) * (1.0 - dVal4);
         DrawComponent9.apply(0.0, 0.0, num, num2, 0.0, new DrawData(0.0, 0.0, 0.0, dVal5));
         DrawComponent9.updateAlt();
         DrawComponent9.applyAlt(this.Sy, this.Sy);
         double dVal6 = num / this.Sy;
         double dVal7 = num2 / this.Sy;
         double dVal8 = computeDoubleMain(dVal4);
         DrawComponent9.apply(1.0 - dVal8);
         DrawComponent9.apply(1.0 - 0.015 * dVal8, 1.0 - 0.015 * dVal8, dVal6 / 2.0, dVal7 / 2.0);
         DrawComponent9.apply(0.0, 6.0 * dVal8);
         this.Sv.clear();
         this.SR.clear();
         this.applyAlt(dVal6, dVal7, dVal3);
         this.apply(dVal6, dVal7, dVal3);
         this.applySub(dVal6, dVal7, dVal2);
         this.applyMain(dVal6, dVal7, dVal3);
         this.applyNext(dVal6, dVal3);
         if (this.Tz) {
            this.applySub(dVal6, dVal7);
         }

         if (this.SO) {
            this.applyAlt(dVal6, dVal7);
         }

         if (this.TC != null) {
            this.applyMain(dVal6, dVal7);
         }

         this.applyExtra(dVal6, dVal7);
         this.apply(dVal6, dVal7);
         DrawComponent9.updateMain();
         DrawComponent9.update();
      } finally {
         drawComponent8.updateAlt();
      }

      if (dVal4 >= 1.0) {
         GuiComponent18.apply(minecraftClient, null);
      }
   }

   public void applyAlt(double d, double e, double f) {
      double dVal = 24.0;
      double dVal2 = 24.0;
      double dVal3 = 78.0;
      double dVal4 = 36.0;
      boolean flag = this.matches(dVal, dVal2, dVal3, dVal4);
      double dVal5 = this.computeDouble("back", flag ? 1.0 : 0.0, 18.0);
      DrawComponent9.apply(dVal, dVal2, dVal3, dVal4, dVal4 / 2.0, new DrawData(1.0, 1.0, 1.0, 0.05 + 0.04 * dVal5));
      DrawComponent9.apply(dVal, dVal2, dVal3, dVal4, dVal4 / 2.0, 1.0, Sc);
      DrawComponent9.apply(Si, dVal + 10.0 - 2.0 * dVal5, dVal2 + 10.0, 16.0, 24.0, 2.2, RY.compute(RZ, dVal5));
      DrawData2 drawData2 = DrawData2.compute(12.5, 600);
      DrawComponent9.computeDouble(drawData2, "Back", dVal + 30.0, dVal2 + drawData2.computeDoubleAlt(dVal4), RY.compute(RZ, dVal5));
      this.apply(dVal, dVal2, dVal3, dVal4, "back", null, null);
      double dVal6 = computeDoubleMain(f / 0.6);
      DrawComponent9.updateAlt();
      DrawComponent9.apply(dVal6);
      double dVal7 = 33.0;
      double dVal8 = ImgModule.computeDoubleSub(dVal7);
      ImgModule.computeDouble(d / 2.0 - dVal8 / 2.0, 60.0 + 6.0 * (1.0 - dVal6), dVal7, 1.0, f);
      ImgModule.apply("CLIENT", d / 2.0, 128.0, 10.5, 4.4, 255, 0.38);
      DrawComponent9.updateMain();
      double dVal9 = 104.0;
      double dVal10 = d - 24.0 - dVal9;
      boolean flag2 = this.matches(dVal10, dVal2, dVal9, dVal4) || this.SO;
      double dVal11 = this.computeDouble("keys", flag2 ? 1.0 : 0.0, 18.0);
      DrawComponent9.apply(dVal10, dVal2, dVal9, dVal4, dVal4 / 2.0, new DrawData(1.0, 1.0, 1.0, 0.05 + 0.04 * dVal11));
      DrawComponent9.apply(dVal10, dVal2, dVal9, dVal4, dVal4 / 2.0, 1.0, this.SO ? this.Se.computeAlt(0.6) : Sc);
      DrawComponent9.apply(Sk, dVal10 + 12.0, dVal2 + 10.0, 16.0, 24.0, 2.0, this.SO ? this.Se : RY.compute(RZ, dVal11));
      DrawComponent9.computeDouble(drawData2, "Keybinds", dVal10 + 34.0, dVal2 + drawData2.computeDoubleAlt(dVal4), RY.compute(RZ, dVal11));
      this.apply(dVal10, dVal2, dVal9, dVal4, "keys", null, null);
      double dVal12 = 92.0;
      double dVal13 = dVal10 - 10.0 - dVal12;
      boolean flag3 = this.matches(dVal13, dVal2, dVal12, dVal4);
      double dVal14 = this.computeDouble("scripts", flag3 ? 1.0 : 0.0, 18.0);
      DrawComponent9.apply(dVal13, dVal2, dVal12, dVal4, dVal4 / 2.0, new DrawData(1.0, 1.0, 1.0, 0.05 + 0.04 * dVal14));
      DrawComponent9.apply(dVal13, dVal2, dVal12, dVal4, dVal4 / 2.0, 1.0, Sc);
      DrawComponent9.apply(Sl, dVal13 + 12.0, dVal2 + 10.0, 16.0, 24.0, 2.0, RY.compute(RZ, dVal14));
      DrawComponent9.computeDouble(drawData2, "Scripts", dVal13 + 34.0, dVal2 + drawData2.computeDoubleAlt(dVal4), RY.compute(RZ, dVal14));
      this.apply(dVal13, dVal2, dVal12, dVal4, "scripts", null, null);
      double dVal15 = 76.0;
      double dVal16 = dVal13 - 10.0 - dVal15;
      double dVal17 = this.computeDouble("hudbtn", !this.matches(dVal16, dVal2, dVal15, dVal4) && !this.Tz ? 0.0 : 1.0, 18.0);
      DrawComponent9.apply(dVal16, dVal2, dVal15, dVal4, dVal4 / 2.0, new DrawData(1.0, 1.0, 1.0, 0.05 + 0.04 * dVal17));
      DrawComponent9.apply(dVal16, dVal2, dVal15, dVal4, dVal4 / 2.0, 1.0, this.Tz ? this.Se.computeAlt(0.6) : Sc);
      DrawComponent9.apply(Sn.get("INTERFACE"), dVal16 + 12.0, dVal2 + 10.0, 16.0, 24.0, 2.0, this.Tz ? this.Se : RY.compute(RZ, dVal17));
      DrawComponent9.computeDouble(drawData2, "HUD", dVal16 + 34.0, dVal2 + drawData2.computeDoubleAlt(dVal4), RY.compute(RZ, dVal17));
      this.apply(dVal16, dVal2, dVal15, dVal4, "hudpage", null, null);
      this.apply(dVal16, dVal2, dVal15, dVal4, "Every HUD element, its options and its key");
      this.apply(dVal13, dVal2, dVal12, dVal4, "JavaScript and block scripts");
      if (QolConfig.get().checkAlt()) {
         DrawData2 drawData22 = DrawData2.compute(11.0, 600);
         String str = "PANIC · modules off";
         DrawComponent9.computeDouble(drawData22, str, d - 24.0 - drawData22.computeDouble(str), dVal2 + dVal4 + 16.0, Sd);
      }

      DrawData2 drawData23 = DrawData2.compute(10.5, 500);
      String str2 = "Click toggle  ·  Right-click settings  ·  Middle-click bind  ·  Shift-click favourite  ·  Ctrl+Z undo  ·  Right Shift close";
      DrawComponent9.computeDouble(drawData23, str2, d / 2.0 - drawData23.computeDouble(str2) / 2.0, e - 14.0, Sa);
   }

   public static double computeDouble(double d) {
      d = computeDoubleSub(d);
      return d * d * d * (d * (d * 6.0 - 15.0) + 10.0);
   }

   public void updateAlt() {
      List list2 = QolConfig.get().getListAlt();

      for (RegistryComponent4 registryComponent4 : (Iterable<RegistryComponent4>)list2) {
         if (!this.SX.contains(registryComponent4)) {
            this.Sq.put(List.of("favrow", registryComponent4), new double[]{0.0, -1.0});
            this.SX.add(registryComponent4);
         }
      }

      this.SX.removeIf(arg -> !list2.contains(arg) && this.computeDoubleNext(arg) < 0.01);
      this.SX.sort(Comparator.comparing(RegistryComponent4::getTextNext, String.CASE_INSENSITIVE_ORDER));
      this.SY = computeDouble(this.computeDouble("favcol", list2.isEmpty() ? 0.0 : 1.0, 7.0));
   }

   public double computeDoubleNext(RegistryComponent4 arg) {
      return computeDouble(this.computeDouble(List.of("favrow", arg), QolConfig.get().matches(arg) ? 1.0 : 0.0, 9.0));
   }

   public void updateExtra() {
      boolean flag = UtilComponent7.check();
      int num = -1;

      for (int num2 = 0; num2 < this.Sp.size(); num2++) {
         if (this.Sp.get(num2).TJAlt().equals("MINEMEN")) {
            num = num2;
            break;
         }
      }

      if (flag && num < 0) {
         List list2 = RegistryComponent.REF.computeListAlt(RegistryMode.REF_11).stream().filter(arg -> !arg.check_10()).toList();
         if (!list2.isEmpty()) {
            this.Sp.add(Math.max(0, this.Sp.size() - 1), new MenuScreen.Entry("MINEMEN", RegistryMode.REF_11.getText(), RegistryMode.REF_11, list2));
         }
      } else if (!flag && num >= 0) {
         this.Sp.remove(num);
      }
   }

   public void apply(double d, double e, double f) {
      this.updateExtra();
      int num = this.Sp.size();
      double dVal = (num - 1 + this.SY) * 210.0 - 12.0;
      double dVal2 = (d - dVal) / 2.0;
      double dVal3 = 166.0;
      double dVal4 = Math.max(120.0, e - dVal3 - 110.0 - 46.0);
      String str = this.SC.getText().trim().toLowerCase(Locale.ROOT);

      for (int num2 = 0; num2 < num; num2++) {
         MenuScreen.Entry mapEntry = this.Sp.get(num2);
         double dVal5 = computeDoubleMain((f - 0.08 - 0.045 * num2) / 0.6);
         if (!(dVal5 <= 0.0)) {
            boolean flag = mapEntry.TI.equals("FAVS");
            if (!flag || !(this.SY < 0.003)) {
               double dVal6 = dVal2 + (num2 - (this.Sp.get(0).TI.equals("FAVS") ? 1.0 - this.SY : 0.0)) * 210.0;
               double dVal7 = dVal3 + 18.0 * (1.0 - dVal5);
               boolean flag2 = !str.isEmpty() || this.SN;
               boolean flag3 = mapEntry.check() || !flag2 || computeList(mapEntry.TL).stream().anyMatch(arg -> this.matches(arg, str));
               double dVal8 = this.computeDouble(mapEntry.TI + ":dim", !flag2 || !mapEntry.check() && flag3 ? 1.0 : 0.35, 14.0);
               DrawComponent9.updateAlt();
               DrawComponent9.apply(dVal5 * dVal8 * (flag ? this.SY : 1.0));
               if (flag) {
                  dVal6 -= 210.0 * (1.0 - this.SY) * 0.5;
                  DrawComponent9.apply(0.86 + 0.14 * this.SY, 0.86 + 0.14 * this.SY, dVal6 + 99.0, dVal7);
                  DrawComponent9.apply(0.0, -14.0 * (1.0 - this.SY));
               }

               if (mapEntry.check()) {
                  this.apply(mapEntry, dVal6, dVal7, dVal4);
               } else {
                  this.apply(mapEntry, dVal6, dVal7, dVal4, str);
               }

               DrawComponent9.updateMain();
            }
         }
      }
   }

   public boolean matches(RegistryComponent4 arg, String string) {
      return this.SN && !arg.check_28() ? false : string.isEmpty() || arg.getTextNext().toLowerCase(Locale.ROOT).contains(string);
   }

   public boolean matchesAlt(RegistryComponent4 arg) {
      return this.Sr.getOrDefault(arg, false);
   }

   public boolean matches(WorldComponent9<?> arg) {
      return this.TB || arg.checkNext() && (!this.SN || arg.checkAlt());
   }

   public double computeDouble(Object object, String string, String string2, String string3, boolean bl, double d, double e) {
      boolean flag = this.Ss.getOrDefault(object, false);
      double dVal = this.computeDouble(List.of(object, "exp"), flag ? 0.0 : 1.0, 12.0);
      this.apply(d, e, 198.0, 46.0, "head", object, null);
      double dVal2 = d + 14.0;
      double dVal3 = e + 10.0;
      DrawComponent9.apply(dVal2, dVal3, 26.0, 26.0, 8.0, this.Se.computeAlt(0.16));
      DrawComponent7 drawComponent7 = Sn.getOrDefault(string, new DrawComponent7().compute(12.0, 12.0, 8.0));
      DrawComponent9.apply(drawComponent7, dVal2 + 6.0, dVal3 + 6.0, 14.0, 24.0, 2.0, this.Se.compute(RY, 0.75));
      DrawData2 drawData2 = DrawData2.compute(13.0, 600);
      DrawComponent9.computeDouble(drawData2, string2, dVal2 + 35.0, e + drawData2.computeDoubleAlt(46.0), RY);
      DrawData2 drawData22 = DrawData2.computeNext(10.5);
      double dVal4 = drawData22.computeDouble(string3) + 12.0;
      double dVal5 = d + 198.0 - 10.0 - 22.0 - 4.0 - dVal4;
      DrawComponent9.apply(dVal5, e + 23.0 - 9.5, dVal4, 19.0, 6.0, bl ? this.Se.computeAlt(0.2) : new DrawData(1.0, 1.0, 1.0, 0.04));
      DrawComponent9.computeDouble(drawData22, string3, dVal5 + 6.0, e + drawData22.computeDoubleAlt(46.0), bl ? this.Se.compute(RY, 0.6) : Sa);
      DrawComponent9.updateAlt();
      double dVal6 = d + 198.0 - 10.0 - 22.0;
      double dVal7 = e + 12.0;
      DrawComponent9.applyAlt((-Math.PI / 2) * (1.0 - dVal), dVal6 + 11.0, dVal7 + 11.0);
      DrawComponent9.apply(Sg, dVal6 + 4.0, dVal7 + 4.0, 14.0, 24.0, 2.2, this.matches(d, e, 198.0, 46.0) ? RZ : Sa);
      DrawComponent9.updateMain();
      if (dVal > 0.01) {
         DrawComponent9.apply(d + 1.0, e + 46.0 - 1.0, 196.0, 1.0, 0.0, Sc.computeAlt(0.07 * dVal));
      }

      return dVal;
   }

   public void applyNext(double d, double e, double f) {
      DrawComponent9.apply(d, e, 198.0, f, 16.0, Sb);
      DrawComponent9.apply(d, e, 198.0, f, 16.0, 1.0, Sc);
      DrawComponent9.apply(d + 16.0, e + 0.5, 166.0, 1.0, 0.0, new DrawData(1.0, 1.0, 1.0, 0.04));
   }

   public void apply(MenuScreen.Entry arg, double d, double e, double f, String string) {
      boolean flag = arg.TI.equals("FAVS");
      double dVal = 12.0;
      List list2 = computeList(arg.TL);

      for (RegistryComponent4 registryComponent4 : (Iterable<RegistryComponent4>)list2) {
         if (this.matches(registryComponent4, string)) {
            dVal += this.computeDoubleAlt(registryComponent4) * (flag ? this.computeDoubleNext(registryComponent4) : 1.0);
         }
      }

      double dVal2 = Math.min(dVal, f);
      Object obj = arg.getObject();
      double dVal3 = this.computeDouble(List.of(obj, "exp"), this.Ss.getOrDefault(obj, false) ? 0.0 : 1.0, 12.0);
      double dVal4 = 46.0 + dVal2 * dVal3;
      this.applyNext(d, e, dVal4);
      long longVal2 = arg.TL.stream().filter(RegistryComponent4::check_36).count();
      this.computeDouble(obj, arg.TI, arg.TJ, longVal2 > 0L ? longVal2 + "/" + arg.TL.size() : String.valueOf(arg.TL.size()), longVal2 > 0L, d, e);
      if (!(dVal3 <= 0.01)) {
         double[] dValArr = this.St.computeIfAbsent(obj, object -> new double[2]);
         dValArr[0] = Math.max(0.0, Math.min(dValArr[0], Math.max(0.0, dVal - dVal2)));
         dValArr[1] += (dValArr[0] - dValArr[1]) * (1.0 - Math.exp(-this.SB * 16.0));
         double dVal5 = e + 46.0;
         double dVal6 = dVal4 - 46.0;
         this.apply(d, dVal5, 198.0, dVal6, "body", obj, new double[]{dVal, dVal2});
         DrawComponent9.updateAlt();
         DrawComponent9.applyAlt(d, dVal5, 198.0, dVal6);
         this.SU = dVal5;
         this.SV = dVal5 + dVal6;
         double dVal7 = dVal5 + 6.0 - dValArr[1];

         for (RegistryComponent4 registryComponent42 : (Iterable<RegistryComponent4>)list2) {
            if (this.matches(registryComponent42, string)) {
               double dVal8 = flag ? this.computeDoubleNext(registryComponent42) : 1.0;
               double dVal9 = registryComponent42.check_10() && list2.contains(registryComponent42.get_41()) ? 12.0 : 0.0;
               double dVal10 = this.computeDoubleAlt(registryComponent42) * dVal8;
               if (dVal7 + dVal10 > dVal5 && dVal7 < dVal5 + dVal6) {
                  if (dVal8 < 0.999) {
                     DrawComponent9.updateAlt();
                     DrawComponent9.applyAlt(d, dVal7, 198.0, dVal10);
                     DrawComponent9.apply(dVal8);
                     DrawComponent9.apply(-16.0 * (1.0 - dVal8), 0.0);
                     this.apply(registryComponent42, d + 6.0 + dVal9, dVal7, 186.0 - dVal9, dVal5, dVal6, !string.isEmpty());
                     DrawComponent9.updateMain();
                  } else {
                     this.apply(registryComponent42, d + 6.0 + dVal9, dVal7, 186.0 - dVal9, dVal5, dVal6, !string.isEmpty());
                  }

                  if (dVal9 > 0.0) {
                     DrawComponent9.apply(d + 6.0 + 4.0, dVal7 + 3.0, 1.5, dVal10 - 6.0, 0.75, new DrawData(1.0, 1.0, 1.0, 0.1));
                  }
               }

               dVal7 += dVal10;
            }
         }

         this.SU = -1.0E9;
         this.SV = 1.0E9;
         DrawComponent9.updateMain();
         if (dVal > dVal2 + 1.0) {
            double dVal11 = Math.max(24.0, dVal6 * dVal2 / dVal);
            double dVal12 = dVal5 + (dVal6 - dVal11) * (dValArr[1] / (dVal - dVal2));
            DrawComponent9.apply(d + 198.0 - 5.0, dVal12, 3.0, dVal11, 1.5, new DrawData(1.0, 1.0, 1.0, 0.12));
         }
      }
   }

   public static List<RegistryComponent4> computeList(List<RegistryComponent4> list) {
      LinkedHashSet set = new LinkedHashSet();

      for (RegistryComponent4 registryComponent4 : list) {
         set.add(registryComponent4);
         set.addAll(registryComponent4.getListExtra().stream().sorted(Comparator.comparing(RegistryComponent4::getTextNext, String.CASE_INSENSITIVE_ORDER)).toList());
      }

      return new ArrayList<>(set);
   }

   public double computeDoubleAlt(RegistryComponent4 arg) {
      double dVal = this.computeDouble(List.of(arg, "open"), this.matchesAlt(arg) ? 1.0 : 0.0, 12.0);
      return 34.0 + this.computeDouble(arg) * dVal + 2.0;
   }

   public double computeDouble(RegistryComponent4 arg) {
      double dVal = 62.0;
      if (QolConfig.getText() != null && QolConfig.get().checkMain()) {
         dVal += 24.0;
      }

      String str = null;

      for (WorldComponent9 worldComponent9 : arg.getListMain()) {
         if (this.matches(worldComponent9)) {
            if (worldComponent9.getTextSub() != null && !worldComponent9.getTextSub().equals(str)) {
               dVal += 18.0;
            }

            str = worldComponent9.getTextSub();
            dVal += computeDouble(worldComponent9) + 9.0;
         }
      }

      return dVal;
   }

   public static double computeDouble(WorldComponent9<?> arg) {
      if (!(arg instanceof WorldComponent10) && !(arg instanceof WorldComponent7)) {
         if (arg instanceof WorldComponent12 worldComponent12 && worldComponent12.getList().size() <= 3) {
            return 42.0;
         } else {
            return arg instanceof WorldComponent5 ? 44.0 : 18.0;
         }
      } else {
         return 30.0;
      }
   }

   public void apply(RegistryComponent4 arg, double d, double e, double f, double g, double h, boolean bl) {
      boolean flag = arg.check_36();
      double dVal = this.computeDouble(List.of(arg, "open"), this.matchesAlt(arg) ? 1.0 : 0.0, 12.0);
      double dVal2 = this.computeDouble(List.of(arg, "on"), flag ? 1.0 : 0.0, 16.0);
      boolean flag2 = e + 34.0 > g && e < g + h;
      boolean flag3 = flag2 && this.matches(d, Math.max(e, g), f, Math.min(e + 34.0, g + h) - Math.max(e, g));
      double dVal3 = this.computeDouble(List.of(arg, "hov"), flag3 ? 1.0 : 0.0, 18.0);
      double dVal4 = 34.0 + this.computeDouble(arg) * dVal;
      if (dVal > 0.01) {
         DrawComponent9.apply(d, e, f, dVal4, 9.0, new DrawData(1.0, 1.0, 1.0, 0.03 * dVal));
      }

      DrawComponent9.apply(d, e, f, 34.0, 9.0, new DrawData(1.0, 1.0, 1.0, 0.045 * dVal3));
      if (flag && !this.Tb.getOrDefault(arg, flag)) {
         this.Ta.put(arg, System.nanoTime());
      }

      this.Tb.put(arg, flag);
      double dVal5 = Math.max(0.0, 16.0 * this.computeDouble(List.of(arg, "bar"), flag ? 1.0 : 0.0));
      if (dVal5 > 0.3) {
         DrawComponent9.apply(d + 1.0, e + 17.0 - dVal5 / 2.0 - 2.0, 7.0, dVal5 + 4.0, 3.5, this.Se.computeAlt(0.22 * dVal2));
         DrawComponent9.apply(d + 3.0, e + 17.0 - dVal5 / 2.0, 3.0, dVal5, 1.5, this.Se);
      }

      Long longObj = this.Ta.get(arg);
      if (longObj != null) {
         double dVal6 = (System.nanoTime() - longObj) / 1.0E9 / 0.5;
         if (dVal6 >= 1.0) {
            this.Ta.remove(arg);
         } else {
            double dVal7 = computeDoubleMain(dVal6);
            DrawComponent9.apply(
               d + 4.5 - 6.0 * dVal7, e + 17.0 - 8.0 - 6.0 * dVal7, 3.0 + 12.0 * dVal7, 16.0 + 12.0 * dVal7, 6.0, this.Se.computeAlt(0.35 * (1.0 - dVal7))
            );
            DrawComponent9.apply(d, e, f, 34.0, 9.0, this.Se.computeAlt(0.1 * (1.0 - dVal7)));
         }
      }

      DrawData2 drawData2 = DrawData2.compute(12.5, flag ? 600 : 500);
      DrawData drawData = this.Se.compute(RY, 0.6).compute(RY.compute(RZ, Math.max(dVal2, bl ? 1.0 : 0.0)), dVal2);
      boolean flag4 = QolConfig.get().matches(arg);
      boolean flag5 = QolConfig.get().matches(arg, QolConfig.getText());
      double dVal8 = 46.0;
      String str = arg.getInt() > 0 && arg.getInt() != -1 ? kuro.core.world.WorldComponent.formatText(arg.getInt()) : null;
      boolean flag6 = this.SF == arg;
      String str2 = flag6 ? "..." : str;
      DrawData2 drawData22 = DrawData2.computeNext(9.5);
      double dVal9 = str2 == null ? 0.0 : drawData22.computeDouble(str2) + 10.0;
      DrawComponent9.computeDouble(
         drawData2,
         drawData2.formatText(arg.getTextNext(), f - 12.0 - 3.0 * dVal2 - dVal8 - dVal9 - 6.0),
         d + 12.0 + 3.0 * dVal2,
         e + drawData2.computeDoubleAlt(34.0),
         flag5 ? Sa : drawData
      );
      double dVal10 = d + f - 22.0 - 2.0 - 18.0;
      double dVal11 = e + 9.0;
      boolean flag7 = this.matches(dVal10, dVal11, 16.0, 16.0);
      if (flag4 || flag3) {
         DrawComponent9.apply(Sj, dVal10 + 1.0, dVal11 + 1.0, 14.0, 24.0, 2.0, flag4 ? this.Se : (flag7 ? RZ : Sa.computeAlt(0.25)));
      }

      if (str2 != null) {
         double dVal12 = d + f - dVal8 - dVal9;
         double dVal13 = e + 17.0 - 8.0;
         double dVal14 = flag6 ? 0.06 + 0.06 * Math.sin(System.nanoTime() / 1.0E9 * Math.PI * 2.0) : 0.0;
         DrawComponent9.apply(dVal12, dVal13, dVal9, 16.0, 5.0, new DrawData(1.0, 1.0, 1.0, dVal14));
         DrawComponent9.apply(dVal12, dVal13, dVal9, 16.0, 5.0, 1.0, flag6 ? new DrawData(1.0, 1.0, 1.0, 0.5) : Sc);
         DrawComponent9.computeDouble(drawData22, str2, dVal12 + 5.0, dVal13 + drawData22.computeDoubleAlt(16.0), flag6 ? RY : Sa);
      }

      double dVal15 = d + f - 22.0 - 2.0;
      double dVal16 = e + 6.0;
      boolean flag8 = this.matches(dVal15, dVal16, 22.0, 22.0);
      if (flag8) {
         DrawComponent9.apply(dVal15, dVal16, 22.0, 22.0, 6.0, new DrawData(1.0, 1.0, 1.0, 0.06));
      }

      DrawComponent9.updateAlt();
      DrawComponent9.applyAlt((Math.PI / 2) * dVal, dVal15 + 11.0, dVal16 + 11.0);
      DrawComponent9.apply(Sh, dVal15 + 4.5, dVal16 + 4.5, 13.0, 24.0, 2.2, !(dVal > 0.5) && !flag8 ? Sa : RY);
      DrawComponent9.updateMain();
      if (flag2) {
         this.apply(d, e, f, 34.0, "mod", arg, null);
         this.apply(dVal15, dVal16, 22.0, 22.0, "more", arg, null);
         this.apply(dVal10, dVal11, 16.0, 16.0, "fav", arg, null);
         String str3 = arg.getText();
         if (flag5) {
            str3 = "Kept off on this server" + (str3 != null && !str3.isBlank() ? " · " + str3 : "");
         }

         this.apply(d, e, f - 46.0, 34.0, str3);
      }

      if (dVal > 0.01) {
         DrawComponent9.updateAlt();
         if (arg == this.Th && dVal > 0.5 && Tg.contains(arg.getClass())) {
            this.Ti = d;
            this.Tj = e;
            this.Tk = f;
            this.Tl = this.Su;
         }

         DrawComponent9.applyAlt(d, e + 34.0, f, this.computeDouble(arg) * dVal);
         DrawComponent9.apply(dVal);
         this.apply(arg, d + 12.0, e + 34.0 + 4.0, f - 22.0);
         DrawComponent9.updateMain();
      }
   }

   public void apply(RegistryComponent4 arg, double d, double e, double f) {
      DrawData2 drawData2 = DrawData2.compute(11.5, 500);
      this.apply(drawData2, "Keybind", d, e);
      boolean flag = this.SF == arg;
      String str = flag ? "press a key" : (arg.getInt() > 0 && arg.getInt() != -1 ? kuro.core.world.WorldComponent.formatText(arg.getInt()) : "None");
      double dVal = this.computeDouble(str, d + f, e, flag, "bind", arg);
      this.computeDouble(arg.checkCore() ? "Hold" : "Toggle", d + f - dVal - 4.0, e, arg.checkCore(), "hold", arg);
      this.apply(d, e, f * 0.4, 18.0, "Toggle flips the module on each press; Hold keeps it on only while the key is down");
      e += 24.0;
      this.apply(drawData2, "Favourite", d, e);
      this.computeDouble(QolConfig.get().matches(arg) ? "Starred" : "Star", d + f, e, QolConfig.get().matches(arg), "fav", arg);
      e += 24.0;
      String str2 = QolConfig.getText();
      if (str2 != null && QolConfig.get().checkMain()) {
         boolean flag2 = QolConfig.get().matches(arg, str2);
         this.apply(drawData2, "This server", d, e);
         this.computeDouble(flag2 ? "Kept off" : "Allowed", d + f, e, flag2, "block", arg);
         this.apply(d, e, f * 0.5, 18.0, "Keep " + arg.getTextNext() + " off on " + str2 + " (it turns itself off here)");
         e += 24.0;
      }

      e += 9.0;
      this.apply(arg.getListMain(), d, e, f);
   }

   public void apply(List<WorldComponent9<?>> list, double d, double e, double f) {
      DrawData2 drawData2 = DrawData2.compute(11.5, 500);
      String str = null;

      for (WorldComponent9 worldComponent9 : list) {
         if (this.matches(worldComponent9)) {
            String str2 = worldComponent9.getTextSub();
            if (str2 != null && !str2.equals(str)) {
               DrawData2 drawData22 = DrawData2.compute(9.5, 700);
               DrawComponent9.computeDouble(drawData22, str2.toUpperCase(Locale.ROOT), d, e + 10.0, Sa);
               DrawComponent9.apply(
                  d + drawData22.computeDouble(str2.toUpperCase(Locale.ROOT)) + 6.0,
                  e + 6.0,
                  Math.max(0.0, f - drawData22.computeDouble(str2.toUpperCase(Locale.ROOT)) - 6.0),
                  1.0,
                  0.0,
                  Sc
               );
               e += 18.0;
            }

            str = str2;
            double dVal = computeDouble(worldComponent9);
            String str3 = worldComponent9.getTextNext();
            if (str3 != null && !str3.isBlank()) {
               this.apply(d, e, f * 0.55, 16.0, str3);
            }

            if (worldComponent9.checkAlt()) {
               DrawComponent9.apply(d - 5.0, e + 7.0, 2.0, this.Se.computeAlt(0.8));
            }

            if (worldComponent9 instanceof WorldComponent2 worldComponent2) {
               this.apply(drawData2, worldComponent9.getTextAlt(), d, e);
               this.computeDouble("Open ›", d + f, e, false, "bool", worldComponent2);
            } else if (worldComponent9 instanceof WorldComponent8 worldComponent8) {
               this.apply(drawData2, worldComponent9.getTextAlt(), d, e);
               this.apply(worldComponent8, d + f - 28.0, e + 1.0);
            } else if (worldComponent9 instanceof WorldComponent10 worldComponent10) {
               this.apply(drawData2, worldComponent9.getTextAlt(), d, e);
               DrawData2 drawData23 = DrawData2.computeNext(10.5);
               String str4 = this.SP == worldComponent10 ? this.SH + (checkAlt() ? "|" : "") : formatText(worldComponent10.getDoubleMain(), worldComponent10.getDouble()) + worldComponent10.getText();
               this.apply(drawData23, str4, d + f, e, worldComponent10);
               double dVal2 = (worldComponent10.getDoubleMain() - worldComponent10.getDoubleNext()) / Math.max(1.0E-9, worldComponent10.getDoubleAlt() - worldComponent10.getDoubleNext());
               this.apply(worldComponent10, d, e + 16.0, f, dVal2, -1.0);
            } else if (worldComponent9 instanceof WorldComponent7 worldComponent7) {
               this.apply(drawData2, worldComponent9.getTextAlt(), d, e);
               DrawData2 drawData24 = DrawData2.computeNext(10.5);
               String str5 = this.SH + (checkAlt() ? "|" : "");
               String str6 = formatText(worldComponent7.getDouble(), worldComponent7.getDoubleExtra());
               String str7 = formatText(worldComponent7.getDoubleMain(), worldComponent7.getDoubleExtra());
               String str8 = this.SP != worldComponent7 ? str6 + " - " + str7 : (this.SL ? str6 + " - " + str5 : str5 + " - " + str7);
               this.apply(drawData24, str8, d + f, e, worldComponent7);
               double dVal3 = Math.max(1.0E-9, worldComponent7.getDoubleAlt() - worldComponent7.getDoubleNext());
               this.apply(worldComponent7, d, e + 16.0, f, (worldComponent7.getDoubleMain() - worldComponent7.getDoubleNext()) / dVal3, (worldComponent7.getDouble() - worldComponent7.getDoubleNext()) / dVal3);
            } else if (worldComponent9 instanceof WorldComponent12 worldComponent12) {
               if (worldComponent12.getList().size() <= 3) {
                  this.apply(drawData2, worldComponent9.getTextAlt(), d, e);
                  this.apply(worldComponent12, d, e + 18.0, f);
               } else {
                  this.apply(drawData2, worldComponent9.getTextAlt(), d, e);
                  this.computeDouble(worldComponent12.getTextMain() + " ›", d + f, e, this.Tc == worldComponent12, "dropdown", worldComponent12);
                  if (this.Tc == worldComponent12) {
                     this.Td = d + f;
                     this.Te = e + 21.0;
                     this.Tf = this.Su;
                  }
               }
            } else if (worldComponent9 instanceof WorldComponent3 worldComponent3) {
               this.apply(drawData2, worldComponent9.getTextAlt(), d, e);
               this.computeDouble("‹ " + worldComponent3.getEnum() + " ›", d + f, e, false, "cycle", worldComponent3);
            } else if (worldComponent9 instanceof kuro.core.world.WorldComponent worldComponent) {
               this.apply(drawData2, worldComponent9.getTextAlt(), d, e);
               boolean flag = this.SF == worldComponent;
               this.computeDouble(flag ? "press a key" : worldComponent.getText(), d + f, e, flag, "bind", worldComponent);
            } else if (worldComponent9 instanceof WorldComponent6 worldComponent6) {
               this.apply(drawData2, worldComponent9.getTextAlt(), d, e);
               ClickGUIModule clickGUIModule = RegistryComponent.REF.compute(ClickGUIModule.class);
               TargetModule targetModule = RegistryComponent.REF.compute(TargetModule.class);
               int num = clickGUIModule != null && worldComponent6 == clickGUIModule.refAlt
                  ? clickGUIModule.getIntAlt()
                  : (targetModule != null && worldComponent6 == targetModule.refNext ? targetModule.getIntAlt() : worldComponent6.getInteger());
               this.apply(d, e - 2.0, f, 20.0, "color", worldComponent6, null);
               DrawData drawData = new DrawData((num >> 16 & 0xFF) / 255.0, (num >> 8 & 0xFF) / 255.0, (num & 0xFF) / 255.0, 1.0);
               DrawComponent9.apply(d + f - 8.0, e + 8.0, 7.0, drawData);
               DrawComponent9.apply(d + f - 8.0, e + 8.0, 7.0, 1.0, new DrawData(1.0, 1.0, 1.0, 0.25));
               DrawData2 drawData25 = DrawData2.computeNext(10.0);
               String str9 = String.format("#%06X", num & 16777215);
               DrawComponent9.computeDouble(drawData25, str9, d + f - 20.0 - drawData25.computeDouble(str9), e + 12.0, Sa);
            } else if (worldComponent9 instanceof WorldComponent5 worldComponent5) {
               this.apply(drawData2, worldComponent9.getTextAlt(), d, e);
               boolean flag2 = this.SG == worldComponent5;
               String str10 = flag2 ? this.SH + (checkAlt() ? "|" : "") : worldComponent5.getText();
               double dVal4 = e + 18.0;
               DrawComponent9.apply(d, dVal4, f, 24.0, 7.0, new DrawData(0.0, 0.0, 0.0, flag2 ? 0.35 : 0.25));
               DrawComponent9.apply(d, dVal4, f, 24.0, 7.0, 1.0, flag2 ? new DrawData(1.0, 1.0, 1.0, 0.35) : Sc);
               DrawData2 drawData26 = DrawData2.compute(11.5, 500);
               DrawComponent9.computeDouble(drawData26, drawData26.formatText(str10, f - 14.0), d + 7.0, dVal4 + drawData26.computeDoubleAlt(24.0), RY);
               this.apply(d, dVal4, f, 24.0, "edit", worldComponent5, null);
            } else {
               this.apply(drawData2, worldComponent9.getTextAlt(), d, e);
            }

            e += dVal + 9.0;
         }
      }
   }

   public static boolean checkAlt() {
      return System.nanoTime() / 500000000L % 2L == 0L;
   }

   public static String formatText(double d, double e) {
      if (e >= 1.0) {
         return String.valueOf(Math.round(d));
      }

      int num = e >= 0.1 ? 1 : 2;
      return String.format(Locale.ROOT, "%." + num + "f", d);
   }

   public void apply(DrawData2 arg, String string, double d, double e) {
      DrawComponent9.computeDouble(arg, string, d, e + 11.0, RZ);
   }

   public void apply(DrawData2 arg, String string, double d, double e, WorldComponent9<?> arg2) {
      double dVal = arg.computeDouble(string);
      double dVal2 = d - dVal;
      boolean flag = this.SP == arg2;
      boolean flag2 = this.matches(dVal2 - 4.0, e - 1.0, dVal + 8.0, 16.0);
      if (flag || flag2) {
         DrawComponent9.apply(dVal2 - 4.0, e - 1.0, dVal + 8.0, 16.0, 4.0, new DrawData(1.0, 1.0, 1.0, flag ? 0.12 : 0.06));
      }

      if (flag) {
         DrawComponent9.apply(dVal2 - 4.0, e - 1.0, dVal + 8.0, 16.0, 4.0, 1.0, this.Se.computeAlt(0.6));
      }

      DrawComponent9.computeDouble(arg, string, dVal2, e + 11.0, RY);
      this.apply(dVal2 - 4.0, e - 1.0, dVal + 8.0, 16.0, "num", arg2, null);
      if (!flag) {
         this.apply(dVal2 - 4.0, e - 1.0, dVal + 8.0, 16.0, "Click to type a value");
      }
   }

   public void apply(double d, double e, double f, double g, String string) {
      if (string != null && !string.isBlank()) {
         double dVal = Math.max(e, this.SU);
         double dVal2 = Math.min(e + g, this.SV);
         if (dVal2 > dVal) {
            this.SR.add(new MenuScreen.Entry2(d, dVal, f, dVal2 - dVal, string));
         }
      }
   }

   public double computeDouble(String string, double d, double e, boolean bl, String string2, Object object) {
      DrawData2 drawData2 = DrawData2.computeNext(10.0);
      double dVal = drawData2.computeDouble(string) + 12.0;
      double dVal2 = d - dVal;
      boolean flag = this.matches(dVal2, e, dVal, 18.0);
      DrawComponent9.apply(dVal2, e, dVal, 18.0, 6.0, new DrawData(1.0, 1.0, 1.0, bl ? 0.12 : (flag ? 0.09 : 0.05)));
      DrawComponent9.apply(dVal2, e, dVal, 18.0, 6.0, 1.0, bl ? new DrawData(1.0, 1.0, 1.0, 0.5) : Sc);
      DrawComponent9.computeDouble(drawData2, string, dVal2 + 6.0, e + drawData2.computeDoubleAlt(18.0), !bl && !flag ? RZ : RY);
      this.apply(dVal2, e, dVal, 18.0, string2, object, null);
      return dVal;
   }

   public void apply(WorldComponent8 arg, double d, double e) {
      double dVal = this.computeDouble(arg, arg.getBoolean() ? 1.0 : 0.0, 14.0);
      double dVal2 = this.computeDouble(List.of(arg, "knob"), arg.getBoolean() ? 1.0 : 0.0);
      DrawComponent9.apply(d, e, 28.0, 16.0, 8.0, this.Se.compute(new DrawData(1.0, 1.0, 1.0, 0.12), dVal));
      double dVal3 = d + 2.0 + 12.0 * dVal2;
      double dVal4 = Math.min(3.0, Math.abs(this.SZ.get(List.of(arg, "knob"))[1]) * 0.03);
      DrawData drawData = this.Sf.compute(new DrawData(1.0, 1.0, 1.0, 0.7), dVal);
      DrawComponent9.apply(dVal3 - dVal4 / 2.0, e + 2.0, 12.0 + dVal4, 12.0, 6.0, drawData);
      this.apply(d - 4.0, e - 3.0, 36.0, 22.0, "bool", arg, null);
   }

   public void apply(WorldComponent9<?> arg, double d, double e, double f, double g, double h) {
      g = computeDoubleSub(g);
      boolean flag = this.SI != null && this.SI.TR == arg;
      boolean flag2 = this.matches(d, e - 4.0, f, 22.0) || flag;
      double dVal = this.computeDouble(List.of(arg, "sl"), flag2 ? 1.0 : 0.0, 16.0);
      DrawComponent9.apply(d, e + 6.0, f, 2.0, 1.0, new DrawData(1.0, 1.0, 1.0, 0.12));
      double dVal2 = h < 0.0 ? 0.0 : computeDoubleSub(h);
      DrawComponent9.apply(d + f * dVal2, e + 6.0, f * (g - dVal2), 2.0, 1.0, this.Se);

      for (double dVal3 : h < 0.0 ? new double[]{g} : new double[]{dVal2, g}) {
         double dVal4 = d + f * dVal3;
         DrawComponent9.apply(dVal4, e + 7.0, 5.0 + 2.5 * dVal, this.Se.computeAlt(0.16 + 0.06 * dVal));
         DrawComponent9.apply(dVal4, e + 7.0, 5.0 * (1.0 + 0.1 * dVal), DrawData.asL);
      }

      this.apply(d - 6.0, e - 4.0, f + 12.0, 22.0, "slider", arg, new double[]{d, f});
   }

   public void apply(WorldComponent12 arg, double d, double e, double f) {
      List list2 = arg.getList();
      int num = list2.size();
      int num2 = arg.getInt();
      DrawComponent9.apply(d, e, f, 24.0, 8.0, new DrawData(1.0, 1.0, 1.0, 0.05));
      double dVal = (f - 4.0 - 2 * (num - 1)) / num;
      double dVal2 = Math.max(-0.15, Math.min(num - 0.85, this.computeDouble(List.of(arg, "seg"), num2)));
      DrawComponent9.apply(d + 2.0 + dVal2 * (dVal + 2.0), e + 2.0, dVal, 20.0, 6.0, this.Se);
      DrawData2 drawData2 = DrawData2.compute(10.5, 600);
      int num3 = -1;

      for (int num4 = 0; num4 < num; num4++) {
         double dVal3 = d + 2.0 + num4 * (dVal + 2.0);
         double dVal4 = computeDoubleSub(1.0 - Math.abs(dVal2 - num4));
         String str = drawData2.formatText((String)list2.get(num4), dVal - 6.0);
         DrawData drawData = dVal4 > 0.5 ? this.Sf : Sa;
         DrawComponent9.computeDouble(drawData2, str, dVal3 + dVal / 2.0 - drawData2.computeDouble(str) / 2.0, e + drawData2.computeDoubleAlt(24.0), drawData);
         this.apply(dVal3, e, dVal, 24.0, "seg", arg, num4);
         if (this.matches(dVal3, e, dVal, 24.0)) {
            num3 = num4;
         }
      }

      if (num3 >= 0) {
         String str2 = (String)list2.get(num3);
         double dVal5 = drawData2.computeDouble(str2) + 12.0;
         if (dVal5 > dVal) {
            double dVal6 = d + 2.0 + num3 * (dVal + 2.0);
            double dVal7 = Math.clamp(dVal6 + dVal / 2.0 - dVal5 / 2.0, d - 16.0, d + f + 16.0 - dVal5);
            DrawComponent9.apply(dVal7, e + 2.0, dVal5, 20.0, 6.0, this.Se);
            DrawComponent9.computeDouble(drawData2, str2, dVal7 + dVal5 / 2.0 - drawData2.computeDouble(str2) / 2.0, e + drawData2.computeDoubleAlt(24.0), this.Sf);
         }
      }
   }

   public void apply(MenuScreen.Entry arg, double d, double e, double f) {
      kuro.hud.widget.WidgetComponent4 widgetComponent4 = kuro.hud.widget.WidgetComponent4.get();
      List list2 = widgetComponent4.getList();
      String str = widgetComponent4.getTextMain();
      String str2 = QolConfig.get().checkNext() ? QolConfig.getText() : null;
      List list3 = QolConfig.get().getList();
      double dVal = 12.0 + list2.size() * 34 + 17.0 + 32.0 + 6.0 + 30.0 + 6.0 + 30.0 + 36.0 + (str2 != null ? 36 : 0) + 17.0 + 20.0 + list3.size() * 30 + 36.0;
      double dVal2 = Math.min(dVal, f);
      double dVal3 = this.computeDouble(List.of("CONFIGS", "exp"), this.Ss.getOrDefault("CONFIGS", false) ? 0.0 : 1.0, 12.0);
      double dVal4 = 46.0 + dVal2 * dVal3;
      this.applyNext(d, e, dVal4);
      this.computeDouble("CONFIGS", "CONFIGS", "Configs", String.valueOf(list2.size()), false, d, e);
      if (!(dVal3 <= 0.01)) {
         double[] dValArr = this.St.computeIfAbsent("CONFIGS", object -> new double[2]);
         dValArr[0] = Math.max(0.0, Math.min(dValArr[0], Math.max(0.0, dVal - dVal2)));
         dValArr[1] += (dValArr[0] - dValArr[1]) * (1.0 - Math.exp(-this.SB * 16.0));
         this.apply(d, e + 46.0, 198.0, dVal4 - 46.0, "body", "CONFIGS", new double[]{dVal, dVal2});
         DrawComponent9.updateAlt();
         DrawComponent9.applyAlt(d, e + 46.0, 198.0, dVal4 - 46.0);
         this.SU = e + 46.0;
         this.SV = e + dVal4;
         double dVal5 = d + 6.0;
         double dVal6 = 186.0;
         double dVal7 = e + 46.0 + 6.0 - dValArr[1];
         DrawData2 drawData2 = DrawData2.compute(12.5, 500);
         DrawData2 drawData22 = DrawData2.compute(12.5, 600);

         for (String str3 : (Iterable<String>)list2) {
            boolean flag = str3.equals(str);
            boolean flag2 = this.matches(dVal5, dVal7, dVal6, 32.0);
            double dVal8 = this.computeDouble("cfg:" + str3, flag2 ? 1.0 : 0.0, 18.0);
            DrawComponent9.apply(dVal5, dVal7, dVal6, 32.0, 9.0, new DrawData(1.0, 1.0, 1.0, flag ? 0.07 : 0.045 * dVal8));
            DrawComponent9.apply(dVal5 + 13.0, dVal7 + 16.0, 3.0, flag ? this.Se : new DrawData(1.0, 1.0, 1.0, 0.2));
            if (flag) {
               DrawComponent9.apply(dVal5 + 13.0, dVal7 + 16.0, 7.0, this.Se.computeAlt(0.14));
            }

            boolean flag3 = str2 != null && str3.equals(QolConfig.get().formatText(str2));
            DrawComponent9.computeDouble(
               flag ? drawData22 : drawData2,
               drawData2.formatText(str3, dVal6 - (flag3 ? 70 : 40)),
               dVal5 + 24.0,
               dVal7 + drawData2.computeDoubleAlt(32.0),
               flag ? RY : RY.compute(RZ, dVal8)
            );
            if (flag3) {
               DrawData2 drawData23 = DrawData2.computeNext(9.0);
               DrawComponent9.computeDouble(drawData23, "AUTO", dVal5 + dVal6 - 10.0 - drawData23.computeDouble("AUTO"), dVal7 + drawData23.computeDoubleAlt(32.0), this.Se);
               this.apply(dVal5, dVal7, dVal6, 32.0, "Loads automatically on " + str2);
            }

            if (dVal7 + 32.0 > this.SU && dVal7 < this.SV) {
               this.apply(dVal5, dVal7, dVal6, 32.0, "cfg", str3, null);
            }

            dVal7 += 34.0;
         }

         DrawComponent9.apply(dVal5 + 4.0, dVal7 + 8.0, dVal6 - 8.0, 1.0, 0.0, Sc);
         dVal7 += 17.0;
         DrawComponent9.apply(dVal5, dVal7, dVal6, 32.0, 9.0, new DrawData(0.0, 0.0, 0.0, this.SD ? 0.35 : 0.25));
         DrawComponent9.apply(dVal5, dVal7, dVal6, 32.0, 9.0, 1.0, this.SD ? new DrawData(1.0, 1.0, 1.0, 0.35) : Sc);
         DrawData2 drawData24 = DrawData2.compute(12.0, 500);
         String str4 = this.SE.length() == 0 && !this.SD ? "Config name" : this.SE + (this.SD && checkAlt() ? "|" : "");
         DrawComponent9.computeDouble(
            drawData24, drawData24.formatText(str4, dVal6 - 20.0), dVal5 + 10.0, dVal7 + drawData24.computeDoubleAlt(32.0), this.SE.length() == 0 && !this.SD ? Sa : RY
         );
         if (dVal7 + 32.0 > this.SU && dVal7 < this.SV) {
            this.apply(dVal5, dVal7, dVal6, 32.0, "name", null, null);
         }

         dVal7 += 38.0;
         double dVal9 = (dVal6 - 6.0) / 2.0;
         this.apply("Save", dVal5, dVal7, dVal9, true, false, "save");
         this.apply("Load", dVal5 + dVal9 + 6.0, dVal7, dVal9, false, false, "load");
         dVal7 += 36.0;
         this.apply("Delete", dVal5, dVal7, dVal9, false, true, "delete");
         this.apply("Compare", dVal5 + dVal9 + 6.0, dVal7, dVal9, false, false, "compare");
         this.apply(dVal5 + dVal9 + 6.0, dVal7, dVal9, 30.0, "Shows every difference between the active config and the one named above");
         dVal7 += 36.0;
         this.apply("Copy code", dVal5, dVal7, dVal9, false, false, "share");
         this.apply(dVal5, dVal7, dVal9, 30.0, "Copies the active config as a code to share");
         this.apply("Paste code", dVal5 + dVal9 + 6.0, dVal7, dVal9, false, false, "paste");
         this.apply(dVal5 + dVal9 + 6.0, dVal7, dVal9, 30.0, "Imports a config code from your clipboard and loads it");
         if (str2 != null) {
            dVal7 += 36.0;
            boolean flag4 = str.equals(QolConfig.get().formatText(str2));
            this.apply(flag4 ? "Auto-load: on" : "Auto-load here", dVal5, dVal7, dVal6, false, false, "autoserver");
            this.apply(
               dVal5, dVal7, dVal6, 30.0, flag4 ? "Stop loading " + str + " when you join " + str2 : "Load " + str + " every time you join " + str2
            );
         }

         dVal7 += 40.0;
         DrawComponent9.apply(dVal5 + 4.0, dVal7, dVal6 - 8.0, 1.0, 0.0, Sc);
         dVal7 += 13.0;
         DrawData2 drawData25 = DrawData2.compute(10.5, 600);
         DrawComponent9.computeDouble(drawData25, "HUD LAYOUTS", dVal5 + 4.0, dVal7 + 12.0, Sa);
         dVal7 += 20.0;

         for (String str5 : (Iterable<String>)list3) {
            boolean flag5 = this.matches(dVal5, dVal7, dVal6, 28.0);
            DrawComponent9.apply(dVal5, dVal7, dVal6, 28.0, 9.0, new DrawData(1.0, 1.0, 1.0, flag5 ? 0.06 : 0.03));
            DrawComponent9.computeDouble(drawData2, drawData2.formatText(str5, dVal6 - 20.0), dVal5 + 10.0, dVal7 + drawData2.computeDoubleAlt(28.0), flag5 ? RY : RZ);
            if (dVal7 + 28.0 > this.SU && dVal7 < this.SV) {
               this.apply(dVal5, dVal7, dVal6, 28.0, "layout", str5, null);
            }

            this.apply(dVal5, dVal7, dVal6, 28.0, "Click to load · right-click to delete");
            dVal7 += 30.0;
         }

         this.apply("Save HUD layout", dVal5, dVal7, dVal6, false, false, "savelayout");
         this.apply(dVal5, dVal7, dVal6, 30.0, "Saves where your HUD elements are, under the name above");
         this.SU = -1.0E9;
         this.SV = 1.0E9;
         DrawComponent9.updateMain();
      }
   }

   public void apply(String string, double d, double e, double f, boolean bl, boolean bl2, String string2) {
      boolean flag = this.matches(d, e, f, 30.0);
      double dVal = this.computeDouble("btn:" + string2, flag ? 1.0 : 0.0, 18.0);
      DrawData drawData = bl
         ? new DrawData(0.0, 0.0, 0.0, 1.0).compute(this.Se, 0.09 * dVal)
         : (bl2 ? new DrawData(1.0, 0.36470588235294116, 0.4235294117647059, 0.06 + 0.06 * dVal) : new DrawData(1.0, 1.0, 1.0, 0.05 + 0.05 * dVal));
      DrawComponent9.apply(d, e, f, 30.0, 9.0, drawData);
      if (!bl) {
         DrawComponent9.apply(d, e, f, 30.0, 9.0, 1.0, bl2 ? Sd.computeAlt(0.18) : new DrawData(1.0, 1.0, 1.0, 0.07 + 0.05 * dVal));
      }

      DrawData2 drawData2 = DrawData2.compute(11.5, 600);
      DrawComponent9.computeDouble(
         drawData2, string, d + f / 2.0 - drawData2.computeDouble(string) / 2.0, e + drawData2.computeDoubleAlt(30.0), bl ? this.Sf : (bl2 ? Sd : RY)
      );
      if (e + 30.0 > this.SU && e < this.SV) {
         this.apply(d, e, f, 30.0, string2, null, null);
      }
   }

   public double computeDouble(List<WorldComponent9<?>> list) {
      double dVal = 0.0;
      String str = null;

      for (WorldComponent9 worldComponent9 : list) {
         if (this.matches(worldComponent9)) {
            if (worldComponent9.getTextSub() != null && !worldComponent9.getTextSub().equals(str)) {
               dVal += 18.0;
            }

            str = worldComponent9.getTextSub();
            dVal += computeDouble(worldComponent9) + 9.0;
         }
      }

      return dVal;
   }

   public void applySub(double d, double e) {
      TargetModule targetModule = RegistryComponent.REF.compute(TargetModule.class);
      if (targetModule != null) {
         List list2 = targetModule.getList();
         this.apply(0.0, 0.0, d, e, "hudscrim", null, null);
         this.SW = this.SR.size();
         DrawComponent9.apply(0.0, 0.0, d, e, 0.0, new DrawData(0.0, 0.0, 0.0, 0.45));
         double dVal = Math.min(d - 80.0, 1080.0);
         double dVal2 = e - 150.0;
         double dVal3 = d / 2.0 - dVal / 2.0;
         double dVal4 = 75.0;
         DrawComponent9.apply(dVal3, dVal4, dVal, dVal2, 16.0, Sb.computeAlt(0.96));
         DrawComponent9.apply(dVal3, dVal4, dVal, dVal2, 16.0, 1.0, Sc);
         this.apply(dVal3, dVal4, dVal, dVal2, "hudpanel", null, null);
         byte byteVal = 4;
         double dVal5 = 12.0;
         double dVal6 = (dVal - 40.0 - dVal5 * (byteVal - 1)) / byteVal;
         double dVal7 = dVal4 + 142.0;
         double dVal8 = dVal2 - 142.0 - 14.0;
         DrawData2 drawData2 = DrawData2.compute(13.0, 600);
         DrawData2 drawData22 = DrawData2.compute(10.5, 500);
         DrawData2 drawData23 = DrawData2.compute(11.5, 500);
         double[] dValArr = new double[byteVal];
         ArrayList list3 = new ArrayList();

         for (TargetModule.Entry2 entry2 : (Iterable<TargetModule.Entry2>)list2) {
            if ((this.TA != 1 || entry2.check()) && (this.TA != 2 || !entry2.check() && entry2.checkAlt())) {
               List list4 = computeList(drawData22, entry2.getText(), dVal6 - 28.0);
               this.TB = entry2.refAltAlt() == null;
               double dVal9 = this.computeDouble(entry2.listAlt()) + (entry2.refNextAlt() != null ? 24 : 0);
               this.TB = false;
               double dVal10 = 36 + list4.size() * 14 + 12 + (dVal9 > 0.0 ? 10.0 + dVal9 : 0.0);
               int num = 0;

               for (int num2 = 1; num2 < byteVal; num2++) {
                  if (dValArr[num2] < dValArr[num] - 0.5) {
                     num = num2;
                  }
               }

               list3.add(new MenuScreen.Entry5(entry2, dVal3 + 20.0 + num * (dVal6 + dVal5), dValArr[num], dVal10, list4));
               dValArr[num] += dVal10 + dVal5;
            }
         }

         double dVal11 = 0.0;

         for (double dVal12 : dValArr) {
            dVal11 = Math.max(dVal11, dVal12);
         }

         double[] dValArr2 = this.St.computeIfAbsent("HUDPAGE", object -> new double[2]);
         dValArr2[0] = Math.max(0.0, Math.min(dValArr2[0], Math.max(0.0, dVal11 - dVal8)));
         dValArr2[1] += (dValArr2[0] - dValArr2[1]) * (1.0 - Math.exp(-this.SB * 16.0));
         this.apply(dVal3, dVal7, dVal, dVal8, "body", "HUDPAGE", new double[]{dVal11, dVal8});
         DrawComponent9.updateAlt();
         DrawComponent9.applyAlt(dVal3, dVal7, dVal, dVal8);
         this.SU = dVal7;
         this.SV = dVal7 + dVal8;

         for (MenuScreen.Entry5 entry5 : (Iterable<MenuScreen.Entry5>)list3) {
            TargetModule.Entry2 entry22 = entry5.TTAlt();
            double dVal13 = entry5.TWAlt();
            double dVal14 = dVal7 + entry5.getDoubleAlt() - dValArr2[1];
            if (!(dVal14 + entry5.getDouble() < dVal7) && !(dVal14 > dVal7 + dVal8)) {
               boolean flag = this.matches(dVal13, Math.max(dVal14, dVal7), dVal6, Math.min(dVal14 + entry5.getDouble(), dVal7 + dVal8) - Math.max(dVal14, dVal7));
               double dVal15 = this.computeDouble("hudcard:" + entry22.textAltAlt(), entry22.checkAlt() && entry22.check() ? 1.0 : 0.0, 12.0);
               double dVal16 = this.computeDouble("hudhov:" + entry22.textAltAlt(), flag ? 1.0 : 0.0, 16.0);
               DrawComponent9.apply(dVal13, dVal14, dVal6, entry5.getDouble(), 12.0, new DrawData(1.0, 1.0, 1.0, 0.03 + 0.02 * dVal16));
               if (dVal15 > 0.01) {
                  DrawComponent9.apply(dVal13, dVal14, dVal6, entry5.getDouble(), 12.0, this.Se.computeAlt(0.05 * dVal15));
               }

               DrawComponent9.apply(dVal13, dVal14, dVal6, entry5.getDouble(), 12.0, 1.0, this.Se.computeAlt(0.45).compute(Sc, dVal15));
               DrawComponent9.computeDouble(
                  drawData2, drawData2.formatText(entry22.textAltAlt(), dVal6 - 28.0 - 36.0), dVal13 + 14.0, dVal14 + 14.0 + drawData2.computeDoubleAlt(18.0), RY
               );
               if (entry22.refMain() != null) {
                  this.apply(entry22.refMain(), dVal13 + dVal6 - 14.0 - 28.0, dVal14 + 15.0);
               } else if (entry22.refAltAlt() != null) {
                  double dVal17 = dVal13 + dVal6 - 14.0 - 28.0;
                  double dVal18 = dVal14 + 15.0;
                  DrawComponent9.apply(dVal17, dVal18, 28.0, 16.0, 8.0, this.Se.compute(new DrawData(1.0, 1.0, 1.0, 0.12), dVal15));
                  DrawComponent9.apply(dVal17 + 2.0 + 12.0 * dVal15, dVal18 + 2.0, 12.0, 12.0, 6.0, this.Sf.compute(new DrawData(1.0, 1.0, 1.0, 0.7), dVal15));
                  this.apply(dVal17 - 4.0, dVal18 - 3.0, 36.0, 22.0, "hudmod", entry22.refAltAlt(), null);
               }

               double dVal19 = dVal14 + 14.0 + 18.0 + 4.0;

               for (String str : entry5.TXAlt()) {
                  DrawComponent9.computeDouble(drawData22, str, dVal13 + 14.0, dVal19 + drawData22.computeDoubleAlt(14.0), Sa.compute(RZ, 0.5));
                  dVal19 += 14.0;
               }

               this.TB = entry22.refAltAlt() == null;
               double dVal20 = this.computeDouble(entry22.listAlt());
               if (dVal20 > 0.0 || entry22.refNextAlt() != null) {
                  DrawComponent9.apply(dVal13 + 14.0, dVal19 + 6.0, dVal6 - 28.0, 1.0, 0.0, Sc);
                  dVal19 += 16.0;
                  this.apply(entry22.listAlt(), dVal13 + 14.0, dVal19, dVal6 - 28.0);
                  dVal19 += dVal20;
                  if (entry22.refNextAlt() != null) {
                     this.apply(drawData23, "Key", dVal13 + 14.0, dVal19);
                     boolean flag2 = this.SF == entry22.refNextAlt();
                     this.computeDouble(flag2 ? "press a key" : entry22.refNextAlt().getText(), dVal13 + dVal6 - 14.0, dVal19, flag2, "bind", entry22.refNextAlt());
                  }
               }

               this.TB = false;
            }
         }

         this.SU = -1.0E9;
         this.SV = 1.0E9;
         DrawComponent9.updateMain();
         if (list3.isEmpty()) {
            DrawComponent9.computeDouble(drawData22, "Nothing here.", dVal3 + 20.0, dVal7 + 20.0, Sa);
         }

         if (dVal11 > dVal8 + 1.0) {
            double dVal21 = Math.max(24.0, dVal8 * dVal8 / dVal11);
            double dVal22 = dVal7 + (dVal8 - dVal21) * (dValArr2[1] / (dVal11 - dVal8));
            DrawComponent9.apply(dVal3 + dVal - 7.0, dVal22, 3.0, dVal21, 1.5, new DrawData(1.0, 1.0, 1.0, 0.12));
         }

         this.apply(0.0, 0.0, d, dVal7, "hudscrim", null, null);
         this.apply(0.0, dVal7 + dVal8, d, e - dVal7 - dVal8, "hudscrim", null, null);
         this.apply(dVal3, dVal4, dVal, dVal7 - dVal4, "hudpanel", null, null);
         this.apply(dVal3, dVal7 + dVal8, dVal, dVal4 + dVal2 - dVal7 - dVal8, "hudpanel", null, null);
         DrawData2 drawData24 = DrawData2.compute(15.0, 700);
         DrawData2 drawData25 = DrawData2.compute(11.0, 500);
         DrawComponent9.computeDouble(drawData24, "HUD", dVal3 + 20.0, dVal4 + 34.0, RY);
         long longVal2 = list2.stream().filter(arg -> ((TargetModule.Entry2)arg).checkAlt() && ((TargetModule.Entry2)arg).check()).count();
         long longVal3 = list2.stream().filter(arg -> ((TargetModule.Entry2)arg).checkAlt()).count();
         DrawComponent9.computeDouble(drawData25, "Elements: " + longVal3 + "  ·  on: " + longVal2, dVal3 + 20.0, dVal4 + 54.0, Sa);
         this.apply("Close", dVal3 + dVal - 20.0 - 70.0, dVal4 + 20.0, 70.0, false, false, "hudpage");
         DrawData2 drawData26 = DrawData2.compute(11.5, 600);
         String[] strArr = new String[]{"All", "On", "Off"};
         double dVal23 = dVal3 + dVal - 20.0 - 70.0 - 14.0;

         for (int num3 = strArr.length - 1; num3 >= 0; num3--) {
            double dVal24 = drawData26.computeDouble(strArr[num3]) + 26.0;
            dVal23 -= dVal24;
            double dVal25 = this.computeDouble("hudfilter:" + num3, this.TA == num3 ? 1.0 : 0.0, 14.0);
            DrawComponent9.apply(
               dVal23,
               dVal4 + 22.0,
               dVal24,
               26.0,
               13.0,
               this.Se.computeAlt(0.18).compute(new DrawData(1.0, 1.0, 1.0, this.matches(dVal23, dVal4 + 22.0, dVal24, 26.0) ? 0.08 : 0.04), dVal25)
            );
            DrawComponent9.apply(dVal23, dVal4 + 22.0, dVal24, 26.0, 13.0, 1.0, this.Se.computeAlt(0.6).compute(Sc, dVal25));
            DrawComponent9.computeDouble(drawData26, strArr[num3], dVal23 + 13.0, dVal4 + 22.0 + drawData26.computeDoubleAlt(26.0), RY.compute(RZ, dVal25));
            this.apply(dVal23, dVal4 + 22.0, dVal24, 26.0, "hudfilter", num3, null);
            dVal23 -= 6.0;
         }

         double dVal26 = dVal3 + 20.0;
         double dVal27 = dVal4 + 74.0;
         double dVal28 = dVal - 40.0;
         DrawComponent9.apply(dVal26, dVal27, dVal28, 54.0, 12.0, this.Se.computeAlt(0.06));
         DrawComponent9.apply(dVal26, dVal27, dVal28, 54.0, 12.0, 1.0, this.Se.computeAlt(0.22));
         DrawComponent9.computeDouble(DrawData2.compute(12.5, 600), "HUD layout", dVal26 + 16.0, dVal27 + 23.0, RY);
         DrawComponent9.computeDouble(
            drawData25,
            "Drag any element where you want it; drag its corner to resize. Pieces snap to each other and the screen edges.",
            dVal26 + 16.0,
            dVal27 + 40.0,
            Sa
         );
         this.apply("Arrange HUD", dVal26 + dVal28 - 12.0 - 116.0, dVal27 + 12.0, 116.0, true, false, "hudarrange");
      }
   }

   public void applyNext(double d, double e) {
      ClickGUIModule clickGUIModule = RegistryComponent.REF.compute(ClickGUIModule.class);
      if (NotifyComponent.check() && clickGUIModule != null && clickGUIModule.ref_11.getBoolean()) {
         List list2 = NotifyComponent.getList();
         if (!list2.isEmpty()) {
            long longVal2 = Util.getMeasuringTimeMs();
            DrawData2 drawData2 = DrawData2.compute(12.0, 600);
            DrawData2 drawData22 = DrawData2.compute(11.5, 500);
            double dVal = 70 + (QolConfig.get().checkAlt() ? 22 : 0);
            double dVal2 = d - 24.0;
            int num = 0;

            for (int num2 = list2.size() - 1; num2 >= 0 && num < 3 && dVal + 30.0 < 160.0; num++) {
               NotifyComponent.Entry mapEntry = (NotifyComponent.Entry)list2.get(num2);
               long longVal3 = mapEntry.computeLong(longVal2);
               long longVal4 = mapEntry.getLong() - longVal3;
               double dVal3 = Math.min(computeDoubleMain(longVal3 / 220.0), computeDoubleMain(longVal4 / 220.0));
               if (!(dVal3 <= 0.0)) {
                  boolean flag = mapEntry.BSAlt() && mapEntry.getText().equalsIgnoreCase("Disabled");

                  DrawData drawData = switch (mapEntry.BPAlt()) {
                     case BW -> Sd;
                     case BV -> new DrawData(0.9333333333333333, 0.7647058823529411, 0.44313725490196076, 1.0);
                     default -> flag ? Sa : this.Se;
                  };
                  double dVal4 = Math.min(260.0, drawData2.computeDouble(mapEntry.BOAlt()) + drawData22.computeDouble(mapEntry.getText()) + 46.0);
                  double dVal5 = 30.0;
                  double dVal6 = dVal2 - dVal4 + (1.0 - dVal3) * 24.0;
                  DrawComponent9.updateAlt();
                  DrawComponent9.apply(dVal3);
                  DrawComponent9.apply(dVal6, dVal, dVal4, dVal5, dVal5 / 2.0, Sb.computeAlt(0.9));
                  DrawComponent9.apply(dVal6, dVal, dVal4, dVal5, dVal5 / 2.0, 1.0, Sc);
                  DrawComponent9.apply(dVal6 + 16.0, dVal + dVal5 / 2.0, 3.5, drawData);
                  if (!flag && mapEntry.BPAlt() != NotifyComponent.Mode.BW) {
                     DrawComponent9.apply(dVal6 + 16.0, dVal + dVal5 / 2.0, 7.0, drawData.computeAlt(0.15));
                  }

                  String str = drawData2.formatText(mapEntry.BOAlt(), dVal4 - 46.0 - drawData22.computeDouble(mapEntry.getText()));
                  DrawComponent9.computeDouble(drawData2, str, dVal6 + 28.0, dVal + drawData2.computeDoubleAlt(dVal5), RY);
                  DrawComponent9.computeDouble(
                     drawData22, mapEntry.getText(), dVal6 + 28.0 + drawData2.computeDouble(str) + 6.0, dVal + drawData22.computeDoubleAlt(dVal5), flag ? Sa : RZ
                  );
                  DrawComponent9.updateMain();
                  dVal += (dVal5 + 6.0) * dVal3;
               }

               num2--;
            }
         }
      }
   }

   public static boolean matches(int i) {
      return i != -1 && i != -1 && i != 0;
   }

   public void applyAlt(double d, double e) {
      ArrayList<MenuScreen.Entry4> list2 = new ArrayList<>();
      HashMap<Integer, Integer> map2 = new HashMap<>();

      for (RegistryComponent4 registryComponent4 : RegistryComponent.REF.getList()) {
         if (matches(registryComponent4.getInt())) {
            list2.add(new MenuScreen.Entry4(registryComponent4, null));
         }

         for (WorldComponent9 worldComponent9 : registryComponent4.getListNext()) {
            if (worldComponent9 instanceof kuro.core.world.WorldComponent worldComponent && worldComponent.getInteger() != -1 && worldComponent.getInteger() != -1) {
               list2.add(new MenuScreen.Entry4(registryComponent4, worldComponent));
            }
         }
      }

      for (MenuScreen.Entry4 entry4 : (Iterable<MenuScreen.Entry4>)list2) {
         map2.merge(entry4.getInt(), 1, (a, b) -> (Integer)a + (Integer)b);
      }

      Predicate<MenuScreen.Entry4> pred = arg -> (Integer)map2.get(arg.getInt()) > 1 && arg.getInt() != 1000 && arg.getInt() != 1001;
      list2.sort((MenuScreen.Entry4 arg, MenuScreen.Entry4 arg2) -> {
         int num = Boolean.compare(pred.test(arg2), pred.test(arg));
         if (num != 0) {
            return num;
         }

         num = arg.TGAlt().getTextNext().compareToIgnoreCase(arg2.TGAlt().getTextNext());
         return num != 0 ? num : Boolean.compare(arg.THAlt() != null, arg2.THAlt() != null);
      });
      this.apply(0.0, 0.0, d, e, "kbscrim", null, null);
      this.SW = this.SR.size();
      DrawComponent9.apply(0.0, 0.0, d, e, 0.0, new DrawData(0.0, 0.0, 0.0, 0.45));
      double dVal = 460.0;
      double dVal2 = Math.min(e - 200.0, 92 + Math.max(1, list2.size()) * 32);
      double dVal3 = d / 2.0 - dVal / 2.0;
      double dVal4 = Math.max(100.0, e / 2.0 - dVal2 / 2.0);
      DrawComponent9.apply(dVal3, dVal4, dVal, dVal2, 16.0, Sb.computeAlt(0.96));
      DrawComponent9.apply(dVal3, dVal4, dVal, dVal2, 16.0, 1.0, Sc);
      this.apply(dVal3, dVal4, dVal, dVal2, "kbpanel", null, null);
      DrawData2 drawData2 = DrawData2.compute(15.0, 700);
      DrawData2 drawData22 = DrawData2.compute(11.0, 500);
      DrawComponent9.computeDouble(drawData2, "Keybinds", dVal3 + 20.0, dVal4 + 32.0, RY);
      long longVal2 = ((List<MenuScreen.Entry4>)list2).stream().filter(pred).map(MenuScreen.Entry4::getInt).distinct().count();
      String str = list2.size() + " bound" + (longVal2 > 0L ? "  ·  " + longVal2 + " key" + (longVal2 > 1L ? "s" : "") + " used twice" : "");
      DrawComponent9.computeDouble(drawData22, str, dVal3 + 20.0, dVal4 + 52.0, longVal2 > 0L ? Sd : Sa);
      DrawData2 drawData23 = DrawData2.compute(12.0, 600);
      double dVal5 = drawData23.computeDouble("Close") + 24.0;
      boolean flag = this.matches(dVal3 + dVal - 20.0 - dVal5, dVal4 + 16.0, dVal5, 28.0);
      DrawComponent9.apply(dVal3 + dVal - 20.0 - dVal5, dVal4 + 16.0, dVal5, 28.0, 9.0, new DrawData(1.0, 1.0, 1.0, flag ? 0.1 : 0.05));
      DrawComponent9.computeDouble(drawData23, "Close", dVal3 + dVal - 20.0 - dVal5 + 12.0, dVal4 + 16.0 + drawData23.computeDoubleAlt(28.0), RY);
      this.apply(dVal3 + dVal - 20.0 - dVal5, dVal4 + 16.0, dVal5, 28.0, "keys", null, null);
      double dVal6 = dVal4 + 70.0;
      double dVal7 = dVal2 - 80.0;
      double dVal8 = list2.size() * 32;
      double[] dValArr = this.St.computeIfAbsent("KEYBINDS", object -> new double[2]);
      dValArr[0] = Math.max(0.0, Math.min(dValArr[0], Math.max(0.0, dVal8 - dVal7)));
      dValArr[1] += (dValArr[0] - dValArr[1]) * (1.0 - Math.exp(-this.SB * 16.0));
      this.apply(dVal3, dVal6, dVal, dVal7, "body", "KEYBINDS", new double[]{dVal8, dVal7});
      DrawComponent9.updateAlt();
      DrawComponent9.applyAlt(dVal3, dVal6, dVal, dVal7);
      this.SU = dVal6;
      this.SV = dVal6 + dVal7;
      DrawData2 drawData24 = DrawData2.compute(12.5, 500);
      DrawData2 drawData25 = DrawData2.compute(10.5, 500);
      if (list2.isEmpty()) {
         DrawComponent9.computeDouble(drawData22, "No keys bound yet. Middle-click a module to bind one.", dVal3 + 20.0, dVal6 + 20.0, Sa);
      }

      double dVal9 = dVal6 - dValArr[1];

      for (MenuScreen.Entry4 entry42 : (Iterable<MenuScreen.Entry4>)list2) {
         boolean flag2 = pred.test(entry42);
         if (dVal9 + 30.0 > dVal6 && dVal9 < dVal6 + dVal7) {
            DrawComponent9.apply(
               dVal3 + 10.0,
               dVal9,
               dVal - 20.0,
               30.0,
               9.0,
               flag2 ? Sd.computeAlt(0.08) : new DrawData(1.0, 1.0, 1.0, this.matches(dVal3 + 10.0, dVal9, dVal - 20.0, 30.0) ? 0.04 : 0.0)
            );
            String str2 = entry42.TGAlt().getTextNext();
            DrawComponent9.computeDouble(drawData24, str2, dVal3 + 22.0, dVal9 + drawData24.computeDoubleAlt(30.0), flag2 ? Sd : RY);
            String str3 = entry42.THAlt() == null ? "Toggle" : entry42.THAlt().getTextAlt();
            DrawComponent9.computeDouble(
               drawData25, drawData25.formatText(str3, 150.0), dVal3 + 22.0 + drawData24.computeDouble(str2) + 8.0, dVal9 + drawData25.computeDoubleAlt(30.0), Sa
            );
            boolean flag3 = this.SF == entry42.getObject();
            int num2 = entry42.THAlt() == null ? entry42.TGAlt().getInt() : entry42.THAlt().getInteger();
            double dVal10 = this.computeDouble("Clear", dVal3 + dVal - 20.0, dVal9 + 6.0, false, "clearkey", entry42.getObject());
            this.apply(dVal3 + dVal - 20.0 - dVal10, dVal9 + 6.0, dVal10, 18.0, "Clear this keybind");
            double dVal11 = this.computeDouble(
               flag3 ? "press a key" : kuro.core.world.WorldComponent.formatText(num2),
               dVal3 + dVal - 20.0 - dVal10 - 4.0,
               dVal9 + 6.0,
               flag3,
               "bind",
               entry42.getObject()
            );
            if (entry42.THAlt() == null) {
               this.computeDouble(
                  entry42.TGAlt().checkCore() ? "Hold" : "Toggle",
                  dVal3 + dVal - 20.0 - dVal10 - 4.0 - dVal11 - 4.0,
                  dVal9 + 6.0,
                  entry42.TGAlt().checkCore(),
                  "hold",
                  entry42.TGAlt()
               );
            }

            if (flag2) {
               this.apply(dVal3 + 10.0, dVal9, 220.0, 30.0, kuro.core.world.WorldComponent.formatText(num2) + " is also bound to something else");
            }
         }

         dVal9 += 32.0;
      }

      this.SU = -1.0E9;
      this.SV = 1.0E9;
      DrawComponent9.updateMain();
   }

   public void applyMain(double d, double e) {
      this.apply(0.0, 0.0, d, e, "cmpscrim", null, null);
      this.SW = this.SR.size();
      DrawComponent9.apply(0.0, 0.0, d, e, 0.0, new DrawData(0.0, 0.0, 0.0, 0.45));
      List list2 = this.TC;
      double dVal = 620.0;
      double dVal2 = Math.min(e - 200.0, 92 + Math.max(1, list2.size()) * 26);
      double dVal3 = d / 2.0 - dVal / 2.0;
      double dVal4 = Math.max(100.0, e / 2.0 - dVal2 / 2.0);
      DrawComponent9.apply(dVal3, dVal4, dVal, dVal2, 16.0, Sb.computeAlt(0.96));
      DrawComponent9.apply(dVal3, dVal4, dVal, dVal2, 16.0, 1.0, Sc);
      this.apply(dVal3, dVal4, dVal, dVal2, "cmppanel", null, null);
      DrawData2 drawData2 = DrawData2.compute(15.0, 700);
      DrawData2 drawData22 = DrawData2.compute(11.0, 500);
      DrawComponent9.computeDouble(drawData2, "Compare configs", dVal3 + 20.0, dVal4 + 32.0, RY);
      DrawComponent9.computeDouble(
         drawData22, drawData22.formatText(this.TD + "  ·  " + list2.size() + " difference" + (list2.size() == 1 ? "" : "s"), dVal - 140.0), dVal3 + 20.0, dVal4 + 52.0, Sa
      );
      DrawData2 drawData23 = DrawData2.compute(12.0, 600);
      double dVal5 = drawData23.computeDouble("Close") + 24.0;
      DrawComponent9.apply(
         dVal3 + dVal - 20.0 - dVal5,
         dVal4 + 16.0,
         dVal5,
         28.0,
         9.0,
         new DrawData(1.0, 1.0, 1.0, this.matches(dVal3 + dVal - 20.0 - dVal5, dVal4 + 16.0, dVal5, 28.0) ? 0.1 : 0.05)
      );
      DrawComponent9.computeDouble(drawData23, "Close", dVal3 + dVal - 20.0 - dVal5 + 12.0, dVal4 + 16.0 + drawData23.computeDoubleAlt(28.0), RY);
      this.apply(dVal3 + dVal - 20.0 - dVal5, dVal4 + 16.0, dVal5, 28.0, "cmpclose", null, null);
      double dVal6 = dVal4 + 70.0;
      double dVal7 = dVal2 - 80.0;
      double dVal8 = list2.size() * 26;
      double[] dValArr = this.St.computeIfAbsent("COMPARE", object -> new double[2]);
      dValArr[0] = Math.max(0.0, Math.min(dValArr[0], Math.max(0.0, dVal8 - dVal7)));
      dValArr[1] += (dValArr[0] - dValArr[1]) * (1.0 - Math.exp(-this.SB * 16.0));
      this.apply(dVal3, dVal6, dVal, dVal7, "body", "COMPARE", new double[]{dVal8, dVal7});
      DrawComponent9.updateAlt();
      DrawComponent9.applyAlt(dVal3, dVal6, dVal, dVal7);
      DrawData2 drawData24 = DrawData2.compute(12.0, 600);
      DrawData2 drawData25 = DrawData2.computeNext(10.5);
      if (list2.isEmpty()) {
         DrawComponent9.computeDouble(drawData22, "These two configs are the same.", dVal3 + 20.0, dVal6 + 20.0, Sa);
      }

      double dVal9 = dVal6 - dValArr[1];
      String str = null;

      for (WidgetComponent2.Entry mapEntry : (Iterable<WidgetComponent2.Entry>)list2) {
         if (dVal9 + 24.0 > dVal6 && dVal9 < dVal6 + dVal7) {
            if (!mapEntry.textMainAlt().equals(str)) {
               DrawComponent9.computeDouble(drawData24, drawData24.formatText(mapEntry.textMainAlt(), 150.0), dVal3 + 20.0, dVal9 + drawData24.computeDoubleAlt(24.0), RY);
            }

            DrawComponent9.computeDouble(drawData22, drawData22.formatText(mapEntry.getText(), 140.0), dVal3 + 180.0, dVal9 + drawData22.computeDoubleAlt(24.0), RZ);
            DrawComponent9.computeDouble(drawData25, drawData25.formatText(mapEntry.getTextAlt(), 130.0), dVal3 + 330.0, dVal9 + drawData25.computeDoubleAlt(24.0), RZ);
            DrawComponent9.computeDouble(drawData25, "→", dVal3 + 465.0, dVal9 + drawData25.computeDoubleAlt(24.0), Sa);
            DrawComponent9.computeDouble(drawData25, drawData25.formatText(mapEntry.getTextNext(), 120.0), dVal3 + 482.0, dVal9 + drawData25.computeDoubleAlt(24.0), this.Se);
         }

         str = mapEntry.textMainAlt();
         dVal9 += 26.0;
      }

      DrawComponent9.updateMain();
   }

   public void applyExtra(double d, double e) {
      if (this.Tc != null) {
         if (this.Tf != this.Su) {
            this.Tc = null;
         } else {
            List list2 = this.Tc.getList();
            boolean flag = this.Tc.getTextAlt().equals("Hit Particles");
            int num = flag ? OffModule.getIntAlt() : 0;
            double dVal = 22.0;
            double dVal2 = 176.0;
            double dVal3 = list2.size() * dVal + 8.0;
            double dVal4 = Math.min(dVal3, 264.0);
            double dVal5 = Math.max(8.0, Math.min(d - dVal2 - 8.0, this.Td - dVal2));
            double dVal6 = this.Te;
            if (dVal6 + dVal4 > e - 8.0) {
               dVal6 = Math.max(8.0, this.Te - 24.0 - dVal4);
            }

            this.apply(0.0, 0.0, d, e, "ddscrim", null, null);
            DrawComponent9.apply(dVal5, dVal6, dVal2, dVal4, 10.0, 0.0, 6.0, 18.0, 0.0, new DrawData(0.0, 0.0, 0.0, 0.5));
            DrawComponent9.apply(dVal5, dVal6, dVal2, dVal4, 10.0, new DrawData(0.06274509803921569, 0.06274509803921569, 0.07450980392156863, 0.98));
            DrawComponent9.apply(dVal5, dVal6, dVal2, dVal4, 10.0, 1.0, new DrawData(1.0, 1.0, 1.0, 0.12));
            this.apply(dVal5, dVal6, dVal2, dVal4, "body", "DROPDOWN", new double[]{dVal3, dVal4});
            double[] dValArr = this.St.computeIfAbsent("DROPDOWN", object -> new double[2]);
            dValArr[0] = Math.max(0.0, Math.min(dValArr[0], dVal3 - dVal4));
            boolean flag2 = this.matches(dVal5, dVal6, dVal2, dVal4);
            DrawData2 drawData2 = DrawData2.compute(12.0, 500);
            DrawComponent9.updateAlt();
            DrawComponent9.applyAlt(dVal5, dVal6 + 2.0, dVal2, dVal4 - 4.0);

            for (int num2 = 0; num2 < list2.size(); num2++) {
               double dVal7 = dVal6 + 4.0 + num2 * dVal - dValArr[0];
               if (!(dVal7 + dVal < dVal6) && !(dVal7 > dVal6 + dVal4)) {
                  String str = (String)list2.get(num2);
                  boolean flag3 = this.Tc.matches(str);
                  boolean flag4 = flag2 && this.matches(dVal5 + 4.0, dVal7, dVal2 - 8.0, dVal);
                  if (flag3 || flag4) {
                     DrawComponent9.apply(dVal5 + 4.0, dVal7, dVal2 - 8.0, dVal, 6.0, flag3 ? this.Se.computeAlt(0.22) : new DrawData(1.0, 1.0, 1.0, 0.07));
                  }

                  double dVal8 = dVal5 + 12.0;
                  if (flag) {
                     int num3 = WorldComponent40.computeInt(str);
                     if (num3 >= 0) {
                        DrawComponent9.apply(num, num3, 3, dVal5 + 17.0, dVal7 + dVal / 2.0, 18.0, 0.0, -1);
                     }

                     dVal8 = dVal5 + 34.0;
                  }

                  DrawComponent9.computeDouble(
                     drawData2, drawData2.formatText(str, dVal5 + dVal2 - 10.0 - dVal8), dVal8, dVal7 + drawData2.computeDoubleAlt(dVal), !flag3 && !flag4 ? RZ : RY
                  );
                  double dVal9 = Math.max(dVal7, dVal6);
                  double dVal10 = Math.min(dVal7 + dVal, dVal6 + dVal4);
                  if (dVal10 > dVal9) {
                     this.apply(dVal5 + 4.0, dVal9, dVal2 - 8.0, dVal10 - dVal9, "dditem", str, null);
                  }
               }
            }

            DrawComponent9.updateMain();
         }
      }
   }

   public void apply(WorldComponent20 arg, double d, double e, double f, double g) {
      DrawData drawData = compute(arg.ref_17.getInteger() | 0xFF000000);
      boolean flag = arg.refCore.matches("Glow") || arg.refCore.matches("Box + Glow");
      boolean flag2 = arg.refCore.matches("2D");
      double dVal = flag2 ? 1.5 : Math.max(1.0, arg.ref_15.getDoubleMain() * 2.0);
      double dVal2 = d + f / 2.0;
      double dVal3 = e + g / 2.0;
      double dVal4 = f * 0.4;
      double dVal5 = Math.toRadians(this.Ts);
      double dVal6 = Math.toRadians(this.Tt);
      double[] dValArr = new double[8];
      double[] dValArr2 = new double[8];
      double dVal7 = dVal2;
      double dVal8 = dVal2;
      double dVal9 = dVal3;
      double dVal10 = dVal3;

      for (int num = 0; num < 8; num++) {
         double dVal11 = (num & 1) == 0 ? -dVal4 : dVal4;
         double dVal12 = (num & 2) == 0 ? -g / 2.0 : g / 2.0;
         double dVal13 = (num & 4) == 0 ? -dVal4 : dVal4;
         double dVal14 = -dVal11 * Math.sin(dVal5) + dVal13 * Math.cos(dVal5);
         dValArr[num] = dVal2 + dVal11 * Math.cos(dVal5) + dVal13 * Math.sin(dVal5);
         dValArr2[num] = dVal3 + dVal12 * Math.cos(dVal6) - dVal14 * Math.sin(dVal6);
         dVal7 = Math.min(dVal7, dValArr[num]);
         dVal8 = Math.max(dVal8, dValArr[num]);
         dVal9 = Math.min(dVal9, dValArr2[num]);
         dVal10 = Math.max(dVal10, dValArr2[num]);
      }

      d = dVal7;
      e = dVal9;
      f = dVal8 - dVal7;
      g = dVal10 - dVal9;
      if (flag) {
         DrawComponent9.apply(d + 14.0, e + 6.0, f - 28.0, g - 12.0, 14.0, 0.0, 0.0, 22.0, 6.0, drawData.computeAlt(0.85));
      }

      if (arg.refAux.getBoolean() && (flag2 || arg.checkAlt())) {
         DrawComponent9.apply(d, e, f, g, flag2 ? 4.0 : 0.0, drawData.computeAlt(arg.ref_8.getDoubleMain()));
      }

      if (flag2 && arg.ref_9.matches("Corners")) {
         double dVal15 = 14.0;

         for (int num2 = 0; num2 < 4; num2++) {
            double dVal16 = num2 % 2 == 0 ? d : d + f;
            double dVal17 = num2 < 2 ? e : e + g;
            double dVal18 = num2 % 2 == 0 ? 1.0 : -1.0;
            double dVal19 = num2 < 2 ? 1.0 : -1.0;
            DrawComponent9.applyAlt(dVal16, dVal17, dVal16 + dVal15 * dVal18, dVal17, dVal, drawData);
            DrawComponent9.applyAlt(dVal16, dVal17, dVal16, dVal17 + dVal15 * dVal19, dVal, drawData);
         }
      } else if (flag2) {
         DrawComponent9.apply(d, e, f, g, 4.0, dVal, drawData);
      } else if (arg.checkAlt()) {
         for (int num3 = 0; num3 < 8; num3++) {
            for (byte byteVal = 1; byteVal <= 4; byteVal <<= 1) {
               if ((num3 & byteVal) == 0) {
                  DrawComponent9.applyAlt(dValArr[num3], dValArr2[num3], dValArr[num3 | byteVal], dValArr2[num3 | byteVal], dVal, drawData.computeAlt(0.85));
               }
            }
         }
      }

      if (arg.ref_10.getBoolean()) {
         double dVal20 = d - 8.0;
         double dVal21 = g;
         double dVal22 = 0.8;
         DrawData drawData2 = compute(arg.ref_11.getInteger() | 0xFF000000);
         DrawData drawData3 = arg.ref_12.getBoolean() ? compute(arg.ref_13.getInteger() | 0xFF000000) : drawData2;
         DrawComponent9.apply(dVal20 - 1.0, e - 1.0, 5.0, dVal21 + 2.0, 2.0, new DrawData(0.0, 0.0, 0.0, 0.6));
         byte byteVal2 = 16;

         for (int num4 = 0; num4 < byteVal2; num4++) {
            double dVal23 = (num4 + 0.5) / byteVal2;
            double dVal24 = e + dVal21 * (1.0 - dVal22) + dVal21 * dVal22 * num4 / byteVal2;
            DrawComponent9.apply(dVal20, dVal24, 3.0, dVal21 * dVal22 / byteVal2 + 0.5, 0.0, drawData2.compute(drawData3, 1.0 - dVal23));
         }
      }

      if (arg.ref_14.getBoolean()) {
         DrawComponent9.applyAlt(d + f / 2.0, e + g + 22.0, d + f / 2.0, e + g, dVal, drawData.computeAlt(0.8));
      }
   }

   public void apply(WorldComponent22 arg, double d, double e) {
      double dVal = arg.refCore.getDoubleMain();
      DrawData2 drawData2 = DrawData2.compute(9.5 * dVal, 600);
      String str = MinecraftClient.getInstance().getSession().getUsername();
      String str2 = arg.ref.getBoolean() ? "  20" : "";
      String str3 = (arg.refAlt.getBoolean() ? "  12m" : "") + (arg.refNext.getBoolean() ? "  35ms" : "");
      double dVal2 = drawData2.computeDouble(str + str2 + str3) + 12.0;
      double dVal3 = 15.0 * dVal;
      double dVal4 = d - dVal2 / 2.0;
      double dVal5 = e - dVal3 - 3.0;
      DrawComponent9.apply(dVal4, dVal5, dVal2, dVal3, 4.0, new DrawData(0.0, 0.0, 0.0, 0.55));
      double dVal6 = dVal4 + 6.0;
      double dVal7 = dVal5 + drawData2.computeDoubleAlt(dVal3);
      DrawComponent9.computeDouble(drawData2, str, dVal6, dVal7, RY);
      dVal6 += drawData2.computeDouble(str);
      DrawComponent9.computeDouble(drawData2, str2, dVal6, dVal7, new DrawData(0.35, 0.88, 0.47, 1.0));
      DrawComponent9.computeDouble(drawData2, str3, dVal6 + drawData2.computeDouble(str2), dVal7, RZ);
      if (arg.refMain.getBoolean()) {
         DrawData2 drawData22 = DrawData2.compute(8.5 * dVal, 500);
         String str4 = "Diamond Sword";
         DrawComponent9.computeDouble(drawData22, str4, d - drawData22.computeDouble(str4) / 2.0, dVal5 - 4.0, RZ);
      }
   }

   public void apply(RenderComponent5 arg, double d, double e, double f) {
      double[] dValArr = new double[4];
      double[] dValArr2 = new double[4];
      arg.apply((fs, is) -> {
         int num = (is[0] >>> 24) + (is[1] >>> 24) + (is[2] >>> 24) + (is[3] >>> 24);
         if (num >= 24) {
            double dVal = 0.0;
            double dVal2 = 0.0;
            double dVal3 = 0.0;
            double dVal4 = 0.0;

            for (int num2 = 0; num2 < 4; num2++) {
               dValArr[num2] = d + fs[num2 * 3] * f;
               dValArr2[num2] = e - fs[num2 * 3 + 1] * f;
               dVal4 += (is[num2] >>> 24) / 1020.0;
               dVal += (is[num2] >> 16 & 0xFF) / 1020.0;
               dVal2 += (is[num2] >> 8 & 0xFF) / 1020.0;
               dVal3 += (is[num2] & 0xFF) / 1020.0;
            }

            DrawComponent9.apply(dValArr, dValArr2, new DrawData(dVal, dVal2, dVal3, dVal4));
         }
      });
   }

   public int computeInt(RegistryComponent4 arg) {
      int num = 0;

      for (WorldComponent9 worldComponent9 : arg.getListNext()) {
         if (worldComponent9 instanceof WorldComponent6 worldComponent6) {
            if (worldComponent6.getTextAlt().equals("Color") || worldComponent6.getTextAlt().equals("Player Color")) {
               return worldComponent6.getInteger() | 0xFF000000;
            }

            if (num == 0) {
               num = worldComponent6.getInteger() | 0xFF000000;
            }
         }
      }

      return num != 0 ? num : WidgetComponent4.getIntAlt() | 0xFF000000;
   }

   public void applySub(double d, double e, double f) {
      MinecraftClient minecraftClient = MinecraftClient.getInstance();
      boolean flag = this.Th != null && this.Tl == this.Su && !this.Tz && !this.SO && this.TC == null && this.Sx < 0L;
      double dVal = 156.0;
      double dVal2 = 226.0;
      double dVal3 = this.Ti + this.Tk + 8.0;
      double dVal4 = Math.max(70.0, Math.min(e - dVal2 - 8.0, this.Tj));
      if (dVal3 + dVal > d - 8.0) {
         dVal3 = this.Ti - dVal - 8.0;
      }

      if (!Double.isNaN(this.To)) {
         dVal3 = Math.max(8.0, Math.min(d - dVal - 8.0, this.To));
         dVal4 = Math.max(8.0, Math.min(e - dVal2 - 8.0, this.Tp));
      }

      int num = (int)Math.round(150.0 * this.Sy / f);
      int num2 = (int)Math.round(num * 0.62);
      if (flag && (this.Tm == null || this.Tm.getHeight() != num) && minecraftClient.getLoadedEntityModels() != LoadedEntityModels.EMPTY) {
         if (this.Tm != null) {
            this.remove(this.Tm);
         }

         this.Ts = 30.0;
         this.Tt = -5.0;
         this.Tm = (PlayerSkinWidget)this.addDrawableChild(
            new PlayerSkinWidget(num2, num, minecraftClient.getLoadedEntityModels(), minecraftClient.getSkinProvider().supplySkinTextures(minecraftClient.getGameProfile(), false))
         );
      }

      double dVal5 = System.nanoTime() / 1.0E9;
      double dVal6 = this.Th instanceof WorldComponent25 worldComponent25 ? 1.0 + worldComponent25.getDouble() + 0.4 : 1.0;
      double dVal7 = dVal5 % dVal6;
      boolean flag2 = flag && (!(this.Th instanceof WorldComponent25) || !(dVal7 >= 1.0));
      if (this.Tm != null) {
         this.Tm.visible = flag2;
         this.Tm.setPosition((int)Math.round((dVal3 + dVal / 2.0) * this.Sy / f - num2 / 2.0), (int)Math.round((dVal4 + 46.0) * this.Sy / f));
      }

      this.Tn = null;
      if (flag) {
         DrawData drawData = compute(this.computeInt(this.Th));
         DrawComponent9.apply(dVal3, dVal4, dVal, dVal2, 12.0, 0.0, 6.0, 20.0, 0.0, new DrawData(0.0, 0.0, 0.0, 0.5));
         DrawComponent9.apply(dVal3, dVal4, dVal, dVal2, 12.0, new DrawData(0.054901960784313725, 0.054901960784313725, 0.06666666666666667, 0.97));
         DrawComponent9.apply(dVal3, dVal4, dVal, dVal2, 12.0, 1.0, drawData.computeAlt(0.35));
         DrawData2 drawData2 = DrawData2.compute(10.5, 700);
         DrawData2 drawData22 = DrawData2.compute(11.5, 500);
         DrawComponent9.computeDouble(drawData2, "PREVIEW", dVal3 + 12.0, dVal4 + 17.0, drawData.compute(RY, 0.7));
         DrawComponent9.computeDouble(drawData22, drawData22.formatText(this.Th.getTextNext(), dVal - 80.0), dVal3 + 68.0, dVal4 + 17.0, RZ);
         this.Tn = new double[]{dVal3, dVal4, dVal, dVal2};
         this.apply(dVal3, dVal4, dVal, dVal2, "pvbox", null, null);
         double dVal8 = dVal3 + dVal / 2.0;
         double dVal9 = dVal4 + 46.0 + 150.0;
         double dVal10 = System.nanoTime() / 1.0E9;
         DrawComponent9.updateAlt();
         DrawComponent9.applyAlt(dVal3 + 1.0, dVal4 + 24.0, dVal - 2.0, dVal2 - 25.0);
         DrawComponent9.apply(dVal8, dVal4 + 121.0, 58.0, drawData.computeAlt(0.07));
         DrawComponent9.apply(dVal8, dVal4 + 121.0, 38.0, drawData.computeAlt(0.08));
         double dVal11 = dVal8 - 40.0;
         double dVal12 = dVal4 + 44.0;
         double dVal13 = 80.0;
         double dVal14 = 156.0;
         if (this.Th instanceof WorldComponent20 worldComponent20) {
            this.apply(worldComponent20, dVal11, dVal12, dVal13, dVal14);
         } else if (this.Th instanceof WorldComponent22 worldComponent22) {
            this.apply(worldComponent22, dVal8, dVal12);
         } else if (this.Th instanceof WorldComponent25 worldComponent252) {
            long longVal2 = (long)(dVal5 / dVal6);
            if (dVal7 < 1.0) {
               this.Tu = -1L;
            } else {
               this.apply(worldComponent252.compute(this.Tu != longVal2), dVal8, dVal4 + 46.0 + 71.0, 76.11111111111111);
               this.Tu = longVal2;
            }
         } else if (this.Th instanceof OffModule offModule) {
            double dVal15 = Math.max(0.9, offModule.getDouble() + 0.3);
            double dVal16 = dVal8 + 38.0;
            double dVal17 = dVal4 + 100.0;
            long longVal3 = (long)(dVal5 / dVal15);
            this.apply(offModule.compute(this.Tu != longVal3), dVal16, dVal17, 76.11111111111111);
            this.Tu = longVal3;
         } else {
            for (int num3 = 0; num3 < 3; num3++) {
               double dVal18 = 0.5 + 0.5 * Math.sin(dVal10 * 2.2 - num3 * 0.9);
               DrawComponent9.updateAlt();
               DrawComponent9.apply(dVal8, dVal9 - 4.0 - num3 * 44);
               DrawComponent9.applyAlt(1.0, 0.26);
               DrawComponent9.apply(0.0, 0.0, num3 == 1 ? 40.0 : 48.0, 5.0, drawData.computeAlt(0.35 + 0.45 * dVal18));
               DrawComponent9.updateMain();
            }
         }

         DrawComponent9.updateMain();
      }
   }

   public void apply(double d, double e) {
      ClickGUIModule clickGUIModule = RegistryComponent.REF.compute(ClickGUIModule.class);
      if (clickGUIModule != null && clickGUIModule.ref_12.getBoolean()) {
         MenuScreen.Entry2 entry2 = null;

         for (int num = this.SR.size() - 1; num >= (!this.SO && !this.Tz ? 0 : this.SW); num--) {
            MenuScreen.Entry2 entry22 = this.SR.get(num);
            if (this.Sz >= entry22.TY && this.Sz < entry22.TY + entry22.Ua && this.SA >= entry22.TZ && this.SA < entry22.TZ + entry22.Ub) {
               entry2 = entry22;
               break;
            }
         }

         long longVal2 = System.nanoTime();
         String str = entry2 == null ? null : entry2.Uc;
         if (!Objects.equals(str, this.SS)) {
            this.SS = str;
            this.ST = longVal2;
         }

         if (str != null && this.SI == null) {
            double dVal = computeDoubleSub(((longVal2 - this.ST) / 1.0E9 - 0.45) / 0.15);
            if (!(dVal <= 0.0)) {
               DrawData2 drawData2 = DrawData2.compute(11.5, 500);
               double dVal2 = Math.min(300.0, drawData2.computeDouble(str) + 20.0);
               List list2 = computeList(drawData2, str, dVal2 - 20.0);
               double dVal3 = 12 + list2.size() * 15;
               double dVal4 = Math.min(d - dVal2 - 8.0, this.Sz + 14.0);
               double dVal5 = this.SA + 18.0;
               if (dVal5 + dVal3 > e - 8.0) {
                  dVal5 = this.SA - dVal3 - 8.0;
               }

               if (this.Tn != null
                  && dVal4 < this.Tn[0] + this.Tn[2]
                  && dVal4 + dVal2 > this.Tn[0]
                  && dVal5 < this.Tn[1] + this.Tn[3]
                  && dVal5 + dVal3 > this.Tn[1]) {
                  if (this.Tn[0] - dVal2 - 8.0 >= 8.0) {
                     dVal4 = this.Tn[0] - dVal2 - 8.0;
                  } else if (this.Tn[0] + this.Tn[2] + 8.0 + dVal2 <= d - 8.0) {
                     dVal4 = this.Tn[0] + this.Tn[2] + 8.0;
                  } else {
                     dVal5 = this.Tn[1] + this.Tn[3] + 8.0;
                  }
               }

               DrawComponent9.updateAlt();
               DrawComponent9.apply(dVal);
               DrawComponent9.apply(dVal4, dVal5, dVal2, dVal3, 8.0, new DrawData(0.03, 0.03, 0.04, 0.96));
               DrawComponent9.apply(dVal4, dVal5, dVal2, dVal3, 8.0, 1.0, new DrawData(1.0, 1.0, 1.0, 0.1));

               for (int num2 = 0; num2 < list2.size(); num2++) {
                  DrawComponent9.computeDouble(drawData2, (String)list2.get(num2), dVal4 + 10.0, dVal5 + 17.0 + num2 * 15, RY);
               }

               DrawComponent9.updateMain();
            }
         }
      }
   }

   public static List<String> computeList(DrawData2 arg, String string, double d) {
      ArrayList list2 = new ArrayList();
      StringBuilder sb = new StringBuilder();

      for (String str : string.split(" ")) {
         String str2 = sb.length() == 0 ? str : sb + " " + str;
         if (arg.computeDouble(str2) > d && sb.length() > 0) {
            list2.add(sb.toString());
            sb.setLength(0);
            sb.append(str);
         } else {
            sb.setLength(0);
            sb.append(str2);
         }
      }

      if (sb.length() > 0) {
         list2.add(sb.toString());
      }

      return list2;
   }

   public void applyMain(double d, double e, double f) {
      double dVal = computeDoubleMain((f - 0.5) / 0.6);
      if (!(dVal <= 0.0)) {
         boolean flag = this.SC.checkNext();
         double dVal2 = this.computeDouble("search:w", flag ? 400.0 : 340.0, 14.0);
         double dVal3 = 42.0;
         double dVal4 = d / 2.0 - dVal2 / 2.0;
         double dVal5 = e - 34.0 - dVal3 + 10.0 * (1.0 - dVal);
         DrawComponent9.updateAlt();
         DrawComponent9.apply(dVal);
         DrawComponent9.apply(dVal4, dVal5, dVal2, dVal3, dVal3 / 2.0, Sb.computeAlt(0.82));
         double dVal6 = this.computeDouble("search:f", flag ? 1.0 : 0.0, 14.0);
         DrawComponent9.apply(dVal4, dVal5, dVal2, dVal3, dVal3 / 2.0, 1.0, new DrawData(1.0, 1.0, 1.0, 0.07 + 0.23 * dVal6));
         DrawComponent9.apply(Sm, dVal4 + 16.0, dVal5 + 13.5, 15.0, 24.0, 2.2, Sa);
         DrawData2 drawData2 = DrawData2.compute(13.0, 500);
         String str = this.SC.getText();
         boolean flag2 = str.isEmpty();
         boolean flag3 = this.SC.checkAlt();
         String str2 = flag2 && !flag ? "Search modules" : str + (flag && !flag3 && checkAlt() ? "|" : "");
         str2 = drawData2.formatText(str2, dVal2 - 130.0);
         if (flag3) {
            DrawComponent9.apply(dVal4 + 39.0, dVal5 + 11.0, drawData2.computeDouble(str2) + 4.0, 20.0, 3.0, this.Se.computeAlt(0.35));
         }

         DrawComponent9.computeDouble(drawData2, str2, dVal4 + 41.0, dVal5 + drawData2.computeDoubleAlt(dVal3), flag2 && !flag ? Sa : RY);
         DrawData2 drawData22 = DrawData2.computeNext(10.5);
         if (flag2) {
            double dVal7 = dVal4 + dVal2 - 8.0 - 24.0;
            DrawComponent9.apply(dVal7, dVal5 + 9.0, 24.0, 24.0, 7.0, 1.0, Sc);
            DrawComponent9.computeDouble(drawData22, "/", dVal7 + 12.0 - drawData22.computeDouble("/") / 2.0, dVal5 + drawData22.computeDoubleAlt(dVal3), Sa);
         } else {
            long longVal2 = this.Sp
               .stream()
               .filter(arg -> arg.TK != null)
               .flatMap(arg -> computeList(arg.TL).stream())
               .filter(arg -> this.matches(arg, str.trim().toLowerCase(Locale.ROOT)))
               .count();
            String str3 = longVal2 + " found";
            DrawComponent9.computeDouble(drawData22, str3, dVal4 + dVal2 - 14.0 - drawData22.computeDouble(str3), dVal5 + drawData22.computeDoubleAlt(dVal3), Sa);
         }

         this.apply(dVal4, dVal5, dVal2, dVal3, "search", null, null);
         boolean flag4 = this.Sp.stream().anyMatch(arg -> !this.Ss.getOrDefault(arg.getObject(), false));
         DrawData2 drawData23 = DrawData2.compute(12.0, 600);
         String str4 = flag4 ? "Collapse all" : "Expand all";
         double dVal8 = Math.max(drawData23.computeDouble("Collapse all"), drawData23.computeDouble("Expand all")) + 28.0 + 16.0;
         double dVal9 = dVal4 - 10.0 - dVal8;
         boolean flag5 = this.matches(dVal9, dVal5, dVal8, dVal3);
         double dVal10 = this.computeDouble("allbtn", flag5 ? 1.0 : 0.0, 18.0);
         DrawComponent9.apply(dVal9, dVal5, dVal8, dVal3, dVal3 / 2.0, new DrawData(1.0, 1.0, 1.0, 0.12).compute(Sb.computeAlt(0.82), dVal10));
         DrawComponent9.apply(dVal9, dVal5, dVal8, dVal3, dVal3 / 2.0, 1.0, new DrawData(1.0, 1.0, 1.0, 0.07 + 0.13 * dVal10));
         DrawComponent9.updateAlt();
         DrawComponent9.applyAlt(flag4 ? 0.0 : -Math.PI / 2, dVal9 + 18.0, dVal5 + dVal3 / 2.0);
         DrawComponent9.apply(Sg, dVal9 + 11.0, dVal5 + dVal3 / 2.0 - 7.0, 14.0, 24.0, 2.2, RZ);
         DrawComponent9.updateMain();
         DrawComponent9.computeDouble(drawData23, str4, dVal9 + 28.0, dVal5 + drawData23.computeDoubleAlt(dVal3), RZ);
         this.apply(dVal9, dVal5, dVal8, dVal3, "allcols", null, null);
         this.apply(dVal9, dVal5, dVal8, dVal3, flag4 ? "Fold every column and close every settings drawer" : "Open every column");
         DrawData2 drawData24 = DrawData2.compute(12.0, 600);
         String str5 = "Changed";
         double dVal11 = drawData24.computeDouble(str5) + 25.0 + 16.0;
         double dVal12 = dVal4 + dVal2 + 10.0;
         boolean flag6 = this.matches(dVal12, dVal5, dVal11, dVal3);
         double dVal13 = this.computeDouble("changed", this.SN ? 1.0 : 0.0, 16.0);
         DrawComponent9.apply(dVal12, dVal5, dVal11, dVal3, dVal3 / 2.0, this.Se.computeAlt(0.9).compute(Sb.computeAlt(0.82), dVal13));
         DrawComponent9.apply(dVal12, dVal5, dVal11, dVal3, dVal3 / 2.0, 1.0, new DrawData(1.0, 1.0, 1.0, flag6 ? 0.2 : 0.07));
         DrawComponent9.apply(dVal12 + 16.0, dVal5 + dVal3 / 2.0, 3.0, this.SN ? this.Sf : this.Se);
         DrawComponent9.computeDouble(drawData24, str5, dVal12 + 25.0, dVal5 + drawData24.computeDoubleAlt(dVal3), this.SN ? this.Sf : RZ);
         this.apply(dVal12, dVal5, dVal11, dVal3, "changed", null, null);
         this.apply(dVal12, dVal5, dVal11, dVal3, "Show only modules and settings you changed from default");
         DrawComponent9.updateMain();
      }
   }

   public double computeDoubleNext(double d) {
      return d * (MinecraftClient.getInstance().getWindow().getFramebufferWidth() / Math.max(1.0, this.width)) / this.Sy;
   }

   public double computeDoubleAlt(double d) {
      return d * (MinecraftClient.getInstance().getWindow().getFramebufferWidth() / Math.max(1.0, this.width)) / this.Sy;
   }

   public void apply(Runnable runnable) {
      this.SQ.push(runnable);

      while (this.SQ.size() > 50) {
         this.SQ.removeLast();
      }
   }

   public void apply(WorldComponent9<?> arg) {
      Object obj = arg.getObject();
      Object obj2 = obj instanceof double[] dValArr ? dValArr.clone() : obj;
      WorldComponent9 worldComponent9 = arg;
      this.apply(() -> worldComponent9.apply(obj2 instanceof double[] elem ? elem.clone() : obj2));
   }

   public void apply(RegistryComponent4 arg) {
      boolean flag = arg.check_36();
      this.apply(() -> arg.applyExt(flag));
   }

   public void apply(Object object) {
      if (object instanceof RegistryComponent4 registryComponent4) {
         int num = registryComponent4.getInt();
         this.apply(() -> registryComponent4.applyMain(num));
      } else if (object instanceof kuro.core.world.WorldComponent worldComponent) {
         this.apply(worldComponent);
      }
   }

   public void updateNext() {
      Runnable task = this.SQ.poll();
      if (task == null) {
         NotifyComponent.applyExtra("Undo", "Nothing to undo");
      } else {
         task.run();
         kuro.hud.widget.WidgetComponent4.get().updateExtra();
      }
   }

   public boolean mouseClicked(Click click, boolean doubled) {
      if (this.Sx >= 0L) {
         return true;
      }

      double dVal = this.computeDoubleNext(click.x());
      double dVal2 = this.computeDoubleAlt(click.y());
      MenuScreen.Entry3 entry3 = this.compute(dVal, dVal2);
      int num = GlComponent3.computeIntAlt(click.button());
      if (this.SF != null && num != 0) {
         this.apply(1000 + num);
         return true;
      }

      if (this.SP != null && (entry3 == null || entry3.TR != this.SP)) {
         this.updateCore();
      }

      boolean flag = entry3 != null && entry3.TQ.equals("search");
      boolean flag2 = entry3 != null && entry3.TQ.equals("name");
      if (!flag) {
         this.SC.updateAlt();
      }

      if (!flag2) {
         this.SD = false;
      }

      if (this.SG != null && (entry3 == null || entry3.TR != this.SG)) {
         this.updateSub();
      }

      if (entry3 == null) {
         return true;
      }

      switch (entry3.TQ) {
         case "back":
            this.close();
            break;
         case "scripts":
            GuiComponent18.apply(MinecraftClient.getInstance(), new ItemScreen());
            break;
         case "keys":
            this.SO = !this.SO;
            break;
         case "kbscrim":
            this.SO = false;
            break;
         case "hudpage":
            this.Tz = !this.Tz;
            break;
         case "hudscrim":
            this.Tz = false;
         case "hudpanel":
         case "kbpanel":
         case "cmppanel":
         default:
            break;
         case "hudfilter":
            this.TA = (Integer)entry3.TR;
            break;
         case "hudmod":
            ((RegistryComponent4)entry3.TR).updateAux();
            break;
         case "hudarrange":
            GuiComponent18.apply(MinecraftClient.getInstance(), new ScreenScreen2());
            break;
         case "cmpclose":
         case "cmpscrim":
            this.TC = null;
            break;
         case "compare":
            String str = this.SE.toString().trim();
            String str2 = kuro.hud.widget.WidgetComponent4.get().getTextMain();
            if (!str.isEmpty() && !str.equals(str2)) {
               kuro.hud.widget.WidgetComponent4.get().matches(str2);
               this.TC = WidgetComponent2.computeList(str2, str);
               this.TD = str2 + "  vs  " + str;
               this.St.remove("COMPARE");
            } else {
               NotifyComponent.applyExtra("Config", "Type the name of another config to compare with " + str2);
            }
            break;
         case "clearkey":
            this.apply(entry3.TR);
            if (entry3.TR instanceof RegistryComponent4 registryComponent4) {
               registryComponent4.applyMain(-1);
            } else if (entry3.TR instanceof kuro.core.world.WorldComponent worldComponent) {
               worldComponent.apply(-1);
            }

            if (this.SF == entry3.TR) {
               this.SF = null;
            }

            kuro.hud.widget.WidgetComponent4.get().updateExtra();
            break;
         case "fav":
            QolConfig.get().apply((RegistryComponent4)entry3.TR);
            break;
         case "hold":
            RegistryComponent4 registryComponent42 = (RegistryComponent4)entry3.TR;
            boolean flag3 = registryComponent42.checkCore();
            this.apply(() -> registryComponent42.applyMain(flag3));
            registryComponent42.applyMain(!flag3);
            kuro.hud.widget.WidgetComponent4.get().updateExtra();
            break;
         case "block":
            QolConfig.get().apply((RegistryComponent4)entry3.TR, QolConfig.getText());
            break;
         case "changed":
            this.SN = !this.SN;
            break;
         case "allcols":
            boolean flag4 = this.Sp.stream().anyMatch(arg -> !this.Ss.getOrDefault(arg.getObject(), false));

            for (MenuScreen.Entry mapEntry : this.Sp) {
               this.Ss.put(mapEntry.getObject(), flag4);
            }

            if (flag4) {
               this.Sr.clear();
            }
            break;
         case "num":
            this.SP = (WorldComponent9<?>)entry3.TR;
            this.SH.setLength(0);
            if (this.SP instanceof WorldComponent10 worldComponent10) {
               this.SH.append(formatText(worldComponent10.getDoubleMain(), worldComponent10.getDouble()));
            } else if (this.SP instanceof WorldComponent7 worldComponent7) {
               this.SL = dVal >= entry3.TPAlt() + entry3.getDoubleNext() / 2.0;
               this.SH.append(formatText(this.SL ? worldComponent7.getDoubleMain() : worldComponent7.getDouble(), worldComponent7.getDoubleExtra()));
            }
            break;
         case "share":
            String str3 = kuro.hud.widget.WidgetComponent4.get().getTextExtra();
            WidgetComponent5.apply(str3);
            NotifyComponent.applySub("Config", "Code for " + kuro.hud.widget.WidgetComponent4.get().getTextMain() + " copied");
            break;
         case "paste":
            String str4 = kuro.hud.widget.WidgetComponent4.get().formatText(WidgetComponent5.getText().trim(), this.SE.toString().trim());
            if (str4 == null) {
               NotifyComponent.apply("Config", "Clipboard has no valid config code");
            } else {
               kuro.hud.widget.WidgetComponent4.get().matchesSub(str4);
               this.SE.setLength(0);
               this.SE.append(str4);
               NotifyComponent.applySub("Config", "Imported and loaded " + str4);
            }
            break;
         case "autoserver":
            String str5 = QolConfig.getText();
            String str6 = kuro.hud.widget.WidgetComponent4.get().getTextMain();
            QolConfig.get().apply(str5, str6);
            boolean flag5 = str6.equals(QolConfig.get().formatText(str5));
            NotifyComponent.applyExtra("Config", flag5 ? str6 + " loads on " + str5 : "Auto-load off for " + str5);
            break;
         case "layout":
            if (num == 1) {
               QolConfig.get().applyAlt((String)entry3.TR);
            } else {
               QolConfig.get().apply((String)entry3.TR);
            }
            break;
         case "savelayout":
            String str7 = this.SE.toString().trim();
            QolConfig.get().applyNext(str7.isEmpty() ? "Layout " + (QolConfig.get().getList().size() + 1) : str7);
            break;
         case "head":
            this.Ss.put(entry3.TR, !this.Ss.getOrDefault(entry3.TR, false));
            break;
         case "more":
            this.Sr.put(entry3.TR, !this.Sr.getOrDefault(entry3.TR, false));
            break;
         case "mod":
            RegistryComponent4 registryComponent43 = (RegistryComponent4)entry3.TR;
            if (num == 0 && click.hasShift()) {
               QolConfig.get().apply(registryComponent43);
            } else if (num == 0) {
               this.apply(registryComponent43);
               registryComponent43.updateAux();
            } else if (num == 1) {
               this.Sr.put(registryComponent43, !this.Sr.getOrDefault(registryComponent43, false));
               this.Th = registryComponent43;
            } else if (num == 2) {
               this.SF = registryComponent43;
            }
            break;
         case "bind":
            this.SF = this.SF == entry3.TR ? null : entry3.TR;
            break;
         case "color":
            GuiComponent18.apply(this.client, new ScreenScreen5(this, (WorldComponent6)entry3.TR));
            break;
         case "bool":
            this.apply((WorldComponent8)entry3.TR);
            ((WorldComponent8)entry3.TR).apply(!((WorldComponent8)entry3.TR).getBoolean());
            break;
         case "seg":
            WorldComponent12 worldComponent12 = (WorldComponent12)entry3.TR;
            this.apply(worldComponent12);
            worldComponent12.apply(worldComponent12.getList().get((Integer)entry3.TS));
            break;
         case "dropdown":
            if (num == 1) {
               this.apply((WorldComponent9<?>)entry3.TR);
               ((WorldComponent12)entry3.TR).update();
            } else {
               this.Tc = this.Tc == entry3.TR ? null : (WorldComponent12)entry3.TR;
               this.St.remove("DROPDOWN");
            }
            break;
         case "ddscrim":
            this.Tc = null;
            break;
         case "pvbox":
            this.Tw = dVal2 > this.Tn[1] + 26.0;
            this.Tv = !this.Tw;
            this.Tq = dVal - this.Tn[0];
            this.Tr = dVal2 - this.Tn[1];
            break;
         case "dditem":
            this.apply(this.Tc);
            this.Tc.apply((String)entry3.TR);
            this.Tc = null;
            break;
         case "cycle":
            this.apply((WorldComponent9<?>)entry3.TR);
            if (entry3.TR instanceof WorldComponent12 worldComponent122) {
               if (num == 1) {
                  worldComponent122.update();
               } else {
                  worldComponent122.updateAlt();
               }
            } else if (entry3.TR instanceof WorldComponent3 worldComponent3) {
               worldComponent3.update();
            }
            break;
         case "slider":
            this.apply((WorldComponent9<?>)entry3.TR);
            this.SI = entry3;
            if (entry3.TR instanceof WorldComponent7 worldComponent72) {
               double[] dValArr = (double[])entry3.TS;
               double dVal3 = computeDoubleSub((dVal - dValArr[0]) / dValArr[1]);
               double dVal4 = worldComponent72.getDoubleAlt() - worldComponent72.getDoubleNext();
               double dVal5 = (worldComponent72.getDouble() - worldComponent72.getDoubleNext()) / dVal4;
               double dVal6 = (worldComponent72.getDoubleMain() - worldComponent72.getDoubleNext()) / dVal4;
               this.SJ = Math.abs(dVal3 - dVal6) <= Math.abs(dVal3 - dVal5);
               this.SK = dVal5 == dVal6;
            }

            this.apply(dVal);
            break;
         case "edit":
            this.SG = (WorldComponent5)entry3.TR;
            this.SH.setLength(0);
            this.SH.append(this.SG.getText());
            break;
         case "search":
            this.SC.updateMain();
            break;
         case "name":
            this.SD = true;
            break;
         case "cfg":
            this.SE.setLength(0);
            this.SE.append((String)entry3.TR);
            kuro.hud.widget.WidgetComponent4.get().matchesSub((String)entry3.TR);
            break;
         case "save":
            String str8 = this.SE.toString().trim();
            if (str8.isEmpty()) {
               str8 = kuro.hud.widget.WidgetComponent4.get().getTextMain();
            }

            kuro.hud.widget.WidgetComponent4.get().matches(str8);
            break;
         case "load":
            String str9 = this.SE.toString().trim();
            if (!str9.isEmpty()) {
               kuro.hud.widget.WidgetComponent4.get().matchesSub(str9);
            }
            break;
         case "delete":
            String str10 = this.SE.toString().trim();
            if (str10.isEmpty()) {
               str10 = kuro.hud.widget.WidgetComponent4.get().getTextMain();
            }

            if (kuro.hud.widget.WidgetComponent4.get().getList().size() > 1) {
               kuro.hud.widget.WidgetComponent4.get().matchesMain(str10);
            }

            this.SE.setLength(0);
      }

      return true;
   }

   public void apply(double d) {
      if (this.SI != null) {
         double[] dValArr = (double[])this.SI.TS;
         double dVal = computeDoubleSub((d - dValArr[0]) / dValArr[1]);
         if (this.SI.TR instanceof WorldComponent10 worldComponent10) {
            double dVal2 = worldComponent10.getDoubleNext() + dVal * (worldComponent10.getDoubleAlt() - worldComponent10.getDoubleNext());
            double dVal3 = worldComponent10.getDouble();
            if (dVal3 > 0.0) {
               dVal2 = Math.round(dVal2 / dVal3) * dVal3;
            }

            worldComponent10.apply(Math.max(worldComponent10.getDoubleNext(), Math.min(worldComponent10.getDoubleAlt(), dVal2)));
         } else if (this.SI.TR instanceof WorldComponent7 worldComponent7) {
            double dVal4 = worldComponent7.getDoubleNext() + dVal * (worldComponent7.getDoubleAlt() - worldComponent7.getDoubleNext());
            double dVal5 = worldComponent7.getDoubleExtra();
            if (dVal5 > 0.0) {
               dVal4 = Math.round(dVal4 / dVal5) * dVal5;
            }

            if (this.SK && dVal4 != worldComponent7.getDouble()) {
               this.SJ = dVal4 > worldComponent7.getDouble();
               this.SK = false;
            }

            if (this.SJ) {
               worldComponent7.applyAlt(Math.max(dVal4, worldComponent7.getDouble()));
            } else {
               worldComponent7.apply(Math.min(dVal4, worldComponent7.getDoubleMain()));
            }
         }
      }
   }

   public boolean mouseDragged(Click click, double offsetX, double offsetY) {
      if (this.Tw) {
         if (this.Tm != null) {
            this.Tm.mouseDragged(click, offsetX, offsetY);
            this.Ts += offsetX * 2.5;
            this.Tt = Math.max(-50.0, Math.min(50.0, this.Tt - offsetY * 2.5));
         }

         return true;
      } else if (this.Tv) {
         this.To = this.computeDoubleNext(click.x()) - this.Tq;
         this.Tp = this.computeDoubleAlt(click.y()) - this.Tr;
         return true;
      } else if (this.SI != null) {
         this.apply(this.computeDoubleNext(click.x()));
         return true;
      } else {
         return super.mouseDragged(click, offsetX, offsetY);
      }
   }

   public boolean mouseReleased(Click click) {
      this.SI = null;
      this.Tv = this.Tw = false;
      return super.mouseReleased(click);
   }

   public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
      MenuScreen.Entry3 entry3 = null;

      for (MenuScreen.Entry3 entry32 : this.Sv) {
         if (entry32.TQ.equals("body")
            && entry32.matches(this.computeDoubleNext(mouseX), this.computeDoubleAlt(mouseY))
            && (
               this.Tc != null
                  ? "DROPDOWN".equals(entry32.TR)
                  : (this.TC != null ? "COMPARE".equals(entry32.TR) : (this.Tz ? "HUDPAGE".equals(entry32.TR) : !this.SO || "KEYBINDS".equals(entry32.TR)))
            )) {
            entry3 = entry32;
         }
      }

      if (entry3 != null) {
         double[] dValArr = this.St.computeIfAbsent(entry3.TR, object -> new double[2]);
         double[] dValArr2 = (double[])entry3.TS;
         dValArr[0] = Math.max(0.0, Math.min(dValArr[0] - verticalAmount * 40.0, Math.max(0.0, dValArr2[0] - dValArr2[1])));
      }

      return true;
   }

   public void apply(int i) {
      this.apply(this.SF);
      if (this.SF instanceof RegistryComponent4 registryComponent4) {
         registryComponent4.applyMain(i > 0 && !kuro.core.world.WorldComponent.matchesAlt(i) ? i | kuro.core.world.WorldComponent.getInt() : i);
      } else if (this.SF instanceof kuro.core.world.WorldComponent worldComponent) {
         worldComponent.apply(i);
      }

      this.SF = null;
   }

   public void updateSub() {
      if (this.SG != null && !this.SG.getText().equals(this.SH.toString())) {
         this.apply(this.SG);
         this.SG.apply(this.SH.toString());
      }

      this.SG = null;
   }

   public void updateCore() {
      WorldComponent9 worldComponent9 = this.SP;
      this.SP = null;
      String str = this.SH.toString().replace(",", ".").replaceAll("[^0-9.\\- ]", "").trim();

      try {
         if (worldComponent9 instanceof WorldComponent10 worldComponent10) {
            double dVal = Double.parseDouble(str);
            this.apply(worldComponent10);
            worldComponent10.apply(Math.max(worldComponent10.getDoubleNext(), Math.min(worldComponent10.getDoubleAlt(), dVal)));
         } else if (worldComponent9 instanceof WorldComponent7 worldComponent7) {
            double dVal2 = Math.max(worldComponent7.getDoubleNext(), Math.min(worldComponent7.getDoubleAlt(), Double.parseDouble(str)));
            this.apply(worldComponent7);
            if (this.SL) {
               if (dVal2 < worldComponent7.getDouble()) {
                  worldComponent7.apply(dVal2);
               }

               worldComponent7.applyAlt(dVal2);
            } else {
               worldComponent7.apply(dVal2);
            }
         }
      } catch (RuntimeException err) {
      }
   }

   public boolean keyReleased(KeyInput input) {
      int num = GlComponent3.computeIntNext(input.key());
      if (this.SF instanceof RegistryComponent4 && this.TE == num) {
         this.TE = -1;
         this.apply(num);
         return true;
      } else {
         return super.keyReleased(input);
      }
   }

   public boolean keyPressed(KeyInput input) {
      int num = GlComponent3.computeIntNext(input.key());
      if (num == 256 && this.Tc != null) {
         this.Tc = null;
         return true;
      }

      if (num == 256 && this.SF != null) {
         this.TE = -1;
         this.SF = null;
         return true;
      }

      if (this.SF instanceof RegistryComponent4 && kuro.core.world.WorldComponent.matchesAlt(num)) {
         this.TE = num;
         return true;
      }

      this.TE = -1;
      if (this.SF != null) {
         if (num == 256) {
            this.SF = null;
         } else if (num != 259 && num != 261) {
            this.apply(num);
         } else {
            this.apply(-1);
         }

         return true;
      } else {
         StringBuilder sb = this.SG == null && this.SP == null ? (this.SD ? this.SE : null) : this.SH;
         if (sb != null) {
            if (num == 259 && sb.length() > 0) {
               sb.setLength(sb.length() - 1);
            } else if (num != 257 && num != 335) {
               if (num == 256) {
                  if (this.SP != null) {
                     this.SP = null;
                  } else if (this.SG != null) {
                     this.SG = null;
                  } else {
                     this.SD = false;
                  }
               }
            } else {
               if (this.SG != null) {
                  this.updateSub();
               }

               if (this.SP != null) {
                  this.updateCore();
               }

               this.SD = false;
            }

            return true;
         } else if (this.SC.checkNext()) {
            if (num == 256) {
               this.SC.updateNext();
            }

            if (num != 256 && num != 257 && num != 335) {
               this.SC.matches(input);
            } else {
               this.SC.updateAlt();
            }

            return true;
         } else if (num == 90 && input.hasCtrlOrCmd()) {
            this.updateNext();
            return true;
         } else if (num == 256 && this.TC != null) {
            this.TC = null;
            return true;
         } else if (num == 256 && this.SO) {
            this.SO = false;
            return true;
         } else if (num == 47) {
            this.SC.updateMain();
            this.SM = true;
            return true;
         } else if (this.matchesAlt(num)) {
            this.close();
            return true;
         } else {
            return super.keyPressed(input);
         }
      }
   }

   public boolean matchesAlt(int i) {
      return (i == 256 || i == this.getInt() || i == IdComponent3.getInt())
         && this.SF == null
         && this.SG == null
         && this.SP == null
         && !this.SD
         && !this.SC.checkNext()
         && !this.SO
         && this.TC == null;
   }

   public boolean charTyped(CharInput input) {
      StringBuilder sb = this.SG == null && this.SP == null ? (this.SD ? this.SE : null) : this.SH;
      if (sb == null && !this.SC.checkNext()) {
         return false;
      }

      String str = input.asString();
      if (this.SM) {
         this.SM = false;
         if (str.equals("/")) {
            return true;
         }
      }

      if (sb == null) {
         this.SC.applyAlt(str);
      } else if (sb.length() < 48) {
         sb.append(str);
      }

      return true;
   }

   static {
      Sn.put("COMBAT", DrawComponent7.compute("M14.5 17.5L3 6V3H6L17.5 14.5M13 19L19 13M16 16L20 20M19 21L21 19"));
      Sn.put("BLATANT", new DrawComponent7().compute(12.0, 12.0, 9.0).compute(12.0, 12.0, 3.0));
      Sn.put("MOVEMENT", DrawComponent7.compute("M13 2L4 14H11L10 22L19 10H12Z"));
      Sn.put("RENDER", DrawComponent7.compute("M2 12C2 12 5.5 5 12 5C18.5 5 22 12 22 12C22 12 18.5 19 12 19C5.5 19 2 12 2 12Z").compute(12.0, 12.0, 3.0));
      Sn.put("WORLD", DrawComponent7.compute("M3 12H21M12 3C16.5 8 16.5 16 12 21M12 3C7.5 8 7.5 16 12 21").compute(12.0, 12.0, 9.0));
      Sn.put(
         "MISC", DrawComponent7.compute("M12 2V5M12 19V22M4.9 4.9L7 7M17 17L19.1 19.1M2 12H5M19 12H22M4.9 19.1L7 17M17 7L19.1 4.9").compute(12.0, 12.0, 3.0)
      );
      Sn.put("INTERFACE", DrawComponent7.compute("M7 21H17").compute(3.0, 4.0, 18.0, 14.0, 2.0));
      Sn.put("FAVS", DrawComponent7.compute("M12 3L14.8 8.6L21 9.5L16.5 13.9L17.6 20L12 17.1L6.4 20L7.5 13.9L3 9.5L9.2 8.6Z"));
      Sn.put("CONFIGS", DrawComponent7.compute("M4 4H16L20 8V20H4ZM8 4V10H16V4M8 20V14H16V20"));
   }

   public record Entry(String TI, String TJ, RegistryMode TK, List<RegistryComponent4> TL) {

      public boolean check() {
         return this.TI.equals("CONFIGS");
      }

      public Object getObject() {
         return this.TK != null ? this.TK : this.TI;
      }

      public String TJAlt() {
         return this.TI;
      }

      public String getText() {
         return this.TJ;
      }

      public RegistryMode TKAlt() {
         return this.TK;
      }

      public List<RegistryComponent4> TLAlt() {
         return this.TL;
      }
   }

   public record Entry2(double TY, double TZ, double Ua, double Ub, String Uc) {

      public double UbAlt() {
         return this.TY;
      }

      public double getDoubleNext() {
         return this.TZ;
      }

      public double getDouble() {
         return this.Ua;
      }

      public double getDoubleAlt() {
         return this.Ub;
      }

      public String UcAlt() {
         return this.Uc;
      }
   }

   public record Entry3(double TM, double TN, double TO, double TP, String TQ, Object TR, Object TS) {

      public boolean matches(double d, double e) {
         return d >= this.TM && d < this.TM + this.TO && e >= this.TN && e < this.TN + this.TP;
      }

      public double TPAlt() {
         return this.TM;
      }

      public double getDoubleAlt() {
         return this.TN;
      }

      public double getDoubleNext() {
         return this.TO;
      }

      public double getDouble() {
         return this.TP;
      }

      public String TQAlt() {
         return this.TQ;
      }

      public Object TSAlt() {
         return this.TR;
      }

      public Object getObject() {
         return this.TS;
      }
   }

   public record Entry4(RegistryComponent4 TG, kuro.core.world.WorldComponent TH) {

      public int getInt() {
         int num = this.TH == null ? this.TG.getInt() : this.TH.getInteger();
         return this.TH != null && num >= 0 && num < 8 ? 1000 + num : num;
      }

      public Object getObject() {
         return this.TH == null ? this.TG : this.TH;
      }

      public RegistryComponent4 TGAlt() {
         return this.TG;
      }

      public kuro.core.world.WorldComponent THAlt() {
         return this.TH;
      }
   }

   public record Entry5(TargetModule.Entry2 TT, double TU, double TV, double TW, List<String> TX) {

      public TargetModule.Entry2 TTAlt() {
         return this.TT;
      }

      public double TWAlt() {
         return this.TU;
      }

      public double getDoubleAlt() {
         return this.TV;
      }

      public double getDouble() {
         return this.TW;
      }

      public List<String> TXAlt() {
         return this.TX;
      }
   }
}
