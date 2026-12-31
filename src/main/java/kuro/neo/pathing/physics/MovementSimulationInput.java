package kuro.neo.pathing.physics;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.lambda.interaction.managers.rotating.Rotation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MovementSimulationInput {
   public final double value;
   public final double valueAlt;
   public final boolean flag;
   public final boolean flagAlt;
   public final boolean flagNext;
   public final boolean flagMain;
   @Nullable
   public final Rotation ref;
   @Nullable
   public final BlockUse refAlt;
   @Nullable
   public final Rotation refNext;

   public MovementSimulationInput(
      double d, double e, boolean bl, boolean bl2, boolean bl3, boolean bl4, @Nullable Rotation arg, @Nullable BlockUse arg2, @Nullable Rotation arg3
   ) {
      this.value = d;
      this.valueAlt = e;
      this.flag = bl;
      this.flagAlt = bl2;
      this.flagNext = bl3;
      this.flagMain = bl4;
      this.ref = arg;
      this.refAlt = arg2;
      this.refNext = arg3;
   }

   public MovementSimulationInput(
      double d,
      double e,
      boolean bl,
      boolean bl2,
      boolean bl3,
      boolean bl4,
      Rotation arg,
      BlockUse arg2,
      Rotation arg3,
      int i,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(((i & 1) != 0 ? 0.0 : d), ((i & 2) != 0 ? 0.0 : e), ((i & 4) != 0 ? false : bl), ((i & 8) != 0 ? false : bl2), ((i & 16) != 0 ? false : bl3), ((i & 32) != 0 ? false : bl4), ((i & 64) != 0 ? null : arg), ((i & 128) != 0 ? null : arg2), ((i & 256) != 0 ? null : arg3));
   }

   public final double getDoubleAlt() {
      return this.value;
   }

   public final double getDoubleNext() {
      return this.valueAlt;
   }

   public final boolean checkCore() {
      return this.flag;
   }

   public final boolean checkMain() {
      return this.flagAlt;
   }

   public final boolean checkSub() {
      return this.flagNext;
   }

   public final boolean checkAlt() {
      return this.flagMain;
   }

   @Nullable
   public final Rotation get() {
      return this.ref;
   }

   @Nullable
   public final BlockUse getExtra() {
      return this.refAlt;
   }

   @Nullable
   public final Rotation getAlt() {
      return this.refNext;
   }

   @NotNull
   @Override
   public String toString() {
      double dVal = this.value;
      double dVal2 = this.valueAlt;
      boolean flag2 = this.flag;
      boolean flag3 = this.flagAlt;
      boolean flag4 = this.flagNext;
      boolean flag5 = this.flagMain;
      Rotation rot = this.ref;
      if (this.refAlt != null) {
         BlockUse blockUse = this.refAlt;
         Rotation rot2 = this.ref;
         boolean flag6 = this.flagMain;
         boolean flag7 = this.flagNext;
         boolean flag8 = this.flagAlt;
         boolean flag9 = this.flag;
         double dVal3 = this.valueAlt;
         double dVal4 = this.value;
         boolean flag10 = false;
         String str = ", use=" + blockUse;
         dVal = dVal4;
         dVal2 = dVal3;
         flag2 = flag9;
         flag3 = flag8;
         flag4 = flag7;
         flag5 = flag6;
         rot = rot2;
         if (str != null) {
            return "MovementSimulationInput(forward="
               + dVal4
               + ", strafe="
               + dVal3
               + ", jump="
               + flag9
               + ", sneak="
               + flag8
               + ", sprint="
               + flag7
               + ", useItemSlowdown="
               + flag6
               + ", rotation="
               + rot2
               + str
               + ")";
         }
      }

      return "MovementSimulationInput(forward="
         + dVal
         + ", strafe="
         + dVal2
         + ", jump="
         + flag2
         + ", sneak="
         + flag3
         + ", sprint="
         + flag4
         + ", useItemSlowdown="
         + flag5
         + ", rotation="
         + rot
         + ""
         + ")";
   }

   public final double getDoubleMain() {
      return this.value;
   }

   public final double getDouble() {
      return this.valueAlt;
   }

   public final boolean checkAux() {
      return this.flag;
   }

   public final boolean checkExtra() {
      return this.flagAlt;
   }

   public final boolean checkNext() {
      return this.flagNext;
   }

   public final boolean check() {
      return this.flagMain;
   }

   @Nullable
   public final Rotation getNext() {
      return this.ref;
   }

   @Nullable
   public final BlockUse getSub() {
      return this.refAlt;
   }

   @Nullable
   public final Rotation getMain() {
      return this.refNext;
   }

   @NotNull
   public final MovementSimulationInput compute(
      double d, double e, boolean bl, boolean bl2, boolean bl3, boolean bl4, @Nullable Rotation arg, @Nullable BlockUse arg2, @Nullable Rotation arg3
   ) {
      return new MovementSimulationInput(d, e, bl, bl2, bl3, bl4, arg, arg2, arg3);
   }

   public static MovementSimulationInput compute(
      MovementSimulationInput arg,
      double d,
      double e,
      boolean bl,
      boolean bl2,
      boolean bl3,
      boolean bl4,
      Rotation arg2,
      BlockUse arg3,
      Rotation arg4,
      int i,
      Object object
   ) {
      if ((i & 1) != 0) {
         d = arg.value;
      }

      if ((i & 2) != 0) {
         e = arg.valueAlt;
      }

      if ((i & 4) != 0) {
         bl = arg.flag;
      }

      if ((i & 8) != 0) {
         bl2 = arg.flagAlt;
      }

      if ((i & 16) != 0) {
         bl3 = arg.flagNext;
      }

      if ((i & 32) != 0) {
         bl4 = arg.flagMain;
      }

      if ((i & 64) != 0) {
         arg2 = arg.ref;
      }

      if ((i & 128) != 0) {
         arg3 = arg.refAlt;
      }

      if ((i & 256) != 0) {
         arg4 = arg.refNext;
      }

      return arg.compute(d, e, bl, bl2, bl3, bl4, arg2, arg3, arg4);
   }

   @Override
   public int hashCode() {
      int num = Double.hashCode(this.value);
      num = num * 31 + Double.hashCode(this.valueAlt);
      num = num * 31 + Boolean.hashCode(this.flag);
      num = num * 31 + Boolean.hashCode(this.flagAlt);
      num = num * 31 + Boolean.hashCode(this.flagNext);
      num = num * 31 + Boolean.hashCode(this.flagMain);
      num = num * 31 + (this.ref == null ? 0 : this.ref.hashCode());
      num = num * 31 + (this.refAlt == null ? 0 : this.refAlt.hashCode());
      return num * 31 + (this.refNext == null ? 0 : this.refNext.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object object) {
      if (this == object) {
         return true;
      } else if (!(object instanceof MovementSimulationInput movementSimulationInput)) {
         return false;
      } else if (Double.compare(this.value, movementSimulationInput.value) != 0) {
         return false;
      } else if (Double.compare(this.valueAlt, movementSimulationInput.valueAlt) != 0) {
         return false;
      } else if (this.flag != movementSimulationInput.flag) {
         return false;
      } else if (this.flagAlt != movementSimulationInput.flagAlt) {
         return false;
      } else if (this.flagNext != movementSimulationInput.flagNext) {
         return false;
      } else if (this.flagMain != movementSimulationInput.flagMain) {
         return false;
      } else if (!Intrinsics.areEqual(this.ref, movementSimulationInput.ref)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.refAlt, movementSimulationInput.refAlt) ? false : Intrinsics.areEqual(this.refNext, movementSimulationInput.refNext);
      }
   }

   public MovementSimulationInput() {
      this(0.0, 0.0, false, false, false, false, null, null, null, 511, null);
   }
}
