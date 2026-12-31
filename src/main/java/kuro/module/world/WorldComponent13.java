package kuro.module.world;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import kuro.module.render.RenderComponent5;
import kuro.render.gui.GuiComponent30;
import kuro.ui.widget.WidgetComponent6;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class WorldComponent13 {
   public static final List<String> LIST = List.of("Decay", "Dissolve", "Explosion", "Soul", "Ash", "Shards", "Frost");
   public static final int COUNT = 9000;
   public int count = 9000;
   public final List<WorldComponent13.Entry2> list = new ArrayList<>();
   public final Random random = new Random();
   public boolean flag;
   public boolean flagAlt;
   public Entity entity;

   public void update() {
      this.list.clear();
   }

   public boolean check() {
      return this.list.isEmpty();
   }

   public void apply(LivingEntity livingEntity, float f, String string, float g, float h, float i, float j, float k, boolean bl) {
      Vec3d vec = GuiComponent30.computeVec3d(livingEntity, f);
      float fVal = livingEntity.getHeight();
      float fVal2 = livingEntity.getWidth();
      this.entity = livingEntity;
      this.apply(
         vec,
         fVal,
         fVal2,
         livingEntity instanceof PlayerEntity || fVal > fVal2 * 1.6F && fVal > 1.2F,
         livingEntity.bodyYaw,
         livingEntity.getId(),
         string,
         g,
         h,
         i,
         j,
         k,
         bl
      );
   }

   public void apply(Vec3d vec3d, float f, float g, boolean bl, float h, int i, String string, float j, float k, float l, float m, float n, boolean bl2) {
      float[][] fValArr = compute(f, g, bl);
      List list2 = computeList(fValArr, h);
      float fVal = Math.max(0.3F, f);
      Vector3f vector3f3 = new Vector3f(0.0F, fVal * 0.5F, 0.0F);
      float fVal2 = 0.11F * k * (this.flag ? 0.5F : 1.0F);
      List list3 = new ArrayList();

      for (WorldComponent13.Entry3 entry3 : (Iterable<WorldComponent13.Entry3>)list2) {
         float fVal3 = Math.abs(entry3.getFloatMain() - entry3.amountExtraAlt()) * 16.0F;
         float fVal4 = Math.abs(entry3.getFloatNext() - entry3.getFloatAlt()) * 16.0F;
         float fVal5 = Math.abs(entry3.getFloatSub() - entry3.getFloat()) * 16.0F;
         float fVal6 = 2.0F * (fVal3 * fVal4 + fVal4 * fVal5 + fVal3 * fVal5);
         int num = Math.max(3, Math.round(fVal6 * fVal2));

         for (int num2 = 0; num2 < num; num2++) {
            float fVal7 = this.random.nextFloat();
            float fVal8 = this.random.nextFloat();
            float fVal9 = this.random.nextFloat() * (fVal3 * fVal4 + fVal4 * fVal5 + fVal3 * fVal5);
            boolean flag2 = this.random.nextBoolean();
            Vector3f vector3f4;
            if (fVal9 < fVal3 * fVal4) {
               vector3f4 = entry3.computeVector3f(fVal7, fVal8, flag2 ? 1.0F : 0.0F);
            } else if (fVal9 < fVal3 * fVal4 + fVal4 * fVal5) {
               vector3f4 = entry3.computeVector3f(flag2 ? 1.0F : 0.0F, fVal7, fVal8);
            } else {
               vector3f4 = entry3.computeVector3f(fVal7, flag2 ? 1.0F : 0.0F, fVal8);
            }

            list3.add(this.compute(vector3f4, vector3f3, fVal));
         }
      }

      if (string.equals("Shards")) {
         list3 = computeList(list3, 7);
      }

      Entity entity2 = this.flagAlt ? this.entity : null;
      this.apply(
         new WorldComponent13.Entry2(
            list3,
            vec3d,
            fVal,
            System.currentTimeMillis(),
            i,
            string,
            j,
            l,
            m,
            n,
            bl2,
            entity2,
            entity2 == null ? null : vec3d.subtract(entity2.getEntityPos()),
            fValArr,
            h,
            this.flagAlt,
            new Vec3d[1]
         )
      );
   }

   public void apply(Entity entity, Vec3d vec3d, int i, String string, float f, float g, float h, int j) {
      float fVal = 0.5F;
      Vector3f vector3f3 = new Vector3f(0.0F, fVal * 0.5F, 0.0F);
      if (this.flag) {
         i = Math.max(1, i / 2);
      }

      List list2 = new ArrayList(i);

      for (int num = 0; num < i; num++) {
         Vector3f vector3f4 = new Vector3f(this.random.nextFloat() - 0.5F, this.random.nextFloat() - 0.5F, this.random.nextFloat() - 0.5F);
         if (vector3f4.lengthSquared() < 1.0E-4F) {
            vector3f4.set(0.0F, 1.0F, 0.0F);
         }

         vector3f4.normalize().mul(0.08F + this.random.nextFloat() * 0.1F);
         list2.add(this.compute(new Vector3f(vector3f4).add(vector3f3), vector3f3, fVal));
      }

      if (string.equals("Shards")) {
         list2 = computeList(list2, 3);
      }

      Vec3d vec = vec3d.subtract(0.0, fVal * 0.5, 0.0);
      this.apply(
         new WorldComponent13.Entry2(
            list2,
            vec,
            fVal,
            System.currentTimeMillis(),
            j,
            string,
            f,
            0.0F,
            g,
            h,
            false,
            entity,
            entity == null ? null : vec.subtract(entity.getEntityPos()),
            null,
            0.0F,
            false,
            new Vec3d[1]
         )
      );
   }

   public static List<WorldComponent13.Entry> computeList(List<WorldComponent13.Entry> list, int i) {
      ArrayList list2 = new ArrayList(list.size() / i + 1);

      for (int num = 0; num < list.size(); num += i) {
         list2.add((WorldComponent13.Entry)list.get(num));
      }

      return list2;
   }

   public WorldComponent13.Entry compute(Vector3f vector3f, Vector3f vector3f2, float f) {
      Vector3f vector3f3 = new Vector3f(vector3f).sub(vector3f2);
      if (vector3f3.lengthSquared() < 1.0E-4F) {
         vector3f3.set(this.random.nextFloat() - 0.5F, 0.2F, this.random.nextFloat() - 0.5F);
      }

      vector3f3.normalize();
      Vector3f vector3f4 = new Vector3f(this.random.nextFloat() - 0.5F, this.random.nextFloat() - 0.5F, this.random.nextFloat() - 0.5F).mul(0.6F);
      return new WorldComponent13.Entry(
         vector3f, vector3f3.add(vector3f4), Math.max(0.0F, Math.min(1.0F, vector3f.y / f)), this.random.nextFloat(), 0.7F + this.random.nextFloat() * 0.6F
      );
   }

   public void apply(WorldComponent13.Entry2 arg) {
      this.list.add(arg);
      int num = 0;

      for (WorldComponent13.Entry2 entry2 : this.list) {
         num += entry2.listAlt().size();
      }

      while (num > this.count && this.list.size() > 1) {
         num -= this.list.remove(0).listAlt().size();
      }
   }

   public static float[][] compute(float f, float g, boolean bl) {
      ArrayList list2 = new ArrayList();
      if (bl) {
         float fVal = f / 1.8F;
         list2.add(new float[]{-0.25F, 0.0F, -0.125F, 0.0F, 0.75F, 0.125F});
         list2.add(new float[]{0.0F, 0.0F, -0.125F, 0.25F, 0.75F, 0.125F});
         list2.add(new float[]{-0.25F, 0.75F, -0.125F, 0.25F, 1.5F, 0.125F});
         list2.add(new float[]{-0.5F, 0.75F, -0.125F, -0.25F, 1.5F, 0.125F});
         list2.add(new float[]{0.25F, 0.75F, -0.125F, 0.5F, 1.5F, 0.125F});
         list2.add(new float[]{-0.25F, 1.5F, -0.25F, 0.25F, 2.0F, 0.25F});

         for (float[] fValArr : (Iterable<float[]>)list2) {
            for (int num = 0; num < 6; num++) {
               fValArr[num] *= num != 1 && num != 4 ? fVal : fVal * 0.9F;
            }
         }
      } else {
         list2.add(new float[]{-g / 2.0F, 0.0F, -g / 2.0F, g / 2.0F, f, g / 2.0F});
      }

      return (float[][])list2.toArray(new float[0][]);
   }

   public static List<WorldComponent13.Entry3> computeList(float[][] fs, float f) {
      double dVal = Math.toRadians(f);
      float fVal = (float)Math.cos(dVal);
      float fVal2 = (float)Math.sin(dVal);
      ArrayList list2 = new ArrayList(fs.length);

      for (float[] fValArr : fs) {
         float fVal3 = Float.MAX_VALUE;
         float fVal4 = -Float.MAX_VALUE;
         float fVal5 = Float.MAX_VALUE;
         float fVal6 = -Float.MAX_VALUE;

         for (int num = 0; num < 4; num++) {
            float fVal7 = (num & 1) == 0 ? fValArr[0] : fValArr[3];
            float fVal8 = (num & 2) == 0 ? fValArr[2] : fValArr[5];
            float fVal9 = fVal7 * fVal - fVal8 * fVal2;
            float fVal10 = fVal7 * fVal2 + fVal8 * fVal;
            fVal3 = Math.min(fVal3, fVal9);
            fVal4 = Math.max(fVal4, fVal9);
            fVal5 = Math.min(fVal5, fVal10);
            fVal6 = Math.max(fVal6, fVal10);
         }

         list2.add(new WorldComponent13.Entry3(fVal3, fValArr[1], fVal5, fVal4, fValArr[4], fVal6));
      }

      return list2;
   }

   public void apply(WorldComponent13.Contract arg, boolean bl, boolean bl2, Vec3d vec3d, RenderComponent5 arg2, RenderComponent5 arg3) {
      this.apply(arg, bl, bl2, vec3d, arg2, arg3, System.currentTimeMillis());
   }

   public void apply(WorldComponent13.Contract arg, boolean bl, boolean bl2, Vec3d vec3d, RenderComponent5 arg2, RenderComponent5 arg3, long l) {
      this.list.removeIf(argVal -> (float)(l - argVal.longValAlt()) > argVal.getFloatMain());
      if (!this.list.isEmpty()) {
         WorldComponent27.flag = this.flag;
         net.minecraft.client.util.math.MatrixStack.Entry mapEntry = new net.minecraft.client.util.math.MatrixStack.Entry();
         Vector3f vector3f3 = new Vector3f();

         for (WorldComponent13.Entry2 entry2 : this.list) {
            RenderComponent5 renderComponent5 = entry2.flagAltAlt() && !bl2 ? arg2 : arg3;
            float fVal = entry2.getFloatMain();
            float fVal2 = Math.min(1.0F, (float)(l - entry2.longValAlt()) / fVal);
            float fVal3 = fVal / 1000.0F;
            String str = entry2.textAlt();
            float fVal4 = 0.028F * entry2.getFloatAlt();
            Vec3d vec = entry2.vec3dAltAlt();
            double dVal = vec.x - vec3d.x;
            double dVal2 = vec.y - vec3d.y;
            double dVal3 = vec.z - vec3d.z;
            boolean flag2 = str.equals("Shards") || str.equals("Frost");
            boolean flag3 = !entry2.flagAltAlt();
            if (flag3 && str.equals("Soul")) {
               apply(renderComponent5, mapEntry, entry2, dVal, dVal2, dVal3, fVal2, fVal3, arg, bl, l);
            } else if (flag3 && str.equals("Ash")) {
               apply(renderComponent5, mapEntry, entry2, dVal, dVal2, dVal3, fVal2, fVal3, fVal4, bl);
            } else if (flag3 || !matches(renderComponent5, mapEntry, entry2, dVal, dVal2, dVal3, fVal2, fVal3, fVal4, arg, bl)) {
               for (WorldComponent13.Entry mapEntry2 : entry2.listAlt()) {
                  float fVal5 = str.equals("Dissolve")
                     ? entry2.getFloatNext() + mapEntry2.amountNextAlt() * 0.45F + mapEntry2.getFloat() * 0.08F
                     : entry2.getFloatNext() * (0.6F + mapEntry2.getFloat() * 0.4F);
                  float fVal6 = Math.max(0.0F, (fVal2 - fVal5) / Math.max(0.05F, 1.0F - fVal5));
                  float fVal7 = fVal6 * fVal3 * (1.0F - fVal5);
                  apply(flag2 ? "Shards" : str, mapEntry2, entry2, fVal7, fVal6, entry2.getFloatSub(), vector3f3);
                  float fVal8 = fVal2 < fVal5 ? 1.0F : (float)Math.pow(1.0F - fVal6, 1.3);
                  if (!(fVal8 <= 0.01F) && (!entry2.check() || !(fVal2 < fVal5))) {
                     float fVal9 = 0.75F + 0.25F * (float)Math.sin(l * 0.012 + mapEntry2.getFloat() * 40.0F);
                     int num = computeInt(arg, mapEntry2, fVal2, entry2.countAlt(), computeInt(str, mapEntry2, fVal6));
                     double dVal4 = fVal4 * mapEntry2.getFloatAlt() * (str.equals("Ash") ? 1.0F : 1.0F + fVal6 * 0.4F);
                     double dVal5 = dVal + vector3f3.x;
                     double dVal6 = dVal2 + vector3f3.y;
                     double dVal7 = dVal3 + vector3f3.z;
                     if (flag2) {
                        apply(renderComponent5, mapEntry, mapEntry2, dVal5, dVal6, dVal7, fVal7, fVal4, num, fVal8, bl);
                     } else {
                        if (bl) {
                           apply(renderComponent5, mapEntry, dVal5, dVal6, dVal7, dVal4 * 3.2, WidgetComponent6.computeInt(num, fVal8 * 0.22F * fVal9), 6);
                        }

                        float fVal10 = (float)dVal4 * 0.8F;
                        WorldComponent27.apply(
                           renderComponent5,
                           mapEntry,
                           dVal5,
                           dVal6,
                           dVal7,
                           fVal10,
                           fVal10,
                           fVal10,
                           false,
                           WidgetComponent6.computeInt(WidgetComponent6.computeInt(num, -1, 0.25F), fVal8 * fVal9),
                           0.35F,
                           0.0F,
                           0.0F
                        );
                     }
                  }
               }
            }
         }
      }
   }

   public static void apply(
      RenderComponent5 arg,
      net.minecraft.client.util.math.MatrixStack.Entry entry,
      WorldComponent13.Entry arg2,
      double d,
      double e,
      double f,
      float g,
      float h,
      int i,
      float j,
      boolean bl
   ) {
      float fVal = h * 5.5F * arg2.getFloatAlt();
      float fVal2 = fVal * (0.25F + 0.15F * arg2.getFloat());
      if (bl) {
         apply(arg, entry, d, e, f, fVal * 1.4, WidgetComponent6.computeInt(i, j * 0.16F), 6);
      }

      WorldComponent27.apply(
         arg,
         entry,
         d,
         e,
         f,
         fVal,
         fVal2,
         WorldComponent27.computeQuaternionf(arg2.getFloat(), g * (6.0F + arg2.getFloat() * 10.0F)),
         WidgetComponent6.computeInt(i, j * 0.85F),
         0.15F,
         arg2.getFloat() * 10.0F
      );
   }

   public static void apply(
      RenderComponent5 arg,
      net.minecraft.client.util.math.MatrixStack.Entry entry,
      WorldComponent13.Entry2 arg2,
      double d,
      double e,
      double f,
      float g,
      float h,
      WorldComponent13.Contract arg3,
      boolean bl,
      long l
   ) {
      List list2 = arg2.listAlt();
      int num = Math.max(2, Math.min(7, list2.size() / 6));

      for (int num2 = 0; num2 < num; num2++) {
         WorldComponent13.Entry mapEntry = (WorldComponent13.Entry)list2.get(num2 * list2.size() / num);
         float fVal = mapEntry.getFloat() * 0.25F;
         float fVal2 = Math.max(0.0F, Math.min(1.0F, (g - fVal) / Math.max(0.05F, 1.0F - fVal)));
         if (!(fVal2 <= 0.0F)) {
            float fVal3 = fVal2 * h;
            float fVal4 = 1.0F - (float)Math.pow(1.0F - fVal2, 2.0);
            float fVal5 = Math.min(1.0F, fVal2 * 5.0F) * (1.0F - (float)Math.pow(fVal2, 2.2));
            if (!(fVal5 <= 0.01F)) {
               Vector3f vector3f3 = mapEntry.getVector3f();
               float fVal6 = 0.35F * arg2.getFloatSub();
               double dVal = d + vector3f3.x * fVal6 * fVal4 + Math.sin(fVal3 * 3.1 + mapEntry.getFloat() * 9.0F) * 0.12;
               double dVal2 = e + arg2.amountExtraAlt() * 0.5 + fVal4 * 1.3 * arg2.getFloatSub() + Math.sin(fVal3 * 4.3 + num2) * 0.04;
               double dVal3 = f + vector3f3.z * fVal6 * fVal4 + Math.cos(fVal3 * 2.7 + mapEntry.getFloat() * 7.0F) * 0.12;
               float fVal7 = (0.09F + 0.05F * mapEntry.getFloatAlt()) * arg2.getFloatAlt() * (0.6F + 0.4F * fVal4);
               int num3 = computeInt(arg3, mapEntry, g, arg2.countAlt(), -8394241);
               int num4 = WidgetComponent6.computeInt(num3, -1, 0.55F);
               if (bl) {
                  apply(arg, entry, dVal * 1.002, dVal2 * 1.002, dVal3 * 1.002, fVal7 * 3.0, WidgetComponent6.computeInt(num3, fVal5 * 0.25F), 10);
               }

               WorldComponent27.apply(
                  arg,
                  entry,
                  dVal,
                  dVal2,
                  dVal3,
                  fVal7,
                  WidgetComponent6.computeInt(num4, fVal5 * 0.85F),
                  WidgetComponent6.computeInt(-15069136, fVal5 * 0.9F),
                  0.55F,
                  fVal3 * 6.0F + mapEntry.getFloat() * 10.0F
               );
            }
         }
      }
   }

   public static void apply(
      RenderComponent5 arg,
      net.minecraft.client.util.math.MatrixStack.Entry entry,
      WorldComponent13.Entry2 arg2,
      double d,
      double e,
      double f,
      float g,
      float h,
      float i,
      boolean bl
   ) {
      float fVal = arg2.getFloatSub();

      for (WorldComponent13.Entry mapEntry : arg2.listAlt()) {
         float fVal2 = g * h;
         float fVal3 = Math.min(1.0F, g * (0.85F + mapEntry.getFloat() * 0.3F));
         float fVal4 = Math.min(1.0F, g * 12.0F) * (1.0F - (float)Math.pow(fVal3, 1.6));
         if (!(fVal4 <= 0.01F)) {
            Vector3f vector3f3 = mapEntry.getVector3f();
            float fVal5 = (1.0F - (float)Math.exp(-fVal2 * 3.5F)) * 0.55F * fVal;
            float fVal6 = fVal2 * 0.35F + fVal2 * fVal2 * 0.06F;
            double dVal = Math.sin(fVal2 * 2.4 + mapEntry.getFloat() * 12.0F) * 0.12 * Math.min(1.0F, fVal2);
            double dVal2 = d + mapEntry.vector3fAltAlt().x + vector3f3.x * fVal5 + dVal;
            double dVal3 = e + mapEntry.vector3fAltAlt().y + Math.max(-mapEntry.vector3fAltAlt().y - 0.25, vector3f3.y * fVal5 * 0.6 + 0.15 * fVal5 - fVal6);
            double dVal4 = f + mapEntry.vector3fAltAlt().z + vector3f3.z * fVal5 + Math.cos(fVal2 * 2.1 + mapEntry.getFloat() * 9.0F) * 0.1 * Math.min(1.0F, fVal2);
            float fVal7 = i * 2.2F * mapEntry.getFloatAlt();
            float fVal8 = Math.max(0.0F, 1.0F - fVal2 / (0.35F + mapEntry.getFloat() * 0.5F));
            int num = WidgetComponent6.computeInt(-14475491, -6646642, mapEntry.getFloat());
            int num2 = WidgetComponent6.computeInt(num, -38372, fVal8 * 0.85F);
            int num3 = WidgetComponent6.computeInt(num, -15770, fVal8);
            if (bl && fVal8 > 0.05F) {
               apply(arg, entry, dVal2, dVal3, dVal4, fVal7 * 2.6, WidgetComponent6.computeInt(-34258, fVal4 * fVal8 * 0.35F), 6);
            }

            apply(arg, entry, dVal2, dVal3, dVal4, fVal7, fVal2, mapEntry, WidgetComponent6.computeInt(num2, fVal4), WidgetComponent6.computeInt(num3, fVal4));
         }
      }
   }

   public static void apply(
      RenderComponent5 arg,
      net.minecraft.client.util.math.MatrixStack.Entry entry,
      double d,
      double e,
      double f,
      float g,
      float h,
      WorldComponent13.Entry arg2,
      int i,
      int j
   ) {
      Quaternionf quat = new Quaternionf()
         .rotateY(arg2.getFloat() * 6.28F + h * (1.5F + arg2.getFloat() * 2.0F))
         .rotateX(h * (2.2F + arg2.getFloat() * 3.0F) + arg2.getFloat() * 4.0F);
      WorldComponent27.applyAlt(arg, entry, d, e, f, g, g * 0.14F, quat, WidgetComponent6.computeInt(i, j, 0.35F), 0.0F, arg2.getFloat());
   }

   public static boolean matches(
      RenderComponent5 arg,
      net.minecraft.client.util.math.MatrixStack.Entry entry,
      WorldComponent13.Entry2 arg2,
      double d,
      double e,
      double f,
      float g,
      float h,
      float i,
      WorldComponent13.Contract arg3,
      boolean bl
   ) {
      switch (arg2.textAlt()) {
         case "Ash":
            applyNext(arg, entry, arg2, d, e, f, g, h, i, arg3, bl);
            break;
         case "Soul":
            applySub(arg, entry, arg2, d, e, f, g, h, i, arg3, bl);
            break;
         case "Explosion":
            applyAlt(arg, entry, arg2, d, e, f, g, h, i, arg3, bl);
            break;
         case "Dissolve":
            applyExtra(arg, entry, arg2, d, e, f, g, h, i, arg3, bl);
            break;
         case "Decay":
            apply(arg, entry, arg2, d, e, f, g, h, i, arg3, bl);
            break;
         case "Frost":
            applyMain(arg, entry, arg2, d, e, f, g, h, i, arg3, bl);
            break;
         default:
            return false;
      }

      return true;
   }

   public static void applyNext(
      RenderComponent5 arg,
      net.minecraft.client.util.math.MatrixStack.Entry entry,
      WorldComponent13.Entry2 arg2,
      double d,
      double e,
      double f,
      float g,
      float h,
      float i,
      WorldComponent13.Contract arg3,
      boolean bl
   ) {
      float fVal = computeFloat((g - arg2.getFloatNext()) * 2.5F) * (1.0F - computeFloat(0.7F, 1.0F, g));
      if (fVal > 0.01F) {
         applyAlt(arg, entry, d, e + 0.012, f, 0.35 + arg2.amountExtraAlt() * 0.3, WidgetComponent6.computeInt(-15396594, fVal * 0.6F), 20);
      }

      for (WorldComponent13.Entry mapEntry : arg2.listAlt()) {
         Vector3f vector3f3 = mapEntry.vector3fAltAlt();
         float fVal2 = arg2.getFloatNext() + (1.0F - mapEntry.amountNextAlt()) * 0.38F + mapEntry.getFloat() * 0.05F;
         int num = WidgetComponent6.computeInt(-14015456, -7370364, mapEntry.getFloat());
         int num2 = computeInt(arg3, mapEntry, g, arg2.countAlt(), -38372);
         float fVal3 = i * 1.6F * mapEntry.getFloatAlt();
         if (g < fVal2) {
            if (!arg2.check()) {
               float fVal4 = computeFloat(1.0F - (fVal2 - g) / 0.09F);
               int num3 = WidgetComponent6.computeInt(WidgetComponent6.computeInt(-11911110, num, 0.3F * fVal4), num2, fVal4);
               if (bl && fVal4 > 0.2F) {
                  apply(arg, entry, d + vector3f3.x, e + vector3f3.y, f + vector3f3.z, fVal3 * 3.2, WidgetComponent6.computeInt(num2, fVal4 * 0.3F), 6);
               }

               float fVal5 = fVal3 * 0.7F;
               WorldComponent27.apply(
                  arg,
                  entry,
                  d + vector3f3.x,
                  e + vector3f3.y,
                  f + vector3f3.z,
                  fVal5,
                  fVal5,
                  fVal5,
                  WorldComponent27.computeQuaternionf(mapEntry.getFloat(), 0.0F),
                  num3,
                  fVal4 * 0.9F
               );
            }
         } else {
            float fVal6 = (g - fVal2) * h;
            float fVal7 = computeFloat(fVal6 / (0.55F + mapEntry.getFloat() * 0.5F + vector3f3.y * 0.35F));
            float fVal8 = fVal7 * fVal7 * (3.0F - 2.0F * fVal7);
            float fVal9 = fVal8 * (0.12F + 0.38F * mapEntry.getFloat());
            double dVal = 0.08 * (1.0F - fVal8);
            double dVal2 = d + vector3f3.x + mapEntry.getVector3f().x * fVal9 + Math.sin(fVal6 * 3.0F + mapEntry.getFloat() * 11.0F) * dVal;
            double dVal3 = f + vector3f3.z + mapEntry.getVector3f().z * fVal9 + Math.cos(fVal6 * 2.6F + mapEntry.getFloat() * 7.0F) * dVal;
            float fVal10 = computeFloat(0.6F + mapEntry.getFloat() * 0.15F, 0.98F, g);
            double dVal4 = e + Math.max(0.025, vector3f3.y * (1.0F - fVal8)) - fVal10 * 0.05;
            float fVal11 = 1.0F - fVal10;
            if (!(fVal11 <= 0.01F)) {
               float fVal12 = Math.max(0.0F, 1.0F - fVal6 / 0.4F);
               int num4 = WidgetComponent6.computeInt(num, num2, fVal12 * 0.9F);
               if (bl && fVal12 > 0.05F) {
                  apply(arg, entry, dVal2, dVal4, dVal3, fVal3 * 2.6, WidgetComponent6.computeInt(num2, fVal11 * fVal12 * 0.35F), 6);
               }

               if (fVal7 < 1.0F) {
                  apply(
                     arg,
                     entry,
                     dVal2,
                     dVal4,
                     dVal3,
                     fVal3 * 1.3F,
                     fVal6,
                     mapEntry,
                     WidgetComponent6.computeInt(num4, fVal11),
                     WidgetComponent6.computeInt(WidgetComponent6.computeInt(num4, -15770, fVal12), fVal11)
                  );
               } else {
                  Quaternionf quat = new Quaternionf().rotateY(mapEntry.getFloat() * 6.28F).rotateX((mapEntry.getFloat() - 0.5F) * 0.3F);
                  float fVal13 = fVal3 * (1.1F + fVal10 * 0.8F);
                  WorldComponent27.applyAlt(
                     arg,
                     entry,
                     dVal2,
                     dVal4 + fVal13 * 0.12F * (1.0F - fVal10),
                     dVal3,
                     fVal13,
                     fVal13 * 0.12F * (1.0F - fVal10 * 0.9F),
                     quat,
                     WidgetComponent6.computeInt(num4, fVal11 * 0.95F),
                     0.0F,
                     mapEntry.getFloat()
                  );
               }
            }
         }
      }
   }

   public static void applyMain(
      RenderComponent5 arg,
      net.minecraft.client.util.math.MatrixStack.Entry entry,
      WorldComponent13.Entry2 arg2,
      double d,
      double e,
      double f,
      float g,
      float h,
      float i,
      WorldComponent13.Contract arg3,
      boolean bl
   ) {
      float fVal = 0.34F;
      float fVal2 = 0.46F;
      float fVal3 = arg2.amountExtraAlt();
      int num = arg3 == null ? -6300417 : arg3.at(0.5F, 0.5F, g, arg2.countAlt()) | 0xFF000000;
      int num2 = WidgetComponent6.computeInt(num, -1, 0.6F);
      float fVal4 = computeFloat(0.0F, 0.34F, g);
      float fVal5 = fVal4 * (1.0F - computeFloat(0.82F, 1.0F, g));
      if (fVal5 > 0.01F) {
         applyAlt(arg, entry, d, e + 0.012, f, (0.35 + fVal3 * 0.4) * fVal4, WidgetComponent6.computeInt(num2, fVal5 * 0.38F), 24);
      }

      if (g < 0.46F) {
         float fVal6 = fVal3 * 1.02F * (1.0F - fVal4);
         float fVal7 = computeFloat(0.39000002F, 0.46F, g);
         double dVal = Math.toRadians(arg2.getFloat());
         float fVal8 = (float)Math.cos(dVal);
         float fVal9 = (float)Math.sin(dVal);
         Quaternionf quat = new Quaternionf().rotateY((float)(-dVal));
         int num3 = WidgetComponent6.computeInt(WidgetComponent6.computeInt(num, -1, 0.18F + 0.6F * fVal7), 0.94F);

         for (float[] fValArr : arg2.check() ? new float[0][] : arg2.amountArrayArrayAlt()) {
            float fVal10 = (fValArr[0] + fValArr[3]) * 0.5F;
            float fVal11 = (fValArr[2] + fValArr[5]) * 0.5F;
            float fVal12 = (fValArr[3] - fValArr[0]) * 0.5F;
            float fVal13 = (fValArr[5] - fValArr[2]) * 0.5F;
            double dVal2 = d + fVal10 * fVal8 - fVal11 * fVal9;
            double dVal3 = f + fVal10 * fVal9 + fVal11 * fVal8;
            float fVal14 = Math.clamp(fVal6, fValArr[1], fValArr[4]);
            if (fValArr[4] - fVal14 > 0.002F) {
               WorldComponent27.apply(
                  arg,
                  entry,
                  dVal2,
                  e + (fVal14 + fValArr[4]) * 0.5F,
                  dVal3,
                  fVal12 * 1.05F,
                  (fValArr[4] - fVal14) * 0.5F,
                  fVal13 * 1.05F,
                  quat,
                  num3,
                  0.22F + 0.7F * fVal7
               );
            }

            if (fVal14 - fValArr[1] > 0.002F) {
               WorldComponent27.apply(arg, entry, dVal2, e + (fValArr[1] + fVal14) * 0.5F, dVal3, fVal12, (fVal14 - fValArr[1]) * 0.5F, fVal13, quat, -11116432, 0.0F);
            }
         }

         for (WorldComponent13.Entry mapEntry : arg2.listAlt()) {
            Vector3f vector3f3 = mapEntry.vector3fAltAlt();
            float fVal15 = vector3f3.y - fVal6;
            if (bl && Math.abs(fVal15) < 0.07F && fVal4 < 0.999F) {
               apply(arg, entry, d + vector3f3.x, e + vector3f3.y, f + vector3f3.z, i * 3.6, WidgetComponent6.computeInt(-1, 0.5F * (1.0F - Math.abs(fVal15) / 0.07F)), 6);
            }

            if (fVal15 > 0.0F && mapEntry.getFloat() > 0.7F) {
               float fVal16 = computeFloat(fVal15 / 0.3F);
               fVal16 = 1.0F - (1.0F - fVal16) * (1.0F - fVal16);
               Vector3f vector3f4 = new Vector3f(mapEntry.getVector3f()).normalize();
               WorldComponent27.apply(
                  arg,
                  entry,
                  d + vector3f3.x,
                  e + vector3f3.y,
                  f + vector3f3.z,
                  i * 4.2F * mapEntry.getFloatAlt() * fVal16,
                  i * 0.9F * mapEntry.getFloatAlt() * fVal16,
                  new Quaternionf().rotationTo(0.0F, 1.0F, 0.0F, vector3f4.x, vector3f4.y, vector3f4.z),
                  WidgetComponent6.computeInt(num2, 0.92F),
                  0.3F + 0.6F * fVal7,
                  mapEntry.getFloat() * 10.0F
               );
            }
         }
      } else {
         float fVal17 = (g - 0.46F) / 0.53999996F;
         float fVal18 = fVal17 * h * 0.53999996F;
         float fVal19 = 1.0F - computeFloat(0.55F, 1.0F, fVal17);
         if (bl && fVal17 < 0.14F) {
            apply(arg, entry, d, e + fVal3 * 0.5, f, fVal3 * (0.5 + fVal17 * 4.0), WidgetComponent6.computeInt(-1, (1.0F - fVal17 / 0.14F) * 0.55F), 18);
         }

         if (!(fVal19 <= 0.01F)) {
            Vector3f vector3f5 = new Vector3f();
            int num4 = 0;

            for (WorldComponent13.Entry mapEntry2 : arg2.listAlt()) {
               apply("Shards", mapEntry2, arg2, fVal18, fVal17, arg2.getFloatSub(), vector3f5);
               int num5 = computeInt(arg3, mapEntry2, g, arg2.countAlt(), computeInt("Frost", mapEntry2, fVal17));
               double dVal4 = d + vector3f5.x;
               double dVal5 = e + vector3f5.y;
               double dVal6 = f + vector3f5.z;
               if (num4++ % 3 == 0) {
                  apply(arg, entry, mapEntry2, dVal4, dVal5, dVal6, fVal18, i * 1.35F, num5, fVal19, bl);
               } else {
                  float fVal20 = i * 1.25F * mapEntry2.getFloatAlt();
                  WorldComponent27.apply(
                     arg,
                     entry,
                     dVal4,
                     dVal5,
                     dVal6,
                     fVal20,
                     fVal20 * 0.55F,
                     fVal20 * 0.8F,
                     WorldComponent27.computeQuaternionf(mapEntry2.getFloat(), fVal18 * (5.0F + mapEntry2.getFloat() * 9.0F)),
                     WidgetComponent6.computeInt(WidgetComponent6.computeInt(num5, -1, 0.25F), fVal19 * 0.9F),
                     0.2F
                  );
               }
            }
         }
      }
   }

   public static void applySub(
      RenderComponent5 arg,
      net.minecraft.client.util.math.MatrixStack.Entry entry,
      WorldComponent13.Entry2 arg2,
      double d,
      double e,
      double f,
      float g,
      float h,
      float i,
      WorldComponent13.Contract arg3,
      boolean bl
   ) {
      float fVal = Math.min(0.75F, arg2.getFloatNext() + 0.35F);
      float fVal2 = computeFloat(fVal - 0.05F, 1.0F, g);
      double dVal = d + Math.sin(g * 9.0F) * 0.08 * fVal2;
      double dVal2 = e + arg2.amountExtraAlt() * 0.62 + fVal2 * fVal2 * 2.6 * arg2.getFloatSub();
      double dVal3 = f + Math.cos(g * 7.0F) * 0.08 * fVal2;
      int num = arg3 == null ? -8394241 : arg3.at(0.6F, 0.5F, g, arg2.countAlt()) | 0xFF000000;
      float fVal3 = computeFloat(arg2.getFloatNext(), arg2.getFloatNext() + 0.35F, g);
      if (fVal3 > 0.0F && fVal3 < 1.0F) {
         apply(arg, entry, d, e + 0.02, f, fVal3 * 1.4, fVal3 * 1.4 + 0.12, WidgetComponent6.computeInt(num, (1.0F - fVal3) * 0.6F), 28);
      }

      for (WorldComponent13.Entry mapEntry : arg2.listAlt()) {
         Vector3f vector3f3 = mapEntry.vector3fAltAlt();
         float fVal4 = arg2.getFloatNext() * (0.5F + mapEntry.getFloat() * 0.5F);
         float fVal5 = computeFloat((g - fVal4) / Math.max(0.05F, fVal - fVal4));
         if (!(fVal5 >= 1.0F)) {
            float fVal6 = fVal5 * fVal5 * (3.0F - 2.0F * fVal5);
            float fVal7 = fVal6 * 5.0F + mapEntry.getFloat() * 6.283F;
            double dVal4 = Math.sin(Math.PI * fVal6) * (0.2 + 0.2 * mapEntry.getFloat());
            double dVal5 = d + vector3f3.x + (dVal - d - vector3f3.x) * fVal6 + Math.cos(fVal7) * dVal4;
            double dVal6 = e + vector3f3.y + (dVal2 - e - vector3f3.y) * fVal6 + Math.sin(Math.PI * fVal6) * 0.15;
            double dVal7 = f + vector3f3.z + (dVal3 - f - vector3f3.z) * fVal6 + Math.sin(fVal7) * dVal4;
            float fVal8 = 1.0F - fVal6 * fVal6 * fVal6;
            int num2 = WidgetComponent6.computeInt(computeInt(arg3, mapEntry, g, arg2.countAlt(), -4655873), num, fVal5);
            double dVal8 = i * mapEntry.getFloatAlt() * (1.0F - 0.5F * fVal6);
            if (bl) {
               apply(arg, entry, dVal5, dVal6, dVal7, dVal8 * 3.2, WidgetComponent6.computeInt(num2, fVal8 * 0.25F), 6);
            }

            float fVal9 = (float)dVal8 * 0.85F;
            WorldComponent27.apply(
               arg,
               entry,
               dVal5,
               dVal6,
               dVal7,
               fVal9,
               fVal9,
               fVal9,
               false,
               WidgetComponent6.computeInt(WidgetComponent6.computeInt(num2, -1, 0.4F), fVal8),
               0.75F,
               0.0F,
               0.0F
            );
         }
      }

      float fVal10 = computeFloat(fVal * 0.6F, fVal, g) * (1.0F - computeFloat(0.8F, 1.0F, g));
      if (!(fVal10 <= 0.01F)) {
         float fVal11 = (0.14F + arg2.amountExtraAlt() * 0.1F) * arg2.getFloatAlt();

         for (int num3 = 6; num3 >= 1; num3--) {
            double dVal9 = dVal2 - fVal11 - num3 * 0.13 * (0.4 + fVal2);
            double dVal10 = dVal + Math.sin(g * 12.0F + num3) * 0.05 * num3;
            float fVal12 = fVal11 * (0.4F - num3 * 0.045F);
            WorldComponent27.apply(
               arg,
               entry,
               dVal10,
               dVal9,
               dVal3,
               fVal12,
               fVal12 * 1.3F,
               fVal12,
               false,
               WidgetComponent6.computeInt(num, fVal10 * (1.0F - num3 / 7.0F) * 0.5F),
               0.8F,
               0.15F,
               g * 9.0F + num3
            );
         }

         if (bl) {
            apply(arg, entry, dVal, dVal2, dVal3, fVal11 * 2.3, WidgetComponent6.computeInt(num, fVal10 * 0.28F), 14);
         }

         WorldComponent27.apply(
            arg,
            entry,
            dVal,
            dVal2,
            dVal3,
            fVal11,
            WidgetComponent6.computeInt(WidgetComponent6.computeInt(num, -1, 0.55F), fVal10 * 0.9F),
            WidgetComponent6.computeInt(-15853014, fVal10 * 0.9F),
            0.55F,
            g * h * 6.0F
         );
      }
   }

   public static void applyAlt(
      RenderComponent5 arg,
      net.minecraft.client.util.math.MatrixStack.Entry entry,
      WorldComponent13.Entry2 arg2,
      double d,
      double e,
      double f,
      float g,
      float h,
      float i,
      WorldComponent13.Contract arg3,
      boolean bl
   ) {
      float fVal = Math.max(0.04F, arg2.getFloatNext());
      float fVal2 = computeFloat((g - fVal) / (1.0F - fVal));
      float fVal3 = fVal2 * h * (1.0F - fVal);
      float fVal4 = arg2.getFloatSub();
      int num = arg3 == null ? -30178 : arg3.at(0.5F, 0.5F, g, arg2.countAlt()) | 0xFF000000;
      double dVal = e + arg2.amountExtraAlt() * 0.5;
      float fVal5 = computeFloat(fVal2 * 4.0F) * (1.0F - computeFloat(0.75F, 1.0F, g));
      if (fVal5 > 0.01F) {
         applyAlt(arg, entry, d, e + 0.012, f, 1.1 * fVal4, WidgetComponent6.computeInt(-15462387, fVal5 * 0.55F), 22);
      }

      if (fVal2 > 0.0F && fVal2 < 0.45F) {
         float fVal6 = fVal2 / 0.45F;
         apply(
            arg,
            entry,
            d,
            e + 0.03,
            f,
            fVal6 * 2.8 * fVal4,
            fVal6 * 2.8 * fVal4 + 0.3 * (1.0F - fVal6) + 0.05,
            WidgetComponent6.computeInt(WidgetComponent6.computeInt(-6480, num, fVal6), (1.0F - fVal6) * 0.75F),
            32
         );
      }

      List list2 = arg2.listAlt();
      Vector3f vector3f3 = new Vector3f();

      for (int num2 = 0; num2 < list2.size(); num2++) {
         WorldComponent13.Entry mapEntry = (WorldComponent13.Entry)list2.get(num2);
         Vector3f vector3f4 = mapEntry.vector3fAltAlt();
         if (g < fVal) {
            if (!arg2.check()) {
               float fVal7 = g / fVal;
               double dVal2 = 1.0 + fVal7 * 0.12;
               double dVal3 = d + vector3f4.x * dVal2;
               double dVal4 = e + vector3f4.y;
               double dVal5 = f + vector3f4.z * dVal2;
               int num3 = WidgetComponent6.computeInt(WidgetComponent6.computeInt(num, -16777216, 0.4F), -3392, fVal7);
               if (bl) {
                  apply(arg, entry, dVal3, dVal4, dVal5, i * 3.0F * mapEntry.getFloatAlt(), WidgetComponent6.computeInt(num, 0.2F * fVal7), 6);
               }

               float fVal8 = i * mapEntry.getFloatAlt() * 0.8F;
               WorldComponent27.apply(
                  arg, entry, dVal3, dVal4, dVal5, fVal8, fVal8, fVal8, WorldComponent27.computeQuaternionf(mapEntry.getFloat(), 0.0F), num3, fVal7
               );
            }
         } else if (num2 % 6 == 0) {
            float fVal9 = (1.0F - (float)Math.exp(-fVal3 * 2.5F)) * 0.9F * fVal4;
            double dVal6 = d + vector3f4.x + mapEntry.getVector3f().x * fVal9;
            double dVal7 = f + vector3f4.z + mapEntry.getVector3f().z * fVal9;
            double dVal8 = e + vector3f4.y + mapEntry.getVector3f().y * fVal9 * 0.5 + fVal3 * (0.6 + mapEntry.getFloat() * 0.5);
            float fVal10 = 0.26F * computeFloat(fVal2 * 6.0F) * (float)Math.pow(1.0F - fVal2, 1.2);
            float fVal11 = i * (2.4F + fVal3 * 4.0F) * mapEntry.getFloatAlt();
            if (fVal10 > 0.01F) {
               WorldComponent27.apply(
                  arg,
                  entry,
                  dVal6,
                  dVal8,
                  dVal7,
                  fVal11,
                  fVal11 * 0.9F,
                  fVal11,
                  true,
                  WidgetComponent6.computeInt(WidgetComponent6.computeInt(-11778238, -7370107, mapEntry.getFloat()), fVal10 * 1.4F),
                  0.1F,
                  0.1F,
                  mapEntry.getFloat() * 20.0F + fVal3 * 1.5F
               );
            }
         } else {
            apply("Explosion", mapEntry, arg2, fVal3, fVal2, fVal4, vector3f3);
            float fVal12 = computeFloat(fVal3 / (0.45F + mapEntry.getFloat() * 0.8F));
            int num4 = fVal12 < 0.25F
               ? WidgetComponent6.computeInt(-2872, num, fVal12 / 0.25F)
               : (
                  fVal12 < 0.65F
                     ? WidgetComponent6.computeInt(num, -5036530, (fVal12 - 0.25F) / 0.4F)
                     : WidgetComponent6.computeInt(-5036530, -12962510, (fVal12 - 0.65F) / 0.35F)
               );
            float fVal13 = (float)Math.pow(1.0F - fVal12, 1.1);
            if (!(fVal13 <= 0.01F)) {
               double dVal9 = d + vector3f3.x;
               double dVal10 = e + vector3f3.y;
               double dVal11 = f + vector3f3.z;
               double dVal12 = i * mapEntry.getFloatAlt() * (1.5F - fVal12 * 0.6F);
               if (bl && fVal12 < 0.65F) {
                  apply(arg, entry, dVal9, dVal10, dVal11, dVal12 * 3.4, WidgetComponent6.computeInt(num, fVal13 * 0.3F), 6);
               }

               if (num2 % 3 == 0) {
                  float fVal14 = (float)dVal12 * 0.9F;
                  WorldComponent27.apply(
                     arg,
                     entry,
                     dVal9,
                     dVal10,
                     dVal11,
                     fVal14,
                     fVal14 * 0.8F,
                     fVal14 * 1.1F,
                     WorldComponent27.computeQuaternionf(mapEntry.getFloat(), fVal3 * (5.0F + mapEntry.getFloat() * 8.0F)),
                     WidgetComponent6.computeInt(WidgetComponent6.computeInt(num4, -14015198, 0.4F), fVal13),
                     Math.max(0.0F, 1.0F - fVal12 * 1.6F)
                  );
               } else {
                  float fVal15 = (float)dVal12 * 0.85F;
                  WorldComponent27.apply(
                     arg,
                     entry,
                     dVal9,
                     dVal10,
                     dVal11,
                     fVal15,
                     fVal15,
                     fVal15,
                     false,
                     WidgetComponent6.computeInt(num4, fVal13),
                     1.0F,
                     0.15F,
                     mapEntry.getFloat() * 9.0F + fVal3 * 4.0F
                  );
               }
            }
         }
      }

      if (fVal2 > 0.0F && fVal2 < 0.2F) {
         float fVal16 = fVal2 / 0.2F;
         float fVal17 = (float)((0.4 + 1.3 * fVal16) * fVal4);
         WorldComponent27.apply(
            arg,
            entry,
            d,
            dVal,
            f,
            fVal17,
            fVal17,
            fVal17,
            true,
            WidgetComponent6.computeInt(WidgetComponent6.computeInt(-2344, num, fVal16), (1.0F - fVal16) * 0.75F),
            1.0F,
            0.025F,
            fVal16 * 6.0F
         );
         if (bl) {
            apply(arg, entry, d, dVal, f, fVal17 * 1.8, WidgetComponent6.computeInt(num, (1.0F - fVal16) * 0.4F), 18);
         }
      }
   }

   public static void applyExtra(
      RenderComponent5 arg,
      net.minecraft.client.util.math.MatrixStack.Entry entry,
      WorldComponent13.Entry2 arg2,
      double d,
      double e,
      double f,
      float g,
      float h,
      float i,
      WorldComponent13.Contract arg3,
      boolean bl
   ) {
      Vector3f vector3f3 = new Vector3f();

      for (WorldComponent13.Entry mapEntry : arg2.listAlt()) {
         Vector3f vector3f4 = mapEntry.vector3fAltAlt();
         float fVal = arg2.getFloatNext() + mapEntry.amountNextAlt() * 0.45F + mapEntry.getFloat() * 0.08F;
         int num = computeInt(arg3, mapEntry, g, arg2.countAlt(), WidgetComponent6.computeInt(-8522753, -3758849, mapEntry.amountNextAlt()));
         float fVal2 = i * 1.3F * mapEntry.getFloatAlt();
         if (g < fVal) {
            if (!arg2.check()) {
               float fVal3 = computeFloat(1.0F - (fVal - g) / 0.06F);
               int num2 = WidgetComponent6.computeInt(WidgetComponent6.computeInt(num, -16777216, 0.35F), -1, fVal3);
               if (bl && fVal3 > 0.3F) {
                  apply(arg, entry, d + vector3f4.x, e + vector3f4.y, f + vector3f4.z, fVal2 * 3.0F, WidgetComponent6.computeInt(num, fVal3 * 0.35F), 6);
               }

               float fVal4 = fVal2 * 0.65F;
               WorldComponent27.apply(
                  arg, entry, d + vector3f4.x, e + vector3f4.y, f + vector3f4.z, fVal4, fVal4, fVal4, new Quaternionf(), WidgetComponent6.computeInt(num2, 0.92F), fVal3
               );
            }
         } else {
            float fVal5 = computeFloat((g - fVal) / Math.max(0.05F, 1.0F - fVal));
            float fVal6 = fVal5 * h * (1.0F - fVal);
            apply("Dissolve", mapEntry, arg2, fVal6, fVal5, arg2.getFloatSub(), vector3f3);
            float fVal7 = (float)Math.pow(1.0F - fVal5, 1.2);
            if (!(fVal7 <= 0.01F)) {
               double dVal = d + vector3f3.x;
               double dVal2 = e + vector3f3.y;
               double dVal3 = f + vector3f3.z;
               int num3 = WidgetComponent6.computeInt(-1, num, computeFloat(fVal5 * 4.0F));
               if (bl) {
                  apply(arg, entry, dVal, dVal2, dVal3, fVal2 * 2.6, WidgetComponent6.computeInt(num, fVal7 * 0.22F), 6);
               }

               float fVal8 = fVal2 * 0.65F * (1.0F - 0.7F * fVal5);
               WorldComponent27.apply(
                  arg,
                  entry,
                  dVal,
                  dVal2,
                  dVal3,
                  fVal8,
                  fVal8,
                  fVal8,
                  WorldComponent27.computeQuaternionf(mapEntry.getFloat(), fVal6 * (3.0F + mapEntry.getFloat() * 4.0F)),
                  WidgetComponent6.computeInt(num3, fVal7),
                  0.5F
               );
            }
         }
      }
   }

   public static void apply(
      RenderComponent5 arg,
      net.minecraft.client.util.math.MatrixStack.Entry entry,
      WorldComponent13.Entry2 arg2,
      double d,
      double e,
      double f,
      float g,
      float h,
      float i,
      WorldComponent13.Contract arg3,
      boolean bl
   ) {
      float fVal = computeFloat(0.72F, 1.0F, g);
      float fVal2 = computeFloat(arg2.getFloatNext() + 0.2F, arg2.getFloatNext() + 0.65F, g) * (1.0F - fVal);
      if (fVal2 > 0.01F) {
         applyAlt(
            arg,
            entry,
            d,
            e + 0.012,
            f,
            0.25 + 0.75 * fVal2 * Math.max(0.6, arg2.amountExtraAlt() * 0.5),
            WidgetComponent6.computeInt(-13948398, fVal2 * 0.7F),
            22
         );
      }

      float fVal3 = computeFloat(0.0F, Math.max(0.2F, arg2.getFloatNext() + 0.35F), g);

      for (WorldComponent13.Entry mapEntry : arg2.listAlt()) {
         Vector3f vector3f3 = mapEntry.vector3fAltAlt();
         int num = computeInt(arg3, mapEntry, g, arg2.countAlt(), -9729490);
         int num2 = fVal3 < 0.5F
            ? WidgetComponent6.computeInt(-5731476, num, fVal3 * 2.0F)
            : WidgetComponent6.computeInt(num, -13424614, (fVal3 - 0.5F) * 1.4F);
         num2 = WidgetComponent6.computeInt(num2, -16777216, mapEntry.getFloat() * 0.25F);
         float fVal4 = i * 1.5F * mapEntry.getFloatAlt();
         if (mapEntry.getFloat() > 0.92F) {
            float fVal5 = arg2.getFloatNext() + 0.3F + (mapEntry.getFloat() - 0.92F) * 4.0F;
            float fVal6 = computeFloat((g - fVal5) / 0.3F);
            if (!(fVal6 <= 0.0F) && !(fVal6 >= 1.0F)) {
               double dVal = d + vector3f3.x * 1.6 + Math.sin(fVal6 * 14.0F + mapEntry.getFloat() * 30.0F) * 0.04;
               double dVal2 = e + 0.05 + fVal6 * (0.5 + vector3f3.y * 0.4);
               double dVal3 = f + vector3f3.z * 1.6;
               float fVal7 = computeFloat(0.85F, 1.0F, fVal6);
               double dVal4 = fVal4 * (0.9 + fVal6 * 0.8 + fVal7 * 1.5);
               apply(
                  arg,
                  entry,
                  dVal,
                  dVal2,
                  dVal3,
                  dVal4,
                  WidgetComponent6.computeInt(WidgetComponent6.computeInt(num, -1507408, 0.5F), 0.55F * (1.0F - fVal7)),
                  bl
               );
            }
         } else {
            float fVal8 = computeFloat(arg2.getFloatNext() + (1.0F - mapEntry.amountNextAlt()) * 0.1F, arg2.getFloatNext() + 0.55F, g);
            float fVal9 = (float)Math.pow(fVal8, 1.6);
            float fVal10 = fVal9 * (0.15F + 0.5F * mapEntry.amountNextAlt()) * arg2.getFloatSub();
            Vector3f vector3f4 = mapEntry.getVector3f();
            double dVal5 = Math.max(0.05, Math.sqrt(vector3f4.x * vector3f4.x + vector3f4.z * vector3f4.z));
            double dVal6 = Math.sin(g * 20.0F + mapEntry.getFloat() * 30.0F) * 0.02 * fVal8 * (1.0F - fVal8);
            double dVal7 = d + vector3f3.x + vector3f4.x / dVal5 * fVal10;
            double dVal8 = f + vector3f3.z + vector3f4.z / dVal5 * fVal10;
            double dVal9 = e + Math.max(0.02, vector3f3.y * (1.0F - fVal9)) - dVal6 - fVal * 0.05;
            float fVal11 = 1.0F - fVal;
            if (!(fVal11 <= 0.01F)) {
               if (fVal8 >= 1.0F) {
                  float fVal12 = fVal4 * (1.1F + fVal * 0.8F);
                  WorldComponent27.apply(
                     arg,
                     entry,
                     dVal7,
                     dVal9 + fVal12 * 0.2F * (1.0F - fVal),
                     dVal8,
                     fVal12,
                     fVal12 * 0.32F * (1.0F - fVal * 0.7F),
                     fVal12,
                     false,
                     WidgetComponent6.computeInt(num2, fVal11 * 0.95F),
                     0.0F,
                     0.12F,
                     mapEntry.getFloat() * 13.0F + g * 2.0F
                  );
               } else if (!arg2.check()) {
                  float fVal13 = fVal4 * 0.72F;
                  WorldComponent27.apply(
                     arg,
                     entry,
                     dVal7,
                     dVal9,
                     dVal8,
                     fVal13,
                     fVal13 * (1.0F - 0.45F * fVal9),
                     fVal13,
                     WorldComponent27.computeQuaternionf(mapEntry.getFloat(), fVal9 * 0.8F),
                     WidgetComponent6.computeInt(num2, fVal11),
                     0.0F
                  );
               }

               if (bl && fVal3 > 0.3F && fVal3 < 0.8F) {
                  apply(arg, entry, dVal7, dVal9, dVal8, fVal4 * 2.4, WidgetComponent6.computeInt(num, fVal11 * 0.12F), 6);
               }
            }
         }
      }
   }

   public static void apply(
      RenderComponent5 arg, net.minecraft.client.util.math.MatrixStack.Entry entry, double d, double e, double f, double g, int i, boolean bl
   ) {
      float fVal = (i >>> 24) / 255.0F;
      float fVal2 = (float)g;
      if (bl) {
         apply(arg, entry, d, e, f, g * 2.0, WidgetComponent6.computeInt(i, fVal * 0.3F), 8);
      }

      WorldComponent27.apply(arg, entry, d, e, f, fVal2, fVal2, fVal2, true, i, 0.2F, 0.0F, 0.0F);
      WorldComponent27.apply(
         arg,
         entry,
         d - g * 0.35,
         e + g * 0.4,
         f,
         fVal2 * 0.22F,
         fVal2 * 0.22F,
         fVal2 * 0.22F,
         false,
         WidgetComponent6.computeInt(-1, fVal * 0.9F),
         1.0F,
         0.0F,
         0.0F
      );
   }

   public static int computeInt(String string, WorldComponent13.Entry arg, float f) {
      return switch (string) {
         case "Explosion" -> f < 0.4F
            ? WidgetComponent6.computeInt(-3920, -30178, f / 0.4F)
            : WidgetComponent6.computeInt(-30178, -10868200, (f - 0.4F) / 0.6F);
         case "Dissolve" -> WidgetComponent6.computeInt(-8522753, -3758849, arg.amountNextAlt());
         case "Decay" -> WidgetComponent6.computeInt(-8413126, -12898529, Math.min(1.0F, f * 1.3F + arg.getFloat() * 0.2F));
         case "Soul" -> WidgetComponent6.computeInt(-4655873, -10495745, arg.getFloat());
         case "Ash" -> WidgetComponent6.computeInt(-14015456, -7370364, arg.getFloat());
         case "Frost" -> WidgetComponent6.computeInt(-1443585, -7352065, arg.getFloat());
         default -> WidgetComponent6.computeInt(-1771777, -7353345, arg.getFloat());
      };
   }

   public static int computeInt(WorldComponent13.Contract arg, WorldComponent13.Entry arg2, float f, int i, int j) {
      return arg == null ? j : arg.at(arg2.amountNextAlt(), arg2.getFloat(), f, i) | 0xFF000000;
   }

   public static float computeFloat(float f) {
      return Math.max(0.0F, Math.min(1.0F, f));
   }

   public static float computeFloat(float f, float g, float h) {
      float fVal = computeFloat((h - f) / Math.max(1.0E-4F, g - f));
      return fVal * fVal * (3.0F - 2.0F * fVal);
   }

   public static void apply(RenderComponent5 arg, net.minecraft.client.util.math.MatrixStack.Entry entry, double[] ds, double[] es, double[] fs, int i) {
      apply(arg, entry, ds, es, fs, new int[]{i, i, i, i});
   }

   public static void apply(RenderComponent5 arg, net.minecraft.client.util.math.MatrixStack.Entry entry, double[] ds, double[] es, double[] fs, int[] is) {
      for (int num = 0; num < 4; num++) {
         apply(arg, entry, ds[num], es[num], fs[num], is[num]);
      }

      for (int num2 = 3; num2 >= 0; num2--) {
         apply(arg, entry, ds[num2], es[num2], fs[num2], is[num2]);
      }
   }

   public static void applyAlt(
      RenderComponent5 arg, net.minecraft.client.util.math.MatrixStack.Entry entry, double d, double e, double f, double g, int i, int j
   ) {
      int num = i & 16777215;

      for (int num2 = 0; num2 < j; num2++) {
         double dVal = (Math.PI * 2) * num2 / j;
         double dVal2 = (Math.PI * 2) * (num2 + 1) / j;
         apply(
            arg,
            entry,
            new double[]{d, d + Math.cos(dVal) * g, d + Math.cos(dVal2) * g, d},
            new double[]{e, e, e, e},
            new double[]{f, f + Math.sin(dVal) * g, f + Math.sin(dVal2) * g, f},
            new int[]{i, num, num, i}
         );
      }
   }

   public static void apply(
      RenderComponent5 arg, net.minecraft.client.util.math.MatrixStack.Entry entry, double d, double e, double f, double g, double h, int i, int j
   ) {
      int num = i & 16777215;
      double dVal = (g + h) / 2.0;

      for (int num2 = 0; num2 < j; num2++) {
         double dVal2 = (Math.PI * 2) * num2 / j;
         double dVal3 = (Math.PI * 2) * (num2 + 1) / j;
         double dVal4 = Math.cos(dVal2);
         double dVal5 = Math.sin(dVal2);
         double dVal6 = Math.cos(dVal3);
         double dVal7 = Math.sin(dVal3);
         double[] dValArr = new double[]{e, e, e, e};
         apply(
            arg,
            entry,
            new double[]{d + dVal4 * g, d + dVal6 * g, d + dVal6 * dVal, d + dVal4 * dVal},
            dValArr,
            new double[]{f + dVal5 * g, f + dVal7 * g, f + dVal7 * dVal, f + dVal5 * dVal},
            new int[]{num, num, i, i}
         );
         apply(
            arg,
            entry,
            new double[]{d + dVal4 * dVal, d + dVal6 * dVal, d + dVal6 * h, d + dVal4 * h},
            dValArr,
            new double[]{f + dVal5 * dVal, f + dVal7 * dVal, f + dVal7 * h, f + dVal5 * h},
            new int[]{i, i, num, num}
         );
      }
   }

   public static void apply(RenderComponent5 arg, net.minecraft.client.util.math.MatrixStack.Entry entry, double d, double e, double f, double g, int i, int j) {
      double dVal = Math.sqrt(d * d + e * e + f * f);
      if (!(dVal < 1.0E-4)) {
         double dVal2 = -d / dVal;
         double dVal3 = -e / dVal;
         double dVal4 = -f / dVal;
         double dVal5 = 0.0;
         double dVal6 = 1.0;
         double dVal7 = 0.0;
         if (Math.abs(dVal3) > 0.95) {
            dVal5 = 1.0;
            dVal6 = 0.0;
         }

         double dVal8 = dVal6 * dVal4 - dVal7 * dVal3;
         double dVal9 = dVal7 * dVal2 - dVal5 * dVal4;
         double dVal10 = dVal5 * dVal3 - dVal6 * dVal2;
         double dVal11 = Math.sqrt(dVal8 * dVal8 + dVal9 * dVal9 + dVal10 * dVal10);
         dVal8 = dVal8 / dVal11 * g;
         dVal9 = dVal9 / dVal11 * g;
         dVal10 = dVal10 / dVal11 * g;
         double dVal12 = dVal3 * dVal10 - dVal4 * dVal9;
         double dVal13 = dVal4 * dVal8 - dVal2 * dVal10;
         double dVal14 = dVal2 * dVal9 - dVal3 * dVal8;
         double dVal15 = Math.sqrt(dVal12 * dVal12 + dVal13 * dVal13 + dVal14 * dVal14);
         dVal12 = dVal12 / dVal15 * g;
         dVal13 = dVal13 / dVal15 * g;
         dVal14 = dVal14 / dVal15 * g;
         int num = i & 16777215;
         double dVal16 = 0.0;
         double dVal17 = 0.0;
         double dVal18 = 0.0;

         for (int num2 = 0; num2 <= j; num2++) {
            double dVal19 = (Math.PI * 2) * num2 / j;
            double dVal20 = Math.cos(dVal19);
            double dVal21 = Math.sin(dVal19);
            double dVal22 = d + dVal8 * dVal20 + dVal12 * dVal21;
            double dVal23 = e + dVal9 * dVal20 + dVal13 * dVal21;
            double dVal24 = f + dVal10 * dVal20 + dVal14 * dVal21;
            if (num2 > 0) {
               apply(arg, entry, d, e, f, i);
               apply(arg, entry, dVal16, dVal17, dVal18, num);
               apply(arg, entry, dVal22, dVal23, dVal24, num);
               apply(arg, entry, d, e, f, i);
               apply(arg, entry, d, e, f, i);
               apply(arg, entry, dVal22, dVal23, dVal24, num);
               apply(arg, entry, dVal16, dVal17, dVal18, num);
               apply(arg, entry, d, e, f, i);
            }

            dVal16 = dVal22;
            dVal17 = dVal23;
            dVal18 = dVal24;
         }
      }
   }

   public static void apply(RenderComponent5 arg, net.minecraft.client.util.math.MatrixStack.Entry entry, double d, double e, double f, int i) {
      arg.vertex(entry, (float)d, (float)e, (float)f).color(i);
   }

   public static void apply(String string, WorldComponent13.Entry arg, WorldComponent13.Entry2 arg2, float f, float g, float h, Vector3f vector3f) {
      Vector3f vector3f3 = arg.vector3fAltAlt();
      Vector3f vector3f4 = arg.getVector3f();
      switch (string) {
         case "Dissolve":
            float fVal = f * f * 0.9F;
            float fVal2 = (float)Math.sin(f * 3.0F + arg.getFloat() * 12.0F) * 0.25F * g;
            vector3f.set(vector3f3.x + vector3f4.x * f * 0.25F * h + fVal2, vector3f3.y + fVal * h + f * 0.4F, vector3f3.z + vector3f4.z * f * 0.25F * h + fVal2 * 0.6F);
            break;
         case "Explosion":
            float fVal3 = 4.5F * h;
            float fVal4 = vector3f3.x + vector3f4.x * fVal3 * f;
            float fVal5 = vector3f3.z + vector3f4.z * fVal3 * f;
            float fVal6 = vector3f3.y + (vector3f4.y * fVal3 + 2.5F) * f - 9.8F * f * f * 0.5F;
            if (fVal6 < 0.02F) {
               fVal6 = 0.02F;
            }

            vector3f.set(fVal4, fVal6, fVal5);
            break;
         case "Soul":
            float fVal7 = 1.0F - (float)Math.pow(1.0F - g, 2.0);
            float fVal8 = fVal7 * 6.5F + arg.getFloat() * 6.283F;
            float fVal9 = (0.15F + 0.35F * (1.0F - arg.amountNextAlt())) * (1.0F - fVal7 * 0.6F) * h;
            float fVal10 = vector3f3.x * (1.0F - fVal7);
            float fVal11 = vector3f3.z * (1.0F - fVal7);
            vector3f.set(
               fVal10 + (float)Math.cos(fVal8) * fVal9 * fVal7,
               vector3f3.y + fVal7 * 2.8F * h + arg.amountNextAlt() * fVal7,
               fVal11 + (float)Math.sin(fVal8) * fVal9 * fVal7
            );
            break;
         case "Shards":
            float fVal12 = 3.2F * h;
            float fVal13 = vector3f3.x + vector3f4.x * fVal12 * f;
            float fVal14 = vector3f3.z + vector3f4.z * fVal12 * f;
            float fVal15 = vector3f3.y + (vector3f4.y * fVal12 + 2.2F) * f - 9.8F * f * f * 0.5F;
            if (fVal15 < 0.03F) {
               float fVal16 = Math.min(1.0F, (0.03F - fVal15) * 2.0F);
               fVal13 = vector3f3.x + vector3f4.x * fVal12 * f * (1.0F - 0.4F * fVal16);
               fVal14 = vector3f3.z + vector3f4.z * fVal12 * f * (1.0F - 0.4F * fVal16);
               fVal15 = 0.03F;
            }

            vector3f.set(fVal13, fVal15, fVal14);
            break;
         case "Ash":
            float fVal17 = Math.min(vector3f3.y, 4.9F * f * f * (0.4F + arg.getFloat() * 0.6F));
            float fVal18 = Math.min(1.0F, fVal17 / Math.max(0.1F, arg2.amountExtraAlt())) * 0.5F;
            vector3f.set(vector3f3.x + vector3f4.x * fVal18, Math.max(0.02F, vector3f3.y - fVal17), vector3f3.z + vector3f4.z * fVal18);
            break;
         default:
            float fVal19 = (1.0F - (float)Math.exp(-f * 1.6F)) * 1.4F * h;
            float fVal20 = f * 0.35F;
            float fVal21 = (float)Math.sin(f * 2.5F + arg.getFloat() * 9.0F) * 0.12F * g;
            vector3f.set(vector3f3.x + vector3f4.x * fVal19 + fVal21, vector3f3.y + vector3f4.y * fVal19 * 0.6F + fVal20, vector3f3.z + vector3f4.z * fVal19 - fVal21);
      }
   }

   public interface Contract {
      int at(float f, float g, float h, int i);
   }

   public record Entry(Vector3f vector3f, Vector3f vector3fAlt, float amount, float amountAlt, float amountNext) {

      public Vector3f vector3fAltAlt() {
         return this.vector3f;
      }

      public Vector3f getVector3f() {
         return this.vector3fAlt;
      }

      public float amountNextAlt() {
         return this.amount;
      }

      public float getFloat() {
         return this.amountAlt;
      }

      public float getFloatAlt() {
         return this.amountNext;
      }
   }

   public record Entry2(
      List<WorldComponent13.Entry> list,
      Vec3d vec3d,
      float amount,
      long longVal,
      int count,
      String text,
      float amountAlt,
      float amountNext,
      float amountMain,
      float amountSub,
      boolean flag,
      Entity entity,
      Vec3d vec3dAlt,
      float[][] amountArrayArray,
      float amountExtra,
      boolean flagAlt,
      Vec3d[] vec3dArray
   ) {

      public Vec3d vec3dAltAlt() {
         if (this.entity == null) {
            return this.vec3d;
         }

         if (!this.entity.isRemoved()) {
            this.vec3dArray[0] = GuiComponent30.computeVec3d(this.entity, GuiComponent30.getFloat()).add(this.vec3dAlt);
         }

         return this.vec3dArray[0] != null ? this.vec3dArray[0] : this.vec3d;
      }

      public List<WorldComponent13.Entry> listAlt() {
         return this.list;
      }

      public Vec3d getVec3d() {
         return this.vec3d;
      }

      public float amountExtraAlt() {
         return this.amount;
      }

      public long longValAlt() {
         return this.longVal;
      }

      public int countAlt() {
         return this.count;
      }

      public String textAlt() {
         return this.text;
      }

      public float getFloatMain() {
         return this.amountAlt;
      }

      public float getFloatNext() {
         return this.amountNext;
      }

      public float getFloatSub() {
         return this.amountMain;
      }

      public float getFloatAlt() {
         return this.amountSub;
      }

      public boolean flagAltAlt() {
         return this.flag;
      }

      public Entity entityAlt() {
         return this.entity;
      }

      public Vec3d getVec3dAlt() {
         return this.vec3dAlt;
      }

      public float[][] amountArrayArrayAlt() {
         return this.amountArrayArray;
      }

      public float getFloat() {
         return this.amountExtra;
      }

      public boolean check() {
         return this.flagAlt;
      }

      public Vec3d[] vec3dArrayAlt() {
         return this.vec3dArray;
      }
   }

   public record Entry3(float amount, float amountAlt, float amountNext, float amountMain, float amountSub, float amountExtra) {

      public Vector3f computeVector3f(float f, float g, float h) {
         return new Vector3f(
            this.amount + (this.amountMain - this.amount) * f,
            this.amountAlt + (this.amountSub - this.amountAlt) * g,
            this.amountNext + (this.amountExtra - this.amountNext) * h
         );
      }

      public float amountExtraAlt() {
         return this.amount;
      }

      public float getFloatAlt() {
         return this.amountAlt;
      }

      public float getFloat() {
         return this.amountNext;
      }

      public float getFloatMain() {
         return this.amountMain;
      }

      public float getFloatNext() {
         return this.amountSub;
      }

      public float getFloatSub() {
         return this.amountExtra;
      }
   }
}
