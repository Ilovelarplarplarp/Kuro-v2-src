package kuro.core.io;

import net.minecraft.block.BlockState;
import net.minecraft.fluid.FluidState;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.world.BlockView;

public final class IoComponent5 {
   public static final Direction[] DIRECTIONARRAY = Direction.values();
   public static final ThreadLocal<IoComponent5.Contract> THREADLOCAL = new ThreadLocal<>();
   public static volatile IoComponent5.Contract ref;
   public static final ThreadLocal<boolean[]> THREADLOCALAlt = ThreadLocal.withInitial(() -> new boolean[1]);
   public static volatile boolean flag;

   public static void applyNext(IoComponent5.Contract arg) {
      if (arg != null) {
         ref = arg;
         flag = arg.amountAlt() > 0.0F;
      }
   }

   public static void apply(IoComponent5.Contract arg) {
      if (ref == arg) {
         ref = null;
         flag = false;
      }
   }

   public static IoComponent5.Contract getNext() {
      return ref == null ? null : THREADLOCAL.get();
   }

   public static IoComponent5.Contract getAlt() {
      IoComponent5.Contract contract = THREADLOCAL.get();
      IoComponent5.Contract contract2 = ref;
      if (contract2 != null) {
         THREADLOCAL.set(contract2);
      } else if (contract != null) {
         THREADLOCAL.remove();
      }

      return contract;
   }

   public static void applyAlt(IoComponent5.Contract arg) {
      THREADLOCALAlt.get()[0] = false;
      if (arg != null) {
         THREADLOCAL.set(arg);
      } else {
         THREADLOCAL.remove();
      }
   }

   public static boolean check() {
      return getNext() != null;
   }

   public static boolean matches(BlockState blockState) {
      IoComponent5.Contract contract = getNext();
      return contract != null && !contract.matches(blockState);
   }

   public static boolean matchesAlt(BlockView blockView, BlockPos blockPos, BlockState blockState) {
      IoComponent5.Contract contract = getNext();
      if (contract == null) {
         return false;
      }

      if (!contract.matches(blockState)) {
         return true;
      }

      if (!contract.flagMainAlt()) {
         return false;
      }

      Mutable mutPos = new Mutable();

      for (Direction dir : DIRECTIONARRAY) {
         if (matchesAlt(blockView.getBlockState(mutPos.set(blockPos, dir)))) {
            return false;
         }
      }

      return true;
   }

   public static float getFloat() {
      IoComponent5.Contract contract = getNext();
      return contract == null ? 0.0F : contract.amountAlt();
   }

   public static boolean matches(BlockView blockView, BlockPos blockPos, BlockState blockState) {
      return getFloat() > 0.0F && matchesAlt(blockView, blockPos, blockState);
   }

   public static boolean matchesNext(BlockView blockView, BlockPos blockPos, BlockState blockState) {
      return getFloat() <= 0.0F && matchesAlt(blockView, blockPos, blockState);
   }

   public static void apply(boolean bl) {
      THREADLOCALAlt.get()[0] = bl;
   }

   public static boolean checkNext() {
      return flag && THREADLOCALAlt.get()[0] && getNext() != null;
   }

   public static int computeInt(int i) {
      return Math.max(0, Math.min(255, Math.round(i * getFloat())));
   }

   public static int computeIntAlt(int i) {
      int num = Math.round((i >>> 24) * getFloat());
      return Math.max(0, Math.min(255, num)) << 24 | i & 16777215;
   }

   public static Boolean computeBoolean(BlockState blockState, BlockState blockState2) {
      IoComponent5.Contract contract = getNext();
      if (contract == null) {
         return null;
      } else if (!contract.matches(blockState)) {
         return contract.amountAlt() > 0.0F ? null : false;
      } else if (contract.flagMainAlt()) {
         return matchesAlt(blockState2);
      } else {
         return !contract.matches(blockState2) ? true : null;
      }
   }

   public static boolean matchesAlt(BlockState blockState) {
      return blockState.isAir() || blockState.getFluidState().isIn(FluidTags.WATER);
   }

   public static boolean checkAlt() {
      IoComponent5.Contract contract = getNext();
      return contract != null && contract.checkAlt();
   }

   public static boolean matches(FluidState fluidState) {
      IoComponent5.Contract contract = getNext();
      return contract != null && !contract.matches(fluidState);
   }

   public interface Contract {
      boolean matches(BlockState blockState);

      boolean flagMainAlt();

      boolean checkAlt();

      boolean matches(FluidState fluidState);

      float amountAlt();
   }
}
