package kuro.module.world;

import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import kuro.core.cfg.CfgComponent11;
import kuro.core.cfg.CfgComponent19;
import kuro.core.cfg.CfgComponent2;
import kuro.core.cfg.CfgComponent21;
import kuro.core.cfg.CfgComponent9;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.module.render.RenderComponent15;
import kuro.module.render.RenderComponent5;
import kuro.module.render.RenderComponent9;
import kuro.render.gl.GlComponent2;
import kuro.render.gui.GuiComponent27;
import kuro.ui.notify.NotifyComponent;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.NoteBlock;
import net.minecraft.block.PistonBlock;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.BlockEventS2CPacket;
import net.minecraft.network.packet.s2c.play.BundleS2CPacket;
import net.minecraft.network.packet.s2c.play.PlaySoundS2CPacket;
import net.minecraft.registry.Registries;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;

public class SoundDetectorNotifierModule extends RegistryComponent4 {
   public final kuro.core.world.WorldComponent8 ref = new kuro.core.world.WorldComponent8("Note Blocks", "Detect noteblock sound and block-event packets", true);
   public final kuro.core.world.WorldComponent8 refAlt = new kuro.core.world.WorldComponent8("Pistons", "Detect piston sound and block-event packets", true);
   public final kuro.core.world.WorldComponent8 refNext = new kuro.core.world.WorldComponent8(
      "Block Events", "Also detect ClientboundBlockEventPacket for pistons and noteblocks", true
   );
   public final kuro.core.world.WorldComponent6 refMain = new kuro.core.world.WorldComponent6("Color", "ESP highlight color", -54485);
   public final kuro.core.world.WorldComponent10 refSub = new kuro.core.world.WorldComponent10("Fill Opacity", "Opacity of the box fill", 0.22, 0.04, 0.7, 0.02);
   public final kuro.core.world.WorldComponent10 refExtra = new kuro.core.world.WorldComponent10(
      "Line Width", "Thickness of the box edges", 1.5, 0.5, 4.0, 0.25
   );
   public final kuro.core.world.WorldComponent8 refCore = new kuro.core.world.WorldComponent8("Tracers", "Draw tracer lines to detected blocks", false);
   public final kuro.core.world.WorldComponent10 refAux = new kuro.core.world.WorldComponent10(
         "Duration", "Seconds to keep ESP (0 = permanent)", 30.0, 0.0, 300.0, 5.0
      )
      .computeAlt("s");
   public final kuro.core.world.WorldComponent10 ref_8 = new kuro.core.world.WorldComponent10(
      "Range", "Max render distance in blocks", 128.0, 16.0, 512.0, 16.0
   );
   public final kuro.core.world.WorldComponent8 ref_9 = new kuro.core.world.WorldComponent8("Chat Alert", "Send a chat message when a sound is detected", true);
   public final kuro.core.world.WorldComponent8 ref_10 = new kuro.core.world.WorldComponent8(
      "Toast Alert", "Show a toast notification when a sound is detected", true
   );
   public final kuro.core.world.WorldComponent8 ref_11 = new kuro.core.world.WorldComponent8("Sound Alert", "Play a ding sound when detected", true);
   public final kuro.core.world.WorldComponent10 ref_12 = new kuro.core.world.WorldComponent10(
         "Alert Cooldown", "Seconds between alerts for the same block", 3.0, 0.0, 30.0, 0.5
      )
      .computeAlt("s");
   public final ConcurrentLinkedQueue<SoundDetectorNotifierModule.Entry> concurrentLinkedQueue = new ConcurrentLinkedQueue<>();
   public final Map<BlockPos, SoundDetectorNotifierModule.Entry2> map = new ConcurrentHashMap<>();
   public final Map<BlockPos, Long> mapAlt = new ConcurrentHashMap<>();
   public ClientWorld clientWorld;

   public SoundDetectorNotifierModule() {
      super("SoundDetectorNotifier", "Detects noteblock and piston sounds, highlights the block, and notifies you", RegistryMode.REFMain);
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
   public void updateAlt() {
      this.updateNext();
   }

   @KuroEvent6
   public void apply(CfgComponent19 arg) {
      this.updateNext();
   }

   @KuroEvent6
   public void apply(CfgComponent21 arg) {
      this.updateNext();
   }

   public void updateNext() {
      this.concurrentLinkedQueue.clear();
      this.map.clear();
      this.mapAlt.clear();
      this.clientWorld = null;
      RenderComponent9.apply(this);
   }

   @KuroEvent6
   public void apply(CfgComponent2 arg) {
      if (this.check_36() && arg.checkAlt()) {
         this.apply(arg.getPacket());
      }
   }

   public void apply(Packet<?> packet) {
      if (packet instanceof BundleS2CPacket bundleS2CPacket) {
         for (Packet packet2 : bundleS2CPacket.getPackets()) {
            this.apply(packet2);
         }
      } else if (packet instanceof PlaySoundS2CPacket playSoundS2CPacket) {
         Identifier id = Registries.SOUND_EVENT.getId((SoundEvent)playSoundS2CPacket.getSound().value());
         if (id != null) {
            String str = id.getPath();
            SoundDetectorNotifierModule.Mode mode = null;
            if (this.ref.getBoolean() && str.startsWith("block.note_block.")) {
               mode = SoundDetectorNotifierModule.Mode.REF;
            } else if (this.refAlt.getBoolean() && str.startsWith("block.piston.")) {
               mode = SoundDetectorNotifierModule.Mode.REFAlt;
            }

            if (mode != null) {
               this.concurrentLinkedQueue.add(new SoundDetectorNotifierModule.Entry(mode, playSoundS2CPacket.getX(), playSoundS2CPacket.getY(), playSoundS2CPacket.getZ(), System.currentTimeMillis()));
            }
         }
      } else {
         if (this.refNext.getBoolean() && packet instanceof BlockEventS2CPacket blockEventS2CPacket) {
            Block block2 = blockEventS2CPacket.getBlock();
            SoundDetectorNotifierModule.Mode mode2 = null;
            if (this.ref.getBoolean() && block2 instanceof NoteBlock && blockEventS2CPacket.getType() == 0) {
               mode2 = SoundDetectorNotifierModule.Mode.REF;
            } else if (this.refAlt.getBoolean() && block2 instanceof PistonBlock && blockEventS2CPacket.getType() >= 0 && blockEventS2CPacket.getType() <= 2) {
               mode2 = SoundDetectorNotifierModule.Mode.REFAlt;
            }

            if (mode2 == null) {
               return;
            }

            BlockPos blockPos2 = blockEventS2CPacket.getPos();
            this.concurrentLinkedQueue
               .add(new SoundDetectorNotifierModule.Entry(mode2, blockPos2.getX() + 0.5, blockPos2.getY() + 0.5, blockPos2.getZ() + 0.5, System.currentTimeMillis()));
         }
      }
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (!arg.checkNext()) {
         if (this.mc.player != null && this.mc.world != null) {
            if (this.mc.world != this.clientWorld) {
               this.updateNext();
               this.clientWorld = this.mc.world;
            }

            long longVal2 = System.currentTimeMillis();
            long longVal3 = (long)(this.refAux.getDoubleMain() * 1000.0);
            if (longVal3 > 0L) {
               Iterator iter = this.map.entrySet().iterator();

               while (iter.hasNext()) {
                  if (longVal2 - ((SoundDetectorNotifierModule.Entry2)((Map.Entry)iter.next()).getValue()).longValAlt() > longVal3) {
                     iter.remove();
                  }
               }
            }

            SoundDetectorNotifierModule.Entry mapEntry;
            while ((mapEntry = this.concurrentLinkedQueue.poll()) != null) {
               BlockPos blockPos2 = this.computeBlockPos(this.mc.world, mapEntry);
               Box box2 = computeBox(this.mc.world, blockPos2);
               this.map.put(blockPos2, new SoundDetectorNotifierModule.Entry2(blockPos2, box2, mapEntry.refAlt(), mapEntry.longValAlt()));
               long longVal4 = (long)(this.ref_12.getDoubleMain() * 1000.0);
               Long longObj = this.mapAlt.get(blockPos2);
               if (longObj == null || longVal2 - longObj >= longVal4) {
                  this.mapAlt.put(blockPos2, longVal2);
                  int num = (int)Math.round(Math.sqrt(this.mc.player.squaredDistanceTo(blockPos2.getX() + 0.5, blockPos2.getY() + 0.5, blockPos2.getZ() + 0.5)));
                  String str = mapEntry.refAlt().text + " sound at " + blockPos2.getX() + ", " + blockPos2.getY() + ", " + blockPos2.getZ() + " (" + num + "m)";
                  if (this.ref_9.getBoolean()) {
                     GuiComponent27.apply(str);
                  }

                  if (this.ref_10.getBoolean()) {
                     NotifyComponent.applyAlt("SoundDetectorNotifier", str);
                  }

                  if (this.ref_11.getBoolean() && this.mc.getSoundManager() != null) {
                     this.mc.getSoundManager().play(PositionedSoundInstance.ui(SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP, 1.0F, 1.0F));
                  }
               }
            }
         } else {
            this.updateNext();
         }
      }
   }

   public BlockPos computeBlockPos(ClientWorld clientWorld, SoundDetectorNotifierModule.Entry arg) {
      BlockPos blockPos2 = BlockPos.ofFloored(arg.valueNextAlt(), arg.getDoubleAlt(), arg.getDouble());
      if (matches(clientWorld.getBlockState(blockPos2), arg.refAlt())) {
         return blockPos2;
      }

      BlockPos blockPos3 = null;
      double dVal = Double.MAX_VALUE;

      for (int num = -1; num <= 1; num++) {
         for (int num2 = -1; num2 <= 1; num2++) {
            for (int num3 = -1; num3 <= 1; num3++) {
               if (num != 0 || num2 != 0 || num3 != 0) {
                  BlockPos blockPos4 = blockPos2.add(num, num2, num3);
                  if (matches(clientWorld.getBlockState(blockPos4), arg.refAlt())) {
                     double dVal2 = blockPos4.getX() + 0.5 - arg.valueNextAlt();
                     double dVal3 = blockPos4.getY() + 0.5 - arg.getDoubleAlt();
                     double dVal4 = blockPos4.getZ() + 0.5 - arg.getDouble();
                     double dVal5 = dVal2 * dVal2 + dVal3 * dVal3 + dVal4 * dVal4;
                     if (dVal5 < dVal) {
                        dVal = dVal5;
                        blockPos3 = blockPos4;
                     }
                  }
               }
            }
         }
      }

      return blockPos3 != null ? blockPos3 : blockPos2;
   }

   public static boolean matches(BlockState blockState, SoundDetectorNotifierModule.Mode arg) {
      return arg == SoundDetectorNotifierModule.Mode.REF
         ? blockState.isOf(Blocks.NOTE_BLOCK)
         : blockState.isOf(Blocks.PISTON)
            || blockState.isOf(Blocks.STICKY_PISTON)
            || blockState.isOf(Blocks.PISTON_HEAD)
            || blockState.isOf(Blocks.MOVING_PISTON);
   }

   public static Box computeBox(ClientWorld clientWorld, BlockPos blockPos) {
      BlockState state = clientWorld.getBlockState(blockPos);
      if (!state.isAir()) {
         VoxelShape voxelShape = state.getOutlineShape(clientWorld, blockPos);
         if (!voxelShape.isEmpty()) {
            return voxelShape.getBoundingBox().offset(blockPos);
         }
      }

      return new Box(blockPos);
   }

   @KuroEvent6
   public void apply(CfgComponent11 arg) {
      if (this.check_36() && this.mc.player != null && this.mc.world != null && !this.map.isEmpty()) {
         Camera camera = GlComponent2.computeCamera(this.mc.gameRenderer);
         if (camera != null) {
            Vec3d vec = camera.getCameraPos();
            double dVal = this.ref_8.getDoubleMain() * this.ref_8.getDoubleMain();
            int num = this.refMain.getInteger();
            float fVal = (num >> 16 & 0xFF) / 255.0F;
            float fVal2 = (num >> 8 & 0xFF) / 255.0F;
            float fVal3 = (num & 0xFF) / 255.0F;
            float fVal4 = this.refSub.getDoubleMain().floatValue();
            float fVal5 = this.refExtra.getDoubleMain().floatValue();
            RenderComponent5 renderComponent5 = new RenderComponent5();
            RenderComponent5 renderComponent52 = new RenderComponent5();
            net.minecraft.client.util.math.MatrixStack.Entry mapEntry = new MatrixStack().peek();
            int num2 = 0;
            Vec3d vec2 = null;
            if (this.refCore.getBoolean()) {
               Vec3d vec3 = Vec3d.fromPolar(camera.getPitch(), camera.getYaw());
               vec2 = vec3.multiply(0.5);
            }

            for (SoundDetectorNotifierModule.Entry2 entry2 : this.map.values()) {
               Box box2 = entry2.boxAlt();
               double dVal2 = (box2.minX + box2.maxX) * 0.5;
               double dVal3 = (box2.minY + box2.maxY) * 0.5;
               double dVal4 = (box2.minZ + box2.maxZ) * 0.5;
               double dVal5 = dVal2 - vec.x;
               double dVal6 = dVal3 - vec.y;
               double dVal7 = dVal4 - vec.z;
               if (!(dVal5 * dVal5 + dVal6 * dVal6 + dVal7 * dVal7 > dVal)) {
                  float fVal6 = (float)(box2.minX - vec.x);
                  float fVal7 = (float)(box2.minY - vec.y);
                  float fVal8 = (float)(box2.minZ - vec.z);
                  float fVal9 = (float)(box2.maxX - vec.x);
                  float fVal10 = (float)(box2.maxY - vec.y);
                  float fVal11 = (float)(box2.maxZ - vec.z);
                  apply(mapEntry, renderComponent5, fVal6, fVal7, fVal8, fVal9, fVal10, fVal11, fVal, fVal2, fVal3, fVal4);
                  applyAlt(mapEntry, renderComponent52, fVal6, fVal7, fVal8, fVal9, fVal10, fVal11, fVal, fVal2, fVal3, 1.0F, fVal5);
                  if (vec2 != null) {
                     apply(
                        mapEntry, renderComponent52, (float)vec2.x, (float)vec2.y, (float)vec2.z, (float)dVal5, (float)dVal6, (float)dVal7, fVal, fVal2, fVal3, 0.9F, fVal5
                     );
                  }

                  num2++;
               }
            }

            if (num2 > 0) {
               RenderComponent9.apply(this, RenderComponent15.getRenderLayerMain(), renderComponent5);
               RenderComponent9.apply(this, RenderComponent15.getRenderLayerAlt(), renderComponent52);
            }
         }
      }
   }

   public static void apply(
      net.minecraft.client.util.math.MatrixStack.Entry entry,
      VertexConsumer vertexConsumer,
      float f,
      float g,
      float h,
      float i,
      float j,
      float k,
      float l,
      float m,
      float n,
      float o
   ) {
      vertexConsumer.vertex(entry, f, g, h).color(l, m, n, o);
      vertexConsumer.vertex(entry, i, g, h).color(l, m, n, o);
      vertexConsumer.vertex(entry, i, g, k).color(l, m, n, o);
      vertexConsumer.vertex(entry, f, g, k).color(l, m, n, o);
      vertexConsumer.vertex(entry, f, j, h).color(l, m, n, o);
      vertexConsumer.vertex(entry, f, j, k).color(l, m, n, o);
      vertexConsumer.vertex(entry, i, j, k).color(l, m, n, o);
      vertexConsumer.vertex(entry, i, j, h).color(l, m, n, o);
      vertexConsumer.vertex(entry, f, g, h).color(l, m, n, o);
      vertexConsumer.vertex(entry, f, j, h).color(l, m, n, o);
      vertexConsumer.vertex(entry, i, j, h).color(l, m, n, o);
      vertexConsumer.vertex(entry, i, g, h).color(l, m, n, o);
      vertexConsumer.vertex(entry, f, g, k).color(l, m, n, o);
      vertexConsumer.vertex(entry, i, g, k).color(l, m, n, o);
      vertexConsumer.vertex(entry, i, j, k).color(l, m, n, o);
      vertexConsumer.vertex(entry, f, j, k).color(l, m, n, o);
      vertexConsumer.vertex(entry, f, g, h).color(l, m, n, o);
      vertexConsumer.vertex(entry, f, g, k).color(l, m, n, o);
      vertexConsumer.vertex(entry, f, j, k).color(l, m, n, o);
      vertexConsumer.vertex(entry, f, j, h).color(l, m, n, o);
      vertexConsumer.vertex(entry, i, g, h).color(l, m, n, o);
      vertexConsumer.vertex(entry, i, j, h).color(l, m, n, o);
      vertexConsumer.vertex(entry, i, j, k).color(l, m, n, o);
      vertexConsumer.vertex(entry, i, g, k).color(l, m, n, o);
   }

   public static void applyAlt(
      net.minecraft.client.util.math.MatrixStack.Entry entry,
      VertexConsumer vertexConsumer,
      float f,
      float g,
      float h,
      float i,
      float j,
      float k,
      float l,
      float m,
      float n,
      float o,
      float p
   ) {
      apply(entry, vertexConsumer, f, g, h, i, g, h, l, m, n, o, p);
      apply(entry, vertexConsumer, i, g, h, i, g, k, l, m, n, o, p);
      apply(entry, vertexConsumer, i, g, k, f, g, k, l, m, n, o, p);
      apply(entry, vertexConsumer, f, g, k, f, g, h, l, m, n, o, p);
      apply(entry, vertexConsumer, f, j, h, i, j, h, l, m, n, o, p);
      apply(entry, vertexConsumer, i, j, h, i, j, k, l, m, n, o, p);
      apply(entry, vertexConsumer, i, j, k, f, j, k, l, m, n, o, p);
      apply(entry, vertexConsumer, f, j, k, f, j, h, l, m, n, o, p);
      apply(entry, vertexConsumer, f, g, h, f, j, h, l, m, n, o, p);
      apply(entry, vertexConsumer, i, g, h, i, j, h, l, m, n, o, p);
      apply(entry, vertexConsumer, i, g, k, i, j, k, l, m, n, o, p);
      apply(entry, vertexConsumer, f, g, k, f, j, k, l, m, n, o, p);
   }

   public static void apply(
      net.minecraft.client.util.math.MatrixStack.Entry entry,
      VertexConsumer vertexConsumer,
      float f,
      float g,
      float h,
      float i,
      float j,
      float k,
      float l,
      float m,
      float n,
      float o,
      float p
   ) {
      vertexConsumer.vertex(entry, f, g, h).color(l, m, n, o).normal(0.0F, 1.0F, 0.0F).lineWidth(p);
      vertexConsumer.vertex(entry, i, j, k).color(l, m, n, o).normal(0.0F, 1.0F, 0.0F).lineWidth(p);
   }

   public record Entry(SoundDetectorNotifierModule.Mode ref, double value, double valueAlt, double valueNext, long longVal) {

      public SoundDetectorNotifierModule.Mode refAlt() {
         return this.ref;
      }

      public double valueNextAlt() {
         return this.value;
      }

      public double getDoubleAlt() {
         return this.valueAlt;
      }

      public double getDouble() {
         return this.valueNext;
      }

      public long longValAlt() {
         return this.longVal;
      }
   }

   public record Entry2(BlockPos blockPos, Box box, SoundDetectorNotifierModule.Mode ref, long longVal) {

      public BlockPos blockPosAlt() {
         return this.blockPos;
      }

      public Box boxAlt() {
         return this.box;
      }

      public SoundDetectorNotifierModule.Mode refAlt() {
         return this.ref;
      }

      public long longValAlt() {
         return this.longVal;
      }
   }

   public enum Mode {
      REF("Note Block"),
      REFAlt("Piston");

      public final String text;

      Mode(String string2) {
         this.text = string2;
      }
   }
}
