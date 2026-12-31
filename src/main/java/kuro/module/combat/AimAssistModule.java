package kuro.module.combat;

import kuro.core.cfg.CfgComponent12;
import kuro.core.ref.RefComponent;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent11;
import kuro.core.world.WorldComponent3;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.module.misc.TeamsModule;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gl.GlComponent3;
import kuro.render.gui.GuiComponent18;
import kuro.render.gui.GuiComponent23;
import kuro.render.gui.GuiComponent9;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.world.World;

public final class AimAssistModule extends RegistryComponent4 {
   public final WorldComponent3<AimAssistModule.Mode5> ref = new WorldComponent3<>("Mode", "Aim assist algorithm mode", AimAssistModule.Mode5.REF);
   public final WorldComponent3<AimAssistModule.Mode2> refAlt = new WorldComponent3<>("Priority", "Target selection priority", AimAssistModule.Mode2.REF);
   public final WorldComponent3<AimAssistModule.Mode4> refNext = new WorldComponent3<>("Aim Point", "Hitbox height to aim at", AimAssistModule.Mode4.REF);
   public final WorldComponent10 refMain = new WorldComponent10("Range", "Maximum targeting reach in blocks", 4.5, 1.0, 6.0, 0.1);
   public final WorldComponent10 refSub = new WorldComponent10("FOV", "Targeting field of view limit in degrees", 90.0, 5.0, 360.0, 5.0);
   public final WorldComponent8 refExtra = new WorldComponent8("Click Only", "Only assist while holding attack button", false);
   public final WorldComponent8 refCore = new WorldComponent8("Weapon Only", "Only assist when holding a sword or axe", true).get();
   public final WorldComponent8 refAux = new WorldComponent8("Block Check", "Pause assistance when breaking blocks", true);
   public final WorldComponent8 ref_8 = new WorldComponent8("Mobs", "Target mobs in addition to players", false);
   public final WorldComponent8 ref_9 = new WorldComponent8("Same Target", "Aim the shared target locked by other combat modules", false);
   public final WorldComponent10 ref_10 = new WorldComponent10("Horizontal Speed", "Horizontal aim assist movement speed", 3.0, 0.1, 15.0, 0.1);
   public final WorldComponent10 ref_11 = new WorldComponent10("Vertical Speed", "Vertical aim assist movement speed", 2.0, 0.0, 15.0, 0.1);
   public final WorldComponent3<AimAssistModule.Mode3> ref_12 = new WorldComponent3<>(
      "FOV Scaling", "Speed attenuation curve near FOV boundary", AimAssistModule.Mode3.REFAlt
   );
   public final WorldComponent11 ref_13 = new WorldComponent11("Speed Curve", "Responsiveness against how fast you are moving the mouse");
   public final WorldComponent10 ref_14 = new WorldComponent10(
      "Curve Range", "Mouse movement in degrees per frame at which the speed curve reaches full strength", 4.0, 0.5, 180.0, 0.5
   );
   public final WorldComponent3<AimAssistModule.Mode> ref_15 = new WorldComponent3<>(
      "Anti-Pull Mode", "Handling manual mouse input opposing aim target", AimAssistModule.Mode.REFAlt
   );
   public final WorldComponent10 ref_16 = new WorldComponent10("Anti-Pull Damping", "Dampening multiplier when pulling away from target", 0.35, 0.0, 1.0, 0.05);
   public final WorldComponent8 ref_17 = new WorldComponent8("Require Movement", "Only assist when active physical mouse movement is detected", true);
   public final WorldComponent8 ref_18 = new WorldComponent8("Stop on Horz", "Stop horizontal assist when crosshair overlaps target width", false);
   public final WorldComponent8 ref_19 = new WorldComponent8("Stop on Vert", "Stop vertical assist when crosshair overlaps target height", false);
   public final WorldComponent8 ref_20 = new WorldComponent8("Aim Yaw", "Assist horizontal rotations", true);
   public final WorldComponent8 ref_21 = new WorldComponent8("Aim Pitch", "Assist vertical rotations", true);
   public final WorldComponent8 ref_22 = new WorldComponent8("Humanize Jitter", "Inject subtle GCD-aligned micro-movements to simulate sensor noise", false);
   public final WorldComponent10 ref_23 = new WorldComponent10("Jitter Intensity", "Magnitude of micro-jitter noise steps", 0.5, 0.1, 2.0, 0.1);
   public final WorldComponent10 ref_24 = new WorldComponent10("Sticky Horiz", "Horizontal magnetic sticky attraction strength", 4.0, 0.5, 10.0, 0.1);
   public final WorldComponent10 ref_25 = new WorldComponent10("Sticky Vert", "Vertical magnetic sticky attraction strength", 2.5, 0.0, 10.0, 0.1);
   public final WorldComponent10 ref_26 = new WorldComponent10(
      "Stickiness Lock", "Intensity of lock-on tracking when crosshair is centered", 0.8, 0.1, 1.0, 0.05
   );
   public final WorldComponent10 ref_27 = new WorldComponent10("Responsiveness", "Smoothing responsiveness for target position changes", 6.0, 1.0, 15.0, 0.5);
   public final WorldComponent10 ref_28 = new WorldComponent10("Sticky Falloff", "FOV radius where sticky magnetic force fades out", 30.0, 5.0, 180.0, 5.0);
   public final WorldComponent8 ref_29 = new WorldComponent8("Distance Scaling", "Scale stickiness based on distance to target", true);
   public final WorldComponent10 ref_30 = new WorldComponent10(
      "Mouse Threshold", "Mouse movement speed threshold to break sticky lock (0 = lock always)", 0.0, 0.0, 5.0, 0.1
   );
   public final WorldComponent8 ref_31 = new WorldComponent8("Sticky Yaw", "Enable horizontal sticky assistance", true);
   public final WorldComponent8 ref_32 = new WorldComponent8("Sticky Pitch", "Enable vertical sticky assistance", true);
   public long longVal = System.nanoTime();
   public float amount = 0.05F;
   public float amountAlt = 0.0F;
   public float amountNext = 0.0F;

   public AimAssistModule() {
      super("AimAssist", "Smoothly helps you aim at enemies", RegistryMode.REF);
      this.ref_10.compute(() -> this.ref.getEnum() == AimAssistModule.Mode5.REF);
      this.ref_11.compute(() -> this.ref.getEnum() == AimAssistModule.Mode5.REF);
      this.ref_12.compute(() -> this.ref.getEnum() == AimAssistModule.Mode5.REF);
      this.ref_13.compute(() -> this.ref.getEnum() == AimAssistModule.Mode5.REF);
      this.ref_14.compute(() -> this.ref.getEnum() == AimAssistModule.Mode5.REF);
      this.ref_15.compute(() -> this.ref.getEnum() == AimAssistModule.Mode5.REF);
      this.ref_16.compute(() -> this.ref.getEnum() == AimAssistModule.Mode5.REF && this.ref_15.getEnum() != AimAssistModule.Mode.REF);
      this.ref_17.compute(() -> this.ref.getEnum() == AimAssistModule.Mode5.REF);
      this.ref_18.compute(() -> this.ref.getEnum() == AimAssistModule.Mode5.REF);
      this.ref_19.compute(() -> this.ref.getEnum() == AimAssistModule.Mode5.REF);
      this.ref_20.compute(() -> this.ref.getEnum() == AimAssistModule.Mode5.REF);
      this.ref_21.compute(() -> this.ref.getEnum() == AimAssistModule.Mode5.REF);
      this.ref_22.compute(() -> this.ref.getEnum() == AimAssistModule.Mode5.REF);
      this.ref_23.compute(() -> this.ref.getEnum() == AimAssistModule.Mode5.REF && this.ref_22.getBoolean());
      this.ref_24.compute(() -> this.ref.getEnum() == AimAssistModule.Mode5.REFAlt);
      this.ref_25.compute(() -> this.ref.getEnum() == AimAssistModule.Mode5.REFAlt);
      this.ref_26.compute(() -> this.ref.getEnum() == AimAssistModule.Mode5.REFAlt);
      this.ref_27.compute(() -> this.ref.getEnum() == AimAssistModule.Mode5.REFAlt);
      this.ref_28.compute(() -> this.ref.getEnum() == AimAssistModule.Mode5.REFAlt);
      this.ref_29.compute(() -> this.ref.getEnum() == AimAssistModule.Mode5.REFAlt);
      this.ref_30.compute(() -> this.ref.getEnum() == AimAssistModule.Mode5.REFAlt);
      this.ref_31.compute(() -> this.ref.getEnum() == AimAssistModule.Mode5.REFAlt);
      this.ref_32.compute(() -> this.ref.getEnum() == AimAssistModule.Mode5.REFAlt);
      this.apply(
         this.ref,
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
         this.ref_14,
         this.ref_15,
         this.ref_16,
         this.ref_17,
         this.ref_18,
         this.ref_19,
         this.ref_20,
         this.ref_21,
         this.ref_22,
         this.ref_23,
         this.ref_24,
         this.ref_25,
         this.ref_26,
         this.ref_27,
         this.ref_28,
         this.ref_29,
         this.ref_30,
         this.ref_31,
         this.ref_32
      );
   }

   @Override
   public void update() {
      this.longVal = System.nanoTime();
      this.amountAlt = 0.0F;
      this.amountNext = 0.0F;
   }

   @KuroEvent6
   public void apply(CfgComponent12 arg) {
      if (arg.checkAlt() && this.check_36()) {
         ClientPlayerEntity player2 = this.mc.player;
         ClientWorld world2 = this.mc.world;
         if (player2 != null && world2 != null && !GuiComponent18.matches(this.mc)) {
            long longVal2 = System.nanoTime();
            this.amount = (float)(longVal2 - this.longVal) / 1.0E9F;
            if (this.amount > 0.05F) {
               this.amount = 0.05F;
            }

            if (this.amount < 0.001F) {
               this.amount = 0.001F;
            }

            this.longVal = longVal2;
            if (!this.refExtra.getBoolean() || this.check()) {
               if (!this.refAux.getBoolean() || this.mc.interactionManager == null || !this.mc.interactionManager.isBreakingBlock()) {
                  if (this.refCore.getBoolean()) {
                     boolean flag = player2.getMainHandStack().isIn(ItemTags.SWORDS) || player2.getMainHandStack().isIn(ItemTags.AXES);
                     if (!flag) {
                        return;
                     }
                  }

                  if (this.ref.getEnum() == AimAssistModule.Mode5.REF) {
                     this.apply(player2, world2, arg);
                  } else {
                     this.applyAlt(player2, world2, arg);
                  }
               }
            }
         }
      }
   }

   public void apply(ClientPlayerEntity clientPlayerEntity, World world, CfgComponent12 arg) {
      float fVal = this.getFloat();
      float fVal2 = this.mc.options.getInvertMouseX().getValue() ? -1.0F : 1.0F;
      float fVal3 = this.mc.options.getInvertMouseY().getValue() ? -1.0F : 1.0F;
      float fVal4 = this.computeFloat((float)(arg.getDoubleAlt() * fVal) * fVal2);
      float fVal5 = (float)(arg.getDouble() * fVal) * fVal3;
      float fVal6 = this.computeFloat(clientPlayerEntity.getYaw() + fVal4);
      float fVal7 = Math.clamp(clientPlayerEntity.getPitch() + fVal5, -90.0F, 90.0F);
      LivingEntity living = this.computeLivingEntity(clientPlayerEntity, world);
      if (living != null) {
         float[] fValArr = this.compute(clientPlayerEntity, living);
         float fVal8 = this.computeFloat(fValArr[0] - fVal6);
         float fVal9 = fValArr[1] - fVal7;
         double dVal = Math.hypot(fVal8, fVal9);
         float fVal10 = this.refSub.getDoubleMain().floatValue() / 2.0F;
         if (!(dVal > fVal10)) {
            double dVal2 = Math.min(1.0, dVal / fVal10);
            float fVal11 = 1.0F;
            switch ((AimAssistModule.Mode3)this.ref_12.getEnum()) {
               case REF:
                  fVal11 = (float)(1.0 - dVal2);
                  break;
               case REFAlt:
                  fVal11 = (float)(1.0 - (3.0 * dVal2 * dVal2 - 2.0 * dVal2 * dVal2 * dVal2));
                  break;
               case REFNext:
                  fVal11 = (float)Math.exp(-2.5 * dVal2);
            }

            double dVal3 = clientPlayerEntity.distanceTo(living);
            double dVal4 = living.getWidth();
            double dVal5 = living.getHeight();
            double dVal6 = Math.toDegrees(Math.atan2(dVal4 / 2.0, dVal3)) * 2.0;
            double dVal7 = Math.toDegrees(Math.atan2(dVal5 / 2.0, dVal3)) * 2.0;
            boolean flag = Math.abs(fVal8) < dVal6 / 2.0;
            boolean flag2 = Math.abs(fVal9) < dVal7 / 2.0;
            float fVal12 = 1.0F;
            double dVal8 = this.ref_14.getDoubleMain();
            if (dVal8 > 0.0) {
               double dVal9 = Math.hypot(fVal4, fVal5);
               double dVal10 = dVal9 / Math.max(0.001, this.amount) / 60.0;
               double dVal11 = this.ref_13.computeDouble(Math.min(dVal10 / dVal8, 1.0));
               fVal12 = (float)Math.max(0.35, dVal11);
               if (dVal9 < 1.0E-4) {
                  fVal12 = 1.0F;
               }
            }

            float fVal13 = this.ref_10.getDoubleMain().floatValue() * fVal11 * fVal12;
            float fVal14 = this.ref_11.getDoubleMain().floatValue() * fVal11 * fVal12;
            if (this.ref_18.getBoolean() && flag) {
               fVal13 = 0.0F;
            }

            if (this.ref_19.getBoolean() && flag2) {
               fVal14 = 0.0F;
            }

            if (!this.ref_20.getBoolean()) {
               fVal13 = 0.0F;
            }

            if (!this.ref_21.getBoolean()) {
               fVal14 = 0.0F;
            }

            double dVal12 = Math.hypot(fVal4, fVal5);
            boolean flag3 = dVal12 > 1.0E-4;
            if (!this.ref_17.getBoolean() || flag3) {
               float fVal15 = 1.0F;
               float fVal16 = 1.0F;
               if (flag3 && this.ref_15.getEnum() != AimAssistModule.Mode.REF) {
                  float fVal17 = this.ref_16.getDoubleMain().floatValue();
                  if (this.ref_15.getEnum() == AimAssistModule.Mode.REFNext) {
                     if (Math.signum(fVal4) != 0.0F && Math.signum(fVal4) != Math.signum(fVal8)) {
                        fVal15 = fVal17;
                     }

                     if (Math.signum(fVal5) != 0.0F && Math.signum(fVal5) != Math.signum(fVal9)) {
                        fVal16 = fVal17;
                     }
                  } else if (this.ref_15.getEnum() == AimAssistModule.Mode.REFAlt) {
                     double dVal13 = Math.hypot(fVal8, fVal9);
                     if (dVal13 > 0.001) {
                        double dVal14 = (fVal4 * fVal8 + fVal5 * fVal9) / (dVal12 * dVal13);
                        if (dVal14 < 0.0) {
                           double dVal15 = 1.0 + dVal14;
                           float fVal18 = (float)(dVal15 * (1.0 - fVal17) + fVal17);
                           fVal15 = fVal18;
                           fVal16 = fVal18;
                        }
                     }
                  }
               }

               float fVal19 = fVal8 * fVal13 * fVal15 * this.amount;
               float fVal20 = fVal9 * fVal14 * fVal16 * this.amount;
               float fVal21 = fVal13 * 45.0F * this.amount;
               float fVal22 = fVal14 * 45.0F * this.amount;
               fVal19 = Math.clamp(fVal19, -fVal21, fVal21);
               fVal20 = Math.clamp(fVal20, -fVal22, fVal22);
               long[] longValArr = this.compute(fVal19, fVal20, fVal, fVal2, fVal3);
               long longVal2 = longValArr[0];
               long longVal3 = longValArr[1];
               if (this.ref_22.getBoolean() && (longVal2 != 0L || longVal3 != 0L || !this.ref_17.getBoolean())) {
                  double dVal16 = System.currentTimeMillis() * 0.003;
                  float fVal23 = this.ref_23.getDoubleMain().floatValue();
                  double dVal17 = Math.sin(dVal16 * 1.7) * Math.cos(dVal16 * 0.9) * fVal23;
                  double dVal18 = Math.cos(dVal16 * 1.4) * Math.sin(dVal16 * 1.1) * fVal23;
                  longVal2 += Math.round(dVal17);
                  longVal3 += Math.round(dVal18);
               }

               arg.apply(arg.getDoubleAlt() + longVal2);
               arg.applyAlt(arg.getDouble() + longVal3);
            }
         }
      }
   }

   public void applyAlt(ClientPlayerEntity clientPlayerEntity, World world, CfgComponent12 arg) {
      float fVal = this.getFloat();
      float fVal2 = this.mc.options.getInvertMouseX().getValue() ? -1.0F : 1.0F;
      float fVal3 = this.mc.options.getInvertMouseY().getValue() ? -1.0F : 1.0F;
      float fVal4 = this.computeFloat((float)(arg.getDoubleAlt() * fVal) * fVal2);
      float fVal5 = (float)(arg.getDouble() * fVal) * fVal3;
      float fVal6 = this.computeFloat(clientPlayerEntity.getYaw() + fVal4);
      float fVal7 = Math.clamp(clientPlayerEntity.getPitch() + fVal5, -90.0F, 90.0F);
      LivingEntity living = this.computeLivingEntity(clientPlayerEntity, world);
      if (living != null) {
         float[] fValArr = this.compute(clientPlayerEntity, living);
         float fVal8 = this.computeFloat(fValArr[0] - fVal6);
         float fVal9 = fValArr[1] - fVal7;
         double dVal = Math.hypot(fVal8, fVal9);
         float fVal10 = this.ref_28.getDoubleMain().floatValue();
         if (!(dVal > fVal10)) {
            double dVal2 = dVal / fVal10;
            float fVal11 = (float)(1.0 - (3.0 * dVal2 * dVal2 - 2.0 * dVal2 * dVal2 * dVal2));
            double dVal3 = 1.0;
            if (this.ref_29.getBoolean()) {
               double dVal4 = clientPlayerEntity.distanceTo(living);
               dVal3 = Math.max(0.4, Math.min(1.2, 3.5 / Math.max(1.0, dVal4)));
            }

            double dVal5 = Math.max(0.0, 1.0 - dVal / 8.0) * this.ref_26.getDoubleMain();
            double dVal6 = Math.hypot(fVal4, fVal5) / Math.max(0.001, this.amount);
            double dVal7 = 1.0;
            float fVal12 = this.ref_30.getDoubleMain().floatValue();
            if (fVal12 > 0.0F && dVal6 > fVal12 * 20.0) {
               double dVal8 = (dVal6 - fVal12 * 20.0) / (fVal12 * 40.0);
               dVal7 = Math.max(0.1, 1.0 - Math.min(0.9, dVal8));
            }

            double dVal9 = this.ref_27.getDoubleMain();
            double dVal10 = 1.0 - Math.exp(-dVal9 * this.amount);
            float fVal13 = (float)(this.ref_24.getDoubleMain() * fVal11 * dVal3 * (1.0 + dVal5) * dVal7 * dVal10);
            float fVal14 = (float)(this.ref_25.getDoubleMain() * fVal11 * dVal3 * (1.0 + dVal5) * dVal7 * dVal10);
            if (!this.ref_31.getBoolean()) {
               fVal13 = 0.0F;
            }

            if (!this.ref_32.getBoolean()) {
               fVal14 = 0.0F;
            }

            float fVal15 = fVal8 * fVal13;
            float fVal16 = fVal9 * fVal14;
            float fVal17 = fVal13 * 45.0F * this.amount;
            float fVal18 = fVal14 * 45.0F * this.amount;
            fVal15 = Math.clamp(fVal15, -fVal17, fVal17);
            fVal16 = Math.clamp(fVal16, -fVal18, fVal18);
            long[] longValArr = this.compute(fVal15, fVal16, fVal, fVal2, fVal3);
            arg.apply(arg.getDoubleAlt() + longValArr[0]);
            arg.applyAlt(arg.getDouble() + longValArr[1]);
         }
      }
   }

   public long[] compute(float f, float g, float h, float i, float j) {
      if (h <= 1.0E-5F) {
         return new long[]{0L, 0L};
      }

      this.amountAlt += f / h * i;
      this.amountNext += g / h * j;
      long longVal2 = (long)this.amountAlt;
      long longVal3 = (long)this.amountNext;
      this.amountAlt -= (float)longVal2;
      this.amountNext -= (float)longVal3;
      return new long[]{longVal2, longVal3};
   }

   public float getFloat() {
      double dVal = (Double)this.mc.options.getMouseSensitivity().getValue() * 0.6 + 0.2;
      double dVal2 = dVal * dVal * dVal * 8.0;
      boolean flag = this.mc.options.getPerspective().isFirstPerson() && this.mc.player != null && this.mc.player.isUsingSpyglass();
      return (float)(dVal2 * (flag ? 0.01875 : 0.15));
   }

   public boolean matches(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity) {
      if (livingEntity.isRemoved() || livingEntity.deathTime > 5 || livingEntity == clientPlayerEntity || livingEntity == this.mc.getCameraEntity()) {
         return false;
      }

      if (!(livingEntity instanceof PlayerEntity) && !this.ref_8.getBoolean()) {
         return false;
      }

      if (livingEntity instanceof PlayerEntity player2) {
         if (player2.isCreative() || player2.isSpectator()) {
            return false;
         }

         if (RefComponent.REF.matches(player2.getGameProfile().name())) {
            return false;
         }

         TeamsModule teamsModule = RegistryComponent.REF.compute(TeamsModule.class);
         if (teamsModule != null && teamsModule.matches(player2)) {
            return false;
         }
      }

      double dVal = clientPlayerEntity.distanceTo(livingEntity);
      boolean flag = clientPlayerEntity.canSee(livingEntity);
      double dVal2 = this.refMain.getDoubleMain();
      if (!(dVal > dVal2) && flag) {
         float[] fValArr = this.compute(clientPlayerEntity, livingEntity);
         float fVal = this.computeFloat(fValArr[0] - clientPlayerEntity.getYaw());
         float fVal2 = fValArr[1] - clientPlayerEntity.getPitch();
         double dVal3 = Math.hypot(fVal, fVal2);
         return dVal3 <= this.refSub.getDoubleMain() / 2.0;
      } else {
         return false;
      }
   }

   public LivingEntity computeLivingEntity(ClientPlayerEntity clientPlayerEntity, World world) {
      if (this.ref_9.getBoolean() && GuiComponent23.getEntity() instanceof LivingEntity living && this.matches(clientPlayerEntity, living)) {
         GuiComponent23.apply(living);
         return living;
      }

      LivingEntity living2 = null;
      double dVal = Double.MAX_VALUE;

      for (LivingEntity living3 : GuiComponent9.getList()) {
         if (this.matches(clientPlayerEntity, living3) && !AntiBotModule.matches(living3)) {
            if (this.refAlt.getEnum() == AimAssistModule.Mode2.REF) {
               double dVal2 = clientPlayerEntity.distanceTo(living3);
               if (dVal2 < dVal) {
                  dVal = dVal2;
                  living2 = living3;
               }
            } else if (this.refAlt.getEnum() == AimAssistModule.Mode2.REFAlt) {
               float[] fValArr = this.compute(clientPlayerEntity, living3);
               float fVal = this.computeFloat(fValArr[0] - clientPlayerEntity.getYaw());
               float fVal2 = fValArr[1] - clientPlayerEntity.getPitch();
               double dVal3 = Math.hypot(fVal, fVal2);
               if (dVal3 < dVal) {
                  dVal = dVal3;
                  living2 = living3;
               }
            }
         }
      }

      if (living2 != null) {
         GuiComponent23.apply(living2);
      }

      return living2;
   }

   public float computeFloat(float f) {
      return (f % 360.0F + 540.0F) % 360.0F - 180.0F;
   }

   public boolean check() {
      try {
         if (this.mc.options != null && this.mc.options.attackKey != null && this.mc.options.attackKey.isPressed()) {
            return true;
         }

         if (GlComponent3.computeInt(this.mc.getWindow().getHandle(), 0) == 1) {
            return true;
         }
      } catch (Throwable err) {
      }

      try {
         if (this.mc.getWindow() != null) {
            return GlComponent3.computeInt(this.mc.getWindow().getHandle(), 0) == 1;
         }
      } catch (Throwable err2) {
      }

      return false;
   }

   public float[] compute(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity) {
      double dVal = livingEntity.getX() - clientPlayerEntity.getX();
      double dVal2 = livingEntity.getZ() - clientPlayerEntity.getZ();

      double dVal3 = switch ((AimAssistModule.Mode4)this.refNext.getEnum()) {
         case REF -> livingEntity.getY() + livingEntity.getStandingEyeHeight();
         default -> livingEntity.getY() + livingEntity.getStandingEyeHeight() / 2.0;
         case REFNext -> livingEntity.getY() + 0.1;
      } - (clientPlayerEntity.getY() + clientPlayerEntity.getStandingEyeHeight());
      float fVal = (float)Math.toDegrees(Math.atan2(dVal2, dVal)) - 90.0F;
      float fVal2 = (float)(-Math.toDegrees(Math.atan2(dVal3, Math.hypot(dVal, dVal2))));
      return new float[]{fVal, fVal2};
   }

   public WorldComponent3<AimAssistModule.Mode4> get() {
      return this.refNext;
   }

   public enum Mode {
      REF,
      REFAlt,
      REFNext;
   }

   public enum Mode2 {
      REF,
      REFAlt;
   }

   public enum Mode3 {
      REF,
      REFAlt,
      REFNext;
   }

   public enum Mode4 {
      REF,
      REFAlt,
      REFNext;
   }

   public enum Mode5 {
      REF,
      REFAlt;
   }
}
