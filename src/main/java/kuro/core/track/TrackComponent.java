package kuro.core.track;

import java.util.ArrayList;
import java.util.List;
import kuro.core.cfg.CfgComponent2;
import kuro.core.cfg.CfgComponent21;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent12;
import kuro.core.world.WorldComponent6;
import kuro.core.world.WorldComponent8;
import kuro.cosmetics.knife.KnifeComponent2;
import kuro.cosmetics.knife.KnifeComponent4;
import kuro.cosmetics.knife.KnifeComponent6;
import kuro.event.KuroEvent6;
import kuro.module.client.ClickGUIModule;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public class TrackComponent extends RegistryComponent4 {
   public static final byte BYTEVAL = 35;
   public final WorldComponent12 ref = new WorldComponent12("Style", "What rises out of them", "Ghost", List.of("Ghost", "Sahur"));
   public final WorldComponent8 refAlt = new WorldComponent8("Theme Color", "Follow the ClickGUI accent", false);
   public final WorldComponent6 refNext = new WorldComponent6("Color", "Spirit colour", -6494209);
   public final WorldComponent10 refMain = new WorldComponent10("Duration", "Seconds until it's gone", 1.8, 0.8, 4.0, 0.1);
   public final WorldComponent10 refSub = new WorldComponent10("Rise", "How high it floats, in blocks", 2.5, 1.0, 5.0, 0.1);
   public final WorldComponent8 refExtra = new WorldComponent8("Self", "Show it for your own pops too", true);
   public final List<TrackComponent.Entry> list = new ArrayList<>();
   public final KnifeComponent2 refCore = new KnifeComponent2();

   public TrackComponent() {
      super("Totem Spirit", "A glowing spirit rises when a player pops a totem", RegistryMode.REF_10);
      this.apply(this.ref, this.refAlt, this.refNext, this.refMain, this.refSub, this.refExtra);
      this.refNext.compute(() -> !this.refAlt.getBoolean());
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
      if (arg.checkAlt() && arg.getPacket() instanceof EntityStatusS2CPacket entityStatusS2CPacket && entityStatusS2CPacket.getStatus() == 35) {
         this.mc
            .execute(
               () -> {
                  if ((this.mc.world == null ? null : entityStatusS2CPacket.getEntity(this.mc.world)) instanceof PlayerEntity player2
                     && (player2 != this.mc.player || this.refExtra.getBoolean())) {
                     this.apply(player2);
                  }
               }
            );
      }
   }

   public void apply(PlayerEntity playerEntity) {
      this.list
         .add(
            new TrackComponent.Entry(
               playerEntity.getX(), playerEntity.getY(), playerEntity.getZ(), playerEntity.bodyYaw, playerEntity.getEntityWorld().getTime()
            )
         );
      if (this.list.size() > 24) {
         this.list.remove(0);
      }
   }

   public int getIntAlt() {
      if (this.refAlt.getBoolean()) {
         ClickGUIModule clickGUIModule = RegistryComponent.REF.compute(ClickGUIModule.class);
         if (clickGUIModule != null) {
            return clickGUIModule.getIntAlt() | 0xFF000000;
         }
      }

      return this.refNext.getInteger() | 0xFF000000;
   }

   public void apply(VertexConsumer vertexConsumer, Matrix4f matrix4f, Vec3d vec3d, float f) {
      if (this.mc.world != null) {
         float fVal = (float)this.mc.world.getTime() + f;
         float fVal2 = this.refMain.getFloat();
         this.list.removeIf(arg -> (fVal - (float)arg.longVal) / 20.0F > fVal2);
         int num = this.getIntAlt();

         for (TrackComponent.Entry mapEntry : this.list) {
            float fVal3 = Math.max(0.0F, (fVal - (float)mapEntry.longVal) / 20.0F);
            float fVal4 = fVal3 / fVal2;
            float fVal5 = Math.min(1.0F, fVal4 / 0.12F) * (1.0F - computeFloat(0.5F, 1.0F, fVal4));
            float fVal6 = this.refSub.getFloat() * (1.0F - (float)Math.pow(1.0F - fVal4, 2.2));
            float fVal7 = mapEntry.amount + 160.0F * fVal4;
            this.refCore.update();
            this.refCore.Hy = 0.0F;
            float fVal8;
            float fVal9;
            if (this.ref.matches("Sahur")) {
               KnifeComponent6.compute(this.refCore, KnifeComponent6.Part.compute(fVal3, -1));
               fVal8 = 0.055882353F;
               fVal9 = 17.0F;
            } else {
               apply(this.refCore, num, fVal3);
               fVal8 = 0.0625F;
               fVal9 = 18.0F;
            }

            float fVal10 = 1.0F + 0.25F * fVal4;

            for (int num2 = 0; num2 < 2; num2++) {
               float fVal11 = num2 == 0 ? 1.0F : 1.14F;
               float fVal12 = fVal5 * (num2 == 0 ? 0.62F : 0.2F);
               Matrix4f mat = new Matrix4f()
                  .translate((float)(mapEntry.value - vec3d.x), (float)(mapEntry.valueAlt + fVal6 - vec3d.y), (float)(mapEntry.valueNext - vec3d.z))
                  .rotateY((float)Math.toRadians(-fVal7))
                  .scale(fVal8 * fVal10)
                  .translate(0.0F, fVal9, 0.0F)
                  .scale(fVal11)
                  .translate(0.0F, -fVal9, 0.0F);
               Matrix4f mat2 = new Matrix4f(mat).invert();
               Vector3f vector3f = mat2.transformPosition(new Vector3f());
               float[] fValArr = new float[]{vector3f.x, vector3f.y, vector3f.z};
               float[] fValArr2 = new float[]{0.0F, 1.0F, 0.0F};
               float fVal13 = this.ref.matches("Sahur") ? (num2 == 0 ? 0.55F : 1.0F) : 0.0F;
               KnifeComponent4.apply(vertexConsumer, new Matrix4f(matrix4f).mul(mat), this.refCore, fValArr, fValArr2, 1.35F, num, fVal13, fVal12, false);
            }
         }
      }
   }

   public static void apply(KnifeComponent2 arg, int i, float f) {
      int num = -16049613;
      arg.compute(KnifeComponent2.compute(0.0F, 28.0F, 0.0F), 4.0F, 4.0F, 4.0F, i);
      arg.compute(KnifeComponent2.compute(0.0F, 18.5F, 0.0F), 4.0F, 5.5F, 2.2F, i);

      for (byte byteVal = -1; byteVal <= 1; byteVal += 2) {
         float fVal = (float)Math.sin(f * 6.0F + byteVal) * 0.15F;
         float[] fValArr = KnifeComponent2.computeAlt(byteVal * (0.45F + fVal), 1.0F, 0.1F);
         float[] fValArr2 = KnifeComponent2.compute(byteVal * 5.5F, 22.5F, 0.0F);
         float[] fValArr3 = KnifeComponent2.compute(KnifeComponent2.compute(fValArr, KnifeComponent2.compute(0.0F, 0.0F, 1.0F)));
         arg.compute(KnifeComponent2.computeAlt(fValArr2, fValArr, 5.0F), fValArr3, fValArr, KnifeComponent2.compute(0.0F, 0.0F, 1.0F), 1.8F, 5.5F, 1.8F, i);
      }

      float fVal2 = (float)Math.sin(f * 7.0F) * 1.6F;
      arg.compute(KnifeComponent2.compute(0.0F, 13.5F, 0.0F), KnifeComponent2.compute(fVal2, 1.5F, -1.2F), 3.8F, 0.5F, 10, i, i, 0);
      arg.compute(KnifeComponent2.compute(-1.6F, 29.0F, 4.06F), 0.9F, 1.25F, 0.08F, num);
      arg.compute(KnifeComponent2.compute(1.6F, 29.0F, 4.06F), 0.9F, 1.25F, 0.08F, num);
      arg.compute(KnifeComponent2.compute(0.0F, 26.0F, 4.06F), 0.8F, 0.9F, 0.08F, num);
      short shortVal = -7558;
      byte byteVal2 = 14;

      for (int num2 = 0; num2 < byteVal2; num2++) {
         double dVal = (Math.PI * 2) * num2 / byteVal2;
         double dVal2 = (Math.PI * 2) * (num2 + 1) / byteVal2;
         arg.compute(
            KnifeComponent2.compute(4.3F * (float)Math.cos(dVal), 34.5F, 4.3F * (float)Math.sin(dVal)),
            KnifeComponent2.compute(4.3F * (float)Math.cos(dVal2), 34.5F, 4.3F * (float)Math.sin(dVal2)),
            0.45F,
            0.45F,
            5,
            shortVal,
            shortVal,
            0
         );
      }
   }

   public static float computeFloat(float f, float g, float h) {
      float fVal = Math.max(0.0F, Math.min(1.0F, (h - f) / (g - f)));
      return fVal * fVal * (3.0F - 2.0F * fVal);
   }

   public record Entry(double value, double valueAlt, double valueNext, float amount, long longVal) {

      public double valueNextAlt() {
         return this.value;
      }

      public double getDoubleAlt() {
         return this.valueAlt;
      }

      public double getDouble() {
         return this.valueNext;
      }

      public float amountAlt() {
         return this.amount;
      }

      public long longValAlt() {
         return this.longVal;
      }
   }
}
