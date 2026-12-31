package kuro.neo.pathing.world;

import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.util.math.Box;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import org.jetbrains.annotations.NotNull;

public enum CollisionClass {
   sc,
   sd,
   se,
   sf;
      public static final kotlin.enums.EnumEntries<CollisionClass> sh = kotlin.enums.EnumEntriesKt.enumEntries(values());


   @NotNull
   public static final CollisionClass.Companion sb = new CollisionClass.Companion();

   @NotNull
   public static EnumEntries<CollisionClass> getEnumEntries() {
      return sh;
   }

   public static final class Companion {
      public Companion() {
      }

      @NotNull
      public final CollisionClass compute(@NotNull VoxelShape voxelShape) {
         Intrinsics.checkNotNullParameter(voxelShape, "");
         return voxelShape.isEmpty()
            ? CollisionClass.sc
            : (voxelShape == VoxelShapes.fullCube() ? CollisionClass.sd : (this.matches(voxelShape) ? CollisionClass.sd : CollisionClass.se));
      }

      public final boolean matches(VoxelShape voxelShape) {
         List list = voxelShape.getBoundingBoxes();
         Intrinsics.checkNotNullExpressionValue(list, "");
         List list2 = (List)list;
         if (list2.size() != 1) {
            return false;
         }

         Box box = (Box)list2.get(0);
         Intrinsics.checkNotNullExpressionValue(box, "");
         return box.minX <= 1.0E-7 && box.minY <= 1.0E-7 && box.minZ <= 1.0E-7 && box.maxX >= 0.9999999 && box.maxY >= 0.9999999 && box.maxZ >= 0.9999999;
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
