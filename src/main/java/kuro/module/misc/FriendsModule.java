package kuro.module.misc;

import kuro.core.cfg.CfgComponent5;
import kuro.core.ref.RefComponent;
import kuro.core.world.WorldComponent;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gui.GuiComponent18;
import kuro.render.gui.GuiComponent27;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.hit.EntityHitResult;

public class FriendsModule extends RegistryComponent4 {
   public final WorldComponent ref = new WorldComponent("Friend Key", 2);

   public FriendsModule() {
      super("Friends", "Stops combat modules from attacking your friends", RegistryMode.REFExtra);
      this.apply(this.ref);
      this.applyExt(true);
   }

   @KuroEvent6
   public void apply(CfgComponent5 arg) {
      if (this.check_36()) {
         if (this.mc.player != null && this.mc.world != null && !GuiComponent18.matches(this.mc)) {
            if (arg.checkAlt()
               && arg.getInt() == this.ref.getInteger()
               && this.mc.crosshairTarget instanceof EntityHitResult entityHitResult
               && entityHitResult.getEntity() instanceof PlayerEntity player2
               && player2 != this.mc.player) {
               String str = player2.getGameProfile().name();
               boolean flag = RefComponent.REF.matchesAlt(str);
               if (flag) {
                  GuiComponent27.applyMain("§d[Friends] §aAdded §f" + str + " §ato friend list.");
               } else {
                  GuiComponent27.applyMain("§d[Friends] §cRemoved §f" + str + " §cfrom friend list.");
               }
            }
         }
      }
   }
}
