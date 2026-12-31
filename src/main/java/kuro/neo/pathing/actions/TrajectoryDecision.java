package kuro.neo.pathing.actions;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.core.MovementId;
import kuro.neo.pathing.core.MovementKeys;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.core.Via;
import kuro.neo.pathing.launch.BounceSolution;
import kuro.neo.pathing.launch.LaunchSolution;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface TrajectoryDecision {
   @NotNull
   String getTextAlt();

   @NotNull
   Stance getAlt();

   @Nullable
   default Integer getInteger() {
      return null;
   }

   default boolean checkNext() {
      return false;
   }

   default boolean checkMain() {
      return false;
   }

   final class Bounce implements TrajectoryDecision {
      @NotNull
      public final Stance ref;
      @NotNull
      public final BounceSolution refAlt;
      @NotNull
      public final String text;

      public Bounce(Stance arg, BounceSolution arg2, String string) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(arg2, "");
         Intrinsics.checkNotNullParameter(string, "");
         this.ref = arg;
         this.refAlt = arg2;
         this.text = string;
      }

      public Bounce(Stance arg, BounceSolution arg2, String string, int i, DefaultConstructorMarker defaultConstructorMarker) {
         this(arg, arg2, ((i & 4) != 0 ? MovementId.REF.getTextMain() : string), null);
      }

      @NotNull
      @Override
      public Stance getAlt() {
         return this.ref;
      }

      @NotNull
      public final BounceSolution get() {
         return this.refAlt;
      }

      @NotNull
      @Override
      public String getTextAlt() {
         return this.text;
      }

      @NotNull
      public final Stance getMain() {
         return this.ref;
      }

      @NotNull
      public final BounceSolution getNext() {
         return this.refAlt;
      }

      @NotNull
      public final String getText() {
         return this.text;
      }

      @NotNull
      public final TrajectoryDecision.Bounce compute(@NotNull Stance arg, @NotNull BounceSolution arg2, @NotNull String string) {
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(arg2, "");
         Intrinsics.checkNotNullParameter(string, "");
         return new TrajectoryDecision.Bounce(arg, arg2, string, null);
      }

      public static TrajectoryDecision.Bounce compute(TrajectoryDecision.Bounce arg, Stance arg2, BounceSolution arg3, String string, int i, Object object) {
         if ((i & 1) != 0) {
            arg2 = arg.ref;
         }

         if ((i & 2) != 0) {
            arg3 = arg.refAlt;
         }

         if ((i & 4) != 0) {
            string = arg.text;
         }

         return arg.compute(arg2, arg3, string);
      }

      @NotNull
      @Override
      public String toString() {
         return "Bounce(step=" + this.ref + ", solution=" + this.refAlt + ", movement=" + MovementId.formatTextAlt(this.text) + ")";
      }

      @Override
      public int hashCode() {
         int num = this.ref.hashCode();
         num = num * 31 + this.refAlt.hashCode();
         return num * 31 + MovementId.computeInt(this.text);
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else if (!(object instanceof TrajectoryDecision.Bounce bounce)) {
            return false;
         } else if (!Intrinsics.areEqual(this.ref, bounce.ref)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.refAlt, bounce.refAlt) ? false : MovementId.matches(this.text, bounce.text);
         }
      }

      public Bounce(Stance arg, BounceSolution arg2, String string, DefaultConstructorMarker defaultConstructorMarker) {
         this(arg, arg2, string);
      }
   }

   final class Climb implements TrajectoryDecision {
      @NotNull
      public final Stance ref;
      public final boolean flag;
      public final boolean flagAlt;
      public final boolean flagNext;
      @Nullable
      public final Double doubleVal;
      @NotNull
      public final String text;

      public Climb(Stance arg, boolean bl, boolean bl2, boolean bl3, Double double_, String string) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(string, "");
         this.ref = arg;
         this.flag = bl;
         this.flagAlt = bl2;
         this.flagNext = bl3;
         this.doubleVal = double_;
         this.text = string;
      }

      public Climb(Stance arg, boolean bl, boolean bl2, boolean bl3, Double double_, String string, int i, DefaultConstructorMarker defaultConstructorMarker) {
         this(arg, bl, bl2, bl3, double_, ((i & 32) != 0 ? MovementId.REF.getTextNext() : string), null);
      }

      @NotNull
      @Override
      public Stance getAlt() {
         return this.ref;
      }

      public final boolean checkSub() {
         return this.flag;
      }

      public final boolean checkCore() {
         return this.flagAlt;
      }

      public final boolean checkAux() {
         return this.flagNext;
      }

      @Nullable
      public final Double getDoubleAlt() {
         return this.doubleVal;
      }

      @NotNull
      @Override
      public String getTextAlt() {
         return this.text;
      }

      @NotNull
      public final Stance get() {
         return this.ref;
      }

      public final boolean checkExtra() {
         return this.flag;
      }

      public final boolean check() {
         return this.flagAlt;
      }

      public final boolean checkAlt() {
         return this.flagNext;
      }

      @Nullable
      public final Double getDouble() {
         return this.doubleVal;
      }

      @NotNull
      public final String getText() {
         return this.text;
      }

      @NotNull
      public final TrajectoryDecision.Climb compute(@NotNull Stance arg, boolean bl, boolean bl2, boolean bl3, @Nullable Double double_, @NotNull String string) {
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(string, "");
         return new TrajectoryDecision.Climb(arg, bl, bl2, bl3, double_, string, null);
      }

      public static TrajectoryDecision.Climb compute(
         TrajectoryDecision.Climb arg, Stance arg2, boolean bl, boolean bl2, boolean bl3, Double double_, String string, int i, Object object
      ) {
         if ((i & 1) != 0) {
            arg2 = arg.ref;
         }

         if ((i & 2) != 0) {
            bl = arg.flag;
         }

         if ((i & 4) != 0) {
            bl2 = arg.flagAlt;
         }

         if ((i & 8) != 0) {
            bl3 = arg.flagNext;
         }

         if ((i & 16) != 0) {
            double_ = arg.doubleVal;
         }

         if ((i & 32) != 0) {
            string = arg.text;
         }

         return arg.compute(arg2, bl, bl2, bl3, double_, string);
      }

      @NotNull
      @Override
      public String toString() {
         return "Climb(step="
            + this.ref
            + ", holdForward="
            + this.flag
            + ", holdWhileClimbing="
            + this.flagAlt
            + ", climbWithJump="
            + this.flagNext
            + ", yaw="
            + this.doubleVal
            + ", movement="
            + MovementId.formatTextAlt(this.text)
            + ")";
      }

      @Override
      public int hashCode() {
         int num = this.ref.hashCode();
         num = num * 31 + Boolean.hashCode(this.flag);
         num = num * 31 + Boolean.hashCode(this.flagAlt);
         num = num * 31 + Boolean.hashCode(this.flagNext);
         num = num * 31 + (this.doubleVal == null ? 0 : this.doubleVal.hashCode());
         return num * 31 + MovementId.computeInt(this.text);
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else if (!(object instanceof TrajectoryDecision.Climb climb)) {
            return false;
         } else if (!Intrinsics.areEqual(this.ref, climb.ref)) {
            return false;
         } else if (this.flag != climb.flag) {
            return false;
         } else if (this.flagAlt != climb.flagAlt) {
            return false;
         } else if (this.flagNext != climb.flagNext) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.doubleVal, climb.doubleVal) ? false : MovementId.matches(this.text, climb.text);
         }
      }

      public Climb(Stance arg, boolean bl, boolean bl2, boolean bl3, Double double_, String string, DefaultConstructorMarker defaultConstructorMarker) {
         this(arg, bl, bl2, bl3, double_, string);
      }
   }

   final class Dive implements TrajectoryDecision {
      @NotNull
      public final Stance ref;
      @NotNull
      public final String text;
      public final boolean flag;
      public final boolean flagAlt;
      public final boolean flagNext;
      @NotNull
      public final Stance refAlt;
      public final int count;

      public Dive(Stance arg, String string, boolean bl, boolean bl2, boolean bl3, Stance arg2, int i) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(string, "");
         Intrinsics.checkNotNullParameter(arg2, "");
         this.ref = arg;
         this.text = string;
         this.flag = bl;
         this.flagAlt = bl2;
         this.flagNext = bl3;
         this.refAlt = arg2;
         this.count = i;
      }

      public Dive(Stance arg, String string, boolean bl, boolean bl2, boolean bl3, Stance arg2, int i, int j, DefaultConstructorMarker defaultConstructorMarker) {
         this(arg, ((j & 2) != 0 ? MovementId.REF.getTextAlt() : string), ((j & 4) != 0 ? false : bl), ((j & 8) != 0 ? false : bl2), ((j & 16) != 0 ? false : bl3), ((j & 32) != 0 ? arg : arg2), ((j & 64) != 0 ? 1 : i), null);
      }

      @NotNull
      @Override
      public Stance getAlt() {
         return this.ref;
      }

      @NotNull
      @Override
      public String getTextAlt() {
         return this.text;
      }

      public final boolean check() {
         return this.flag;
      }

      public final boolean checkCore() {
         return this.flagAlt;
      }

      public final boolean checkSub() {
         return this.flagNext;
      }

      @NotNull
      public final Stance getNext() {
         return this.refAlt;
      }

      public final int getIntAlt() {
         return this.count;
      }

      @NotNull
      public final Stance get() {
         return this.ref;
      }

      @NotNull
      public final String getText() {
         return this.text;
      }

      public final boolean checkAlt() {
         return this.flag;
      }

      public final boolean checkExtra() {
         return this.flagAlt;
      }

      public final boolean checkAux() {
         return this.flagNext;
      }

      @NotNull
      public final Stance getMain() {
         return this.refAlt;
      }

      public final int getInt() {
         return this.count;
      }

      @NotNull
      public final TrajectoryDecision.Dive compute(
         @NotNull Stance arg, @NotNull String string, boolean bl, boolean bl2, boolean bl3, @NotNull Stance arg2, int i
      ) {
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(string, "");
         Intrinsics.checkNotNullParameter(arg2, "");
         return new TrajectoryDecision.Dive(arg, string, bl, bl2, bl3, arg2, i, null);
      }

      public static TrajectoryDecision.Dive compute(
         TrajectoryDecision.Dive arg, Stance arg2, String string, boolean bl, boolean bl2, boolean bl3, Stance arg3, int i, int j, Object object
      ) {
         if ((j & 1) != 0) {
            arg2 = arg.ref;
         }

         if ((j & 2) != 0) {
            string = arg.text;
         }

         if ((j & 4) != 0) {
            bl = arg.flag;
         }

         if ((j & 8) != 0) {
            bl2 = arg.flagAlt;
         }

         if ((j & 16) != 0) {
            bl3 = arg.flagNext;
         }

         if ((j & 32) != 0) {
            arg3 = arg.refAlt;
         }

         if ((j & 64) != 0) {
            i = arg.count;
         }

         return arg.compute(arg2, string, bl, bl2, bl3, arg3, i);
      }

      @NotNull
      @Override
      public String toString() {
         return "Dive(step="
            + this.ref
            + ", movement="
            + MovementId.formatTextAlt(this.text)
            + ", breathe="
            + this.flag
            + ", detour="
            + this.flagAlt
            + ", surface="
            + this.flagNext
            + ", aim="
            + this.refAlt
            + ", reach="
            + this.count
            + ")";
      }

      @Override
      public int hashCode() {
         int num = this.ref.hashCode();
         num = num * 31 + MovementId.computeInt(this.text);
         num = num * 31 + Boolean.hashCode(this.flag);
         num = num * 31 + Boolean.hashCode(this.flagAlt);
         num = num * 31 + Boolean.hashCode(this.flagNext);
         num = num * 31 + this.refAlt.hashCode();
         return num * 31 + Integer.hashCode(this.count);
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else if (!(object instanceof TrajectoryDecision.Dive dive)) {
            return false;
         } else if (!Intrinsics.areEqual(this.ref, dive.ref)) {
            return false;
         } else if (!MovementId.matches(this.text, dive.text)) {
            return false;
         } else if (this.flag != dive.flag) {
            return false;
         } else if (this.flagAlt != dive.flagAlt) {
            return false;
         } else if (this.flagNext != dive.flagNext) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.refAlt, dive.refAlt) ? false : this.count == dive.count;
         }
      }

      public Dive(Stance arg, String string, boolean bl, boolean bl2, boolean bl3, Stance arg2, int i, DefaultConstructorMarker defaultConstructorMarker) {
         this(arg, string, bl, bl2, bl3, arg2, i);
      }
   }

   final class Drop implements TrajectoryDecision {
      @NotNull
      public final Stance ref;
      @NotNull
      public final LaunchSolution refAlt;
      public final boolean flag;
      @NotNull
      public final String text;

      public Drop(Stance arg, LaunchSolution arg2, boolean bl, String string) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(arg2, "");
         Intrinsics.checkNotNullParameter(string, "");
         this.ref = arg;
         this.refAlt = arg2;
         this.flag = bl;
         this.text = string;
      }

      public Drop(Stance arg, LaunchSolution arg2, boolean bl, String string, int i, DefaultConstructorMarker defaultConstructorMarker) {
         this(arg, arg2, ((i & 4) != 0 ? false : bl), ((i & 8) != 0 ? MovementId.REF.getText_14() : string), null);
      }

      @NotNull
      @Override
      public Stance getAlt() {
         return this.ref;
      }

      @NotNull
      public final LaunchSolution getNext() {
         return this.refAlt;
      }

      public final boolean checkAlt() {
         return this.flag;
      }

      @NotNull
      @Override
      public String getTextAlt() {
         return this.text;
      }

      @Override
      public boolean checkMain() {
         return true;
      }

      @NotNull
      public final Stance getMain() {
         return this.ref;
      }

      @NotNull
      public final LaunchSolution get() {
         return this.refAlt;
      }

      public final boolean check() {
         return this.flag;
      }

      @NotNull
      public final String getText() {
         return this.text;
      }

      @NotNull
      public final TrajectoryDecision.Drop compute(@NotNull Stance arg, @NotNull LaunchSolution arg2, boolean bl, @NotNull String string) {
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(arg2, "");
         Intrinsics.checkNotNullParameter(string, "");
         return new TrajectoryDecision.Drop(arg, arg2, bl, string, null);
      }

      public static TrajectoryDecision.Drop compute(
         TrajectoryDecision.Drop arg, Stance arg2, LaunchSolution arg3, boolean bl, String string, int i, Object object
      ) {
         if ((i & 1) != 0) {
            arg2 = arg.ref;
         }

         if ((i & 2) != 0) {
            arg3 = arg.refAlt;
         }

         if ((i & 4) != 0) {
            bl = arg.flag;
         }

         if ((i & 8) != 0) {
            string = arg.text;
         }

         return arg.compute(arg2, arg3, bl, string);
      }

      @NotNull
      @Override
      public String toString() {
         return "Drop(step=" + this.ref + ", solution=" + this.refAlt + ", climbOut=" + this.flag + ", movement=" + MovementId.formatTextAlt(this.text) + ")";
      }

      @Override
      public int hashCode() {
         int num = this.ref.hashCode();
         num = num * 31 + this.refAlt.hashCode();
         num = num * 31 + Boolean.hashCode(this.flag);
         return num * 31 + MovementId.computeInt(this.text);
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else if (!(object instanceof TrajectoryDecision.Drop drop)) {
            return false;
         } else if (!Intrinsics.areEqual(this.ref, drop.ref)) {
            return false;
         } else if (!Intrinsics.areEqual(this.refAlt, drop.refAlt)) {
            return false;
         } else {
            return this.flag != drop.flag ? false : MovementId.matches(this.text, drop.text);
         }
      }

      public Drop(Stance arg, LaunchSolution arg2, boolean bl, String string, DefaultConstructorMarker defaultConstructorMarker) {
         this(arg, arg2, bl, string);
      }
   }

   final class Fall implements TrajectoryDecision {
      @NotNull
      public final Stance ref;
      @NotNull
      public final LaunchSolution refAlt;
      public final boolean flag;
      public final double value;
      public final int count;
      @NotNull
      public final String text;
      public final boolean flagAlt;

      public Fall(Stance arg, LaunchSolution arg2, boolean bl, double d, int i, String string, boolean bl2) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(arg2, "");
         Intrinsics.checkNotNullParameter(string, "");
         this.ref = arg;
         this.refAlt = arg2;
         this.flag = bl;
         this.value = d;
         this.count = i;
         this.text = string;
         this.flagAlt = bl2;
      }

      public Fall(
         Stance arg, LaunchSolution arg2, boolean bl, double d, int i, String string, boolean bl2, int j, DefaultConstructorMarker defaultConstructorMarker
      ) {
         this(arg, arg2, bl, d, i, ((j & 32) != 0 ? MovementId.REF.getTextSub() : string), ((j & 64) != 0 ? false : bl2), null);
      }

      @NotNull
      @Override
      public Stance getAlt() {
         return this.ref;
      }

      @NotNull
      public final LaunchSolution getNext() {
         return this.refAlt;
      }

      public final boolean check() {
         return this.flag;
      }

      public final double getDouble() {
         return this.value;
      }

      public final int getIntAlt() {
         return this.count;
      }

      @NotNull
      @Override
      public String getTextAlt() {
         return this.text;
      }

      public final boolean checkAlt() {
         return this.flagAlt;
      }

      @Override
      public boolean checkMain() {
         return true;
      }

      @NotNull
      public final Stance get() {
         return this.ref;
      }

      @NotNull
      public final LaunchSolution getMain() {
         return this.refAlt;
      }

      public final boolean checkExtra() {
         return this.flag;
      }

      public final double getDoubleAlt() {
         return this.value;
      }

      public final int getInt() {
         return this.count;
      }

      @NotNull
      public final String getText() {
         return this.text;
      }

      public final boolean checkSub() {
         return this.flagAlt;
      }

      @NotNull
      public final TrajectoryDecision.Fall compute(
         @NotNull Stance arg, @NotNull LaunchSolution arg2, boolean bl, double d, int i, @NotNull String string, boolean bl2
      ) {
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(arg2, "");
         Intrinsics.checkNotNullParameter(string, "");
         return new TrajectoryDecision.Fall(arg, arg2, bl, d, i, string, bl2, null);
      }

      public static TrajectoryDecision.Fall compute(
         TrajectoryDecision.Fall arg, Stance arg2, LaunchSolution arg3, boolean bl, double d, int i, String string, boolean bl2, int j, Object object
      ) {
         if ((j & 1) != 0) {
            arg2 = arg.ref;
         }

         if ((j & 2) != 0) {
            arg3 = arg.refAlt;
         }

         if ((j & 4) != 0) {
            bl = arg.flag;
         }

         if ((j & 8) != 0) {
            d = arg.value;
         }

         if ((j & 16) != 0) {
            i = arg.count;
         }

         if ((j & 32) != 0) {
            string = arg.text;
         }

         if ((j & 64) != 0) {
            bl2 = arg.flagAlt;
         }

         return arg.compute(arg2, arg3, bl, d, i, string, bl2);
      }

      @NotNull
      @Override
      public String toString() {
         return "Fall(step="
            + this.ref
            + ", solution="
            + this.refAlt
            + ", water="
            + this.flag
            + ", plunge="
            + this.value
            + ", plungeTicks="
            + this.count
            + ", movement="
            + MovementId.formatTextAlt(this.text)
            + ", swimOn="
            + this.flagAlt
            + ")";
      }

      @Override
      public int hashCode() {
         int num = this.ref.hashCode();
         num = num * 31 + this.refAlt.hashCode();
         num = num * 31 + Boolean.hashCode(this.flag);
         num = num * 31 + Double.hashCode(this.value);
         num = num * 31 + Integer.hashCode(this.count);
         num = num * 31 + MovementId.computeInt(this.text);
         return num * 31 + Boolean.hashCode(this.flagAlt);
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else if (!(object instanceof TrajectoryDecision.Fall fall)) {
            return false;
         } else if (!Intrinsics.areEqual(this.ref, fall.ref)) {
            return false;
         } else if (!Intrinsics.areEqual(this.refAlt, fall.refAlt)) {
            return false;
         } else if (this.flag != fall.flag) {
            return false;
         } else if (Double.compare(this.value, fall.value) != 0) {
            return false;
         } else if (this.count != fall.count) {
            return false;
         } else {
            return !MovementId.matches(this.text, fall.text) ? false : this.flagAlt == fall.flagAlt;
         }
      }

      public Fall(Stance arg, LaunchSolution arg2, boolean bl, double d, int i, String string, boolean bl2, DefaultConstructorMarker defaultConstructorMarker) {
         this(arg, arg2, bl, d, i, string, bl2);
      }
   }

   final class Heading implements TrajectoryDecision {
      public final boolean flag;
      @NotNull
      public final Stance ref;
      public final double value;
      @Nullable
      public final Integer integer;
      @NotNull
      public final MovementKeys refAlt;
      @NotNull
      public final MovementKeys refNext;
      @NotNull
      public final String text;
      public final double valueAlt;
      public final double valueNext;
      public final boolean flagAlt;

      public Heading(boolean bl, Stance arg, double d, Integer integer, MovementKeys arg2, MovementKeys arg3, String string, double e, double f, boolean bl2) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(arg2, "");
         Intrinsics.checkNotNullParameter(arg3, "");
         Intrinsics.checkNotNullParameter(string, "");
         this.flag = bl;
         this.ref = arg;
         this.value = d;
         this.integer = integer;
         this.refAlt = arg2;
         this.refNext = arg3;
         this.text = string;
         this.valueAlt = e;
         this.valueNext = f;
         this.flagAlt = bl2;
      }

      public Heading(
         boolean bl,
         Stance arg,
         double d,
         Integer integer,
         MovementKeys arg2,
         MovementKeys arg3,
         String string,
         double e,
         double f,
         boolean bl2,
         int i,
         DefaultConstructorMarker defaultConstructorMarker
      ) {
         this(bl, arg, d, integer, ((i & 16) != 0 ? MovementKeys.REF.getMain() : arg2), ((i & 32) != 0 ? arg2 : arg3), ((i & 64) != 0 ? MovementId.REF.getTextEx() : string), ((i & 128) != 0 ? Double.POSITIVE_INFINITY : e), ((i & 256) != 0 ? 0.0 : f), ((i & 512) != 0 ? false : bl2), null);
      }

      public final boolean checkSub() {
         return this.flag;
      }

      @NotNull
      @Override
      public Stance getAlt() {
         return this.ref;
      }

      public final double getDoubleAlt() {
         return this.value;
      }

      @Nullable
      @Override
      public Integer getInteger() {
         return this.integer;
      }

      @NotNull
      public final MovementKeys getNext() {
         return this.refAlt;
      }

      @NotNull
      public final MovementKeys getMain() {
         return this.refNext;
      }

      @NotNull
      @Override
      public String getTextAlt() {
         return this.text;
      }

      public final double getDoubleNext() {
         return this.valueAlt;
      }

      public final double getDoubleMain() {
         return this.valueNext;
      }

      public final boolean checkExtra() {
         return this.flagAlt;
      }

      public final boolean check() {
         return this.flag;
      }

      @NotNull
      public final Stance get() {
         return this.ref;
      }

      public final double getDouble() {
         return this.value;
      }

      @Nullable
      public final Integer getIntegerAlt() {
         return this.integer;
      }

      @NotNull
      public final MovementKeys getSub() {
         return this.refAlt;
      }

      @NotNull
      public final MovementKeys getExtra() {
         return this.refNext;
      }

      @NotNull
      public final String getText() {
         return this.text;
      }

      public final double getDoubleExtra() {
         return this.valueAlt;
      }

      public final double getDoubleSub() {
         return this.valueNext;
      }

      public final boolean checkAlt() {
         return this.flagAlt;
      }

      @NotNull
      public final TrajectoryDecision.Heading compute(
         boolean bl,
         @NotNull Stance arg,
         double d,
         @Nullable Integer integer,
         @NotNull MovementKeys arg2,
         @NotNull MovementKeys arg3,
         @NotNull String string,
         double e,
         double f,
         boolean bl2
      ) {
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(arg2, "");
         Intrinsics.checkNotNullParameter(arg3, "");
         Intrinsics.checkNotNullParameter(string, "");
         return new TrajectoryDecision.Heading(bl, arg, d, integer, arg2, arg3, string, e, f, bl2, null);
      }

      public static TrajectoryDecision.Heading compute(
         TrajectoryDecision.Heading arg,
         boolean bl,
         Stance arg2,
         double d,
         Integer integer,
         MovementKeys arg3,
         MovementKeys arg4,
         String string,
         double e,
         double f,
         boolean bl2,
         int i,
         Object object
      ) {
         if ((i & 1) != 0) {
            bl = arg.flag;
         }

         if ((i & 2) != 0) {
            arg2 = arg.ref;
         }

         if ((i & 4) != 0) {
            d = arg.value;
         }

         if ((i & 8) != 0) {
            integer = arg.integer;
         }

         if ((i & 16) != 0) {
            arg3 = arg.refAlt;
         }

         if ((i & 32) != 0) {
            arg4 = arg.refNext;
         }

         if ((i & 64) != 0) {
            string = arg.text;
         }

         if ((i & 128) != 0) {
            e = arg.valueAlt;
         }

         if ((i & 256) != 0) {
            f = arg.valueNext;
         }

         if ((i & 512) != 0) {
            bl2 = arg.flagAlt;
         }

         return arg.compute(bl, arg2, d, integer, arg3, arg4, string, e, f, bl2);
      }

      @NotNull
      @Override
      public String toString() {
         return "Heading(sprint="
            + this.flag
            + ", step="
            + this.ref
            + ", yaw="
            + this.value
            + ", delayFrames="
            + this.integer
            + ", keys="
            + this.refAlt
            + ", airborneKeys="
            + this.refNext
            + ", movement="
            + MovementId.formatTextAlt(this.text)
            + ", turnRate="
            + this.valueAlt
            + ", descent="
            + this.valueNext
            + ", pivot="
            + this.flagAlt
            + ")";
      }

      @Override
      public int hashCode() {
         int num = Boolean.hashCode(this.flag);
         num = num * 31 + this.ref.hashCode();
         num = num * 31 + Double.hashCode(this.value);
         num = num * 31 + (this.integer == null ? 0 : this.integer.hashCode());
         num = num * 31 + this.refAlt.hashCode();
         num = num * 31 + this.refNext.hashCode();
         num = num * 31 + MovementId.computeInt(this.text);
         num = num * 31 + Double.hashCode(this.valueAlt);
         num = num * 31 + Double.hashCode(this.valueNext);
         return num * 31 + Boolean.hashCode(this.flagAlt);
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else if (!(object instanceof TrajectoryDecision.Heading heading)) {
            return false;
         } else if (this.flag != heading.flag) {
            return false;
         } else if (!Intrinsics.areEqual(this.ref, heading.ref)) {
            return false;
         } else if (Double.compare(this.value, heading.value) != 0) {
            return false;
         } else if (!Intrinsics.areEqual(this.integer, heading.integer)) {
            return false;
         } else if (!Intrinsics.areEqual(this.refAlt, heading.refAlt)) {
            return false;
         } else if (!Intrinsics.areEqual(this.refNext, heading.refNext)) {
            return false;
         } else if (!MovementId.matches(this.text, heading.text)) {
            return false;
         } else if (Double.compare(this.valueAlt, heading.valueAlt) != 0) {
            return false;
         } else {
            return Double.compare(this.valueNext, heading.valueNext) != 0 ? false : this.flagAlt == heading.flagAlt;
         }
      }

      public Heading(
         boolean bl,
         Stance arg,
         double d,
         Integer integer,
         MovementKeys arg2,
         MovementKeys arg3,
         String string,
         double e,
         double f,
         boolean bl2,
         DefaultConstructorMarker defaultConstructorMarker
      ) {
         this(bl, arg, d, integer, arg2, arg3, string, e, f, bl2);
      }
   }

   final class HoneySlide implements TrajectoryDecision {
      @NotNull
      public final Stance ref;
      public final double value;
      public final double valueAlt;
      public final double valueNext;
      public final int count;
      @NotNull
      public final String text;

      public HoneySlide(Stance arg, double d, double e, double f, int i, String string) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(string, "");
         this.ref = arg;
         this.value = d;
         this.valueAlt = e;
         this.valueNext = f;
         this.count = i;
         this.text = string;
      }

      public HoneySlide(Stance arg, double d, double e, double f, int i, String string, int j, DefaultConstructorMarker defaultConstructorMarker) {
         this(arg, d, e, f, i, ((j & 32) != 0 ? MovementId.REF.getTextExt() : string), null);
      }

      @NotNull
      @Override
      public Stance getAlt() {
         return this.ref;
      }

      public final double getDoubleSub() {
         return this.value;
      }

      public final double getDoubleNext() {
         return this.valueAlt;
      }

      public final double getDouble() {
         return this.valueNext;
      }

      public final int getInt() {
         return this.count;
      }

      @NotNull
      @Override
      public String getTextAlt() {
         return this.text;
      }

      @Override
      public boolean checkMain() {
         return true;
      }

      @NotNull
      public final Stance get() {
         return this.ref;
      }

      public final double getDoubleExtra() {
         return this.value;
      }

      public final double getDoubleAlt() {
         return this.valueAlt;
      }

      public final double getDoubleMain() {
         return this.valueNext;
      }

      public final int getIntAlt() {
         return this.count;
      }

      @NotNull
      public final String getText() {
         return this.text;
      }

      @NotNull
      public final TrajectoryDecision.HoneySlide compute(@NotNull Stance arg, double d, double e, double f, int i, @NotNull String string) {
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(string, "");
         return new TrajectoryDecision.HoneySlide(arg, d, e, f, i, string, null);
      }

      public static TrajectoryDecision.HoneySlide compute(
         TrajectoryDecision.HoneySlide arg, Stance arg2, double d, double e, double f, int i, String string, int j, Object object
      ) {
         if ((j & 1) != 0) {
            arg2 = arg.ref;
         }

         if ((j & 2) != 0) {
            d = arg.value;
         }

         if ((j & 4) != 0) {
            e = arg.valueAlt;
         }

         if ((j & 8) != 0) {
            f = arg.valueNext;
         }

         if ((j & 16) != 0) {
            i = arg.count;
         }

         if ((j & 32) != 0) {
            string = arg.text;
         }

         return arg.compute(arg2, d, e, f, i, string);
      }

      @NotNull
      @Override
      public String toString() {
         return "HoneySlide(step="
            + this.ref
            + ", yaw="
            + this.value
            + ", jumpAlong="
            + this.valueAlt
            + ", strafe="
            + this.valueNext
            + ", strafeDelay="
            + this.count
            + ", movement="
            + MovementId.formatTextAlt(this.text)
            + ")";
      }

      @Override
      public int hashCode() {
         int num = this.ref.hashCode();
         num = num * 31 + Double.hashCode(this.value);
         num = num * 31 + Double.hashCode(this.valueAlt);
         num = num * 31 + Double.hashCode(this.valueNext);
         num = num * 31 + Integer.hashCode(this.count);
         return num * 31 + MovementId.computeInt(this.text);
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else if (!(object instanceof TrajectoryDecision.HoneySlide honeySlide)) {
            return false;
         } else if (!Intrinsics.areEqual(this.ref, honeySlide.ref)) {
            return false;
         } else if (Double.compare(this.value, honeySlide.value) != 0) {
            return false;
         } else if (Double.compare(this.valueAlt, honeySlide.valueAlt) != 0) {
            return false;
         } else if (Double.compare(this.valueNext, honeySlide.valueNext) != 0) {
            return false;
         } else {
            return this.count != honeySlide.count ? false : MovementId.matches(this.text, honeySlide.text);
         }
      }

      public HoneySlide(Stance arg, double d, double e, double f, int i, String string, DefaultConstructorMarker defaultConstructorMarker) {
         this(arg, d, e, f, i, string);
      }
   }

   final class Launch implements TrajectoryDecision {
      @NotNull
      public final Stance ref;
      public final int count;
      @NotNull
      public final LaunchSolution refAlt;
      @NotNull
      public final String text;

      public Launch(Stance arg, int i, LaunchSolution arg2, String string) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(arg2, "");
         Intrinsics.checkNotNullParameter(string, "");
         this.ref = arg;
         this.count = i;
         this.refAlt = arg2;
         this.text = string;
      }

      public Launch(Stance arg, int i, LaunchSolution arg2, String string, int j, DefaultConstructorMarker defaultConstructorMarker) {
         this(arg, i, arg2, ((j & 8) != 0 ? MovementId.REF.getText_10() : string), null);
      }

      @NotNull
      @Override
      public Stance getAlt() {
         return this.ref;
      }

      @NotNull
      @Override
      public Integer getInteger() {
         return this.count;
      }

      @NotNull
      public final LaunchSolution getNext() {
         return this.refAlt;
      }

      @NotNull
      @Override
      public String getTextAlt() {
         return this.text;
      }

      @NotNull
      public final Stance getMain() {
         return this.ref;
      }

      public final int getInt() {
         return this.count;
      }

      @NotNull
      public final LaunchSolution get() {
         return this.refAlt;
      }

      @NotNull
      public final String getText() {
         return this.text;
      }

      @NotNull
      public final TrajectoryDecision.Launch compute(@NotNull Stance arg, int i, @NotNull LaunchSolution arg2, @NotNull String string) {
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(arg2, "");
         Intrinsics.checkNotNullParameter(string, "");
         return new TrajectoryDecision.Launch(arg, i, arg2, string, null);
      }

      public static TrajectoryDecision.Launch compute(
         TrajectoryDecision.Launch arg, Stance arg2, int i, LaunchSolution arg3, String string, int j, Object object
      ) {
         if ((j & 1) != 0) {
            arg2 = arg.ref;
         }

         if ((j & 2) != 0) {
            i = arg.count;
         }

         if ((j & 4) != 0) {
            arg3 = arg.refAlt;
         }

         if ((j & 8) != 0) {
            string = arg.text;
         }

         return arg.compute(arg2, i, arg3, string);
      }

      @NotNull
      @Override
      public String toString() {
         return "Launch(step="
            + this.ref
            + ", delayFrames="
            + this.count
            + ", solution="
            + this.refAlt
            + ", movement="
            + MovementId.formatTextAlt(this.text)
            + ")";
      }

      @Override
      public int hashCode() {
         int num = this.ref.hashCode();
         num = num * 31 + Integer.hashCode(this.count);
         num = num * 31 + this.refAlt.hashCode();
         return num * 31 + MovementId.computeInt(this.text);
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else if (!(object instanceof TrajectoryDecision.Launch launch2)) {
            return false;
         } else if (!Intrinsics.areEqual(this.ref, launch2.ref)) {
            return false;
         } else if (this.count != launch2.count) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.refAlt, launch2.refAlt) ? false : MovementId.matches(this.text, launch2.text);
         }
      }

      public Launch(Stance arg, int i, LaunchSolution arg2, String string, DefaultConstructorMarker defaultConstructorMarker) {
         this(arg, i, arg2, string);
      }
   }

   final class Neo implements TrajectoryDecision {
      @NotNull
      public final Stance ref;
      public final int count;
      public final int countAlt;
      public final int countNext;
      public final int countMain;
      @NotNull
      public final NeoTerrain refAlt;
      public final double value;
      public final double valueAlt;
      @NotNull
      public final String text;

      public Neo(Stance arg, int i, int j, int k, int l, NeoTerrain arg2, double d, double e, String string) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(arg2, "");
         Intrinsics.checkNotNullParameter(string, "");
         this.ref = arg;
         this.count = i;
         this.countAlt = j;
         this.countNext = k;
         this.countMain = l;
         this.refAlt = arg2;
         this.value = d;
         this.valueAlt = e;
         this.text = string;
      }

      public Neo(
         Stance arg, int i, int j, int k, int l, NeoTerrain arg2, double d, double e, String string, int m, DefaultConstructorMarker defaultConstructorMarker
      ) {
         this(arg, i, j, k, l, arg2, d, e, ((m & 256) != 0 ? MovementId.REF.getText_13() : string), null);
      }

      @NotNull
      @Override
      public Stance getAlt() {
         return this.ref;
      }

      public final int getIntMain() {
         return this.count;
      }

      public final int getIntAlt() {
         return this.countAlt;
      }

      public final int getIntExtra() {
         return this.countNext;
      }

      public final int getIntSub() {
         return this.countMain;
      }

      @NotNull
      public final NeoTerrain getMain() {
         return this.refAlt;
      }

      public final double getDoubleMain() {
         return this.value;
      }

      public final double getDouble() {
         return this.valueAlt;
      }

      @NotNull
      @Override
      public String getTextAlt() {
         return this.text;
      }

      @Override
      public boolean checkMain() {
         return true;
      }

      @NotNull
      public final Stance get() {
         return this.ref;
      }

      public final int getIntNext() {
         return this.count;
      }

      public final int getIntAux() {
         return this.countAlt;
      }

      public final int getInt() {
         return this.countNext;
      }

      public final int getIntCore() {
         return this.countMain;
      }

      @NotNull
      public final NeoTerrain getNext() {
         return this.refAlt;
      }

      public final double getDoubleNext() {
         return this.value;
      }

      public final double getDoubleAlt() {
         return this.valueAlt;
      }

      @NotNull
      public final String getText() {
         return this.text;
      }

      @NotNull
      public final TrajectoryDecision.Neo compute(
         @NotNull Stance arg, int i, int j, int k, int l, @NotNull NeoTerrain arg2, double d, double e, @NotNull String string
      ) {
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(arg2, "");
         Intrinsics.checkNotNullParameter(string, "");
         return new TrajectoryDecision.Neo(arg, i, j, k, l, arg2, d, e, string, null);
      }

      public static TrajectoryDecision.Neo compute(
         TrajectoryDecision.Neo arg, Stance arg2, int i, int j, int k, int l, NeoTerrain arg3, double d, double e, String string, int m, Object object
      ) {
         if ((m & 1) != 0) {
            arg2 = arg.ref;
         }

         if ((m & 2) != 0) {
            i = arg.count;
         }

         if ((m & 4) != 0) {
            j = arg.countAlt;
         }

         if ((m & 8) != 0) {
            k = arg.countNext;
         }

         if ((m & 16) != 0) {
            l = arg.countMain;
         }

         if ((m & 32) != 0) {
            arg3 = arg.refAlt;
         }

         if ((m & 64) != 0) {
            d = arg.value;
         }

         if ((m & 128) != 0) {
            e = arg.valueAlt;
         }

         if ((m & 256) != 0) {
            string = arg.text;
         }

         return arg.compute(arg2, i, j, k, l, arg3, d, e, string);
      }

      @NotNull
      @Override
      public String toString() {
         return "Neo(step="
            + this.ref
            + ", forwardX="
            + this.count
            + ", forwardZ="
            + this.countAlt
            + ", sideX="
            + this.countNext
            + ", sideZ="
            + this.countMain
            + ", terrain="
            + this.refAlt
            + ", groundHeading="
            + this.value
            + ", margin="
            + this.valueAlt
            + ", movement="
            + MovementId.formatTextAlt(this.text)
            + ")";
      }

      @Override
      public int hashCode() {
         int num = this.ref.hashCode();
         num = num * 31 + Integer.hashCode(this.count);
         num = num * 31 + Integer.hashCode(this.countAlt);
         num = num * 31 + Integer.hashCode(this.countNext);
         num = num * 31 + Integer.hashCode(this.countMain);
         num = num * 31 + this.refAlt.hashCode();
         num = num * 31 + Double.hashCode(this.value);
         num = num * 31 + Double.hashCode(this.valueAlt);
         return num * 31 + MovementId.computeInt(this.text);
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else if (!(object instanceof TrajectoryDecision.Neo neo2)) {
            return false;
         } else if (!Intrinsics.areEqual(this.ref, neo2.ref)) {
            return false;
         } else if (this.count != neo2.count) {
            return false;
         } else if (this.countAlt != neo2.countAlt) {
            return false;
         } else if (this.countNext != neo2.countNext) {
            return false;
         } else if (this.countMain != neo2.countMain) {
            return false;
         } else if (!Intrinsics.areEqual(this.refAlt, neo2.refAlt)) {
            return false;
         } else if (Double.compare(this.value, neo2.value) != 0) {
            return false;
         } else {
            return Double.compare(this.valueAlt, neo2.valueAlt) != 0 ? false : MovementId.matches(this.text, neo2.text);
         }
      }

      public Neo(Stance arg, int i, int j, int k, int l, NeoTerrain arg2, double d, double e, String string, DefaultConstructorMarker defaultConstructorMarker) {
         this(arg, i, j, k, l, arg2, d, e, string);
      }
   }

   final class Part {
      @Deprecated
      @Nullable
      public static Integer computeInteger(@NotNull TrajectoryDecision arg) {
         return arg.getInteger();
      }

      @Deprecated
      public static boolean matches(@NotNull TrajectoryDecision arg) {
         return arg.checkNext();
      }

      @Deprecated
      public static boolean matchesAlt(@NotNull TrajectoryDecision arg) {
         return arg.checkMain();
      }
   }

   final class RunUpLaunch implements TrajectoryDecision {
      @NotNull
      public final Stance ref;
      @NotNull
      public final LaunchSolution refAlt;
      public final double value;
      @Nullable
      public final Double doubleVal;
      public final int count;
      @Nullable
      public final Double doubleValAlt;
      @NotNull
      public final String text;

      public RunUpLaunch(Stance arg, LaunchSolution arg2, double d, Double double_, int i, Double double2, String string) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(arg2, "");
         Intrinsics.checkNotNullParameter(string, "");
         this.ref = arg;
         this.refAlt = arg2;
         this.value = d;
         this.doubleVal = double_;
         this.count = i;
         this.doubleValAlt = double2;
         this.text = string;
      }

      public RunUpLaunch(
         Stance arg,
         LaunchSolution arg2,
         double d,
         Double double_,
         int i,
         Double double2,
         String string,
         int j,
         DefaultConstructorMarker defaultConstructorMarker
      ) {
         this(arg, arg2, d, double_, ((j & 16) != 0 ? 0 : i), ((j & 32) != 0 ? null : double2), ((j & 64) != 0 ? MovementId.REF.getText_10() : string), null);
      }

      @NotNull
      @Override
      public Stance getAlt() {
         return this.ref;
      }

      @NotNull
      public final LaunchSolution getNext() {
         return this.refAlt;
      }

      public final double getDoubleAlt() {
         return this.value;
      }

      @Nullable
      public final Double getDoubleMain() {
         return this.doubleVal;
      }

      public final int getInt() {
         return this.count;
      }

      @Nullable
      public final Double getDoubleExtra() {
         return this.doubleValAlt;
      }

      @NotNull
      @Override
      public String getTextAlt() {
         return this.text;
      }

      @NotNull
      public final Stance getMain() {
         return this.ref;
      }

      @NotNull
      public final LaunchSolution get() {
         return this.refAlt;
      }

      public final double getDoubleNext() {
         return this.value;
      }

      @Nullable
      public final Double getDoubleSub() {
         return this.doubleVal;
      }

      public final int getIntAlt() {
         return this.count;
      }

      @Nullable
      public final Double getDouble() {
         return this.doubleValAlt;
      }

      @NotNull
      public final String getText() {
         return this.text;
      }

      @NotNull
      public final TrajectoryDecision.RunUpLaunch compute(
         @NotNull Stance arg, @NotNull LaunchSolution arg2, double d, @Nullable Double double_, int i, @Nullable Double double2, @NotNull String string
      ) {
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(arg2, "");
         Intrinsics.checkNotNullParameter(string, "");
         return new TrajectoryDecision.RunUpLaunch(arg, arg2, d, double_, i, double2, string, null);
      }

      public static TrajectoryDecision.RunUpLaunch compute(
         TrajectoryDecision.RunUpLaunch arg,
         Stance arg2,
         LaunchSolution arg3,
         double d,
         Double double_,
         int i,
         Double double2,
         String string,
         int j,
         Object object
      ) {
         if ((j & 1) != 0) {
            arg2 = arg.ref;
         }

         if ((j & 2) != 0) {
            arg3 = arg.refAlt;
         }

         if ((j & 4) != 0) {
            d = arg.value;
         }

         if ((j & 8) != 0) {
            double_ = arg.doubleVal;
         }

         if ((j & 16) != 0) {
            i = arg.count;
         }

         if ((j & 32) != 0) {
            double2 = arg.doubleValAlt;
         }

         if ((j & 64) != 0) {
            string = arg.text;
         }

         return arg.compute(arg2, arg3, d, double_, i, double2, string);
      }

      @NotNull
      @Override
      public String toString() {
         return "RunUpLaunch(step="
            + this.ref
            + ", solution="
            + this.refAlt
            + ", retreatAlong="
            + this.value
            + ", hopAlong="
            + this.doubleVal
            + ", hopHoldDelay="
            + this.count
            + ", edgeAlong="
            + this.doubleValAlt
            + ", movement="
            + MovementId.formatTextAlt(this.text)
            + ")";
      }

      @Override
      public int hashCode() {
         int num = this.ref.hashCode();
         num = num * 31 + this.refAlt.hashCode();
         num = num * 31 + Double.hashCode(this.value);
         num = num * 31 + (this.doubleVal == null ? 0 : this.doubleVal.hashCode());
         num = num * 31 + Integer.hashCode(this.count);
         num = num * 31 + (this.doubleValAlt == null ? 0 : this.doubleValAlt.hashCode());
         return num * 31 + MovementId.computeInt(this.text);
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else if (!(object instanceof TrajectoryDecision.RunUpLaunch runUpLaunch)) {
            return false;
         } else if (!Intrinsics.areEqual(this.ref, runUpLaunch.ref)) {
            return false;
         } else if (!Intrinsics.areEqual(this.refAlt, runUpLaunch.refAlt)) {
            return false;
         } else if (Double.compare(this.value, runUpLaunch.value) != 0) {
            return false;
         } else if (!Intrinsics.areEqual(this.doubleVal, runUpLaunch.doubleVal)) {
            return false;
         } else if (this.count != runUpLaunch.count) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.doubleValAlt, runUpLaunch.doubleValAlt) ? false : MovementId.matches(this.text, runUpLaunch.text);
         }
      }

      public RunUpLaunch(
         Stance arg, LaunchSolution arg2, double d, Double double_, int i, Double double2, String string, DefaultConstructorMarker defaultConstructorMarker
      ) {
         this(arg, arg2, d, double_, i, double2, string);
      }
   }

   final class Swim implements TrajectoryDecision {
      @NotNull
      public final Stance ref;
      public final boolean flag;
      @NotNull
      public final String text;
      @Nullable
      public final Double doubleVal;
      public final boolean flagAlt;

      public Swim(Stance arg, boolean bl, String string, Double double_, boolean bl2) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(string, "");
         this.ref = arg;
         this.flag = bl;
         this.text = string;
         this.doubleVal = double_;
         this.flagAlt = bl2;
      }

      public Swim(Stance arg, boolean bl, String string, Double double_, boolean bl2, int i, DefaultConstructorMarker defaultConstructorMarker) {
         this(arg, bl, ((i & 4) != 0 ? MovementId.REF.getTextExtra() : string), ((i & 8) != 0 ? null : double_), ((i & 16) != 0 ? false : bl2), null);
      }

      @NotNull
      @Override
      public Stance getAlt() {
         return this.ref;
      }

      public final boolean check() {
         return this.flag;
      }

      @NotNull
      @Override
      public String getTextAlt() {
         return this.text;
      }

      @Nullable
      public final Double getDouble() {
         return this.doubleVal;
      }

      public final boolean checkSub() {
         return this.flagAlt;
      }

      @NotNull
      public final Stance get() {
         return this.ref;
      }

      public final boolean checkAlt() {
         return this.flag;
      }

      @NotNull
      public final String getText() {
         return this.text;
      }

      @Nullable
      public final Double getDoubleAlt() {
         return this.doubleVal;
      }

      public final boolean checkExtra() {
         return this.flagAlt;
      }

      @NotNull
      public final TrajectoryDecision.Swim compute(@NotNull Stance arg, boolean bl, @NotNull String string, @Nullable Double double_, boolean bl2) {
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(string, "");
         return new TrajectoryDecision.Swim(arg, bl, string, double_, bl2, null);
      }

      public static TrajectoryDecision.Swim compute(
         TrajectoryDecision.Swim arg, Stance arg2, boolean bl, String string, Double double_, boolean bl2, int i, Object object
      ) {
         if ((i & 1) != 0) {
            arg2 = arg.ref;
         }

         if ((i & 2) != 0) {
            bl = arg.flag;
         }

         if ((i & 4) != 0) {
            string = arg.text;
         }

         if ((i & 8) != 0) {
            double_ = arg.doubleVal;
         }

         if ((i & 16) != 0) {
            bl2 = arg.flagAlt;
         }

         return arg.compute(arg2, bl, string, double_, bl2);
      }

      @NotNull
      @Override
      public String toString() {
         return "Swim(step="
            + this.ref
            + ", sprint="
            + this.flag
            + ", movement="
            + MovementId.formatTextAlt(this.text)
            + ", yaw="
            + this.doubleVal
            + ", stroke="
            + this.flagAlt
            + ")";
      }

      @Override
      public int hashCode() {
         int num = this.ref.hashCode();
         num = num * 31 + Boolean.hashCode(this.flag);
         num = num * 31 + MovementId.computeInt(this.text);
         num = num * 31 + (this.doubleVal == null ? 0 : this.doubleVal.hashCode());
         return num * 31 + Boolean.hashCode(this.flagAlt);
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else if (!(object instanceof TrajectoryDecision.Swim swim)) {
            return false;
         } else if (!Intrinsics.areEqual(this.ref, swim.ref)) {
            return false;
         } else if (this.flag != swim.flag) {
            return false;
         } else if (!MovementId.matches(this.text, swim.text)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.doubleVal, swim.doubleVal) ? false : this.flagAlt == swim.flagAlt;
         }
      }

      public Swim(Stance arg, boolean bl, String string, Double double_, boolean bl2, DefaultConstructorMarker defaultConstructorMarker) {
         this(arg, bl, string, double_, bl2);
      }
   }

   final class Walk implements TrajectoryDecision {
      public final boolean flag;
      @NotNull
      public final Stance ref;
      public final int count;
      public final boolean flagAlt;
      @NotNull
      public final String text;
      @Nullable
      public final Via refAlt;

      public Walk(boolean bl, Stance arg, int i, boolean bl2, String string, Via arg2) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(string, "");
         this.flag = bl;
         this.ref = arg;
         this.count = i;
         this.flagAlt = bl2;
         this.text = string;
         this.refAlt = arg2;
      }

      public Walk(boolean bl, Stance arg, int i, boolean bl2, String string, Via arg2, int j, DefaultConstructorMarker defaultConstructorMarker) {
         this(bl, arg, i, bl2, ((j & 16) != 0 ? MovementId.REF.getTextEx() : string), ((j & 32) != 0 ? null : arg2), null);
      }

      public final boolean checkExtra() {
         return this.flag;
      }

      @NotNull
      @Override
      public Stance getAlt() {
         return this.ref;
      }

      public final int getIntAlt() {
         return this.count;
      }

      public final boolean check() {
         return this.flagAlt;
      }

      @NotNull
      @Override
      public String getTextAlt() {
         return this.text;
      }

      @Nullable
      public final Via getNext() {
         return this.refAlt;
      }

      @Override
      public boolean checkNext() {
         return true;
      }

      public final boolean checkAlt() {
         return this.flag;
      }

      @NotNull
      public final Stance getMain() {
         return this.ref;
      }

      public final int getInt() {
         return this.count;
      }

      public final boolean checkSub() {
         return this.flagAlt;
      }

      @NotNull
      public final String getText() {
         return this.text;
      }

      @Nullable
      public final Via get() {
         return this.refAlt;
      }

      @NotNull
      public final TrajectoryDecision.Walk compute(boolean bl, @NotNull Stance arg, int i, boolean bl2, @NotNull String string, @Nullable Via arg2) {
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(string, "");
         return new TrajectoryDecision.Walk(bl, arg, i, bl2, string, arg2, null);
      }

      public static TrajectoryDecision.Walk compute(
         TrajectoryDecision.Walk arg, boolean bl, Stance arg2, int i, boolean bl2, String string, Via arg3, int j, Object object
      ) {
         if ((j & 1) != 0) {
            bl = arg.flag;
         }

         if ((j & 2) != 0) {
            arg2 = arg.ref;
         }

         if ((j & 4) != 0) {
            i = arg.count;
         }

         if ((j & 8) != 0) {
            bl2 = arg.flagAlt;
         }

         if ((j & 16) != 0) {
            string = arg.text;
         }

         if ((j & 32) != 0) {
            arg3 = arg.refAlt;
         }

         return arg.compute(bl, arg2, i, bl2, string, arg3);
      }

      @NotNull
      @Override
      public String toString() {
         return "Walk(sprint="
            + this.flag
            + ", step="
            + this.ref
            + ", lookAheadNodes="
            + this.count
            + ", easeTurns="
            + this.flagAlt
            + ", movement="
            + MovementId.formatTextAlt(this.text)
            + ", via="
            + this.refAlt
            + ")";
      }

      @Override
      public int hashCode() {
         int num = Boolean.hashCode(this.flag);
         num = num * 31 + this.ref.hashCode();
         num = num * 31 + Integer.hashCode(this.count);
         num = num * 31 + Boolean.hashCode(this.flagAlt);
         num = num * 31 + MovementId.computeInt(this.text);
         return num * 31 + (this.refAlt == null ? 0 : this.refAlt.hashCode());
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else if (!(object instanceof TrajectoryDecision.Walk walk)) {
            return false;
         } else if (this.flag != walk.flag) {
            return false;
         } else if (!Intrinsics.areEqual(this.ref, walk.ref)) {
            return false;
         } else if (this.count != walk.count) {
            return false;
         } else if (this.flagAlt != walk.flagAlt) {
            return false;
         } else {
            return !MovementId.matches(this.text, walk.text) ? false : Intrinsics.areEqual(this.refAlt, walk.refAlt);
         }
      }

      public Walk(boolean bl, Stance arg, int i, boolean bl2, String string, Via arg2, DefaultConstructorMarker defaultConstructorMarker) {
         this(bl, arg, i, bl2, string, arg2);
      }
   }
}
