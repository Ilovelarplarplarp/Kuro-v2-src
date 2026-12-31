package kuro.module.render;

import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.util.math.MatrixStack.Entry;

public final class RenderComponent20 {
   public static void apply(
      Entry entry, VertexConsumer vertexConsumer, double d, double e, double f, double g, double h, double i, float j, float k, float l, float m, float n
   ) {
      double[][] dValArr = new double[][]{{d, e, f}, {g, e, f}, {g, e, i}, {d, e, i}, {d, h, f}, {g, h, f}, {g, h, i}, {d, h, i}};
      int[][] numArr = new int[][]{{0, 1}, {1, 2}, {2, 3}, {3, 0}, {4, 5}, {5, 6}, {6, 7}, {7, 4}, {0, 4}, {1, 5}, {2, 6}, {3, 7}};

      for (int[] numArr2 : numArr) {
         double[] dValArr2 = dValArr[numArr2[0]];
         double[] dValArr3 = dValArr[numArr2[1]];
         vertexConsumer.vertex(entry, (float)dValArr2[0], (float)dValArr2[1], (float)dValArr2[2]).color(j, k, l, m).normal(0.0F, 1.0F, 0.0F).lineWidth(n);
         vertexConsumer.vertex(entry, (float)dValArr3[0], (float)dValArr3[1], (float)dValArr3[2]).color(j, k, l, m).normal(0.0F, 1.0F, 0.0F).lineWidth(n);
      }
   }

   public static void apply(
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
}
