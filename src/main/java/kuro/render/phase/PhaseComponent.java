package kuro.render.phase;

public final class PhaseComponent {
   public static final int COUNT = 1;
   public static final int COUNTAlt = 2;
   public static final int COUNTNext = 3;
   public static volatile long longVal;
   public static volatile int count;
   public static volatile int countAlt = -1;
   public static volatile long longValAlt;
   public static volatile String text;
   public static volatile String textAlt;
   public static volatile boolean flag;
   public static volatile boolean flagAlt;
   public static volatile long longValNext;

   public static String formatText(int i) {
      switch (i) {
         case 1:
            return "post-blit";
         case 2:
            return "pre-present";
         case 3:
            return "post-render";
         default:
            return "none";
      }
   }
}
