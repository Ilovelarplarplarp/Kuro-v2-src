package kuro.neo.pathing.actions.control;

import kotlin.jvm.internal.Intrinsics;
import kuro.neo.lambda.interaction.managers.rotating.MouseHand;
import kuro.neo.lambda.interaction.managers.rotating.MouseLook;
import kuro.neo.lambda.interaction.managers.rotating.Rotation;
import kuro.neo.pathing.actions.ControlProgram;
import kuro.neo.pathing.actions.NeoTerrain;
import kuro.neo.pathing.actions.ProgramContext;
import kuro.neo.pathing.actions.TrajectoryDecision;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.physics.MovementSimulationInput;
import kuro.neo.pathing.physics.MovementSimulationState;
import kuro.neo.pathing.physics.Turning;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class NeoProgram implements ControlProgram {
   @NotNull
   public final TrajectoryDecision.Neo ref;
   @NotNull
   public final Turning refAlt;
   @Nullable
   public final MouseHand.Limits refNext;
   @NotNull
   public final Stance refMain;
   @NotNull
   public NeoPilot refSub;
   public boolean flag;

   public NeoProgram(@NotNull TrajectoryDecision.Neo arg, @NotNull ProgramContext arg2) {
      super();
      NeoProgram neoProgram;
      double dVal;
      NeoTerrain neoTerrain;
      int num;
      int num2;
      int num3;
      double dVal2;
      double dVal3;
      double dVal4;
      double dVal5;
      label31: {
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(arg2, "");
         this.ref = arg;
         this.refAlt = arg2.getAlt().get();
         this.refNext = arg2.getAlt().getNext();
         this.refMain = arg2.getNext().getMain();
         NeoProgram neoProgram2 = this;
         neoProgram = this;
         boolean flag2 = false;
         int num4 = neoProgram2.ref.getAlt().getIntExtra() - neoProgram2.refMain.getIntExtra();
         int num5 = neoProgram2.ref.getAlt().getInt() - neoProgram2.refMain.getInt();
         neoTerrain = neoProgram2.ref.getMain();
         num = num4 * neoProgram2.ref.getIntMain() + num5 * neoProgram2.ref.getIntAlt();
         num2 = num4 * neoProgram2.ref.getIntExtra() + num5 * neoProgram2.ref.getIntSub();
         num3 = neoProgram2.ref.getAlt().getIntSub() - neoProgram2.refMain.getIntSub();
         dVal2 = neoProgram2.ref.getDoubleMain();
         dVal3 = neoProgram2.ref.getDouble();
         dVal4 = neoProgram2.refNext != null ? neoProgram2.refNext.getDoubleAlt() : arg2.getAlt().getDoubleExtra();
         dVal5 = neoProgram2.refNext != null ? neoProgram2.refNext.getDoubleNext() : Double.POSITIVE_INFINITY;
         MouseLook mouseLook = arg2.getAlt().getMain();
         if (mouseLook != null) {
            MouseLook mouseLook2 = mouseLook;
            double dVal6 = dVal5;
            double dVal7 = dVal4;
            double dVal8 = dVal3;
            double dVal9 = dVal2;
            int num6 = num3;
            int num7 = num2;
            int num8 = num;
            NeoTerrain neoTerrain2 = neoTerrain;
            boolean flag3 = false;
            boolean flag4 = neoProgram2.refNext != null;
            neoTerrain = neoTerrain2;
            num = num8;
            num2 = num7;
            num3 = num6;
            dVal2 = dVal9;
            dVal3 = dVal8;
            dVal4 = dVal7;
            dVal5 = dVal6;
            MouseLook mouseLook3 = flag4 ? mouseLook2 : null;
            if ((flag4 ? mouseLook2 : null) != null) {
               dVal = mouseLook3.getDoubleNext();
               break label31;
            }
         }

         dVal = 0.0;
      }

      double dVal10 = dVal;
      double dVal11 = dVal5;
      double dVal12 = dVal4;
      double dVal13 = dVal3;
      double dVal14 = dVal2;
      int num9 = num3;
      int num10 = num2;
      int num11 = num;
      NeoTerrain neoTerrain3 = neoTerrain;
      neoProgram.refSub = new NeoPilot(neoTerrain3, num11, num10, num9, dVal14, dVal13, dVal12, dVal11, dVal10);
   }

   @NotNull
   @Override
   public MovementSimulationInput input(int i, @NotNull MovementSimulationState arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      Vec3d vec = arg.getVec3d();
      Vec3d vec2 = arg.getVec3dNext();
      double dVal = vec.x - this.refMain.getIntExtra() - 0.5;
      double dVal2 = vec.z - this.refMain.getInt() - 0.5;
      NeoPilot.Command command = this.refSub
         .compute(
            dVal * this.ref.getIntMain() + dVal2 * this.ref.getIntAlt() + 0.5,
            dVal * this.ref.getIntExtra() + dVal2 * this.ref.getIntSub() + 0.5,
            vec.y - this.refMain.getIntSub(),
            vec2.x * this.ref.getIntMain() + vec2.z * this.ref.getIntAlt(),
            vec2.x * this.ref.getIntExtra() + vec2.z * this.ref.getIntSub(),
            vec2.y,
            this.computeDouble(arg.getNext().getDoubleNext()),
            Rotation.REF
               .computeDouble(
                  this.computeDouble(arg.getNext().getDoubleNext()) - this.computeDouble(arg.getNext().getDoubleNext() - arg.getMain().getDoubleNext())
               ),
            arg.checkNext(),
            !arg.check_13() || arg.check_15(),
            this.flag
         );
      if (command.check()) {
         this.flag = true;
      }

      boolean flag2 = command.check();
      Rotation rot = Turning.compute(this.refAlt, arg, this.computeDoubleAlt(command.getDouble()), 0.0, 4, null);
      return new MovementSimulationInput(1.0, 0.0, flag2, false, true, false, rot, null, null, 426, null);
   }

   public final double computeDouble(double d) {
      double dVal = Math.toRadians(d);
      double dVal2 = -Math.sin(dVal);
      double dVal3 = Math.cos(dVal);
      return Math.toDegrees(Math.atan2(dVal2 * this.ref.getIntExtra() + dVal3 * this.ref.getIntSub(), dVal2 * this.ref.getIntMain() + dVal3 * this.ref.getIntAlt()));
   }

   public final double computeDoubleAlt(double d) {
      double dVal = Math.toRadians(d);
      double dVal2 = Math.cos(dVal) * this.ref.getIntMain() + Math.sin(dVal) * this.ref.getIntExtra();
      double dVal3 = Math.cos(dVal) * this.ref.getIntAlt() + Math.sin(dVal) * this.ref.getIntSub();
      return Math.toDegrees(Math.atan2(-dVal2, dVal3));
   }
}
