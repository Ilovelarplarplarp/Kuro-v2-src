package kuro.neo.lambda.interaction.managers.rotating;

import kotlin.enums.EnumEntries;
import org.jetbrains.annotations.NotNull;

public enum RotationMode2 {
   REF("Silent"),
   REFAlt("Sync"),
   REFNext("Lock");
      public static final kotlin.enums.EnumEntries<RotationMode2> enumEntries = kotlin.enums.EnumEntriesKt.enumEntries(values());


   @NotNull
   public final String text;

   RotationMode2(String string2) {
      this.text = string2;
   }

   @NotNull
   public final String getText() {
      return this.text;
   }

   @NotNull
   public static EnumEntries<RotationMode2> getEnumEntries() {
      return enumEntries;
   }
}
