package kuro.neo.lambda.interaction.managers;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.lambda.context.AutomatedSafeContext;
import kuro.neo.lambda.context.SafeContext;
import kuro.neo.lambda.event.events.TickEvent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class Manager<R extends Request> {
   @NotNull
   public final List<TickEvent> list = TickEvent.REF.getList();
   @Nullable
   public R ref;

   public Manager(int i) {
   }

   @NotNull
   public final List<TickEvent> getList() {
      return this.list;
   }

   @Nullable
   public final R getAux() {
      return this.ref;
   }

   public final void apply(@Nullable R arg) {
      this.ref = (R)arg;
   }

   @NotNull
   public final R compute(@NotNull R arg, boolean bl) {
      Intrinsics.checkNotNullParameter(arg, "");
      SafeContext safeContext = SafeContext.REF.get();
      if (safeContext == null) {
         this.ref = (R)arg;
         return (R)arg;
      } else {
         AutomatedSafeContext automatedSafeContext = new AutomatedSafeContext(safeContext, arg);
         AutomatedSafeContext automatedSafeContext2 = automatedSafeContext;
         boolean flag = false;
         this.apply(automatedSafeContext2, (R)arg);
         arg.apply(false);
         return (R)arg;
      }
   }

   public static Request compute(Manager arg, Request arg2, boolean bl, int i, Object object) {
      if (object != null) {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: request");
      }

      if ((i & 2) != 0) {
         bl = true;
      }

      return arg.compute(arg2, bl);
   }

   public abstract void apply(@NotNull AutomatedSafeContext arg, @NotNull R arg2);
}
