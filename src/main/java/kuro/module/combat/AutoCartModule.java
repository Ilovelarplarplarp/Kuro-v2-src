package kuro.module.combat;

import java.util.HashSet;
import java.util.Set;
import kuro.core.cfg.CfgComponent16;
import kuro.core.ref.RefComponent;
import kuro.core.world.WorldComponent;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent12;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.input.InputComponent11;
import kuro.mixin.MinecraftClientAccessor2;
import kuro.module.misc.MiscComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gui.GuiComponent12;
import kuro.render.gui.GuiComponent18;
import kuro.render.gui.GuiComponent24;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ItemEnchantmentsComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.entity.vehicle.AbstractMinecartEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Direction.Type;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public final class AutoCartModule extends RegistryComponent4 {
   public final WorldComponent12 ref = new WorldComponent12("Mode", "Sequence", "Sequence", "Arrow Catch");
   public final WorldComponent12 refAlt = new WorldComponent12("Shooter", "Flame Bow", "Flame Bow", "Crossbow + Fire");
   public final WorldComponent8 refNext = new WorldComponent8("Fresh Arrows Only", "Arrow Catch: only arrows you shot, still in flight", true);
   public final WorldComponent refMain = new WorldComponent("Trigger", "Hold this key to run the sequence", -1);
   public final WorldComponent10 refSub = new WorldComponent10("Range", "Max distance to acquire the target (Auto Aim)", 8.0, 2.0, 16.0, 0.5);
   public final WorldComponent10 refExtra = new WorldComponent10("FOV", "Target cone around your crosshair (Auto Aim)", 90.0, 0.0, 180.0, 1.0);
   public final WorldComponent8 refCore = new WorldComponent8(
      "Auto Aim", "ON: lock a target and place + shoot at it. OFF: place where you look, aim the shot yourself", true
   );
   public final WorldComponent10 refAux = new WorldComponent10("Charge Ticks", "Bow charge for the shot (low = short flat shot)", 2.0, 1.0, 6.0, 1.0);
   public final WorldComponent10 ref_8 = new WorldComponent10("Delay", "Ticks between sequence actions", 1.0, 0.0, 5.0, 1.0);
   public final WorldComponent8 ref_9 = new WorldComponent8("Swap Back", "Restore the previous hotbar slot", true);
   public AutoCartModule.Mode ref_10 = AutoCartModule.Mode.REF;
   public final GuiComponent24 ref_11 = new GuiComponent24();
   public boolean flag = false;
   public boolean flagAlt = false;
   public int count = -1;
   public int countAlt = -1;
   public BlockPos blockPos = null;
   public boolean flagNext = false;
   public final Set<Integer> set = new HashSet<>();
   public int countNext = -1;
   public int countMain = -1;
   public int countSub = -1;
   public BlockPos blockPosAlt = null;
   public BlockPos blockPosNext = null;

   public AutoCartModule() {
      super("AutoCart", "Places and blows up minecarts on enemies", RegistryMode.REF);
      this.apply(this.ref, this.refAlt, this.refNext, this.refMain, this.refSub, this.refExtra, this.refCore, this.refAux, this.ref_8, this.ref_9);
      this.refAlt.compute(() -> this.ref.matches("Sequence"));
      this.refNext.compute(() -> this.ref.matches("Arrow Catch"));
      this.refMain.compute(() -> this.ref.matches("Sequence"));
      this.refSub.compute(() -> this.ref.matches("Sequence"));
      this.refExtra.compute(() -> this.ref.matches("Sequence"));
      this.refAux.compute(() -> this.ref.matches("Sequence") && this.refAlt.matches("Flame Bow"));
   }

   @Override
   public void update() {
      this.update_11();
   }

   @Override
   public void updateAlt() {
      this.updateExtra();
   }

   @KuroEvent6
   public void apply(CfgComponent16 arg) {
      if (arg.get() == CfgComponent16.Mode.REF) {
         if (this.mc.player != null && this.mc.world != null && this.mc.interactionManager != null && !GuiComponent18.matches(this.mc)) {
            boolean flag2 = this.refMain.check();
            if (this.ref_10 == AutoCartModule.Mode.REF && this.ref.matches("Arrow Catch")) {
               this.update_15();
            } else if (this.ref_10 == AutoCartModule.Mode.REF) {
               if (flag2 && !this.flag) {
                  this.update_16();
               }

               this.flag = flag2;
            } else {
               this.flag = flag2;
               this.updateSub();
            }
         } else {
            if (this.ref_10 != AutoCartModule.Mode.REF) {
               this.updateExtra();
            }
         }
      }
   }

   public void update_16() {
      if (this.refCore.getBoolean()) {
         LivingEntity living = this.getLivingEntity();
         if (living == null) {
            this.update_11();
            return;
         }

         this.blockPosAlt = this.computeBlockPos(living);
      } else {
         this.blockPosAlt = this.getBlockPos();
         if (this.blockPosAlt == null) {
            this.update_11();
            return;
         }
      }

      if (this.blockPosAlt == null) {
         this.update_11();
      } else {
         this.blockPosNext = this.blockPosAlt.up();
         boolean flag2 = this.refAlt.matches("Crossbow + Fire");
         this.countNext = flag2 ? this.getIntAlt() : this.getIntNext();
         this.countAlt = flag2 ? this.computeInt(Items.FLINT_AND_STEEL) : -1;
         if (flag2 && this.countAlt == -1) {
            this.update_11();
         } else {
            this.countMain = this.computeInt(Items.RAIL);
            this.countSub = this.computeInt(Items.TNT_MINECART);
            if (this.countNext == -1) {
               this.update_11();
            } else if (this.countMain != -1 && this.countSub != -1) {
               if (!flag2 && this.mc.player.getProjectileType(this.mc.player.getInventory().getStack(this.countNext)).isEmpty()) {
                  this.update_11();
               } else {
                  this.count = GuiComponent12.getInt();
                  MiscComponent.flag = true;
                  this.ref_11.update();
                  this.ref_10 = AutoCartModule.Mode.REFAlt;
               }
            } else {
               this.update_11();
            }
         }
      }
   }

   public void updateSub() {
      switch (this.ref_10) {
         case REFAlt:
            this.updateExt();
            break;
         case REFNext:
            this.updateCore();
            break;
         case REFMain:
            this.update_13();
            break;
         case REFSub:
            this.update_14();
            break;
         case REFExtra:
            this.updateMain();
            break;
         case REFCore:
            this.updateNext();
            break;
         case REFAux:
            this.updateEx();
      }
   }

   public void updateExt() {
      if (this.ref_11.matches(this.ref_8.getDoubleMain().floatValue() * 50.0F)) {
         if (this.mc.world.getBlockState(this.blockPosNext).getBlock() == Blocks.RAIL) {
            this.ref_11.update();
            this.ref_10 = AutoCartModule.Mode.REFNext;
         } else {
            GuiComponent12.applyAlt(this.countMain);
            this.apply(Vec3d.ofCenter(this.blockPosAlt).add(0.0, 0.5, 0.0));
            GuiComponent12.matches(new BlockHitResult(Vec3d.ofCenter(this.blockPosAlt).add(0.0, 0.5, 0.0), Direction.UP, this.blockPosAlt, false));
            this.ref_11.update();
            this.ref_10 = AutoCartModule.Mode.REFNext;
         }
      }
   }

   public void updateCore() {
      if (this.ref_11.matches(this.ref_8.getDoubleMain().floatValue() * 50.0F)) {
         if (this.getAbstractMinecartEntity() != null) {
            this.ref_11.update();
            this.ref_10 = this.get();
         } else {
            GuiComponent12.applyAlt(this.countSub);
            this.apply(Vec3d.ofCenter(this.blockPosNext).add(0.0, 0.3, 0.0));
            GuiComponent12.apply(new BlockHitResult(Vec3d.ofCenter(this.blockPosNext), Direction.UP, this.blockPosNext, false), Hand.MAIN_HAND);
            this.ref_11.update();
            this.ref_10 = this.get();
         }
      }
   }

   public AutoCartModule.Mode get() {
      if (this.flagNext) {
         return AutoCartModule.Mode.REFAux;
      } else {
         return this.refAlt.matches("Crossbow + Fire") ? AutoCartModule.Mode.REFMain : AutoCartModule.Mode.REFSub;
      }
   }

   public void update_13() {
      if (this.ref_11.matches(this.ref_8.getDoubleMain().floatValue() * 50.0F)) {
         if (this.blockPos == null) {
            this.blockPos = this.getBlockPosAlt();
         }

         if (this.blockPos == null) {
            this.updateExtra();
         } else {
            if (!this.mc.world.getBlockState(this.blockPos).isIn(BlockTags.FIRE)) {
               GuiComponent12.applyAlt(this.countAlt);
               BlockPos blockPos2 = this.blockPos.down();
               Vec3d vec = Vec3d.ofCenter(blockPos2).add(0.0, 0.5, 0.0);
               this.apply(vec);
               GuiComponent12.apply(new BlockHitResult(vec, Direction.UP, blockPos2, false), Hand.MAIN_HAND);
            }

            this.ref_11.update();
            this.ref_10 = AutoCartModule.Mode.REFCore;
         }
      }
   }

   public void updateNext() {
      if (this.ref_11.matches(this.ref_8.getDoubleMain().floatValue() * 50.0F)) {
         GuiComponent12.applyAlt(this.countNext);
         float[] fValArr = this.compute(this.blockPos != null ? Vec3d.ofBottomCenter(this.blockPos).add(0.0, 0.3, 0.0) : this.getVec3d());
         this.apply(this.getVec3d());
         GuiComponent12.apply(Hand.MAIN_HAND, fValArr[0], fValArr[1]);
         this.ref_11.update();
         this.ref_10 = AutoCartModule.Mode.REFAux;
      }
   }

   public BlockPos getBlockPosAlt() {
      Vec3d vec = this.mc.player.getEyePos();
      BlockPos blockPos2 = null;
      double dVal = Double.MAX_VALUE;

      for (Direction dir : Type.HORIZONTAL) {
         BlockPos blockPos3 = this.blockPosNext.offset(dir);
         if (this.mc.world.getBlockState(blockPos3).isReplaceable()
            && this.mc.world.getBlockState(blockPos3.down()).isSideSolidFullSquare(this.mc.world, blockPos3.down(), Direction.UP)
            && !this.mc.player.getBoundingBox().intersects(new Box(blockPos3))) {
            double dVal2 = vec.squaredDistanceTo(Vec3d.ofCenter(blockPos3));
            if (dVal2 < dVal) {
               dVal = dVal2;
               blockPos2 = blockPos3;
            }
         }
      }

      return blockPos2;
   }

   public void update_15() {
      int num = this.computeInt(Items.RAIL);
      int num2 = this.computeInt(Items.TNT_MINECART);
      if (num != -1 && num2 != -1) {
         double dVal = this.mc.player.getBlockInteractionRange();

         for (Entity entity2 : this.mc.world.getOtherEntities(null, this.mc.player.getBoundingBox().expand(64.0))) {
            if (entity2 instanceof PersistentProjectileEntity persistentProjectileEntity2
               && persistentProjectileEntity2.isOnFire()
               && persistentProjectileEntity2.isAlive()
               && !(persistentProjectileEntity2.getVelocity().lengthSquared() < 0.01)
               && !this.set.contains(persistentProjectileEntity2.getId())
               && (!this.refNext.getBoolean() || persistentProjectileEntity2.getOwner() == this.mc.player && persistentProjectileEntity2.age <= 20)) {
               BlockHitResult blockHitResult = this.computeBlockHitResult(persistentProjectileEntity2);
               if (blockHitResult != null && blockHitResult.getSide() == Direction.UP) {
                  BlockPos blockPos2 = blockHitResult.getBlockPos();
                  if (this.matches(blockPos2, dVal + 0.5)) {
                     this.set.add(persistentProjectileEntity2.getId());
                     this.blockPosAlt = blockPos2;
                     this.blockPosNext = blockPos2.up();
                     this.countMain = num;
                     this.countSub = num2;
                     this.flagNext = true;
                     this.count = GuiComponent12.getInt();
                     MiscComponent.flag = true;
                     this.ref_11.update();
                     this.ref_10 = AutoCartModule.Mode.REFAlt;
                     this.updateSub();
                     return;
                  }
               }
            }
         }
      }
   }

   public BlockHitResult computeBlockHitResult(PersistentProjectileEntity persistentProjectileEntity) {
      Vec3d vec = persistentProjectileEntity.getEntityPos();
      Vec3d vec2 = persistentProjectileEntity.getVelocity();

      for (int num = 0; num < 40; num++) {
         Vec3d vec3 = vec.add(vec2);
         BlockHitResult blockHitResult = this.mc.world.raycast(new RaycastContext(vec, vec3, ShapeType.COLLIDER, FluidHandling.NONE, persistentProjectileEntity));
         if (blockHitResult.getType() == net.minecraft.util.hit.HitResult.Type.BLOCK) {
            return num >= 1 ? blockHitResult : null;
         }

         vec = vec3;
         vec2 = vec2.multiply(0.99).subtract(0.0, 0.05, 0.0);
      }

      return null;
   }

   public void update_14() {
      if (!this.flagAlt) {
         GuiComponent12.applyAlt(this.countNext);
         this.mc.options.useKey.setPressed(true);
         ((MinecraftClientAccessor2)this.mc).invokeStartUseItem();
         this.flagAlt = true;
         this.ref_11.update();
      } else {
         if (this.ref_11.matches(this.refAux.getDoubleMain().floatValue() * 50.0F)) {
            this.ref_11.update();
            this.ref_10 = AutoCartModule.Mode.REFExtra;
         }
      }
   }

   public void updateMain() {
      if (this.ref_11.matches(this.ref_8.getDoubleMain().floatValue() * 50.0F)) {
         this.apply(this.getVec3d());
         this.mc.interactionManager.stopUsingItem(this.mc.player);
         this.mc.options.useKey.setPressed(false);
         InputComponent11.updateCore();
         this.flagAlt = false;
         this.ref_11.update();
         this.ref_10 = AutoCartModule.Mode.REFAux;
      }
   }

   public void updateEx() {
      if (this.ref_11.matches(this.ref_8.getDoubleMain().floatValue() * 50.0F)) {
         if (this.mc.player.isUsingItem()) {
            this.mc.interactionManager.stopUsingItem(this.mc.player);
         }

         this.mc.options.useKey.setPressed(false);
         if (this.ref_9.getBoolean() && this.count != -1) {
            GuiComponent12.applyAlt(this.count);
         }

         this.update_11();
      }
   }

   public void updateExtra() {
      this.mc.options.useKey.setPressed(false);
      if (this.mc.player != null && this.mc.interactionManager != null && this.mc.player.isUsingItem()) {
         this.mc.interactionManager.stopUsingItem(this.mc.player);
      }

      InputComponent11.updateCore();
      this.flagAlt = false;
      if (this.ref_10 != AutoCartModule.Mode.REF && this.ref_9.getBoolean() && this.count != -1 && this.mc.player != null) {
         GuiComponent12.applyAlt(this.count);
      }

      this.update_11();
   }

   public void update_11() {
      this.ref_10 = AutoCartModule.Mode.REF;
      this.count = -1;
      this.countNext = -1;
      this.countMain = -1;
      this.countSub = -1;
      this.countAlt = -1;
      this.blockPos = null;
      this.flagNext = false;
      this.blockPosAlt = null;
      this.blockPosNext = null;
      this.flagAlt = false;
      InputComponent11.updateCore();
      MiscComponent.flag = false;
   }

   public void apply(Vec3d vec3d) {
      if (this.refCore.getBoolean() && vec3d != null) {
         float[] fValArr = this.compute(vec3d);
         InputComponent11.apply(fValArr[0], fValArr[1], 10.0F, 20);
      }
   }

   public float[] compute(Vec3d vec3d) {
      Vec3d vec = this.mc.player.getEyePos();
      double dVal = vec3d.x - vec.x;
      double dVal2 = vec3d.y - vec.y;
      double dVal3 = vec3d.z - vec.z;
      double dVal4 = Math.sqrt(dVal * dVal + dVal3 * dVal3);
      float fVal = MathHelper.wrapDegrees((float)Math.toDegrees(Math.atan2(dVal3, dVal)) - 90.0F);
      float fVal2 = Math.clamp((float)(-Math.toDegrees(Math.atan2(dVal2, dVal4))), -90.0F, 90.0F);
      return new float[]{fVal, fVal2};
   }

   public LivingEntity getLivingEntity() {
      double dVal = this.refSub.getDoubleMain();
      double dVal2 = this.refExtra.getDoubleMain();
      Vec3d vec = this.mc.player.getEyePos();
      Vec3d vec2 = this.mc.player.getRotationVector();
      PlayerEntity player2 = null;
      double dVal3 = Double.MAX_VALUE;

      for (Entity entity2 : this.mc.world.getOtherEntities(null, this.mc.player.getBoundingBox().expand(dVal))) {
         if (entity2 instanceof PlayerEntity player3
            && player3.isAlive()
            && player3 != this.mc.player
            && player3 != this.mc.getCameraEntity()
            && !player3.isCreative()
            && !player3.isSpectator()
            && !RefComponent.REF.matches(player3.getGameProfile().name())
            && !(this.mc.player.distanceTo(player3) > dVal)
            && this.mc.player.canSee(player3)) {
            Vec3d vec3 = player3.getBoundingBox().getCenter().subtract(vec).normalize();
            double dVal4 = Math.toDegrees(Math.acos(Math.clamp(vec2.dotProduct(vec3), -1.0, 1.0)));
            if ((!(dVal2 > 0.0) || !(dVal4 > dVal2)) && dVal4 < dVal3) {
               dVal3 = dVal4;
               player2 = player3;
            }
         }
      }

      return player2;
   }

   public BlockPos computeBlockPos(LivingEntity livingEntity) {
      BlockPos blockPos2 = livingEntity.getBlockPos();
      double dVal = this.mc.player.getBlockInteractionRange() + 0.5;
      BlockPos[] blockPosArr = new BlockPos[]{
         blockPos2,
         blockPos2.down(),
         blockPos2.north(),
         blockPos2.south(),
         blockPos2.east(),
         blockPos2.west(),
         blockPos2.north().down(),
         blockPos2.south().down(),
         blockPos2.east().down(),
         blockPos2.west().down()
      };
      BlockPos blockPos3 = null;
      double dVal2 = Double.MAX_VALUE;

      for (BlockPos blockPos4 : blockPosArr) {
         if (this.matches(blockPos4, dVal)) {
            double dVal3 = this.mc.player.getEyePos().distanceTo(Vec3d.ofCenter(blockPos4));
            if (dVal3 < dVal2) {
               dVal2 = dVal3;
               blockPos3 = blockPos4;
            }
         }
      }

      return blockPos3;
   }

   public BlockPos getBlockPos() {
      double dVal = this.mc.player.getBlockInteractionRange() + 0.5;
      Vec3d vec = this.mc.player.getEyePos();
      Vec3d vec2 = vec.add(this.mc.player.getRotationVector().multiply(dVal));
      BlockHitResult blockHitResult = this.mc.world.raycast(new RaycastContext(vec, vec2, ShapeType.COLLIDER, FluidHandling.NONE, this.mc.player));
      if (blockHitResult.getType() != net.minecraft.util.hit.HitResult.Type.BLOCK) {
         return null;
      }

      BlockPos blockPos2 = blockHitResult.getSide() == Direction.UP ? blockHitResult.getBlockPos() : blockHitResult.getBlockPos().down();
      return this.matches(blockPos2, dVal) ? blockPos2 : null;
   }

   public boolean matches(BlockPos blockPos, double d) {
      if (blockPos != null && this.mc.world != null) {
         BlockState state = this.mc.world.getBlockState(blockPos);
         if (!state.isAir() && state.isSideSolidFullSquare(this.mc.world, blockPos, Direction.UP)) {
            BlockState state2 = this.mc.world.getBlockState(blockPos.up());
            if (!state2.isAir() && !state2.isReplaceable()) {
               return false;
            } else {
               return this.mc.player.getEyePos().distanceTo(Vec3d.ofCenter(blockPos)) > d ? false : this.matches(blockPos);
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public boolean matches(BlockPos blockPos) {
      Vec3d vec = this.mc.player.getEyePos();
      Vec3d vec2 = Vec3d.ofCenter(blockPos).add(0.0, 0.5, 0.0);
      BlockHitResult blockHitResult = this.mc.world.raycast(new RaycastContext(vec, vec2, ShapeType.COLLIDER, FluidHandling.NONE, this.mc.player));
      return blockHitResult.getType() == net.minecraft.util.hit.HitResult.Type.MISS || blockHitResult.getBlockPos().equals(blockPos);
   }

   public AbstractMinecartEntity getAbstractMinecartEntity() {
      if (this.blockPosNext != null && this.mc.world != null) {
         for (Entity entity2 : this.mc.world.getOtherEntities(null, new Box(this.blockPosNext).expand(1.5, 1.5, 1.5))) {
            if (entity2 instanceof AbstractMinecartEntity abstractMinecartEntity && abstractMinecartEntity.isAlive()) {
               return abstractMinecartEntity;
            }
         }

         return null;
      } else {
         return null;
      }
   }

   public Vec3d getVec3d() {
      AbstractMinecartEntity abstractMinecartEntity = this.getAbstractMinecartEntity();
      return abstractMinecartEntity != null ? abstractMinecartEntity.getEntityPos().add(0.0, 0.3, 0.0) : Vec3d.ofCenter(this.blockPosNext).add(0.0, 0.3, 0.0);
   }

   public int getIntAlt() {
      for (int num = 0; num < 9; num++) {
         ItemStack stack = this.mc.player.getInventory().getStack(num);
         if (stack.isOf(Items.CROSSBOW) && stack.get(DataComponentTypes.CHARGED_PROJECTILES) != null) {
            return num;
         }
      }

      return -1;
   }

   public int getIntNext() {
      for (int num = 0; num < 9; num++) {
         ItemStack stack = this.mc.player.getInventory().getStack(num);
         if (stack.isOf(Items.BOW)) {
            ItemEnchantmentsComponent itemEnchantmentsComponent = stack.getEnchantments();
            if (itemEnchantmentsComponent != null) {
               for (it.unimi.dsi.fastutil.objects.Object2IntMap.Entry mapEntry : itemEnchantmentsComponent.getEnchantmentEntries()) {
                  if (((RegistryEntry)mapEntry.getKey()).getIdAsString().toLowerCase().contains("flame")) {
                     return num;
                  }
               }
            }
         }
      }

      return -1;
   }

   public int computeInt(Item item) {
      for (int num = 0; num < 9; num++) {
         ItemStack stack = this.mc.player.getInventory().getStack(num);
         if (!stack.isEmpty() && stack.isOf(item)) {
            return num;
         }
      }

      return -1;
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
