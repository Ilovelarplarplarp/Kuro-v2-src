package kuro.ui.widget;

import kuro.module.render.RenderComponent2;

public final class WidgetComponent6 {
   public static final int Ph = 1;
   public static final int Pi = 2;
   public static final int Pj = 4;
   public static final int Pk = 8;
   public static final int Pl = 16;
   public static final int Pm = 32;
   public static final int Pn = 9;
   public static final int Po = 10;
   public static final int Pp = 12;
   public static final int Pq = 17;
   public static final int Pr = 18;
   public static final int Ps = 20;

   public static int computeInt(int i) {
      return i;
   }

   public static int computeInt(int i, int j) {
      return Math.max(0, Math.min(255, j)) << 24 | i & 16777215;
   }

   public static int computeInt(int i, float f) {
      int num = i >> 24 & 0xFF;
      int num2 = Math.round(num * Math.max(0.0F, Math.min(1.0F, f)));
      return num2 << 24 | i & 16777215;
   }

   public static int computeIntNext(int i, float f) {
      int num = i >> 16 & 0xFF;
      int num2 = i >> 8 & 0xFF;
      int num3 = i & 0xFF;
      num = Math.min(255, (int)(num + (255 - num) * f));
      num2 = Math.min(255, (int)(num2 + (255 - num2) * f));
      num3 = Math.min(255, (int)(num3 + (255 - num3) * f));
      return (i >> 24 & 0xFF) << 24 | num << 16 | num2 << 8 | num3;
   }

   public static int computeIntAlt(int i, float f) {
      int num = i >> 16 & 0xFF;
      int num2 = i >> 8 & 0xFF;
      int num3 = i & 0xFF;
      num = Math.max(0, (int)(num * (1.0F - f)));
      num2 = Math.max(0, (int)(num2 * (1.0F - f)));
      num3 = Math.max(0, (int)(num3 * (1.0F - f)));
      return (i >> 24 & 0xFF) << 24 | num << 16 | num2 << 8 | num3;
   }

   public static int computeInt(int i, int j, float f) {
      f = Math.max(0.0F, Math.min(1.0F, f));
      int num = i >> 16 & 0xFF;
      int num2 = i >> 8 & 0xFF;
      int num3 = i & 0xFF;
      int num4 = i >> 24 & 0xFF;
      int num5 = j >> 16 & 0xFF;
      int num6 = j >> 8 & 0xFF;
      int num7 = j & 0xFF;
      int num8 = j >> 24 & 0xFF;
      return (int)(num4 + (num8 - num4) * f) << 24
         | (int)(num + (num5 - num) * f) << 16
         | (int)(num2 + (num6 - num2) * f) << 8
         | (int)(num3 + (num7 - num3) * f);
   }

   public static void updateNext() {
      RenderComponent2.get().updateMain();
   }

   public static void applyNext(long l) {
      updateNext();
   }

   public static void update() {
      RenderComponent2.get().updateAlt();
   }

   public static void apply(float f, float g, float h) {
      RenderComponent2.get().apply(f, g, h);
   }

   public static void apply(long l) {
      update();
   }

   public static void apply(float f, float g, float h, float i) {
      RenderComponent2.get().applyAlt(f, g, h, i);
   }

   public static void applyAlt(long l, float f, float g, float h, float i) {
      apply(f, g, h, i);
   }

   public static void applyAlt(float f, float g, float h, float i) {
      apply(f, g, h, i);
   }

   public static void apply(long l, float f, float g, float h, float i) {
      apply(f, g, h, i);
   }

   public static void updateAlt() {
      RenderComponent2.get().update();
   }

   public static void applyAlt(long l) {
      updateAlt();
   }

   public static void applyAlt(float f, float g, float h, float i, int j) {
      RenderComponent2.get().apply(f, g, h, i, j);
   }

   public static void apply(long l, float f, float g, float h, float i, int j) {
      applyAlt(f, g, h, i, j);
   }

   public static void applyAlt(float f, float g, float h, float i, float j, int k) {
      RenderComponent2.get().applySub(f, g, h, i, j, k);
   }

   public static void applyExtra(long l, float f, float g, float h, float i, float j, int k) {
      applyAlt(f, g, h, i, j, k);
   }

   public static void applyMain(float f, float g, float h, float i, float j, int k) {
      RenderComponent2.get().applyNext(f, g, h, i, j, k);
   }

   public static void applyNext(long l, float f, float g, float h, float i, float j, int k) {
      applyMain(f, g, h, i, j, k);
   }

   public static void applyNext(float f, float g, float h, float i, float j, int k) {
      RenderComponent2.get().apply(f, g, h, i, 0.0F, 0.0F, j, j, k);
   }

   public static void applySub(long l, float f, float g, float h, float i, float j, int k) {
      applyNext(f, g, h, i, j, k);
   }

   public static void apply(float f, float g, float h, float i, float j, float k, float l, float m, int n) {
      RenderComponent2.get().apply(f, g, h, i, j, k, l, m, n);
   }

   public static void apply(long l, float f, float g, float h, float i, float j, float k, float m, float n, int o) {
      apply(f, g, h, i, j, k, m, n, o);
   }

   public static void applySub(float f, float g, float h, float i, float j, int k) {
      RenderComponent2.get().apply(f, g, h, i, j, k);
   }

   public static void applyMain(long l, float f, float g, float h, float i, float j, int k) {
      applySub(f, g, h, i, j, k);
   }

   public static void apply(float f, float g, float h, float i, float j, float k, int l) {
      RenderComponent2.get().apply(f, g, h, i, j, k, l);
   }

   public static void apply(long l, float f, float g, float h, float i, float j, float k, int m) {
      apply(f, g, h, i, j, k, m);
   }

   public static void apply(float f, float g, float h, int i) {
      RenderComponent2.get().apply(f, g, h, i);
   }

   public static void applyAlt(long l, float f, float g, float h, int i) {
      apply(f, g, h, i);
   }

   public static void apply(float f, float g, float h, float i, int j) {
      RenderComponent2.get().apply(f - h, g - h, h * 2.0F, h * 2.0F, h, i, j);
   }

   public static void applyAlt(long l, float f, float g, float h, float i, int j) {
      apply(f, g, h, i, j);
   }

   public static void applyExtra(float f, float g, float h, float i, float j, int k) {
      RenderComponent2.get().applyMain(f, g, h, i, j, k);
   }

   public static void apply(long l, float f, float g, float h, float i, float j, int k) {
      applyExtra(f, g, h, i, j, k);
   }

   public static void apply(float f, float g, float h, float i, float j, int k, int l, boolean bl) {
      RenderComponent2.get().apply(f, g, h, i, j, k, l, bl);
   }

   public static void apply(float f, float g, float h, float i, int j, int k, boolean bl) {
      apply(f, g, h, i, 0.0F, j, k, bl);
   }

   public static void apply(long l, float f, float g, float h, float i, float j, int k, int m, boolean bl) {
      apply(f, g, h, i, j, k, m, bl);
   }

   public static void apply(long l, float f, float g, float h, float i, boolean bl, int j, int k) {
      apply(f, g, h, i, 0.0F, j, k, bl);
   }

   public static void apply(float f, float g, float h, float i, float j, int k) {
      RenderComponent2.get().applyAlt(f, g, h, i, j, k);
   }

   public static void applyAlt(long l, float f, float g, float h, float i, float j, int k) {
      apply(f, g, h, i, j, k);
   }

   public static void apply(String string, float f, float g, float h, int i, int j) {
      RenderComponent2.get().apply(string, f, g, h, i, j);
   }

   public static void apply(long l, String string, float f, float g, float h, int i, int j) {
      apply(string, f, g, h, i, j);
   }

   public static void apply(String string, float f, float g, float h, int i, int j, int k) {
      RenderComponent2.get().apply(string, f, g, h, i, j, k);
   }

   public static void apply(long l, String string, float f, float g, float h, int i, int j, int k) {
      apply(string, f, g, h, i, j, k);
   }

   public static float computeFloat(String string, float f) {
      return RenderComponent2.get().computeFloat(string, f);
   }

   public static float computeFloat(long l, String string, float f) {
      return computeFloat(string, f);
   }

   public static void applyNext(float f, float g, float h, int i) {
      RenderComponent2.get().applyNext(f, g, h, i);
   }

   public static void applyNext(long l, float f, float g, float h, int i) {
      applyNext(f, g, h, i);
   }

   public static void applyAlt(float f, float g, float h, int i) {
      RenderComponent2.get().applyAlt(f, g, h, i);
   }

   public static void apply(long l, float f, float g, float h, int i) {
      applyAlt(f, g, h, i);
   }

   public static void apply(float f, float g, float h, float i, float j, int k, float l) {
      RenderComponent2.get().apply(f, g, h, i, j, k, l);
   }

   public static void apply(long l, float f, float g, float h, float i, float j, int k, float m) {
      apply(f, g, h, i, j, k, m);
   }

   public static int computeInt(String string) {
      return RenderComponent2.get().computeInt(string);
   }

   public static int computeInt(long l, String string) {
      return computeInt(string);
   }

   public static void apply(int i, float f, float g, float h, float j, float k) {
      RenderComponent2.get().apply(i, f, g, h, j, k);
   }

   public static void apply(int i, float f, float g, float h, float j, float k, float l, float m, float n, float o, float p) {
      RenderComponent2.get().apply(i, f, g, h, j, k, l, m, n, o, p);
   }

   public static void apply(long l, int i, float f, float g, float h, float j, float k) {
      apply(i, f, g, h, j, k);
   }

   public static void apply(long l, int i, float f, float g, float h, float j, float k, float m, float n, float o, float p, float q) {
      apply(i, f, g, h, j, k, m, n, o, p, q);
   }

   public static void apply(int i, float f, float g, float h, float j) {
      if (i > 0) {
         apply(i, f, g, h, h, 0.125F, 0.125F, 0.125F, 0.125F, j, 1.0F);
         apply(i, f, g, h, h, 0.625F, 0.125F, 0.125F, 0.125F, j, 1.0F);
      }
   }

   public static void applyAlt(String string, float f, float g, float h, int i, int j) {
      if (string != null && !string.isEmpty() && j > 0) {
         float fVal = Math.max(0, Math.min(255, j)) / 255.0F;
         float fVal2 = computeFloat(string, h);
         float fVal3 = h + 6.0F;
         float fVal4 = fVal2 + 12.0F;
         float fVal5 = f - fVal4 / 2.0F;
         float fVal6 = g - fVal3;
         applyAlt(fVal5, fVal6, fVal4, fVal3, fVal3 / 2.0F, computeInt(-15856111, Math.round(217.0F * fVal)));
         apply(fVal5, fVal6, fVal4, fVal3, fVal3 / 2.0F, 1.0F, computeInt(i, Math.round(110.0F * fVal)));
         apply(string, f, fVal6 + fVal3 / 2.0F, h, computeInt(-1184270, Math.round(255.0F * fVal)), 18);
      }
   }

   public static void apply(float[] fs, int i) {
      RenderComponent2.get().apply(fs, i);
   }

   public static void apply(float[] fs, boolean bl, float f, int i) {
      RenderComponent2.get().apply(fs, bl, f, i);
   }
}
