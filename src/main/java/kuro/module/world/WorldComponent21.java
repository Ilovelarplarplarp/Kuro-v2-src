package kuro.module.world;

import java.util.List;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.module.render.RenderComponent16;

public class WorldComponent21 extends RegistryComponent4 {
   public final kuro.core.world.WorldComponent12 ref = new kuro.core.world.WorldComponent12(
      "Hands",
      "Normal keeps your hands as they are; Tint and Fill paint them; Hidden leaves only the glow",
      "Normal",
      List.of("Normal", "Tint", "Fill", "Hidden")
   );
   public final kuro.core.world.WorldComponent10 refAlt = new kuro.core.world.WorldComponent10(
      "Tint Strength", "How strongly Tint paints the hands", 0.5, 0.0, 1.0, 0.05
   );
   public final kuro.core.world.WorldComponent10 refNext = new kuro.core.world.WorldComponent10("Fill Opacity", "How solid Fill is", 0.8, 0.1, 1.0, 0.05);
   public final kuro.core.world.WorldComponent8 refMain = new kuro.core.world.WorldComponent8("Keep Shading", "Fill keeps the hands' light and shadow", true);
   public final kuro.core.world.WorldComponent6 refSub = new kuro.core.world.WorldComponent6("Color 1", "First gradient colour", -1);
   public final kuro.core.world.WorldComponent6 refExtra = new kuro.core.world.WorldComponent6("Color 2", "Second gradient colour", -4657921);
   public final kuro.core.world.WorldComponent10 refCore = new kuro.core.world.WorldComponent10(
      "Gradient Speed", "How fast the colours flow", 1.5, 0.0, 5.0, 0.1
   );
   public final kuro.core.world.WorldComponent10 refAux = new kuro.core.world.WorldComponent10(
      "Gradient Scale", "How many colour bands cross the screen", 1.5, 0.3, 5.0, 0.1
   );
   public final kuro.core.world.WorldComponent8 ref_8 = new kuro.core.world.WorldComponent8("Rainbow", "Cycle through every colour instead", false);
   public final kuro.core.world.WorldComponent10 ref_9 = new kuro.core.world.WorldComponent10(
      "Rainbow Speed", "How fast the rainbow moves", 0.4, 0.05, 3.0, 0.05
   );
   public final kuro.core.world.WorldComponent8 ref_10 = new kuro.core.world.WorldComponent8("Glow", "Soft glow around the hands", true);
   public final kuro.core.world.WorldComponent10 ref_11 = new kuro.core.world.WorldComponent10("Glow Size", "Glow radius", 6.0, 1.0, 12.0, 0.5);
   public final kuro.core.world.WorldComponent10 ref_12 = new kuro.core.world.WorldComponent10("Glow Brightness", "Glow strength", 1.0, 0.1, 3.0, 0.05);
   public final kuro.core.world.WorldComponent10 ref_13 = new kuro.core.world.WorldComponent10(
      "Inner Glow", "Glow along the inside edge of the hands", 0.35, 0.0, 1.0, 0.05
   );
   public final kuro.core.world.WorldComponent8 ref_14 = new kuro.core.world.WorldComponent8("Flare", "Wisps of light rising off the hands", true);
   public final kuro.core.world.WorldComponent10 ref_15 = new kuro.core.world.WorldComponent10(
      "Flare Height", "How high the wisps rise, in pixels", 70.0, 10.0, 250.0, 5.0
   );
   public final kuro.core.world.WorldComponent10 ref_16 = new kuro.core.world.WorldComponent10(
      "Flare Strength", "How bright the wisps are", 0.8, 0.1, 2.0, 0.05
   );
   public final kuro.core.world.WorldComponent10 ref_17 = new kuro.core.world.WorldComponent10("Flare Speed", "How fast the wisps flow", 1.0, 0.1, 4.0, 0.1);
   public final kuro.core.world.WorldComponent8 ref_18 = new kuro.core.world.WorldComponent8("Outline", "Thin line around the hands", false);
   public final kuro.core.world.WorldComponent6 ref_19 = new kuro.core.world.WorldComponent6("Outline Color", "Colour of the outline", -1);
   public final kuro.core.world.WorldComponent10 ref_20 = new kuro.core.world.WorldComponent10(
      "Outline Width", "Outline thickness in pixels", 1.0, 0.5, 4.0, 0.25
   );

   public WorldComponent21() {
      super("Hand Glow", "Glow, outline and colour on your first-person hands", RegistryMode.REFMain);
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
         this.ref_16,
         this.ref_17,
         this.ref_18,
         this.ref_19,
         this.ref_20
      );
      this.refAlt.compute(() -> this.ref.matches("Tint"));
      this.refNext.compute(() -> this.ref.matches("Fill"));
      this.refMain.compute(() -> this.ref.matches("Fill"));
      this.ref_9.compute(this.ref_8::getBoolean);
      this.ref_11.compute(this.ref_10::getBoolean);
      this.ref_12.compute(this.ref_10::getBoolean);

      for (kuro.core.world.WorldComponent10 worldComponent10 : List.of(this.ref_15, this.ref_16, this.ref_17)) {
         worldComponent10.compute(this.ref_14::getBoolean);
      }

      this.ref_19.compute(this.ref_18::getBoolean);
      this.ref_20.compute(this.ref_18::getBoolean);
   }

   @Override
   public void updateAlt() {
      RenderComponent16.update();
   }

   public int getIntNext() {
      return List.of("Normal", "Tint", "Fill", "Hidden").indexOf(this.ref.getTextMain());
   }

   public float getFloat_11() {
      return this.refAlt.getDoubleMain().floatValue();
   }

   public float getFloatExtra() {
      return this.refNext.getDoubleMain().floatValue();
   }

   public boolean checkNext() {
      return this.refMain.getBoolean();
   }

   public int getIntExtra() {
      return this.refSub.getInteger();
   }

   public int getIntSub() {
      return this.refExtra.getInteger();
   }

   public float getFloat() {
      return this.refCore.getDoubleMain().floatValue();
   }

   public float getFloatMain() {
      return this.refAux.getDoubleMain().floatValue();
   }

   public boolean checkAlt() {
      return this.ref_8.getBoolean();
   }

   public float getFloatEx() {
      return this.ref_9.getDoubleMain().floatValue();
   }

   public boolean check() {
      return this.ref_10.getBoolean();
   }

   public float getFloatNext() {
      return this.ref_11.getDoubleMain().floatValue() * 6.0F;
   }

   public float getFloat_10() {
      return this.ref_12.getDoubleMain().floatValue();
   }

   public float getFloatExt() {
      return this.ref_13.getDoubleMain().floatValue();
   }

   public float getFloatAlt() {
      return this.ref_14.getBoolean() ? this.ref_16.getDoubleMain().floatValue() : 0.0F;
   }

   public float getFloatSub() {
      return this.ref_15.getDoubleMain().floatValue();
   }

   public float getFloatAux() {
      return this.ref_17.getDoubleMain().floatValue();
   }

   public boolean checkMain() {
      return this.ref_18.getBoolean();
   }

   public int getIntAlt() {
      return this.ref_19.getInteger();
   }

   public float getFloatCore() {
      return this.ref_20.getDoubleMain().floatValue();
   }
}
