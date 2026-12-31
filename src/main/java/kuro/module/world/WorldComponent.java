package kuro.module.world;

import java.util.List;
import java.util.Optional;
import kuro.core.cfg.CfgComponent11;
import kuro.core.io.IoComponent6;
import kuro.event.KuroEvent6;
import kuro.module.combat.KillAuraModule;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.module.render.RenderComponent11;
import kuro.module.render.RenderComponent15;
import kuro.module.render.RenderComponent20;
import kuro.module.render.RenderComponent5;
import kuro.module.render.RenderComponent9;
import kuro.render.gl.GlComponent2;
import kuro.render.gui.GuiComponent23;
import kuro.render.gui.GuiComponent30;
import kuro.ui.screen.RegionmapModule;
import net.minecraft.client.render.Camera;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public class WorldComponent extends RegistryComponent4 {
   public final kuro.core.world.WorldComponent12 ref = new kuro.core.world.WorldComponent12(
      "Target", "Which entity to highlight", "Combat", List.of("Combat", "Crosshair", "Nearest")
   );
   public final kuro.core.world.WorldComponent8 refAlt = new kuro.core.world.WorldComponent8("Outline", "Vanilla shader outline on target", true);
   public final kuro.core.world.WorldComponent8 refNext = new kuro.core.world.WorldComponent8("Halo Ring", "Animated 3D ring around target", true);
   public final kuro.core.world.WorldComponent8 refMain = new kuro.core.world.WorldComponent8(
      "Scan", "Nursultan-style undulating scan band sweeping over the target", false
   );
   public final kuro.core.world.WorldComponent10 refSub = new kuro.core.world.WorldComponent10(
      "Scan Speed", "Sweep speed of the scan band", 1.0, 0.25, 3.0, 0.05
   );
   public final kuro.core.world.WorldComponent10 refExtra = new kuro.core.world.WorldComponent10(
      "Scan Opacity", "Overall opacity of the scan effect", 0.95, 0.2, 1.0, 0.05
   );
   public final kuro.core.world.WorldComponent8 refCore = new kuro.core.world.WorldComponent8("Scan Through Walls", "Draw the scan effect over blocks", true);
   public final kuro.core.world.WorldComponent8 refAux = new kuro.core.world.WorldComponent8("Box", "Box around the target, through walls", false);
   public final kuro.core.world.WorldComponent6 ref_8 = new kuro.core.world.WorldComponent6("Box Color", "Box colour", -46518);
   public final kuro.core.world.WorldComponent10 ref_9 = new kuro.core.world.WorldComponent10(
      "Box Fill", "Face opacity, 0 for outline only", 0.18, 0.0, 1.0, 0.02
   );
   public final kuro.core.world.WorldComponent10 ref_10 = new kuro.core.world.WorldComponent10("Box Width", "Outline width", 1.6, 0.5, 4.0, 0.1);
   public final kuro.core.world.WorldComponent10 ref_11 = new kuro.core.world.WorldComponent10(
      "Hold Time", "Seconds to keep the target after you look away", 3.0, 0.0, 10.0, 0.5
   );
   public final kuro.core.world.WorldComponent12 ref_12 = new kuro.core.world.WorldComponent12(
      "3D", "A 3D model circling the target", "Off", List.of("Off", "Monogram", "Cards")
   );
   public final kuro.core.world.WorldComponent10 ref_13 = new kuro.core.world.WorldComponent10("3D Count", "How many circle the target", 6.0, 2.0, 12.0, 1.0);
   public final kuro.core.world.WorldComponent10 ref_14 = new kuro.core.world.WorldComponent10("3D Scale", "Size of the models", 1.0, 0.3, 2.0, 0.05);
   public final kuro.core.world.WorldComponent10 ref_15 = new kuro.core.world.WorldComponent10("3D Speed", "How fast they circle", 1.0, 0.1, 5.0, 0.1);
   public final kuro.core.world.WorldComponent8 ref_16 = new kuro.core.world.WorldComponent8("3D Through Walls", "Draw the models over blocks", false);
   public final kuro.core.world.WorldComponent6 ref_17 = new kuro.core.world.WorldComponent6(
      "Card Color", "Colour of the cards themselves; the frame, suits and glow use Color", -15329508
   );
   public final kuro.core.world.WorldComponent8 ref_18 = new kuro.core.world.WorldComponent8("Theme Color", "Follow the ClickGUI accent", true);
   public final kuro.core.world.WorldComponent6 ref_19 = new kuro.core.world.WorldComponent6("Color", "Highlight colour", -11563777);
   public final kuro.core.world.WorldComponent10 ref_20 = new kuro.core.world.WorldComponent10(
      "Range", "Max range for KillAura, last-hit and nearest targets (the crosshair has no limit)", 12.0, 4.0, 32.0, 1.0
   );
   public final IoComponent6.Contract ref_21 = this::computeInt;
   public LivingEntity livingEntity;
   public long longVal;
   public LivingEntity livingEntityAlt;
   public long longValAlt;
   public static final double VALUE = 256.0;

   public WorldComponent() {
      super("Target ESP", "Highlights your target: outline, halo ring, scan, box, or a 3D model circling it (monogram, cards)", RegistryMode.REFMain);
      this.apply(
         this.ref,
         this.ref_11,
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
         this.ref_12,
         this.ref_13,
         this.ref_14,
         this.ref_15,
         this.ref_16,
         this.ref_17,
         this.ref_18,
         this.ref_19,
         this.ref_20
      );

      for (kuro.core.world.WorldComponent9 worldComponent9 : List.of(this.refSub, this.refExtra, this.refCore)) {
         worldComponent9.compute(this.refMain::getBoolean);
      }

      for (kuro.core.world.WorldComponent9 worldComponent92 : List.of(this.ref_8, this.ref_9, this.ref_10)) {
         worldComponent92.compute(this.refAux::getBoolean);
      }

      for (kuro.core.world.WorldComponent9 worldComponent93 : List.of(this.ref_13, this.ref_14, this.ref_15, this.ref_16)) {
         worldComponent93.compute(() -> !this.ref_12.matches("Off"));
      }

      this.ref_17.compute(() -> this.ref_12.matches("Cards"));
      this.ref_19.compute(() -> !this.ref_18.getBoolean());
   }

   @Override
   public void update() {
      IoComponent6.applyAlt(this.ref_21);
   }

   @Override
   public void updateAlt() {
      IoComponent6.applyAlt(null);
      this.livingEntity = null;
      this.longVal = 0L;
      this.livingEntityAlt = null;
      RenderComponent9.apply(this);
      RenderComponent11.update();
   }

   public LivingEntity getLivingEntity() {
      long longVal2 = System.nanoTime();
      if (this.mc.world != null && this.mc.player != null) {
         if (longVal2 - this.longVal < 15000000L && this.matches(this.livingEntity, 65536.0)) {
            return this.livingEntity;
         }

         this.longVal = longVal2;
         this.livingEntity = this.computeLivingEntity(this.ref_20.getDoubleMain() * this.ref_20.getDoubleMain());
         return this.livingEntity;
      } else {
         return null;
      }
   }

   public LivingEntity computeLivingEntity(double d) {
      long longVal2 = System.currentTimeMillis();
      LivingEntity living = this.getLivingEntityAlt();
      if (living != null) {
         return this.computeLivingEntity(living, longVal2);
      }

      boolean flag = this.matches(this.livingEntityAlt, 65536.0) && longVal2 - this.longValAlt < this.ref_11.getDoubleMain() * 1000.0;
      if (this.ref.matches("Combat")
         && KillAuraModule.livingEntity != null
         && KillAuraModule.livingEntity != this.livingEntityAlt
         && this.matches(KillAuraModule.livingEntity, d)) {
         return this.computeLivingEntity(KillAuraModule.livingEntity, longVal2);
      }

      if (flag) {
         return this.livingEntityAlt;
      }

      this.livingEntityAlt = null;
      if (this.ref.matches("Combat")) {
         if (GuiComponent23.getEntity() instanceof LivingEntity living2 && this.matches(living2, d)) {
            return this.computeLivingEntity(living2, longVal2);
         }

         if (this.matches(KillAuraModule.livingEntity, d)) {
            return this.computeLivingEntity(KillAuraModule.livingEntity, longVal2);
         }
      }

      if (this.ref.matches("Nearest")) {
         PlayerEntity player2 = null;
         double dVal = d;

         for (Entity entity2 : this.mc.world.getEntities()) {
            if (entity2 instanceof PlayerEntity player3 && this.matches(player3, dVal)) {
               double dVal2 = this.mc.player.squaredDistanceTo(player3);
               if (dVal2 <= dVal) {
                  dVal = dVal2;
                  player2 = player3;
               }
            }
         }

         if (player2 != null) {
            return this.computeLivingEntity(player2, longVal2);
         }
      }

      return null;
   }

   public LivingEntity computeLivingEntity(LivingEntity livingEntity, long l) {
      this.livingEntityAlt = livingEntity;
      this.longValAlt = l;
      return livingEntity;
   }

   public LivingEntity getLivingEntityAlt() {
      if (this.mc.targetedEntity instanceof LivingEntity living && this.matches(living, 65536.0)) {
         return living;
      } else {
         Entity entity2 = this.mc.getCameraEntity() == null ? this.mc.player : this.mc.getCameraEntity();
         float fVal = this.mc.getRenderTickCounter().getTickProgress(true);
         Vec3d vec = entity2.getCameraPosVec(fVal);
         Vec3d vec2 = vec.add(entity2.getRotationVec(fVal).multiply(256.0));
         BlockHitResult blockHitResult = this.mc.world.raycast(new RaycastContext(vec, vec2, ShapeType.COLLIDER, FluidHandling.NONE, (Entity)entity2));
         double dVal = blockHitResult.getType() == Type.MISS ? 65536.0 : vec.squaredDistanceTo(blockHitResult.getPos());
         LivingEntity living2 = null;
         double dVal2 = dVal;

         for (Entity entity3 : this.mc.world.getEntities()) {
            if (entity3 instanceof LivingEntity living3 && this.matches(living3, 65536.0)) {
               double dVal3 = Math.min(0.6, 0.1 + Math.sqrt(vec.squaredDistanceTo(entity3.getEntityPos())) * 0.006);
               Optional opt = entity3.getBoundingBox().expand(dVal3).raycast(vec, vec2);
               if (!opt.isEmpty()) {
                  double dVal4 = vec.squaredDistanceTo((Vec3d)opt.get());
                  if (dVal4 < dVal2) {
                     dVal2 = dVal4;
                     living2 = living3;
                  }
               }
            }
         }

         return living2;
      }
   }

   public boolean matches(LivingEntity livingEntity, double d) {
      return livingEntity != null
         && livingEntity != this.mc.player
         && livingEntity != this.mc.getCameraEntity()
         && livingEntity.getEntityWorld() == this.mc.world
         && livingEntity.isAlive()
         && !livingEntity.isRemoved()
         && this.mc.player.squaredDistanceTo(livingEntity) <= d;
   }

   public int computeInt(Entity entity) {
      if (this.check_36() && this.refAlt.getBoolean()) {
         LivingEntity living = this.getLivingEntity();
         return living != null && entity == living ? this.getIntAlt() | 0xFF000000 : 0;
      } else {
         return 0;
      }
   }

   @KuroEvent6
   public void apply(CfgComponent11 arg) {
      if (this.check_36() && this.refAux.getBoolean() && this.mc.player != null && this.mc.world != null) {
         LivingEntity living = this.getLivingEntity();
         Camera camera = this.mc.gameRenderer == null ? null : GlComponent2.computeCamera(this.mc.gameRenderer);
         if (living != null && camera != null) {
            Vec3d vec = camera.getCameraPos();
            Box box = GuiComponent30.computeBox(living, arg.getFloat());
            double dVal = box.minX - vec.x - 0.02;
            double dVal2 = box.minY - vec.y - 0.02;
            double dVal3 = box.minZ - vec.z - 0.02;
            double dVal4 = box.maxX - vec.x + 0.02;
            double dVal5 = box.maxY - vec.y + 0.02;
            double dVal6 = box.maxZ - vec.z + 0.02;
            int num = this.ref_8.getInteger() | 0xFF000000;
            float fVal = (num >> 16 & 0xFF) / 255.0F;
            float fVal2 = (num >> 8 & 0xFF) / 255.0F;
            float fVal3 = (num & 0xFF) / 255.0F;
            net.minecraft.client.util.math.MatrixStack.Entry mapEntry = new net.minecraft.client.util.math.MatrixStack.Entry();
            RenderComponent5 renderComponent5 = new RenderComponent5();
            RenderComponent5 renderComponent52 = new RenderComponent5();
            RenderComponent20.apply(mapEntry, renderComponent5, dVal, dVal2, dVal3, dVal4, dVal5, dVal6, fVal, fVal2, fVal3, 1.0F, this.ref_10.getFloat());
            float fVal4 = this.ref_9.getFloat();
            if (fVal4 > 0.01F) {
               RenderComponent20.apply(mapEntry, renderComponent52, dVal, dVal2, dVal3, dVal4, dVal5, dVal6, fVal, fVal2, fVal3, fVal4);
            }

            RenderComponent9.apply(this, RenderComponent15.getRenderLayerAlt(), renderComponent5);
            RenderComponent9.apply(this, RenderComponent15.getRenderLayerMain(), renderComponent52);
         } else {
            RenderComponent9.apply(this);
         }
      } else {
         RenderComponent9.apply(this);
      }
   }

   public int getIntAlt() {
      return !this.ref_18.getBoolean() ? this.ref_19.getInteger() | 0xFF000000 : RegionmapModule.computeInt(System.currentTimeMillis());
   }
}
