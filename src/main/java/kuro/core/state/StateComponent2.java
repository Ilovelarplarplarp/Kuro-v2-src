package kuro.core.state;

import java.util.ArrayList;
import java.util.List;
import kuro.core.util.UtilComponent8;
import kuro.render.clip.ClipComponent2;
import kuro.render.gui.GuiComponent11;
import kuro.render.gui.GuiComponent12;
import kuro.render.gui.GuiComponent16;
import kuro.render.gui.GuiComponent7;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.math.Vec3d;

public class StateComponent2 {
   public static final int COUNT = 1;
   public static final int COUNTAlt = 60;
   public static final int COUNTNext = 80;
   public static final float AMOUNT = -90.0F;
   public static final float AMOUNTAlt = 10.0F;
   public static final MinecraftClient MC = MinecraftClient.getInstance();
   public final UtilComponent8 ref;
   public final StateComponent4 refAlt;
   public StateComponent2.Mode refNext = StateComponent2.Mode.REF;
   public StateComponent2.Mode2 refMain = StateComponent2.Mode2.REF;
   public int count = 0;
   public int countAlt = -1;
   public int countNext = 0;
   public int countMain = 2;
   public int countSub = -1;
   public int countExtra = -1;
   public Vec3d vec3d;
   public StateComponent4.Entry refSub;
   public final List<Vec3d> list = new ArrayList<>();
   public float amount = 0.0F;
   public float amountAlt = 0.0F;
   public boolean flag = false;

   public StateComponent2(UtilComponent8 arg, StateComponent4 arg2) {
      this.ref = arg;
      this.refAlt = arg2;
   }

   public boolean checkAlt() {
      return this.refNext == StateComponent2.Mode.REF;
   }

   public void apply(StateComponent2.Mode2 arg) {
      if (this.refNext == StateComponent2.Mode.REF && this.ref.getAlt().checkAlt()) {
         if (!this.check()) {
            int num = GuiComponent16.computeIntNext(itemStack -> itemStack.getItem() == Items.ENDER_PEARL);
            if (num != -1) {
               int num2 = GuiComponent16.computeIntNext(itemStack -> itemStack.getItem() == Items.WIND_CHARGE);
               if (num2 != -1) {
                  this.refMain = arg;
                  if (arg == StateComponent2.Mode2.REFNext) {
                     this.amount = MC.player.getYaw();
                     this.amountAlt = -90.0F;
                     this.flag = true;
                  } else if (this.ref.getNext().matches(UtilComponent8.Mode.REFAlt)) {
                     float[] fValArr = this.refAlt.get();
                     if (fValArr != null) {
                        this.amount = fValArr[0];
                        this.amountAlt = fValArr[1];
                        this.flag = true;
                     } else {
                        this.flag = false;
                     }
                  }

                  if (this.matchesAlt(num)) {
                     this.countMain = arg == StateComponent2.Mode2.REFAlt ? 0 : Math.max(0, (int)Math.round(this.ref.get().getDoubleSub()));
                     this.refNext = StateComponent2.Mode.REFAlt;
                     this.count = 0;
                     this.countNext = 0;
                  }
               }
            }
         }
      }
   }

   public void update() {
      if (this.refMain == StateComponent2.Mode2.REFNext && this.refNext != StateComponent2.Mode.REF) {
         this.refAlt.apply(this.amount, -90.0F, 10.0F);
      }

      switch (this.refNext) {
         case REFAlt:
            this.updateAlt();
            break;
         case REFNext:
            this.updateEx();
            break;
         case REFMain:
            this.updateMain();
            break;
         case REFSub:
            this.updateSub();
            break;
         case REFExtra:
            this.updateExtra();
            break;
         case REFCore:
            this.updateAux();
      }

      this.updateCore();
   }

   public void updateAlt() {
      int num = GuiComponent16.computeIntNext(itemStack -> itemStack.getItem() == Items.ENDER_PEARL);
      if (num == -1) {
         this.apply(false);
      } else if (!this.matchesAlt(num)) {
         this.apply(false);
      } else {
         if (this.checkNext()) {
            if (this.refMain == StateComponent2.Mode2.REFNext) {
               this.refAlt.apply(this.amount, this.amountAlt, 10.0F);
            } else {
               this.refAlt.apply(this.amount, this.amountAlt, this.refAlt.computeFloat(this.amount, this.amountAlt));
               if (!this.refAlt.matches(this.amount, this.amountAlt)) {
                  if (++this.count > 80) {
                     this.apply(false);
                  }

                  return;
               }
            }

            this.count = 0;
         }

         this.updateNext();
         this.countAlt = MC.player.age;
         if (this.refMain == StateComponent2.Mode2.REFNext) {
            this.apply(this.amount, this.amountAlt);
         } else {
            GuiComponent7.update();
         }

         this.refNext = StateComponent2.Mode.REFNext;
         this.count = 0;
      }
   }

   public void updateEx() {
      this.count++;
      if (this.count >= this.countMain) {
         int num = GuiComponent16.computeIntNext(itemStack -> itemStack.getItem() == Items.WIND_CHARGE);
         if (num == -1) {
            this.apply(false);
         } else if (!this.matchesNext(num)) {
            this.apply(false);
         } else if (this.refMain == StateComponent2.Mode2.REFNext) {
            this.refNext = StateComponent2.Mode.REFExtra;
         } else if (!this.ref.get_15().getBoolean()) {
            this.refNext = StateComponent2.Mode.REFExtra;
         } else {
            int num2 = Math.max(0, MC.player.age - this.countAlt);
            if (!this.matchesMain(num2)) {
               this.refNext = StateComponent2.Mode.REFExtra;
            } else {
               this.refNext = StateComponent2.Mode.REFMain;
            }
         }
      }
   }

   public void updateMain() {
      int num = GuiComponent16.computeIntNext(itemStack -> itemStack.getItem() == Items.WIND_CHARGE);
      if (num == -1) {
         this.apply(false);
      } else if (!this.matchesNext(num)) {
         this.apply(false);
      } else {
         int num2 = MC.player.age - this.countAlt;
         if (num2 <= 60 && num2 < this.list.size() - 5) {
            boolean flag2 = this.matchesMain(num2);
            if (flag2) {
               this.countNext = 0;
            } else {
               this.countNext++;
               if (this.countNext > 5) {
                  this.refNext = StateComponent2.Mode.REFExtra;
               }
            }
         } else {
            this.refNext = StateComponent2.Mode.REFExtra;
         }
      }
   }

   public void updateSub() {
      int num = GuiComponent16.computeIntNext(itemStack -> itemStack.getItem() == Items.WIND_CHARGE);
      if (num == -1) {
         this.apply(false);
      } else if (!this.matchesNext(num)) {
         this.apply(false);
      } else {
         int num2 = MC.player.age - this.countAlt;
         this.matchesMain(num2);
         if (this.vec3d == null) {
            this.refNext = StateComponent2.Mode.REFMain;
         } else {
            boolean flag2 = this.refSub != null && num2 >= this.refSub.countAltAlt() - this.refSub.getInt() - 1;
            this.refAlt.apply(this.vec3d, this.refSub, this.countAlt);
            if (!this.refAlt.matches(this.vec3d) && !flag2) {
               this.refNext = StateComponent2.Mode.REFMain;
            } else {
               this.count++;
               if (this.count >= 1) {
                  this.updateExtra();
               }
            }
         }
      }
   }

   public boolean checkNext() {
      return this.flag && (this.refMain == StateComponent2.Mode2.REFNext || this.ref.getNext().matches(UtilComponent8.Mode.REFAlt));
   }

   public void updateExtra() {
      if (this.refMain == StateComponent2.Mode2.REFNext) {
         this.refAlt.apply(this.amount, -90.0F, 10.0F);
         this.apply(this.amount, -90.0F);
      } else {
         GuiComponent7.update();
      }

      if (this.ref.get_16().getBoolean()) {
         this.refNext = StateComponent2.Mode.REFCore;
         this.count = 0;
      } else {
         this.apply(false);
      }
   }

   public void apply(float f, float g) {
      if (!this.ref.get_11().getBoolean()) {
         MC.player.setYaw(f);
         MC.player.setPitch(g);
         GuiComponent7.update();
      } else {
         float fVal = MC.player.getYaw();
         float fVal2 = MC.player.getPitch();
         MC.player.setYaw(f);
         MC.player.setPitch(g);

         try {
            GuiComponent7.update();
         } finally {
            MC.player.setYaw(fVal);
            MC.player.setPitch(fVal2);
         }
      }
   }

   public void updateAux() {
      this.count++;
      if (this.count >= 1) {
         this.apply(this.ref.get_16().getBoolean());
      }
   }

   public void updateCore() {
      if (this.ref.get_15().getBoolean()) {
         if ((this.refNext == StateComponent2.Mode.REFMain || this.refNext == StateComponent2.Mode.REFSub) && this.vec3d != null) {
            this.refAlt.apply(this.vec3d, this.refSub, this.countAlt);
            if (this.refNext == StateComponent2.Mode.REFMain && this.refAlt.matches(this.vec3d)) {
               this.refNext = StateComponent2.Mode.REFSub;
               this.count = 0;
            }
         } else if (this.refNext == StateComponent2.Mode.REF && this.refAlt.check()) {
            this.refAlt.update();
         }
      }
   }

   public void updateNext() {
      this.list.clear();
      Vec3d vec = GuiComponent11.computeVec3d(MC.player, 1.0F);
      Vec3d vec2;
      if (this.checkNext()) {
         vec2 = Vec3d.fromPolar(this.amountAlt, this.amount);
      } else {
         vec2 = GuiComponent11.computeVec3dAlt(MC.player, 1.0F);
      }

      Vec3d vec3 = vec2.multiply(1.5).add(GuiComponent11.computeVec3d(MC.player));
      ClipComponent2 clipComponent2 = new ClipComponent2(vec, vec3, MC.player);
      this.list.add(clipComponent2.getVec3d());

      for (int num = 0; num < this.ref.getExt().getDoubleMain().intValue() && !clipComponent2.check(); num++) {
         clipComponent2.update();
         this.list.add(clipComponent2.getVec3d());
      }
   }

   public boolean matchesMain(int i) {
      if (this.list.isEmpty()) {
         this.vec3d = null;
         this.refSub = null;
         return false;
      } else {
         StateComponent4.Entry mapEntry = this.refAlt.compute(i, this.refAlt.getVec3dAlt(), MC.player.getVelocity(), this.list);
         if (mapEntry == null) {
            this.vec3d = null;
            this.refSub = null;
            return false;
         } else {
            this.vec3d = mapEntry.vec3dAltAlt();
            this.refSub = mapEntry;
            return true;
         }
      }
   }

   public boolean matchesNext(int i) {
      if (this.countExtra == i) {
         return true;
      } else {
         return this.matches(i) ? true : GuiComponent12.getInt() == i;
      }
   }

   public void apply(boolean bl) {
      if (bl && this.countSub != -1) {
         GuiComponent12.applyAlt(this.countSub);
      }

      this.countSub = -1;
      this.countExtra = -1;
      this.refNext = StateComponent2.Mode.REF;
      this.refMain = StateComponent2.Mode2.REF;
      this.count = 0;
      this.countNext = 0;
      this.countAlt = -1;
      this.countMain = 2;
      this.vec3d = null;
      this.refSub = null;
      this.list.clear();
      this.amount = 0.0F;
      this.amountAlt = 0.0F;
      this.flag = false;
   }

   public boolean matches(int i) {
      if (MC.player != null && i >= 0 && i <= 8) {
         if (GuiComponent12.getInt() == i) {
            return false;
         }

         if (this.countSub == -1) {
            this.countSub = GuiComponent12.getInt();
         }

         GuiComponent12.applyAlt(i);
         this.countExtra = i;
         return true;
      } else {
         return false;
      }
   }

   public boolean matchesAlt(int i) {
      if (MC.player != null && i >= 0 && i <= 8) {
         return GuiComponent12.getInt() == i ? true : this.matches(i);
      } else {
         return false;
      }
   }

   public boolean check() {
      return MC.player.getItemCooldownManager().isCoolingDown(new ItemStack(Items.ENDER_PEARL))
         || MC.player.getItemCooldownManager().isCoolingDown(new ItemStack(Items.WIND_CHARGE));
   }

   public enum Mode {
      REF,
      REFAlt,
      REFNext,
      REFMain,
      REFSub,
      REFExtra,
      REFCore;
   }

   public enum Mode2 {
      REF,
      REFAlt,
      REFNext;
   }
}
