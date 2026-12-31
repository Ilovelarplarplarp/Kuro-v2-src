package kuro.ui.menu;

import java.util.ArrayList;
import java.util.List;
import kuro.render.draw.DrawComponent8;
import kuro.render.draw.DrawComponent9;
import kuro.render.gl.GlComponent3;
import kuro.render.gui.GuiComponent18;
import kuro.ui.theme.ThemeComponent9;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;

public abstract class MenuScreen2 extends Screen {
   public static final ThemeComponent9 We = new ThemeComponent9("menu");
   public static final ThemeComponent9 Wf = new ThemeComponent9("menu_ui");
   public final List<MenuComponent17> Wg = new ArrayList<>();
   public long Sw = -1L;
   public long Wh = -1L;
   public long longVal = -1L;
   public Runnable Wi;
   public boolean Wj;
   public MenuComponent17 Wk;
   public double Wl = 1.0;
   public static final double Wm = 0.36;

   public MenuScreen2(String string) {
      super(Text.literal(string));
   }

   public double getDoubleAlt() {
      return this.Sw < 0L ? 0.0 : (System.nanoTime() - this.Sw) / 1.0E9;
   }

   public double getDouble() {
      return this.Wh < 0L ? 0.0 : ImgModule.computeDoubleNext((System.nanoTime() - this.Wh) / 1.0E9 / 0.36);
   }

   public void onDisplayed() {
      super.onDisplayed();
      this.Sw = System.nanoTime();
      this.Wh = -1L;
      this.Wi = null;
      this.Wk = null;
   }

   public void apply(Runnable runnable) {
      if (this.Wh < 0L) {
         this.Wh = System.nanoTime();
         this.Wi = runnable;
      }
   }

   public boolean matches(ThemeComponent9 arg, int i, int j) {
      return false;
   }

   public boolean checkAlt() {
      return false;
   }

   public void apply(ThemeComponent9 arg, ThemeComponent9 arg2, int i, int j) {
   }

   public double[] compute(double d, double e) {
      return new double[]{d, e};
   }

   public abstract void apply(int i, int j, double d, double e, double f);

   public void apply(int i, int j) {
      double[] dValArr = this.compute(i, j);
      double dVal = dValArr[0];
      double dVal2 = dValArr[1];
      MinecraftClient minecraftClient = MinecraftClient.getInstance();
      int num = minecraftClient.getWindow().getFramebufferWidth();
      int num2 = minecraftClient.getWindow().getFramebufferHeight();
      this.Wl = num / Math.max(1.0, this.width);
      long longVal2 = System.nanoTime();
      double dVal3 = this.longVal < 0L ? 0.0 : Math.min(0.1, (longVal2 - this.longVal) / 1.0E9);
      this.longVal = longVal2;
      if (MenuComponent11.checkAlt() || Connecting.checkNext()) {
         this.Sw = longVal2;
      }

      for (MenuComponent17 menuComponent17 : this.Wg) {
         menuComponent17.apply(dVal, dVal2, dVal3, this.Wh < 0L);
      }

      boolean flag2 = !this.Wj;
      this.Wj = true;
      String str = this.getClass().getSimpleName();
      boolean flag3 = this.checkAlt();
      boolean flag4 = !flag3 && this.matches(We, num, num2);
      ThemeComponent9 themeComponent9 = flag3 ? Wf : We;
      DrawComponent8 drawComponent8 = new DrawComponent8().get();

      try {
         long longVal3 = MenuComponent7.getLong();
         DrawComponent9.updateNext();
         themeComponent9.apply(num, num2);
         if (flag4) {
            themeComponent9.get().updateMain();
         } else {
            themeComponent9.get().updateNext();
         }

         if (flag2) {
            MenuComponent7.apply(str + " first frame: context+texture", longVal3);
         }

         DrawComponent9.apply(num, num2);
         DrawComponent9.updateSub();
         long longVal4 = MenuComponent7.getLong();
         this.apply(num, num2, dVal, dVal2, dVal3);
         if (flag2) {
            MenuComponent7.apply(str + " first frame: drawUi", longVal4);
         }

         long longVal5 = MenuComponent7.getLong();
         DrawComponent9.update();
         if (flag2) {
            MenuComponent7.apply(str + " first frame: flush", longVal5);
         }
      } finally {
         drawComponent8.updateAlt();
      }

      if (flag3) {
         this.apply(Wf, We, num, num2);
      }

      if (this.Wi != null && this.getDouble() >= 1.0) {
         Runnable task = this.Wi;
         this.Wi = null;
         long longVal6 = System.nanoTime();
         task.run();
         long longVal7 = (System.nanoTime() - longVal6) / 1000000L;
         if (longVal7 > 50L) {
            Screen screen2 = GuiComponent18.computeScreen(MinecraftClient.getInstance());
            System.out.println("[Kuro+] opening " + (screen2 == null ? "?" : screen2.getClass().getSimpleName()) + " took " + longVal7 + " ms");
         }
      }
   }

   public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
      this.apply(mouseX, mouseY);
      We.apply(context);
      super.render(context, mouseX, mouseY, deltaTicks);
   }

   public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
   }

   public boolean mouseClicked(Click click, boolean doubled) {
      if (this.Wh < 0L && GlComponent3.computeIntAlt(click.button()) == 0) {
         for (MenuComponent17 menuComponent17 : this.Wg) {
            if (menuComponent17.flag && menuComponent17.matches(this.compute(click.x(), click.y())[0], this.compute(click.x(), click.y())[1])) {
               this.Wk = menuComponent17;
               menuComponent17.updateAlt();
               return true;
            }
         }
      }

      return super.mouseClicked(click, doubled);
   }

   public boolean mouseReleased(Click click) {
      if (this.Wk != null && GlComponent3.computeIntAlt(click.button()) == 0) {
         MenuComponent17 menuComponent17 = this.Wk;
         this.Wk = null;
         menuComponent17.update();
         if (menuComponent17.matches(this.compute(click.x(), click.y())[0], this.compute(click.x(), click.y())[1])) {
            MinecraftClient.getInstance().getSoundManager().play(PositionedSoundInstance.ui(SoundEvents.UI_BUTTON_CLICK, 1.0F));
            menuComponent17.RF.run();
         }

         return true;
      } else {
         return super.mouseReleased(click);
      }
   }

   public boolean shouldPause() {
      return false;
   }

   public void apply(MenuComponent17 arg, double d) {
      MenuComponent17.apply(arg, this.Wl, d);
   }
}
