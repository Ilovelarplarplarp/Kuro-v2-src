package kuro.module.combat;

import kuro.core.cfg.CfgComponent9;
import kuro.core.world.WorldComponent;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent12;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.mixin.MinecraftClientAccessor2;
import kuro.module.combat.swap.SwapComponent2;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gl.GlComponent5;
import kuro.render.gui.GuiComponent12;
import kuro.render.gui.GuiComponent18;
import kuro.render.gui.GuiComponent19;
import kuro.render.gui.GuiComponent3;
import kuro.render.gui.GuiComponent4;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.RespawnAnchorBlock;
import net.minecraft.client.util.InputUtil.Key;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.item.ShieldItem;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public class AnchorMacroModule extends RegistryComponent4 {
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
   public final WorldComponent8 ref_12 = new WorldComponent8("Fast Mode", "Switch slot and act in the same tick for faster spam", false);
   public final WorldComponent8 ref_13 = new WorldComponent8("Legit Mode", "Manual aim; only charges and detonates when your crosshair is on the anchor", false);
   public final WorldComponent8 ref_14 = new WorldComponent8("Self Protection", "Place a glowstone block at your crosshair before detonating", true);
   public final WorldComponent12 ref_15 = new WorldComponent12("Activation", "HOLD", "HOLD", "CLICK");
   public int count;
   public int countAlt;
   public int countNext;
   public int countMain;
   public int countSub;
   public int countExtra;
   public boolean flag;
   public boolean flagAlt;
   public boolean flagNext;
   public boolean flagMain;
   public boolean flagSub;
   public int countCore;
   public BlockPos blockPos;
   public BlockPos blockPosAlt;
   public int countAux;
   public int count_8;
   public int count_9;
   public static volatile boolean flagExtra = false;
   public boolean flagCore = false;
   public boolean flagAux = false;
   public boolean flag_8 = false;
   public boolean flag_9;
   public int count_10;
   public BlockPos blockPosNext;

   public static boolean checkSub() {
      return flagExtra;
   }

   public AnchorMacroModule() {
      super(
         "AnchorMacro",
         "Auto Anchor with a Legit Mode (you aim; it only charges and detonates with your crosshair on the anchor) and Self Protection glowstone, and no pause after a kill",
         RegistryMode.REF
      );
      this.apply(
         this.ref_15,
         this.ref,
         this.refAlt,
         this.refNext,
         this.refMain,
         this.refSub,
         this.refExtra,
         this.ref_12,
         this.ref_13,
         this.ref_14,
         this.refCore,
         this.refAux,
         this.ref_8,
         this.ref_9,
         this.ref_10,
         this.ref_11
      );
      this.ref_14.compute(() -> this.ref_13.getBoolean());
   }

   @Override
   public void update() {
      this.updateNext();
   }

   @Override
   public void updateAlt() {
      this.updateNext();
   }

   public void updateNext() {
      this.count = 0;
      this.countAlt = 0;
      this.countNext = 0;
      this.countMain = 0;
      this.countSub = 0;
      this.countExtra = 0;
      this.flag = false;
      this.flagAlt = false;
      this.flagNext = false;
      this.flagMain = false;
      this.flagSub = false;
      this.countCore = 0;
      this.blockPos = null;
      this.blockPosAlt = null;
      this.countAux = 0;
      this.count_8 = 0;
      this.count_9 = 0;
      flagExtra = false;
      this.flagCore = false;
      this.flagAux = false;
      this.flag_8 = false;
      this.flag_9 = false;
      this.count_10 = 0;
      this.blockPosNext = null;
   }

   public boolean checkMain() {
      if (!this.refCore.getBoolean()) {
         return false;
      }

      String str = this.refAux.getTextMain();
      if ("ALWAYS".equals(str)) {
         return true;
      }

      if (!"HOLD_SLOT".equals(str)) {
         return "KEY_BIND".equals(str) ? GuiComponent3.matchesNext(this.ref_8.getInteger()) : false;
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
      this.flag_8 = false;
      if (arg.checkNext() && this.mc.player != null && this.mc.world != null && !GuiComponent18.matches(this.mc) && this.mc.interactionManager != null) {
         if (!this.checkNext()) {
            if (!GuiComponent19.checkAlt()) {
               if (this.flagNext && this.ref_10.getBoolean()) {
                  if (this.countMain < this.ref_11.getDoubleMain().intValue()) {
                     this.countMain++;
                  } else {
                     this.countMain = 0;
                     this.matches(Items.RESPAWN_ANCHOR);
                     this.flagNext = false;
                  }
               } else {
                  boolean flag2 = GuiComponent3.matchesNext(this.ref.getInteger());
                  boolean flag3 = GuiComponent3.matchesNext(this.refAlt.getInteger());
                  boolean flag4 = flag2 && !this.flagCore;
                  boolean flag5 = flag4 || flag3 && !this.flagAux;
                  this.flagCore = flag2;
                  this.flagAux = flag3;
                  boolean flag6;
                  if (this.ref_15.matches("CLICK")) {
                     if (flag2 && flag5) {
                        this.flagMain = true;
                        this.countCore = 0;
                     }

                     flag6 = this.flagMain;
                  } else {
                     flag6 = flag2;
                  }

                  if (!flag6 && !flag3) {
                     flagExtra = false;
                     this.flagMain = false;
                     this.countCore = 0;
                     this.flag = false;
                     this.flagAlt = false;
                     this.flagNext = false;
                     this.countExtra = 0;
                     this.blockPos = null;
                     this.count_8 = 0;
                     this.flag_9 = false;
                     this.count_10 = 0;
                     this.blockPosNext = null;
                  } else if (AutoCrystalModule.check_12()) {
                     flagExtra = false;
                  } else if (flagExtra || !this.mc.player.isUsingItem() && !this.checkNext()) {
                     if (!flagExtra) {
                        if (flag3) {
                           flagExtra = true;
                        } else if (flag5 || this.ref_15.matches("CLICK") && this.flagMain) {
                           boolean flag7 = this.mc.crosshairTarget instanceof BlockHitResult blockHitResult
                              && this.mc.world.getBlockState(blockHitResult.getBlockPos()).isOf(Blocks.RESPAWN_ANCHOR);
                           boolean flag8 = this.mc.player.getMainHandStack().isOf(Items.RESPAWN_ANCHOR)
                              || this.mc.player.getOffHandStack().isOf(Items.RESPAWN_ANCHOR)
                              || this.mc.player.getMainHandStack().isOf(Items.GLOWSTONE)
                              || this.mc.player.getOffHandStack().isOf(Items.GLOWSTONE);
                           if (flag7 || flag8) {
                              flagExtra = true;
                           }
                        }
                     }

                     if (flagExtra) {
                        BlockPos blockPos2 = null;
                        if (flag3 && !flag6) {
                           if (this.blockPos != null && this.flagAlt && this.countExtra == 0) {
                              this.blockPos = null;
                              this.count_8 = 0;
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
                                    if (this.count < this.getIntNext()) {
                                       this.count++;
                                       return;
                                    }

                                    this.count = 0;
                                    if (!this.matches(Items.RESPAWN_ANCHOR)) {
                                       return;
                                    }
                                 }

                                 BlockPos blockPos4 = this.mc.world.getBlockState(blockPos3).isReplaceable() ? blockPos3 : blockPos3.offset(blockHitResult2.getSide());
                                 if (this.matches(blockPos4)) {
                                    return;
                                 }

                                 if (!this.checkAlt()) {
                                    return;
                                 }

                                 this.blockPos = blockPos4;
                                 this.count_8 = 0;
                                 this.flag = false;
                                 this.flagAlt = false;
                                 return;
                              }

                              this.blockPos = blockPos3;
                              this.count_8 = 0;
                           } else if (!this.mc.world.getBlockState(this.blockPos).isOf(Blocks.RESPAWN_ANCHOR)) {
                              this.count_8++;
                              if (this.count_8 > 10) {
                                 this.blockPos = null;
                                 this.count_8 = 0;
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
                              this.countCore = 0;
                           } else {
                              if (this.blockPos == null || !this.mc.world.getBlockState(this.blockPos).isOf(Blocks.RESPAWN_ANCHOR)) {
                                 if (this.flagAlt && this.blockPos != null) {
                                    if (this.ref_15.matches("CLICK")) {
                                       this.flagMain = false;
                                    }

                                    this.blockPos = null;
                                    this.count_8 = 0;
                                    this.flag = false;
                                    this.flagAlt = false;
                                    return;
                                 }

                                 if (this.blockPos != null) {
                                    if (!this.flagAlt && ++this.count_8 > 10) {
                                       this.blockPos = null;
                                       this.count_8 = 0;
                                    }

                                    return;
                                 }

                                 if (this.ref_15.matches("CLICK") && ++this.countCore > 20) {
                                    this.flagMain = false;
                                    this.countCore = 0;
                                 }

                                 if (!this.check()) {
                                    if (this.mc.crosshairTarget instanceof BlockHitResult blockHitResult4) {
                                       BlockPos blockPos6 = blockHitResult4.getBlockPos();
                                       if (this.mc.world.getBlockState(blockPos6).isOf(Blocks.RESPAWN_ANCHOR)) {
                                          return;
                                       }

                                       this.mc.options.useKey.setPressed(false);
                                       this.mc.options.useKey.wasPressed();
                                       if (!this.mc.player.getMainHandStack().isOf(Items.RESPAWN_ANCHOR)) {
                                          if (this.count < this.getIntNext()) {
                                             this.count++;
                                             return;
                                          }

                                          this.count = 0;
                                          if (!this.matches(Items.RESPAWN_ANCHOR)) {
                                             return;
                                          }
                                       }

                                       BlockPos blockPos7 = this.mc.world.getBlockState(blockPos6).isReplaceable() ? blockPos6 : blockPos6.offset(blockHitResult4.getSide());
                                       if (this.matches(blockPos7)) {
                                          return;
                                       }

                                       if (!this.checkAlt()) {
                                          return;
                                       }

                                       this.blockPos = blockPos7;
                                       this.count_8 = 0;
                                       this.countCore = 0;
                                       this.flag = false;
                                       this.flagAlt = false;
                                       return;
                                    }

                                    return;
                                 }

                                 if (this.ref_13.getBoolean()
                                    && this.mc.crosshairTarget instanceof BlockHitResult blockHitResult5
                                    && (
                                       this.mc.player.getMainHandStack().isOf(Items.RESPAWN_ANCHOR)
                                          || this.mc.player.getOffHandStack().isOf(Items.RESPAWN_ANCHOR)
                                    )) {
                                    BlockPos blockPos8 = blockHitResult5.getBlockPos();
                                    if (!this.mc.world.getBlockState(blockPos8).isOf(Blocks.RESPAWN_ANCHOR)) {
                                       this.blockPos = this.mc.world.getBlockState(blockPos8).isReplaceable() ? blockPos8 : blockPos8.offset(blockHitResult5.getSide());
                                       this.count_8 = 0;
                                       this.flag = false;
                                       this.flagAlt = false;
                                    }
                                 }

                                 return;
                              }

                              blockPos2 = this.blockPos;
                           }
                        }

                        if (blockPos2 != null && this.mc.world.getBlockState(blockPos2).isOf(Blocks.RESPAWN_ANCHOR)) {
                           this.mc.options.useKey.setPressed(false);
                           this.mc.options.useKey.wasPressed();
                           if (this.ref_15.matches("CLICK")) {
                              if (this.matchesAlt(blockPos2)) {
                                 this.count_9 = 0;
                              } else if (++this.count_9 > 15) {
                                 this.flagMain = false;
                                 this.countCore = 0;
                                 this.flag = false;
                                 this.flagAlt = false;
                                 this.flagNext = false;
                                 this.countExtra = 0;
                                 this.blockPos = null;
                                 this.count_8 = 0;
                                 this.count_9 = 0;
                                 if (!this.mc.player.getMainHandStack().isOf(Items.RESPAWN_ANCHOR)) {
                                    this.matches(Items.RESPAWN_ANCHOR);
                                 }

                                 return;
                              }
                           }

                           int num = (Integer)this.mc.world.getBlockState(blockPos2).get(RespawnAnchorBlock.CHARGES);
                           if (this.ref_13.getBoolean()) {
                              if (this.blockPosNext != null && !this.blockPosNext.equals(blockPos2)) {
                                 this.flag = false;
                                 this.flagAlt = false;
                                 this.countSub = 0;
                                 this.countExtra = 0;
                                 this.flag_9 = false;
                                 this.count_10 = 0;
                              }

                              this.blockPosNext = blockPos2;
                              if (this.ref_14.getBoolean() && (this.flag || num > 0) && !this.flag_9) {
                                 if (!this.matchesAlt(blockPos2)) {
                                    this.apply(blockPos2);
                                    return;
                                 }

                                 if (this.count_10 < 1) {
                                    this.count_10++;
                                    return;
                                 }

                                 this.flag_9 = true;
                              }

                              if (this.flag || num > 0) {
                                 int num2 = this.refExtra.getDoubleMain().intValue() - 1;
                                 if (GuiComponent12.getInt() != num2) {
                                    if (this.count < this.getIntNext()) {
                                       this.count++;
                                       return;
                                    }

                                    this.count = 0;
                                    GuiComponent19.matches(num2);
                                    return;
                                 }
                              }
                           }

                           if (num == 0) {
                              this.flagAlt = false;
                              if (!this.flag) {
                                 if (!this.mc.player.getMainHandStack().isOf(Items.GLOWSTONE)) {
                                    if (this.count < this.getIntNext()) {
                                       this.count++;
                                       return;
                                    }

                                    this.count = 0;
                                    if (!this.matches(Items.GLOWSTONE)) {
                                       return;
                                    }
                                 }

                                 if (this.ref_13.getBoolean() && !this.mc.player.getMainHandStack().isOf(Items.GLOWSTONE)) {
                                    return;
                                 }

                                 if (this.countAlt < this.getIntAlt()) {
                                    this.countAlt++;
                                    return;
                                 }

                                 this.countAlt = 0;
                                 if (this.matchesAlt(blockPos2) && this.checkAlt()) {
                                    this.flag = true;
                                    this.countSub = 0;
                                 }
                              } else if (!this.ref_13.getBoolean() && ++this.countSub > 10) {
                                 this.flag = false;
                                 this.countSub = 0;
                              }
                           } else if (num > 0 && !this.flagAlt) {
                              if (!this.ref_13.getBoolean()) {
                                 this.flag = false;
                                 this.countSub = 0;
                              }

                              if (this.ref_13.getBoolean()) {
                                 if (this.mc.player.getMainHandStack().isOf(Items.GLOWSTONE)) {
                                    return;
                                 }

                                 if (this.countNext < this.getIntSub()) {
                                    this.countNext++;
                                    return;
                                 }

                                 this.countNext = 0;
                                 if (!this.matchesAlt(blockPos2)) {
                                    return;
                                 }

                                 if (!this.checkAlt()) {
                                    return;
                                 }

                                 this.flagAlt = true;
                                 this.flag = false;
                                 this.flag_9 = false;
                                 this.count_10 = 0;
                                 this.countExtra = 0;
                                 if (this.ref_10.getBoolean()) {
                                    this.flagNext = true;
                                    this.countMain = 0;
                                 }

                                 return;
                              }

                              if (this.checkMain()) {
                                 int num3 = this.ref_9.getDoubleMain().intValue();
                                 int num4 = this.countExtra + 1;
                                 if (num4 < num3) {
                                    if (!this.mc.player.getMainHandStack().isOf(Items.RESPAWN_ANCHOR)) {
                                       if (this.count < this.getIntNext()) {
                                          this.count++;
                                          return;
                                       }

                                       this.count = 0;
                                       if (!this.matches(Items.RESPAWN_ANCHOR)) {
                                          return;
                                       }
                                    }

                                    if (this.countNext < this.getIntSub()) {
                                       this.countNext++;
                                       return;
                                    }

                                    this.countNext = 0;
                                    if (this.matchesAlt(blockPos2)) {
                                       this.checkAlt();
                                       this.checkAlt();
                                    }

                                    this.countExtra = num4;
                                    this.flagAlt = true;
                                 } else {
                                    int num5 = this.refExtra.getDoubleMain().intValue() - 1;
                                    if (GuiComponent12.getInt() != num5) {
                                       if (this.count < this.getIntNext()) {
                                          this.count++;
                                          return;
                                       }

                                       this.count = 0;
                                       if (!GuiComponent19.matches(num5)) {
                                          return;
                                       }
                                    }

                                    if (this.countNext < this.getIntSub()) {
                                       this.countNext++;
                                       return;
                                    }

                                    this.countNext = 0;
                                    if (this.matchesAlt(blockPos2)) {
                                       this.checkAlt();
                                    }

                                    this.flagAlt = true;
                                    this.countExtra = 0;
                                    if (this.ref_10.getBoolean()) {
                                       this.flagNext = true;
                                       this.countMain = 0;
                                    }
                                 }
                              } else {
                                 int num6 = this.refExtra.getDoubleMain().intValue() - 1;
                                 if (GuiComponent12.getInt() != num6) {
                                    if (this.count < this.getIntNext()) {
                                       this.count++;
                                       return;
                                    }

                                    this.count = 0;
                                    if (!GuiComponent19.matches(num6)) {
                                       return;
                                    }
                                 }

                                 if (this.countNext < this.getIntSub()) {
                                    this.countNext++;
                                    return;
                                 }

                                 this.countNext = 0;
                                 if (this.matchesAlt(blockPos2)) {
                                    this.checkAlt();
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

   public boolean checkNext() {
      if (this.mc.player == null) {
         return false;
      }

      if (this.mc.player.isUsingItem()) {
         return true;
      }

      boolean flag2 = this.mc.player.getMainHandStack().getItem() instanceof ShieldItem || this.mc.player.getOffHandStack().getItem() instanceof ShieldItem;
      boolean flag3 = GuiComponent3.matchesNext(this.ref.getInteger()) || this.flagMain || GuiComponent3.matchesNext(this.refAlt.getInteger());
      return flag2 && flag3;
   }

   public void apply(BlockPos blockPos) {
      if (this.mc.player != null && this.mc.world != null) {
         if (!this.mc.player.getMainHandStack().isOf(Items.GLOWSTONE)) {
            if (this.count < this.getIntNext()) {
               this.count++;
            } else {
               this.count = 0;
               this.matches(Items.GLOWSTONE);
            }
         } else if (this.mc.crosshairTarget instanceof BlockHitResult blockHitResult) {
            BlockPos blockPos2 = blockHitResult.getBlockPos();
            if (!blockPos2.equals(blockPos)) {
               BlockState state = this.mc.world.getBlockState(blockPos2);
               BlockPos blockPos3 = state.isReplaceable() ? blockPos2 : blockPos2.offset(blockHitResult.getSide());
               if (!blockPos3.equals(blockPos) && SwapComponent2.matchesNext(blockPos3)) {
                  if (this.mc.player.canInteractWithBlockAt(blockPos3, 1.0)) {
                     if (this.checkAlt()) {
                        this.flag_9 = true;
                     }
                  }
               }
            }
         }
      }
   }

   public boolean checkAlt() {
      if (this.mc.interactionManager == null || this.mc.player == null) {
         return false;
      }

      if (this.ref_13.getBoolean() && this.flag_8) {
         return false;
      }

      if (this.mc.player.isUsingItem()) {
         this.mc.interactionManager.stopUsingItem(this.mc.player);
      }

      if (this.ref_13.getBoolean()) {
         if (this.mc.crosshairTarget instanceof BlockHitResult blockHitResult) {
            this.flag_8 = true;
            return GuiComponent4.computeActionResult(blockHitResult, true).isAccepted();
         } else {
            return false;
         }
      } else {
         this.flag_8 = true;
         ((MinecraftClientAccessor2)this.mc).invokeStartUseItem();
         return true;
      }
   }

   public boolean check() {
      int num = this.ref.getInteger();
      if (num < 0) {
         return false;
      }

      Key key = GuiComponent3.computeKey(this.mc.options.useKey);
      return key != null && key.getCode() == num;
   }

   public boolean matches(Item item) {
      for (int num = 0; num < 9; num++) {
         if (this.mc.player.getInventory().getStack(num).isOf(item)) {
            return GuiComponent19.matches(num);
         }
      }

      return false;
   }

   public int getIntNext() {
      return this.ref_12.getBoolean() ? 0 : this.refNext.getDoubleMain().intValue();
   }

   public int getIntAlt() {
      return this.ref_12.getBoolean() ? 0 : this.refMain.getDoubleMain().intValue();
   }

   public int getIntSub() {
      return this.ref_12.getBoolean() ? 0 : this.refSub.getDoubleMain().intValue();
   }

   public boolean matches(BlockPos blockPos) {
      if (this.mc.world != null && blockPos != null) {
         BlockState state = this.mc.world.getBlockState(blockPos);
         if (!state.isOf(Blocks.FIRE) && !state.isOf(Blocks.SOUL_FIRE)) {
            this.blockPosAlt = null;
            this.countAux = 0;
            return false;
         }

         if (!blockPos.equals(this.blockPosAlt)) {
            this.blockPosAlt = blockPos;
            this.countAux = 0;
         }

         if (this.countAux > 8) {
            this.countAux = 0;
         }

         if (this.countAux == 0) {
            this.mc.interactionManager.attackBlock(blockPos, Direction.UP);
            GlComponent5.apply(this.mc.player, Hand.MAIN_HAND);
         } else {
            this.mc.interactionManager.updateBlockBreakingProgress(blockPos, Direction.UP);
         }

         this.countAux++;
         return true;
      } else {
         return false;
      }
   }

   public boolean matchesAlt(BlockPos blockPos) {
      if (this.mc.world != null && blockPos != null) {
         return !this.mc.world.getBlockState(blockPos).isOf(Blocks.RESPAWN_ANCHOR)
            ? false
            : this.mc.crosshairTarget instanceof BlockHitResult blockHitResult && blockHitResult.getBlockPos().equals(blockPos);
      } else {
         return false;
      }
   }
}
