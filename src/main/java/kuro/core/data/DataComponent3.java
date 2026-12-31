package kuro.core.data;

import java.util.HashMap;
import java.util.Map;
import java.util.function.IntSupplier;
import kuro.module.render.RenderComponent15;
import kuro.module.render.RenderComponent5;
import kuro.module.render.RenderComponent9;
import kuro.render.gl.GlComponent2;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

public final class DataComponent3 {
   public static final MinecraftClient MC = MinecraftClient.getInstance();
   public final IntSupplier intSupplier;
   public final Map<BlockPos, Long> map = new HashMap<>();

   public DataComponent3(IntSupplier intSupplier) {
      this.intSupplier = intSupplier;
   }

   public void apply(BlockPos blockPos, long l) {
      if (blockPos != null) {
         this.map.put(blockPos.toImmutable(), System.nanoTime() + l * 1000000L);
      }
   }

   public void update() {
      this.map.clear();
   }

   public void apply(Object object) {
      long longVal = System.nanoTime();
      this.map.entrySet().removeIf(entry -> entry.getValue() < longVal);
      if (this.map.isEmpty()) {
         RenderComponent9.apply(object);
      } else if (MC.world != null && MC.player != null && MC.gameRenderer != null) {
         try {
            Vec3d vec = GlComponent2.computeCamera(MC.gameRenderer).getCameraPos();
            Entry mapEntry = new Entry();
            RenderLayer renderLayer = RenderComponent15.getRenderLayerMain();
            RenderLayer renderLayer2 = RenderComponent15.getRenderLayerAlt();
            RenderComponent5 renderComponent5 = new RenderComponent5();
            RenderComponent5 renderComponent52 = new RenderComponent5();
            int num = this.intSupplier.getAsInt();
            float fVal = (num >> 16 & 0xFF) / 255.0F;
            float fVal2 = (num >> 8 & 0xFF) / 255.0F;
            float fVal3 = (num & 0xFF) / 255.0F;

            for (BlockPos blockPos2 : this.map.keySet()) {
               double dVal = blockPos2.getX() - vec.x - 0.002;
               double dVal2 = blockPos2.getY() - vec.y - 0.002;
               double dVal3 = blockPos2.getZ() - vec.z - 0.002;
               double dVal4 = dVal + 1.004;
               double dVal5 = dVal2 + 1.004;
               double dVal6 = dVal3 + 1.004;
               applyAlt(mapEntry, renderComponent5, dVal, dVal2, dVal3, dVal4, dVal5, dVal6, fVal, fVal2, fVal3, 0.45F);
               apply(mapEntry, renderComponent52, dVal, dVal2, dVal3, dVal4, dVal5, dVal6, fVal, fVal2, fVal3, 1.0F);
            }

            RenderComponent9.apply(object, renderLayer, renderComponent5);
            RenderComponent9.apply(object, renderLayer2, renderComponent52);
         } catch (Throwable err) {
         }
      }
   }

   public static void applyAlt(
      Entry entry, VertexConsumer vertexConsumer, double d, double e, double f, double g, double h, double i, float j, float k, float l, float m
   ) {
      apply(entry, vertexConsumer, d, h, f, g, h, f, g, e, f, d, e, f, j, k, l, m);
      apply(entry, vertexConsumer, d, e, i, g, e, i, g, h, i, d, h, i, j, k, l, m);
      apply(entry, vertexConsumer, d, h, f, d, h, i, d, e, i, d, e, f, j, k, l, m);
      apply(entry, vertexConsumer, g, h, i, g, h, f, g, e, f, g, e, i, j, k, l, m);
      apply(entry, vertexConsumer, d, h, i, g, h, i, g, h, f, d, h, f, j, k, l, m);
      apply(entry, vertexConsumer, d, e, f, g, e, f, g, e, i, d, e, i, j, k, l, m);
   }

   public static void apply(
      Entry entry,
      VertexConsumer vertexConsumer,
      double d,
      double e,
      double f,
      double g,
      double h,
      double i,
      double j,
      double k,
      double l,
      double m,
      double n,
      double o,
      float p,
      float q,
      float r,
      float s
   ) {
      vertexConsumer.vertex(entry, (float)d, (float)e, (float)f).color(p, q, r, s);
      vertexConsumer.vertex(entry, (float)g, (float)h, (float)i).color(p, q, r, s);
      vertexConsumer.vertex(entry, (float)j, (float)k, (float)l).color(p, q, r, s);
      vertexConsumer.vertex(entry, (float)m, (float)n, (float)o).color(p, q, r, s);
   }

   public static void apply(
      Entry entry, VertexConsumer vertexConsumer, double d, double e, double f, double g, double h, double i, float j, float k, float l, float m
   ) {
      double[][] dValArr = new double[][]{{d, e, f}, {g, e, f}, {g, e, i}, {d, e, i}, {d, h, f}, {g, h, f}, {g, h, i}, {d, h, i}};
      int[][] numArr = new int[][]{{0, 1}, {1, 2}, {2, 3}, {3, 0}, {4, 5}, {5, 6}, {6, 7}, {7, 4}, {0, 4}, {1, 5}, {2, 6}, {3, 7}};

      for (int[] numArr2 : numArr) {
         double[] dValArr2 = dValArr[numArr2[0]];
         double[] dValArr3 = dValArr[numArr2[1]];
         vertexConsumer.vertex(entry, (float)dValArr2[0], (float)dValArr2[1], (float)dValArr2[2]).color(j, k, l, m).normal(0.0F, 1.0F, 0.0F).lineWidth(2.0F);
         vertexConsumer.vertex(entry, (float)dValArr3[0], (float)dValArr3[1], (float)dValArr3[2]).color(j, k, l, m).normal(0.0F, 1.0F, 0.0F).lineWidth(2.0F);
      }
   }
}
