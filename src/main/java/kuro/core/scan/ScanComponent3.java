package kuro.core.scan;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.BlockBreakingProgressS2CPacket;
import net.minecraft.network.packet.s2c.play.BlockEventS2CPacket;
import net.minecraft.network.packet.s2c.play.DamageTiltS2CPacket;
import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.network.packet.s2c.play.PlaySoundFromEntityS2CPacket;
import net.minecraft.network.packet.s2c.play.PlaySoundS2CPacket;
import net.minecraft.registry.Registries;
import net.minecraft.sound.SoundEvent;
import net.minecraft.world.World;

public final class ScanComponent3 {
   public static ScanComponent3.Entry compute(String string) {
      String str = OpenModule.formatText(string);
      if (str != null) {
         return new ScanComponent3.Entry(OpenModule.Mode.REF, str);
      }

      str = OpenModule.formatTextMain(string);
      if (str != null) {
         return new ScanComponent3.Entry(OpenModule.Mode.REFAlt, str);
      }

      str = OpenModule.formatTextAlt(string);
      return str == null ? null : new ScanComponent3.Entry(OpenModule.Mode.REFNext, str);
   }

   public static boolean matches(Packet<?> packet) {
      return compute(packet) != null;
   }

   public static OpenModule.Mode compute(Packet<?> packet) {
      ScanComponent3.Entry mapEntry = null;
      if (packet instanceof PlaySoundS2CPacket playSoundS2CPacket) {
         mapEntry = compute(String.valueOf(Registries.SOUND_EVENT.getId((SoundEvent)playSoundS2CPacket.getSound().value())));
      } else if (packet instanceof PlaySoundFromEntityS2CPacket playSoundFromEntityS2CPacket) {
         mapEntry = compute(String.valueOf(Registries.SOUND_EVENT.getId((SoundEvent)playSoundFromEntityS2CPacket.getSound().value())));
      }

      if (mapEntry != null) {
         return mapEntry.ref;
      }

      if (!(packet instanceof BlockBreakingProgressS2CPacket blockBreakingProgressS2CPacket)) {
         if (packet instanceof EntitySpawnS2CPacket entitySpawnS2CPacket) {
            return OpenModule.formatTextNext(String.valueOf(Registries.ENTITY_TYPE.getId(entitySpawnS2CPacket.getEntityType()))) != null ? OpenModule.Mode.REFMain : null;
         } else if (packet instanceof BlockEventS2CPacket blockEventS2CPacket) {
            return OpenModule.formatText(String.valueOf(Registries.BLOCK.getId(blockEventS2CPacket.getBlock())), blockEventS2CPacket.getType(), blockEventS2CPacket.getData()) != null
               ? OpenModule.Mode.REFSub
               : null;
         } else if (packet instanceof EntityStatusS2CPacket entityStatusS2CPacket) {
            return formatText(entityStatusS2CPacket.getStatus()) != null ? OpenModule.Mode.REFExtra : null;
         } else {
            return packet instanceof DamageTiltS2CPacket ? OpenModule.Mode.REFExtra : null;
         }
      } else {
         return blockBreakingProgressS2CPacket.getProgress() >= 0 && blockBreakingProgressS2CPacket.getProgress() <= 9 ? OpenModule.Mode.REF : null;
      }
   }

   public static ScanComponent3.Entry2 compute(Packet<?> packet, World world, PlayerEntity playerEntity) {
      if (packet instanceof PlaySoundS2CPacket playSoundS2CPacket) {
         ScanComponent3.Entry mapEntry = compute(String.valueOf(Registries.SOUND_EVENT.getId((SoundEvent)playSoundS2CPacket.getSound().value())));
         return mapEntry == null
            ? null
            : new ScanComponent3.Entry2(mapEntry.ref, mapEntry.text, playSoundS2CPacket.getX(), playSoundS2CPacket.getY(), playSoundS2CPacket.getZ(), "Sound location; actor unconfirmed");
      } else if (packet instanceof PlaySoundFromEntityS2CPacket playSoundFromEntityS2CPacket) {
         ScanComponent3.Entry mapEntry2 = compute(String.valueOf(Registries.SOUND_EVENT.getId((SoundEvent)playSoundFromEntityS2CPacket.getSound().value())));
         Entity entity2 = world == null ? null : world.getEntityById(playSoundFromEntityS2CPacket.getEntityId());
         return mapEntry2 != null && entity2 != null && !matches(entity2, playerEntity)
            ? new ScanComponent3.Entry2(
               mapEntry2.ref,
               mapEntry2.text,
               entity2.getX(),
               entity2.getY(),
               entity2.getZ(),
               entity2 instanceof PlayerEntity ? "Entity sound at received player position" : "Entity sound; player unconfirmed"
            )
            : null;
      } else if (packet instanceof BlockBreakingProgressS2CPacket blockBreakingProgressS2CPacket) {
         if (blockBreakingProgressS2CPacket.getProgress() >= 0 && blockBreakingProgressS2CPacket.getProgress() <= 9 && (playerEntity == null || blockBreakingProgressS2CPacket.getEntityId() != playerEntity.getId())) {
            Entity entity3 = world == null ? null : world.getEntityById(blockBreakingProgressS2CPacket.getEntityId());
            String str = entity3 instanceof PlayerEntity ? "Block breaking · " + entity3.getName().getString() : "Block-breaking event";
            return new ScanComponent3.Entry2(
               OpenModule.Mode.REF,
               str,
               blockBreakingProgressS2CPacket.getPos().getX() + 0.5,
               blockBreakingProgressS2CPacket.getPos().getY(),
               blockBreakingProgressS2CPacket.getPos().getZ() + 0.5,
               entity3 instanceof PlayerEntity ? "Breaking block; received player ID" : "Breaking block; actor unconfirmed"
            );
         } else {
            return null;
         }
      } else if (!(packet instanceof EntitySpawnS2CPacket entitySpawnS2CPacket)) {
         if (packet instanceof BlockEventS2CPacket blockEventS2CPacket) {
            String str2 = OpenModule.formatText(String.valueOf(Registries.BLOCK.getId(blockEventS2CPacket.getBlock())), blockEventS2CPacket.getType(), blockEventS2CPacket.getData());
            return str2 == null
               ? null
               : new ScanComponent3.Entry2(
                  OpenModule.Mode.REFSub,
                  str2,
                  blockEventS2CPacket.getPos().getX() + 0.5,
                  blockEventS2CPacket.getPos().getY(),
                  blockEventS2CPacket.getPos().getZ() + 0.5,
                  "Storage viewer update; actor unconfirmed"
               );
         } else if (packet instanceof EntityStatusS2CPacket entityStatusS2CPacket) {
            String str3 = formatText(entityStatusS2CPacket.getStatus());
            Entity entity4 = world == null ? null : entityStatusS2CPacket.getEntity(world);
            return str3 == null ? null : compute(str3, entity4, playerEntity);
         } else {
            return packet instanceof DamageTiltS2CPacket damageTiltS2CPacket
               ? compute("Player hurt", world == null ? null : world.getEntityById(damageTiltS2CPacket.id()), playerEntity)
               : null;
         }
      } else {
         String str4 = OpenModule.formatTextNext(String.valueOf(Registries.ENTITY_TYPE.getId(entitySpawnS2CPacket.getEntityType())));
         if (str4 != null && (playerEntity == null || entitySpawnS2CPacket.getEntityData() == 0 || entitySpawnS2CPacket.getEntityData() != playerEntity.getId())) {
            Entity entity5 = world != null && entitySpawnS2CPacket.getEntityData() != 0 ? world.getEntityById(entitySpawnS2CPacket.getEntityData()) : null;
            if (entity5 instanceof PlayerEntity) {
               str4 = str4 + " · " + entity5.getName().getString();
            }

            return new ScanComponent3.Entry2(
               OpenModule.Mode.REFMain,
               str4,
               entitySpawnS2CPacket.getX(),
               entitySpawnS2CPacket.getY(),
               entitySpawnS2CPacket.getZ(),
               entity5 instanceof PlayerEntity ? "Projectile point; received owner ID" : "Projectile point; thrower unconfirmed"
            );
         } else {
            return null;
         }
      }
   }

   public static boolean matches(Entity entity, PlayerEntity playerEntity) {
      return playerEntity != null && (entity == playerEntity || entity.getId() == playerEntity.getId());
   }

   public static ScanComponent3.Entry2 compute(String string, Entity entity, PlayerEntity playerEntity) {
      return entity instanceof PlayerEntity && !matches(entity, playerEntity)
         ? new ScanComponent3.Entry2(
            OpenModule.Mode.REFExtra,
            string + " · " + entity.getName().getString(),
            entity.getX(),
            entity.getY(),
            entity.getZ(),
            "Player event at received player position"
         )
         : null;
   }

   public static String formatText(byte b) {
      return switch (b) {
         case 3 -> "Player death";
         case 9 -> "Finished using item";
         case 35 -> "Totem use";
         case 47, 48, 49, 50, 51, 52 -> "Equipment break";
         default -> null;
      };
   }

   public record Entry(OpenModule.Mode ref, String text) {

      public OpenModule.Mode refAlt() {
         return this.ref;
      }

      public String textAlt() {
         return this.text;
      }
   }

   public record Entry2(OpenModule.Mode ref, String text, double value, double valueAlt, double valueNext, String textAlt) {

      public OpenModule.Mode refAlt() {
         return this.ref;
      }

      public String textAltAlt() {
         return this.text;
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

      public String getText() {
         return this.textAlt;
      }
   }
}
