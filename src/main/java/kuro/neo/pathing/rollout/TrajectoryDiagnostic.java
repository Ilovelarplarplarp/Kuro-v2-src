package kuro.neo.pathing.rollout;

import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.core.PathingSection;
import kuro.neo.pathing.core.Stance;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public sealed interface TrajectoryDiagnostic
   permits TrajectoryDiagnostic.Drowning,
   TrajectoryDiagnostic.FellBelowRoute,
   TrajectoryDiagnostic.HarmfulFall,
   TrajectoryDiagnostic.HeadBonk,
   TrajectoryDiagnostic.HorizontalCollision,
   TrajectoryDiagnostic.NoStop,
   TrajectoryDiagnostic.OutsideSnapshot,
   TrajectoryDiagnostic.RepeatedCoarseStance,
   TrajectoryDiagnostic.UnknownTerrain,
   TrajectoryDiagnostic.UnsupportedPhysics {
   int getIntNext();

   final class Drowning implements TrajectoryDiagnostic {
      public final int count;
      public final int countAlt;

      public Drowning(int i, int j) {
         this.count = i;
         this.countAlt = j;
      }

      @Override
      public int getIntNext() {
         return this.count;
      }

      public final int getIntMain() {
         return this.countAlt;
      }

      public final int getIntAlt() {
         return this.count;
      }

      public final int getInt() {
         return this.countAlt;
      }

      @NotNull
      public final TrajectoryDiagnostic.Drowning compute(int i, int j) {
         return new TrajectoryDiagnostic.Drowning(i, j);
      }

      public static TrajectoryDiagnostic.Drowning compute(TrajectoryDiagnostic.Drowning arg, int i, int j, int k, Object object) {
         if ((k & 1) != 0) {
            i = arg.count;
         }

         if ((k & 2) != 0) {
            j = arg.countAlt;
         }

         return arg.compute(i, j);
      }

      @NotNull
      @Override
      public String toString() {
         return "Drowning(frame=" + this.count + ", air=" + this.countAlt + ")";
      }

      @Override
      public int hashCode() {
         int num = Integer.hashCode(this.count);
         return num * 31 + Integer.hashCode(this.countAlt);
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else if (!(object instanceof TrajectoryDiagnostic.Drowning drowning)) {
            return false;
         } else {
            return this.count != drowning.count ? false : this.countAlt == drowning.countAlt;
         }
      }
   }

   final class FellBelowRoute implements TrajectoryDiagnostic {
      public final int count;
      public final double value;

      public FellBelowRoute(int i, double d) {
         this.count = i;
         this.value = d;
      }

      @Override
      public int getIntNext() {
         return this.count;
      }

      public final double getDoubleAlt() {
         return this.value;
      }

      public final int getInt() {
         return this.count;
      }

      public final double getDouble() {
         return this.value;
      }

      @NotNull
      public final TrajectoryDiagnostic.FellBelowRoute compute(int i, double d) {
         return new TrajectoryDiagnostic.FellBelowRoute(i, d);
      }

      public static TrajectoryDiagnostic.FellBelowRoute compute(TrajectoryDiagnostic.FellBelowRoute arg, int i, double d, int j, Object object) {
         if ((j & 1) != 0) {
            i = arg.count;
         }

         if ((j & 2) != 0) {
            d = arg.value;
         }

         return arg.compute(i, d);
      }

      @NotNull
      @Override
      public String toString() {
         return "FellBelowRoute(frame=" + this.count + ", depth=" + this.value + ")";
      }

      @Override
      public int hashCode() {
         int num = Integer.hashCode(this.count);
         return num * 31 + Double.hashCode(this.value);
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else if (!(object instanceof TrajectoryDiagnostic.FellBelowRoute fellBelowRoute)) {
            return false;
         } else {
            return this.count != fellBelowRoute.count ? false : Double.compare(this.value, fellBelowRoute.value) == 0;
         }
      }
   }

   final class HarmfulFall implements TrajectoryDiagnostic {
      public final int count;
      public final double value;

      public HarmfulFall(int i, double d) {
         this.count = i;
         this.value = d;
      }

      @Override
      public int getIntNext() {
         return this.count;
      }

      public final double getDoubleAlt() {
         return this.value;
      }

      public final int getInt() {
         return this.count;
      }

      public final double getDouble() {
         return this.value;
      }

      @NotNull
      public final TrajectoryDiagnostic.HarmfulFall compute(int i, double d) {
         return new TrajectoryDiagnostic.HarmfulFall(i, d);
      }

      public static TrajectoryDiagnostic.HarmfulFall compute(TrajectoryDiagnostic.HarmfulFall arg, int i, double d, int j, Object object) {
         if ((j & 1) != 0) {
            i = arg.count;
         }

         if ((j & 2) != 0) {
            d = arg.value;
         }

         return arg.compute(i, d);
      }

      @NotNull
      @Override
      public String toString() {
         return "HarmfulFall(frame=" + this.count + ", fallDistance=" + this.value + ")";
      }

      @Override
      public int hashCode() {
         int num = Integer.hashCode(this.count);
         return num * 31 + Double.hashCode(this.value);
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else if (!(object instanceof TrajectoryDiagnostic.HarmfulFall harmfulFall)) {
            return false;
         } else {
            return this.count != harmfulFall.count ? false : Double.compare(this.value, harmfulFall.value) == 0;
         }
      }
   }

   final class HeadBonk implements TrajectoryDiagnostic {
      public final int count;
      @NotNull
      public final Vec3d vec3d;

      public HeadBonk(int i, @NotNull Vec3d vec3d) {
         super();
         Intrinsics.checkNotNullParameter(vec3d, "");
         this.count = i;
         this.vec3d = vec3d;
      }

      @Override
      public int getIntNext() {
         return this.count;
      }

      @NotNull
      public final Vec3d getVec3dAlt() {
         return this.vec3d;
      }

      public final int getInt() {
         return this.count;
      }

      @NotNull
      public final Vec3d getVec3d() {
         return this.vec3d;
      }

      @NotNull
      public final TrajectoryDiagnostic.HeadBonk compute(int i, @NotNull Vec3d vec3d) {
         Intrinsics.checkNotNullParameter(vec3d, "");
         return new TrajectoryDiagnostic.HeadBonk(i, vec3d);
      }

      public static TrajectoryDiagnostic.HeadBonk compute(TrajectoryDiagnostic.HeadBonk arg, int i, Vec3d vec3d, int j, Object object) {
         if ((j & 1) != 0) {
            i = arg.count;
         }

         if ((j & 2) != 0) {
            vec3d = arg.vec3d;
         }

         return arg.compute(i, vec3d);
      }

      @NotNull
      @Override
      public String toString() {
         return "HeadBonk(frame=" + this.count + ", position=" + this.vec3d + ")";
      }

      @Override
      public int hashCode() {
         int num = Integer.hashCode(this.count);
         return num * 31 + this.vec3d.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else if (!(object instanceof TrajectoryDiagnostic.HeadBonk headBonk)) {
            return false;
         } else {
            return this.count != headBonk.count ? false : Intrinsics.areEqual(this.vec3d, headBonk.vec3d);
         }
      }
   }

   final class HorizontalCollision implements TrajectoryDiagnostic {
      public final int count;
      @NotNull
      public final Vec3d vec3d;

      public HorizontalCollision(int i, @NotNull Vec3d vec3d) {
         super();
         Intrinsics.checkNotNullParameter(vec3d, "");
         this.count = i;
         this.vec3d = vec3d;
      }

      @Override
      public int getIntNext() {
         return this.count;
      }

      @NotNull
      public final Vec3d getVec3d() {
         return this.vec3d;
      }

      public final int getInt() {
         return this.count;
      }

      @NotNull
      public final Vec3d getVec3dAlt() {
         return this.vec3d;
      }

      @NotNull
      public final TrajectoryDiagnostic.HorizontalCollision compute(int i, @NotNull Vec3d vec3d) {
         Intrinsics.checkNotNullParameter(vec3d, "");
         return new TrajectoryDiagnostic.HorizontalCollision(i, vec3d);
      }

      public static TrajectoryDiagnostic.HorizontalCollision compute(TrajectoryDiagnostic.HorizontalCollision arg, int i, Vec3d vec3d, int j, Object object) {
         if ((j & 1) != 0) {
            i = arg.count;
         }

         if ((j & 2) != 0) {
            vec3d = arg.vec3d;
         }

         return arg.compute(i, vec3d);
      }

      @NotNull
      @Override
      public String toString() {
         return "HorizontalCollision(frame=" + this.count + ", position=" + this.vec3d + ")";
      }

      @Override
      public int hashCode() {
         int num = Integer.hashCode(this.count);
         return num * 31 + this.vec3d.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else if (!(object instanceof TrajectoryDiagnostic.HorizontalCollision horizontalCollision)) {
            return false;
         } else {
            return this.count != horizontalCollision.count ? false : Intrinsics.areEqual(this.vec3d, horizontalCollision.vec3d);
         }
      }
   }

   final class NoStop implements TrajectoryDiagnostic {
      public final int count;
      public final double value;
      public final double valueAlt;

      public NoStop(int i, double d, double e) {
         this.count = i;
         this.value = d;
         this.valueAlt = e;
      }

      @Override
      public int getIntNext() {
         return this.count;
      }

      public final double getDoubleNext() {
         return this.value;
      }

      public final double getDoubleMain() {
         return this.valueAlt;
      }

      public final int getInt() {
         return this.count;
      }

      public final double getDoubleAlt() {
         return this.value;
      }

      public final double getDouble() {
         return this.valueAlt;
      }

      @NotNull
      public final TrajectoryDiagnostic.NoStop compute(int i, double d, double e) {
         return new TrajectoryDiagnostic.NoStop(i, d, e);
      }

      public static TrajectoryDiagnostic.NoStop compute(TrajectoryDiagnostic.NoStop arg, int i, double d, double e, int j, Object object) {
         if ((j & 1) != 0) {
            i = arg.count;
         }

         if ((j & 2) != 0) {
            d = arg.value;
         }

         if ((j & 4) != 0) {
            e = arg.valueAlt;
         }

         return arg.compute(i, d, e);
      }

      @NotNull
      @Override
      public String toString() {
         return "NoStop(frame=" + this.count + ", goalError=" + this.value + ", speed=" + this.valueAlt + ")";
      }

      @Override
      public int hashCode() {
         int num = Integer.hashCode(this.count);
         num = num * 31 + Double.hashCode(this.value);
         return num * 31 + Double.hashCode(this.valueAlt);
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else if (!(object instanceof TrajectoryDiagnostic.NoStop noStop)) {
            return false;
         } else if (this.count != noStop.count) {
            return false;
         } else {
            return Double.compare(this.value, noStop.value) != 0 ? false : Double.compare(this.valueAlt, noStop.valueAlt) == 0;
         }
      }
   }

   final class OutsideSnapshot implements TrajectoryDiagnostic {
      public final int count;
      @NotNull
      public final BlockPos blockPos;

      public OutsideSnapshot(int i, @NotNull BlockPos blockPos) {
         super();
         Intrinsics.checkNotNullParameter(blockPos, "");
         this.count = i;
         this.blockPos = blockPos;
      }

      @Override
      public int getIntNext() {
         return this.count;
      }

      @NotNull
      public final BlockPos getBlockPos() {
         return this.blockPos;
      }

      public final int getInt() {
         return this.count;
      }

      @NotNull
      public final BlockPos getBlockPosAlt() {
         return this.blockPos;
      }

      @NotNull
      public final TrajectoryDiagnostic.OutsideSnapshot compute(int i, @NotNull BlockPos blockPos) {
         Intrinsics.checkNotNullParameter(blockPos, "");
         return new TrajectoryDiagnostic.OutsideSnapshot(i, blockPos);
      }

      public static TrajectoryDiagnostic.OutsideSnapshot compute(TrajectoryDiagnostic.OutsideSnapshot arg, int i, BlockPos blockPos, int j, Object object) {
         if ((j & 1) != 0) {
            i = arg.count;
         }

         if ((j & 2) != 0) {
            blockPos = arg.blockPos;
         }

         return arg.compute(i, blockPos);
      }

      @NotNull
      @Override
      public String toString() {
         return "OutsideSnapshot(frame=" + this.count + ", position=" + this.blockPos + ")";
      }

      @Override
      public int hashCode() {
         int num = Integer.hashCode(this.count);
         return num * 31 + this.blockPos.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else if (!(object instanceof TrajectoryDiagnostic.OutsideSnapshot outsideSnapshot)) {
            return false;
         } else {
            return this.count != outsideSnapshot.count ? false : Intrinsics.areEqual(this.blockPos, outsideSnapshot.blockPos);
         }
      }
   }

   final class RepeatedCoarseStance implements TrajectoryDiagnostic {
      public final int count;
      @NotNull
      public final Stance ref;

      public RepeatedCoarseStance(int i, @NotNull Stance arg) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         this.count = i;
         this.ref = arg;
      }

      @Override
      public int getIntNext() {
         return this.count;
      }

      @NotNull
      public final Stance get() {
         return this.ref;
      }

      public final int getInt() {
         return this.count;
      }

      @NotNull
      public final Stance getAlt() {
         return this.ref;
      }

      @NotNull
      public final TrajectoryDiagnostic.RepeatedCoarseStance compute(int i, @NotNull Stance arg) {
         Intrinsics.checkNotNullParameter(arg, "");
         return new TrajectoryDiagnostic.RepeatedCoarseStance(i, arg);
      }

      public static TrajectoryDiagnostic.RepeatedCoarseStance compute(TrajectoryDiagnostic.RepeatedCoarseStance arg, int i, Stance arg2, int j, Object object) {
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
         return "RepeatedCoarseStance(frame=" + this.count + ", stance=" + this.ref + ")";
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
         } else if (!(object instanceof TrajectoryDiagnostic.RepeatedCoarseStance repeatedCoarseStance)) {
            return false;
         } else {
            return this.count != repeatedCoarseStance.count ? false : Intrinsics.areEqual(this.ref, repeatedCoarseStance.ref);
         }
      }
   }

   final class UnknownTerrain implements TrajectoryDiagnostic {
      public final int count;
      @NotNull
      public final PathingSection ref;

      public UnknownTerrain(int i, @NotNull PathingSection arg) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         this.count = i;
         this.ref = arg;
      }

      @Override
      public int getIntNext() {
         return this.count;
      }

      @NotNull
      public final PathingSection getAlt() {
         return this.ref;
      }

      public final int getInt() {
         return this.count;
      }

      @NotNull
      public final PathingSection get() {
         return this.ref;
      }

      @NotNull
      public final TrajectoryDiagnostic.UnknownTerrain compute(int i, @NotNull PathingSection arg) {
         Intrinsics.checkNotNullParameter(arg, "");
         return new TrajectoryDiagnostic.UnknownTerrain(i, arg);
      }

      public static TrajectoryDiagnostic.UnknownTerrain compute(TrajectoryDiagnostic.UnknownTerrain arg, int i, PathingSection arg2, int j, Object object) {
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
         return "UnknownTerrain(frame=" + this.count + ", section=" + this.ref + ")";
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
         } else if (!(object instanceof TrajectoryDiagnostic.UnknownTerrain unknownTerrain)) {
            return false;
         } else {
            return this.count != unknownTerrain.count ? false : Intrinsics.areEqual(this.ref, unknownTerrain.ref);
         }
      }
   }

   final class UnsupportedPhysics implements TrajectoryDiagnostic {
      public final int count;
      @NotNull
      public final String text;

      public UnsupportedPhysics(int i, @NotNull String string) {
         super();
         Intrinsics.checkNotNullParameter(string, "");
         this.count = i;
         this.text = string;
      }

      @Override
      public int getIntNext() {
         return this.count;
      }

      @NotNull
      public final String getText() {
         return this.text;
      }

      public final int getInt() {
         return this.count;
      }

      @NotNull
      public final String getTextAlt() {
         return this.text;
      }

      @NotNull
      public final TrajectoryDiagnostic.UnsupportedPhysics compute(int i, @NotNull String string) {
         Intrinsics.checkNotNullParameter(string, "");
         return new TrajectoryDiagnostic.UnsupportedPhysics(i, string);
      }

      public static TrajectoryDiagnostic.UnsupportedPhysics compute(TrajectoryDiagnostic.UnsupportedPhysics arg, int i, String string, int j, Object object) {
         if ((j & 1) != 0) {
            i = arg.count;
         }

         if ((j & 2) != 0) {
            string = arg.text;
         }

         return arg.compute(i, string);
      }

      @NotNull
      @Override
      public String toString() {
         return "UnsupportedPhysics(frame=" + this.count + ", reason=" + this.text + ")";
      }

      @Override
      public int hashCode() {
         int num = Integer.hashCode(this.count);
         return num * 31 + this.text.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else if (!(object instanceof TrajectoryDiagnostic.UnsupportedPhysics unsupportedPhysics)) {
            return false;
         } else {
            return this.count != unsupportedPhysics.count ? false : Intrinsics.areEqual(this.text, unsupportedPhysics.text);
         }
      }
   }
}
