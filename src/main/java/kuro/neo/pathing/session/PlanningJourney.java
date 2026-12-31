package kuro.neo.pathing.session;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.actions.SimpleMoveOptions;
import kuro.neo.pathing.coarse.CoarsePlanner;
import kuro.neo.pathing.coarse.CoarsePlanningState;
import kuro.neo.pathing.coarse.SharedEdges;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.world.CoarseVoxelView;
import kuro.neo.pathing.world.RememberedTerrain;
import kuro.neo.pathing.world.snapshot.CellEdit;
import kuro.neo.pathing.world.snapshot.DoorToggle;
import kuro.neo.pathing.world.snapshot.HazardRules;
import kuro.neo.pathing.world.snapshot.SnapshotSimulationEnvironment;
import kuro.neo.pathing.world.store.BaritoneCache;
import kuro.neo.pathing.world.store.TerrainRecorder;
import kuro.neo.pathing.world.store.TerrainStores;
import kuro.neo.pathing.world.streaming.MinecraftTerrainSource;
import kuro.neo.pathing.world.streaming.PathingWorld;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class PlanningJourney {
   @NotNull
   public static final PlanningJourney.Companion oN = new PlanningJourney.Companion();
   @NotNull
   public final PlanningPreparation oO;
   @NotNull
   public final PathingWorld oP;
   @Nullable
   public final TerrainRecorder oQ;
   @NotNull
   public Stance ref;
   @NotNull
   public final SnapshotSimulationEnvironment oR;
   @NotNull
   public final List<Stance> oS;
   @NotNull
   public final List<Stance> oT;
   @NotNull
   public CoarseService oU;
   @NotNull
   public final ConcurrentHashMap<Long, Boolean> oV;

   public PlanningJourney(PlanningPreparation arg, PathingWorld arg2, TerrainRecorder arg3, BaritoneCache arg4) {
      this.oO = arg;
      this.oP = arg2;
      this.oQ = arg3;
      this.ref = this.oO.getNext();
      this.oR = this.oP.getAlt();
      this.oS = CollectionsKt.plus(this.oO.getListMain(), this.oO.getNext());
      this.oT = CollectionsKt.plus(CollectionsKt.listOf(this.oO.get_10()), this.oO.getListMain());
      CoarseService coarseService = new CoarseService(this.oP, this.oS, () -> computeList(this, arg4), this.oT, this.oO.getIntAux(), !this.oO.checkSub());
      CoarseService coarseService2 = coarseService;
      PlanningJourney planningJourney = this;
      boolean flag = false;
      coarseService2.updateAlt();
      planningJourney.oU = coarseService;
      this.oV = new ConcurrentHashMap<>();
   }

   @NotNull
   public final PathingWorld getSub() {
      return this.oP;
   }

   @Nullable
   public final TerrainRecorder getMain() {
      return this.oQ;
   }

   @NotNull
   public final Stance getNext() {
      return this.ref;
   }

   @NotNull
   public final HazardRules getAlt() {
      return this.oO.get_14().getAlt();
   }

   public final List<CoarsePlanningState> computeList(BaritoneCache arg) {
      SnapshotSimulationEnvironment.RememberingView rememberingView;
      if (arg != null) {
         BaritoneCache baritoneCache = arg;
         boolean flag = false;
         rememberingView = this.oR.compute(baritoneCache.computeFunction1(CollectionsKt.plus(this.oT, this.oS)), (x, z) -> this.oP.matchesAlt(x, z));
      } else {
         rememberingView = null;
      }

      SnapshotSimulationEnvironment.RememberingView rememberingView2 = rememberingView;
      SharedEdges sharedEdges = new SharedEdges(this.oS);
      Iterable items = (Iterable)CollectionsKt.getIndices(this.oS);
      boolean flag2 = false;
      Iterable items2 = items;
      ArrayList list = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
      boolean flag3 = false;
      Iterator iter = items2.iterator();

      while (iter.hasNext()) {
         int num = ((IntIterator)iter).nextInt();
         int num2 = num;
         ArrayList list2 = list;
         boolean flag4 = false;
         List list3 = num2 == CollectionsKt.getLastIndex(this.oS) ? this.oO.getListNext() : CollectionsKt.emptyList();
         CoarseVoxelView var10000_env = rememberingView2 != null ? (CoarseVoxelView)rememberingView2 : this.oR;
         SimpleMoveOptions simpleMoveOptions = this.oO.get_14();
         Stance stance = this.oT.get(num2);
         Stance stance2 = this.oS.get(num2);
         RememberedTerrain rememberedTerrain = rememberingView2;
         SharedEdges sharedEdges2 = sharedEdges;
         List list4 = list3;
         RememberedTerrain rememberedTerrain2 = rememberedTerrain;
         Stance stance3 = stance2;
         Stance stance4 = stance;
         SimpleMoveOptions simpleMoveOptions2 = simpleMoveOptions;
         CoarseVoxelView coarseVoxelView = var10000_env;
         boolean flag5 = false;
         boolean flag6 = list3.isEmpty();
         SharedEdges sharedEdges3 = flag6 ? sharedEdges2 : null;
         List list5 = list4;
         RememberedTerrain rememberedTerrain3 = rememberedTerrain2;
         Stance stance5 = stance3;
         Stance stance6 = stance4;
         SimpleMoveOptions simpleMoveOptions3 = simpleMoveOptions2;
         CoarseVoxelView coarseVoxelView2 = coarseVoxelView;
         list2.add(new CoarsePlanningState(coarseVoxelView2, simpleMoveOptions3, stance6, stance5, rememberedTerrain3, list5, sharedEdges3));
      }

      return list;
   }

   @NotNull
   public final CoarseService get() {
      return this.oU;
   }

   public final void apply(@NotNull BlockPos blockPos, boolean bl) {
      Intrinsics.checkNotNullParameter(blockPos, "");
      DoorToggle doorToggle = this.oP.getAlt().computeExtra(blockPos.getX(), blockPos.getY(), blockPos.getZ());
      if (doorToggle != null) {
         DoorToggle doorToggle2 = doorToggle;
         this.oV.putIfAbsent(blockPos.asLong(), !bl);
         if (doorToggle2.getIntAlt() != 0) {
            this.oV.putIfAbsent(BlockPos.asLong(blockPos.getX(), blockPos.getY() + doorToggle2.getIntAlt(), blockPos.getZ()), !bl);
         }
      }
   }

   @NotNull
   public final List<CellEdit> getList() {
      Map map = this.oV;
      boolean flag = false;
      Map map2 = map;
      ArrayList list = new ArrayList();
      boolean flag2 = false;
      Map map3 = map2;
      boolean flag3 = false;

      for (Entry mapEntry : (Iterable<Entry>)map3.entrySet()) {
         CellEdit cellEdit;
         label32: {
            Entry mapEntry2 = mapEntry;
            boolean flag4 = false;
            Entry mapEntry3 = mapEntry2;
            boolean flag5 = false;
            long longVal = ((Number)mapEntry3.getKey()).longValue();
            boolean flag6 = (Boolean)mapEntry3.getValue();
            int num = BlockPos.unpackLongX(longVal);
            int num2 = BlockPos.unpackLongY(longVal);
            int num3 = BlockPos.unpackLongZ(longVal);
            DoorToggle doorToggle = this.oP.getAlt().computeExtra(num, num2, num3);
            if (doorToggle != null) {
               DoorToggle doorToggle2 = doorToggle;
               DoorToggle doorToggle3 = doorToggle2;
               boolean flag7 = false;
               DoorToggle doorToggle4 = doorToggle3.check() != flag6 ? doorToggle2 : null;
               if (doorToggle4 != null) {
                  doorToggle3 = doorToggle4;
                  flag7 = false;
                  cellEdit = new CellEdit(num, num2, num3, doorToggle3.compute(doorToggle3.check()));
                  break label32;
               }
            }

            cellEdit = null;
         }

         if (cellEdit != null) {
            CellEdit cellEdit2 = cellEdit;
            boolean flag8 = false;
            list.add(cellEdit2);
         }
      }

      return list;
   }

   public final boolean matches(@NotNull Stance arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      if (!this.oO.getListMain().isEmpty()) {
         return false;
      }

      if (Intrinsics.areEqual(arg, this.ref)) {
         return true;
      }

      this.ref = arg;
      this.oU.apply(CollectionsKt.getLastIndex(this.oS), arg);
      return true;
   }

   public final void update() {
      this.oU.close();
      this.oP.updateAlt();
   }

   public final boolean matches(@NotNull PlanningPreparation arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return Intrinsics.areEqual(this.ref, arg.getNext())
         && Intrinsics.areEqual(this.oO.get_14(), arg.get_14())
         && this.oO.getIntCore() == arg.getIntCore()
         && this.oO.get_13().matches(arg.get_13())
         && this.oO.getListMain().size() >= arg.getListMain().size()
         && Intrinsics.areEqual(CollectionsKt.takeLast(this.oO.getListMain(), arg.getListMain().size()), arg.getListMain());
   }

   public final int computeInt(@NotNull PlanningPreparation arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return this.oS.size() - (arg.getListMain().size() + 1);
   }

   @NotNull
   public final CoarsePlanner compute(int i) {
      return this.oU.computeAlt(i);
   }

   public static final List computeList(PlanningJourney arg, BaritoneCache arg2) {
      return arg.computeList(arg2);
   }

   public PlanningJourney(
      PlanningPreparation arg, PathingWorld arg2, TerrainRecorder arg3, BaritoneCache arg4, DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(arg, arg2, arg3, arg4);
   }

   public static final class Companion {
      public Companion() {
      }

      @NotNull
      public final PlanningJourney compute(@NotNull PlanningPreparation arg, @NotNull ClientPlayerEntity clientPlayerEntity) {
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(clientPlayerEntity, "");
         TerrainRecorder terrainRecorder;
         if (arg.getPath() != null) {
            boolean flag = false;
            World world2 = clientPlayerEntity.getEntityWorld();
            Intrinsics.checkNotNullExpressionValue(world2, "");
            TerrainStores terrainStores = TerrainStores.yJ;
            World world3 = clientPlayerEntity.getEntityWorld();
            Intrinsics.checkNotNullExpressionValue(world3, "");
            terrainRecorder = new TerrainRecorder(world2, terrainStores.compute(world3));
         } else {
            terrainRecorder = null;
         }

         TerrainRecorder terrainRecorder2 = terrainRecorder;
         World world4 = clientPlayerEntity.getEntityWorld();
         Intrinsics.checkNotNull(world4);
         MinecraftTerrainSource minecraftTerrainSource = new MinecraftTerrainSource((ClientWorld)world4, clientPlayerEntity, arg.get_14().checkAux(), 0, arg.getIntCore(), 8, null);
         PathingWorld pathingWorld = new PathingWorld(arg.get_11(), minecraftTerrainSource, arg.get_14().getAlt(), terrainRecorder2);
         BaritoneCache baritoneCache;
         if (arg.checkMain()) {
            BaritoneCache.Companion companion = BaritoneCache.xy;
            World world5 = clientPlayerEntity.getEntityWorld();
            Intrinsics.checkNotNullExpressionValue(world5, "");
            baritoneCache = companion.compute(world5);
         } else {
            baritoneCache = null;
         }

         BaritoneCache baritoneCache2 = baritoneCache;
         return new PlanningJourney(arg, pathingWorld, terrainRecorder2, baritoneCache2, null);
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
