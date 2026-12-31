package kuro.neo.pathing.search;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.actions.TrajectoryDecision;
import kuro.neo.pathing.core.MovementId;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.physics.MovementSimulationInput;
import kuro.neo.pathing.physics.MovementSimulationState;
import org.jetbrains.annotations.NotNull;

public sealed interface PlanSegment permits PlanSegment.Move, PlanSegment.Terminal {
   @NotNull
   MovementSimulationState get();

   @NotNull
   MovementSimulationState getAlt();

   @NotNull
   List<MovementSimulationInput> getList();

   int getIntAlt();

   @NotNull
   String getText();

   default int getInt() {
      return this.getList().size();
   }

   default int getIntNext() {
      return this.getIntAlt() + this.getList().size();
   }

   default boolean check() {
      return this.getAlt().checkNext() && this.getAlt().getVec3dNext().horizontalLength() > 0.012;
   }

   final class Move implements PlanSegment {
      @NotNull
      public final TrajectoryDecision dj;
      @NotNull
      public final MovementSimulationState dk;
      @NotNull
      public final MovementSimulationState dl;
      @NotNull
      public final List<MovementSimulationInput> dm;
      public final int dn;
      @NotNull
      public final List<Stance> list;

      public Move(
         @NotNull TrajectoryDecision arg,
         @NotNull MovementSimulationState arg2,
         @NotNull MovementSimulationState arg3,
         @NotNull List<MovementSimulationInput> list,
         int i,
         @NotNull List<Stance> list2
      ) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(arg2, "");
         Intrinsics.checkNotNullParameter(arg3, "");
         Intrinsics.checkNotNullParameter(list, "");
         Intrinsics.checkNotNullParameter(list2, "");
         this.dj = arg;
         this.dk = arg2;
         this.dl = arg3;
         this.dm = list;
         this.dn = i;
         this.list = list2;
      }

      public Move(
         TrajectoryDecision arg,
         MovementSimulationState arg2,
         MovementSimulationState arg3,
         List list,
         int i,
         List list2,
         int j,
         DefaultConstructorMarker defaultConstructorMarker
      ) {
         this(arg, arg2, arg3, list, i, ((j & 32) != 0 ? CollectionsKt.emptyList() : list2));
      }

      @NotNull
      public final TrajectoryDecision getNext() {
         return this.dj;
      }

      @NotNull
      @Override
      public MovementSimulationState get() {
         return this.dk;
      }

      @NotNull
      @Override
      public MovementSimulationState getAlt() {
         return this.dl;
      }

      @NotNull
      @Override
      public List<MovementSimulationInput> getList() {
         return this.dm;
      }

      @Override
      public int getIntAlt() {
         return this.dn;
      }

      @NotNull
      public final List<Stance> getListAlt() {
         return this.list;
      }

      @NotNull
      @Override
      public String getText() {
         return this.dj.getTextAlt();
      }
   }

   final class Part {
      @Deprecated
      public static int computeInt(@NotNull PlanSegment arg) {
         return arg.getInt();
      }

      @Deprecated
      public static int computeIntAlt(@NotNull PlanSegment arg) {
         return arg.getIntNext();
      }

      @Deprecated
      public static boolean matches(@NotNull PlanSegment arg) {
         return arg.check();
      }
   }

   final class Terminal implements PlanSegment {
      @NotNull
      public final MovementSimulationState dp;
      @NotNull
      public final MovementSimulationState dq;
      @NotNull
      public final List<MovementSimulationInput> dr;
      public final int ds;

      public Terminal(@NotNull MovementSimulationState arg, @NotNull MovementSimulationState arg2, @NotNull List<MovementSimulationInput> list, int i) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(arg2, "");
         Intrinsics.checkNotNullParameter(list, "");
         this.dp = arg;
         this.dq = arg2;
         this.dr = list;
         this.ds = i;
      }

      @NotNull
      @Override
      public MovementSimulationState get() {
         return this.dp;
      }

      @NotNull
      @Override
      public MovementSimulationState getAlt() {
         return this.dq;
      }

      @NotNull
      @Override
      public List<MovementSimulationInput> getList() {
         return this.dr;
      }

      @Override
      public int getIntAlt() {
         return this.ds;
      }

      @NotNull
      @Override
      public String getText() {
         return MovementId.REF.getTextEx();
      }
   }
}
