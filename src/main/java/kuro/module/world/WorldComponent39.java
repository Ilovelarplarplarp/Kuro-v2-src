package kuro.module.world;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicLong;
import kuro.core.cfg.CfgComponent11;
import kuro.core.cfg.CfgComponent19;
import kuro.core.cfg.CfgComponent21;
import kuro.core.cfg.CfgComponent9;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.module.render.RenderComponent15;
import kuro.module.render.RenderComponent5;
import kuro.module.render.RenderComponent9;
import kuro.render.gl.GlComponent2;
import kuro.render.gui.GuiComponent27;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.registry.BuiltinRegistries;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper.Impl;
import net.minecraft.registry.RegistryWrapper.WrapperLookup;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.gen.GeneratorOptions;
import net.minecraft.world.gen.chunk.ChunkGeneratorSettings;
import net.minecraft.world.gen.densityfunction.DensityFunction;
import net.minecraft.world.gen.densityfunction.DensityFunction.UnblendedNoisePos;
import net.minecraft.world.gen.noise.NoiseConfig;

public class WorldComponent39 extends RegistryComponent4 {
   public static final int COUNT = 15;
   public static final int COUNTAlt = 4;
   public static final int COUNTNext = 8;
   public final kuro.core.world.WorldComponent5 ref = new kuro.core.world.WorldComponent5("Seed", "Server world seed (number or text)", "6608149111735331168");
   public final kuro.core.world.WorldComponent12 refAlt = new kuro.core.world.WorldComponent12(
      "Dimension", "Worldgen noise preset", "Overworld", List.of("Overworld", "Nether")
   );
   public final kuro.core.world.WorldComponent12 refNext = new kuro.core.world.WorldComponent12(
      "Cave Style", "Floor Only is cleanest; Full Shell shows full 3D tunnels", "Floor & Ceiling", List.of("Floor & Ceiling", "Floor Only", "Full Shell")
   );
   public final kuro.core.world.WorldComponent10 refMain = new kuro.core.world.WorldComponent10(
      "Min Y", "Lowest Y level to scan (bedrock = -60)", -60.0, -64.0, 64.0, 4.0
   );
   public final kuro.core.world.WorldComponent10 refSub = new kuro.core.world.WorldComponent10("Max Y", "Highest Y level to scan", 48.0, -32.0, 128.0, 4.0);
   public final kuro.core.world.WorldComponent12 refExtra = new kuro.core.world.WorldComponent12(
      "Resolution", "Cave mesh voxel step (2 Blocks is optimal speed/detail)", "2 Blocks", List.of("2 Blocks", "4 Blocks", "1 Block")
   );
   public final kuro.core.world.WorldComponent10 refCore = new kuro.core.world.WorldComponent10(
      "Chunk Range", "0 = use full render distance", 0.0, 0.0, 16.0, 1.0
   );
   public final kuro.core.world.WorldComponent8 refAux = new kuro.core.world.WorldComponent8("Depth Gradient", "Color caves by Y depth", true);
   public final kuro.core.world.WorldComponent6 ref_8 = new kuro.core.world.WorldComponent6("Cave Color", "Cave color when Depth Gradient is off", -2859265);
   public final kuro.core.world.WorldComponent10 ref_9 = new kuro.core.world.WorldComponent10("Cave Opacity", "Cave wall opacity", 0.22, 0.05, 0.7, 0.02);
   public final kuro.core.world.WorldComponent10 ref_10 = new kuro.core.world.WorldComponent10(
      "Max Quads", "Cap rendered quads per frame for high FPS", 24000.0, 4000.0, 60000.0, 2000.0
   );
   public static volatile WrapperLookup wrapperLookup;
   public final Map<Long, WorldComponent39.Entry> map = new ConcurrentHashMap<>();
   public final Set<Long> set = ConcurrentHashMap.newKeySet();
   public final AtomicLong atomicLong = new AtomicLong(0L);
   public ExecutorService executorService;
   public volatile WorldComponent39.Contract ref_11;
   public String text = "";
   public boolean flag;
   public long longVal;

   public WorldComponent39() {
      super("Cave Analyzer", "Predicts theoretical caves down to bedrock using a set server seed", RegistryMode.REFMain);
      this.ref_8.compute(() -> !this.refAux.getBoolean());
      this.apply(this.ref, this.refAlt, this.refNext, this.refMain, this.refSub, this.refExtra, this.refCore, this.refAux, this.ref_8, this.ref_9, this.ref_10);
   }

   @Override
   public void update() {
      this.updateSub();
      this.updateExtra();
   }

   @Override
   public void updateAlt() {
      this.updateExtra();
      this.updateMain();
      RenderComponent9.apply(this);
   }

   @KuroEvent6
   public void apply(CfgComponent19 arg) {
      if (this.check_36()) {
         this.updateExtra();
      }
   }

   @KuroEvent6
   public void apply(CfgComponent21 arg) {
      this.updateExtra();
      RenderComponent9.apply(this);
   }

   public void updateSub() {
      if (this.executorService == null || this.executorService.isShutdown()) {
         this.executorService = Executors.newFixedThreadPool(2, runnable -> {
            Thread thread = new Thread(runnable, "Kuro-CaveAnalyzer");
            thread.setDaemon(true);
            return thread;
         });
      }
   }

   public void updateMain() {
      if (this.executorService != null) {
         this.executorService.shutdownNow();
         this.executorService = null;
      }
   }

   public void updateExtra() {
      this.atomicLong.incrementAndGet();
      this.map.clear();
      this.set.clear();
      this.ref_11 = null;
      this.text = "";
      this.flag = false;
   }

   public String getTextAlt() {
      return this.ref.getText()
         + "|"
         + this.refAlt.getTextMain()
         + "|"
         + this.refNext.getTextMain()
         + "|"
         + this.refMain.getInt()
         + "|"
         + this.refSub.getInt()
         + "|"
         + this.refExtra.getTextMain()
         + "|"
         + this.refAux.getBoolean()
         + "|"
         + this.ref_8.getInteger();
   }

   public int getIntNext() {
      if (this.refExtra.matches("1 Block")) {
         return 1;
      } else {
         return this.refExtra.matches("4 Blocks") ? 4 : 2;
      }
   }

   public int getIntAlt() {
      int num = this.refCore.getInt();
      return num > 0 ? num : Math.min(14, Math.max(2, this.mc.options.getClampedViewDistance()));
   }

   public void updateNext() {
      String str = this.getTextAlt();
      if (!str.equals(this.text) || this.ref_11 == null && !this.flag) {
         this.updateExtra();
         this.text = str;

         try {
            long longVal2 = computeLong(this.ref.getText());
            WrapperLookup wrapperLookup2 = wrapperLookup;
            if (wrapperLookup2 == null) {
               wrapperLookup2 = BuiltinRegistries.createWrapperLookup();
               wrapperLookup = wrapperLookup2;
            }

            RegistryKey registryKey = this.refAlt.matches("Nether") ? ChunkGeneratorSettings.NETHER : ChunkGeneratorSettings.OVERWORLD;
            ChunkGeneratorSettings chunkGeneratorSettings = (ChunkGeneratorSettings)wrapperLookup2.getOrThrow(RegistryKeys.CHUNK_GENERATOR_SETTINGS).getOrThrow(registryKey).value();
            Impl impl = wrapperLookup2.getOrThrow(RegistryKeys.NOISE_PARAMETERS);
            NoiseConfig noiseConfig = NoiseConfig.create(chunkGeneratorSettings, impl, longVal2);
            DensityFunction densityFunction = noiseConfig.getNoiseRouter().finalDensity();
            this.ref_11 = (i, j, k) -> densityFunction.sample(new UnblendedNoisePos(i, j, k));
            this.flag = false;
         } catch (Throwable err) {
            this.flag = true;
            GuiComponent27.applyAlt("[Cave Analyzer] Failed to init seed noise: " + err.getMessage());
            this.ref_11 = null;
         }
      }
   }

   public static long computeLong(String string) {
      if (string != null && !string.isBlank()) {
         String str = string.trim();

         try {
            return Long.parseLong(str);
         } catch (NumberFormatException numberFormatException) {
            return GeneratorOptions.parseSeed(str).orElse(str.hashCode());
         }
      } else {
         return 0L;
      }
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (this.check_36() && arg.checkNext() && this.mc.player != null && this.mc.world != null) {
         this.updateNext();
         WorldComponent39.Contract contract = this.ref_11;
         if (contract != null) {
            long longVal2 = System.currentTimeMillis();
            if (longVal2 - this.longVal >= 140L) {
               this.longVal = longVal2;
               ClientWorld world2 = this.mc.world;
               int num = this.mc.player.getBlockPos().getX() >> 4;
               int num2 = this.mc.player.getBlockPos().getZ() >> 4;
               int num3 = this.getIntAlt();
               int num4 = num3 + 2;
               this.map.entrySet().removeIf(entry -> {
                  WorldComponent39.Entry mapEntry = entry.getValue();
                  return Math.abs(mapEntry.countNextAlt() - num) > num4 || Math.abs(mapEntry.getIntAlt() - num2) > num4;
               });
               this.updateSub();
               long longVal3 = this.atomicLong.get();
               int num5 = this.getIntNext();
               int num6 = Math.max(world2.getBottomY(), Math.min(this.refMain.getInt(), this.refSub.getInt()));
               int num7 = Math.min(world2.getTopYInclusive() - 1, Math.max(this.refMain.getInt(), this.refSub.getInt()));
               boolean flag2 = this.refAux.getBoolean();
               int num8 = this.ref_8.getInteger() & 16777215;
               String str = this.refNext.getTextMain();
               int num9 = 0;

               for (int num10 = 0; num10 <= num3 && num9 < 10; num10++) {
                  for (int num11 = -num10; num11 <= num10 && num9 < 10; num11++) {
                     for (int num12 = -num10; num12 <= num10 && num9 < 10; num12++) {
                        if (num10 <= 0 || Math.abs(num11) == num10 || Math.abs(num12) == num10) {
                           int num13 = num + num11;
                           int num14 = num2 + num12;
                           long longVal4 = computeLong(num13, num14);
                           if (!this.map.containsKey(longVal4) && this.set.add(longVal4)) {
                              num9++;
                              this.executorService.submit(() -> {
                                 try {
                                    if (this.atomicLong.get() == longVal3) {
                                       WorldComponent39.Entry elem = compute(contract, num13, num14, num6, num7, num5, str, flag2, num8);
                                       if (this.atomicLong.get() == longVal3) {
                                          this.map.put(longVal4, elem);
                                       }

                                       return;
                                    }
                                 } catch (Throwable elem2) {
                                    return;
                                 } finally {
                                    this.set.remove(longVal4);
                                 }
                              });
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public static WorldComponent39.Entry compute(WorldComponent39.Contract arg, int i, int j, int k, int l, int m, String string, boolean bl, int n) {
      int num = i << 4;
      int num2 = j << 4;
      int num3 = Math.floorDiv(k, 8) * 8;
      int num4 = Math.min(160, l + 32);
      int num5 = Math.floorDiv(num4, 8) * 8 + 8;
      int num6 = (num5 - num3) / 8 + 1;
      byte byteVal = 5;
      double[] dValArr = new double[byteVal * byteVal * num6];

      for (int num7 = 0; num7 < byteVal; num7++) {
         int num8 = num + num7 * 4;

         for (int num9 = 0; num9 < byteVal; num9++) {
            int num10 = num2 + num9 * 4;
            int num11 = (num7 * byteVal + num9) * num6;

            for (int num12 = 0; num12 < num6; num12++) {
               int num13 = num3 + num12 * 8;
               dValArr[num11 + num12] = arg.at(num8, num13, num10);
            }
         }
      }

      int num14 = 16 / m;
      int num15 = 16 / m;
      int num16 = Math.max(1, (l - k) / m + 1);
      boolean[] flagArr = new boolean[num14 * num16 * num15];

      for (int num17 = 0; num17 < num14; num17++) {
         int num18 = num17 * m + (m >> 1);

         for (int num19 = 0; num19 < num15; num19++) {
            int num20 = num19 * m + (m >> 1);
            boolean flag2 = false;

            for (int num21 = num4; num21 > l; num21 -= 4) {
               if (computeDouble(dValArr, byteVal, num6, num3, num18, num21, num20) > 0.0) {
                  flag2 = true;
                  break;
               }
            }

            for (int num22 = num16 - 1; num22 >= 0; num22--) {
               int num23 = k + num22 * m;
               double dVal = computeDouble(dValArr, byteVal, num6, num3, num18, num23, num20);
               if (dVal > 0.0) {
                  flag2 = true;
               } else if (flag2) {
                  flagArr[computeInt(num17, num22, num19, num16, num15)] = true;
               }
            }
         }
      }

      WorldComponent39.Part part = new WorldComponent39.Part(3840);
      boolean flag3 = "Floor Only".equals(string);
      boolean flag4 = "Full Shell".equals(string);

      for (int num24 = 0; num24 < num16; num24++) {
         int num25 = k + num24 * m;
         int num26 = bl ? computeInt(num25) : n;
         float fVal = num25;
         float fVal2 = num25 + m;
         apply(part, flagArr, num14, num16, num15, num24, num, num2, m, fVal + 0.04F, false, computeInt(num26, 0.92F));
         if (!flag3) {
            apply(part, flagArr, num14, num16, num15, num24, num, num2, m, fVal2 - 0.04F, true, computeInt(num26, 1.0F));
         }

         if (flag4) {
            int num27 = computeInt(num26, 0.84F);
            float fVal3 = (num27 >> 16 & 0xFF) / 255.0F;
            float fVal4 = (num27 >> 8 & 0xFF) / 255.0F;
            float fVal5 = (num27 & 0xFF) / 255.0F;

            for (int num28 = 0; num28 < num14; num28++) {
               float fVal6 = num + num28 * m;
               float fVal7 = fVal6 + m;

               for (int num29 = 0; num29 < num15; num29++) {
                  if (flagArr[computeInt(num28, num24, num29, num16, num15)]) {
                     float fVal8 = num2 + num29 * m;
                     float fVal9 = fVal8 + m;
                     if (num29 > 0 && !flagArr[computeInt(num28, num24, num29 - 1, num16, num15)]) {
                        part.apply(fVal6, fVal, fVal8, fVal6, fVal2, fVal8, fVal7, fVal2, fVal8, fVal7, fVal, fVal8, fVal3, fVal4, fVal5);
                     }

                     if (num29 + 1 < num15 && !flagArr[computeInt(num28, num24, num29 + 1, num16, num15)]) {
                        part.apply(fVal6, fVal, fVal9, fVal7, fVal, fVal9, fVal7, fVal2, fVal9, fVal6, fVal2, fVal9, fVal3, fVal4, fVal5);
                     }

                     if (num28 > 0 && !flagArr[computeInt(num28 - 1, num24, num29, num16, num15)]) {
                        part.apply(fVal6, fVal, fVal8, fVal6, fVal, fVal9, fVal6, fVal2, fVal9, fVal6, fVal2, fVal8, fVal3, fVal4, fVal5);
                     }

                     if (num28 + 1 < num14 && !flagArr[computeInt(num28 + 1, num24, num29, num16, num15)]) {
                        part.apply(fVal7, fVal, fVal8, fVal7, fVal2, fVal8, fVal7, fVal2, fVal9, fVal7, fVal, fVal9, fVal3, fVal4, fVal5);
                     }
                  }
               }
            }
         }
      }

      return new WorldComponent39.Entry(i, j, part.get(), part.getInt());
   }

   public static double computeDouble(double[] ds, int i, int j, int k, int l, int m, int n) {
      int num = l >> 2;
      int num2 = n >> 2;
      int num3 = m - k;
      int num4 = num3 >> 3;
      if (num4 < 0) {
         num4 = 0;
      }

      if (num4 >= j - 1) {
         num4 = j - 2;
      }

      double dVal = (l & 3) * 0.25;
      double dVal2 = (n & 3) * 0.25;
      double dVal3 = (num3 - (num4 << 3)) * 0.125;
      int num5 = (num * i + num2) * j + num4;
      int num6 = ((num + 1) * i + num2) * j + num4;
      int num7 = (num * i + num2 + 1) * j + num4;
      int num8 = ((num + 1) * i + num2 + 1) * j + num4;
      double dVal4 = ds[num5] + dVal * (ds[num6] - ds[num5]);
      double dVal5 = ds[num5 + 1] + dVal * (ds[num6 + 1] - ds[num5 + 1]);
      double dVal6 = ds[num7] + dVal * (ds[num8] - ds[num7]);
      double dVal7 = ds[num7 + 1] + dVal * (ds[num8 + 1] - ds[num7 + 1]);
      double dVal8 = dVal4 + dVal3 * (dVal5 - dVal4);
      double dVal9 = dVal6 + dVal3 * (dVal7 - dVal6);
      return dVal8 + dVal2 * (dVal9 - dVal8);
   }

   public static void apply(WorldComponent39.Part arg, boolean[] bls, int i, int j, int k, int l, int m, int n, int o, float f, boolean bl, int p) {
      boolean[] flagArr = new boolean[i * k];

      for (int num = 0; num < i; num++) {
         for (int num2 = 0; num2 < k; num2++) {
            if (bls[computeInt(num, l, num2, j, k)]) {
               boolean flag2 = bl ? l == j - 1 || !bls[computeInt(num, l + 1, num2, j, k)] : l == 0 || !bls[computeInt(num, l - 1, num2, j, k)];
               if (flag2) {
                  flagArr[num * k + num2] = true;
               }
            }
         }
      }

      float fVal = (p >> 16 & 0xFF) / 255.0F;
      float fVal2 = (p >> 8 & 0xFF) / 255.0F;
      float fVal3 = (p & 0xFF) / 255.0F;

      for (int num3 = 0; num3 < i; num3++) {
         for (int num4 = 0; num4 < k; num4++) {
            if (flagArr[num3 * k + num4]) {
               int num5 = 1;

               while (num4 + num5 < k && flagArr[num3 * k + num4 + num5]) {
                  num5++;
               }

               int num6;
               label82:
               for (num6 = 1; num3 + num6 < i; num6++) {
                  for (int num7 = 0; num7 < num5; num7++) {
                     if (!flagArr[(num3 + num6) * k + num4 + num7]) {
                        break label82;
                     }
                  }
               }

               for (int num8 = 0; num8 < num6; num8++) {
                  for (int num9 = 0; num9 < num5; num9++) {
                     flagArr[(num3 + num8) * k + num4 + num9] = false;
                  }
               }

               float fVal4 = m + num3 * o;
               float fVal5 = fVal4 + num6 * o;
               float fVal6 = n + num4 * o;
               float fVal7 = fVal6 + num5 * o;
               if (bl) {
                  arg.apply(fVal4, f, fVal6, fVal4, f, fVal7, fVal5, f, fVal7, fVal5, f, fVal6, fVal, fVal2, fVal3);
               } else {
                  arg.apply(fVal4, f, fVal6, fVal5, f, fVal6, fVal5, f, fVal7, fVal4, f, fVal7, fVal, fVal2, fVal3);
               }
            }
         }
      }
   }

   public static int computeInt(int i, int j, int k, int l, int m) {
      return (i * m + k) * l + j;
   }

   @KuroEvent6
   public void apply(CfgComponent11 arg) {
      if (this.check_36() && this.mc.player != null && this.mc.world != null && !this.map.isEmpty()) {
         Camera camera = GlComponent2.computeCamera(this.mc.gameRenderer);
         if (camera != null) {
            Vec3d vec = camera.getCameraPos();
            int num = this.mc.player.getBlockPos().getX() >> 4;
            int num2 = this.mc.player.getBlockPos().getZ() >> 4;
            int num3 = this.getIntAlt();
            float fVal = Math.max(32.0F, num3 * 16.0F);
            int num4 = this.ref_10.getInt();
            float fVal2 = this.ref_9.getDoubleMain().floatValue();
            ArrayList list = new ArrayList<>(this.map.values());
            list.sort(Comparator.comparingInt(argVal -> {
               int elem = ((WorldComponent39.Entry)argVal).countNextAlt() - num;
               int elem2 = ((WorldComponent39.Entry)argVal).getIntAlt() - num2;
               return elem * elem + elem2 * elem2;
            }));
            RenderComponent5 renderComponent5 = new RenderComponent5();
            net.minecraft.client.util.math.MatrixStack.Entry mapEntry = new MatrixStack().peek();
            int num5 = 0;

            for (WorldComponent39.Entry mapEntry2 : (Iterable<WorldComponent39.Entry>)list) {
               if (Math.abs(mapEntry2.countNextAlt() - num) <= num3 && Math.abs(mapEntry2.getIntAlt() - num2) <= num3 && mapEntry2.getInt() != 0) {
                  float fVal3 = (float)Math.hypot((mapEntry2.countNextAlt() - num) * 16.0, (mapEntry2.getIntAlt() - num2) * 16.0);
                  float fVal4 = Math.clamp(1.15F - fVal3 / fVal * 0.65F, 0.25F, 1.0F);
                  num5 += computeInt(mapEntry, renderComponent5, mapEntry2.amountArrayAlt(), mapEntry2.getInt(), vec, fVal2 * fVal4, num4 - num5);
                  if (num5 >= num4) {
                     break;
                  }
               }
            }

            if (num5 > 0) {
               RenderComponent9.apply(this, RenderComponent15.getRenderLayerMain(), renderComponent5);
            } else {
               RenderComponent9.apply(this);
            }
         }
      } else {
         RenderComponent9.apply(this);
      }
   }

   public static int computeInt(net.minecraft.client.util.math.MatrixStack.Entry entry, RenderComponent5 arg, float[] fs, int i, Vec3d vec3d, float f, int j) {
      int num = Math.min(i, j);
      float fVal = (float)vec3d.x;
      float fVal2 = (float)vec3d.y;
      float fVal3 = (float)vec3d.z;

      for (int num2 = 0; num2 < num; num2++) {
         int num3 = num2 * 15;
         float fVal4 = fs[num3 + 12];
         float fVal5 = fs[num3 + 13];
         float fVal6 = fs[num3 + 14];
         arg.vertex(entry, fs[num3] - fVal, fs[num3 + 1] - fVal2, fs[num3 + 2] - fVal3).color(fVal4, fVal5, fVal6, f);
         arg.vertex(entry, fs[num3 + 3] - fVal, fs[num3 + 4] - fVal2, fs[num3 + 5] - fVal3).color(fVal4, fVal5, fVal6, f);
         arg.vertex(entry, fs[num3 + 6] - fVal, fs[num3 + 7] - fVal2, fs[num3 + 8] - fVal3).color(fVal4, fVal5, fVal6, f);
         arg.vertex(entry, fs[num3 + 9] - fVal, fs[num3 + 10] - fVal2, fs[num3 + 11] - fVal3).color(fVal4, fVal5, fVal6, f);
      }

      return num;
   }

   public static int computeInt(int i) {
      if (i >= 0) {
         float fVal = Math.clamp(i / 64.0F, 0.0F, 1.0F);
         return computeInt(13131007, 16741062, fVal);
      } else if (i >= -40) {
         float fVal2 = Math.clamp(-i / 40.0F, 0.0F, 1.0F);
         return computeInt(13131007, 5155071, fVal2);
      } else {
         float fVal3 = Math.clamp((-i - 40) / 24.0F, 0.0F, 1.0F);
         return computeInt(5155071, 16752451, fVal3);
      }
   }

   public static int computeInt(int i, int j, float f) {
      int num = i >> 16 & 0xFF;
      int num2 = i >> 8 & 0xFF;
      int num3 = i & 0xFF;
      int num4 = j >> 16 & 0xFF;
      int num5 = j >> 8 & 0xFF;
      int num6 = j & 0xFF;
      return Math.round(num + (num4 - num) * f) << 16 | Math.round(num2 + (num5 - num2) * f) << 8 | Math.round(num3 + (num6 - num3) * f);
   }

   public static int computeInt(int i, float f) {
      int num = Math.clamp(Math.round((i >> 16 & 0xFF) * f), 0, 255);
      int num2 = Math.clamp(Math.round((i >> 8 & 0xFF) * f), 0, 255);
      int num3 = Math.clamp(Math.round((i & 0xFF) * f), 0, 255);
      return num << 16 | num2 << 8 | num3;
   }

   public static long computeLong(int i, int j) {
      return (long)i << 32 | j & 4294967295L;
   }

   public interface Contract {
      double at(int i, int j, int k);
   }

   public record Entry(int count, int countAlt, float[] amountArray, int countNext) {

      public int countNextAlt() {
         return this.count;
      }

      public int getIntAlt() {
         return this.countAlt;
      }

      public float[] amountArrayAlt() {
         return this.amountArray;
      }

      public int getInt() {
         return this.countNext;
      }
   }

   public static final class Part {
      public float[] amountArray;
      public int count;

      public Part(int i) {
         this.amountArray = new float[Math.max(60, i)];
      }

      public void apply(float f, float g, float h, float i, float j, float k, float l, float m, float n, float o, float p, float q, float r, float s, float t) {
         if (this.count + 15 > this.amountArray.length) {
            float[] fValArr = new float[this.amountArray.length * 2];
            System.arraycopy(this.amountArray, 0, fValArr, 0, this.count);
            this.amountArray = fValArr;
         }

         this.amountArray[this.count] = f;
         this.amountArray[this.count + 1] = g;
         this.amountArray[this.count + 2] = h;
         this.amountArray[this.count + 3] = i;
         this.amountArray[this.count + 4] = j;
         this.amountArray[this.count + 5] = k;
         this.amountArray[this.count + 6] = l;
         this.amountArray[this.count + 7] = m;
         this.amountArray[this.count + 8] = n;
         this.amountArray[this.count + 9] = o;
         this.amountArray[this.count + 10] = p;
         this.amountArray[this.count + 11] = q;
         this.amountArray[this.count + 12] = r;
         this.amountArray[this.count + 13] = s;
         this.amountArray[this.count + 14] = t;
         this.count += 15;
      }

      public int getInt() {
         return this.count / 15;
      }

      public float[] get() {
         if (this.count == 0) {
            return new float[0];
         }

         float[] fValArr2 = new float[this.count];
         System.arraycopy(this.amountArray, 0, fValArr2, 0, this.count);
         return fValArr2;
      }
   }
}
