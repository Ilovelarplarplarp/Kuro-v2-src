package kuro.neo.lambda.config.blocks;

import kuro.neo.lambda.interaction.managers.rotating.RotationMode2;
import org.jetbrains.annotations.NotNull;

public interface RotationConfig {
   @NotNull
   RotationMode2 get();

   double getDoubleAlt();

   double getDoubleNext();

   double getDouble();

   int getIntAlt();

   int getInt();

   final class Human extends SmoothRotationConfig {
      @NotNull
      public static final RotationConfig.Human REF = new RotationConfig.Human();

      public Human() {
         super(40.0, 80.0, 2.5, null, 0, 0, 56, null);
      }
   }

   final class Instant implements RotationConfig {
      @NotNull
      public static final RotationConfig.Instant REF = new RotationConfig.Instant();
      @NotNull
      public static final RotationMode2 REFAlt = RotationMode2.REFAlt;
      public static final double VALUE = 180.0;
      public static final double VALUEAlt = 360.0;
      public static final double VALUENext = 0.0;
      public static final int COUNT = 0;
      public static final int COUNTAlt = 0;

      @NotNull
      @Override
      public RotationMode2 get() {
         return REFAlt;
      }

      @Override
      public double getDoubleAlt() {
         return VALUE;
      }

      @Override
      public double getDoubleNext() {
         return VALUEAlt;
      }

      @Override
      public double getDouble() {
         return VALUENext;
      }

      @Override
      public int getIntAlt() {
         return COUNT;
      }

      @Override
      public int getInt() {
         return COUNTAlt;
      }
   }

   final class Steady extends SmoothRotationConfig {
      @NotNull
      public static final RotationConfig.Steady REF = new RotationConfig.Steady();

      public Steady() {
         super(70.0, 140.0, 1.0, null, 0, 0, 56, null);
      }
   }
}
