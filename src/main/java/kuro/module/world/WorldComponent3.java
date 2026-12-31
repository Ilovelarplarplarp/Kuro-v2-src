package kuro.module.world;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import kuro.core.cfg.CfgComponent22;
import kuro.core.cfg.CfgComponent9;
import kuro.event.KuroEvent3;
import kuro.event.KuroEvent5;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gui.GuiComponent18;
import net.minecraft.block.BlockState;
import net.minecraft.block.ChestBlock;
import net.minecraft.block.TrappedChestBlock;
import net.minecraft.block.entity.AbstractFurnaceBlockEntity;
import net.minecraft.block.entity.BarrelBlockEntity;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BrewingStandBlockEntity;
import net.minecraft.block.entity.ChestBlockEntity;
import net.minecraft.block.entity.CrafterBlockEntity;
import net.minecraft.block.entity.DispenserBlockEntity;
import net.minecraft.block.entity.EnderChestBlockEntity;
import net.minecraft.block.entity.HopperBlockEntity;
import net.minecraft.block.entity.MobSpawnerBlockEntity;
import net.minecraft.block.entity.ShulkerBoxBlockEntity;
import net.minecraft.block.entity.TrialSpawnerBlockEntity;
import net.minecraft.block.entity.VaultBlockEntity;
import net.minecraft.block.enums.ChestType;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.CreativeInventoryScreen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.vehicle.ChestMinecartEntity;
import net.minecraft.util.DyeColor;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.chunk.ChunkStatus;
import net.minecraft.world.chunk.WorldChunk;

public class WorldComponent3 extends RegistryComponent4 {
   public static final int[] COUNTARRAY = new int[]{
      16383998, 16351261, 13061821, 3847130, 16701501, 8439583, 15961002, 4673362, 10329495, 1481884, 8991416, 3949738, 8606770, 6192150, 11546150, 1908001
   };
   public final kuro.core.world.WorldComponent12 ref = new kuro.core.world.WorldComponent12(
      "Shape", "Outline, filled sides, or both", "Both", List.of("Lines", "Sides", "Both")
   );
   public final kuro.core.world.WorldComponent10 refAlt = new kuro.core.world.WorldComponent10(
      "Fill Opacity", "How strong the side tint is", 0.14, 0.04, 0.6, 0.02
   );
   public final kuro.core.world.WorldComponent10 refNext = new kuro.core.world.WorldComponent10("Line Width", "Thickness of the box edges", 1.0, 0.5, 4.0, 0.25);
   public final kuro.core.world.WorldComponent10 refMain = new kuro.core.world.WorldComponent10(
      "Fade Distance", "Boxes fade out when you get this close (0 = never)", 4.0, 0.0, 16.0, 0.5
   );
   public final kuro.core.world.WorldComponent12 refSub = new kuro.core.world.WorldComponent12(
      "Opened", "What to do with containers you already opened", "Dim", List.of("Show", "Dim", "Hide")
   );
   public final kuro.core.world.WorldComponent6 refExtra = new kuro.core.world.WorldComponent6("Opened Color", "Colour for opened containers", -10789274);
   public final kuro.core.world.WorldComponent8 refCore = new kuro.core.world.WorldComponent8("Shulker Dye", "Colour shulkers by their dye", true);
   public final kuro.core.world.WorldComponent8 refAux = new kuro.core.world.WorldComponent8("Tracers", "Lines from your crosshair", false);
   public final kuro.core.world.WorldComponent10 ref_8 = new kuro.core.world.WorldComponent10("Range", "How far to look", 96.0, 8.0, 256.0, 8.0);
   public final kuro.core.world.WorldComponent8[] refArray = new kuro.core.world.WorldComponent8[WorldComponent3.Mode.values().length];
   public final kuro.core.world.WorldComponent6[] refArrayAlt = new kuro.core.world.WorldComponent6[WorldComponent3.Mode.values().length];
   public final Set<Object> set = Collections.newSetFromMap(new WeakHashMap<>());
   public volatile WorldComponent3.Entry3 ref_9;
   public ClientWorld clientWorld;
   public Screen screen;
   public WorldComponent3.Entry ref_10;
   public int count;

   public WorldComponent3() {
      super("StorageESP", "Boxes around chests and other storage through walls", RegistryMode.REFMain);
      this.apply(this.ref, this.refAlt, this.refNext, this.refMain, this.refSub, this.refExtra, this.refCore, this.refAux, this.ref_8);
      this.ref_8.computeAlt(double_ -> this.count = 0);
      this.refSub.computeAlt(string -> this.count = 0);
      this.refExtra.computeAlt(integer -> this.count = 0);
      this.refCore.computeAlt(boolean_ -> this.count = 0);
      this.refAlt.compute(() -> !this.ref.matches("Lines"));
      this.refNext.compute(() -> !this.ref.matches("Sides"));
      this.refExtra.compute(() -> this.refSub.matches("Dim"));

      for (WorldComponent3.Mode mode : WorldComponent3.Mode.values()) {
         boolean flag2 = mode != WorldComponent3.Mode.REFCore && mode != WorldComponent3.Mode.REFAux;
         this.refArray[mode.ordinal()] = new kuro.core.world.WorldComponent8(mode.text, "", flag2);
         this.refArray[mode.ordinal()].computeAlt(boolean_ -> this.count = 0);
         this.apply(this.refArray[mode.ordinal()]);
      }

      for (WorldComponent3.Mode mode2 : WorldComponent3.Mode.values()) {
         kuro.core.world.WorldComponent8 worldComponent8 = this.refArray[mode2.ordinal()];
         this.refArrayAlt[mode2.ordinal()] = new kuro.core.world.WorldComponent6(mode2.text + " Color", "", mode2.count);
         this.refArrayAlt[mode2.ordinal()].computeAlt(integer -> this.count = 0);
         this.refArrayAlt[mode2.ordinal()].compute(worldComponent8::getBoolean);
         this.apply(this.refArrayAlt[mode2.ordinal()]);
      }
   }

   public List<WorldComponent3.Entry2> getList() {
      WorldComponent3.Entry3 entry3 = this.ref_9;
      return entry3 != null && entry3.clientWorldAlt() == this.mc.world ? entry3.listAlt() : List.of();
   }

   public boolean check() {
      return !this.ref.matches("Sides");
   }

   public float getFloat() {
      return this.ref.matches("Lines") ? 0.0F : this.refAlt.getFloat();
   }

   @Override
   public void updateAlt() {
      this.ref_9 = null;
      this.screen = null;
      this.ref_10 = null;
      this.count = 0;
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (arg.checkNext()) {
         if (this.mc.world != this.clientWorld) {
            this.clientWorld = this.mc.world;
            this.set.clear();
            this.ref_9 = null;
            this.screen = null;
            this.count = 0;
         }

         if (this.mc.player != null && this.mc.world != null) {
            this.updateMain();
            if (--this.count <= 0) {
               this.count = 5;
               this.updateNext();
            }
         }
      }
   }

   @KuroEvent6(get = KuroEvent3.REFSub)
   public void apply(CfgComponent22 arg) {
      this.ref_10 = null;
      if (this.mc.world != null) {
         HitResult hitResult = this.mc.crosshairTarget;
         Object obj2 = null;
         if (hitResult instanceof BlockHitResult blockHitResult && hitResult.getType() == Type.BLOCK) {
            BlockEntity blockEntity2 = this.mc.world.getBlockEntity(blockHitResult.getBlockPos());
            if (blockEntity2 != null && this.compute(blockEntity2) != null) {
               obj2 = blockEntity2;
            }
         } else if (hitResult instanceof EntityHitResult entityHitResult && entityHitResult.getEntity() instanceof ChestMinecartEntity chestMinecartEntity) {
            obj2 = chestMinecartEntity;
         }

         if (obj2 != null) {
            this.ref_10 = new WorldComponent3.Entry(this.mc.world, obj2, KuroEvent5.getLongAlt());
         }
      }
   }

   public void updateMain() {
      Screen screen2 = GuiComponent18.getScreen();
      if (screen2 != this.screen) {
         this.screen = screen2;
         WorldComponent3.Entry mapEntry = this.ref_10;
         this.ref_10 = null;
         if (mapEntry != null
            && mapEntry.clientWorldAlt() == this.mc.world
            && KuroEvent5.getLongAlt() - mapEntry.longValAlt() <= 100L
            && screen2 instanceof HandledScreen
            && !(screen2 instanceof InventoryScreen)
            && !(screen2 instanceof CreativeInventoryScreen)) {
            this.set.add(mapEntry.objAlt());
            if (mapEntry.objAlt() instanceof ChestBlockEntity chestBlockEntity2) {
               BlockEntity blockEntity2 = this.computeBlockEntity(chestBlockEntity2);
               if (blockEntity2 != null) {
                  this.set.add(blockEntity2);
               }
            }

            this.count = 0;
         }
      }
   }

   public void updateNext() {
      ArrayList list2 = new ArrayList();
      HashSet set2 = new HashSet();
      int num = (int)Math.ceil(this.ref_8.getDoubleMain() / 16.0);
      BlockPos blockPos2 = this.mc.player.getBlockPos();
      int num2 = blockPos2.getX() >> 4;
      int num3 = blockPos2.getZ() >> 4;
      double dVal = this.ref_8.getDoubleMain() * this.ref_8.getDoubleMain();
      Vec3d vec = this.mc.player.getEyePos();
      String str = this.refSub.getTextMain();

      for (int num4 = num2 - num; num4 <= num2 + num; num4++) {
         for (int num5 = num3 - num; num5 <= num3 + num; num5++) {
            WorldChunk worldChunk = this.mc.world.getChunkManager().getChunk(num4, num5, ChunkStatus.FULL, false);
            if (worldChunk != null) {
               for (BlockEntity blockEntity2 : worldChunk.getBlockEntities().values()) {
                  WorldComponent3.Mode mode = this.compute(blockEntity2);
                  if (mode != null && this.refArray[mode.ordinal()].getBoolean()) {
                     BlockPos blockPos3 = blockEntity2.getPos();
                     if (!set2.contains(blockPos3.asLong()) && !(vec.squaredDistanceTo(Vec3d.ofCenter(blockPos3)) > dVal)) {
                        BlockState state = blockEntity2.getCachedState();
                        Box box2 = this.computeBox(state, blockPos3);
                        boolean flag2 = this.set.contains(blockEntity2);
                        if (blockEntity2 instanceof ChestBlockEntity chestBlockEntity2) {
                           BlockEntity blockEntity3 = this.computeBlockEntity(chestBlockEntity2);
                           if (blockEntity3 != null) {
                              BlockPos blockPos4 = blockEntity3.getPos();
                              set2.add(blockPos4.asLong());
                              box2 = box2.union(this.computeBox(blockEntity3.getCachedState(), blockPos4));
                              flag2 |= this.set.contains(blockEntity3);
                           }
                        }

                        if (!flag2 || !str.equals("Hide")) {
                           int num6 = flag2 && str.equals("Dim") ? this.refExtra.getInteger() : this.computeInt(mode, blockEntity2);
                           list2.add(new WorldComponent3.Entry2(box2, num6 | 0xFF000000, flag2));
                        }
                     }
                  }
               }
            }
         }
      }

      if (this.refArray[WorldComponent3.Mode.REF_8.ordinal()].getBoolean()) {
         int num7 = this.refArrayAlt[WorldComponent3.Mode.REF_8.ordinal()].getInteger() | 0xFF000000;

         for (Entity entity2 : this.mc.world.getEntities()) {
            if (entity2 instanceof ChestMinecartEntity && !(entity2.squaredDistanceTo(vec) > dVal)) {
               boolean flag3 = this.set.contains(entity2);
               if (!flag3 || !str.equals("Hide")) {
                  int num8 = flag3 && str.equals("Dim") ? this.refExtra.getInteger() : num7;
                  list2.add(new WorldComponent3.Entry2(entity2.getBoundingBox(), num8 | 0xFF000000, flag3));
               }
            }
         }
      }

      this.ref_9 = new WorldComponent3.Entry3(this.mc.world, List.copyOf(list2));
   }

   public BlockEntity computeBlockEntity(ChestBlockEntity chestBlockEntity) {
      BlockState state = chestBlockEntity.getCachedState();
      if (!(state.getBlock() instanceof ChestBlock)) {
         return null;
      }

      ChestType chestType = (ChestType)state.get(ChestBlock.CHEST_TYPE);
      if (chestType == ChestType.SINGLE) {
         return null;
      }

      BlockPos blockPos2 = chestBlockEntity.getPos().offset(ChestBlock.getFacing(state));
      if (this.mc.world.getBlockEntity(blockPos2) instanceof ChestBlockEntity chestBlockEntity2) {
         BlockState state2 = chestBlockEntity2.getCachedState();
         if (state2.isOf(state.getBlock()) && state2.get(ChestBlock.CHEST_TYPE) != ChestType.SINGLE && state2.get(ChestBlock.CHEST_TYPE) != chestType) {
            return blockPos2.offset(ChestBlock.getFacing(state2)).equals(chestBlockEntity.getPos()) ? chestBlockEntity2 : null;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public Box computeBox(BlockState blockState, BlockPos blockPos) {
      VoxelShape voxelShape = blockState.getOutlineShape(this.mc.world, blockPos);
      Box box2 = voxelShape.isEmpty() ? new Box(0.0, 0.0, 0.0, 1.0, 1.0, 1.0) : voxelShape.getBoundingBox();
      return box2.offset(blockPos);
   }

   public float computeFloat(Box box, Vec3d vec3d) {
      double dVal = this.refMain.getDoubleMain();
      if (dVal <= 0.0) {
         return 1.0F;
      }

      double dVal2 = Math.sqrt(box.squaredMagnitude(vec3d));
      return (float)Math.max(0.12, Math.min(1.0, dVal2 / dVal));
   }

   public int computeInt(WorldComponent3.Mode arg, BlockEntity blockEntity) {
      if (arg == WorldComponent3.Mode.REFMain && this.refCore.getBoolean() && blockEntity instanceof ShulkerBoxBlockEntity shulkerBoxBlockEntity) {
         DyeColor dyeColor = shulkerBoxBlockEntity.getColor();
         if (dyeColor != null) {
            return dyeColor.getEntityColor();
         }
      }

      return this.refArrayAlt[arg.ordinal()].getInteger();
   }

   public WorldComponent3.Mode compute(BlockEntity blockEntity) {
      if (blockEntity instanceof ChestBlockEntity) {
         return blockEntity.getCachedState().getBlock() instanceof TrappedChestBlock ? WorldComponent3.Mode.REFAlt : WorldComponent3.Mode.REF;
      } else if (blockEntity instanceof EnderChestBlockEntity) {
         return WorldComponent3.Mode.REFNext;
      } else if (blockEntity instanceof ShulkerBoxBlockEntity) {
         return WorldComponent3.Mode.REFMain;
      } else if (blockEntity instanceof BarrelBlockEntity) {
         return WorldComponent3.Mode.REFSub;
      } else if (blockEntity instanceof MobSpawnerBlockEntity || blockEntity instanceof TrialSpawnerBlockEntity || blockEntity instanceof VaultBlockEntity) {
         return WorldComponent3.Mode.REFExtra;
      } else if (blockEntity instanceof HopperBlockEntity || blockEntity instanceof DispenserBlockEntity || blockEntity instanceof CrafterBlockEntity) {
         return WorldComponent3.Mode.REFCore;
      } else {
         return !(blockEntity instanceof AbstractFurnaceBlockEntity) && !(blockEntity instanceof BrewingStandBlockEntity) ? null : WorldComponent3.Mode.REFAux;
      }
   }

   public record Entry(ClientWorld clientWorld, Object obj, long longVal) {

      public ClientWorld clientWorldAlt() {
         return this.clientWorld;
      }

      public Object objAlt() {
         return this.obj;
      }

      public long longValAlt() {
         return this.longVal;
      }
   }

   public record Entry2(Box box, int count, boolean flag) {

      public Box boxAlt() {
         return this.box;
      }

      public int countAlt() {
         return this.count;
      }

      public boolean flagAlt() {
         return this.flag;
      }
   }

   public record Entry3(ClientWorld clientWorld, List<WorldComponent3.Entry2> list) {

      public ClientWorld clientWorldAlt() {
         return this.clientWorld;
      }

      public List<WorldComponent3.Entry2> listAlt() {
         return this.list;
      }
   }

   public enum Mode {
      REF("Chests", -2518993),
      REFAlt("Trapped Chests", -2596305),
      REFNext("Ender Chests", -13652330),
      REFMain("Shulkers", -6526038),
      REFSub("Barrels", -6657478),
      REFExtra("Spawners", -11765610),
      REFCore("Hoppers & Droppers", -8750462),
      REFAux("Furnaces", -7434610),
      REF_8("Chest Carts", -2518993);

      public final String text;
      public final int count;

      Mode(String string2, int j) {
         this.text = string2;
         this.count = j;
      }
   }
}
