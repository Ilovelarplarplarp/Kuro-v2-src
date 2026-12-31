package kuro.module.render;

import java.util.Stack;
import kuro.ui.widget.WidgetComponent3;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;

public class RenderComponent10 implements RenderApi {
   public DrawContext drawContext;
   public float CI = 1.0F;
   public float CJ = 1.0F;
   public int CK = 0;
   public final Stack<Integer> CL = new Stack<>();

   public void apply(DrawContext drawContext) {
      this.drawContext = drawContext;
   }

   public DrawContext getDrawContext() {
      return this.drawContext;
   }

   public int computeInt(int i) {
      if (this.CJ >= 1.0F) {
         return i;
      }

      int num = i >> 24 & 0xFF;
      int num2 = (int)(num * this.CJ);
      return num2 << 24 | i & 16777215;
   }

   @Override
   public void apply(float f, float g, float h, float i) {
      this.CI = h;
      this.CJ = i;
      this.CK = 0;
      this.CL.clear();
      if (this.drawContext != null) {
         this.drawContext.getMatrices().pushMatrix();
         this.drawContext.getMatrices().scale(h, h);
      }
   }

   @Override
   public void updateNext() {
      while (this.CK > 0) {
         this.update();
      }

      this.CL.clear();
      if (this.drawContext != null) {
         this.drawContext.getMatrices().popMatrix();
      }

      this.CI = 1.0F;
      this.CJ = 1.0F;
   }

   @Override
   public void updateMain() {
      this.CL.push(this.CK);
   }

   @Override
   public void updateAlt() {
      if (!this.CL.isEmpty()) {
         int num = this.CL.pop();

         while (this.CK > num) {
            this.update();
         }
      }
   }

   @Override
   public void applyAlt(float f, float g, float h, float i) {
      if (this.drawContext != null && !(h <= 0.0F) && !(i <= 0.0F)) {
         int num = (int)Math.floor(f);
         int num2 = (int)Math.floor(g);
         int num3 = (int)Math.ceil(f + h);
         int num4 = (int)Math.ceil(g + i);
         this.CK++;
         this.drawContext.enableScissor(num, num2, num3, num4);
      }
   }

   @Override
   public void update() {
      if (this.drawContext != null && this.CK > 0) {
         this.CK--;
         this.drawContext.disableScissor();
      }
   }

   @Override
   public void apply(float f, float g, float h, float i, int j) {
      if (this.drawContext != null && !(h <= 0.0F) && !(i <= 0.0F)) {
         WidgetComponent3.apply(this.drawContext, (int)f, (int)g, (int)h, (int)i, this.computeInt(j));
      }
   }

   @Override
   public void applySub(float f, float g, float h, float i, float j, int k) {
      if (this.drawContext != null && !(h <= 0.0F) && !(i <= 0.0F)) {
         WidgetComponent3.apply(this.drawContext, (int)f, (int)g, (int)h, (int)i, (int)j, this.computeInt(k));
      }
   }

   @Override
   public void applyNext(float f, float g, float h, float i, float j, int k) {
      if (this.drawContext != null && !(h <= 0.0F) && !(i <= 0.0F)) {
         WidgetComponent3.applyNext(this.drawContext, (int)f, (int)g, (int)h, (int)i, (int)j, this.computeInt(k));
      }
   }

   @Override
   public void apply(float f, float g, float h, float i, float j, float k, float l, float m, int n) {
      if (this.drawContext != null && !(h <= 0.0F) && !(i <= 0.0F)) {
         WidgetComponent3.apply(this.drawContext, (int)f, (int)g, (int)h, (int)i, (int)Math.max(j, k), this.computeInt(n));
      }
   }

   @Override
   public void apply(float f, float g, float h, float i, float j, int k) {
      if (this.drawContext != null && !(h <= 0.0F) && !(i <= 0.0F)) {
         int num = this.computeInt(k);
         int num2 = Math.max(1, (int)j);
         WidgetComponent3.apply(this.drawContext, (int)f, (int)g, (int)h, num2, num);
         WidgetComponent3.apply(this.drawContext, (int)f, (int)(g + i - num2), (int)h, num2, num);
         WidgetComponent3.apply(this.drawContext, (int)f, (int)(g + num2), num2, (int)(i - num2 * 2), num);
         WidgetComponent3.apply(this.drawContext, (int)(f + h - num2), (int)(g + num2), num2, (int)(i - num2 * 2), num);
      }
   }

   @Override
   public void apply(float f, float g, float h, float i, float j, float k, int l) {
      if (this.drawContext != null && !(h <= 0.0F) && !(i <= 0.0F)) {
         int num = this.computeInt(l);
         int num2 = Math.max(1, (int)k);
         WidgetComponent3.apply(this.drawContext, (int)(f + j), (int)g, (int)(h - j * 2.0F), num2, num);
         WidgetComponent3.apply(this.drawContext, (int)(f + j), (int)(g + i - num2), (int)(h - j * 2.0F), num2, num);
         WidgetComponent3.apply(this.drawContext, (int)f, (int)(g + j), num2, (int)(i - j * 2.0F), num);
         WidgetComponent3.apply(this.drawContext, (int)(f + h - num2), (int)(g + j), num2, (int)(i - j * 2.0F), num);
      }
   }

   @Override
   public void apply(float f, float g, float h, int i) {
      if (this.drawContext != null && !(h <= 0.0F)) {
         int num = (int)h;
         WidgetComponent3.apply(this.drawContext, (int)(f - num), (int)(g - num), num * 2, num * 2, num, this.computeInt(i));
      }
   }

   @Override
   public void apply(float f, float g, float h, float i, float j, int k, int l, boolean bl) {
      if (this.drawContext != null && !(h <= 0.0F) && !(i <= 0.0F)) {
         int num = this.computeInt(k);
         int num2 = this.computeInt(l);
         if (bl) {
            WidgetComponent3.applyAlt(this.drawContext, (int)f, (int)g, (int)h, (int)i, num, num2);
         } else {
            WidgetComponent3.applyMain(this.drawContext, (int)f, (int)g, (int)h, (int)i, num, num2);
         }
      }
   }

   @Override
   public void applyAlt(float f, float g, float h, float i, float j, int k) {
      if (this.drawContext != null && !(h <= 0.0F) && !(i <= 0.0F)) {
         WidgetComponent3.applySub(this.drawContext, (int)f, (int)g, (int)h, (int)i, (int)j, this.computeInt(k));
      }
   }

   @Override
   public void apply(String string, float f, float g, float h, int i, int j) {
      if (this.drawContext != null && string != null && !string.isEmpty()) {
         TextRenderer textRenderer2 = MinecraftClient.getInstance().textRenderer;
         int num = textRenderer2.getWidth(string);
         float fVal = f;
         if ((j & 2) != 0) {
            fVal = f - num / 2.0F;
         } else if ((j & 4) != 0) {
            fVal = f - num;
         }

         float fVal2 = g;
         if ((j & 16) != 0) {
            fVal2 = g - 9.0F / 2.0F;
         } else if ((j & 32) != 0) {
            fVal2 = g - 9.0F;
         }

         this.drawContext.drawText(textRenderer2, string, (int)fVal, (int)fVal2, this.computeInt(i), false);
      }
   }

   @Override
   public void apply(String string, float f, float g, float h, int i, int j, int k) {
      if (this.drawContext != null && string != null && !string.isEmpty()) {
         this.apply(string, f + 1.0F, g + 1.0F, h, j, k);
         this.apply(string, f, g, h, i, k);
      }
   }

   @Override
   public float computeFloat(String string, float f) {
      if (string != null && !string.isEmpty()) {
         TextRenderer textRenderer2 = MinecraftClient.getInstance().textRenderer;
         return textRenderer2.getWidth(string);
      } else {
         return 0.0F;
      }
   }

   @Override
   public void applyNext(float f, float g, float h, int i) {
      if (this.drawContext != null) {
         int num = this.computeInt(i);
         int num2 = (int)h;

         for (int num3 = 0; num3 < num2; num3++) {
            WidgetComponent3.apply(this.drawContext, (int)(f - num2 + num3), (int)(g - num2 / 2 + num3), (num2 - num3) * 2, 1, num);
         }
      }
   }

   @Override
   public void applyAlt(float f, float g, float h, int i) {
      if (this.drawContext != null) {
         int num = this.computeInt(i);
         int num2 = (int)h;

         for (int num3 = 0; num3 < num2; num3++) {
            WidgetComponent3.apply(this.drawContext, (int)(f - num2 / 2 + num3), (int)(g - num2 + num3), 1, (num2 - num3) * 2, num);
         }
      }
   }

   @Override
   public void applyMain(float f, float g, float h, float i, float j, int k) {
      if (this.drawContext != null) {
         float fVal = h - f;
         float fVal2 = i - g;
         float fVal3 = (float)Math.hypot(fVal, fVal2);
         if (!(fVal3 <= 0.0F)) {
            float fVal4 = Math.min(f, h);
            float fVal5 = Math.min(g, i);
            float fVal6 = Math.max(Math.abs(fVal), j);
            float fVal7 = Math.max(Math.abs(fVal2), j);
            this.apply(fVal4, fVal5, fVal6, fVal7, k);
         }
      }
   }

   @Override
   public int computeInt(String string) {
      return 0;
   }

   @Override
   public void apply(int i, float f, float g, float h, float j, float k) {
   }
}
