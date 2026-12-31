package kuro.render.esp;

import net.minecraft.util.math.BlockPos;

public final class EspComponent {
   public record Entry(EspComponent.Mode ref, BlockPos blockPos, int count, int countAlt, BlockPos blockPosAlt) {

      public Entry(EspComponent.Mode arg, BlockPos blockPos, int i, int j) {
         this(arg, blockPos, i, j, blockPos);
      }

      public EspComponent.Mode refAlt() {
         return this.ref;
      }

      public BlockPos blockPosAltAlt() {
         return this.blockPos;
      }

      public int countAltAlt() {
         return this.count;
      }

      public int getInt() {
         return this.countAlt;
      }

      public BlockPos getBlockPos() {
         return this.blockPosAlt;
      }
   }

   public enum Mode {
      REF,
      REFAlt,
      REFNext,
      REFMain,
      REFSub,
      REFExtra,
      REFCore,
      REFAux;

      public static EspComponent.Mode[] getAlt() {
         return new EspComponent.Mode[]{REF, REFAlt, REFNext, REFMain, REFSub, REFExtra, REFCore, REFAux};
      }
   }
}
