package kuro.module.combat.crystal;

import kuro.module.combat.CrystalAuraModule;
import kuro.module.combat.KillAuraModule;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.LivingEntity;

public final class CrystalComponent8 {
   public static final MinecraftClient MC = MinecraftClient.getInstance();
   public long longVal = 0L;
   public boolean flag;

   public void update() {
      this.longVal = 0L;
      this.flag = false;
   }

   public boolean check() {
      return this.flag;
   }

   public boolean matchesAlt(
      CrystalAuraModule arg, ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity, CrystalComponent2 arg2, boolean bl, boolean bl2
   ) {
      if (!arg.get_28().getBoolean()) {
         return false;
      }

      if (!this.matches(arg, clientPlayerEntity, livingEntity, arg2, bl, bl2)) {
         return false;
      }

      long longVal2 = System.currentTimeMillis();
      if (longVal2 < this.longVal) {
         return false;
      }

      int num = computeInt(arg, arg2);
      return arg2.matches(clientPlayerEntity, num);
   }

   public boolean matchesNext(
      CrystalAuraModule arg, ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity, CrystalComponent2 arg2, boolean bl, boolean bl2
   ) {
      if (!arg.get_28().getBoolean()) {
         return false;
      }

      if (!arg.get_17().getBoolean()) {
         return false;
      }

      if (livingEntity == null || !livingEntity.isAlive() || !livingEntity.isOnGround()) {
         return false;
      }

      if (arg.matchesAlt(livingEntity)) {
         return false;
      }

      if (!this.matches(arg, clientPlayerEntity, livingEntity, arg2, bl, bl2)) {
         return false;
      }

      int num = computeInt(arg, arg2);
      return num != -1 && arg2.computeFloat(clientPlayerEntity, num) >= 0.75F;
   }

   public boolean matches(
      CrystalAuraModule arg, ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity, CrystalComponent2 arg2, boolean bl, boolean bl2
   ) {
      if (livingEntity == null || !livingEntity.isAlive()) {
         return false;
      } else if (bl) {
         return false;
      } else if (!bl2) {
         return false;
      } else if (!arg2.check()) {
         return false;
      } else if (clientPlayerEntity.distanceTo(livingEntity) > arg.get_30().getDoubleMain()) {
         return false;
      } else {
         boolean flag2 = livingEntity.isOnGround();
         if (flag2 && !arg.get_17().getBoolean()) {
            return false;
         } else {
            return !flag2 && !arg.get_10().getBoolean() ? false : computeInt(arg, arg2) != -1;
         }
      }
   }

   public static int computeInt(CrystalAuraModule arg, CrystalComponent2 arg2) {
      return arg.get_15().getBoolean() ? arg2.getIntNext() : arg2.getInt();
   }

   public boolean matches(CrystalAuraModule arg, ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity, CrystalComponent2 arg2) {
      this.flag = false;
      int num = computeInt(arg, arg2);
      if (num == -1) {
         return false;
      }

      if (KillAuraModule.matches(livingEntity)) {
         this.flag = true;
         this.longVal = System.currentTimeMillis() + this.computeLong(arg);
         return true;
      }

      if (!CrystalComponent2.matches(clientPlayerEntity, livingEntity, arg.get_30().getDoubleMain())) {
         return false;
      }

      if (!arg2.matches(clientPlayerEntity, livingEntity, num, arg.get_22().getBoolean())) {
         return false;
      }

      this.longVal = System.currentTimeMillis() + this.computeLong(arg);
      arg.apply(livingEntity);
      return true;
   }

   public long computeLong(CrystalAuraModule arg) {
      return arg.get_29().getBoolean() ? 0L : (long)arg.get_31().getDoubleSub();
   }
}
