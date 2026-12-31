package kuro.module.movement;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import kuro.core.cfg.CfgComponent19;
import kuro.core.cfg.CfgComponent2;
import kuro.core.cfg.CfgComponent9;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent8;
import kuro.core.world.WorldComponent9;
import kuro.event.KuroEvent6;
import kuro.hud.widget.WidgetComponent3;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gl.GlComponent10;
import kuro.render.gui.GuiComponent27;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode;
import net.minecraft.network.packet.s2c.play.EntityVelocityUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.util.math.Vec3d;

public final class MinemenDebugModule extends MovementComponent {
   public static final DateTimeFormatter DATETIMEFORMATTER = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
   public static final DateTimeFormatter DATETIMEFORMATTERAlt = DateTimeFormatter.ofPattern("HH:mm:ss.SSS");
   public static final int COUNT = 20;
   public static final int COUNTAlt = 60;
   public static final int COUNTNext = 20;
   public final WorldComponent8 ref = new WorldComponent8("Chat Output", "Print every setback and the summary line in chat as well", true);
   public final WorldComponent10 refAlt = new WorldComponent10("Summary Interval", "Seconds between summary lines", 5.0, 1.0, 60.0, 1.0);
   public final ConcurrentLinkedQueue<MinemenDebugModule.Entry> concurrentLinkedQueue = new ConcurrentLinkedQueue<>();
   public final AtomicInteger atomicInteger = new AtomicInteger();
   public final AtomicInteger atomicIntegerAlt = new AtomicInteger();
   public final AtomicInteger atomicIntegerNext = new AtomicInteger();
   public Path path;
   public int count;
   public int countAlt;
   public int countNext;
   public int countMain;
   public int countSub;
   public int countExtra;
   public int countCore;
   public int countAux;
   public double value;
   public double valueAlt;
   public int count_8;

   public MinemenDebugModule() {
      super("Minemen Debug", "Logs setbacks, packet rates and speed to a file for tuning the Minemen modules");
      this.apply(this.ref, this.refAlt);
   }

   public void updateMain() {
      this.concurrentLinkedQueue.clear();
      this.atomicInteger.set(0);
      this.atomicIntegerAlt.set(0);
      this.atomicIntegerNext.set(0);
      this.count = 0;
      this.countAlt = 60;
      this.countAux = -100;
      this.countSub = 0;
      this.countCore = 0;
      this.updateNext();

      try {
         Path filePath = WidgetComponent3.getPath_11().resolve("kuroplus").resolve("minemen-debug");
         Files.createDirectories(filePath);
         this.path = filePath.resolve("minemen-debug-" + DATETIMEFORMATTER.format(LocalDateTime.now()) + ".log");
      } catch (IOException ioErr) {
         this.path = null;
         GuiComponent27.applyAlt("Minemen Debug: cannot create the log folder (" + ioErr.getMessage() + ")");
         return;
      }

      ServerInfo serverInfo = this.mc.getCurrentServerEntry();
      this.apply("SESSION START server=" + (serverInfo != null ? serverInfo.address : "none"));
      GuiComponent27.applyNext("Minemen Debug logging to " + this.path);
   }

   public void updateSub() {
      if (this.path != null) {
         this.apply("SESSION END ticks=" + this.count + " flags=" + this.countSub + " hurts=" + this.countCore);
         GuiComponent27.applyNext("Minemen Debug log saved: " + this.path);
         this.path = null;
      }
   }

   @KuroEvent6
   public void apply(CfgComponent19 arg) {
      this.countAlt = this.count + 60;
      this.apply("WORLD LOAD");
   }

   @KuroEvent6
   public void apply(CfgComponent2 arg) {
      Packet packet2 = arg.getPacket();
      if (arg.checkNext()) {
         if (packet2 instanceof PlayerMoveC2SPacket) {
            this.atomicInteger.incrementAndGet();
         } else if (packet2 instanceof ClientCommandC2SPacket clientCommandC2SPacket && clientCommandC2SPacket.getMode() == Mode.START_FALL_FLYING) {
            this.atomicIntegerAlt.incrementAndGet();
         }
      } else {
         if (packet2 instanceof PlayerPositionLookS2CPacket playerPositionLookS2CPacket) {
            this.concurrentLinkedQueue.add(new MinemenDebugModule.Entry(System.currentTimeMillis(), playerPositionLookS2CPacket.change().position(), !playerPositionLookS2CPacket.relatives().isEmpty()));
         } else if (packet2 instanceof EntityVelocityUpdateS2CPacket entityVelocityUpdateS2CPacket) {
            ClientPlayerEntity player2 = this.mc.player;
            if (player2 != null && GlComponent10.computeInt(entityVelocityUpdateS2CPacket) == player2.getId()) {
               this.atomicIntegerNext.incrementAndGet();
            }
         }
      }
   }

   @KuroEvent6
   public void applyAlt(CfgComponent9 arg) {
      ClientPlayerEntity player2 = this.mc.player;
      if (arg.checkNext() && player2 != null && this.path != null) {
         this.count++;
         this.countNext++;
         double dVal = Math.hypot(player2.getX() - player2.lastX, player2.getZ() - player2.lastZ);
         this.value += dVal;
         this.valueAlt = Math.max(this.valueAlt, dVal);
         this.count_8++;
         this.apply(player2, dVal);
         if (player2.hurtTime == 9 && this.count - this.countAux > 5) {
            this.countAux = this.count;
            this.countExtra++;
            this.countCore++;
            this.apply(String.format(Locale.ROOT, "HURT speed=%.3f onGround=%b health=%.1f", dVal, player2.isOnGround(), player2.getHealth()));
         }

         if (this.countNext >= this.refAlt.getInt() * 20) {
            this.updateExtra();
         }
      }
   }

   public void apply(ClientPlayerEntity clientPlayerEntity, double d) {
      for (int num = 0; num < 20; num++) {
         MinemenDebugModule.Entry mapEntry = this.concurrentLinkedQueue.poll();
         if (mapEntry == null) {
            return;
         }

         this.countMain++;
         this.countSub++;
         Vec3d vec = clientPlayerEntity.getEntityPos();
         Vec3d vec2 = clientPlayerEntity.getVelocity();
         String str = String.format(
            Locale.ROOT,
            "FLAG #%d%s server=(%.2f, %.2f, %.2f)%s client=(%.2f, %.2f, %.2f) dist=%.2f speed=%.3f motion=(%.3f, %.3f, %.3f) onGround=%b | %s",
            this.countSub,
            this.count < this.countAlt ? " [join/respawn]" : "",
            mapEntry.vec3dAlt().x,
            mapEntry.vec3dAlt().y,
            mapEntry.vec3dAlt().z,
            mapEntry.flagAlt() ? " (relative)" : "",
            vec.x,
            vec.y,
            vec.z,
            vec.distanceTo(mapEntry.vec3dAlt()),
            d,
            vec2.x,
            vec2.y,
            vec2.z,
            clientPlayerEntity.isOnGround(),
            this.getTextAlt()
         );
         this.apply(str);
         if (this.ref.getBoolean() && this.count >= this.countAlt) {
            GuiComponent27.apply("Setback #" + this.countSub);
         }
      }
   }

   public void updateExtra() {
      double dVal = this.countNext / 20.0;
      String str = String.format(
         Locale.ROOT,
         "SUMMARY %.1fs flags=%d hurts=%d velocityPackets=%d moveSent/s=%.1f fallFlySent/s=%.1f speed avg=%.3f max=%.3f b/tick | %s",
         dVal,
         this.countMain,
         this.countExtra,
         this.atomicIntegerNext.getAndSet(0),
         this.atomicInteger.getAndSet(0) / dVal,
         this.atomicIntegerAlt.getAndSet(0) / dVal,
         this.count_8 == 0 ? 0.0 : this.value / this.count_8,
         this.valueAlt,
         this.getTextAlt()
      );
      this.apply(str);
      if (this.ref.getBoolean()) {
         GuiComponent27.applyNext(str.substring(0, str.indexOf(" | ")));
      }

      this.updateNext();
   }

   public void updateNext() {
      this.countNext = 0;
      this.countMain = 0;
      this.countExtra = 0;
      this.value = 0.0;
      this.valueAlt = 0.0;
      this.count_8 = 0;
   }

   public String getTextAlt() {
      StringBuilder sb = new StringBuilder();

      for (RegistryComponent4 registryComponent4 : RegistryComponent.REF.computeListAlt(RegistryMode.REF_11)) {
         if (registryComponent4.check_36() && registryComponent4 != this) {
            if (!sb.isEmpty()) {
               sb.append("; ");
            }

            sb.append(registryComponent4.getTextNext()).append(" {");
            boolean flag2 = true;

            for (WorldComponent9 worldComponent9 : registryComponent4.getListNext()) {
               if (!flag2) {
                  sb.append(", ");
               }

               sb.append(worldComponent9.getTextAlt()).append('=').append(worldComponent9.getObject());
               flag2 = false;
            }

            sb.append('}');
         }
      }

      return sb.isEmpty() ? "no Minemen modules on" : sb.toString();
   }

   public void apply(String string) {
      if (this.path != null) {
         try {
            Files.writeString(
               this.path,
               DATETIMEFORMATTERAlt.format(LocalDateTime.now()) + " " + string + System.lineSeparator(),
               StandardCharsets.UTF_8,
               StandardOpenOption.CREATE,
               StandardOpenOption.APPEND
            );
         } catch (IOException ioErr) {
            this.path = null;
            GuiComponent27.applyAlt("Minemen Debug: lost the log file (" + ioErr.getMessage() + ")");
         }
      }
   }

   public record Entry(long longVal, Vec3d vec3d, boolean flag) {

      public long longValAlt() {
         return this.longVal;
      }

      public Vec3d vec3dAlt() {
         return this.vec3d;
      }

      public boolean flagAlt() {
         return this.flag;
      }
   }
}
