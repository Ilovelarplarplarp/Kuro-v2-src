package kuro.module.visual;

import java.nio.FloatBuffer;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;
import org.lwjgl.system.MemoryStack;

public final class VisualComponent19 {
   public static final Map<String, Integer> Gl = new ConcurrentHashMap<>();

   public static int computeInt(int i, String string) {
      String str = i + ":" + string;
      return Gl.computeIfAbsent(str, string2 -> GL20.glGetUniformLocation(i, string));
   }

   public static void applyAlt(int i, String string, int j) {
      GL20.glUniform1i(computeInt(i, string), j);
   }

   public static void apply(int i, String string, int j) {
      GL20.glActiveTexture(33984);
      GL20.glBindTexture(3553, j);
      applyAlt(i, string, 0);
   }

   public static void applyNext(int i, String string, int j) {
      GL30.glUniform1ui(computeInt(i, string), j);
   }

   public static void apply(int i, String string, int j, int k) {
      GL20.glUniform2i(computeInt(i, string), j, k);
   }

   public static void apply(int i, String string, float f) {
      GL20.glUniform1f(computeInt(i, string), f);
   }

   public static void apply(int i, String string, float f, float g) {
      GL20.glUniform2f(computeInt(i, string), f, g);
   }

   public static void apply(int i, String string, float f, float g, float h) {
      GL20.glUniform3f(computeInt(i, string), f, g, h);
   }

   public static void apply(int i, String string, int j, int k, int l) {
      GL20.glUniform3i(computeInt(i, string), j, k, l);
   }

   public static void apply(int i, String string, float f, float g, float h, float j) {
      GL20.glUniform4f(computeInt(i, string), f, g, h, j);
   }

   public static void apply(int i, String string, Matrix4f matrix4f) {
      MemoryStack memoryStack = MemoryStack.stackPush();

      try {
         FloatBuffer floatBuffer = memoryStack.mallocFloat(16);
         matrix4f.get(floatBuffer);
         GL20.glUniformMatrix4fv(computeInt(i, string), false, floatBuffer);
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
}
