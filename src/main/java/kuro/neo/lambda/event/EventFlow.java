package kuro.neo.lambda.event;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class EventFlow {
   @NotNull
   public static final EventFlow REF = new EventFlow();
   @NotNull
   public static final List<EventFlow.Registration> LIST = new ArrayList<>();

   public final synchronized void apply(@NotNull Class<?> class_, int i, @NotNull Function1<? super Event, Unit> function1) {
      Intrinsics.checkNotNullParameter(class_, "");
      Intrinsics.checkNotNullParameter(function1, "");
      LIST.add(new EventFlow.Registration(class_, i, function1));
      List list = LIST;
      boolean flag = false;
      if (list.size() > 1) {
         CollectionsKt.sortWith(list, new EventFlow$Part());
      }
   }

   // $VF: Extended synchronized range to monitorexit
   public final void apply(@NotNull Event arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      List list;
      synchronized (this) {
         boolean flag = false;
         List list2 = CollectionsKt.toList(LIST);
         list = list2;
      }

      for (EventFlow.Registration registration : (Iterable<EventFlow.Registration>)list) {
         if (registration.getClassAlt().isInstance(arg)) {
            registration.getFunction1().invoke(arg);
         }
      }
   }

   public static final class Registration {
      @NotNull
      public final Class<?> typeClass;
      public final int count;
      @NotNull
      public final Function1<Event, Unit> function1;

      public Registration(@NotNull Class<?> class_, int i, @NotNull Function1<? super Event, Unit> function1) {
         super();
         Intrinsics.checkNotNullParameter(class_, "");
         Intrinsics.checkNotNullParameter(function1, "");
         this.typeClass = class_;
         this.count = i;
         this.function1 = (Function1<Event,Unit>)function1;
      }

      @NotNull
      public final Class<?> getClassAlt() {
         return this.typeClass;
      }

      public final int getIntAlt() {
         return this.count;
      }

      @NotNull
      public final Function1<Event, Unit> getFunction1() {
         return this.function1;
      }

      @NotNull
      public final Class<?> getEventClass() {
         return this.typeClass;
      }

      public final int getInt() {
         return this.count;
      }

      @NotNull
      public final Function1<Event, Unit> getFunction1Alt() {
         return this.function1;
      }

      @NotNull
      public final EventFlow.Registration compute(@NotNull Class<?> class_, int i, @NotNull Function1<? super Event, Unit> function1) {
         Intrinsics.checkNotNullParameter(class_, "");
         Intrinsics.checkNotNullParameter(function1, "");
         return new EventFlow.Registration(class_, i, function1);
      }

      public static EventFlow.Registration compute(EventFlow.Registration arg, Class class_, int i, Function1 function1, int j, Object object) {
         if ((j & 1) != 0) {
            class_ = arg.typeClass;
         }

         if ((j & 2) != 0) {
            i = arg.count;
         }

         if ((j & 4) != 0) {
            function1 = arg.function1;
         }

         return arg.compute(class_, i, function1);
      }

      @NotNull
      @Override
      public String toString() {
         return "Registration(type=" + this.typeClass + ", priority=" + this.count + ", handler=" + this.function1 + ")";
      }

      @Override
      public int hashCode() {
         int num = this.typeClass.hashCode();
         num = num * 31 + Integer.hashCode(this.count);
         return num * 31 + this.function1.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else if (!(object instanceof EventFlow.Registration registration)) {
            return false;
         } else if (!Intrinsics.areEqual(this.typeClass, registration.typeClass)) {
            return false;
         } else {
            return this.count != registration.count ? false : Intrinsics.areEqual(this.function1, registration.function1);
         }
      }
   }
}
