package kuro.render.draw;

import java.nio.ByteBuffer;
import org.lwjgl.opengl.GL33C;

public class DrawComponent5 {
   public int count;
   public int xB;
   public int afh;
   public int Wn;
   public int auL;
   public final boolean auM;
   public final boolean auN;
   public boolean auO = true;

   public DrawComponent5(boolean bl, boolean bl2) {
      this.auM = bl;
      this.auN = bl2;
   }

   public boolean matches(int i, int j) {
      if (i == this.count && j == this.xB && this.afh != 0 && this.auO) {
         return false;
      }

      this.update();
      this.count = i;
      this.xB = j;
      this.Wn = GL33C.glGenTextures();
      GL33C.glBindTexture(3553, this.Wn);
      DrawComponent8.update();
      GL33C.glTexImage2D(3553, 0, 32856, i, j, 0, 6408, 5121, (ByteBuffer)null);
      int num = this.auN ? 9729 : 9728;
      GL33C.glTexParameteri(3553, 10241, num);
      GL33C.glTexParameteri(3553, 10240, num);
      GL33C.glTexParameteri(3553, 10242, 33071);
      GL33C.glTexParameteri(3553, 10243, 33071);
      this.auO = true;
      this.updateAlt();
      return true;
   }

   public void apply(int i, int j, int k) {
      if (i != this.Wn || j != this.count || k != this.xB || this.afh == 0) {
         this.update();
         this.Wn = i;
         this.count = j;
         this.xB = k;
         this.auO = false;
         this.updateAlt();
      }
   }

   public void updateAlt() {
      this.afh = GL33C.glGenFramebuffers();
      GL33C.glBindFramebuffer(36160, this.afh);
      GL33C.glFramebufferTexture2D(36160, 36064, 3553, this.Wn, 0);
      if (this.auM) {
         this.auL = GL33C.glGenRenderbuffers();
         GL33C.glBindRenderbuffer(36161, this.auL);
         GL33C.glRenderbufferStorage(36161, 35056, this.count, this.xB);
         GL33C.glFramebufferRenderbuffer(36160, 33306, 36161, this.auL);
      }

      int num = GL33C.glCheckFramebufferStatus(36160);
      if (num != 36053) {
         throw new IllegalStateException("Kuro+ framebuffer incomplete: 0x" + Integer.toHexString(num));
      }
   }

   public void updateMain() {
      GL33C.glBindFramebuffer(36160, this.afh);
      GL33C.glViewport(0, 0, this.count, this.xB);
   }

   public void updateNext() {
      this.updateMain();
      GL33C.glDisable(3089);
      GL33C.glColorMask(true, true, true, true);
      GL33C.glClearColor(0.0F, 0.0F, 0.0F, 0.0F);
      GL33C.glStencilMask(255);
      GL33C.glClearStencil(0);
      GL33C.glClear(16384 | (this.auM ? 1024 : 0));
   }

   public void update() {
      if (this.afh != 0) {
         GL33C.glDeleteFramebuffers(this.afh);
      }

      if (this.auL != 0) {
         GL33C.glDeleteRenderbuffers(this.auL);
      }

      if (this.Wn != 0 && this.auO) {
         GL33C.glDeleteTextures(this.Wn);
      }

      this.afh = this.Wn = this.auL = 0;
      this.count = this.xB = 0;
   }
}
