package kuro.render.draw;

import java.nio.ByteBuffer;
import org.lwjgl.opengl.GL33C;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;

public final class DrawComponent8 {
   public int GT;
   public int Fl;
   public int GV;
   public int ath;
   public int ati;
   public int atj;
   public int acK;
   public int Fy;
   public int acG;
   public int acL;
   public int acM;
   public long acH;
   public long acI;
   public boolean Gn;
   public boolean DZ;
   public boolean acP;
   public boolean acR;
   public boolean acQ;
   public int acS;
   public int acT;
   public int acU;
   public int acV;
   public int acW;
   public int acX;
   public int acY;
   public int GB;
   public int Gy;
   public boolean Gz;
   public int atk;
   public int atl;
   public final float[] atm = new float[4];
   public int GC;
   public int GD;
   public int GE;
   public int GF;
   public int GG;
   public int ada;
   public int adb;
   public final int[] atn = new int[4];
   public final int[] ato = new int[4];
   public final boolean[] atp = new boolean[4];
   public int adc;
   public int atq;
   public int atr;
   public int GO;
   public int ats;
   public int att;

   public DrawComponent8 get() {
      this.GT = GL33C.glGetInteger(35725);
      this.Fl = GL33C.glGetInteger(34229);
      this.GV = GL33C.glGetInteger(34964);
      this.ath = GL33C.glGetInteger(34016);
      this.atj = GL33C.glGetInteger(32873);
      GL33C.glActiveTexture(33984);
      this.ati = GL33C.glGetInteger(32873);
      this.acK = GL33C.glGetInteger(35097);
      GL33C.glActiveTexture(this.ath);
      this.Fy = GL33C.glGetInteger(35368);
      this.acG = GL33C.glGetIntegeri(35368, 0);
      this.acH = GL33C.glGetInteger64i(35369, 0);
      this.acI = GL33C.glGetInteger64i(35370, 0);
      this.acL = GL33C.glGetInteger(36006);
      this.acM = GL33C.glGetInteger(36010);
      this.Gn = GL33C.glIsEnabled(3042);
      this.DZ = GL33C.glIsEnabled(2929);
      this.acP = GL33C.glIsEnabled(2884);
      this.acR = GL33C.glIsEnabled(2960);
      this.acQ = GL33C.glIsEnabled(3089);
      this.acS = GL33C.glGetInteger(32969);
      this.acT = GL33C.glGetInteger(32968);
      this.acU = GL33C.glGetInteger(32971);
      this.acV = GL33C.glGetInteger(32970);
      this.acW = GL33C.glGetInteger(32777);
      this.acX = GL33C.glGetInteger(34877);
      this.acY = GL33C.glGetInteger(2885);
      this.GB = GL33C.glGetInteger(2886);
      this.Gy = GL33C.glGetInteger(2932);
      this.Gz = GL33C.glGetBoolean(2930);
      this.GC = GL33C.glGetInteger(2962);
      this.GD = GL33C.glGetInteger(2967);
      this.GE = GL33C.glGetInteger(2963);
      this.GF = GL33C.glGetInteger(2968);
      this.GG = GL33C.glGetInteger(2964);
      this.ada = GL33C.glGetInteger(2965);
      this.adb = GL33C.glGetInteger(2966);
      this.atk = GL33C.glGetInteger(36007);
      this.atl = GL33C.glGetInteger(2961);
      GL33C.glGetFloatv(3106, this.atm);
      GL33C.glGetIntegerv(2978, this.atn);
      GL33C.glGetIntegerv(3088, this.ato);
      MemoryStack memoryStack = MemoryStack.stackPush();

      try {
         ByteBuffer byteBuffer = memoryStack.malloc(4);
         GL33C.nglGetBooleanv(3107, MemoryUtil.memAddress(byteBuffer));

         for (int num = 0; num < 4; num++) {
            this.atp[num] = byteBuffer.get(num) != 0;
         }
      } catch (Throwable err) {
         if (memoryStack != null) {
            try {
               memoryStack.close();
            } catch (Throwable err2) {
               err.addSuppressed(err2);
            }
         }

         throw err;
      }

      if (memoryStack != null) {
         memoryStack.close();
      }

      this.adc = GL33C.glGetInteger(3317);
      this.atq = GL33C.glGetInteger(3314);
      this.atr = GL33C.glGetInteger(3316);
      this.GO = GL33C.glGetInteger(3315);
      this.ats = GL33C.glGetInteger(3333);
      this.att = GL33C.glGetInteger(35055);
      return this;
   }

   public void updateAlt() {
      GL33C.glUseProgram(this.GT);
      GL33C.glBindVertexArray(this.Fl);
      GL33C.glBindBuffer(34962, this.GV);
      GL33C.glActiveTexture(33984);
      GL33C.glBindTexture(3553, this.ati);
      GL33C.glBindSampler(0, this.acK);
      GL33C.glActiveTexture(this.ath);
      GL33C.glBindTexture(3553, this.atj);
      if (this.acI > 0L) {
         GL33C.glBindBufferRange(35345, 0, this.acG, this.acH, this.acI);
      } else {
         GL33C.glBindBufferBase(35345, 0, this.acG);
      }

      GL33C.glBindBuffer(35345, this.Fy);
      GL33C.glBindFramebuffer(36009, this.acL);
      GL33C.glBindFramebuffer(36008, this.acM);
      apply(3042, this.Gn);
      apply(2929, this.DZ);
      apply(2884, this.acP);
      apply(2960, this.acR);
      apply(3089, this.acQ);
      GL33C.glBlendFuncSeparate(this.acS, this.acT, this.acU, this.acV);
      GL33C.glBlendEquationSeparate(this.acW, this.acX);
      GL33C.glCullFace(this.acY);
      GL33C.glFrontFace(this.GB);
      GL33C.glDepthFunc(this.Gy);
      GL33C.glDepthMask(this.Gz);
      GL33C.glStencilFunc(this.GC, this.GD, this.GE);
      GL33C.glStencilMask(this.GF);
      GL33C.glStencilOp(this.GG, this.ada, this.adb);
      GL33C.glBindRenderbuffer(36161, this.atk);
      GL33C.glClearStencil(this.atl);
      GL33C.glClearColor(this.atm[0], this.atm[1], this.atm[2], this.atm[3]);
      GL33C.glViewport(this.atn[0], this.atn[1], this.atn[2], this.atn[3]);
      GL33C.glScissor(this.ato[0], this.ato[1], this.ato[2], this.ato[3]);
      GL33C.glColorMask(this.atp[0], this.atp[1], this.atp[2], this.atp[3]);
      GL33C.glPixelStorei(3317, this.adc);
      GL33C.glPixelStorei(3314, this.atq);
      GL33C.glPixelStorei(3316, this.atr);
      GL33C.glPixelStorei(3315, this.GO);
      GL33C.glPixelStorei(3333, this.ats);
      GL33C.glBindBuffer(35052, this.att);
   }

   public static void update() {
      GL33C.glBindBuffer(35052, 0);
      GL33C.glPixelStorei(3317, 1);
      GL33C.glPixelStorei(3314, 0);
      GL33C.glPixelStorei(3316, 0);
      GL33C.glPixelStorei(3315, 0);
      GL33C.glPixelStorei(32878, 0);
      GL33C.glPixelStorei(32877, 0);
      GL33C.glPixelStorei(3312, 0);
      GL33C.glPixelStorei(3313, 0);
   }

   public static void apply(int i, boolean bl) {
      if (bl) {
         GL33C.glEnable(i);
      } else {
         GL33C.glDisable(i);
      }
   }
}
