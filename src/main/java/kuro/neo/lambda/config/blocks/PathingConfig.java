package kuro.neo.lambda.config.blocks;

import kuro.neo.pathing.core.ArrivalMode;
import kuro.neo.pathing.world.snapshot.HazardRules;
import org.jetbrains.annotations.NotNull;

public interface PathingConfig {
   boolean checkCore();

   boolean check_12();

   boolean check_20();

   boolean checkExtra();

   boolean check_14();

   double getDoubleSub();

   boolean check_13();

   int getIntNext();

   boolean checkAlt();

   boolean checkNext();

   int getIntMain();

   boolean checkEx();

   boolean check();

   boolean check_16();

   boolean check_15();

   boolean check_18();

   boolean check_10();

   boolean checkSub();

   boolean checkAux();

   double getDoubleNext();

   double getDouble();

   boolean check_11();

   double getDoubleAlt();

   @NotNull
   ArrivalMode getAlt();

   double getDoubleMain();

   int getIntAlt();

   int getIntEx();

   int getInt();

   int getIntExt();

   int getIntCore();

   int getIntSub();

   int getIntExtra();

   boolean check_19();

   int getIntAux();

   boolean checkMain();

   boolean checkExt();

   boolean check_17();

   default int getInt_10() {
      return 160;
   }

   @NotNull
   default HazardRules get() {
      return new HazardRules(this.check_16(), this.check_15(), this.check_18(), this.checkEx());
   }

   final class Part {
      @Deprecated
      public static int computeInt(@NotNull PathingConfig arg) {
         return arg.getInt_10();
      }

      @Deprecated
      @NotNull
      public static HazardRules compute(@NotNull PathingConfig arg) {
         return arg.get();
      }
   }
}
