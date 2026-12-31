package kuro.module.mining;

import kuro.core.cfg.CfgComponent9;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gui.GuiComponent18;
import kuro.render.gui.GuiComponent3;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.InputUtil.Key;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

public class SafeWalkModule extends RegistryComponent4 {
   public final WorldComponent8 ref = new WorldComponent8("Blocks Only", "Only crouch when holding placeable blocks in hand", true);
   public final WorldComponent8 refAlt = new WorldComponent8("Backwards Only", "Only crouch when walking backwards (bridging)", false);
   public final WorldComponent8 refNext = new WorldComponent8("Pitch Check", "Only crouch when looking downward towards bridging angles", false);
   public final WorldComponent10 refMain = new WorldComponent10("Min Pitch", "Minimum pitch required when Pitch Check is enabled", 45.0, 0.0, 90.0, 5.0);
   public final WorldComponent10 refSub = new WorldComponent10("Edge Distance", "Distance ahead to check for edge (blocks)", 0.2, 0.05, 0.5, 0.05);
   public static final MinecraftClient MC = MinecraftClient.getInstance();
   public boolean flag = false;

   public SafeWalkModule() {
      super("SafeWalk", "Prevents you from falling off the edge of blocks", RegistryMode.REFSub);
      this.refMain.compute(this.refNext::getBoolean);
      this.apply(this.ref, this.refAlt, this.refNext, this.refMain, this.refSub);
   }

   @Override
   public void updateAlt() {
      if (this.flag) {
         if (!this.check() && MC.options != null) {
            MC.options.sneakKey.setPressed(false);
         }

         this.flag = false;
      }
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (arg.get() == CfgComponent9.Mode.REF) {
         if (!this.check_36() || MC.player == null || MC.world == null || GuiComponent18.matches(MC)) {
            this.updateNext();
         } else if (!MC.player.isOnGround()) {
            this.updateNext();
         } else if (this.ref.getBoolean() && !this.checkNext()) {
            this.updateNext();
         } else if (this.refAlt.getBoolean() && !this.checkAlt()) {
            this.updateNext();
         } else if (this.refNext.getBoolean() && MC.player.getPitch() < this.refMain.getDoubleMain().floatValue()) {
            this.updateNext();
         } else {
            if (this.checkMain()) {
               MC.options.sneakKey.setPressed(true);
               this.flag = true;
            } else {
               this.updateNext();
            }
         }
      }
   }

   public void updateNext() {
      if (this.flag) {
         if (!this.check() && MC.options != null) {
            MC.options.sneakKey.setPressed(false);
         }

         this.flag = false;
      }
   }

   public boolean checkNext() {
      if (MC.player == null) {
         return false;
      }

      ItemStack stack = MC.player.getMainHandStack();
      ItemStack stack2 = MC.player.getOffHandStack();
      return stack != null && stack.getItem() instanceof BlockItem || stack2 != null && stack2.getItem() instanceof BlockItem;
   }

   public boolean checkAlt() {
      if (MC.player == null || MC.player.input == null) {
         return false;
      } else {
         return MC.player.input.playerInput != null && MC.player.input.playerInput.backward()
            ? true
            : MC.player.input.getMovementInput() != null && MC.player.input.getMovementInput().y < 0.0F;
      }
   }

   public boolean checkMain() {
      if (MC.player != null && MC.world != null) {
         double dVal = this.refSub.getDoubleMain();
         Vec3d vec = MC.player.getVelocity();
         double dVal2 = vec.x != 0.0 ? Math.signum(vec.x) * dVal : 0.0;
         double dVal3 = vec.z != 0.0 ? Math.signum(vec.z) * dVal : 0.0;
         double dVal4 = MC.player.getY() - 0.5;
         BlockPos blockPos2 = BlockPos.ofFloored(MC.player.getX(), dVal4, MC.player.getZ());
         BlockPos blockPos3 = BlockPos.ofFloored(MC.player.getX() + dVal2, dVal4, MC.player.getZ() + dVal3);
         return this.matches(blockPos2) || this.matches(blockPos3);
      } else {
         return false;
      }
   }

   public boolean matches(BlockPos blockPos) {
      if (MC.world == null) {
         return true;
      }

      BlockState state = MC.world.getBlockState(blockPos);
      return state.isAir() || state.isReplaceable() || state.getCollisionShape(MC.world, blockPos).isEmpty();
   }

   public boolean check() {
      if (MC.options == null) {
         return false;
      }

      Key key = GuiComponent3.computeKey(MC.options.sneakKey);
      return key != null && GuiComponent3.matchesAlt(key.getCode());
   }
}
