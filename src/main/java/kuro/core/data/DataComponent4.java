package kuro.core.data;

import java.util.function.Supplier;
import kuro.core.world.WorldComponent10;

public class DataComponent4 extends WorldComponent10 {
   public DataComponent4(String string, float f, float g, float h, String string2, Supplier<Boolean> supplier) {
      super(string, f, g, h, 0.01);
      if (string2 != null && !string2.isEmpty()) {
         this.computeAlt(string2);
      }

      if (supplier != null) {
         this.compute(supplier);
      }
   }

   public DataComponent4(String string, float f, float g, float h, Supplier<Boolean> supplier) {
      this(string, f, g, h, "", supplier);
   }

   public DataComponent4(String string, float f, float g, float h, String string2) {
      this(string, f, g, h, string2, () -> true);
   }

   public DataComponent4(String string, float f, float g, float h) {
      this(string, f, g, h, "", () -> true);
   }

   public DataComponent4 compute(float f) {
      return this;
   }

   public Float getFloatAlt() {
      return this.getFloat();
   }
}
