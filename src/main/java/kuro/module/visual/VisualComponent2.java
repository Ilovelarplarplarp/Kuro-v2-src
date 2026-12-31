package kuro.module.visual;

import org.joml.Matrix4f;
import org.lwjgl.opengl.GL33;

public class VisualComponent2 extends VisualComponent13 {
   public VisualComponent2() {
      super("gl/2d/shapes/rounded_rect.frag", "gl/2d/shapes/rounded_rect.vert", 116);
      new VisualComponent3().compute(116).compute(0L).compute(4, 64L).compute(4, 80L).computeAlt(4, 96L).compute(1, 112L);
   }

   public void apply(Matrix4f matrix4f, float f, float g, float h, float i, float j, int k, float l) {
      this.apply(matrix4f, f, g, h, i, j, j, j, j, k, k, k, k, l);
   }

   public void apply(Matrix4f matrix4f, float f, float g, float h, float i, float j, float k, float l, float m, int n, float o) {
      this.apply(matrix4f, f, g, h, i, j, k, l, m, n, n, n, n, o);
   }

   public void apply(Matrix4f matrix4f, float f, float g, float h, float i, float j, float k, float l, float m, int n, int o, int p, int q, float r) {
      this.update();
      int num = this.Hf.position();
      matrix4f.get(num, this.Hf);
      this.Hf.putFloat(num + 64, f);
      this.Hf.putFloat(num + 68, g);
      this.Hf.putFloat(num + 72, h);
      this.Hf.putFloat(num + 76, i);
      this.Hf.putFloat(num + 80, j);
      this.Hf.putFloat(num + 84, k);
      this.Hf.putFloat(num + 88, l);
      this.Hf.putFloat(num + 92, m);
      this.Hf.putInt(num + 96, n);
      this.Hf.putInt(num + 100, o);
      this.Hf.putInt(num + 104, p);
      this.Hf.putInt(num + 108, q);
      this.Hf.putFloat(num + 112, r);
      this.Hf.position(num + 116);
      this.count++;
   }

   @Override
   public void flush() {
      if (this.count != 0) {
         GL33.glUseProgram(this.Hq);
         GL33.glBindVertexArray(this.Hp);
         GL33.glDrawArraysInstanced(5, 0, 4, this.getIntAlt());
         GL33.glBindVertexArray(0);
         GL33.glUseProgram(0);
      }
   }
}
