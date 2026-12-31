package kuro.module.world;

import kuro.core.cfg.CfgComponent21;
import kuro.core.cfg.CfgComponent6;
import kuro.core.io.IoComponent12;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gl.GlComponent2;
import kuro.render.gui.GuiComponent18;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.render.Camera;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class WorldComponent9 extends RegistryComponent4 implements IoComponent12.Contract {
   public final kuro.core.world.WorldComponent10 ref = new kuro.core.world.WorldComponent10("Speed", "Horizontal fly speed", 1.2, 0.2, 5.0, 0.1);
   public final kuro.core.world.WorldComponent10 refAlt = new kuro.core.world.WorldComponent10("Vertical", "Up and down speed", 0.9, 0.2, 4.0, 0.1);
   public final kuro.core.world.WorldComponent8 refNext = new kuro.core.world.WorldComponent8(
      "Freeze Body", "Disable player movement controls while flying the camera", true
   );
   public final kuro.core.world.WorldComponent8 refMain = new kuro.core.world.WorldComponent8(
      "Cave Bypass", "Disable chunk occlusion culling so underground caves and bases fully render", true
   );
   public final kuro.core.world.WorldComponent8 refSub = new kuro.core.world.WorldComponent8(
      "Reload Chunks", "Refresh chunk sections on enable and as you fly underground", true
   );
   public double value;
   public double valueAlt;
   public double valueNext;
   public float amount;
   public float amountAlt;
   public long longVal;
   public Perspective perspective;
   public boolean flag = true;
   public int count = Integer.MIN_VALUE;
   public int countAlt = Integer.MIN_VALUE;
   public int countNext = Integer.MIN_VALUE;

   public WorldComponent9() {
      super("FreeCam", "Detach the camera and fly through the world", RegistryMode.REFMain);
      this.apply(this.ref, this.refAlt, this.refNext, this.refMain, this.refSub);
   }

   @Override
   public void update() {
      if (this.mc.player != null && this.mc.world != null) {
         Camera camera = GlComponent2.computeCamera(this.mc.gameRenderer);
         boolean flag2 = camera != null && camera.isReady();
         Vec3d vec = flag2 ? camera.getCameraPos() : this.mc.player.getCameraPosVec(1.0F);
         this.value = vec.x;
         this.valueAlt = vec.y;
         this.valueNext = vec.z;
         this.amount = flag2 ? camera.getYaw() : this.mc.player.getYaw();
         this.amountAlt = flag2 ? camera.getPitch() : this.mc.player.getPitch();
         FreeLookModule freeLookModule = RegistryComponent.REF.compute(FreeLookModule.class);
         if (freeLookModule != null) {
            freeLookModule.applyExt(false);
         }

         this.perspective = this.mc.options.getPerspective();
         this.flag = this.mc.chunkCullingEnabled;
         this.mc.chunkCullingEnabled = this.checkMain();
         GlComponent2.apply(this.mc, Perspective.THIRD_PERSON_BACK);
         this.longVal = System.nanoTime();
         this.count = (int)Math.floor(this.value) >> 4;
         this.countAlt = (int)Math.floor(this.valueAlt) >> 4;
         this.countNext = (int)Math.floor(this.valueNext) >> 4;
         IoComponent12.apply(this);
         if (this.mc.worldRenderer != null) {
            GlComponent2.apply(this.mc);
            if (this.refSub.getBoolean()) {
               this.updateNext();
            }
         }
      } else {
         this.applyExt(false);
      }
   }

   @Override
   public void updateAlt() {
      IoComponent12.applyAlt(this);
      this.mc.chunkCullingEnabled = this.flag;
      this.count = this.countAlt = this.countNext = Integer.MIN_VALUE;
      if (this.perspective != null) {
         GlComponent2.apply(this.mc, this.perspective);
         this.perspective = null;
      }

      if (this.mc.worldRenderer != null) {
         GlComponent2.apply(this.mc);
         if (this.refSub.getBoolean()) {
            this.updateNext();
         }
      }
   }

   @KuroEvent6
   public void apply(CfgComponent6 arg) {
      if (this.refNext.getBoolean()) {
         arg.apply(PlayerInput.DEFAULT);
      }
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
   public boolean checkAlt() {
      return true;
   }

   @Override
   public void apply(double d, double e) {
      this.amount = MathHelper.wrapDegrees(this.amount + (float)(d * 0.15));
      this.amountAlt = Math.clamp(this.amountAlt + (float)(e * 0.15), -90.0F, 90.0F);
   }

   @Override
   public void updateMain() {
      long longVal2 = System.nanoTime();
      double dVal = Math.min((longVal2 - this.longVal) / 1.0E9, 0.1);
      this.longVal = longVal2;
      if (this.mc.options.getPerspective().isFirstPerson()) {
         GlComponent2.apply(this.mc, Perspective.THIRD_PERSON_BACK);
      }

      if (!GuiComponent18.matches(this.mc)) {
         double dVal2 = (this.mc.options.forwardKey.isPressed() ? 1 : 0) - (this.mc.options.backKey.isPressed() ? 1 : 0);
         double dVal3 = (this.mc.options.leftKey.isPressed() ? 1 : 0) - (this.mc.options.rightKey.isPressed() ? 1 : 0);
         double dVal4 = (this.mc.options.jumpKey.isPressed() ? 1 : 0) - (this.mc.options.sneakKey.isPressed() ? 1 : 0);
         double dVal5 = Math.hypot(dVal2, dVal3);
         if (dVal5 > 0.0) {
            dVal2 /= dVal5;
            dVal3 /= dVal5;
         }

         double dVal6 = this.mc.options.sprintKey.isPressed() ? 1.8 : 1.0;
         double dVal7 = this.ref.getDoubleMain() * 10.0 * dVal6 * dVal;
         double dVal8 = this.refAlt.getDoubleMain() * 10.0 * dVal6 * dVal;
         double dVal9 = Math.toRadians(this.amount);
         double dVal10 = Math.sin(dVal9);
         double dVal11 = Math.cos(dVal9);
         this.value += (-dVal10 * dVal2 + dVal11 * dVal3) * dVal7;
         this.valueNext += (dVal11 * dVal2 + dVal10 * dVal3) * dVal7;
         this.valueAlt += dVal4 * dVal8;
         this.mc.chunkCullingEnabled = this.checkMain();
         if (this.refSub.getBoolean()) {
            int num = (int)Math.floor(this.value) >> 4;
            int num2 = (int)Math.floor(this.valueAlt) >> 4;
            int num3 = (int)Math.floor(this.valueNext) >> 4;
            if (num != this.count || num2 != this.countAlt || num3 != this.countNext) {
               this.count = num;
               this.countAlt = num2;
               this.countNext = num3;
               GlComponent2.apply(this.mc);
            }
         }
      }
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
   public double getDoubleNext() {
      return this.value;
   }

   @Override
   public double getDoubleAlt() {
      return this.valueAlt;
   }

   @Override
   public double getDouble() {
      return this.valueNext;
   }

   public void updateNext() {
      if (this.mc.world != null) {
         this.mc.worldRenderer.reload();
      }
   }

   public boolean checkMain() {
      return this.refMain.getBoolean() && this.mc.world != null
         ? !this.mc.world.getBlockState(BlockPos.ofFloored(this.value, this.valueAlt, this.valueNext)).isOpaqueFullCube() && this.flag
         : this.flag;
   }
}
