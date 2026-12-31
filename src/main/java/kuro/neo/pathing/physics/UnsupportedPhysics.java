package kuro.neo.pathing.physics;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class UnsupportedPhysics {
   @NotNull
   public final UnsupportedPhysicsKind ref;
   @Nullable
   public final String text;

   public UnsupportedPhysics(@NotNull UnsupportedPhysicsKind arg, @Nullable String string) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      this.ref = arg;
      this.text = string;
   }

   public UnsupportedPhysics(UnsupportedPhysicsKind arg, String string, int i, DefaultConstructorMarker defaultConstructorMarker) {
      this(arg, ((i & 2) != 0 ? null : string));
   }

   @NotNull
   public final UnsupportedPhysicsKind getAlt() {
      return this.ref;
   }

   @Nullable
   public final String getTextAlt() {
      return this.text;
   }

   @NotNull
   public final UnsupportedPhysicsKind get() {
      return this.ref;
   }

   @Nullable
   public final String getText() {
      return this.text;
   }

   @NotNull
   public final UnsupportedPhysics compute(@NotNull UnsupportedPhysicsKind arg, @Nullable String string) {
      Intrinsics.checkNotNullParameter(arg, "");
      return new UnsupportedPhysics(arg, string);
   }

   public static UnsupportedPhysics compute(UnsupportedPhysics arg, UnsupportedPhysicsKind arg2, String string, int i, Object object) {
      if ((i & 1) != 0) {
         arg2 = arg.ref;
      }

      if ((i & 2) != 0) {
         string = arg.text;
      }

      return arg.compute(arg2, string);
   }

   @NotNull
   @Override
   public String toString() {
      return "UnsupportedPhysics(kind=" + this.ref + ", blockId=" + this.text + ")";
   }

   @Override
   public int hashCode() {
      int num = this.ref.hashCode();
      return num * 31 + (this.text == null ? 0 : this.text.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object object) {
      if (this == object) {
         return true;
      } else if (!(object instanceof UnsupportedPhysics unsupportedPhysics)) {
         return false;
      } else {
         return this.ref != unsupportedPhysics.ref ? false : Intrinsics.areEqual(this.text, unsupportedPhysics.text);
      }
   }
}
