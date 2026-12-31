package kuro.neo.pathing.session;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.actions.InputTape;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.search.PublishedPath2;
import kuro.neo.pathing.search.TrajectoryPlan2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Rehearsal {
   @NotNull
   public final List<Stance> pW;
   @NotNull
   public volatile List<RehearsalPoint> list;
   @Nullable
   public volatile PublishedPath2 pX;
   @NotNull
   public volatile String pY;
   public volatile boolean flag;
   @Nullable
   public volatile Double pZ;
   public boolean qa;
   public volatile boolean qb;
   public int oZ;

   public Rehearsal(@NotNull List<Stance> list) {
      super();
      Intrinsics.checkNotNullParameter(list, "");
      this.pW = list;
      this.list = CollectionsKt.emptyList();
      this.pY = "planning the spine";
   }

   @NotNull
   public final List<Stance> getList() {
      return this.pW;
   }

   @NotNull
   public final List<RehearsalPoint> getListAlt() {
      return this.list;
   }

   @Nullable
   public final PublishedPath2 get() {
      return this.pX;
   }

   @NotNull
   public final String getText() {
      return this.pY;
   }

   public final void apply(@NotNull String string) {
      Intrinsics.checkNotNullParameter(string, "");
      this.pY = string;
   }

   public final boolean check() {
      return this.flag;
   }

   public final void apply(boolean bl) {
      this.flag = bl;
   }

   @Nullable
   public final Double getDouble() {
      return this.pZ;
   }

   public final void apply(@Nullable Double double_) {
      this.pZ = double_;
   }

   public final boolean checkNext() {
      return this.qa;
   }

   public final void applyAlt(boolean bl) {
      this.qa = bl;
   }

   public final boolean checkAlt() {
      return this.qb;
   }

   public final void applyNext(boolean bl) {
      this.qb = bl;
   }

   public final int getInt() {
      return this.oZ;
   }

   public final void apply(int i) {
      this.oZ = i;
   }

   @Nullable
   public final Integer getInteger() {
      if (this.pX != null) {
         TrajectoryPlan2 trajectoryPlan2 = this.pX.getAlt();
         if (trajectoryPlan2 != null) {
            InputTape inputTape = trajectoryPlan2.get();
            if (inputTape != null) {
               return inputTape.getInt();
            }
         }
      }

      return null;
   }

   @NotNull
   public final RehearsalView getAlt() {
      return new RehearsalView(this.list, this.pY, this.flag, this.pZ);
   }

   public final boolean matches(@NotNull RehearsalPoint arg, @NotNull PublishedPath2 arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      PublishedPath2 publishedPath2 = this.pX;
      if (publishedPath2 != null && arg2.getAlt().get().getInt() >= publishedPath2.getAlt().get().getInt()) {
         return false;
      }

      this.pX = arg2;
      this.list = CollectionsKt.plus(this.list, arg);
      return true;
   }
}
