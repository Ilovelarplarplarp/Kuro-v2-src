package kuro.core.util;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.function.BooleanSupplier;
import kuro.core.cfg.CfgComponent16;
import kuro.core.cfg.CfgComponent9;
import kuro.core.world.WorldComponent;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.input.InputComponent11;
import kuro.input.InputComponent2;
import kuro.module.misc.MiscComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gui.GuiComponent12;
import kuro.render.gui.GuiComponent16;
import kuro.render.gui.GuiComponent18;
import kuro.render.gui.GuiComponent24;
import kuro.render.gui.GuiComponent3;
import kuro.render.gui.GuiComponent7;
import net.minecraft.client.input.Input;
import net.minecraft.client.input.KeyboardInput;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;

public final class UtilComponent11 extends RegistryComponent4 {
   public final WorldComponent8 ref = new WorldComponent8("Auto Jump", true);
   public final WorldComponent8 refAlt = new WorldComponent8("Silent Aim", true);
   public final WorldComponent8 refNext = new WorldComponent8("Switchback", true);
   public final WorldComponent10 refMain = new WorldComponent10("Swap Delay", 1.0, 0.0, 3.0, 1.0);
   public final WorldComponent10 refSub = new WorldComponent10("Tick Delay", 2.0, 1.0, 6.0, 1.0);
   public final WorldComponent refExtra = new WorldComponent("Dive Bomb", -1);
   public final WorldComponent refCore = new WorldComponent("Instant Dive Bomb", -1);
   public static final PlayerInput PLAYERINPUT = new PlayerInput(false, false, false, false, true, false, false);
   public boolean flag = false;
   public boolean flagAlt = false;
   public boolean flagNext = false;
   public final GuiComponent24 refAux = new GuiComponent24();
   public boolean flagMain = false;
   public boolean flagSub = false;
   public int count = 0;
   public UtilComponent11.Part2 ref_8 = null;
   public Input input = null;
   public UtilComponent11.Part ref_9 = null;
   public int countAlt = -1;
   public static final int COUNT = 15;

   public UtilComponent11() {
      super("DiveBomb", "Shoots you high into the air with a wind charge and pearl", RegistryMode.REFNext);
      this.apply(this.ref, this.refAlt, this.refNext, this.refMain, this.refSub, this.refExtra, this.refCore);
   }

   @Override
   public void update() {
      super.update();
      this.updateExt();
   }

   @Override
   public void updateAlt() {
      super.updateAlt();
      MiscComponent.flag = false;
      this.updateCore();
      this.flag = false;
      this.flagAlt = false;
      this.flagNext = false;
      this.ref_8 = null;
      if (this.countAlt != -1) {
         GuiComponent12.applyAlt(this.countAlt);
         this.countAlt = -1;
      }

      this.refAux.update();
      this.count = 0;
      this.flagSub = false;
      if (this.mc.player != null && this.ref_9 != null && this.mc.player.input == this.ref_9) {
         this.mc.player.input = this.input;
      }

      this.input = null;
      this.ref_9 = null;
   }

   public void updateExt() {
      if (this.mc.player != null && this.mc.player.input != this.ref_9) {
         this.input = this.mc.player.input;
         this.ref_9 = new UtilComponent11.Part();
         this.mc.player.input = this.ref_9;
      }
   }

   public boolean checkAlt() {
      return GuiComponent16.computeIntNext(itemStack -> itemStack.getItem() == Items.WIND_CHARGE) != -1
         && GuiComponent16.computeIntNext(itemStack -> itemStack.getItem() == Items.ENDER_PEARL) != -1;
   }

   public boolean checkNext() {
      return this.mc.player == null
         ? true
         : this.mc.player.getItemCooldownManager().isCoolingDown(new ItemStack(Items.ENDER_PEARL))
            || this.mc.player.getItemCooldownManager().isCoolingDown(new ItemStack(Items.WIND_CHARGE));
   }

   public int getIntNext() {
      return GuiComponent16.computeIntNext(itemStack -> itemStack.getItem() == Items.ENDER_PEARL);
   }

   public int getIntAlt() {
      return GuiComponent16.computeIntNext(itemStack -> itemStack.getItem() == Items.WIND_CHARGE);
   }

   public void updateCore() {
      if (this.flagMain) {
         InputComponent11.updateCore();
         this.flagMain = false;
      }
   }

   public boolean matches(int i) {
      if (this.mc.player != null && i >= 0 && i <= 8) {
         if (GuiComponent12.getInt() == i) {
            return true;
         }

         if (this.countAlt == -1) {
            this.countAlt = GuiComponent12.getInt();
         }

         GuiComponent12.applyAlt(i);
         return true;
      } else {
         return false;
      }
   }

   public void updateExtra() {
      if (this.countAlt != -1) {
         GuiComponent12.applyAlt(this.countAlt);
      }

      this.countAlt = -1;
   }

   public void updateNext() {
      GuiComponent7.update();
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (arg.checkNext()) {
         if (this.mc.player != null && this.mc.world != null && !GuiComponent18.matches(this.mc)) {
            if (this.refNext.getBoolean() && !this.flag && this.countAlt != -1 && this.refAux.matches(50.0F)) {
               this.updateExtra();
            }

            this.updateMain();
            if (this.ref_8 != null) {
               if (this.ref_8.checkAlt()) {
                  this.update_13();
               }
            } else if (this.flag || this.checkAlt() && !this.checkNext()) {
               boolean flag2 = GuiComponent3.matchesAlt(this.refExtra.getInteger());
               if (flag2 && !this.flagAlt && !this.flag && this.checkAlt() && !this.checkNext()) {
                  this.flag = true;
                  this.count = 0;
                  this.updateExt();
                  this.flagSub = false;
                  this.refAux.update();
               }

               this.flagAlt = flag2;
               if (this.flag) {
                  if (this.count == 0) {
                     if (this.checkNext()) {
                        this.updateSub();
                     } else {
                        int num = this.getIntNext();
                        if (num == -1) {
                           this.updateSub();
                        } else if (!this.matches(num)) {
                           this.updateSub();
                        } else {
                           this.refAux.update();
                           this.count = 1;
                        }
                     }
                  } else if (this.count == 1) {
                     if (this.refAux.matches(this.refMain.getDoubleMain().floatValue() * 50.0F)) {
                        if (this.flagSub) {
                           float fVal = this.refAlt.getBoolean() ? InputComponent11.getFloatSub() : this.mc.player.getPitch();
                           if (!(fVal > -88.0F)) {
                              this.updateNext();
                              this.refAux.update();
                              this.count = 2;
                           }
                        }
                     }
                  } else if (this.count == 2) {
                     if (this.refAux.matches(this.refSub.getDoubleMain().floatValue() * 50.0F)) {
                        int num2 = this.getIntAlt();
                        if (num2 == -1) {
                           this.updateSub();
                        } else if (!this.matches(num2)) {
                           this.updateSub();
                        } else {
                           this.refAux.update();
                           this.count = 3;
                        }
                     }
                  } else if (this.count == 3) {
                     if (this.refAux.matches(this.refMain.getDoubleMain().floatValue() * 50.0F)) {
                        this.updateNext();
                        this.refAux.update();
                        this.count = 4;
                     }
                  } else {
                     if (this.count == 4 && this.refAux.matches(50.0F)) {
                        this.updateSub();
                     }
                  }
               }
            }
         }
      }
   }

   @KuroEvent6
   public void apply(CfgComponent16 arg) {
      if (arg.get() == CfgComponent16.Mode.REF) {
         if (this.mc.player != null && this.mc.world != null) {
            if (this.ref_8 != null) {
               this.update_11();
               this.flagSub = true;
            } else {
               if (this.flag) {
                  this.update_11();
                  this.flagSub = true;
               }
            }
         }
      }
   }

   public void update_11() {
      float fVal = InputComponent11.checkAlt() ? InputComponent11.getFloatAux() : this.mc.player.getYaw();
      Vec3d vec = this.mc.player.getEyePos().add(Vec3d.fromPolar(-89.9F, fVal).multiply(10.0));
      float[] fValArr = InputComponent2.compute(this.mc.player.getEyePos(), vec);
      if (this.refAlt.getBoolean()) {
         InputComponent11.apply(fValArr[0], fValArr[1], 450.0F, 10);
      } else {
         this.mc.player.setYaw(fValArr[0]);
         this.mc.player.setPitch(fValArr[1]);
      }

      this.flagMain = true;
   }

   public void updateMain() {
      boolean flag2 = GuiComponent3.matchesAlt(this.refCore.getInteger());
      if (flag2 && !this.flagNext) {
         this.updateEx();
      }

      this.flagNext = flag2;
   }

   public void updateEx() {
      if (!this.flag && this.ref_8 == null && !this.checkNext()) {
         int num = GuiComponent12.getInt();
         boolean flag2 = this.mc.player.getOffHandStack().isOf(Items.WIND_CHARGE);
         int num2 = this.getIntAlt();
         int num3 = this.getIntNext();
         if (flag2 || num2 != -1) {
            if (this.mc.player.getMainHandStack().isOf(Items.ENDER_PEARL) || num3 != -1) {
               this.flag = true;
               this.count = 0;
               this.updateExt();
               this.flagSub = false;
               MiscComponent.flag = true;
               this.ref_8 = new UtilComponent11.Part2(num, num2, num3, flag2);
            }
         }
      }
   }

   public void update_13() {
      MiscComponent.flag = false;
      this.ref_8 = null;
      this.flag = false;
      this.count = 0;
      this.flagSub = false;
      this.updateCore();
   }

   public boolean check() {
      return this.mc.player.getMainHandStack().isOf(Items.ENDER_PEARL) && this.mc.player.getOffHandStack().isOf(Items.WIND_CHARGE);
   }

   public void updateSub() {
      this.flag = false;
      this.count = 0;
      this.flagSub = false;
      if (!this.refNext.getBoolean()) {
         this.countAlt = -1;
      }

      this.updateCore();
   }

   public record Entry(Runnable runnable, BooleanSupplier booleanSupplier) {

      public Runnable runnableAlt() {
         return this.runnable;
      }

      public BooleanSupplier booleanSupplierAlt() {
         return this.booleanSupplier;
      }
   }

   public enum Mode {
      REF,
      REFAlt,
      REFNext,
      REFMain;
   }

   public final class Part extends KeyboardInput {
      public Part() {
         super(UtilComponent11.this.mc.options);
      }

      public void tick() {
         if (!UtilComponent11.this.flag) {
            super.tick();
         } else {
            boolean flag2 = UtilComponent11.this.ref.getBoolean()
               && UtilComponent11.this.ref_8 == null
               && UtilComponent11.this.mc.player != null
               && UtilComponent11.this.mc.player.isOnGround();
            this.playerInput = flag2 ? UtilComponent11.PLAYERINPUT : PlayerInput.DEFAULT;
            this.movementVector = Vec2f.ZERO;
         }
      }
   }

   public final class Part2 {
      public kuro.core.util.UtilComponent11 refMain;

      public final int count;
      public final int countAlt;
      public final int countNext;
      public final boolean flag;
      public final Deque<UtilComponent11.Entry> deque = new ArrayDeque<>();
      public final Deque<UtilComponent11.Entry> dequeAlt = new ArrayDeque<>();
      public UtilComponent11.Mode ref = UtilComponent11.Mode.REF;
      public UtilComponent11.Entry refAlt = null;
      public int countMain = 0;
      public int countSub = 0;
      public final GuiComponent24 refNext = new GuiComponent24();

      public Part2(int i, int j, int k, boolean bl) {
         this.count = i;
         this.countAlt = j;
         this.countNext = k;
         this.flag = bl;
         if (bl) {
            if (!UtilComponent11.this.mc.player.getMainHandStack().isOf(Items.ENDER_PEARL)) {
               this.deque.add(new UtilComponent11.Entry(() -> GuiComponent12.applyAlt(k), () -> GuiComponent12.getInt() == k));
            }

            if (UtilComponent11.this.refNext.getBoolean() && i != k) {
               this.dequeAlt.add(new UtilComponent11.Entry(() -> GuiComponent12.applyAlt(i), () -> GuiComponent12.getInt() == i));
            }
         } else if (GuiComponent12.getInt() != k) {
            this.deque.add(new UtilComponent11.Entry(() -> GuiComponent12.applyAlt(k), () -> GuiComponent12.getInt() == k));
         }
      }

      public boolean checkAlt() {
         return switch (this.ref) {
            case REF -> this.matches(this.deque, UtilComponent11.Mode.REFAlt);
            case REFAlt -> this.check();
            case REFNext -> this.checkNext();
            case REFMain -> this.matches(this.dequeAlt, null);
         };
      }

      public boolean matches(Deque<UtilComponent11.Entry> deque, UtilComponent11.Mode arg) {
         if (this.refAlt == null) {
            if (deque.isEmpty()) {
               if (arg == null) {
                  return true;
               }

               this.ref = arg;
               return false;
            }

            this.refAlt = (UtilComponent11.Entry)deque.poll();
            this.refAlt.runnable.run();
            this.countMain = 0;
         }

         if (this.refAlt.booleanSupplier.getAsBoolean()) {
            this.refAlt = null;
            return false;
         } else {
            return ++this.countMain > 15;
         }
      }

      public boolean check() {
         if (UtilComponent11.this.checkNext()) {
            return true;
         }

         if (!UtilComponent11.this.flagSub) {
            return false;
         }

         float fVal = UtilComponent11.this.refAlt.getBoolean() ? InputComponent11.getFloatSub() : UtilComponent11.this.mc.player.getPitch();
         if (fVal <= -88.0F) {
            this.ref = UtilComponent11.Mode.REFNext;
            this.countSub = 0;
            this.refNext.update();
         }

         return false;
      }

      public boolean checkNext() {
         if (this.flag) {
            UtilComponent11.this.updateNext();
            GuiComponent3.apply(UtilComponent11.this.mc.options.useKey);
            this.ref = this.dequeAlt.isEmpty() ? null : UtilComponent11.Mode.REFMain;
            return this.dequeAlt.isEmpty();
         }

         if (this.countSub == 0) {
            UtilComponent11.this.updateNext();
            GuiComponent12.applyAlt(this.countAlt);
            this.countSub = 1;
            this.refNext.update();
            return false;
         }

         if (this.countSub == 1) {
            if (this.refNext.matches(50.0F)) {
               UtilComponent11.this.updateNext();
               if (UtilComponent11.this.refNext.getBoolean()) {
                  GuiComponent12.applyAlt(this.count);
               }

               return true;
            } else {
               return false;
            }
         } else {
            return true;
         }
      }
   }
}
