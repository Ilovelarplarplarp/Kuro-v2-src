package kuro.ui.screen;

import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kuro.render.gl.GlComponent8;
import kuro.render.gui.DebugModule;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.Identifier;
import org.joml.Matrix3x2fStack;
import org.joml.Matrix3x2fc;
import org.lwjgl.nanovg.NVGColor;
import org.lwjgl.nanovg.NVGPaint;
import org.lwjgl.nanovg.NanoVG;
import org.lwjgl.nanovg.NanoVGGL3;
import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GL33C;
import org.lwjgl.stb.STBTTFontinfo;
import org.lwjgl.stb.STBTruetype;
import org.lwjgl.system.MemoryUtil;

public final class ScreenComponent {
   public static final Map<String, ScreenComponent26> ahA = new LinkedHashMap<>();
   public static final Deque<float[]> ahB = new ArrayDeque<>();
   public static final NVGColor ahC = NVGColor.create();
   public static final NVGColor ahD = NVGColor.create();
   public static final NVGPaint ahE = NVGPaint.create();
   public static final float[] ahF = new float[4];
   public static ScreenComponent26 ahG;
   public static DrawContext drawContext;
   public static boolean ahH;
   public static boolean ahI;
   public static long ahJ;
   public static boolean ahK;
   public static ByteBuffer ahL;
   public static ByteBuffer ahM;
   public static ByteBuffer ahN;
   public static final STBTTFontinfo ahO = STBTTFontinfo.create();
   public static final HashMap<ScreenComponent.Entry, Float> ahP = new HashMap<>();

   public static void apply(DrawContext drawContext, String string) {
      ScreenComponent.drawContext = drawContext;
      ahB.clear();
      ahH = ahI || !checkAlt();
      if (!ahH) {
         try {
            updateAlt();
            MinecraftClient minecraftClient = MinecraftClient.getInstance();
            Framebuffer framebuffer = GlComponent8.computeFramebuffer(minecraftClient);
            ScreenComponent26 screenComponent26 = ahA.computeIfAbsent(string, ScreenComponent26::new);
            screenComponent26.apply(framebuffer.textureWidth, framebuffer.textureHeight);
            screenComponent26.afc.clear();
            ahG = screenComponent26;
            int num = screenComponent26.afd;
            int num2 = screenComponent26.afe;
            int num3 = screenComponent26.count;
            int num4 = screenComponent26.xB;
            if (screenComponent26.afg) {
               return;
            }

            drawContext.getMatrices().pushMatrix();

            try {
               drawContext.getMatrices().identity();
               drawContext.getMatrices().scale(1.0F / minecraftClient.getWindow().getScaleFactor());
               drawContext.drawTexture(RenderPipelines.GUI_TEXTURED_PREMULTIPLIED_ALPHA, screenComponent26.afb, 0, 0, 0.0F, num4, num, num2, num3, -num4, num3, num4);
            } finally {
               drawContext.getMatrices().popMatrix();
            }
         } catch (RuntimeException | LinkageError linkageError) {
            apply(linkageError);
         }
      }
   }

   public static void update() {
      ScreenComponent26 screenComponent26 = ahG;
      ahG = null;

      while (!ahB.isEmpty()) {
         apply(drawContext);
      }

      drawContext = null;
      if (screenComponent26 != null) {
         try {
            apply(screenComponent26);
         } catch (RuntimeException | LinkageError linkageError) {
            apply(linkageError);
         }
      }
   }

   public static boolean check() {
      return ahK && !ahH;
   }

   public static boolean matches(String string) {
      return string.codePoints().allMatch(i -> i >= 32 && i <= 126 || STBTruetype.stbtt_FindGlyphIndex(ahO, i) != 0);
   }

   public static boolean checkAlt() {
      try {
         return GL.getCapabilities().OpenGL33;
      } catch (IllegalStateException | LinkageError linkageError) {
         return false;
      }
   }

   public static void apply(Throwable throwable) {
      ahG = null;
      ahH = true;
      if (!ahI) {
         DebugModule.apply("NanoVG unavailable, using Minecraft GUI rendering", throwable);
      }

      ahI = true;
   }

   public static float computeFloat(String string, float f, boolean bl) {
      if (string != null && !string.isEmpty() && ahK && ahJ != 0L) {
         ScreenComponent.Entry mapEntry = new ScreenComponent.Entry(string, f, bl);
         Float fObj = ahP.get(mapEntry);
         if (fObj != null) {
            return fObj;
         }

         NanoVG.nvgFontFace(ahJ, bl ? "bold" : "regular");
         NanoVG.nvgFontSize(ahJ, f);
         NanoVG.nvgTextAlign(ahJ, 9);
         float fVal = NanoVG.nvgTextBounds(ahJ, 0.0F, 0.0F, string, ahF);
         if (ahP.size() >= 4096) {
            ahP.clear();
         }

         ahP.put(mapEntry, fVal);
         return fVal;
      } else {
         return 0.0F;
      }
   }

   public static void apply(DrawContext drawContext, String string, float f, float g, float h, int i, boolean bl, boolean bl2) {
      if (ahG != null && ahK && string != null && !string.isEmpty() && i >>> 24 != 0) {
         Matrix3x2fStack matrix3x2fStack = drawContext.getMatrices();
         float fVal = matrix3x2fStack.m00();
         float fVal2 = computeFloatAlt(matrix3x2fStack, f, g);
         float fVal3 = computeFloat(matrix3x2fStack, f, g);
         ahG.afc
            .add(
               new ScreenComponent.Entry2(
                  ScreenComponent.Mode.aid, new float[]{fVal2, fVal3, h * fVal, bl ? 1.0F : 0.0F, bl2 ? 1.0F : 0.0F, fVal}, i, ahB.peek(), string
               )
            );
      }
   }

   public static float computeFloat(String string, float f, int i) {
      if (ahK && ahJ != 0L && string != null) {
         NanoVG.nvgFontFace(ahJ, i < 500 ? "light" : (i >= 600 ? "bold" : "regular"));
         NanoVG.nvgFontSize(ahJ, f);
         return NanoVG.nvgTextBounds(ahJ, 0.0F, 0.0F, string, ahF);
      } else {
         return 0.0F;
      }
   }

   public static void apply(DrawContext drawContext, String string, float f, float g, float h, int i, int j) {
      if (ahG != null && ahK) {
         Matrix3x2fStack matrix3x2fStack = drawContext.getMatrices();
         ahG.afc
            .add(
               new ScreenComponent.Entry2(
                  ScreenComponent.Mode.aid,
                  new float[]{
                     computeFloatAlt(matrix3x2fStack, f, g), computeFloat(matrix3x2fStack, f, g), h * matrix3x2fStack.m00(), j < 500 ? -1.0F : (j >= 600 ? 1.0F : 0.0F), 0.0F, matrix3x2fStack.m00()
                  },
                  i,
                  ahB.peek(),
                  string
               )
            );
      }
   }

   public static void applyNext(DrawContext drawContext, float f, float g, float h, float i, int j) {
      applyAlt(drawContext, ScreenComponent.Mode.ahV, j, f, g, h, i);
   }

   public static void applyAlt(DrawContext drawContext, float f, float g, float h, float i, int j) {
      applyAlt(drawContext, ScreenComponent.Mode.ahW, j, f, g, h, i);
   }

   public static void apply(DrawContext drawContext, float f, float g, float h, float i, float j, int k) {
      apply(drawContext, f, g, h, i, j, j, j, j, k);
   }

   public static void apply(DrawContext drawContext, float f, float g, float h, float i, float j, float k, float l, float m, int n) {
      applyAlt(drawContext, ScreenComponent.Mode.ahX, n, f, g, h, i, j, k, l, m);
   }

   public static void applyAlt(DrawContext drawContext, float f, float g, float h, float i, float j, float k, int l) {
      applyAlt(drawContext, ScreenComponent.Mode.ahY, l, f, g, h, i, j, k);
   }

   public static void apply(DrawContext drawContext, float f, int i, float... fs) {
      float[] fValArr = new float[fs.length + 1];
      fValArr[0] = f;
      System.arraycopy(fs, 0, fValArr, 1, fs.length);
      applyAlt(drawContext, ScreenComponent.Mode.ahZ, i, fValArr);
   }

   public static void apply(DrawContext drawContext, float f, float g, float h, float i, float j, int k, int l) {
      applyAlt(drawContext, ScreenComponent.Mode.aic, k | 16777216, f, g, h, i, j, Float.intBitsToFloat(l));
   }

   public static void apply(DrawContext drawContext, float f, float g, float h, int i) {
      applyAlt(drawContext, ScreenComponent.Mode.aia, i, f, g, h);
   }

   public static void apply(DrawContext drawContext, int i, float... fs) {
      if (fs.length >= 6) {
         applyAlt(drawContext, ScreenComponent.Mode.aie, i, (float[])fs.clone());
      }
   }

   public static void apply(
      DrawContext drawContext, float f, float g, float h, float i, float j, float k, float l, float m, int n, int o, float p, float q, float r, float s
   ) {
      if (ahG != null && (n | o) >>> 24 != 0) {
         Matrix3x2fStack matrix3x2fStack = drawContext.getMatrices();
         float fVal = matrix3x2fStack.m00();
         apply(
            ScreenComponent.Mode.aif,
            n,
            new float[]{
               computeFloatAlt(matrix3x2fStack, f, g),
               computeFloat(matrix3x2fStack, f, g),
               computeFloatAlt(matrix3x2fStack, h, i),
               computeFloat(matrix3x2fStack, h, i),
               j * fVal,
               k * fVal,
               l * fVal,
               m * fVal,
               computeFloatAlt(matrix3x2fStack, p, q),
               computeFloat(matrix3x2fStack, p, q),
               computeFloatAlt(matrix3x2fStack, r, s),
               computeFloat(matrix3x2fStack, r, s),
               Float.intBitsToFloat(o)
            }
         );
      }
   }

   public static void apply(DrawContext drawContext, float f, float g, float h, float i, float j, float k, int l) {
      if (ahG != null && l >>> 24 != 0) {
         Matrix3x2fStack matrix3x2fStack = drawContext.getMatrices();
         float fVal = matrix3x2fStack.m00();
         apply(
            ScreenComponent.Mode.aig,
            l,
            new float[]{computeFloatAlt(matrix3x2fStack, f, g), computeFloat(matrix3x2fStack, f, g), computeFloatAlt(matrix3x2fStack, h, i), computeFloat(matrix3x2fStack, h, i), j * fVal, k * fVal}
         );
      }
   }

   public static void apply(DrawContext drawContext, float f, float g, float h, float i, int j, int k) {
      if (ahG != null && (j | k) >>> 24 != 0) {
         Matrix3x2fStack matrix3x2fStack = drawContext.getMatrices();
         float fVal = matrix3x2fStack.m00();
         apply(ScreenComponent.Mode.aih, j, new float[]{computeFloatAlt(matrix3x2fStack, f, g), computeFloat(matrix3x2fStack, f, g), h * fVal, i * fVal, Float.intBitsToFloat(k)});
      }
   }

   public static void apply(ScreenComponent.Mode arg, int i, float[] fs) {
      ahG.afc.add(new ScreenComponent.Entry2(arg, fs, i, ahB.peek(), null));
   }

   public static void apply(DrawContext drawContext, float f, float g, float h) {
      drawContext.drawTexture(
         RenderPipelines.GUI_TEXTURED,
         Identifier.of("kuroplus:textures/logo.png"),
         Math.round(f),
         Math.round(g),
         0.0F,
         0.0F,
         Math.round(h),
         Math.round(h),
         1024,
         1024,
         1024,
         1024
      );
   }

   public static void apply(DrawContext drawContext, float f, float g, float h, boolean bl) {
      float fVal = h / 2.0F;
      apply(drawContext, f - fVal, g - fVal, f + fVal, g + fVal, fVal, bl ? 16.0F : 10.0F, bl ? 1621002476 : 815696108);
      apply(drawContext, f, g, fVal, -16777216);
      applyAlt(drawContext, f - fVal, g - fVal, f + fVal, g + fVal, fVal, bl ? 1.5F : 1.0F, bl ? -792349441 : 1890097871);
      float fVal2 = h * 0.68F;
      float fVal3 = fVal2 * 2.0F / 3.0F;
      drawContext.drawTexture(
         RenderPipelines.GUI_TEXTURED,
         Identifier.of("kuroplus:textures/logo.png"),
         Math.round(f - fVal2 / 2.0F),
         Math.round(g - fVal3 / 2.0F),
         100.0F,
         170.0F,
         Math.round(fVal2),
         Math.round(fVal3),
         300,
         200,
         512,
         512
      );
   }

   public static void apply(DrawContext drawContext, float f, float g, float h, float i, int j) {
      applyAlt(drawContext, ScreenComponent.Mode.aib, j, f, g, h, i);
   }

   public static void apply(DrawContext drawContext, int i, int j, int k, int l) {
      Matrix3x2fStack matrix3x2fStack = drawContext.getMatrices();
      float[] fValArr = new float[]{computeFloatAlt(matrix3x2fStack, i, j), computeFloat(matrix3x2fStack, i, j), computeFloatAlt(matrix3x2fStack, k, l), computeFloat(matrix3x2fStack, k, l)};
      float[] fValArr2 = ahB.peek();
      if (fValArr2 != null) {
         fValArr[0] = Math.max(fValArr[0], fValArr2[0]);
         fValArr[1] = Math.max(fValArr[1], fValArr2[1]);
         fValArr[2] = Math.min(fValArr[2], fValArr2[2]);
         fValArr[3] = Math.min(fValArr[3], fValArr2[3]);
      }

      drawContext.enableScissor(i, j, k, l);
      ahB.push(fValArr);
   }

   public static void apply(DrawContext drawContext) {
      ahB.pop();
      drawContext.disableScissor();
   }

   public static void applyAlt(DrawContext drawContext, ScreenComponent.Mode arg, int i, float... fs) {
      if (i >>> 24 != 0) {
         if (ahH && ScreenComponent.drawContext == drawContext) {
            apply(drawContext, arg, i, fs);
         } else if (ahG != null) {
            Matrix3x2fStack matrix3x2fStack = drawContext.getMatrices();
            float fVal = matrix3x2fStack.m00();
            switch (arg) {
               case ahV:
               case ahW:
               case ahX:
               case ahY:
               case aic:
                  float fVal2 = computeFloatAlt(matrix3x2fStack, fs[0], fs[1]);
                  float fVal3 = computeFloat(matrix3x2fStack, fs[0], fs[1]);
                  float fVal4 = computeFloatAlt(matrix3x2fStack, fs[2], fs[3]);
                  float fVal5 = computeFloat(matrix3x2fStack, fs[2], fs[3]);
                  fs[0] = fVal2;
                  fs[1] = fVal3;
                  fs[2] = fVal4;
                  fs[3] = fVal5;
                  int num = arg == ScreenComponent.Mode.aic ? fs.length - 1 : fs.length;

                  for (int num2 = 4; num2 < num; num2++) {
                     fs[num2] *= fVal;
                  }
                  break;
               case ahZ:
                  fs[0] *= fVal;

                  for (byte byteVal = 1; byteVal + 1 < fs.length; byteVal += 2) {
                     float fVal6 = computeFloatAlt(matrix3x2fStack, fs[byteVal], fs[byteVal + 1]);
                     float fVal7 = computeFloat(matrix3x2fStack, fs[byteVal], fs[byteVal + 1]);
                     fs[byteVal] = fVal6;
                     fs[byteVal + 1] = fVal7;
                  }
                  break;
               case aia:
               case aib:
                  float fVal8 = computeFloatAlt(matrix3x2fStack, fs[0], fs[1]);
                  float fVal9 = computeFloat(matrix3x2fStack, fs[0], fs[1]);
                  fs[0] = fVal8;
                  fs[1] = fVal9;

                  for (int num3 = 2; num3 < fs.length; num3++) {
                     fs[num3] *= fVal;
                  }
               case aid:
               default:
                  break;
               case aie:
                  for (byte byteVal2 = 0; byteVal2 + 1 < fs.length; byteVal2 += 2) {
                     float fVal10 = computeFloatAlt(matrix3x2fStack, fs[byteVal2], fs[byteVal2 + 1]);
                     float fVal11 = computeFloat(matrix3x2fStack, fs[byteVal2], fs[byteVal2 + 1]);
                     fs[byteVal2] = fVal10;
                     fs[byteVal2 + 1] = fVal11;
                  }
            }

            ahG.afc.add(new ScreenComponent.Entry2(arg, fs, i, ahB.peek(), null));
         }
      }
   }

   public static void apply(DrawContext drawContext, ScreenComponent.Mode arg, int i, float[] fs) {
      switch (arg) {
         case ahV:
         case ahW:
         case ahX:
            applyMain(drawContext, fs[0], fs[1], fs[2], fs[3], i);
            break;
         case ahY:
            float fVal = Math.max(1.0F, fs[5]);
            applyMain(drawContext, fs[0], fs[1], fs[2], fs[1] + fVal, i);
            applyMain(drawContext, fs[0], fs[3] - fVal, fs[2], fs[3], i);
            applyMain(drawContext, fs[0], fs[1] + fVal, fs[0] + fVal, fs[3] - fVal, i);
            applyMain(drawContext, fs[2] - fVal, fs[1] + fVal, fs[2], fs[3] - fVal, i);
            break;
         case ahZ:
            for (byte byteVal = 1; byteVal + 3 < fs.length; byteVal += 2) {
               float fVal2 = fs[byteVal + 2] - fs[byteVal];
               float fVal3 = fs[byteVal + 3] - fs[byteVal + 1];
               drawContext.getMatrices().pushMatrix();

               try {
                  drawContext.getMatrices().translate(fs[byteVal], fs[byteVal + 1]);
                  drawContext.getMatrices().rotate((float)Math.atan2(fVal3, fVal2));
                  applyMain(drawContext, 0.0F, -fs[0] / 2.0F, (float)Math.hypot(fVal2, fVal3), fs[0] / 2.0F, i);
               } finally {
                  drawContext.getMatrices().popMatrix();
               }
            }
            break;
         case aia:
         case aib:
            int num = Math.max(1, Math.round(fs[2]));
            int num2 = Math.round(fs[0]);
            int num3 = Math.round(fs[1]);
            boolean flag = arg == ScreenComponent.Mode.aib && num > 1;

            for (int num4 = -num; num4 < num; num4++) {
               float fVal4 = num4 + 0.5F;
               int num5 = Math.max(1, Math.round((float)Math.sqrt(num * num - fVal4 * fVal4)));
               int num6 = flag ? Math.max(0, num5 - Math.max(1, Math.round(fs[3]))) : 0;
               if (num6 == 0) {
                  drawContext.fill(num2 - num5, num3 + num4, num2 + num5, num3 + num4 + 1, i);
               } else {
                  drawContext.fill(num2 - num5, num3 + num4, num2 - num6, num3 + num4 + 1, i);
                  drawContext.fill(num2 + num6, num3 + num4, num2 + num5, num3 + num4 + 1, i);
               }
            }
            break;
         case aic:
            int num7 = Math.round(fs[0]);
            int num8 = Math.round(fs[2]);
            int num9 = Float.floatToRawIntBits(fs[5]);
            int num10 = Math.min(16, num8 - num7);
            int num11 = num7;

            for (int num12 = 1; num12 <= num10; num12++) {
               int num13 = num7 + (num8 - num7) * num12 / num10;
               applyMain(drawContext, num11, fs[1], num13, fs[3], ScreenComponent20.computeInt(i, num9, (num12 - 0.5F) / num10));
               num11 = num13;
            }
      }
   }

   public static void applyMain(DrawContext drawContext, float f, float g, float h, float i, int j) {
      if (!(h <= f) && !(i <= g)) {
         int num = Math.round(f);
         int num2 = Math.round(g);
         drawContext.fill(num, num2, Math.max(num + 1, Math.round(h)), Math.max(num2 + 1, Math.round(i)), j);
      }
   }

   public static float computeFloatAlt(Matrix3x2fc matrix3x2fc, float f, float g) {
      return matrix3x2fc.m00() * f + matrix3x2fc.m10() * g + matrix3x2fc.m20();
   }

   public static float computeFloat(Matrix3x2fc matrix3x2fc, float f, float g) {
      return matrix3x2fc.m01() * f + matrix3x2fc.m11() * g + matrix3x2fc.m21();
   }

   public static void updateAlt() {
      if (ahJ == 0L) {
         ScreenComponent13 screenComponent13 = ScreenComponent13.get();

         try {
            GL33C.glActiveTexture(33984);
            ahJ = NanoVGGL3.nvgCreate(1);
            if (ahJ == 0L) {
               throw new IllegalStateException("couldn't create a nanovg context");
            }

            ahN = computeByteBuffer("/assets/kuroplus/ui/fonts/Inter-400.ttf");
            if (ahN != null) {
               NanoVG.nvgCreateFontMem(ahJ, "light", ahN, false);
            }

            ahL = computeByteBuffer("/assets/kuroplus/ui/fonts/Inter-500.ttf");
            ahM = computeByteBuffer("/assets/kuroplus/ui/fonts/Inter-600.ttf");
            int num = ahL != null ? NanoVG.nvgCreateFontMem(ahJ, "regular", ahL, false) : -1;
            int num2 = ahM != null ? NanoVG.nvgCreateFontMem(ahJ, "bold", ahM, false) : num;
            ahK = num >= 0 && num2 >= 0 && STBTruetype.stbtt_InitFont(ahO, ahL);
         } finally {
            screenComponent13.update();
         }
      }
   }

   public static ByteBuffer computeByteBuffer(String string) {
      try (InputStream inStream = ScreenComponent.class.getResourceAsStream(string)) {
         if (inStream == null) {
            return null;
         }

         byte[] byteValArr = inStream.readAllBytes();
         ByteBuffer byteBuffer = MemoryUtil.memAlloc(byteValArr.length);
         byteBuffer.put(byteValArr).flip();
         return byteBuffer;
      } catch (Throwable err) {
         return null;
      }
   }

   public static void apply(ScreenComponent26 arg) {
      if (!arg.afc.isEmpty() || !arg.afg) {
         MinecraftClient minecraftClient = MinecraftClient.getInstance();
         updateAlt();
         ScreenComponent13 screenComponent13 = ScreenComponent13.get();

         try {
            GL33C.glActiveTexture(33984);
            GL33C.glBindSampler(0, 0);
            arg.getInt();
            GL33C.glViewport(0, 0, arg.count, arg.xB);
            GL33C.glDisable(3089);
            GL33C.glColorMask(true, true, true, true);
            GL33C.glClearColor(0.0F, 0.0F, 0.0F, 0.0F);
            GL33C.glStencilMask(255);
            GL33C.glClearStencil(0);
            GL33C.glClear(17408);
            if (!arg.afc.isEmpty()) {
               float fVal = minecraftClient.getWindow().getScaleFactor();
               NanoVG.nvgBeginFrame(ahJ, arg.afd, arg.afe, arg.aff);
               NanoVG.nvgScale(ahJ, fVal, fVal);

               for (ScreenComponent.Entry2 entry2 : arg.afc) {
                  apply(entry2);
               }

               NanoVG.nvgEndFrame(ahJ);
            }

            arg.afg = arg.afc.isEmpty();
         } finally {
            arg.afc.clear();
            screenComponent13.update();
         }
      }
   }

   public static void apply(ScreenComponent.Entry2 arg) {
      float[] fValArr = arg.ahR;
      if (arg.ahT == null) {
         NanoVG.nvgResetScissor(ahJ);
      } else {
         NanoVG.nvgScissor(ahJ, arg.ahT[0], arg.ahT[1], Math.max(0.0F, arg.ahT[2] - arg.ahT[0]), Math.max(0.0F, arg.ahT[3] - arg.ahT[1]));
      }

      if (arg.ahQ == ScreenComponent.Mode.aid) {
         float fVal = MinecraftClient.getInstance().getWindow().getScaleFactor();
         float fVal2 = Math.round(fValArr[0] * fVal) / fVal;
         float fVal3 = Math.round(fValArr[1] * fVal) / fVal;
         NanoVG.nvgFontFace(ahJ, fValArr[3] < 0.0F ? "light" : (fValArr[3] > 0.5F ? "bold" : "regular"));
         NanoVG.nvgFontSize(ahJ, fValArr[2]);
         NanoVG.nvgTextAlign(ahJ, 9);
         if (fValArr[4] > 0.5F) {
            float fVal4 = Math.max(0.5F, 0.65F * fValArr[5]);
            NanoVG.nvgFillColor(ahJ, computeNVGColor(ScreenComponent20.computeInt(-16777216, (arg.ahS >>> 24) / 255.0F * 0.78F)));
            NanoVG.nvgText(ahJ, fVal2 + fVal4, fVal3 + fVal4, arg.ahU);
         }

         NanoVG.nvgFillColor(ahJ, computeNVGColor(arg.ahS));
         NanoVG.nvgText(ahJ, fVal2, fVal3, arg.ahU);
      } else {
         NanoVG.nvgBeginPath(ahJ);
         switch (arg.ahQ) {
            case ahV:
               NanoVG.nvgRect(ahJ, fValArr[0], fValArr[1], fValArr[2] - fValArr[0], fValArr[3] - fValArr[1]);
               apply(arg.ahS);
               break;
            case ahW:
               NanoVG.nvgRect(ahJ, fValArr[0], fValArr[1], fValArr[2] - fValArr[0], fValArr[3] - fValArr[1]);
               NanoVG.nvgShapeAntiAlias(ahJ, false);
               apply(arg.ahS);
               NanoVG.nvgShapeAntiAlias(ahJ, true);
               break;
            case ahX:
               NanoVG.nvgRoundedRectVarying(ahJ, fValArr[0], fValArr[1], fValArr[2] - fValArr[0], fValArr[3] - fValArr[1], fValArr[4], fValArr[5], fValArr[6], fValArr[7]);
               apply(arg.ahS);
               break;
            case ahY:
               float fVal5 = fValArr[5] / 2.0F;
               NanoVG.nvgRoundedRect(
                  ahJ, fValArr[0] + fVal5, fValArr[1] + fVal5, fValArr[2] - fValArr[0] - fValArr[5], fValArr[3] - fValArr[1] - fValArr[5], Math.max(0.0F, fValArr[4] - fVal5)
               );
               apply(arg.ahS, fValArr[5]);
               break;
            case ahZ:
               NanoVG.nvgMoveTo(ahJ, fValArr[1], fValArr[2]);

               for (byte byteVal = 3; byteVal + 1 < fValArr.length; byteVal += 2) {
                  NanoVG.nvgLineTo(ahJ, fValArr[byteVal], fValArr[byteVal + 1]);
               }

               NanoVG.nvgLineCap(ahJ, 1);
               NanoVG.nvgLineJoin(ahJ, 1);
               apply(arg.ahS, fValArr[0]);
               break;
            case aia:
               NanoVG.nvgCircle(ahJ, fValArr[0], fValArr[1], fValArr[2]);
               apply(arg.ahS);
               break;
            case aib:
               NanoVG.nvgCircle(ahJ, fValArr[0], fValArr[1], fValArr[2]);
               apply(arg.ahS, fValArr[3]);
               break;
            case aic:
               int num = Float.floatToRawIntBits(fValArr[5]);
               NanoVG.nvgLinearGradient(ahJ, fValArr[0], fValArr[1], fValArr[2], fValArr[1], computeNVGColor(arg.ahS, ahC), computeNVGColor(num, ahD), ahE);
               NanoVG.nvgRoundedRect(ahJ, fValArr[0], fValArr[1], fValArr[2] - fValArr[0], fValArr[3] - fValArr[1], fValArr[4]);
               NanoVG.nvgFillPaint(ahJ, ahE);
               NanoVG.nvgFill(ahJ);
            case aid:
            default:
               break;
            case aie:
               NanoVG.nvgMoveTo(ahJ, fValArr[0], fValArr[1]);

               for (byte byteVal2 = 2; byteVal2 + 1 < fValArr.length; byteVal2 += 2) {
                  NanoVG.nvgLineTo(ahJ, fValArr[byteVal2], fValArr[byteVal2 + 1]);
               }

               NanoVG.nvgClosePath(ahJ);
               apply(arg.ahS);
               if (arg.ahS >>> 24 == 255) {
                  NanoVG.nvgLineJoin(ahJ, 1);
                  apply(arg.ahS, 0.45F);
               }
               break;
            case aif:
               NanoVG.nvgLinearGradient(
                  ahJ, fValArr[8], fValArr[9], fValArr[10], fValArr[11], computeNVGColor(arg.ahS, ahC), computeNVGColor(Float.floatToRawIntBits(fValArr[12]), ahD), ahE
               );
               NanoVG.nvgRoundedRectVarying(ahJ, fValArr[0], fValArr[1], fValArr[2] - fValArr[0], fValArr[3] - fValArr[1], fValArr[4], fValArr[5], fValArr[6], fValArr[7]);
               NanoVG.nvgFillPaint(ahJ, ahE);
               NanoVG.nvgFill(ahJ);
               break;
            case aig:
               float fVal6 = fValArr[5];
               float fVal7 = fValArr[2] - fValArr[0];
               float fVal8 = fValArr[3] - fValArr[1];
               NanoVG.nvgBoxGradient(
                  ahJ, fValArr[0], fValArr[1], fVal7, fVal8, fValArr[4], fVal6, computeNVGColor(arg.ahS, ahC), computeNVGColor(arg.ahS & 16777215, ahD), ahE
               );
               NanoVG.nvgRect(ahJ, fValArr[0] - fVal6, fValArr[1] - fVal6, fVal7 + fVal6 * 2.0F, fVal8 + fVal6 * 2.0F);
               NanoVG.nvgFillPaint(ahJ, ahE);
               NanoVG.nvgFill(ahJ);
               break;
            case aih:
               NanoVG.nvgRadialGradient(
                  ahJ, fValArr[0], fValArr[1], fValArr[2], fValArr[3], computeNVGColor(arg.ahS, ahC), computeNVGColor(Float.floatToRawIntBits(fValArr[4]), ahD), ahE
               );
               NanoVG.nvgCircle(ahJ, fValArr[0], fValArr[1], fValArr[3]);
               NanoVG.nvgFillPaint(ahJ, ahE);
               NanoVG.nvgFill(ahJ);
         }
      }
   }

   public static void apply(int i) {
      NanoVG.nvgFillColor(ahJ, computeNVGColor(i));
      NanoVG.nvgFill(ahJ);
   }

   public static void apply(int i, float f) {
      NanoVG.nvgStrokeColor(ahJ, computeNVGColor(i));
      NanoVG.nvgStrokeWidth(ahJ, f);
      NanoVG.nvgStroke(ahJ);
   }

   public static NVGColor computeNVGColor(int i) {
      return computeNVGColor(i, ahC);
   }

   public static NVGColor computeNVGColor(int i, NVGColor nVGColor) {
      return NanoVG.nvgRGBA((byte)(i >> 16), (byte)(i >> 8), (byte)i, (byte)(i >>> 24), nVGColor);
   }

   public record Entry(String aij, float aik, boolean ail) {

      public String aijAlt() {
         return this.aij;
      }

      public float aikAlt() {
         return this.aik;
      }

      public boolean ailAlt() {
         return this.ail;
      }
   }

   public record Entry2(ScreenComponent.Mode ahQ, float[] ahR, int ahS, float[] ahT, String ahU) {

      public ScreenComponent.Mode ahQAlt() {
         return this.ahQ;
      }

      public float[] ahTAlt() {
         return this.ahR;
      }

      public int ahSAlt() {
         return this.ahS;
      }

      public float[] get() {
         return this.ahT;
      }

      public String ahUAlt() {
         return this.ahU;
      }
   }

   public enum Mode {
      ahV,
      ahW,
      ahX,
      ahY,
      ahZ,
      aia,
      aib,
      aic,
      aid,
      aie,
      aif,
      aig,
      aih;
   }
}
