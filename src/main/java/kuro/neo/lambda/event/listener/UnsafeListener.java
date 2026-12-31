package kuro.neo.lambda.event.listener;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.lambda.event.Event;
import kuro.neo.lambda.event.EventFlow;
import org.jetbrains.annotations.NotNull;

public final class UnsafeListener<T extends Event> {
   @NotNull
   public static final UnsafeListener.Companion REF = new UnsafeListener.Companion();
   public final int count;
   @NotNull
   public final Function1<T, Unit> function1;

   public UnsafeListener(int i, @NotNull Function1<? super T, Unit> function1) {
      super();
      Intrinsics.checkNotNullParameter(function1, "");
      this.count = i;
      this.function1 = (Function1<T, Unit>)function1;
   }

   public final int getInt() {
      return this.count;
   }

   public final void apply(@NotNull Event arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      this.function1.invoke((T)arg);
   }

   public static final class Companion {
      public Companion() {
      }

      public static UnsafeListener compute(UnsafeListener.Companion arg, Function0 function0, Function1 function1, int i, Object object) {
         if ((i & 1) != 0) {
            function0 = UnsafeListener.Companion.Part3.REF;
         }

         Intrinsics.checkNotNullParameter(function0, "");
         Intrinsics.checkNotNullParameter(function1, "");
         boolean flag = false;
         int num = ((Number)function0.invoke()).intValue();
         Intrinsics.needClassReification();
         object = new UnsafeListener(num, new UnsafeListener.Companion.Part2(function1));
         EventFlow eventFlow = EventFlow.REF;
         Intrinsics.reifiedOperationMarker(4, "T");
         UnsafeListener listenerRef = (UnsafeListener)object;
         eventFlow.apply(Event.class, listenerRef.getInt(), ev -> { listenerRef.apply((Event)ev); return Unit.INSTANCE; });
         return listenerRef;
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }

      public static final class Part2<T> implements Function1<T, Unit> {
         private final Function1<? super T, Unit> function1;

         public Part2(Function1<? super T, Unit> function1) {
            this.function1 = function1;
         }

         @Override
         public final Unit invoke(T arg) {
            this.apply(arg);
            return Unit.INSTANCE;
         }

         public final void apply(T arg) {
            Intrinsics.checkNotNullParameter(arg, "");
            this.function1.invoke((T)arg);
         }
      }

      public static final class Part3 implements Function0<Integer> {
         public static final UnsafeListener.Companion.Part3 REF = new UnsafeListener.Companion.Part3();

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
