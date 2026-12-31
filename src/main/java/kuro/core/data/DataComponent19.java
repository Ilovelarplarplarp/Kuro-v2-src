package kuro.core.data;

import java.util.function.Supplier;
import kuro.core.world.WorldComponent10;

public class DataComponent19 extends WorldComponent10 {
   public DataComponent19(String string, int i, int j, int k, String string2, Supplier<Boolean> supplier) {
      super(string, i, j, k, 1.0);
      if (supplier != null) {
         this.compute(supplier);
      }
   }

   public DataComponent19(String string, int i, int j, int k, Supplier<Boolean> supplier) {
      this(string, i, j, k, "", supplier);
   }

   public DataComponent19(String string, int i, int j, int k, String string2) {
      this(string, i, j, k, string2, () -> true);
   }

   public DataComponent19(String string, int i, int j, int k) {
      this(string, i, j, k, "", () -> true);
   }

   public Integer getInteger() {
      return this.getInt();
   }
}
