package kuro.ui.theme;

import kuro.render.draw.DrawComponent;
import kuro.render.draw.DrawComponent9;
import kuro.render.draw.DrawData;
import kuro.ui.layout.LayoutApi;
import net.fabricmc.loader.api.FabricLoader;

public class ThemeComponent21 extends ThemeComponent12 {
   public static final String asa = FabricLoader.getInstance()
      .getModContainer("minecraft")
      .map(modContainer -> modContainer.getMetadata().getVersion().getFriendlyString())
      .orElse("");
   public static final double asb = 23.5;
   public final DrawData.Part asc = new DrawData.Part(300.0, LayoutApi.PX);
   public final ThemeComponent4 asd;
   public final ThemeComponent4 ase;
   public boolean asf;

   public ThemeComponent21() {
      this.compute(1.0, 1.0, 898.0, 46.0);
      this.ana = ThemeComponent12.Mode.ane;
      this.asd = this.compute(new ThemeComponent4(DrawComponent.atU, false, "Minimize", () -> ThemeComponent15.aki.update_20()));
      this.ase = this.compute(new ThemeComponent4(DrawComponent.atW, true, "Close (RSHIFT)", () -> ThemeComponent15.aki.update_18()));
      this.asd.compute(829.0, 9.5, 28.0, 28.0);
      this.ase.compute(861.0, 9.5, 28.0, 28.0);
   }

   @Override
   public ThemeComponent12.Mode getAlt() {
      return this.asf ? ThemeComponent12.Mode.anf : ThemeComponent12.Mode.ane;
   }

   @Override
   public boolean matches(double d, double e, int i) {
      if (i != 0) {
         return false;
      }

      ThemeComponent15.aki.apply(d, e);
      return true;
   }

   @Override
   public boolean checkExtra() {
      ThemeComponent15.aki.update_20();
      return true;
   }

   @Override
   public void apply(double d) {
      DrawData drawData = this.asc.compute(ThemeComponent15.aki.checkExt() ? ThemeComponent23.aqV : ThemeComponent23.Sc, d);
      DrawComponent9.apply(1.0, 46.0, 898.0, 1.0, 0.0, drawData);
      apply(17.0, 13.5, 22.0, 20.0, ThemeComponent23.getAlt());
      ThemeComponent11.computeDoubleAlt(ThemeComponent23.arf, "Kuro+", 48.0, 23.5, ThemeComponent23.RN);
      double dVal = ThemeComponent23.arf.computeDouble("Kuro+");
      ThemeComponent11.computeDoubleAlt(ThemeComponent23.arg, "2.4.0", 48.0 + dVal + 10.0, 23.5, ThemeComponent23.aqT);
      String str = asa;
      double dVal2 = ThemeComponent23.arh.computeDouble(str);
      ThemeComponent11.computeDoubleAlt(ThemeComponent23.arh, str, 815.0 - dVal2, 23.5, ThemeComponent23.aqS);
      this.asd.XK = ThemeComponent15.aki.checkExt() ? DrawComponent.atV : DrawComponent.atU;
      this.applySub(d);
   }

   public static void apply(double d, double e, double f, double g, DrawData arg) {
      double dVal = Math.min(f / 28.0, g / 26.0);
      double dVal2 = d + (f - 28.0 * dVal) / 2.0;
      double dVal3 = e + (g - 26.0 * dVal) / 2.0;
      DrawComponent9.apply(DrawComponent.atZ, dVal2, dVal3, dVal, arg);
      DrawComponent9.apply(DrawComponent.aua, dVal2, dVal3, dVal, 2.4, arg);
   }
}
