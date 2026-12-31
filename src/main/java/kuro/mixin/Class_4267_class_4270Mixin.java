package kuro.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.gui.screen.world.WorldIcon;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.client.option.ServerList;
import net.minecraft.client.texture.TextureManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(targets = "net/minecraft/class_4267$class_4270")
public class Class_4267_class_4270Mixin {
   @WrapOperation(
      method = "<init>",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/class_8573;method_52202(Lnet/minecraft/class_1060;Ljava/lang/String;)Lnet/minecraft/class_8573;")
   )
   private WorldIcon kuro$ownSlot(
      TextureManager textureManager,
      String string,
      Operation<WorldIcon> operation,
      @Local(argsOnly = true) MultiplayerScreen multiplayerScreen,
      @Local(argsOnly = true) ServerInfo serverInfo
   ) {
      int num = 0;
      ServerList serverList = multiplayerScreen.getServerList();

      for (int num2 = 0; num2 < serverList.size() && serverList.get(num2) != serverInfo; num2++) {
         if (string.equals(serverList.get(num2).address)) {
            num++;
         }
      }

      return (WorldIcon)operation.call(new Object[]{textureManager, num == 0 ? string : string + "#" + num});
   }
}
