package kuro.module.visual;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import kuro.ProtectedClient;
import org.lwjgl.opengl.GL20;

public final class VisualComponent12 {
   public static int computeInt(String string, String string2) {
      String str = formatText(string);
      String str2 = formatText(string2);
      if (str != null && str2 != null) {
         int num = GL20.glCreateShader(35632);
         int num2 = GL20.glCreateShader(35633);
         GL20.glShaderSource(num, str);
         GL20.glShaderSource(num2, str2);
         GL20.glCompileShader(num);
         GL20.glCompileShader(num2);
         if (matches(num, string)) {
            GL20.glDeleteShader(num);
            GL20.glDeleteShader(num2);
            return -1;
         } else if (matches(num2, string2)) {
            GL20.glDeleteShader(num);
            GL20.glDeleteShader(num2);
            return -1;
         } else {
            int num3 = GL20.glCreateProgram();
            GL20.glAttachShader(num3, num);
            GL20.glAttachShader(num3, num2);
            GL20.glLinkProgram(num3);
            int num4 = GL20.glGetProgrami(num3, 35714);
            if (num4 == 0) {
               String str3 = GL20.glGetProgramInfoLog(num3, 8192);
               System.err.println("[Kuro+][mobile] Program link failed (" + string + " + " + string2 + "): " + str3);
               GL20.glDeleteShader(num);
               GL20.glDeleteShader(num2);
               GL20.glDeleteProgram(num3);
               return -1;
            } else {
               GL20.glDeleteShader(num);
               GL20.glDeleteShader(num2);
               return num3;
            }
         }
      } else {
         System.err.println("[Kuro+][mobile] Failed to find shader sources: " + string + " / " + string2);
         return -1;
      }
   }

   public static boolean matches(int i, String string) {
      boolean flag = GL20.glGetShaderi(i, 35713) == 1;
      if (flag) {
         return false;
      }

      String str = GL20.glGetShaderInfoLog(i, 8192);
      System.err.println("[Kuro+][mobile] Error compiling shader: " + string);
      System.err.println("----------------------------------------");
      System.err.println(str);
      return true;
   }

   public static InputStream computeInputStream(String string) {
      String str = string.startsWith("/") ? string.substring(1) : string;
      String str2 = "/" + str;
      InputStream inStream = VisualComponent12.class.getClassLoader().getResourceAsStream(str);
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

      inStream = VisualComponent12.class.getResourceAsStream(str2);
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

   public static String formatText(String string) {
      String str = string.startsWith("/") ? string.substring(1) : string;
      String[] strArr = new String[]{"assets/kuroplus/mobile/shaders/" + str, str};

      for (String str2 : strArr) {
         try (InputStream inStream = computeInputStream(str2)) {
            if (inStream != null) {
               return new String(inStream.readAllBytes(), StandardCharsets.UTF_8);
            }
         } catch (Exception err2) {
         }
      }

      System.err.println("[kuroplus-mobile] Could not find shader resource: " + string);
      return null;
   }
}
