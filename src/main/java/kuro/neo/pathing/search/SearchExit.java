package kuro.neo.pathing.search;

import kotlin.enums.EnumEntries;
import org.jetbrains.annotations.NotNull;

public enum SearchExit {
   fV("solved"),
   fW("budget"),
   fX("exhausted"),
   fY("drained"),
   fZ("commit-refused");
      public static final kotlin.enums.EnumEntries<SearchExit> gb = kotlin.enums.EnumEntriesKt.enumEntries(values());


   @NotNull
   public final String fU;

   SearchExit(String string2) {
      this.fU = string2;
   }

   @NotNull
   @Override
   public String toString() {
      return this.fU;
   }

   @NotNull
   public static EnumEntries<SearchExit> getEnumEntries() {
      return gb;
   }
}
