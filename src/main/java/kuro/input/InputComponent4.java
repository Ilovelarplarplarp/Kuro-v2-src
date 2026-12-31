package kuro.input;

import java.util.Random;

public class InputComponent4 {
   public float Jo;
   public float Jp;
   public float Jq;
   public float Jr;
   public float Js;
   public float Jt;
   public float Ju;
   public int Jv;
   public static final float Jw = 2.5F;
   public int Jx = 0;
   public float Jy = 0.0F;
   public float Jz = 0.0F;
   public float JA = 1.0F;
   public float JB = 1.0F;
   public double JC;
   public double JD;
   public double JE;
   public double JF;
   public double JG;
   public double JH;
   public Random random;
   public static final float JI = 12.0F;

   public InputComponent4() {
      this.update();
   }

   public void update() {
      long longVal = System.nanoTime() ^ Thread.currentThread().getId();
      this.random = new Random(longVal);
      this.Jo = 0.8F + this.random.nextFloat() * 1.2F;
      this.Jp = 0.1F + this.random.nextFloat() * 0.3F;
      this.Jq = 0.01F + this.random.nextFloat() * 0.05F;
      this.Jr = 0.005F + this.random.nextFloat() * 0.025F;
      this.Js = 0.01F + this.random.nextFloat() * 0.04F;
      this.Jt = 0.1F + this.random.nextFloat() * 0.5F;
      this.Ju = 0.75F + this.random.nextFloat() * 0.2F;
      this.Jv = this.random.nextInt(3);
      this.JC = this.random.nextDouble() * 100000.0;
      this.JD = this.random.nextDouble() * 100000.0;
      this.JE = this.random.nextDouble() * 100000.0;
      this.JF = this.random.nextDouble() * 100000.0;
      this.JG = this.random.nextDouble() * 100000.0;
      this.JH = this.random.nextDouble() * 100000.0;
      this.Jx = 0;
      this.Jy = 0.0F;
      this.Jz = 0.0F;
      this.JA = 1.0F;
   }

   public float[] computeAlt(float f, float g, float h, float i) {
      this.Jx++;
      if (this.Jx <= this.Jv) {
         this.JB = 0.05F;
         return new float[]{f, g, this.JB};
      }

      double dVal = System.currentTimeMillis() * 0.001;
      float fVal = computeFloat(f, h);
      float fVal2 = g - i;
      float fVal3 = (float)Math.sqrt(fVal * fVal + fVal2 * fVal2);
      boolean flag = fVal3 > 12.0F;
      float fVal4 = flag ? 0.15F : 1.0F;
      float fVal5 = (float)(
         InputComponent4.Part.computeDoubleAlt(this.JC + dVal * 2.3, this.JD, this.JE) * this.Jq * fVal4
            + InputComponent4.Part.computeDoubleAlt(this.JF + dVal * 5.1, this.JG, this.JH) * this.Jq * 0.3F * fVal4
      );
      float fVal6 = (float)(
         InputComponent4.Part.computeDoubleAlt(this.JC, this.JD + dVal * 1.9, this.JE) * this.Jr * fVal4
            + InputComponent4.Part.computeDoubleAlt(this.JF, this.JG + dVal * 4.3, this.JH) * this.Jr * 0.2F * fVal4
      );
      if (!flag && this.random.nextFloat() < this.Js) {
         this.Jy = (this.random.nextFloat() - 0.5F) * 2.0F * this.Jt;
         this.Jz = (this.random.nextFloat() - 0.5F) * 2.0F * this.Jt * 0.4F;
         this.JA = this.Ju + (this.random.nextFloat() - 0.5F) * 0.05F;
      }

      this.Jy = this.Jy * this.JA;
      this.Jz = this.Jz * this.JA;
      float fVal7 = fVal5 + this.Jy;
      float fVal8 = fVal6 + this.Jz;
      float fVal9 = (float)Math.sqrt(fVal7 * fVal7 + fVal8 * fVal8);
      if (fVal9 > 2.5F) {
         float fVal10 = 2.5F / fVal9;
         fVal7 *= fVal10;
         fVal8 *= fVal10;
      }

      float fVal11 = flag ? this.Jo : this.Jp;
      float fVal12 = (this.random.nextFloat() - 0.5F) * 0.05F * fVal11;
      this.JB = Math.max(0.05F, fVal11 + fVal12);
      float fVal13 = f + fVal7;
      float fVal14 = g + fVal8;
      return new float[]{fVal13, fVal14, this.JB};
   }

   public float[] compute(float f, float g, float h, float i) {
      return this.computeAlt(f, g, h, i);
   }

   public float getFloatAlt() {
      return this.JB;
   }

   public float getFloat() {
      return this.JB;
   }

   public static float computeFloat(float f, float g) {
      return ((f - g) % 360.0F + 540.0F) % 360.0F - 180.0F;
   }

   public static class Part {
      public static final int[] JJ = new int[512];

      public static double computeDoubleAlt(double d, double e, double f) {
         int num = (int)Math.floor(d) & 0xFF;
         int num2 = (int)Math.floor(e) & 0xFF;
         int num3 = (int)Math.floor(f) & 0xFF;
         d -= Math.floor(d);
         e -= Math.floor(e);
         f -= Math.floor(f);
         double dVal = computeDouble(d);
         double dVal2 = computeDouble(e);
         double dVal3 = computeDouble(f);
         int num4 = JJ[num] + num2;
         int num5 = JJ[num4] + num3;
         int num6 = JJ[num4 + 1] + num3;
         int num7 = JJ[num + 1] + num2;
         int num8 = JJ[num7] + num3;
         int num9 = JJ[num7 + 1] + num3;
         return computeDouble(
            dVal3,
            computeDouble(
               dVal2,
               computeDouble(dVal, computeDouble(JJ[num5], d, e, f), computeDouble(JJ[num8], d - 1.0, e, f)),
               computeDouble(dVal, computeDouble(JJ[num6], d, e - 1.0, f), computeDouble(JJ[num9], d - 1.0, e - 1.0, f))
            ),
            computeDouble(
               dVal2,
               computeDouble(dVal, computeDouble(JJ[num5 + 1], d, e, f - 1.0), computeDouble(JJ[num8 + 1], d - 1.0, e, f - 1.0)),
               computeDouble(dVal, computeDouble(JJ[num6 + 1], d, e - 1.0, f - 1.0), computeDouble(JJ[num9 + 1], d - 1.0, e - 1.0, f - 1.0))
            )
         );
      }

      public static double computeDouble(double d) {
         return d * d * d * (d * (d * 6.0 - 15.0) + 10.0);
      }

      public static double computeDouble(double d, double e, double f) {
         return e + d * (f - e);
      }

      public static double computeDouble(int i, double d, double e, double f) {
         int num2 = i & 15;
         double num3 = num2 < 8 ? d : e;
         double dVal4 = num2 < 4 ? e : (num2 != 12 && num2 != 14 ? f : d);
         return ((num2 & 1) == 0 ? num3 : -num3) + ((num2 & 2) == 0 ? dVal4 : -dVal4);
      }

      static {
         int[] numArr = new int[]{
            151,
            160,
            137,
            91,
            90,
            15,
            131,
            13,
            201,
            95,
            96,
            53,
            194,
            233,
            7,
            225,
            140,
            36,
            103,
            30,
            69,
            142,
            8,
            99,
            37,
            240,
            21,
            10,
            23,
            190,
            6,
            148,
            247,
            120,
            234,
            75,
            0,
            26,
            56,
            62,
            94,
            252,
            219,
            203,
            117,
            35,
            11,
            32,
            57,
            177,
            33,
            88,
            237,
            149,
            56,
            87,
            174,
            20,
            125,
            136,
            171,
            168,
            68,
            175,
            74,
            165,
            71,
            134,
            139,
            48,
            27,
            166,
            77,
            146,
            158,
            231,
            83,
            111,
            229,
            122,
            60,
            211,
            133,
            230,
            220,
            105,
            92,
            41,
            55,
            46,
            245,
            40,
            244,
            102,
            143,
            54,
            65,
            25,
            63,
            161,
            1,
            216,
            80,
            73,
            209,
            76,
            132,
            187,
            208,
            89,
            18,
            169,
            200,
            196,
            135,
            130,
            116,
            188,
            159,
            86,
            164,
            100,
            109,
            198,
            173,
            186,
            3,
            64,
            52,
            217,
            226,
            250,
            124,
            123,
            5,
            202,
            38,
            147,
            118,
            126,
            255,
            82,
            85,
            212,
            207,
            206,
            59,
            227,
            47,
            16,
            58,
            17,
            182,
            189,
            28,
            42,
            223,
            183,
            170,
            213,
            119,
            248,
            152,
            2,
            44,
            154,
            163,
            70,
            221,
            153,
            101,
            155,
            167,
            43,
            172,
            9,
            129,
            22,
            39,
            253,
            19,
            98,
            108,
            110,
            79,
            113,
            224,
            232,
            178,
            185,
            112,
            104,
            218,
            246,
            97,
            228,
            251,
            34,
            242,
            193,
            238,
            210,
            144,
            12,
            191,
            179,
            162,
            241,
            81,
            51,
            145,
            235,
            249,
            14,
            239,
            107,
            49,
            192,
            214,
            31,
            181,
            199,
            106,
            157,
            184,
            84,
            204,
            176,
            115,
            121,
            50,
            45,
            127,
            4,
            150,
            254,
            138,
            236,
            205,
            93,
            222,
            114,
            67,
            29,
            24,
            72,
            243,
            141,
            128,
            195,
            78,
            66,
            215,
            61,
            156,
            180
         };

         for (int num10 = 0; num10 < 256; num10++) {
            JJ[256 + num10] = JJ[num10] = numArr[num10];
         }
      }
   }
}
