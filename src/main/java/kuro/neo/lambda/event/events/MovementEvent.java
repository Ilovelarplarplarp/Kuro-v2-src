package kuro.neo.lambda.event.events;

import kotlin.jvm.internal.Intrinsics;
import kuro.neo.lambda.event.Event;
import net.minecraft.client.input.Input;
import org.jetbrains.annotations.NotNull;

public final class MovementEvent {
   public static final class InputUpdate implements Event {
      @NotNull
      public final Input input;

      public InputUpdate(@NotNull Input input) {
         super();
         Intrinsics.checkNotNullParameter(input, "");
         this.input = input;
      }

      @NotNull
      public final Input getInput() {
         return this.input;
      }
   }
}
