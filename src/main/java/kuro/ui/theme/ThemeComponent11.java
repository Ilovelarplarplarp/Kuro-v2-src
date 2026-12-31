package kuro.ui.theme;

import kuro.render.draw.DrawComponent9;
import kuro.render.draw.DrawData;
import kuro.render.draw.DrawData2;

public final class ThemeComponent11 {
   public static double computeDoubleAlt(DrawData2 arg, String string, double d, double e, DrawData arg2) {
      return DrawComponent9.computeDoubleAlt(arg, string, d, e - arg.getDoubleCore() / 2.0, arg2);
   }

   public static double computeDouble(DrawData2 arg, double d) {
      return d - arg.getDoubleCore() / 2.0;
   }

   public static double computeDouble(DrawData2 arg, String string, double d, double e, DrawData arg2) {
      double dVal = arg.computeDouble(string);
      DrawComponent9.computeDoubleAlt(arg, string, d - dVal, e - arg.getDoubleCore() / 2.0, arg2);
      return dVal;
   }
}
