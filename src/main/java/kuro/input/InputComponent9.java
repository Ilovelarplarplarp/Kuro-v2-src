package kuro.input;

import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;

public class InputComponent9 {
   public static final MinecraftClient Jb = MinecraftClient.getInstance();
   public float Jc;
   public float Jd;
   public float Je;
   public float Jf;
   public float Jg;
   public float Jh;
   public float Ji;
   public float Jj;
   public float Jk;
   public boolean flag;
   public boolean Jl;

   public void updateMain() {
      this.flag = false;
      this.Jl = false;
   }

   public void update() {
      if (Jb.player == null) {
         this.flag = false;
      } else {
         float fVal = Jb.player.getYaw();
         float fVal2 = Jb.player.getPitch();
         float fVal3 = InputComponent11.getFloatAux();
         float fVal4 = InputComponent11.getFloatSub();
         if (this.flag) {
            this.Jg = Math.abs(MathHelper.wrapDegrees(fVal - this.Jc));
            this.Jh = Math.abs(fVal2 - this.Jd);
            this.Ji = Math.abs(MathHelper.wrapDegrees(fVal3 - this.Je));
            this.Jj = Math.abs(fVal4 - this.Jf);
         } else {
            this.Jg = this.Jh = Float.MAX_VALUE;
            this.Ji = this.Jj = Float.MAX_VALUE;
         }

         this.Jc = fVal;
         this.Jd = fVal2;
         this.Je = fVal3;
         this.Jf = fVal4;
         this.flag = true;
      }
   }

   public boolean matchesNext(float f) {
      if (!this.flag) {
         return false;
      }

      boolean flag2 = InputComponent11.checkAlt();
      float fVal = flag2 ? this.Ji : this.Jg;
      float fVal2 = flag2 ? this.Jj : this.Jh;
      return fVal < f && fVal2 < f;
   }

   public boolean matchesAlt(float f) {
      if (!this.flag) {
         return false;
      }

      float fVal = this.getFloat();
      return fVal < f ? true : !this.Jl || Math.abs(fVal - this.Jk) >= 0.001F;
   }

   public boolean matches(float f) {
      return this.matchesAlt(f);
   }

   public void updateAlt() {
      if (this.flag) {
         this.Jk = this.getFloat();
         this.Jl = true;
      }
   }

   public void updateNext() {
      this.updateAlt();
   }

   public float getFloat() {
      return InputComponent11.checkAlt() ? this.Jj : this.Jh;
   }
}
