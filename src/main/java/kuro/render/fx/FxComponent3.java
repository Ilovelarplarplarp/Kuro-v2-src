package kuro.render.fx;

import kuro.module.render.RenderComponent13;
import kuro.module.render.RenderComponent17;
import kuro.module.render.RenderComponent5;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class FxComponent3 {
   public final RenderComponent5 aBb = new RenderComponent5();
   public final Entry aBc = new Entry();
   public final Vec3d aBd;
   public final Vector3f aBe = new Vector3f();
   public final Vector3f aBf = new Vector3f();
   public final Vector3f aBg = new Vector3f();
   public static final Matrix4f aBh = new Matrix4f();

   public FxComponent3(Vec3d vec3d) {
      this.aBd = vec3d;
   }

   public RenderComponent5 get() {
      return this.aBb;
   }

   public void apply(double d, double e, double f, float g, int i) {
      if (this.matches(d, e, f, g)) {
         this.apply(d, e, f, FxComponent.computeIntNext(i, 0.38F), i & 16777215, 14);
         this.matches(d, e, f, g * 0.52F);
         this.apply(d, e, f, FxComponent.computeIntNext(i, 0.85F), i & 16777215, 12);
         this.matches(d, e, f, g * 0.2F);
         this.apply(d, e, f, FxComponent.computeInt(i, i | 16777215, 0.8F), FxComponent.computeIntNext(i, 0.5F), 8);
      }
   }

   public float computeFloat(double d, double e, double f) {
      float fVal = computeFloat(d, this.aBd.x);
      float fVal2 = computeFloat(e, this.aBd.y);
      float fVal3 = computeFloat(f, this.aBd.z);
      float fVal4 = fVal * fVal + fVal2 * fVal2 + fVal3 * fVal3;
      return FxComponent.computeFloat(0.122499995F, 1.6899998F, fVal4) * (1.0F - FxComponent.computeFloat(1936.0F, 3600.0F, fVal4));
   }

   public void applyNext(double d, double e, double f, float g, int i) {
      if (this.matches(d, e, f, g)) {
         this.apply(d, e, f, i, i, 10);
      }
   }

   public void applyAlt(double d, double e, double f, float g, int i) {
      if (this.matches(d, e, f, g)) {
         float fVal = computeFloat(d, this.aBd.x);
         float fVal2 = computeFloat(e, this.aBd.y);
         float fVal3 = computeFloat(f, this.aBd.z);
         int num = i & 16777215;

         for (int num2 = 0; num2 < 2; num2++) {
            Vector3f vector3f = num2 == 0 ? this.aBe : this.aBf;
            Vector3f vector3f2 = num2 == 0 ? this.aBf : this.aBe;
            this.apply(
               fVal + vector3f.x,
               fVal2 + vector3f.y,
               fVal3 + vector3f.z,
               fVal + vector3f2.x * 0.13F,
               fVal2 + vector3f2.y * 0.13F,
               fVal3 + vector3f2.z * 0.13F,
               fVal - vector3f.x,
               fVal2 - vector3f.y,
               fVal3 - vector3f.z,
               fVal - vector3f2.x * 0.13F,
               fVal2 - vector3f2.y * 0.13F,
               fVal3 - vector3f2.z * 0.13F,
               num,
               i,
               num,
               i
            );
         }
      }
   }

   public void apply(double d, double e, double f, float g, float h, float i, float j, int k) {
      this.apply(d, e, f, d - g, e - h, f - i, j, k, k & 16777215);
   }

   public void apply(double d, double e, double f, double g, double h, double i, float j, int k, int l) {
      float fVal = computeFloat(d, this.aBd.x);
      float fVal2 = computeFloat(e, this.aBd.y);
      float fVal3 = computeFloat(f, this.aBd.z);
      float fVal4 = computeFloat(g, this.aBd.x);
      float fVal5 = computeFloat(h, this.aBd.y);
      float fVal6 = computeFloat(i, this.aBd.z);
      this.aBe.set(fVal4 - fVal, fVal5 - fVal2, fVal6 - fVal3).cross(fVal, fVal2, fVal3);
      if (!(this.aBe.lengthSquared() < 1.0E-10F)) {
         this.aBe.normalize(j * 0.5F);
         this.apply(
            fVal - this.aBe.x,
            fVal2 - this.aBe.y,
            fVal3 - this.aBe.z,
            fVal + this.aBe.x,
            fVal2 + this.aBe.y,
            fVal3 + this.aBe.z,
            fVal4 + this.aBe.x,
            fVal5 + this.aBe.y,
            fVal6 + this.aBe.z,
            fVal4 - this.aBe.x,
            fVal5 - this.aBe.y,
            fVal6 - this.aBe.z,
            k,
            k,
            l,
            l
         );
      }
   }

   public void applyAlt(double d, double e, double f, float g, float h, int i) {
      float fVal = computeFloat(d, this.aBd.x);
      float fVal2 = computeFloat(e, this.aBd.y);
      float fVal3 = computeFloat(f, this.aBd.z);
      int num = i & 16777215;
      byte byteVal = 48;
      float fVal4 = Math.max(0.0F, g - h);
      float fVal5 = g + h;
      float fVal6 = 1.0F;
      float fVal7 = 0.0F;

      for (int num2 = 1; num2 <= byteVal; num2++) {
         float fVal8 = (float) (Math.PI * 2) * num2 / byteVal;
         float fVal9 = (float)Math.cos(fVal8);
         float fVal10 = (float)Math.sin(fVal8);
         this.apply(
            fVal + fVal6 * fVal4,
            fVal2,
            fVal3 + fVal7 * fVal4,
            fVal + fVal6 * g,
            fVal2,
            fVal3 + fVal7 * g,
            fVal + fVal9 * g,
            fVal2,
            fVal3 + fVal10 * g,
            fVal + fVal9 * fVal4,
            fVal2,
            fVal3 + fVal10 * fVal4,
            num,
            i,
            i,
            num
         );
         this.apply(
            fVal + fVal6 * g,
            fVal2,
            fVal3 + fVal7 * g,
            fVal + fVal6 * fVal5,
            fVal2,
            fVal3 + fVal7 * fVal5,
            fVal + fVal9 * fVal5,
            fVal2,
            fVal3 + fVal10 * fVal5,
            fVal + fVal9 * g,
            fVal2,
            fVal3 + fVal10 * g,
            i,
            num,
            num,
            i
         );
         fVal6 = fVal9;
         fVal7 = fVal10;
      }
   }

   public void apply(double d, double e, double f, float g, float h, int i) {
      this.apply(d, e, f, d, e + g, f, h, i, i & 16777215);
      this.apply(d, e, f, d, e + g, f, h * 0.3F, FxComponent.computeInt(i, i | 16777215, 0.7F), i & 16777215);
   }

   public void apply(double d, double e, double f, float g, float h, int i, int j, float k, float l, int m) {
      RenderComponent13.EC = i;
      RenderComponent13.CH = m;
      RenderComponent13.apply(this.aBb, new Matrix4f(), new Vec3d(d - this.aBd.x, e - this.aBd.y, f - this.aBd.z), g, h, j, k, l, 1.0F);
   }

   public void apply(double d, double e, double f, Quaternionf quaternionf, int i, float g, int j, float h) {
      RenderComponent17.apply(
         this.aBb, aBh, new Vector3f(computeFloat(d, this.aBd.x), computeFloat(e, this.aBd.y), computeFloat(f, this.aBd.z)), quaternionf, i, g, j, -15724524, h
      );
   }

   public void apply(double d, double e, double f, Quaternionf quaternionf, int i, int j, float g, int k, float h) {
      RenderComponent13.EC = i;
      RenderComponent13.CH = k;
      RenderComponent13.apply(
         this.aBb, aBh, new Vector3f(computeFloat(d, this.aBd.x), computeFloat(e, this.aBd.y), computeFloat(f, this.aBd.z)), quaternionf, j, g, h
      );
   }

   public void apply(double d, double e, double f, double g, double h, double i, double j, double k, double l, double m, double n, double o, int p) {
      this.apply(
         computeFloat(d, this.aBd.x),
         computeFloat(e, this.aBd.y),
         computeFloat(f, this.aBd.z),
         computeFloat(g, this.aBd.x),
         computeFloat(h, this.aBd.y),
         computeFloat(i, this.aBd.z),
         computeFloat(j, this.aBd.x),
         computeFloat(k, this.aBd.y),
         computeFloat(l, this.aBd.z),
         computeFloat(m, this.aBd.x),
         computeFloat(n, this.aBd.y),
         computeFloat(o, this.aBd.z),
         p,
         p,
         p,
         p
      );
   }

   public void apply(
      double d, double e, double f, double g, double h, double i, double j, double k, double l, double m, double n, double o, int p, int q, int r, int s
   ) {
      this.apply(
         computeFloat(d, this.aBd.x),
         computeFloat(e, this.aBd.y),
         computeFloat(f, this.aBd.z),
         computeFloat(g, this.aBd.x),
         computeFloat(h, this.aBd.y),
         computeFloat(i, this.aBd.z),
         computeFloat(j, this.aBd.x),
         computeFloat(k, this.aBd.y),
         computeFloat(l, this.aBd.z),
         computeFloat(m, this.aBd.x),
         computeFloat(n, this.aBd.y),
         computeFloat(o, this.aBd.z),
         p,
         q,
         r,
         s
      );
   }

   public static float computeFloat(double d, double e) {
      return (float)(d - e);
   }

   public boolean matches(double d, double e, double f, float g) {
      this.aBg.set(computeFloat(this.aBd.x, d), computeFloat(this.aBd.y, e), computeFloat(this.aBd.z, f));
      if (!(this.aBg.lengthSquared() < 1.0E-6F) && !(g <= 0.0F)) {
         this.aBg.normalize();
         this.aBe.set(0.0F, 1.0F, 0.0F).cross(this.aBg);
         if (this.aBe.lengthSquared() < 1.0E-4F) {
            this.aBe.set(1.0F, 0.0F, 0.0F);
         }

         this.aBe.normalize(g);
         this.aBf.set(this.aBg).cross(this.aBe).normalize(g);
         return true;
      } else {
         return false;
      }
   }

   public void apply(double d, double e, double f, int i, int j, int k) {
      float fVal = computeFloat(d, this.aBd.x);
      float fVal2 = computeFloat(e, this.aBd.y);
      float fVal3 = computeFloat(f, this.aBd.z);
      float fVal4 = fVal + this.aBe.x;
      float fVal5 = fVal2 + this.aBe.y;
      float fVal6 = fVal3 + this.aBe.z;

      for (int num = 1; num <= k; num++) {
         float fVal7 = (float) (Math.PI * 2) * num / k;
         float fVal8 = (float)Math.cos(fVal7);
         float fVal9 = (float)Math.sin(fVal7);
         float fVal10 = fVal + this.aBe.x * fVal8 + this.aBf.x * fVal9;
         float fVal11 = fVal2 + this.aBe.y * fVal8 + this.aBf.y * fVal9;
         float fVal12 = fVal3 + this.aBe.z * fVal8 + this.aBf.z * fVal9;
         this.apply(fVal, fVal2, fVal3, fVal4, fVal5, fVal6, fVal10, fVal11, fVal12, fVal, fVal2, fVal3, i, j, j, i);
         fVal4 = fVal10;
         fVal5 = fVal11;
         fVal6 = fVal12;
      }
   }

   public void apply(float f, float g, float h, float i, float j, float k, float l, float m, float n, float o, float p, float q, int r, int s, int t, int u) {
      this.aBb.vertex(this.aBc, f, g, h).color(r);
      this.aBb.vertex(this.aBc, i, j, k).color(s);
      this.aBb.vertex(this.aBc, l, m, n).color(t);
      this.aBb.vertex(this.aBc, o, p, q).color(u);
      this.aBb.vertex(this.aBc, o, p, q).color(u);
      this.aBb.vertex(this.aBc, l, m, n).color(t);
      this.aBb.vertex(this.aBc, i, j, k).color(s);
      this.aBb.vertex(this.aBc, f, g, h).color(r);
   }
}
