package kuro.neo.pathing.execution;

import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.physics.PlayerPhysicsProfile;
import kuro.neo.pathing.world.streaming.WorldMutation;
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public sealed interface ExecutionDeviation
   permits ExecutionDeviation.BlockPosition,
   ExecutionDeviation.Flag,
   ExecutionDeviation.IntegerValue,
   ExecutionDeviation.PhysicsProfile,
   ExecutionDeviation.Position,
   ExecutionDeviation.Protocol,
   ExecutionDeviation.Rotation,
   ExecutionDeviation.SupportingBlock,
   ExecutionDeviation.Velocity,
   ExecutionDeviation.WorldChanged {
   final class BlockPosition implements ExecutionDeviation {
      @NotNull
      public final String text;
      @NotNull
      public final BlockPos blockPos;
      @NotNull
      public final BlockPos blockPosAlt;

      public BlockPosition(@NotNull String string, @NotNull BlockPos blockPos, @NotNull BlockPos blockPos2) {
         super();
         Intrinsics.checkNotNullParameter(string, "");
         Intrinsics.checkNotNullParameter(blockPos, "");
         Intrinsics.checkNotNullParameter(blockPos2, "");
         this.text = string;
         this.blockPos = blockPos;
         this.blockPosAlt = blockPos2;
      }

      @NotNull
      public final String getTextAlt() {
         return this.text;
      }

      @NotNull
      public final BlockPos getBlockPosAlt() {
         return this.blockPos;
      }

      @NotNull
      public final BlockPos getBlockPosMain() {
         return this.blockPosAlt;
      }

      @NotNull
      public final String getText() {
         return this.text;
      }

      @NotNull
      public final BlockPos getBlockPosNext() {
         return this.blockPos;
      }

      @NotNull
      public final BlockPos getBlockPos() {
         return this.blockPosAlt;
      }

      @NotNull
      public final ExecutionDeviation.BlockPosition compute(@NotNull String string, @NotNull BlockPos blockPos, @NotNull BlockPos blockPos2) {
         Intrinsics.checkNotNullParameter(string, "");
         Intrinsics.checkNotNullParameter(blockPos, "");
         Intrinsics.checkNotNullParameter(blockPos2, "");
         return new ExecutionDeviation.BlockPosition(string, blockPos, blockPos2);
      }

      public static ExecutionDeviation.BlockPosition compute(
         ExecutionDeviation.BlockPosition arg, String string, BlockPos blockPos, BlockPos blockPos2, int i, Object object
      ) {
         if ((i & 1) != 0) {
            string = arg.text;
         }

         if ((i & 2) != 0) {
            blockPos = arg.blockPos;
         }

         if ((i & 4) != 0) {
            blockPos2 = arg.blockPosAlt;
         }

         return arg.compute(string, blockPos, blockPos2);
      }

      @NotNull
      @Override
      public String toString() {
         return "BlockPosition(name=" + this.text + ", expected=" + this.blockPos + ", actual=" + this.blockPosAlt + ")";
      }

      @Override
      public int hashCode() {
         int num = this.text.hashCode();
         num = num * 31 + this.blockPos.hashCode();
         return num * 31 + this.blockPosAlt.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else if (!(object instanceof ExecutionDeviation.BlockPosition blockPosition)) {
            return false;
         } else if (!Intrinsics.areEqual(this.text, blockPosition.text)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.blockPos, blockPosition.blockPos) ? false : Intrinsics.areEqual(this.blockPosAlt, blockPosition.blockPosAlt);
         }
      }
   }

   final class Flag implements ExecutionDeviation {
      @NotNull
      public final String text;
      public final boolean flag;
      public final boolean flagAlt;

      public Flag(@NotNull String string, boolean bl, boolean bl2) {
         super();
         Intrinsics.checkNotNullParameter(string, "");
         this.text = string;
         this.flag = bl;
         this.flagAlt = bl2;
      }

      @NotNull
      public final String getText() {
         return this.text;
      }

      public final boolean checkAlt() {
         return this.flag;
      }

      public final boolean checkNext() {
         return this.flagAlt;
      }

      @NotNull
      public final String getTextAlt() {
         return this.text;
      }

      public final boolean check() {
         return this.flag;
      }

      public final boolean checkMain() {
         return this.flagAlt;
      }

      @NotNull
      public final ExecutionDeviation.Flag compute(@NotNull String string, boolean bl, boolean bl2) {
         Intrinsics.checkNotNullParameter(string, "");
         return new ExecutionDeviation.Flag(string, bl, bl2);
      }

      public static ExecutionDeviation.Flag compute(ExecutionDeviation.Flag arg, String string, boolean bl, boolean bl2, int i, Object object) {
         if ((i & 1) != 0) {
            string = arg.text;
         }

         if ((i & 2) != 0) {
            bl = arg.flag;
         }

         if ((i & 4) != 0) {
            bl2 = arg.flagAlt;
         }

         return arg.compute(string, bl, bl2);
      }

      @NotNull
      @Override
      public String toString() {
         return "Flag(name=" + this.text + ", expected=" + this.flag + ", actual=" + this.flagAlt + ")";
      }

      @Override
      public int hashCode() {
         int num = this.text.hashCode();
         num = num * 31 + Boolean.hashCode(this.flag);
         return num * 31 + Boolean.hashCode(this.flagAlt);
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else if (!(object instanceof ExecutionDeviation.Flag flag2)) {
            return false;
         } else if (!Intrinsics.areEqual(this.text, flag2.text)) {
            return false;
         } else {
            return this.flag != flag2.flag ? false : this.flagAlt == flag2.flagAlt;
         }
      }
   }

   final class IntegerValue implements ExecutionDeviation {
      @NotNull
      public final String text;
      public final int count;
      public final int countAlt;

      public IntegerValue(@NotNull String string, int i, int j) {
         super();
         Intrinsics.checkNotNullParameter(string, "");
         this.text = string;
         this.count = i;
         this.countAlt = j;
      }

      @NotNull
      public final String getText() {
         return this.text;
      }

      public final int getInt() {
         return this.count;
      }

      public final int getIntNext() {
         return this.countAlt;
      }

      @NotNull
      public final String getTextAlt() {
         return this.text;
      }

      public final int getIntAlt() {
         return this.count;
      }

      public final int getIntMain() {
         return this.countAlt;
      }

      @NotNull
      public final ExecutionDeviation.IntegerValue compute(@NotNull String string, int i, int j) {
         Intrinsics.checkNotNullParameter(string, "");
         return new ExecutionDeviation.IntegerValue(string, i, j);
      }

      public static ExecutionDeviation.IntegerValue compute(ExecutionDeviation.IntegerValue arg, String string, int i, int j, int k, Object object) {
         if ((k & 1) != 0) {
            string = arg.text;
         }

         if ((k & 2) != 0) {
            i = arg.count;
         }

         if ((k & 4) != 0) {
            j = arg.countAlt;
         }

         return arg.compute(string, i, j);
      }

      @NotNull
      @Override
      public String toString() {
         return "IntegerValue(name=" + this.text + ", expected=" + this.count + ", actual=" + this.countAlt + ")";
      }

      @Override
      public int hashCode() {
         int num = this.text.hashCode();
         num = num * 31 + Integer.hashCode(this.count);
         return num * 31 + Integer.hashCode(this.countAlt);
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else if (!(object instanceof ExecutionDeviation.IntegerValue integerValue)) {
            return false;
         } else if (!Intrinsics.areEqual(this.text, integerValue.text)) {
            return false;
         } else {
            return this.count != integerValue.count ? false : this.countAlt == integerValue.countAlt;
         }
      }
   }

   final class PhysicsProfile implements ExecutionDeviation {
      @NotNull
      public final PlayerPhysicsProfile ref;
      @NotNull
      public final PlayerPhysicsProfile refAlt;

      public PhysicsProfile(@NotNull PlayerPhysicsProfile arg, @NotNull PlayerPhysicsProfile arg2) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(arg2, "");
         this.ref = arg;
         this.refAlt = arg2;
      }

      @NotNull
      public final PlayerPhysicsProfile getMain() {
         return this.ref;
      }

      @NotNull
      public final PlayerPhysicsProfile getNext() {
         return this.refAlt;
      }

      @NotNull
      public final PlayerPhysicsProfile get() {
         return this.ref;
      }

      @NotNull
      public final PlayerPhysicsProfile getAlt() {
         return this.refAlt;
      }

      @NotNull
      public final ExecutionDeviation.PhysicsProfile compute(@NotNull PlayerPhysicsProfile arg, @NotNull PlayerPhysicsProfile arg2) {
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(arg2, "");
         return new ExecutionDeviation.PhysicsProfile(arg, arg2);
      }

      public static ExecutionDeviation.PhysicsProfile compute(
         ExecutionDeviation.PhysicsProfile arg, PlayerPhysicsProfile arg2, PlayerPhysicsProfile arg3, int i, Object object
      ) {
         if ((i & 1) != 0) {
            arg2 = arg.ref;
         }

         if ((i & 2) != 0) {
            arg3 = arg.refAlt;
         }

         return arg.compute(arg2, arg3);
      }

      @NotNull
      @Override
      public String toString() {
         return "PhysicsProfile(expected=" + this.ref + ", actual=" + this.refAlt + ")";
      }

      @Override
      public int hashCode() {
         int num = this.ref.hashCode();
         return num * 31 + this.refAlt.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else if (!(object instanceof ExecutionDeviation.PhysicsProfile physicsProfile)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.ref, physicsProfile.ref) ? false : Intrinsics.areEqual(this.refAlt, physicsProfile.refAlt);
         }
      }
   }

   final class Position implements ExecutionDeviation {
      @NotNull
      public final String text;
      public final double value;
      public final double valueAlt;

      public Position(@NotNull String string, double d, double e) {
         super();
         Intrinsics.checkNotNullParameter(string, "");
         this.text = string;
         this.value = d;
         this.valueAlt = e;
      }

      @NotNull
      public final String getText() {
         return this.text;
      }

      public final double getDoubleNext() {
         return this.value;
      }

      public final double getDoubleMain() {
         return this.valueAlt;
      }

      @NotNull
      public final String getTextAlt() {
         return this.text;
      }

      public final double getDoubleAlt() {
         return this.value;
      }

      public final double getDouble() {
         return this.valueAlt;
      }

      @NotNull
      public final ExecutionDeviation.Position compute(@NotNull String string, double d, double e) {
         Intrinsics.checkNotNullParameter(string, "");
         return new ExecutionDeviation.Position(string, d, e);
      }

      public static ExecutionDeviation.Position compute(ExecutionDeviation.Position arg, String string, double d, double e, int i, Object object) {
         if ((i & 1) != 0) {
            string = arg.text;
         }

         if ((i & 2) != 0) {
            d = arg.value;
         }

         if ((i & 4) != 0) {
            e = arg.valueAlt;
         }

         return arg.compute(string, d, e);
      }

      @NotNull
      @Override
      public String toString() {
         return "Position(axis=" + this.text + ", expected=" + this.value + ", actual=" + this.valueAlt + ")";
      }

      @Override
      public int hashCode() {
         int num = this.text.hashCode();
         num = num * 31 + Double.hashCode(this.value);
         return num * 31 + Double.hashCode(this.valueAlt);
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else if (!(object instanceof ExecutionDeviation.Position position)) {
            return false;
         } else if (!Intrinsics.areEqual(this.text, position.text)) {
            return false;
         } else {
            return Double.compare(this.value, position.value) != 0 ? false : Double.compare(this.valueAlt, position.valueAlt) == 0;
         }
      }
   }

   final class Protocol implements ExecutionDeviation {
      @NotNull
      public final String text;

      public Protocol(@NotNull String string) {
         super();
         Intrinsics.checkNotNullParameter(string, "");
         this.text = string;
      }

      @NotNull
      public final String getTextAlt() {
         return this.text;
      }

      @NotNull
      public final String getText() {
         return this.text;
      }

      @NotNull
      public final ExecutionDeviation.Protocol compute(@NotNull String string) {
         Intrinsics.checkNotNullParameter(string, "");
         return new ExecutionDeviation.Protocol(string);
      }

      public static ExecutionDeviation.Protocol compute(ExecutionDeviation.Protocol arg, String string, int i, Object object) {
         if ((i & 1) != 0) {
            string = arg.text;
         }

         return arg.compute(string);
      }

      @NotNull
      @Override
      public String toString() {
         return "Protocol(message=" + this.text + ")";
      }

      @Override
      public int hashCode() {
         return this.text.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else {
            return !(object instanceof ExecutionDeviation.Protocol protocol) ? false : Intrinsics.areEqual(this.text, protocol.text);
         }
      }
   }

   final class Rotation implements ExecutionDeviation {
      @NotNull
      public final String text;
      public final double value;
      public final double valueAlt;

      public Rotation(@NotNull String string, double d, double e) {
         super();
         Intrinsics.checkNotNullParameter(string, "");
         this.text = string;
         this.value = d;
         this.valueAlt = e;
      }

      @NotNull
      public final String getTextAlt() {
         return this.text;
      }

      public final double getDouble() {
         return this.value;
      }

      public final double getDoubleNext() {
         return this.valueAlt;
      }

      @NotNull
      public final String getText() {
         return this.text;
      }

      public final double getDoubleMain() {
         return this.value;
      }

      public final double getDoubleAlt() {
         return this.valueAlt;
      }

      @NotNull
      public final ExecutionDeviation.Rotation compute(@NotNull String string, double d, double e) {
         Intrinsics.checkNotNullParameter(string, "");
         return new ExecutionDeviation.Rotation(string, d, e);
      }

      public static ExecutionDeviation.Rotation compute(ExecutionDeviation.Rotation arg, String string, double d, double e, int i, Object object) {
         if ((i & 1) != 0) {
            string = arg.text;
         }

         if ((i & 2) != 0) {
            d = arg.value;
         }

         if ((i & 4) != 0) {
            e = arg.valueAlt;
         }

         return arg.compute(string, d, e);
      }

      @NotNull
      @Override
      public String toString() {
         return "Rotation(component=" + this.text + ", expected=" + this.value + ", actual=" + this.valueAlt + ")";
      }

      @Override
      public int hashCode() {
         int num = this.text.hashCode();
         num = num * 31 + Double.hashCode(this.value);
         return num * 31 + Double.hashCode(this.valueAlt);
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else if (!(object instanceof ExecutionDeviation.Rotation rot)) {
            return false;
         } else if (!Intrinsics.areEqual(this.text, rot.text)) {
            return false;
         } else {
            return Double.compare(this.value, rot.value) != 0 ? false : Double.compare(this.valueAlt, rot.valueAlt) == 0;
         }
      }
   }

   final class SupportingBlock implements ExecutionDeviation {
      @Nullable
      public final BlockPos blockPos;
      @Nullable
      public final BlockPos blockPosAlt;

      public SupportingBlock(@Nullable BlockPos blockPos, @Nullable BlockPos blockPos2) {
         this.blockPos = blockPos;
         this.blockPosAlt = blockPos2;
      }

      @Nullable
      public final BlockPos getBlockPosNext() {
         return this.blockPos;
      }

      @Nullable
      public final BlockPos getBlockPosAlt() {
         return this.blockPosAlt;
      }

      @Nullable
      public final BlockPos getBlockPos() {
         return this.blockPos;
      }

      @Nullable
      public final BlockPos getBlockPosMain() {
         return this.blockPosAlt;
      }

      @NotNull
      public final ExecutionDeviation.SupportingBlock compute(@Nullable BlockPos blockPos, @Nullable BlockPos blockPos2) {
         return new ExecutionDeviation.SupportingBlock(blockPos, blockPos2);
      }

      public static ExecutionDeviation.SupportingBlock compute(
         ExecutionDeviation.SupportingBlock arg, BlockPos blockPos, BlockPos blockPos2, int i, Object object
      ) {
         if ((i & 1) != 0) {
            blockPos = arg.blockPos;
         }

         if ((i & 2) != 0) {
            blockPos2 = arg.blockPosAlt;
         }

         return arg.compute(blockPos, blockPos2);
      }

      @NotNull
      @Override
      public String toString() {
         return "SupportingBlock(expected=" + this.blockPos + ", actual=" + this.blockPosAlt + ")";
      }

      @Override
      public int hashCode() {
         int num = this.blockPos == null ? 0 : this.blockPos.hashCode();
         return num * 31 + (this.blockPosAlt == null ? 0 : this.blockPosAlt.hashCode());
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else if (!(object instanceof ExecutionDeviation.SupportingBlock supportingBlock)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.blockPos, supportingBlock.blockPos) ? false : Intrinsics.areEqual(this.blockPosAlt, supportingBlock.blockPosAlt);
         }
      }
   }

   final class Velocity implements ExecutionDeviation {
      @NotNull
      public final String text;
      public final double value;
      public final double valueAlt;

      public Velocity(@NotNull String string, double d, double e) {
         super();
         Intrinsics.checkNotNullParameter(string, "");
         this.text = string;
         this.value = d;
         this.valueAlt = e;
      }

      @NotNull
      public final String getText() {
         return this.text;
      }

      public final double getDoubleNext() {
         return this.value;
      }

      public final double getDouble() {
         return this.valueAlt;
      }

      @NotNull
      public final String getTextAlt() {
         return this.text;
      }

      public final double getDoubleMain() {
         return this.value;
      }

      public final double getDoubleAlt() {
         return this.valueAlt;
      }

      @NotNull
      public final ExecutionDeviation.Velocity compute(@NotNull String string, double d, double e) {
         Intrinsics.checkNotNullParameter(string, "");
         return new ExecutionDeviation.Velocity(string, d, e);
      }

      public static ExecutionDeviation.Velocity compute(ExecutionDeviation.Velocity arg, String string, double d, double e, int i, Object object) {
         if ((i & 1) != 0) {
            string = arg.text;
         }

         if ((i & 2) != 0) {
            d = arg.value;
         }

         if ((i & 4) != 0) {
            e = arg.valueAlt;
         }

         return arg.compute(string, d, e);
      }

      @NotNull
      @Override
      public String toString() {
         return "Velocity(axis=" + this.text + ", expected=" + this.value + ", actual=" + this.valueAlt + ")";
      }

      @Override
      public int hashCode() {
         int num = this.text.hashCode();
         num = num * 31 + Double.hashCode(this.value);
         return num * 31 + Double.hashCode(this.valueAlt);
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else if (!(object instanceof ExecutionDeviation.Velocity velocity)) {
            return false;
         } else if (!Intrinsics.areEqual(this.text, velocity.text)) {
            return false;
         } else {
            return Double.compare(this.value, velocity.value) != 0 ? false : Double.compare(this.valueAlt, velocity.valueAlt) == 0;
         }
      }
   }

   final class WorldChanged implements ExecutionDeviation {
      public final long longVal;
      @NotNull
      public final WorldMutation ref;

      public WorldChanged(long l, @NotNull WorldMutation arg) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         this.longVal = l;
         this.ref = arg;
      }

      public final long getLong() {
         return this.longVal;
      }

      @NotNull
      public final WorldMutation get() {
         return this.ref;
      }

      public final long getLongAlt() {
         return this.longVal;
      }

      @NotNull
      public final WorldMutation getAlt() {
         return this.ref;
      }

      @NotNull
      public final ExecutionDeviation.WorldChanged compute(long l, @NotNull WorldMutation arg) {
         Intrinsics.checkNotNullParameter(arg, "");
         return new ExecutionDeviation.WorldChanged(l, arg);
      }

      public static ExecutionDeviation.WorldChanged compute(ExecutionDeviation.WorldChanged arg, long l, WorldMutation arg2, int i, Object object) {
         if ((i & 1) != 0) {
            l = arg.longVal;
         }

         if ((i & 2) != 0) {
            arg2 = arg.ref;
         }

         return arg.compute(l, arg2);
      }

      @NotNull
      @Override
      public String toString() {
         return "WorldChanged(snapshotRevision=" + this.longVal + ", mutation=" + this.ref + ")";
      }

      @Override
      public int hashCode() {
         int num = Long.hashCode(this.longVal);
         return num * 31 + this.ref.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else if (!(object instanceof ExecutionDeviation.WorldChanged worldChanged)) {
            return false;
         } else {
            return this.longVal != worldChanged.longVal ? false : Intrinsics.areEqual(this.ref, worldChanged.ref);
         }
      }
   }
}
