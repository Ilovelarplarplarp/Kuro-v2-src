package kuro.core.track;

import java.util.List;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent12;
import kuro.core.world.WorldComponent6;
import kuro.core.world.WorldComponent8;
import kuro.module.client.ClickGUIModule;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import net.minecraft.client.render.VertexConsumer;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public class TrackComponent4 extends RegistryComponent4 {
   public static TrackComponent4 ref;
   public final WorldComponent12 refAlt = new WorldComponent12("Colors", "Glow colour", "Rainbow", List.of("Rainbow", "Theme", "Custom"));
   public final WorldComponent6 refNext = new WorldComponent6("Color", "Glow colour", -4952833);
   public final WorldComponent10 refMain = new WorldComponent10("Size", "Glow size", 1.0, 0.4, 2.0, 0.05);
   public final WorldComponent10 refSub = new WorldComponent10("Strength", "How bright the glow is", 0.6, 0.1, 1.0, 0.05);
   public final WorldComponent8 refExtra = new WorldComponent8("Sparkles", "Little stars circling the glow", true);
   public final WorldComponent8 refCore = new WorldComponent8("Pulse", "Breathe in and out", true);

   public TrackComponent4() {
      super("Hand Aura", "Glow and sparkles around your held item", RegistryMode.REF_10);
      this.apply(this.refAlt, this.refNext, this.refMain, this.refSub, this.refExtra, this.refCore);
      this.refNext.compute(() -> this.refAlt.matches("Custom"));
      ref = this;
   }

   public static TrackComponent4 get() {
      TrackComponent4 trackComponent4 = ref;
      return trackComponent4 != null && trackComponent4.check_36() ? trackComponent4 : null;
   }

   public int computeInt(float f, float g) {
      return switch (this.refAlt.getTextMain()) {
         case "Theme" -> {
            ClickGUIModule clickGUIModule = RegistryComponent.REF.compute(ClickGUIModule.class);
            yield clickGUIModule == null ? -4952833 : clickGUIModule.getIntAlt() | 0xFF000000;
         }
         case "Custom" -> this.refNext.getInteger() | 0xFF000000;
         default -> computeInt(f * 0.2F + g);
      };
   }

   public void apply(VertexConsumer vertexConsumer, Matrix4f matrix4f, Vector3f vector3f, float f) {
      float fVal = this.refCore.getBoolean() ? 1.0F + 0.1F * (float)Math.sin(f * 4.0F) : 1.0F;
      float fVal2 = 0.34F * this.refMain.getFloat() * fVal;
      float fVal3 = this.refSub.getFloat();
      int num = this.computeInt(f, 0.0F);
      apply(vertexConsumer, matrix4f, vector3f, fVal2, num, fVal3 * 0.75F);
      apply(vertexConsumer, matrix4f, vector3f, fVal2 * 0.42F, computeInt(num, 0.5F), fVal3 * 0.55F);
      if (this.refExtra.getBoolean()) {
         for (int num2 = 0; num2 < 8; num2++) {
            float fVal4 = f * 1.6F + num2 * (float) (Math.PI / 4);
            float fVal5 = fVal2 * (0.75F + 0.12F * (float)Math.sin(f * 3.0F + num2));
            float fVal6 = vector3f.x + (float)Math.cos(fVal4) * fVal5;
            float fVal7 = vector3f.y + (float)Math.sin(fVal4) * fVal5 * 0.8F;
            float fVal8 = 0.5F + 0.5F * (float)Math.sin(f * 5.0F + num2 * 1.9F);
            apply(
               vertexConsumer,
               matrix4f,
               fVal6,
               fVal7,
               vector3f.z + 0.02F,
               0.03F * this.refMain.getFloat() * (0.6F + 0.6F * fVal8),
               computeIntAlt(this.computeInt(f, num2 / 8.0F), 0.5F + 0.5F * fVal8)
            );
         }
      }
   }

   public static void apply(VertexConsumer vertexConsumer, Matrix4f matrix4f, Vector3f vector3f, float f, int i, float g) {
      int num = computeIntAlt(i, g);
      int num2 = i & 16777215;
      byte byteVal = 28;

      for (int num3 = 0; num3 < byteVal; num3++) {
         double dVal = (Math.PI * 2) * num3 / byteVal;
         double dVal2 = (Math.PI * 2) * (num3 + 1) / byteVal;
         float fVal = vector3f.x + f * (float)Math.cos(dVal);
         float fVal2 = vector3f.y + f * (float)Math.sin(dVal);
         float fVal3 = vector3f.x + f * (float)Math.cos(dVal2);
         float fVal4 = vector3f.y + f * (float)Math.sin(dVal2);
         vertexConsumer.vertex(matrix4f, vector3f.x, vector3f.y, vector3f.z).color(num);
         vertexConsumer.vertex(matrix4f, fVal, fVal2, vector3f.z).color(num2);
         vertexConsumer.vertex(matrix4f, fVal3, fVal4, vector3f.z).color(num2);
         vertexConsumer.vertex(matrix4f, fVal3, fVal4, vector3f.z).color(num2);
      }
   }

   public static void apply(VertexConsumer vertexConsumer, Matrix4f matrix4f, float f, float g, float h, float i, int j) {
      for (int num = 0; num < 8; num++) {
         double dVal = (Math.PI / 4) * num;
         double dVal2 = (Math.PI / 4) * (num + 1);
         float fVal = num % 2 == 0 ? i : i * 0.3F;
         float fVal2 = num % 2 == 0 ? i * 0.3F : i;
         vertexConsumer.vertex(matrix4f, f, g, h).color(j);
         vertexConsumer.vertex(matrix4f, f + fVal * (float)Math.cos(dVal), g + fVal * (float)Math.sin(dVal), h).color(j);
         vertexConsumer.vertex(matrix4f, f + fVal2 * (float)Math.cos(dVal2), g + fVal2 * (float)Math.sin(dVal2), h).color(j);
         vertexConsumer.vertex(matrix4f, f + fVal2 * (float)Math.cos(dVal2), g + fVal2 * (float)Math.sin(dVal2), h).color(j);
      }
   }

   public static int computeIntAlt(int i, float f) {
      return Math.round(255.0F * Math.max(0.0F, Math.min(1.0F, f))) << 24 | i & 16777215;
   }

   public static int computeInt(int i, float f) {
      int num = i >> 16 & 0xFF;
      int num2 = i >> 8 & 0xFF;
      int num3 = i & 0xFF;
      num += Math.round((255 - num) * f);
      num2 += Math.round((255 - num2) * f);
      num3 += Math.round((255 - num3) * f);
      return 0xFF000000 | num << 16 | num2 << 8 | num3;
   }

   public static int computeInt(float f) {
      f -= (float)Math.floor(f);
      float fVal = computeFloat(f);
      float fVal2 = computeFloat(f - 0.33333334F);
      float fVal3 = computeFloat(f + 0.33333334F);
      return 0xFF000000 | Math.round(fVal * 255.0F) << 16 | Math.round(fVal2 * 255.0F) << 8 | Math.round(fVal3 * 255.0F);
   }

   public static float computeFloat(float f) {
      f -= (float)Math.floor(f);
      return 0.4F + 0.6F * Math.max(0.0F, Math.min(1.0F, Math.abs(f * 6.0F - 3.0F) - 1.0F));
   }
}
