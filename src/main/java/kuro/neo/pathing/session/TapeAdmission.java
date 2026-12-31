package kuro.neo.pathing.session;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.lambda.Lambda;
import kuro.neo.lambda.context.SafeContext;
import kuro.neo.lambda.interaction.managers.rotating.MouseLook;
import kuro.neo.lambda.interaction.managers.rotating.Rotation;
import kuro.neo.lambda.util.CommunicationUtils;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.execution.ExecutionDeviation;
import kuro.neo.pathing.execution.ImprovementArbiter;
import kuro.neo.pathing.execution.TrajectoryExecutionCursor;
import kuro.neo.pathing.physics.MovementSimulationState;
import kuro.neo.pathing.physics.PlayerPhysicsProfile;
import kuro.neo.pathing.rollout.SimulatedTrajectoryFrame;
import kuro.neo.pathing.search.PublishedPath2;
import kuro.neo.pathing.search.TrajectoryPlan;
import kuro.neo.pathing.world.streaming.PathingWorld;
import kuro.neo.pathing.world.streaming.WorldMutation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;

public final class TapeAdmission {
   @NotNull
   public final PathingSession qM;

   public TapeAdmission(@NotNull PathingSession arg) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      this.qM = arg;
   }

   public final void apply(@NotNull SafeContext arg, @NotNull PublishedPath2 arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      PathingSession.AfloatStart afloatStart = this.qM.getAlt();
      if (afloatStart != null) {
         PathingSession.AfloatStart afloatStart2 = afloatStart;
         boolean flag = false;
         this.qM.apply((PathingSession.AfloatStart)null);
         if (Intrinsics.areEqual(afloatStart2.get(), arg2.getAlt().getNext())) {
            this.apply(arg, arg2, arg.getClientPlayerEntity().age - afloatStart2.getInt());
            return;
         }
      }

      ExecutionDeviation executionDeviation = compute(this, arg, arg2, 0, 0, 4, null);
      if (executionDeviation != null) {
         ExecutionDeviation executionDeviation2 = executionDeviation;
         boolean flag2 = false;
         this.apply(arg, executionDeviation2);
      } else {
         AlignmentController alignmentController = this.qM.getCore();
         boolean flag3 = false;
         double dVal = alignmentController.computeDoubleAlt(arg, arg2);
         if (dVal > 0.35) {
            if (this.qM.getExt().get() == null) {
               PathingSession pathingSession = this.qM;
               flag3 = false;
               pathingSession.apply(arg);
            } else {
               PathingSession pathingSession2 = this.qM;
               flag3 = false;
               String str = "moved %.2f blocks while planning";
               Object[] objArr = new Object[]{dVal};
               objArr = objArr;
               String str2 = String.format(str, Arrays.copyOf(objArr, objArr.length));
               Intrinsics.checkNotNullExpressionValue(str2, "");
               pathingSession2.apply(arg, str2);
            }
         } else {
            AlignmentController alignmentController2 = this.qM.getCore();
            boolean flag4 = false;
            double dVal2 = alignmentController2.computeDouble(arg, arg2);
            if (dVal2 > 2.5E-4) {
               this.qM.get_11().apply(arg2);
               this.qM.getCore().apply(arg2);
               this.qM.apply(PathingSession.nm.getAlt());
               this.qM.apply(new PathingSession.State.Aligning(this.qM.getIntAlt() + 1, dVal2));
               CommunicationUtils communicationUtils = CommunicationUtils.REF;
               String str3 = "Certified trajectory; aligning the look by %.2f° before replay.";
               Object[] objArr2 = new Object[]{dVal2};
               Object[] objArr3 = objArr2;
               String str4 = String.format(str3, Arrays.copyOf(objArr3, objArr3.length));
               Intrinsics.checkNotNullExpressionValue(str4, "");
               communicationUtils.applyNext(arg, str4, "Pathing");
            } else {
               this.applyAlt(arg, arg2);
            }
         }
      }
   }

   public final void applyMain(@NotNull SafeContext arg, @NotNull PublishedPath2 arg2) {
      Replay replay;
      Integer numObj;
      PublishedPath2 publishedPath2;
      label69: {
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(arg2, "");
         replay = this.qM.get_14();
         publishedPath2 = replay != null ? replay.getMain() : null;
         if (replay != null) {
            TrajectoryExecutionCursor trajectoryExecutionCursor = replay.get();
            if (trajectoryExecutionCursor != null) {
               numObj = trajectoryExecutionCursor.getInt();
               break label69;
            }
         }

         numObj = null;
      }

      boolean flag;
      label64: {
         if (replay != null) {
            TrajectoryExecutionCursor trajectoryExecutionCursor2 = replay.get();
            if (trajectoryExecutionCursor2 != null) {
               flag = trajectoryExecutionCursor2.check();
               break label64;
            }
         }

         flag = false;
      }

      ImprovementArbiter.Verdict verdict = ImprovementArbiter.REF.compute(publishedPath2, numObj, flag, arg2, (replay != null ? replay.getInteger() : null) != null);
      if (Intrinsics.areEqual(verdict, ImprovementArbiter.Verdict.BeginFresh.REF)) {
         this.apply(arg, arg2);
      } else if (verdict instanceof ImprovementArbiter.Verdict.Keep) {
         this.apply(arg2, ((ImprovementArbiter.Verdict.Keep)verdict).getTextAlt());
      } else if (Intrinsics.areEqual(verdict, ImprovementArbiter.Verdict.DeferForObservation.REF)) {
         if (replay != null) {
            replay.apply(arg2);
         }
      } else {
         if (!(verdict instanceof ImprovementArbiter.Verdict.Adopt)) {
            throw new NoWhenBranchMatchedException();
         }

         int num = ((ImprovementArbiter.Verdict.Adopt)verdict).getIntAlt();
         ExecutionDeviation executionDeviation = compute(this, arg, arg2, num, 0, 4, null);
         if (executionDeviation != null) {
            ExecutionDeviation executionDeviation2 = executionDeviation;
            boolean flag2 = false;
            this.apply(arg2, "publication environment changed: " + executionDeviation2);
            return;
         }

         Integer numObj2 = replay != null ? replay.getInteger() : null;
         this.apply(arg2, num);
         this.qM.getExt().updateMain();
         if (numObj2 != null) {
            this.qM.get_11().updateExtra();
            Lambda.REF.getLogger().info("Adopted the repaired tape at frame {} (cut was frame {})", num, numObj2);
         }

         this.qM.apply(new PathingSession.State.Executing(num, arg2.getAlt().get().getInt(), this.qM.getIntAlt()));
         this.qM.get_11().apply(arg2.getAlt().get().getInt());
      }
   }

   public final void applyNext(@NotNull SafeContext arg, @NotNull PublishedPath2 arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      ExecutionDeviation executionDeviation = compute(this, arg, arg2, 0, 0, 4, null);
      if (executionDeviation != null) {
         ExecutionDeviation executionDeviation2 = executionDeviation;
         boolean flag = false;
         this.apply(arg, executionDeviation2);
      } else {
         this.apply(arg2, 0);
         this.qM.apply(new PathingSession.State.Executing(0, arg2.getAlt().get().getInt(), this.qM.getIntAlt()));
         Lambda.REF.getLogger().info("Joined a {}-frame trajectory planned past the push", arg2.getAlt().get().getInt());
      }
   }

   public final void apply(SafeContext arg, PublishedPath2 arg2, int i) {
      if (i >= arg2.getAlt().get().getInt()) {
         PathingSession pathingSession = this.qM;
         boolean flag = false;
         pathingSession.apply(arg, "treaded " + i + " frames before the first tape arrived");
      } else {
         ExecutionDeviation executionDeviation = compute(this, arg, arg2, i, 0, 4, null);
         if (executionDeviation != null) {
            ExecutionDeviation executionDeviation2 = executionDeviation;
            boolean flag2 = false;
            this.apply(arg, executionDeviation2);
         } else {
            this.qM.getCore().updateNext();
            this.apply(arg2, i);
            PathingSession pathingSession2 = this.qM;
            int num = pathingSession2.getIntAlt();
            pathingSession2.applyAlt(num + 1);
            this.qM.apply(new PathingSession.State.Executing(i, arg2.getAlt().get().getInt(), this.qM.getIntAlt()));
            CommunicationUtils.REF.applyNext(arg, "Certified trajectory afloat; joined it at frame " + i + " after treading water while planning.", "Pathing");
         }
      }
   }

   public final void apply(SafeContext arg, ExecutionDeviation arg2) {
      PathingSession pathingSession = this.qM;
      boolean flag = false;
      PathingSession.apply(
         pathingSession, arg, "certified plan became stale before execution: " + arg2, !(arg2 instanceof ExecutionDeviation.PhysicsProfile), false, 4, null
      );
   }

   public final void apply(PublishedPath2 arg, String string) {
      PlanningSession planningSession = this.qM.getExt().get();
      if (planningSession != null) {
         planningSession.apply(arg.getInt());
      }

      this.qM.get_11().updateMain();
      Replay replay = this.qM.get_14();
      if (replay != null) {
         Replay replay2 = replay;
         Replay replay3 = replay2;
         boolean flag = false;
         Replay replay4 = replay3.check() ? replay2 : null;
         if (replay4 != null) {
            replay3 = replay4;
            flag = false;
            int num = replay3.getInt();
            replay3.applyNext(num + 1);
            replay3.apply(string);
         }
      }

      Lambda.REF.getLogger().debug("Pathing kept the running tape: " + string + " (" + arg.getAlt().get().getInt() + " frames offered)");
   }

   public final void applyAlt(@NotNull SafeContext arg, @NotNull PublishedPath2 arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      ExecutionDeviation executionDeviation = compute(this, arg, arg2, 0, 0, 4, null);
      if (executionDeviation != null) {
         ExecutionDeviation executionDeviation2 = executionDeviation;
         boolean flag = false;
         this.apply(arg, executionDeviation2);
      } else {
         this.qM.apply(arg2.getAlt());
         this.apply(arg2);
         this.qM.getCore().updateNext();
         this.apply(arg2, 0);
         PathingSession pathingSession = this.qM;
         int num = pathingSession.getIntAlt();
         pathingSession.applyAlt(num + 1);
         this.qM.apply(new PathingSession.State.Executing(0, arg2.getAlt().get().getInt(), this.qM.getIntAlt()));
         CommunicationUtils communicationUtils = CommunicationUtils.REF;
         Object obj = CollectionsKt.first(arg2.getExtra().getListAlt());
         Stance stance = arg2.getExtra().get();
         int num2 = arg2.getAlt().get().getInt();
         int num3 = arg2.getIntAux();
         long longVal = arg2.getLong();
         int num4 = arg2.getIntExt();
         List list = arg2.getList();
         List list2 = list;
         int num5 = num4;
         long longVal2 = longVal;
         int num6 = num3;
         int num7 = num2;
         Stance stance2 = stance;
         Object obj2 = obj;
         SafeContext safeContext = arg;
         CommunicationUtils communicationUtils2 = communicationUtils;
         boolean flag2 = false;
         boolean flag3 = !list2.isEmpty();
         communicationUtils = communicationUtils2;
         SafeContext safeContext2 = safeContext;
         obj = obj2;
         stance = stance2;
         num2 = num7;
         num3 = num6;
         longVal = longVal2;
         num4 = num5;
         List list3 = flag3 ? list : null;
         String str;
         if (list3 != null) {
            list2 = list3;
            num5 = num5;
            longVal2 = longVal2;
            num6 = num6;
            num7 = num7;
            stance2 = stance2;
            obj2 = obj2;
            safeContext = safeContext;
            communicationUtils2 = communicationUtils2;
            flag2 = false;
            String str2 = ", predicted splice frames " + CollectionsKt.joinToString(list2, ", ", "", "", -1, "...", null);
            communicationUtils = communicationUtils2;
            safeContext2 = safeContext;
            obj = obj2;
            stance = stance2;
            num2 = num7;
            num3 = num6;
            longVal = longVal2;
            num4 = num5;
            str = str2;
         } else {
            str = null;
         }

         if (str == null) {
            str = "";
         }

         communicationUtils.applyNext(
            safeContext2,
            "Certified continuous trajectory: "
               + obj
               + " -> "
               + stance
               + ", "
               + num2
               + " frames, "
               + num3
               + " attempts, "
               + longVal
               + " ms, "
               + num4
               + " continuous segment(s)"
               + str,
            "Pathing"
         );
      }
   }

   public final void apply(PublishedPath2 arg) {
      double dVal = this.qM.get_10().getAlt().getDoubleAlt();
      if (Math.abs(dVal) <= Double.MAX_VALUE && !(dVal <= 0.0)) {
         Rotation rot = arg.getAlt().getNext().getNext();
         int num = 0;
         int num2 = arg.getAlt().get().getInt();

         while (true) {
            if (num >= num2) {
               return;
            }

            SimulatedTrajectoryFrame simulatedTrajectoryFrame = (SimulatedTrajectoryFrame)CollectionsKt.getOrNull(arg.getAlt().getListMain(), num);
            if (simulatedTrajectoryFrame == null) {
               break;
            }

            MovementSimulationState movementSimulationState = simulatedTrajectoryFrame.getAlt();
            if (movementSimulationState == null) {
               break;
            }

            MovementSimulationState movementSimulationState2 = movementSimulationState;
            double dVal2 = Math.abs(Rotation.REF.computeDouble(movementSimulationState2.getNext().getDoubleNext() - rot.getDoubleNext()));
            MouseLook mouseLook = arg.getAlt().getAlt().getAlt();
            double dVal3 = mouseLook != null ? mouseLook.getDoubleNext() : 1.0E-6;
            if (dVal2 > dVal + dVal3) {
               Logger logger = Lambda.REF.getLogger();
               Object[] objArr = new Object[3];
               String str = "%.2f";
               Object[] objArr2 = new Object[]{dVal2};
               objArr2 = objArr2;
               String str2 = String.format(str, Arrays.copyOf(objArr2, objArr2.length));
               Intrinsics.checkNotNullExpressionValue(str2, "");
               objArr[0] = str2;
               str = "%.2f";
               objArr2 = new Object[]{dVal};
               objArr2 = objArr2;
               str2 = String.format(str, Arrays.copyOf(objArr2, objArr2.length));
               Intrinsics.checkNotNullExpressionValue(str2, "");
               objArr[1] = str2;
               objArr[2] = num;
               logger.warn("Pathing tape turn {}° exceeds cap {}° at frame {}", objArr);
               return;
            }

            rot = movementSimulationState2.getNext();
            num++;
         }
      }
   }

   public final void apply(PublishedPath2 arg, int i) {
      this.qM.get_11().apply(arg);
      this.qM.apply(new Replay(arg, new TrajectoryExecutionCursor(arg.getAlt(), i), false, 4, null));
      PlanningSession planningSession = this.qM.getExt().get();
      if (planningSession != null) {
         planningSession.apply(i, arg.getInt());
      }
   }

   @Nullable
   public final ExecutionDeviation compute(@NotNull SafeContext arg, @NotNull PublishedPath2 arg2, int i, int j) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      PathingSession pathingSession = this.qM;
      boolean flag = false;
      PlayerPhysicsProfile playerPhysicsProfile = pathingSession.compute(arg);
      if (!playerPhysicsProfile.matches(arg2.getAlt().getAlt())) {
         return new ExecutionDeviation.PhysicsProfile(arg2.getAlt().getAlt(), playerPhysicsProfile);
      }

      PlanningJourney planningJourney = this.qM.get_17();
      if (planningJourney != null) {
         PathingWorld pathingWorld = planningJourney.getSub();
         if (pathingWorld != null) {
            PathingWorld pathingWorld2 = pathingWorld;
            Replay replay = this.qM.get_14();
            Replay replay2;
            if (replay != null) {
               Replay replay3 = replay;
               Replay replay4 = replay3;
               boolean flag2 = false;
               replay2 = replay4.getMain() == arg2 ? replay3 : null;
            } else {
               replay2 = null;
            }

            Replay replay5 = replay2;
            long longVal = arg2.getAlt().getLong();
            long longVal2 = replay5 != null ? replay5.getLongAlt() : Long.MIN_VALUE;
            long longVal3 = Math.max(longVal, longVal2);
            longVal = pathingWorld2.getLongExtra();
            if (longVal <= longVal3) {
               return null;
            }

            Iterable items = pathingWorld2.computeList(longVal3);
            boolean flag3 = false;
            Iterator iter = items.iterator();

            while (true) {
               if (iter.hasNext()) {
                  Object obj = iter.next();
                  WorldMutation worldMutation = (WorldMutation)obj;
                  boolean flag4 = false;
                  if (!arg2.getAlt().matches(worldMutation, i, j)) {
                     continue;
                  }

                  Object obj2 = null;
                  obj2 = obj;
                  break;
               }

               Object obj2 = null;
               obj2 = null;
               break;
            }

            Object obj2 = null;
            WorldMutation worldMutation2 = (WorldMutation)obj2;
            if ((WorldMutation)obj2 == null) {
               return null;
            }

            WorldMutation worldMutation3 = worldMutation2;
            if (replay5 != null && TrajectoryPlan.matches(arg2.getAlt(), pathingWorld2.getNext(), i, j)) {
               replay5.apply(longVal);
               this.qM.get_11().updateNext();
               return null;
            }

            return new ExecutionDeviation.WorldChanged(arg2.getAlt().getLong(), worldMutation3);
         }
      }

      return null;
   }

   public static ExecutionDeviation compute(TapeAdmission arg, SafeContext arg2, PublishedPath2 arg3, int i, int j, int k, Object object) {
      if ((k & 4) != 0) {
         j = arg3.getAlt().get().getInt();
      }

      return arg.compute(arg2, arg3, i, j);
   }
}
