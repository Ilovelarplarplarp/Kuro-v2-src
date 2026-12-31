package kuro.core.data;

import kuro.render.gui.GuiComponent10;
import net.minecraft.client.input.Input;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.Vec2f;

public final class DataComponent {
   public static float computeFloat(Input input) {
      return input == null ? 0.0F : input.getMovementInput().y;
   }

   public static float computeFloatAlt(Input input) {
      return input == null ? 0.0F : input.getMovementInput().x;
   }

   public static void apply(Input input, boolean bl) {
      if (input != null) {
         PlayerInput playerInput2 = input.playerInput == null ? PlayerInput.DEFAULT : input.playerInput;
         if (playerInput2.jump() != bl) {
            apply(input, new PlayerInput(playerInput2.forward(), playerInput2.backward(), playerInput2.left(), playerInput2.right(), bl, playerInput2.sneak(), playerInput2.sprint()));
         }
      }
   }

   public static void apply(Input input, PlayerInput playerInput) {
      GuiComponent10.apply(input, playerInput);
   }

   public static Vec2f computeVec2f(PlayerInput playerInput) {
      return GuiComponent10.computeVec2f(playerInput);
   }
}
