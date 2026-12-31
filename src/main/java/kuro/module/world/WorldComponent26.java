package kuro.module.world;

import java.util.List;
import kuro.core.io.IoComponent9;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gl.GlComponent8;
import kuro.render.gui.GuiComponent18;
import kuro.ui.screen.ScreenScreen;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;

public class WorldComponent26 extends RegistryComponent4 implements IoComponent9.Contract {
   public final kuro.core.world.WorldComponent12 ref = new kuro.core.world.WorldComponent12(
      "Mode",
      "Hand swing animation preset",
      "Exhibition",
      List.of("Exhibition", "Katana", "Sigma", "Smooth", "Slash", "Spin360", "Slice", "Stab", "Push", "Bounce", "Chop", "Flick", "Whirl", "Uppercut", "Tap")
   );
   public final kuro.core.world.WorldComponent2 refAlt = new kuro.core.world.WorldComponent2(
      "Open Editor", "Move, turn and resize the held item on screen with the mouse", this::updateNext
   );
   public final kuro.core.world.WorldComponent8 refNext = new kuro.core.world.WorldComponent8("Custom Viewmodel", "Customize hand position and scaling", true);
   public final kuro.core.world.WorldComponent10 refMain = new kuro.core.world.WorldComponent10("Scale", "Item hand scale", 1.0, 0.4, 1.8, 0.05);
   public final kuro.core.world.WorldComponent10 refSub = new kuro.core.world.WorldComponent10("Pos X", "Horizontal offset", 0.0, -1.0, 1.0, 0.05);
   public final kuro.core.world.WorldComponent10 refExtra = new kuro.core.world.WorldComponent10("Pos Y", "Vertical offset", 0.0, -1.0, 1.0, 0.05);
   public final kuro.core.world.WorldComponent10 refCore = new kuro.core.world.WorldComponent10("Pos Z", "Depth offset", 0.0, -1.0, 1.0, 0.05);
   public final kuro.core.world.WorldComponent10 refAux = new kuro.core.world.WorldComponent10("Rot X", "Pitch rotation", 0.0, -180.0, 180.0, 5.0);
   public final kuro.core.world.WorldComponent10 ref_8 = new kuro.core.world.WorldComponent10("Rot Y", "Yaw rotation", 0.0, -180.0, 180.0, 5.0);
   public final kuro.core.world.WorldComponent10 ref_9 = new kuro.core.world.WorldComponent10("Rot Z", "Roll rotation", 0.0, -180.0, 180.0, 5.0);

   public WorldComponent26() {
      super("Animations", "Custom weapon swing animations and viewmodel editor", RegistryMode.REFMain);
      this.apply(this.ref, this.refAlt, this.refNext, this.refMain, this.refSub, this.refExtra, this.refCore, this.refAux, this.ref_8, this.ref_9);
   }

   public void updateNext() {
      if (this.mc.player != null) {
         this.applyExt(true);
         this.refNext.apply(true);
         GuiComponent18.apply(
            this.mc,
            new ScreenScreen(
               new kuro.core.world.WorldComponent10[]{this.refSub, this.refExtra, this.refCore, this.refAux, this.ref_8, this.ref_9, this.refMain}
            )
         );
      }
   }

   @Override
   public void update() {
      IoComponent9.applyAlt(this);
   }

   @Override
   public void updateAlt() {
      IoComponent9.apply(this);
   }

   @Override
   public boolean matches(float f, MatrixStack matrixStack, Arm arm) {
      if (this.check_36() && this.mc.player != null && arm == this.mc.player.getMainArm() && !(f <= 0.0F)) {
         int num = arm == Arm.RIGHT ? 1 : -1;
         float fVal = MathHelper.sin(MathHelper.sqrt(f) * (float) Math.PI);
         float fVal2 = MathHelper.sin(f * (float) Math.PI);
         switch (this.ref.getTextMain()) {
            case "Exhibition":
               matrixStack.translate(num * -0.18F * fVal, 0.08F * fVal, -0.12F * fVal2);
               GlComponent8.applyAlt(matrixStack, RotationAxis.POSITIVE_Y.rotationDegrees(num * (25.0F * fVal)));
               GlComponent8.applyAlt(matrixStack, RotationAxis.POSITIVE_Z.rotationDegrees(num * (-fVal * 32.0F)));
               GlComponent8.applyAlt(matrixStack, RotationAxis.POSITIVE_X.rotationDegrees(-fVal * 72.0F));
               break;
            case "Katana":
               matrixStack.translate(num * -0.25F * fVal, 0.1F * fVal2, -0.15F * fVal);
               GlComponent8.applyAlt(matrixStack, RotationAxis.POSITIVE_Y.rotationDegrees(num * (55.0F * fVal)));
               GlComponent8.applyAlt(matrixStack, RotationAxis.POSITIVE_Z.rotationDegrees(num * (-40.0F * fVal)));
               GlComponent8.applyAlt(matrixStack, RotationAxis.POSITIVE_X.rotationDegrees(-65.0F * fVal));
               break;
            case "Sigma":
               matrixStack.translate(num * -0.14F * fVal, -0.06F * fVal, -0.22F * fVal2);
               GlComponent8.applyAlt(matrixStack, RotationAxis.POSITIVE_Y.rotationDegrees(num * (35.0F * fVal)));
               GlComponent8.applyAlt(matrixStack, RotationAxis.POSITIVE_X.rotationDegrees(-55.0F * fVal));
               GlComponent8.applyAlt(matrixStack, RotationAxis.POSITIVE_Z.rotationDegrees(num * (18.0F * fVal2)));
               break;
            case "Smooth":
               matrixStack.translate(num * -0.12F * fVal2, 0.05F * fVal2, -0.1F * fVal2);
               GlComponent8.applyAlt(matrixStack, RotationAxis.POSITIVE_X.rotationDegrees(-fVal2 * 48.0F));
               GlComponent8.applyAlt(matrixStack, RotationAxis.POSITIVE_Y.rotationDegrees(num * -fVal2 * 22.0F));
               break;
            case "Slash":
               matrixStack.translate(num * -0.3F * fVal, 0.04F * fVal, -0.18F * fVal);
               GlComponent8.applyAlt(matrixStack, RotationAxis.POSITIVE_X.rotationDegrees(-fVal * 80.0F));
               GlComponent8.applyAlt(matrixStack, RotationAxis.POSITIVE_Y.rotationDegrees(num * fVal * 35.0F));
               GlComponent8.applyAlt(matrixStack, RotationAxis.POSITIVE_Z.rotationDegrees(num * -fVal * 25.0F));
               break;
            case "Spin360":
               matrixStack.translate(0.0F, 0.06F * fVal2, -0.12F * fVal2);
               GlComponent8.applyAlt(matrixStack, RotationAxis.POSITIVE_X.rotationDegrees(-f * 360.0F));
               break;
            case "Slice":
               matrixStack.translate(num * -0.22F * fVal, 0.06F * fVal, -0.12F * fVal2);
               GlComponent8.applyAlt(matrixStack, RotationAxis.POSITIVE_Z.rotationDegrees(num * fVal * 45.0F));
               GlComponent8.applyAlt(matrixStack, RotationAxis.POSITIVE_X.rotationDegrees(-fVal * 42.0F));
               GlComponent8.applyAlt(matrixStack, RotationAxis.POSITIVE_Y.rotationDegrees(num * fVal * 20.0F));
               break;
            case "Stab":
               matrixStack.translate(num * -0.08F * fVal, -0.02F * fVal, -fVal * 0.42F);
               GlComponent8.applyAlt(matrixStack, RotationAxis.POSITIVE_X.rotationDegrees(-fVal * 28.0F));
               break;
            case "Push":
               matrixStack.translate(num * -0.1F * fVal, 0.02F * fVal, -fVal * 0.35F);
               GlComponent8.applyAlt(matrixStack, RotationAxis.POSITIVE_Y.rotationDegrees(num * -fVal * 22.0F));
               GlComponent8.applyAlt(matrixStack, RotationAxis.POSITIVE_X.rotationDegrees(-fVal * 18.0F));
               break;
            case "Bounce":
               matrixStack.translate(num * -0.1F * fVal2, fVal2 * 0.22F, -0.12F * fVal2);
               GlComponent8.applyAlt(matrixStack, RotationAxis.POSITIVE_X.rotationDegrees(-fVal2 * 36.0F));
               GlComponent8.applyAlt(matrixStack, RotationAxis.POSITIVE_Z.rotationDegrees(num * -fVal2 * 14.0F));
               break;
            case "Chop":
               matrixStack.translate(num * -0.06F * fVal, 0.2F * (1.0F - f) * fVal - 0.1F * fVal2, -0.16F * fVal);
               GlComponent8.applyAlt(matrixStack, RotationAxis.POSITIVE_X.rotationDegrees(-fVal * 95.0F));
               GlComponent8.applyAlt(matrixStack, RotationAxis.POSITIVE_Z.rotationDegrees(num * -fVal * 8.0F));
               break;
            case "Flick":
               float fVal3 = MathHelper.sin((float)Math.pow(f, 0.35) * (float) Math.PI);
               matrixStack.translate(num * -0.05F * fVal3, 0.03F * fVal3, -0.06F * fVal3);
               GlComponent8.applyAlt(matrixStack, RotationAxis.POSITIVE_Y.rotationDegrees(num * fVal3 * 38.0F));
               GlComponent8.applyAlt(matrixStack, RotationAxis.POSITIVE_X.rotationDegrees(-fVal3 * 30.0F));
               break;
            case "Whirl":
               matrixStack.translate(num * -0.1F * fVal2, 0.05F * fVal2, -0.2F * fVal2);
               GlComponent8.applyAlt(matrixStack, RotationAxis.POSITIVE_Z.rotationDegrees(num * f * 360.0F));
               GlComponent8.applyAlt(matrixStack, RotationAxis.POSITIVE_X.rotationDegrees(-fVal2 * 25.0F));
               break;
            case "Uppercut":
               matrixStack.translate(num * -0.12F * fVal, -0.18F * fVal2 + 0.3F * f * fVal, -0.14F * fVal);
               GlComponent8.applyAlt(matrixStack, RotationAxis.POSITIVE_X.rotationDegrees(fVal * 55.0F - fVal2 * 20.0F));
               GlComponent8.applyAlt(matrixStack, RotationAxis.POSITIVE_Z.rotationDegrees(num * fVal * 22.0F));
               break;
            case "Tap":
               matrixStack.translate(0.0F, -0.03F * fVal2, -0.05F * fVal2);
               GlComponent8.applyAlt(matrixStack, RotationAxis.POSITIVE_X.rotationDegrees(-fVal2 * 14.0F));
               break;
            default:
               return false;
         }

         return true;
      } else {
         return false;
      }
   }

   @Override
   public void apply(Hand hand, MatrixStack matrixStack) {
      if (this.check_36() && this.refNext.getBoolean()) {
         if (hand == Hand.MAIN_HAND) {
            if (this.mc.player != null && !this.mc.player.getStackInHand(hand).isEmpty()) {
               float fVal = this.refAux.getDoubleMain().floatValue();
               if (!this.mc.player.getStackInHand(hand).isIn(ItemTags.SWORDS)) {
                  fVal = Math.clamp(fVal, -65.0F, 65.0F);
               }

               matrixStack.translate(
                  this.refSub.getDoubleMain().floatValue(), this.refExtra.getDoubleMain().floatValue(), this.refCore.getDoubleMain().floatValue()
               );
               GlComponent8.applyAlt(matrixStack, RotationAxis.POSITIVE_X.rotationDegrees(fVal));
               GlComponent8.applyAlt(matrixStack, RotationAxis.POSITIVE_Y.rotationDegrees(this.ref_8.getDoubleMain().floatValue()));
               GlComponent8.applyAlt(matrixStack, RotationAxis.POSITIVE_Z.rotationDegrees(this.ref_9.getDoubleMain().floatValue()));
               float fVal2 = this.refMain.getDoubleMain().floatValue();
               matrixStack.scale(fVal2, fVal2, fVal2);
            }
         }
      }
   }
}
