package kuro.neo.pathing.find;

import kotlin.enums.EnumEntries;
import org.jetbrains.annotations.NotNull;

public enum BlockSource {
   REF("loaded chunks"),
   REFAlt("NeoPathfinder's terrain cache"),
   REFNext("Baritone's cache");
      public static final kotlin.enums.EnumEntries<BlockSource> enumEntries = kotlin.enums.EnumEntriesKt.enumEntries(values());


   @NotNull
   public final String text;

   BlockSource(String string2) {
      this.text = string2;
   }

   @NotNull
   public final String getText() {
      return this.text;
   }

   @NotNull
   public static EnumEntries<BlockSource> getEnumEntries() {
      return enumEntries;
   }
}
