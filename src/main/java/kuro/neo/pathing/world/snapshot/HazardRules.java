package kuro.neo.pathing.world.snapshot;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class HazardRules {
   @NotNull
   public static final HazardRules.Companion vl = new HazardRules.Companion();
   public final boolean vm;
   public final boolean vn;
   public final boolean vo;
   public final boolean vp;
   @NotNull
   public static final HazardRules vq = new HazardRules(false, false, false, false, 15, null);
   @NotNull
   public static final HazardRules vr = new HazardRules(false, false, false, false, 8, null);

   public HazardRules(boolean bl, boolean bl2, boolean bl3, boolean bl4) {
      this.vm = bl;
      this.vn = bl2;
      this.vo = bl3;
      this.vp = bl4;
   }

   public HazardRules(boolean bl, boolean bl2, boolean bl3, boolean bl4, int i, DefaultConstructorMarker defaultConstructorMarker) {
      this(((i & 1) != 0 ? true : bl), ((i & 2) != 0 ? true : bl2), ((i & 4) != 0 ? true : bl3), ((i & 8) != 0 ? false : bl4));
   }

   public final boolean checkAlt() {
      return this.vm;
   }

   public final boolean checkAux() {
      return this.vn;
   }

   public final boolean checkCore() {
      return this.vo;
   }

   public final boolean checkSub() {
      return this.vp;
   }

   public final boolean checkExtra() {
      return this.vm;
   }

   public final boolean check() {
      return this.vn;
   }

   public final boolean checkNext() {
      return this.vo;
   }

   public final boolean checkMain() {
      return this.vp;
   }

   @NotNull
   public final HazardRules compute(boolean bl, boolean bl2, boolean bl3, boolean bl4) {
      return new HazardRules(bl, bl2, bl3, bl4);
   }

   public static HazardRules compute(HazardRules arg, boolean bl, boolean bl2, boolean bl3, boolean bl4, int i, Object object) {
      if ((i & 1) != 0) {
         bl = arg.vm;
      }

      if ((i & 2) != 0) {
         bl2 = arg.vn;
      }

      if ((i & 4) != 0) {
         bl3 = arg.vo;
      }

      if ((i & 8) != 0) {
         bl4 = arg.vp;
      }

      return arg.compute(bl, bl2, bl3, bl4);
   }

   @NotNull
   @Override
   public String toString() {
      return "HazardRules(avoidFire=" + this.vm + ", avoidCacti=" + this.vn + ", sneakOnMagma=" + this.vo + ", openDoors=" + this.vp + ")";
   }

   @Override
   public int hashCode() {
      int num = Boolean.hashCode(this.vm);
      num = num * 31 + Boolean.hashCode(this.vn);
      num = num * 31 + Boolean.hashCode(this.vo);
      return num * 31 + Boolean.hashCode(this.vp);
   }

   @Override
   public boolean equals(@Nullable Object object) {
      if (this == object) {
         return true;
      } else if (!(object instanceof HazardRules hazardRules)) {
         return false;
      } else if (this.vm != hazardRules.vm) {
         return false;
      } else if (this.vn != hazardRules.vn) {
         return false;
      } else {
         return this.vo != hazardRules.vo ? false : this.vp == hazardRules.vp;
      }
   }

   public HazardRules() {
      this(false, false, false, false, 15, null);
   }

   public static final class Companion {
      public Companion() {
      }

      @NotNull
      public final HazardRules get() {
         return HazardRules.vq;
      }

      @NotNull
      public final HazardRules getAlt() {
         return HazardRules.vr;
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
