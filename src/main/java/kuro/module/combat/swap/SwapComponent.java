package kuro.module.combat.swap;

import kuro.module.combat.AutoCrystalModule;
import kuro.module.combat.SafeAnchorModule;
import kuro.render.gl.GlComponent5;
import kuro.render.gui.GuiComponent12;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.RespawnAnchorBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.BowItem;
import net.minecraft.item.CrossbowItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.ShieldItem;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public class SwapComponent {
   public static final MinecraftClient MC = MinecraftClient.getInstance();
   public final SafeAnchorModule ref;
   public BlockPos blockPos = null;
   public BlockPos blockPosAlt = null;
   public BlockPos blockPosNext = null;
   public int count = 0;
   public boolean flag = false;

   public SwapComponent(SafeAnchorModule arg) {
      this.ref = arg;
   }

   public void update() {
      this.blockPos = null;
      this.blockPosAlt = null;
      this.blockPosNext = null;
      this.count = 0;
      this.flag = false;
      this.ref.apply(false);
      this.ref.apply((BlockPos)null);
   }

   public void updateNext() {
      if (!this.check() || AutoCrystalModule.check_12()) {
         this.update();
      } else if (!this.checkAlt()) {
         if (this.ref.getIntAlt() > 0) {
            this.ref.apply(this.ref.getIntAlt() - 1);
         } else {
            if (this.ref.get_16().getBoolean()) {
               MC.options.useKey.setPressed(false);
               MC.options.useKey.wasPressed();
            }

            BlockPos blockPos2 = this.getBlockPos();
            if (blockPos2 == null) {
               this.updateAlt();
            } else {
               this.blockPosAlt = null;
               this.blockPos = blockPos2;
               this.ref.apply(true);
               this.ref.apply(this.blockPos);
               this.apply(this.blockPos);
            }
         }
      }
   }

   public BlockPos getBlockPos() {
      if (MC.crosshairTarget instanceof BlockHitResult blockHitResult && blockHitResult.getType() == Type.BLOCK) {
         BlockPos blockPos2 = blockHitResult.getBlockPos();
         if (MC.world != null
            && MC.world.getBlockState(blockPos2).isOf(Blocks.RESPAWN_ANCHOR)
            && MC.player != null
            && MC.player.getEyePos().distanceTo(Vec3d.ofCenter(blockPos2)) <= this.ref.getNext().getDoubleMain()) {
            return blockPos2;
         }
      }

      return this.blockPos != null
            && MC.world != null
            && MC.player != null
            && MC.world.getBlockState(this.blockPos).isOf(Blocks.RESPAWN_ANCHOR)
            && MC.player.getEyePos().distanceTo(Vec3d.ofCenter(this.blockPos)) <= this.ref.getNext().getDoubleMain()
         ? this.blockPos
         : null;
   }

   public void updateAlt() {
      if (MC.player != null && MC.world != null) {
         BlockPos blockPos2 = this.blockPosAlt;
         BlockHitResult blockHitResult = null;
         if (blockPos2 != null && SwapComponent2.matchesNext(blockPos2) && !(MC.player.getEyePos().distanceTo(Vec3d.ofCenter(blockPos2)) > this.ref.getNext().getDoubleMain())
            )
          {
            if (MC.crosshairTarget instanceof BlockHitResult blockHitResult2 && blockHitResult2.getType() == Type.BLOCK) {
               blockHitResult = blockHitResult2;
            }
         } else {
            if (!(MC.crosshairTarget instanceof BlockHitResult blockHitResult3) || blockHitResult3.getType() != Type.BLOCK) {
               this.blockPosAlt = null;
               return;
            }

            BlockPos blockPos3 = blockHitResult3.getBlockPos();
            BlockState state = MC.world.getBlockState(blockPos3);
            if (blockHitResult3.getSide() == Direction.DOWN) {
               return;
            }

            blockPos2 = state.isReplaceable() ? blockPos3 : blockPos3.offset(blockHitResult3.getSide());
            if (!SwapComponent2.matchesNext(blockPos2)) {
               return;
            }

            if (MC.player.getEyePos().distanceTo(Vec3d.ofCenter(blockPos2)) > this.ref.getNext().getDoubleMain()) {
               return;
            }

            this.blockPosAlt = blockPos2;
            blockHitResult = blockHitResult3;
         }

         if (SwapComponent2.matches(Items.RESPAWN_ANCHOR)) {
            this.ref.apply(true);
            if (!MC.player.getMainHandStack().isOf(Items.RESPAWN_ANCHOR)) {
               if (this.count < this.ref.getAlt().getDoubleMain().intValue()) {
                  this.count++;
                  return;
               }

               this.count = 0;
               if (!SwapComponent2.matchesAlt(Items.RESPAWN_ANCHOR)) {
                  return;
               }
            }

            if (this.ref.get_16().getBoolean()) {
               if (this.count < this.ref.getAlt().getDoubleMain().intValue()) {
                  this.count++;
                  return;
               }

               this.count = 0;
               BlockHitResult blockHitResult4 = SwapComponent2.computeBlockHitResult(blockPos2, null);
               if (blockHitResult4 == null) {
                  blockHitResult4 = blockHitResult;
               }

               if (blockHitResult4 == null) {
                  return;
               }

               if (MC.interactionManager.interactBlock(MC.player, Hand.MAIN_HAND, blockHitResult4).isAccepted()) {
                  GlComponent5.apply(MC.player, Hand.MAIN_HAND);
                  this.blockPos = blockPos2;
                  this.blockPosAlt = null;
                  this.blockPosNext = null;
                  this.ref.apply(blockPos2);
                  this.flag = false;
               }
            } else {
               this.blockPos = blockPos2;
               this.blockPosAlt = null;
               this.blockPosNext = null;
               this.ref.apply(blockPos2);
               this.flag = false;
            }
         }
      }
   }

   public void apply(BlockPos blockPos) {
      if (MC.world != null && MC.player != null) {
         BlockState state = MC.world.getBlockState(blockPos);
         if (!state.isOf(Blocks.RESPAWN_ANCHOR)) {
            this.update();
         } else {
            int num = (Integer)state.get(RespawnAnchorBlock.CHARGES);
            if (num == 0) {
               this.flag = false;
               this.blockPosNext = null;
               if (SwapComponent2.matches(Items.GLOWSTONE)) {
                  if (!MC.player.getMainHandStack().isOf(Items.GLOWSTONE)) {
                     if (this.count < this.ref.getEx().getDoubleMain().intValue()) {
                        this.count++;
                        return;
                     }

                     this.count = 0;
                     if (!SwapComponent2.matchesAlt(Items.GLOWSTONE)) {
                        return;
                     }
                  }

                  if (this.ref.get_16().getBoolean()) {
                     if (this.count < this.ref.getEx().getDoubleMain().intValue()) {
                        this.count++;
                        return;
                     }

                     this.count = 0;
                     BlockHitResult blockHitResult = SwapComponent2.computeBlockHitResult(blockPos);
                     if (blockHitResult != null) {
                        boolean flag2 = MC.player.isSneaking();
                        if (flag2) {
                           MC.player.setSneaking(false);
                        }

                        try {
                           if (MC.interactionManager.interactBlock(MC.player, Hand.MAIN_HAND, blockHitResult).isAccepted()) {
                              GlComponent5.apply(MC.player, Hand.MAIN_HAND);
                              this.blockPosNext = SwapComponent2.computeBlockPos(blockPos, this.ref.getNext().getDoubleMain());
                           }
                        } finally {
                           if (flag2) {
                              MC.player.setSneaking(true);
                           }
                        }
                     }
                  }
               }
            } else if (!this.ref.getCore().getBoolean() || !SwapComponent2.matchesAlt(blockPos)) {
               if (this.ref.matches(blockPos) && !this.flag) {
                  if (!SwapComponent2.matches(this.blockPosNext, blockPos, this.ref.getNext().getDoubleMain())) {
                     this.blockPosNext = SwapComponent2.computeBlockPos(blockPos, this.ref.getNext().getDoubleMain());
                  }

                  if (this.blockPosNext != null && SwapComponent2.matchesNext(this.blockPosNext) && SwapComponent2.matches(Items.GLOWSTONE)) {
                     if (!MC.player.getMainHandStack().isOf(Items.GLOWSTONE)) {
                        if (this.count < this.ref.get_11().getDoubleMain().intValue()) {
                           this.count++;
                           return;
                        }

                        this.count = 0;
                        if (!SwapComponent2.matchesAlt(Items.GLOWSTONE)) {
                           return;
                        }
                     }

                     BlockHitResult blockHitResult2 = SwapComponent2.computeBlockHitResult(this.blockPosNext, blockPos);
                     if (blockHitResult2 != null) {
                        if (this.count < this.ref.get_11().getDoubleMain().intValue()) {
                           this.count++;
                           return;
                        }

                        this.count = 0;
                        boolean flag3 = MC.player.isSneaking();
                        if (!flag3) {
                           MC.player.setSneaking(true);
                        }

                        try {
                           GuiComponent12.matches(blockHitResult2, Hand.MAIN_HAND);
                        } finally {
                           if (!flag3) {
                              MC.player.setSneaking(false);
                           }
                        }

                        this.flag = true;
                        this.blockPosNext = null;
                        return;
                     }
                  }

                  this.flag = true;
                  this.blockPosNext = null;
               }

               int num2 = SwapComponent2.computeInt(this.ref.getExtra().getDoubleMain().intValue() - 1);
               ItemStack stack = MC.player.getMainHandStack();
               if (stack.isOf(Items.GLOWSTONE) || stack.isOf(Items.RESPAWN_ANCHOR) || GuiComponent12.getInt() != num2) {
                  if (this.count < this.ref.get_14().getDoubleMain().intValue()) {
                     this.count++;
                     return;
                  }

                  this.count = 0;
                  GuiComponent12.applyAlt(num2);
                  if (!this.ref.get_16().getBoolean()) {
                     return;
                  }
               }

               if (this.ref.get_16().getBoolean()) {
                  if (this.count < this.ref.getSub().getDoubleMain().intValue()) {
                     this.count++;
                     return;
                  }

                  this.count = 0;
                  BlockHitResult blockHitResult3 = SwapComponent2.computeBlockHitResult(blockPos);
                  if (blockHitResult3 != null && MC.interactionManager.interactBlock(MC.player, Hand.MAIN_HAND, blockHitResult3).isAccepted()) {
                     GlComponent5.apply(MC.player, Hand.MAIN_HAND);
                  }

                  this.ref.apply(this.ref.getSub().getDoubleMain().intValue() + 1);
                  this.update();
               }
            }
         }
      }
   }

   public boolean check() {
      return this.ref.check();
   }

   public boolean checkAlt() {
      if (MC.player == null) {
         return true;
      }

      if (MC.player.isUsingItem()) {
         ItemStack stack = MC.player.getActiveItem();
         Item item2 = stack.getItem();
         if (item2 instanceof ShieldItem || item2 instanceof BowItem || item2 instanceof CrossbowItem || stack.contains(DataComponentTypes.FOOD)) {
            return true;
         }
      }

      return false;
   }
}
