package kuro.neo.pathing.session;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class RehearsalPoint {
   public final long qc;
   public final int qd;
   @NotNull
   public final String qe;

   public RehearsalPoint(long l, int i, @NotNull String string) {
      super();
      Intrinsics.checkNotNullParameter(string, "");
      this.qc = l;
      this.qd = i;
      this.qe = string;
   }

   public final long getLongAlt() {
      return this.qc;
   }

   public final int getInt() {
      return this.qd;
   }

   @NotNull
   public final String getTextAlt() {
      return this.qe;
   }

   public final long getLong() {
      return this.qc;
   }

   public final int getIntAlt() {
      return this.qd;
   }

   @NotNull
   public final String getText() {
      return this.qe;
   }

   @NotNull
   public final RehearsalPoint compute(long l, int i, @NotNull String string) {
      Intrinsics.checkNotNullParameter(string, "");
      return new RehearsalPoint(l, i, string);
   }

   public static RehearsalPoint compute(RehearsalPoint arg, long l, int i, String string, int j, Object object) {
      if ((j & 1) != 0) {
         l = arg.qc;
      }

      if ((j & 2) != 0) {
         i = arg.qd;
      }

      if ((j & 4) != 0) {
         string = arg.qe;
      }

      return arg.compute(l, i, string);
   }

   @NotNull
   @Override
   public String toString() {
      return "RehearsalPoint(millis=" + this.qc + ", frames=" + this.qd + ", label=" + this.qe + ")";
   }

   @Override
   public int hashCode() {
      int num = Long.hashCode(this.qc);
      num = num * 31 + Integer.hashCode(this.qd);
      return num * 31 + this.qe.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object object) {
      if (this == object) {
         return true;
      } else if (!(object instanceof RehearsalPoint rehearsalPoint)) {
         return false;
      } else if (this.qc != rehearsalPoint.qc) {
         return false;
      } else {
         return this.qd != rehearsalPoint.qd ? false : Intrinsics.areEqual(this.qe, rehearsalPoint.qe);
      }
   }
}
