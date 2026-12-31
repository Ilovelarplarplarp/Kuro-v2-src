package kuro.neo.pathing.physics;

import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kuro.core.CoreComponent2;
import kuro.neo.lambda.interaction.managers.rotating.Rotation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.util.math.Direction.Axis;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MovementSimulator {
   @NotNull
   public static final MovementSimulator.Companion REF = new MovementSimulator.Companion();
   @NotNull
   public final PlayerPhysicsProfile ref;
   @NotNull
   public final SimulationEnvironment refAlt;
   @NotNull
   public Vec3d vec3d;
   @NotNull
   public Vec3d vec3dAlt;
   @NotNull
   public Box box;
   @NotNull
   public MovementSimulator.Pose refNext;
   @NotNull
   public Rotation refMain;
   @NotNull
   public Rotation refSub;
   public boolean flag;
   public boolean flagAlt;
   public boolean flagNext;
   public boolean flagMain;
   public int count;
   @NotNull
   public BlockPos blockPos;
   public boolean flagSub;
   public boolean flagExtra;
   public boolean flagCore;
   @Nullable
   public BlockPos blockPosAlt;
   public int countAlt;
   public boolean flagAux;
   public boolean flag_8;
   public boolean flag_9;
   public double value;
   public boolean flag_10;
   public boolean flag_11;
   public boolean flag_12;
   public int countNext;
   @NotNull
   public final Mutable mutable;
   @NotNull
   public Box boxAlt;
   @Nullable
   public Vec3d vec3dNext;
   @NotNull
   public Vec3d vec3dMain;
   @NotNull
   public Vec3d vec3dSub;
   @NotNull
   public final LongOpenHashSet longOpenHashSet;
   @NotNull
   public static final List<Axis> LIST;
   @NotNull
   public static final List<Axis> LISTAlt;

   public MovementSimulator(@NotNull PlayerPhysicsProfile arg, @NotNull SimulationEnvironment arg2, @NotNull MovementSimulationState arg3) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      this.ref = arg;
      this.refAlt = arg2;
      this.vec3d = arg3.getVec3d();
      this.vec3dAlt = arg3.getVec3dNext();
      this.box = arg3.getBox();
      Iterable items = (Iterable)MovementSimulator.Pose.getEnumEntries();
      MovementSimulator movementSimulator = this;
      boolean flag2 = false;
      Iterator iter = items.iterator();
      if (!iter.hasNext()) {
         throw new NoSuchElementException();
      }

      Object obj = iter.next();
      Object obj2;
      if (!iter.hasNext()) {
         obj2 = obj;
      } else {
         MovementSimulator.Pose pose = (MovementSimulator.Pose)obj;
         boolean flag3 = false;
         double dVal = Math.abs(this.computeDoubleAlt(pose) - arg3.getBox().getLengthY());

         do {
            Object obj3 = iter.next();
            MovementSimulator.Pose pose2 = (MovementSimulator.Pose)obj3;
            boolean flag4 = false;
            double dVal2 = Math.abs(this.computeDoubleAlt(pose2) - arg3.getBox().getLengthY());
            if (Double.compare(dVal, dVal2) > 0) {
               obj = obj3;
               dVal = dVal2;
            }
         } while (iter.hasNext());

         obj2 = obj;
      }

      movementSimulator.refNext = (MovementSimulator.Pose)obj2;
      this.refMain = arg3.getNext();
      this.refSub = arg3.getMain();
      this.flag = arg3.checkNext();
      this.flagAlt = arg3.checkCore();
      this.flagNext = arg3.check();
      this.flagMain = arg3.checkExt();
      this.count = arg3.getIntAlt();
      this.blockPos = arg3.getBlockPosNext();
      this.flagSub = arg3.check_13();
      this.flagExtra = arg3.check_15();
      this.flagCore = arg3.check_10();
      this.blockPosAlt = arg3.getBlockPosAlt();
      this.countAlt = arg3.getInt();
      this.flagAux = arg3.check_23();
      this.flag_8 = arg3.getBlockPosAlt() == null && arg3.checkNext();
      this.flag_9 = arg3.checkExtra();
      this.value = arg3.getDoubleAlt();
      this.flag_10 = arg3.check_14();
      this.flag_11 = arg3.check_16();
      this.flag_12 = arg3.check_12();
      this.countNext = arg3.getIntNext();
      this.mutable = new Mutable();
      this.boxAlt = arg3.getBox();
      Vec3d vec = Vec3d.ZERO;
      Intrinsics.checkNotNullExpressionValue(Vec3d.ZERO, "");
      this.vec3dMain = vec;
      vec = Vec3d.ZERO;
      Intrinsics.checkNotNullExpressionValue(Vec3d.ZERO, "");
      this.vec3dSub = vec;
      this.longOpenHashSet = new LongOpenHashSet();
   }

   @NotNull
   public final MovementSimulationState get() {
      return new MovementSimulationState(
         this.vec3d,
         this.refMain,
         this.vec3dAlt,
         this.box,
         this.flag,
         this.flagAlt,
         this.flagNext,
         this.flagMain,
         this.count,
         this.blockPos,
         this.flagSub,
         this.flagExtra,
         this.flagCore,
         this.blockPosAlt,
         this.countAlt,
         this.flagAux,
         this.flag_9,
         this.value,
         this.flag_10,
         this.flag_11,
         this.flag_12,
         this.countNext,
         this.refSub
      );
   }

   public final boolean checkNext() {
      return this.flag && !this.flagMain && this.refAlt.matchesExt(this.computeBlockPos(0.2F));
   }

   public final boolean matches(@NotNull MovementSimulationInput arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      if (!this.flagMain && this.checkMain()) {
         MovementSimulator movementSimulator = new MovementSimulator(this.ref, this.refAlt, this.get());

         boolean flag2;
         try {
            movementSimulator.compute(arg);
            flag2 = movementSimulator.checkNext();
         } catch (SimulationEnvironmentException simulationEnvironmentException) {
            flag2 = false;
         }

         return flag2;
      } else {
         return false;
      }
   }

   public final boolean checkMain() {
      Box box2 = this.box.stretch(this.vec3dAlt).expand(1.0);
      Intrinsics.checkNotNullExpressionValue(box2, "");
      Box box3 = box2;
      return this.refAlt
         .matchesCore(
            MathHelper.floor(box3.minX),
            MathHelper.floor(box3.minY),
            MathHelper.floor(box3.minZ),
            MathHelper.floor(box3.maxX),
            MathHelper.floor(box3.maxY),
            MathHelper.floor(box3.maxZ)
         );
   }

   @NotNull
   public final MovementSimulationState compute(@NotNull MovementSimulationInput arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      this.flag_11 = this.flag_10;
      this.updateMain();
      this.flag_10 = this.checkAlt();
      this.countNext = this.flag_10 && this.ref.check() && !this.checkSub() ? this.countNext - 1 : Math.min(this.countNext + 4, 300);
      this.updateAux();
      if (this.countAlt > 0) {
         int num = this.countAlt;
         this.countAlt = num + -1;
      }

      boolean flag2 = this.flagAux;
      boolean flag3 = !this.flag_12
         && (
            this.refNext == MovementSimulator.Pose.REF
               ? this.flagMain
               : this.matches(MovementSimulator.Pose.REFAlt) && (this.flagMain || !this.matches(MovementSimulator.Pose.REF))
         );
      boolean flag4 = flag3 || this.refNext == MovementSimulator.Pose.REFNext && !this.flag_9;
      boolean flag5 = this.flag_9 && !this.flag_11;
      Rotation rot = this.ref.computeAlt(this.refMain, arg.get());
      this.refSub = this.ref.compute(this.refMain, rot);
      this.refMain = rot;
      this.flagMain = arg.checkMain();
      Vec2f vec2f2 = new Vec2f((float)RangesKt.coerceIn(arg.getDoubleNext(), -1.0, 1.0), (float)RangesKt.coerceIn(arg.getDoubleAlt(), -1.0, 1.0)).normalize();
      Intrinsics.checkNotNullExpressionValue(vec2f2, "");
      Vec2f vec2f3 = vec2f2;
      boolean flag6 = vec2f3.y > 1.0E-5F;
      if (flag3 || arg.getDoubleAlt() < 0.0) {
         this.countAlt = 0;
      }

      if (!this.flagNext && this.ref.checkExtra() && flag6 && !flag5 && (!flag4 || this.flag_11)) {
         if (!flag2) {
            if (this.countAlt > 0) {
               this.flagNext = true;
            } else {
               this.countAlt = this.ref.getIntAlt();
            }
         }

         if (arg.checkSub()) {
            this.flagNext = true;
         }
      }

      boolean flag7 = this.flag_12
         ? !this.flag_9 || !flag6 && !this.flag && !arg.checkMain()
         : !this.ref.checkExtra() || flag5 || !flag6 || this.flagSub && !this.flagExtra;
      if (this.flagNext && flag7) {
         this.flagNext = false;
      }

      if (this.flag_9 && arg.checkMain()) {
         Vec3d vec = this.vec3dAlt.add(0.0, -0.04F, 0.0);
         Intrinsics.checkNotNullExpressionValue(vec, "");
         this.vec3dAlt = vec;
      }

      this.flagAux = flag6;
      if (vec2f3.lengthSquared() != 0.0F) {
         vec2f2 = vec2f3.multiply(0.98F);
         Intrinsics.checkNotNullExpressionValue(vec2f2, "");
         vec2f3 = vec2f2;
         if (arg.checkAlt()) {
            vec2f2 = vec2f3.multiply(this.ref.getFloat());
            Intrinsics.checkNotNullExpressionValue(vec2f2, "");
            vec2f3 = vec2f2;
         }

         if (flag4) {
            vec2f2 = vec2f3.multiply((float)this.ref.getDouble_13());
            Intrinsics.checkNotNullExpressionValue(vec2f2, "");
            vec2f3 = vec2f2;
         }

         vec2f3 = this.computeVec2f(vec2f3);
      }

      if (this.count > 0) {
         this.count += -1;
      }

      boolean flag8 = this.vec3dAlt.horizontalLengthSquared() < 9.0E-6;
      boolean flag9 = Math.abs(this.vec3dAlt.y) < 0.003;
      if (flag8 || flag9) {
         this.vec3dAlt = new Vec3d(flag8 ? 0.0 : this.vec3dAlt.x, flag9 ? 0.0 : this.vec3dAlt.y, flag8 ? 0.0 : this.vec3dAlt.z);
      }

      this.flagAlt = arg.checkCore();
      if (this.flagAlt) {
         boolean flag10 = this.flag_9 && this.value > 0.0;
         if (!flag10 || this.flag && !(this.value > this.ref.getDouble_12())) {
            if ((this.flag || flag10 && this.value <= this.ref.getDouble_12()) && this.count == 0) {
               this.count = 7;
               this.updateCore();
            }
         } else {
            Vec3d vec2 = this.vec3dAlt.add(0.0, 0.04F, 0.0);
            Intrinsics.checkNotNullExpressionValue(vec2, "");
            this.vec3dAlt = vec2;
         }
      } else {
         this.count = 0;
      }

      this.boxAlt = this.box;
      this.vec3dNext = null;
      this.apply(vec2f3.y, vec2f3.x);
      this.updateExtra();
      this.updateNext();
      return this.get();
   }

   public final double computeDoubleAlt(MovementSimulator.Pose arg) {
      return switch (arg) {
         case REF -> this.ref.getDouble_21();
         case REFAlt -> this.ref.getDouble_26();
         case REFNext -> this.ref.getDouble_29();
         default -> throw new NoWhenBranchMatchedException();
      };
   }

   public final double computeDouble(MovementSimulator.Pose arg) {
      return switch (arg) {
         case REF -> this.ref.getDouble_31();
         case REFAlt -> this.ref.getDoubleEx();
         case REFNext -> this.ref.getDouble_11();
         default -> throw new NoWhenBranchMatchedException();
      };
   }

   public final void updateNext() {
      MovementSimulator.Pose pose = this.flag_12
         ? MovementSimulator.Pose.REFNext
         : (this.flagMain ? MovementSimulator.Pose.REFAlt : MovementSimulator.Pose.REF);
      if (pose != this.refNext && this.matches(MovementSimulator.Pose.REFNext)) {
         MovementSimulator.Pose pose2 = this.matches(pose)
            ? pose
            : (this.matches(MovementSimulator.Pose.REFAlt) ? MovementSimulator.Pose.REFAlt : MovementSimulator.Pose.REFNext);
         if (pose2 != this.refNext) {
            this.refNext = pose2;
            this.box = this.computeBox(pose2);
         }
      }
   }

   public final boolean matches(MovementSimulator.Pose arg) {
      SimulationEnvironment simulationEnvironment = this.refAlt;
      Box box2 = this.computeBox(arg).contract(1.0E-7);
      Intrinsics.checkNotNullExpressionValue(box2, "");
      return simulationEnvironment.matchesExtra(box2);
   }

   public final Box computeBox(MovementSimulator.Pose arg) {
      double dVal = this.ref.getDoubleCore() / 2.0;
      return new Box(
         this.vec3d.x - dVal, this.vec3d.y, this.vec3d.z - dVal, this.vec3d.x + dVal, this.vec3d.y + this.computeDoubleAlt(arg), this.vec3d.z + dVal
      );
   }

   public final void updateMain() {
      double dVal = this.box.minY + 0.001;
      int num = MathHelper.floor(this.box.minX + 0.001);
      int num2 = MathHelper.ceil(this.box.maxX - 0.001);
      int num3 = MathHelper.floor(dVal);
      int num4 = MathHelper.ceil(this.box.maxY - 0.001);
      int num5 = MathHelper.floor(this.box.minZ + 0.001);
      int num6 = MathHelper.ceil(this.box.maxZ - 0.001);
      this.value = 0.0;
      this.flag_9 = false;
      if (this.refAlt.matchesNext(num, num3, num5, num2 - 1, num4 - 1, num6 - 1)) {
         double dVal2 = 0.0;
         boolean flag2 = false;
         Vec3d vec = Vec3d.ZERO;
         Intrinsics.checkNotNullExpressionValue(Vec3d.ZERO, "");
         Vec3d vec2 = vec;
         int num7 = 0;

         for (int num8 = num; num8 < num2; num8++) {
            for (int num9 = num3; num9 < num4; num9++) {
               for (int num10 = num5; num10 < num6; num10++) {
                  SimulationEnvironment simulationEnvironment = this.refAlt;
                  Mutable mutPos = this.mutable.set(num8, num9, num10);
                  Intrinsics.checkNotNullExpressionValue(mutPos, "");
                  WaterPhysics waterPhysics = simulationEnvironment.compute((BlockPos)mutPos);
                  if (waterPhysics != null) {
                     WaterPhysics waterPhysics2 = waterPhysics;
                     double dVal3 = num9 + waterPhysics2.getFloat();
                     if (!(dVal3 < dVal)) {
                        flag2 = true;
                        dVal2 = Math.max(dVal3 - dVal, dVal2);
                        vec = vec2.add(dVal2 < 0.4 ? waterPhysics2.getVec3d().multiply(dVal2) : waterPhysics2.getVec3d());
                        Intrinsics.checkNotNullExpressionValue(vec, "");
                        vec2 = vec;
                        num7++;
                     }
                  }
               }
            }
         }

         if (vec2.length() > 0.0) {
            if (num7 > 0) {
               vec = vec2.multiply(1.0 / num7);
               Intrinsics.checkNotNullExpressionValue(vec, "");
               vec2 = vec;
            }

            vec = vec2.multiply(0.014);
            Intrinsics.checkNotNullExpressionValue(vec, "");
            vec2 = vec;
            if (Math.abs(this.vec3dAlt.x) < 0.003 && Math.abs(this.vec3dAlt.z) < 0.003 && vec2.length() < 0.0045000000000000005) {
               vec = vec2.normalize().multiply(0.0045000000000000005);
               Intrinsics.checkNotNullExpressionValue(vec, "");
               vec2 = vec;
            }

            Vec3d vec3 = this.vec3dAlt.add(vec2);
            Intrinsics.checkNotNullExpressionValue(vec3, "");
            this.vec3dAlt = vec3;
         }

         this.value = dVal2;
         this.flag_9 = flag2;
      }
   }

   public final boolean checkAlt() {
      if (!this.flag_9) {
         return false;
      }

      double dVal = this.vec3d.y + this.computeDouble(this.refNext);
      SimulationEnvironment simulationEnvironment = this.refAlt;
      Mutable mutPos = this.mutable.set(this.vec3d.x, dVal, this.vec3d.z);
      Intrinsics.checkNotNullExpressionValue(mutPos, "");
      WaterPhysics waterPhysics = simulationEnvironment.compute((BlockPos)mutPos);
      if (waterPhysics == null) {
         return false;
      }

      WaterPhysics waterPhysics2 = waterPhysics;
      return this.mutable.getY() + waterPhysics2.getFloat() > dVal;
   }

   public final void updateAux() {
      boolean flag2;
      if (this.flag_12) {
         flag2 = this.flagNext && this.flag_9;
      } else {
         label19: {
            if (this.flagNext && this.flag_11) {
               SimulationEnvironment simulationEnvironment = this.refAlt;
               Mutable mutPos = this.mutable.set(this.vec3d.x, this.vec3d.y, this.vec3d.z);
               Intrinsics.checkNotNullExpressionValue(mutPos, "");
               if (simulationEnvironment.compute((BlockPos)mutPos) != null) {
                  flag2 = true;
                  break label19;
               }
            }

            flag2 = false;
         }
      }

      this.flag_12 = flag2;
   }

   public final Vec2f computeVec2f(Vec2f vec2f) {
      float fVal = vec2f.length();
      if (fVal <= 0.0F) {
         return vec2f;
      }

      Vec2f vec2f2 = vec2f.multiply(1.0F / fVal);
      Intrinsics.checkNotNullExpressionValue(vec2f2, "");
      Vec2f vec2f3 = vec2f2;
      float fVal2 = Math.abs(vec2f3.x);
      float fVal3 = Math.abs(vec2f3.y);
      float fVal4 = fVal3 > fVal2 ? fVal2 / fVal3 : fVal3 / fVal2;
      float fVal5 = MathHelper.sqrt(1.0F + fVal4 * fVal4);
      vec2f2 = vec2f3.multiply(Math.min(fVal * fVal5, 1.0F));
      Intrinsics.checkNotNullExpressionValue(vec2f2, "");
      return vec2f2;
   }

   public final void apply(double d, double e) {
      Vec3d vec = new Vec3d(e, 0.0, d);
      if (this.flag_12) {
         this.update();
      }

      if (this.flag_9) {
         this.apply(vec);
      } else {
         this.applyMain(vec);
      }
   }

   public final double getDouble() {
      return this.vec3dAlt.y <= 0.0 && this.ref.checkAux() ? Math.min(this.ref.getDouble_17(), 0.01) : this.ref.getDouble_17();
   }

   public final void update() {
      double dVal = -MathHelper.sin(this.refMain.getFloat() * (float) (Math.PI / 180.0));
      double dVal2 = dVal < -0.2 ? 0.085 : 0.06;
      if (!(dVal <= 0.0) && !this.flagAlt) {
         SimulationEnvironment simulationEnvironment = this.refAlt;
         Mutable mutPos = this.mutable.set(this.vec3d.x, this.vec3d.y + 1.0 - 0.1, this.vec3d.z);
         Intrinsics.checkNotNullExpressionValue(mutPos, "");
         if (simulationEnvironment.compute((BlockPos)mutPos) == null) {
            return;
         }
      }

      Vec3d vec = this.vec3dAlt.add(0.0, (dVal - this.vec3dAlt.y) * dVal2, 0.0);
      Intrinsics.checkNotNullExpressionValue(vec, "");
      this.vec3dAlt = vec;
   }

   public final void apply(Vec3d vec3d) {
      boolean flag2 = this.vec3dAlt.y <= 0.0;
      double dVal = this.vec3d.y;
      double dVal2 = this.getDouble();
      float fVal = this.flagNext ? 0.9F : 0.8F;
      float fVal2 = 0.02F;
      float fVal3 = (float)this.ref.getDoubleNext();
      if (!this.flag) {
         fVal3 *= 0.5F;
      }

      if (fVal3 > 0.0F) {
         fVal += (0.54600006F - fVal) * fVal3;
         fVal2 += (this.getFloat() - fVal2) * fVal3;
      }

      if (this.ref.checkAlt()) {
         fVal = 0.96F;
      }

      this.vec3dAlt = CoreComponent2.computeVec3dAlt(this.vec3dAlt, this.computeVec3d(vec3d, fVal2, this.refMain.getFloatAlt()));
      this.applyNext(vec3d);
      Vec3d vec = this.vec3dAlt;
      if (this.flagSub && this.check()) {
         vec = new Vec3d(vec.x, 0.2, vec.z);
      }

      Vec3d vec2 = vec.multiply(fVal, 0.8F, fVal);
      Intrinsics.checkNotNullExpressionValue(vec2, "");
      vec = vec2;
      Vec3d vec3;
      if (dVal2 != 0.0 && !this.flagNext) {
         boolean flag3 = flag2 && Math.abs(vec.y - 0.005) >= 0.003 && Math.abs(vec.y - dVal2 / 16.0) < 0.003;
         vec3 = new Vec3d(vec.x, flag3 ? -0.003 : vec.y - dVal2 / 16.0, vec.z);
      } else {
         vec3 = vec;
      }

      this.vec3dAlt = vec3;
      if (this.flagSub) {
         Box box2 = this.box.offset(this.vec3dAlt.x, this.vec3dAlt.y + 0.6F - this.vec3d.y + dVal, this.vec3dAlt.z);
         Intrinsics.checkNotNullExpressionValue(box2, "");
         Box box3 = box2;
         if (this.refAlt.matchesExtra(box3) && !this.refAlt.matches(box3)) {
            this.vec3dAlt = new Vec3d(this.vec3dAlt.x, 0.3F, this.vec3dAlt.z);
         }
      }
   }

   public final void applyMain(Vec3d vec3d) {
      double dVal = this.getDouble();
      float fVal = (float)this.refAlt.computeDoubleCore(this.blockPos);
      double dVal2 = (this.flag ? fVal : 1.0F) * 0.91F;
      this.apply(vec3d, fVal);
      if (this.check()) {
         this.vec3dAlt = this.computeVec3dNext(this.vec3dAlt);
      }

      this.applyNext(vec3d);
      if (this.check() && (this.flagSub || this.flagAlt)) {
         this.vec3dAlt = new Vec3d(this.vec3dAlt.x, 0.2, this.vec3dAlt.z);
      }

      this.vec3dAlt = CoreComponent2.computeVec3dAlt(this.vec3dAlt, CoreComponent2.computeVec3dAlt(CoreComponent2.getVec3d(), dVal));
      this.vec3dAlt = CoreComponent2.computeVec3d(this.vec3dAlt, new Vec3d(dVal2, 0.98F, dVal2));
   }

   public final boolean check() {
      return this.refAlt.matchesSub(CoreComponent2.computeBlockPos(this.vec3d));
   }

   public final Vec3d computeVec3dNext(Vec3d vec3d) {
      double dVal = 0.15F;
      boolean flag2 = this.flagMain && vec3d.y < 0.0;
      return new Vec3d(RangesKt.coerceIn(vec3d.x, -dVal, dVal), flag2 ? 0.0 : Math.max(vec3d.y, -dVal), RangesKt.coerceIn(vec3d.z, -dVal, dVal));
   }

   public final void apply(Vec3d vec3d, float f) {
      float fVal = this.flag ? this.getFloat() * (0.21600002F / (f * f * f)) : (this.flagNext ? 0.025999999F : 0.02F);
      this.vec3dAlt = CoreComponent2.computeVec3dAlt(this.vec3dAlt, this.computeVec3d(vec3d, fVal, this.refMain.getFloatAlt()));
   }

   public final float getFloat() {
      return (float)(this.flagNext ? this.ref.getDouble_10() * 1.300000011920929 : this.ref.getDouble_10());
   }

   public final void applyNext(Vec3d vec3d) {
      Vec3d vec = this.computeVec3d(this.vec3dAlt);
      Vec3d vec2 = this.computeVec3dAlt(vec);
      double dVal = vec2.lengthSquared();
      if (dVal > 1.0E-7 || vec.lengthSquared() - dVal < 1.0E-7) {
         this.vec3dNext = this.vec3d;
         this.vec3dMain = vec2;
         this.vec3dSub = vec;
         this.vec3d = CoreComponent2.computeVec3dAlt(this.vec3d, vec2);
      }

      boolean flag2 = !MathHelper.approximatelyEquals(vec2.x, vec.x);
      boolean flag3 = vec2.y != vec.y;
      boolean flag4 = !MathHelper.approximatelyEquals(vec2.z, vec.z);
      this.flagSub = flag2 || flag4;
      this.flagExtra = this.flagSub && this.matches(vec3d, vec2);
      this.flagCore = flag3;
      this.flag = flag3 && vec.y < 0.0;
      Box box2 = this.getBox().offset(this.vec3d);
      Intrinsics.checkNotNullExpressionValue(box2, "");
      this.box = box2;
      this.applyAlt(vec2);
      if (!this.flag_9) {
         this.updateMain();
      }

      if (this.flagSub) {
         this.vec3dAlt = new Vec3d(flag2 ? 0.0 : this.vec3dAlt.x, this.vec3dAlt.y, flag4 ? 0.0 : this.vec3dAlt.z);
      }

      if (this.flagCore) {
         this.updateSub();
      }

      this.blockPos = this.computeBlockPos(0.500001F);
      MovementSimulator movementSimulator = this;
      SimulationEnvironment simulationEnvironment = this.refAlt;
      boolean flag5 = false;
      BlockPos blockPos2 = CoreComponent2.computeBlockPos(movementSimulator.vec3d);
      boolean flag6 = false;
      double dVal2 = simulationEnvironment.computeDoubleExtra(blockPos2);
      BlockPos blockPos3 = movementSimulator.blockPos;
      boolean flag7 = false;
      double dVal3 = simulationEnvironment.computeDoubleExtra(blockPos3);
      double dVal4 = dVal2 == 1.0 ? dVal3 : dVal2;
      this.vec3dAlt = CoreComponent2.computeVec3d(this.vec3dAlt, new Vec3d(dVal4, 1.0, dVal4));
   }

   public final void updateSub() {
      double dVal = this.flagMain ? 0.0 : this.refAlt.computeDouble(this.computeBlockPos(0.2F));
      this.vec3dAlt = dVal > 0.0 && this.vec3dAlt.y < 0.0
         ? new Vec3d(this.vec3dAlt.x, -this.vec3dAlt.y * dVal, this.vec3dAlt.z)
         : new Vec3d(this.vec3dAlt.x, 0.0, this.vec3dAlt.z);
   }

   public final void updateExtra() {
      this.updateAlt();
      Box box2 = this.boxAlt.contract(1.0E-5F);
      Intrinsics.checkNotNullExpressionValue(box2, "");
      Box box3 = box2;
      box2 = this.box.contract(1.0E-5F);
      Intrinsics.checkNotNullExpressionValue(box2, "");
      Box box4 = box2;
      int num = MathHelper.floor(Math.min(box3.minX, box4.minX));
      int num2 = MathHelper.floor(Math.min(box3.minY, box4.minY));
      int num3 = MathHelper.floor(Math.min(box3.minZ, box4.minZ));
      int num4 = MathHelper.floor(Math.max(box3.maxX, box4.maxX));
      int num5 = MathHelper.floor(Math.max(box3.maxY, box4.maxY));
      int num6 = MathHelper.floor(Math.max(box3.maxZ, box4.maxZ));
      boolean flag2 = this.refAlt.matchesExtra(num, num2, num3, num4, num5, num6);
      boolean flag3 = !this.flag && this.refAlt.matchesMain(num, num2, num3, num4, num5, num6);
      if (flag2 || flag3) {
         MovementSimulator movementSimulator = this;
         boolean flag4 = false;
         movementSimulator.longOpenHashSet.clear();
         Vec3d vec = movementSimulator.vec3dNext;
         if (vec != null && !(movementSimulator.vec3dMain.lengthSquared() <= 0.0)) {
            boolean flag5 = Math.abs(movementSimulator.vec3dSub.x) < Math.abs(movementSimulator.vec3dSub.z);
            Vec3d vec2 = vec;

            for (Axis axis : flag5 ? REF.getList() : REF.getListAlt()) {
               double dVal = axis.choose(movementSimulator.vec3dMain.x, movementSimulator.vec3dMain.y, movementSimulator.vec3dMain.z);
               if (dVal != 0.0) {
                  Vec3d vec3 = vec2.offset(axis.getPositiveDirection(), dVal);
                  Intrinsics.checkNotNullExpressionValue(vec3, "");
                  Vec3d vec4 = vec3;
                  Vec3d vec5 = vec4.subtract(vec2);
                  Intrinsics.checkNotNullExpressionValue(vec5, "");
                  Vec3d vec6 = vec5;
                  box2 = movementSimulator.getBox().offset(vec4).contract(1.0E-5F);
                  Intrinsics.checkNotNullExpressionValue(box2, "");
                  Box box5 = box2;
                  if (vec6.lengthSquared() < 9.9999994E-11F) {
                     Box box6 = box5;
                     boolean flag6 = false;
                     int num7 = MathHelper.floor(box6.minZ);
                     int num8 = MathHelper.floor(box6.maxZ);
                     if (num7 <= num8) {
                        while (true) {
                           int num9 = MathHelper.floor(box6.minY);
                           int num10 = MathHelper.floor(box6.maxY);
                           if (num9 <= num10) {
                              while (true) {
                                 int num11 = MathHelper.floor(box6.minX);
                                 int num12 = MathHelper.floor(box6.maxX);
                                 if (num11 <= num12) {
                                    while (true) {
                                       int num13 = num7;
                                       int num14 = num9;
                                       int num15 = num11;
                                       boolean flag7 = false;
                                       if (movementSimulator.longOpenHashSet.add(BlockPos.asLong(num15, num14, num13))) {
                                          boolean flag8 = true;
                                          int num16 = num13;
                                          int num17 = num14;
                                          int num18 = num15;
                                          boolean flag9 = false;
                                          if (flag2 && flag8) {
                                             this.applyAlt(num18, num17, num16);
                                          }

                                          if (flag3) {
                                             this.apply(num18, num17, num16);
                                          }
                                       }

                                       if (num11 == num12) {
                                          break;
                                       }

                                       num11++;
                                    }
                                 }

                                 if (num9 == num10) {
                                    break;
                                 }

                                 num9++;
                              }
                           }

                           if (num7 == num8) {
                              break;
                           }

                           num7++;
                        }
                     }
                  } else {
                     boolean flag10 = vec2.squaredDistanceTo(vec4) > 0.9999800001005053;
                     box2 = box5.offset(vec6.multiply(-1.0));
                     Intrinsics.checkNotNullExpressionValue(box2, "");
                     Box box7 = box2;
                     Box box8 = box7;
                     Vec3d vec7 = vec6;
                     boolean flag11 = false;
                     int num19 = MathHelper.floor(box8.minX);
                     int num20 = MathHelper.floor(box8.minY);
                     int num21 = MathHelper.floor(box8.minZ);
                     int num22 = MathHelper.floor(box8.maxX);
                     int num23 = MathHelper.floor(box8.maxY);
                     int num24 = MathHelper.floor(box8.maxZ);
                     boolean flag12 = Math.abs(vec7.x) < Math.abs(vec7.z);
                     int num25 = 0;
                     int num26 = num23 - num20;
                     if (num25 <= num26) {
                        while (true) {
                           int num27 = vec7.y >= 0.0 ? num20 + num25 : num23 - num25;
                           int num28 = 0;
                           int num29 = flag12 ? num24 - num21 : num22 - num19;
                           if (num28 <= num29) {
                              while (true) {
                                 int num30 = 0;
                                 int num31 = flag12 ? num22 - num19 : num24 - num21;
                                 if (num30 <= num31) {
                                    while (true) {
                                       byte byteVal = (byte)(flag12 ? num30 : num28);
                                       byte byteVal2 = (byte)(flag12 ? num28 : num30);
                                       int num32 = vec7.x >= 0.0 ? num19 + byteVal : num22 - byteVal;
                                       int num33 = vec7.z >= 0.0 ? num21 + byteVal2 : num24 - byteVal2;
                                       int num34 = num27;
                                       int num35 = num32;
                                       boolean flag13 = false;
                                       if (movementSimulator.longOpenHashSet.add(BlockPos.asLong(num35, num34, num33))) {
                                          boolean flag14 = flag10 || box5.intersects(num35, num34, num33, num35 + 1.0, num34 + 1.0, num33 + 1.0);
                                          int num36 = num33;
                                          int num37 = num34;
                                          int num38 = num35;
                                          boolean flag15 = false;
                                          if (flag2 && flag14) {
                                             this.applyAlt(num38, num37, num36);
                                          }

                                          if (flag3) {
                                             this.apply(num38, num37, num36);
                                          }
                                       }

                                       if (num30 == num31) {
                                          break;
                                       }

                                       num30++;
                                    }
                                 }

                                 if (num28 == num29) {
                                    break;
                                 }

                                 num28++;
                              }
                           }

                           if (num25 == num26) {
                              break;
                           }

                           num25++;
                        }
                     }

                     box8 = flag10 ? box7.union(box5) : box5;
                     Intrinsics.checkNotNull(box8);
                     box8 = box8;
                     vec7 = vec6;
                     flag11 = false;
                     num19 = MathHelper.floor(box8.minX);
                     num20 = MathHelper.floor(box8.minY);
                     num21 = MathHelper.floor(box8.minZ);
                     num22 = MathHelper.floor(box8.maxX);
                     num23 = MathHelper.floor(box8.maxY);
                     num24 = MathHelper.floor(box8.maxZ);
                     flag12 = Math.abs(vec7.x) < Math.abs(vec7.z);
                     num25 = 0;
                     num26 = num23 - num20;
                     if (num25 <= num26) {
                        while (true) {
                           int num39 = vec7.y >= 0.0 ? num20 + num25 : num23 - num25;
                           int num40 = 0;
                           int num41 = flag12 ? num24 - num21 : num22 - num19;
                           if (num40 <= num41) {
                              while (true) {
                                 int num42 = 0;
                                 int num43 = flag12 ? num22 - num19 : num24 - num21;
                                 if (num42 <= num43) {
                                    while (true) {
                                       byte byteVal3 = (byte)(flag12 ? num42 : num40);
                                       byte byteVal4 = (byte)(flag12 ? num40 : num42);
                                       int num44 = vec7.x >= 0.0 ? num19 + byteVal3 : num22 - byteVal3;
                                       int num45 = vec7.z >= 0.0 ? num21 + byteVal4 : num24 - byteVal4;
                                       int num46 = num39;
                                       int num47 = num44;
                                       boolean flag16 = false;
                                       if (movementSimulator.longOpenHashSet.add(BlockPos.asLong(num47, num46, num45))) {
                                          boolean flag17 = true;
                                          int num48 = num45;
                                          int num49 = num46;
                                          int num50 = num47;
                                          boolean flag18 = false;
                                          if (flag2 && flag17) {
                                             this.applyAlt(num50, num49, num48);
                                          }

                                          if (flag3) {
                                             this.apply(num50, num49, num48);
                                          }
                                       }

                                       if (num42 == num43) {
                                          break;
                                       }

                                       num42++;
                                    }
                                 }

                                 if (num40 == num41) {
                                    break;
                                 }

                                 num40++;
                              }
                           }

                           if (num25 == num26) {
                              break;
                           }

                           num25++;
                        }
                     }
                  }

                  vec2 = vec4;
               }
            }
         } else {
            box2 = movementSimulator.box.contract(1.0E-5F);
            Intrinsics.checkNotNullExpressionValue(box2, "");
            Box box9 = box2;
            boolean flag19 = false;
            int num51 = MathHelper.floor(box9.minZ);
            int num52 = MathHelper.floor(box9.maxZ);
            if (num51 <= num52) {
               while (true) {
                  int num53 = MathHelper.floor(box9.minY);
                  int num54 = MathHelper.floor(box9.maxY);
                  if (num53 <= num54) {
                     while (true) {
                        int num55 = MathHelper.floor(box9.minX);
                        int num56 = MathHelper.floor(box9.maxX);
                        if (num55 <= num56) {
                           while (true) {
                              int num57 = num51;
                              int num58 = num53;
                              int num59 = num55;
                              boolean flag20 = false;
                              boolean flag21 = true;
                              int num60 = num57;
                              int num61 = num58;
                              int num62 = num59;
                              boolean flag22 = false;
                              if (flag2 && flag21) {
                                 this.applyAlt(num62, num61, num60);
                              }

                              if (flag3) {
                                 this.apply(num62, num61, num60);
                              }

                              if (num55 == num56) {
                                 break;
                              }

                              num55++;
                           }
                        }

                        if (num53 == num54) {
                           break;
                        }

                        num53++;
                     }
                  }

                  if (num51 == num52) {
                     break;
                  }

                  num51++;
               }
            }
         }
      }
   }

   public final void apply(Function4<? super Integer, ? super Integer, ? super Integer, ? super Boolean, Unit> function4) {
      boolean flag2 = false;
      this.longOpenHashSet.clear();
      Vec3d vec = this.vec3dNext;
      if (vec != null && !(this.vec3dMain.lengthSquared() <= 0.0)) {
         boolean flag3 = Math.abs(this.vec3dSub.x) < Math.abs(this.vec3dSub.z);
         Vec3d vec2 = vec;

         for (Axis axis : flag3 ? REF.getList() : REF.getListAlt()) {
            double dVal = axis.choose(this.vec3dMain.x, this.vec3dMain.y, this.vec3dMain.z);
            if (dVal != 0.0) {
               Vec3d vec3 = vec2.offset(axis.getPositiveDirection(), dVal);
               Intrinsics.checkNotNullExpressionValue(vec3, "");
               Vec3d vec4 = vec3;
               vec3 = vec4.subtract(vec2);
               Intrinsics.checkNotNullExpressionValue(vec3, "");
               Vec3d vec5 = vec3;
               Box box2 = this.getBox().offset(vec4).contract(1.0E-5F);
               Intrinsics.checkNotNullExpressionValue(box2, "");
               Box box3 = box2;
               if (vec5.lengthSquared() < 9.9999994E-11F) {
                  Box box4 = box3;
                  boolean flag4 = false;
                  int num = MathHelper.floor(box4.minZ);
                  int num2 = MathHelper.floor(box4.maxZ);
                  if (num <= num2) {
                     while (true) {
                        int num3 = MathHelper.floor(box4.minY);
                        int num4 = MathHelper.floor(box4.maxY);
                        if (num3 <= num4) {
                           while (true) {
                              int num5 = MathHelper.floor(box4.minX);
                              int num6 = MathHelper.floor(box4.maxX);
                              if (num5 <= num6) {
                                 while (true) {
                                    int num7 = num;
                                    int num8 = num3;
                                    int num9 = num5;
                                    boolean flag5 = false;
                                    if (this.longOpenHashSet.add(BlockPos.asLong(num9, num8, num7))) {
                                       function4.invoke(num9, num8, num7, true);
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
               } else {
                  boolean flag6 = vec2.squaredDistanceTo(vec4) > 0.9999800001005053;
                  Box box5 = box3.offset(vec5.multiply(-1.0));
                  Intrinsics.checkNotNullExpressionValue(box5, "");
                  Box box6 = box5;
                  Box box7 = box6;
                  Vec3d vec6 = vec5;
                  boolean flag7 = false;
                  int num10 = MathHelper.floor(box7.minX);
                  int num11 = MathHelper.floor(box7.minY);
                  int num12 = MathHelper.floor(box7.minZ);
                  int num13 = MathHelper.floor(box7.maxX);
                  int num14 = MathHelper.floor(box7.maxY);
                  int num15 = MathHelper.floor(box7.maxZ);
                  boolean flag8 = Math.abs(vec6.x) < Math.abs(vec6.z);
                  int num16 = 0;
                  int num17 = num14 - num11;
                  if (num16 <= num17) {
                     while (true) {
                        int num18 = vec6.y >= 0.0 ? num11 + num16 : num14 - num16;
                        int num19 = 0;
                        int num20 = flag8 ? num15 - num12 : num13 - num10;
                        if (num19 <= num20) {
                           while (true) {
                              int num21 = 0;
                              int num22 = flag8 ? num13 - num10 : num15 - num12;
                              if (num21 <= num22) {
                                 while (true) {
                                    byte byteVal = (byte)(flag8 ? num21 : num19);
                                    byte byteVal2 = (byte)(flag8 ? num19 : num21);
                                    int num23 = vec6.x >= 0.0 ? num10 + byteVal : num13 - byteVal;
                                    int num24 = vec6.z >= 0.0 ? num12 + byteVal2 : num15 - byteVal2;
                                    int num25 = num18;
                                    int num26 = num23;
                                    boolean flag9 = false;
                                    if (this.longOpenHashSet.add(BlockPos.asLong(num26, num25, num24))) {
                                       function4.invoke(
                                          num26, num25, num24, flag6 || box3.intersects(num26, num25, num24, num26 + 1.0, num25 + 1.0, num24 + 1.0)
                                       );
                                    }

                                    if (num21 == num22) {
                                       break;
                                    }

                                    num21++;
                                 }
                              }

                              if (num19 == num20) {
                                 break;
                              }

                              num19++;
                           }
                        }

                        if (num16 == num17) {
                           break;
                        }

                        num16++;
                     }
                  }

                  box7 = flag6 ? box6.union(box3) : box3;
                  Intrinsics.checkNotNull(box7);
                  box7 = box7;
                  vec6 = vec5;
                  flag7 = false;
                  num10 = MathHelper.floor(box7.minX);
                  num11 = MathHelper.floor(box7.minY);
                  num12 = MathHelper.floor(box7.minZ);
                  num13 = MathHelper.floor(box7.maxX);
                  num14 = MathHelper.floor(box7.maxY);
                  num15 = MathHelper.floor(box7.maxZ);
                  flag8 = Math.abs(vec6.x) < Math.abs(vec6.z);
                  num16 = 0;
                  num17 = num14 - num11;
                  if (num16 <= num17) {
                     while (true) {
                        int num27 = vec6.y >= 0.0 ? num11 + num16 : num14 - num16;
                        int num28 = 0;
                        int num29 = flag8 ? num15 - num12 : num13 - num10;
                        if (num28 <= num29) {
                           while (true) {
                              int num30 = 0;
                              int num31 = flag8 ? num13 - num10 : num15 - num12;
                              if (num30 <= num31) {
                                 while (true) {
                                    byte byteVal3 = (byte)(flag8 ? num30 : num28);
                                    byte byteVal4 = (byte)(flag8 ? num28 : num30);
                                    int num32 = vec6.x >= 0.0 ? num10 + byteVal3 : num13 - byteVal3;
                                    int num33 = vec6.z >= 0.0 ? num12 + byteVal4 : num15 - byteVal4;
                                    int num34 = num27;
                                    int num35 = num32;
                                    boolean flag10 = false;
                                    if (this.longOpenHashSet.add(BlockPos.asLong(num35, num34, num33))) {
                                       function4.invoke(num35, num34, num33, true);
                                    }

                                    if (num30 == num31) {
                                       break;
                                    }

                                    num30++;
                                 }
                              }

                              if (num28 == num29) {
                                 break;
                              }

                              num28++;
                           }
                        }

                        if (num16 == num17) {
                           break;
                        }

                        num16++;
                     }
                  }
               }

               vec2 = vec4;
            }
         }
      } else {
         Box box8 = this.box.contract(1.0E-5F);
         Intrinsics.checkNotNullExpressionValue(box8, "");
         Box box9 = box8;
         boolean flag11 = false;
         int num36 = MathHelper.floor(box9.minZ);
         int num37 = MathHelper.floor(box9.maxZ);
         if (num36 <= num37) {
            while (true) {
               int num38 = MathHelper.floor(box9.minY);
               int num39 = MathHelper.floor(box9.maxY);
               if (num38 <= num39) {
                  while (true) {
                     int num40 = MathHelper.floor(box9.minX);
                     int num41 = MathHelper.floor(box9.maxX);
                     if (num40 <= num41) {
                        while (true) {
                           int num42 = num36;
                           int num43 = num38;
                           int num44 = num40;
                           boolean flag12 = false;
                           function4.invoke(num44, num43, num42, true);
                           if (num40 == num41) {
                              break;
                           }

                           num40++;
                        }
                     }

                     if (num38 == num39) {
                        break;
                     }

                     num38++;
                  }
               }

               if (num36 == num37) {
                  break;
               }

               num36++;
            }
         }
      }
   }

   public final void apply(Box box, Function3<? super Integer, ? super Integer, ? super Integer, Unit> function3) {
      boolean flag2 = false;
      int num = MathHelper.floor(box.minZ);
      int num2 = MathHelper.floor(box.maxZ);
      if (num <= num2) {
         while (true) {
            int num3 = MathHelper.floor(box.minY);
            int num4 = MathHelper.floor(box.maxY);
            if (num3 <= num4) {
               while (true) {
                  int num5 = MathHelper.floor(box.minX);
                  int num6 = MathHelper.floor(box.maxX);
                  if (num5 <= num6) {
                     while (true) {
                        function3.invoke(num5, num3, num);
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
   }

   public final void apply(Box box, Vec3d vec3d, Function3<? super Integer, ? super Integer, ? super Integer, Unit> function3) {
      boolean flag2 = false;
      int num = MathHelper.floor(box.minX);
      int num2 = MathHelper.floor(box.minY);
      int num3 = MathHelper.floor(box.minZ);
      int num4 = MathHelper.floor(box.maxX);
      int num5 = MathHelper.floor(box.maxY);
      int num6 = MathHelper.floor(box.maxZ);
      boolean flag3 = Math.abs(vec3d.x) < Math.abs(vec3d.z);
      int num7 = 0;
      int num8 = num5 - num2;
      if (num7 <= num8) {
         while (true) {
            int num9 = vec3d.y >= 0.0 ? num2 + num7 : num5 - num7;
            int num10 = 0;
            int num11 = flag3 ? num6 - num3 : num4 - num;
            if (num10 <= num11) {
               while (true) {
                  int num12 = 0;
                  int num13 = flag3 ? num4 - num : num6 - num3;
                  if (num12 <= num13) {
                     while (true) {
                        byte byteVal = (byte)(flag3 ? num12 : num10);
                        byte byteVal2 = (byte)(flag3 ? num10 : num12);
                        function3.invoke(vec3d.x >= 0.0 ? num + byteVal : num4 - byteVal, num9, vec3d.z >= 0.0 ? num3 + byteVal2 : num6 - byteVal2);
                        if (num12 == num13) {
                           break;
                        }

                        num12++;
                     }
                  }

                  if (num10 == num11) {
                     break;
                  }

                  num10++;
               }
            }

            if (num7 == num8) {
               break;
            }

            num7++;
         }
      }
   }

   public final void apply(int i, int j, int k) {
      SimulationEnvironment simulationEnvironment = this.refAlt;
      Mutable mutPos = this.mutable.set(i, j, k);
      Intrinsics.checkNotNullExpressionValue(mutPos, "");
      if (simulationEnvironment.matchesCore((BlockPos)mutPos) && this.matches(i, j, k)) {
         double dVal = this.computeDoubleNext(this.vec3dAlt.y);
         Vec3d vec;
         if (dVal < -0.13) {
            double dVal2 = -0.05 / dVal;
            vec = new Vec3d(this.vec3dAlt.x * dVal2, this.computeDouble(-0.05), this.vec3dAlt.z * dVal2);
         } else {
            vec = new Vec3d(this.vec3dAlt.x, this.computeDouble(-0.05), this.vec3dAlt.z);
         }

         this.vec3dAlt = vec;
      }
   }

   public final boolean matches(int i, int j, int k) {
      if (this.flag || this.vec3d.y > j + 0.9375 - 1.0E-7) {
         return false;
      }

      if (this.computeDoubleNext(this.vec3dAlt.y) >= -0.08) {
         return false;
      }

      double dVal = 0.4375 + (float)this.ref.getDoubleCore() / 2.0F;
      return Math.abs(i + 0.5 - this.vec3d.x) + 1.0E-7 > dVal || Math.abs(k + 0.5 - this.vec3d.z) + 1.0E-7 > dVal;
   }

   public final double computeDoubleNext(double d) {
      return d / 0.98F + 0.08;
   }

   public final double computeDouble(double d) {
      return (d - 0.08) * 0.98F;
   }

   public final void updateAlt() {
      if (this.flag && !this.flagMain) {
         double dVal = Math.abs(this.vec3dAlt.y);
         if (!(dVal >= 0.1)) {
            if (this.refAlt.matchesEx(this.computeBlockPos(0.2F))) {
               double dVal2 = 0.4 + dVal * 0.2;
               this.vec3dAlt = new Vec3d(this.vec3dAlt.x * dVal2, this.vec3dAlt.y, this.vec3dAlt.z * dVal2);
            }
         }
      }
   }

   public final void applyAlt(int i, int j, int k) {
      SimulationEnvironment simulationEnvironment = this.refAlt;
      Mutable mutPos = this.mutable.set(i, j, k);
      Intrinsics.checkNotNullExpressionValue(mutPos, "");
      WaterPhysics waterPhysics = simulationEnvironment.compute((BlockPos)mutPos);
      if (waterPhysics != null) {
         BubbleColumn bubbleColumn = waterPhysics.get();
         if (bubbleColumn != null) {
            BubbleColumn bubbleColumn2;
            boolean flag2 = false;
            label30: {
               bubbleColumn2 = bubbleColumn;
               simulationEnvironment = this.refAlt;
               mutPos = this.mutable.set(i, j + 1, k);
               Intrinsics.checkNotNullExpressionValue(mutPos, "");
               if (simulationEnvironment.compute((BlockPos)mutPos) == null) {
                  simulationEnvironment = this.refAlt;
                  Box box2 = new Box((BlockPos)this.mutable).contract(1.0E-7);
                  Intrinsics.checkNotNullExpressionValue(box2, "");
                  if (simulationEnvironment.matchesExtra(box2)) {
                     flag2 = true;
                     break label30;
                  }
               }

               flag2 = false;
            }

            boolean flag3 = flag2;
            double dVal = this.vec3dAlt.y;
            double dVal2 = bubbleColumn2 == BubbleColumn.REF && flag3
               ? Math.min(1.8, dVal + 0.1)
               : (bubbleColumn2 == BubbleColumn.REF ? Math.min(0.7, dVal + 0.06) : (flag3 ? Math.max(-0.9, dVal - 0.03) : Math.max(-0.3, dVal - 0.03)));
            this.vec3dAlt = new Vec3d(this.vec3dAlt.x, dVal2, this.vec3dAlt.z);
            return;
         }
      }
   }

   public final boolean checkSub() {
      SimulationEnvironment simulationEnvironment = this.refAlt;
      Mutable mutPos = this.mutable.set(this.vec3d.x, this.vec3d.y + this.computeDouble(this.refNext), this.vec3d.z);
      Intrinsics.checkNotNullExpressionValue(mutPos, "");
      WaterPhysics waterPhysics = simulationEnvironment.compute((BlockPos)mutPos);
      return (waterPhysics != null ? waterPhysics.get() : null) != null;
   }

   public final boolean matches(Vec3d vec3d, Vec3d vec3d2) {
      float fVal = this.refMain.getFloatAlt() * (float) (Math.PI / 180.0);
      double dVal = MathHelper.sin(fVal);
      double dVal2 = MathHelper.cos(fVal);
      double dVal3 = vec3d.x * dVal2 - vec3d.z * dVal;
      double dVal4 = vec3d.z * dVal2 + vec3d.x * dVal;
      double dVal5 = dVal3 * dVal3 + dVal4 * dVal4;
      double dVal6 = vec3d2.x * vec3d2.x + vec3d2.z * vec3d2.z;
      if (!(dVal5 < 1.0E-5F) && !(dVal6 < 1.0E-5F)) {
         double dVal7 = dVal3 * vec3d2.x + dVal4 * vec3d2.z;
         double dVal8 = dVal7 / Math.sqrt(dVal5 * dVal6);
         return Math.acos(dVal8) < 0.13962634F;
      } else {
         return false;
      }
   }

   public final void applyAlt(Vec3d vec3d) {
      if (!this.flag) {
         this.flag_8 = false;
         this.blockPosAlt = null;
      } else {
         Box box2 = new Box(this.box.minX, this.box.minY - 1.0E-6, this.box.minZ, this.box.maxX, this.box.minY, this.box.maxZ);
         BlockPos blockPos2 = this.refAlt.computeBlockPos(box2, this.vec3d);
         if (blockPos2 == null && !this.flag_8) {
            Box box3 = box2.offset(-vec3d.x, 0.0, -vec3d.z);
            Intrinsics.checkNotNullExpressionValue(box3, "");
            Box box4 = box3;
            blockPos2 = this.refAlt.computeBlockPos(box4, this.vec3d);
            this.blockPosAlt = blockPos2;
         } else {
            this.blockPosAlt = blockPos2;
         }

         this.flag_8 = blockPos2 == null;
      }
   }

   public final double computeDouble(Function1<? super BlockPos, Double> function1) {
      boolean flag2 = false;
      double dVal = ((Number)function1.invoke(CoreComponent2.computeBlockPos(this.vec3d))).doubleValue();
      double dVal2 = ((Number)function1.invoke(this.blockPos)).doubleValue();
      return dVal == 1.0 ? dVal2 : dVal;
   }

   public final BlockPos computeBlockPos(double d) {
      if (this.blockPosAlt == null) {
         return CoreComponent2.computeBlockPos(CoreComponent2.computeVec3dAlt(this.vec3d, CoreComponent2.computeVec3dAlt(CoreComponent2.getVec3d(), d)));
      }

      BlockPos blockPos2 = this.blockPosAlt;
      if (d <= 1.0E-5F) {
         return blockPos2;
      }

      if (this.refAlt.matchesAlt(blockPos2)) {
         return blockPos2;
      }

      BlockPos blockPos3 = blockPos2.withY(MathHelper.floor(this.vec3d.y - d));
      Intrinsics.checkNotNullExpressionValue(blockPos3, "");
      return blockPos3;
   }

   public final void updateCore() {
      MovementSimulator movementSimulator = this;
      SimulationEnvironment simulationEnvironment = this.refAlt;
      boolean flag2 = false;
      BlockPos blockPos2 = CoreComponent2.computeBlockPos(movementSimulator.vec3d);
      boolean flag3 = false;
      double dVal = simulationEnvironment.computeDoubleNext(blockPos2);
      BlockPos blockPos3 = movementSimulator.blockPos;
      boolean flag4 = false;
      double dVal2 = simulationEnvironment.computeDoubleNext(blockPos3);
      float fVal = (float)(dVal == 1.0 ? dVal2 : dVal);
      float fVal2 = (float)this.ref.getDoubleExtra() * fVal + (float)this.ref.getDouble_14();
      if (!(fVal2 <= 1.0E-5F)) {
         this.vec3dAlt = new Vec3d(this.vec3dAlt.x, Math.max(fVal2, this.vec3dAlt.y), this.vec3dAlt.z);
         if (this.flagNext) {
            float fVal3 = this.refMain.getFloatAlt() * (float) (Math.PI / 180.0);
            this.vec3dAlt = CoreComponent2.computeVec3dAlt(this.vec3dAlt, new Vec3d(-MathHelper.sin(fVal3) * 0.2, 0.0, MathHelper.cos(fVal3) * 0.2));
         }
      }
   }

   public final Vec3d computeVec3dAlt(Vec3d vec3d) {
      return vec3d.lengthSquared() == 0.0 ? vec3d : this.refAlt.computeVec3d(vec3d, this.box, this.flag, this.ref.getDouble_16());
   }

   public final Vec3d computeVec3d(Vec3d vec3d) {
      if (this.flagMain && !(vec3d.y > 0.0) && (this.flag || this.flag_9 && !this.matches(0.0, 0.0))) {
         double dVal = vec3d.x;
         double dVal2 = vec3d.z;

         while (dVal != 0.0 && this.matches(dVal, 0.0)) {
            dVal = this.computeDoubleAlt(dVal);
         }

         while (dVal2 != 0.0 && this.matches(0.0, dVal2)) {
            dVal2 = this.computeDoubleAlt(dVal2);
         }

         while (dVal != 0.0 && dVal2 != 0.0 && this.matches(dVal, dVal2)) {
            dVal = this.computeDoubleAlt(dVal);
            dVal2 = this.computeDoubleAlt(dVal2);
         }

         return dVal == vec3d.x && dVal2 == vec3d.z ? vec3d : new Vec3d(dVal, vec3d.y, dVal2);
      } else {
         return vec3d;
      }
   }

   public final boolean matches(double d, double e) {
      return this.refAlt
         .matchesExtra(
            new Box(
               this.box.minX + 1.0E-7 + d,
               this.box.minY - this.ref.getDouble_16() - 1.0E-7,
               this.box.minZ + 1.0E-7 + e,
               this.box.maxX - 1.0E-7 + d,
               this.box.minY,
               this.box.maxZ - 1.0E-7 + e
            )
         );
   }

   public final double computeDoubleAlt(double d) {
      return Math.abs(d) <= 0.05 ? 0.0 : d - Math.signum(d) * 0.05;
   }

   public final Box getBox() {
      Box box2 = this.box.offset(-this.box.minX, -this.box.minY, -this.box.minZ).offset(-this.box.getLengthX() * 0.5, 0.0, -this.box.getLengthZ() * 0.5);
      Intrinsics.checkNotNullExpressionValue(box2, "");
      return box2;
   }

   public final Vec3d computeVec3d(Vec3d vec3d, float f, float g) {
      double dVal = vec3d.lengthSquared();
      if (dVal < 1.0E-7) {
         Vec3d vec = Vec3d.ZERO;
         Intrinsics.checkNotNullExpressionValue(Vec3d.ZERO, "");
         return vec;
      } else {
         Vec3d vec2 = (dVal > 1.0 ? vec3d.normalize() : vec3d).multiply(f);
         Intrinsics.checkNotNullExpressionValue(vec2, "");
         Vec3d vec3 = vec2;
         float fVal = g * (float) (Math.PI / 180.0);
         float fVal2 = MathHelper.sin(fVal);
         float fVal3 = MathHelper.cos(fVal);
         return new Vec3d(vec3.x * fVal3 - vec3.z * fVal2, vec3.y, vec3.z * fVal3 + vec3.x * fVal2);
      }
   }

   static {
      Axis[] axisArr = new Axis[]{Axis.Y, Axis.Z, Axis.X};
      LIST = CollectionsKt.listOf(axisArr);
      axisArr = new Axis[]{Axis.Y, Axis.X, Axis.Z};
      LISTAlt = CollectionsKt.listOf(axisArr);
   }

   public static final class Companion {
      public Companion() {
      }

      @NotNull
      public final List<Axis> getList() {
         return MovementSimulator.LIST;
      }

      @NotNull
      public final List<Axis> getListAlt() {
         return MovementSimulator.LISTAlt;
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }

   public enum Pose {
      REF,
      REFAlt,
      REFNext;
      public static final kotlin.enums.EnumEntries<Pose> enumEntries = kotlin.enums.EnumEntriesKt.enumEntries(values());


      @NotNull
      public static EnumEntries<MovementSimulator.Pose> getEnumEntries() {
         return enumEntries;
      }
   }
}
