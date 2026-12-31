package kuro.ui.menu;

import java.util.function.Supplier;
import kuro.account.AccountComponent;
import kuro.account.AccountComponent2;
import kuro.account.AccountComponent3;
import kuro.account.ComModule;
import kuro.render.draw.DrawComponent9;
import kuro.render.draw.DrawData;
import kuro.render.draw.DrawData2;
import kuro.render.gl.GlComponent3;
import kuro.render.gui.GuiComponent18;
import kuro.ui.screen.ScreenComponent7;
import kuro.ui.widget.WidgetComponent5;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.session.Session;

public final class MenuComponent15 extends MenuScreen2 {
   public static final double VU = 260.0;
   public static final DrawData VV = new DrawData(0.9254901960784314, 0.9254901960784314, 0.9411764705882353, 1.0);
   public final Screen VW;
   public final MenuComponent15.Part VX = new MenuComponent15.Part(16, true);
   public final MenuComponent15.Part VY = new MenuComponent15.Part(300, false);
   public volatile String text;
   public volatile String Ov;
   public volatile boolean QP;
   public ComModule.Mode ref = ComModule.Mode.REF;
   public String VZ;
   public MenuComponent8 Wa = MenuComponent8.compute(240.0);

   public MenuComponent15(Screen screen) {
      super("Skin & name");
      this.VW = screen;
   }

   @Override
   public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
      this.renderPanoramaBackground(context, deltaTicks);
   }

   public void init() {
      this.updateMain();
   }

   public void updateMain() {
      this.Wg.clear();
      double dVal = Math.round(this.width / 2.0 - 130.0);
      MenuComponent8 menuComponent8 = this.Wa = MenuComponent8.compute(this.height);
      double dVal2 = menuComponent8.ZW;
      apply(this.VX, dVal, menuComponent8.aaa, dVal2);
      apply(this.VY, dVal, menuComponent8.aad, dVal2);
      String str = this.VX.Wb.getText();
      boolean flag2 = ComModule.matchesNext(str);
      boolean flag3 = str.equals(MinecraftClient.getInstance().getSession().getUsername());
      boolean flag4 = flag2 && str.equals(this.VZ);
      MenuComponent17 menuComponent17 = new MenuComponent17(flag4 ? "Confirm: rename to " + str : "Change name", this::updateNext).compute(dVal, menuComponent8.aab, 260.0, dVal2);
      menuComponent17.flag = flag2 && !flag3 && !this.QP;
      if (!flag2) {
         menuComponent17.RH = "Type a new name first (3-16 letters, numbers or _)";
      } else if (flag3) {
         menuComponent17.RH = "That is already your name";
      }

      this.Wg.add(menuComponent17);
      double dVal3 = (260.0 - menuComponent8.ZX) / 2.0;
      MenuComponent17 menuComponent172 = new MenuComponent17("Model: " + this.ref.getText(), () -> {
         this.ref = this.ref.getAlt();
         this.updateMain();
      }).compute(dVal, menuComponent8.aae, dVal3, dVal2);
      menuComponent172.flag = !this.QP;
      if (ComModule.matchesAlt(this.VY.Wb.getText())) {
         menuComponent172.RH = "Ignored for a player's skin: their own model is used";
      }

      this.Wg.add(menuComponent172);
      MenuComponent17 menuComponent173 = new MenuComponent17("Apply skin", this::updateCore).compute(dVal + dVal3 + menuComponent8.ZX, menuComponent8.aae, dVal3, dVal2);
      menuComponent173.flag = !this.QP && !this.VY.Wb.getText().isBlank();
      if (this.VY.Wb.getText().isBlank()) {
         menuComponent173.RH = "Type a player's name, or paste a skin link or a 64x64 .png path first";
      }

      this.Wg.add(menuComponent173);
      MenuComponent17 menuComponent174 = new MenuComponent17("Reset skin", this::update).compute(dVal, menuComponent8.aaf, 260.0, dVal2);
      menuComponent174.flag = !this.QP;
      this.Wg.add(menuComponent174);
      this.Wg.add(new MenuComponent17("Back", this::close).compute(dVal, menuComponent8.aag, 260.0, dVal2));
   }

   public static void apply(MenuComponent15.Part arg, double d, double e, double f) {
      arg.value = d;
      arg.valueAlt = e;
      arg.RG = 260.0;
      arg.valueNext = f;
   }

   public AccountComponent2.Entry2 get() {
      Session session2 = MinecraftClient.getInstance().getSession();
      String str = AccountComponent3.getListAlt()
         .stream()
         .filter(arg -> arg.uUIDAlt().equals(session2.getUuidOrNull()))
         .map(AccountComponent3.Entry::getText)
         .findFirst()
         .orElse(null);
      return new AccountComponent2.Entry2(session2.getUuidOrNull(), session2.getUsername(), session2.getAccessToken(), (String)session2.getXuid().orElse(null), str);
   }

   public void updateNext() {
      String str = this.VX.Wb.getText();
      if (ComModule.matchesNext(str) && !this.QP) {
         if (!str.equals(this.VZ)) {
            this.VZ = str;
            this.Ov = null;
            this.text = "Press again to rename to " + str + ". Minecraft allows one name change every 30 days.";
            this.updateMain();
         } else {
            this.VZ = null;
            AccountComponent2.Entry2 entry2 = this.get();
            this.apply("Changing the name…", () -> {
               String str2 = ComModule.formatText(entry2.getTextAlt(), str);
               AccountComponent2.Entry2 entry22 = new AccountComponent2.Entry2(entry2.uUIDAlt(), str2, entry2.getTextAlt(), entry2.getText(), entry2.getTextNext());
               return () -> {
                  AccountComponent.apply(entry22);
                  if (entry2.getTextNext() != null) {
                     AccountComponent3.apply(new AccountComponent3.Entry(entry2.uUIDAlt(), str2, entry2.getTextNext()));
                  }

                  this.VX.Wb.updateNext();
                  return "Your name is now " + str2 + ".";
               };
            });
         }
      }
   }

   public void updateCore() {
      String str = this.VY.Wb.getText().trim();
      if (!str.isEmpty() && !this.QP) {
         AccountComponent2.Entry2 entry2 = this.get();
         ComModule.Mode mode = this.ref;
         this.apply("Setting the skin…", () -> {
            String elem = ComModule.formatText(entry2.getTextAlt(), str, mode);
            return () -> {
               AccountComponent.apply(entry2);
               return "Skin set to " + elem + ". It can take a minute to show up.";
            };
         });
      }
   }

   public void update() {
      if (!this.QP) {
         AccountComponent2.Entry2 entry2 = this.get();
         this.apply("Resetting the skin…", () -> {
            ComModule.apply(entry2.getTextAlt());
            return () -> {
               AccountComponent.apply(entry2);
               return "Skin reset to the default. It can take a minute to show up.";
            };
         });
      }
   }

   public void apply(String string, MenuComponent15.Contract arg) {
      this.QP = true;
      this.Ov = null;
      this.text = string;
      this.updateMain();
      Thread thread = new Thread(() -> {
         try {
            Supplier supplier = arg.run();
            MinecraftClient.getInstance().execute(() -> {
               this.text = (String)supplier.get();
               this.QP = false;
               this.updateSub();
            });
         } catch (Exception elem) {
            this.apply(elem);
         }
      }, "Kuro+ profile change");
      thread.setDaemon(true);
      thread.start();
   }

   public void apply(Exception exception) {
      String str = exception instanceof AccountComponent2.Part ? exception.getMessage() : "Request failed: " + exception.getMessage();
      System.out.println("[Kuro+] profile change failed: " + exception);
      MinecraftClient.getInstance().execute(() -> {
         this.QP = false;
         this.text = null;
         this.Ov = str;
         this.updateSub();
      });
   }

   public void updateSub() {
      if (GuiComponent18.computeScreen(MinecraftClient.getInstance()) == this) {
         this.updateMain();
      }
   }

   public MenuComponent15.Part getAlt() {
      return this.VX.Wb.checkNext() ? this.VX : (this.VY.Wb.checkNext() ? this.VY : null);
   }

   public void apply(MenuComponent15.Part arg) {
      this.VX.Wb.updateAlt();
      this.VY.Wb.updateAlt();
      if (arg != null) {
         arg.Wb.updateMain();
      }
   }

   @Override
   public boolean mouseClicked(Click click, boolean doubled) {
      if (GlComponent3.computeIntAlt(click.button()) == 0) {
         this.apply(this.VX.matches(click.x(), click.y()) ? this.VX : (this.VY.matches(click.x(), click.y()) ? this.VY : null));
      }

      return super.mouseClicked(click, doubled);
   }

   public boolean keyPressed(KeyInput input) {
      MenuComponent15.Part part = this.getAlt();
      if (part == null) {
         return super.keyPressed(input);
      }

      int num = GlComponent3.computeIntNext(input.key());
      if (num == 256) {
         this.apply((MenuComponent15.Part)null);
      } else if (num != 257 && num != 335) {
         if (num == 258) {
            this.apply(part == this.VX ? this.VY : this.VX);
         } else if (num == 86 && input.hasCtrlOrCmd()) {
            this.apply(part, WidgetComponent5.formatText(part.Wc));
         } else {
            String str = part.Wb.getText();
            part.Wb.matches(input);
            if (!str.equals(part.Wb.getText())) {
               this.applyAlt(part);
            }
         }
      } else if (part == this.VX) {
         this.updateNext();
      } else {
         this.updateCore();
      }

      return true;
   }

   public boolean charTyped(CharInput input) {
      MenuComponent15.Part part = this.getAlt();
      if (part == null) {
         return false;
      }

      this.apply(part, input.asString());
      return true;
   }

   public void apply(MenuComponent15.Part arg, String string) {
      String str = arg.Wd ? string.replaceAll("[^A-Za-z0-9_]", "") : string;
      int num = arg.Wc - (arg.Wb.checkAlt() ? 0 : arg.Wb.getText().codePointCount(0, arg.Wb.getText().length()));
      int num2 = str.codePointCount(0, str.length());
      if (num > 0 && num2 != 0) {
         arg.Wb.applyAlt(str.substring(0, str.offsetByCodePoints(0, Math.min(num, num2))));
         this.applyAlt(arg);
      }
   }

   public void applyAlt(MenuComponent15.Part arg) {
      if (arg == this.VX) {
         this.VZ = null;
      }

      this.updateMain();
   }

   public void close() {
      this.apply(() -> GuiComponent18.apply(MinecraftClient.getInstance(), this.VW));
   }

   @Override
   public void apply(int i, int j, double d, double e, double f) {
      ImgModule.apply(i, j, (System.nanoTime() - MenuComponent3.QN) / 1.0E9);
      double dVal = ImgModule.computeDouble(ImgModule.computeDouble(this.getDoubleAlt(), 0.0, 0.5)) * (1.0 - this.getDouble());
      double dVal2 = this.width / 2.0 * this.Wl;
      MenuComponent8 menuComponent8 = this.Wa;
      double dVal3 = menuComponent8.ZY;
      DrawComponent9.updateAlt();
      DrawComponent9.apply(dVal);
      DrawData2 drawData2 = DrawData2.compute(20.0 * this.Wl, 700);
      DrawComponent9.computeDoubleAlt(
         drawData2, "Skin & name", dVal2 - drawData2.computeDouble("Skin & name") / 2.0, (dVal3 - 40.0) * this.Wl, new DrawData(1.0, 1.0, 1.0, 0.95)
      );
      String str = this.Ov != null ? this.Ov : (this.text != null ? this.text : "Editing " + MinecraftClient.getInstance().getSession().getUsername());
      DrawData2 drawData22 = DrawData2.compute(11.5 * this.Wl, 500);
      str = drawData22.formatText(str, 340.0 * this.Wl);
      DrawComponent9.computeDoubleAlt(
         drawData22,
         str,
         dVal2 - drawData22.computeDouble(str) / 2.0,
         (dVal3 - 14.0) * this.Wl,
         this.Ov != null ? new DrawData(1.0, 0.55, 0.55, 0.95) : new DrawData(1.0, 1.0, 1.0, 0.6)
      );
      DrawData2 drawData23 = DrawData2.compute(10.5 * this.Wl, 600).computeAlt(0.06);
      DrawData drawData = new DrawData(1.0, 1.0, 1.0, 0.42);
      DrawComponent9.computeDoubleAlt(drawData23, "NAME", this.VX.value * this.Wl, menuComponent8.ZZ * this.Wl, drawData);
      DrawComponent9.computeDoubleAlt(drawData23, "SKIN  (PLAYER NAME, LINK OR .PNG)", this.VY.value * this.Wl, menuComponent8.aac * this.Wl, drawData);
      this.apply(this.VX, "New name", dVal);
      this.apply(this.VY, "Player name, namemc link, https://… or a .png path", dVal);
      DrawComponent9.updateMain();

      for (MenuComponent17 menuComponent17 : this.Wg) {
         menuComponent17.RJ = 1.0 - this.getDouble();
         this.apply(menuComponent17, dVal);
      }
   }

   public void apply(MenuComponent15.Part arg, String string, double d) {
      double dVal = arg.value * this.Wl;
      double dVal2 = arg.valueAlt * this.Wl;
      double dVal3 = arg.RG * this.Wl;
      double dVal4 = arg.valueNext * this.Wl;
      double dVal5 = 7.0 * this.Wl;
      boolean flag2 = arg.Wb.checkNext();
      DrawComponent9.apply(dVal, dVal2, dVal3, dVal4, dVal5, new DrawData(1.0, 1.0, 1.0, flag2 ? 0.07 : 0.045));
      DrawComponent9.apply(dVal, dVal2, dVal3, dVal4, dVal5, Math.max(1.0, this.Wl * 0.6), new DrawData(1.0, 1.0, 1.0, flag2 ? 0.38 : 0.1));
      DrawData2 drawData2 = DrawData2.compute(12.5 * this.Wl, 500);
      double dVal6 = 10.0 * this.Wl;
      double dVal7 = dVal3 - 2.0 * dVal6 - 2.0 * this.Wl;
      double dVal8 = dVal2 + drawData2.computeDoubleAlt(dVal4);
      String str = arg.Wb.getText();
      if (str.isEmpty() && !flag2) {
         DrawComponent9.computeDouble(drawData2, drawData2.formatText(string, dVal7), dVal + dVal6, dVal8, new DrawData(1.0, 1.0, 1.0, 0.3));
      } else {
         while (!str.isEmpty() && drawData2.computeDouble(str) > dVal7) {
            str = str.substring(str.offsetByCodePoints(0, 1));
         }

         DrawComponent9.computeDouble(drawData2, str, dVal + dVal6, dVal8, VV);
         if (flag2 && System.currentTimeMillis() / 530L % 2L == 0L) {
            DrawComponent9.apply(dVal + dVal6 + drawData2.computeDouble(str) + this.Wl, dVal2 + dVal4 * 0.25, Math.max(1.0, this.Wl), dVal4 * 0.5, 0.0, VV);
         }
      }
   }

   public interface Contract {
      Supplier<String> run() throws Exception;
   }

   public static final class Part {
      public final ScreenComponent7 Wb;
      public final int Wc;
      public final boolean Wd;
      public double value;
      public double valueAlt;
      public double RG;
      public double valueNext;

      public Part(int i, boolean bl) {
         this.Wb = new ScreenComponent7(i);
         this.Wc = i;
         this.Wd = bl;
      }

      public boolean matches(double d, double e) {
         return d >= this.value && d < this.value + this.RG && e >= this.valueAlt && e < this.valueAlt + this.valueNext;
      }
   }
}
