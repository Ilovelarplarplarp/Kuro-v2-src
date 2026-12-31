package kuro.render.item;

import java.io.IOException;
import java.nio.file.Files;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kuro.core.color.ColorComponent2;
import kuro.render.draw.DrawComponent7;
import kuro.render.draw.DrawComponent8;
import kuro.render.draw.DrawComponent9;
import kuro.render.draw.DrawData;
import kuro.render.draw.DrawData2;
import kuro.render.gl.GlComponent3;
import kuro.render.gl.GlComponent4;
import kuro.render.gui.GuiComponent18;
import kuro.script.ScriptComponent2;
import kuro.script.ScriptComponent3;
import kuro.ui.menu.MenuScreen;
import kuro.ui.notify.NotifyComponent;
import kuro.ui.theme.ThemeComponent9;
import kuro.ui.widget.WidgetComponent4;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;

public final class ItemScreen extends Screen {
   public static final ThemeComponent9 awG = new ThemeComponent9("scripts");
   public static final double awH = 240.0;
   public static final double awI = 76.0;
   public static final double awJ = 128.0;
   public static final double awK = 228.0;
   public static final DrawData awL = new DrawData(0.9568627450980393, 0.9568627450980393, 0.9647058823529412, 1.0);
   public static final DrawData awM = awL.computeAlt(0.62);
   public static final DrawData awN = awL.computeAlt(0.38);
   public static final DrawData awO = new DrawData(0.047058823529411764, 0.047058823529411764, 0.054901960784313725, 0.82);
   public static final DrawData awP = new DrawData(1.0, 1.0, 1.0, 0.07);
   public static final DrawData awQ = new DrawData(1.0, 0.36470588235294116, 0.4235294117647059, 1.0);
   public static final DrawComponent7 awR = DrawComponent7.compute("M15 18L9 12L15 6");
   public static final DrawComponent7 awS = DrawComponent7.compute("M12 5V19M5 12H19");
   public static final DrawComponent7 awT = DrawComponent7.compute("M8 5L19 12L8 19Z");
   public static final DrawComponent7 awU = DrawComponent7.compute("M7 7H17V17H7Z");
   public static final DrawComponent7 awV = DrawComponent7.compute("M4 7H20M9 7V4H15V7M6 7L7 20H17L18 7");
   public static final DrawComponent7 awW = DrawComponent7.compute("M3 6H9L11 8H21V19H3Z");
   public static final DrawComponent7 awX = DrawComponent7.compute("M8 7L3 12L8 17M16 7L21 12L16 17");
   public static final DrawComponent7 awY = DrawComponent7.compute("M4 5H14V10H4ZM8 10V14H20V19H8Z");
   public final ItemComponent awZ = new ItemComponent();
   public final ItemComponent2 axa = new ItemComponent2();
   public List<String> axb = new ArrayList<>();
   public Set<String> axc = new HashSet<>();
   public String ajg;
   public boolean axd;
   public boolean axe;
   public long axf;
   public long axg;
   public long axh;
   public final StringBuilder axi = new StringBuilder();
   public boolean SD;
   public double Sy = 1.0;
   public double Sz;
   public double SA;
   public double SB;
   public double axj;
   public double axk;
   public double axl;
   public long longVal = -1L;
   public long Sw = System.nanoTime();
   public DrawData Se = DrawData.asL;
   public final Map<Object, double[]> axm = new HashMap<>();
   public long Su;
   public final List<ItemScreen.Entry> axn = new ArrayList<>();
   public String axo;
   public static final List<ItemScreen.Entry2> axp = List.of(
      new ItemScreen.Entry2("Events", "Every tick", "JsMacros.on(\"Tick\", (event) => {\n  |\n});", "Runs 20 times a second"),
      new ItemScreen.Entry2(
         "Events",
         "Key pressed",
         "JsMacros.on(\"Key\", (event) => {\n  if (event.action == 1 && event.key == \"key.keyboard.r\") {\n    |\n  }\n});",
         "event.key is like key.keyboard.r; action 1 = press, 0 = release"
      ),
      new ItemScreen.Entry2(
         "Events",
         "Chat message",
         "JsMacros.on(\"RecvMessage\", (event) => {\n  if (event.text.indexOf(\"|\") >= 0) {\n    \n  }\n});",
         "event.text is the whole line"
      ),
      new ItemScreen.Entry2("Events", "Took damage", "JsMacros.on(\"Damage\", (event) => {\n  |\n});", "event.damage and event.health"),
      new ItemScreen.Entry2("Events", "Died", "JsMacros.on(\"Death\", (event) => {\n  |\n});", ""),
      new ItemScreen.Entry2(
         "Events",
         "Module toggled",
         "JsMacros.on(\"ModuleToggle\", (event) => {\n  if (event.module == \"Sprint\" && event.enabled) {\n    |\n  }\n});",
         "event.module and event.enabled"
      ),
      new ItemScreen.Entry2("Chat", "Chat.log", "Chat.log(\"|\");", "Shows a line in your chat only"),
      new ItemScreen.Entry2("Chat", "Chat.say", "Chat.say(\"|\");", "Sends a message, or a command if it starts with /"),
      new ItemScreen.Entry2("Chat", "Chat.toast", "Chat.toast(\"Title\", \"|\");", "A pop-up notification"),
      new ItemScreen.Entry2("Player", "Position", "var p = Player.getPlayer();\nChat.log(p.getX() + \" \" + p.getY() + \" \" + p.getZ());|", "getX, getY, getZ"),
      new ItemScreen.Entry2("Player", "Health", "Player.getPlayer().getHealth()|", "Also getHunger, getMaxHealth"),
      new ItemScreen.Entry2("Player", "Look at", "Player.getPlayer().lookAt(|0, 0);", "Yaw and pitch in degrees"),
      new ItemScreen.Entry2("Player", "Held item", "Player.getPlayer().getMainHand()|", "Name like \"Diamond Sword\""),
      new ItemScreen.Entry2("Player", "Select slot", "Player.getPlayer().selectSlot(|0);", "Hotbar 0 to 8"),
      new ItemScreen.Entry2("Keys", "Hold a key", "KeyBind.keyBind(\"|jump\", true);", "forward, back, left, right, jump, sneak, sprint, attack, use…"),
      new ItemScreen.Entry2(
         "Keys", "Press for a while", "KeyBind.keyBind(\"use\", true);\nClient.waitTick(|20);\nKeyBind.keyBind(\"use\", false);", "20 ticks = 1 second"
      ),
      new ItemScreen.Entry2("Keys", "Is key held", "KeyBind.isPressed(\"|sneak\")", ""),
      new ItemScreen.Entry2("Timing", "Wait ticks", "Client.waitTick(|20);", "20 ticks = 1 second"),
      new ItemScreen.Entry2("Timing", "Sleep", "Time.sleep(|1000);", "Milliseconds"),
      new ItemScreen.Entry2("Timing", "Loop forever", "while (true) {\n  |\n  Client.waitTick(1);\n}", "Waits a tick each round so the game keeps running"),
      new ItemScreen.Entry2("World", "Block at", "World.getBlock(|x, y, z)", "Id like minecraft:stone"),
      new ItemScreen.Entry2("World", "Players nearby", "World.getPlayers()|", "Names of loaded players"),
      new ItemScreen.Entry2("World", "Nearest player", "World.nearestPlayer()|", "Distance in blocks, -1 if none"),
      new ItemScreen.Entry2("World", "Dimension", "World.getDimension()|", "overworld, the_nether, the_end"),
      new ItemScreen.Entry2("Kuro+", "Toggle module", "Kuro.toggle(\"|Sprint\");", "Any Kuro+ module by name"),
      new ItemScreen.Entry2("Kuro+", "Turn module on", "Kuro.setEnabled(\"|Sprint\", true);", ""),
      new ItemScreen.Entry2("Kuro+", "Is module on", "Kuro.isEnabled(\"|Sprint\")", ""),
      new ItemScreen.Entry2("Kuro+", "Notify", "Kuro.notify(\"|\");", "Kuro+ pop-up"),
      new ItemScreen.Entry2("Kuro+", "Log to console", "console.log(|);", "Shows below the editor"),
      new ItemScreen.Entry2("Kuro+", "Shared variable", "GlobalVars.putInt(\"|count\", 1);", "Shared between every script")
   );

   public ItemScreen() {
      super(Text.literal("Scripts"));
   }

   public void init() {
      this.updateAlt();
      if (this.ajg == null && !this.axb.isEmpty()) {
         this.apply(this.axb.get(0));
      }
   }

   public boolean shouldPause() {
      return false;
   }

   public void updateAlt() {
      this.axb = ScriptComponent2.get().getList();
      this.axc = new HashSet<>();

      for (String str : this.axb) {
         if (ScriptComponent2.get().matchesMain(str)) {
            this.axc.add(str);
         }
      }

      this.axf = System.currentTimeMillis();
      if (this.ajg != null && !this.axb.contains(this.ajg)) {
         this.ajg = null;
      }
   }

   public void apply(String string) {
      this.updateNext();
      this.ajg = string;
      this.SD = false;
      ScriptComponent2 scriptComponent2 = ScriptComponent2.get();
      this.axd = scriptComponent2.matchesMain(string);
      this.axe = !this.axd;
      if (this.axd) {
         this.axa.apply(ScriptComponent3.Part.compute(scriptComponent2.formatText(scriptComponent2.computePathAlt(string))));
      }

      this.awZ.apply(this.axd ? this.axa.avh.getTextAlt() : scriptComponent2.formatText(scriptComponent2.computePath(string)));
      this.awZ.awy = this.axd;
      this.axk = 1.0E9;
   }

   public void updateNext() {
      if (this.ajg != null) {
         ScriptComponent2 scriptComponent2 = ScriptComponent2.get();
         if (this.axd && this.axa.flag) {
            scriptComponent2.apply(scriptComponent2.computePathAlt(this.ajg), this.axa.avh.getText());
            String str = this.axa.avh.getTextAlt();
            scriptComponent2.apply(scriptComponent2.computePath(this.ajg), str);
            this.awZ.apply(str);
            this.awZ.awy = true;
            this.axa.flag = false;
         } else if (!this.axd && this.awZ.flag) {
            scriptComponent2.apply(scriptComponent2.computePath(this.ajg), this.awZ.getText());
            this.awZ.flag = false;
         }
      }
   }

   public void close() {
      this.updateNext();
      GuiComponent18.apply(MinecraftClient.getInstance(), new MenuScreen());
   }

   public void removed() {
      this.updateNext();
   }

   public double computeDouble(Object object, double d, double e) {
      double[] dValArr = this.axm.computeIfAbsent(object, objectx -> new double[]{d, -1.0});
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
      double[] dValArr = this.axm.computeIfAbsent(List.of(object, "spring"), objectx -> new double[]{d, 0.0, -1.0});
      if (dValArr[2] == this.Su) {
         return dValArr[0];
      }

      dValArr[2] = this.Su;
      double dVal = Math.min(this.SB, 0.05);

      for (int num = 0; num < 4; num++) {
         double dVal2 = dVal / 4.0;
         dValArr[1] += (420.0 * (d - dValArr[0]) - 24.0 * dValArr[1]) * dVal2;
         dValArr[0] += dValArr[1] * dVal2;
      }

      return dValArr[0];
   }

   public void apply(double d, double e, double f, double g, String string, Object object) {
      this.axn.add(new ItemScreen.Entry(d, e, f, g, string, object));
   }

   public ItemScreen.Entry compute(double d, double e) {
      for (int num = this.axn.size() - 1; num >= 0; num--) {
         if (this.axn.get(num).matches(d, e)) {
            return this.axn.get(num);
         }
      }

      return null;
   }

   public boolean matches(double d, double e, double f, double g) {
      return this.Sz >= d && this.Sz < d + f && this.SA >= e && this.SA < e + g;
   }

   public double computeDouble(String string, Object object, String string2, DrawComponent7 arg, double d, double e, double f, boolean bl, DrawData arg2) {
      DrawData2 drawData2 = DrawData2.compute(12.0, 600);
      double dVal = drawData2.computeDouble(string2) + (arg != null ? 38 : 24);
      boolean flag2 = this.matches(d, e, dVal, f);
      double dVal2 = this.computeDouble(List.of(string, String.valueOf(object), string2), flag2 ? 1.0 : 0.0, 18.0);
      DrawData drawData = arg2 != null ? arg2 : this.Se;
      if (bl) {
         DrawComponent9.apply(d, e, dVal, f, f / 2.0, drawData.compute(DrawData.asL, 1.0 - 0.12 * dVal2));
      } else {
         DrawComponent9.apply(d, e, dVal, f, f / 2.0, new DrawData(1.0, 1.0, 1.0, 0.05 + 0.05 * dVal2));
         DrawComponent9.apply(d, e, dVal, f, f / 2.0, 1.0, arg2 != null ? arg2.computeAlt(0.5) : awP);
      }

      DrawData drawData3 = bl
         ? (0.299 * drawData.asJAlt() + 0.587 * drawData.getDoubleNext() + 0.114 * drawData.getDouble() > 0.6 ? new DrawData(0.0, 0.0, 0.0, 1.0) : DrawData.asL)
         : (arg2 != null ? arg2 : awL.compute(awM, dVal2));
      double dVal3 = d + 12.0;
      if (arg != null) {
         DrawComponent9.apply(arg, d + 10.0, e + f / 2.0 - 7.0, 14.0, 24.0, 2.2, drawData3);
         dVal3 = d + 28.0;
      }

      DrawComponent9.computeDouble(drawData2, string2, dVal3, e + drawData2.computeDoubleAlt(f), drawData3);
      this.apply(d, e, dVal, f, string, object);
      return dVal;
   }

   public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
      this.apply(mouseX, mouseY);
      awG.apply(context);
      super.render(context, mouseX, mouseY, deltaTicks);
   }

   public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
      if (MinecraftClient.getInstance().world != null) {
         this.applyBlur(context);
      }
   }

   public double getDouble() {
      return MinecraftClient.getInstance().getWindow().getFramebufferWidth() / Math.max(1.0, this.width);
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
      this.Sy = Math.max(0.5, Math.min(num / 1280.0, num2 / 760.0));
      this.Sz = i * this.getDouble() / this.Sy;
      this.SA = j * this.getDouble() / this.Sy;
      if (System.currentTimeMillis() - this.axf > 1500L) {
         this.updateAlt();
      }

      if (this.awZ.flag || this.axa.flag) {
         if (this.axg == 0L) {
            this.axg = System.currentTimeMillis();
         } else if (System.currentTimeMillis() - this.axg > 600L) {
            this.updateNext();
            this.axg = 0L;
         }
      }

      if (this.ajg != null && !this.axd || this.axe) {
         this.awZ.Oy = this.ajg == null ? -1 : ScriptComponent2.get().computeInt(this.ajg);
      }

      DrawComponent8 drawComponent8 = new DrawComponent8().get();

      try {
         DrawComponent9.updateNext();
         awG.apply(num, num2);
         awG.get().updateNext();
         DrawComponent9.apply(num, num2);
         DrawComponent9.updateSub();
         double dVal = Math.min(1.0, (longVal2 - this.Sw) / 1.0E9 / 0.25);
         DrawComponent9.apply(0.0, 0.0, num, num2, 0.0, new DrawData(0.0, 0.0, 0.0, (minecraftClient.world == null ? 1.0 : 0.6) * dVal));
         DrawComponent9.updateAlt();
         DrawComponent9.applyAlt(this.Sy, this.Sy);
         DrawComponent9.apply(dVal);
         double dVal2 = num / this.Sy;
         double dVal3 = num2 / this.Sy;
         this.axn.clear();
         this.axo = null;
         this.apply(dVal2);
         this.applyAlt(dVal3);
         if (this.ajg == null) {
            this.applyAlt(dVal2, dVal3);
         } else {
            this.apply(dVal2, dVal3);
         }

         DrawComponent9.updateMain();
         DrawComponent9.update();
      } finally {
         drawComponent8.updateAlt();
      }
   }

   public void apply(double d) {
      double dVal = 22.0;
      double dVal2 = 34.0;
      this.computeDouble("back", null, "Back", awR, 24.0, dVal, dVal2, false, null);
      DrawData2 drawData2 = DrawData2.compute(20.0, 700);
      DrawComponent9.computeDouble(drawData2, "Scripts", 124.0, dVal + drawData2.computeDoubleAlt(dVal2), awL);
      DrawData2 drawData22 = DrawData2.compute(11.5, 500);
      DrawComponent9.computeDouble(
         drawData22, "JavaScript and block scripts · JsMacros-style API", 124.0 + drawData2.computeDouble("Scripts") + 14.0, dVal + drawData22.computeDoubleAlt(dVal2) + 1.0, awN
      );
      double dVal3 = d - 24.0;
      DrawData2 drawData23 = DrawData2.compute(12.0, 600);
      dVal3 -= drawData23.computeDouble("Folder") + 38.0;
      this.computeDouble("folder", null, "Folder", awW, dVal3, dVal, dVal2, false, null);
      dVal3 -= drawData23.computeDouble("New code script") + 38.0 + 8.0;
      this.computeDouble("newcode", null, "New code script", awX, dVal3, dVal, dVal2, false, null);
      dVal3 -= drawData23.computeDouble("New block script") + 38.0 + 8.0;
      this.computeDouble("newblocks", null, "New block script", awY, dVal3, dVal, dVal2, true, null);
   }

   public void applyAlt(double d) {
      double dVal = 24.0;
      double dVal2 = 76.0;
      double dVal3 = 240.0;
      double dVal4 = d - 76.0 - 24.0;
      DrawComponent9.apply(dVal, dVal2, dVal3, dVal4, 14.0, awO);
      DrawComponent9.apply(dVal, dVal2, dVal3, dVal4, 14.0, 1.0, awP);
      DrawData2 drawData2 = DrawData2.compute(11.0, 700);
      DrawComponent9.computeDouble(drawData2, "YOUR SCRIPTS", dVal + 16.0, dVal2 + 26.0, awN);
      DrawData2 drawData22 = DrawData2.compute(11.0, 600);
      String str = String.valueOf(this.axb.size());
      DrawComponent9.computeDouble(drawData22, str, dVal + dVal3 - 16.0 - drawData22.computeDouble(str), dVal2 + 26.0, awN);
      double dVal5 = 50.0;
      double dVal6 = dVal2 + 40.0;
      DrawComponent9.updateAlt();
      DrawComponent9.applyAlt(dVal, dVal6, dVal3, dVal4 - 48.0);
      double dVal7 = this.axb.size() * (dVal5 + 4.0);
      this.axj = Math.max(0.0, Math.min(this.axj, dVal7 - (dVal4 - 48.0)));
      this.apply(dVal, dVal6, dVal3, dVal4 - 48.0, "listbody", null);
      ScriptComponent2 scriptComponent2 = ScriptComponent2.get();

      for (int num = 0; num < this.axb.size(); num++) {
         String str2 = this.axb.get(num);
         double dVal8 = dVal6 + num * (dVal5 + 4.0) - this.axj;
         boolean flag2 = str2.equals(this.ajg);
         boolean flag3 = this.matches(dVal + 8.0, dVal8, dVal3 - 16.0, dVal5);
         double dVal9 = this.computeDouble(List.of("row", str2), flag2 ? 1.0 : (flag3 ? 0.5 : 0.0), 18.0);
         DrawComponent9.apply(dVal + 8.0, dVal8, dVal3 - 16.0, dVal5, 10.0, new DrawData(1.0, 1.0, 1.0, 0.03 + 0.06 * dVal9));
         if (flag2) {
            DrawComponent9.apply(dVal + 8.0, dVal8 + 12.0, 3.0, dVal5 - 24.0, 1.5, this.Se);
         }

         boolean flag4 = scriptComponent2.matches(str2);
         boolean flag5 = scriptComponent2.matchesNext(str2);
         boolean flag6 = scriptComponent2.computeInt(str2) >= 0 && !flag4;
         DrawData2 drawData23 = DrawData2.compute(13.0, 600);
         String str3 = str2;

         while (drawData23.computeDouble(str3) > dVal3 - 110.0 && str3.length() > 3) {
            str3 = str3.substring(0, str3.length() - 2);
         }

         if (!str3.equals(str2)) {
            str3 = str3 + "…";
         }

         DrawComponent9.computeDouble(drawData23, str3, dVal + 22.0, dVal8 + 22.0, awL);
         boolean flag7 = this.axc.contains(str2);
         DrawData2 drawData24 = DrawData2.compute(9.5, 700);
         String str4 = flag7 ? "BLOCKS" : "JS";
         DrawData drawData = flag7 ? ItemComponent2.compute("Events") : this.Se;
         double dVal10 = drawData24.computeDouble(str4) + 10.0;
         DrawComponent9.apply(dVal + 22.0, dVal8 + 29.0, dVal10, 14.0, 4.0, drawData.computeAlt(0.18));
         DrawComponent9.computeDouble(drawData24, str4, dVal + 27.0, dVal8 + 29.0 + drawData24.computeDoubleAlt(14.0), drawData.compute(DrawData.asL, 0.7));
         String str5 = flag4 ? "Running" : (flag6 ? "Error" : (flag5 ? "On" : "Off"));
         DrawData drawData3 = flag4 ? this.Se : (flag6 ? awQ : (flag5 ? awM : awN));
         if (flag4) {
            DrawComponent9.apply(dVal + 22.0 + dVal10 + 10.0, dVal8 + 36.0, 3.0 + 0.6 * Math.sin(System.nanoTime() / 1.0E9 * 5.0), this.Se);
         } else {
            DrawComponent9.apply(dVal + 22.0 + dVal10 + 10.0, dVal8 + 36.0, 3.0, drawData3.computeAlt(0.8));
         }

         DrawComponent9.computeDouble(DrawData2.compute(10.5, 500), str5, dVal + 22.0 + dVal10 + 18.0, dVal8 + 40.0, drawData3);
         double dVal11 = dVal + dVal3 - 16.0 - 34.0;
         double dVal12 = dVal8 + dVal5 / 2.0 - 9.0;
         double dVal13 = this.computeDouble(List.of("sw", str2), flag5 ? 1.0 : 0.0, 14.0);
         double dVal14 = this.computeDouble(List.of("sw", str2), flag5 ? 1.0 : 0.0);
         DrawComponent9.apply(dVal11, dVal12, 34.0, 18.0, 9.0, this.Se.compute(new DrawData(1.0, 1.0, 1.0, 0.12), dVal13));
         DrawComponent9.apply(dVal11 + 2.0 + 16.0 * dVal14, dVal12 + 2.0, 14.0, 14.0, 7.0, DrawData.asL.compute(new DrawData(1.0, 1.0, 1.0, 0.75), dVal13));
         this.apply(dVal + 8.0, dVal8, dVal3 - 16.0, dVal5, "row", str2);
         this.apply(dVal11 - 4.0, dVal12 - 4.0, 42.0, 26.0, "switch", str2);
      }

      DrawComponent9.updateMain();
      if (this.axb.isEmpty()) {
         DrawData2 drawData25 = DrawData2.compute(11.5, 500);
         DrawComponent9.computeDouble(drawData25, "No scripts yet", dVal + 16.0, dVal6 + 24.0, awN);
      }
   }

   public void applyAlt(double d, double e) {
      double dVal = 276.0;
      double dVal2 = d - dVal - 24.0;
      double dVal3 = 76.0;
      double dVal4 = e - 76.0 - 24.0;
      DrawComponent9.apply(dVal, dVal3, dVal2, dVal4, 14.0, awO);
      DrawComponent9.apply(dVal, dVal3, dVal2, dVal4, 14.0, 1.0, awP);
      DrawData2 drawData2 = DrawData2.compute(22.0, 700);
      DrawData2 drawData22 = DrawData2.compute(13.0, 500);
      String str = "Make your first script";
      double dVal5 = dVal + dVal2 / 2.0;
      DrawComponent9.computeDouble(drawData2, str, dVal5 - drawData2.computeDouble(str) / 2.0, dVal3 + dVal4 / 2.0 - 60.0, awL);
      String[] strArr = new String[]{"Snap building blocks together: no code needed.", "Or write JavaScript with the same API as JsMacros."};

      for (int num = 0; num < strArr.length; num++) {
         DrawComponent9.computeDouble(drawData22, strArr[num], dVal5 - drawData22.computeDouble(strArr[num]) / 2.0, dVal3 + dVal4 / 2.0 - 28.0 + num * 20, awM);
      }

      DrawData2 drawData23 = DrawData2.compute(12.0, 600);
      double dVal6 = drawData23.computeDouble("New block script") + 38.0;
      double dVal7 = drawData23.computeDouble("New code script") + 38.0;
      double dVal8 = dVal5 - (dVal6 + dVal7 + 10.0) / 2.0;
      this.computeDouble("newblocks", null, "New block script", awY, dVal8, dVal3 + dVal4 / 2.0 + 24.0, 36.0, true, null);
      this.computeDouble("newcode", null, "New code script", awX, dVal8 + dVal6 + 10.0, dVal3 + dVal4 / 2.0 + 24.0, 36.0, false, null);
   }

   public void apply(double d, double e) {
      double dVal = 276.0;
      double dVal2 = d - dVal - 24.0;
      double dVal3 = 76.0;
      double dVal4 = e - 76.0 - 24.0;
      DrawComponent9.apply(dVal, dVal3, dVal2, dVal4, 14.0, awO);
      DrawComponent9.apply(dVal, dVal3, dVal2, dVal4, 14.0, 1.0, awP);
      ScriptComponent2 scriptComponent2 = ScriptComponent2.get();
      double dVal5 = dVal3 + 12.0;
      double dVal6 = 32.0;
      DrawData2 drawData2 = DrawData2.compute(16.0, 700);
      String str = this.SD ? this.axi.toString() : this.ajg;
      double dVal7 = Math.max(80.0, drawData2.computeDouble(str) + 20.0);
      boolean flag2 = this.matches(dVal + 12.0, dVal5, dVal7, dVal6);
      if (this.SD || flag2) {
         DrawComponent9.apply(dVal + 12.0, dVal5, dVal7, dVal6, 8.0, new DrawData(1.0, 1.0, 1.0, this.SD ? 0.08 : 0.04));
      }

      if (this.SD) {
         DrawComponent9.apply(dVal + 12.0, dVal5, dVal7, dVal6, 8.0, 1.0, this.Se.computeAlt(0.6));
      }

      DrawComponent9.computeDouble(drawData2, str, dVal + 22.0, dVal5 + drawData2.computeDoubleAlt(dVal6), awL);
      if (this.SD && System.nanoTime() / 530000000L % 2L == 0L) {
         DrawComponent9.apply(dVal + 22.0 + drawData2.computeDouble(str) + 1.0, dVal5 + 8.0, 1.5, dVal6 - 16.0, 0.75, this.Se);
      }

      this.apply(dVal + 12.0, dVal5, dVal7, dVal6, "name", null);
      if (flag2 && !this.SD) {
         DrawComponent9.computeDouble(DrawData2.compute(10.5, 500), "Click to rename", dVal + 12.0 + dVal7 + 8.0, dVal5 + 21.0, awN);
      }

      double dVal8 = dVal + 12.0 + dVal7 + (flag2 && !this.SD ? 100 : 14);
      if (this.axd) {
         DrawData2 drawData22 = DrawData2.compute(12.0, 600);
         double dVal9 = drawData22.computeDouble("Blocks") + 40.0;
         double dVal10 = drawData22.computeDouble("Code") + 40.0;
         double dVal11 = dVal9 + dVal10 + 8.0;
         DrawComponent9.apply(dVal8, dVal5, dVal11, dVal6, dVal6 / 2.0, new DrawData(1.0, 1.0, 1.0, 0.05));
         double dVal12 = this.computeDouble("tab", this.axe ? 1.0 : 0.0, 16.0);
         DrawComponent9.apply(dVal8 + 4.0 + dVal9 * dVal12, dVal5 + 4.0, this.axe ? dVal10 : dVal9, dVal6 - 8.0, (dVal6 - 8.0) / 2.0, this.Se.computeAlt(0.9));
         DrawComponent9.apply(awY, dVal8 + 12.0, dVal5 + dVal6 / 2.0 - 7.0, 14.0, 24.0, 2.0, this.axe ? awM : DrawData.asL);
         DrawComponent9.computeDouble(drawData22, "Blocks", dVal8 + 30.0, dVal5 + drawData22.computeDoubleAlt(dVal6), this.axe ? awM : DrawData.asL);
         DrawComponent9.apply(awX, dVal8 + dVal9 + 12.0, dVal5 + dVal6 / 2.0 - 7.0, 14.0, 24.0, 2.0, this.axe ? DrawData.asL : awM);
         DrawComponent9.computeDouble(drawData22, "Code", dVal8 + dVal9 + 30.0, dVal5 + drawData22.computeDoubleAlt(dVal6), this.axe ? DrawData.asL : awM);
         this.apply(dVal8, dVal5, dVal9 + 4.0, dVal6, "tab", false);
         this.apply(dVal8 + dVal9 + 4.0, dVal5, dVal10 + 4.0, dVal6, "tab", true);
      }

      double dVal13 = dVal + dVal2 - 12.0;
      boolean flag3 = scriptComponent2.matches(this.ajg);
      boolean flag4 = System.currentTimeMillis() - this.axh < 3000L;
      DrawData2 drawData23 = DrawData2.compute(12.0, 600);
      dVal13 -= (flag4 ? drawData23.computeDouble("Click again to delete") : drawData23.computeDouble("Delete")) + 38.0;
      this.computeDouble("delete", null, flag4 ? "Click again to delete" : "Delete", awV, dVal13, dVal5, dVal6, false, flag4 ? awQ : null);
      if (flag3) {
         double dVal14 = dVal13 - (drawData23.computeDouble("Stop") + 38.0 + 8.0);
         this.computeDouble("stop", null, "Stop", awU, dVal14, dVal5, dVal6, false, null);
         dVal13 = dVal14 - (drawData23.computeDouble("Restart") + 38.0 + 8.0);
         this.computeDouble("run", null, "Restart", awT, dVal13, dVal5, dVal6, true, null);
      } else {
         dVal13 -= drawData23.computeDouble("Run") + 38.0 + 8.0;
         this.computeDouble("run", null, "Run", awT, dVal13, dVal5, dVal6, true, null);
      }

      DrawData2 drawData24 = DrawData2.compute(10.5, 500);
      String str2 = !this.awZ.flag && !this.axa.flag ? "Saved" : "Saving…";
      DrawComponent9.computeDouble(drawData24, str2, dVal13 - 10.0 - drawData24.computeDouble(str2), dVal5 + drawData24.computeDoubleAlt(dVal6), awN);
      double dVal15 = dVal5 + dVal6 + 12.0;
      double dVal16 = dVal4 - (dVal15 - dVal3) - 128.0 - 20.0;
      if (this.axd && !this.axe) {
         this.axa.apply(dVal + 12.0, dVal15, dVal2 - 24.0, dVal16, this.Sz, this.SA, this.Se);
      } else {
         double dVal17 = dVal2 - 24.0 - 228.0 - 10.0;
         if (this.axd) {
            double dVal18 = 34.0;
            DrawComponent9.apply(dVal + 12.0, dVal15, dVal17, dVal18, 9.0, ItemComponent2.compute("Events").computeAlt(0.14));
            DrawComponent9.computeDouble(
               DrawData2.compute(11.5, 500),
               "Made from blocks, so it's read only here. Edit the blocks, or turn it into a code script.",
               dVal + 24.0,
               dVal15 + 21.0,
               awM
            );
            DrawData2 drawData25 = DrawData2.compute(11.5, 600);
            double dVal19 = drawData25.computeDouble("Turn into code") + 24.0;
            this.computeDouble(
               "convert", null, "Turn into code", null, dVal + 12.0 + dVal17 - dVal19 - 6.0, dVal15 + 4.0, dVal18 - 8.0, false, ItemComponent2.compute("Events")
            );
            this.awZ.apply(dVal + 12.0, dVal15 + dVal18 + 6.0, dVal17, dVal16 - dVal18 - 6.0, this.Sz, this.SA, this.Se);
         } else {
            this.awZ.apply(dVal + 12.0, dVal15, dVal17, dVal16, this.Sz, this.SA, this.Se);
         }

         this.applyAlt(dVal + 12.0 + dVal17 + 10.0, dVal15, 228.0, dVal16);
      }

      this.apply(dVal + 12.0, dVal15 + dVal16 + 8.0, dVal2 - 24.0, 128.0);
   }

   public void applyAlt(double d, double e, double f, double g) {
      DrawComponent9.apply(d, e, f, g, 10.0, new DrawData(1.0, 1.0, 1.0, 0.025));
      DrawComponent9.apply(d, e, f, g, 10.0, 1.0, awP);
      DrawData2 drawData2 = DrawData2.compute(11.0, 700);
      DrawData2 drawData22 = DrawData2.compute(10.0, 700);
      DrawData2 drawData23 = DrawData2.compute(12.0, 500);
      DrawComponent9.computeDouble(drawData2, "INSERT", d + 12.0, e + 20.0, awN);
      DrawComponent9.computeDouble(DrawData2.compute(10.0, 500), "click to add at the cursor", d + 12.0 + drawData2.computeDouble("INSERT") + 8.0, e + 20.0, awN);
      double dVal = e + 30.0;
      double dVal2 = 44.0;
      DrawComponent9.updateAlt();
      DrawComponent9.applyAlt(d, dVal, f, g - 30.0 - dVal2);
      this.apply(d, dVal, f, g - 30.0 - dVal2, "libbody", null);
      double dVal3 = dVal - this.axl;
      String str = null;

      for (ItemScreen.Entry2 entry2 : axp) {
         if (!entry2.axq.equals(str)) {
            str = entry2.axq;
            dVal3 += 8.0;
            DrawComponent9.computeDouble(drawData22, str.toUpperCase(), d + 12.0, dVal3 + 10.0, this.Se.compute(DrawData.asL, 0.75).computeAlt(0.8));
            dVal3 += 16.0;
         }

         boolean flag2 = this.matches(d + 6.0, dVal3, f - 12.0, 24.0) && this.SA > dVal && this.SA < e + g - dVal2;
         if (flag2) {
            DrawComponent9.apply(d + 6.0, dVal3, f - 12.0, 24.0, 6.0, new DrawData(1.0, 1.0, 1.0, 0.07));
            this.axo = entry2.axt.isEmpty() ? entry2.axs.replace("|", "").split("\n")[0] : entry2.axt;
         }

         DrawComponent9.computeDouble(drawData23, entry2.axr, d + 14.0, dVal3 + drawData23.computeDoubleAlt(24.0), flag2 ? awL : awM);
         if (flag2) {
            DrawComponent9.apply(awS, d + f - 26.0, dVal3 + 5.0, 14.0, 24.0, 2.2, this.Se);
         }

         this.apply(d + 6.0, dVal3, f - 12.0, 24.0, "lib", entry2);
         dVal3 += 24.0;
      }

      double dVal4 = dVal3 + this.axl - dVal;
      this.axl = Math.max(0.0, Math.min(this.axl, dVal4 - (g - 30.0 - dVal2) + 8.0));
      DrawComponent9.updateMain();
      DrawComponent9.apply(d + 1.0, e + g - dVal2, f - 2.0, 1.0, 0.0, awP);
      String str2 = this.axo != null ? this.axo : "Ctrl+S save · Ctrl+/ comment · Ctrl+D duplicate line · Tab indent";
      DrawData2 drawData24 = DrawData2.compute(10.5, 500);
      double dVal5 = e + g - dVal2 + 17.0;
      StringBuilder sb = new StringBuilder();

      for (String str3 : str2.split(" ")) {
         if (sb.length() > 0 && drawData24.computeDouble(sb + " " + str3) > f - 24.0) {
            DrawComponent9.computeDouble(drawData24, sb.toString(), d + 12.0, dVal5, awM);
            dVal5 += 14.0;
            sb.setLength(0);
            if (dVal5 > e + g - 4.0) {
               break;
            }
         }

         if (sb.length() > 0) {
            sb.append(' ');
         }

         sb.append(str3);
      }

      if (sb.length() > 0 && dVal5 <= e + g - 4.0) {
         DrawComponent9.computeDouble(drawData24, sb.toString(), d + 12.0, dVal5, awM);
      }
   }

   public void apply(double d, double e, double f, double g) {
      DrawComponent9.apply(d, e, f, g, 10.0, new DrawData(0.03, 0.035, 0.045, 0.92));
      DrawComponent9.apply(d, e, f, g, 10.0, 1.0, awP);
      DrawData2 drawData2 = DrawData2.compute(11.0, 700);
      DrawComponent9.computeDouble(drawData2, "CONSOLE", d + 12.0, e + 18.0, awN);
      DrawData2 drawData22 = DrawData2.compute(11.0, 600);
      double dVal = drawData22.computeDouble("Clear") + 16.0;
      boolean flag2 = this.matches(d + f - dVal - 8.0, e + 5.0, dVal, 20.0);
      DrawComponent9.apply(d + f - dVal - 8.0, e + 5.0, dVal, 20.0, 10.0, new DrawData(1.0, 1.0, 1.0, flag2 ? 0.08 : 0.04));
      DrawComponent9.computeDouble(drawData22, "Clear", d + f - dVal, e + 5.0 + drawData22.computeDoubleAlt(20.0), awM);
      this.apply(d + f - dVal - 8.0, e + 5.0, dVal, 20.0, "clear", null);
      if (MinecraftClient.getInstance().world == null) {
         DrawComponent9.computeDouble(
            DrawData2.compute(10.5, 500), "Join a world to run scripts", d + 12.0 + drawData2.computeDouble("CONSOLE") + 12.0, e + 18.0, awN
         );
      }

      List list = ScriptComponent2.get().computeList(this.ajg);
      DrawData2 drawData23 = DrawData2.computeNext(11.5);
      double dVal2 = 16.0;
      double dVal3 = e + 28.0;
      double dVal4 = g - 34.0;
      double dVal5 = list.size() * dVal2;
      this.axk = Math.max(0.0, Math.min(this.axk, dVal5 - dVal4));
      DrawComponent9.updateAlt();
      DrawComponent9.applyAlt(d, dVal3, f, dVal4);
      this.apply(d, dVal3, f, dVal4, "consolebody", null);
      if (list.isEmpty()) {
         DrawComponent9.computeDouble(drawData23, "Output from console.log, Chat.log and errors shows here.", d + 12.0, dVal3 + 12.0, awN);
      }

      SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm:ss");

      for (int num = 0; num < list.size(); num++) {
         double dVal6 = dVal3 + num * dVal2 - this.axk;
         if (!(dVal6 < dVal3 - dVal2) && !(dVal6 > dVal3 + dVal4)) {
            ScriptComponent2.Entry mapEntry = (ScriptComponent2.Entry)list.get(num);
            String str = simpleDateFormat.format(new Date(mapEntry.OlAlt()));
            DrawComponent9.computeDouble(drawData23, str, d + 12.0, dVal6 + 12.0, awN);
            DrawComponent9.computeDouble(
               drawData23, mapEntry.OjAlt(), d + 12.0 + drawData23.computeDouble(str) + 12.0, dVal6 + 12.0, mapEntry.OkAlt() ? awQ : awL.computeAlt(0.85)
            );
         }
      }

      DrawComponent9.updateMain();
   }

   public double computeDouble(double d) {
      return d * this.getDouble() / this.Sy;
   }

   public void apply(ItemScreen.Entry arg) {
      ScriptComponent2 scriptComponent2 = ScriptComponent2.get();
      switch (arg.axy) {
         case "back":
            this.close();
            break;
         case "folder":
            GlComponent4.apply(scriptComponent2.getPath());
            break;
         case "newblocks":
         case "newcode":
            String str = scriptComponent2.formatText(arg.axy.equals("newblocks"));
            this.updateAlt();
            this.apply(str);
            break;
         case "row":
            if (!arg.axz.equals(this.ajg)) {
               this.apply((String)arg.axz);
            }
            break;
         case "switch":
            String str2 = (String)arg.axz;
            this.updateNext();
            scriptComponent2.apply(str2, !scriptComponent2.matchesNext(str2));
            break;
         case "name":
            this.SD = true;
            this.axi.setLength(0);
            this.axi.append(this.ajg);
            break;
         case "tab":
            this.updateNext();
            this.axe = (Boolean)arg.axz;
            break;
         case "run":
            this.updateNext();
            if (MinecraftClient.getInstance().world == null) {
               NotifyComponent.applyNext("Scripts", "Join a world to run scripts");
            } else {
               scriptComponent2.applyMain(this.ajg);
            }

            this.axk = 1.0E9;
            break;
         case "stop":
            scriptComponent2.apply(this.ajg);
            break;
         case "delete":
            if (System.currentTimeMillis() - this.axh < 3000L) {
               scriptComponent2.applyNext(this.ajg);
               this.ajg = null;
               this.axh = 0L;
               this.updateAlt();
               if (!this.axb.isEmpty()) {
                  this.apply(this.axb.get(0));
               }
            } else {
               this.axh = System.currentTimeMillis();
            }
            break;
         case "convert":
            this.updateNext();

            try {
               Files.deleteIfExists(scriptComponent2.computePathAlt(this.ajg));
            } catch (IOException ioErr) {
            }

            this.updateAlt();
            this.apply(this.ajg);
            break;
         case "lib":
            ItemScreen.Entry2 entry2 = (ItemScreen.Entry2)arg.axz;
            this.awZ.applyMain(entry2.axs);
            this.awZ.flagAlt = true;
            break;
         case "clear":
            scriptComponent2.applyAlt(this.ajg);
      }
   }

   public void update() {
      if (this.SD) {
         this.SD = false;
         this.updateNext();
         String str = ScriptComponent2.get().formatText(this.ajg, this.axi.toString());
         this.ajg = str;
         this.updateAlt();
      }
   }

   public boolean mouseClicked(Click click, boolean doubled) {
      double dVal = this.computeDouble(click.x());
      double dVal2 = this.computeDouble(click.y());
      this.Sz = dVal;
      this.SA = dVal2;
      ItemScreen.Entry mapEntry = this.compute(dVal, dVal2);
      if (this.SD && (mapEntry == null || !mapEntry.axy.equals("name"))) {
         this.update();
      }

      if (mapEntry != null && !mapEntry.axy.endsWith("body") && !mapEntry.axy.equals("lib")) {
         if (GlComponent3.computeIntAlt(click.button()) == 0) {
            this.apply(mapEntry);
         }

         return true;
      } else {
         if (this.ajg != null && this.axd && !this.axe) {
            if (this.axa.matches(dVal, dVal2, GlComponent3.computeIntAlt(click.button()))) {
               return true;
            }
         } else if (this.ajg != null) {
            if (mapEntry != null && mapEntry.axy.equals("lib")) {
               if (GlComponent3.computeIntAlt(click.button()) == 0) {
                  this.apply(mapEntry);
               }

               return true;
            }

            if (this.awZ.matches(dVal, dVal2) && GlComponent3.computeIntAlt(click.button()) == 0) {
               this.awZ.apply(dVal, dVal2, click.hasShift(), doubled);
               return true;
            }

            this.awZ.flagAlt = false;
         }

         return true;
      }
   }

   public boolean mouseReleased(Click click) {
      this.awZ.update();
      this.axa.updateMain();
      return true;
   }

   public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
      double dVal = this.computeDouble(mouseX);
      double dVal2 = this.computeDouble(mouseY);
      ItemScreen.Entry mapEntry = null;

      for (ItemScreen.Entry mapEntry2 : this.axn) {
         if (mapEntry2.axy.endsWith("body") && mapEntry2.matches(dVal, dVal2)) {
            mapEntry = mapEntry2;
         }
      }

      if (mapEntry != null) {
         switch (mapEntry.axy) {
            case "listbody":
               this.axj -= verticalAmount * 40.0;
               break;
            case "consolebody":
               this.axk -= verticalAmount * 32.0;
               break;
            case "libbody":
               this.axl -= verticalAmount * 36.0;
         }

         return true;
      } else {
         if (this.ajg == null) {
            return true;
         }

         if (this.axd && !this.axe) {
            this.axa.apply(verticalAmount, ColorComponent2.matches(GlComponent3.getType().createFromCode(GlComponent3.computeIntSub(340))));
         } else if (this.awZ.matches(dVal, dVal2)) {
            this.awZ.apply(verticalAmount);
         }

         return true;
      }
   }

   public boolean keyPressed(KeyInput input) {
      int num = GlComponent3.computeIntNext(input.key());
      boolean flag2 = input.hasCtrlOrCmd();
      if (this.SD) {
         if (num == 259 && this.axi.length() > 0) {
            this.axi.setLength(this.axi.length() - 1);
         } else if (num == 257 || num == 335) {
            this.update();
         } else if (num == 256) {
            this.SD = false;
         }

         return true;
      } else {
         if (flag2 && num == 83) {
            this.updateNext();
            return true;
         }

         if (this.ajg != null) {
            if (this.axd && !this.axe) {
               if (this.axa.matches(num, flag2)) {
                  return true;
               }
            } else if (this.awZ.flagAlt && num != 256 && this.awZ.matches(num, flag2, input.hasShift())) {
               return true;
            }
         }

         if (num != 256) {
            return true;
         } else if (!this.awZ.flagAlt || this.ajg == null || !this.axe && this.axd) {
            this.close();
            return true;
         } else {
            this.awZ.flagAlt = false;
            return true;
         }
      }
   }

   public boolean charTyped(CharInput input) {
      String str = input.asString();
      if (this.SD) {
         if (this.axi.length() < 40) {
            this.axi.append(str);
         }

         return true;
      } else {
         if (this.ajg == null) {
            return true;
         }

         if (this.axd && !this.axe) {
            this.axa.matches(str);
         } else {
            this.awZ.applyNext(str);
         }

         return true;
      }
   }

   public record Entry(double axu, double axv, double axw, double axx, String axy, Object axz) {

      public boolean matches(double d, double e) {
         return d >= this.axu && d < this.axu + this.axw && e >= this.axv && e < this.axv + this.axx;
      }

      public double axxAlt() {
         return this.axu;
      }

      public double getDoubleNext() {
         return this.axv;
      }

      public double getDouble() {
         return this.axw;
      }

      public double getDoubleAlt() {
         return this.axx;
      }

      public String axyAlt() {
         return this.axy;
      }

      public Object axzAlt() {
         return this.axz;
      }
   }

   public record Entry2(String axq, String axr, String axs, String axt) {

      public String axtAlt() {
         return this.axq;
      }

      public String getTextAlt() {
         return this.axr;
      }

      public String getTextNext() {
         return this.axs;
      }

      public String getText() {
         return this.axt;
      }
   }
}
