package kuro.module.render;

public interface RenderApi {
   void apply(float f, float g, float h, float i);

   void updateNext();

   void updateMain();

   void updateAlt();

   default void apply(float f, float g, float h) {
   }

   void applyAlt(float f, float g, float h, float i);

   void update();

   void apply(float f, float g, float h, float i, int j);

   void applySub(float f, float g, float h, float i, float j, int k);

   void applyNext(float f, float g, float h, float i, float j, int k);

   void apply(float f, float g, float h, float i, float j, float k, float l, float m, int n);

   void apply(float f, float g, float h, float i, float j, int k);

   void apply(float f, float g, float h, float i, float j, float k, int l);

   void apply(float f, float g, float h, int i);

   void apply(float f, float g, float h, float i, float j, int k, int l, boolean bl);

   void applyAlt(float f, float g, float h, float i, float j, int k);

   void apply(String string, float f, float g, float h, int i, int j);

   void apply(String string, float f, float g, float h, int i, int j, int k);

   float computeFloat(String string, float f);

   void applyNext(float f, float g, float h, int i);

   void applyAlt(float f, float g, float h, int i);

   void applyMain(float f, float g, float h, float i, float j, int k);

   default void apply(float f, float g, float h, float i, float j, int k, float l) {
      this.applySub(f, g, h, i, j, k);
   }

   int computeInt(String string);

   void apply(int i, float f, float g, float h, float j, float k);

   default void apply(int i, float f, float g, float h, float j, float k, float l, float m, float n, float o, float p) {
      this.apply(i, f, g, h, j, p);
   }

   default void apply(float[] fs, int i) {
   }

   default void apply(float[] fs, boolean bl, float f, int i) {
   }
}
