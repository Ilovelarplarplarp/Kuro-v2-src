package kuro.module.visual;

import java.nio.ByteBuffer;
import java.util.Stack;
import net.minecraft.client.MinecraftClient;
import org.joml.Matrix4f;
import org.joml.Vector4i;
import org.lwjgl.opengl.GL33;
import org.lwjgl.system.MemoryStack;

public class VisualComponent4 {
   public static VisualComponent4 Fu;
   public static final int Fv = 7;
   public static float Fw = 0.001F;
   public static final float Fx = 0.001F;
   public final int Fy;
   public final VisualComponent2 Fz;
   public final VisualComponent6 FA;
   public final VisualComponent10 FB;
   public final VisualComponent FC;
   public final VisualComponent15 FD;
   public final VisualComponent8 FE;
   public final VisualComponent16 FF;
   public final VisualComponent14 FG;
   public final VisualComponent9 FH;
   public final VisualComponent11 FI;
   public final VisualComponent18 FJ = new VisualComponent18();
   public final Stack<Vector4i> FK = new Stack<>();
   public VisualComponent5 FL;
   public boolean FM = false;
   public boolean FN = false;

   public static float getFloat() {
      return Fw += 0.001F;
   }

   public VisualComponent4() {
      this.Fz = new VisualComponent2();
      this.FA = new VisualComponent6();
      this.FB = new VisualComponent10();
      this.FC = new VisualComponent();
      this.FD = new VisualComponent15();
      this.FE = new VisualComponent8();
      this.FF = new VisualComponent16();
      this.FG = new VisualComponent14();
      this.FH = new VisualComponent9();
      this.FI = new VisualComponent11();
      this.Fy = GL33.glGenBuffers();
      GL33.glBindBuffer(35345, this.Fy);
      GL33.glBufferData(35345, 64L, 35048);
      GL33.glBindBufferBase(35345, 7, this.Fy);
      GL33.glBindBuffer(35345, 0);
   }

   public static VisualComponent4 getNext() {
      if (Fu == null) {
         Fu = new VisualComponent4();
      }

      return Fu;
   }

   public VisualComponent18 getAlt() {
      return this.FJ;
   }

   public void updateNext() {
      this.Fz.updateNext();
      this.FA.updateNext();
      this.FB.updateNext();
      this.FC.updateNext();
      this.FD.updateNext();
      this.FE.updateNext();
      this.FF.updateNext();
      this.FG.updateNext();
      this.FH.update();
      this.FI.updateNext();
      if (this.Fy != 0) {
         GL33.glDeleteBuffers(this.Fy);
      }
   }

   public void updateAlt() {
      MinecraftClient minecraftClient = MinecraftClient.getInstance();
      if (minecraftClient != null && minecraftClient.getWindow() != null) {
         int num = minecraftClient.getWindow().getFramebufferWidth();
         int num2 = minecraftClient.getWindow().getFramebufferHeight();
         if (num > 0 && num2 > 0) {
            VisualComponent18 visualComponent18 = VisualComponent18.get();
            if (visualComponent18.Ft == -1) {
               this.FN = false;
            } else {
               this.FJ.Ft = this.FH.computeInt(visualComponent18, num, num2, 3, 1.0F);
               this.FN = false;
            }
         }
      }
   }

   public void update() {
      this.FN = true;
   }

   public boolean check() {
      return this.FN;
   }

   public void apply(Matrix4f matrix4f) {
      if (this.FM) {
         this.flush();
      } else {
         this.FL = new VisualComponent5();
         this.FM = true;
      }

      MinecraftClient minecraftClient = MinecraftClient.getInstance();
      if (minecraftClient != null && minecraftClient.getWindow() != null) {
         GL33.glBindFramebuffer(36160, 0);
         GL33.glViewport(0, 0, minecraftClient.getWindow().getFramebufferWidth(), minecraftClient.getWindow().getFramebufferHeight());
      }

      GL33.glBindSampler(0, 0);
      GL33.glBindSampler(8, 0);
      GL33.glBindSampler(9, 0);
      this.applyAlt(matrix4f);
      Fw = 0.0F;
      GL33.glDisable(2884);
      GL33.glEnable(3042);
      GL33.glBlendFuncSeparate(770, 771, 1, 771);
      GL33.glDisable(2929);
      GL33.glDepthMask(false);
      GL33.glDisable(3089);
      GL33.glColorMask(true, true, true, true);
   }

   public void applyAlt(Matrix4f matrix4f) {
      MemoryStack memoryStack = MemoryStack.stackPush();

      try {
         ByteBuffer byteBuffer = memoryStack.malloc(64);
         matrix4f.get(byteBuffer);
         GL33.glBindBuffer(35345, this.Fy);
         GL33.glBufferSubData(35345, 0L, byteBuffer);
         GL33.glBindBufferBase(35345, 7, this.Fy);
         GL33.glBindBuffer(35345, 0);
      } catch (Throwable err) {
         if (memoryStack != null) {
            try {
               memoryStack.close();
            } catch (Throwable err2) {
               err.addSuppressed(err2);
            }
         }

         throw err;
      }

      if (memoryStack != null) {
         memoryStack.close();
      }
   }

   public void updateMain() {
      if (this.FM) {
         this.flush();
         if (!this.FK.isEmpty()) {
            this.FK.clear();
            GL33.glDisable(3089);
         }

         GL33.glBindVertexArray(0);
         GL33.glUseProgram(0);
         GL33.glBindBuffer(34962, 0);
         GL33.glBindBuffer(35345, 0);
         GL33.glBindTexture(3553, 0);
         if (this.FL != null) {
            this.FL.update();
            this.FL = null;
         }

         this.FM = false;
      }
   }

   public void flush() {
      this.FB.flush();
      this.Fz.flush();
      if (this.FJ.Ft > 0) {
         this.FD.apply(this.FJ.Ft);
      } else {
         this.FD.flush();
      }

      this.FE.flush();
      this.FF.flush();
      this.FG.flush();
      this.FA.flush();
      this.FC.flush();
   }

   public void apply(Matrix4f matrix4f, float f, float g, float h, float i, float j, int k) {
      this.Fz.apply(matrix4f, f, g, h, i, j, k, getFloat());
   }

   public void apply(Matrix4f matrix4f, float f, float g, float h, float i, float j, float k, float l, float m, int n) {
      this.Fz.apply(matrix4f, f, g, h, i, j, k, l, m, n, getFloat());
   }

   public void apply(Matrix4f matrix4f, float f, float g, float h, float i, float j, float k, float l, float m, int n, int o, int p, int q) {
      this.Fz.apply(matrix4f, f, g, h, i, j, k, l, m, n, o, p, q, getFloat());
   }

   public void apply(Matrix4f matrix4f, float f, float g, float h, float i, float j, int k, float l) {
      this.FD.apply(matrix4f, f, g, h, i, j, j, j, j, k, l, getFloat());
   }

   public void apply(Matrix4f matrix4f, float f, float g, float h, float i, float j) {
      this.FE.apply(matrix4f, f, g, h, i, j, getFloat());
   }

   public void apply(Matrix4f matrix4f, float f, float g, float h, float i) {
      this.FF.apply(matrix4f, f, g, h, i, getFloat());
   }

   public void apply(Matrix4f matrix4f, float f, float g, float h, float i, float j, float k, float l) {
      this.FG.apply(matrix4f, f, g, h, i, j, k, l, getFloat());
   }

   public void apply(Matrix4f matrix4f, float f, float g, float h, float i, float j, float k, int l) {
      this.FA.apply(matrix4f, f, g, h, i, j, k, l, getFloat());
   }

   public void applyAlt(Matrix4f matrix4f, float f, float g, float h, float i, float j, float k, int l) {
      this.FB.apply(matrix4f, f, g, h, i, j, k, l, getFloat());
   }

   public void apply(Matrix4f matrix4f, int i, float f, float g, float h, float j, float k, float l) {
      this.flush();
      this.FI.apply(matrix4f, i, f, g, h, j, k, l, getFloat());
   }

   public void apply(Matrix4f matrix4f, int i, float f, float g, float h, float j, float k, float l, float m, float n, float o, float p) {
      this.flush();
      this.FI.apply(matrix4f, i, f, g, h, j, k, l, m, n, o, p, getFloat());
   }

   public void apply(Matrix4f matrix4f, String string, float f, float g, float h, int i, int j) {
      this.FC.apply(matrix4f, string, f, g, h, i, j, getFloat());
   }

   public VisualComponent get() {
      return this.FC;
   }

   public void apply(float f, float g, float h, float i) {
      this.flush();
      MinecraftClient minecraftClient = MinecraftClient.getInstance();
      if (minecraftClient != null && minecraftClient.getWindow() != null) {
         double dVal = minecraftClient.getWindow().getScaleFactor();
         int num = (int)Math.floor(f * dVal);
         int num2 = (int)Math.floor((minecraftClient.getWindow().getScaledHeight() - (g + i)) * dVal);
         int num3 = (int)Math.ceil(h * dVal);
         int num4 = (int)Math.ceil(i * dVal);
         Vector4i vector4i3 = new Vector4i(num, num2, num3, num4);
         if (!this.FK.isEmpty()) {
            vector4i3 = computeVector4i(this.FK.peek(), vector4i3);
         }

         this.FK.push(vector4i3);
         GL33.glEnable(3089);
         GL33.glScissor(vector4i3.x, vector4i3.y, vector4i3.z, vector4i3.w);
      }
   }

   public void updateSub() {
      this.flush();
      if (!this.FK.isEmpty()) {
         this.FK.pop();
         if (!this.FK.isEmpty()) {
            Vector4i vector4i3 = this.FK.peek();
            GL33.glScissor(vector4i3.x, vector4i3.y, vector4i3.z, vector4i3.w);
         } else {
            GL33.glDisable(3089);
         }
      }
   }

   public static Vector4i computeVector4i(Vector4i vector4i, Vector4i vector4i2) {
      int num = vector4i.x;
      int num2 = vector4i.y;
      int num3 = vector4i.x + vector4i.z;
      int num4 = vector4i.y + vector4i.w;
      int num5 = vector4i2.x;
      int num6 = vector4i2.y;
      int num7 = vector4i2.x + vector4i2.z;
      int num8 = vector4i2.y + vector4i2.w;
      int num9 = Math.max(num, num5);
      int num10 = Math.max(num2, num6);
      int num11 = Math.min(num3, num7);
      int num12 = Math.min(num4, num8);
      int num13 = Math.max(0, num11 - num9);
      int num14 = Math.max(0, num12 - num10);
      return new Vector4i(num9, num10, num13, num14);
   }
}
