package kuro.module.combat;

import java.util.ArrayList;
import java.util.List;
import kuro.core.cfg.CfgComponent9;
import kuro.core.world.WorldComponent;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent12;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.input.InputComponent2;
import kuro.mixin.MinecraftClientAccessor2;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gl.GlComponent5;
import kuro.render.gui.GuiComponent12;
import kuro.render.gui.GuiComponent18;
import kuro.render.gui.GuiComponent3;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.RespawnAnchorBlock;
import net.minecraft.client.util.InputUtil.Key;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.item.ShieldItem;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class AutoAnchorModule extends RegistryComponent4 {
   public final WorldComponent ref = new WorldComponent("Activate Key", 1);
   public final WorldComponent refAlt = new WorldComponent("Place Key", -1);
   public final WorldComponent10 refNext = new WorldComponent10("Switch Delay", 0.0, 20.0, 0.0, 1.0);
   public final WorldComponent10 refMain = new WorldComponent10("Glowstone Delay", 0.0, 20.0, 0.0, 1.0);
   public final WorldComponent10 refSub = new WorldComponent10("Explode Delay", 0.0, 20.0, 0.0, 1.0);
   public final WorldComponent10 refExtra = new WorldComponent10("Totem Slot", 1.0, 9.0, 1.0, 1.0);
   public final WorldComponent8 refCore = new WorldComponent8("Double Anchor", false);
   public final WorldComponent12 refAux = new WorldComponent12("Double Condition", "ALWAYS", "ALWAYS", "HOLD_SLOT", "KEY_BIND");
   public final WorldComponent ref_8 = new WorldComponent("Double Anchor Key", -1);
   public final WorldComponent10 ref_9 = new WorldComponent10("Double Anchor Count", 2.0, 5.0, 2.0, 1.0);
   public final WorldComponent8 ref_10 = new WorldComponent8("Switch Back", true);
   public final WorldComponent10 ref_11 = new WorldComponent10("Switch Back Delay", 0.0, 20.0, 5.0, 1.0);
   public final WorldComponent8 ref_12 = new WorldComponent8("Pause On Kill", true);
   public final WorldComponent10 ref_13 = new WorldComponent10("Pause Time", 0.5, 10.0, 2.0, 0.5);
   public final WorldComponent8 ref_14 = new WorldComponent8("Fast Mode", "Switch slot and act in the same tick for faster spam", false);
   public final WorldComponent12 ref_15 = new WorldComponent12("Activation", "HOLD", "HOLD", "CLICK");
   public final WorldComponent8 ref_16 = new WorldComponent8("Auto Aim", "Turn your camera back onto the anchor if your crosshair slips off it", false);
   public final WorldComponent10 ref_17 = new WorldComponent10("Aim Speed", "Degrees per tick", 25.0, 5.0, 180.0, 5.0);
   public int count;
   public int countAlt;
   public int countNext;
   public int countMain;
   public int countSub;
   public int countExtra;
   public int countCore;
   public boolean flag;
   public boolean flagAlt;
   public boolean flagNext;
   public boolean flagMain;
   public boolean flagSub;
   public int countAux;
   public BlockPos blockPos;
   public BlockPos blockPosAlt;
   public int count_8;
   public int count_9;
   public int count_10;
   public final List<PlayerEntity> list = new ArrayList<>();
   public static volatile boolean flagExtra = false;
   public boolean flagCore = false;
   public boolean flagAux = false;

   public static boolean checkExtra() {
      return flagExtra;
   }

   public AutoAnchorModule() {
      super("Auto Anchor", "Places, charges and blows up respawn anchors for you", RegistryMode.REF);
      this.apply(
         this.ref_15,
         this.ref,
         this.refAlt,
         this.refNext,
         this.refMain,
         this.refSub,
         this.refExtra,
         this.ref_14,
         this.refCore,
         this.refAux,
         this.ref_8,
         this.ref_9,
         this.ref_10,
         this.ref_11,
         this.ref_12,
         this.ref_13,
         this.ref_16,
         this.ref_17
      );
      this.ref_17.compute(this.ref_16::getBoolean);
   }

   @Override
   public void update() {
      this.updateMain();
   }

   @Override
   public void updateAlt() {
      this.updateMain();
   }

   public static boolean checkNext() {
      AnchorMacroModule anchorMacroModule = RegistryComponent.REF.compute(AnchorMacroModule.class);
      return anchorMacroModule != null && anchorMacroModule.check_36();
   }

   public void updateMain() {
      this.count = 0;
      this.countAlt = 0;
      this.countNext = 0;
      this.countMain = 0;
      this.countSub = 0;
      this.countExtra = 0;
      this.countCore = 0;
      this.flag = false;
      this.flagAlt = false;
      this.flagNext = false;
      this.flagMain = false;
      this.flagSub = false;
      this.countAux = 0;
      this.blockPos = null;
      this.blockPosAlt = null;
      this.count_8 = 0;
      this.count_9 = 0;
      this.count_10 = 0;
      flagExtra = false;
      this.flagCore = false;
      this.flagAux = false;
      this.list.clear();
   }

   public boolean check() {
      if (!this.refCore.getBoolean()) {
         return false;
      }

      String str = this.refAux.getTextMain();
      if ("ALWAYS".equals(str)) {
         return true;
      }

      if (!"HOLD_SLOT".equals(str)) {
         return "KEY_BIND".equals(str) ? GuiComponent3.matchesAlt(this.ref_8.getInteger()) : false;
      }

      int num = -1;

      for (int num2 = 0; num2 < 9; num2++) {
         if (this.mc.player.getInventory().getStack(num2).isOf(Items.RESPAWN_ANCHOR)) {
            num = num2;
            break;
         }
      }

      return num != -1 && num < this.mc.options.hotbarKeys.length && this.mc.options.hotbarKeys[num].isPressed();
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (!checkNext()) {
         if (arg.checkNext() && this.mc.player != null && this.mc.world != null && !GuiComponent18.matches(this.mc) && this.mc.interactionManager != null) {
            if (this.countSub > 0) {
               this.countSub--;
            } else if (this.ref_12.getBoolean() && this.checkSub()) {
               this.countSub = (int)(this.ref_13.getDoubleMain() * 20.0);
            } else if (!this.checkAlt()) {
               if (this.flagNext && this.ref_10.getBoolean()) {
                  if (this.countMain < this.ref_11.getDoubleMain().intValue()) {
                     this.countMain++;
                  } else {
                     this.countMain = 0;
                     this.apply(Items.RESPAWN_ANCHOR);
                     this.flagNext = false;
                  }
               } else {
                  boolean flag2 = GuiComponent3.matchesAlt(this.ref.getInteger());
                  boolean flag3 = GuiComponent3.matchesAlt(this.refAlt.getInteger());
                  if (!flag2 && !flag3) {
                     boolean flag4 = false;
                  } else {
                     boolean flag5 = true;
                  }

                  boolean flag6 = flag2 && !this.flagCore || flag3 && !this.flagAux;
                  this.flagCore = flag2;
                  this.flagAux = flag3;
                  boolean flag7;
                  if (this.ref_15.matches("CLICK")) {
                     if (flag2 && flag6) {
                        this.flagMain = true;
                        this.countAux = 0;
                     }

                     flag7 = this.flagMain;
                  } else {
                     flag7 = flag2;
                  }

                  if (!flag7 && !flag3) {
                     flagExtra = false;
                     this.flagMain = false;
                     this.countAux = 0;
                     this.flag = false;
                     this.flagAlt = false;
                     this.flagNext = false;
                     this.countCore = 0;
                     this.blockPos = null;
                     this.count_9 = 0;
                  } else if (AutoCrystalModule.check_12()) {
                     flagExtra = false;
                  } else if (flagExtra || !this.mc.player.isUsingItem() && !this.checkAlt()) {
                     if (!flagExtra) {
                        if (flag3) {
                           flagExtra = true;
                        } else if (flag6 || this.ref_15.matches("CLICK") && this.flagMain) {
                           boolean flag8 = this.mc.crosshairTarget instanceof BlockHitResult blockHitResult
                              && this.mc.world.getBlockState(blockHitResult.getBlockPos()).isOf(Blocks.RESPAWN_ANCHOR);
                           boolean flag9 = this.mc.player.getMainHandStack().isOf(Items.RESPAWN_ANCHOR)
                              || this.mc.player.getOffHandStack().isOf(Items.RESPAWN_ANCHOR)
                              || this.mc.player.getMainHandStack().isOf(Items.GLOWSTONE)
                              || this.mc.player.getOffHandStack().isOf(Items.GLOWSTONE);
                           if (flag8 || flag9) {
                              flagExtra = true;
                           }
                        }
                     }

                     if (flagExtra) {
                        BlockPos blockPos2 = null;
                        if (flag3 && !flag7) {
                           if (this.blockPos != null && this.flagAlt && this.countCore == 0) {
                              this.blockPos = null;
                              this.count_9 = 0;
                              this.flag = false;
                              this.flagAlt = false;
                           }

                           if (this.blockPos == null) {
                              if (!(this.mc.crosshairTarget instanceof BlockHitResult blockHitResult2)) {
                                 return;
                              }

                              BlockPos blockPos3 = blockHitResult2.getBlockPos();
                              if (!this.mc.world.getBlockState(blockPos3).isOf(Blocks.RESPAWN_ANCHOR)) {
                                 this.mc.options.useKey.setPressed(false);
                                 this.mc.options.useKey.wasPressed();
                                 if (!this.mc.player.getMainHandStack().isOf(Items.RESPAWN_ANCHOR)) {
                                    if (this.count < (this.ref_14.getBoolean() ? 0 : this.refNext.getDoubleMain().intValue())) {
                                       this.count++;
                                       return;
                                    }

                                    this.count = 0;
                                    this.apply(Items.RESPAWN_ANCHOR);
                                 }

                                 BlockPos blockPos4 = this.mc.world.getBlockState(blockPos3).isReplaceable() ? blockPos3 : blockPos3.offset(blockHitResult2.getSide());
                                 if (this.matchesAlt(blockPos4)) {
                                    return;
                                 }

                                 this.updateNext();
                                 this.blockPos = blockPos4;
                                 this.count_9 = 0;
                                 this.flag = false;
                                 this.flagAlt = false;
                                 return;
                              }

                              this.blockPos = blockPos3;
                              this.count_9 = 0;
                           } else if (!this.mc.world.getBlockState(this.blockPos).isOf(Blocks.RESPAWN_ANCHOR)) {
                              this.count_9++;
                              if (this.count_9 > 10) {
                                 this.blockPos = null;
                                 this.count_9 = 0;
                              }

                              return;
                           }

                           blockPos2 = this.blockPos;
                        } else {
                           BlockPos blockPos5 = this.mc.crosshairTarget instanceof BlockHitResult blockHitResult3
                                 && this.mc.world.getBlockState(blockHitResult3.getBlockPos()).isOf(Blocks.RESPAWN_ANCHOR)
                              ? blockHitResult3.getBlockPos()
                              : null;
                           if (blockPos5 != null) {
                              this.blockPos = blockPos5;
                              blockPos2 = blockPos5;
                              this.countAux = 0;
                           } else {
                              if (this.blockPos == null || !this.mc.world.getBlockState(this.blockPos).isOf(Blocks.RESPAWN_ANCHOR)) {
                                 if (this.flagAlt && this.blockPos != null) {
                                    if (this.ref_15.matches("CLICK")) {
                                       this.flagMain = false;
                                    }

                                    this.blockPos = null;
                                    this.count_9 = 0;
                                    this.flag = false;
                                    this.flagAlt = false;
                                    return;
                                 }

                                 if (this.blockPos != null) {
                                    if (!this.flagAlt && ++this.count_9 > 10) {
                                       this.blockPos = null;
                                       this.count_9 = 0;
                                    }

                                    return;
                                 }

                                 if (this.ref_15.matches("CLICK") && ++this.countAux > 20) {
                                    this.flagMain = false;
                                    this.countAux = 0;
                                 }

                                 if (this.checkMain()) {
                                    return;
                                 }

                                 if (this.mc.crosshairTarget instanceof BlockHitResult blockHitResult4) {
                                    BlockPos blockPos6 = blockHitResult4.getBlockPos();
                                    if (this.mc.world.getBlockState(blockPos6).isOf(Blocks.RESPAWN_ANCHOR)) {
                                       return;
                                    }

                                    this.mc.options.useKey.setPressed(false);
                                    this.mc.options.useKey.wasPressed();
                                    if (!this.mc.player.getMainHandStack().isOf(Items.RESPAWN_ANCHOR)) {
                                       if (this.count < (this.ref_14.getBoolean() ? 0 : this.refNext.getDoubleMain().intValue())) {
                                          this.count++;
                                          return;
                                       }

                                       this.count = 0;
                                       this.apply(Items.RESPAWN_ANCHOR);
                                    }

                                    BlockPos blockPos7 = this.mc.world.getBlockState(blockPos6).isReplaceable() ? blockPos6 : blockPos6.offset(blockHitResult4.getSide());
                                    if (this.matchesAlt(blockPos7)) {
                                       return;
                                    }

                                    this.updateNext();
                                    this.blockPos = blockPos7;
                                    this.count_9 = 0;
                                    this.countAux = 0;
                                    this.flag = false;
                                    this.flagAlt = false;
                                    return;
                                 }

                                 return;
                              }

                              blockPos2 = this.blockPos;
                           }
                        }

                        if (blockPos2 != null && this.mc.world.getBlockState(blockPos2).isOf(Blocks.RESPAWN_ANCHOR)) {
                           if (this.ref_16.getBoolean() && !this.matches(blockPos2)) {
                              this.apply(blockPos2);
                           }

                           this.mc.options.useKey.setPressed(false);
                           this.mc.options.useKey.wasPressed();
                           if (this.ref_15.matches("CLICK")) {
                              if (this.matches(blockPos2)) {
                                 this.count_10 = 0;
                              } else if (++this.count_10 > 15) {
                                 this.flagMain = false;
                                 this.countAux = 0;
                                 this.flag = false;
                                 this.flagAlt = false;
                                 this.flagNext = false;
                                 this.countCore = 0;
                                 this.blockPos = null;
                                 this.count_9 = 0;
                                 this.count_10 = 0;
                                 if (!this.mc.player.getMainHandStack().isOf(Items.RESPAWN_ANCHOR)) {
                                    this.apply(Items.RESPAWN_ANCHOR);
                                 }

                                 return;
                              }
                           }

                           int num = (Integer)this.mc.world.getBlockState(blockPos2).get(RespawnAnchorBlock.CHARGES);
                           if (num == 0) {
                              this.flagAlt = false;
                              if (!this.flag) {
                                 if (!this.mc.player.getMainHandStack().isOf(Items.GLOWSTONE)) {
                                    if (this.count < (this.ref_14.getBoolean() ? 0 : this.refNext.getDoubleMain().intValue())) {
                                       this.count++;
                                       return;
                                    }

                                    this.count = 0;
                                    this.apply(Items.GLOWSTONE);
                                 }

                                 if (this.countAlt < (this.ref_14.getBoolean() ? 0 : this.refMain.getDoubleMain().intValue())) {
                                    this.countAlt++;
                                    return;
                                 }

                                 this.countAlt = 0;
                                 if (this.matches(blockPos2)) {
                                    this.updateNext();
                                    this.flag = true;
                                    this.countExtra = 0;
                                 }
                              } else if (++this.countExtra > 10) {
                                 this.flag = false;
                                 this.countExtra = 0;
                              }
                           } else if (num > 0 && !this.flagAlt) {
                              this.flag = false;
                              this.countExtra = 0;
                              if (this.check()) {
                                 int num2 = this.ref_9.getDoubleMain().intValue();
                                 int num3 = this.countCore + 1;
                                 if (num3 < num2) {
                                    if (!this.mc.player.getMainHandStack().isOf(Items.RESPAWN_ANCHOR)) {
                                       if (this.count < (this.ref_14.getBoolean() ? 0 : this.refNext.getDoubleMain().intValue())) {
                                          this.count++;
                                          return;
                                       }

                                       this.count = 0;
                                       this.apply(Items.RESPAWN_ANCHOR);
                                    }

                                    if (this.countNext < (this.ref_14.getBoolean() ? 0 : this.refSub.getDoubleMain().intValue())) {
                                       this.countNext++;
                                       return;
                                    }

                                    this.countNext = 0;
                                    if (this.matches(blockPos2)) {
                                       this.updateNext();
                                       this.updateNext();
                                    }

                                    this.countCore = num3;
                                    this.flagAlt = true;
                                 } else {
                                    int num4 = this.refExtra.getDoubleMain().intValue() - 1;
                                    if (GuiComponent12.getInt() != num4) {
                                       if (this.count < (this.ref_14.getBoolean() ? 0 : this.refNext.getDoubleMain().intValue())) {
                                          this.count++;
                                          return;
                                       }

                                       this.count = 0;
                                       GuiComponent12.applyAlt(num4);
                                    }

                                    if (this.countNext < (this.ref_14.getBoolean() ? 0 : this.refSub.getDoubleMain().intValue())) {
                                       this.countNext++;
                                       return;
                                    }

                                    this.countNext = 0;
                                    if (this.matches(blockPos2)) {
                                       this.updateNext();
                                    }

                                    this.flagAlt = true;
                                    this.countCore = 0;
                                    if (this.ref_10.getBoolean()) {
                                       this.flagNext = true;
                                       this.countMain = 0;
                                    }
                                 }
                              } else {
                                 int num5 = this.refExtra.getDoubleMain().intValue() - 1;
                                 if (GuiComponent12.getInt() != num5) {
                                    if (this.count < (this.ref_14.getBoolean() ? 0 : this.refNext.getDoubleMain().intValue())) {
                                       this.count++;
                                       return;
                                    }

                                    this.count = 0;
                                    GuiComponent12.applyAlt(num5);
                                 }

                                 if (this.countNext < (this.ref_14.getBoolean() ? 0 : this.refSub.getDoubleMain().intValue())) {
                                    this.countNext++;
                                    return;
                                 }

                                 this.countNext = 0;
                                 if (this.matches(blockPos2)) {
                                    this.updateNext();
                                 }

                                 this.flagAlt = true;
                                 if (this.ref_10.getBoolean()) {
                                    this.flagNext = true;
                                    this.countMain = 0;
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
   }

   public boolean checkSub() {
      for (PlayerEntity player2 : this.mc.world.getPlayers()) {
         if (player2 != this.mc.player && (player2.isDead() || player2.getHealth() <= 0.0F) && !this.list.contains(player2)) {
            this.list.add(player2);
            return true;
         }
      }

      this.list.removeIf(playerEntity -> !playerEntity.isDead() && playerEntity.getHealth() > 0.0F);
      return false;
   }

   public boolean checkAlt() {
      if (this.mc.player == null) {
         return false;
      }

      if (this.mc.player.isUsingItem()) {
         return true;
      }

      boolean flag2 = this.mc.player.getMainHandStack().getItem() instanceof ShieldItem || this.mc.player.getOffHandStack().getItem() instanceof ShieldItem;
      boolean flag3 = GuiComponent3.matchesAlt(this.ref.getInteger()) || this.flagMain || GuiComponent3.matchesAlt(this.refAlt.getInteger());
      return flag2 && flag3;
   }

   public void updateNext() {
      if (this.mc.interactionManager != null && this.mc.player != null && this.mc.player.isUsingItem()) {
         this.mc.interactionManager.stopUsingItem(this.mc.player);
      }

      ((MinecraftClientAccessor2)this.mc).invokeStartUseItem();
   }

   public boolean checkMain() {
      int num = this.ref.getInteger();
      if (num < 0) {
         return false;
      }

      Key key = GuiComponent3.computeKey(this.mc.options.useKey);
      return key != null && key.getCode() == num;
   }

   public void apply(Item item) {
      for (int num = 0; num < 9; num++) {
         if (this.mc.player.getInventory().getStack(num).isOf(item)) {
            GuiComponent12.applyAlt(num);
            return;
         }
      }
   }

   public boolean matchesAlt(BlockPos blockPos) {
      if (this.mc.world != null && blockPos != null) {
         BlockState state = this.mc.world.getBlockState(blockPos);
         if (!state.isOf(Blocks.FIRE) && !state.isOf(Blocks.SOUL_FIRE)) {
            this.blockPosAlt = null;
            this.count_8 = 0;
            return false;
         }

         if (!blockPos.equals(this.blockPosAlt)) {
            this.blockPosAlt = blockPos;
            this.count_8 = 0;
         }

         if (this.count_8 > 8) {
            this.count_8 = 0;
         }

         if (this.count_8 == 0) {
            this.mc.interactionManager.attackBlock(blockPos, Direction.UP);
            GlComponent5.apply(this.mc.player, Hand.MAIN_HAND);
         } else {
            this.mc.interactionManager.updateBlockBreakingProgress(blockPos, Direction.UP);
         }

         this.count_8++;
         return true;
      } else {
         return false;
      }
   }

   public void apply(BlockPos blockPos) {
      float[] fValArr = InputComponent2.compute(this.mc.player.getEyePos(), Vec3d.ofCenter(blockPos));
      float fVal = this.ref_17.getDoubleMain().floatValue();
      float fVal2 = Math.clamp(MathHelper.wrapDegrees(fValArr[0] - this.mc.player.getYaw()), -fVal, fVal);
      float fVal3 = Math.clamp(fValArr[1] - this.mc.player.getPitch(), -fVal, fVal);
      this.mc.player.setYaw(this.mc.player.getYaw() + fVal2);
      this.mc.player.setPitch(Math.clamp(this.mc.player.getPitch() + fVal3, -90.0F, 90.0F));
   }

   public boolean matches(BlockPos blockPos) {
      if (this.mc.world != null && blockPos != null) {
         return !this.mc.world.getBlockState(blockPos).isOf(Blocks.RESPAWN_ANCHOR)
            ? false
            : this.mc.crosshairTarget instanceof BlockHitResult blockHitResult && blockHitResult.getBlockPos().equals(blockPos);
      } else {
         return false;
      }
   }
}
