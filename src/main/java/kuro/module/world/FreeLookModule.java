package kuro.module.world;

import java.util.List;
import kuro.core.cfg.CfgComponent21;
import kuro.core.io.IoComponent12;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gl.GlComponent2;
import net.minecraft.client.option.Perspective;
import net.minecraft.util.math.MathHelper;

public class FreeLookModule extends RegistryComponent4 implements IoComponent12.Contract {
   public final kuro.core.world.WorldComponent12 ref = new kuro.core.world.WorldComponent12(
      "Perspective", "Camera side while looking around", "Back", List.of("Back", "Front")
   );
   public final kuro.core.world.WorldComponent8 refAlt = new kuro.core.world.WorldComponent8("Hold Key", "Turn off when you release the bind", true).get();
   public final kuro.core.world.WorldComponent8 refNext = new kuro.core.world.WorldComponent8("Invert Pitch", "Flip vertical camera movement", false);
   public float amount;
   public float amountAlt;
   public Perspective perspective;

   public FreeLookModule() {
      super("FreeLook", "Orbit the camera without turning your body", RegistryMode.REFMain);
      this.apply(this.ref, this.refAlt, this.refNext);
   }

   @Override
   public void update() {
      if (this.mc.player != null && this.mc.world != null) {
         WorldComponent9 worldComponent9 = RegistryComponent.REF.compute(WorldComponent9.class);
         if (worldComponent9 != null) {
            worldComponent9.applyExt(false);
         }

         this.amount = this.mc.player.getYaw();
         this.amountAlt = this.mc.player.getPitch();
         this.perspective = this.mc.options.getPerspective();
         this.updateNext();
         IoComponent12.apply(this);
      } else {
         this.applyExt(false);
      }
   }

   @Override
   public void updateAlt() {
      IoComponent12.applyAlt(this);
      if (this.perspective != null) {
         GlComponent2.apply(this.mc, this.perspective);
         this.perspective = null;
      }
   }

   @Override
   public boolean checkCore() {
      return this.refAlt.getBoolean();
   }

   @Override
   public void applyMain(boolean bl) {
      this.refAlt.apply(bl);
   }

   @KuroEvent6
   public void apply(CfgComponent21 arg) {
      this.applyExt(false);
   }

   @Override
   public boolean checkNext() {
      return this.check_36() && this.mc.player != null && this.mc.world != null;
   }

   @Override
   public void apply(double d, double e) {
      this.amount = MathHelper.wrapDegrees(this.amount + (float)(d * 0.15));
      boolean flag = this.refNext.getBoolean() ^ this.ref.matches("Front");
      this.amountAlt = Math.clamp(this.amountAlt + (float)(e * 0.15 * (flag ? -1 : 1)), -90.0F, 90.0F);
   }

   @Override
   public void updateMain() {
      this.updateNext();
   }

   public void updateNext() {
      Perspective perspective2 = this.ref.matches("Front") ? Perspective.THIRD_PERSON_FRONT : Perspective.THIRD_PERSON_BACK;
      GlComponent2.apply(this.mc, perspective2);
   }

   @Override
   public float getFloat() {
      return this.amount;
   }

   @Override
   public float getFloatAlt() {
      return this.amountAlt;
   }

   @Override
   public void apply(float f, float g) {
      this.amount = f;
      this.amountAlt = Math.clamp(g, -90.0F, 90.0F);
   }
}
