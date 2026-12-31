package kuro.ui.bind;

import kuro.input.InputComponent6;
import kuro.input.InputComponent8;
import kuro.module.registry.RegistryComponent4;

public class BindComponent {
   public final RegistryComponent4 Nf;
   public float amount = 180.0F;
   public boolean flag = true;
   public InputComponent8.Mode3 LV = InputComponent8.Mode3.LC;
   public boolean Ng = true;
   public Runnable Mw;

   public BindComponent(RegistryComponent4 arg) {
      this.Nf = arg;
   }

   public BindComponent compute(float f) {
      this.amount = f;
      return this;
   }

   public BindComponent get() {
      this.LV = InputComponent8.Mode3.LD;
      return this;
   }

   public BindComponent compute(boolean bl) {
      this.flag = bl;
      return this;
   }

   public BindComponent compute(Runnable runnable) {
      this.Mw = runnable;
      return this;
   }

   public boolean check() {
      InputComponent6 inputComponent6 = InputComponent6.KK;
      if (this.Nf != null) {
         inputComponent6.apply(this.Nf);
      } else if (inputComponent6.getAlt() != null) {
         inputComponent6.applyAlt(inputComponent6.getAlt());
      }

      if (inputComponent6.checkMain()) {
         return true;
      }

      if (this.Mw != null) {
         this.Mw.run();
      }

      return false;
   }
}
