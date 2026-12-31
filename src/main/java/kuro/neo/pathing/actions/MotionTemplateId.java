package kuro.neo.pathing.actions;

import kotlin.jvm.JvmInline;

@JvmInline
public final class MotionTemplateId {
   public final int count;

   public MotionTemplateId(int count) {
      this.count = count;
   }

   public final int getInt() {
      return this.count;
   }

   public final int getIntAlt() {
      return this.count;
   }

   public static String formatText(int i) {
      return "MotionTemplateId(value=" + i + ")";
   }

   @Override
   public String toString() {
      return formatText(this.count);
   }

   public static int computeInt(int i) {
      return Integer.hashCode(i);
   }

   @Override
   public int hashCode() {
      return computeInt(this.count);
   }

   public static boolean matches(int i, Object object) {
      if (!(object instanceof MotionTemplateId)) {
         return false;
      }

      int num = ((MotionTemplateId)object).getIntAlt();
      return i == num;
   }

   @Override
   public boolean equals(Object object) {
      return matches(this.count, object);
   }

   public static int computeIntAlt(int i) {
      return i;
   }

   public static final boolean matches(int i, int j) {
      return i == j;
   }
}
