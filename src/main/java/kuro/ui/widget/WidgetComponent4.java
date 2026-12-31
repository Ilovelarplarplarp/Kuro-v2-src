package kuro.ui.widget;

import kuro.module.client.ClickGUIModule;
import kuro.module.registry.RegistryComponent;
import kuro.ui.model.TargetModule;

public final class WidgetComponent4 {
   public static int getIntAlt() {
      ClickGUIModule clickGUIModule = RegistryComponent.REF.compute(ClickGUIModule.class);
      return clickGUIModule == null ? -9790504 : clickGUIModule.getIntAlt();
   }

   public static int getInt() {
      TargetModule targetModule = RegistryComponent.REF.compute(TargetModule.class);
      return targetModule != null && targetModule.refMain.matches("Light") ? -15263453 : -1184270;
   }

   public static void apply(float f, float g, float h, float i, float j, float k) {
      TargetModule targetModule = RegistryComponent.REF.compute(TargetModule.class);
      if (targetModule == null || targetModule.refAlt.getBoolean()) {
         int num = targetModule != null ? targetModule.getIntAlt() : -1072688099;
         float fVal = Math.min(9.0F * j, i * 0.3F);
         WidgetComponent6.apply(f, g, h, i, fVal, 1342177280);
         WidgetComponent6.applyAlt(f, g, h, i, fVal, WidgetComponent6.computeInt(num, k));
         WidgetComponent6.apply(f, g, h, i, fVal, 0.65F * j, targetModule != null ? targetModule.getIntNext() : 587202559);
      }
   }
}
