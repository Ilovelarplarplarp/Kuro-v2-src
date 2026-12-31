package kuro.module.world;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kuro.core.cfg.CfgComponent11;
import kuro.core.cfg.CfgComponent13;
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
import kuro.ui.widget.WidgetComponent6;
import net.minecraft.block.BeehiveBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.PointedDripstoneBlock;
import net.minecraft.block.SweetBerryBushBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.util.math.Direction.Axis;
import net.minecraft.util.math.Direction.Type;
import net.minecraft.world.chunk.ChunkStatus;
import net.minecraft.world.chunk.WorldChunk;

public class WorldComponent37 extends RegistryComponent4 {
   public static final int COUNT = 800;
   public static final int COUNTAlt = 150;
   public static final int COUNTNext = 6000;
   public final kuro.core.world.WorldComponent8 ref = new kuro.core.world.WorldComponent8("Notify", "Popup + chat on new finds", true);
   public final kuro.core.world.WorldComponent10 refAlt = new kuro.core.world.WorldComponent10("Scan Radius", "Sweep radius in chunks", 3.0, 1.0, 8.0, 1.0);
   public final kuro.core.world.WorldComponent10 refNext = new kuro.core.world.WorldComponent10("Min Y", "Lowest Y level scanned", -64.0, -64.0, 320.0, 16.0);
   public final kuro.core.world.WorldComponent10 refMain = new kuro.core.world.WorldComponent10("Max Y", "Highest Y level scanned", 128.0, -64.0, 320.0, 16.0);
   public final kuro.core.world.WorldComponent12 refSub = new kuro.core.world.WorldComponent12(
      "Style", "Modern: rounded glass outlines with an info card on the find you aim at. Classic: 3D boxes", "Modern", List.of("Modern", "Classic")
   );
   public final kuro.core.world.WorldComponent8 refExtra = new kuro.core.world.WorldComponent8(
      "Dig Down Tracers", "Lines from the crosshair to every dig down", true
   );
   public final kuro.core.world.WorldComponent10 refCore = new kuro.core.world.WorldComponent10(
      "Min Dig Depth", "Shortest shaft from the surface that counts as a dig down", 10.0, 4.0, 64.0, 1.0
   );
   public final kuro.core.world.WorldComponent8 refAux = new kuro.core.world.WorldComponent8("Filled", "Draw translucent fill", true);
   public final kuro.core.world.WorldComponent8 ref_8 = new kuro.core.world.WorldComponent8("Outline", "Draw opaque outline", true);
   public final kuro.core.world.WorldComponent8 ref_9 = new kuro.core.world.WorldComponent8("Stalactites", "Dripstone hanging runs", true);
   public final kuro.core.world.WorldComponent10 ref_10 = new kuro.core.world.WorldComponent10(
      "Min Stalactite", "Minimum stalactite length", 4.0, 2.0, 16.0, 1.0
   );
   public final kuro.core.world.WorldComponent8 ref_11 = new kuro.core.world.WorldComponent8("Stalagmites", "Dripstone rising runs", false);
   public final kuro.core.world.WorldComponent10 ref_12 = new kuro.core.world.WorldComponent10(
      "Min Stalagmite", "Minimum stalagmite length", 8.0, 2.0, 16.0, 1.0
   );
   public final kuro.core.world.WorldComponent10 ref_13 = new kuro.core.world.WorldComponent10("Min Honey", "Beehive honey level (0-5)", 5.0, 0.0, 5.0, 1.0);
   public final kuro.core.world.WorldComponent10 ref_14 = new kuro.core.world.WorldComponent10(
      "Min Berry Age", "Sweet berry growth stage (0-3)", 2.0, 0.0, 3.0, 1.0
   );
   public final kuro.core.world.WorldComponent10 ref_15 = new kuro.core.world.WorldComponent10(
      "Min Light", "Light source emission threshold", 8.0, 1.0, 15.0, 1.0
   );
   public final kuro.core.world.WorldComponent8 ref_16 = new kuro.core.world.WorldComponent8("Exclude Natural", "Ignore lava/fire light sources", true);
   public final kuro.core.world.WorldComponent8 ref_17 = new kuro.core.world.WorldComponent8("Count Water", "Treat water columns as shafts", true);
   public final kuro.core.world.WorldComponent10 ref_18 = new kuro.core.world.WorldComponent10("Min Shaft Depth", "Minimum shaft depth", 4.0, 2.0, 32.0, 1.0);
   public final kuro.core.world.WorldComponent10 ref_19 = new kuro.core.world.WorldComponent10(
      "Min Vein Length", "Minimum vein column length (dirt and sand always need at least 5)", 5.0, 2.0, 21.0, 1.0
   );
   public final kuro.core.world.WorldComponent8[] refArray = new kuro.core.world.WorldComponent8[WorldComponent37.Mode.values().length];
   public final kuro.core.world.WorldComponent6[] refArrayAlt = new kuro.core.world.WorldComponent6[WorldComponent37.Mode.values().length];
   public final Map<BlockPos, WorldComponent37.Mode> map = new ConcurrentHashMap<>();
   public final List<WorldComponent37.Part> list = new ArrayList<>();
   public final List<WorldComponent37.Part2> listAlt = new ArrayList<>();
   public int count;
   public int countAlt;
   public int countNext = -1;
   public int countMain = -1;
   public int countSub = 0;
   public int countExtra = 0;
   public int countCore = 0;
   public int countAux = 0;
   public int count_8 = 0;
   public long longVal = 0L;
   public static final MinecraftClient MC = MinecraftClient.getInstance();

   public WorldComponent37() {
      super("StashFinder", "Helps you find hidden bases and stashes", RegistryMode.REFAlt);

      for (WorldComponent37.Mode mode : WorldComponent37.Mode.values()) {
         boolean flag2 = mode != WorldComponent37.Mode.REF_8
            && mode != WorldComponent37.Mode.REFSub
            && mode != WorldComponent37.Mode.REFNext
            && mode != WorldComponent37.Mode.REF
            && mode != WorldComponent37.Mode.REF_9;
         this.refArray[mode.ordinal()] = new kuro.core.world.WorldComponent8(mode.text, "", flag2);
         this.refArrayAlt[mode.ordinal()] = new kuro.core.world.WorldComponent6(mode.text + " Color", "", mode.count);
      }

      this.apply(
         this.ref,
         this.refSub,
         this.refExtra,
         this.refCore,
         this.refAlt,
         this.refNext,
         this.refMain,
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
         this.ref_19
      );
      this.apply(this.refArray);
      this.apply(this.refArrayAlt);
   }

   public boolean matches(WorldComponent37.Mode arg) {
      return this.refArray[arg.ordinal()].getBoolean();
   }

   @Override
   public void update() {
      this.map.clear();
      this.list.clear();
      synchronized (this.listAlt) {
         this.listAlt.clear();
      }

      this.countNext = -1;
   }

   @Override
   public void updateAlt() {
      this.map.clear();
      this.list.clear();
      synchronized (this.listAlt) {
         this.listAlt.clear();
      }

      RenderComponent9.apply(this);
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (arg.checkNext() && MC.player != null && MC.world != null && this.check_36()) {
         try {
            this.updateMain();
         } catch (Throwable err) {
            GuiComponent27.applyAlt("StashFinder sweep: " + err);
            this.countNext = -1;
         }

         if (--this.count_8 <= 0) {
            this.count_8 = 40;
            this.updateNext();
         }
      }
   }

   public void updateMain() {
      ClientWorld world2 = MC.world;
      BlockPos blockPos2 = MC.player.getBlockPos();
      int num = (int)this.refAlt.getDoubleMain().doubleValue();
      int num2 = num * 2 + 1;
      int num3 = (blockPos2.getX() >> 4) - num;
      int num4 = (blockPos2.getZ() >> 4) - num;
      if (this.countNext < 0 || this.count != num3 || this.countAlt != num4) {
         this.count = num3;
         this.countAlt = num4;
         this.countNext = 0;
         this.countMain = 0;
         this.countSub = 0;
         this.countExtra = num2 * num2;
         int num5 = Math.max(world2.getBottomY(), (int)Math.floor(this.refNext.getDoubleMain()));
         int num6 = Math.min(world2.getTopYInclusive(), (int)Math.ceil(this.refMain.getDoubleMain()));
         this.countAux = world2.getBottomSectionCoord() + (num5 - world2.getBottomY()) / 16;
         this.countCore = Math.max(1, (num6 - num5 + 1 + 15) / 16);
         this.countCore = Math.min(this.countCore, world2.countVerticalSections());
      }

      if (this.countExtra != 0) {
         int num7 = 6000;
         boolean flag2 = this.matches(WorldComponent37.Mode.REF_10) || this.matches(WorldComponent37.Mode.REF_11);
         boolean flag3 = this.matches(WorldComponent37.Mode.REF_13);
         boolean flag4 = this.matches(WorldComponent37.Mode.REF_12);
         Mutable mutPos = new Mutable();

         while (num7 > 0 && this.countNext < this.countExtra) {
            int num8 = this.countNext;
            int num9 = num8 % num2;
            int num10 = num8 / num2;
            int num11 = num3 + num9 << 4;
            int num12 = num4 + num10 << 4;
            if (this.countMain >= this.countCore) {
               this.countMain = 0;
               this.countSub = 0;
               this.countNext++;
            } else {
               int num13 = this.countAux + this.countMain;
               WorldChunk worldChunk = world2.getChunkManager().getChunk(num11 >> 4, num12 >> 4, ChunkStatus.FULL, false);
               if (worldChunk == null) {
                  this.countMain = 0;
                  this.countSub = 0;
                  this.countNext++;
               } else {
                  int num14 = num13 * 16;

                  while (num7 > 0 && this.countSub < 4096) {
                     int num15 = this.countSub++;
                     int num16 = num15 & 15;
                     int num17 = num15 >> 4 & 15;
                     int num18 = num15 >> 8 & 15;
                     int num19 = num14 + num18;
                     num7--;
                     BlockState state2 = worldChunk.getBlockState(mutPos.set(num11 + num16, num19, num12 + num17));
                     if (flag2) {
                        this.applyAlt(state2, num11 + num16, num19, num12 + num17, world2, mutPos);
                     }

                     if (flag3) {
                        this.applyNext(state2, num11 + num16, num19, num12 + num17, world2, mutPos);
                     }

                     if (flag4) {
                        this.apply(state2, num11 + num16, num19, num12 + num17, world2, mutPos);
                     }

                     WorldComponent37.Mode mode = this.computeAlt(state2, num11 + num16, num19, num12 + num17, world2, mutPos);
                     if (mode != null && this.matches(mode)) {
                        this.apply(mutPos.toImmutable(), mode);
                     }
                  }

                  if (this.countSub >= 4096) {
                     this.countSub = 0;
                     this.countMain++;
                  }
               }
            }
         }

         if (this.countNext >= this.countExtra) {
            this.countNext = -1;
         }
      }
   }

   public void apply(BlockPos blockPos, WorldComponent37.Mode arg) {
      if (this.map.size() < 800) {
         if (this.map.putIfAbsent(blockPos.toImmutable(), arg) == null) {
            this.apply(arg, blockPos);
         }
      }
   }

   public boolean matches(BlockState blockState) {
      return blockState.isAir() ? true : this.ref_17.getBoolean() && !blockState.getFluidState().isEmpty();
   }

   public boolean matches(int i, int j, int k, ClientWorld clientWorld, Mutable mutable) {
      for (Direction dir : Type.HORIZONTAL) {
         int num = i + dir.getOffsetX();
         int num2 = k + dir.getOffsetZ();
         BlockState state2 = clientWorld.getBlockState(mutable.set(num, j, num2));
         if (this.matches(state2)) {
            return false;
         }

         if (!state2.isSolidBlock(clientWorld, mutable)) {
            return false;
         }
      }

      return true;
   }

   public boolean matchesAlt(BlockState blockState) {
      return this.matches(blockState) || blockState.isOf(Blocks.LADDER) || blockState.isOf(Blocks.SCAFFOLDING) || blockState.isOf(Blocks.VINE);
   }

   public boolean matchesNext(int i, int j, int k, ClientWorld clientWorld, Mutable mutable) {
      boolean[] flagArr = new boolean[4];
      int num = 0;
      int num2 = 0;

      for (Direction dir : Type.HORIZONTAL) {
         BlockState state2 = clientWorld.getBlockState(mutable.set(i + dir.getOffsetX(), j, k + dir.getOffsetZ()));
         flagArr[num2] = this.matchesAlt(state2) || !state2.isSolidBlock(clientWorld, mutable);
         if (!flagArr[num2]) {
            num++;
         }

         num2++;
      }

      return num >= 3 ? true : num == 2 && (!flagArr[0] || !flagArr[2]) && (!flagArr[1] || !flagArr[3]);
   }

   public int computeInt(int i, int j, ClientWorld clientWorld) {
      int num = Integer.MIN_VALUE;

      for (Direction dir : Type.HORIZONTAL) {
         num = Math.max(
            num, clientWorld.getTopY(net.minecraft.world.Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, i + dir.getOffsetX() * 2, j + dir.getOffsetZ() * 2)
         );
      }

      return num;
   }

   public void apply(BlockState blockState, int i, int j, int k, ClientWorld clientWorld, Mutable mutable) {
      if (this.matchesAlt(blockState) && !this.matchesAlt(clientWorld.getBlockState(mutable.set(i, j - 1, k)))) {
         int num = this.computeInt(i, k, clientWorld);
         int num2 = this.refCore.getDoubleMain().intValue();
         if (num - j >= num2) {
            int num3 = j;

            while (num3 + 1 < num && this.matchesAlt(clientWorld.getBlockState(mutable.set(i, num3 + 1, k)))) {
               num3++;
            }

            boolean flag2 = num3 + 1 >= num;
            boolean flag3 = false;
            if (!flag2) {
               if (num3 + 3 < num) {
                  return;
               }

               BlockState state2 = clientWorld.getBlockState(mutable.set(i, num3 + 1, k));
               flag3 = this.matches(state2, i, num3 + 1, k);
               if (!flag3) {
                  return;
               }
            }

            int num4 = num3 - j + 1;
            if (num4 >= num2) {
               int num5 = 0;

               for (int num6 = j; num6 <= num3; num6++) {
                  if (this.matchesNext(i, num6, k, clientWorld, mutable)) {
                     num5++;
                  }
               }

               if (!(num5 < num4 * 0.8)) {
                  this.apply(i, j, k, num3, flag3);
               }
            }
         }
      }
   }

   public void apply(int i, int j, int k, int l, boolean bl) {
      synchronized (this.listAlt) {
         for (WorldComponent37.Part2 part2 : this.listAlt) {
            if (i >= part2.count - 1
               && i <= part2.countAlt + 1
               && k >= part2.countNext - 1
               && k <= part2.countMain + 1
               && j <= part2.countExtra
               && l >= part2.countSub) {
               part2.count = Math.min(part2.count, i);
               part2.countAlt = Math.max(part2.countAlt, i);
               part2.countNext = Math.min(part2.countNext, k);
               part2.countMain = Math.max(part2.countMain, k);
               part2.countSub = Math.min(part2.countSub, j);
               part2.countExtra = Math.max(part2.countExtra, l);
               return;
            }
         }

         if (this.listAlt.size() >= 150) {
            return;
         }

         this.listAlt.add(new WorldComponent37.Part2(i, j, k, l, bl));
      }

      this.apply(WorldComponent37.Mode.REF_12, new BlockPos(i, j, k));
   }

   public void applyNext(BlockState blockState, int i, int j, int k, ClientWorld clientWorld, Mutable mutable) {
      Block block2 = blockState.getBlock();
      boolean flag2 = block2 == Blocks.DIRT || block2 == Blocks.SAND;
      boolean flag3 = block2 == Blocks.GRAVEL || block2 == Blocks.DIORITE || block2 == Blocks.ANDESITE;
      if (flag2 || flag3) {
         if (!flag2 || j < 50) {
            BlockState state2 = clientWorld.getBlockState(mutable.set(i, j + 1, k));
            if (state2.getBlock() != block2) {
               int num = Math.max(2, this.ref_19.getDoubleMain().intValue());
               if (flag2) {
                  num = Math.max(num, 5);
               }

               int num2 = 0;

               for (int num3 = j; num2 < 21; num3--) {
                  BlockState state3 = num3 == j ? blockState : clientWorld.getBlockState(mutable.set(i, num3, k));
                  if (state3.getBlock() != block2 || !this.matchesAlt(i, num3, k, clientWorld, mutable)) {
                     break;
                  }

                  num2++;
               }

               if (num2 >= num) {
                  this.apply(new BlockPos(i, j, k), WorldComponent37.Mode.REF_13);
               }
            }
         }
      }
   }

   public boolean matchesAlt(int i, int j, int k, ClientWorld clientWorld, Mutable mutable) {
      for (Direction dir : Type.HORIZONTAL) {
         if (clientWorld.getBlockState(mutable.set(i + dir.getOffsetX(), j, k + dir.getOffsetZ())).getBlock() != Blocks.STONE) {
            return false;
         }
      }

      return true;
   }

   public void applyAlt(BlockState blockState, int i, int j, int k, ClientWorld clientWorld, Mutable mutable) {
      if (j < this.refMain.getDoubleMain().intValue()) {
         BlockState state2 = clientWorld.getBlockState(mutable.set(i, j - 1, k));
         if (!this.matches(state2)) {
            if (this.matches(blockState)) {
               if (this.matches(i, j, k, clientWorld, mutable)) {
                  int num = 1;

                  for (int num2 = j + 1; num < 96 && num2 < this.refMain.getDoubleMain().intValue(); num2++) {
                     BlockState state3 = clientWorld.getBlockState(mutable.set(i, num2, k));
                     if (!this.matches(state3) || !this.matches(i, num2, k, clientWorld, mutable)) {
                        break;
                     }

                     num++;
                  }

                  if (num >= this.ref_18.getDoubleMain().intValue()) {
                     this.apply(i, j, k, num);
                  }
               }
            }
         }
      }
   }

   public void apply(int i, int j, int k, int l) {
      BlockPos blockPos2 = new BlockPos(i, j, k);
      synchronized (this.list) {
         for (WorldComponent37.Part part : this.list) {
            if (part.count == i && part.countNext == k && Math.abs(part.countAlt - j) <= 2) {
               return;
            }
         }

         if (this.list.size() < 150) {
            boolean flag2 = false;
            int num = j + l;
            if (MC.world != null) {
               BlockPos blockPos3 = new BlockPos(i, num, k);
               BlockState state2 = MC.world.getBlockState(blockPos3);
               if (!this.matches(state2) && state2.isSolidBlock(MC.world, blockPos3)) {
                  flag2 = this.matches(state2, i, num, k);
               }
            }

            this.list.add(new WorldComponent37.Part(i, j, k, l, flag2));
            this.apply(flag2 ? WorldComponent37.Mode.REF_11 : WorldComponent37.Mode.REF_10, blockPos2);
         }
      }
   }

   public boolean matches(BlockState blockState, int i, int j, int k) {
      String str = blockState.getBlock().getTranslationKey().toLowerCase(Locale.ROOT);
      if (!str.contains("cobblestone")
         && !str.contains("stone_brick")
         && !str.contains("plank")
         && !str.contains("log")
         && !str.contains("wool")
         && !str.contains("concrete")
         && !str.contains("terracotta")
         && !str.contains("glass")) {
         int num = 0;

         for (Direction dir : Type.HORIZONTAL) {
            BlockState state2 = MC.world.getBlockState(new BlockPos(i + dir.getOffsetX(), j, k + dir.getOffsetZ()));
            if (state2.getBlock() == blockState.getBlock()) {
               num++;
            }
         }

         return num < 2;
      } else {
         return true;
      }
   }

   public WorldComponent37.Mode computeAlt(BlockState blockState, int i, int j, int k, ClientWorld clientWorld, Mutable mutable) {
      Block block2 = blockState.getBlock();
      if (block2 == Blocks.DEEPSLATE) {
         if (blockState.contains(Properties.AXIS) && blockState.get(Properties.AXIS) != Axis.Y) {
            return WorldComponent37.Mode.REFAlt;
         } else {
            return j >= 8 && j <= 128 ? WorldComponent37.Mode.REF : null;
         }
      } else if (block2 != Blocks.POLISHED_DEEPSLATE && block2 != Blocks.DEEPSLATE_BRICKS && block2 != Blocks.DEEPSLATE_TILES && block2 != Blocks.CHISELED_DEEPSLATE) {
         if (blockState.isOf(Blocks.COBBLED_DEEPSLATE)) {
            return WorldComponent37.Mode.REFNext;
         } else if (blockState.isOf(Blocks.PISTON) || blockState.isOf(Blocks.STICKY_PISTON)) {
            return WorldComponent37.Mode.REFMain;
         } else if (blockState.isOf(Blocks.PISTON_HEAD)) {
            return WorldComponent37.Mode.REFSub;
         } else if ((blockState.isOf(Blocks.BEEHIVE) || blockState.isOf(Blocks.BEE_NEST))
            && blockState.contains(BeehiveBlock.HONEY_LEVEL)
            && (Integer)blockState.get(BeehiveBlock.HONEY_LEVEL) >= this.ref_13.getDoubleMain().intValue()) {
            return WorldComponent37.Mode.REFExtra;
         } else if (blockState.isOf(Blocks.SWEET_BERRY_BUSH)
            && blockState.contains(SweetBerryBushBlock.AGE)
            && (Integer)blockState.get(SweetBerryBushBlock.AGE) >= this.ref_14.getDoubleMain().intValue()) {
            return WorldComponent37.Mode.REFCore;
         } else if (blockState.isOf(Blocks.POINTED_DRIPSTONE)) {
            return this.compute(blockState, i, j, k, clientWorld, mutable);
         } else if (blockState.isOf(Blocks.VINE)) {
            BlockState state2 = clientWorld.getBlockState(mutable.set(i, j - 1, k));
            return !state2.isAir() && !state2.isOf(Blocks.VINE) ? WorldComponent37.Mode.REF_9 : null;
         } else if (blockState.getLuminance() < this.ref_15.getDoubleMain().intValue()) {
            return null;
         } else {
            return !this.ref_16.getBoolean()
                  || !blockState.isOf(Blocks.LAVA)
                     && !blockState.isOf(Blocks.MAGMA_BLOCK)
                     && !blockState.isOf(Blocks.FIRE)
                     && !blockState.isOf(Blocks.SOUL_FIRE)
               ? WorldComponent37.Mode.REF_8
               : null;
         }
      } else {
         return blockState.contains(Properties.AXIS) && blockState.get(Properties.AXIS) != Axis.Y ? WorldComponent37.Mode.REFAlt : null;
      }
   }

   public WorldComponent37.Mode compute(BlockState blockState, int i, int j, int k, ClientWorld clientWorld, Mutable mutable) {
      if (!blockState.contains(PointedDripstoneBlock.VERTICAL_DIRECTION)) {
         return null;
      }

      Direction dir = (Direction)blockState.get(PointedDripstoneBlock.VERTICAL_DIRECTION);
      if (this.ref_9.getBoolean() && dir == Direction.DOWN) {
         int num = 1;

         for (int num2 = j - 1; num < 40; num2--) {
            BlockState state2 = clientWorld.getBlockState(mutable.set(i, num2, k));
            if (!state2.isOf(Blocks.POINTED_DRIPSTONE) || state2.get(PointedDripstoneBlock.VERTICAL_DIRECTION) != Direction.DOWN) {
               break;
            }

            num++;
         }

         if (num >= this.ref_10.getDoubleMain().intValue()) {
            return WorldComponent37.Mode.REFAux;
         }
      }

      if (this.ref_11.getBoolean() && dir == Direction.UP) {
         int num3 = 1;

         for (int num4 = j + 1; num3 < 40; num4++) {
            BlockState state3 = clientWorld.getBlockState(mutable.set(i, num4, k));
            if (!state3.isOf(Blocks.POINTED_DRIPSTONE) || state3.get(PointedDripstoneBlock.VERTICAL_DIRECTION) != Direction.UP) {
               break;
            }

            num3++;
         }

         if (num3 >= this.ref_12.getDoubleMain().intValue()) {
            return WorldComponent37.Mode.REFAux;
         }
      }

      return null;
   }

   public void updateNext() {
      if (MC.player == null) {
         this.map.clear();
         this.list.clear();
         synchronized (this.listAlt) {
            this.listAlt.clear();
         }
      } else {
         double dVal = Math.pow(this.refAlt.getDoubleMain() * 16.0 + 32.0, 2.0);
         double dVal2 = MC.player.getX();
         double dVal3 = MC.player.getY();
         double dVal4 = MC.player.getZ();
         this.map.entrySet().removeIf(entry -> computeDouble(entry.getKey(), dVal2, dVal3, dVal4) > dVal);
         synchronized (this.listAlt) {
            this.listAlt.removeIf(arg -> computeDouble(arg.getDouble(), (arg.countSub + arg.countExtra) / 2.0, arg.getDoubleAlt(), dVal2, dVal3, dVal4) > dVal);
         }

         synchronized (this.list) {
            this.list.removeIf(arg -> computeDouble(arg.count + 0.5, arg.countAlt + arg.countMain / 2.0, arg.countNext + 0.5, dVal2, dVal3, dVal4) > dVal);
            if (this.list.size() > 150) {
               this.list
                  .sort(
                     (arg, arg2) -> Double.compare(
                        computeDouble(arg2.count + 0.5, arg2.countAlt, arg2.countNext + 0.5, dVal2, dVal3, dVal4),
                        computeDouble(arg.count + 0.5, arg.countAlt, arg.countNext + 0.5, dVal2, dVal3, dVal4)
                     )
                  );

               while (this.list.size() > 150) {
                  this.list.remove(this.list.size() - 1);
               }
            }
         }
      }
   }

   public static double computeDouble(BlockPos blockPos, double d, double e, double f) {
      return computeDouble(blockPos.getX() + 0.5, blockPos.getY() + 0.5, blockPos.getZ() + 0.5, d, e, f);
   }

   public static double computeDouble(double d, double e, double f, double g, double h, double i) {
      double dVal = d - g;
      double dVal2 = e - h;
      double dVal3 = f - i;
      return dVal * dVal + dVal2 * dVal2 + dVal3 * dVal3;
   }

   public void apply(WorldComponent37.Mode arg, BlockPos blockPos) {
      if (this.ref.getBoolean() && MC.player != null) {
         long longVal2 = System.currentTimeMillis();
         if (longVal2 - this.longVal >= 6000L) {
            this.longVal = longVal2;
            int num = (int)Math.round(Math.sqrt(computeDouble(blockPos, MC.player.getX(), MC.player.getY(), MC.player.getZ())));
            String str = arg.text + " at " + blockPos.getX() + " " + blockPos.getY() + " " + blockPos.getZ() + " (" + num + "m)";
            NotifyComponent.apply("StashFinder", str, NotifyComponent.Mode.BT, 5000L);
            GuiComponent27.applyNext("§e[StashFinder] §f" + str);
         }
      }
   }

   @KuroEvent6
   public void apply(CfgComponent11 arg) {
      if (MC.world != null && MC.player != null) {
         if (this.refSub.matches("Modern")) {
            RenderComponent9.apply(this);
         } else {
            boolean flag2 = this.refAux.getBoolean();
            boolean flag3 = this.ref_8.getBoolean();
            if (flag2 || flag3) {
               try {
                  Vec3d vec = GlComponent2.computeCamera(MC.gameRenderer).getCameraPos();
                  net.minecraft.client.util.math.MatrixStack.Entry mapEntry = new net.minecraft.client.util.math.MatrixStack.Entry();
                  RenderLayer renderLayer = flag2 ? WorldComponent15.getRenderLayer() : null;
                  RenderLayer renderLayer2 = flag3 ? WorldComponent15.getRenderLayerAlt() : null;
                  RenderComponent5 renderComponent5 = renderLayer != null ? new RenderComponent5() : null;
                  RenderComponent5 renderComponent52 = renderLayer2 != null ? new RenderComponent5() : null;
                  double dVal = Math.pow(this.refAlt.getDoubleMain() * 16.0 + 48.0, 2.0);
                  double dVal2 = MC.player.getX();
                  double dVal3 = MC.player.getY();
                  double dVal4 = MC.player.getZ();
                  int num = 0;

                  for (Map.Entry mapEntry2 : this.map.entrySet()) {
                     WorldComponent37.Mode mode = (WorldComponent37.Mode)mapEntry2.getValue();
                     if (this.matches(mode) && !(computeDouble((BlockPos)mapEntry2.getKey(), dVal2, dVal3, dVal4) > dVal)) {
                        kuro.core.world.WorldComponent6 worldComponent6 = this.refArrayAlt[mode.ordinal()];
                        this.apply(mapEntry, renderComponent5, renderLayer != null, renderComponent52, renderLayer2 != null, (BlockPos)mapEntry2.getKey(), vec, worldComponent6, 0.4F);
                        num++;
                     }
                  }

                  synchronized (this.list) {
                     for (WorldComponent37.Part part : this.list) {
                        WorldComponent37.Mode mode2 = part.flag ? WorldComponent37.Mode.REF_11 : WorldComponent37.Mode.REF_10;
                        if (this.matches(mode2)
                           && !(computeDouble(part.count + 0.5, part.countAlt + part.countMain / 2.0, part.countNext + 0.5, dVal2, dVal3, dVal4) > dVal)) {
                           kuro.core.world.WorldComponent6 worldComponent62 = this.refArrayAlt[mode2.ordinal()];
                           this.apply(
                              mapEntry,
                              renderComponent5,
                              renderLayer != null,
                              renderComponent52,
                              renderLayer2 != null,
                              part.count,
                              part.countAlt,
                              part.countNext,
                              part.count + 1,
                              part.countAlt + part.countMain,
                              part.countNext + 1,
                              vec,
                              worldComponent62,
                              0.35F
                           );
                           if (part.flag) {
                              this.apply(
                                 mapEntry,
                                 renderComponent5,
                                 renderLayer != null,
                                 renderComponent52,
                                 renderLayer2 != null,
                                 part.count,
                                 part.countAlt + part.countMain,
                                 part.countNext,
                                 part.count + 1,
                                 part.countAlt + part.countMain + 1,
                                 part.countNext + 1,
                                 vec,
                                 worldComponent62,
                                 0.5F
                              );
                           }

                           num++;
                        }
                     }
                  }

                  if (this.matches(WorldComponent37.Mode.REF_12)) {
                     synchronized (this.listAlt) {
                        for (WorldComponent37.Part2 part2 : this.listAlt) {
                           this.apply(
                              mapEntry,
                              renderComponent5,
                              renderLayer != null,
                              renderComponent52,
                              renderLayer2 != null,
                              part2.count,
                              part2.countSub,
                              part2.countNext,
                              part2.countAlt + 1,
                              part2.countExtra + 1,
                              part2.countMain + 1,
                              vec,
                              this.refArrayAlt[WorldComponent37.Mode.REF_12.ordinal()],
                              0.35F
                           );
                           num++;
                        }
                     }
                  }

                  if (renderComponent5 != null && num > 0) {
                     RenderComponent9.apply(this, renderLayer, renderComponent5);
                  }

                  if (renderComponent52 != null && num > 0) {
                     RenderComponent9.apply(this, renderLayer2, renderComponent52);
                  }
               } catch (Throwable err) {
                  GuiComponent27.applyAlt("StashFinder render: " + err);
               }
            }
         }
      }
   }

   @KuroEvent6
   public void apply(CfgComponent13 arg) {
      if (this.check_36() && MC.world != null && MC.player != null && this.refSub.matches("Modern")) {
         double dVal = MC.player.getX();
         double dVal2 = MC.player.getY();
         double dVal3 = MC.player.getZ();
         double dVal4 = Math.pow(this.refAlt.getDoubleMain() * 16.0 + 48.0, 2.0);
         float fVal = this.refAux.getBoolean() ? 1.0F : 0.0F;
         RenderComponent.Part part = new RenderComponent.Part(28.0F);

         for (Map.Entry mapEntry : this.map.entrySet()) {
            WorldComponent37.Mode mode = (WorldComponent37.Mode)mapEntry.getValue();
            BlockPos blockPos2 = (BlockPos)mapEntry.getKey();
            if (this.matches(mode) && !(computeDouble(blockPos2, dVal, dVal2, dVal3) > dVal4)) {
               int num = this.refArrayAlt[mode.ordinal()].getInteger() | 0xFF000000;
               float[] fValArr = RenderComponent.compute(new Box(blockPos2), num, fVal);
               part.apply(
                  fValArr,
                  num,
                  mode.text,
                  this.computeInt(blockPos2.getX() + 0.5, blockPos2.getZ() + 0.5) + "m away",
                  formatText(blockPos2.getX(), blockPos2.getY(), blockPos2.getZ())
               );
            }
         }

         List list2;
         synchronized (this.listAlt) {
            list2 = this.matches(WorldComponent37.Mode.REF_12) ? new ArrayList<>(this.listAlt) : List.of();
         }

         synchronized (this.list) {
            for (WorldComponent37.Part part2 : this.list) {
               WorldComponent37.Mode mode2 = part2.flag ? WorldComponent37.Mode.REF_11 : WorldComponent37.Mode.REF_10;
               if (this.matches(mode2)
                  && !(computeDouble(part2.count + 0.5, part2.countAlt + part2.countMain / 2.0, part2.countNext + 0.5, dVal, dVal2, dVal3) > dVal4)
                  && !list2.stream().anyMatch(arg2 -> ((WorldComponent37.Part2)arg2).matches(part2.count, part2.countNext))) {
                  int num2 = this.refArrayAlt[mode2.ordinal()].getInteger() | 0xFF000000;
                  float[] fValArr2 = RenderComponent.compute(
                     new Box(
                        part2.count,
                        part2.countAlt,
                        part2.countNext,
                        part2.count + 1,
                        part2.countAlt + part2.countMain + (part2.flag ? 1 : 0),
                        part2.countNext + 1
                     ),
                     num2,
                     fVal
                  );
                  part.apply(
                     fValArr2,
                     num2,
                     mode2.text,
                     part2.countMain + " deep · " + this.computeInt(part2.count + 0.5, part2.countNext + 0.5) + "m away",
                     formatText(part2.count, part2.countAlt, part2.countNext)
                  );
               }
            }
         }

         int num3 = this.refArrayAlt[WorldComponent37.Mode.REF_12.ordinal()].getInteger() | 0xFF000000;

         for (WorldComponent37.Part2 part22 : (Iterable<WorldComponent37.Part2>)list2) {
            int num4 = part22.countExtra - part22.countSub + 1;
            Box box = new Box(
               part22.count, part22.countSub, part22.countNext, part22.countAlt + 1, part22.countExtra + 1 + (part22.flag ? 1 : 0), part22.countMain + 1
            );
            float[] fValArr3 = RenderComponent.compute(box, num3, 1.0F);
            RenderComponent.compute(
               new Box(part22.count, part22.countExtra + 0.9, part22.countNext, part22.countAlt + 1, part22.countExtra + 1.1, part22.countMain + 1),
               WidgetComponent6.computeIntNext(num3, 0.3F),
               1.25F
            );
            if (this.refExtra.getBoolean()) {
               RenderComponent.apply(part22.getDouble(), part22.countExtra + 1, part22.getDoubleAlt(), num3);
            }

            String str = part22.countAlt - part22.count + 1 + "x" + (part22.countMain - part22.countNext + 1);
            part.apply(
               fValArr3,
               num3,
               (part22.flag ? "Covered Dig Down" : "Dig Down") + " · " + str,
               num4 + " deep · bottom Y " + part22.countSub + " · " + this.computeInt(part22.getDouble(), part22.getDoubleAlt()) + "m away",
               "top " + formatText(part22.count, part22.countExtra + 1, part22.countNext)
            );
         }

         part.update();
      }
   }

   public int computeInt(double d, double e) {
      return (int)Math.round(Math.hypot(d - MC.player.getX(), e - MC.player.getZ()));
   }

   public static String formatText(int i, int j, int k) {
      return i + " " + j + " " + k;
   }

   public void apply(
      net.minecraft.client.util.math.MatrixStack.Entry entry,
      VertexConsumer vertexConsumer,
      boolean bl,
      VertexConsumer vertexConsumer2,
      boolean bl2,
      BlockPos blockPos,
      Vec3d vec3d,
      kuro.core.world.WorldComponent6 arg,
      float f
   ) {
      this.apply(
         entry,
         vertexConsumer,
         bl,
         vertexConsumer2,
         bl2,
         blockPos.getX() - 0.002,
         blockPos.getY() - 0.002,
         blockPos.getZ() - 0.002,
         blockPos.getX() + 1.002,
         blockPos.getY() + 1.002,
         blockPos.getZ() + 1.002,
         vec3d,
         arg,
         f
      );
   }

   public void apply(
      net.minecraft.client.util.math.MatrixStack.Entry entry,
      VertexConsumer vertexConsumer,
      boolean bl,
      VertexConsumer vertexConsumer2,
      boolean bl2,
      double d,
      double e,
      double f,
      double g,
      double h,
      double i,
      Vec3d vec3d,
      kuro.core.world.WorldComponent6 arg,
      float j
   ) {
      float fVal = arg.getInt() / 255.0F;
      float fVal2 = arg.getIntAlt() / 255.0F;
      float fVal3 = arg.getIntMain() / 255.0F;
      float fVal4 = (float)(d - vec3d.x);
      float fVal5 = (float)(e - vec3d.y);
      float fVal6 = (float)(f - vec3d.z);
      float fVal7 = (float)(g - vec3d.x);
      float fVal8 = (float)(h - vec3d.y);
      float fVal9 = (float)(i - vec3d.z);
      if (bl) {
         this.apply(entry, vertexConsumer, fVal4, fVal8, fVal6, fVal7, fVal8, fVal6, fVal7, fVal5, fVal6, fVal4, fVal5, fVal6, fVal, fVal2, fVal3, j);
         this.apply(entry, vertexConsumer, fVal4, fVal5, fVal9, fVal7, fVal5, fVal9, fVal7, fVal8, fVal9, fVal4, fVal8, fVal9, fVal, fVal2, fVal3, j);
         this.apply(entry, vertexConsumer, fVal4, fVal8, fVal6, fVal4, fVal8, fVal9, fVal4, fVal5, fVal9, fVal4, fVal5, fVal6, fVal, fVal2, fVal3, j);
         this.apply(entry, vertexConsumer, fVal7, fVal8, fVal9, fVal7, fVal8, fVal6, fVal7, fVal5, fVal6, fVal7, fVal5, fVal9, fVal, fVal2, fVal3, j);
         this.apply(entry, vertexConsumer, fVal4, fVal8, fVal9, fVal7, fVal8, fVal9, fVal7, fVal8, fVal6, fVal4, fVal8, fVal6, fVal, fVal2, fVal3, j);
         this.apply(entry, vertexConsumer, fVal4, fVal5, fVal6, fVal7, fVal5, fVal6, fVal7, fVal5, fVal9, fVal4, fVal5, fVal9, fVal, fVal2, fVal3, j);
      }

      if (bl2) {
         this.apply(entry, vertexConsumer2, fVal4, fVal5, fVal6, fVal7, fVal5, fVal6, fVal, fVal2, fVal3, 1.0F);
         this.apply(entry, vertexConsumer2, fVal7, fVal5, fVal6, fVal7, fVal5, fVal9, fVal, fVal2, fVal3, 1.0F);
         this.apply(entry, vertexConsumer2, fVal7, fVal5, fVal9, fVal4, fVal5, fVal9, fVal, fVal2, fVal3, 1.0F);
         this.apply(entry, vertexConsumer2, fVal4, fVal5, fVal9, fVal4, fVal5, fVal6, fVal, fVal2, fVal3, 1.0F);
         this.apply(entry, vertexConsumer2, fVal4, fVal8, fVal6, fVal7, fVal8, fVal6, fVal, fVal2, fVal3, 1.0F);
         this.apply(entry, vertexConsumer2, fVal7, fVal8, fVal6, fVal7, fVal8, fVal9, fVal, fVal2, fVal3, 1.0F);
         this.apply(entry, vertexConsumer2, fVal7, fVal8, fVal9, fVal4, fVal8, fVal9, fVal, fVal2, fVal3, 1.0F);
         this.apply(entry, vertexConsumer2, fVal4, fVal8, fVal9, fVal4, fVal8, fVal6, fVal, fVal2, fVal3, 1.0F);
         this.apply(entry, vertexConsumer2, fVal4, fVal5, fVal6, fVal4, fVal8, fVal6, fVal, fVal2, fVal3, 1.0F);
         this.apply(entry, vertexConsumer2, fVal7, fVal5, fVal6, fVal7, fVal8, fVal6, fVal, fVal2, fVal3, 1.0F);
         this.apply(entry, vertexConsumer2, fVal7, fVal5, fVal9, fVal7, fVal8, fVal9, fVal, fVal2, fVal3, 1.0F);
         this.apply(entry, vertexConsumer2, fVal4, fVal5, fVal9, fVal4, fVal8, fVal9, fVal, fVal2, fVal3, 1.0F);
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
      float o,
      float p,
      float q,
      float r,
      float s,
      float t,
      float u
   ) {
      vertexConsumer.vertex(entry, f, g, h).color(r, s, t, u);
      vertexConsumer.vertex(entry, i, j, k).color(r, s, t, u);
      vertexConsumer.vertex(entry, l, m, n).color(r, s, t, u);
      vertexConsumer.vertex(entry, o, p, q).color(r, s, t, u);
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

   public enum Mode {
      REF("Deepslate", -7693400),
      REFAlt("Rotated Deepslate", -10040065),
      REFNext("Cobbled Deepslate", -5723968),
      REFMain("Pistons", -4944672),
      REFSub("Piston Heads", -8363840),
      REFExtra("Beehives", -9882),
      REFCore("Sweet Berries", -25432),
      REFAux("Dripstone", -3358808),
      REF_8("Light Sources", -120),
      REF_9("Vines", -11154347),
      REF_10("1x1 Shafts", -43708),
      REF_11("Covered Shafts", -21948),
      REF_12("Dig Downs", -50340),
      REF_13("Veins", -2968436);

      public final String text;
      public final int count;

      Mode(String string2, int j) {
         this.text = string2;
         this.count = j;
      }
   }

   public static class Part {
      public final int count;
      public final int countAlt;
      public final int countNext;
      public final int countMain;
      public final boolean flag;

      public Part(int i, int j, int k, int l, boolean bl) {
         this.count = i;
         this.countAlt = j;
         this.countNext = k;
         this.countMain = l;
         this.flag = bl;
      }
   }

   public static final class Part2 {
      public int count;
      public int countAlt;
      public int countNext;
      public int countMain;
      public int countSub;
      public int countExtra;
      public final boolean flag;

      public Part2(int i, int j, int k, int l, boolean bl) {
         this.count = this.countAlt = i;
         this.countNext = this.countMain = k;
         this.countSub = j;
         this.countExtra = l;
         this.flag = bl;
      }

      public double getDouble() {
         return (this.count + this.countAlt + 1) / 2.0;
      }

      public double getDoubleAlt() {
         return (this.countNext + this.countMain + 1) / 2.0;
      }

      public boolean matches(int i, int j) {
         return i >= this.count && i <= this.countAlt && j >= this.countNext && j <= this.countMain;
      }
   }
}
