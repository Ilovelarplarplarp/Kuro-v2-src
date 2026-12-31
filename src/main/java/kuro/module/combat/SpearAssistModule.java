package kuro.module.combat;

import kuro.core.cfg.CfgComponent12;
import kuro.core.ref.RefComponent;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.input.InputComponent2;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gui.GuiComponent18;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public final class SpearAssistModule extends RegistryComponent4 {
   public final WorldComponent10 ref = new WorldComponent10("Range", "Target distance", 8.0, 2.0, 16.0, 0.5);
   public final WorldComponent10 refAlt = new WorldComponent10("FOV", "Only targets within this many degrees", 90.0, 10.0, 360.0, 5.0);
   public final WorldComponent10 refNext = new WorldComponent10("Horizontal Speed", "Degrees per second", 220.0, 20.0, 1000.0, 10.0);
   public final WorldComponent10 refMain = new WorldComponent10("Vertical Speed", "Degrees per second", 140.0, 20.0, 1000.0, 10.0);
   public final WorldComponent8 refSub = new WorldComponent8("Through Walls", "Aim at targets you can't see", false);
   public final WorldComponent8 refExtra = new WorldComponent8("Mobs", "Also aim at mobs", false);
   public long longVal;

   public SpearAssistModule() {
      super("Spear Assist", "Aims at the nearest target while you charge a spear", RegistryMode.REF);
      this.apply(this.ref, this.refAlt, this.refNext, this.refMain, this.refSub, this.refExtra);
   }

   @KuroEvent6
   public void apply(CfgComponent12 arg) {
      if (arg.checkAlt() && this.check_36() && this.mc.player != null && this.mc.world != null) {
         long longVal2 = System.nanoTime();
         float fVal = Math.clamp((float)(longVal2 - this.longVal) / 1.0E9F, 0.001F, 0.05F);
         this.longVal = longVal2;
         if (!GuiComponent18.matches(this.mc) && this.mc.player.isUsingItem() && this.mc.player.getActiveItem().isIn(ItemTags.SPEARS)) {
            LivingEntity living = this.getLivingEntity();
            if (living != null) {
               float[] fValArr = InputComponent2.compute(this.mc.player.getEyePos(), this.computeVec3d(living.getBoundingBox()));
               float fVal2 = this.refNext.getDoubleMain().floatValue() * fVal;
               float fVal3 = this.refMain.getDoubleMain().floatValue() * fVal;
               float fVal4 = Math.clamp(MathHelper.wrapDegrees(fValArr[0] - this.mc.player.getYaw()), -fVal2, fVal2);
               float fVal5 = Math.clamp(fValArr[1] - this.mc.player.getPitch(), -fVal3, fVal3);
               this.mc.player.setYaw(this.mc.player.getYaw() + fVal4);
               this.mc.player.setPitch(Math.clamp(this.mc.player.getPitch() + fVal5, -90.0F, 90.0F));
            }
         }
      }
   }

   public LivingEntity getLivingEntity() {
      double dVal = this.ref.getDoubleMain();
      LivingEntity living = null;
      double dVal2 = Double.MAX_VALUE;

      for (LivingEntity living2 : this.mc.world.getNonSpectatingEntities(LivingEntity.class, this.mc.player.getBoundingBox().expand(dVal))) {
         if (living2 != this.mc.player
            && living2.isAlive()
            && !living2.isSpectator()
            && (living2 instanceof PlayerEntity || this.refExtra.getBoolean())
            && !(living2 instanceof PlayerEntity player2 && RefComponent.REF.matches(player2.getNameForScoreboard()))
            && !(this.mc.player.distanceTo(living2) > dVal)
            && (this.refSub.getBoolean() || this.mc.player.canSee(living2))) {
            float[] fValArr = InputComponent2.compute(this.mc.player.getEyePos(), living2.getBoundingBox().getCenter());
            double dVal3 = Math.hypot(MathHelper.wrapDegrees(fValArr[0] - this.mc.player.getYaw()), fValArr[1] - this.mc.player.getPitch());
            if (!(dVal3 > this.refAlt.getDoubleMain() / 2.0) && !(dVal3 >= dVal2)) {
               dVal2 = dVal3;
               living = living2;
            }
         }
      }

      return living;
   }

   public Vec3d computeVec3d(Box box) {
      Vec3d vec = this.mc.player.getEyePos();
      return new Vec3d(Math.clamp(vec.x, box.minX, box.maxX), Math.clamp(vec.y, box.minY, box.maxY), Math.clamp(vec.z, box.minZ, box.maxZ));
   }
}
