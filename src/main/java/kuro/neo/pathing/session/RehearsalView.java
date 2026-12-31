package kuro.neo.pathing.session;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class RehearsalView {
   @NotNull
   public final List<RehearsalPoint> qf;
   @NotNull
   public final String qg;
   public final boolean qh;
   @Nullable
   public final Double qi;

   public RehearsalView(@NotNull List<RehearsalPoint> list, @NotNull String string, boolean bl, @Nullable Double double_) {
      super();
      Intrinsics.checkNotNullParameter(list, "");
      Intrinsics.checkNotNullParameter(string, "");
      this.qf = list;
      this.qg = string;
      this.qh = bl;
      this.qi = double_;
   }

   public RehearsalView(List list, String string, boolean bl, Double double_, int i, DefaultConstructorMarker defaultConstructorMarker) {
      this(list, string, bl, ((i & 8) != 0 ? null : double_));
   }

   @NotNull
   public final List<RehearsalPoint> getList() {
      return this.qf;
   }

   @NotNull
   public final String getText() {
      return this.qg;
   }

   public final boolean checkAlt() {
      return this.qh;
   }

   @Nullable
   public final Double getDoubleAlt() {
      return this.qi;
   }

   @NotNull
   public final List<RehearsalPoint> getListAlt() {
      return this.qf;
   }

   @NotNull
   public final String getTextAlt() {
      return this.qg;
   }

   public final boolean check() {
      return this.qh;
   }

   @Nullable
   public final Double getDouble() {
      return this.qi;
   }

   @NotNull
   public final RehearsalView compute(@NotNull List<RehearsalPoint> list, @NotNull String string, boolean bl, @Nullable Double double_) {
      Intrinsics.checkNotNullParameter(list, "");
      Intrinsics.checkNotNullParameter(string, "");
      return new RehearsalView(list, string, bl, double_);
   }

   public static RehearsalView compute(RehearsalView arg, List list, String string, boolean bl, Double double_, int i, Object object) {
      if ((i & 1) != 0) {
         list = arg.qf;
      }

      if ((i & 2) != 0) {
         string = arg.qg;
      }

      if ((i & 4) != 0) {
         bl = arg.qh;
      }

      if ((i & 8) != 0) {
         double_ = arg.qi;
      }

      return arg.compute(list, string, bl, double_);
   }

   @NotNull
   @Override
   public String toString() {
      return "RehearsalView(history=" + this.qf + ", progress=" + this.qg + ", finished=" + this.qh + ", temperature=" + this.qi + ")";
   }

   @Override
   public int hashCode() {
      int num = this.qf.hashCode();
      num = num * 31 + this.qg.hashCode();
      num = num * 31 + Boolean.hashCode(this.qh);
      return num * 31 + (this.qi == null ? 0 : this.qi.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object object) {
      if (this == object) {
         return true;
      } else if (!(object instanceof RehearsalView rehearsalView)) {
         return false;
      } else if (!Intrinsics.areEqual(this.qf, rehearsalView.qf)) {
         return false;
      } else if (!Intrinsics.areEqual(this.qg, rehearsalView.qg)) {
         return false;
      } else {
         return this.qh != rehearsalView.qh ? false : Intrinsics.areEqual(this.qi, rehearsalView.qi);
      }
   }
}
