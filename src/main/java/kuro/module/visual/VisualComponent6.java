package kuro.module.visual;

import org.joml.Matrix4f;
import org.lwjgl.opengl.GL33;

public class VisualComponent6 extends VisualComponent13 {
   public VisualComponent6() {
      super("gl/2d/shapes/rounded_outline.frag", "gl/2d/shapes/rounded_outline.vert", 120);
      new VisualComponent3().compute(120).compute(0L).compute(4, 64L).compute(4, 80L).computeAlt(4, 96L).compute(1, 112L).compute(1, 116L);
   }

   public void apply(Matrix4f matrix4f, float f, float g, float h, float i, float j, float k, int l, float m) {
      this.update();
      int num = this.Hf.position();
      matrix4f.get(num, this.Hf);
      this.Hf.putFloat(num + 64, f);
      this.Hf.putFloat(num + 68, g);
      this.Hf.putFloat(num + 72, h);
      this.Hf.putFloat(num + 76, i);
      this.Hf.putFloat(num + 80, j);
      this.Hf.putFloat(num + 84, j);
      this.Hf.putFloat(num + 88, j);
      this.Hf.putFloat(num + 92, j);
      this.Hf.putInt(num + 96, l);
      this.Hf.putInt(num + 100, l);
      this.Hf.putInt(num + 104, l);
      this.Hf.putInt(num + 108, l);
      this.Hf.putFloat(num + 112, m);
      this.Hf.putFloat(num + 116, k);
      this.Hf.position(num + 120);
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
