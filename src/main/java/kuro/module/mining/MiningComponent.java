package kuro.module.mining;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Direction.Axis;

public final class MiningComponent {
   public static List<BlockPos> computeList(Collection<BlockPos> collection, int i, double d, double e) {
      ArrayList list = new ArrayList();
      if (collection != null && !collection.isEmpty()) {
         int num = Integer.MAX_VALUE;
         int num2 = Integer.MIN_VALUE;
         int num3 = Integer.MAX_VALUE;
         int num4 = Integer.MIN_VALUE;
         HashSet set = new HashSet(Math.max(16, collection.size() * 2));

         for (BlockPos blockPos2 : collection) {
            if (blockPos2 != null && blockPos2.getY() == i) {
               set.add(blockPos2);
               num = Math.min(num, blockPos2.getX());
               num2 = Math.max(num2, blockPos2.getX());
               num3 = Math.min(num3, blockPos2.getZ());
               num4 = Math.max(num4, blockPos2.getZ());
            }
         }

         if (set.isEmpty()) {
            return list;
         }

         boolean flag = num2 - num >= num4 - num3;
         int num5 = flag ? num3 : num;
         int num6 = flag ? num4 : num2;
         int num7 = flag ? num : num3;
         int num8 = flag ? num2 : num4;
         boolean flag2 = (flag ? e : d) <= (num5 + num6) * 0.5;
         boolean flag3 = (flag ? d : e) <= (num7 + num8) * 0.5;
         int num9 = flag2 ? 1 : -1;
         int num10 = flag3 ? 1 : -1;

         for (int num11 = flag2 ? num5 : num6; flag2 ? num11 <= num6 : num11 >= num5; num11 += num9) {
            for (int num12 = flag3 ? num7 : num8; flag3 ? num12 <= num8 : num12 >= num7; num12 += num10) {
               int num13 = flag ? num12 : num11;
               int num14 = flag ? num11 : num12;
               BlockPos blockPos3 = new BlockPos(num13, i, num14);
               if (set.contains(blockPos3)) {
                  list.add(blockPos3);
               }
            }

            num10 = -num10;
            flag3 = !flag3;
         }

         return list;
      } else {
         return list;
      }
   }

   public static List<BlockPos> computeList(BlockPos blockPos, Direction direction) {
      ArrayList list = new ArrayList(9);
      if (blockPos == null) {
         return list;
      }

      Axis axis = direction == null ? Axis.Y : direction.getAxis();

      for (int num = -1; num <= 1; num++) {
         for (int num2 = -1; num2 <= 1; num2++) {
            int num3 = 0;
            int num4 = 0;
            int num5 = 0;
            switch (axis) {
               case X:
                  num4 = num;
                  num5 = num2;
                  break;
               case Y:
                  num3 = num;
                  num5 = num2;
                  break;
               case Z:
                  num3 = num;
                  num4 = num2;
            }

            list.add(blockPos.add(num3, num4, num5));
         }
      }

      return list;
   }
}
