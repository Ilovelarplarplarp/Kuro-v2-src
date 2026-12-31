package kuro.module.visual;

import java.util.Arrays;
import org.lwjgl.opengl.GL33;

public class VisualComponent5 implements AutoCloseable {
   public static final int[] Gm = new int[]{0, 8, 9};
   public final boolean Gn;
   public final boolean Go;
   public final boolean Gp;
   public final boolean Gq;
   public final boolean Gr;
   public final int Gs;
   public final int Gt;
   public final int Gu;
   public final int Gv;
   public final int Gw;
   public final int Gx;
   public final int Gy;
   public final boolean Gz;
   public final int GA;
   public final int GB;
   public final int GC;
   public final int GD;
   public final int GE;
   public final int GF;
   public final int GG;
   public final int GH;
   public final int GI;
   public final boolean[] GJ = new boolean[4];
   public final int[] GK = new int[4];
   public final int GL;
   public final int GM;
   public final int GN;
   public final int GO;
   public final int GP;
   public final int GQ;
   public final int[] GR = new int[4];
   public final int GS;
   public final int GT;
   public final int GU;
   public final int GV;
   public final int GW;
   public final int GX;
   public final int GY;
   public final int[] GZ;
   public final int[] Ha;
   public final int[] Hb;

   public VisualComponent5() {
      this.Gn = GL33.glIsEnabled(3042);
      this.Go = GL33.glIsEnabled(2929);
      this.Gp = GL33.glIsEnabled(2884);
      this.Gq = GL33.glIsEnabled(3089);
      this.Gr = GL33.glIsEnabled(2960);
      this.Gs = GL33.glGetInteger(32969);
      this.Gt = GL33.glGetInteger(32968);
      this.Gu = GL33.glGetInteger(32971);
      this.Gv = GL33.glGetInteger(32970);
      this.Gw = GL33.glGetInteger(32777);
      this.Gx = GL33.glGetInteger(34877);
      this.Gy = GL33.glGetInteger(2932);
      this.Gz = GL33.glGetBoolean(2930);
      this.GA = GL33.glGetInteger(2885);
      this.GB = GL33.glGetInteger(2886);
      this.GC = GL33.glGetInteger(2962);
      this.GD = GL33.glGetInteger(2967);
      this.GE = GL33.glGetInteger(2963);
      this.GF = GL33.glGetInteger(2968);
      this.GG = GL33.glGetInteger(2964);
      this.GH = GL33.glGetInteger(2965);
      this.GI = GL33.glGetInteger(2966);
      int[] numArr = new int[4];
      GL33.glGetIntegerv(3107, numArr);

      for (int num = 0; num < 4; num++) {
         this.GJ[num] = numArr[num] != 0;
      }

      GL33.glGetIntegerv(3088, this.GK);
      this.GL = GL33.glGetInteger(3317);
      this.GM = GL33.glGetInteger(3314);
      this.GN = GL33.glGetInteger(3316);
      this.GO = GL33.glGetInteger(3315);
      this.GP = GL33.glGetInteger(35055);
      GL33.glGetIntegerv(2978, this.GR);
      this.GS = GL33.glGetInteger(36006);
      this.GT = GL33.glGetInteger(35725);
      this.GU = GL33.glGetInteger(34229);
      this.GV = GL33.glGetInteger(34964);
      this.GW = GL33.glGetInteger(34965);
      this.GX = GL33.glGetInteger(35368);
      this.GY = GL33.glGetInteger(34016);
      int num2 = this.GY - 33984;
      int[] numArr2 = new int[1 + Gm.length];
      numArr2[0] = num2;
      int num3 = 1;

      for (int num4 : Gm) {
         if (num4 != num2) {
            numArr2[num3++] = num4;
         }
      }

      this.GZ = Arrays.copyOf(numArr2, num3);
      this.Ha = new int[num3];
      this.Hb = new int[num3];
      this.GQ = GL33.glGetIntegeri(35368, 7);

      for (int num5 = 0; num5 < num3; num5++) {
         GL33.glActiveTexture(33984 + this.GZ[num5]);
         this.Ha[num5] = GL33.glGetInteger(32873);
         this.Hb[num5] = GL33.glGetIntegeri(35097, this.GZ[num5]);
      }

      GL33.glActiveTexture(this.GY);
   }

   public void update() {
      apply(3042, this.Gn);
      apply(2929, this.Go);
      apply(2884, this.Gp);
      apply(2960, this.Gr);
      GL33.glScissor(this.GK[0], this.GK[1], this.GK[2], this.GK[3]);
      apply(3089, this.Gq);
      GL33.glBlendFuncSeparate(this.Gs, this.Gt, this.Gu, this.Gv);
      GL33.glBlendEquationSeparate(this.Gw, this.Gx);
      GL33.glDepthFunc(this.Gy);
      GL33.glDepthMask(this.Gz);
      GL33.glCullFace(this.GA);
      GL33.glFrontFace(this.GB);
      GL33.glStencilFunc(this.GC, this.GD, this.GE);
      GL33.glStencilMask(this.GF);
      GL33.glStencilOp(this.GG, this.GH, this.GI);
      GL33.glColorMask(this.GJ[0], this.GJ[1], this.GJ[2], this.GJ[3]);
      GL33.glPixelStorei(3317, this.GL);
      GL33.glPixelStorei(3314, this.GM);
      GL33.glPixelStorei(3316, this.GN);
      GL33.glPixelStorei(3315, this.GO);
      GL33.glBindBuffer(35052, this.GP);
      GL33.glViewport(this.GR[0], this.GR[1], this.GR[2], this.GR[3]);
      GL33.glBindFramebuffer(36160, this.GS);
      GL33.glUseProgram(this.GT);
      GL33.glBindVertexArray(0);
      GL33.glBindBuffer(34962, this.GV);
      GL33.glBindBuffer(34963, this.GW);
      GL33.glBindBuffer(35345, this.GX);
      GL33.glBindBufferBase(35345, 7, this.GQ);
      GL33.glBindVertexArray(this.GU);

      for (int num = 0; num < this.GZ.length; num++) {
         GL33.glActiveTexture(33984 + this.GZ[num]);
         GL33.glBindTexture(3553, this.Ha[num]);
         GL33.glBindSampler(this.GZ[num], this.Hb[num]);
      }

      GL33.glActiveTexture(this.GY);
   }

   public static void apply(int i, boolean bl) {
      if (bl) {
         GL33.glEnable(i);
      } else {
         GL33.glDisable(i);
      }
   }

   @Override
   public void close() {
      this.update();
   }
}
