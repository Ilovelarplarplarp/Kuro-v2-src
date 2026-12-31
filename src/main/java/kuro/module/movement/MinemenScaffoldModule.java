package kuro.module.movement;

import java.util.List;
import kuro.core.cfg.CfgComponent8;
import kuro.core.cfg.CfgComponent9;
import kuro.core.pool.Scaffold;
import kuro.core.select.SelectComponent;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.input.InputComponent;
import kuro.input.InputComponent11;
import kuro.input.InputComponent17;
import kuro.input.InputComponent2;
import kuro.render.gui.GuiComponent12;
import kuro.render.gui.GuiComponent18;
import kuro.render.gui.GuiComponent4;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Direction.Type;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public final class MinemenScaffoldModule extends MovementComponent {
   public static final int COUNT = 6;
   public static final double VALUE = 1.1;
   public final WorldComponent8 ref = new WorldComponent8("Tower", "Go straight up while you hold space, placing a block under you as you rise", true);
   public final WorldComponent10 refAlt = new WorldComponent10("Tower Speed", "Upward blocks per tick while towering", 0.42, 0.2, 1.0, 0.02);
   public final WorldComponent8 refNext = new WorldComponent8(
      "Keep Y", "Keep building at the height you last stood at, so hopping does not stair-step the bridge", true
   );
   public final WorldComponent10 refMain = new WorldComponent10("Lookahead", "Ticks of your current motion to build ahead of you", 2.0, 0.0, 6.0, 1.0);
   public final WorldComponent8 refSub = new WorldComponent8("Silent Rotations", "Aim server-side without moving the camera", true);
   public final WorldComponent10 refExtra = new WorldComponent10("Rotation Speed", "Turn speed of the silent rotation", 60.0, 10.0, 180.0, 5.0);
   public final WorldComponent10 refCore = new WorldComponent10(
      "Aim Tolerance", "Degrees the sent rotation may be off before a block is placed", 10.0, 1.0, 45.0, 1.0
   );
   public final WorldComponent8 refAux = new WorldComponent8(
      "Raytrace Check", "Place with the ray of the rotation the server last saw, and wait when it misses", true
   );
   public final WorldComponent8 ref_8 = new WorldComponent8("Swing", "Swing your arm on every placement", true);
   public int count = Integer.MIN_VALUE;
   public float amount;
   public float amountAlt;
   public boolean flag;
   public boolean flagAlt;
   public int countAlt = -1;
   public int countNext;

   public MinemenScaffoldModule() {
      super("Minemen Scaffold", "Bridge and tower with blocks, works with Minemen Disabler");
      this.refAlt.compute(this.ref::getBoolean);
      this.refExtra.compute(this.refSub::getBoolean);
      this.apply(this.ref, this.refAlt, this.refNext, this.refMain, this.refSub, this.refExtra, this.refCore, this.refAux, this.ref_8);
   }

   public void updateMain() {
      this.count = Integer.MIN_VALUE;
      this.flag = false;
      this.flagAlt = false;
      this.countAlt = -1;
      this.countNext = 0;
   }

   public void updateExtra() {
      this.updateNext();
      this.flagAlt = false;
      this.updateCore();
   }

   @KuroEvent6
   public void applyAlt(CfgComponent9 arg) {
      if (arg.checkNext()) {
         ClientPlayerEntity player2 = this.mc.player;
         if (player2 != null && this.mc.world != null && this.mc.interactionManager != null) {
            if (!GuiComponent18.matches(this.mc) && !player2.isSpectator() && !player2.hasVehicle()) {
               int num = SelectComponent.computeInt(MinemenScaffoldModule::matches);
               this.flagAlt = this.ref.getBoolean() && num >= 0 && player2.input.playerInput.jump();
               if (num < 0) {
                  this.updateSub();
               } else {
                  int num2 = computeBlockPos(player2).getY();
                  if (this.count == Integer.MIN_VALUE || player2.isOnGround()) {
                     this.count = num2;
                  }

                  int num3 = !this.flagAlt && this.refNext.getBoolean() ? Math.min(this.count, num2) : num2;
                  GuiComponent4.Entry2 entry2 = this.compute(player2, num3);
                  if (entry2 == null) {
                     this.updateSub();
                  } else {
                     this.apply(player2, entry2.axIAlt().getPos());
                     if (this.flag && InputComponent17.matches(this.amount, this.amountAlt, this.refCore.getDoubleMain().floatValue())) {
                        BlockHitResult blockHitResult2 = this.refAux.getBoolean() ? this.computeBlockHitResult(player2) : entry2.axIAlt();
                        if (blockHitResult2 != null) {
                           this.apply(num, blockHitResult2);
                        }
                     }
                  }
               }
            } else {
               this.flagAlt = false;
               this.updateNext();
            }
         }
      }
   }

   @KuroEvent6
   public void apply(CfgComponent8 arg) {
      ClientPlayerEntity player2 = this.mc.player;
      if (this.flagAlt && player2 != null && this.mc.world != null) {
         boolean flag2 = !this.mc.world.isSpaceEmpty(player2, player2.getBoundingBox().offset(0.0, -1.1, 0.0));
         if (flag2) {
            Vec3d vec = player2.getVelocity();
            player2.setVelocity(vec.x, this.refAlt.getDoubleMain(), vec.z);
         }
      }
   }

   public static boolean matches(ItemStack itemStack) {
      return itemStack.getItem() instanceof BlockItem blockItem && Scaffold.matches(blockItem.getBlock());
   }

   public static BlockPos computeBlockPos(ClientPlayerEntity clientPlayerEntity) {
      return BlockPos.ofFloored(clientPlayerEntity.getX(), clientPlayerEntity.getY() - 1.0, clientPlayerEntity.getZ());
   }

   public boolean matches(BlockPos blockPos) {
      return this.mc.world.getBlockState(blockPos).isReplaceable();
   }

   public GuiComponent4.Entry2 compute(ClientPlayerEntity clientPlayerEntity, int i) {
      Vec3d vec = clientPlayerEntity.getVelocity();
      double dVal = this.refMain.getDoubleMain();
      BlockPos blockPos2 = BlockPos.ofFloored(clientPlayerEntity.getX(), i, clientPlayerEntity.getZ());
      BlockPos blockPos3 = BlockPos.ofFloored(clientPlayerEntity.getX() + vec.x * dVal, i, clientPlayerEntity.getZ() + vec.z * dVal);

      for (BlockPos blockPos4 : blockPos2.equals(blockPos3) ? List.of(blockPos2) : List.of(blockPos2, blockPos3)) {
         if (this.matches(blockPos4)) {
            GuiComponent4.Entry2 entry2 = this.compute(clientPlayerEntity, blockPos4);
            if (entry2 != null) {
               return entry2;
            }
         }
      }

      return null;
   }

   public GuiComponent4.Entry2 compute(ClientPlayerEntity clientPlayerEntity, BlockPos blockPos) {
      GuiComponent4.Entry2 entry2 = GuiComponent4.computeAlt(blockPos, false);
      if (entry2 != null && matches(clientPlayerEntity, entry2)) {
         return entry2;
      }

      GuiComponent4.Entry2 entry22 = null;
      double dVal = Double.MAX_VALUE;

      for (Direction dir : Type.HORIZONTAL) {
         BlockPos blockPos2 = blockPos.offset(dir);
         if (this.matches(blockPos2)) {
            GuiComponent4.Entry2 entry23 = GuiComponent4.computeAlt(blockPos2, false);
            if (entry23 != null && matches(clientPlayerEntity, entry23)) {
               double dVal2 = clientPlayerEntity.squaredDistanceTo(Vec3d.ofCenter(blockPos2));
               if (dVal2 < dVal) {
                  dVal = dVal2;
                  entry22 = entry23;
               }
            }
         }
      }

      return entry22;
   }

   public static boolean matches(ClientPlayerEntity clientPlayerEntity, GuiComponent4.Entry2 arg) {
      return clientPlayerEntity.getEyePos().squaredDistanceTo(arg.axIAlt().getPos()) <= MathHelper.square(clientPlayerEntity.getBlockInteractionRange());
   }

   public void apply(ClientPlayerEntity clientPlayerEntity, Vec3d vec3d) {
      float[] fValArr = InputComponent2.compute(clientPlayerEntity.getEyePos(), vec3d);
      this.amount = fValArr[0];
      this.amountAlt = Math.clamp(fValArr[1], -90.0F, 90.0F);
      this.flag = true;
      if (this.refSub.getBoolean()) {
         InputComponent11.apply(this.amount, this.amountAlt, this.refExtra.getDoubleMain().floatValue(), 10, this);
      } else {
         InputComponent.applyAlt(clientPlayerEntity, this.amount, this.amountAlt);
      }
   }

   public BlockHitResult computeBlockHitResult(ClientPlayerEntity clientPlayerEntity) {
      Vec3d vec = clientPlayerEntity.getEyePos();
      Vec3d vec2 = Vec3d.fromPolar(InputComponent17.getFloat(), InputComponent17.getFloatAlt());
      Vec3d vec3 = vec.add(vec2.multiply(clientPlayerEntity.getBlockInteractionRange()));
      BlockHitResult blockHitResult2 = this.mc.world.raycast(new RaycastContext(vec, vec3, ShapeType.OUTLINE, FluidHandling.NONE, clientPlayerEntity));
      if (blockHitResult2.getType() != net.minecraft.util.hit.HitResult.Type.BLOCK) {
         return null;
      }

      BlockPos blockPos2 = blockHitResult2.getBlockPos().offset(blockHitResult2.getSide());
      return blockPos2.getY() < MathHelper.floor(clientPlayerEntity.getY()) && this.matches(blockPos2) ? blockHitResult2 : null;
   }

   public void apply(int i, BlockHitResult blockHitResult) {
      int num = GuiComponent12.getInt();
      if (num != i) {
         if (this.countAlt < 0) {
            this.countAlt = num;
         }

         GuiComponent12.applyAlt(i);
      }

      GuiComponent4.computeActionResult(blockHitResult, this.ref_8.getBoolean());
      this.countNext = 0;
   }

   public void updateSub() {
      this.updateNext();
      if (++this.countNext >= 6) {
         this.updateCore();
      }
   }

   public void updateNext() {
      if (this.flag) {
         this.flag = false;
         if (this.refSub.getBoolean()) {
            InputComponent11.apply(this);
         }
      }
   }

   public void updateCore() {
      if (this.countAlt >= 0 && this.mc.player != null) {
         GuiComponent12.applyAlt(this.countAlt);
      }

      this.countAlt = -1;
   }
}
