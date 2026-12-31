package kuro.module.misc;

import kuro.core.cfg.CfgComponent2;
import kuro.core.cfg.CfgComponent9;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import net.minecraft.block.BlockState;
import net.minecraft.entity.EntityType;
import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;
import net.minecraft.network.packet.s2c.play.SignEditorOpenS2CPacket;
import net.minecraft.registry.Registries;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.util.Identifier;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public final class AntiTrapModule extends RegistryComponent4 {
   public final WorldComponent10 ref = new WorldComponent10("Range", "Distance within which spawns are dropped", 8.0, 1.0, 32.0, 1.0);
   public final WorldComponent8 refAlt = new WorldComponent8("Armour Stands", "", true);
   public final WorldComponent8 refNext = new WorldComponent8("Carts and Boats", "", true);
   public final WorldComponent8 refMain = new WorldComponent8("End Crystals", "", true);
   public final WorldComponent8 refSub = new WorldComponent8("Item Frames", "", true);
   public final WorldComponent8 refExtra = new WorldComponent8("Block Sign Editor", "", true);
   public final WorldComponent8 refCore = new WorldComponent8(
      "No Interact", "Your crosshair passes through signs, frames, armour stands, paintings and chest carts", true
   );
   public final WorldComponent8 refAux = new WorldComponent8("Signs", "Includes hanging signs", true);

   public AntiTrapModule() {
      super("Anti Trap", "Hides trap entities and blocks the bait sign editor", RegistryMode.REFExtra);
      this.apply(this.ref, this.refAlt, this.refNext, this.refMain, this.refSub, this.refExtra, this.refCore, this.refAux);
      this.refAux.compute(this.refCore::getBoolean);
   }

   @KuroEvent6
   public void apply(CfgComponent2 arg) {
      if (this.check_36() && arg.checkAlt() && this.mc.player != null) {
         if (this.refExtra.getBoolean() && arg.getPacket() instanceof SignEditorOpenS2CPacket) {
            arg.check();
         } else if (arg.getPacket() instanceof EntitySpawnS2CPacket entitySpawnS2CPacket) {
            if (this.matchesAlt(entitySpawnS2CPacket.getEntityType())) {
               double dVal = entitySpawnS2CPacket.getX() - this.mc.player.getX();
               double dVal2 = entitySpawnS2CPacket.getY() - this.mc.player.getY();
               double dVal3 = entitySpawnS2CPacket.getZ() - this.mc.player.getZ();
               double dVal4 = this.ref.getDoubleMain();
               if (dVal * dVal + dVal2 * dVal2 + dVal3 * dVal3 <= dVal4 * dVal4) {
                  arg.check();
               }
            }
         }
      }
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (arg.checkNext() && this.check_36() && this.refCore.getBoolean() && this.mc.player != null && this.mc.world != null) {
         HitResult hitResult = this.mc.crosshairTarget;
         boolean flag = hitResult instanceof EntityHitResult entityHitResult && this.matches(entityHitResult.getEntity().getType())
            || hitResult instanceof BlockHitResult blockHitResult && hitResult.getType() == Type.BLOCK && this.matches(this.mc.world.getBlockState(blockHitResult.getBlockPos()));
         if (flag) {
            this.mc.crosshairTarget = this.getHitResult();
            this.mc.targetedEntity = null;
         }
      }
   }

   public HitResult getHitResult() {
      Vec3d vec = this.mc.player.getEyePos();
      Vec3d vec2 = vec.add(this.mc.player.getRotationVec(1.0F).multiply(this.mc.player.getBlockInteractionRange()));
      Vec3d vec3 = vec;

      for (int num = 0; num < 6; num++) {
         BlockHitResult blockHitResult = this.mc.world.raycast(new RaycastContext(vec3, vec2, ShapeType.OUTLINE, FluidHandling.NONE, this.mc.player));
         if (blockHitResult.getType() != Type.BLOCK || !this.matches(this.mc.world.getBlockState(blockHitResult.getBlockPos()))) {
            return blockHitResult.getType() == Type.BLOCK ? blockHitResult : BlockHitResult.createMissed(vec2, blockHitResult.getSide(), BlockPos.ofFloored(vec2));
         }

         vec3 = blockHitResult.getPos().add(vec2.subtract(vec).normalize().multiply(0.05));
      }

      return BlockHitResult.createMissed(vec2, Direction.UP, BlockPos.ofFloored(vec2));
   }

   public boolean matches(BlockState blockState) {
      return this.refAux.getBoolean() && (blockState.isIn(BlockTags.SIGNS) || blockState.isIn(BlockTags.ALL_HANGING_SIGNS));
   }

   public boolean matches(EntityType<?> entityType) {
      Identifier id = Registries.ENTITY_TYPE.getId(entityType);
      if (id != null) {
         switch (id.getPath()) {
            case "armor_stand":
            case "item_frame":
            case "glow_item_frame":
            case "painting":
            case "chest_minecart":
               return true;
         }
      }

      return false;
   }

   public boolean matchesAlt(EntityType<?> entityType) {
      Identifier id = Registries.ENTITY_TYPE.getId(entityType);
      String str = id == null ? "" : id.getPath();

      return switch (str) {
         case "armor_stand" -> this.refAlt.getBoolean();
         case "end_crystal" -> this.refMain.getBoolean();
         case "item_frame", "glow_item_frame" -> this.refSub.getBoolean();
         case "minecart", "chest_minecart", "tnt_minecart", "hopper_minecart", "furnace_minecart", "oak_boat", "oak_chest_boat" -> this.refNext.getBoolean();
         default -> false;
      };
   }
}
