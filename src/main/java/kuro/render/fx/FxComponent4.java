package kuro.render.fx;

import java.util.ArrayList;
import java.util.List;
import kuro.core.cfg.CfgComponent11;
import kuro.core.cfg.CfgComponent15;
import kuro.core.cfg.CfgComponent21;
import kuro.core.cfg.CfgComponent9;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent12;
import kuro.core.world.WorldComponent6;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.module.render.RenderComponent15;
import kuro.module.render.RenderComponent9;
import kuro.render.gl.GlComponent2;
import kuro.ui.widget.WidgetComponent4;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec3d;

public abstract class FxComponent4 extends RegistryComponent4 {
   public static final int aBF = 2000;
   public final List<FxComponent2> aBG = new ArrayList<>();
   public long longVal;
   public float amount;
   public float adw;
   public float amountAlt;
   public boolean ayA;

   public FxComponent4(String string, String string2) {
      super(string, string2, RegistryMode.REFMain);
   }

   public WorldComponent6 compute(String string) {
      return this.compute(string, 0xFF000000 | WidgetComponent4.getIntAlt());
   }

   public WorldComponent6 compute(String string, int i) {
      WorldComponent6 worldComponent6 = new WorldComponent6(string, i);
      this.apply(worldComponent6);
      return worldComponent6;
   }

   public WorldComponent10 compute(String string, double d, double e, double f) {
      WorldComponent10 worldComponent10 = new WorldComponent10(string, d, e, f, f - e <= 10.0 ? 0.05 : 1.0);
      this.apply(worldComponent10);
      return worldComponent10;
   }

   public WorldComponent8 compute(String string, boolean bl) {
      WorldComponent8 worldComponent8 = new WorldComponent8(string, bl);
      this.apply(worldComponent8);
      return worldComponent8;
   }

   public WorldComponent12 compute(String string, String... strings) {
      WorldComponent12 worldComponent12 = new WorldComponent12(string, string, strings[0], List.of(strings));
      this.apply(worldComponent12);
      return worldComponent12;
   }

   public void updateMain() {
   }

   public void apply(FxComponent3 arg) {
   }

   public void apply(LivingEntity livingEntity) {
   }

   public void updateNext() {
   }

   public final float getFloatAlt() {
      return this.amount;
   }

   public final float getFloat() {
      return this.adw;
   }

   public final Vec3d computeVec3d(Entity entity) {
      return entity.getLerpedPos(this.amountAlt);
   }

   public final FxComponent2 compute(double d, double e, double f) {
      FxComponent2 fxComponent2 = new FxComponent2();
      fxComponent2.value = d;
      fxComponent2.valueAlt = e;
      fxComponent2.valueNext = f;
      if (this.aBG.size() >= 2000) {
         this.aBG.remove(0);
      }

      this.aBG.add(fxComponent2);
      return fxComponent2;
   }

   @Override
   public void updateAlt() {
      this.aBG.clear();
      this.longVal = 0L;
      RenderComponent9.apply(this);
   }

   @KuroEvent6
   public void apply(CfgComponent21 arg) {
      this.updateAlt();
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (!arg.checkNext() && this.mc.world != null && this.mc.player != null) {
         boolean flag = this.mc.player.isOnGround();
         if (this.ayA && !flag && this.mc.player.getVelocity().y > 0.05) {
            this.updateNext();
         }

         this.ayA = flag;
         this.updateMain();
      }
   }

   @KuroEvent6
   public void apply(CfgComponent15 arg) {
      if (this.check_36() && arg.getLivingEntity() != null) {
         this.apply(arg.getLivingEntity());
      }
   }

   @KuroEvent6
   public void apply(CfgComponent11 arg) {
      if (this.check_36() && this.mc.world != null && this.mc.player != null) {
         long longVal2 = System.nanoTime();
         this.adw = this.longVal != 0L && !this.mc.isPaused() ? Math.min(0.1F, (float)(longVal2 - this.longVal) * 1.0E-9F) : 0.0F;
         this.longVal = longVal2;
         this.amount = this.amount + this.adw;
         this.amountAlt = arg.getFloat();
         FxComponent3 fxComponent3 = new FxComponent3(GlComponent2.computeCamera(this.mc.gameRenderer).getCameraPos());
         this.aBG.removeIf(argVal -> !argVal.matches(this.adw));

         for (FxComponent2 fxComponent2 : this.aBG) {
            fxComponent2.apply(fxComponent3);
         }

         this.apply(fxComponent3);
         if (fxComponent3.get().check()) {
            RenderComponent9.apply(this);
         } else {
            RenderComponent9.apply(this, RenderComponent15.getRenderLayer(), fxComponent3.get());
         }
      }
   }
}
