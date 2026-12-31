package kuro.neo.lambda.interaction.managers.interacting;

import kotlin.jvm.internal.Intrinsics;
import kuro.neo.lambda.context.AutomatedSafeContext;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.ActionResult.Success;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class InteractManager {
   @NotNull
   public static final InteractManager REF = new InteractManager();
   @Nullable
   public static Object obj;

   public final void applyAlt(@NotNull Object object) {
      Intrinsics.checkNotNullParameter(object, "");
      obj = object;
   }

   public final void apply(@NotNull Object object) {
      Intrinsics.checkNotNullParameter(object, "");
      if (obj == object) {
         obj = null;
      }
   }

   public final boolean matches(@NotNull Object object) {
      Intrinsics.checkNotNullParameter(object, "");
      return obj == object;
   }

   @NotNull
   public final InteractManager.Scheduled compute(
      @NotNull AutomatedSafeContext arg, @NotNull Object object, @NotNull BlockPos blockPos, @NotNull Direction direction, @NotNull Vec3d vec3d
   ) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(object, "");
      Intrinsics.checkNotNullParameter(blockPos, "");
      Intrinsics.checkNotNullParameter(direction, "");
      Intrinsics.checkNotNullParameter(vec3d, "");
      if (!this.matches(object)) {
         return new InteractManager.Scheduled.Refused("the interact lease is not held");
      }

      BlockHitResult blockHitResult = new BlockHitResult(vec3d, direction, blockPos, false);
      ActionResult actionResult = arg.getClientPlayerInteractionManager().interactBlock(arg.getClientPlayerEntity(), Hand.MAIN_HAND, blockHitResult);
      Intrinsics.checkNotNullExpressionValue(actionResult, "");
      ActionResult actionResult2 = actionResult;
      return actionResult2 instanceof Success
         ? InteractManager.Scheduled.Applied.REF
         : new InteractManager.Scheduled.Refused("the client refused the use of " + blockPos + ": " + actionResult2);
   }

   public sealed interface Scheduled permits InteractManager.Scheduled.Applied, InteractManager.Scheduled.Refused {
      final class Applied implements InteractManager.Scheduled {
         @NotNull
         public static final InteractManager.Scheduled.Applied REF = new InteractManager.Scheduled.Applied();

         @NotNull
         @Override
         public String toString() {
            return "Applied";
         }

         @Override
         public int hashCode() {
            return 1908424385;
         }

         @Override
         public boolean equals(@Nullable Object object) {
            return this == object ? true : object instanceof InteractManager.Scheduled.Applied;
         }
      }

      final class Refused implements InteractManager.Scheduled {
         @NotNull
         public final String text;

         public Refused(@NotNull String string) {
            super();
            Intrinsics.checkNotNullParameter(string, "");
            this.text = string;
         }

         @NotNull
         public final String getText() {
            return this.text;
         }

         @NotNull
         public final String getTextAlt() {
            return this.text;
         }

         @NotNull
         public final InteractManager.Scheduled.Refused compute(@NotNull String string) {
            Intrinsics.checkNotNullParameter(string, "");
            return new InteractManager.Scheduled.Refused(string);
         }

         public static InteractManager.Scheduled.Refused compute(InteractManager.Scheduled.Refused arg, String string, int i, Object object) {
            if ((i & 1) != 0) {
               string = arg.text;
            }

            return arg.compute(string);
         }

         @NotNull
         @Override
         public String toString() {
            return "Refused(reason=" + this.text + ")";
         }

         @Override
         public int hashCode() {
            return this.text.hashCode();
         }

         @Override
         public boolean equals(@Nullable Object object) {
            if (this == object) {
               return true;
            } else {
               return !(object instanceof InteractManager.Scheduled.Refused refused) ? false : Intrinsics.areEqual(this.text, refused.text);
            }
         }
      }
   }
}
