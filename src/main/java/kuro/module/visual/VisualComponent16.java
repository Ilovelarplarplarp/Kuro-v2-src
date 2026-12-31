package kuro.module.visual;

import org.joml.Matrix4f;
import org.lwjgl.opengl.GL33;

public class VisualComponent16 extends VisualComponent13 {
   public VisualComponent16() {
      super("gl/2d/color/hue_slider.frag", "gl/2d/color/hue_slider.vert", 84);
      new VisualComponent3().compute(84).compute(0L).compute(4, 64L).compute(1, 80L);
   }

   public void apply(Matrix4f matrix4f, float f, float g, float h, float i, float j) {
      this.update();
      int num = this.Hf.position();
      matrix4f.get(num, this.Hf);
      this.Hf.putFloat(num + 64, f);
      this.Hf.putFloat(num + 68, g);
      this.Hf.putFloat(num + 72, h);
      this.Hf.putFloat(num + 76, i);
      this.Hf.putFloat(num + 80, j);
      this.Hf.position(num + 84);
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
