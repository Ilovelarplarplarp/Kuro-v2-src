package kuro.module.combat.crystal;

import kuro.core.ref.RefComponent;
import kuro.input.InputComponent11;
import kuro.module.combat.AntiBotModule;
import kuro.module.combat.CrystalAuraModule;
import kuro.module.misc.TeamsModule;
import kuro.module.registry.RegistryComponent;
import kuro.render.gui.GuiComponent23;
import kuro.render.gui.GuiComponent28;
import kuro.render.gui.GuiComponent9;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.player.PlayerEntity;

public final class CrystalComponent6 {
   public static final long LONGVAL = 750L;
   public static final MinecraftClient MC = MinecraftClient.getInstance();
   public int count = -1;
   public long longVal = 0L;

   public void update() {
      this.count = -1;
      this.longVal = 0L;
   }

   public static double computeDouble(CrystalAuraModule arg) {
      return Math.max(arg.get_30().getDoubleMain(), arg.get_19().getDoubleMain()) + 6.0;
   }

   public LivingEntity computeLivingEntity(CrystalAuraModule arg, ClientPlayerEntity clientPlayerEntity) {
      long longVal2 = System.currentTimeMillis();
      if ((this.count != -1 && MC.world != null ? MC.world.getEntityById(this.count) : null) instanceof LivingEntity living
         && longVal2 < this.longVal
         && this.matches(arg, clientPlayerEntity, living)) {
         GuiComponent23.apply(living);
         return living;
      } else {
         if (arg.getCore().getBoolean() && GuiComponent23.getEntity() instanceof LivingEntity living2 && this.matches(arg, clientPlayerEntity, living2)) {
            this.count = living2.getId();
            this.longVal = longVal2 + 750L;
            return living2;
         }

         double dVal = computeDouble(arg);
         LivingEntity living3 = null;
         double dVal2 = Double.MAX_VALUE;

         for (LivingEntity living4 : GuiComponent9.getList()) {
            if (this.matches(arg, clientPlayerEntity, living4)) {
               double dVal3 = this.computeDouble(arg, clientPlayerEntity, living4, dVal);
               if (dVal3 < dVal2) {
                  dVal2 = dVal3;
                  living3 = living4;
               }
            }
         }

         if (living3 != null) {
            this.count = living3.getId();
            this.longVal = longVal2 + 750L;
            GuiComponent23.apply(living3);
         }

         return living3;
      }
   }

   public double computeDouble(CrystalAuraModule arg, ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity, double d) {
      return switch ((CrystalAuraModule.Mode)arg.get_33().getEnum()) {
         case REFAlt -> livingEntity.getHealth() + livingEntity.getAbsorptionAmount();
         case REFNext -> -(livingEntity.getHealth() + livingEntity.getAbsorptionAmount());
         case REFMain -> livingEntity.getArmor();
         case REFSub -> CrystalComponent5.computeDouble(
            clientPlayerEntity.getEyePos(), livingEntity.getBoundingBox().getCenter(), computeFloat(clientPlayerEntity), computeFloatAlt(clientPlayerEntity)
         );
         case REFExtra -> {
            float fVal = CrystalComponent7.computeFloat(clientPlayerEntity, livingEntity, d);
            yield fVal > 0.0F ? -fVal : 8.988465674311579E307;
         }
         case REF -> clientPlayerEntity.squaredDistanceTo(livingEntity);
      };
   }

   public boolean matches(CrystalAuraModule arg, ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity) {
      if (livingEntity == null || livingEntity == clientPlayerEntity || !livingEntity.isAlive() || livingEntity.getHealth() <= 0.0F) {
         return false;
      }

      if (livingEntity == MC.getCameraEntity()) {
         return false;
      }

      if (AntiBotModule.matches(livingEntity)) {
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
      } else if (!arg.get_27().getBoolean()) {
         return false;
      }

      if (arg.get_20().getBoolean() && GuiComponent28.matches(livingEntity)) {
         return false;
      } else {
         double dVal = computeDouble(arg);
         if (!arg.get_13().getBoolean() && !clientPlayerEntity.canSee(livingEntity)) {
            return false;
         } else {
            return clientPlayerEntity.distanceTo(livingEntity) > dVal
               ? false
               : arg.get_35().getEnum() != GuiComponent28.Mode.aAl
                  || !GuiComponent28.matches(clientPlayerEntity, livingEntity, GuiComponent28.Mode.aAl, dVal, entity -> !(entity instanceof EndCrystalEntity));
         }
      }
   }

   public static double computeDouble(LivingEntity livingEntity) {
      int num = computeInt(MC.player);
      int num2 = computeInt(livingEntity);
      return Math.clamp((num + num2) / 100.0, 0.0, 10.0);
   }

   public static int computeInt(Entity entity) {
      if (entity != null && MC.getNetworkHandler() != null) {
         PlayerListEntry playerListEntry = MC.getNetworkHandler().getPlayerListEntry(entity.getUuid());
         return playerListEntry == null ? 0 : playerListEntry.getLatency();
      } else {
         return 0;
      }
   }

   public static float computeFloat(ClientPlayerEntity clientPlayerEntity) {
      return InputComponent11.checkAlt() ? InputComponent11.getFloatAux() : clientPlayerEntity.getYaw();
   }

   public static float computeFloatAlt(ClientPlayerEntity clientPlayerEntity) {
      return InputComponent11.checkAlt() ? InputComponent11.getFloatSub() : clientPlayerEntity.getPitch();
   }
}
