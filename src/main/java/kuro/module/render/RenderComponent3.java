package kuro.module.render;

import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.util.math.Vec3d;
import org.joml.Vector3f;

public final class RenderComponent3 {
   public static final int Cy = 0;
   public static final int Cz = 1;
   public static final int CA = 2;
   public static final int CB = 3;
   public static final int CC = 4;
   public static float amount;
   public static float CD;
   public static float amountAlt;
   public static float CE;
   public static float CF = 1.0F;
   public static int CG;
   public static int CH;

   public static boolean check() {
      return false;
   }

   public static void applyAlt(VertexConsumer vertexConsumer, float f, float g, float h, float i, int j, int k, int l) {
      apply(vertexConsumer, f - i, g, h - i, -1.0F, -1.0F, j, k, l);
      apply(vertexConsumer, f - i, g, h + i, -1.0F, 1.0F, j, k, l);
      apply(vertexConsumer, f + i, g, h + i, 1.0F, 1.0F, j, k, l);
      apply(vertexConsumer, f + i, g, h - i, 1.0F, -1.0F, j, k, l);
   }

   public static void apply(VertexConsumer vertexConsumer, float f, float g, float h, float i, int j, int k, int l) {
      Vector3f vector3f3 = new Vector3f(-f, -g, -h);
      if (!(vector3f3.lengthSquared() < 1.0E-6F)) {
         vector3f3.normalize();
         Vector3f vector3f4 = new Vector3f(0.0F, 1.0F, 0.0F).cross(vector3f3);
         if (vector3f4.lengthSquared() < 1.0E-6F) {
            vector3f4.set(1.0F, 0.0F, 0.0F);
         }

         vector3f4.normalize(i);
         Vector3f vector3f5 = new Vector3f(vector3f3).cross(vector3f4).normalize(i);
         apply(vertexConsumer, f, g, h, vector3f4, vector3f5, j, k, l);
      }
   }

   public static void applyAlt(VertexConsumer vertexConsumer, float f, float g, float h, float i, float j, int k, int l, int m) {
      Vector3f vector3f3 = new Vector3f(h, 0.0F, -f);
      if (vector3f3.lengthSquared() < 1.0E-6F) {
         vector3f3.set(1.0F, 0.0F, 0.0F);
      }

      vector3f3.normalize(i);
      apply(vertexConsumer, f - vector3f3.x, g, h - vector3f3.z, -1.0F, 0.0F, k, l, m);
      apply(vertexConsumer, f - vector3f3.x, g + j, h - vector3f3.z, -1.0F, 1.0F, k, l, m);
      apply(vertexConsumer, f + vector3f3.x, g + j, h + vector3f3.z, 1.0F, 1.0F, k, l, m);
      apply(vertexConsumer, f + vector3f3.x, g, h + vector3f3.z, 1.0F, 0.0F, k, l, m);
   }

   public static void apply(VertexConsumer vertexConsumer, float f, float g, float h, Vector3f vector3f, Vector3f vector3f2, int i, int j, int k) {
      apply(vertexConsumer, f - vector3f.x - vector3f2.x, g - vector3f.y - vector3f2.y, h - vector3f.z - vector3f2.z, -1.0F, -1.0F, i, j, k);
      apply(vertexConsumer, f - vector3f.x + vector3f2.x, g - vector3f.y + vector3f2.y, h - vector3f.z + vector3f2.z, -1.0F, 1.0F, i, j, k);
      apply(vertexConsumer, f + vector3f.x + vector3f2.x, g + vector3f.y + vector3f2.y, h + vector3f.z + vector3f2.z, 1.0F, 1.0F, i, j, k);
      apply(vertexConsumer, f + vector3f.x - vector3f2.x, g + vector3f.y - vector3f2.y, h + vector3f.z - vector3f2.z, 1.0F, -1.0F, i, j, k);
   }

   public static void apply(VertexConsumer vertexConsumer, float f, float g, float h, float i, float j, int k, int l, int m) {
      vertexConsumer.vertex(f, g, h).color(m).texture(i, j).overlay(k, l).light(240, 240).normal(0.0F, 1.0F, 0.0F);
   }

   public static Vector3f computeVector3f(Vec3d vec3d, Vec3d vec3d2) {
      return new Vector3f((float)(vec3d.x - vec3d2.x), (float)(vec3d.y - vec3d2.y), (float)(vec3d.z - vec3d2.z));
   }

   public static RenderLayer getRenderLayer() {
      return null;
   }

   public static void update() {
   }
}
