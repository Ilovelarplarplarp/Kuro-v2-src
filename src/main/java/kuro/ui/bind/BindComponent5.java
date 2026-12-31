package kuro.ui.bind;

import java.util.Optional;
import java.util.function.Consumer;
import kuro.input.InputComponent14;
import kuro.input.InputComponent19;
import kuro.input.InputComponent5;
import kuro.input.InputComponent6;
import kuro.input.InputComponent8;
import kuro.module.registry.RegistryComponent4;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

public class BindComponent5 {
   public static final MinecraftClient Mp = MinecraftClient.getInstance();
   public final RegistryComponent4 Mq;
   public LivingEntity Mr;
   public Vec3d Ms;
   public Float Mt;
   public Float Mu;
   public float LW = 180.0F;
   public float LX = 180.0F;
   public boolean flag = false;
   public InputComponent8.Mode3 LV = InputComponent8.Mode3.LC;
   public InputComponent8.Mode2 LU = InputComponent8.Mode2.LO;
   public InputComponent8.Mode LY = InputComponent8.Mode.LH;
   public float LZ = 50.0F;
   public int Mv = 0;
   public boolean Ma = false;
   public boolean Mb = false;
   public Runnable Mw;
   public Consumer<float[]> Mx;

   public BindComponent5(RegistryComponent4 arg) {
      this.Mq = arg;
   }

   public BindComponent5 compute(LivingEntity livingEntity) {
      this.Mr = livingEntity;
      this.Ms = null;
      return this;
   }

   public BindComponent5 compute(Vec3d vec3d) {
      this.Ms = vec3d;
      this.Mr = null;
      return this;
   }

   public BindComponent5 compute(BlockPos blockPos) {
      this.Ms = Vec3d.ofCenter(blockPos);
      this.Mr = null;
      return this;
   }

   public BindComponent5 computeAlt(float f, float g) {
      this.Mt = f;
      this.Mu = g;
      return this;
   }

   public BindComponent5 compute(float f) {
      this.LW = f;
      this.LX = f;
      return this;
   }

   public BindComponent5 compute(float f, float g) {
      this.LW = f;
      this.LX = g;
      return this;
   }

   public BindComponent5 getAlt() {
      this.flag = true;
      return this;
   }

   public BindComponent5 compute(boolean bl) {
      this.flag = bl;
      return this;
   }

   public BindComponent5 get() {
      this.flag = false;
      return this;
   }

   public BindComponent5 compute(InputComponent8.Mode2 arg) {
      this.LU = arg;
      return this;
   }

   public BindComponent5 compute(InputComponent8.Mode3 arg) {
      this.LV = arg;
      return this;
   }

   public BindComponent5 getNext() {
      this.LV = InputComponent8.Mode3.LE;
      return this;
   }

   public BindComponent5 getMain() {
      this.LV = InputComponent8.Mode3.LD;
      return this;
   }

   public BindComponent5 compute(InputComponent8.Mode arg) {
      this.LY = arg;
      return this;
   }

   public BindComponent5 computeAlt(float f) {
      this.LZ = f;
      return this;
   }

   public BindComponent5 compute(int i) {
      this.Mv = i;
      return this;
   }

   public BindComponent5 computeAlt(boolean bl) {
      this.Ma = bl;
      return this;
   }

   public BindComponent5 computeNext(boolean bl) {
      this.Mb = bl;
      return this;
   }

   public BindComponent5 compute(Runnable runnable) {
      this.Mw = runnable;
      return this;
   }

   public BindComponent5 compute(Consumer<float[]> consumer) {
      this.Mx = consumer;
      return this;
   }

   public boolean check() {
      if (Mp.player == null) {
         return false;
      }

      if (this.Mt != null && this.Mu != null) {
         return this.matches(this.Mt, this.Mu);
      }

      if (this.Mr != null) {
         Vec3d vec;
         if (this.Mv > 0) {
            vec = InputComponent8.computeVec3d(this.Mr, this.Mv, this.LY);
         } else {
            float fVal = Mp.getRenderTickCounter().getTickProgress(false);
            float fVal2 = this.LZ * 0.01F;
            Optional opt = InputComponent8.computeOptional(this.Mr, fVal2, this.LY, this.Ma, this.Mb, fVal);
            if (opt.isEmpty()) {
               return false;
            }

            vec = (Vec3d)opt.get();
         }

         return this.matches(vec);
      } else {
         return this.Ms != null ? this.matches(this.Ms) : false;
      }
   }

   public boolean matches(Vec3d vec3d) {
      InputComponent6 inputComponent6 = InputComponent6.KK;
      inputComponent6.KR.apply(this.Mq, this.LU.getInt());
      if (!inputComponent6.KR.matches(this.Mq, true)) {
         return false;
      }

      if (this.compute(inputComponent6) instanceof InputComponent14 inputComponent14) {
         inputComponent14.apply(vec3d);
         this.apply(inputComponent14);
         inputComponent6.apply(inputComponent14);
         inputComponent6.applyMain(!this.flag);
         if (this.LV == InputComponent8.Mode3.LD) {
            InputComponent5 inputComponent5 = inputComponent14.compute(vec3d);
            inputComponent6.apply(inputComponent5.getFloatMain(), inputComponent5.getFloatNext());
         } else {
            inputComponent6.apply(1);
         }

         this.update();
         return true;
      } else {
         return false;
      }
   }

   public boolean matches(float f, float g) {
      InputComponent6 inputComponent6 = InputComponent6.KK;
      inputComponent6.KR.apply(this.Mq, this.LU.getInt());
      if (!inputComponent6.KR.matches(this.Mq, true)) {
         return false;
      }

      if (this.compute(inputComponent6) instanceof InputComponent14 inputComponent14) {
         inputComponent14.apply(f, g);
         this.apply(inputComponent14);
         inputComponent6.apply(inputComponent14);
         inputComponent6.applyMain(!this.flag);
         if (this.LV == InputComponent8.Mode3.LD) {
            inputComponent6.apply(f, g);
         } else {
            inputComponent6.apply(1);
         }

         this.update();
         return true;
      } else {
         return false;
      }
   }

   public InputComponent19 compute(InputComponent6 arg) {
      InputComponent19 inputComponent19 = arg.getAlt();
      return inputComponent19 instanceof InputComponent14 && arg.KR.matchesExtra(this.Mq) ? inputComponent19 : new InputComponent14();
   }

   public void apply(InputComponent14 arg) {
      arg.compute(Math.max(this.LW, this.LX) / 37.5F);
      arg.computeAlt(3.0F);
      switch (this.LV) {
         case LE:
            arg.applyNext(true);
            arg.applyCore(true);
            break;
         case LD:
            arg.applyAux(true);
         case LC:
      }
   }

   public void update() {
      if (this.Mx != null) {
         this.Mx.accept(new float[]{InputComponent6.KK.getFloat(), InputComponent6.KK.getFloatMain()});
      }

      if (this.Mw != null) {
         this.Mw.run();
      }
   }
}
