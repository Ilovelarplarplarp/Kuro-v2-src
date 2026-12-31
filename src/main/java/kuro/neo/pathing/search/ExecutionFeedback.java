package kuro.neo.pathing.search;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface ExecutionFeedback {
   @NotNull
   ExecutionFeedback.Companion p = ExecutionFeedback.Companion.q;

   @Nullable
   Integer getInteger();

   long getLongNext();

   long getLong();

   final class Companion {
      public static kuro.neo.pathing.search.ExecutionFeedback.Companion q;

      @NotNull
      public static final ExecutionFeedback r = new ExecutionFeedback.Companion.Part();

      @NotNull
      public final ExecutionFeedback get() {
         return r;
      }

      public static final class Part implements ExecutionFeedback {
         @Override
         public Integer getInteger() {
            return null;
         }

         @Override
         public long getLongNext() {
            return Long.MAX_VALUE;
         }

         @Override
         public long getLong() {
            return 0L;
         }
      }
   }
}
