package kuro.neo.pathing.core;

import kotlin.enums.EnumEntries;
import kuro.neo.lambda.util.NamedEnum;
import org.jetbrains.annotations.NotNull;

public enum ArrivalMode implements NamedEnum {
   REF("Stand Still"),
   REFAlt("Walk Through");
      public static final kotlin.enums.EnumEntries<ArrivalMode> enumEntries = kotlin.enums.EnumEntriesKt.enumEntries(values());


   @NotNull
   public final String text;

   ArrivalMode(String string2) {
      this.text = string2;
   }

   @NotNull
   @Override
   public String getText() {
      return this.text;
   }

   @NotNull
   public static EnumEntries<ArrivalMode> getEnumEntries() {
      return enumEntries;
   }
}
