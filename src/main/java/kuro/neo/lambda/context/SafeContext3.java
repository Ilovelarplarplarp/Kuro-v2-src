package kuro.neo.lambda.context;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.lambda.interaction.managers.rotating.Rotation;
import kuro.neo.lambda.util.player.MovementUtils;
import kuro.neo.pathing.physics.LiveSimulationEnvironment;
import kuro.neo.pathing.physics.MovementSimulationInput;
import kuro.neo.pathing.physics.MovementSimulationState;
import kuro.neo.pathing.physics.MovementSimulator;
import kuro.neo.pathing.physics.PlayerPhysicsProfile;
import net.minecraft.client.input.Input;
import net.minecraft.world.World;
import org.jetbrains.annotations.NotNull;

public final class SafeContext3 {
   @NotNull
   public static final MovementSimulationState compute(@NotNull SafeContext arg, int i, @NotNull Function1<? super MovementSimulationState, Boolean> function1) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(function1, "");
      PlayerPhysicsProfile playerPhysicsProfile = PlayerPhysicsProfile.REF.compute(arg.getClientPlayerEntity());
      World world2 = arg.getClientPlayerEntity().getEntityWorld();
      Intrinsics.checkNotNullExpressionValue(world2, "");
      MovementSimulator movementSimulator = new MovementSimulator(
         playerPhysicsProfile,
         new LiveSimulationEnvironment(world2, arg.getClientPlayerEntity()),
         MovementSimulationState.Companion.compute(MovementSimulationState.REF, arg.getClientPlayerEntity(), false, 2, null)
      );
      MovementUtils movementUtils = MovementUtils.REF;
      Input input2 = arg.getClientPlayerEntity().input;
      Intrinsics.checkNotNullExpressionValue(input2, "");
      double dVal = movementUtils.computeFloatAlt(input2);
      MovementUtils movementUtils2 = MovementUtils.REF;
      Input input3 = arg.getClientPlayerEntity().input;
      Intrinsics.checkNotNullExpressionValue(input3, "");
      double dVal2 = movementUtils2.computeFloat(input3);
      MovementUtils movementUtils3 = MovementUtils.REF;
      Input input4 = arg.getClientPlayerEntity().input;
      Intrinsics.checkNotNullExpressionValue(input4, "");
      boolean flag = movementUtils3.matchesNext(input4);
      MovementUtils movementUtils4 = MovementUtils.REF;
      Input input5 = arg.getClientPlayerEntity().input;
      Intrinsics.checkNotNullExpressionValue(input5, "");
      MovementSimulationInput movementSimulationInput = new MovementSimulationInput(
         dVal,
         dVal2,
         flag,
         movementUtils4.matches(input5),
         arg.getClientPlayerEntity().isSprinting(),
         arg.getClientPlayerEntity().isUsingItem(),
         new Rotation(MovementUtils.REF.computeFloat(arg.getClientPlayerEntity()), MovementUtils.REF.computeFloatAlt(arg.getClientPlayerEntity())),
         null,
         null,
         384,
         null
      );

      for (int num = 0; num < i; num++) {
         boolean flag2 = false;
         MovementSimulationState movementSimulationState = movementSimulator.compute(movementSimulationInput);
         if ((Boolean)function1.invoke(movementSimulationState)) {
            return movementSimulationState;
         }
      }

      return movementSimulator.get();
   }
}
