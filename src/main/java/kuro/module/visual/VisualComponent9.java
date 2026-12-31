package kuro.module.visual;

import org.lwjgl.opengl.GL33;

public class VisualComponent9 {
   public final int Fi = 8;
   public final int Fj;
   public final int Fk;
   public final int Fl;
   public final int Fm;
   public final int[] Fn = new int[8];
   public final int[] Fo = new int[8];
   public final int[] Fp = new int[8];
   public final int[] Fq = new int[8];
   public int Fr = -1;
   public int Fs = -1;

   public VisualComponent9() {
      this.Fl = GL33.glGenVertexArrays();
      this.Fj = VisualComponent12.computeInt("gl/post/kawase_down.frag", "gl/post/post.vert");
      this.Fk = VisualComponent12.computeInt("gl/post/kawase_up.frag", "gl/post/post.vert");
      this.Fm = GL33.glGenSamplers();
      GL33.glSamplerParameteri(this.Fm, 10241, 9729);
      GL33.glSamplerParameteri(this.Fm, 10240, 9729);
      GL33.glSamplerParameteri(this.Fm, 10242, 33071);
      GL33.glSamplerParameteri(this.Fm, 10243, 33071);

      for (int num = 0; num < 8; num++) {
         this.Fn[num] = GL33.glGenFramebuffers();
         this.Fo[num] = GL33.glGenTextures();
      }
   }

   public void update() {
      GL33.glDeleteVertexArrays(this.Fl);
      if (this.Fj != -1) {
         GL33.glDeleteProgram(this.Fj);
      }

      if (this.Fk != -1) {
         GL33.glDeleteProgram(this.Fk);
      }

      GL33.glDeleteSamplers(this.Fm);

      for (int num = 0; num < 8; num++) {
         GL33.glDeleteFramebuffers(this.Fn[num]);
         GL33.glDeleteTextures(this.Fo[num]);
      }
   }

   public void apply(int i, int j) {
      if (this.Fr != i || this.Fs != j) {
         this.Fr = i;
         this.Fs = j;

         for (int num = 0; num < 8; num++) {
            int num2 = Math.max(1, i >> num + 1);
            int num3 = Math.max(1, j >> num + 1);
            this.Fp[num] = num2;
            this.Fq[num] = num3;
            this.apply(this.Fn[num], this.Fo[num], num2, num3);
         }
      }
   }

   public void apply(int i, int j, int k, int l) {
      VisualComponent5 visualComponent5 = new VisualComponent5();
      GL33.glBindTexture(3553, j);
      GL33.glTexImage2D(3553, 0, 32856, k, l, 0, 6408, 5121, 0L);
      GL33.glTexParameteri(3553, 10241, 9729);
      GL33.glTexParameteri(3553, 10240, 9729);
      GL33.glTexParameteri(3553, 10242, 33071);
      GL33.glTexParameteri(3553, 10243, 33071);
      GL33.glTexParameteri(3553, 33085, 0);
      GL33.glBindFramebuffer(36160, i);
      GL33.glFramebufferTexture2D(36160, 36064, 3553, j, 0);
      GL33.glBindFramebuffer(36160, 0);
      GL33.glBindTexture(3553, 0);
      visualComponent5.update();
   }

   public int computeInt(VisualComponent18 arg, int i, int j, int k, float f) {
      if (arg != null && arg.Ft > 0 && this.Fj != -1 && this.Fk != -1) {
         VisualComponent5 visualComponent5 = new VisualComponent5();
         this.apply(i, j);
         k = Math.min(k, 8);
         GL33.glDisable(2929);
         GL33.glDisable(3042);
         GL33.glBindVertexArray(this.Fl);
         GL33.glBindSampler(8, this.Fm);
         GL33.glBindSampler(9, this.Fm);
         GL33.glUseProgram(this.Fj);
         VisualComponent19.applyAlt(this.Fj, "tex", 8);

         for (int num = 0; num < k; num++) {
            GL33.glBindFramebuffer(36160, this.Fn[num]);
            GL33.glViewport(0, 0, this.Fp[num], this.Fq[num]);
            int num2 = num == 0 ? arg.Ft : this.Fo[num - 1];
            GL33.glActiveTexture(33992);
            GL33.glBindTexture(3553, num2);
            VisualComponent19.apply(this.Fj, "offset", (num + 0.5F) * f);
            GL33.glDrawArrays(4, 0, 3);
         }

         GL33.glUseProgram(this.Fk);
         VisualComponent19.applyAlt(this.Fk, "tex", 9);

         for (int num3 = k - 2; num3 >= 0; num3--) {
            GL33.glBindFramebuffer(36160, this.Fn[num3]);
            GL33.glViewport(0, 0, this.Fp[num3], this.Fq[num3]);
            GL33.glActiveTexture(33993);
            GL33.glBindTexture(3553, this.Fo[num3 + 1]);
            VisualComponent19.apply(this.Fk, "offset", (num3 + 0.5F) * f);
            GL33.glDrawArrays(4, 0, 3);
         }

         GL33.glBindSampler(8, 0);
         GL33.glBindSampler(9, 0);
         visualComponent5.update();
         return this.Fo[0];
      } else {
         return -1;
      }
   }
}
