package kuro.neo.lambda.context;

import kotlin.Unit;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.lambda.Lambda;
import kuro.neo.lambda.config.automation.AutomationConfig;
import net.minecraft.client.MinecraftClient;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SafeContext2 {
   public static final void apply(@NotNull Function1<? super SafeContext, Unit> function1) {
      Intrinsics.checkNotNullParameter(function1, "");
      boolean flag = false;
      SafeContext safeContext = SafeContext.REF.get();
      if (safeContext != null) {
         function1.invoke(safeContext);
      }
   }

   public static final void applyNext(@NotNull Function1<? super AutomatedSafeContext, Unit> function1) {
      Intrinsics.checkNotNullParameter(function1, "");
      boolean flag = false;
      SafeContext safeContext = SafeContext.REF.get();
      if (safeContext != null) {
         SafeContext safeContext2 = safeContext;
         function1.invoke(new AutomatedSafeContext(safeContext2, AutomationConfig.REF.get()));
      }
   }

   @Nullable
   public static final <R> R computeObject(@NotNull Automated arg, @NotNull Function1<? super AutomatedSafeContext, ? extends R> function1) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(function1, "");
      boolean flag = false;
            SafeContext safeContext = SafeContext.REF.get();
      if (safeContext == null) {
         return null;
      }

      AutomatedSafeContext automatedSafeContext = new AutomatedSafeContext(safeContext, arg);
      return (R)function1.invoke(automatedSafeContext);
   }

   public static final void applyAlt(@NotNull Function1<? super SafeContext, Unit> function1) {
      Intrinsics.checkNotNullParameter(function1, "");
      boolean flag = false;
      MinecraftClient minecraftClient = Lambda.REF.getMinecraftClient();
      minecraftClient.execute(new SafeContext2.Part(function1));
   }

   public static final void apply(@NotNull Function0<Unit> function0) {
      Intrinsics.checkNotNullParameter(function0, "");
      ThreadsKt.thread(false, true, null, "NeoPathfinder-IO", 0, () -> computeUnit(function0));
   }

   public static final Unit computeUnit(Function0 function0) {
      function0.invoke();
      return Unit.INSTANCE;
   }

   public static final class Part implements Runnable {
      public kotlin.jvm.functions.Function1 function1;

      public Part(Function1<? super SafeContext, Unit> function1) {
         this.function1 = function1;
      }

      @Override
      public final void run() {
         SafeContext safeContext = SafeContext.REF.get();
         if (safeContext != null) {
            this.function1.invoke(safeContext);
         }
      }
   }
}
