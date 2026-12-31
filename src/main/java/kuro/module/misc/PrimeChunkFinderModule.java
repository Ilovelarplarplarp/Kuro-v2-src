package kuro.module.misc;

import java.util.BitSet;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kuro.core.cfg.CfgComponent13;
import kuro.core.cfg.CfgComponent2;
import kuro.core.cfg.CfgComponent9;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gui.GuiComponent18;
import kuro.render.gui.GuiComponent27;
import kuro.render.gui.GuiComponent30;
import kuro.ui.widget.WidgetComponent6;
import net.minecraft.block.AbstractPressurePlateBlock;
import net.minecraft.block.AbstractRedstoneGateBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.ButtonBlock;
import net.minecraft.block.CrafterBlock;
import net.minecraft.block.DaylightDetectorBlock;
import net.minecraft.block.DispenserBlock;
import net.minecraft.block.HopperBlock;
import net.minecraft.block.LeverBlock;
import net.minecraft.block.NoteBlock;
import net.minecraft.block.ObserverBlock;
import net.minecraft.block.PistonBlock;
import net.minecraft.block.PistonExtensionBlock;
import net.minecraft.block.PistonHeadBlock;
import net.minecraft.block.RedstoneBlock;
import net.minecraft.block.RedstoneLampBlock;
import net.minecraft.block.RedstoneTorchBlock;
import net.minecraft.block.RedstoneWireBlock;
import net.minecraft.block.TargetBlock;
import net.minecraft.block.TripwireHookBlock;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.BlockUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkDataS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkDeltaUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.GameJoinS2CPacket;
import net.minecraft.network.packet.s2c.play.LightData;
import net.minecraft.network.packet.s2c.play.LightUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerRespawnS2CPacket;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.world.LightType;
import net.minecraft.world.chunk.ChunkNibbleArray;
import net.minecraft.world.chunk.light.ChunkLightingView;

public class PrimeChunkFinderModule extends RegistryComponent4 {
   public final WorldComponent8 ref = new WorldComponent8("Tracers", "Draw lines to flagged chunks", true);
   public final WorldComponent8 refAlt = new WorldComponent8("Sound", "Play a sound for detected activity", true);
   public final WorldComponent8 refNext = new WorldComponent8("Chat Alert", "Report activity coordinates in chat", true);
   public static final byte[] BYTEVALARRAY = new byte[2048];
   public static final double VALUE = 63.02;
   public static final int COUNT = 1083769087;
   public static final int COUNTAlt = -4574209;
   public static final int COUNTNext = 1505375231;
   public static final int COUNTMain = -860212225;
   public final Map<Long, Map<Integer, byte[]>> map = new LinkedHashMap<>(256, 0.75F, true);
   public final Set<Long> set = new LinkedHashSet<>();
   public final Set<Long> setAlt = new LinkedHashSet<>();
   public ClientWorld clientWorld;
   public long longVal;

   public PrimeChunkFinderModule() {
      super("PrimeChunkFinder", "Flags chunks with light and redstone changes below Y 0", RegistryMode.REFAlt);
      this.apply(this.ref, this.refAlt, this.refNext);
   }

   @Override
   public void update() {
      this.updateMain();
      this.clientWorld = this.mc.world;
      if (this.clientWorld != null && this.mc.player != null) {
         this.updateNext();
      }
   }

   @Override
   public void updateAlt() {
      this.updateMain();
      this.clientWorld = null;
   }

   public void updateMain() {
      this.map.clear();
      this.set.clear();
      this.setAlt.clear();
      this.longVal = 0L;
   }

   public void updateSub() {
      if (this.clientWorld != this.mc.world) {
         this.updateMain();
         this.clientWorld = this.mc.world;
      }
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (this.check_36() && arg.checkNext()) {
         this.updateSub();
         if (this.mc.player != null && this.mc.player.getY() < 0.0) {
            this.set.add(computeLong(this.mc.player.getBlockX() >> 4, this.mc.player.getBlockZ() >> 4));
            apply(this.set, 8192);
         }
      }
   }

   @KuroEvent6
   public void apply(CfgComponent2 arg) {
      if (this.check_36() && arg.checkAlt()) {
         if (!this.mc.isOnThread()) {
            Packet packet2 = arg.getPacket();
            this.mc.execute(() -> {
               if (this.check_36()) {
                  this.apply(packet2);
               }
            });
         } else {
            this.apply(arg.getPacket());
         }
      }
   }

   public void apply(Packet<?> packet) {
      this.updateSub();
      if (packet instanceof GameJoinS2CPacket || packet instanceof PlayerRespawnS2CPacket) {
         this.updateMain();
      } else if (this.clientWorld != null && this.mc.player != null) {
         if (packet instanceof ChunkDataS2CPacket chunkDataS2CPacket) {
            this.apply(chunkDataS2CPacket.getChunkX(), chunkDataS2CPacket.getChunkZ(), chunkDataS2CPacket.getLightData(), true);
         } else if (packet instanceof LightUpdateS2CPacket lightUpdateS2CPacket) {
            this.apply(lightUpdateS2CPacket.getChunkX(), lightUpdateS2CPacket.getChunkZ(), lightUpdateS2CPacket.getData(), false);
         } else if (packet instanceof BlockUpdateS2CPacket blockUpdateS2CPacket) {
            this.apply(blockUpdateS2CPacket.getPos(), blockUpdateS2CPacket.getState());
         } else if (packet instanceof ChunkDeltaUpdateS2CPacket chunkDeltaUpdateS2CPacket) {
            chunkDeltaUpdateS2CPacket.visitUpdates(this::apply);
         }
      }
   }

   public boolean matches(long l) {
      return this.set.contains(l) || this.mc.player != null && computeLong(this.mc.player.getBlockX() >> 4, this.mc.player.getBlockZ() >> 4) == l;
   }

   public void apply(BlockPos blockPos, BlockState blockState) {
      if (blockPos.getY() < 0) {
         long longVal2 = computeLong(blockPos.getX() >> 4, blockPos.getZ() >> 4);
         if (!this.matches(longVal2) && (matches(blockState) || matches(this.clientWorld.getBlockState(blockPos)))) {
            this.apply(longVal2, "Redstone change", blockPos);
         }
      }
   }

   public static boolean matches(BlockState blockState) {
      Block block2 = blockState.getBlock();
      return block2 instanceof RedstoneWireBlock
         || block2 instanceof AbstractRedstoneGateBlock
         || block2 instanceof RedstoneTorchBlock
         || block2 instanceof RedstoneLampBlock
         || block2 instanceof ObserverBlock
         || block2 instanceof PistonBlock
         || block2 instanceof PistonHeadBlock
         || block2 instanceof PistonExtensionBlock
         || block2 instanceof DispenserBlock
         || block2 instanceof HopperBlock
         || block2 instanceof NoteBlock
         || block2 instanceof DaylightDetectorBlock
         || block2 instanceof LeverBlock
         || block2 instanceof ButtonBlock
         || block2 instanceof AbstractPressurePlateBlock
         || block2 instanceof TripwireHookBlock
         || block2 instanceof TargetBlock
         || block2 instanceof CrafterBlock
         || block2 instanceof RedstoneBlock;
   }

   public void updateNext() {
      int num = this.mc.player.getBlockX() >> 4;
      int num2 = this.mc.player.getBlockZ() >> 4;

      for (int num3 = num - 16; num3 <= num + 16; num3++) {
         for (int num4 = num2 - 16; num4 <= num2 + 16; num4++) {
            Map map2 = this.computeMap(num3, num4);
            if (map2 != null) {
               this.map.put(computeLong(num3, num4), map2);
            }
         }
      }
   }

   public Map<Integer, byte[]> computeMap(int i, int j) {
      if (!this.clientWorld.getChunkManager().isChunkLoaded(i, j)) {
         return null;
      }

      ChunkLightingView chunkLightingView = this.clientWorld.getChunkManager().getLightingProvider().get(LightType.BLOCK);
      HashMap map2 = new HashMap();

      for (int num = this.clientWorld.getBottomSectionCoord(); num < 0; num++) {
         ChunkNibbleArray chunkNibbleArray = chunkLightingView.getLightSection(ChunkSectionPos.from(i, num, j));
         map2.put(num, chunkNibbleArray == null ? BYTEVALARRAY : (byte[])chunkNibbleArray.asByteArray().clone());
      }

      return map2;
   }

   public void apply(int i, int j, LightData lightData, boolean bl) {
      long longVal2 = computeLong(i, j);
      Map map2 = bl ? null : this.map.get(longVal2);
      if (!bl && map2 == null) {
         map2 = this.computeMap(i, j);
      }

      boolean flag = !bl && map2 != null && !this.matches(longVal2);
      if (map2 == null) {
         map2 = new HashMap();

         for (int num = this.clientWorld.getBottomSectionCoord(); num < 0; num++) {
            map2.put(num, BYTEVALARRAY);
         }
      }

      BlockPos blockPos2 = null;
      int num2 = this.clientWorld.getChunkManager().getLightingProvider().getBottomY();
      BitSet bitSet = lightData.getInitedBlock();
      List list = lightData.getBlockNibbles();
      int num3 = 0;

      for (int num4 = bitSet.nextSetBit(0); num4 >= 0 && num3 < list.size(); num4 = bitSet.nextSetBit(num4 + 1)) {
         byte[] byteValArr = (byte[])list.get(num3++);
         int num5 = num2 + num4;
         if (num5 >= this.clientWorld.getBottomSectionCoord() && num5 < 0 && byteValArr.length == 2048) {
            byte[] byteValArr2 = (byte[])map2.put(num5, (byte[])byteValArr.clone());
            if (flag && byteValArr2 != null && blockPos2 == null) {
               blockPos2 = this.computeBlockPos(i, j, num5, byteValArr2, byteValArr);
            }
         }
      }

      BitSet bitSet2 = lightData.getUninitedBlock();

      for (int num6 = bitSet2.nextSetBit(0); num6 >= 0; num6 = bitSet2.nextSetBit(num6 + 1)) {
         int num7 = num2 + num6;
         if (num7 >= this.clientWorld.getBottomSectionCoord() && num7 < 0) {
            byte[] byteValArr3 = (byte[])map2.put(num7, BYTEVALARRAY);
            if (flag && byteValArr3 != null && blockPos2 == null) {
               blockPos2 = this.computeBlockPos(i, j, num7, byteValArr3, BYTEVALARRAY);
            }
         }
      }

      this.map.put(longVal2, map2);

      while (this.map.size() > 2000) {
         this.map.remove(this.map.keySet().iterator().next());
      }

      if (blockPos2 != null) {
         this.apply(longVal2, "Unnatural light", blockPos2);
      }
   }

   public BlockPos computeBlockPos(int i, int j, int k, byte[] bs, byte[] cs) {
      for (int num = 0; num < 2048; num++) {
         int num2 = (bs[num] ^ cs[num]) & 0xFF;
         if (num2 != 0) {
            for (int num3 = 0; num3 < 2; num3++) {
               if ((num2 & 15 << num3 * 4) != 0) {
                  int num4 = num * 2 + num3;
                  BlockPos blockPos2 = new BlockPos((i << 4) + (num4 & 15), (k << 4) + (num4 >> 8), (j << 4) + (num4 >> 4 & 15));
                  if (!this.matches(blockPos2)) {
                     return blockPos2;
                  }
               }
            }
         }
      }

      return null;
   }

   public boolean matches(BlockPos blockPos) {
      Mutable mutPos = new Mutable();

      for (int num = -3; num <= 3; num++) {
         for (int num2 = -3; num2 <= 3; num2++) {
            for (int num3 = -3; num3 <= 3; num3++) {
               BlockState state = this.clientWorld.getBlockState(mutPos.set(blockPos.getX() + num, blockPos.getY() + num2, blockPos.getZ() + num3));
               if (state.isOf(Blocks.AMETHYST_CLUSTER)
                  || state.isOf(Blocks.LARGE_AMETHYST_BUD)
                  || state.isOf(Blocks.MEDIUM_AMETHYST_BUD)
                  || state.isOf(Blocks.SMALL_AMETHYST_BUD)
                  || state.isOf(Blocks.BUDDING_AMETHYST)
                  || state.isOf(Blocks.AMETHYST_BLOCK)
                  || state.isOf(Blocks.REDSTONE_ORE)
                  || state.isOf(Blocks.DEEPSLATE_REDSTONE_ORE)) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   public void apply(long l, String string, BlockPos blockPos) {
      this.setAlt.remove(l);
      this.setAlt.add(l);
      apply(this.setAlt, 256);
      long longVal2 = System.currentTimeMillis();
      if (longVal2 - this.longVal >= 5000L) {
         this.longVal = longVal2;
         if (this.refAlt.getBoolean()) {
            this.mc.getSoundManager().play(PositionedSoundInstance.ui((SoundEvent)SoundEvents.BLOCK_NOTE_BLOCK_BELL.value(), 1.2F, 1.0F));
         }

         if (this.refNext.getBoolean()) {
            GuiComponent27.applyNext(
               "§5[PrimeChunk] §6"
                  + string
                  + " at §fX: "
                  + blockPos.getX()
                  + ", Y: "
                  + blockPos.getY()
                  + ", Z: "
                  + blockPos.getZ()
                  + " §7("
                  + Math.round(Math.sqrt(this.mc.player.squaredDistanceTo(blockPos.getX(), blockPos.getY(), blockPos.getZ())))
                  + "m away)"
            );
         }
      }
   }

   @KuroEvent6
   public void apply(CfgComponent13 arg) {
      if (this.check_36() && this.mc.getWindow() != null && this.mc.player != null && this.mc.world != null) {
         this.updateSub();
         if (this.clientWorld != null && !this.setAlt.isEmpty()) {
            if (!GuiComponent18.matches(this.mc)) {
               float fVal = this.mc.getWindow().getScaledWidth();
               float fVal2 = this.mc.getWindow().getScaledHeight();
               float[] fValArr = new float[8];

               try {
                  for (long longVal2 : this.setAlt) {
                     int num = (int)(longVal2 >> 32);
                     int num2 = (int)longVal2;
                     if (this.clientWorld.getChunkManager().isChunkLoaded(num, num2) && matches(num, num2, fValArr)) {
                        float fVal3 = Math.min(Math.min(fValArr[0], fValArr[2]), Math.min(fValArr[4], fValArr[6]));
                        float fVal4 = Math.max(Math.max(fValArr[0], fValArr[2]), Math.max(fValArr[4], fValArr[6]));
                        float fVal5 = Math.min(Math.min(fValArr[1], fValArr[3]), Math.min(fValArr[5], fValArr[7]));
                        float fVal6 = Math.max(Math.max(fValArr[1], fValArr[3]), Math.max(fValArr[5], fValArr[7]));
                        if (!(fVal4 < 0.0F) && !(fVal6 < 0.0F) && !(fVal3 > fVal) && !(fVal5 > fVal2)) {
                           WidgetComponent6.apply(fValArr, 1083769087);
                           apply(fValArr, 0, 1, this.setAlt.contains(computeLong(num - 1, num2)) ? 1505375231 : -4574209);
                           apply(fValArr, 1, 2, this.setAlt.contains(computeLong(num, num2 + 1)) ? 1505375231 : -4574209);
                           apply(fValArr, 2, 3, this.setAlt.contains(computeLong(num + 1, num2)) ? 1505375231 : -4574209);
                           apply(fValArr, 3, 0, this.setAlt.contains(computeLong(num, num2 - 1)) ? 1505375231 : -4574209);
                           if (this.ref.getBoolean()) {
                              float[] fValArr2 = GuiComponent30.compute(num * 16.0 + 8.0, 63.02, num2 * 16.0 + 8.0);
                              if (fValArr2 != null) {
                                 WidgetComponent6.applyExtra(fVal * 0.5F, fVal2 * 0.5F, fValArr2[0], fValArr2[1], 1.5F, -860212225);
                              }
                           }
                        }
                     }
                  }
               } catch (Throwable err) {
               }
            }
         }
      }
   }

   public static boolean matches(int i, int j, float[] fs) {
      double dVal = i * 16.0;
      double dVal2 = j * 16.0;
      double dVal3 = dVal + 16.0;
      double dVal4 = dVal2 + 16.0;
      float[] fValArr = GuiComponent30.compute(dVal, 63.02, dVal2);
      if (fValArr == null) {
         return false;
      }

      float[] fValArr2 = GuiComponent30.compute(dVal, 63.02, dVal4);
      if (fValArr2 == null) {
         return false;
      }

      float[] fValArr3 = GuiComponent30.compute(dVal3, 63.02, dVal4);
      if (fValArr3 == null) {
         return false;
      }

      float[] fValArr4 = GuiComponent30.compute(dVal3, 63.02, dVal2);
      if (fValArr4 == null) {
         return false;
      }

      fs[0] = fValArr[0];
      fs[1] = fValArr[1];
      fs[2] = fValArr2[0];
      fs[3] = fValArr2[1];
      fs[4] = fValArr3[0];
      fs[5] = fValArr3[1];
      fs[6] = fValArr4[0];
      fs[7] = fValArr4[1];
      return true;
   }

   public static void apply(float[] fs, int i, int j, int k) {
      WidgetComponent6.applyExtra(fs[i * 2], fs[i * 2 + 1], fs[j * 2], fs[j * 2 + 1], 1.5F, k);
   }

   public static long computeLong(int i, int j) {
      return (long)i << 32 | j & 4294967295L;
   }

   public static void apply(Set<Long> set, int i) {
      while (set.size() > i) {
         set.remove(set.iterator().next());
      }
   }
}
