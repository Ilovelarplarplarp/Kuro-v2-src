package kuro.hud;

import java.text.Collator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent12;
import kuro.core.world.WorldComponent6;
import kuro.core.world.WorldComponent8;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.render.draw.DrawComponent8;
import kuro.render.draw.DrawComponent9;
import kuro.render.draw.DrawData;
import kuro.render.draw.DrawData2;
import kuro.ui.layout.LayoutApi;
import kuro.ui.layout.LayoutComponent2;
import kuro.ui.layout.LayoutComponent5;
import kuro.ui.layout.LayoutComponent6;
import kuro.ui.theme.ThemeComponent15;
import kuro.ui.theme.ThemeComponent23;
import kuro.ui.theme.ThemeComponent9;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.Window;

public final class HudComponent2 {
   public static final HudComponent2 aiz = new HudComponent2();
   public static final Set<String> aiA = Set.of("arraylists", "clickgui", "watermark");
   public static final DrawData2 aiB = DrawData2.computeNext(8.5);
   public static final DrawData aiC = DrawData.compute(255, 255, 255, 0.32);
   public static final double aiD = 5.0;
   public static final double aiE = ThemeComponent23.arM.getDoubleCore() + 6.0;
   public final Map<String, HudComponent2.Part> aiF = new LinkedHashMap<>();
   public final LayoutComponent6 aiG = LayoutComponent6.compute(300.0, LayoutApi.PX);
   public final ThemeComponent9 aiH = new ThemeComponent9("hud");
   public final Collator aiI = Collator.getInstance(Locale.ENGLISH);
   public String aiJ = "";
   public String aeu = "";

   public void apply(String string) {
      this.aeu = string;
   }

   public static RegistryComponent4 compute(String string) {
      return RegistryComponent.REF.compute(string);
   }

   public static boolean matches(String string) {
      RegistryComponent4 registryComponent4 = compute(string);
      return registryComponent4 != null && registryComponent4.check_36();
   }

   public List<String> getList() {
      ArrayList list = new ArrayList();

      for (RegistryComponent4 registryComponent4 : RegistryComponent.REF.getListAlt()) {
         if (!aiA.contains(registryComponent4.getTextNext().toLowerCase(Locale.ROOT))) {
            list.add(registryComponent4.getTextNext());
         }
      }

      RegistryComponent4 registryComponent42 = compute("ArrayLists");
      boolean flag = registryComponent42 != null && registryComponent42.computeMain("Sort") instanceof WorldComponent12 worldComponent12 && !worldComponent12.getTextMain().equals("Length");
      HashMap map = new HashMap();

      for (String str : (Iterable<String>)list) {
         map.put(str, ThemeComponent23.arM.computeDouble(str));
      }

      list.sort((string, string2) -> {
         int num = flag ? 0 : Double.compare((Double)map.get(string2), (Double)map.get(string));
         return num != 0 ? num : this.aiI.compare(string, string2);
      });
      return list;
   }

   public void apply(boolean bl) {
      double dVal = LayoutComponent2.getDouble();
      List list = this.getList();
      this.aiJ = String.join("\n", list);
      HashMap map = new HashMap();
      HashMap map2 = new HashMap();

      for (HudComponent2.Part part : this.aiF.values()) {
         map.put(part.aiK, part.computeDouble(dVal));
         map2.put(part.aiK, part.getDouble());
      }

      int num = 0;

      for (HudComponent2.Part part2 : this.aiF.values()) {
         if (!list.contains(part2.aiK) && !part2.aiN) {
            part2.aiN = true;
            part2.aiO = null;
            part2.aiQ = null;
            part2.aiM = (Double)map2.get(part2.aiK);
            part2.aiP = new LayoutComponent5(260.0, bl ? num++ * 16 : 0.0, LayoutApi.PW, LayoutComponent5.Mode.PA, false);
            part2.aiP.updateAlt();
         }
      }

      ArrayList list2 = new ArrayList();
      LinkedHashMap map3 = new LinkedHashMap();

      for (int num2 = 0; num2 < list.size(); num2++) {
         String str = (String)list.get(num2);
         HudComponent2.Part part3 = this.aiF.get(str);
         if (part3 == null) {
            part3 = new HudComponent2.Part(str);
            list2.add(str);
         } else if (part3.aiN) {
            part3.aiN = false;
            part3.aiP = null;
            part3.aiO = null;
            part3.aiQ = null;
         } else {
            part3.aiQ = null;
         }

         part3.aiL = num2 * aiE;
         map3.put(str, part3);
      }

      for (HudComponent2.Part part4 : this.aiF.values()) {
         if (part4.aiN) {
            map3.putIfAbsent(part4.aiK, part4);
         }
      }

      this.aiF.clear();
      this.aiF.putAll(map3);
      int num3 = 0;

      for (String str2 : (Iterable<String>)list) {
         HudComponent2.Part part5 = this.aiF.get(str2);
         if (list2.contains(str2)) {
            part5.aiO = new LayoutComponent5(420.0, bl ? 120 + num3++ * 28 : 0.0, LayoutApi.PU, LayoutComponent5.Mode.PB, false);
            part5.aiO.updateAlt();
         } else {
            double dVal2 = (Double)map.get(str2) - part5.aiL;
            if (Math.abs(dVal2) > 0.5) {
               part5.aiR = dVal2;
               part5.aiQ = new LayoutComponent5(460.0, LayoutApi.PU, LayoutComponent5.Mode.Pz);
               part5.aiQ.updateAlt();
            }
         }
      }
   }

   public static double getDoubleAlt() {
      double dVal = MinecraftClient.getInstance().getWindow().getScaleFactor() / 2.0;
      RegistryComponent4 registryComponent4 = compute("ClickGUI");
      double dVal2 = registryComponent4 != null && registryComponent4.computeMain("HUD Scale") instanceof WorldComponent10 worldComponent10 ? worldComponent10.getDoubleMain() / 100.0 : 1.3;
      return Math.max(0.5, dVal * dVal2);
   }

   public void apply(double d, int i, int j) {
      double dVal = getDoubleAlt();
      DrawComponent9.updateAlt();
      DrawComponent9.applyAlt(dVal, dVal);

      try {
         this.apply(d, i / dVal, j / dVal);
      } finally {
         DrawComponent9.updateMain();
      }
   }

   public void apply(double d, double e, double f) {
      if (!String.join("\n", this.getList()).equals(this.aiJ)) {
         this.apply(false);
      }

      this.aiF.values().removeIf(arg -> arg.aiN && arg.aiP != null && arg.aiP.matches(d));
      double dVal = this.aiG.computeDouble(matches("ArrayLists") ? 1.0 : 0.0, d);
      if (dVal <= 0.001) {
         HudComponent.applyAlt("arraylist");
      } else {
         RegistryComponent4 registryComponent4 = compute("ArrayLists");
         DrawData drawData = ThemeComponent23.getAlt();
         DrawData drawData2 = DrawData.compute(0, 0, 0, 0.45);
         boolean flag = true;
         if (registryComponent4 != null) {
            if (registryComponent4.computeMain("Color") instanceof WorldComponent6 worldComponent6) {
               int num = worldComponent6.getInteger();
               drawData = new DrawData((num >> 16 & 0xFF) / 255.0, (num >> 8 & 0xFF) / 255.0, (num & 0xFF) / 255.0, 1.0);
            }

            if (registryComponent4.computeMain("Background") instanceof WorldComponent8 worldComponent8) {
               flag = worldComponent8.getBoolean();
            }

            if (registryComponent4.computeMain("Background Color") instanceof WorldComponent6 worldComponent62) {
               int num2 = worldComponent62.getInteger();
               drawData2 = new DrawData((num2 >> 16 & 0xFF) / 255.0, (num2 >> 8 & 0xFF) / 255.0, (num2 & 0xFF) / 255.0, (num2 >>> 24) / 255.0);
            }
         }

         HudComponent.Part part = HudComponent.computeAlt("arraylist");
         double dVal2 = getDouble() / Math.max(1.0E-4, getDoubleAlt());
         double dVal3 = part.ajQ * dVal2;
         double dVal4 = part.ajR * dVal2;
         DrawComponent9.updateAlt();
         DrawComponent9.apply(dVal);
         DrawComponent9.apply(dVal3, dVal4);
         double dVal5 = e - 14.0;
         double dVal6 = 0.0;
         double dVal7 = 0.0;

         for (HudComponent2.Part part2 : this.aiF.values()) {
            double dVal8 = 1.0;
            double dVal9 = 0.0;
            if (part2.aiN && part2.aiP != null) {
               double dVal10 = part2.aiP.computeDoubleNext(d);
               if (!Double.isNaN(dVal10)) {
                  dVal8 = 1.0 - dVal10;
                  dVal9 = 28.0 * dVal10;
               }
            } else if (part2.aiO != null) {
               double dVal11 = part2.aiO.computeDoubleNext(d);
               if (!Double.isNaN(dVal11)) {
                  dVal8 = dVal11;
                  dVal9 = 28.0 * (1.0 - dVal11);
               }
            }

            if (!(dVal8 <= 0.001)) {
               double dVal12 = 14.0 + part2.computeDouble(d);
               double dVal13 = ThemeComponent23.arM.computeDouble(part2.aiK);
               double dVal14 = dVal13 + 19.0 + 2.0;
               dVal6 = Math.max(dVal6, dVal14);
               dVal7 = Math.max(dVal7, dVal12 + aiE - 14.0);
               DrawComponent9.updateAlt();
               DrawComponent9.apply(dVal8);
               if (dVal9 != 0.0 || part2.aiQ != null) {
                  DrawComponent9.updateSub();
               }

               DrawComponent9.apply(dVal9, 0.0);
               if (flag) {
                  DrawComponent9.apply(dVal5 - dVal14, dVal12, dVal14, aiE, 0.0, drawData2);
               }

               DrawComponent9.apply(dVal5 - 2.0, dVal12, 2.0, aiE, 0.0, drawData);
               DrawComponent9.computeDoubleAlt(ThemeComponent23.arM, part2.aiK, dVal5 - dVal14 + 10.0, dVal12 + 3.0, ThemeComponent23.compute("#e8e8ee"));
               DrawComponent9.updateMain();
            }
         }

         DrawComponent9.updateMain();
         if (dVal6 > 0.0) {
            double dVal15 = 1.0 / dVal2;
            HudComponent.apply(
               "arraylist", (float)((dVal5 - dVal6 + dVal3) * dVal15), (float)((14.0 + dVal4) * dVal15), (float)(dVal6 * dVal15), (float)(dVal7 * dVal15)
            );
         } else {
            HudComponent.applyAlt("arraylist");
         }
      }
   }

   public static double getDouble() {
      Window window = MinecraftClient.getInstance().getWindow();
      return (double)window.getFramebufferWidth() / Math.max(1, window.getScaledWidth());
   }

   public void apply(DrawContext drawContext) {
      MinecraftClient minecraftClient = MinecraftClient.getInstance();
      if (!minecraftClient.options.hudHidden && !ThemeComponent15.aki.checkAlt()) {
         Window window = minecraftClient.getWindow();
         int num = window.getFramebufferWidth();
         int num2 = window.getFramebufferHeight();
         DrawComponent8 drawComponent8 = new DrawComponent8().get();

         try {
            DrawComponent9.updateNext();
            this.aiH.apply(num, num2);
            this.aiH.get().updateNext();
            DrawComponent9.apply(num, num2);
            this.apply(LayoutComponent2.getDouble(), num, num2);
            if (minecraftClient.player != null && !this.aeu.isEmpty()) {
               double dVal = Math.max(1.0, window.getScaleFactor() / 2.0);
               DrawComponent9.updateAlt();
               DrawComponent9.applyAlt(dVal, dVal);
               DrawComponent9.computeDoubleAlt(aiB, this.aeu, num / dVal - 5.0 - aiB.computeDouble(this.aeu), num2 / dVal - 5.0 - aiB.getDoubleCore(), aiC);
               DrawComponent9.updateMain();
            }

            DrawComponent9.update();
         } finally {
            drawComponent8.updateAlt();
         }

         this.aiH.apply(drawContext);
      }
   }

   public static final class Part {
      public final String aiK;
      public double aiL;
      public double aiM;
      public boolean aiN;
      public LayoutComponent5 aiO;
      public LayoutComponent5 aiP;
      public LayoutComponent5 aiQ;
      public double aiR;

      public Part(String string) {
         this.aiK = string;
      }

      public double getDouble() {
         return this.aiN ? this.aiM : this.aiL;
      }

      public double computeDouble(double d) {
         double dVal = this.getDouble();
         if (this.aiQ != null) {
            double dVal2 = this.aiQ.computeDoubleNext(d);
            if (!Double.isNaN(dVal2)) {
               dVal += this.aiR * (1.0 - dVal2);
            }
         }

         return dVal;
      }
   }
}
