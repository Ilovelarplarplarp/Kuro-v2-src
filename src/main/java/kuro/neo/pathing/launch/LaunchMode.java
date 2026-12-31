package kuro.neo.pathing.launch;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public enum LaunchMode {
   REFAlt(true, true),
   REFNext(false, true),
   REFMain(true, false),
   REFSub(false, false);
      public static final kotlin.enums.EnumEntries<LaunchMode> enumEntries = kotlin.enums.EnumEntriesKt.enumEntries(values());


   @NotNull
   public static final LaunchMode.Companion REF = new LaunchMode.Companion();
   public final boolean flag;
   public final boolean flagAlt;
   public static final double VALUE = 1.25;
   public static final int COUNT = 2;

   LaunchMode(boolean bl, boolean bl2) {
      this.flag = bl;
      this.flagAlt = bl2;
   }

   public final boolean checkAlt() {
      return this.flag;
   }

   public final boolean checkNext() {
      return this.flagAlt;
   }

   public final boolean check() {
      return !this.flagAlt;
   }

   public final boolean matches(double d) {
      return this.flagAlt ? d <= 1.25 : d < 0.0;
   }

   @NotNull
   public static EnumEntries<LaunchMode> getEnumEntries() {
      return enumEntries;
   }

   public static final class Companion {
      public Companion() {
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
