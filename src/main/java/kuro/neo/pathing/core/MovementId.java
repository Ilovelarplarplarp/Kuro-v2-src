package kuro.neo.pathing.core;

import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@JvmInline
public final class MovementId {
   @NotNull
   public static final MovementId.Companion REF = new MovementId.Companion();
   @NotNull
   public final String text;
   @NotNull
   public static final String TEXT = formatText("walk");
   @NotNull
   public static final String TEXTAlt = formatText("step_up");
   @NotNull
   public static final String TEXTNext = formatText("walk_off");
   @NotNull
   public static final String TEXTMain = formatText("drop");
   @NotNull
   public static final String TEXTSub = formatText("jump");
   @NotNull
   public static final String TEXTExtra = formatText("climb");
   @NotNull
   public static final String TEXTCore = formatText("ladder_catch");
   @NotNull
   public static final String TEXTAux = formatText("bounce");
   @NotNull
   public static final String TEXT_8 = formatText("fall");
   @NotNull
   public static final String TEXT_9 = formatText("swim");
   @NotNull
   public static final String TEXT_10 = formatText("enter_water");
   @NotNull
   public static final String TEXT_11 = formatText("exit_water");
   @NotNull
   public static final String TEXT_12 = formatText("dive");
   @NotNull
   public static final String TEXT_13 = formatText("honey_slide");
   @NotNull
   public static final String TEXT_14 = formatText("neo");
   @NotNull
   public static final Set<MovementId> SET;

   public MovementId(@NotNull String text) {
      this.text = text;
   }

   @NotNull
   public static final MovementId compute(@NotNull String text) {
      return new MovementId(text);
   }

   @NotNull
   public final String getText_16() {
      return this.text;
   }

   @NotNull
   public final String getText_14() {
      return this.text;
   }

   @NotNull
   public static String formatTextAlt(String string) {
      return string;
   }

   @NotNull
   @Override
   public String toString() {
      return formatTextAlt(this.text);
   }

   public static int computeInt(String string) {
      return string.hashCode();
   }

   @Override
   public int hashCode() {
      return computeInt(this.text);
   }

   public static boolean matches(String string, Object object) {
      return !(object instanceof MovementId) ? false : Intrinsics.areEqual(string, ((MovementId)object).getText_16());
   }

   @Override
   public boolean equals(Object object) {
      return matches(this.text, object);
   }

   @NotNull
   public static String formatText(@NotNull String string) {
      Intrinsics.checkNotNullParameter(string, "");
      return string;
   }

   public static final boolean matches(String string, String string2) {
      return Intrinsics.areEqual(string, string2);
   }

   static {
      MovementId[] movementIdArr = new MovementId[]{compute(TEXT_9), compute(TEXT_10), compute(TEXT_11), compute(TEXT_12)};
      SET = SetsKt.setOf(movementIdArr);
   }

   public static final class Companion {
      public Companion() {
      }

      @NotNull
      public final String getTextEx() {
         return MovementId.TEXT;
      }

      @NotNull
      public final String getText_11() {
         return MovementId.TEXTAlt;
      }

      @NotNull
      public final String getTextCore() {
         return MovementId.TEXTNext;
      }

      @NotNull
      public final String getText_14() {
         return MovementId.TEXTMain;
      }

      @NotNull
      public final String getText_10() {
         return MovementId.TEXTSub;
      }

      @NotNull
      public final String getTextNext() {
         return MovementId.TEXTExtra;
      }

      @NotNull
      public final String getText() {
         return MovementId.TEXTCore;
      }

      @NotNull
      public final String getTextMain() {
         return MovementId.TEXTAux;
      }

      @NotNull
      public final String getTextSub() {
         return MovementId.TEXT_8;
      }

      @NotNull
      public final String getTextExtra() {
         return MovementId.TEXT_9;
      }

      @NotNull
      public final String getTextAux() {
         return MovementId.TEXT_10;
      }

      @NotNull
      public final String getText_12() {
         return MovementId.TEXT_11;
      }

      @NotNull
      public final String getTextAlt() {
         return MovementId.TEXT_12;
      }

      @NotNull
      public final String getTextExt() {
         return MovementId.TEXT_13;
      }

      @NotNull
      public final String getText_13() {
         return MovementId.TEXT_14;
      }

      @NotNull
      public final Set<MovementId> getSet() {
         return MovementId.SET;
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
