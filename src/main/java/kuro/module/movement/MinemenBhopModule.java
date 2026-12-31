package kuro.module.movement;

import kuro.core.cfg.CfgComponent8;
import kuro.core.cfg.CfgComponent9;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent3;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gui.GuiComponent15;
import kuro.render.gui.GuiComponent18;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.math.Vec3d;

public final class MinemenBhopModule extends RegistryComponent4 {
   public static final double VALUE = 0.26;
   public static final double VALUEAlt = 0.985;
   public static final double VALUENext = 0.995;
   public static final double VALUEMain = 0.42;
   public final WorldComponent3<MinemenBhopModule.Mode> ref = new WorldComponent3<>(
      "Mode",
      "Bhop: automatic hops while moving. Long Jump: one big jump when you press space. Strafe: constant-speed movement straight from your keys",
      MinemenBhopModule.Mode.REF
   );
   public final WorldComponent10 refAlt = new WorldComponent10(
      "Bhop Speed", "Horizontal blocks per tick at takeoff (0.45 is about 9 blocks/s)", 0.45, 0.2, 2.0, 0.01
   );
   public final WorldComponent10 refNext = new WorldComponent10("Jump Speed", "Horizontal blocks per tick at takeoff", 1.0, 0.3, 4.0, 0.05);
   public final WorldComponent10 refMain = new WorldComponent10("Jump Height", "Upward motion at takeoff (vanilla jump is 0.42)", 0.6, 0.3, 1.5, 0.01);
   public final WorldComponent10 refSub = new WorldComponent10(
      "Hang Time", "Gravity given back each air tick, so you stay up longer (0 = vanilla)", 0.03, 0.0, 0.08, 0.005
   );
   public final WorldComponent10 refExtra = new WorldComponent10("Strafe Speed", "Horizontal blocks per tick (0.6 is about 12 blocks/s)", 0.6, 0.1, 3.0, 0.05);
   public final WorldComponent10 refCore = new WorldComponent10(
         "Air Control", "How hard your direction snaps to the keys while airborne (100 = instant)", 100.0, 0.0, 100.0, 5.0
      )
      .computeAlt("%");
   public final WorldComponent8 refAux = new WorldComponent8("Auto Jump", "Hop automatically while you move on the ground", true);
   public final WorldComponent10 ref_8 = new WorldComponent10(
      "Strafe Jump Height", "Upward motion of the automatic hop (vanilla jump is 0.42)", 0.42, 0.2, 1.0, 0.01
   );
   public final WorldComponent8 ref_9 = new WorldComponent8(
      "Instant Stop", "Stop dead on the ground when you release the keys (also kills knockback you take while idle)", false
   );
   public double value;

   public MinemenBhopModule() {
      super("Minemen Bhop", "Bhop, long jump and strafe speed that work with Minemen Disabler", RegistryMode.REF_11);
      this.refAlt.compute(() -> this.ref.getEnum() == MinemenBhopModule.Mode.REF);
      this.refNext.compute(() -> this.ref.getEnum() == MinemenBhopModule.Mode.REFAlt);
      this.refMain.compute(() -> this.ref.getEnum() == MinemenBhopModule.Mode.REFAlt);
      this.refSub.compute(() -> this.ref.getEnum() == MinemenBhopModule.Mode.REFAlt);
      this.refExtra.compute(() -> this.ref.getEnum() == MinemenBhopModule.Mode.REFNext);
      this.refCore.compute(() -> this.ref.getEnum() == MinemenBhopModule.Mode.REFNext);
      this.refAux.compute(() -> this.ref.getEnum() == MinemenBhopModule.Mode.REFNext);
      this.ref_8.compute(() -> this.ref.getEnum() == MinemenBhopModule.Mode.REFNext && this.refAux.getBoolean());
      this.ref_9.compute(() -> this.ref.getEnum() == MinemenBhopModule.Mode.REFNext);
      this.apply(this.ref, this.refAlt, this.refNext, this.refMain, this.refSub, this.refExtra, this.refCore, this.refAux, this.ref_8, this.ref_9);
   }

   @Override
   public void update() {
      this.value = 0.0;
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      MovementComponent3.apply(this);
   }

   @KuroEvent6
   public void apply(CfgComponent8 arg) {
      ClientPlayerEntity player2 = this.mc.player;
      if (player2 != null && this.mc.world != null && !player2.hasVehicle() && !player2.isSpectator()) {
         if (!GuiComponent18.matches(this.mc)) {
            if (!player2.isTouchingWater() && !player2.isInLava() && !player2.isClimbing()) {
               switch ((MinemenBhopModule.Mode)this.ref.getEnum()) {
                  case REF:
                     this.applyAlt(player2);
                     break;
                  case REFAlt:
                     this.applyNext(player2);
                     break;
                  case REFNext:
                     this.apply(player2);
               }
            } else {
               this.value = 0.0;
            }
         }
      }
   }

   public void apply(ClientPlayerEntity clientPlayerEntity) {
      Vec3d vec = clientPlayerEntity.getVelocity();
      boolean flag = clientPlayerEntity.isOnGround();
      if (!GuiComponent15.matches(clientPlayerEntity)) {
         if (this.ref_9.getBoolean() && flag) {
            clientPlayerEntity.setVelocity(0.0, vec.y, 0.0);
         }
      } else {
         double dVal = vec.y;
         if (flag && this.refAux.getBoolean() && !clientPlayerEntity.isSneaking()) {
            dVal = this.ref_8.getDoubleMain();
         }

         double dVal2 = flag ? 1.0 : this.refCore.getDoubleMain() / 100.0;
         clientPlayerEntity.setVelocity(
            GuiComponent15.computeVec3d(new Vec3d(vec.x, dVal, vec.z), this.refExtra.getDoubleMain(), dVal2, GuiComponent15.computeFloat(clientPlayerEntity))
         );
      }
   }

   public void applyAlt(ClientPlayerEntity clientPlayerEntity) {
      if (GuiComponent15.matches(clientPlayerEntity) && !clientPlayerEntity.isSneaking()) {
         double dVal = Math.toRadians(GuiComponent15.computeFloat(clientPlayerEntity));
         Vec3d vec = clientPlayerEntity.getVelocity();
         if (clientPlayerEntity.isOnGround()) {
            this.value = this.refAlt.getDoubleMain();
            clientPlayerEntity.setVelocity(-Math.sin(dVal) * this.value, 0.42, Math.cos(dVal) * this.value);
         } else {
            if (this.value <= 0.0) {
               this.value = Math.sqrt(vec.x * vec.x + vec.z * vec.z);
            }

            this.value = Math.max(0.26, this.value * 0.985);
            clientPlayerEntity.setVelocity(-Math.sin(dVal) * this.value, vec.y, Math.cos(dVal) * this.value);
         }
      } else {
         this.value = 0.0;
      }
   }

   public void applyNext(ClientPlayerEntity clientPlayerEntity) {
      Vec3d vec = clientPlayerEntity.getVelocity();
      if (clientPlayerEntity.isOnGround()) {
         this.value = 0.0;
         if (clientPlayerEntity.input.playerInput.jump() && GuiComponent15.matches(clientPlayerEntity)) {
            double dVal = Math.toRadians(GuiComponent15.computeFloat(clientPlayerEntity));
            this.value = this.refNext.getDoubleMain();
            clientPlayerEntity.setVelocity(-Math.sin(dVal) * this.value, this.refMain.getDoubleMain(), Math.cos(dVal) * this.value);
         }
      } else if (!(this.value <= 0.0)) {
         this.value *= 0.995;
         double dVal2 = vec.x;
         double dVal3 = vec.z;
         if (GuiComponent15.matches(clientPlayerEntity)) {
            double dVal4 = Math.toRadians(GuiComponent15.computeFloat(clientPlayerEntity));
            dVal2 = -Math.sin(dVal4) * this.value;
            dVal3 = Math.cos(dVal4) * this.value;
         }

         clientPlayerEntity.setVelocity(dVal2, vec.y + this.refSub.getDoubleMain(), dVal3);
      }
   }

   public enum Mode {
      REF,
      REFAlt,
      REFNext;
   }
}
