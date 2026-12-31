package kuro.module.world;

import java.util.List;
import kuro.core.io.IoComponent6;
import kuro.core.ref.RefComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.Monster;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.thrown.EnderPearlEntity;

public class WorldComponent20 extends RegistryComponent4 {
   public final kuro.core.world.WorldComponent8 ref = new kuro.core.world.WorldComponent8("Players", "Highlight players", true);
   public final kuro.core.world.WorldComponent8 refAlt = new kuro.core.world.WorldComponent8("Hostiles", "Highlight hostile mobs", true);
   public final kuro.core.world.WorldComponent8 refNext = new kuro.core.world.WorldComponent8("Animals", "Highlight passive mobs", false);
   public final kuro.core.world.WorldComponent8 refMain = new kuro.core.world.WorldComponent8("Crystals", "Highlight end crystals", true);
   public final kuro.core.world.WorldComponent8 refSub = new kuro.core.world.WorldComponent8("Ender Pearls", "Highlight thrown ender pearls", true);
   public final kuro.core.world.WorldComponent8 refExtra = new kuro.core.world.WorldComponent8("Invisibles", "Highlight invisible entities too", true);
   public final kuro.core.world.WorldComponent12 refCore = new kuro.core.world.WorldComponent12(
      "Mode", "3D box, 2D box, shader glow, or 3D + glow", "3D", List.of("3D", "2D", "Glow", "Box + Glow")
   );
   public final kuro.core.world.WorldComponent8 refAux = new kuro.core.world.WorldComponent8("Fill", "Translucent fill inside the box", false);
   public final kuro.core.world.WorldComponent10 ref_8 = new kuro.core.world.WorldComponent10("Fill Opacity", "Opacity of the box fill", 0.16, 0.05, 0.5, 0.05);
   public final kuro.core.world.WorldComponent12 ref_9 = new kuro.core.world.WorldComponent12(
      "Box", "Rounded box or just its corners", "Full", List.of("Full", "Corners")
   );
   public final kuro.core.world.WorldComponent8 ref_10 = new kuro.core.world.WorldComponent8("Health Bar", "Health bar beside the target, in any mode", true);
   public final kuro.core.world.WorldComponent6 ref_11 = new kuro.core.world.WorldComponent6("Health Color", "Colour of the health bar", -10821512);
   public final kuro.core.world.WorldComponent8 ref_12 = new kuro.core.world.WorldComponent8(
      "Health Gradient", "Fade the health bar into a second colour at the bottom", false
   );
   public final kuro.core.world.WorldComponent6 ref_13 = new kuro.core.world.WorldComponent6(
      "Gradient Color", "Bottom colour of the health bar gradient", -14775226
   );
   public final kuro.core.world.WorldComponent8 ref_14 = new kuro.core.world.WorldComponent8("Tracers", "Lines from your crosshair", false);
   public final kuro.core.world.WorldComponent10 ref_15 = new kuro.core.world.WorldComponent10("Line Width", "Thickness of the box edges", 0.5, 0.25, 3.0, 0.25);
   public final kuro.core.world.WorldComponent10 ref_16 = new kuro.core.world.WorldComponent10(
      "Range", "How far away targets still show", 128.0, 16.0, 256.0, 8.0
   );
   public final kuro.core.world.WorldComponent6 ref_17 = new kuro.core.world.WorldComponent6("Player Color", "", -1);
   public final kuro.core.world.WorldComponent6 ref_18 = new kuro.core.world.WorldComponent6("Hostile Color", "", -11563777);
   public final kuro.core.world.WorldComponent6 ref_19 = new kuro.core.world.WorldComponent6("Animal Color", "", -5855056);
   public final kuro.core.world.WorldComponent6 ref_20 = new kuro.core.world.WorldComponent6("Crystal Color", "", -11563777);
   public final kuro.core.world.WorldComponent6 ref_21 = new kuro.core.world.WorldComponent6("Pearl Color", "", -1);
   public final IoComponent6.Contract ref_22 = this::computeInt;

   public WorldComponent20() {
      super("ESP", "See players, mobs, items, storage and shield blockers through walls", RegistryMode.REFMain);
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
         this.ref_21
      );
      this.refAux.compute(() -> this.checkAlt() || this.refCore.matches("2D"));
      this.ref_8.compute(() -> (this.checkAlt() || this.refCore.matches("2D")) && this.refAux.getBoolean());
      this.ref_15.compute(this::checkAlt);
      this.ref_9.compute(() -> this.refCore.matches("2D"));
      this.ref_11.compute(() -> this.ref_10.getBoolean());
      this.ref_12.compute(() -> this.ref_10.getBoolean());
      this.ref_13.compute(() -> this.ref_10.getBoolean() && this.ref_12.getBoolean());
   }

   @Override
   public void update() {
      IoComponent6.apply(this.ref_22);
   }

   @Override
   public void updateAlt() {
      IoComponent6.applyNext(this.ref_22);
   }

   public boolean checkAlt() {
      return this.refCore.matches("3D") || this.refCore.matches("Box + Glow");
   }

   public boolean check() {
      return this.refCore.matches("Glow") || this.refCore.matches("Box + Glow");
   }

   public int computeInt(Entity entity) {
      if (this.check_36() && this.check()) {
         int num = this.computeIntAlt(entity);
         return num == 0 ? 0 : num | 0xFF000000;
      } else {
         return 0;
      }
   }

   public int computeIntAlt(Entity entity) {
      if (entity == null || entity == this.mc.player || entity == this.mc.getCameraEntity() || this.mc.player == null) {
         return 0;
      }

      if (entity.isInvisible() && !this.refExtra.getBoolean()) {
         return 0;
      }

      if (this.mc.player.distanceTo(entity) > this.ref_16.getDoubleMain()) {
         return 0;
      }

      if (entity instanceof PlayerEntity player2) {
         if (!this.ref.getBoolean()) {
            return 0;
         } else {
            return RefComponent.REF.matches(player2.getName().getString()) ? -6503681 : this.ref_17.getInteger();
         }
      } else if (entity instanceof Monster) {
         return this.refAlt.getBoolean() ? this.ref_18.getInteger() : 0;
      } else if (entity instanceof MobEntity) {
         return this.refNext.getBoolean() ? this.ref_19.getInteger() : 0;
      } else if (entity instanceof EndCrystalEntity) {
         return this.refMain.getBoolean() ? this.ref_20.getInteger() : 0;
      } else if (entity instanceof EnderPearlEntity) {
         return this.refSub.getBoolean() ? this.ref_21.getInteger() : 0;
      } else {
         return 0;
      }
   }
}
