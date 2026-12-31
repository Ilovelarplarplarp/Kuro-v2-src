package kuro.core.math;

import java.util.List;

public interface MathApi {
   default boolean check() {
      return false;
   }

   default boolean matches(String string) {
      return true;
   }

   String getTextNext();

   int getInt();

   float getFloat();

   float getFloatAlt();

   default int getIntAlt() {
      return -1;
   }

   String getTextSub();

   double getDouble();

   double getDoubleNext();

   double getDoubleAlt();

   default String getTextAlt() {
      return null;
   }

   default String getText() {
      return null;
   }

   default boolean checkAlt() {
      return true;
   }

   default String getTextMain() {
      return null;
   }

   List<MathComponent2.Part4> getList();

   List<MathComponent2.Part6> getListMain();

   List<MathComponent2.Part2> getListNext();

   MathComponent2.Part3[][] get();

   MathComponent2.Part getAlt();

   List<MathComponent2.Part5> getListAlt();
}
