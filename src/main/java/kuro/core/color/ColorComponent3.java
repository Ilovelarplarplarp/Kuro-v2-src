package kuro.core.color;

import java.util.IdentityHashMap;
import java.util.Map;
import kuro.core.cfg.CfgComponent22;
import kuro.core.cfg.CfgComponent6;
import kuro.core.cfg.CfgComponent9;
import kuro.core.event.EventComponent2;
import kuro.core.event.EventComponent3;
import kuro.event.KuroEvent2;
import kuro.event.KuroEvent3;
import kuro.event.KuroEvent6;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.util.PlayerInput;

public final class ColorComponent3 {
   public static final ColorComponent3 REF = new ColorComponent3();
   public static final MinecraftClient MC = MinecraftClient.getInstance();
   public final Map<KeyBinding, Boolean> map = new IdentityHashMap<>();

   public static ColorComponent3 get() {
      return REF;
   }

   public void apply(KeyBinding keyBinding, boolean bl) {
      if (keyBinding != null) {
         this.map.put(keyBinding, bl);
      }
   }

   public void apply(KeyBinding keyBinding) {
      this.map.remove(keyBinding);
   }

   public void update() {
      this.map.clear();
   }

   public boolean matches(KeyBinding keyBinding, boolean bl) {
      Boolean flagObj = this.map.get(keyBinding);
      return flagObj != null ? flagObj : bl;
   }

   @KuroEvent6(get = KuroEvent3.REFSub)
   public void apply(CfgComponent6 arg) {
      if (EventComponent2.REFNext.checkNext() && MC.options != null) {
         PlayerInput playerInput = arg.getPlayerInput();
         if (playerInput != null) {
            GameOptions gameOptions = MC.options;
            arg.apply(
               new PlayerInput(
                  this.matches(gameOptions.forwardKey, playerInput.forward()),
                  this.matches(gameOptions.backKey, playerInput.backward()),
                  this.matches(gameOptions.leftKey, playerInput.left()),
                  this.matches(gameOptions.rightKey, playerInput.right()),
                  this.matches(gameOptions.jumpKey, playerInput.jump()),
                  this.matches(gameOptions.sneakKey, playerInput.sneak()),
                  this.matches(gameOptions.sprintKey, playerInput.sprint())
               )
            );
         }
      }
   }

   @KuroEvent6(get = KuroEvent3.REFSub)
   public void apply(CfgComponent9 arg) {
      if (!arg.checkNext()) {
         EventComponent2.REFAlt.updateSub();
      }
   }

   @KuroEvent6(get = KuroEvent3.REF)
   public void apply(CfgComponent22 arg) {
      EventComponent3 eventComponent3 = EventComponent2.REFAlt;
      if (eventComponent3.checkNext() && !eventComponent3.checkMain()) {
         arg.check();
      }
   }

   static {
      KuroEvent2.REF.applyAlt(REF);
   }
}
