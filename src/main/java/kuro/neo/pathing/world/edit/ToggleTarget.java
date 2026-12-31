package kuro.neo.pathing.world.edit;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ToggleTarget {
   @NotNull
   public final BlockPos ur;
   public final boolean us;
   public final int ut;
   public final int uu;

   public ToggleTarget(@NotNull BlockPos blockPos, boolean bl, int i, int j) {
      super();
      Intrinsics.checkNotNullParameter(blockPos, "");
      this.ur = blockPos;
      this.us = bl;
      this.ut = i;
      this.uu = j;
   }

   public ToggleTarget(BlockPos blockPos, boolean bl, int i, int j, int k, DefaultConstructorMarker defaultConstructorMarker) {
      this(blockPos, bl, i, ((k & 8) != 0 ? 0 : j));
   }

   @NotNull
   public final BlockPos getBlockPos() {
      return this.ur;
   }

   public final boolean check() {
      return this.us;
   }

   public final int getIntNext() {
      return this.ut;
   }

   public final int getInt() {
      return this.uu;
   }

   @NotNull
   public final BlockPos getBlockPosAlt() {
      return this.ur;
   }

   public final boolean checkAlt() {
      return this.us;
   }

   public final int getIntMain() {
      return this.ut;
   }

   public final int getIntAlt() {
      return this.uu;
   }

   @NotNull
   public final ToggleTarget compute(@NotNull BlockPos blockPos, boolean bl, int i, int j) {
      Intrinsics.checkNotNullParameter(blockPos, "");
      return new ToggleTarget(blockPos, bl, i, j);
   }

   public static ToggleTarget compute(ToggleTarget arg, BlockPos blockPos, boolean bl, int i, int j, int k, Object object) {
      if ((k & 1) != 0) {
         blockPos = arg.ur;
      }

      if ((k & 2) != 0) {
         bl = arg.us;
      }

      if ((k & 4) != 0) {
         i = arg.ut;
      }

      if ((k & 8) != 0) {
         j = arg.uu;
      }

      return arg.compute(blockPos, bl, i, j);
   }

   @NotNull
   @Override
   public String toString() {
      return "ToggleTarget(pos=" + this.ur + ", open=" + this.us + ", segment=" + this.ut + ", after=" + this.uu + ")";
   }

   @Override
   public int hashCode() {
      int num = this.ur.hashCode();
      num = num * 31 + Boolean.hashCode(this.us);
      num = num * 31 + Integer.hashCode(this.ut);
      return num * 31 + Integer.hashCode(this.uu);
   }

   @Override
   public boolean equals(@Nullable Object object) {
      if (this == object) {
         return true;
      } else if (!(object instanceof ToggleTarget toggleTarget)) {
         return false;
      } else if (!Intrinsics.areEqual(this.ur, toggleTarget.ur)) {
         return false;
      } else if (this.us != toggleTarget.us) {
         return false;
      } else {
         return this.ut != toggleTarget.ut ? false : this.uu == toggleTarget.uu;
      }
   }
}
