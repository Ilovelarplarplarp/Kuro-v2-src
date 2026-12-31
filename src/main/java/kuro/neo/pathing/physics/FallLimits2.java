package kuro.neo.pathing.physics;

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import org.jetbrains.annotations.NotNull;

public final class FallLimits2 {
   public static final double VALUE = 0.001;
   public static final double VALUEAlt = 0.2F;

   @NotNull
   public static final FallLimits compute(@NotNull ClientPlayerEntity clientPlayerEntity, int i) {
      Intrinsics.checkNotNullParameter(clientPlayerEntity, "");
      return !clientPlayerEntity.getAbilities().allowFlying && !clientPlayerEntity.hasStatusEffect(StatusEffects.SLOW_FALLING)
         ? new FallLimits(
            i,
            clientPlayerEntity.getAttributeValue(EntityAttributes.SAFE_FALL_DISTANCE),
            clientPlayerEntity.getAttributeValue(EntityAttributes.FALL_DAMAGE_MULTIPLIER)
         )
         : FallLimits.REF.get();
   }

   @NotNull
   public static final FallRule compute(@NotNull SimulationEnvironment arg, @NotNull MovementSimulationState arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      int num = MathHelper.floor(arg2.getVec3d().y - 0.2F);
      BlockPos blockPos = arg2.getBlockPosAlt();
      BlockPos blockPos2 = blockPos == null
         ? new BlockPos(MathHelper.floor(arg2.getVec3d().x), num, MathHelper.floor(arg2.getVec3d().z))
         : (arg.matchesAlt(blockPos) ? blockPos : new BlockPos(blockPos.getX(), num, blockPos.getZ()));

      FallRule fallRule;
      try {
         fallRule = arg.computeMain(blockPos2);
      } catch (SimulationEnvironmentException simulationEnvironmentException) {
         fallRule = FallRule.REF.getExtra();
      }

      return fallRule;
   }
}
