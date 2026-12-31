package kuro.ui.model;

import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gui.GuiComponent18;
import kuro.ui.screen.ScreenScreen2;

public class ModelComponent2 extends RegistryComponent4 {
   public ModelComponent2() {
      super("HUD Editor", "Drag the HUD around; pieces snap to each other and the screen edges", RegistryMode.REFCore);
   }

   @Override
   public void update() {
      if (this.mc != null) {
         GuiComponent18.apply(new ScreenScreen2());
      }

      this.applyExt(false);
   }
}
