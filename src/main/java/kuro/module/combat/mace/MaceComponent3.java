package kuro.module.combat.mace;

import kuro.module.combat.AutoMaceModule;
import kuro.render.gui.GuiComponent28;
import kuro.render.gui.TargetfilterModule;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public class MaceComponent3 {
   public static final MinecraftClient MC = MinecraftClient.getInstance();
   public final AutoMaceModule ref;

   public MaceComponent3(AutoMaceModule arg) {
      this.ref = arg;
   }

   public float[] compute(float f, float g, float h, float i) {
      float fVal = ((Double)MC.options.getMouseSensitivity().getValue()).floatValue() * 0.6F + 0.2F;
      float fVal2 = fVal * fVal * fVal * 1.2F;
      float fVal3 = f + Math.round((h - f) / fVal2) * fVal2;
      float fVal4 = g + Math.round((i - g) / fVal2) * fVal2;
      fVal4 = Math.max(-90.0F, Math.min(90.0F, fVal4));
      return new float[]{fVal3, fVal4};
   }

   public float[] compute(PlayerEntity playerEntity, Entity entity) {
      Box box = entity.getBoundingBox();
      Vec3d vec = playerEntity.getEyePos();

      Vec3d vec2 = switch ((AutoMaceModule.Mode4)this.ref.get_39().getEnum()) {
         case REFAlt -> {
            double dVal = Math.max(box.minX, Math.min(vec.x, box.maxX));
            double dVal2 = Math.max(box.minY, Math.min(vec.y, box.maxY));
            double dVal3 = Math.max(box.minZ, Math.min(vec.z, box.maxZ));
            yield new Vec3d(dVal, dVal2, dVal3);
         }
         case REF -> new Vec3d(entity.getX(), entity.getY() + entity.getHeight() / 2.0, entity.getZ());
         default -> new Vec3d(entity.getX(), entity.getY() + entity.getHeight() / 2.0, entity.getZ());
      };
      if (!playerEntity.canSee(entity)) {
         vec2 = new Vec3d(entity.getX(), entity.getY() + entity.getHeight() * 0.75, entity.getZ());
      }

      double dVal4 = vec2.x - vec.x;
      double dVal5 = vec2.y - vec.y;
      double dVal6 = vec2.z - vec.z;
      double dVal7 = Math.sqrt(dVal4 * dVal4 + dVal6 * dVal6);
      float fVal = (float)(Math.atan2(dVal6, dVal4) * 180.0 / Math.PI) - 90.0F;
      float fVal2 = (float)(-(Math.atan2(dVal5, dVal7) * 180.0 / Math.PI));
      return new float[]{fVal, fVal2};
   }

   public boolean matches(Entity entity) {
      return this.matchesAlt(entity, this.ref.getSub().getDoubleMain());
   }

   public boolean matchesAlt(Entity entity) {
      return this.matches(entity, this.ref.getSub().getDoubleMain());
   }

   public boolean matches(Entity entity, double d) {
      if (entity instanceof LivingEntity living) {
         TargetfilterModule.Part part = TargetfilterModule.Part.get()
            .computeAlt(d)
            .compute(360.0)
            .computeNext(false)
            .computeAlt(true)
            .computeMain(true)
            .computeSub(true)
            .compute(GuiComponent28.Mode.aAk);
         return TargetfilterModule.matches(living, part);
      } else {
         return false;
      }
   }

   public boolean matchesAlt(Entity entity, double d) {
      if (entity instanceof LivingEntity living) {
         TargetfilterModule.Part part = TargetfilterModule.Part.get()
            .computeAlt(d)
            .compute(360.0)
            .computeNext(false)
            .computeAlt(true)
            .computeMain(true)
            .computeSub(true)
            .compute(GuiComponent28.Mode.aAj);
         return TargetfilterModule.matches(living, part);
      } else {
         return false;
      }
   }

   public Entity getEntity() {
      TargetfilterModule.Part part = TargetfilterModule.Part.get()
         .computeAlt(this.ref.get_29().getDoubleMain())
         .compute(this.ref.get_33().getDoubleMain())
         .computeNext(true)
         .computeAlt(true)
         .computeMain(true)
         .computeSub(true)
         .compute(GuiComponent28.Mode.aAk)
         .compute(false)
         .compute(TargetfilterModule.Mode.azR);
      return TargetfilterModule.computeLivingEntity(part);
   }
}
