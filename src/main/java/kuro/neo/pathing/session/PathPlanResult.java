package kuro.neo.pathing.session;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.search.PublishedPath2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public sealed interface PathPlanResult permits PathPlanResult.Cancelled, PathPlanResult.Failed, PathPlanResult.Planned {
   final class Cancelled implements PathPlanResult {
      @NotNull
      public static final PathPlanResult.Cancelled mQ = new PathPlanResult.Cancelled();

      @NotNull
      @Override
      public String toString() {
         return "Cancelled";
      }

      @Override
      public int hashCode() {
         return -418306732;
      }

      @Override
      public boolean equals(@Nullable Object object) {
         return this == object ? true : object instanceof PathPlanResult.Cancelled;
      }
   }

   final class Failed implements PathPlanResult {
      @NotNull
      public final String mR;
      public final boolean mS;

      public Failed(@NotNull String string, boolean bl) {
         super();
         Intrinsics.checkNotNullParameter(string, "");
         this.mR = string;
         this.mS = bl;
      }

      public Failed(String string, boolean bl, int i, DefaultConstructorMarker defaultConstructorMarker) {
         this(string, ((i & 2) != 0 ? false : bl));
      }

      @NotNull
      public final String getText() {
         return this.mR;
      }

      public final boolean check() {
         return this.mS;
      }

      @NotNull
      public final String getTextAlt() {
         return this.mR;
      }

      public final boolean checkAlt() {
         return this.mS;
      }

      @NotNull
      public final PathPlanResult.Failed compute(@NotNull String string, boolean bl) {
         Intrinsics.checkNotNullParameter(string, "");
         return new PathPlanResult.Failed(string, bl);
      }

      public static PathPlanResult.Failed compute(PathPlanResult.Failed arg, String string, boolean bl, int i, Object object) {
         if ((i & 1) != 0) {
            string = arg.mR;
         }

         if ((i & 2) != 0) {
            bl = arg.mS;
         }

         return arg.compute(string, bl);
      }

      @NotNull
      @Override
      public String toString() {
         return "Failed(reason=" + this.mR + ", mobs=" + this.mS + ")";
      }

      @Override
      public int hashCode() {
         int num = this.mR.hashCode();
         return num * 31 + Boolean.hashCode(this.mS);
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else if (!(object instanceof PathPlanResult.Failed failed)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.mR, failed.mR) ? false : this.mS == failed.mS;
         }
      }
   }

   final class Planned implements PathPlanResult {
      @NotNull
      public final PublishedPath2 mT;

      public Planned(@NotNull PublishedPath2 arg) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         this.mT = arg;
      }

      @NotNull
      public final PublishedPath2 getAlt() {
         return this.mT;
      }

      @NotNull
      public final PublishedPath2 get() {
         return this.mT;
      }

      @NotNull
      public final PathPlanResult.Planned compute(@NotNull PublishedPath2 arg) {
         Intrinsics.checkNotNullParameter(arg, "");
         return new PathPlanResult.Planned(arg);
      }

      public static PathPlanResult.Planned compute(PathPlanResult.Planned arg, PublishedPath2 arg2, int i, Object object) {
         if ((i & 1) != 0) {
            arg2 = arg.mT;
         }

         return arg.compute(arg2);
      }

      @NotNull
      @Override
      public String toString() {
         return "Planned(path=" + this.mT + ")";
      }

      @Override
      public int hashCode() {
         return this.mT.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else {
            return !(object instanceof PathPlanResult.Planned planned) ? false : Intrinsics.areEqual(this.mT, planned.mT);
         }
      }
   }
}
