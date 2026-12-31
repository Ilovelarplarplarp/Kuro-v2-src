package kuro.module.render;

import org.lwjgl.opengl.GL;

public final class RenderComponent2 {
   public static final RenderComponent7 Ec = new RenderComponent7();

   public static boolean checkAlt() {
      return true;
   }

   public static RenderApi get() {
      return Ec;
   }

   public static boolean check() {
      try {
         return GL.getCapabilities().OpenGL33;
      } catch (IllegalStateException | LinkageError linkageError) {
         return false;
      }
   }

   public static void update() {
      System.out.println("[KuroPlus/Render] Active 2D renderer: NanoVG (OpenGL)");
   }
}
