package kuro.neo.pathing.world.snapshot;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.physics.FallRule;
import kuro.neo.pathing.physics.UnsupportedPhysics;
import kuro.neo.pathing.physics.WaterPhysics;
import kuro.neo.pathing.world.CellClass;
import kuro.neo.pathing.world.CoarseVoxel;
import kuro.neo.pathing.world.CoarseVoxelView2;
import kuro.neo.pathing.world.CollisionClass;
import net.minecraft.util.math.Box;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SnapshotBlockPhysics {
   @NotNull
   public static final SnapshotBlockPhysics.Companion wo = new SnapshotBlockPhysics.Companion();
   @NotNull
   public final VoxelShape wp;
   public final double wq;
   public final double wr;
   public final double ws;
   @Nullable
   public final UnsupportedPhysics wt;
   @NotNull
   public final CoarseVoxel wu;
   public final boolean wv;
   public final double ww;
   public final boolean wx;
   @Nullable
   public final WaterPhysics wy;
   public final boolean wz;
   @NotNull
   public final FallRule wA;
   public final boolean wB;
   public final boolean wC;
   @Nullable
   public final VoxelShape wD;
   @Nullable
   public final DoorToggle wE;
   @Nullable
   public final List<Box> wF;
   @NotNull
   public final VoxelShape wG;
   @NotNull
   public final CollisionClass wH;
   @NotNull
   public final double[] wI;
   @NotNull
   public final CellClass wJ;
   @NotNull
   public final List<Box> wK;
   public final boolean wL;
   public final int wM;
   public static final double wN = 0.6F;
   @NotNull
   public static final SnapshotBlockPhysics wO;
   @NotNull
   public static final SnapshotBlockPhysics wP;

   public SnapshotBlockPhysics(
      @NotNull VoxelShape voxelShape,
      double d,
      double e,
      double f,
      @Nullable UnsupportedPhysics arg,
      @NotNull CoarseVoxel arg2,
      boolean bl,
      double g,
      boolean bl2,
      @Nullable WaterPhysics arg3,
      boolean bl3,
      @NotNull FallRule arg4,
      boolean bl4,
      boolean bl5,
      @Nullable VoxelShape voxelShape2,
      @Nullable DoorToggle arg5
   ) {
      super();
      Intrinsics.checkNotNullParameter(voxelShape, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(arg4, "");
      this.wp = voxelShape;
      this.wq = d;
      this.wr = e;
      this.ws = f;
      this.wt = arg;
      this.wu = arg2;
      this.wv = bl;
      this.ww = g;
      this.wx = bl2;
      this.wy = arg3;
      this.wz = bl3;
      this.wA = arg4;
      this.wB = bl4;
      this.wC = bl5;
      this.wD = voxelShape2;
      this.wE = arg5;
      this.wF = this.wD != null ? this.wD.getBoundingBoxes() : null;
      VoxelShape voxelShape3;
      if (this.wt == null && this.wy == null) {
         voxelShape3 = this.wp;
      } else {
         voxelShape3 = VoxelShapes.fullCube();
         Intrinsics.checkNotNullExpressionValue(voxelShape3, "");
      }

      this.wG = voxelShape3;
      this.wH = CollisionClass.sb.compute(this.wG);
      this.wI = CoarseVoxelView2.compute(this.wG);
      this.wJ = this.wt != null ? CellClass.rx : (this.wE != null ? CellClass.rz : CellClass.rs.compute(this.wu, this.wH));
      List list = this.wp.getBoundingBoxes();
      Intrinsics.checkNotNullExpressionValue(list, "");
      this.wK = list;
      this.wL = !this.wp.isEmpty();
      Object[] objArr = new Object[]{
         this.wK, this.wq, this.wr, this.ws, this.wt, this.wu, this.wv, this.ww, this.wx, this.wy, this.wz, this.wA, this.wB, this.wC, this.wF, this.wE
      };
      this.wM = Objects.hash(objArr);
   }

   public SnapshotBlockPhysics(
      VoxelShape voxelShape,
      double d,
      double e,
      double f,
      UnsupportedPhysics arg,
      CoarseVoxel arg2,
      boolean bl,
      double g,
      boolean bl2,
      WaterPhysics arg3,
      boolean bl3,
      FallRule arg4,
      boolean bl4,
      boolean bl5,
      VoxelShape voxelShape2,
      DoorToggle arg5,
      int i,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(
         voxelShape,
         d,
         ((i & 4) != 0 ? 1.0 : e),
         ((i & 8) != 0 ? 1.0 : f),
         ((i & 16) != 0 ? null : arg),
         ((i & 32) != 0 ? CoarseVoxel.rD.getMain() : arg2),
         ((i & 64) != 0 ? false : bl),
         ((i & 128) != 0 ? 0.0 : g),
         ((i & 256) != 0 ? false : bl2),
         ((i & 512) != 0 ? null : arg3),
         ((i & 1024) != 0 ? false : bl3),
         ((i & 2048) != 0 ? FallRule.REF.getExtra() : arg4),
         ((i & 4096) != 0 ? false : bl4),
         ((i & 8192) != 0 ? hasOutOfBoundsBox(voxelShape) : bl5),
         ((i & 16384) != 0 ? null : voxelShape2),
         ((i & 32768) != 0 ? null : arg5)
      );
   }

   private static boolean hasOutOfBoundsBox(VoxelShape voxelShape) {
      for (Box box : voxelShape.getBoundingBoxes()) {
         if (box.minX < 0.0 || box.minY < 0.0 || box.minZ < 0.0 || box.maxX > 1.0 || box.maxY > 1.0 || box.maxZ > 1.0) {
            return true;
         }
      }
      return false;
   }

   @NotNull
   public final VoxelShape getVoxelShape() {
      return this.wp;
   }

   public final double getDoubleSub() {
      return this.wq;
   }

   public final double getDoubleAlt() {
      return this.wr;
   }

   public final double getDoubleExtra() {
      return this.ws;
   }

   @Nullable
   public final UnsupportedPhysics get_10() {
      return this.wt;
   }

   @NotNull
   public final CoarseVoxel get_13() {
      return this.wu;
   }

   public final boolean checkSub() {
      return this.wv;
   }

   public final double getDoubleCore() {
      return this.ww;
   }

   public final boolean check() {
      return this.wx;
   }

   @Nullable
   public final WaterPhysics getExt() {
      return this.wy;
   }

   public final boolean checkMain() {
      return this.wz;
   }

   @NotNull
   public final FallRule getCore() {
      return this.wA;
   }

   public final boolean checkNext() {
      return this.wB;
   }

   public final boolean check_10() {
      return this.wC;
   }

   @Nullable
   public final VoxelShape getVoxelShapeExtra() {
      return this.wD;
   }

   @Nullable
   public final DoorToggle get_11() {
      return this.wE;
   }

   @NotNull
   public final VoxelShape getVoxelShapeAlt() {
      VoxelShape voxelShape3 = this.wD;
      if (this.wD == null) {
         voxelShape3 = this.wp;
      }

      return voxelShape3;
   }

   @NotNull
   public final VoxelShape getVoxelShapeMain() {
      return this.wG;
   }

   @NotNull
   public final CollisionClass getNext() {
      return this.wH;
   }

   @NotNull
   public final double[] getAlt() {
      return this.wI;
   }

   @NotNull
   public final CellClass getSub() {
      return this.wJ;
   }

   public final boolean checkCore() {
      return this.wL;
   }

   @Override
   public boolean equals(@Nullable Object object) {
      return this == object
         || object instanceof SnapshotBlockPhysics
            && this.wM == ((SnapshotBlockPhysics)object).wM
            && Intrinsics.areEqual(this.wK, ((SnapshotBlockPhysics)object).wK)
            && this.wq == ((SnapshotBlockPhysics)object).wq
            && this.wr == ((SnapshotBlockPhysics)object).wr
            && this.ws == ((SnapshotBlockPhysics)object).ws
            && Intrinsics.areEqual(this.wt, ((SnapshotBlockPhysics)object).wt)
            && Intrinsics.areEqual(this.wu, ((SnapshotBlockPhysics)object).wu)
            && this.wv == ((SnapshotBlockPhysics)object).wv
            && this.ww == ((SnapshotBlockPhysics)object).ww
            && this.wx == ((SnapshotBlockPhysics)object).wx
            && Intrinsics.areEqual(this.wy, ((SnapshotBlockPhysics)object).wy)
            && this.wz == ((SnapshotBlockPhysics)object).wz
            && Intrinsics.areEqual(this.wA, ((SnapshotBlockPhysics)object).wA)
            && this.wB == ((SnapshotBlockPhysics)object).wB
            && this.wC == ((SnapshotBlockPhysics)object).wC
            && Intrinsics.areEqual(this.wF, ((SnapshotBlockPhysics)object).wF)
            && Intrinsics.areEqual(this.wE, ((SnapshotBlockPhysics)object).wE);
   }

   @Override
   public int hashCode() {
      return this.wM;
   }

   public final boolean matches(@NotNull Box box, int i, int j, int k) {
      Intrinsics.checkNotNullParameter(box, "");
      List<Box> list = this.wK;
      boolean flag = false;
      boolean flag2;
      if (list instanceof Collection && ((Collection)list).isEmpty()) {
         flag2 = false;
      } else {
         Iterator iter = list.iterator();

         while (true) {
            if (!iter.hasNext()) {
               flag2 = false;
               break;
            }

            Object obj = iter.next();
            Box box2 = (Box)obj;
            boolean flag3 = false;
            if (box.minX < box2.maxX + i
               && box.maxX > box2.minX + i
               && box.minY < box2.maxY + j
               && box.maxY > box2.minY + j
               && box.minZ < box2.maxZ + k
               && box.maxZ > box2.minZ + k) {
               flag2 = true;
               break;
            }
         }
      }

      return flag2;
   }

   @NotNull
   public final VoxelShape getVoxelShapeNext() {
      return this.wp;
   }

   public final double getDoubleNext() {
      return this.wq;
   }

   public final double getDouble() {
      return this.wr;
   }

   public final double getDoubleMain() {
      return this.ws;
   }

   @Nullable
   public final UnsupportedPhysics getMain() {
      return this.wt;
   }

   @NotNull
   public final CoarseVoxel getAux() {
      return this.wu;
   }

   public final boolean checkEx() {
      return this.wv;
   }

   public final double getDoubleAux() {
      return this.ww;
   }

   public final boolean checkAlt() {
      return this.wx;
   }

   @Nullable
   public final WaterPhysics get_14() {
      return this.wy;
   }

   public final boolean checkExtra() {
      return this.wz;
   }

   @NotNull
   public final FallRule get_12() {
      return this.wA;
   }

   public final boolean checkExt() {
      return this.wB;
   }

   public final boolean checkAux() {
      return this.wC;
   }

   @Nullable
   public final VoxelShape getVoxelShapeSub() {
      return this.wD;
   }

   @Nullable
   public final DoorToggle getEx() {
      return this.wE;
   }

   @NotNull
   public final SnapshotBlockPhysics compute(
      @NotNull VoxelShape voxelShape,
      double d,
      double e,
      double f,
      @Nullable UnsupportedPhysics arg,
      @NotNull CoarseVoxel arg2,
      boolean bl,
      double g,
      boolean bl2,
      @Nullable WaterPhysics arg3,
      boolean bl3,
      @NotNull FallRule arg4,
      boolean bl4,
      boolean bl5,
      @Nullable VoxelShape voxelShape2,
      @Nullable DoorToggle arg5
   ) {
      Intrinsics.checkNotNullParameter(voxelShape, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(arg4, "");
      return new SnapshotBlockPhysics(voxelShape, d, e, f, arg, arg2, bl, g, bl2, arg3, bl3, arg4, bl4, bl5, voxelShape2, arg5);
   }

   public static SnapshotBlockPhysics compute(
      SnapshotBlockPhysics arg,
      VoxelShape voxelShape,
      double d,
      double e,
      double f,
      UnsupportedPhysics arg2,
      CoarseVoxel arg3,
      boolean bl,
      double g,
      boolean bl2,
      WaterPhysics arg4,
      boolean bl3,
      FallRule arg5,
      boolean bl4,
      boolean bl5,
      VoxelShape voxelShape2,
      DoorToggle arg6,
      int i,
      Object object
   ) {
      if ((i & 1) != 0) {
         voxelShape = arg.wp;
      }

      if ((i & 2) != 0) {
         d = arg.wq;
      }

      if ((i & 4) != 0) {
         e = arg.wr;
      }

      if ((i & 8) != 0) {
         f = arg.ws;
      }

      if ((i & 16) != 0) {
         arg2 = arg.wt;
      }

      if ((i & 32) != 0) {
         arg3 = arg.wu;
      }

      if ((i & 64) != 0) {
         bl = arg.wv;
      }

      if ((i & 128) != 0) {
         g = arg.ww;
      }

      if ((i & 256) != 0) {
         bl2 = arg.wx;
      }

      if ((i & 512) != 0) {
         arg4 = arg.wy;
      }

      if ((i & 1024) != 0) {
         bl3 = arg.wz;
      }

      if ((i & 2048) != 0) {
         arg5 = arg.wA;
      }

      if ((i & 4096) != 0) {
         bl4 = arg.wB;
      }

      if ((i & 8192) != 0) {
         bl5 = arg.wC;
      }

      if ((i & 16384) != 0) {
         voxelShape2 = arg.wD;
      }

      if ((i & 32768) != 0) {
         arg6 = arg.wE;
      }

      return arg.compute(voxelShape, d, e, f, arg2, arg3, bl, g, bl2, arg4, bl3, arg5, bl4, bl5, voxelShape2, arg6);
   }

   @NotNull
   @Override
   public String toString() {
      return "SnapshotBlockPhysics(collisionShape="
         + this.wp
         + ", slipperiness="
         + this.wq
         + ", velocityMultiplier="
         + this.wr
         + ", jumpVelocityMultiplier="
         + this.ws
         + ", unsupportedPhysics="
         + this.wt
         + ", coarseVoxel="
         + this.wu
         + ", fenceLike="
         + this.wv
         + ", bounceFactor="
         + this.ww
         + ", dampensSteppingSpeed="
         + this.wx
         + ", water="
         + this.wy
         + ", hotFloor="
         + this.wz
         + ", fallRule="
         + this.wA
         + ", honey="
         + this.wB
         + ", exceedsCube="
         + this.wC
         + ", outline="
         + this.wD
         + ", toggle="
         + this.wE
         + ")";
   }

   static {
      VoxelShape voxelShape3 = VoxelShapes.empty();
      Intrinsics.checkNotNullExpressionValue(voxelShape3, "");
      wO = new SnapshotBlockPhysics(
         voxelShape3, 0.0, 0.0, 0.0, null, CoarseVoxel.rD.getCore(), false, 0.0, false, null, false, null, false, false, null, null, 65502, null
      );
      voxelShape3 = VoxelShapes.fullCube();
      Intrinsics.checkNotNullExpressionValue(voxelShape3, "");
      wP = new SnapshotBlockPhysics(
         voxelShape3, 0.0, 0.0, 0.0, null, CoarseVoxel.rD.get(), false, 0.0, false, null, false, null, false, false, null, null, 65502, null
      );
   }

   public static final class Companion {
      public Companion() {
      }

      @NotNull
      public final SnapshotBlockPhysics get() {
         return SnapshotBlockPhysics.wO;
      }

      @NotNull
      public final SnapshotBlockPhysics getAlt() {
         return SnapshotBlockPhysics.wP;
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
