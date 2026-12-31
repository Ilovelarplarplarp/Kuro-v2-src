package kuro.module.combat.swap;

import kuro.core.cfg.CfgComponent16;
import kuro.input.InputComponent11;
import kuro.input.InputComponent17;
import kuro.input.InputComponent2;
import kuro.input.InputComponent3;
import kuro.module.combat.SafeAnchorModule;
import kuro.render.gui.GuiComponent12;
import kuro.render.gui.GuiComponent18;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class SwapComponent3 {
   public static final MinecraftClient MC = MinecraftClient.getInstance();
   public final SafeAnchorModule ref;
   public SwapComponent3.Mode refAlt = SwapComponent3.Mode.REF;
   public int count = 0;
   public int countAlt = 0;
   public boolean flag = false;
   public BlockPos blockPos = null;
   public BlockPos blockPosAlt = null;
   public final InputComponent3 refNext = new InputComponent3();
   public boolean flagAlt;
   public static final float AMOUNT = 2.5F;
   public static final float AMOUNTAlt = 4.5F;
   public Vec3d vec3d;
   public SwapComponent3.Mode refMain = SwapComponent3.Mode.REF;
   public float amount = Float.NaN;
   public float amountAlt = Float.NaN;

   public SwapComponent3(SafeAnchorModule arg) {
      this.ref = arg;
   }

   public boolean check() {
      return this.flag;
   }

   public void apply(boolean bl) {
      this.flag = bl;
   }

   public BlockPos getBlockPos() {
      return this.blockPos;
   }

   public void apply(BlockPos blockPos) {
      this.blockPos = blockPos;
   }

   public InputComponent3 getAlt() {
      return this.refNext;
   }

   public void updateExtra() {
      this.flag = false;
      this.refAlt = SwapComponent3.Mode.REF;
      this.count = 0;
      this.countAlt = 0;
      this.blockPos = null;
      this.blockPosAlt = null;
      this.vec3d = null;
      this.refMain = SwapComponent3.Mode.REF;
      this.amount = Float.NaN;
      this.amountAlt = Float.NaN;
      this.refNext.updateSub();
      InputComponent11.updateCore();
   }

   public void apply(CfgComponent16 arg) {
      if (arg.get() == CfgComponent16.Mode.REF) {
         if (!GuiComponent18.matches(MC) && MC.player != null && MC.world != null) {
            if (this.ref.getIntAlt() > 0) {
               this.ref.apply(this.ref.getIntAlt() - 1);
            } else {
               if (!this.flag) {
                  int num = this.ref.get_10().getInt();
                  if (!this.ref.check()) {
                     this.countAlt = 0;
                     return;
                  }

                  if (this.countAlt < num) {
                     this.countAlt++;
                     return;
                  }

                  this.countAlt = 0;
                  this.flag = true;
                  this.refAlt = SwapComponent3.Mode.REFAlt;
                  this.count = 0;
                  this.refNext.updateSub();
               }

               if (this.flag) {
                  if (this.blockPos != null && MC.player.getEyePos().distanceTo(Vec3d.ofCenter(this.blockPos)) > this.ref.getNext().getDoubleMain()) {
                     this.updateExtra();
                  } else {
                     this.updateAux();
                     int num2 = this.ref.get().getEnum() == SafeAnchorModule.Mode.REF
                        ? 60
                        : Math.max(10, Math.round(this.ref.getAux().getDoubleMain().floatValue() * 6.0F));
                     this.refNext.matches(num2);
                     this.updateEx();
                     boolean flag2 = this.ref.get_18().getBoolean() && this.ref.get().getEnum() == SafeAnchorModule.Mode.REF;
                     int num3 = flag2 ? 10 : this.ref.get_12().getDoubleMain().intValue();
                     int num4 = 0;

                     while (this.flag && num4 < num3) {
                        int num5 = flag2 ? 0 : this.computeInt(this.refAlt);
                        if (this.count < num5) {
                           this.count++;
                           break;
                        }

                        this.updateAux();
                        this.refNext.matches(num2);
                        this.updateEx();
                        SwapComponent3.Mode mode = this.refAlt;
                        switch (this.refAlt) {
                           case REFAlt:
                              this.updateMain();
                              break;
                           case REFNext:
                              this.updateCore();
                              break;
                           case REFMain:
                              this.updateNext();
                              break;
                           case REFSub:
                              this.update();
                              break;
                           case REFExtra:
                              this.updateAlt();
                              break;
                           case REFCore:
                              this.updateSub();
                              break;
                           case REFAux:
                              this.updateExtra();
                        }

                        num4++;
                        if (this.refAlt == mode || this.refAlt == SwapComponent3.Mode.REF) {
                           break;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public void updateAux() {
      this.flagAlt = false;
      if (MC.player != null && MC.world != null) {
         Vec3d vec = null;
         switch (this.refAlt) {
            case REFAlt:
               BlockHitResult blockHitResult2 = SwapComponent2.computeBlockHitResult(this.ref.getNext().getDoubleMain());
               if (blockHitResult2 != null) {
                  BlockPos blockPos2 = blockHitResult2.getBlockPos();
                  if (MC.world.getBlockState(blockPos2).isOf(Blocks.RESPAWN_ANCHOR)) {
                     BlockHitResult blockHitResult3 = SwapComponent2.computeBlockHitResult(blockPos2);
                     if (blockHitResult3 != null) {
                        vec = blockHitResult3.getPos();
                     }
                  } else {
                     BlockPos blockPos3 = SwapComponent2.matchesNext(blockPos2) ? blockPos2 : blockPos2.offset(blockHitResult2.getSide());
                     BlockHitResult blockHitResult4 = SwapComponent2.computeBlockHitResult(blockPos3, null);
                     if (blockHitResult4 != null) {
                        vec = blockHitResult4.getPos();
                     }
                  }
               }
               break;
            case REFNext:
               if (this.blockPos != null) {
                  if (MC.world.getBlockState(this.blockPos).isOf(Blocks.RESPAWN_ANCHOR)) {
                     BlockHitResult blockHitResult5 = SwapComponent2.computeBlockHitResult(this.blockPos);
                     if (blockHitResult5 != null) {
                        vec = blockHitResult5.getPos();
                     }
                  } else {
                     BlockHitResult blockHitResult6 = SwapComponent2.computeBlockHitResult(this.blockPos, null);
                     if (blockHitResult6 != null) {
                        vec = blockHitResult6.getPos();
                     }
                  }
               }
               break;
            case REFMain:
            case REFExtra:
            case REFCore:
               if (this.blockPos != null) {
                  BlockHitResult blockHitResult7 = SwapComponent2.computeBlockHitResult(this.blockPos);
                  if (blockHitResult7 != null) {
                     vec = blockHitResult7.getPos();
                  }
               }
               break;
            case REFSub:
               if (!SwapComponent2.matches(this.blockPosAlt, this.blockPos, this.ref.getNext().getDoubleMain())) {
                  this.blockPosAlt = SwapComponent2.computeBlockPos(this.blockPos, this.ref.getNext().getDoubleMain());
               }

               if (this.blockPosAlt != null && this.ref.matches(this.blockPos) && SwapComponent2.matchesNext(this.blockPosAlt)) {
                  BlockHitResult blockHitResult8 = SwapComponent2.computeBlockHitResult(this.blockPosAlt, this.blockPos);
                  if (blockHitResult8 != null) {
                     vec = blockHitResult8.getPos();
                  }
               } else if (this.blockPos != null) {
                  BlockHitResult blockHitResult9 = SwapComponent2.computeBlockHitResult(this.blockPos);
                  if (blockHitResult9 != null) {
                     vec = blockHitResult9.getPos();
                  }
               }
         }

         if (vec != null) {
            this.flagAlt = true;
            this.vec3d = vec;
            this.refMain = this.refAlt;
            this.apply(vec);
         }
      }
   }

   public void apply(Vec3d vec3d) {
      if (MC.player != null) {
         if (this.ref.get().getEnum() == SafeAnchorModule.Mode.REF) {
            this.refNext.computeExtra(9.5F).compute(0.5F).computeNext(true).computeAlt(true).compute(InputComponent3.Mode.IZ).compute(false);
         } else {
            float fVal = Math.clamp((float)(this.ref.getAux().getDoubleMain() / 36.0 * 9.5), 0.1F, 9.5F);
            this.refNext.computeExtra(fVal).compute(1.0F).computeNext(true).computeAlt(true).compute(InputComponent3.Mode.IZ).compute(false);
         }

         this.refNext.apply(vec3d.x, vec3d.y, vec3d.z);
      }
   }

   public void updateEx() {
      if (MC.player != null) {
         if (this.ref.get().getEnum() != SafeAnchorModule.Mode.REFNext) {
            if (this.flagAlt) {
               float fVal = this.refNext.getFloatMain();
               float fVal2 = this.refNext.getFloatExt();
               if (this.ref.get().getEnum() == SafeAnchorModule.Mode.REF) {
                  float fVal3 = this.ref.get_18().getBoolean() ? 180.0F : Math.clamp(this.ref.getAux().getDoubleMain().floatValue() / 4.0F, 15.0F, 180.0F);
                  float fVal4 = Float.isNaN(this.amount) ? MC.player.getYaw() : this.amount;
                  float fVal5 = Float.isNaN(this.amountAlt) ? MC.player.getPitch() : this.amountAlt;
                  float[] fValArr = this.get();
                  float fVal6 = Math.clamp(MathHelper.wrapDegrees(fValArr[0] - fVal4), -fVal3, fVal3);
                  float fVal7 = Math.clamp(fValArr[1] - fVal5, -fVal3, fVal3);
                  InputComponent11.apply(fVal4 + fVal6, fVal5 + fVal7, 10.0F, 20);
                  this.amount = InputComponent11.getFloatAux();
                  this.amountAlt = InputComponent11.getFloatSub();
               } else {
                  MC.player.setYaw(fVal);
                  MC.player.setPitch(fVal2);
               }
            }
         }
      }
   }

   public float[] get() {
      return this.vec3d != null && MC.player != null
         ? InputComponent2.compute(MC.player.getEyePos(), this.vec3d)
         : new float[]{this.refNext.getFloatMain(), this.refNext.getFloatExt()};
   }

   public boolean matches(BlockHitResult blockHitResult) {
      if (blockHitResult != null && MC.player != null) {
         float[] fValArr = InputComponent2.compute(MC.player.getEyePos(), blockHitResult.getPos());
         if (this.ref.get().getEnum() != SafeAnchorModule.Mode.REF) {
            return !InputComponent17.matches(fValArr[0], fValArr[1], 4.5F) ? false : this.refNext.checkMain();
         }

         float fVal = InputComponent11.getFloatAux();
         float fVal2 = InputComponent11.getFloatSub();
         float fVal3 = Math.abs(MathHelper.wrapDegrees(fValArr[0] - fVal));
         float fVal4 = Math.abs(fValArr[1] - fVal2);
         return fVal3 <= 4.5F && fVal4 <= 4.5F || InputComponent17.matches(fValArr[0], fValArr[1], 4.5F);
      } else {
         return false;
      }
   }

   public void updateMain() {
      this.blockPosAlt = null;
      BlockHitResult blockHitResult2 = SwapComponent2.computeBlockHitResult(this.ref.getNext().getDoubleMain());
      if (blockHitResult2 == null) {
         this.updateExtra();
      } else {
         BlockPos blockPos2 = blockHitResult2.getBlockPos();
         BlockState state = MC.world.getBlockState(blockPos2);
         if (state.isOf(Blocks.RESPAWN_ANCHOR)) {
            this.blockPos = blockPos2;
            if (MC.player.getEyePos().distanceTo(Vec3d.ofCenter(this.blockPos)) > this.ref.getNext().getDoubleMain()) {
               this.updateExtra();
            } else {
               if (SwapComponent2.matches(this.blockPos)) {
                  this.blockPosAlt = SwapComponent2.computeBlockPos(this.blockPos, this.ref.getNext().getDoubleMain());
                  this.apply(SwapComponent3.Mode.REFSub);
               } else {
                  this.apply(SwapComponent3.Mode.REFMain);
               }
            }
         } else {
            this.blockPos = SwapComponent2.matchesNext(blockPos2) ? blockPos2 : blockPos2.offset(blockHitResult2.getSide());
            if (MC.player.getEyePos().distanceTo(Vec3d.ofCenter(this.blockPos)) > this.ref.getNext().getDoubleMain()) {
               this.updateExtra();
            } else if (MC.world.getBlockState(this.blockPos).isOf(Blocks.RESPAWN_ANCHOR)) {
               if (SwapComponent2.matches(this.blockPos)) {
                  this.blockPosAlt = SwapComponent2.computeBlockPos(this.blockPos, this.ref.getNext().getDoubleMain());
                  this.apply(SwapComponent3.Mode.REFSub);
               } else {
                  this.apply(SwapComponent3.Mode.REFMain);
               }
            } else {
               this.apply(SwapComponent3.Mode.REFNext);
            }
         }
      }
   }

   public void updateCore() {
      if (this.blockPos == null) {
         this.updateExtra();
      } else if (MC.world.getBlockState(this.blockPos).isOf(Blocks.RESPAWN_ANCHOR)) {
         this.apply(SwapComponent3.Mode.REFMain);
      } else if (SwapComponent2.matchesNext(this.blockPos) && SwapComponent2.matches(Items.RESPAWN_ANCHOR)) {
         BlockHitResult blockHitResult2 = SwapComponent2.computeBlockHitResult(this.blockPos, null);
         if (blockHitResult2 == null) {
            this.updateExtra();
         } else if (MC.player.getEyePos().distanceTo(blockHitResult2.getPos()) > this.ref.getNext().getDoubleMain()) {
            this.updateExtra();
         } else if (this.matches(blockHitResult2)) {
            Hand hand = SwapComponent2.computeHand(Items.RESPAWN_ANCHOR);
            if (hand == Hand.MAIN_HAND && !SwapComponent2.matchesAlt(Items.RESPAWN_ANCHOR)) {
               this.updateExtra();
            } else {
               SwapComponent2.apply(blockHitResult2, hand, this.ref.get().getEnum());
               this.apply(SwapComponent3.Mode.REFMain);
            }
         }
      } else {
         this.updateExtra();
      }
   }

   public void updateNext() {
      if (this.blockPos == null) {
         this.updateExtra();
      } else if (SwapComponent2.matches(this.blockPos)) {
         this.blockPosAlt = SwapComponent2.computeBlockPos(this.blockPos, this.ref.getNext().getDoubleMain());
         this.apply(SwapComponent3.Mode.REFSub);
      } else if (!SwapComponent2.matches(Items.GLOWSTONE)) {
         this.updateExtra();
      } else {
         BlockHitResult blockHitResult2 = SwapComponent2.computeBlockHitResult(this.blockPos);
         if (blockHitResult2 == null) {
            this.updateExtra();
         } else if (MC.player.getEyePos().distanceTo(blockHitResult2.getPos()) > this.ref.getNext().getDoubleMain()) {
            this.updateExtra();
         } else if (this.matches(blockHitResult2)) {
            Hand hand = SwapComponent2.computeHand(Items.GLOWSTONE);
            if (hand == Hand.MAIN_HAND && !SwapComponent2.matchesAlt(Items.GLOWSTONE)) {
               this.updateExtra();
            } else {
               SwapComponent2.apply(blockHitResult2, hand, this.ref.get().getEnum());
               this.blockPosAlt = SwapComponent2.computeBlockPos(this.blockPos, this.ref.getNext().getDoubleMain());
               this.apply(SwapComponent3.Mode.REFSub);
            }
         }
      }
   }

   public void update() {
      if (!SwapComponent2.matches(this.blockPosAlt, this.blockPos, this.ref.getNext().getDoubleMain())) {
         this.blockPosAlt = SwapComponent2.computeBlockPos(this.blockPos, this.ref.getNext().getDoubleMain());
      }

      if (this.ref.matches(this.blockPos) && this.blockPosAlt != null && SwapComponent2.matchesNext(this.blockPosAlt)) {
         BlockHitResult blockHitResult2 = SwapComponent2.computeBlockHitResult(this.blockPosAlt, this.blockPos);
         if (blockHitResult2 == null) {
            this.apply(SwapComponent3.Mode.REFExtra);
         } else if (MC.player.getEyePos().distanceTo(blockHitResult2.getPos()) > this.ref.getNext().getDoubleMain()) {
            this.apply(SwapComponent3.Mode.REFExtra);
         } else if (this.matches(blockHitResult2)) {
            if (!SwapComponent2.matches(Items.GLOWSTONE)) {
               this.apply(SwapComponent3.Mode.REFExtra);
            } else {
               Hand hand = SwapComponent2.computeHand(Items.GLOWSTONE);
               if (hand == Hand.MAIN_HAND && !SwapComponent2.matchesAlt(Items.GLOWSTONE)) {
                  this.apply(SwapComponent3.Mode.REFExtra);
               } else {
                  SwapComponent2.apply(blockHitResult2, hand, this.ref.get().getEnum());
                  this.apply(SwapComponent3.Mode.REFExtra);
               }
            }
         }
      } else {
         this.apply(SwapComponent3.Mode.REFExtra);
      }
   }

   public void updateAlt() {
      if (MC.player != null) {
         int num = SwapComponent2.computeInt(this.ref.getExtra().getDoubleMain().intValue() - 1);
         GuiComponent12.applyAlt(num);
      }

      this.updateEx();
      this.apply(SwapComponent3.Mode.REFCore);
   }

   public void updateSub() {
      if (this.blockPos == null) {
         this.updateExtra();
      } else if (this.ref.getCore().getBoolean() && SwapComponent2.matchesAlt(this.blockPos)) {
         this.updateExtra();
      } else {
         if (MC.world != null) {
            BlockState state = MC.world.getBlockState(this.blockPos);
            if (state.isAir() || SwapComponent2.matchesNext(this.blockPos)) {
               this.updateExtra();
               return;
            }
         }

         if (MC.player != null) {
            ItemStack stack = MC.player.getMainHandStack();
            if (stack.isOf(Items.GLOWSTONE) || stack.isOf(Items.RESPAWN_ANCHOR)) {
               int num = SwapComponent2.computeInt(this.ref.getExtra().getDoubleMain().intValue() - 1);
               GuiComponent12.applyAlt(num);
               return;
            }
         }

         BlockHitResult blockHitResult2 = SwapComponent2.computeBlockHitResult(this.blockPos);
         if (blockHitResult2 == null) {
            this.updateExtra();
         } else if (MC.player.getEyePos().distanceTo(blockHitResult2.getPos()) > this.ref.getNext().getDoubleMain()) {
            this.updateExtra();
         } else if (this.matches(blockHitResult2)) {
            SwapComponent2.apply(blockHitResult2, Hand.MAIN_HAND, this.ref.get().getEnum());
            if (MC.world != null) {
               MC.world.setBlockState(this.blockPos, MC.world.getFluidState(this.blockPos).getBlockState(), 0);
            }

            this.ref.apply(this.ref.getSub().getDoubleMain().intValue() + 2);
            this.apply(SwapComponent3.Mode.REFAux);
         }
      }
   }

   public int computeInt(SwapComponent3.Mode arg) {
      return switch (arg) {
         case REFNext -> this.ref.getAlt().getDoubleMain().intValue();
         case REFMain -> this.ref.getEx().getDoubleMain().intValue();
         case REFSub -> this.ref.get_11().getDoubleMain().intValue();
         case REFExtra -> this.ref.get_14().getDoubleMain().intValue();
         case REFCore -> this.ref.getSub().getDoubleMain().intValue();
         default -> 0;
      };
   }

   public void apply(SwapComponent3.Mode arg) {
      this.refAlt = arg;
      this.count = 0;
   }

   public enum Mode {
      REF,
      REFAlt,
      REFNext,
      REFMain,
      REFSub,
      REFExtra,
      REFCore,
      REFAux;
   }
}
