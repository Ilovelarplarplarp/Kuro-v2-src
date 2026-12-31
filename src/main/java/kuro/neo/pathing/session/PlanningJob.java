package kuro.neo.pathing.session;

import java.nio.file.Path;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.random.RandomKt;
import kuro.neo.lambda.Lambda;
import kuro.neo.pathing.actions.MotionConstraints;
import kuro.neo.pathing.actions.TrajectoryDecision;
import kuro.neo.pathing.coarse.CoarsePlanner;
import kuro.neo.pathing.coarse.CoarseRoutePlan;
import kuro.neo.pathing.coarse.CoarseRoutePlan2;
import kuro.neo.pathing.coarse.SpeedClass;
import kuro.neo.pathing.coarse.SwitchableValueField;
import kuro.neo.pathing.core.PathingSection;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.debug.ImprovementDiff;
import kuro.neo.pathing.debug.PlanDump;
import kuro.neo.pathing.debug.PlanningDebugChannel;
import kuro.neo.pathing.physics.MovementSimulationState;
import kuro.neo.pathing.physics.PlayerPhysicsProfile;
import kuro.neo.pathing.rollout.TrajectoryDiagnostic;
import kuro.neo.pathing.rollout.TrajectoryRollout;
import kuro.neo.pathing.search.CandidatePath;
import kuro.neo.pathing.search.ExecutionFeedback;
import kuro.neo.pathing.search.MotionPlanResult;
import kuro.neo.pathing.search.PlanImprover;
import kuro.neo.pathing.search.PlanLeg;
import kuro.neo.pathing.search.PlanRefiner;
import kuro.neo.pathing.search.PlanSegment;
import kuro.neo.pathing.search.PublishedPath2;
import kuro.neo.pathing.search.SearchConfig;
import kuro.neo.pathing.search.SearchStats;
import kuro.neo.pathing.search.SearchTreeView;
import kuro.neo.pathing.search.VirtualPacing;
import kuro.neo.pathing.world.snapshot.CellEdit;
import kuro.neo.pathing.world.snapshot.SnapshotSimulationEnvironment;
import kuro.neo.pathing.world.store.TerrainRecorder;
import kuro.neo.pathing.world.streaming.PathingWorld;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;

public final class PlanningJob {
   @NotNull
   public static final PlanningJob.Companion oj = new PlanningJob.Companion();
   @NotNull
   public final PlanningPreparation ok;
   @NotNull
   public final PlanningJourney ol;
   @NotNull
   public final Function0<Boolean> om;
   @NotNull
   public final ExecutionFeedback on;
   @NotNull
   public final Function2<PublishedPath2, Boolean, Unit> oo;
   @Nullable
   public final Rehearsal op;
   @NotNull
   public final Function2<RehearsalPoint, PublishedPath2, Unit> oq;
   @NotNull
   public final Function1<String, Unit> or;
   public final boolean os;
   public final boolean ot;
   @NotNull
   public final PathingWorld ou;
   @NotNull
   public final CoarseService ov;
   public final int ow;
   @NotNull
   public final SnapshotSimulationEnvironment ox;
   @NotNull
   public final Stance oy;
   @NotNull
   public final Stance oz;
   @NotNull
   public volatile String oA;
   public volatile long oB;
   @Nullable
   public volatile SearchStats ref;
   public volatile long oC;
   public volatile int oD;
   @NotNull
   public final PlanningJob.SearchProbe oE;
   @NotNull
   public static final long[] oF;
   @Deprecated
   public static final int oG = 60;
   @Deprecated
   public static final int oH = 100;
   @Deprecated
   public static final long oI = 600000L;
   @NotNull
   public static final ExecutorService oJ;
   @NotNull
   public static final ExecutorService oK;

   public PlanningJob(
      @NotNull PlanningPreparation arg,
      @NotNull PlanningJourney arg2,
      @NotNull Function0<Boolean> function0,
      @NotNull ExecutionFeedback arg3,
      @NotNull Function2<? super PublishedPath2, ? super Boolean, Unit> function2,
      @Nullable Rehearsal arg4,
      @NotNull Function2<? super RehearsalPoint, ? super PublishedPath2, Unit> function22,
      @NotNull Function1<? super String, Unit> function1,
      boolean bl,
      boolean bl2
   ) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(function0, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      Intrinsics.checkNotNullParameter(function2, "");
      Intrinsics.checkNotNullParameter(function22, "");
      Intrinsics.checkNotNullParameter(function1, "");
      this.ok = arg;
      this.ol = arg2;
      this.om = function0;
      this.on = arg3;
      this.oo = (Function2<PublishedPath2,Boolean,Unit>)function2;
      this.op = arg4;
      this.oq = (Function2<RehearsalPoint,PublishedPath2,Unit>)function22;
      this.or = (Function1<String,Unit>)function1;
      this.os = bl;
      this.ot = bl2;
      this.ou = this.ol.getSub();
      this.ov = this.ol.get();
      this.ow = this.ol.computeInt(this.ok);
      this.ox = this.ot ? this.ou.getNext() : this.ou.getAlt();
      this.oy = this.ok.get_10();
      this.oz = this.ov.computeNext(this.ow);
      this.oA = "queued";
      this.oB = System.currentTimeMillis();
      this.oE = new PlanningJob.SearchProbe(this);
   }

   public PlanningJob(
      PlanningPreparation arg,
      PlanningJourney arg2,
      Function0 function0,
      ExecutionFeedback arg3,
      Function2 function2,
      Rehearsal arg4,
      Function2 function22,
      Function1 function1,
      boolean bl,
      boolean bl2,
      int i,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(arg, arg2, function0, arg3, function2, ((i & 32) != 0 ? null : arg4), ((i & 64) != 0 ? PlanningJob::computeUnit : function22), ((i & 128) != 0 ? PlanningJob::computeUnit : function1), ((i & 256) != 0 ? false : bl), ((i & 512) != 0 ? false : bl2));
   }

   public final boolean check() {
      return this.ot;
   }

   @NotNull
   public final String getText() {
      return this.oA;
   }

   public final long getLongAlt() {
      return this.oB;
   }

   @Nullable
   public final SearchStats getAlt() {
      return this.ref;
   }

   public final long getLong() {
      return this.oC;
   }

   public final int getInt() {
      return this.oD;
   }

   public final void apply(SearchStats arg) {
      this.ref = arg;
      this.oC = System.currentTimeMillis();
   }

   public final void apply(String string) {
      this.oA = string;
      this.oB = System.currentTimeMillis();
   }

   @NotNull
   public final CompletableFuture<PathPlanResult> getCompletableFuture() {
      CompletableFuture future = CompletableFuture.supplyAsync(() -> compute(this), oJ);
      Intrinsics.checkNotNullExpressionValue(future, "");
      return future;
   }

   public final PathPlanResult getNext() {
      return this.om.invoke() ? PathPlanResult.Cancelled.mQ : this.getMain();
   }

   public final PathPlanResult getMain() {
      long longVal = System.nanoTime();
      this.apply("awaiting a coarse route from " + this.oy);
      CoarseService.Frame frame = this.os
         ? this.ov.compute(this.ow, this.oy, SpeedClass.REF.compute(this.ok.getMain().getVec3dNext().horizontalLength()))
         : null;
      if (frame == null) {
         frame = CoarseService.compute(this.ov, this.ow, this.oy, this.om, null, 8, null);
      }

      CoarseService.Frame frame2 = frame;
      if ((Boolean)this.om.invoke()) {
         PathPlanResult.Cancelled cancelled = PathPlanResult.Cancelled.mQ;
         boolean flag2 = false;
         this.apply("cancelled");
         return cancelled;
      }

      if (frame2 == null) {
         PathPlanResult pathPlanResult = this.get();
         boolean flag3 = false;
         this.apply("no coarse route");
         return pathPlanResult;
      }

      this.apply("searching");
      PlanningDebugChannel.REF.apply(frame2.get());
      Logger logger = Lambda.REF.getLogger();
      Object[] objArr = new Object[]{
         this.oy,
         this.oz,
         frame2.get().getListAlt().size(),
         frame2.get().get(),
         (System.nanoTime() - longVal) / 1000000L,
         System.currentTimeMillis() - this.ok.getLong(),
         this.ou.getText()
      };
      logger.info("Planning startup {} -> {}: coarse route of {} nodes to {} after {} ms, since-request={} ms; terrain: {}", objArr);
      if (this.op != null) {
         PathPlanResult pathPlanResult2 = this.compute(frame2);
         PathPlanResult pathPlanResult3 = pathPlanResult2;
         boolean flag4 = false;
         this.apply("finished: " + Reflection.getOrCreateKotlinClass(pathPlanResult3.getClass()).getSimpleName());
         return pathPlanResult2;
      }

      CoarseFollower coarseFollower = new CoarseFollower(
         this.ov, this.ou, this.ox, this.ow, frame2, this.ok.getMain().getIntNext(), this.ok.get_13().check(), this.ok.checkNext(), !this.ot
      );
      Throwable err = null;

      try {
         CoarseFollower coarseFollower2 = coarseFollower;
         boolean flag5 = false;
         PathPlanResult pathPlanResult4 = this.compute(coarseFollower2);
         boolean flag6 = false;
         PathPlanResult pathPlanResult5 = pathPlanResult4 instanceof PathPlanResult.Failed && !this.ot && this.matches(coarseFollower2)
            ? PathPlanResult.Failed.compute((PathPlanResult.Failed)pathPlanResult4, null, true, 1, null)
            : pathPlanResult4;
         pathPlanResult4 = pathPlanResult5;
         flag6 = false;
         this.apply("finished: " + Reflection.getOrCreateKotlinClass(pathPlanResult4.getClass()).getSimpleName());
         this.apply(pathPlanResult4, coarseFollower2);
         pathPlanResult4 = pathPlanResult5;
         flag6 = false;
         return this.compute(pathPlanResult4, coarseFollower2);
      } catch (Throwable err2) {
         err = err2;
         throw err2;
      } finally {
         AutoCloseableKt.closeFinally(coarseFollower, err);
      }
   }

   public final PathPlanResult compute(CoarseService.Frame arg) {
      long longVal = System.currentTimeMillis();
      List list2 = null;
      PathPlanResult pathPlanResult = PathPlanResult.Cancelled.mQ;
      long longVal2 = 0L;
      long[] longValArr = oF;
      int num = 0;

      for (int num2 = longValArr.length; num < num2; num++) {
         int num3 = num;
         long longVal3 = longValArr[num];
         if ((Boolean)this.om.invoke()) {
            return PathPlanResult.Cancelled.mQ;
         }

         CoarseService.Frame frame;
         if (num3 == 0) {
            frame = arg;
         } else {
            frame = CoarseService.compute(this.ov, this.ow, this.oy, this.om, null, 8, null);
            if (frame == null) {
               break;
            }
         }

         CoarseService.Frame frame2 = frame;
         this.apply("rehearsing the spine at " + longVal3 + " us per expansion");
         this.or.invoke(num3 == 0 ? "planning the spine" : "planning the spine, attempt " + (num3 + 1));
         VirtualPacing virtualPacing = new VirtualPacing(longVal3);
         CoarseFollower coarseFollower = new CoarseFollower(
            this.ov, this.ou, this.ox, this.ow, frame2, this.ok.getMain().getIntNext(), this.ok.get_13().check(), true, false, 256, null
         );
         Throwable err = null;

         PathPlanResult pathPlanResult2;
         try {
            CoarseFollower coarseFollower2 = coarseFollower;
            boolean flag2 = false;
            CoarseRoutePlan coarseRoutePlan = coarseFollower2.getSub();
            CoarsePlanner coarsePlanner = this.ol.compute(this.ow);
            MovementSimulationState movementSimulationState = this.ok.getMain();
            PlayerPhysicsProfile playerPhysicsProfile = this.ok.get_13();
            SnapshotSimulationEnvironment snapshotSimulationEnvironment = this.ox;
            MotionConstraints motionConstraints = this.ok.getAux();
            long longVal4 = this.ok.getLong();
            SearchConfig searchConfig = this.ok.getEx();
            Function0 function02 = this.om;
            Stance stance = this.ok.getNext();
            SwitchableValueField switchableValueField = coarseFollower2.getMain();
            PlanningJob.SearchProbe searchProbe = this.oE;
            int num4 = this.ok.getIntExtra();
            List list3 = this.getList();
            PathPlanResult pathPlanResult3 = CoarseRoutePlan2.compute(
               coarseRoutePlan,
               coarsePlanner,
               movementSimulationState,
               playerPhysicsProfile,
               snapshotSimulationEnvironment,
               motionConstraints,
               virtualPacing,
               (path, flag) -> computeUnit(this, (PublishedPath2)path, (Boolean)flag),
               longVal4,
               searchConfig,
               coarseFollower2,
               virtualPacing,
               function02,
               stance,
               switchableValueField,
               searchProbe,
               stats -> computeUnit(this, coarseFollower2, stats),
               num4,
               coarseFollower2,
               list3
            );
            PathPlanResult pathPlanResult4 = pathPlanResult3;
            boolean flag3 = false;
            this.apply(pathPlanResult4, coarseFollower2);
            list2 = coarseFollower2.computeList(this.ow);
            pathPlanResult2 = pathPlanResult3;
         } catch (Throwable err2) {
            err = err2;
            throw err2;
         } finally {
            AutoCloseableKt.closeFinally(coarseFollower, err);
         }

         boolean flag4 = false;
         label128: {
            pathPlanResult = pathPlanResult2;
            longVal2 = virtualPacing.getLongMain();
            PathPlanResult pathPlanResult5 = pathPlanResult;
            PathPlanResult.Planned planned = pathPlanResult5 instanceof PathPlanResult.Planned ? (PathPlanResult.Planned)pathPlanResult5 : null;
            if ((pathPlanResult5 instanceof PathPlanResult.Planned ? (PathPlanResult.Planned)pathPlanResult5 : null) != null) {
               PublishedPath2 publishedPath2 = planned.getAlt();
               if (publishedPath2 != null) {
                  flag4 = !publishedPath2.check();
                  break label128;
               }
            }

            flag4 = false;
         }

         if (flag4 || Intrinsics.areEqual(pathPlanResult, PathPlanResult.Cancelled.mQ)) {
            break;
         }
      }

      PathPlanResult pathPlanResult6 = pathPlanResult;
      PathPlanResult.Planned planned2 = pathPlanResult6 instanceof PathPlanResult.Planned ? (PathPlanResult.Planned)pathPlanResult6 : null;
      if ((pathPlanResult6 instanceof PathPlanResult.Planned ? (PathPlanResult.Planned)pathPlanResult6 : null) != null) {
         PublishedPath2 publishedPath22 = planned2.getAlt();
         if (publishedPath22 != null) {
            PublishedPath2 publishedPath23 = publishedPath22;
            PublishedPath2 publishedPath24 = publishedPath23;
            boolean flag5 = false;
            PublishedPath2 publishedPath25 = !publishedPath24.check() ? publishedPath23 : null;
            if (publishedPath25 != null) {
               PublishedPath2 publishedPath26 = publishedPath25;
               Logger logger = Lambda.REF.getLogger();
               Object[] objArr = new Object[]{publishedPath26.getAlt().get().getInt(), System.currentTimeMillis() - longVal, longVal2};
               logger.info("Rehearsal spine: {} frames in {} ms, {} hold ticks", objArr);
               this.oq.invoke(new RehearsalPoint(System.currentTimeMillis() - longVal, publishedPath26.getAlt().get().getInt(), "spine"), publishedPath26);
               if (list2 == null) {
                  return new PathPlanResult.Planned(publishedPath26);
               }

               List list4 = list2;
               return this.compute(publishedPath26, list4, longVal, false);
            }
         }
      }

      return pathPlanResult;
   }

   public final PathPlanResult compute(PathPlanResult arg, CoarseFollower arg2) {
      if (this.ok.checkNext() && !(Boolean)this.om.invoke()) {
         PathPlanResult.Planned planned = arg instanceof PathPlanResult.Planned ? (PathPlanResult.Planned)arg : null;
         if ((arg instanceof PathPlanResult.Planned ? (PathPlanResult.Planned)arg : null) != null) {
            PublishedPath2 publishedPath2 = planned.getAlt();
            if (publishedPath2 != null) {
               PublishedPath2 publishedPath22 = publishedPath2;
               PublishedPath2 publishedPath23 = publishedPath22;
               boolean flag2 = false;
               PublishedPath2 publishedPath24 = !publishedPath23.check() ? publishedPath22 : null;
               if (publishedPath24 != null) {
                  PublishedPath2 publishedPath25 = publishedPath24;
                  if (this.on.getInteger() == null) {
                     return arg;
                  }

                  List list2 = arg2.computeList(this.ow);
                  if (list2 == null) {
                     return arg;
                  }

                  List list3 = list2;
                  return this.compute(publishedPath25, list3, this.ok.getLong(), true);
               }
            }
         }

         return arg;
      } else {
         return arg;
      }
   }

   public final PathPlanResult compute(PublishedPath2 arg, List<PlanLeg> list, long l, boolean bl) {
      String str = bl ? "Live improver" : "Rehearsal improver";
      PlanRefiner planRefiner = new PlanRefiner(
         this.ol.compute(this.ow).getSub().getAlt(),
         list,
         this.ok.getMain(),
         this.ok.get_13(),
         this.ox,
         this.ok.getAux(),
         this.ok.getIntSub(),
         this.om,
         null,
         256,
         null
      );
      PlanRefiner.Plan plan = new PlanRefiner.Plan(arg.getAlt().getListAlt(), arg.getListNext());
      PublishedPath2 publishedPath2 = arg;
      HashMap map = new HashMap();
      map.put(arg.getInt(), TuplesKt.to(plan, arg));
      HashSet set = new HashSet();
      PlanImprover planImprover = new PlanImprover(planRefiner, plan, RandomKt.Random(System.nanoTime()), null, 8, null);
      long longVal = System.currentTimeMillis();
      int num = 0;

      while (!this.om.invoke()) {
         boolean flag2 = bl || (this.op != null ? this.op.checkAlt() : false);
         int num2 = 0;
         if (flag2) {
            int num3 = (int)this.on.getLongNext();
            Pair pair = (Pair)map.get(num3);
            if (pair != null && publishedPath2.getInt() > num3) {
               if (this.on.getLong() >= publishedPath2.getInt()) {
                  plan = (PlanRefiner.Plan)pair.getFirst();
                  publishedPath2 = (PublishedPath2)pair.getSecond();
                  planImprover.apply(plan);
               } else if (set.add(publishedPath2.getInt())) {
                  this.oo.invoke(publishedPath2, true);
               }
            }

            Integer numObj = this.on.getInteger();
            int num4;
            if (numObj != null) {
               num4 = numObj;
            } else {
               if (bl) {
                  break;
               }

               num4 = 0;
            }

            num2 = num4 + 60;
            List list2 = plan.getList();
            boolean flag3 = false;
            boolean flag4;
            if (list2 instanceof Collection && ((Collection)list2).isEmpty()) {
               flag4 = true;
            } else {
               Iterator iter = list2.iterator();

               while (true) {
                  if (!iter.hasNext()) {
                     flag4 = true;
                     break;
                  }

                  Object obj = iter.next();
                  PlanSegment planSegment = (PlanSegment)obj;
                  boolean flag5 = false;
                  if (planSegment instanceof PlanSegment.Move && ((PlanSegment.Move)planSegment).getIntAlt() >= num2) {
                     flag4 = false;
                     break;
                  }
               }
            }

            if (flag4) {
               break;
            }
         } else if (System.currentTimeMillis() - longVal > 600000L) {
            break;
         }

         String str2 = "improving: " + plan.getInt() + " frames after " + planImprover.getInt() + " tries";
         this.apply(str2);
         this.or.invoke(str2);
         if (planImprover.getInt() % 100 == 0) {
            Logger logger = Lambda.REF.getLogger();
            Object[] objArr = new Object[]{str, plan.getInt(), planImprover.getInt(), planRefiner.getHashMap(), num, planRefiner.getLong()};
            logger.info("{}: {} frames after {} tries, outcomes {}, certify failures {}, grafts {}", objArr);
         }

         PlanRefiner.Plan plan2 = planImprover.compute(num2, !flag2);
         Rehearsal rehearsal = this.op;
         if (this.op != null) {
            Double dObj = planImprover.getDouble();
            double dVal = dObj.doubleValue();
            Rehearsal rehearsal2 = rehearsal;
            boolean flag6 = false;
            boolean flag7 = flag2;
            rehearsal2.apply(!flag7 ? dObj : null);
         }

         if (plan2 != null) {
            MotionPlanResult.Success success = planRefiner.compute(plan2);
            if (success == null) {
               num++;
               Lambda.REF.getLogger().info("{}: a {}-frame candidate failed certification", str, plan2.getInt());
               planImprover.apply(plan);
            } else {
               plan = plan2;
               PublishedPath2 publishedPath22 = publishedPath2;
               publishedPath2 = this.compute(success, publishedPath2.getInt() + 1);
               PlanningDebugChannel.REF.apply(ImprovementDiff.REF.compute(publishedPath22.getAlt(), publishedPath2.getAlt()));
               longVal = System.currentTimeMillis();
               Logger logger2 = Lambda.REF.getLogger();
               Object[] objArr2 = new Object[]{str, plan.getInt(), planImprover.getInt(), System.currentTimeMillis() - l};
               logger2.info("{} improved to {} frames after {} tries, {} ms", objArr2);
               map.put(publishedPath2.getInt(), TuplesKt.to(plan, publishedPath2));
               this.oq.invoke(new RehearsalPoint(System.currentTimeMillis() - l, publishedPath2.getAlt().get().getInt(), "try " + planImprover.getInt()), publishedPath2);
               if (flag2 && set.add(publishedPath2.getInt())) {
                  this.oo.invoke(publishedPath2, true);
               }
            }
         }
      }

      Logger logger3 = Lambda.REF.getLogger();
      Object[] objArr3 = new Object[]{str, arg.getAlt().get().getInt(), publishedPath2.getAlt().get().getInt(), planRefiner.getLongAlt(), planRefiner.getLong()};
      logger3.info("{} finished: {} -> {} frames, {} expansions, {} grafts", objArr3);
      return new PathPlanResult.Planned(publishedPath2);
   }

   public final PublishedPath2 compute(MotionPlanResult.Success arg, int i) {
      return new PublishedPath2(
         arg.getAlt(),
         arg.getNext(),
         arg.getExtra(),
         arg.getIntNext(),
         arg.getIntMain(),
         System.currentTimeMillis() - this.ok.getLong(),
         this.ok.getNext(),
         false,
         i,
         arg.getList()
      );
   }

   public final boolean matches(CoarseFollower arg) {
      List list2 = arg.getSub().getListAlt();
      boolean flag2 = false;
      boolean flag3;
      if (list2 instanceof Collection && ((Collection)list2).isEmpty()) {
         flag3 = false;
      } else {
         Iterator iter = list2.iterator();

         while (true) {
            if (!iter.hasNext()) {
               flag3 = false;
               break;
            }

            Object obj = iter.next();
            Stance stance = (Stance)obj;
            boolean flag4 = false;
            if (this.ox.matchesSub(stance.getIntExtra(), stance.getIntSub(), stance.getInt())
               || this.ox.matchesSub(stance.getIntExtra(), stance.getIntSub() + 1, stance.getInt())) {
               flag3 = true;
               break;
            }
         }
      }

      return flag3;
   }

   public final PathPlanResult get() {
      String str = this.ov.formatText(this.ow, this.oy);
      if (str == null) {
         str = "no coarse route to the goal";
      }

      String str2 = str;
      Logger logger = Lambda.REF.getLogger();
      Object[] objArr = new Object[]{this.oy, this.oz, str2};
      logger.warn("No coarse route {} -> {}: {}", objArr);
      apply(this, "no-route", str2, null, 4, null);
      return new PathPlanResult.Failed(str2, false, 2, null);
   }

   public final PathPlanResult compute(CoarseFollower arg) {
      CoarseRoutePlan coarseRoutePlan = arg.getSub();
      CoarsePlanner coarsePlanner = this.ol.compute(this.ow);
      MovementSimulationState movementSimulationState = this.ok.getMain();
      PlayerPhysicsProfile playerPhysicsProfile = this.ok.get_13();
      SnapshotSimulationEnvironment snapshotSimulationEnvironment = this.ox;
      MotionConstraints motionConstraints = this.ok.getAux();
      ExecutionFeedback executionFeedback = this.on;
      long longVal = this.ok.getLong();
      SearchConfig searchConfig = this.ok.getEx();
      Function0 function02 = this.om;
      Stance stance = this.ok.getNext();
      SwitchableValueField switchableValueField = arg.getMain();
      PlanningJob.SearchProbe searchProbe = this.oE;
      int num = this.ok.getIntExtra();
      List list2 = this.getList();
      return CoarseRoutePlan2.compute(
         coarseRoutePlan,
         coarsePlanner,
         movementSimulationState,
         playerPhysicsProfile,
         snapshotSimulationEnvironment,
         motionConstraints,
         executionFeedback,
         (path, flag) -> computeUnit(this, (PublishedPath2)path, (Boolean)flag),
         longVal,
         searchConfig,
         arg,
         null,
         function02,
         stance,
         switchableValueField,
         searchProbe,
         stats -> computeUnit(this, arg, (SearchStats)stats),
         num,
         arg,
         list2,
         2048,
         null
      );
   }

   public final List<CellEdit> getList() {
      return this.ok.getAux().checkCore() ? this.ol.getList() : CollectionsKt.emptyList();
   }

   public final void apply(PathPlanResult arg, CoarseFollower arg2) {
      if (arg instanceof PathPlanResult.Failed) {
         StringBuilder sb = new StringBuilder();
         StringBuilder sb2 = sb;
         boolean flag2 = false;
         sb2.append(((PathPlanResult.Failed)arg).getText());
         sb2.append("; route ").append(CollectionsKt.joinToString(arg2.getSub().getListAlt(), " ", "", "", -1, "...", null));
         sb2.append("; anchors ").append(arg2.getInt());
         String str = sb.toString();
         apply(this, "failed plan", str, null, 4, null);
      }

      if (arg instanceof PathPlanResult.Planned && this.ok.check()) {
         PublishedPath2 publishedPath2 = ((PathPlanResult.Planned)arg).getAlt();
         apply(
            this,
            "planned",
            "planned "
               + publishedPath2.getAlt().getListMain().size()
               + " frames in "
               + (System.currentTimeMillis() - this.ok.getLong())
               + " ms; "
               + publishedPath2.getText()
               + "; route "
               + CollectionsKt.joinToString(publishedPath2.getExtra().getListAlt(), " ", "", "", -1, "...", null),
            null,
            4,
            null
         );
      }
   }

   public final void apply(@NotNull String string, @NotNull String string2, @Nullable PlanDump.ExecutionTrace arg) {
      Intrinsics.checkNotNullParameter(string, "");
      Intrinsics.checkNotNullParameter(string2, "");
      if (this.ok.getPath() != null && this.ol.getMain() != null) {
         oK.execute(() -> this.applyAlt(string, string2, arg));
      }
   }

   public final void applyAlt(String string, String string2, PlanDump.ExecutionTrace arg) {
      Path filePath = this.ok.getPath();
      if (filePath != null) {
         Path filePath2 = filePath;
         TerrainRecorder terrainRecorder = this.ol.getMain();
         if (terrainRecorder != null) {
            TerrainRecorder terrainRecorder2 = terrainRecorder;
            PlanningJob planningJob = this;

            Object obj;
            try {
               obj = planningJob;
               boolean flag2 = false;
               obj = (
                  PlanDump.REF
                     .computePath(
                        filePath2,
                        terrainRecorder2.get(),
                        terrainRecorder2.getAlt(),
                        ((PlanningJob)obj).ox.getMain(),
                        ((PlanningJob)obj).oy,
                        ((PlanningJob)obj).oz,
                        ((PlanningJob)obj).ok.getMain(),
                        ((PlanningJob)obj).ok.get_13(),
                        ((PlanningJob)obj).ok.get_14(),
                        ((PlanningJob)obj).ok.getAux(),
                        string2,
                        arg,
                        ((PlanningJob)obj).ol.getSub().getMain()
                     )
               );
            } catch (Throwable err) {
               obj = (ResultKt.createFailure(err));
            }

            Object obj2 = obj;
            Throwable err2 = ((obj2) instanceof kotlin.Result.Failure ? ((kotlin.Result.Failure)(obj2)).exception : null);
            if (err2 != null) {
               obj = err2;
               Throwable err3 = (Throwable)obj;
               boolean flag3 = false;
               Lambda.REF.getLogger().error("Could not write the " + string + " dump", err3);
            }

            obj2 = obj2;
            if ((!(obj2 instanceof kotlin.Result.Failure))) {
               obj = (Path)obj2;
               boolean flag4 = false;
               Lambda.REF.getLogger().info("Wrote the {} dump: {}", string, obj);
            }
         }
      }
   }

   public static void apply(PlanningJob arg, String string, String string2, PlanDump.ExecutionTrace arg2, int i, Object object) {
      if ((i & 4) != 0) {
         arg2 = null;
      }

      arg.applyAlt(string, string2, arg2);
   }

   public static final Unit computeUnit(RehearsalPoint arg, PublishedPath2 arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      return Unit.INSTANCE;
   }

   public static final Unit computeUnit(String string) {
      Intrinsics.checkNotNullParameter(string, "");
      return Unit.INSTANCE;
   }

   public static final PathPlanResult compute(PlanningJob arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return arg.getNext();
   }

   public static final Unit computeUnit(VirtualPacing arg, PublishedPath2 arg2, boolean bl) {
      Intrinsics.checkNotNullParameter(arg2, "");
      arg.apply(arg2);
      return Unit.INSTANCE;
   }

   public static final Unit computeUnit(PlanningJob arg, long l, CoarseFollower arg2, SearchStats arg3) {
      Intrinsics.checkNotNullParameter(arg3, "");
      arg.apply(arg3);
      Logger logger = Lambda.REF.getLogger();
      Object[] objArr = new Object[]{l, arg.oy, arg.ok.getNext(), arg3, arg2.getText()};
      logger.info("Rehearsal spine at {} us {} -> {}: {} {}", objArr);
      return Unit.INSTANCE;
   }

   public static final Unit computeUnit(PlanningJob arg, PublishedPath2 arg2, boolean bl) {
      Intrinsics.checkNotNullParameter(arg2, "");
      int num = arg.oD++;
      arg.oo.invoke(arg2, bl);
      return Unit.INSTANCE;
   }

   public static final Unit computeUnit(PlanningJob arg, CoarseFollower arg2, SearchStats arg3) {
      Intrinsics.checkNotNullParameter(arg3, "");
      arg.apply(arg3);
      Logger logger = Lambda.REF.getLogger();
      Object[] objArr = new Object[]{arg.oy, arg.ok.getNext(), arg3, arg2.getText()};
      logger.info("Trajectory search {} -> {}: {} {}", objArr);
      PlanningDebugChannel.REF.apply(arg3, arg2.getText());
      return Unit.INSTANCE;
   }

   public static final void apply(PlanningJob arg, String string, String string2, PlanDump.ExecutionTrace arg2) {
      arg.applyAlt(string, string + ": " + string2, arg2);
   }

   public static final Thread computeThreadAlt(Runnable runnable) {
      Thread thread = new Thread(runnable, "NeoPathfinder-PathPlanner");
      Thread thread2 = thread;
      boolean flag2 = false;
      thread2.setDaemon(true);
      thread2.setPriority(1);
      return thread;
   }

   public static final Thread computeThread(Runnable runnable) {
      Thread thread = new Thread(runnable, "NeoPathfinder-PlanDumps");
      Thread thread2 = thread;
      boolean flag2 = false;
      thread2.setDaemon(true);
      thread2.setPriority(1);
      return thread;
   }

   static {
      long[] longValArr = new long[]{83L, 70L, 100L, 60L, 120L};
      oF = longValArr;
      ExecutorService executorService = Executors.newSingleThreadExecutor(PlanningJob::computeThreadAlt);
      Intrinsics.checkNotNullExpressionValue(executorService, "");
      oJ = executorService;
      executorService = Executors.newSingleThreadExecutor(PlanningJob::computeThread);
      Intrinsics.checkNotNullExpressionValue(executorService, "");
      oK = executorService;
   }

   public static final class Companion {
      public Companion() {
      }

      @NotNull
      public final long[] get() {
         return PlanningJob.oF;
      }

      @NotNull
      public final ExecutorService getExecutorService() {
         return PlanningJob.oJ;
      }

      @NotNull
      public final ExecutorService getExecutorServiceAlt() {
         return PlanningJob.oK;
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }

   public static final class SearchProbe implements kuro.neo.pathing.search.SearchProbe {
      public kuro.neo.pathing.debug.PlanningDebugChannel oL;
      public kuro.neo.pathing.session.PlanningJob oM;

      public SearchProbe(PlanningJob arg) {
         this.oM = arg;
         this.oL = PlanningDebugChannel.REF;
      }

      @Override
      public void apply(SearchStats arg) {
         Intrinsics.checkNotNullParameter(arg, "");
         this.oM.apply(arg);
         PlanningDebugChannel.REF.apply(arg);
      }

      @Override
      public boolean checkExtra() {
         return this.oL.checkExtra();
      }

      @Override
      public boolean checkSub() {
         return this.oL.checkSub();
      }

      @Override
      public void apply(SearchTreeView arg) {
         Intrinsics.checkNotNullParameter(arg, "");
         this.oL.apply(arg);
      }

      @Override
      public void apply(Stance arg, TrajectoryDecision arg2, TrajectoryDiagnostic arg3) {
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(arg2, "");
         this.oL.apply(arg, arg2, arg3);
      }

      @Override
      public void apply(TrajectoryRollout arg, boolean bl, TrajectoryDiagnostic arg2) {
         Intrinsics.checkNotNullParameter(arg, "");
         this.oL.apply(arg, bl, arg2);
      }

      @Override
      public void apply(int i, PathingSection arg, boolean bl, Stance arg2, String string) {
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(arg2, "");
         Intrinsics.checkNotNullParameter(string, "");
         this.oL.apply(i, arg, bl, arg2, string);
      }

      @Override
      public void apply(List<CandidatePath> list) {
         Intrinsics.checkNotNullParameter(list, "");
         this.oL.apply(list);
      }
   }
}
