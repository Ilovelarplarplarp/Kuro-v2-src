package kuro.core.track;

import kuro.core.world.WorldComponent10;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gl.GlComponent8;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import org.joml.Quaternionf;

public class TrackComponent5 extends RegistryComponent4 {
   public static TrackComponent5 ref;
   public final WorldComponent10 refAlt = compute("Main X");
   public final WorldComponent10 refNext = compute("Main Y");
   public final WorldComponent10 refMain = compute("Main Z");
   public final WorldComponent10 refSub = computeNext("Main Pitch");
   public final WorldComponent10 refExtra = computeNext("Main Yaw");
   public final WorldComponent10 refCore = computeNext("Main Roll");
   public final WorldComponent10 refAux = computeAlt("Main Scale");
   public final WorldComponent10 ref_8 = compute("Off X");
   public final WorldComponent10 ref_9 = compute("Off Y");
   public final WorldComponent10 ref_10 = compute("Off Z");
   public final WorldComponent10 ref_11 = computeNext("Off Pitch");
   public final WorldComponent10 ref_12 = computeNext("Off Yaw");
   public final WorldComponent10 ref_13 = computeNext("Off Roll");
   public final WorldComponent10 ref_14 = computeAlt("Off Scale");

   public TrackComponent5() {
      super("Hand Pose", "Moves, rotates and resizes your first-person hands", RegistryMode.REF_10);
      this.apply(
         this.refAlt,
         this.refNext,
         this.refMain,
         this.refSub,
         this.refExtra,
         this.refCore,
         this.refAux,
         this.ref_8,
         this.ref_9,
         this.ref_10,
         this.ref_11,
         this.ref_12,
         this.ref_13,
         this.ref_14
      );
      ref = this;
   }

   public static WorldComponent10 compute(String string) {
      return new WorldComponent10(string, "Shift in blocks", 0.0, -1.0, 1.0, 0.01);
   }

   public static WorldComponent10 computeNext(String string) {
      return new WorldComponent10(string, "Turn in degrees", 0.0, -180.0, 180.0, 1.0);
   }

   public static WorldComponent10 computeAlt(String string) {
      return new WorldComponent10(string, "Size", 1.0, 0.2, 2.0, 0.01);
   }

   public static TrackComponent5 get() {
      TrackComponent5 trackComponent5 = ref;
      return trackComponent5 != null && trackComponent5.check_36() ? trackComponent5 : null;
   }

   public void apply(Hand hand, Arm arm, MatrixStack matrixStack) {
      boolean flag = hand == Hand.MAIN_HAND;
      float fVal = arm == Arm.RIGHT ? 1.0F : -1.0F;
      float fVal2 = fVal * 0.56F;
      float fVal3 = -0.52F;
      float fVal4 = -0.72F;
      matrixStack.translate(
         (flag ? this.refAlt : this.ref_8).getFloat(), (flag ? this.refNext : this.ref_9).getFloat(), (flag ? this.refMain : this.ref_10).getFloat()
      );
      matrixStack.translate(fVal2, fVal3, fVal4);
      GlComponent8.applyAlt(
         matrixStack,
         new Quaternionf()
            .rotationXYZ(
               (float)Math.toRadians((flag ? this.refSub : this.ref_11).getDoubleMain()),
               (float)Math.toRadians((flag ? this.refExtra : this.ref_12).getDoubleMain()),
               (float)Math.toRadians((flag ? this.refCore : this.ref_13).getDoubleMain())
            )
      );
      float fVal5 = (flag ? this.refAux : this.ref_14).getFloat();
      matrixStack.scale(fVal5, fVal5, fVal5);
      matrixStack.translate(-fVal2, -fVal3, -fVal4);
   }
}
