package kuro.neo.lambda.event.events;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.lambda.event.Event;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract sealed class ConnectionEvent implements Event permits ConnectionEvent.Disconnect {
   public ConnectionEvent() {
   }

   public ConnectionEvent(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }

   public static final class Disconnect extends ConnectionEvent {
      @Nullable
      public final Object obj;

      public Disconnect(@Nullable Object object) {
         super(null);
         this.obj = object;
      }

      public Disconnect(Object object, int i, DefaultConstructorMarker defaultConstructorMarker) {
         this(((i & 1) != 0 ? null : object));
      }

      @Nullable
      public final Object getObjectAlt() {
         return this.obj;
      }

      @Nullable
      public final Object getObject() {
         return this.obj;
      }

      @NotNull
      public final ConnectionEvent.Disconnect compute(@Nullable Object object) {
         return new ConnectionEvent.Disconnect(object);
      }

      public static ConnectionEvent.Disconnect compute(ConnectionEvent.Disconnect arg, Object object, int i, Object object2) {
         if ((i & 1) != 0) {
            object = arg.obj;
         }

         return arg.compute(object);
      }

      @NotNull
      @Override
      public String toString() {
         return "Disconnect(reason=" + this.obj + ")";
      }

      @Override
      public int hashCode() {
         return this.obj == null ? 0 : this.obj.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else {
            return !(object instanceof ConnectionEvent.Disconnect disconnect) ? false : Intrinsics.areEqual(this.obj, disconnect.obj);
         }
      }

      public Disconnect() {
         this(null, 1, null);
      }
   }
}
