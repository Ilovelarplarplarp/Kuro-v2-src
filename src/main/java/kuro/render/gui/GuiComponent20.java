package kuro.render.gui;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import kuro.core.cfg.CfgComponent15;
import kuro.core.cfg.CfgComponent9;
import kuro.event.KuroEvent2;
import kuro.event.KuroEvent6;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.AttributeModifiersComponent;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.FlyingItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.attribute.EntityAttributeModifier.Operation;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.entity.projectile.thrown.PotionEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.math.Vec3d;

public final class GuiComponent20 {
   public static final GuiComponent20 axQ = new GuiComponent20();
   public static final MinecraftClient axR = MinecraftClient.getInstance();
   public final Map<Integer, GuiComponent20.Part> axS = new HashMap<>();
   public final Map<Integer, GuiComponent20.Entry2> axT = new HashMap<>();
   public final Map<Integer, GuiComponent20.Entry> axU = new HashMap<>();
   public final Map<Integer, Integer> axV = new HashMap<>();
   public boolean axW = false;
   public Vec3d axX = null;
   public ClientWorld clientWorld;
   public int count;
   public float axY = 1.0F;
   public float axZ = 1.0F;
   public int aya = 0;
   public int ayb = 0;
   public float ayc = -1.0F;
   public int ayd = 0;
   public final float[] aye = new float[4];
   public int ayf = 0;
   public int ayg = -1;
   public float ayh;
   public float ayi;
   public float ayj;
   public String ayk = "";
   public static int ayl = 0;

   public static void updateAlt() {
      KuroEvent2.REF.applyAlt(axQ);
   }

   public static float computeFloat(LivingEntity livingEntity) {
      GuiComponent20.Part part = axQ.axS.get(livingEntity.getId());
      return part == null ? Float.NaN : part.amount;
   }

   public static float computeFloatAlt(LivingEntity livingEntity) {
      GuiComponent20.Part part = axQ.axS.get(livingEntity.getId());
      return part == null ? 0.0F : part.ayo;
   }

   public static void apply(LivingEntity livingEntity, float f, float g) {
      GuiComponent20.Part part = axQ.axS.get(livingEntity.getId());
      if (part != null && (!(Math.abs(part.amount - f) < 0.01F) || !(Math.abs(part.ayo - g) < 0.01F))) {
         part.amount = part.ayq = f;
         part.ayo = part.ayt = g;
         part.ayr = part.ays = 0.0F;
      }
   }

   public static float computeFloat(PlayerEntity playerEntity, PlayerEntity playerEntity2) {
      ItemStack stack = playerEntity.getMainHandStack();
      float fVal = computeFloat(1.0F + (float)computeDouble(stack), computeInt(stack, Enchantments.SHARPNESS), 1.0F, true);
      return computeFloat(playerEntity2, fVal) * (playerEntity2 == axR.player ? axQ.axZ : axQ.axY);
   }

   @KuroEvent6
   public void apply(CfgComponent15 arg) {
      ClientPlayerEntity player2 = axR.player;
      if (player2 != null && arg.getLivingEntity() instanceof PlayerEntity) {
         boolean flag = player2.getAttributeValue(EntityAttributes.ATTACK_SPEED) >= 10.0;
         float fVal = flag ? 1.0F : player2.getAttackCooldownProgress(0.5F);
         boolean flag2 = fVal > 0.9F
            && player2.fallDistance > 0.0
            && !player2.isOnGround()
            && !player2.isClimbing()
            && !player2.isTouchingWater()
            && !player2.isSprinting()
            && !player2.hasVehicle();
         float fVal2 = Math.max((float)player2.getAttributeValue(EntityAttributes.ATTACK_DAMAGE), 1.0F + (float)computeDouble(player2.getMainHandStack()));
         int num = computeInt(player2.getMainHandStack(), Enchantments.SHARPNESS);
         if (this.axT.size() > 64) {
            this.axT.clear();
         }

         this.axT.put(arg.getLivingEntity().getId(), new GuiComponent20.Entry2(this.count, computeFloat(fVal2, num, fVal, flag2)));
      }
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (arg.checkNext()) {
         if (axR.world != this.clientWorld) {
            this.clientWorld = axR.world;
            this.axS.clear();
            this.axT.clear();
            this.axU.clear();
            this.axV.clear();
            this.axX = null;
            this.axY = 1.0F;
            this.axZ = 1.0F;
            this.ayg = -1;
            ayl = 0;
            this.ayc = -1.0F;
            this.ayd = 0;
            this.aya = 0;
         }

         if (this.clientWorld != null && axR.player != null) {
            this.count++;
            this.apply(axR.player);
            this.applyAlt(axR.player);
            this.applyNext(axR.player);
            HashSet set = new HashSet();

            for (PlayerEntity player2 : this.clientWorld.getPlayers()) {
               if (player2 != axR.player) {
                  set.add(player2.getId());
                  GuiComponent20.Part part = this.axS
                     .computeIfAbsent(player2.getId(), integer -> new GuiComponent20.Part(player2.getMaxHealth(), this.count, this.aya));
                  this.apply(player2, part);
               }
            }

            this.axS.keySet().retainAll(set);
            this.updateNext();
         }
      }
   }

   public void apply(ClientPlayerEntity clientPlayerEntity) {
      boolean flag = clientPlayerEntity.isDead();
      Vec3d vec = clientPlayerEntity.getEntityPos();
      boolean flag2 = this.axX != null && vec.distanceTo(this.axX) > 12.0 && this.count - this.axV.getOrDefault(clientPlayerEntity.getId(), -100) > 5;
      if (flag && !this.axW || flag2) {
         apply(flag ? "you died: everyone back to full" : "you were teleported: everyone back to full");

         for (GuiComponent20.Part part : this.axS.values()) {
            applyAlt(part, part.ayp);
         }
      }

      this.axW = flag;
      this.axX = vec;
   }

   public static void applyAlt(GuiComponent20.Part arg, float f) {
      arg.amount = arg.ayq = arg.ayp = f;
      arg.ayo = arg.ayr = arg.ays = arg.ayt = 0.0F;
      arg.ayu = -1;
      arg.ayx = 0;
      arg.ayG = 0.0F;
      arg.ayE = null;
   }

   public void apply(PlayerEntity playerEntity, GuiComponent20.Part arg) {
      float fVal = playerEntity.getMaxHealth();
      if (playerEntity.isAlive() && playerEntity.deathTime <= 0) {
         arg.ayD = false;
         Vec3d vec = playerEntity.getEntityPos();
         if (arg.ayE != null
            && this.count - arg.ayF <= 2
            && vec.distanceTo(arg.ayE) > 12.0
            && this.count - this.axV.getOrDefault(playerEntity.getId(), -100) > 5) {
            apply(playerEntity.getNameForScoreboard() + " teleported " + formatText((float)vec.distanceTo(arg.ayE)) + " blocks: back to full");
            applyAlt(arg, fVal);
         }

         arg.ayE = vec;
         arg.ayF = this.count;
         if (!playerEntity.isOnGround() && !playerEntity.isTouchingWater() && !playerEntity.isClimbing()) {
            arg.ayz = Double.isNaN(arg.ayz) ? playerEntity.getY() : Math.max(arg.ayz, playerEntity.getY());
            arg.ayA = false;
         } else {
            if (!arg.ayA && !Double.isNaN(arg.ayz) && playerEntity.isOnGround()) {
               arg.ayC = arg.ayz - playerEntity.getY();
               arg.ayB = this.count;
            }

            arg.ayz = playerEntity.getY();
            arg.ayA = true;
         }

         if (playerEntity.hurtTime > arg.acq) {
            this.apply(playerEntity, arg, fVal);
         }

         arg.acq = playerEntity.hurtTime;
         if (playerEntity.isUsingItem()) {
            if (arg.ayx++ == 0) {
               arg.ayy = playerEntity.getActiveItem().copy();
            }
         } else {
            if (arg.ayx >= 28) {
               this.apply(arg, arg.ayy, 1.0, fVal);
            }

            arg.ayx = 0;
         }

         if (this.count < arg.ayu) {
            this.apply(arg, 1.0F / arg.ayv, fVal);
         }

         if (this.aya > 0) {
            this.apply(arg, 1.0F / this.aya, fVal);
         }

         if (arg.ayG != 0.0F) {
            float fVal2 = Math.abs(arg.ayG) < 0.05F ? arg.ayG : arg.ayG * 0.2F;
            arg.amount = Math.clamp(arg.amount + fVal2, 1.0F, arg.ayp);
            arg.ayG -= fVal2;
         }
      } else {
         if (!arg.ayD) {
            arg.ayD = true;
            this.apply(arg);
            apply(playerEntity.getNameForScoreboard() + " died: back to full");
            applyAlt(arg, fVal);
         }
      }
   }

   public void apply(PlayerEntity playerEntity, GuiComponent20.Part arg, float f) {
      boolean flag = true;
      GuiComponent20.Entry2 entry2 = this.axT.remove(playerEntity.getId());
      float fVal;
      String str;
      if (entry2 != null && this.count - entry2.aymAlt() <= 8) {
         fVal = entry2.aynAlt();
         str = "you";
      } else {
         fVal = this.computeFloat(playerEntity);
         str = "player";
         if (Float.isNaN(fVal)) {
            flag = false;
            if (this.count - arg.ayB <= 3 && arg.ayC > 3.0) {
               fVal = (float)Math.ceil(arg.ayC - 3.0);
               str = "fall";
            } else if (playerEntity.isInLava()) {
               fVal = 4.0F;
               str = "lava";
            } else if (playerEntity.isOnFire()) {
               fVal = 1.0F;
               str = "fire";
            } else {
               fVal = 1.0F;
               str = "unknown";
            }
         }
      }

      float fVal2 = flag ? computeFloat(playerEntity, fVal) : fVal;
      arg.ays += flag ? fVal2 : 0.0F;
      float fVal3 = flag ? fVal2 * this.axY : fVal2;
      if (!flag) {
         arg.ayr -= fVal2;
      }

      float fVal4 = Math.min(arg.ayo, fVal3);
      arg.ayo -= fVal4;
      arg.amount -= fVal3 - fVal4;
      if (arg.amount <= 0.0F) {
         this.applyAlt(arg);
         this.update();
         arg.amount = Math.max(1.0F, arg.amount);
      }

      apply(
         playerEntity.getNameForScoreboard()
            + " hit by "
            + str
            + " raw="
            + formatText(fVal)
            + " afterArmour="
            + formatText(fVal2)
            + " ratio="
            + formatText(this.axY)
            + " -> hp="
            + formatText(arg.amount)
            + " abs="
            + formatText(arg.ayo)
      );
   }

   public float computeFloat(PlayerEntity playerEntity) {
      PlayerEntity player2 = null;
      double dVal = 4.5;

      for (PlayerEntity player3 : this.clientWorld.getPlayers()) {
         if (player3 != playerEntity && player3 != axR.player && matches(player3)) {
            double dVal2 = player3.distanceTo(playerEntity);
            if (dVal2 < dVal) {
               dVal = dVal2;
               player2 = player3;
            }
         }
      }

      if (player2 == null) {
         return Float.NaN;
      }

      ItemStack stack = player2.getMainHandStack();
      boolean flag = !player2.isOnGround() && player2.getY() < player2.lastY;
      return computeFloat(1.0F + (float)computeDouble(stack), computeInt(stack, Enchantments.SHARPNESS), 1.0F, flag);
   }

   public void apply(GuiComponent20.Part arg, ItemStack itemStack, double d, float f) {
      apply("consumed " + itemStack.getItem() + " x" + formatText((float)d) + " at hp=" + formatText(arg.amount));
      if (itemStack.isOf(Items.GOLDEN_APPLE)) {
         this.apply(arg, 1, 100);
         apply(arg, 4.0F);
      } else if (itemStack.isOf(Items.ENCHANTED_GOLDEN_APPLE)) {
         this.apply(arg, 1, 400);
         apply(arg, 16.0F);
      } else if (itemStack.isOf(Items.POTION) || itemStack.isOf(Items.SPLASH_POTION)) {
         PotionContentsComponent potionContentsComponent = (PotionContentsComponent)itemStack.get(DataComponentTypes.POTION_CONTENTS);
         if (potionContentsComponent == null) {
            return;
         }

         for (StatusEffectInstance statusEffectInstance : potionContentsComponent.getEffects()) {
            if (statusEffectInstance.getEffectType().equals(StatusEffects.INSTANT_HEALTH)) {
               this.apply(arg, (float)((4 << statusEffectInstance.getAmplifier()) * d), f);
            } else if (statusEffectInstance.getEffectType().equals(StatusEffects.REGENERATION)) {
               this.apply(arg, statusEffectInstance.getAmplifier(), (int)(statusEffectInstance.getDuration() * d));
            } else if (statusEffectInstance.getEffectType().equals(StatusEffects.ABSORPTION)) {
               apply(arg, 4.0F * (statusEffectInstance.getAmplifier() + 1));
            }
         }
      }
   }

   public static void apply(GuiComponent20.Part arg, float f) {
      if (!(f <= arg.ayo)) {
         arg.ayt = arg.ayt + (f - arg.ayo);
         arg.ayo = f;
      }
   }

   public void apply(GuiComponent20.Part arg, int i, int j) {
      arg.ayv = Math.max(1, 50 >> i);
      arg.ayu = this.count + j;
      arg.ayw = this.count + arg.ayv;
   }

   public void apply(GuiComponent20.Part arg, float f, float g) {
      float fVal = Math.min(f, g - arg.amount);
      if (!(fVal <= 0.0F)) {
         arg.amount += fVal;
         arg.ayr += fVal;
      }
   }

   public void updateNext() {
      HashMap map = new HashMap();

      for (Entity entity2 : this.clientWorld.getEntities()) {
         if (entity2 instanceof ProjectileEntity projectileEntity
            && projectileEntity instanceof FlyingItemEntity flyingItemEntity
            && flyingItemEntity.getStack().isOf(Items.ENDER_PEARL)
            && projectileEntity.getOwner() != null) {
            this.axV.put(projectileEntity.getOwner().getId(), this.count);
         }

         if (entity2 instanceof PotionEntity potionEntity && potionEntity.getStack().isOf(Items.SPLASH_POTION)) {
            map.put(entity2.getId(), new GuiComponent20.Entry(entity2.getEntityPos().add(entity2.getVelocity()), potionEntity.getStack().copy()));
         }
      }

      for (Map.Entry mapEntry : this.axU.entrySet()) {
         if (!map.containsKey(mapEntry.getKey())) {
            GuiComponent20.Entry mapEntry2 = (GuiComponent20.Entry)mapEntry.getValue();

            for (PlayerEntity player2 : this.clientWorld.getPlayers()) {
               GuiComponent20.Part part = this.axS.get(player2.getId());
               if (part != null) {
                  double dVal = player2.getEntityPos().distanceTo(mapEntry2.ayHAlt());
                  if (dVal < 4.0) {
                     this.apply(part, mapEntry2.ayIAlt(), 1.0 - dVal / 4.0, player2.getMaxHealth());
                  }
               }
            }
         }
      }

      this.axU.clear();
      this.axU.putAll(map);
   }

   public void apply(GuiComponent20.Part arg) {
      if (!(arg.ays < 4.0F)) {
         float fVal = this.axY;
         this.axY = computeFloatAlt(this.axY, (arg.ayq + arg.ayr + arg.ayt) / arg.ays, 0.4F);
         apply(
            "death: start="
               + formatText(arg.ayq)
               + " healed="
               + formatText(arg.ayr)
               + " abs="
               + formatText(arg.ayt)
               + " rawTaken="
               + formatText(arg.ays)
               + " estimate was hp="
               + formatText(arg.amount)
               + " ratio "
               + formatText(fVal)
               + " -> "
               + formatText(this.axY)
         );
         this.update();
      }
   }

   public void applyAlt(GuiComponent20.Part arg) {
      if (!(arg.ays < 4.0F)) {
         float fVal = (arg.ayq + arg.ayr + arg.ayt - 1.0F) / arg.ays;
         if (fVal < this.axY) {
            this.axY = computeFloatAlt(this.axY, fVal, 0.5F);
         }
      }
   }

   public void applyNext(ClientPlayerEntity clientPlayerEntity) {
      float fVal = clientPlayerEntity.getHealth() + clientPlayerEntity.getAbsorptionAmount();
      if (clientPlayerEntity.hurtTime > this.ayf && this.ayg < 0 && clientPlayerEntity.isAlive()) {
         PlayerEntity player2 = null;
         double dVal = 4.5;

         for (PlayerEntity player3 : this.clientWorld.getPlayers()) {
            if (player3 != clientPlayerEntity && matches(player3)) {
               double dVal2 = player3.distanceTo(clientPlayerEntity);
               if (dVal2 < dVal) {
                  dVal = dVal2;
                  player2 = player3;
               }
            }
         }

         if (player2 != null && !clientPlayerEntity.isBlocking() && !clientPlayerEntity.isOnFire() && !clientPlayerEntity.isInLava()) {
            boolean flag = !player2.isOnGround() && player2.getY() < player2.lastY;
            ItemStack stack = player2.getMainHandStack();
            float fVal2 = computeFloat(
               clientPlayerEntity, computeFloat(1.0F + (float)computeDouble(stack), computeInt(stack, Enchantments.SHARPNESS), 1.0F, flag)
            );
            StatusEffectInstance statusEffectInstance = clientPlayerEntity.getStatusEffect(StatusEffects.RESISTANCE);
            if (statusEffectInstance != null) {
               fVal2 *= Math.max(0.0F, 1.0F - 0.2F * (statusEffectInstance.getAmplifier() + 1));
            }

            if (fVal2 > 0.5F) {
               float fVal3 = fVal;

               for (float fVal4 : this.aye) {
                  fVal3 = Math.max(fVal3, fVal4);
               }

               this.ayg = this.count;
               this.ayh = fVal2;
               this.ayi = fVal3;
               this.ayj = fVal;
               this.ayk = player2.getNameForScoreboard() + (flag ? " crit" : "") + " with " + stack.getItem();
            }
         }
      }

      if (this.ayg >= 0) {
         this.ayj = Math.min(this.ayj, fVal);
         if (this.count - this.ayg >= 3) {
            float fVal5 = this.ayi - this.ayj;
            if (fVal5 > 0.2F && clientPlayerEntity.isAlive()) {
               float fVal6 = this.axZ;
               this.axZ = computeFloatAlt(this.axZ, fVal5 / this.ayh, 0.3F);
               apply(
                  "you took "
                     + formatText(fVal5)
                     + " from "
                     + this.ayk
                     + ", predicted "
                     + formatText(this.ayh)
                     + ": inRatio "
                     + formatText(fVal6)
                     + " -> "
                     + formatText(this.axZ)
                     + " hp="
                     + formatText(clientPlayerEntity.getHealth())
                     + " food="
                     + clientPlayerEntity.getHungerManager().getFoodLevel()
                     + " sat="
                     + formatText(clientPlayerEntity.getHungerManager().getSaturationLevel())
               );
            }

            this.ayg = -1;
         }
      }

      this.ayf = clientPlayerEntity.hurtTime;
      this.aye[this.count & 3] = fVal;
   }

   public void update() {
      for (GuiComponent20.Part part : this.axS.values()) {
         if (!part.ayD && !(part.ays <= 0.0F)) {
            float fVal = part.ayq + part.ayr + part.ayt - this.axY * part.ays;
            part.ayG = Math.clamp(fVal - part.ayo, 1.0F, part.ayp) - part.amount;
         }
      }
   }

   public static void apply(String string) {
      if (ayl++ < 600) {
         DebugModule.apply("HealthEst", string);
      }
   }

   public static String formatText(float f) {
      return String.format(Locale.ROOT, "%.2f", f);
   }

   public static float computeFloatAlt(float f, float g, float h) {
      return Math.clamp(f + (Math.clamp(g, 0.25F, 4.0F) - f) * h, 0.25F, 4.0F);
   }

   public void applyAlt(ClientPlayerEntity clientPlayerEntity) {
      float fVal = clientPlayerEntity.getHealth();
      boolean flag = clientPlayerEntity.hasStatusEffect(StatusEffects.REGENERATION);
      if (this.ayc >= 0.0F && fVal > this.ayc && fVal - this.ayc <= 1.01F && !flag) {
         if (this.ayd > 0) {
            int num = this.count - this.ayd;
            if (num >= 5 && num <= 600) {
               this.aya = this.aya == 0 ? num : Math.round(this.aya * 0.7F + num * 0.3F);
            }
         }

         this.ayd = this.count;
      }

      if (this.ayc >= 0.0F && fVal < this.ayc) {
         this.ayb = this.count;
      }

      if (fVal >= clientPlayerEntity.getMaxHealth()) {
         this.ayd = 0;
      }

      if (this.aya > 0 && fVal < clientPlayerEntity.getMaxHealth() && !flag && clientPlayerEntity.getHungerManager().getFoodLevel() >= 18) {
         int num2 = this.count - Math.max(this.ayd, this.ayb);
         if (num2 > Math.max(200, this.aya * 3)) {
            this.aya = 0;
            this.ayd = 0;
         }
      }

      this.ayc = fVal;
   }

   public static boolean matches(LivingEntity livingEntity) {
      return livingEntity.handSwinging;
   }

   public static float computeFloat(float f, int i, float g, boolean bl) {
      float fVal = f * (0.2F + g * g * 0.8F);
      if (bl) {
         fVal *= 1.5F;
      }

      float fVal2 = i > 0 ? 0.5F * i + 0.5F : 0.0F;
      return fVal + fVal2 * g;
   }

   public static float computeFloat(float f, float g, float h) {
      float fVal = 2.0F + h / 4.0F;
      float fVal2 = Math.clamp(g - f / fVal, g * 0.2F, 20.0F);
      return f * (1.0F - fVal2 / 25.0F);
   }

   public static float computeFloat(float f, int i) {
      return f * (1.0F - Math.min(i, 20) / 25.0F);
   }

   public static float computeFloat(PlayerEntity playerEntity, float f) {
      double dVal = 0.0;
      double dVal2 = 0.0;
      int num = 0;

      for (EquipmentSlot equipmentSlot : new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET}) {
         ItemStack stack = playerEntity.getEquippedStack(equipmentSlot);
         if (!stack.isEmpty()) {
            AttributeModifiersComponent attributeModifiersComponent = (AttributeModifiersComponent)stack.get(DataComponentTypes.ATTRIBUTE_MODIFIERS);
            if (attributeModifiersComponent != null) {
               for (net.minecraft.component.type.AttributeModifiersComponent.Entry mapEntry : attributeModifiersComponent.modifiers()) {
                  if (mapEntry.slot().matches(equipmentSlot) && mapEntry.modifier().operation() == Operation.ADD_VALUE) {
                     if (mapEntry.attribute().equals(EntityAttributes.ARMOR)) {
                        dVal += mapEntry.modifier().value();
                     } else if (mapEntry.attribute().equals(EntityAttributes.ARMOR_TOUGHNESS)) {
                        dVal2 += mapEntry.modifier().value();
                     }
                  }
               }
            }

            num += computeInt(stack, Enchantments.PROTECTION);
         }
      }

      return computeFloat(computeFloat(f, (float)dVal, (float)dVal2), num);
   }

   public static double computeDouble(ItemStack itemStack) {
      AttributeModifiersComponent attributeModifiersComponent = (AttributeModifiersComponent)itemStack.get(DataComponentTypes.ATTRIBUTE_MODIFIERS);
      if (attributeModifiersComponent == null) {
         return 0.0;
      }

      double dVal = 0.0;

      for (net.minecraft.component.type.AttributeModifiersComponent.Entry mapEntry : attributeModifiersComponent.modifiers()) {
         if (mapEntry.attribute().equals(EntityAttributes.ATTACK_DAMAGE)
            && mapEntry.modifier().operation() == Operation.ADD_VALUE
            && mapEntry.slot().matches(EquipmentSlot.MAINHAND)) {
            dVal += mapEntry.modifier().value();
         }
      }

      return dVal;
   }

   public static int computeInt(ItemStack itemStack, RegistryKey<Enchantment> registryKey) {
      int num = 0;

      for (it.unimi.dsi.fastutil.objects.Object2IntMap.Entry mapEntry : itemStack.getEnchantments().getEnchantmentEntries()) {
         if (((RegistryEntry)mapEntry.getKey()).matchesKey(registryKey)) {
            num += mapEntry.getIntValue();
         }
      }

      return num;
   }

   public record Entry(Vec3d ayH, ItemStack ayI) {

      public Vec3d ayHAlt() {
         return this.ayH;
      }

      public ItemStack ayIAlt() {
         return this.ayI;
      }
   }

   public record Entry2(int aym, float ayn) {

      public int aymAlt() {
         return this.aym;
      }

      public float aynAlt() {
         return this.ayn;
      }
   }

   public static final class Part {
      public float amount;
      public float ayo;
      public float ayp;
      public float ayq;
      public float ayr;
      public float ays;
      public float ayt;
      public int acq;
      public int ayu = -1;
      public int ayv = 50;
      public int ayw;
      public int ayx;
      public ItemStack ayy = ItemStack.EMPTY;
      public double ayz = Double.NaN;
      public boolean ayA = true;
      public int ayB = -100;
      public double ayC;
      public boolean ayD;
      public Vec3d ayE;
      public int ayF;
      public float ayG;

      public Part(float f, int i, int j) {
         this.ayp = f;
         this.amount = this.ayq = f;
      }
   }
}
