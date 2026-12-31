package kuro.module.combat;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import kuro.core.cfg.CfgComponent2;
import kuro.core.cfg.CfgComponent9;
import kuro.core.ref.RefComponent;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent3;
import kuro.core.world.WorldComponent7;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.module.misc.TeamsModule;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gl.GlComponent10;
import kuro.render.gui.GuiComponent12;
import kuro.render.gui.GuiComponent18;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.s2c.play.EntityVelocityUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ExplosionS2CPacket;
import net.minecraft.network.packet.s2c.play.HealthUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public final class FakeLagModule extends RegistryComponent4 {
   public final WorldComponent10 ref = new WorldComponent10("Range", "Enemy detection range.", 5.0, 0.0, 10.0, 0.5);
   public final WorldComponent7 refAlt = new WorldComponent7("Delay", 0.0, 1000.0, 300.0, 600.0, 10.0);
   public final WorldComponent10 refNext = new WorldComponent10("Recoil Time", "Do not lag again until this long after a flush.", 250.0, 0.0, 1000.0, 10.0);
   public final WorldComponent3<FakeLagModule.Mode> refMain = new WorldComponent3<>(
      "Mode", "CONSTANT always lags. DYNAMIC only lags when an enemy is near and the lagged position is safer.", FakeLagModule.Mode.REFAlt
   );
   public final WorldComponent8 refSub = new WorldComponent8("Flush On Entity", "Release the buffer when you attack or interact with an entity.", true);
   public final WorldComponent8 refExtra = new WorldComponent8("Flush On Block", "Release the buffer when you use an item on a block.", true);
   public final WorldComponent8 refCore = new WorldComponent8("Flush On Action", "Release the buffer on block actions (dig, drop, ...).", true);
   public static final MinecraftClient MC = MinecraftClient.getInstance();
   public final Deque<Packet<?>> deque = new ArrayDeque<>();
   public boolean flag;
   public long longVal;
   public long longValAlt;
   public Vec3d vec3d;
   public float amount = Float.NaN;
   public float amountAlt = Float.NaN;

   public FakeLagModule() {
      super("FakeLag", "Holds back packets so enemies miss you.", RegistryMode.REF);
      this.apply(this.ref, this.refAlt, this.refNext, this.refMain, this.refSub, this.refExtra, this.refCore);
   }

   @Override
   public void update() {
      this.deque.clear();
      this.flag = false;
      this.vec3d = null;
      this.amount = this.amountAlt = Float.NaN;
      long longVal2 = System.currentTimeMillis();
      this.longVal = longVal2 + (long)this.refAlt.getDoubleSub();
      this.longValAlt = 0L;
   }

   @Override
   public void updateAlt() {
      this.flush();
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (arg.get() == CfgComponent9.Mode.REF) {
         if (!this.deque.isEmpty() && System.currentTimeMillis() >= this.longVal) {
            this.flush();
         }
      }
   }

   @KuroEvent6
   public void applyNext(CfgComponent2 arg) {
      if (this.check_36() && MC.player != null && MC.world != null) {
         if (arg.checkAlt()) {
            this.applyAlt(arg);
         } else if (!this.flag) {
            this.apply(arg);
         }
      }
   }

   public void apply(CfgComponent2 arg) {
      Packet packet2 = arg.getPacket();
      long longVal2 = System.currentTimeMillis();
      if (packet2 instanceof PlayerMoveC2SPacket) {
         if (!MC.player.isDead() && !MC.player.isTouchingWater() && !GuiComponent18.matches(MC) && !MC.player.isUsingItem()) {
            if (longVal2 - this.longValAlt < this.refNext.getDoubleMain()) {
               this.updateNext();
            } else if (longVal2 >= this.longVal) {
               this.flush();
            } else if (this.refMain.getEnum() == FakeLagModule.Mode.REFAlt && !this.check()) {
               this.updateNext();
            } else {
               if (this.deque.isEmpty()) {
                  this.vec3d = MC.player.getEntityPos();
               }

               if (packet2 instanceof PlayerMoveC2SPacket playerMoveC2SPacket && playerMoveC2SPacket.changesLook()) {
                  this.amount = playerMoveC2SPacket.getYaw(0.0F);
                  this.amountAlt = Math.clamp(playerMoveC2SPacket.getPitch(0.0F), -90.0F, 90.0F);
               }

               this.deque.add(packet2);
               arg.check();
            }
         } else {
            this.updateNext();
         }
      } else {
         boolean flag2 = this.refSub.getBoolean() && (packet2 instanceof PlayerInteractEntityC2SPacket || packet2 instanceof PlayerInteractEntityC2SPacket)
            || this.refExtra.getBoolean() && packet2 instanceof PlayerInteractBlockC2SPacket
            || this.refCore.getBoolean() && packet2 instanceof PlayerActionC2SPacket;
         if (flag2) {
            if (!this.deque.isEmpty()) {
               this.flush();
            }

            this.longValAlt = longVal2;
         }
      }
   }

   public void applyAlt(CfgComponent2 arg) {
      Packet packet2 = arg.getPacket();
      if (packet2 instanceof PlayerPositionLookS2CPacket) {
         this.updateNext();
         this.longValAlt = System.currentTimeMillis();
      } else if (packet2 instanceof EntityVelocityUpdateS2CPacket entityVelocityUpdateS2CPacket
         && GlComponent10.computeInt(entityVelocityUpdateS2CPacket) == MC.player.getId()
         && !Vec3d.ZERO.equals(GlComponent10.computeVec3d(entityVelocityUpdateS2CPacket))) {
         this.updateNext();
         this.longValAlt = System.currentTimeMillis();
      } else if (packet2 instanceof ExplosionS2CPacket explosionS2CPacket && explosionS2CPacket.playerKnockback().isPresent() && !Vec3d.ZERO.equals(explosionS2CPacket.playerKnockback().get())) {
         this.updateNext();
         this.longValAlt = System.currentTimeMillis();
      } else {
         if (packet2 instanceof HealthUpdateS2CPacket) {
            this.updateNext();
            this.longValAlt = System.currentTimeMillis();
         }
      }
   }

   public boolean check() {
      if (this.vec3d == null) {
         return true;
      }

      double dVal = this.ref.getDoubleMain();
      List list = this.computeList(this.vec3d, dVal);
      if (list.isEmpty()) {
         return false;
      }

      Box box = computeBox(this.vec3d);

      for (PlayerEntity player2 : (Iterable<PlayerEntity>)list) {
         if (player2.getBoundingBox().intersects(box)) {
            return false;
         }
      }

      double dVal2 = Double.MAX_VALUE;
      double dVal3 = Double.MAX_VALUE;
      Vec3d vec = MC.player.getEntityPos();

      for (PlayerEntity player3 : (Iterable<PlayerEntity>)list) {
         Vec3d vec2 = player3.getEntityPos();
         dVal2 = Math.min(dVal2, vec2.distanceTo(this.vec3d));
         dVal3 = Math.min(dVal3, vec2.distanceTo(vec));
      }

      return dVal2 >= dVal3;
   }

   public List<PlayerEntity> computeList(Vec3d vec3d, double d) {
      ArrayList list = new ArrayList();
      if (MC.world != null && MC.player != null) {
         double dVal = d * d;
         TeamsModule teamsModule = RegistryComponent.REF.compute(TeamsModule.class);

         for (PlayerEntity player2 : MC.world.getPlayers()) {
            if (player2 != MC.player
               && player2.isAlive()
               && !(player2.getHealth() <= 0.0F)
               && !player2.isCreative()
               && !player2.isSpectator()
               && !AntiBotModule.matchesMain(player2)
               && !RefComponent.REF.matches(player2.getGameProfile().name())
               && (teamsModule == null || !teamsModule.matches(player2))) {
               double dVal2 = player2.getX() - vec3d.x;
               double dVal3 = player2.getY() - vec3d.y;
               double dVal4 = player2.getZ() - vec3d.z;
               if (!(dVal2 * dVal2 + dVal3 * dVal3 + dVal4 * dVal4 > dVal)) {
                  list.add(player2);
               }
            }
         }

         return list;
      } else {
         return list;
      }
   }

   public static Box computeBox(Vec3d vec3d) {
      return new Box(vec3d.x - 0.3, vec3d.y, vec3d.z - 0.3, vec3d.x + 0.3, vec3d.y + 1.8, vec3d.z + 0.3);
   }

   public void updateNext() {
      if (!this.deque.isEmpty()) {
         this.flush();
      }
   }

   public float[] get() {
      return this.check_36() && this.refSub.getBoolean() && !Float.isNaN(this.amount) ? new float[]{this.amount, this.amountAlt} : null;
   }

   public void flush() {
      if (this.deque.isEmpty()) {
         this.vec3d = null;
         this.amount = this.amountAlt = Float.NaN;
      } else {
         this.flag = true;

         Packet packet2;
         try {
            while ((packet2 = this.deque.poll()) != null) {
               GuiComponent12.apply(packet2);
            }
         } finally {
            this.flag = false;
         }

         this.vec3d = null;
         this.amount = this.amountAlt = Float.NaN;
         long longVal2 = System.currentTimeMillis();
         this.longValAlt = longVal2;
         this.longVal = longVal2 + (long)this.refAlt.getDoubleSub();
      }
   }

   public enum Mode {
      REF,
      REFAlt;
   }
}
