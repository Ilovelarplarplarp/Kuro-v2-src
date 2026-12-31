package kuro.core.util;

import java.util.List;
import kuro.core.cfg.CfgComponent2;
import kuro.core.cfg.CfgComponent8;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent3;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gl.GlComponent10;
import kuro.render.gui.GuiComponent12;
import kuro.render.gui.GuiComponent15;
import kuro.render.gui.GuiComponent18;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.Items;
import net.minecraft.network.packet.s2c.play.EntityVelocityUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public final class UtilComponent4 extends RegistryComponent4 {
   public final WorldComponent3<UtilComponent4.Mode> ref = new WorldComponent3<>("Mode", UtilComponent4.Mode.REFAlt);
   public final WorldComponent10 refAlt = new WorldComponent10("Speed", 0.4, 0.1, 1.0, 0.05);
   public final WorldComponent10 refNext = new WorldComponent10("Acceleration", 0.0, -0.1, 0.2, 0.01);
   public final WorldComponent10 refMain = new WorldComponent10("Strafe Strength", 1.0, 0.1, 1.0, 0.05);
   public final WorldComponent8 refSub = new WorldComponent8("Only Ground", false);
   public final WorldComponent8 refExtra = new WorldComponent8("NCP PullDown", true);
   public final WorldComponent10 refCore = new WorldComponent10("PullDown Multiplier", 1.0, 0.01, 10.0, 0.01);
   public final WorldComponent10 refAux = new WorldComponent10("PullDown Tick", 5.0, 1.0, 9.0, 1.0);
   public final WorldComponent8 ref_8 = new WorldComponent8("PullDown On Hurt", true);
   public final WorldComponent8 ref_9 = new WorldComponent8("NCP Boost", true);
   public final WorldComponent10 ref_10 = new WorldComponent10("Boost Multiplier", 1.0, 0.01, 10.0, 0.01);
   public final WorldComponent8 ref_11 = new WorldComponent8("NCP LowHop", true);
   public final WorldComponent8 ref_12 = new WorldComponent8("NCP Air Strafe", true);
   public final WorldComponent8 ref_13 = new WorldComponent8("NCP Damage Boost", true);
   public final WorldComponent8 ref_14 = new WorldComponent8("Intave Strafe", true);
   public final WorldComponent10 ref_15 = new WorldComponent10("Intave Strafe Strength", 0.27, 0.01, 0.27, 0.01);
   public final WorldComponent8 ref_16 = new WorldComponent8("Intave AirBoost", true);
   public final WorldComponent10 ref_17 = new WorldComponent10("Grim Boost", 0.08, 0.01, 0.08, 0.005);
   public final WorldComponent10 ref_18 = new WorldComponent10("Grim Shrink", 0.5, 0.1, 2.0, 0.1);
   public final WorldComponent8 ref_19 = new WorldComponent8("Hypixel H-Accel", true);
   public final WorldComponent8 ref_20 = new WorldComponent8("Hypixel V-Accel", true);
   public final WorldComponent8 ref_21 = new WorldComponent8("Hypixel Glide", false);
   public final WorldComponent10 ref_22 = new WorldComponent10("Sentinel Speed", 0.5, 0.1, 5.0, 0.1);
   public final WorldComponent10 ref_23 = new WorldComponent10("Sentinel Reboost", 30.0, 10.0, 50.0, 1.0);
   public final WorldComponent8 ref_24 = new WorldComponent8("BlocksMC Round Yaw", false);
   public final WorldComponent10 ref_25 = new WorldComponent10("Uncap Speed", "Horizontal speed for Uncapped mode.", 1.0, 0.1, 10.0, 0.1);
   public static final MinecraftClient MC = MinecraftClient.getInstance();
   public int count = 0;
   public int countAlt = 0;
   public int countNext = 0;
   public boolean flag;
   public boolean flagAlt = false;
   public int countMain = 0;
   public int countSub = 0;
   public int countExtra = -1;
   public boolean flagNext = false;
   public boolean flagMain = false;
   public long longVal = 0L;
   public long longValAlt = 0L;
   public int countCore = 0;
   public int countAux = 0;
   public UtilComponent4.Mode ref_26 = null;
   public boolean flagSub = false;
   public double value;
   public double valueAlt;
   public double valueNext;

   public UtilComponent4() {
      super("Speed", "Makes you run and move much faster", RegistryMode.REFNext);
      this.refNext.compute(() -> this.ref.getEnum() == UtilComponent4.Mode.REFNext);
      this.refMain.compute(() -> this.ref.getEnum() == UtilComponent4.Mode.REFNext);
      this.refExtra.compute(() -> this.ref.getEnum() == UtilComponent4.Mode.REFMain);
      this.refCore.compute(() -> this.ref.getEnum() == UtilComponent4.Mode.REFMain && this.refExtra.getBoolean());
      this.refAux.compute(() -> this.ref.getEnum() == UtilComponent4.Mode.REFMain && this.refExtra.getBoolean());
      this.ref_8.compute(() -> this.ref.getEnum() == UtilComponent4.Mode.REFMain && this.refExtra.getBoolean());
      this.ref_9.compute(() -> this.ref.getEnum() == UtilComponent4.Mode.REFMain);
      this.ref_10.compute(() -> this.ref.getEnum() == UtilComponent4.Mode.REFMain && this.ref_9.getBoolean());
      this.ref_11.compute(() -> this.ref.getEnum() == UtilComponent4.Mode.REFMain);
      this.ref_12.compute(() -> this.ref.getEnum() == UtilComponent4.Mode.REFMain);
      this.ref_13.compute(() -> this.ref.getEnum() == UtilComponent4.Mode.REFMain);
      this.ref_14.compute(() -> this.ref.getEnum() == UtilComponent4.Mode.REFAux);
      this.ref_15.compute(() -> this.ref.getEnum() == UtilComponent4.Mode.REFAux && this.ref_14.getBoolean());
      this.ref_16.compute(() -> this.ref.getEnum() == UtilComponent4.Mode.REFAux);
      this.ref_17.compute(() -> this.ref.getEnum() == UtilComponent4.Mode.REF_9);
      this.ref_18.compute(() -> this.ref.getEnum() == UtilComponent4.Mode.REF_9);
      this.ref_19.compute(() -> this.ref.getEnum() == UtilComponent4.Mode.REF_15);
      this.ref_20.compute(() -> this.ref.getEnum() == UtilComponent4.Mode.REF_15);
      this.ref_21.compute(() -> this.ref.getEnum() == UtilComponent4.Mode.REF_16);
      this.ref_22.compute(() -> this.ref.getEnum() == UtilComponent4.Mode.REF_19);
      this.ref_23.compute(() -> this.ref.getEnum() == UtilComponent4.Mode.REF_19);
      this.ref_24.compute(() -> this.ref.getEnum() == UtilComponent4.Mode.REF_20);
      this.ref_25.compute(() -> this.ref.getEnum() == UtilComponent4.Mode.REFSub);
      this.apply(
         this.ref,
         this.refAlt,
         this.refNext,
         this.refMain,
         this.refSub,
         this.ref_25,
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
         this.ref_24
      );
   }

   @Override
   public void update() {
      this.updateEx();
      this.ref_26 = this.ref.getEnum();
   }

   @Override
   public void updateAlt() {
      this.updateEx();
   }

   public void updateEx() {
      this.count = 0;
      this.countAlt = 0;
      this.countNext = 0;
      this.flag = false;
      this.flagAlt = false;
      this.countMain = 0;
      this.countSub = 0;
      this.countExtra = -1;
      this.flagNext = false;
      this.flagMain = false;
      this.countCore = 0;
      this.countAux = 0;
   }

   @KuroEvent6
   public void apply(CfgComponent2 arg) {
      if (this.check_36() && MC.player != null && MC.world != null) {
         UtilComponent4.Mode mode = this.ref.getEnum();
         if (arg.checkAlt()) {
            if (arg.getPacket() instanceof PlayerPositionLookS2CPacket) {
               if (mode == UtilComponent4.Mode.REF_15) {
                  this.flagAlt = true;
               }

               if (mode == UtilComponent4.Mode.REF_20) {
                  this.countSub = 20;
               }
            }
         } else {
            if (mode == UtilComponent4.Mode.REF_15
               && arg.getPacket() instanceof EntityVelocityUpdateS2CPacket entityVelocityUpdateS2CPacket
               && GlComponent10.computeInt(entityVelocityUpdateS2CPacket) == MC.player.getId()) {
               Vec3d vec = GlComponent10.computeVec3d(entityVelocityUpdateS2CPacket);
               this.flagSub = true;
               this.value = vec.x;
               this.valueNext = vec.z;
               this.valueAlt = vec.y;
            }
         }
      }
   }

   @KuroEvent6
   public void apply(CfgComponent8 arg) {
      if (MC.player != null
         && MC.world != null
         && !GuiComponent18.matches(MC)
         && !MC.player.hasVehicle()
         && !MC.player.isGliding()
         && !MC.player.getAbilities().flying) {
         UtilComponent4.Mode mode = this.ref.getEnum();
         if (mode != this.ref_26) {
            this.updateEx();
            this.ref_26 = mode;
            if (mode == UtilComponent4.Mode.REF_19) {
               this.longVal = System.currentTimeMillis();
            }
         }

         boolean flag2 = MC.player.isOnGround();
         if (flag2) {
            this.countAlt = 0;
            this.countNext++;
         } else {
            this.countAlt++;
            this.countNext = 0;
         }

         boolean flag3 = GuiComponent15.matches(MC.player);
         if (!flag3) {
            this.count = 0;
            this.flag = false;
         } else if (this.refSub.getBoolean() && !flag2) {
            this.flag = false;
         } else {
            switch (mode) {
               case REF:
                  this.matches(flag2);
                  break;
               case REFAlt:
                  this.apply_14(flag2);
                  break;
               case REFNext:
                  if (flag2) {
                     if (this.matches(true)) {
                        this.updateMain();
                     }
                  } else {
                     this.update_11();
                  }
                  break;
               case REFMain:
                  this.apply_11(flag2);
                  break;
               case REFSub:
                  if (flag2) {
                     this.matches(true);
                  }

                  this.apply(this.ref_25.getDoubleMain(), 1.0);
                  break;
               case REFExtra:
                  this.apply_12(flag2);
                  break;
               case REFCore:
                  this.apply_15(flag2);
                  break;
               case REFAux:
                  this.applyCore(flag2);
                  break;
               case REF_8:
                  this.updateExt();
                  break;
               case REF_9:
                  this.updateNext();
                  break;
               case REF_10:
                  this.applyExtra(flag2);
                  break;
               case REF_11:
                  this.applyAlt(flag2);
                  break;
               case REF_12:
                  this.apply_18(flag2);
                  break;
               case REF_13:
                  this.applyAux(flag2);
                  break;
               case REF_14:
                  this.applySub(flag2);
                  break;
               case REF_15:
                  this.apply_17(flag2);
                  break;
               case REF_16:
                  this.apply_16(flag2);
                  break;
               case REF_17:
                  this.apply(flag2);
                  break;
               case REF_18:
                  this.applyNext(flag2);
                  break;
               case REF_19:
                  this.updateSub();
                  break;
               case REF_20:
                  this.applyEx(flag2);
            }
         }
      } else {
         this.flag = false;
      }
   }

   public boolean matches(boolean bl) {
      if (!bl) {
         return false;
      } else if (!MC.player.isInFluid() && !MC.player.isClimbing() && !MC.player.isRiding()) {
         MC.player.jump();
         return true;
      } else {
         return false;
      }
   }

   public int getIntAlt() {
      StatusEffectInstance statusEffectInstance = MC.player.getStatusEffect(StatusEffects.SPEED);
      return statusEffectInstance == null ? 0 : statusEffectInstance.getAmplifier();
   }

   public float getFloat() {
      return GuiComponent15.computeFloat(MC.player);
   }

   public double getDouble() {
      return GuiComponent15.computeDouble(MC.player);
   }

   public void apply(double d, double e) {
      Vec3d vec = MC.player.getVelocity();
      MC.player.setVelocity(GuiComponent15.computeVec3d(vec, d, e, this.getFloat()));
   }

   public void updateCore() {
      this.apply(this.getDouble(), 1.0);
   }

   public void apply(double d) {
      Vec3d vec = MC.player.getVelocity();
      MC.player.setVelocity(vec.x * d, vec.y, vec.z * d);
   }

   public boolean checkAlt() {
      return MC.player.input != null && MC.player.input.playerInput != null ? MC.player.input.playerInput.left() || MC.player.input.playerInput.right() : false;
   }

   public void apply_14(boolean bl) {
      if (bl) {
         double dVal = Math.max(this.refAlt.getDoubleMain(), this.getDouble());
         this.flag = this.matches(true) && MC.player.getVelocity().y > 0.0;
         if (this.flag) {
            this.apply(dVal, 1.0);
         }
      } else if (this.flag) {
         this.flag = false;
         if (MC.player.isInFluid() || MC.player.isClimbing()) {
            return;
         }

         Vec3d vec = MC.player.getVelocity();
         MC.player.setVelocity(vec.x, Math.min(vec.y, -1.0), vec.z);
      }
   }

   public void updateMain() {
      MC.player.setVelocity(GuiComponent15.computeVec3d(MC.player.getVelocity(), this.refAlt.getDoubleMain(), this.refMain.getDoubleMain(), this.getFloat()));
   }

   public void update_11() {
      Vec3d vec = MC.player.getVelocity();
      float fVal = 1.0F + this.refNext.getFloat();
      MC.player.setVelocity(vec.x * fVal, vec.y, vec.z * fVal);
   }

   public void apply_11(boolean bl) {
      if (bl) {
         this.count = 0;
         if (this.matches(true) && this.ref_11.getBoolean()) {
            Vec3d vec = MC.player.getVelocity();
            MC.player.setVelocity(vec.x, 0.4, vec.z);
         }
      } else {
         this.count++;
      }

      if (GuiComponent15.matches(MC.player)) {
         int num = this.getIntAlt();
         if (this.ref_9.getBoolean()) {
            Vec3d vec2 = MC.player.getVelocity();
            double dVal = 1.0 + 0.00718 * this.ref_10.getDoubleMain();
            MC.player.setVelocity(vec2.x * dVal, vec2.y, vec2.z * dVal);
         }

         if (bl) {
            this.apply(Math.max(this.getDouble(), 0.281 + 0.2 * num), 1.0);
         } else if (this.ref_12.getBoolean()) {
            this.apply(Math.max(this.getDouble(), 0.2 + 0.2 * num), 0.7);
         }

         if (this.refExtra.getBoolean() && !bl) {
            if (this.count == this.refAux.getInt()) {
               Vec3d vec3 = GuiComponent15.computeVec3d(MC.player.getVelocity(), this.getDouble(), 1.0, this.getFloat());
               MC.player.setVelocity(vec3.x, vec3.y - 0.1523351824467155 * this.refCore.getDoubleMain(), vec3.z);
            }

            if (this.ref_8.getBoolean() && MC.player.hurtTime >= 5 && MC.player.getVelocity().y >= 0.0) {
               Vec3d vec4 = MC.player.getVelocity();
               MC.player.setVelocity(vec4.x, vec4.y - 0.1, vec4.z);
            }
         }

         if (this.ref_13.getBoolean() && MC.player.hurtTime >= 1) {
            this.apply(Math.max(this.getDouble(), 0.5), 1.0);
         }
      }
   }

   public void apply_12(boolean bl) {
      if (bl && this.matches(true)) {
         Vec3d vec = MC.player.getVelocity();
         MC.player.setVelocity(vec.x * 1.1, vec.y, vec.z * 1.1);
      }

      if (GuiComponent15.matches(MC.player)) {
         this.updateCore();
      }
   }

   public void apply_15(boolean bl) {
      if (GuiComponent15.matches(MC.player)) {
         if (bl) {
            Vec3d vec = MC.player.getVelocity();
            MC.player.setVelocity(vec.x, 0.419652, vec.z);
            this.updateCore();
         } else {
            Vec3d vec2 = MC.player.getVelocity();
            if (vec2.x * vec2.x + vec2.z * vec2.z < 0.04) {
               this.updateCore();
            }
         }
      }
   }

   public void applyCore(boolean bl) {
      if (bl) {
         this.matches(true);
      }

      if (this.ref_14.getBoolean() && MC.player.isSprinting() && (bl || this.countAlt == 11)) {
         Vec3d vec = MC.player.getVelocity();
         MC.player.setVelocity(GuiComponent15.computeVec3d(vec, this.getDouble(), this.ref_15.getDoubleMain(), this.getFloat()));
      }

      if (this.ref_16.getBoolean() && MC.player.getVelocity().y > 0.003 && MC.player.isSprinting()) {
         this.apply(1.00075);
      }
   }

   public void updateExt() {
      if (MC.player.isOnGround()) {
         this.matches(true);
      }

      if (this.countAlt == 1) {
         this.apply(1.04);
      } else if (this.countAlt >= 2 && this.countAlt <= 4) {
         this.apply(1.02);
      }
   }

   public void updateNext() {
      if (GuiComponent15.matches(MC.player)) {
         double dVal = this.ref_18.getDoubleMain();
         Box box = MC.player.getBoundingBox().expand(dVal);
         List list = MC.world.getOtherEntities(MC.player, box, entity -> entity instanceof LivingEntity && !(entity instanceof ArmorStandEntity));
         int num = 0;

         for (Entity entity2 : (Iterable<Entity>)list) {
            if (box.intersects(entity2.getBoundingBox())) {
               num++;
            }
         }

         if (num != 0) {
            double dVal2 = Math.toRadians(MC.player.getYaw());
            double dVal3 = this.ref_17.getDoubleMain() * num;
            MC.player.addVelocity(-Math.sin(dVal2) * dVal3, 0.0, Math.cos(dVal2) * dVal3);
         }
      }
   }

   public void applyExtra(boolean bl) {
      if (bl) {
         if (this.matches(true)) {
            this.countExtra = 0;
         } else if (this.countExtra != -1) {
            this.countExtra = -1;
         }
      }

      if (this.countExtra >= 0) {
         this.countExtra++;
         int num = this.getIntAlt();
         boolean flag2 = this.checkAlt();
         if (this.countExtra == 1) {
            this.apply(flag2 ? 0.3345 : 0.3355 * (1.0 + num * 0.3819), 1.0);
         } else if (this.countExtra == 2) {
            if (MC.player.isSprinting()) {
               this.apply(flag2 ? 0.3235 : 0.3284 * (1.0 + num * 0.355), 1.0);
            }
         } else if (this.countExtra == 4) {
            Vec3d vec = MC.player.getVelocity();
            MC.player.setVelocity(vec.x, -0.376, vec.z);
         } else if (this.countExtra == 6) {
            if (this.getDouble() > 0.298) {
               this.apply(0.298, 1.0);
            }

            this.countExtra = -1;
         } else if (this.countExtra > 8) {
            this.countExtra = -1;
         }
      }
   }

   public void applyAlt(boolean bl) {
      if (bl) {
         if (this.matches(true)) {
            this.countExtra = 0;
            boolean flag2 = this.getIntAlt() != 0;
            this.apply(flag2 ? 0.771 : 0.5, 1.0);
         } else if (this.countExtra != -1) {
            this.countExtra = -1;
         }
      }

      if (this.countExtra >= 0) {
         this.countExtra++;
         boolean flag3 = this.getIntAlt() != 0;
         if (this.countExtra == 1) {
            this.apply(flag3 ? 0.605 : 0.31, 1.0);
         } else if (this.countExtra == 2) {
            this.apply(flag3 ? 0.57 : 0.29, 1.0);
            Vec3d vec = MC.player.getVelocity();
            MC.player.setVelocity(vec.x, flag3 ? -0.5 : -0.37, vec.z);
         } else if (this.countExtra == 3) {
            this.apply(flag3 ? 0.595 : 0.27, 1.0);
         } else if (this.countExtra == 4) {
            this.apply(flag3 ? 0.595 : 0.28, 1.0);
            this.countExtra = -1;
         } else if (this.countExtra > 6) {
            this.countExtra = -1;
         }
      }

      if (!bl && Math.abs(MC.player.fallDistance) > 0.0 && this.getIntAlt() != 0) {
         this.apply(1.055);
      }
   }

   public void apply_18(boolean bl) {
      if (bl && MC.options.jumpKey.isPressed() && this.matches(true)) {
      }

      if (GuiComponent15.matches(MC.player) && this.check() && !MC.options.jumpKey.isPressed()) {
         int num = this.getIntAlt();
         boolean flag2 = num > 0;
         double dVal = flag2 ? 0.59 : (this.checkAlt() ? 0.41 : 0.42);
         this.apply(dVal, 1.0);
         Vec3d vec = MC.player.getVelocity();
         MC.player.setVelocity(vec.x, 0.005, vec.z);
      }
   }

   public boolean check() {
      Box box = MC.player.getBoundingBox().offset(0.0, -0.005, 0.0);
      return MC.world.getBlockCollisions(MC.player, box).iterator().hasNext();
   }

   public void applyAux(boolean bl) {
      if (bl) {
         if (this.matches(true)) {
            Vec3d vec = MC.player.getVelocity();
            MC.player.setVelocity(vec.x, 0.33, vec.z);
         }

         if (GuiComponent15.matches(MC.player) && this.getDouble() < 0.32) {
            this.apply(1.1);
         }
      } else {
         double dVal = this.getDouble();
         if (this.countAlt == 9 && dVal < 0.29) {
            this.apply(1.007);
         }

         if (this.countAlt == 1 && dVal < 0.2) {
            this.apply(1.01);
         }

         if (MC.player.getVelocity().y > 0.0 && this.countAlt <= 2 && dVal < 0.2) {
            this.apply(1.02);
         }
      }
   }

   public void applySub(boolean bl) {
      if (bl) {
         if (this.countNext > 5) {
            if (MC.player.hurtTime < 1) {
               if (this.getIntAlt() < 1) {
                  boolean flag2 = MC.options.leftKey.isPressed() || MC.options.rightKey.isPressed();
                  this.apply(flag2 ? 1.214 : 1.2174);
               }
            }
         }
      }
   }

   public void apply_17(boolean bl) {
      if (bl) {
         if (this.matches(true)) {
            double dVal = this.flagAlt ? 0.0 : 0.281 + 0.008003278196411223 * this.getIntAlt();
            this.apply(Math.max(this.getDouble(), dVal), 1.0);
         } else {
            this.updateCore();
         }
      } else {
         double dVal2 = 0.0;
         if (this.ref_19.getBoolean()) {
            dVal2 = 4.0E-4 + 7.0E-4 * this.getIntAlt();
         }

         double dVal3 = 0.0;
         if (this.ref_20.getBoolean() && MC.player.getVelocity().y < 0.0 && MC.player.fallDistance < 1.0) {
            dVal3 = 4.0E-4;
         }

         Vec3d vec = MC.player.getVelocity();
         double dVal4 = 1.0 + dVal2;
         MC.player.setVelocity(vec.x * dVal4, vec.y * (1.0 + dVal3), vec.z * dVal4);
      }

      if (this.flagSub) {
         this.flagSub = false;
         double dVal5;
         if (this.value == 0.0 && this.valueNext == 0.0 && this.valueAlt < 0.0) {
            dVal5 = Math.max(this.getDouble(), 0.2857671997172534 * this.getIntAlt());
         } else {
            dVal5 = this.getDouble();
         }

         this.apply(dVal5, 1.0);
      }
   }

   public void apply_16(boolean bl) {
      if (bl) {
         if (this.matches(true)) {
            double dVal = 0.247 + 0.15 * this.getIntAlt();
            this.apply(Math.max(this.getDouble(), dVal), 1.0);
         } else {
            this.updateCore();
         }
      } else {
         if (this.countAlt == 1) {
            this.updateCore();
            Vec3d vec = MC.player.getVelocity();
            MC.player.setVelocity(vec.x, vec.y + 0.0568, vec.z);
         } else if (this.countAlt == 3) {
            this.apply(0.95);
            Vec3d vec2 = MC.player.getVelocity();
            MC.player.setVelocity(vec2.x, vec2.y - 0.13, vec2.z);
         } else if (this.countAlt == 4) {
            Vec3d vec3 = MC.player.getVelocity();
            MC.player.setVelocity(vec3.x, vec3.y - 0.2, vec3.z);
         } else if (this.countAlt == 7 && this.ref_21.getBoolean() && this.checkNext()) {
            Vec3d vec4 = MC.player.getVelocity();
            MC.player.setVelocity(vec4.x, 0.0, vec4.z);
         }

         if (this.checkNext()) {
            this.updateCore();
         }

         if (MC.player.hurtTime == 9) {
            this.apply(Math.max(this.getDouble(), 0.281), 1.0);
         }

         if (this.getIntAlt() == 2 && (this.countAlt == 1 || this.countAlt == 2 || this.countAlt == 5 || this.countAlt == 6 || this.countAlt == 8)) {
            this.apply(1.2);
         }
      }
   }

   public boolean checkNext() {
      Box box = MC.player.getBoundingBox().offset(0.0, -0.66, 0.0);
      return MC.world.getBlockCollisions(MC.player, box).iterator().hasNext() && MC.player.getVelocity().y < 0.0;
   }

   public void apply(boolean bl) {
      if (MC.player.input != null && MC.player.input.playerInput != null && MC.player.input.playerInput.forward()) {
         boolean flag2 = MC.player.getEquippedStack(EquipmentSlot.FEET).isOf(Items.LEATHER_BOOTS);
         double dVal = flag2 ? 1.8 : 1.3;
         if (bl) {
            Vec3d vec = MC.player.getVelocity();
            MC.player.setVelocity(vec.x * dVal, vec.y, vec.z * dVal);
            MC.player.jump();
         }
      }
   }

   public void applyNext(boolean bl) {
      if (MC.player.input != null && MC.player.input.playerInput != null && MC.player.input.playerInput.forward()) {
         boolean flag2 = MC.player.getEquippedStack(EquipmentSlot.FEET).isOf(Items.LEATHER_BOOTS);
         double dVal = flag2 ? 1.2 : 1.05;
         if (bl) {
            Vec3d vec = MC.player.getVelocity();
            MC.player.setVelocity(vec.x * dVal, vec.y, vec.z * dVal);
            MC.player.jump();
            Vec3d vec2 = MC.player.getVelocity();
            MC.player.setVelocity(vec2.x, 0.42, vec2.z);
         } else if (this.countAlt == 1) {
            Vec3d vec3 = MC.player.getVelocity();
            MC.player.setVelocity(vec3.x, -0.0784, vec3.z);
         }
      }
   }

   public void updateSub() {
      UtilComponent utilComponent = RegistryComponent.REF.compute(UtilComponent.class);
      if (utilComponent == null || !utilComponent.check_36()) {
         if (GuiComponent15.matches(MC.player)) {
            if (this.countAux > 0) {
               this.countAux--;
            } else if (this.countCore != 0) {
               this.countAux = this.countCore;
               this.countCore = 0;
            } else {
               this.longValAlt = System.currentTimeMillis();
               this.updateExtra();
               this.countAux = this.ref_23.getInt();
               if (MC.player.hurtTime > 0 && !this.flagNext) {
                  this.flagNext = true;
                  this.flagMain = true;
               } else if (MC.player.hurtTime == 10) {
                  this.countCore = (int)Math.ceil((System.currentTimeMillis() - this.longValAlt) / 50.0);
               }

               if (this.flagNext && this.flagMain) {
                  this.apply(this.ref_22.getDoubleMain(), 1.0);
               }

               if (this.flagNext && MC.player.isOnGround()) {
                  this.matches(true);
               }
            }
         }
      }
   }

   public void updateExtra() {
      this.countCore = 0;
      this.flagNext = false;
      this.longVal = System.currentTimeMillis();
      double dVal = MC.player.getX();
      double dVal2 = MC.player.getY();
      double dVal3 = MC.player.getZ();
      GuiComponent12.applyMain(dVal, dVal2, dVal3, false);
      GuiComponent12.applyMain(dVal, dVal2 + 3.25, dVal3, false);
      GuiComponent12.applyMain(dVal, dVal2, dVal3, false);
      GuiComponent12.applyMain(dVal, dVal2, dVal3, true);
   }

   public void applyEx(boolean bl) {
      if (bl) {
         this.countMain = 1;
      }

      double dVal = MC.player.getVelocity().y;
      double dVal2 = 0.06 + (bl ? 0.12 : 0.21) + dVal / 20.0;
      if (this.getIntAlt() == 1) {
         dVal2 += 0.1;
      }

      if (this.countSub > 0) {
         this.countSub--;

         for (int num = 0; num < this.countSub; num++) {
            dVal2 -= 0.007;
         }
      }

      if (this.countMain == 1 && this.countAlt == 4) {
         Vec3d vec = MC.player.getVelocity();
         MC.player.setVelocity(vec.x, -0.09800000190734863, vec.z);
      }

      float fVal = this.getFloat();
      if (this.ref_24.getBoolean()) {
         fVal = Math.round(fVal / 45.0F) * 45.0F;
      }

      if (!bl && this.countMain != 0) {
         Vec3d vec2 = MC.player.getVelocity();
         MC.player.setVelocity(GuiComponent15.computeVec3d(vec2, dVal2, 1.0, fVal));
      }

      if (GuiComponent15.matches(MC.player) && this.countMain != 0) {
         if (this.matches(true)) {
         }

         MC.player.setSprinting(true);
      }
   }

   public enum Mode {
      REF,
      REFAlt,
      REFNext,
      REFMain,
      REFSub,
      REFExtra,
      REFCore,
      REFAux,
      REF_8,
      REF_9,
      REF_10,
      REF_11,
      REF_12,
      REF_13,
      REF_14,
      REF_15,
      REF_16,
      REF_17,
      REF_18,
      REF_19,
      REF_20;
   }
}
