package kuro.neo.pathing.coarse;

import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.ObjectRef;
import kuro.neo.pathing.actions.CoarseEdge;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.core.VoxelPos;
import kuro.neo.pathing.world.CoarseVoxelView;
import kuro.neo.pathing.world.edit.FlippedView;
import kuro.neo.pathing.world.edit.ToggleTarget;
import kuro.neo.pathing.world.snapshot.DoorToggle;
import kuro.neo.pathing.world.snapshot.SnapshotBlockPhysics;
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.NotNull;

public final class ValueField2 {
   @NotNull
   public static final List<ToggleTarget> computeList(
      @NotNull ValueField arg, @NotNull List<Stance> list, @NotNull CoarseVoxelView arg2, @NotNull Set<VoxelPos> set, boolean bl
   ) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(list, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(set, "");
      ObjectRef objectRef2 = new ObjectRef();
      HashSet set2 = new HashSet(set);
      Long2ObjectOpenHashMap long2ObjectOpenHashMap2 = new Long2ObjectOpenHashMap();
      CoarseEdge[] coarseEdgeArr = new CoarseEdge[list.size()];
      List[] listArr = new List[list.size()];
      int num = 0;

      for (int num2 = CollectionsKt.getLastIndex(list); num < num2; num++) {
         CoarseEdge coarseEdge = arg.compute((Stance)list.get(num), (Stance)list.get(num + 1));
         if (coarseEdge != null) {
            CoarseEdge coarseEdge2 = coarseEdge;
            if (set2.isEmpty()) {
               coarseEdge = coarseEdge2;
            } else {
               coarseEdge = arg.compute(coarseEdge2, compute(long2ObjectOpenHashMap2, arg2), set2);
               if (coarseEdge == null) {
                  break;
               }
            }

            CoarseEdge coarseEdge3 = coarseEdge;
            List list2 = arg.computeList(coarseEdge3);
            coarseEdgeArr[num] = coarseEdge3;
            listArr[num] = list2;
            if (bl) {
               for (VoxelPos voxelPos : (Iterable<VoxelPos>)list2) {
                  if (set.contains(voxelPos) && !coarseEdge3.getMapAlt().containsKey(voxelPos)) {
                     DoorToggle doorToggle = compute(long2ObjectOpenHashMap2, arg2).computeExtra(voxelPos.getIntExtra(), voxelPos.getIntAlt(), voxelPos.getInt());
                     if (doorToggle != null) {
                        DoorToggle doorToggle2 = doorToggle;
                        apply(objectRef2, voxelPos, doorToggle2.check(), num, 0, 16, null);
                     }
                  }
               }
            }

            for (Entry mapEntry : coarseEdge3.getMapAlt().entrySet()) {
               VoxelPos voxelPos2 = (VoxelPos)mapEntry.getKey();
               boolean flag = (Boolean)mapEntry.getValue();
               DoorToggle doorToggle3 = compute(long2ObjectOpenHashMap2, arg2).computeExtra(voxelPos2.getIntExtra(), voxelPos2.getIntAlt(), voxelPos2.getInt());
               if (doorToggle3 != null) {
                  DoorToggle doorToggle4 = doorToggle3;
                  if (doorToggle4.check() == flag) {
                     if (bl) {
                        apply(objectRef2, voxelPos2, flag, num, 0, 16, null);
                     }
                  } else {
                     long2ObjectOpenHashMap2.put(BlockPos.asLong(voxelPos2.getIntExtra(), voxelPos2.getIntAlt(), voxelPos2.getInt()), doorToggle4.compute(flag));
                     set2.add(voxelPos2);
                     apply(objectRef2, voxelPos2, flag, num, computeInt(coarseEdgeArr, listArr, arg, set2, long2ObjectOpenHashMap2, arg2, voxelPos2, num));
                  }
               }
            }
         }
      }

      return (ArrayList)objectRef2.element != null ? (ArrayList)objectRef2.element : CollectionsKt.emptyList();
   }

   public static final CoarseVoxelView compute(Long2ObjectOpenHashMap<SnapshotBlockPhysics> long2ObjectOpenHashMap, CoarseVoxelView arg) {
      return long2ObjectOpenHashMap.isEmpty() ? arg : new FlippedView(arg, (Long2ObjectMap<SnapshotBlockPhysics>)long2ObjectOpenHashMap);
   }

   public static final void apply(ObjectRef<ArrayList<ToggleTarget>> objectRef, VoxelPos arg, boolean bl, int i, int j) {
      ArrayList list2 = (ArrayList)objectRef.element;
      if ((ArrayList)objectRef.element == null) {
         ArrayList list3 = new ArrayList();
         ArrayList list4 = list3;
         boolean flag = false;
         objectRef.element = list4;
         list2 = list3;
      }

      Collection coll = list2;
      coll.add(new ToggleTarget(new BlockPos(arg.getIntExtra(), arg.getIntAlt(), arg.getInt()), bl, i, j));
   }

   public static void apply(ObjectRef objectRef, VoxelPos arg, boolean bl, int i, int j, int k, Object object) {
      if ((k & 16) != 0) {
         j = 0;
      }

      apply(objectRef, arg, bl, i, j);
   }

   public static final int computeInt(
      CoarseEdge[] args,
      List<VoxelPos>[] lists,
      ValueField arg,
      HashSet<VoxelPos> hashSet,
      Long2ObjectOpenHashMap<SnapshotBlockPhysics> long2ObjectOpenHashMap,
      CoarseVoxelView arg2,
      VoxelPos arg3,
      int i
   ) {
      CoarseVoxelView coarseVoxelView = compute(long2ObjectOpenHashMap, arg2);
      int num = i - 1;

      while (true) {
         if (-1 >= num) {
            return 0;
         }

         CoarseEdge coarseEdge = args[num];
         if (args[num] != null) {
            CoarseEdge coarseEdge2 = coarseEdge;
            if (lists[num] != null ? lists[num].contains(arg3) : false) {
               CoarseEdge coarseEdge3 = arg.compute(coarseEdge2, coarseVoxelView, hashSet);
               if (coarseEdge3 == null) {
                  break;
               }

               Map map = coarseEdge3.getMapAlt();
               boolean flag = false;
               boolean flag2;
               if (map.isEmpty()) {
                  flag2 = false;
               } else {
                  label71: {
                     for (Entry mapEntry : (Iterable<Entry>)map.entrySet()) {
                        Entry mapEntry2 = mapEntry;
                        boolean flag3 = false;
                        VoxelPos voxelPos = (VoxelPos)mapEntry2.getKey();
                        boolean flag4 = (Boolean)mapEntry2.getValue();
                        DoorToggle doorToggle = coarseVoxelView.computeExtra(voxelPos.getIntExtra(), voxelPos.getIntAlt(), voxelPos.getInt());
                        if (doorToggle != null ? doorToggle.check() != flag4 : true) {
                           flag2 = true;
                           break label71;
                        }
                     }

                     flag2 = false;
                  }
               }

               if (flag2) {
                  break;
               }
            }
         }

         num--;
      }

      return num + 1;
   }
}
