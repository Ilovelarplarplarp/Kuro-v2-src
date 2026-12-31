package kuro.module.world;

import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.io.File;
import java.nio.file.Files;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import kuro.core.cfg.CfgComponent11;
import kuro.core.cfg.CfgComponent13;
import kuro.core.cfg.CfgComponent19;
import kuro.core.cfg.CfgComponent2;
import kuro.core.cfg.CfgComponent21;
import kuro.core.cfg.CfgComponent9;
import kuro.core.scan.OpenModule;
import kuro.core.scan.ScanComponent;
import kuro.core.scan.ScanComponent2;
import kuro.core.scan.ScanComponent3;
import kuro.core.scan.ScanComponent5;
import kuro.event.KuroEvent6;
import kuro.module.client.ClickGUIModule;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.module.render.RenderComponent;
import kuro.module.render.RenderComponent15;
import kuro.module.render.RenderComponent5;
import kuro.module.render.RenderComponent9;
import kuro.render.draw.DrawData;
import kuro.render.gl.GlComponent2;
import kuro.render.gui.GuiComponent12;
import kuro.render.gui.GuiComponent18;
import kuro.render.gui.GuiComponent27;
import kuro.render.gui.GuiComponent30;
import kuro.ui.notify.NotifyComponent;
import kuro.ui.screen.RegionmapModule;
import kuro.ui.widget.WidgetComponent4;
import kuro.ui.widget.WidgetComponent6;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientEntityEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientEntityEvents.Load;
import net.minecraft.advancement.AdvancementManager;
import net.minecraft.advancement.PlacedAdvancement;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.AbstractDecorationEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.Monster;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.passive.TameableEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.vehicle.VehicleEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.AdvancementUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.BundleS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkDataS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerRespawnS2CPacket;
import net.minecraft.registry.RegistryKey;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class WorldComponent33 extends RegistryComponent4 {
   public final kuro.core.world.WorldComponent10 ref = new kuro.core.world.WorldComponent10("Min Age", "Minimum age in seconds", 10.0, 3.0, 600.0, 1.0);
   public final kuro.core.world.WorldComponent10 refAlt = new kuro.core.world.WorldComponent10("Min Signs", "Minimum signs to report", 2.0, 1.0, 10.0, 1.0);
   public final kuro.core.world.WorldComponent10 refNext = new kuro.core.world.WorldComponent10("Memory", "Memory retention in minutes", 15.0, 1.0, 120.0, 1.0);
   public final kuro.core.world.WorldComponent8 refMain = new kuro.core.world.WorldComponent8("Chat", "Send alerts to in-game chat", true);
   public final kuro.core.world.WorldComponent8 refSub = new kuro.core.world.WorldComponent8("Pop-Up", "Show notification popup", true);
   public final kuro.core.world.WorldComponent8 refExtra = new kuro.core.world.WorldComponent8("Sound", "Play a ding sound when player activity is found", true);
   public final kuro.core.world.WorldComponent8 refCore = new kuro.core.world.WorldComponent8("Auto Waypoints", "Add waypoints automatically", true);
   public final kuro.core.world.WorldComponent12 refAux = new kuro.core.world.WorldComponent12(
      "ESP Style", "Modern: rounded glass chunk outlines and info cards. Classic: flat world quads", "Modern", List.of("Modern", "Classic")
   );
   public final kuro.core.world.WorldComponent12 ref_8 = new kuro.core.world.WorldComponent12(
      "Chunk Mode", "Visual mode for chunk markers: 2D flat quad or 3D world box", "2D", List.of("2D", "3D")
   );
   public final kuro.core.world.WorldComponent8 ref_9 = new kuro.core.world.WorldComponent8("Chunk Area", "Render candidate chunk area in 3D", true);
   public final kuro.core.world.WorldComponent8 ref_10 = new kuro.core.world.WorldComponent8("Beam", "Render vertical beacon beam", true);
   public final kuro.core.world.WorldComponent8 ref_11 = new kuro.core.world.WorldComponent8("Tracers", "Render tracer lines to detected areas", true);
   public final kuro.core.world.WorldComponent8 ref_12 = new kuro.core.world.WorldComponent8("Labels", "Render floating HUD labels", true);
   public final kuro.core.world.WorldComponent8 ref_13 = new kuro.core.world.WorldComponent8("Mark Clues", "Render markers at clue positions", false);
   public final kuro.core.world.WorldComponent8 ref_14 = new kuro.core.world.WorldComponent8(
      "Packet Clues", "Detect storage, workstation, interaction & projectile packet leaks", true
   );
   public final kuro.core.world.WorldComponent8 ref_15 = new kuro.core.world.WorldComponent8(
      "Return Survey", "Auto-run leave/return mob survey to pinpoint chunks when a base is found", true
   );
   public final kuro.core.world.WorldComponent10 ref_16 = new kuro.core.world.WorldComponent10(
         "Survey Away", "Seconds to stay outside the departure circle", 20.0, 10.0, 60.0, 5.0
      )
      .computeAlt("s");
   public final kuro.core.world.WorldComponent10 ref_17 = new kuro.core.world.WorldComponent10(
         "Survey Sim Dist", "Assumed server simulation distance in chunks (used by Pinpoint & Survey)", 4.0, 3.0, 16.0, 1.0
      )
      .computeAlt(" ch");
   public final kuro.core.world.WorldComponent8 ref_18 = new kuro.core.world.WorldComponent8("Status HUD", "Show compact status pill on screen", true);
   public final kuro.core.world.WorldComponent8 ref_19 = new kuro.core.world.WorldComponent8(
      "Pinpoint", "Run entity-ID/chunk ranking solver on potential areas", true
   );
   public final kuro.core.world.WorldComponent8 ref_20 = new kuro.core.world.WorldComponent8(
      "Guide Arrow", "Show next observation destination & relative direction arrow", true
   );
   public final kuro.core.world.WorldComponent8 ref_21 = new kuro.core.world.WorldComponent8(
      "Flight Circle", "Draw sampling circle, guide destination, and narrowed 3x3 region in 3D", true
   );
   public final kuro.core.world.WorldComponent8 ref_22 = new kuro.core.world.WorldComponent8("Pinpoint HUD", "Show themed Pinpoint card and mini-map", true);
   public final kuro.core.world.WorldComponent8 ref_23 = new kuro.core.world.WorldComponent8(
      "Auto TP", "Automatically run a teleport command if no player activity is found after scanning", false
   );
   public final kuro.core.world.WorldComponent8 ref_24 = new kuro.core.world.WorldComponent8(
      "Fly Mode", "Continuously scan new chunks as you fly without resetting or pausing", true
   );
   public final kuro.core.world.WorldComponent8 ref_25 = new kuro.core.world.WorldComponent8(
      "Stop on Find", "Automatically disable Auto TP when player activity is found", true
   );
   public final kuro.core.world.WorldComponent5 ref_26 = new kuro.core.world.WorldComponent5(
      "TP Command", "Command to run when no player activity is found (e.g. /rtp or /wild)", "/rtp"
   );
   public final kuro.core.world.WorldComponent10 ref_27 = new kuro.core.world.WorldComponent10(
         "TP Delay", "Seconds to wait after scan before running the command", 3.0, 1.0, 30.0, 0.5
      )
      .computeAlt("s");
   public final kuro.core.world.WorldComponent10 ref_28 = new kuro.core.world.WorldComponent10(
         "TP Timeout", "Seconds before retrying if teleport did not happen", 8.0, 2.0, 30.0, 1.0
      )
      .computeAlt("s");
   public final kuro.core.world.WorldComponent10 ref_29 = new kuro.core.world.WorldComponent10(
      "Max RTPs", "Stop Auto TP after this many RTPs (0 = unlimited)", 0.0, 0.0, 500.0, 10.0
   );
   public final kuro.core.world.WorldComponent5 ref_30 = new kuro.core.world.WorldComponent5(
      "Menu Item", "If /rtp opens a menu, item name to click (optional)", ""
   );
   public final kuro.core.world.WorldComponent8 ref_31 = new kuro.core.world.WorldComponent8(
      "Theme Color", "Match chunk & center chunk colors to ClickGUI theme", true
   );
   public final kuro.core.world.WorldComponent8 ref_32 = new kuro.core.world.WorldComponent8(
      "Debug Logs", "Log received signals and estimated ages in chat", false
   );
   public final kuro.core.world.WorldComponent6 ref_33 = new kuro.core.world.WorldComponent6("Color", "ESP and Beam color", 1174361514);
   public final kuro.core.world.WorldComponent10 ref_34 = new kuro.core.world.WorldComponent10("Height", "Render Y level", 64.0, -64.0, 320.0, 1.0);
   public final Long2LongOpenHashMap long2LongOpenHashMap = new Long2LongOpenHashMap();
   public final Long2LongOpenHashMap long2LongOpenHashMapAlt = new Long2LongOpenHashMap();
   public final Long2LongOpenHashMap long2LongOpenHashMapNext = new Long2LongOpenHashMap();
   public final IntOpenHashSet intOpenHashSet = new IntOpenHashSet();
   public final ConcurrentLinkedQueue<long[]> concurrentLinkedQueue = new ConcurrentLinkedQueue<>();
   public final OpenModule ref_35 = new OpenModule();
   public final ScanComponent ref_36 = new ScanComponent();
   public final ScanComponent5 ref_37 = new ScanComponent5();
   public final ConcurrentLinkedQueue<Packet<?>> concurrentLinkedQueueAlt = new ConcurrentLinkedQueue<>();
   public final List<WorldComponent33.Entry2> list = new ArrayList<>();
   public final ArrayDeque<WorldComponent33.Entry2> arrayDeque = new ArrayDeque<>();
   public final List<WorldComponent33.Entry> listAlt = new ArrayList<>();
   public final List<WorldComponent33.Part> listNext = new CopyOnWriteArrayList<>();
   public final IntOpenHashSet intOpenHashSetAlt = new IntOpenHashSet();
   public final IntOpenHashSet intOpenHashSetNext = new IntOpenHashSet();
   public final List<long[]> listMain = new ArrayList<>();
   public final List<WorldComponent33.Part2> listSub = new ArrayList<>();
   public final ArrayDeque<long[]> arrayDequeAlt = new ArrayDeque<>();
   public final LongOpenHashSet longOpenHashSet = new LongOpenHashSet();
   public long longVal = Long.MIN_VALUE;
   public long longValAlt = Long.MIN_VALUE;
   public long longValNext = 0L;
   public long longValMain = Long.MIN_VALUE;
   public long longValSub = 0L;
   public long longValExtra = Long.MIN_VALUE;
   public long longValCore = Long.MIN_VALUE;
   public long longValAux = Long.MIN_VALUE;
   public double value = 3500.0;
   public boolean flag = false;
   public long longVal_8 = Long.MIN_VALUE;
   public long longVal_9 = Long.MIN_VALUE;
   public long longVal_10 = Long.MIN_VALUE;
   public long longVal_11 = Long.MIN_VALUE;
   public int count = Integer.MIN_VALUE;
   public int countAlt = Integer.MIN_VALUE;
   public RegistryKey<World> registryKey = null;
   public World world = null;
   public ClientPlayNetworkHandler clientPlayNetworkHandler = null;
   public PlacedAdvancement placedAdvancement = null;
   public Identifier identifier = null;
   public boolean flagAlt = false;
   public boolean flagNext = false;
   public long longVal_12 = 0L;
   public long longVal_13 = Long.MIN_VALUE;
   public String text = null;
   public long longVal_14 = 0L;
   public boolean flagMain = false;
   public int countNext = 0;
   public int countMain = 0;
   public boolean flagSub = false;
   public long longVal_15 = Long.MIN_VALUE;
   public long longVal_16 = 0L;
   public boolean flagExtra = false;
   public boolean flagCore = false;
   public int countSub = 0;
   public long longVal_17 = 0L;
   public double valueAlt = Double.NaN;
   public double valueNext = Double.NaN;

   public WorldComponent33() {
      super("Player Bypass", "Detects hidden player activity through entity ID gaps and spatial scoring", RegistryMode.REFAlt);
      this.apply(
         this.ref,
         this.refAlt,
         this.refNext,
         this.ref_14,
         this.ref_15,
         this.ref_16,
         this.ref_17,
         this.refAux,
         this.ref_8,
         this.ref_18,
         this.ref_19,
         this.ref_20,
         this.ref_21,
         this.ref_22,
         this.ref_23,
         this.ref_24,
         this.ref_25,
         this.ref_26,
         this.ref_27,
         this.ref_28,
         this.ref_29,
         this.ref_30,
         this.refMain,
         this.refSub,
         this.refExtra,
         this.refCore,
         this.ref_9,
         this.ref_10,
         this.ref_11,
         this.ref_12,
         this.ref_13,
         this.ref_31,
         this.ref_32,
         this.ref_33,
         this.ref_34
      );
      this.long2LongOpenHashMap.defaultReturnValue(Long.MAX_VALUE);
      this.long2LongOpenHashMapAlt.defaultReturnValue(Long.MIN_VALUE);
      this.long2LongOpenHashMapNext.defaultReturnValue(Long.MIN_VALUE);
   }

   @Override
   public void update() {
      this.apply(this.mc.player == null || this.mc.player.age < 100);
   }

   @Override
   public void updateAlt() {
      this.shutdown();
      RenderComponent9.apply(this);
   }

   @KuroEvent6
   public void apply(CfgComponent19 arg) {
      this.apply(true);
   }

   @KuroEvent6
   public void apply(CfgComponent21 arg) {
      this.shutdown();
   }

   public void shutdown() {
      this.updateExtra();
      this.updateSub();
      this.updateExt();
      this.listAlt.clear();
      this.listNext.clear();
   }

   public void updateExt() {
      this.long2LongOpenHashMap.clear();
      this.long2LongOpenHashMapAlt.clear();
      this.intOpenHashSet.clear();
      this.arrayDeque.clear();
      this.list.clear();
      this.long2LongOpenHashMapNext.clear();
      this.longValMain = Long.MIN_VALUE;
      this.longValAux = Long.MIN_VALUE;
      this.longVal_9 = Long.MIN_VALUE;
      this.longVal_11 = Long.MIN_VALUE;
      this.flagAlt = false;
      this.longValExtra = Long.MIN_VALUE;
      this.flagMain = false;
      this.count = Integer.MIN_VALUE;
      this.registryKey = null;
      this.valueAlt = Double.NaN;
      this.valueNext = Double.NaN;
      this.flagExtra = false;
      this.countSub = 0;
      this.longVal_15 = Long.MIN_VALUE;
      this.ref_35.update();
      this.ref_36.updateAlt();
      this.ref_37.updateAlt();
      this.concurrentLinkedQueueAlt.clear();
      this.flagSub = true;
   }

   public void apply(boolean bl) {
      this.updateExt();
      this.listAlt.clear();
      this.listNext.clear();
      this.intOpenHashSetAlt.clear();
      this.intOpenHashSetNext.clear();
      this.listMain.clear();
      this.countMain = 0;
      this.arrayDequeAlt.clear();
      this.listSub.clear();
      this.text = null;
      this.longValCore = Long.MIN_VALUE;
      this.value = 3500.0;
      this.flag = false;
      this.world = this.mc.world;
      this.updateCore();
      if (bl) {
         if (this.longVal == Long.MIN_VALUE) {
            this.updateEx();
         }

         this.apply("joined a server");
      } else {
         this.longOpenHashSet.clear();
         this.longVal = Long.MIN_VALUE;
         this.longValAlt = Long.MIN_VALUE;
         this.flagMain = true;
         this.longVal_15 = System.currentTimeMillis();
      }

      if (!bl && this.mc.world != null) {
         IntArrayList intArrayList2 = new IntArrayList();

         for (Entity entity2 : this.mc.world.getEntities()) {
            int num = entity2.getId();
            this.intOpenHashSet.add(num);
            if (matches(entity2)) {
               intArrayList2.add(num);
            }
         }

         long longVal2 = computeLong(intArrayList2);
         if (longVal2 != Long.MIN_VALUE) {
            this.longValMain = longVal2;
            this.longValSub = System.currentTimeMillis();
            this.apply_10(this.longValSub);
         }
      }
   }

   public void apply(String string) {
      this.flagAlt = true;
      this.longVal_12 = System.currentTimeMillis();
      this.longVal_13 = Long.MIN_VALUE;
   }

   @KuroEvent6
   public void apply(CfgComponent2 arg) {
      if (arg.checkAlt()) {
         this.apply(arg.getPacket());
      }
   }

   public void apply(Packet<?> packet) {
      if (!(packet instanceof BundleS2CPacket bundleS2CPacket)) {
         if (packet instanceof AdvancementUpdateS2CPacket advancementUpdateS2CPacket) {
            if (advancementUpdateS2CPacket.shouldClearCurrent()) {
               this.longVal_14 = System.currentTimeMillis();
               this.text = "moved to another server (advancements reset)";
            }
         } else if (packet instanceof PlayerRespawnS2CPacket) {
            this.longVal_14 = System.currentTimeMillis();
            this.text = "respawned";
         } else if (packet instanceof ChunkDataS2CPacket chunkDataS2CPacket) {
            if (this.concurrentLinkedQueue.size() < 4096) {
               this.concurrentLinkedQueue.offer(new long[]{chunkDataS2CPacket.getChunkX(), chunkDataS2CPacket.getChunkZ(), System.currentTimeMillis()});
            }
         } else if (this.ref_14.getBoolean() && ScanComponent3.matches(packet) && this.concurrentLinkedQueueAlt.size() < 512) {
            this.concurrentLinkedQueueAlt.offer(packet);
         }
      } else {
         for (Packet packet2 : bundleS2CPacket.getPackets()) {
            this.apply(packet2);
         }
      }
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (!arg.checkAlt() && this.mc.world != null && this.mc.player != null) {
         for (Entity entity2 : this.mc.world.getEntities()) {
            if (entity2 != this.mc.player && !this.intOpenHashSet.contains(entity2.getId())) {
               this.apply(entity2);
            }
         }

         long longVal2 = System.currentTimeMillis();
         this.applyAux(longVal2);
         this.countNext++;
         this.applyMain(longVal2);
         this.applyCore(longVal2);
         RegistryKey registryKey2 = this.mc.world.getRegistryKey();
         if (this.registryKey != null && !this.registryKey.equals(registryKey2)) {
            this.long2LongOpenHashMap.clear();
            this.long2LongOpenHashMapAlt.clear();
            this.long2LongOpenHashMapNext.clear();
            this.arrayDeque.clear();
            this.flagMain = true;
            this.count = Integer.MIN_VALUE;
         }

         this.registryKey = registryKey2;
         int num = this.mc.player.getBlockX() >> 4;
         int num2 = this.mc.player.getBlockZ() >> 4;
         double dVal = this.mc.player.getX();
         double dVal2 = this.mc.player.getZ();
         double dVal3 = Double.isNaN(this.valueAlt) ? 0.0 : Math.hypot(dVal - this.valueAlt, dVal2 - this.valueNext);
         if (this.flagExtra && dVal3 >= 64.0 || dVal3 >= 256.0) {
            this.applyExt(longVal2);
         }

         this.valueAlt = dVal;
         this.valueNext = dVal2;
         if (num != this.count || num2 != this.countAlt) {
            this.count = num;
            this.countAlt = num2;
            this.apply(num, num2, longVal2);
         }

         if (this.flagAlt) {
            if (this.longVal_13 != Long.MIN_VALUE && longVal2 - this.longVal_13 >= 3000L) {
               this.apply(longVal2, false);
            } else if (this.longVal_13 == Long.MIN_VALUE && longVal2 - this.longVal_12 >= 15000L) {
               this.flagAlt = false;
               this.longVal_15 = longVal2;
            }
         }

         while (!this.arrayDeque.isEmpty() && longVal2 - this.arrayDeque.peek().longVal >= 600L) {
            this.apply(this.arrayDeque.poll(), longVal2);
         }

         if (this.matches(longVal2)) {
            this.flagSub = true;
         }

         if (this.flagSub) {
            this.flagSub = false;
            this.applyAlt(longVal2);
         }

         this.apply(longVal2);
         if (!this.listNext.isEmpty()) {
            this.applySub(longVal2);
            this.updateMain();
         }

         if (this.ref_15.getBoolean() && this.ref_36.check()) {
            ArrayList list2 = new ArrayList();

            for (Entity entity3 : this.mc.world.getEntities()) {
               if (entity3 instanceof MobEntity mobEntity && !(mobEntity instanceof TameableEntity tameableEntity && tameableEntity.isTamed() && tameableEntity.getOwner() == this.mc.player)) {
                  list2.add(new ScanComponent.Entry(mobEntity.getUuid(), mobEntity.getX(), mobEntity.getY(), mobEntity.getZ()));
               }
            }

            this.ref_36.apply(longVal2, this.mc.player.getX(), this.mc.player.getZ(), list2);
         }

         if (this.ref_19.getBoolean()) {
            ArrayList list3 = new ArrayList();

            for (WorldComponent33.Part part : this.listNext) {
               if (!part.list.isEmpty()) {
                  int num3 = part.list.get(0).count;
                  int num4 = part.count > 0 ? part.count : 1;
                  ArrayList list4 = new ArrayList(part.list.size());

                  for (WorldComponent33.Entry mapEntry : part.list) {
                     list4.add(new ScanComponent5.Entry5(mapEntry.count, mapEntry.countAlt, mapEntry.countNext, mapEntry.longValAlt));
                  }

                  list3.add(new ScanComponent5.Entry4(num3, num4, part.valueAlt, part.valueNext, part.countAux, part.longValAlt, list4));
               }
            }

            this.ref_37.apply(this.ref_17.getDoubleMain().intValue(), this.value);
            this.ref_37.compute(longVal2, this.mc.player.getX(), this.mc.player.getZ(), this.mc.player.getYaw(), list3);
            ScanComponent5.Entry2 entry2 = this.ref_37.get();
            if (entry2 != null && entry2.checkAlt() && this.refCore.getBoolean() && this.intOpenHashSetNext.add(entry2.countNextAlt())) {
               WorldComponent17 worldComponent17 = RegistryComponent.REF.compute(WorldComponent17.class);
               if (worldComponent17 != null) {
                  worldComponent17.apply(
                     "Player #" + entry2.countNextAlt(),
                     (int)Math.round(entry2.value_8Alt()),
                     this.ref_34.getDoubleMain().intValue(),
                     (int)Math.round(entry2.getDoubleAlt())
                  );
               }

               this.update_11();
            }
         }

         this.applyExtra(longVal2);
      }
   }

   public void applyExtra(long l) {
      if (this.ref_23.getBoolean() && !this.flagAlt) {
         String str = this.ref_30.getText() == null ? "" : this.ref_30.getText().trim().toLowerCase(Locale.ROOT);
         if (!str.isEmpty() && this.flagExtra && GuiComponent18.computeScreen(this.mc) instanceof HandledScreen handledScreen && l - this.longVal_17 >= 500L) {
            ScreenHandler screenHandler = handledScreen.getScreenHandler();

            for (Slot slot2 : screenHandler.slots) {
               ItemStack stack = slot2.getStack();
               if (!stack.isEmpty()) {
                  String str2 = stack.getName().getString().toLowerCase(Locale.ROOT);
                  if (str2.contains(str)) {
                     this.longVal_17 = l;
                     GuiComponent12.apply(screenHandler, slot2.id, 0, SlotActionType.PICKUP);
                     return;
                  }
               }
            }
         }

         if (this.flagExtra) {
            long longVal2 = (long)(this.ref_28.getDoubleMain() * 1000.0);
            if (l - this.longVal_16 < longVal2) {
               return;
            }

            this.flagExtra = false;
         }

         int num = this.ref_29.getDoubleMain().intValue();
         if (num <= 0 || this.countSub < num) {
            if (this.longVal_15 != Long.MIN_VALUE) {
               boolean flag2 = !this.listNext.isEmpty() || !this.listSub.isEmpty();
               if (!flag2 && this.mc.player != null) {
                  double dVal = this.mc.player.getX();
                  double dVal2 = this.mc.player.getZ();

                  for (long[] longValArr : this.listMain) {
                     double dVal3 = longValArr[0] - dVal;
                     double dVal4 = longValArr[1] - dVal2;
                     if (dVal3 * dVal3 + dVal4 * dVal4 <= 4000000.0) {
                        flag2 = true;
                        break;
                     }
                  }
               }

               if (!flag2 && this.ref_14.getBoolean() && this.mc.player != null) {
                  long longVal3 = (long)(this.refNext.getDoubleMain() * 60000.0);
                  List list2 = this.ref_35
                     .computeList(l, longVal3, false, true, false, 2, 16, this.mc.player.getX(), this.mc.player.getY(), this.mc.player.getZ());
                  if (!list2.isEmpty()) {
                     flag2 = true;
                  }
               }

               if (!flag2) {
                  long longVal4 = (long)(this.ref_27.getDoubleMain() * 1000.0);
                  if (l - this.longVal_15 >= longVal4 && l - this.longVal_16 >= 4000L) {
                     this.flagExtra = true;
                     this.longVal_16 = l;
                     this.countSub++;
                     String str3 = this.ref_26.getText();
                     if (str3 != null && !str3.isBlank() && this.mc.getNetworkHandler() != null) {
                        String str4 = str3.trim();
                        if (str4.startsWith("/")) {
                           this.mc.getNetworkHandler().sendChatCommand(str4.substring(1));
                        } else {
                           this.mc.getNetworkHandler().sendChatMessage(str4);
                        }
                     }
                  }
               } else {
                  boolean flag3 = !this.listSub.isEmpty()
                     || this.listNext.stream().anyMatch(arg -> !arg.list.isEmpty() && this.intOpenHashSetAlt.contains(arg.list.get(0).count));
                  if (flag3) {
                     this.applyNext("activity detected");
                  }
               }
            }
         }
      }
   }

   public void apply(Entity entity) {
      if (entity != null && this.mc.player != null && entity != this.mc.player) {
         this.applyAux(System.currentTimeMillis());
         int num = entity.getId();
         if (this.intOpenHashSet.add(num)) {
            if (this.intOpenHashSet.size() > 200000) {
               this.intOpenHashSet.clear();
            }

            if (!matches(entity)) {
               if (entity instanceof PlayerEntity player2) {
                  this.apply(player2, num, System.currentTimeMillis());
               }
            } else {
               long longVal2 = System.currentTimeMillis();
               int num2 = (int)Math.floor(entity.getX()) >> 4;
               int num3 = (int)Math.floor(entity.getZ()) >> 4;
               int num4 = Math.max(Math.abs(num2 - (this.mc.player.getBlockX() >> 4)), Math.abs(num3 - (this.mc.player.getBlockZ() >> 4)));
               WorldComponent33.Entry2 entry2 = new WorldComponent33.Entry2(
                  entity,
                  entity.getEntityWorld(),
                  num,
                  EntityType.getId(entity.getType()).getPath(),
                  entity.getX(),
                  entity.getY(),
                  entity.getZ(),
                  num2,
                  num3,
                  num4,
                  longVal2,
                  entity instanceof Monster,
                  entity instanceof AnimalEntity
               );
               if (this.flagAlt) {
                  if (this.longVal_13 == Long.MIN_VALUE) {
                     this.longVal_13 = longVal2;
                  }

                  this.list.add(entry2);
               } else if (this.longValMain == Long.MIN_VALUE) {
                  this.longValMain = num;
                  this.longValSub = longVal2;
                  this.apply_10(longVal2);
                  this.applyEx(num);
               } else {
                  if (num > this.longValMain) {
                     double dVal = (longVal2 - this.longValSub) / 1000.0;
                     if (num - this.longValMain > 30000.0 * dVal + 200000.0) {
                        boolean flag2 = this.longValAux != Long.MIN_VALUE && Math.abs(num - this.longValAux) <= 300000L;
                        this.longValAux = num;
                        if (!flag2) {
                           return;
                        }

                        this.longVal_9 = this.longVal_11 = Long.MIN_VALUE;
                     }

                     this.longValMain = num;
                     this.longValSub = longVal2;
                     this.apply_10(longVal2);
                  }

                  this.arrayDeque.add(entry2);
               }
            }
         }
      }
   }

   public void applyAux(long l) {
      boolean flag2 = this.world != null && this.mc.world != null && this.mc.world != this.world;
      if (this.mc.world != null) {
         this.world = this.mc.world;
      }

      if (this.text == null) {
         if (flag2) {
            this.apply(l, "the world was replaced", true);
            this.updateCore();
         } else if (this.countNext % 20 == 0 && this.check()) {
            this.updateCore();
         }
      } else {
         boolean flag3 = flag2 || this.check();
         if (flag3 || l - this.longVal_14 >= 1500L) {
            String str = this.text;
            this.text = null;
            this.apply(l, str, flag3);
            this.updateCore();
         }
      }
   }

   public boolean check() {
      ClientPlayNetworkHandler clientPlayNetworkHandler2 = this.mc.getNetworkHandler();
      if (clientPlayNetworkHandler2 != this.clientPlayNetworkHandler) {
         return true;
      }

      if (clientPlayNetworkHandler2 == null) {
         return false;
      }

      AdvancementManager advancementManager = clientPlayNetworkHandler2.getAdvancementHandler().getManager();
      return this.placedAdvancement == null ? advancementManager.getRoots().iterator().hasNext() : advancementManager.get(this.identifier) != this.placedAdvancement;
   }

   public void updateCore() {
      this.placedAdvancement = null;
      this.identifier = null;
      this.clientPlayNetworkHandler = this.mc.getNetworkHandler();
      if (this.clientPlayNetworkHandler != null) {
         Iterator iter = this.clientPlayNetworkHandler.getAdvancementHandler().getManager().getRoots().iterator();
         if (iter.hasNext()) {
            PlacedAdvancement placedAdvancement2 = (PlacedAdvancement)iter.next();
            this.placedAdvancement = placedAdvancement2;
            this.identifier = placedAdvancement2.getAdvancementEntry().id();
         }
      }
   }

   public void apply(long l, String string, boolean bl) {
      if (this.flagAlt && this.longVal_13 != Long.MIN_VALUE && l - this.longVal_13 >= 1500L) {
         this.apply(l, true);
      }

      if (!bl) {
         this.listAlt.removeIf(arg -> l - arg.longValAlt < 3000L);
      }

      if (this.longValMain != Long.MIN_VALUE) {
         this.arrayDequeAlt
            .addLast(
               new long[]{
                  this.longValExtra == Long.MIN_VALUE ? this.longValMain : Math.min(this.longValExtra, this.longValMain), this.longValMain, this.longValSub
               }
            );

         while (this.arrayDequeAlt.size() > 4) {
            this.arrayDequeAlt.removeFirst();
         }
      }

      this.updateExtra();
      this.updateExt();
      this.value = 3500.0;
      this.flag = false;
      this.flagSub = true;
      this.apply(string);
   }

   public static boolean matches(long[] ls, long l, long m) {
      return m - ls[2] > 300000L ? false : l >= ls[0] - 100000L && l <= ls[1] + 8000.0 * Math.max(0L, m - ls[2]) / 1000.0 + 200000.0;
   }

   public boolean matches(long l, long m) {
      for (long[] longValArr : this.arrayDequeAlt) {
         if (matches(longValArr, l, m)) {
            return true;
         }
      }

      return false;
   }

   public void applyCore(long l) {
      if (this.ref_14.getBoolean() && this.mc.world != null && this.mc.player != null) {
         Packet packet2;
         while ((packet2 = this.concurrentLinkedQueueAlt.poll()) != null) {
            ScanComponent3.Entry2 entry2 = ScanComponent3.compute(packet2, this.mc.world, this.mc.player);
            if (entry2 != null && entry2.refAlt() != OpenModule.Mode.REFNext) {
               double dVal = entry2.valueNextAlt() - this.mc.player.getX();
               double dVal2 = entry2.getDoubleAlt() - this.mc.player.getY();
               double dVal3 = entry2.getDouble() - this.mc.player.getZ();
               if (!(dVal * dVal + dVal2 * dVal2 + dVal3 * dVal3 <= 20.25)) {
                  this.ref_35.apply(l, entry2.refAlt(), entry2.textAltAlt(), entry2.valueNextAlt(), entry2.getDoubleAlt(), entry2.getDouble(), entry2.getText());
               }
            }
         }
      } else {
         this.concurrentLinkedQueueAlt.clear();
      }
   }

   public void applyMain(long l) {
      while (true) {
         long[] longValArr = this.concurrentLinkedQueue.poll();
         if (longValArr == null) {
            return;
         }

         int num = (int)longValArr[0];
         int num2 = (int)longValArr[1];
         this.applyAlt(num, num2, l);
      }
   }

   public void applyAlt(int i, int j, long l) {
      long longVal2 = computeLong(i, j);
      long longVal3 = this.long2LongOpenHashMap.get(longVal2);
      if (longVal3 != Long.MAX_VALUE) {
         long longVal4 = this.long2LongOpenHashMapAlt.get(longVal2);
         if (longVal4 == Long.MIN_VALUE) {
            return;
         }

         this.long2LongOpenHashMapAlt.remove(longVal2);
         if (l - longVal4 <= 300000L) {
            return;
         }
      }

      long longVal5;
      if (this.flagMain) {
         longVal5 = Long.MIN_VALUE;
      } else if (!this.flagAlt && this.longValMain != Long.MIN_VALUE) {
         longVal5 = this.longValMain;
      } else {
         longVal5 = -9223372036854775807L;
      }

      this.long2LongOpenHashMap.put(longVal2, longVal5);
   }

   public void applyExt(long l) {
      this.flagExtra = false;
      this.longVal_15 = Long.MIN_VALUE;
      this.long2LongOpenHashMap.clear();
      this.long2LongOpenHashMapAlt.clear();
      this.arrayDeque.clear();
      this.concurrentLinkedQueue.clear();
      this.intOpenHashSet.clear();
      this.longValMain = Long.MIN_VALUE;
      this.count = Integer.MIN_VALUE;
      this.flagMain = false;
      this.flagAlt = true;
      this.longVal_12 = l;
      this.longVal_13 = Long.MIN_VALUE;
      this.list.clear();
      this.updateNext();
   }

   public void updateNext() {
      this.listAlt.clear();
      this.listNext.clear();
      this.listSub.clear();
      this.listMain.clear();
      this.intOpenHashSetNext.clear();
      this.intOpenHashSetAlt.clear();
      this.ref_35.update();
      this.ref_36.updateAlt();
      this.ref_37.updateAlt();
      this.concurrentLinkedQueueAlt.clear();
      this.countMain = 0;
      WorldComponent17 worldComponent17 = RegistryComponent.REF.compute(WorldComponent17.class);
      if (worldComponent17 != null) {
         worldComponent17.apply("Player #");
      }

      if (this.flagCore) {
         this.flagCore = false;
         this.ref_23.apply(true);
         if (this.refMain.getBoolean()) {
            GuiComponent27.applyNext("[Player Bypass] Auto TP re-armed after teleport.");
         }
      }
   }

   public void apply(int i, int j, long l) {
      for (int num = -13; num <= 13; num++) {
         for (int num2 = -13; num2 <= 13; num2++) {
            long longVal2 = computeLong(i + num, j + num2);
            long longVal3 = this.long2LongOpenHashMap.get(longVal2);
            if (longVal3 != Long.MAX_VALUE) {
               long longVal4 = this.long2LongOpenHashMapAlt.get(longVal2);
               if (longVal4 == Long.MIN_VALUE) {
                  continue;
               }

               this.long2LongOpenHashMapAlt.remove(longVal2);
               if (l - longVal4 <= 300000L) {
                  continue;
               }
            }

            long longVal5;
            if (this.flagMain) {
               longVal5 = Long.MIN_VALUE;
            } else if (!this.flagAlt && this.longValMain != Long.MIN_VALUE) {
               longVal5 = this.longValMain;
            } else {
               longVal5 = -9223372036854775807L;
            }

            this.long2LongOpenHashMap.put(longVal2, longVal5);
         }
      }

      this.flagMain = false;
      ObjectIterator objectIterator = this.long2LongOpenHashMap.long2LongEntrySet().fastIterator();

      while (objectIterator.hasNext()) {
         it.unimi.dsi.fastutil.longs.Long2LongMap.Entry mapEntry = (it.unimi.dsi.fastutil.longs.Long2LongMap.Entry)objectIterator.next();
         long longVal6 = mapEntry.getLongKey();
         int num3 = Math.max(Math.abs(computeInt(longVal6) - i), Math.abs(computeIntAlt(longVal6) - j));
         if (num3 > 15) {
            long longVal7 = this.long2LongOpenHashMapAlt.get(longVal6);
            if (longVal7 == Long.MIN_VALUE) {
               this.long2LongOpenHashMapAlt.put(longVal6, l);
            } else if (l - longVal7 > 300000L) {
               objectIterator.remove();
               this.long2LongOpenHashMapAlt.remove(longVal6);
            }
         }
      }
   }

   public void applyEx(long l) {
      ObjectIterator objectIterator = this.long2LongOpenHashMap.long2LongEntrySet().iterator();

      while (objectIterator.hasNext()) {
         it.unimi.dsi.fastutil.longs.Long2LongMap.Entry mapEntry = (it.unimi.dsi.fastutil.longs.Long2LongMap.Entry)objectIterator.next();
         if (mapEntry.getLongValue() == -9223372036854775807L) {
            mapEntry.setValue(l);
         }
      }
   }

   public void apply(long l, boolean bl) {
      this.flagAlt = false;
      this.longVal_15 = l;
      this.flagExtra = false;
      if (!this.list.isEmpty()) {
         World world2 = this.list.get(this.list.size() - 1).world;
         this.list.removeIf(arg -> arg.world != world2 || !bl && arg.entity.isRemoved());
         Iterator iter = this.arrayDequeAlt.iterator();

         while (iter.hasNext()) {
            long[] longValArr = (long[])iter.next();
            int num = 0;

            for (WorldComponent33.Entry2 entry2 : this.list) {
               if (matches(longValArr, entry2.count, entry2.longVal)) {
                  num++;
               }
            }

            if (num != 0) {
               if (num * 5 >= this.list.size() * 3) {
                  iter.remove();
               } else {
                  this.list.removeIf(arg -> matches(longValArr, arg.count, arg.longVal));
               }
            }
         }

         IntArrayList intArrayList2 = new IntArrayList();

         for (WorldComponent33.Entry2 entry22 : this.list) {
            intArrayList2.add(entry22.count);
         }

         long longVal2 = computeLong(intArrayList2);
         if (longVal2 == Long.MIN_VALUE) {
            this.list.clear();
            this.applyEx(Long.MIN_VALUE);
         } else {
            long longVal3 = longVal2;

            for (int num2 = intArrayList2.size() - 1; num2 >= 0; num2--) {
               int num3 = intArrayList2.getInt(num2);
               if (num3 <= longVal2) {
                  if (longVal3 - num3 > 20000L) {
                     break;
                  }

                  longVal3 = num3;
               }
            }

            this.longValMain = longVal2;
            this.longValSub = l;
            this.longValExtra = longVal3;
            this.apply_10(l);
            boolean flag2 = this.longValAlt != Long.MIN_VALUE
               && this.longVal != Long.MIN_VALUE
               && l - this.longVal <= 300000L
               && longVal2 >= this.longValAlt - 50000L
               && longVal2 <= this.longValAlt + 30000.0 * ((l - this.longValNext) / 1000.0) + 200000.0;
            long longVal4 = longVal3;
            ObjectIterator objectIterator = this.long2LongOpenHashMap.long2LongEntrySet().iterator();

            while (objectIterator.hasNext()) {
               it.unimi.dsi.fastutil.longs.Long2LongMap.Entry mapEntry = (it.unimi.dsi.fastutil.longs.Long2LongMap.Entry)objectIterator.next();
               if (mapEntry.getLongValue() == -9223372036854775807L) {
                  mapEntry.setValue(flag2 && this.longOpenHashSet.contains(mapEntry.getLongKey()) ? Long.MIN_VALUE : longVal4);
               }
            }

            this.flagNext = true;

            for (WorldComponent33.Entry2 entry23 : this.list) {
               if (entry23.count <= longVal2) {
                  this.apply(entry23, l);
               }
            }

            this.flagNext = false;
            this.longValCore = l;
            this.list.clear();
         }
      }
   }

   public void apply(WorldComponent33.Entry2 arg, long l) {
      Entity entity2 = arg.entity;
      if (!(entity2 instanceof TameableEntity tameableEntity && tameableEntity.isTamed() && tameableEntity.getOwner() == this.mc.player)) {
         if (!this.flagNext) {
            if (arg.world != this.mc.world) {
               return;
            }

            if (this.matches(arg.count, arg.longVal)) {
               return;
            }
         }

         long longVal2 = this.long2LongOpenHashMap.get(computeLong(arg.countAlt, arg.countNext));
         if (longVal2 != Long.MAX_VALUE && longVal2 != Long.MIN_VALUE && longVal2 != -9223372036854775807L) {
            int num = arg.flag ? 5 : 2;
            long longVal3 = longVal2;

            for (int num2 = -num; num2 <= num; num2++) {
               for (int num3 = -num; num3 <= num; num3++) {
                  long longVal4 = this.long2LongOpenHashMap.get(computeLong(arg.countAlt + num2, arg.countNext + num3));
                  if (longVal4 != Long.MAX_VALUE && longVal4 != Long.MIN_VALUE && longVal4 != -9223372036854775807L && longVal4 < longVal3) {
                     longVal3 = longVal4;
                  }
               }
            }

            long longVal5 = longVal3 - arg.count;
            double dVal = longVal5 / this.value;
            if (this.ref_32.getBoolean()) {
               String str = dVal > 0.0 ? formatText(dVal) : "0s";
               GuiComponent27.applyNext("§7[PB Test] §f" + entity2.getName().getString() + " §eage=" + str + " §8(diff=" + longVal5 + ", id=" + arg.count + ")");
            }

            if (this.ref_19.getBoolean() && longVal5 > 0L && dVal >= 3.0 && (this.flag || longVal5 >= 8000L)) {
               this.ref_37.apply(new ScanComponent5.Entry5(arg.count, arg.countAlt, arg.countNext, l));
            }

            if (!(dVal >= this.ref.getDoubleMain()) || !this.flag && longVal5 < 25000L) {
               if (arg.count >= longVal2 && arg.flagAlt && arg.countMain >= 5 && !(entity2 instanceof AnimalEntity animalEntity && animalEntity.isBaby())) {
                  this.longValCore = l;
                  if (this.long2LongOpenHashMapNext.size() >= 6000) {
                     this.applyNext(l);
                  }

                  this.long2LongOpenHashMapNext.put(computeLong(arg.countAlt, arg.countNext), l);
                  if (!this.listNext.isEmpty()) {
                     this.flagSub = true;
                  }
               } else if (arg.count >= longVal2) {
                  this.longValCore = l;
               }
            } else {
               if (this.listAlt.size() >= 600) {
                  this.listAlt.removeFirst();
               }

               this.listAlt
                  .add(
                     new WorldComponent33.Entry(
                        arg.count, arg.text, arg.value, arg.valueAlt, arg.valueNext, arg.countAlt, arg.countNext, longVal5, dVal, this.flag, l
                     )
                  );
               this.ref_37.apply(new ScanComponent5.Entry5(arg.count, arg.countAlt, arg.countNext, l));
               this.flagSub = true;
            }
         }
      }
   }

   public boolean matches(long l) {
      long longVal2 = this.refNext.getDoubleMain().longValue() * 60000L;
      boolean flag2 = this.listAlt.removeIf(arg -> l - arg.longValAlt > longVal2);
      if (this.countNext % 20 == 0
         && this.long2LongOpenHashMapNext.long2LongEntrySet().removeIf(entry -> l - entry.getLongValue() > longVal2)
         && !this.listNext.isEmpty()) {
         flag2 = true;
      }

      return flag2;
   }

   public void applyNext(long l) {
      long longVal2 = this.refNext.getDoubleMain().longValue() * 60000L;
      this.long2LongOpenHashMapNext.long2LongEntrySet().removeIf(entry -> l - entry.getLongValue() > longVal2);
      if (this.long2LongOpenHashMapNext.size() >= 4500) {
         long[] longValArr = this.long2LongOpenHashMapNext.values().toLongArray();
         Arrays.sort(longValArr);
         long longVal3 = longValArr[longValArr.length / 2];
         this.long2LongOpenHashMapNext.long2LongEntrySet().removeIf(entry -> entry.getLongValue() < longVal3);
         if (!this.listNext.isEmpty()) {
            this.flagSub = true;
         }
      }
   }

   public void applyAlt(long l) {
      this.listNext.clear();
      byte byteVal = 20;

      for (WorldComponent33.Entry mapEntry : this.listAlt) {
         WorldComponent33.Part part = null;

         for (WorldComponent33.Part part2 : this.listNext) {
            if (Math.max(part2.countNext, mapEntry.countAlt) - Math.min(part2.countAlt, mapEntry.countAlt) <= 20
               && Math.max(part2.countSub, mapEntry.countNext) - Math.min(part2.countMain, mapEntry.countNext) <= 20) {
               part = part2;
               break;
            }
         }

         if (part == null) {
            part = new WorldComponent33.Part();
            part.countAlt = part.countNext = mapEntry.countAlt;
            part.countMain = part.countSub = mapEntry.countNext;
            this.listNext.add(part);
         }

         part.list.add(mapEntry);
         part.countAlt = Math.min(part.countAlt, mapEntry.countAlt);
         part.countNext = Math.max(part.countNext, mapEntry.countAlt);
         part.countMain = Math.min(part.countMain, mapEntry.countNext);
         part.countSub = Math.max(part.countSub, mapEntry.countNext);
         part.longVal = Math.min(part.longVal, mapEntry.longValAlt);
         part.longValAlt = Math.max(part.longValAlt, mapEntry.longValAlt);
         part.value = Math.max(part.value, mapEntry.valueMain);
         part.flag = part.flag | mapEntry.flag;
         if (mapEntry.flag) {
            long longVal2 = mapEntry.longValAlt - Math.round(mapEntry.valueMain * 1000.0);
            part.longValNext = part.longValNext == Long.MIN_VALUE ? longVal2 : Math.min(part.longValNext, longVal2);
         }
      }

      for (WorldComponent33.Part part3 : this.listNext) {
         this.applyAlt(part3, l);
      }
   }

   public void applyAlt(WorldComponent33.Part arg, long l) {
      int num = arg.countNext - 10;
      int num2 = arg.countAlt + 10;
      int num3 = arg.countSub - 10;
      int num4 = arg.countMain + 10;
      int num5 = num2 - num + 1;
      int num6 = num4 - num3 + 1;
      int num7 = 0;
      int num8 = Math.max(1, this.long2LongOpenHashMapNext.size());
      int[] numArr = new int[num8];
      int[] numArr2 = new int[num8];
      int[] numArr3 = new int[num8];
      ObjectIterator objectIterator = this.long2LongOpenHashMapNext.long2LongEntrySet().iterator();

      while (objectIterator.hasNext()) {
         it.unimi.dsi.fastutil.longs.Long2LongMap.Entry mapEntry = (it.unimi.dsi.fastutil.longs.Long2LongMap.Entry)objectIterator.next();
         long longVal2 = mapEntry.getLongValue();
         if (longVal2 >= arg.longValNext) {
            int num9 = computeInt(mapEntry.getLongKey());
            int num10 = computeIntAlt(mapEntry.getLongKey());
            if (ScanComponent2.matches(num, num3, num5, num6, num9, num10, 8)) {
               numArr[num7] = num9;
               numArr2[num7] = num10;
               numArr3[num7] = l - longVal2 <= 300000L ? 2 : 1;
               num7++;
            }
         }
      }

      int[] numArr4 = ScanComponent2.compute(num, num3, num5, num6, numArr, numArr2, numArr3, num7, 8);
      int num11 = Integer.MAX_VALUE;

      for (int num12 : numArr4) {
         num11 = Math.min(num11, num12);
      }

      arg.count_8 = num7;
      arg.longArrayList.clear();
      double dVal = 0.0;
      double dVal2 = 0.0;

      for (int num13 = 0; num13 < num6; num13++) {
         for (int num14 = 0; num14 < num5; num14++) {
            if (numArr4[num14 + num13 * num5] == num11) {
               arg.longArrayList.add(computeLong(num + num14, num3 + num13));
               dVal += num + num14 + 0.5;
               dVal2 += num3 + num13 + 0.5;
            }
         }
      }

      int num15 = arg.longArrayList.size();
      arg.count_9 = num15;
      double dVal3 = dVal / num15;
      double dVal4 = dVal2 / num15;
      int num16 = (int)Math.floor(dVal3);
      int num17 = (int)Math.floor(dVal4);
      if (num16 < num || num16 > num2 || num17 < num3 || num17 > num4 || numArr4[num16 - num + (num17 - num3) * num5] != num11) {
         double dVal5 = Double.MAX_VALUE;

         for (int num18 = 0; num18 < num15; num18++) {
            long longVal3 = arg.longArrayList.getLong(num18);
            double dVal6 = computeInt(longVal3) + 0.5 - dVal3;
            double dVal7 = computeIntAlt(longVal3) + 0.5 - dVal4;
            double dVal8 = dVal6 * dVal6 + dVal7 * dVal7;
            if (dVal8 < dVal5) {
               dVal5 = dVal8;
               num16 = computeInt(longVal3);
               num17 = computeIntAlt(longVal3);
            }
         }

         dVal3 = num16 + 0.5;
         dVal4 = num17 + 0.5;
      }

      arg.countExtra = num16;
      arg.countCore = num17;
      arg.valueAlt = dVal3 * 16.0;
      arg.valueNext = dVal4 * 16.0;
      int num19 = 0;

      for (int num20 = 0; num20 < num15; num20++) {
         long longVal4 = arg.longArrayList.getLong(num20);
         num19 = Math.max(num19, (int)Math.ceil(Math.max(Math.abs(computeInt(longVal4) + 0.5 - dVal3), Math.abs(computeIntAlt(longVal4) + 0.5 - dVal4))));
      }

      arg.countAux = Math.max(2, num19);
   }

   public void applySub(long l) {
      for (WorldComponent33.Part part : this.listNext) {
         if (!part.list.isEmpty()) {
            int num = part.list.get(0).count;
            if (this.intOpenHashSetAlt.contains(num)) {
               this.apply(part, l);
            } else if ((part.list.size() >= this.refAlt.getDoubleMain().intValue() || !(part.value < 120.0))
               && l - part.longVal >= 500L
               && (part.longVal <= this.longValCore || l - part.longVal >= 20000L)) {
               this.intOpenHashSetAlt.add(num);
               int num2 = (int)Math.round(part.valueAlt);
               int num3 = (int)Math.round(part.valueNext);
               if (this.ref_15.getBoolean() && (this.ref_36.get() == ScanComponent.Mode.REF || this.ref_36.get() == ScanComponent.Mode.REFExtra)) {
                  ArrayList list2 = new ArrayList(part.longArrayList.size());

                  for (int num4 = 0; num4 < part.longArrayList.size(); num4++) {
                     long longVal2 = part.longArrayList.getLong(num4);
                     list2.add(new ScanComponent.Entry4(computeInt(longVal2), computeIntAlt(longVal2)));
                  }

                  this.ref_36
                     .apply(
                        l,
                        part.valueAlt,
                        part.valueNext,
                        list2,
                        new ScanComponent.Entry6(this.ref_17.getDoubleMain().intValue(), 48, (long)(this.ref_16.getDoubleMain() * 1000.0), 3.0)
                     );
               }

               if (this.compute(num2, num3, l) != null) {
                  this.apply(part, l);
               } else {
                  part.count = ++this.countMain;
                  this.listMain.add(new long[]{num2, num3, l, part.count_9, part.countAux, l, part.count});
                  String str = "Find "
                     + part.count
                     + ": player in this area, around "
                     + num2
                     + ", "
                     + num3
                     + " (within "
                     + formatText(part.countAux)
                     + ")."
                     + (part.flag ? " Here for at least " + formatText(part.value) + "." : "")
                     + " Most likely right at the middle (the bright square). Fly around it to narrow it down.";
                  if (this.refMain.getBoolean()) {
                     GuiComponent27.applyNext("§d[Player Bypass]§r " + str);
                  }

                  if (this.refSub.getBoolean()) {
                     NotifyComponent.apply("Player Activity Detected", "around " + num2 + ", " + num3, NotifyComponent.Mode.BT);
                  }

                  this.update_11();
                  this.applyNext("find #" + part.count);
                  if (this.refCore.getBoolean()) {
                     WorldComponent17 worldComponent17 = RegistryComponent.REF.compute(WorldComponent17.class);
                     if (worldComponent17 != null) {
                        worldComponent17.apply("Player #" + part.count, num2, this.ref_34.getDoubleMain().intValue(), num3);
                     }
                  }
               }
            }
         }
      }
   }

   public void apply(WorldComponent33.Part arg, long l) {
      int num = (int)Math.round(arg.valueAlt);
      int num2 = (int)Math.round(arg.valueNext);
      long[] longValArr = this.compute(num, num2, l);
      if (longValArr != null) {
         longValArr[2] = l;
         arg.count = (int)longValArr[6];
         long longVal2 = longValArr[4];
         boolean flag2 = arg.count_9 * 2L <= longValArr[3] || arg.countAux <= longVal2 - (longVal2 <= 3L ? 1 : 2);
         if (flag2 && l - longValArr[5] >= 8000L) {
            longValArr[0] = num;
            longValArr[1] = num2;
            longValArr[3] = arg.count_9;
            longValArr[4] = arg.countAux;
            longValArr[5] = l;
            String str = "Find " + arg.count + " narrowed down: around " + num + ", " + num2 + " (within " + formatText(arg.countAux) + ").";
            if (this.refMain.getBoolean()) {
               GuiComponent27.applyNext("§d[Player Bypass]§r " + str);
            }

            if (this.refCore.getBoolean()) {
               WorldComponent17 worldComponent17 = RegistryComponent.REF.compute(WorldComponent17.class);
               if (worldComponent17 != null) {
                  worldComponent17.apply("Player #" + arg.count, num, this.ref_34.getDoubleMain().intValue(), num2);
               }
            }
         }
      }
   }

   public long[] compute(int i, int j, long l) {
      long longVal2 = this.refNext.getDoubleMain().longValue() * 60000L;
      this.listMain.removeIf(ls -> l - ls[2] > longVal2);

      for (long[] longValArr : this.listMain) {
         if (Math.abs(longValArr[0] - i) <= 96L && Math.abs(longValArr[1] - j) <= 96L) {
            return longValArr;
         }
      }

      return null;
   }

   public void update_11() {
      if (this.refExtra.getBoolean()) {
         if (this.mc.getSoundManager() != null) {
            this.mc.getSoundManager().play(PositionedSoundInstance.ui(SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP, 1.0F, 1.0F));
         }
      }
   }

   public void applyNext(String string) {
      if (this.ref_25.getBoolean() && this.ref_23.getBoolean()) {
         this.ref_23.apply(false);
         this.flagCore = true;
         this.flagExtra = false;
         if (this.refMain.getBoolean()) {
            GuiComponent27.applyNext("§d[Player Bypass]§r Auto TP stopped (" + string + ").");
         }
      }
   }

   public void apply(PlayerEntity playerEntity, int i, long l) {
      WorldComponent33.Part2 part2 = null;

      for (WorldComponent33.Part2 part22 : this.listSub) {
         if (part22.count == i) {
            part2 = part22;
            break;
         }
      }

      if (part2 == null) {
         if (this.listSub.size() >= 64) {
            this.listSub.remove(0);
         }

         part2 = new WorldComponent33.Part2(i, playerEntity.getName().getString());
         part2.longVal = l;
         this.listSub.add(part2);
         this.update_11();
         this.applyNext("player sighted: " + part2.text);
      }

      part2.entity = playerEntity;
      part2.flag = false;
      part2.value = playerEntity.getX();
      part2.valueAlt = playerEntity.getY();
      part2.valueNext = playerEntity.getZ();
      part2.longValAlt = l;
   }

   public void apply(long l) {
      long longVal2 = this.refNext.getDoubleMain().longValue() * 60000L;
      Iterator iter = this.listSub.iterator();

      while (iter.hasNext()) {
         WorldComponent33.Part2 part2 = (WorldComponent33.Part2)iter.next();
         if (part2.flag) {
            if (l - part2.longValAlt > longVal2) {
               iter.remove();
            }
         } else if (!part2.entity.isRemoved() && part2.entity.getEntityWorld() == this.mc.world) {
            part2.value = part2.entity.getX();
            part2.valueAlt = part2.entity.getY();
            part2.valueNext = part2.entity.getZ();
            part2.longValAlt = l;
         } else {
            part2.flag = true;
         }
      }
   }

   public void updateMain() {
      for (WorldComponent33.Part2 part2 : this.listSub) {
         if (!part2.flagAlt) {
            int num = (int)Math.floor(part2.value) >> 4;
            int num2 = (int)Math.floor(part2.valueNext) >> 4;

            for (WorldComponent33.Part part : this.listNext) {
               if (this.intOpenHashSetAlt.contains(part.list.get(0).count)
                  && num >= part.countAlt - 10
                  && num <= part.countNext + 10
                  && num2 >= part.countMain - 10
                  && num2 <= part.countSub + 10) {
                  part2.flagAlt = true;
                  String str = "A player showed up in that area: "
                     + part2.text
                     + " at "
                     + (int)Math.floor(part2.value)
                     + ", "
                     + (int)Math.floor(part2.valueAlt)
                     + ", "
                     + (int)Math.floor(part2.valueNext)
                     + (part2.flag ? " (out of view again)." : ".");
                  if (this.refMain.getBoolean()) {
                     GuiComponent27.applyNext("§d[Player Bypass]§r " + str);
                  }
                  break;
               }
            }
         }
      }
   }

   public void apply_10(long l) {
      if (this.longVal_9 == Long.MIN_VALUE) {
         this.longVal_8 = this.longVal_10 = this.longValMain;
         this.longVal_9 = this.longVal_11 = l;
      } else {
         if (l - this.longVal_9 >= 45000L) {
            double dVal = (this.longValMain - this.longVal_8) / ((l - this.longVal_9) / 1000.0);
            if (dVal >= 150.0 && dVal <= 12000.0) {
               this.value = dVal;
               this.flag = true;
            }
         }

         if (l - this.longVal_11 >= 90000L) {
            if (l - this.longVal_9 >= 180000L) {
               this.longVal_8 = this.longVal_10;
               this.longVal_9 = this.longVal_11;
            }

            this.longVal_10 = this.longValMain;
            this.longVal_11 = l;
         }
      }
   }

   public void updateExtra() {
      if (!this.long2LongOpenHashMap.isEmpty() && this.longValMain != Long.MIN_VALUE) {
         this.longOpenHashSet.clear();
         ObjectIterator objectIterator = this.long2LongOpenHashMap.long2LongEntrySet().iterator();

         while (objectIterator.hasNext()) {
            long longVal2 = ((it.unimi.dsi.fastutil.longs.Long2LongMap.Entry)objectIterator.next()).getLongKey();
            if (this.long2LongOpenHashMapAlt.get(longVal2) == Long.MIN_VALUE) {
               this.longOpenHashSet.add(longVal2);
            }
         }

         this.longVal = System.currentTimeMillis();
         this.longValAlt = this.longValMain;
         this.longValNext = this.longValSub;
      }
   }

   public void updateSub() {
      if (this.longVal != Long.MIN_VALUE && this.longValAlt != Long.MIN_VALUE) {
         try {
            File file2 = new File(this.mc.runDirectory, "player-bypass-held.txt");
            StringBuilder sb = new StringBuilder();
            sb.append(this.longVal).append(' ').append(this.longValAlt).append(' ').append(this.longValNext).append('\n');
            LongIterator longIterator = this.longOpenHashSet.iterator();

            while (longIterator.hasNext()) {
               sb.append(longIterator.nextLong()).append(' ');
            }

            Files.writeString(file2.toPath(), sb.toString());
         } catch (Throwable err) {
         }
      }
   }

   public void updateEx() {
      try {
         File file2 = new File(this.mc.runDirectory, "player-bypass-held.txt");
         if (!file2.exists()) {
            file2 = new File(this.mc.runDirectory, "player-bypass-v2-held.txt");
         }

         if (!file2.exists()) {
            return;
         }

         String[] strArr = Files.readString(file2.toPath()).split("\n", 2);
         String[] strArr2 = strArr[0].trim().split(" ");
         long longVal2 = Long.parseLong(strArr2[0]);
         if (System.currentTimeMillis() - longVal2 > 300000L) {
            return;
         }

         this.longOpenHashSet.clear();
         if (strArr.length > 1) {
            for (String str : strArr[1].trim().split(" ")) {
               if (!str.isEmpty()) {
                  this.longOpenHashSet.add(Long.parseLong(str));
               }
            }
         }

         this.longVal = longVal2;
         this.longValAlt = Long.parseLong(strArr2[1]);
         this.longValNext = Long.parseLong(strArr2[2]);
      } catch (Throwable err) {
      }
   }

   public static boolean matches(Entity entity) {
      int num = entity.getId();
      if (num <= 0 || num >= 1500000000) {
         return false;
      } else {
         return !(entity instanceof PlayerEntity) && !(entity instanceof ArmorStandEntity)
            ? entity instanceof LivingEntity
               || entity instanceof AbstractDecorationEntity
               || entity instanceof VehicleEntity
               || entity instanceof EndCrystalEntity
            : false;
      }
   }

   public static long computeLong(IntArrayList intArrayList) {
      if (intArrayList.isEmpty()) {
         return Long.MIN_VALUE;
      }

      intArrayList.sort(null);
      int num = intArrayList.size() - 1;

      while (num >= 2 && intArrayList.getInt(num) - intArrayList.getInt(num - 1) > 2000000) {
         num--;
      }

      return intArrayList.getInt(num);
   }

   public static String formatText(int i) {
      return i + (i == 1 ? " chunk" : " chunks");
   }

   public static String formatText(double d) {
      if (d < 90.0) {
         return Math.round(d) + " s";
      } else {
         return d < 5400.0 ? Math.round(d / 60.0) + " min" : String.format(Locale.ROOT, "%.1f h", d / 3600.0);
      }
   }

   public static long computeLong(int i, int j) {
      return i & 4294967295L | (j & 4294967295L) << 32;
   }

   public static int computeInt(long l) {
      return (int)(l & 4294967295L);
   }

   public static int computeIntAlt(long l) {
      return (int)(l >>> 32);
   }

   @KuroEvent6
   public void apply(CfgComponent11 arg) {
      if (this.check_36() && this.mc.world != null && this.mc.player != null) {
         try {
            Vec3d vec = GlComponent2.computeCamera(this.mc.gameRenderer).getCameraPos();
            net.minecraft.client.util.math.MatrixStack.Entry mapEntry = new net.minecraft.client.util.math.MatrixStack.Entry();
            RenderLayer renderLayer = RenderComponent15.getRenderLayerMain();
            RenderLayer renderLayer2 = RenderComponent15.getRenderLayerAlt();
            RenderComponent5 renderComponent5 = new RenderComponent5();
            RenderComponent5 renderComponent52 = new RenderComponent5();
            ClickGUIModule clickGUIModule = RegistryComponent.REF.compute(ClickGUIModule.class);
            int num = clickGUIModule != null ? clickGUIModule.getIntAlt() : -7632130;
            int num2 = this.ref_31.getBoolean() ? num : this.ref_33.getInteger();
            float fVal = (num2 >> 16 & 0xFF) / 255.0F;
            float fVal2 = (num2 >> 8 & 0xFF) / 255.0F;
            float fVal3 = (num2 & 0xFF) / 255.0F;
            float fVal4 = this.ref_31.getBoolean() ? 0.22F : Math.max(0.15F, (num2 >> 24 & 0xFF) / 255.0F);
            float fVal5 = (num >> 16 & 0xFF) / 255.0F;
            float fVal6 = (num >> 8 & 0xFF) / 255.0F;
            float fVal7 = (num & 0xFF) / 255.0F;
            boolean flag2 = "3D".equals(this.ref_8.getTextMain());
            double dVal = this.mc.world.getBottomY();
            double dVal2 = this.mc.world.getTopYInclusive() + 1.0;
            double dVal3 = this.ref_34.getDoubleMain();
            int num3 = 0;
            ScanComponent5.Entry2 entry2 = this.ref_19.getBoolean() ? this.ref_37.get() : null;
            if (this.ref_9.getBoolean()) {
               for (WorldComponent33.Part part : this.listNext) {
                  if (!part.list.isEmpty()) {
                     int num4 = part.list.get(0).count;
                     if (this.intOpenHashSetAlt.contains(num4)) {
                        boolean flag3 = entry2 != null
                           && entry2.checkAlt()
                           && (part.count == entry2.countNextAlt() || entry2.countNextAlt() <= 1 && this.listNext.size() == 1);
                        if (!flag3 && !this.refAux.matches("Modern")) {
                           int num5 = (int)Math.floor(part.valueAlt / 16.0);
                           int num6 = (int)Math.floor(part.valueNext / 16.0);
                           boolean flag4 = false;
                           LongArrayList longArrayList2 = part.longArrayList;

                           for (int num7 = 0; num7 < longArrayList2.size(); num7++) {
                              long longVal2 = longArrayList2.getLong(num7);
                              int num8 = computeInt(longVal2);
                              int num9 = computeIntAlt(longVal2);
                              boolean flag5 = num8 == num5 && num9 == num6;
                              if (flag5) {
                                 flag4 = true;
                              }

                              double dVal4 = (num8 << 4) - vec.x;
                              double dVal5 = (num9 << 4) - vec.z;
                              double dVal6 = (num8 + 1 << 4) - vec.x;
                              double dVal7 = (num9 + 1 << 4) - vec.z;
                              float fVal8 = flag5 ? fVal5 : fVal;
                              float fVal9 = flag5 ? fVal6 : fVal2;
                              float fVal10 = flag5 ? fVal7 : fVal3;
                              float fVal11 = flag5 ? Math.max(fVal4, 0.42F) : fVal4;
                              if (flag2) {
                                 double dVal8 = dVal - vec.y;
                                 double dVal9 = dVal2 - vec.y;
                                 this.apply(
                                    mapEntry,
                                    renderComponent52,
                                    (float)dVal4,
                                    (float)dVal8,
                                    (float)dVal5,
                                    (float)dVal6,
                                    (float)dVal9,
                                    (float)dVal7,
                                    fVal8,
                                    fVal9,
                                    fVal10,
                                    flag5 ? 1.0F : 0.7F
                                 );
                              } else {
                                 double dVal10 = (flag5 ? dVal3 + 0.04 : dVal3) - vec.y;
                                 this.apply(mapEntry, renderComponent5, dVal4, dVal10, dVal5, dVal6, dVal7, fVal8, fVal9, fVal10, fVal11);
                                 this.apply(
                                    mapEntry,
                                    renderComponent52,
                                    (float)dVal4,
                                    (float)dVal10,
                                    (float)dVal5,
                                    (float)dVal6,
                                    (float)(dVal10 + 0.05),
                                    (float)dVal7,
                                    fVal8,
                                    fVal9,
                                    fVal10,
                                    flag5 ? 1.0F : 0.85F
                                 );
                              }

                              num3++;
                           }

                           if (!flag4) {
                              double dVal11 = (num5 << 4) - vec.x;
                              double dVal12 = (num6 << 4) - vec.z;
                              double dVal13 = (num5 + 1 << 4) - vec.x;
                              double dVal14 = (num6 + 1 << 4) - vec.z;
                              if (flag2) {
                                 this.apply(
                                    mapEntry,
                                    renderComponent52,
                                    (float)dVal11,
                                    (float)(dVal - vec.y),
                                    (float)dVal12,
                                    (float)dVal13,
                                    (float)(dVal2 - vec.y),
                                    (float)dVal14,
                                    fVal5,
                                    fVal6,
                                    fVal7,
                                    1.0F
                                 );
                              } else {
                                 double dVal15 = dVal3 + 0.04 - vec.y;
                                 this.apply(mapEntry, renderComponent5, dVal11, dVal15, dVal12, dVal13, dVal14, fVal5, fVal6, fVal7, 0.42F);
                                 this.apply(
                                    mapEntry,
                                    renderComponent52,
                                    (float)dVal11,
                                    (float)dVal15,
                                    (float)dVal12,
                                    (float)dVal13,
                                    (float)(dVal15 + 0.05),
                                    (float)dVal14,
                                    fVal5,
                                    fVal6,
                                    fVal7,
                                    1.0F
                                 );
                              }

                              num3++;
                           }
                        }

                        double dVal16 = flag3 ? entry2.value_8Alt() : part.valueAlt;
                        double dVal17 = flag3 ? entry2.getDoubleAlt() : part.valueNext;
                        if (this.ref_10.getBoolean()) {
                           float fVal12 = (float)(dVal16 - vec.x);
                           float fVal13 = (float)(dVal17 - vec.z);
                           this.applyAlt(mapEntry, renderComponent52, fVal12, (float)(dVal - vec.y), fVal13, fVal12, (float)(dVal2 - vec.y), fVal13, fVal, fVal2, fVal3, 0.95F);
                           num3++;
                        }

                        if (this.ref_11.getBoolean() && !this.refAux.matches("Modern")) {
                           float fVal14 = (float)(dVal16 - vec.x);
                           float fVal15 = (float)(dVal3 - vec.y);
                           float fVal16 = (float)(dVal17 - vec.z);
                           this.applyAlt(mapEntry, renderComponent52, 0.0F, 0.0F, 0.0F, fVal14, fVal15, fVal16, fVal, fVal2, fVal3, 0.85F);
                           num3++;
                        }
                     }
                  }
               }
            }

            if (entry2 != null && this.ref_21.getBoolean()) {
               float fVal17 = fVal5;
               float fVal18 = fVal6;
               float fVal19 = fVal7;
               double dVal18 = entry2.value_8Alt() - vec.x;
               double dVal19 = entry2.getDoubleAlt() - vec.z;
               double dVal20 = this.mc.player.getY() - 2.0 - vec.y;
               double dVal21 = entry2.getDoubleSub();
               double dVal22 = Math.max(3.0, Math.min(12.0, dVal21 * 0.05));
               float fVal20 = (float)(dVal20 + dVal22);
               byte byteVal = 96;

               for (int num10 = 0; num10 < byteVal; num10++) {
                  double dVal23 = (Math.PI * 2) * num10 / byteVal;
                  double dVal24 = (Math.PI * 2) * (num10 + 1) / byteVal;
                  float fVal21 = (float)(dVal18 + Math.cos(dVal23) * dVal21);
                  float fVal22 = (float)(dVal19 + Math.sin(dVal23) * dVal21);
                  float fVal23 = (float)(dVal18 + Math.cos(dVal24) * dVal21);
                  float fVal24 = (float)(dVal19 + Math.sin(dVal24) * dVal21);
                  this.apply(mapEntry, renderComponent5, fVal21, fVal22, fVal23, fVal24, (float)dVal20, fVal20, fVal17, fVal18, fVal19, 0.32F, 0.0F);
                  this.applyAlt(mapEntry, renderComponent52, fVal21, (float)dVal20, fVal22, fVal23, (float)dVal20, fVal24, fVal17, fVal18, fVal19, 0.95F);
                  this.applyAlt(mapEntry, renderComponent52, fVal21, fVal20, fVal22, fVal23, fVal20, fVal24, fVal17, fVal18, fVal19, 0.25F);
                  if (num10 % 8 == 0) {
                     this.applyAlt(mapEntry, renderComponent52, fVal21, (float)dVal20, fVal22, fVal21, fVal20, fVal22, fVal17, fVal18, fVal19, 0.45F);
                  }
               }

               if (entry2.flagMainAlt()) {
                  double dVal25 = entry2.getDoubleNext() - vec.x;
                  double dVal26 = entry2.getDoubleExtra() - vec.z;
                  double dVal27 = this.mc.player.getX() - vec.x;
                  double dVal28 = this.mc.player.getZ() - vec.z;
                  byte byteVal2 = 16;

                  for (byte byteVal3 = 0; byteVal3 < byteVal2; byteVal3 += 2) {
                     double dVal29 = (double)byteVal3 / byteVal2;
                     double dVal30 = (double)(byteVal3 + 1) / byteVal2;
                     this.applyAlt(
                        mapEntry,
                        renderComponent52,
                        (float)(dVal27 + (dVal25 - dVal27) * dVal29),
                        (float)dVal20,
                        (float)(dVal28 + (dVal26 - dVal28) * dVal29),
                        (float)(dVal27 + (dVal25 - dVal27) * dVal30),
                        (float)dVal20,
                        (float)(dVal28 + (dVal26 - dVal28) * dVal30),
                        fVal17,
                        fVal18,
                        fVal19,
                        0.75F
                     );
                  }

                  float fVal25 = 4.0F;
                  this.applyAlt(
                     mapEntry,
                     renderComponent52,
                     (float)(dVal25 - fVal25),
                     (float)dVal20,
                     (float)dVal26,
                     (float)dVal25,
                     (float)dVal20,
                     (float)(dVal26 - fVal25),
                     1.0F,
                     1.0F,
                     1.0F,
                     0.95F
                  );
                  this.applyAlt(
                     mapEntry,
                     renderComponent52,
                     (float)dVal25,
                     (float)dVal20,
                     (float)(dVal26 - fVal25),
                     (float)(dVal25 + fVal25),
                     (float)dVal20,
                     (float)dVal26,
                     1.0F,
                     1.0F,
                     1.0F,
                     0.95F
                  );
                  this.applyAlt(
                     mapEntry,
                     renderComponent52,
                     (float)(dVal25 + fVal25),
                     (float)dVal20,
                     (float)dVal26,
                     (float)dVal25,
                     (float)dVal20,
                     (float)(dVal26 + fVal25),
                     1.0F,
                     1.0F,
                     1.0F,
                     0.95F
                  );
                  this.applyAlt(
                     mapEntry,
                     renderComponent52,
                     (float)dVal25,
                     (float)dVal20,
                     (float)(dVal26 + fVal25),
                     (float)(dVal25 - fVal25),
                     (float)dVal20,
                     (float)dVal26,
                     1.0F,
                     1.0F,
                     1.0F,
                     0.95F
                  );
                  this.applyAlt(
                     mapEntry, renderComponent52, (float)dVal25, (float)dVal20, (float)dVal26, (float)dVal25, (float)(dVal20 + 24.0), (float)dVal26, fVal17, fVal18, fVal19, 0.8F
                  );
               }

               List list2 = this.ref_37.getList();
               if (!list2.isEmpty() || entry2.checkAlt()) {
                  LongOpenHashSet longOpenHashSet2 = new LongOpenHashSet();
                  double dVal31 = 64.0 - vec.y;

                  for (int[] numArr : (Iterable<int[]>)list2) {
                     int num11 = numArr[0];
                     int num12 = numArr[1];
                     if (longOpenHashSet2.add(computeLong(num11, num12))) {
                        double dVal32 = (num11 - 1 << 4) - vec.x;
                        double dVal33 = (num12 - 1 << 4) - vec.z;
                        double dVal34 = (num11 + 2 << 4) - vec.x;
                        double dVal35 = (num12 + 2 << 4) - vec.z;
                        this.apply(mapEntry, renderComponent5, dVal32, dVal31, dVal33, dVal34, dVal35, fVal17, fVal18, fVal19, 0.25F);
                        this.apply(
                           mapEntry,
                           renderComponent52,
                           (float)dVal32,
                           (float)dVal31,
                           (float)dVal33,
                           (float)dVal34,
                           (float)(dVal31 + 0.1),
                           (float)dVal35,
                           fVal17,
                           fVal18,
                           fVal19,
                           1.0F
                        );

                        for (int num13 = 1; num13 <= 2; num13++) {
                           float fVal26 = (float)(dVal32 + num13 * 16.0);
                           float fVal27 = (float)(dVal33 + num13 * 16.0);
                           this.applyAlt(
                              mapEntry, renderComponent52, fVal26, (float)(dVal31 + 0.05), (float)dVal33, fVal26, (float)(dVal31 + 0.05), (float)dVal35, fVal17, fVal18, fVal19, 0.65F
                           );
                           this.applyAlt(
                              mapEntry,
                              renderComponent52,
                              (float)dVal32,
                              (float)(dVal31 + 0.05),
                              fVal27,
                              (float)dVal34,
                              (float)(dVal31 + 0.05),
                              fVal27,
                              fVal17,
                              fVal18,
                              fVal19,
                              0.65F
                           );
                        }
                     }
                  }

                  if (entry2.checkAlt()) {
                     int num14 = (int)Math.floor(entry2.value_8Alt() / 16.0);
                     int num15 = (int)Math.floor(entry2.getDoubleAlt() / 16.0);
                     if (longOpenHashSet2.add(computeLong(num14, num15))) {
                        double dVal36 = (num14 - 1 << 4) - vec.x;
                        double dVal37 = (num15 - 1 << 4) - vec.z;
                        double dVal38 = (num14 + 2 << 4) - vec.x;
                        double dVal39 = (num15 + 2 << 4) - vec.z;
                        this.apply(mapEntry, renderComponent5, dVal36, dVal31, dVal37, dVal38, dVal39, fVal17, fVal18, fVal19, 0.25F);
                        this.apply(
                           mapEntry,
                           renderComponent52,
                           (float)dVal36,
                           (float)dVal31,
                           (float)dVal37,
                           (float)dVal38,
                           (float)(dVal31 + 0.1),
                           (float)dVal39,
                           fVal17,
                           fVal18,
                           fVal19,
                           1.0F
                        );

                        for (int num16 = 1; num16 <= 2; num16++) {
                           float fVal28 = (float)(dVal36 + num16 * 16.0);
                           float fVal29 = (float)(dVal37 + num16 * 16.0);
                           this.applyAlt(
                              mapEntry,
                              renderComponent52,
                              fVal28,
                              (float)(dVal31 + 0.05),
                              (float)dVal37,
                              fVal28,
                              (float)(dVal31 + 0.05),
                              (float)dVal39,
                              fVal17,
                              fVal18,
                              fVal19,
                              0.65F
                           );
                           this.applyAlt(
                              mapEntry,
                              renderComponent52,
                              (float)dVal36,
                              (float)(dVal31 + 0.05),
                              fVal29,
                              (float)dVal38,
                              (float)(dVal31 + 0.05),
                              fVal29,
                              fVal17,
                              fVal18,
                              fVal19,
                              0.65F
                           );
                        }
                     }
                  }
               }

               num3++;
            }

            if (this.ref_15.getBoolean() && this.ref_36.check()) {
               if (this.ref_36.getDoubleAlt() > 0.0) {
                  float fVal30 = fVal5;
                  float fVal31 = fVal6;
                  float fVal32 = fVal7;
                  double dVal40 = this.ref_36.getDoubleNext() - vec.x;
                  double dVal41 = this.ref_36.getDouble() - vec.z;
                  double dVal42 = dVal3 + 0.15 - vec.y;
                  double dVal43 = this.ref_36.getDoubleAlt();
                  byte byteVal4 = 72;

                  for (int num17 = 0; num17 < byteVal4; num17++) {
                     double dVal44 = (Math.PI * 2) * num17 / byteVal4;
                     double dVal45 = (Math.PI * 2) * (num17 + 1) / byteVal4;
                     float fVal33 = (float)(dVal40 + Math.cos(dVal44) * dVal43);
                     float fVal34 = (float)(dVal41 + Math.sin(dVal44) * dVal43);
                     float fVal35 = (float)(dVal40 + Math.cos(dVal45) * dVal43);
                     float fVal36 = (float)(dVal41 + Math.sin(dVal45) * dVal43);
                     this.applyAlt(mapEntry, renderComponent52, fVal33, (float)dVal42, fVal34, fVal35, (float)dVal42, fVal36, fVal30, fVal31, fVal32, 0.9F);
                     if (flag2) {
                        float fVal37 = (float)(this.mc.player.getY() - vec.y);
                        this.applyAlt(mapEntry, renderComponent52, fVal33, fVal37, fVal34, fVal35, fVal37, fVal36, fVal30, fVal31, fVal32, 0.55F);
                     }
                  }

                  num3++;
               }

               if (!this.ref_36.getListAlt().isEmpty()) {
                  int num18 = 0;

                  for (ScanComponent.Entry5 entry5 : this.ref_36.getListAlt()) {
                     if (entry5.countAlt() <= 0) {
                        break;
                     }

                     double dVal46 = (entry5.refAlt().countAltAlt() << 4) - vec.x;
                     double dVal47 = (entry5.refAlt().getInt() << 4) - vec.z;
                     double dVal48 = (entry5.refAlt().countAltAlt() + 1 << 4) - vec.x;
                     double dVal49 = (entry5.refAlt().getInt() + 1 << 4) - vec.z;
                     if (flag2) {
                        this.apply(
                           mapEntry,
                           renderComponent52,
                           (float)dVal46,
                           (float)(dVal - vec.y),
                           (float)dVal47,
                           (float)dVal48,
                           (float)(dVal2 - vec.y),
                           (float)dVal49,
                           0.0F,
                           0.9F,
                           1.0F,
                           0.9F
                        );
                     } else {
                        double dVal50 = dVal3 + 0.1 - vec.y;
                        this.apply(mapEntry, renderComponent5, dVal46, dVal50, dVal47, dVal48, dVal49, 0.0F, 0.9F, 1.0F, 0.35F);
                        this.apply(
                           mapEntry, renderComponent52, (float)dVal46, (float)dVal50, (float)dVal47, (float)dVal48, (float)(dVal50 + 0.05), (float)dVal49, 0.0F, 0.9F, 1.0F, 0.95F
                        );
                     }

                     num3++;
                     if (++num18 >= 16) {
                        break;
                     }
                  }
               }
            }

            if (num3 > 0) {
               RenderComponent9.apply(this, renderLayer, renderComponent5);
               RenderComponent9.apply(this, renderLayer2, renderComponent52);
            } else {
               RenderComponent9.apply(this);
            }
         } catch (Throwable err) {
         }
      } else {
         RenderComponent9.apply(this);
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
      float i,
      float j,
      float k,
      float l
   ) {
      vertexConsumer.vertex(entry, (float)d, (float)e, (float)f).color(i, j, k, l);
      vertexConsumer.vertex(entry, (float)d, (float)e, (float)h).color(i, j, k, l);
      vertexConsumer.vertex(entry, (float)g, (float)e, (float)h).color(i, j, k, l);
      vertexConsumer.vertex(entry, (float)g, (float)e, (float)f).color(i, j, k, l);
      vertexConsumer.vertex(entry, (float)g, (float)e, (float)f).color(i, j, k, l);
      vertexConsumer.vertex(entry, (float)g, (float)e, (float)h).color(i, j, k, l);
      vertexConsumer.vertex(entry, (float)d, (float)e, (float)h).color(i, j, k, l);
      vertexConsumer.vertex(entry, (float)d, (float)e, (float)f).color(i, j, k, l);
   }

   public void apply(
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
      vertexConsumer.vertex(entry, f, j, g).color(l, m, n, o);
      vertexConsumer.vertex(entry, f, k, g).color(l, m, n, p);
      vertexConsumer.vertex(entry, h, k, i).color(l, m, n, p);
      vertexConsumer.vertex(entry, h, j, i).color(l, m, n, o);
      vertexConsumer.vertex(entry, h, j, i).color(l, m, n, o);
      vertexConsumer.vertex(entry, h, k, i).color(l, m, n, p);
      vertexConsumer.vertex(entry, f, k, g).color(l, m, n, p);
      vertexConsumer.vertex(entry, f, j, g).color(l, m, n, o);
   }

   public void apply(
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
      this.applyAlt(entry, vertexConsumer, f, g, h, i, g, h, l, m, n, o);
      this.applyAlt(entry, vertexConsumer, i, g, h, i, g, k, l, m, n, o);
      this.applyAlt(entry, vertexConsumer, i, g, k, f, g, k, l, m, n, o);
      this.applyAlt(entry, vertexConsumer, f, g, k, f, g, h, l, m, n, o);
      this.applyAlt(entry, vertexConsumer, f, j, h, i, j, h, l, m, n, o);
      this.applyAlt(entry, vertexConsumer, i, j, h, i, j, k, l, m, n, o);
      this.applyAlt(entry, vertexConsumer, i, j, k, f, j, k, l, m, n, o);
      this.applyAlt(entry, vertexConsumer, f, j, k, f, j, h, l, m, n, o);
      this.applyAlt(entry, vertexConsumer, f, g, h, f, j, h, l, m, n, o);
      this.applyAlt(entry, vertexConsumer, i, g, h, i, j, h, l, m, n, o);
      this.applyAlt(entry, vertexConsumer, i, g, k, i, j, k, l, m, n, o);
      this.applyAlt(entry, vertexConsumer, f, g, k, f, j, k, l, m, n, o);
   }

   public void applyAlt(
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
      vertexConsumer.vertex(entry, i, j, k).color(l, m, n, o);
   }

   @KuroEvent6
   public void apply(CfgComponent13 arg) {
      if (this.check_36() && this.mc.player != null && this.mc.world != null) {
         if (!GuiComponent18.matches(this.mc) || RegionmapModule.matches(this.mc)) {
            int num = WidgetComponent4.getIntAlt();
            int num2 = WidgetComponent4.getInt();
            boolean flag2 = (num2 & 16777215) == 1513763;
            int num3 = flag2 ? -420153606 : -233894126;
            int num4 = num3;
            int num5 = 1140850688 | num & 16777215;
            int num6 = flag2 ? -9735552 : -9671560;
            int num7 = flag2 ? -11840157 : -3881778;
            float fVal = 8.0F;
            float fVal2 = 12.0F;
            if (this.ref_18.getBoolean()) {
               int num8 = 0;

               for (WorldComponent33.Part part : this.listNext) {
                  if (!part.list.isEmpty() && this.intOpenHashSetAlt.contains(part.list.get(0).count)) {
                     num8++;
                  }
               }

               ArrayList list2 = new ArrayList();
               list2.add(new String[]{"Light", "", String.valueOf(num)});
               if (this.flagAlt) {
                  list2.add(new String[]{"", "Scanning...", String.valueOf(-171)});
               } else {
                  list2.add(new String[]{"", "Active", String.valueOf(-11141291)});
               }

               if (num8 > 0) {
                  list2.add(new String[]{"Finds ", String.valueOf(num8), String.valueOf(-11141291)});
               }

               if (this.ref_15.getBoolean() && this.ref_36.check()) {
                  String str = this.ref_36.getTextAlt();
                  list2.add(new String[]{"Guide ", str, String.valueOf(num)});
               }

               if (this.ref_24.getBoolean()) {
                  list2.add(new String[]{"", "Fly Scan", String.valueOf(num)});
               }

               if (this.ref_23.getBoolean()) {
                  if (num8 > 0) {
                     list2.add(new String[]{"TP ", "Paused", String.valueOf(-11141291)});
                  } else if (this.flagAlt) {
                     list2.add(new String[]{"TP ", "Scanning...", String.valueOf(-171)});
                  } else if (this.longVal_15 != Long.MIN_VALUE) {
                     long longVal2 = (long)(this.ref_27.getDoubleMain() * 1000.0);
                     double dVal = Math.max(0.0, (longVal2 - (System.currentTimeMillis() - this.longVal_15)) / 1000.0);
                     list2.add(new String[]{"TP ", String.format(Locale.ROOT, "%.1fs", dVal), String.valueOf(num2)});
                  } else {
                     list2.add(new String[]{"TP ", "Ready", String.valueOf(num2)});
                  }
               }

               float fVal3 = 9.5F;
               String str2 = " • ";
               float fVal4 = WidgetComponent6.computeFloat(str2, fVal3);
               float fVal5 = 0.0F;

               for (int num9 = 0; num9 < list2.size(); num9++) {
                  if (num9 > 0) {
                     fVal5 += fVal4;
                  }

                  fVal5 += WidgetComponent6.computeFloat(((String[])list2.get(num9))[0], fVal3)
                     + WidgetComponent6.computeFloat(((String[])list2.get(num9))[1], fVal3);
               }

               float fVal6 = fVal5 + 14.0F;
               float fVal7 = 16.0F;
               float[] fValArr = RegionmapModule.computeAlt("render.playerbypass", fVal6, fVal7, 8.0F, 12.0F, false, true);
               float fVal8 = fValArr[0];
               float fVal9 = fValArr[1];
               float fVal10 = fValArr[2];
               fVal = fVal8;
               fVal2 = fVal9 + fVal7 * fVal10 + 5.0F;
               WidgetComponent6.updateNext();

               try {
                  WidgetComponent6.apply(fVal8, fVal9, fVal10);
                  WidgetComponent4.apply(fVal8, fVal9, fVal6, fVal7, 1.0F, 1.0F);
                  float fVal11 = fVal8 + 7.0F;
                  float fVal12 = fVal9 + fVal7 * 0.5F;

                  for (int num10 = 0; num10 < list2.size(); num10++) {
                     if (num10 > 0) {
                        WidgetComponent6.apply(str2, fVal11, fVal12, fVal3, num6, 17);
                        fVal11 += fVal4;
                     }

                     String str3 = ((String[])list2.get(num10))[0];
                     String str4 = ((String[])list2.get(num10))[1];
                     int num11 = Integer.parseInt(((String[])list2.get(num10))[2]);
                     if (!str3.isEmpty()) {
                        WidgetComponent6.apply(str3, fVal11, fVal12, fVal3, num, 17);
                        fVal11 += WidgetComponent6.computeFloat(str3, fVal3);
                     }

                     if (!str4.isEmpty()) {
                        WidgetComponent6.apply(str4, fVal11, fVal12, fVal3, num11, 17);
                        fVal11 += WidgetComponent6.computeFloat(str4, fVal3);
                     }
                  }
               } finally {
                  WidgetComponent6.update();
               }
            }

            if (this.ref_22.getBoolean() && (this.ref_19.getBoolean() || this.ref_15.getBoolean())) {
               WidgetComponent6.updateNext();

               try {
                  this.apply(fVal, fVal2, num, num4, num5, num2, num7, num6);
               } finally {
                  WidgetComponent6.update();
               }
            }

            if (this.ref_14.getBoolean() && this.ref_12.getBoolean()) {
               long longVal3 = System.currentTimeMillis();
               long longVal4 = (long)(this.refNext.getDoubleMain() * 60000.0);

               for (OpenModule.Entry mapEntry : this.ref_35
                  .computeList(longVal3, longVal4, false, true, false, 2, 16, this.mc.player.getX(), this.mc.player.getY(), this.mc.player.getZ())) {
                  float[] fValArr2 = GuiComponent30.compute(mapEntry.valueNextAlt(), mapEntry.getDoubleAlt() + 1.2, mapEntry.getDouble());
                  if (fValArr2 != null) {
                     int num12 = (int)Math.round(Math.hypot(mapEntry.valueNextAlt() - this.mc.player.getX(), mapEntry.getDouble() - this.mc.player.getZ()));
                     String str5 = mapEntry.textAltAlt() + " • " + num12 + "m";
                     float fVal13 = WidgetComponent6.computeFloat(str5, 9.5F);
                     float fVal14 = fVal13 + 12.0F;
                     float fVal15 = fValArr2[0] - fVal14 * 0.5F;
                     float fVal16 = fValArr2[1] - 8.0F;
                     WidgetComponent4.apply(fVal15, fVal16, fVal14, 15.0F, 0.75F, 0.95F);
                     WidgetComponent6.apply(str5, fValArr2[0], fVal16 + 7.5F, 9.5F, -17579, 18);
                  }
               }
            }

            if (!this.listNext.isEmpty() && !GuiComponent18.matches(this.mc)) {
               int num13 = this.ref_33.getInteger();
               int num14 = WidgetComponent6.computeInt(num13, 255);
               double dVal2 = this.mc.world.getBottomY();
               double dVal3 = this.mc.world.getTopYInclusive() + 1.0;
               if (this.refAux.matches("Modern")) {
                  this.apply(num, dVal2, dVal3);
               }

               for (WorldComponent33.Part part2 : this.listNext) {
                  if (!part2.list.isEmpty()) {
                     int num15 = part2.list.get(0).count;
                     if (this.intOpenHashSetAlt.contains(num15)) {
                        double dVal4 = part2.valueAlt;
                        double dVal5 = part2.valueNext;
                        if (this.ref_12.getBoolean() && !this.refAux.matches("Modern")) {
                           float[] fValArr3 = GuiComponent30.compute(dVal4, this.mc.player.getY() + 3.0, dVal5);
                           if (fValArr3 != null) {
                              float fVal17 = fValArr3[0];
                              float fVal18 = fValArr3[1];
                              String str6 = part2.count > 0 ? "LevelLight #" + part2.count : "LevelLight";
                              String str7 = "WithChunkPacket · " + formatText(part2.countAux);
                              String str8 = part2.flag ? "here " + formatText(part2.value) + "+" : null;
                              float fVal19 = WidgetComponent6.computeFloat(str6, 13.0F);
                              float fVal20 = WidgetComponent6.computeFloat(str7, 11.0F);
                              float fVal21 = str8 == null ? 0.0F : WidgetComponent6.computeFloat(str8, 11.0F);
                              float fVal22 = Math.max(fVal19, Math.max(fVal20, fVal21));
                              float fVal23 = 10.0F;
                              float fVal24 = fVal22 + fVal23 * 2.0F;
                              float fVal25 = str8 == null ? 36.0F : 48.0F;
                              float fVal26 = fVal17 - fVal24 / 2.0F;
                              float fVal27 = fVal18 - fVal25 / 2.0F;
                              WidgetComponent4.apply(fVal26, fVal27, fVal24, fVal25, 0.9F, 0.96F);
                              WidgetComponent6.apply(str6, fVal17, fVal27 + 6.0F, 12.5F, num14, 10);
                              WidgetComponent6.apply(str7, fVal17, fVal27 + 20.0F, 10.5F, num2, 10);
                              if (str8 != null) {
                                 WidgetComponent6.apply(str8, fVal17, fVal27 + 32.0F, 10.5F, num7, 10);
                              }
                           }
                        }
                     }
                  }
               }

               for (WorldComponent33.Part2 part22 : this.listSub) {
                  if (part22.flagAlt) {
                     float[] fValArr4 = GuiComponent30.compute(part22.value, part22.valueAlt + 1.0, part22.valueNext);
                     if (fValArr4 != null) {
                        WidgetComponent6.applyAlt(fValArr4[0] - 6.0F, fValArr4[1] - 12.0F, 12.0F, 24.0F, num13);
                        WidgetComponent6.applySub(fValArr4[0] - 6.0F, fValArr4[1] - 12.0F, 12.0F, 24.0F, 1.5F, num14);
                        if (this.ref_12.getBoolean()) {
                           WidgetComponent6.apply(part22.text, fValArr4[0], fValArr4[1] - 24.0F, 11.0F, -1, 10);
                        }
                     }

                     float[] fValArr5 = GuiComponent30.compute(part22.value, dVal3, part22.valueNext);
                     float[] fValArr6 = GuiComponent30.compute(part22.value, dVal2, part22.valueNext);
                     if (fValArr5 != null && fValArr6 != null) {
                        WidgetComponent6.applyExtra(fValArr5[0], fValArr5[1], fValArr6[0], fValArr6[1], 2.5F, num14);
                     }
                  }
               }
            }
         }
      }
   }

   public void apply(int i, double d, double e) {
      int num = (this.ref_31.getBoolean() ? i : this.ref_33.getInteger()) | 0xFF000000;
      boolean flag2 = "3D".equals(this.ref_8.getTextMain());
      double dVal = this.ref_34.getDoubleMain();
      ScanComponent5.Entry2 entry2 = this.ref_19.getBoolean() ? this.ref_37.get() : null;
      Iterator iter = this.listNext.iterator();

      while (true) {
         String str;
         String str2;
         String str3;
         float fVal;
         float fVal2;
         while (true) {
            if (!iter.hasNext()) {
               return;
            }

            WorldComponent33.Part part = (WorldComponent33.Part)iter.next();
            if (!part.list.isEmpty() && this.intOpenHashSetAlt.contains(part.list.get(0).count)) {
               boolean flag3 = entry2 != null
                  && entry2.checkAlt()
                  && (part.count == entry2.countNextAlt() || entry2.countNextAlt() <= 1 && this.listNext.size() == 1);
               double dVal2 = flag3 ? entry2.value_8Alt() : part.valueAlt;
               double dVal3 = flag3 ? entry2.getDoubleAlt() : part.valueNext;
               int num2 = (int)Math.floor(part.valueAlt / 16.0);
               int num3 = (int)Math.floor(part.valueNext / 16.0);
               float[] fValArr = null;
               if (this.ref_9.getBoolean() && !flag3) {
                  LongArrayList longArrayList2 = part.longArrayList;

                  for (int num4 = 0; num4 < longArrayList2.size(); num4++) {
                     long longVal2 = longArrayList2.getLong(num4);
                     int num5 = computeInt(longVal2);
                     int num6 = computeIntAlt(longVal2);
                     if (num5 != num2 || num6 != num3) {
                        RenderComponent.compute(computeBox(num5, num6, flag2, dVal, d, e), num, flag2 ? 0.35F : 1.0F);
                     }
                  }

                  fValArr = RenderComponent.compute(computeBox(num2, num3, flag2, dVal, d, e), i | 0xFF000000, flag2 ? 0.6F : 1.4F);
               }

               if (this.ref_11.getBoolean()) {
                  RenderComponent.apply(dVal2, dVal, dVal3, num);
               }

               if (this.ref_12.getBoolean()) {
                  int num7 = (int)Math.round(Math.hypot(dVal2 - this.mc.player.getX(), dVal3 - this.mc.player.getZ()));
                  str2 = (part.count > 0 ? "Signal #" + part.count : "Signal") + " · " + part.count_8 + " signs";
                  str3 = "within " + formatText(part.countAux) + " · " + num7 + "m away";
                  str = part.flag
                     ? "active " + formatText(part.value) + "+ · X " + (int)dVal2 + " Z " + (int)dVal3
                     : "X " + (int)dVal2 + "  Z " + (int)dVal3;
                  if (fValArr == null) {
                     float[] fValArr2 = GuiComponent30.compute(dVal2, this.mc.player.getY() + 3.0, dVal3);
                     if (fValArr2 == null) {
                        continue;
                     }

                     fVal = fValArr2[0];
                     fVal2 = fValArr2[1];
                     break;
                  }

                  float fVal3 = Float.MAX_VALUE;
                  float fVal4 = 0.0F;
                  int num8 = fValArr.length / 2;

                  for (int num9 = 0; num9 < num8; num9++) {
                     fVal3 = Math.min(fVal3, fValArr[num9 * 2 + 1]);
                     fVal4 += fValArr[num9 * 2];
                  }

                  fVal = fVal4 / num8;
                  fVal2 = fVal3 - 6.0F;
                  break;
               }
            }
         }

         RenderComponent.apply(fVal, Math.max(fVal2, 40.0F), num, str2, str3, str);
      }
   }

   public static Box computeBox(int i, int j, boolean bl, double d, double e, double f) {
      return bl ? new Box(i << 4, e, j << 4, i + 1 << 4, f, j + 1 << 4) : new Box(i << 4, d, j << 4, i + 1 << 4, d + 0.6, j + 1 << 4);
   }

   public static int computeInt(DrawData arg, int i) {
      if (arg == null) {
         return i << 24 | 1053466;
      }

      int num = Math.clamp((int)Math.round(arg.asJAlt() * 255.0), 0, 255);
      int num2 = Math.clamp((int)Math.round(arg.getDoubleNext() * 255.0), 0, 255);
      int num3 = Math.clamp((int)Math.round(arg.getDouble() * 255.0), 0, 255);
      return i << 24 | num << 16 | num2 << 8 | num3;
   }

   public void apply(float f, float g, int i, int j, int k, int l, int m, int n) {
      ScanComponent5.Entry2 entry2 = this.ref_19.getBoolean() ? this.ref_37.get() : null;
      if (entry2 == null) {
         String str = "Level Light";
         String str2 = this.ref_36.check() ? this.ref_36.getTextAlt() : "Waiting for chunk packet";
         String str3 = this.ref_36.check() ? "Survey active" : "The flight guide opens when an area is detected.";
         float fVal = Math.max(220.0F, Math.max(WidgetComponent6.computeFloat(str2, 9.0F), WidgetComponent6.computeFloat(str3, 8.0F)) + 20.0F);
         float fVal2 = 44.0F;
         float[] fValArr = RegionmapModule.computeAlt("render.playerbypass.pinpoint", fVal, fVal2, f, g, false, true);
         float fVal3 = fValArr[0];
         float fVal4 = fValArr[1];
         WidgetComponent6.apply(fVal3, fVal4, fValArr[2]);
         boolean flag2 = (l & 16777215) == 1513763;
         int num = flag2 ? 436207616 : 385875967;
         WidgetComponent4.apply(fVal3, fVal4, fVal, fVal2, 1.0F, 1.0F);
         WidgetComponent6.applyAlt(fVal3 + 8.0F, fVal4 + 7.5F, 2.5F, 10.0F, 1.0F, i);
         WidgetComponent6.apply(str, fVal3 + 14.0F, fVal4 + 12.5F, 9.5F, l, 17);
         WidgetComponent6.apply("SCANNING", fVal3 + fVal - 8.0F, fVal4 + 12.5F, 7.5F, i, 20);
         WidgetComponent6.applyAlt(fVal3 + 6.0F, fVal4 + 20.0F, fVal - 12.0F, 0.5F, num);
         WidgetComponent6.apply(str2, fVal3 + 8.0F, fVal4 + 27.0F, 8.5F, m, 17);
         WidgetComponent6.apply(str3, fVal3 + 8.0F, fVal4 + 36.5F, 7.5F, n, 17);
      } else {
         boolean flag3 = this.ref_20.getBoolean();
         float fVal5 = 248.0F;
         float fVal6 = 150.0F;
         float[] fValArr2 = RegionmapModule.computeAlt("render.playerbypass.pinpoint", fVal5, fVal6, f, g, false, true);
         float fVal7 = fValArr2[0];
         float fVal8 = fValArr2[1];
         WidgetComponent6.apply(fVal7, fVal8, fValArr2[2]);
         boolean flag4 = (l & 16777215) == 1513763;
         int num2 = flag4 ? 436207616 : 385875967;
         int num3 = flag4 ? 402653184 : -16185077;
         int num4 = flag4 ? 637534208 : 419430399;
         WidgetComponent4.apply(fVal7, fVal8, fVal5, fVal6, 1.0F, 1.0F);
         WidgetComponent6.applyAlt(fVal7 + 10.0F, fVal8 + 9.0F, 2.5F, 11.0F, 1.0F, i);
         WidgetComponent6.apply("Level Light", fVal7 + 16.0F, fVal8 + 14.5F, 10.0F, l, 17);
         String str4 = entry2.countNextAlt() > 0 ? "FIND " + entry2.countNextAlt() : "POTENTIAL FIND";
         WidgetComponent6.apply(str4, fVal7 + fVal5 - 10.0F, fVal8 + 14.5F, 8.0F, i, 20);
         WidgetComponent6.applyAlt(fVal7 + 8.0F, fVal8 + 23.0F, fVal5 - 16.0F, 0.5F, num2);
         WidgetComponent6.apply(entry2.textAltAlt(), fVal7 + 10.0F, fVal8 + 32.0F, 8.5F, m, 17);
         float fVal9 = fVal7 + 48.0F;
         float fVal10 = fVal8 + 80.0F;
         float fVal11 = 34.0F;
         double dVal = Math.max(entry2.getDoubleSub(), Math.hypot(entry2.getDoubleCore() - entry2.value_8Alt(), entry2.getDouble() - entry2.getDoubleAlt()));
         if (flag3 && entry2.flagMainAlt()) {
            dVal = Math.max(dVal, Math.hypot(entry2.getDoubleNext() - entry2.value_8Alt(), entry2.getDoubleExtra() - entry2.getDoubleAlt()));
         }

         double dVal2 = fVal11 / Math.max(1.0, dVal * 1.12);
         float fVal12 = (float)(entry2.getDoubleSub() * dVal2);
         WidgetComponent6.apply(fVal9, fVal10, fVal11, num3);
         WidgetComponent6.apply(fVal9, fVal10, fVal11, 0.75F, num4);
         WidgetComponent6.apply(fVal9, fVal10, fVal12, 1.2F, i);
         WidgetComponent6.apply("N", fVal9, fVal10 - fVal11 - 5.0F, 7.0F, n, 18);
         WidgetComponent6.applyExtra(fVal9 - 2.5F, fVal10, fVal9 + 2.5F, fVal10, 0.8F, n);
         WidgetComponent6.applyExtra(fVal9, fVal10 - 2.5F, fVal9, fVal10 + 2.5F, 0.8F, n);
         if (entry2.checkAlt()) {
            float fVal13 = (float)(24.0 * dVal2);
            float fVal14 = (float)(16.0 * dVal2);
            WidgetComponent6.applyAlt(fVal9 - fVal13, fVal10 - fVal13, fVal13 * 2.0F, fVal13 * 2.0F, i & 16777215 | 570425344);

            for (int num5 = 0; num5 <= 3; num5++) {
               WidgetComponent6.applyExtra(fVal9 - fVal13 + num5 * fVal14, fVal10 - fVal13, fVal9 - fVal13 + num5 * fVal14, fVal10 + fVal13, 0.7F, i);
               WidgetComponent6.applyExtra(fVal9 - fVal13, fVal10 - fVal13 + num5 * fVal14, fVal9 + fVal13, fVal10 - fVal13 + num5 * fVal14, 0.7F, i);
            }
         }

         float fVal15 = fVal9 + (float)((entry2.getDoubleCore() - entry2.value_8Alt()) * dVal2);
         float fVal16 = fVal10 + (float)((entry2.getDouble() - entry2.getDoubleAlt()) * dVal2);
         double dVal3 = Math.toRadians(entry2.amountAlt());
         WidgetComponent6.applyExtra(fVal15, fVal16, fVal15 - (float)Math.sin(dVal3) * 6.0F, fVal16 + (float)Math.cos(dVal3) * 6.0F, 1.4F, l);
         WidgetComponent6.apply(fVal15, fVal16, 2.4F, l);
         if (flag3 && entry2.flagMainAlt()) {
            float fVal17 = fVal9 + (float)((entry2.getDoubleNext() - entry2.value_8Alt()) * dVal2);
            float fVal18 = fVal10 + (float)((entry2.getDoubleExtra() - entry2.getDoubleAlt()) * dVal2);
            WidgetComponent6.applyExtra(fVal15, fVal16, fVal17, fVal18, 0.9F, i);
            WidgetComponent6.apply(fVal17, fVal18, 3.2F, 1.2F, i);
            WidgetComponent6.apply(fVal17, fVal18, 1.3F, i);
         }

         float fVal19 = fVal7 + 94.0F;
         float fVal20 = fVal5 - 104.0F;
         WidgetComponent6.apply(entry2.getInt() + "%", fVal19, fVal8 + 55.0F, 13.0F, l, 17);
         String str5 = (entry2.checkNext() ? "Updating · " : "ChunkPacket · ") + entry2.getIntAlt() + " chunks";
         WidgetComponent6.apply(str5, fVal19, fVal8 + 71.0F, 8.0F, n, 17);
         WidgetComponent6.applyAlt(fVal19, fVal8 + 80.0F, fVal20, 2.5F, 1.25F, 1140850688 | n & 16777215);
         if (entry2.getInt() > 0) {
            WidgetComponent6.applyAlt(fVal19, fVal8 + 80.0F, fVal20 * Math.clamp(entry2.getInt() / 100.0F, 0.0F, 1.0F), 2.5F, 1.25F, i);
         }

         if (flag3 && entry2.flagMainAlt()) {
            double dVal4 = Math.atan2(-(entry2.getDoubleNext() - entry2.getDoubleCore()), entry2.getDoubleExtra() - entry2.getDouble()) - dVal3;
            float fVal21 = -((float)Math.sin(dVal4));
            float fVal22 = -((float)Math.cos(dVal4));
            float fVal23 = fVal19 + 8.0F;
            float fVal24 = fVal8 + 101.0F;
            WidgetComponent6.applyExtra(fVal23 - fVal21 * 5.0F, fVal24 - fVal22 * 5.0F, fVal23 + fVal21 * 6.0F, fVal24 + fVal22 * 6.0F, 1.6F, i);
            WidgetComponent6.applyExtra(
               fVal23 + fVal21 * 6.0F, fVal24 + fVal22 * 6.0F, fVal23 + fVal21 * 2.0F - fVal22 * 3.5F, fVal24 + fVal22 * 2.0F + fVal21 * 3.5F, 1.6F, i
            );
            WidgetComponent6.applyExtra(
               fVal23 + fVal21 * 6.0F, fVal24 + fVal22 * 6.0F, fVal23 + fVal21 * 2.0F + fVal22 * 3.5F, fVal24 + fVal22 * 2.0F - fVal21 * 3.5F, 1.6F, i
            );
            long longVal2 = Math.round(Math.hypot(entry2.getDoubleNext() - entry2.getDoubleCore(), entry2.getDoubleExtra() - entry2.getDouble()));
            WidgetComponent6.apply("Next pass · " + longVal2 + " m", fVal19 + 21.0F, fVal24, 8.5F, l, 17);
         } else {
            long longVal3 = Math.round(Math.hypot(entry2.value_8Alt() - entry2.getDoubleCore(), entry2.getDoubleAlt() - entry2.getDouble()));
            String str6 = entry2.checkAlt() ? "48 × 48 region · " + longVal3 + " m" : "Route " + Math.round(entry2.getDoubleMain() * 100.0) + "% visited";
            WidgetComponent6.apply(str6, fVal19, fVal8 + 101.0F, 8.5F, l, 17);
         }

         String str7 = !flag3 && !entry2.checkAlt() ? "Fly around the circle for more observations" : entry2.getText();
         WidgetComponent6.apply(str7, fVal7 + 10.0F, fVal8 + 125.0F, 8.0F, n, 17);
         String str8 = String.format(Locale.ROOT, "X %.0f   Z %.0f   ·   Y unknown", entry2.value_8Alt(), entry2.getDoubleAlt());
         WidgetComponent6.apply(str8, fVal7 + 10.0F, fVal8 + 138.5F, 8.0F, n, 17);
      }
   }

   static {
      try {
         ClientEntityEvents.ENTITY_LOAD.register((Load)(entity, clientWorld) -> {
            WorldComponent33 worldComponent33 = RegistryComponent.REF.compute(WorldComponent33.class);
            if (worldComponent33 != null && worldComponent33.check_36()) {
               worldComponent33.apply(entity);
            }
         });
      } catch (Throwable err) {
      }
   }

   public record Entry(
      int count,
      String text,
      double value,
      double valueAlt,
      double valueNext,
      int countAlt,
      int countNext,
      long longVal,
      double valueMain,
      boolean flag,
      long longValAlt
   ) {

      public int countNextAlt() {
         return this.count;
      }

      public String textAlt() {
         return this.text;
      }

      public double valueMainAlt() {
         return this.value;
      }

      public double getDouble() {
         return this.valueAlt;
      }

      public double getDoubleNext() {
         return this.valueNext;
      }

      public int getInt() {
         return this.countAlt;
      }

      public int getIntAlt() {
         return this.countNext;
      }

      public long longValAltAlt() {
         return this.longVal;
      }

      public double getDoubleAlt() {
         return this.valueMain;
      }

      public boolean flagAlt() {
         return this.flag;
      }

      public long getLong() {
         return this.longValAlt;
      }
   }

   public record Entry2(
      Entity entity,
      World world,
      int count,
      String text,
      double value,
      double valueAlt,
      double valueNext,
      int countAlt,
      int countNext,
      int countMain,
      long longVal,
      boolean flag,
      boolean flagAlt
   ) {

      public Entity entityAlt() {
         return this.entity;
      }

      public World worldAlt() {
         return this.world;
      }

      public int countMainAlt() {
         return this.count;
      }

      public String textAlt() {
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

      public int getInt() {
         return this.countAlt;
      }

      public int getIntAlt() {
         return this.countNext;
      }

      public int getIntNext() {
         return this.countMain;
      }

      public long longValAlt() {
         return this.longVal;
      }

      public boolean flagAltAlt() {
         return this.flag;
      }

      public boolean check() {
         return this.flagAlt;
      }
   }

   public static final class Part {
      public final List<WorldComponent33.Entry> list = new ArrayList<>();
      public final LongArrayList longArrayList = new LongArrayList();
      public int count = 0;
      public int countAlt;
      public int countNext;
      public int countMain;
      public int countSub;
      public long longVal = Long.MAX_VALUE;
      public long longValAlt = 0L;
      public double value = 0.0;
      public boolean flag = false;
      public double valueAlt = 0.0;
      public double valueNext = 0.0;
      public int countExtra = 0;
      public int countCore = 0;
      public int countAux = 2;
      public int count_8 = 0;
      public int count_9 = 0;
      public long longValNext = Long.MIN_VALUE;
   }

   public static final class Part2 {
      public final int count;
      public final String text;
      public Entity entity;
      public double value;
      public double valueAlt;
      public double valueNext;
      public long longVal;
      public long longValAlt;
      public boolean flag = false;
      public boolean flagAlt = false;

      public Part2(int i, String string) {
         this.count = i;
         this.text = string;
      }
   }
}
