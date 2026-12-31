package kuro.core.world;

import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Supplier;

public abstract class WorldComponent9<T> {
   public final String text;
   public final String textAlt;
   public Supplier<Boolean> supplier = () -> true;
   public String textNext;
   public Object obj;
   public boolean flag;
   public Consumer<T> consumer;

   public WorldComponent9(String string) {
      this(string, "");
   }

   public WorldComponent9(String string, String string2) {
      this.text = string;
      this.textAlt = string2;
   }

   public String getTextAlt() {
      return this.text;
   }

   public String getTextNext() {
      return this.textAlt;
   }

   public String getTextSub() {
      return this.textNext;
   }

   public WorldComponent9<T> compute(String string) {
      this.textNext = string;
      return this;
   }

   public boolean checkNext() {
      return this.supplier.get();
   }

   public Supplier<Boolean> getSupplier() {
      return this.supplier;
   }

   public WorldComponent9<T> compute(Supplier<Boolean> supplier) {
      this.supplier = supplier;
      return this;
   }

   public WorldComponent9<T> computeAlt(Consumer<T> consumer) {
      this.consumer = consumer;
      return this;
   }

   public void applyAlt(T object) {
      if (this.consumer != null) {
         this.consumer.accept((T)object);
      }
   }

   public abstract T getObject();

   public abstract void apply(T object);

   public final void updateMain() {
      if (!this.flag) {
         this.flag = true;
         this.obj = computeObject(this.getObject());
      }
   }

   public final boolean checkSub() {
      return this.flag;
   }

   public final Object getObjectAlt() {
      return computeObject(this.obj);
   }

   public final boolean checkAlt() {
      return !this.flag ? false : !matches(this.getObject(), this.obj);
   }

   public final void updateNext() {
      if (this.flag) {
         this.apply((T)computeObject(this.obj));
      }
   }

   public static Object computeObject(Object object) {
      return object instanceof double[] dValArr ? dValArr.clone() : object;
   }

   public static boolean matches(Object object, Object object2) {
      if (object == object2) {
         return true;
      }

      if (object != null && object2 != null) {
         if (object instanceof double[] dValArr && object2 instanceof double[] dValArr2) {
            if (dValArr.length != dValArr2.length) {
               return false;
            }

            for (int num = 0; num < dValArr.length; num++) {
               if (Math.abs(dValArr[num] - dValArr2[num]) > 1.0E-6) {
                  return false;
               }
            }

            return true;
         } else {
            return object instanceof Number number && object2 instanceof Number number2
               ? Double.compare(number.doubleValue(), number2.doubleValue()) == 0 || Math.abs(number.doubleValue() - number2.doubleValue()) < 1.0E-6
               : Objects.equals(object, object2);
         }
      } else {
         return false;
      }
   }
}
