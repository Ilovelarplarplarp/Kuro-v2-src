package kuro.module.combat;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kuro.core.cfg.CfgComponent15;
import kuro.core.cfg.CfgComponent9;
import kuro.core.io.IoComponent7;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent3;
import kuro.core.world.WorldComponent7;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.input.InputComponent15;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gui.GuiComponent13;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.Box;

public class ReachModule extends RegistryComponent4 implements IoComponent7.Contract {
   public final WorldComponent7 ref = new WorldComponent7("Range", 3.0, 4.0, 3.0, 3.1, 0.01);
   public final WorldComponent10 refAlt = new WorldComponent10("Chance", "The chance of reach taking effect when hitting an opponent", 50.0, 0.0, 100.0, 1.0);
   public final WorldComponent3<ReachModule.Mode> refNext = new WorldComponent3<>("Chance Mode", "Reach activation mode", ReachModule.Mode.REF);
   public final WorldComponent8 refMain = new WorldComponent8(
      "Misplace", "Pulls players towards you rather than giving you extra reach distance. Uses the minimum slider value", false
   );
   public final WorldComponent8 refSub = new WorldComponent8(
      "Disadvantage", "Moves misplaced players in the opposite direction. Useful for framing other players", false
   );
   public final WorldComponent8 refExtra = new WorldComponent8(
         "Vertical Check", "Prevents hitting players which are y0.2 above or below you for more legitimate use", true
      )
      .get();
   public final WorldComponent8 refCore = new WorldComponent8("Only While Sprinting", "Only give extra reach while sprinting", false);
   public final WorldComponent8 refAux = new WorldComponent8("Disable In Water", "Won't give any extra reach while standing in water", true).get();
   public static final MinecraftClient MC = MinecraftClient.getInstance();
   public int count = 0;
   public boolean flag = false;
   public Entity entity;
   public final Map<Integer, ReachModule.Part> map = new HashMap<>();

   public ReachModule() {
      super("Reach", "Lets you hit enemies from farther away", RegistryMode.REF);
      this.refSub.compute(() -> this.refMain.getBoolean());
      this.apply(this.ref, this.refAlt, this.refNext, this.refMain, this.refSub, this.refExtra, this.refCore, this.refAux);
      IoComponent7.apply(this);
   }

   @Override
   public void update() {
      this.map.clear();
      this.flag = false;
      this.entity = null;
   }

   @Override
   public void updateAlt() {
      this.apply(true);
      this.map.clear();
      this.flag = false;
      this.entity = null;
   }

   @KuroEvent6
   public void apply(CfgComponent15 arg) {
      if (MC.getNetworkHandler() == null || this.refNext.getEnum() == ReachModule.Mode.REF) {
         this.flag = false;
      }
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (arg.checkNext() && MC.player != null) {
         if (this.refNext.getEnum() == ReachModule.Mode.REF) {
            this.updateNext();
         }

         this.apply(true);
      }
   }

   @KuroEvent6
   public void applyAlt(CfgComponent9 arg) {
      if (!arg.checkNext() && this.refMain.getBoolean() && MC.player != null) {
         this.updateSub();
         this.updateMain();
      }
   }

   public boolean checkAlt() {
      if (MC.getNetworkHandler() == null) {
         return this.refNext.getEnum() == ReachModule.Mode.REF;
      } else {
         return this.refNext.getEnum() == ReachModule.Mode.REF ? this.flag : this.refAlt.getDoubleMain() > Math.random() * 100.0;
      }
   }

   public void updateNext() {
      Entity entity2 = null;
      EntityHitResult entityHitResult = GuiComponent13.computeEntityHitResult(new InputComponent15(MC.player.getYaw(), MC.player.getPitch()), this.ref.getDoubleMain());
      if (entityHitResult != null) {
         entity2 = entityHitResult.getEntity();
      }

      if (MC.getNetworkHandler() != null) {
         if (this.count > 0) {
            this.count--;
         }

         if (entity2 != null && (this.entity == null || entity2.equals(this.entity))) {
            if (this.check() && this.count == 0) {
               this.flag = this.refAlt.getDoubleMain() > Math.random() * 100.0;
               if (this.flag) {
                  this.count = 10;
               }
            }

            this.entity = entity2;
         } else {
            this.entity = null;
         }
      } else {
         this.count--;
         this.entity = entity2;
      }
   }

   public boolean check() {
      if (MC.getNetworkHandler() == null) {
         return this.check_36();
      } else if (this.check_36() && !this.refMain.getBoolean()) {
         ClientPlayerEntity player2 = MC.player;
         return !this.refAux.getBoolean() || !player2.isTouchingWater() && !player2.isInLava() ? !this.refCore.getBoolean() || player2.isSprinting() : false;
      } else {
         return false;
      }
   }

   public double getDoubleAlt() {
      return this.check() && this.checkAlt() ? this.ref.getDoubleSub() : 3.0;
   }

   @Override
   public double getDouble() {
      return this.getDoubleAlt();
   }

   @Override
   public boolean checkNext() {
      return this.check_36() && this.refExtra.getBoolean();
   }

   public float computeFloat(double d, double e, double f, double g) {
      double dVal = f - d;
      double dVal2 = g - e;
      float fVal = (float)Math.toDegrees(-Math.atan(dVal / dVal2));
      if (dVal2 < 0.0 && dVal < 0.0) {
         fVal = (float)(90.0 + Math.toDegrees(Math.atan(dVal2 / dVal)));
      } else if (dVal2 < 0.0 && dVal > 0.0) {
         fVal = (float)(-90.0 + Math.toDegrees(Math.atan(dVal2 / dVal)));
      }

      return fVal;
   }

   public void updateSub() {
      if (MC.world != null && MC.player != null) {
         float fVal = this.refSub.getBoolean() ? -90.0F : 90.0F;

         for (Entity entity2 : MC.world.getEntities()) {
            if (entity2 instanceof PlayerEntity && entity2 != MC.player) {
               double dVal = this.ref.getDouble() - 3.0;
               double dVal2 = Math.hypot(MC.player.getX() - entity2.getX(), MC.player.getZ() - entity2.getZ());
               float fVal2 = this.computeFloat(MC.player.getX(), MC.player.getZ(), entity2.getX(), entity2.getZ());
               double dVal3 = dVal2 - dVal;
               if (dVal3 < 0.5 && (dVal += dVal3 - 0.5) < 0.0) {
                  dVal = 0.0;
               }

               double dVal4 = Math.cos(Math.toRadians(fVal2 + fVal)) * dVal;
               double dVal5 = Math.sin(Math.toRadians(fVal2 + fVal)) * dVal;
               int num = entity2.getId();
               boolean flag2 = this.map.containsKey(num);
               ReachModule.Part part = this.map.computeIfAbsent(num, integer -> new ReachModule.Part());
               part.count = num;
               part.value = entity2.getX();
               part.valueAlt = entity2.getZ();
               part.valueNext = entity2.lastRenderX;
               part.valueMain = entity2.lastRenderZ;
               part.valueSub = entity2.lastX;
               part.valueExtra = entity2.lastZ;
               part.box = entity2.getBoundingBox();
               part.valueCore = part.value - dVal4;
               part.valueAux = part.valueAlt - dVal5;
               part.value_8 = part.valueNext - dVal4;
               part.value_9 = part.valueMain - dVal5;
               part.value_10 = part.valueSub - dVal4;
               part.value_11 = part.valueExtra - dVal5;
               part.boxAlt = part.box.offset(-dVal4, 0.0, -dVal5);
               if (flag2) {
                  part.value_8 = part.value_12;
                  part.value_9 = part.value_13;
               }
            }
         }
      }
   }

   public void updateMain() {
      if (MC.world != null) {
         for (Entity entity2 : MC.world.getEntities()) {
            if (entity2 instanceof PlayerEntity && entity2 != MC.player) {
               ReachModule.Part part = this.map.get(entity2.getId());
               if (part != null) {
                  part.value_12 = part.valueCore;
                  part.value_13 = part.valueAux;
                  entity2.setPos(part.valueCore, entity2.getY(), part.valueAux);
                  entity2.lastRenderX = part.value_8;
                  entity2.lastRenderZ = part.value_9;
                  entity2.lastX = part.value_10;
                  entity2.lastZ = part.value_11;
                  entity2.setBoundingBox(part.boxAlt);
               }
            }
         }
      }
   }

   public void apply(boolean bl) {
      if (MC.world != null) {
         Iterator iter = this.map.entrySet().iterator();

         while (iter.hasNext()) {
            Map.Entry mapEntry = (Map.Entry)iter.next();
            ReachModule.Part part = (ReachModule.Part)mapEntry.getValue();
            Entity entity2 = MC.world.getEntityById(part.count);
            if (entity2 == null || !(entity2 instanceof PlayerEntity)) {
               iter.remove();
            } else if (bl) {
               part.value_12 = part.valueCore;
               part.value_13 = part.valueAux;
               entity2.setPos(part.value, entity2.getY(), part.valueAlt);
               entity2.lastRenderX = part.valueNext;
               entity2.lastRenderZ = part.valueMain;
               entity2.lastX = part.valueSub;
               entity2.lastZ = part.valueExtra;
               entity2.setBoundingBox(part.box);
            }
         }
      }
   }

   public enum Mode {
      REF,
      REFAlt;
   }

   public static class Part {
      public int count;
      public double value;
      public double valueAlt;
      public double valueNext;
      public double valueMain;
      public double valueSub;
      public double valueExtra;
      public Box box;
      public double valueCore;
      public double valueAux;
      public double value_8;
      public double value_9;
      public double value_10;
      public double value_11;
      public Box boxAlt;
      public double value_12;
      public double value_13;
   }
}
