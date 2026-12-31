package kuro.module.world;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.function.Predicate;
import kuro.core.cfg.CfgComponent9;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import net.minecraft.block.BedBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.ChunkStatus;
import net.minecraft.world.chunk.WorldChunk;

public class WorldComponent34 extends RegistryComponent4 {
   public final kuro.core.world.WorldComponent8 ref = new kuro.core.world.WorldComponent8("Diamond", "Diamond ore", true);
   public final kuro.core.world.WorldComponent8 refAlt = new kuro.core.world.WorldComponent8("Ancient Debris", "Ancient debris and netherite blocks", true);
   public final kuro.core.world.WorldComponent8 refNext = new kuro.core.world.WorldComponent8("Emerald", "Emerald ore", true);
   public final kuro.core.world.WorldComponent8 refMain = new kuro.core.world.WorldComponent8("Spawner", "Mob spawners", true);
   public final kuro.core.world.WorldComponent8 refSub = new kuro.core.world.WorldComponent8("Portal", "Nether and end portals", false);
   public final kuro.core.world.WorldComponent8 refExtra = new kuro.core.world.WorldComponent8("Beds", "All bed blocks", false);
   public final kuro.core.world.WorldComponent8 refCore = new kuro.core.world.WorldComponent8("Anchor", "Respawn anchors", false);
   public final kuro.core.world.WorldComponent5 refAux = new kuro.core.world.WorldComponent5("Custom", "Extra block ids separated by commas", "");
   public final kuro.core.world.WorldComponent8 ref_8 = new kuro.core.world.WorldComponent8("Coal", "Coal ore", false);
   public final kuro.core.world.WorldComponent8 ref_9 = new kuro.core.world.WorldComponent8("Iron", "Iron ore", false);
   public final kuro.core.world.WorldComponent8 ref_10 = new kuro.core.world.WorldComponent8("Copper", "Copper ore", false);
   public final kuro.core.world.WorldComponent8 ref_11 = new kuro.core.world.WorldComponent8("Gold", "Gold ore", false);
   public final kuro.core.world.WorldComponent8 ref_12 = new kuro.core.world.WorldComponent8("Redstone", "Redstone ore", false);
   public final kuro.core.world.WorldComponent8 ref_13 = new kuro.core.world.WorldComponent8("Lapis", "Lapis ore", false);
   public final kuro.core.world.WorldComponent8 ref_14 = new kuro.core.world.WorldComponent8("Nether Gold", "Nether gold ore", false);
   public final kuro.core.world.WorldComponent8 ref_15 = new kuro.core.world.WorldComponent8("Quartz", "Nether quartz ore", false);
   public final kuro.core.world.WorldComponent8 ref_16 = new kuro.core.world.WorldComponent8("Gilded Blackstone", "Gilded blackstone", false);
   public final kuro.core.world.WorldComponent8 ref_17 = new kuro.core.world.WorldComponent8("Raw Ore Blocks", "Raw iron, copper and gold blocks", false);
   public final kuro.core.world.WorldComponent8 ref_18 = new kuro.core.world.WorldComponent8("Chests", "Chests, trapped chests and ender chests", false);
   public final kuro.core.world.WorldComponent8 ref_19 = new kuro.core.world.WorldComponent8("Shulkers", "Shulker boxes", false);
   public final kuro.core.world.WorldComponent8 ref_20 = new kuro.core.world.WorldComponent8("TNT", "TNT blocks", false);
   public final kuro.core.world.WorldComponent10 ref_21 = new kuro.core.world.WorldComponent10("Range", "Scan radius in blocks", 48.0, 16.0, 128.0, 8.0);
   public final kuro.core.world.WorldComponent8 ref_22 = new kuro.core.world.WorldComponent8("Fill", "Tinted faces inside the box", true);
   public final kuro.core.world.WorldComponent8 ref_23 = new kuro.core.world.WorldComponent8("Outline", "Draw box edges", true);
   public final kuro.core.world.WorldComponent10 ref_24 = new kuro.core.world.WorldComponent10("Fill Opacity", "Opacity of the fill", 0.18, 0.05, 0.6, 0.01);
   public final kuro.core.world.WorldComponent10 ref_25 = new kuro.core.world.WorldComponent10("Line Width", "Box edge thickness", 1.0, 0.25, 3.0, 0.25);
   public final kuro.core.world.WorldComponent8 ref_26 = new kuro.core.world.WorldComponent8("Tracers", "Lines to found blocks", false);
   public final kuro.core.world.WorldComponent10 ref_27 = new kuro.core.world.WorldComponent10(
      "Max Y", "Highest scanned Y (320 = no limit)", 320.0, -64.0, 320.0, 16.0
   );
   public final kuro.core.world.WorldComponent6 ref_28 = new kuro.core.world.WorldComponent6("Color", "Override the block colors", -53200);
   public final kuro.core.world.WorldComponent8 ref_29 = new kuro.core.world.WorldComponent8("Custom Color", "Use one color for all blocks", false);
   public static final int COUNT = 400;
   public static final int COUNTAlt = 8;
   public static final Comparator<WorldComponent34.Entry3> COMPARATOR = Comparator.comparingDouble(WorldComponent34.Entry3::valueAlt);
   public volatile WorldComponent34.Entry4 ref_30;
   public ClientWorld clientWorld;
   public Vec3d vec3d;
   public Map<Block, Integer> map = Map.of();
   public List<WorldComponent34.Entry2> list = List.of();
   public final PriorityQueue<WorldComponent34.Entry3> priorityQueue = new PriorityQueue<>(COMPARATOR.reversed());
   public int count;
   public int countAlt;
   public boolean flag;

   public WorldComponent34() {
      super("BlockESP", "Highlights selected blocks through walls", RegistryMode.REFMain);
      kuro.core.world.WorldComponent8[] worldComponent8Arr = new kuro.core.world.WorldComponent8[]{
         this.ref,
         this.refAlt,
         this.refNext,
         this.refMain,
         this.refSub,
         this.refExtra,
         this.refCore,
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
      };
      this.apply(worldComponent8Arr);
      this.apply(this.refAux, this.ref_21, this.ref_27, this.ref_22, this.ref_23, this.ref_24, this.ref_25, this.ref_26, this.ref_29, this.ref_28);

      for (kuro.core.world.WorldComponent8 worldComponent8 : worldComponent8Arr) {
         worldComponent8.computeAlt(boolean_ -> this.flag = true);
      }

      this.refAux.compute(string -> this.flag = true);
      this.ref_21.computeAlt(double_ -> this.flag = true);
      this.ref_27.computeAlt(double_ -> this.flag = true);
      this.ref_28.computeAlt(integer -> this.flag = true);
      this.ref_29.computeAlt(boolean_ -> this.flag = true);
      this.ref_28.compute(this.ref_29::getBoolean);
      this.ref_24.compute(this.ref_22::getBoolean);
      this.ref_25.compute(this.ref_23::getBoolean);
   }

   public List<WorldComponent34.Entry> getList() {
      WorldComponent34.Entry4 entry4 = this.ref_30;
      return entry4 != null && entry4.clientWorldAlt() == this.mc.world ? entry4.listAlt() : List.of();
   }

   @Override
   public void update() {
      this.flag = true;
   }

   @Override
   public void updateAlt() {
      this.updateExtra();
      this.clientWorld = null;
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (arg.checkNext()) {
         if (this.mc.world != this.clientWorld || this.flag) {
            this.updateExtra();
            this.clientWorld = this.mc.world;
            if (this.flag) {
               this.updateMain();
            }

            this.flag = false;
         }

         if (this.mc.world == null || this.mc.player == null) {
            this.updateExtra();
         } else if (!this.map.isEmpty()) {
            if (this.vec3d != null && this.vec3d.squaredDistanceTo(this.mc.player.getEntityPos()) > 256.0) {
               this.updateExtra();
            }

            if (this.count >= this.list.size()) {
               if (this.countAlt-- > 0) {
                  return;
               }

               this.updateSub();
            }

            for (int num = 0; num < 8 && this.count < this.list.size(); num++) {
               WorldComponent34.Entry2 entry2 = this.list.get(this.count++);
               if (this.priorityQueue.size() == 400 && entry2.valueAlt() > this.priorityQueue.peek().valueAlt()) {
                  this.count = this.list.size();
                  break;
               }

               this.apply(entry2);
            }

            if (this.count >= this.list.size()) {
               this.updateNext();
            }
         }
      }
   }

   public void updateExtra() {
      this.ref_30 = null;
      this.vec3d = null;
      this.list = List.of();
      this.priorityQueue.clear();
      this.count = 0;
      this.countAlt = 0;
   }

   public void updateSub() {
      this.vec3d = this.mc.player.getEntityPos();
      int num = this.ref_21.getInt();
      double dVal = (double)num * num;
      int num2 = (int)Math.floor(this.vec3d.x - num) >> 4;
      int num3 = (int)Math.floor(this.vec3d.x + num) >> 4;
      int num4 = (int)Math.floor(this.vec3d.z - num) >> 4;
      int num5 = (int)Math.floor(this.vec3d.z + num) >> 4;
      int num6 = this.mc.world.getBottomSectionCoord();
      int num7 = this.getIntAlt();
      ArrayList list2 = new ArrayList();
      Predicate pred = blockState -> this.map.containsKey(((BlockState)blockState).getBlock());

      for (int num8 = num2; num8 <= num3; num8++) {
         for (int num9 = num4; num9 <= num5; num9++) {
            WorldChunk worldChunk = this.mc.world.getChunkManager().getChunk(num8, num9, ChunkStatus.FULL, false);
            if (worldChunk != null) {
               ChunkSection[] chunkSectionArr = worldChunk.getSectionArray();
               int num10 = num8 << 4;
               int num11 = num9 << 4;

               for (int num12 = 0; num12 < chunkSectionArr.length; num12++) {
                  ChunkSection chunkSection2 = chunkSectionArr[num12];
                  int num13 = num6 + num12 << 4;
                  if (num13 <= num7 && chunkSection2 != null && !chunkSection2.isEmpty()) {
                     double dVal2 = new Box(num10, num13, num11, num10 + 16, num13 + 16, num11 + 16).squaredMagnitude(this.vec3d);
                     if (dVal2 <= dVal && chunkSection2.hasAny(pred)) {
                        list2.add(new WorldComponent34.Entry2(chunkSection2, num10, num13, num11, dVal2));
                     }
                  }
               }
            }
         }
      }

      list2.sort(Comparator.comparingDouble(WorldComponent34.Entry2::valueAlt));
      this.list = list2;
      this.count = 0;
   }

   public void apply(WorldComponent34.Entry2 arg) {
      double dVal = (double)this.ref_21.getInt() * this.ref_21.getInt();
      int num = Math.min(arg.getIntAlt() + 15, this.getIntAlt());

      for (int num2 = arg.getIntAlt(); num2 <= num; num2++) {
         for (int num3 = 0; num3 < 16; num3++) {
            for (int num4 = 0; num4 < 16; num4++) {
               BlockState state = arg.chunkSectionAlt().getBlockState(num4, num2 - arg.getIntAlt(), num3);
               Integer numObj = this.map.get(state.getBlock());
               if (numObj != null) {
                  int num5 = arg.countNextAlt() + num4;
                  int num6 = arg.getInt() + num3;
                  double dVal2 = this.vec3d.squaredDistanceTo(num5 + 0.5, num2 + 0.5, num6 + 0.5);
                  if (!(dVal2 > dVal)) {
                     if (this.priorityQueue.size() == 400) {
                        if (dVal2 >= this.priorityQueue.peek().valueAlt()) {
                           continue;
                        }

                        this.priorityQueue.remove();
                     }

                     this.priorityQueue.add(new WorldComponent34.Entry3(state, new BlockPos(num5, num2, num6), numObj, dVal2));
                  }
               }
            }
         }
      }
   }

   public int getIntAlt() {
      return this.ref_27.getInt() == 320 ? Integer.MAX_VALUE : this.ref_27.getInt();
   }

   public void updateNext() {
      ArrayList list2 = new ArrayList(this.priorityQueue.size());

      for (WorldComponent34.Entry3 entry3 : this.priorityQueue) {
         BlockPos blockPos2 = entry3.blockPosAlt();
         BlockState state = this.mc.world.getBlockState(blockPos2);
         if (state == entry3.blockStateAlt()) {
            VoxelShape voxelShape = state.getOutlineShape(this.mc.world, blockPos2);
            Box box2 = voxelShape.isEmpty() ? new Box(0.0, 0.0, 0.0, 1.0, 1.0, 1.0) : voxelShape.getBoundingBox();
            list2.add(new WorldComponent34.Entry(box2.offset(blockPos2), entry3.countAlt()));
         }
      }

      this.ref_30 = new WorldComponent34.Entry4(this.mc.world, List.copyOf(list2));
      this.list = List.of();
      this.priorityQueue.clear();
      this.countAlt = 14;
   }

   public void updateMain() {
      HashMap map2 = new HashMap();
      if (this.ref.getBoolean()) {
         map2.put(Blocks.DIAMOND_ORE, -13058568);
         map2.put(Blocks.DEEPSLATE_DIAMOND_ORE, -13058568);
      }

      if (this.refAlt.getBoolean()) {
         apply(map2, -429290, Blocks.ANCIENT_DEBRIS, Blocks.NETHERITE_BLOCK);
      }

      if (this.refNext.getBoolean()) {
         map2.put(Blocks.EMERALD_ORE, -13315175);
         map2.put(Blocks.DEEPSLATE_EMERALD_ORE, -13315175);
      }

      if (this.refMain.getBoolean()) {
         map2.put(Blocks.SPAWNER, -5745161);
      }

      if (this.refSub.getBoolean()) {
         map2.put(Blocks.NETHER_PORTAL, -4160260);
         map2.put(Blocks.END_PORTAL, -10262799);
         map2.put(Blocks.END_PORTAL_FRAME, -10262799);
      }

      if (this.refCore.getBoolean()) {
         map2.put(Blocks.RESPAWN_ANCHOR, -1541639);
      }

      if (this.ref_8.getBoolean()) {
         apply(map2, -9211021, Blocks.COAL_ORE, Blocks.DEEPSLATE_COAL_ORE);
      }

      if (this.ref_9.getBoolean()) {
         apply(map2, -3493734, Blocks.IRON_ORE, Blocks.DEEPSLATE_IRON_ORE);
      }

      if (this.ref_10.getBoolean()) {
         apply(map2, -3639465, Blocks.COPPER_ORE, Blocks.DEEPSLATE_COPPER_ORE);
      }

      if (this.ref_11.getBoolean()) {
         apply(map2, -12217, Blocks.GOLD_ORE, Blocks.DEEPSLATE_GOLD_ORE);
      }

      if (this.ref_12.getBoolean()) {
         apply(map2, -47803, Blocks.REDSTONE_ORE, Blocks.DEEPSLATE_REDSTONE_ORE);
      }

      if (this.ref_13.getBoolean()) {
         apply(map2, -12883495, Blocks.LAPIS_ORE, Blocks.DEEPSLATE_LAPIS_ORE);
      }

      if (this.ref_14.getBoolean()) {
         map2.put(Blocks.NETHER_GOLD_ORE, -12217);
      }

      if (this.ref_15.getBoolean()) {
         map2.put(Blocks.NETHER_QUARTZ_ORE, -6688);
      }

      if (this.ref_16.getBoolean()) {
         map2.put(Blocks.GILDED_BLACKSTONE, -2709193);
      }

      if (this.ref_17.getBoolean()) {
         apply(map2, -2842511, Blocks.RAW_IRON_BLOCK, Blocks.RAW_COPPER_BLOCK, Blocks.RAW_GOLD_BLOCK);
      }

      if (this.ref_18.getBoolean()) {
         apply(map2, -2518993, Blocks.CHEST, Blocks.TRAPPED_CHEST, Blocks.ENDER_CHEST);
      }

      if (this.ref_20.getBoolean()) {
         map2.put(Blocks.TNT, -1816775);
      }

      if (this.refExtra.getBoolean() || this.ref_19.getBoolean()) {
         for (Block block2 : Registries.BLOCK) {
            if (this.refExtra.getBoolean() && block2 instanceof BedBlock) {
               map2.put(block2, -770210);
            }

            if (this.ref_19.getBoolean() && block2 instanceof ShulkerBoxBlock) {
               map2.put(block2, -6526038);
            }
         }
      }

      String str = this.refAux.getText();
      if (str != null && !str.isBlank()) {
         for (String str2 : str.split(",")) {
            Identifier id = Identifier.tryParse(str2.trim().toLowerCase(Locale.ROOT));
            if (id != null) {
               Registries.BLOCK.getOptionalValue(id).ifPresent(block -> {
                  if (!block.getDefaultState().isAir()) {
                     map2.putIfAbsent(block, -1906448);
                  }
               });
            }
         }
      }

      if (this.ref_29.getBoolean()) {
         map2.replaceAll((block, integer) -> this.ref_28.getInteger());
      }

      this.map = map2;
   }

   public static void apply(Map<Block, Integer> map, int i, Block... blocks) {
      for (Block block2 : blocks) {
         map.put(block2, i);
      }
   }

   public record Entry(Box box, int count) {

      public Box boxAlt() {
         return this.box;
      }

      public int countAlt() {
         return this.count;
      }
   }

   public record Entry2(ChunkSection chunkSection, int count, int countAlt, int countNext, double value) {

      public ChunkSection chunkSectionAlt() {
         return this.chunkSection;
      }

      public int countNextAlt() {
         return this.count;
      }

      public int getIntAlt() {
         return this.countAlt;
      }

      public int getInt() {
         return this.countNext;
      }

      public double valueAlt() {
         return this.value;
      }
   }

   public record Entry3(BlockState blockState, BlockPos blockPos, int count, double value) {

      public BlockState blockStateAlt() {
         return this.blockState;
      }

      public BlockPos blockPosAlt() {
         return this.blockPos;
      }

      public int countAlt() {
         return this.count;
      }

      public double valueAlt() {
         return this.value;
      }
   }

   public record Entry4(ClientWorld clientWorld, List<WorldComponent34.Entry> list) {

      public ClientWorld clientWorldAlt() {
         return this.clientWorld;
      }

      public List<WorldComponent34.Entry> listAlt() {
         return this.list;
      }
   }
}
