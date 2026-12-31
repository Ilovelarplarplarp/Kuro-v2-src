package kuro.render.particle;

import java.util.List;
import kuro.core.cfg.CfgComponent11;
import kuro.core.cfg.CfgComponent21;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent12;
import kuro.core.world.WorldComponent6;
import kuro.core.world.WorldComponent9;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.module.render.RenderComponent14;

public class ParticleComponent3 extends RegistryComponent4 {
   public static final List<String> LIST = List.of("Dawn", "Dust", "Snow", "Embers", "Japan", "Autumn", "Storm", "Night", "Sky");
   public static final List<String> LISTAlt = List.of("Aurora", "Glow", "Nebula", "Galaxy", "Black Hole", "Planet", "Sunset", "Vortex");
   public final WorldComponent12 ref = new WorldComponent12("Mode", "The look of the sky, fog and weather", "Japan", LIST);
   public final WorldComponent6 refAlt = new WorldComponent6("Dawn Color", "Warm light colour for Dawn", -21126);
   public final WorldComponent10 refNext = new WorldComponent10("Density", "Fog density (Dawn)", 0.35, 0.05, 0.8, 0.01);
   public final WorldComponent10 refMain = new WorldComponent10("Scatter Height", "Height the Dawn fog settles at", 76.0, 60.0, 120.0, 1.0);
   public final WorldComponent10 refSub = new WorldComponent10("Sun Rays", "Strength of the light shafts", 75.0, 0.0, 100.0, 1.0);
   public final WorldComponent10 refExtra = new WorldComponent10("Particles", "Amount of petals, leaves, snow, embers, dust or rain", 50.0, 0.0, 100.0, 1.0);
   public final WorldComponent10 refCore = new WorldComponent10("Speed", "How fast the weather moves", 100.0, 10.0, 300.0, 5.0);
   public final WorldComponent10 refAux = new WorldComponent10("Gusts", "Strength of the wind gusts", 65.0, 0.0, 100.0, 1.0);
   public final WorldComponent10 ref_8 = new WorldComponent10("Haze", "Distance haze", 50.0, 0.0, 100.0, 1.0);
   public final WorldComponent10 ref_9 = new WorldComponent10("Grade", "Colour grading", 70.0, 0.0, 100.0, 1.0);
   public final WorldComponent10 ref_10 = new WorldComponent10("Vignette", "Darkened screen edges", 40.0, 0.0, 100.0, 1.0);
   public final WorldComponent10 ref_11 = new WorldComponent10("Clouds", "Shader clouds in the sky", 70.0, 0.0, 100.0, 1.0);
   public final WorldComponent10 ref_12 = new WorldComponent10("Bloom", "Glow of the sun and bright spots", 45.0, 0.0, 100.0, 1.0);
   public final WorldComponent12 ref_13 = new WorldComponent12("Sky Style", "What fills the night sky", "Aurora", LISTAlt);
   public final WorldComponent6 ref_14 = new WorldComponent6("Sky Color", "Main colour of the sky style", -3549970);
   public final WorldComponent6 ref_15 = new WorldComponent6("Sky Color 2", "Second colour the sky style blends into", -6722561);
   public final WorldComponent10 ref_16 = new WorldComponent10("Sky Glow", "Strength of the sky style", 100.0, 0.0, 100.0, 1.0);
   public final WorldComponent10 ref_17 = new WorldComponent10("Sky Speed", "How fast the sky style moves", 100.0, 0.0, 300.0, 5.0);
   public final WorldComponent10 ref_18 = new WorldComponent10("Lighting", "Sun-coloured light on surfaces", 62.0, 0.0, 100.0, 1.0);
   public final ParticleComponent ref_19 = new ParticleComponent();
   public static final ParticleComponent3.Entry REF = new ParticleComponent3.Entry(3155046, 14254273, 7830704, 13933774, 16769524, 0.45F, 0.09F);
   public static final ParticleComponent3.Entry REFAlt = new ParticleComponent3.Entry(5867706, 16240262, 11114881, 16760424, 16770209, 0.64F, 0.14F);
   public static final ParticleComponent3.Entry REFNext = new ParticleComponent3.Entry(1384499, 4018794, 3886173, 6716041, 13623288, 0.0F, 0.21F);
   public static final ParticleComponent3.Entry REFMain = new ParticleComponent3.Entry(461330, 2304310, 2830912, 5002344, 13161712, 0.0F, 0.29F);
   public static final ParticleComponent3.Entry REFSub = new ParticleComponent3.Entry(527671, 3032715, 3622516, 6843300, 11717887, 0.14F, 0.29F);

   public ParticleComponent3() {
      super("Atmosphere", "Restyles the sky, fog, light and weather, with an optional blizzard", RegistryMode.REFMain);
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
         this.ref_18,
         this.ref_13,
         this.ref_14,
         this.ref_15,
         this.ref_16,
         this.ref_17
      );

      for (WorldComponent9 worldComponent9 : List.of(this.ref_13, this.ref_14, this.ref_15, this.ref_16, this.ref_17)) {
         worldComponent9.compute(() -> this.ref.matches("Sky"));
      }

      this.refAlt.compute(() -> this.ref.matches("Dawn"));
      this.refNext.compute(() -> this.ref.matches("Dawn"));
      this.refMain.compute(() -> this.ref.matches("Dawn"));
   }

   @Override
   public void updateAlt() {
      RenderComponent14.update();
      this.ref_19.update();
   }

   @KuroEvent6
   public void apply(CfgComponent21 arg) {
      this.ref_19.update();
   }

   @KuroEvent6
   public void apply(CfgComponent11 arg) {
      if (this.check_36() && this.mc.world != null && this.mc.player != null) {
         this.ref_19.apply(this, this.getIntNext(), this.refExtra.getFloat() / 100.0F, this.refCore.getFloat() / 100.0F, this.refAux.getFloat() / 100.0F);
      }
   }

   public int getIntNext() {
      return Math.max(0, LIST.indexOf(this.ref.getTextMain()));
   }

   public float getFloatMain() {
      return this.computeFloat(this.ref_18);
   }

   public float getFloat() {
      return this.computeFloat(this.ref_11);
   }

   public float getFloatAlt() {
      return this.computeFloat(this.ref_12);
   }

   public float[] getAlt() {
      float[] fValArr = compute(this.ref_14.getInteger());
      return new float[]{fValArr[0], fValArr[1], fValArr[2], this.ref.matches("Sky") ? this.computeFloat(this.ref_16) : 0.0F};
   }

   public float[] get() {
      return compute(this.ref_15.getInteger());
   }

   public int getIntAlt() {
      return Math.max(0, LISTAlt.indexOf(this.ref_13.getTextMain()));
   }

   public float getFloatNext() {
      return this.computeFloat(this.ref_17);
   }

   public float computeFloat(WorldComponent10 arg) {
      return arg.getFloat() / 100.0F;
   }

   public ParticleComponent3.Entry2 compute(long l) {
      int num = this.getIntNext();
      if (num == 0) {
         int num2 = this.refAlt.getInteger();
         float[] fValArr = new float[]{(num2 >> 16 & 0xFF) / 255.0F, (num2 >> 8 & 0xFF) / 255.0F, (num2 & 0xFF) / 255.0F};
         return new ParticleComponent3.Entry2(
            0,
            compute(new float[]{0.16F, 0.19F, 0.38F}, fValArr, 0.14F),
            compute(fValArr, 1.12F, 0.88F, 0.62F),
            new float[]{0.56F, 0.62F, 0.8F},
            compute(fValArr, new float[]{0.95F, 0.55F, 0.63F}, 0.42F),
            compute(fValArr, 1.08F, 0.94F, 0.72F),
            compute(l, 0.11F),
            this.refNext.getFloat(),
            this.refMain.getFloat(),
            this.computeFloat(this.refSub),
            0.0F,
            1.0F,
            0.0F
         );
      }

      ParticleComponent3.Entry mapEntry = switch (num) {
         case 4 -> REF;
         case 5 -> REFAlt;
         case 6 -> REFNext;
         case 7 -> REFSub;
         case 8 -> REFMain;
         default -> null;
      };
      if (mapEntry != null) {
         float[] fValArr2 = num == 4 ? new float[]{(float)Math.cos(mapEntry.amountAlt), (float)Math.sin(mapEntry.amountAlt), 0.0F} : compute(l, mapEntry.amountAlt);
         return new ParticleComponent3.Entry2(
            num,
            compute(mapEntry.count),
            compute(mapEntry.countAlt),
            compute(mapEntry.countNext),
            compute(mapEntry.countMain),
            compute(mapEntry.countSub),
            fValArr2,
            0.0F,
            76.0F,
            this.computeFloat(this.refSub) * mapEntry.amount,
            this.computeFloat(this.ref_8),
            this.computeFloat(this.ref_9),
            this.computeFloat(this.ref_10)
         );
      } else {
         int num3 = num - 1;
         return new ParticleComponent3.Entry2(
            num,
            ParticleComponent3.Part.compute(num3, 4),
            ParticleComponent3.Part.compute(num3, 16),
            ParticleComponent3.Part.compute(num3, 40),
            ParticleComponent3.Part.compute(num3, 52),
            ParticleComponent3.Part.compute(num3, 76),
            compute(l, ParticleComponent3.Part.computeFloat(num3, 136)),
            0.0F,
            76.0F,
            ParticleComponent3.Part.matches(num3) ? ParticleComponent3.Part.computeFloat(num3, 104) * this.computeFloat(this.refSub) : 0.0F,
            this.computeFloat(this.ref_8) * ParticleComponent3.Part.computeFloat(num3, 140) * 2.0F,
            this.computeFloat(this.ref_9),
            this.computeFloat(this.ref_10)
         );
      }
   }

   public static float[] compute(int i) {
      return new float[]{(i >> 16 & 0xFF) / 255.0F, (i >> 8 & 0xFF) / 255.0F, (i & 0xFF) / 255.0F};
   }

   public static float[] compute(long l, float f) {
      double dVal = Math.floorMod(l, 24000L) / 24000.0 - 0.25;
      dVal -= Math.floor(dVal);
      double dVal2 = (2.0 * dVal + 0.5 - Math.cos(dVal * Math.PI) * 0.5) / 3.0 * 2.0 * Math.PI;
      float fVal = -((float)Math.sin((float)dVal2)) < 0.0F ? -1.0F : 1.0F;
      return new float[]{fVal * (float)Math.cos(f), (float)Math.sin(f), 0.0F};
   }

   public static float[] compute(float[] fs, float[] gs, float f) {
      float[] fValArr = compute(fs);
      float[] fValArr2 = compute(gs);
      float fVal = Math.clamp(f, 0.0F, 1.0F);

      for (int num = 0; num < 3; num++) {
         float fVal2 = fValArr[num] + (fValArr2[num] - fValArr[num]) * fVal;
         fValArr[num] = fVal2 * fVal2 * fVal2;
      }

      return new float[]{
         computeFloatAlt(4.0767417F * fValArr[0] - 3.3077116F * fValArr[1] + 0.23096994F * fValArr[2]),
         computeFloatAlt(-1.268438F * fValArr[0] + 2.6097574F * fValArr[1] - 0.34131938F * fValArr[2]),
         computeFloatAlt(-0.0041960864F * fValArr[0] - 0.7034186F * fValArr[1] + 1.7076147F * fValArr[2])
      };
   }

   public static float[] compute(float[] fs) {
      float fVal = computeFloat(fs[0]);
      float fVal2 = computeFloat(fs[1]);
      float fVal3 = computeFloat(fs[2]);
      return new float[]{
         (float)Math.cbrt(0.41222146F * fVal + 0.53633255F * fVal2 + 0.051445995F * fVal3),
         (float)Math.cbrt(0.2119035F * fVal + 0.6806995F * fVal2 + 0.10739696F * fVal3),
         (float)Math.cbrt(0.08830246F * fVal + 0.28171885F * fVal2 + 0.6299787F * fVal3)
      };
   }

   public static float computeFloat(float f) {
      return f <= 0.04045F ? f / 12.92F : (float)Math.pow((f + 0.055F) / 1.055F, 2.4);
   }

   public static float computeFloatAlt(float f) {
      f = Math.clamp(f, 0.0F, 1.0F);
      return f <= 0.0031308F ? f * 12.92F : (float)(1.055 * Math.pow(f, 0.4166666666666667) - 0.055);
   }

   public static float[] compute(float[] fs, float f, float g, float h) {
      return new float[]{Math.clamp(fs[0] * f, 0.0F, 1.0F), Math.clamp(fs[1] * g, 0.0F, 1.0F), Math.clamp(fs[2] * h, 0.0F, 1.0F)};
   }

   public record Entry(int count, int countAlt, int countNext, int countMain, int countSub, float amount, float amountAlt) {

      public int countSubAlt() {
         return this.count;
      }

      public int getIntMain() {
         return this.countAlt;
      }

      public int getIntAlt() {
         return this.countNext;
      }

      public int getIntNext() {
         return this.countMain;
      }

      public int getInt() {
         return this.countSub;
      }

      public float amountAltAlt() {
         return this.amount;
      }

      public float getFloat() {
         return this.amountAlt;
      }
   }

   public record Entry2(
      int count,
      float[] amountArray,
      float[] amountArrayAlt,
      float[] amountArrayNext,
      float[] amountArrayMain,
      float[] amountArraySub,
      float[] amountArrayExtra,
      float amount,
      float amountAlt,
      float amountNext,
      float amountMain,
      float amountSub,
      float amountExtra
   ) {

      public int countAlt() {
         return this.count;
      }

      public float[] amountArrayExtraAlt() {
         return this.amountArray;
      }

      public float[] getMain() {
         return this.amountArrayAlt;
      }

      public float[] get() {
         return this.amountArrayNext;
      }

      public float[] getNext() {
         return this.amountArrayMain;
      }

      public float[] getAlt() {
         return this.amountArraySub;
      }

      public float[] getSub() {
         return this.amountArrayExtra;
      }

      public float amountExtraAlt() {
         return this.amount;
      }

      public float getFloatSub() {
         return this.amountAlt;
      }

      public float getFloatAlt() {
         return this.amountNext;
      }

      public float getFloat() {
         return this.amountMain;
      }

      public float getFloatNext() {
         return this.amountSub;
      }

      public float getFloatMain() {
         return this.amountExtra;
      }
   }

   public static final class Part {
      public static final int[][] COUNTARRAYARRAY = new int[][]{
         {
               0,
               1056964608,
               1059313418,
               1063339950,
               1062668861,
               1061997773,
               1060320051,
               1065353216,
               1064178811,
               1061158912,
               1063675494,
               1062668861,
               1060655596,
               1065353216,
               1064514355,
               1063004406,
               1050253722,
               1048911544,
               1047904911,
               1065353216,
               1064682127,
               1063339950,
               1065520988,
               1065772646,
               1064514355,
               0,
               1063675494,
               1050253722,
               1051931443,
               1041865114,
               0,
               1065353216,
               1065353216,
               1065353216,
               1054280253,
               1051931443,
               1,
               1050253722,
               1047233823,
               1040522936,
               1062836634,
               1060320051,
               0
         },
         {
               1,
               1058642330,
               1059816735,
               1061662228,
               1063004406,
               1063339950,
               1064178811,
               0,
               0,
               0,
               1062668861,
               1063339950,
               1064346583,
               1065353216,
               1065353216,
               1065353216,
               1046562734,
               1049582633,
               1053609165,
               1064514355,
               1064849900,
               1065353216,
               1065353216,
               1064514355,
               1061158912,
               0,
               0,
               0,
               1063675494,
               0,
               0,
               1065353216,
               1065353216,
               1065353216,
               0,
               1057803469,
               0,
               1042536202,
               1043878380,
               1047904911,
               1065353216,
               1059481190,
               1065353216
         },
         {
               2,
               1031127695,
               1025758986,
               1025758986,
               1057803469,
               1046562734,
               1034147594,
               1065353216,
               1056964608,
               1045220557,
               1049582633,
               1042536202,
               1036831949,
               1065353216,
               1057803469,
               1043878380,
               1042536202,
               1031127695,
               1025758986,
               1065353216,
               1058977874,
               1050253722,
               1061997773,
               1067030938,
               1065353216,
               1017370378,
               1051931443,
               1058642330,
               1065353216,
               1053609165,
               1060320051,
               1065353216,
               1058642330,
               1050253722,
               1039516303,
               1058642330,
               1,
               1050253722,
               1039516303,
               1025758986,
               1060320051,
               1060320051,
               0
         }
      };

      public static float computeFloat(int i, int j) {
         return Float.intBitsToFloat(COUNTARRAYARRAY[i][j / 4]);
      }

      public static float[] compute(int i, int j) {
         return new float[]{computeFloat(i, j), computeFloat(i, j + 4), computeFloat(i, j + 8)};
      }

      public static boolean matches(int i) {
         return COUNTARRAYARRAY[i][36] != 0;
      }
   }
}
