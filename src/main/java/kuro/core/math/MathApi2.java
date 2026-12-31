package kuro.core.math;

public interface MathApi2 {
   void apply(float f);

   void updateAlt();

   void applyAlt(float f);

   void update();

   void apply(float f, float g, float h, float i, int j);

   void apply(float f, float g, float h, float i, float j, int k);

   void apply(float f, float g, float h, float i, float j, float k, int l);

   void apply(MathMode arg, String string, float f, float g, float h, int i);

   float computeFloat(MathMode arg, String string, float f);

   void apply(MathMode2 arg, float f, float g, float h, int i);

   void applyNext(Object object, float f, float g, float h);

   void applyAlt(Object object, float f, float g, float h);

   void apply(Object object, float f, float g, float h);

   void apply(Object object, float f, float g, float h, float i);

   void apply(Object object, float f, float g, float h, float i, float j);
}
