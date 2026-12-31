package kuro.neo.pathing.session;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kuro.neo.lambda.Lambda;
import kuro.neo.lambda.context.SafeContext;
import kuro.neo.lambda.util.CommunicationUtils;
import kuro.neo.lambda.util.player.MovementUtils;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.core.Stance2;
import kuro.neo.pathing.debug.PlanningDebugChannel;
import kuro.neo.pathing.physics.MovementSimulationInput;
import kuro.neo.pathing.physics.MovementSimulationState;
import kuro.neo.pathing.rollout.SimulatedTrajectoryFrame;
import kuro.neo.pathing.search.ExecutionFeedback;
import kuro.neo.pathing.search.PublishedPath2;
import kuro.neo.pathing.world.streaming.PathingWorld;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;

public final class PlanningLauncher {
   @NotNull
   public static final PlanningLauncher.Companion oW = new PlanningLauncher.Companion();
   @NotNull
   public final PathingSession oX;
   @Nullable
   public PlanningSession oY;
   public int oZ;
   @Nullable
   public PlanningJob pa;
   public boolean pb;
   @Nullable
   public String pc;
   public boolean pd;
   public long pe;
   @Nullable
   public PlanningSession pf;
   @Nullable
   public PublishedPath2 pg;
   public int ph;
   @Deprecated
   public static final double pi = 1.5;
   @Deprecated
   public static final int pj = 3;
   @Deprecated
   public static final long pk = 5000L;
   @Deprecated
   public static final int pl = 10;
   @Deprecated
   public static final int pm = 2;

   public PlanningLauncher(@NotNull PathingSession arg) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      this.oX = arg;
      this.ph = -1;
   }

   @Nullable
   public final PlanningSession get() {
      return this.oY;
   }

   public final int getInt() {
      return this.oZ;
   }

   @Nullable
   public final PlanningJob getAlt() {
      return this.pa;
   }

   public final boolean check() {
      return this.pb;
   }

   public final void apply(boolean bl) {
      this.pb = bl;
   }

   public final void updateAlt() {
      PlanningSession planningSession = this.oY;
      this.oY = null;
      if (planningSession != null) {
         planningSession.updateAlt();
      }

      this.update();
   }

   public final void update() {
      if (this.pf != null) {
         this.pf.updateAlt();
      }

      this.pf = null;
      this.pg = null;
      this.ph = -1;
   }

   public final boolean matches(@NotNull SafeContext arg, @NotNull Replay arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      int num = arg2.get().getInt();
      if (this.ph >= 0 && num >= this.ph) {
         PlanningSession planningSession = this.pf;
         PublishedPath2 publishedPath2 = this.pg;
         boolean flag2 = num == this.ph && publishedPath2 != null && Intrinsics.areEqual(publishedPath2.getAlt().getNext(), this.compute(arg2, num));
         if (flag2) {
            this.pf = null;
            this.pg = null;
            this.ph = -1;
            if (planningSession != null) {
               this.oY = planningSession;
               this.pa = planningSession.get();
               planningSession.update();
            }

            TapeAdmission tapeAdmission = this.oX.getAux();
            boolean flag3 = false;
            tapeAdmission.applyNext(arg, publishedPath2);
            return true;
         }

         this.update();
      }

      int num2 = num + 10;
      if (this.ph < 0 && num >= 2 && (num - 2) % 10 == 0 && num2 < arg2.getMain().getAlt().get().getInt()) {
         this.apply(arg, arg2, num2);
      }

      return false;
   }

   public final MovementSimulationState compute(Replay arg, int i) {
      return MovementSimulationState.compute(
         arg.getMain().getAlt().getListMain().get(i - 1).getAlt(),
         null,
         null,
         null,
         null,
         false,
         false,
         false,
         false,
         0,
         null,
         false,
         false,
         false,
         null,
         0,
         false,
         false,
         0.0,
         false,
         false,
         false,
         0,
         null,
         8388575,
         null
      );
   }

   public final void apply(SafeContext arg, Replay arg2, int i) {
      PlanningPreparationResult planningPreparationResult = Stance2.compute(arg.getClientPlayerEntity(), this.oX.get_10(), this.oX.getEx(), this.oX.getList(), this.compute(arg2, i));
      PlanningPreparationResult.Ready ready = planningPreparationResult instanceof PlanningPreparationResult.Ready ? (PlanningPreparationResult.Ready)planningPreparationResult : null;
      if ((planningPreparationResult instanceof PlanningPreparationResult.Ready ? (PlanningPreparationResult.Ready)planningPreparationResult : null) != null) {
         PlanningPreparation planningPreparation = ready.getAlt();
         if (planningPreparation != null) {
            PlanningPreparation planningPreparation2 = planningPreparation;
            PlanningJourney planningJourney = this.oX.get_17();
            if (planningJourney != null) {
               PlanningJourney planningJourney2 = planningJourney;
               PlanningJourney planningJourney3 = planningJourney2;
               boolean flag2 = false;
               PlanningJourney planningJourney4 = planningJourney3.matches(planningPreparation2) ? planningJourney2 : null;
               if (planningJourney4 != null) {
                  PlanningJourney planningJourney5 = planningJourney4;
                  this.update();
                  PlanningSession planningSession = new PlanningSession(false);
                  this.pf = planningSession;
                  this.ph = i;
                  this.apply(arg, planningSession, planningPreparation2, planningJourney5, true);
                  return;
               }
            }

            return;
         }
      }
   }

   public final void updateNext() {
      this.updateAlt();
      this.pc = null;
      this.pd = false;
   }

   public final void updateMain() {
      this.oZ = 0;
   }

   public final void applyNext(@NotNull SafeContext arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      this.oX.apply(PathingSession.nm.getAlt());
      this.updateAlt();
      boolean flag2 = this.pb;
      boolean flag3 = false;
      this.pb = false;
      boolean flag4 = flag2;
      PathingRequest pathingRequest = this.oX.get_10();
      PlanningSession planningSession = new PlanningSession(false, 1, null);
      this.oY = planningSession;
      this.oX.getCore().apply((double)MovementUtils.REF.computeFloat(arg.getClientPlayerEntity()));
      this.applyAlt(arg);
      this.applyMain(arg);
      PathingSession pathingSession = this.oX;
      Rehearsal rehearsal = this.oX.get_16();
      PathingSession.State state;
      if (rehearsal != null) {
         Rehearsal rehearsal2 = rehearsal;
         PathingSession pathingSession2 = pathingSession;
         boolean flag5 = false;
         PathingSession.State.Rehearsing rehearsing = new PathingSession.State.Rehearsing(this.oX.getText(), rehearsal2.getListAlt().size(), rehearsal2.getInteger(), false);
         pathingSession = pathingSession2;
         state = rehearsing;
      } else {
         state = new PathingSession.State.Planning(this.oX.getText());
      }

      pathingSession.apply(state);
      PlanningDebugChannel.REF
         .apply(
            PlanningDebugChannel.REF.checkMain() || pathingRequest.getSub().checkNext() && (pathingRequest.getSub().check_16() || pathingRequest.getSub().checkEx()),
            new PlanningDebugChannel.GraphViewLimits(pathingRequest.getSub().getDouble(), pathingRequest.getSub().getIntAlt(), pathingRequest.getSub().getIntNext())
         );
      PlanningPreparationResult planningPreparationResult = Stance2.compute(arg.getClientPlayerEntity(), pathingRequest, this.oX.getEx(), this.oX.getList(), null, 16, null);
      if (planningPreparationResult instanceof PlanningPreparationResult.Ready) {
         PlanningJourney planningJourney = null;
         PlanningPreparation planningPreparation = null;
         label62: {
            planningPreparation = ((PlanningPreparationResult.Ready)planningPreparationResult).getAlt();
            PathingSession pathingSession3 = this.oX;
            PathingSession pathingSession4 = this.oX;
            boolean flag6 = false;
            boolean flag7 = pathingSession3.matchesAlt(arg);
            pathingSession4.apply(flag7 ? new PathingSession.AfloatStart(planningPreparation.getMain(), arg.getClientPlayerEntity().age) : null);
            pathingSession3 = this.oX;
            flag6 = false;
            pathingSession3.applyMain(arg);
            PlanningJourney planningJourney2 = this.oX.get_17();
            if (planningJourney2 != null) {
               PlanningJourney planningJourney3 = planningJourney2;
               PlanningJourney planningJourney4 = planningJourney3;
               boolean flag8 = false;
               planningJourney = planningJourney4.matches(planningPreparation) ? planningJourney3 : null;
               if (planningJourney != null) {
                  break label62;
               }
            }

            SafeContext safeContext = arg;
            boolean flag9 = false;
            PlanningJourney planningJourney5 = this.oX.get_17();
            if (planningJourney5 != null) {
               planningJourney5.update();
            }

            PlanningJourney planningJourney6 = PlanningJourney.oN.compute(planningPreparation, safeContext.getClientPlayerEntity());
            PlanningJourney planningJourney7 = planningJourney6;
            boolean flag10 = false;
            this.oX.apply(planningJourney7);
            planningJourney = planningJourney6;
         }

         PlanningJourney planningJourney8 = planningJourney;
         this.apply(arg, planningSession, planningPreparation, planningJourney8, flag4);
         this.oX.updateNext();
      } else if (planningPreparationResult instanceof PlanningPreparationResult.Failed) {
         PathingSession pathingSession5 = this.oX;
         boolean flag11 = false;
         pathingSession5.applyAlt(arg, ((PlanningPreparationResult.Failed)planningPreparationResult).getTextAlt());
      } else {
         throw new NoWhenBranchMatchedException();
      }
   }

   public final void applyAlt(SafeContext arg) {
      List list = this.oX.get_10().getList();

      for (int num = this.oX.getInt() - 2; -1 < num; num--) {
         Stance stance = Stance2.compute(arg.getClientPlayerEntity(), (Stance)list.get(num));
         if (this.matches(arg, stance)) {
            PathingSession pathingSession = this.oX;
            pathingSession.applyAlt(pathingSession.getIntAlt() - (this.oX.getInt() - (num + 1)));
            this.oX.apply(num + 1);
            CommunicationUtils.REF
               .applyNext(
                  arg,
                  "Back at waypoint " + stance + "; " + this.oX.getList().size() + " waypoint(s) again before " + this.oX.get_10().getNext() + ".",
                  "Pathing"
               );
            return;
         }
      }
   }

   public final void applyMain(SafeContext arg) {
      List list = this.oX.get_10().getList();

      while (this.oX.getInt() < list.size()) {
         Stance stance = Stance2.compute(arg.getClientPlayerEntity(), (Stance)list.get(this.oX.getInt()));
         if (!this.matches(arg, stance)) {
            break;
         }

         PathingSession pathingSession = this.oX;
         int num = pathingSession.getInt();
         pathingSession.apply(num + 1);
         pathingSession = this.oX;
         num = pathingSession.getIntAlt();
         pathingSession.applyAlt(num + 1);
         CommunicationUtils.REF.applyNext(arg, "Standing at waypoint " + stance + "; continuing past it.", "Pathing");
      }
   }

   public final boolean matches(SafeContext arg, Stance arg2) {
      return Math.hypot(
               arg.getClientPlayerEntity().getEntityPos().x - (arg2.getIntExtra() + 0.5), arg.getClientPlayerEntity().getEntityPos().z - (arg2.getInt() + 0.5)
            )
            <= 1.5
         && Math.abs(arg.getClientPlayerEntity().getEntityPos().y - arg2.getIntSub()) <= 1.0;
   }

   public final void applyAlt(SafeContext arg, PlanningSession arg2, PathPlanResult arg3, Throwable throwable) {
      if (this.oX.checkNext() && this.oY == arg2) {
         if (throwable != null) {
            Lambda.REF.getLogger().error("Pathing worker failed while expanding the trajectory", throwable);
            PathingSession pathingSession = this.oX;
            boolean flag2 = false;
            pathingSession.applyAlt(arg, "trajectory expansion crashed: " + this.formatText(throwable));
         } else {
            Rehearsal rehearsal = this.oX.get_16();
            if (rehearsal != null) {
               Rehearsal rehearsal2 = rehearsal;
               boolean flag3 = false;
               this.oY = null;
               if (!rehearsal2.checkAlt()) {
                  if (arg3 == null) {
                     String str = "Required value was null.";
                     throw new IllegalStateException(str.toString());
                  }

                  this.apply(arg, rehearsal2, arg3);
               }
            } else {
               if (arg3 == null) {
                  String str2 = "Required value was null.";
                  throw new IllegalStateException(str2.toString());
               }

               PathPlanResult pathPlanResult = arg3;
               if (pathPlanResult instanceof PathPlanResult.Planned) {
                  TapeAdmission tapeAdmission = this.oX.getAux();
                  boolean flag4 = false;
                  tapeAdmission.applyMain(arg, ((PathPlanResult.Planned)pathPlanResult).getAlt());
               } else if (pathPlanResult instanceof PathPlanResult.Failed) {
                  if (((PathPlanResult.Failed)pathPlanResult).check()) {
                     this.pe = System.currentTimeMillis() + 5000L;
                  }

                  if (this.oX.get_14() != null) {
                     this.pc = ((PathPlanResult.Failed)pathPlanResult).getText();
                     this.pd = ((PathPlanResult.Failed)pathPlanResult).check();
                     this.oX.get_13().update();
                     Lambda.REF
                        .getLogger()
                        .info("Planning session dead-ended mid-walk ({}); planning the successor now", ((PathPlanResult.Failed)pathPlanResult).getText());
                     this.applySub(arg);
                  } else if (((PathPlanResult.Failed)pathPlanResult).check()) {
                     this.oY = null;
                     this.pb = true;
                     Lambda.REF
                        .getLogger()
                        .info("Planning dead-ended before motion with mobs on the route ({}); planning through them", ((PathPlanResult.Failed)pathPlanResult).getText());
                     PathingSession pathingSession2 = this.oX;
                     boolean flag5 = false;
                     pathingSession2.apply(arg);
                  } else {
                     label62: {
                        if (this.oZ < 3) {
                           boolean flag6;
                           label59: {
                              PlanningJourney planningJourney = this.oX.get_17();
                              if (planningJourney != null) {
                                 PathingWorld pathingWorld = planningJourney.getSub();
                                 if (pathingWorld != null) {
                                    flag6 = pathingWorld.getLongExtra() == arg2.getLongAlt();
                                    break label59;
                                 }
                              }

                              flag6 = false;
                           }

                           if (!flag6) {
                              int num = this.oZ++;
                              this.oY = null;
                              Logger logger = Lambda.REF.getLogger();
                              Object[] objArr = new Object[]{((PathPlanResult.Failed)pathPlanResult).getText(), this.oZ, 3};
                              logger.info("Planning dead-ended before motion ({}); retrying ({}/{})", objArr);
                              PathingSession pathingSession3 = this.oX;
                              boolean flag7 = false;
                              pathingSession3.apply(arg);
                              break label62;
                           }
                        }

                        PathingSession pathingSession4 = this.oX;
                        boolean flag8 = false;
                        pathingSession4.applyAlt(arg, ((PathPlanResult.Failed)pathPlanResult).getText());
                     }
                  }
               } else {
                  if (!Intrinsics.areEqual(pathPlanResult, PathPlanResult.Cancelled.mQ)) {
                     throw new NoWhenBranchMatchedException();
                  }

                  PathingSession pathingSession5 = this.oX;
                  boolean flag9 = false;
                  pathingSession5.applyAlt(arg, "planning was cancelled");
               }

               if (this.oY == arg2) {
                  this.oY = null;
               }
            }
         }
      }
   }

   public final void apply(SafeContext arg, Rehearsal arg2, PathPlanResult arg3) {
      arg2.apply(true);
      PublishedPath2 publishedPath2 = arg2.get();
      if (publishedPath2 == null) {
         String str;
         label26: {
            PathPlanResult.Failed failed = arg3 instanceof PathPlanResult.Failed ? (PathPlanResult.Failed)arg3 : null;
            if ((arg3 instanceof PathPlanResult.Failed ? (PathPlanResult.Failed)arg3 : null) != null) {
               str = failed.getText();
               if (str != null) {
                  break label26;
               }
            }

            str = "the rehearsal found no complete tape";
         }

         String str2 = str;
         PathingSession pathingSession = this.oX;
         boolean flag2 = false;
         pathingSession.applyAlt(arg, str2);
      } else {
         arg2.apply("converged");
         this.oX.apply(new PathingSession.State.Rehearsing(this.oX.getText(), arg2.getListAlt().size(), publishedPath2.getAlt().get().getInt(), true));
         RehearsalPoint rehearsalPoint = (RehearsalPoint)CollectionsKt.firstOrNull(arg2.getListAlt());
         int num = rehearsalPoint != null ? rehearsalPoint.getInt() : publishedPath2.getAlt().get().getInt();
         CommunicationUtils.REF.applyNext(arg, "Plan ready: " + publishedPath2.getAlt().get().getInt() + " frames (spine " + num + "); `path go` walks it.", "Pathing");
         if (arg2.checkNext()) {
            PathingSession pathingSession2 = this.oX;
            boolean flag3 = false;
            pathingSession2.applyNext(arg);
         }
      }
   }

   public final void apply(SafeContext arg, PlanningSession arg2, RehearsalPoint arg3, PublishedPath2 arg4) {
      Rehearsal rehearsal = this.oX.get_16();
      if (this.oX.checkNext() && arg2 == this.oY && rehearsal != null) {
         if (rehearsal.matches(arg3, arg4) && !rehearsal.checkAlt()) {
            this.oX.get_11().apply(arg4);
            this.oX.apply(new PathingSession.State.Rehearsing(this.oX.getText(), rehearsal.getListAlt().size(), arg4.getAlt().get().getInt(), false));
            if (rehearsal.getListAlt().size() == 1) {
               CommunicationUtils communicationUtils = CommunicationUtils.REF;
               String str = "Rehearsal spine: " + arg4.getAlt().get().getInt() + " frames in %.1f s; refining, `path go` walks the best plan so far.";
               Object[] objArr = new Object[]{arg3.getLongAlt() / 1000.0};
               objArr = objArr;
               String str2 = String.format(str, Arrays.copyOf(objArr, objArr.length));
               Intrinsics.checkNotNullExpressionValue(str2, "");
               communicationUtils.applyNext(arg, str2, "Pathing");
            }

            if (rehearsal.checkNext()) {
               PathingSession pathingSession = this.oX;
               boolean flag2 = false;
               pathingSession.applyNext(arg);
            }
         }
      }
   }

   public final void apply(PlanningSession arg, String string) {
      if (arg == this.oY) {
         Rehearsal rehearsal = this.oX.get_16();
         if (rehearsal != null) {
            rehearsal.apply(string);
         }
      }
   }

   public final void applyExtra(@NotNull SafeContext arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      if (this.ph >= 0) {
         this.update();
      }

      String str = this.pc;
      boolean flag2 = this.pd;
      this.pc = null;
      this.pd = false;
      if (str != null && !flag2 && this.oZ >= 3) {
         PathingSession pathingSession = this.oX;
         boolean flag3 = false;
         pathingSession.applyAlt(arg, "planning kept dead-ending: " + str);
      } else {
         if (str != null && !flag2) {
            int num = this.oZ++;
         }

         Replay replay = this.oX.get_14();
         if (replay != null) {
            Replay replay2 = replay;
            Replay replay3 = replay2;
            boolean flag4 = false;
            replay = replay3.check() ? replay2 : null;
            if (replay != null) {
               replay3 = replay;
               flag4 = false;
               Logger logger = Lambda.REF.getLogger();
               String str2 = "Held {} ms at the tape terminal; the session refused {} offered tape(s){}";
               Object[] objArr = new Object[]{System.currentTimeMillis() - replay3.getLong(), replay3.getInt(), null};
               Object[] objArr2 = objArr;
               byte byteVal = 2;
               String str3 = replay3.getText();
               if (str3 != null) {
                  String str4 = str3;
                  byte byteVal2 = 2;
                  Object[] objArr3 = objArr;
                  String str5 = "Held {} ms at the tape terminal; the session refused {} offered tape(s){}";
                  Logger logger2 = logger;
                  boolean flag5 = false;
                  String str6 = ", the last because " + str4;
                  logger = logger2;
                  str2 = str5;
                  objArr2 = objArr3;
                  byteVal = byteVal2;
                  str3 = str6;
               } else {
                  str3 = null;
               }

               if (str3 == null) {
                  str3 = "";
               }

               objArr2[byteVal] = str3;
               logger.info(str2, objArr);
            }
         }

         this.oX.apply((Replay)null);
         this.oX.apply((MovementSimulationInput)null);
         PlanningSession planningSession = this.pf;
         PublishedPath2 publishedPath2 = this.pg;
         this.pf = null;
         this.pg = null;
         if (planningSession != null) {
            this.oY = planningSession;
            this.pa = planningSession.get();
            planningSession.update();
            Lambda.REF.getLogger().info("Continuing with the successor search planned during replay");
         }

         if (publishedPath2 != null) {
            TapeAdmission tapeAdmission = this.oX.getAux();
            boolean flag6 = false;
            tapeAdmission.apply(arg, publishedPath2);
         } else if (planningSession != null) {
            this.oX.apply(new PathingSession.State.Planning(this.oX.getText()));
         } else {
            PathingSession pathingSession2 = this.oX;
            boolean flag7 = false;
            pathingSession2.apply(arg);
         }
      }
   }

   public final void apply(@NotNull SafeContext arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      this.update();
      if (this.oY == null && this.oX.get_14() != null) {
         this.applySub(arg);
      }
   }

   public final void applySub(@NotNull SafeContext arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      if (this.pf == null && this.pg == null) {
         Replay replay = this.oX.get_14();
         if (replay != null) {
            PublishedPath2 publishedPath2 = replay.getMain();
            if (publishedPath2 != null) {
               PublishedPath2 publishedPath22 = publishedPath2;
               SimulatedTrajectoryFrame simulatedTrajectoryFrame = (SimulatedTrajectoryFrame)CollectionsKt.lastOrNull(publishedPath22.getAlt().getListMain());
               if (simulatedTrajectoryFrame != null) {
                  MovementSimulationState movementSimulationState = simulatedTrajectoryFrame.getAlt();
                  if (movementSimulationState != null) {
                     MovementSimulationState movementSimulationState2 = movementSimulationState;
                     PathingRequest pathingRequest = this.oX.get_10();
                     PlanningPreparationResult planningPreparationResult = Stance2.compute(arg.getClientPlayerEntity(), pathingRequest, this.oX.getEx(), this.oX.getList(), movementSimulationState2);
                     if (planningPreparationResult instanceof PlanningPreparationResult.Ready) {
                        PlanningPreparation planningPreparation = ((PlanningPreparationResult.Ready)planningPreparationResult).getAlt();
                        PlanningJourney planningJourney = this.oX.get_17();
                        if (planningJourney != null) {
                           PlanningJourney planningJourney2 = planningJourney;
                           PlanningJourney planningJourney3 = planningJourney2;
                           boolean flag2 = false;
                           PlanningJourney planningJourney4 = planningJourney3.matches(planningPreparation) ? planningJourney2 : null;
                           if (planningJourney4 != null) {
                              PlanningJourney planningJourney5 = planningJourney4;
                              PlanningSession planningSession = new PlanningSession(false);
                              this.pf = planningSession;
                              this.apply(arg, planningSession, planningPreparation, planningJourney5, true);
                              return;
                           }
                        }

                        return;
                     }

                     if (planningPreparationResult instanceof PlanningPreparationResult.Failed) {
                        Lambda.REF.getLogger().info("Successor planning declined: {}", ((PlanningPreparationResult.Failed)planningPreparationResult).getTextAlt());
                        return;
                     }

                     throw new NoWhenBranchMatchedException();
                  }
               }

               return;
            }
         }
      }
   }

   public final void apply(SafeContext arg, PlanningSession arg2, PublishedPath2 arg3, boolean bl) {
      if (this.oX.checkNext()) {
         if (arg2 == this.pf) {
            this.pg = arg3;
         } else if (arg2 == this.oY) {
            if (this.oX.get_14() != null && bl) {
               TapeAdmission tapeAdmission = this.oX.getAux();
               boolean flag2 = false;
               tapeAdmission.applyMain(arg, arg3);
            } else if (this.oX.get_14() == null && this.oX.getCore().get() != null) {
               this.oX.getCore().apply(arg3);
            } else if (this.oX.get_14() == null && !bl) {
               TapeAdmission tapeAdmission2 = this.oX.getAux();
               boolean flag3 = false;
               tapeAdmission2.apply(arg, arg3);
            } else {
               arg2.apply(arg3.getInt());
            }
         }
      }
   }

   public final void apply(SafeContext arg, PlanningSession arg2, PathPlanResult arg3, Throwable throwable) {
      if (this.oX.checkNext()) {
         if (arg2 != this.pf) {
            this.applyAlt(arg, arg2, arg3, throwable);
         } else {
            if (throwable == null && arg3 instanceof PathPlanResult.Planned) {
               this.pg = ((PathPlanResult.Planned)arg3).getAlt();
            }

            this.pf = null;
         }
      }
   }

   public final void apply(SafeContext arg, PlanningSession arg2, PlanningPreparation arg3, PlanningJourney arg4, boolean bl) {
      arg2.applyAlt(arg4.getSub().getLongExtra());
      Function0 function0 = () -> matches(arg2);
      ExecutionFeedback executionFeedback = arg2;
      Function2 fn2 = (path, flag) -> computeUnit(arg, this, arg2, (PublishedPath2)path, (Boolean)flag);
      Rehearsal rehearsal = this.oX.get_16();
      Function2 fn22 = fn2;
      ExecutionFeedback executionFeedback2 = executionFeedback;
      Function0 function02 = function0;
      PlanningJourney planningJourney = arg4;
      PlanningPreparation planningPreparation = arg3;
      boolean flag2 = false;
      boolean flag3 = arg2 == this.oY;
      Rehearsal rehearsal2 = flag3 ? rehearsal : null;
      Function2 fn23 = (pt, path) -> computeUnit(arg, this, arg2, (RehearsalPoint)pt, (PublishedPath2)path);
      Function1 fn = (msg) -> computeUnit(this, arg2, (String)msg);
      boolean flag4 = System.currentTimeMillis() < this.pe;
      boolean flag5 = bl;
      Function1 fn3 = fn;
      Function2 fn24 = fn23;
      Rehearsal rehearsal3 = rehearsal2;
      Function2 fn25 = fn22;
      ExecutionFeedback executionFeedback3 = executionFeedback2;
      Function0 function03 = function02;
      PlanningJourney planningJourney2 = planningJourney;
      PlanningPreparation planningPreparation2 = planningPreparation;
      PlanningJob planningJob = new PlanningJob(planningPreparation2, planningJourney2, function03, executionFeedback3, fn25, rehearsal3, fn24, fn3, flag5, flag4);
      arg2.apply(planningJob);
      if (arg2 == this.oY) {
         this.pa = planningJob;
      }

      planningJob.getCompletableFuture().whenCompleteAsync((res, err) -> computeUnit(this, arg, arg2, res, err), (Executor)arg.getMinecraftClient());
   }

   public final String formatText(Throwable throwable) {
      Throwable err2 = throwable;

      while (err2.getCause() != null && err2.getCause() != err2) {
         Throwable err3 = err2.getCause();
         Intrinsics.checkNotNull(err3);
         err2 = err3;
      }

      String str = err2.getMessage();
      if (str == null) {
         str = Reflection.getOrCreateKotlinClass(err2.getClass()).getSimpleName();
         if (str == null) {
            str = "unknown error";
         }
      }

      return str;
   }

   public static final boolean matches(PlanningSession arg) {
      return arg.check();
   }

   public static final void apply(PlanningLauncher arg, SafeContext arg2, PlanningSession arg3, PublishedPath2 arg4, boolean bl) {
      arg.apply(arg2, arg3, arg4, bl);
   }

   public static final Unit computeUnit(SafeContext arg, PlanningLauncher arg2, PlanningSession arg3, PublishedPath2 arg4, boolean bl) {
      Intrinsics.checkNotNullParameter(arg4, "");
      arg.getMinecraftClient().execute(() -> apply(arg2, arg, arg3, arg4, bl));
      return Unit.INSTANCE;
   }

   public static final void apply(PlanningLauncher arg, SafeContext arg2, PlanningSession arg3, RehearsalPoint arg4, PublishedPath2 arg5) {
      arg.apply(arg2, arg3, arg4, arg5);
   }

   public static final Unit computeUnit(SafeContext arg, PlanningLauncher arg2, PlanningSession arg3, RehearsalPoint arg4, PublishedPath2 arg5) {
      arg.getMinecraftClient().execute(() -> apply(arg2, arg, arg3, arg4, arg5));
      return Unit.INSTANCE;
   }

   public static final Unit computeUnit(PlanningLauncher arg, PlanningSession arg2, String string) {
      Intrinsics.checkNotNullParameter(string, "");
      arg.apply(arg2, string);
      return Unit.INSTANCE;
   }

   public static final Unit computeUnit(PlanningLauncher arg, SafeContext arg2, PlanningSession arg3, PathPlanResult arg4, Throwable throwable) {
      arg.apply(arg2, arg3, arg4, throwable);
      return Unit.INSTANCE;
   }

   public static final void apply(Function2 function2, Object object, Object object2) {
      function2.invoke(object, object2);
   }

   public static final class Companion {
      public Companion() {
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
