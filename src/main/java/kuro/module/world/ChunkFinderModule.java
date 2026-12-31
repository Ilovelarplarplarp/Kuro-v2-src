package kuro.module.world;

import java.lang.reflect.Method;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kuro.core.cfg.CfgComponent11;
import kuro.core.cfg.CfgComponent13;
import kuro.core.cfg.CfgComponent2;
import kuro.core.cfg.CfgComponent9;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.module.render.RenderComponent;
import kuro.module.render.RenderComponent5;
import kuro.module.render.RenderComponent9;
import kuro.render.gl.GlComponent2;
import kuro.render.gui.GuiComponent27;
import kuro.ui.notify.NotifyComponent;
import kuro.ui.screen.ScreenComponent9;
import net.minecraft.block.BeehiveBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BeehiveBlockEntity;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.network.packet.s2c.play.PlaySoundS2CPacket;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.world.chunk.ChunkStatus;
import net.minecraft.world.chunk.WorldChunk;

public class ChunkFinderModule extends RegistryComponent4 {
   public static final int COUNT = 200;
   public static final int COUNTAlt = 8;
   public final kuro.core.world.WorldComponent10 ref = new kuro.core.world.WorldComponent10("Scan Radius", "Scan radius in chunks", 8.0, 2.0, 16.0, 1.0);
   public final kuro.core.world.WorldComponent10 refAlt = new kuro.core.world.WorldComponent10(
      "Merge Radius", "Flagged chunks within this many chunks merge into one marker", 4.0, 1.0, 8.0, 1.0
   );
   public final kuro.core.world.WorldComponent10 refNext = new kuro.core.world.WorldComponent10(
      "Marker Y", "Height of the chunk marker quad", 55.0, -64.0, 319.0, 1.0
   );
   public final kuro.core.world.WorldComponent6 refMain = new kuro.core.world.WorldComponent6("Color", "Marker color", -12392193);
   public final kuro.core.world.WorldComponent8 refSub = new kuro.core.world.WorldComponent8("Notify", "Popup when a new chunk is flagged", true);
   public final kuro.core.world.WorldComponent12 refExtra = new kuro.core.world.WorldComponent12(
      "Style", "Modern: rounded glass outlines with an info card on the chunk you aim at. Classic: flat quads", "Modern", List.of("Modern", "Classic")
   );
   public final kuro.core.world.WorldComponent8 refCore = new kuro.core.world.WorldComponent8("Tracers", "Lines from the crosshair to each flagged area", true);
   public final kuro.core.world.WorldComponent8 refAux = new kuro.core.world.WorldComponent8(
      "Kelp Farms", "Flag chunks with tall sea-level kelp columns (player farms)", true
   );
   public final kuro.core.world.WorldComponent8 ref_8 = new kuro.core.world.WorldComponent8(
      "Vine Columns", "Flag chunks with 30+ long hanging vine columns (player placed)", true
   );
   public final kuro.core.world.WorldComponent8 ref_9 = new kuro.core.world.WorldComponent8(
      "Bamboo Columns", "Flag chunks with 15+ tall bamboo columns (player farms)", true
   );
   public final kuro.core.world.WorldComponent8 ref_10 = new kuro.core.world.WorldComponent8(
      "Geode Anomalies", "Flag chunks with amethyst clusters or mined-geode light halos (base indicator)", true
   );
   public final kuro.core.world.WorldComponent10 ref_11 = new kuro.core.world.WorldComponent10(
      "Geode Sensitivity", "Hits needed to flag a geode anomaly (higher = stricter)", 4.0, 1.0, 20.0, 1.0
   );
   public final kuro.core.world.WorldComponent8 ref_12 = new kuro.core.world.WorldComponent8(
      "Sound Activity", "Mark repeated underground machine/container sounds (not confirmed bases)", true
   );
   public final kuro.core.world.WorldComponent10 ref_13 = new kuro.core.world.WorldComponent10(
      "Sound Hits", "Distinct active seconds needed within the activity window", 4.0, 2.0, 20.0, 1.0
   );
   public final kuro.core.world.WorldComponent10 ref_14 = new kuro.core.world.WorldComponent10(
      "Sound Window", "Seconds before sound observations expire", 60.0, 10.0, 300.0, 10.0
   );
   public final kuro.core.world.WorldComponent10 ref_15 = new kuro.core.world.WorldComponent10(
      "Sound Max Y", "Highest sound source counted as underground activity", 40.0, -64.0, 128.0, 1.0
   );
   public final WorldComponent10 ref_16 = new WorldComponent10();
   public final ArrayDeque<ChunkFinderModule.Entry> arrayDeque = new ArrayDeque<>();
   public ClientWorld clientWorld;
   public final Set<Long> set = ConcurrentHashMap.newKeySet();
   public final Map<Long, String> map = new ConcurrentHashMap<>();
   public final Map<Long, Integer> mapAlt = new ConcurrentHashMap<>();
   public volatile Set<Long> setAlt = Set.of();
   public volatile Map<Long, String[]> mapNext = Map.of();
   public int count = 0;
   public int countAlt = 0;
   public int countNext = -1;
   public boolean flag = false;
   public long longVal = 0L;
   public static final MinecraftClient MC = MinecraftClient.getInstance();
   public static volatile Method method = null;
   public static volatile Method methodAlt = null;
   public static volatile boolean flagAlt = false;

   public ChunkFinderModule() {
      super("ChunkFinder", "Finds block patterns and repeated underground sound activity", RegistryMode.REFAlt);
      this.refAlt.computeAlt(double_ -> {
         this.flag = true;
         this.countNext = -1;
      });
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
         this.ref_15
      );
   }

   @Override
   public void update() {
      this.updateSub();
   }

   @Override
   public void updateAlt() {
      this.updateSub();
   }

   public void updateSub() {
      this.ref_16.update();
      synchronized (this.arrayDeque) {
         this.arrayDeque.clear();
      }

      this.countAlt = 0;
      this.longVal = 0L;
      this.set.clear();
      this.map.clear();
      this.mapAlt.clear();
      this.setAlt = Set.of();
      this.count = 0;
      this.flag = false;
   }

   @KuroEvent6
   public void apply(CfgComponent2 arg) {
      if (this.check_36()
         && arg.checkAlt()
         && !arg.checkSub()
         && this.ref_12.getBoolean()
         && MC.world != null
         && arg.getPacket() instanceof PlaySoundS2CPacket playSoundS2CPacket) {
         if (Double.isFinite(playSoundS2CPacket.getX()) && Double.isFinite(playSoundS2CPacket.getY()) && Double.isFinite(playSoundS2CPacket.getZ()) && !(playSoundS2CPacket.getY() > this.ref_15.getDoubleMain())) {
            String str = ((SoundEvent)playSoundS2CPacket.getSound().value()).id().toString();
            if (WorldComponent10.matches(str)) {
               synchronized (this.arrayDeque) {
                  if (this.arrayDeque.size() < 256) {
                     this.arrayDeque
                        .addLast(
                           new ChunkFinderModule.Entry(
                              MC.world, (int)Math.floor(playSoundS2CPacket.getX()) >> 4, (int)Math.floor(playSoundS2CPacket.getZ()) >> 4, System.nanoTime() / 1000000000L
                           )
                        );
                  }
               }
            }
         }
      }
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (arg.checkNext() && this.check_36()) {
         if (this.clientWorld != MC.world) {
            this.updateSub();
            this.clientWorld = MC.world;
         }

         if (MC.player != null && MC.world != null) {
            try {
               this.updateNext();
            } catch (Throwable err) {
               GuiComponent27.applyAlt("ChunkFinder scan: " + err);
               this.flag = true;
            }
         }
      }
   }

   public void updateNext() {
      ClientWorld world2 = MC.world;
      this.countAlt++;
      long longVal2 = System.nanoTime() / 1000000000L;
      synchronized (this.arrayDeque) {
         while (!this.arrayDeque.isEmpty()) {
            ChunkFinderModule.Entry mapEntry = this.arrayDeque.removeFirst();
            if (this.ref_12.getBoolean() && mapEntry.clientWorld == world2) {
               this.ref_16.apply(computeLong(mapEntry.count, mapEntry.countAlt), mapEntry.longVal);
            }
         }
      }

      this.ref_16.apply(longVal2, this.ref_14.getDoubleMain().intValue());
      if (!this.ref_12.getBoolean()) {
         this.ref_16.update();
      }

      int num = (int)this.ref.getDoubleMain().doubleValue();
      int num2 = num * 2 + 1;
      int num3 = num2 * num2;
      int num4 = MC.player.getChunkPos().x;
      int num5 = MC.player.getChunkPos().z;
      if (this.countAlt % 100 == 0) {
         int num6 = this.set.size();
         this.set.removeIf(long_ -> {
            int num7 = Math.abs(computeInt(long_) - num4);
            int elem = Math.abs(computeIntAlt(long_) - num5);
            return num7 > num || elem > num;
         });
         this.map.keySet().retainAll(this.set);
         if (num6 != this.set.size()) {
            this.flag = true;
         }

         this.mapAlt.entrySet().removeIf(entry -> {
            int num7 = Math.abs(computeInt(entry.getKey()) - num4);
            int elem = Math.abs(computeIntAlt(entry.getKey()) - num5);
            return num7 > num || elem > num;
         });
      }

      int num8 = 0;
      int num9 = 1;

      while (num8 < 8) {
         int num10 = this.count;
         this.count = (this.count + 1) % num3;
         int num11 = num10 % num2 - num;
         int num12 = num10 / num2 - num;
         int num13 = num4 + num11;
         int num14 = num5 + num12;
         long longVal3 = computeLong(num13, num14);
         num8++;
         WorldChunk worldChunk2 = world2.getChunkManager().getChunk(num13, num14, ChunkStatus.FULL, false);
         if (worldChunk2 != null) {
            int num15 = this.mapAlt.computeIfAbsent(longVal3, long_ -> this.countAlt);
            boolean flag2 = this.ref_16.computeInt(longVal3) >= this.ref_13.getDoubleMain().intValue();
            if (this.countAlt - num15 >= 200 || flag2) {
               boolean flag3 = this.matches(worldChunk2);
               boolean flag4 = false;
               String str = null;
               if (num9 > 0 && (this.refAux.getBoolean() || this.ref_8.getBoolean() || this.ref_9.getBoolean() || this.ref_10.getBoolean())) {
                  num9--;
                  flag4 = true;
                  str = this.formatText(worldChunk2, num13, num14);
               }

               if (!flag3 && str == null && !flag2) {
                  if ((flag4 || "Hives".equals(this.map.get(longVal3)) || "Sound activity (unconfirmed)".equals(this.map.get(longVal3))) && this.set.remove(longVal3)) {
                     this.map.remove(longVal3);
                     this.flag = true;
                  }
               } else {
                  String str2 = flag3 ? "Hives" : (str != null ? str : "Sound activity (unconfirmed)");
                  String str3 = this.map.put(longVal3, str2);
                  boolean flag5 = this.set.add(longVal3);
                  if (flag5) {
                     ScreenComponent9.apply(num13, num14);
                  }

                  if (flag5 || !str2.equals(str3)) {
                     this.flag = true;
                     this.apply(num13, num14, str2);
                  }
               }
            }
         }
      }

      if (this.flag) {
         this.updateMain();
         this.flag = false;
      }
   }

   public boolean matches(WorldChunk worldChunk) {
      for (Map.Entry mapEntry : worldChunk.getBlockEntities().entrySet()) {
         if (mapEntry.getValue() instanceof BeehiveBlockEntity) {
            BlockState state = worldChunk.getBlockState((BlockPos)mapEntry.getKey());
            if (state.contains(BeehiveBlock.HONEY_LEVEL) && (Integer)state.get(BeehiveBlock.HONEY_LEVEL) == 5) {
               return true;
            }
         }
      }

      return false;
   }

   public String formatText(WorldChunk worldChunk, int i, int j) {
      try {
         if (this.refAux.getBoolean() && this.matchesAlt(worldChunk, i, j)) {
            return "Kelp farm";
         }

         if (this.ref_8.getBoolean() && this.matchesNext(worldChunk, i, j)) {
            return "Vines";
         }

         if (this.ref_9.getBoolean() && this.matchesMain(worldChunk, i, j)) {
            return "Bamboo";
         }

         if (this.ref_10.getBoolean() && this.matches(worldChunk, i, j)) {
            return "Geode";
         }
      } catch (Throwable err) {
      }

      return null;
   }

   public boolean matchesAlt(WorldChunk worldChunk, int i, int j) {
      Mutable mutPos = new Mutable();
      int num = i << 4;
      int num2 = j << 4;
      int num3 = 0;
      int num4 = 0;

      for (int num5 = 0; num5 < 16; num5++) {
         for (int num6 = 0; num6 < 16; num6++) {
            int num7 = Integer.MAX_VALUE;
            int num8 = Integer.MIN_VALUE;

            for (int num9 = 30; num9 <= 63; num9++) {
               BlockState state = worldChunk.getBlockState(mutPos.set(num + num5, num9, num2 + num6));
               if (state.isOf(Blocks.KELP) || state.isOf(Blocks.KELP_PLANT)) {
                  if (num9 < num7) {
                     num7 = num9;
                  }

                  if (num9 > num8) {
                     num8 = num9;
                  }
               }
            }

            if (num8 - num7 + 1 >= 8) {
               num3++;
               if (num8 == 62) {
                  num4++;
               }

               if (num3 >= 10 && num4 >= 6) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   public boolean matchesNext(WorldChunk worldChunk, int i, int j) {
      Mutable mutPos = new Mutable();
      int num = i << 4;
      int num2 = j << 4;

      for (int num3 = 0; num3 < 16; num3++) {
         for (int num4 = 0; num4 < 16; num4++) {
            int num5 = 0;

            for (int num6 = 60; num6 <= 110; num6++) {
               if (worldChunk.getBlockState(mutPos.set(num + num3, num6, num2 + num4)).isOf(Blocks.VINE)) {
                  if (++num5 >= 30) {
                     return true;
                  }
               } else {
                  num5 = 0;
               }
            }
         }
      }

      return false;
   }

   public boolean matchesMain(WorldChunk worldChunk, int i, int j) {
      Mutable mutPos = new Mutable();
      int num = i << 4;
      int num2 = j << 4;

      for (int num3 = 0; num3 < 16; num3++) {
         for (int num4 = 0; num4 < 16; num4++) {
            int num5 = 0;

            for (int num6 = 60; num6 <= 110; num6++) {
               BlockState state = worldChunk.getBlockState(mutPos.set(num + num3, num6, num2 + num4));
               if (!state.isOf(Blocks.BAMBOO) && !state.isOf(Blocks.BAMBOO_SAPLING)) {
                  num5 = 0;
               } else if (++num5 >= 15) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   public boolean matches(WorldChunk worldChunk, int i, int j) {
      if (MC.world == null) {
         return false;
      }

      Mutable mutPos = new Mutable();
      int num = i << 4;
      int num2 = j << 4;
      int num3 = Math.max(6, Math.round(this.ref_11.getDoubleMain().floatValue()) * 3);
      int num4 = 0;
      ArrayList list = null;

      for (int num5 = 0; num5 < 16; num5++) {
         for (int num6 = 0; num6 < 16; num6++) {
            for (int num7 = -58; num7 <= 30; num7++) {
               BlockState state = worldChunk.getBlockState(mutPos.set(num + num5, num7, num2 + num6));
               if (state.isOf(Blocks.MAGMA_BLOCK) || state.isOf(Blocks.CRYING_OBSIDIAN)) {
                  return false;
               }

               if (state.isOf(Blocks.AMETHYST_BLOCK) || state.isOf(Blocks.BUDDING_AMETHYST)) {
                  if (++num4 >= 5) {
                     return true;
                  }
               } else if (state.isOf(Blocks.AMETHYST_CLUSTER)) {
                  num4++;
                  if (list == null) {
                     list = new ArrayList();
                  }

                  if (list.size() < 64) {
                     list.add(new BlockPos(num + num5, num7, num2 + num6));
                  }

                  if (num4 >= 5) {
                     return true;
                  }
               }
            }
         }
      }

      if (list != null && !list.isEmpty()) {
         int num8 = 0;

         for (BlockPos blockPos2 : (Iterable<BlockPos>)list) {
            for (Direction dir : Direction.values()) {
               BlockPos blockPos3 = blockPos2.offset(dir);
               BlockState state2 = MC.world.getBlockState(blockPos3);
               if (state2.isAir() && computeInt(blockPos3) == 0) {
                  boolean flag2 = false;

                  for (Direction dir2 : Direction.values()) {
                     BlockPos blockPos4 = blockPos3.offset(dir2);
                     if (!blockPos4.equals(blockPos2)) {
                        BlockState state3 = MC.world.getBlockState(blockPos4);
                        if (state3.isAir() && !state3.isOf(Blocks.AMETHYST_CLUSTER) && computeInt(blockPos4) == 4) {
                           flag2 = true;
                           break;
                        }
                     }
                  }

                  if (flag2) {
                     if (++num8 >= num3) {
                        return true;
                     }
                  }
               }
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public static int computeInt(BlockPos blockPos) {
      try {
         if (MC.world == null) {
            return -1;
         }

         if (!flagAlt) {
            flagAlt = true;

            try {
               method = MC.world.getClass().getMethod("getLightEngine");
               methodAlt = Class.forName("net.minecraft.world.level.lighting.LevelLightEngine").getMethod("getRawBrightness", BlockPos.class, int.class);
            } catch (Throwable err) {
            }
         }

         if (method == null || methodAlt == null) {
            return -1;
         }

         Object obj = method.invoke(MC.world);
         if (obj == null) {
            return -1;
         }

         if (methodAlt.invoke(obj, blockPos, 0) instanceof Integer numObj) {
            return numObj;
         }
      } catch (Throwable err2) {
      }

      return -1;
   }

   public void updateMain() {
      int num = this.refAlt.getDoubleMain().intValue();
      if (num != this.countNext) {
         this.countNext = num;
      }

      HashSet set2 = new HashSet();
      HashMap map2 = new HashMap();
      HashSet set3 = new HashSet();

      for (long longVal2 : this.set) {
         if (set3.add(longVal2)) {
            ArrayDeque arrayDeque2 = new ArrayDeque();
            arrayDeque2.add(longVal2);
            long longVal3 = computeInt(longVal2);
            long longVal4 = computeIntAlt(longVal2);
            int num2 = 1;
            LinkedHashSet set4 = new LinkedHashSet();

            while (!arrayDeque2.isEmpty()) {
               long longVal5 = (Long)arrayDeque2.poll();
               String str = this.map.get(longVal5);
               if (str != null) {
                  set4.add(str);
               }

               int num3 = computeInt(longVal5);
               int num4 = computeIntAlt(longVal5);

               for (int num5 = -num; num5 <= num; num5++) {
                  for (int num6 = -num; num6 <= num; num6++) {
                     if (num5 != 0 || num6 != 0) {
                        long longVal6 = computeLong(num3 + num5, num4 + num6);
                        if (this.set.contains(longVal6) && set3.add(longVal6)) {
                           arrayDeque2.add(longVal6);
                           longVal3 += num3 + num5;
                           longVal4 += num4 + num6;
                           num2++;
                        }
                     }
                  }
               }
            }

            long longVal7 = computeLong((int)Math.round((double)longVal3 / num2), (int)Math.round((double)longVal4 / num2));
            set2.add(longVal7);
            map2.put(longVal7, new String[]{String.valueOf(num2), String.join(", ", set4)});
         }
      }

      this.mapNext = Map.copyOf(map2);
      this.setAlt = Set.copyOf(set2);
   }

   public void apply(int i, int j, String string) {
      if (this.refSub.getBoolean()) {
         long longVal2 = System.currentTimeMillis();
         if (longVal2 - this.longVal >= 8000L) {
            this.longVal = longVal2;
            String str = string + " chunk at X " + (i * 16 + 8) + " Z " + (j * 16 + 8);
            NotifyComponent.apply("ChunkFinder", str, NotifyComponent.Mode.BT, 6000L);
            GuiComponent27.applyNext("§e[ChunkFinder] §f" + str);
         }
      }
   }

   @KuroEvent6
   public void apply(CfgComponent11 arg) {
      Set set2 = this.setAlt;
      if (!set2.isEmpty() && MC.world != null && MC.player != null) {
         if (this.refExtra.matches("Modern")) {
            RenderComponent9.apply(this);
         } else {
            try {
               Vec3d vec = GlComponent2.computeCamera(MC.gameRenderer).getCameraPos();
               net.minecraft.client.util.math.MatrixStack.Entry mapEntry = new net.minecraft.client.util.math.MatrixStack.Entry();
               RenderLayer renderLayer = WorldComponent15.getRenderLayer();
               RenderLayer renderLayer2 = WorldComponent15.getRenderLayerAlt();
               RenderComponent5 renderComponent5 = new RenderComponent5();
               RenderComponent5 renderComponent52 = new RenderComponent5();
               int num = this.refNext.getDoubleMain().intValue();
               double dVal = Math.pow(this.ref.getDoubleMain() * 16.0 + 32.0, 2.0);
               float fVal = this.refMain.getInt() / 255.0F;
               float fVal2 = this.refMain.getIntAlt() / 255.0F;
               float fVal3 = this.refMain.getIntMain() / 255.0F;
               int num2 = 0;

               for (long longVal2 : (Iterable<Long>)set2) {
                  int num3 = computeInt(longVal2);
                  int num4 = computeIntAlt(longVal2);
                  double dVal2 = num3 * 16 + 8;
                  double dVal3 = num4 * 16 + 8;
                  double dVal4 = dVal2 - MC.player.getX();
                  double dVal5 = dVal3 - MC.player.getZ();
                  if (!(dVal4 * dVal4 + dVal5 * dVal5 > dVal)) {
                     float fVal4 = (float)(num3 * 16 - vec.x);
                     float fVal5 = (float)(num4 * 16 - vec.z);
                     float fVal6 = fVal4 + 16.0F;
                     float fVal7 = fVal5 + 16.0F;
                     float fVal8 = (float)(num - vec.y);
                     renderComponent5.vertex(mapEntry, fVal4, fVal8, fVal5).color(fVal, fVal2, fVal3, 0.75F);
                     renderComponent5.vertex(mapEntry, fVal4, fVal8, fVal7).color(fVal, fVal2, fVal3, 0.75F);
                     renderComponent5.vertex(mapEntry, fVal6, fVal8, fVal7).color(fVal, fVal2, fVal3, 0.75F);
                     renderComponent5.vertex(mapEntry, fVal6, fVal8, fVal5).color(fVal, fVal2, fVal3, 0.75F);
                     this.apply(mapEntry, renderComponent52, fVal4, fVal8, fVal5, fVal4, fVal8, fVal7, fVal, fVal2, fVal3, 1.0F);
                     this.apply(mapEntry, renderComponent52, fVal4, fVal8, fVal7, fVal6, fVal8, fVal7, fVal, fVal2, fVal3, 1.0F);
                     this.apply(mapEntry, renderComponent52, fVal6, fVal8, fVal7, fVal6, fVal8, fVal5, fVal, fVal2, fVal3, 1.0F);
                     this.apply(mapEntry, renderComponent52, fVal6, fVal8, fVal5, fVal4, fVal8, fVal5, fVal, fVal2, fVal3, 1.0F);
                     num2++;
                  }
               }

               if (num2 > 0) {
                  RenderComponent9.apply(this, renderLayer, renderComponent5);
                  RenderComponent9.apply(this, renderLayer2, renderComponent52);
               }
            } catch (Throwable err) {
               GuiComponent27.applyAlt("ChunkFinder render: " + err);
            }
         }
      }
   }

   @KuroEvent6
   public void apply(CfgComponent13 arg) {
      Set set2 = this.setAlt;
      if (this.check_36() && this.refExtra.matches("Modern") && !set2.isEmpty() && MC.world != null && MC.player != null) {
         int num = this.refMain.getInteger() | 0xFF000000;
         int num2 = this.refNext.getDoubleMain().intValue();
         double dVal = Math.pow(this.ref.getDoubleMain() * 16.0 + 32.0, 2.0);
         Map map2 = this.mapNext;
         RenderComponent.Part part = new RenderComponent.Part(24.0F);
         int num3 = 0;

         for (long longVal2 : (Iterable<Long>)set2) {
            int num4 = computeInt(longVal2);
            int num5 = computeIntAlt(longVal2);
            double dVal2 = num4 * 16 + 8 - MC.player.getX();
            double dVal3 = num5 * 16 + 8 - MC.player.getZ();
            if (!(dVal2 * dVal2 + dVal3 * dVal3 > dVal)) {
               num3++;
               float[] fValArr = RenderComponent.compute(new Box(num4 * 16, num2, num5 * 16, num4 * 16 + 16, num2 + 1, num5 * 16 + 16), num, 1.0F);
               if (this.refCore.getBoolean()) {
                  RenderComponent.apply(num4 * 16 + 8, num2 + 0.5, num5 * 16 + 8, num);
               }

               String[] strArr = (String[])map2.get(longVal2);
               int num6 = (int)Math.round(Math.sqrt(dVal2 * dVal2 + dVal3 * dVal3));
               String str = strArr != null && !"1".equals(strArr[0]) ? strArr[0] + " chunks" : "1 chunk";
               part.apply(
                  fValArr,
                  num,
                  "Area #" + num3 + " · " + str,
                  (strArr != null && !strArr[1].isEmpty() ? strArr[1] : "Flagged") + " · " + num6 + "m (" + num6 / 16 + " chunks)",
                  "X " + (num4 * 16 + 8) + "  Z " + (num5 * 16 + 8)
               );
            }
         }

         part.update();
      }
   }

   public void apply(
      net.minecraft.client.util.math.MatrixStack.Entry entry,
      VertexConsumer vertexConsumer,
      float f,
      float g,
      float h,
      float i,
      float j,
      float k,
      float l,
      float m,
      float n,
      float o
   ) {
      vertexConsumer.vertex(entry, f, g, h).color(l, m, n, o).normal(0.0F, 1.0F, 0.0F).lineWidth(2.0F);
      vertexConsumer.vertex(entry, i, j, k).color(l, m, n, o).normal(0.0F, 1.0F, 0.0F).lineWidth(2.0F);
   }

   public static long computeLong(int i, int j) {
      return (long)i << 32 | j & 4294967295L;
   }

   public static int computeInt(long l) {
      return (int)(l >> 32);
   }

   public static int computeIntAlt(long l) {
      return (int)l;
   }

   public record Entry(ClientWorld clientWorld, int count, int countAlt, long longVal) {

      public ClientWorld clientWorldAlt() {
         return this.clientWorld;
      }

      public int countAltAlt() {
         return this.count;
      }

      public int getInt() {
         return this.countAlt;
      }

      public long longValAlt() {
         return this.longVal;
      }
   }
}
