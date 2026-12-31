package kuro.neo.lambda.event.listener;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.lambda.context.SafeContext;
import kuro.neo.lambda.event.Event;
import kuro.neo.lambda.event.EventFlow;
import org.jetbrains.annotations.NotNull;

public final class SafeListener<T extends Event> {
   @NotNull
   public static final SafeListener.Companion REF = new SafeListener.Companion();
   public final int count;
   @NotNull
   public final Function2<SafeContext, T, Unit> function2;

   public SafeListener(int i, @NotNull Function2<? super SafeContext, ? super T, Unit> function2) {
      super();
      Intrinsics.checkNotNullParameter(function2, "");
      this.count = i;
      this.function2 = (Function2<SafeContext, T, Unit>)function2;
   }

   public final int getInt() {
      return this.count;
   }

   public final void apply(@NotNull Event arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      SafeContext safeContext = SafeContext.REF.get();
      if (safeContext != null) {
         SafeContext safeContext2 = safeContext;
         this.function2.invoke(safeContext2, (T)arg);
      }
   }

   public static final class Companion {
      public Companion() {
      }

      public static SafeListener compute(SafeListener.Companion arg, Function0 function0, Function2 function2, int i, Object object) {
         if ((i & 1) != 0) {
            function0 = SafeListener.Companion.Part3.REF;
         }

         Intrinsics.checkNotNullParameter(function0, "");
         Intrinsics.checkNotNullParameter(function2, "");
         boolean flag = false;
         int num = ((Number)function0.invoke()).intValue();
         Intrinsics.needClassReification();
         object = new SafeListener(num, new SafeListener.Companion.Part2(function2));
         EventFlow eventFlow = EventFlow.REF;
         Intrinsics.reifiedOperationMarker(4, "T");
         SafeListener listenerRef = (SafeListener)object;
         eventFlow.apply(Event.class, listenerRef.getInt(), ev -> { listenerRef.apply((Event)ev); return Unit.INSTANCE; });
         return listenerRef;
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }

      public static final class Part2<T> implements Function2<SafeContext, T, Unit> {
         private final Function2<? super SafeContext, ? super T, Unit> function2;

         public Part2(Function2<? super SafeContext, ? super T, Unit> function2) {
            this.function2 = function2;
         }

         @Override
         public final Unit invoke(SafeContext arg, T arg2) {
            this.apply(arg, arg2);
            return Unit.INSTANCE;
         }

         public final void apply(SafeContext arg, T arg2) {
            Intrinsics.checkNotNullParameter(arg, "");
            Intrinsics.checkNotNullParameter(arg2, "");
            this.function2.invoke(arg, arg2);
         }
      }

      public static final class Part3 implements Function0<Integer> {
         public static final SafeListener.Companion.Part3 REF = new SafeListener.Companion.Part3();

         @Override
         public final Integer invoke() {
            return this.getInteger();
         }

         public final Integer getInteger() {
            return 0;
         }
      }
   }
}
