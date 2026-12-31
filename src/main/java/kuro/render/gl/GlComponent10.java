package kuro.render.gl;

import it.unimi.dsi.fastutil.ints.IntList;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.util.Optional;
import kuro.render.gui.GuiComponent12;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.network.packet.s2c.play.EntitiesDestroyS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityVelocityUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ExplosionS2CPacket;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Hand;
import net.minecraft.util.collection.WeightedPool;
import net.minecraft.util.math.Vec3d;

public final class GlComponent10 {
   public static int computeInt(EntityVelocityUpdateS2CPacket entityVelocityUpdateS2CPacket) {
      return entityVelocityUpdateS2CPacket == null ? -1 : entityVelocityUpdateS2CPacket.getEntityId();
   }

   public static Vec3d computeVec3d(EntityVelocityUpdateS2CPacket entityVelocityUpdateS2CPacket) {
      return entityVelocityUpdateS2CPacket == null ? Vec3d.ZERO : entityVelocityUpdateS2CPacket.getVelocity();
   }

   public static Hand computeHand(PlayerInteractEntityC2SPacket playerInteractEntityC2SPacket) {
      if (playerInteractEntityC2SPacket == null) {
         return null;
      }

      try {
         return (Hand)PlayerInteractEntityC2SPacket.class.getMethod("getHand").invoke(playerInteractEntityC2SPacket);
      } catch (Throwable err) {
         return null;
      }
   }

   public static int computeInt(PlayerInteractEntityC2SPacket playerInteractEntityC2SPacket) {
      if (playerInteractEntityC2SPacket == null) {
         return -1;
      }

      try {
         Field field = PlayerInteractEntityC2SPacket.class.getDeclaredField("entityId");
         field.setAccessible(true);
         return field.getInt(playerInteractEntityC2SPacket);
      } catch (Throwable err) {
         return -1;
      }
   }

   public static void apply(Entity entity, Hand hand, Vec3d vec3d, boolean bl) {
      if (entity != null && MinecraftClient.getInstance().player != null) {
         if (vec3d != null && !vec3d.equals(Vec3d.ZERO)) {
            GuiComponent12.apply(PlayerInteractEntityC2SPacket.interactAt(entity, bl, hand, vec3d));
         } else {
            GuiComponent12.apply(PlayerInteractEntityC2SPacket.interact(entity, bl, hand));
         }
      }
   }

   public static void apply(Hand hand) {
      try {
         Class cls = Class.forName("net.minecraft.network.protocol.game.ServerboundPunchPacket");
         if (cls.getField("INSTANCE").get(null) instanceof Packet packet2) {
            GuiComponent12.apply(packet2);
            return;
         }
      } catch (Throwable err) {
      }

      try {
         GuiComponent12.apply(new HandSwingC2SPacket(hand != null ? hand : Hand.MAIN_HAND));
      } catch (Throwable err2) {
      }
   }

   public static Hand computeHand(PlayerInteractItemC2SPacket playerInteractItemC2SPacket) {
      if (playerInteractItemC2SPacket == null) {
         return Hand.MAIN_HAND;
      }

      try {
         return playerInteractItemC2SPacket.getHand();
      } catch (LinkageError linkageError) {
         try {
            if (PlayerInteractItemC2SPacket.class.getMethod("hand").invoke(playerInteractItemC2SPacket) instanceof Hand hand2) {
               return hand2;
            }
         } catch (Throwable err) {
         }

         return Hand.MAIN_HAND;
      }
   }

   public static int computeInt(PlayerInteractItemC2SPacket playerInteractItemC2SPacket, int i) {
      if (playerInteractItemC2SPacket == null) {
         return i;
      }

      try {
         return playerInteractItemC2SPacket.getSequence();
      } catch (LinkageError linkageError) {
         try {
            if (PlayerInteractItemC2SPacket.class.getMethod("sequence").invoke(playerInteractItemC2SPacket) instanceof Integer numObj) {
               return numObj;
            }
         } catch (Throwable err) {
         }

         return i;
      }
   }

   public static IntList computeIntList(Object object) {
      if (object == null) {
         return null;
      }

      try {
         if (object instanceof EntitiesDestroyS2CPacket entitiesDestroyS2CPacket) {
            return entitiesDestroyS2CPacket.getEntityIds();
         }
      } catch (LinkageError linkageError) {
      }

      try {
         if (Class.forName("net.minecraft.network.protocol.game.ClientboundRemoveEntitiesPacket").getMethod("entityIds").invoke(object) instanceof IntList intList
            )
          {
            return intList;
         }
      } catch (Throwable err) {
      }

      return null;
   }

   public static ExplosionS2CPacket computeExplosionS2CPacket(ExplosionS2CPacket explosionS2CPacket, Vec3d vec3d) {
      if (explosionS2CPacket != null && vec3d != null) {
         Vec3d vec;
         float fVal;
         int num;
         ParticleEffect particleEffect;
         RegistryEntry registryEntry;
         WeightedPool weightedPool;
         try {
            vec = explosionS2CPacket.center();
            fVal = explosionS2CPacket.radius();
            num = explosionS2CPacket.blockCount();
            particleEffect = explosionS2CPacket.explosionParticle();
            registryEntry = explosionS2CPacket.explosionSound();
            weightedPool = explosionS2CPacket.blockParticles();
         } catch (LinkageError linkageError) {
            return null;
         }

         Optional opt = Optional.of(vec3d);

         try {
            for (Constructor constructor : ExplosionS2CPacket.class.getConstructors()) {
               Class[] clsArr = constructor.getParameterTypes();
               if (clsArr.length == 8 && clsArr[7] == boolean.class) {
                  boolean flag = true;

                  try {
                     if (ExplosionS2CPacket.class.getMethod("playSound").invoke(explosionS2CPacket) instanceof Boolean flagObj) {
                        flag = flagObj;
                     }
                  } catch (Throwable err) {
                  }

                  if (constructor.newInstance(vec, fVal, num, opt, particleEffect, registryEntry, weightedPool, flag) instanceof ExplosionS2CPacket explosionS2CPacket2) {
                     return explosionS2CPacket2;
                  }
               }
            }
         } catch (Throwable err2) {
         }

         try {
            return new ExplosionS2CPacket(vec, fVal, num, opt, particleEffect, registryEntry, weightedPool);
         } catch (Throwable err3) {
            return null;
         }
      } else {
         return null;
      }
   }
}
