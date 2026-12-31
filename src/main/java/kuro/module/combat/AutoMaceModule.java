package kuro.module.combat;

import kuro.core.cfg.CfgComponent16;
import kuro.core.cfg.CfgComponent17;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent3;
import kuro.core.world.WorldComponent7;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.input.InputComponent11;
import kuro.module.combat.mace.MaceComponent;
import kuro.module.combat.mace.MaceComponent2;
import kuro.module.combat.mace.MaceComponent3;
import kuro.module.combat.mace.MaceComponent4;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gl.GlComponent5;
import kuro.render.gui.GuiComponent12;
import kuro.render.gui.GuiComponent28;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ShieldItem;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.Hand;

public class AutoMaceModule extends RegistryComponent4 {
   public final WorldComponent3<AutoMaceModule.Mode3> ref = new WorldComponent3<>("Mode", "Targeting mode", AutoMaceModule.Mode3.REF);
   public final WorldComponent10 refAlt = new WorldComponent10("Range", "Targeting range", 3.0, 1.0, 6.0, 0.1);
   public final WorldComponent10 refNext = new WorldComponent10("Min Fall Distance", "Blocks fallen before attacking", 1.5, 0.5, 10.0, 0.5);
   public final WorldComponent8 refMain = new WorldComponent8("Auto Switch", "Switch to Mace automatically", true);
   public final WorldComponent8 refSub = new WorldComponent8("Swap Back", "Return to your previous slot after hitting or landing", true);
   public final WorldComponent8 refExtra = new WorldComponent8("Stun Slam", "Break blocking targets with an axe then smash with mace", true);
   public final WorldComponent10 refCore = new WorldComponent10(
      "Aim Range", "The range at which the client starts rotating to look at targets", 5.5, 1.0, 10.0, 0.1
   );
   public final WorldComponent10 refAux = new WorldComponent10("FOV", "Targeting field of view limit in degrees (360 = off)", 360.0, 5.0, 360.0, 5.0);
   public final WorldComponent3<AutoMaceModule.Mode4> ref_8 = new WorldComponent3<>("Aim Point", "Hitbox target point", AutoMaceModule.Mode4.REF);
   public final WorldComponent10 ref_9 = new WorldComponent10("Aim Speed", "Rotations interpolation speed", 10.0, 0.1, 20.0, 0.1);
   public final WorldComponent10 ref_10 = new WorldComponent10("Density Threshold", "Fall distance to prioritize Density over Breach", 5.0, 1.0, 20.0, 0.5);
   public final WorldComponent8 ref_11 = new WorldComponent8(
      "Spear Reach",
      "Pre-swaps to spear for 3 ticks when target is out of normal reach (up to 4.5m), attacks with spear reach, and swaps to mace in the same tick",
      true
   );
   public static final long LONGVAL = 25L;
   public static final long LONGVALAlt = 50L;
   public final WorldComponent8 ref_12 = new WorldComponent8("Fast Stun Slam", "Perform Axe shield break and Mace swap instantly in the same tick", false);
   public final WorldComponent10 ref_13 = new WorldComponent10("Stun Slam Delay", "Delay between Axe and Mace hit (ms)", 5.0, 0.0, 300.0, 5.0);
   public final WorldComponent8 ref_14 = new WorldComponent8("Direct Packets", "Bypass vanilla click cooldowns with direct attack packets", true);
   public final WorldComponent8 ref_15 = new WorldComponent8("Check Falling", "Only attack when falling", true);
   public final WorldComponent7 ref_16 = new WorldComponent7("Reaction Delay", 0.0, 500.0, 0.0, 0.0, 10.0);
   public final WorldComponent7 ref_17 = new WorldComponent7("Drain Clicks/Tick", 1.0, 20.0, 5.0, 10.0, 1.0);
   public final WorldComponent8 ref_18 = new WorldComponent8("Auto Rocket", "Automatically use fireworks to chase and slam targets", false);
   public final WorldComponent8 ref_19 = new WorldComponent8("Rocket Loop", "Loop the rocket dive until target is lost", false);
   public final WorldComponent10 ref_20 = new WorldComponent10("Rocket Target Range", "Max range to search rocket targets", 48.0, 8.0, 128.0, 1.0);
   public final WorldComponent10 ref_21 = new WorldComponent10("Rocket Attack Range", "Range to attack during rocket dive", 4.0, 2.5, 6.0, 0.1);
   public final WorldComponent10 ref_22 = new WorldComponent10("Rocket Snap FOV", "FOV limit for rocket target selection", 360.0, 10.0, 360.0, 1.0);
   public final WorldComponent10 ref_23 = new WorldComponent10("Rocket Height Above Target", "How high above target to climb", 8.0, 0.0, 30.0, 0.5);
   public final WorldComponent10 ref_24 = new WorldComponent10("Rocket Firework Delay", "Min delay between firework uses", 650.0, 100.0, 2500.0, 25.0);
   public final WorldComponent10 ref_25 = new WorldComponent10("Rocket Drop Delay", "Delay between dropping elytra and attacking", 120.0, 0.0, 1000.0, 10.0);
   public final WorldComponent10 ref_26 = new WorldComponent10("Rocket Attack Delay", "Delay between rocket dive attacks", 100.0, 0.0, 500.0, 10.0);
   public final WorldComponent10 ref_27 = new WorldComponent10("Rocket Re-equip Delay", "Delay before re-equipping elytra", 150.0, 0.0, 1000.0, 10.0);
   public final WorldComponent10 ref_28 = new WorldComponent10("Rocket Glide Delay", "Delay before trying to glide", 100.0, 0.0, 1000.0, 10.0);
   public final WorldComponent10 ref_29 = new WorldComponent10(
      "Rocket Aim Offset", "Dive at a point this far in front of the target instead of dead center", 1.5, 0.0, 4.0, 0.1
   );
   public final WorldComponent8 ref_30 = new WorldComponent8(
      "Rocket Juice", "Reuse remaining firework boost (duration 3) to chain hits without another rocket", true
   );
   public final WorldComponent8 ref_31 = new WorldComponent8("Rocket Pathfind", "Steer around blocks blocking the dive path", true);
   public final WorldComponent8 ref_32 = new WorldComponent8("Rocket Recover", "Re-jump and re-glide if you hit the ground mid-combo (ping)", true);
   public final WorldComponent8 ref_33 = new WorldComponent8("Target Players", "Attack players", true);
   public final WorldComponent8 ref_34 = new WorldComponent8("Target Mobs", "Attack mobs", false);
   public final WorldComponent8 ref_35 = new WorldComponent8("Web Check", "Skip targets standing inside cobwebs", true);
   public final WorldComponent3<GuiComponent28.Mode> ref_36 = new WorldComponent3<>(
      "Obstruction", "Skip targets covered by another hitbox (end crystals, boats, ...)", GuiComponent28.Mode.aAk
   );
   public final WorldComponent8 ref_37 = new WorldComponent8("Same Target", "Slam the shared target locked by other combat modules", false);
   public final WorldComponent8 ref_38 = new WorldComponent8(
      "Retry Slam", "Re-attack the target shortly after a mace hit while still falling (mid-air slam combos)", true
   );
   public final WorldComponent10 ref_39 = new WorldComponent10("Retry Delay", "Delay (ms) after a mace hit before retrying", 25.0, 0.0, 1000.0, 5.0);
   public final WorldComponent8 ref_40 = new WorldComponent8(
      "Spear Mace Dtap",
      "While you hold right click to charge a spear, wait for the server-confirmed spear damage tick, then swap to the best mace and attack in the same tick on the next tick",
      false
   );
   public final WorldComponent3<AutoMaceModule.Mode> ref_41 = new WorldComponent3<>("Priority", "Target selection priority sorting", AutoMaceModule.Mode.REF);
   public double value = -1.0;
   public boolean flag = false;
   public boolean flagAlt = false;
   public int count = -1;
   public long longVal = 0L;
   public long longValAlt = 0L;
   public static boolean flagNext = false;
   public boolean flagMain = false;
   public int countAlt = 0;
   public boolean flagSub = false;
   public int countNext = 0;
   public final MaceComponent ref_42 = new MaceComponent(this);
   public final MaceComponent2 ref_43 = new MaceComponent2(this);
   public final MaceComponent3 ref_44 = new MaceComponent3(this);
   public final MaceComponent4 ref_45 = new MaceComponent4(this, this.ref_43, this.ref_44);

   public AutoMaceModule() {
      super("AutoMace", "killaura but for mace", RegistryMode.REF);
      this.ref_12.compute(this.refExtra::getBoolean);
      this.ref_13.compute(() -> this.refExtra.getBoolean() && !this.ref_12.getBoolean());
      this.apply(
         this.ref,
         this.refAlt,
         this.refNext,
         this.refMain,
         this.refSub,
         this.refExtra,
         this.ref_12,
         this.ref_13,
         this.refCore,
         this.refAux,
         this.ref_8,
         this.ref_9,
         this.ref_10,
         this.ref_11
      );
   }

   @Override
   public void update() {
      this.updateNext();
      this.ref_42.apply(false);
      this.count = -1;
      this.longVal = 0L;
      this.longValAlt = 0L;
      this.ref_45.update();
      this.ref_43.update();
   }

   @Override
   public void updateAlt() {
      if (this.refSub.getBoolean() && this.count != -1 && this.mc.player != null) {
         GuiComponent12.applyAlt(this.count);
      }

      this.ref_45.updateAlt();
      this.ref_42.apply(true);
      this.updateNext();
      this.ref_43.update();
      this.flagMain = false;
      this.countAlt = 0;
      if (this.flagSub && this.refSub.getBoolean() && this.count != -1 && this.mc.player != null) {
         GuiComponent12.applyAlt(this.count);
      }

      this.flagSub = false;
      this.countNext = 0;
      this.longVal = 0L;
      this.longValAlt = 0L;
      InputComponent11.updateCore();
   }

   @KuroEvent6
   public void apply(CfgComponent16 arg) {
      if (arg.get() == CfgComponent16.Mode.REF) {
         if (this.mc.player != null && this.mc.world != null) {
            SafeAnchorModule safeAnchorModule = RegistryComponent.REF.compute(SafeAnchorModule.class);
            if (safeAnchorModule == null || !safeAnchorModule.checkAlt()) {
               MaceSwapModule maceSwapModule = RegistryComponent.REF.compute(MaceSwapModule.class);
               if (maceSwapModule == null || !maceSwapModule.check_36() || !maceSwapModule.checkSub()) {
                  this.updateSub();
                  if (this.longValAlt != 0L && this.refSub.getBoolean() && this.count != -1 && System.currentTimeMillis() >= this.longValAlt) {
                     GuiComponent12.applyAlt(this.count);
                     this.count = -1;
                     this.longValAlt = 0L;
                  }

                  if (!this.mc.player.isGliding()) {
                     if (this.ref_43.getIntNext() != -1) {
                        double dVal = this.value == -1.0 ? 0.0 : Math.max(0.0, this.value - this.mc.player.getY());
                        if (this.flag && !(this.mc.player.getVelocity().y >= -0.1)) {
                           if (!(dVal < this.refNext.getDoubleMain().floatValue())) {
                              Entity entity2;
                              if (this.ref.getEnum() == AutoMaceModule.Mode3.REFAlt) {
                                 entity2 = this.mc.targetedEntity;
                                 if (!this.ref_44.matchesAlt(entity2)) {
                                    return;
                                 }
                              } else {
                                 entity2 = this.ref_44.getEntity();
                                 if (entity2 == null) {
                                    return;
                                 }

                                 float[] fValArr = this.ref_44.compute(this.mc.player, entity2);
                                 float[] fValArr2 = this.ref_44.compute(this.mc.player.getYaw(), this.mc.player.getPitch(), fValArr[0], fValArr[1]);
                                 float fVal = this.ref.getEnum() == AutoMaceModule.Mode3.REF ? 10.0F : this.ref_9.getDoubleMain().floatValue();
                                 InputComponent11.apply(fValArr2[0], fValArr2[1], fVal);
                                 float fVal2 = InputComponent11.getFloatAux();
                                 float fVal3 = InputComponent11.getFloatSub();
                                 float fVal4 = Math.abs(InputComponent11.computeFloat(fVal2, fValArr[0]));
                                 float fVal5 = Math.abs(fVal3 - fValArr[1]);
                                 boolean flag2 = fVal4 <= 55.0F && fVal5 <= 55.0F || fVal >= 9.9F || this.ref.getEnum() == AutoMaceModule.Mode3.REF;
                                 if (!flag2) {
                                    return;
                                 }

                                 double dVal2 = this.ref_11.getBoolean() && this.getIntAlt() != -1 ? 4.5 : this.refAlt.getDoubleMain();
                                 if (this.mc.player.distanceTo(entity2) > dVal2) {
                                    return;
                                 }
                              }

                              if (entity2 != null) {
                                 if (this.flagAlt
                                    && this.flag
                                    && this.mc.player.getVelocity().y < -0.1
                                    && dVal >= this.refNext.getDoubleMain().floatValue()
                                    && this.mc.player.getAttackCooldownProgress(0.0F) >= 0.9F
                                    && System.currentTimeMillis() - this.longVal >= 25L) {
                                    this.flagAlt = false;
                                    this.ref_43.apply(0);
                                 }

                                 if (!this.flagAlt) {
                                    if (this.checkNext() && !this.flagMain) {
                                       this.flagMain = true;
                                       this.countAlt = 5;
                                       if (this.mc.interactionManager != null && this.mc.player.isUsingItem()) {
                                          this.mc.interactionManager.stopUsingItem(this.mc.player);
                                       }

                                       if (this.mc.options != null && this.mc.options.useKey != null) {
                                          this.mc.options.useKey.setPressed(false);
                                       }

                                       return;
                                    }

                                    if (this.flagMain) {
                                       if (this.countAlt > 0) {
                                          this.countAlt--;
                                          if (this.mc.options != null && this.mc.options.useKey != null) {
                                             this.mc.options.useKey.setPressed(false);
                                          }

                                          if (this.mc.interactionManager != null && this.mc.player.isUsingItem()) {
                                             this.mc.interactionManager.stopUsingItem(this.mc.player);
                                          }

                                          return;
                                       }

                                       this.flagMain = false;
                                    }

                                    double dVal3 = this.mc.player.distanceTo(entity2);
                                    int num = this.getIntAlt();
                                    boolean flag3 = this.ref_11.getBoolean() && num != -1 && (dVal3 > this.refAlt.getDoubleMain() || this.flagSub);
                                    if (flag3) {
                                       if (!this.flagSub) {
                                          if (this.count == -1) {
                                             this.count = GuiComponent12.getInt();
                                          }

                                          if (GuiComponent12.getInt() != num) {
                                             GuiComponent12.applyAlt(num);
                                          }

                                          this.flagSub = true;
                                          this.countNext = 3;
                                          return;
                                       }

                                       if (this.countNext > 0) {
                                          this.countNext--;
                                          return;
                                       }

                                       if (dVal3 <= 4.5) {
                                          this.apply(entity2);
                                          this.ref_43.apply(dVal);
                                          this.updateMain();
                                          this.flagSub = false;
                                          this.countNext = 0;
                                          return;
                                       }
                                    }
                                 }

                                 this.apply(entity2, dVal);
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

   @KuroEvent6
   public void apply(CfgComponent17 arg) {
      this.ref_45.apply(arg);
   }

   public void updateSub() {
      boolean flag2 = this.mc.player.isOnGround();
      double dVal = this.mc.player.getY();
      double dVal2 = this.mc.player.getVelocity().y;
      if (flag2) {
         if (this.flag) {
            this.updateNext();
         }

         if (this.refSub.getBoolean() && this.count != -1) {
            GuiComponent12.applyAlt(this.count);
            this.count = -1;
            this.longValAlt = 0L;
         }
      } else {
         if (this.value == -1.0 || dVal > this.value) {
            this.value = dVal;
         }

         if (dVal2 > 0.05) {
            if (this.flagAlt) {
               this.flagAlt = false;
               this.ref_43.apply(0);
            }
         } else if (dVal2 < -0.05 && !this.flag) {
            this.flag = true;
            this.flagAlt = false;
            this.ref_43.apply(0);
         }
      }
   }

   public void updateNext() {
      this.flag = false;
      this.value = -1.0;
      this.flagAlt = false;
      this.ref_43.apply(0);
      this.flagMain = false;
      this.countAlt = 0;
      if (this.flagSub && this.refSub.getBoolean() && this.count != -1 && this.mc.player != null) {
         GuiComponent12.applyAlt(this.count);
         this.count = -1;
      }

      this.flagSub = false;
      this.countNext = 0;
   }

   public boolean checkNext() {
      if (this.mc.player == null) {
         return false;
      }

      boolean flag2 = this.mc.player.getMainHandStack().getItem() instanceof ShieldItem || this.mc.player.getOffHandStack().getItem() instanceof ShieldItem;
      return !flag2
         ? false
         : this.mc.player.isUsingItem()
            || this.mc.player.isBlocking()
            || this.mc.options != null && this.mc.options.useKey != null && this.mc.options.useKey.isPressed();
   }

   public int getIntAlt() {
      if (this.mc.player == null) {
         return -1;
      }

      for (int num = 0; num < 9; num++) {
         ItemStack stack = this.mc.player.getInventory().getStack(num);
         if (matches(stack)) {
            return num;
         }
      }

      return -1;
   }

   public static boolean matches(ItemStack itemStack) {
      if (itemStack == null || itemStack.isEmpty()) {
         return false;
      }

      if (itemStack.isIn(ItemTags.SPEARS)) {
         return true;
      }

      String str = itemStack.getItem().getTranslationKey().toLowerCase();
      return str.contains("spear");
   }

   public WorldComponent8 get() {
      return this.ref_11;
   }

   public void apply(Entity entity) {
      flagNext = true;

      try {
         if (this.mc.interactionManager != null && this.mc.player != null) {
            if (this.mc.player.isUsingItem()) {
               this.mc.interactionManager.stopUsingItem(this.mc.player);
            }

            this.mc.interactionManager.attackEntity(this.mc.player, entity);
            GlComponent5.apply(this.mc.player, Hand.MAIN_HAND);
         }
      } finally {
         flagNext = false;
      }
   }

   public static boolean check() {
      return flagNext;
   }

   public boolean checkAlt() {
      if (this.mc.player == null) {
         return false;
      } else if (!this.mc.player.isOnGround() && !this.mc.player.isGliding() && !(this.mc.player.getVelocity().y >= -0.1)) {
         double dVal = this.value == -1.0 ? 0.0 : Math.max(0.0, this.value - this.mc.player.getY());
         return dVal >= this.refNext.getDoubleMain().floatValue();
      } else {
         return false;
      }
   }

   public void apply(Entity entity, double d) {
      if (this.mc.interactionManager != null) {
         if (!this.ref_43.matches(entity, d)) {
            if (!this.ref_43.check() && !this.flagAlt) {
               if (this.count == -1) {
                  this.count = GuiComponent12.getInt();
               }

               if (this.refMain.getBoolean()) {
                  this.ref_43.apply(d);
               }
            }

            if (this.ref_43.check() && !this.flagAlt) {
               this.apply(entity);
               this.updateMain();
            }
         }
      }
   }

   public void updateMain() {
      this.flagAlt = true;
      long longVal2 = System.currentTimeMillis();
      this.longVal = longVal2;
      if (this.refSub.getBoolean()) {
         this.longValAlt = longVal2 + 50L;
      }
   }

   public boolean checkSub() {
      return this.refExtra.getBoolean();
   }

   public WorldComponent8 get_10() {
      return this.refExtra;
   }

   public AutoMaceModule.Mode2 getCore() {
      return this.refExtra.getBoolean() ? AutoMaceModule.Mode2.REFAlt : AutoMaceModule.Mode2.REF;
   }

   public WorldComponent3<AutoMaceModule.Mode3> get_43() {
      return this.ref;
   }

   public WorldComponent10 getSub() {
      return this.refAlt;
   }

   public WorldComponent10 get_29() {
      return this.refCore;
   }

   public WorldComponent10 get_33() {
      return this.refAux;
   }

   public WorldComponent3<AutoMaceModule.Mode4> get_39() {
      return this.ref_8;
   }

   public WorldComponent10 get_31() {
      return this.ref_9;
   }

   public WorldComponent10 get_14() {
      return this.refNext;
   }

   public WorldComponent10 get_25() {
      return this.ref_10;
   }

   public WorldComponent8 get_21() {
      return this.refMain;
   }

   public WorldComponent8 get_11() {
      return this.refSub;
   }

   public MaceComponent get_28() {
      return this.ref_42;
   }

   public MaceComponent2 get_23() {
      return this.ref_43;
   }

   public MaceComponent3 getAlt() {
      return this.ref_44;
   }

   public int getIntNext() {
      return this.count;
   }

   public void apply(int i) {
      this.count = i;
   }

   public boolean checkMain() {
      return this.flagAlt;
   }

   public WorldComponent8 get_12() {
      return this.ref_12;
   }

   public WorldComponent10 get_26() {
      return this.ref_13;
   }

   public WorldComponent8 getEx() {
      return this.ref_14;
   }

   public WorldComponent8 get_35() {
      return this.ref_15;
   }

   public WorldComponent7 get_34() {
      return this.ref_16;
   }

   public WorldComponent7 get_30() {
      return this.ref_17;
   }

   public WorldComponent8 get_46() {
      return this.ref_18;
   }

   public WorldComponent8 get_32() {
      return this.ref_19;
   }

   public WorldComponent10 get_15() {
      return this.ref_20;
   }

   public WorldComponent10 getAux() {
      return this.ref_21;
   }

   public WorldComponent10 get_20() {
      return this.ref_22;
   }

   public WorldComponent10 get_45() {
      return this.ref_23;
   }

   public WorldComponent10 get_24() {
      return this.ref_24;
   }

   public WorldComponent10 get_17() {
      return this.ref_25;
   }

   public WorldComponent10 get_16() {
      return this.ref_26;
   }

   public WorldComponent10 get_47() {
      return this.ref_27;
   }

   public WorldComponent10 getExtra() {
      return this.ref_28;
   }

   public WorldComponent10 get_36() {
      return this.ref_29;
   }

   public WorldComponent8 get_19() {
      return this.ref_30;
   }

   public WorldComponent8 getExt() {
      return this.ref_31;
   }

   public WorldComponent8 get_44() {
      return this.ref_32;
   }

   public WorldComponent8 get_18() {
      return this.ref_33;
   }

   public WorldComponent8 get_38() {
      return this.ref_34;
   }

   public WorldComponent8 get_22() {
      return this.ref_35;
   }

   public WorldComponent3<GuiComponent28.Mode> get_37() {
      return this.ref_36;
   }

   public WorldComponent8 get_13() {
      return this.ref_37;
   }

   public WorldComponent8 get_42() {
      return this.ref_38;
   }

   public WorldComponent10 get_40() {
      return this.ref_39;
   }

   public WorldComponent8 getNext() {
      return this.ref_40;
   }

   public WorldComponent3<AutoMaceModule.Mode> get_27() {
      return this.ref_41;
   }

   public enum Mode {
      REF,
      REFAlt,
      REFNext;
   }

   public enum Mode2 {
      REF,
      REFAlt,
      REFNext;
   }

   public enum Mode3 {
      REF,
      REFAlt;
   }

   public enum Mode4 {
      REF,
      REFAlt;
   }
}
