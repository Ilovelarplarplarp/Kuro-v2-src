package kuro.module.combat;

import java.util.List;
import kuro.core.cfg.CfgComponent16;
import kuro.core.cfg.CfgComponent22;
import kuro.core.cfg.CfgComponent9;
import kuro.core.ref.RefComponent;
import kuro.core.world.WorldComponent;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent3;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.input.InputComponent11;
import kuro.input.InputComponent17;
import kuro.input.InputComponent2;
import kuro.mixin.MinecraftClientAccessor2;
import kuro.module.combat.aim.AimComponent;
import kuro.module.misc.MiscComponent;
import kuro.module.misc.TeamsModule;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gui.GuiComponent12;
import kuro.render.gui.GuiComponent16;
import kuro.render.gui.GuiComponent18;
import kuro.render.gui.GuiComponent28;
import kuro.render.gui.GuiComponent3;
import kuro.render.gui.GuiComponent7;
import kuro.render.gui.TargetfilterModule;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.EnderPearlItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public final class GrappleModule extends RegistryComponent4 {
   public final WorldComponent3<GrappleModule.Mode2> ref = new WorldComponent3<>(
      "Mode", "Trigger throws on a key press. Manual silently redirects your pearl throw.", GrappleModule.Mode2.REF
   );
   public final WorldComponent3<AimComponent.Mode> refAlt = new WorldComponent3<>(
      "Target Point", "Where on the target the pearl should land.", AimComponent.Mode.REFAlt
   );
   public final WorldComponent10 refNext = new WorldComponent10("Range", 8.0, 48.0, 96.0, 1.0);
   public final WorldComponent10 refMain = new WorldComponent10("FOV", 10.0, 120.0, 360.0, 5.0);
   public final WorldComponent10 refSub = new WorldComponent10("Prediction", 0.0, 1.0, 2.0, 0.1);
   public final WorldComponent8 refExtra = new WorldComponent8("Auto Switch", "Swap to a pearl in your hotbar when needed", true);
   public final WorldComponent8 refCore = new WorldComponent8("Switch Back", "Return to the previous hotbar slot after throwing", true);
   public final WorldComponent8 refAux = new WorldComponent8("Silent Aim", "Aim without moving your camera", true);
   public final WorldComponent8 ref_8 = new WorldComponent8("Manual Requires Pearl", "Manual mode only intercepts when a pearl is already in a hand", true);
   public final WorldComponent8 ref_9 = new WorldComponent8("Target Players", true);
   public final WorldComponent8 ref_10 = new WorldComponent8("Target Mobs", true);
   public final WorldComponent ref_11 = new WorldComponent("Activate Key", -1);
   public GrappleModule.Mode ref_12 = GrappleModule.Mode.REF;
   public LivingEntity livingEntity;
   public Hand hand = Hand.MAIN_HAND;
   public int count = -1;
   public int countAlt = 0;
   public boolean flag = false;
   public boolean flagAlt = false;
   public boolean flagNext = false;

   public GrappleModule() {
      super("Grapple", "Silently throws an ender pearl so it lands on a target", RegistryMode.REF);
      this.ref_11.compute(() -> this.ref.getEnum() == GrappleModule.Mode2.REF);
      this.ref_8.compute(() -> this.ref.getEnum() == GrappleModule.Mode2.REFAlt);
      this.refCore.compute(this.refExtra::getBoolean);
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
         this.ref_11
      );
   }

   @Override
   public void updateAlt() {
      this.updateSub();
      this.updateNext();
      InputComponent11.updateCore();
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (arg.checkNext()) {
         if (this.mc.player == null || this.mc.world == null) {
            this.updateNext();
         } else if (this.ref_12 != GrappleModule.Mode.REF && GuiComponent18.matches(this.mc)) {
            this.updateNext();
         } else if (this.ref_12 == GrappleModule.Mode.REFMain) {
            this.countAlt++;
            if (this.countAlt >= 2) {
               this.updateNext();
            }
         } else if (this.ref_12 != GrappleModule.Mode.REF) {
            this.countAlt++;
            if (this.countAlt > 25) {
               this.updateNext();
            }
         } else if (GuiComponent18.matches(this.mc)) {
            this.flagAlt = GuiComponent3.matchesAlt(this.ref_11.getInteger());
         } else if (this.ref.getEnum() == GrappleModule.Mode2.REF) {
            boolean flag2 = GuiComponent3.matchesAlt(this.ref_11.getInteger());
            if (flag2 && !this.flagAlt) {
               LivingEntity living = this.getLivingEntity();
               if (living != null) {
                  this.matches(living);
               }
            }

            this.flagAlt = flag2;
         }
      }
   }

   @KuroEvent6
   public void apply(CfgComponent16 arg) {
      if (arg.get() == CfgComponent16.Mode.REF) {
         if (this.mc.player != null && this.mc.world != null) {
            if (this.ref_12 == GrappleModule.Mode.REFAlt || this.ref_12 == GrappleModule.Mode.REFNext) {
               if (!this.matchesAlt(this.livingEntity)) {
                  this.updateNext();
               } else {
                  AimComponent.Entry3 entry3 = AimComponent.compute(this.livingEntity, this.refAlt.getEnum(), this.refSub.getDoubleMain());
                  if (entry3 == null) {
                     if (this.ref_12 == GrappleModule.Mode.REFNext) {
                        this.updateNext();
                     }
                  } else if (this.ref_12 == GrappleModule.Mode.REFAlt) {
                     this.applyAlt(entry3);
                     this.ref_12 = GrappleModule.Mode.REFNext;
                     this.countAlt = 0;
                  } else {
                     this.apply(entry3);
                  }
               }
            }
         }
      }
   }

   @KuroEvent6
   public void apply(CfgComponent22 arg) {
      if (!arg.checkSub() && this.check_36() && !this.flagNext && this.ref.getEnum() == GrappleModule.Mode2.REFAlt) {
         if (this.mc.player != null && this.mc.world != null && !GuiComponent18.matches(this.mc)) {
            if (this.mc.options.useKey.isPressed()) {
               if (this.ref_12 != GrappleModule.Mode.REF) {
                  if (this.check()) {
                     arg.check();
                  }
               } else if (((MinecraftClientAccessor2)this.mc).getRightClickDelay() <= 0) {
                  if (!this.mc.player.getItemCooldownManager().isCoolingDown(new ItemStack(Items.ENDER_PEARL))) {
                     if (!this.ref_8.getBoolean() || this.check()) {
                        LivingEntity living = this.getLivingEntity();
                        if (living != null) {
                           AimComponent.Entry3 entry3 = AimComponent.compute(living, this.refAlt.getEnum(), this.refSub.getDoubleMain());
                           if (entry3 != null) {
                              if (this.matches(living)) {
                                 arg.check();
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public boolean matches(LivingEntity livingEntity) {
      if (this.mc.player == null || this.mc.world == null) {
         return false;
      }

      if (livingEntity.isAlive() && !livingEntity.isRemoved()) {
         if (this.mc.player.getItemCooldownManager().isCoolingDown(new ItemStack(Items.ENDER_PEARL))) {
            return false;
         }

         Hand hand2 = Hand.MAIN_HAND;
         int num = -1;
         int num2 = GuiComponent12.getInt();
         boolean flag2 = this.mc.player.getMainHandStack().getItem() instanceof EnderPearlItem;
         boolean flag3 = this.mc.player.getOffHandStack().getItem() instanceof EnderPearlItem;
         if (!flag2) {
            if (flag3) {
               hand2 = Hand.OFF_HAND;
            } else {
               if (!this.refExtra.getBoolean()) {
                  return false;
               }

               num = GuiComponent16.computeIntNext(itemStack -> itemStack.getItem() instanceof EnderPearlItem);
               if (num == -1) {
                  return false;
               }

               if (num != num2) {
                  this.count = num2;
                  this.flag = true;
                  GuiComponent12.applyAlt(num);
               }
            }
         }

         this.livingEntity = livingEntity;
         this.hand = hand2;
         this.ref_12 = GrappleModule.Mode.REFAlt;
         this.countAlt = 0;
         MiscComponent.flag = true;
         return true;
      } else {
         return false;
      }
   }

   public void applyAlt(AimComponent.Entry3 arg) {
      if (this.mc.player != null) {
         float fVal = arg.amountAltAlt();
         float fVal2 = Math.clamp(arg.getFloat(), -90.0F, 90.0F);
         if (this.refAux.getBoolean()) {
            InputComponent11.apply(fVal, fVal2, 10.0F, 20);
         } else {
            this.mc.player.setYaw(fVal);
            this.mc.player.setPitch(fVal2);
            this.mc.player.lastYaw = fVal;
            this.mc.player.lastPitch = fVal2;
         }
      }
   }

   public void apply(AimComponent.Entry3 arg) {
      if (this.mc.player != null && this.mc.interactionManager != null) {
         this.applyAlt(arg);
         InputComponent17.apply(arg.amountAltAlt(), Math.clamp(arg.getFloat(), -90.0F, 90.0F), true);
         this.flagNext = true;

         try {
            if (this.hand == Hand.OFF_HAND) {
               this.updateMain();
            } else {
               GuiComponent7.update();
            }
         } finally {
            this.flagNext = false;
            InputComponent17.update();
         }

         this.livingEntity = null;
         this.ref_12 = GrappleModule.Mode.REFMain;
         this.countAlt = 0;
      } else {
         this.updateNext();
      }
   }

   public void updateMain() {
      if (this.mc.player != null && this.mc.interactionManager != null) {
         HitResult hitResult = this.mc.crosshairTarget;
         if (hitResult == null || hitResult.getType() != Type.MISS) {
            Vec3d vec = this.mc.player.getEyePos();
            this.mc.crosshairTarget = BlockHitResult.createMissed(vec, this.mc.player.getHorizontalFacing(), BlockPos.ofFloored(vec));
         }

         try {
            this.mc.interactionManager.interactItem(this.mc.player, Hand.OFF_HAND);
         } finally {
            if (hitResult != null) {
               this.mc.crosshairTarget = hitResult;
            }
         }
      }
   }

   public LivingEntity getLivingEntity() {
      if (this.mc.player != null && this.mc.world != null) {
         double dVal = this.refNext.getDoubleMain();
         if (this.mc.crosshairTarget instanceof EntityHitResult entityHitResult && entityHitResult.getEntity() instanceof LivingEntity living && this.matches(living, dVal)) {
            return living;
         } else {
            Box box = this.mc.player.getBoundingBox().expand(dVal);
            List list = this.mc.world.getOtherEntities(this.mc.player, box, entity -> entity instanceof LivingEntity);
            LivingEntity living2 = null;
            double dVal2 = Double.MAX_VALUE;
            double dVal3 = this.refMain.getDoubleMain() / 2.0;
            float fVal = InputComponent11.checkAlt() ? InputComponent11.getFloatAux() : this.mc.player.getYaw();
            float fVal2 = InputComponent11.checkAlt() ? InputComponent11.getFloatSub() : this.mc.player.getPitch();

            for (Entity entity2 : (Iterable<Entity>)list) {
               if (entity2 instanceof LivingEntity living3 && this.matches(living3, dVal)) {
                  Vec3d vec = AimComponent.computeVec3d(living3, this.refAlt.getEnum(), 0, this.refSub.getDoubleMain());
                  float[] fValArr = InputComponent2.compute(this.mc.player.getEyePos(), vec);
                  float fVal3 = Math.abs(InputComponent11.computeFloat(fValArr[0], fVal));
                  float fVal4 = Math.abs(fValArr[1] - fVal2);
                  double dVal4 = Math.hypot(fVal3, fVal4);
                  if (!(dVal4 > dVal3) && !(dVal4 >= dVal2)) {
                     dVal2 = dVal4;
                     living2 = living3;
                  }
               }
            }

            return living2;
         }
      } else {
         return null;
      }
   }

   public boolean matches(LivingEntity livingEntity, double d) {
      if (livingEntity == null || this.mc.player == null) {
         return false;
      }

      if (livingEntity != this.mc.player && livingEntity != this.mc.getCameraEntity()) {
         if (!livingEntity.isAlive() || livingEntity.isRemoved() || livingEntity.getHealth() <= 0.0F) {
            return false;
         }

         if (this.mc.player.distanceTo(livingEntity) > d) {
            return false;
         }

         if (!this.ref_9.getBoolean() && livingEntity instanceof PlayerEntity) {
            return false;
         }

         if (!this.ref_10.getBoolean() && !(livingEntity instanceof PlayerEntity)) {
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

         TargetfilterModule.Part part = TargetfilterModule.Part.get()
            .computeAlt(d)
            .compute(360.0)
            .computeNext(false)
            .computeAlt(this.ref_9.getBoolean())
            .computeMain(this.ref_10.getBoolean())
            .computeSub(false)
            .compute(GuiComponent28.Mode.aAj);
         return TargetfilterModule.matches(livingEntity, part);
      } else {
         return false;
      }
   }

   public boolean matchesAlt(LivingEntity livingEntity) {
      if (livingEntity != null && this.mc.player != null && this.mc.world != null) {
         if (!livingEntity.isAlive() || livingEntity.isRemoved() || livingEntity.getHealth() <= 0.0F) {
            return false;
         }

         if (!this.ref_9.getBoolean() && livingEntity instanceof PlayerEntity) {
            return false;
         }

         if (!this.ref_10.getBoolean() && !(livingEntity instanceof PlayerEntity)) {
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

         return this.mc.player.distanceTo(livingEntity) <= this.refNext.getDoubleMain() + 8.0;
      } else {
         return false;
      }
   }

   public boolean check() {
      return this.mc.player == null
         ? false
         : this.mc.player.getMainHandStack().getItem() instanceof EnderPearlItem || this.mc.player.getOffHandStack().getItem() instanceof EnderPearlItem;
   }

   public void updateSub() {
      if (this.flag && this.count != -1 && this.mc.player != null) {
         GuiComponent12.applyAlt(this.count);
      }

      this.flag = false;
      this.count = -1;
   }

   public void updateNext() {
      if (this.refCore.getBoolean()) {
         this.updateSub();
      } else {
         this.flag = false;
         this.count = -1;
      }

      this.livingEntity = null;
      this.hand = Hand.MAIN_HAND;
      this.ref_12 = GrappleModule.Mode.REF;
      this.countAlt = 0;
      this.flagAlt = GuiComponent3.matchesAlt(this.ref_11.getInteger());
      this.flagNext = false;
      MiscComponent.flag = false;
      InputComponent11.updateCore();
   }

   public enum Mode {
      REF,
      REFAlt,
      REFNext,
      REFMain;
   }

   public enum Mode2 {
      REF,
      REFAlt;
   }
}
