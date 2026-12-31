package kuro.ui.screen;

import java.nio.ByteBuffer;
import org.lwjgl.opengl.GL33C;
import org.lwjgl.system.MemoryStack;

public final class ScreenComponent13 {
   public int GT;
   public int Fl;
   public int GV;
   public int GX;
   public int acG;
   public long acH;
   public long acI;
   public int GY;
   public int acJ;
   public int acK;
   public int acL;
   public int acM;
   public final int[] acN = new int[4];
   public final int[] acO = new int[4];
   public boolean Gn;
   public boolean acP;
   public boolean DZ;
   public boolean acQ;
   public boolean acR;
   public int acS;
   public int acT;
   public int acU;
   public int acV;
   public int acW;
   public int acX;
   public int acY;
   public int GB;
   public final boolean[] acZ = new boolean[4];
   public int GC;
   public int GD;
   public int GE;
   public int GF;
   public int GG;
   public int ada;
   public int adb;
   public int adc;
   public int GM;
   public int GN;
   public int GO;
   public final float[] add = new float[4];

   public static ScreenComponent13 get() {
      ScreenComponent13 screenComponent13 = new ScreenComponent13();
      screenComponent13.GT = GL33C.glGetInteger(35725);
      screenComponent13.Fl = GL33C.glGetInteger(34229);
      screenComponent13.GV = GL33C.glGetInteger(34964);
      screenComponent13.GX = GL33C.glGetInteger(35368);
      screenComponent13.acG = GL33C.glGetIntegeri(35368, 0);
      screenComponent13.acH = GL33C.glGetInteger64i(35369, 0);
      screenComponent13.acI = GL33C.glGetInteger64i(35370, 0);
      screenComponent13.GY = GL33C.glGetInteger(34016);
      GL33C.glActiveTexture(33984);
      screenComponent13.acJ = GL33C.glGetInteger(32873);
      screenComponent13.acK = GL33C.glGetInteger(35097);
      GL33C.glActiveTexture(screenComponent13.GY);
      screenComponent13.acL = GL33C.glGetInteger(36006);
      screenComponent13.acM = GL33C.glGetInteger(36010);
      GL33C.glGetIntegerv(2978, screenComponent13.acN);
      GL33C.glGetIntegerv(3088, screenComponent13.acO);
      screenComponent13.Gn = GL33C.glIsEnabled(3042);
      screenComponent13.acP = GL33C.glIsEnabled(2884);
      screenComponent13.DZ = GL33C.glIsEnabled(2929);
      screenComponent13.acQ = GL33C.glIsEnabled(3089);
      screenComponent13.acR = GL33C.glIsEnabled(2960);
      screenComponent13.acS = GL33C.glGetInteger(32969);
      screenComponent13.acT = GL33C.glGetInteger(32968);
      screenComponent13.acU = GL33C.glGetInteger(32971);
      screenComponent13.acV = GL33C.glGetInteger(32970);
      screenComponent13.acW = GL33C.glGetInteger(32777);
      screenComponent13.acX = GL33C.glGetInteger(34877);
      screenComponent13.acY = GL33C.glGetInteger(2885);
      screenComponent13.GB = GL33C.glGetInteger(2886);
      MemoryStack memoryStack = MemoryStack.stackPush();

      try {
         ByteBuffer byteBuffer = memoryStack.malloc(4);
         GL33C.glGetBooleanv(3107, byteBuffer);

         for (int num = 0; num < 4; num++) {
            screenComponent13.acZ[num] = byteBuffer.get(num) != 0;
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

      screenComponent13.GC = GL33C.glGetInteger(2962);
      screenComponent13.GD = GL33C.glGetInteger(2967);
      screenComponent13.GE = GL33C.glGetInteger(2963);
      screenComponent13.GF = GL33C.glGetInteger(2968);
      screenComponent13.GG = GL33C.glGetInteger(2964);
      screenComponent13.ada = GL33C.glGetInteger(2965);
      screenComponent13.adb = GL33C.glGetInteger(2966);
      GL33C.glGetFloatv(3106, screenComponent13.add);
      screenComponent13.adc = GL33C.glGetInteger(3317);
      screenComponent13.GM = GL33C.glGetInteger(3314);
      screenComponent13.GN = GL33C.glGetInteger(3316);
      screenComponent13.GO = GL33C.glGetInteger(3315);
      return screenComponent13;
   }

   public void update() {
      GL33C.glUseProgram(this.GT);
      GL33C.glBindVertexArray(this.Fl);
      GL33C.glBindBuffer(34962, this.GV);
      if (this.acG != 0 && this.acI != 0L) {
         GL33C.glBindBufferRange(35345, 0, this.acG, this.acH, this.acI);
      } else {
         GL33C.glBindBufferBase(35345, 0, this.acG);
      }

      GL33C.glBindBuffer(35345, this.GX);
      GL33C.glActiveTexture(33984);
      GL33C.glBindTexture(3553, this.acJ);
      GL33C.glBindSampler(0, this.acK);
      GL33C.glActiveTexture(this.GY);
      GL33C.glBindFramebuffer(36009, this.acL);
      GL33C.glBindFramebuffer(36008, this.acM);
      GL33C.glViewport(this.acN[0], this.acN[1], this.acN[2], this.acN[3]);
      GL33C.glScissor(this.acO[0], this.acO[1], this.acO[2], this.acO[3]);
      apply(3042, this.Gn);
      apply(2884, this.acP);
      apply(2929, this.DZ);
      apply(3089, this.acQ);
      apply(2960, this.acR);
      GL33C.glBlendFuncSeparate(this.acS, this.acT, this.acU, this.acV);
      GL33C.glBlendEquationSeparate(this.acW, this.acX);
      GL33C.glCullFace(this.acY);
      GL33C.glFrontFace(this.GB);
      GL33C.glColorMask(this.acZ[0], this.acZ[1], this.acZ[2], this.acZ[3]);
      GL33C.glStencilFunc(this.GC, this.GD, this.GE);
      GL33C.glStencilMask(this.GF);
      GL33C.glStencilOp(this.GG, this.ada, this.adb);
      GL33C.glClearColor(this.add[0], this.add[1], this.add[2], this.add[3]);
      GL33C.glPixelStorei(3317, this.adc);
      GL33C.glPixelStorei(3314, this.GM);
      GL33C.glPixelStorei(3316, this.GN);
      GL33C.glPixelStorei(3315, this.GO);
   }

   public static void apply(int i, boolean bl) {
      if (bl) {
         GL33C.glEnable(i);
      } else {
         GL33C.glDisable(i);
      }
   }
}
