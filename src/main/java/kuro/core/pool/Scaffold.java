package kuro.core.pool;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import kuro.core.cfg.CfgComponent11;
import kuro.core.cfg.CfgComponent13;
import kuro.core.cfg.CfgComponent16;
import kuro.core.cfg.CfgComponent2;
import kuro.core.cfg.CfgComponent3;
import kuro.core.cfg.CfgComponent9;
import kuro.core.data.DataComponent;
import kuro.core.data.DataComponent10;
import kuro.core.data.DataComponent11;
import kuro.core.data.DataComponent12;
import kuro.core.data.DataComponent13;
import kuro.core.data.DataComponent14;
import kuro.core.data.DataComponent15;
import kuro.core.data.DataComponent16;
import kuro.core.data.DataComponent17;
import kuro.core.data.DataComponent18;
import kuro.core.data.DataComponent19;
import kuro.core.data.DataComponent2;
import kuro.core.data.DataComponent3;
import kuro.core.data.DataComponent4;
import kuro.core.data.DataComponent5;
import kuro.core.data.DataComponent7;
import kuro.core.data.DataComponent8;
import kuro.core.data.DataComponent9;
import kuro.core.select.SelectComponent;
import kuro.core.tween.TweenComponent;
import kuro.core.world.WorldComponent6;
import kuro.event.KuroEvent6;
import kuro.input.InputComponent17;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gui.DebugModule;
import kuro.render.gui.GuiComponent18;
import kuro.render.gui.GuiComponent3;
import kuro.ui.screen.RegionmapModule;
import kuro.ui.widget.WidgetComponent4;
import kuro.ui.widget.WidgetComponent6;
import net.minecraft.block.AnvilBlock;
import net.minecraft.block.BarrelBlock;
import net.minecraft.block.BeaconBlock;
import net.minecraft.block.BedBlock;
import net.minecraft.block.BellBlock;
import net.minecraft.block.BlastFurnaceBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.BrewingStandBlock;
import net.minecraft.block.ButtonBlock;
import net.minecraft.block.CakeBlock;
import net.minecraft.block.CandleCakeBlock;
import net.minecraft.block.CarpetBlock;
import net.minecraft.block.CartographyTableBlock;
import net.minecraft.block.ChainBlock;
import net.minecraft.block.ChestBlock;
import net.minecraft.block.CobwebBlock;
import net.minecraft.block.CommandBlock;
import net.minecraft.block.ComparatorBlock;
import net.minecraft.block.CrafterBlock;
import net.minecraft.block.CraftingTableBlock;
import net.minecraft.block.DetectorRailBlock;
import net.minecraft.block.DispenserBlock;
import net.minecraft.block.DoorBlock;
import net.minecraft.block.DragonEggBlock;
import net.minecraft.block.EnchantingTableBlock;
import net.minecraft.block.EnderChestBlock;
import net.minecraft.block.FallingBlock;
import net.minecraft.block.FenceBlock;
import net.minecraft.block.FenceGateBlock;
import net.minecraft.block.FurnaceBlock;
import net.minecraft.block.GrindstoneBlock;
import net.minecraft.block.HangingSignBlock;
import net.minecraft.block.HopperBlock;
import net.minecraft.block.JigsawBlock;
import net.minecraft.block.LadderBlock;
import net.minecraft.block.LeverBlock;
import net.minecraft.block.LoomBlock;
import net.minecraft.block.MushroomBlock;
import net.minecraft.block.NoteBlock;
import net.minecraft.block.PoweredRailBlock;
import net.minecraft.block.PressurePlateBlock;
import net.minecraft.block.RailBlock;
import net.minecraft.block.RepeaterBlock;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.block.SignBlock;
import net.minecraft.block.SlabBlock;
import net.minecraft.block.SmokerBlock;
import net.minecraft.block.SnowBlock;
import net.minecraft.block.StairsBlock;
import net.minecraft.block.StonecutterBlock;
import net.minecraft.block.StructureBlock;
import net.minecraft.block.TrapdoorBlock;
import net.minecraft.block.WallBlock;
import net.minecraft.block.WallHangingSignBlock;
import net.minecraft.block.WallSignBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.input.Input;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.InputUtil.Key;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.PlayerHeadItem;
import net.minecraft.network.packet.s2c.play.InventoryS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerActionResponseS2CPacket;
import net.minecraft.network.packet.s2c.play.ScreenHandlerSlotUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.SetPlayerInventoryS2CPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.util.math.Direction.Axis;
import net.minecraft.util.shape.VoxelShape;

public class Scaffold extends RegistryComponent4 {
   public static final MinecraftClient MC = MinecraftClient.getInstance();
   public static final double VALUE = 1.35;
   public static final double VALUEAlt = 0.24;
   public static final double VALUENext = 0.32;
   public static final float AMOUNT = 45.0F;
   public static final float AMOUNTAlt = 0.01F;
   public static final int COUNT = 8;
   public static final double VALUEMain = 0.055;
   public static final double VALUESub = 0.03;
   public static final float AMOUNTNext = 1.25F;
   public static final float AMOUNTMain = 0.08F;
   public static final int COUNTAlt = 6;
   public static final int COUNTNext = 3;
   public static final int COUNTMain = 7;
   public static final double VALUEExtra = 0.12;
   public static final double VALUECore = 4.0;
   public static final double VALUEAux = 0.0625;
   public static final double VALUE_8 = 1.0E-5;
   public static final double VALUE_9 = 0.3;
   public static final double VALUE_10 = 0.42;
   public static final double VALUE_11 = 0.12;
   public static final double VALUE_12 = 0.3;
   public static final double VALUE_13 = 0.24;
   public static final double VALUE_14 = 0.35;
   public static final boolean[] FLAGARRAY = new boolean[]{true, false};
   public static final int COUNTSub = 16;
   public static final float AMOUNTSub = 15.0F;
   public static final double VALUE_15 = 0.5;
   public static final float AMOUNTExtra = 0.2F;
   public static final float AMOUNTCore = 65.0F;
   public static final float AMOUNTAux = 3.0F;
   public static final DataComponent5 REF = new DataComponent5("Mode", new String[]{"Normal", "Telly"}, "Normal");
   public static final DataComponent5 REFAlt = new DataComponent5("Swing Order Mode", new String[]{"Normal", "Packet"}, "Packet");
   public static final DataComponent9 REFNext = new DataComponent9("Tower", true);
   public static final DataComponent9 REFMain = new DataComponent9("Tower Center", false, REFNext::getBooleanAlt);
   public static final DataComponent5 REFSub = new DataComponent5("Tower When", new String[]{"Always", "Moving", "Standing"}, "Always", REFNext::getBooleanAlt);
   public static final DataComponent5 REFExtra = new DataComponent5("Tower Mode", new String[]{"Vanilla", "NCP", "Hypixel"}, "Vanilla", REFNext::getBooleanAlt);
   public static final DataComponent4 REFCore = new DataComponent4(
      "Tower Speed", 1.0F, 0.1F, 1.0F, () -> REFNext.getBooleanAlt() && REFExtra.getText().equalsIgnoreCase("vanilla")
   );
   public static final DataComponent5 REFAux = new DataComponent5("Telly Mode", new String[]{"Normal", "Non Upwards"}, "Normal", Scaffold::checkAux);
   public static final DataComponent9 REF_8 = new DataComponent9("Legit Telly Look", true, Scaffold::checkAux);
   public static final DataComponent9 REF_9 = new DataComponent9("Upward Telly", false, Scaffold::checkAux);
   public static final DataComponent19 REF_10 = new DataComponent19("Upward Max Height", 6, 1, 32, "blocks", () -> checkAux() && REF_9.getBooleanAlt());
   public static final DataComponent19 REF_11 = new DataComponent19("Climb Every", 1, 1, 4, "jumps", () -> checkAux() && REF_9.getBooleanAlt());
   public static final DataComponent5 REF_12 = new DataComponent5("Rotation Mode", new String[]{"Math", "Simple", "Backwards", "None"}, "Math");
   public static final DataComponent4 REF_13 = new DataComponent4("Max Rotation Speed", 60.0F, 0.0F, 180.0F, Scaffold::check_14);
   public static final DataComponent4 REF_14 = new DataComponent4("Min Rotation Speed", 40.0F, 0.0F, 180.0F, Scaffold::check_14);
   public static final DataComponent9 REF_15 = new DataComponent9("Jitter", true, Scaffold::check_14);
   public static final DataComponent4 REF_16 = new DataComponent4("Pre Rotation Lead", 1.0F, 0.0F, 5.0F, Scaffold::checkExtra);
   public static final DataComponent9 REF_17 = new DataComponent9(
      "Snap Rotation", false, () -> REF_12.getText().equalsIgnoreCase("math") || REF_12.getText().equalsIgnoreCase("simple")
   );
   public static final DataComponent9 REF_18 = new DataComponent9(
      "No Place when Snapping",
      false,
      () -> (REF_12.getText().equalsIgnoreCase("math") || REF_12.getText().equalsIgnoreCase("simple")) && REF_17.getBooleanAlt()
   );
   public static final DataComponent9 REF_19 = new DataComponent9("No Hit Check", false, Scaffold::check_34);
   public static final DataComponent9 REF_20 = new DataComponent9("Telly After Place No Hit Check", false, Scaffold::checkAlt);
   public static final DataComponent19 REF_21 = new DataComponent19("Search Range", 2, 0, 5, "m");
   public static final DataComponent9 REF_22 = new DataComponent9("KeepY", true);
   public static final DataComponent9 REF_23 = new DataComponent9("KeepY Only Speed", true, REF_22::getBooleanAlt);
   public static final DataComponent9 REF_24 = new DataComponent9("Intelligent Picker", true);
   public static final DataComponent5 REF_25 = new DataComponent5("Edge Safe", new String[]{"None", "Safewalk", "Sneak", "Auto Input Fix"}, "None");
   public static final DataComponent9 REF_26 = new DataComponent9("Down", true);
   public static final DataComponent4 REF_27 = new DataComponent4("Expand", 0.0F, 0.0F, 6.0F).compute(0.1F);
   public static final DataComponent9 REF_28 = new DataComponent9("Block Count", false);
   public static final DataComponent9 REF_29 = new DataComponent9("Block Highlight", true);
   public static final WorldComponent6 REF_30 = new WorldComponent6("Highlight Color", "Block highlight colour", -1184275);
   public static boolean flag;
   public static int count = 0;
   public static final long LONGVAL = 3000L;
   public static final int COUNTExtra = -1;
   public static final int COUNTCore = 40;
   public static final ArrayDeque<Scaffold.Part2> ARRAYDEQUE = new ArrayDeque<>();
   public static boolean flagAlt = false;
   public static boolean flagNext = false;
   public boolean flagMain = false;
   public double value = 0.0;
   public boolean flagSub = false;
   public Integer integer = null;
   public static boolean flagExtra = false;
   public int countAlt = Integer.MIN_VALUE;
   public BlockPos blockPos = null;
   public boolean flagCore = false;
   public boolean flagAux = false;
   public Scaffold.Entry2 ref = null;
   public Scaffold.Mode refAlt = Scaffold.Mode.REF;
   public int countNext = 0;
   public boolean flag_8 = false;
   public boolean flag_9 = false;
   public boolean flag_10 = false;
   public boolean flag_11 = false;
   public boolean flag_12 = false;
   public boolean flag_13 = false;
   public boolean flag_14 = false;
   public long longVal = 0L;
   public float amount = 0.0F;
   public Integer integerAlt = null;
   public Scaffold.Entry2 refNext = null;
   public Vec3d vec3d = null;
   public int countMain = Integer.MIN_VALUE;
   public int countSub = Integer.MIN_VALUE;
   public int countExtra = Integer.MIN_VALUE;
   public float amountAlt = Float.NaN;
   public float amountNext = Float.NaN;
   public float amountMain = 0.0F;
   public final Scaffold.Part3 refMain = new Scaffold.Part3();
   public final Scaffold.Part3 refSub = new Scaffold.Part3();
   public final Direction[] directionArray = new Direction[4];
   public final Direction[] directionArrayAlt = new Direction[6];
   public final ArrayList<BlockPos> list = new ArrayList<>(64);
   public final ArrayList<BlockPos> listAlt = new ArrayList<>(32);
   public final HashSet<BlockPos> set = new HashSet<>(64);
   public static final long LONGVALAlt = 900L;
   public final DataComponent3 refExtra = new DataComponent3(() -> REF_30.getInteger());
   public boolean flag_15 = false;
   public Integer integerNext = null;
   public int countCore = 0;
   public boolean flag_16 = false;
   public boolean flag_17 = false;
   public boolean flag_18 = false;
   public int countAux = 0;
   public boolean flag_19 = false;

   public Scaffold() {
      super("Scaffold", "Automatically places blocks under you while walking or bridging", RegistryMode.REFSub);
      REF_30.compute(() -> REF_29.getBooleanAlt());
      this.apply(
         REF,
         REFAlt,
         REFNext,
         REFMain,
         REFSub,
         REFExtra,
         REFCore,
         REFAux,
         REF_8,
         REF_9,
         REF_10,
         REF_11,
         REF_12,
         REF_13,
         REF_14,
         REF_15,
         REF_16,
         REF_17,
         REF_18,
         REF_19,
         REF_20,
         REF_21,
         REF_22,
         REF_23,
         REF_24,
         REF_25,
         REF_26,
         REF_27,
         REF_28,
         REF_29,
         REF_30
      );
   }

   @KuroEvent6
   public void apply(CfgComponent16 arg) {
      if (arg.get() == CfgComponent16.Mode.REF) {
         if (MC.player != null && MC.world != null) {
            int num = MC.player.age;
            if (num != this.countAlt) {
               this.countAlt = num;
               this.updateSub();
            }

            if (DataComponent18.REF.check()) {
               DataComponent17.updateMain();
               arg.apply(DataComponent18.REF.getFloat());
               arg.applyAlt(DataComponent18.REF.getFloatAlt());
               DataComponent16.count = DataComponent17.getInt();
            } else {
               DataComponent16.count = 0;
            }
         }
      }
   }

   @KuroEvent6
   public void apply(CfgComponent13 arg) {
      if (REF_28.getBooleanAlt() && MC.player != null && MC.getWindow() != null) {
         if (!GuiComponent18.matches(MC) || RegionmapModule.matches(MC)) {
            int num = this.computeInt(2);
            float fVal = MC.getWindow().getScaledWidth() * 0.5F;
            float fVal2 = MC.getWindow().getScaledHeight() * 0.5F + 18.0F;
            int num2 = num < 16 ? -43691 : -1;
            String str = num + " blocks";
            float fVal3 = WidgetComponent6.computeFloat(str, 10.0F) + 20.0F;
            float fVal4 = 22.0F;
            float[] fValArr = RegionmapModule.computeNext("world.scaffold", fVal3, fVal4, fVal - fVal3 / 2.0F, fVal2, false, false);
            WidgetComponent4.apply(fValArr[0], fValArr[1], fVal3, fVal4, 1.0F, 1.0F);
            WidgetComponent6.apply(str, fValArr[0] + fVal3 / 2.0F, fValArr[1] + fVal4 / 2.0F, 10.0F, num < 16 ? num2 : WidgetComponent4.getInt(), 18);
         }
      }
   }

   public int computeInt(int i) {
      return SelectComponent.computeInt(i, false, Scaffold::matches);
   }

   @KuroEvent6
   public void apply(CfgComponent11 arg) {
      if (!REF_29.getBooleanAlt()) {
         this.refExtra.update();
      } else {
         this.refExtra.apply(this);
      }
   }

   @Override
   public void updateAlt() {
      ARRAYDEQUE.clear();
      ClientPlayerEntity player2 = MC.player;
      if (player2 != null && MC.world != null) {
         if (flagAlt) {
            switch (REFExtra.getText().toLowerCase(Locale.ROOT)) {
               case "vanilla":
                  if (this.checkEx()) {
                     DataComponent15.apply(-0.4);
                  }
                  break;
               case "hypixel":
                  this.integer = player2.getBlockPos().getY() - 1;
            }
         }

         if (this.flagMain) {
            DataComponent18.REF.update();
            if (this.integerAlt != null) {
               this.apply(this.integerAlt);
            }
         }
      }

      this.integerAlt = null;
      this.flagMain = false;
      this.value = 0.0;
      flagAlt = false;
      this.flagSub = false;
      flagAlt = false;
      this.integer = null;
      flagNext = false;
      this.blockPos = null;
      this.flagCore = false;
      this.flagAux = false;
      this.updateEx();
      this.refAlt = Scaffold.Mode.REF;
      this.countNext = 0;
      this.flag_8 = false;
      this.flag_9 = false;
      this.flag_10 = false;
      this.flag_11 = false;
      this.flag_12 = false;
      this.flag_13 = false;
      this.update_11();
      applyNext(false);
      this.updateNext();
      DataComponent17.updateSub();
      this.refExtra.update();
   }

   public void updateNext() {
      boolean flag2 = !GuiComponent18.matches(MC);
      MC.options.jumpKey.setPressed(flag2 && checkSub());
      MC.options.sneakKey.setPressed(flag2 && matches(MC.options.sneakKey.getBoundKeyTranslationKey()));
      this.flag_14 = false;
   }

   @Override
   public void update() {
      ARRAYDEQUE.clear();
      DataComponent17.updateNext();
      this.countAlt = Integer.MIN_VALUE;
      ClientPlayerEntity player2 = MC.player;
      if (player2 != null && MC.world != null) {
         this.integer = player2.getBlockPos().getY();
         this.integerNext = null;
         this.countCore = 0;
         int num = DataComponent14.getInt();
         this.integerAlt = num != -1 ? num : player2.getInventory().getSelectedSlot();
         this.blockPos = null;
         this.flagCore = false;
         this.flagAux = false;
         this.updateEx();
         this.refAlt = Scaffold.Mode.REF;
         this.countNext = 0;
         this.flag_8 = false;
         this.flag_9 = false;
         this.flag_10 = false;
         this.flag_11 = player2.isOnGround();
         this.flag_12 = checkNext() && player2.isOnGround() && checkSub();
         this.flag_13 = false;
         this.update_11();
         this.apply(player2.getInventory());
      }
   }

   @KuroEvent6
   public void apply(CfgComponent3 arg) {
      if (MC.player != null && MC.world != null) {
         if (REF_25.getText().equalsIgnoreCase("safewalk") && (!REF_26.getBooleanAlt() || !matches(MC.options.sneakKey.getBoundKeyTranslationKey()))) {
            arg.check();
         }
      }
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (arg.get() == CfgComponent9.Mode.REF) {
         if (MC.player != null && MC.world != null) {
            this.flag_10 = false;
            this.flag_9 = false;
            boolean flag2 = this.check_30();
            if (flag2) {
               this.updateExt();
            }

            if (REF_26.getBooleanAlt()) {
               MC.options.sneakKey.setPressed(false);
            }

            if (flag2 || flagAlt) {
               MC.options.jumpKey.setPressed(false);
               this.flag_14 = true;
            } else if (this.matches_14(MC.player) && !DataComponent16.matches(DataComponent12.class)) {
               MC.options.jumpKey.setPressed(true);
               this.flag_14 = true;
            } else if (this.flag_14) {
               MC.options.jumpKey.setPressed(!GuiComponent18.matches(MC) && checkSub());
               this.flag_14 = false;
            }
         }
      }
   }

   public static void applySub(Input input) {
      Scaffold scaffold = DataComponent16.computeObject(Scaffold.class);
      if (scaffold != null && scaffold.check_36()) {
         scaffold.apply(input);
      }
   }

   public void apply(Input input) {
      ClientPlayerEntity player2 = MC.player;
      if (input != null && player2 != null && MC.world != null && player2.input == input && checkNext()) {
         this.applyMain(player2);
         this.applyAux(player2);
         this.applySub(player2);
         if (!this.matches_11(player2)) {
            if (this.matches_13(player2)) {
               DataComponent.apply(input, false);
            } else {
               boolean flag2 = this.matchesMain(player2);
               boolean flag3 = this.check_25();
               if ((flag2 || flag3) && player2.isSprinting()) {
                  player2.setSprinting(false);
               }

               if (this.checkExt() && count > 0 && !flag2 && !flag3) {
                  DataComponent10.matches(player2, input.playerInput == null ? PlayerInput.DEFAULT : input.playerInput, true);
               }

               if (this.matchesAlt(player2)) {
                  if (!this.matches_15(player2)) {
                     DataComponent.apply(input, false);
                  } else {
                     if (!this.matches(player2, input)) {
                        DataComponent.apply(input, false);
                     }
                  }
               }
            }
         }
      }
   }

   public boolean matches(ClientPlayerEntity clientPlayerEntity, Input input) {
      PlayerInput playerInput2 = input.playerInput == null ? PlayerInput.DEFAULT : input.playerInput;
      if (this.matchesMain(clientPlayerEntity)) {
         return this.matches(clientPlayerEntity, input, playerInput2);
      }

      boolean flag2 = playerInput2.sprint() || clientPlayerEntity.isSprinting();
      if (DataComponent10.matches(clientPlayerEntity, playerInput2, true)) {
         flag2 = true;
      }

      if (!flag2 && !clientPlayerEntity.horizontalCollision) {
         return false;
      }

      DataComponent.apply(input, new PlayerInput(playerInput2.forward(), playerInput2.backward(), playerInput2.left(), playerInput2.right(), true, playerInput2.sneak(), flag2));
      this.flag_10 = true;
      this.flag_8 = false;
      this.flag_9 = false;
      this.update_13();
      return true;
   }

   public boolean matches(ClientPlayerEntity clientPlayerEntity, Input input, PlayerInput playerInput) {
      clientPlayerEntity.setSprinting(false);
      DataComponent.apply(
         input, new PlayerInput(playerInput.forward(), playerInput.backward(), playerInput.left(), playerInput.right(), true, playerInput.sneak(), false)
      );
      this.flag_10 = true;
      this.flag_8 = true;
      this.flag_9 = true;
      this.update_13();
      return true;
   }

   public void applyAlt(ClientPlayerEntity clientPlayerEntity) {
      if (clientPlayerEntity == null || clientPlayerEntity.isOnGround()) {
         this.flag_15 = false;
      }

      if (!checkNext() || clientPlayerEntity == null || this.matches_11(clientPlayerEntity)) {
         this.refAlt = Scaffold.Mode.REF;
      } else if (clientPlayerEntity.isOnGround()) {
         if (this.refAlt != Scaffold.Mode.REF) {
            this.updateCore();
         }

         this.refAlt = Scaffold.Mode.REF;
      } else {
         if (this.refAlt == Scaffold.Mode.REF) {
            this.refAlt = Scaffold.Mode.REFAlt;
         }

         if (this.refAlt == Scaffold.Mode.REFAlt && DataComponent15.count >= 4) {
            this.refAlt = Scaffold.Mode.REFNext;
         }
      }
   }

   public void applyCore(ClientPlayerEntity clientPlayerEntity) {
      if (this.checkExt() && count > 0 && !this.matches_11(clientPlayerEntity)) {
         if (clientPlayerEntity.isOnGround()) {
            this.updateExt();
         }
      } else {
         this.countNext = 0;
         this.flag_8 = false;
         this.flag_9 = false;
      }
   }

   public boolean check_17() {
      ClientPlayerEntity player2 = MC.player;
      if (this.matches_11(player2)) {
         return false;
      } else {
         return this.matchesAlt(player2)
            ? !flagAlt
            : player2 != null && checkNext() && DataComponent15.checkAlt() && count > 0 && DataComponent15.count < 4 && !flagAlt;
      }
   }

   public boolean check_30() {
      return this.matchesAlt(MC.player);
   }

   public boolean matches_15(ClientPlayerEntity clientPlayerEntity) {
      if (this.checkExt() && clientPlayerEntity != null && clientPlayerEntity.isOnGround() && !this.matches_11(clientPlayerEntity)) {
         Vec3d vec = this.getVec3d();
         double dVal = Math.sqrt(vec.x * vec.x + vec.z * vec.z);
         if (dVal <= 1.0E-6) {
            return false;
         }

         double dVal2 = clientPlayerEntity.getX() + vec.x / dVal * 0.5;
         double dVal3 = clientPlayerEntity.getZ() + vec.z / dVal * 0.5;
         int num = clientPlayerEntity.getBlockPos().getY();
         BlockPos blockPos4 = BlockPos.ofFloored(dVal2, num, dVal3);
         if (!matchesAlt(blockPos4)) {
            return false;
         }

         BlockPos blockPos5 = BlockPos.ofFloored(dVal2, computeInt((double)num), dVal3);
         return matchesAlt(blockPos5);
      } else {
         return false;
      }
   }

   public boolean matchesAlt(ClientPlayerEntity clientPlayerEntity) {
      return clientPlayerEntity != null && this.checkExt() && count > 0 && clientPlayerEntity.isOnGround() && !this.matches_11(clientPlayerEntity);
   }

   public boolean matches_11(ClientPlayerEntity clientPlayerEntity) {
      return checkNext()
         && clientPlayerEntity != null
         && (clientPlayerEntity.isOnGround() && this.matchesExtra(clientPlayerEntity) || this.matchesAux(clientPlayerEntity));
   }

   public void applyAux(ClientPlayerEntity clientPlayerEntity) {
      if (checkNext() && clientPlayerEntity != null && !clientPlayerEntity.isOnGround()) {
         if (this.matchesExt(clientPlayerEntity)) {
            this.flag_13 = true;
         }
      } else {
         this.flag_13 = false;
      }
   }

   public boolean matchesAux(ClientPlayerEntity clientPlayerEntity) {
      return this.flag_13 && clientPlayerEntity != null && !clientPlayerEntity.isOnGround();
   }

   public boolean matchesExt(ClientPlayerEntity clientPlayerEntity) {
      return clientPlayerEntity.getVelocity().y <= -0.65
         || this.refAlt == Scaffold.Mode.REF && clientPlayerEntity.getVelocity().y < 0.0
         || this.matchesEx(clientPlayerEntity)
         || clientPlayerEntity.hurtTime != 0;
   }

   public boolean matchesEx(ClientPlayerEntity clientPlayerEntity) {
      return this.integer != null && Math.abs(clientPlayerEntity.getY() - this.integer.intValue()) >= 4.0;
   }

   public boolean matchesExtra(ClientPlayerEntity clientPlayerEntity) {
      ClientWorld world2 = MC.world;
      if (clientPlayerEntity != null && world2 != null) {
         Box box3 = clientPlayerEntity.getBoundingBox().offset(0.0, 0.42, 0.0);
         return !world2.isSpaceEmpty(clientPlayerEntity, box3);
      } else {
         return false;
      }
   }

   public boolean checkExt() {
      return checkNext() && check_31();
   }

   public static boolean checkAux() {
      return checkNext() && !REFNext.getBooleanAlt();
   }

   public boolean check_22() {
      return !REFAux.getText().equalsIgnoreCase("normal") && checkAux() && checkSub() && this.checkExt() && count > 0;
   }

   public void applySub(ClientPlayerEntity clientPlayerEntity) {
      if (this.check_22() && !this.matches_11(clientPlayerEntity)) {
         if (this.flag_8 && clientPlayerEntity != null && clientPlayerEntity.isOnGround() && !this.check_13()) {
            this.flag_8 = false;
         }
      } else {
         this.countNext = 0;
         this.flag_8 = false;
      }
   }

   public boolean check_13() {
      return !this.check_22() ? false : REFAux.getText().equalsIgnoreCase("non upwards");
   }

   public boolean matchesMain(ClientPlayerEntity clientPlayerEntity) {
      return this.check_13() && this.matchesAlt(clientPlayerEntity);
   }

   public boolean matches_12(ClientPlayerEntity clientPlayerEntity) {
      return this.matchesMain(clientPlayerEntity) || this.flag_9 && this.check_22() && clientPlayerEntity != null;
   }

   public boolean check_25() {
      return this.check_22() && !this.matches_11(MC.player) && this.flag_8;
   }

   public void update_13() {
      this.refAlt = Scaffold.Mode.REFAlt;
      this.amount = DataComponent11.computeFloat(-3.0F, 3.0F);
      if (this.check_22()) {
         this.countNext++;
      } else {
         this.countNext = 0;
      }
   }

   public void updateCore() {
      if (!REF_12.getText().equalsIgnoreCase("none")) {
         DataComponent18.REF.updateAlt();
      }
   }

   public static boolean check_31() {
      return DataComponent15.checkAlt();
   }

   public boolean matchesNext(ClientPlayerEntity clientPlayerEntity) {
      return checkNext()
         && clientPlayerEntity != null
         && !this.matches_11(clientPlayerEntity)
         && !this.matches_14(clientPlayerEntity)
         && (check_31() || !check_24());
   }

   public boolean matches_10(ClientPlayerEntity clientPlayerEntity) {
      return REF_22.getBooleanAlt()
         && checkNext()
         && clientPlayerEntity != null
         && clientPlayerEntity.isOnGround()
         && check_24()
         && !this.matches_11(clientPlayerEntity)
         && !this.flag_11;
   }

   public void applyExtra(ClientPlayerEntity clientPlayerEntity) {
      this.flag_11 = clientPlayerEntity != null && clientPlayerEntity.isOnGround();
   }

   public void applyMain(ClientPlayerEntity clientPlayerEntity) {
      if (checkNext() && clientPlayerEntity != null) {
         if (clientPlayerEntity.isOnGround()) {
            this.apply(clientPlayerEntity);
            this.flag_12 = checkSub() || this.flag_16;
         }
      } else {
         this.flag_12 = false;
      }
   }

   public void apply(ClientPlayerEntity clientPlayerEntity) {
      boolean flag2 = !this.flag_17;
      this.flag_17 = true;
      if (REF_9.getBooleanAlt() && this.checkExt() && count > 0 && !matches(MC.options.sneakKey.getBoundKeyTranslationKey())) {
         int num = clientPlayerEntity.getBlockPos().getY();
         if (this.integerNext == null || num < this.integerNext) {
            this.integerNext = num;
            this.countCore = 0;
         }

         if (flag2) {
            this.countCore++;
         }

         this.flag_16 = num - this.integerNext < REF_10.getInteger() && this.countCore % REF_11.getInteger() == 0;
      } else {
         this.integerNext = null;
         this.countCore = 0;
         this.flag_16 = false;
      }
   }

   public static boolean checkSub() {
      return matches(MC.options.jumpKey.getBoundKeyTranslationKey());
   }

   public static boolean check_24() {
      return matches(MC.options.forwardKey.getBoundKeyTranslationKey())
         || matches(MC.options.backKey.getBoundKeyTranslationKey())
         || matches(MC.options.leftKey.getBoundKeyTranslationKey())
         || matches(MC.options.rightKey.getBoundKeyTranslationKey());
   }

   public boolean matches_16(ClientPlayerEntity clientPlayerEntity) {
      return this.matches_14(clientPlayerEntity) && !this.matchesSub(clientPlayerEntity);
   }

   public boolean matches_13(ClientPlayerEntity clientPlayerEntity) {
      return REFNext.getBooleanAlt()
         && checkNext()
         && clientPlayerEntity != null
         && clientPlayerEntity.horizontalCollision
         && checkSub()
         && check_31()
         && this.matchesCore(clientPlayerEntity);
   }

   public boolean matchesCore(ClientPlayerEntity clientPlayerEntity) {
      boolean flag2 = !REFExtra.getText().equalsIgnoreCase("hypixel")
         || !clientPlayerEntity.hasStatusEffect(StatusEffects.JUMP_BOOST) && !DataComponent16.matches(DataComponent12.class)
         || clientPlayerEntity.hasStatusEffect(StatusEffects.SPEED);
      boolean flag3 = REFSub.getText().equalsIgnoreCase("always")
         || REFSub.getText().equalsIgnoreCase("standing") && !DataComponent15.checkAlt()
         || REFSub.getText().equalsIgnoreCase("moving") && DataComponent15.checkAlt();
      return flag2 && flag3 && count > 0 && this.checkEx();
   }

   public boolean matches_14(ClientPlayerEntity clientPlayerEntity) {
      if (clientPlayerEntity != null && !clientPlayerEntity.isOnGround()) {
         this.flag_17 = false;
      }

      if (checkSub() || this.flag_16 && REF_9.getBooleanAlt()) {
         return checkNext() && clientPlayerEntity != null && !clientPlayerEntity.isOnGround() ? this.flag_12 : true;
      } else {
         return false;
      }
   }

   public boolean matchesSub(ClientPlayerEntity clientPlayerEntity) {
      return this.matchesAlt(clientPlayerEntity) && !this.matches_13(clientPlayerEntity) || this.flag_10;
   }

   public static boolean matches(Input input) {
      ClientPlayerEntity player2 = MC.player;
      ClientWorld world2 = MC.world;
      if (player2 == null || world2 == null) {
         return false;
      }

      if (REF_26.getBooleanAlt() && matches(MC.options.sneakKey.getBoundKeyTranslationKey())) {
         return false;
      }

      if (player2.isOnGround() && !player2.getAbilities().flying && !player2.hasVehicle() && !player2.isSwimming() && !player2.isGliding()) {
         PlayerInput playerInput2 = input != null && input.playerInput != null ? input.playerInput : PlayerInput.DEFAULT;
         if (!matches(playerInput2)) {
            return false;
         }

         Vec3d vec = computeVec3dAlt(playerInput2);
         if (vec.lengthSquared() <= 1.0E-6) {
            return false;
         }

         double dVal = getDoubleMain();
         Vec3d vec2 = player2.getEntityPos();
         return matches(vec2) || matches(vec2.add(vec.multiply(dVal)));
      } else {
         return false;
      }
   }

   public static Vec3d computeVec3dAlt(PlayerInput playerInput) {
      ClientPlayerEntity player2 = MC.player;
      if (player2 != null && matches(playerInput)) {
         float fVal = DataComponent13.checkAlt() ? DataComponent13.getFloat() : player2.getYaw();
         return DataComponent15.computeVec3d(computeFloat(fVal, playerInput));
      } else {
         return Vec3d.ZERO;
      }
   }

   public static double getDoubleMain() {
      ClientPlayerEntity player2 = MC.player;
      if (player2 == null) {
         return 0.45;
      }

      Vec3d vec = player2.getVelocity();
      double dVal = DataComponent15.computeDouble(vec.x, vec.z);
      return TweenComponent.computeDouble(Math.max(dVal + 0.1, player2.isSprinting() ? 0.45 : 0.4), 0.1, 0.6);
   }

   public static boolean matches(Vec3d vec3d) {
      ClientPlayerEntity player2 = MC.player;
      ClientWorld world2 = MC.world;
      if (player2 != null && world2 != null) {
         Box box3 = player2.getDimensions(EntityPose.STANDING)
            .getBoxAt(vec3d)
            .expand(-0.05, 0.0, -0.05)
            .offset(0.0, player2.fallDistance - player2.getStepHeight(), 0.0);
         return world2.isSpaceEmpty(player2, box3);
      } else {
         return false;
      }
   }

   public static void applyAlt(Input input) {
      if (input != null && MC.player != null && MC.world != null) {
         if (DataComponent16.matches(Scaffold.class) && REF_25.getText().equalsIgnoreCase("sneak")) {
            boolean flag2 = matches(input);
            flagExtra = flag2;
            if (flag2) {
               apply(input, true);
            } else if (REF_26.getBooleanAlt() && matches(MC.options.sneakKey.getBoundKeyTranslationKey())) {
               apply(input, false);
            }
         } else {
            flagExtra = false;
         }
      }
   }

   public static void applyMain(Input input) {
      Scaffold scaffold = DataComponent16.computeObject(Scaffold.class);
      if (scaffold != null && scaffold.check_36()) {
         scaffold.applyNext(input);
      }
   }

   public void applyNext(Input input) {
      ClientPlayerEntity player2 = MC.player;
      ClientWorld world2 = MC.world;
      if (input != null && player2 != null && world2 != null) {
         if (REF_25.getText().equalsIgnoreCase("auto input fix")) {
            if (player2.isOnGround()
               && count > 0
               && !player2.getAbilities().flying
               && !player2.hasVehicle()
               && !player2.isSwimming()
               && !player2.isGliding()
               && !player2.isSpectator()) {
               PlayerInput playerInput2 = input.playerInput == null ? PlayerInput.DEFAULT : input.playerInput;
               Vec3d vec = player2.getEntityPos();
               double dVal = getDoubleNext();
               if (this.matches(vec, playerInput2, dVal)) {
                  DataComponent.apply(input, computePlayerInput(playerInput2));
               }
            }
         }
      }
   }

   public boolean matches(Vec3d vec3d, PlayerInput playerInput, double d) {
      if (this.matchesAlt(vec3d)) {
         return true;
      }

      if (matches(playerInput) && this.matchesAlt(this.computeVec3d(vec3d, playerInput, d))) {
         return true;
      }

      Vec3d vec = this.computeVec3d(vec3d, d);
      return !vec.equals(vec3d) && this.matchesAlt(vec);
   }

   public boolean matchesAlt(Vec3d vec3d) {
      return matches(vec3d) && !this.matchesNext(vec3d);
   }

   public Vec3d computeVec3d(Vec3d vec3d, PlayerInput playerInput, double d) {
      Vec3d vec = computeVec3d(playerInput);
      return vec.lengthSquared() <= 1.0E-6 ? vec3d : vec3d.add(vec.multiply(d));
   }

   public Vec3d computeVec3d(Vec3d vec3d, double d) {
      ClientPlayerEntity player2 = MC.player;
      if (player2 == null) {
         return vec3d;
      }

      Vec3d vec = player2.getVelocity();
      double dVal = DataComponent15.computeDouble(vec.x, vec.z);
      if (dVal <= 1.0E-4) {
         return vec3d;
      }

      Vec3d vec2 = DataComponent15.computeVec3d(vec.x, vec.z);
      double dVal2 = TweenComponent.computeDouble(dVal + 0.1, 0.25, d);
      return vec3d.add(vec2.multiply(dVal2));
   }

   public static PlayerInput computePlayerInput(PlayerInput playerInput) {
      return new PlayerInput(
         false,
         false,
         false,
         false,
         playerInput != null && playerInput.jump(),
         playerInput != null && playerInput.sneak(),
         playerInput != null && playerInput.sprint()
      );
   }

   public boolean matchesNext(Vec3d vec3d) {
      ClientWorld world2 = MC.world;
      if (world2 == null) {
         return false;
      }

      BlockPos blockPos4 = this.computeBlockPos(vec3d);
      if (!matchesAlt(blockPos4)) {
         return true;
      }

      Scaffold.Entry2 entry2 = this.computeNext(blockPos4);
      return entry2 != null && this.matchesAlt(entry2);
   }

   public BlockPos computeBlockPos(BlockPos blockPos, int i) {
      flag = false;
      BlockPos blockPos4 = new BlockPos(blockPos.getX(), i, blockPos.getZ());
      ClientPlayerEntity player2 = MC.player;
      float fVal = REF_27.getFloatAlt();
      if (player2 != null && !(fVal <= 0.001F) && !flagAlt && !matchesAlt(blockPos4)) {
         if (REF_26.getBooleanAlt() && matches(MC.options.sneakKey.getBoundKeyTranslationKey())) {
            return blockPos4;
         }

         Vec3d vec = player2.getVelocity();
         Vec3d vec2 = new Vec3d(vec.x, 0.0, vec.z);
         if (vec2.lengthSquared() <= 1.0E-4) {
            return blockPos4;
         }

         Vec3d vec3 = vec2.normalize();
         BlockPos blockPos5 = blockPos4;

         for (double dVal = 0.1; dVal <= fVal + 0.001; dVal += 0.1) {
            BlockPos blockPos6 = BlockPos.ofFloored(player2.getX() + vec3.x * dVal, i, player2.getZ() + vec3.z * dVal);
            if (!blockPos6.equals(blockPos5)) {
               blockPos5 = blockPos6;
               if (matchesAlt(blockPos6)) {
                  flag = true;
                  return blockPos6;
               }
            }
         }

         return blockPos4;
      } else {
         return blockPos4;
      }
   }

   public BlockPos computeBlockPos(Vec3d vec3d) {
      ClientPlayerEntity player2 = MC.player;
      double dVal = this.integer != null ? this.integer.intValue() : (player2 != null ? player2.getBlockPos().getY() : vec3d.y);
      return new Mutable(MathHelper.floor(vec3d.x), computeInt(dVal), MathHelper.floor(vec3d.z));
   }

   public static int computeInt(double d) {
      return MathHelper.floor(d - 0.75);
   }

   public static double getDoubleNext() {
      ClientPlayerEntity player2 = MC.player;
      if (player2 == null) {
         return 0.45;
      }

      Vec3d vec = player2.getVelocity();
      double dVal = DataComponent15.computeDouble(vec.x, vec.z);
      return TweenComponent.computeDouble(Math.max(dVal * 2.0 + 0.15, player2.isSprinting() ? 0.55 : 0.4), 0.25, 0.85);
   }

   public static Vec3d computeVec3d(PlayerInput playerInput) {
      ClientPlayerEntity player2 = MC.player;
      if (player2 != null && matches(playerInput)) {
         float fVal = DataComponent13.checkAlt() ? DataComponent13.getFloat() : player2.getYaw();
         return DataComponent15.computeVec3d(computeFloat(fVal, playerInput));
      } else {
         return Vec3d.ZERO;
      }
   }

   public static void applyNext(boolean bl) {
      if (MC.player == null) {
         flagExtra = false;
      } else {
         if (bl || flagExtra) {
            boolean flag2 = matches(MC.options.sneakKey.getBoundKeyTranslationKey());
            apply(bl || flag2 && !REF_26.getBooleanAlt());
         }

         flagExtra = bl;
      }
   }

   public static void apply(boolean bl) {
      MC.options.sneakKey.setPressed(bl);
      ClientPlayerEntity player2 = MC.player;
      if (player2 != null && player2.input != null) {
         apply(player2.input, bl);
      }
   }

   public static void apply(Input input, boolean bl) {
      if (input != null) {
         PlayerInput playerInput2 = input.playerInput == null ? PlayerInput.DEFAULT : input.playerInput;
         if (playerInput2.sneak() != bl) {
            DataComponent.apply(input, new PlayerInput(playerInput2.forward(), playerInput2.backward(), playerInput2.left(), playerInput2.right(), playerInput2.jump(), bl, playerInput2.sprint()));
         }
      }
   }

   public static boolean matches(PlayerInput playerInput) {
      return playerInput != null && (playerInput.forward() != playerInput.backward() || playerInput.left() != playerInput.right());
   }

   public static boolean matches(Block block) {
      if (block.getDefaultState().isAir()) {
         return false;
      }

      Item item2 = block.asItem();
      return !(block instanceof FallingBlock)
         && !(block instanceof ChestBlock)
         && !(block instanceof CobwebBlock)
         && !(block instanceof CakeBlock)
         && !(block instanceof CandleCakeBlock)
         && !(block instanceof BrewingStandBlock)
         && !(block instanceof EnderChestBlock)
         && !(block instanceof ShulkerBoxBlock)
         && !(block instanceof FurnaceBlock)
         && !(block instanceof CraftingTableBlock)
         && !(block instanceof CrafterBlock)
         && !(block instanceof SmokerBlock)
         && !(block instanceof BlastFurnaceBlock)
         && !(block instanceof CartographyTableBlock)
         && !(block instanceof AnvilBlock)
         && !(block instanceof BellBlock)
         && !(block instanceof BeaconBlock)
         && !(block instanceof DragonEggBlock)
         && !(block instanceof LeverBlock)
         && !(block instanceof EnchantingTableBlock)
         && !(block instanceof ButtonBlock)
         && !(block instanceof GrindstoneBlock)
         && !(block instanceof LoomBlock)
         && !(block instanceof NoteBlock)
         && !(block instanceof FenceGateBlock)
         && !(block instanceof DoorBlock)
         && !(block instanceof TrapdoorBlock)
         && !(block instanceof StonecutterBlock)
         && !(block instanceof SignBlock)
         && !(block instanceof WallSignBlock)
         && !(block instanceof HangingSignBlock)
         && !(block instanceof WallHangingSignBlock)
         && !(block instanceof RepeaterBlock)
         && !(block instanceof ComparatorBlock)
         && !(block instanceof DispenserBlock)
         && !(block instanceof JigsawBlock)
         && !(block instanceof CommandBlock)
         && !(block instanceof StructureBlock)
         && !(block instanceof HopperBlock)
         && !(block instanceof BedBlock)
         && !(block instanceof FenceBlock)
         && !(block instanceof SlabBlock)
         && !(block instanceof PressurePlateBlock)
         && !(block instanceof WallBlock)
         && !(block instanceof StairsBlock)
         && !(block instanceof LadderBlock)
         && !(block instanceof ChainBlock)
         && !(block instanceof CarpetBlock)
         && !(block instanceof BarrelBlock)
         && !(block instanceof RailBlock)
         && !(block instanceof PoweredRailBlock)
         && !(block instanceof DetectorRailBlock)
         && !(item2 instanceof PlayerHeadItem)
         && !(block instanceof MushroomBlock)
         && item2 != Items.TORCH
         && item2 != Items.REDSTONE
         && item2 != Items.REDSTONE_TORCH
         && item2 != Items.STRING
         && item2 != Items.TRIPWIRE_HOOK
         && item2 != Items.DECORATED_POT
         && item2 != Items.MELON_SEEDS
         && item2 != Items.WHEAT_SEEDS
         && item2 != Items.PUMPKIN_SEEDS
         && item2 != Items.BEETROOT_SEEDS
         && item2 != Items.TORCHFLOWER_SEEDS
         && item2 != Items.IRON_BARS;
   }

   public static int computeInt(Inventory inventory) {
      if (inventory == null) {
         return 0;
      }

      int num = 0;
      if (inventory.size() > 40) {
         num += computeInt(inventory, -1);
      }

      for (int num2 = 0; num2 < Math.min(9, inventory.size()); num2++) {
         num += computeInt(inventory, num2);
      }

      return num;
   }

   public static int computeInt(Inventory inventory, int i) {
      int num = i == -1 ? 40 : i;
      if (inventory != null && num >= 0 && num < inventory.size()) {
         ItemStack stack = inventory.getStack(num);
         if (!matches(stack)) {
            return 0;
         }

         int num2 = 0;

         for (Scaffold.Part2 part2 : ARRAYDEQUE) {
            if (part2.countAlt == i && part2.flag) {
               num2++;
            }
         }

         return Math.max(0, stack.getCount() - num2);
      } else {
         return 0;
      }
   }

   public static void updateExtra() {
      long longVal2 = System.currentTimeMillis();
      ARRAYDEQUE.removeIf(arg -> longVal2 - arg.longVal > 3000L);
   }

   public static void applyAlt(int i) {
      ClientPlayerEntity player2 = MC.player;
      ClientWorld world2 = MC.world;
      if (player2 != null && world2 != null && !player2.getAbilities().creativeMode) {
         int num = DataComponent8.computeInt(world2);
         ARRAYDEQUE.addLast(new Scaffold.Part2(num, i, System.currentTimeMillis()));
      }
   }

   @KuroEvent6
   public void apply(CfgComponent2 arg) {
      if (arg.checkAlt()) {
         if (!ARRAYDEQUE.isEmpty()) {
            if (arg.getPacket() instanceof PlayerActionResponseS2CPacket playerActionResponseS2CPacket) {
               ARRAYDEQUE.removeIf(argVal -> argVal.count <= playerActionResponseS2CPacket.sequence());
            } else if (arg.getPacket() instanceof InventoryS2CPacket inventoryS2CPacket && inventoryS2CPacket.syncId() == 0) {
               for (Scaffold.Part2 part2 : ARRAYDEQUE) {
                  part2.flag = true;
               }
            } else {
               Integer numObj = null;
               if (arg.getPacket() instanceof SetPlayerInventoryS2CPacket setPlayerInventoryS2CPacket) {
                  numObj = computeInteger(setPlayerInventoryS2CPacket.slot());
               } else if (arg.getPacket() instanceof ScreenHandlerSlotUpdateS2CPacket screenHandlerSlotUpdateS2CPacket && screenHandlerSlotUpdateS2CPacket.getSyncId() == 0) {
                  numObj = computeIntegerAlt(screenHandlerSlotUpdateS2CPacket.getSlot());
               }

               if (numObj != null) {
                  for (Scaffold.Part2 part22 : ARRAYDEQUE) {
                     if (part22.countAlt == numObj) {
                        part22.flag = true;
                     }
                  }
               }
            }
         }
      }
   }

   public static Integer computeInteger(int i) {
      if (i == 40) {
         return -1;
      } else {
         return i >= 0 && i < 9 ? i : null;
      }
   }

   public static Integer computeIntegerAlt(int i) {
      if (i == 45) {
         return -1;
      } else {
         return i >= 36 && i < 45 ? i - 36 : null;
      }
   }

   public static boolean matches(ItemStack itemStack) {
      return !itemStack.isEmpty() && itemStack.getItem() instanceof BlockItem blockItem ? matches(blockItem.getBlock()) : false;
   }

   public void apply(Inventory inventory) {
      updateExtra();
      count = computeInt(inventory);
   }

   public void updateSub() {
      DataComponent15.apply(MC.player);
      ClientPlayerEntity player2 = MC.player;
      ClientWorld world2 = MC.world;
      if (player2 != null && world2 != null) {
         this.apply(player2.getInventory());
         if (checkNext() && player2.isOnGround()) {
            this.integer = player2.getBlockPos().getY();
         }

         this.applyAux(player2);
         this.applyAlt(player2);
         this.applyNext(player2);
         boolean flag2 = this.matches_10(player2);
         this.applyExtra(player2);
         this.applyMain(player2);
         if (count <= 0) {
            if (flagAlt) {
               switch (REFExtra.getText().toLowerCase(Locale.ROOT)) {
                  case "vanilla":
                     if (this.checkEx()) {
                        DataComponent15.apply(-0.4);
                     }
                     break;
                  case "hypixel":
                     this.integer = player2.getBlockPos().getY() - 1;
               }
            }

            this.value = 0.0;
            flagAlt = false;
            this.flagSub = false;
            flagAlt = false;
            if (this.flagMain) {
               DataComponent18.REF.update();
               if (this.integerAlt != null) {
                  this.apply(this.integerAlt);
                  this.integerAlt = null;
               }
            }

            this.flagMain = false;
            this.blockPos = null;
            this.flagCore = false;
            this.flagAux = false;
            this.updateEx();
            this.refAlt = Scaffold.Mode.REF;
            this.countNext = 0;
            this.flag_8 = false;
            this.flag_9 = false;
            this.flag_10 = false;
            this.flag_11 = false;
            this.flag_12 = false;
            this.flag_13 = false;
            this.update_11();
         } else {
            this.applyCore(player2);
            if (!checkNext() || this.matches_11(player2) || this.refAlt != Scaffold.Mode.REF) {
               if (this.integerAlt == null) {
                  this.integerAlt = player2.getInventory().getSelectedSlot();
               }

               this.flagMain = true;
               boolean flag3 = this.check_19();
               boolean flag4 = false;
               if (this.matchesSub(player2) && flagAlt) {
                  this.value = 0.0;
                  flagAlt = false;
               }

               if (REFNext.getBooleanAlt()
                  && (
                     !REFExtra.getText().equalsIgnoreCase("hypixel")
                        || !player2.hasStatusEffect(StatusEffects.JUMP_BOOST) && !DataComponent16.matches(DataComponent12.class)
                        || player2.hasStatusEffect(StatusEffects.SPEED)
                  )
                  && (
                     REFSub.getText().equalsIgnoreCase("always")
                        || REFSub.getText().equalsIgnoreCase("standing") && !DataComponent15.checkAlt()
                        || REFSub.getText().equalsIgnoreCase("moving") && DataComponent15.checkAlt()
                  )) {
                  if (this.matches_16(player2)) {
                     if (!REFExtra.getText().equalsIgnoreCase("hypixel") || player2.isOnGround()) {
                        flagAlt = true;
                     }

                     if (this.checkEx() && flagAlt) {
                        if (REFSub.getText().equalsIgnoreCase("always") && !DataComponent15.checkAlt() || REFSub.getText().equalsIgnoreCase("standing")) {
                           DataComponent15.update();
                        }

                        if (REFMain.getBooleanAlt() && !DataComponent15.checkAlt()) {
                           Vec3d vec = Vec3d.ofCenter(player2.getBlockPos());
                           player2.setPosition(vec.x, player2.getY(), vec.z);
                        }

                        switch (REFExtra.getText().toLowerCase(Locale.ROOT)) {
                           case "vanilla":
                              if (DataComponent15.checkAlt() && REFCore.getFloatAlt().floatValue() >= 0.6) {
                                 DataComponent15.apply(0.5);
                              } else {
                                 DataComponent15.apply(REFCore.getFloatAlt().doubleValue());
                              }
                              break;
                           case "ncp":
                              if (player2.isOnGround()) {
                                 this.value = player2.getY();
                                 DataComponent15.apply(0.42);
                              }

                              if (player2.getY() > this.value + 0.79F) {
                                 player2.setPosition(player2.getX(), MathHelper.floor(player2.getY()), player2.getZ());
                                 DataComponent15.apply(0.42);
                                 this.value = player2.getY();
                              }
                              break;
                           case "hypixel":
                              if (DataComponent15.checkAlt()) {
                                 if (player2.isOnGround()) {
                                    this.flagSub = true;
                                 }

                                 if (this.flagSub) {
                                    if (DataComponent15.count >= 18) {
                                       flagAlt = false;
                                       flag4 = true;
                                    } else {
                                       switch (DataComponent15.count % 3) {
                                          case 0:
                                             StatusEffectInstance statusEffectInstance = player2.getStatusEffect(StatusEffects.SPEED);
                                             if (statusEffectInstance != null) {
                                                DataComponent15.apply(0.22F + (statusEffectInstance.getAmplifier() + 1) * (statusEffectInstance.getAmplifier() == 0 ? 0.036F : 0.042F));
                                             } else {
                                                DataComponent15.apply(0.22F);
                                             }

                                             DataComponent15.apply(0.42);
                                             break;
                                          case 1:
                                             DataComponent15.apply(0.33);
                                             break;
                                          case 2:
                                             DataComponent15.apply(player2.getBlockPos().getY() + 1.0 - player2.getY());
                                       }
                                    }
                                 }
                              }
                        }
                     } else if (flagAlt) {
                        switch (REFExtra.getText().toLowerCase(Locale.ROOT)) {
                           case "vanilla":
                              if (this.checkEx()) {
                                 DataComponent15.apply(-0.4);
                              }
                              break;
                           case "hypixel":
                              this.integer = player2.getBlockPos().getY() - 1;
                        }
                     }
                  } else if (flagAlt) {
                     switch (REFExtra.getText().toLowerCase(Locale.ROOT)) {
                        case "vanilla":
                           if (this.checkEx()) {
                              DataComponent15.apply(-0.4);
                           }
                           break;
                        case "hypixel":
                           this.integer = player2.getBlockPos().getY() - 1;
                     }

                     this.value = 0.0;
                     flagAlt = false;
                  }
               } else if (flagAlt) {
                  switch (REFExtra.getText().toLowerCase(Locale.ROOT)) {
                     case "vanilla":
                        if (this.checkEx()) {
                           DataComponent15.apply(-0.4);
                        }
                        break;
                     case "hypixel":
                        this.integer = player2.getBlockPos().getY() - 1;
                  }

                  this.value = 0.0;
                  flagAlt = false;
               }

               if (flagAlt) {
                  flagNext = true;
               }

               if (flag2) {
                  this.integer = player2.getBlockPos().getY();
               } else if (!this.matchesNext(player2)) {
                  if (REF_22.getBooleanAlt()) {
                     if (REF_23.getBooleanAlt()
                        && (!DataComponent16.matches(DataComponent12.class) || this.matches_14(player2))
                        && (flagAlt || DataComponent15.count >= 4)) {
                        this.integer = player2.getBlockPos().getY();
                     }
                  } else if (flagAlt || DataComponent15.count >= 4) {
                     this.integer = player2.getBlockPos().getY();
                  }
               }

               if (this.integer == null) {
                  this.integer = player2.getBlockPos().getY();
               }

               if (player2.squaredDistanceTo(player2.getX(), this.integer.intValue(), player2.getZ()) > 15.0) {
                  this.integer = player2.getBlockPos().getY();
               }

               if (REF_26.getBooleanAlt() && matches(MC.options.sneakKey.getBoundKeyTranslationKey()) && !flagAlt) {
                  this.integer = player2.getBlockPos().getY() - 1;
               }

               BlockPos blockPos4 = player2.getBlockPos();
               BlockPos blockPos5 = this.computeBlockPos(blockPos4, computeInt((double)this.integer.intValue()));
               if (this.computeInteger(player2.getInventory()) == null) {
                  this.flag_18 = false;
               } else {
                  boolean flag5 = matchesAlt(blockPos5);
                  Scaffold.Entry2 entry2 = flag5 ? this.computeNext(blockPos5) : null;
                  this.flag_18 = checkNext()
                     && !player2.isOnGround()
                     && player2.getVelocity().y < 0.0
                     && flag5
                     && entry2 != null
                     && player2.getY() - (blockPos5.getY() + 1) < 1.2;
                  this.apply(player2, blockPos5, flag5, entry2);
                  Scaffold.Entry2 entry22 = !flag3 && !check() && entry2 == null ? this.compute(blockPos5) : null;
                  if (!flag3) {
                     this.apply(blockPos5, entry2, entry22, flag5);
                     if (flag5 && REF_12.getText().equalsIgnoreCase("math")) {
                        Scaffold.Entry2 entry23 = this.computeSub(blockPos5);
                        entry2 = this.compute(blockPos5, entry2, entry23);
                        this.ref = entry2;
                     }
                  }

                  if (!flag3) {
                     if (!this.check_30()) {
                        if (!checkNext() || this.matches_11(player2) || this.refAlt == Scaffold.Mode.REFNext) {
                           if (REF_8.getBooleanAlt()
                              && checkNext()
                              && !this.matches_11(player2)
                              && this.flag_15
                              && !flag5
                              && player2.getVelocity().y < 0.0
                              && this.matches(player2, computeInt((double)this.integer.intValue()))) {
                              this.updateExt();
                           } else if (flag5 && entry2 != null && this.matchesAlt(entry2)) {
                              flagNext = true;
                              if (!flag4) {
                                 this.applyMain(entry2);
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public void apply(ClientPlayerEntity clientPlayerEntity, BlockPos blockPos, boolean bl, Scaffold.Entry2 arg) {
      if (clientPlayerEntity.isOnGround()) {
         this.flag_19 = false;
      } else if (!this.flag_19 && this.countAux < 100 && this.integer != null && !(clientPlayerEntity.getY() > this.integer.intValue() - 1.5)) {
         this.flag_19 = true;
         this.countAux++;
         DebugModule.apply(
            "ScaffoldFall",
            "fell below the bridge: mode="
               + REF.getText()
               + " telly="
               + this.refAlt
               + " clutch="
               + this.flag_13
               + " air="
               + DataComponent15.count
               + "t vy="
               + String.format("%.2f", clientPlayerEntity.getVelocity().y)
               + " launchY="
               + this.integer
               + " y="
               + String.format("%.2f", clientPlayerEntity.getY())
               + " target="
               + blockPos.toShortString()
               + " empty="
               + bl
               + " placeTarget="
               + (arg != null)
               + " rotating="
               + DataComponent18.REF.check()
               + " rotTick="
               + DataComponent16.count
               + " ready="
               + (arg != null && this.matchesAlt(arg))
               + " blocks="
               + count
               + " edgeSafe="
               + REF_25.getText()
               + " rotation="
               + REF_12.getText()
         );
      }
   }

   public void applyMain(Scaffold.Entry2 arg) {
      ClientPlayerEntity player2 = MC.player;
      if (player2 != null) {
         Integer numObj = this.computeInteger(player2.getInventory());
         if (numObj != null) {
            this.apply(numObj);
            this.matches(arg, numObj);
         }
      }
   }

   public Scaffold.Entry2 computeNext(BlockPos blockPos) {
      if (this.check_32()) {
         return this.computeAlt(blockPos);
      }

      this.updateEx();

      for (boolean flag2 : FLAGARRAY) {
         for (BlockPos blockPos4 : this.computeList(blockPos, flag2)) {
            Scaffold.Entry2 entry2 = this.compute(blockPos, blockPos4, computeInt(blockPos, blockPos4));
            if (entry2 != null) {
               return entry2;
            }
         }
      }

      return null;
   }

   public Scaffold.Entry2 computeAlt(BlockPos blockPos) {
      Scaffold.Entry2 entry2 = this.computeSub(blockPos);
      Scaffold.Entry2 entry22 = this.computeMain(blockPos);
      Scaffold.Entry2 entry23 = null;
      double dVal = Double.MAX_VALUE;

      for (boolean flag2 : FLAGARRAY) {
         for (BlockPos blockPos4 : this.computeList(blockPos, flag2)) {
            int num = computeInt(blockPos, blockPos4);
            if (entry23 != null && num > entry23.countAlt()) {
               break;
            }

            Scaffold.Entry2 entry24 = this.computeAlt(blockPos, blockPos4, num);
            if (entry24 != null) {
               double dVal2 = this.computeDoubleNext(blockPos, entry24);
               if (dVal2 < dVal) {
                  entry23 = entry24;
                  dVal = dVal2;
               }
            }
         }

         if (entry23 != null) {
            break;
         }
      }

      Scaffold.Entry2 entry25 = this.computeAlt(blockPos, entry22, entry23);
      Scaffold.Entry2 entry26 = this.compute(blockPos, entry25, entry2);
      this.ref = entry26;
      return entry26;
   }

   public Scaffold.Entry2 computeSub(BlockPos blockPos) {
      ClientWorld world2 = MC.world;
      ClientPlayerEntity player2 = MC.player;
      if (blockPos != null && world2 != null && player2 != null && REF_12.getText().equalsIgnoreCase("math")) {
         BlockHitResult blockHitResult2 = DataComponent18.REF.computeBlockHitResult(DataComponent18.REF.getFloat(), DataComponent18.REF.getFloatAlt(), getDoubleExtra());
         if (blockHitResult2.getType() != Type.BLOCK) {
            return null;
         } else {
            BlockPos blockPos4 = blockHitResult2.getBlockPos();
            Direction dir = blockHitResult2.getSide();
            BlockPos blockPos5 = blockPos4.offset(dir);
            if (blockPos5.getY() != blockPos.getY()) {
               return null;
            } else {
               int num = computeInt(blockPos, blockPos5);
               if (num <= this.getIntAlt() && matchesAlt(blockPos5) && matches(blockPos5) && matchesAlt(world2.getBlockState(blockPos4))) {
                  Vec3d vec = blockHitResult2.getPos();
                  return player2.getEyePos().squaredDistanceTo(vec) > getDoubleAlt() + 1.0E-4 ? null : new Scaffold.Entry2(blockPos5, blockPos4, vec, dir, num);
               } else {
                  return null;
               }
            }
         }
      } else {
         return null;
      }
   }

   public Scaffold.Entry2 computeMain(BlockPos blockPos) {
      Scaffold.Entry2 entry2 = this.ref;
      ClientWorld world2 = MC.world;
      ClientPlayerEntity player2 = MC.player;
      if (entry2 != null && blockPos != null && world2 != null && player2 != null) {
         if (!REF_12.getText().equalsIgnoreCase("math")) {
            return null;
         }

         if (entry2.blockPosAltAlt().getY() != blockPos.getY()) {
            return null;
         }

         int num = computeInt(blockPos, entry2.blockPosAltAlt());
         if (num > this.getIntAlt()) {
            return null;
         }

         if (!matchesAlt(entry2.blockPosAltAlt())) {
            return null;
         }

         BlockState state = world2.getBlockState(entry2.getBlockPos());
         if (!matchesAlt(state)) {
            return null;
         }

         if (player2.getEyePos().squaredDistanceTo(entry2.vec3dAlt()) > getDoubleAlt() + 1.0E-4) {
            return null;
         }

         Scaffold.Entry2 entry22 = entry2.countAlt() == num
            ? entry2
            : new Scaffold.Entry2(entry2.blockPosAltAlt(), entry2.getBlockPos(), entry2.vec3dAlt(), entry2.directionAlt(), num);
         return this.matchesSub(entry22) ? entry22 : null;
      } else {
         return null;
      }
   }

   public Scaffold.Entry2 computeAlt(BlockPos blockPos, Scaffold.Entry2 arg, Scaffold.Entry2 arg2) {
      if (arg == null) {
         return arg2;
      }

      if (arg2 == null) {
         return arg;
      }

      if (matches(arg, arg2)) {
         return this.compute(arg, arg2);
      }

      if (arg.countAlt() != arg2.countAlt()) {
         return arg2.countAlt() < arg.countAlt() ? arg2 : arg;
      }

      boolean flag2 = this.computeBlockHitResultAlt(arg) != null;
      boolean flag3 = this.computeBlockHitResultAlt(arg2) != null;
      if (flag2 && !flag3) {
         return arg;
      }

      if (!flag2 && flag3) {
         return arg2;
      }

      double dVal = this.computeDoubleNext(blockPos, arg);
      double dVal2 = this.computeDoubleNext(blockPos, arg2);
      return dVal2 + 10.0 < dVal ? arg2 : arg;
   }

   public Scaffold.Entry2 compute(BlockPos blockPos, Scaffold.Entry2 arg, Scaffold.Entry2 arg2) {
      if (arg == null) {
         return arg2;
      }

      if (arg2 == null) {
         return arg;
      }

      if (matches(arg, arg2)) {
         return this.compute(arg2, arg);
      }

      int num = arg2.countAlt() - arg.countAlt();
      if (num <= 0) {
         return arg2;
      }

      if (!matches(arg2.vec3dAlt(), arg2.getBlockPos(), arg2.directionAlt())) {
         return arg;
      }

      double dVal = this.computeDoubleAlt(arg);
      double dVal2 = this.computeDoubleAlt(arg2);
      double dVal3 = this.computeDoubleAlt(blockPos, arg);
      double dVal4 = Math.max(0.0, dVal - dVal3) - dVal2;
      double dVal5 = 0.3 + num * 0.42 + num * num * 0.12;
      if (arg.countAlt() == 0) {
         dVal5 += 0.3;
      }

      dVal5 += this.computeDouble(blockPos, arg2.blockPosAltAlt(), num);
      double dVal6 = computeDouble(arg2.blockPosAltAlt()) - computeDouble(arg.blockPosAltAlt());
      if (dVal6 > 0.0) {
         dVal5 += dVal6 * 0.35;
      }

      ClientPlayerEntity player2 = MC.player;
      if (player2 != null && !player2.isOnGround() && player2.getVelocity().y < 0.0) {
         dVal5 += num * 0.24;
      }

      return dVal4 >= dVal5 ? arg2 : arg;
   }

   public Scaffold.Entry2 compute(Scaffold.Entry2 arg, Scaffold.Entry2 arg2) {
      Float fObj = this.getFloat();
      if (fObj == null) {
         return arg;
      }

      float fVal = this.compute(arg.vec3dAlt())[0];
      float fVal2 = this.compute(arg2.vec3dAlt())[0];
      double dVal = computeFloatAlt(fVal, fObj) * 1.35 + this.computeDoubleAlt(DataComponent18.REF.getFloat(), fVal, fObj);
      double dVal2 = computeFloatAlt(fVal2, fObj) * 1.35 + this.computeDoubleAlt(DataComponent18.REF.getFloat(), fVal2, fObj);
      return dVal2 + 0.01F < dVal ? arg2 : arg;
   }

   public double computeDouble(BlockPos blockPos, BlockPos blockPos2, int i) {
      if (blockPos != null && blockPos2 != null && i > 0) {
         Vec3d vec = this.getVec3d();
         double dVal = Math.sqrt(vec.x * vec.x + vec.z * vec.z);
         if (dVal <= 1.0E-6) {
            return i * 0.24;
         }

         double dVal2 = blockPos2.getX() - blockPos.getX();
         double dVal3 = blockPos2.getZ() - blockPos.getZ();
         double dVal4 = Math.sqrt(dVal2 * dVal2 + dVal3 * dVal3);
         if (dVal4 <= 1.0E-6) {
            return 0.0;
         }

         double dVal5 = (dVal2 * vec.x + dVal3 * vec.z) / (dVal4 * dVal);
         return (1.0 - TweenComponent.computeDouble(dVal5, -1.0, 1.0)) * i * 0.24;
      } else {
         return 0.0;
      }
   }

   public double computeDoubleAlt(Scaffold.Entry2 arg) {
      float[] fValArr = this.compute(arg.vec3dAlt());
      float fVal = Math.abs(MathHelper.wrapDegrees(fValArr[0] - DataComponent18.REF.getFloat()));
      float fVal2 = Math.abs(fValArr[1] - DataComponent18.REF.getFloatAlt());
      double dVal = computeDouble(fVal, getDouble());
      double dVal2 = computeDouble(fVal2, getDoubleSub());
      double dVal3 = this.computeDouble(fValArr[0]) / Math.max(1.0, getDouble());
      return Math.max(dVal, dVal2) + dVal3;
   }

   public double computeDoubleAlt(BlockPos blockPos, Scaffold.Entry2 arg) {
      if (checkExtra() && blockPos != null && arg != null && !arg.blockPosAltAlt().equals(blockPos)) {
         ClientPlayerEntity player2 = MC.player;
         if (player2 == null) {
            return 0.0;
         }

         double dVal = DataComponent15.computeDouble(player2.getVelocity().x, player2.getVelocity().z);
         if (dVal <= 1.0E-4) {
            return 0.0;
         }

         Vec3d vec = this.getVec3d();
         double dVal2 = Math.sqrt(vec.x * vec.x + vec.z * vec.z);
         double dVal3 = arg.blockPosAltAlt().getX() - blockPos.getX();
         double dVal4 = arg.blockPosAltAlt().getZ() - blockPos.getZ();
         double dVal5 = Math.sqrt(dVal3 * dVal3 + dVal4 * dVal4);
         if (!(dVal2 <= 1.0E-6) && !(dVal5 <= 1.0E-6)) {
            double dVal6 = (dVal3 * vec.x + dVal4 * vec.z) / (dVal5 * dVal2);
            if (dVal6 <= 0.0) {
               return 0.0;
            }

            double dVal7 = computeDouble(dVal);
            return TweenComponent.computeDouble(dVal7 / dVal, 0.0, 8.0) * TweenComponent.computeDouble(dVal6, 0.0, 1.0);
         } else {
            return 0.0;
         }
      } else {
         return 0.0;
      }
   }

   public static double computeDouble(float f, double d) {
      if (f <= 0.001F) {
         return 0.0;
      } else {
         return d <= 0.001 ? Double.POSITIVE_INFINITY : f / d;
      }
   }

   public static double getDouble() {
      double dVal = Math.min(REF_14.getFloatAlt(), REF_13.getFloatAlt());
      double dVal2 = Math.max(REF_14.getFloatAlt(), REF_13.getFloatAlt());
      return (dVal + dVal2) * 0.5;
   }

   public static double getDoubleSub() {
      double dVal = Math.min(REF_14.getFloatAlt(), REF_13.getFloatAlt());
      double dVal2 = Math.max(REF_14.getFloatAlt(), REF_13.getFloatAlt());
      double dVal3 = Math.min(dVal2, 18.0);
      if (dVal3 <= 0.0) {
         return 0.0;
      }

      double dVal4 = dVal > 18.0 ? Math.min(12.0, dVal3) : Math.min(dVal, dVal3);
      dVal4 = Math.max(Math.min(1.0, dVal3), dVal4);
      return (dVal4 + dVal3) * 0.5;
   }

   public static double computeDouble(BlockPos blockPos) {
      ClientPlayerEntity player2 = MC.player;
      if (player2 != null && blockPos != null) {
         double dVal = Math.max(Math.max(blockPos.getX() - player2.getX(), player2.getX() - (blockPos.getX() + 1.0)), 0.0);
         double dVal2 = Math.max(Math.max(blockPos.getZ() - player2.getZ(), player2.getZ() - (blockPos.getZ() + 1.0)), 0.0);
         return Math.sqrt(dVal * dVal + dVal2 * dVal2);
      } else {
         return 0.0;
      }
   }

   public boolean matchesSub(Scaffold.Entry2 arg) {
      float[] fValArr = this.compute(arg.vec3dAlt());
      BlockHitResult blockHitResult2 = DataComponent18.REF.computeBlockHitResult(fValArr[0], fValArr[1], getDoubleExtra());
      return this.matches(blockHitResult2, arg);
   }

   public boolean check_12() {
      return REF_12.getText().equalsIgnoreCase("math") && checkNext() && !this.matches_11(MC.player) && !check_29();
   }

   public double computeDouble(BlockPos blockPos, Scaffold.Entry2 arg) {
      if (this.check_12() && blockPos != null && arg != null && !arg.blockPosAltAlt().equals(blockPos)) {
         double dVal = this.computeDouble(blockPos, arg.blockPosAltAlt());
         double dVal2 = (1.0 - TweenComponent.computeDouble(dVal, -1.0, 1.0)) * 8.0;
         return arg.countAlt() * 3.0 + dVal2;
      } else {
         return 0.0;
      }
   }

   public double computeDouble(BlockPos blockPos, BlockPos blockPos2) {
      Vec3d vec = this.getVec3d();
      double dVal = Math.sqrt(vec.x * vec.x + vec.z * vec.z);
      if (dVal <= 1.0E-6) {
         return -1.0;
      }

      double dVal2 = blockPos2.getX() - blockPos.getX();
      double dVal3 = blockPos2.getZ() - blockPos.getZ();
      double dVal4 = Math.sqrt(dVal2 * dVal2 + dVal3 * dVal3);
      return dVal4 <= 1.0E-6 ? 1.0 : (dVal2 * vec.x + dVal3 * vec.z) / (dVal4 * dVal);
   }

   public static boolean matches(Scaffold.Entry2 arg, Scaffold.Entry2 arg2) {
      return arg != null
         && arg2 != null
         && arg.blockPosAltAlt().equals(arg2.blockPosAltAlt())
         && arg.getBlockPos().equals(arg2.getBlockPos())
         && arg.directionAlt() == arg2.directionAlt();
   }

   public void updateEx() {
      this.ref = null;
      this.refNext = null;
      this.vec3d = null;
      this.countMain = Integer.MIN_VALUE;
   }

   public List<BlockPos> computeList(BlockPos blockPos, boolean bl) {
      this.list.clear();
      this.set.clear();
      this.apply(blockPos);
      int num = this.getIntAlt();
      float fVal = this.getFloatAlt();
      Direction[] dirArr = this.compute(fVal);
      if (num >= 1) {
         for (Direction dir : dirArr) {
            this.apply(blockPos.offset(dir));
         }
      }

      if (num >= 2) {
         for (Direction dir2 : dirArr) {
            for (Direction dir3 : dirArr) {
               if (dir3 != dir2.getOpposite()) {
                  this.apply(blockPos.offset(dir2).offset(dir3));
               }
            }
         }
      }

      if (num > 2) {
         for (int num2 = 3; num2 <= num; num2++) {
            this.apply(blockPos, num2, fVal);
         }
      }

      if (bl) {
         BlockPos blockPos4 = this.computeBlockPos(blockPos);
         this.list.removeIf(blockPos3 -> !matches(blockPos, blockPos3, blockPos4, fVal));
      }

      return this.list;
   }

   public static boolean matches(BlockPos blockPos, BlockPos blockPos2, BlockPos blockPos3, float f) {
      if (blockPos2.equals(blockPos)) {
         return true;
      } else if (blockPos3 != null && !blockPos3.equals(blockPos)) {
         int num = computeInt(blockPos3, blockPos);
         return computeInt(blockPos3, blockPos2) + computeInt(blockPos2, blockPos) == num;
      } else {
         return computeFloat(blockPos, blockPos2, f) <= 90.0F;
      }
   }

   public void apply(BlockPos blockPos, int i, float f) {
      this.listAlt.clear();

      for (int num = -i; num <= i; num++) {
         for (int num2 = -i; num2 <= i; num2++) {
            if (Math.abs(num) + Math.abs(num2) == i) {
               this.listAlt.add(blockPos.add(num, 0, num2));
            }
         }
      }

      this.listAlt.sort((blockPos2, blockPos3) -> computeInt(blockPos, blockPos2, blockPos3, f));

      for (BlockPos blockPos4 : this.listAlt) {
         this.apply(blockPos4);
      }
   }

   public Direction[] compute(float f) {
      Direction[] dirArr = new Direction[]{Direction.NORTH, Direction.SOUTH, Direction.WEST, Direction.EAST};
      System.arraycopy(dirArr, 0, this.directionArray, 0, dirArr.length);

      for (int num = 1; num < this.directionArray.length; num++) {
         Direction dir = this.directionArray[num];
         float fVal = computeFloat(dir, f);

         int num2;
         for (num2 = num - 1; num2 >= 0 && computeFloat(this.directionArray[num2], f) > fVal; num2--) {
            this.directionArray[num2 + 1] = this.directionArray[num2];
         }

         this.directionArray[num2 + 1] = dir;
      }

      return this.directionArray;
   }

   public Direction[] compute(BlockPos blockPos, BlockPos blockPos2) {
      Direction dir = this.computeDirection(blockPos, blockPos2);
      Direction[] dirArr = this.compute(this.getFloatAlt());
      int num = 0;
      if (dir != null) {
         this.directionArrayAlt[num++] = dir;
      }

      for (Direction dir2 : dirArr) {
         if (dir2 != dir) {
            this.directionArrayAlt[num++] = dir2;
         }
      }

      this.directionArrayAlt[num++] = Direction.DOWN;
      this.directionArrayAlt[num] = Direction.UP;
      return this.directionArrayAlt;
   }

   public float getFloatAlt() {
      Float fObj = REF_12.getText().equalsIgnoreCase("math") && !checkNext() ? this.getFloatMain() : null;
      float fVal = fObj != null ? fObj : DataComponent15.getFloatAlt();
      return computeFloat(fVal + 180.0F);
   }

   public static float computeFloat(float f) {
      return (f % 360.0F + 360.0F) % 360.0F;
   }

   public static int computeInt(BlockPos blockPos, BlockPos blockPos2, BlockPos blockPos3, float f) {
      int num = Float.compare(computeFloat(blockPos, blockPos2, f), computeFloat(blockPos, blockPos3, f));
      if (num != 0) {
         return num;
      }

      int num2 = Integer.compare(Math.abs(blockPos2.getX() - blockPos.getX()), Math.abs(blockPos3.getX() - blockPos.getX()));
      return num2 != 0 ? num2 : Integer.compare(Math.abs(blockPos2.getZ() - blockPos.getZ()), Math.abs(blockPos3.getZ() - blockPos.getZ()));
   }

   public static float computeFloat(BlockPos blockPos, BlockPos blockPos2, float f) {
      int num = blockPos2.getX() - blockPos.getX();
      int num2 = blockPos2.getZ() - blockPos.getZ();
      if (num == 0 && num2 == 0) {
         return 0.0F;
      }

      float fVal = computeFloat(num, num2);
      return Math.abs(MathHelper.wrapDegrees(fVal - f));
   }

   public static float computeFloat(int i, int j) {
      return (float)((Math.toDegrees(Math.atan2(-i, j)) + 360.0) % 360.0);
   }

   public Direction computeDirection(BlockPos blockPos, BlockPos blockPos2) {
      BlockPos blockPos4 = this.computeBlockPos(blockPos);
      return blockPos4 != null && blockPos2 != null && blockPos4.getY() == blockPos2.getY() ? computeDirectionAlt(blockPos2, blockPos4) : null;
   }

   public double computeDouble(BlockPos blockPos, BlockPos blockPos2, BlockPos blockPos3) {
      BlockPos blockPos4 = this.computeBlockPos(blockPos);
      if (blockPos4 != null && blockPos2 != null && blockPos3 != null) {
         double dVal = this.computeDoubleAlt(blockPos, blockPos2, blockPos4);
         if (blockPos3.equals(blockPos4)) {
            dVal--;
         }

         return dVal;
      } else {
         return 0.0;
      }
   }

   public double computeDoubleAlt(BlockPos blockPos, BlockPos blockPos2, BlockPos blockPos3) {
      int num = computeInt(blockPos3, blockPos);
      if (num <= 1) {
         return 0.0;
      }

      int num2 = computeInt(blockPos3, blockPos2);
      int num3 = computeInt(blockPos3, blockPos2) + computeInt(blockPos2, blockPos) - num;
      return (Math.max(0, num2 - 1) + Math.max(0, num3)) * 0.25;
   }

   public BlockPos computeBlockPos(BlockPos blockPos) {
      ClientWorld world2 = MC.world;
      if (blockPos != null && this.blockPos != null && world2 != null) {
         if (this.blockPos.getY() != blockPos.getY()) {
            return null;
         } else if (computeInt(blockPos, this.blockPos) > this.getIntAlt() + 1) {
            return null;
         } else {
            return matchesAlt(world2.getBlockState(this.blockPos)) ? this.blockPos : null;
         }
      } else {
         return null;
      }
   }

   public static Direction computeDirectionAlt(BlockPos blockPos, BlockPos blockPos2) {
      if (blockPos != null && blockPos2 != null && blockPos.getY() == blockPos2.getY()) {
         int num = blockPos2.getX() - blockPos.getX();
         int num2 = blockPos2.getZ() - blockPos.getZ();
         if (Math.abs(num) + Math.abs(num2) != 1) {
            return null;
         } else if (num > 0) {
            return Direction.EAST;
         } else if (num < 0) {
            return Direction.WEST;
         } else {
            return num2 > 0 ? Direction.SOUTH : Direction.NORTH;
         }
      } else {
         return null;
      }
   }

   public static float computeFloat(Direction direction, float f) {
      return Math.abs(MathHelper.wrapDegrees(computeFloat(direction) - f));
   }

   public static float computeFloat(Direction direction) {
      return switch (direction) {
         case SOUTH -> 0.0F;
         case WEST -> 90.0F;
         case NORTH -> 180.0F;
         case EAST -> 270.0F;
         default -> 0.0F;
      };
   }

   public void apply(BlockPos blockPos) {
      if (this.set.add(blockPos)) {
         this.list.add(blockPos);
      }
   }

   public int getIntAlt() {
      if (REF_26.getBooleanAlt() && matches(MC.options.sneakKey.getBoundKeyTranslationKey())) {
         return 1;
      } else {
         return matches(MC.options.jumpKey.getBoundKeyTranslationKey()) && !DataComponent15.check() && DataComponent15.checkNext() ? 0 : REF_21.getInteger();
      }
   }

   public static int computeInt(BlockPos blockPos, BlockPos blockPos2) {
      return Math.abs(blockPos2.getX() - blockPos.getX()) + Math.abs(blockPos2.getZ() - blockPos.getZ());
   }

   public static boolean matchesAlt(BlockPos blockPos) {
      ClientWorld world2 = MC.world;
      return world2 != null && matches(world2.getBlockState(blockPos));
   }

   public static boolean matches(BlockState blockState) {
      return blockState.getBlock() instanceof SnowBlock ? (Integer)blockState.get(SnowBlock.LAYERS) == 1 : blockState.isReplaceable();
   }

   public static boolean matchesAlt(BlockState blockState) {
      return !blockState.isAir() && !blockState.isReplaceable() && blockState.getFluidState().isEmpty();
   }

   public Scaffold.Entry2 compute(BlockPos blockPos, BlockPos blockPos2, int i) {
      ClientWorld world2 = MC.world;
      ClientPlayerEntity player2 = MC.player;
      if (world2 != null && player2 != null) {
         if (!matchesAlt(blockPos2)) {
            return null;
         }

         if (!matches(blockPos2)) {
            return null;
         }

         Vec3d vec = player2.getEyePos();
         Vec3d vec2 = Vec3d.ofCenter(blockPos2);

         for (Direction dir : this.compute(blockPos, blockPos2)) {
            BlockPos blockPos4 = blockPos2.offset(dir);
            Direction dir2 = dir.getOpposite();
            BlockState state = world2.getBlockState(blockPos4);
            if (matchesAlt(state)) {
               Vec3d vec3 = Vec3d.ofCenter(blockPos4);
               if (flag || this.matches(dir) || !(vec.squaredDistanceTo(vec2) >= vec.squaredDistanceTo(vec3))) {
                  Vec3d vec4 = vec3.add(dir2.getOffsetX() * 0.5, dir2.getOffsetY() * 0.5, dir2.getOffsetZ() * 0.5);
                  Scaffold.Entry2 entry2 = new Scaffold.Entry2(blockPos2, blockPos4, vec4, dir2, i);
                  if (!this.matchesExt(entry2)) {
                     boolean flag2 = vec.squaredDistanceTo(vec4) <= getDoubleAlt();
                     if (!this.matchesCore(entry2) && !this.matchesMain(entry2)) {
                        Scaffold.Entry mapEntry = this.compute(blockPos4, dir2);
                        if (mapEntry != null) {
                           return new Scaffold.Entry2(blockPos2, blockPos4, mapEntry.vec3dAlt(), dir2, i);
                        }
                     } else if (flag2) {
                        return entry2;
                     }
                  }
               }
            }
         }

         return null;
      } else {
         return null;
      }
   }

   public Scaffold.Entry2 computeAlt(BlockPos blockPos, BlockPos blockPos2, int i) {
      ClientWorld world2 = MC.world;
      ClientPlayerEntity player2 = MC.player;
      if (world2 != null && player2 != null) {
         if (!matchesAlt(blockPos2)) {
            return null;
         }

         if (!matches(blockPos2)) {
            return null;
         }

         Vec3d vec = player2.getEyePos();
         Vec3d vec2 = Vec3d.ofCenter(blockPos2);
         Scaffold.Entry2 entry2 = null;
         double dVal = Double.MAX_VALUE;

         for (Direction dir : this.compute(blockPos, blockPos2)) {
            BlockPos blockPos4 = blockPos2.offset(dir);
            Direction dir2 = dir.getOpposite();
            BlockState state = world2.getBlockState(blockPos4);
            if (matchesAlt(state)) {
               Vec3d vec3 = Vec3d.ofCenter(blockPos4);
               if (flag) {
                  Vec3d vec4 = vec3.add(dir2.getOffsetX() * 0.5, dir2.getOffsetY() * 0.5, dir2.getOffsetZ() * 0.5);
                  if (vec.squaredDistanceTo(vec4) <= getDoubleAlt()) {
                     return new Scaffold.Entry2(blockPos2, blockPos4, vec4, dir2, i);
                  }
               } else {
                  Scaffold.Entry mapEntry = this.compute(blockPos4, dir2);
                  if (mapEntry != null) {
                     double dVal2 = mapEntry.valueAltAlt()
                        + mapEntry.getDouble() * 0.01
                        + Math.abs(vec.squaredDistanceTo(vec2) - vec.squaredDistanceTo(vec3)) * 0.001
                        + computeDouble(dir2)
                        + this.computeDouble(blockPos, blockPos2, blockPos4);
                     if (dVal2 < dVal) {
                        entry2 = new Scaffold.Entry2(blockPos2, blockPos4, mapEntry.vec3dAlt(), dir2, i);
                        dVal = dVal2;
                     }
                  }
               }
            }
         }

         return entry2;
      } else {
         return null;
      }
   }

   public Scaffold.Entry compute(BlockPos blockPos, Direction direction) {
      ClientPlayerEntity player2 = MC.player;
      if (player2 != null && blockPos != null && direction != null) {
         Vec3d vec = player2.getEyePos();
         Vec3d vec2 = computeVec3d(blockPos, direction);
         double dVal = getDoubleExtra();
         double dVal2 = dVal * dVal;
         float fVal = DataComponent18.REF.getFloat();
         float fVal2 = DataComponent18.REF.getFloatAlt();
         float[] fValArr = this.compute(vec2);
         BlockHitResult blockHitResult2 = DataComponent18.REF.computeBlockHitResult(fVal, fVal2, dVal);
         Scaffold.Entry mapEntry = null;
         Vec3d vec3 = null;
         double dVal3 = 0.0;
         double dVal4 = Double.MAX_VALUE;
         if (this.matches(blockHitResult2, blockPos, direction)) {
            Vec3d vec4 = blockHitResult2.getPos();
            mapEntry = new Scaffold.Entry(vec4, 0.0, vec.squaredDistanceTo(vec4));
            if (matches(vec4, blockPos, direction)) {
               vec3 = vec4;
               dVal3 = mapEntry.getDouble();
               dVal4 = this.computeDouble(vec4, new float[]{fVal, fVal2}, fVal, fVal2, vec, vec2, direction, true);
            }
         }

         Scaffold.Entry mapEntry2 = this.compute(blockPos, direction, vec, vec2, dVal, fVal, fVal2, mapEntry != null);
         if (mapEntry2 != null && mapEntry2.valueAltAlt() < dVal4) {
            vec3 = mapEntry2.vec3dAlt();
            dVal3 = mapEntry2.getDouble();
            dVal4 = mapEntry2.valueAltAlt();
         }

         BlockHitResult blockHitResult3 = DataComponent18.REF.computeBlockHitResult(fValArr[0], fValArr[1], dVal);
         if (this.matches(blockHitResult3, blockPos, direction)) {
            Vec3d vec5 = blockHitResult3.getPos();
            double dVal5 = this.computeDouble(vec5, fValArr, fVal, fVal2, vec, vec2, direction, mapEntry != null);
            if (dVal5 < dVal4) {
               vec3 = vec5;
               dVal3 = vec.squaredDistanceTo(vec5);
               dVal4 = dVal5;
            }
         }

         int num = computeInt(direction, Direction.EAST, Direction.WEST);
         int num2 = computeInt(direction, Direction.UP, Direction.DOWN);
         int num3 = computeInt(direction, Direction.SOUTH, Direction.NORTH);

         for (int num4 = 0; num4 < num; num4++) {
            double dVal6 = computeDouble(direction, Direction.EAST, Direction.WEST, num4);

            for (int num5 = 0; num5 < num2; num5++) {
               double dVal7 = computeDouble(direction, Direction.UP, Direction.DOWN, num5);

               for (int num6 = 0; num6 < num3; num6++) {
                  double dVal8 = computeDouble(direction, Direction.SOUTH, Direction.NORTH, num6);
                  Vec3d vec6 = new Vec3d(blockPos.getX() + dVal6, blockPos.getY() + dVal7, blockPos.getZ() + dVal8);
                  double dVal9 = vec.squaredDistanceTo(vec6);
                  if (!(dVal9 > dVal2)) {
                     float[] fValArr2 = this.compute(vec6);
                     BlockHitResult blockHitResult4 = DataComponent18.REF.computeBlockHitResult(fValArr2[0], fValArr2[1], dVal);
                     if (this.matches(blockHitResult4, blockPos, direction)) {
                        Vec3d vec7 = blockHitResult4.getPos();
                        double dVal10 = this.computeDouble(vec7, fValArr2, fVal, fVal2, vec, vec2, direction, mapEntry != null);
                        if (dVal10 < dVal4) {
                           dVal4 = dVal10;
                           dVal3 = vec.squaredDistanceTo(vec7);
                           vec3 = vec7;
                        }
                     }
                  }
               }
            }
         }

         return vec3 != null ? new Scaffold.Entry(vec3, dVal4, dVal3) : mapEntry;
      } else {
         return null;
      }
   }

   public Scaffold.Entry compute(BlockPos blockPos, Direction direction, Vec3d vec3d, Vec3d vec3d2, double d, float f, float g, boolean bl) {
      Float fObj = this.getFloat();
      if (fObj == null) {
         return null;
      }

      Scaffold.Entry mapEntry = null;
      double dVal = Double.MAX_VALUE;
      double dVal2 = d * d;

      for (int num = 0; num < 8; num++) {
         float fVal = MathHelper.wrapDegrees(fObj + num * 45.0F);
         Vec3d vec = computeVec3d(blockPos, direction, vec3d, vec3d2, fVal, g);
         if (vec != null && !(vec3d.squaredDistanceTo(vec) > dVal2)) {
            float fVal2 = this.compute(vec)[1];
            BlockHitResult blockHitResult2 = DataComponent18.REF.computeBlockHitResult(fVal, fVal2, d);
            if (this.matches(blockHitResult2, blockPos, direction)) {
               Vec3d vec2 = blockHitResult2.getPos();
               if (matches(vec2, vec3d2, direction)) {
                  double dVal3 = vec3d.squaredDistanceTo(vec2);
                  double dVal4 = this.computeDouble(vec2, new float[]{fVal, fVal2}, f, g, vec3d, vec3d2, direction, bl);
                  if (dVal4 < dVal) {
                     mapEntry = new Scaffold.Entry(vec2, dVal4, dVal3);
                     dVal = dVal4;
                  }
               }
            }
         }
      }

      return mapEntry;
   }

   public static Vec3d computeVec3d(BlockPos blockPos, Direction direction, Vec3d vec3d, Vec3d vec3d2, float f, float g) {
      double dVal = Math.toRadians(f);
      double dVal2 = -Math.sin(dVal);
      double dVal3 = Math.cos(dVal);
      double dVal4 = 0.06251;
      double dVal5 = blockPos.getX() + dVal4;
      double dVal6 = blockPos.getX() + 1.0 - dVal4;
      double dVal7 = blockPos.getY() + dVal4;
      double dVal8 = blockPos.getY() + 1.0 - dVal4;
      double dVal9 = blockPos.getZ() + dVal4;
      double dVal10 = blockPos.getZ() + 1.0 - dVal4;
      double dVal11 = Math.tan(Math.toRadians(g));
      if (direction.getAxis() == Axis.X) {
         if (Math.abs(dVal2) <= 1.0E-5) {
            return null;
         } else {
            double dVal12 = direction == Direction.EAST ? blockPos.getX() + 1.0 : blockPos.getX();
            double dVal13 = (dVal12 - vec3d.x) / dVal2;
            if (dVal13 <= 1.0E-5) {
               return null;
            } else {
               double dVal14 = vec3d.z + dVal3 * dVal13;
               if (!(dVal14 < dVal9) && !(dVal14 > dVal10)) {
                  double dVal15 = TweenComponent.computeDouble(vec3d.y - dVal11 * dVal13, dVal7, dVal8);
                  return new Vec3d(dVal12, dVal15, dVal14);
               } else {
                  return null;
               }
            }
         }
      } else if (direction.getAxis() == Axis.Z) {
         if (Math.abs(dVal3) <= 1.0E-5) {
            return null;
         } else {
            double dVal16 = direction == Direction.SOUTH ? blockPos.getZ() + 1.0 : blockPos.getZ();
            double dVal17 = (dVal16 - vec3d.z) / dVal3;
            if (dVal17 <= 1.0E-5) {
               return null;
            } else {
               double dVal18 = vec3d.x + dVal2 * dVal17;
               if (!(dVal18 < dVal5) && !(dVal18 > dVal6)) {
                  double dVal19 = TweenComponent.computeDouble(vec3d.y - dVal11 * dVal17, dVal7, dVal8);
                  return new Vec3d(dVal18, dVal19, dVal16);
               } else {
                  return null;
               }
            }
         }
      } else {
         double[] dValArr = compute(vec3d.x, dVal2, dVal5, dVal6);
         double[] dValArr2 = compute(vec3d.z, dVal3, dVal9, dVal10);
         if (dValArr != null && dValArr2 != null) {
            double dVal20 = Math.max(1.0E-5, Math.max(dValArr[0], dValArr2[0]));
            double dVal21 = Math.min(dValArr[1], dValArr2[1]);
            if (dVal20 > dVal21) {
               return null;
            }

            double dVal22 = direction == Direction.UP ? blockPos.getY() + 1.0 : blockPos.getY();
            double dVal23 = (vec3d2.x - vec3d.x) * dVal2 + (vec3d2.z - vec3d.z) * dVal3;
            if (Math.abs(dVal11) > 1.0E-5) {
               double dVal24 = (vec3d.y - dVal22) / dVal11;
               if (Double.isFinite(dVal24) && dVal24 > 0.0) {
                  dVal23 = dVal24;
               }
            }

            double dVal25 = TweenComponent.computeDouble(dVal23, dVal20, dVal21);
            return new Vec3d(vec3d.x + dVal2 * dVal25, dVal22, vec3d.z + dVal3 * dVal25);
         } else {
            return null;
         }
      }
   }

   public static double[] compute(double d, double e, double f, double g) {
      if (!(Math.abs(e) <= 1.0E-5)) {
         double dVal = (f - d) / e;
         double dVal2 = (g - d) / e;
         return new double[]{Math.min(dVal, dVal2), Math.max(dVal, dVal2)};
      } else {
         return d >= f && d <= g ? new double[]{Double.NEGATIVE_INFINITY, Double.POSITIVE_INFINITY} : null;
      }
   }

   public static int computeInt(Direction direction, Direction direction2, Direction direction3) {
      return direction != direction2 && direction != direction3 ? 16 : 1;
   }

   public static double computeDouble(Direction direction, Direction direction2, Direction direction3, int i) {
      if (direction == direction2) {
         return 1.0;
      } else {
         return direction == direction3 ? 0.0 : (i + 0.5) / 16.0;
      }
   }

   public boolean check_32() {
      return REF_12.getText().equalsIgnoreCase("math") && !this.checkMain();
   }

   public static double getDoubleExtra() {
      return MC.player != null ? MC.player.getBlockInteractionRange() : 4.5;
   }

   public static double getDoubleAlt() {
      double dVal = getDoubleExtra();
      return dVal * dVal;
   }

   public double computeDouble(float[] fs, float f, float g) {
      float fVal = Math.abs(MathHelper.wrapDegrees(fs[0] - f));
      float fVal2 = Math.abs(fs[1] - g);
      return fVal + fVal2 + this.computeDouble(fs[0]);
   }

   public double computeDouble(Vec3d vec3d, float[] fs, float f, float g, Vec3d vec3d2, Vec3d vec3d3, Direction direction, boolean bl) {
      double dVal = computeDouble(vec3d, vec3d3, direction);
      double dVal2 = this.computeDouble(fs, f, g) + vec3d2.squaredDistanceTo(vec3d) * 0.001 + dVal * 0.12;
      if (!matches(vec3d, vec3d3, direction)) {
         dVal2 += 4.0;
      }

      if (bl) {
         dVal2 += dVal * 1.5;
      }

      return dVal2;
   }

   public double computeDouble(float f) {
      Float fObj = this.getFloat();
      if (fObj == null) {
         return 0.0;
      }

      double dVal = computeFloatAlt(f, fObj) * 1.35;
      return dVal + this.computeDoubleAlt(DataComponent18.REF.getFloat(), f, fObj);
   }

   public Float getFloat() {
      return !DataComponent16.matches(DataComponent13.class) ? null : this.getFloatMain();
   }

   public static float computeFloatAlt(float f, float g) {
      return Math.abs(computeFloat(f, g));
   }

   public static float computeFloat(float f, float g) {
      return DataComponent13.computeFloat(g, f);
   }

   public double computeDoubleAlt(float f, float g, float h) {
      float fVal = MathHelper.wrapDegrees(g - f);
      if (Math.abs(fVal) <= 0.01F) {
         return 0.0;
      }

      if (check_15()) {
         return this.computeDouble(f, fVal, h) * getDoubleCore();
      }

      double dVal = Math.min(REF_14.getFloatAlt(), REF_13.getFloatAlt());
      double dVal2 = Math.max(REF_14.getFloatAlt(), REF_13.getFloatAlt());
      double dVal3 = (dVal + dVal2) * 0.5;
      double dVal4 = 0.0;
      int num = 0;
      if (dVal > 0.01F) {
         dVal4 += computeDouble(f, fVal, h, dVal);
         num++;
      }

      if (dVal3 > 0.01F && Math.abs(dVal3 - dVal) > 0.01F) {
         dVal4 += computeDouble(f, fVal, h, dVal3);
         num++;
      }

      if (dVal2 > 0.01F && Math.abs(dVal2 - dVal3) > 0.01F) {
         dVal4 += computeDouble(f, fVal, h, dVal2);
         num++;
      }

      return num == 0 ? 0.0 : dVal4 / num * getDoubleCore();
   }

   public double computeDouble(float f, float g, float h) {
      if (!REF_15.getBooleanAlt()) {
         return this.computeDouble(f, g, h, 0.0F);
      }

      float fVal = 0.04F;
      double dVal = this.computeDouble(f, g, h, TweenComponent.computeFloat(this.amountMain - fVal, -0.08F, 0.08F));
      double dVal2 = this.computeDouble(f, g, h, this.amountMain);
      double dVal3 = this.computeDouble(f, g, h, TweenComponent.computeFloat(this.amountMain + fVal, -0.08F, 0.08F));
      return (dVal + dVal2 * 2.0 + dVal3) * 0.25;
   }

   public double computeDouble(float f, float g, float h, float i) {
      float fVal = Math.min(REF_14.getFloatAlt(), REF_13.getFloatAlt());
      float fVal2 = Math.max(REF_14.getFloatAlt(), REF_13.getFloatAlt());
      float fVal3 = Math.max(1.5F, (fVal2 - fVal) * 0.18F);
      float fVal4 = Math.max(2.0F, (fVal2 - fVal) * 0.26F);
      float fVal5 = Float.isFinite(this.amountAlt) ? this.amountAlt : fVal;
      double dVal = Math.abs(g);
      double dVal2 = Math.signum(g);
      double dVal3 = 0.0;
      float fVal6 = computeFloat(f, h);
      double dVal4 = 0.0;
      double dVal5 = 0.0;

      int num;
      for (num = 0; num < 8 && dVal3 < dVal; num++) {
         float fVal7 = (float)(dVal - dVal3);
         float fVal8 = computeFloat(fVal, fVal2, fVal7, 90.0F, 0.18F, i);
         fVal5 = computeFloat(fVal5, fVal8, fVal, fVal3, fVal4);
         if (fVal5 <= 0.01F) {
            break;
         }

         dVal3 += Math.min(fVal7, fVal5);
         float fVal9 = MathHelper.wrapDegrees((float)(f + dVal2 * dVal3));
         float fVal10 = computeFloat(fVal9, h);
         dVal4 += Math.abs(fVal10);
         dVal5 += Math.abs(MathHelper.wrapDegrees(fVal10 - fVal6));
         fVal6 = fVal10;
      }

      return num == 0 ? 0.0 : dVal4 / num * 0.24 + dVal5 * 0.32;
   }

   public static double computeDouble(float f, float g, float h, double d) {
      double dVal = Math.abs(g);
      double dVal2 = Math.signum(g);
      int num = Math.min(8, Math.max(1, (int)Math.ceil(dVal / d)));
      float fVal = computeFloat(f, h);
      double dVal3 = 0.0;
      double dVal4 = 0.0;

      for (int num2 = 1; num2 <= num; num2++) {
         double dVal5 = Math.min(dVal, d * num2);
         float fVal2 = MathHelper.wrapDegrees((float)(f + dVal2 * dVal5));
         float fVal3 = computeFloat(fVal2, h);
         dVal3 += Math.abs(fVal3);
         dVal4 += Math.abs(MathHelper.wrapDegrees(fVal3 - fVal));
         fVal = fVal3;
      }

      return dVal3 / num * 0.24 + dVal4 * 0.32;
   }

   public static double getDoubleCore() {
      ClientPlayerEntity player2 = MC.player;
      if (player2 == null) {
         return 1.0;
      }

      double dVal = DataComponent15.computeDouble(player2.getVelocity().x, player2.getVelocity().z);
      double dVal2 = TweenComponent.computeDouble(dVal / 0.28, 0.35, 1.5);
      if (!player2.isOnGround()) {
         dVal2 *= 1.15;
      }

      return dVal2;
   }

   public static boolean matches(Vec3d vec3d, BlockPos blockPos, Direction direction) {
      return matches(vec3d, computeVec3d(blockPos, direction), direction);
   }

   public static boolean matches(Vec3d vec3d, Vec3d vec3d2, Direction direction) {
      double dVal = Math.abs(vec3d.x - vec3d2.x);
      double dVal2 = Math.abs(vec3d.y - vec3d2.y);
      double dVal3 = Math.abs(vec3d.z - vec3d2.z);
      double dVal4 = 0.4375;

      return switch (direction.getAxis()) {
         case X -> dVal2 <= dVal4 && dVal3 <= dVal4;
         case Y -> dVal <= dVal4 && dVal3 <= dVal4;
         case Z -> dVal <= dVal4 && dVal2 <= dVal4;
         default -> throw new MatchException(null, null);
      };
   }

   public static double computeDouble(Vec3d vec3d, Vec3d vec3d2, Direction direction) {
      double dVal = (vec3d.x - vec3d2.x) * 2.0;
      double dVal2 = (vec3d.y - vec3d2.y) * 2.0;
      double dVal3 = (vec3d.z - vec3d2.z) * 2.0;

      return switch (direction.getAxis()) {
         case X -> dVal2 * dVal2 + dVal3 * dVal3;
         case Y -> dVal * dVal + dVal3 * dVal3;
         case Z -> dVal * dVal + dVal2 * dVal2;
         default -> throw new MatchException(null, null);
      };
   }

   public static Vec3d computeVec3d(BlockPos blockPos, Direction direction) {
      return Vec3d.ofCenter(blockPos).add(direction.getOffsetX() * 0.5, direction.getOffsetY() * 0.5, direction.getOffsetZ() * 0.5);
   }

   public double computeDouble(Scaffold.Entry2 arg) {
      float[] fValArr = this.compute(arg.vec3dAlt());
      return this.computeDouble(fValArr, DataComponent18.REF.getFloat(), DataComponent18.REF.getFloatAlt())
         + computeDouble(arg.countAlt())
         + computeDouble(arg.directionAlt());
   }

   public double computeDoubleNext(BlockPos blockPos, Scaffold.Entry2 arg) {
      return this.computeDouble(arg) + this.computeDouble(blockPos, arg) + this.computeDouble(blockPos, arg.blockPosAltAlt(), arg.getBlockPos());
   }

   public static double computeDouble(int i) {
      return i * 4.0;
   }

   public static double computeDouble(Direction direction) {
      return direction == Direction.UP
         ? 0.0
         : (direction != Direction.NORTH && direction != Direction.SOUTH && direction != Direction.WEST && direction != Direction.EAST ? 0.1 : 0.05);
   }

   public boolean matches(Direction direction) {
      return direction == Direction.UP && check_29();
   }

   public boolean matches(Scaffold.Entry2 arg, int i) {
      ClientWorld world2 = MC.world;
      ClientPlayerEntity player2 = MC.player;
      ClientPlayerInteractionManager clientPlayerInteractionManager = MC.interactionManager;
      if (world2 == null || player2 == null || clientPlayerInteractionManager == null) {
         return false;
      }

      if (!matchesAlt(arg.blockPosAltAlt())) {
         return true;
      }

      if (!matchesAlt(world2.getBlockState(arg.getBlockPos()))) {
         return false;
      }

      try {
         Hand hand = i == -1 ? Hand.OFF_HAND : Hand.MAIN_HAND;
         ItemStack stack = hand == Hand.OFF_HAND ? player2.getOffHandStack() : player2.getInventory().getStack(i);
         if (!this.matches(arg.blockPosAltAlt(), stack)) {
            return false;
         }

         if (!player2.getAbilities().creativeMode && computeInt(player2.getInventory(), i) <= 0) {
            return false;
         }

         if (hand == Hand.MAIN_HAND) {
            this.apply(i);
         }

         BlockHitResult blockHitResult2 = new BlockHitResult(arg.vec3dAlt(), arg.directionAlt(), arg.getBlockPos(), false);
         if (!REF_12.getText().equalsIgnoreCase("none") && !this.matchesAux(arg) && !this.matchesCore(arg)) {
            BlockHitResult blockHitResult3 = this.computeBlockHitResultAlt(arg);
            if (blockHitResult3 == null) {
               return false;
            }

            if (!this.matches(arg) && this.computeBlockHitResult(arg) == null) {
               return false;
            }

            blockHitResult2 = blockHitResult3;
         }

         boolean flag2 = clientPlayerInteractionManager.interactBlock(player2, hand, blockHitResult2).isAccepted();
         if (flag2) {
            if (checkNext()) {
               DataComponent17.apply(7);
            }

            applyAlt(i);
            this.blockPos = new BlockPos(arg.blockPosAltAlt().getX(), arg.blockPosAltAlt().getY(), arg.blockPosAltAlt().getZ());
            if (MC.player != null && !MC.player.isOnGround()) {
               this.flag_15 = true;
            }

            this.refExtra.apply(this.blockPos, 900L);
            flagNext = true;
            if (this.matches(player2)) {
               this.flagAux = true;
            }

            this.updateEx();
            if (check()) {
               this.flagCore = true;
            }

            DataComponent7.REF.apply(hand, REFAlt.getText());
         }

         return flag2;
      } catch (Exception err) {
         return false;
      }
   }

   public boolean matches(BlockPos blockPos, ItemStack itemStack) {
      return blockPos != null && itemStack != null && itemStack.getItem() instanceof BlockItem blockItem
         ? this.matches(blockPos, blockItem.getBlock().getDefaultState())
         : false;
   }

   public boolean matches(BlockPos blockPos, BlockState blockState) {
      ClientWorld world2 = MC.world;
      ClientPlayerEntity player2 = MC.player;
      if (world2 != null && player2 != null && blockPos != null && blockState != null) {
         VoxelShape voxelShape = blockState.getCollisionShape(world2, blockPos);
         return voxelShape.isEmpty() ? true : !matches(blockPos, voxelShape.getBoundingBoxes(), player2.getBoundingBox());
      } else {
         return false;
      }
   }

   public static boolean matches(BlockPos blockPos) {
      ClientPlayerEntity player2 = MC.player;
      if (player2 != null && blockPos != null) {
         Box box3 = new Box(blockPos);
         return !matches(box3, player2.getBoundingBox());
      } else {
         return false;
      }
   }

   public static boolean matches(BlockPos blockPos, List<Box> list, Box box) {
      if (list != null && box != null) {
         for (Box box3 : list) {
            if (matches(box3.offset(blockPos), box)) {
               return true;
            }
         }

         return false;
      } else {
         return true;
      }
   }

   public static boolean matches(Box box, Box box2) {
      return box != null && box2 != null && box.intersects(box2.contract(1.0E-7));
   }

   public boolean matchesAlt(Scaffold.Entry2 arg) {
      if (REF_12.getText().equalsIgnoreCase("none")) {
         return true;
      } else if (this.matchesCore(arg)) {
         return true;
      } else {
         return this.matchesMain(arg)
            ? DataComponent18.REF.check() && DataComponent16.count > 1 && this.matches_11(arg)
            : DataComponent18.REF.check()
               && DataComponent16.count > 1
               && this.computeBlockHitResultAlt(arg) != null
               && (this.matches(arg) || this.computeBlockHitResult(arg) != null);
      }
   }

   public boolean matches(Scaffold.Entry2 arg) {
      if (arg != null && InputComponent17.checkAlt()) {
         float[] fValArr = this.compute(arg.vec3dAlt());
         return InputComponent17.matches(fValArr[0], fValArr[1], 15.0F);
      } else {
         return false;
      }
   }

   public BlockHitResult computeBlockHitResult(Scaffold.Entry2 arg) {
      if (!InputComponent17.checkAlt()) {
         return null;
      }

      BlockHitResult blockHitResult2 = DataComponent18.REF.computeBlockHitResult(InputComponent17.getFloatAlt(), InputComponent17.getFloat(), getDoubleExtra());
      return this.matches(blockHitResult2, arg) ? blockHitResult2 : null;
   }

   public boolean checkMain() {
      if (check_29()) {
         return true;
      } else {
         return this.check_16() ? true : check_34() && REF_19.getBooleanAlt();
      }
   }

   public boolean matchesCore(Scaffold.Entry2 arg) {
      return flag || this.checkMain() || this.matchesEx(arg);
   }

   public boolean check_19() {
      if (!this.flagCore) {
         return false;
      }

      this.flagCore = false;
      DataComponent18.REF.update();
      return REF_18.getBooleanAlt();
   }

   public static boolean check_14() {
      return REF_12.getText().equalsIgnoreCase("math") || REF_12.getText().equalsIgnoreCase("simple") || REF_12.getText().equalsIgnoreCase("backwards");
   }

   public static boolean checkExtra() {
      return REF_12.getText().equalsIgnoreCase("math") && !check();
   }

   public static boolean check_34() {
      return check_14();
   }

   public static boolean checkAlt() {
      return REF.getText().equalsIgnoreCase("telly") && REF_12.getText().equalsIgnoreCase("math") && check_34() && !REF_19.getBooleanAlt();
   }

   public boolean check_35() {
      return REF_20.getBooleanAlt() && checkAlt();
   }

   public void applyNext(ClientPlayerEntity clientPlayerEntity) {
      if (!this.check_35() || clientPlayerEntity == null || clientPlayerEntity.isOnGround()) {
         this.flagAux = false;
      }
   }

   public boolean matches(ClientPlayerEntity clientPlayerEntity) {
      return this.check_35() && clientPlayerEntity != null && !clientPlayerEntity.isOnGround();
   }

   public boolean check_16() {
      ClientPlayerEntity player2 = MC.player;
      return this.flagAux && this.check_35() && player2 != null && !player2.isOnGround();
   }

   public boolean matchesAux(Scaffold.Entry2 arg) {
      return REF_12.getText().equalsIgnoreCase("simple") || REF_12.getText().equalsIgnoreCase("backwards") && !this.matchesExtra(arg);
   }

   public boolean matchesMain(Scaffold.Entry2 arg) {
      return REF_12.getText().equalsIgnoreCase("simple") || REF_12.getText().equalsIgnoreCase("backwards") && !this.matchesExtra(arg);
   }

   public boolean matchesExtra(Scaffold.Entry2 arg) {
      return matches_10(arg);
   }

   public boolean matchesEx(Scaffold.Entry2 arg) {
      return matches_10(arg);
   }

   public boolean matchesExt(Scaffold.Entry2 arg) {
      return !flag && this.matchesNext(arg);
   }

   public static boolean matches_10(Scaffold.Entry2 arg) {
      return arg != null && REF_12.getText().equalsIgnoreCase("backwards") && arg.countAlt() >= 2;
   }

   public boolean matchesNext(Scaffold.Entry2 arg) {
      if (arg != null && REF_12.getText().equalsIgnoreCase("backwards")) {
         float fVal = this.compute(arg.vec3dAlt())[0];
         float fVal2 = Math.abs(MathHelper.wrapDegrees(fVal - DataComponent18.REF.getFloat()));
         return fVal2 >= 90.0F;
      } else {
         return false;
      }
   }

   public static boolean check() {
      return (REF_12.getText().equalsIgnoreCase("math") || REF_12.getText().equalsIgnoreCase("simple")) && REF_17.getBooleanAlt();
   }

   public float getFloatSub() {
      return this.computeFloat(Math.min(REF_14.getFloatAlt(), REF_13.getFloatAlt()), Math.max(REF_14.getFloatAlt(), REF_13.getFloatAlt()), this.refMain);
   }

   public float getFloatExtra() {
      float[] fValArr = getAlt();
      return this.computeFloat(fValArr[0], fValArr[1], this.refSub);
   }

   public float computeFloat(float f, float g, Scaffold.Part3 arg) {
      float fVal = TweenComponent.computeFloat(Math.min(f, g), 0.0F, 180.0F);
      float fVal2 = TweenComponent.computeFloat(Math.max(f, g), fVal, 180.0F);
      float fVal3 = (fVal + fVal2) * 0.5F;
      if (REF_15.getBooleanAlt() && !(fVal2 - fVal <= 0.01F)) {
         ClientPlayerEntity player2 = MC.player;
         int num = player2 != null ? player2.age : 0;
         if (arg.count == num && Float.isFinite(arg.amount)) {
            return arg.amount;
         }

         arg.amount = Float.isFinite(arg.amount) ? TweenComponent.computeFloat(arg.amount, fVal, fVal2) : fVal3;
         if (Float.isFinite(arg.amountAlt) && num < arg.countAlt) {
            arg.amountAlt = TweenComponent.computeFloat(arg.amountAlt, fVal, fVal2);
         } else {
            arg.amountAlt = (DataComponent11.computeFloat(fVal, fVal2) + DataComponent11.computeFloat(fVal, fVal2)) * 0.5F;
            arg.countAlt = num + DataComponent11.computeInt(3, 7);
         }

         float fVal4 = Math.max(0.75F, (fVal2 - fVal) * 0.12F);
         arg.amount = arg.amount + TweenComponent.computeFloat(arg.amountAlt - arg.amount, -fVal4, fVal4);
         arg.count = num;
         return arg.amount;
      } else {
         arg.update();
         return fVal3;
      }
   }

   public static boolean checkNext() {
      return REF.getText().equalsIgnoreCase("telly");
   }

   public static boolean check_29() {
      return REF_26.getBooleanAlt() && matches(MC.options.sneakKey.getBoundKeyTranslationKey());
   }

   public void apply(BlockPos blockPos, Scaffold.Entry2 arg, Scaffold.Entry2 arg2, boolean bl) {
      if (!REF_12.getText().equalsIgnoreCase("none")) {
         if (this.check_17()) {
            this.applyNext(arg != null ? arg : arg2);
         } else if (REF_12.getText().equalsIgnoreCase("simple")) {
            if (!check() || bl && arg != null) {
               this.updateMain();
            }
         } else if (REF_12.getText().equalsIgnoreCase("backwards")) {
            if (bl && arg != null && this.matchesExtra(arg)) {
               this.applyAlt(arg);
            } else {
               this.apply(bl ? arg : null);
            }
         } else if (!checkNext() && !check() && !flagAlt && arg2 == null && (!bl || arg == null) && this.matchesNext(blockPos)) {
            this.updateMain();
         } else {
            if (bl && arg != null) {
               this.applyAlt(arg);
            } else if (arg2 != null) {
               this.applyAlt(arg2);
            }
         }
      }
   }

   public boolean matchesNext(BlockPos blockPos) {
      ClientPlayerEntity player2 = MC.player;
      ClientWorld world2 = MC.world;
      if (player2 != null && world2 != null && blockPos != null) {
         int num = Math.min(1, this.getIntAlt());
         if (num < 1) {
            return false;
         }

         Vec3d vec = this.getVec3d();
         double dVal = Math.sqrt(vec.x * vec.x + vec.z * vec.z);
         if (dVal <= 1.0E-6) {
            return false;
         }

         for (int num2 = 1; num2 <= num; num2++) {
            double dVal2 = num2 / dVal;
            Mutable mutPos = new Mutable(MathHelper.floor(player2.getX() + vec.x * dVal2), blockPos.getY(), MathHelper.floor(player2.getZ() + vec.z * dVal2));
            if (!mutPos.equals(blockPos) && matches(world2.getBlockState(mutPos))) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public Scaffold.Entry2 compute(BlockPos blockPos) {
      if (!REF_12.getText().equalsIgnoreCase("math")) {
         return null;
      }

      ClientPlayerEntity player2 = MC.player;
      ClientWorld world2 = MC.world;
      if (player2 != null && world2 != null) {
         Vec3d vec = this.getVec3d();
         if (vec.lengthSquared() <= 1.0E-6) {
            return null;
         } else {
            double dVal = DataComponent15.computeDouble(player2.getVelocity().x, player2.getVelocity().z);
            double dVal2 = computeDouble(dVal);
            if (dVal2 <= 1.0E-6) {
               return null;
            } else {
               Vec3d vec2 = player2.getEntityPos().add(vec.normalize().multiply(dVal2));
               Mutable mutPos = new Mutable(MathHelper.floor(vec2.x), computeInt((double)this.integer.intValue()), MathHelper.floor(vec2.z));
               if (!mutPos.equals(blockPos) && matchesAlt(mutPos)) {
                  return this.check_32() ? this.computeAlt(mutPos, mutPos, 0) : this.compute(mutPos, mutPos, 0);
               } else {
                  return null;
               }
            }
         }
      } else {
         return null;
      }
   }

   public static double computeDouble(double d) {
      double dVal = TweenComponent.computeDouble(Math.max(0.35, d * 2.0 + 0.15), 0.35, 0.85);
      return dVal * TweenComponent.computeDouble(REF_16.getFloatAlt().floatValue(), 0.0, 2.0);
   }

   public Vec3d getVec3d() {
      ClientPlayerEntity player2 = MC.player;
      if (player2 == null) {
         return Vec3d.ZERO;
      }

      Float fObj = !checkNext() ? this.getFloatMain() : null;
      if (fObj != null) {
         return DataComponent15.computeVec3d(fObj);
      }

      Vec3d vec = player2.getVelocity();
      Vec3d vec2 = new Vec3d(vec.x, 0.0, vec.z);
      if (vec2.lengthSquared() > 1.0E-4) {
         return vec2;
      }

      fObj = this.getFloatMain();
      return fObj != null ? DataComponent15.computeVec3d(fObj) : Vec3d.ZERO;
   }

   public void updateMain() {
      ClientPlayerEntity player2 = MC.player;
      if (player2 != null) {
         DataComponent17.update();
         float[] fValArr = this.get();
         DataComponent18.REF.apply(fValArr[0], fValArr[1], this.getFloatSub());
      }
   }

   public void apply(Scaffold.Entry2 arg) {
      ClientPlayerEntity player2 = MC.player;
      if (player2 != null) {
         DataComponent17.update();
         float[] fValArr = this.computeAlt(arg);
         DataComponent18.REF.apply(fValArr[0], fValArr[1], this.getFloatSub());
      }
   }

   public boolean matches_11(Scaffold.Entry2 arg) {
      float[] fValArr = this.compute(arg);
      if (fValArr == null) {
         return false;
      }

      float fVal = Math.abs(MathHelper.wrapDegrees(DataComponent18.REF.getFloat() - fValArr[0]));
      float fVal2 = Math.abs(DataComponent18.REF.getFloatAlt() - fValArr[1]);
      return fVal <= 5.0F && fVal2 <= 5.0F;
   }

   public float[] compute(Scaffold.Entry2 arg) {
      if (REF_12.getText().equalsIgnoreCase("simple")) {
         return this.get();
      } else {
         return REF_12.getText().equalsIgnoreCase("backwards") ? this.computeAlt(arg) : null;
      }
   }

   public float[] get() {
      ClientPlayerEntity player2 = MC.player;
      float fVal = DataComponent2.REF.computeFloat(this.getFloatNext() - 180.0F);
      float fVal2 = player2 != null && player2.isOnGround() ? 70.0F : 80.0F;
      return new float[]{fVal, fVal2};
   }

   public float[] computeAlt(Scaffold.Entry2 arg) {
      float fVal = MathHelper.wrapDegrees(this.getFloatNext() - 180.0F);
      float fVal2 = arg != null ? this.compute(arg.vec3dAlt())[1] : 85.0F;
      return new float[]{fVal, fVal2};
   }

   public boolean matches(ClientPlayerEntity clientPlayerEntity, int i) {
      Vec3d vec = clientPlayerEntity.getVelocity();
      Vec3d vec2 = clientPlayerEntity.getEntityPos();

      for (int num = 1; num <= 8; num++) {
         if (matchesAlt(BlockPos.ofFloored(vec2.x + vec.x * num, i, vec2.z + vec.z * num))) {
            return false;
         }
      }

      return true;
   }

   public void updateExt() {
      this.applyNext((Scaffold.Entry2)null);
   }

   public void applyNext(Scaffold.Entry2 arg) {
      ClientPlayerEntity player2 = MC.player;
      if (player2 != null && !REF_12.getText().equalsIgnoreCase("none")) {
         if (player2.isOnGround()) {
            if (!DataComponent17.checkNext()) {
               DataComponent18.REF.update();
            }

            this.longVal = 0L;
         } else if (!this.matches_12(player2)) {
            float fVal = this.getFloatAux();
            Float fObj = this.computeFloat(arg);
            float fVal2 = fObj != null ? fObj : (arg != null ? this.compute(arg.vec3dAlt())[1] : this.get()[1]);
            DataComponent17.update();
            DataComponent18.REF.apply(this.getFloatCore(), fVal2, fVal);
         }
      }
   }

   public float getFloatAux() {
      long longVal2 = System.nanoTime();
      float fVal = this.longVal == 0L ? 0.05F : (float)(longVal2 - this.longVal) / 1.0E9F;
      this.longVal = longVal2;
      fVal = TweenComponent.computeFloat(fVal, 0.004F, 0.075F);
      return TweenComponent.computeFloat(900.0F * fVal, 8.0F, 65.0F);
   }

   public Float computeFloat(Scaffold.Entry2 arg) {
      return REF_12.getText().equalsIgnoreCase("math") && !check() ? arg != null ? this.compute(arg.vec3dAlt())[1] : this.get()[1] : null;
   }

   public float getFloatCore() {
      float fVal = this.getFloatNext();
      float fVal2 = check_27() ? MathHelper.wrapDegrees(fVal) : fVal;
      return MathHelper.wrapDegrees(fVal2 + this.amount);
   }

   public static boolean check_27() {
      return REF_12.getText().equalsIgnoreCase("simple") || REF_12.getText().equalsIgnoreCase("backwards");
   }

   public BlockHitResult computeBlockHitResultAlt(Scaffold.Entry2 arg) {
      BlockHitResult blockHitResult2 = DataComponent18.REF
         .computeBlockHitResult(
            DataComponent18.REF.getFloat(), DataComponent18.REF.getFloatAlt(), MC.player != null ? MC.player.getBlockInteractionRange() : 4.5
         );
      return this.matches(blockHitResult2, arg) ? blockHitResult2 : null;
   }

   public boolean matches(BlockHitResult blockHitResult, Scaffold.Entry2 arg) {
      return this.matches(blockHitResult, arg.getBlockPos(), arg.directionAlt());
   }

   public boolean matches(BlockHitResult blockHitResult, BlockPos blockPos, Direction direction) {
      return blockHitResult != null && blockHitResult.getType() == Type.BLOCK
         ? blockHitResult.getBlockPos().equals(blockPos) && blockHitResult.getSide() == direction
         : false;
   }

   public void applyAlt(Scaffold.Entry2 arg) {
      DataComponent17.update();
      if (this.flag_18) {
         float[] fValArr = this.compute(arg.vec3dAlt());
         DataComponent18.REF.apply(fValArr[0], fValArr[1], 180.0F, 180.0F);
      } else if (!check_15()) {
         this.apply(arg.vec3dAlt(), this.getFloatSub());
      } else {
         Vec3d vec = this.computeVec3d(arg);
         float[] fValArr2 = this.compute(vec);
         float[] fValArr3 = this.compute(fValArr2[0], fValArr2[1]);
         DataComponent18.REF.apply(fValArr2[0], fValArr2[1], fValArr3[0], fValArr3[1]);
      }
   }

   public static boolean check_15() {
      return REF_12.getText().equalsIgnoreCase("math") && !check() && !check_29();
   }

   public Vec3d computeVec3d(Scaffold.Entry2 arg) {
      ClientPlayerEntity player2 = MC.player;
      if (player2 != null && arg != null) {
         int num = player2.age;
         if (matches(this.refNext, arg) && this.vec3d != null && num < this.countMain && this.matches(arg, this.vec3d)) {
            return this.vec3d;
         }

         double dVal = computeDouble(player2);

         for (int num2 = 0; num2 < 6; num2++) {
            double dVal2 = computeDoubleAlt(dVal);
            double dVal3 = computeDoubleAlt(dVal);
            Vec3d vec = computeVec3d(computeVec3d(arg.vec3dAlt(), arg.directionAlt(), dVal2, dVal3), arg.getBlockPos(), arg.directionAlt());
            if (this.matches(arg, vec)) {
               this.refNext = arg;
               this.vec3d = vec;
               this.countMain = num + DataComponent11.computeInt(8, 17);
               return vec;
            }
         }

         this.refNext = arg;
         this.vec3d = arg.vec3dAlt();
         this.countMain = num + DataComponent11.computeInt(6, 11);
         return arg.vec3dAlt();
      } else {
         return arg != null ? arg.vec3dAlt() : Vec3d.ZERO;
      }
   }

   public boolean matches(Scaffold.Entry2 arg, Vec3d vec3d) {
      ClientPlayerEntity player2 = MC.player;
      if (player2 != null && arg != null && vec3d != null) {
         if (player2.getEyePos().squaredDistanceTo(vec3d) > getDoubleAlt() + 1.0E-4) {
            return false;
         }

         if (!matches(vec3d, arg.getBlockPos(), arg.directionAlt())) {
            return false;
         }

         float[] fValArr = this.compute(arg.vec3dAlt());
         float[] fValArr2 = this.compute(vec3d);
         Float fObj = this.getFloat();
         if (fObj != null) {
            float fVal = computeFloat(fValArr[0], fObj);
            float fVal2 = computeFloat(fValArr2[0], fObj);
            if (Math.abs(MathHelper.wrapDegrees(fVal2 - fVal)) > 1.25F) {
               return false;
            }
         }

         BlockHitResult blockHitResult2 = DataComponent18.REF.computeBlockHitResult(fValArr2[0], fValArr2[1], getDoubleExtra());
         return this.matches(blockHitResult2, arg);
      } else {
         return false;
      }
   }

   public static Vec3d computeVec3d(Vec3d vec3d, Direction direction, double d, double e) {
      return switch (direction.getAxis()) {
         case X -> vec3d.add(0.0, d, e);
         case Y -> vec3d.add(d, 0.0, e);
         case Z -> vec3d.add(d, e, 0.0);
         default -> throw new MatchException(null, null);
      };
   }

   public static Vec3d computeVec3d(Vec3d vec3d, BlockPos blockPos, Direction direction) {
      double dVal = 0.06252;
      double dVal2 = TweenComponent.computeDouble(vec3d.x, blockPos.getX() + dVal, blockPos.getX() + 1.0 - dVal);
      double dVal3 = TweenComponent.computeDouble(vec3d.y, blockPos.getY() + dVal, blockPos.getY() + 1.0 - dVal);
      double dVal4 = TweenComponent.computeDouble(vec3d.z, blockPos.getZ() + dVal, blockPos.getZ() + 1.0 - dVal);
      if (direction == Direction.EAST) {
         dVal2 = blockPos.getX() + 1.0;
      } else if (direction == Direction.WEST) {
         dVal2 = blockPos.getX();
      } else if (direction == Direction.UP) {
         dVal3 = blockPos.getY() + 1.0;
      } else if (direction == Direction.DOWN) {
         dVal3 = blockPos.getY();
      } else if (direction == Direction.SOUTH) {
         dVal4 = blockPos.getZ() + 1.0;
      } else if (direction == Direction.NORTH) {
         dVal4 = blockPos.getZ();
      }

      return new Vec3d(dVal2, dVal3, dVal4);
   }

   public static double computeDouble(ClientPlayerEntity clientPlayerEntity) {
      double dVal = clientPlayerEntity.isOnGround() ? 0.055 : 0.03;
      double dVal2 = DataComponent15.computeDouble(clientPlayerEntity.getVelocity().x, clientPlayerEntity.getVelocity().z);
      double dVal3 = 1.0 - TweenComponent.computeDouble(dVal2 / 0.28, 0.0, 1.0) * 0.45;
      if (checkNext()) {
         dVal3 *= 0.75;
      }

      return dVal * dVal3;
   }

   public static double computeDoubleAlt(double d) {
      return (DataComponent11.computeDouble(-d, d) + DataComponent11.computeDouble(-d, d)) * 0.5;
   }

   public float[] compute(float f, float g) {
      ClientPlayerEntity player2 = MC.player;
      int num = player2 != null ? player2.age : 0;
      if (this.countSub == num && Float.isFinite(this.amountAlt) && Float.isFinite(this.amountNext)) {
         return new float[]{this.amountAlt, this.amountNext};
      }

      if (!REF_15.getBooleanAlt()) {
         this.amountMain = 0.0F;
         this.countExtra = Integer.MIN_VALUE;
      } else if (num >= this.countExtra) {
         this.amountMain = (DataComponent11.computeFloat(0.0F, 1.0F) + DataComponent11.computeFloat(0.0F, 1.0F) - 1.0F) * 0.08F;
         this.countExtra = num + DataComponent11.computeInt(5, 11);
      }

      float fVal = Math.min(REF_14.getFloatAlt(), REF_13.getFloatAlt());
      float fVal2 = Math.max(REF_14.getFloatAlt(), REF_13.getFloatAlt());
      float fVal3 = Math.abs(MathHelper.wrapDegrees(f - DataComponent18.REF.getFloat()));
      float fVal4 = computeFloat(fVal, fVal2, fVal3, 90.0F, 0.18F, this.amountMain);
      this.amountAlt = computeFloat(this.amountAlt, fVal4, fVal, Math.max(1.5F, (fVal2 - fVal) * 0.18F), Math.max(2.0F, (fVal2 - fVal) * 0.26F));
      float[] fValArr = getAlt();
      float fVal5 = Math.abs(g - DataComponent18.REF.getFloatAlt());
      float fVal6 = computeFloat(fValArr[0], fValArr[1], fVal5, 35.0F, 0.25F, this.amountMain);
      this.amountNext = computeFloat(this.amountNext, fVal6, fValArr[0], Math.max(0.75F, (fValArr[1] - fValArr[0]) * 0.22F), Math.max(1.0F, (fValArr[1] - fValArr[0]) * 0.32F));
      this.countSub = num;
      return new float[]{this.amountAlt, this.amountNext};
   }

   public static float computeFloat(float f, float g, float h, float i, float j, float k) {
      if (g <= 0.0F) {
         return 0.0F;
      }

      float fVal = TweenComponent.computeFloat(h / i, 0.0F, 1.0F);
      float fVal2 = fVal * fVal * (3.0F - 2.0F * fVal);
      float fVal3 = j + (1.0F - j) * fVal2 + k;
      return TweenComponent.computeFloat(f + (g - f) * fVal3, f, g);
   }

   public static float computeFloat(float f, float g, float h, float i, float j) {
      if (!Float.isFinite(f)) {
         f = h;
      }

      float fVal = g - f;
      return f + TweenComponent.computeFloat(fVal, -j, i);
   }

   public static float[] getAlt() {
      float fVal = Math.min(REF_14.getFloatAlt(), REF_13.getFloatAlt());
      float fVal2 = Math.max(REF_14.getFloatAlt(), REF_13.getFloatAlt());
      float fVal3 = Math.min(fVal2, 45.0F);
      if (fVal3 <= 0.0F) {
         return new float[]{0.0F, 0.0F};
      }

      float fVal4 = fVal > 45.0F ? Math.min(30.0F, fVal3) : Math.min(fVal, fVal3);
      fVal4 = Math.max(Math.min(1.0F, fVal3), fVal4);
      return new float[]{fVal4, fVal3};
   }

   public void update_11() {
      this.refNext = null;
      this.vec3d = null;
      this.countMain = Integer.MIN_VALUE;
      this.countSub = Integer.MIN_VALUE;
      this.countExtra = Integer.MIN_VALUE;
      this.amountAlt = Float.NaN;
      this.amountNext = Float.NaN;
      this.amountMain = 0.0F;
      this.refMain.update();
      this.refSub.update();
   }

   public float getFloatNext() {
      ClientPlayerEntity player2 = MC.player;
      if (player2 == null) {
         return 0.0F;
      } else {
         return DataComponent13.checkAlt() ? computeFloat(player2.getYaw(), DataComponent13.getPlayerInput()) : DataComponent15.getFloat();
      }
   }

   public Float getFloatMain() {
      ClientPlayerEntity player2 = MC.player;
      if (player2 == null) {
         return null;
      }

      PlayerInput playerInput2;
      if (DataComponent16.matches(DataComponent13.class)) {
         playerInput2 = DataComponent13.getPlayerInput();
         if (!matches(playerInput2) && !DataComponent13.checkAlt()) {
            playerInput2 = player2.input != null ? player2.input.playerInput : PlayerInput.DEFAULT;
         }
      } else {
         playerInput2 = player2.input != null ? player2.input.playerInput : PlayerInput.DEFAULT;
      }

      return matches(playerInput2) ? computeFloat(player2.getYaw(), playerInput2) : null;
   }

   public static float computeFloat(float f, PlayerInput playerInput) {
      if (playerInput == null) {
         return f;
      }

      float fVal = f;
      float fVal2;
      if (playerInput.backward() && !playerInput.forward()) {
         fVal += 180.0F;
         fVal2 = -0.5F;
      } else if (playerInput.forward() && !playerInput.backward()) {
         fVal2 = 0.5F;
      } else {
         fVal2 = 1.0F;
      }

      if (playerInput.left() && !playerInput.right()) {
         fVal -= 90.0F * fVal2;
      }

      if (playerInput.right() && !playerInput.left()) {
         fVal += 90.0F * fVal2;
      }

      return (fVal % 360.0F + 360.0F) % 360.0F;
   }

   public void apply(Vec3d vec3d, float f) {
      float[] fValArr = this.compute(vec3d);
      if (REF_12.getText().equalsIgnoreCase("math") && !check_29()) {
         DataComponent18.REF.apply(fValArr[0], fValArr[1], f, this.getFloatExtra());
      } else {
         DataComponent18.REF.apply(fValArr[0], fValArr[1], f);
      }
   }

   public float[] compute(Vec3d vec3d) {
      ClientPlayerEntity player2 = MC.player;
      if (player2 == null) {
         return new float[]{0.0F, 0.0F};
      }

      Vec3d vec = vec3d.subtract(player2.getEyePos());
      double dVal = Math.sqrt(vec.x * vec.x + vec.z * vec.z);
      float fVal = (float)(MathHelper.atan2(-vec.x, vec.z) * (180.0 / Math.PI));
      float fVal2 = (float)(-(MathHelper.atan2(vec.y, dVal) * (180.0 / Math.PI)));
      fVal = MathHelper.wrapDegrees(fVal);
      fVal2 = TweenComponent.computeFloat(fVal2, -90.0F, 90.0F);
      return new float[]{fVal, fVal2};
   }

   public void apply(int i) {
      ClientPlayerEntity player2 = MC.player;
      if (player2 != null) {
         if (i >= 0 && i <= 8 && player2.getInventory().getSelectedSlot() != i) {
            player2.getInventory().setSelectedSlot(i);
         }
      }
   }

   public Integer computeInteger(Inventory inventory) {
      ClientPlayerEntity player2 = MC.player;
      if (player2 != null && computeInt(player2.getInventory(), -1) > 0) {
         return -1;
      }

      Integer numObj = null;
      int num = 0;

      for (int num2 = 0; num2 < Math.min(9, inventory.size()); num2++) {
         int num3 = computeInt(inventory, num2);
         if (num3 > 0) {
            if (!REF_24.getBooleanAlt()) {
               return num2;
            }

            if (num3 > num) {
               num = num3;
               numObj = num2;
            }
         }
      }

      return numObj;
   }

   public boolean checkEx() {
      ClientPlayerEntity player2 = MC.player;
      ClientWorld world2 = MC.world;
      if (player2 != null && world2 != null) {
         BlockPos blockPos4 = player2.getBlockPos();

         for (int num = 0; num >= -2; num--) {
            for (int num2 = -1; num2 <= 1; num2++) {
               for (int num3 = -1; num3 <= 1; num3++) {
                  if (matchesAlt(world2.getBlockState(blockPos4.add(num2, num, num3)))) {
                     return true;
                  }
               }
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public static boolean matches(String string) {
      Key key = InputUtil.fromTranslationKey(string);
      return key != null && GuiComponent3.matchesAlt(key.getCode());
   }

   public static boolean check_18() {
      Scaffold scaffold = DataComponent16.computeObject(Scaffold.class);
      return scaffold != null && scaffold.check_36() && scaffold.check_25();
   }

   public static int getIntSub() {
      return count;
   }

   public static void applyNext(int i) {
      count = i;
   }

   public static boolean check_21() {
      return flagAlt;
   }

   public static void applySub(boolean bl) {
      flagAlt = bl;
   }

   public static boolean check_33() {
      return flagNext;
   }

   public static void applyAlt(boolean bl) {
      flagNext = bl;
   }

   public record Entry(Vec3d vec3d, double value, double valueAlt) {

      public Vec3d vec3dAlt() {
         return this.vec3d;
      }

      public double valueAltAlt() {
         return this.value;
      }

      public double getDouble() {
         return this.valueAlt;
      }
   }

   public record Entry2(BlockPos blockPos, BlockPos blockPosAlt, Vec3d vec3d, Direction direction, int count) {

      public BlockPos blockPosAltAlt() {
         return this.blockPos;
      }

      public BlockPos getBlockPos() {
         return this.blockPosAlt;
      }

      public Vec3d vec3dAlt() {
         return this.vec3d;
      }

      public Direction directionAlt() {
         return this.direction;
      }

      public int countAlt() {
         return this.count;
      }
   }

   public enum Mode {
      REF,
      REFAlt,
      REFNext;
   }

   public static final class Part2 {
      public final int count;
      public final int countAlt;
      public final long longVal;
      public boolean flag;

      public Part2(int i, int j, long l) {
         this.count = i;
         this.countAlt = j;
         this.longVal = l;
      }
   }

   public static final class Part3 {
      public int count = Integer.MIN_VALUE;
      public int countAlt = Integer.MIN_VALUE;
      public float amount = Float.NaN;
      public float amountAlt = Float.NaN;

      public void update() {
         this.count = Integer.MIN_VALUE;
         this.countAlt = Integer.MIN_VALUE;
         this.amount = Float.NaN;
         this.amountAlt = Float.NaN;
      }
   }
}
