package kuro.module.mining;

import java.util.List;
import kuro.core.cfg.CfgComponent21;
import kuro.core.cfg.CfgComponent22;
import kuro.core.cfg.CfgComponent6;
import kuro.core.cfg.CfgComponent9;
import kuro.core.ray.RayComponent;
import kuro.core.select.SelectComponent;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent3;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.input.InputComponent;
import kuro.input.InputComponent11;
import kuro.input.InputComponent17;
import kuro.input.InputComponent2;
import kuro.input.InputComponent7;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gui.GuiComponent12;
import kuro.render.gui.GuiComponent18;
import kuro.render.gui.GuiComponent28;
import kuro.render.gui.GuiComponent4;
import kuro.render.gui.GuiComponent9;
import kuro.render.gui.TargetfilterModule;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class AutoTrapModule extends RegistryComponent4 {
   public static final MinecraftClient MC = MinecraftClient.getInstance();
   public static final float AMOUNT = 10.0F;
   public static final float AMOUNTAlt = 5.0F;
   public static final int COUNT = 2;
   public static final double VALUE = 2.0;
   public static final double VALUEAlt = 9.0E-4;
   public static final double VALUENext = 4.0;
   public static final double VALUEMain = 4.0;
   public static final double VALUESub = 0.01;
   public static final int COUNTAlt = 10;
   public final WorldComponent3<AutoTrapModule.Mode> ref = new WorldComponent3<>(
      "Mode", "BLOCK surrounds the target with full blocks. WALLS uses wall blocks", AutoTrapModule.Mode.REF
   );
   public final WorldComponent3<AutoTrapModule.Mode3> refAlt = new WorldComponent3<>("Blocks", "Full blocks used in BLOCK mode", AutoTrapModule.Mode3.REF);
   public final WorldComponent3<AutoTrapModule.Mode2> refNext = new WorldComponent3<>(
      "Trigger", "AUTO places by itself. USE_KEY places when you right click", AutoTrapModule.Mode2.REF
   );
   public final WorldComponent8 refMain = new WorldComponent8("Silent Rotations", "Aim server-side without moving the camera", true);
   public final WorldComponent8 refSub = new WorldComponent8("Only Stationary", "Only trap targets that are standing still or stuck in a cobweb", true);
   public final WorldComponent10 refExtra = new WorldComponent10("Place Delay", "Ticks between block placements", 1.0, 0.0, 4.0, 1.0);
   public LivingEntity livingEntity;
   public List<RayComponent.Entry3> list = List.of();
   public RayComponent.Entry2 refCore;
   public int count;
   public int countAlt;
   public int countNext;
   public int countMain;
   public BlockPos blockPos;
   public boolean flag;
   public int countSub;
   public int countExtra = -1;
   public float amount;
   public float amountAlt;
   public boolean flagAlt;

   public AutoTrapModule() {
      super("AutoTrap", "Automatically surrounds targets with blocks", RegistryMode.REFSub);
      this.refAlt.compute(() -> this.ref.matches(AutoTrapModule.Mode.REF));
      this.apply(this.ref, this.refAlt, this.refNext, this.refMain, this.refSub, this.refExtra);
   }

   @Override
   public void update() {
      this.updateNext();
   }

   @Override
   public void updateAlt() {
      if (this.flagAlt && this.refMain.getBoolean()) {
         InputComponent11.apply(this);
      }

      this.updateSub();
      this.updateNext();
   }

   public void updateNext() {
      this.livingEntity = null;
      this.list = List.of();
      this.refCore = null;
      this.count = 0;
      this.countAlt = 0;
      this.countNext = 0;
      this.countMain = -100;
      this.blockPos = null;
      this.flag = false;
      this.countSub = 0;
      this.countExtra = -1;
      this.flagAlt = false;
   }

   @KuroEvent6
   public void apply(CfgComponent21 arg) {
      if (this.check_36()) {
         this.applyExt(false);
      }
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (arg.checkNext() && this.check_36()) {
         if (MC.player != null && MC.world != null && MC.interactionManager != null) {
            this.countNext++;
            if (this.count > 0) {
               this.count--;
            }

            if (this.countSub > 0 && --this.countSub == 0) {
               this.updateSub();
            }

            if (GuiComponent18.matches(MC)) {
               this.flag = false;
               this.updateExtra();
            } else {
               this.updateMain();
               if (this.livingEntity == null) {
                  this.countAlt = 0;
                  this.flag = false;
                  this.updateExtra();
               } else if (this.list.isEmpty()) {
                  this.flag = false;
                  this.updateExtra();
                  this.countAlt++;
                  if (this.countAlt > 2 + getIntAlt()) {
                     this.applyExt(false);
                  }
               } else {
                  this.countAlt = 0;
                  if (this.refCore == null) {
                     this.flag = false;
                     this.updateExtra();
                  } else {
                     Vec3d vec = this.refCore.refAlt().blockHitResultAlt().getPos();
                     this.apply(vec);
                     this.flag = vec.y > MC.player.getEyePos().y - 0.03;
                     if (this.refNext.matches(AutoTrapModule.Mode2.REF) && this.count <= 0 && this.check()) {
                        this.checkAlt();
                     }
                  }
               }
            }
         }
      }
   }

   @KuroEvent6
   public void apply(CfgComponent22 arg) {
      if (!arg.checkSub() && this.check_36() && !this.refNext.matches(AutoTrapModule.Mode2.REF)) {
         if (MC.player != null && MC.world != null && !GuiComponent18.matches(MC)) {
            if (this.count <= 0 && this.refCore != null && this.check()) {
               if (this.checkAlt()) {
                  arg.check();
               }
            }
         }
      }
   }

   @KuroEvent6
   public void apply(CfgComponent6 arg) {
      if (this.check_36() && this.flag && MC.player != null && MC.player.isOnGround()) {
         PlayerInput playerInput = arg.getPlayerInput();
         if (playerInput != null && !playerInput.jump()) {
            arg.apply(new PlayerInput(playerInput.forward(), playerInput.backward(), playerInput.left(), playerInput.right(), true, playerInput.sneak(), playerInput.sprint()));
         }
      }
   }

   public void updateMain() {
      if (!this.matches(this.livingEntity)) {
         this.livingEntity = this.getLivingEntity();
      }

      if (this.livingEntity == null) {
         this.list = List.of();
         this.refCore = null;
      } else if (!this.matchesAlt(this.livingEntity)) {
         this.list = List.of();
         this.refCore = null;
      } else {
         this.list = RayComponent.computeList(this.livingEntity, this.computeVec3d(this.livingEntity), this.ref.matches(AutoTrapModule.Mode.REF), this::matches);
         this.refCore = this.compute(this.list);
      }
   }

   public RayComponent.Entry2 compute(List<RayComponent.Entry3> list) {
      ClientPlayerEntity player2 = MC.player;
      if (player2 == null) {
         return null;
      }

      Vec3d vec = player2.getEyePos();
      double dVal = MathHelper.square(player2.getBlockInteractionRange());
      RayComponent.Entry2 entry2 = null;

      for (RayComponent.Entry3 entry3 : list) {
         if (!this.matches(entry3.blockPosAlt())) {
            int num = SelectComponent.computeInt(entry3.predicateAlt());
            if (num >= 0) {
               RayComponent.Entry mapEntry = RayComponent.compute(entry3.blockPosAlt(), true, this.ref.matches(AutoTrapModule.Mode.REFAlt));
               boolean flag2 = mapEntry != null;
               if (mapEntry == null) {
                  mapEntry = RayComponent.compute(entry3.blockPosAlt(), false, this.ref.matches(AutoTrapModule.Mode.REFAlt));
               }

               if (mapEntry != null && !(vec.squaredDistanceTo(mapEntry.blockHitResultAlt().getPos()) > dVal)) {
                  RayComponent.Entry2 entry22 = new RayComponent.Entry2(mapEntry, num);
                  if (flag2) {
                     return entry22;
                  }

                  if (entry2 == null) {
                     entry2 = entry22;
                  }
               }
            }
         }
      }

      return entry2;
   }

   public boolean checkAlt() {
      RayComponent.Entry2 entry2 = this.refCore;
      ClientPlayerEntity player2 = MC.player;
      if (entry2 == null || player2 == null || MC.world == null) {
         return false;
      }

      if (!RayComponent.matches(entry2.refAlt().blockPosAlt())) {
         return false;
      }

      int num = entry2.countAlt();
      if (num < 0) {
         return false;
      }

      int num2 = GuiComponent12.getInt();
      if (num2 != num) {
         GuiComponent12.applyAlt(num);
      }

      BlockHitResult blockHitResult = entry2.refAlt().blockHitResultAlt();
      BlockState state = MC.world.getBlockState(blockHitResult.getBlockPos());
      boolean flag2 = InputComponent7.matchesAlt(state) && !player2.isSneaking();
      if (flag2) {
         InputComponent7.apply(true);
      }

      boolean flag3;
      try {
         ActionResult actionResult = GuiComponent4.computeActionResult(blockHitResult, true);
         flag3 = actionResult.isAccepted();
      } finally {
         if (flag2) {
            InputComponent7.apply(false);
         }
      }

      if (num2 != num) {
         this.countExtra = num2;
         this.countSub = 1;
      }

      if (flag3) {
         this.count = this.refExtra.getInt();
         this.blockPos = entry2.refAlt().blockPosAlt();
         this.countMain = this.countNext;
         this.refCore = null;
      }

      return flag3;
   }

   public void apply(Vec3d vec3d) {
      ClientPlayerEntity player2 = MC.player;
      if (player2 != null) {
         float[] fValArr = InputComponent2.compute(player2.getEyePos(), vec3d);
         this.amount = fValArr[0];
         this.amountAlt = fValArr[1];
         this.flagAlt = true;
         if (this.refMain.getBoolean()) {
            InputComponent11.apply(this.amount, this.amountAlt, 10.0F, 10, this);
         } else {
            InputComponent.applyAlt(player2, this.amount, this.amountAlt);
         }
      }
   }

   public void updateExtra() {
      if (this.flagAlt) {
         this.flagAlt = false;
         if (this.refMain.getBoolean()) {
            InputComponent11.apply(this);
         }
      }
   }

   public boolean check() {
      return this.flagAlt && InputComponent17.matches(this.amount, this.amountAlt, 5.0F);
   }

   public boolean matches(BlockPos blockPos) {
      return this.blockPos != null && blockPos.equals(this.blockPos) && this.countNext - this.countMain < 10;
   }

   public void updateSub() {
      if (this.countExtra >= 0 && MC.player != null) {
         GuiComponent12.applyAlt(this.countExtra);
      }

      this.countExtra = -1;
      this.countSub = 0;
   }

   public boolean matches(ItemStack itemStack) {
      if (!RayComponent.matches(itemStack)) {
         return false;
      }

      Block block2 = ((BlockItem)itemStack.getItem()).getBlock();

      return switch ((AutoTrapModule.Mode3)this.refAlt.getEnum()) {
         case REF -> block2 == Blocks.OBSIDIAN;
         case REFAlt -> block2 == Blocks.OBSIDIAN || block2 == Blocks.CRYING_OBSIDIAN;
         case REFNext -> true;
      };
   }

   public LivingEntity getLivingEntity() {
      ClientPlayerEntity player2 = MC.player;
      if (player2 == null) {
         return null;
      }

      TargetfilterModule.Part part = TargetfilterModule.Part.get()
         .computeAlt(this.getDouble())
         .computeNext(false)
         .computeSub(false)
         .compute(GuiComponent28.Mode.aAj)
         .computeAlt(true)
         .computeMain(true)
         .compute(TargetfilterModule.Mode.azR);
      LivingEntity living = null;
      double dVal = Double.MAX_VALUE;

      for (LivingEntity living2 : GuiComponent9.getList()) {
         if (TargetfilterModule.matches(living2, part) && this.matchesAlt(living2)) {
            double dVal2 = player2.squaredDistanceTo(living2);
            if (dVal2 < dVal) {
               dVal = dVal2;
               living = living2;
            }
         }
      }

      return living;
   }

   public boolean matches(LivingEntity livingEntity) {
      return livingEntity != null
         && livingEntity.isAlive()
         && MC.player != null
         && MC.player.squaredDistanceTo(livingEntity) <= MathHelper.square(this.getDouble());
   }

   public boolean matchesAlt(LivingEntity livingEntity) {
      if (!this.refSub.getBoolean()) {
         return true;
      }

      double dVal = livingEntity.getX() - livingEntity.lastX;
      double dVal2 = livingEntity.getZ() - livingEntity.lastZ;
      return dVal * dVal + dVal2 * dVal2 < 9.0E-4 || GuiComponent28.matches(livingEntity);
   }

   public Vec3d computeVec3d(LivingEntity livingEntity) {
      int num = (int)Math.round(8.0 + getIntAlt());
      Vec3d vec = new Vec3d(livingEntity.getX() - livingEntity.lastX, 0.0, livingEntity.getZ() - livingEntity.lastZ).multiply(num);
      return vec.lengthSquared() > 0.01 ? vec : Vec3d.ZERO;
   }

   public double getDouble() {
      ClientPlayerEntity player2 = MC.player;
      return player2 == null ? 0.0 : player2.getBlockInteractionRange() + 2.0;
   }

   public static int getIntAlt() {
      try {
         if (MC.getNetworkHandler() != null && MC.player != null) {
            PlayerListEntry playerListEntry = MC.getNetworkHandler().getPlayerListEntry(MC.player.getUuid());
            if (playerListEntry != null && playerListEntry.getLatency() > 0) {
               return playerListEntry.getLatency() / 50;
            }
         }
      } catch (Throwable err) {
      }

      return 0;
   }

   public enum Mode {
      REF,
      REFAlt;
   }

   public enum Mode2 {
      REF,
      REFAlt;
   }

   public enum Mode3 {
      REF,
      REFAlt,
      REFNext;
   }
}
