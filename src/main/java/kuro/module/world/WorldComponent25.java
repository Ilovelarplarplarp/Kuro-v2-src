package kuro.module.world;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kuro.core.cfg.CfgComponent11;
import kuro.core.cfg.CfgComponent21;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.module.render.RenderComponent15;
import kuro.module.render.RenderComponent4;
import kuro.module.render.RenderComponent5;
import kuro.module.render.RenderComponent9;
import kuro.render.gl.GlComponent2;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;

public class WorldComponent25 extends RegistryComponent4 {
   public final kuro.core.world.WorldComponent12 ref = new kuro.core.world.WorldComponent12("Mode", "How the body breaks apart", "Decay", WorldComponent13.LIST);
   public final kuro.core.world.WorldComponent8 refAlt = new kuro.core.world.WorldComponent8("Players", "Play it for players", true);
   public final kuro.core.world.WorldComponent8 refNext = new kuro.core.world.WorldComponent8("Mobs", "Play it for mobs", true);
   public final kuro.core.world.WorldComponent8 refMain = new kuro.core.world.WorldComponent8("Self", "Play it when you die", false);
   public final kuro.core.world.WorldComponent10 refSub = new kuro.core.world.WorldComponent10(
      "Duration", "Length of the animation, in ms", 2200.0, 600.0, 6000.0, 50.0
   );
   public final kuro.core.world.WorldComponent10 refExtra = new kuro.core.world.WorldComponent10(
      "Density", "How many pieces a body breaks into", 1.0, 0.3, 3.0, 0.05
   );
   public final kuro.core.world.WorldComponent10 refCore = new kuro.core.world.WorldComponent10("Size", "Size of the pieces", 1.0, 0.4, 3.0, 0.05);
   public final kuro.core.world.WorldComponent10 refAux = new kuro.core.world.WorldComponent10(
      "Silhouette Hold", "How long the body shape holds before breaking up", 0.15, 0.0, 0.6, 0.01
   );
   public final kuro.core.world.WorldComponent10 ref_8 = new kuro.core.world.WorldComponent10("Spread Power", "How far the pieces fly", 1.0, 0.2, 3.0, 0.05);
   public final kuro.core.world.WorldComponent6 ref_9 = new kuro.core.world.WorldComponent6("Color", "Colour of the pieces", -42328);
   public final kuro.core.world.WorldComponent12 ref_10 = new kuro.core.world.WorldComponent12(
      "Particle Color",
      "Match Color: the particles use the Color above. Natural: each style keeps its own colours",
      "Match Color",
      List.of("Match Color", "Natural")
   );
   public final kuro.core.world.WorldComponent8 ref_11 = new kuro.core.world.WorldComponent8("Glow", "Soft glow around every piece", true);
   public final kuro.core.world.WorldComponent8 ref_12 = new kuro.core.world.WorldComponent8("Through Walls", "Show it behind blocks", false);
   public final WorldComponent13 ref_13 = new WorldComponent13();
   public final kuro.core.world.WorldComponent12 ref_14 = new kuro.core.world.WorldComponent12(
      "Quality", "High: smooth, detailed models. Low: simple models and fewer pieces for low-end PCs", "High", List.of("High", "Low")
   );
   public final Set<Integer> set = new HashSet<>();
   public static final Set<Integer> SET = ConcurrentHashMap.newKeySet();
   public final WorldComponent13 ref_15 = new WorldComponent13();

   public WorldComponent25() {
      super(
         "Death Effects",
         "Bodies burn to ash, release their soul, explode, dissolve, rot, shatter or freeze solid and break when they die",
         RegistryMode.REFMain
      );
      this.apply(
         this.ref,
         this.ref_14,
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
         this.ref_12
      );
      this.ref_8.compute(() -> !this.ref.matches("Ash"));
   }

   public static boolean matches(Entity entity) {
      return !SET.isEmpty() && SET.contains(entity.getId());
   }

   @Override
   public void update() {
      RenderComponent4.update();
   }

   @Override
   public void updateAlt() {
      RenderComponent4.apply(this.mc.world);
      SET.clear();
      this.ref_13.update();
      this.set.clear();
      RenderComponent9.apply(this);
   }

   @KuroEvent6
   public void apply(CfgComponent21 arg) {
      RenderComponent4.apply(null);
      SET.clear();
      this.ref_13.update();
      this.set.clear();
   }

   @KuroEvent6
   public void apply(CfgComponent11 arg) {
      if (this.check_36() && this.mc.player != null && this.mc.world != null) {
         Camera camera = GlComponent2.computeCamera(this.mc.gameRenderer);
         if (camera != null) {
            RenderComponent4.update();
            RenderComponent4.applyAlt(this.mc.world);
            this.apply(arg.getFloat());
            if (this.ref_13.check()) {
               RenderComponent9.apply(this);
            } else {
               RenderComponent5 renderComponent5 = new RenderComponent5();
               RenderComponent5 renderComponent52 = new RenderComponent5();
               this.ref_13.flag = this.ref_14.matches("Low");
               this.ref_13
                  .apply(
                     this.ref_10.matches("Natural") ? null : this::computeInt,
                     this.ref_11.getBoolean(),
                     this.ref_12.getBoolean(),
                     camera.getCameraPos(),
                     renderComponent5,
                     renderComponent52
                  );
               RenderComponent9.apply(this);
               RenderComponent9.apply(this, RenderLayers.debugQuads(), renderComponent5);
               RenderComponent9.apply(this, RenderComponent15.getRenderLayerMain(), renderComponent52);
            }
         }
      }
   }

   public void apply(float f) {
      this.set.removeIf(integer -> !(this.mc.world.getEntityById(integer) instanceof LivingEntity living && living.isDead()));
      SET.retainAll(this.set);

      for (Entity entity2 : this.mc.world.getEntities()) {
         if (entity2 instanceof LivingEntity living2 && living2.isDead() && !this.set.contains(living2.getId()) && !(living2 instanceof ArmorStandEntity)) {
            boolean flag2 = living2 == this.mc.player
               ? this.refMain.getBoolean()
               : (living2 instanceof PlayerEntity ? this.refAlt.getBoolean() : this.refNext.getBoolean());
            this.set.add(living2.getId());
            if (flag2 && living2.deathTime <= 3) {
               this.ref_13.flag = this.ref_14.matches("Low");
               this.ref_13.flagAlt = RenderComponent4.check() && !this.ref.matches("Shards");
               if (this.ref_13.flagAlt) {
                  RenderComponent4.apply(
                     living2,
                     WorldComponent13.LIST.indexOf(this.ref.getTextMain()),
                     this.refSub.getFloat(),
                     this.refAux.getFloat(),
                     this.ref_10.matches("Natural") ? 0 : this.ref_9.getInteger()
                  );
               } else {
                  SET.add(living2.getId());
               }

               this.ref_13
                  .apply(
                     living2,
                     f,
                     this.ref.getTextMain(),
                     this.refSub.getFloat(),
                     this.refExtra.getFloat(),
                     this.refAux.getFloat(),
                     this.ref_8.getFloat(),
                     this.refCore.getFloat(),
                     true
                  );
            }
         }
      }
   }

   public double getDouble() {
      return this.refSub.getDoubleMain() / 1000.0;
   }

   public RenderComponent5 compute(boolean bl) {
      this.ref_15.flag = true;
      if (bl) {
         this.ref_15.update();
         this.ref_15
            .apply(
               Vec3d.ZERO,
               1.8F,
               0.6F,
               true,
               0.0F,
               0,
               this.ref.getTextMain(),
               this.refSub.getFloat(),
               this.refExtra.getFloat(),
               this.refAux.getFloat(),
               this.ref_8.getFloat(),
               this.refCore.getFloat(),
               true
            );
      }

      RenderComponent5 renderComponent5 = new RenderComponent5();
      this.ref_15.apply(this.ref_10.matches("Natural") ? null : this::computeInt, this.ref_11.getBoolean(), true, new Vec3d(0.0, 0.9, 4.0), renderComponent5, renderComponent5);
      return renderComponent5;
   }

   public int computeInt(float f, float g, float h, int i) {
      return this.ref_9.getInteger() | 0xFF000000;
   }
}
