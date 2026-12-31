package kuro.module.client;

import kuro.core.id.IdComponent3;
import kuro.core.world.WorldComponent;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent12;
import kuro.core.world.WorldComponent6;
import kuro.core.world.WorldComponent8;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.ui.menu.MenuScreen;
import kuro.ui.theme.ThemeComponent15;
import kuro.ui.theme.ThemeComponent23;

public final class ClickGUIModule extends RegistryComponent4 {
   public final WorldComponent12 ref = new WorldComponent12("Theme", "Colour of the click gui, arraylist and hud", "Kuro", ThemeComponent23.getList());
   public final WorldComponent6 refAlt = new WorldComponent6("Accent", "Accent colour when the theme is Custom", -9790504);
   public final WorldComponent8 refNext = new WorldComponent8("Animations", "GUI and HUD animations", true);
   public final WorldComponent10 refMain = new WorldComponent10("GUI Scale", "Size of the click gui", 100.0, 50.0, 150.0, 5.0).computeAlt("%");
   public final WorldComponent10 refSub = new WorldComponent10("HUD Scale", "Size of the HUD", 130.0, 50.0, 250.0, 5.0).computeAlt("%");
   public final WorldComponent refExtra = new WorldComponent("Panic Key", "Turns every module off and hides the HUD; press again to restore", -1);
   public final WorldComponent refCore = new WorldComponent("Hide HUD Key", "Shows or hides the Kuro HUD, for recording", -1);
   public final WorldComponent8 refAux = new WorldComponent8("Hide HUD in Screenshots", "F2 screenshots are taken without the Kuro HUD", true);
   public final WorldComponent8 ref_8 = new WorldComponent8("Disable on Setback", "Turns movement modules off when the server rubber-bands you", true).get();
   public final WorldComponent8 ref_9 = new WorldComponent8("Server Auto-Configs", "Loads the config you bound to a server when you join it", true);
   public final WorldComponent8 ref_10 = new WorldComponent8("Server Module Blocks", "Keeps modules you marked off on a server turned off there", true);
   public final WorldComponent8 ref_11 = new WorldComponent8("Menu Notifications", "Shows toggle notifications in the top right of the modules menu", true);
   public final WorldComponent8 ref_12 = new WorldComponent8("Tooltips", "Shows descriptions when you hover modules and settings", true);
   public final WorldComponent10 ref_13 = new WorldComponent10("Background Blur", "", 6.0, 0.0, 30.0, 1.0).computeAlt(" px");

   public ClickGUIModule() {
      super("ClickGUI", "Opens the click gui menu", RegistryMode.REFCore, 344);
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
         this.ref_13
      );
      this.ref_13.compute(() -> false);
      this.ref.computeAlt(string -> {
         this.updateNext();
         ThemeComponent15.aki.update_22();
      });
      this.refAlt.computeAlt(integer -> ThemeComponent15.aki.update_22());
      this.refNext.computeAlt(boolean_ -> ThemeComponent15.aki.update_22());
   }

   public void updateNext() {
      if (this.mc != null) {
         ThemeComponent23.apply(this.ref.getTextMain(), this.mc::execute);
      }
   }

   public int getIntAlt() {
      return this.ref.matches("Custom") ? this.refAlt.getInteger() | 0xFF000000 : ThemeComponent23.getInt();
   }

   @Override
   public void applyMain(int i) {
      super.applyMain(i);
      IdComponent3.applyAlt(i);
   }

   @Override
   public void update() {
      IdComponent3.updateAlt();
      if (this.mc != null) {
         MenuScreen.updateMain();
      }

      this.applyExt(false);
   }
}
