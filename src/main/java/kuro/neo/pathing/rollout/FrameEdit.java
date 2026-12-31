package kuro.neo.pathing.rollout;

import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.world.snapshot.CellEdit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class FrameEdit {
   public final int count;
   @NotNull
   public final CellEdit ref;

   public FrameEdit(int i, @NotNull CellEdit arg) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      this.count = i;
      this.ref = arg;
   }

   public final int getInt() {
      return this.count;
   }

   @NotNull
   public final CellEdit getAlt() {
      return this.ref;
   }

   public final int getIntAlt() {
      return this.count;
   }

   @NotNull
   public final CellEdit get() {
      return this.ref;
   }

   @NotNull
   public final FrameEdit compute(int i, @NotNull CellEdit arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return new FrameEdit(i, arg);
   }

   public static FrameEdit compute(FrameEdit arg, int i, CellEdit arg2, int j, Object object) {
      if ((j & 1) != 0) {
         i = arg.count;
      }

      if ((j & 2) != 0) {
         arg2 = arg.ref;
      }

      return arg.compute(i, arg2);
   }

   @NotNull
   @Override
   public String toString() {
      return "FrameEdit(frame=" + this.count + ", cell=" + this.ref + ")";
   }

   @Override
   public int hashCode() {
      int num = Integer.hashCode(this.count);
      return num * 31 + this.ref.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object object) {
      if (this == object) {
         return true;
      } else if (!(object instanceof FrameEdit frameEdit)) {
         return false;
      } else {
         return this.count != frameEdit.count ? false : Intrinsics.areEqual(this.ref, frameEdit.ref);
      }
   }
}
