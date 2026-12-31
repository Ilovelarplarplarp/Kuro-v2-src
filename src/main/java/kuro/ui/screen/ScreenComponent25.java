package kuro.ui.screen;

import kuro.module.registry.RegistryMode;
import net.minecraft.client.util.Window;

public final class ScreenComponent25 {
   public static final int ahx = RegistryMode.REFARRAY.length + 1;
   public static final int ahy = ahx * 150 + (ahx + 1) * 7;
   public static final int ahz = 400;

   public static float computeFloatMain(Window window) {
      return (float)(Math.min(window.getFramebufferWidth() / 1600.0F, window.getFramebufferHeight() / 900.0F) * Math.min(ScreenComponent20.abs, 1.15));
   }

   public static float computeFloat(Window window) {
      return (float)(computeFloat(window.getFramebufferWidth(), window.getFramebufferHeight()) * ScreenComponent20.abt);
   }

   public static float computeFloat(int i, int j) {
      return Math.min(Math.max(1, i) / 1920.0F, Math.max(1, j) / 1080.0F);
   }

   public static float computeFloatAlt(Window window) {
      return Math.max(computeFloat(window), Math.min(1.0F, window.getFramebufferWidth() / 1000.0F));
   }

   public static float computeFloatNext(Window window) {
      return computeFloat(window) / window.getScaleFactor();
   }

   public static int computeInt(Window window) {
      return (int)(window.getFramebufferWidth() / computeFloat(window));
   }

   public static int computeIntAlt(Window window) {
      return (int)(window.getFramebufferHeight() / computeFloat(window));
   }

   public static float computeFloatAlt(int i, int j) {
      return Math.min((float)Math.max(1, i) / ahy, Math.max(1, j) / 400.0F);
   }

   public static double computeDoubleAlt(Window window, double d, float f) {
      return computeDouble(d, window.getScaledWidth(), window.getFramebufferWidth(), f);
   }

   public static double computeDouble(Window window, double d, float f) {
      return computeDouble(d, window.getScaledHeight(), window.getFramebufferHeight(), f);
   }

   public static double computeDouble(double d, int i, int j, float f) {
      return d / Math.max(1, i) * j / f;
   }
}
