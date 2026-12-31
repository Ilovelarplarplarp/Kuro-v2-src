package kuro.core.data;

import kuro.core.pool.Scaffold;

public final class DataComponent16 {
   public static int count = 0;

   public static boolean matches(Class<?> class_) {
      if (class_ == DataComponent12.class) {
         return DataComponent8.check();
      } else if (class_ == DataComponent13.class) {
         return DataComponent13.check();
      } else {
         return class_ == Scaffold.class ? DataComponent8.checkAlt() : false;
      }
   }

   public static <T> T computeObject(Class<T> class_) {
      return (T)(class_ == Scaffold.class ? class_.cast(DataComponent8.get()) : null);
   }
}
