package kuro.module.visual;

import org.joml.Matrix4f;
import org.lwjgl.opengl.GL33;

public class VisualComponent8 extends VisualComponent13 {
   public VisualComponent8() {
      super("gl/2d/color/sb_picker.frag", "gl/2d/color/sb_picker.vert", 88);
      new VisualComponent3().compute(88).compute(0L).compute(4, 64L).compute(1, 80L).compute(1, 84L);
   }

   public void apply(Matrix4f matrix4f, float f, float g, float h, float i, float j, float k) {
      this.update();
      int num = this.Hf.position();
      matrix4f.get(num, this.Hf);
      this.Hf.putFloat(num + 64, f);
      this.Hf.putFloat(num + 68, g);
      this.Hf.putFloat(num + 72, h);
      this.Hf.putFloat(num + 76, i);
      this.Hf.putFloat(num + 80, j);
      this.Hf.putFloat(num + 84, k);
      this.Hf.position(num + 88);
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
