package kuro.neo.pathing.session;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.lambda.config.automation.AutomationConfig;
import kuro.neo.lambda.config.blocks.PathingRenderConfig;
import kuro.neo.lambda.context.Automated;
import kuro.neo.lambda.context.AutomatedSafeContext;
import kuro.neo.lambda.context.SafeContext;
import kuro.neo.lambda.event.EventFlow;
import kuro.neo.lambda.event.events.ConnectionEvent;
import kuro.neo.lambda.event.events.MovementEvent;
import kuro.neo.lambda.event.events.PacketEvent;
import kuro.neo.lambda.event.events.TickEvent;
import kuro.neo.lambda.event.events.WorldEvent;
import kuro.neo.lambda.event.listener.SafeListener;
import kuro.neo.lambda.event.listener.UnsafeListener;
import kuro.neo.lambda.interaction.managers.Manager;
import kuro.neo.lambda.interaction.managers.interacting.InteractManager;
import kuro.neo.lambda.interaction.managers.rotating.RotationManager;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.core.Stance2;
import kuro.neo.pathing.debug.PlanningDebugChannel;
import kuro.neo.pathing.world.streaming.PathingWorld;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class PathingManager extends Manager<PathingRequest> {
   @NotNull
   public static final PathingManager mU = new PathingManager();
   @Nullable
   public static PathingSession mV;
   @Nullable
   public static PathingSession mW;
   public static long mX;
   @NotNull
   public static volatile PathingRenderConfig mY = AutomationConfig.REF.get().getSub();
   @NotNull
   public static final WaypointRoute mZ = new WaypointRoute();
   @Nullable
   public static PlanningJourney na;
   public static long nb;
   public static final long nc = 30000L;

   public PathingManager() {
      super(0);
   }

   @NotNull
   public final PathingRenderConfig getSub() {
      return mY;
   }

   @NotNull
   public final PathingSession.State getCore() {
      if (mV != null) {
         PathingSession.State state = mV.get_12();
         if (state != null) {
            return state;
         }
      }

      return PathingSession.State.Idle.nY;
   }

   @NotNull
   public final Telemetry getAlt() {
      if (mV != null) {
         Telemetry telemetry = mV.getExtra();
         if (telemetry != null) {
            return telemetry;
         }
      }

      return Telemetry.qN.get();
   }

   public final boolean check() {
      return (mV != null ? mV.checkNext() : false) || this.getAux() != null || mZ.getInt() > 0;
   }

   public final void apply(@NotNull PlanningJourney arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      if (na != null) {
         na.update();
      }

      na = arg;
      nb = System.currentTimeMillis();
   }

   public final PlanningJourney getMain() {
      if (na == null) {
         return null;
      }

      PlanningJourney planningJourney = na;
      na = null;
      if (System.currentTimeMillis() - nb <= 30000L) {
         return planningJourney;
      }

      planningJourney.update();
      return null;
   }

   public final boolean matches(@NotNull SafeContext arg, @NotNull PathingRequest arg2, @NotNull Stance arg3) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      if (mV != null) {
         PathingSession pathingSession = mV;
         PathingSession pathingSession2 = pathingSession;
         boolean flag = false;
         PathingSession pathingSession3 = pathingSession2.get_10() == arg2 ? pathingSession : null;
         if (pathingSession3 != null) {
            PathingSession pathingSession4 = pathingSession3;
            PathingSession pathingSession5 = pathingSession4;
            boolean flag2 = false;
            return pathingSession5.matches(arg, arg3);
         }
      }

      return false;
   }

   @Nullable
   public final PathingWorld getEx() {
      if (mV != null) {
         PlanningJourney planningJourney = mV.get_17();
         if (planningJourney != null) {
            return planningJourney.getSub();
         }
      }

      return null;
   }

   public final boolean matches(@NotNull PathingRequest arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return this.getAux() != arg && (mV != null ? mV.matches(arg) : true);
   }

   @Nullable
   public final PathingSession.State compute(@NotNull PathingRequest arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      PathingSession.State state;
      if (this.getAux() == arg) {
         state = new PathingSession.State.Settling(arg.getNext().toString());
      } else {
         if (mV != null) {
            PathingSession pathingSession = mV;
            PathingSession pathingSession2 = pathingSession;
            boolean flag = false;
            PathingSession pathingSession3 = pathingSession2.get_10() == arg ? pathingSession : null;
            if (pathingSession3 != null) {
               return pathingSession3.get_12();
            }
         }

         state = null;
      }

      return state;
   }

   @Nullable
   public final PathingRequest compute(@NotNull Automated arg, @NotNull List<Stance> list) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(list, "");
      PathingSession pathingSession;
      if (mV != null) {
         PathingSession pathingSession2;
         boolean flag = false;
         label27: {
            pathingSession2 = mV;
            PathingSession pathingSession3 = pathingSession2;
            boolean flag2 = false;
            if (pathingSession3.checkNext()) {
               Rehearsal rehearsal = pathingSession3.get_16();
               if (Intrinsics.areEqual(rehearsal != null ? rehearsal.getList() : null, list)) {
                  flag = true;
                  break label27;
               }
            }

            flag = false;
         }

         pathingSession = flag ? pathingSession2 : null;
      } else {
         pathingSession = null;
      }

      PathingSession pathingSession4 = pathingSession;
      if (pathingSession4 != null) {
         pathingSession4.apply(true);
         return pathingSession4.get_10();
      } else {
         return WaypointRoute.compute(mZ, arg, list, false, 4, null);
      }
   }

   @Nullable
   public final PathingRequest computeAlt(@NotNull Automated arg, @NotNull List<Stance> list) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(list, "");
      return mZ.compute(arg, list, true);
   }

   public final void updateAlt() {
      RotationManager.updateMain();
      mZ.update();
      if (mV != null) {
         mV.updateAlt();
      }
   }

   public final void update() {
      RotationManager.updateMain();
      if (na != null) {
         na.update();
      }

      na = null;
      mZ.update();
      if (mV != null) {
         PathingSession.apply(mV, false, 1, null);
      }

      mV = null;
      PlanningDebugChannel.REF.update();
   }

   public void apply(@NotNull AutomatedSafeContext arg, @NotNull PathingRequest arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      if (arg2.checkAlt()) {
         if (!Intrinsics.areEqual(arg2.getNext(), mZ.get())) {
            mZ.update();
         }

         Stance stance = Stance2.compute(arg.getClientPlayerEntity(), arg2.getNext());
         PathingSession pathingSession = mV;
         PlanningJourney planningJourney = null;
         planningJourney = pathingSession != null ? pathingSession.get_18() : null;
         if (pathingSession != null ? !pathingSession.checkNext() : true) {
            if (planningJourney != null) {
               planningJourney.update();
            }

            planningJourney = this.getMain();
         }

         PlanningJourney planningJourney2 = mZ.compute(stance);
         if (planningJourney2 != null) {
            PlanningJourney planningJourney3 = planningJourney2;
            boolean flag = false;
            if (planningJourney != null) {
               planningJourney.update();
            }

            planningJourney = planningJourney3;
         }

         if (pathingSession != null) {
            PathingSession pathingSession2 = pathingSession;
            PathingSession pathingSession3 = pathingSession2;
            boolean flag2 = false;
            PathingSession pathingSession4 = pathingSession3.checkNext() ? pathingSession2 : null;
            if (pathingSession4 != null) {
               PathingSession.apply(pathingSession4, "superseded", "a new request toward " + stance + " replaced the session", null, 4, null);
            }
         }

         if (pathingSession != null) {
            PathingSession.apply(pathingSession, false, 1, null);
         }

         if (planningJourney != null && !Intrinsics.areEqual(planningJourney.getNext(), stance) && !planningJourney.matches(stance)) {
            planningJourney.update();
            planningJourney = null;
         }

         PlanningDebugChannel.REF.update();
         PathingSession pathingSession5 = new PathingSession(arg2, planningJourney, mZ);
         mV = pathingSession5;
         mY = arg2.getSub();
         PathingSession pathingSession6 = pathingSession5;
         boolean flag3 = false;
         pathingSession6.applySub(arg);
      }
   }

   public final void apply(PathingSession arg) {
      PathingSession pathingSession;
      if (arg != null) {
         PathingSession pathingSession2 = arg;
         PathingSession pathingSession3 = pathingSession2;
         boolean flag = false;
         pathingSession = pathingSession3.check() ? pathingSession2 : null;
      } else {
         pathingSession = null;
      }

      PathingSession pathingSession4 = pathingSession;
      if (mW != null) {
         PathingSession pathingSession5 = mW;
         PathingSession pathingSession6 = pathingSession5;
         boolean flag2 = false;
         pathingSession = pathingSession6 != pathingSession4 ? pathingSession5 : null;
         if ((pathingSession6 != pathingSession4 ? pathingSession5 : null) != null) {
            pathingSession6 = pathingSession;
            flag2 = false;
            RotationManager.REF.apply(pathingSession6);
            InteractManager.REF.apply(pathingSession6);
            mW = null;
         }
      }

      if (pathingSession4 != null) {
         mW = pathingSession4;
         RotationManager.REF.applyAlt(pathingSession4);
         if (pathingSession4.get_10().get().checkEx()) {
            InteractManager.REF.applyAlt(pathingSession4);
         } else {
            InteractManager.REF.apply(pathingSession4);
         }
      }
   }

   public static final boolean checkAlt() {
      return mV != null ? mV.check() : false;
   }

   public static final int getInt() {
      return 2147483646;
   }

   static {
      RotationManager.REF.apply(PathingManager::checkAlt);
      UnsafeListener.Companion companion = UnsafeListener.REF;
      Function0 function0 = UnsafeListener.Companion.Part3.REF;
      boolean flag = false;
      UnsafeListener unsafeListener = new UnsafeListener(((Number)function0.invoke()).intValue(), new PathingManager$Part7());
      EventFlow.REF.apply(ConnectionEvent.Disconnect.class, unsafeListener.getInt(), ev -> { unsafeListener.apply((kuro.neo.lambda.event.Event)ev); return kotlin.Unit.INSTANCE; });
      companion = UnsafeListener.REF;
      function0 = UnsafeListener.Companion.Part3.REF;
      flag = false;
      UnsafeListener ul2 = new UnsafeListener(((Number)function0.invoke()).intValue(), new PathingManager$Part3());
      EventFlow.REF.apply(WorldEvent.BlockUpdate.Client.class, ul2.getInt(), ev -> { ul2.apply((kuro.neo.lambda.event.Event)ev); return kotlin.Unit.INSTANCE; });
      companion = UnsafeListener.REF;
      function0 = UnsafeListener.Companion.Part3.REF;
      flag = false;
      UnsafeListener ul3 = new UnsafeListener(((Number)function0.invoke()).intValue(), new PathingManager$Part());
      EventFlow.REF.apply(PacketEvent.Receive.Pre.class, ul3.getInt(), ev -> { ul3.apply((kuro.neo.lambda.event.Event)ev); return kotlin.Unit.INSTANCE; });
      companion = UnsafeListener.REF;
      function0 = UnsafeListener.Companion.Part3.REF;
      flag = false;
      UnsafeListener ul4 = new UnsafeListener(((Number)function0.invoke()).intValue(), new PathingManager$Part8());
      EventFlow.REF.apply(WorldEvent.ChunkEvent.Load.class, ul4.getInt(), ev -> { ul4.apply((kuro.neo.lambda.event.Event)ev); return kotlin.Unit.INSTANCE; });
      companion = UnsafeListener.REF;
      function0 = UnsafeListener.Companion.Part3.REF;
      flag = false;
      UnsafeListener ul5 = new UnsafeListener(((Number)function0.invoke()).intValue(), new PathingManager$Part4());
      EventFlow.REF.apply(WorldEvent.ChunkEvent.Unload.class, ul5.getInt(), ev -> { ul5.apply((kuro.neo.lambda.event.Event)ev); return kotlin.Unit.INSTANCE; });
      SafeListener.Companion companion2 = SafeListener.REF;
      function0 = SafeListener.Companion.Part3.REF;
      flag = false;
      SafeListener safeListener = new SafeListener(((Number)function0.invoke()).intValue(), new PathingManager$Part2());
      EventFlow.REF.apply(TickEvent.Pre.class, safeListener.getInt(), ev -> { safeListener.apply((kuro.neo.lambda.event.Event)ev); return kotlin.Unit.INSTANCE; });
      SafeListener.Companion companion3 = SafeListener.REF;
      function0 = SafeListener.Companion.Part3.REF;
      flag = false;
      SafeListener safeListener2 = new SafeListener(((Number)function0.invoke()).intValue(), new PathingManager$Part5());
      EventFlow.REF.apply(TickEvent.Input.Post.class, safeListener2.getInt(), ev -> { safeListener2.apply((kuro.neo.lambda.event.Event)ev); return kotlin.Unit.INSTANCE; });
      SafeListener.Companion companion4 = SafeListener.REF;
      function0 = PathingManager::getInt;
      flag = false;
      SafeListener safeListener3 = new SafeListener(((Number)function0.invoke()).intValue(), new PathingManager$Part6());
      EventFlow.REF.apply(MovementEvent.InputUpdate.class, safeListener3.getInt(), ev -> { safeListener3.apply((kuro.neo.lambda.event.Event)ev); return kotlin.Unit.INSTANCE; });
   }

   public static final PathingSession getNext() { return mV; }
   public static final PlanningJourney getExtra() { return na; }
   public static final long getLong() { return mX; }
   public static final void apply(long value) { mX = value; }
   public static final void apply(PathingManager self, PathingSession session) { self.apply(session); }
}
