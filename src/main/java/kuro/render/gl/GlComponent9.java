package kuro.render.gl;

import net.minecraft.entity.EntityType;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;

public final class GlComponent9 {
   public static EntityType<?> getEntityTypeNext() {
      return computeEntityType("minecraft:ender_pearl");
   }

   public static EntityType<?> getEntityType() {
      return computeEntityType("minecraft:end_crystal");
   }

   public static EntityType<?> getEntityTypeMain() {
      return computeEntityType("minecraft:arrow");
   }

   public static EntityType<?> getEntityTypeAlt() {
      return computeEntityType("minecraft:spectral_arrow");
   }

   public static EntityType<?> computeEntityType(String string) {
      try {
         Identifier id = Identifier.tryParse(string);
         return id == null ? null : (EntityType)Registries.ENTITY_TYPE.get(id);
      } catch (Throwable err) {
         return null;
      }
   }
}
