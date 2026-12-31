package kuro.command;

import kuro.module.mining.AutoMineModule;
import kuro.render.gui.GuiComponent27;
import kuro.util.text.TextComponent2;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;

public final class CommandComponent10 extends TextComponent2 {
   public static final MinecraftClient MC = MinecraftClient.getInstance();

   public CommandComponent10() {
      super("pos2", "Set AutoMine corner 2 (aim at a block, or give coords)", ".pos2 [x y z]", "p2");
   }

   @Override
   public void apply(String[] strings) {
      BlockPos blockPos = this.computeBlockPos(strings);
      if (blockPos != null) {
         AutoMineModule.applySub(blockPos);
         GuiComponent27.applyNext("AutoMine pos2 set to " + blockPos.getX() + " " + blockPos.getY() + " " + blockPos.getZ());
      }
   }

   public BlockPos computeBlockPos(String[] strings) {
      if (strings.length == 4) {
         if (MC.player == null) {
            GuiComponent27.applyAlt("Join a world first");
            return null;
         }

         try {
            int num = computeInt(strings[1], MC.player.getBlockX());
            int num2 = computeInt(strings[2], MC.player.getBlockY());
            int num3 = computeInt(strings[3], MC.player.getBlockZ());
            return new BlockPos(num, num2, num3);
         } catch (NumberFormatException numberFormatException) {
            GuiComponent27.applyAlt("Invalid coordinates: " + strings[1] + " " + strings[2] + " " + strings[3]);
            return null;
         }
      } else if (strings.length != 1) {
         GuiComponent27.apply("Usage: " + this.getTextNext());
         return null;
      } else if (MC.player == null) {
         GuiComponent27.applyAlt("Join a world first");
         return null;
      } else {
         return MC.crosshairTarget instanceof BlockHitResult blockHitResult && blockHitResult.getType() == Type.BLOCK ? blockHitResult.getBlockPos() : MC.player.getBlockPos();
      }
   }

   public static int computeInt(String string, int i) {
      if (string.startsWith("~")) {
         return string.length() == 1 ? i : i + Integer.parseInt(string.substring(1));
      } else {
         return Integer.parseInt(string);
      }
   }
}
