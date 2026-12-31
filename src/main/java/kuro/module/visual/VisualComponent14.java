package kuro.module.visual;

import org.joml.Matrix4f;
import org.lwjgl.opengl.GL33;

public class VisualComponent14 extends VisualComponent13 {
   public VisualComponent14() {
      super("gl/2d/color/alpha_slider.frag", "gl/2d/color/alpha_slider.vert", 96);
      new VisualComponent3().compute(96).compute(0L).compute(4, 64L).compute(3, 80L).compute(1, 92L);
   }

   public void apply(Matrix4f matrix4f, float f, float g, float h, float i, float j, float k, float l, float m) {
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
      this.Hf.position(num + 96);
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
