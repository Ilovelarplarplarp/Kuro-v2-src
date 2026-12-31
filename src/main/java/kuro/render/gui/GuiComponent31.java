package kuro.render.gui;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;

public class GuiComponent31 {
   public static final GuiComponent31 axN = new GuiComponent31();
   public final MinecraftClient axO = MinecraftClient.getInstance();

   public PlayerEntity getPlayerEntity() {
      if (this.axO.world != null && this.axO.player != null) {
         PlayerEntity player2 = null;
         double dVal = Double.MAX_VALUE;

         for (PlayerEntity player3 : this.axO.world.getPlayers()) {
            if (player3.isAlive() && !player3.equals(this.axO.player)) {
               double dVal2 = this.axO.player.squaredDistanceTo(player3);
               if (dVal2 < dVal) {
                  dVal = dVal2;
                  player2 = player3;
               }
            }
         }

         return player2;
      } else {
         return null;
      }
   }

   public boolean matches(PlayerEntity playerEntity) {
      return playerEntity == null
         ? false
         : (playerEntity.getMainHandStack().getItem() == Items.SHIELD || playerEntity.getOffHandStack().getItem() == Items.SHIELD)
            && playerEntity.isUsingItem();
   }

   public boolean matches(BlockPos blockPos) {
      if (this.axO.world == null) {
         return false;
      }

      Box box = new Box(blockPos.getX(), blockPos.getY(), blockPos.getZ(), blockPos.getX() + 1, blockPos.getY() + 1, blockPos.getZ() + 1);

      for (Entity entity2 : this.axO.world.getEntities()) {
         if (!(entity2 instanceof ItemEntity) && box.intersects(entity2.getBoundingBox())) {
            return true;
         }
      }

      return false;
   }
}
