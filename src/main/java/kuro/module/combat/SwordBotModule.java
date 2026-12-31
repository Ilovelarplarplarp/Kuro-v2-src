package kuro.module.combat;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ThreadLocalRandom;
import kuro.config.QolConfig;
import kuro.core.cfg.CfgComponent11;
import kuro.core.cfg.CfgComponent15;
import kuro.core.cfg.CfgComponent16;
import kuro.core.cfg.CfgComponent2;
import kuro.core.cfg.CfgComponent23;
import kuro.core.cfg.CfgComponent9;
import kuro.core.io.IoApi;
import kuro.core.io.IoComponent7;
import kuro.core.net.NaNModule;
import kuro.core.net.NetApi;
import kuro.core.net.NetComponent;
import kuro.core.net.NetComponent10;
import kuro.core.net.NetComponent11;
import kuro.core.net.NetComponent12;
import kuro.core.net.NetComponent13;
import kuro.core.net.NetComponent14;
import kuro.core.net.NetComponent15;
import kuro.core.net.NetComponent16;
import kuro.core.net.NetComponent2;
import kuro.core.net.NetComponent3;
import kuro.core.net.NetComponent4;
import kuro.core.net.NetComponent5;
import kuro.core.net.NetComponent7;
import kuro.core.net.NetComponent8;
import kuro.core.net.NetComponent9;
import kuro.core.ref.RefComponent;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent3;
import kuro.core.world.WorldComponent7;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent3;
import kuro.event.KuroEvent6;
import kuro.hud.widget.WidgetComponent3;
import kuro.input.InputComponent11;
import kuro.input.InputComponent17;
import kuro.mixin.KeyBindingAccessor2;
import kuro.mixin.MinecraftClientAccessor2;
import kuro.module.misc.TeamsModule;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gl.GlComponent3;
import kuro.render.gl.GlComponent5;
import kuro.render.gl.GlComponent9;
import kuro.render.gui.DebugModule;
import kuro.render.gui.GuiComponent12;
import kuro.render.gui.GuiComponent16;
import kuro.render.gui.GuiComponent18;
import kuro.render.gui.GuiComponent20;
import kuro.render.gui.GuiComponent22;
import kuro.render.gui.GuiComponent23;
import kuro.render.gui.GuiComponent30;
import kuro.render.gui.GuiComponent7;
import kuro.render.gui.GuiComponent9;
import kuro.ui.notify.NotifyComponent;
import kuro.ui.screen.RegionmapModule;
import kuro.ui.screen.ScreenComponent;
import kuro.ui.screen.ScreenScreen6;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.ShapeContext;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.DisconnectedScreen;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.damage.DamageTypes;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.ZombieEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.BundleS2CPacket;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public final class SwordBotModule extends RegistryComponent4 {
   public static final MinecraftClient MC = MinecraftClient.getInstance();
   public static final float AMOUNT = 0.92F;
   public final WorldComponent3<SwordBotModule.Mode3> ref = new WorldComponent3<>(
      "Aim Mode",
      "Magnetic camera assist, silent server rotations, Legit: magnetic with a drifting, human-looking aim, or Full Legit: Legit aim plus human reaction time, mistimed inputs and misses, with its own settings",
      SwordBotModule.Mode3.REF
   );
   public final WorldComponent7 refAlt = new WorldComponent7("Range", 2.5, 4.5, 2.85, 3.0, 0.05);
   public final WorldComponent10 refNext = new WorldComponent10("Aim Range", "Target acquisition and auto-walk range", 6.5, 3.0, 64.0, 0.5);
   public final WorldComponent10 refMain = new WorldComponent10("Aim Speed", "Magnetic tracking speed", 32.0, 5.0, 60.0, 1.0);
   public static final double VALUE = 91.0;
   public static final double VALUEAlt = 91.0;
   public final WorldComponent7 refSub = new WorldComponent7("Reaction Time", 0.0, 600.0, 140.0, 210.0, 10.0);
   public final WorldComponent10 refExtra = new WorldComponent10(
      "Aim Error", "Degrees the aim wanders and trails a moving target, on top of the Legit aim", 0.7, 0.0, 4.0, 0.1
   );
   public final WorldComponent10 refCore = new WorldComponent10(
      "Aim Strength", "How hard the aim pulls onto the target: lower is a slower, gentler pull that still gets there on its own", 100.0, 0.0, 100.0, 5.0
   );
   public final WorldComponent7 refAux = new WorldComponent7("Tracking Accuracy", 50.0, 100.0, 90.0, 100.0, 1.0);
   public final WorldComponent7 ref_8 = new WorldComponent7("Max Turn Speed", 120.0, 1080.0, 720.0, 1080.0, 10.0);
   public final WorldComponent7 ref_9 = new WorldComponent7("Aim Deadzone", 0.0, 6.0, 0.2, 0.4, 0.1);
   public final WorldComponent7 ref_10 = new WorldComponent7("Hit Miss Chance", 0.0, 50.0, 0.0, 0.0, 1.0);
   public final WorldComponent7 ref_11 = new WorldComponent7("Edge Miss Chance", 0.0, 80.0, 0.0, 0.0, 1.0);
   public final WorldComponent7 ref_12 = new WorldComponent7("Hurt Miss Chance", 0.0, 80.0, 0.0, 0.0, 1.0);
   public final WorldComponent10 ref_13 = new WorldComponent10(
      "Jump Reset Miss Chance", "Percent of jump resets that are skipped or come a few ticks late", 5.0, 0.0, 100.0, 5.0
   );
   public final WorldComponent10 ref_14 = new WorldComponent10(
      "Sprint Reset Miss Chance", "Percent of W-taps and S-taps that are skipped or late", 5.0, 0.0, 100.0, 5.0
   );
   public final WorldComponent10 ref_15 = new WorldComponent10(
      "Crit Miss Chance", "Percent of crits that are mistimed and land as a normal hit", 0.0, 0.0, 100.0, 5.0
   );
   public final WorldComponent10 ref_16 = new WorldComponent10(
      "Rod/Bow Miss Chance", "Percent of rod casts and arrows aimed just off the target", 10.0, 0.0, 50.0, 1.0
   );
   public final WorldComponent10 ref_17 = new WorldComponent10("Shield Miss Chance", "Percent of blocks that come up late or not at all", 15.0, 0.0, 100.0, 5.0);
   public final WorldComponent10 ref_18 = new WorldComponent10(
      "Strafe Jitter", "Percent of strafe direction changes that come 1-3 ticks early or late", 20.0, 0.0, 100.0, 5.0
   );
   public final WorldComponent10 ref_19 = new WorldComponent10(
      "Session Variance", "How much better or worse each session plays: scales the miss chances and reaction times", 15.0, 0.0, 50.0, 5.0
   );
   public final WorldComponent8 ref_20 = new WorldComponent8("Jump Reset", "Jump on the tick a hit lands to convert knockback into a counter-crit chance", true);
   public final WorldComponent8 ref_21 = new WorldComponent8(
      "Fight Recorder",
      "Saves every tick of each fight to kuroplus/fights, to see afterwards why a round was lost. A kick or ban also saves the last 30 seconds",
      false
   );
   public final WorldComponent8 ref_22 = new WorldComponent8(
      "Sweep Hits", "Unsprinted ground sweeps (incl. strafe-catch and the silent expanded-box swing)", true
   );
   public final WorldComponent8 ref_23 = new WorldComponent8(
      "Block Hit",
      "1.8 fights on Magnetic: a 100 ms block after every sword hit (the Block Hit module's Manual timing). Does nothing in 1.9 fights or the other aim modes",
      true
   );
   public final WorldComponent8 ref_24 = new WorldComponent8(
      "Sprint Reset", "W-tap / S-tap after a confirmed non-crit hit so the next hit carries sprint knockback", true
   );
   public final WorldComponent8 ref_25 = new WorldComponent8(
      "Hit Select", "Delay the opening swing 1-2 ticks when they are closing/swinging head-on, then counter-hit", true
   );
   public final WorldComponent8 ref_26 = new WorldComponent8(
      "Backsweep", "Snap-turn and sweep a flank-er who strafed behind your forward plane inside reach", false
   );
   public final WorldComponent8 ref_27 = new WorldComponent8("Auto Walk", "Automatically control spacing, sprint resets, and strafing", true);
   public final WorldComponent8 ref_28 = new WorldComponent8("Gap Closer", "Timed sprint-jump into an opening crit when closing distance", true);
   public final WorldComponent8 ref_29 = new WorldComponent8("Shield Disabler", "Swap to an axe for one hit to disable a raised shield, then swap back", true);
   public final WorldComponent8 ref_30 = new WorldComponent8("Smart Strafe", "Circle-strafe out of enemy crosshair", true);
   public final WorldComponent8 ref_31 = new WorldComponent8("Click Only", "Only run while holding left click", false);
   public final WorldComponent8 ref_32 = new WorldComponent8("Mobs", "Target mobs and bots in addition to players", false);
   public final WorldComponent8 ref_33 = new WorldComponent8("Combat Cue", "Display live Hit Delta counter and active bot state", true);
   public final WorldComponent8 ref_34 = new WorldComponent8("Chase", "Sprint and sprint-jump after a target that runs away", true);
   public final WorldComponent10 ref_35 = new WorldComponent10("Chase Range", "How far a locked target is followed", 16.0, 6.0, 128.0, 1.0);
   public final WorldComponent8 ref_36 = new WorldComponent8(
      "Avoid Hazards", "Keep out of lava, fire, cactus, cobwebs and drops; jump steps and small gaps", true
   );
   public final WorldComponent8 ref_37 = new WorldComponent8(
      "Auto Eat", "Eat whatever is in the hotbar: golden apples when low on health, food when hungry", true
   );
   public final WorldComponent10 ref_38 = new WorldComponent10("Eat Health", "Health at or below which a golden apple is eaten", 10.0, 2.0, 19.0, 1.0);
   public final WorldComponent8 ref_39 = new WorldComponent8(
      "Auto Potion", "Healing, regeneration, speed, strength and fire resistance, only when each makes sense", true
   );
   public final WorldComponent10 ref_40 = new WorldComponent10("Potion Health", "Health at or below which a healing potion is used", 8.0, 2.0, 18.0, 1.0);
   public final WorldComponent8 ref_41 = new WorldComponent8("Off After Death", "Turns the bot off when you die or lose a duel", true);
   public final WorldComponent8 ref_42 = new WorldComponent8(
      "Auto Rod", "One rod cast at 3-5.5 blocks as they walk in, rod us, or after a trade pushes us apart; sword straight back out", true
   );
   public final WorldComponent8 ref_43 = new WorldComponent8("Auto Bow", "Shoot a target that is out of reach with a bow", true);
   public final WorldComponent10 ref_44 = new WorldComponent10("Bow Range", "Farthest target to shoot at", 30.0, 10.0, 60.0, 1.0);
   public final WorldComponent8 ref_45 = new WorldComponent8(
      "Pearl Follow", "Follow a target that runs: pearl to where their own pearl lands, or after them when they get away on foot", true
   );
   public final WorldComponent8 ref_46 = new WorldComponent8(
      "Pearl Escape", "One hit from death with them pressing in: pearl away and eat. Up to 3 times a fight, then fight back", true
   );
   public final WorldComponent8 ref_47 = new WorldComponent8(
      "Auto Place", "Cobweb a fleeing or rushing enemy, lava an enemy stuck in a web, and pick the lava back up", true
   );
   public final WorldComponent8 ref_48 = new WorldComponent8(
      "Water Saves", "Water bucket to break a fall, put out fire and wash away a web you are stuck in", true
   );
   public final WorldComponent8 ref_49 = new WorldComponent8(
      "Auto Shield", "Raise an offhand shield while your attack recharges and the enemy can hit you", true
   );
   public final WorldComponent8 ref_50 = new WorldComponent8(
      "Falling Opener", "First hit of an exchange: jump in and land a sprint hit on the way down instead of a crit. Only while Fake-Outs is off", true
   );
   public final WorldComponent8 ref_51 = new WorldComponent8(
      "Hit Risers", "Stay on the ground against a jumper and hit them while they are still going up", true
   );
   public final WorldComponent8 ref_52 = new WorldComponent8(
      "Wall Pressure", "Keep pressing someone who has a wall behind them, and crit them while they reel", true
   );
   public final WorldComponent8 ref_53 = new WorldComponent8(
      "Early Swing", "Swing a little before someone running in reaches 3 blocks on screen: he is closer on the server", false
   );
   public final WorldComponent8 ref_54 = new WorldComponent8(
      "S-Tap Bait", "Step back for two ticks just outside reach as the gap closes, so their first swing falls short", true
   );
   public final WorldComponent8 ref_55 = new WorldComponent8("Combo Escape", "Being comboed: jump and hold S for a moment to get out of their reach", true);
   public final WorldComponent8 ref_56 = new WorldComponent8(
      "Fake-Outs", "In neutral, fake with a stutter step or a strafe swap instead of jumping in; a fake that keeps failing on an opponent is dropped", true
   );
   public final WorldComponent8 ref_57 = new WorldComponent8(
      "Smart Decisions",
      "Read the opponent (jump resets, shielding, whiffs, crits, strafe side) and press, hold or refuse each trade on the terms; spacing, crit jumps and sprint resets follow the read",
      true
   );
   public final WorldComponent10 ref_58 = new WorldComponent10(
      "Decision Aggression",
      "How eagerly Smart Decisions presses a trade: -1 refuses anything not clearly ours, +1 presses trades it would hold",
      0.0,
      -1.0,
      1.0,
      0.1
   );
   public final WorldComponent8 ref_59 = new WorldComponent8(
      "Learned Sense",
      "A small network that learns from your own fights who lands the next hit, and nudges Smart Decisions with it. A lost fight is learned twice. It starts with no say and gains it over about 3000 exchanges",
      true
   );
   public final Map<String, SwordBotModule.Entry> map = new HashMap<>();
   public String text = "sword";
   public int count = -1000;
   public int countAlt = -1;
   public static boolean flag;
   public final WorldComponent8 ref_60 = new WorldComponent8(
      "Share Training Data",
      "Send your fights to the Kuro+ team, tick by tick, to train the networks everyone gets. Only numbers about the fight and the items held: no names, no servers, no chat. You are asked once, and can change it here",
      false
   );
   public final WorldComponent8 ref_61 = new WorldComponent8("Asked To Share", "Whether the sharing question has been answered", false);
   public final WorldComponent8 ref_62 = new WorldComponent8(
      "Learned Choices",
      "A network picks which coded move to make (so far: W-tap, S-tap or keep sprinting after a hit) and learns from the two seconds after each one. It plays by the rules until it has evidence. Full Legit varies its picks like a person; the other modes take the best one",
      true
   );
   public final WorldComponent10 ref_63 = new WorldComponent10(
      "Experiment Rate",
      "Percent of choices where the bot deliberately tries a different move to learn from it (not used in Full Legit, which varies by itself). 0 stops experimenting",
      5.0,
      0.0,
      20.0,
      1.0
   );
   public int countNext;
   public int countMain = -1;
   public final NetComponent4 ref_64 = new NetComponent4();
   public NetComponent14.Mode2 ref_65 = NetComponent14.Mode2.REFAlt;
   public NetComponent14.Entry ref_66;
   public double value = Double.NaN;
   public boolean flagAlt;
   public int countSub = -100;
   public int countExtra;
   public int countCore = -100;
   public boolean flagNext;
   public final int[] countArray = new int[4];
   public final int[] countArrayAlt = new int[4];
   public final int[] countArrayNext = new int[4];
   public boolean flagMain;
   public boolean flagSub;
   public boolean flagExtra;
   public boolean flagCore;
   public boolean flagAux;
   public boolean flag_8;
   public boolean flag_9;
   public float amount;
   public float amountAlt = Float.NaN;
   public int countAux = -1000;
   public String textAlt = "";
   public int count_8;
   public int count_9;
   public int count_10;
   public boolean flag_10;
   public int count_11 = -1000;
   public int count_12 = -1000;
   public int count_13 = -1000;
   public int count_14;
   public int count_15;
   public int count_16;
   public int count_17;
   public int count_18;
   public int count_19 = -100;
   public int count_20 = -100;
   public int count_21 = -1000;
   public int count_22 = -1000;
   public int count_23;
   public int count_24 = -100;
   public int count_25;
   public int count_26;
   public int count_27;
   public int count_28;
   public int count_29;
   public int count_30;
   public int count_31;
   public int count_32 = -100;
   public int count_33;
   public int count_34;
   public int count_35;
   public int count_36;
   public int count_37 = -1;
   public int count_38;
   public int count_39 = -100;
   public int count_40 = -100;
   public int count_41;
   public int count_42;
   public int count_43;
   public int count_44;
   public int count_45;
   public int count_46;
   public int count_47 = -1000;
   public int count_48;
   public int count_49;
   public int count_50 = -100;
   public int count_51 = -100;
   public boolean flag_11;
   public double valueAlt;
   public int count_52 = -100;
   public int count_53;
   public int count_54;
   public int count_55;
   public int count_56;
   public int count_57 = -100;
   public int count_58;
   public int count_59;
   public int count_60 = -100;
   public int count_61;
   public int count_62 = -100;
   public int count_63 = -100;
   public int count_64;
   public boolean flag_12;
   public boolean flag_13;
   public boolean flag_14;
   public double valueNext = 17.0;
   public double valueMain;
   public int count_65 = -100;
   public long longVal = System.nanoTime();
   public float amountNext = 0.0F;
   public float amountMain = 0.0F;
   public float amountSub = 0.0F;
   public float amountExtra = 0.0F;
   public float amountCore = 0.0F;
   public float amountAux = 0.0F;
   public float amount_8 = 0.0F;
   public float amount_9 = 0.0F;
   public float amount_10;
   public int count_66;
   public boolean flag_15;
   public float amount_11;
   public float amount_12;
   public float amount_13;
   public float amount_14;
   public float amount_15;
   public float amount_16;
   public float amount_17;
   public float amount_18;
   public float amount_19;
   public float amount_20;
   public float amount_21;
   public int count_67;
   public float amount_22;
   public float amount_23;
   public float amount_24;
   public float amount_25;
   public float amount_26;
   public float amount_27;
   public float amount_28;
   public float amount_29;
   public float amount_30;
   public float amount_31;
   public float amount_32;
   public float amount_33;
   public boolean flag_16;
   public boolean flag_17;
   public final NetComponent ref_67;
   public float amount_34;
   public volatile int count_68;
   public SwordBotModule.Mode ref_68;
   public int count_69;
   public int count_70;
   public int count_71;
   public int count_72;
   public int count_73;
   public int count_74;
   public boolean flag_18;
   public int count_75;
   public int count_76;
   public double valueSub;
   public double valueExtra;
   public int count_77;
   public int count_78;
   public int count_79;
   public static final float AMOUNTAlt = 4.0F;
   public int count_80;
   public int count_81;
   public LivingEntity livingEntity;
   public int count_82;
   public int count_83;
   public boolean flag_19;
   public static final int COUNT = 2;
   public static final int COUNTAlt = 4;
   public int count_84;
   public int count_85;
   public int count_86;
   public boolean flag_20;
   public int count_87;
   public boolean flag_21;
   public boolean flag_22;
   public int count_88;
   public float amount_35;
   public double valueCore;
   public int count_89;
   public int count_90;
   public LivingEntity livingEntityAlt;
   public int count_91;
   public double valueAux;
   public double value_8;
   public boolean flag_23;
   public boolean flag_24;
   public LivingEntity livingEntityNext;
   public boolean flag_25;
   public boolean flag_26;
   public boolean flag_27;
   public int count_92;
   public double value_9;
   public static final int COUNTNext = 0;
   public static final int COUNTMain = 1;
   public static final int COUNTSub = 2;
   public final NetComponent16 ref_69;
   public final int[] countArrayMain;
   public final int[] countArraySub;
   public boolean flag_28;
   public boolean flag_29;
   public boolean flag_30;
   public int count_93;
   public int count_94;
   public double value_10;
   public double value_11;
   public double value_12;
   public double value_13;
   public double value_14;
   public double value_15;
   public double value_16;
   public int count_95;
   public float amount_36;
   public float amount_37;
   public int count_96;
   public int count_97;
   public float amount_38;
   public int count_98;
   public double value_17;
   public double value_18;
   public double value_19;
   public double value_20;
   public float amount_39;
   public int count_99;
   public int count_100;
   public boolean flag_31;
   public int count_101;
   public int count_102;
   public LivingEntity livingEntityMain;
   public boolean flag_32;
   public double value_21;
   public long longValAlt;
   public Entity entity;
   public boolean flag_33;
   public int count_103;
   public int count_104;
   public int count_105;
   public int count_106;
   public int count_107;
   public int count_108;
   public int count_109;
   public int count_110;
   public int count_111;
   public int count_112;
   public boolean flag_34;
   public int count_113;
   public int count_114;
   public int count_115;
   public int count_116;
   public double value_22;
   public int count_117;
   public int count_118;
   public LivingEntity livingEntitySub;
   public int count_119;
   public int count_120;
   public int count_121;
   public int count_122;
   public int count_123;
   public final CombatComponent ref_70;
   public boolean flag_35;
   public long longValNext;
   public final ConcurrentLinkedQueue<String> concurrentLinkedQueue;
   public int count_124;
   public long longValMain;
   public UUID uUID;
   public int count_125;
   public boolean flag_36;
   public boolean flag_37;
   public int count_126;
   public int count_127;
   public boolean flag_38;
   public final boolean[] flagArray;
   public final int[] countArrayExtra;
   public int count_128;
   public SwordBotModule.Mode2 ref_71;
   public int count_129;
   public int count_130;
   public int count_131;
   public int count_132;
   public Item item;
   public int count_133;
   public boolean flag_39;
   public boolean flag_40;
   public boolean flag_41;
   public int count_134;
   public int count_135;
   public int count_136;
   public int count_137;
   public int count_138;
   public int count_139;
   public static final int COUNTExtra = 3;
   public int count_140;
   public int count_141;
   public Vec3d vec3d;
   public Vec3d vec3dAlt;
   public Vec3d vec3dNext;
   public int count_142;
   public final Set<Integer> set;
   public Vec3d vec3dMain;
   public BlockHitResult blockHitResult;
   public BlockPos blockPos;
   public boolean flag_42;
   public int count_143;
   public BlockPos blockPosAlt;
   public boolean flag_43;
   public int count_144;
   public int count_145;
   public boolean flag_44;
   public int count_146;
   public int count_147;
   public float amount_40;
   public float amount_41;
   public float amount_42;
   public float amount_43;
   public int count_148;
   public int count_149;
   public int count_150;
   public boolean flag_45;
   public boolean flag_46;
   public int count_151;
   public int count_152;
   public int count_153;
   public int count_154;
   public double value_23;
   public double value_24;
   public double value_25;
   public int count_155;
   public float amount_44;
   public LivingEntity livingEntityExtra;
   public NetComponent12.Mode ref_72;
   public double value_26;
   public double value_27;
   public double value_28;
   public int count_156;
   public int count_157;
   public int count_158;
   public int count_159;
   public int count_160;
   public int count_161;
   public int count_162;
   public int count_163;
   public int count_164;
   public double value_29;
   public double value_30;
   public double value_31;
   public double value_32;
   public boolean flag_47;
   public long longValSub;
   public int count_165;
   public int count_166;
   public String textNext;
   public int count_167;
   public int count_168;
   public double value_33;
   public String textMain;
   public int count_169;
   public int count_170;
   public int count_171;
   public int count_172;
   public final NaNModule ref_73;
   public boolean flag_48;
   public int count_173;
   public double value_34;
   public double value_35;
   public static final float AMOUNTNext = 0.85F;
   public static final float[] AMOUNTARRAY = new float[]{11.0F, 8.0F, 13.0F};
   public int count_174;
   public int count_175;
   public boolean flag_49;
   public float amount_45;
   public long longValExtra;
   public long longValCore;
   public int count_176;
   public int count_177;
   public Vec3d vec3dSub;

   public static float computeFloat(float f, float g) {
      return f + ThreadLocalRandom.current().nextFloat() * (g - f);
   }

   public SwordBotModule() {
      super("SwordBot", "State-driven 1.9+ sword PvP bot with eye-to-AABB reach, sprint resets, and crit timing", RegistryMode.REF);
      this.amount_10 = this.amount_29 = 0.0F;
      this.count_66 = Integer.MIN_VALUE;
      this.flag_15 = false;
      this.amount_16 = 1.0F;
      this.amount_18 = 0.25F;
      this.amount_19 = 1.0F;
      this.amount_24 = 1.0F;
      this.amount_28 = 1.0F;
      this.amount_30 = 7.0F;
      this.amount_32 = 0.12F;
      this.ref_67 = new NetComponent(new Random());
      this.ref_68 = SwordBotModule.Mode.REF;
      this.count_69 = 0;
      this.count_70 = 0;
      this.count_71 = -100;
      this.count_72 = 0;
      this.count_73 = -100;
      this.count_74 = -100;
      this.count_75 = -1000;
      this.count_76 = -1;
      this.valueSub = Double.NaN;
      this.valueExtra = Double.NaN;
      this.count_77 = 0;
      this.count_78 = -100;
      this.count_79 = -100;
      this.count_80 = 0;
      this.count_81 = -1;
      this.count_83 = 0;
      this.flag_19 = false;
      this.count_84 = 0;
      this.count_85 = -1;
      this.count_86 = -100;
      this.flag_20 = false;
      this.count_87 = -100;
      this.flag_21 = false;
      this.flag_22 = false;
      this.count_88 = Integer.MIN_VALUE;
      this.count_89 = -1;
      this.count_90 = 0;
      this.livingEntityAlt = null;
      this.count_91 = -100;
      this.valueAux = 0.0;
      this.value_8 = 0.0;
      this.flag_23 = false;
      this.flag_24 = false;
      this.livingEntityNext = null;
      this.flag_25 = false;
      this.flag_26 = false;
      this.flag_27 = false;
      this.count_92 = -100;
      this.value_9 = 0.0;
      this.ref_69 = new NetComponent16(new Random());
      this.countArrayMain = new int[2];
      this.countArraySub = new int[2];
      this.flag_28 = false;
      this.flag_29 = false;
      this.flag_30 = false;
      this.count_93 = 0;
      this.count_94 = -1;
      this.value_10 = Double.NaN;
      this.value_11 = 100.0;
      this.value_12 = 1080.0;
      this.value_13 = 0.3;
      this.count_95 = -1;
      this.amount_36 = 0.0F;
      this.amount_37 = 0.0F;
      this.count_96 = 0;
      this.count_97 = -1;
      this.amount_38 = 0.0F;
      this.count_98 = -100;
      this.value_17 = 0.0;
      this.value_18 = 0.0;
      this.value_19 = 0.0;
      this.value_20 = 0.0;
      this.amount_39 = Float.NaN;
      this.count_99 = -100;
      this.count_100 = -1;
      this.flag_31 = false;
      this.count_101 = -1;
      this.count_102 = 0;
      this.livingEntityMain = null;
      this.flag_32 = false;
      this.value_21 = 95.0;
      this.longValAlt = 0L;
      this.entity = null;
      this.flag_33 = false;
      this.count_103 = -100;
      this.count_104 = -100;
      this.count_105 = 0;
      this.count_106 = 0;
      this.count_107 = 0;
      this.count_108 = 0;
      this.count_109 = 0;
      this.count_110 = 0;
      this.count_111 = 0;
      this.count_112 = 0;
      this.flag_34 = false;
      this.count_113 = -1;
      this.count_114 = 0;
      this.count_115 = 1;
      this.count_116 = 0;
      this.value_22 = 3.0;
      this.count_117 = 1;
      this.count_118 = 12;
      this.livingEntitySub = null;
      this.count_119 = 0;
      this.count_120 = 0;
      this.count_121 = -100;
      this.count_122 = -100;
      this.count_123 = 0;
      this.ref_70 = new CombatComponent();
      this.longValNext = 0L;
      this.concurrentLinkedQueue = new ConcurrentLinkedQueue<>();
      this.count_124 = 0;
      this.longValMain = 0L;
      this.uUID = null;
      this.count_125 = 0;
      this.flag_36 = false;
      this.flag_37 = false;
      this.flag_38 = false;
      this.flagArray = new boolean[4];
      this.countArrayExtra = new int[4];
      this.count_128 = 2;
      this.ref_71 = SwordBotModule.Mode2.REF;
      this.count_129 = 0;
      this.count_130 = 0;
      this.count_131 = -1;
      this.count_132 = -1;
      this.item = null;
      this.count_133 = 0;
      this.flag_39 = false;
      this.flag_40 = false;
      this.flag_41 = false;
      this.count_134 = 0;
      this.count_135 = 0;
      this.count_136 = 0;
      this.count_137 = 0;
      this.count_138 = 20;
      this.count_139 = 0;
      this.count_140 = 0;
      this.count_141 = Integer.MIN_VALUE;
      this.vec3d = null;
      this.vec3dAlt = null;
      this.vec3dNext = null;
      this.set = new HashSet<>();
      this.vec3dMain = null;
      this.blockHitResult = null;
      this.blockPos = null;
      this.flag_42 = false;
      this.count_143 = 0;
      this.blockPosAlt = null;
      this.flag_43 = false;
      this.count_144 = 0;
      this.count_145 = 0;
      this.flag_44 = false;
      this.count_146 = 0;
      this.count_147 = 3;
      this.amount_40 = Float.NaN;
      this.amount_41 = Float.NaN;
      this.count_151 = -1;
      this.count_152 = -100;
      this.amount_44 = 88.0F;
      this.count_156 = Integer.MIN_VALUE;
      this.count_157 = Integer.MIN_VALUE;
      this.count_162 = -1;
      this.count_163 = 1;
      this.flag_47 = false;
      this.longValSub = System.currentTimeMillis();
      this.count_165 = 0;
      this.count_166 = 0;
      this.textNext = "";
      this.count_167 = 0;
      this.count_168 = -100;
      this.textMain = "";
      this.count_169 = 0;
      this.count_170 = 0;
      this.count_171 = 0;
      this.count_172 = 0;
      this.ref_73 = new NaNModule();
      this.count_175 = -1;
      this.amount_45 = 0.6F;
      this.count_176 = -1;
      this.count_177 = 0;
      this.ref_35.compute(this.ref_34::getBoolean);
      this.refSub.compute(this::checkAux);
      this.ref_23.compute(() -> this.ref.getEnum() == SwordBotModule.Mode3.REF);
      this.refExtra.compute(() -> this.ref.getEnum() == SwordBotModule.Mode3.REFNext);
      this.refCore.compute(() -> this.ref.getEnum() != SwordBotModule.Mode3.REFAlt);
      this.refAux.compute(this::checkAux);
      this.ref_8.compute(this::checkAux);
      this.ref_9.compute(this::checkAux);
      this.ref_10.compute(this::checkAux);
      this.ref_11.compute(this::checkAux);
      this.ref_12.compute(this::checkAux);
      this.ref_13.compute(this::check_27);
      this.ref_14.compute(this::check_27);
      this.ref_15.compute(this::check_27);
      this.ref_16.compute(this::check_27);
      this.ref_17.compute(this::check_27);
      this.ref_18.compute(this::check_27);
      this.ref_19.compute(this::check_27);
      this.ref_38.compute(this.ref_37::getBoolean);
      this.ref_40.compute(this.ref_39::getBoolean);
      this.ref_44.compute(this.ref_43::getBoolean);
      this.ref_58.compute(this.ref_57::getBoolean);
      this.ref_59.compute(this.ref_57::getBoolean);
      this.ref_62.compute(this.ref_57::getBoolean);
      this.ref_61.compute(() -> false);
      this.ref_63.compute(() -> this.ref_57.getBoolean() && this.ref_62.getBoolean() && !this.check_18());
      this.apply(
         this.ref,
         this.refAlt,
         this.refNext,
         this.refMain,
         this.refCore,
         this.ref_20,
         this.ref_23,
         this.ref_21,
         this.ref_27,
         this.ref_28,
         this.ref_30,
         this.ref_34,
         this.ref_35,
         this.ref_37,
         this.ref_38,
         this.ref_39,
         this.ref_40,
         this.ref_42,
         this.ref_43,
         this.ref_44,
         this.ref_45,
         this.ref_49,
         this.ref_46,
         this.ref_47,
         this.ref_53,
         this.ref_54,
         this.ref_55,
         this.ref_57,
         this.ref_58,
         this.ref_59,
         this.ref_62,
         this.ref_60,
         this.ref_61,
         this.ref_63,
         this.ref_31,
         this.ref_32,
         this.ref_33,
         this.ref_41,
         this.refSub,
         this.refExtra,
         this.refAux,
         this.ref_8,
         this.ref_9,
         this.ref_10,
         this.ref_11,
         this.ref_12,
         this.ref_13,
         this.ref_14,
         this.ref_15,
         this.ref_16,
         this.ref_17,
         this.ref_18,
         this.ref_19
      );
   }

   @Override
   public void update() {
      if (NetComponent13.check() && !this.ref_61.getBoolean() && MC.player != null) {
         this.ref_61.apply(true);
         GuiComponent18.apply(MC, new ScreenScreen6(boolean_ -> {
            this.ref_60.apply(boolean_);
            if (boolean_) {
               NetComponent13.apply(MC.runDirectory.toPath().resolve("kuroplus").resolve("fights"));
            }
         }));
      } else if (this.ref_60.getBoolean()) {
         NetComponent13.apply(MC.runDirectory.toPath().resolve("kuroplus").resolve("fights"));
      }

      this.longVal = System.nanoTime();
      if (MC.player != null) {
         this.amountNext = MC.player.getYaw();
      }

      this.amountMain = 0.0F;
      this.amountSub = 0.0F;
      this.count_162 = -1;
      this.update_22();
      if (this.check_31()) {
         this.ref_69.apply(this.ref_19.getDoubleMain());
      }

      this.ref_68 = SwordBotModule.Mode.REF;
      this.count_69 = 0;
      this.count_11 = this.count_12 = this.count_37 = -1000;
      this.flagMain = this.flagCore = this.flagAux = this.flagExtra = this.flag_11 = false;
      this.count_76 = -1;
      this.count_78 = -100;
      this.count_168 = this.count_92 = this.count_71 = this.countSub = -100;
      this.flagAlt = this.flagNext = this.flag_12 = this.flag_13 = this.flag_14 = false;
      this.countExtra = 0;
      this.countCore = -100;
      this.count_75 = -1000;
      this.count_120 = this.count_116 = this.count_170 = 0;
      this.count_160 = 0;
      this.count_161 = 0;
      this.count_158 = this.count_159 = 0;
      this.count_157 = Integer.MIN_VALUE;
      this.count_83 = 0;
      this.flag_19 = false;
      this.count_84 = 0;
      this.count_85 = -1;
      this.count_86 = -100;
      this.flag_20 = false;
      this.count_87 = -100;
      this.flag_21 = this.flag_22 = false;
      this.count_88 = Integer.MIN_VALUE;
      this.count_89 = -1;
      this.count_90 = 0;
      this.livingEntityAlt = null;
      this.count_91 = -100;
      this.valueAux = this.value_8 = 0.0;
      this.flag_23 = this.flag_24 = false;
      this.livingEntityNext = null;
      Arrays.fill(this.countArrayMain, -1000);
      this.flag_28 = this.flag_29 = this.flag_30 = this.flag_31 = this.flag_32 = false;
      this.count_97 = this.count_100 = this.count_101 = -1;
      this.livingEntityMain = null;
      this.value_17 = this.value_18 = this.value_19 = 0.0;
      this.amount_39 = Float.NaN;
      this.entity = null;
      this.count_103 = -100;
      this.update_19();
      this.longValAlt = 0L;
      this.count_104 = -100;
      this.ref_64.updateAlt();
      this.count = -1000;
      this.updateExt();

      for (SwordBotModule.Entry mapEntry : this.map.values()) {
         mapEntry.refAltAlt().update();
      }

      this.ref_65 = NetComponent14.Mode2.REFAlt;
      this.ref_66 = null;
      this.value = Double.NaN;
      this.count_105 = this.count_106 = this.count_107 = this.count_108 = this.count_109 = 0;
      this.count_110 = this.count_111 = this.count_112 = 0;
      this.flag_34 = false;
      this.count_113 = -1;
      this.count_114 = 0;
      this.count_115 = 1;
      this.count_116 = 0;
      this.livingEntitySub = null;
      this.count_119 = 0;
      this.count_120 = 0;
      this.count_80 = 0;
      this.count_81 = -1;
      this.count_151 = -1;
      this.count_123 = 0;
      this.count_124 = 0;
      this.longValMain = 0L;
      this.uUID = null;
      this.count_125 = 0;
      this.ref_71 = SwordBotModule.Mode2.REF;
      this.count_134 = this.count_135 = this.count_137 = this.count_139 = 0;
      this.count_140 = 0;
      this.count_141 = Integer.MIN_VALUE;
      this.vec3d = null;
      this.count_143 = 0;
      this.blockPosAlt = null;
      this.flag_44 = false;
      this.count_146 = 0;
      this.flag_41 = false;
      this.amount_40 = this.amount_41 = Float.NaN;
      this.apply(AimAssistModule.class);
      this.apply(TriggerBotModule.class);
      this.apply(WTapModule.class);
   }

   @Override
   public void updateAlt() {
      if (this.ref_60.getBoolean()) {
         NetComponent13.apply(MC.runDirectory.toPath().resolve("kuroplus").resolve("fights"));
      }

      this.update_20();
      this.updateExtra();
      this.ref_73.close();
      if (MC.player != null) {
         int num = 0;

         while (num < 4 && this.matches(MC.player, false)) {
            num++;
         }

         this.update_26();
         this.update_25();
         this.update_15();
         this.updateMain();
      }

      this.update_24();
      InputComponent11.updateCore();
      this.entity = null;
      if (MC.player != null) {
         this.amountNext = MC.player.getYaw();
      }

      this.amountMain = 0.0F;
      this.amountSub = 0.0F;
      this.count_162 = -1;
      this.ref_68 = SwordBotModule.Mode.REF;
      this.livingEntitySub = null;
      this.count_119 = 0;
   }

   public void apply(Class<? extends RegistryComponent4> class_) {
      RegistryComponent4 registryComponent4 = RegistryComponent.REF.compute(class_);
      if (registryComponent4 != null && registryComponent4.check_36()) {
         registryComponent4.applyExt(false);
      }
   }

   @KuroEvent6
   public void apply(CfgComponent16 arg) {
      if (this.check_36() && arg.get() == CfgComponent16.Mode.REF) {
         ClientPlayerEntity player2 = MC.player;
         if (this.ref.getEnum() == SwordBotModule.Mode3.REFAlt) {
            this.applyExt(player2);
         }

         this.updateNext();
         this.update_14();
      }
   }

   public void applyExt(ClientPlayerEntity clientPlayerEntity) {
      if (clientPlayerEntity != null && MC.world != null && !GuiComponent18.matches(MC)) {
         if (!this.ref_31.getBoolean() || this.check_21()) {
            if (this.ref_71 != SwordBotModule.Mode2.REFMain && !this.checkAlt()) {
               LivingEntity living = this.computeLivingEntityAlt(clientPlayerEntity);
               if (this.flag_37) {
                  InputComponent11.updateCore();
               } else {
                  float fVal = NetComponent11.computeFloat(this.refMain.getDoubleMain());
                  if (this.livingEntityAlt != null && this.livingEntityAlt.isAlive() && !this.livingEntityAlt.isRemoved()) {
                     float[] fValArr = this.compute(clientPlayerEntity, this.livingEntityAlt);
                     InputComponent11.apply(fValArr[0], fValArr[1], fVal, 10, this);
                  } else {
                     if (living != null && !Float.isNaN(this.amount_41)) {
                        InputComponent11.apply(this.amount_40, this.amount_41, fVal, 10, this);
                     } else if (living != null && this.computeDouble(clientPlayerEntity, (Entity)living) <= this.refNext.getDoubleMain()) {
                        this.apply(0.05F);
                        float[] fValArr2 = this.compute(this.compute(clientPlayerEntity, living, 1.0F, 0.65F), clientPlayerEntity, living);
                        InputComponent11.apply(fValArr2[0], fValArr2[1], fVal, 10, this);
                     } else {
                        InputComponent11.apply(this);
                     }
                  }
               }
            }
         }
      }
   }

   @KuroEvent6
   public void apply(CfgComponent11 arg) {
      if (this.check_36() && this.ref.getEnum() != SwordBotModule.Mode3.REFAlt) {
         long longVal2 = System.nanoTime();
         float fVal = Math.clamp((float)(longVal2 - this.longVal) / 1.0E9F, 5.0E-4F, 0.05F);
         this.longVal = longVal2;
         ClientPlayerEntity player2 = MC.player;
         if (player2 != null && MC.world != null && !GuiComponent18.matches(MC)) {
            float fVal2 = player2.getYaw();
            float fVal3 = player2.getPitch();
            float fVal4 = this.computeFloatAlt(fVal2 - this.amountNext);
            this.amountNext = fVal2;
            if (!this.ref_31.getBoolean() || this.check_21()) {
               if (MC.interactionManager == null || !MC.interactionManager.isBreakingBlock()) {
                  LivingEntity living = this.computeLivingEntityAlt(player2);
                  if (living != null) {
                     this.amount_33 = 0.25F;
                     float fVal5 = MC.getRenderTickCounter() != null ? MC.getRenderTickCounter().getTickProgress(true) : 1.0F;
                     if (!Float.isNaN(this.amount_41) && this.livingEntityExtra == living) {
                        this.apply(player2, fVal5);
                     }

                     boolean flag2 = !Float.isNaN(this.amount_41);
                     boolean flag3 = this.ref.getEnum() == SwordBotModule.Mode3.REFNext || this.ref.getEnum() == SwordBotModule.Mode3.REFMain;
                     boolean flag4 = this.ref.getEnum() == SwordBotModule.Mode3.REFMain;
                     float fVal6 = this.checkSub() ? 0.0F : (1.0F - player2.getAttackCooldownProgress(0.0F)) * player2.getAttackCooldownProgressPerTick();
                     float fVal7 = !flag4 ? 1.0F : (fVal6 <= 1.5F ? 0.4F : 1.2F);
                     this.amount_19 = this.amount_19 + (fVal7 - this.amount_19) * (1.0F - (float)Math.exp(-18.0F * fVal));
                     if (!flag2) {
                        this.apply(fVal);
                     }

                     float[] fValArr = !flag2
                        ? this.compute(flag3 ? this.compute(player2, living, fVal5) : this.compute(player2, living, fVal5, 0.5F), player2, living)
                        : new float[]{this.amount_40, this.amount_41};
                     boolean flag5 = flag2 != this.flag_47;
                     if (flag2) {
                        if (flag5) {
                           this.amount_42 = this.amount_40;
                           this.amount_43 = this.amount_41;
                        } else {
                           float fVal8 = 1.0F - (float)Math.exp(-14.0F * fVal);
                           this.amount_42 = this.amount_42 + this.computeFloatAlt(this.amount_40 - this.amount_42) * fVal8;
                           this.amount_43 = this.amount_43 + (this.amount_41 - this.amount_43) * fVal8;
                        }

                        fValArr = new float[]{this.amount_42, this.amount_43};
                     }

                     this.flag_47 = flag2;
                     if (flag5) {
                        this.flag_15 = false;
                        this.amount_9 = this.amount_10 = this.amount_29 = 0.0F;
                     }

                     float fVal9 = this.computeFloatAlt(fValArr[0] - fVal2);
                     float fVal10 = fValArr[1] - fVal3;
                     boolean flag6 = Math.abs(this.computeFloatAlt(fValArr[0] - this.amountAux)) > 6.0F || Math.abs(fValArr[1] - this.amount_8) > 6.0F;
                     boolean flag7 = this.computeDouble(player2, (Entity)living) <= this.value_22 + 0.5;
                     boolean flag8 = living.getId() != this.count_66 || flag6 && !flag7 && !flag5 && !flag2;
                     if (!flag8 && !flag5) {
                        float fVal11 = 1.0F - (float)Math.exp((flag4 ? -this.amount_30 : -12.0F) * fVal);
                        float fVal12 = 0.0F;
                        if (flag4 && !flag2) {
                           double dVal = living.getX() - player2.getX();
                           double dVal2 = living.getZ() - player2.getZ();
                           Vec3d vec = player2.getVelocity();
                           fVal12 = (float)Math.clamp(
                              Math.toDegrees((dVal2 * vec.x - dVal * vec.z) / Math.max(0.25, dVal * dVal + dVal2 * dVal2)) * 20.0, -720.0, 720.0
                           );
                        }

                        float fVal13 = flag4 ? 300.0F : 720.0F;
                        this.amount_26 = this.amount_26 + (fVal12 - this.amount_26) * (1.0F - (float)Math.exp(-25.0F * fVal));
                        this.amount_29 = this.amount_29
                           + (Math.clamp(this.computeFloatAlt(fValArr[0] - this.amountAux) / fVal, -fVal13, fVal13) - this.amount_26 - this.amount_29) * fVal11;
                        this.amount_9 = this.amount_29 + this.amount_26;
                        this.amount_10 = this.amount_10 + (Math.clamp((fValArr[1] - this.amount_8) / fVal, -360.0F, 360.0F) - this.amount_10) * fVal11;
                     } else {
                        this.count_66 = living.getId();
                        this.amount_9 = this.amount_10 = this.amount_29 = 0.0F;
                     }

                     float fVal14 = !flag8 && !flag5 ? Math.clamp(this.computeFloatAlt(fValArr[0] - this.amountAux) / fVal, -720.0F, 720.0F) : 0.0F;
                     float fVal15 = !flag8 && !flag5 ? Math.clamp((fValArr[1] - this.amount_8) / fVal, -360.0F, 360.0F) : 0.0F;
                     this.amountAux = fValArr[0];
                     this.amount_8 = fValArr[1];
                     double dVal3 = Math.max(0.5, this.computeDouble(player2, (Entity)living));
                     if (flag4 && !flag2) {
                        this.update_18();
                        this.ref_67
                           .applyAlt(
                              (float)this.refSub.getDouble(),
                              (float)this.refSub.getDoubleMain(),
                              (float)(this.value_11 / 100.0),
                              (float)this.value_12,
                              (float)this.value_13
                           );
                        this.ref_67.apply(this.getFloat());
                        if (flag8) {
                           this.ref_67.update();
                        }

                        if (player2.hurtTime > this.count_67) {
                           this.ref_67.apply((ThreadLocalRandom.current().nextBoolean() ? 1.0F : -1.0F) * computeFloat(0.8F, 1.6F), computeFloat(-0.5F, 0.5F));
                        }

                        this.count_67 = player2.hurtTime;
                        if (Math.abs(fVal4) > 0.15F && fVal4 * fVal9 < 0.0F) {
                           this.ref_67.updateAlt();
                           this.amountMain = 0.0F;
                           this.amountSub = 0.0F;
                        } else {
                           float fVal16 = (float)Math.toDegrees(Math.atan2(living.getWidth() * 0.42, dVal3));
                           float fVal17 = (float)Math.toDegrees(Math.atan2(living.getHeight() * 0.42, dVal3));
                           boolean flag9 = fVal6 <= 6.0F && dVal3 <= this.value_22 + 1.2;
                           this.amount_34 = this.amount_34 + ((flag9 ? 1.0F : 0.0F) - this.amount_34) * (1.0F - (float)Math.exp(-10.0F * fVal));
                           float fVal18 = (float)Math.sqrt(32.0 / Math.max(5.0, this.refMain.getDoubleMain())) / this.getFloat();
                           this.count_68 = Math.abs(fVal9) > fVal16 * 0.6F && Math.abs(fVal9) < fVal16 * 4.0F && dVal3 <= this.value_22 + 1.5
                              ? (fVal9 > 0.0F ? 1 : -1)
                              : 0;
                           float fVal19 = !flag8 && !flag5 ? this.amount_26 * 0.85F * this.getFloat() : 0.0F;
                           boolean flag10 = this.flag_29;
                           float[] fValArr2 = this.ref_67
                              .compute(flag10 ? 0.0F : fVal9, fVal10, flag10 ? 0.0F : fVal14 - fVal19, fVal15, fVal16, fVal17, this.amount_34, fVal18, fVal);
                           this.apply(player2, fValArr2[0] + (flag10 ? 0.0F : fVal19 * fVal), fValArr2[1]);
                        }
                     } else {
                        this.count_67 = player2.hurtTime;
                        boolean flag11 = !player2.isOnGround() && player2.getVelocity().y > 0.3;
                        this.flag_16 = flag11;
                        double dVal4 = Math.toDegrees(Math.atan2(living.getWidth() * 0.42, dVal3));
                        double dVal5 = Math.toDegrees(Math.atan2(living.getHeight() * 0.42, dVal3));
                        boolean flag12 = Math.abs(fVal9) <= dVal4 && Math.abs(fVal10) <= dVal5;
                        float fVal20 = player2.isOnGround() && player2.hurtTime <= 0 && !(dVal3 <= this.value_22 + 0.4) ? 1.0F : 1.35F;
                        float fVal21 = this.refMain.getDoubleMain().floatValue() * fVal20 * 1.6F * this.getFloat();
                        if (flag12) {
                           fVal21 *= flag3 ? 0.45F : 0.7F;
                        }

                        boolean flag13 = Math.abs(fVal9) <= dVal4 * 0.55 && Math.abs(fVal10) <= dVal5 * 0.55;
                        if (flag13) {
                           fVal21 *= flag3 ? 0.35F : 0.45F;
                        }

                        float fVal22 = flag4 && !flag2 ? (float)(this.value_11 / 100.0) : 1.0F;
                        if (flag4 && !flag2 && Math.abs(this.amount_29) > 40.0F) {
                           float fVal23 = Math.signum(this.amount_29);
                           if (this.amount_37 != 0.0F && fVal23 != this.amount_37 && this.amount_36 <= 0.0F) {
                              this.amount_36 = this.getIntExtra() * 0.025F;
                           }

                           this.amount_37 = fVal23;
                        }

                        if (this.amount_36 > 0.0F) {
                           this.amount_36 -= fVal;
                           fVal22 = 0.0F;
                           fVal21 *= 0.35F;
                        }

                        if (flag4 && Math.abs(fVal9) < this.value_13 && flag12) {
                           fVal21 *= 0.15F;
                        }

                        if (fVal6 <= 4.0F && dVal3 <= this.value_22 + 0.8) {
                           boolean flag14 = true;
                        } else {
                           boolean flag15 = false;
                        }

                        boolean flag16 = Math.abs(fVal4) > 0.15F && fVal4 * fVal9 < 0.0F;
                        if (flag16) {
                           fVal21 *= 0.4F;
                           fVal22 = 0.0F;
                           this.amountExtra = 0.0F;
                           this.flag_15 = false;
                        }

                        boolean flag17 = flag8;
                        if (flag4 && !flag2) {
                           if (flag8) {
                              this.amount_15 = this.getIntExtra() * 0.05F;
                           }

                           if (this.amount_15 > 0.0F) {
                              this.amount_15 -= fVal;
                              if (this.amount_15 > 0.0F) {
                                 this.amountNext = fVal2;
                                 return;
                              }

                              flag17 = true;
                           }
                        }

                        float fVal24 = (float)Math.hypot(fVal9, fVal10);
                        this.amount_31 = flag12 ? 0.0F : this.amount_31 + fVal;
                        if (flag17 && !flag5 && !flag2 && !flag16 && fVal24 > 6.0F) {
                           this.flag_15 = true;
                           this.amount_11 = fVal9;
                           this.amount_12 = fVal10;
                           this.amount_13 = 0.0F;
                           float fVal25 = (float)Math.sqrt(32.0 / Math.max(5.0, this.refMain.getDoubleMain()));
                           this.amount_14 = Math.clamp((0.075F + fVal24 * 0.0013F) * fVal25, 0.09F, 0.34F) / this.getFloat();
                           this.amount_16 = 1.0F;
                           this.amount_32 = computeFloat(0.08F, 0.2F);
                           this.amount_24 = 1.0F;
                           this.amount_23 = 0.0F;
                        }

                        if (this.flag_15) {
                           this.amount_13 += fVal;
                           float fVal26 = Math.min(1.0F, this.amount_13 / this.amount_14);
                           float fVal27 = Math.min(1.0F, this.amount_13 / (this.amount_14 * 1.15F));
                           float fVal28 = 1.0F - computeFloat((float)Math.pow(fVal26, this.amount_24));
                           float fVal29 = 1.0F - computeFloat((float)Math.pow(fVal27, this.amount_24));
                           float fVal30 = fVal9 - this.amount_11 * (fVal28 + (1.0F - this.amount_16) * (1.0F - fVal28));
                           float fVal31 = fVal10 - this.amount_12 * fVal29 - this.amount_23 * (float)Math.sin(Math.PI * fVal27);
                           if (fVal27 >= 1.0F) {
                              this.flag_15 = false;
                              this.amount_31 = 0.0F;
                              this.amountExtra = this.amount_9;
                              this.amountCore = this.amount_10;
                           }

                           this.apply(player2, fVal30, fVal31);
                        } else {
                           float fVal32 = this.computeFloat(-fVal9, this.amountExtra - this.amount_9 * fVal22, fVal21, fVal, this.amount_9 * fVal22, true);
                           float fVal33 = this.computeFloat(-fVal10, this.amountCore - this.amount_10 * fVal22, fVal21, fVal, this.amount_10 * fVal22, false);
                           float fVal34 = (flag4 && !flag2 ? (float)this.value_12 : 90.0F + this.refMain.getDoubleMain().floatValue() * 6.0F)
                              * this.getFloat()
                              * fVal;
                           if (Math.abs(fVal32) > fVal34) {
                              this.amountExtra = this.amountExtra * (fVal34 / Math.abs(fVal32));
                              fVal32 = Math.copySign(fVal34, fVal32);
                           }

                           if (Math.abs(fVal33) > fVal34) {
                              this.amountCore = this.amountCore * (fVal34 / Math.abs(fVal33));
                              fVal33 = Math.copySign(fVal34, fVal33);
                           }

                           this.apply(player2, fVal32, fVal33);
                        }
                     }
                  } else if (this.check_31() && this.amount_33 > 0.0F) {
                     this.amount_33 -= fVal;
                     float[] fValArr3 = this.ref_67.compute(fVal);
                     this.apply(player2, fValArr3[0], fValArr3[1]);
                  } else {
                     this.amountMain = 0.0F;
                     this.amountSub = 0.0F;
                     this.update_22();
                     this.ref_67.updateAlt();
                     this.count_68 = 0;
                  }
               }
            }
         }
      }
   }

   public float getFloat() {
      return 0.25F + 0.75F * this.refCore.getDoubleMain().floatValue() / 100.0F;
   }

   @KuroEvent6(get = KuroEvent3.REFSub)
   public void apply(CfgComponent9 arg) {
      ClientPlayerEntity player2 = MC.player;
      if (arg.checkNext() && player2 != null && this.check_36() && this.count_104 == this.count_70 && this.flag_34) {
         if (this.ref_27.getBoolean() && !this.check() && !player2.isUsingItem() && player2.getHungerManager().getFoodLevel() > 6) {
            MC.options.backKey.setPressed(false);
            MC.options.forwardKey.setPressed(true);
            MC.options.sprintKey.setPressed(true);
         }
      }
   }

   @KuroEvent6(get = KuroEvent3.REF)
   public void applyAlt(CfgComponent9 arg) {
      if (arg.checkNext() && this.ref_60.getBoolean() && System.currentTimeMillis() - this.longValSub > 300000L) {
         this.longValSub = System.currentTimeMillis();
         NetComponent13.apply(MC.runDirectory.toPath().resolve("kuroplus").resolve("fights"));
      }

      if (arg.checkNext() && MC.world == null && this.ref_21.getBoolean() && GuiComponent18.computeScreen(MC) instanceof DisconnectedScreen disconnectedScreen) {
         this.ref_73.close();
         this.ref_73.apply(MC.runDirectory.toPath().resolve("kuroplus").resolve("fights"), disconnectedScreen.getNarratedTitle().getString());
      }

      if (arg.checkNext() && MC.player != null && MC.world != null) {
         ClientPlayerEntity player2 = MC.player;
         this.count_70++;
         if (this.entity != null && this.count_103 != this.count_70) {
            this.entity = null;
         }

         this.applyMain(player2);
         if (this.check_36()) {
            this.updateSub();
            this.applyExtra(player2);
            this.applyNext(player2);
            if (player2.isDead()) {
               this.applyNext(true);
            }

            if (this.ref_41.getBoolean() && player2.isDead()) {
               this.update_16();
            } else {
               if (this.count_83 > 0) {
                  this.count_83--;
               }

               if (this.count_125 > 0) {
                  this.count_125--;
               }

               if (this.count_114 > 0) {
                  this.count_114--;
                  if (this.count_114 <= 0) {
                     this.update_15();
                  }
               }

               if (this.flag_34) {
                  MC.options.jumpKey.setPressed(this.check_29());
                  this.flag_34 = false;
               }

               if (player2.hurtTime == 9 && !this.matchesNext(player2)) {
                  this.count_124++;
                  this.longValMain = System.currentTimeMillis();
                  this.count_79 = this.count_78;
                  this.count_78 = this.count_70;
                  this.count_119 = 0;
                  this.count_56++;
                  this.count_109++;
                  if (++this.count_80 >= 2 && !this.checkSub()) {
                     this.count_81 = this.count_70 + 18;
                  }

                  if (this.count_80 == 3) {
                     this.count_45++;
                     if (this.count_45 == 2) {
                        this.ref_70.apply("safer", 1);
                     }
                  }

                  LivingEntity living = this.computeLivingEntity(player2);
                  this.count_82 = living != null && living == this.livingEntity ? this.count_82 + 1 : 1;
                  this.livingEntity = living;
                  boolean flag2 = this.matches(living);
                  if (flag2) {
                     this.count_108++;
                     this.ref_70.apply("theirCrits", 1);
                     this.count_75 = this.count_70;
                  }

                  int num = (flag2 ? 2 : 1) + (this.count_82 >= 3 ? 1 : 0);
                  this.count_111 += num;
                  this.count_112 -= num;
                  this.ref_70.apply(flag2);
                  if (this.ref_57.getBoolean()) {
                     this.ref_64.applyAlt(flag2);
                  }

                  if (this.ref_59.getBoolean()) {
                     this.getNext().apply(false, this.count_70);
                  }

                  this.countNext--;
                  if (this.count_70 - this.count_19 <= 5 && ++this.count_17 == 2) {
                     this.ref_70.apply("longShield", 1);
                  }

                  boolean flag3 = living instanceof LivingEntity && !living.isOnGround() && living.getY() < living.lastY - 0.003;
                  this.count_23 = !flag3 ? 0 : (flag2 && this.computeDouble(player2, living) <= 0.1 ? 1 : 2);
                  if (this.count_23 == 1 && this.checkExtra()) {
                     this.count_27++;
                     this.flagAux = true;
                     this.count_24 = this.count_70;
                     this.count_25 = this.count_55;
                     this.count_26 = this.count_56;
                     this.ref_70.apply("deflects", 1);
                  }

                  boolean flag4 = living != null && living.getMainHandStack().isOf(Items.FISHING_ROD) && player2.distanceTo(living) > 3.5;
                  boolean flag5 = flag4
                     && this.ref_42.getBoolean()
                     && player2.distanceTo(living) <= (this.checkSub() ? 8.0 : 5.8)
                     && NetComponent2.computeInt(player2.getInventory(), Items.FISHING_ROD) != -1;
                  if (flag5) {
                     this.count_152 = this.count_70;
                     this.count_135 = 0;
                  }

                  if (flag4 && !this.check_15() && !flag5) {
                     this.count_160 = this.count_70 + 20;
                  }
               }

               if (this.livingEntitySub != null
                  && (
                     this.livingEntitySub.isRemoved()
                        || !this.livingEntitySub.isAlive()
                        || this.computeDouble(player2, (Entity)this.livingEntitySub) > this.refNext.getDoubleMain() + 2.0
                        || this.count_70 - this.count_120 > 35
                  )) {
                  this.count_119 = 0;
                  this.livingEntitySub = null;
               }

               if (!GuiComponent18.matches(MC) && (!this.ref_31.getBoolean() || this.check_21()) && !this.matchesMain(player2)) {
                  LivingEntity living2 = this.computeLivingEntityAlt(player2);
                  boolean flag6 = this.matchesNext(player2, living2);
                  if (living2 == null) {
                     this.count_84 = 0;
                     this.count_90 = 0;
                     this.livingEntityAlt = null;
                     this.flagAlt = false;
                     this.update_26();
                     if (this.ref_68 != SwordBotModule.Mode.REF) {
                        this.updateMain();
                        this.ref_68 = SwordBotModule.Mode.REF;
                     }
                  } else {
                     this.applyMain(living2);
                     double dVal = this.computeDouble(player2, (Entity)living2);
                     double dVal2 = Math.min(this.refAlt.getDoubleMain(), this.computeDoubleAlt(player2, living2));
                     this.value_22 = this.checkAux() ? Math.min(dVal2, this.getDouble()) : dVal2;
                     if (this.checkAux()) {
                        boolean flag7 = !living2.isOnGround() && (this.count_119 >= 1 || this.count_70 - this.count_78 <= 12);
                        this.value_22 = NetComponent14.computeDouble(this.value_22, dVal2, flag7, this.getDoubleAlt());
                     }

                     this.applyNext(player2, living2, dVal);
                     double dVal3 = player2.getVelocity().y;
                     boolean flag8 = !player2.isOnGround() && !player2.isClimbing() && !player2.isTouchingWater() && !player2.hasVehicle();
                     float fVal = this.computeFloatAlt(player2);
                     boolean flag9 = this.count_70 - this.count_78 <= 12 || player2.hurtTime > 0;
                     if (this.check_31()) {
                        this.applyAlt(player2, living2, dVal, fVal);
                     }

                     this.value_8 = this.valueAux;
                     this.valueAux = Math.hypot(player2.getVelocity().x, player2.getVelocity().z);
                     this.applyNext(living2);
                     if (this.ref_57.getBoolean() && !this.checkSub()) {
                        this.apply(player2, living2, dVal, fVal);
                     }

                     if (this.count_120 > this.count_78 && this.count_70 - this.count_120 == 9 && living2.isOnGround()) {
                        this.count_30++;
                        if (this.computeDouble(player2, living2) < -0.08) {
                           this.count_31++;
                        }

                        if (this.count_30 == 2 && this.check_19()) {
                           this.ref_70.apply("backer", 1);
                        }
                     }

                     if (!this.checkSub() && this.count_120 > this.count_78 && this.count_70 - this.count_120 == 4) {
                        double dVal4 = player2.getX() - living2.getX();
                        double dVal5 = player2.getZ() - living2.getZ();
                        double dVal6 = Math.max(0.001, Math.hypot(dVal4, dVal5));
                        this.count_48++;
                        if (NetComponent11.matchesAlt(
                           !living2.isOnGround(), ((living2.getX() - living2.lastX) * dVal4 + (living2.getZ() - living2.lastZ) * dVal5) / dVal6
                        )) {
                           this.count_49++;
                           this.ref_70.apply("jumpResetsSeen", 1);
                        }
                     }

                     boolean flag10 = !this.checkSub()
                        && player2.isOnGround()
                        && !this.matchesMain(player2, living2)
                        && NetComponent11.matches(this.count_42, this.count_43, this.count_44)
                        && NetComponent11.matches(
                           fVal,
                           this.matchesSub(player2),
                           !living2.isOnGround() && living2.getY() < living2.lastY - 0.03,
                           player2.getHealth() <= 4.0F,
                           dVal,
                           this.flagSub ? this.count_70 - this.count_39 : 0,
                           this.count_70 - this.count_40
                        )
                        && this.matchesExtra(player2, living2);
                     if (flag10 != this.flagSub) {
                        this.flagSub = flag10;
                        MC.options.sneakKey.setPressed(flag10);
                        if (flag10) {
                           this.count_39 = this.count_70;
                           this.count_41 = this.count_56;
                           this.flagExtra = true;
                           this.count_42++;
                           this.ref_70.apply("ducks", 1);
                        } else {
                           this.count_40 = this.count_70;
                        }
                     }

                     if (this.ref_20.getBoolean()
                        && player2.hurtTime >= 9
                        && player2.isOnGround()
                        && !player2.isTouchingWater()
                        && !this.matchesNext(player2)
                        && (this.computeLivingEntity(player2) != null || dVal <= 4.5)
                        && dVal <= 4.5
                        && !this.check()
                        && this.count_70 - this.count_104 > 2
                        && this.check_17()) {
                        MC.options.jumpKey.setPressed(true);
                        this.flag_34 = true;
                        this.count_104 = this.count_70;
                     }

                     if (this.count_100 == this.count_70) {
                        this.count_100 = -1;
                        if (this.ref_20.getBoolean() && player2.hurtTime > 0 && player2.isOnGround() && !player2.isTouchingWater() && dVal <= 3.5 && !this.check()) {
                           MC.options.jumpKey.setPressed(true);
                           this.flag_34 = true;
                           this.count_104 = this.count_70;
                        }
                     }

                     if (this.count_101 == this.count_70) {
                        this.count_101 = -1;
                        if (this.livingEntityMain != null && this.livingEntityMain.isAlive() && player2.isOnGround() && this.ref_68 == SwordBotModule.Mode.REFAlt
                           )
                         {
                           this.apply(player2, this.livingEntityMain, this.count_102);
                        }

                        this.livingEntityMain = null;
                     }

                     this.apply(player2, living2, dVal, dVal3, flag8, fVal, flag9);
                     if ((!this.ref_27.getBoolean() || !this.matches(player2, living2, dVal, flag6)) && this.ref_27.getBoolean()) {
                        this.apply(player2);
                        this.applyMain(player2, living2, dVal, flag8);
                        if (flag6) {
                           this.apply(player2, living2, dVal);
                        } else {
                           this.applyAlt(player2, living2, dVal);
                        }

                        if (this.check_15()) {
                           this.apply(player2, dVal);
                        }

                        this.applyEx(player2);
                        this.applySub(player2, living2, dVal, flag6);
                        this.apply(this.ref_68 == SwordBotModule.Mode.REFMain);
                        if (MC.options.forwardKey.isPressed() && MC.options.backKey.isPressed() && !this.check()) {
                           MC.options.backKey.setPressed(false);
                        }

                        if (MC.options.leftKey.isPressed() && MC.options.rightKey.isPressed() && (!this.checkExt() || !this.check_16())) {
                           this.updateCore();
                        }
                     }

                     this.apply(player2, living2, dVal, flag6);
                     this.applyAlt(player2, living2, dVal, flag6);
                     this.applyNext(player2, living2, dVal, fVal);
                     this.textNext = "busy:" + this.ref_71;
                     if (flag6) {
                        this.update_26();
                     } else {
                        int num2 = this.count_70 - Math.max(this.count_120, this.count_78);
                        if (this.flag_8 && (num2 < 40 || this.count_70 - this.count_16 > 120)) {
                           this.flag_8 = false;
                        }

                        if (!this.flag_8
                           && this.ref_29.getBoolean()
                           && !this.checkSub()
                           && this.count_113 == -1
                           && this.count_114 == 0
                           && player2.getOffHandStack().isOf(Items.SHIELD)
                           && this.getIntAux() != -1
                           && NetComponent11.matches(num2, dVal)) {
                           this.flag_8 = true;
                           this.count_16 = this.count_70;
                           GuiComponent12.applyAlt(this.getIntAux());
                           this.ref_70.apply("axeOpeners", 1);
                        }

                        if (!this.flag_8
                           && this.count_113 == -1
                           && this.count_114 == 0
                           && player2.getMainHandStack().isIn(ItemTags.AXES)
                           && !(living2 instanceof PlayerEntity player3 && this.matches(player3))) {
                           int num3 = this.getIntEx();
                           if (num3 != -1) {
                              GuiComponent12.applyAlt(num3);
                           }
                        }

                        this.textNext = "ourShield";
                        if (!this.matches(player2, living2, dVal, fVal)) {
                           if (this.ref_26.getBoolean() && player2.isOnGround() && fVal >= 0.92F) {
                              if (this.livingEntityAlt != null
                                 && this.count_70 == this.count_91 + 1
                                 && this.matches(player2, (Entity)this.livingEntityAlt)
                                 && this.livingEntityAlt.hurtTime <= this.getIntNext()
                                 && !(this.livingEntityAlt instanceof PlayerEntity player4 && this.matches(player4) && !this.matches(player2, player4))) {
                                 LivingEntity living3 = this.livingEntityAlt;
                                 this.livingEntityAlt = null;
                                 if (living3 != living2) {
                                    this.applyCore(player2);
                                 }

                                 this.applyAlt(player2, living3, false);
                                 return;
                              }

                              if (this.livingEntityAlt != null && this.count_70 > this.count_91 + 1) {
                                 this.livingEntityAlt = null;
                              }

                              if (this.livingEntityAlt == null) {
                                 LivingEntity living4 = this.computeLivingEntityNext(player2);
                                 if (living4 != null
                                    && living4.hurtTime <= this.getIntNext()
                                    && (!(living4 instanceof PlayerEntity player5) || !this.matches(player5) || this.matches(player2, player5))) {
                                    this.livingEntityAlt = living4;
                                    this.count_91 = this.count_70;
                                    this.applyAlt(player2, living4);
                                    this.textNext = "backsweep";
                                    return;
                                 }
                              }
                           } else {
                              this.livingEntityAlt = null;
                           }

                           Object obj = this.computeEntity(player2, living2);
                           if (obj == null
                              && this.ref_53.getBoolean()
                              && this.ref.getEnum() == SwordBotModule.Mode3.REFAlt
                              && !this.checkSub()
                              && dVal <= this.value_22
                              && this.matches(player2, (Entity)living2)
                              && this.matches(player2, (Entity)living2, this.value_22, false)) {
                              obj = living2;
                           }

                           this.textNext = "noCrosshair";
                           if (obj == null) {
                              if (dVal > this.value_22 + 0.1) {
                                 this.count_84 = 0;
                              }

                              this.count_71 = -100;
                              if (NetComponent11.matches(dVal, this.value_22)) {
                                 this.matches(0, this.getIntSub());
                              }

                              if (MC.crosshairTarget == null || MC.crosshairTarget.getType() != Type.BLOCK) {
                                 if (this.flag_29
                                    && this.count_76 != this.count_70
                                    && this.matches(fVal)
                                    && dVal <= this.value_22 + 0.35
                                    && this.matches(0, this.getIntSub())) {
                                    this.count_97 = this.count_70;
                                 }

                                 if (this.checkSub() && dVal <= this.value_22 + 1.5 && this.count_76 != this.count_70 && this.checkNext()) {
                                    this.count_97 = this.count_70;
                                 }
                              }
                           } else if (!this.matches(0, this.getIntSub())) {
                              this.textNext = "reaction";
                           } else {
                              this.textNext = "theirShield";
                              if (obj instanceof PlayerEntity player6 && this.matches(player6) && !this.matches(player2, player6)) {
                                 if (this.count_125 <= 0 && this.matches(1, 3)) {
                                    this.apply(player2, player6);
                                 }
                              } else if (this.checkSub()) {
                                 this.textNext = "cps";
                                 if (this.checkNext()) {
                                    this.applyAlt(player2, (Entity)obj, this.matches(player2, fVal));
                                 }
                              } else {
                                 this.textNext = "charge";
                                 if (!this.matches(fVal)) {
                                    if (!this.checkSub()
                                       && obj == living2
                                       && living2.hurtTime == 0
                                       && player2.isOnGround()
                                       && living2.isOnGround()
                                       && NetComponent11.matches(fVal, this.computeDouble(player2, living2), this.matchesSub(player2), this.count_70 - this.count_47)
                                       )
                                     {
                                       this.count_47 = this.count_70;
                                       this.ref_70.apply("stuns", 1);
                                       this.applyAlt(player2, (Entity)obj, false);
                                    }
                                 } else if (this.flag_17) {
                                    this.flag_17 = false;
                                    this.textNext = "clickTick";
                                 } else {
                                    this.textNext = "iframes";
                                    if (!(
                                       obj instanceof LivingEntity living5
                                          && living5.hurtTime
                                             > Math.max(
                                                0, this.getIntNext() - (this.checkSub() ? 0 : NetComponent11.computeInt(this.computeInt((Entity)obj)))
                                             )
                                    )) {
                                       this.textNext = "critWait";
                                       if (this.count_71 <= this.count_76) {
                                          this.count_71 = this.count_70;
                                       }

                                       boolean flag11 = flag8 && this.count_70 - this.count_168 <= 12;
                                       if (!this.checkSub() && obj == living2) {
                                          boolean flag12 = flag8 && dVal3 > 0.0 && this.count_70 - this.count_50 <= 6;
                                          if (flag12 || NetComponent11.matchesAlt(this.count_70 - this.count_168, player2.hurtTime, this.count_23 == 0)) {
                                             if (!flag12) {
                                                this.ref_70.apply("reverseDeflects", 1);
                                             }

                                             this.count_50 = -100;
                                             this.applyAlt(player2, (Entity)obj, false);
                                             return;
                                          }
                                       }

                                       if (this.flagAlt && flag8) {
                                          if (player2.fallDistance <= 0.0) {
                                             this.textNext = "opener";
                                          } else {
                                             this.flagAlt = false;
                                             this.applyAlt(player2, (Entity)obj, false);
                                          }
                                       } else if (obj == living2 && this.matchesAlt(living2) && player2.isOnGround()) {
                                          this.applyAlt(player2, (Entity)obj, false);
                                       } else {
                                          if (!this.checkSub() && !this.check_30()) {
                                             if (this.count_84 < 4 && this.matchesAlt(player2, living2, dVal, fVal)) {
                                                this.count_84++;
                                                this.textNext = "hitSelect";
                                                this.update_11();
                                                return;
                                             }

                                             if (this.count_84 > 0 && player2.hurtTime >= 9) {
                                                this.applyAlt(player2, (Entity)obj, false);
                                                return;
                                             }
                                          }

                                          if (!this.checkSub()
                                             && this.count_46 < 2
                                             && player2.isOnGround()
                                             && obj == living2
                                             && !living2.isOnGround()
                                             && living2.getY() < living2.lastY - 0.05
                                             && !this.matchesSub(player2)
                                             && !this.check_30()) {
                                             this.count_46++;
                                             this.textNext = "upKb";
                                          } else if (!this.checkSub()
                                             && !this.flag_30
                                             && NetComponent11.matches(flag8, player2.fallDistance, dVal3, player2.isSprinting(), this.count_70 - this.count_71)
                                             && !this.check_30()) {
                                             this.update_13();
                                          } else if (!this.checkSub()
                                             && !flag11
                                             && NetComponent11.matchesNext(
                                                this.count_70 - this.count_71 - (this.matchesExt(player2, living2) ? 3 : 0), this.count_70 - this.count_78
                                             )) {
                                             this.applyAlt(player2, (Entity)obj, this.matches(player2, fVal));
                                          } else if (this.check_30()) {
                                             this.applyAlt(player2, (Entity)obj, this.matches(player2, fVal));
                                          } else if (this.matchesAlt(player2, living2, dVal, fVal) && this.count_84 < 2) {
                                             this.count_84++;
                                             this.textNext = "hitSelect";
                                             this.update_11();
                                          } else {
                                             boolean flag13 = this.count_84 > 0 && (player2.hurtTime == 9 || player2.hurtTime == 10);
                                             boolean flag14 = !this.checkSub();
                                             boolean flag15 = player2.fallDistance > 0.0;
                                             boolean flag16 = flag14
                                                && flag8
                                                && !this.flag_30
                                                && NetComponent15.matches(dVal3, flag15, true, dVal <= this.value_22 - 0.1);
                                             if (flag14 && !this.flag_30 && !flag15 && this.count_70 - this.count_168 <= 9) {
                                                if (dVal3 <= 0.3) {
                                                   this.update_13();
                                                }
                                             } else if (flag14
                                                && flag8
                                                && !this.flag_30
                                                && NetComponent15.matches(dVal3, flag15, this.count_70 - this.count_78, dVal <= this.value_22 - 0.1)) {
                                                this.update_13();
                                             } else if (this.ref_68 != SwordBotModule.Mode.REFSub && (!flag8 || !flag15) && !flag16) {
                                                if (!this.checkSub()
                                                   && player2.isOnGround()
                                                   && (MC.options.forwardKey.isPressed() || flag13)
                                                   && !player2.isSprinting()
                                                   && !this.check()) {
                                                   this.applyAux(player2);
                                                }

                                                this.applyAlt(player2, (Entity)obj, false);
                                             } else if (!this.flag_30 && NetComponent15.matches(dVal3, flag15, flag14, dVal <= this.value_22 - 0.1)) {
                                                if (flag14) {
                                                   this.update_13();
                                                }
                                             } else if (flag15 && fVal < 0.92F) {
                                                this.textNext = "critWait";
                                                if (flag14 && (0.92F - fVal) * player2.getAttackCooldownProgressPerTick() <= 2.0F) {
                                                   this.update_13();
                                                }
                                             } else {
                                                boolean flag17 = player2.fallDistance > 0.0
                                                   && !player2.isOnGround()
                                                   && !player2.isClimbing()
                                                   && !player2.isTouchingWater()
                                                   && player2.getStatusEffect(StatusEffects.BLINDNESS) == null
                                                   && !player2.hasVehicle()
                                                   && fVal >= 0.92F;
                                                boolean flag18 = flag17 && !this.checkSub() && dVal <= 2.75 && dVal3 < 0.0;
                                                if (flag17 && flag14 && player2.isSprinting() && !this.flag_30) {
                                                   this.update_13();
                                                   double dVal7 = MC.world != null ? NetComponent7.computeDouble(MC.world, player2.getEntityPos(), 2) : 0.0;
                                                   if (NetComponent15.matches(dVal7, dVal3)) {
                                                      return;
                                                   }
                                                }

                                                if (!this.checkSub()
                                                   && !this.flag_30
                                                   && flag15
                                                   && player2.fallDistance < this.amount_25
                                                   && (
                                                      !this.ref_57.getBoolean()
                                                         || !NetComponent14.matches(
                                                            this.count_120 > this.count_78 && this.count_70 - this.count_120 < 14, living2.hurtTime
                                                         )
                                                   )) {
                                                   double dVal8 = MC.world != null ? NetComponent7.computeDouble(MC.world, player2.getEntityPos(), 2) : 0.0;
                                                   if (NetComponent15.matches(dVal8, dVal3)) {
                                                      this.textNext = "critDepth";
                                                      return;
                                                   }
                                                }

                                                boolean flag19 = this.matches(player2, fVal);
                                                this.applyAlt(player2, (Entity)obj, flag19);
                                                if (flag19 && flag18) {
                                                   this.count_85 = this.count_70 + 1;
                                                }

                                                if (this.ref_68 == SwordBotModule.Mode.REFSub || this.ref_68 == SwordBotModule.Mode.REFNext) {
                                                   this.apply(SwordBotModule.Mode.REFAlt);
                                                }
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               } else {
                  this.update_26();
                  this.update_25();
                  if (this.ref_68 != SwordBotModule.Mode.REF) {
                     this.updateMain();
                     this.ref_68 = SwordBotModule.Mode.REF;
                  }
               }
            }
         }
      }
   }

   public void apply(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity, double d, double e, boolean bl, float f, boolean bl2) {
      this.count_69++;
      if (this.ref_68 == SwordBotModule.Mode.REFMain) {
         if (this.count_69 > this.count_117 || bl || !this.checkSub() && d > this.value_22 - 0.15) {
            this.flag_19 = false;
            this.apply(SwordBotModule.Mode.REFAlt);
         }
      } else {
         if (!bl) {
            if (this.ref_68 == SwordBotModule.Mode.REFSub || this.ref_68 == SwordBotModule.Mode.REFNext) {
               this.flagAlt = false;
               this.apply(SwordBotModule.Mode.REFAlt);
            }
         } else {
            boolean flag2 = clientPlayerEntity.fallDistance > 0.0 || e <= 0.16;
            boolean flag3 = d <= this.value_22 + 0.65 && f >= 0.72F;
            if (!this.flagAlt
               && flag2
               && flag3
               && (this.ref_68 == SwordBotModule.Mode.REFNext || bl2 || this.count_119 >= 1 || clientPlayerEntity.fallDistance > 0.0)) {
               if (this.ref_68 != SwordBotModule.Mode.REFSub) {
                  this.apply(SwordBotModule.Mode.REFSub);
               }

               return;
            }

            if (this.ref_68 == SwordBotModule.Mode.REFNext) {
               return;
            }
         }

         if (this.ref_27.getBoolean()
            && clientPlayerEntity.isOnGround()
            && !this.checkSub()
            && this.flag_20
            && this.count_70 - this.count_86 <= 3
            && livingEntity.isAlive()
            && d <= this.value_22 + 0.35
            && livingEntity.hurtTime <= 9
            && this.computeFloat(clientPlayerEntity, f, 12) >= 0.78F
            && NetComponent11.matchesAlt(this.count_35, this.count_36)
            && NetComponent11.matches(this.count_23, this.matchesSub(clientPlayerEntity))
            && this.matches(clientPlayerEntity, 2.5)) {
            this.flag_20 = false;
            this.count_34++;
            this.count_32 = this.count_70;
            this.count_33 = this.count_56;
            this.flagCore = true;
            this.update_17();
            this.apply(SwordBotModule.Mode.REFSub);
         } else {
            if (this.ref_27.getBoolean()
               && clientPlayerEntity.isOnGround()
               && this.count_83 <= 0
               && this.matchesAlt(clientPlayerEntity, f)
               && !this.checkSub()
               && livingEntity.hurtTime == 0
               && clientPlayerEntity.hurtTime == 0
               && d > 3.05
               && d <= this.value_22 + 1.7
               && this.matchesAlt(3)
               && (this.count_89 == this.count_87 || d > 3.3 || this.count_70 - this.count_87 >= 2)
               && this.matches(clientPlayerEntity, 3.0)) {
               float[] fValArr = this.compute(clientPlayerEntity, livingEntity);
               if (Math.abs(this.computeFloatAlt(fValArr[0] - clientPlayerEntity.getYaw())) <= 35.0F) {
                  this.count_90 = 0;
                  this.update_17();
                  this.count_83 = 24;
                  this.countAux = this.count_70;
                  this.apply(SwordBotModule.Mode.REFNext);
                  return;
               }
            }

            if (!this.checkSub() && this.ref_27.getBoolean() && clientPlayerEntity.isOnGround() && this.count_83 <= 0 && this.matches(clientPlayerEntity, 3.5)) {
               double dVal = (1.0F - f) * clientPlayerEntity.getAttackCooldownProgressPerTick();
               boolean flag4 = NetComponent11.matches(this.count_70 - this.count_51, dVal, d, this.value_22);
               boolean flag5 = !flag4
                  && livingEntity.isOnGround()
                  && !this.flag_11
                  && NetComponent11.matches(this.check_19(), this.count_120 > this.count_78 ? this.count_70 - this.count_120 : 1000, dVal, d, this.value_22);
               if (flag4 || flag5) {
                  this.ref_70.apply(flag4 ? "uppercuts" : "hops", 1);
                  this.update_17();
                  this.count_83 = 24;
                  this.countAux = this.count_70;
                  this.count_51 = -100;
                  if (flag4) {
                     this.count_50 = this.count_70;
                  } else {
                     this.flagAlt = true;
                  }

                  this.apply(SwordBotModule.Mode.REFNext);
                  return;
               }
            }

            if (this.ref_50.getBoolean()
               && !this.checkSub()
               && this.ref_27.getBoolean()
               && clientPlayerEntity.isOnGround()
               && this.count_83 <= 0
               && f >= 0.92F
               && !this.matchesSub(clientPlayerEntity)) {
               double dVal2 = this.computeDoubleNext(clientPlayerEntity, livingEntity);
               boolean flag6 = livingEntity.isOnGround()
                  && clientPlayerEntity.isSprinting()
                  && NetComponent11.matches(this.computeDouble(clientPlayerEntity, livingEntity), d - this.value_22, dVal2);
               if (dVal2 > 0.03
                  && (
                     flag6
                        || !this.ref_56.getBoolean()
                           && NetComponent11.matchesAlt(
                              (d - this.value_22) / dVal2,
                              dVal2,
                              this.computeInt(clientPlayerEntity) >= 100 ? 1000 : this.count_70 - Math.max(this.count_120, this.count_78)
                           )
                  )
                  && Math.abs(this.computeFloatAlt(this.compute(clientPlayerEntity, livingEntity)[0] - clientPlayerEntity.getYaw())) <= 30.0F
                  && this.matches(clientPlayerEntity, 3.5)) {
                  if (flag6) {
                     this.ref_70.apply("faderJumps", 1);
                  }

                  this.update_17();
                  this.count_83 = 24;
                  this.countAux = this.count_70;
                  this.flagAlt = true;
                  this.apply(SwordBotModule.Mode.REFNext);
                  return;
               }
            }

            if (this.ref_28.getBoolean()
               && this.ref_27.getBoolean()
               && clientPlayerEntity.isOnGround()
               && this.count_83 <= 0
               && this.matchesAlt(clientPlayerEntity, f)
               && (
                  this.checkSub()
                     || NetComponent11.matches(
                        (1.0F - f) * clientPlayerEntity.getAttackCooldownProgressPerTick(),
                        this.matchesSub(clientPlayerEntity),
                        this.computeDouble(clientPlayerEntity, livingEntity)
                     )
               )
               && d >= 2.8
               && d <= 4.7
               && this.computeDouble(clientPlayerEntity, livingEntity) <= 0.15
               && (
                  this.checkSub()
                     || d >= 3.2
                        && (
                           !this.ref_56.getBoolean() && this.computeDouble(clientPlayerEntity, livingEntity) < -0.02 || this.matchesNext(clientPlayerEntity, f)
                        )
                        && this.matchesAlt(clientPlayerEntity)
               )) {
               float[] fValArr2 = this.compute(clientPlayerEntity, livingEntity);
               if (Math.abs(this.computeFloatAlt(fValArr2[0] - clientPlayerEntity.getYaw())) <= 30.0F && this.matches(clientPlayerEntity, 3.5)) {
                  Vec3d vec = livingEntity.getEntityPos().subtract(clientPlayerEntity.getEntityPos()).normalize();
                  double dVal3 = clientPlayerEntity.getVelocity().subtract(computeVec3d(livingEntity)).dotProduct(vec);
                  if (dVal3 > -0.05) {
                     MC.options.jumpKey.setPressed(true);
                     this.flag_34 = true;
                     this.count_83 = 24;
                     this.countAux = this.count_70;
                     this.apply(SwordBotModule.Mode.REFNext);
                     return;
                  }
               }
            }

            if (!this.checkSub()) {
               this.value_33 = d;
               this.textMain = !clientPlayerEntity.isOnGround()
                  ? "air"
                  : (
                     this.check_30()
                        ? "reset"
                        : (
                           !this.matchesAlt(clientPlayerEntity, livingEntity)
                              ? "unsafe"
                              : (
                                 !this.checkSub() && !this.matchesNext(clientPlayerEntity, f)
                                    ? "punish"
                                    : (d < 2.5 ? "close" : (d > this.value_22 - 0.1 ? "far" : (!this.matchesAlt(clientPlayerEntity, f) ? "early" : "timing")))
                              )
                        )
                  );
            }

            if (this.ref_27.getBoolean()
               && clientPlayerEntity.isOnGround()
               && !this.checkSub()
               && NetComponent11.matches((double)((1.0F - f) * clientPlayerEntity.getAttackCooldownProgressPerTick()))
               && !this.check_30()
               && !this.matchesAlt(livingEntity)
               && this.matchesAlt(clientPlayerEntity, livingEntity)
               && this.matchesAlt(clientPlayerEntity, f)
               && (
                  this.checkSub()
                     || this.matchesExt(clientPlayerEntity, livingEntity)
                     || this.ref_52.getBoolean() && NetComponent11.matches(this.matches(livingEntity, clientPlayerEntity, 1.5), livingEntity.hurtTime)
                     || this.matchesAlt(clientPlayerEntity)
                        && (
                           this.matchesNext(clientPlayerEntity, f)
                              || this.matchesSub(clientPlayerEntity, livingEntity)
                              || this.check_25()
                              || this.ref_52.getBoolean() && NetComponent11.matches(this.matches(livingEntity, clientPlayerEntity, 1.5), livingEntity.hurtTime)
                        )
               )
               && (
                  this.checkSub()
                     || clientPlayerEntity.getHealth() - computeFloat(livingEntity) < 6.0F
                     || !livingEntity.isOnGround()
                     || this.matchesExt(clientPlayerEntity, livingEntity)
               )
               && (this.checkSub() || NetComponent11.matchesNext(this.count_70 - this.countAux, Math.max(this.count_120, this.count_78) > this.countAux))
               && d >= (this.checkSub() ? 2.6 : 2.5)
               && (!this.checkSub() || this.computeDouble(clientPlayerEntity, livingEntity) < 0.0)
               && d <= this.value_22 - 0.1) {
               MC.options.jumpKey.setPressed(true);
               this.flag_34 = true;
               this.count_168 = this.count_70;
               if (!this.checkSub() && !this.matchesNext(clientPlayerEntity, f)) {
                  this.count_122 = this.count_70;
               }

               this.apply(SwordBotModule.Mode.REFSub);
            } else {
               if (this.ref_68 != SwordBotModule.Mode.REFAlt) {
                  this.apply(SwordBotModule.Mode.REFAlt);
               }
            }
         }
      }
   }

   public boolean matchesAlt(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity) {
      if (this.checkSub()) {
         return true;
      }

      float fVal = computeFloat(livingEntity);
      return Float.isNaN(fVal) || fVal > 4.0F || clientPlayerEntity.hurtTime != 0;
   }

   public boolean matchesAlt(ClientPlayerEntity clientPlayerEntity, float f) {
      return this.checkSub() ? true : (1.0F - f) * clientPlayerEntity.getAttackCooldownProgressPerTick() <= 8.0F;
   }

   public void apply(SwordBotModule.Mode arg) {
      if (this.ref_68 != arg) {
         this.ref_68 = arg;
         this.count_69 = 0;
      }
   }

   public void apply(ClientPlayerEntity clientPlayerEntity) {
      double dVal = clientPlayerEntity.getX() - this.valueSub;
      double dVal2 = clientPlayerEntity.getZ() - this.valueExtra;
      this.valueSub = clientPlayerEntity.getX();
      this.valueExtra = clientPlayerEntity.getZ();
      if (!Double.isNaN(dVal) && this.ref_27.getBoolean()) {
         boolean flag2 = MC.options.forwardKey.isPressed() || MC.options.sprintKey.isPressed();
         if (!flag2 || !clientPlayerEntity.isOnGround() || !clientPlayerEntity.horizontalCollision || !(Math.hypot(dVal, dVal2) < 0.02)) {
            this.count_77 = 0;
         } else if (++this.count_77 >= 3) {
            MC.options.jumpKey.setPressed(true);
            this.flag_34 = true;
            this.count_77 = 0;
         }
      }
   }

   public void applySub(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity, double d, boolean bl) {
      if (!bl && !this.flag_38 && this.ref_68 != SwordBotModule.Mode.REFMain && !this.check() && !this.checkExt() && !this.check_16()) {
         double dVal = Math.hypot(clientPlayerEntity.getVelocity().x, clientPlayerEntity.getVelocity().z);
         if (!(dVal > 0.04)) {
            boolean flag2 = MC.options.forwardKey.isPressed()
               || MC.options.backKey.isPressed()
               || MC.options.leftKey.isPressed()
               || MC.options.rightKey.isPressed();
            if (flag2) {
               if (clientPlayerEntity.horizontalCollision) {
                  this.count_115 = -this.count_115;
                  this.count_116 = this.count_70;
                  if (clientPlayerEntity.isOnGround()) {
                     this.update_17();
                  }
               }

               this.flag_38 = true;
            } else {
               if (!(d > this.value_22 + 0.1) && this.ref_30.getBoolean()) {
                  if (this.ref_36.getBoolean() && this.matches(clientPlayerEntity, this.count_115)) {
                     this.count_115 = -this.count_115;
                  }

                  MC.options.leftKey.setPressed(this.count_115 < 0);
                  MC.options.rightKey.setPressed(this.count_115 > 0);
                  MC.options.forwardKey.setPressed(d > 2.95);
                  MC.options.sprintKey.setPressed(MC.options.forwardKey.isPressed());
                  MC.options.backKey.setPressed(false);
               } else {
                  MC.options.forwardKey.setPressed(true);
                  MC.options.sprintKey.setPressed(d > this.value_22 + 0.1);
                  MC.options.backKey.setPressed(false);
               }

               this.flag_38 = true;
            }
         }
      }
   }

   public void applyMain(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity, double d, boolean bl) {
      if (this.check()) {
         MC.options.forwardKey.setPressed(false);
         MC.options.backKey.setPressed(true);
         MC.options.sprintKey.setPressed(false);
         this.updateCore();
      } else {
         switch (this.ref_68) {
            case REF:
               this.updateMain();
               break;
            case REFAlt:
            case REFNext:
            case REFExtra:
               if (!this.checkSub() && NetComponent11.matches(d, bl)) {
                  MC.options.forwardKey.setPressed(false);
                  MC.options.sprintKey.setPressed(false);
                  MC.options.backKey.setPressed(true);
                  this.applyNext(clientPlayerEntity, livingEntity, d, bl);
               } else if (this.matchesEx(clientPlayerEntity, livingEntity)) {
                  this.count_62 = this.count_70;
                  MC.options.forwardKey.setPressed(false);
                  MC.options.sprintKey.setPressed(false);
                  MC.options.backKey.setPressed(true);
                  this.applyNext(clientPlayerEntity, livingEntity, d, bl);
                  this.flag_38 = true;
               } else if (this.check_30()) {
                  int num = NetComponent8.computeInt(this.computeFloatAlt(clientPlayerEntity) >= 0.92F, d, this.value_22);
                  MC.options.forwardKey.setPressed(num > 0);
                  MC.options.backKey.setPressed(false);
                  MC.options.sprintKey.setPressed(num > 0);
                  this.applyNext(clientPlayerEntity, livingEntity, d, bl);
                  this.flag_38 = true;
               } else {
                  if (!this.checkSub()
                     && this.ref_68 == SwordBotModule.Mode.REFAlt
                     && clientPlayerEntity.isOnGround()
                     && this.count_90 == 0
                     && this.count_70 >= this.countCore
                     && (this.ref_54.getBoolean() || this.ref_56.getBoolean())) {
                     double dVal = this.computeDouble(clientPlayerEntity, livingEntity);
                     double dVal2 = this.computeDoubleNext(clientPlayerEntity, livingEntity) - dVal;
                     boolean flag2 = clientPlayerEntity.getHealth() <= 12.0F && clientPlayerEntity.getHealth() < computeFloat(livingEntity);
                     boolean flag3 = this.matchesSub(clientPlayerEntity);
                     double dVal3 = Math.abs(this.computeFloat(clientPlayerEntity, livingEntity));
                     int num2 = this.count_70 - Math.max(this.count_120, this.count_78);
                     int num3 = this.count_70 - this.countSub;
                     if (this.check_14()) {
                        num3 *= 2;
                     }

                     int num4 = NetComponent11.computeInt(d, dVal, dVal2, flag3, dVal3, num2, num3, flag2);
                     if (num4 == 1 && (!this.ref_54.getBoolean() || this.matchesMain(clientPlayerEntity, livingEntity) || !this.matches(num4))) {
                        num4 = NetComponent11.computeInt(d, 0.0, 0.0, flag3, dVal3, num2, num3, flag2);
                     }

                     if (num4 != 1 && (!this.ref_56.getBoolean() || !this.ref_30.getBoolean() && num4 == 3 || !this.matches(num4))) {
                        num4 = 0;
                     }

                     if (num4 != 0) {
                        this.countExtra = num4;
                        this.flagNext = true;
                        this.countSub = this.count_70;
                        this.countArray[num4]++;
                        this.ref_70.apply("feint" + num4, 1);
                        if (num4 == 3) {
                           this.countCore = this.count_70 + 3;
                        } else {
                           this.count_90 = 2;
                        }
                     }
                  }

                  if (this.count_70 - this.countSub <= 6 && this.matchesAlt(1)) {
                     this.count_89 = this.count_87;
                  }

                  if (this.count_90 > 0 && d < this.value_22) {
                     this.count_90 = 0;
                  }

                  if (this.count_90 > 0) {
                     this.count_90--;
                     MC.options.forwardKey.setPressed(false);
                     MC.options.sprintKey.setPressed(false);
                     MC.options.backKey.setPressed(this.countExtra == 1);
                     this.applyNext(clientPlayerEntity, livingEntity, d, bl);
                     this.flag_38 = true;
                  } else {
                     boolean flag4 = !this.checkSub()
                           && NetComponent11.matches(
                              clientPlayerEntity.isOnGround(),
                              (1.0 - this.computeFloatAlt(clientPlayerEntity)) * Math.max(1.0, clientPlayerEntity.getAttackCooldownProgressPerTick()),
                              livingEntity.hurtTime,
                              this.getIntNext()
                           )
                        || this.count_70 - this.count_73 <= 1;
                     if (d < (this.checkSub() ? 1.8 : 1.6) && clientPlayerEntity.isOnGround() && !flag4) {
                        MC.options.forwardKey.setPressed(false);
                        MC.options.sprintKey.setPressed(false);
                        MC.options.backKey.setPressed(false);
                        this.applyNext(clientPlayerEntity, livingEntity, d, bl);
                     } else {
                        float fVal = this.computeFloatAlt(clientPlayerEntity);
                        double dVal4 = Math.max(1.0, clientPlayerEntity.getAttackCooldownProgressPerTick());
                        double dVal5 = (1.0 - fVal) * dVal4;
                        double dVal6 = this.computeDoubleNext(clientPlayerEntity, livingEntity);
                        double dVal7 = Double.isNaN(this.value) ? 0.0 : dVal6 - this.value;
                        double dVal8 = this.ref_57.getBoolean() && !this.checkSub()
                           ? NetComponent5.computeDoubleNext(d, this.value_22, dVal6, dVal7)
                           : (d <= this.value_22 ? 0.0 : (dVal6 > 0.03 ? (d - this.value_22) / dVal6 : 999.0));
                        if (dVal8 > 900.0) {
                           dVal8 = 999.0;
                        }

                        boolean flag5 = this.ref_68 == SwordBotModule.Mode.REFNext
                           || dVal6 < -0.05
                           || NetComponent11.matches(d, this.value_22, dVal5, dVal8)
                           || this.checkSub() && livingEntity.hurtTime >= 3 && d > 2.35
                           || !this.checkSub()
                              && this.count_120 > this.count_78
                              && (
                                 NetComponent11.matchesNext(this.count_70 - this.count_120, d)
                                    || NetComponent11.matches(this.computeInt(livingEntity), dVal5, d)
                              );
                        boolean flag6 = this.count_120 > this.count_78 && this.count_70 - this.count_120 < 12;
                        double dVal9 = flag6 ? 2.1 : 2.35;
                        if (this.ref_57.getBoolean() && !this.checkSub() && !flag6) {
                           dVal9 = NetComponent14.computeDouble(dVal9, this.ref_65, this.ref_64.getDoubleEx());
                        }

                        boolean flag7 = this.ref_68 == SwordBotModule.Mode.REFAlt && clientPlayerEntity.isOnGround() && d < dVal9;
                        if (flag7) {
                           flag5 = flag4;
                        }

                        if (this.ref_57.getBoolean()
                           && !this.checkSub()
                           && this.ref_65 == NetComponent14.Mode2.REFNext
                           && !flag6
                           && !flag4
                           && clientPlayerEntity.isOnGround()
                           && d < this.value_22 + 0.55
                           && fVal < 0.92F) {
                           flag5 = false;
                        }

                        if (this.count_85 >= 0 && this.count_70 >= this.count_85) {
                           this.count_85 = -1;
                           if (this.ref_27.getBoolean() && !this.check() && d > 2.15) {
                              flag5 = true;
                           }
                        }

                        boolean flag8 = !this.checkSub()
                           && !flag4
                           && clientPlayerEntity.isOnGround()
                           && !this.matchesMain(clientPlayerEntity, livingEntity)
                           && this.matches(0)
                           && !this.matches(livingEntity)
                           && !this.check_19()
                           && (!this.ref_52.getBoolean() || !this.matches(livingEntity, clientPlayerEntity, 1.5))
                           && NetComponent11.matches(
                              this.count_120 > this.count_78 ? this.count_70 - this.count_120 : 1000,
                              d,
                              dVal5,
                              this.computeDouble(clientPlayerEntity, livingEntity),
                              this.count_87 < 0 || this.count_70 - this.count_87 >= clientPlayerEntity.getAttackCooldownProgressPerTick() - 4.0F
                           );
                        if (flag8 && this.count_52 != this.count_120) {
                           this.count_52 = this.count_120;
                           this.flagMain = true;
                           this.count_53 = this.count_55;
                           this.count_54 = this.count_56;
                           this.countArray[0]++;
                           this.ref_70.apply("sTaps", 1);
                        }

                        if (flag8) {
                           flag5 = false;
                        }

                        if (!this.checkSub()
                           && this.count_70 >= this.count_38
                           && NetComponent11.matchesMain(
                              this.count_70 - Math.max(this.count_120, this.count_78), this.computeDouble(clientPlayerEntity, livingEntity), d
                           )) {
                           this.count_37 = this.count_70 + 60;
                           this.count_38 = this.count_70 + 200;
                           this.ref_70.apply("standoffs", 1);
                        }

                        float fVal2 = computeFloat(livingEntity);
                        if (!this.checkSub() && NetComponent11.matches(fVal2 - this.amount, clientPlayerEntity.getHealth(), fVal2)) {
                           this.count_37 = this.count_70 + 60;
                           this.ref_70.apply("potBackOffs", 1);
                        }

                        if (!this.checkSub() && NetComponent11.matches(clientPlayerEntity.getHealth(), fVal2)) {
                           if (this.count_70 >= this.count_37) {
                              this.ref_70.apply("lowHolds", 1);
                           }

                           this.count_37 = this.count_70 + 20;
                        }

                        float fVal3 = clientPlayerEntity.getHealth() + clientPlayerEntity.getAbsorptionAmount();
                        if (!this.checkSub()
                           && this.count_70 - this.count_78 <= 1
                           && NetComponent11.matchesNext(
                              fVal3, fVal2, livingEntity instanceof PlayerEntity player2 ? GuiComponent20.computeFloat(clientPlayerEntity, player2) : 4.0F
                           )) {
                           if (this.count_70 >= this.count_11) {
                              this.ref_70.apply("lowResets", 1);
                           }

                           this.count_11 = this.count_70 + 30;
                           this.count_37 = this.count_70 + 70;
                           this.count_161 = this.count_70;
                        }

                        this.amount = fVal2;
                        if (!this.checkSub()
                           && this.count_70 >= this.count_11 + 100
                           && NetComponent11.matches(
                              fVal2,
                              clientPlayerEntity.getHealth(),
                              livingEntity.getMainHandStack().isOf(Items.SPLASH_POTION) || livingEntity.getMainHandStack().isOf(Items.POTION),
                              d
                           )) {
                           this.count_11 = this.count_70 + 25;
                           this.count_37 = this.count_70 + 60;
                           this.ref_70.apply("potBaits", 1);
                        }

                        if (!this.checkSub() && this.count_70 >= this.count_12 + 40) {
                           for (LivingEntity living : GuiComponent9.getList()) {
                              if (living != livingEntity && living instanceof PlayerEntity && this.matches(clientPlayerEntity, (Entity)living)) {
                                 float fVal4 = this.computeFloatAlt(this.computeFloat(clientPlayerEntity, (Entity)living) - clientPlayerEntity.getYaw());
                                 if (NetComponent11.matches(
                                    Math.abs(fVal4),
                                    Math.abs(this.computeFloat(clientPlayerEntity, living)),
                                    this.computeDouble(clientPlayerEntity, (Entity)living)
                                 )) {
                                    this.count_12 = this.count_70 + 15;
                                    this.flag_10 = fVal4 > 0.0F;
                                    if (clientPlayerEntity.isOnGround()) {
                                       this.update_17();
                                    }

                                    this.ref_70.apply("backstabRuns", 1);
                                    break;
                                 }
                              }
                           }
                        }

                        if (this.count_70 < this.count_11) {
                           flag5 = false;
                        }

                        if ((this.count_70 < this.count_37 || livingEntity.isInSwimmingPose())
                           && this.computeDouble(clientPlayerEntity, livingEntity) <= 0.05
                           && d > 3.4) {
                           flag5 = false;
                        }

                        if (this.ref_52.getBoolean() && this.matches(livingEntity, clientPlayerEntity, 1.5)) {
                           flag8 = false;
                           if (d > 2.5) {
                              flag5 = true;
                           }
                        }

                        boolean flag9 = !this.checkSub()
                           && NetComponent11.matches(
                              this.matches(clientPlayerEntity), this.count_120 > this.count_78 ? this.count_70 - this.count_120 : 1000, d
                           );
                        if (flag9) {
                           flag5 = false;
                           if (this.count_20 != this.count_120 && clientPlayerEntity.isOnGround()) {
                              this.count_20 = this.count_120;
                              this.update_17();
                              this.ref_70.apply("flyouts", 1);
                           }
                        }

                        MC.options.forwardKey.setPressed(flag5);
                        MC.options.backKey.setPressed(flag8 || flag9 || this.count_70 < this.count_11);
                        boolean flag10 = !this.checkSub() && clientPlayerEntity.isTouchingWater() && this.blockPosAlt != null && !this.flag_43;
                        if (flag10 != this.flag_9) {
                           this.flag_9 = flag10;
                           MC.options.sneakKey.setPressed(flag10);
                           if (flag10) {
                              this.ref_70.apply("dolphins", 1);
                           }
                        }

                        if (flag10) {
                           MC.options.forwardKey.setPressed(true);
                        }

                        MC.options.sprintKey.setPressed(flag5);
                        this.applyNext(clientPlayerEntity, livingEntity, d, bl);
                        if (this.count_70 < this.count_12) {
                           MC.options.leftKey.setPressed(this.flag_10);
                           MC.options.rightKey.setPressed(!this.flag_10);
                        } else if (this.count_70 < this.countCore && (!this.ref_36.getBoolean() || !this.matches(clientPlayerEntity, -this.count_115))) {
                           MC.options.leftKey.setPressed(this.count_115 > 0);
                           MC.options.rightKey.setPressed(this.count_115 < 0);
                        } else if (flag4 && d <= this.value_22 + 1.5) {
                           this.updateCore();
                        }
                     }
                  }
               }
               break;
            case REFMain:
               MC.options.forwardKey.setPressed(false);
               MC.options.sprintKey.setPressed(false);
               MC.options.backKey.setPressed(this.flag_19);
               this.updateCore();
               break;
            case REFSub:
               boolean flag11 = this.checkSub();
               boolean flag12 = !livingEntity.isOnGround() || this.count_70 - this.count_78 <= 15;
               boolean flag13 = !flag11 && !clientPlayerEntity.isOnGround() && clientPlayerEntity.getVelocity().y <= 0.08 && d >= 2.35 && d <= 3.2 && flag12;
               boolean flag14 = this.check_30() && this.computeFloatAlt(clientPlayerEntity) < 0.92F;
               boolean flag15 = this.matchesEx(clientPlayerEntity, livingEntity) || !flag11 && NetComponent11.matches(d, !clientPlayerEntity.isOnGround());
               MC.options.forwardKey.setPressed((flag11 || d > 2.25) && !flag13 && !flag14 && !flag15);
               MC.options.backKey.setPressed(flag15);
               MC.options.sprintKey.setPressed(flag11);
               this.applyNext(clientPlayerEntity, livingEntity, d, true);
         }
      }
   }

   public boolean checkNext() {
      if (this.count_70 - this.count_65 >= 20) {
         this.count_65 = this.count_70;
         this.valueNext = NetComponent11.computeDouble(ThreadLocalRandom.current().nextDouble());
      }

      this.valueMain = this.valueMain + this.valueNext / 20.0;
      if (this.valueMain < 1.0) {
         return false;
      }

      this.valueMain--;
      return true;
   }

   public boolean matches(int i) {
      return NetComponent11.matchesAlt(this.countArrayAlt[i], this.countArrayNext[i]);
   }

   public void update_11() {
      if (!this.flag_12) {
         this.flag_12 = true;
         this.count_57 = this.count_70;
         this.count_58 = this.count_55;
         this.count_59 = this.count_56;
         this.ref_70.apply("hsHolds", 1);
      }
   }

   public void updateSub() {
      if (this.countAlt >= 0 && this.count_70 >= this.countAlt) {
         this.update_20();
      }

      if (MC.player != null) {
         this.applySub(MC.player);
      }

      if (this.flag_35) {
         this.getAlt().apply(this.count_70, this.countNext);
      } else {
         this.getAlt().update();
      }

      if (this.count_70 % 6000 == 0) {
         this.updateExtra();
      }

      if (this.flag_12 && this.count_70 - this.count_57 >= 30) {
         this.flag_12 = false;
         this.ref_70.apply("hsDealt", this.count_55 - this.count_58);
         this.ref_70.apply("hsTaken", this.count_56 - this.count_59);
      }

      if (this.flagAux && (this.count_56 > this.count_26 || this.count_55 > this.count_25 || this.count_70 - this.count_24 > 40)) {
         this.flagAux = false;
         if (this.count_56 > this.count_26) {
            this.count_29++;
            this.ref_70.apply("deflLost", 1);
         } else if (this.count_55 > this.count_25) {
            this.count_28++;
            this.count_51 = this.count_70;
            this.ref_70.apply("deflWon", 1);
         }
      }

      if (this.flagCore && (this.count_56 > this.count_33 || this.count_74 > this.count_32 || this.count_70 - this.count_32 > 20)) {
         this.flagCore = false;
         if (this.count_56 > this.count_33) {
            this.count_36++;
            this.ref_70.apply("dcLost", 1);
         } else if (this.count_74 > this.count_32) {
            this.count_35++;
            this.ref_70.apply("dcWon", 1);
         }
      }

      if (this.flagExtra && this.count_70 - this.count_39 >= 10) {
         this.flagExtra = false;
         if (this.count_56 > this.count_41) {
            this.count_44++;
            this.ref_70.apply("duckLost", 1);
         } else {
            this.count_43++;
            this.ref_70.apply("duckWon", 1);
         }
      }

      if (this.flagMain && (this.count_56 > this.count_54 || this.count_55 > this.count_53 || this.count_70 - this.count_52 > 40)) {
         this.flagMain = false;
         if (this.count_56 > this.count_54) {
            this.countArrayNext[0]++;
            this.ref_70.apply("sTapLost", 1);
         } else if (this.count_55 > this.count_53) {
            this.countArrayAlt[0]++;
            this.ref_70.apply("sTapWon", 1);
         }
      }

      if (this.flag_13 && this.count_70 > this.count_60) {
         boolean flag2 = MC.options.forwardKey.isPressed();
         if (!flag2) {
            this.count_61++;
         }

         if (flag2 && this.count_70 - this.count_60 >= 2 || this.count_70 - this.count_60 >= 12) {
            this.flag_13 = false;
            this.ref_70.apply("wTaps", 1);
            this.ref_70.apply("wUpTicks", this.count_61);
         }
      }

      if (this.flagNext && this.count_70 - this.countSub >= 10) {
         this.flagNext = false;
         if (this.count_78 > this.countSub) {
            this.countArrayNext[this.countExtra]++;
            this.ref_70.apply("feintLost", 1);
            this.ref_70.apply("feint" + this.countExtra + "Lost", 1);
         } else if (this.count_87 > this.countSub) {
            this.countArrayAlt[this.countExtra]++;
            this.ref_70.apply("feintWon", 1);
            this.ref_70.apply("feint" + this.countExtra + "Won", 1);
         }
      }

      if (this.count_70 - this.count_62 <= 1 && !this.flag_14 && this.count_70 - this.count_63 > 20) {
         this.flag_14 = true;
         this.count_63 = this.count_70;
         this.count_64 = this.count_56;
         this.ref_70.apply("escapes", 1);
      }

      if (this.flag_14 && this.count_70 - this.count_63 >= 20) {
         this.flag_14 = false;
         this.count_8++;
         if (this.count_56 > this.count_64) {
            this.count_10++;
         } else {
            this.count_9++;
         }

         this.ref_70.apply(this.count_56 > this.count_64 ? "escapeLost" : "escapeWon", 1);
         this.ref_70.apply("escapeTaken", this.count_56 - this.count_64);
      }
   }

   public boolean matchesEx(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity) {
      return this.ref_57.getBoolean() && this.ref_65 != NetComponent14.Mode2.REFNext
         ? false
         : this.ref_55.getBoolean()
            && !NetComponent11.matchesAlt(this.computeFloatAlt(clientPlayerEntity), clientPlayerEntity.getHealth(), computeFloat(livingEntity))
            && NetComponent11.matches(this.count_8, this.count_9, this.count_10)
            && this.check_30()
            && NetComponent11.matchesAlt(this.count_81 - this.count_70)
            && !this.matchesMain(clientPlayerEntity, livingEntity);
   }

   public boolean matchesAlt(LivingEntity livingEntity) {
      return this.ref_51.getBoolean() && !this.checkSub() && !livingEntity.isOnGround() && livingEntity.getY() - livingEntity.lastY > 0.05;
   }

   public boolean check_30() {
      return !this.checkSub() && this.count_70 < this.count_81 && !this.check_15();
   }

   public void applyNext(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity, double d, boolean bl) {
      if (this.count_70 - this.count_122 <= 12 && (bl || this.count_70 - this.count_122 <= 1) && !this.checkExt() && !this.check_16()) {
         if (this.ref_36.getBoolean() && this.matches(clientPlayerEntity, this.count_115)) {
            this.count_115 = -this.count_115;
         }

         MC.options.leftKey.setPressed(this.count_115 < 0);
         MC.options.rightKey.setPressed(this.count_115 > 0);
      } else if (this.check_30()) {
         this.updateCore();
      } else if (!this.checkSub() && this.count_120 > this.count_78 && this.count_70 - this.count_120 < 12) {
         if (this.ref_30.getBoolean() && !this.checkExt() && !this.check_16()) {
            if (NetComponent11.matches((double)Math.abs(this.computeFloat(clientPlayerEntity, livingEntity)), this.count_70 - this.count_116)) {
               this.count_115 = -this.count_115;
               this.count_116 = this.count_70;
            }

            if (this.ref_36.getBoolean() && this.matches(clientPlayerEntity, this.count_115)) {
               this.count_115 = -this.count_115;
            }

            MC.options.leftKey.setPressed(this.count_115 < 0);
            MC.options.rightKey.setPressed(this.count_115 > 0);
         } else {
            this.updateCore();
         }
      } else if (!this.ref_30.getBoolean()
         || this.checkExt()
         || this.check_16()
         || !(d > 4.2)
         || !(d < 25.0)
         || !this.matchesCore(clientPlayerEntity, livingEntity) && !livingEntity.getMainHandStack().isOf(Items.FISHING_ROD)) {
         boolean flag2 = this.count_70 - this.count_78 < 20;
         double dVal = this.checkSub() ? 8.0 : 6.0;
         if (this.ref_30.getBoolean() && !this.checkExt() && !this.check_16() && !(d > dVal) && !(d < 0.5)) {
            Vec3d vec = clientPlayerEntity.getEntityPos().subtract(livingEntity.getEntityPos());
            float fVal = (float)Math.toDegrees(Math.atan2(vec.z, vec.x)) - 90.0F;
            float fVal2 = this.computeFloatAlt(fVal - livingEntity.getYaw());
            if (this.count_70 - this.count_78 <= 1 && this.count_70 - this.count_116 > 4) {
               this.count_115 = -this.count_115;
               this.count_116 = this.count_70;
               this.count_118 = this.computeInt(8 + ThreadLocalRandom.current().nextInt(5));
            } else if (clientPlayerEntity.horizontalCollision && this.count_70 - this.count_116 > 5) {
               this.count_115 = -this.count_115;
               this.count_116 = this.count_70;
            } else if (this.count_70 - this.count_116 > this.count_118) {
               int num = this.ref_57.getBoolean() && !this.checkSub() ? NetComponent14.computeInt(this.ref_64.getDoubleExt()) : 0;
               this.count_115 = num != 0 ? num : (fVal2 >= 0.0F ? -1 : 1);
               this.count_116 = this.count_70;
               this.count_118 = this.computeInt(this.checkSub() ? 12 : 7 + ThreadLocalRandom.current().nextInt(4));
            }

            if (this.ref_30.getBoolean()
               && !this.check_15()
               && !this.check()
               && !bl
               && (this.ref_68 == SwordBotModule.Mode.REFAlt || this.ref_68 == SwordBotModule.Mode.REFNext)
               && d > this.value_22 + 0.15
               && d <= 4.6
               && this.count_70 - this.count_78 > 2) {
               double dVal2 = Math.toRadians(clientPlayerEntity.getYaw());
               double dVal3 = Math.cos(dVal2);
               double dVal4 = Math.sin(dVal2);
               double dVal5 = this.computeDouble(clientPlayerEntity.getX(), clientPlayerEntity.getZ(), livingEntity);
               double dVal6 = this.computeDouble(clientPlayerEntity.getX() + dVal3 * 0.35, clientPlayerEntity.getZ() + dVal4 * 0.35, livingEntity);
               double dVal7 = this.computeDouble(clientPlayerEntity.getX() - dVal3 * 0.35, clientPlayerEntity.getZ() - dVal4 * 0.35, livingEntity);
               int num2 = dVal6 <= dVal7 ? -1 : 1;
               double dVal8 = Math.min(dVal6, dVal7);
               if (dVal8 < dVal5 - 2.0 && num2 != this.count_115 && (!this.ref_36.getBoolean() || !this.matches(clientPlayerEntity, num2))) {
                  this.count_115 = num2;
                  this.count_116 = this.count_70;
               }
            }

            if (this.check_31()
               && this.count_68 != 0
               && this.count_68 != this.count_115
               && this.count_70 - this.count_78 > 4
               && this.count_70 - this.count_116 > 2) {
               this.count_115 = this.count_68;
               this.count_116 = this.count_70;
            }

            if (this.ref_36.getBoolean() && this.matches(clientPlayerEntity, this.count_115)) {
               this.count_115 = -this.count_115;
               this.count_116 = this.count_70;
               if (this.matches(clientPlayerEntity, this.count_115)) {
                  this.updateCore();
                  return;
               }
            }

            MC.options.leftKey.setPressed(this.count_115 < 0);
            MC.options.rightKey.setPressed(this.count_115 > 0);
         } else {
            this.updateCore();
         }
      } else {
         if (this.count_70 - this.count_116 > this.count_118) {
            this.count_115 = -this.count_115;
            this.count_116 = this.count_70;
            this.count_118 = this.computeInt(10 + ThreadLocalRandom.current().nextInt(11));
         }

         if (this.ref_36.getBoolean() && this.matches(clientPlayerEntity, this.count_115)) {
            this.count_115 = -this.count_115;
         }

         MC.options.leftKey.setPressed(this.count_115 < 0);
         MC.options.rightKey.setPressed(this.count_115 > 0);
      }
   }

   public boolean matches(Entity entity, Entity entity2, double d) {
      if (MC.world == null) {
         return false;
      }

      Vec3d vec = entity.getEntityPos().subtract(entity2.getEntityPos());
      vec = new Vec3d(vec.x, 0.0, vec.z);
      if (vec.lengthSquared() < 1.0E-4) {
         return false;
      }

      vec = vec.normalize();

      for (double dVal = 0.8; dVal <= d; dVal += 0.5) {
         for (double dVal2 : new double[]{0.5, 1.5}) {
            BlockPos blockPos2 = BlockPos.ofFloored(entity.getX() + vec.x * dVal, entity.getY() + dVal2, entity.getZ() + vec.z * dVal);
            if (!MC.world.getBlockState(blockPos2).getCollisionShape(MC.world, blockPos2).isEmpty()) {
               return true;
            }
         }
      }

      return false;
   }

   public void updateCore() {
      if (MC.options != null) {
         MC.options.leftKey.setPressed(this.checkExt());
         MC.options.rightKey.setPressed(this.check_16());
      }
   }

   public void apply(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity, double d, boolean bl) {
      if (livingEntity instanceof PlayerEntity player2
         && this.matches(player2)
         && !(d > this.value_22 + 0.5)
         && this.count_70 >= this.count_166
         && this.count_165 < 300) {
         this.count_166 = this.count_70 + 4;
         this.count_165++;
         boolean flag2 = MC.crosshairTarget instanceof EntityHitResult entityHitResult && entityHitResult.getEntity() == player2;
         DebugModule.apply(
            "SwordBotShield",
            player2.getNameForScoreboard()
               + " shielding reach="
               + String.format("%.2f", d)
               + " blocking="
               + player2.isBlocking()
               + " crosshair="
               + flag2
               + " facingAway="
               + this.matches(clientPlayerEntity, player2)
               + " cooldown="
               + this.count_125
               + " busy="
               + bl
               + " ourShield="
               + this.flag_44
               + " held="
               + clientPlayerEntity.getMainHandStack().getItem()
               + " axeSlot="
               + this.getIntAux()
               + " disabler="
               + this.ref_29.getBoolean()
               + " state="
               + this.ref_68
         );
      }
   }

   public double computeDoubleAlt(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity) {
      double dVal = clientPlayerEntity.getEntityInteractionRange();
      double dVal2 = IoComponent7.getDouble();
      if (dVal2 <= dVal) {
         return dVal;
      } else {
         return IoComponent7.check() && Math.abs(livingEntity.getY() - clientPlayerEntity.getY()) > 0.2 ? dVal : dVal2;
      }
   }

   public void applyNext(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity, double d, float f) {
      if (d > this.value_22) {
         this.count_170 = this.count_70;
      } else {
         int num = this.count_70 - Math.max(this.count_76, this.count_170);
         if (num > 0) {
            this.ref_70.apply(this.textNext);
         }

         if (num >= 8 && num % 8 == 0 && this.count_169 < 300) {
            this.count_169++;
            boolean flag2 = MC.crosshairTarget instanceof EntityHitResult entityHitResult && entityHitResult.getEntity() == livingEntity;
            DebugModule.apply(
               "SwordBotHold",
               "no swing "
                  + num
                  + "t at reach="
                  + String.format("%.2f", d)
                  + " gate="
                  + this.textNext
                  + " off="
                  + String.format(
                     "%.0f/%.0f",
                     this.computeFloatAlt(this.compute(clientPlayerEntity, livingEntity)[0] - clientPlayerEntity.getYaw()),
                     this.compute(clientPlayerEntity, livingEntity)[1] - clientPlayerEntity.getPitch()
                  )
                  + " crosshair="
                  + flag2
                  + " charge="
                  + String.format("%.2f", f)
                  + " theirHurt="
                  + livingEntity.hurtTime
                  + " state="
                  + this.ref_68
                  + " shieldUp="
                  + this.flag_44
                  + " ground="
                  + clientPlayerEntity.isOnGround()
                  + " fall="
                  + String.format("%.2f", clientPlayerEntity.fallDistance)
                  + " targetSpeed="
                  + String.format("%.2f", Math.hypot(livingEntity.getVelocity().x, livingEntity.getVelocity().z))
            );
         }
      }
   }

   public void applyAlt(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity, double d, boolean bl) {
      boolean flag2 = Math.hypot(clientPlayerEntity.getVelocity().x, clientPlayerEntity.getVelocity().z) < 0.03;
      this.count_171 = flag2 && d > 3.2 && d < this.ref_35.getDoubleMain() + 6.0 && this.ref_27.getBoolean() ? this.count_171 + 1 : 0;
      if ((this.count_171 == 20 || this.count_171 % 40 == 20) && this.count_172 < 200) {
         this.count_172++;
         DebugModule.apply(
            "SwordBotStall",
            "still "
               + this.count_171
               + "t reach="
               + String.format("%.2f", d)
               + " dy="
               + String.format("%.2f", livingEntity.getY() - clientPlayerEntity.getY())
               + " sight="
               + clientPlayerEntity.canSee(livingEntity)
               + " state="
               + this.ref_68
               + " item="
               + this.ref_71
               + " busy="
               + bl
               + " using="
               + clientPlayerEntity.isUsingItem()
               + " pathing="
               + this.flag_36
               + " driving="
               + this.flag_37
               + " blockedFor="
               + Math.max(0, this.count_127 - this.count_70)
               + " keys W="
               + MC.options.forwardKey.isPressed()
               + " S="
               + MC.options.backKey.isPressed()
               + " A="
               + MC.options.leftKey.isPressed()
               + " D="
               + MC.options.rightKey.isPressed()
               + " sprint="
               + MC.options.sprintKey.isPressed()
               + " ground="
               + clientPlayerEntity.isOnGround()
               + " hColl="
               + clientPlayerEntity.horizontalCollision
               + " held="
               + clientPlayerEntity.getMainHandStack().getItem()
         );
      }
   }

   public void apply(ClientPlayerEntity clientPlayerEntity, PlayerEntity playerEntity) {
      if (clientPlayerEntity.isUsingItem() && MC.interactionManager != null) {
         this.update_26();
         MC.interactionManager.stopUsingItem(clientPlayerEntity);
      }

      if (clientPlayerEntity.getMainHandStack().isIn(ItemTags.AXES)) {
         this.apply(SwordBotModule.Mode.REFExtra);
         this.applyAlt(clientPlayerEntity, playerEntity, false);
         this.count_125 = 6 + ThreadLocalRandom.current().nextInt(3);
      } else if (this.ref_29.getBoolean()) {
         int num = this.getIntAux();
         if (num != -1) {
            this.count_125 = 6 + ThreadLocalRandom.current().nextInt(3);
            if (this.count_113 == -1) {
               this.count_113 = GuiComponent12.getInt();
            }

            GuiComponent12.applyAlt(num);
            this.count_114 = 2;
            this.apply(SwordBotModule.Mode.REFExtra);
            this.applyAlt(clientPlayerEntity, playerEntity, false);
         }
      }
   }

   public void applyAlt(ClientPlayerEntity clientPlayerEntity, Entity entity, boolean bl) {
      this.count_46 = 0;
      if (this.count_76 != this.count_70 && this.entity == null) {
         if (this.count_70 - this.count_73 > 3) {
            this.count_72 = 0;
         }

         if (!this.checkSub()
            && !this.check_30()
            && this.ref_68 != SwordBotModule.Mode.REFExtra
            && NetComponent11.matches(clientPlayerEntity.isOnGround(), clientPlayerEntity.isSprinting(), bl, clientPlayerEntity.hurtTime, this.count_72)) {
            this.count_72++;
            this.count_73 = this.count_70;
            this.textNext = "sprint";
            MC.options.forwardKey.setPressed(true);
            MC.options.sprintKey.setPressed(true);
         } else {
            this.count_72 = 0;
            if (!this.flag_29 || ++this.count_96 > 4) {
               this.flag_29 = this.flag_28 = false;
               this.count_84 = 0;
               this.flag_23 = clientPlayerEntity.isSprinting();
               this.flag_24 = this.matchesSub(clientPlayerEntity, this.computeFloatAlt(clientPlayerEntity));
               this.entity = entity;
               this.flag_33 = bl;
               this.count_103 = this.count_70;
            }
         }
      }
   }

   public boolean matchesAlt(Entity entity) {
      if (MC.player != null && !(this.computeDouble(MC.player, entity) > this.value_22)) {
         if (this.count_70 < this.count_11
            && entity instanceof LivingEntity living
            && computeFloat(living) > (living instanceof PlayerEntity player2 ? GuiComponent20.computeFloat(MC.player, player2) : 4.0F)
            && MC.player.getHealth() + MC.player.getAbsorptionAmount() <= 8.0F) {
            return false;
         } else if (MC.crosshairTarget instanceof EntityHitResult entityHitResult && entityHitResult.getEntity() == entity) {
            KeyBinding keyBinding = MC.options.attackKey;
            boolean flag2 = !GuiComponent18.matches(MC)
               && MC.mouse.isCursorLocked()
               && ((KeyBindingAccessor2)keyBinding).getKey().equals(net.minecraft.client.util.InputUtil.Type.MOUSE.createFromCode(0));
            if (flag2) {
               ((IoApi)MC.mouse).kuro$button(0, 1);
            } else {
               KeyBinding.onKeyPressed(((KeyBindingAccessor2)keyBinding).getKey());
            }

            while (keyBinding.wasPressed()) {
            }

            this.flag_18 = false;
            ((MinecraftClientAccessor2)MC).invokeStartAttack();
            if (flag2) {
               ((IoApi)MC.mouse).kuro$button(0, 0);
            }

            return this.flag_18;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public boolean check_12() {
      if (!InputComponent17.checkAlt()) {
         return false;
      }

      float fVal = InputComponent11.checkAlt() ? InputComponent11.getFloatAux() : InputComponent17.getFloatAlt();
      float fVal2 = InputComponent11.checkAlt() ? InputComponent11.getFloatSub() : InputComponent17.getFloat();
      return NetComponent11.matches(fVal, fVal2, InputComponent17.getFloatAlt(), InputComponent17.getFloat());
   }

   public void updateNext() {
      if (this.entity != null) {
         Entity entity3 = this.entity;
         boolean flag2 = this.flag_33;
         int num = this.count_103;
         this.entity = null;
         if (num == this.count_70 && MC.player != null && MC.interactionManager != null && entity3.isAlive()) {
            this.update_20();
            if (this.ref.getEnum() == SwordBotModule.Mode3.REFAlt) {
               if (!InputComponent17.checkAlt()
                  || this.computeDouble(MC.player, entity3) > this.value_22
                  || !this.matches(MC.player, entity3, this.value_22, false)
                  || !this.check_12()) {
                  return;
               }

               this.count_76 = this.count_70;
               MC.interactionManager.attackEntity(MC.player, entity3);
               GlComponent5.apply(MC.player, Hand.MAIN_HAND);
            } else {
               int num2 = this.count_76;
               this.count_76 = this.count_70;
               if (!this.matchesAlt(entity3)) {
                  this.count_76 = num2;
                  return;
               }
            }

            if (this.count_167++ < 3000) {
               DebugModule.apply(
                  "SwordBotSwing",
                  "crit="
                     + flag2
                     + " ground="
                     + MC.player.isOnGround()
                     + " fall="
                     + String.format("%.2f", MC.player.fallDistance)
                     + " dy="
                     + String.format("%.2f", MC.player.getVelocity().y)
                     + " sprint="
                     + MC.player.isSprinting()
                     + " sinceHurt="
                     + (this.count_70 - this.count_78)
                     + " state="
                     + this.ref_68
                     + " reach="
                     + String.format("%.2f", this.value_33)
                     + " noJump="
                     + this.textMain
                     + " sinceJump="
                     + (this.count_70 - this.count_168)
                     + " ready="
                     + (this.count_70 - this.count_71)
               );
            }

            this.flag_48 = true;
            this.update_19();
            this.longValAlt = System.currentTimeMillis();
            this.apply(MC.player, entity3, flag2);
            if (this.ref_23.getBoolean()
               && this.ref.getEnum() == SwordBotModule.Mode3.REF
               && this.text.startsWith("18")
               && this.ref_71 == SwordBotModule.Mode2.REF
               && MC.player.getMainHandStack().isIn(ItemTags.SWORDS)) {
               MC.options.useKey.setPressed(true);
               ((MinecraftClientAccessor2)MC).invokeStartUseItem();
               this.countAlt = this.count_70 + 2;
            }
         }
      }
   }

   public void update_20() {
      if (this.countAlt >= 0) {
         this.countAlt = -1;
         if (!this.check_24()) {
            MC.options.useKey.setPressed(false);
            if (MC.player != null && MC.interactionManager != null && MC.player.isUsingItem()) {
               MC.interactionManager.stopUsingItem(MC.player);
            }
         }
      }
   }

   @KuroEvent6
   public void apply(CfgComponent15 arg) {
      if (this.check_36() && MC.player != null) {
         if (this.ref_31.getBoolean() && !this.check_21()) {
            arg.check();
         } else {
            this.flag_18 = true;
            if (arg.getLivingEntity() instanceof LivingEntity living && this.count_76 != this.count_70) {
               this.count_76 = this.count_70;
               this.count_84 = 0;
               this.flag_23 = MC.player.isSprinting();
               this.flag_24 = this.matchesSub(MC.player, this.computeFloatAlt(MC.player));
               boolean flag2 = this.matches(MC.player, this.computeFloatAlt(MC.player));
               this.update_19();
               this.longValAlt = System.currentTimeMillis();
               this.apply(MC.player, living, flag2);
            }
         }
      }
   }

   public void apply(ClientPlayerEntity clientPlayerEntity, Entity entity, boolean bl) {
      if (!(entity instanceof LivingEntity living && living.hurtTime > this.getIntNext())) {
         if (!(entity instanceof PlayerEntity player2 && this.matches(player2) && !this.matches(clientPlayerEntity, player2))) {
            if (bl) {
               this.count_86 = this.count_70;
               double dVal = MC.world != null ? NetComponent7.computeDouble(MC.world, clientPlayerEntity.getEntityPos(), 2) : Double.NaN;
               this.flag_20 = clientPlayerEntity.fallDistance >= 0.45F && dVal <= 0.45;
            }

            if (entity instanceof LivingEntity living2) {
               this.livingEntityNext = living2;
               this.flag_25 = bl;
               this.flag_26 = this.flag_23;
               this.flag_27 = this.flag_24;
               this.count_92 = this.count_70;
               this.value_9 = this.computeDouble(clientPlayerEntity, (Entity)living2);
               this.valueAlt = this.computeDouble(clientPlayerEntity, living2);
            }
         }
      }
   }

   public void applyNext(ClientPlayerEntity clientPlayerEntity) {
      if (this.livingEntityNext != null) {
         LivingEntity living = this.livingEntityNext;
         if (this.count_70 > this.count_92 && living.hurtTime >= 7) {
            this.livingEntityNext = null;
            this.applyNext(clientPlayerEntity, living, this.flag_25);
         } else if (this.count_70 - this.count_92 > 8) {
            this.livingEntityNext = null;
            System.out
               .println(
                  "[Kuro+][SwordBotMiss] swing did no damage: reach="
                     + String.format(Locale.ROOT, "%.2f", this.value_9)
                     + " reachNow="
                     + String.format(Locale.ROOT, "%.2f", this.computeDouble(clientPlayerEntity, (Entity)living))
                     + " sprint="
                     + this.flag_26
                     + " crit="
                     + this.flag_25
                     + " ground="
                     + clientPlayerEntity.isOnGround()
               );
         }
      }
   }

   public boolean matches(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity, boolean bl) {
      double dVal = this.computeDouble((Entity)clientPlayerEntity, (Entity)livingEntity);
      return this.ref_57.getBoolean() && !this.checkSub() && !bl
         ? NetComponent14.compute(dVal, this.check_19(), this.ref_64.getDoubleAlt(), this.ref_64.getDoubleCore(), this.ref_64.getDouble_13())
            == NetComponent14.Mode.REFAlt
         : dVal < 2.0 && !bl;
   }

   public int computeInt(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity) {
      boolean flag2 = this.matchesMain(clientPlayerEntity, livingEntity);
      int num = this.checkMain() ? 2 : (this.matches(clientPlayerEntity, livingEntity, flag2) ? 1 : 0);
      this.countMain = -1;
      if (this.ref_62.getBoolean() && this.ref_57.getBoolean() && !this.checkSub() && this.ref_66 != null) {
         int num2 = this.getAlt()
            .computeInt(
               this.ref_66, num, new boolean[]{true, !flag2, true}, this.ref_63.getDoubleMain() / 100.0, this.check_18(), this.count_70, this.countNext + 1
            );
         if (num2 != num) {
            this.flag_11 = num2 == 2;
            this.ref_70.apply("learnedResets", 1);
         }

         this.countMain = num2;
         return num2;
      } else {
         return num;
      }
   }

   public void apply(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity, int i) {
      double dVal = this.computeDouble((Entity)clientPlayerEntity, (Entity)livingEntity);
      boolean flag2 = i >= 2;
      this.flag_19 = this.countMain >= 0
         ? this.countMain == 1
         : this.matches(clientPlayerEntity, livingEntity, this.matchesMain(clientPlayerEntity, livingEntity));
      this.countMain = -1;
      this.count_117 = this.flag_19 ? (dVal < 1.7 ? 2 : 1) : 1;
      if (this.check_27()) {
         this.count_117 = this.count_117 + this.ref_69.computeInt(0, 1);
      }

      this.apply(SwordBotModule.Mode.REFMain);
      if (this.ref_27.getBoolean()) {
         MC.options.forwardKey.setPressed(false);
         MC.options.sprintKey.setPressed(false);
         MC.options.backKey.setPressed(this.flag_19);
      }
   }

   public void applyNext(ClientPlayerEntity clientPlayerEntity, Entity entity, boolean bl) {
      if (bl) {
         this.count_74 = this.count_70;
      }

      this.count_123++;
      this.count_55++;
      if (!bl && clientPlayerEntity.isOnGround() && !this.checkSub()) {
         this.flag_13 = true;
         this.count_60 = this.count_70;
         this.count_61 = 0;
      }

      this.longValMain = System.currentTimeMillis();
      int num = 0;
      if (entity instanceof LivingEntity living) {
         if (living.equals(this.livingEntitySub)) {
            this.count_119++;
         } else {
            this.livingEntitySub = living;
            this.count_119 = 1;
         }

         num = this.count_119;
         this.count_121 = this.count_120;
         this.count_120 = this.count_70;
         this.count_80 = 0;
         this.count_81 = -1;
         if (!bl && clientPlayerEntity.isOnGround() && this.ref_24.getBoolean() && this.computeInt(clientPlayerEntity, living) != 2) {
            int num2 = this.getIntCore();
            if (num2 == 0) {
               this.apply(clientPlayerEntity, living, num);
            } else if (num2 > 0) {
               this.count_101 = this.count_70 + num2;
               this.livingEntityMain = living;
               this.count_102 = num;
            }
         }
      }

      if (bl) {
         this.count_105++;
         this.ref_70.apply("myCrits", 1);
      }

      if (this.flag_26) {
         this.count_106++;
      }

      if (this.flag_27) {
         this.count_107++;
      }

      int num3 = (bl ? 2 : 1) + (num >= 3 ? 1 : 0);
      this.count_110 += num3;
      this.count_112 += num3;
      this.ref_70.apply(bl, this.flag_26, this.flag_27);
      if (this.ref_57.getBoolean()) {
         this.ref_64.update();
      }

      if (this.ref_59.getBoolean()) {
         this.getNext().apply(true, this.count_70);
      }

      this.countNext++;
   }

   public boolean matches(ClientPlayerEntity clientPlayerEntity, float f) {
      return (this.checkSub() || !(f < 0.92F))
            && !(clientPlayerEntity.fallDistance <= 0.0)
            && !clientPlayerEntity.isOnGround()
            && !clientPlayerEntity.isClimbing()
            && !clientPlayerEntity.isTouchingWater()
            && clientPlayerEntity.getStatusEffect(StatusEffects.BLINDNESS) == null
            && !clientPlayerEntity.hasVehicle()
         ? this.checkSub() || !clientPlayerEntity.isSprinting()
         : false;
   }

   public boolean matchesSub(ClientPlayerEntity clientPlayerEntity, float f) {
      return this.ref_22.getBoolean()
         && !this.checkSub()
         && clientPlayerEntity.isOnGround()
         && !clientPlayerEntity.isSprinting()
         && f >= 0.92F
         && this.valueAux - this.value_8 < this.computeFloat(clientPlayerEntity);
   }

   public float computeFloat(ClientPlayerEntity clientPlayerEntity) {
      return (float)clientPlayerEntity.getAttributeValue(EntityAttributes.MOVEMENT_SPEED);
   }

   public float computeFloat(ClientPlayerEntity clientPlayerEntity, float f, int i) {
      double dVal = clientPlayerEntity.getAttributeValue(EntityAttributes.ATTACK_SPEED);
      return dVal <= 0.0 ? f : Math.min(1.0F, f + (float)(i * dVal / 20.0));
   }

   public double computeDouble(Entity entity, Entity entity2) {
      return Math.hypot(entity.getX() - entity2.getX(), entity.getZ() - entity2.getZ());
   }

   public float computeFloat(ClientPlayerEntity clientPlayerEntity, Entity entity) {
      return (float)Math.toDegrees(Math.atan2(entity.getZ() - clientPlayerEntity.getZ(), entity.getX() - clientPlayerEntity.getX())) - 90.0F;
   }

   public double computeDoubleMain(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity) {
      double dVal = livingEntity.getX() - clientPlayerEntity.getX();
      double dVal2 = livingEntity.getZ() - clientPlayerEntity.getZ();
      double dVal3 = Math.hypot(dVal, dVal2);
      if (dVal3 < 0.001) {
         return 0.0;
      }

      Vec3d vec = livingEntity.getVelocity();
      return vec.x * (-dVal2 / dVal3) + vec.z * (dVal / dVal3);
   }

   public double computeDouble(double d, double e, LivingEntity livingEntity) {
      double dVal = Math.toDegrees(Math.atan2(e - livingEntity.getZ(), d - livingEntity.getX()));
      double dVal2 = (dVal % 90.0 + 90.0) % 90.0;
      return Math.abs(dVal2 - 45.0);
   }

   public void update_13() {
      MC.options.forwardKey.setPressed(false);
      MC.options.sprintKey.setPressed(false);
   }

   public void applyCore(ClientPlayerEntity clientPlayerEntity) {
      MC.options.sprintKey.setPressed(false);
   }

   public void applyAux(ClientPlayerEntity clientPlayerEntity) {
      MC.options.sprintKey.setPressed(true);
   }

   public boolean matches(float f) {
      double dVal = this.check_19() ? 100.0 : this.value_21;
      if (!this.checkSub()
         && MC.player != null
         && !NetComponent11.matchesAlt(this.count_70 - this.count_76, MC.player.getAttackCooldownProgressPerTick(), dVal)) {
         return false;
      } else if (dVal <= 100.0) {
         return f * 100.0F >= dVal;
      } else if (!(f < 1.0F) && MC.player != null) {
         double dVal2 = Math.max(1.0, MC.player.getAttackCooldownProgressPerTick() * 50.0);
         long longVal2 = (long)Math.ceil((dVal - 100.0) * 0.01 * dVal2);
         return System.currentTimeMillis() - this.longValAlt >= longVal2;
      } else {
         return false;
      }
   }

   public void update_19() {
      double dVal = 91.0;
      double dVal2 = 91.0;
      this.value_21 = dVal2 > dVal ? dVal + ThreadLocalRandom.current().nextDouble(dVal2 - dVal) : dVal;
      this.flag_29 = false;
      this.count_96 = 0;
      this.count_93++;
      this.update_18();
      if (this.checkAux()) {
         this.value_10 = this.ref_69.computeDoubleNext(this.getDouble(), this.refAlt.getDouble(), this.refAlt.getDoubleMain());
      }

      this.flag_28 = this.checkAux() && this.ref_69.matches(0, this.value_14);
      this.flag_30 = this.check_27() && this.ref_69.matches(3, this.ref_15.getDoubleMain());
      this.amount_25 = !this.checkSub() ? (float)this.ref_69.getDoubleAlt() : 0.0F;
      this.flag_17 = this.check_27() && this.ref_69.matches(20.0);
   }

   public boolean check_27() {
      return false;
   }

   public boolean check_31() {
      return this.ref.getEnum() == SwordBotModule.Mode3.REFNext || this.ref.getEnum() == SwordBotModule.Mode3.REFMain;
   }

   public boolean checkAux() {
      return this.ref.getEnum() == SwordBotModule.Mode3.REFMain;
   }

   public void update_18() {
      if (this.count_95 != this.count_93) {
         this.count_95 = this.count_93;
         this.value_11 = this.ref_69.computeDouble(this.refAux.getDouble(), this.refAux.getDoubleMain());
         this.value_12 = this.ref_69.computeDouble(this.ref_8.getDouble(), this.ref_8.getDoubleMain());
         this.value_13 = this.ref_69.computeDouble(this.ref_9.getDouble(), this.ref_9.getDoubleMain());
         this.value_14 = this.ref_69.computeDouble(this.ref_10.getDouble(), this.ref_10.getDoubleMain());
         this.value_15 = this.ref_69.computeDouble(this.ref_11.getDouble(), this.ref_11.getDoubleMain());
         this.value_16 = this.ref_69.computeDouble(this.ref_12.getDouble(), this.ref_12.getDoubleMain());
      }
   }

   public double getDouble() {
      double dVal = this.refAlt.getDouble();
      double dVal2 = this.refAlt.getDoubleMain();
      if (Double.isNaN(this.value_10)) {
         this.value_10 = this.ref_69.computeDoubleNext(Double.NaN, dVal, dVal2);
      }

      return Math.clamp(this.value_10, dVal, dVal2);
   }

   public int getIntAlt() {
      return this.check_18() ? (int)Math.round(this.ref_69.computeDouble(this.refSub.getDouble(), this.refSub.getDoubleMain()) / 50.0) : 0;
   }

   public int getIntExtra() {
      return this.ref_69.computeInt(this.refSub.getDouble(), this.refSub.getDoubleMain(), 0);
   }

   public int getIntSub() {
      return this.checkSub() ? 40 : 5;
   }

   public boolean matches(int i, int j) {
      if (!this.check_27() && !this.check_18()) {
         return true;
      }

      if (this.count_70 - this.countArrayMain[i] > j + 1) {
         this.countArraySub[i] = this.count_70 + (this.check_27() ? this.getIntExtra() : this.getIntAlt());
      }

      this.countArrayMain[i] = this.count_70;
      return this.count_70 >= this.countArraySub[i];
   }

   public double getDoubleNext() {
      return this.check_18() ? (100.0 - this.value_11) / 15.0 * 0.7 : this.refExtra.getDoubleMain();
   }

   public void applyAlt(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity, double d, float f) {
      double dVal = livingEntity.getX() - clientPlayerEntity.getX();
      double dVal2 = livingEntity.getZ() - clientPlayerEntity.getZ();
      double dVal3 = Math.max(0.5, Math.hypot(dVal, dVal2));
      double dVal4 = this.getDoubleNext();
      this.value_20 = Math.toDegrees(Math.atan(livingEntity.getWidth() * 0.5 / dVal3)) * 0.35;
      this.value_17 = this.ref_69.computeDouble(this.value_17, dVal4, this.value_20);
      this.value_18 = this.ref_69.computeDouble(this.value_18, dVal4 * 0.6, Math.toDegrees(Math.atan(livingEntity.getHeight() * 0.1 / dVal3)));
      float fVal = this.computeFloat(clientPlayerEntity, (Entity)livingEntity);
      double dVal5 = Float.isNaN(this.amount_39) ? 0.0 : this.computeFloatAlt(fVal - this.amount_39);
      this.amount_39 = fVal;
      this.value_19 = this.value_19 * 0.6 + Math.clamp(dVal5, -20.0, 20.0) * 0.4;
      if (this.checkAux()
         && !this.flag_28
         && this.count_94 != this.count_93
         && d <= this.value_22 + 0.3
         && (0.92F - f) * clientPlayerEntity.getAttackCooldownProgressPerTick() <= 3.0F) {
         this.count_94 = this.count_93;
         this.update_18();
         double dVal6 = NetComponent16.computeDouble(this.value_15, this.value_16, this.value_22 > 0.0 ? d / this.value_22 : 1.0, this.count_70 - this.count_78);
         this.flag_28 = this.ref_69.matches(dVal6);
      }

      if (this.flag_28 && !this.flag_29 && d <= this.value_22 + 0.3 && (0.92F - f) * clientPlayerEntity.getAttackCooldownProgressPerTick() <= 3.0F) {
         double dVal7 = livingEntity.getWidth() * 0.5 * (Math.abs(dVal) + Math.abs(dVal2)) / dVal3;
         this.amount_38 = (float)Math.toDegrees(Math.atan(this.ref_69.computeDoubleAlt(dVal7, dVal7, dVal3) / dVal3));
         this.flag_29 = true;
         this.count_96 = 0;
         this.count_98 = this.count_70;
      } else if (this.flag_29 && (d > this.value_22 + 1.0 || this.count_70 - this.count_98 > 8)) {
         this.flag_29 = false;
         if (this.count_70 - this.count_98 > 8) {
            this.flag_28 = false;
         }
      }
   }

   public float[] compute(float[] fs, ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity) {
      if (!this.check_31()) {
         return fs;
      } else if (this.flag_29 && !this.check_18()) {
         fs[0] = this.computeFloat(clientPlayerEntity, (Entity)livingEntity) + this.amount_38;
         return fs;
      } else {
         double dVal = -this.value_19 * 0.5 * this.getDoubleNext() / 0.7;
         fs[0] += (float)Math.clamp(this.value_17 + dVal, -this.value_20, this.value_20);
         fs[1] = Math.clamp(fs[1] + (float)this.value_18, -89.0F, 89.0F);
         return fs;
      }
   }

   public void update_14() {
      if (this.count_97 == this.count_70 && MC.player != null) {
         this.count_97 = -1;
         if (MC.crosshairTarget == null || MC.crosshairTarget.getType() == Type.MISS) {
            if (this.ref.getEnum() != SwordBotModule.Mode3.REFAlt) {
               KeyBinding keyBinding = MC.options.attackKey;
               boolean flag2 = !GuiComponent18.matches(MC)
                  && MC.mouse.isCursorLocked()
                  && ((KeyBindingAccessor2)keyBinding).getKey().equals(net.minecraft.client.util.InputUtil.Type.MOUSE.createFromCode(0));
               if (flag2) {
                  ((IoApi)MC.mouse).kuro$button(0, 1);
               } else {
                  KeyBinding.onKeyPressed(((KeyBindingAccessor2)keyBinding).getKey());
               }

               while (keyBinding.wasPressed()) {
               }

               ((MinecraftClientAccessor2)MC).invokeStartAttack();
               if (flag2) {
                  ((IoApi)MC.mouse).kuro$button(0, 0);
               }
            } else {
               GlComponent5.apply(MC.player, Hand.MAIN_HAND);
               MC.player.resetTicksSince();
            }

            this.count_76 = this.count_70;
            this.count_84 = 0;
            this.longValAlt = System.currentTimeMillis();
            this.update_19();
         }
      }
   }

   public boolean check_17() {
      if (!this.check_27()) {
         return true;
      }

      if (this.count_70 - this.count_99 > 5) {
         this.count_99 = this.count_70;
         this.flag_31 = false;
         this.count_100 = -1;
         if (this.ref_69.matches(1, this.ref_13.getDoubleMain())) {
            this.flag_31 = true;
            if (this.ref_69.matches(50.0)) {
               this.count_100 = this.count_70 + this.ref_69.computeInt(1, 3);
            }
         }
      }

      return !this.flag_31;
   }

   public int getIntCore() {
      if (this.check_27() && this.ref_69.matches(2, this.ref_14.getDoubleMain())) {
         return this.ref_69.matches(50.0) ? -1 : this.ref_69.computeInt(1, 2);
      } else {
         return 0;
      }
   }

   public int computeInt(int i) {
      return this.check_27() && this.ref_69.matches(this.ref_18.getDoubleMain())
         ? Math.max(3, i + (this.ref_69.matches(50.0) ? 1 : -1) * this.ref_69.computeInt(1, 3))
         : i;
   }

   public void applyNext(LivingEntity livingEntity) {
      if (livingEntity.getId() != this.count_88) {
         this.count_88 = livingEntity.getId();
         this.flag_21 = false;
         this.flag_22 = false;
         this.count_87 = -100;
         this.count_89 = -1;
         this.amount_35 = 0.0F;
         this.amount = computeFloat(livingEntity);
         boolean flag2 = livingEntity.getNameForScoreboard().equals(this.textAlt);
         this.textAlt = livingEntity.getNameForScoreboard();
         if (!flag2) {
            Arrays.fill(this.countArray, 0);
            Arrays.fill(this.countArrayAlt, 0);
            Arrays.fill(this.countArrayNext, 0);
            this.count_42 = this.count_43 = this.count_44 = this.count_45 = this.count_34 = this.count_35 = this.count_36 = this.count_23 = this.count_27 = this.count_28 = this.count_29 = this.count_30 = this.count_31 = this.count_17 = this.count_48 = this.count_49 = 0;
            this.count_8 = this.count_9 = this.count_10 = 0;
            this.valueCore = 0.0;
            this.ref_64.updateAlt();
         }

         this.flagNext = false;
      }

      this.flag_22 = GlComponent5.matches(livingEntity);
      float fVal = GlComponent5.computeFloat(livingEntity);
      if (this.flag_22 && (!this.flag_21 || fVal < this.amount_35)) {
         if (this.count_87 >= 0) {
            this.valueCore = NetComponent11.computeDouble(this.valueCore, this.count_70 - this.count_87);
         }

         this.count_87 = this.count_70;
         this.count_89 = -1;
         if (this.ref_57.getBoolean() && MC.player != null) {
            this.ref_64.applySub(this.computeDouble(MC.player, (Entity)livingEntity) <= this.value_22 + 0.35);
         }
      }

      this.amount_35 = fVal;
      this.flag_21 = this.flag_22;
   }

   public boolean matchesSub(ClientPlayerEntity clientPlayerEntity) {
      return this.count_87 < 0 || this.count_70 - this.count_87 >= clientPlayerEntity.getAttackCooldownProgressPerTick() * 0.9F - 2.0F;
   }

   public int computeInt(Entity entity) {
      ClientPlayNetworkHandler clientPlayNetworkHandler = MC.getNetworkHandler();
      PlayerListEntry playerListEntry = clientPlayNetworkHandler == null ? null : clientPlayNetworkHandler.getPlayerListEntry(entity.getUuid());
      return playerListEntry == null ? 0 : playerListEntry.getLatency();
   }

   public void applyExtra(ClientPlayerEntity clientPlayerEntity) {
      LivingEntity living = this.livingEntitySub;
      boolean flag2 = this.ref_21.getBoolean() || this.ref_60.getBoolean();
      if (flag2 && living != null && living.isAlive() && !living.isRemoved()) {
         this.count_173 = 0;
         Vec3d vec = clientPlayerEntity.getVelocity();
         Vec3d vec2 = computeVec3d(living);
         float[] fValArr = this.compute(clientPlayerEntity, living);
         double[] dValArr = new double[]{
            clientPlayerEntity.getX(),
            clientPlayerEntity.getY(),
            clientPlayerEntity.getZ(),
            vec.x,
            vec.y,
            vec.z,
            clientPlayerEntity.getYaw(),
            clientPlayerEntity.getPitch(),
            clientPlayerEntity.isOnGround() ? 1.0 : 0.0,
            clientPlayerEntity.hurtTime,
            clientPlayerEntity.getHealth(),
            this.computeFloatAlt(clientPlayerEntity),
            clientPlayerEntity.isSprinting() ? 1.0 : 0.0,
            this.computeInt(clientPlayerEntity),
            this.computeFloatAlt(fValArr[0] - clientPlayerEntity.getYaw()),
            fValArr[1] - clientPlayerEntity.getPitch(),
            MC.crosshairTarget instanceof EntityHitResult entityHitResult && entityHitResult.getEntity() == living ? 1 : 0,
            clientPlayerEntity.fallDistance,
            clientPlayerEntity.getHungerManager().getFoodLevel(),
            clientPlayerEntity.getArmor(),
            this.count_119
         };
         double[] dValArr2 = new double[]{
            living.getX(),
            living.getY(),
            living.getZ(),
            vec2.x,
            vec2.y,
            vec2.z,
            living.getYaw(),
            living.isOnGround() ? 1.0 : 0.0,
            living.hurtTime,
            computeFloat(living),
            this.computeDouble(clientPlayerEntity, (Entity)living),
            this.count_87 < 0 ? 99.0 : Math.min(99, this.count_70 - this.count_87),
            living.getPitch(),
            living.isSprinting() ? 1.0 : 0.0,
            living.isBlocking() ? 1.0 : 0.0,
            this.computeInt(living),
            living.getArmor()
         };
         String str = NaNModule.formatText(
            MC.options.forwardKey.isPressed(),
            MC.options.leftKey.isPressed(),
            MC.options.backKey.isPressed(),
            MC.options.rightKey.isPressed(),
            MC.options.jumpKey.isPressed(),
            MC.options.sprintKey.isPressed()
         );
         this.ref_73
            .applyAlt(
               MC.runDirectory.toPath().resolve("kuroplus").resolve("fights"),
               NaNModule.formatText(
                  this.count_70,
                  dValArr,
                  str,
                  this.ref_68.name(),
                  this.textNext,
                  this.flag_48,
                  dValArr2,
                  clientPlayerEntity.getMainHandStack().getItem().toString(),
                  living.getMainHandStack().getItem().toString(),
                  NaNModule.compute(this.ref_66)
               )
            );
         this.flag_48 = false;
      } else {
         if (this.ref_73.check() && (!flag2 || ++this.count_173 > 100)) {
            this.ref_73.close();
         }

         this.flag_48 = false;
      }
   }

   public boolean matches(Entity entity) {
      return this.computeInt(entity) >= 130;
   }

   public boolean matchesExt(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity) {
      return this.count_23 == 1 && this.checkExtra()
         ? false
         : (this.count_23 == 2 || this.check_22() || this.matches(livingEntity)) && clientPlayerEntity.getHealth() >= computeFloat(livingEntity) - 2.0F;
   }

   public boolean checkExtra() {
      return !this.checkSub() && NetComponent11.matches(this.count_27, this.count_28, this.count_29);
   }

   public boolean check_25() {
      return NetComponent11.matches(this.count_48, this.count_49);
   }

   public boolean checkMain() {
      if (this.ref_57.getBoolean()
         && !this.checkSub()
         && NetComponent14.compute(this.value_9, this.check_19(), this.ref_64.getDoubleAlt(), this.ref_64.getDoubleCore(), this.ref_64.getDouble_13())
            == NetComponent14.Mode.REFNext) {
         this.ref_70.apply("sprintSweeps", 1);
         return true;
      }

      this.flag_11 = !this.flag_11 && !this.checkSub() && NetComponent11.matches(this.check_19(), this.valueAlt);
      if (this.flag_11) {
         this.ref_70.apply("sprintSweeps", 1);
      }

      return this.flag_11;
   }

   public boolean check_19() {
      return this.count_30 >= 2 && this.count_31 * 2 > this.count_30;
   }

   public boolean matchesExtra(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity) {
      Vec3d vec = livingEntity.getEyePos();
      Vec3d vec2 = vec.add(livingEntity.getRotationVector().multiply(4.0));
      Box box2 = clientPlayerEntity.getBoundingBox();
      Box box3 = new Box(box2.minX, box2.minY, box2.minZ, box2.maxX, box2.minY + 1.8, box2.maxZ);
      Box box4 = new Box(box2.minX, box2.minY, box2.minZ, box2.maxX, box2.minY + 1.5, box2.maxZ).expand(0.1);
      return box3.raycast(vec, vec2).isPresent() && box4.raycast(vec, vec2).isEmpty();
   }

   public boolean check_14() {
      return this.count_45 >= 2;
   }

   public boolean check_22() {
      return !this.checkSub() && NetComponent11.matchesNext(this.count_109, this.count_108, this.count_105);
   }

   public boolean matchesSub(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity) {
      return !this.checkSub()
         && NetComponent11.matches(
            this.count_70 - this.count_120,
            this.count_70 - this.count_121,
            this.count_70 - this.count_78,
            this.count_70 - this.count_79,
            this.computeDouble(clientPlayerEntity, livingEntity)
         );
   }

   public void apply(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity, double d, float f) {
      this.flag_35 = livingEntity instanceof PlayerEntity;
      double dVal = this.computeDoubleNext(clientPlayerEntity, livingEntity);
      double dVal2 = Math.toRadians(clientPlayerEntity.getYaw());
      double dVal3 = -Math.cos(dVal2);
      double dVal4 = -Math.sin(dVal2);
      double dVal5 = (livingEntity.getX() - livingEntity.lastX) * dVal3 + (livingEntity.getZ() - livingEntity.lastZ) * dVal4;
      boolean flag2 = livingEntity instanceof PlayerEntity player2 && this.matches(player2) && !this.matches(clientPlayerEntity, player2);
      this.ref_64
         .apply(
            d <= 4.5,
            flag2,
            !livingEntity.isOnGround(),
            livingEntity.getY() - livingEntity.lastY,
            dVal5 * 3.0,
            this.computeDouble(clientPlayerEntity, livingEntity)
         );
      double dVal6 = Math.max(1.0, clientPlayerEntity.getAttackCooldownProgressPerTick());
      double dVal7 = this.count_87 < 0 ? 1.0 : Math.clamp((this.count_70 - this.count_87) / dVal6, 0.0, 1.0);
      this.ref_66 = new NetComponent14.Entry(
         clientPlayerEntity.getHealth() - computeFloat(livingEntity),
         f,
         dVal7,
         d,
         this.value_22,
         dVal,
         clientPlayerEntity.isSprinting(),
         !livingEntity.isOnGround(),
         flag2,
         this.count_120 > this.count_78 && this.count_70 - this.count_120 < 14,
         this.count_80 >= 2,
         this.ref_64.getDoubleAlt(),
         this.ref_64.getDoubleExtra(),
         this.ref_64.getDouble_11(),
         this.ref_64.getDoubleMain(),
         this.computeInt(clientPlayerEntity) / 50.0
      );
      this.updateEx();
      if (this.ref_59.getBoolean() && this.flag_35) {
         this.getNext().apply(this.ref_66, this.count_70);
      }

      this.ref_65 = NetComponent14.compute(this.ref_66, this.getDoubleAlt());
      this.value = dVal;
   }

   public boolean matchesAlt(ClientPlayerEntity clientPlayerEntity) {
      if (this.ref_57.getBoolean() && !this.checkSub() && this.ref_66 != null) {
         boolean flag2 = this.count_87 >= 0 && this.count_70 - this.count_87 < clientPlayerEntity.getAttackCooldownProgressPerTick() * 0.5;
         return NetComponent14.matches(this.ref_66, flag2, this.getDoubleAlt());
      } else {
         return true;
      }
   }

   public boolean matchesNext(ClientPlayerEntity clientPlayerEntity, float f) {
      double dVal = Math.max(1.0, clientPlayerEntity.getAttackCooldownProgressPerTick());
      return NetComponent11.matchesNext(this.count_87 < 0 ? 1000 : this.count_70 - this.count_87, (1.0 - f) * dVal, dVal * 0.9);
   }

   public boolean matchesAlt(int i) {
      return this.count_87 >= 0 && this.count_70 - this.count_87 <= i;
   }

   public boolean matchesNext(ClientPlayerEntity clientPlayerEntity) {
      DamageSource damageSource = clientPlayerEntity.getRecentDamageSource();
      return damageSource != null && damageSource.getAttacker() == null && damageSource.getSource() == null && !damageSource.isOf(DamageTypes.GENERIC);
   }

   public LivingEntity computeLivingEntity(ClientPlayerEntity clientPlayerEntity) {
      DamageSource damageSource = clientPlayerEntity.getRecentDamageSource();
      if (damageSource != null && damageSource.getAttacker() instanceof LivingEntity living) {
         return living;
      } else {
         return this.checkSub()
               && this.livingEntitySub != null
               && this.livingEntitySub.isAlive()
               && this.computeDouble(clientPlayerEntity, (Entity)this.livingEntitySub) <= 5.0
            ? this.livingEntitySub
            : null;
      }
   }

   public boolean matches(LivingEntity livingEntity) {
      return !(livingEntity instanceof PlayerEntity player2)
         ? false
         : player2.getY() < player2.lastY - 0.003
            && !player2.isOnGround()
            && !player2.isClimbing()
            && !player2.isTouchingWater()
            && !player2.hasVehicle()
            && player2.getStatusEffect(StatusEffects.BLINDNESS) == null
            && (this.checkSub() || !player2.isSprinting());
   }

   public boolean matchesAlt(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity, double d, float f) {
      if (!this.ref_25.getBoolean()
         || this.check_14()
         || (this.checkSub() ? this.count_119 != 0 : this.count_70 - this.count_86 > 40)
         || clientPlayerEntity.hurtTime != 0
         || f < 0.92F
         || d > this.value_22 + 0.1
         || livingEntity.hurtTime != 0
         || clientPlayerEntity.getHealth() <= 7.0F
         || this.ref_71 != SwordBotModule.Mode2.REF
         || !clientPlayerEntity.isOnGround()) {
         return false;
      }

      if (!this.checkSub() && !NetComponent11.matchesAlt(livingEntity.isOnGround(), this.count_70 - this.count_75)) {
         return false;
      }

      boolean flag2 = this.flag_22 && this.matchesAlt(4)
         || !this.checkSub()
            && NetComponent11.matches(
               this.matchesSub(clientPlayerEntity),
               this.computeDouble(clientPlayerEntity, livingEntity),
               livingEntity.isOnGround(),
               clientPlayerEntity.getHealth(),
               computeFloat(livingEntity),
               d
            );
      return flag2 && Math.abs(this.computeFloat(clientPlayerEntity, livingEntity)) < 35.0F;
   }

   public LivingEntity computeLivingEntityNext(ClientPlayerEntity clientPlayerEntity) {
      LivingEntity living = null;
      double dVal = Double.MAX_VALUE;

      for (LivingEntity living2 : GuiComponent9.getList()) {
         if (this.matches(clientPlayerEntity, (Entity)living2)) {
            double dVal2 = this.computeDouble(clientPlayerEntity, (Entity)living2);
            if (!(dVal2 > this.value_22)
               && !(Math.abs(this.computeFloatAlt(this.computeFloat(clientPlayerEntity, (Entity)living2) - clientPlayerEntity.getYaw())) <= 85.0F)
               && dVal2 < dVal) {
               dVal = dVal2;
               living = living2;
            }
         }
      }

      return living;
   }

   public void applyAlt(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity) {
      if (this.ref.getEnum() == SwordBotModule.Mode3.REFAlt) {
         float[] fValArr = this.compute(clientPlayerEntity, livingEntity);
         float fVal = NetComponent11.computeFloat(this.refMain.getDoubleMain());
         InputComponent11.apply(fValArr[0], fValArr[1], fVal, 10, this);
      }
   }

   public boolean matchesMain(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity) {
      if (MC.world == null) {
         return false;
      }

      double dVal = clientPlayerEntity.getX() - livingEntity.getX();
      double dVal2 = clientPlayerEntity.getZ() - livingEntity.getZ();
      double dVal3 = Math.hypot(dVal, dVal2);
      if (dVal3 < 0.001) {
         return false;
      }

      NetComponent7.Entry mapEntry = NetComponent7.compute(MC.world, clientPlayerEntity.getEntityPos(), new Vec3d(dVal / dVal3, 0.0, dVal2 / dVal3), 1.2);
      return mapEntry != null && (NetComponent7.matches(mapEntry.refAlt()) || mapEntry.refAlt() == NetComponent7.Mode.REFNext);
   }

   public Entity computeEntity(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity) {
      if (MC.crosshairTarget instanceof EntityHitResult entityHitResult && MC.crosshairTarget.getType() == Type.ENTITY) {
         Entity entity3 = entityHitResult.getEntity();
         if (this.matches(clientPlayerEntity, entity3)) {
            return entity3;
         }
      }

      return (this.ref.getEnum() == SwordBotModule.Mode3.REFAlt || this.ref.getEnum() == SwordBotModule.Mode3.REF)
            && livingEntity != null
            && this.matches(clientPlayerEntity, (Entity)livingEntity)
            && this.matches(clientPlayerEntity, (Entity)livingEntity, this.value_22, false)
         ? livingEntity
         : null;
   }

   public boolean matches(ClientPlayerEntity clientPlayerEntity, Entity entity, double d, boolean bl) {
      Vec3d vec = clientPlayerEntity.getEyePos();
      Box box2 = entity.getBoundingBox().expand(entity.getTargetingMargin());
      if (box2.contains(vec)) {
         return true;
      }

      float fVal = InputComponent17.checkAlt() ? InputComponent17.getFloatAlt() : clientPlayerEntity.getYaw();
      float fVal2 = InputComponent17.checkAlt() ? InputComponent17.getFloat() : clientPlayerEntity.getPitch();
      float fVal3 = (float)Math.toRadians(-fVal);
      float fVal4 = (float)Math.toRadians(-fVal2);
      float fVal5 = MathHelper.cos(fVal3 - (float) Math.PI);
      float fVal6 = MathHelper.sin(fVal3 - (float) Math.PI);
      float fVal7 = -MathHelper.cos(fVal4);
      float fVal8 = MathHelper.sin(fVal4);
      Vec3d vec2 = new Vec3d(fVal6 * fVal7, fVal8, fVal5 * fVal7);
      Optional opt = box2.raycast(vec, vec.add(vec2.multiply(d)));
      return opt.isEmpty()
         ? false
         : MC.world == null
            || MC.world.raycast(new RaycastContext(vec, (Vec3d)opt.get(), ShapeType.OUTLINE, FluidHandling.NONE, clientPlayerEntity)).getType() == Type.MISS;
   }

   public double computeDouble(ClientPlayerEntity clientPlayerEntity, Entity entity) {
      Vec3d vec = clientPlayerEntity.getEyePos();
      Box box2 = entity.getBoundingBox();
      double dVal = Math.clamp(vec.x, box2.minX, box2.maxX);
      double dVal2 = Math.clamp(vec.y, box2.minY, box2.maxY);
      double dVal3 = Math.clamp(vec.z, box2.minZ, box2.maxZ);
      return vec.distanceTo(new Vec3d(dVal, dVal2, dVal3));
   }

   public static float computeFloat(float f) {
      return f * f * f * (10.0F + f * (-15.0F + 6.0F * f));
   }

   public float computeFloat(float f, float g, float h, float i, float j, boolean bl) {
      float fVal = (float)Math.exp(-h * i);
      float fVal2 = g + h * f;
      float fVal3 = (f + fVal2 * i) * fVal;
      float fVal4 = (g - h * fVal2 * i) * fVal + j;
      if (bl) {
         this.amountExtra = fVal4;
      } else {
         this.amountCore = fVal4;
      }

      return j * i + (fVal3 - f);
   }

   public void apply(float f) {
      ThreadLocalRandom threadLocalRandom = ThreadLocalRandom.current();
      double dVal = 1.6;
      double dVal2 = 0.5;
      double dVal3 = Math.sqrt(f);
      this.value_34 = Math.clamp(this.value_34 - this.value_34 * dVal * f + dVal2 * dVal3 * threadLocalRandom.nextGaussian(), -1.0, 1.0);
      this.value_35 = Math.clamp(this.value_35 - this.value_35 * dVal * f + dVal2 * dVal3 * threadLocalRandom.nextGaussian(), -1.0, 1.0);
   }

   public void update_22() {
      this.amountExtra = this.amountCore = this.amount_9 = this.amount_10 = this.amount_29 = 0.0F;
      this.count_66 = Integer.MIN_VALUE;
      this.flag_15 = false;
   }

   public float[] compute(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity) {
      return this.compute(clientPlayerEntity, livingEntity, clientPlayerEntity.getEyePos(), livingEntity.getBoundingBox());
   }

   public float[] computeAlt(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity, float f) {
      return this.compute(clientPlayerEntity, livingEntity, clientPlayerEntity.getCameraPosVec(f), GuiComponent30.computeBox(livingEntity, f));
   }

   public static Vec3d computeVec3d(Entity entity) {
      Vec3d vec = entity.getEntityPos().subtract(entity.lastX, entity.lastY, entity.lastZ);
      return vec.lengthSquared() > 1.0 ? Vec3d.ZERO : vec;
   }

   public float[] compute(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity, float f) {
      Vec3d vec = clientPlayerEntity.getCameraPosVec(f);
      Box box2 = GuiComponent30.computeBox(livingEntity, f);
      Vec3d vec2 = computeVec3d(livingEntity).subtract(clientPlayerEntity.getVelocity());
      double dVal = 0.3;
      Box box3 = box2.offset(vec2.x * dVal, 0.0, vec2.z * dVal);
      Vec3d vec3 = box3.getCenter();
      double dVal2 = vec3.x - vec.x;
      double dVal3 = vec3.z - vec.z;
      double dVal4 = Math.max(0.001, Math.hypot(dVal2, dVal3));
      double dVal5 = this.value_34 * livingEntity.getWidth() * 0.5 * 0.5 * this.amount_19;
      double dVal6 = vec3.x - dVal3 / dVal4 * dVal5;
      double dVal7 = vec3.z + dVal2 / dVal4 * dVal5;
      double dVal8 = livingEntity.getHeight();
      double dVal9 = this.computeFloat(livingEntity, vec, box3);
      double dVal10 = !clientPlayerEntity.isOnGround() ? 0.7 : (livingEntity.isInSneakingPose() ? 0.8 : 0.85);
      double dVal11 = this.check_18() ? Math.min(dVal9 + 0.05, dVal10) : dVal10;
      double dVal12 = this.check_18() ? Math.min(dVal9 - 0.05, dVal11 - 0.05) : 0.55;
      double dVal13 = this.check_31()
         ? Math.clamp(vec.y + this.value_35 * 0.05 * dVal8, box3.minY + dVal8 * dVal12, box3.minY + dVal8 * dVal11)
         : box3.minY + dVal8 * (0.66 + this.value_35 * 0.16);
      double dVal14 = dVal6 - vec.x;
      double dVal15 = dVal13 - vec.y;
      double dVal16 = dVal7 - vec.z;
      float fVal = Math.hypot(dVal14, dVal16) < 0.001 && MC.player != null ? MC.player.getYaw() : (float)Math.toDegrees(Math.atan2(dVal16, dVal14)) - 90.0F;
      float fVal2 = NetComponent11.computeFloat(dVal15, Math.hypot(dVal14, dVal16));
      return new float[]{fVal, fVal2};
   }

   public float[] compute(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity, float f, float g) {
      float[] fValArr = this.computeAlt(clientPlayerEntity, livingEntity, f);
      float[] fValArr2 = this.compute(clientPlayerEntity, livingEntity, f);
      float fVal = fValArr[0] + this.computeFloatAlt(fValArr2[0] - fValArr[0]) * (1.0F - g);
      float fVal2 = fValArr[1] + (fValArr2[1] - fValArr[1]) * (1.0F - g);
      return new float[]{fVal, fVal2};
   }

   public boolean check_18() {
      return this.ref.getEnum() == SwordBotModule.Mode3.REFMain;
   }

   public float computeFloat(LivingEntity livingEntity, Vec3d vec3d, Box box) {
      if (!this.check_18()) {
         return 0.85F;
      }

      boolean flag2 = !livingEntity.isOnGround();
      if (!flag2 && this.flag_49) {
         this.count_174 = 0;
      }

      this.flag_49 = flag2;
      if (this.count_76 != this.count_175) {
         if (this.count_175 != -1 && this.count_76 != -1 && !flag2) {
            this.count_174 = (this.count_174 + 1) % AMOUNTARRAY.length;
         }

         this.count_175 = this.count_76;
      }

      Vec3d vec = box.getCenter();
      float fVal = NetComponent11.computeFloat(
         vec3d.y - box.minY, Math.hypot(vec.x - vec3d.x, vec.z - vec3d.z), AMOUNTARRAY[this.count_174], livingEntity.getHeight(), flag2 ? 0.45 : 0.3
      );
      if (this.count_119 >= 1) {
         fVal = Math.max(fVal, 0.78F);
      }

      long longVal2 = System.nanoTime();
      float fVal2 = this.longValExtra == 0L ? 1.0F : Math.min(0.1F, (float)(longVal2 - this.longValExtra) * 1.0E-9F);
      this.longValExtra = longVal2;
      this.amount_45 = this.amount_45 + (fVal - this.amount_45) * Math.min(1.0F, fVal2 * 9.0F);
      return this.amount_45;
   }

   public float[] compute(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity, Vec3d vec3d, Box box) {
      Vec3d vec = computeVec3d(livingEntity).subtract(clientPlayerEntity.getVelocity());
      Box box2 = box.offset(vec.x * 0.3, 0.0, vec.z * 0.3);
      double dVal = NetComponent11.computeDouble(vec3d.x, box2.minX + 0.05, box2.maxX - 0.05);
      double dVal2 = this.computeFloat(livingEntity, vec3d, box2);
      double dVal3 = livingEntity.getHeight();
      double dVal4 = this.check_18()
         ? NetComponent11.computeDouble(vec3d.y, box2.minY + dVal3 * (dVal2 - 0.05), Math.min(box2.maxY - 0.12, box2.minY + dVal3 * (dVal2 + 0.05)))
         : NetComponent11.computeDouble(vec3d.y, box2.minY + dVal3 * 0.45, box2.maxY - 0.12);
      double dVal5 = NetComponent11.computeDouble(vec3d.z, box2.minZ + 0.05, box2.maxZ - 0.05);
      double dVal6 = dVal - vec3d.x;
      double dVal7 = dVal4 - vec3d.y;
      double dVal8 = dVal5 - vec3d.z;
      float fVal = Math.hypot(dVal6, dVal8) < 0.001 ? clientPlayerEntity.getYaw() : (float)Math.toDegrees(Math.atan2(dVal8, dVal6)) - 90.0F;
      float fVal2 = NetComponent11.computeFloat(dVal7, Math.hypot(dVal6, dVal8));
      return new float[]{fVal, fVal2};
   }

   public LivingEntity computeLivingEntityAlt(ClientPlayerEntity clientPlayerEntity) {
      Entity entity3 = GuiComponent23.getEntity();
      LivingEntity living = this.computeLivingEntity(clientPlayerEntity);
      if (living == null
         || living == entity3
         || this.count_70 - this.count_78 > 20
         || AntiBotModule.matches(living)
         || !this.matchesNext(clientPlayerEntity, living, 4.0)
         || entity3 instanceof LivingEntity living2
            && !(this.computeDouble(clientPlayerEntity, (Entity)living2) > 6.0)
            && (living != this.livingEntity || this.count_82 < 2)) {
         if (!this.checkSub()
            && entity3 instanceof LivingEntity living3
            && NetComponent11.matchesAlt(this.count_56 - this.count_14, this.count_55 - this.count_15, this.count_70 - this.count_13)) {
            for (LivingEntity living4 : GuiComponent9.getList()) {
               if (living4 != living3 && living4 instanceof PlayerEntity && this.matchesNext(clientPlayerEntity, living4, 8.0)) {
                  this.count_13 = this.count_70;
                  this.count_14 = this.count_56;
                  this.count_15 = this.count_55;
                  GuiComponent23.apply(living4);
                  this.ref_70.apply("swaps", 1);
                  return living4;
               }
            }
         }

         if (!this.checkSub() && entity3 instanceof LivingEntity living5 && living5.isAlive()) {
            LivingEntity living6 = this.computeLivingEntity(clientPlayerEntity, living5);
            if (living6 != null) {
               GuiComponent23.apply(living6);
               this.ref_70.apply("backstabs", 1);
               return living6;
            }
         }

         if (entity3 instanceof LivingEntity living7 && this.matchesNext(clientPlayerEntity, living7, this.computeDouble(clientPlayerEntity))) {
            this.count_162 = -1;
            return living7;
         } else if (entity3 instanceof LivingEntity living8
            && this.checkEx()
            && this.matchesAlt(clientPlayerEntity, living8, this.computeDouble(clientPlayerEntity), false)) {
            this.count_162 = -1;
            return living8;
         } else {
            if (entity3 instanceof LivingEntity living9 && this.matchesAlt(clientPlayerEntity, living9, this.computeDouble(clientPlayerEntity) + 16.0, false)) {
               if (this.count_162 < 0) {
                  this.count_162 = this.count_70;
               }

               if (this.count_70 - this.count_162 < 40) {
                  return living9;
               }
            }

            double dVal = this.computeDoubleAlt(clientPlayerEntity);
            LivingEntity living10 = null;
            double dVal2 = Double.MAX_VALUE;
            float fVal = this.computeFloatAlt(clientPlayerEntity);
            boolean flag2 = !clientPlayerEntity.isOnGround() && clientPlayerEntity.fallDistance > 0.0 && fVal >= 0.92F;
            boolean flag3 = clientPlayerEntity.getMainHandStack().isIn(ItemTags.AXES) || this.getIntAux() != -1;
            PlayerInventory playerInventory2 = clientPlayerEntity.getInventory();
            boolean flag4 = this.ref_47.getBoolean()
                  && (NetComponent2.computeInt(playerInventory2, Items.LAVA_BUCKET) != -1 || NetComponent2.computeInt(playerInventory2, Items.COBWEB) != -1)
               || this.ref_43.getBoolean() && this.computeIntAlt(clientPlayerEntity) != -1
               || this.ref_42.getBoolean() && NetComponent2.computeInt(playerInventory2, Items.FISHING_ROD) != -1;

            for (LivingEntity living11 : GuiComponent9.getList()) {
               if (this.matchesNext(clientPlayerEntity, living11, dVal) && !AntiBotModule.matches(living11)) {
                  double dVal3 = this.computeDouble(clientPlayerEntity, (Entity)living11);
                  float[] fValArr = this.compute(clientPlayerEntity, living11);
                  double dVal4 = Math.hypot(this.computeFloatAlt(fValArr[0] - clientPlayerEntity.getYaw()), fValArr[1] - clientPlayerEntity.getPitch());
                  double dVal5 = living11.getHealth() + living11.getAbsorptionAmount();
                  double dVal6 = dVal3 + dVal4 * 0.03 + dVal5 * 0.125;
                  if (!living11.isOnGround() || living11.hurtTime == 0 && flag2) {
                     dVal6 -= 0.65;
                  }

                  dVal6 += Math.max(-0.2 * Math.max(0.0, 20.0 - computeFloat(living11)), -2.5);
                  if (!flag3 && living11 instanceof PlayerEntity player2 && this.matches(player2) && !this.matches(clientPlayerEntity, player2)) {
                     dVal6 += 1.75;
                  }

                  if (!flag4 && MC.world != null && NetComponent7.matches(MC.world.getBlockState(living11.getBlockPos()))) {
                     dVal6 += 2.0;
                  }

                  if (dVal6 < dVal2) {
                     dVal2 = dVal6;
                     living10 = living11;
                  }
               }
            }

            if (living10 != null) {
               GuiComponent23.apply(living10);
            }

            return living10;
         }
      } else {
         GuiComponent23.apply(living);
         return living;
      }
   }

   public boolean matchesNext(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity, double d) {
      return this.matchesAlt(clientPlayerEntity, livingEntity, d, true);
   }

   public boolean checkEx() {
      return this.ref_27.getBoolean() && NetApi.get() != null;
   }

   public boolean matchesAlt(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity, double d, boolean bl) {
      if (livingEntity.isRemoved() || livingEntity.deathTime > 0 || livingEntity == clientPlayerEntity || livingEntity == MC.getCameraEntity()) {
         return false;
      }

      if (!(livingEntity instanceof PlayerEntity) && !this.ref_32.getBoolean() && !(livingEntity instanceof ZombieEntity)) {
         return false;
      }

      if (livingEntity instanceof PlayerEntity player2) {
         if (player2.isCreative() || player2.isSpectator()) {
            return false;
         }

         if (RefComponent.REF.matches(player2.getGameProfile().name())) {
            return false;
         }

         TeamsModule teamsModule = RegistryComponent.REF.compute(TeamsModule.class);
         if (teamsModule != null && teamsModule.check_36() && teamsModule.matches(player2)) {
            return false;
         }
      }

      return this.computeDouble(clientPlayerEntity, (Entity)livingEntity) <= d && (!bl || clientPlayerEntity.canSee(livingEntity));
   }

   public boolean matches(ClientPlayerEntity clientPlayerEntity, Entity entity) {
      if (entity != null && entity != clientPlayerEntity && entity.isAlive()) {
         if (this.computeDouble(clientPlayerEntity, entity) > this.value_22) {
            return false;
         }

         if (RefComponent.REF.matches(entity.getNameForScoreboard())) {
            return false;
         }

         if (entity instanceof LivingEntity living) {
            if (AntiBotModule.matches(living)) {
               return false;
            }

            TeamsModule teamsModule = RegistryComponent.REF.compute(TeamsModule.class);
            if (teamsModule != null && teamsModule.check_36() && teamsModule.matches(living)) {
               return false;
            }
         }

         return entity instanceof PlayerEntity || entity instanceof ZombieEntity || this.ref_32.getBoolean() && entity instanceof LivingEntity;
      } else {
         return false;
      }
   }

   public void apply(String string, float f, float g) {
      long longVal2 = System.currentTimeMillis();
      if (longVal2 - this.longValCore >= 1000L) {
         this.longValCore = longVal2;
         StackTraceElement[] stackTraceElementArr = new Throwable().getStackTrace();
         DebugModule.applyAlt(
            "SwordBot dropped a camera turn ("
               + string
               + "): step yaw "
               + f
               + " pitch "
               + g
               + ", mode "
               + this.ref.getEnum()
               + ", from line "
               + (stackTraceElementArr.length > 2 ? stackTraceElementArr[2].getLineNumber() : -1)
         );
      }
   }

   public void apply(ClientPlayerEntity clientPlayerEntity, float f, float g) {
      if (!Float.isFinite(f + g + this.amountMain + this.amountSub)) {
         this.apply("not a number", f, g);
         this.amountMain = this.amountSub = 0.0F;
      } else {
         float fVal = Math.clamp(clientPlayerEntity.getPitch() + g + this.amountSub, -90.0F, 90.0F);
         if (Math.abs(fVal) > 75.0F && Math.abs(g) > 20.0F) {
            Entity entity3 = GuiComponent23.getEntity();
            float fVal2 = entity3 == null
               ? 0.0F
               : NetComponent11.computeFloat(
                  entity3.getY() + entity3.getHeight() * 0.5 - clientPlayerEntity.getEyeY(),
                  Math.hypot(entity3.getX() - clientPlayerEntity.getX(), entity3.getZ() - clientPlayerEntity.getZ())
               );
            if (entity3 == null || Math.abs(fVal2 - fVal) > 25.0F) {
               this.apply("pitch to " + fVal + " when the target is at " + fVal2, f, g);
               this.amountSub = 0.0F;
               g = 0.0F;
            }
         }

         float fVal3 = ((Double)MC.options.getMouseSensitivity().getValue()).floatValue() * 0.6F + 0.2F;
         float fVal4 = fVal3 * fVal3 * fVal3 * 1.2F;
         float fVal5 = f + this.amountMain;
         float fVal6 = g + this.amountSub;
         long longVal2 = Math.round(fVal5 / fVal4);
         long longVal3 = Math.round(fVal6 / fVal4);
         float fVal7 = (float)longVal2 * fVal4;
         float fVal8 = (float)longVal3 * fVal4;
         this.amountMain = fVal5 - fVal7;
         this.amountSub = fVal6 - fVal8;
         if (longVal2 != 0L) {
            clientPlayerEntity.setYaw(clientPlayerEntity.getYaw() + fVal7);
         }

         if (longVal3 != 0L) {
            clientPlayerEntity.setPitch(Math.clamp(clientPlayerEntity.getPitch() + fVal8, -90.0F, 90.0F));
         }

         this.amountNext = clientPlayerEntity.getYaw();
      }
   }

   public void applyAlt(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity, double d) {
      boolean flag2 = this.computeDouble(clientPlayerEntity, livingEntity) < -0.03;
      if (this.ref_34.getBoolean() && this.ref_68 == SwordBotModule.Mode.REFAlt && !(d <= (flag2 ? 3.2 : 4.7)) && !this.check()) {
         if (this.count_70 >= this.count_37 && this.count_70 >= this.count_11) {
            MC.options.forwardKey.setPressed(true);
            MC.options.sprintKey.setPressed(true);
            if (!this.checkSub()) {
               this.updateCore();
            }

            if (clientPlayerEntity.isOnGround() && !clientPlayerEntity.isTouchingWater() && !this.flag_34) {
               float[] fValArr = this.compute(clientPlayerEntity, livingEntity);
               if (!(Math.abs(this.computeFloatAlt(fValArr[0] - clientPlayerEntity.getYaw())) > 25.0F)) {
                  double dVal = Math.hypot(clientPlayerEntity.getVelocity().x, clientPlayerEntity.getVelocity().z);
                  if (!(dVal < 0.18) && this.matches(clientPlayerEntity, 4.0)) {
                     this.update_17();
                  }
               }
            }
         }
      }
   }

   public void apply(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity, double d) {
      if (this.ref_71 == SwordBotModule.Mode2.REFExtra) {
         if (!this.check_13() && !this.check()) {
            MC.options.forwardKey.setPressed(false);
            MC.options.sprintKey.setPressed(false);
            MC.options.backKey.setPressed(d < 7.0);
            if (this.count_70 >= this.count_164) {
               this.count_163 = -this.count_163;
               this.count_164 = this.count_70 + 10 + ThreadLocalRandom.current().nextInt(12);
            }

            if (!this.checkExt() && !this.check_16()) {
               MC.options.leftKey.setPressed(this.count_163 > 0);
               MC.options.rightKey.setPressed(this.count_163 < 0);
            }
         }
      } else if (this.ref_71 != SwordBotModule.Mode2.REFAlt && this.ref_71 != SwordBotModule.Mode2.REFNext) {
         this.applyAlt(clientPlayerEntity, livingEntity, d);
      } else if (!this.check_13()) {
         MC.options.forwardKey.setPressed(false);
         MC.options.sprintKey.setPressed(false);
         MC.options.backKey.setPressed(d < 6.0);
      }
   }

   public void applyEx(ClientPlayerEntity clientPlayerEntity) {
      if (this.ref_36.getBoolean() && MC.world != null) {
         if (clientPlayerEntity.isInLava()) {
            this.update_17();
         } else {
            Vec3d vec = clientPlayerEntity.getEntityPos();
            if (!clientPlayerEntity.isOnGround()) {
               this.applyAlt(clientPlayerEntity, vec);
            } else {
               Vec3d vec2 = this.computeVec3d(clientPlayerEntity);
               if (vec2 != null) {
                  NetComponent7.Entry mapEntry = NetComponent7.compute(MC.world, vec, vec2, clientPlayerEntity.isSprinting() ? 2.0 : 1.0);
                  if (mapEntry != null) {
                     switch (mapEntry.refAlt()) {
                        case REFAlt:
                           if (mapEntry.valueAlt() <= 1.0 && !this.flag_34) {
                              this.update_17();
                           }

                           return;
                        case REFSub:
                        case REFExtra:
                           if (this.matches(clientPlayerEntity, vec, vec2, mapEntry.valueAlt())) {
                              if (mapEntry.valueAlt() <= 1.0) {
                                 this.update_17();
                              }

                              return;
                           }
                        case REFMain:
                           if (mapEntry.valueAlt() > 1.0 && !clientPlayerEntity.isSprinting()) {
                              return;
                           } else {
                              this.flag_38 = true;
                              if (this.matches(clientPlayerEntity, vec, vec2)) {
                                 return;
                              }

                              MC.options.forwardKey.setPressed(false);
                              MC.options.sprintKey.setPressed(false);
                              this.updateCore();
                              if (mapEntry.valueAlt() <= 0.5) {
                                 MC.options.backKey.setPressed(true);
                              }

                              return;
                           }
                     }
                  }
               }
            }
         }
      }
   }

   public boolean matches(ClientPlayerEntity clientPlayerEntity, Vec3d vec3d, Vec3d vec3d2) {
      int[][] numArr = new int[][]{{1, 1}, {1, -1}, {0, 1}, {0, -1}, {-1, 1}, {-1, -1}};
      int[] numArr2 = null;
      double dVal = -0.2;

      for (int[] numArr3 : numArr) {
         Vec3d vec = computeVec3d(clientPlayerEntity, numArr3[0], numArr3[1]);
         double dVal2 = vec.dotProduct(vec3d2);
         if (!(dVal2 <= dVal)) {
            NetComponent7.Entry mapEntry = NetComponent7.compute(MC.world, vec3d, vec, 1.5);
            if (mapEntry == null || !NetComponent7.matches(mapEntry.refAlt()) && mapEntry.refAlt() != NetComponent7.Mode.REFNext) {
               numArr2 = numArr3;
               dVal = dVal2;
            }
         }
      }

      if (numArr2 == null) {
         return false;
      }

      boolean flag2 = MC.options.sprintKey.isPressed();
      MC.options.forwardKey.setPressed(numArr2[0] > 0);
      MC.options.backKey.setPressed(numArr2[0] < 0);
      MC.options.leftKey.setPressed(numArr2[1] > 0);
      MC.options.rightKey.setPressed(numArr2[1] < 0);
      MC.options.sprintKey.setPressed(flag2 && numArr2[0] > 0);
      return true;
   }

   public void applyAlt(ClientPlayerEntity clientPlayerEntity, Vec3d vec3d) {
      Vec3d vec = clientPlayerEntity.getVelocity();
      double dVal = Math.hypot(vec.x, vec.z);
      if (!(dVal < 0.05)) {
         Vec3d vec2 = new Vec3d(vec.x / dVal, 0.0, vec.z / dVal);
         double dVal2 = Math.min(vec3d.y, vec3d.y + vec.y * 4.0);
         NetComponent7.Entry mapEntry = NetComponent7.compute(MC.world, new Vec3d(vec3d.x, dVal2, vec3d.z), vec2, Math.clamp(dVal * 6.0, 0.5, 2.0));
         if (mapEntry != null && mapEntry.refAlt() == NetComponent7.Mode.REFMain) {
            this.flag_38 = true;
            Vec3d vec3 = computeVec3d(clientPlayerEntity, 1, 0);
            Vec3d vec4 = computeVec3d(clientPlayerEntity, 0, 1);
            double dVal3 = vec2.dotProduct(vec3);
            double dVal4 = vec2.dotProduct(vec4);
            MC.options.sprintKey.setPressed(false);
            MC.options.forwardKey.setPressed(dVal3 < -0.3);
            MC.options.backKey.setPressed(dVal3 > 0.3);
            MC.options.leftKey.setPressed(dVal4 < -0.3);
            MC.options.rightKey.setPressed(dVal4 > 0.3);
         }
      }
   }

   public static Vec3d computeVec3d(ClientPlayerEntity clientPlayerEntity, int i, int j) {
      double dVal = Math.toRadians(clientPlayerEntity.getYaw());
      double dVal2 = -Math.sin(dVal) * i + Math.cos(dVal) * j;
      double dVal3 = Math.cos(dVal) * i + Math.sin(dVal) * j;
      double dVal4 = Math.hypot(dVal2, dVal3);
      return new Vec3d(dVal2 / dVal4, 0.0, dVal3 / dVal4);
   }

   public void apply(boolean bl) {
      boolean flag2 = bl || this.flag_38;
      this.flag_38 = false;
      KeyBinding[] keyBindingArr = new KeyBinding[]{MC.options.forwardKey, MC.options.backKey, MC.options.leftKey, MC.options.rightKey};
      boolean[] flagArr = new boolean[]{this.check_13(), this.check(), this.checkExt(), this.check_16()};

      for (int num = 0; num < 4; num++) {
         boolean flag3 = keyBindingArr[num].isPressed();
         if (flag3 != this.flagArray[num]) {
            if (!flag2 && !flagArr[num] && this.count_70 - this.countArrayExtra[num] < this.count_128) {
               keyBindingArr[num].setPressed(this.flagArray[num]);
            } else {
               this.flagArray[num] = flag3;
               this.countArrayExtra[num] = flag2 ? -1073741824 : this.count_70;
               if (!flag2) {
                  this.count_128 = 2 + ThreadLocalRandom.current().nextInt(2);
               }
            }
         }
      }

      if (!MC.options.forwardKey.isPressed()) {
         MC.options.sprintKey.setPressed(false);
      }
   }

   public boolean matches(ClientPlayerEntity clientPlayerEntity, Vec3d vec3d, Vec3d vec3d2, double d) {
      if (clientPlayerEntity.isSprinting() && NetComponent7.matches(MC.world, vec3d)) {
         for (double dVal = d + 0.5; dVal <= 3.0; dVal += 0.5) {
            NetComponent7.Mode mode = NetComponent7.compute(MC.world, vec3d.x + vec3d2.x * dVal, vec3d.y, vec3d.z + vec3d2.z * dVal);
            if (mode == NetComponent7.Mode.REF) {
               return NetComponent7.matches(MC.world, vec3d, vec3d2, dVal, dVal + 1.0);
            }

            if (mode == NetComponent7.Mode.REFNext || mode == NetComponent7.Mode.REFAlt) {
               return false;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public boolean matches(ClientPlayerEntity clientPlayerEntity, double d) {
      if (this.ref_36.getBoolean() && MC.world != null) {
         double dVal = Math.toRadians(clientPlayerEntity.getYaw());
         Vec3d vec = new Vec3d(-Math.sin(dVal), 0.0, Math.cos(dVal));
         return NetComponent7.matches(MC.world, clientPlayerEntity.getEntityPos())
            && NetComponent7.matches(MC.world, clientPlayerEntity.getEntityPos(), vec, 0.5, d);
      } else {
         return true;
      }
   }

   public boolean matches(ClientPlayerEntity clientPlayerEntity, int i) {
      if (MC.world == null) {
         return false;
      }

      double dVal = Math.toRadians(clientPlayerEntity.getYaw());
      double dVal2 = i < 0 ? 1.0 : -1.0;
      Vec3d vec = new Vec3d(Math.cos(dVal) * dVal2, 0.0, Math.sin(dVal) * dVal2);
      NetComponent7.Entry mapEntry = NetComponent7.compute(MC.world, clientPlayerEntity.getEntityPos(), vec, 1.0);
      return mapEntry != null && NetComponent7.matches(mapEntry.refAlt());
   }

   public Vec3d computeVec3d(ClientPlayerEntity clientPlayerEntity) {
      int num = (MC.options.forwardKey.isPressed() ? 1 : 0) - (MC.options.backKey.isPressed() ? 1 : 0);
      int num2 = (MC.options.leftKey.isPressed() ? 1 : 0) - (MC.options.rightKey.isPressed() ? 1 : 0);
      return num == 0 && num2 == 0 ? null : computeVec3d(clientPlayerEntity, num, num2);
   }

   public void update_17() {
      MC.options.jumpKey.setPressed(true);
      this.flag_34 = true;
   }

   public boolean matches(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity, double d, float f) {
      boolean flag2 = this.ref_49.getBoolean()
         && clientPlayerEntity.getOffHandStack().isOf(Items.SHIELD)
         && !clientPlayerEntity.getItemCooldownManager().isCoolingDown(clientPlayerEntity.getOffHandStack())
         && (!clientPlayerEntity.isUsingItem() || this.flag_44);
      boolean flag3 = (clientPlayerEntity.getMainHandStack().isIn(ItemTags.SWORDS) || clientPlayerEntity.getMainHandStack().isIn(ItemTags.AXES))
         && d <= 4.5
         && (
            f < 0.8F
                  && NetComponent11.matches(
                     this.count_87 < 0
                        ? 0.0
                        : Math.max(
                           0.0,
                           (this.valueCore > 0.0 ? this.valueCore : clientPlayerEntity.getAttackCooldownProgressPerTick()) - (this.count_70 - this.count_87)
                        ),
                     (0.8F - f) * clientPlayerEntity.getAttackCooldownProgressPerTick(),
                     this.flag_44 ? Math.max(0, 5 - (this.count_70 - this.count_18)) : Math.min(40, Math.max(0, this.count_147 - this.count_146)) + 5
                  )
               || NetComponent11.matches(this.count_17, this.flag_44 ? this.count_70 - this.count_18 : 0, GlComponent5.matches(livingEntity))
         )
         && NetComponent11.matchesAlt(this.count_70 - this.count_78, d)
         && !(livingEntity instanceof PlayerEntity player2 && this.matches(player2) && !this.matches(clientPlayerEntity, player2))
         && Math.abs(this.computeFloat(clientPlayerEntity, livingEntity)) < 40.0F;
      boolean flag4 = flag2 && (flag3 || d > 4.5 && this.matchesCore(clientPlayerEntity, livingEntity));
      if (!flag4) {
         this.flag_32 = false;
         this.count_146 = 0;
         this.count_147 = 2 + ThreadLocalRandom.current().nextInt(3);
         if (this.flag_44) {
            if (this.count_17 >= 2 && GlComponent5.matches(livingEntity) && clientPlayerEntity.isOnGround() && d <= 3.5) {
               this.update_17();
               this.ref_70.apply("shieldCrits", 1);
            }

            this.update_26();
            return true;
         } else {
            return false;
         }
      } else {
         if (this.check_27() && !this.flag_32) {
            this.flag_32 = true;
            this.count_147 = this.getIntExtra();
            if (this.ref_69.matches(4, this.ref_17.getDoubleMain())) {
               this.count_147 = this.ref_69.matches(50.0) ? Integer.MAX_VALUE : this.count_147 + this.ref_69.computeInt(2, 4);
            }
         }

         if (!this.check_27() && this.check_18() && !this.flag_32) {
            this.flag_32 = true;
            this.count_147 = Math.max(this.count_147, this.getIntAlt());
         }

         if (!this.flag_44 && ++this.count_146 >= this.count_147) {
            GuiComponent7.update();
            this.applyAlt(true);
            this.flag_44 = true;
            this.count_18 = this.count_70;
         }

         return this.flag_44;
      }
   }

   public boolean matchesCore(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity) {
      if (livingEntity.isUsingItem()
         && livingEntity.getActiveItem().isOf(Items.BOW)
         && livingEntity.getItemUseTime() >= 6
         && Math.abs(this.computeFloat(clientPlayerEntity, livingEntity)) < 20.0F) {
         return true;
      }

      Vec3d vec = clientPlayerEntity.getBoundingBox().getCenter();

      for (Entity entity3 : MC.world.getEntities()) {
         if (entity3.getType() == GlComponent9.getEntityTypeMain() || entity3.getType() == GlComponent9.getEntityTypeAlt()) {
            Vec3d vec2 = entity3.getVelocity();
            double dVal = vec2.lengthSquared();
            if (!(dVal < 0.25) && !(entity3.squaredDistanceTo(clientPlayerEntity) > 900.0)) {
               Vec3d vec3 = vec.subtract(entity3.getEntityPos());
               double dVal2 = vec3.dotProduct(vec2) / dVal;
               if (!(dVal2 < 0.0) && !(dVal2 > 25.0) && vec3.subtract(vec2.multiply(dVal2)).length() < 1.5) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   public void update_26() {
      if (this.flag_44) {
         this.flag_44 = false;
         this.count_19 = this.count_70;
         this.applyAlt(false);
      }
   }

   public float computeFloat(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity) {
      Vec3d vec = clientPlayerEntity.getEntityPos().subtract(livingEntity.getEntityPos());
      float fVal = (float)Math.toDegrees(Math.atan2(vec.z, vec.x)) - 90.0F;
      return this.computeFloatAlt(fVal - livingEntity.getYaw());
   }

   public double computeDoubleAlt(ClientPlayerEntity clientPlayerEntity) {
      double dVal = this.refNext.getDoubleMain();
      if (this.ref_42.getBoolean() && NetComponent2.computeInt(clientPlayerEntity.getInventory(), Items.FISHING_ROD) != -1) {
         dVal = Math.max(dVal, 7.0);
      }

      if (this.ref_43.getBoolean() && this.computeIntAlt(clientPlayerEntity) != -1) {
         dVal = Math.max(dVal, this.ref_44.getDoubleMain());
      }

      return dVal;
   }

   public double computeDouble(ClientPlayerEntity clientPlayerEntity) {
      double dVal = this.computeDoubleAlt(clientPlayerEntity) + 8.0;
      return this.ref_34.getBoolean() ? Math.max(dVal, this.ref_35.getDoubleMain()) : dVal;
   }

   public int computeIntAlt(ClientPlayerEntity clientPlayerEntity) {
      int num = NetComponent2.computeInt(clientPlayerEntity.getInventory(), Items.BOW);
      return num != -1 && !clientPlayerEntity.getProjectileType(clientPlayerEntity.getInventory().getStack(num)).isEmpty() ? num : -1;
   }

   public boolean matchesNext(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity) {
      if (this.count_134 > 0) {
         this.count_134--;
      }

      if (this.count_135 > 0) {
         this.count_135--;
      }

      if (this.count_137 > 0) {
         this.count_137--;
      }

      if (this.count_139 > 0) {
         this.count_139--;
      }

      if (this.count_143 > 0) {
         this.count_143--;
      }

      if (livingEntity != null && livingEntity.getId() != this.count_141) {
         this.count_141 = livingEntity.getId();
         this.count_140 = 0;
      }

      if ((this.ref_71 == SwordBotModule.Mode2.REFAlt || this.ref_71 == SwordBotModule.Mode2.REFNext)
         && livingEntity != null
         && this.matchesSub(clientPlayerEntity, livingEntity, this.computeDouble(clientPlayerEntity, (Entity)livingEntity))
         && this.computeInt(clientPlayerEntity) != -1
         && this.computeVec3d(clientPlayerEntity, livingEntity) != null) {
         this.update_25();
         this.count_134 = 0;
      }

      double dVal = livingEntity != null ? this.computeDouble(clientPlayerEntity, (Entity)livingEntity) : Double.MAX_VALUE;
      if (this.count_161 > this.count_70 && (dVal > 6.0 || this.count_70 - this.count_78 > 30)) {
         this.count_161 = 0;
      }

      boolean flag2 = this.matches(clientPlayerEntity) && !this.matchesCore(clientPlayerEntity, livingEntity, dVal);
      if (flag2 && (this.ref_71 == SwordBotModule.Mode2.REFExtra || this.ref_71 == SwordBotModule.Mode2.REFSub)) {
         this.update_25();
         this.count_134 = 0;
      }

      boolean flag3 = this.flag_39 && this.count_129 - this.count_130 >= 16;
      if (this.ref_71 == SwordBotModule.Mode2.REFAlt && this.item == Items.GOLDEN_APPLE && !flag3 && this.matchesAux(clientPlayerEntity, livingEntity, dVal)) {
         this.update_25();
         this.count_134 = 0;
         this.count_161 = this.count_70 + 40;
      }

      if (this.ref_45.getBoolean() && livingEntity != null) {
         this.apply(clientPlayerEntity, livingEntity);
      }

      if (this.ref_71 == SwordBotModule.Mode2.REF) {
         boolean flag4 = clientPlayerEntity.isUsingItem() && !this.flag_44;
         if (this.count_134 > 0 && !flag2 || this.count_114 > 0 || flag4 || !this.matches(clientPlayerEntity, livingEntity)) {
            return false;
         }
      }

      this.count_129++;
      this.applyNext(clientPlayerEntity, livingEntity);
      return this.ref_71 != SwordBotModule.Mode2.REF;
   }

   public boolean matches(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity) {
      PlayerInventory playerInventory2 = clientPlayerEntity.getInventory();
      float fVal = clientPlayerEntity.getHealth();
      double dVal = livingEntity != null ? this.computeDouble(clientPlayerEntity, (Entity)livingEntity) : Double.MAX_VALUE;
      boolean flag2 = dVal <= this.refNext.getDoubleMain();
      boolean flag3 = this.matchesCore(clientPlayerEntity, livingEntity, dVal);
      if (this.ref_48.getBoolean() && this.matches(clientPlayerEntity, playerInventory2)) {
         return true;
      }

      if (this.blockPosAlt != null && MC.world != null && this.matches(clientPlayerEntity, playerInventory2, livingEntity)) {
         return true;
      }

      boolean flag4 = livingEntity != null
         && dVal > 12.0
         && this.computeDouble(clientPlayerEntity, livingEntity) < 0.1
         && this.count_70 - this.count_78 > 40
         && NetComponent11.matches(computeFloatAlt(clientPlayerEntity))
         && NetComponent2.computeInt(playerInventory2, Items.EXPERIENCE_BOTTLE) != -1;
      if (!this.checkSub() && !GuiComponent18.matches(MC) && this.matches(clientPlayerEntity, flag4)) {
         return false;
      }

      int num;
      if (this.ref_47.getBoolean()
         && MC.world != null
         && livingEntity != null
         && clientPlayerEntity.isOnGround()
         && NetComponent11.matchesAlt(
            this.computeInt(clientPlayerEntity.getBlockPos(), true), !MC.world.getBlockState(clientPlayerEntity.getBlockPos().up(2)).isReplaceable()
         )
         && (num = computeInt(playerInventory2, ItemTags.PICKAXES)) != -1
         && (this.blockPos = this.computeBlockPos(clientPlayerEntity, livingEntity)) != null) {
         this.ref_70.apply("boxBreaks", 1);
         return this.matches(SwordBotModule.Mode2.REF_11, num);
      }

      if (this.ref_39.getBoolean()) {
         if ((clientPlayerEntity.isOnFire() || clientPlayerEntity.isInLava())
            && matches(clientPlayerEntity, StatusEffects.FIRE_RESISTANCE)
            && (num = NetComponent2.computeInt(playerInventory2, StatusEffects.FIRE_RESISTANCE)) != -1) {
            return this.matches(playerInventory2, num);
         }

         if ((fVal <= this.ref_40.getDoubleMain() || NetComponent11.matches(this.count_70 - this.count_22, fVal, clientPlayerEntity.getMaxHealth()))
            && (num = NetComponent2.computeInt(playerInventory2, StatusEffects.INSTANT_HEALTH)) != -1) {
            if (fVal <= this.ref_40.getDoubleMain()) {
               this.count_22 = this.count_70;
            } else {
               this.ref_70.apply("doublePots", 1);
            }

            return this.matches(playerInventory2, num);
         }
      }

      boolean flag5 = !matches(clientPlayerEntity, StatusEffects.REGENERATION);
      if (livingEntity != null && this.matchesSub(clientPlayerEntity, livingEntity, dVal) && (num = this.computeInt(clientPlayerEntity)) != -1) {
         Vec3d vec = this.computeVec3d(clientPlayerEntity, livingEntity);
         if (vec != null) {
            this.vec3d = vec;
            return this.matches(SwordBotModule.Mode2.REFCore, num);
         }
      }

      boolean flag6 = livingEntity != null
         && dVal > 12.0
         && this.computeDouble(clientPlayerEntity, livingEntity) < 0.1
         && this.count_70 - this.count_78 > 40
         && clientPlayerEntity.getAbsorptionAmount() <= 0.0F;
      boolean flag7 = this.ref_37.getBoolean() && flag6 && fVal <= this.ref_38.getDoubleMain() + 4.0;
      if (flag6 && (num = NetComponent2.computeInt(playerInventory2, Items.EXPERIENCE_BOTTLE)) != -1) {
         TeamsModule teamsModule = RegistryComponent.REF.compute(TeamsModule.class);

         for (LivingEntity living : GuiComponent9.getList()) {
            if (living != clientPlayerEntity
               && living instanceof PlayerEntity
               && !(living.distanceTo(clientPlayerEntity) > 4.0F)
               && (RefComponent.REF.matches(living.getNameForScoreboard()) || teamsModule != null && teamsModule.check_36() && teamsModule.matches(living))
               && NetComponent11.matches(computeFloatAlt(clientPlayerEntity), computeFloatAlt(living), playerInventory2.getStack(num).getCount())) {
               float[] fValArr = compute(clientPlayerEntity, living.getEntityPos());
               this.amountAlt = fValArr[0];
               this.amount_44 = fValArr[1];
               this.ref_70.apply("shares", 1);
               return this.matches(SwordBotModule.Mode2.REFMain, num);
            }
         }
      }

      if (flag6 && NetComponent11.matches(computeFloatAlt(clientPlayerEntity)) && (num = NetComponent2.computeInt(playerInventory2, Items.EXPERIENCE_BOTTLE)) != -1) {
         this.amountAlt = Float.NaN;
         this.amount_44 = 86.0F;
         this.ref_70.apply("mends", 1);
         return this.matches(SwordBotModule.Mode2.REFMain, num);
      }

      if (!flag3
         && (this.matches(clientPlayerEntity) || flag7)
         && !NetComponent11.matches(this.count_70 - this.count_21, dVal, fVal)
         && (num = NetComponent2.computeIntAlt(playerInventory2)) != -1) {
         this.count_21 = this.count_70;
         return this.matches(SwordBotModule.Mode2.REFAlt, num);
      }

      if (this.ref_39.getBoolean()
         && !flag3
         && !flag5
         && fVal <= Math.max(this.ref_40.getDoubleMain() + 4.0, this.ref_38.getDoubleMain())
         && (num = NetComponent2.computeInt(playerInventory2, StatusEffects.REGENERATION)) != -1) {
         return this.matches(playerInventory2, num);
      }

      if (this.ref_37.getBoolean() && !flag3 && clientPlayerEntity.getHungerManager().isNotFull()) {
         int num2 = clientPlayerEntity.getHungerManager().getFoodLevel();
         boolean flag8 = fVal <= this.ref_38.getDoubleMain() && !flag5;
         if ((num2 <= 6 || flag8 || num2 <= 16 && dVal > 8.0) && (num = NetComponent2.computeInt(playerInventory2)) != -1) {
            return this.matches(SwordBotModule.Mode2.REFAlt, num);
         }
      }

      if (this.vec3dNext != null) {
         Vec3d vec2 = this.vec3dNext;
         this.vec3dNext = null;
         if (this.count_70 <= this.count_142 && fVal > 6.0F && (num = this.computeInt(clientPlayerEntity)) != -1) {
            this.vec3dAlt = vec2;
            return this.matches(SwordBotModule.Mode2.REFCore, num);
         }
      }

      if (livingEntity == null) {
         return false;
      }

      if (this.ref_39.getBoolean() && (!(dVal < 4.5) || this.count_70 - this.count_78 >= 30)) {
         boolean flag9 = this.ref_34.getBoolean() && dVal > 4.7 && dVal <= this.ref_35.getDoubleMain();
         if ((flag2 || flag9) && matches(clientPlayerEntity, StatusEffects.SPEED) && (num = NetComponent2.computeInt(playerInventory2, StatusEffects.SPEED)) != -1) {
            return this.matches(playerInventory2, num);
         }

         if (flag2 && matches(clientPlayerEntity, StatusEffects.STRENGTH) && (num = NetComponent2.computeInt(playerInventory2, StatusEffects.STRENGTH)) != -1) {
            return this.matches(playerInventory2, num);
         }
      }

      if (this.matches(clientPlayerEntity, playerInventory2, livingEntity, dVal)) {
         return true;
      }

      if (this.ref_45.getBoolean()
         && this.count_139 <= 0
         && dVal >= 12.0
         && dVal <= 40.0
         && fVal > 8.0F
         && (num = NetComponent2.computeInt(playerInventory2, Items.ENDER_PEARL)) != -1
         && !clientPlayerEntity.getItemCooldownManager().isCoolingDown(playerInventory2.getStack(num))) {
         Vec3d vec3 = livingEntity.getEntityPos().subtract(clientPlayerEntity.getEntityPos()).normalize();
         double dVal2 = livingEntity.getEntityPos().subtract(livingEntity.lastX, livingEntity.lastY, livingEntity.lastZ).dotProduct(vec3);
         if ((dVal2 > 0.08 || dVal > this.ref_35.getDoubleMain())
            && livingEntity.isOnGround()
            && !NetComponent7.matches(NetComponent7.compute(MC.world, livingEntity.getX(), livingEntity.getY(), livingEntity.getZ()))) {
            return this.matches(SwordBotModule.Mode2.REFCore, num);
         }
      }

      if (this.check_15()
         && this.ref_45.getBoolean()
         && this.count_139 <= 0
         && dVal >= 10.0
         && dVal <= 40.0
         && livingEntity.isOnGround()
         && (num = this.computeInt(clientPlayerEntity)) != -1) {
         return this.matches(SwordBotModule.Mode2.REFCore, num);
      }

      if (this.ref_43.getBoolean()
         && this.count_137 <= 0
         && !this.check_15()
         && dVal >= 5.5
         && dVal <= this.ref_44.getDoubleMain()
         && this.matchesAlt(clientPlayerEntity, livingEntity, dVal)
         && !this.matchesMain(clientPlayerEntity, livingEntity, dVal)
         && (num = this.computeIntAlt(clientPlayerEntity)) != -1) {
         double dVal3 = this.computeDouble(clientPlayerEntity, livingEntity);
         boolean flag10 = dVal3 < -0.08;
         boolean flag11 = this.count_70 - Math.max(this.count_78, this.count_120) < 60;
         boolean flag12 = this.checkSub() && flag10 && dVal >= 8.0 && dVal <= 14.0;
         if ((!flag11 || dVal > 15.0) && (dVal > 20.0 || dVal3 < 0.12) && (dVal > 14.0 || dVal >= 9.0 && flag10) || flag12) {
            this.count_138 = flag12 ? 9 + ThreadLocalRandom.current().nextInt(4) : 20 + ThreadLocalRandom.current().nextInt(4);
            this.apply(livingEntity);
            return this.matches(SwordBotModule.Mode2.REFExtra, num);
         }
      }

      boolean flag13 = this.checkSub()
         && this.count_78 > this.count_120
         && this.count_79 > this.count_120
         && this.count_70 - this.count_78 < 10
         && dVal >= 3.0
         && dVal <= 4.0
         && this.count_151 <= this.count_120
         && this.computeDouble(clientPlayerEntity, (Entity)livingEntity) > this.value_22;
      if (this.ref_42.getBoolean()
         && !this.check_15()
         && this.count_135 <= 0
         && clientPlayerEntity.fishHook == null
         && (
            flag13
               || dVal >= 3.2
                  && dVal <= (this.matches(dVal) ? (this.checkSub() ? 8.0 : 5.8) : this.computeDouble(this.computeDouble(clientPlayerEntity, livingEntity)))
                  && this.matches(clientPlayerEntity, livingEntity, dVal)
         )
         && (num = NetComponent2.computeInt(playerInventory2, Items.FISHING_ROD)) != -1) {
         this.flag_46 = flag13 || this.matches(dVal);
         if (flag13) {
            this.count_151 = this.count_70;
         }

         this.flag_45 = false;
         this.count_154 = 0;
         this.apply(livingEntity);
         return this.matches(SwordBotModule.Mode2.REFSub, num);
      } else {
         return false;
      }
   }

   public boolean matches(PlayerInventory playerInventory, int i) {
      this.amountAlt = Float.NaN;
      this.amount_44 = 84.0F + ThreadLocalRandom.current().nextFloat() * 5.5F;
      return this.matches(playerInventory.getStack(i).isOf(Items.SPLASH_POTION) ? SwordBotModule.Mode2.REFMain : SwordBotModule.Mode2.REFNext, i);
   }

   public boolean matches(SwordBotModule.Mode2 arg, int i) {
      ClientPlayerEntity player2 = MC.player;
      if (player2 == null) {
         return false;
      }

      this.update_26();
      this.ref_71 = arg;
      this.count_129 = 0;
      this.count_131 = i;
      this.flag_39 = false;
      this.flag_40 = false;
      this.count_130 = 1 + ThreadLocalRandom.current().nextInt(3);
      if (!this.check_27()
         || arg != SwordBotModule.Mode2.REFAlt
            && arg != SwordBotModule.Mode2.REFNext
            && arg != SwordBotModule.Mode2.REFMain
            && arg != SwordBotModule.Mode2.REFSub
            && arg != SwordBotModule.Mode2.REFExtra) {
         if (arg == SwordBotModule.Mode2.REFAlt
            || arg == SwordBotModule.Mode2.REFNext
            || arg == SwordBotModule.Mode2.REFMain
            || arg == SwordBotModule.Mode2.REFSub
            || arg == SwordBotModule.Mode2.REFExtra) {
            this.count_130 = Math.max(this.count_130, this.getIntAlt());
         }
      } else {
         this.count_130 = this.getIntExtra();
         if (arg == SwordBotModule.Mode2.REFExtra) {
            this.count_138 = Math.max(6, this.count_138 + this.ref_69.computeInt(-3, 3));
         }
      }

      ItemStack stack = player2.getInventory().getStack(i);
      this.item = stack.getItem();
      this.count_133 = stack.getCount();
      int num = GuiComponent12.getInt();
      this.count_132 = num == i ? -1 : num;
      if (num != i) {
         GuiComponent12.applyAlt(i);
      }

      return true;
   }

   public void applyNext(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity) {
      ItemStack stack = clientPlayerEntity.getInventory().getStack(this.count_131);
      if (GuiComponent12.getInt() == this.count_131 && (this.flag_39 || stack.isOf(this.item))) {
         switch (this.ref_71) {
            case REFAlt:
            case REFNext:
               if (this.count_129 < this.count_130) {
                  return;
               }

               if (!this.flag_39) {
                  GuiComponent7.update();
                  this.applyAlt(true);
                  this.flag_39 = true;
                  this.count_130 = this.count_129;
                  return;
               }

               boolean flag2 = !stack.isOf(this.item) || stack.getCount() < this.count_133;
               boolean flag3 = !clientPlayerEntity.isUsingItem() && this.count_129 - this.count_130 > 3;
               boolean flag4 = this.ref_71 == SwordBotModule.Mode2.REFAlt
                  && livingEntity != null
                  && clientPlayerEntity.hurtTime == 9
                  && this.count_129 - this.count_130 < 22
                  && this.computeDouble(clientPlayerEntity, (Entity)livingEntity) < 3.5
                  && clientPlayerEntity.getHealth() + clientPlayerEntity.getAbsorptionAmount() > 4.0F;
               if (flag4) {
                  this.count_161 = this.count_70 + 40;
               }

               if (flag2 || flag3 || flag4 || this.count_129 - this.count_130 > 60) {
                  this.update_25();
               }
               break;
            case REFMain:
               InputComponent11.apply(Float.isNaN(this.amountAlt) ? clientPlayerEntity.getYaw() : this.amountAlt, this.amount_44, 7.0F, 20, this);
               if (this.count_129 < this.count_130) {
                  return;
               }

               if (!this.flag_39) {
                  boolean flag5 = InputComponent17.checkAlt() && InputComponent17.getFloat() >= this.amount_44 - 2.0F;
                  if (flag5 || this.count_129 - this.count_130 > 8) {
                     GuiComponent7.update();
                     this.flag_39 = true;
                     this.count_130 = this.count_129;
                  }

                  return;
               }

               if (this.count_129 - this.count_130 >= 1) {
                  this.update_25();
               }
               break;
            case REFSub:
               if (livingEntity == null) {
                  this.update_25();
                  return;
               }

               double dVal = this.computeDouble(clientPlayerEntity, (Entity)livingEntity);
               double dVal2 = this.computeDouble(clientPlayerEntity, livingEntity);
               boolean flag6 = this.flag_45 && clientPlayerEntity.fishHook != null && this.count_129 - this.count_153 <= this.count_150 + 1;
               boolean flag7 = this.flag_46
                  ? dVal < 2.5
                  : dVal < (flag6 ? 2.8 : 3.2)
                     || !flag6 && !this.flag_45 && dVal - Math.max(0.0, dVal2) * 2.0 < 3.0
                     || clientPlayerEntity.hurtTime > 0 && dVal < 5.0;
               boolean flag8 = !Float.isNaN(this.amount_41) && this.amount_41 < -20.0F;
               this.count_136 = Float.isNaN(this.amount_41) && !this.flag_45 ? this.count_136 + 1 : 0;
               boolean flag9 = this.count_136 > 6;
               if (flag7 || dVal > 8.5 || flag8 || flag9) {
                  this.update_25();
                  this.count_136 = 0;
                  if (flag8 || flag9 || dVal > 8.5) {
                     this.count_135 = 30;
                  }

                  return;
               }

               this.apply(clientPlayerEntity, livingEntity, this.checkSub() ? NetComponent12.Mode.REFMain : NetComponent12.Mode.REFNext, 1.0, 0.6, 0.0);
               if (this.flag_45) {
                  boolean flag10 = clientPlayerEntity.fishHook != null && clientPlayerEntity.fishHook.getHookedEntity() == livingEntity;
                  boolean flag11 = livingEntity.hurtTime >= 8 && this.count_129 - this.count_153 >= 1;
                  int num = this.count_129 - this.count_153;
                  if (!flag10 && !flag11) {
                     if (num >= this.count_150 + 1 || clientPlayerEntity.fishHook == null && num > 2) {
                        this.update_25();
                        this.count_135 = this.checkSub() ? 6 : 40;
                     }

                     return;
                  }

                  this.update_25();
                  this.count_135 = this.checkSub() ? 6 : 12;
                  return;
               }

               if (this.count_129 > 8) {
                  this.update_25();
                  this.count_135 = 10;
                  return;
               }

               if (this.count_129 < this.count_130 || clientPlayerEntity.fishHook != null && this.count_129 - this.count_130 < 6) {
                  return;
               }

               int num2 = Math.max(1, this.count_149);
               if (livingEntity.hurtTime > num2) {
                  return;
               }

               if (this.matchesAlt(clientPlayerEntity, livingEntity, false)) {
                  this.count_150 = num2;
                  GuiComponent7.update();
                  this.flag_45 = true;
                  this.count_153 = this.count_129;
                  this.count_154++;
               } else if (Float.isNaN(this.amount_41) && this.count_129 - this.count_130 > 10) {
                  this.update_25();
               }
               break;
            case REFExtra:
               if (livingEntity == null) {
                  this.update_25();
                  return;
               }

               if (this.flag_40) {
                  double dVal3 = this.computeDouble(clientPlayerEntity, (Entity)livingEntity);
                  double dVal4 = this.computeDouble(clientPlayerEntity, livingEntity);
                  boolean flag12 = !this.check_15()
                     && (this.count_70 - this.count_78 >= 60 || dVal3 > 15.0)
                     && (dVal3 >= 14.0 || dVal3 >= 9.0 && dVal4 < -0.08)
                     && dVal3 <= this.ref_44.getDoubleMain()
                     && dVal4 < 0.12
                     && this.matchesAlt(clientPlayerEntity, livingEntity, dVal3)
                     && this.computeIntAlt(clientPlayerEntity) != -1;
                  if (!flag12) {
                     this.update_25();
                     return;
                  }

                  this.apply(clientPlayerEntity, livingEntity, NetComponent12.Mode.REF, NetComponent12.computeDouble(this.count_138), 0.6, 0.0);
                  if (this.count_129 < this.count_130) {
                     return;
                  }

                  this.flag_40 = false;
                  this.flag_39 = false;
                  this.count_130 = this.count_129;
                  this.count_138 = 20 + ThreadLocalRandom.current().nextInt(4);
                  this.apply(livingEntity);
                  return;
               }

               int num3 = this.flag_39 ? clientPlayerEntity.getItemUseTime() : 0;
               this.apply(clientPlayerEntity, livingEntity, NetComponent12.Mode.REF, NetComponent12.computeDouble(Math.max(num3, this.count_138)), 0.6, 0.0);
               if (this.count_129 < this.count_130) {
                  return;
               }

               if (!this.flag_39) {
                  GuiComponent7.update();
                  this.applyAlt(true);
                  this.flag_39 = true;
                  this.count_130 = this.count_129;
                  return;
               }

               if (!clientPlayerEntity.isUsingItem() && this.count_129 - this.count_130 > 3) {
                  this.update_25();
                  return;
               }

               double dVal5 = this.computeDouble(clientPlayerEntity, (Entity)livingEntity);
               int num4 = Math.max(0, num3 - this.count_138);
               float fVal = (float)Math.max(0.35, Math.toDegrees(Math.atan2(livingEntity.getWidth() * 0.35, dVal5)));
               float fVal2 = (float)Math.max(0.35, Math.toDegrees(Math.atan2(livingEntity.getHeight() * 0.3, dVal5)));
               boolean flag13 = livingEntity.hurtTime > this.count_149;
               boolean flag14 = num3 >= this.count_138 && !flag13 && (this.matches(fVal, fVal2) || num4 >= 25 && this.matches(fVal * 2.0F, fVal2 * 2.0F));
               double dVal6 = this.computeDouble(clientPlayerEntity, livingEntity);
               boolean flag15 = livingEntity.getMainHandStack().isOf(Items.FISHING_ROD) || livingEntity.getOffHandStack().isOf(Items.FISHING_ROD);
               boolean flag16 = dVal5 < 4.5
                  || dVal6 > 0.12 && (dVal5 < 9.0 || !this.matchesAlt(clientPlayerEntity, livingEntity, dVal5))
                  || flag15 && dVal5 < 8.5
                  || this.matchesMain(clientPlayerEntity, livingEntity, dVal5);
               if (flag14 || flag16 || num3 >= 70) {
                  this.applyAlt(false);
                  this.flag_40 = true;
                  this.count_130 = this.count_129 + 3 + ThreadLocalRandom.current().nextInt(4);
                  if (flag16) {
                     this.count_130 = Integer.MAX_VALUE;
                  }
               }
               break;
            case REFCore:
               if (livingEntity == null && this.vec3dAlt == null) {
                  this.update_25();
                  return;
               }

               if (!this.flag_39) {
                  if (this.vec3d != null) {
                     this.apply(clientPlayerEntity, this.vec3d);
                  } else if (this.vec3dAlt != null) {
                     this.apply(clientPlayerEntity, this.vec3dAlt);
                  } else {
                     this.apply(clientPlayerEntity, livingEntity, NetComponent12.Mode.REFAlt, 1.0, 0.0, 1.5);
                  }

                  if (this.count_129 < this.count_130) {
                     return;
                  }

                  if (this.matchesMain(clientPlayerEntity, 1.5F)) {
                     GuiComponent7.update();
                     if (this.vec3d != null) {
                        this.count_140++;
                     }

                     this.flag_39 = true;
                     this.count_130 = this.count_129;
                  } else if (this.count_129 - this.count_130 > 12 || Float.isNaN(this.amount_41)) {
                     this.update_25();
                  }

                  return;
               }

               if (this.count_129 - this.count_130 >= 1) {
                  this.update_25();
               }
               break;
            case REFAux:
            case REF_8:
            case REF_9:
            case REF_10:
               this.applyAlt(clientPlayerEntity);
               break;
            case REF_11:
               if (MC.interactionManager != null
                  && MC.world != null
                  && this.blockPos != null
                  && this.count_129 <= 120
                  && !MC.world.getBlockState(this.blockPos).getCollisionShape(MC.world, this.blockPos).isEmpty()) {
                  float[] fValArr = compute(clientPlayerEntity, Vec3d.ofCenter(this.blockPos));
                  InputComponent11.apply(fValArr[0], fValArr[1], 8.5F, 20, this);
                  if (MC.interactionManager.updateBlockBreakingProgress(this.blockPos, Direction.UP)) {
                     GlComponent5.apply(clientPlayerEntity, Hand.MAIN_HAND);
                  }
                  break;
               }

               if (MC.interactionManager != null) {
                  MC.interactionManager.cancelBlockBreaking();
               }

               this.update_25();
               return;
            default:
               this.update_25();
         }
      } else {
         this.update_25();
      }
   }

   public double computeDouble(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity) {
      double dVal = clientPlayerEntity.getX() - livingEntity.getX();
      double dVal2 = clientPlayerEntity.getZ() - livingEntity.getZ();
      double dVal3 = Math.hypot(dVal, dVal2);
      if (dVal3 < 0.001) {
         return 0.0;
      }

      this.applyAlt(livingEntity);
      return (this.value_31 * dVal + this.value_32 * dVal2) / dVal3;
   }

   public double computeDoubleNext(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity) {
      double dVal = livingEntity.getX() - clientPlayerEntity.getX();
      double dVal2 = livingEntity.getZ() - clientPlayerEntity.getZ();
      double dVal3 = Math.hypot(dVal, dVal2);
      if (dVal3 < 0.001) {
         return this.computeDouble(clientPlayerEntity, livingEntity);
      }

      Vec3d vec = clientPlayerEntity.getVelocity();
      double dVal4 = (vec.x * dVal + vec.z * dVal2) / dVal3;
      return this.computeDouble(clientPlayerEntity, livingEntity) + dVal4;
   }

   public int getIntNext() {
      ClientPlayNetworkHandler clientPlayNetworkHandler = MC.getNetworkHandler();
      PlayerListEntry playerListEntry = clientPlayNetworkHandler != null && MC.player != null ? clientPlayNetworkHandler.getPlayerListEntry(MC.player.getUuid()) : null;
      return playerListEntry == null ? 0 : Math.clamp(playerListEntry.getLatency() / 50, 0, 3);
   }

   public boolean check_15() {
      return this.count_70 < this.count_160;
   }

   public void applyNext(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity, double d) {
      boolean flag2 = d > 6.0 && (livingEntity.isUsingItem() && livingEntity.getActiveItem().isOf(Items.BOW) || livingEntity.getMainHandStack().isOf(Items.BOW));
      if (flag2) {
         this.count_158++;
      } else if (this.count_158 > 0 && this.count_70 % 2 == 0) {
         this.count_158--;
      }

      if (clientPlayerEntity.hurtTime == 9 && d > 6.0 && livingEntity.getMainHandStack().isOf(Items.BOW)) {
         this.count_159++;
      }

      boolean flag3 = flag2 && d < 15.0;
      if (livingEntity.getId() != this.count_176 || this.vec3dSub == null || livingEntity.getEntityPos().squaredDistanceTo(this.vec3dSub) > 1.0) {
         this.count_176 = livingEntity.getId();
         this.vec3dSub = livingEntity.getEntityPos();
         this.count_177 = this.count_70;
      }

      boolean flag4 = this.count_70 - this.count_177 > 40 && !livingEntity.isUsingItem() && d > 4.5;
      boolean flag5 = d > 4.5 && computeFloat(livingEntity) <= 5.0F;
      if (!this.check_15() && (flag3 || flag4 || flag5 || this.count_158 > 80 || this.count_159 >= 2)) {
         this.count_160 = this.count_70 + 200;
         this.count_158 = 0;
         this.count_159 = 0;
         if (this.ref_71 == SwordBotModule.Mode2.REFExtra) {
            this.update_25();
         }
      }

      if (this.check_15() && d < 3.5) {
         this.count_160 = 0;
      }
   }

   public void apply(ClientPlayerEntity clientPlayerEntity, double d) {
      if (!(d < 4.5) && !this.check()) {
         MC.options.forwardKey.setPressed(true);
         MC.options.sprintKey.setPressed(true);
         if (this.count_70 >= this.count_164) {
            this.count_163 = -this.count_163;
            this.count_164 = this.count_70 + 6 + ThreadLocalRandom.current().nextInt(7);
         }

         if (!this.checkExt() && !this.check_16()) {
            MC.options.leftKey.setPressed(this.count_163 > 0);
            MC.options.rightKey.setPressed(this.count_163 < 0);
         }
      }
   }

   public boolean matchesMain(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity, double d) {
      return this.ref_34.getBoolean() && !(d > this.ref_35.getDoubleMain()) && !(this.computeDouble(clientPlayerEntity, livingEntity) > -0.03)
         ? computeFloat(livingEntity) <= 8.0F
         : false;
   }

   public static float computeFloat(LivingEntity livingEntity) {
      float fVal = GuiComponent22.computeFloatAlt(livingEntity);
      if (Float.isNaN(fVal)) {
         fVal = livingEntity.getHealth();
      }

      return fVal + GuiComponent22.computeFloat(livingEntity);
   }

   public boolean matchesAlt(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity, double d) {
      return d < 6.0 && this.count_70 - this.count_78 < 15 ? false : d - Math.max(0.0, this.computeDouble(clientPlayerEntity, livingEntity)) * 25.0 >= 5.0;
   }

   public boolean matches(ClientPlayerEntity clientPlayerEntity) {
      StatusEffectInstance statusEffectInstance = clientPlayerEntity.getStatusEffect(StatusEffects.REGENERATION);
      return statusEffectInstance != null && NetComponent11.matches(statusEffectInstance.getAmplifier(), statusEffectInstance.getDuration(), clientPlayerEntity.getHealth())
         ? false
         : this.ref_37.getBoolean()
            && clientPlayerEntity.getHealth() + clientPlayerEntity.getAbsorptionAmount() <= this.ref_38.getDoubleMain()
            && NetComponent2.computeIntAlt(clientPlayerEntity.getInventory()) != -1;
   }

   public boolean matchesAux(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity, double d) {
      if (livingEntity != null && !(d > 6.0)) {
         float fVal = livingEntity instanceof PlayerEntity player2 ? GuiComponent20.computeFloat(player2, clientPlayerEntity) : 4.0F;
         float fVal2 = clientPlayerEntity.getHealth() + clientPlayerEntity.getAbsorptionAmount();
         float fVal3 = computeFloat(livingEntity);
         if (fVal3 <= fVal * 1.5F && fVal2 > fVal) {
            return true;
         } else if (d < 3.5 && fVal3 < fVal2) {
            return true;
         } else {
            return d < 3.5 && (this.count_70 - this.count_78 < 20 || this.matchesAux(clientPlayerEntity, livingEntity)) && this.count_70 >= this.count_11
               ? true
               : this.computeDouble(clientPlayerEntity, livingEntity) > 0.1;
         }
      } else {
         return false;
      }
   }

   public boolean matchesAux(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity) {
      if (MC.world == null) {
         return false;
      }

      Vec3d vec = clientPlayerEntity.getEntityPos().subtract(livingEntity.getEntityPos()).multiply(1.0, 0.0, 1.0);
      if (vec.lengthSquared() < 1.0E-4) {
         return false;
      }

      NetComponent7.Entry mapEntry = NetComponent7.compute(MC.world, clientPlayerEntity.getEntityPos(), vec.normalize(), 1.2);
      return mapEntry != null && (mapEntry.refAlt() == NetComponent7.Mode.REFNext || NetComponent7.matches(mapEntry.refAlt()));
   }

   public boolean matchesCore(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity, double d) {
      if (this.count_70 < this.count_161) {
         return true;
      } else if (this.matchesAux(clientPlayerEntity, livingEntity, d)) {
         this.count_161 = this.count_70 + 40;
         return true;
      } else {
         return false;
      }
   }

   public boolean matchesSub(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity, double d) {
      if (this.ref_46.getBoolean() && this.count_140 < 3 && livingEntity instanceof PlayerEntity player2) {
         float fVal = clientPlayerEntity.getHealth() + clientPlayerEntity.getAbsorptionAmount();
         if (fVal <= 5.5F) {
            return false;
         }

         boolean flag2 = fVal <= GuiComponent20.computeFloat(player2, clientPlayerEntity) + 0.5F;
         if (!flag2 && clientPlayerEntity.getHealth() > this.ref_38.getDoubleMain()) {
            return false;
         }

         boolean flag3 = d <= 4.5 || this.computeDouble(clientPlayerEntity, livingEntity) > 0.05 && d <= 8.0;
         if (!flag3) {
            return false;
         }

         PlayerInventory playerInventory2 = clientPlayerEntity.getInventory();
         return NetComponent2.computeIntAlt(playerInventory2) != -1
            || NetComponent2.computeInt(playerInventory2, StatusEffects.INSTANT_HEALTH) != -1
            || clientPlayerEntity.getHungerManager().isNotFull() && NetComponent2.computeInt(playerInventory2) != -1;
      } else {
         return false;
      }
   }

   public int computeInt(ClientPlayerEntity clientPlayerEntity) {
      int num = NetComponent2.computeInt(clientPlayerEntity.getInventory(), Items.ENDER_PEARL);
      return num != -1 && !clientPlayerEntity.getItemCooldownManager().isCoolingDown(clientPlayerEntity.getInventory().getStack(num)) ? num : -1;
   }

   public Vec3d computeVec3d(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity) {
      if (MC.world == null) {
         return null;
      }

      Vec3d vec = clientPlayerEntity.getEntityPos();
      Vec3d vec2 = vec.subtract(livingEntity.getEntityPos());
      float fVal = (float)Math.toDegrees(Math.atan2(vec2.z, vec2.x)) - 90.0F;
      Vec3d vec3 = clientPlayerEntity.getEyePos();

      for (float fVal2 : new float[]{0.0F, 25.0F, -25.0F, 50.0F, -50.0F, 75.0F, -75.0F}) {
         double dVal = Math.toRadians(fVal + fVal2);
         Vec3d vec4 = new Vec3d(-Math.sin(dVal), 0.0, Math.cos(dVal));
         BlockHitResult blockHitResult2 = MC.world
            .raycast(new RaycastContext(vec3, vec3.add(vec4.multiply(4.0)).add(0.0, 1.5, 0.0), ShapeType.COLLIDER, FluidHandling.NONE, clientPlayerEntity));
         if (blockHitResult2.getType() == Type.MISS) {
            for (double dVal2 : new double[]{22.0, 18.0, 14.0}) {
               double dVal3 = vec.x + vec4.x * dVal2;
               double dVal4 = vec.z + vec4.z * dVal2;

               for (int num = 3; num >= -6; num--) {
                  BlockPos blockPos2 = BlockPos.ofFloored(dVal3, Math.floor(vec.y) - 1.0 + num, dVal4);
                  if (NetComponent7.matchesAlt(MC.world, blockPos2)) {
                     Vec3d vec5 = new Vec3d(dVal3, blockPos2.getY() + 1.0, dVal4);
                     if (NetComponent7.compute(MC.world, dVal3, vec5.y, dVal4) == NetComponent7.Mode.REF
                        && NetComponent7.matches(MC.world, vec5)
                        && !(vec5.distanceTo(livingEntity.getEntityPos()) < vec.distanceTo(livingEntity.getEntityPos()) + 8.0)) {
                        double dVal5 = Math.hypot(dVal3 - vec3.x, dVal4 - vec3.z);
                        if (!Float.isNaN(NetComponent12.compute(NetComponent12.Mode.REFAlt, 1.0, dVal5, vec5.y - vec3.y).amountAlt())) {
                           return vec5;
                        }
                     }
                     break;
                  }
               }
            }
         }
      }

      return null;
   }

   public void apply(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity) {
      if (this.set.size() > 64) {
         this.set.clear();
      }

      for (Entity entity3 : MC.world.getEntities()) {
         if (entity3.getType() == GlComponent9.getEntityTypeNext()
            && entity3 instanceof ProjectileEntity projectileEntity
            && projectileEntity.getOwner() == livingEntity
            && this.set.add(entity3.getId())) {
            Vec3d vec = this.computeVec3d(entity3.getEntityPos(), entity3.getVelocity());
            if (vec != null) {
               Vec3d vec2 = clientPlayerEntity.getEyePos();
               double dVal = Math.hypot(vec.x - vec2.x, vec.z - vec2.z);
               if (!(dVal < 6.0)
                  && !(dVal > 60.0)
                  && !NetComponent7.matches(NetComponent7.compute(MC.world, vec.x, vec.y, vec.z))
                  && !Float.isNaN(NetComponent12.compute(NetComponent12.Mode.REFAlt, 1.0, dVal, vec.y - vec2.y).amountAlt())) {
                  this.vec3dNext = vec;
                  this.count_142 = this.count_70 + 30;
               }
            }
         }
      }
   }

   public Vec3d computeVec3d(Vec3d vec3d, Vec3d vec3d2) {
      double dVal = vec3d2.x;
      double dVal2 = vec3d2.y;
      double dVal3 = vec3d2.z;

      for (int num = 0; num < 200; num++) {
         dVal2 -= 0.03;
         Vec3d vec = vec3d.add(dVal, dVal2, dVal3);
         BlockHitResult blockHitResult2 = MC.world.raycast(new RaycastContext(vec3d, vec, ShapeType.COLLIDER, FluidHandling.NONE, ShapeContext.absent()));
         if (blockHitResult2.getType() != Type.MISS) {
            BlockPos blockPos2 = blockHitResult2.getBlockPos();
            return new Vec3d(blockHitResult2.getPos().x, blockPos2.getY() + 1.0, blockHitResult2.getPos().z);
         }

         if (vec.y < MC.world.getBottomY()) {
            return null;
         }

         vec3d = vec;
         dVal *= 0.99;
         dVal2 *= 0.99;
         dVal3 *= 0.99;
      }

      return null;
   }

   public void apply(ClientPlayerEntity clientPlayerEntity, Vec3d vec3d) {
      Vec3d vec = clientPlayerEntity.getEyePos();
      double dVal = vec3d.x - vec.x;
      double dVal2 = vec3d.z - vec.z;
      NetComponent12.Entry mapEntry = NetComponent12.compute(NetComponent12.Mode.REFAlt, 1.0, Math.hypot(dVal, dVal2), vec3d.y - vec.y);
      this.amount_41 = mapEntry.amountAlt();
      this.amount_40 = Float.isNaN(mapEntry.amountAlt()) ? Float.NaN : (float)Math.toDegrees(Math.atan2(dVal2, dVal)) - 90.0F;
   }

   public boolean checkAlt() {
      return this.ref_71 == SwordBotModule.Mode2.REFAux
         || this.ref_71 == SwordBotModule.Mode2.REF_8
         || this.ref_71 == SwordBotModule.Mode2.REF_9
         || this.ref_71 == SwordBotModule.Mode2.REF_10;
   }

   public boolean matches(ClientPlayerEntity clientPlayerEntity, PlayerInventory playerInventory) {
      if (MC.world != null && this.count_143 <= 0) {
         int num = NetComponent2.computeInt(playerInventory, Items.WATER_BUCKET);
         if (num != -1 && !clientPlayerEntity.isTouchingWater()) {
            Vec3d vec = clientPlayerEntity.getEntityPos();
            if (!clientPlayerEntity.isOnGround() && clientPlayerEntity.getVelocity().y < -0.3 && clientPlayerEntity.fallDistance > 3.0) {
               double dVal = NetComponent7.computeDouble(MC.world, vec, 12);
               if (!Double.isNaN(dVal) && clientPlayerEntity.fallDistance + dVal > 5.0) {
                  BlockPos blockPos2 = BlockPos.ofFloored(vec.x, vec.y - dVal - 0.01, vec.z);
                  if (!MC.world.getFluidState(blockPos2).isIn(FluidTags.WATER)) {
                     this.flag_42 = true;
                     return this.matches(SwordBotModule.Mode2.REF_8, num, blockPos2.up(), computeVec3d(blockPos2), null);
                  }
               }
            }

            BlockPos blockPos3 = this.computeBlockPos(clientPlayerEntity);
            if (blockPos3 != null) {
               return this.matches(SwordBotModule.Mode2.REF_8, num, blockPos3.up(), computeVec3d(blockPos3), null);
            }

            if (clientPlayerEntity.isOnFire()
               && clientPlayerEntity.isOnGround()
               && !clientPlayerEntity.isInLava()
               && matches(clientPlayerEntity, StatusEffects.FIRE_RESISTANCE)
               && (!this.ref_39.getBoolean() || NetComponent2.computeInt(playerInventory, StatusEffects.FIRE_RESISTANCE) == -1)) {
               BlockPos blockPos4 = clientPlayerEntity.getBlockPos().down();
               if (NetComponent7.matchesAlt(MC.world, blockPos4)) {
                  return this.matches(SwordBotModule.Mode2.REF_8, num, blockPos4.up(), computeVec3d(blockPos4), null);
               }
            }

            return false;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public boolean matches(ClientPlayerEntity clientPlayerEntity, PlayerInventory playerInventory, LivingEntity livingEntity, double d) {
      if (MC.world == null) {
         return false;
      }

      if (this.blockPosAlt != null && this.matches(clientPlayerEntity, playerInventory, livingEntity)) {
         return true;
      }

      boolean flag2 = this.count_70 - this.count_120 <= 6 && clientPlayerEntity.getHealth() <= this.ref_38.getDoubleMain() + 2.0;
      if (this.ref_47.getBoolean() && livingEntity != null && this.count_143 <= 0 && (livingEntity.isOnGround() || flag2)) {
         BlockPos blockPos2 = livingEntity.getBlockPos();
         boolean flag3 = MC.world.getBlockState(blockPos2).isOf(Blocks.COBWEB) || MC.world.getBlockState(blockPos2.up()).isOf(Blocks.COBWEB);
         double dVal = Math.hypot(livingEntity.getX() - clientPlayerEntity.getX(), livingEntity.getZ() - clientPlayerEntity.getZ());
         if (!this.checkSub() && NetComponent11.matches(this.computeInt(blockPos2, false))) {
            BlockPos blockPos3 = blockPos2.up();
            BlockState state = MC.world.getBlockState(blockPos3);
            int num;
            if ((state.isIn(BlockTags.BUTTONS) || state.isOf(Blocks.LEVER))
               && NetComponent2.computeInt(playerInventory, Items.COBWEB) != -1
               && (num = NetComponent2.computeInt(playerInventory, Items.WATER_BUCKET)) != -1
               && matches(clientPlayerEntity, Vec3d.ofCenter(blockPos3))) {
               this.ref_70.apply("webReplaces", 1);
               return this.matches(SwordBotModule.Mode2.REF_8, num, blockPos3, Vec3d.ofCenter(blockPos3), null);
            }

            BlockHitResult blockHitResult2;
            if (!state.isOf(Blocks.COBWEB)
               && state.isReplaceable()
               && (blockHitResult2 = this.computeBlockHitResult(clientPlayerEntity, blockPos3)) != null
               && (
                  (num = NetComponent2.computeInt(playerInventory, Items.COBWEB)) != -1
                     || (num = NetComponent2.computeInt(playerInventory, Items.LEVER)) != -1
               )) {
               this.ref_70.apply("headWebs", 1);
               return this.matches(SwordBotModule.Mode2.REFAux, num, blockPos3, blockHitResult2.getPos(), blockHitResult2);
            }
         }

         BlockPos blockPos4 = clientPlayerEntity.getBlockPos().up();
         int num2;
         BlockHitResult blockHitResult3;
         if (!this.checkSub()
            && NetComponent11.matches(this.computeInt(clientPlayerEntity.getBlockPos(), false))
            && MC.world.getBlockState(blockPos4).isAir()
            && (num2 = computeInt(playerInventory)) != -1
            && (blockHitResult3 = this.computeBlockHitResult(clientPlayerEntity, blockPos4)) != null) {
            this.ref_70.apply("headButtons", 1);
            return this.matches(SwordBotModule.Mode2.REFAux, num2, blockPos4, blockHitResult3.getPos(), blockHitResult3);
         }

         if (flag3
            && dVal >= 3.5
            && livingEntity.getY() <= clientPlayerEntity.getY() + 0.5
            && matches(clientPlayerEntity, StatusEffects.FIRE_RESISTANCE)
            && (num2 = NetComponent2.computeInt(playerInventory, Items.LAVA_BUCKET)) != -1) {
            BlockPos blockPos5 = MC.world.getBlockState(blockPos2).isOf(Blocks.COBWEB) ? blockPos2 : blockPos2.up();
            if (matches(clientPlayerEntity, computeVec3d(blockPos5))) {
               return this.matches(SwordBotModule.Mode2.REF_9, num2, blockPos5.up(), computeVec3d(blockPos5), null);
            }
         }

         double dVal2 = this.computeDouble(clientPlayerEntity, livingEntity);
         boolean flag4 = dVal2 < -0.05;
         boolean flag5 = dVal2 > 0.05 && clientPlayerEntity.getHealth() <= this.ref_38.getDoubleMain();
         if ((flag4 || flag5) && !flag3 && dVal >= 1.8 && (num2 = NetComponent2.computeInt(playerInventory, Items.COBWEB)) != -1) {
            Vec3d vec = livingEntity.getEntityPos().subtract(livingEntity.lastX, livingEntity.lastY, livingEntity.lastZ);
            BlockPos blockPos6 = BlockPos.ofFloored(livingEntity.getX() + vec.x * 3.0, livingEntity.getY() + 0.01, livingEntity.getZ() + vec.z * 3.0);

            for (int num3 = 0; num3 < 3 && !livingEntity.isOnGround() && MC.world.getBlockState(blockPos6.down()).isReplaceable(); num3++) {
               blockPos6 = blockPos6.down();
            }

            BlockPos blockPos7 = blockPos6.down();
            if (MC.world.getBlockState(blockPos6).isReplaceable()
               && NetComponent7.matchesAlt(MC.world, blockPos7)
               && clientPlayerEntity.getEntityPos().distanceTo(Vec3d.ofBottomCenter(blockPos6)) >= 1.5) {
               Vec3d vec2 = computeVec3d(blockPos7);
               if (matches(clientPlayerEntity, vec2)) {
                  return this.matches(SwordBotModule.Mode2.REFAux, num2, blockPos6, vec2, new BlockHitResult(vec2, Direction.UP, blockPos7, false));
               }
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public int computeInt(BlockPos blockPos, boolean bl) {
      int num = 0;

      for (Direction dir : net.minecraft.util.math.Direction.Type.HORIZONTAL) {
         if (this.matches(blockPos.up().offset(dir)) || bl && this.matches(blockPos.offset(dir))) {
            num++;
         }
      }

      return num;
   }

   public boolean matches(BlockPos blockPos) {
      return !MC.world.getBlockState(blockPos).getCollisionShape(MC.world, blockPos).isEmpty();
   }

   public BlockHitResult computeBlockHitResult(ClientPlayerEntity clientPlayerEntity, BlockPos blockPos) {
      for (Direction dir : Direction.values()) {
         BlockPos blockPos2 = blockPos.offset(dir);
         if (this.matches(blockPos2)) {
            Vec3d vec = Vec3d.ofCenter(blockPos2).add(-dir.getOffsetX() * 0.5, -dir.getOffsetY() * 0.5, -dir.getOffsetZ() * 0.5);
            if (matches(clientPlayerEntity, vec)) {
               return new BlockHitResult(vec, dir.getOpposite(), blockPos2, false);
            }
         }
      }

      return null;
   }

   public BlockPos computeBlockPos(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity) {
      BlockPos blockPos2 = clientPlayerEntity.getBlockPos();
      BlockPos blockPos3 = null;
      double dVal = Double.MAX_VALUE;

      for (Direction dir : net.minecraft.util.math.Direction.Type.HORIZONTAL) {
         BlockPos blockPos4 = this.matches(blockPos2.up().offset(dir)) ? blockPos2.up().offset(dir) : blockPos2.offset(dir);
         float fVal = MC.world.getBlockState(blockPos4).getHardness(MC.world, blockPos4);
         double dVal2 = livingEntity.squaredDistanceTo(Vec3d.ofCenter(blockPos4));
         if (this.matches(blockPos4) && fVal >= 0.0F && fVal <= 10.0F && dVal2 < dVal) {
            dVal = dVal2;
            blockPos3 = blockPos4;
         }
      }

      return blockPos3;
   }

   public boolean matches(ClientPlayerEntity clientPlayerEntity, boolean bl) {
      EquipmentSlot[] equipmentSlotArr = new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
      float fVal = computeFloatAlt(clientPlayerEntity);

      for (int num = 0; num < 4; num++) {
         if (clientPlayerEntity.getEquippedStack(equipmentSlotArr[num]).isEmpty()) {
            for (int num2 = 9; num2 <= 44; num2++) {
               ItemStack stack = clientPlayerEntity.playerScreenHandler.getSlot(num2).getStack();
               if (GuiComponent16.computeEquipmentSlot(stack) == equipmentSlotArr[num]
                  && (!bl || !stack.isDamageable() || !((float)stack.getDamage() / stack.getMaxDamage() < fVal - 0.02F))) {
                  GuiComponent12.apply(clientPlayerEntity.playerScreenHandler, num2, 0, SlotActionType.QUICK_MOVE);
                  return true;
               }
            }
         }
      }

      if (bl && GuiComponent16.check()) {
         for (int num3 = 0; num3 < 4; num3++) {
            ItemStack stack2 = clientPlayerEntity.getEquippedStack(equipmentSlotArr[num3]);
            if (stack2.isDamageable() && NetComponent11.matchesAlt((float)stack2.getDamage() / stack2.getMaxDamage(), fVal)) {
               GuiComponent12.apply(clientPlayerEntity.playerScreenHandler, 5 + num3, 0, SlotActionType.QUICK_MOVE);
               this.ref_70.apply("armourOff", 1);
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public static int computeInt(PlayerInventory playerInventory) {
      for (int num = 0; num < 9; num++) {
         if (playerInventory.getStack(num).getItem() instanceof BlockItem blockItem && blockItem.getBlock().getDefaultState().isIn(BlockTags.BUTTONS)) {
            return num;
         }
      }

      return -1;
   }

   public static int computeInt(PlayerInventory playerInventory, TagKey<Item> tagKey) {
      for (int num = 0; num < 9; num++) {
         if (playerInventory.getStack(num).isIn(tagKey)) {
            return num;
         }
      }

      return -1;
   }

   public static float computeFloatAlt(LivingEntity livingEntity) {
      float fVal = 0.0F;

      for (EquipmentSlot equipmentSlot : new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET}) {
         ItemStack stack = livingEntity.getEquippedStack(equipmentSlot);
         if (stack.isDamageable()) {
            fVal = Math.max(fVal, (float)stack.getDamage() / stack.getMaxDamage());
         }
      }

      return fVal;
   }

   public LivingEntity computeLivingEntity(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity) {
      double dVal = this.computeDouble(clientPlayerEntity, (Entity)livingEntity);

      for (LivingEntity living : GuiComponent9.getList()) {
         if (living != livingEntity
            && living instanceof PlayerEntity
            && this.matches(clientPlayerEntity, (Entity)living)
            && NetComponent11.matches(Math.abs(this.computeFloat(clientPlayerEntity, living)), this.computeDouble(clientPlayerEntity, (Entity)living), dVal)) {
            return living;
         }
      }

      return null;
   }

   public boolean matches(ClientPlayerEntity clientPlayerEntity, PlayerInventory playerInventory, LivingEntity livingEntity) {
      if (this.count_70 > this.count_145 || !MC.world.getFluidState(this.blockPosAlt).isStill()) {
         this.blockPosAlt = null;
         return false;
      }

      if (this.count_70 >= this.count_144 && clientPlayerEntity.isOnGround()) {
         if (this.flag_43 && livingEntity != null && livingEntity.getBlockPos().equals(this.blockPosAlt) && this.count_70 < this.count_144 + 40) {
            return false;
         }

         Vec3d vec = Vec3d.ofCenter(this.blockPosAlt);
         int num = NetComponent2.computeInt(playerInventory, Items.BUCKET);
         return num != -1 && matches(clientPlayerEntity, vec) ? this.matches(SwordBotModule.Mode2.REF_10, num, this.blockPosAlt, vec, null) : false;
      } else {
         return false;
      }
   }

   public boolean matches(SwordBotModule.Mode2 arg, int i, BlockPos blockPos, Vec3d vec3d, BlockHitResult blockHitResult) {
      this.blockPos = blockPos;
      this.vec3dMain = vec3d;
      this.blockHitResult = blockHitResult;
      boolean flag2 = this.flag_42;
      boolean flag3 = this.matches(arg, i);
      this.flag_42 = flag2;
      if (flag3) {
         this.count_130 = 1;
      }

      return flag3;
   }

   public void applyAlt(ClientPlayerEntity clientPlayerEntity) {
      if (this.vec3dMain != null && MC.interactionManager != null) {
         float[] fValArr = compute(clientPlayerEntity, this.vec3dMain);
         InputComponent11.apply(fValArr[0], fValArr[1], this.flag_42 ? 9.5F : 8.5F, 20, this);
         if (this.flag_39) {
            if (this.count_129 - this.count_130 >= 1) {
               this.update_25();
            }
         } else if (this.count_129 >= this.count_130) {
            if (this.flag_42) {
               double dVal = NetComponent7.computeDouble(MC.world, clientPlayerEntity.getEntityPos(), 12);
               if (clientPlayerEntity.isOnGround() || clientPlayerEntity.isTouchingWater() || this.count_129 > 60) {
                  this.update_25();
                  return;
               }

               if (Double.isNaN(dVal) || dVal > 2.6) {
                  return;
               }
            }

            boolean flag2 = InputComponent17.checkAlt()
               && Math.abs(this.computeFloatAlt(InputComponent17.getFloatAlt() - fValArr[0])) < 3.0F
               && Math.abs(InputComponent17.getFloat() - fValArr[1]) < 3.0F;
            if (!flag2) {
               if (this.count_129 - this.count_130 > 8 && !this.flag_42) {
                  this.update_25();
               }
            } else {
               if (this.ref_71 == SwordBotModule.Mode2.REFAux) {
                  if (this.blockHitResult != null && MC.interactionManager.interactBlock(clientPlayerEntity, Hand.MAIN_HAND, this.blockHitResult).isAccepted()) {
                     GlComponent5.apply(clientPlayerEntity, Hand.MAIN_HAND);
                  }
               } else {
                  GuiComponent7.update();
               }

               if (this.ref_71 == SwordBotModule.Mode2.REF_8 || this.ref_71 == SwordBotModule.Mode2.REF_9) {
                  this.blockPosAlt = this.blockPos;
                  this.flag_43 = this.ref_71 == SwordBotModule.Mode2.REF_9;
                  this.count_144 = this.count_70 + (this.flag_43 ? 40 : 8) + ThreadLocalRandom.current().nextInt(6);
                  this.count_145 = this.count_70 + 400;
               } else if (this.ref_71 == SwordBotModule.Mode2.REF_10) {
                  this.blockPosAlt = null;
               }

               this.flag_39 = true;
               this.count_130 = this.count_129;
            }
         }
      } else {
         this.update_25();
      }
   }

   public BlockPos computeBlockPos(ClientPlayerEntity clientPlayerEntity) {
      BlockPos blockPos2 = clientPlayerEntity.getBlockPos();
      if (MC.world.getBlockState(blockPos2).isOf(Blocks.COBWEB)) {
         return blockPos2;
      } else {
         return MC.world.getBlockState(blockPos2.up()).isOf(Blocks.COBWEB) ? blockPos2.up() : null;
      }
   }

   public static Vec3d computeVec3d(BlockPos blockPos) {
      return new Vec3d(blockPos.getX() + 0.5, blockPos.getY() + 1.0, blockPos.getZ() + 0.5);
   }

   public static boolean matches(ClientPlayerEntity clientPlayerEntity, Vec3d vec3d) {
      return clientPlayerEntity.getEyePos().distanceTo(vec3d) <= 4.4;
   }

   public static float[] compute(ClientPlayerEntity clientPlayerEntity, Vec3d vec3d) {
      Vec3d vec = clientPlayerEntity.getEyePos();
      double dVal = vec3d.x - vec.x;
      double dVal2 = vec3d.y - vec.y;
      double dVal3 = vec3d.z - vec.z;
      float fVal = (float)Math.toDegrees(Math.atan2(dVal3, dVal)) - 90.0F;
      float fVal2 = Math.clamp((float)(-Math.toDegrees(Math.atan2(dVal2, Math.hypot(dVal, dVal3)))), -90.0F, 90.0F);
      return new float[]{fVal, fVal2};
   }

   public void update_25() {
      if (this.ref_71 != SwordBotModule.Mode2.REF) {
         if (this.flag_41) {
            this.applyAlt(false);
         }

         if (this.ref_71 == SwordBotModule.Mode2.REFMain
            || this.ref_71 == SwordBotModule.Mode2.REFAux
            || this.ref_71 == SwordBotModule.Mode2.REF_8
            || this.ref_71 == SwordBotModule.Mode2.REF_9
            || this.ref_71 == SwordBotModule.Mode2.REF_10) {
            InputComponent11.apply(this);
            this.count_143 = 6 + ThreadLocalRandom.current().nextInt(6);
         }

         this.vec3dMain = null;
         this.blockHitResult = null;
         this.flag_42 = false;
         if (this.count_132 != -1 && MC.player != null) {
            GuiComponent12.applyAlt(this.count_132);
         }

         ThreadLocalRandom threadLocalRandom = ThreadLocalRandom.current();
         if (this.ref_71 == SwordBotModule.Mode2.REFSub) {
            this.count_135 = 3 + threadLocalRandom.nextInt(4);
         }

         if (this.ref_71 == SwordBotModule.Mode2.REFExtra) {
            this.count_137 = 10 + threadLocalRandom.nextInt(10);
         }

         if (this.ref_71 == SwordBotModule.Mode2.REFCore) {
            this.count_139 = 60 + threadLocalRandom.nextInt(20);
         }

         this.vec3d = null;
         this.vec3dAlt = null;
         this.value_24 = this.value_25 = 0.0;
         this.count_134 = 4 + threadLocalRandom.nextInt(5);
         this.ref_71 = SwordBotModule.Mode2.REF;
         this.count_132 = -1;
         this.count_131 = -1;
         this.flag_39 = false;
         this.flag_40 = false;
         this.amount_40 = this.amount_41 = Float.NaN;
      }
   }

   public void apply(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity, NetComponent12.Mode arg, double d, double e, double f) {
      if (this.livingEntityExtra != livingEntity || this.ref_72 != arg) {
         this.count_148 = 0;
      }

      this.livingEntityExtra = livingEntity;
      this.ref_72 = arg;
      this.value_26 = d;
      this.value_27 = e;
      this.value_28 = f;
      this.applyAlt(livingEntity);
      this.apply(clientPlayerEntity, 1.0F);
   }

   public void applyAlt(LivingEntity livingEntity) {
      if (this.count_157 != this.count_70 || this.count_156 != livingEntity.getId()) {
         this.count_157 = this.count_70;
         double dVal = livingEntity.getX();
         double dVal2 = livingEntity.getZ();
         if (livingEntity.getId() != this.count_156) {
            this.count_156 = livingEntity.getId();
            this.value_23 = livingEntity.getY();
            this.value_31 = dVal - livingEntity.lastX;
            this.value_32 = dVal2 - livingEntity.lastZ;
         } else if (livingEntity.hurtTime == 0) {
            this.value_31 = this.value_31 + (dVal - this.value_29 - this.value_31) * 0.5;
            this.value_32 = this.value_32 + (dVal2 - this.value_30 - this.value_32) * 0.5;
         }

         double dVal3 = Math.hypot(this.value_31, this.value_32);
         if (dVal3 > 0.45) {
            this.value_31 *= 0.45 / dVal3;
            this.value_32 *= 0.45 / dVal3;
         }

         if (livingEntity.isOnGround()) {
            this.value_23 = livingEntity.getY();
         }

         this.value_29 = dVal;
         this.value_30 = dVal2;
      }
   }

   public void apply(ClientPlayerEntity clientPlayerEntity, float f) {
      LivingEntity living = this.livingEntityExtra;
      NetComponent12.Mode mode = this.ref_72;
      if (living != null && mode != null) {
         Vec3d vec = clientPlayerEntity.getCameraPosVec(f);
         double dVal = mode != NetComponent12.Mode.REF && mode != NetComponent12.Mode.REFMain ? vec.y : vec.y - 0.1;
         double dVal2 = MathHelper.lerp(f, living.lastX, living.getX());
         double dVal3 = MathHelper.lerp(f, living.lastY, living.getY()) + living.getHeight() * this.value_27;
         double dVal4 = MathHelper.lerp(f, living.lastZ, living.getZ());
         Vec3d vec2 = mode == NetComponent12.Mode.REF ? clientPlayerEntity.getVelocity() : Vec3d.ZERO;
         double dVal5 = clientPlayerEntity.isOnGround() ? 0.0 : vec2.y;
         double dVal6 = mode.getDouble();
         int num = 0;
         float fVal = Float.NaN;
         float fVal2 = Float.NaN;

         for (int num2 = 0; num2 < 4; num2++) {
            double dVal7 = num == 0 ? 0.0 : (1.0 - Math.pow(dVal6, num)) / (1.0 - dVal6);
            double dVal8 = dVal2 + this.value_31 * num - vec2.x * dVal7;
            double dVal9 = dVal4 + this.value_32 * num - vec2.z * dVal7;
            if (this.value_24 != 0.0) {
               double dVal10 = dVal2 - vec.x;
               double dVal11 = dVal4 - vec.z;
               double dVal12 = Math.hypot(dVal10, dVal11);
               if (dVal12 > 0.001) {
                  dVal8 += -dVal11 / dVal12 * this.value_24;
                  dVal9 += dVal10 / dVal12 * this.value_24;
               }
            }

            double dVal13 = dVal8 - vec.x;
            double dVal14 = dVal9 - vec.z;
            double dVal15 = Math.hypot(dVal13, dVal14);
            double dVal16 = mode == NetComponent12.Mode.REFNext ? 0.3 : 0.0;
            NetComponent12.Entry mapEntry = NetComponent12.compute(
               mode,
               this.value_26,
               Math.max(1.0, dVal15 - this.value_28 - dVal16),
               dVal3 + this.value_25 + this.computeDouble(living, num) - dVal - dVal5 * dVal7
            );
            if (Float.isNaN(mapEntry.amountAlt())) {
               fVal2 = Float.NaN;
               break;
            }

            fVal = (float)Math.toDegrees(Math.atan2(dVal14, dVal13)) - 90.0F;
            fVal2 = mapEntry.amountAlt();
            if (mapEntry.countAlt() == num) {
               break;
            }

            num = mapEntry.countAlt();
         }

         if (!Float.isNaN(fVal2)) {
            this.count_148 = 0;
            this.count_149 = num;
            this.amount_40 = fVal;
            this.amount_41 = fVal2;
         } else if (Float.isNaN(this.amount_41) || !(f < 1.0F) && ++this.count_148 > 6) {
            this.amount_40 = this.amount_41 = Float.NaN;
         }
      }
   }

   public double computeDouble(double d) {
      if (this.checkSub()) {
         return d > 0.05 ? 7.5 : (d < -0.05 ? 8.0 : 6.0);
      } else {
         return d > 0.05 ? 5.6 : 5.0;
      }
   }

   public boolean matches(double d) {
      return this.count_70 - this.count_152 < 10 && d >= 4.0;
   }

   public boolean matches(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity, double d) {
      if (this.count_120 > this.count_78 && this.count_70 - this.count_120 < 15) {
         return false;
      }

      if (d < 6.0 && computeFloat(livingEntity) <= 6.0F) {
         return false;
      }

      double dVal = this.computeDouble(clientPlayerEntity, livingEntity);
      int num = 2 + (int)Math.ceil(d / (this.checkSub() ? 1.5 : 1.0));
      if (d - Math.max(0.0, dVal) * num < 2.5) {
         return false;
      }

      boolean flag2 = this.matches(d);
      if ((clientPlayerEntity.hurtTime <= 0 || flag2) && !(d - Math.max(0.0, dVal) * 2.0 < 3.0)) {
         if (flag2) {
            return true;
         }

         boolean flag3 = livingEntity.getMainHandStack().isOf(Items.FISHING_ROD);
         boolean flag4 = dVal > 0.05;
         boolean flag5 = this.count_70 - Math.max(this.count_78, this.count_120) < 30;
         boolean flag6 = this.checkSub() && dVal < -0.05 && d >= 5.0;
         return flag3 || flag4 || flag5 || flag6;
      } else {
         return false;
      }
   }

   public boolean checkSub() {
      ServerInfo serverInfo = MC.getCurrentServerEntry();
      return serverInfo != null && serverInfo.address != null && serverInfo.address.toLowerCase(Locale.ROOT).contains("hypixel");
   }

   public void apply(LivingEntity livingEntity) {
      ThreadLocalRandom threadLocalRandom = ThreadLocalRandom.current();
      this.value_24 = this.value_25 = 0.0;
      double dVal = this.check_27() ? this.ref_16.getDoubleMain() / 100.0 * this.ref_69.getDouble() : 0.1;
      double dVal2 = this.count_155 == 1 ? Math.min(0.95, dVal * 3.0) : dVal;
      if (this.count_155 < 2 && !(threadLocalRandom.nextDouble() >= dVal2)) {
         this.count_155++;
         if (threadLocalRandom.nextDouble() < 0.7) {
            this.value_24 = (threadLocalRandom.nextBoolean() ? 1 : -1) * livingEntity.getWidth() * threadLocalRandom.nextDouble(0.8, 1.15);
         } else {
            this.value_25 = livingEntity.getHeight() * threadLocalRandom.nextDouble(0.55, 0.75);
         }
      } else {
         this.count_155 = 0;
      }
   }

   public double computeDouble(LivingEntity livingEntity, int i) {
      if (!livingEntity.isOnGround() && i > 0) {
         double dVal = livingEntity.getY() - livingEntity.lastY;
         double dVal2 = 0.0;
         double dVal3 = Math.min(0.0, this.value_23 - livingEntity.getY());

         for (int num = 0; num < i; num++) {
            dVal = (dVal - 0.08) * 0.98;
            dVal2 += dVal;
            if (dVal2 <= dVal3) {
               return dVal3;
            }
         }

         return dVal2;
      } else {
         return 0.0;
      }
   }

   public boolean matchesAlt(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity, boolean bl) {
      if (Float.isNaN(this.amount_41)) {
         return false;
      }

      double dVal = Math.max(1.0, this.computeDouble(clientPlayerEntity, (Entity)livingEntity));
      float fVal = (float)Math.max(0.35, Math.toDegrees(Math.atan2(livingEntity.getWidth() * 0.35, dVal)));
      float fVal2 = (float)Math.max(0.35, Math.toDegrees(Math.atan2(livingEntity.getHeight() * 0.3, dVal)));
      if (this.ref.getEnum() != SwordBotModule.Mode3.REFAlt
         && Math.abs(this.computeFloatAlt(this.amount_40 - clientPlayerEntity.getYaw())) <= 2.5F
         && Math.abs(this.amount_41 - clientPlayerEntity.getPitch()) <= 2.5F) {
         clientPlayerEntity.setYaw(this.amount_40);
         clientPlayerEntity.setPitch(this.amount_41);
         if (!bl) {
            return true;
         }
      }

      return this.matches(fVal, fVal2);
   }

   public boolean matches(float f, float g) {
      return !Float.isNaN(this.amount_41) && InputComponent17.checkAlt()
         ? Math.abs(this.computeFloatAlt(this.amount_40 - InputComponent17.getFloatAlt())) <= f && Math.abs(this.amount_41 - InputComponent17.getFloat()) <= g
         : false;
   }

   public boolean matchesMain(ClientPlayerEntity clientPlayerEntity, float f) {
      if (Float.isNaN(this.amount_41)) {
         return false;
      }

      float fVal = clientPlayerEntity.getYaw();
      float fVal2 = clientPlayerEntity.getPitch();
      if (this.ref.getEnum() == SwordBotModule.Mode3.REFAlt) {
         if (!InputComponent17.checkAlt()) {
            return false;
         }

         fVal = InputComponent17.getFloatAlt();
         fVal2 = InputComponent17.getFloat();
      }

      return Math.abs(this.computeFloatAlt(this.amount_40 - fVal)) <= f && Math.abs(this.amount_41 - fVal2) <= f;
   }

   public static boolean matches(ClientPlayerEntity clientPlayerEntity, RegistryEntry<StatusEffect> registryEntry) {
      StatusEffectInstance statusEffectInstance = clientPlayerEntity.getStatusEffect(registryEntry);
      return statusEffectInstance == null || !statusEffectInstance.isInfinite() && statusEffectInstance.getDuration() < 60;
   }

   public void applyAlt(boolean bl) {
      this.flag_41 = bl;
      MC.options.useKey.setPressed(bl || this.check_24());
   }

   public boolean check_24() {
      return MC.getWindow() != null && GlComponent3.computeInt(MC.getWindow().getHandle(), 1) == 1;
   }

   @KuroEvent6
   public void apply(CfgComponent23 arg) {
      boolean flag2 = RegionmapModule.matches(MC);
      if (this.check_36() && this.ref_33.getBoolean() && MC.player != null && (!GuiComponent18.matches(MC) || flag2)) {
         boolean flag3 = MC.options.hudHidden;
         if (flag2 || !flag3 && !QolConfig.get().check()) {
            LivingEntity living = this.livingEntitySub != null && this.livingEntitySub.isAlive() ? this.livingEntitySub : this.computeLivingEntityAlt(MC.player);
            if (living != null || flag2) {
               int num = this.count_112;
               String str;
               int num2;
               int num3;
               if (num >= 1 || num == 0 && this.count_119 >= 2) {
                  str = "WINNING (" + (num >= 0 ? "+" : "") + num + ")";
                  num2 = -16718218;
                  num3 = -1442781578;
               } else if (num <= -1) {
                  str = "LOSING (" + num + ")";
                  num2 = -44462;
                  num3 = -1426107822;
               } else {
                  str = "EVEN (0)";
                  num2 = -10432;
                  num3 = -1426073792;
               }

               String str2;
               if (this.ref_71 != SwordBotModule.Mode2.REF) {
                  str2 = this.ref_71.name();
               } else if (this.check_30()) {
                  str2 = "RESET";
               } else {
                  switch (this.ref_68) {
                     case REF:
                        str2 = "IDLE";
                        break;
                     case REFAlt:
                        str2 = "APPROACH";
                        break;
                     case REFNext:
                        str2 = "GAP CLOSE";
                        break;
                     case REFMain:
                        str2 = this.flag_19 ? "S-TAP" : "W-TAP";
                        break;
                     case REFSub:
                        str2 = "CRIT";
                        break;
                     case REFExtra:
                        str2 = "AXE BREAK";
                        break;
                     default:
                        throw new MatchException(null, null);
                  }
               }

               String str3 = str2;
               String str4 = this.count_110 + "-" + this.count_111;
               String str5 = this.count_105 <= 0 && this.count_108 <= 0 ? "" : "  •  CRITS " + this.count_105 + "-" + this.count_108;
               String str6 = str + " [" + str4 + "]  •  " + str3 + (this.count_119 > 0 ? " [" + this.count_119 + "x]" : "") + str5;
               int num4 = MC.getWindow().getScaledWidth();
               int num5 = MC.getWindow().getScaledHeight();
               float fVal = num4 / 2.0F;
               float fVal2 = num5 / 2.0F;
               float fVal3 = 9.0F;
               float fVal4 = MC.textRenderer.getWidth(str6) + 18.0F;
               float fVal5 = 16.0F;
               float fVal6 = fVal - fVal4 / 2.0F;
               float fVal7 = fVal2 + 26.0F;
               DrawContext ctx = arg.getDrawContext();
               float[] fValArr = RegionmapModule.computeNext("combat.swordbot", fVal4, fVal5, fVal6, fVal7, false, false);
               ctx.createNewRootLayer();
               ScreenComponent.apply(ctx, "swordbot");

               try {
                  ScreenComponent.apply(ctx, fValArr[0], fValArr[1], fValArr[0] + fVal4, fValArr[1] + fVal5, 4.0F, -804252643);
                  ScreenComponent.applyAlt(ctx, fValArr[0], fValArr[1], fValArr[0] + fVal4, fValArr[1] + fVal5, 4.0F, 0.85F, num3);
               } finally {
                  ScreenComponent.update();
               }

               ctx.drawText(MC.textRenderer, str6, Math.round(fValArr[0] + 9.0F), Math.round(fValArr[1] + 4.0F), num2, true);
            }
         }
      }
   }

   @KuroEvent6
   public void apply(CfgComponent2 arg) {
      if (arg.get() == CfgComponent2.Mode.REFAlt) {
         if (arg.getPacket() instanceof BundleS2CPacket bundleS2CPacket) {
            for (Packet packet2 : bundleS2CPacket.getPackets()) {
               this.apply(packet2);
            }
         } else {
            this.apply(arg.getPacket());
         }
      }
   }

   public void apply(Object object) {
      if (object instanceof GameMessageS2CPacket gameMessageS2CPacket && !gameMessageS2CPacket.overlay()) {
         this.concurrentLinkedQueue.add(gameMessageS2CPacket.content().getString());
      }
   }

   public void applyMain(ClientPlayerEntity clientPlayerEntity) {
      String str;
      while ((str = this.concurrentLinkedQueue.poll()) != null) {
         String str2 = str.strip();
         if (str2.startsWith("Opponent:")) {
            String[] strArr = str2.split("\\s+");
            this.apply("unknown");
            this.ref_70.apply(strArr[strArr.length - 1], System.currentTimeMillis());
         } else if (this.ref_70.check()) {
            String str3 = CombatComponent.formatText(str2, clientPlayerEntity.getGameProfile().name(), this.ref_70.getText());
            if (str3 != null) {
               this.apply(str3);
            } else if (str2.contains("Damage Dealt")) {
               this.apply("unknown");
            }
         }
      }
   }

   public void apply(String string) {
      String str = this.ref_70.formatText(string, System.currentTimeMillis());
      if (str != null) {
         this.longValNext = System.currentTimeMillis();
         DebugModule.apply("SwordBotFight", str);
         this.ref_73.apply(string);
         CombatComponent.apply(WidgetComponent3.get().getPathAux().resolve("fights.csv"), str);
         this.applyNext("loss".equals(string));
         if (this.ref_41.getBoolean() && "loss".equals(string)) {
            this.update_16();
         }
      }
   }

   public double getDoubleAlt() {
      double dVal = this.ref_58.getDoubleMain();
      return this.ref_59.getBoolean() && this.ref_66 != null ? dVal + this.getNext().computeDoubleAlt(this.ref_66) : dVal;
   }

   public NetComponent10 getNext() {
      return this.get().refNext();
   }

   public NetComponent3 getAlt() {
      return this.get().refAltAlt();
   }

   public SwordBotModule.Entry get() {
      return this.map.computeIfAbsent(this.text + (this.check_18() ? "-legit" : ""), string -> {
         SwordBotModule.Entry mapEntry = new SwordBotModule.Entry(new NetComponent10(new Random()), new NetComponent3(3, new Random()), new long[2]);
         mapEntry.refNext().matches(computePath("sense", string));
         mapEntry.refAltAlt().matches(computePath("reset", string));
         mapEntry.longValArrayAlt()[0] = mapEntry.refNext().getLong();
         mapEntry.longValArrayAlt()[1] = mapEntry.refAltAlt().getLong();
         return mapEntry;
      });
   }

   public void applySub(ClientPlayerEntity clientPlayerEntity) {
      if (this.count_70 - this.count >= 100) {
         this.count = this.count_70;
         PlayerInventory playerInventory2 = clientPlayerEntity.getInventory();
         boolean flag2 = this.checkSub() || clientPlayerEntity.getAttributeValue(EntityAttributes.ATTACK_SPEED) >= 16.0;
         this.text = NetComponent11.formatText(
            flag2,
            NetComponent2.computeInt(playerInventory2, Items.FISHING_ROD) != -1,
            clientPlayerEntity.getOffHandStack().isOf(Items.SHIELD) || NetComponent2.computeInt(playerInventory2, Items.SHIELD) != -1
         );
      }
   }

   public void updateEx() {
      boolean flag2 = this.check_18();
      double dVal = this.ref.getEnum() == SwordBotModule.Mode3.REFAlt ? -1.0 : (this.ref.getEnum() == SwordBotModule.Mode3.REF ? -0.33 : (flag2 ? 1.0 : 0.33));
      double dVal2 = flag2 ? (this.refSub.getDouble() + this.refSub.getDoubleMain()) / 600.0 - 1.0 : -1.0;
      double dVal3 = flag2 ? (this.refAux.getDouble() + this.refAux.getDoubleMain()) / 50.0 - 3.0 : 1.0;
      double dVal4 = flag2
         ? (this.ref_10.getDouble() + this.ref_10.getDoubleMain()) / 2.0
            + (this.ref_11.getDouble() + this.ref_11.getDoubleMain() + this.ref_12.getDouble() + this.ref_12.getDoubleMain()) / 8.0
         : 0.0;
      double dVal5 = (this.refMain.getDoubleMain() - 32.5) / 27.5;
      double dVal6 = this.refCore.getDoubleMain() / 50.0 - 1.0;
      this.getNext().apply(dVal, dVal2, dVal3, dVal4 / 25.0 - 1.0, dVal5, dVal6);
      this.getAlt().apply(dVal, dVal2, dVal3, dVal4 / 25.0 - 1.0, dVal5, dVal6);
   }

   public void updateExt() {
      if (!flag) {
         flag = true;
         String str = "/assets/kuroplus/learned/";

         try (InputStream inStream = SwordBotModule.class.getResourceAsStream(str + "index.txt")) {
            if (inStream != null) {
               String[] strArr = new String(inStream.readAllBytes(), StandardCharsets.UTF_8).split("\\R");
               Path filePath = computePath("sense", "sword").getParent();
               Path filePath2 = filePath.resolve("team.txt");
               if (!Files.exists(filePath2) || !Files.readString(filePath2).trim().equals(strArr[0].trim())) {
                  Files.createDirectories(filePath);

                  for (int num = 1; num < strArr.length; num++) {
                     String str2 = strArr[num].trim();
                     if (str2.matches("swordbot-[a-z0-9-]+\\.bin")) {
                        try (InputStream inStream2 = SwordBotModule.class.getResourceAsStream(str + str2)) {
                           if (inStream2 != null) {
                              Path filePath3 = Files.createTempFile("kuro-team", ".bin");
                              Files.copy(inStream2, filePath3, StandardCopyOption.REPLACE_EXISTING);
                              NetComponent9.apply(filePath3, filePath.resolve(str2));
                              Files.deleteIfExists(filePath3);
                           }
                        }
                     }
                  }

                  Files.writeString(filePath2, strArr[0].trim());
                  this.map.clear();
               }
            }
         } catch (IOException ioErr) {
            DebugModule.apply("SwordBotFight", "could not take the team's networks: " + ioErr.getMessage());
         }
      }
   }

   public static Path computePath(String string, String string2) {
      return Path.of(System.getProperty("user.home"), ".kuroplus", "learned")
         .resolve("swordbot-" + string + (string2.startsWith("sword") ? string2.substring(5) : "-" + string2) + "-2.bin");
   }

   public void applyNext(boolean bl) {
      this.getNext().apply(bl);
      this.updateExtra();
   }

   public void updateExtra() {
      try {
         for (Map.Entry mapEntry : this.map.entrySet()) {
            SwordBotModule.Entry mapEntry2 = (SwordBotModule.Entry)mapEntry.getValue();
            if (mapEntry2.refNext().getLong() != mapEntry2.longValArrayAlt()[0]) {
               mapEntry2.longValArrayAlt()[0] = mapEntry2.refNext().getLong();
               mapEntry2.refNext().apply(computePath("sense", (String)mapEntry.getKey()));
            }

            if (mapEntry2.refAltAlt().getLong() != mapEntry2.longValArrayAlt()[1]) {
               mapEntry2.longValArrayAlt()[1] = mapEntry2.refAltAlt().getLong();
               mapEntry2.refAltAlt().apply(computePath("reset", (String)mapEntry.getKey()));
            }
         }
      } catch (IOException ioErr) {
         DebugModule.apply("SwordBotFight", "could not save what the bot learned: " + ioErr.getMessage());
      }
   }

   public void update_16() {
      this.applyExt(false);
      NotifyComponent.applyNext("SwordBot", "Turned off after death");
   }

   public void applyMain(LivingEntity livingEntity) {
      if (livingEntity instanceof PlayerEntity player2
         && System.currentTimeMillis() - this.longValNext > 8000L
         && (!this.ref_70.check() || !player2.getGameProfile().name().equals(this.ref_70.getText()))) {
         this.ref_70.apply(player2.getGameProfile().name(), System.currentTimeMillis());
      }

      if (MC.player != null) {
         this.ref_70.apply(MC.player.getHealth(), computeFloat(livingEntity));
      }

      long longVal2 = System.currentTimeMillis();
      UUID uUID2 = livingEntity.getUuid();
      boolean flag2 = !livingEntity.isAlive() || livingEntity.deathTime > 0 || MC.player != null && (!MC.player.isAlive() || MC.player.deathTime > 0);
      boolean flag3 = this.uUID == null || !this.uUID.equals(uUID2);
      if (flag3 || flag2 || longVal2 - this.longValMain > 5000L) {
         this.uUID = uUID2;
         this.count_123 = 0;
         this.count_124 = 0;
         this.count_110 = this.count_111 = this.count_112 = 0;
         this.count_106 = this.count_107 = 0;
         if (flag3) {
            this.count_105 = this.count_108 = this.count_109 = 0;
         }

         this.longValMain = longVal2;
      }
   }

   public void update_15() {
      if (this.count_113 != -1) {
         GuiComponent12.applyAlt(this.count_113);
         this.count_113 = -1;
      }

      this.count_114 = 0;
   }

   public int getIntEx() {
      for (int num = 0; num < 9; num++) {
         if (MC.player.getInventory().getStack(num).isIn(ItemTags.SWORDS)) {
            return num;
         }
      }

      return -1;
   }

   public int getIntAux() {
      if (MC.player == null) {
         return -1;
      }

      for (int num = 0; num < 9; num++) {
         ItemStack stack = MC.player.getInventory().getStack(num);
         if (!stack.isEmpty() && stack.isIn(ItemTags.AXES)) {
            return num;
         }
      }

      return -1;
   }

   public float computeFloatAlt(ClientPlayerEntity clientPlayerEntity) {
      ItemStack stack = clientPlayerEntity.getMainHandStack();
      boolean flag2 = stack.isIn(ItemTags.SWORDS)
         || stack.isIn(ItemTags.AXES)
         || stack.isIn(ItemTags.PICKAXES)
         || stack.isIn(ItemTags.SHOVELS)
         || stack.isIn(ItemTags.HOES)
         || stack.isOf(Items.TRIDENT)
         || stack.isOf(Items.MACE);
      if (!flag2) {
         return clientPlayerEntity.getAttackCooldownProgress(0.5F) >= 0.92F ? 1.0F : clientPlayerEntity.getAttackCooldownProgress(0.5F);
      } else {
         return clientPlayerEntity.getAttackCooldownProgress(0.5F);
      }
   }

   public boolean matches(PlayerEntity playerEntity) {
      return !this.checkSub() && playerEntity.isUsingItem() && playerEntity.getActiveItem().contains(DataComponentTypes.BLOCKS_ATTACKS);
   }

   public boolean matches(ClientPlayerEntity clientPlayerEntity, PlayerEntity playerEntity) {
      Vec3d vec = clientPlayerEntity.getEntityPos().subtract(playerEntity.getEntityPos()).normalize();
      float fVal = playerEntity.getYaw();
      float fVal2 = playerEntity.getPitch();
      Vec3d vec2 = new Vec3d(
            -Math.sin(Math.toRadians(fVal)) * Math.cos(Math.toRadians(fVal2)),
            -Math.sin(Math.toRadians(fVal2)),
            Math.cos(Math.toRadians(fVal)) * Math.cos(Math.toRadians(fVal2))
         )
         .normalize();
      return vec2.dotProduct(vec) < 0.0;
   }

   public boolean matchesMain(ClientPlayerEntity clientPlayerEntity) {
      if (MC.getWindow() == null) {
         return false;
      }

      long longVal2 = MC.getWindow().getHandle();
      return (clientPlayerEntity.getOffHandStack().contains(DataComponentTypes.FOOD) || clientPlayerEntity.getOffHandStack().isOf(Items.SHIELD))
         && GlComponent3.computeInt(longVal2, 1) == 1;
   }

   public float computeFloatAlt(float f) {
      return (f % 360.0F + 540.0F) % 360.0F - 180.0F;
   }

   public boolean check_21() {
      try {
         if (MC.options != null && MC.options.attackKey != null && MC.options.attackKey.isPressed()) {
            return true;
         }

         if (GlComponent3.computeInt(MC.getWindow().getHandle(), 0) == 1) {
            return true;
         }
      } catch (Throwable err) {
      }

      try {
         if (MC.getWindow() != null) {
            return GlComponent3.computeInt(MC.getWindow().getHandle(), 0) == 1;
         }
      } catch (Throwable err2) {
      }

      return false;
   }

   public boolean check_13() {
      return MC.getWindow() != null && GlComponent3.computeIntAlt(MC.getWindow().getHandle(), 87) == 1;
   }

   public boolean check() {
      return MC.getWindow() != null && GlComponent3.computeIntAlt(MC.getWindow().getHandle(), 83) == 1;
   }

   public boolean checkExt() {
      return MC.getWindow() != null && GlComponent3.computeIntAlt(MC.getWindow().getHandle(), 65) == 1;
   }

   public boolean check_16() {
      return MC.getWindow() != null && GlComponent3.computeIntAlt(MC.getWindow().getHandle(), 68) == 1;
   }

   public boolean check_29() {
      return MC.getWindow() != null && GlComponent3.computeIntAlt(MC.getWindow().getHandle(), 32) == 1;
   }

   public boolean matches(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity, double d, boolean bl) {
      NetApi netApi = NetApi.get();
      boolean flag2 = netApi != null && !bl && this.ref_71 == SwordBotModule.Mode2.REF && !this.check() && this.matchesExtra(clientPlayerEntity, livingEntity, d);
      if (flag2 && this.count_70 >= this.count_127) {
         if (!this.flag_36) {
            this.flag_36 = true;
            this.count_126 = this.count_70;
         }

         netApi.apply(livingEntity, this.ref_36.getBoolean());
         boolean flag3 = netApi.check();
         boolean flag4 = Math.hypot(clientPlayerEntity.getVelocity().x, clientPlayerEntity.getVelocity().z) > 0.05;
         if (!this.flag_37 || flag4) {
            this.count_126 = this.count_70;
         }

         if ((!this.flag_37 || flag3) && this.count_70 - this.count_126 <= 15) {
            if (!flag3) {
               return false;
            }

            if (!this.flag_37) {
               MC.options.forwardKey.setPressed(this.check_13());
               MC.options.backKey.setPressed(false);
               MC.options.sprintKey.setPressed(false);
               this.updateCore();
               this.flag_37 = true;
            }

            return true;
         } else {
            this.updateMain();
            this.count_127 = this.count_70 + 80;
            return false;
         }
      } else {
         if (this.flag_36) {
            this.updateMain();
         }

         return false;
      }
   }

   public boolean matchesExtra(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity, double d) {
      double dVal = this.ref_34.getBoolean() ? this.ref_35.getDoubleMain() : this.refNext.getDoubleMain() + 4.0;
      if (d > dVal) {
         return false;
      }

      boolean flag2 = Math.abs(livingEntity.getY() - clientPlayerEntity.getY()) < 1.2 && clientPlayerEntity.canSee(livingEntity);
      return d <= 4.5 ? false : !flag2;
   }

   public void update_24() {
      if (this.flag_36) {
         this.flag_36 = false;
         this.flag_37 = false;
         NetApi netApi = NetApi.get();
         if (netApi != null) {
            netApi.update();
         }
      }
   }

   public void updateMain() {
      this.update_24();
      if (MC.options != null) {
         MC.options.forwardKey.setPressed(this.check_13());
         MC.options.backKey.setPressed(this.check());
         MC.options.leftKey.setPressed(this.checkExt());
         MC.options.rightKey.setPressed(this.check_16());
         MC.options.jumpKey.setPressed(this.check_29());
         MC.options.sprintKey.setPressed(false);
         if (this.flagSub || this.flag_9) {
            this.flagSub = this.flag_9 = false;
            MC.options.sneakKey.setPressed(false);
         }
      }
   }

   public record Entry(NetComponent10 ref, NetComponent3 refAlt, long[] longValArray) {

      public NetComponent10 refNext() {
         return this.ref;
      }

      public NetComponent3 refAltAlt() {
         return this.refAlt;
      }

      public long[] longValArrayAlt() {
         return this.longValArray;
      }
   }

   public enum Mode {
      REF,
      REFAlt,
      REFNext,
      REFMain,
      REFSub,
      REFExtra;
   }

   public enum Mode2 {
      REF,
      REFAlt,
      REFNext,
      REFMain,
      REFSub,
      REFExtra,
      REFCore,
      REFAux,
      REF_8,
      REF_9,
      REF_10,
      REF_11;
   }

   public enum Mode3 {
      REF,
      REFAlt,
      REFNext,
      REFMain;
   }
}
