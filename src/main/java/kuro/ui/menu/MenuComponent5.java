package kuro.ui.menu;

import java.util.Map;
import java.util.WeakHashMap;
import kuro.mixin.SliderWidgetAccessor;
import kuro.render.draw.DrawComponent8;
import kuro.render.draw.DrawComponent9;
import kuro.render.draw.DrawData;
import kuro.render.draw.DrawData2;
import kuro.render.gui.GuiComponent18;
import kuro.ui.theme.ThemeComponent9;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.ParentElement;
import net.minecraft.client.gui.screen.ConfirmScreen;
import net.minecraft.client.gui.screen.GameMenuScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.CheckboxWidget;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.gui.widget.EntryListWidget;
import net.minecraft.client.gui.widget.PressableWidget;
import net.minecraft.client.gui.widget.SliderWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.gui.widget.TextIconButtonWidget;
import net.minecraft.client.gui.widget.Widget;

public final class MenuComponent5 {
   public static final ThemeComponent9 VH = new ThemeComponent9("menu-style");
   public static final Map<Object, double[]> VI = new WeakHashMap<>();
   public static final Map<Screen, Long> VJ = new WeakHashMap<>();
   public static long VK = -1L;
   public static final Map<Object, Long> VL = new WeakHashMap<>();
   public static long Su;
   public static final Map<Object, Long> VM = new WeakHashMap<>();
   public static Screen VN;
   public static int VO = 6;
   public static int VP = 9;

   public static boolean matchesAlt(Screen screen) {
      if (screen == null || MenuComponent6.check() || screen instanceof MenuScreen2 || Connecting.matches(screen)) {
         return false;
      } else {
         return MinecraftClient.getInstance().world == null ? true : matches(screen);
      }
   }

   public static boolean matches(Screen screen) {
      String str = screen.getClass().getName();
      return screen instanceof GameMenuScreen
         || str.equals("net.minecraft.client.gui.screens.ShareToLanScreen")
         || screen instanceof ConfirmScreen
         || str.startsWith("net.minecraft.client.gui.screens.options.")
         || str.startsWith("net.minecraft.client.gui.screens.packs.")
         || str.startsWith("net.minecraft.client.gui.screens.telemetry.");
   }

   public static boolean matches(Object object) {
      Long longObj = VL.get(object);
      return longObj != null && longObj == Su && check();
   }

   public static boolean check() {
      return matchesAlt(GuiComponent18.computeScreen(MinecraftClient.getInstance()));
   }

   public static boolean matches(PressableWidget pressableWidget) {
      return !(pressableWidget instanceof CheckboxWidget);
   }

   public static void apply(Screen screen, DrawContext drawContext, int i, int j) {
      MinecraftClient minecraftClient = MinecraftClient.getInstance();
      int num = minecraftClient.getWindow().getFramebufferWidth();
      int num2 = minecraftClient.getWindow().getFramebufferHeight();
      double dVal = num / Math.max(1.0, screen.width);
      long longVal = System.nanoTime();
      double dVal2 = VK < 0L ? 0.0 : Math.min(0.1, (longVal - VK) / 1.0E9);
      VK = longVal;
      boolean flag = !VJ.containsKey(screen);
      double dVal3 = (longVal - VJ.computeIfAbsent(screen, screenx -> longVal)) / 1.0E9;
      long longVal2 = MenuComponent7.getLong();
      Su++;
      DrawComponent8 drawComponent8 = new DrawComponent8().get();

      try {
         DrawComponent9.updateNext();
         VH.apply(num, num2);
         VH.get().updateNext();
         DrawComponent9.apply(num, num2);
         DrawComponent9.updateSub();
         if (minecraftClient.world == null) {
            ImgModule.applyAlt(num, num2, 1.0);
         } else {
            DrawComponent9.apply(0.0, 0.0, num, num2, 0.0, new DrawData(0.0, 0.0, 0.0, 0.6 * computeDouble(dVal3, 0.0)));
         }

         apply(screen, dVal, dVal3);

         for (Element element2 : screen.children()) {
            apply(element2, dVal, dVal3, i, j, dVal2, 0);
         }

         DrawComponent9.update();
      } finally {
         drawComponent8.updateAlt();
      }

      VH.apply(drawContext);
      if (flag) {
         MenuComponent7.apply(screen.getClass().getSimpleName() + " first backdrop", longVal2);
      }
   }

   public static void apply(Element element, double d, double e, int i, int j, double f, int k) {
      if (k <= 6) {
         if (element instanceof EntryListWidget entryListWidget2) {
            VL.put(entryListWidget2, Su);
            apply(entryListWidget2, d, e, i, j, f);
            DrawComponent9.updateAlt();
            DrawComponent9.applyAlt(entryListWidget2.getX() * d, entryListWidget2.getY() * d, entryListWidget2.getWidth() * d, entryListWidget2.getHeight() * d);

            for (Object obj : entryListWidget2.children()) {
               if (obj instanceof ParentElement parentElement
                  && obj instanceof Widget widget2
                  && widget2.getY() + widget2.getHeight() >= entryListWidget2.getY()
                  && widget2.getY() <= entryListWidget2.getBottom()) {
                  for (Element element2 : parentElement.children()) {
                     apply(element2, d, e, i, j, f, k + 1);
                  }
               }
            }

            DrawComponent9.updateMain();
         } else if (element instanceof TextFieldWidget textFieldWidget2) {
            if (textFieldWidget2.visible) {
               apply(textFieldWidget2, d, e, f);
            }
         } else if (element instanceof SliderWidget sliderWidget2) {
            if (sliderWidget2.visible) {
               apply(sliderWidget2, d, e, f);
            }
         } else if (element instanceof PressableWidget pressableWidget2 && matches(pressableWidget2)) {
            if (pressableWidget2.visible) {
               apply(pressableWidget2, d, e, f);
            }
         } else if (element instanceof ParentElement parentElement2) {
            for (Element element3 : parentElement2.children()) {
               apply(element3, d, e, i, j, f, k + 1);
            }
         }
      }
   }

   public static void apply(SliderWidget sliderWidget, double d, double e, double f) {
      VL.put(sliderWidget, Su);
      boolean flag = sliderWidget.active;
      double dVal = computeDouble(sliderWidget, flag && sliderWidget.isSelected() ? 1.0 : 0.0, f, 16.0);
      double dVal2 = computeDouble(e, 0.12) * (flag ? 1.0 : 0.55);
      double dVal3 = sliderWidget.getX() * d;
      double dVal4 = sliderWidget.getY() * d;
      double dVal5 = sliderWidget.getWidth() * d;
      double dVal6 = sliderWidget.getHeight() * d;
      double dVal7 = 7.0 * d;
      double dVal8 = ((SliderWidgetAccessor)sliderWidget).kuro$value();
      DrawComponent9.updateAlt();
      DrawComponent9.apply(dVal2);
      DrawComponent9.apply(dVal3, dVal4, dVal5, dVal6, dVal7, new DrawData(1.0, 1.0, 1.0, 0.045 + 0.04 * dVal));
      DrawComponent9.apply(dVal3, dVal4, Math.max(2.0 * dVal7, dVal5 * dVal8), dVal6, dVal7, new DrawData(1.0, 1.0, 1.0, 0.08 + 0.05 * dVal));
      DrawComponent9.apply(dVal3, dVal4, dVal5, dVal6, dVal7, Math.max(1.0, d * 0.6), new DrawData(1.0, 1.0, 1.0, 0.08 + 0.12 * dVal));
      double dVal9 = dVal3 + Math.max(dVal7, Math.min(dVal5 - dVal7, dVal5 * dVal8));
      DrawComponent9.apply(dVal9 - 1.5 * d, dVal4 + dVal6 * 0.22, 3.0 * d, dVal6 * 0.56, 1.5 * d, new DrawData(1.0, 1.0, 1.0, 0.9));
      DrawData2 drawData2 = DrawData2.compute(11.5 * d, 600);
      boolean flag2 = sliderWidget.isSelected();
      apply(
         sliderWidget, drawData2, sliderWidget.getMessage().getString(), dVal3, dVal4, dVal5, dVal6, d, 0.0, flag2, new DrawData(1.0, 1.0, 1.0, flag ? 0.92 : 0.45)
      );
      DrawComponent9.updateMain();
   }

   public static double computeDouble(Object object, double d, double e, double f) {
      double[] dValArr = VI.computeIfAbsent(object, objectx -> new double[]{d});
      dValArr[0] += (d - dValArr[0]) * (1.0 - Math.exp(-e * f));
      return dValArr[0];
   }

   public static double computeDouble(double d, double e) {
      return ImgModule.computeDouble(ImgModule.computeDouble(d, e, e + 0.55));
   }

   public static void apply(Screen screen, double d, double e) {
      double dVal = computeDouble(e, 0.0);
      DrawComponent9.updateAlt();
      DrawComponent9.apply(dVal);
      double dVal2 = 12.0 * d;
      ImgModule.computeDouble(12.0 * d, (9.0 + 4.0 * (1.0 - dVal)) * d, dVal2, 0.9);
      DrawData2 drawData2 = DrawData2.compute(12.0 * d, 600);
      String str = screen == VN ? screen.getTitle().getString() : "";
      double dVal3 = (VO + VP / 2.0) * d - drawData2.getDoubleCore() / 2.0 + 4.0 * d * (1.0 - dVal);
      DrawComponent9.computeDoubleAlt(drawData2, str, screen.width * d / 2.0 - drawData2.computeDouble(str) / 2.0, dVal3, new DrawData(1.0, 1.0, 1.0, 0.92));
      DrawComponent9.updateMain();
   }

   public static void apply(EntryListWidget<?> entryListWidget, double d, double e, int i, int j, double f) {
      DrawComponent9.updateAlt();
      DrawComponent9.applyAlt(entryListWidget.getX() * d, entryListWidget.getY() * d, entryListWidget.getWidth() * d, entryListWidget.getHeight() * d);
      Object obj = entryListWidget.getSelectedOrNull();
      int num = 0;

      for (Object obj2 : entryListWidget.children()) {
         if (obj2 instanceof Widget widget2 && !(obj2 instanceof ParentElement)) {
            int num2 = widget2.getX();
            int num3 = widget2.getY();
            int num4 = widget2.getWidth();
            int num5 = widget2.getHeight();
            if (num3 + num5 >= entryListWidget.getY() && num3 <= entryListWidget.getBottom()) {
               if (widget2.getClass().getSimpleName().contains("Header")) {
                  num++;
               } else {
                  boolean flag = i >= num2
                     && i < num2 + num4
                     && j >= num3
                     && j < num3 + num5
                     && j >= entryListWidget.getY()
                     && j < entryListWidget.getBottom();
                  boolean flag2 = widget2 == obj;
                  double dVal = computeDouble(widget2, flag ? 1.0 : 0.0, f, 16.0);
                  double dVal2 = computeDouble(new MenuComponent5.Entry(widget2), flag2 ? 1.0 : 0.0, f, 14.0);
                  double dVal3 = computeDouble(e, 0.05 + 0.04 * Math.min(num, 12));
                  double dVal4 = (num2 - 2 + 10.0 * (1.0 - dVal3)) * d;
                  double dVal5 = (num3 + 1.5) * d;
                  double dVal6 = (num4 + 4) * d;
                  double dVal7 = Math.max(4, num5 - 3) * d;
                  DrawComponent9.updateAlt();
                  DrawComponent9.apply(dVal3);
                  DrawComponent9.apply(dVal4, dVal5, dVal6, dVal7, 9.0 * d, new DrawData(1.0, 1.0, 1.0, 0.035 + 0.03 * dVal + 0.045 * dVal2));
                  DrawComponent9.apply(
                     dVal4, dVal5, dVal6, dVal7, 9.0 * d, Math.max(1.0, d * 0.6), new DrawData(1.0, 1.0, 1.0, 0.07 + 0.06 * dVal + 0.2 * dVal2)
                  );
                  if (dVal2 > 0.01) {
                     double dVal8 = dVal7 * 0.5 * dVal2;
                     DrawComponent9.apply(
                        dVal4 + 3.0 * d, dVal5 + dVal7 / 2.0 - dVal8 / 2.0, 2.5 * d, dVal8, 1.25 * d, new DrawData(1.0, 1.0, 1.0, 0.9 * dVal2)
                     );
                  }

                  DrawComponent9.updateMain();
                  num++;
               }
            } else {
               num++;
            }
         } else {
            num++;
         }
      }

      DrawComponent9.updateMain();
   }

   public static void apply(TextFieldWidget textFieldWidget, double d, double e, double f) {
      VL.put(textFieldWidget, Su);
      double dVal = computeDouble(textFieldWidget, textFieldWidget.isFocused() ? 1.0 : 0.0, f, 16.0);
      double dVal2 = computeDouble(e, 0.08);
      double dVal3 = textFieldWidget.getX() * d;
      double dVal4 = textFieldWidget.getY() * d;
      double dVal5 = textFieldWidget.getWidth() * d;
      double dVal6 = textFieldWidget.getHeight() * d;
      DrawComponent9.updateAlt();
      DrawComponent9.apply(dVal2);
      DrawComponent9.apply(dVal3, dVal4, dVal5, dVal6, 7.0 * d, new DrawData(0.0, 0.0, 0.0, 0.25 + 0.1 * dVal));
      DrawComponent9.apply(dVal3, dVal4, dVal5, dVal6, 7.0 * d, Math.max(1.0, d * 0.6), new DrawData(1.0, 1.0, 1.0, 0.1 + 0.25 * dVal));
      DrawComponent9.updateMain();
   }

   public static void apply(PressableWidget pressableWidget, double d, double e, double f) {
      VL.put(pressableWidget, Su);
      boolean flag = pressableWidget.active;
      double dVal = computeDouble(pressableWidget, flag && pressableWidget.isSelected() ? 1.0 : 0.0, f, 16.0);
      double dVal2 = computeDouble(e, 0.12) * (flag ? 1.0 : 0.55);
      double dVal3 = pressableWidget.getX() * d;
      double dVal4 = pressableWidget.getY() * d;
      double dVal5 = pressableWidget.getWidth() * d;
      double dVal6 = pressableWidget.getHeight() * d;
      double dVal7 = 7.0 * d;
      DrawComponent9.updateAlt();
      DrawComponent9.apply(dVal2);
      DrawComponent9.apply(dVal3, dVal4, dVal5, dVal6, dVal7, new DrawData(1.0, 1.0, 1.0, 0.045 + 0.05 * dVal));
      DrawComponent9.apply(dVal3, dVal4, dVal5, dVal6, dVal7, Math.max(1.0, d * 0.6), new DrawData(1.0, 1.0, 1.0, 0.08 + 0.12 * dVal));
      if (!(pressableWidget instanceof TextIconButtonWidget)) {
         DrawData2 drawData2 = DrawData2.compute(11.5 * d, 600);
         boolean flag2 = pressableWidget.isSelected();
         apply(
            pressableWidget,
            drawData2,
            pressableWidget.getMessage().getString(),
            dVal3,
            dVal4,
            dVal5,
            dVal6,
            d,
            2.0 * d * dVal,
            flag2,
            new DrawData(1.0, 1.0, 1.0, flag ? 0.92 : 0.45)
         );
      }

      DrawComponent9.updateMain();
   }

   public static void apply(Object object, DrawData2 arg, String string, double d, double e, double f, double g, double h, double i, boolean bl, DrawData arg2) {
      double dVal = 6.0 * h;
      double dVal2 = f - 2.0 * dVal;
      double dVal3 = arg.computeDouble(string);
      double dVal4 = e + arg.computeDoubleAlt(g);
      if (dVal3 <= dVal2) {
         VM.remove(object);
         DrawComponent9.computeDouble(arg, string, d + f / 2.0 - dVal3 / 2.0 + i, dVal4, arg2);
      } else if (!bl) {
         VM.remove(object);
         String str = arg.formatText(string, dVal2);
         DrawComponent9.computeDouble(arg, str, d + f / 2.0 - arg.computeDouble(str) / 2.0 + i, dVal4, arg2);
      } else {
         long longVal = System.nanoTime();
         double dVal5 = (longVal - VM.computeIfAbsent(object, objectx -> longVal)) / 1.0E9;
         double dVal6 = dVal3 - dVal2;
         double dVal7 = 34.0 * h;
         double dVal8 = dVal6 / dVal7;
         double dVal9 = 0.6;
         double dVal10 = dVal5 % (2.0 * (dVal9 + dVal8));
         double dVal11;
         if (dVal10 < dVal9) {
            dVal11 = 0.0;
         } else if (dVal10 < dVal9 + dVal8) {
            dVal11 = ImgModule.computeDoubleMain((dVal10 - dVal9) / dVal8) * dVal6;
         } else if (dVal10 < 2.0 * dVal9 + dVal8) {
            dVal11 = dVal6;
         } else {
            dVal11 = (1.0 - ImgModule.computeDoubleMain((dVal10 - 2.0 * dVal9 - dVal8) / dVal8)) * dVal6;
         }

         DrawComponent9.updateAlt();
         DrawComponent9.applyAlt(d + dVal, e, dVal2, g);
         DrawComponent9.computeDouble(arg, string, d + dVal - dVal11, dVal4, arg2);
         DrawComponent9.updateMain();
      }
   }

   public static boolean matches(ClickableWidget clickableWidget) {
      Screen screen2 = GuiComponent18.computeScreen(MinecraftClient.getInstance());
      boolean flag = matchesAlt(screen2) && clickableWidget.getMessage().getString().equals(screen2.getTitle().getString());
      if (flag) {
         VN = screen2;
         VO = clickableWidget.getY();
         VP = clickableWidget.getHeight();
      }

      return flag;
   }

   public record Entry(Object VQ) {

      @Override
      public boolean equals(Object object) {
         return object instanceof MenuComponent5.Entry mapEntry && mapEntry.VQ == this.VQ;
      }

      @Override
      public int hashCode() {
         return System.identityHashCode(this.VQ);
      }

      public Object VQAlt() {
         return this.VQ;
      }
   }
}
