package kuro.module.visual;

import org.joml.Matrix4f;
import org.lwjgl.opengl.GL33;

public class VisualComponent15 extends VisualComponent13 {
   public static final int Hg = 108;

   public VisualComponent15() {
      super("gl/2d/glass/liquid_glass.frag", "gl/2d/glass/liquid_glass.vert", 108);
      new VisualComponent3().compute(108).compute(0L).compute(4, 64L).compute(4, 80L).computeAlt(1, 96L).compute(1, 100L).compute(1, 104L);
   }

   public void apply(Matrix4f matrix4f, float f, float g, float h, float i, float j, float k, float l, float m, int n, float o, float p) {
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
      this.Hf.putFloat(num + 100, o);
      this.Hf.putFloat(num + 104, p);
      this.Hf.position(num + 108);
      this.count++;
   }

   public void apply(int i) {
      if (this.count == 0) {
         this.Hf.clear();
      } else if (i <= 0) {
         this.count = 0;
         this.Hf.clear();
         VisualComponent4.getNext().update();
      } else {
         VisualComponent4.getNext().update();
         GL33.glUseProgram(this.Hq);
         VisualComponent19.apply(this.Hq, "blurTex", i);
         GL33.glBindVertexArray(this.Hp);
         GL33.glDrawArraysInstanced(5, 0, 4, this.getIntAlt());
         GL33.glBindVertexArray(0);
         GL33.glUseProgram(0);
      }
   }

   @Override
   public void flush() {
      this.apply(0);
   }
}
