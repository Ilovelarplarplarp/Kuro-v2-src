package kuro.render.draw;

import org.lwjgl.opengl.GL33C;

public final class DrawComponent6 {
   public static final int asl = 32;
   public static final String asm = "#version 330 core\nout vec2 uv;\nvoid main() {\n\tvec2 p = vec2((gl_VertexID << 1) & 2, gl_VertexID & 2);\n\tuv = p;\n\tgl_Position = vec4(p * 2.0 - 1.0, 0.0, 1.0);\n}\n";
   public static final String asn = "#version 330 core\nin vec2 uv;\nuniform sampler2D src;\nuniform vec4 tint;\nuniform int opaque;\nout vec4 color;\nvoid main() {\n\tvec4 c = texture(src, uv);\n\t// the world target's alpha is not meaningful (often 0): treat it as opaque\n\tif (opaque == 1) c.a = 1.0;\n\tcolor = c * tint;\n}\n";
   public static final String aso = "#version 330 core\nin vec2 uv;\nuniform sampler2D src;\nuniform vec2 dir;\nuniform int taps;\nuniform float offsets[32];\nuniform float weights[32];\nout vec4 color;\nvoid main() {\n\tvec4 sum = texture(src, uv) * weights[0];\n\tfor (int i = 1; i < taps; i++) {\n\t\tsum += texture(src, uv + dir * offsets[i]) * weights[i];\n\t\tsum += texture(src, uv - dir * offsets[i]) * weights[i];\n\t}\n\tcolor = sum;\n}\n";
   public int asp;
   public int asq;
   public int Fl;
   public int asr;
   public int ass;
   public int ast;
   public int asu;
   public int asv;
   public int asw;
   public int asx;
   public int asy;
   public final DrawComponent5 asz = new DrawComponent5(false, true);
   public final DrawComponent5 asA = new DrawComponent5(false, true);
   public final DrawComponent5 asB = new DrawComponent5(false, true);
   public final DrawComponent5 asC = new DrawComponent5(false, true);
   public final DrawComponent5 asD = new DrawComponent5(false, true);
   public final DrawComponent5 asE = new DrawComponent5(false, false);
   public static final double[] asF = new double[]{1.0, 1.0, 1.0, 1.0};

   public void update() {
      if (this.Fl == 0) {
         this.asp = computeInt(
            "#version 330 core\nout vec2 uv;\nvoid main() {\n\tvec2 p = vec2((gl_VertexID << 1) & 2, gl_VertexID & 2);\n\tuv = p;\n\tgl_Position = vec4(p * 2.0 - 1.0, 0.0, 1.0);\n}\n",
            "#version 330 core\nin vec2 uv;\nuniform sampler2D src;\nuniform vec4 tint;\nuniform int opaque;\nout vec4 color;\nvoid main() {\n\tvec4 c = texture(src, uv);\n\t// the world target's alpha is not meaningful (often 0): treat it as opaque\n\tif (opaque == 1) c.a = 1.0;\n\tcolor = c * tint;\n}\n"
         );
         this.asq = computeInt(
            "#version 330 core\nout vec2 uv;\nvoid main() {\n\tvec2 p = vec2((gl_VertexID << 1) & 2, gl_VertexID & 2);\n\tuv = p;\n\tgl_Position = vec4(p * 2.0 - 1.0, 0.0, 1.0);\n}\n",
            "#version 330 core\nin vec2 uv;\nuniform sampler2D src;\nuniform vec2 dir;\nuniform int taps;\nuniform float offsets[32];\nuniform float weights[32];\nout vec4 color;\nvoid main() {\n\tvec4 sum = texture(src, uv) * weights[0];\n\tfor (int i = 1; i < taps; i++) {\n\t\tsum += texture(src, uv + dir * offsets[i]) * weights[i];\n\t\tsum += texture(src, uv - dir * offsets[i]) * weights[i];\n\t}\n\tcolor = sum;\n}\n"
         );
         this.asr = GL33C.glGetUniformLocation(this.asp, "src");
         this.ass = GL33C.glGetUniformLocation(this.asp, "tint");
         this.ast = GL33C.glGetUniformLocation(this.asp, "opaque");
         this.asu = GL33C.glGetUniformLocation(this.asq, "src");
         this.asv = GL33C.glGetUniformLocation(this.asq, "dir");
         this.asw = GL33C.glGetUniformLocation(this.asq, "taps");
         this.asx = GL33C.glGetUniformLocation(this.asq, "offsets");
         this.asy = GL33C.glGetUniformLocation(this.asq, "weights");
         this.Fl = GL33C.glGenVertexArrays();
      }
   }

   public static int computeInt(String string, String string2) {
      int num = computeInt(35633, string);
      int num2 = computeInt(35632, string2);
      int num3 = GL33C.glCreateProgram();
      GL33C.glAttachShader(num3, num);
      GL33C.glAttachShader(num3, num2);
      GL33C.glLinkProgram(num3);
      if (GL33C.glGetProgrami(num3, 35714) == 0) {
         throw new IllegalStateException("Kuro+ blur link: " + GL33C.glGetProgramInfoLog(num3));
      }

      GL33C.glDeleteShader(num);
      GL33C.glDeleteShader(num2);
      return num3;
   }

   public static int computeInt(int i, String string) {
      int num = GL33C.glCreateShader(i);
      GL33C.glShaderSource(num, string);
      GL33C.glCompileShader(num);
      if (GL33C.glGetShaderi(num, 35713) == 0) {
         throw new IllegalStateException("Kuro+ blur shader: " + GL33C.glGetShaderInfoLog(num));
      } else {
         return num;
      }
   }

   public void updateAlt() {
      GL33C.glDisable(2929);
      GL33C.glDisable(2884);
      GL33C.glDisable(2960);
      GL33C.glDisable(3089);
      GL33C.glColorMask(true, true, true, true);
      GL33C.glBindVertexArray(this.Fl);
      GL33C.glActiveTexture(33984);
      GL33C.glBindSampler(0, 0);
   }

   public void apply(int i, DrawComponent5 arg, double[] ds, boolean bl) {
      this.apply(i, arg, ds, bl, false);
   }

   public void apply(int i, DrawComponent5 arg, double[] ds, boolean bl, boolean bl2) {
      arg.updateMain();
      GL33C.glUseProgram(this.asp);
      GL33C.glUniform1i(this.ast, bl2 ? 1 : 0);
      GL33C.glUniform1i(this.asr, 0);
      GL33C.glUniform4f(this.ass, (float)ds[0], (float)ds[1], (float)ds[2], (float)ds[3]);
      GL33C.glBindTexture(3553, i);
      if (bl) {
         GL33C.glEnable(3042);
         GL33C.glBlendFuncSeparate(770, 771, 0, 1);
         GL33C.glBlendEquation(32774);
      } else {
         GL33C.glDisable(3042);
      }

      GL33C.glDrawArrays(4, 0, 3);
   }

   public void apply(int i, DrawComponent5 arg, double d, double e, double f) {
      int num = Math.max(1, (int)Math.ceil(d * 3.0));
      double[] dValArr = new double[num + 1];
      double dVal = 0.0;

      for (int num2 = 0; num2 <= num; num2++) {
         dValArr[num2] = Math.exp(-(num2 * num2) / (2.0 * d * d));
         dVal += num2 == 0 ? dValArr[num2] : 2.0 * dValArr[num2];
      }

      float[] fValArr = new float[32];
      float[] fValArr2 = new float[32];
      fValArr[0] = 0.0F;
      fValArr2[0] = (float)(dValArr[0] / dVal);
      int num3 = 1;

      for (byte byteVal = 1; byteVal <= num && num3 < 32; byteVal += 2) {
         double dVal2 = dValArr[byteVal];
         double dVal3 = byteVal + 1 <= num ? dValArr[byteVal + 1] : 0.0;
         double dVal4 = dVal2 + dVal3;
         fValArr[num3] = (float)((byteVal * dVal2 + (byteVal + 1) * dVal3) / dVal4);
         fValArr2[num3] = (float)(dVal4 / dVal);
         num3++;
      }

      arg.updateMain();
      GL33C.glDisable(3042);
      GL33C.glUseProgram(this.asq);
      GL33C.glUniform1i(this.asu, 0);
      GL33C.glUniform2f(this.asv, (float)e, (float)f);
      GL33C.glUniform1i(this.asw, num3);
      GL33C.glUniform1fv(this.asx, fValArr);
      GL33C.glUniform1fv(this.asy, fValArr2);
      GL33C.glBindTexture(3553, i);
      GL33C.glDrawArrays(4, 0, 3);
   }

   public DrawComponent5 compute(int i, int j, int k, double d) {
      this.update();
      this.updateAlt();
      int num = d <= 2.5 ? 1 : (d <= 6.0 ? 2 : 4);
      int num2 = i;
      int num3 = j;
      int num4 = k;
      if (num >= 2) {
         this.asz.matches((j + 1) / 2, (k + 1) / 2);
         this.apply(num2, this.asz, asF, false);
         num2 = this.asz.Wn;
         num3 = this.asz.count;
         num4 = this.asz.xB;
      }

      if (num >= 4) {
         this.asA.matches((j + 3) / 4, (k + 3) / 4);
         this.apply(num2, this.asA, asF, false);
         num2 = this.asA.Wn;
         num3 = this.asA.count;
         num4 = this.asA.xB;
      }

      this.asB.matches(num3, num4);
      this.asC.matches(num3, num4);
      double dVal = d * num3 / j;
      this.apply(num2, this.asB, dVal, 1.0 / num3, 0.0);
      this.apply(this.asB.Wn, this.asC, dVal, 0.0, 1.0 / num4);
      return this.asC;
   }

   public void apply(int i, int j, int k, double d, double e) {
      if (!(e <= 0.001)) {
         this.update();
         this.updateAlt();
         this.asE.apply(i, j, k);
         this.asD.matches(j, k);
         GL33C.glBindFramebuffer(36008, this.asE.afh);
         GL33C.glBindFramebuffer(36009, this.asD.afh);
         GL33C.glBlitFramebuffer(0, 0, j, k, 0, 0, j, k, 16384, 9728);
         DrawComponent5 drawComponent5 = d < 0.3 ? this.asD : this.compute(this.asD.Wn, j, k, d);
         this.updateAlt();
         this.apply(drawComponent5.Wn, this.asE, new double[]{1.0, 1.0, 1.0, e}, true, true);
      }
   }
}
