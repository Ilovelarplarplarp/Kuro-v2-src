package kuro.module.movement;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.attribute.EntityAttribute;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.registry.entry.RegistryEntry;

public final class MovementComponent2 {
   public final RegistryEntry<EntityAttribute> registryEntry;
   public ClientPlayerEntity clientPlayerEntity;
   public double value;

   public MovementComponent2(RegistryEntry<EntityAttribute> registryEntry) {
      this.registryEntry = registryEntry;
   }

   public void apply(ClientPlayerEntity clientPlayerEntity, double d) {
      EntityAttributeInstance entityAttributeInstance = clientPlayerEntity.getAttributeInstance(this.registryEntry);
      if (entityAttributeInstance != null) {
         if (this.clientPlayerEntity != clientPlayerEntity) {
            this.clientPlayerEntity = clientPlayerEntity;
            this.value = entityAttributeInstance.getBaseValue();
         }

         if (entityAttributeInstance.getBaseValue() != d) {
            entityAttributeInstance.setBaseValue(d);
         }
      }
   }

   public void update() {
      if (this.clientPlayerEntity != null) {
         EntityAttributeInstance entityAttributeInstance = this.clientPlayerEntity.getAttributeInstance(this.registryEntry);
         if (entityAttributeInstance != null) {
            entityAttributeInstance.setBaseValue(this.value);
         }

         this.clientPlayerEntity = null;
      }
   }
}
