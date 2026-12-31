package kuro.module.combat;

import kuro.core.cfg.CfgComponent15;
import kuro.core.cfg.CfgComponent9;
import kuro.core.ref.RefComponent;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent3;
import kuro.core.world.WorldComponent7;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.mixin.MinecraftClientAccessor2;
import kuro.module.misc.TeamsModule;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gl.GlComponent3;
import kuro.render.gl.GlComponent5;
import kuro.render.gui.GuiComponent18;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.ZombieEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.Vec3d;

public class TriggerBotModule extends RegistryComponent4 {
   public final WorldComponent8 ref = new WorldComponent8("Work In Screen", "Will trigger even if you're inside a screen", false);
   public final WorldComponent8 refAlt = new WorldComponent8("While Use", "Will hit the player no matter if you're eating or blocking with a shield", false);
   public final WorldComponent8 refNext = new WorldComponent8("On Left Click", "Only gets triggered if holding down left click", false);
   public final WorldComponent8 refMain = new WorldComponent8("All Items", "Works with all items (uses cooldown)", false);
   public final WorldComponent7 refSub = new WorldComponent7("Cooldown", 0.0, 120.0, 85.5, 90.0, 0.5);
   public final WorldComponent8 refExtra = new WorldComponent8("Check Shield", "Checks if the player is blocking your hits with a shield", true).get();
   public final WorldComponent3<TriggerBotModule.Mode2> refCore = new WorldComponent3<>(
      "Crit Mode",
      "Echo-style critical timing: pCrit only attacks precise critical windows, Normal allows normal critical timing, None disables it",
      TriggerBotModule.Mode2.REF
   );
   public final WorldComponent7 refAux = new WorldComponent7("Crit Cooldown", 0.0, 120.0, 90.0, 100.0, 1.0);
   public final WorldComponent7 ref_8 = new WorldComponent7("Crit Range", 0.0, 6.0, 0.0, 6.0, 0.1);
   public final WorldComponent8 ref_9 = new WorldComponent8("Crit Only On Space", "Only starts crit attacks while the space key is held", false);
   public final WorldComponent3<TriggerBotModule.Mode> ref_10 = new WorldComponent3<>(
      "Hit Mode", "Controls when attacks are allowed based on critical hits", TriggerBotModule.Mode.REF
   );
   public final WorldComponent8 ref_11 = new WorldComponent8("Hit Select", "Waits until the target can take a hit before attacking", false);
   public final WorldComponent8 ref_12 = new WorldComponent8("Auto Release W", "Releases W while falling so the hit lands as a critical", true);
   public final WorldComponent8 ref_13 = new WorldComponent8("Swing Hand", "Whether to swing the hand or not", true);
   public final WorldComponent8 ref_14 = new WorldComponent8(
      "While Ascending", "Won't hit if you're ascending from a jump, only if on ground or falling", false
   );
   public final WorldComponent8 ref_15 = new WorldComponent8("Click Simulation", "Makes the CPS hud think you're legit", false);
   public final WorldComponent8 ref_16 = new WorldComponent8("Stray Bypass", "Bypasses stray's Anti-TriggerBot", false);
   public final WorldComponent8 ref_17 = new WorldComponent8("All Entities", "Will attack all entities", false);
   public final WorldComponent8 ref_18 = new WorldComponent8("Use Shield", "Uses shield if it's in your offhand", false);
   public final WorldComponent10 ref_19 = new WorldComponent10("Shield Time", "Shield use duration in milliseconds", 350.0, 100.0, 1000.0, 10.0);
   public final WorldComponent8 ref_20 = new WorldComponent8("Same Player", "Hits the player that was recently attacked, good for FFA", false);
   public double value = 90.0;
   public long longVal = 0L;
   public long longValAlt = 0L;
   public boolean flag = false;
   public int count = 0;

   public TriggerBotModule() {
      super("TriggerBot", "Automatically hits players for you (Argon)", RegistryMode.REF);
      this.ref_19.compute(this.ref_18::getBoolean);
      this.refAux.compute(() -> this.refCore.getEnum() != TriggerBotModule.Mode2.REFNext);
      this.ref_8.compute(() -> this.refCore.getEnum() != TriggerBotModule.Mode2.REFNext);
      this.ref_9.compute(() -> this.refCore.getEnum() != TriggerBotModule.Mode2.REFNext);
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
         this.ref_14,
         this.ref_20,
         this.ref_10,
         this.ref_11,
         this.ref_12,
         this.ref_13,
         this.ref_15,
         this.ref_16,
         this.ref_17,
         this.ref_18,
         this.ref_19
      );
   }

   @Override
   public void update() {
      this.updateNext();
      this.longVal = System.currentTimeMillis();
      this.longValAlt = 0L;
      if (this.flag) {
         this.updateSub();
         this.flag = false;
      }

      this.count = 0;
   }

   @Override
   public void updateAlt() {
      if (this.longValAlt > 0L && this.mc.options != null) {
         this.mc.options.useKey.setPressed(false);
         this.longValAlt = 0L;
      }

      if (this.flag) {
         this.updateSub();
         this.flag = false;
         this.count = 0;
      }
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (arg.checkNext() && this.mc.player != null && this.mc.world != null) {
         try {
            long longVal2 = System.currentTimeMillis();
            if (this.longValAlt > 0L && longVal2 >= this.longValAlt) {
               if (this.mc.options != null) {
                  this.mc.options.useKey.setPressed(false);
               }

               this.longValAlt = 0L;
            }

            if (this.flag && --this.count <= 0) {
               this.updateSub();
               this.flag = false;
            }

            if (!this.ref.getBoolean() && GuiComponent18.matches(this.mc)) {
               return;
            }

            if (this.mc.getWindow() == null) {
               return;
            }

            long longVal3 = this.mc.getWindow().getHandle();
            if (this.refNext.getBoolean() && GlComponent3.computeInt(longVal3, 0) != 1) {
               return;
            }

            boolean flag2 = (this.mc.player.getOffHandStack().contains(DataComponentTypes.FOOD) || this.mc.player.getOffHandStack().isOf(Items.SHIELD))
               && GlComponent3.computeInt(longVal3, 1) == 1;
            if (flag2 && !this.refAlt.getBoolean()) {
               return;
            }

            if (!this.ref_14.getBoolean() && this.matchesAlt(this.mc.player)) {
               return;
            }

            ItemStack stack = this.mc.player.getMainHandStack();
            boolean flag3 = stack.isIn(ItemTags.SWORDS);
            boolean flag4 = stack.isIn(ItemTags.AXES);
            if (this.mc.crosshairTarget instanceof EntityHitResult entityHitResult && this.mc.crosshairTarget.getType() == Type.ENTITY) {
               Entity entity2 = entityHitResult.getEntity();
               if (entity2 != null && entity2 != this.mc.player) {
                  if (RefComponent.REF.matches(entity2.getNameForScoreboard())) {
                     return;
                  }

                  if (entity2 instanceof LivingEntity living) {
                     TeamsModule teamsModule = RegistryComponent.REF.compute(TeamsModule.class);
                     if (teamsModule != null && teamsModule.check_36() && teamsModule.matches(living)) {
                        return;
                     }
                  }

                  if (this.ref_20.getBoolean() && this.mc.player.getAttacking() != null && entity2 != this.mc.player.getAttacking()) {
                     return;
                  }

                  boolean flag5 = entity2 instanceof PlayerEntity;
                  boolean flag6 = entity2 instanceof ZombieEntity;
                  boolean flag7 = flag5 || this.ref_16.getBoolean() && flag6 || this.ref_17.getBoolean();
                  if (!flag7) {
                     return;
                  }

                  if (flag5 && this.refExtra.getBoolean()) {
                     PlayerEntity player2 = (PlayerEntity)entity2;
                     if (player2.isBlocking() && !this.matches(player2)) {
                        return;
                     }
                  }

                  if (!this.refMain.getBoolean() && !flag3 && !flag4) {
                     return;
                  }

                  if (this.checkAlt() && this.mc.player.isSprinting()) {
                     this.updateMain();
                     this.apply(longVal2);
                     return;
                  }

                  if (this.matches(longVal2) && this.matches(entity2) && this.matches(entityHitResult.getPos()) && this.checkNext()) {
                     this.apply(entity2);
                     this.updateNext();
                     this.longVal = longVal2;
                     return;
                  }

                  this.apply(longVal2);
                  return;
               }

               return;
            }
         } catch (Throwable err) {
         }
      }
   }

   public void apply(Entity entity) {
      if (this.ref_18.getBoolean()
         && this.mc.player != null
         && this.mc.player.getOffHandStack().isOf(Items.SHIELD)
         && this.mc.player.isBlocking()
         && this.mc.options != null) {
         this.mc.options.useKey.setPressed(false);
      }

      if (this.mc.interactionManager != null && this.mc.player != null) {
         this.mc.interactionManager.attackEntity(this.mc.player, entity);
      }

      if (this.ref_13.getBoolean() && this.mc.player != null) {
         GlComponent5.apply(this.mc.player, Hand.MAIN_HAND);
      }

      if (this.ref_15.getBoolean()) {
         try {
            ((MinecraftClientAccessor2)this.mc).setMissTime(0);
         } catch (Throwable err) {
         }
      }
   }

   public void apply(long l) {
      if (this.ref_18.getBoolean() && this.mc.player != null && this.mc.player.getOffHandStack().isOf(Items.SHIELD) && this.mc.options != null) {
         this.mc.options.useKey.setPressed(true);
         this.longValAlt = l + this.ref_19.getDoubleMain().longValue();
      }
   }

   public boolean matches(long l) {
      ClientPlayerEntity player2 = this.mc.player;
      if (player2 == null) {
         return false;
      }

      float fVal = player2.getAttackCooldownProgress(0.0F);
      if (this.value <= 100.0) {
         return fVal * 100.0F >= this.value;
      }

      if (fVal < 1.0F) {
         return false;
      }

      double dVal = Math.max(1.0, player2.getAttackCooldownProgressPerTick() * 1000.0);
      long longVal2 = (long)Math.ceil((this.value - 100.0) * 0.01 * dVal);
      return l - this.longVal >= longVal2;
   }

   public boolean matches(Entity entity) {
      return !this.ref_11.getBoolean() ? true : !(entity instanceof LivingEntity living && living.hurtTime > 0);
   }

   public boolean matches(Vec3d vec3d) {
      ClientPlayerEntity player2 = this.mc.player;
      if (player2 == null) {
         return false;
      }

      if (this.ref_14.getBoolean() && this.matchesAlt(player2)) {
         return true;
      }

      double dVal = player2.getEyePos().squaredDistanceTo(vec3d);
      double dVal2 = this.ref_8.getDouble();
      double dVal3 = this.ref_8.getDoubleMain();
      if (!(dVal < dVal2 * dVal2) && !(dVal > dVal3 * dVal3)) {
         boolean flag2 = !this.ref_9.getBoolean() || !this.check() || !player2.isOnGround();
         boolean flag3 = this.matchesMain(player2);

         return switch ((TriggerBotModule.Mode2)this.refCore.getEnum()) {
            case REF -> {
               if (!flag3 || player2.isSprinting()) {
                  flag2 = this.matchesNext(player2);
               }

               yield flag2;
            }
            case REFAlt -> {
               if (!flag3) {
                  flag2 = this.matchesNext(player2);
               }

               yield flag2;
            }
            case REFNext -> flag2;
         };
      } else {
         return true;
      }
   }

   public boolean matchesNext(ClientPlayerEntity clientPlayerEntity) {
      return !clientPlayerEntity.isOnGround() && !clientPlayerEntity.isGliding() && !clientPlayerEntity.isTouchingWater() && !clientPlayerEntity.isClimbing()
         ? this.ref_9.getBoolean() && !this.check() && !clientPlayerEntity.isOnGround()
         : true;
   }

   public boolean checkNext() {
      ClientPlayerEntity player2 = this.mc.player;
      if (player2 == null) {
         return false;
      }

      return switch ((TriggerBotModule.Mode)this.ref_10.getEnum()) {
         case REF -> true;
         case REFAlt, REFMain -> this.matchesMain(player2) && (!player2.isSprinting() || this.checkAlt());
         case REFNext -> player2.isOnGround() || this.matchesMain(player2) || !this.matches(player2);
      };
   }

   public boolean checkAlt() {
      ClientPlayerEntity player2 = this.mc.player;
      return player2 != null
         && player2.isSprinting()
         && this.matchesMain(player2)
         && (this.ref_12.getBoolean() || this.ref_10.getEnum() == TriggerBotModule.Mode.REFMain);
   }

   public boolean matchesAlt(ClientPlayerEntity clientPlayerEntity) {
      return !clientPlayerEntity.isOnGround() && (clientPlayerEntity.getVelocity().y > 0.0 || clientPlayerEntity.fallDistance <= 0.0);
   }

   public boolean matchesMain(ClientPlayerEntity clientPlayerEntity) {
      return this.matches(clientPlayerEntity) && !clientPlayerEntity.isOnGround() && clientPlayerEntity.fallDistance > 0.0;
   }

   public boolean matches(ClientPlayerEntity clientPlayerEntity) {
      return !clientPlayerEntity.isTouchingWater()
         && !clientPlayerEntity.isInLava()
         && !clientPlayerEntity.isClimbing()
         && !clientPlayerEntity.hasVehicle()
         && !clientPlayerEntity.isGliding()
         && !clientPlayerEntity.getAbilities().flying
         && !clientPlayerEntity.hasStatusEffect(StatusEffects.BLINDNESS);
   }

   public void updateMain() {
      if (!this.flag && this.mc.player != null && this.mc.options != null) {
         this.mc.options.forwardKey.setPressed(false);
         this.flag = true;
         this.count = 2;
      }
   }

   public void updateSub() {
      if (this.mc.options != null) {
         this.mc.options.forwardKey.setPressed(this.checkMain());
      }
   }

   public boolean checkMain() {
      return this.mc.getWindow() != null && GlComponent3.computeIntAlt(this.mc.getWindow().getHandle(), 87) == 1;
   }

   public boolean check() {
      return this.mc.getWindow() != null && GlComponent3.computeIntAlt(this.mc.getWindow().getHandle(), 32) == 1;
   }

   public void updateNext() {
      ClientPlayerEntity player2 = this.mc.player;
      boolean flag2 = player2 != null && this.refCore.getEnum() != TriggerBotModule.Mode2.REFNext && this.matchesMain(player2);
      this.value = this.computeDouble(flag2 ? this.refAux : this.refSub);
   }

   public double computeDouble(WorldComponent7 arg) {
      double dVal = arg.getDouble();
      double dVal2 = arg.getDoubleMain();
      return dVal + Math.random() * (Math.max(dVal, dVal2) - dVal);
   }

   public boolean matches(PlayerEntity playerEntity) {
      if (this.mc.player != null && playerEntity != null) {
         Vec3d vec = this.mc.player.getEntityPos();
         Vec3d vec2 = playerEntity.getEntityPos();
         Vec3d vec3 = vec.subtract(vec2).normalize();
         float fVal = playerEntity.getYaw();
         float fVal2 = playerEntity.getPitch();
         Vec3d vec4 = new Vec3d(
               -Math.sin(Math.toRadians(fVal)) * Math.cos(Math.toRadians(fVal2)),
               -Math.sin(Math.toRadians(fVal2)),
               Math.cos(Math.toRadians(fVal)) * Math.cos(Math.toRadians(fVal2))
            )
            .normalize();
         double dVal = vec4.dotProduct(vec3);
         return dVal < 0.0;
      } else {
         return false;
      }
   }

   @KuroEvent6
   public void apply(CfgComponent15 arg) {
      if (this.check_36()) {
         if (this.refNext.getBoolean() && this.mc.getWindow() != null && GlComponent3.computeInt(this.mc.getWindow().getHandle(), 0) != 1) {
            arg.check();
         }
      }
   }

   public enum Mode {
      REF("Always"),
      REFAlt("Only crits"),
      REFNext("Prioritize crits"),
      REFMain("Crits+sprint");

      public final String text;

      Mode(String string2) {
         this.text = string2;
      }

      @Override
      public String toString() {
         return this.text;
      }
   }

   public enum Mode2 {
      REF("pCrit"),
      REFAlt("Normal"),
      REFNext("None");

      public final String text;

      Mode2(String string2) {
         this.text = string2;
      }

      @Override
      public String toString() {
         return this.text;
      }
   }
}
