package kuro.module.combat;

import java.util.ArrayList;
import java.util.List;
import kuro.core.cfg.CfgComponent11;
import kuro.core.cfg.CfgComponent15;
import kuro.core.cfg.CfgComponent16;
import kuro.core.cfg.CfgComponent2;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent3;
import kuro.core.world.WorldComponent7;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent3;
import kuro.event.KuroEvent5;
import kuro.event.KuroEvent6;
import kuro.input.InputComponent11;
import kuro.input.InputComponent13;
import kuro.input.InputComponent17;
import kuro.input.InputComponent5;
import kuro.module.combat.crystal.CrystalComponent2;
import kuro.module.combat.crystal.CrystalComponent4;
import kuro.module.combat.crystal.CrystalComponent5;
import kuro.module.combat.crystal.CrystalComponent6;
import kuro.module.combat.crystal.CrystalComponent7;
import kuro.module.combat.crystal.CrystalComponent8;
import kuro.module.combat.crystal.CrystalData;
import kuro.module.combat.crystal.CrystalMode;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gl.GlComponent2;
import kuro.render.gl.GlComponent5;
import kuro.render.gl.GlComponent6;
import kuro.render.gl.GlComponent8;
import kuro.render.gui.GuiComponent12;
import kuro.render.gui.GuiComponent18;
import kuro.render.gui.GuiComponent27;
import kuro.render.gui.GuiComponent28;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.consume.UseAction;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ClientTickEndC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public final class CrystalAuraModule extends RegistryComponent4 {
   public final WorldComponent3<CrystalAuraModule.Mode> ref = new WorldComponent3<>(
      "Priority", "Which player to crystal: nearest, weakest, least armoured, cheapest to rotate to, or best crystal damage.", CrystalAuraModule.Mode.REF
   );
   public final WorldComponent8 refAlt = new WorldComponent8(
      "Ignore Walls", "Keep targets behind blocks. Crystal damage does not need line of sight, only the break does.", true
   );
   public final WorldComponent8 refNext = new WorldComponent8("Target Mobs", "Also crystal mobs.", false);
   public final WorldComponent8 refMain = new WorldComponent8("Web Check", "Skip targets standing in cobwebs.", true);
   public final WorldComponent3<GuiComponent28.Mode> refSub = new WorldComponent3<>(
      "Obstruction",
      "ALL skips targets covered by another hitbox (boats, shulkers, players). CRYSTALS checks nothing: end crystals are our ammo.",
      GuiComponent28.Mode.aAk
   );
   public final WorldComponent8 refExtra = new WorldComponent8("Same Target", "Use the target other combat modules locked.", false);
   public final WorldComponent10 refCore = new WorldComponent10(
      "Break Range", "Reach for breaking crystals and for sword-hitting the target.", 3.0, 1.0, 6.0, 0.1
   );
   public final WorldComponent10 refAux = new WorldComponent10("Place Range", "Reach for placing obsidian and crystals.", 4.5, 1.0, 10.0, 0.1);
   public final WorldComponent8 ref_8 = new WorldComponent8("Auto Obsidian", "Place obsidian when there is no base to crystal yet.", true);
   public final WorldComponent7 ref_9 = new WorldComponent7("Place Delay", 0.0, 350.0, 0.0, 0.0, 5.0);
   public final WorldComponent7 ref_10 = new WorldComponent7("Break Delay", 0.0, 350.0, 0.0, 0.0, 5.0);
   public final WorldComponent8 ref_11 = new WorldComponent8(
      "Tower", "Pillar obsidian towards an airborne target so the crystal can sit right next to them.", false
   );
   public final WorldComponent10 ref_12 = new WorldComponent10(
      "Tower Height", "How far off the ground the target must be before tower runs.", 2.0, 1.0, 6.0, 0.5
   );
   public final WorldComponent10 ref_13 = new WorldComponent10("Tower Max", "Maximum height of the tower, in obsidian.", 4.0, 1.0, 8.0, 1.0);
   public final WorldComponent8 ref_14 = new WorldComponent8("Air Obsidian", "Place obsidian underneath an airborne target, then crystal them there.", true);
   public final WorldComponent10 ref_15 = new WorldComponent10(
      "Air Min Height", "How far off the ground the target must be for air placement.", 1.0, 0.5, 5.0, 0.5
   );
   public final WorldComponent8 ref_16 = new WorldComponent8(
      "Face Place", "Keep crystal pressure on low-health targets even when only weak hits are available.", true
   );
   public final WorldComponent10 ref_17 = new WorldComponent10("Face Place HP", "Target health below which face-placing starts.", 8.0, 1.0, 20.0, 0.5);
   public final WorldComponent8 ref_18 = new WorldComponent8(
      "Force Place",
      "A grounded target is never ignored: if nothing clears Min Target Damage, place the best self-safe crystal on an existing base anyway. Never builds new obsidian for this.",
      true
   );
   public final WorldComponent8 ref_19 = new WorldComponent8("Auto Switch", "Swap to crystals and obsidian automatically.", true);
   public final WorldComponent8 ref_20 = new WorldComponent8("Swap Back", "Return to your original hotbar slot when idle.", true);
   public final WorldComponent8 ref_21 = new WorldComponent8(
      "Spam", "Fire back-to-back: ignore Place/Break/Hit delays and assume every attack lands instead of waiting for the server.", true
   );
   public final WorldComponent8 ref_22 = new WorldComponent8(
      "Predict Attack",
      "Break a placed crystal by predicted entity id on the next tick instead of waiting for its spawn packet. If the guessed id lands on a dropped item or orb the vanilla server disconnects you; turn off on strict servers.",
      true
   );
   public final WorldComponent10 ref_23 = new WorldComponent10("Place Chance", "Chance to actually place.", 100.0, 0.0, 100.0, 1.0);
   public final WorldComponent10 ref_24 = new WorldComponent10("Break Chance", "Chance to actually break.", 100.0, 0.0, 100.0, 1.0);
   public final WorldComponent8 ref_25 = new WorldComponent8(
      "Hit Crystal",
      "Sword-hit the target first so the crystal catches them in the air, where it hurts far more. With both state toggles off the aura waits for your own hit, then crystals.",
      true
   );
   public final WorldComponent8 ref_26 = new WorldComponent8("Hit Crystal On Ground", "Use the launch combo when the target is standing.", true);
   public final WorldComponent8 ref_27 = new WorldComponent8("Hit Crystal Air", "Use the launch combo when the target is already airborne.", true);
   public final WorldComponent8 ref_28 = new WorldComponent8("Knockback Only", "Only launch with a sword that actually has Knockback.", true);
   public final WorldComponent7 ref_29 = new WorldComponent7("Hit Crystal Delay", 0.0, 1000.0, 0.0, 50.0, 5.0);
   public final WorldComponent10 ref_30 = new WorldComponent10("Aim Speed", "Rotation speed. 10 or higher is an instant snap.", 10.0, 0.1, 20.0, 0.1);
   public final WorldComponent10 ref_31 = new WorldComponent10(
      "Rotation Cost",
      "Damage given up per degree of rotation. Higher values prefer cheaper aim points. Zero ranks purely by damage, like Vape.",
      0.0,
      0.0,
      0.5,
      0.01
   );
   public final WorldComponent8 ref_32 = new WorldComponent8(
      "Reuse Aim Point", "Click the top face of the obsidian so the follow-up break needs no extra rotation.", true
   );
   public final WorldComponent10 ref_33 = new WorldComponent10(
      "Hold Ticks", "Ticks spent smoothly returning to your own view before releasing the rotation.", 3.0, 0.0, 10.0, 1.0
   );
   public final WorldComponent10 ref_34 = new WorldComponent10(
      "Min Target Damage", "Skip crystals that would do less than this to the target.", 6.0, 0.0, 20.0, 0.5
   );
   public final WorldComponent10 ref_35 = new WorldComponent10("Max Self Damage", "Never take more than this from our own crystal.", 19.0, 0.0, 20.0, 0.5);
   public final WorldComponent8 ref_36 = new WorldComponent8("Anti Suicide", "Never fire a crystal that could kill us.", true);
   public final WorldComponent10 ref_37 = new WorldComponent10(
      "Self Margin", "Extra damage the target must take over us before a crystal is worth it (0 = off).", 0.0, 0.0, 10.0, 0.5
   );
   public final WorldComponent8 ref_38 = new WorldComponent8("Anti Weakness", "Borrow a sword when Weakness would cancel our crystal breaks.", true);
   public final WorldComponent8 ref_39 = new WorldComponent8("Predict", "Extrapolate target movement when scoring crystals.", true);
   public final WorldComponent10 ref_40 = new WorldComponent10("Predict Ticks", "How many ticks of movement to extrapolate.", 1.0, 0.0, 4.0, 1.0);
   public final WorldComponent8 ref_41 = new WorldComponent8(
      "Predict Attack Pop",
      "Score placements against the knockback pop of the hit you just landed (0.4 up), so the follow-up crystal meets the target mid-air.",
      true
   );
   public final WorldComponent8 ref_42 = new WorldComponent8(
      "Rapid Fire", "More crystals: no place/break pacing and a lower damage floor, the way Vape's rapid-fire mode drops its efficiency bar.", true
   );
   public final WorldComponent8 ref_43 = new WorldComponent8("Pause On Eat", "Stop while eating or drinking.", true);
   public final WorldComponent8 ref_44 = new WorldComponent8("Stop On Kill", "Stop while a dead body is nearby.", true);
   public final WorldComponent8 ref_45 = new WorldComponent8("Reset On Teleport", "Drop pending actions when the server teleports us.", true);
   public final WorldComponent8 ref_46 = new WorldComponent8("Show Target", "Highlight the current target.", false);
   public final WorldComponent8 ref_47 = new WorldComponent8("Show Placements", "Draw the crystals the aura is considering.", false);
   public final WorldComponent8 ref_48 = new WorldComponent8("Debug", "Log every action to chat.", false);
   public static final MinecraftClient MC = MinecraftClient.getInstance();
   public static final double VALUE = 12.0;
   public static final long LONGVAL = 75L;
   public static final long LONGVALAlt = 50L;
   public static final long LONGVALNext = 25L;
   public static final long LONGVALMain = 400L;
   public static final long LONGVALSub = 1000L;
   public final CrystalComponent6 ref_49 = new CrystalComponent6();
   public final CrystalComponent2 ref_50 = new CrystalComponent2();
   public final CrystalComponent8 ref_51 = new CrystalComponent8();
   public LivingEntity livingEntity;
   public static final int COUNT = 3;
   public int count;
   public int countAlt = -1;
   public CrystalData ref_52;
   public boolean flag;
   public long longVal;
   public long longValAlt;
   public long longValNext;
   public long longValMain;
   public LivingEntity livingEntityAlt;
   public long longValSub;
   public boolean flagAlt;
   public BlockPos blockPos;
   public int countNext;
   public long longValExtra;
   public boolean flagNext;
   public boolean flagMain;
   public float amount;
   public float amountAlt;
   public float amountNext;
   public float amountMain;
   public boolean flagSub;
   public int countMain;
   public int countSub;
   public final List<CrystalData> list = new ArrayList<>();
   public static volatile long longValCore;
   public static volatile long longValAux = Long.MIN_VALUE;
   public static volatile long longVal_8 = -1L;
   public static volatile long longVal_9 = -1L;
   public boolean flagExtra;

   public CrystalAuraModule() {
      super("CrystalAura", "Places obsidian, crystals and detonates them. Pairs with KillAura.", RegistryMode.REF);
      this.ref_12.compute(this.ref_11::getBoolean);
      this.ref_13.compute(this.ref_11::getBoolean);
      this.ref_15.compute(this.ref_14::getBoolean);
      this.ref_17.compute(this.ref_16::getBoolean);
      this.ref_26.compute(this.ref_25::getBoolean);
      this.ref_27.compute(this.ref_25::getBoolean);
      this.ref_28.compute(this.ref_25::getBoolean);
      this.ref_29.compute(this.ref_25::getBoolean);
      this.ref_40.compute(this.ref_39::getBoolean);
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
         this.ref_13,
         this.ref_14,
         this.ref_15,
         this.ref_16,
         this.ref_17,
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
         this.ref_31,
         this.ref_32,
         this.ref_33,
         this.ref_34,
         this.ref_35,
         this.ref_36,
         this.ref_37,
         this.ref_38,
         this.ref_39,
         this.ref_40,
         this.ref_41,
         this.ref_42,
         this.ref_43,
         this.ref_44,
         this.ref_45,
         this.ref_46,
         this.ref_47,
         this.ref_48
      );
   }

   @Override
   public void update() {
      this.flagExtra = false;
      this.updateMain();
   }

   @Override
   public void updateAlt() {
      ClientPlayerEntity player2 = MC.player;
      if (this.flagMain) {
         if (player2 != null) {
            InputComponent11.apply(player2.getYaw(), player2.getPitch(), 10.0F, 20);
         }

         InputComponent11.updateCore();
      }

      this.flagExtra = this.ref_50.checkNext();
      this.updateMain();
      if (this.flagExtra) {
         if (player2 == null) {
            this.ref_50.apply(null);
            this.flagExtra = false;
         }
      }
   }

   public void updateMain() {
      this.livingEntity = null;
      this.ref_52 = null;
      this.flag = false;
      this.longVal = 0L;
      this.longValAlt = 0L;
      this.longValNext = 0L;
      this.longValMain = 0L;
      this.livingEntityAlt = null;
      this.longValSub = 0L;
      this.flagAlt = false;
      this.blockPos = null;
      this.countNext = 0;
      this.longValExtra = 0L;
      this.flagNext = false;
      this.flagMain = false;
      this.flagSub = false;
      this.countMain = 0;
      this.countSub = 0;
      this.list.clear();
      longValCore = 0L;
      longValAux = Long.MIN_VALUE;
      longVal_8 = -1L;
      longVal_9 = -1L;
      this.ref_49.update();
      this.ref_51.update();
      CrystalComponent4.update();
   }

   public PlayerEntity getPlayerEntity() {
      return this.livingEntity instanceof PlayerEntity player2 ? player2 : null;
   }

   public boolean check() {
      return this.check_36() && this.livingEntity != null;
   }

   public WorldComponent10 get_30() {
      return this.refCore;
   }

   public WorldComponent10 get_19() {
      return this.refAux;
   }

   public WorldComponent10 get_32() {
      return this.ref_31;
   }

   public WorldComponent10 get_11() {
      return this.ref_35;
   }

   public WorldComponent10 get_14() {
      return this.ref_34;
   }

   public WorldComponent8 get_24() {
      return this.ref_42;
   }

   public WorldComponent10 get_23() {
      return this.ref_37;
   }

   public WorldComponent10 get_16() {
      return this.ref_17;
   }

   public WorldComponent10 getAlt() {
      return this.ref_15;
   }

   public WorldComponent10 getExt() {
      return this.ref_12;
   }

   public WorldComponent10 get_21() {
      return this.ref_13;
   }

   public double computeDouble(LivingEntity livingEntity) {
      if (!this.ref_39.getBoolean()) {
         return 0.0;
      }

      double dVal = this.ref_40.getDoubleMain();
      if (livingEntity != null) {
         dVal += CrystalComponent6.computeDouble(livingEntity);
      }

      return dVal;
   }

   public boolean matches(LivingEntity livingEntity) {
      return this.ref_41.getBoolean() && this.matchesAlt(livingEntity);
   }

   public boolean matchesAlt(LivingEntity livingEntity) {
      return livingEntity != null && this.count > 0 && livingEntity.getId() == this.countAlt;
   }

   public void apply(LivingEntity livingEntity) {
      if (livingEntity != null) {
         this.countAlt = livingEntity.getId();
         this.count = 3;
      }
   }

   public WorldComponent7 get_36() {
      return this.ref_9;
   }

   public WorldComponent7 getExtra() {
      return this.ref_10;
   }

   public WorldComponent7 get_31() {
      return this.ref_29;
   }

   public WorldComponent8 getAux() {
      return this.ref_8;
   }

   public WorldComponent8 get_34() {
      return this.ref_11;
   }

   public WorldComponent8 getNext() {
      return this.ref_14;
   }

   public WorldComponent8 getEx() {
      return this.ref_16;
   }

   public WorldComponent8 getSub() {
      return this.ref_18;
   }

   public WorldComponent8 get_22() {
      return this.ref_19;
   }

   public WorldComponent8 get_25() {
      return this.ref_20;
   }

   public WorldComponent8 get_29() {
      return this.ref_21;
   }

   public WorldComponent8 get_12() {
      return this.ref_22;
   }

   public WorldComponent8 get_26() {
      return this.ref_36;
   }

   public WorldComponent8 get() {
      return this.ref_38;
   }

   public WorldComponent8 get_18() {
      return this.ref_32;
   }

   public WorldComponent8 get_28() {
      return this.ref_25;
   }

   public WorldComponent8 get_17() {
      return this.ref_26;
   }

   public WorldComponent8 get_10() {
      return this.ref_27;
   }

   public WorldComponent8 get_15() {
      return this.ref_28;
   }

   public WorldComponent8 get_13() {
      return this.refAlt;
   }

   public WorldComponent8 get_27() {
      return this.refNext;
   }

   public WorldComponent8 get_20() {
      return this.refMain;
   }

   public WorldComponent8 getCore() {
      return this.refExtra;
   }

   public WorldComponent3<GuiComponent28.Mode> get_35() {
      return this.refSub;
   }

   public WorldComponent3<CrystalAuraModule.Mode> get_33() {
      return this.ref;
   }

   @KuroEvent6(get = KuroEvent3.REF)
   public void apply(CfgComponent16 arg) {
      if (arg.get() == CfgComponent16.Mode.REF) {
         ClientPlayerEntity player2 = MC.player;
         if (player2 != null) {
            if (!this.check_36()) {
               if (this.flagExtra) {
                  if (MC.world == null) {
                     this.ref_50.apply(null);
                     this.flagExtra = false;
                  } else if (this.matchesNext(player2)) {
                     this.ref_50.apply(player2);
                     this.flagExtra = false;
                  }
               }
            } else if (MC.world != null) {
               if (this.count > 0) {
                  this.count--;
               }

               boolean flag2 = !GuiComponent18.matches(MC)
                  && !player2.isDead()
                  && !player2.isGliding()
                  && MC.interactionManager != null
                  && !MC.interactionManager.isBreakingBlock()
                  && (!this.ref_43.getBoolean() || !this.matchesAlt(player2))
                  && (!this.ref_44.getBoolean() || !this.ref_50.checkMain());
               long longVal2 = System.currentTimeMillis();
               Vec3d vec = null;
               boolean flag3 = false;
               boolean flag4 = false;
               if (flag2) {
                  LivingEntity living = this.ref_49.computeLivingEntity(this, player2);
                  if (living != this.livingEntity) {
                     this.updateNext();
                     this.longValMain = 0L;
                  }

                  this.livingEntity = living;
                  boolean flag5 = !player2.isUsingItem() && !player2.isBlocking();
                  if (this.livingEntityAlt != null) {
                     if (longVal2 <= this.longValSub && this.livingEntityAlt == this.livingEntity && this.livingEntityAlt.isAlive()) {
                        Vec3d vec2 = player2.getEyePos();
                        float fVal = this.flagSub ? this.amountNext : player2.getYaw();
                        float fVal2 = this.flagSub ? this.amountMain : player2.getPitch();
                        vec = CrystalComponent5.computeVec3d(
                           vec2, computeVec3d(fVal, fVal2), this.livingEntityAlt, this.refCore.getDoubleMain(), this.computeDouble(this.livingEntityAlt)
                        );
                        this.apply(player2, vec, longVal2);
                        return;
                     }

                     this.livingEntityAlt = null;
                  }

                  if (this.livingEntity != null) {
                     this.apply(player2, longVal2);
                     if (this.ref_52 == null && longVal2 >= this.longValAlt) {
                        this.ref_52 = this.compute(player2);
                        if (this.ref_52 == null) {
                           this.longValAlt = longVal2 + 50L;
                        }
                     }

                     if (this.ref_47.getBoolean()) {
                        this.list.clear();
                        if (this.ref_52 != null) {
                           this.list.add(this.ref_52);
                        }
                     }

                     boolean flag6 = this.ref_52 != null
                        && this.ref_52.check()
                        && this.ref_52.getFloatAlt() >= this.livingEntity.getHealth() + this.livingEntity.getAbsorptionAmount();
                     boolean flag7 = this.ref_52 != null && this.ref_52.checkAlt() && this.ref_50.check();
                     flag3 = flag5
                        && !this.flag
                        && longVal2 >= this.longVal
                        && longVal2 >= this.longValNext
                        && this.ref_51.matchesAlt(this, player2, this.livingEntity, this.ref_50, flag6, flag7);
                     flag4 = flag5
                        && !flag3
                        && !this.flag
                        && longVal2 >= this.longVal
                        && longVal2 >= this.longValNext
                        && this.ref_51.matchesNext(this, player2, this.livingEntity, this.ref_50, flag6, flag7);
                     if (flag3 || flag4) {
                        Vec3d vec3 = player2.getEyePos();
                        float fVal3 = this.flagSub ? this.amountNext : player2.getYaw();
                        float fVal4 = this.flagSub ? this.amountMain : player2.getPitch();
                        vec = CrystalComponent5.computeVec3d(
                           vec3, computeVec3d(fVal3, fVal4), this.livingEntity, this.refCore.getDoubleMain(), this.computeDouble(this.livingEntity)
                        );
                     } else if (this.ref_52 != null) {
                        vec = this.ref_52.vec3dAltAlt();
                     }
                  } else {
                     this.updateNext();
                     if (this.ref_47.getBoolean()) {
                        this.list.clear();
                     }
                  }
               } else {
                  this.livingEntity = null;
                  this.updateNext();
                  if (this.ref_47.getBoolean()) {
                     this.list.clear();
                  }
               }

               if (flag2 && this.livingEntity != null && this.livingEntity.isAlive()) {
                  this.apply(player2, this.livingEntity, vec, flag3, flag4);
               } else if (flag2) {
                  this.apply(player2);
               }

               this.apply(player2, vec, longVal2);
            }
         }
      }
   }

   public void apply(ClientPlayerEntity clientPlayerEntity) {
      if (!this.flagMain && this.ref_50.checkNext() && this.matchesNext(clientPlayerEntity)) {
         this.ref_50.apply(clientPlayerEntity);
      }
   }

   public void apply(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity, Vec3d vec3d, boolean bl, boolean bl2) {
      long longVal2 = System.currentTimeMillis();
      if (bl) {
         this.flagAlt = true;

         boolean flag2;
         try {
            flag2 = this.ref_51.matches(this, clientPlayerEntity, livingEntity, this.ref_50);
         } finally {
            this.flagAlt = false;
         }

         if (flag2) {
            KillAuraModule killAuraModule = RegistryComponent.REF.compute(KillAuraModule.class);
            if (this.ref_51.check() && killAuraModule != null && killAuraModule.check_36() && livingEntity != null) {
               this.livingEntityAlt = livingEntity;
               this.longValSub = longVal2 + (this.ref_21.getBoolean() ? 50L : 100L);
            }

            this.longValNext = longVal2 + (this.ref_21.getBoolean() ? 100L : 400L);
            this.longVal = longVal2 + (this.ref_21.getBoolean() ? 0L : (long)this.ref_29.getDoubleSub());
            if (this.ref_48.getBoolean()) {
               this.apply("hit", livingEntity.getName().getString());
            }
         } else {
            this.longValNext = longVal2 + (this.ref_21.getBoolean() ? 50L : 100L);
            this.longVal = longVal2 + (this.ref_21.getBoolean() ? 0L : 20L);
         }
      } else if (!bl2) {
         if (this.ref_52 == null) {
            this.apply(clientPlayerEntity);
         } else if (this.flag) {
            if (!this.matches(clientPlayerEntity)) {
               if (longVal2 >= this.longVal) {
                  if (!this.ref_52.checkAlt()) {
                     this.flag = false;
                  } else if (this.matches(clientPlayerEntity, this.ref_52.vec3dAltAlt())) {
                     this.matches(clientPlayerEntity, this.ref_52);
                  }
               }
            }
         } else if (longVal2 >= this.longVal) {
            if (this.matches(clientPlayerEntity, vec3d)) {
               if (this.matches(this.ref_52.refAlt())) {
                  this.matches(clientPlayerEntity, this.ref_52);
               }
            }
         }
      }
   }

   public boolean matchesNext(ClientPlayerEntity clientPlayerEntity) {
      return clientPlayerEntity != null && !clientPlayerEntity.hasVehicle() && (MC.interactionManager == null || !MC.interactionManager.isBreakingBlock());
   }

   public static boolean checkAlt() {
      return longVal_9 == longValCore;
   }

   public static boolean checkMain() {
      return longVal_8 == longValCore;
   }

   public void updateNext() {
      this.ref_52 = null;
      this.flag = false;
      this.longValAlt = 0L;
      this.blockPos = null;
      this.countNext = 0;
      this.longValExtra = 0L;
      this.flagNext = false;
   }

   public void apply(ClientPlayerEntity clientPlayerEntity, long l) {
      if (this.ref_52 != null && this.livingEntity != null) {
         Vec3d vec = clientPlayerEntity.getEyePos();
         float fVal = this.flagSub ? this.amountNext : clientPlayerEntity.getYaw();
         float fVal2 = this.flagSub ? this.amountMain : clientPlayerEntity.getPitch();
         switch (this.ref_52.refAlt()) {
            case REFMain:
               BlockPos blockPos2 = this.ref_52.blockPosAlt();
               if (blockPos2 == null) {
                  this.updateNext();
                  return;
               }

               if (this.ref_50.matchesNext(blockPos2)) {
                  CrystalData crystalData = this.ref_50.check()
                     ? CrystalComponent7.computeNext(this, clientPlayerEntity, this.livingEntity, blockPos2, fVal, fVal2)
                     : null;
                  if (crystalData == null) {
                     this.updateNext();
                  } else {
                     this.ref_52 = crystalData;
                     this.flag = false;
                     this.longVal = l;
                  }

                  return;
               }

               BlockState state = MC.world.getBlockState(blockPos2);
               if (!state.isAir() && !state.isReplaceable()) {
                  this.updateNext();
                  return;
               }

               if (vec.squaredDistanceTo(CrystalComponent5.computeVec3dAlt(blockPos2)) > this.refAux.getDoubleMain() * this.refAux.getDoubleMain()) {
                  this.updateNext();
                  return;
               }

               if (!CrystalComponent7.matches(clientPlayerEntity, CrystalComponent5.computeVec3dAlt(blockPos2), this.refCore.getDoubleMain())) {
                  this.updateNext();
                  return;
               }

               if (!matches(MC.world.getOtherEntities(null, new Box(blockPos2)))) {
                  this.updateNext();
               }
               break;
            case REFNext:
               BlockPos blockPos3 = this.ref_52.blockPosAlt();
               if (blockPos3 == null) {
                  this.updateNext();
                  return;
               }

               if (this.ref_50.matchesAlt(blockPos3)) {
                  CrystalData crystalData2 = CrystalComponent7.computeAlt(this, clientPlayerEntity, this.livingEntity, blockPos3, fVal, fVal2);
                  if (crystalData2 == null) {
                     this.updateNext();
                  } else {
                     this.ref_52 = crystalData2;
                     this.flag = false;
                     this.longVal = l;
                  }

                  return;
               }

               if (!CrystalComponent7.matchesAlt(blockPos3)) {
                  this.updateNext();
                  return;
               }

               if (vec.squaredDistanceTo(CrystalComponent5.computeVec3dAlt(blockPos3)) > this.refAux.getDoubleMain() * this.refAux.getDoubleMain()
                  || !CrystalComponent7.matches(clientPlayerEntity, CrystalComponent5.computeVec3dAlt(blockPos3), this.refCore.getDoubleMain())) {
                  this.updateNext();
               }
               break;
            case REF:
               EndCrystalEntity endCrystalEntity = this.ref_52.endCrystalEntityAlt();
               if (this.ref_50.matchesAlt(endCrystalEntity)) {
                  this.updateNext();
                  return;
               }

               if (endCrystalEntity == null) {
                  this.updateNext();
                  return;
               }

               Vec3d vec2 = new Vec3d(
                  Math.clamp(vec.x, endCrystalEntity.getBoundingBox().minX, endCrystalEntity.getBoundingBox().maxX),
                  Math.clamp(vec.y, endCrystalEntity.getBoundingBox().minY, endCrystalEntity.getBoundingBox().maxY),
                  Math.clamp(vec.z, endCrystalEntity.getBoundingBox().minZ, endCrystalEntity.getBoundingBox().maxZ)
               );
               if (vec.distanceTo(vec2) > this.refCore.getDoubleMain() + 0.5) {
                  this.updateNext();
               }
         }
      }
   }

   public CrystalData compute(ClientPlayerEntity clientPlayerEntity) {
      if (this.livingEntity == null) {
         return null;
      }

      if (this.checkNext()) {
         return null;
      }

      float fVal = this.flagSub ? this.amountNext : clientPlayerEntity.getYaw();
      float fVal2 = this.flagSub ? this.amountMain : clientPlayerEntity.getPitch();
      CrystalData crystalData = CrystalComponent7.computeAlt(this, clientPlayerEntity, this.livingEntity, fVal, fVal2);
      CrystalData crystalData2;
      if (crystalData != null && this.matches(this.livingEntity) && crystalData.getFloatAlt() < this.livingEntity.getHealth() + this.livingEntity.getAbsorptionAmount()) {
         crystalData2 = CrystalComponent7.compute(this, clientPlayerEntity, this.livingEntity, fVal, fVal2);
         if (crystalData2 == null) {
            crystalData2 = crystalData;
         }
      } else if (crystalData != null) {
         crystalData2 = crystalData;
      } else {
         crystalData2 = CrystalComponent7.compute(this, clientPlayerEntity, this.livingEntity, fVal, fVal2);
      }

      return this.compute(crystalData2);
   }

   public void apply(BlockPos blockPos) {
      if (this.ref_22.getBoolean() && blockPos != null && MC.world != null && CrystalComponent4.getIntAlt() > 0) {
         this.blockPos = blockPos;
         this.countNext = CrystalComponent4.getInt();
         this.longValExtra = CrystalComponent4.getLong();
         this.flagNext = true;
      } else {
         this.flagNext = false;
      }
   }

   public boolean matches(ClientPlayerEntity clientPlayerEntity) {
      if (!this.flagNext || !this.ref_22.getBoolean()) {
         return false;
      }

      if (MC.world != null && clientPlayerEntity != null) {
         if (this.ref_52 == null || this.ref_52.refAlt() != CrystalMode.REFNext) {
            this.flagNext = false;
            return false;
         }

         if (this.blockPos == null || !this.blockPos.equals(this.ref_52.blockPosAlt())) {
            this.flagNext = false;
            return false;
         }

         if (this.ref_50.matchesAlt(this.blockPos)) {
            this.flagNext = false;
            return false;
         }

         if (CrystalComponent4.getLong() != this.longValExtra) {
            this.flagNext = false;
            return false;
         }

         if (this.countNext <= 0 || this.countNext != CrystalComponent4.getInt()) {
            this.flagNext = false;
            return false;
         }

         if (MC.world.getEntityById(this.countNext) != null) {
            this.flagNext = false;
            return false;
         }

         if (!this.matches(clientPlayerEntity, CrystalComponent5.computeVec3dAlt(this.blockPos))) {
            return false;
         }

         this.flagNext = false;
         GuiComponent12.apply(GlComponent6.computePlayerInteractEntityC2SPacket(this.countNext));
         GlComponent5.apply(clientPlayerEntity, Hand.MAIN_HAND);
         clientPlayerEntity.resetTicksSince();
         CrystalComponent4.applyAlt(this.countNext);
         this.ref_52 = null;
         this.flag = false;
         this.longValNext = 0L;
         if (this.ref_48.getBoolean()) {
            this.apply("predict", "id=" + this.countNext + " base=" + this.blockPos);
         }

         return true;
      } else {
         return false;
      }
   }

   public static boolean matches(List<Entity> list) {
      for (Entity entity2 : list) {
         if (!CrystalComponent4.matches(entity2)) {
            return false;
         }
      }

      return true;
   }

   public CrystalData compute(CrystalData arg) {
      if (arg == null) {
         return null;
      }

      return switch (arg.refAlt()) {
         case REFMain -> this.ref_50.checkAlt() && this.ref_50.check() ? arg : null;
         case REFNext -> this.ref_50.check() ? arg : null;
         default -> arg;
      };
   }

   public boolean checkNext() {
      return this.ref_25.getBoolean() && !this.ref_26.getBoolean() && !this.ref_27.getBoolean() && System.currentTimeMillis() >= this.longValMain;
   }

   public boolean matches(ClientPlayerEntity clientPlayerEntity, CrystalData arg) {
      long longVal2 = System.currentTimeMillis();

      boolean flag2 = switch (arg.refAlt()) {
         case REFMain -> this.ref_50.matches(clientPlayerEntity, arg, this.ref_19.getBoolean());
         case REFNext -> this.ref_50.matchesAlt(clientPlayerEntity, arg, this.ref_19.getBoolean());
         case REF -> {
            EndCrystalEntity endCrystalEntity = arg.endCrystalEntityAlt();
            yield endCrystalEntity != null && this.ref_50.matches(clientPlayerEntity, endCrystalEntity, this.ref_38.getBoolean(), this.ref_19.getBoolean());
         }
         case REFAlt -> false;
      };
      if (!flag2) {
         this.longVal = longVal2 + (this.ref_21.getBoolean() ? 25L : 75L);
         return false;
      }

      switch (arg.refAlt()) {
         case REFMain:
            this.flag = true;
            break;
         case REFNext:
            this.flag = true;
            this.apply(arg.blockPosAlt());
            break;
         case REF:
            if (arg.endCrystalEntityAlt() != null) {
               CrystalComponent4.apply(arg.endCrystalEntityAlt());
               CrystalOptimizerModule crystalOptimizerModule = RegistryComponent.REF.compute(CrystalOptimizerModule.class);
               if (crystalOptimizerModule != null && crystalOptimizerModule.check_36()) {
                  crystalOptimizerModule.apply(arg.endCrystalEntityAlt());
               }
            }

            this.ref_52 = null;
            this.flag = false;
            this.longValNext = 0L;
         case REFAlt:
      }

      this.longVal = !this.ref_42.getBoolean() && !this.matches(this.livingEntity)
         ? longVal2 + this.computeLong(arg.refAlt() == CrystalMode.REF ? this.ref_10 : this.ref_9)
         : longVal2;
      if (this.ref_48.getBoolean()) {
         this.apply(
            arg.refAlt().name().toLowerCase(),
            String.format(
               "base=%s dmg=%.1f self=%.1f cost=%.0f eff=%.0f%%",
               arg.blockPosAlt(),
               arg.getFloatAlt(),
               arg.getFloat(),
               arg.valueAltAlt(),
               arg.amountAltAlt() * 100.0F
            )
         );
      }

      return true;
   }

   public void apply(ClientPlayerEntity clientPlayerEntity, Vec3d vec3d, long l) {
      boolean flag2 = this.livingEntity != null && vec3d != null;
      if (flag2) {
         this.countMain = this.ref_33.getInt();
         this.countSub = this.countMain + 12;
         this.flagMain = true;
         InputComponent5 inputComponent5 = CrystalComponent5.compute(clientPlayerEntity.getEyePos(), vec3d, clientPlayerEntity.getYaw(), clientPlayerEntity.getPitch());
         this.amount = inputComponent5.getFloat();
         this.amountAlt = inputComponent5.getFloatAlt();
      } else if (this.flagMain) {
         this.amount = clientPlayerEntity.getYaw();
         this.amountAlt = clientPlayerEntity.getPitch();
      }

      if (this.flagMain) {
         float fVal = this.ref_21.getBoolean() ? 10.0F : this.ref_30.getDoubleMain().floatValue();
         int num = flag2 ? 10 : 1;
         InputComponent11.apply(this.amount, this.amountAlt, fVal, num);
         this.amountNext = this.amount;
         this.amountMain = this.amountAlt;
         this.flagSub = true;
         if (!flag2) {
            if (this.countMain > 0) {
               this.countMain--;
            } else {
               float fVal2 = Math.abs(InputComponent11.computeFloat(this.amount, InputComponent11.getFloatAux()))
                  + Math.abs(this.amountAlt - InputComponent11.getFloatSub());
               if (fVal2 < 1.0F || this.countMain < -this.countSub) {
                  this.flagMain = false;
                  this.flagSub = false;
               }

               this.countMain--;
            }
         }
      }
   }

   public boolean matches(ClientPlayerEntity clientPlayerEntity, Vec3d vec3d) {
      return vec3d != null && InputComponent17.checkAlt()
         ? CrystalComponent5.matches(clientPlayerEntity.getEyePos(), vec3d, InputComponent17.getFloatAlt(), InputComponent17.getFloat(), 12.0)
         : false;
   }

   public static Vec3d computeVec3d(float f, float g) {
      return InputComponent13.computeVec3d(new InputComponent5(f, g));
   }

   public boolean matches(CrystalMode arg) {
      double dVal = arg == CrystalMode.REF ? this.ref_24.getDoubleMain() : this.ref_23.getDoubleMain();
      return dVal >= 100.0 || Math.random() * 100.0 < dVal;
   }

   public long computeLong(WorldComponent7 arg) {
      return this.ref_21.getBoolean() ? 0L : (long)arg.getDoubleSub();
   }

   public boolean matchesAlt(ClientPlayerEntity clientPlayerEntity) {
      if (clientPlayerEntity.isUsingItem()) {
         UseAction useAction = clientPlayerEntity.getActiveItem().getItem().getUseAction(clientPlayerEntity.getActiveItem());
         if (useAction == UseAction.EAT || useAction == UseAction.DRINK) {
            return true;
         }
      }

      if (MC.options.useKey.isPressed()) {
         for (Hand hand : Hand.values()) {
            ItemStack stack = clientPlayerEntity.getStackInHand(hand);
            if (!stack.isEmpty()) {
               UseAction useAction2 = stack.getItem().getUseAction(stack);
               if (useAction2 == UseAction.EAT || useAction2 == UseAction.DRINK) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   public void apply(String string, String string2) {
      GuiComponent27.applyNext("[CrystalAura] " + string + " " + string2);
   }

   @KuroEvent6
   public void apply(CfgComponent15 arg) {
      if (this.check_36() && !this.flagAlt) {
         if (arg.getLivingEntity() instanceof LivingEntity living) {
            this.apply(living);
         }

         if (this.livingEntityAlt != null && arg.getLivingEntity() == this.livingEntityAlt) {
            this.livingEntityAlt = null;
            this.longValSub = 0L;
         }

         if (this.livingEntity != null && arg.getLivingEntity() == this.livingEntity) {
            this.longVal = 0L;
            this.longValMain = System.currentTimeMillis() + 1000L;
         }
      }
   }

   @KuroEvent6(get = KuroEvent3.REFSub, check = true)
   public void apply(CfgComponent2 arg) {
      if (!arg.checkSub()) {
         if (arg.checkNext()) {
            this.apply(arg.getPacket());
         } else if (this.check_36() && arg.get() == CfgComponent2.Mode.REFAlt) {
            if (arg.getPacket() instanceof EntitySpawnS2CPacket entitySpawnS2CPacket) {
               CrystalComponent4.apply(entitySpawnS2CPacket.getEntityId());
            } else if (this.ref_45.getBoolean()) {
               if (arg.getPacket() instanceof PlayerPositionLookS2CPacket) {
                  this.updateNext();
                  this.longVal = System.currentTimeMillis() + 100L;
               }
            }
         }
      }
   }

   public void apply(Packet<?> packet) {
      if (packet instanceof PlayerMoveC2SPacket) {
         longValCore++;
         longValAux = KuroEvent5.getLongAlt();
      } else if (packet instanceof ClientTickEndC2SPacket) {
         long longVal2 = KuroEvent5.getLongAlt();
         if (longValAux != longVal2) {
            longValCore++;
            longValAux = longVal2;
         }
      } else if (this.check_36()) {
         long longVal3 = longValCore;
         if (packet instanceof PlayerInteractEntityC2SPacket) {
            longVal_8 = longVal3;
         }

         if (packet instanceof PlayerInteractBlockC2SPacket) {
            longVal_9 = longVal3;
         }
      }
   }

   @KuroEvent6
   public void apply(CfgComponent11 arg) {
      if (this.check_36() && MC.player != null && MC.world != null) {
         if (this.ref_47.getBoolean() || this.ref_46.getBoolean()) {
            Vec3d vec = GlComponent2.computeCamera(MC.gameRenderer).getCameraPos();
            net.minecraft.client.util.math.MatrixStack.Entry mapEntry = new net.minecraft.client.util.math.MatrixStack.Entry();
            RenderLayer renderLayer = RenderLayers.lines();
            BufferBuilder bufferBuilder = GlComponent8.computeBufferBuilder(new BufferAllocator(1536), renderLayer);
            boolean flag2 = false;
            if (this.ref_46.getBoolean() && this.livingEntity != null) {
               Box box2 = this.livingEntity.getBoundingBox().expand(0.08);
               flag2 |= this.matches(bufferBuilder, mapEntry, box2, vec, 1.0F, 0.35F, 0.35F, 0.7F);
            }

            if (this.ref_47.getBoolean()) {
               for (CrystalData crystalData : this.list) {
                  float fVal;
                  float fVal2;
                  float fVal3;
                  switch (crystalData.refAlt()) {
                     case REFNext:
                        fVal = 0.33F;
                        fVal2 = 1.0F;
                        fVal3 = 0.33F;
                        break;
                     case REF:
                        fVal = 1.0F;
                        fVal2 = 0.33F;
                        fVal3 = 0.33F;
                        break;
                     default:
                        fVal = 0.33F;
                        fVal2 = 0.6F;
                        fVal3 = 1.0F;
                  }

                  flag2 |= this.matches(bufferBuilder, mapEntry, new Box(crystalData.blockPosAlt()), vec, fVal, fVal2, fVal3, 0.8F);
               }
            }

            if (flag2) {
               try {
                  bufferBuilder.endNullable();
               } catch (Throwable err) {
               }
            }
         }
      }
   }

   public boolean matches(
      VertexConsumer vertexConsumer, net.minecraft.client.util.math.MatrixStack.Entry entry, Box box, Vec3d vec3d, float f, float g, float h, float i
   ) {
      float fVal = (float)(box.minX - vec3d.x);
      float fVal2 = (float)(box.minY - vec3d.y);
      float fVal3 = (float)(box.minZ - vec3d.z);
      float fVal4 = (float)(box.maxX - vec3d.x);
      float fVal5 = (float)(box.maxY - vec3d.y);
      float fVal6 = (float)(box.maxZ - vec3d.z);
      float[][] fValArr = new float[][]{
         {fVal, fVal2, fVal3},
         {fVal4, fVal2, fVal3},
         {fVal4, fVal2, fVal6},
         {fVal, fVal2, fVal6},
         {fVal, fVal5, fVal3},
         {fVal4, fVal5, fVal3},
         {fVal4, fVal5, fVal6},
         {fVal, fVal5, fVal6}
      };
      int[][] numArr = new int[][]{{0, 1}, {1, 2}, {2, 3}, {3, 0}, {4, 5}, {5, 6}, {6, 7}, {7, 4}, {0, 4}, {1, 5}, {2, 6}, {3, 7}};

      for (int[] numArr2 : numArr) {
         for (int num : numArr2) {
            vertexConsumer.vertex(entry, fValArr[num][0], fValArr[num][1], fValArr[num][2]).color(f, g, h, i);
         }
      }

      return true;
   }

   public enum Mode {
      REF,
      REFAlt,
      REFNext,
      REFMain,
      REFSub,
      REFExtra;
   }
}
