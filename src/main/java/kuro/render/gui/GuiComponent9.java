package kuro.render.gui;

import java.util.ArrayList;
import java.util.List;
import kuro.core.cfg.CfgComponent9;
import kuro.event.KuroEvent2;
import kuro.event.KuroEvent6;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.TypeFilter;
import net.minecraft.util.math.Box;

public final class GuiComponent9 {
   public static final GuiComponent9 azI = new GuiComponent9();
   public static final double azJ = 24.0;
   public static final double azK = 576.0;
   public static final int azL = 256;
   public final List<LivingEntity> azM = new ArrayList<>(64);
   public final List<PlayerEntity> azN = new ArrayList<>(16);
   public final List<LivingEntity> azO = new ArrayList<>(256);
   public int count;
   public int azP = -1;

   public static void updateAlt() {
      KuroEvent2.REF.applyAlt(azI);
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (arg.get() == CfgComponent9.Mode.REF) {
         this.count++;
      }
   }

   public static List<LivingEntity> getList() {
      azI.updateNext();
      return azI.azM;
   }

   public static List<PlayerEntity> getListAlt() {
      azI.updateNext();
      return azI.azN;
   }

   public static double computeDouble(Entity entity) {
      MinecraftClient minecraftClient = MinecraftClient.getInstance();
      ClientPlayerEntity player2 = minecraftClient.player;
      if (player2 != null && entity != null) {
         double dVal = entity.getX() - player2.getX();
         double dVal2 = entity.getZ() - player2.getZ();
         return dVal * dVal + dVal2 * dVal2;
      } else {
         return Double.MAX_VALUE;
      }
   }

   public static boolean matches(Entity entity) {
      return computeDouble(entity) <= 576.0;
   }

   public void updateNext() {
      if (this.azP != this.count) {
         this.azP = this.count;
         this.update();
      }
   }

   public void update() {
      this.azM.clear();
      this.azN.clear();
      this.azO.clear();
      MinecraftClient minecraftClient = MinecraftClient.getInstance();
      ClientPlayerEntity player2 = minecraftClient.player;
      if (player2 != null && minecraftClient.world != null) {
         double dVal = player2.getX();
         double dVal2 = player2.getZ();
         Box box = new Box(dVal - 24.0, minecraftClient.world.getBottomY(), dVal2 - 24.0, dVal + 24.0, minecraftClient.world.getTopYInclusive(), dVal2 + 24.0);
         minecraftClient.world
            .collectEntitiesByType(
               TypeFilter.instanceOf(LivingEntity.class),
               box,
               livingEntity -> livingEntity != player2 && livingEntity.isAlive() && !livingEntity.isRemoved(),
               this.azO,
               256
            );

         for (int num = 0; num < this.azO.size(); num++) {
            LivingEntity living = this.azO.get(num);
            double dVal3 = living.getX() - dVal;
            double dVal4 = living.getZ() - dVal2;
            if (!(dVal3 * dVal3 + dVal4 * dVal4 > 576.0)) {
               this.azM.add(living);
               if (living instanceof PlayerEntity player3) {
                  this.azN.add(player3);
               }
            }
         }
      }
   }
}
