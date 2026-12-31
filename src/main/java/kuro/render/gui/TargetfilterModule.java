package kuro.render.gui;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kuro.input.InputComponent11;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;

public final class TargetfilterModule {
   public static final MinecraftClient azQ = MinecraftClient.getInstance();

   public static boolean matches(LivingEntity livingEntity, TargetfilterModule.Part arg) {
      if (livingEntity != null && azQ.player != null) {
         ClientPlayerEntity player2 = azQ.player;
         if (livingEntity != player2 && livingEntity != azQ.getCameraEntity()) {
            if (!livingEntity.isAlive() || livingEntity.getHealth() <= 0.0F) {
               return false;
            }

            if (player2.distanceTo(livingEntity) > arg.azV) {
               return false;
            }

            if (arg.azX && !player2.canSee(livingEntity)) {
               return false;
            }

            if (arg.aAa && GuiComponent28.matches(livingEntity)) {
               return false;
            }

            if (arg.aAb != GuiComponent28.Mode.aAj && GuiComponent28.matches(player2, livingEntity, arg.aAb, arg.azV)) {
               return false;
            }

            if (arg.azW < 360.0) {
               double dVal = livingEntity.getX() - player2.getX();
               double dVal2 = livingEntity.getZ() - player2.getZ();
               double dVal3 = livingEntity.getY() + livingEntity.getHeight() / 2.0 - player2.getEyePos().y;
               double dVal4 = Math.sqrt(dVal * dVal + dVal2 * dVal2);
               float fVal = (float)(Math.toDegrees(Math.atan2(dVal2, dVal)) - 90.0);
               float fVal2 = (float)(-Math.toDegrees(Math.atan2(dVal3, dVal4)));
               float fVal3 = Math.abs(InputComponent11.computeFloat(fVal, player2.getYaw()));
               float fVal4 = Math.abs(fVal2 - player2.getPitch());
               if (Math.hypot(fVal3, fVal4) > arg.azW / 2.0) {
                  return false;
               }
            }

            RegistryComponent4 registryComponent4 = RegistryComponent.REF != null ? RegistryComponent.REF.computeAlt("combat.targetfilter") : null;
            if (registryComponent4 != null && registryComponent4.check_36() && registryComponent4 instanceof GuiApi guiApi) {
               return guiApi.matches(livingEntity);
            } else if (livingEntity instanceof PlayerEntity player3 && player3.isSpectator()) {
               return false;
            } else {
               return livingEntity instanceof PlayerEntity && !arg.azY ? false : livingEntity instanceof PlayerEntity || arg.azZ;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static List<LivingEntity> computeList(TargetfilterModule.Part arg) {
      ArrayList list = new ArrayList();
      if (azQ.world != null && azQ.player != null) {
         for (LivingEntity living : GuiComponent9.getList()) {
            if (matches(living, arg)) {
               list.add(living);
            }
         }
         Comparator cmp = switch (arg.aAd) {
            case azR -> Comparator.comparingDouble(livingEntity -> azQ.player.squaredDistanceTo((net.minecraft.entity.Entity)livingEntity));
            case azS -> Comparator.comparingDouble(LivingEntity::getHealth);
            case azT -> Comparator.comparingDouble(LivingEntity::getHealth).reversed();
         };
         list.sort(cmp);
         return list;
      } else {
         return list;
      }
   }

   public static LivingEntity computeLivingEntity(TargetfilterModule.Part arg) {
      if (arg.aAc && GuiComponent23.getEntity() instanceof LivingEntity living && matches(living, arg)) {
         GuiComponent23.apply(living);
         return living;
      }

      List list = computeList(arg);
      if (list.isEmpty()) {
         return null;
      }

      LivingEntity living2 = (LivingEntity)list.get(0);
      GuiComponent23.apply(living2);
      return living2;
   }

   public enum Mode {
      azR,
      azS,
      azT;
   }

   public static final class Part {
      public double azV = 3.0;
      public double azW = 360.0;
      public boolean azX = true;
      public boolean azY = true;
      public boolean azZ = true;
      public boolean aAa = true;
      public GuiComponent28.Mode aAb = GuiComponent28.Mode.aAk;
      public boolean aAc = false;
      public TargetfilterModule.Mode aAd = TargetfilterModule.Mode.azR;

      public static TargetfilterModule.Part get() {
         return new TargetfilterModule.Part();
      }

      public TargetfilterModule.Part computeAlt(double d) {
         this.azV = d;
         return this;
      }

      public TargetfilterModule.Part compute(double d) {
         this.azW = d;
         return this;
      }

      public TargetfilterModule.Part computeNext(boolean bl) {
         this.azX = bl;
         return this;
      }

      public TargetfilterModule.Part computeAlt(boolean bl) {
         this.azY = bl;
         return this;
      }

      public TargetfilterModule.Part computeMain(boolean bl) {
         this.azZ = bl;
         return this;
      }

      public TargetfilterModule.Part computeSub(boolean bl) {
         this.aAa = bl;
         return this;
      }

      public TargetfilterModule.Part compute(GuiComponent28.Mode arg) {
         this.aAb = arg;
         return this;
      }

      public TargetfilterModule.Part compute(boolean bl) {
         this.aAc = bl;
         return this;
      }

      public TargetfilterModule.Part compute(TargetfilterModule.Mode arg) {
         this.aAd = arg;
         return this;
      }
   }
}
