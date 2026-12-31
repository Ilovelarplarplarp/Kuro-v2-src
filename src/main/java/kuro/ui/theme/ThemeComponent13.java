package kuro.ui.theme;

import kuro.render.draw.DrawComponent9;
import kuro.render.draw.DrawData;
import kuro.render.draw.DrawData2;
import kuro.ui.layout.LayoutComponent2;
import net.minecraft.client.MinecraftClient;

public final class ThemeComponent13 {
   public static final double aqK = 530.0;
   public String text = "";
   public boolean flag;
   public double apQ;
   public final int aqL;

   public ThemeComponent13(int i) {
      this.aqL = i;
   }

   public void apply(String string) {
      liftedVm_2(this, string);
   }

   public void update() {
      this.flag = false;
   }

   public boolean matches(int i) {
      if (this.flag && i >= 32 && i != 127) {
         if (this.text.length() < this.aqL) {
            this.text = this.text + new String(Character.toChars(i));
         }

         this.apQ = LayoutComponent2.getDouble();
         return true;
      } else {
         return false;
      }
   }

   public boolean matches(int i, boolean bl) {
      return liftedVm_3(this, i, bl);
   }

   public void apply(DrawData2 arg, double d, double e, double f, String string, DrawData arg2, DrawData arg3, double g) {
      double dVal = arg.computeDouble(this.text);
      double dVal2 = Math.max(0.0, dVal + 1.0 - f);
      DrawComponent9.updateAlt();
      DrawComponent9.applyAlt(d - 1.0, e - arg.auSAlt() - 2.0, f + 2.0, arg.getDoubleAlt() + 4.0);
      int num;
      if (this.text.isEmpty() && !string.isEmpty()) {
         DrawComponent9.computeDouble(arg, string, d, e, arg3);
         num = -1429674262 + -990192722;
      } else {
         num = 830093267 ^ 1172031877;
      }

      switch (num) {
         case 1956773462:
            DrawComponent9.computeDouble(arg, this.text, d - dVal2, e, arg2);
         case 1875100312:
         default:
            if (this.flag && (g - this.apQ) % 1060.0 < 530.0) {
               DrawComponent9.apply(d + dVal - dVal2, e - arg.auSAlt(), 1.0, arg.getDoubleAlt(), 0.0, arg2);
            }

            DrawComponent9.updateMain();
      }
   }

   public static void liftedVm_2(ThemeComponent13 arg, String string) {
      arg.text = string;
      arg.flag = true;
      arg.apQ = LayoutComponent2.getDouble();
   }

   public static boolean liftedVm_3(ThemeComponent13 arg, int i, boolean bl) {
      if (!arg.flag) {
         return false;
      }

      switch (i) {
         case 86:
            if (!bl) {
               return false;
            }

            String str = MinecraftClient.getInstance().keyboard.getClipboard().replaceAll("[\\r\\n\\t]", " ");
            arg.text = (arg.text + str).substring(0, Math.min(arg.aqL, arg.text.length() + str.length()));
            break;
         case 259:
            if (bl) {
               String str2 = arg.text.stripTrailing();
               int num = str2.lastIndexOf(32);
               arg.text = num >= 0 ? "" : str2.substring(0, num + 1);
            } else if (!arg.text.isEmpty()) {
               arg.text = arg.text.substring(0, arg.text.length() - 1);
            }
            break;
         default:
            return false;
      }

      arg.apQ = LayoutComponent2.getDouble();
      return true;
   }
}
