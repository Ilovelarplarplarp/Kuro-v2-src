package kuro.module.combat;

import kuro.core.cfg.CfgComponent15;
import kuro.core.cfg.CfgComponent16;
import kuro.core.ref.RefComponent;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.input.InputComponent11;
import kuro.module.misc.TeamsModule;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gl.GlComponent5;
import kuro.render.gui.GuiComponent12;
import kuro.render.gui.GuiComponent18;
import net.minecraft.block.BlockState;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public class StunWebModule extends RegistryComponent4 {
   public final WorldComponent10 ref = new WorldComponent10("Range", "Max distance to the placement face", 4.5, 1.0, 5.0, 0.1);
   public final WorldComponent10 refAlt = new WorldComponent10(
      "Aim Speed", "Rotation speed (same engine as AutoDrain; 10 = instant snap)", 10.0, 0.1, 10.0, 0.1
   );
   public final WorldComponent10 refNext = new WorldComponent10("Stun Window", "Time after a shield stun to attempt the web (ms)", 1500.0, 100.0, 5000.0, 50.0);
   public final WorldComponent8 refMain = new WorldComponent8("Swap Back", "Restore the previous slot after placing", true);
   public PlayerEntity playerEntity = null;
   public long longVal = 0L;
   public BlockPos blockPos = null;
   public int count = 0;
   public int countAlt = -1;
   public boolean flag = false;
   public long longValAlt = 0L;
   public int countNext = -1;
   public int countMain = 0;

   public StunWebModule() {
      super("StunWeb", "Places cobwebs at enemy feet after disabling their shield", RegistryMode.REF);
      this.apply(this.ref, this.refAlt, this.refNext, this.refMain);
   }

   public boolean check() {
      return this.playerEntity != null;
   }

   @Override
   public void update() {
      this.playerEntity = null;
      this.longVal = 0L;
      this.blockPos = null;
      this.count = 0;
      this.countAlt = -1;
      this.flag = false;
      this.longValAlt = 0L;
      this.countNext = -1;
      this.countMain = 0;
   }

   @Override
   public void updateAlt() {
      if (this.countAlt != -1 && this.mc.player != null) {
         GuiComponent12.applyAlt(this.countAlt);
      } else if (this.countNext != -1 && this.mc.player != null) {
         GuiComponent12.applyAlt(this.countNext);
      }

      this.countAlt = -1;
      this.flag = false;
      this.longValAlt = 0L;
      this.playerEntity = null;
      this.blockPos = null;
      this.count = 0;
      this.countNext = -1;
      this.countMain = 0;
      InputComponent11.updateCore();
   }

   @KuroEvent6
   public void apply(CfgComponent15 arg) {
      if (this.check_36() && this.mc.player != null && this.mc.world != null) {
         if (this.playerEntity == null) {
            if (arg.getLivingEntity() instanceof PlayerEntity player2 && player2 != this.mc.player && player2.isAlive()) {
               if (!player2.isCreative() && !player2.isSpectator()) {
                  if (!RefComponent.REF.matches(player2.getGameProfile().name())) {
                     TeamsModule teamsModule = RegistryComponent.REF.compute(TeamsModule.class);
                     if (teamsModule == null || !teamsModule.matches(player2)) {
                        if (this.mc.player.getMainHandStack().isIn(ItemTags.AXES)) {
                           if (this.matches(player2)) {
                              if (this.getIntAlt() != -1 || this.mc.player.getOffHandStack().isOf(Items.COBWEB)) {
                                 this.playerEntity = player2;
                                 this.longVal = System.currentTimeMillis() + this.refNext.getDoubleMain().longValue();
                                 this.blockPos = null;
                                 this.count = 0;
                                 AutoShieldBreakerModule autoShieldBreakerModule = RegistryComponent.REF.compute(AutoShieldBreakerModule.class);
                                 this.countNext = autoShieldBreakerModule != null && autoShieldBreakerModule.getIntAlt() != -1 ? autoShieldBreakerModule.getIntAlt() : -1;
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

   public boolean matches(PlayerEntity playerEntity) {
      if (playerEntity == null || !playerEntity.isAlive()) {
         return false;
      }

      if (!playerEntity.isBlocking()) {
         return false;
      }

      Vec3d vec = this.mc.player.getEyePos();
      Vec3d vec2 = playerEntity.getEyePos();
      Vec3d vec3 = new Vec3d(vec.x - vec2.x, 0.0, vec.z - vec2.z);
      if (vec3.lengthSquared() < 1.0E-6) {
         return true;
      }

      vec3 = vec3.normalize();

      Vec3d vec4;
      try {
         vec4 = playerEntity.getRotationVector(0.0F, playerEntity.getHeadYaw());
      } catch (Throwable err) {
         vec4 = new Vec3d(-Math.sin(Math.toRadians(playerEntity.getHeadYaw())), 0.0, Math.cos(Math.toRadians(playerEntity.getHeadYaw())));
      }

      Vec3d vec5 = new Vec3d(vec4.x, 0.0, vec4.z);
      return vec5.lengthSquared() < 1.0E-6 ? true : vec5.normalize().dotProduct(vec3) >= 0.0;
   }

   @KuroEvent6
   public void apply(CfgComponent16 arg) {
      if (this.check_36() && arg.get() == CfgComponent16.Mode.REF) {
         ClientPlayerEntity player2 = this.mc.player;
         if (player2 != null && this.mc.world != null && !GuiComponent18.matches(this.mc)) {
            long longVal2 = System.currentTimeMillis();
            if (this.longValAlt != 0L && this.countAlt != -1) {
               if (longVal2 >= this.longValAlt) {
                  GuiComponent12.applyAlt(this.countAlt);
                  this.countAlt = -1;
                  this.flag = false;
                  this.longValAlt = 0L;
               }
            } else if (this.playerEntity != null) {
               if (longVal2 <= this.longVal && this.playerEntity.isAlive() && !this.playerEntity.isRemoved()) {
                  AutoShieldBreakerModule autoShieldBreakerModule = RegistryComponent.REF.compute(AutoShieldBreakerModule.class);
                  boolean flag2 = this.countNext != -1;
                  if (autoShieldBreakerModule != null && autoShieldBreakerModule.check()) {
                     this.countMain = 0;
                  } else {
                     if (flag2) {
                        this.countMain++;
                        if (this.countMain < 2) {
                           return;
                        }
                     }

                     if (this.getIntAlt() == -1 && !player2.getOffHandStack().isOf(Items.COBWEB)) {
                        this.updateNext();
                     } else {
                        BlockPos blockPos2 = this.playerEntity.getBlockPos();
                        BlockState state = this.mc.world.getBlockState(blockPos2);
                        if (!state.isAir() && !state.isReplaceable()) {
                           this.updateNext();
                        } else {
                           BlockHitResult blockHitResult = this.computeBlockHitResult(blockPos2);
                           if (blockHitResult == null) {
                              this.blockPos = null;
                              this.count = 0;
                           } else {
                              if (!blockPos2.equals(this.blockPos)) {
                                 this.blockPos = blockPos2;
                                 this.count = 0;
                              }

                              this.count++;
                              float[] fValArr = this.compute(blockHitResult.getPos());
                              float[] fValArr2 = this.compute(player2.getYaw(), player2.getPitch(), fValArr[0], fValArr[1]);
                              InputComponent11.apply(fValArr2[0], fValArr2[1], this.refAlt.getDoubleMain().floatValue());
                              player2.setBodyYaw(fValArr2[0]);
                              if (this.count >= 2) {
                                 if (this.matches(blockHitResult.getBlockPos(), FluidHandling.NONE)) {
                                    this.flag = false;
                                    int num = GuiComponent12.getInt();
                                    int num2 = this.getIntAlt();
                                    Hand hand;
                                    if (num2 != -1) {
                                       hand = Hand.MAIN_HAND;
                                       if (num2 != num) {
                                          GuiComponent12.applyAlt(num2);
                                          this.flag = true;
                                       }

                                       this.countAlt = num;
                                    } else {
                                       if (!player2.getOffHandStack().isOf(Items.COBWEB)) {
                                          this.updateNext();
                                          return;
                                       }

                                       hand = Hand.OFF_HAND;
                                       this.countAlt = num;
                                    }

                                    if (this.countNext != -1) {
                                       this.countAlt = this.countNext;
                                    }

                                    if (this.mc.interactionManager != null && this.mc.interactionManager.interactBlock(player2, hand, blockHitResult).isAccepted()) {
                                       GlComponent5.apply(player2, hand);
                                    }

                                    this.updateNext();
                                    if (this.refMain.getBoolean() && this.flag && this.countAlt != -1) {
                                       this.longValAlt = System.currentTimeMillis() + 50L;
                                    } else {
                                       this.countAlt = -1;
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               } else {
                  this.updateNext();
               }
            }
         }
      }
   }

   public void updateNext() {
      if (this.countNext != -1 && this.countAlt == -1 && this.mc.player != null) {
         GuiComponent12.applyAlt(this.countNext);
      }

      this.playerEntity = null;
      this.longVal = 0L;
      this.blockPos = null;
      this.count = 0;
      this.countNext = -1;
      this.countMain = 0;
   }

   public int getIntAlt() {
      if (this.mc.player == null) {
         return -1;
      }

      for (int num = 0; num < 9; num++) {
         if (this.mc.player.getInventory().getStack(num).isOf(Items.COBWEB)) {
            return num;
         }
      }

      return -1;
   }

   public BlockHitResult computeBlockHitResult(BlockPos blockPos) {
      if (this.mc.world != null && this.mc.player != null) {
         Vec3d vec = this.mc.player.getEyePos();

         for (Direction dir : Direction.values()) {
            BlockPos blockPos2 = blockPos.offset(dir);
            BlockState state = this.mc.world.getBlockState(blockPos2);
            if (!state.isAir() && !state.isReplaceable()) {
               Direction dir2 = dir.getOpposite();
               Vec3d vec2 = Vec3d.ofCenter(blockPos2).add(dir2.getOffsetX() * 0.5, dir2.getOffsetY() * 0.5, dir2.getOffsetZ() * 0.5);
               if (!(vec.subtract(vec2).dotProduct(new Vec3d(dir2.getOffsetX(), dir2.getOffsetY(), dir2.getOffsetZ())) <= 0.0)
                  && !(vec.squaredDistanceTo(vec2) > this.ref.getDoubleMain() * this.ref.getDoubleMain())) {
                  return new BlockHitResult(vec2, dir2, blockPos2, false);
               }
            }
         }

         return null;
      } else {
         return null;
      }
   }

   public float[] compute(Vec3d vec3d) {
      Vec3d vec = this.mc.player.getEyePos();
      double dVal = vec3d.x - vec.x;
      double dVal2 = vec3d.y - vec.y;
      double dVal3 = vec3d.z - vec.z;
      double dVal4 = Math.sqrt(dVal * dVal + dVal3 * dVal3);
      float fVal = (float)(Math.atan2(dVal3, dVal) * 180.0 / Math.PI) - 90.0F;
      float fVal2 = (float)(-(Math.atan2(dVal2, dVal4) * 180.0 / Math.PI));
      return new float[]{fVal, fVal2};
   }

   public float[] compute(float f, float g, float h, float i) {
      float fVal = ((Double)this.mc.options.getMouseSensitivity().getValue()).floatValue() * 0.6F + 0.2F;
      float fVal2 = fVal * fVal * fVal * 1.2F;
      float fVal3 = f + Math.round((h - f) / fVal2) * fVal2;
      float fVal4 = g + Math.round((i - g) / fVal2) * fVal2;
      fVal4 = Math.max(-90.0F, Math.min(90.0F, fVal4));
      return new float[]{fVal3, fVal4};
   }

   public boolean matches(BlockPos blockPos, FluidHandling fluidHandling) {
      if (this.mc.player != null && this.mc.world != null) {
         Vec3d vec = this.mc.player.getEyePos();
         Vec3d vec2 = this.computeVec3d(InputComponent11.getFloatAux(), InputComponent11.getFloatSub());
         Vec3d vec3 = vec.add(vec2.multiply(this.ref.getDoubleMain() + 1.0));
         BlockHitResult blockHitResult = this.mc.world.raycast(new RaycastContext(vec, vec3, ShapeType.OUTLINE, fluidHandling, this.mc.player));
         return blockHitResult != null && blockHitResult.getType() == Type.BLOCK && blockHitResult.getBlockPos().equals(blockPos);
      } else {
         return false;
      }
   }

   public Vec3d computeVec3d(float f, float g) {
      double dVal = Math.toRadians(f);
      double dVal2 = Math.toRadians(g);
      double dVal3 = Math.cos(dVal2);
      return new Vec3d(-Math.sin(dVal) * dVal3, -Math.sin(dVal2), Math.cos(dVal) * dVal3);
   }
}
