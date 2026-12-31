package kuro.module.combat.mace;

import kuro.core.cfg.CfgComponent17;
import kuro.module.combat.AutoMaceModule;
import kuro.render.gui.GuiComponent12;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.registry.tag.ItemTags;

public class MaceComponent4 {
   public static final MinecraftClient MC = MinecraftClient.getInstance();
   public static final long LONGVAL = 300L;
   public final AutoMaceModule ref;
   public final MaceComponent2 refAlt;
   public final MaceComponent3 refNext;
   public boolean flag = false;
   public int count = -1;
   public int countAlt = 0;
   public long longVal = 0L;

   public MaceComponent4(AutoMaceModule arg, MaceComponent2 arg2, MaceComponent3 arg3) {
      this.ref = arg;
      this.refAlt = arg2;
      this.refNext = arg3;
   }

   public void updateMain() {
      if (this.countAlt > 0) {
         this.countAlt--;
         if (this.countAlt == 0 && this.count != -1) {
            GuiComponent12.applyAlt(this.count);
            this.count = -1;
         }
      }

      if (this.flag) {
         this.flag = false;
         this.updateNext();
      }
   }

   public void apply(CfgComponent17 arg) {
      if (this.ref.getNext().getBoolean()) {
         if (MC.player != null && MC.world != null && MC.interactionManager != null) {
            if (!this.flag && this.countAlt <= 0) {
               if (this.ref.get_28().checkExtra() && !this.ref.checkMain() && this.refAlt.getInt() == 0) {
                  if (System.currentTimeMillis() >= this.longVal) {
                     boolean flag2 = MC.player.getMainHandStack().isIn(ItemTags.SPEARS) || MC.player.getOffHandStack().isIn(ItemTags.SPEARS);
                     if (flag2) {
                        this.count = GuiComponent12.getInt();
                        this.flag = true;
                     }
                  }
               }
            }
         }
      }
   }

   public void updateNext() {
      if (MC.player != null && MC.world != null && MC.interactionManager != null && this.count != -1) {
         int num = this.getInt();
         if (num != -1) {
            Entity entity2 = this.getEntity();
            if (entity2 != null) {
               GuiComponent12.applyAlt(num);
               this.ref.apply(entity2);
               this.longVal = System.currentTimeMillis() + 300L;
               this.countAlt = 1;
            }
         }
      } else {
         this.count = -1;
      }
   }

   public int getInt() {
      boolean flag2 = MC.player.fallDistance >= this.ref.get_25().getDoubleMain().floatValue();
      int num = flag2 ? this.refAlt.computeInt("density") : this.refAlt.computeInt("breach");
      int num2 = flag2 ? this.refAlt.computeInt("breach") : this.refAlt.computeInt("density");
      return num != -1 ? num : (num2 != -1 ? num2 : this.refAlt.getIntNext());
   }

   public Entity getEntity() {
      Entity entity2 = MC.targetedEntity;
      return this.refNext.matchesAlt(entity2, this.ref.getSub().getDoubleMain()) ? entity2 : this.refNext.getEntity();
   }

   public void update() {
      this.flag = false;
      this.count = -1;
      this.countAlt = 0;
      this.longVal = 0L;
   }

   public void updateAlt() {
      if (this.countAlt > 0 && this.count != -1 && MC.player != null) {
         GuiComponent12.applyAlt(this.count);
      }

      this.update();
   }
}
