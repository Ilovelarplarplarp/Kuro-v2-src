package kuro.module.world;

import java.util.Arrays;
import java.util.List;
import kuro.core.cfg.CfgComponent13;
import kuro.event.KuroEvent6;
import kuro.module.client.ClickGUIModule;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gui.GuiComponent18;
import kuro.ui.screen.RegionmapModule;
import kuro.ui.widget.WidgetComponent6;
import net.minecraft.entity.LivingEntity;

public class WorldComponent29 extends RegistryComponent4 {
   public final kuro.core.world.WorldComponent12 ref = new kuro.core.world.WorldComponent12(
      "Style", "Crosshair shape", "Cross", List.of("Cross", "T-Shape", "Dot", "Circle", "X", "Arrow", "Chevrons", "Diamond", "Square", "Brackets")
   );
   public final kuro.core.world.WorldComponent10 refAlt = new kuro.core.world.WorldComponent10("Length", "Arm length in pixels", 5.0, 1.0, 20.0, 0.5)
      .computeAlt(" px");
   public final kuro.core.world.WorldComponent10 refNext = new kuro.core.world.WorldComponent10("Thickness", "Arm thickness in pixels", 1.5, 0.5, 5.0, 0.25)
      .computeAlt(" px");
   public final kuro.core.world.WorldComponent10 refMain = new kuro.core.world.WorldComponent10("Gap", "Center gap in pixels", 2.5, 0.0, 15.0, 0.5)
      .computeAlt(" px");
   public final kuro.core.world.WorldComponent8 refSub = new kuro.core.world.WorldComponent8("Center Dot", "Draw a dot in the center", false);
   public final kuro.core.world.WorldComponent10 refExtra = new kuro.core.world.WorldComponent10("Dot Size", "Center dot radius", 1.25, 0.5, 4.0, 0.25)
      .computeAlt(" px");
   public final kuro.core.world.WorldComponent8 refCore = new kuro.core.world.WorldComponent8("Outline", "Draw a dark outline for contrast", true);
   public final kuro.core.world.WorldComponent8 refAux = new kuro.core.world.WorldComponent8(
      "Dynamic Gap", "Expand gap slightly when moving or attacking", false
   );
   public final kuro.core.world.WorldComponent8 ref_8 = new kuro.core.world.WorldComponent8("Attack Bar", "Show attack cooldown bar under crosshair", true);
   public final kuro.core.world.WorldComponent8 ref_9 = new kuro.core.world.WorldComponent8("Target Color", "Change color when aiming at a living entity", true);
   public final kuro.core.world.WorldComponent8 ref_10 = new kuro.core.world.WorldComponent8("Hide in F5", "Hide crosshair in third-person view", true);
   public final kuro.core.world.WorldComponent8 ref_11 = new kuro.core.world.WorldComponent8("Theme Color", "Match ClickGUI accent color", true);
   public final kuro.core.world.WorldComponent6 ref_12 = new kuro.core.world.WorldComponent6("Color", "Crosshair color", -1);
   public final kuro.core.world.WorldComponent6 ref_13 = new kuro.core.world.WorldComponent6("Hit Color", "Color when aiming at an entity", -45734);
   public float amount = 0.0F;

   public WorldComponent29() {
      super("Crosshair", "Custom NanoVG crosshair with styles, outline, target highlight, and cooldown bar", RegistryMode.REFMain);
      this.refExtra.compute(() -> this.refSub.getBoolean() || this.ref.matches("Dot"));
      this.refAlt.compute(() -> !this.ref.matches("Dot"));
      this.refMain.compute(() -> !this.ref.matches("Dot"));
      this.ref_12.compute(() -> !this.ref_11.getBoolean());
      this.ref_13.compute(this.ref_9::getBoolean);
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
   }

   public static boolean check() {
      WorldComponent29 worldComponent29 = RegistryComponent.REF.compute(WorldComponent29.class);
      return worldComponent29 != null && worldComponent29.check_36();
   }

   @KuroEvent6
   public void apply(CfgComponent13 arg) {
      if (this.check_36() && this.mc.player != null && this.mc.world != null) {
         if (!this.mc.options.hudHidden && (!GuiComponent18.matches(this.mc) || RegionmapModule.matches(this.mc))) {
            if (!this.ref_10.getBoolean() || this.mc.options.getPerspective().isFirstPerson()) {
               float fVal = this.mc.getWindow().getScaledWidth() * 0.5F;
               float fVal2 = this.mc.getWindow().getScaledHeight() * 0.5F;
               boolean flag = this.ref_9.getBoolean() && this.mc.targetedEntity instanceof LivingEntity;
               int num;
               if (flag) {
                  num = this.ref_13.getInteger() | 0xFF000000;
               } else if (this.ref_11.getBoolean()) {
                  ClickGUIModule clickGUIModule = RegistryComponent.REF.compute(ClickGUIModule.class);
                  num = clickGUIModule != null ? clickGUIModule.getIntAlt() : -7632130;
               } else {
                  num = this.ref_12.getInteger();
               }

               int num2 = -671088640;
               float fVal3 = 0.0F;
               if (this.refAux.getBoolean()) {
                  double dVal = Math.hypot(this.mc.player.getVelocity().x, this.mc.player.getVelocity().z);
                  fVal3 += (float)Math.min(3.0, dVal * 9.0);
                  if (!this.mc.player.isOnGround()) {
                     fVal3 += 1.5F;
                  }

                  float fVal4 = this.mc.player.getAttackCooldownProgress(0.0F);
                  if (fVal4 < 1.0F) {
                     fVal3 += (1.0F - fVal4) * 2.5F;
                  }
               }

               this.amount = this.amount + (fVal3 - this.amount) * 0.25F;
               float fVal5 = this.refAlt.getDoubleMain().floatValue();
               float fVal6 = this.refNext.getDoubleMain().floatValue();
               float fVal7 = this.refMain.getDoubleMain().floatValue() + this.amount;
               boolean flag2 = this.refCore.getBoolean();
               String str = this.ref.getTextMain();
               float fVal8 = Math.max(18.0F, fVal7 + fVal5 + 12.0F);
               float[] fValArr = RegionmapModule.computeNext("render.crosshair", fVal8 * 2.0F, fVal8 * 2.0F, fVal - fVal8, fVal2 - fVal8, false, false);
               fVal = fValArr[0] + fVal8;
               fVal2 = fValArr[1] + fVal8;
               switch (str) {
                  case "Cross":
                     apply(fVal, fVal2, fVal5, fVal6, fVal7, true, flag2, num, num2);
                     break;
                  case "T-Shape":
                     apply(fVal, fVal2, fVal5, fVal6, fVal7, false, flag2, num, num2);
                     break;
                  case "Dot":
                     apply(fVal, fVal2, this.refExtra.getDoubleMain().floatValue(), flag2, num, num2);
                     break;
                  case "Circle":
                     applyAlt(fVal, fVal2, fVal7 + fVal5 * 0.5F, fVal6, flag2, num, num2);
                     break;
                  case "X":
                     applyAlt(fVal, fVal2, fVal5, fVal6, fVal7, flag2, num, num2);
                     break;
                  case "Arrow":
                     apply(fVal, fVal2, fVal5, fVal6, fVal7, flag2, num, num2);
                     break;
                  case "Chevrons":
                     apply(fVal, fVal2, fVal5, fVal6, fVal7, flag2, num, num2);
                     apply(fVal, fVal2 + fVal5 * 0.7F, fVal5 * 0.7F, fVal6, fVal7, flag2, WidgetComponent6.computeInt(num, 0.6F), num2);
                     break;
                  case "Diamond":
                     applyAlt(
                        flag2,
                        fVal6,
                        num,
                        num2,
                        fVal,
                        fVal2 - fVal7 - fVal5,
                        fVal + fVal7 + fVal5,
                        fVal2,
                        fVal,
                        fVal2 + fVal7 + fVal5,
                        fVal - fVal7 - fVal5,
                        fVal2
                     );
                     break;
                  case "Square":
                     applyAlt(
                        flag2,
                        fVal6,
                        num,
                        num2,
                        fVal - fVal7 - fVal5,
                        fVal2 - fVal7 - fVal5,
                        fVal + fVal7 + fVal5,
                        fVal2 - fVal7 - fVal5,
                        fVal + fVal7 + fVal5,
                        fVal2 + fVal7 + fVal5,
                        fVal - fVal7 - fVal5,
                        fVal2 + fVal7 + fVal5
                     );
                     break;
                  case "Brackets":
                     float fVal9 = fVal7 + fVal5;
                     float fVal10 = fVal5 * 0.6F;

                     for (byte byteVal = -1; byteVal <= 1; byteVal += 2) {
                        for (byte byteVal2 = -1; byteVal2 <= 1; byteVal2 += 2) {
                           apply(
                              flag2,
                              fVal6,
                              num,
                              num2,
                              fVal + byteVal * fVal9,
                              fVal2 + byteVal2 * (fVal9 - fVal10),
                              fVal + byteVal * fVal9,
                              fVal2 + byteVal2 * fVal9,
                              fVal + byteVal * (fVal9 - fVal10),
                              fVal2 + byteVal2 * fVal9
                           );
                        }
                     }
                     break;
                  default:
                     apply(fVal, fVal2, fVal5, fVal6, fVal7, true, flag2, num, num2);
               }

               if (this.refSub.getBoolean() && !"Dot".equals(str)) {
                  apply(fVal, fVal2, this.refExtra.getDoubleMain().floatValue(), flag2, num, num2);
               }

               if (this.ref_8.getBoolean()) {
                  float fVal11 = this.mc.player.getAttackCooldownProgress(0.0F);
                  if (fVal11 < 0.99F) {
                     float fVal12 = Math.max(14.0F, (fVal7 + fVal5) * 1.8F);
                     float fVal13 = 2.0F;
                     float fVal14 = fVal - fVal12 * 0.5F;
                     float fVal15 = fVal2 + fVal7 + fVal5 + 6.0F;
                     WidgetComponent6.applyAlt(fVal14 - 0.75F, fVal15 - 0.75F, fVal12 + 1.5F, fVal13 + 1.5F, 1.5F, -871823093);
                     if (fVal11 > 0.01F) {
                        WidgetComponent6.applyAlt(fVal14, fVal15, fVal12 * fVal11, fVal13, 1.0F, num);
                     }
                  }
               }
            }
         }
      }
   }

   public static void apply(float f, float g, float h, float i, float j, boolean bl, boolean bl2, int k, int l) {
      float fVal = i * 0.5F;
      apply(f - j - h, g - fVal, h, i, bl2, k, l);
      apply(f + j, g - fVal, h, i, bl2, k, l);
      apply(f - fVal, g + j, i, h, bl2, k, l);
      if (bl) {
         apply(f - fVal, g - j - h, i, h, bl2, k, l);
      }
   }

   public static void apply(float f, float g, float h, float i, boolean bl, int j, int k) {
      if (bl) {
         WidgetComponent6.applyAlt(f - 0.85F, g - 0.85F, h + 1.7F, i + 1.7F, k);
      }

      WidgetComponent6.applyAlt(f, g, h, i, j);
   }

   public static void apply(float f, float g, float h, boolean bl, int i, int j) {
      if (bl) {
         WidgetComponent6.apply(f, g, h + 0.85F, j);
      }

      WidgetComponent6.apply(f, g, h, i);
   }

   public static void applyAlt(float f, float g, float h, float i, boolean bl, int j, int k) {
      float fVal = Math.max(2.0F, h);
      if (bl) {
         WidgetComponent6.apply(f, g, fVal, i + 1.6F, k);
      }

      WidgetComponent6.apply(f, g, fVal, i, j);
   }

   public static void applyAlt(float f, float g, float h, float i, float j, boolean bl, int k, int l) {
      float fVal = j * 0.7071F;
      float fVal2 = (j + h) * 0.7071F;
      float[][] fValArr = new float[][]{{1.0F, 1.0F}, {1.0F, -1.0F}, {-1.0F, 1.0F}, {-1.0F, -1.0F}};

      for (float[] fValArr2 : fValArr) {
         float fVal3 = f + fValArr2[0] * fVal;
         float fVal4 = g + fValArr2[1] * fVal;
         float fVal5 = f + fValArr2[0] * fVal2;
         float fVal6 = g + fValArr2[1] * fVal2;
         if (bl) {
            WidgetComponent6.applyExtra(fVal3, fVal4, fVal5, fVal6, i + 1.6F, l);
         }

         WidgetComponent6.applyExtra(fVal3, fVal4, fVal5, fVal6, i, k);
      }
   }

   public static void applyAlt(boolean bl, float f, int i, int j, float... fs) {
      float[] fValArr = Arrays.copyOf(fs, fs.length + 2);
      fValArr[fs.length] = fs[0];
      fValArr[fs.length + 1] = fs[1];
      apply(bl, f, i, j, fValArr);
   }

   public static void apply(boolean bl, float f, int i, int j, float... fs) {
      for (int num = bl ? 0 : 1; num < 2; num++) {
         for (byte byteVal = 0; byteVal + 3 < fs.length; byteVal += 2) {
            WidgetComponent6.applyExtra(fs[byteVal], fs[byteVal + 1], fs[byteVal + 2], fs[byteVal + 3], num == 0 ? f + 1.6F : f, num == 0 ? j : i);
         }
      }
   }

   public static void apply(float f, float g, float h, float i, float j, boolean bl, int k, int l) {
      float fVal = g + j * 0.4F;
      float fVal2 = f - h;
      float fVal3 = fVal + h;
      float fVal4 = f + h;
      float fVal5 = fVal + h;
      if (bl) {
         WidgetComponent6.applyExtra(fVal2, fVal3, f, fVal, i + 1.6F, l);
         WidgetComponent6.applyExtra(f, fVal, fVal4, fVal5, i + 1.6F, l);
      }

      WidgetComponent6.applyExtra(fVal2, fVal3, f, fVal, i, k);
      WidgetComponent6.applyExtra(f, fVal, fVal4, fVal5, i, k);
   }
}
