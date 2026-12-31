package kuro.neo.lambda.config.automation;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.lambda.config.blocks.DefaultPathingConfig;
import kuro.neo.lambda.config.blocks.DefaultPathingRenderConfig;
import kuro.neo.lambda.config.blocks.PathingConfig;
import kuro.neo.lambda.config.blocks.PathingRenderConfig;
import kuro.neo.lambda.config.blocks.RotationConfig;
import kuro.neo.lambda.context.Automated;
import org.jetbrains.annotations.NotNull;

public final class AutomationConfig implements Automated {
   @NotNull
   public static final AutomationConfig.Companion REF = new AutomationConfig.Companion();
   @NotNull
   public final String text;
   @NotNull
   public final PathingConfig ref;
   @NotNull
   public final PathingRenderConfig refAlt;
   @NotNull
   public final RotationConfig refNext;
   @NotNull
   public static final AutomationConfig REFAlt = new AutomationConfig("Default", null, null, null, 14, null);

   public AutomationConfig(@NotNull String string, @NotNull PathingConfig arg, @NotNull PathingRenderConfig arg2, @NotNull RotationConfig arg3) {
      super();
      Intrinsics.checkNotNullParameter(string, "");
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      this.text = string;
      this.ref = arg;
      this.refAlt = arg2;
      this.refNext = arg3;
   }

   public AutomationConfig(
      String string, PathingConfig arg, PathingRenderConfig arg2, RotationConfig arg3, int i, DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(string, ((i & 2) != 0 ? DefaultPathingConfig.REF : arg), ((i & 4) != 0 ? DefaultPathingRenderConfig.REF : arg2), ((i & 8) != 0 ? RotationConfig.Human.REF : arg3));
   }

   @NotNull
   public final String getText() {
      return this.text;
   }

   @NotNull
   @Override
   public PathingConfig get() {
      return this.ref;
   }

   @NotNull
   @Override
   public PathingRenderConfig getSub() {
      return this.refAlt;
   }

   @NotNull
   @Override
   public RotationConfig getAlt() {
      return this.refNext;
   }

   public static final class Companion {
      public Companion() {
      }

      @NotNull
      public final AutomationConfig get() {
         return AutomationConfig.REFAlt;
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
