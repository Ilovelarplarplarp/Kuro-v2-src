package kuro.module.world;

import kuro.core.io.IoComponent10;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import net.minecraft.entity.player.PlayerEntity;

public class WorldComponent22 extends RegistryComponent4 implements IoComponent10.Contract {
   public final kuro.core.world.WorldComponent8 ref = new kuro.core.world.WorldComponent8("Health", "Show HP and absorption", true);
   public final kuro.core.world.WorldComponent8 refAlt = new kuro.core.world.WorldComponent8("Distance", "Show distance in meters", true);
   public final kuro.core.world.WorldComponent8 refNext = new kuro.core.world.WorldComponent8("Ping", "Show player latency", true);
   public final kuro.core.world.WorldComponent8 refMain = new kuro.core.world.WorldComponent8("Held Item", "Show main-hand item above tag", true);
   public final kuro.core.world.WorldComponent8 refSub = new kuro.core.world.WorldComponent8("Mobs", "Tags over hostile and passive mobs too", false);
   public final kuro.core.world.WorldComponent8 refExtra = new kuro.core.world.WorldComponent8("Self", "Draw tag over yourself in F5", false);
   public final kuro.core.world.WorldComponent10 refCore = new kuro.core.world.WorldComponent10("Scale", "Tag text size", 1.15, 0.8, 1.8, 0.05);
   public final kuro.core.world.WorldComponent10 refAux = new kuro.core.world.WorldComponent10("Range", "Max tag distance", 128.0, 16.0, 256.0, 8.0);

   @Override
   public boolean check() {
      return this.check_36();
   }

   public WorldComponent22() {
      super("NameTags", "Clean Kuro+ player nametags through walls", RegistryMode.REFMain);
      this.apply(this.ref, this.refAlt, this.refNext, this.refMain, this.refSub, this.refExtra, this.refCore, this.refAux);
   }

   @Override
   public void update() {
      IoComponent10.applyAlt(this);
   }

   @Override
   public void updateAlt() {
      IoComponent10.apply(this);
   }

   @Override
   public boolean matches(PlayerEntity playerEntity, boolean bl) {
      if (this.check_36() && playerEntity != null && this.mc.player != null) {
         WorldComponent20 worldComponent20 = RegistryComponent.REF.compute(WorldComponent20.class);
         if (worldComponent20 == null || !worldComponent20.check_36()) {
            return false;
         } else {
            return bl && !this.refExtra.getBoolean()
               ? false
               : this.mc.player.squaredDistanceTo(playerEntity) <= this.refAux.getDoubleMain() * this.refAux.getDoubleMain();
         }
      } else {
         return false;
      }
   }
}
