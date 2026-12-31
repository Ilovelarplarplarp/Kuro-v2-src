package kuro.core.geom;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class GeomComponent {
   public static final List<Consumer<GeomComponent>> LIST = new ArrayList<>();
   public float amount;
   public float amountAlt;

   public GeomComponent(float f, float g) {
      this.amount = f;
      this.amountAlt = g;
   }

   public float getFloatAlt() {
      return this.amount;
   }

   public float getFloat() {
      return this.amountAlt;
   }

   public static void apply(Consumer<GeomComponent> consumer) {
      LIST.add(consumer);
   }

   public static void apply(GeomComponent arg) {
      for (Consumer consumer2 : LIST) {
         consumer2.accept(arg);
      }
   }

   public void apply(float f) {
      this.amount = f;
   }

   public void applyAlt(float f) {
      this.amountAlt = f;
   }
}
