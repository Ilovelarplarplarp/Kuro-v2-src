package kuro.module.combat.mace;

import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import kuro.input.InputComponent11;
import kuro.module.combat.AutoMaceModule;
import kuro.render.gl.GlComponent5;
import kuro.render.gui.GuiComponent12;
import kuro.render.gui.GuiComponent18;
import net.minecraft.client.MinecraftClient;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.EquippableComponent;
import net.minecraft.component.type.FireworksComponent;
import net.minecraft.component.type.ItemEnchantmentsComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public class MaceComponent {
   public static final MinecraftClient MC = MinecraftClient.getInstance();
   public static final int COUNT = 0;
   public static final int COUNTAlt = 1;
   public static final int COUNTNext = 2;
   public static final int COUNTMain = 3;
   public static final int COUNTSub = 4;
   public static final int COUNTExtra = 5;
   public static final int COUNTCore = 6;
   public static final int COUNTAux = 7;
   public static final int COUNT_8 = 8;
   public static final int COUNT_9 = 9;
   public static final double VALUE = 120.0;
   public static final float AMOUNT = -80.0F;
   public static final long LONGVAL = 800L;
   public final AutoMaceModule ref;
   public int count = 0;
   public int countAlt = -1;
   public int countNext = -1;
   public int countMain = -1;
   public Entity entity;
   public long longVal;
   public long longValAlt;
   public long longValNext;
   public long longValMain;
   public long longValSub;
   public int countSub;
   public boolean flag;
   public double value = Double.NaN;
   public long longValExtra;
   public long longValCore;

   public MaceComponent(AutoMaceModule arg) {
      this.ref = arg;
   }

   public boolean checkExtra() {
      return this.count == 0;
   }

   public void updateMain() {
      if (MC.player != null && MC.world != null && MC.interactionManager != null) {
         this.updateNext();
         if (this.count == 0) {
            if (this.checkAlt()) {
               this.updateSub();
            }
         } else if (GuiComponent18.computeScreen(MC) == null && !MC.player.isUsingItem()) {
            this.updateAlt();
            if (MC.player.isOnGround() || this.entity != null && this.computeDouble(this.entity) < 1.2) {
               this.longValExtra = 0L;
            }

            this.update();
            if (this.checkSub() && this.entity != null && this.matches(this.entity)) {
               this.apply(this.entity);
            }
         }
      } else {
         this.apply(false);
      }
   }

   public boolean checkAlt() {
      return MC.player != null
         && MC.world != null
         && MC.interactionManager != null
         && GuiComponent18.computeScreen(MC) == null
         && !MC.player.isUsingItem()
         && !MC.player.isOnGround()
         && MC.player.isGliding()
         && MC.player.getEquippedStack(EquipmentSlot.CHEST).isOf(Items.ELYTRA);
   }

   public void updateSub() {
      if (!this.checkAlt()) {
         this.apply(false);
      } else {
         this.entity = this.getEntity();
         if (this.entity == null) {
            this.apply(false);
         } else {
            this.countAlt = GuiComponent12.getInt();
            this.countNext = this.getInt();
            if (this.countNext != -1 && this.getIntMain() != -1 && this.getIntNext() != -1) {
               this.value = MC.player.getY();
               this.count = 1;
               this.longVal = 0L;
               this.update();
            } else {
               this.apply(false);
            }
         }
      }
   }

   public void update() {
      long longVal2 = System.currentTimeMillis();
      if (longVal2 >= this.longVal) {
         if (!this.matches(this.entity)) {
            if (this.ref.get_32().getBoolean()) {
               this.count = 0;
               this.updateSub();
            } else {
               this.apply(true);
            }
         } else if (this.count == 1) {
            if (!this.matchesAlt(longVal2)) {
               this.apply(true);
            } else {
               this.count = 8;
               this.longVal = longVal2 + this.ref.get_17().getDoubleMain().longValue();
            }
         } else if (this.count == 8) {
            if (!MC.player.isGliding()) {
               this.apply(true);
            } else {
               if (this.ref.get_43().getEnum() == AutoMaceModule.Mode3.REF) {
                  InputComponent11.apply(MC.player.getYaw(), -80.0F, 10.0F);
               } else {
                  MC.player.setPitch(-80.0F);
               }

               if (!(MC.player.getY() >= this.getDouble()) && longVal2 - this.longValAlt >= this.ref.get_24().getDoubleMain().longValue()) {
                  if (!this.matchesAlt(longVal2)) {
                     this.apply(true);
                  }
               } else {
                  if (MC.player.getY() >= this.getDouble()) {
                     this.value = MC.player.getY();
                     this.count = 2;
                  }
               }
            }
         } else if (this.count == 2) {
            if (!MC.player.isGliding()) {
               if (!this.matches(longVal2)) {
                  this.apply(true);
               }
            } else {
               if (this.computeDouble(this.entity) <= this.ref.getAux().getDoubleMain() && this.getDoubleAlt() >= this.ref.get_14().getDoubleMain()) {
                  this.count = 3;
               }
            }
         } else if (this.count == 3) {
            if (!this.checkMain()) {
               this.apply(true);
            } else {
               this.count = 4;
               this.longVal = longVal2 + this.ref.get_16().getDoubleMain().longValue();
            }
         } else if (this.count == 4) {
            if (this.computeDouble(this.entity) > this.ref.getAux().getDoubleMain() + 1.0 || this.getDoubleAlt() < this.ref.get_14().getDoubleMain()) {
               this.apply(true);
            } else if (!this.check() || !this.matchesAlt(this.entity)) {
               this.apply(true);
            } else if (this.ref.get_19().getBoolean()
               && longVal2 < this.longValExtra
               && !MC.player.isOnGround()
               && MC.player.getEquippedStack(EquipmentSlot.CHEST).isOf(Items.ELYTRA)) {
               this.count = 2;
            } else {
               this.count = 5;
               this.longVal = longVal2 + this.ref.get_47().getDoubleMain().longValue();
            }
         } else if (this.count == 5) {
            if (!this.checkNext()) {
               this.apply(true);
            } else {
               this.count = 6;
               this.longVal = longVal2 + this.ref.getExtra().getDoubleMain().longValue();
            }
         } else if (this.count == 6) {
            if (!this.matchesMain(longVal2)) {
               if (longVal2 > this.longValSub) {
                  this.apply(true);
               }
            } else {
               if (this.ref.get_32().getBoolean()) {
                  this.count = 7;
                  this.longVal = longVal2 + this.ref.getExtra().getDoubleMain().longValue();
               } else {
                  this.apply(true);
               }
            }
         } else if (this.count == 7) {
            if (!this.matchesMain(longVal2)) {
               if (!this.matches(longVal2)) {
                  if (longVal2 > this.longValSub) {
                     this.apply(true);
                  }
               }
            } else if (!this.matchesAlt(longVal2)) {
               this.apply(true);
            } else {
               this.count = 8;
               this.longVal = longVal2 + this.ref.get_17().getDoubleMain().longValue();
            }
         } else {
            if (this.count == 9) {
               if (longVal2 - this.longValCore > 1500L) {
                  this.apply(true);
                  return;
               }

               if (MC.player.isOnGround()) {
                  MC.player.jump();
                  this.countSub = Math.max(this.countSub, 2);
                  this.flag = true;
                  return;
               }

               if (MC.player.getEquippedStack(EquipmentSlot.CHEST).isOf(Items.ELYTRA) && this.matchesMain(longVal2)) {
                  if (this.ref.get_19().getBoolean() && longVal2 < this.longValExtra) {
                     this.count = 8;
                  } else {
                     this.count = 7;
                  }

                  this.longVal = longVal2 + this.ref.getExtra().getDoubleMain().longValue();
               } else if (longVal2 > this.longValSub && this.longValSub != 0L) {
                  this.apply(true);
               }
            }
         }
      }
   }

   public boolean matches(long l) {
      if (!this.ref.get_44().getBoolean()) {
         return false;
      }

      if (!MC.player.isOnGround()) {
         return false;
      }

      if (!MC.player.getEquippedStack(EquipmentSlot.CHEST).isOf(Items.ELYTRA)) {
         return false;
      }

      this.count = 9;
      this.longValCore = l;
      this.longValSub = l + 800L;
      return true;
   }

   public boolean matchesAlt(long l) {
      if (this.ref.get_43().getEnum() == AutoMaceModule.Mode3.REF) {
         InputComponent11.apply(MC.player.getYaw(), -80.0F, 10.0F);
      } else {
         MC.player.setPitch(-80.0F);
      }

      return this.ref.get_19().getBoolean() && l < this.longValExtra ? true : this.matchesNext(l);
   }

   public double getDouble() {
      return this.entity == null ? MC.player.getY() : this.entity.getY() + this.ref.get_45().getDoubleMain();
   }

   public boolean matchesNext(long l) {
      int num = this.getIntMain();
      if (num == -1) {
         return false;
      }

      ItemStack stack = MC.player.getInventory().getStack(num);
      this.matches(num);
      boolean flag2 = MC.interactionManager.interactItem(MC.player, Hand.MAIN_HAND).isAccepted();
      if (flag2) {
         GlComponent5.apply(MC.player, Hand.MAIN_HAND);
         this.longValAlt = l;
         this.longValExtra = l + this.computeLong(stack);
      }

      return flag2;
   }

   public long computeLong(ItemStack itemStack) {
      int num = 1;
      FireworksComponent fireworksComponent = (FireworksComponent)itemStack.get(DataComponentTypes.FIREWORKS);
      if (fireworksComponent != null) {
         num = Math.max(1, fireworksComponent.flightDuration());
      }

      return Math.max(250L, ((num + 1L) * 10L - 5L) * 50L);
   }

   public boolean checkMain() {
      if (!MC.player.getEquippedStack(EquipmentSlot.CHEST).isOf(Items.ELYTRA)) {
         return true;
      }

      if (this.countNext == -1 || !this.matches(MC.player.getInventory().getStack(this.countNext))) {
         this.countNext = this.getInt();
      }

      if (this.countNext == -1) {
         return false;
      }

      this.matches(this.countNext);
      boolean flag2 = MC.interactionManager.interactItem(MC.player, Hand.MAIN_HAND).isAccepted();
      if (flag2) {
         GlComponent5.apply(MC.player, Hand.MAIN_HAND);
         this.countMain = this.countNext;
      }

      return flag2;
   }

   public boolean check() {
      int num = this.getIntNext();
      if (num == -1) {
         return false;
      }

      this.matches(num);
      return MC.player.getMainHandStack().isOf(Items.MACE);
   }

   public boolean matchesAlt(Entity entity) {
      long longVal2 = System.currentTimeMillis();
      if (longVal2 - this.longValMain < this.ref.get_16().getDoubleMain().longValue()) {
         return false;
      }

      this.ref.apply(entity);
      this.longValMain = longVal2;
      return true;
   }

   public boolean checkNext() {
      if (MC.player.getEquippedStack(EquipmentSlot.CHEST).isOf(Items.ELYTRA)) {
         return true;
      }

      if (this.countMain == -1 || !MC.player.getInventory().getStack(this.countMain).isOf(Items.ELYTRA)) {
         this.countMain = this.getIntAlt();
      }

      if (this.countMain == -1) {
         return false;
      }

      this.matches(this.countMain);
      boolean flag2 = MC.interactionManager.interactItem(MC.player, Hand.MAIN_HAND).isAccepted();
      if (flag2) {
         GlComponent5.apply(MC.player, Hand.MAIN_HAND);
      }

      return flag2;
   }

   public boolean matchesMain(long l) {
      if (MC.player.isOnGround() || !MC.player.getEquippedStack(EquipmentSlot.CHEST).isOf(Items.ELYTRA)) {
         return false;
      }

      if (MC.player.isGliding()) {
         this.longValSub = 0L;
         return true;
      }

      if (this.longValSub == 0L) {
         this.longValSub = l + 800L;
      }

      if (l > this.longValSub) {
         return false;
      }

      this.countSub = Math.max(this.countSub, 2);
      this.flag = true;
      MC.options.jumpKey.setPressed(true);
      return false;
   }

   public void updateNext() {
      if (this.countSub > 0) {
         MC.options.jumpKey.setPressed(true);
         this.countSub--;
      } else if (this.flag) {
         MC.options.jumpKey.setPressed(false);
         this.flag = false;
      }
   }

   public boolean checkSub() {
      return this.count != 0 && this.count != 6 && this.count != 7 && this.count != 8;
   }

   public Entity getEntity() {
      Entity entity2 = null;
      double dVal = Double.MAX_VALUE;
      double dVal2 = this.ref.get_15().getDoubleMain();

      for (Entity entity3 : MC.world.getOtherEntities(MC.player, MC.player.getBoundingBox().expand(dVal2))) {
         if (this.matches(entity3) && MC.player.canSee(entity3)) {
            double dVal3 = this.computeDouble(entity3);
            if (!(dVal3 > dVal2)) {
               float[] fValArr = this.compute(this.computeVec3dAlt(entity3));
               double dVal4 = Math.hypot(this.computeFloat(fValArr[0], MC.player.getYaw()), fValArr[1] - MC.player.getPitch());
               if (!(this.ref.get_20().getDoubleMain() < 360.0) || !(dVal4 > this.ref.get_20().getDoubleMain() / 2.0)) {
                  double dVal5 = dVal3 + dVal4 * 0.75;
                  if (dVal5 < dVal) {
                     dVal = dVal5;
                     entity2 = entity3;
                  }
               }
            }
         }
      }

      return entity2;
   }

   public boolean matches(Entity entity) {
      if (entity != null && entity != MC.player && entity != MC.getCameraEntity()) {
         if (!(entity instanceof LivingEntity living && living.isAlive())) {
            return false;
         } else if (MC.player.distanceTo(entity) > this.ref.get_15().getDoubleMain()) {
            return false;
         } else if (!MC.player.canSee(entity)) {
            return false;
         } else {
            return entity instanceof PlayerEntity ? this.ref.get_18().getBoolean() : this.ref.get_38().getBoolean();
         }
      } else {
         return false;
      }
   }

   public Vec3d computeVec3dAlt(Entity entity) {
      Box box = entity.getBoundingBox();
      double dVal = Math.clamp(entity.getEyeY() - 0.2, box.minY + 0.1, box.maxY - 0.1);
      return new Vec3d((box.minX + box.maxX) * 0.5, dVal, (box.minZ + box.maxZ) * 0.5);
   }

   public float[] compute(Vec3d vec3d) {
      Vec3d vec = vec3d.subtract(MC.player.getEyePos());
      double dVal = Math.sqrt(vec.x * vec.x + vec.z * vec.z);
      float fVal = (float)Math.toDegrees(Math.atan2(vec.z, vec.x)) - 90.0F;
      float fVal2 = (float)(-Math.toDegrees(Math.atan2(vec.y, dVal)));
      return new float[]{fVal, Math.clamp(fVal2, -90.0F, 90.0F)};
   }

   public void apply(Entity entity) {
      float[] fValArr = this.compute(this.computeVec3d(entity));
      if (this.ref.getExt().getBoolean()) {
         fValArr = this.compute(fValArr);
      }

      long longVal2 = System.nanoTime();
      double dVal = this.longValNext == 0L ? 0.016 : Math.min(0.1, (longVal2 - this.longValNext) / 1.0E9);
      float fVal = this.computeFloat(fValArr[0], MC.player.getYaw());
      float fVal2 = fValArr[1] - MC.player.getPitch();
      float fVal3 = Math.clamp((float)(1.0 - Math.exp(-120.0 * dVal)), 0.0F, 1.0F);
      float fVal4 = MC.player.getYaw() + fVal * fVal3;
      float fVal5 = Math.clamp(MC.player.getPitch() + fVal2 * fVal3, -90.0F, 90.0F);
      if (this.ref.get_43().getEnum() == AutoMaceModule.Mode3.REF) {
         InputComponent11.apply(fVal4, fVal5, 10.0F);
      } else {
         MC.player.setYaw(fVal4);
         MC.player.setPitch(fVal5);
         MC.player.lastYaw = fVal4;
         MC.player.lastPitch = fVal5;
      }

      this.longValNext = longVal2;
   }

   public Vec3d computeVec3d(Entity entity) {
      Vec3d vec = this.computeVec3dAlt(entity);
      double dVal = this.ref.get_36().getDoubleMain();
      if (dVal <= 0.0) {
         return vec;
      }

      Vec3d vec2 = MC.player.getEyePos();
      double dVal2 = vec.x - vec2.x;
      double dVal3 = vec.z - vec2.z;
      double dVal4 = Math.sqrt(dVal2 * dVal2 + dVal3 * dVal3);
      if (dVal4 < 1.0E-4) {
         return vec;
      }

      double dVal5 = -dVal3 / dVal4;
      double dVal6 = dVal2 / dVal4;
      return vec.add(dVal5 * dVal, 0.0, dVal6 * dVal);
   }

   public float[] compute(float[] fs) {
      if (MC.player != null && MC.world != null) {
         Vec3d vec = MC.player.getEyePos();
         double dVal = Math.min(6.0, Math.max(2.0, MC.player.getVelocity().length() * 4.0));
         if (!this.matches(vec, fs[0], fs[1], dVal)) {
            return fs;
         }

         for (float fVal = 15.0F; fVal <= 60.0F; fVal += 15.0F) {
            float fVal2 = Math.clamp(fs[1] - fVal, -90.0F, 90.0F);
            if (!this.matches(vec, fs[0], fVal2, dVal)) {
               return new float[]{fs[0], fVal2};
            }
         }

         for (float fVal3 = 20.0F; fVal3 <= 60.0F; fVal3 += 20.0F) {
            if (!this.matches(vec, fs[0] + fVal3, fs[1], dVal)) {
               return new float[]{fs[0] + fVal3, fs[1]};
            }

            if (!this.matches(vec, fs[0] - fVal3, fs[1], dVal)) {
               return new float[]{fs[0] - fVal3, fs[1]};
            }
         }

         return fs;
      } else {
         return fs;
      }
   }

   public boolean matches(Vec3d vec3d, float f, float g, double d) {
      float fVal = (float)Math.toRadians(-f) - (float) Math.PI;
      float fVal2 = (float)Math.toRadians(-g);
      double dVal = Math.cos(fVal) * Math.cos(fVal2);
      double dVal2 = Math.sin(fVal2);
      double dVal3 = Math.sin(fVal) * Math.cos(fVal2);

      for (double dVal4 = 0.5; dVal4 <= d; dVal4 += 0.5) {
         BlockPos blockPos = BlockPos.ofFloored(vec3d.x + dVal * dVal4, vec3d.y + dVal2 * dVal4, vec3d.z + dVal3 * dVal4);
         if (!MC.world.getBlockState(blockPos).getCollisionShape(MC.world, blockPos).isEmpty()) {
            return true;
         }
      }

      return false;
   }

   public float computeFloat(float f, float g) {
      double dVal = Math.toRadians(f - g);
      return Math.clamp((float)Math.toDegrees(Math.atan2(Math.sin(dVal), Math.cos(dVal))), -180.0F, 180.0F);
   }

   public double computeDouble(Entity entity) {
      Vec3d vec = MC.player.getEyePos();
      Box box = entity.getBoundingBox();
      double dVal = Math.clamp(vec.x, box.minX, box.maxX);
      double dVal2 = Math.clamp(vec.y, box.minY, box.maxY);
      double dVal3 = Math.clamp(vec.z, box.minZ, box.maxZ);
      return vec.distanceTo(new Vec3d(dVal, dVal2, dVal3));
   }

   public void updateAlt() {
      if (MC.player.isOnGround()) {
         this.value = Double.NaN;
      } else {
         double dVal = MC.player.getY();
         if (Double.isNaN(this.value) || dVal > this.value) {
            this.value = dVal;
         }
      }
   }

   public double getDoubleAlt() {
      return Double.isNaN(this.value) ? 0.0 : Math.max(0.0, this.value - MC.player.getY());
   }

   public int getInt() {
      for (int num = 0; num < 9; num++) {
         if (this.matches(MC.player.getInventory().getStack(num))) {
            return num;
         }
      }

      return -1;
   }

   public int getIntMain() {
      for (int num = 0; num < 9; num++) {
         ItemStack stack = MC.player.getInventory().getStack(num);
         if (!stack.isEmpty() && stack.getItem() == Items.FIREWORK_ROCKET) {
            return num;
         }
      }

      return -1;
   }

   public int getIntAlt() {
      for (int num = 0; num < 9; num++) {
         if (MC.player.getInventory().getStack(num).isOf(Items.ELYTRA)) {
            return num;
         }
      }

      return -1;
   }

   public int getIntNext() {
      int num = -1;

      for (int num2 = 0; num2 < 9; num2++) {
         ItemStack stack = MC.player.getInventory().getStack(num2);
         if (stack.isOf(Items.MACE)) {
            if (num == -1) {
               num = num2;
            }

            ItemEnchantmentsComponent itemEnchantmentsComponent = stack.getEnchantments();
            if (itemEnchantmentsComponent != null) {
               String str = itemEnchantmentsComponent.toString().toLowerCase();
               if (str.contains("density")) {
                  return num2;
               }

               for (Entry mapEntry : itemEnchantmentsComponent.getEnchantmentEntries()) {
                  String str2 = ((RegistryEntry)mapEntry.getKey()).getIdAsString().toLowerCase();
                  if (str2.contains("density")) {
                     return num2;
                  }
               }
            }
         }
      }

      return num;
   }

   public boolean matches(ItemStack itemStack) {
      EquippableComponent equippableComponent = (EquippableComponent)itemStack.get(DataComponentTypes.EQUIPPABLE);
      return equippableComponent != null && equippableComponent.slot() == EquipmentSlot.CHEST;
   }

   public boolean matches(int i) {
      if (i >= 0 && i < 9) {
         GuiComponent12.applyAlt(i);
         return true;
      } else {
         return false;
      }
   }

   public void apply(boolean bl) {
      if (bl && this.countAlt >= 0 && this.countAlt < 9) {
         GuiComponent12.applyAlt(this.countAlt);
      }

      if (this.flag && MC.options != null) {
         MC.options.jumpKey.setPressed(false);
      }

      this.count = 0;
      this.countAlt = -1;
      this.countNext = -1;
      this.countMain = -1;
      this.entity = null;
      this.longVal = 0L;
      this.longValNext = 0L;
      this.longValMain = 0L;
      this.longValSub = 0L;
      this.countSub = 0;
      this.flag = false;
      this.value = Double.NaN;
      this.longValExtra = 0L;
      this.longValCore = 0L;
   }
}
