package kuro.module.world;

import java.util.ArrayList;
import java.util.List;
import kuro.core.cfg.CfgComponent21;
import kuro.core.ref.RefComponent;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.clip.ClipComponent2;
import kuro.render.gui.GuiComponent30;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.item.BowItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class WorldComponent11 extends RegistryComponent4 {
   public final kuro.core.world.WorldComponent8 ref = new kuro.core.world.WorldComponent8("In Flight", "Predict thrown ender pearls", true);
   public final kuro.core.world.WorldComponent8 refAlt = new kuro.core.world.WorldComponent8("Own Pearls", "Predict pearls you throw", true);
   public final kuro.core.world.WorldComponent8 refNext = new kuro.core.world.WorldComponent8("Other Pearls", "Predict pearls thrown by other players", true);
   public final kuro.core.world.WorldComponent8 refMain = new kuro.core.world.WorldComponent8("Ignore Friends", "Skip pearls thrown by friends", true);
   public final kuro.core.world.WorldComponent8 refSub = new kuro.core.world.WorldComponent8("Held Preview", "Show the arc while holding a pearl", true);
   public final kuro.core.world.WorldComponent8 refExtra = new kuro.core.world.WorldComponent8("Trajectory", "Draw the flight path", true);
   public final kuro.core.world.WorldComponent8 refCore = new kuro.core.world.WorldComponent8("Theme Color", "Follow the ClickGUI accent", true);
   public final kuro.core.world.WorldComponent6 refAux = new kuro.core.world.WorldComponent6("Color", "Trajectory colour", -11563777);
   public final kuro.core.world.WorldComponent10 ref_8 = new kuro.core.world.WorldComponent10("Line Width", "Arc thickness", 1.0, 0.5, 3.5, 0.25);
   public final kuro.core.world.WorldComponent8 ref_9 = new kuro.core.world.WorldComponent8("Landing Marker", "Outline the block face it lands on", true);
   public final kuro.core.world.WorldComponent8 ref_10 = new kuro.core.world.WorldComponent8("Labels", "Distance to the landing spot", true);
   public final kuro.core.world.WorldComponent10 ref_11 = new kuro.core.world.WorldComponent10(
      "Range", "How far away to predict thrown pearls", 128.0, 8.0, 512.0, 8.0
   );
   public final kuro.core.world.WorldComponent8 ref_12 = new kuro.core.world.WorldComponent8(
      "All Projectiles", "Also arrows, tridents, potions, snowballs, eggs, wind charges and crossbow shots", true
   );
   public List<WorldComponent11.Entry> list = List.of();
   public static final float[] AMOUNTARRAY = new float[]{0.03F, 0.99F, 0.8F};

   public WorldComponent11() {
      super("PearlPredict", "Predicts where pearls and other projectiles will land", RegistryMode.REFMain);
      this.apply(
         this.ref_12,
         this.ref,
         this.refAlt,
         this.refNext,
         this.refMain,
         this.ref_11,
         this.refSub,
         this.refExtra,
         this.refCore,
         this.refAux,
         this.ref_8,
         this.ref_9,
         this.ref_10
      );
      this.refAlt.compute(this.ref::getBoolean);
      this.refNext.compute(this.ref::getBoolean);
      this.refMain.compute(() -> this.ref.getBoolean() && this.refNext.getBoolean());
      this.ref_11.compute(this.ref::getBoolean);
      this.refAux.compute(() -> !this.refCore.getBoolean());
   }

   public List<WorldComponent11.Entry> getList() {
      return this.list;
   }

   @Override
   public void updateAlt() {
      this.list = List.of();
   }

   @KuroEvent6
   public void apply(CfgComponent21 arg) {
      this.list = List.of();
   }

   public void apply(float f) {
      if (this.mc.world != null && this.mc.player != null) {
         ArrayList list2 = new ArrayList();
         if (this.ref.getBoolean() && (this.refAlt.getBoolean() || this.refNext.getBoolean())) {
            double dVal = this.ref_11.getDoubleMain() * this.ref_11.getDoubleMain();

            for (Entity entity2 : this.mc.world.getEntities()) {
               if (entity2 instanceof ProjectileEntity projectileEntity2) {
                  float[] fValArr = this.compute(projectileEntity2);
                  if (fValArr != null && !(this.mc.player.squaredDistanceTo(projectileEntity2) > dVal)) {
                     Entity entity3 = projectileEntity2.getOwner();
                     if (entity3 == this.mc.player ? this.refAlt.getBoolean() : this.refNext.getBoolean()) {
                        String str = entity3 instanceof PlayerEntity player2 ? player2.getName().getString() : null;
                        if (entity3 == this.mc.player || str == null || !this.refMain.getBoolean() || !RefComponent.REF.matches(str)) {
                           list2.add(this.compute(GuiComponent30.computeVec3d(projectileEntity2, f), projectileEntity2.getEntityPos(), projectileEntity2.getVelocity(), projectileEntity2, str, false, fValArr));
                        }
                     }
                  }
               }
            }
         }

         float[] fValArr2 = this.refSub.getBoolean() ? this.get() : null;
         if (fValArr2 != null) {
            Vec3d vec = this.mc.player.getCameraPosVec(f).subtract(0.0, 0.1, 0.0);
            float fVal = this.mc.player.getYaw(f) * (float) (Math.PI / 180.0);
            float fVal2 = (this.mc.player.getPitch(f) + fValArr2[4]) * (float) (Math.PI / 180.0);
            Vec3d vec2 = new Vec3d(-MathHelper.sin(fVal) * MathHelper.cos(fVal2), -MathHelper.sin(fVal2), MathHelper.cos(fVal) * MathHelper.cos(fVal2));
            Vec3d vec3 = this.mc.player.getVelocity();
            Vec3d vec4 = vec2.normalize().multiply(fValArr2[3]).add(vec3.x, this.mc.player.isOnGround() ? 0.0 : vec3.y, vec3.z);
            list2.add(this.compute(vec, vec, vec4, this.mc.player, null, true, fValArr2));
         }

         this.list = list2;
      } else {
         this.list = List.of();
      }
   }

   public float[] compute(ProjectileEntity projectileEntity) {
      Identifier id = Registries.ENTITY_TYPE.getId(projectileEntity.getType());
      String str = id == null ? "" : id.getPath();
      if (str.equals("ender_pearl")) {
         return AMOUNTARRAY;
      }

      if (this.ref_12.getBoolean() && !(projectileEntity.getVelocity().lengthSquared() < 1.0E-4)) {
         return switch (str) {
            case "arrow", "spectral_arrow" -> new float[]{0.05F, 0.99F, 0.6F};
            case "trident" -> new float[]{0.05F, 0.99F, 0.99F};
            case "snowball", "egg" -> new float[]{0.03F, 0.99F, 0.8F};
            case "splash_potion", "lingering_potion", "potion" -> new float[]{0.05F, 0.99F, 0.8F};
            case "experience_bottle" -> new float[]{0.07F, 0.99F, 0.8F};
            case "wind_charge", "breeze_wind_charge" -> new float[]{0.0F, 1.0F, 1.0F};
            default -> null;
         };
      } else {
         return null;
      }
   }

   public float[] get() {
      for (ItemStack stack : new ItemStack[]{this.mc.player.getMainHandStack(), this.mc.player.getOffHandStack()}) {
         if (stack.isOf(Items.ENDER_PEARL)) {
            return new float[]{0.03F, 0.99F, 0.8F, 1.5F, 0.0F};
         }

         if (this.ref_12.getBoolean()) {
            if (stack.isOf(Items.BOW) && this.mc.player.isUsingItem() && this.mc.player.getActiveItem() == stack) {
               float fVal = BowItem.getPullProgress(this.mc.player.getItemUseTime());
               if (fVal >= 0.1F) {
                  return new float[]{0.05F, 0.99F, 0.6F, fVal * 3.0F, 0.0F};
               }
            }

            if (stack.isOf(Items.CROSSBOW) && stack.get(DataComponentTypes.CHARGED_PROJECTILES) != null) {
               return new float[]{0.05F, 0.99F, 0.6F, 3.15F, 0.0F};
            }

            if (stack.isOf(Items.TRIDENT) && this.mc.player.isUsingItem() && this.mc.player.getActiveItem() == stack) {
               return new float[]{0.05F, 0.99F, 0.99F, 2.5F, 0.0F};
            }

            if (stack.isOf(Items.SNOWBALL) || stack.isOf(Items.EGG)) {
               return new float[]{0.03F, 0.99F, 0.8F, 1.5F, 0.0F};
            }

            if (stack.isOf(Items.SPLASH_POTION) || stack.isOf(Items.LINGERING_POTION)) {
               return new float[]{0.05F, 0.99F, 0.8F, 0.5F, -20.0F};
            }

            if (stack.isOf(Items.EXPERIENCE_BOTTLE)) {
               return new float[]{0.07F, 0.99F, 0.8F, 0.7F, -20.0F};
            }

            if (stack.isOf(Items.WIND_CHARGE)) {
               return new float[]{0.0F, 1.0F, 1.0F, 1.5F, 0.0F};
            }
         }
      }

      return null;
   }

   public WorldComponent11.Entry compute(Vec3d vec3d, Vec3d vec3d2, Vec3d vec3d3, Entity entity, String string, boolean bl, float[] fs) {
      ArrayList list2 = new ArrayList(64);
      list2.add(vec3d);
      ClipComponent2 clipComponent2 = new ClipComponent2(vec3d2, vec3d3, entity).compute(fs[0], fs[1], fs[2]);

      for (int num = 0; num < 160 && !clipComponent2.check(); num++) {
         clipComponent2.update();
         Vec3d vec = clipComponent2.getVec3d();
         list2.add(vec);
         if (vec.y < this.mc.world.getBottomY() - 32) {
            break;
         }
      }

      HitResult hitResult = clipComponent2.getHitResult();
      Box box2 = hitResult instanceof BlockHitResult blockHitResult ? computeBox(blockHitResult.getBlockPos(), blockHitResult.getSide()) : null;
      return new WorldComponent11.Entry(list2, hitResult == null ? null : hitResult.getPos(), box2, string, bl);
   }

   public static Box computeBox(BlockPos blockPos, Direction direction) {
      double dVal = blockPos.getX();
      double dVal2 = blockPos.getY();
      double dVal3 = blockPos.getZ();
      double dVal4 = 0.005;

      return switch (direction) {
         case UP -> new Box(dVal, dVal2 + 1.0 + dVal4, dVal3, dVal + 1.0, dVal2 + 1.0 + dVal4, dVal3 + 1.0);
         case DOWN -> new Box(dVal, dVal2 - dVal4, dVal3, dVal + 1.0, dVal2 - dVal4, dVal3 + 1.0);
         case NORTH -> new Box(dVal, dVal2, dVal3 - dVal4, dVal + 1.0, dVal2 + 1.0, dVal3 - dVal4);
         case SOUTH -> new Box(dVal, dVal2, dVal3 + 1.0 + dVal4, dVal + 1.0, dVal2 + 1.0, dVal3 + 1.0 + dVal4);
         case WEST -> new Box(dVal - dVal4, dVal2, dVal3, dVal - dVal4, dVal2 + 1.0, dVal3 + 1.0);
         case EAST -> new Box(dVal + 1.0 + dVal4, dVal2, dVal3, dVal + 1.0 + dVal4, dVal2 + 1.0, dVal3 + 1.0);
         default -> throw new MatchException(null, null);
      };
   }

   public record Entry(List<Vec3d> list, Vec3d vec3d, Box box, String text, boolean flag) {

      public List<Vec3d> listAlt() {
         return this.list;
      }

      public Vec3d vec3dAlt() {
         return this.vec3d;
      }

      public Box boxAlt() {
         return this.box;
      }

      public String textAlt() {
         return this.text;
      }

      public boolean flagAlt() {
         return this.flag;
      }
   }
}
