package kuro.ui.menu;

import java.util.List;
import java.util.UUID;
import kuro.account.AccountComponent;
import kuro.account.AccountComponent2;
import kuro.account.AccountComponent3;
import kuro.render.draw.DrawComponent9;
import kuro.render.draw.DrawData;
import kuro.render.draw.DrawData2;
import kuro.render.gl.GlComponent4;
import kuro.render.gui.GuiComponent18;
import kuro.ui.theme.ThemeComponent9;
import kuro.ui.widget.WidgetComponent5;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;

public final class MenuComponent3 extends MenuScreen2 {
   public static final double QI = 260.0;
   public static final double QJ = 24.0;
   public static final double QK = 6.0;
   public static final double QL = 64.0;
   public final Screen QM;
   public static final long QN = System.nanoTime();
   public static volatile String text;
   public static volatile String Ov;
   public static volatile AccountComponent2.Entry QO;
   public static volatile boolean QP;
   public static volatile boolean QQ;
   public double QB;
   public int QR;
   public boolean QS;

   public MenuComponent3(Screen screen) {
      super("Accounts");
      this.QM = screen;
   }

   @Override
   public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
      this.renderPanoramaBackground(context, deltaTicks);
   }

   public void init() {
      this.updateEx();
   }

   public void updateEx() {
      this.Wg.clear();
      MinecraftClient minecraftClient = MinecraftClient.getInstance();
      double dVal = Math.round(this.width / 2.0 - 130.0);
      if (QO != null) {
         this.QB = MenuComponent12.computeDouble((double)this.height);
         double dVal2 = this.QB + 44.0;
         double dVal3 = 30.0;
         this.Wg.add(new MenuComponent17("Open microsoft.com/link", () -> GlComponent4.apply(QO.getTextAlt())).compute(dVal, dVal2, 260.0, 24.0));
         this.Wg.add(new MenuComponent17("Copy code", () -> minecraftClient.keyboard.setClipboard(QO.textNextAlt())).compute(dVal, dVal2 + dVal3, 260.0, 24.0));
         this.Wg.add(new MenuComponent17("Cancel", () -> QQ = true).compute(dVal, dVal2 + 2.0 * dVal3, 260.0, 24.0));
      } else {
         List list = AccountComponent3.getListAlt();
         MenuComponent12 menuComponent12 = MenuComponent12.compute(list.size(), this.height);
         this.QB = menuComponent12.QB;
         this.QS = list.size() > menuComponent12.Qx;
         this.QR = Math.max(0, Math.min(this.QR, list.size() - menuComponent12.Qx));
         UUID uUID = minecraftClient.getSession().getUuidOrNull();

         for (int num = 0; num < menuComponent12.Qx; num++) {
            AccountComponent3.Entry mapEntry = (AccountComponent3.Entry)list.get(this.QR + num);
            double dVal4 = menuComponent12.computeDoubleAlt(num);
            boolean flag2 = mapEntry.uUIDAlt().equals(uUID);
            MenuComponent17 menuComponent17 = new MenuComponent17(flag2 ? mapEntry.textAltAlt() + "  (signed in)" : mapEntry.textAltAlt(), () -> this.applyNext(mapEntry))
               .compute(dVal, dVal4, 196.0 - menuComponent12.QA, menuComponent12.Qz);
            menuComponent17.flag = !flag2 && !QP;
            this.Wg.add(menuComponent17);
            MenuComponent17 menuComponent172 = new MenuComponent17("Remove", () -> {
               AccountComponent3.apply(mapEntry.uUIDAlt());
               this.updateEx();
            }).compute(dVal + 260.0 - 64.0, dVal4, 64.0, menuComponent12.Qz);
            menuComponent172.flag = !QP;
            this.Wg.add(menuComponent172);
         }

         MenuComponent17 menuComponent173 = new MenuComponent17("Add account", this::updateAlt).compute(dVal, menuComponent12.QD, 260.0, menuComponent12.Qz);
         menuComponent173.flag = !QP;
         this.Wg.add(menuComponent173);
         MenuComponent17 menuComponent174 = new MenuComponent17("Token login", this::updateAux).compute(dVal, menuComponent12.QE, 260.0, menuComponent12.Qz);
         menuComponent174.flag = !QP;
         menuComponent174.RH = "Copy a Minecraft access token first; it is read from your clipboard";
         this.Wg.add(menuComponent174);
         MenuComponent17 menuComponent175 = new MenuComponent17("Skin & name", () -> this.apply(() -> GuiComponent18.apply(minecraftClient, new MenuComponent15(this))))
            .compute(dVal, menuComponent12.QF, 260.0, menuComponent12.Qz);
         menuComponent175.flag = !QP;
         menuComponent175.RH = "Change the skin or name of the account you are signed in as";
         this.Wg.add(menuComponent175);
         this.Wg.add(new MenuComponent17("Back", this::close).compute(dVal, menuComponent12.QG, 260.0, menuComponent12.Qz));
      }
   }

   public void updateAux() {
      String str = WidgetComponent5.getText();
      QP = true;
      Ov = null;
      text = "Checking the token…";
      this.updateEx();
      Thread thread = new Thread(() -> {
         try {
            AccountComponent2.Entry2 elem = AccountComponent2.compute(str);
            MinecraftClient.getInstance().execute(() -> {
               AccountComponent.apply(elem);
               QP = false;
               text = "Signed in as " + elem.textMainAlt() + " (token, not saved).";
               if (GuiComponent18.computeScreen(MinecraftClient.getInstance()) == this) {
                  this.updateEx();
               }
            });
         } catch (Exception err) {
            this.apply(err);
         }
      }, "Kuro+ token login");
      thread.setDaemon(true);
      thread.start();
   }

   public void updateCore() {
      MinecraftClient.getInstance().execute(() -> {
         if (GuiComponent18.computeScreen(MinecraftClient.getInstance()) == this) {
            this.updateEx();
         }
      });
   }

   public void updateAlt() {
      QP = true;
      QQ = false;
      Ov = null;
      text = "Getting a sign-in code…";
      this.updateEx();
      Thread thread = new Thread(() -> {
         try {
            QO = AccountComponent2.get();
            text = null;
            this.updateCore();
            AccountComponent2.Entry2 elem = AccountComponent2.compute(QO, () -> QQ);
            QO = null;
            this.applyNext(elem);
         } catch (Exception err) {
            this.apply(err);
         }
      }, "Kuro+ account sign-in");
      thread.setDaemon(true);
      thread.start();
   }

   public void applyNext(AccountComponent3.Entry arg) {
      QP = true;
      Ov = null;
      text = "Signing in as " + arg.textAltAlt() + "…";
      this.updateEx();
      Thread thread = new Thread(() -> {
         try {
            this.applyNext(AccountComponent2.computeAlt(arg.getText()));
         } catch (Exception err) {
            this.apply(err);
         }
      }, "Kuro+ account switch");
      thread.setDaemon(true);
      thread.start();
   }

   public void applyNext(AccountComponent2.Entry2 arg) {
      AccountComponent3.apply(new AccountComponent3.Entry(arg.uUIDAlt(), arg.textMainAlt(), arg.getTextNext()));
      MinecraftClient.getInstance().execute(() -> {
         AccountComponent.apply(arg);
         QP = false;
         text = "Signed in as " + arg.textMainAlt() + ".";
         if (GuiComponent18.computeScreen(MinecraftClient.getInstance()) == this) {
            this.updateEx();
         }
      });
   }

   public void apply(Exception exception) {
      QO = null;
      QP = false;
      text = null;
      Ov = exception instanceof AccountComponent2.Part ? exception.getMessage() : "Sign-in failed: " + exception.getMessage();
      System.out.println("[Kuro+] account sign-in failed: " + exception);
      this.updateCore();
   }

   public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
      if (this.QS && verticalAmount != 0.0) {
         this.QR = Math.max(0, this.QR - (int)Math.signum(verticalAmount));
         this.updateEx();
         return true;
      } else {
         return super.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);
      }
   }

   public void close() {
      this.apply(() -> GuiComponent18.apply(MinecraftClient.getInstance(), this.QM));
   }

   @Override
   public boolean matches(ThemeComponent9 arg, int i, int j) {
      return ImgModule.matches(arg, i, j);
   }

   @Override
   public void apply(int i, int j, double d, double e, double f) {
      ImgModule.apply(i, j, (System.nanoTime() - QN) / 1.0E9);
      double dVal = ImgModule.computeDouble(ImgModule.computeDouble(this.getDoubleAlt(), 0.0, 0.5)) * (1.0 - this.getDouble());
      double dVal2 = this.width / 2.0 * this.Wl;
      DrawComponent9.updateAlt();
      DrawComponent9.apply(dVal);
      DrawData2 drawData2 = DrawData2.compute(20.0 * this.Wl, 700);
      DrawComponent9.computeDoubleAlt(
         drawData2, "Accounts", dVal2 - drawData2.computeDouble("Accounts") / 2.0, (this.QB - 40.0) * this.Wl, new DrawData(1.0, 1.0, 1.0, 0.95)
      );
      String str = Ov != null
         ? Ov
         : (text != null ? text : (QO != null ? null : "Signed in as " + "uelm" + (this.QS ? "   ·   scroll for more accounts" : "")));
      if (str != null) {
         DrawData2 drawData22 = DrawData2.compute(11.5 * this.Wl, 500);
         DrawComponent9.computeDoubleAlt(
            drawData22,
            str,
            dVal2 - drawData22.computeDouble(str) / 2.0,
            (this.QB - 14.0) * this.Wl,
            Ov != null ? new DrawData(1.0, 0.55, 0.55, 0.95) : new DrawData(1.0, 1.0, 1.0, 0.6)
         );
      }

      AccountComponent2.Entry mapEntry = QO;
      if (mapEntry != null) {
         DrawData2 drawData23 = DrawData2.compute(11.5 * this.Wl, 500);
         String str2 = "Go to microsoft.com/link and enter this code:";
         DrawComponent9.computeDoubleAlt(drawData23, str2, dVal2 - drawData23.computeDouble(str2) / 2.0, (this.QB - 14.0) * this.Wl, new DrawData(1.0, 1.0, 1.0, 0.65));
         DrawData2 drawData24 = DrawData2.computeNext(24.0 * this.Wl);
         DrawComponent9.computeDoubleAlt(
            drawData24, mapEntry.textNextAlt(), dVal2 - drawData24.computeDouble(mapEntry.textNextAlt()) / 2.0, (this.QB + 6.0) * this.Wl, new DrawData(1.0, 1.0, 1.0, 0.95)
         );
      }

      DrawComponent9.updateMain();

      for (MenuComponent17 menuComponent17 : this.Wg) {
         menuComponent17.RJ = 1.0 - this.getDouble();
         this.apply(menuComponent17, dVal);
      }
   }
}
