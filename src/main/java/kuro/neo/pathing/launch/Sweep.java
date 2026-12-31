package kuro.neo.pathing.launch;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public sealed interface Sweep permits Sweep.Blocked, Sweep.Clear, Sweep.Clipped, Sweep.Partial {
   final class Blocked implements Sweep {
      @NotNull
      public static final Sweep.Blocked REF = new Sweep.Blocked();

      @NotNull
      @Override
      public String toString() {
         return "Blocked";
      }

      @Override
      public int hashCode() {
         return 1709645277;
      }

      @Override
      public boolean equals(@Nullable Object object) {
         return this == object ? true : object instanceof Sweep.Blocked;
      }
   }

   final class Clear implements Sweep {
      @NotNull
      public static final Sweep.Clear REF = new Sweep.Clear();

      @NotNull
      @Override
      public String toString() {
         return "Clear";
      }

      @Override
      public int hashCode() {
         return -1570489730;
      }

      @Override
      public boolean equals(@Nullable Object object) {
         return this == object ? true : object instanceof Sweep.Clear;
      }
   }

   final class Clipped implements Sweep {
      public final int count;
      public final int countAlt;

      public Clipped(int i, int j) {
         this.count = i;
         this.countAlt = j;
      }

      public final int getIntAlt() {
         return this.count;
      }

      public final int getInt() {
         return this.countAlt;
      }
   }

   final class Partial implements Sweep {
      @NotNull
      public static final Sweep.Partial REF = new Sweep.Partial();

      @NotNull
      @Override
      public String toString() {
         return "Partial";
      }

      @Override
      public int hashCode() {
         return 938149234;
      }

      @Override
      public boolean equals(@Nullable Object object) {
         return this == object ? true : object instanceof Sweep.Partial;
      }
   }
}
