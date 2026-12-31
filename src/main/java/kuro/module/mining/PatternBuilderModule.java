package kuro.module.mining;

import java.util.ArrayList;
import java.util.List;
import kuro.core.cfg.CfgComponent16;
import kuro.core.cfg.CfgComponent21;
import kuro.core.select.SelectComponent;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.input.InputComponent11;
import kuro.input.InputComponent17;
import kuro.input.InputComponent2;
import kuro.module.combat.SafeAnchorModule;
import kuro.module.combat.swap.SwapComponent2;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gui.GuiComponent12;
import kuro.render.gui.GuiComponent18;
import kuro.render.gui.GuiComponent4;
import net.minecraft.item.BlockItem;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;

public class PatternBuilderModule extends RegistryComponent4 {
   public static final String[] TEXTARRAY = new String[]{"*** *", "  * *", "*****", "* *", "* ***"};
   public static final int COUNT = 5;
   public static final int COUNTAlt = 5;
   public static final int COUNTNext = 2;
   public static final int COUNTMain = 2;
   public static final float AMOUNT = 5.0F;
   public final WorldComponent10 ref = new WorldComponent10("Place Delay", "Ticks to wait between block placements", 1.0, 0.0, 10.0, 1.0);
   public final WorldComponent8 refAlt = new WorldComponent8("Swap Back", "Restore your previous hotbar slot when finished", true);
   public final List<BlockPos> list = new ArrayList<>();
   public boolean flag;
   public boolean flagAlt;
   public int count;
   public int countAlt = -1;
   public BlockPos blockPos;
   public boolean flagNext;

   public PatternBuilderModule() {
      super("PatternBuilder", "Builds a flat pattern out of any hotbar block where you are looking", RegistryMode.REFSub);
      this.apply(this.ref, this.refAlt);
   }

   @Override
   public void update() {
      this.updateNext();
   }

   @Override
   public void updateAlt() {
      this.updateNext();
   }

   @KuroEvent6
   public void apply(CfgComponent21 arg) {
      this.updateNext();
      this.flagAlt = true;
   }

   @KuroEvent6
   public void apply(CfgComponent16 arg) {
      if (arg.get() == CfgComponent16.Mode.REF) {
         if (this.mc.player != null && this.mc.world != null && this.mc.interactionManager != null) {
            if (!GuiComponent18.matches(this.mc)) {
               if (!this.flagAlt) {
                  if (this.flag || this.checkAlt()) {
                     if (this.count > 0) {
                        this.count--;
                     } else {
                        if (this.blockPos == null) {
                           this.blockPos = this.getBlockPos();
                           if (this.blockPos == null) {
                              if (this.check()) {
                                 this.updateMain();
                              }

                              return;
                           }

                           this.flagNext = false;
                        }

                        if (!SwapComponent2.matchesNext(this.blockPos)) {
                           this.blockPos = null;
                           this.flagNext = false;
                        } else {
                           BlockHitResult blockHitResult2 = SwapComponent2.computeBlockHitResult(this.blockPos, null);
                           if (blockHitResult2 != null && !this.matches(blockHitResult2)) {
                              float[] fValArr = InputComponent2.compute(this.mc.player.getEyePos(), blockHitResult2.getPos());
                              InputComponent11.apply(fValArr[0], fValArr[1], 20.0F, 20);
                              if (!this.flagNext) {
                                 this.flagNext = true;
                              } else if (InputComponent17.matches(fValArr[0], fValArr[1], 5.0F)) {
                                 this.apply(blockHitResult2);
                                 this.blockPos = null;
                                 this.flagNext = false;
                                 this.count = this.ref.getInt();
                              }
                           } else {
                              this.blockPos = null;
                              this.flagNext = false;
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public boolean checkAlt() {
      if (this.getIntAlt() == -1) {
         return false;
      }

      BlockHitResult blockHitResult2 = SwapComponent2.computeBlockHitResult(this.mc.player.getBlockInteractionRange());
      if (blockHitResult2 == null) {
         return false;
      }

      BlockPos blockPos2 = SwapComponent2.matchesNext(blockHitResult2.getBlockPos()) ? blockHitResult2.getBlockPos() : blockHitResult2.getBlockPos().offset(blockHitResult2.getSide());
      this.list.clear();

      for (int num = 0; num < 5; num++) {
         String str = TEXTARRAY[num];

         for (int num2 = 0; num2 < 5; num2++) {
            if (num2 < str.length() && str.charAt(num2) == '*') {
               this.list.add(blockPos2.add(num2 - 2, 0, num - 2));
            }
         }
      }

      this.flag = true;
      this.count = 0;
      this.countAlt = GuiComponent12.getInt();
      return true;
   }

   public BlockPos getBlockPos() {
      BlockPos blockPos2 = null;
      double dVal = Double.MAX_VALUE;

      for (BlockPos blockPos3 : this.list) {
         if (SwapComponent2.matchesNext(blockPos3) && !GuiComponent4.matchesEx(blockPos3)) {
            BlockHitResult blockHitResult2 = SwapComponent2.computeBlockHitResult(blockPos3, null);
            if (blockHitResult2 != null && !this.matches(blockHitResult2)) {
               double dVal2 = this.mc.player.getEyePos().squaredDistanceTo(blockHitResult2.getPos());
               if (dVal2 < dVal) {
                  dVal = dVal2;
                  blockPos2 = blockPos3;
               }
            }
         }
      }

      return blockPos2;
   }

   public boolean check() {
      for (BlockPos blockPos2 : this.list) {
         if (SwapComponent2.matchesNext(blockPos2)) {
            return false;
         }
      }

      return true;
   }

   public boolean matches(BlockHitResult blockHitResult) {
      return this.mc.player.getEyePos().distanceTo(blockHitResult.getPos()) > this.mc.player.getBlockInteractionRange();
   }

   public void apply(BlockHitResult blockHitResult) {
      int num = this.getIntAlt();
      if (num == -1) {
         this.updateMain();
      } else {
         GuiComponent12.applyAlt(num);
         SwapComponent2.apply(blockHitResult, Hand.MAIN_HAND, SafeAnchorModule.Mode.REF);
      }
   }

   public int getIntAlt() {
      return SelectComponent.computeInt(itemStack -> itemStack.getItem() instanceof BlockItem);
   }

   public void updateMain() {
      this.flag = false;
      this.flagAlt = true;
      this.blockPos = null;
      this.flagNext = false;
      InputComponent11.updateCore();
      this.updateSub();
      this.applyExt(false);
   }

   public void updateNext() {
      this.flag = false;
      this.flagAlt = false;
      this.count = 0;
      this.blockPos = null;
      this.flagNext = false;
      this.list.clear();
      InputComponent11.updateCore();
      this.updateSub();
   }

   public void updateSub() {
      if (this.refAlt.getBoolean() && this.countAlt >= 0 && this.mc.player != null) {
         GuiComponent12.applyAlt(this.countAlt);
      }

      this.countAlt = -1;
   }
}
