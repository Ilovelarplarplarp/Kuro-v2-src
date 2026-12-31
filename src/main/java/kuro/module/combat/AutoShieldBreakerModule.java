package kuro.module.combat;

import java.util.concurrent.ThreadLocalRandom;
import kuro.core.cfg.CfgComponent9;
import kuro.core.ref.RefComponent;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent12;
import kuro.core.world.WorldComponent7;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gl.GlComponent3;
import kuro.render.gl.GlComponent5;
import kuro.render.gui.GuiComponent12;
import kuro.render.gui.GuiComponent18;
import kuro.render.gui.GuiComponent25;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.EntityHitResult;

public final class AutoShieldBreakerModule extends RegistryComponent4 {
   public final WorldComponent12 ref = new WorldComponent12("Mode", "Normal", "Normal", "Click", "Drain");
   public final WorldComponent10 refAlt = new WorldComponent10("Drain Cooldown", "Milliseconds between hits in Drain mode", 120.0, 40.0, 500.0, 10.0);
   public long longVal;
   public final WorldComponent8 refNext = new WorldComponent8(
      "Crosshair Only", "Only the player you are aiming at; off picks the nearest shield in range", true
   );
   public final WorldComponent10 refMain = new WorldComponent10("Range", "Reach for the axe hit", 3.0, 1.0, 5.0, 0.1);
   public final WorldComponent7 refSub = new WorldComponent7("Reaction Delay", 0.0, 500.0, 60.0, 120.0, 5.0);
   public final WorldComponent7 refExtra = new WorldComponent7("Attack Delay", 0.0, 500.0, 30.0, 70.0, 5.0);
   public final WorldComponent8 refCore = new WorldComponent8("Auto Swap", "Swap to the axe for you", true);
   public final WorldComponent8 refAux = new WorldComponent8("Unblock Own Shield", "Lower your own shield so the axe can swing", true);
   public final WorldComponent8 ref_8 = new WorldComponent8("Stun", "Hit again with your weapon right after the shield breaks", true);
   public final WorldComponent8 ref_9 = new WorldComponent8("Swap Back", "Return from the axe after the hit", true);
   public final WorldComponent7 ref_10 = new WorldComponent7("Swap Back Delay", 0.0, 20.0, 1.0, 3.0, 1.0);
   public final WorldComponent12 ref_11 = new WorldComponent12("Return To", "Original", "Original", "Slot");
   public final WorldComponent10 ref_12 = new WorldComponent10("Return Slot", "Hotbar slot to go back to", 1.0, 1.0, 9.0, 1.0);
   public PlayerEntity playerEntity;
   public long longValAlt;
   public long longValNext;
   public int count = -1;
   public int countAlt = -1;
   public PlayerEntity playerEntityAlt;
   public boolean flag;
   public int countNext;
   public double value;
   public double valueAlt;

   public AutoShieldBreakerModule() {
      super("Auto Shield Breaker", "Swaps to an axe and breaks a raised shield", RegistryMode.REF);
      this.apply(
         this.ref,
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
         this.refAlt
      );
      this.refAlt.compute(() -> this.ref.matches("Drain"));
      this.refCore.compute(() -> this.ref.matches("Normal"));
      this.refMain.compute(() -> !this.refNext.getBoolean());
      this.refSub.compute(() -> this.ref.matches("Normal"));
      this.refExtra.compute(() -> this.ref.matches("Normal"));
      this.refCore.compute(() -> this.ref.matches("Normal"));
      this.refAux.compute(() -> this.ref.matches("Normal"));
      this.ref_10.compute(this.ref_9::getBoolean);
      this.ref_11.compute(this.ref_9::getBoolean);
      this.ref_12.compute(() -> this.ref_9.getBoolean() && this.ref_11.matches("Slot"));
   }

   @Override
   public void update() {
      this.updateMain();
   }

   @Override
   public void updateAlt() {
      if (this.count != -1 && this.mc.player != null) {
         GuiComponent12.applyAlt(this.count);
      }

      this.updateNext();
      this.updateMain();
   }

   public void updateMain() {
      this.playerEntity = null;
      this.count = -1;
      this.countAlt = -1;
      this.playerEntityAlt = null;
      this.flag = false;
   }

   public boolean check() {
      return this.check_36() && (this.count != -1 || this.countAlt != -1);
   }

   public int getIntAlt() {
      return this.count;
   }

   public boolean checkAlt() {
      MaceSwapModule maceSwapModule = RegistryComponent.REF.compute(MaceSwapModule.class);
      return maceSwapModule != null && maceSwapModule.check_36() && maceSwapModule.checkAlt();
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (arg.checkNext() && this.check_36() && this.mc.player != null && this.mc.world != null && this.mc.interactionManager != null) {
         this.countNext++;
         if (!GuiComponent18.matches(this.mc)) {
            if (this.countAlt != -1 || !this.checkAlt()) {
               if (this.countAlt == -1) {
                  PlayerEntity player2 = this.getPlayerEntity();
                  if (player2 == null) {
                     this.playerEntity = null;
                     this.updateNext();
                  } else {
                     long longVal2 = System.currentTimeMillis();
                     if (player2 != this.playerEntity) {
                        this.playerEntity = player2;
                        this.longValAlt = longVal2;
                        this.longValNext = longVal2;
                        this.value = computeDouble(this.refSub);
                        this.valueAlt = computeDouble(this.refExtra);
                     }

                     if (this.ref.matches("Drain")) {
                        if (longVal2 >= this.longVal) {
                           this.apply(player2);
                           this.longVal = longVal2 + this.refAlt.getLong();
                        }
                     } else if (player2.hurtTime <= 0) {
                        boolean flag2 = this.ref.matches("Click");
                        if (!flag2 || this.matches(0)) {
                           if (!flag2 && this.refAux.getBoolean() && this.mc.player.isBlocking()) {
                              this.mc.options.useKey.setPressed(false);
                              this.mc.interactionManager.stopUsingItem(this.mc.player);
                              this.flag = true;
                           } else if (!this.mc.player.isUsingItem()) {
                              if (!this.checkNext()) {
                                 if (!flag2 && !this.refCore.getBoolean()) {
                                    return;
                                 }

                                 if (!flag2 && longVal2 - this.longValAlt < this.value) {
                                    return;
                                 }

                                 int num = this.getIntNext();
                                 if (num == -1) {
                                    return;
                                 }

                                 this.count = GuiComponent12.getInt();
                                 GuiComponent12.applyAlt(num);
                                 this.longValNext = longVal2;
                                 if (!flag2) {
                                    return;
                                 }
                              }

                              if (flag2 || !(longVal2 - this.longValNext < this.valueAlt)) {
                                 this.apply(player2);
                                 if (this.ref_9.getBoolean() && this.count != -1) {
                                    if (this.ref_8.getBoolean()) {
                                       this.playerEntityAlt = player2;
                                    }

                                    this.countAlt = this.countNext + (int)Math.round(computeDouble(this.ref_10));
                                 } else {
                                    this.count = -1;
                                 }

                                 this.playerEntity = null;
                              }
                           }
                        }
                     }
                  }
               } else if (this.countNext >= this.countAlt) {
                  this.countAlt = -1;
                  int num2 = this.ref_11.matches("Slot") ? this.ref_12.getDoubleMain().intValue() - 1 : this.count;
                  this.count = -1;
                  if (num2 >= 0 && num2 <= 8) {
                     GuiComponent12.applyAlt(num2);
                  }

                  this.updateNext();
                  if (this.playerEntityAlt != null) {
                     PlayerEntity player3 = this.playerEntityAlt;
                     this.playerEntityAlt = null;
                     if (player3.isAlive() && GuiComponent25.computeDouble(this.mc.player, player3) <= this.getDouble()) {
                        this.apply(player3);
                     }
                  }
               }
            }
         }
      }
   }

   public void apply(PlayerEntity playerEntity) {
      this.mc.interactionManager.attackEntity(this.mc.player, playerEntity);
      GlComponent5.apply(this.mc.player, Hand.MAIN_HAND);
   }

   public PlayerEntity getPlayerEntity() {
      if (this.refNext.getBoolean()) {
         if (!(this.mc.crosshairTarget instanceof EntityHitResult entityHitResult)) {
            return null;
         } else {
            return entityHitResult.getEntity() instanceof PlayerEntity player2 && this.matches(player2) ? player2 : null;
         }
      } else {
         PlayerEntity player3 = null;
         double dVal = Double.MAX_VALUE;

         for (PlayerEntity player4 : this.mc.world.getPlayers()) {
            if (this.matches(player4)) {
               double dVal2 = GuiComponent25.computeDouble(this.mc.player, player4);
               if (dVal2 <= this.getDouble() && dVal2 < dVal) {
                  dVal = dVal2;
                  player3 = player4;
               }
            }
         }

         return player3;
      }
   }

   public boolean matches(PlayerEntity playerEntity) {
      return playerEntity != this.mc.player
         && playerEntity.isAlive()
         && GuiComponent25.matchesNext(playerEntity)
         && GuiComponent25.matches(playerEntity)
         && !RefComponent.REF.matches(playerEntity.getNameForScoreboard());
   }

   public double getDouble() {
      return this.refNext.getBoolean() ? 3.0 : this.refMain.getDoubleMain();
   }

   public void updateNext() {
      if (this.flag) {
         this.flag = false;
         if (this.matches(1)) {
            this.mc.options.useKey.setPressed(true);
         }
      }
   }

   public boolean checkNext() {
      return this.mc.player.getMainHandStack().isIn(ItemTags.AXES);
   }

   public int getIntNext() {
      for (int num = 0; num < 9; num++) {
         if (this.mc.player.getInventory().getStack(num).isIn(ItemTags.AXES)) {
            return num;
         }
      }

      return -1;
   }

   public boolean matches(int i) {
      return this.mc.getWindow() != null && GlComponent3.computeInt(this.mc.getWindow().getHandle(), i) == 1;
   }

   public static double computeDouble(WorldComponent7 arg) {
      WorldComponent7.Entry mapEntry = arg.get();
      return mapEntry.getDouble() <= mapEntry.valueAltAlt() ? mapEntry.valueAltAlt() : ThreadLocalRandom.current().nextDouble(mapEntry.valueAltAlt(), mapEntry.getDouble());
   }
}
