package kuro.module.visual;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import javax.imageio.ImageIO;
import kuro.ProtectedClient;
import org.joml.Matrix4f;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL13;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL33;

public class VisualComponent extends VisualComponent13 {
   public final VisualComponent.Part[] FO = new VisualComponent.Part[256];
   public final Map<Integer, VisualComponent.Part> FP = new HashMap<>();
   public final Set<Integer> FQ = ConcurrentHashMap.newKeySet();
   public float FR = 1.0F;
   public float FS = 1.21F;
   public float FT = 0.96875F;
   public float FU = -0.24121F;
   public float FV = 828.0F;
   public float FW = 828.0F;
   public float FX = 8.0F;
   public int FY = 0;
   public boolean FZ = false;

   public VisualComponent() {
      super("gl/2d/font/font.frag", "gl/2d/font/font.vert", 116);
      new VisualComponent3().compute(116).compute(0L).compute(4, 64L).compute(4, 80L).computeAlt(4, 96L).compute(1, 112L);
      this.updateAlt();
   }

   public static InputStream computeInputStream(String string) {
      String str = string.startsWith("/") ? string.substring(1) : string;
      String str2 = "/" + str;
      InputStream inStream = VisualComponent.class.getClassLoader().getResourceAsStream(str);
      if (inStream != null) {
         return inStream;
      }

      ClassLoader classLoader = Thread.currentThread().getContextClassLoader();
      if (classLoader != null) {
         inStream = classLoader.getResourceAsStream(str);
         if (inStream != null) {
            return inStream;
         }
      }

      inStream = VisualComponent.class.getResourceAsStream(str2);
      if (inStream != null) {
         return inStream;
      }

      try {
         inStream = ProtectedClient.class.getClassLoader().getResourceAsStream(str);
         return inStream != null ? inStream : ProtectedClient.class.getResourceAsStream(str2);
      } catch (Throwable err2) {
         return null;
      }
   }

   public synchronized void updateAlt() {
      if (!this.FZ) {
         this.updateSub();
      }

      if (this.FY == 0) {
         this.updateMain();
      }
   }

   public void updateSub() {
      String[] strArr = new String[]{"assets/kuroplus/mobile/fonts/inter.json"};
      InputStream inStream = null;

      for (String str : strArr) {
         inStream = computeInputStream(str);
         if (inStream != null) {
            break;
         }
      }

      if (inStream == null) {
         System.err.println("[kuroplus-mobile] Font json not found in candidates");
      } else {
         try (InputStream inStream2 = inStream) {
            JsonObject jsonObject = JsonParser.parseReader(new InputStreamReader(inStream2, StandardCharsets.UTF_8)).getAsJsonObject();
            if (jsonObject.has("atlas")) {
               JsonObject jsonObject2 = jsonObject.getAsJsonObject("atlas");
               this.FV = jsonObject2.get("width").getAsFloat();
               this.FW = jsonObject2.get("height").getAsFloat();
               if (jsonObject2.has("distanceRange")) {
                  this.FX = jsonObject2.get("distanceRange").getAsFloat();
               }
            }

            if (jsonObject.has("metrics")) {
               JsonObject jsonObject3 = jsonObject.getAsJsonObject("metrics");
               if (jsonObject3.has("emSize")) {
                  this.FR = jsonObject3.get("emSize").getAsFloat();
               }

               if (jsonObject3.has("lineHeight")) {
                  this.FS = jsonObject3.get("lineHeight").getAsFloat();
               }

               if (jsonObject3.has("ascender")) {
                  this.FT = jsonObject3.get("ascender").getAsFloat();
               }

               if (jsonObject3.has("descender")) {
                  this.FU = jsonObject3.get("descender").getAsFloat();
               }
            }

            int num = 0;
            if (jsonObject.has("glyphs")) {
               for (JsonElement jsonElement : jsonObject.getAsJsonArray("glyphs")) {
                  JsonObject jsonObject4 = jsonElement.getAsJsonObject();
                  VisualComponent.Part part = new VisualComponent.Part();
                  part.Ga = jsonObject4.get("unicode").getAsInt();
                  part.Gb = jsonObject4.get("advance").getAsFloat();
                  if (jsonObject4.has("planeBounds") && jsonObject4.has("atlasBounds")) {
                     JsonObject jsonObject5 = jsonObject4.getAsJsonObject("planeBounds");
                     part.Gc = jsonObject5.get("left").getAsFloat();
                     part.Gd = jsonObject5.get("bottom").getAsFloat();
                     part.Ge = jsonObject5.get("right").getAsFloat();
                     part.Gf = jsonObject5.get("top").getAsFloat();
                     JsonObject jsonObject6 = jsonObject4.getAsJsonObject("atlasBounds");
                     part.Gg = jsonObject6.get("left").getAsFloat();
                     part.Gh = jsonObject6.get("bottom").getAsFloat();
                     part.Gi = jsonObject6.get("right").getAsFloat();
                     part.Gj = jsonObject6.get("top").getAsFloat();
                     part.Gk = true;
                  } else {
                     part.Gk = false;
                  }

                  if (part.Ga >= 0 && part.Ga < 256) {
                     this.FO[part.Ga] = part;
                  } else {
                     this.FP.put(part.Ga, part);
                  }

                  num++;
               }
            }

            this.FZ = true;
            System.out.println("[Kuro+][mobile] Font metadata loaded: " + num + " glyphs");
         } catch (Exception err2) {
            System.err.println("[Kuro+][mobile] Failed to load font metadata: " + err2.getMessage());
         }
      }
   }

   public void updateMain() {
      String[] strArr = new String[]{"assets/kuroplus/mobile/fonts/inter.png"};
      InputStream inStream = null;

      for (String str : strArr) {
         inStream = computeInputStream(str);
         if (inStream != null) {
            break;
         }
      }

      if (inStream == null) {
         System.err.println("[kuroplus-mobile] Font png not found in candidates");
      } else {
         try (InputStream inStream2 = inStream) {
            BufferedImage bufferedImage = ImageIO.read(inStream2);
            if (bufferedImage != null) {
               int num = bufferedImage.getWidth();
               int num2 = bufferedImage.getHeight();
               int[] numArr = new int[num * num2];
               bufferedImage.getRGB(0, 0, num, num2, numArr, 0, num);
               ByteBuffer byteBuffer = BufferUtils.createByteBuffer(num * num2 * 4);

               for (int num3 : numArr) {
                  byteBuffer.put((byte)(num3 >> 16 & 0xFF));
                  byteBuffer.put((byte)(num3 >> 8 & 0xFF));
                  byteBuffer.put((byte)(num3 & 0xFF));
                  byteBuffer.put((byte)-1);
               }

               byteBuffer.flip();

               try (VisualComponent5 visualComponent5 = new VisualComponent5()) {
                  int num4 = GL33.glGetInteger(35055);
                  int num5 = GL33.glGetInteger(3314);
                  int num6 = GL33.glGetInteger(3316);
                  int num7 = GL33.glGetInteger(3315);
                  int num8 = GL33.glGetInteger(32877);
                  int num9 = GL33.glGetInteger(32878);
                  int num10 = GL33.glGetInteger(3317);

                  try {
                     GL15.glBindBuffer(35052, 0);
                     GL33.glPixelStorei(3314, 0);
                     GL33.glPixelStorei(3316, 0);
                     GL33.glPixelStorei(3315, 0);
                     GL33.glPixelStorei(32877, 0);
                     GL33.glPixelStorei(32878, 0);
                     GL33.glPixelStorei(3317, 1);
                     this.FY = GL33.glGenTextures();
                     if (this.FY == 0) {
                        System.err.println("[Kuro+][mobile] glGenTextures returned 0 (OpenGL context not current?)");
                     } else {
                        GL33.glBindTexture(3553, this.FY);
                        GL33.glTexParameteri(3553, 10241, 9729);
                        GL33.glTexParameteri(3553, 10240, 9729);
                        GL33.glTexParameteri(3553, 10242, 33071);
                        GL33.glTexParameteri(3553, 10243, 33071);
                        GL33.glTexParameteri(3553, 33085, 0);
                        GL33.glTexImage2D(3553, 0, 32856, num, num2, 0, 6408, 5121, byteBuffer);
                     }
                  } finally {
                     GL15.glBindBuffer(35052, num4);
                     GL33.glPixelStorei(3314, num5);
                     GL33.glPixelStorei(3316, num6);
                     GL33.glPixelStorei(3315, num7);
                     GL33.glPixelStorei(32877, num8);
                     GL33.glPixelStorei(32878, num9);
                     GL33.glPixelStorei(3317, num10);
                  }
               }

               System.out.println("[Kuro+][mobile] Font texture loaded: id=" + this.FY + ", " + num + "x" + num2);
            } else {
               System.err.println("[kuroplus-mobile] Failed to decode font png");
            }
         } catch (Exception err2) {
            System.err.println("[Kuro+][mobile] Failed to load font texture: " + err2.getMessage());
         }
      }
   }

   public VisualComponent.Part compute(int i) {
      if (i >= 0 && i < 256) {
         VisualComponent.Part part = this.FO[i];
         if (part != null) {
            return part;
         }
      }

      VisualComponent.Part part2 = this.FP.get(i);
      if (part2 != null) {
         return part2;
      }

      return switch (i) {
         case 8211, 8212, 8213 -> this.compute(45);
         case 8216, 8217, 8218, 8242 -> this.compute(39);
         case 8220, 8221, 8222, 8243 -> this.compute(34);
         case 8226, 8227, 8729 -> this.compute(46);
         case 8230 -> this.compute(46);
         case 8592 -> this.compute(60);
         case 8594 -> this.compute(62);
         default -> null;
      };
   }

   public float computeFloat(String string, float f) {
      if (string != null && !string.isEmpty()) {
         this.updateAlt();
         float fVal = 0.0F;

         for (int num = 0; num < string.length(); num++) {
            char ch = string.charAt(num);
            VisualComponent.Part part = this.compute(ch);
            if (part != null) {
               fVal += part.Gb * f;
            } else {
               fVal += 0.5F * f;
            }
         }

         return fVal;
      } else {
         return 0.0F;
      }
   }

   public float computeFloat(float f) {
      return this.FS * f;
   }

   public void apply(Matrix4f matrix4f, String string, float f, float g, float h, int i, int j, float k) {
      if (string != null && !string.isEmpty()) {
         this.updateAlt();
         float fVal = this.computeFloat(string, h);
         float fVal2 = f;
         if ((j & 2) != 0) {
            fVal2 -= fVal * 0.5F;
         } else if ((j & 4) != 0) {
            fVal2 -= fVal;
         }

         float fVal3;
         if ((j & 16) != 0) {
            fVal3 = g + 0.32F * h;
         } else if ((j & 32) != 0) {
            fVal3 = g - this.FU * h;
         } else {
            fVal3 = g + this.FT * h;
         }

         for (int num = 0; num < string.length(); num++) {
            char ch = string.charAt(num);
            if (ch == ' ') {
               VisualComponent.Part part = this.compute(32);
               fVal2 += (part != null ? part.Gb : 0.274F) * h;
            } else {
               VisualComponent.Part part2 = this.compute(ch);
               if (part2 == null) {
                  if (this.FQ.add(Integer.valueOf(ch))) {
                     System.err.println("[kuroplus-mobile] Missing glyph for char '" + ch + "' (code " + ch + ")");
                  }

                  fVal2 += 0.5F * h;
               } else {
                  if (part2.Gk) {
                     this.update();
                     float fVal4 = fVal2 + part2.Gc * h;
                     float fVal5 = fVal3 - part2.Gf * h;
                     float fVal6 = (part2.Ge - part2.Gc) * h;
                     float fVal7 = (part2.Gf - part2.Gd) * h;
                     float fVal8 = part2.Gg / this.FV;
                     float fVal9 = (this.FW - part2.Gj) / this.FW;
                     float fVal10 = (part2.Gi - part2.Gg) / this.FV;
                     float fVal11 = (part2.Gj - part2.Gh) / this.FW;
                     int num2 = this.Hf.position();
                     matrix4f.get(num2, this.Hf);
                     this.Hf.putFloat(num2 + 64, fVal4);
                     this.Hf.putFloat(num2 + 68, fVal5);
                     this.Hf.putFloat(num2 + 72, fVal6);
                     this.Hf.putFloat(num2 + 76, fVal7);
                     this.Hf.putFloat(num2 + 80, fVal8);
                     this.Hf.putFloat(num2 + 84, fVal9);
                     this.Hf.putFloat(num2 + 88, fVal10);
                     this.Hf.putFloat(num2 + 92, fVal11);
                     this.Hf.putInt(num2 + 96, i);
                     this.Hf.putInt(num2 + 100, i);
                     this.Hf.putInt(num2 + 104, i);
                     this.Hf.putInt(num2 + 108, i);
                     this.Hf.putFloat(num2 + 112, k);
                     this.Hf.position(num2 + 116);
                     this.count++;
                  }

                  fVal2 += part2.Gb * h;
               }
            }
         }
      }
   }

   @Override
   public void flush() {
      if (this.count != 0) {
         this.updateAlt();
         if (this.FY != 0 && this.Hq > 0) {
            GL33.glUseProgram(this.Hq);
            GL13.glActiveTexture(33984);
            GL33.glBindTexture(3553, this.FY);
            GL33.glBindSampler(0, 0);
            VisualComponent19.applyAlt(this.Hq, "tex", 0);
            VisualComponent19.apply(this.Hq, "pxRange", this.FX);
            GL33.glBindVertexArray(this.Hp);
            GL33.glDrawArraysInstanced(5, 0, 4, this.getIntAlt());
            GL33.glBindTexture(3553, 0);
            GL33.glBindSampler(0, 0);
            GL33.glBindVertexArray(0);
            GL33.glUseProgram(0);
         }
      }
   }

   @Override
   public void updateNext() {
      super.updateNext();
      if (this.FY != 0) {
         GL33.glDeleteTextures(this.FY);
         this.FY = 0;
      }
   }

   public static class Part {
      public int Ga;
      public float Gb;
      public float Gc;
      public float Gd;
      public float Ge;
      public float Gf;
      public float Gg;
      public float Gh;
      public float Gi;
      public float Gj;
      public boolean Gk;
   }
}
