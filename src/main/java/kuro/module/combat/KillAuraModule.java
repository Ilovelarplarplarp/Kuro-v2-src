package kuro.module.combat;

import kuro.core.cfg.CfgComponent16;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent3;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.input.InputComponent11;
import kuro.input.InputComponent17;
import kuro.input.InputComponent4;
import kuro.input.InputComponent7;
import kuro.mixin.MinecraftClientAccessor2;
import kuro.module.combat.crystal.CrystalComponent2;
import kuro.module.combat.target.TargetComponent;
import kuro.module.combat.target.TargetComponent2;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gl.GlComponent5;
import kuro.render.gui.GuiComponent12;
import kuro.render.gui.GuiComponent18;
import kuro.render.gui.GuiComponent28;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.consume.UseAction;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class KillAuraModule extends RegistryComponent4 {
   public final WorldComponent3<KillAuraModule.Mode> ref = new WorldComponent3<>(
      "Attack Mode", "Attack timing: 1.8.9 CPS or 1.9+ Cooldown.", KillAuraModule.Mode.REF
   );
   public final WorldComponent10 refAlt = new WorldComponent10("Min CPS", "Minimum clicks per second in CPS mode.", 8.0, 1.0, 20.0, 0.5);
   public final WorldComponent10 refNext = new WorldComponent10("Max CPS", "Maximum clicks per second in CPS mode.", 12.0, 1.0, 20.0, 0.5);
   public final WorldComponent3<KillAuraModule.Mode5> refMain = new WorldComponent3<>(
      "Priority", "Target selection priority sorting.", KillAuraModule.Mode5.REF
   );
   public final WorldComponent10 refSub = new WorldComponent10("Range", "", 3.5, 1.0, 6.0, 0.1);
   public final WorldComponent10 refExtra = new WorldComponent10(
      "Look Range", "The range at which the client starts rotating to look at targets.", 4.5, 1.0, 8.0, 0.1
   );
   public final WorldComponent3<KillAuraModule.Mode3> refCore = new WorldComponent3<>("Autoblock Mode", "Autoblock mode for combat.", KillAuraModule.Mode3.REF);
   public final WorldComponent10 refAux = new WorldComponent10("Aim Speed", "Rotations interpolation speed.", 7.0, 0.1, 20.0, 0.1);
   public final WorldComponent8 ref_8 = new WorldComponent8("Mobs", "", false);
   public final WorldComponent8 ref_9 = new WorldComponent8("Auto Switch", "Swap to the best sword or axe before attacking.", true);
   public final WorldComponent8 ref_10 = new WorldComponent8("Swap Back", "Return to the original hotbar slot when idle.", true);
   public final WorldComponent10 ref_11 = new WorldComponent10("Wall Range", "How far it attacks a target you cannot see", 2.5, 1.0, 6.0, 0.1);
   public final WorldComponent8 ref_12 = new WorldComponent8("Crits", "", false);
   public final WorldComponent8 ref_13 = new WorldComponent8("Keep Sprint", "Keep sprinting velocity when attacking targets.", false);
   public final WorldComponent8 ref_14 = new WorldComponent8("Same Target", "Attack the shared target locked by other combat modules", false);
   public final WorldComponent8 ref_15 = new WorldComponent8("Web Check", "Skip targets standing inside cobwebs", true);
   public final WorldComponent3<GuiComponent28.Mode> ref_16 = new WorldComponent3<>(
      "Obstruction", "Skip targets covered by another hitbox (end crystals, boats, ...)", GuiComponent28.Mode.aAk
   );
   public final WorldComponent3<KillAuraModule.Mode4> ref_17 = new WorldComponent3<>(
      "Aim Mode", "Normal uses smooth-damp. ML Based uses a session-unique behavioral profile.", KillAuraModule.Mode4.REF
   );
   public final WorldComponent3<KillAuraModule.Mode2> ref_18 = new WorldComponent3<>(
      "Aim Point", "Method to select the target coordinate inside the hitbox.", KillAuraModule.Mode2.REF
   );
   public final WorldComponent8 ref_19 = new WorldComponent8("Auto F5", "Switch camera to third person when attacking.", false);
   public final WorldComponent8 ref_20 = new WorldComponent8("No Combat Delay", "Removes swing/hit click delay by resetting miss time.", false);
   public final InputComponent4 ref_21 = new InputComponent4();
   public static final MinecraftClient MC = MinecraftClient.getInstance();
   public static volatile LivingEntity livingEntity = null;
   public static volatile LivingEntity livingEntityAlt;
   public static volatile long longVal;
   public static final long LONGVAL = 250L;
   public boolean flag = false;
   public Perspective perspective = Perspective.FIRST_PERSON;
   public long longValAlt = 0L;
   public long longValNext = 0L;
   public int count = -1;
   public final TargetComponent ref_22 = new TargetComponent(this);
   public final TargetComponent2 ref_23 = new TargetComponent2(this);

   public static boolean matches(LivingEntity livingEntity) {
      if (livingEntity != null && livingEntity.isAlive()) {
         KillAuraModule killAuraModule = RegistryComponent.REF.compute(KillAuraModule.class);
         ClientPlayerEntity player2 = MC.player;
         if (killAuraModule != null && killAuraModule.check_36() && player2 != null && MC.world != null) {
            if (GuiComponent18.matches(MC)
               || player2.isDead()
               || player2.isGliding()
               || MC.interactionManager != null && MC.interactionManager.isBreakingBlock()
               || killAuraModule.matchesNext(player2)) {
               return false;
            } else if (killAuraModule.ref_23.matches(player2, livingEntity, killAuraModule.refExtra.getDoubleMain())
               && killAuraModule.ref_23.matchesAlt(player2, livingEntity, killAuraModule.refSub.getDoubleMain())
               && killAuraModule.matches(player2)
               && CrystalComponent2.matches(player2, livingEntity, killAuraModule.refSub.getDoubleMain())) {
               livingEntityAlt = livingEntity;
               longVal = System.currentTimeMillis();
               return true;
            } else {
               return false;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static LivingEntity getLivingEntity() {
      LivingEntity living = livingEntityAlt;
      if (living == null) {
         return null;
      }

      if (living.isAlive() && System.currentTimeMillis() - longVal <= 250L) {
         return living;
      }

      livingEntityAlt = null;
      return null;
   }

   public static void updateExtra() {
      livingEntityAlt = null;
   }

   public KillAuraModule() {
      super("KillAura", "attack enemy that come close", RegistryMode.REF);
      this.apply(
         this.ref,
         this.refAlt,
         this.refNext,
         this.refSub,
         this.refExtra,
         this.refAux,
         this.refMain,
         this.refCore,
         this.ref_8,
         this.ref_9,
         this.ref_10,
         this.ref_11,
         this.ref_18,
         this.ref_16,
         this.ref_15,
         this.ref_14,
         this.ref_19
      );
   }

   public float getFloat() {
      return this.refAux.getDoubleMain().floatValue();
   }

   public KillAuraModule.Mode3 get_14() {
      return this.refCore.getEnum();
   }

   @Override
   public void update() {
      this.ref_21.update();
      this.ref_22.update();
      this.longValAlt = System.currentTimeMillis();
      this.longValNext = 0L;
      this.count = -1;
   }

   @Override
   public void updateAlt() {
      InputComponent11.updateCore();
      if (MC.player != null) {
         this.ref_22.applySub(MC.player);
         if (this.count != -1) {
            GuiComponent12.applyAlt(this.count);
         }
      }

      this.count = -1;
      this.updateSub();
      livingEntity = null;
      livingEntityAlt = null;
      this.ref_22.update();
   }

   @KuroEvent6
   public void apply(CfgComponent16 arg) {
      if (this.check_36()) {
         ClientPlayerEntity player2 = MC.player;
         ClientWorld world2 = MC.world;
         if (player2 != null && world2 != null) {
            boolean flag2 = MC.interactionManager != null && MC.interactionManager.isBreakingBlock();
            boolean flag3 = this.matchesNext(player2);
            if (!GuiComponent18.matches(MC) && !flag2 && !flag3 && !player2.isGliding()) {
               if (this.ref_20.getBoolean()) {
                  ((MinecraftClientAccessor2)MC).setMissTime(0);
               }

               if (arg.get() == CfgComponent16.Mode.REF) {
                  LivingEntity living = getLivingEntity();
                  livingEntity = living != null ? living : this.ref_23.computeLivingEntity(player2, world2);
                  LivingEntity living2 = livingEntity;
                  boolean flag4 = living != null && living == living2;
                  if (living2 != null && this.ref_23.matches(player2, living2, this.refExtra.getDoubleMain())) {
                     this.ref_22.applyMain(player2);
                     float[] fValArr = this.ref_23.compute(player2, living2);
                     float[] fValArr2;
                     float fVal;
                     if (this.ref_17.getEnum() == KillAuraModule.Mode4.REFAlt) {
                        float[] fValArr3 = this.ref_21.computeAlt(fValArr[0], fValArr[1], player2.getYaw(), player2.getPitch());
                        fValArr2 = this.ref_23.compute(player2.getYaw(), player2.getPitch(), fValArr3[0], fValArr3[1]);
                        fVal = fValArr3[2] * this.getFloat();
                     } else {
                        fValArr2 = this.ref_23.compute(player2.getYaw(), player2.getPitch(), fValArr[0], fValArr[1]);
                        fVal = this.getFloat();
                     }

                     InputComponent11.apply(fValArr2[0], fValArr2[1], fVal);
                     boolean flag5 = false;
                     if (this.ref_23.matchesAlt(player2, living2, this.refSub.getDoubleMain()) && this.matches(player2)) {
                        if (this.ref_12.getBoolean() && !player2.isOnGround() && !this.matchesAlt(player2)) {
                           this.ref_22.apply(player2, false);
                           this.apply(true);
                           return;
                        }

                        float fVal2 = InputComponent11.getFloatAux();
                        float fVal3 = InputComponent11.getFloatSub();
                        float fVal4 = Math.abs(InputComponent11.computeFloat(fVal2, fValArr[0]));
                        float fVal5 = Math.abs(fVal3 - fValArr[1]);
                        boolean flag6 = fVal4 <= 10.0F && fVal5 <= 10.0F;
                        boolean flag7 = this.matches(player2, living2, this.refSub.getDoubleMain());
                        float fVal6 = InputComponent17.checkAlt() ? Math.abs(InputComponent11.computeFloat(fVal2, InputComponent17.getFloatAlt())) : 0.0F;
                        float fVal7 = InputComponent17.checkAlt() ? Math.abs(fVal3 - InputComponent17.getFloat()) : 0.0F;
                        boolean flag8 = fVal6 <= 25.0F && fVal7 <= 20.0F;
                        boolean flag9 = flag7 && flag8 && (flag4 || flag6);
                        if (flag9) {
                           if (this.refCore.getEnum() == KillAuraModule.Mode3.REFMain || this.refCore.getEnum() == KillAuraModule.Mode3.REFAlt) {
                              this.ref_22.applySub(player2);
                           }

                           if (this.ref_9.getBoolean()) {
                              this.apply(player2);
                           }

                           boolean flag10 = player2.isSprinting();
                           if (MC.interactionManager != null) {
                              MC.interactionManager.attackEntity(player2, living2);
                              GlComponent5.apply(player2, Hand.MAIN_HAND);
                           }

                           if (this.ref_13.getBoolean() && flag10) {
                              player2.setSprinting(true);
                           }

                           this.updateNext();
                           flag5 = true;
                           if (flag4) {
                              updateExtra();
                           }
                        }
                     }

                     this.ref_22.apply(player2, flag5);
                     this.apply(true);
                  } else {
                     this.ref_22.applySub(player2);
                     this.apply(false);
                     this.updateMain();
                  }
               }
            } else {
               if (player2 != null && this.ref_22.check()) {
                  this.ref_22.applySub(player2);
               }

               livingEntity = null;
            }
         } else {
            livingEntity = null;
         }
      }
   }

   public void apply(ClientPlayerEntity clientPlayerEntity) {
      int num = InputComponent7.getIntAlt();
      if (num != -1) {
         int num2 = GuiComponent12.getInt();
         if (num2 != num) {
            if (this.count == -1) {
               this.count = num2;
            }

            GuiComponent12.applyAlt(num);
         }
      }
   }

   public void updateMain() {
      if (this.ref_10.getBoolean() && this.count != -1) {
         if (System.currentTimeMillis() - this.longValAlt >= 300L) {
            GuiComponent12.applyAlt(this.count);
            this.count = -1;
         }
      }
   }

   public boolean matches(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity, double d) {
      if (!InputComponent17.checkAlt()) {
         return false;
      }

      Vec3d vec = clientPlayerEntity.getEyePos();
      Vec3d vec2 = computeVec3d(InputComponent17.getFloatAlt(), InputComponent17.getFloat());
      Box box = livingEntity.getBoundingBox().expand(0.12);
      return box.contains(vec) ? true : box.raycast(vec, vec.add(vec2.multiply(d))).isPresent();
   }

   public static Vec3d computeVec3d(float f, float g) {
      float fVal = (float)Math.toRadians(-f);
      float fVal2 = (float)Math.toRadians(-g);
      float fVal3 = MathHelper.cos(fVal - (float) Math.PI);
      float fVal4 = MathHelper.sin(fVal - (float) Math.PI);
      float fVal5 = -MathHelper.cos(fVal2);
      float fVal6 = MathHelper.sin(fVal2);
      return new Vec3d(fVal4 * fVal5, fVal6, fVal3 * fVal5);
   }

   public boolean matchesNext(ClientPlayerEntity clientPlayerEntity) {
      if (clientPlayerEntity.isUsingItem()) {
         UseAction useAction = clientPlayerEntity.getActiveItem().getItem().getUseAction(clientPlayerEntity.getActiveItem());
         if (useAction == UseAction.EAT || useAction == UseAction.DRINK) {
            return true;
         }
      }

      if (MC.options.useKey.isPressed()) {
         for (Hand hand : Hand.values()) {
            ItemStack stack = clientPlayerEntity.getStackInHand(hand);
            if (!stack.isEmpty()) {
               UseAction useAction2 = stack.getItem().getUseAction(stack);
               if (useAction2 == UseAction.EAT || useAction2 == UseAction.DRINK) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   public void apply(boolean bl) {
      if (!this.ref_19.getBoolean()) {
         if (this.flag) {
            this.updateSub();
         }
      } else {
         if (bl && !this.flag) {
            this.perspective = MC.options.getPerspective();
            MC.options.setPerspective(Perspective.THIRD_PERSON_BACK);
            this.flag = true;
         } else if (!bl && this.flag) {
            this.updateSub();
         }
      }
   }

   public void updateSub() {
      if (this.flag) {
         MC.options.setPerspective(this.perspective);
         this.flag = false;
      }
   }

   public boolean matches(ClientPlayerEntity clientPlayerEntity) {
      if (CrystalAuraModule.checkAlt()) {
         return false;
      } else if (CrystalAuraModule.checkMain()) {
         return false;
      } else if (this.ref.getEnum() == KillAuraModule.Mode.REFAlt) {
         int num = this.ref_9.getBoolean() ? InputComponent7.getIntAlt() : -1;
         return num != -1 ? InputComponent7.computeFloat(clientPlayerEntity, num) >= 1.0F : clientPlayerEntity.getAttackCooldownProgress(0.0F) >= 1.0F;
      } else {
         long longVal2 = System.currentTimeMillis();
         return longVal2 - this.longValAlt >= this.longValNext;
      }
   }

   public void updateNext() {
      long longVal2 = System.currentTimeMillis();
      this.longValAlt = longVal2;
      if (this.ref.getEnum() == KillAuraModule.Mode.REF) {
         double dVal = this.refAlt.getDoubleMain();
         double dVal2 = this.refNext.getDoubleMain();
         if (dVal > dVal2) {
            double dVal3 = dVal;
            dVal = dVal2;
            dVal2 = dVal3;
         }

         double dVal4 = dVal + Math.random() * (dVal2 - dVal);
         this.longValNext = (long)(1000.0 / Math.max(0.1, dVal4));
      }
   }

   public boolean matchesAlt(ClientPlayerEntity clientPlayerEntity) {
      return !clientPlayerEntity.isOnGround()
         && clientPlayerEntity.getVelocity().y < 0.0
         && !clientPlayerEntity.isClimbing()
         && !clientPlayerEntity.isTouchingWater()
         && !clientPlayerEntity.isInLava();
   }

   public WorldComponent3<KillAuraModule.Mode5> get() {
      return this.refMain;
   }

   public WorldComponent10 get_11() {
      return this.refSub;
   }

   public WorldComponent10 getCore() {
      return this.refExtra;
   }

   public WorldComponent10 getAlt() {
      return this.ref_11;
   }

   public WorldComponent8 get_13() {
      return this.ref_8;
   }

   public WorldComponent8 get_10() {
      return this.ref_14;
   }

   public WorldComponent8 getExtra() {
      return this.ref_15;
   }

   public WorldComponent3<GuiComponent28.Mode> get_15() {
      return this.ref_16;
   }

   public WorldComponent3<KillAuraModule.Mode2> getNext() {
      return this.ref_18;
   }

   public WorldComponent8 get_12() {
      return this.ref_12;
   }

   public WorldComponent8 getAux() {
      return this.ref_13;
   }

   public WorldComponent3<KillAuraModule.Mode4> getExt() {
      return this.ref_17;
   }

   public WorldComponent8 getSub() {
      return this.ref_19;
   }

   public WorldComponent8 getEx() {
      return this.ref_20;
   }

   public enum Mode {
      REF,
      REFAlt;
   }

   public enum Mode2 {
      REF,
      REFAlt,
      REFNext;
   }

   public enum Mode3 {
      REF,
      REFAlt,
      REFNext,
      REFMain,
      REFSub,
      REFExtra,
      REFCore,
      REFAux;
   }

   public enum Mode4 {
      REF,
      REFAlt;
   }

   public enum Mode5 {
      REF,
      REFAlt,
      REFNext;
   }
}
