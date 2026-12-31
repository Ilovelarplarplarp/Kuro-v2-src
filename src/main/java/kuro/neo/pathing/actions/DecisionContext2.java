package kuro.neo.pathing.actions;

import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.world.CoarseVoxelView;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class DecisionContext2 {
   @NotNull
   public final BodyState ref;
   @NotNull
   public final CoarseEdge refAlt;
   @NotNull
   public final MotionConstraints refNext;
   @NotNull
   public final CoarseVoxelView refMain;
   @NotNull
   public final SteeringField refSub;
   public final boolean flag;
   @Nullable
   public HashMap<Double, Boolean> map;

   public DecisionContext2(
      @NotNull BodyState arg, @NotNull CoarseEdge arg2, @NotNull MotionConstraints arg3, @NotNull CoarseVoxelView arg4, @NotNull SteeringField arg5, boolean bl
   ) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      Intrinsics.checkNotNullParameter(arg4, "");
      Intrinsics.checkNotNullParameter(arg5, "");
      this.ref = arg;
      this.refAlt = arg2;
      this.refNext = arg3;
      this.refMain = arg4;
      this.refSub = arg5;
      this.flag = bl;
   }

   public DecisionContext2(
      BodyState arg,
      CoarseEdge arg2,
      MotionConstraints arg3,
      CoarseVoxelView arg4,
      SteeringField arg5,
      boolean bl,
      int i,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(arg, arg2, arg3, arg4, arg5, ((i & 32) != 0 ? false : bl));
   }

   @NotNull
   public final BodyState getAlt() {
      return this.ref;
   }

   @NotNull
   public final CoarseEdge getNext() {
      return this.refAlt;
   }

   @NotNull
   public final MotionConstraints getSub() {
      return this.refNext;
   }

   @NotNull
   public final CoarseVoxelView getMain() {
      return this.refMain;
   }

   @NotNull
   public final SteeringField get() {
      return this.refSub;
   }

   public final boolean check() {
      return this.flag;
   }

   public final boolean matches(double d, @NotNull Function1<? super Double, Boolean> function1) {
      Intrinsics.checkNotNullParameter(function1, "");
      HashMap map2 = this.map;
      if (this.map == null) {
         HashMap map3 = new HashMap(4);
         HashMap map4 = map3;
         boolean flag2 = false;
         this.map = map4;
         map2 = map3;
      }

      Map map5 = map2;
      Double dObj = d;
      boolean flag3 = false;
      Object obj = map5.get(dObj);
      Object obj2;
      if (obj == null) {
         boolean flag4 = false;
         Boolean flagObj = (Boolean)function1.invoke(d);
         map5.put(dObj, flagObj);
         obj2 = flagObj;
      } else {
         obj2 = obj;
      }

      return (Boolean)obj2;
   }
}
