package kuro.neo.lambda.config.blocks;

import java.awt.Color;
import org.jetbrains.annotations.NotNull;

public final class DefaultPathingRenderConfig implements PathingRenderConfig {
   @NotNull
   public static final DefaultPathingRenderConfig REF = new DefaultPathingRenderConfig();
   public static final boolean FLAG = true;
   public static final boolean FLAGAlt = false;
   public static final boolean FLAGNext = true;
   public static final boolean FLAGMain = true;
   public static final boolean FLAGSub = true;
   public static final boolean FLAGExtra = true;
   public static final boolean FLAGCore = false;
   public static final boolean FLAGAux = true;
   public static final boolean FLAG_8 = true;
   public static final boolean FLAG_9 = true;
   public static final boolean FLAG_10 = false;
   public static final boolean FLAG_11 = false;
   public static final boolean FLAG_12 = false;
   public static final boolean FLAG_13 = false;
   public static final boolean FLAG_14 = false;
   public static final boolean FLAG_15 = true;
   public static final boolean FLAG_16 = false;
   public static final boolean FLAG_17 = true;
   public static final boolean FLAG_18 = true;
   public static final boolean FLAG_19 = false;
   public static final int COUNT = 28;
   public static final int COUNTAlt = 64;
   public static final int COUNTNext = 24;
   public static final int COUNTMain = 18;
   public static final int COUNTSub = 10;
   public static final double VALUE = 0.5;
   public static final double VALUEAlt = 0.1;
   public static final double VALUENext = 0.18;
   public static final double VALUEMain = 96.0;
   public static final int COUNTExtra = 16384;
   public static final int COUNTCore = 32768;
   @NotNull
   public static final Color COLOR = new Color(96, 165, 250, 230);
   @NotNull
   public static final Color COLORAlt = new Color(129, 140, 248, 230);
   @NotNull
   public static final Color COLORNext = new Color(56, 189, 248, 230);
   @NotNull
   public static final Color COLORMain = new Color(45, 212, 191, 230);
   @NotNull
   public static final Color COLORSub = new Color(251, 146, 60, 235);
   @NotNull
   public static final Color COLORExtra = new Color(163, 230, 53, 235);
   @NotNull
   public static final Color COLORCore = new Color(232, 121, 249, 235);
   @NotNull
   public static final Color COLORAux = new Color(59, 130, 246, 235);
   @NotNull
   public static final Color COLOR_8 = new Color(203, 213, 225, 200);
   @NotNull
   public static final Color COLOR_9 = new Color(52, 211, 153, 245);
   @NotNull
   public static final Color COLOR_10 = new Color(148, 163, 184, 120);
   @NotNull
   public static final Color COLOR_11 = new Color(255, 255, 255, 235);
   @NotNull
   public static final Color COLOR_12 = new Color(253, 224, 71, 240);
   @NotNull
   public static final Color COLOR_13 = new Color(96, 165, 250, 240);
   @NotNull
   public static final Color COLOR_14 = new Color(125, 211, 252, 220);
   @NotNull
   public static final Color COLOR_15 = new Color(52, 211, 153, 255);
   @NotNull
   public static final Color COLOR_16 = new Color(251, 191, 36, 255);
   @NotNull
   public static final Color COLOR_17 = new Color(250, 204, 21, 255);
   @NotNull
   public static final Color COLOR_18 = new Color(74, 222, 128, 245);
   @NotNull
   public static final Color COLOR_19 = new Color(239, 68, 68, 230);
   @NotNull
   public static final Color COLOR_20 = new Color(254, 202, 202, 110);
   @NotNull
   public static final Color COLOR_21 = new Color(52, 211, 153, 110);
   @NotNull
   public static final Color COLOR_22 = new Color(248, 113, 113, 255);
   @NotNull
   public static final Color COLOR_23 = new Color(253, 224, 71, 240);
   @NotNull
   public static final Color COLOR_24 = new Color(167, 139, 250, 120);
   @NotNull
   public static final Color COLOR_25 = new Color(52, 211, 153, 170);
   @NotNull
   public static final Color COLOR_26 = new Color(67, 56, 202, 160);
   @NotNull
   public static final Color COLOR_27 = new Color(60, 60, 70, 120);
   @NotNull
   public static final Color COLOR_28 = new Color(251, 146, 60, 235);
   @NotNull
   public static final Color COLOR_29 = new Color(232, 121, 249, 230);
   @NotNull
   public static final Color COLOR_30 = new Color(125, 211, 252, 240);
   @NotNull
   public static final Color COLOR_31 = new Color(251, 146, 60, 200);
   @NotNull
   public static final Color COLOR_32 = new Color(52, 211, 153, 220);
   @NotNull
   public static final Color COLOR_33 = new Color(248, 113, 113, 220);
   @NotNull
   public static final Color COLOR_34 = new Color(52, 211, 153, 245);
   @NotNull
   public static final Color COLOR_35 = new Color(253, 224, 71, 240);
   @NotNull
   public static final Color COLOR_36 = new Color(251, 146, 60, 200);
   @NotNull
   public static final Color COLOR_37 = new Color(167, 139, 250, 170);
   @NotNull
   public static final Color COLOR_38 = new Color(120, 120, 130, 120);
   @NotNull
   public static final Color COLOR_39 = new Color(90, 110, 140, 90);

   @Override
   public boolean checkNext() {
      return FLAG;
   }

   @Override
   public boolean check_14() {
      return FLAGAlt;
   }

   @Override
   public boolean checkAlt() {
      return FLAGNext;
   }

   @Override
   public boolean check_18() {
      return FLAGMain;
   }

   @Override
   public boolean check_11() {
      return FLAGSub;
   }

   @Override
   public boolean check_10() {
      return FLAGExtra;
   }

   @Override
   public boolean check_17() {
      return FLAGCore;
   }

   @Override
   public boolean checkCore() {
      return FLAGAux;
   }

   @Override
   public boolean checkSub() {
      return FLAG_8;
   }

   @Override
   public boolean check_13() {
      return FLAG_9;
   }

   @Override
   public boolean check_16() {
      return FLAG_10;
   }

   @Override
   public boolean checkExt() {
      return FLAG_11;
   }

   @Override
   public boolean check_15() {
      return FLAG_12;
   }

   @Override
   public boolean checkMain() {
      return FLAG_13;
   }

   @Override
   public boolean check_19() {
      return FLAG_14;
   }

   @Override
   public boolean checkExtra() {
      return FLAG_15;
   }

   @Override
   public boolean checkEx() {
      return FLAG_16;
   }

   @Override
   public boolean check() {
      return FLAG_17;
   }

   @Override
   public boolean checkAux() {
      return FLAG_18;
   }

   @Override
   public boolean check_12() {
      return FLAG_19;
   }

   @Override
   public int getIntCore() {
      return COUNT;
   }

   @Override
   public int getIntMain() {
      return COUNTAlt;
   }

   @Override
   public int getIntSub() {
      return COUNTNext;
   }

   @Override
   public int getIntExtra() {
      return COUNTMain;
   }

   @Override
   public int getInt() {
      return COUNTSub;
   }

   @Override
   public double getDoubleMain() {
      return VALUE;
   }

   @Override
   public double getDoubleAlt() {
      return VALUEAlt;
   }

   @Override
   public double getDoubleNext() {
      return VALUENext;
   }

   @Override
   public double getDouble() {
      return VALUEMain;
   }

   @Override
   public int getIntAlt() {
      return COUNTExtra;
   }

   @Override
   public int getIntNext() {
      return COUNTCore;
   }

   @NotNull
   @Override
   public Color getColor_24() {
      return COLOR;
   }

   @NotNull
   @Override
   public Color getColor_16() {
      return COLORAlt;
   }

   @NotNull
   @Override
   public Color getColor_19() {
      return COLORNext;
   }

   @NotNull
   @Override
   public Color getColorCore() {
      return COLORMain;
   }

   @NotNull
   @Override
   public Color getColor() {
      return COLORSub;
   }

   @NotNull
   @Override
   public Color getColor_18() {
      return COLORExtra;
   }

   @NotNull
   @Override
   public Color getColor_20() {
      return COLORCore;
   }

   @NotNull
   @Override
   public Color getColorAlt() {
      return COLORAux;
   }

   @NotNull
   @Override
   public Color getColor_11() {
      return COLOR_8;
   }

   @NotNull
   @Override
   public Color getColor_30() {
      return COLOR_9;
   }

   @NotNull
   @Override
   public Color getColor_10() {
      return COLOR_10;
   }

   @NotNull
   @Override
   public Color getColorMain() {
      return COLOR_11;
   }

   @NotNull
   @Override
   public Color getColor_35() {
      return COLOR_12;
   }

   @NotNull
   @Override
   public Color getColorExt() {
      return COLOR_13;
   }

   @NotNull
   @Override
   public Color getColor_15() {
      return COLOR_14;
   }

   @NotNull
   @Override
   public Color getColorExtra() {
      return COLOR_15;
   }

   @NotNull
   @Override
   public Color getColor_22() {
      return COLOR_16;
   }

   @NotNull
   @Override
   public Color getColor_14() {
      return COLOR_17;
   }

   @NotNull
   @Override
   public Color getColor_27() {
      return COLOR_18;
   }

   @NotNull
   @Override
   public Color getColor_29() {
      return COLOR_19;
   }

   @NotNull
   @Override
   public Color getColor_36() {
      return COLOR_20;
   }

   @NotNull
   @Override
   public Color getColor_38() {
      return COLOR_21;
   }

   @NotNull
   @Override
   public Color getColor_28() {
      return COLOR_22;
   }

   @NotNull
   @Override
   public Color getColorSub() {
      return COLOR_23;
   }

   @NotNull
   @Override
   public Color getColor_25() {
      return COLOR_24;
   }

   @NotNull
   @Override
   public Color getColor_33() {
      return COLOR_25;
   }

   @NotNull
   @Override
   public Color getColor_37() {
      return COLOR_26;
   }

   @NotNull
   @Override
   public Color getColor_13() {
      return COLOR_27;
   }

   @NotNull
   @Override
   public Color getColor_26() {
      return COLOR_28;
   }

   @NotNull
   @Override
   public Color getColor_39() {
      return COLOR_29;
   }

   @NotNull
   @Override
   public Color getColorNext() {
      return COLOR_30;
   }

   @NotNull
   @Override
   public Color getColorAux() {
      return COLOR_31;
   }

   @NotNull
   @Override
   public Color getColor_34() {
      return COLOR_32;
   }

   @NotNull
   @Override
   public Color getColor_32() {
      return COLOR_33;
   }

   @NotNull
   @Override
   public Color getColor_31() {
      return COLOR_34;
   }

   @NotNull
   @Override
   public Color getColor_12() {
      return COLOR_35;
   }

   @NotNull
   @Override
   public Color getColor_21() {
      return COLOR_36;
   }

   @NotNull
   @Override
   public Color getColor_23() {
      return COLOR_37;
   }

   @NotNull
   @Override
   public Color getColor_17() {
      return COLOR_38;
   }

   @NotNull
   @Override
   public Color getColorEx() {
      return COLOR_39;
   }
}
