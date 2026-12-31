package kuro.module.visual;

import org.joml.Matrix4f;
import org.lwjgl.opengl.GL33;

public class VisualComponent11 extends VisualComponent17 {
   public VisualComponent11() {
      super("gl/2d/image/rounded_image.frag", "gl/2d/image/rounded_image.vert");
   }

   public void apply(Matrix4f matrix4f, int i, float f, float g, float h, float j, float k, float l, float m) {
      this.apply(matrix4f, i, f, g, h, j, 0.0F, 0.0F, 1.0F, 1.0F, k, l, m);
   }

   public void apply(Matrix4f matrix4f, int i, float f, float g, float h, float j, float k, float l, float m, float n, float o, float p, float q) {
      if (i > 0 && !(p <= 0.001F) && this.Hq != -1) {
         GL33.glUseProgram(this.Hq);
         VisualComponent19.apply(this.Hq, "modelMat", matrix4f);
         VisualComponent19.apply(this.Hq, "rect", f, g, h, j);
         VisualComponent19.apply(this.Hq, "radius", o, o, o, o);
         VisualComponent19.apply(this.Hq, "uvRect", k, l, m, n);
         VisualComponent19.apply(this.Hq, "z", q);
         VisualComponent19.apply(this.Hq, "uAlpha", p);
         VisualComponent19.apply(this.Hq, "Sampler0", i);
         GL33.glBindVertexArray(this.Hp);
         GL33.glDrawArrays(5, 0, 4);
         GL33.glBindVertexArray(0);
         GL33.glUseProgram(0);
      }
   }
}
