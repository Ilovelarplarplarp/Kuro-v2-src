package kuro.module.combat;

import kuro.core.cfg.CfgComponent11;
import kuro.core.cfg.CfgComponent16;
import kuro.core.world.WorldComponent;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent3;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.input.InputComponent11;
import kuro.module.combat.swap.SwapComponent;
import kuro.module.combat.swap.SwapComponent3;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gui.GuiComponent18;
import kuro.render.gui.GuiComponent3;
import net.minecraft.util.math.BlockPos;

public class SafeAnchorModule extends RegistryComponent4 {
   public final WorldComponent3<SafeAnchorModule.Mode> ref = new WorldComponent3<>(
      "Mode", "SILENT/CAMERA: automated macro. MANUAL: assist mode that automatically swaps hotbar slots as you aim and right-click", SafeAnchorModule.Mode.REF
   );
   public final WorldComponent refAlt = new WorldComponent("Trigger Key", "Keybind that activates safe anchor macro (SILENT/CAMERA)", 71);
   public final WorldComponent10 refNext = new WorldComponent10(
      "Trigger Delay", "Ticks delay after pressing the trigger key before macro starts", 0.0, 0.0, 20.0, 1.0
   );
   public final WorldComponent refMain = new WorldComponent("Activate Key", "Key to activate assist in MANUAL mode (default Right Click)", 1);
   public final WorldComponent8 refSub = new WorldComponent8("Blatant", "Execute everything in 1 tick (SILENT mode only)", false);
   public final WorldComponent10 refExtra = new WorldComponent10("Actions Per Tick", "Max macro actions executed per tick", 1.0, 1.0, 5.0, 1.0);
   public final WorldComponent10 refCore = new WorldComponent10("Place Delay", "Delay before placing anchor (ticks)", 0.0, 0.0, 20.0, 1.0);
   public final WorldComponent10 refAux = new WorldComponent10("Glowstone Delay", "Delay before charging anchor (ticks)", 0.0, 0.0, 20.0, 1.0);
   public final WorldComponent10 ref_8 = new WorldComponent10("Shield Delay", "Delay before placing protective shield block (ticks)", 0.0, 0.0, 20.0, 1.0);
   public final WorldComponent10 ref_9 = new WorldComponent10("Totem Delay", "Delay before swapping to safe slot (ticks)", 1.0, 0.0, 20.0, 1.0);
   public final WorldComponent10 ref_10 = new WorldComponent10("Explode Delay", "Delay before exploding anchor (ticks)", 0.0, 0.0, 20.0, 1.0);
   public final WorldComponent10 ref_11 = new WorldComponent10("Totem Slot", "Hotbar slot for totem/holding item", 9.0, 1.0, 9.0, 1.0);
   public final WorldComponent10 ref_12 = new WorldComponent10("Range", "Targeting range in blocks", 4.5, 3.0, 6.0, 0.1);
   public final WorldComponent10 ref_13 = new WorldComponent10("Rotation Speed", "Rotation speed in deg/s (SILENT/CAMERA mode)", 180.0, 0.0, 360.0, 1.0);
   public final WorldComponent8 ref_14 = new WorldComponent8("Self Protection", "Place protective glowstone block between anchor and self", true);
   public final WorldComponent8 ref_15 = new WorldComponent8("Check Loot", "Abort explosion if armor/sword/totem loot is on anchor", true);
   public final WorldComponent8 ref_16 = new WorldComponent8(
      "Auto Click", "MANUAL mode: click automatically once your crosshair is on target. Off = you right click yourself, the module only swaps slots", true
   );
   public int count = 0;
   public final SwapComponent3 ref_17 = new SwapComponent3(this);
   public final SwapComponent ref_18 = new SwapComponent(this);

   public SafeAnchorModule() {
      super("SafeAnchor", "Blows up respawn anchors without hurting yourself", RegistryMode.REF);
      this.refAlt.compute(() -> this.ref.getEnum() != SafeAnchorModule.Mode.REFNext);
      this.refNext.compute(() -> this.ref.getEnum() != SafeAnchorModule.Mode.REFNext);
      this.refMain.compute(() -> this.ref.getEnum() == SafeAnchorModule.Mode.REFNext);
      this.refSub.compute(() -> this.ref.getEnum() == SafeAnchorModule.Mode.REF);
      this.refExtra.compute(() -> !this.refSub.getBoolean() || this.ref.getEnum() != SafeAnchorModule.Mode.REF);
      this.refCore.compute(() -> !this.refSub.getBoolean() || this.ref.getEnum() != SafeAnchorModule.Mode.REF);
      this.refAux.compute(() -> !this.refSub.getBoolean() || this.ref.getEnum() != SafeAnchorModule.Mode.REF);
      this.ref_8.compute(() -> (!this.refSub.getBoolean() || this.ref.getEnum() != SafeAnchorModule.Mode.REF) && this.ref_14.getBoolean());
      this.ref_9.compute(() -> !this.refSub.getBoolean() || this.ref.getEnum() != SafeAnchorModule.Mode.REF);
      this.ref_10.compute(() -> !this.refSub.getBoolean() || this.ref.getEnum() != SafeAnchorModule.Mode.REF);
      this.ref_13.compute(() -> this.ref.getEnum() != SafeAnchorModule.Mode.REFNext);
      this.ref_16.compute(() -> this.ref.getEnum() == SafeAnchorModule.Mode.REFNext);
      this.apply(
         this.ref,
         this.refAlt,
         this.refNext,
         this.refMain,
         this.refSub,
         this.refExtra,
         this.refCore,
         this.refAux,
         this.ref_8,
         this.ref_9,
         this.ref_10,
         this.ref_11,
         this.ref_12,
         this.ref_13,
         this.ref_14,
         this.ref_15,
         this.ref_16
      );
   }

   public boolean checkAlt() {
      return this.ref_17.check();
   }

   public void apply(boolean bl) {
      this.ref_17.apply(bl);
   }

   public void apply(BlockPos blockPos) {
      this.ref_17.apply(blockPos);
   }

   public int getIntAlt() {
      return this.count;
   }

   public void apply(int i) {
      this.count = i;
   }

   @Override
   public void update() {
      super.update();
      this.ref_17.updateExtra();
      this.ref_18.update();
      this.count = 0;
   }

   @Override
   public void updateAlt() {
      super.updateAlt();
      this.ref_17.updateExtra();
      this.ref_18.update();
      this.count = 0;
      InputComponent11.updateCore();
   }

   public boolean check() {
      int num = this.ref.getEnum() == SafeAnchorModule.Mode.REFNext ? this.refMain.getInteger() : this.refAlt.getInteger();
      return GuiComponent3.matchesAlt(num);
   }

   public void updateNext() {
      this.ref_17.updateExtra();
      this.ref_18.update();
      this.count = 0;
      InputComponent11.updateCore();
   }

   @KuroEvent6
   public void apply(CfgComponent11 arg) {
      if (this.check_36() && this.mc.player != null && this.ref_17.check() && this.ref.getEnum() == SafeAnchorModule.Mode.REFAlt) {
         this.mc.player.setYaw(this.ref_17.getAlt().getFloatMain());
         this.mc.player.lastYaw = this.ref_17.getAlt().getFloat_13();
         this.mc.player.setPitch(this.ref_17.getAlt().getFloatExt());
         this.mc.player.lastPitch = this.ref_17.getAlt().getFloat_12();
      }
   }

   @KuroEvent6
   public void apply(CfgComponent16 arg) {
      if (this.check_36() && arg.get() == CfgComponent16.Mode.REF) {
         if (!GuiComponent18.matches(this.mc) && this.mc.player != null && this.mc.world != null) {
            if (this.ref.getEnum() == SafeAnchorModule.Mode.REFNext) {
               this.ref_18.updateNext();
            } else {
               this.ref_17.apply(arg);
            }
         }
      }
   }

   public WorldComponent3<SafeAnchorModule.Mode> get() {
      return this.ref;
   }

   public WorldComponent get_17() {
      return this.refAlt;
   }

   public WorldComponent10 get_10() {
      return this.refNext;
   }

   public WorldComponent getExt() {
      return this.refMain;
   }

   public WorldComponent8 get_18() {
      return this.refSub;
   }

   public WorldComponent10 get_12() {
      return this.refExtra;
   }

   public WorldComponent10 getAlt() {
      return this.refCore;
   }

   public WorldComponent10 getEx() {
      return this.refAux;
   }

   public WorldComponent10 get_11() {
      return this.ref_8;
   }

   public WorldComponent10 get_14() {
      return this.ref_9;
   }

   public WorldComponent10 getSub() {
      return this.ref_10;
   }

   public WorldComponent10 get_15() {
      return this.refCore;
   }

   public WorldComponent10 getExtra() {
      return this.ref_11;
   }

   public WorldComponent10 getNext() {
      return this.ref_12;
   }

   public WorldComponent10 getAux() {
      return this.ref_13;
   }

   public WorldComponent8 get_13() {
      return this.ref_14;
   }

   public boolean matches(BlockPos blockPos) {
      return this.ref_14.getBoolean();
   }

   public WorldComponent8 getCore() {
      return this.ref_15;
   }

   public WorldComponent8 get_16() {
      return this.ref_16;
   }

   public enum Mode {
      REF,
      REFAlt,
      REFNext;
   }
}
