package kuro.core.data;

import java.util.function.Supplier;
import kuro.core.world.WorldComponent12;

public class DataComponent5 extends WorldComponent12 {
   public DataComponent5(String string, String[] strings, String string2, Supplier<Boolean> supplier) {
      super(string, string2, strings);
      if (supplier != null) {
         this.compute(supplier);
      }
   }

   public DataComponent5(String string, String[] strings, String string2) {
      this(string, strings, string2, () -> true);
   }

   public String getText() {
      return this.getTextMain();
   }
}
