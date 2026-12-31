package kuro.module.combat;

import com.mojang.authlib.GameProfile;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.regex.Pattern;
import kuro.core.cfg.CfgComponent2;
import kuro.core.cfg.CfgComponent9;
import kuro.core.world.WorldComponent3;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.PlayerListS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerRemoveS2CPacket;
import net.minecraft.util.Formatting;

public class AntiBotModule extends RegistryComponent4 {
   public static AntiBotModule ref;
   public static final MinecraftClient MC = MinecraftClient.getInstance();
   public static final Pattern PATTERN = Pattern.compile("^[a-zA-Z0-9_]{2,16}$");
   public final WorldComponent3<AntiBotModule.Mode> refAlt = new WorldComponent3<>("Mode", "Detection mode.", AntiBotModule.Mode.REF);
   public final WorldComponent8 refNext = new WorldComponent8("Tablist Check", "Checks if the target is in the player list.", true);
   public final WorldComponent8 refMain = new WorldComponent8("Valid Name", "Checks if the name matches legal vanilla characters.", true);
   public final WorldComponent8 refSub = new WorldComponent8("Name Syntax", "Checks if entity name starts with NPC syntax.", true);
   public final WorldComponent8 refExtra = new WorldComponent8("Profile Check", "Checks for valid skin textures and profile properties.", true);
   public final WorldComponent8 refCore = new WorldComponent8("Watchdog Check", "Detects Hypixel Watchdog bot behavior.", true);
   public final WorldComponent8 refAux = new WorldComponent8("Latency", "Checks if the player ping is valid.", false);
   public final WorldComponent8 ref_8 = new WorldComponent8("Air Check", "Checks for impossible air hovering.", false);
   public final WorldComponent8 ref_9 = new WorldComponent8("Scale", "Checks if entity dimensions match standard scaling.", true);
   public final WorldComponent8 ref_10 = new WorldComponent8("Check Monsters", "Applies bot filtering to aggressive mobs.", false);
   public final WorldComponent8 ref_11 = new WorldComponent8("Check Animals", "Applies bot filtering to passive mobs.", false);
   public final WorldComponent8 ref_12 = new WorldComponent8("Check All Mobs", "Applies bot filtering universally to all mobs.", false);
   public final WorldComponent8 ref_13 = new WorldComponent8("Entity Age Check", "Checks non-player entity lifetimes.", false);
   public final WorldComponent8 ref_14 = new WorldComponent8("Invalid Movement", "Checks for zero velocity rotation hacks.", true);
   public static final Set<UUID> SET = new HashSet<>();
   public static final Set<UUID> SETAlt = new HashSet<>();
   public final Map<UUID, AntiBotModule.Part> map = new HashMap<>();
   public final Map<UUID, AntiBotModule.Part2> mapAlt = new HashMap<>();
   public final Set<UUID> set = new HashSet<>();
   public final Set<UUID> setAlt = new HashSet<>();

   public AntiBotModule() {
      super("AntiBot", "Ignores fake bots spawned by servers", RegistryMode.REF);
      ref = this;
      this.apply(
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
         this.ref_12,
         this.ref_13,
         this.ref_14
      );
   }

   @Override
   public void update() {
      this.updateNext();
   }

   @Override
   public void updateAlt() {
      this.updateNext();
   }

   public void updateNext() {
      SETAlt.clear();
      SET.clear();
      this.map.clear();
      this.mapAlt.clear();
      this.set.clear();
      this.setAlt.clear();
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (this.check_36() && MC.player != null && MC.world != null) {
         if (this.refAlt.getEnum() == AntiBotModule.Mode.REFAlt) {
            if (MC.getNetworkHandler() != null) {
               this.setAlt.clear();

               for (PlayerListEntry playerListEntry2 : MC.getNetworkHandler().getListedPlayerListEntries()) {
                  this.setAlt.add(playerListEntry2.getProfile().id());
               }

               for (PlayerEntity player2 : MC.world.getPlayers()) {
                  if (player2 != MC.player) {
                     UUID uUID2 = player2.getUuid();
                     GameProfile gameProfile2 = player2.getGameProfile();
                     boolean flag2 = !this.setAlt.contains(gameProfile2.id());
                     boolean flag3 = gameProfile2.properties().get("textures").isEmpty();
                     boolean flag4 = this.matchesSub(player2);
                     if (!flag2 && (!flag3 || !this.refCore.getBoolean()) && !flag4) {
                        SETAlt.remove(uUID2);
                     } else {
                        SETAlt.add(uUID2);
                     }
                  }
               }
            }
         } else if (this.refAlt.getEnum() == AntiBotModule.Mode.REFNext) {
            for (PlayerEntity player3 : MC.world.getPlayers()) {
               if (player3 != MC.player) {
                  UUID uUID3 = player3.getUuid();
                  if (MC.getNetworkHandler() != null && MC.getNetworkHandler().getPlayerListEntry(uUID3) == null) {
                     SETAlt.add(uUID3);
                  } else if (this.matchesAlt(player3) && player3.age < 30) {
                     SETAlt.add(uUID3);
                  }
               }
            }
         } else if (this.refAlt.getEnum() == AntiBotModule.Mode.REFMain) {
            if (!SET.isEmpty()) {
               for (PlayerEntity player4 : MC.world.getPlayers()) {
                  UUID uUID4 = player4.getUuid();
                  if (SET.contains(uUID4)) {
                     AntiBotModule.Part2 part2 = this.mapAlt.computeIfAbsent(uUID4, uUID -> new AntiBotModule.Part2());
                     if (!this.matches(player4)) {
                        part2.list = this.computeList(player4);
                        part2.flag = true;
                     }

                     if (part2.flag) {
                        part2.count++;
                        if (part2.count >= 2) {
                           if ((this.matches(player4) || this.matches(player4, part2.list)) && player4.getGameProfile().properties().isEmpty()) {
                              SETAlt.add(uUID4);
                           }

                           SET.remove(uUID4);
                           this.mapAlt.remove(uUID4);
                        }
                     }
                  }
               }
            }
         } else if (this.refAlt.getEnum() == AntiBotModule.Mode.REFSub) {
            for (PlayerEntity player5 : MC.world.getPlayers()) {
               if (player5 != MC.player) {
                  UUID uUID5 = player5.getUuid();
                  if (player5.hurtTime > 0) {
                     this.set.add(uUID5);
                  }

                  if (this.set.contains(uUID5)) {
                     SETAlt.remove(uUID5);
                     this.map.remove(uUID5);
                  } else {
                     float fVal = player5.getYaw();
                     AntiBotModule.Part part = this.map.computeIfAbsent(uUID5, uUID -> new AntiBotModule.Part(fVal));
                     if (Math.abs(fVal - part.amount) > 1.0F) {
                        part.count++;
                        part.countAlt = 0;
                     } else {
                        part.countAlt++;
                     }

                     part.amount = fVal;
                     if (part.countAlt >= 20) {
                        SETAlt.remove(uUID5);
                        this.map.remove(uUID5);
                     } else if (part.count >= 150) {
                        SETAlt.add(uUID5);
                        this.map.remove(uUID5);
                     }
                  }
               }
            }
         }
      }
   }

   @KuroEvent6
   public void apply(CfgComponent2 arg) {
      if (this.check_36() && MC.player != null && MC.getNetworkHandler() != null) {
         Packet packet2 = arg.getPacket();
         if (this.refAlt.getEnum() == AntiBotModule.Mode.REFMain) {
            if (packet2 instanceof PlayerListS2CPacket playerListS2CPacket) {
               for (net.minecraft.network.packet.s2c.play.PlayerListS2CPacket.Entry mapEntry : playerListS2CPacket.getPlayerAdditionEntries()) {
                  GameProfile gameProfile2 = mapEntry.profile();
                  if (gameProfile2 != null && mapEntry.latency() >= 2 && gameProfile2.properties().isEmpty() && !this.matches(gameProfile2)) {
                     if (this.matchesAlt(gameProfile2)) {
                        SETAlt.add(mapEntry.profileId());
                     } else {
                        SET.add(mapEntry.profileId());
                     }
                  }
               }
            } else if (packet2 instanceof PlayerRemoveS2CPacket playerRemoveS2CPacket) {
               for (UUID uUID2 : playerRemoveS2CPacket.profileIds()) {
                  SET.remove(uUID2);
                  SETAlt.remove(uUID2);
                  this.mapAlt.remove(uUID2);
               }
            }
         }
      }
   }

   public boolean matchesSub(PlayerEntity playerEntity) {
      if (MC.player == null) {
         return false;
      }

      double dVal = Math.abs(playerEntity.getX() - MC.player.getX());
      double dVal2 = Math.abs(playerEntity.getZ() - MC.player.getZ());
      double dVal3 = playerEntity.getY() - MC.player.getY();
      return dVal < 5.0 && dVal2 < 5.0 && dVal3 >= 1.5 && dVal3 <= 5.0 && !playerEntity.isOnGround() && playerEntity.getVelocity().getY() == 0.0;
   }

   public boolean matchesAlt(PlayerEntity playerEntity) {
      if (MC.player == null) {
         return false;
      }

      double dVal = playerEntity.getX() - MC.player.getX();
      double dVal2 = playerEntity.getZ() - MC.player.getZ();
      double dVal3 = dVal * dVal + dVal2 * dVal2;
      return dVal3 > 0.5 && dVal3 < 16.0 && !MC.player.canSee(playerEntity);
   }

   public boolean matches(GameProfile gameProfile) {
      if (MC.getNetworkHandler() == null) {
         return true;
      }

      int num = 0;

      for (PlayerListEntry playerListEntry2 : MC.getNetworkHandler().getListedPlayerListEntries()) {
         if (playerListEntry2.getProfile().name().equals(gameProfile.name()) && playerListEntry2.getProfile().id().equals(gameProfile.id())) {
            if (++num > 1) {
               return false;
            }
         }
      }

      return num == 1;
   }

   public boolean matchesAlt(GameProfile gameProfile) {
      if (MC.getNetworkHandler() == null) {
         return false;
      }

      int num = 0;

      for (PlayerListEntry playerListEntry2 : MC.getNetworkHandler().getListedPlayerListEntries()) {
         if (playerListEntry2.getProfile().name().equals(gameProfile.name()) && !playerListEntry2.getProfile().id().equals(gameProfile.id())) {
            if (++num > 1) {
               return false;
            }
         }
      }

      return num == 1;
   }

   public boolean matches(PlayerEntity playerEntity) {
      return this.matches(playerEntity.getEquippedStack(EquipmentSlot.HEAD))
         && this.matches(playerEntity.getEquippedStack(EquipmentSlot.CHEST))
         && this.matches(playerEntity.getEquippedStack(EquipmentSlot.LEGS))
         && this.matches(playerEntity.getEquippedStack(EquipmentSlot.FEET));
   }

   public boolean matches(ItemStack itemStack) {
      return itemStack.contains(DataComponentTypes.EQUIPPABLE) && itemStack.hasEnchantments();
   }

   public boolean matches(PlayerEntity playerEntity, List<ItemStack> list) {
      if (list == null || list.size() < 4) {
         return true;
      } else if (!((ItemStack)list.get(0)).equals(playerEntity.getEquippedStack(EquipmentSlot.HEAD))) {
         return true;
      } else if (!((ItemStack)list.get(1)).equals(playerEntity.getEquippedStack(EquipmentSlot.CHEST))) {
         return true;
      } else {
         return !((ItemStack)list.get(2)).equals(playerEntity.getEquippedStack(EquipmentSlot.LEGS))
            ? true
            : !((ItemStack)list.get(3)).equals(playerEntity.getEquippedStack(EquipmentSlot.FEET));
      }
   }

   public List<ItemStack> computeList(LivingEntity livingEntity) {
      ArrayList list2 = new ArrayList(4);
      list2.add(livingEntity.getEquippedStack(EquipmentSlot.HEAD));
      list2.add(livingEntity.getEquippedStack(EquipmentSlot.CHEST));
      list2.add(livingEntity.getEquippedStack(EquipmentSlot.LEGS));
      list2.add(livingEntity.getEquippedStack(EquipmentSlot.FEET));
      return list2;
   }

   public static boolean matches(LivingEntity livingEntity) {
      if (ref == null || !ref.check_36()) {
         return false;
      } else if (livingEntity == null) {
         return true;
      } else if (livingEntity == MC.player) {
         return false;
      } else if (SETAlt.contains(livingEntity.getUuid())) {
         return true;
      } else {
         return livingEntity instanceof PlayerEntity player2 ? ref.matchesNext(player2) : ref.matchesNext(livingEntity);
      }
   }

   public boolean matchesNext(PlayerEntity playerEntity) {
      if (MC.getNetworkHandler() == null) {
         return false;
      }

      PlayerListEntry playerListEntry2 = MC.getNetworkHandler().getPlayerListEntry(playerEntity.getUuid());
      if (!this.refNext.getBoolean() || playerListEntry2 != null && MC.getNetworkHandler().getListedPlayerListEntries().contains(playerListEntry2)) {
         if (this.ref_8.getBoolean()
            && playerEntity.age > 20
            && !playerEntity.isOnGround()
            && !playerEntity.hasVehicle()
            && playerEntity.fallDistance == 0.0
            && playerEntity.getVelocity().getY() == 0.0) {
            return true;
         }

         if (this.refAux.getBoolean() && playerListEntry2 != null && playerListEntry2.getLatency() < 0) {
            return true;
         }

         if (this.ref_9.getBoolean() && MC.player != null && playerEntity.getScale() != MC.player.getScale()) {
            return true;
         }

         String str = playerEntity.getGameProfile().name();
         if (!this.refMain.getBoolean() || str != null && PATTERN.matcher(str).matches() && !str.contains("NPC")) {
            if (this.refSub.getBoolean()) {
               if (str != null && (str.startsWith("[NPC]") || str.startsWith("CITIZEN"))) {
                  return true;
               }

               if (playerListEntry2 != null && playerListEntry2.getDisplayName() != null) {
                  String str2 = Formatting.strip(playerListEntry2.getDisplayName().getString());
                  if (str2.startsWith("[NPC]") || str2.startsWith("NPC") || str2.startsWith("CITIZEN")) {
                     return true;
                  }
               }
            }

            return this.refExtra.getBoolean() && playerEntity.getGameProfile().properties().get("textures").isEmpty()
               ? true
               : this.refCore.getBoolean() && this.matchesSub(playerEntity);
         } else {
            return true;
         }
      } else {
         return true;
      }
   }

   public boolean matchesNext(LivingEntity livingEntity) {
      if (!this.matchesAlt(livingEntity)) {
         return false;
      } else if (this.ref_13.getBoolean() && livingEntity.age < 5) {
         return true;
      } else {
         return this.ref_14.getBoolean()
               && livingEntity.age > 100
               && livingEntity.getVelocity().lengthSquared() < 1.0E-4
               && livingEntity.getRotationVector().equals(livingEntity.getRotationVec(1.0F))
            ? true
            : livingEntity.isDead() || livingEntity.getHealth() <= 0.0F;
      }
   }

   public boolean matchesAlt(LivingEntity livingEntity) {
      if (livingEntity instanceof HostileEntity) {
         return this.ref_10.getBoolean();
      } else {
         return livingEntity instanceof AnimalEntity ? this.ref_11.getBoolean() : this.ref_12.getBoolean();
      }
   }

   public static boolean matches(PlayerListEntry playerListEntry) {
      if (ref == null || !ref.check_36()) {
         return false;
      } else if (playerListEntry == null) {
         return true;
      } else if (!ref.refNext.getBoolean() || MC.getNetworkHandler() != null && MC.getNetworkHandler().getListedPlayerListEntries().contains(playerListEntry)) {
         return ref.refSub.getBoolean() && matches(playerListEntry, "[NPC]")
            ? true
            : ref.refMain.getBoolean() && !PATTERN.matcher(playerListEntry.getProfile().name()).matches();
      } else {
         return true;
      }
   }

   public static boolean matchesMain(PlayerEntity playerEntity) {
      return ref != null && ref.matches(playerEntity);
   }

   public static boolean matches(PlayerListEntry playerListEntry, String string) {
      return playerListEntry.getDisplayName() != null && Formatting.strip(playerListEntry.getDisplayName().getString()).startsWith(string);
   }

   public enum Mode {
      REF,
      REFAlt,
      REFNext,
      REFMain,
      REFSub;
   }

   public static final class Part {
      public float amount;
      public int count = 0;
      public int countAlt = 0;

      public Part(float f) {
         this.amount = f;
      }
   }

   public static final class Part2 {
      public int count = 0;
      public boolean flag = false;
      public List<ItemStack> list = null;
   }
}
