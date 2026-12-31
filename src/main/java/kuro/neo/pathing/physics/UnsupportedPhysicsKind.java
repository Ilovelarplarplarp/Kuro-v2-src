package kuro.neo.pathing.physics;

import kotlin.enums.EnumEntries;
import org.jetbrains.annotations.NotNull;

public enum UnsupportedPhysicsKind {
   REF,
   REFAlt,
   REFNext,
   REFMain,
   REFSub,
   REFExtra,
   REFCore,
   REFAux;
      public static final kotlin.enums.EnumEntries<UnsupportedPhysicsKind> enumEntries = kotlin.enums.EnumEntriesKt.enumEntries(values());


   @NotNull
   public static EnumEntries<UnsupportedPhysicsKind> getEnumEntries() {
      return enumEntries;
   }
}
