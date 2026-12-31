package kuro.neo.lambda.util.player;

import kotlin.jvm.internal.Intrinsics;
import kuro.mixin.InputAccessor;
import kuro.neo.lambda.context.SafeContext;
import kuro.neo.lambda.interaction.managers.rotating.RotationManager;
import net.minecraft.client.input.Input;
import net.minecraft.client.input.KeyboardInput;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;

public final class MovementUtils {
   @NotNull
   public static final MovementUtils REF = new MovementUtils();

   public final float computeFloatAlt(@NotNull Input input) {
      Intrinsics.checkNotNullParameter(input, "");
      return input.getMovementInput().y;
   }

   public final void apply(@NotNull Input input, float f) {
      Intrinsics.checkNotNullParameter(input, "");
      ((InputAccessor)input).kuroSetMoveVector(new Vec2f(input.getMovementInput().x, f).normalize());
   }

   public final float computeFloat(@NotNull Input input) {
      Intrinsics.checkNotNullParameter(input, "");
      return input.getMovementInput().x;
   }

   public final void applyAlt(@NotNull Input input, float f) {
      Intrinsics.checkNotNullParameter(input, "");
      ((InputAccessor)input).kuroSetMoveVector(new Vec2f(f, input.getMovementInput().y).normalize());
   }

   public final boolean matchesNext(@NotNull Input input) {
      Intrinsics.checkNotNullParameter(input, "");
      return input.playerInput.jump();
   }

   public final void applyNext(@NotNull Input input, boolean bl) {
      Intrinsics.checkNotNullParameter(input, "");
      apply(this, input, 0.0, 0.0, bl, false, false, 27, null);
   }

   public final boolean matches(@NotNull Input input) {
      Intrinsics.checkNotNullParameter(input, "");
      return input.playerInput.sneak();
   }

   public final void applyAlt(@NotNull Input input, boolean bl) {
      Intrinsics.checkNotNullParameter(input, "");
      apply(this, input, 0.0, 0.0, false, bl, false, 23, null);
   }

   public final boolean matchesMain(@NotNull Input input) {
      Intrinsics.checkNotNullParameter(input, "");
      return input.playerInput.sprint();
   }

   public final void apply(@NotNull Input input, boolean bl) {
      Intrinsics.checkNotNullParameter(input, "");
      apply(this, input, 0.0, 0.0, false, false, bl, 15, null);
   }

   public final boolean matchesAlt(@NotNull Input input) {
      Intrinsics.checkNotNullParameter(input, "");
      return this.computeFloatAlt(input) != 0.0F || this.computeFloat(input) != 0.0F;
   }

   public final boolean matches(@NotNull SafeContext arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      Input input2 = arg.getClientPlayerEntity().input;
      Intrinsics.checkNotNullExpressionValue(input2, "");
      return this.matchesAlt(input2);
   }

   @NotNull
   public final Input computeInput(@NotNull SafeContext arg, boolean bl) {
      Intrinsics.checkNotNullParameter(arg, "");
      KeyboardInput keyboardInput = new KeyboardInput(arg.getMinecraftClient().options);
      KeyboardInput keyboardInput2 = keyboardInput;
      boolean flag = false;
      keyboardInput2.tick();
      return (Input)keyboardInput;
   }

   public static Input computeInput(MovementUtils arg, SafeContext arg2, boolean bl, int i, Object object) {
      if ((i & 1) != 0) {
         bl = true;
      }

      return arg.computeInput(arg2, bl);
   }

   public final void apply(@NotNull Input input, double d, double e, boolean bl, boolean bl2, boolean bl3) {
      Intrinsics.checkNotNullParameter(input, "");
      ((InputAccessor)input).kuroSetMoveVector(new Vec2f((float)e, (float)d).normalize());
      input.playerInput = new PlayerInput(d > 0.0, d < 0.0, e > 0.0, e < 0.0, bl, bl2, bl3);
   }

   public static void apply(MovementUtils arg, Input input, double d, double e, boolean bl, boolean bl2, boolean bl3, int i, Object object) {
      if ((i & 1) != 0) {
         d = input.getMovementInput().y;
      }

      if ((i & 2) != 0) {
         e = input.getMovementInput().x;
      }

      if ((i & 4) != 0) {
         bl = input.playerInput.jump();
      }

      if ((i & 8) != 0) {
         bl2 = input.playerInput.sneak();
      }

      if ((i & 16) != 0) {
         bl3 = input.playerInput.sprint();
      }

      arg.apply(input, d, e, bl, bl2, bl3);
   }

   public final float computeFloat(@NotNull SafeContext arg, float f, double d, double e) {
      Intrinsics.checkNotNullParameter(arg, "");
      return f + (float)Math.toDegrees(Math.atan2(-e, d));
   }

   public static float computeFloat(MovementUtils arg, SafeContext arg2, float f, double d, double e, int i, Object object) {
      if ((i & 1) != 0) {
         f = arg.computeFloat(arg2.getClientPlayerEntity());
      }

      if ((i & 2) != 0) {
         Input input2 = arg2.getClientPlayerEntity().input;
         Intrinsics.checkNotNullExpressionValue(input2, "");
         d = arg.computeFloatAlt(input2);
      }

      if ((i & 4) != 0) {
         Input input3 = arg2.getClientPlayerEntity().input;
         Intrinsics.checkNotNullExpressionValue(input3, "");
         e = arg.computeFloat(input3);
      }

      return arg.computeFloat(arg2, f, d, e);
   }

   public final double computeDouble(@NotNull SafeContext arg, float f, double d, double e) {
      Intrinsics.checkNotNullParameter(arg, "");
      return Math.toRadians(f) + Math.atan2(-e, d);
   }

   public static double computeDouble(MovementUtils arg, SafeContext arg2, float f, double d, double e, int i, Object object) {
      if ((i & 1) != 0) {
         f = arg.computeFloat(arg2.getClientPlayerEntity());
      }

      if ((i & 2) != 0) {
         Input input2 = arg2.getClientPlayerEntity().input;
         Intrinsics.checkNotNullExpressionValue(input2, "");
         d = arg.computeFloatAlt(input2);
      }

      if ((i & 4) != 0) {
         Input input3 = arg2.getClientPlayerEntity().input;
         Intrinsics.checkNotNullExpressionValue(input3, "");
         e = arg.computeFloat(input3);
      }

      return arg.computeDouble(arg2, f, d, e);
   }

   @NotNull
   public final Vec3d computeVec3d(@NotNull SafeContext arg, double d, double e) {
      Intrinsics.checkNotNullParameter(arg, "");
      return new Vec3d(-Math.sin(d), e, Math.cos(d));
   }

   public static Vec3d computeVec3d(MovementUtils arg, SafeContext arg2, double d, double e, int i, Object object) {
      if ((i & 1) != 0) {
         d = computeDouble(arg, arg2, 0.0F, 0.0, 0.0, 7, null);
      }

      if ((i & 2) != 0) {
         e = 0.0;
      }

      return arg.computeVec3d(arg2, d, e);
   }

   @NotNull
   public final Vec3d computeVec3dAlt(@NotNull Entity entity) {
      Intrinsics.checkNotNullParameter(entity, "");
      Vec3d vec = entity.getVelocity();
      Intrinsics.checkNotNullExpressionValue(vec, "");
      return vec;
   }

   public final void apply(@NotNull Entity entity, @NotNull Vec3d vec3d) {
      Intrinsics.checkNotNullParameter(entity, "");
      Intrinsics.checkNotNullParameter(vec3d, "");
      entity.setVelocity(vec3d);
   }

   public final float computeFloat(@NotNull ClientPlayerEntity clientPlayerEntity) {
      Intrinsics.checkNotNullParameter(clientPlayerEntity, "");
      Float fObj = RotationManager.REF.getFloatExtra();
      return fObj != null ? fObj : clientPlayerEntity.getYaw();
   }

   public final float computeFloatAlt(@NotNull ClientPlayerEntity clientPlayerEntity) {
      Intrinsics.checkNotNullParameter(clientPlayerEntity, "");
      Float fObj = RotationManager.REF.getFloatMain();
      return fObj != null ? fObj : clientPlayerEntity.getPitch();
   }

   @NotNull
   public final Vec3d computeVec3d(@NotNull Entity entity) {
      Intrinsics.checkNotNullParameter(entity, "");
      return new Vec3d(entity.getX() - entity.lastX, entity.getY() - entity.lastY, entity.getZ() - entity.lastZ);
   }

   public final double computeDouble(@NotNull Entity entity) {
      Intrinsics.checkNotNullParameter(entity, "");
      return Math.hypot(this.computeVec3d(entity).x, this.computeVec3d(entity).z);
   }
}
