package kuro.neo.pathing.session;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.lambda.Lambda;
import kuro.neo.lambda.context.Automated;
import kuro.neo.lambda.interaction.managers.Request;
import kuro.neo.lambda.util.CommunicationUtils;
import kuro.neo.pathing.core.ArrivalMode;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.core.Stance2;
import kuro.neo.pathing.physics.MovementSimulationState;
import kuro.neo.pathing.rollout.SimulatedTrajectoryFrame;
import kuro.neo.pathing.search.PublishedPath2;
import kuro.neo.pathing.world.streaming.PathingWorld;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.chunk.ChunkSection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class WaypointRoute {
   @NotNull
   public final ArrayDeque<WaypointRoute.Group> rn = new ArrayDeque();
   @Nullable
   public Automated ref;
   @Nullable
   public Stance ro;
   @Nullable
   public PlanningJourney rp;

   @Nullable
   public final Stance get() {
      return this.ro;
   }

   public final int getInt() {
      Iterable items = (Iterable)this.rn;
      int num = 0;

      for (Object obj : items) {
         WaypointRoute.Group group = (WaypointRoute.Group)obj;
         int num2 = num;
         boolean flag = false;
         int num3 = group.getInt();
         num = num2 + num3;
      }

      return num;
   }

   @Nullable
   public final PathingRequest compute(@NotNull Automated arg, @NotNull List<Stance> list, boolean bl) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(list, "");
      this.update();
      if (list.isEmpty()) {
         return null;
      }

      this.ref = arg;
      List list2;
      if (arg.get().getAlt() == ArrivalMode.REFAlt) {
         list2 = CollectionsKt.listOf(new WaypointRoute.Group(CollectionsKt.dropLast(list, 1), (Stance)CollectionsKt.last(list)));
      } else {
         Iterable items = list;
         boolean flag = false;
         Iterable items2 = items;
         ArrayList list3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
         boolean flag2 = false;

         for (Object obj : items2) {
            Stance stance = (Stance)obj;
            ArrayList list4 = list3;
            boolean flag3 = false;
            list4.add(new WaypointRoute.Group(CollectionsKt.emptyList(), stance));
         }

         list2 = list3;
      }

      List list5 = list2;
      WaypointRoute.Group group = (WaypointRoute.Group)CollectionsKt.first(list5);
      this.rn.addAll(CollectionsKt.drop(list5, 1));
      this.ro = group.get();
      Stance stance2 = group.get();
      List list6 = group.getList();
      List list7 = list;
      List list8 = list6;
      Stance stance3 = stance2;
      Automated automated = arg;
      boolean flag4 = false;
      boolean flag5 = bl;
      List list9 = flag5 ? list7 : null;
      List list10 = list8;
      Stance stance4 = stance3;
      Automated automated2 = automated;
      return (PathingRequest)Request.compute(new PathingRequest(automated2, stance4, list10, list9), false, 1, null);
   }

   public static PathingRequest compute(WaypointRoute arg, Automated arg2, List list, boolean bl, int i, Object object) {
      if ((i & 4) != 0) {
         bl = false;
      }

      return arg.compute(arg2, list, bl);
   }

   public final void update() {
      this.rn.clear();
      this.ref = null;
      this.ro = null;
      if (this.rp != null) {
         this.rp.update();
      }

      this.rp = null;
   }

   @Nullable
   public final PlanningJourney compute(@NotNull Stance arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      if (this.rp != null) {
         PlanningJourney planningJourney = this.rp;
         PlanningJourney planningJourney2 = planningJourney;
         boolean flag = false;
         PlanningJourney planningJourney3 = Intrinsics.areEqual(planningJourney2.getNext(), arg) ? planningJourney : null;
         if (planningJourney3 != null) {
            PlanningJourney planningJourney4 = planningJourney3;
            this.rp = null;
            return planningJourney4;
         }
      }

      return null;
   }

   public final void apply(@NotNull ClientPlayerEntity clientPlayerEntity, @NotNull PathingRequest arg, @Nullable PublishedPath2 arg2) {
      Intrinsics.checkNotNullParameter(clientPlayerEntity, "");
      Intrinsics.checkNotNullParameter(arg, "");
      WaypointRoute.Group group = (WaypointRoute.Group)this.rn.firstOrNull();
      if (group != null) {
         WaypointRoute.Group group2 = group;
         if (arg2 != null && !arg2.check()) {
            SimulatedTrajectoryFrame simulatedTrajectoryFrame = (SimulatedTrajectoryFrame)CollectionsKt.lastOrNull(arg2.getAlt().getListMain());
            if (simulatedTrajectoryFrame != null) {
               MovementSimulationState movementSimulationState = simulatedTrajectoryFrame.getAlt();
               if (movementSimulationState != null) {
                  MovementSimulationState movementSimulationState2 = movementSimulationState;
                  Stance stance = Stance2.compute(clientPlayerEntity, group2.get());
                  if (Intrinsics.areEqual(this.rp != null ? this.rp.getNext() : null, stance)) {
                     return;
                  }

                  if (this.rp != null) {
                     this.rp.update();
                  }

                  this.rp = null;
                  PlanningPreparationResult planningPreparationResult = Stance2.compute(clientPlayerEntity, arg, group2.get(), group2.getList(), movementSimulationState2);
                  if (planningPreparationResult instanceof PlanningPreparationResult.Ready) {
                     PlanningPreparation planningPreparation = ((PlanningPreparationResult.Ready)planningPreparationResult).getAlt();
                     this.rp = PlanningJourney.oN.compute(planningPreparation, clientPlayerEntity);
                     Lambda.REF.getLogger().info("Pre-warming the next route leg toward {}", planningPreparation.getNext());
                     return;
                  }

                  return;
               }
            }
         }
      }
   }

   public final void updateAlt() {
      if (this.ref != null) {
         Automated automated = this.ref;
         WaypointRoute.Group group = (WaypointRoute.Group)this.rn.removeFirstOrNull();
         if (group == null) {
            this.update();
         } else {
            WaypointRoute.Group group2;
            Stance stance;
            String str;
            WaypointRoute waypointRoute;
            CommunicationUtils communicationUtils = null;
            CommunicationUtils communicationUtils2 = null;
            label43: {
               group2 = group;
               this.ro = group2.get();
               CommunicationUtils communicationUtils3 = CommunicationUtils.REF;
               stance = group2.get();
               Integer numObj = group2.getList().size();
               int num = numObj.intValue();
               Stance stance2 = stance;
               WaypointRoute waypointRoute2 = this;
               CommunicationUtils communicationUtils4 = communicationUtils3;
               int num2 = 0;
               boolean flag = num > 0;
               communicationUtils2 = communicationUtils4;
               waypointRoute = waypointRoute2;
               stance = stance2;
               Integer numObj2 = flag ? numObj : null;
               if ((flag ? numObj : null) != null) {
                  num2 = numObj2.intValue();
                  stance2 = stance2;
                  waypointRoute2 = waypointRoute2;
                  communicationUtils4 = communicationUtils4;
                  boolean flag2 = false;
                  String str2 = " through " + num2 + " waypoint(s)";
                  communicationUtils2 = communicationUtils4;
                  waypointRoute = waypointRoute2;
                  stance = stance2;
                  str = str2;
                  if (str2 != null) {
                     break label43;
                  }
               }

               str = "";
            }

            String str3;
            label37: {
               Integer numObj3 = this.getInt();
               int num3 = numObj3.intValue();
               String str4 = str;
               Stance stance3 = stance;
               WaypointRoute waypointRoute3 = waypointRoute;
               CommunicationUtils communicationUtils5 = communicationUtils2;
               int num4 = 0;
               boolean flag3 = num3 > 0;
               communicationUtils = communicationUtils5;
               waypointRoute = waypointRoute3;
               stance = stance3;
               str = str4;
               Integer numObj4 = flag3 ? numObj3 : null;
               if ((flag3 ? numObj3 : null) != null) {
                  num4 = numObj4.intValue();
                  str4 = str4;
                  stance3 = stance3;
                  waypointRoute3 = waypointRoute3;
                  communicationUtils5 = communicationUtils5;
                  boolean flag4 = false;
                  String str5 = ", " + num4 + " more after it";
                  communicationUtils = communicationUtils5;
                  waypointRoute = waypointRoute3;
                  stance = stance3;
                  str = str4;
                  str3 = str5;
                  if (str5 != null) {
                     break label37;
                  }
               }

               str3 = "";
            }

            communicationUtils.applyNext(waypointRoute, "Route: continuing to " + stance + str + str3 + ".", "Pathing");
            Request.compute(new PathingRequest(automated, group2.get(), group2.getList(), null, 8, null), false, 1, null);
         }
      }
   }

   public final void updateNext() {
      if (this.rp != null) {
         PathingWorld pathingWorld = this.rp.getSub();
         if (pathingWorld != null) {
            pathingWorld.update();
         }
      }
   }

   public final void apply(@NotNull BlockPos blockPos) {
      Intrinsics.checkNotNullParameter(blockPos, "");
      if (this.rp != null) {
         PathingWorld pathingWorld = this.rp.getSub();
         if (pathingWorld != null) {
            pathingWorld.apply(blockPos);
         }
      }
   }

   public final void apply(int i, int j) {
      if (this.rp != null) {
         PathingWorld pathingWorld = this.rp.getSub();
         if (pathingWorld != null) {
            pathingWorld.apply(i, j);
         }
      }
   }

   public final void apply(int i, int j, @Nullable ChunkSection[] chunkSections) {
      if (this.rp != null) {
         PathingWorld pathingWorld = this.rp.getSub();
         if (pathingWorld != null) {
            pathingWorld.apply(i, j, chunkSections);
         }
      }
   }

   public static final class Group {
      @NotNull
      public final List<Stance> rq;
      @NotNull
      public final Stance rr;

      public Group(@NotNull List<Stance> list, @NotNull Stance arg) {
         super();
         Intrinsics.checkNotNullParameter(list, "");
         Intrinsics.checkNotNullParameter(arg, "");
         this.rq = list;
         this.rr = arg;
      }

      @NotNull
      public final List<Stance> getList() {
         return this.rq;
      }

      @NotNull
      public final Stance get() {
         return this.rr;
      }

      public final int getInt() {
         return this.rq.size() + 1;
      }
   }
}
