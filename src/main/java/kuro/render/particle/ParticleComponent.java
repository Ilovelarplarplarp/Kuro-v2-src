package kuro.render.particle;

import java.util.SplittableRandom;
import kuro.module.render.RenderComponent15;
import kuro.module.render.RenderComponent5;
import kuro.module.render.RenderComponent9;
import kuro.render.gl.GlComponent2;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.world.Heightmap.Type;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class ParticleComponent {
   public static final int COUNT = 1600;
   public static final int COUNTAlt = 240;
   public static final float AMOUNT = 42.0F;
   public static final float AMOUNTAlt = (float) (Math.PI * 2);
   public static final float AMOUNTNext = 0.94F;
   public static final float AMOUNTMain = 0.34F;
   public final ParticleComponent.Part[] refArray = new ParticleComponent.Part[1600];
   public final SplittableRandom splittableRandom = new SplittableRandom();
   public final Mutable mutable = new Mutable();
   public final MinecraftClient mc = MinecraftClient.getInstance();
   public ClientWorld clientWorld;
   public ParticleComponent.Mode ref;
   public double value;
   public double valueAlt;
   public double valueNext;
   public float amount;
   public float amountAlt;
   public long longVal;

   public ParticleComponent() {
      for (int num = 0; num < 1600; num++) {
         this.refArray[num] = new ParticleComponent.Part();
      }
   }

   public void update() {
      for (ParticleComponent.Part part : this.refArray) {
         part.amountCore = 0.0F;
      }

      this.amountAlt = 0.0F;
      this.clientWorld = null;
      RenderComponent9.apply(this);
   }

   public void apply(Object object, int i, float f, float g, float h) {
      ParticleComponent.Mode mode = switch (i) {
         case 1 -> ParticleComponent.Mode.REF;
         case 2 -> ParticleComponent.Mode.REFAlt;
         case 3 -> ParticleComponent.Mode.REFNext;
         case 4 -> ParticleComponent.Mode.REFMain;
         case 5 -> ParticleComponent.Mode.REFSub;
         case 6 -> ParticleComponent.Mode.REFExtra;
         default -> null;
         case 8 -> ParticleComponent.Mode.REFAlt;
      };
      Camera camera = GlComponent2.computeCamera(this.mc.gameRenderer);
      Vec3d vec = camera.getCameraPos();
      if (this.clientWorld != this.mc.world
         || mode != this.ref
         || Math.abs(vec.x - this.value) > 42.0
         || Math.abs(vec.y - this.valueAlt) > 42.0
         || Math.abs(vec.z - this.valueNext) > 42.0) {
         this.update();
         this.clientWorld = this.mc.world;
         this.ref = mode;
      }

      this.value = vec.x;
      this.valueAlt = vec.y;
      this.valueNext = vec.z;
      long longVal2 = System.nanoTime();
      float fVal = this.longVal != 0L && !this.mc.isPaused() ? Math.min(0.08F, (float)(longVal2 - this.longVal) * 1.0E-9F) : 0.0F;
      this.longVal = longVal2;
      if (mode == null) {
         RenderComponent9.apply(this);
      } else {
         this.amountAlt = Math.min(1.0F, this.amountAlt + fVal * 3.5F);
         float fVal2 = fVal * g;
         this.amount = (this.amount + fVal2) % 512.0F;
         float fVal3 = (float)Math.sin(this.amount * (float) (Math.PI * 2) / 8.0F) * 0.32F * h;
         int num = Math.min(1600, Math.round(mode.count * f));
         if (num == 0) {
            RenderComponent9.apply(this);
         } else {
            RenderComponent5 renderComponent5 = new RenderComponent5();
            Entry mapEntry = new Entry();
            int num2 = 240;

            for (int num3 = 0; num3 < num; num3++) {
               ParticleComponent.Part part = this.refArray[num3];
               float fVal4 = (float)(part.value - vec.x);
               float fVal5 = (float)(part.valueNext - vec.z);
               if (part.amountCore <= 0.0F || fVal4 * fVal4 + fVal5 * fVal5 > 1764.0F || Math.abs(part.valueAlt - vec.y) > 34.0) {
                  if (num2 == 0) {
                     continue;
                  }

                  num2--;
                  if (!this.matches(part, mode, vec)) {
                     continue;
                  }
               }

               this.apply(part, mode, fVal2, fVal3);
               if (!(part.amountCore <= 0.0F)) {
                  float fVal6 = (float)(part.value - vec.x);
                  float fVal7 = (float)(part.valueAlt - vec.y);
                  float fVal8 = (float)(part.valueNext - vec.z);
                  float fVal9 = fVal6 * fVal6 + fVal7 * fVal7 + fVal8 * fVal8;
                  float fVal10 = mode == ParticleComponent.Mode.REFAlt ? 0.8F : 0.3F;
                  float fVal11 = mode == ParticleComponent.Mode.REFMain ? 1.3F : 1.9F;
                  float fVal12 = computeFloat(fVal10 * fVal10, fVal11 * fVal11, fVal9)
                     * (1.0F - computeFloat(784.0F, 1764.0F, fVal9))
                     * computeFloat(0.0F, 0.7F, part.amountExtra)
                     * computeFloat(0.0F, 0.55F, part.amountCore)
                     * this.amountAlt;
                  if (!(fVal12 <= 0.004F)) {
                     this.apply(renderComponent5, mapEntry, mode, part, fVal6, fVal7, fVal8, fVal12, fVal3);
                  }
               }
            }

            RenderComponent9.apply(this, RenderComponent15.computeRenderLayerAlt(false), renderComponent5);
         }
      }
   }

   public void apply(RenderComponent5 arg, Entry entry, ParticleComponent.Mode arg2, ParticleComponent.Part arg3, float f, float g, float h, float i, float j) {
      switch (arg2) {
         case REFMain:
         case REFSub:
            int num = arg2 == ParticleComponent.Mode.REFMain
               ? computeInt(16758491, 16770288, arg3.amountAlt)
               : (arg3.amountAlt < 0.33F ? 13190954 : (arg3.amountAlt < 0.66F ? 14710830 : 15249482));
            Quaternionf quat = new Quaternionf()
               .rotateY(arg3.amountMain)
               .rotateX(arg3.flag ? (float) (Math.PI / 2) : arg3.amountSub)
               .rotateZ(arg3.amountAlt * (float) (Math.PI * 2));
            float fVal = arg3.amount * 0.5F;
            float fVal2 = arg3.amount * (arg2 == ParticleComponent.Mode.REFMain ? 0.32F : 0.26F);
            Vector3f vector3f = quat.transform(new Vector3f(0.0F, fVal, 0.0F));
            Vector3f vector3f2 = quat.transform(new Vector3f(fVal2, 0.0F, 0.0F));
            Vector3f vector3f3 = quat.transform(new Vector3f(0.0F, -fVal, 0.0F));
            Vector3f vector3f4 = quat.transform(new Vector3f(-fVal2, 0.0F, 0.0F));
            int num2 = computeInt(num, i * 0.95F);
            int num3 = computeInt(computeInt(num, 0, 0.18F), i * 0.95F);
            apply(
               arg,
               entry,
               f + vector3f.x,
               g + vector3f.y,
               h + vector3f.z,
               f + vector3f2.x,
               g + vector3f2.y,
               h + vector3f2.z,
               f + vector3f3.x,
               g + vector3f3.y,
               h + vector3f3.z,
               f + vector3f3.x,
               g + vector3f3.y,
               h + vector3f3.z,
               num2,
               num2,
               num3,
               num3
            );
            apply(
               arg,
               entry,
               f + vector3f.x,
               g + vector3f.y,
               h + vector3f.z,
               f + vector3f3.x,
               g + vector3f3.y,
               h + vector3f3.z,
               f + vector3f4.x,
               g + vector3f4.y,
               h + vector3f4.z,
               f + vector3f4.x,
               g + vector3f4.y,
               h + vector3f4.z,
               num3,
               num3,
               num2,
               num2
            );
            break;
         case REFExtra:
            Vector3f vector3f5 = new Vector3f(arg2.amountAlt * (1.0F + j) * 0.94F, arg2.amountNext, arg2.amountAlt * (1.0F + j) * 0.34F).normalize(arg3.amount);
            Vector3f vector3f6 = new Vector3f(vector3f5).cross(f, g, h);
            if (vector3f6.lengthSquared() < 1.0E-8F) {
               return;
            }

            vector3f6.normalize(0.008F);
            int num4 = computeInt(arg2.countAlt, i * 0.45F);
            int num5 = computeInt(arg2.countAlt, 0.0F);
            apply(
               arg,
               entry,
               f - vector3f6.x,
               g - vector3f6.y,
               h - vector3f6.z,
               f + vector3f6.x,
               g + vector3f6.y,
               h + vector3f6.z,
               f + vector3f6.x + vector3f5.x,
               g + vector3f6.y + vector3f5.y,
               h + vector3f6.z + vector3f5.z,
               f - vector3f6.x + vector3f5.x,
               g - vector3f6.y + vector3f5.y,
               h - vector3f6.z + vector3f5.z,
               num4,
               num4,
               num5,
               num5
            );
            break;
         default:
            float fVal3 = arg2 == ParticleComponent.Mode.REFNext ? 0.9F + 0.1F * (float)Math.sin(this.amount * 9.0F + arg3.amountAlt * 40.0F) : 1.0F;
            apply(
               arg,
               entry,
               f,
               g,
               h,
               arg3.amount * (arg2 == ParticleComponent.Mode.REFNext ? 1.6F : 1.0F),
               computeInt(arg2.countAlt, i * fVal3 * (arg2 == ParticleComponent.Mode.REF ? 0.55F : 0.9F))
            );
      }
   }

   public static void apply(RenderComponent5 arg, Entry entry, float f, float g, float h, float i, int j) {
      Vector3f vector3f = new Vector3f(-f, -g, -h);
      if (!(vector3f.lengthSquared() < 1.0E-6F)) {
         vector3f.normalize();
         Vector3f vector3f2 = new Vector3f(0.0F, 1.0F, 0.0F).cross(vector3f);
         if (vector3f2.lengthSquared() < 1.0E-4F) {
            vector3f2.set(1.0F, 0.0F, 0.0F);
         }

         vector3f2.normalize(i);
         Vector3f vector3f3 = new Vector3f(vector3f).cross(vector3f2).normalize(i);
         int num = j & 16777215;
         byte byteVal = 6;
         float fVal = f + vector3f2.x;
         float fVal2 = g + vector3f2.y;
         float fVal3 = h + vector3f2.z;

         for (int num2 = 1; num2 <= byteVal; num2++) {
            float fVal4 = (float) (Math.PI * 2) * num2 / byteVal;
            float fVal5 = MathHelper.cos(fVal4);
            float fVal6 = MathHelper.sin(fVal4);
            float fVal7 = f + vector3f2.x * fVal5 + vector3f3.x * fVal6;
            float fVal8 = g + vector3f2.y * fVal5 + vector3f3.y * fVal6;
            float fVal9 = h + vector3f2.z * fVal5 + vector3f3.z * fVal6;
            apply(arg, entry, f, g, h, fVal, fVal2, fVal3, fVal7, fVal8, fVal9, f, g, h, j, num, num, j);
            fVal = fVal7;
            fVal2 = fVal8;
            fVal3 = fVal9;
         }
      }
   }

   public static void apply(
      RenderComponent5 arg,
      Entry entry,
      float f,
      float g,
      float h,
      float i,
      float j,
      float k,
      float l,
      float m,
      float n,
      float o,
      float p,
      float q,
      int r,
      int s,
      int t,
      int u
   ) {
      arg.vertex(entry, f, g, h).color(r);
      arg.vertex(entry, i, j, k).color(s);
      arg.vertex(entry, l, m, n).color(t);
      arg.vertex(entry, o, p, q).color(u);
      arg.vertex(entry, o, p, q).color(u);
      arg.vertex(entry, l, m, n).color(t);
      arg.vertex(entry, i, j, k).color(s);
      arg.vertex(entry, f, g, h).color(r);
   }

   public int computeInt(double d, double e) {
      return this.mc.world.getTopY(Type.MOTION_BLOCKING, MathHelper.floor(d), MathHelper.floor(e));
   }

   public boolean matches(ParticleComponent.Part arg, ParticleComponent.Mode arg2, Vec3d vec3d) {
      float fVal = arg2 == ParticleComponent.Mode.REFAlt && this.splittableRandom.nextFloat() < 0.25F ? 23.1F : 42.0F;
      float fVal2 = (this.splittableRandom.nextFloat() * 2.0F - 1.0F) * fVal;
      float fVal3 = (this.splittableRandom.nextFloat() * 2.0F - 1.0F) * fVal;
      if (fVal2 * fVal2 + fVal3 * fVal3 > fVal * fVal) {
         return false;
      }

      double dVal = vec3d.x + fVal2;
      double dVal2 = vec3d.z + fVal3;
      int num = this.computeInt(dVal, dVal2);
      double dVal3 = Math.max(num + 0.16, vec3d.y - 17.0);
      double dVal4 = vec3d.y + (arg2 == ParticleComponent.Mode.REF ? 10 : 22);
      if (dVal3 >= dVal4) {
         return false;
      }

      arg.value = dVal;
      arg.valueNext = dVal2;
      arg.valueAlt = dVal3 + this.splittableRandom.nextFloat() * (dVal4 - dVal3);
      arg.amountAlt = this.splittableRandom.nextFloat();
      boolean flag2 = arg2 == ParticleComponent.Mode.REFAlt || arg2 == ParticleComponent.Mode.REFSub;
      arg.amountNext = flag2 ? 0.68F + this.splittableRandom.nextFloat() * 0.64F : 1.0F;
      arg.valueMain = flag2 ? 0.7 + arg.amountAlt * 0.6 : 0.8 + arg.amountAlt * 0.4;
      float fVal4 = this.splittableRandom.nextFloat();
      arg.amount = arg2.amount * ((arg2 == ParticleComponent.Mode.REFAlt ? 0.58F : 0.5F) + fVal4 * fVal4 * 1.15F);
      arg.amountMain = this.splittableRandom.nextFloat() * (float) (Math.PI * 2);
      arg.amountSub = this.splittableRandom.nextFloat() * (float) (Math.PI * 2);
      arg.amountExtra = 0.15F + arg.amountAlt * 0.62F;
      arg.amountCore = (arg2 == ParticleComponent.Mode.REFExtra ? 2.8F : 8.0F) + this.splittableRandom.nextFloat() * 5.0F;
      arg.amountAux = 0.0F;
      arg.flag = false;
      return true;
   }

   public void apply(ParticleComponent.Part arg, ParticleComponent.Mode arg2, float f, float g) {
      arg.amountExtra += f;
      arg.amountCore -= f;
      if (arg.flag) {
         arg.amountAux += f;
         if (this.computeInt(arg.value, arg.valueNext) != arg.count) {
            arg.amountCore = 0.0F;
         }
      } else {
         float fVal = MathHelper.sin(arg.amountSub);
         float fVal2 = arg2.amountAlt * (1.0F + g) * arg.amountNext;
         float fVal3 = arg2.amountMain * fVal;
         double dVal = arg.value + (fVal2 * 0.94F - fVal3 * 0.34F) * f;
         double dVal2 = arg.valueNext + (fVal2 * 0.34F + fVal3 * 0.94F) * f;
         double dVal3 = arg2 == ParticleComponent.Mode.REFSub ? 0.32 : 0.18;
         double dVal4 = arg.valueAlt + (arg2.amountNext * arg.valueMain + fVal * arg2.amountMain * dVal3) * f;
         int num = this.computeInt(dVal, dVal2);
         double dVal5 = num + (arg2.flag ? 0.012 : 0.055);
         if (dVal4 <= dVal5) {
            this.mutable.set(MathHelper.floor(dVal), num - 1, MathHelper.floor(dVal2));
            if (!arg2.flag
               || arg.valueAlt < dVal5
               || !this.mc.world.getBlockState(this.mutable).isSideSolidFullSquare(this.mc.world, this.mutable, Direction.UP)) {
               arg.amountCore = 0.0F;
               return;
            }

            arg.flag = true;
            arg.count = num;
            arg.amountCore = 2.0F + arg.amountAlt * 2.5F;
            dVal4 = dVal5;
         }

         arg.value = dVal;
         arg.valueAlt = dVal4;
         arg.valueNext = dVal2;
         arg.amountMain = (arg.amountMain + f * (0.66F + arg.amountAlt * 1.7F)) % (float) (Math.PI * 2);
         arg.amountSub = (arg.amountSub + f * (2.1F - arg.amountAlt * 1.05F)) % (float) (Math.PI * 2);
      }
   }

   public static float computeFloat(float f, float g, float h) {
      float fVal = Math.min(1.0F, Math.max(0.0F, (h - f) / (g - f)));
      return fVal * fVal * (3.0F - 2.0F * fVal);
   }

   public static int computeInt(int i, float f) {
      return Math.round(Math.clamp(f, 0.0F, 1.0F) * 255.0F) << 24 | i & 16777215;
   }

   public static int computeInt(int i, int j, float f) {
      int num = (int)((i >> 16 & 0xFF) + ((j >> 16 & 0xFF) - (i >> 16 & 0xFF)) * f);
      int num2 = (int)((i >> 8 & 0xFF) + ((j >> 8 & 0xFF) - (i >> 8 & 0xFF)) * f);
      int num3 = (int)((i & 0xFF) + ((j & 0xFF) - (i & 0xFF)) * f);
      return num << 16 | num2 << 8 | num3;
   }

   public enum Mode {
      REF(1560, 0.05F, 4.1F, -0.08F, 0.32F, false, 14793346),
      REFAlt(1600, 0.069F, 0.72F, -0.79F, 0.54F, false, 15923455),
      REFNext(1140, 0.046F, 1.02F, 0.67F, 0.44F, false, 16747082),
      REFMain(1430, 0.148F, 0.98F, -0.59F, 0.83F, true, 16758491),
      REFSub(1080, 0.163F, 1.5F, -0.89F, 0.85F, true, 14710830),
      REFExtra(1450, 0.34F, 3.2F, -13.0F, 0.2F, false, 12110048);

      public final int count;
      public final int countAlt;
      public final float amount;
      public final float amountAlt;
      public final float amountNext;
      public final float amountMain;
      public final boolean flag;

      Mode(int j, float f, float g, float h, float k, boolean bl, int l) {
         this.count = j;
         this.amount = f;
         this.amountAlt = g;
         this.amountNext = h;
         this.amountMain = k;
         this.flag = bl;
         this.countAlt = l;
      }
   }

   public static final class Part {
      public double value;
      public double valueAlt;
      public double valueNext;
      public double valueMain;
      public float amount;
      public float amountAlt;
      public float amountNext;
      public float amountMain;
      public float amountSub;
      public float amountExtra;
      public float amountCore;
      public float amountAux;
      public int count;
      public boolean flag;
   }
}
