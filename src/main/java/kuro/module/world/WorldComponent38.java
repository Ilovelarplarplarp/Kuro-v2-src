package kuro.module.world;

import java.util.List;
import kuro.core.io.IoComponent6;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;

public class WorldComponent38 extends RegistryComponent4 {
   public final kuro.core.world.WorldComponent12 ref = new kuro.core.world.WorldComponent12(
      "Mode", "2D box, 3D box, or shader glow", "Glow", List.of("2D", "3D", "Glow")
   );
   public final kuro.core.world.WorldComponent12 refAlt = new kuro.core.world.WorldComponent12(
      "Box", "Rounded box or just its corners", "Full", List.of("Full", "Corners")
   );
   public final kuro.core.world.WorldComponent8 refNext = new kuro.core.world.WorldComponent8("Fill", "Translucent fill inside the box", false);
   public final kuro.core.world.WorldComponent10 refMain = new kuro.core.world.WorldComponent10(
      "Fill Opacity", "Opacity of the box fill", 0.16, 0.05, 0.5, 0.05
   );
   public final kuro.core.world.WorldComponent10 refSub = new kuro.core.world.WorldComponent10(
      "Line Width", "Thickness of the 3D box edges", 0.5, 0.25, 3.0, 0.25
   );
   public final kuro.core.world.WorldComponent8 refExtra = new kuro.core.world.WorldComponent8("Names", "Item name above the box", true);
   public final kuro.core.world.WorldComponent8 refCore = new kuro.core.world.WorldComponent8("Item Count", "Show stack size next to the item name", true);
   public final kuro.core.world.WorldComponent8 refAux = new kuro.core.world.WorldComponent8("Distance", "Distance under the box", false);
   public final kuro.core.world.WorldComponent8 ref_8 = new kuro.core.world.WorldComponent8("Tracers", "Lines from your crosshair", false);
   public final kuro.core.world.WorldComponent10 ref_9 = new kuro.core.world.WorldComponent10("Range", "How far away items still show", 64.0, 8.0, 256.0, 8.0);
   public final kuro.core.world.WorldComponent6 ref_10 = new kuro.core.world.WorldComponent6("Color", "", -1);
   public final IoComponent6.Contract ref_11 = this::computeIntAlt;

   public WorldComponent38() {
      super("Item ESP", "See dropped items through walls", RegistryMode.REFMain);
      this.apply(this.ref, this.refAlt, this.refNext, this.refMain, this.refSub, this.refExtra, this.refCore, this.refAux, this.ref_8, this.ref_9, this.ref_10);
      this.refAlt.compute(() -> this.ref.matches("2D"));
      this.refNext.compute(() -> !this.ref.matches("Glow"));
      this.refMain.compute(() -> !this.ref.matches("Glow") && this.refNext.getBoolean());
      this.refSub.compute(() -> this.ref.matches("3D"));
      this.refCore.compute(() -> this.refExtra.getBoolean());
   }

   @Override
   public void update() {
      IoComponent6.apply(this.ref_11);
   }

   @Override
   public void updateAlt() {
      IoComponent6.applyNext(this.ref_11);
   }

   public int computeIntAlt(Entity entity) {
      if (this.check_36() && this.ref.matches("Glow")) {
         int num = this.computeInt(entity);
         return num == 0 ? 0 : num | 0xFF000000;
      } else {
         return 0;
      }
   }

   public int computeInt(Entity entity) {
      if (entity instanceof ItemEntity && this.mc.player != null) {
         return this.mc.player.distanceTo(entity) > this.ref_9.getDoubleMain() ? 0 : this.ref_10.getInteger();
      } else {
         return 0;
      }
   }
}
