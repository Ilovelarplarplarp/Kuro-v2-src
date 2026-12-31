package kuro.module.visual;

import java.nio.ByteBuffer;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL33;

public abstract class VisualComponent13 extends VisualComponent17 {
   public static final float Hc = 2.0F;
   public final int Hd;
   public final int He;
   public ByteBuffer Hf;
   public int Fi;
   public int count = 0;

   public VisualComponent13(String string, String string2, int i) {
      super(string, string2);
      this.Hd = i;
      int num = Math.max(65536, i * 256);
      this.Fi = num / i;
      this.Hf = BufferUtils.createByteBuffer(num);
      this.He = GL33.glGenBuffers();
      GL33.glBindVertexArray(this.Hp);
      GL33.glBindBuffer(34962, this.He);
      GL33.glBufferData(34962, num, 35048);
   }

   public abstract void flush();

   @Override
   public void updateNext() {
      super.updateNext();
      if (this.He != 0) {
         GL33.glDeleteBuffers(this.He);
      }

      this.Hf.clear();
   }

   public void update() {
      if (this.count >= this.Fi) {
         this.updateExtra();
      }
   }

   public void updateExtra() {
      int num = (int)(this.Fi * 2.0F);
      ByteBuffer byteBuffer = BufferUtils.createByteBuffer(num * this.Hd);
      this.Hf.flip();
      byteBuffer.put(this.Hf);
      this.Hf = byteBuffer;
      this.Fi = num;
      GL33.glBindBuffer(34962, this.He);
      GL33.glBufferData(34962, (long)num * this.Hd, 35048);
   }

   public int getIntAlt() {
      if (this.count == 0) {
         this.Hf.clear();
         return 0;
      } else {
         this.Hf.flip();
         GL33.glBindBuffer(34962, this.He);
         GL33.glBufferData(34962, this.Hf.remaining(), 35040);
         GL33.glBufferSubData(34962, 0L, this.Hf);
         this.Hf.clear();
         int num = this.count;
         this.count = 0;
         return num;
      }
   }
}
