package kuro.ui.screen;

import kuro.render.gl.GlComponent3;
import net.minecraft.client.input.KeyInput;

public final class ScreenComponent7 {
   public final StringBuilder ahe = new StringBuilder();
   public final int ahf;
   public boolean ahg;
   public boolean flag;

   public ScreenComponent7(int i) {
      this.ahf = i;
   }

   public String getText() {
      return this.ahe.toString();
   }

   public void apply(String string) {
      this.updateNext();
      this.ahe.append(string);
   }

   public boolean check() {
      return this.ahe.isEmpty();
   }

   public void updateNext() {
      this.ahg = false;
      this.ahe.setLength(0);
   }

   public void applyAlt(String string) {
      if (this.ahg) {
         this.updateNext();
      }

      if (this.ahe.codePointCount(0, this.ahe.length()) < this.ahf) {
         this.ahe.append(string);
      }
   }

   public boolean checkAlt() {
      return this.flag && this.ahg;
   }

   public boolean checkNext() {
      return this.flag;
   }

   public void updateMain() {
      this.flag = true;
   }

   public void updateAlt() {
      this.flag = false;
      this.update();
   }

   public void update() {
      this.ahg = false;
   }

   public boolean matches(KeyInput keyInput) {
      int num = GlComponent3.computeIntNext(keyInput.key());
      int num2 = GlComponent3.computeIntAlt(keyInput);
      if (num == 65 && (num2 & 10) != 0 && (num2 & 5) == 0) {
         this.ahg = !this.ahe.isEmpty();
         return true;
      }

      if (num == 263 || num == 262) {
         this.update();
      }

      if (num == 259 || num == 261 && this.ahg) {
         if (this.ahg || keyInput.hasCtrl()) {
            this.updateNext();
         } else if (!this.ahe.isEmpty()) {
            this.ahe.setLength(this.ahe.offsetByCodePoints(this.ahe.length(), -1));
         }

         return true;
      } else {
         return false;
      }
   }
}
