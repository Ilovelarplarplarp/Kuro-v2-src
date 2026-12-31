package kuro.input;

import java.util.concurrent.atomic.AtomicBoolean;
import kuro.render.gl.GlComponent5;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.math.MathHelper;

public class InputComponent11 {
   public static final int JY = 1;
   public static final int JZ = 5;
   public static final int Ka = 10;
   public static final int Kb = 20;
   public static final AtomicBoolean Kc = new AtomicBoolean(false);
   public static final long Kd = 100L;
   public static boolean Ke = false;
   public static boolean Kf = false;
   public static boolean Kg = false;
   public static float Kh = 10.0F;
   public static float Ki = 0.0F;
   public static float Kj = 0.0F;
   public static Object Kk = null;
   public static long Kl = 0L;
   public static boolean Km = false;
   public static int Kn = 0;
   public static float amount = 0.0F;
   public static float amountAlt = 0.0F;
   public static float Ko = 0.0F;
   public static float Kp = 0.0F;
   public static float amountNext = 0.0F;
   public static float Kq = 0.0F;
   public static boolean Kr = false;
   public static float Ks = 0.0F;
   public static float Kt = 0.0F;
   public static boolean Ku = false;
   public static float Kv = 0.0F;
   public static boolean Kw = false;
   public static boolean Kx = false;
   public static float amountMain = 0.0F;
   public static float amountSub = 0.0F;
   public static double Ky = Math.random() * 1000.0;
   public static double Kz = Math.random() * 1000.0;
   public static double KA = Math.random() * 1000.0;
   public static float KB = 0.0F;
   public static float KC = 0.0F;
   public static float KD = 0.0F;
   public static float KE = 0.0F;
   public static boolean KF = false;
   public static float KG = 0.0F;
   public static float KH = 0.0F;
   public static boolean KI = false;

   public static boolean checkAlt() {
      return Kc.get();
   }

   public static boolean checkNext() {
      synchronized (Kc) {
         return Ke && (Kf || System.currentTimeMillis() - Kl <= 100L);
      }
   }

   public static float getFloatAux() {
      synchronized (Kc) {
         return amount;
      }
   }

   public static float getFloatSub() {
      synchronized (Kc) {
         return amountAlt;
      }
   }

   public static float getFloatMain() {
      synchronized (Kc) {
         return Ko;
      }
   }

   public static float getFloatExtra() {
      synchronized (Kc) {
         return Kp;
      }
   }

   public static float getFloatEx() {
      synchronized (Kc) {
         return KF ? KB : amount;
      }
   }

   public static float getFloatNext() {
      synchronized (Kc) {
         return KF ? KC : amount;
      }
   }

   public static float getFloatExt() {
      synchronized (Kc) {
         return KF ? KD : amountAlt;
      }
   }

   public static float getFloat_10() {
      synchronized (Kc) {
         return KF ? KE : amountAlt;
      }
   }

   public static float getFloat() {
      synchronized (Kc) {
         return KI ? KG : getFloatEx();
      }
   }

   public static float getFloatCore() {
      synchronized (Kc) {
         return KI ? KH : getFloatNext();
      }
   }

   public static void apply(ClientPlayerEntity clientPlayerEntity, float f) {
      synchronized (Kc) {
         if (!KI) {
            KG = clientPlayerEntity.bodyYaw;
            KH = clientPlayerEntity.lastBodyYaw;
            KI = true;
         } else {
            KH = KG;
         }

         double dVal = clientPlayerEntity.getX() - clientPlayerEntity.lastX;
         double dVal2 = clientPlayerEntity.getZ() - clientPlayerEntity.lastZ;
         float fVal = KG;
         if ((float)(dVal * dVal + dVal2 * dVal2) > 0.0025F) {
            float fVal2 = (float)(Math.atan2(dVal2, dVal) * 180.0 / Math.PI) - 90.0F;
            float fVal3 = Math.abs(MathHelper.wrapDegrees(f - fVal2));
            fVal = fVal3 > 95.0F && fVal3 < 265.0F ? fVal2 - 180.0F : fVal2;
         }

         if (GlComponent5.matches(clientPlayerEntity)) {
            fVal = f;
         }

         KG = KG + computeFloat(fVal, KG) * 0.3F;
         float fVal4 = computeFloat(f, KG);
         fVal4 = Math.clamp(fVal4, -75.0F, 75.0F);
         KG = f - fVal4;
         if (fVal4 * fVal4 > 2500.0F) {
            KG += fVal4 * 0.2F;
         }

         while (KG - KH < -180.0F) {
            KH -= 360.0F;
         }

         while (KG - KH >= 180.0F) {
            KH += 360.0F;
         }
      }
   }

   public static void updateAlt() {
      synchronized (Kc) {
         KI = false;
         KG = 0.0F;
         KH = 0.0F;
      }
   }

   public static boolean check() {
      return Kw;
   }

   public static float getFloatAlt() {
      synchronized (Kc) {
         return Kv;
      }
   }

   public static void updateSub() {
      synchronized (Kc) {
         MinecraftClient minecraftClient = MinecraftClient.getInstance();
         boolean flag = Ke && System.currentTimeMillis() - Kl <= 100L;
         if (Ke && !flag && !Kf) {
            updateNext();
         }

         if (Kf) {
            if (minecraftClient.player != null && !matches(minecraftClient.player.getYaw(), minecraftClient.player.getPitch())) {
               Kc.set(true);
            } else {
               update();
            }
         } else if (flag) {
            Kc.set(true);
         } else if (Kc.get() && !Kx) {
            update();
         }

         Kx = false;
         Km = false;
         Kn = 0;
      }
   }

   public static void updateExtra() {
      synchronized (Kc) {
         boolean flag = Ke && (Kf || System.currentTimeMillis() - Kl <= 100L);
         if (!Km) {
            if (flag) {
               Kc.set(true);
               Kw = false;
               Kv = 0.0F;
               Km = false;
               Kn = 0;
               amountMain = 0.0F;
               amountSub = 0.0F;
            } else {
               update();
               KF = false;
            }
         } else {
            Kc.set(false);
            Kw = false;
            Kv = 0.0F;
         }
      }
   }

   public static void updateNext() {
      Kf = true;
      Kg = false;
      Ki = 0.0F;
      Kj = 0.0F;
      Kc.set(true);
   }

   public static void update() {
      Kc.set(false);
      Ke = false;
      Kf = false;
      Kg = false;
      Kh = 10.0F;
      Ki = 0.0F;
      Kj = 0.0F;
      Kk = null;
      Kl = 0L;
      Kr = false;
      Ku = false;
      Kw = false;
      Kx = false;
      Kv = 0.0F;
      Km = false;
      Kn = 0;
      amountMain = 0.0F;
      amountSub = 0.0F;
   }

   public static boolean matches(float f, float g) {
      MinecraftClient minecraftClient = MinecraftClient.getInstance();
      float fVal = Math.clamp(g, -90.0F, 90.0F);
      if (!Kg) {
         Kg = true;
         Ki = 0.0F;
         Kj = 0.0F;
      }

      if (Kh >= 10.0F) {
         amount = f;
         amountAlt = fVal;
      } else {
         float fVal2 = Math.max(0.1F, Math.min(9.9F, Kh));
         float fVal3 = Math.max(0.005F, 0.001F + 0.25F * (1.0F - fVal2 / 10.0F));
         float[] fValArr = computeAlt(amount, f, Ki, fVal3, 100000.0F, 0.05F);
         amount = fValArr[0];
         Ki = fValArr[1];
         float[] fValArr2 = compute(amountAlt, fVal, Kj, fVal3, 100000.0F, 0.05F);
         amountAlt = Math.clamp(fValArr2[0], -90.0F, 90.0F);
         Kj = fValArr2[1];
      }

      boolean flag = Math.abs(computeFloat(f, amount)) < 0.01F && Math.abs(fVal - amountAlt) < 0.01F;
      if (flag) {
         amount = f;
         amountAlt = fVal;
      }

      amountNext = amount;
      Kq = amountAlt;
      Kr = true;
      Ks = amount;
      Kt = amountAlt;
      Ku = true;
      if (!KF) {
         if (minecraftClient.player != null) {
            KB = minecraftClient.player.getYaw();
            KC = minecraftClient.player.lastYaw;
            KD = minecraftClient.player.getPitch();
            KE = minecraftClient.player.lastPitch;
         } else {
            KB = amount;
            KC = amount;
            KD = amountAlt;
            KE = amountAlt;
         }

         KF = true;
      } else {
         KC = KB;
         KE = KD;
         KB = KB + computeFloat(amount, KB) * 0.4F;
         KD = KD + (amountAlt - KD) * 0.4F;
      }

      return flag;
   }

   public static void apply(float f, float g) {
      apply(f, g, 10.0F, 5);
   }

   public static void apply(float f, float g, float h) {
      apply(f, g, h, 5);
   }

   public static void apply(float f, float g, float h, int i) {
      apply(f, g, h, i, null);
   }

   public static void apply(float f, float g, float h, int i, Object object) {
      synchronized (Kc) {
         if (!Km || i >= Kn) {
            Kn = i;
            Kk = object;
            Kx = true;
            Ke = true;
            Kf = false;
            Kg = false;
            Kh = h;
            Ki = 0.0F;
            Kj = 0.0F;
            Kl = System.currentTimeMillis();
            if (!Kr) {
               amountNext = Ko;
               Kq = Kp;
               amountMain = 0.0F;
               amountSub = 0.0F;
               Kr = true;
            }

            if (!Ku) {
               Ks = Ko;
               Kt = Kp;
               Ku = true;
            }

            float fVal = Ks;
            float fVal2 = Kt;
            Kv = computeFloat(f, Ko);
            Kw = true;
            MinecraftClient minecraftClient = MinecraftClient.getInstance();
            double dVal = System.currentTimeMillis() * 0.0015;
            float fVal3 = 1.8F;
            float fVal4 = 2.2F;
            float fVal5 = 0.08F;
            float fVal6 = computeFloat(f, amountNext);
            float fVal7 = g - Kq;
            double dVal2 = Math.sqrt(fVal6 * fVal6 + fVal7 * fVal7);
            float fVal8 = dVal2 < 3.0 ? 1.2F : 0.6F;
            float fVal9 = (float)(InputComponent11.Part.computeDoubleAlt(dVal * fVal3 + Ky, Kz, KA) * fVal5 * fVal8);
            float fVal10 = (float)(InputComponent11.Part.computeDoubleAlt(Ky, dVal * fVal4 + Kz, KA) * fVal5 * fVal8);
            float fVal11;
            float fVal12;
            if (h >= 10.0F) {
               float fVal13 = amountNext + computeFloat(f, amountNext);
               amountNext = fVal13;
               Kq = g;
               amountMain = 0.0F;
               amountSub = 0.0F;
               fVal11 = fVal13;
               fVal12 = g;
            } else {
               float fVal14 = Math.max(0.1F, Math.min(9.9F, h));
               float fVal15 = 0.001F + 0.25F * (1.0F - fVal14 / 10.0F);
               float fVal16 = fVal15;
               if (dVal2 > 80.0) {
                  double dVal3 = dVal2 / 180.0;
                  float fVal17 = (float)(Math.random() * 0.03 - 0.015);
                  fVal16 = fVal15 + (float)(dVal3 * 0.08) + fVal17;
               }

               fVal16 = Math.max(0.005F, fVal16);
               float fVal18 = 100000.0F;
               float[] fValArr = computeAlt(amountNext, f, amountMain, fVal16, fVal18, 0.05F);
               amountNext = fValArr[0];
               amountMain = fValArr[1];
               float[] fValArr2 = compute(Kq, g, amountSub, fVal16, fVal18, 0.05F);
               Kq = fValArr2[0];
               amountSub = fValArr2[1];
               fVal11 = amountNext + fVal9;
               fVal12 = Kq + fVal10;
            }

            fVal12 = Math.clamp(fVal12, -90.0F, 90.0F);
            if (minecraftClient.options != null && minecraftClient.options.getMouseSensitivity() != null) {
               float fVal19 = ((Double)minecraftClient.options.getMouseSensitivity().getValue()).floatValue() * 0.6F + 0.2F;
               float fVal20 = fVal19 * fVal19 * fVal19 * 1.2F;
               float fVal21 = Math.round(computeFloat(fVal11, fVal) / fVal20) * fVal20;
               amount = fVal + fVal21;
               float fVal22 = Math.round((fVal12 - fVal2) / fVal20) * fVal20;
               amountAlt = fVal2 + fVal22;
            } else {
               amount = fVal + computeFloat(fVal11, fVal);
               amountAlt = fVal12;
            }

            amountAlt = Math.clamp(amountAlt, -90.0F, 90.0F);
            Ks = amount;
            Kt = amountAlt;
            if (!KF) {
               if (minecraftClient.player != null) {
                  KB = minecraftClient.player.getYaw();
                  KC = minecraftClient.player.lastYaw;
                  KD = minecraftClient.player.getPitch();
                  KE = minecraftClient.player.lastPitch;
               } else {
                  KB = amount;
                  KC = amount;
                  KD = amountAlt;
                  KE = amountAlt;
               }

               KF = true;
            } else {
               KC = KB;
               KE = KD;
               float fVal23 = computeFloat(amount, KB);
               float fVal24 = amountAlt - KD;
               KB += fVal23 * 0.4F;
               KD += fVal24 * 0.4F;
            }

            Kc.set(true);
            Km = true;
         }
      }
   }

   public static float computeFloat(float f, float g) {
      return ((f - g) % 360.0F + 540.0F) % 360.0F - 180.0F;
   }

   public static void applyAlt(float f, float g) {
      synchronized (Kc) {
         Ko = f;
         Kp = g;
      }
   }

   public static void apply(Object object) {
      synchronized (Kc) {
         if (object != null && Kk == object) {
            updateCore();
         }
      }
   }

   public static void updateMain() {
      synchronized (Kc) {
         update();
         KF = false;
         KI = false;
         KG = 0.0F;
         KH = 0.0F;
      }
   }

   public static void updateCore() {
      synchronized (Kc) {
         if (!Ke && !Kc.get()) {
            update();
         } else {
            if (!Kf) {
               updateNext();
            }
         }
      }
   }

   public static float[] computeAlt(float f, float g, float h, float i, float j, float k) {
      float fVal = computeFloat(g, f);
      return compute(f, f + fVal, h, i, j, k);
   }

   public static float[] compute(float f, float g, float h, float i, float j, float k) {
      i = Math.max(1.0E-4F, i);
      float fVal = 2.0F / i;
      float fVal2 = fVal * k;
      float fVal3 = 1.0F / (1.0F + fVal2 + 0.48F * fVal2 * fVal2 + 0.235F * fVal2 * fVal2 * fVal2);
      float fVal4 = f - g;
      float fVal5 = g;
      float fVal6 = j * i;
      fVal4 = Math.max(-fVal6, Math.min(fVal6, fVal4));
      float fVal7 = f - fVal4;
      float fVal8 = (h + fVal * fVal4) * k;
      h = (h - fVal * fVal8) * fVal3;
      float fVal9 = fVal7 + (fVal4 + fVal8) * fVal3;
      if (fVal5 - f > 0.0F == fVal9 > fVal5) {
         fVal9 = fVal5;
         h = (fVal9 - fVal5) / k;
      }

      return new float[]{fVal9, h};
   }

   public static class Part {
      public static final int[] KJ = new int[512];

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
         int num4 = KJ[num] + num2;
         int num5 = KJ[num4] + num3;
         int num6 = KJ[num4 + 1] + num3;
         int num7 = KJ[num + 1] + num2;
         int num8 = KJ[num7] + num3;
         int num9 = KJ[num7 + 1] + num3;
         return computeDouble(
            dVal3,
            computeDouble(
               dVal2,
               computeDouble(dVal, computeDouble(KJ[num5], d, e, f), computeDouble(KJ[num8], d - 1.0, e, f)),
               computeDouble(dVal, computeDouble(KJ[num6], d, e - 1.0, f), computeDouble(KJ[num9], d - 1.0, e - 1.0, f))
            ),
            computeDouble(
               dVal2,
               computeDouble(dVal, computeDouble(KJ[num5 + 1], d, e, f - 1.0), computeDouble(KJ[num8 + 1], d - 1.0, e, f - 1.0)),
               computeDouble(dVal, computeDouble(KJ[num6 + 1], d, e - 1.0, f - 1.0), computeDouble(KJ[num9 + 1], d - 1.0, e - 1.0, f - 1.0))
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
            KJ[256 + num10] = KJ[num10] = numArr[num10];
         }
      }
   }
}
