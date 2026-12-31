package kuro.module.combat;

import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import kuro.core.cfg.CfgComponent2;
import kuro.core.cfg.CfgComponent9;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gl.GlComponent5;
import kuro.render.gl.GlComponent6;
import kuro.render.gui.GuiComponent12;
import kuro.render.gui.GuiComponent18;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.Full;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.LookAndOnGround;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos.Mutable;

public final class MaceKillerModule extends RegistryComponent4 {
   public final WorldComponent10 ref = new WorldComponent10(
      "Fall Height",
      "Simulates a fall from this distance. Values above 22 (with 4 spam packets) only work on Paper/Spigot — Paper allows 10 blocks per spam packet",
      22.0,
      1.0,
      169.0,
      1.0
   );
   public final WorldComponent10 refAlt = new WorldComponent10(
      "Spam Packets", "4 required for the max vanilla teleport of 22 blocks; Paper allows 10 blocks of distance per packet", 4.0, 1.0, 17.0, 1.0
   );
   public final WorldComponent8 refNext = new WorldComponent8("Swing Arm", "Send the swing animation with the attack", true);
   public final WorldComponent8 refMain = new WorldComponent8(
      "Disable When Blocked", "Does not send movement packets if the attack was blocked — prevents death on failed hits", true
   );
   public final WorldComponent8 refSub = new WorldComponent8(
      "Bypass Totems", "Chained multi-attacks with rising fall height (Paper only). Example: 49 fall, 8 spam, 3 attacks, 9 height increase", false
   );
   public final WorldComponent10 refExtra = new WorldComponent10("Attacks", "Number of chained attacks per swing", 3.0, 1.0, 3.0, 1.0);
   public final WorldComponent10 refCore = new WorldComponent10(
      "Height Increase",
      "Blocks added to the fall height per follow-up attack. Each hit must deal more damage than the last to beat invulnerability frames",
      9.0,
      1.0,
      100.0,
      1.0
   );
   public final WorldComponent8 refAux = new WorldComponent8(
      "Use Offset", "Teleport to a tiny offset safe spot after the combo to prevent fall damage even on packet hiccups", true
   );
   public final WorldComponent10 ref_8 = new WorldComponent10("Horizontal Offset", "Horizontal offset applied after teleports", 0.05, 0.0, 0.99, 0.01);
   public final WorldComponent10 ref_9 = new WorldComponent10(
      "Y Offset", "Vertical offset applied after teleports (some is needed to prevent death)", 0.01, 0.0, 0.99, 0.01
   );
   public final WorldComponent8 ref_10 = new WorldComponent8("Auto Switch", "Equip a mace from the hotbar before the fake-fall attack", true);
   public final WorldComponent8 ref_11 = new WorldComponent8("Switch Back", "Restore the previous hotbar slot one tick after the smash", true);
   public Vec3d vec3d;
   public boolean flag = false;
   public int count = -1;
   public int countAlt = 0;
   public final Mutable mutable = new Mutable();
   public final Map<Vec3d, Boolean> map = new MaceKillerModule.Part(256, 0.75F, true);

   public MaceKillerModule() {
      super("MaceKiller", "Makes every mace hit do massive smash damage", RegistryMode.REF);
      this.refExtra.compute(() -> this.refSub.getBoolean());
      this.refCore.compute(() -> this.refSub.getBoolean());
      this.ref_8.compute(() -> this.refAux.getBoolean());
      this.ref_9.compute(() -> this.refAux.getBoolean());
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
         this.ref_11
      );
   }

   @Override
   public void update() {
      this.flag = false;
      this.vec3d = null;
      this.count = -1;
      this.countAlt = 0;
   }

   @Override
   public void updateAlt() {
      if (this.count != -1 && this.mc.player != null) {
         GuiComponent12.applyAlt(this.count);
      }

      this.flag = false;
      this.vec3d = null;
      this.count = -1;
      this.countAlt = 0;
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (arg.checkAlt()) {
         if (this.mc.player != null) {
            if (this.countAlt > 0) {
               this.countAlt--;
               if (this.countAlt == 0 && this.count != -1) {
                  GuiComponent12.applyAlt(this.count);
                  this.count = -1;
               }
            }
         }
      }
   }

   @KuroEvent6
   public void apply(CfgComponent2 arg) {
      if (!this.flag) {
         if (this.mc.player != null && this.mc.world != null && !GuiComponent18.matches(this.mc)) {
            if (!this.mc.player.hasVehicle() && !this.mc.player.isSpectator()) {
               if (arg.checkNext() && arg.getPacket() instanceof PlayerInteractEntityC2SPacket playerInteractEntityC2SPacket) {
                  if (GlComponent6.matches(playerInteractEntityC2SPacket)) {
                     if (this.mc.world.getEntityById(GlComponent6.computeInt(playerInteractEntityC2SPacket)) instanceof LivingEntity living) {
                        if (!this.refMain.getBoolean() || !living.isBlocking() && !living.isInvulnerable() && !living.isInCreativeMode()) {
                           if (living.isAlive()) {
                              AutoMaceModule autoMaceModule = RegistryComponent.REF.compute(AutoMaceModule.class);
                              if (autoMaceModule == null || !autoMaceModule.check_36() || !AutoMaceModule.check() && !autoMaceModule.checkAlt()) {
                                 MaceSwapModule maceSwapModule = RegistryComponent.REF.compute(MaceSwapModule.class);
                                 if (maceSwapModule == null || !maceSwapModule.check_36() || !maceSwapModule.checkSub()) {
                                    if (!this.check()) {
                                       if (!this.ref_10.getBoolean()) {
                                          return;
                                       }

                                       int num = this.getIntAlt();
                                       if (num == -1) {
                                          return;
                                       }

                                       if (this.ref_11.getBoolean()) {
                                          this.count = GuiComponent12.getInt();
                                       }

                                       GuiComponent12.applyAlt(num);
                                    }

                                    int num2 = this.ref.getDoubleMain().intValue();
                                    arg.check();
                                    this.vec3d = this.mc.player.getEntityPos();
                                    int num3 = num2;
                                    int num4 = this.refExtra.getDoubleMain().intValue();
                                    if (!this.refSub.getBoolean()) {
                                       num4 = 1;
                                    }

                                    for (int num5 = 0; num5 < this.refAlt.getDoubleMain().intValue(); num5++) {
                                       GuiComponent12.apply(
                                          new LookAndOnGround(this.mc.player.getYaw(), this.mc.player.getPitch(), false, this.mc.player.horizontalCollision)
                                       );
                                    }

                                    try {
                                       for (int num6 = 0; num6 < num4; num6++) {
                                          int num7 = num6 == 0 ? num2 : num3;
                                          Vec3d vec = new Vec3d(this.mc.player.getX(), this.mc.player.getY() + num7, this.mc.player.getZ());
                                          this.apply(vec);
                                          this.apply(this.vec3d);
                                          this.mc.player.setPosition(this.vec3d);
                                          this.flag = true;
                                          if (this.refNext.getBoolean()) {
                                             GuiComponent12.apply(Hand.MAIN_HAND);
                                             GlComponent5.apply(this.mc.player, Hand.MAIN_HAND);
                                          }

                                          GuiComponent12.apply(PlayerInteractEntityC2SPacket.attack(living, this.mc.player.isSneaking()));
                                          num3 += this.refCore.getDoubleMain().intValue();
                                       }

                                       this.map.clear();
                                       if (this.refAux.getBoolean()) {
                                          Vec3d vec2 = this.computeVec3d(this.vec3d);
                                          this.apply(vec2);
                                          this.mc.player.setPosition(vec2);
                                       }
                                    } finally {
                                       this.flag = false;
                                       if (this.ref_11.getBoolean() && this.count != -1) {
                                          this.countAlt = 1;
                                       } else {
                                          this.count = -1;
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
      }
   }

   public void apply(Vec3d vec3d) {
      if (this.mc.getNetworkHandler() != null) {
         GuiComponent12.apply(new Full(vec3d, this.mc.player.getYaw(), this.mc.player.getPitch(), false, this.mc.player.horizontalCollision));
      }
   }

   public Vec3d computeVec3d(Vec3d vec3d) {
      double dVal = this.ref_8.getDoubleMain();
      double dVal2 = this.ref_9.getDoubleMain();
      Vec3d[] vecArr = new Vec3d[]{
         vec3d.add(dVal, dVal2, 0.0),
         vec3d.add(-dVal, dVal2, 0.0),
         vec3d.add(0.0, dVal2, dVal),
         vec3d.add(0.0, dVal2, -dVal),
         vec3d.add(dVal, dVal2, dVal),
         vec3d.add(-dVal, dVal2, -dVal),
         vec3d.add(-dVal, dVal2, dVal),
         vec3d.add(dVal, dVal2, -dVal)
      };
      Collections.shuffle(Arrays.asList(vecArr));

      for (Vec3d vec : vecArr) {
         if (!this.matches(vec)) {
            return vec;
         }
      }

      Vec3d vec2 = vec3d.add(0.0, dVal2, 0.0);
      return !this.matches(vec2) ? vec2 : vec3d;
   }

   public boolean matches(Vec3d vec3d) {
      if (this.mc.world == null) {
         return true;
      }

      BlockPos blockPos = BlockPos.ofFloored(vec3d);
      int num = blockPos.getX() >> 4;
      int num2 = blockPos.getZ() >> 4;
      if (this.mc.world.getChunkManager().getWorldChunk(num, num2) == null) {
         return true;
      }

      if (this.map.containsKey(vec3d)) {
         return this.map.get(vec3d);
      }

      ClientPlayerEntity player2 = this.mc.player;
      Vec3d vec = vec3d.subtract(player2.getEntityPos());
      Box box = player2.getBoundingBox().offset(vec);
      this.mutable.set(blockPos);

      for (int num3 = -1; num3 <= 1; num3++) {
         this.mutable.setX(blockPos.getX() + num3);

         for (int num4 = -1; num4 <= 1; num4++) {
            this.mutable.setY(blockPos.getY() + num4);

            for (int num5 = -1; num5 <= 1; num5++) {
               this.mutable.setZ(blockPos.getZ() + num5);
               BlockState state = this.mc.world.getBlockState(this.mutable);
               if (state.isOf(Blocks.LAVA)
                  || state.isOf(Blocks.FIRE)
                  || state.isOf(Blocks.SOUL_FIRE)
                  || state.isOf(Blocks.MAGMA_BLOCK)
                  || state.isOf(Blocks.CAMPFIRE)
                  || state.isOf(Blocks.SWEET_BERRY_BUSH)
                  || state.isOf(Blocks.POWDER_SNOW)) {
                  this.map.put(vec3d, true);
                  return true;
               }
            }
         }
      }

      for (Entity entity2 : this.mc.world.getOtherEntities(player2, box)) {
         if (entity2.isCollidable(player2)) {
            this.map.put(vec3d, true);
            return true;
         }
      }

      boolean flag2 = this.mc.world.getBlockCollisions(player2, box).iterator().hasNext();
      this.map.put(vec3d, flag2);
      return flag2;
   }

   public boolean check() {
      ItemStack stack = this.mc.player.getMainHandStack();
      return !stack.isEmpty() && stack.isOf(Items.MACE);
   }

   public int getIntAlt() {
      for (int num = 0; num < 9; num++) {
         ItemStack stack = this.mc.player.getInventory().getStack(num);
         if (!stack.isEmpty() && stack.isOf(Items.MACE)) {
            return num;
         }
      }

      return -1;
   }

   public class Part extends LinkedHashMap<Vec3d, Boolean> {
      public kuro.module.combat.MaceKillerModule ref;

      public Part(int i, float f, boolean bl) {
         super(i, f, bl);
      }

      @Override
      public boolean removeEldestEntry(java.util.Map.Entry<Vec3d, Boolean> entry) {
         return this.size() > 256;
      }
   }
}
