package kuro.neo.pathing.find;

import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kuro.neo.compat.NeoCompat;
import kuro.neo.lambda.Lambda;
import kuro.neo.lambda.config.automation.AutomationConfig;
import kuro.neo.lambda.config.blocks.PathingConfig;
import kuro.neo.lambda.context.SafeContext;
import kuro.neo.lambda.context.SafeContext2;
import kuro.neo.lambda.core.Loadable;
import kuro.neo.lambda.event.EventFlow;
import kuro.neo.lambda.event.events.ConnectionEvent;
import kuro.neo.lambda.event.events.TickEvent;
import kuro.neo.lambda.event.listener.SafeListener;
import kuro.neo.lambda.event.listener.UnsafeListener;
import kuro.neo.lambda.util.CommunicationUtils;
import kuro.neo.pathing.actions.MotionConstraints;
import kuro.neo.pathing.actions.SimpleMoveOptions;
import kuro.neo.pathing.coarse.CoarseRoutePlan;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.core.Stance2;
import kuro.neo.pathing.physics.MovementSimulationState;
import kuro.neo.pathing.physics.PlayerPhysicsProfile;
import kuro.neo.pathing.search.SearchConfig;
import kuro.neo.pathing.session.CoarseService;
import kuro.neo.pathing.session.PathingManager;
import kuro.neo.pathing.session.PathingRequest;
import kuro.neo.pathing.session.PathingSession;
import kuro.neo.pathing.session.PlanningJourney;
import kuro.neo.pathing.session.PlanningPreparation;
import kuro.neo.pathing.session.PlanningPreparationResult;
import kuro.neo.pathing.world.CoarseVoxelView;
import kuro.neo.pathing.world.Footing;
import kuro.neo.pathing.world.snapshot.BlockPhysicsTable;
import kuro.neo.pathing.world.snapshot.HazardRules;
import kuro.neo.pathing.world.snapshot.ImmutableSnapshotSection;
import kuro.neo.pathing.world.snapshot.SimulationSnapshotBounds;
import kuro.neo.pathing.world.store.BaritoneCache;
import kuro.neo.pathing.world.store.TerrainStores;
import net.minecraft.block.BlockState;
import net.minecraft.block.pattern.CachedBlockPosition;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientChunkManager;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class BlockFinder implements Loadable {
   @NotNull
   public static final BlockFinder REF = new BlockFinder();
   @Nullable
   public static BlockFinder.FindJob ref;
   public static final int COUNT = 16;
   public static final int COUNTAlt = 4;
   public static final int COUNTNext = 5;

   public final void apply(@NotNull String string, @NotNull Predicate<CachedBlockPosition> predicate, boolean bl) {
      Intrinsics.checkNotNullParameter(string, "");
      Intrinsics.checkNotNullParameter(predicate, "");
      this.update();
      boolean flag2 = false;
      SafeContext safeContext = SafeContext.REF.get();
      if (safeContext != null) {
         SafeContext safeContext2 = safeContext;
         boolean flag3 = false;
         BlockFinder.FindJob findJob = new BlockFinder.FindJob(new BlockQuery(string, (WorldView)safeContext2.getClientWorld(), predicate), bl);
         ref = findJob;
         BlockFinder.FindJob findJob2 = findJob;
         boolean flag4 = false;
         findJob2.apply(safeContext2);
      }
   }

   public static void apply(BlockFinder arg, String string, Predicate predicate, boolean bl, int i, Object object) {
      if ((i & 4) != 0) {
         bl = false;
      }

      arg.apply(string, predicate, bl);
   }

   public final void update() {
      if (ref != null) {
         ref.update();
      }

      ref = null;
   }

   @NotNull
   public final String getText() {
      if (ref != null) {
         String str = ref.getText();
         if (str != null) {
            return str;
         }
      }

      return "No block search is running.";
   }

   static {
      SafeListener.Companion companion = SafeListener.REF;
      Function0 function0 = SafeListener.Companion.Part3.REF;
      boolean flag2 = false;
      SafeListener safeListener = new SafeListener(((Number)function0.invoke()).intValue(), new BlockFinder$Part2());
      EventFlow.REF.apply(TickEvent.Pre.class, safeListener.getInt(), ev -> { safeListener.apply((kuro.neo.lambda.event.Event)ev); return kotlin.Unit.INSTANCE; });
      UnsafeListener.Companion companion2 = UnsafeListener.REF;
      function0 = UnsafeListener.Companion.Part3.REF;
      flag2 = false;
      UnsafeListener unsafeListener = new UnsafeListener(((Number)function0.invoke()).intValue(), new BlockFinder$Part());
      EventFlow.REF.apply(ConnectionEvent.Disconnect.class, unsafeListener.getInt(), ev -> { unsafeListener.apply((kuro.neo.lambda.event.Event)ev); return kotlin.Unit.INSTANCE; });
   }

   public static final class Choice {
      @NotNull
      public final FoundBlock ref;
      @NotNull
      public final Stance refAlt;

      public Choice(@NotNull FoundBlock arg, @NotNull Stance arg2) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(arg2, "");
         this.ref = arg;
         this.refAlt = arg2;
      }

      @NotNull
      public final FoundBlock get() {
         return this.ref;
      }

      @NotNull
      public final Stance getAlt() {
         return this.refAlt;
      }
   }

   public static final class FindJob {
      @NotNull
      public final BlockQuery ref;
      public final boolean flag;
      @NotNull
      public final HashSet<BlockPos> set;
      public int count;
      public boolean flagAlt;
      @Nullable
      public BlockFinder.Choice refAlt;
      @Nullable
      public PathingRequest refNext;
      public boolean flagNext;
      public int countAlt;
      public volatile boolean flagMain;
      @Nullable
      public volatile BlockFinder.Probe refMain;

      public FindJob(@NotNull BlockQuery arg, boolean bl) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         this.ref = arg;
         this.flag = bl;
         this.set = new HashSet<>();
      }

      public final void update() {
         this.flagMain = true;
         if (this.refMain != null) {
            PlanningJourney planningJourney = this.refMain.getAlt();
            if (planningJourney != null) {
               planningJourney.update();
            }
         }
      }

      @NotNull
      public final String getText() {
         BlockFinder.Probe probe = this.refMain;
         if (probe != null) {
            BlockFinder.Probe probe2 = probe;
            boolean flag2 = false;
            return "Comparing the paths to the " + probe2.getList().size() + " nearest " + this.ref.getText() + "...";
         }

         if (this.refAlt == null) {
            return "Searching for " + this.ref.getText() + "...";
         }

         BlockFinder.Choice choice = this.refAlt;
         return this.flag
            ? "Following " + this.ref.getText() + ": " + this.countAlt + " reached, walking onto the one at " + choice.get().getBlockPos().toShortString() + "."
            : "Walking to the "
               + this.ref.getText()
               + " at "
               + choice.get().getBlockPos().toShortString()
               + " ("
               + choice.get().get().getText()
               + "), standing at "
               + choice.getAlt()
               + ".";
      }

      public final void apply(@NotNull SafeContext arg) {
         Intrinsics.checkNotNullParameter(arg, "");
         this.flagAlt = true;
         this.refAlt = null;
         this.refNext = null;
         Vec3d planningJourney = arg.getClientPlayerEntity().getEntityPos();
         Intrinsics.checkNotNullExpressionValue(planningJourney, "");
         Vec3d probe2 = planningJourney;
         PathingConfig flag2 = AutomationConfig.REF.get().get();
         HazardRules choice = flag2.get();
         int num = arg.getClientWorld().getBottomY();
         int num2 = arg.getClientWorld().getBottomY() + arg.getClientWorld().getHeight() - 1;
         List list2 = this.computeList(arg, choice, num, num2);
         Path filePath = TerrainStores.yJ.computePath((World)arg.getClientWorld());
         BaritoneCache baritoneCache = flag2.check_19() ? BaritoneCache.xy.compute((World)arg.getClientWorld()) : null;
         LongOpenHashSet longOpenHashSet2 = this.computeLongOpenHashSet(arg);
         HashSet set2 = new HashSet<>(this.set);
         double dVal = list2.size() < 16 ? Double.POSITIVE_INFINITY : ((BlockFinder.Choice)CollectionsKt.last(list2)).get().getDouble();
         if (dVal <= this.computeDouble(arg, probe2, longOpenHashSet2)) {
            this.apply(arg, list2);
         } else {
            SafeContext2.apply(() -> computeUnit(arg, list2, filePath, baritoneCache, longOpenHashSet2, num, num2, this, probe2, set2, dVal, choice));
         }
      }

      public final List<BlockFinder.Choice> computeList(SafeContext arg, HazardRules arg2, int i, int j) {
         BlockPhysicsTable num = BlockPhysicsTable.uF.compute(arg2);
         HashMap num2 = new HashMap();
         int list2 = MinecraftClient.getInstance().options.getClampedViewDistance() + 3;
         Vec3d vec = arg.getClientPlayerEntity().getEntityPos();
         Intrinsics.checkNotNullExpressionValue(vec, "");
         return this.computeList(vec, new HashSet<>(this.set), Double.POSITIVE_INFINITY, nb -> computeUnit(arg, list2, this, nb), bp -> compute(i, j, num2, arg, num, bp));
      }

      public final List<BlockFinder.Choice> computeList(
         Vec3d vec3d,
         Set<BlockPos> set,
         double d,
         Function1<? super NearestBlocks, Unit> function1,
         Function1<? super BlockPos, ? extends CoarseVoxelView> function12
      ) {
         ArrayList list2 = new ArrayList();
         byte filePath = 4;

         for (int baritoneCache = 0; baritoneCache < filePath; baritoneCache++) {
            boolean set2 = false;
            NearestBlocks dVal = new NearestBlocks(vec3d, 16, set);
            function1.invoke(dVal);
            Iterable items = dVal.getList();
            boolean flag3 = false;
            ArrayList list3 = new ArrayList();

            for (Object obj : items) {
               FoundBlock foundBlock = (FoundBlock)obj;
               boolean flag4 = false;
               if (!(foundBlock.getDouble() < d)) {
                  break;
               }

               list3.add(obj);
            }

            List list4 = list3;
            if (list4.isEmpty() || this.flagMain) {
               return list2;
            }

            for (FoundBlock foundBlock2 : (Iterable<FoundBlock>)list4) {
               Stance planningJourney = AccessStances.REF.compute((CoarseVoxelView)function12.invoke(foundBlock2.getBlockPos()), foundBlock2.getBlockPos(), vec3d, this.flag);
               if (planningJourney != null) {
                  Stance stance = planningJourney;
                  boolean flag5 = false;
                  list2.add(new BlockFinder.Choice(foundBlock2, stance));
               }

               set.add(foundBlock2.getBlockPos());
               if (list2.size() == 16) {
                  return list2;
               }
            }
         }

         return list2;
      }

      public final double computeDouble(SafeContext arg, Vec3d vec3d, LongOpenHashSet longOpenHashSet) {
         int choice = MinecraftClient.getInstance().options.getClampedViewDistance() + 3 + 1;
         double num = Double.POSITIVE_INFINITY;
         int list2 = arg.getClientPlayerEntity().getChunkPos().x - choice;
         int filePath = arg.getClientPlayerEntity().getChunkPos().x + choice;
         if (list2 <= filePath) {
            while (true) {
               int baritoneCache = arg.getClientPlayerEntity().getChunkPos().z - choice;
               int longOpenHashSet2 = arg.getClientPlayerEntity().getChunkPos().z + choice;
               if (baritoneCache <= longOpenHashSet2) {
                  while (true) {
                     if (!longOpenHashSet.contains(NeoCompat.computeLong(list2, baritoneCache))) {
                        double set2 = vec3d.x - RangesKt.coerceIn(vec3d.x, (list2 << 4) + 0.5, (list2 << 4) + 15.5);
                        double items = vec3d.z - RangesKt.coerceIn(vec3d.z, (baritoneCache << 4) + 0.5, (baritoneCache << 4) + 15.5);
                        num = Math.min(num, set2 * set2 + items * items);
                     }

                     if (baritoneCache == longOpenHashSet2) {
                        break;
                     }

                     baritoneCache++;
                  }
               }

               if (list2 == filePath) {
                  break;
               }

               list2++;
            }
         }

         return num;
      }

      public final LongOpenHashSet computeLongOpenHashSet(SafeContext arg) {
         int probe2 = MinecraftClient.getInstance().options.getClampedViewDistance() + 3;
         int flag2 = arg.getClientPlayerEntity().getChunkPos().x;
         int choice = arg.getClientPlayerEntity().getChunkPos().z;
         LongOpenHashSet num = new LongOpenHashSet();
         int num2 = flag2 - probe2;
         int list2 = flag2 + probe2;
         if (num2 <= list2) {
            while (true) {
               int filePath = choice - probe2;
               int baritoneCache = choice + probe2;
               if (filePath <= baritoneCache) {
                  while (true) {
                     if (arg.getClientWorld().getChunkManager().isChunkLoaded(num2, filePath)) {
                        num.add(NeoCompat.computeLong(num2, filePath));
                     }

                     if (filePath == baritoneCache) {
                        break;
                     }

                     filePath++;
                  }
               }

               if (num2 == list2) {
                  break;
               }

               num2++;
            }
         }

         return num;
      }

      public final void apply(SafeContext arg, List<BlockFinder.Choice> list) {
         if (!this.flagMain) {
            this.flagAlt = false;
            if (!list.isEmpty()) {
               if (list.size() == 1) {
                  this.apply(arg, (BlockFinder.Choice)CollectionsKt.first(list), "the only one found");
               } else {
                  this.applyAlt(arg, list);
               }
            } else {
               if (this.flag && this.countAlt > 0) {
                  CommunicationUtils.REF.applyNext(arg, "Reached " + this.countAlt + " " + this.ref.getText() + "; no unvisited one is left.", "Pathing");
               } else {
                  CommunicationUtils.REF
                     .applyNext(
                        arg,
                        "Found no " + this.ref.getText() + " to stand next to in loaded chunks, NeoPathfinder's terrain cache or Baritone's cache.",
                        "Pathing"
                     );
               }

               this.flagMain = true;
            }
         }
      }

      public final void applyAlt(SafeContext arg, List<BlockFinder.Choice> list) {
         BlockFinder.Choice flag2 = (BlockFinder.Choice)CollectionsKt.first(list);
         PlanningPreparationResult choice = Stance2.compute(
            arg.getClientPlayerEntity(),
            new PathingRequest(AutomationConfig.REF.get(), flag2.getAlt(), null, null, 12, null),
            flag2.getAlt(),
            CollectionsKt.emptyList(),
            null,
            16,
            null
         );
         if (!(choice instanceof PlanningPreparationResult.Ready)) {
            this.apply(arg, flag2, "the nearest by distance");
         } else {
            PlanningPreparation planningJourney = ((PlanningPreparationResult.Ready)choice).getAlt();
            Iterable num2 = CollectionsKt.drop(list, 1);
            long longVal = 0L;
            byte byteVal = 0;
            boolean flag6 = false;
            boolean flag7 = false;
            boolean flag8 = false;
            Object obj2 = null;
            byte byteVal2 = 0;
            byte byteVal3 = 0;
            byte byteVal4 = 0;
            Object obj3 = null;
            Object flag5 = null;
            Object stance = null;
            Object foundBlock2 = null;
            Object obj4 = null;
            Object list4 = null;
            Object flag4 = null;
            Object foundBlock = null;
            Object obj = null;
            PlanningPreparation planningPreparation = planningJourney;
            boolean list2 = false;
            Iterable filePath = num2;
            ArrayList baritoneCache = new ArrayList(CollectionsKt.collectionSizeOrDefault(num2, 10));
            boolean longOpenHashSet2 = false;

            for (Object dVal : filePath) {
               BlockFinder.Choice items = (BlockFinder.Choice)dVal;
               ArrayList list5 = baritoneCache;
               boolean flag3 = false;
               list5.add(items.getAlt());
            }

            List list6 = baritoneCache;
            PlanningPreparation num = PlanningPreparation.compute(
               planningPreparation,
               (Stance)obj,
               (List)foundBlock,
               (SimulationSnapshotBounds)flag4,
               (SimpleMoveOptions)list4,
               (MotionConstraints)obj4,
               (MovementSimulationState)foundBlock2,
               (PlayerPhysicsProfile)stance,
               (Stance)flag5,
               (SearchConfig)obj3,
               byteVal4,
               byteVal3,
               byteVal2,
               (Path)obj2,
               flag8,
               flag7,
               flag6,
               byteVal,
               longVal,
               list6,
               true,
               262143,
               null
            );
            PlanningJourney planningJourney2 = PlanningJourney.oN.compute(num, arg.getClientPlayerEntity());
            BlockFinder.Probe probe3 = new BlockFinder.Probe(planningJourney2, list, num.get_10());
            this.refMain = probe3;
            Iterable items2 = list;
            HashSet set3 = new HashSet();
            boolean flag9 = false;

            for (Object obj5 : items2) {
               BlockFinder.Choice choice2 = (BlockFinder.Choice)obj5;
               HashSet set4 = set3;
               boolean list3 = false;
               set4.add(choice2.getAlt());
            }

            filePath = set3;
            SafeContext2.apply(() -> computeUnit(arg, planningJourney2, probe3, this, set3));
         }
      }

      public final void apply(SafeContext arg, BlockFinder.Probe arg2, CoarseService.Frame arg3) {
         arg2.getAlt().update();
         if (this.refMain == arg2) {
            this.refMain = null;
            if (!this.flagMain) {
               Stance dVal;
               Object items = null;
               label39: {
                  if (arg3 != null) {
                     CoarseRoutePlan planningJourney = arg3.get();
                     if (planningJourney != null) {
                        dVal = planningJourney.get();
                        break label39;
                     }
                  }

                  dVal = null;
               }

               Stance choice = dVal;
               Iterable num2 = arg2.getList();
               boolean list2 = false;
               Iterator filePath = num2.iterator();

               while (true) {
                  if (filePath.hasNext()) {
                     Object baritoneCache = filePath.next();
                     BlockFinder.Choice longOpenHashSet2 = (BlockFinder.Choice)baritoneCache;
                     boolean set2 = false;
                     if (!Intrinsics.areEqual(longOpenHashSet2.getAlt(), choice)) {
                        continue;
                     }

                     items = baritoneCache;
                     break;
                  }

                  items = null;
                  break;
               }

               BlockFinder.Choice num = (BlockFinder.Choice)items;
               if (arg3 != null && num != null) {
                  this.apply(
                     arg, num, "the nearest by path of the " + arg2.getList().size() + " closest, about " + (int)(arg3.get().getDouble() / 20) + " s away"
                  );
               } else {
                  this.apply(arg, (BlockFinder.Choice)CollectionsKt.first(arg2.getList()), "the nearest by distance; no path compared");
               }
            }
         }
      }

      public final void apply(SafeContext arg, BlockFinder.Choice arg2, String string) {
         int choice = (int)Math.sqrt(arg2.get().getDouble());
         CommunicationUtils.REF
            .applyNext(
               arg,
               "Found "
                  + this.ref.getText()
                  + " at "
                  + arg2.get().getBlockPos().toShortString()
                  + " in "
                  + arg2.get().get().getText()
                  + ", "
                  + choice
                  + " blocks away ("
                  + string
                  + "); walking "
                  + (
                     Intrinsics.areEqual(
                           arg2.getAlt(), new Stance(arg2.get().getBlockPos().getX(), arg2.get().getBlockPos().getY(), arg2.get().getBlockPos().getZ())
                        )
                        ? "onto"
                        : "next to"
                  )
                  + " it.",
               "Pathing"
            );
         this.apply(arg2);
      }

      public final void apply(BlockFinder.Choice arg) {
         this.refAlt = arg;
         this.flagNext = arg.get().get() == BlockSource.REF;
         this.refNext = PathingManager.mU.compute(AutomationConfig.REF.get(), CollectionsKt.listOf(arg.getAlt()));
      }

      public final boolean matches(@NotNull SafeContext arg) {
         Intrinsics.checkNotNullParameter(arg, "");
         if (this.flagMain) {
            return false;
         }

         BlockFinder.Probe probe2 = this.refMain;
         if (probe2 != null) {
            BlockFinder.Probe baritoneCache = probe2;
            boolean set2 = false;
            baritoneCache.getAlt().getSub().update();
            return true;
         }

         if (this.flagAlt) {
            return true;
         }

         if (this.refAlt == null) {
            return false;
         }

         BlockFinder.Choice list2 = this.refAlt;
         BlockPos flag2 = list2.get().getBlockPos();
         if (arg.getClientWorld().getChunkManager().isChunkLoaded(flag2.getX() >> 4, flag2.getZ() >> 4)) {
            BlockQuery planningJourney = this.ref;
            BlockState vec = arg.getClientWorld().getBlockState(flag2);
            Intrinsics.checkNotNullExpressionValue(vec, "");
            if (!planningJourney.matches(vec)) {
               return this.matches(arg, list2, "is gone");
            }

            if (!this.flagNext) {
               AccessStances dVal = AccessStances.REF;
               ClientChunkManager clientChunkManager = arg.getClientWorld().getChunkManager();
               Intrinsics.checkNotNullExpressionValue(clientChunkManager, "");
               if (dVal.matches(flag2, (cx, cz) -> clientChunkManager.isChunkLoaded(cx, cz))) {
                  this.flagNext = true;
                  CoarseVoxelView choice = AccessStances.REF.compute(arg, flag2);
                  if (!Footing.sz.matchesNext(choice, list2.getAlt())) {
                     AccessStances flag3 = AccessStances.REF;
                     Vec3d vec2 = arg.getClientPlayerEntity().getEntityPos();
                     Intrinsics.checkNotNullExpressionValue(vec2, "");
                     Stance list3 = flag3.compute(choice, flag2, vec2, this.flag);
                     if (list3 == null) {
                        return this.matches(arg, list2, "has no place to stand beside it");
                     }

                     Stance longOpenHashSet2 = list3;
                     this.apply(new BlockFinder.Choice(list2.get(), longOpenHashSet2));
                     return true;
                  }
               }
            }
         }

         if (this.refNext == null) {
            return false;
         }

         PathingRequest filePath = this.refNext;
         PathingSession.State num = PathingManager.mU.compute(filePath);
         boolean items;
         if (num == null || Intrinsics.areEqual(num, PathingSession.State.Idle.nY)) {
            items = false;
         } else if (num instanceof PathingSession.State.Complete) {
            if (!this.flag) {
               CommunicationUtils.REF.applyNext(arg, "Next to the " + this.ref.getText() + " at " + flag2.toShortString() + ".", "Pathing");
               return false;
            }

            this.set.add(flag2);
            int num2 = this.countAlt++;
            this.count = 0;
            this.apply(arg);
            items = true;
         } else {
            items = num instanceof PathingSession.State.Failed
               ? this.matches(arg, list2, "is out of reach (" + ((PathingSession.State.Failed)num).getTextAlt() + ")")
               : true;
         }

         return items;
      }

      public final boolean matches(SafeContext arg, BlockFinder.Choice arg2, String string) {
         this.set.add(arg2.get().getBlockPos());
         this.count++;
         if (this.count >= 5) {
            CommunicationUtils.REF
               .applyNext(
                  arg,
                  "The "
                     + this.ref.getText()
                     + " at "
                     + arg2.get().getBlockPos().toShortString()
                     + " "
                     + string
                     + "; giving up after "
                     + this.count
                     + " targets.",
                  "Pathing"
               );
            return false;
         } else {
            CommunicationUtils.REF
               .applyNext(
                  arg,
                  "The " + this.ref.getText() + " at " + arg2.get().getBlockPos().toShortString() + " " + string + "; looking for the next nearest.",
                  "Pathing"
               );
            this.apply(arg);
            return true;
         }
      }

      public static final boolean matches(BlockFinder.FindJob arg) {
         return arg.flagMain;
      }

      public static final Unit computeUnit(CachedBlocks arg, BlockFinder.FindJob arg2, NearestBlocks arg3) {
         Intrinsics.checkNotNullParameter(arg3, "");
         arg.apply(arg2.ref, arg3, () -> matches(arg2));
         return Unit.INSTANCE;
      }

      public static final ImmutableSnapshotSection compute(CachedBlocks arg, HazardRules arg2, long l) {
         return arg.compute(l, arg2);
      }

      public static final CoarseVoxelView compute(int i, int j, CachedBlocks arg, HazardRules arg2, BlockPos blockPos) {
         Intrinsics.checkNotNullParameter(blockPos, "");
         return AccessStances.REF.compute(blockPos, i, j, l -> compute(arg, arg2, l));
      }

      public static final Unit computeUnit(
         SafeContext arg,
         List list,
         Path path,
         BaritoneCache arg2,
         LongOpenHashSet longOpenHashSet,
         int i,
         int j,
         BlockFinder.FindJob arg3,
         Vec3d vec3d,
         HashSet hashSet,
         double d,
         HazardRules arg4
      ) {
         Object list3;
         try {
            boolean planningPreparation = false;
            TerrainStores.yJ.apply(path);
            CachedBlocks obj = new CachedBlocks(path, arg2, longOpenHashSet, i, j);
            list3 = arg3.computeList(vec3d, hashSet, d, nb -> computeUnit(obj, arg3, nb), bp -> compute(i, j, obj, arg4, bp));
         } catch (Throwable foundBlock) {
            list3 = ResultKt.createFailure(foundBlock);
         }

         Object var14_obj = list3;
         List items = var14_obj instanceof kotlin.Result.Failure ? CollectionsKt.emptyList() : (List)var14_obj;
         Iterable obj4 = CollectionsKt.plus(list, items);
         boolean stance = false;
         List flag3 = CollectionsKt.take(CollectionsKt.sortedWith(obj4, new BlockFinder$FindJob$Part2()), 16);
         boolean foundBlock2 = false;
         MinecraftClient flag5 = Lambda.REF.getMinecraftClient();
         flag5.execute(new BlockFinder$FindJob$Part(arg3, flag3));
         return Unit.INSTANCE;
      }

      public static final Unit computeUnit(SafeContext arg, int i, BlockFinder.FindJob arg2, NearestBlocks arg3) {
         Intrinsics.checkNotNullParameter(arg3, "");
         LoadedBlocks planningJourney = LoadedBlocks.REF;
         World vec = (World)arg.getClientWorld();
         Vec3d vec3 = arg.getClientPlayerEntity().getEntityPos();
         Intrinsics.checkNotNullExpressionValue(vec3, "");
         planningJourney.apply(vec, vec3, i, arg2.ref, arg3);
         return Unit.INSTANCE;
      }

      public static final ImmutableSnapshotSection compute(HashMap hashMap, SafeContext arg, BlockPhysicsTable arg2, long l) {
         ImmutableSnapshotSection planningJourney;
         if (hashMap.containsKey(l)) {
            planningJourney = (ImmutableSnapshotSection)hashMap.get(l);
         } else {
            ImmutableSnapshotSection num = AccessStances.REF.computeAlt(arg, arg2, l);
            ImmutableSnapshotSection num2 = num;
            boolean list2 = false;
            hashMap.put(l, num2);
            planningJourney = num;
         }

         return planningJourney;
      }

      public static final CoarseVoxelView compute(int i, int j, HashMap hashMap, SafeContext arg, BlockPhysicsTable arg2, BlockPos blockPos) {
         Intrinsics.checkNotNullParameter(blockPos, "");
         return AccessStances.REF.compute(blockPos, i, j, l -> compute(hashMap, arg, arg2, l));
      }

      public static final boolean matches(BlockFinder.FindJob arg, BlockFinder.Probe arg2) {
         return arg.flagMain || arg.refMain != arg2;
      }

      public static final boolean matches(HashSet hashSet, Stance arg) {
         Intrinsics.checkNotNullParameter(arg, "");
         return hashSet.contains(arg);
      }

      public static final Unit computeUnit(SafeContext arg, PlanningJourney arg2, BlockFinder.Probe arg3, BlockFinder.FindJob arg4, HashSet hashSet) {
         Object list2;
         try {
            boolean filePath = false;
            list2 = arg2.get().compute(0, arg3.get(), () -> matches(arg4), st -> matches(hashSet, (Stance)st));
         } catch (Throwable baritoneCache) {
            list2 = ResultKt.createFailure(baritoneCache);
         }

         Object num2 = list2;
         CoarseService.Frame num = (CoarseService.Frame)(num2 instanceof kotlin.Result.Failure ? null : num2);
         boolean longOpenHashSet2 = false;
         MinecraftClient var7_mc = Lambda.REF.getMinecraftClient();
         var7_mc.execute(new BlockFinder$FindJob$Part3(arg4, arg3, num));
         return Unit.INSTANCE;
      }
   }

   public static final class Probe {
      @NotNull
      public final PlanningJourney ref;
      @NotNull
      public final List<BlockFinder.Choice> list;
      @NotNull
      public final Stance refAlt;

      public Probe(@NotNull PlanningJourney arg, @NotNull List<BlockFinder.Choice> list, @NotNull Stance arg2) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(list, "");
         Intrinsics.checkNotNullParameter(arg2, "");
         this.ref = arg;
         this.list = list;
         this.refAlt = arg2;
      }

      @NotNull
      public final PlanningJourney getAlt() {
         return this.ref;
      }

      @NotNull
      public final List<BlockFinder.Choice> getList() {
         return this.list;
      }

      @NotNull
      public final Stance get() {
         return this.refAlt;
      }
   }

   public static final BlockFinder.FindJob get() { return ref; }
   public static final void apply(BlockFinder.FindJob job) { ref = job; }
}
