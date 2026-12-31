package kuro.ui.screen;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import kuro.module.registry.RegistryComponent;
import kuro.ui.model.TargetModule;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.PlayerSkinDrawer;
import net.minecraft.client.gui.hud.ChatHud;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.option.GameOptions;
import net.minecraft.text.OrderedText;
import net.minecraft.text.Style;
import net.minecraft.text.TextColor;
import net.minecraft.util.math.ColorHelper;

public final class ScreenComponent5 {
   public static final int aaI = 11;
   public static final int aaJ = -15855596;
   public static boolean flag;
   public static boolean flagAlt;
   public static boolean aaK;
   public static DrawContext aaq;
   public static float aaL;
   public static float aaM;
   public static float aaN;
   public static float aas;
   public static long aaO;
   public static final Map<String, String> aaP = new Part(64, 0.75F, true);

   public static boolean checkAlt() {
      TargetModule targetModule = RegistryComponent.REF.compute(TargetModule.class);
      return targetModule != null && targetModule.check_36() && targetModule.ref_35.getBoolean();
   }

   public static int getInt() {
      return flag ? 11 : 0;
   }

   public static void update() {
      aaO = System.nanoTime();
   }

   public static float computeFloat(long l) {
      float fVal = Math.clamp((float)l / 1.8E8F, 0.0F, 1.0F);
      return (1.0F - fVal) * (1.0F - fVal) * (1.0F - fVal) * 9.0F;
   }

   public static void apply(DrawContext drawContext) {
      if (checkAlt()) {
         flag = true;
         flagAlt = false;
         aaq = drawContext;
         drawContext.getMatrices().pushMatrix();
         drawContext.getMatrices().translate(0.0F, computeFloat(System.nanoTime() - aaO));
         ScreenComponent.apply(drawContext, "chat");
      }
   }

   public static void applyAlt(DrawContext drawContext) {
      if (flag) {
         flag = false;
         flagAlt = false;
         ScreenComponent.update();
         drawContext.getMatrices().popMatrix();
      }
   }

   public static void apply(int i, int j, int k, int l, int m) {
      if (i == -4) {
         float fVal = (m >>> 24) / 255.0F;
         if (!(fVal <= 0.02F)) {
            if (!flagAlt) {
               flagAlt = true;
               aaL = j;
               aaM = l;
               aaN = k;
               aas = fVal;
            } else {
               aaL = Math.min(aaL, j);
               aaM = Math.max(aaM, l);
               aaN = Math.max(aaN, k);
               aas = Math.max(aas, fVal);
            }
         }
      } else {
         int num = i >= 0 ? 11 : 0;
         ScreenComponent.apply(aaq, Math.min(i, k) + num, Math.min(j, l), Math.max(i, k) + num, Math.max(j, l), 1.5F, m);
      }
   }

   public static void apply(int i, float f, OrderedText orderedText) {
      aaK = false;
      if (flagAlt) {
         flagAlt = false;
         ScreenComponent.apply(aaq, -7.0F, aaL - 3.0F, aaN + 11.0F + 3.0F, aaM + 3.0F, 6.0F, ScreenComponent20.computeInt(-15855596, aas));
         ScreenComponent.applyAlt(aaq, -7.0F, aaL - 3.0F, aaN + 11.0F + 3.0F, aaM + 3.0F, 6.0F, 0.65F, ScreenComponent20.computeInt(587202559, aas));
      }

      ClientPlayNetworkHandler clientPlayNetworkHandler = MinecraftClient.getInstance().getNetworkHandler();
      if (clientPlayNetworkHandler != null && !(f <= 0.02F)) {
         StringBuilder sb = new StringBuilder();
         orderedText.accept((ix, style, j) -> {
            sb.appendCodePoint(j);
            return true;
         });
         if (ScreenComponent.matches(sb.toString())) {
            float[] fValArr = new float[]{11.0F};
            StringBuilder sb2 = new StringBuilder();
            Style[] styleArr = new Style[]{null};
            Runnable task = () -> {
               if (!sb2.isEmpty()) {
                  TextColor elem = styleArr[0].getColor();
                  boolean elem2 = styleArr[0].isBold();
                  ScreenComponent.apply(
                     aaq, sb2.toString(), fValArr[0], i - 0.5F, 8.5F, ColorHelper.withAlpha(f, elem == null ? 16777215 : elem.getRgb()), elem2, true
                  );
                  fValArr[0] += ScreenComponent.computeFloat(sb2.toString(), 8.5F, elem2);
                  sb2.setLength(0);
               }
            };
            orderedText.accept((ix, style, j) -> {
               if (styleArr[0] != null && !style.equals(styleArr[0])) {
                  task.run();
               }

               styleArr[0] = style;
               sb2.appendCodePoint(j);
               return true;
            });
            task.run();
            aaK = true;
         }

         String str = aaP.computeIfAbsent(sb.toString(), string -> {
            String str2 = formatText(string, clientPlayNetworkHandler.getPlayerList().stream().map(playerListEntry -> playerListEntry.getProfile().name()).toList());
            return str2 == null ? "" : str2;
         });
         PlayerListEntry playerListEntry2 = str.isEmpty() ? null : clientPlayNetworkHandler.getPlayerListEntry(str);
         if (playerListEntry2 != null) {
            apply(aaq, playerListEntry2, i, ColorHelper.withAlpha(f, 16777215));
         }
      }
   }

   public static void apply(DrawContext drawContext, PlayerListEntry playerListEntry, int i, int j) {
      PlayerSkinDrawer.draw(drawContext, playerListEntry.getSkinTextures(), 0, i, 8, j);
   }

   public static boolean check() {
      return flag && aaK;
   }

   public static int getIntAlt() {
      GameOptions gameOptions = MinecraftClient.getInstance().options;
      return (int)Math.ceil((ChatHud.getWidth((Double)gameOptions.getChatWidth().getValue()) + 11 + 14) * (Double)gameOptions.getChatScale().getValue());
   }

   public static void apply(DrawContext drawContext, int i, int j, int k, int l) {
      ScreenComponent.apply(drawContext, "chatbar");

      try {
         ScreenComponent.apply(drawContext, i, j - 1, k, l + 1, 7.0F, -804384748);
         ScreenComponent.applyAlt(drawContext, i, j - 1, k, l + 1, 7.0F, 0.65F, 587202559);
      } finally {
         ScreenComponent.update();
      }
   }

   public static String formatText(String string, Collection<String> collection) {
      String str = null;
      int num = 40;

      for (String str2 : collection) {
         if (str2 != null && !str2.isEmpty()) {
            for (int num2 = string.indexOf(str2); num2 >= 0 && num2 < num; num2 = string.indexOf(str2, num2 + 1)) {
               int num3 = num2 + str2.length();
               if ((num2 == 0 || !matches(string.charAt(num2 - 1))) && (num3 >= string.length() || !matches(string.charAt(num3))) && matches(string, num3)) {
                  str = str2;
                  num = num2;
                  break;
               }
            }
         }
      }

      return str;
   }

   public static boolean matches(String string, int i) {
      for (int num = i; num < Math.min(string.length(), i + 12); num++) {
         if (":>»›→➜➤|".indexOf(string.charAt(num)) >= 0) {
            return true;
         }
      }

      return false;
   }

   public static boolean matches(char c) {
      return Character.isLetterOrDigit(c) || c == '_';
   }

   public static class Part extends LinkedHashMap<String, String> {
      public Part(int i, float f, boolean bl) {
         super(i, f, bl);
      }

      @Override
      public boolean removeEldestEntry(Entry<String, String> entry) {
         return this.size() > 256;
      }
   }
}
