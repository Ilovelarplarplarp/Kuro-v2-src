package kuro.core.state;

import kuro.core.util.UtilComponent8;
import kuro.input.InputComponent11;
import kuro.input.InputComponent2;
import kuro.render.gui.GuiComponent12;
import kuro.render.gui.GuiComponent16;
import kuro.render.gui.GuiComponent18;
import kuro.render.gui.GuiComponent7;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class StateComponent3 {
   public static final MinecraftClient MC = MinecraftClient.getInstance();
   public static final float AMOUNT = 4.0F;
   public static final int COUNT = 60;
   public static final double VALUE = 1.5;
   public static final double VALUEAlt = 0.99;
   public static final double VALUENext = 0.03;
   public static final double VALUEMain = 0.98;
   public static final double VALUESub = 0.08;
   public final UtilComponent8 ref;
   public StateComponent3.Mode refAlt = StateComponent3.Mode.REF;
   public int count = 0;
   public int countAlt = -1;
   public int countNext = -1;
   public Vec3d vec3d = Vec3d.ZERO;
   public Vec3d vec3dAlt = Vec3d.ZERO;
   public float amount = 0.0F;
   public float amountAlt = 0.0F;
   public float amountNext = 0.0F;
   public float amountMain = 0.0F;
   public boolean flag = false;
   public int countMain = 0;

   public StateComponent3(UtilComponent8 arg) {
      this.ref = arg;
   }

   public boolean checkAlt() {
      return this.refAlt == StateComponent3.Mode.REF;
   }

   public void update() {
      if (this.refAlt == StateComponent3.Mode.REF) {
         if (MC.player != null && MC.world != null) {
            if (!this.checkNext()) {
               int num = GuiComponent16.computeIntNext(itemStack -> itemStack.getItem() == Items.ENDER_PEARL);
               int num2 = GuiComponent16.computeIntNext(itemStack -> itemStack.getItem() == Items.WIND_CHARGE);
               if (num != -1 && num2 != -1) {
                  this.countNext = GuiComponent12.getInt();
                  this.refAlt = StateComponent3.Mode.REFAlt;
                  this.count = 0;
                  this.countMain = 0;
                  this.flag = false;
               }
            }
         }
      }
   }

   public void updateNext() {
      if (this.refAlt != StateComponent3.Mode.REF && MC.player != null && MC.world != null) {
         if (GuiComponent18.matches(MC)) {
            this.apply(true);
         } else {
            this.count++;
            if (this.count > 60 && this.refAlt == StateComponent3.Mode.REFSub) {
               this.apply(true);
            }
         }
      }
   }

   public void updateMain() {
      if (MC.player != null && MC.world != null) {
         switch (this.refAlt) {
            case REFAlt:
               int num = GuiComponent16.computeIntNext(itemStack -> itemStack.getItem() == Items.ENDER_PEARL);
               if (num == -1) {
                  this.apply(false);
                  return;
               }

               GuiComponent12.applyAlt(num);
               this.refAlt = StateComponent3.Mode.REFNext;
               break;
            case REFNext:
               if (MC.player.getMainHandStack().getItem() != Items.ENDER_PEARL) {
                  this.apply(false);
                  return;
               }

               Vec3d vec = MC.player.getVelocity();
               Vec3d vec2 = this.computeVec3d(MC.player.getYaw(), MC.player.getPitch());
               this.vec3d = MC.player.getEyePos();
               this.vec3dAlt = vec2.multiply(1.5).add(MC.player.isOnGround() ? new Vec3d(vec.x, 0.0, vec.z) : vec);
               this.countAlt = MC.player.age;
               GuiComponent7.update();
               this.refAlt = StateComponent3.Mode.REFMain;
               break;
            case REFMain:
               int num2 = GuiComponent16.computeIntNext(itemStack -> itemStack.getItem() == Items.WIND_CHARGE);
               if (num2 == -1) {
                  this.apply(true);
                  return;
               }

               GuiComponent12.applyAlt(num2);
               this.countMain = 0;
               this.flag = false;
               this.refAlt = StateComponent3.Mode.REFSub;
               break;
            case REFSub:
               if (MC.player.getMainHandStack().getItem() != Items.WIND_CHARGE) {
                  this.apply(true);
                  return;
               }

               if (this.check()) {
                  this.updateAlt();
                  float fVal = Math.abs(MathHelper.wrapDegrees(this.amountNext - this.amount));
                  float fVal2 = Math.abs(this.amountMain - this.amountAlt);
                  if (fVal <= 4.0F && fVal2 <= 4.0F) {
                     this.countMain++;
                     if (this.countMain >= 1) {
                        GuiComponent7.update();
                        if (this.ref.get_16().getBoolean() && this.countNext != -1) {
                           this.refAlt = StateComponent3.Mode.REFExtra;
                        } else {
                           this.apply(false);
                        }
                     }
                  } else {
                     this.countMain = 0;
                  }
               } else {
                  this.countMain = 0;
               }
               break;
            case REFExtra:
               if (this.countNext != -1) {
                  GuiComponent12.applyAlt(this.countNext);
               }

               this.apply(false);
         }
      }
   }

   public boolean check() {
      if (this.countAlt >= 0 && MC.player != null) {
         double dVal = this.getDouble();
         Vec3d vec = MC.player.getVelocity();
         double dVal2 = vec.y;
         if (!MC.player.isGliding()) {
            int num = (int)dVal;

            for (int num2 = 0; num2 < num; num2++) {
               dVal2 = (dVal2 - 0.08) * 0.98;
            }

            double dVal3 = dVal - num;
            if (dVal3 > 0.0) {
               dVal2 += ((dVal2 - 0.08) * 0.98 - dVal2) * dVal3;
            }
         }

         Vec3d vec2 = new Vec3d(vec.x, MC.player.isOnGround() ? 0.0 : dVal2, vec.z);
         Vec3d vec3 = MC.player.getEyePos().add(vec.multiply(dVal));
         double dVal4 = Math.max(0.0, MC.player.age - this.countAlt + dVal);
         Vec3d vec4 = this.vec3d;
         Vec3d vec5 = this.vec3dAlt;
         int num3 = (int)dVal4;

         for (int num4 = 0; num4 < num3; num4++) {
            vec5 = new Vec3d(vec5.x, vec5.y - 0.03, vec5.z).multiply(0.99);
            vec4 = vec4.add(vec5);
         }

         double dVal5 = dVal4 - num3;
         if (dVal5 > 0.0) {
            Vec3d vec6 = new Vec3d(vec5.x, vec5.y - 0.03, vec5.z).multiply(0.99);
            vec4 = vec4.add(vec6.multiply(dVal5));
         }

         double dVal6 = this.computeDouble(vec3, vec2, vec4, vec5);
         if (dVal6 <= 0.0) {
            return false;
         }

         Vec3d vec7 = this.computeVec3d(vec4, vec5, dVal6);
         Vec3d vec8 = new Vec3d(vec7.x, vec7.y - 0.2, vec7.z);
         Vec3d vec9 = vec8.subtract(vec3).subtract(vec2.multiply(dVal6));
         if (vec9.lengthSquared() < 1.0E-6) {
            return false;
         }

         float[] fValArr = InputComponent2.compute(Vec3d.ZERO, vec9);
         this.amount = fValArr[0];
         this.amountAlt = Math.clamp(fValArr[1], -90.0F, 90.0F);
         this.flag = true;
         return true;
      } else {
         return false;
      }
   }

   public double computeDouble(Vec3d vec3d, Vec3d vec3d2, Vec3d vec3d3, Vec3d vec3d4) {
      Vec3d vec = vec3d3;
      Vec3d vec2 = vec3d4;
      double dVal = vec3d3.subtract(vec3d).length();

      for (int num = 1; num <= 100; num++) {
         vec2 = new Vec3d(vec2.x, vec2.y - 0.03, vec2.z).multiply(0.99);
         vec = vec.add(vec2);
         double dVal2 = 1.5 * Math.max(0.0, num - 1.0);
         double dVal3 = vec.subtract(vec3d).subtract(vec3d2.multiply(num)).length() - dVal2;
         if (dVal3 <= 0.0) {
            double dVal4 = dVal - dVal3;
            double dVal5 = dVal4 <= 1.0E-9 ? 0.0 : dVal / dVal4;
            return num - 1 + dVal5;
         }

         dVal = dVal3;
      }

      return 0.0;
   }

   public Vec3d computeVec3d(Vec3d vec3d, Vec3d vec3d2, double d) {
      int num = (int)Math.floor(d);
      Vec3d vec = vec3d;
      Vec3d vec2 = vec3d2;

      for (int num2 = 0; num2 < num; num2++) {
         vec2 = new Vec3d(vec2.x, vec2.y - 0.03, vec2.z).multiply(0.99);
         vec = vec.add(vec2);
      }

      double dVal = d - num;
      if (dVal > 0.0) {
         vec2 = new Vec3d(vec2.x, vec2.y - 0.03, vec2.z).multiply(0.99);
         vec = vec.add(vec2.multiply(dVal));
      }

      return vec;
   }

   public void updateAlt() {
      if (this.flag && MC.player != null) {
         float fVal = this.getFloat();
         int num = Math.max(1, (int)(60.0F / fVal));
         float fVal2 = this.amountNext != 0.0F ? this.amountNext : MC.player.getYaw();
         float fVal3 = this.amountMain != 0.0F ? this.amountMain : MC.player.getPitch();
         float fVal4 = MathHelper.wrapDegrees(this.amount - fVal2);
         int num2 = Math.round(fVal4 / fVal);
         num2 = Math.clamp(num2, -num, num);
         this.amountNext = fVal2 + num2 * fVal;
         float fVal5 = this.amountAlt - fVal3;
         int num3 = Math.round(fVal5 / fVal);
         num3 = Math.clamp(num3, -num, num);
         this.amountMain = Math.clamp(fVal3 + num3 * fVal, -90.0F, 90.0F);
         InputComponent11.apply(this.amountNext, this.amountMain, 180.0F, 10);
         if (!this.ref.get_11().getBoolean()) {
            MC.player.setYaw(this.amountNext);
            MC.player.setPitch(this.amountMain);
         }
      }
   }

   public float getFloat() {
      double dVal = (Double)MC.options.getMouseSensitivity().getValue();
      double dVal2 = dVal * 0.6 + 0.2;
      double dVal3 = dVal2 * dVal2 * dVal2 * 8.0;
      return (float)dVal3 * 0.15F;
   }

   public double getDouble() {
      try {
         if (MC.getNetworkHandler() != null && MC.player != null) {
            PlayerListEntry playerListEntry = MC.getNetworkHandler().getPlayerListEntry(MC.player.getUuid());
            if (playerListEntry != null && playerListEntry.getLatency() > 0) {
               return Math.min(playerListEntry.getLatency(), 400) / 50.0;
            }
         }
      } catch (Throwable err) {
      }

      return 1.0;
   }

   public Vec3d computeVec3d(float f, float g) {
      float fVal = g * (float) (Math.PI / 180.0);
      float fVal2 = -f * (float) (Math.PI / 180.0);
      float fVal3 = MathHelper.cos(fVal2);
      float fVal4 = MathHelper.sin(fVal2);
      float fVal5 = MathHelper.cos(fVal);
      float fVal6 = MathHelper.sin(fVal);
      return new Vec3d(fVal4 * fVal5, -fVal6, fVal3 * fVal5);
   }

   public void apply(boolean bl) {
      if (bl && this.countNext != -1) {
         GuiComponent12.applyAlt(this.countNext);
      }

      this.refAlt = StateComponent3.Mode.REF;
      this.count = 0;
      this.countAlt = -1;
      this.countNext = -1;
      this.flag = false;
      this.countMain = 0;
      this.amountNext = 0.0F;
      this.amountMain = 0.0F;
   }

   public boolean checkNext() {
      return MC.player == null
         ? true
         : MC.player.getItemCooldownManager().isCoolingDown(new ItemStack(Items.ENDER_PEARL))
            || MC.player.getItemCooldownManager().isCoolingDown(new ItemStack(Items.WIND_CHARGE));
   }

   public enum Mode {
      REF,
      REFAlt,
      REFNext,
      REFMain,
      REFSub,
      REFExtra;
   }
}
