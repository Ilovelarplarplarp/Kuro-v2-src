package kuro.core.util;

import kuro.core.data.DataComponent17;
import kuro.core.io.IoComponent11;
import kuro.core.io.IoComponent12;
import kuro.core.pool.Scaffold;
import kuro.core.world.WorldComponent3;
import kuro.core.world.WorldComponent8;
import kuro.input.InputComponent11;
import kuro.input.InputComponent12;
import kuro.input.InputComponent6;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.PlayerInput;

public class StrafeFixModule extends RegistryComponent4 implements IoComponent11.Contract {
   public static final float AMOUNT = (float) (Math.PI / 180.0);
   public static StrafeFixModule ref;
   public static PlayerInput playerInput = PlayerInput.DEFAULT;
   public static boolean flag = false;
   public static StrafeFixModule.Mode refAlt = null;
   public final WorldComponent3<StrafeFixModule.Mode> refNext = new WorldComponent3<>(
      "Move Correction",
      "NONE: no correction. SILENT: keep walking where you look. STRICT: movement follows the spoofed rotation. CHANGE_LOOK: the real view follows the aim, no correction needed.",
      StrafeFixModule.Mode.REFAlt
   );
   public final WorldComponent8 refMain = new WorldComponent8("Sprint Fix", "Keeps sprint alive when SILENT rewrites forward into a strafe.", true);

   public StrafeFixModule() {
      super("StrafeFix", "Fixes your walk direction when looking around silently", RegistryMode.REFNext);
      this.refMain.compute(() -> this.refNext.getEnum() == StrafeFixModule.Mode.REFAlt);
      this.apply(this.refNext, this.refMain);
      ref = this;
      IoComponent11.apply(this);
      this.applyExt(true);
   }

   public static StrafeFixModule get() {
      if (ref == null && RegistryComponent.REF != null) {
         ref = RegistryComponent.REF.compute(StrafeFixModule.class);
      }

      return ref;
   }

   public static StrafeFixModule.Mode getAlt() {
      if (refAlt != null) {
         return refAlt;
      } else {
         StrafeFixModule strafeFixModule = get();
         if (strafeFixModule != null && strafeFixModule.check_36()) {
            StrafeFixModule.Mode mode = strafeFixModule.refNext.getEnum();
            return mode == StrafeFixModule.Mode.REFNext && check() ? StrafeFixModule.Mode.REFAlt : mode;
         } else {
            return StrafeFixModule.Mode.REF;
         }
      }
   }

   public static boolean check() {
      Scaffold scaffold = RegistryComponent.REF == null ? null : RegistryComponent.REF.compute(Scaffold.class);
      return scaffold != null && scaffold.check_36() && DataComponent17.check();
   }

   public static void apply(StrafeFixModule.Mode arg) {
      refAlt = arg;
   }

   public static void updateNext() {
      refAlt = null;
   }

   public static boolean checkSub() {
      float[] fValArr = InputComponent6.get();
      if (fValArr == null) {
         return false;
      }

      MinecraftClient minecraftClient = MinecraftClient.getInstance();
      return minecraftClient.player == null ? false : Math.abs(InputComponent11.computeFloat(fValArr[0], minecraftClient.player.getYaw())) > 0.05F;
   }

   public static float getFloatAlt() {
      float[] fValArr = InputComponent6.get();
      if (fValArr != null) {
         return fValArr[0];
      } else {
         return InputComponent12.check() ? InputComponent12.getFloat() : InputComponent11.getFloatAux();
      }
   }

   public static float getFloat() {
      float[] fValArr = InputComponent6.get();
      if (fValArr != null) {
         return fValArr[1];
      } else {
         return InputComponent12.check() ? InputComponent12.getFloatAlt() : InputComponent11.getFloatSub();
      }
   }

   public static boolean checkAux() {
      StrafeFixModule.Mode mode = getAlt();
      return (mode == StrafeFixModule.Mode.REFAlt || mode == StrafeFixModule.Mode.REFNext) && checkSub();
   }

   public static boolean checkEx() {
      return getAlt() == StrafeFixModule.Mode.REFMain && checkSub();
   }

   public static float getFloatNext() {
      MinecraftClient minecraftClient = MinecraftClient.getInstance();
      return minecraftClient.player != null && checkSub() ? InputComponent11.computeFloat(getFloatAlt(), minecraftClient.player.getYaw()) : 0.0F;
   }

   @Override
   public float computeFloat(float f) {
      return !checkAux() && !this.checkExt() ? f : getFloatAlt();
   }

   @Override
   public PlayerInput computePlayerInput(PlayerInput playerInput) {
      StrafeFixModule.playerInput = playerInput;
      return playerInput;
   }

   @Override
   public boolean checkMain() {
      return this.check_36() && this.refMain.getBoolean() && flag;
   }

   @Override
   public boolean checkAlt() {
      return playerInput.forward() && !playerInput.backward();
   }

   @Override
   public boolean checkNext() {
      return this.check_36() && this.refMain.getBoolean();
   }

   @Override
   public boolean checkExt() {
      return checkEx();
   }

   @Override
   public boolean checkExtra() {
      return this.check_36();
   }

   @Override
   public void apply(ClientPlayerEntity clientPlayerEntity) {
      if (clientPlayerEntity != null) {
         if (this.checkExt()) {
            float fVal = getFloatAlt();
            float fVal2 = Math.clamp(getFloat(), -90.0F, 90.0F);
            clientPlayerEntity.setYaw(fVal);
            clientPlayerEntity.headYaw = fVal;
            clientPlayerEntity.setPitch(fVal2);
            if (IoComponent12.checkMain()) {
               IoComponent12.apply(fVal, fVal2);
            }
         } else if (getAlt() == StrafeFixModule.Mode.REFAlt && checkSub()) {
            IoComponent11.apply(getFloatNext());
         } else {
            flag = false;
         }
      }
   }

   @Override
   public void apply(boolean bl) {
      flag = bl;
   }

   @Override
   public void updateAlt() {
      playerInput = PlayerInput.DEFAULT;
      flag = false;
   }

   public enum Mode {
      REF,
      REFAlt,
      REFNext,
      REFMain;
   }
}
