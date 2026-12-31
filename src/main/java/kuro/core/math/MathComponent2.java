package kuro.core.math;

public final class MathComponent2 {
   public static final class Part {
      public final Object obj;
      public final String text;
      public final float amount;
      public final float amountAlt;
      public final Object[] objArray;
      public final float amountNext;
      public final float amountMain;

      public Part(Object object, String string, float f, float g, Object[] objects) {
         this(object, string, f, g, objects, -1.0F, -1.0F);
      }

      public Part(Object object, String string, float f, float g, Object[] objects, float h, float i) {
         this.obj = object;
         this.text = string;
         this.amount = f;
         this.amountAlt = g;
         this.objArray = objects;
         this.amountNext = h;
         this.amountMain = i;
      }
   }

   public static final class Part2 {
      public final Object obj;
      public final float amount;
      public final float amountAlt;

      public Part2(Object object, float f, float g) {
         this.obj = object;
         this.amount = f;
         this.amountAlt = g;
      }
   }

   public static final class Part3 {
      public final Object obj;
      public final int count;

      public Part3(Object object, int i) {
         this.obj = object;
         this.count = i;
      }
   }

   public static final class Part4 {
      public final String text;
      public final String textAlt;
      public final MathMode2 ref;
      public final boolean flag;

      public Part4(String string, String string2, MathMode2 arg) {
         this(string, string2, arg, true);
      }

      public Part4(String string, String string2, MathMode2 arg, boolean bl) {
         this.text = string;
         this.textAlt = string2;
         this.ref = arg;
         this.flag = bl;
      }
   }

   public static final class Part5 {
      public final Object obj;
      public final float amount;
      public final int count;

      public Part5(Object object, float f, int i) {
         this.obj = object;
         this.amount = f;
         this.count = i;
      }
   }

   public static final class Part6 {
      public final Object obj;
      public final String text;
      public final int count;
      public final int countAlt;

      public Part6(Object object, String string, int i, int j) {
         this.obj = object;
         this.text = string;
         this.count = i;
         this.countAlt = j;
      }
   }
}
