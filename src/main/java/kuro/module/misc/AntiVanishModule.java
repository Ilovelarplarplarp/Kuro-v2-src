package kuro.module.misc;

import com.mojang.brigadier.suggestion.Suggestion;
import java.lang.reflect.Method;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.ByteBuffer;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.TreeMap;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kuro.core.cfg.CfgComponent13;
import kuro.core.cfg.CfgComponent2;
import kuro.core.cfg.CfgComponent9;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent12;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.module.client.ClickGUIModule;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.draw.DrawComponent9;
import kuro.render.gui.GuiComponent18;
import kuro.render.gui.GuiComponent27;
import kuro.ui.notify.NotifyComponent;
import kuro.ui.screen.RegionmapModule;
import kuro.ui.widget.WidgetComponent;
import kuro.ui.widget.WidgetComponent4;
import kuro.ui.widget.WidgetComponent6;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.texture.GlTexture;
import net.minecraft.client.texture.TextureManager;
import net.minecraft.entity.player.SkinTextures;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.RequestCommandCompletionsC2SPacket;
import net.minecraft.network.packet.s2c.play.BundleS2CPacket;
import net.minecraft.network.packet.s2c.play.CommandSuggestionsS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerListS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerRemoveS2CPacket;
import net.minecraft.network.packet.s2c.play.TeamS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerListS2CPacket.Action;
import net.minecraft.scoreboard.Team;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;
import net.minecraft.world.GameMode;
import org.lwjgl.nanovg.NanoVG;
import org.lwjgl.nanovg.NanoVGGL3;
import org.lwjgl.system.MemoryUtil;

public final class AntiVanishModule extends RegistryComponent4 {
   public final WorldComponent8 ref = new WorldComponent8("Chat Alert", true);
   public final WorldComponent8 refAlt = new WorldComponent8("Screen Alert", true);
   public final WorldComponent8 refNext = new WorldComponent8("Guardian Sound", true);
   public final WorldComponent8 refMain = new WorldComponent8("Guardian Skin", "Render Elder Guardian curse overlay using the detected player's skin", true);
   public final WorldComponent10 refSub = new WorldComponent10(
         "Nearby Range", "Distance in blocks to trigger Guardian alert on nearby players/staff", 70.0, 5.0, 120.0, 5.0
      )
      .computeAlt(" m");
   public final WorldComponent8 refExtra = new WorldComponent8("Staff HUD", true);
   public final WorldComponent8 refCore = new WorldComponent8("Team Detection", true);
   public final WorldComponent8 refAux = new WorldComponent8("VoiceChat Check", "Detect vanished players/staff via Simple Voice Chat (~70m)", true);
   public final WorldComponent8 ref_8 = new WorldComponent8("Msg Probe", "Request /minecraft:msg completions to check for staff missing from tab", true);
   public final WorldComponent12 ref_9 = new WorldComponent12(
      "Position", "Screen corner for the Staff HUD", "Top-Left", List.of("Top-Left", "Top-Right", "Bottom-Left", "Bottom-Right")
   );
   public final WorldComponent10 ref_10 = new WorldComponent10("Scale", "HUD scale multiplier", 1.0, 0.5, 2.5, 0.05).computeAlt("x");
   public final WorldComponent10 ref_11 = new WorldComponent10("Margin X", "Horizontal distance from screen edge", 8.0, 0.0, 200.0, 2.0).computeAlt(" px");
   public final WorldComponent10 ref_12 = new WorldComponent10("Margin Y", "Vertical distance from screen edge", 40.0, 0.0, 200.0, 2.0).computeAlt(" px");
   public final WorldComponent10 ref_13 = new WorldComponent10("Opacity", "Card background opacity", 0.9, 0.3, 1.0, 0.05);
   public static final Pattern PATTERN = Pattern.compile(
      "(?<![a-z0-9])(co[-.\\s]?owner|owner|manager|mgmt|director|head[-.\\s]?admin|sr[-.\\s]?admin|admin(?:istrator)?|lead[-.\\s]?dev|dev(?:eloper)?|head[-.\\s]?mod|sr[-.\\s]?mod|senior[-.\\s]?mod|jr[-.\\s]?mod|trial[-.\\s]?mod|t[-.\\s]?mod|mod(?:erator)?|sr[-.\\s]?helper|senior[-.\\s]?helper|trial[-.\\s]?helper|helper|support|staff)(?![a-z0-9])",
      2
   );
   public static final Pattern PATTERNAlt = Pattern.compile("^(\\d{2})-(.+)-false$");
   public static final String[] TEXTARRAY = new String[]{"Owner", "Manager", "Admin", "Dev", "Sr.Mod", "Mod", "Trial Mod", "Sr.Helper", "Helper"};
   public static final String TEXT = "ᴀʙᴄᴅᴇꜰɢʜɪᴊᴋʟᴍɴᴏᴘǫʀꜱᴛᴜᴠᴡxʏᴢ";
   public static final String TEXTAlt = "abcdefghijklmnopqrstuvwxyz";
   public static final Set<String> SET = Set.of(
      "fluffymaster07",
      "archivepedro",
      "munkerlich",
      "frenk_btw",
      "napooo_",
      "auzzitech",
      "cryptodaveyt",
      "w1zox_",
      "zeef69",
      "showered",
      "captainmoose35",
      "bobisfound",
      "noahvdaa",
      "0gsummer",
      "lzouzmp5",
      "pastagamer08",
      "u_vv",
      "owen1212055",
      "splaterd",
      "fallerfly",
      "bloodspulse",
      "_chaon",
      "dough4",
      "evify"
   );
   public static final HttpClient HTTPCLIENT = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(4L)).build();
   public final Queue<Packet<?>> queue = new ConcurrentLinkedQueue<>();
   public final Map<UUID, String> map = new HashMap<>();
   public final Map<String, UUID> mapAlt = new HashMap<>();
   public final Map<String, String> mapNext = new HashMap<>();
   public final Map<String, AntiVanishModule.Part> mapMain = new TreeMap<>();
   public final Map<String, byte[]> mapSub = new ConcurrentHashMap<>();
   public final Map<String, Integer> mapExtra = new HashMap<>();
   public final Map<Integer, Integer> mapCore = new HashMap<>();
   public final Set<String> set = ConcurrentHashMap.newKeySet();
   public ClientPlayNetworkHandler clientPlayNetworkHandler;
   public int count;
   public int countAlt = 31000;
   public int countNext = -1;
   public long longVal;
   public long longValAlt = 0L;
   public AntiVanishModule.Part ref_14 = null;
   public final Map<UUID, Long> mapAux = new HashMap<>();
   public static boolean flag;
   public static boolean flagAlt;
   public static Method method;
   public static Method methodAlt;
   public static Method methodNext;
   public static Method methodMain;
   public static Method methodSub;
   public static Method methodExtra;

   public AntiVanishModule() {
      super("AntiVanish", "Warns about possible vanished staff using tab, team and spectator signals", RegistryMode.REFAlt);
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
         this.ref_12,
         this.ref_13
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
      this.queue.clear();
      this.map.clear();
      this.mapAlt.clear();
      this.mapNext.clear();
      this.mapMain.clear();
      this.mapAux.clear();
      this.longValAlt = 0L;
      this.ref_14 = null;
      this.clientPlayNetworkHandler = null;
      this.count = 0;
      this.countNext = -1;
   }

   @KuroEvent6
   public void apply(CfgComponent2 arg) {
      if (this.check_36() && arg.checkAlt()) {
         this.applyAlt(arg.getPacket());
      }
   }

   public void applyAlt(Packet<?> packet) {
      if (packet instanceof BundleS2CPacket bundleS2CPacket) {
         bundleS2CPacket.getPackets().forEach(this::applyAlt);
      } else if (packet instanceof PlayerListS2CPacket
         || packet instanceof PlayerRemoveS2CPacket
         || packet instanceof TeamS2CPacket
         || packet instanceof CommandSuggestionsS2CPacket) {
         this.queue.add(packet);
      }
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (this.check_36()) {
         ClientPlayNetworkHandler clientPlayNetworkHandler2 = this.mc.getNetworkHandler();
         if (clientPlayNetworkHandler2 != null && this.mc.player != null && this.mc.world != null) {
            if (this.clientPlayNetworkHandler != clientPlayNetworkHandler2) {
               this.updateNext();
               this.clientPlayNetworkHandler = clientPlayNetworkHandler2;
            }

            this.count++;
            if (this.refCore.getBoolean()) {
               for (Team team : this.mc.world.getScoreboard().getTeams()) {
                  this.applyNext(team.getName());
                  String str = formatTextAlt(team.getPrefix().getString() + " " + team.getSuffix().getString());
                  if (str == null) {
                     str = formatTextAlt(team.getName());
                  }

                  if (str != null) {
                     for (String str2 : team.getPlayerList()) {
                        this.mapNext.put(formatText(str2), str);
                     }
                  }
               }
            }

            Set set3 = this.getSet();

            for (PlayerListEntry playerListEntry : clientPlayNetworkHandler2.getPlayerList()) {
               String str3 = playerListEntry.getProfile().name();
               UUID uUID2 = playerListEntry.getProfile().id();
               this.map.put(uUID2, str3);
               this.mapAlt.put(formatText(str3), uUID2);
               String str4 = playerListEntry.getDisplayName() != null ? formatTextAlt(playerListEntry.getDisplayName().getString()) : null;
               if (str4 == null && playerListEntry.getScoreboardTeam() != null) {
                  str4 = formatTextAlt(playerListEntry.getScoreboardTeam().getPrefix().getString() + " " + playerListEntry.getScoreboardTeam().getSuffix().getString());
                  if (str4 == null) {
                     str4 = formatTextAlt(playerListEntry.getScoreboardTeam().getName());
                  }
               }

               if (str4 != null) {
                  this.mapNext.put(formatText(str3), str4);
               }

               boolean flag2 = str3.equalsIgnoreCase(this.mc.player.getName().getString());
               if (this.matches(str3)) {
                  AntiVanishModule.Part part = this.mapMain.computeIfAbsent(formatText(str3), string2 -> new AntiVanishModule.Part(str3, uUID2));
                  if (part.uUID == null) {
                     part.uUID = uUID2;
                  }

                  part.longVal = System.currentTimeMillis();
                  if (playerListEntry.getGameMode() == GameMode.SPECTATOR) {
                     this.apply(str3, uUID2, "Spectator (possible vanish)");
                  } else if (!set3.contains(formatText(str3))) {
                     this.apply(str3, uUID2, "Hidden from tab (possible vanish)");
                  }
               } else if (!flag2) {
                  if (playerListEntry.getGameMode() == GameMode.SPECTATOR) {
                     this.applyAlt(str3, uUID2, "Spectator (possible vanish)");
                  } else if (!set3.contains(formatText(str3))) {
                     this.applyAlt(str3, uUID2, "Hidden from tab (possible vanish)");
                  }
               }
            }

            Packet packet2;
            while ((packet2 = this.queue.poll()) != null) {
               this.apply(packet2);
            }

            if (this.count % 20 == 0) {
               Set set4 = this.getSet();
               HashSet set5 = new HashSet();

               for (PlayerListEntry playerListEntry2 : clientPlayNetworkHandler2.getPlayerList()) {
                  set5.add(formatText(playerListEntry2.getProfile().name()));
               }

               if (this.refCore.getBoolean()) {
                  for (String str5 : this.mapNext.keySet()) {
                     if (!set4.contains(str5) && !set5.contains(str5)) {
                        this.apply(str5, this.mapAlt.get(str5), "Team only (possible vanish)");
                     }
                  }
               }

               if (this.refAux.getBoolean()) {
                  this.apply(set4, set5);
               }

               this.mapMain.values().removeIf(argVal -> System.currentTimeMillis() - argVal.longVal > 60000L);
            }

            if (this.count % 10 == 0 && this.count >= 60) {
               for (AntiVanishModule.Part part2 : this.mapMain.values()) {
                  part2.flag = false;
                  if (part2.textAlt.startsWith("Nearby")) {
                     part2.textAlt = "Online";
                  }
               }

               double dVal = this.refSub.getDoubleMain();
               long longVal2 = System.currentTimeMillis();

               for (AbstractClientPlayerEntity abstractClientPlayerEntity : this.mc.world.getPlayers()) {
                  if (abstractClientPlayerEntity != this.mc.player) {
                     double dVal2 = this.mc.player.distanceTo(abstractClientPlayerEntity);
                     if (dVal2 <= dVal) {
                        String str6 = abstractClientPlayerEntity.getName().getString();
                        boolean flag3 = this.matches(str6) || abstractClientPlayerEntity.isInvisible() || abstractClientPlayerEntity.isSpectator();
                        if (flag3) {
                           AntiVanishModule.Part part3 = this.mapMain
                              .computeIfAbsent(formatText(str6), string2 -> new AntiVanishModule.Part(str6, abstractClientPlayerEntity.getUuid()));
                           part3.uUID = abstractClientPlayerEntity.getUuid();
                           part3.longVal = longVal2;
                           part3.flag = true;
                           part3.textAlt = "Nearby (" + Math.round(dVal2) + "m)";
                           Long longObj = this.mapAux.get(abstractClientPlayerEntity.getUuid());
                           if (longObj == null || longVal2 - longObj >= 15000L) {
                              this.mapAux.put(abstractClientPlayerEntity.getUuid(), longVal2);
                              this.apply(part3, str6 + " within " + Math.round(dVal2) + "m!");
                           }
                        }
                     }
                  }
               }
            }

            if (this.countNext != -1 && System.currentTimeMillis() - this.longVal > 5000L) {
               this.countNext = -1;
            }

            if (this.ref_8.getBoolean() && this.count >= 100 && this.count % 200 == 100 && this.countNext == -1) {
               this.countNext = this.countAlt++;
               if (this.countAlt > 45000) {
                  this.countAlt = 31000;
               }

               this.longVal = System.currentTimeMillis();
               clientPlayNetworkHandler2.sendPacket(new RequestCommandCompletionsC2SPacket(this.countNext, "/minecraft:msg "));
            }
         } else {
            this.updateNext();
         }
      }
   }

   public void applyNext(String string) {
      Matcher matcher2 = PATTERNAlt.matcher(string);
      if (matcher2.matches()) {
         int num = Integer.parseInt(matcher2.group(1));
         if (num < TEXTARRAY.length) {
            this.mapNext.put(formatText(matcher2.group(2)), TEXTARRAY[num]);
         }
      }
   }

   public void apply(Packet<?> packet) {
      if (packet instanceof TeamS2CPacket teamS2CPacket) {
         if (this.refCore.getBoolean()) {
            this.applyNext(teamS2CPacket.getTeamName());
         }
      } else if (packet instanceof PlayerListS2CPacket playerListS2CPacket) {
         for (net.minecraft.network.packet.s2c.play.PlayerListS2CPacket.Entry mapEntry : playerListS2CPacket.getEntries()) {
            UUID uUID2 = mapEntry.profileId();
            String str = mapEntry.profile() == null ? this.map.get(uUID2) : mapEntry.profile().name();
            if (str != null) {
               this.map.put(uUID2, str);
               this.mapAlt.put(formatText(str), uUID2);
               if (playerListS2CPacket.getActions().contains(Action.UPDATE_DISPLAY_NAME) && mapEntry.displayName() != null) {
                  String str2 = formatTextAlt(mapEntry.displayName().getString());
                  if (str2 != null) {
                     this.mapNext.put(formatText(str), str2);
                  }
               }

               boolean flag2 = this.mc.player != null && str.equalsIgnoreCase(this.mc.player.getName().getString());
               if (!flag2) {
                  if (playerListS2CPacket.getActions().contains(Action.UPDATE_LISTED)) {
                     if (!mapEntry.listed()) {
                        this.applyAlt(str, uUID2, "Hidden from tab (possible vanish)");
                     } else if (this.matches(str)) {
                        this.apply(str, uUID2);
                     }
                  }

                  if (playerListS2CPacket.getActions().contains(Action.UPDATE_GAME_MODE)) {
                     if (mapEntry.gameMode() == GameMode.SPECTATOR) {
                        this.applyAlt(str, uUID2, "Spectator (possible vanish)");
                     } else if (this.matches(str)
                        && this.mapMain.containsKey(formatText(str))
                        && this.mapMain.get(formatText(str)).textAlt.startsWith("Spectator")) {
                        this.apply(str, uUID2);
                     }
                  }
               }
            }
         }
      } else if (packet instanceof PlayerRemoveS2CPacket playerRemoveS2CPacket) {
         for (UUID uUID3 : playerRemoveS2CPacket.profileIds()) {
            String str3 = this.map.remove(uUID3);
            if (str3 != null && this.matches(str3)) {
               this.apply(str3, uUID3, "Left tab (logout or vanish)");
            }
         }
      } else if (packet instanceof CommandSuggestionsS2CPacket commandSuggestionsS2CPacket && commandSuggestionsS2CPacket.id() == this.countNext) {
         this.countNext = -1;
         if (!this.ref_8.getBoolean()) {
            return;
         }

         Set set3 = this.getSet();

         for (Suggestion suggestion2 : commandSuggestionsS2CPacket.getSuggestions().getList()) {
            String str4 = suggestion2.getText().trim();
            if (str4.matches("[A-Za-z0-9_]{1,16}") && this.matches(str4) && !set3.contains(formatText(str4))) {
               this.apply(str4, this.mapAlt.get(formatText(str4)), "Msg completion, absent from tab (possible vanish)");
            }
         }
      }
   }

   public void apply(String string, UUID uUID) {
      AntiVanishModule.Part part = this.mapMain.computeIfAbsent(formatText(string), string2 -> new AntiVanishModule.Part(string, uUID));
      if (part.uUID == null && uUID != null) {
         part.uUID = uUID;
      }

      part.textAlt = "Online";
      part.longVal = System.currentTimeMillis();
   }

   public Set<String> getSet() {
      HashSet set3 = new HashSet();

      for (PlayerListEntry playerListEntry : this.clientPlayNetworkHandler.getListedPlayerListEntries()) {
         set3.add(formatText(playerListEntry.getProfile().name()));
      }

      return set3;
   }

   public boolean matches(String string) {
      return string.equalsIgnoreCase(this.mc.player.getName().getString())
         ? false
         : this.mapNext.containsKey(formatText(string)) || SET.contains(formatText(string));
   }

   public void apply(Set<String> set, Set<String> set2) {
      if (!flag) {
         flag = true;

         try {
            Class cls = Class.forName("de.maxhenkel.voicechat.voice.client.ClientManager");
            Class cls2 = Class.forName("de.maxhenkel.voicechat.voice.client.ClientPlayerStateManager");
            Class cls3 = Class.forName("de.maxhenkel.voicechat.voice.common.PlayerState");
            method = cls.getMethod("getPlayerStateManager");
            methodAlt = cls2.getMethod("getPlayerStates", boolean.class);
            methodNext = cls3.getMethod("getUuid");
            methodMain = cls3.getMethod("getName");
            methodSub = cls3.getMethod("isDisconnected");
            methodExtra = cls3.getMethod("hasGroup");
            flagAlt = true;
         } catch (Throwable err) {
            flagAlt = false;
         }
      }

      if (flagAlt && this.mc.player != null) {
         try {
            Object obj = method.invoke(null);
            if (obj == null) {
               return;
            }

            if (!(methodAlt.invoke(obj, false) instanceof List list2)) {
               return;
            }

            long longVal2 = System.currentTimeMillis();
            UUID uUID2 = this.mc.player.getUuid();

            for (Object obj2 : list2) {
               if (obj2 != null) {
                  UUID uUID3 = (UUID)methodNext.invoke(obj2);
                  String str = (String)methodMain.invoke(obj2);
                  boolean flag2 = (Boolean)methodSub.invoke(obj2);
                  boolean flag3 = (Boolean)methodExtra.invoke(obj2);
                  if (uUID3 != null && str != null && !flag2 && !uUID3.equals(uUID2)) {
                     String str2 = formatText(str);
                     if (!set.contains(str2) && !set2.contains(str2)) {
                        AntiVanishModule.Part part = this.mapMain.computeIfAbsent(str2, string2 -> new AntiVanishModule.Part(str, uUID3));
                        if (part.uUID == null) {
                           part.uUID = uUID3;
                        }

                        part.longVal = longVal2;
                        part.textAlt = "VoiceChat (vanish?)";
                        if (!flag3) {
                           part.flag = true;
                        }

                        Long longObj = this.mapAux.get(uUID3);
                        if (longObj == null || longVal2 - longObj >= 15000L) {
                           this.mapAux.put(uUID3, longVal2);
                           this.apply(part, str + " detected via VoiceChat (hidden from tab!)");
                        }
                     }
                  }
               }
            }
         } catch (Throwable err2) {
         }
      }
   }

   public static String formatTextAlt(String string) {
      if (string != null && !string.isEmpty()) {
         String str = string.replaceAll("§.", "");
         StringBuilder sb = new StringBuilder(str.length());

         for (int num = 0; num < str.length(); num++) {
            char ch = str.charAt(num);
            int num2 = "ᴀʙᴄᴅᴇꜰɢʜɪᴊᴋʟᴍɴᴏᴘǫʀꜱᴛᴜᴠᴡxʏᴢ".indexOf(ch);
            sb.append(num2 >= 0 ? "abcdefghijklmnopqrstuvwxyz".charAt(num2) : ch);
         }

         Matcher matcher2 = PATTERN.matcher(sb.toString());
         if (!matcher2.find()) {
            return null;
         }

         String str2 = matcher2.group(1).trim();
         return Character.toUpperCase(str2.charAt(0)) + str2.substring(1);
      } else {
         return null;
      }
   }

   public static String formatText(String string) {
      return string.toLowerCase(Locale.ROOT);
   }

   public void apply(String string, UUID uUID, String string2) {
      if (this.matches(string)) {
         this.applyAlt(string, uUID, string2);
      }
   }

   public void applyAlt(String string, UUID uUID, String string2) {
      if (this.mc.player == null || !string.equalsIgnoreCase(this.mc.player.getName().getString())) {
         AntiVanishModule.Part part = this.mapMain.computeIfAbsent(formatText(string), string2x -> new AntiVanishModule.Part(string, uUID));
         if (part.uUID == null && uUID != null) {
            part.uUID = uUID;
         }

         boolean flag2 = !part.textAlt.equals(string2);
         part.textAlt = string2;
         long longVal2 = System.currentTimeMillis();
         part.longVal = longVal2;
         if (this.count >= 60 && flag2 && longVal2 - part.longValAlt >= 10000L) {
            part.longValAlt = longVal2;
            this.apply(part, string + ": " + string2);
         }
      }
   }

   public void apply(AntiVanishModule.Part arg, String string) {
      if (this.ref.getBoolean()) {
         GuiComponent27.apply("[AntiVanish] " + string);
      }

      if (this.refAlt.getBoolean()) {
         NotifyComponent.apply("AntiVanish", string, NotifyComponent.Mode.BV, 6000L);
      }

      if (this.refNext.getBoolean() && this.mc.player != null) {
         this.mc.player.playSound(SoundEvents.ENTITY_ELDER_GUARDIAN_CURSE, 0.7F, 1.0F);
      }

      if (this.refMain.getBoolean() && arg != null && arg.flag) {
         this.ref_14 = arg;
         this.longValAlt = System.currentTimeMillis();
      }
   }

   @KuroEvent6
   public void apply(CfgComponent13 arg) {
      if (this.check_36() && this.mc.player != null) {
         if (!GuiComponent18.matches(this.mc) || RegionmapModule.matches(this.mc)) {
            int num = this.mc.getWindow().getScaledWidth();
            int num2 = this.mc.getWindow().getScaledHeight();
            if (this.refMain.getBoolean() && this.ref_14 != null && this.longValAlt > 0L) {
               long longVal2 = System.currentTimeMillis() - this.longValAlt;
               if (longVal2 < 2200L) {
                  float fVal = (float)longVal2 / 2200.0F;
                  float fVal2 = (float)Math.sin(fVal * Math.PI) * 0.72F;
                  float fVal3 = 70.0F + 160.0F * fVal;
                  float fVal4 = num * 0.5F;
                  float fVal5 = num2 * 0.5F;
                  float fVal6 = fVal4 - fVal3 * 0.5F;
                  float fVal7 = fVal5 - fVal3 * 0.5F;
                  int num3 = Math.max(0, Math.min(180, Math.round(fVal2 * 140.0F)));
                  WidgetComponent6.apply(fVal6, fVal7, fVal3, fVal3, 12.0F, num3 << 24 | 16759637);
                  this.apply(this.ref_14, fVal6, fVal7, fVal3, 10.0F, fVal2);
                  int num4 = Math.max(0, Math.min(255, Math.round(fVal2 * 340.0F)));
                  String str = this.ref_14.text + " (" + this.ref_14.textAlt + ")";
                  WidgetComponent6.apply(str, fVal4, fVal7 + fVal3 + 10.0F, 13.0F, num4 << 24 | 16759637, 10);
               } else {
                  this.longValAlt = 0L;
               }
            }

            if (this.refExtra.getBoolean()) {
               float fVal8 = this.ref_10.getDoubleMain().floatValue();
               float fVal9 = 8.0F * fVal8;
               float fVal10 = 20.0F * fVal8;
               float fVal11 = 18.0F * fVal8;
               float fVal12 = 13.0F * fVal8;
               ArrayList list2 = new ArrayList<>(this.mapMain.values());
               int num5 = 0;
               float fVal13 = 140.0F * fVal8;

               for (AntiVanishModule.Part part : (Iterable<AntiVanishModule.Part>)list2) {
                  if (!"Online".equals(part.textAlt)) {
                     num5++;
                  }

                  String str2 = this.mapNext.getOrDefault(formatText(part.text), "Staff");
                  String str3 = part.text + " [" + str2 + "]";
                  String str4 = formatTextNext(part.textAlt);
                  float fVal14 = fVal12
                     + 6.0F * fVal8
                     + WidgetComponent6.computeFloat(str3, 9.5F * fVal8)
                     + 12.0F * fVal8
                     + WidgetComponent6.computeFloat(str4, 8.5F * fVal8);
                  if (fVal14 > fVal13) {
                     fVal13 = fVal14;
                  }
               }

               int num6 = Math.max(1, list2.size());
               float fVal15 = Math.min(num - 16.0F, fVal13 + fVal9 * 2.0F);
               float fVal16 = fVal10 + num6 * fVal11 + fVal9 * 0.6F;
               float fVal17 = this.ref_11.getDoubleMain().floatValue();
               float fVal18 = this.ref_12.getDoubleMain().floatValue();
               String str5 = this.ref_9.getTextMain();
               boolean flag2 = "Top-Right".equals(str5) || "Bottom-Right".equals(str5);
               boolean flag3 = "Bottom-Left".equals(str5) || "Bottom-Right".equals(str5);
               float[] fValArr = RegionmapModule.compute("misc.antivanish", fVal15, fVal16, fVal17, fVal18, flag2, flag3);
               float fVal19 = fValArr[2];
               float fVal20 = Math.max(2.0F, Math.min(fValArr[0], num - fVal15 * fVal19 - 2.0F));
               float fVal21 = Math.max(2.0F, Math.min(fValArr[1], num2 - fVal16 * fVal19 - 2.0F));
               WidgetComponent6.updateNext();

               try {
                  WidgetComponent6.apply(fVal20, fVal21, fVal19);
                  this.apply(list2, num5, fVal20, fVal21, fVal15, fVal16, fVal8, fVal9, fVal10, fVal11, fVal12);
               } finally {
                  WidgetComponent6.update();
               }
            }
         }
      }
   }

   public void apply(List<AntiVanishModule.Part> list, int i, float f, float g, float h, float j, float k, float l, float m, float n, float o) {
      ClickGUIModule clickGUIModule = RegistryComponent.REF.compute(ClickGUIModule.class);
      int num = clickGUIModule != null ? clickGUIModule.getIntAlt() : -7632130;
      float fVal = this.ref_13.getDoubleMain().floatValue();
      int num2 = Math.max(80, Math.min(242, Math.round(fVal * 242.0F)));
      int num3 = num2 << 24 | 986898;
      int num4 = 1140850688 | num & 16777215;
      float fVal2 = 9.0F * k;
      WidgetComponent4.apply(f, g, h, j, k, fVal);
      boolean flag2 = list.stream().anyMatch(arg -> arg.flag);
      String str = list.isEmpty() ? "0 staff" : (i > 0 ? i + " vanished" : list.size() + " staff");
      int num5 = flag2 ? -43691 : (i > 0 ? -17579 : (list.isEmpty() ? -7434596 : num));
      WidgetComponent6.apply("AntiVanish", f + l, g + 5.5F * k, 10.0F * k, WidgetComponent4.getInt(), 9);
      WidgetComponent6.apply(str, f + h - l, g + 5.5F * k, 10.0F * k, num5, 12);
      WidgetComponent6.applyAlt(f + l, g + m - 2.0F * k, h - l * 2.0F, 0.5F, 385875967);
      float fVal3 = g + m;
      if (list.isEmpty()) {
         WidgetComponent6.apply("No staff detected", f + l, fVal3 + n * 0.5F, 9.5F * k, -9211010, 17);
      } else {
         for (AntiVanishModule.Part part : list) {
            float fVal4 = fVal3 + n * 0.5F;
            float fVal5 = f + l;
            float fVal6 = fVal4 - o * 0.5F;
            WidgetComponent6.applyAlt(fVal5, fVal6, o, o, 3.0F * k, -15263972);
            this.apply(part, fVal5, fVal6, o, 3.0F * k);
            String str2 = this.mapNext.getOrDefault(formatText(part.text), "Staff");
            String str3 = part.text + " [" + str2 + "]";
            boolean flag3 = "Online".equals(part.textAlt);
            int num6 = part.flag ? -43691 : (flag3 ? -1184275 : -8824);
            WidgetComponent6.apply(str3, fVal5 + o + 5.0F * k, fVal4, 9.5F * k, num6, 17);
            String str4 = formatTextNext(part.textAlt);
            int num7 = part.flag ? -43691 : (flag3 ? -7807608 : -17579);
            WidgetComponent6.apply(str4, f + h - l, fVal4, 8.5F * k, num7, 20);
            fVal3 += n;
         }
      }
   }

   public static String formatTextNext(String string) {
      if ("Online".equals(string)) {
         return "Online";
      } else if (string.startsWith("Spectator")) {
         return "Spectator";
      } else if (string.startsWith("Hidden")) {
         return "Hidden";
      } else if (string.startsWith("Team")) {
         return "Team Only";
      } else if (string.startsWith("Left")) {
         return "Vanished";
      } else if (string.startsWith("Msg")) {
         return "Probed";
      } else {
         return string.startsWith("VoiceChat") ? "VoiceChat" : string;
      }
   }

   public void apply(AntiVanishModule.Part arg, float f, float g, float h, float i) {
      this.apply(arg, f, g, h, i, 1.0F);
   }

   public void apply(AntiVanishModule.Part arg, float f, float g, float h, float i, float j) {
      int num = this.computeInt(arg);
      if (num > 0) {
         int num2 = this.mapCore.computeIfAbsent(num, integer -> {
            if (DrawComponent9.getLong() == 0L) {
               return 0;
            }

            int num3 = NanoVGGL3.nvglCreateImageFromHandle(DrawComponent9.getLong(), integer, 64, 64, 65568);
            return num3 > 0 ? -num3 : 0;
         });
         int num4 = num2 != 0 ? num2 : num;
         WidgetComponent6.apply(num4, f, g, h, h, 0.125F, 0.125F, 0.125F, 0.125F, i, j);
         WidgetComponent6.apply(num4, f, g, h, h, 0.625F, 0.125F, 0.125F, 0.125F, i, j);
      } else {
         String str = arg.uUID != null ? arg.uUID.toString() : formatText(arg.text);
         Integer numObj = this.mapExtra.get(str);
         if (numObj == null) {
            byte[] byteValArr = this.mapSub.remove(str);
            if (byteValArr != null && DrawComponent9.getLong() != 0L) {
               ByteBuffer byteBuffer = MemoryUtil.memAlloc(byteValArr.length).put(byteValArr).flip();

               try {
                  int num5 = NanoVG.nvgCreateImageMem(DrawComponent9.getLong(), 32, byteBuffer);
                  if (num5 > 0) {
                     numObj = -num5;
                     this.mapExtra.put(str, numObj);
                  }
               } finally {
                  MemoryUtil.memFree(byteBuffer);
               }
            } else {
               this.applyMain(str);
            }
         }

         if (numObj != null && numObj != 0) {
            WidgetComponent6.apply(numObj, f, g, h, h, 0.0F, 0.0F, 1.0F, 1.0F, i, j);
         } else {
            int num6 = Math.max(0, Math.min(255, Math.round(j * 255.0F))) << 24 | 10329512;
            WidgetComponent.applyAlt(f + h * 0.5F, g + h * 0.5F, h * 0.8F, num6);
         }
      }
   }

   public int computeInt(AntiVanishModule.Part arg) {
      ClientPlayNetworkHandler clientPlayNetworkHandler2 = this.mc.getNetworkHandler();
      if (clientPlayNetworkHandler2 == null) {
         return -1;
      }

      PlayerListEntry playerListEntry = arg.uUID != null ? clientPlayNetworkHandler2.getPlayerListEntry(arg.uUID) : null;
      if (playerListEntry == null) {
         playerListEntry = clientPlayNetworkHandler2.getPlayerListEntry(arg.text);
      }

      if (playerListEntry == null) {
         return -1;
      }

      try {
         SkinTextures skinTextures = playerListEntry.getSkinTextures();
         if (skinTextures == null || skinTextures.body() == null) {
            return -1;
         }

         Identifier id2 = skinTextures.body().texturePath();
         if (id2 == null) {
            return -1;
         }

         TextureManager textureManager = this.mc.getTextureManager();
         if (textureManager == null) {
            return -1;
         }

         AbstractTexture abstractTexture = textureManager.getTexture(id2);
         if (abstractTexture == null) {
            return -1;
         }

         if (abstractTexture.getGlTexture() instanceof GlTexture glTexture) {
            return glTexture.getGlId();
         }
      } catch (Throwable err) {
      }

      return -1;
   }

   public void applyMain(String string) {
      if (this.set.add(string)) {
         Thread thread = new Thread(
            () -> {
               try {
                  HttpRequest elem = HttpRequest.newBuilder(URI.create("https://mc-heads.net/avatar/" + string + "/256"))
                     .timeout(Duration.ofSeconds(5L))
                     .GET()
                     .build();
                  HttpResponse httpResponse = HTTPCLIENT.send(elem, BodyHandlers.ofByteArray());
                  if (httpResponse.statusCode() == 200 && httpResponse.body() != null && ((byte[])httpResponse.body()).length > 0) {
                     this.mapSub.put(string, (byte[])httpResponse.body());
                  }
               } catch (Throwable err) {
               }
            },
            "kuroplus-avatar-" + string
         );
         thread.setDaemon(true);
         thread.start();
      }
   }

   public static final class Part {
      public final String text;
      public UUID uUID;
      public String textAlt = "Online";
      public boolean flag;
      public long longVal;
      public long longValAlt;

      public Part(String string, UUID uUID) {
         this.text = string;
         this.uUID = uUID;
      }
   }
}
