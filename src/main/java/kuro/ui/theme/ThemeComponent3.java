package kuro.ui.theme;

import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWImage;
import org.lwjgl.stb.STBImage;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;

public final class ThemeComponent3 {
   public static long amf;
   public static long amg;
   public static long amh;
   public static long ami;
   public static ThemeComponent12.Mode amj = ThemeComponent12.Mode.anb;
   public static boolean Qc;

   public static void update() {
      liftedVm_0();
   }

   public static long computeLong(String string, int i, int j) {
      try (InputStream inStream = ThemeComponent3.class.getResourceAsStream("/assets/kuroplus/ui/cursors/" + string + ".png")) {
         if (inStream == null) {
            return 0L;
         }

         byte[] byteValArr = inStream.readAllBytes();
         ByteBuffer byteBuffer = MemoryUtil.memAlloc(byteValArr.length).put(byteValArr).flip();
         MemoryStack memoryStack = MemoryStack.stackPush();

         long longVal;
         label109: {
            long longVal2;
            try {
               IntBuffer intBuffer = memoryStack.mallocInt(1);
               IntBuffer intBuffer2 = memoryStack.mallocInt(1);
               IntBuffer intBuffer3 = memoryStack.mallocInt(1);
               ByteBuffer byteBuffer2 = STBImage.stbi_load_from_memory(byteBuffer, intBuffer, intBuffer2, intBuffer3, 4);
               MemoryUtil.memFree(byteBuffer);
               if (byteBuffer2 != null) {
                  GLFWImage gLFWImage = GLFWImage.malloc(memoryStack).set(intBuffer.get(0), intBuffer2.get(0), byteBuffer2);
                  long longVal3 = GLFW.glfwCreateCursor(gLFWImage, i, j);
                  STBImage.stbi_image_free(byteBuffer2);
                  longVal = longVal3;
                  break label109;
               }

               longVal2 = 0L;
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

            return longVal2;
         }

         if (memoryStack != null) {
            memoryStack.close();
         }

         return longVal;
      } catch (Exception err3) {
         return 0L;
      }
   }

   public static void apply(ThemeComponent12.Mode arg) {
      liftedVm_1(arg);
   }

   public static void liftedVm_0() {
      if (!Qc) {
         Qc = true;
         amf = GLFW.glfwCreateStandardCursor(221188);
         amg = GLFW.glfwCreateStandardCursor(221186);
         amh = computeLong("hand_grab", 13, 13);
         ami = computeLong("hand_grabbing", 13, 13);
      }
   }

   public static void liftedVm_1(ThemeComponent12.Mode arg) {
      if (arg != amj) {
         update();
         amj = arg;

         long longVal = switch (arg) {
            case anc -> amf;
            case and -> amg;
            case ane -> amh;
            case anf -> ami != 0L ? ami : amh;
            default -> 0L;
         };
         GLFW.glfwSetCursor(MinecraftClient.getInstance().getWindow().getHandle(), longVal);
      }
   }
}
