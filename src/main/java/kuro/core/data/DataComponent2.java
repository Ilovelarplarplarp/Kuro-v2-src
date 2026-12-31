package kuro.core.data;

public final class DataComponent2 {
   public static final DataComponent2 REF = new DataComponent2();

   public float computeFloat(float f) {
      return Math.round(f / 45.0F) * 45.0F;
   }
}
