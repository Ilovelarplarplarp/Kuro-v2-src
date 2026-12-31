package kuro.core.track;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import kuro.core.cfg.CfgComponent9;
import kuro.core.world.WorldComponent;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent12;
import kuro.core.world.WorldComponent8;
import kuro.cosmetics.knife.KnifeComponent;
import kuro.cosmetics.knife.KnifeComponent2;
import kuro.cosmetics.knife.KnifeComponent4;
import kuro.cosmetics.knife.KnifeComponent5;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gl.GlComponent8;
import kuro.render.gui.GuiComponent18;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.util.Arm;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public class TrackComponent2 extends RegistryComponent4 {
   public static TrackComponent2 ref;
   public static final float AMOUNT = 2.3F;
   public static final float AMOUNTAlt = 0.35F;
   public static final float AMOUNTNext = 1.0F;
   public final WorldComponent12 refAlt = new WorldComponent12("Model", "Knife shape", "Karambit", List.of(KnifeComponent5.Hr));
   public final WorldComponent12 refNext = new WorldComponent12("Skin", "Blade finish", "Fade", List.of(KnifeComponent5.Hs));
   public final WorldComponent10 refMain = new WorldComponent10("Size", "Knife size", 1.0, 0.6, 1.6, 0.05);
   public final WorldComponent refSub = new WorldComponent("Inspect Key", "Hold to keep it spinning", 86);
   public final WorldComponent8 refExtra = new WorldComponent8("Slash Trail", "A streak behind the blade when you swing", true);
   public final WorldComponent10 refCore = new WorldComponent10("Trail Length", "Seconds the streak lasts", 0.2, 0.08, 0.5, 0.01);
   public KnifeComponent2 refAux;
   public float[][] amountArrayArray;
   public String text = "";
   public long longVal = -1L;
   public boolean flag;
   public final Deque<TrackComponent2.Entry> deque = new ArrayDeque<>();

   public TrackComponent2() {
      super("CS Knife", "Knife skins for your sword with CS-style inspects", RegistryMode.REF_10);
      this.apply(this.refAlt, this.refNext, this.refMain, this.refSub, this.refExtra, this.refCore);
      ref = this;
   }

   public static TrackComponent2 get() {
      TrackComponent2 trackComponent2 = ref;
      return trackComponent2 != null && trackComponent2.check_36() ? trackComponent2 : null;
   }

   public boolean matches(ItemStack itemStack) {
      return !itemStack.isEmpty() && Registries.ITEM.getId(itemStack.getItem()).getPath().endsWith("_sword");
   }

   @Override
   public void updateAlt() {
      this.longVal = -1L;
      this.deque.clear();
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (arg.checkAlt()) {
         boolean flag2 = GuiComponent18.computeScreen(this.mc) == null && this.refSub.getInteger() > 0 && this.refSub.check();
         if (flag2 && !this.flag && !this.check()) {
            this.updateNext();
         }

         if (!flag2 && this.flag && this.longVal >= 0L) {
            long longVal2 = System.currentTimeMillis() - Math.round(1900.0F);
            if (this.longVal < longVal2) {
               this.longVal = longVal2;
            }
         }

         this.flag = flag2;
      }
   }

   public void updateNext() {
      this.longVal = System.currentTimeMillis();
   }

   public boolean check() {
      return this.longVal >= 0L && (this.flag || (float)(System.currentTimeMillis() - this.longVal) / 1000.0F < 2.3F);
   }

   public KnifeComponent2 getAlt() {
      String str = this.refAlt.getTextMain() + "/" + this.refNext.getTextMain();
      if (this.refAux == null || !str.equals(this.text)) {
         KnifeComponent2 knifeComponent2 = new KnifeComponent2();
         this.amountArrayArray = KnifeComponent5.compute(knifeComponent2, this.refAlt.getTextMain(), this.refNext.getTextMain());
         this.refAux = knifeComponent2;
         this.text = str;
      }

      return this.refAux;
   }

   public void apply(MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, Arm arm, int i, float f, boolean bl) {
      float fVal = arm == Arm.RIGHT ? 1.0F : -1.0F;
      KnifeComponent2 knifeComponent2 = this.getAlt();
      matrixStack.push();
      matrixStack.translate(fVal * -0.05F, 0.2F, -0.08F);
      if (bl) {
         this.apply(matrixStack, fVal);
      }

      GlComponent8.applyAlt(matrixStack, new Quaternionf().rotationZ(fVal * (float)Math.toRadians(18.0)).rotateX((float)Math.toRadians(-32.0)));
      if (bl) {
         this.apply(matrixStack);
      }

      float fVal2 = this.refMain.getFloat();
      matrixStack.scale(fVal2, fVal2, fVal2);
      orderedRenderCommandQueue.submitCustom(matrixStack, KnifeComponent.getRenderLayer(), (entry, vertexConsumer) -> {
         Vector3f vector3f3 = new Matrix4f(entry.getPositionMatrix()).invert().transformPosition(new Vector3f());
         KnifeComponent4.apply(vertexConsumer, entry.getPositionMatrix(), knifeComponent2, new float[]{vector3f3.x, vector3f3.y, vector3f3.z}, i, OverlayTexture.DEFAULT_UV, true);
      });
      if (bl) {
         Matrix4f mat = matrixStack.peek().getPositionMatrix();
         float[][] fValArr = this.amountArrayArray;
         Vector3f vector3f4 = mat.transformPosition(fValArr[0][0], fValArr[0][1], fValArr[0][2], new Vector3f());
         Vector3f vector3f5 = mat.transformPosition(fValArr[1][0], fValArr[1][1], fValArr[1][2], new Vector3f());
         this.apply(orderedRenderCommandQueue, vector3f4, vector3f5, f);
      }

      matrixStack.pop();
   }

   public void apply(MatrixStack matrixStack, float f) {
      if (!this.check()) {
         this.longVal = -1L;
      } else {
         float fVal = (float)(System.currentTimeMillis() - this.longVal) / 1000.0F;
         float fVal2 = this.flag ? Float.MAX_VALUE : 2.3F;
         float fVal3 = computeFloat(0.0F, 0.35F, fVal) * (1.0F - computeFloat(fVal2 - 0.4F, fVal2, fVal));
         matrixStack.translate(-f * 0.16F * fVal3, 0.1F * fVal3, 0.1F * fVal3);
         GlComponent8.applyAlt(matrixStack, new Quaternionf().rotationZ(f * 0.5F * fVal3).rotateX(0.35F * fVal3));
         float fVal4 = computeFloat(1.35F, 1.65F, fVal) * (1.0F - computeFloat(1.65F, 1.95F, fVal));
         if (!this.flag) {
            GlComponent8.applyAlt(matrixStack, new Quaternionf().rotationX(-0.9F * fVal4));
         }
      }
   }

   public void apply(MatrixStack matrixStack) {
      if (this.longVal >= 0L) {
         float fVal = (float)(System.currentTimeMillis() - this.longVal) / 1000.0F - 0.35F;
         if (!(fVal <= 0.0F)) {
            float fVal2 = this.flag ? fVal % 1.0F / 1.0F : Math.min(1.0F, fVal / 1.0F);
            float fVal3 = this.flag ? fVal2 : fVal2 * fVal2 * (3.0F - 2.0F * fVal2);
            GlComponent8.applyAlt(matrixStack, new Quaternionf().rotationY((float)((Math.PI * 2) * fVal3)));
         }
      }
   }

   public void apply(OrderedRenderCommandQueue orderedRenderCommandQueue, Vector3f vector3f, Vector3f vector3f2, float f) {
      long longVal2 = System.currentTimeMillis();
      long longVal3 = Math.round(this.refCore.getDoubleMain() * 1000.0);
      if (f > 0.02F && f < 0.98F) {
         this.deque.addLast(new TrackComponent2.Entry(vector3f, vector3f2, longVal2));
      }

      while (!this.deque.isEmpty() && longVal2 - this.deque.peekFirst().longVal > longVal3) {
         this.deque.removeFirst();
      }

      if (this.deque.size() > 64) {
         this.deque.removeFirst();
      }

      if (this.refExtra.getBoolean() && this.deque.size() >= 2) {
         ArrayList list = new ArrayList<>(this.deque);
         int num = KnifeComponent5.computeInt(this.refNext.getTextMain()) & 16777215;
         orderedRenderCommandQueue.submitCustom(new MatrixStack(), RenderLayers.debugQuads(), (entry, vertexConsumer) -> {
            Matrix4f mat = entry.getPositionMatrix();

            for (int elem = 0; elem + 1 < list.size(); elem++) {
               TrackComponent2.Entry elem2 = (TrackComponent2.Entry)list.get(elem);
               TrackComponent2.Entry mapEntry = (TrackComponent2.Entry)list.get(elem + 1);
               int num2 = computeInt(num, 1.0F - (float)(longVal2 - elem2.longVal) / (float)longVal3);
               int num3 = computeInt(num, 1.0F - (float)(longVal2 - mapEntry.longVal) / (float)longVal3);
               vertexConsumer.vertex(mat, elem2.vector3f.x, elem2.vector3f.y, elem2.vector3f.z).color(num2);
               vertexConsumer.vertex(mat, mapEntry.vector3f.x, mapEntry.vector3f.y, mapEntry.vector3f.z).color(num3);
               vertexConsumer.vertex(mat, mapEntry.vector3fAlt.x, mapEntry.vector3fAlt.y, mapEntry.vector3fAlt.z).color(num3 & 16777215);
               vertexConsumer.vertex(mat, elem2.vector3fAlt.x, elem2.vector3fAlt.y, elem2.vector3fAlt.z).color(num2 & 16777215);
            }
         });
      }
   }

   public static int computeInt(int i, float f) {
      return Math.round(200.0F * Math.max(0.0F, Math.min(1.0F, f))) << 24 | i;
   }

   public static float computeFloat(float f, float g, float h) {
      float fVal = Math.max(0.0F, Math.min(1.0F, (h - f) / (g - f)));
      return fVal * fVal * (3.0F - 2.0F * fVal);
   }

   public record Entry(Vector3f vector3f, Vector3f vector3fAlt, long longVal) {

      public Vector3f vector3fAltAlt() {
         return this.vector3f;
      }

      public Vector3f getVector3f() {
         return this.vector3fAlt;
      }

      public long longValAlt() {
         return this.longVal;
      }
   }
}
