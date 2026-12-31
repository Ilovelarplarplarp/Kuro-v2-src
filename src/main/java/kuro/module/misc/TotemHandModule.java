package kuro.module.misc;

import java.util.concurrent.ThreadLocalRandom;
import kuro.core.cfg.CfgComponent2;
import kuro.core.cfg.CfgComponent9;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.module.combat.crystal.CrystalComponent3;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gui.GuiComponent12;
import kuro.render.gui.GuiComponent18;
import kuro.render.gui.GuiComponent6;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.RespawnAnchorBlock;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.item.Items;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public final class TotemHandModule extends RegistryComponent4 {
   public static final double VALUE = 12.0;
   public static final int COUNT = 10;
   public final WorldComponent8 ref = new WorldComponent8("On Pop", "Select a totem right after one pops", true);
   public final WorldComponent8 refAlt = new WorldComponent8("Predictive", "Select a totem when a nearby explosion would hurt this much", true);
   public final WorldComponent8 refNext = new WorldComponent8("Crystals", "Count end crystals", true);
   public final WorldComponent8 refMain = new WorldComponent8("Anchors", "Count charged respawn anchors", true);
   public final WorldComponent8 refSub = new WorldComponent8("Killable", "Only when the explosion would kill you; off uses Min Damage", true);
   public final WorldComponent10 refExtra = new WorldComponent10("Min Damage", "Damage that counts as a threat", 10.0, 1.0, 36.0, 1.0);
   public final WorldComponent8 refCore = new WorldComponent8("Swap Back On Safe", "Return to your slot once the threat is gone", true);
   public final WorldComponent8 refAux = new WorldComponent8("On Inventory Open", "Select a totem when you open your inventory", false);
   public final WorldComponent8 ref_8 = new WorldComponent8("Swap Back On Close", "Return to your slot when the inventory closes", true);
   public final WorldComponent10 ref_9 = new WorldComponent10("Inventory Chance", "Percent of the time", 100.0, 1.0, 100.0, 1.0);
   public int count = -1;
   public int countAlt = -1;
   public boolean flag;
   public volatile boolean flagAlt;

   public TotemHandModule() {
      super("Totem Hand", "Holds a totem in your main hand on pop, on inventory open, or before a lethal explosion", RegistryMode.REFExtra);
      this.apply(this.ref, this.refAlt, this.refNext, this.refMain, this.refSub, this.refExtra, this.refCore, this.refAux, this.ref_8, this.ref_9);
      this.refNext.compute(this.refAlt::getBoolean);
      this.refMain.compute(this.refAlt::getBoolean);
      this.refSub.compute(this.refAlt::getBoolean);
      this.refExtra.compute(() -> this.refAlt.getBoolean() && !this.refSub.getBoolean());
      this.refCore.compute(this.refAlt::getBoolean);
      this.ref_8.compute(this.refAux::getBoolean);
      this.ref_9.compute(this.refAux::getBoolean);
   }

   @Override
   public void update() {
      this.count = -1;
      this.countAlt = -1;
      this.flag = false;
      this.flagAlt = false;
   }

   @KuroEvent6
   public void apply(CfgComponent2 arg) {
      if (this.check_36() && this.ref.getBoolean() && arg.checkAlt()) {
         if (arg.getPacket() instanceof EntityStatusS2CPacket entityStatusS2CPacket && entityStatusS2CPacket.getStatus() == 35) {
            this.mc.execute(() -> {
               if (this.mc.world != null && this.mc.player != null && entityStatusS2CPacket.getEntity(this.mc.world) == this.mc.player) {
                  this.flagAlt = true;
               }
            });
         }
      }
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (arg.checkNext() && this.check_36() && this.mc.player != null && this.mc.world != null) {
         if (this.flagAlt) {
            this.flagAlt = false;
            apply(this.getIntAlt());
         }

         boolean flag2 = GuiComponent18.computeScreen(this.mc) instanceof InventoryScreen;
         if (flag2 && !this.flag) {
            this.updateMain();
         }

         if (!flag2 && this.flag) {
            this.updateNext();
         }

         this.flag = flag2;
         if (this.refAlt.getBoolean() && !this.mc.player.isCreative() && !this.mc.player.isSpectator()) {
            if (this.check()) {
               if (this.mc.player.getMainHandStack().isOf(Items.TOTEM_OF_UNDYING)) {
                  return;
               }

               int num = this.getIntAlt();
               if (num == -1) {
                  return;
               }

               if (this.countAlt == -1) {
                  this.countAlt = GuiComponent12.getInt();
               }

               apply(num);
            } else if (this.countAlt != -1) {
               if (this.refCore.getBoolean() && this.mc.player.getMainHandStack().isOf(Items.TOTEM_OF_UNDYING)) {
                  apply(this.countAlt);
               }

               this.countAlt = -1;
            }
         }
      }
   }

   public void updateMain() {
      this.count = -1;
      if (this.refAux.getBoolean()) {
         if (!(ThreadLocalRandom.current().nextDouble(100.0) >= this.ref_9.getDoubleMain())) {
            int num = this.getIntAlt();
            if (num != -1) {
               int num2 = GuiComponent12.getInt();
               if (num != num2 && this.ref_8.getBoolean()) {
                  this.count = num2;
               }

               apply(num);
            }
         }
      }
   }

   public void updateNext() {
      int num = this.count;
      this.count = -1;
      if (num != -1 && this.mc.player.getMainHandStack().isOf(Items.TOTEM_OF_UNDYING)) {
         apply(num);
      }
   }

   public boolean check() {
      float fVal = this.refSub.getBoolean() ? this.mc.player.getHealth() + this.mc.player.getAbsorptionAmount() : this.refExtra.getDoubleMain().floatValue();
      if (this.refNext.getBoolean()) {
         for (Entity entity2 : this.mc.world.getEntities()) {
            if (entity2 instanceof EndCrystalEntity
               && !(this.mc.player.squaredDistanceTo(entity2) > 144.0)
               && CrystalComponent3.computeFloat(this.mc.player, entity2.getEntityPos()) >= fVal) {
               return true;
            }
         }
      }

      if (this.refMain.getBoolean() && this.mc.world.getRegistryKey() != World.NETHER) {
         BlockPos blockPos = this.mc.player.getBlockPos();

         for (BlockPos blockPos2 : BlockPos.iterate(blockPos.add(-10, -10, -10), blockPos.add(10, 10, 10))) {
            BlockState state = this.mc.world.getBlockState(blockPos2);
            if (state.isOf(Blocks.RESPAWN_ANCHOR)
               && (Integer)state.get(RespawnAnchorBlock.CHARGES) != 0
               && CrystalComponent3.computeFloat(this.mc.player, GuiComponent6.computeFloat(this.mc.player, Vec3d.ofCenter(blockPos2), 5.0F)) >= fVal) {
               return true;
            }
         }
      }

      return false;
   }

   public int getIntAlt() {
      for (int num = 0; num < 9; num++) {
         if (this.mc.player.getInventory().getStack(num).isOf(Items.TOTEM_OF_UNDYING)) {
            return num;
         }
      }

      return -1;
   }

   public static void apply(int i) {
      if (i >= 0 && i <= 8 && i != GuiComponent12.getInt()) {
         GuiComponent12.applyAlt(i);
      }
   }
}
