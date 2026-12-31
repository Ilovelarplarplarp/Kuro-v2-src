package kuro.ui.menu;

import java.nio.ByteBuffer;
import kuro.render.draw.DrawComponent8;
import kuro.render.draw.DrawComponent9;
import org.lwjgl.opengl.GL33C;

public final class MenuComponent9 {
   public static int Wn;
   public static int Wo;
   public static int Wp;
   public static int Wq = -1;
   public static long Wr = -1L;

   public static void apply(int i, int j) {
      DrawComponent8 drawComponent8 = new DrawComponent8().get();

      try {
         if (Wn == 0 || i != Wo || j != Wp) {
            if (Wq >= 0) {
               DrawComponent9.apply(Wq);
               Wq = -1;
            }

            if (Wn != 0) {
               GL33C.glDeleteTextures(Wn);
            }

            Wn = GL33C.glGenTextures();
            GL33C.glActiveTexture(33984);
            GL33C.glBindTexture(3553, Wn);
            GL33C.glTexImage2D(3553, 0, 32856, i, j, 0, 6408, 5121, (ByteBuffer)null);
            GL33C.glTexParameteri(3553, 10241, 9729);
            GL33C.glTexParameteri(3553, 10240, 9729);
            GL33C.glTexParameteri(3553, 10242, 33071);
            GL33C.glTexParameteri(3553, 10243, 33071);
            Wo = i;
            Wp = j;
         }

         GL33C.glBindFramebuffer(36008, 0);
         GL33C.glActiveTexture(33984);
         GL33C.glBindTexture(3553, Wn);
         GL33C.glCopyTexSubImage2D(3553, 0, 0, 0, 0, 0, Wo, Wp);
         Wr = System.nanoTime();
      } finally {
         drawComponent8.updateAlt();
      }
   }

   public static double getDouble() {
      return Wr < 0L ? Double.MAX_VALUE : (System.nanoTime() - Wr) / 1000000.0;
   }

   public static int getInt() {
      if (Wn == 0) {
         return -1;
      }

      if (Wq < 0) {
         Wq = DrawComponent9.computeInt(Wn, Wo, Wp, true);
      }

      return Wq;
   }
}
