package kuro.module.combat.crystal;

import kuro.module.combat.CrystalAuraModule;
import kuro.render.gui.GuiComponent6;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.DamageUtil;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Difficulty;

public final class CrystalComponent3 {
   public static final float AMOUNT = 6.0F;
   public static final float AMOUNTAlt = 85.0F;
   public static final MinecraftClient MC = MinecraftClient.getInstance();
   public static final double VALUE = 0.4;
   public static final double VALUEAlt = 0.5;

   public static float computeFloatAlt(LivingEntity livingEntity, Vec3d vec3d) {
      if (livingEntity != null && vec3d != null && MC.world != null) {
         return !livingEntity.isDead() && !(livingEntity.getHealth() <= 0.0F) ? GuiComponent6.computeFloat(livingEntity, vec3d, 6.0F) : 0.0F;
      } else {
         return 0.0F;
      }
   }

   public static float computeFloatNext(LivingEntity livingEntity, Vec3d vec3d, double d) {
      if (livingEntity != null && vec3d != null && MC.world != null) {
         if (livingEntity.isDead() || livingEntity.getHealth() <= 0.0F) {
            return 0.0F;
         } else {
            return d <= 0.0 ? computeFloatAlt(livingEntity, vec3d) : computeFloat(livingEntity, vec3d, livingEntity.getVelocity().multiply(d));
         }
      } else {
         return 0.0F;
      }
   }

   public static float computeFloatAlt(LivingEntity livingEntity, Vec3d vec3d, double d) {
      if (livingEntity != null && vec3d != null && MC.world != null) {
         if (livingEntity.isDead() || livingEntity.getHealth() <= 0.0F) {
            return 0.0F;
         }

         if (d <= 0.0) {
            return computeFloatAlt(livingEntity, vec3d);
         }

         Vec3d vec = livingEntity.getVelocity();
         double dVal = livingEntity.isOnGround() ? Math.min(0.4, vec.y / 2.0 + 0.4) : 0.4;
         double dVal2 = Math.min(dVal * d, 0.5);
         return computeFloat(livingEntity, vec3d, new Vec3d(vec.x * d, dVal2, vec.z * d));
      } else {
         return 0.0F;
      }
   }

   public static float computeFloat(LivingEntity livingEntity, Vec3d vec3d, Vec3d vec3d2) {
      if (vec3d2.lengthSquared() < 1.0E-6) {
         return computeFloatAlt(livingEntity, vec3d);
      }

      Vec3d vec = livingEntity.getEntityPos().add(vec3d2);
      Box box = livingEntity.getBoundingBox().offset(vec3d2);
      double dVal = 12.0;
      double dVal2 = vec.distanceTo(vec3d);
      if (dVal2 > dVal) {
         return 0.0F;
      }

      double dVal3 = 1.0 - dVal2 / dVal;
      dVal3 *= GuiComponent6.computeFloat(vec3d, box, livingEntity);
      return (float)((dVal3 * dVal3 + dVal3) / 2.0 * 7.0 * dVal + 1.0);
   }

   public static double computeDouble(LivingEntity livingEntity, Vec3d vec3d) {
      return computeDouble(livingEntity, vec3d, Vec3d.ZERO);
   }

   public static double computeDouble(LivingEntity livingEntity, Vec3d vec3d, Vec3d vec3d2) {
      if (livingEntity != null && vec3d != null && vec3d2 != null) {
         double dVal = 12.0;
         double dVal2 = livingEntity.getEntityPos().add(vec3d2).distanceTo(vec3d);
         if (dVal2 > dVal) {
            return 0.0;
         }

         double dVal3 = 1.0 - dVal2 / dVal;
         return (dVal3 * dVal3 + dVal3) / 2.0 * 7.0 * dVal + 1.0;
      } else {
         return 0.0;
      }
   }

   public static float computeFloat(LivingEntity livingEntity, Vec3d vec3d) {
      return computeFloat(livingEntity, computeFloatAlt(livingEntity, vec3d));
   }

   public static float computeFloatMain(LivingEntity livingEntity, Vec3d vec3d, double d) {
      return computeFloat(livingEntity, computeFloatNext(livingEntity, vec3d, d));
   }

   public static float computeFloat(LivingEntity livingEntity, Vec3d vec3d, double d) {
      return computeFloat(livingEntity, computeFloatAlt(livingEntity, vec3d, d));
   }

   public static double getDouble() {
      return MC.world != null && MC.world.getDifficulty() == Difficulty.HARD ? 1.5 : 1.0;
   }

   public static float computeFloat(ClientPlayerEntity clientPlayerEntity, Vec3d vec3d) {
      if (clientPlayerEntity == null) {
         return 0.0F;
      }

      float fVal = computeFloat((LivingEntity)clientPlayerEntity, vec3d);
      float fVal2 = computeFloatMain(clientPlayerEntity, vec3d, 1.0);
      return Math.max(fVal, fVal2);
   }

   public static float computeFloat(LivingEntity livingEntity, float f) {
      if (!(f <= 0.0F) && MC.world != null) {
         f = DamageUtil.getDamageLeft(
            livingEntity,
            f,
            getDamageSource(),
            (float)livingEntity.getAttributeValue(EntityAttributes.ARMOR),
            (float)livingEntity.getAttributeValue(EntityAttributes.ARMOR_TOUGHNESS)
         );
         f = computeFloatAlt(livingEntity, f);
         f = DamageUtil.getInflictedDamage(f, computeInt(livingEntity));
         return computeFloat(f);
      } else {
         return 0.0F;
      }
   }

   public static boolean matches(CrystalAuraModule arg, ClientPlayerEntity clientPlayerEntity, float f, float g) {
      if (clientPlayerEntity == null) {
         return false;
      }

      if (f > arg.get_11().getDoubleMain().floatValue()) {
         return false;
      }

      if (arg.get_26().getBoolean()) {
         float fVal = clientPlayerEntity.getHealth() + clientPlayerEntity.getAbsorptionAmount();
         if (f + 1.0F >= fVal) {
            return false;
         }
      }

      float fVal2 = arg.get_23().getDoubleMain().floatValue();
      return fVal2 <= 0.0F || g - f >= fVal2;
   }

   public static float computeFloatAlt(LivingEntity livingEntity, float f) {
      StatusEffectInstance statusEffectInstance = livingEntity.getStatusEffect(StatusEffects.RESISTANCE);
      if (statusEffectInstance == null) {
         return f;
      }

      int num = statusEffectInstance.getAmplifier() + 1;
      return Math.max(f * (25.0F - 5.0F * num) / 25.0F, 0.0F);
   }

   public static int computeInt(LivingEntity livingEntity) {
      int num = 0;

      for (EquipmentSlot equipmentSlot : new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET}) {
         ItemStack stack = livingEntity.getEquippedStack(equipmentSlot);
         num += 2 * computeInt(stack, Enchantments.BLAST_PROTECTION);
         num += computeInt(stack, Enchantments.PROTECTION);
      }

      return Math.min(num, 20);
   }

   public static int computeInt(ItemStack itemStack, RegistryKey<Enchantment> registryKey) {
      return CrystalComponent.computeInt(itemStack, registryKey);
   }

   public static DamageSource getDamageSource() {
      return MC.world.getDamageSources().explosion(null, null);
   }

   public static float computeFloat(float f) {
      if (MC.world == null) {
         return f;
      }

      return switch (MC.world.getDifficulty()) {
         case EASY -> Math.min(f / 2.0F + 1.0F, f);
         case HARD -> f * 1.5F;
         default -> f;
      };
   }
}
