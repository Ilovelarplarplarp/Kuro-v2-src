package kuro.neo.pathing.session;

import java.util.Arrays;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kuro.neo.lambda.Lambda;
import kuro.neo.lambda.context.Automated;
import kuro.neo.lambda.context.AutomatedSafeContext;
import kuro.neo.lambda.context.SafeContext;
import kuro.neo.lambda.context.SafeContext4;
import kuro.neo.lambda.interaction.managers.interacting.InteractManager;
import kuro.neo.lambda.interaction.managers.rotating.Rotation;
import kuro.neo.lambda.util.CommunicationUtils;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.core.Stance2;
import kuro.neo.pathing.debug.PlanDump;
import kuro.neo.pathing.debug.ServerCorrections;
import kuro.neo.pathing.execution.ExecutionDeviation;
import kuro.neo.pathing.execution.ExecutionInputResult;
import kuro.neo.pathing.execution.ExecutionObservationResult;
import kuro.neo.pathing.execution.TrajectoryExecutionCursor;
import kuro.neo.pathing.physics.BlockUse;
import kuro.neo.pathing.physics.MovementSimulationInput;
import kuro.neo.pathing.physics.MovementSimulationState;
import kuro.neo.pathing.rollout.SimulatedTrajectoryFrame;
import kuro.neo.pathing.search.LegTouch;
import kuro.neo.pathing.search.PlanSegment2;
import kuro.neo.pathing.search.PublishedPath;
import kuro.neo.pathing.search.PublishedPath2;
import kuro.neo.pathing.search.TrajectoryPlan2;
import kuro.neo.pathing.world.snapshot.HazardRules;
import kuro.neo.pathing.world.snapshot.SnapshotSimulationEnvironment;
import kuro.neo.pathing.world.streaming.PathingWorld;
import net.minecraft.state.property.Properties;
import net.minecraft.state.property.Property;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;

public final class ExecutionDriver {
   @NotNull
   public static final ExecutionDriver.Companion mK = new ExecutionDriver.Companion();
   @NotNull
   public final PathingSession mL;
   @Deprecated
   public static final int mM = 8;

   public ExecutionDriver(@NotNull PathingSession arg) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      this.mL = arg;
   }

   public final void apply(@NotNull SafeContext arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      Replay replay = this.mL.get_14();
      if (replay != null) {
         Replay replay2 = replay;
         PlanningSession planningSession = this.mL.getExt().get();
         if (planningSession != null) {
            planningSession.apply(replay2.get().getInt());
         }

         if (replay2.get().check() && !this.matches(arg, replay2)) {
            this.applyMain(arg, replay2);
         } else {
            PublishedPath2 publishedPath2 = replay2.getNext();
            if (publishedPath2 != null) {
               PublishedPath2 publishedPath22 = publishedPath2;
               boolean flag = false;
               replay2.apply((PublishedPath2)null);
               TapeAdmission tapeAdmission = this.mL.getAux();
               boolean flag2 = false;
               tapeAdmission.applyMain(arg, publishedPath22);
            }

            replay = this.mL.get_14();
            if (replay != null) {
               Replay replay3 = replay;
               if (replay3.checkAlt()) {
                  PlanningLauncher planningLauncher = this.mL.getExt();
                  boolean flag3 = false;
                  if (planningLauncher.matches(arg, replay3)) {
                     this.applyMain(arg, replay3);
                     return;
                  }
               }

               PublishedPath2 publishedPath23 = replay3.getMain();
               TrajectoryExecutionCursor trajectoryExecutionCursor = replay3.get();
               if (!publishedPath23.check() && trajectoryExecutionCursor.getInt() >= publishedPath23.getAlt().getInt() && trajectoryExecutionCursor.getInt() < publishedPath23.getAlt().get().getInt()) {
                  this.applyNext(arg, replay3);
               } else if (replay3.check()) {
                  this.applyAlt(arg, replay3);
               } else {
                  if (trajectoryExecutionCursor.getInt() == 0 && publishedPath23.getAlt().getNext().getVec3dNext().horizontalLengthSquared() == 0.0) {
                     AlignmentController alignmentController = this.mL.getCore();
                     boolean flag4 = false;
                     if (alignmentController.matches(arg, publishedPath23)) {
                        return;
                     }
                  }

                  MovementSimulationState movementSimulationState = this.compute(arg, publishedPath23.getAlt(), trajectoryExecutionCursor.getInt());
                  this.apply(arg, publishedPath23, trajectoryExecutionCursor.getInt());
                  Integer numObj = replay3.getInteger();
                  if (numObj != null) {
                     int num = numObj.intValue();
                     boolean flag5 = false;
                     if (trajectoryExecutionCursor.getInt() >= num) {
                        ExecutionDeviation executionDeviation = replay3.getAlt();
                        if (executionDeviation == null) {
                           executionDeviation = new ExecutionDeviation.Protocol("repair deadline reached");
                        }

                        ExecutionDeviation executionDeviation2 = executionDeviation;
                        this.apply(arg, publishedPath23, trajectoryExecutionCursor.getInt(), executionDeviation2, movementSimulationState, false);
                        return;
                     }
                  }

                  TapeAdmission tapeAdmission2 = this.mL.getAux();
                  boolean flag6 = false;
                  ExecutionDeviation executionDeviation3 = tapeAdmission2.compute(arg, publishedPath23, trajectoryExecutionCursor.getInt(), this.computeInt(replay3));
                  if (executionDeviation3 != null) {
                     ExecutionDeviation executionDeviation4 = executionDeviation3;
                     flag6 = false;
                     this.apply(arg, replay3, trajectoryExecutionCursor.getInt(), executionDeviation4, movementSimulationState, false);
                  } else {
                     ExecutionInputResult executionInputResult = trajectoryExecutionCursor.compute(movementSimulationState);
                     if (executionInputResult instanceof ExecutionInputResult.Apply) {
                        this.mL.apply(((ExecutionInputResult.Apply)executionInputResult).get());
                        this.mL
                           .apply(
                              new PathingSession.State.Executing(
                                 ((ExecutionInputResult.Apply)executionInputResult).getIntAlt(), publishedPath23.getAlt().get().getInt(), this.mL.getIntAlt()
                              )
                           );
                        Rotation rot = ((ExecutionInputResult.Apply)executionInputResult).get().get();
                        if (rot != null) {
                           boolean flag7 = false;
                           boolean flag8 = false;
                           Rotation rot2 = null;
                           label107: {
                              rot2 = rot;
                              boolean flag9 = false;
                              if (!movementSimulationState.checkExtra()) {
                                 label104: {
                                    SimulatedTrajectoryFrame simulatedTrajectoryFrame = (SimulatedTrajectoryFrame)CollectionsKt.getOrNull(
                                       publishedPath23.getAlt().getListMain(), ((ExecutionInputResult.Apply)executionInputResult).getIntAlt()
                                    );
                                    if (simulatedTrajectoryFrame != null) {
                                       MovementSimulationState movementSimulationState2 = simulatedTrajectoryFrame.getAlt();
                                       if (movementSimulationState2 != null) {
                                          flag8 = movementSimulationState2.checkExtra();
                                          break label104;
                                       }
                                    }

                                    flag8 = false;
                                 }

                                 if (!flag8) {
                                    flag7 = false;
                                    break label107;
                                 }
                              }

                              flag7 = true;
                           }

                           boolean flag10 = flag7;
                           PathingSession pathingSession = this.mL;
                           double dVal = rot2.getDoubleNext();
                           Double dObj = rot2.getDouble();
                           double dVal2 = dObj.doubleValue();
                           double dVal3 = dVal;
                           PathingSession pathingSession2 = pathingSession;
                           boolean flag11 = false;
                           boolean flag12 = flag10 || publishedPath23.getAlt().check();
                           pathingSession2.apply(dVal3, flag12 ? dObj : null);
                        }
                     } else if (Intrinsics.areEqual(executionInputResult, ExecutionInputResult.Complete.REF)) {
                        this.applyNext(arg, replay3);
                     } else {
                        if (!(executionInputResult instanceof ExecutionInputResult.Rejected)) {
                           throw new NoWhenBranchMatchedException();
                        }

                        this.apply(arg, publishedPath23, ((ExecutionInputResult.Rejected)executionInputResult).getIntAlt(), ((ExecutionInputResult.Rejected)executionInputResult).getAlt(), movementSimulationState, false);
                        this.applyMain(arg, replay3);
                     }
                  }
               }
            }
         }
      }
   }

   public final void apply(@NotNull SafeContext arg, @NotNull Replay arg2, int i, @NotNull BlockUse arg3) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      if (!Intrinsics.areEqual(arg.getClientWorld().getBlockState(arg3.getBlockPos()).getOrEmpty((Property)Properties.OPEN).orElse(null), arg3.checkAlt())) {
         PlanningJourney planningJourney = this.mL.get_17();
         if (planningJourney != null) {
            planningJourney.apply(arg3.getBlockPos(), arg3.checkAlt());
         }

         Automated automated = this.mL.get_10();
         boolean flag = false;
         SafeContext safeContext = SafeContext.REF.get();
         InteractManager.Scheduled scheduled;
         if (safeContext == null) {
            scheduled = null;
         } else {
            Automated automated2 = automated;
            SafeContext safeContext2 = safeContext;
            AutomatedSafeContext automatedSafeContext = new AutomatedSafeContext(safeContext2, automated2);
            boolean flag2 = false;
            InteractManager interactManager = InteractManager.REF;
            boolean flag3 = false;
            scheduled = interactManager.compute(automatedSafeContext, this.mL, arg3.getBlockPos(), arg3.getDirectionAlt(), arg3.getVec3d());
         }

         InteractManager.Scheduled scheduled2 = scheduled;
         if (scheduled2 instanceof InteractManager.Scheduled.Refused) {
            this.apply(
               arg,
               arg2.getMain(),
               i,
               new ExecutionDeviation.Protocol("the use of " + arg3.getBlockPos() + " was refused: " + ((InteractManager.Scheduled.Refused)scheduled2).getText()),
               this.compute(arg, arg2.getMain().getAlt(), i),
               false
            );
         }
      }
   }

   public final void applyMain(SafeContext arg, Replay arg2) {
      Replay replay = this.mL.get_14();
      if (replay != null) {
         Replay replay2 = replay;
         if (replay2 != arg2 && replay2.get().getInt() == 0 && !replay2.get().check()) {
            this.apply(arg);
         }
      }
   }

   public final boolean matches(SafeContext arg, Replay arg2) {
      PublishedPath2 publishedPath2 = arg2.getMain();
      int num = arg2.get().getInt();
      MovementSimulationState movementSimulationState = this.compute(arg, publishedPath2.getAlt(), num + 1);
      arg2.apply(num, movementSimulationState);
      TapeAdmission tapeAdmission = this.mL.getAux();
      boolean flag = false;
      ExecutionDeviation executionDeviation = tapeAdmission.compute(arg, publishedPath2, num, this.computeInt(arg2));
      if (executionDeviation != null) {
         ExecutionDeviation executionDeviation2 = executionDeviation;
         flag = false;
         this.apply(arg, arg2, num, executionDeviation2, movementSimulationState, true);
         return false;
      }

      ExecutionObservationResult executionObservationResult = arg2.get().computeAlt(movementSimulationState);
      if (executionObservationResult instanceof ExecutionObservationResult.Rejected) {
         this.apply(arg, publishedPath2, ((ExecutionObservationResult.Rejected)executionObservationResult).getInt(), ((ExecutionObservationResult.Rejected)executionObservationResult).getAlt(), movementSimulationState, true);
         return false;
      }

      if (num < publishedPath2.getAlt().getListMain().size()) {
         Vec3d vec = publishedPath2.getAlt().getListMain().get(num).getAlt().getVec3d();
         WalkTelemetry walkTelemetry = this.mL.get_11();
         Vec3d vec2 = arg.getClientPlayerEntity().getEntityPos();
         Intrinsics.checkNotNullExpressionValue(vec2, "");
         walkTelemetry.apply(vec2, arg.getClientPlayerEntity().getEntityPos().distanceTo(vec));
      }

      if (executionObservationResult == ExecutionObservationResult.Complete.REF) {
         this.applyNext(arg, arg2);
         return false;
      } else {
         arg2.applyAlt(ServerCorrections.REF.getInt());
         return true;
      }
   }

   public final void applyNext(SafeContext arg, Replay arg2) {
      if (arg2.getMain().check()) {
         this.applyAlt(arg, arg2);
      } else {
         this.apply(arg, arg2);
      }
   }

   public final void apply(SafeContext arg, Replay arg2) {
      PublishedPath2 publishedPath2 = arg2.getMain();
      int num = arg2.get().getInt();
      this.mL
         .apply(
            "arrived",
            "reached " + publishedPath2.getCore() + " after " + publishedPath2.getAlt().get().getInt() + " frames",
            PlanDump.ExecutionTrace.REF
               .compute(publishedPath2.getAlt(), num, false, this.compute(arg, publishedPath2.getAlt(), num), CollectionsKt.toList((Iterable)arg2.getArrayDeque()))
         );
      this.mL.apply((Replay)null);
      this.mL.apply((MovementSimulationInput)null);
      this.mL.apply(new PathingSession.State.Complete(publishedPath2.getAlt().get().getInt(), this.mL.getIntAlt()));
      this.mL.applyAlt(true);
      WalkTelemetry walkTelemetry = this.mL.get_11();
      CommunicationUtils communicationUtils = CommunicationUtils.REF;
      Stance stance = publishedPath2.getCore();
      int num2 = publishedPath2.getAlt().get().getInt();
      int num3 = RangesKt.coerceAtLeast(publishedPath2.getInt(), 1);
      int num4 = walkTelemetry.getIntAlt();
      int num5 = walkTelemetry.getIntNext();
      String str = walkTelemetry.getIntExtra() > 0 ? ", recovered " + walkTelemetry.getIntExtra() + " time(s)" : "";
      String str2 = walkTelemetry.getIntCore() > 0 ? ", repaired " + walkTelemetry.getIntCore() + " time(s)" : "";
      String str3 = walkTelemetry.getIntSub() > 0 ? ", rejected " + walkTelemetry.getIntSub() : "";
      String str4 = "; max replay deviation %.2e";
      Object[] objArr = new Object[]{walkTelemetry.getDouble()};
      objArr = objArr;
      String str5 = String.format(str4, Arrays.copyOf(objArr, objArr.length));
      Intrinsics.checkNotNullExpressionValue(str5, "");
      communicationUtils.applyNext(
         arg,
         "Reached "
            + stance
            + ": "
            + num2
            + " frames, "
            + num3
            + " publication(s), "
            + num4
            + " adoption(s), "
            + num5
            + " hold(s)"
            + str
            + str2
            + str3
            + str5,
         "Pathing"
      );
      Logger logger = Lambda.REF.getLogger();
      Object[] objArr2 = new Object[7];
      objArr2[0] = publishedPath2.getAlt().get().getInt();
      String str6 = "%.0f";
      Object[] objArr3 = new Object[]{publishedPath2.getExtra().getDouble()};
      objArr3 = objArr3;
      String str7 = String.format(str6, Arrays.copyOf(objArr3, objArr3.length));
      Intrinsics.checkNotNullExpressionValue(str7, "");
      objArr2[1] = str7;
      String str8 = "%.2fx";
      objArr3 = new Object[]{publishedPath2.getDouble()};
      objArr3 = objArr3;
      String str9 = String.format(str8, Arrays.copyOf(objArr3, objArr3.length));
      Intrinsics.checkNotNullExpressionValue(str9, "");
      objArr2[2] = str9;
      objArr2[3] = publishedPath2.getIntNext();
      objArr2[4] = publishedPath2.getIntCore();
      objArr2[5] = publishedPath2.getIntExtra();
      objArr2[6] = walkTelemetry.getText();
      logger.info("Pathing tape profile: {} frames vs {} bound = {} optimal; {} standing still ({}%) in {} stop(s); {}", objArr2);
      Lambda.REF.getLogger().info("Pathing frames by movement: {}", publishedPath2.getText());
      Lambda.REF.getLogger().info("Pathing {}", publishedPath2.getTextAlt());
      this.mL.update();
   }

   public final void applyAlt(SafeContext arg, Replay arg2) {
      PublishedPath2 publishedPath2 = arg2.getMain();
      if (!arg2.check()) {
         arg2.apply(true);
         arg2.applyAlt(System.currentTimeMillis());
         this.mL.get_13().update();
         this.mL.get_11().update();
         PathingSession.apply(
            this.mL, "hold", "holding at the tape terminal after " + publishedPath2.getAlt().get().getInt() + " frames toward " + publishedPath2.getCore(), null, 4, null
         );
         CommunicationUtils.REF
            .applyNext(
               arg,
               "Holding at the tape terminal (" + publishedPath2.getAlt().get().getInt() + " frames) while the search continues toward " + publishedPath2.getCore() + ".",
               "Pathing"
            );
      }

      this.mL.apply(arg.getClientPlayerEntity().isTouchingWater() ? PathingSession.nm.get() : PathingSession.nm.getAlt());
      PlanningSession planningSession = this.mL.getExt().get();
      if (planningSession != null) {
         planningSession.apply(arg2.get().getInt());
      }

      PathingSession.apply(
         this.mL, ((SimulatedTrajectoryFrame)CollectionsKt.last(publishedPath2.getAlt().getListMain())).getAlt().getNext().getDoubleNext(), null, 2, null
      );
      this.mL.apply(new PathingSession.State.Executing(arg2.get().getInt(), publishedPath2.getAlt().get().getInt(), this.mL.getIntAlt()));
      if (this.mL.getExt().get() == null) {
         arg2.apply(false);
         PlanningLauncher planningLauncher = this.mL.getExt();
         boolean flag = false;
         planningLauncher.applyExtra(arg);
      }
   }

   public final int computeInt(Replay arg) {
      Integer numObj = arg.getInteger();
      return numObj != null ? numObj : arg.getMain().getAlt().get().getInt();
   }

   public final void apply(SafeContext arg, PublishedPath2 arg2, int i) {
      List list = this.mL.get_10().getList();

      for (LegTouch legTouch : arg2.getListNext()) {
         int num = legTouch.getInt();
         Stance stance = legTouch.getAlt();
         if (num > i) {
            break;
         }

         Stance stance2 = (Stance)CollectionsKt.getOrNull(list, this.mL.getInt());
         if (stance2 == null) {
            break;
         }

         Stance stance3 = stance2;
         if (Intrinsics.areEqual(stance, stance3) || Intrinsics.areEqual(stance, Stance2.compute(arg.getClientPlayerEntity(), stance3))) {
            PathingSession pathingSession = this.mL;
            int num2 = pathingSession.getInt();
            pathingSession.apply(num2 + 1);
            pathingSession = this.mL;
            num2 = pathingSession.getIntAlt();
            pathingSession.applyAlt(num2 + 1);
            int num3 = this.mL.getList().size();
            CommunicationUtils.REF
               .applyNext(
                  arg,
                  "Passed "
                     + stance
                     + " at frame "
                     + num
                     + (num3 > 0 ? ", " + num3 + " waypoint(s) before " + arg2.getCore() + "." : ", heading to " + arg2.getCore() + "."),
                  "Pathing"
               );
         }
      }
   }

   public final void apply(SafeContext arg, Replay arg2, int i, ExecutionDeviation arg3, MovementSimulationState arg4, boolean bl) {
      PublishedPath2 publishedPath2 = arg2.getMain();
      if (arg3 instanceof ExecutionDeviation.WorldChanged && this.mL.getExt().get() != null) {
         Integer numObj = publishedPath2.getAlt().computeInteger(((ExecutionDeviation.WorldChanged)arg3).get());
         Integer numObj2;
         if (numObj != null) {
            int num = numObj.intValue();
            boolean flag = false;
            numObj2 = PlanSegment2.computeInteger(publishedPath2.getAlt().getListAlt(), num, i, 8);
         } else {
            numObj2 = null;
         }

         Integer numObj3 = numObj2;
         if (numObj3 != null) {
            numObj2 = arg2.getInteger();
            boolean flag2;
            if (numObj2 != null) {
               int num2 = numObj2.intValue();
               boolean flag3 = false;
               flag2 = numObj3 >= num2;
            } else {
               flag2 = false;
            }

            if (!flag2) {
               arg2.apply(numObj3);
               arg2.apply(arg3);
               Lambda.REF
                  .getLogger()
                  .info("World changed under frame {} of the running tape; replaying to junction frame {} while the search repairs the tail", numObj, numObj3);
               return;
            }
         }
      }

      this.apply(arg, publishedPath2, i, arg3, arg4, bl);
   }

   public final void apply(
      @NotNull SafeContext arg, @NotNull PublishedPath2 arg2, int i, @NotNull ExecutionDeviation arg3, @NotNull MovementSimulationState arg4, boolean bl
   ) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      Intrinsics.checkNotNullParameter(arg4, "");
      if (!this.matches(arg, arg2, i, arg3, arg4, bl)) {
         PlanningJourney planningJourney;
         SnapshotSimulationEnvironment snapshotSimulationEnvironment;
         label64: {
            planningJourney = this.mL.get_17();
            if (planningJourney != null) {
               PathingWorld pathingWorld = planningJourney.getSub();
               if (pathingWorld != null) {
                  snapshotSimulationEnvironment = pathingWorld.getAlt();
                  break label64;
               }
            }

            snapshotSimulationEnvironment = null;
         }

         HazardRules hazardRules;
         label59: {
            if (planningJourney != null) {
               hazardRules = planningJourney.getAlt();
               if (hazardRules != null) {
                  break label59;
               }
            }

            hazardRules = HazardRules.vl.get();
         }

         String str;
         List list;
         label54: {
            str = PublishedPath.formatText(arg2, i, arg3, arg4, bl, snapshotSimulationEnvironment, hazardRules);
            Replay replay = this.mL.get_14();
            if (replay != null) {
               Replay replay2 = replay;
               Replay replay3 = replay2;
               boolean flag = false;
               Replay replay4 = replay3.getMain() == arg2 ? replay2 : null;
               if (replay4 != null) {
                  ArrayDeque arrayDeque = replay4.getArrayDeque();
                  if (arrayDeque != null) {
                     list = CollectionsKt.toList((Iterable)arrayDeque);
                     break label54;
                  }
               }
            }

            list = null;
         }

         if (list == null) {
            list = CollectionsKt.emptyList();
         }

         List list2 = list;
         this.mL.apply("divergence", str, PlanDump.ExecutionTrace.REF.compute(arg2.getAlt(), i, bl, arg4, list2));
         Replay replay5 = this.mL.get_14();
         if (replay5 != null && replay5.getMain() == arg2 && this.matches(replay5, i)) {
            CommunicationUtils.REF.applyNext(arg, "The server moved the body away on arrival at " + arg2.getCore() + ".", "Pathing");
            this.apply(arg, replay5);
         } else {
            PathingSession pathingSession = this.mL;
            boolean flag2 = false;
            ExecutionDeviation executionDeviation = arg3;
            if (executionDeviation instanceof ExecutionDeviation.WorldChanged) {
               PathingSession.apply(pathingSession, arg, str, true, false, 4, null);
            } else if (executionDeviation instanceof ExecutionDeviation.PhysicsProfile) {
               PathingSession.apply(pathingSession, arg, str, false, false, 4, null);
            } else {
               pathingSession.apply(arg, str);
            }
         }
      }
   }

   public final boolean matches(SafeContext arg, PublishedPath2 arg2, int i, ExecutionDeviation arg3, MovementSimulationState arg4, boolean bl) {
      if (!(arg3 instanceof ExecutionDeviation.Velocity) && !(arg3 instanceof ExecutionDeviation.Position)) {
         return false;
      }

      Replay replay = this.mL.get_14();
      if (replay != null) {
         Replay replay2 = replay;
         Replay replay3 = replay2;
         boolean flag = false;
         replay = replay3.getMain() == arg2 && replay3.getInteger() == null && !replay3.check() ? replay2 : null;
         if (replay != null) {
            Replay replay4 = replay;
            if (replay4.checkAlt() && !bl && i == 0) {
               return false;
            }

            PlanningJourney planningJourney = this.mL.get_17();
            if (planningJourney != null) {
               PathingWorld pathingWorld = planningJourney.getSub();
               if (pathingWorld != null) {
                  PathingWorld pathingWorld2 = pathingWorld;
                  if (!SafeContext4.matches(arg)) {
                     return false;
                  }

                  PublishedPath2 publishedPath2 = SafeContext4.compute(arg2, bl ? i + 1 : i, arg4, pathingWorld2.getNext(), pathingWorld2.getLongExtra());
                  if (publishedPath2 == null) {
                     return false;
                  }

                  PublishedPath2 publishedPath22 = publishedPath2;
                  this.mL.getExt().updateAlt();
                  this.mL.apply(new Replay(publishedPath22, new TrajectoryExecutionCursor(publishedPath22.getAlt(), 0, 2, null), true));
                  this.mL.get_11().apply(publishedPath22);
                  this.mL.get_11().updateAlt();
                  Logger logger = Lambda.REF.getLogger();
                  Object[] objArr = new Object[]{i, arg3, publishedPath22.getAlt().get().getInt()};
                  logger.debug("Pushed off frame {} ({}); replaying the remaining {} frames from the pushed state", objArr);
                  return true;
               }
            }

            return false;
         }
      }

      return false;
   }

   public final boolean matches(Replay arg, int i) {
      if (this.mL.getList().isEmpty() && ServerCorrections.REF.getInt() != arg.getIntAlt()) {
         PublishedPath2 publishedPath2 = arg.getMain();
         MovementSimulationState movementSimulationState;
         if (i == 0) {
            movementSimulationState = publishedPath2.getAlt().getNext();
         } else {
            SimulatedTrajectoryFrame simulatedTrajectoryFrame = (SimulatedTrajectoryFrame)CollectionsKt.getOrNull(publishedPath2.getAlt().getListMain(), i - 1);
            if (simulatedTrajectoryFrame == null) {
               return false;
            }

            movementSimulationState = simulatedTrajectoryFrame.getAlt();
            if (movementSimulationState == null) {
               return false;
            }
         }

         MovementSimulationState movementSimulationState2 = movementSimulationState;
         Stance stance = publishedPath2.getCore();
         return MathHelper.floor(movementSimulationState2.getVec3d().x) == stance.getIntExtra()
            && MathHelper.floor(movementSimulationState2.getVec3d().z) == stance.getInt()
            && Math.abs(movementSimulationState2.getVec3d().y - stance.getIntSub()) <= 1.0;
      } else {
         return false;
      }
   }

   @NotNull
   public final MovementSimulationState compute(@NotNull SafeContext arg, @NotNull TrajectoryPlan2 arg2, int i) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      return MovementSimulationState.REF.compute(arg.getClientPlayerEntity(), i > 0 && i <= arg2.get().getInt() && arg2.get().compute(i - 1).checkCore());
   }

   public static final class Companion {
      public Companion() {
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
