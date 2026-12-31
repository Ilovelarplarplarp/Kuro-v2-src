package kuro.core.track;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import kuro.core.cfg.CfgComponent2;
import kuro.core.cfg.CfgComponent21;
import kuro.core.cfg.CfgComponent9;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent12;
import kuro.core.world.WorldComponent6;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.module.client.ClickGUIModule;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;

public class TrackComponent3 extends RegistryComponent4 {
   public static final byte BYTEVAL = 35;
   public static final int COUNT = 1500;
   public final WorldComponent8 ref = new WorldComponent8("Totem Pops", "Burst of sparkles when a totem pops", true);
   public final WorldComponent8 refAlt = new WorldComponent8("Projectiles", "Trails behind arrows, pearls and the like", true);
   public final WorldComponent8 refNext = new WorldComponent8("Footsteps", "Little puffs where players walk", true);
   public final WorldComponent12 refMain = new WorldComponent12("Colors", "How they're coloured", "Rainbow", List.of("Rainbow", "Theme", "Custom"));
   public final WorldComponent6 refSub = new WorldComponent6("Color", "Particle colour", -38187);
   public final WorldComponent10 refExtra = new WorldComponent10("Size", "Particle size", 1.0, 0.3, 3.0, 0.1);
   public final WorldComponent10 refCore = new WorldComponent10("Amount", "How many to spawn", 1.0, 0.25, 3.0, 0.25);
   public final List<TrackComponent3.Part> list = new ArrayList<>();
   public final Random random = new Random();

   public TrackComponent3() {
      super("Particles", "Rainbow sparkles for totem pops, projectiles and footsteps", RegistryMode.REF_10);
      this.apply(this.ref, this.refAlt, this.refNext, this.refMain, this.refSub, this.refExtra, this.refCore);
      this.refSub.compute(() -> this.refMain.matches("Custom"));
   }

   @Override
   public void updateAlt() {
      this.list.clear();
   }

   @KuroEvent6
   public void apply(CfgComponent21 arg) {
      this.list.clear();
   }

   @KuroEvent6
   public void apply(CfgComponent2 arg) {
      if (this.ref.getBoolean() && arg.checkAlt() && arg.getPacket() instanceof EntityStatusS2CPacket entityStatusS2CPacket && entityStatusS2CPacket.getStatus() == 35) {
         this.mc.execute(() -> {
            Entity elem = this.mc.world == null ? null : entityStatusS2CPacket.getEntity(this.mc.world);
            if (elem != null) {
               this.apply(elem);
            }
         });
      }
   }

   public void apply(Entity entity) {
      int num = Math.round(42.0F * this.refCore.getFloat());

      for (int num2 = 0; num2 < num; num2++) {
         TrackComponent3.Part part = this.compute(entity.getX(), entity.getY() + entity.getHeight() * 0.6, entity.getZ(), 26 + this.random.nextInt(18));
         double dVal = this.random.nextDouble() * Math.PI * 2.0;
         double dVal2 = this.random.nextDouble() * 0.45;
         double dVal3 = 0.12 + this.random.nextDouble() * 0.2;
         part.valueCore = Math.cos(dVal) * dVal3;
         part.value_8 = Math.sin(dVal) * dVal3;
         part.valueAux = dVal2 + 0.05;
         part.amount = 0.014F;
         part.amountAlt = 1.1F + this.random.nextFloat() * 0.6F;
      }
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (arg.checkAlt() && this.mc.world != null && this.mc.player != null) {
         float fVal = this.refCore.getFloat();
         if (this.refAlt.getBoolean()) {
            for (Entity entity2 : this.mc.world.getEntities()) {
               if (entity2 instanceof ProjectileEntity && !(entity2.squaredDistanceTo(this.mc.player) > 9216.0) && !(entity2.getVelocity().lengthSquared() < 0.02)) {
                  for (int num = 0; num < Math.max(1, Math.round(2.0F * fVal)); num++) {
                     TrackComponent3.Part part = this.compute(entity2.getX(), entity2.getY() + entity2.getHeight() / 2.0F, entity2.getZ(), 12 + this.random.nextInt(8));
                     part.valueCore = (this.random.nextDouble() - 0.5) * 0.03;
                     part.valueAux = (this.random.nextDouble() - 0.5) * 0.03;
                     part.value_8 = (this.random.nextDouble() - 0.5) * 0.03;
                     part.amountAlt = 0.8F;
                  }
               }
            }
         }

         if (this.refNext.getBoolean()) {
            for (PlayerEntity player2 : this.mc.world.getPlayers()) {
               if (!(player2.squaredDistanceTo(this.mc.player) > 1024.0) && player2.isOnGround() && !player2.isInvisible()) {
                  double dVal = player2.getX() - player2.lastX;
                  double dVal2 = player2.getZ() - player2.lastZ;
                  if (!(dVal * dVal + dVal2 * dVal2 < 0.003) && player2.age % 3 == 0) {
                     for (int num2 = 0; num2 < Math.max(1, Math.round(3.0F * fVal)); num2++) {
                        TrackComponent3.Part part2 = this.compute(
                           player2.getX() + (this.random.nextDouble() - 0.5) * 0.4,
                           player2.getY() + 0.05,
                           player2.getZ() + (this.random.nextDouble() - 0.5) * 0.4,
                           14 + this.random.nextInt(8)
                        );
                        part2.valueAux = 0.02 + this.random.nextDouble() * 0.04;
                        part2.valueCore = (this.random.nextDouble() - 0.5) * 0.04;
                        part2.value_8 = (this.random.nextDouble() - 0.5) * 0.04;
                        part2.amountAlt = 0.6F;
                     }
                  }
               }
            }
         }

         for (int num3 = this.list.size() - 1; num3 >= 0; num3--) {
            TrackComponent3.Part part3 = this.list.get(num3);
            if (++part3.count >= part3.countAlt) {
               this.list.remove(num3);
            } else {
               part3.valueMain = part3.value;
               part3.valueSub = part3.valueAlt;
               part3.valueExtra = part3.valueNext;
               part3.value = part3.value + part3.valueCore;
               part3.valueAlt = part3.valueAlt + part3.valueAux;
               part3.valueNext = part3.valueNext + part3.value_8;
               part3.valueAux = part3.valueAux - part3.amount;
               part3.valueCore *= 0.93;
               part3.valueAux *= 0.93;
               part3.value_8 *= 0.93;
               part3.amountMain = part3.amountMain + part3.amountSub;
            }
         }
      }
   }

   public TrackComponent3.Part compute(double d, double e, double f, int i) {
      if (this.list.size() >= 1500) {
         this.list.remove(0);
      }

      TrackComponent3.Part part = new TrackComponent3.Part();
      part.value = part.valueMain = d;
      part.valueAlt = part.valueSub = e;
      part.valueNext = part.valueExtra = f;
      part.countAlt = i;
      part.amountNext = this.random.nextFloat();
      part.amountMain = this.random.nextFloat() * 6.28F;
      part.amountSub = (this.random.nextFloat() - 0.5F) * 0.3F;
      this.list.add(part);
      return part;
   }

   public int computeInt(TrackComponent3.Part arg, float f) {
      return switch (this.refMain.getTextMain()) {
         case "Theme" -> {
            ClickGUIModule clickGUIModule = RegistryComponent.REF.compute(ClickGUIModule.class);
            yield clickGUIModule == null ? -38187 : clickGUIModule.getIntAlt() | 0xFF000000;
         }
         case "Custom" -> this.refSub.getInteger() | 0xFF000000;
         default -> computeInt((arg.amountNext + f * 0.35F) % 1.0F);
      };
   }

   public static int computeInt(float f) {
      float fVal = computeFloat(f + 0.33333334F);
      float fVal2 = computeFloat(f);
      float fVal3 = computeFloat(f - 0.33333334F);
      return 0xFF000000 | Math.round(fVal * 255.0F) << 16 | Math.round(fVal2 * 255.0F) << 8 | Math.round(fVal3 * 255.0F);
   }

   public static float computeFloat(float f) {
      f -= (float)Math.floor(f);
      float fVal = Math.max(0.0F, Math.min(1.0F, Math.abs(f * 6.0F - 3.0F) - 1.0F));
      return 0.35F + 0.65F * fVal;
   }

   public void apply(VertexConsumer vertexConsumer, Matrix4f matrix4f, Vec3d vec3d, float f) {
      float fVal = (float)(System.currentTimeMillis() % 100000L) / 1000.0F;
      float fVal2 = 0.07F * this.refExtra.getFloat();

      for (TrackComponent3.Part part : this.list) {
         float fVal3 = (float)(MathHelper.lerp(f, part.valueMain, part.value) - vec3d.x);
         float fVal4 = (float)(MathHelper.lerp(f, part.valueSub, part.valueAlt) - vec3d.y);
         float fVal5 = (float)(MathHelper.lerp(f, part.valueExtra, part.valueNext) - vec3d.z);
         float fVal6 = fVal3 * fVal3 + fVal4 * fVal4 + fVal5 * fVal5;
         if (!(fVal6 > 9216.0F) && !(fVal6 < 0.01F)) {
            float fVal7 = (part.count + f) / part.countAlt;
            float fVal8 = 1.0F - fVal7 * fVal7;
            float fVal9 = fVal2 * part.amountAlt * (1.0F - 0.5F * fVal7);
            float fVal10 = 1.0F / (float)Math.sqrt(fVal6);
            float fVal11 = fVal3 * fVal10;
            float fVal12 = fVal4 * fVal10;
            float fVal13 = fVal5 * fVal10;
            float fVal14 = -fVal13;
            float fVal15 = fVal11;
            float fVal16 = (float)Math.sqrt(fVal14 * fVal14 + fVal15 * fVal15);
            if (fVal16 < 1.0E-4F) {
               fVal14 = 1.0F;
               fVal15 = 0.0F;
               fVal16 = 1.0F;
            }

            fVal14 /= fVal16;
            fVal15 /= fVal16;
            float fVal17 = -fVal15 * fVal12;
            float fVal18 = fVal15 * fVal11 - fVal14 * fVal13;
            float fVal19 = fVal14 * fVal12;
            float fVal20 = part.amountMain + part.amountSub * f;
            float fVal21 = (float)Math.cos(fVal20);
            float fVal22 = (float)Math.sin(fVal20);
            float fVal23 = fVal14 * fVal21 + fVal17 * fVal22;
            float fVal24 = fVal18 * fVal22;
            float fVal25 = fVal15 * fVal21 + fVal19 * fVal22;
            float fVal26 = -fVal14 * fVal22 + fVal17 * fVal21;
            float fVal27 = fVal18 * fVal21;
            float fVal28 = -fVal15 * fVal22 + fVal19 * fVal21;
            int num = this.computeInt(part, fVal);
            apply(vertexConsumer, matrix4f, fVal3, fVal4, fVal5, fVal23, fVal24, fVal25, fVal26, fVal27, fVal28, fVal9 * 2.4F, 0.55F, computeInt(num, fVal8 * 0.22F));
            apply(vertexConsumer, matrix4f, fVal3, fVal4, fVal5, fVal23, fVal24, fVal25, fVal26, fVal27, fVal28, fVal9, 0.28F, computeInt(num, fVal8));
         }
      }
   }

   public static void apply(
      VertexConsumer vertexConsumer,
      Matrix4f matrix4f,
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
      int q
   ) {
      float[] fValArr = new float[8];
      float[] fValArr2 = new float[8];
      float[] fValArr3 = new float[8];

      for (int num = 0; num < 8; num++) {
         double dVal = (Math.PI / 4) * num;
         float fVal = num % 2 == 0 ? o : o * p;
         float fVal2 = (float)Math.cos(dVal) * fVal;
         float fVal3 = (float)Math.sin(dVal) * fVal;
         fValArr[num] = f + i * fVal2 + l * fVal3;
         fValArr2[num] = g + j * fVal2 + m * fVal3;
         fValArr3[num] = h + k * fVal2 + n * fVal3;
      }

      for (int num2 = 0; num2 < 8; num2++) {
         int num3 = (num2 + 1) % 8;
         vertexConsumer.vertex(matrix4f, f, g, h).color(q);
         vertexConsumer.vertex(matrix4f, fValArr[num2], fValArr2[num2], fValArr3[num2]).color(q);
         vertexConsumer.vertex(matrix4f, fValArr[num3], fValArr2[num3], fValArr3[num3]).color(q);
         vertexConsumer.vertex(matrix4f, fValArr[num3], fValArr2[num3], fValArr3[num3]).color(q);
      }
   }

   public static int computeInt(int i, float f) {
      return Math.round(255.0F * Math.max(0.0F, Math.min(1.0F, f))) << 24 | i & 16777215;
   }

   public static final class Part {
      public double value;
      public double valueAlt;
      public double valueNext;
      public double valueMain;
      public double valueSub;
      public double valueExtra;
      public double valueCore;
      public double valueAux;
      public double value_8;
      public float amount;
      public float amountAlt;
      public float amountNext;
      public float amountMain;
      public float amountSub;
      public int count;
      public int countAlt;
   }
}
