package kuro.module.world;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Locale;
import java.util.Set;
import kuro.core.cfg.CfgComponent9;
import kuro.core.io.IoComponent5;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.fluid.FluidState;
import net.minecraft.registry.Registries;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.util.Identifier;

public class WorldComponent36 extends RegistryComponent4 {
   public final kuro.core.world.WorldComponent8 ref = new kuro.core.world.WorldComponent8("Diamond", "Diamond ore", true);
   public final kuro.core.world.WorldComponent8 refAlt = new kuro.core.world.WorldComponent8("Ancient Debris", "Ancient debris and netherite blocks", true);
   public final kuro.core.world.WorldComponent8 refNext = new kuro.core.world.WorldComponent8("Emerald", "Emerald ore", true);
   public final kuro.core.world.WorldComponent8 refMain = new kuro.core.world.WorldComponent8("Gold", "Gold ore", true);
   public final kuro.core.world.WorldComponent8 refSub = new kuro.core.world.WorldComponent8("Iron", "Iron ore", true);
   public final kuro.core.world.WorldComponent8 refExtra = new kuro.core.world.WorldComponent8("Redstone", "Redstone ore", false);
   public final kuro.core.world.WorldComponent8 refCore = new kuro.core.world.WorldComponent8("Lapis", "Lapis ore", false);
   public final kuro.core.world.WorldComponent8 refAux = new kuro.core.world.WorldComponent8("Coal", "Coal ore", false);
   public final kuro.core.world.WorldComponent8 ref_8 = new kuro.core.world.WorldComponent8("Copper", "Copper ore", false);
   public final kuro.core.world.WorldComponent8 ref_9 = new kuro.core.world.WorldComponent8("Quartz", "Nether quartz ore", false);
   public final kuro.core.world.WorldComponent8 ref_10 = new kuro.core.world.WorldComponent8("Nether Gold", "Nether gold ore", true);
   public final kuro.core.world.WorldComponent8 ref_11 = new kuro.core.world.WorldComponent8("Raw Ore Blocks", "Raw iron, copper and gold blocks", true);
   public final kuro.core.world.WorldComponent8 ref_12 = new kuro.core.world.WorldComponent8("Gilded Blackstone", "Gilded blackstone", false);
   public final kuro.core.world.WorldComponent8 ref_13 = new kuro.core.world.WorldComponent8("Amethyst", "Budding amethyst and geode blocks", false);
   public final kuro.core.world.WorldComponent8 ref_14 = new kuro.core.world.WorldComponent8("Spawners", "Mob spawners, trial spawners and vaults", true);
   public final kuro.core.world.WorldComponent8 ref_15 = new kuro.core.world.WorldComponent8("Storage", "Chests, barrels and shulkers", true);
   public final kuro.core.world.WorldComponent8 ref_16 = new kuro.core.world.WorldComponent8("Portals", "End portal frames and nether portals", false);
   public final kuro.core.world.WorldComponent5 ref_17 = new kuro.core.world.WorldComponent5(
      "Extra Blocks", "More block ids, comma separated (obsidian, minecraft:tnt)", ""
   );
   public final kuro.core.world.WorldComponent8 ref_18 = new kuro.core.world.WorldComponent8("Exposed Only", "Only blocks that touch air or water", false);
   public final kuro.core.world.WorldComponent8 ref_19 = new kuro.core.world.WorldComponent8("Lava", "Keep lava visible", true);
   public final kuro.core.world.WorldComponent8 ref_20 = new kuro.core.world.WorldComponent8("Water", "Keep water visible", false);
   public final kuro.core.world.WorldComponent8 ref_21 = new kuro.core.world.WorldComponent8("Fullbright", "Light every shown block fully", true);
   public final kuro.core.world.WorldComponent10 ref_22 = new kuro.core.world.WorldComponent10(
      "Opacity", "How see-through other blocks are. 0 hides them completely", 10.0, 0.0, 100.0, 1.0
   );
   public WorldComponent36.Entry ref_23;
   public boolean flag;

   public WorldComponent36() {
      super("XRay", "Shows the blocks you pick through everything else", RegistryMode.REFMain);
      kuro.core.world.WorldComponent8[] worldComponent8Arr = new kuro.core.world.WorldComponent8[]{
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
         this.ref_16
      };
      this.apply(worldComponent8Arr);
      this.apply(this.ref_22, this.ref_17, this.ref_18, this.ref_19, this.ref_20, this.ref_21);

      for (kuro.core.world.WorldComponent8 worldComponent8 : worldComponent8Arr) {
         worldComponent8.computeAlt(boolean_ -> this.flag = true);
      }

      this.ref_17.compute(string -> this.flag = true);
      this.ref_18.computeAlt(boolean_ -> this.flag = true);
      this.ref_19.computeAlt(boolean_ -> this.flag = true);
      this.ref_20.computeAlt(boolean_ -> this.flag = true);
      this.ref_21.computeAlt(boolean_ -> this.flag = true);
      this.ref_22.computeAlt(double_ -> this.flag = true);
   }

   @Override
   public void update() {
      this.updateNext();
      this.updateMain();
   }

   @Override
   public void updateAlt() {
      IoComponent5.apply(this.ref_23);
      this.ref_23 = null;
      this.flag = false;
      this.updateMain();
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (arg.checkNext() && this.flag) {
         this.updateNext();
         this.updateMain();
      }
   }

   public void updateNext() {
      this.flag = false;
      Set set2 = Collections.newSetFromMap(new IdentityHashMap());
      if (this.ref.getBoolean()) {
         apply(set2, Blocks.DIAMOND_ORE, Blocks.DEEPSLATE_DIAMOND_ORE);
      }

      if (this.refAlt.getBoolean()) {
         apply(set2, Blocks.ANCIENT_DEBRIS, Blocks.NETHERITE_BLOCK);
      }

      if (this.refNext.getBoolean()) {
         apply(set2, Blocks.EMERALD_ORE, Blocks.DEEPSLATE_EMERALD_ORE);
      }

      if (this.refMain.getBoolean()) {
         apply(set2, Blocks.GOLD_ORE, Blocks.DEEPSLATE_GOLD_ORE);
      }

      if (this.refSub.getBoolean()) {
         apply(set2, Blocks.IRON_ORE, Blocks.DEEPSLATE_IRON_ORE);
      }

      if (this.refExtra.getBoolean()) {
         apply(set2, Blocks.REDSTONE_ORE, Blocks.DEEPSLATE_REDSTONE_ORE);
      }

      if (this.refCore.getBoolean()) {
         apply(set2, Blocks.LAPIS_ORE, Blocks.DEEPSLATE_LAPIS_ORE);
      }

      if (this.refAux.getBoolean()) {
         apply(set2, Blocks.COAL_ORE, Blocks.DEEPSLATE_COAL_ORE);
      }

      if (this.ref_8.getBoolean()) {
         apply(set2, Blocks.COPPER_ORE, Blocks.DEEPSLATE_COPPER_ORE);
      }

      if (this.ref_9.getBoolean()) {
         apply(set2, new Block[]{Blocks.NETHER_QUARTZ_ORE});
      }

      if (this.ref_10.getBoolean()) {
         apply(set2, new Block[]{Blocks.NETHER_GOLD_ORE});
      }

      if (this.ref_11.getBoolean()) {
         apply(set2, Blocks.RAW_GOLD_BLOCK, Blocks.RAW_IRON_BLOCK, Blocks.RAW_COPPER_BLOCK);
      }

      if (this.ref_12.getBoolean()) {
         apply(set2, new Block[]{Blocks.GILDED_BLACKSTONE});
      }

      if (this.ref_13.getBoolean()) {
         apply(
            set2,
            Blocks.BUDDING_AMETHYST,
            Blocks.AMETHYST_BLOCK,
            Blocks.AMETHYST_CLUSTER,
            Blocks.LARGE_AMETHYST_BUD,
            Blocks.MEDIUM_AMETHYST_BUD,
            Blocks.SMALL_AMETHYST_BUD
         );
      }

      if (this.ref_14.getBoolean()) {
         apply(set2, Blocks.SPAWNER, Blocks.TRIAL_SPAWNER, Blocks.VAULT);
      }

      if (this.ref_15.getBoolean()) {
         apply(set2, Blocks.CHEST, Blocks.TRAPPED_CHEST, Blocks.ENDER_CHEST, Blocks.BARREL);

         for (Block block2 : Registries.BLOCK) {
            if (block2 instanceof ShulkerBoxBlock) {
               set2.add(block2);
            }
         }
      }

      if (this.ref_16.getBoolean()) {
         apply(set2, Blocks.END_PORTAL_FRAME, Blocks.END_PORTAL, Blocks.NETHER_PORTAL);
      }

      apply(set2, this.ref_17.getText());
      this.ref_23 = new WorldComponent36.Entry(
         set2,
         this.ref_18.getBoolean(),
         this.ref_21.getBoolean(),
         this.ref_19.getBoolean(),
         this.ref_20.getBoolean(),
         (float)Math.max(0.0, Math.min(1.0, this.ref_22.getDoubleMain() / 100.0))
      );
      IoComponent5.applyNext(this.ref_23);
   }

   public static void apply(Set<Block> set, Block... blocks) {
      Collections.addAll(set, blocks);
   }

   public static void apply(Set<Block> set, String string) {
      if (string != null && !string.isBlank()) {
         for (String str : string.split("[,;\\s]+")) {
            String str2 = str.trim().toLowerCase(Locale.ROOT);
            if (!str2.isEmpty()) {
               Identifier id = Identifier.tryParse(str2.contains(":") ? str2 : "minecraft:" + str2);
               if (id != null) {
                  Registries.BLOCK.getOptionalValue(id).ifPresent(block -> {
                     if (block != Blocks.AIR) {
                        set.add(block);
                     }
                  });
               }
            }
         }
      }
   }

   public void updateMain() {
      this.mc.execute(() -> {
         if (this.mc.world != null && this.mc.worldRenderer != null) {
            this.mc.worldRenderer.reload();
         }
      });
   }

   public record Entry(Set<Block> set, boolean flag, boolean flagAlt, boolean flagNext, boolean flagMain, float amount) implements IoComponent5.Contract {

      @Override
      public boolean matches(BlockState blockState) {
         return this.set.contains(blockState.getBlock());
      }

      @Override
      public boolean matches(FluidState fluidState) {
         return this.flagNext && fluidState.isIn(FluidTags.LAVA) || this.flagMain && fluidState.isIn(FluidTags.WATER);
      }

      public Set<Block> setAlt() {
         return this.set;
      }

      @Override
      public boolean flagMainAlt() {
         return this.flag;
      }

      @Override
      public boolean checkAlt() {
         return this.flagAlt;
      }

      public boolean checkNext() {
         return this.flagNext;
      }

      public boolean check() {
         return this.flagMain;
      }

      @Override
      public float amountAlt() {
         return this.amount;
      }
   }
}
