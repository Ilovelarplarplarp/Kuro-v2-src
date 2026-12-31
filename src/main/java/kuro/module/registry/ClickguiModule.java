package kuro.module.registry;

import dev.kuroplus.api.SignedDocument;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import kuro.core.pool.Scaffold;
import kuro.core.track.CharacterModule;
import kuro.core.track.TrackComponent;
import kuro.core.track.TrackComponent2;
import kuro.core.track.TrackComponent3;
import kuro.core.track.TrackComponent4;
import kuro.core.track.TrackComponent5;
import kuro.core.util.BlinkModule;
import kuro.core.util.KeyPearlMacroModule;
import kuro.core.util.NoFallModule;
import kuro.core.util.StrafeFixModule;
import kuro.core.util.UtilComponent;
import kuro.core.util.UtilComponent10;
import kuro.core.util.UtilComponent11;
import kuro.core.util.UtilComponent12;
import kuro.core.util.UtilComponent2;
import kuro.core.util.UtilComponent3;
import kuro.core.util.UtilComponent4;
import kuro.core.util.UtilComponent5;
import kuro.core.util.UtilComponent6;
import kuro.core.util.UtilComponent7;
import kuro.core.util.UtilComponent8;
import kuro.core.util.UtilComponent9;
import kuro.core.vec.VecComponent;
import kuro.module.client.ArrayListsModule;
import kuro.module.client.ClickGUIModule;
import kuro.module.combat.AimAssistModule;
import kuro.module.combat.AnchorMacroModule;
import kuro.module.combat.AntiActionModule;
import kuro.module.combat.AntiBotModule;
import kuro.module.combat.AntiWebModule;
import kuro.module.combat.AutoAnchorModule;
import kuro.module.combat.AutoCartModule;
import kuro.module.combat.AutoClickerModule;
import kuro.module.combat.AutoCrystalModule;
import kuro.module.combat.AutoDrainModule;
import kuro.module.combat.AutoElytraModule;
import kuro.module.combat.AutoMaceModule;
import kuro.module.combat.AutoPotModule;
import kuro.module.combat.AutoPotRefillModule;
import kuro.module.combat.AutoShieldBreakerModule;
import kuro.module.combat.AutoShieldModule;
import kuro.module.combat.BacktrackModule;
import kuro.module.combat.BlockHitModule;
import kuro.module.combat.BreachSwapModule;
import kuro.module.combat.CriticalsModule;
import kuro.module.combat.CrystalAuraModule;
import kuro.module.combat.CrystalOptimizerModule;
import kuro.module.combat.FakeLagModule;
import kuro.module.combat.GhostPlaceModule;
import kuro.module.combat.GrappleModule;
import kuro.module.combat.HitFixModule;
import kuro.module.combat.HitFlickModule;
import kuro.module.combat.HitSoundsModule;
import kuro.module.combat.HitboxModule;
import kuro.module.combat.InstantCrossbowModule;
import kuro.module.combat.InstantLungeModule;
import kuro.module.combat.InstantShieldModule;
import kuro.module.combat.KeepSprintModule;
import kuro.module.combat.KeyWindChargeModule;
import kuro.module.combat.KillAuraModule;
import kuro.module.combat.KuroReachModule;
import kuro.module.combat.LungeAssistModule;
import kuro.module.combat.MaceKillerModule;
import kuro.module.combat.MacePotModule;
import kuro.module.combat.MacePredictionModule;
import kuro.module.combat.MaceSwapModule;
import kuro.module.combat.NoMissDelayModule;
import kuro.module.combat.PredictDoubleHandModule;
import kuro.module.combat.ReachModule;
import kuro.module.combat.SafeAnchorModule;
import kuro.module.combat.ShortWindChargeModule;
import kuro.module.combat.SpearAssistModule;
import kuro.module.combat.StunWebModule;
import kuro.module.combat.SwapHitModule;
import kuro.module.combat.SwordBotModule;
import kuro.module.combat.TargetFilterModule;
import kuro.module.combat.TriggerBotModule;
import kuro.module.combat.VelocityModule;
import kuro.module.combat.WTapModule;
import kuro.module.combat.WindChargeAuraModule;
import kuro.module.mining.AutoMineModule;
import kuro.module.mining.AutoTrapModule;
import kuro.module.mining.FastPlaceModule;
import kuro.module.mining.PatternBuilderModule;
import kuro.module.mining.SafeWalkModule;
import kuro.module.misc.AntiTrapModule;
import kuro.module.misc.AntiVanishModule;
import kuro.module.misc.AutoArmorModule;
import kuro.module.misc.AutoGGModule;
import kuro.module.misc.AutoLootModule;
import kuro.module.misc.AutoPickaxeModule;
import kuro.module.misc.AutoTextModule;
import kuro.module.misc.AutoToolModule;
import kuro.module.misc.AutoTotemModule;
import kuro.module.misc.CartRefillModule;
import kuro.module.misc.CartStealerModule;
import kuro.module.misc.ChestStealerModule;
import kuro.module.misc.FastEXPModule;
import kuro.module.misc.FriendsModule;
import kuro.module.misc.GambleRiggerModule;
import kuro.module.misc.InvItemsModule;
import kuro.module.misc.InvTotemModule;
import kuro.module.misc.MiddleClickFriendModule;
import kuro.module.misc.NameProtectModule;
import kuro.module.misc.NotificationsModule;
import kuro.module.misc.PotionRefillModule;
import kuro.module.misc.PrimeChunkFinderModule;
import kuro.module.misc.ScriptSettingsModule;
import kuro.module.misc.SkinProtectModule;
import kuro.module.misc.TeamsModule;
import kuro.module.misc.TotemHandModule;
import kuro.module.misc.TransactionLoggerModule;
import kuro.module.movement.MinemenAntiVoidModule;
import kuro.module.movement.MinemenBhopModule;
import kuro.module.movement.MinemenDashModule;
import kuro.module.movement.MinemenDebugModule;
import kuro.module.movement.MinemenFlyModule;
import kuro.module.movement.MinemenGlideModule;
import kuro.module.movement.MinemenHighJumpModule;
import kuro.module.movement.MinemenNoFallModule;
import kuro.module.movement.MinemenScaffoldModule;
import kuro.module.movement.MinemenSpiderModule;
import kuro.module.movement.MinemenStepModule;
import kuro.module.movement.MinemenTargetStrafeModule;
import kuro.module.movement.MinemenTeleportModule;
import kuro.module.movement.MinemenVelocityModule;
import kuro.module.world.ChunkFinderModule;
import kuro.module.world.FreeLookModule;
import kuro.module.world.OffModule;
import kuro.module.world.SoundDetectorNotifierModule;
import kuro.module.world.WorldComponent;
import kuro.module.world.WorldComponent11;
import kuro.module.world.WorldComponent12;
import kuro.module.world.WorldComponent14;
import kuro.module.world.WorldComponent16;
import kuro.module.world.WorldComponent17;
import kuro.module.world.WorldComponent18;
import kuro.module.world.WorldComponent19;
import kuro.module.world.WorldComponent2;
import kuro.module.world.WorldComponent20;
import kuro.module.world.WorldComponent21;
import kuro.module.world.WorldComponent22;
import kuro.module.world.WorldComponent23;
import kuro.module.world.WorldComponent24;
import kuro.module.world.WorldComponent25;
import kuro.module.world.WorldComponent26;
import kuro.module.world.WorldComponent28;
import kuro.module.world.WorldComponent29;
import kuro.module.world.WorldComponent3;
import kuro.module.world.WorldComponent30;
import kuro.module.world.WorldComponent31;
import kuro.module.world.WorldComponent32;
import kuro.module.world.WorldComponent33;
import kuro.module.world.WorldComponent34;
import kuro.module.world.WorldComponent35;
import kuro.module.world.WorldComponent36;
import kuro.module.world.WorldComponent37;
import kuro.module.world.WorldComponent38;
import kuro.module.world.WorldComponent39;
import kuro.module.world.WorldComponent4;
import kuro.module.world.WorldComponent5;
import kuro.module.world.WorldComponent6;
import kuro.module.world.WorldComponent7;
import kuro.module.world.WorldComponent8;
import kuro.module.world.WorldComponent9;
import kuro.render.gui.DebugModule;
import kuro.render.particle.ParticleComponent2;
import kuro.render.particle.ParticleComponent3;
import kuro.ui.model.ModelComponent;
import kuro.ui.model.ModelComponent2;
import kuro.ui.model.TargetModule;

public final class ClickguiModule {
   public static final List<List<String>> LIST = List.of(
      List.of("CrystalAura", "Auto Crystal", "Crystal Optimizer"),
      List.of("AutoMace", "MaceKiller", "MaceSwap", "Breach Swap", "Mace Pot", "Mace Prediction"),
      List.of("Auto Shield Breaker", "StunWeb"),
      List.of("Auto Shield", "Instant Shield"),
      List.of("Wind Charge Aura", "Key Wind Charge", "Short Wind Charge"),
      List.of("Instant Lunge", "LungeAssist", "Spear Assist"),
      List.of("Grapple", "KeyPearlMacro", "PearlCatch"),
      List.of("AutoPot", "AutoPotRefill", "AutoDrain"),
      List.of("AutoCart", "Cart Refill", "Cart Stealer"),
      List.of("Auto Totem", "Totem Hand"),
      List.of("Velocity", "JumpReset"),
      List.of("Sprint", "Keep Sprint", "WTap"),
      List.of("Hit Fix", "No Miss Delay", "Hit Flick"),
      List.of("FakeLag", "Blink"),
      List.of("TargetFilter", "Friends", "Middle Click Friend", "Teams", "AntiBot"),
      List.of("ESP", "Item ESP", "StorageESP", "BlockESP", "Shield Renderer"),
      List.of("Camera", "Zoom", "FreeLook", "FreeCam", "No Bounce", "NoHurtCam"),
      List.of("Hit Effects", "Death Effects", "HitSounds"),
      List.of("HUD", "ArrayLists", "TargetHUD", "Notifications"),
      List.of("Chest Stealer", "InvItems", "Auto Armor", "Auto Loot"),
      List.of("Auto Tool", "Auto Pickaxe"),
      List.of("Scaffold", "SafeWalk", "Fast Bridge"),
      List.of("FastPlace", "Fast EXP"),
      List.of("Auto GG", "Auto Text"),
      List.of("StashFinder", "ChunkFinder", "PrimeChunkFinder"),
      List.of("NameProtect", "SkinProtect", "Inventory Protect")
   );

   public static void update() {
      apply(new ClickGUIModule(), "client.clickgui");
      apply(new ArrayListsModule(), "client.arraylists");
      apply(new TargetModule(), "hud.watermark");
      apply(new ModelComponent(), "hud.targethud");
      apply(new ModelComponent2(), "hud.editor");
      apply(new KillAuraModule(), "combat.killaura");
      apply(new AimAssistModule(), "combat.aimassist");
      apply(new AntiBotModule(), "combat.antibot");
      apply(new TriggerBotModule(), "combat.triggerbot");
      apply(new SwordBotModule(), "combat.swordbot");
      apply(new AutoCrystalModule(), "combat.autocrystal");
      apply(new CrystalOptimizerModule(), "combat.crystaloptimizer");
      apply(new CrystalAuraModule(), "combat.crystalaura");
      apply(new FakeLagModule(), "combat.fakelag");
      apply(new KuroReachModule(), "combat.kuroreach");
      apply(new StunWebModule(), "combat.stunweb");
      apply(new AutoAnchorModule(), "combat.anchor");
      apply(new AnchorMacroModule(), "combat.anchormacro");
      apply(new SafeAnchorModule(), "combat.safeanchor");
      apply(new MaceSwapModule(), "combat.maceswap");
      apply(new MaceKillerModule(), "combat.macekiller");
      apply(new LungeAssistModule(), "combat.lungeassist");
      apply(new SpearAssistModule(), "combat.spearassist");
      apply(new AutoMaceModule(), "combat.automace");
      apply(new WTapModule(), "combat.wtap");
      apply(new ReachModule(), "combat.reach");
      apply(new HitboxModule(), "combat.hitbox");
      apply(new HitSoundsModule(), "combat.hitsounds");
      apply(new BacktrackModule(), "combat.backtrack");
      apply(new BlockHitModule(), "combat.blockhit");
      apply(new AutoClickerModule(), "combat.autoclicker");
      apply(new CriticalsModule(), "combat.criticals");
      apply(new AutoPotModule(), "combat.autopot");
      apply(new AutoPotRefillModule(), "combat.autopotrefill");
      apply(new AutoDrainModule(), "combat.autodrain");
      apply(new AutoCartModule(), "combat.autocart");
      apply(new VelocityModule(), "combat.velocity");
      apply(new TargetFilterModule(), "combat.targetfilter");
      apply(new GrappleModule(), "combat.grapple");
      apply(new StrafeFixModule(), "movement.movementfix");
      apply(new BlinkModule(), "movement.blink");
      apply(new UtilComponent7(), "movement.disabler");
      apply(new MinemenAntiVoidModule(), "minemen.antivoid");
      apply(new MinemenBhopModule(), "minemen.bhop");
      apply(new MinemenDashModule(), "minemen.dash");
      apply(new MinemenDebugModule(), "minemen.debug");
      apply(new MinemenFlyModule(), "minemen.fly");
      apply(new MinemenGlideModule(), "minemen.glide");
      apply(new MinemenHighJumpModule(), "minemen.highjump");
      apply(new MinemenNoFallModule(), "minemen.nofall");
      apply(new MinemenScaffoldModule(), "minemen.scaffold");
      apply(new MinemenSpiderModule(), "minemen.spider");
      apply(new MinemenStepModule(), "minemen.step");
      apply(new MinemenTargetStrafeModule(), "minemen.targetstrafe");
      apply(new MinemenTeleportModule(), "minemen.teleport");
      apply(new MinemenVelocityModule(), "minemen.velocity");
      apply(new UtilComponent11(), "movement.divebomb");
      apply(new KeyPearlMacroModule(), "movement.keypearlmacro");
      apply(new UtilComponent8(), "movement.pearlcatch");
      apply(new UtilComponent12(), "movement.jumpreset");
      apply(new UtilComponent4(), "movement.speed");
      apply(new UtilComponent2(), "movement.sprint");
      apply(new UtilComponent5(), "movement.parkour");
      apply(new AutoToolModule(), "misc.autotool");
      apply(new MiddleClickFriendModule(), "misc.middleclickfriend");
      apply(new ChestStealerModule(), "misc.cheststealer");
      apply(new AutoArmorModule(), "misc.autoarmor");
      apply(new AutoTextModule(), "misc.autotext");
      apply(new PotionRefillModule(), "misc.potionrefill");
      apply(new AntiActionModule(), "combat.antiaction");
      apply(new WorldComponent30(), "render.nobounce");
      apply(new AntiTrapModule(), "misc.antitrap");
      apply(new CartStealerModule(), "misc.cartstealer");
      apply(new CartRefillModule(), "misc.cartrefill");
      apply(new AutoLootModule(), "misc.autoloot");
      apply(new AutoPickaxeModule(), "misc.autopickaxe");
      apply(new FastEXPModule(), "misc.fastexp");
      apply(new UtilComponent3(), "movement.fastbridge");
      apply(new InstantLungeModule(), "combat.instantlunge");
      apply(new WorldComponent35(), "render.shieldrenderer");
      apply(new WorldComponent4(), "render.trails");
      apply(new WorldComponent7(), "render.antiresourcepack");
      apply(new NoMissDelayModule(), "combat.nomissdelay");
      apply(new KeepSprintModule(), "combat.keepsprint");
      apply(new AutoShieldModule(), "combat.autoshield");
      apply(new KeyWindChargeModule(), "combat.keywindcharge");
      apply(new InstantShieldModule(), "combat.instantshield");
      apply(new BreachSwapModule(), "combat.breachswap");
      apply(new UtilComponent10(), "movement.nojumpdelay");
      apply(new MacePotModule(), "combat.macepot");
      apply(new InstantCrossbowModule(), "combat.instantcrossbow");
      apply(new SwapHitModule(), "combat.swaphit");
      apply(new GhostPlaceModule(), "combat.ghostplace");
      apply(new HitFlickModule(), "combat.hitflick");
      apply(new AutoShieldBreakerModule(), "combat.autoshieldbreaker");
      apply(new AntiWebModule(), "combat.antiweb");
      apply(new HitFixModule(), "combat.hitfix");
      apply(new PredictDoubleHandModule(), "combat.predictdoublehand");
      apply(new WindChargeAuraModule(), "combat.windchargeaura");
      apply(new ShortWindChargeModule(), "combat.shortwindcharge");
      apply(new MacePredictionModule(), "combat.maceprediction");
      apply(new AutoElytraModule(), "combat.autoelytra");
      apply(new UtilComponent(), "movement.fly");
      apply(new NoFallModule(), "movement.nofall");
      apply(new UtilComponent9(), "movement.antihunger");
      apply(new UtilComponent6(), "movement.tridenthelper");
      apply(new TeamsModule(), "misc.teams");
      apply(new FriendsModule(), "misc.friends");
      apply(new NotificationsModule(), "misc.notifications");
      apply(new AutoTotemModule(), "misc.autototem");
      apply(new InvTotemModule(), "misc.autoinventorytotem");
      apply(new TotemHandModule(), "misc.totemhand");
      apply(new TransactionLoggerModule(), "misc.transactions");
      apply(new ScriptSettingsModule(), "misc.scriptsettings");
      apply(new InvItemsModule(), "misc.invitems");
      apply(new NameProtectModule(), "misc.nameprotect");
      apply(new SkinProtectModule(), "misc.skinprotect");
      apply(new AntiVanishModule(), "misc.antivanish");
      apply(new AutoGGModule(), "misc.autogg");
      apply(new GambleRiggerModule(), "misc.gamblerigger");
      apply(new WorldComponent22(), "render.nametags");
      apply(new WorldComponent11(), "render.pearlpredict");
      apply(new FreeLookModule(), "render.freelook");
      apply(new WorldComponent9(), "render.freecam");
      apply(new WorldComponent18(), "render.jumpcircles");
      apply(new WorldComponent32(), "render.jumpburst");
      apply(new WorldComponent8(), "render.blockoverlay");
      apply(new WorldComponent19(), "render.aura");
      apply(new WorldComponent(), "render.targetglow");
      apply(new WorldComponent20(), "render.esp");
      apply(new WorldComponent38(), "render.itemesp");
      apply(new OffModule(), "render.hiteffects");
      apply(new WorldComponent21(), "render.handglow");
      apply(new WorldComponent25(), "render.deatheffects");
      apply(new WorldComponent23(), "render.totemspirits");
      apply(new ParticleComponent3(), "atmosphere.atmosphere");
      apply(new WorldComponent31(), "render.gearoverlay");
      apply(new ParticleComponent2(), "atmosphere.blizzard");
      apply(new WorldComponent3(), "render.storageesp");
      apply(new ChunkFinderModule(), "render.chunkfinder");
      apply(new WorldComponent29(), "render.crosshair");
      apply(new WorldComponent34(), "render.blockesp");
      apply(new WorldComponent37(), "render.stashfinder");
      apply(new WorldComponent17(), "render.waypoints");
      apply(new WorldComponent16(), "render.inventoryprotect");
      apply(new WorldComponent5(), "render.regionmap");
      apply(new WorldComponent33(), "render.playerbypass");
      apply(new SoundDetectorNotifierModule(), "render.sounddetectornotifier");
      apply(new PrimeChunkFinderModule(), "misc.primechunkfinder");
      apply(new VecComponent(), "blatant.anchorhunter");
      apply(new WorldComponent36(), "render.xray");
      apply(new WorldComponent2(), "render.zoom");
      apply(new WorldComponent24(), "render.nohurtcam");
      apply(new WorldComponent28(), "render.renderoptimizer");
      apply(new WorldComponent12(), "render.totemanimation");
      apply(new WorldComponent6(), "render.cameratweaks");
      apply(new WorldComponent39(), "render.caveanalyzer");
      apply(new WorldComponent14(), "render.fullbright");
      apply(new WorldComponent26(), "render.animations");
      apply(new AutoMineModule(), "world.automine");
      apply(new AutoTrapModule(), "world.autotrap");
      apply(new FastPlaceModule(), "world.fastplace");
      apply(new SafeWalkModule(), "world.safewalk");
      apply(new PatternBuilderModule(), "world.patternbuilder");
      apply(new Scaffold(), "blatant.scaffold");
      apply(new CharacterModule(), "slop.character");
      apply(new TrackComponent2(), "slop.csknife");
      apply(new TrackComponent4(), "slop.handaura");
      apply(new TrackComponent5(), "slop.handpose");
      apply(new TrackComponent3(), "slop.particles");
      apply(new TrackComponent(), "slop.totemspirit");
      updateMain();
      updateNext();
      updateAlt();
   }

   public static void updateMain() {
      try (InputStream stream = ClickguiModule.class.getResourceAsStream("/assets/kuroplus/module-inventory.txt")) {
         if (stream == null) {
            throw new IOException("Missing protected module inventory");
         }

         String content = new String(stream.readAllBytes(), StandardCharsets.UTF_8);
         List<String> actual = RegistryComponent.REF.getList().stream().map(RegistryComponent4::getId).sorted().toList();
         boolean matched;
         if (content.startsWith("sha256:")) {
            String digest = SignedDocument.digest(String.join("\n", actual).getBytes(StandardCharsets.UTF_8));
            matched = content.equals("sha256:" + actual.size() + ":" + digest);
         } else {
            matched = content.lines().toList().equals(actual);
         }

         if (!matched || !RegistryComponent.REF.getSet().isEmpty()) {
            throw new IllegalStateException("Protected module registration differs from the release inventory");
         }
      } catch (IOException | java.security.GeneralSecurityException ex) {
         throw new IllegalStateException("Could not read the protected module inventory", ex);
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static void updateNext() {
      label49:
      for (List list : LIST) {
         RegistryComponent4 registryComponent4 = RegistryComponent.REF.compute((String)list.get(0));

         for (String str : (Iterable<String>)list.subList(1, list.size())) {
            RegistryComponent4 registryComponent42 = RegistryComponent.REF.compute(str);
            if (registryComponent4 != null && registryComponent42 != null) {
               registryComponent4.apply(registryComponent42);
            } else {
               DebugModule.applyAlt("Module group " + (String)list.get(0) + ": missing " + (registryComponent4 == null ? (String)list.get(0) : str));
            }
         }

         if (registryComponent4 instanceof WorldComponent6) {
            registryComponent4.apply_10(true);
         } else {
            label39:
            switch (-1751327046 ^ 814304358) {
               case -1491758372:
               default:
                  break;
               case -1299069053:
                  continue;
            }
         }

         label44:
         while (true) {
            switch (-1201070243 ^ 184080606) {
               case -1491758372:
               default:
                  break;
               case -1299069053:
                  continue label49;
            }
         }
      }
   }

   public static void updateAlt() {
      apply(
         AutoPotRefillModule.class,
         PotionRefillModule.class,
         "Potion Refill",
         "Also fills empty hotbar slots with potions (was the Potion Refill module)",
         null,
         Set.of()
      );
      apply(
         TotemHandModule.class,
         PredictDoubleHandModule.class,
         "Predict Double Hand",
         "Also holds a totem when your health and nearby enemies say a lethal hit is likely (was Predict Double Hand)",
         null,
         Set.of()
      );
      apply(
         WorldComponent20.class,
         WorldComponent22.class,
         "NameTags",
         "Player nametags through walls: name, health, distance, ping and held item (was the NameTags module)",
         null,
         Set.of()
      );
      AutoAnchorModule autoAnchorModule = RegistryComponent.REF.compute(AutoAnchorModule.class);
      AnchorMacroModule anchorMacroModule = RegistryComponent.REF.compute(AnchorMacroModule.class);
      if (autoAnchorModule != null && anchorMacroModule != null) {
         HashSet set2 = new HashSet();

         for (kuro.core.world.WorldComponent9 worldComponent9 : autoAnchorModule.getListNext()) {
            set2.add(worldComponent9.getTextAlt());
         }

         set2.add("Safe Anchor");
         set2.add("Legit Mode");
         apply(
            AutoAnchorModule.class,
            AnchorMacroModule.class,
            "Legit Mode",
            "You aim; it only charges and blows up the anchor with your crosshair on it, with Self Protection glowstone (was AnchorMacro)",
            autoAnchorModule::check_36,
            set2
         );
         RegistryComponent5.LIST.add(() -> {
            if (anchorMacroModule.check_36()) {
               label44:
               for (kuro.core.world.WorldComponent9 worldComponent92 : anchorMacroModule.getListNext()) {
                  if (!worldComponent92.getTextAlt().equals("Safe Anchor")) {
                     int num = 1515264042 ^ -1471958710;

                     while (true) {
                        switch (num) {
                           case -233658016:
                           default:
                              if (worldComponent92.getTextAlt().equals("Legit Mode")) {
                                 if (!Boolean.TRUE.equals(worldComponent92.getObject())) {
                                    ((kuro.core.world.WorldComponent8)worldComponent92).apply(true);
                                 }
                                 continue label44;
                              }

                              num = -1768024887 + 1891537694;
                              break;
                           case 123512807:
                              kuro.core.world.WorldComponent9 elem = autoAnchorModule.computeMain(worldComponent92.getTextAlt());
                              if (elem != null && elem.getClass() == worldComponent92.getClass() && !Objects.equals(elem.getObject(), worldComponent92.getObject())) {
                                 kuro.core.world.WorldComponent9 worldComponent93 = worldComponent92;
                                 worldComponent93.apply(elem.getObject());
                              }
                              continue label44;
                        }
                     }
                  }
               }
            }
         });
      }
   }

   public static void apply(
      Class<? extends RegistryComponent4> class_,
      Class<? extends RegistryComponent4> class2,
      String string,
      String string2,
      Supplier<Boolean> supplier,
      Set<String> set
   ) {
      RegistryComponent4 registryComponent4 = RegistryComponent.REF.compute(class_);
      RegistryComponent4 registryComponent42 = RegistryComponent.REF.compute(class2);
      if (registryComponent4 != null && registryComponent42 != null) {
         registryComponent42.update_10();
         registryComponent42.apply(supplier != null ? supplier : registryComponent4::check_36);
         kuro.core.world.WorldComponent4 worldComponent4 = new kuro.core.world.WorldComponent4(string, string2, registryComponent42);
         worldComponent4.compute(string);
         registryComponent4.apply(new kuro.core.world.WorldComponent9[]{worldComponent4});
         ArrayList list = new ArrayList();

         for (kuro.core.world.WorldComponent9 worldComponent9 : registryComponent42.getListNext()) {
            if (!set.contains(worldComponent9.getTextAlt())) {
               worldComponent9.compute(string);
               list.add(worldComponent9);
            }
         }

         registryComponent4.apply(worldComponent4, list, worldComponent4::getBoolean);
      }
   }

   public static void apply(RegistryComponent4 arg, String string) {
      RegistryComponent.REF.apply(arg, string);
   }
}
