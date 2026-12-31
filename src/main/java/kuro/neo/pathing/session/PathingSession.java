package kuro.neo.pathing.session;

import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kuro.neo.lambda.Lambda;
import kuro.neo.lambda.context.Automated;
import kuro.neo.lambda.context.AutomatedSafeContext;
import kuro.neo.lambda.context.SafeContext;
import kuro.neo.lambda.interaction.managers.rotating.IRotationRequest;
import kuro.neo.lambda.interaction.managers.rotating.Rotation;
import kuro.neo.lambda.interaction.managers.rotating.RotationManager;
import kuro.neo.lambda.interaction.managers.rotating.RotationMode2;
import kuro.neo.lambda.util.CommunicationUtils;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.core.Stance2;
import kuro.neo.pathing.debug.PlanDump;
import kuro.neo.pathing.execution.ExecutionDeviation;
import kuro.neo.pathing.execution.TrajectoryExecutionCursor;
import kuro.neo.pathing.physics.BlockUse;
import kuro.neo.pathing.physics.MovementSimulationInput;
import kuro.neo.pathing.physics.MovementSimulationState;
import kuro.neo.pathing.physics.PlayerPhysicsProfile;
import kuro.neo.pathing.search.PublishedPath2;
import kuro.neo.pathing.search.TrajectoryPlan2;
import kuro.neo.pathing.world.streaming.PathingWorld;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.chunk.ChunkSection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class PathingSession {
   @NotNull
   public static final PathingSession.Companion nm = new PathingSession.Companion();
   @NotNull
   public final PathingRequest nn;
   @Nullable
   public PlanningJourney ref;
   @NotNull
   public final WaypointRoute no;
   @NotNull
   public volatile PathingSession.State np;
   @NotNull
   public final WalkTelemetry nq;
   @NotNull
   public final SessionHeartbeat nr;
   public boolean flag;
   public int jf;
   @NotNull
   public Stance refAlt;
   public int ns;
   @Nullable
   public Replay nt;
   @Nullable
   public Rehearsal nu;
   public boolean nv;
   @Nullable
   public MovementSimulationInput nw;
   @Nullable
   public PathingSession.AfloatStart nx;
   public int ny;
   @Nullable
   public Vec3d nz;
   @NotNull
   public final AlignmentController nA;
   @NotNull
   public final PlanningLauncher nB;
   @NotNull
   public final TapeAdmission nC;
   @NotNull
   public final ExecutionDriver nD;
   public long nE;
   public int nF;
   @Nullable
   public PlayerPhysicsProfile nG;
   public static final int nH = 8;
   public static final long nI = 2000L;
   public static final double nJ = 16.0;
   public static final int nK = 2;
   @NotNull
   public static final String nL = "Pathing";
   @NotNull
   public static final MovementSimulationInput nM = new MovementSimulationInput(0.0, 0.0, false, false, false, false, null, null, null, 511, null);
   @NotNull
   public static final MovementSimulationInput nN = new MovementSimulationInput(0.0, 0.0, true, false, false, false, null, null, null, 507, null);

   public PathingSession(@NotNull PathingRequest arg, @Nullable PlanningJourney arg2, @NotNull WaypointRoute arg3) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      this.nn = arg;
      this.ref = arg2;
      this.no = arg3;
      this.np = PathingSession.State.Idle.nY;
      this.nq = new WalkTelemetry();
      this.nr = new SessionHeartbeat();
      this.flag = true;
      this.refAlt = this.nn.getNext();
      PathingSession pathingSession = this;
      List list = this.nn.getListAlt();
      Rehearsal rehearsal;
      if (list != null) {
         List list2 = list;
         PathingSession pathingSession2 = this;
         boolean flag2 = false;
         rehearsal = new Rehearsal(list2);
         pathingSession = pathingSession2;
      } else {
         rehearsal = null;
      }

      pathingSession.nu = rehearsal;
      this.nA = new AlignmentController(this);
      this.nB = new PlanningLauncher(this);
      this.nC = new TapeAdmission(this);
      this.nD = new ExecutionDriver(this);
      this.nF = Integer.MIN_VALUE;
   }

   @NotNull
   public final PathingRequest get_10() {
      return this.nn;
   }

   @Nullable
   public final PlanningJourney get_17() {
      return this.ref;
   }

   public final void apply(@Nullable PlanningJourney arg) {
      this.ref = arg;
   }

   @NotNull
   public final PathingSession.State get_12() {
      return this.np;
   }

   public final void apply(@NotNull PathingSession.State arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      this.np = arg;
   }

   @NotNull
   public final WalkTelemetry get_11() {
      return this.nq;
   }

   @NotNull
   public final SessionHeartbeat get_13() {
      return this.nr;
   }

   public final boolean checkNext() {
      return this.flag;
   }

   public final int getIntAlt() {
      return this.jf;
   }

   public final void applyAlt(int i) {
      this.jf = i;
   }

   @NotNull
   public final Stance getEx() {
      return this.refAlt;
   }

   public final int getInt() {
      return this.ns;
   }

   public final void apply(int i) {
      this.ns = i;
   }

   @NotNull
   public final List<Stance> getList() {
      return CollectionsKt.drop(this.nn.getList(), this.ns);
   }

   @Nullable
   public final Replay get_14() {
      return this.nt;
   }

   public final void apply(@Nullable Replay arg) {
      this.nt = arg;
   }

   @Nullable
   public final Rehearsal get_16() {
      return this.nu;
   }

   public final void apply(@Nullable Rehearsal arg) {
      this.nu = arg;
   }

   public final boolean checkAlt() {
      return this.nv;
   }

   public final void apply(boolean bl) {
      this.nv = bl;
   }

   @Nullable
   public final MovementSimulationInput getSub() {
      return this.nw;
   }

   public final void apply(@Nullable MovementSimulationInput arg) {
      this.nw = arg;
   }

   @Nullable
   public final PathingSession.AfloatStart getAlt() {
      return this.nx;
   }

   public final void apply(@Nullable PathingSession.AfloatStart arg) {
      this.nx = arg;
   }

   @NotNull
   public final AlignmentController getCore() {
      return this.nA;
   }

   @NotNull
   public final PlanningLauncher getExt() {
      return this.nB;
   }

   @NotNull
   public final TapeAdmission getAux() {
      return this.nC;
   }

   @NotNull
   public final ExecutionDriver getNext() {
      return this.nD;
   }

   @NotNull
   public final Telemetry getExtra() {
      return Telemetry.compute(
         this.nq.getAlt(),
         null,
         0.0,
         0,
         0,
         0,
         null,
         0,
         0,
         0,
         this.jf,
         this.getList().size() + this.no.getInt(),
         this.nB.getInt(),
         null,
         this.nu != null ? this.nu.getAlt() : null,
         4607,
         null
      );
   }

   public final boolean matches(@NotNull PathingRequest arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return !this.flag || this.nn != arg;
   }

   public final void applySub(@NotNull SafeContext arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      this.updateMain();
      if (this.nn.getAlt().get() == RotationMode2.REF) {
         this.applyAlt(
            arg, "rotation mode Silent cannot steer movement: it nulls movementYaw, so the body would follow the camera instead of the plan. Use Sync or Lock."
         );
      } else {
         this.apply(arg);
      }
   }

   public final boolean check() {
      return this.flag && (this.nt != null || this.np instanceof PathingSession.State.Aligning);
   }

   public final void applyExtra(@NotNull SafeContext arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      this.updateMain();
      if (this.flag) {
         this.updateNext();
         if (this.flag) {
            SessionHeartbeat sessionHeartbeat = this.nr;
            boolean flag2 = false;
            sessionHeartbeat.apply(arg, this);
            if (!arg.getMinecraftClient().isPaused()) {
               if (this.nv) {
                  this.nv = false;
                  this.applyNext(arg);
               }

               if (!(this.np instanceof PathingSession.State.Rehearsing) || (this.nu != null ? this.nu.checkAlt() : false)) {
                  if (this.np instanceof PathingSession.State.Settling) {
                     AlignmentController alignmentController = this.nA;
                     flag2 = false;
                     alignmentController.applyAlt(arg);
                  } else if (this.np instanceof PathingSession.State.Planning) {
                     this.applyMain(arg);
                  } else if (this.np instanceof PathingSession.State.Aligning) {
                     AlignmentController alignmentController2 = this.nA;
                     flag2 = false;
                     alignmentController2.apply(arg);
                  } else {
                     this.no.apply(arg.getClientPlayerEntity(), this.nn, this.nt != null ? this.nt.getMain() : null);
                     ExecutionDriver executionDriver = this.nD;
                     flag2 = false;
                     executionDriver.apply(arg);
                  }
               }
            }
         }
      }
   }

   @Nullable
   public final MovementSimulationInput computeAlt(@NotNull SafeContext arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      this.updateMain();
      if (this.nw != null) {
         MovementSimulationInput movementSimulationInput = this.nw;
         boolean flag2 = false;
         MovementSimulationInput movementSimulationInput2 = this.flag ? movementSimulationInput : null;
         if ((this.flag ? movementSimulationInput : null) != null) {
            MovementSimulationInput movementSimulationInput3 = movementSimulationInput2;
            FlightPermissionHold.mN.update();
            Replay replay = this.nt;
            if (replay != null && replay.get().check()) {
               PublishedPath2 publishedPath2 = replay.getMain();
               int num = replay.get().getInt();
               TapeAdmission tapeAdmission = this.nC;
               boolean flag3 = false;
               ExecutionDeviation executionDeviation = TapeAdmission.compute(tapeAdmission, arg, publishedPath2, num, 0, 4, null);
               if (executionDeviation != null) {
                  ExecutionDeviation executionDeviation2 = executionDeviation;
                  flag3 = false;
                  ExecutionDriver executionDriver = this.nD;
                  boolean flag4 = false;
                  executionDriver.apply(arg, publishedPath2, num, executionDeviation2, executionDriver.compute(arg, publishedPath2.getAlt(), num), false);
                  return null;
               }
            }

            return movementSimulationInput3;
         }
      }

      return null;
   }

   public final void applyCore(@NotNull SafeContext arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      this.updateMain();
      if (this.flag) {
         if (this.nt != null) {
            Replay replay = this.nt;
            Replay replay2 = replay;
            boolean flag2 = false;
            Replay replay3 = replay2.get().check() && !replay2.check() ? replay : null;
            if (replay3 != null) {
               Replay replay4 = replay3;
               int num = replay4.get().getInt();
               BlockUse blockUse = replay4.getMain().getAlt().get().compute(num).getExtra();
               if (blockUse == null) {
                  return;
               }

               BlockUse blockUse2 = blockUse;
               if (replay4.getIntNext() == num) {
                  return;
               }

               replay4.apply(num);
               ExecutionDriver executionDriver = this.nD;
               flag2 = false;
               executionDriver.apply(arg, replay4, num, blockUse2);
               return;
            }
         }
      }
   }

   public final void updateAlt() {
      this.updateMain();
      if (this.flag) {
         ClientPlayerEntity player2 = Lambda.REF.getMinecraftClient().player;
         apply(
            this,
            "cancel",
            "cancelled at "
               + (player2 != null ? player2.getBlockPos() : null)
               + " while "
               + Reflection.getOrCreateKotlinClass(this.np.getClass()).getSimpleName(),
            null,
            4,
            null
         );
      }

      apply(this, false, 1, null);
      if (!(this.np instanceof PathingSession.State.Complete) && !(this.np instanceof PathingSession.State.Failed)) {
         this.np = PathingSession.State.Idle.nY;
      }
   }

   public final void apply(@NotNull BlockPos blockPos) {
      Intrinsics.checkNotNullParameter(blockPos, "");
      this.updateMain();
      if (this.ref != null) {
         PathingWorld pathingWorld = this.ref.getSub();
         if (pathingWorld != null) {
            pathingWorld.apply(blockPos);
         }
      }
   }

   public final void apply(int i, int j) {
      this.updateMain();
      if (this.ref != null) {
         PathingWorld pathingWorld = this.ref.getSub();
         if (pathingWorld != null) {
            pathingWorld.apply(i, j);
         }
      }
   }

   public final void apply(int i, int j, @Nullable ChunkSection[] chunkSections) {
      this.updateMain();
      if (this.ref != null) {
         PathingWorld pathingWorld = this.ref.getSub();
         if (pathingWorld != null) {
            pathingWorld.apply(i, j, chunkSections);
         }
      }
   }

   public final void applyAlt(boolean bl) {
      this.nB.updateAlt();
      this.flag = false;
      PlanningJourney planningJourney;
      if (this.ref != null) {
         PlanningJourney planningJourney2 = this.ref;
         boolean flag2 = false;
         planningJourney = bl && this.nn.getList().isEmpty() && this.nu == null ? planningJourney2 : null;
      } else {
         planningJourney = null;
      }

      PlanningJourney planningJourney3 = planningJourney;
      if (planningJourney3 != null) {
         PathingManager.mU.apply(planningJourney3);
      } else if (this.ref != null) {
         this.ref.update();
      }

      this.ref = null;
   }

   public static void apply(PathingSession arg, boolean bl, int i, Object object) {
      if ((i & 1) != 0) {
         bl = false;
      }

      arg.applyAlt(bl);
   }

   public final boolean matches(@NotNull SafeContext arg, @NotNull Stance arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      if (!this.flag || this.nu != null || !this.nn.getList().isEmpty()) {
         return false;
      }

      if (!(this.np instanceof PathingSession.State.Complete) && !(this.np instanceof PathingSession.State.Failed)) {
         Stance stance = Stance2.compute(arg.getClientPlayerEntity(), arg2);
         if (Intrinsics.areEqual(stance, this.refAlt)) {
            return true;
         }

         PlanningJourney planningJourney = this.ref;
         if (planningJourney != null && !planningJourney.matches(stance)) {
            return false;
         }

         this.refAlt = stance;
         PlanningLauncher planningLauncher = this.nB;
         boolean flag2 = false;
         planningLauncher.apply(arg);
         return true;
      } else {
         return false;
      }
   }

   public final void apply(@NotNull TrajectoryPlan2 arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      double dVal = arg.getNext().getNext().getDoubleNext();
      Double dObj = arg.getNext().getNext().getDouble();
      double dVal2 = dObj.doubleValue();
      double dVal3 = dVal;
      PathingSession pathingSession = this;
      boolean flag2 = false;
      boolean flag3 = arg.check();
      pathingSession.apply(dVal3, flag3 ? dObj : null);
   }

   public final void apply(double d, @Nullable Double double_) {
      Automated automated = this.nn;
      boolean flag2 = false;
      SafeContext safeContext = SafeContext.REF.get();
      if (safeContext != null) {
         Automated automated2 = automated;
         SafeContext safeContext2 = safeContext;
         new AutomatedSafeContext(safeContext2, automated2);
         boolean flag3 = false;
         RotationManager rotationManager = RotationManager.REF;
         boolean flag4 = false;
         boolean flag5 = false;
         if (double_ == null) {
            IRotationRequest.Companion companion = IRotationRequest.REF;
            boolean flag6 = false;
            IRotationRequest.Builder builder = new IRotationRequest.Builder();
            IRotationRequest.Builder builder2 = builder;
            boolean flag7 = false;
            builder2.applyAlt(d);
            builder2.update();
            builder.get().getAlt();
         } else {
            IRotationRequest.Companion companion2 = IRotationRequest.REF;
            boolean flag8 = false;
            IRotationRequest.Builder builder3 = new IRotationRequest.Builder();
            IRotationRequest.Builder builder4 = builder3;
            boolean flag9 = false;
            builder4.apply(d, double_);
            builder4.update();
            builder3.get().getAlt();
         }
      }
   }

   public static void apply(PathingSession arg, double d, Double double_, int i, Object object) {
      if ((i & 2) != 0) {
         double_ = null;
      }

      arg.apply(d, double_);
   }

   @Nullable
   public final PlanningJourney get_18() {
      PlanningJourney planningJourney = this.ref;
      boolean flag2 = false;
      this.ref = null;
      return planningJourney;
   }

   public final void applyNext(@NotNull SafeContext arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      if (this.nu != null) {
         Rehearsal rehearsal = this.nu;
         if (!rehearsal.checkAlt()) {
            PublishedPath2 publishedPath2 = rehearsal.get();
            if (publishedPath2 == null) {
               if (!rehearsal.checkNext()) {
                  CommunicationUtils.REF.applyNext(arg, "Walking as soon as the rehearsal spine is ready.", "Pathing");
               }

               rehearsal.applyAlt(true);
            } else {
               rehearsal.applyAlt(true);
               AlignmentController alignmentController = this.nA;
               boolean flag2 = false;
               if (!alignmentController.matchesAlt(arg)) {
                  this.nA.updateAlt();
                  this.nw = nM;
                  this.np = new PathingSession.State.Settling(this.getText());
               } else if (!new TrajectoryExecutionCursor(publishedPath2.getAlt(), 0, 2, null)
                  .matches(MovementSimulationState.Companion.compute(MovementSimulationState.REF, arg.getClientPlayerEntity(), false, 2, null))) {
                  this.nu = null;
                  CommunicationUtils communicationUtils = CommunicationUtils.REF;
                  String str = "Moved %.2f blocks from where the rehearsal starts; planning from here.";
                  Object[] objArr = new Object[1];
                  AlignmentController alignmentController2 = this.nA;
                  byte byteVal = 0;
                  Object[] objArr2 = objArr;
                  SafeContext safeContext = arg;
                  CommunicationUtils communicationUtils2 = communicationUtils;
                  boolean flag3 = false;
                  Double dObj = alignmentController2.computeDoubleAlt(arg, publishedPath2);
                  objArr2[byteVal] = dObj;
                  Object[] objArr3 = objArr;
                  String str2 = String.format(str, Arrays.copyOf(objArr3, objArr3.length));
                  Intrinsics.checkNotNullExpressionValue(str2, "");
                  communicationUtils2.applyNext(safeContext, str2, "Pathing");
                  this.apply(arg);
               } else {
                  rehearsal.applyAlt(false);
                  rehearsal.applyNext(true);
                  TapeAdmission tapeAdmission = this.nC;
                  flag2 = false;
                  tapeAdmission.apply(arg, publishedPath2);
               }
            }
         }
      }
   }

   public final void applyAlt(@NotNull SafeContext arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      boolean flag2;
      if (this.nu != null) {
         Rehearsal rehearsal = this.nu;
         boolean flag3 = false;
         flag2 = rehearsal.checkNext() && rehearsal.get() != null;
      } else {
         flag2 = false;
      }

      if (flag2) {
         this.applyNext(arg);
      } else {
         PlanningLauncher planningLauncher = this.nB;
         boolean flag4 = false;
         planningLauncher.applyNext(arg);
      }
   }

   public final void apply(@NotNull SafeContext arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      if (this.matchesAlt(arg)) {
         PlanningLauncher planningLauncher = this.nB;
         boolean flag2 = false;
         planningLauncher.applyNext(arg);
      } else {
         if (arg.getClientPlayerEntity().getAbilities().flying) {
            if (!arg.getClientPlayerEntity().getAbilities().allowFlying) {
               this.applyAlt(arg, "cannot walk while flight is locked");
               return;
            }

            arg.getClientPlayerEntity().getAbilities().flying = false;
            arg.getClientPlayerEntity().sendAbilitiesUpdate();
         }

         AlignmentController alignmentController = this.nA;
         boolean flag3 = false;
         if (!alignmentController.matchesAlt(arg)) {
            this.nA.updateAlt();
            this.nw = nM;
            this.np = new PathingSession.State.Settling(this.getText());
         } else {
            PlanningLauncher planningLauncher2 = this.nB;
            flag3 = false;
            planningLauncher2.applyNext(arg);
         }
      }
   }

   public final void updateNext() {
      if (this.np instanceof PathingSession.State.Planning) {
         this.nA.updateMain();
      }

      if (this.flag) {
         if (this.ref != null) {
            PathingWorld pathingWorld = this.ref.getSub();
            if (pathingWorld != null) {
               pathingWorld.update();
            }
         }

         this.no.updateNext();
      }
   }

   public final void apply(@NotNull String string, @NotNull String string2, @Nullable PlanDump.ExecutionTrace arg) {
      Intrinsics.checkNotNullParameter(string, "");
      Intrinsics.checkNotNullParameter(string2, "");
      long longVal = System.currentTimeMillis();
      if (longVal - this.nE >= 2000L) {
         PlanningJob planningJob;
         label16: {
            PlanningSession planningSession = this.nB.get();
            if (planningSession != null) {
               planningJob = planningSession.get();
               if (planningJob != null) {
                  break label16;
               }
            }

            planningJob = this.nB.getAlt();
            if (planningJob == null) {
               return;
            }
         }

         PlanningJob planningJob2 = planningJob;
         this.nE = longVal;
         planningJob2.apply(string, string2, arg);
      }
   }

   public static void apply(PathingSession arg, String string, String string2, PlanDump.ExecutionTrace arg2, int i, Object object) {
      if ((i & 4) != 0) {
         arg2 = arg.getMain();
      }

      arg.apply(string, string2, arg2);
   }

   public final PlanDump.ExecutionTrace getMain() {
      if (this.nt == null) {
         return null;
      }

      Replay replay = this.nt;
      ClientPlayerEntity player2 = Lambda.REF.getMinecraftClient().player;
      MovementSimulationState movementSimulationState;
      if (player2 != null) {
         ClientPlayerEntity player3 = player2;
         boolean flag2 = false;
         movementSimulationState = MovementSimulationState.Companion.compute(MovementSimulationState.REF, player3, false, 2, null);
      } else {
         movementSimulationState = null;
      }

      MovementSimulationState movementSimulationState2 = movementSimulationState;
      return PlanDump.ExecutionTrace.Companion.compute(PlanDump.ExecutionTrace.REF, replay.getMain().getAlt(), replay.get().getInt(), false, movementSimulationState2, null, 16, null);
   }

   public final void applyAlt(@NotNull SafeContext arg, @NotNull String string) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(string, "");
      if (this.flag) {
         apply(this, "stopped", string, null, 4, null);
      }

      Stance stance;
      if (this.flag) {
         stance = this.refAlt;
      } else {
         PublishedPath2 publishedPath2 = this.nq.get();
         stance = publishedPath2 != null ? publishedPath2.getCore() : null;
      }

      String str;
      String str2 = null;
      label34: {
         Stance stance2 = stance;
         BlockPos blockPos2 = arg.getClientPlayerEntity().getBlockPos();
         boolean flag2 = false;
         str = "(" + blockPos2.getX() + ", " + blockPos2.getY() + ", " + blockPos2.getZ() + ")";
         if (stance2 != null) {
            Stance stance3 = stance2;
            boolean flag3 = false;
            str2 = " toward " + stance3;
            if (" toward " + stance3 != null) {
               break label34;
            }
         }

         str2 = "";
      }

      String str3 = str2;
      int num = this.flag ? this.jf : 0;
      if (this.no.getInt() > 0) {
         CommunicationUtils.REF.applyAlt(arg, "Dropping " + this.no.getInt() + " queued route waypoint(s): this leg failed.", "Pathing");
      }

      this.no.update();
      apply(this, false, 1, null);
      this.np = new PathingSession.State.Failed(string);
      CommunicationUtils.REF.applyAlt(arg, "Stopped " + (num == 0 ? "before" : "during") + " continuous replay at " + str + str3 + ": " + string, "Pathing");
   }

   public final void apply(@NotNull SafeContext arg, @NotNull String string) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(string, "");
      boolean flag2;
      if (this.nz != null) {
         Vec3d vec = this.nz;
         boolean flag3 = false;
         flag2 = arg.getClientPlayerEntity().getEntityPos().distanceTo(vec) <= 16.0;
      } else {
         flag2 = false;
      }

      if (!flag2) {
         this.ny = 0;
      }

      if (this.ny >= 8) {
         this.applyAlt(arg, string);
      } else {
         int num = this.ny++;
         this.nz = arg.getClientPlayerEntity().getEntityPos();
         this.apply(arg, string, true, true);
      }
   }

   public final void apply(@NotNull SafeContext arg, @NotNull String string, boolean bl, boolean bl2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(string, "");
      if (!this.flag) {
         this.applyAlt(arg, string);
      } else {
         Rehearsal rehearsal;
         PathingSession pathingSession;
         boolean flag2 = false;
         int num = 0;
         label58: {
            pathingSession = this;
            if (this.nu != null) {
               Rehearsal rehearsal2;
               PathingSession pathingSession2;
               label55: {
                  rehearsal2 = this.nu;
                  Rehearsal rehearsal3 = rehearsal2;
                  pathingSession2 = this;
                  boolean flag3 = false;
                  if (rehearsal3.checkAlt()) {
                     label52: {
                        if (this.nt != null) {
                           TrajectoryExecutionCursor trajectoryExecutionCursor = this.nt.get();
                           if (trajectoryExecutionCursor != null) {
                              num = trajectoryExecutionCursor.getInt();
                              break label52;
                           }
                        }

                        num = 0;
                     }

                     if (num == 0 && rehearsal3.getInt() < 2) {
                        flag2 = true;
                        break label55;
                     }
                  }

                  flag2 = false;
               }

               boolean flag4 = flag2;
               pathingSession = pathingSession2;
               rehearsal = flag4 ? rehearsal2 : null;
               if ((flag4 ? rehearsal2 : null) != null) {
                  rehearsal2 = rehearsal;
                  Rehearsal rehearsal4 = rehearsal2;
                  pathingSession2 = pathingSession2;
                  boolean flag5 = false;
                  int num2 = rehearsal4.getInt();
                  rehearsal4.apply(num2 + 1);
                  rehearsal4.applyNext(false);
                  rehearsal4.applyAlt(true);
                  pathingSession = pathingSession2;
                  rehearsal = rehearsal2;
                  break label58;
               }
            }

            rehearsal = null;
         }

         pathingSession.nu = rehearsal;
         if (!bl) {
            if (this.ref != null) {
               this.ref.update();
            }

            this.ref = null;
         }

         this.nB.updateNext();
         this.nB.apply(bl2 && bl);
         this.nt = null;
         this.nA.update();
         this.nw = nM;
         this.nq.updateSub();
         this.np = new PathingSession.State.Settling(this.getText());
         CommunicationUtils.REF.applyAlt(arg, "Replanning after the certified environment changed: " + string, "Pathing");
      }
   }

   public static void apply(PathingSession arg, SafeContext arg2, String string, boolean bl, boolean bl2, int i, Object object) {
      if ((i & 4) != 0) {
         bl2 = false;
      }

      arg.apply(arg2, string, bl, bl2);
   }

   public final void update() {
      this.no.updateAlt();
   }

   @NotNull
   public final String getText() {
      return this.refAlt.toString();
   }

   @NotNull
   public final PlayerPhysicsProfile compute(@NotNull SafeContext arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      PlayerPhysicsProfile playerPhysicsProfile = this.nG;
      if (playerPhysicsProfile != null && this.nF == arg.getClientPlayerEntity().age) {
         return playerPhysicsProfile;
      }

      PlayerPhysicsProfile playerPhysicsProfile2 = Stance2.compute(PlayerPhysicsProfile.REF.compute(arg.getClientPlayerEntity()), this.nn.get(), this.nn.getAlt().getDoubleAlt());
      PlayerPhysicsProfile playerPhysicsProfile3 = playerPhysicsProfile2;
      boolean flag2 = false;
      this.nG = playerPhysicsProfile3;
      this.nF = arg.getClientPlayerEntity().age;
      return playerPhysicsProfile2;
   }

   public final void updateMain() {
      if (!Lambda.REF.getMinecraftClient().isOnThread()) {
         boolean flag2 = false;
         String str = "PathingSession must be driven from the client thread";
         throw new IllegalStateException(str.toString());
      }
   }

   public final boolean matchesAlt(@NotNull SafeContext arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return arg.getClientPlayerEntity().isTouchingWater() && !arg.getClientPlayerEntity().isOnGround();
   }

   public final boolean matches(@NotNull SafeContext arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return !arg.getClientPlayerEntity().isOnGround() && !arg.getClientPlayerEntity().isTouchingWater() && !arg.getClientPlayerEntity().isClimbing();
   }

   public final void applyMain(@NotNull SafeContext arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      if (this.nx != null) {
         MovementSimulationState movementSimulationState = this.nx.get();
         if (movementSimulationState != null) {
            Rotation rot = movementSimulationState.getNext();
            if (rot != null) {
               Rotation rot2 = rot;
               this.nw = new MovementSimulationInput(0.0, 0.0, arg.getClientPlayerEntity().isTouchingWater(), false, false, false, rot2, null, null, 443, null);
               this.apply(rot2.getDoubleNext(), rot2.getDouble());
               return;
            }
         }
      }
   }

   public static final class AfloatStart {
      @NotNull
      public final MovementSimulationState nO;
      public final int nP;

      public AfloatStart(@NotNull MovementSimulationState arg, int i) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         this.nO = arg;
         this.nP = i;
      }

      @NotNull
      public final MovementSimulationState get() {
         return this.nO;
      }

      public final int getInt() {
         return this.nP;
      }
   }

   public static final class Companion {
      public Companion() {
      }

      @NotNull
      public final MovementSimulationInput getAlt() {
         return PathingSession.nM;
      }

      @NotNull
      public final MovementSimulationInput get() {
         return PathingSession.nN;
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }

   public sealed interface State
      permits PathingSession.State.Aligning,
      PathingSession.State.Complete,
      PathingSession.State.Executing,
      PathingSession.State.Failed,
      PathingSession.State.Idle,
      PathingSession.State.Planning,
      PathingSession.State.Rehearsing,
      PathingSession.State.Settling {
      final class Aligning implements PathingSession.State {
         public final int nQ;
         public final double nR;

         public Aligning(int i, double d) {
            this.nQ = i;
            this.nR = d;
         }

         public final int getIntAlt() {
            return this.nQ;
         }

         public final double getDoubleAlt() {
            return this.nR;
         }

         public final int getInt() {
            return this.nQ;
         }

         public final double getDouble() {
            return this.nR;
         }

         @NotNull
         public final PathingSession.State.Aligning compute(int i, double d) {
            return new PathingSession.State.Aligning(i, d);
         }

         public static PathingSession.State.Aligning compute(PathingSession.State.Aligning arg, int i, double d, int j, Object object) {
            if ((j & 1) != 0) {
               i = arg.nQ;
            }

            if ((j & 2) != 0) {
               d = arg.nR;
            }

            return arg.compute(i, d);
         }

         @NotNull
         @Override
         public String toString() {
            return "Aligning(leg=" + this.nQ + ", yawError=" + this.nR + ")";
         }

         @Override
         public int hashCode() {
            int num = Integer.hashCode(this.nQ);
            return num * 31 + Double.hashCode(this.nR);
         }

         @Override
         public boolean equals(@Nullable Object object) {
            if (this == object) {
               return true;
            } else if (!(object instanceof PathingSession.State.Aligning aligning)) {
               return false;
            } else {
               return this.nQ != aligning.nQ ? false : Double.compare(this.nR, aligning.nR) == 0;
            }
         }
      }

      final class Complete implements PathingSession.State {
         public final int nS;
         public final int nT;

         public Complete(int i, int j) {
            this.nS = i;
            this.nT = j;
         }

         public final int getIntAlt() {
            return this.nS;
         }

         public final int getInt() {
            return this.nT;
         }

         public final int getIntNext() {
            return this.nS;
         }

         public final int getIntMain() {
            return this.nT;
         }

         @NotNull
         public final PathingSession.State.Complete compute(int i, int j) {
            return new PathingSession.State.Complete(i, j);
         }

         public static PathingSession.State.Complete compute(PathingSession.State.Complete arg, int i, int j, int k, Object object) {
            if ((k & 1) != 0) {
               i = arg.nS;
            }

            if ((k & 2) != 0) {
               j = arg.nT;
            }

            return arg.compute(i, j);
         }

         @NotNull
         @Override
         public String toString() {
            return "Complete(frames=" + this.nS + ", legs=" + this.nT + ")";
         }

         @Override
         public int hashCode() {
            int num = Integer.hashCode(this.nS);
            return num * 31 + Integer.hashCode(this.nT);
         }

         @Override
         public boolean equals(@Nullable Object object) {
            if (this == object) {
               return true;
            } else if (!(object instanceof PathingSession.State.Complete aligning)) {
               return false;
            } else {
               return this.nS != aligning.nS ? false : this.nT == aligning.nT;
            }
         }
      }

      final class Executing implements PathingSession.State {
         public final int nU;
         public final int nV;
         public final int nW;

         public Executing(int i, int j, int k) {
            this.nU = i;
            this.nV = j;
            this.nW = k;
         }

         public final int getIntSub() {
            return this.nU;
         }

         public final int getIntAlt() {
            return this.nV;
         }

         public final int getInt() {
            return this.nW;
         }

         public final int getIntNext() {
            return this.nU;
         }

         public final int getIntExtra() {
            return this.nV;
         }

         public final int getIntMain() {
            return this.nW;
         }

         @NotNull
         public final PathingSession.State.Executing compute(int i, int j, int k) {
            return new PathingSession.State.Executing(i, j, k);
         }

         public static PathingSession.State.Executing compute(PathingSession.State.Executing arg, int i, int j, int k, int l, Object object) {
            if ((l & 1) != 0) {
               i = arg.nU;
            }

            if ((l & 2) != 0) {
               j = arg.nV;
            }

            if ((l & 4) != 0) {
               k = arg.nW;
            }

            return arg.compute(i, j, k);
         }

         @NotNull
         @Override
         public String toString() {
            return "Executing(frame=" + this.nU + ", frames=" + this.nV + ", leg=" + this.nW + ")";
         }

         @Override
         public int hashCode() {
            int num = Integer.hashCode(this.nU);
            num = num * 31 + Integer.hashCode(this.nV);
            return num * 31 + Integer.hashCode(this.nW);
         }

         @Override
         public boolean equals(@Nullable Object object) {
            if (this == object) {
               return true;
            } else if (!(object instanceof PathingSession.State.Executing aligning)) {
               return false;
            } else if (this.nU != aligning.nU) {
               return false;
            } else {
               return this.nV != aligning.nV ? false : this.nW == aligning.nW;
            }
         }
      }

      final class Failed implements PathingSession.State {
         @NotNull
         public final String nX;

         public Failed(@NotNull String string) {
            super();
            Intrinsics.checkNotNullParameter(string, "");
            this.nX = string;
         }

         @NotNull
         public final String getTextAlt() {
            return this.nX;
         }

         @NotNull
         public final String getText() {
            return this.nX;
         }

         @NotNull
         public final PathingSession.State.Failed compute(@NotNull String string) {
            Intrinsics.checkNotNullParameter(string, "");
            return new PathingSession.State.Failed(string);
         }

         public static PathingSession.State.Failed compute(PathingSession.State.Failed arg, String string, int i, Object object) {
            if ((i & 1) != 0) {
               string = arg.nX;
            }

            return arg.compute(string);
         }

         @NotNull
         @Override
         public String toString() {
            return "Failed(reason=" + this.nX + ")";
         }

         @Override
         public int hashCode() {
            return this.nX.hashCode();
         }

         @Override
         public boolean equals(@Nullable Object object) {
            if (this == object) {
               return true;
            } else {
               return !(object instanceof PathingSession.State.Failed aligning) ? false : Intrinsics.areEqual(this.nX, aligning.nX);
            }
         }
      }

      final class Idle implements PathingSession.State {
         @NotNull
         public static final PathingSession.State.Idle nY = new PathingSession.State.Idle();

         @NotNull
         @Override
         public String toString() {
            return "Idle";
         }

         @Override
         public int hashCode() {
            return -193047744;
         }

         @Override
         public boolean equals(@Nullable Object object) {
            return this == object ? true : object instanceof PathingSession.State.Idle;
         }
      }

      final class Planning implements PathingSession.State {
         @NotNull
         public final String nZ;

         public Planning(@NotNull String string) {
            super();
            Intrinsics.checkNotNullParameter(string, "");
            this.nZ = string;
         }

         @NotNull
         public final String getText() {
            return this.nZ;
         }

         @NotNull
         public final String getTextAlt() {
            return this.nZ;
         }

         @NotNull
         public final PathingSession.State.Planning compute(@NotNull String string) {
            Intrinsics.checkNotNullParameter(string, "");
            return new PathingSession.State.Planning(string);
         }

         public static PathingSession.State.Planning compute(PathingSession.State.Planning arg, String string, int i, Object object) {
            if ((i & 1) != 0) {
               string = arg.nZ;
            }

            return arg.compute(string);
         }

         @NotNull
         @Override
         public String toString() {
            return "Planning(goal=" + this.nZ + ")";
         }

         @Override
         public int hashCode() {
            return this.nZ.hashCode();
         }

         @Override
         public boolean equals(@Nullable Object object) {
            if (this == object) {
               return true;
            } else {
               return !(object instanceof PathingSession.State.Planning aligning) ? false : Intrinsics.areEqual(this.nZ, aligning.nZ);
            }
         }
      }

      final class Rehearsing implements PathingSession.State {
         @NotNull
         public final String oa;
         public final int ob;
         @Nullable
         public final Integer oc;
         public final boolean od;

         public Rehearsing(@NotNull String string, int i, @Nullable Integer integer, boolean bl) {
            super();
            Intrinsics.checkNotNullParameter(string, "");
            this.oa = string;
            this.ob = i;
            this.oc = integer;
            this.od = bl;
         }

         @NotNull
         public final String getTextAlt() {
            return this.oa;
         }

         public final int getIntAlt() {
            return this.ob;
         }

         @Nullable
         public final Integer getInteger() {
            return this.oc;
         }

         public final boolean checkAlt() {
            return this.od;
         }

         @NotNull
         public final String getText() {
            return this.oa;
         }

         public final int getInt() {
            return this.ob;
         }

         @Nullable
         public final Integer getIntegerAlt() {
            return this.oc;
         }

         public final boolean check() {
            return this.od;
         }

         @NotNull
         public final PathingSession.State.Rehearsing compute(@NotNull String string, int i, @Nullable Integer integer, boolean bl) {
            Intrinsics.checkNotNullParameter(string, "");
            return new PathingSession.State.Rehearsing(string, i, integer, bl);
         }

         public static PathingSession.State.Rehearsing compute(
            PathingSession.State.Rehearsing arg, String string, int i, Integer integer, boolean bl, int j, Object object
         ) {
            if ((j & 1) != 0) {
               string = arg.oa;
            }

            if ((j & 2) != 0) {
               i = arg.ob;
            }

            if ((j & 4) != 0) {
               integer = arg.oc;
            }

            if ((j & 8) != 0) {
               bl = arg.od;
            }

            return arg.compute(string, i, integer, bl);
         }

         @NotNull
         @Override
         public String toString() {
            return "Rehearsing(goal=" + this.oa + ", improvements=" + this.ob + ", bestFrames=" + this.oc + ", finished=" + this.od + ")";
         }

         @Override
         public int hashCode() {
            int num = this.oa.hashCode();
            num = num * 31 + Integer.hashCode(this.ob);
            num = num * 31 + (this.oc == null ? 0 : this.oc.hashCode());
            return num * 31 + Boolean.hashCode(this.od);
         }

         @Override
         public boolean equals(@Nullable Object object) {
            if (this == object) {
               return true;
            } else if (!(object instanceof PathingSession.State.Rehearsing aligning)) {
               return false;
            } else if (!Intrinsics.areEqual(this.oa, aligning.oa)) {
               return false;
            } else if (this.ob != aligning.ob) {
               return false;
            } else {
               return !Intrinsics.areEqual(this.oc, aligning.oc) ? false : this.od == aligning.od;
            }
         }
      }

      final class Settling implements PathingSession.State {
         @NotNull
         public final String oe;

         public Settling(@NotNull String string) {
            super();
            Intrinsics.checkNotNullParameter(string, "");
            this.oe = string;
         }

         @NotNull
         public final String getTextAlt() {
            return this.oe;
         }

         @NotNull
         public final String getText() {
            return this.oe;
         }

         @NotNull
         public final PathingSession.State.Settling compute(@NotNull String string) {
            Intrinsics.checkNotNullParameter(string, "");
            return new PathingSession.State.Settling(string);
         }

         public static PathingSession.State.Settling compute(PathingSession.State.Settling arg, String string, int i, Object object) {
            if ((i & 1) != 0) {
               string = arg.oe;
            }

            return arg.compute(string);
         }

         @NotNull
         @Override
         public String toString() {
            return "Settling(goal=" + this.oe + ")";
         }

         @Override
         public int hashCode() {
            return this.oe.hashCode();
         }

         @Override
         public boolean equals(@Nullable Object object) {
            if (this == object) {
               return true;
            } else {
               return !(object instanceof PathingSession.State.Settling aligning) ? false : Intrinsics.areEqual(this.oe, aligning.oe);
            }
         }
      }
   }
}
