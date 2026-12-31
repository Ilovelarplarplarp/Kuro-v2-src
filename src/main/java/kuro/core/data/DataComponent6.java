package kuro.core.data;

import net.minecraft.util.hit.BlockHitResult;

public class DataComponent6 {
   public void apply(float f, float g, float h) {
      DataComponent17.apply(f, g, h);
   }

   public void apply(float f, float g, float h, float i) {
      DataComponent17.apply(f, g, h, i);
   }

   public void update() {
      DataComponent17.updateSub();
   }

   public void updateAlt() {
      DataComponent17.updateAlt();
   }

   public float getFloat() {
      return DataComponent17.getFloatNext();
   }

   public float getFloatAlt() {
      return DataComponent17.getFloatExtra();
   }

   public boolean check() {
      return DataComponent17.check();
   }

   public BlockHitResult computeBlockHitResult(float f, float g, double d) {
      return DataComponent17.computeBlockHitResult(f, g, d);
   }
}
