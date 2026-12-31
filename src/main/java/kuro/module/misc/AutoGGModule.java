package kuro.module.misc;

import java.util.Locale;
import kuro.core.cfg.CfgComponent2;
import kuro.core.cfg.CfgComponent9;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent12;
import kuro.core.world.WorldComponent5;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;

public class AutoGGModule extends RegistryComponent4 {
   public final WorldComponent12 ref = new WorldComponent12("Message", "gg", "gg", "Good game!", "Kuro+ on top!", "gg wp", "Custom");
   public final WorldComponent5 refAlt = new WorldComponent5("Custom Text", "gg");
   public final WorldComponent10 refNext = new WorldComponent10("Delay", 0.0, 5000.0, 1000.0, 100.0);
   public long longVal = -1L;

   public AutoGGModule() {
      super("Auto GG", "Automatically says GG in chat when the match ends", RegistryMode.REFExtra);
      this.applyAlt(this.ref, this.refAlt, this.refNext);
      this.refAlt.compute(() -> this.ref.matches("Custom"));
   }

   @Override
   public void updateAlt() {
      this.longVal = -1L;
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (this.check_36() && this.mc.player != null) {
         if (this.longVal > 0L && System.currentTimeMillis() - this.longVal >= this.refNext.getLong()) {
            this.longVal = -1L;
            this.updateNext();
         }
      }
   }

   @KuroEvent6
   public void apply(CfgComponent2 arg) {
      if (this.check_36() && this.mc.player != null) {
         if (arg.get() == CfgComponent2.Mode.REFAlt) {
            if (arg.getPacket() instanceof GameMessageS2CPacket gameMessageS2CPacket) {
               String str = gameMessageS2CPacket.content().getString().toLowerCase(Locale.ROOT);
               if (this.matches(str) && this.longVal <= 0L) {
                  this.longVal = System.currentTimeMillis();
               }
            }
         }
      }
   }

   public boolean matches(String string) {
      return string.contains("winner")
         || string.contains("won the game")
         || string.contains("victory")
         || string.contains("1st place")
         || string.contains("game over")
         || string.contains("has won")
         || string.contains("you won")
         || string.contains("bedwars");
   }

   public void updateNext() {
      if (this.mc.player != null && this.mc.getNetworkHandler() != null) {
         String str = this.ref.matches("Custom") ? this.refAlt.getText() : this.ref.getTextMain();

         try {
            this.mc.player.networkHandler.sendChatMessage(str);
         } catch (Throwable err) {
         }
      }
   }
}
