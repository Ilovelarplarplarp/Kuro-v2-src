package kuro.module.combat;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kuro.core.cfg.CfgComponent11;
import kuro.core.cfg.CfgComponent16;
import kuro.core.cfg.CfgComponent2;
import kuro.core.cfg.CfgComponent22;
import kuro.core.ref.RefComponent;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent3;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.input.InputComponent11;
import kuro.module.misc.TeamsModule;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gl.GlComponent2;
import kuro.render.gl.GlComponent5;
import kuro.render.gl.GlComponent8;
import kuro.render.gui.GuiComponent12;
import kuro.render.gui.GuiComponent18;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.fluid.Fluids;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.BlockUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkDeltaUpdateS2CPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public class AutoDrainModule extends RegistryComponent4 {
   public final WorldComponent10 ref = new WorldComponent10(
      "Range", "Pickup reach in blocks (bucket raycast = 4.5 survival / 5.0 creative)", 4.5, 1.0, 5.0, 0.1
   );
   public final WorldComponent10 refAlt = new WorldComponent10("FOV", "Targeting field of view limit in degrees (360 = anywhere)", 360.0, 5.0, 360.0, 5.0);
   public final WorldComponent10 refNext = new WorldComponent10(
      "Aim Speed", "Rotation speed (same engine as KillAura; 10 = instant snap)", 10.0, 0.1, 10.0, 0.1
   );
   public final WorldComponent8 refMain = new WorldComponent8("Thru Wall", "Pick up water without line of sight (range-only check)", false);
   public final WorldComponent8 refSub = new WorldComponent8("Enemy Only", "Only target water placed near an enemy player (ignores natural/world water)", true);
   public final WorldComponent8 refExtra = new WorldComponent8("Auto Switch", "Switch to an empty bucket in the hotbar", true);
   public final WorldComponent8 refCore = new WorldComponent8("Swap Back", "Restore the previous slot after picking up", true);
   public final WorldComponent8 refAux = new WorldComponent8("Ignore Own", "Ignore water placed by yourself", true);
   public final WorldComponent10 ref_8 = new WorldComponent10("Cooldown", "Delay between pickups in ms", 300.0, 0.0, 2000.0, 25.0);
   public final WorldComponent8 ref_9 = new WorldComponent8("Render Target", "Draw a marker on the water being drained", true);
   public final WorldComponent8 ref_10 = new WorldComponent8(
      "Fallback Place", "If no bucket, place a block on the water source (web on enemies inside it)", true
   );
   public final WorldComponent8 ref_11 = new WorldComponent8("Web on Enemies", "Use cobweb instead of a block when an enemy is inside the water", true);
   public final WorldComponent3<AutoDrainModule.Mode> ref_12 = new WorldComponent3<>(
      "Fallback Block", "Block used to fill the water when no enemy is inside it", AutoDrainModule.Mode.REF
   );
   public static final MinecraftClient MC = MinecraftClient.getInstance();
   public static final long LONGVAL = 3000L;
   public static final long LONGVALAlt = 1000L;
   public final Map<BlockPos, Long> map = new HashMap<>();
   public final Map<BlockPos, Long> mapAlt = new HashMap<>();
   public long longVal = 0L;
   public long longValAlt = 0L;
   public long longValNext = 0L;
   public int count = -1;
   public boolean flag = false;
   public BlockPos blockPos = null;
   public int countAlt = 0;

   public AutoDrainModule() {
      super("AutoDrain", "Quickly uses potions to drain hunger or health", RegistryMode.REF);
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
         this.ref_11,
         this.ref_12
      );
   }

   @Override
   public void update() {
      this.map.clear();
      this.mapAlt.clear();
      this.longVal = 0L;
      this.longValAlt = 0L;
      this.longValNext = 0L;
      this.count = -1;
      this.flag = false;
      this.blockPos = null;
   }

   @Override
   public void updateAlt() {
      if (this.count != -1 && MC.player != null) {
         GuiComponent12.applyAlt(this.count);
      }

      this.count = -1;
      this.flag = false;
      this.longValNext = 0L;
      this.blockPos = null;
      InputComponent11.updateCore();
   }

   @KuroEvent6
   public void apply(CfgComponent22 arg) {
      if (this.check_36() && this.refAux.getBoolean() && MC.player != null) {
         ItemStack stack = MC.player.getMainHandStack();
         if (stack.isOf(Items.WATER_BUCKET)) {
            this.longVal = System.currentTimeMillis() + 1000L;
         }
      }
   }

   @KuroEvent6
   public void apply(CfgComponent2 arg) {
      if (this.check_36() && arg.checkAlt() && MC.world != null && MC.player != null) {
         Packet packet2 = arg.getPacket();
         if (packet2 instanceof BlockUpdateS2CPacket blockUpdateS2CPacket) {
            this.apply(blockUpdateS2CPacket.getPos(), blockUpdateS2CPacket.getState());
         } else if (packet2 instanceof ChunkDeltaUpdateS2CPacket chunkDeltaUpdateS2CPacket) {
            chunkDeltaUpdateS2CPacket.visitUpdates(this::apply);
         }
      }
   }

   public void apply(BlockPos blockPos, BlockState blockState) {
      if (MC.world != null && MC.player != null) {
         if (blockState.getFluidState().isEqualAndStill(Fluids.WATER)) {
            if (!MC.world.getFluidState(blockPos).isEqualAndStill(Fluids.WATER)) {
               long longVal2 = System.currentTimeMillis();
               if (!this.map.containsKey(blockPos) && !this.mapAlt.containsKey(blockPos)) {
                  if (this.refAux.getBoolean() && longVal2 < this.longVal) {
                     this.mapAlt.put(blockPos, longVal2);
                  } else {
                     double dVal = this.ref.getDoubleMain() + 5.0;
                     if (!(MC.player.squaredDistanceTo(Vec3d.ofCenter(blockPos)) > dVal * dVal)) {
                        if (!this.refSub.getBoolean() || this.matchesNext(blockPos)) {
                           this.map.put(blockPos, longVal2);
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public boolean matchesNext(BlockPos blockPos) {
      if (MC.world != null && MC.player != null) {
         Vec3d vec = Vec3d.ofCenter(blockPos);
         TeamsModule teamsModule = RegistryComponent.REF.compute(TeamsModule.class);

         for (PlayerEntity player2 : MC.world.getPlayers()) {
            if (player2 != MC.player
               && player2.isAlive()
               && !player2.isSpectator()
               && !RefComponent.REF.matches(player2.getGameProfile().name())
               && (teamsModule == null || !teamsModule.matches(player2))
               && !AntiBotModule.matchesMain(player2)
               && player2.squaredDistanceTo(vec) <= 42.25) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   @KuroEvent6
   public void apply(CfgComponent16 arg) {
      if (this.check_36() && arg.get() == CfgComponent16.Mode.REF) {
         ClientPlayerEntity player2 = MC.player;
         if (player2 != null && MC.world != null && !GuiComponent18.matches(MC)) {
            long longVal2 = System.currentTimeMillis();
            if (this.longValNext != 0L && this.count != -1) {
               if (longVal2 >= this.longValNext) {
                  GuiComponent12.applyAlt(this.count);
                  this.count = -1;
                  this.flag = false;
                  this.longValNext = 0L;
               }
            } else {
               this.map.entrySet().removeIf(entry -> {
                  BlockPos elem = entry.getKey();
                  return !MC.world.getFluidState(elem).isEqualAndStill(Fluids.WATER) ? true : longVal2 - entry.getValue() > 3000L;
               });
               BlockPos blockPos2 = this.computeBlockPos(longVal2);
               if (blockPos2 == null) {
                  this.blockPos = null;
                  this.countAlt = 0;
               } else {
                  AutoDrainModule.Entry mapEntry = this.compute(blockPos2);
                  if (mapEntry == null) {
                     this.blockPos = null;
                     this.countAlt = 0;
                  } else if (longVal2 >= this.longValAlt) {
                     if (!blockPos2.equals(this.blockPos)) {
                        this.blockPos = blockPos2;
                        this.countAlt = 0;
                     }

                     this.countAlt++;
                     float[] fValArr = this.compute(mapEntry.vec3d);
                     float[] fValArr2 = this.compute(player2.getYaw(), player2.getPitch(), fValArr[0], fValArr[1]);
                     InputComponent11.apply(fValArr2[0], fValArr2[1], this.refNext.getDoubleMain().floatValue());
                     player2.setBodyYaw(fValArr2[0]);
                     if (this.countAlt >= 2) {
                        if (this.matches(mapEntry.blockHitResult.getBlockPos(), mapEntry.fluidHandling)) {
                           Item item2 = mapEntry.item;
                           boolean flag2 = mapEntry.flag;
                           BlockHitResult blockHitResult2 = mapEntry.blockHitResult;
                           this.flag = false;
                           int num = GuiComponent12.getInt();
                           Hand hand;
                           if (this.refExtra.getBoolean()) {
                              int num2 = this.computeInt(item2);
                              if (num2 != -1) {
                                 hand = Hand.MAIN_HAND;
                                 if (num2 != num) {
                                    GuiComponent12.applyAlt(num2);
                                    this.flag = true;
                                 }

                                 this.count = num;
                              } else {
                                 if (!player2.getOffHandStack().isOf(item2)) {
                                    return;
                                 }

                                 hand = Hand.OFF_HAND;
                                 this.count = num;
                              }
                           } else {
                              hand = this.computeHand(item2);
                              if (hand == null) {
                                 return;
                              }

                              this.count = num;
                           }

                           if (flag2) {
                              GuiComponent12.apply(hand, InputComponent11.getFloatAux(), InputComponent11.getFloatSub());
                              GlComponent5.apply(player2, hand);
                           } else if (MC.interactionManager != null && MC.interactionManager.interactBlock(player2, hand, blockHitResult2).isAccepted()) {
                              GlComponent5.apply(player2, hand);
                           }

                           this.map.remove(blockPos2);
                           this.blockPos = null;
                           this.countAlt = 0;
                           if (this.refCore.getBoolean() && this.flag && this.count != -1) {
                              this.longValNext = System.currentTimeMillis() + 150L;
                           } else {
                              this.count = -1;
                           }

                           this.longValAlt = System.currentTimeMillis() + this.ref_8.getDoubleMain().longValue();
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public BlockPos computeBlockPos(long l) {
      if (MC.player != null && MC.world != null) {
         BlockPos blockPos2 = null;
         double dVal = Double.MAX_VALUE;

         for (Map.Entry mapEntry : this.map.entrySet()) {
            BlockPos blockPos3 = (BlockPos)mapEntry.getKey();
            long longVal2 = l - (Long)mapEntry.getValue();
            if (longVal2 <= 3000L && MC.world.getFluidState(blockPos3).isEqualAndStill(Fluids.WATER)) {
               Vec3d vec = Vec3d.ofCenter(blockPos3);
               double dVal2 = MC.player.squaredDistanceTo(vec);
               double dVal3 = this.ref.getDoubleMain() * this.ref.getDoubleMain();
               if (!(dVal2 > dVal3)) {
                  if (this.refAlt.getDoubleMain() < 360.0) {
                     float[] fValArr = this.compute(vec);
                     float fVal = Math.abs(InputComponent11.computeFloat(fValArr[0], MC.player.getYaw()));
                     float fVal2 = Math.abs(fValArr[1] - MC.player.getPitch());
                     if (Math.hypot(fVal, fVal2) > this.refAlt.getDoubleMain() / 2.0) {
                        continue;
                     }
                  }

                  if ((this.refMain.getBoolean() || this.matches(blockPos3)) && dVal2 < dVal) {
                     dVal = dVal2;
                     blockPos2 = blockPos3;
                  }
               }
            }
         }

         return blockPos2;
      } else {
         return null;
      }
   }

   public boolean matches(BlockPos blockPos) {
      if (MC.player != null && MC.world != null) {
         Vec3d vec = MC.player.getEyePos();
         BlockHitResult blockHitResult2 = MC.world.raycast(new RaycastContext(vec, Vec3d.ofCenter(blockPos), ShapeType.OUTLINE, FluidHandling.SOURCE_ONLY, MC.player));
         return blockHitResult2 != null && blockHitResult2.getType() == Type.BLOCK && blockHitResult2.getBlockPos().equals(blockPos);
      } else {
         return false;
      }
   }

   public AutoDrainModule.Entry compute(BlockPos blockPos) {
      if (MC.world != null && MC.player != null) {
         if (this.computeInt(Items.BUCKET) == -1 && this.computeHand(Items.BUCKET) == null) {
            if (this.ref_10.getBoolean()) {
               boolean flag2 = this.matchesAlt(blockPos);
               Item item2;
               if (!flag2 || !this.ref_11.getBoolean() || this.computeInt(Items.COBWEB) == -1 && this.computeHand(Items.COBWEB) == null) {
                  item2 = this.ref_12.getEnum().getItem();
                  if (this.computeInt(item2) == -1 && this.computeHand(item2) == null) {
                     item2 = null;
                  }
               } else {
                  item2 = Items.COBWEB;
               }

               if (item2 != null) {
                  BlockHitResult blockHitResult2 = this.computeBlockHitResult(blockPos);
                  if (blockHitResult2 != null) {
                     return new AutoDrainModule.Entry(item2, false, blockHitResult2, FluidHandling.NONE, blockHitResult2.getPos());
                  }
               }
            }

            return null;
         } else {
            return new AutoDrainModule.Entry(
               Items.BUCKET,
               true,
               new BlockHitResult(Vec3d.ofCenter(blockPos), Direction.UP, blockPos, false),
               FluidHandling.SOURCE_ONLY,
               Vec3d.ofCenter(blockPos)
            );
         }
      } else {
         return null;
      }
   }

   public boolean matches(BlockPos blockPos, FluidHandling fluidHandling) {
      if (MC.player != null && MC.world != null) {
         Vec3d vec = MC.player.getEyePos();
         Vec3d vec2 = this.computeVec3d(InputComponent11.getFloatAux(), InputComponent11.getFloatSub());
         Vec3d vec3 = vec.add(vec2.multiply(this.ref.getDoubleMain() + 1.0));
         BlockHitResult blockHitResult2 = MC.world.raycast(new RaycastContext(vec, vec3, ShapeType.OUTLINE, fluidHandling, MC.player));
         return blockHitResult2 != null && blockHitResult2.getType() == Type.BLOCK && blockHitResult2.getBlockPos().equals(blockPos);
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

   public int computeInt(Item item) {
      if (MC.player == null) {
         return -1;
      }

      for (int num = 0; num < 9; num++) {
         if (MC.player.getInventory().getStack(num).isOf(item)) {
            return num;
         }
      }

      return -1;
   }

   public Hand computeHand(Item item) {
      if (MC.player == null) {
         return null;
      } else if (MC.player.getMainHandStack().isOf(item)) {
         return Hand.MAIN_HAND;
      } else {
         return MC.player.getOffHandStack().isOf(item) ? Hand.OFF_HAND : null;
      }
   }

   public boolean matchesAlt(BlockPos blockPos) {
      if (MC.world != null && MC.player != null) {
         Box box = new Box(blockPos).expand(0.25);
         Iterator iter = MC.world
            .getOtherEntities(MC.player, box, entity -> entity instanceof PlayerEntity && entity.isAlive() && entity != MC.player)
            .iterator();
         if (iter.hasNext()) {
            Entity entity2 = (Entity)iter.next();
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public BlockHitResult computeBlockHitResult(BlockPos blockPos) {
      if (MC.world != null && MC.player != null) {
         Vec3d vec = MC.player.getEyePos();

         for (Direction dir : Direction.values()) {
            BlockPos blockPos2 = blockPos.offset(dir);
            BlockState state = MC.world.getBlockState(blockPos2);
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
      Vec3d vec = MC.player.getEyePos();
      double dVal = vec3d.x - vec.x;
      double dVal2 = vec3d.y - vec.y;
      double dVal3 = vec3d.z - vec.z;
      double dVal4 = Math.sqrt(dVal * dVal + dVal3 * dVal3);
      float fVal = (float)(Math.atan2(dVal3, dVal) * 180.0 / Math.PI) - 90.0F;
      float fVal2 = (float)(-(Math.atan2(dVal2, dVal4) * 180.0 / Math.PI));
      return new float[]{fVal, fVal2};
   }

   public float[] compute(float f, float g, float h, float i) {
      float fVal = ((Double)MC.options.getMouseSensitivity().getValue()).floatValue() * 0.6F + 0.2F;
      float fVal2 = fVal * fVal * fVal * 1.2F;
      float fVal3 = f + Math.round((h - f) / fVal2) * fVal2;
      float fVal4 = g + Math.round((i - g) / fVal2) * fVal2;
      fVal4 = Math.max(-90.0F, Math.min(90.0F, fVal4));
      return new float[]{fVal3, fVal4};
   }

   @KuroEvent6
   public void apply(CfgComponent11 arg) {
      if (this.check_36() && this.ref_9.getBoolean() && this.blockPos != null) {
         if (MC.world != null && MC.world.getFluidState(this.blockPos).isEqualAndStill(Fluids.WATER)) {
            Vec3d vec = GlComponent2.computeCamera(MC.gameRenderer).getCameraPos();
            net.minecraft.client.util.math.MatrixStack.Entry mapEntry = new net.minecraft.client.util.math.MatrixStack.Entry();
            RenderLayer renderLayer = RenderLayers.debugQuads();
            BufferBuilder bufferBuilder = GlComponent8.computeBufferBuilder(new BufferAllocator(256), renderLayer);
            double dVal = this.blockPos.getX() - vec.x;
            double dVal2 = this.blockPos.getY() - vec.y;
            double dVal3 = this.blockPos.getZ() - vec.z;
            double dVal4 = dVal + 1.0;
            double dVal5 = dVal2 + 1.0;
            double dVal6 = dVal3 + 1.0;
            float fVal = 0.0F;
            float fVal2 = 1.0F;
            float fVal3 = 1.0F;
            float fVal4 = 0.35F;
            long longVal2 = System.currentTimeMillis() % 1000L;
            float fVal5 = 0.5F + 0.5F * (float)Math.sin(longVal2 / 1000.0 * Math.PI * 2.0);
            this.apply(mapEntry, bufferBuilder, dVal, dVal2, dVal6, dVal4, dVal2, dVal6, dVal4, dVal5, dVal6, dVal, dVal5, dVal6, fVal, fVal2, fVal3, fVal4 * fVal5);
            this.apply(mapEntry, bufferBuilder, dVal, dVal2, dVal3, dVal, dVal2, dVal6, dVal, dVal5, dVal6, dVal, dVal5, dVal3, fVal, fVal2, fVal3, fVal4 * fVal5);
            this.apply(mapEntry, bufferBuilder, dVal4, dVal2, dVal3, dVal, dVal2, dVal3, dVal, dVal5, dVal3, dVal4, dVal5, dVal3, fVal, fVal2, fVal3, fVal4 * fVal5);
            this.apply(mapEntry, bufferBuilder, dVal4, dVal2, dVal6, dVal4, dVal2, dVal3, dVal4, dVal5, dVal3, dVal4, dVal5, dVal6, fVal, fVal2, fVal3, fVal4 * fVal5);
            this.apply(mapEntry, bufferBuilder, dVal, dVal2, dVal3, dVal4, dVal2, dVal3, dVal4, dVal2, dVal6, dVal, dVal2, dVal6, fVal, fVal2, fVal3, fVal4 * fVal5);
            this.apply(mapEntry, bufferBuilder, dVal, dVal5, dVal3, dVal4, dVal5, dVal3, dVal4, dVal5, dVal6, dVal, dVal5, dVal6, fVal, fVal2, fVal3, fVal4 * fVal5);

            try {
               bufferBuilder.endNullable();
            } catch (Throwable err) {
            }
         }
      }
   }

   public void apply(
      net.minecraft.client.util.math.MatrixStack.Entry entry,
      VertexConsumer vertexConsumer,
      double d,
      double e,
      double f,
      double g,
      double h,
      double i,
      double j,
      double k,
      double l,
      double m,
      double n,
      double o,
      float p,
      float q,
      float r,
      float s
   ) {
      vertexConsumer.vertex(entry, (float)d, (float)e, (float)f).color(p, q, r, s);
      vertexConsumer.vertex(entry, (float)g, (float)h, (float)i).color(p, q, r, s);
      vertexConsumer.vertex(entry, (float)j, (float)k, (float)l).color(p, q, r, s);
      vertexConsumer.vertex(entry, (float)m, (float)n, (float)o).color(p, q, r, s);
   }

   public record Entry(Item item, boolean flag, BlockHitResult blockHitResult, FluidHandling fluidHandling, Vec3d vec3d) {

      public Item itemAlt() {
         return this.item;
      }

      public boolean flagAlt() {
         return this.flag;
      }

      public BlockHitResult blockHitResultAlt() {
         return this.blockHitResult;
      }

      public FluidHandling fluidHandlingAlt() {
         return this.fluidHandling;
      }

      public Vec3d vec3dAlt() {
         return this.vec3d;
      }
   }

   public enum Mode {
      REF(Items.OAK_PLANKS),
      REFAlt(Items.COBBLESTONE),
      REFNext(Items.OBSIDIAN),
      REFMain(Items.GLASS);

      public final Item item;

      Mode(Item item) {
         this.item = item;
      }

      public Item getItem() {
         return this.item;
      }
   }
}
