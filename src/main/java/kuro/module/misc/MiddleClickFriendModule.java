package kuro.module.misc;

import kuro.core.cfg.CfgComponent7;
import kuro.core.ref.RefComponent;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gui.GuiComponent27;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.hit.EntityHitResult;

public final class MiddleClickFriendModule extends RegistryComponent4 {
   public static final int COUNT = 2;

   public MiddleClickFriendModule() {
      super("Middle Click Friend", "Middle-click a player to friend or unfriend them", RegistryMode.REFExtra);
   }

   @KuroEvent6
   public void apply(CfgComponent7 arg) {
      if (this.check_36() && arg.checkNext() && arg.getIntAlt() == 2) {
         if (this.mc.player != null && this.mc.crosshairTarget instanceof EntityHitResult entityHitResult) {
            if (entityHitResult.getEntity() instanceof PlayerEntity player2) {
               if (player2 != this.mc.player) {
                  String str = player2.getGameProfile().name();
                  boolean flag = RefComponent.REF.matchesAlt(str);
                  GuiComponent27.applyNext("[Friends] " + str + (flag ? " added" : " removed"));
               }
            }
         }
      }
   }
}
