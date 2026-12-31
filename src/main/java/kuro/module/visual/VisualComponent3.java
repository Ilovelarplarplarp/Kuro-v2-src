package kuro.module.visual;

import org.lwjgl.opengl.GL33;

public class VisualComponent3 {
   public int Fh;
   public int count = 0;

   public VisualComponent3 compute(int i) {
      this.Fh = i;
      return this;
   }

   public VisualComponent3 compute(int i, long l) {
      GL33.glEnableVertexAttribArray(this.count);
      GL33.glVertexAttribPointer(this.count, i, 5126, false, this.Fh, l);
      GL33.glVertexAttribDivisor(this.count, 1);
      this.count++;
      return this;
   }

   public VisualComponent3 computeAlt(int i, long l) {
      GL33.glEnableVertexAttribArray(this.count);
      GL33.glVertexAttribIPointer(this.count, i, 5124, this.Fh, l);
      GL33.glVertexAttribDivisor(this.count, 1);
      this.count++;
      return this;
   }

   public VisualComponent3 compute(long l) {
      for (int num = 0; num < 4; num++) {
         GL33.glEnableVertexAttribArray(this.count);
         GL33.glVertexAttribPointer(this.count, 4, 5126, false, this.Fh, l + num * 16L);
         GL33.glVertexAttribDivisor(this.count, 1);
         this.count++;
      }

      return this;
   }
}
