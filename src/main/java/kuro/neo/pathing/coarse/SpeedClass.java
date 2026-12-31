package kuro.neo.pathing.coarse;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public enum SpeedClass {
   REFAlt,
   REFNext;
      public static final kotlin.enums.EnumEntries<SpeedClass> enumEntries = kotlin.enums.EnumEntriesKt.enumEntries(values());


   @NotNull
   public static final SpeedClass.Companion REF = new SpeedClass.Companion();
   public static final double VALUE = 0.15;

   @NotNull
   public static EnumEntries<SpeedClass> getEnumEntries() {
      return enumEntries;
   }

   public static final class Companion {
      public Companion() {
      }

      @NotNull
      public final SpeedClass compute(double d) {
         return d >= 0.15 ? SpeedClass.REFNext : SpeedClass.REFAlt;
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
