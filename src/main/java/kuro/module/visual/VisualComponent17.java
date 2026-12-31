package kuro.module.visual;

import org.lwjgl.opengl.GL33;

public class VisualComponent17 {
   public static final int Ho = 7;
   public final int Hp;
   public final int Hq;

   public VisualComponent17(String string, String string2) {
      this.Hq = VisualComponent12.computeInt(string, string2);
      if (this.Hq != -1) {
         int num = GL33.glGetUniformBlockIndex(this.Hq, "Camera");
         if (num != -1) {
            GL33.glUniformBlockBinding(this.Hq, num, 7);
         }
      }

      this.Hp = GL33.glGenVertexArrays();
   }

   public int getIntNext() {
      return this.Hq;
   }

   public int getInt() {
      return this.Hp;
   }

   public void updateNext() {
      if (this.Hp != 0) {
         GL33.glDeleteVertexArrays(this.Hp);
      }

      if (this.Hq != -1 && this.Hq != 0) {
         GL33.glDeleteProgram(this.Hq);
      }
   }
}
