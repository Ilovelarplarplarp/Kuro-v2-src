package kuro.neo.pathing.search;

import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.core.Stance;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class AnchorKey {
   @NotNull
   public final Stance ref;
   public final int count;
   public final int countAlt;
   public final int countNext;
   public final int countMain;
   public final int countSub;
   public final int countExtra;
   public final boolean flag;
   public final boolean flagAlt;
   public final boolean flagNext;

   public AnchorKey(@NotNull Stance arg, int i, int j, int k, int l, int m, int n, boolean bl, boolean bl2, boolean bl3) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      this.ref = arg;
      this.count = i;
      this.countAlt = j;
      this.countNext = k;
      this.countMain = l;
      this.countSub = m;
      this.countExtra = n;
      this.flag = bl;
      this.flagAlt = bl2;
      this.flagNext = bl3;
   }

   @NotNull
   public final Stance get() {
      return this.ref;
   }

   public final int getInt() {
      return this.count;
   }

   public final int getIntAux() {
      return this.countAlt;
   }

   public final int getInt_11() {
      return this.countNext;
   }

   public final int getIntMain() {
      return this.countMain;
   }

   public final int getIntAlt() {
      return this.countSub;
   }

   public final int getInt_10() {
      return this.countExtra;
   }

   public final boolean checkNext() {
      return this.flag;
   }

   public final boolean check() {
      return this.flagAlt;
   }

   public final boolean checkMain() {
      return this.flagNext;
   }

   @NotNull
   public final Stance getAlt() {
      return this.ref;
   }

   public final int getIntSub() {
      return this.count;
   }

   public final int getIntCore() {
      return this.countAlt;
   }

   public final int getIntEx() {
      return this.countNext;
   }

   public final int getIntExtra() {
      return this.countMain;
   }

   public final int getIntExt() {
      return this.countSub;
   }

   public final int getIntNext() {
      return this.countExtra;
   }

   public final boolean checkExtra() {
      return this.flag;
   }

   public final boolean checkAlt() {
      return this.flagAlt;
   }

   public final boolean checkSub() {
      return this.flagNext;
   }

   @NotNull
   public final AnchorKey compute(@NotNull Stance arg, int i, int j, int k, int l, int m, int n, boolean bl, boolean bl2, boolean bl3) {
      Intrinsics.checkNotNullParameter(arg, "");
      return new AnchorKey(arg, i, j, k, l, m, n, bl, bl2, bl3);
   }

   public static AnchorKey compute(
      AnchorKey arg, Stance arg2, int i, int j, int k, int l, int m, int n, boolean bl, boolean bl2, boolean bl3, int o, Object object
   ) {
      if ((o & 1) != 0) {
         arg2 = arg.ref;
      }

      if ((o & 2) != 0) {
         i = arg.count;
      }

      if ((o & 4) != 0) {
         j = arg.countAlt;
      }

      if ((o & 8) != 0) {
         k = arg.countNext;
      }

      if ((o & 16) != 0) {
         l = arg.countMain;
      }

      if ((o & 32) != 0) {
         m = arg.countSub;
      }

      if ((o & 64) != 0) {
         n = arg.countExtra;
      }

      if ((o & 128) != 0) {
         bl = arg.flag;
      }

      if ((o & 256) != 0) {
         bl2 = arg.flagAlt;
      }

      if ((o & 512) != 0) {
         bl3 = arg.flagNext;
      }

      return arg.compute(arg2, i, j, k, l, m, n, bl, bl2, bl3);
   }

   @NotNull
   @Override
   public String toString() {
      return "AnchorKey(stance="
         + this.ref
         + ", localX="
         + this.count
         + ", localY="
         + this.countAlt
         + ", localZ="
         + this.countNext
         + ", speed="
         + this.countMain
         + ", verticalSpeed="
         + this.countSub
         + ", direction="
         + this.countExtra
         + ", airborne="
         + this.flag
         + ", sprinting="
         + this.flagAlt
         + ", hazardKnown="
         + this.flagNext
         + ")";
   }

   @Override
   public int hashCode() {
      int num = this.ref.hashCode();
      num = num * 31 + Integer.hashCode(this.count);
      num = num * 31 + Integer.hashCode(this.countAlt);
      num = num * 31 + Integer.hashCode(this.countNext);
      num = num * 31 + Integer.hashCode(this.countMain);
      num = num * 31 + Integer.hashCode(this.countSub);
      num = num * 31 + Integer.hashCode(this.countExtra);
      num = num * 31 + Boolean.hashCode(this.flag);
      num = num * 31 + Boolean.hashCode(this.flagAlt);
      return num * 31 + Boolean.hashCode(this.flagNext);
   }

   @Override
   public boolean equals(@Nullable Object object) {
      if (this == object) {
         return true;
      } else if (!(object instanceof AnchorKey anchorKey)) {
         return false;
      } else if (!Intrinsics.areEqual(this.ref, anchorKey.ref)) {
         return false;
      } else if (this.count != anchorKey.count) {
         return false;
      } else if (this.countAlt != anchorKey.countAlt) {
         return false;
      } else if (this.countNext != anchorKey.countNext) {
         return false;
      } else if (this.countMain != anchorKey.countMain) {
         return false;
      } else if (this.countSub != anchorKey.countSub) {
         return false;
      } else if (this.countExtra != anchorKey.countExtra) {
         return false;
      } else if (this.flag != anchorKey.flag) {
         return false;
      } else {
         return this.flagAlt != anchorKey.flagAlt ? false : this.flagNext == anchorKey.flagNext;
      }
   }
}
