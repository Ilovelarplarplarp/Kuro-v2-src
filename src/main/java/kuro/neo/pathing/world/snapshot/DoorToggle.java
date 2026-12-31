package kuro.neo.pathing.world.snapshot;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class DoorToggle {
   @NotNull
   public final SnapshotBlockPhysics vc;
   @NotNull
   public final SnapshotBlockPhysics vd;
   public final int ve;
   public final boolean vf;
   @NotNull
   public final Lazy vg;

   public DoorToggle(@NotNull SnapshotBlockPhysics arg, @NotNull SnapshotBlockPhysics arg2, int i, boolean bl) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      this.vc = arg;
      this.vd = arg2;
      this.ve = i;
      this.vf = bl;
      this.vg = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> compute(this));
   }

   @NotNull
   public final SnapshotBlockPhysics getMain() {
      return this.vc;
   }

   @NotNull
   public final SnapshotBlockPhysics getSub() {
      return this.vd;
   }

   public final int getIntAlt() {
      return this.ve;
   }

   public final boolean check() {
      return this.vf;
   }

   @NotNull
   public final SnapshotBlockPhysics compute(boolean bl) {
      return SnapshotBlockPhysics.compute(
         bl ? this.vd : this.vc,
         null,
         0.0,
         0.0,
         0.0,
         null,
         null,
         false,
         0.0,
         false,
         null,
         false,
         null,
         false,
         false,
         null,
         compute(this, null, null, 0, bl, 7, null),
         32767,
         null
      );
   }

   @NotNull
   public final SnapshotBlockPhysics getNext() {
      Lazy lazy2 = this.vg;
      return (SnapshotBlockPhysics)lazy2.getValue();
   }

   @NotNull
   public final SnapshotBlockPhysics getExtra() {
      return this.vf ? this.vd : this.vc;
   }

   @NotNull
   public final SnapshotBlockPhysics get() {
      return this.vc;
   }

   @NotNull
   public final SnapshotBlockPhysics getAlt() {
      return this.vd;
   }

   public final int getInt() {
      return this.ve;
   }

   public final boolean checkAlt() {
      return this.vf;
   }

   @NotNull
   public final DoorToggle compute(@NotNull SnapshotBlockPhysics arg, @NotNull SnapshotBlockPhysics arg2, int i, boolean bl) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      return new DoorToggle(arg, arg2, i, bl);
   }

   public static DoorToggle compute(DoorToggle arg, SnapshotBlockPhysics arg2, SnapshotBlockPhysics arg3, int i, boolean bl, int j, Object object) {
      if ((j & 1) != 0) {
         arg2 = arg.vc;
      }

      if ((j & 2) != 0) {
         arg3 = arg.vd;
      }

      if ((j & 4) != 0) {
         i = arg.ve;
      }

      if ((j & 8) != 0) {
         bl = arg.vf;
      }

      return arg.compute(arg2, arg3, i, bl);
   }

   @NotNull
   @Override
   public String toString() {
      return "DoorToggle(closed=" + this.vc + ", opened=" + this.vd + ", pairedY=" + this.ve + ", open=" + this.vf + ")";
   }

   @Override
   public int hashCode() {
      int num = this.vc.hashCode();
      num = num * 31 + this.vd.hashCode();
      num = num * 31 + Integer.hashCode(this.ve);
      return num * 31 + Boolean.hashCode(this.vf);
   }

   @Override
   public boolean equals(@Nullable Object object) {
      if (this == object) {
         return true;
      } else if (!(object instanceof DoorToggle doorToggle)) {
         return false;
      } else if (!Intrinsics.areEqual(this.vc, doorToggle.vc)) {
         return false;
      } else if (!Intrinsics.areEqual(this.vd, doorToggle.vd)) {
         return false;
      } else {
         return this.ve != doorToggle.ve ? false : this.vf == doorToggle.vf;
      }
   }

   public static final SnapshotBlockPhysics compute(DoorToggle arg) {
      return arg.compute(!arg.vf);
   }
}
