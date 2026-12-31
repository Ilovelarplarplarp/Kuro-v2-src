package kuro.neo.pathing.session;

import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kuro.neo.lambda.context.SafeContext;
import kuro.neo.lambda.interaction.managers.rotating.Rotation;
import kuro.neo.lambda.interaction.managers.rotating.RotationManager;
import kuro.neo.lambda.util.CommunicationUtils;
import kuro.neo.lambda.util.player.MovementUtils;
import kuro.neo.pathing.physics.MovementSimulationState;
import kuro.neo.pathing.search.PublishedPath2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class AlignmentController {
   @NotNull
   public static final AlignmentController.Companion kQ = new AlignmentController.Companion();
   @NotNull
   public final PathingSession kR;
   @Nullable
   public PublishedPath2 kS;
   @Nullable
   public Double kT;
   public int kU;
   public int kV;
   public int kW;
   public double kX;
   @Nullable
   public MovementSimulationState kY;
   @Nullable
   public MovementSimulationState kZ;
   public int la;
   public static final double lb = 0.35;
   public static final double lc = 2.5E-4;
   public static final double ld = 1.0E-6;
   public static final int le = 40;
   public static final int lf = 40;
   public static final int lg = 400;
   public static final double lh = 180.0;
   public static final double li = 1.0;

   public AlignmentController(@NotNull PathingSession arg) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      this.kR = arg;
      this.kX = Double.POSITIVE_INFINITY;
      this.la = Integer.MIN_VALUE;
   }

   @Nullable
   public final PublishedPath2 get() {
      return this.kS;
   }

   @Nullable
   public final Double getDouble() {
      return this.kT;
   }

   public final void apply(@Nullable Double double_) {
      this.kT = double_;
   }

   public final void updateAlt() {
      this.kU = 0;
      this.kV = 0;
      this.kX = Double.POSITIVE_INFINITY;
   }

   public final void apply(@NotNull PublishedPath2 arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      this.kS = arg;
      this.kW = 0;
   }

   public final void updateNext() {
      this.kT = null;
      this.kS = null;
      this.kW = 0;
   }

   public final void update() {
      this.updateNext();
      this.kU = 0;
   }

   public final void applyAlt(@NotNull SafeContext arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      PathingSession pathingSession = this.kR;
      boolean flag = false;
      if (pathingSession.matchesAlt(arg)) {
         PlanningLauncher planningLauncher = this.kR.getExt();
         flag = false;
         planningLauncher.applyNext(arg);
      } else if (this.matchesAlt(arg)) {
         pathingSession = this.kR;
         flag = false;
         pathingSession.applyAlt(arg);
      } else {
         PathingSession pathingSession2 = this.kR;
         boolean flag2 = false;
         boolean flag3 = pathingSession2.matches(arg);
         if (flag3) {
            if (arg.getClientPlayerEntity().getVelocity().y < 0.0) {
               return;
            }

            this.kV++;
            if (this.kV <= 400) {
               return;
            }
         }

         label25: {
            if (!flag3 && !this.matches(arg)) {
               this.kU++;
               if (this.kU > 40) {
                  break label25;
               }
            }

            if (this.kV <= 400) {
               return;
            }
         }

         PathingSession pathingSession3 = this.kR;
         flag2 = false;
         String str = "could not settle to a stable start (%.3f b/t, ground %s, water %s after %d ticks)";
         Object[] objArr = new Object[]{
            arg.getClientPlayerEntity().getVelocity().horizontalLength(),
            arg.getClientPlayerEntity().isOnGround(),
            arg.getClientPlayerEntity().isTouchingWater(),
            this.kU
         };
         objArr = objArr;
         String str2 = String.format(str, Arrays.copyOf(objArr, objArr.length));
         Intrinsics.checkNotNullExpressionValue(str2, "");
         pathingSession3.applyAlt(arg, str2);
      }
   }

   public final boolean matches(SafeContext arg) {
      double dVal = arg.getClientPlayerEntity().getVelocity().horizontalLength();
      boolean flag = dVal < this.kX;
      boolean flag2 = false;
      this.kX = dVal;
      return flag;
   }

   public final int getInt() {
      return 40 + (int)Math.ceil(180.0 / RangesKt.coerceAtLeast(this.kR.get_10().getAlt().getDoubleAlt(), 1.0));
   }

   public final void updateMain() {
      if (this.kT != null) {
         PathingSession.apply(this.kR, this.kT, null, 2, null);
      }
   }

   public final void apply(@NotNull SafeContext arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      if (this.kS == null) {
         PathingSession pathingSession = this.kR;
         boolean flag = false;
         pathingSession.applyAlt(arg, "lost the certified plan while aligning");
      } else {
         PublishedPath2 publishedPath2 = this.kS;
         double dVal = this.computeDoubleAlt(arg, publishedPath2);
         if (dVal > 0.35) {
            PathingSession pathingSession2 = this.kR;
            boolean flag2 = false;
            String str = "moved %.2f blocks while aligning to the plan";
            Object[] objArr = new Object[]{dVal};
            objArr = objArr;
            String str2 = String.format(str, Arrays.copyOf(objArr, objArr.length));
            Intrinsics.checkNotNullExpressionValue(str2, "");
            pathingSession2.apply(arg, str2);
         } else {
            this.kR.apply(publishedPath2.getAlt());
            double dVal2 = this.computeDouble(arg, publishedPath2);
            if (dVal2 <= 2.5E-4 && this.matchesAlt(arg)) {
               TapeAdmission tapeAdmission = this.kR.getAux();
               boolean flag3 = false;
               tapeAdmission.applyAlt(arg, publishedPath2);
            } else {
               this.kR.apply(new PathingSession.State.Aligning(this.kR.getIntAlt() + 1, dVal2));
               this.kW++;
               if (this.kW > this.getInt()) {
                  CommunicationUtils communicationUtils = CommunicationUtils.REF;
                  String str3 = "Installing with %.2f° of launch look error; the rotation could not settle exactly.";
                  Object[] objArr2 = new Object[]{dVal2};
                  objArr2 = objArr2;
                  String str4 = String.format(str3, Arrays.copyOf(objArr2, objArr2.length));
                  Intrinsics.checkNotNullExpressionValue(str4, "");
                  communicationUtils.applyAlt(arg, str4, "Pathing");
                  TapeAdmission tapeAdmission2 = this.kR.getAux();
                  boolean flag4 = false;
                  tapeAdmission2.applyAlt(arg, publishedPath2);
               }
            }
         }
      }
   }

   public final boolean matches(@NotNull SafeContext arg, @NotNull PublishedPath2 arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      double dVal = this.computeDouble(arg, arg2);
      if (dVal > 2.5E-4 && this.kW <= this.getInt()) {
         this.kR.apply(arg2.getAlt());
         this.kR.apply(PathingSession.nm.getAlt());
         this.kW++;
         if (this.kW > this.getInt()) {
            CommunicationUtils communicationUtils = CommunicationUtils.REF;
            String str = "Replaying with %.2f° of launch look error; the rotation could not settle exactly.";
            Object[] objArr = new Object[]{dVal};
            objArr = objArr;
            String str2 = String.format(str, Arrays.copyOf(objArr, objArr.length));
            Intrinsics.checkNotNullExpressionValue(str2, "");
            communicationUtils.applyAlt(arg, str2, "Pathing");
         }

         return true;
      } else {
         return false;
      }
   }

   public final double computeDoubleAlt(@NotNull SafeContext arg, @NotNull PublishedPath2 arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      return arg.getClientPlayerEntity().getEntityPos().distanceTo(arg2.getAlt().getNext().getVec3d());
   }

   public final double computeDouble(@NotNull SafeContext arg, @NotNull PublishedPath2 arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Rotation rot = arg2.getAlt().getNext().getNext();
      double dVal = Math.abs(Rotation.REF.computeDouble(MovementUtils.REF.computeFloat(arg.getClientPlayerEntity()) - rot.getDoubleNext()));
      return arg2.getAlt().check() ? Math.max(dVal, Math.abs(RotationManager.getSub().getDouble() - rot.getDouble())) : dVal;
   }

   public final boolean matchesAlt(@NotNull SafeContext arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      int num = arg.getClientPlayerEntity().age;
      if (num != this.la) {
         MovementSimulationState movementSimulationState = this.kY;
         AlignmentController alignmentController = this;
         boolean flag = false;
         boolean flag2 = this.la == num - 1;
         alignmentController.kZ = flag2 ? movementSimulationState : null;
         this.kY = MovementSimulationState.Companion.compute(MovementSimulationState.REF, arg.getClientPlayerEntity(), false, 2, null);
         this.la = num;
      }

      if (this.kY == null) {
         return false;
      }

      MovementSimulationState movementSimulationState2 = this.kY;
      if (this.kZ == null) {
         return false;
      }

      MovementSimulationState movementSimulationState3 = this.kZ;
      return movementSimulationState2.getVec3dNext().horizontalLength() <= 1.0E-6 && movementSimulationState2.checkNext() && this.matches(movementSimulationState2, movementSimulationState3);
   }

   public final boolean matches(MovementSimulationState arg, MovementSimulationState arg2) {
      return Intrinsics.areEqual(arg.getVec3d(), arg2.getVec3d())
         && Intrinsics.areEqual(arg.getVec3dNext(), arg2.getVec3dNext())
         && Intrinsics.areEqual(arg.getBox(), arg2.getBox())
         && arg.checkNext() == arg2.checkNext()
         && arg.check_13() == arg2.check_13()
         && arg.check_10() == arg2.check_10()
         && arg.check_15() == arg2.check_15()
         && arg.check() == arg2.check()
         && arg.checkExt() == arg2.checkExt()
         && arg.getIntAlt() == arg2.getIntAlt()
         && Intrinsics.areEqual(arg.getBlockPosAlt(), arg2.getBlockPosAlt());
   }

   public static final class Companion {
      public Companion() {
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
