package kuro.core.cfg;

import kuro.event.Event;
import net.minecraft.entity.LivingEntity;

public class CfgComponent15 extends Event {
   public final LivingEntity livingEntity;

   public CfgComponent15(LivingEntity livingEntity) {
      super(true);
      this.livingEntity = livingEntity;
   }

   public LivingEntity getLivingEntity() {
      return this.livingEntity;
   }
}
