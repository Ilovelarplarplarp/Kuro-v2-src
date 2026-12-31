package kuro.input;

import kuro.mixin.PlayerInventoryAccessor;
import kuro.module.registry.RegistryComponent4;
import kuro.render.gui.GuiComponent12;
import kuro.ui.bind.BindComponent;
import kuro.ui.bind.BindComponent2;
import kuro.ui.bind.BindComponent3;
import kuro.ui.bind.BindComponent4;
import kuro.ui.bind.BindComponent5;
import kuro.ui.bind.BindComponent6;
import net.minecraft.block.AbstractFurnaceBlock;
import net.minecraft.block.AnvilBlock;
import net.minecraft.block.BarrelBlock;
import net.minecraft.block.BeaconBlock;
import net.minecraft.block.BedBlock;
import net.minecraft.block.BellBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.BrewingStandBlock;
import net.minecraft.block.ButtonBlock;
import net.minecraft.block.CakeBlock;
import net.minecraft.block.CartographyTableBlock;
import net.minecraft.block.ChestBlock;
import net.minecraft.block.ComparatorBlock;
import net.minecraft.block.CraftingTableBlock;
import net.minecraft.block.DaylightDetectorBlock;
import net.minecraft.block.DispenserBlock;
import net.minecraft.block.DoorBlock;
import net.minecraft.block.DropperBlock;
import net.minecraft.block.EnchantingTableBlock;
import net.minecraft.block.EnderChestBlock;
import net.minecraft.block.FenceGateBlock;
import net.minecraft.block.GrindstoneBlock;
import net.minecraft.block.HopperBlock;
import net.minecraft.block.JukeboxBlock;
import net.minecraft.block.LecternBlock;
import net.minecraft.block.LeverBlock;
import net.minecraft.block.LoomBlock;
import net.minecraft.block.NoteBlock;
import net.minecraft.block.RepeaterBlock;
import net.minecraft.block.RespawnAnchorBlock;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.block.SmithingTableBlock;
import net.minecraft.block.StonecutterBlock;
import net.minecraft.block.TrapdoorBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.MaceItem;
import net.minecraft.network.packet.c2s.play.PlayerInputC2SPacket;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

public final class InputComponent7 {
   public static final MinecraftClient JW = MinecraftClient.getInstance();
   public static final InputComponent9 JX = new InputComponent9();

   public static InputComponent9 get() {
      return JX;
   }

   public static void apply(boolean bl) {
      if (JW.player != null) {
         PlayerInput playerInput2 = JW.player.input != null && JW.player.input.playerInput != null ? JW.player.input.playerInput : PlayerInput.DEFAULT;
         PlayerInput playerInput3 = new PlayerInput(playerInput2.forward(), playerInput2.backward(), playerInput2.left(), playerInput2.right(), playerInput2.jump(), bl, playerInput2.sprint());
         GuiComponent12.apply(new PlayerInputC2SPacket(playerInput3));
      }
   }

   public static BindComponent5 computeExtra(RegistryComponent4 arg) {
      return new BindComponent5(arg);
   }

   public static BindComponent3 computeNext(RegistryComponent4 arg) {
      return new BindComponent3(arg);
   }

   public static BindComponent2 computeMain(RegistryComponent4 arg) {
      return new BindComponent2(arg);
   }

   public static BindComponent6 compute(RegistryComponent4 arg) {
      return new BindComponent6(arg);
   }

   public static BindComponent6 computeCore(RegistryComponent4 arg) {
      return new BindComponent6(arg);
   }

   public static BindComponent4 computeAlt(RegistryComponent4 arg) {
      return new BindComponent4(arg);
   }

   public static BindComponent computeSub(RegistryComponent4 arg) {
      return new BindComponent(arg);
   }

   public static boolean matches(LivingEntity livingEntity, float f) {
      return computeExtra(null).compute(livingEntity).compute(f).check();
   }

   public static boolean matches(Vec3d vec3d, float f) {
      return computeExtra(null).compute(vec3d).compute(f).check();
   }

   public static boolean matches(BlockPos blockPos, Item item, float f) {
      return computeNext(null).compute(blockPos).compute(item).compute(f).check();
   }

   public static boolean matches(BlockPos blockPos, float f) {
      return compute(null).compute(blockPos).compute(f).check();
   }

   public static boolean matchesAlt(LivingEntity livingEntity, float f) {
      return computeMain(null).compute(livingEntity).compute(f).check();
   }

   public static boolean matches(float f) {
      return computeSub(null).compute(f).check();
   }

   public static int computeInt(Item item) {
      if (JW.player == null) {
         return -1;
      }

      for (int num = 0; num < 9; num++) {
         if (JW.player.getInventory().getStack(num).isOf(item)) {
            return num;
         }
      }

      return -1;
   }

   public static int getIntNext() {
      if (JW.player == null) {
         return -1;
      }

      for (int num = 0; num < 9; num++) {
         if (JW.player.getInventory().getStack(num).isIn(ItemTags.AXES)) {
            return num;
         }
      }

      return -1;
   }

   public static int getInt() {
      if (JW.player == null) {
         return -1;
      }

      int num = -1;
      float fVal = -1.0F;

      for (int num2 = 0; num2 < 9; num2++) {
         ItemStack stack = JW.player.getInventory().getStack(num2);
         Item item2 = stack.getItem();
         if (stack.isIn(ItemTags.SWORDS) || stack.isIn(ItemTags.AXES) || item2 instanceof MaceItem) {
            float fVal2 = 4.0F;
            if (item2 instanceof MaceItem) {
               fVal2 = 10.0F;
            } else if (item2 == Items.NETHERITE_SWORD) {
               fVal2 = 8.0F;
            } else if (item2 == Items.DIAMOND_SWORD) {
               fVal2 = 7.0F;
            } else if (stack.isIn(ItemTags.AXES)) {
               fVal2 = 6.0F;
            }

            if (fVal2 > fVal) {
               fVal = fVal2;
               num = num2;
            }
         }
      }

      return num;
   }

   public static float computeFloat(ClientPlayerEntity clientPlayerEntity, int i) {
      if (clientPlayerEntity != null && i >= 0 && i <= 8) {
         int num = GuiComponent12.getInt();
         if (num == i) {
            return clientPlayerEntity.getAttackCooldownProgress(0.0F);
         }

         PlayerInventoryAccessor playerInventoryAccessor = (PlayerInventoryAccessor)clientPlayerEntity.getInventory();
         playerInventoryAccessor.setSelected(i);

         try {
            return clientPlayerEntity.getAttackCooldownProgress(0.0F);
         } finally {
            playerInventoryAccessor.setSelected(num);
         }
      } else {
         return 0.0F;
      }
   }

   public static int getIntAlt() {
      if (JW.player == null) {
         return -1;
      }

      int num = -1;
      float fVal = -1.0F;

      for (int num2 = 0; num2 < 9; num2++) {
         ItemStack stack = JW.player.getInventory().getStack(num2);
         Item item2 = stack.getItem();
         if (stack.isIn(ItemTags.SWORDS) || stack.isIn(ItemTags.AXES)) {
            float fVal2 = 5.0F;
            if (item2 == Items.NETHERITE_SWORD) {
               fVal2 = 8.0F;
            } else if (item2 == Items.DIAMOND_SWORD) {
               fVal2 = 7.0F;
            } else if (stack.isIn(ItemTags.AXES)) {
               fVal2 = 6.0F;
            }

            if (fVal2 > fVal) {
               fVal = fVal2;
               num = num2;
            }
         }
      }

      return num;
   }

   public static int computeInt(BlockState blockState) {
      if (JW.player == null) {
         return -1;
      }

      int num = -1;
      float fVal = 1.0F;

      for (int num2 = 0; num2 < 9; num2++) {
         ItemStack stack = JW.player.getInventory().getStack(num2);
         float fVal2 = stack.getMiningSpeedMultiplier(blockState);
         if (fVal2 > fVal) {
            fVal = fVal2;
            num = num2;
         }
      }

      return num;
   }

   public static boolean matches(BlockState blockState) {
      Block block2 = blockState.getBlock();
      return block2 == Blocks.FIRE
         || block2 == Blocks.SOUL_FIRE
         || block2 == Blocks.SHORT_GRASS
         || block2 == Blocks.TALL_GRASS
         || block2 == Blocks.SEAGRASS
         || block2 == Blocks.SNOW
         || block2 == Blocks.WATER
         || blockState.isReplaceable();
   }

   public static boolean matchesAlt(BlockState blockState) {
      Block block2 = blockState.getBlock();
      return block2 instanceof ChestBlock
         || block2 instanceof EnderChestBlock
         || block2 instanceof BarrelBlock
         || block2 instanceof ShulkerBoxBlock
         || block2 instanceof CraftingTableBlock
         || block2 instanceof AbstractFurnaceBlock
         || block2 instanceof AnvilBlock
         || block2 instanceof HopperBlock
         || block2 instanceof DispenserBlock
         || block2 instanceof DropperBlock
         || block2 instanceof EnchantingTableBlock
         || block2 instanceof BrewingStandBlock
         || block2 instanceof BeaconBlock
         || block2 instanceof LoomBlock
         || block2 instanceof CartographyTableBlock
         || block2 instanceof GrindstoneBlock
         || block2 instanceof StonecutterBlock
         || block2 instanceof SmithingTableBlock
         || block2 instanceof LecternBlock
         || block2 instanceof DoorBlock
         || block2 instanceof TrapdoorBlock
         || block2 instanceof FenceGateBlock
         || block2 instanceof LeverBlock
         || block2 instanceof ButtonBlock
         || block2 instanceof NoteBlock
         || block2 instanceof RepeaterBlock
         || block2 instanceof ComparatorBlock
         || block2 instanceof DaylightDetectorBlock
         || block2 instanceof BedBlock
         || block2 instanceof RespawnAnchorBlock
         || block2 instanceof BellBlock
         || block2 instanceof JukeboxBlock
         || block2 instanceof CakeBlock;
   }
}
