package kuro.neo.lambda.event.events;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kuro.neo.lambda.event.Event;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract sealed class TickEvent implements Event permits TickEvent.Input.Post, TickEvent.Input.Pre, TickEvent.Post, TickEvent.Pre {
   @NotNull
   public static final TickEvent.Companion REF = new TickEvent.Companion();
   @NotNull
   public static final List<TickEvent> LIST;

   public TickEvent() {
   }

   public TickEvent(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }

   static {
      TickEvent[] tickEventArr = new TickEvent[]{TickEvent.Pre.REF, TickEvent.Input.Pre.REF, TickEvent.Input.Post.REF, TickEvent.Post.REF};
      LIST = CollectionsKt.listOf(tickEventArr);
   }

   public static final class Companion {
      public Companion() {
      }

      @NotNull
      public final List<TickEvent> getList() {
         return TickEvent.LIST;
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }

   public static final class Input {
      @NotNull
      public static final TickEvent.Input REF = new TickEvent.Input();

      @NotNull
      @Override
      public String toString() {
         return "Input";
      }

      @Override
      public int hashCode() {
         return 643112450;
      }

      @Override
      public boolean equals(@Nullable Object object) {
         return this == object ? true : object instanceof TickEvent.Input;
      }

      public static final class Post extends TickEvent {
         @NotNull
         public static final TickEvent.Input.Post REF = new TickEvent.Input.Post();

         public Post() {
            super(null);
         }

         @NotNull
         @Override
         public String toString() {
            return "Post";
         }

         @Override
         public int hashCode() {
            return -1102735060;
         }

         @Override
         public boolean equals(@Nullable Object object) {
            return this == object ? true : object instanceof TickEvent.Input.Post;
         }
      }

      public static final class Pre extends TickEvent {
         @NotNull
         public static final TickEvent.Input.Pre REF = new TickEvent.Input.Pre();

         public Pre() {
            super(null);
         }

         @NotNull
         @Override
         public String toString() {
            return "Pre";
         }

         @Override
         public int hashCode() {
            return -1698140009;
         }

         @Override
         public boolean equals(@Nullable Object object) {
            return this == object ? true : object instanceof TickEvent.Input.Pre;
         }
      }
   }

   public static final class Post extends TickEvent {
      @NotNull
      public static final TickEvent.Post REF = new TickEvent.Post();

      public Post() {
         super(null);
      }

      @NotNull
      @Override
      public String toString() {
         return "Post";
      }

      @Override
      public int hashCode() {
         return -1225970840;
      }

      @Override
      public boolean equals(@Nullable Object object) {
         return this == object ? true : object instanceof TickEvent.Post;
      }
   }

   public static final class Pre extends TickEvent {
      @NotNull
      public static final TickEvent.Pre REF = new TickEvent.Pre();

      public Pre() {
         super(null);
      }

      @NotNull
      @Override
      public String toString() {
         return "Pre";
      }

      @Override
      public int hashCode() {
         return -1979210021;
      }

      @Override
      public boolean equals(@Nullable Object object) {
         return this == object ? true : object instanceof TickEvent.Pre;
      }
   }
}
