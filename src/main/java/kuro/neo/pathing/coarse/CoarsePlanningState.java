package kuro.neo.pathing.coarse;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.actions.CoarseMoveCosts2;
import kuro.neo.pathing.core.CellBox;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.world.CoarseVoxelView;
import kuro.neo.pathing.world.Medium;
import kuro.neo.pathing.world.RememberedTerrain;
import kuro.neo.pathing.world.streaming.WorldEventBatch;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class CoarsePlanningState {
   @NotNull
   public static final CoarsePlanningState.Companion REF = new CoarsePlanningState.Companion();
   @NotNull
   public final CoarseVoxelView ref;
   @Nullable
   public final RememberedTerrain refAlt;
   @NotNull
   public final List<Stance> list;
   @Nullable
   public final SharedEdges refNext;
   @NotNull
   public final SimpleMoveLibrary refMain;
   @NotNull
   public Stance refSub;
   @NotNull
   public CoarsePlanner refExtra;
   @Deprecated
   public static final int COUNT = 640;
   @Deprecated
   public static final int COUNTAlt = 4;
   @NotNull
   public static final LinkedHashMap<kuro.neo.pathing.actions.SimpleMoveOptions, SimpleMoveLibrary> MAP = new CoarsePlanningState.SimpleMoveOptions();

   public CoarsePlanningState(
      @NotNull CoarseVoxelView arg,
      @NotNull kuro.neo.pathing.actions.SimpleMoveOptions arg2,
      @NotNull Stance arg3,
      @NotNull Stance arg4,
      @Nullable RememberedTerrain arg5,
      @NotNull List<Stance> list,
      @Nullable SharedEdges arg6
   ) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      Intrinsics.checkNotNullParameter(arg4, "");
      Intrinsics.checkNotNullParameter(list, "");
      this.ref = arg;
      this.refAlt = arg5;
      this.list = list;
      this.refNext = arg6;
      this.refMain = REF.compute(arg2);
      this.refSub = arg4;
      this.refExtra = new CoarsePlanner(this.ref, this.refMain, arg3, arg4, this.list, null, this.compute(arg4), 32, null);
   }

   public CoarsePlanningState(
      CoarseVoxelView arg,
      kuro.neo.pathing.actions.SimpleMoveOptions arg2,
      Stance arg3,
      Stance arg4,
      RememberedTerrain arg5,
      List list,
      SharedEdges arg6,
      int i,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(arg, arg2, arg3, arg4, ((i & 16) != 0 ? null : arg5), ((i & 32) != 0 ? CollectionsKt.emptyList() : list), ((i & 64) != 0 ? null : arg6));
   }

   public final SharedEdges compute(Stance arg) {
      SharedEdges sharedEdges;
      if (this.refNext != null) {
         SharedEdges sharedEdges2 = this.refNext;
         boolean flag = false;
         sharedEdges = this.ref.compute(arg.getIntExtra(), arg.getIntSub(), arg.getInt()) != Medium.tB ? sharedEdges2 : null;
      } else {
         sharedEdges = null;
      }

      return sharedEdges;
   }

   @NotNull
   public final Stance getNext() {
      return this.refSub;
   }

   @NotNull
   public final CoarsePlanner getAlt() {
      return this.refExtra;
   }

   @Nullable
   public final SharedEdges getMain() {
      return this.refExtra.get();
   }

   public final void apply(@NotNull Stance arg, @NotNull Stance arg2, @NotNull SpeedClass arg3) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      this.refSub = arg;
      this.refExtra.updateAlt();
      CoarsePlanner coarsePlanner = new CoarsePlanner(this.ref, this.refMain, arg2, arg, this.list, this.refExtra, this.compute(arg));
      CoarsePlanner coarsePlanner2 = coarsePlanner;
      CoarsePlanningState coarsePlanningState = this;
      boolean flag = false;
      coarsePlanner2.apply(arg2, arg3);
      coarsePlanningState.refExtra = coarsePlanner;
   }

   public final void apply(@NotNull Stance arg, @NotNull SpeedClass arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      this.refExtra.updateAlt();
      CoarsePlanner coarsePlanner = new CoarsePlanner(this.ref, this.refMain, arg, this.refSub, this.list, null, this.compute(this.refSub), 32, null);
      CoarsePlanner coarsePlanner2 = coarsePlanner;
      CoarsePlanningState coarsePlanningState = this;
      boolean flag = false;
      coarsePlanner2.apply(arg, arg2);
      coarsePlanningState.refExtra = coarsePlanner;
   }

   public final void apply(@NotNull Stance arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      CoarsePlanner.apply(this.refExtra, arg, null, 2, null);
   }

   public final void apply(@NotNull WorldEventBatch arg, int i, @Nullable Set<SharedEdges> set) {
      Intrinsics.checkNotNullParameter(arg, "");
      SharedEdges sharedEdges = this.getMain();
      if (sharedEdges != null) {
         SharedEdges sharedEdges2 = sharedEdges;
         boolean flag = false;
         if (set != null ? !set.add(sharedEdges2) : false) {
            return;
         }
      }

      List list2;
      if (this.refAlt == null) {
         list2 = arg.getList();
      } else {
         Collection coll = arg.getList();
         Iterable items = arg.getListAlt();
         RememberedTerrain rememberedTerrain = this.refAlt;
         Collection coll2 = coll;
         boolean flag2 = false;
         Iterable items2 = items;
         ArrayList list3 = new ArrayList();
         boolean flag3 = false;

         for (Object obj : items2) {
            CellBox cellBox = (CellBox)obj;
            boolean flag4 = false;
            Iterable items3 = rememberedTerrain.computeList(cellBox);
            CollectionsKt.addAll(list3, items3);
         }

         list2 = CollectionsKt.plus(coll2, list3);
      }

      List list4 = list2;
      if (!list4.isEmpty()) {
         CoarsePlanner.apply(this.refExtra, list4, i, false, 4, null);
      }

      if (!arg.getListAlt().isEmpty()) {
         this.refExtra.apply(arg.getListAlt(), i, true);
      }
   }

   public static void apply(CoarsePlanningState arg, WorldEventBatch arg2, int i, Set set, int j, Object object) {
      if ((j & 2) != 0) {
         i = Integer.MAX_VALUE;
      }

      if ((j & 4) != 0) {
         set = null;
      }

      arg.apply(arg2, i, set);
   }

   public final boolean matches(@NotNull Stance arg, @NotNull SpeedClass arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      if (this.refAlt != null ? !this.refAlt.checkNext() : true) {
         return false;
      }

      SharedEdges sharedEdges = this.getMain();
      if (sharedEdges != null) {
         sharedEdges.update();
      }

      this.apply(arg, arg2);
      return true;
   }

   public static boolean matches(CoarsePlanningState arg, Stance arg2, SpeedClass arg3, int i, Object object) {
      if ((i & 2) != 0) {
         arg3 = SpeedClass.REFAlt;
      }

      return arg.matches(arg2, arg3);
   }

   public final boolean matches(@NotNull CoarseRoutePlan arg, @NotNull Stance arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Stance stance = arg.get();
      if (this.refAlt != null
         && !Intrinsics.areEqual(stance, this.refSub)
         && !this.list.contains(stance)
         && Math.max(Math.abs(stance.getIntExtra() - arg2.getIntExtra()), Math.abs(stance.getInt() - arg2.getInt())) <= 640) {
         List list2 = this.refAlt.computeList(stance);
         if (list2.isEmpty()) {
            return false;
         }

         CoarsePlanner.apply(this.refExtra, list2, 0, true, 2, null);
         return true;
      } else {
         return false;
      }
   }

   @Nullable
   public final CoarseRoutePlan compute(long l, @NotNull Function0<Boolean> function0, int i) {
      Intrinsics.checkNotNullParameter(function0, "");
      if (this.refExtra.compute(i, function0).checkSub()) {
         return null;
      }

      CoarseRoutePlan coarseRoutePlan = this.refExtra.compute(l, function0);
      if (coarseRoutePlan == null) {
         coarseRoutePlan = this.refExtra.compute(l, function0, i);
      }

      return coarseRoutePlan;
   }

   public static final class Companion {
      public Companion() {
      }

      @NotNull
      public final LinkedHashMap<kuro.neo.pathing.actions.SimpleMoveOptions, SimpleMoveLibrary> getLinkedHashMap() {
         return CoarsePlanningState.MAP;
      }

      // $VF: Extended synchronized range to monitorexit
      @NotNull
      public final SimpleMoveLibrary compute(@NotNull kuro.neo.pathing.actions.SimpleMoveOptions arg) {
         Intrinsics.checkNotNullParameter(arg, "");
         synchronized (this.getLinkedHashMap()) {
            boolean flag = false;
            Map map = CoarsePlanningState.REF.getLinkedHashMap();
            kuro.neo.pathing.actions.SimpleMoveOptions simpleMoveOptions = arg;
            boolean flag2 = false;
            Object obj = map.get(simpleMoveOptions);
            Object obj2;
            if (obj == null) {
               boolean flag3 = false;
               SimpleMoveLibrary simpleMoveLibrary = SimpleMoveLibrary.REF.compute(CoarseMoveCosts2.get(), arg);
               map.put(simpleMoveOptions, simpleMoveLibrary);
               obj2 = simpleMoveLibrary;
            } else {
               obj2 = obj;
            }

            return (SimpleMoveLibrary)obj2;
         }
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }

   public static final class SimpleMoveOptions extends LinkedHashMap<kuro.neo.pathing.actions.SimpleMoveOptions, SimpleMoveLibrary> {
      public SimpleMoveOptions() {
         super(4, 0.75F, true);
      }

      @Override
      public boolean removeEldestEntry(Entry<kuro.neo.pathing.actions.SimpleMoveOptions, SimpleMoveLibrary> entry) {
         Intrinsics.checkNotNullParameter(entry, "");
         return this.size() > 4;
      }

      public boolean matches(SimpleMoveLibrary arg) {
         return super.containsValue(arg);
      }

      @Override
      public final boolean containsValue(Object object) {
         return !(object instanceof SimpleMoveLibrary) ? false : this.matches((SimpleMoveLibrary)object);
      }

      public SimpleMoveLibrary computeAlt(kuro.neo.pathing.actions.SimpleMoveOptions arg) {
         return (SimpleMoveLibrary)super.get(arg);
      }

      public final SimpleMoveLibrary computeAlt(Object object) {
         return !(object instanceof kuro.neo.pathing.actions.SimpleMoveOptions) ? null : this.computeAlt((kuro.neo.pathing.actions.SimpleMoveOptions)object);
      }

      public SimpleMoveLibrary compute(kuro.neo.pathing.actions.SimpleMoveOptions arg, SimpleMoveLibrary arg2) {
         return super.getOrDefault(arg, arg2);
      }

      public Collection<SimpleMoveLibrary> getCollection() {
         return super.values();
      }

      @Override
      public final Collection<SimpleMoveLibrary> values() {
         return this.getCollection();
      }

      public int getSize() {
         return super.size();
      }

      @Override
      public final int size() {
         return this.getSize();
      }

      public boolean matches(kuro.neo.pathing.actions.SimpleMoveOptions arg) {
         return super.containsKey(arg);
      }

      @Override
      public final boolean containsKey(Object object) {
         return !(object instanceof kuro.neo.pathing.actions.SimpleMoveOptions) ? false : this.matches((kuro.neo.pathing.actions.SimpleMoveOptions)object);
      }

      public SimpleMoveLibrary compute(kuro.neo.pathing.actions.SimpleMoveOptions arg) {
         return (SimpleMoveLibrary)super.remove(arg);
      }

      public final SimpleMoveLibrary compute(Object object) {
         return !(object instanceof kuro.neo.pathing.actions.SimpleMoveOptions) ? null : this.compute((kuro.neo.pathing.actions.SimpleMoveOptions)object);
      }

      public boolean matches(kuro.neo.pathing.actions.SimpleMoveOptions arg, SimpleMoveLibrary arg2) {
         return super.remove(arg, arg2);
      }

      @Override
      public final boolean remove(Object object, Object object2) {
         if (!(object instanceof kuro.neo.pathing.actions.SimpleMoveOptions)) {
            return false;
         } else {
            return !(object2 instanceof SimpleMoveLibrary)
               ? false
               : this.matches((kuro.neo.pathing.actions.SimpleMoveOptions)object, (SimpleMoveLibrary)object2);
         }
      }

      public Set<kuro.neo.pathing.actions.SimpleMoveOptions> getSetAlt() {
         return super.keySet();
      }

      @Override
      public final Set<kuro.neo.pathing.actions.SimpleMoveOptions> keySet() {
         return this.getSetAlt();
      }

      public Set<Entry<kuro.neo.pathing.actions.SimpleMoveOptions, SimpleMoveLibrary>> getSet() {
         return super.entrySet();
      }

      @Override
      public final Set<Entry<kuro.neo.pathing.actions.SimpleMoveOptions, SimpleMoveLibrary>> entrySet() {
         return this.getSet();
      }
   }
}
