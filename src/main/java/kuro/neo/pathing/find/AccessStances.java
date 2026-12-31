package kuro.neo.pathing.find;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kuro.neo.lambda.config.automation.AutomationConfig;
import kuro.neo.lambda.context.SafeContext;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.world.CoarseVoxelView;
import kuro.neo.pathing.world.Footing;
import kuro.neo.pathing.world.snapshot.BlockPhysicsTable;
import kuro.neo.pathing.world.snapshot.ImmutableSnapshotSection;
import kuro.neo.pathing.world.snapshot.SectionDerivation;
import kuro.neo.pathing.world.snapshot.SimulationSnapshotBounds;
import kuro.neo.pathing.world.snapshot.SnapshotSimulationEnvironment;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.BlockView;
import net.minecraft.world.chunk.ChunkStatus;
import net.minecraft.world.chunk.PalettedContainer;
import net.minecraft.world.chunk.WorldChunk;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class AccessStances {
   @NotNull
   public static final AccessStances REF = new AccessStances();
   @NotNull
   public static final List<Vec3i> LIST;
   @NotNull
   public static final List<List<Vec3i>> LISTAlt;
   @NotNull
   public static final List<List<Vec3i>> LISTNext;
   public static final int COUNT = 2;
   public static final int COUNTAlt = 4;
   public static final int COUNTNext = 3;

   @Nullable
   public final Stance compute(@NotNull CoarseVoxelView arg, @NotNull BlockPos blockPos, @NotNull Vec3d vec3d, boolean bl) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(blockPos, "");
      Intrinsics.checkNotNullParameter(vec3d, "");

      for (List list : bl ? LISTNext : LISTAlt) {
         Iterable items = list;
         boolean flag = false;
         Iterable items2 = items;
         ArrayList list2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
         boolean flag2 = false;

         for (Object obj : items2) {
            Vec3i vecI = (Vec3i)obj;
            ArrayList list3 = list2;
            boolean flag3 = false;
            list3.add(new Stance(blockPos.getX() + vecI.getX(), blockPos.getY() + vecI.getY(), blockPos.getZ() + vecI.getZ()));
         }

         items = list2;
         flag = false;
         items2 = items;
         list2 = new ArrayList();
         flag2 = false;

         for (Object obj2 : items2) {
            Stance stance = (Stance)obj2;
            boolean flag4 = false;
            IntRange intRange = arg.getIntRange();
            int num = intRange.getFirst();
            int num2 = intRange.getLast();
            int num3 = stance.getIntSub();
            if ((num <= num3 ? num3 <= num2 : false) && Footing.sz.matchesNext(arg, stance)) {
               list2.add(obj2);
            }
         }

         items = list2;
         flag = false;
         Iterator iter = items.iterator();
         Object obj3;
         if (!iter.hasNext()) {
            obj3 = null;
         } else {
            Object obj4 = iter.next();
            if (!iter.hasNext()) {
               obj3 = obj4;
            } else {
               Stance stance2 = (Stance)obj4;
               boolean flag5 = false;
               double dVal = vec3d.squaredDistanceTo(stance2.getIntExtra() + 0.5, stance2.getIntSub(), stance2.getInt() + 0.5);

               do {
                  Object obj5 = iter.next();
                  Stance stance3 = (Stance)obj5;
                  boolean flag6 = false;
                  double dVal2 = vec3d.squaredDistanceTo(stance3.getIntExtra() + 0.5, stance3.getIntSub(), stance3.getInt() + 0.5);
                  if (Double.compare(dVal, dVal2) > 0) {
                     obj4 = obj5;
                     dVal = dVal2;
                  }
               } while (iter.hasNext());

               obj3 = obj4;
            }
         }

         Stance stance4 = (Stance)obj3;
         if (stance4 != null) {
            Stance stance5 = stance4;
            boolean flag7 = false;
            return stance5;
         }
      }

      return null;
   }

   public static Stance compute(AccessStances arg, CoarseVoxelView arg2, BlockPos blockPos, Vec3d vec3d, boolean bl, int i, Object object) {
      if ((i & 8) != 0) {
         bl = false;
      }

      return arg.compute(arg2, blockPos, vec3d, bl);
   }

   @Nullable
   public final Stance compute(@NotNull CoarseVoxelView arg, @NotNull BlockPos blockPos, @NotNull Vec3d vec3d) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(blockPos, "");
      Intrinsics.checkNotNullParameter(vec3d, "");
      Stance[] stanceArr = new Stance[]{
         new Stance(blockPos.getX(), blockPos.getY(), blockPos.getZ()), new Stance(blockPos.getX(), blockPos.getY() + 1, blockPos.getZ())
      };
      Iterable items = CollectionsKt.listOf(stanceArr);
      boolean flag = false;
      Iterator iter = items.iterator();

      Object obj;
      while (true) {
         if (iter.hasNext()) {
            Object obj2 = iter.next();
            Stance stance = (Stance)obj2;
            boolean flag2 = false;
            IntRange intRange = arg.getIntRange();
            int num = intRange.getFirst();
            int num2 = intRange.getLast();
            int num3 = stance.getIntSub();
            if ((num <= num3 ? num3 > num2 : true) || !Footing.sz.matchesNext(arg, stance)) {
               continue;
            }

            obj = (Stance)obj2;
            break;
         }

         obj = null;
         break;
      }

      obj = obj;
      if (obj == null) {
         obj = compute(this, arg, blockPos, vec3d, false, 8, null);
      }

      return (Stance)obj;
   }

   @NotNull
   public final CoarseVoxelView compute(@NotNull SafeContext arg, @NotNull BlockPos blockPos) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(blockPos, "");
      BlockPhysicsTable blockPhysicsTable = BlockPhysicsTable.uF.compute(AutomationConfig.REF.get().get().get());
      return this.compute(
         blockPos, arg.getClientWorld().getBottomY(), arg.getClientWorld().getBottomY() + arg.getClientWorld().getHeight() - 1, l -> compute(arg, blockPhysicsTable, l)
      );
   }

   @Nullable
   public final ImmutableSnapshotSection computeAlt(@NotNull SafeContext arg, @NotNull BlockPhysicsTable arg2, long l) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      WorldChunk worldChunk = arg.getClientWorld().getChunkManager().getChunk(ChunkSectionPos.unpackX(l), ChunkSectionPos.unpackZ(l), ChunkStatus.FULL, false);
      if (worldChunk == null) {
         return null;
      }

      WorldChunk worldChunk2 = worldChunk;
      int num = arg.getClientWorld().sectionCoordToIndex(ChunkSectionPos.unpackY(l));
      if (0 <= num ? num >= arg.getClientWorld().countVerticalSections() : true) {
         return null;
      }

      int num2 = ChunkSectionPos.unpackX(l) << 4;
      int num3 = ChunkSectionPos.unpackY(l) << 4;
      int num4 = ChunkSectionPos.unpackZ(l) << 4;
      SectionDerivation sectionDerivation = SectionDerivation.vI;
      PalettedContainer palettedContainer = worldChunk2.getSection(num).getBlockStateContainer();
      Intrinsics.checkNotNullExpressionValue(palettedContainer, "");
      return sectionDerivation.compute(palettedContainer, arg2, num2, num3, num4, (BlockView)arg.getClientWorld());
   }

   @NotNull
   public final CoarseVoxelView compute(@NotNull BlockPos blockPos, int i, int j, @NotNull Function1<? super Long, ImmutableSnapshotSection> function1) {
      Intrinsics.checkNotNullParameter(blockPos, "");
      Intrinsics.checkNotNullParameter(function1, "");
      HashMap map = new HashMap();
      int num = blockPos.getX() - 2 >> 4;
      int num2 = blockPos.getX() + 2 >> 4;
      if (num <= num2) {
         while (true) {
            int num3 = blockPos.getZ() - 2 >> 4;
            int num4 = blockPos.getZ() + 2 >> 4;
            if (num3 <= num4) {
               while (true) {
                  int num5 = Math.max(blockPos.getY() - 4, i) >> 4;
                  int num6 = Math.min(blockPos.getY() + 3, j) >> 4;
                  if (num5 <= num6) {
                     while (true) {
                        long longVal = ChunkSectionPos.asLong(num, num5, num3);
                        ImmutableSnapshotSection immutableSnapshotSection = (ImmutableSnapshotSection)function1.invoke(longVal);
                        if (immutableSnapshotSection != null) {
                           ImmutableSnapshotSection immutableSnapshotSection2 = immutableSnapshotSection;
                           boolean flag = false;
                           map.put(longVal, immutableSnapshotSection2);
                        }

                        if (num5 == num6) {
                           break;
                        }

                        num5++;
                     }
                  }

                  if (num3 == num4) {
                     break;
                  }

                  num3++;
               }
            }

            if (num == num2) {
               break;
            }

            num++;
         }
      }

      SimulationSnapshotBounds simulationSnapshotBounds = new SimulationSnapshotBounds(Integer.MIN_VALUE, i, Integer.MIN_VALUE, Integer.MAX_VALUE, j, Integer.MAX_VALUE);
      return new SnapshotSimulationEnvironment(simulationSnapshotBounds, map, null);
   }

   public final boolean matches(@NotNull BlockPos blockPos, @NotNull Function2<? super Integer, ? super Integer, Boolean> function2) {
      Intrinsics.checkNotNullParameter(blockPos, "");
      Intrinsics.checkNotNullParameter(function2, "");
      int num = blockPos.getX() - 2 >> 4;
      int num2 = blockPos.getX() + 2 >> 4;
      if (num <= num2) {
         while (true) {
            int num3 = blockPos.getZ() - 2 >> 4;
            int num4 = blockPos.getZ() + 2 >> 4;
            if (num3 <= num4) {
               while (true) {
                  if (!(Boolean)function2.invoke(num, num3)) {
                     return false;
                  }

                  if (num3 == num4) {
                     break;
                  }

                  num3++;
               }
            }

            if (num == num2) {
               break;
            }

            num++;
         }
      }

      return true;
   }

   public static final ImmutableSnapshotSection compute(SafeContext arg, BlockPhysicsTable arg2, long l) {
      return REF.computeAlt(arg, arg2, l);
   }

   static {
      Vec3i[] vecIArr = new Vec3i[]{new Vec3i(1, 0, 0), new Vec3i(-1, 0, 0), new Vec3i(0, 0, 1), new Vec3i(0, 0, -1)};
      Iterable items = CollectionsKt.listOf(vecIArr);
      boolean flag = false;
      Iterable items2 = items;
      ArrayList list = new ArrayList();
      boolean flag2 = false;

      for (Object obj : items2) {
         Vec3i vecI = (Vec3i)obj;
         boolean flag3 = false;
         Vec3i[] vecIArr2 = new Vec3i[]{vecI, null};
         Vec3i vecI2 = vecI.down();
         Intrinsics.checkNotNullExpressionValue(vecI2, "");
         vecIArr2[1] = vecI2;
         Iterable items3 = CollectionsKt.listOf(vecIArr2);
         CollectionsKt.addAll(list, items3);
      }

      LIST = list;
      List[] listArr = new List[]{LIST, CollectionsKt.listOf(new Vec3i(0, 1, 0)), CollectionsKt.listOf(new Vec3i(0, -2, 0))};
      LISTAlt = CollectionsKt.listOf(listArr);
      LISTNext = CollectionsKt.plus(CollectionsKt.listOf(CollectionsKt.listOf(Vec3i.ZERO)), LISTAlt);
   }
}
