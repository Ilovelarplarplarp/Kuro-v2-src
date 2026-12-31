package kuro.neo.pathing.actions;

import java.util.Map;
import java.util.Set;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.core.MovementId;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.core.Via;
import kuro.neo.pathing.core.VoxelPos;
import kuro.neo.pathing.launch.BounceSolution;
import kuro.neo.pathing.launch.LaunchSolution;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class CoarseEdge {
   public final int count;
   @NotNull
   public final Stance ref;
   @NotNull
   public final Stance refAlt;
   @NotNull
   public final String text;
   public final double value;
   @NotNull
   public final Set<VoxelPos> set;
   @Nullable
   public final LaunchSolution refNext;
   @Nullable
   public final BounceSolution refMain;
   public final boolean flag;
   @Nullable
   public final Via refSub;
   @NotNull
   public final Map<VoxelPos, Boolean> map;

   public CoarseEdge(
      int i,
      Stance arg,
      Stance arg2,
      String string,
      double d,
      Set<VoxelPos> set,
      LaunchSolution arg3,
      BounceSolution arg4,
      boolean bl,
      Via arg5,
      Map<VoxelPos, Boolean> map
   ) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(string, "");
      Intrinsics.checkNotNullParameter(set, "");
      Intrinsics.checkNotNullParameter(map, "");
      this.count = i;
      this.ref = arg;
      this.refAlt = arg2;
      this.text = string;
      this.value = d;
      this.set = set;
      this.refNext = arg3;
      this.refMain = arg4;
      this.flag = bl;
      this.refSub = arg5;
      this.map = map;
   }

   public CoarseEdge(
      int i,
      Stance arg,
      Stance arg2,
      String string,
      double d,
      Set set,
      LaunchSolution arg3,
      BounceSolution arg4,
      boolean bl,
      Via arg5,
      Map map,
      int j,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(i, arg, arg2, string, d, set, ((j & 64) != 0 ? null : arg3), ((j & 128) != 0 ? null : arg4), ((j & 256) != 0 ? true : bl), ((j & 512) != 0 ? null : arg5), ((j & 1024) != 0 ? MapsKt.emptyMap() : map), null);
   }

   public final int getInt() {
      return this.count;
   }

   @NotNull
   public final Stance getSub() {
      return this.ref;
   }

   @NotNull
   public final Stance getCore() {
      return this.refAlt;
   }

   @NotNull
   public final String getText() {
      return this.text;
   }

   public final double getDoubleAlt() {
      return this.value;
   }

   @NotNull
   public final Set<VoxelPos> getSetAlt() {
      return this.set;
   }

   @Nullable
   public final LaunchSolution getExt() {
      return this.refNext;
   }

   @Nullable
   public final BounceSolution getMain() {
      return this.refMain;
   }

   public final boolean checkAlt() {
      return this.flag;
   }

   @Nullable
   public final Via getAlt() {
      return this.refSub;
   }

   @NotNull
   public final Map<VoxelPos, Boolean> getMapAlt() {
      return this.map;
   }

   public final int getIntAlt() {
      return this.count;
   }

   @NotNull
   public final Stance getNext() {
      return this.ref;
   }

   @NotNull
   public final Stance get() {
      return this.refAlt;
   }

   @NotNull
   public final String getTextAlt() {
      return this.text;
   }

   public final double getDouble() {
      return this.value;
   }

   @NotNull
   public final Set<VoxelPos> getSet() {
      return this.set;
   }

   @Nullable
   public final LaunchSolution getAux() {
      return this.refNext;
   }

   @Nullable
   public final BounceSolution getExtra() {
      return this.refMain;
   }

   public final boolean check() {
      return this.flag;
   }

   @Nullable
   public final Via getEx() {
      return this.refSub;
   }

   @NotNull
   public final Map<VoxelPos, Boolean> getMap() {
      return this.map;
   }

   @NotNull
   public final CoarseEdge compute(
      int i,
      @NotNull Stance arg,
      @NotNull Stance arg2,
      @NotNull String string,
      double d,
      @NotNull Set<VoxelPos> set,
      @Nullable LaunchSolution arg3,
      @Nullable BounceSolution arg4,
      boolean bl,
      @Nullable Via arg5,
      @NotNull Map<VoxelPos, Boolean> map
   ) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(string, "");
      Intrinsics.checkNotNullParameter(set, "");
      Intrinsics.checkNotNullParameter(map, "");
      return new CoarseEdge(i, arg, arg2, string, d, set, arg3, arg4, bl, arg5, map, null);
   }

   public static CoarseEdge compute(
      CoarseEdge arg,
      int i,
      Stance arg2,
      Stance arg3,
      String string,
      double d,
      Set set,
      LaunchSolution arg4,
      BounceSolution arg5,
      boolean bl,
      Via arg6,
      Map map,
      int j,
      Object object
   ) {
      if ((j & 1) != 0) {
         i = arg.count;
      }

      if ((j & 2) != 0) {
         arg2 = arg.ref;
      }

      if ((j & 4) != 0) {
         arg3 = arg.refAlt;
      }

      if ((j & 8) != 0) {
         string = arg.text;
      }

      if ((j & 16) != 0) {
         d = arg.value;
      }

      if ((j & 32) != 0) {
         set = arg.set;
      }

      if ((j & 64) != 0) {
         arg4 = arg.refNext;
      }

      if ((j & 128) != 0) {
         arg5 = arg.refMain;
      }

      if ((j & 256) != 0) {
         bl = arg.flag;
      }

      if ((j & 512) != 0) {
         arg6 = arg.refSub;
      }

      if ((j & 1024) != 0) {
         map = arg.map;
      }

      return arg.compute(i, arg2, arg3, string, d, set, arg4, arg5, bl, arg6, map);
   }

   @NotNull
   @Override
   public String toString() {
      return "CoarseEdge(template="
         + MotionTemplateId.formatText(this.count)
         + ", from="
         + this.ref
         + ", to="
         + this.refAlt
         + ", movement="
         + MovementId.formatTextAlt(this.text)
         + ", lowerBoundTicks="
         + this.value
         + ", readSet="
         + this.set
         + ", launch="
         + this.refNext
         + ", bounce="
         + this.refMain
         + ", standingStart="
         + this.flag
         + ", via="
         + this.refSub
         + ", flips="
         + this.map
         + ")";
   }

   @Override
   public int hashCode() {
      int num = MotionTemplateId.computeInt(this.count);
      num = num * 31 + this.ref.hashCode();
      num = num * 31 + this.refAlt.hashCode();
      num = num * 31 + MovementId.computeInt(this.text);
      num = num * 31 + Double.hashCode(this.value);
      num = num * 31 + this.set.hashCode();
      num = num * 31 + (this.refNext == null ? 0 : this.refNext.hashCode());
      num = num * 31 + (this.refMain == null ? 0 : this.refMain.hashCode());
      num = num * 31 + Boolean.hashCode(this.flag);
      num = num * 31 + (this.refSub == null ? 0 : this.refSub.hashCode());
      return num * 31 + this.map.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object object) {
      if (this == object) {
         return true;
      } else if (!(object instanceof CoarseEdge coarseEdge)) {
         return false;
      } else if (!MotionTemplateId.matches(this.count, coarseEdge.count)) {
         return false;
      } else if (!Intrinsics.areEqual(this.ref, coarseEdge.ref)) {
         return false;
      } else if (!Intrinsics.areEqual(this.refAlt, coarseEdge.refAlt)) {
         return false;
      } else if (!MovementId.matches(this.text, coarseEdge.text)) {
         return false;
      } else if (Double.compare(this.value, coarseEdge.value) != 0) {
         return false;
      } else if (!Intrinsics.areEqual(this.set, coarseEdge.set)) {
         return false;
      } else if (!Intrinsics.areEqual(this.refNext, coarseEdge.refNext)) {
         return false;
      } else if (!Intrinsics.areEqual(this.refMain, coarseEdge.refMain)) {
         return false;
      } else if (this.flag != coarseEdge.flag) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.refSub, coarseEdge.refSub) ? false : Intrinsics.areEqual(this.map, coarseEdge.map);
      }
   }

   public CoarseEdge(
      int i,
      Stance arg,
      Stance arg2,
      String string,
      double d,
      Set set,
      LaunchSolution arg3,
      BounceSolution arg4,
      boolean bl,
      Via arg5,
      Map map,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(i, arg, arg2, string, d, set, arg3, arg4, bl, arg5, map);
   }
}
