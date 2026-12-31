package kuro.render.gui;

import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.entity.player.PlayerEntity;

public class GuiScreen extends InventoryScreen {
   public GuiScreen(PlayerEntity playerEntity) {
      super(playerEntity);
   }

   public boolean mouseClicked(Click click, boolean doubled) {
      return false;
   }
}
