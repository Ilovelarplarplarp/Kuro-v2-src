package kuro.core.track;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kuro.core.cfg.CfgComponent21;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent12;
import kuro.core.world.WorldComponent8;
import kuro.cosmetics.knife.KnifeComponent;
import kuro.cosmetics.knife.KnifeComponent2;
import kuro.cosmetics.knife.KnifeComponent4;
import kuro.cosmetics.knife.KnifeComponent6;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Arm;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.LightType;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public class CharacterModule extends RegistryComponent4 {
   public static CharacterModule ref;
   public static final float AMOUNT = 0.055882353F;
   public final WorldComponent12 refAlt = new WorldComponent12("Character", "Which model to wear", "Tung Tung Sahur", List.of("Tung Tung Sahur"));
   public final WorldComponent8 refNext = new WorldComponent8("Self", "Wear it yourself (third person)", true);
   public final WorldComponent8 refMain = new WorldComponent8("Others", "Put it on other players too, hides their name tags", false);
   public final WorldComponent10 refSub = new WorldComponent10("Size", "Model size", 1.0, 0.5, 2.0, 0.05);
   public final WorldComponent8 refExtra = new WorldComponent8("Bat", "Carry the bat", true);
   public final WorldComponent8 refCore = new WorldComponent8("Idle 67", "Do the 67 when standing still", true);
   public final WorldComponent8 refAux = new WorldComponent8("Outline", "Cartoon outline", true);
   public final KnifeComponent2 ref_8 = new KnifeComponent2();
   public final Map<Integer, Float> map = new HashMap<>();
   public long longVal;

   public CharacterModule() {
      super("3D Character", "Replaces player models with a 3D Tung Tung Tung Sahur", RegistryMode.REF_10);
      this.apply(this.refAlt, this.refNext, this.refMain, this.refSub, this.refExtra, this.refCore, this.refAux);
      ref = this;
   }

   public static boolean matches(Entity entity) {
      CharacterModule characterModule = ref;
      return characterModule != null && characterModule.check_36() && characterModule.matchesAlt(entity);
   }

   public boolean matchesAlt(Entity entity) {
      if (!(entity instanceof PlayerEntity player2 && !player2.isInvisible())) {
         return false;
      } else {
         return player2 == this.mc.player ? this.refNext.getBoolean() : this.refMain.getBoolean() && !player2.isSpectator();
      }
   }

   @Override
   public void updateAlt() {
      this.map.clear();
   }

   @KuroEvent6
   public void apply(CfgComponent21 arg) {
      this.map.clear();
   }

   public void apply(VertexConsumer vertexConsumer, Matrix4f matrix4f, Vec3d vec3d, float f) {
      if (this.mc.world != null) {
         long longVal2 = System.nanoTime();
         float fVal = this.longVal == 0L ? 0.0F : Math.min(0.1F, (float)(longVal2 - this.longVal) / 1.0E9F);
         this.longVal = longVal2;

         for (PlayerEntity player2 : this.mc.world.getPlayers()) {
            if (this.matchesAlt(player2) && (player2 != this.mc.player || !this.mc.options.getPerspective().isFirstPerson())) {
               double dVal = MathHelper.lerp(f, player2.lastX, player2.getX());
               double dVal2 = MathHelper.lerp(f, player2.lastY, player2.getY());
               double dVal3 = MathHelper.lerp(f, player2.lastZ, player2.getZ());
               double dVal4 = dVal - vec3d.x;
               double dVal5 = dVal2 - vec3d.y;
               double dVal6 = dVal3 - vec3d.z;
               if (!(dVal4 * dVal4 + dVal5 * dVal5 + dVal6 * dVal6 > 9216.0)) {
                  float fVal2 = this.refSub.getFloat();
                  double dVal7 = Math.sqrt(dVal4 * dVal4 + dVal6 * dVal6);
                  double dVal8 = dVal5 + 0.95 * fVal2;
                  if (!(dVal7 < 0.34 * fVal2) || !(dVal5 < 0.0) || !(dVal5 + 1.9 * fVal2 > 0.0)) {
                     boolean flag = this.refAux.getBoolean() && Math.sqrt(dVal7 * dVal7 + dVal8 * dVal8) > 1.6;
                     float fVal3 = MathHelper.lerpAngleDegrees(f, player2.lastBodyYaw, player2.bodyYaw);
                     float fVal4 = MathHelper.lerpAngleDegrees(f, player2.lastHeadYaw, player2.headYaw);
                     KnifeComponent6.Part part = this.compute(player2, f, fVal, fVal3, fVal4);
                     float fVal5 = 0.055882353F * this.refSub.getFloat();
                     Matrix4f mat = new Matrix4f().translate((float)dVal4, (float)dVal5, (float)dVal6).rotateY((float)Math.toRadians(-fVal3)).scale(fVal5);
                     Matrix4f mat2 = new Matrix4f(mat).invert();
                     float[] fValArr = compute(mat2.transformPosition(new Vector3f()));
                     this.ref_8.update();
                     this.ref_8.Hy = flag ? 0.3F : 0.0F;
                     this.ref_8.Hz = (float)Math.max(1.0, Math.sqrt(dVal4 * dVal4 + dVal5 * dVal5 + dVal6 * dVal6) / 24.0);
                     KnifeComponent6.compute(this.ref_8, part);
                     int num = OverlayTexture.getUv(0.0F, player2.hurtTime > 0 || player2.deathTime > 0);
                     KnifeComponent4.apply(
                        vertexConsumer, new Matrix4f(matrix4f).mul(mat), this.ref_8, fValArr, this.computeInt(player2, dVal, dVal2, dVal3), num, flag
                     );
                  }
               }
            }
         }
      }
   }

   public KnifeComponent6.Part compute(PlayerEntity playerEntity, float f, float g, float h, float i) {
      KnifeComponent6.Part part = new KnifeComponent6.Part();
      float fVal = playerEntity.limbAnimator.getAnimationProgress(f);
      float fVal2 = Math.min(1.0F, playerEntity.limbAnimator.getAmplitude(f));
      float fVal3 = (float)Math.cos(fVal * 0.6662F) * 1.1F * fVal2;
      part.Il = fVal3;
      part.Im = -fVal3;
      part.Ij = -fVal3 * 0.8F;
      part.Ik = fVal3 * 0.8F;
      float fVal4 = this.refCore.getBoolean() && fVal2 < 0.08F && !playerEntity.isInSneakingPose() ? 1.0F : 0.0F;
      float fVal5 = this.map.getOrDefault(playerEntity.getId(), 0.0F);
      fVal5 += (fVal4 - fVal5) * Math.min(1.0F, g * 5.0F);
      this.map.put(playerEntity.getId(), fVal5);
      float fVal6 = KnifeComponent6.Part.computeFloat((playerEntity.age + f) / 20.0F);
      part.Ig = fVal5;
      part.Ih = fVal6;
      part.Ii = -fVal6;
      part.amount = 0.35F * Math.abs(fVal6) * fVal5;
      part.In = playerEntity.getHandSwingProgress(f);
      part.Io = this.refExtra.getBoolean() ? (playerEntity.getMainArm() == Arm.RIGHT ? -1 : 1) : 0;
      part.Ip = playerEntity.isInSneakingPose() ? 1.0F : 0.0F;
      float fVal7 = Math.clamp(MathHelper.wrapDegrees(i - h), -75.0F, 75.0F);
      part.Iq = (float)Math.toRadians(-fVal7);
      return part;
   }

   public int computeInt(PlayerEntity playerEntity, double d, double e, double f) {
      BlockPos blockPos = BlockPos.ofFloored(d, e + playerEntity.getStandingEyeHeight(), f);
      int num = playerEntity.isOnFire() ? 15 : this.mc.world.getLightLevel(LightType.BLOCK, blockPos);
      return KnifeComponent.computeInt(num, this.mc.world.getLightLevel(LightType.SKY, blockPos));
   }

   public static float[] compute(Vector3f vector3f) {
      return new float[]{vector3f.x, vector3f.y, vector3f.z};
   }
}
