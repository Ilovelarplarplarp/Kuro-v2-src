package kuro.module.combat;

import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.function.Predicate;
import kuro.core.cfg.CfgComponent15;
import kuro.core.cfg.CfgComponent18;
import kuro.core.cfg.CfgComponent2;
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
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.TrackedPosition;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.common.DisconnectS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityPositionS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityPositionSyncS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityS2CPacket;
import net.minecraft.network.packet.s2c.play.GameJoinS2CPacket;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.HealthUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.PlaySoundS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerRespawnS2CPacket;
import net.minecraft.network.packet.s2c.play.ProfilelessChatMessageS2CPacket;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.Vec3d;

public final class BacktrackModule extends RegistryComponent4 {
   public final WorldComponent7 ref = new WorldComponent7("Delay", 0.0, 1000.0, 100.0, 150.0, 10.0);
   public final WorldComponent10 refAlt = new WorldComponent10("Range", 3.0, 0.0, 10.0, 0.5);
   public final WorldComponent10 refNext = new WorldComponent10("Next Backtrack Delay", 5.0, 0.0, 2000.0, 1.0);
   public final WorldComponent10 refMain = new WorldComponent10("Tracking Buffer", 500.0, 0.0, 2000.0, 10.0);
   public final WorldComponent10 refSub = new WorldComponent10("Chance", 50.0, 0.0, 100.0, 1.0);
   public final WorldComponent8 refExtra = new WorldComponent8("Pause On Hurt Time", false);
   public final WorldComponent10 refCore = new WorldComponent10("Hurt Time", 3.0, 0.0, 10.0, 1.0);
   public final WorldComponent3<BacktrackModule.Mode> refAux = new WorldComponent3<>("Target Mode", BacktrackModule.Mode.REF);
   public final WorldComponent10 ref_8 = new WorldComponent10("Last Attack Time To Work", 1000.0, 0.0, 5000.0, 50.0);
   public static final MinecraftClient MC = MinecraftClient.getInstance();
   public final Queue<BacktrackModule.Part2> queue = new ConcurrentLinkedQueue<>();
   public final BacktrackModule.Part ref_9 = new BacktrackModule.Part();
   public Entity entity;
   public boolean flag;
   public boolean flagAlt = true;
   public long longVal = 0L;
   public long longValAlt = 0L;
   public long longValNext = 0L;
   public int count = 100;

   public BacktrackModule() {
      super("Backtrack", "Hits enemies where they were a moment ago", RegistryMode.REF);
      this.apply(this.ref, this.refAlt, this.refNext, this.refMain, this.refSub, this.refExtra, this.refCore, this.refAux, this.ref_8);
   }

   @Override
   public void update() {
      this.apply(false, false);
   }

   @Override
   public void updateAlt() {
      this.apply(true, false);
   }

   @KuroEvent6
   public void apply(CfgComponent15 arg) {
      this.longValNext = System.currentTimeMillis();
      this.flagAlt = Math.random() * 100.0 < this.refSub.getDoubleMain();
      if (this.refAux.matches(BacktrackModule.Mode.REF)) {
         this.apply(arg.getLivingEntity());
      }
   }

   @KuroEvent6
   public void apply(CfgComponent18 arg) {
      if (MC.player != null && MC.world != null && MC.getNetworkHandler() != null) {
         if (this.refAux.matches(BacktrackModule.Mode.REFAlt)) {
            Entity entity2 = this.getEntity();
            if (entity2 == null) {
               this.apply(true, true);
            } else {
               this.apply(entity2);
            }
         }

         boolean flag2 = this.checkAlt();
         if (this.check()) {
            long longVal2 = System.currentTimeMillis() - this.count;
            this.apply(argVal -> argVal.longVal <= longVal2);
         } else if (flag2) {
            this.updateNext();
            this.apply(false, true);
         }

         if (!this.checkAlt()) {
            this.count = (int)this.ref.getDoubleSub();
         }
      } else {
         this.apply(true, false);
      }
   }

   @KuroEvent6
   public void apply(CfgComponent2 arg) {
      if (MC.player != null && MC.world != null && !arg.checkNext() && !arg.checkSub()) {
         Packet packet2 = arg.getPacket();
         if (packet2 != null) {
            boolean flag2 = this.check();
            boolean flag3 = this.checkAlt();
            if (flag3 || flag2) {
               if (!(packet2 instanceof GameMessageS2CPacket)
                  && !(packet2 instanceof ProfilelessChatMessageS2CPacket)
                  && !(packet2 instanceof PlaySoundS2CPacket playSoundS2CPacket && playSoundS2CPacket.getSound().value() == SoundEvents.ENTITY_PLAYER_HURT)) {
                  if (packet2 instanceof PlayerPositionLookS2CPacket
                     || packet2 instanceof DisconnectS2CPacket
                     || packet2 instanceof PlayerRespawnS2CPacket
                     || packet2 instanceof GameJoinS2CPacket) {
                     this.updateNext();
                     this.apply(true, false);
                  } else if (packet2 instanceof HealthUpdateS2CPacket healthUpdateS2CPacket && healthUpdateS2CPacket.getHealth() <= 0.0F) {
                     this.updateNext();
                     this.apply(true, false);
                  } else {
                     if (this.entity != null) {
                        Vec3d vec = this.ref_9.computeVec3d(packet2, MC.world, this.entity);
                        if (vec != null
                           && vec.squaredDistanceTo(MC.player.getEntityPos()) < this.entity.getEntityPos().squaredDistanceTo(MC.player.getEntityPos())) {
                           this.updateNext();
                           return;
                        }
                     }

                     this.queue.add(new BacktrackModule.Part2(packet2, System.currentTimeMillis()));
                     arg.check();
                  }
               }
            }
         }
      }
   }

   public void apply(Entity entity) {
      this.flag = entity instanceof LivingEntity living && living.hurtTime >= this.refCore.getInt();
      if (this.matchesAlt(entity)) {
         if (entity != this.entity) {
            this.apply(true, false);
            this.ref_9.apply(entity);
         }

         this.entity = entity;
      }
   }

   public boolean matchesAlt(Entity entity) {
      boolean flag2 = MC.player.squaredDistanceTo(entity) <= this.refAlt.getDoubleMain() * this.refAlt.getDoubleMain();
      if (flag2) {
         this.longValAlt = System.currentTimeMillis();
      }

      boolean flag3 = System.currentTimeMillis() - this.longValAlt <= this.refMain.getLong();
      return (flag2 || flag3)
         && this.matches(entity)
         && MC.player.age > 10
         && this.flagAlt
         && System.currentTimeMillis() >= this.longVal
         && (!this.refExtra.getBoolean() || !this.flag)
         && System.currentTimeMillis() - this.longValNext <= this.ref_8.getLong();
   }

   public boolean check() {
      return this.entity != null && this.entity.isAlive() && this.matchesAlt(this.entity);
   }

   public boolean checkAlt() {
      return !this.queue.isEmpty();
   }

   public Entity getEntity() {
      if (MC.player != null && MC.world != null) {
         Entity entity2 = null;
         double dVal = this.refAlt.getDoubleMain() * this.refAlt.getDoubleMain();

         for (Entity entity3 : MC.world.getEntities()) {
            if (entity3 instanceof LivingEntity living && this.matches(living)) {
               double dVal2 = MC.player.squaredDistanceTo(entity3);
               if (dVal2 <= dVal) {
                  dVal = dVal2;
                  entity2 = entity3;
               }
            }
         }

         return entity2;
      } else {
         return null;
      }
   }

   public void apply(Predicate<BacktrackModule.Part2> predicate) {
      ClientPlayNetworkHandler clientPlayNetworkHandler = MC.getNetworkHandler();
      if (clientPlayNetworkHandler == null) {
         this.queue.clear();
      } else {
         Iterator iter = this.queue.iterator();

         while (iter.hasNext()) {
            BacktrackModule.Part2 part2 = (BacktrackModule.Part2)iter.next();
            if (predicate.test(part2)) {
               iter.remove();

               try {
                  Packet packet2 = part2.packet;
                  packet2.apply(clientPlayNetworkHandler);
               } catch (Throwable err) {
               }
            }
         }
      }
   }

   public void updateNext() {
      this.apply(arg -> true);
   }

   public void apply(boolean bl, boolean bl2) {
      if (bl) {
         this.updateNext();
      }

      if (this.entity != null && bl2) {
         this.longVal = System.currentTimeMillis() + this.refNext.getLong();
      }

      this.entity = null;
      this.ref_9.apply(Vec3d.ZERO);
   }

   public boolean matches(Entity entity) {
      if (entity == null || entity == MC.player || !entity.isAlive()) {
         return false;
      }

      if (entity instanceof LivingEntity living) {
         if (AntiBotModule.matches(living)) {
            return false;
         }

         if (entity instanceof PlayerEntity player2) {
            if (player2.isCreative() || player2.isSpectator()) {
               return false;
            }

            if (RefComponent.REF.matches(player2.getGameProfile().name())) {
               return false;
            }

            TeamsModule teamsModule = RegistryComponent.REF.compute(TeamsModule.class);
            if (teamsModule != null && teamsModule.matches(player2)) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public enum Mode {
      REF,
      REFAlt;
   }

   public static final class Part {
      public final TrackedPosition trackedPosition = new TrackedPosition();
      public static final boolean FLAG = check();

      public static boolean check() {
         try {
            Class.forName("net.minecraft.network.protocol.game.VecDelta");
            return true;
         } catch (Throwable err) {
            return false;
         }
      }

      public void apply(Vec3d vec3d) {
         this.trackedPosition.setPos(vec3d);
      }

      public void apply(Entity entity) {
         this.trackedPosition.setPos(entity.getTrackedPosition().getPos());
      }

      public Vec3d computeVec3d(Packet<?> packet, ClientWorld clientWorld, Entity entity) {
         Vec3d vec;
         if (packet instanceof EntityS2CPacket entityS2CPacket2 && entityS2CPacket2.getEntity(clientWorld) == entity) {
            vec = FLAG ? computeVec3d(entityS2CPacket2, this.trackedPosition) : this.computeVec3d(entityS2CPacket2);
         } else if (packet instanceof EntityPositionS2CPacket entityPositionS2CPacket && entityPositionS2CPacket.entityId() == entity.getId()) {
            vec = entityPositionS2CPacket.change().position();
         } else {
            if (!(packet instanceof EntityPositionSyncS2CPacket entityPositionSyncS2CPacket2) || entityPositionSyncS2CPacket2.id() != entity.getId()) {
               return null;
            }

            vec = FLAG ? computeVec3d(entityPositionSyncS2CPacket2) : this.computeVec3dAlt(entityPositionSyncS2CPacket2);
         }

         if (vec == null) {
            return null;
         }

         this.trackedPosition.setPos(vec);
         return vec;
      }

      public static Vec3d computeVec3d(EntityS2CPacket entityS2CPacket, TrackedPosition trackedPosition) {
         try {
            Object obj = entityS2CPacket.getClass().getMethod("getPositionDelta").invoke(entityS2CPacket);
            Object obj2 = obj.getClass().getMethod("decode", TrackedPosition.class).invoke(obj, trackedPosition);
            if (obj2.getClass().getMethod("endPosition").invoke(obj2) instanceof Vec3d entityPositionSyncS2CPacket2) {
               return entityPositionSyncS2CPacket2;
            }
         } catch (Throwable entityS2CPacket2) {
         }

         return null;
      }

      public static Vec3d computeVec3d(EntityPositionSyncS2CPacket entityPositionSyncS2CPacket) {
         try {
            Object err = entityPositionSyncS2CPacket.getClass().getMethod("position").invoke(entityPositionSyncS2CPacket);
            if (err.getClass().getMethod("endPosition").invoke(err) instanceof Vec3d obj2) {
               return obj2;
            }
         } catch (Throwable vec) {
         }

         return null;
      }

      public Vec3d computeVec3d(EntityS2CPacket entityS2CPacket) {
         try {
            Vec3d obj = this.trackedPosition.getPos();
            if (obj == null) {
               return null;
            }

            short obj2 = compute(entityS2CPacket, "getXa");
            short vec = compute(entityS2CPacket, "getYa");
            short entityPositionSyncS2CPacket2 = compute(entityS2CPacket, "getZa");
            return new Vec3d(obj.x + obj2 / 4096.0, obj.y + vec / 4096.0, obj.z + entityPositionSyncS2CPacket2 / 4096.0);
         } catch (Throwable entityS2CPacket2) {
            return null;
         }
      }

      public static short compute(Object object, String string) throws Exception {
         Method obj = object.getClass().getMethod(string);
         if (obj.invoke(object) instanceof Number vec) {
            return vec.shortValue();
         } else {
            throw new IllegalStateException("no short " + string);
         }
      }

      public Vec3d computeVec3dAlt(EntityPositionSyncS2CPacket entityPositionSyncS2CPacket) {
         try {
            Object obj = EntityPositionSyncS2CPacket.class.getMethod("values").invoke(entityPositionSyncS2CPacket);
            if (obj.getClass().getMethod("position").invoke(obj) instanceof Vec3d vec) {
               return vec;
            }
         } catch (Throwable entityPositionSyncS2CPacket2) {
         }

         return null;
      }
   }

   public static final class Part2 {
      public final Packet<?> packet;
      public final long longVal;

      public Part2(Packet<?> packet, long l) {
         this.packet = packet;
         this.longVal = l;
      }
   }
}
