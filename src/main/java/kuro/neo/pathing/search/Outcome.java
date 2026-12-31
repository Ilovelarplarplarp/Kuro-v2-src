package kuro.neo.pathing.search;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.core.PathingSection;
import kuro.neo.pathing.rollout.SimulatedTrajectoryFrame;
import kuro.neo.pathing.rollout.TrajectoryDiagnostic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public sealed interface Outcome permits Outcome.Anchored, Outcome.Arrived, Outcome.Blocked, Outcome.Rejected {
   final class Anchored implements Outcome {
      @NotNull
      public final ValueAnchor3 bR;

      public Anchored(@NotNull ValueAnchor3 arg) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         this.bR = arg;
      }

      @NotNull
      public final ValueAnchor3 get() {
         return this.bR;
      }

      @NotNull
      public final ValueAnchor3 getAlt() {
         return this.bR;
      }

      @NotNull
      public final Outcome.Anchored compute(@NotNull ValueAnchor3 arg) {
         Intrinsics.checkNotNullParameter(arg, "");
         return new Outcome.Anchored(arg);
      }

      public static Outcome.Anchored compute(Outcome.Anchored arg, ValueAnchor3 arg2, int i, Object object) {
         if ((i & 1) != 0) {
            arg2 = arg.bR;
         }

         return arg.compute(arg2);
      }

      @NotNull
      @Override
      public String toString() {
         return "Anchored(anchor=" + this.bR + ")";
      }

      @Override
      public int hashCode() {
         return this.bR.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else {
            return !(object instanceof Outcome.Anchored anchored) ? false : Intrinsics.areEqual(this.bR, anchored.bR);
         }
      }
   }

   final class Arrived implements Outcome {
      @NotNull
      public final List<SimulatedTrajectoryFrame> bS;

      public Arrived(@NotNull List<SimulatedTrajectoryFrame> list) {
         super();
         Intrinsics.checkNotNullParameter(list, "");
         this.bS = list;
      }

      @NotNull
      public final List<SimulatedTrajectoryFrame> getListAlt() {
         return this.bS;
      }

      @NotNull
      public final List<SimulatedTrajectoryFrame> getList() {
         return this.bS;
      }

      @NotNull
      public final Outcome.Arrived compute(@NotNull List<SimulatedTrajectoryFrame> list) {
         Intrinsics.checkNotNullParameter(list, "");
         return new Outcome.Arrived(list);
      }

      public static Outcome.Arrived compute(Outcome.Arrived arg, List list, int i, Object object) {
         if ((i & 1) != 0) {
            list = arg.bS;
         }

         return arg.compute(list);
      }

      @NotNull
      @Override
      public String toString() {
         return "Arrived(frames=" + this.bS + ")";
      }

      @Override
      public int hashCode() {
         return this.bS.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else {
            return !(object instanceof Outcome.Arrived arrived) ? false : Intrinsics.areEqual(this.bS, arrived.bS);
         }
      }
   }

   final class Blocked implements Outcome {
      public final int bT;
      @NotNull
      public final PathingSection bU;

      public Blocked(int i, @NotNull PathingSection arg) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         this.bT = i;
         this.bU = arg;
      }

      public final int getInt() {
         return this.bT;
      }

      @NotNull
      public final PathingSection getAlt() {
         return this.bU;
      }

      public final int getIntAlt() {
         return this.bT;
      }

      @NotNull
      public final PathingSection get() {
         return this.bU;
      }

      @NotNull
      public final Outcome.Blocked compute(int i, @NotNull PathingSection arg) {
         Intrinsics.checkNotNullParameter(arg, "");
         return new Outcome.Blocked(i, arg);
      }

      public static Outcome.Blocked compute(Outcome.Blocked arg, int i, PathingSection arg2, int j, Object object) {
         if ((j & 1) != 0) {
            i = arg.bT;
         }

         if ((j & 2) != 0) {
            arg2 = arg.bU;
         }

         return arg.compute(i, arg2);
      }

      @NotNull
      @Override
      public String toString() {
         return "Blocked(frame=" + this.bT + ", section=" + this.bU + ")";
      }

      @Override
      public int hashCode() {
         int num = Integer.hashCode(this.bT);
         return num * 31 + this.bU.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else if (!(object instanceof Outcome.Blocked blocked)) {
            return false;
         } else {
            return this.bT != blocked.bT ? false : Intrinsics.areEqual(this.bU, blocked.bU);
         }
      }
   }

   final class Rejected implements Outcome {
      @NotNull
      public final TrajectoryDiagnostic bV;

      public Rejected(@NotNull TrajectoryDiagnostic arg) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         this.bV = arg;
      }

      @NotNull
      public final TrajectoryDiagnostic getAlt() {
         return this.bV;
      }

      @NotNull
      public final TrajectoryDiagnostic get() {
         return this.bV;
      }

      @NotNull
      public final Outcome.Rejected compute(@NotNull TrajectoryDiagnostic arg) {
         Intrinsics.checkNotNullParameter(arg, "");
         return new Outcome.Rejected(arg);
      }

      public static Outcome.Rejected compute(Outcome.Rejected arg, TrajectoryDiagnostic arg2, int i, Object object) {
         if ((i & 1) != 0) {
            arg2 = arg.bV;
         }

         return arg.compute(arg2);
      }

      @NotNull
      @Override
      public String toString() {
         return "Rejected(diagnostic=" + this.bV + ")";
      }

      @Override
      public int hashCode() {
         return this.bV.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else {
            return !(object instanceof Outcome.Rejected rejected) ? false : Intrinsics.areEqual(this.bV, rejected.bV);
         }
      }
   }
}
