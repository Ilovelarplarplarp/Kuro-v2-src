package kuro.module.combat;

import java.util.function.Predicate;
import kuro.core.cfg.CfgComponent;
import kuro.core.cfg.CfgComponent22;
import kuro.core.world.WorldComponent;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent3;
import kuro.event.KuroEvent6;
import kuro.mixin.KeyBindingAccessor2;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gui.GuiComponent16;
import kuro.render.gui.GuiComponent18;
import kuro.render.gui.GuiComponent3;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil.Key;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;

public final class AutoCrystalModule extends RegistryComponent4 {
   public static final int COUNT = 40;
   public static volatile long longVal;
   public static volatile boolean flag = false;
   public boolean flagAlt = false;
   public final WorldComponent10 ref = new WorldComponent10("Place Delay", "Ticks between crystal placements.", 1.0, 0.0, 20.0, 1.0);
   public final WorldComponent10 refAlt = new WorldComponent10("Break Delay", "Ticks between crystal detonations.", 1.0, 0.0, 20.0, 1.0);
   public final WorldComponent10 refNext = new WorldComponent10(
      "Fail Chance", "Chance in percent to skip a place or break instead of doing it, for randomised timing.", 0.0, 0.0, 100.0, 1.0
   );
   public final WorldComponent8 refMain = new WorldComponent8(
      "Input Simulation",
      "Queue hotbar swaps through the vanilla hotbar keys instead of writing the slot directly, so the swap runs through the normal input pipeline.",
      false
   );
   public final WorldComponent8 refSub = new WorldComponent8("Alter", "Alternates place and break clicks without checking whether a crystal exists.", false);
   public final WorldComponent8 refExtra = new WorldComponent8("Stop on Kill", "Won't crystal while a dead player is nearby.", true).get();
   public final WorldComponent8 refCore = new WorldComponent8(
      "Place Obsidian", "Place obsidian on the block under the crosshair before popping the crystal. This is the old Dtap sequence.", true
   );
   public final WorldComponent10 refAux = new WorldComponent10("Switch Delay", "Ticks between hotbar swaps inside the obsidian sequence.", 1.0, 0.0, 10.0, 1.0);
   public final WorldComponent10 ref_8 = new WorldComponent10(
      "Place Obsidian Delay", "Ticks to wait before retrying an obsidian placement the server refused.", 1.0, 0.0, 10.0, 1.0
   );
   public final WorldComponent8 ref_9 = new WorldComponent8(
      "Switch Back", "Return to the slot the sequence started from once the activate key is released.", true
   );
   public final WorldComponent ref_10 = new WorldComponent("Activate Key", "Hold this key to place and detonate crystals.", 1);
   public final WorldComponent8 ref_11 = new WorldComponent8("Sword Activate", "A sword in hand may start the sequence.", true);
   public final WorldComponent8 ref_12 = new WorldComponent8("Crystal Activate", "An end crystal in hand may start the sequence.", true);
   public final WorldComponent8 ref_13 = new WorldComponent8("Totem Activate", "A totem of undying in hand may start the sequence.", false);
   public final WorldComponent8 ref_14 = new WorldComponent8("Obsidian Activate", "Obsidian or bedrock in hand may start the sequence.", false);
   public final AutoCrystalModule.Part ref_15 = new AutoCrystalModule.Part();
   public final AutoCrystalModule.Part ref_16 = new AutoCrystalModule.Part();
   public AutoCrystalModule.Mode ref_17 = AutoCrystalModule.Mode.REF;
   public int count;
   public int countAlt;
   public boolean flagNext;
   public BlockPos blockPos;
   public int countNext;
   public int countMain = -1;
   public boolean flagMain;
   public boolean flagSub = true;
   public boolean flagExtra = true;

   public AutoCrystalModule() {
      super("Auto Crystal", "Places obsidian and detonates end crystals while the activate key is held", RegistryMode.REF);
      this.refAux.compute(this.refCore::getBoolean);
      this.ref_8.compute(this.refCore::getBoolean);
      this.ref_9.compute(this.refCore::getBoolean);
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
         this.ref_14
      );
   }

   @Override
   public void update() {
      super.update();
      this.ref_15.update();
      this.ref_16.update();
      this.updateExt();
   }

   public static boolean check_12() {
      return flag;
   }

   @Override
   public void updateAlt() {
      super.updateAlt();
      this.updateExt();
      longVal = 0L;
      flag = false;
      this.flagAlt = false;
   }

   @KuroEvent6(get = KuroEvent3.REFAlt)
   public void apply(CfgComponent arg) {
      if (this.check_36()) {
         if (this.mc.player != null && this.mc.world != null) {
            if (GuiComponent18.matches(this.mc)) {
               this.updateExt();
               this.ref_15.update();
               this.ref_16.update();
               this.applyAlt(this.mc.options.useKey);
               this.applyAlt(this.mc.options.attackKey);
               flag = false;
               this.flagAlt = false;
            } else {
               this.update_13();
            }
         }
      }
   }

   @KuroEvent6
   public void apply(CfgComponent22 arg) {
      if (this.mc.crosshairTarget instanceof BlockHitResult blockHitResult2 && this.matchesAlt(blockHitResult2)) {
         arg.check();
      }
   }

   public void update_13() {
      if (this.mc.player != null && this.mc.world != null && (!this.refExtra.getBoolean() || !this.checkSub())) {
         boolean flag2 = this.checkMain() || checkExt();
         boolean flag3 = flag2 && !this.flagAlt;
         this.flagAlt = flag2;
         if (!flag2) {
            flag = false;
            this.applyAlt(this.ref_9.getBoolean());
            this.applyAlt(this.mc.options.useKey);
            this.applyAlt(this.mc.options.attackKey);
            if (this.checkAlt()) {
               this.update_11();
            } else {
               this.update_14();
            }
         } else if (flag || !AutoAnchorModule.checkExtra()) {
            if (flag || !this.mc.player.isUsingItem()) {
               boolean flag4 = this.matchesMain(this.mc.player.getMainHandStack());
               if (!flag && (flag3 || checkExt()) && (flag4 || this.checkEx() || this.checkAux())) {
                  flag = true;
                  this.flagExtra = true;
               }

               if (flag) {
                  if (this.refCore.getBoolean() && flag4 && this.ref_17 == AutoCrystalModule.Mode.REF && this.check()) {
                     this.update_16();
                  }

                  if (this.checkAlt()) {
                     this.update_11();
                  } else {
                     this.update_14();
                  }

                  if (this.ref_17 != AutoCrystalModule.Mode.REF) {
                     this.applyAlt(this::updateSub);
                  } else {
                     if (flag4 || this.mc.player.getMainHandStack().isOf(Items.END_CRYSTAL)) {
                        this.updateSub();
                     }
                  }
               }
            }
         }
      } else {
         flag = false;
         this.flagAlt = false;
      }
   }

   public boolean checkEx() {
      if (this.mc.world != null && this.mc.crosshairTarget instanceof BlockHitResult blockHitResult2) {
         BlockState state = this.mc.world.getBlockState(blockHitResult2.getBlockPos());
         return this.matches(state);
      } else {
         return false;
      }
   }

   public boolean checkAux() {
      return this.mc.crosshairTarget instanceof EntityHitResult entityHitResult && this.matches(entityHitResult.getEntity());
   }

   public void updateSub() {
      if (this.refSub.getBoolean() && this.checkMain()) {
         this.update_15();
      } else if (this.refMain.getBoolean()) {
         this.updateNext();
      } else {
         this.updateEx();
         this.updateExtra();
      }
   }

   public void updateEx() {
      if (this.mc.player != null && this.mc.world != null) {
         if (this.mc.crosshairTarget instanceof BlockHitResult blockHitResult2) {
            BlockPos blockPos2 = blockHitResult2.getBlockPos();
            BlockState state = this.mc.world.getBlockState(blockPos2);
            if (this.matches(state)) {
               if (!this.matches(blockPos2)) {
                  if (!this.mc.player.getMainHandStack().isOf(Items.END_CRYSTAL)) {
                     int num = GuiComponent16.computeIntNext(itemStack -> itemStack.isOf(Items.END_CRYSTAL));
                     if (num != -1) {
                        if (this.checkAlt() && this.countMain == -1) {
                           this.countMain = this.mc.player.getInventory().getSelectedSlot();
                        }

                        this.apply(num);
                     }
                  } else {
                     if (this.ref_15.matches(this.ref.getDoubleMain().intValue())) {
                        if (this.checkExtra()) {
                           this.apply(this.mc.options.useKey);
                        }

                        this.ref_15.update();
                     }
                  }
               }
            }
         }
      }
   }

   public void updateExtra() {
      if (this.mc.player != null && this.mc.world != null) {
         if (this.mc.crosshairTarget instanceof EntityHitResult entityHitResult) {
            if (this.matches(entityHitResult.getEntity())) {
               if (this.ref_16.matches(this.refAlt.getDoubleMain().intValue())) {
                  if (this.checkExtra()) {
                     this.apply(this.mc.options.attackKey);
                  }

                  this.ref_16.update();
               }
            }
         }
      }
   }

   public boolean matches(Entity entity) {
      return !(entity instanceof EndCrystalEntity endCrystalEntity) ? false : !endCrystalEntity.isRemoved() && endCrystalEntity.isAlive();
   }

   public boolean checkSub() {
      if (this.mc.player != null && this.mc.world != null) {
         for (PlayerEntity player2 : this.mc.world.getPlayers()) {
            if (this.mc.player != player2 && this.mc.player.squaredDistanceTo(player2) < 36.0 && player2.isDead()) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public boolean matches(BlockState blockState) {
      return blockState.isOf(Blocks.OBSIDIAN) || blockState.isOf(Blocks.BEDROCK);
   }

   public BlockPos computeBlockPos(BlockHitResult blockHitResult) {
      if (this.mc.player == null) {
         return blockHitResult.getBlockPos();
      }

      ItemPlacementContext itemPlacementContext = new ItemPlacementContext(this.mc.player, Hand.MAIN_HAND, this.mc.player.getMainHandStack(), blockHitResult);
      return itemPlacementContext.getBlockPos();
   }

   public boolean matches(BlockHitResult blockHitResult) {
      if (this.mc.player != null && this.mc.world != null) {
         BlockState state = this.mc.world.getBlockState(this.computeBlockPos(blockHitResult));
         return state.isAir() || state.isReplaceable();
      } else {
         return false;
      }
   }

   public boolean matches(BlockPos blockPos) {
      if (this.mc.world != null && blockPos != null) {
         BlockPos blockPos2 = blockPos.up();
         if (!this.mc.world.isAir(blockPos2)) {
            return false;
         }

         Box box = new Box(blockPos2.getX(), blockPos2.getY(), blockPos2.getZ(), blockPos2.getX() + 1.0, blockPos2.getY() + 2.0, blockPos2.getZ() + 1.0);
         return !this.mc.world.getOtherEntities((Entity)null, box).isEmpty();
      } else {
         return false;
      }
   }

   public boolean matchesAlt(BlockHitResult blockHitResult) {
      if (this.mc.player == null || this.mc.world == null || !this.checkMain()) {
         return false;
      } else if (this.ref_17 == AutoCrystalModule.Mode.REFNext) {
         return false;
      } else if (!this.matches(this.mc.world.getBlockState(blockHitResult.getBlockPos()))) {
         return false;
      } else {
         ItemStack stack = this.mc.player.getMainHandStack();
         if (!stack.isOf(Items.OBSIDIAN) && !stack.isOf(Items.BEDROCK)) {
            return false;
         } else if (this.matches(blockHitResult)) {
            return false;
         } else {
            return stack.contains(DataComponentTypes.FOOD) ? false : this.matches(item -> item == Items.END_CRYSTAL);
         }
      }
   }

   public boolean checkExtra() {
      return !(Math.random() * 100.0 < this.refNext.getDoubleMain());
   }

   public void apply(KeyBinding keyBinding) {
      if (keyBinding != null) {
         boolean flag2 = keyBinding.isPressed();
         KeyBindingAccessor2 keyBindingAccessor2 = (KeyBindingAccessor2)keyBinding;
         keyBindingAccessor2.setClickCount(keyBindingAccessor2.getClickCount() + 1);
         keyBinding.setPressed(true);
         keyBinding.setPressed(false);
         if (flag2) {
            keyBinding.setPressed(true);
         }
      }
   }

   public void update_11() {
      if (this.mc.options != null && this.mc.options.useKey != null) {
         this.mc.options.useKey.setPressed(false);
         this.mc.options.useKey.wasPressed();
         this.flagMain = true;
      }
   }

   public void update_14() {
      if (this.flagMain) {
         this.flagMain = false;
         if (this.mc.options != null && this.mc.options.useKey != null) {
            KeyBindingAccessor2 keyBindingAccessor2 = (KeyBindingAccessor2)this.mc.options.useKey;
            Key key = keyBindingAccessor2.getKey();
            if (key != null) {
               this.mc.options.useKey.setPressed(GuiComponent3.matches(key.getCode()));
            }
         }
      }
   }

   public void applyAlt(KeyBinding keyBinding) {
      if (keyBinding != null && this.mc.player != null) {
         if (keyBinding.isPressed()) {
            KeyBindingAccessor2 keyBindingAccessor2 = (KeyBindingAccessor2)keyBinding;
            Key key = keyBindingAccessor2.getKey();
            if (key != null) {
               if (!GuiComponent3.matches(key.getCode())) {
                  keyBinding.setPressed(false);
                  keyBindingAccessor2.setClickCount(0);
               }
            }
         }
      }
   }

   public void apply(int i) {
      if (this.mc.player != null && i >= 0 && i <= 8) {
         if (this.refMain.getBoolean() && this.mc.options != null && this.mc.options.hotbarKeys != null && i < this.mc.options.hotbarKeys.length) {
            this.apply(this.mc.options.hotbarKeys[i]);
         } else {
            GuiComponent16.apply(i);
         }
      }
   }

   public void updateNext() {
      if (this.mc.player != null && this.mc.world != null) {
         boolean flag2 = this.mc.player.getMainHandStack().isOf(Items.END_CRYSTAL);
         boolean flag3 = this.matches(item -> item == Items.END_CRYSTAL);
         boolean flag4 = this.mc.player.getOffHandStack().isOf(Items.END_CRYSTAL);
         if (flag2 || flag3 || flag4) {
            if (!flag2 && flag3) {
               this.apply(GuiComponent16.computeIntNext(itemStack -> itemStack.isOf(Items.END_CRYSTAL)));
            } else if (this.checkNext()) {
               boolean flag5 = this.ref_16.matches(this.refAlt.getDoubleMain().intValue());
               boolean flag6 = this.ref_15.matches(this.ref.getDoubleMain().intValue());
               if (flag5 || flag6) {
                  if (this.flagSub) {
                     if (flag5) {
                        if (this.checkExtra()) {
                           this.apply(this.mc.options.attackKey);
                        }

                        this.ref_16.update();
                        this.flagSub = false;
                     } else {
                        if (flag6) {
                           if (this.checkExtra()) {
                              this.apply(this.mc.options.useKey);
                           }

                           this.ref_15.update();
                           this.flagSub = true;
                        }
                     }
                  } else if (flag6) {
                     if (this.checkExtra()) {
                        this.apply(this.mc.options.useKey);
                     }

                     this.ref_15.update();
                     this.flagSub = true;
                  } else {
                     if (flag5) {
                        if (this.checkExtra()) {
                           this.apply(this.mc.options.attackKey);
                        }

                        this.ref_16.update();
                        this.flagSub = false;
                     }
                  }
               }
            }
         }
      }
   }

   public void update_15() {
      if (this.mc.player != null && this.mc.world != null && this.mc.options != null) {
         boolean flag2 = this.mc.player.getMainHandStack().isOf(Items.END_CRYSTAL) || this.mc.player.getOffHandStack().isOf(Items.END_CRYSTAL);
         if (!flag2) {
            int num = GuiComponent16.computeIntNext(itemStack -> itemStack.isOf(Items.END_CRYSTAL));
            if (num != -1) {
               this.apply(num);
            }
         } else if (this.flagExtra) {
            if (this.ref_15.matches(this.ref.getDoubleMain().intValue())) {
               if (this.checkExtra()) {
                  this.apply(this.mc.options.useKey);
               }

               this.ref_15.update();
               this.flagExtra = false;
            }
         } else if (this.ref_16.matches(this.refAlt.getDoubleMain().intValue())) {
            if (this.checkExtra()) {
               this.apply(this.mc.options.attackKey);
            }

            this.ref_16.update();
            this.flagExtra = true;
         }
      }
   }

   public boolean checkNext() {
      if (this.mc.crosshairTarget instanceof EntityHitResult entityHitResult) {
         return this.matches(entityHitResult.getEntity());
      } else {
         return this.mc.crosshairTarget instanceof BlockHitResult blockHitResult2 ? this.matches(this.mc.world.getBlockState(blockHitResult2.getBlockPos())) : false;
      }
   }

   public void updateExt() {
      this.ref_17 = AutoCrystalModule.Mode.REF;
      this.count = 0;
      this.countAlt = 0;
      this.flagNext = false;
      this.blockPos = null;
      this.countNext = 0;
      this.countMain = -1;
      this.flagSub = true;
      this.flagExtra = true;
      this.update_14();
   }

   public boolean checkAlt() {
      return this.ref_17 != AutoCrystalModule.Mode.REF && this.ref_17 != AutoCrystalModule.Mode.REFSub;
   }

   public boolean matchesMain(ItemStack itemStack) {
      if (this.ref_12.getBoolean() && this.mc.player != null && this.mc.player.getOffHandStack().isOf(Items.END_CRYSTAL)) {
         return true;
      } else if (itemStack == null || itemStack.isEmpty()) {
         return false;
      } else if (this.ref_11.getBoolean() && itemStack.isIn(ItemTags.SWORDS)) {
         return true;
      } else if (this.ref_12.getBoolean() && itemStack.isOf(Items.END_CRYSTAL)) {
         return true;
      } else {
         return this.ref_13.getBoolean() && itemStack.isOf(Items.TOTEM_OF_UNDYING)
            ? true
            : this.ref_14.getBoolean() && (itemStack.isOf(Items.OBSIDIAN) || itemStack.isOf(Items.BEDROCK));
      }
   }

   public boolean check() {
      if (this.mc.world != null && this.mc.crosshairTarget instanceof BlockHitResult blockHitResult2) {
         Block block2 = this.mc.world.getBlockState(blockHitResult2.getBlockPos()).getBlock();
         return block2 != Blocks.OBSIDIAN && block2 != Blocks.BEDROCK
            ? this.matches(item -> item == Items.OBSIDIAN || item == Items.BEDROCK)
               && (this.matches(item -> item == Items.END_CRYSTAL) || this.mc.player != null && this.mc.player.getOffHandStack().isOf(Items.END_CRYSTAL))
            : this.matches(item -> item == Items.END_CRYSTAL) || this.mc.player != null && this.mc.player.getOffHandStack().isOf(Items.END_CRYSTAL);
      } else {
         return false;
      }
   }

   public void update_16() {
      if (this.mc.world != null && this.mc.crosshairTarget instanceof BlockHitResult blockHitResult2) {
         this.countNext = 0;
         BlockPos blockPos2 = blockHitResult2.getBlockPos();
         BlockState state = this.mc.world.getBlockState(blockPos2);
         Block block2 = state.getBlock();
         if (block2 == Blocks.OBSIDIAN || block2 == Blocks.BEDROCK) {
            this.ref_17 = AutoCrystalModule.Mode.REFMain;
            this.count = this.refAux.getDoubleMain().intValue();
            this.flagNext = false;
            this.blockPos = null;
         } else if (!state.isAir()) {
            Direction dir = blockHitResult2.getSide();
            BlockPos blockPos3 = state.isReplaceable() ? blockPos2 : blockPos2.offset(dir);
            BlockState state2 = this.mc.world.getBlockState(blockPos3);
            if (state2.isAir() || state2.isReplaceable()) {
               this.ref_17 = AutoCrystalModule.Mode.REFAlt;
               this.count = this.refAux.getDoubleMain().intValue();
               this.countAlt = this.ref_8.getDoubleMain().intValue();
               this.flagNext = false;
               this.blockPos = null;
            }
         }
      }
   }

   public void applyAlt(Runnable runnable) {
      AutoCrystalModule.Mode mode = null;

      while (this.ref_17 != AutoCrystalModule.Mode.REF && this.ref_17 != mode) {
         mode = this.ref_17;
         if (this.ref_17 == AutoCrystalModule.Mode.REFNext) {
            if (this.countAlt > 0) {
               this.countAlt--;
               return;
            }
         } else if ((this.ref_17 == AutoCrystalModule.Mode.REFAlt || this.ref_17 == AutoCrystalModule.Mode.REFMain) && this.count > 0) {
            this.count--;
            return;
         }

         switch (this.ref_17) {
            case REF:
            default:
               break;
            case REFAlt:
               int num = GuiComponent16.computeIntNext(itemStack -> itemStack.isOf(Items.OBSIDIAN));
               if (num == -1) {
                  num = GuiComponent16.computeIntNext(itemStack -> itemStack.isOf(Items.BEDROCK));
               }

               if (num != -1 && this.matches(num)) {
                  this.ref_17 = AutoCrystalModule.Mode.REFNext;
                  this.countNext = 0;
                  break;
               }

               this.updateCore();
               break;
            case REFNext:
               if (this.flagNext && this.blockPos != null) {
                  if (this.mc.world == null) {
                     return;
                  }

                  Block block2 = this.mc.world.getBlockState(this.blockPos).getBlock();
                  if (block2 != Blocks.OBSIDIAN && block2 != Blocks.BEDROCK) {
                     this.flagNext = false;
                     this.blockPos = null;
                     this.countAlt = this.ref_8.getDoubleMain().intValue();
                     this.countNext = 0;
                     return;
                  }

                  this.ref_17 = AutoCrystalModule.Mode.REFMain;
                  this.count = this.refAux.getDoubleMain().intValue();
                  this.flagNext = false;
                  this.blockPos = null;
                  break;
               } else {
                  if (this.mc.crosshairTarget instanceof BlockHitResult blockHitResult2) {
                     if (this.mc.world == null) {
                        return;
                     }

                     BlockState state = this.mc.world.getBlockState(blockHitResult2.getBlockPos());
                     if (this.matches(state)) {
                        this.ref_17 = AutoCrystalModule.Mode.REFMain;
                        this.count = this.refAux.getDoubleMain().intValue();
                        this.flagNext = false;
                        this.blockPos = null;
                        break;
                     }

                     BlockPos blockPos2 = this.computeBlockPos(blockHitResult2);
                     BlockState state2 = this.mc.world.getBlockState(blockPos2);
                     Block block3 = state2.getBlock();
                     if (block3 != Blocks.OBSIDIAN && block3 != Blocks.BEDROCK) {
                        if (!state2.isAir() && !state2.isReplaceable()) {
                           this.updateCore();
                           break;
                        }

                        this.apply(this.mc.options.useKey);
                        this.flagNext = true;
                        this.blockPos = blockPos2;
                        this.countNext = 0;
                        break;
                     }

                     this.ref_17 = AutoCrystalModule.Mode.REFMain;
                     this.count = this.refAux.getDoubleMain().intValue();
                     this.flagNext = false;
                     this.blockPos = null;
                     break;
                  }

                  if (++this.countNext > 40) {
                     this.updateCore();
                  }

                  return;
               }
            case REFMain:
               int num2 = GuiComponent16.computeIntNext(itemStack -> itemStack.isOf(Items.END_CRYSTAL));
               if (num2 != -1 && this.matches(num2)) {
                  this.ref_17 = AutoCrystalModule.Mode.REFSub;
                  this.ref_15.update();
                  break;
               }

               this.updateCore();
               break;
            case REFSub:
               if (runnable != null) {
                  runnable.run();
               }
         }
      }
   }

   public void updateCore() {
      this.ref_17 = AutoCrystalModule.Mode.REF;
      this.flagNext = false;
      this.blockPos = null;
      this.apply(this.ref_9.getBoolean());
   }

   public boolean matches(int i) {
      if (this.mc.player != null && i >= 0 && i <= 8) {
         if (this.mc.player.getInventory().getSelectedSlot() == i) {
            return true;
         }

         if (this.countMain == -1) {
            this.countMain = this.mc.player.getInventory().getSelectedSlot();
         }

         this.apply(i);
         return true;
      } else {
         return false;
      }
   }

   public void apply(boolean bl) {
      if (bl && this.countMain >= 0 && this.countMain <= 8) {
         this.apply(this.countMain);
      }

      this.countMain = -1;
   }

   public void applyAlt(boolean bl) {
      if (this.ref_17 != AutoCrystalModule.Mode.REF) {
         this.apply(bl);
         this.ref_17 = AutoCrystalModule.Mode.REF;
      } else if (this.countMain != -1) {
         this.apply(bl);
      }
   }

   public boolean checkMain() {
      return this.mc != null && !GuiComponent18.matches(this.mc) ? GuiComponent3.matches(this.ref_10.getInteger()) : false;
   }

   public boolean matches(Predicate<Item> predicate) {
      if (this.mc.player == null) {
         return false;
      }

      for (int num = 0; num < 9; num++) {
         if (predicate.test(this.mc.player.getInventory().getStack(num).getItem())) {
            return true;
         }
      }

      return false;
   }

   public WorldComponent10 getAlt() {
      return this.ref;
   }

   public WorldComponent10 get() {
      return this.refAlt;
   }

   public WorldComponent8 getSub() {
      return this.refMain;
   }

   public WorldComponent8 getNext() {
      return this.refSub;
   }

   public static void applyAlt(int i) {
      AutoCrystalModule autoCrystalModule = RegistryComponent.REF.compute(AutoCrystalModule.class);
      if (autoCrystalModule != null && autoCrystalModule.check_36()) {
         longVal = System.currentTimeMillis() + Math.max(1, i) * 50L;
      }
   }

   public static boolean checkExt() {
      return System.currentTimeMillis() <= longVal;
   }

   public static void updateMain() {
      longVal = 0L;
   }

   public enum Mode {
      REF,
      REFAlt,
      REFNext,
      REFMain,
      REFSub;
   }

   public static final class Part {
      public long longVal;

      public void update() {
         ClientPlayerEntity player2 = MinecraftClient.getInstance().player;
         this.longVal = player2 != null ? player2.age : 0L;
      }

      public boolean matches(int i) {
         if (i == 0) {
            return true;
         } else {
            ClientPlayerEntity player3 = MinecraftClient.getInstance().player;
            long longVal2 = player3 != null ? player3.age : 0L;
            if (longVal2 < this.longVal) {
               this.longVal = longVal2;
               return false;
            } else {
               return longVal2 - this.longVal >= i;
            }
         }
      }
   }
}
