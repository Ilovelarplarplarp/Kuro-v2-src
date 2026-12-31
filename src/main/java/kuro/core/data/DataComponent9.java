package kuro.core.data;

import java.util.function.Supplier;
import kuro.core.world.WorldComponent8;

public class DataComponent9 extends WorldComponent8 {
   public DataComponent9(String string, Boolean boolean_, Supplier<Boolean> supplier) {
      super(string, boolean_);
      if (supplier != null) {
         this.compute(supplier);
      }
   }

   public DataComponent9(String string, Boolean boolean_) {
      this(string, boolean_, () -> true);
   }

   public Boolean getBooleanAlt() {
      return this.getBoolean();
   }
}
