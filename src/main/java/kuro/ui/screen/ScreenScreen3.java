package kuro.ui.screen;

import java.util.ArrayList;
import java.util.List;
import java.util.function.DoubleConsumer;
import kuro.core.id.IdComponent3;
import kuro.core.world.WorldComponent;
import kuro.core.world.WorldComponent5;
import kuro.hud.widget.WidgetComponent4;
import kuro.module.client.ClickGUIModule;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gl.GlComponent3;
import kuro.render.gui.GuiComponent18;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.util.Window;
import net.minecraft.text.Text;
import net.minecraft.util.Util;

public class ScreenScreen3 extends Screen {
   public static final RegistryMode[] adl = RegistryMode.REFARRAY;
   public static final List<ScreenComponent21> adm = new ArrayList<>();
   public static Configs adn;
   public static int ado = -1;
   public static int adp = -1;
   public static int adq = -1;
   public static boolean adr;
   public final ScreenComponent8 ads = new ScreenComponent8();
   public float amount = 1.0F;
   public float adt = 1.0F;
   public int adu;
   public int adv;
   public long longVal;
   public float adw;
   public boolean adx;
   public boolean ady = true;
   public ScreenComponent21 adz;
   public double adA;
   public double adB;
   public DoubleConsumer adC;
   public Object SF;
   public WorldComponent5 SG;
   public final ScreenComponent7 adD = new ScreenComponent7(64);
   public String adE;
   public boolean adF;

   public ScreenScreen3() {
      super(Text.literal("Kuro+"));
   }

   public static void updateCore() {
      MinecraftClient minecraftClient = MinecraftClient.getInstance();
      if (!(GuiComponent18.computeScreen(minecraftClient) instanceof ScreenScreen3)) {
         GuiComponent18.apply(minecraftClient, new ScreenScreen3());
      }
   }

   public List<ScreenComponent21> getList() {
      return adm;
   }

   public void update() {
      int num = RegistryComponent.REF.getList().size();
      if (num != ado || adm.isEmpty()) {
         ado = num;
         adm.clear();

         for (RegistryMode registryMode : adl) {
            adm.add(new ScreenComponent11(registryMode));
         }

         adn = new Configs();
         adm.add(adn);
         adq = -1;
         adp = -1;
      }
   }

   public void updateExtra() {
      ScreenComponent20.update();
   }

   public void applyAlt(DrawContext drawContext, int i, int j) {
      ScreenComponent.applyNext(drawContext, 0.0F, 0.0F, this.adu, this.adv, 1880102435);
   }

   public int computeInt(ScreenComponent21 arg) {
      return Math.max(arg.countAlt + 42, (int)(this.adv * 0.79F));
   }

   public void apply(DrawContext drawContext, int i, int j) {
      boolean flag2 = this.matches(i, j);
      ScreenComponent.apply(drawContext, 24.0F, 24.0F, 112.0F, 54.0F, 8.0F, flag2 ? -265673157 : -602597857);
      ScreenComponent.applyAlt(drawContext, 24.0F, 24.0F, 112.0F, 54.0F, 8.0F, 0.7F, ScreenComponent20.computeInt(ScreenComponent20.count, 0.15F));
      ScreenComponent20.applyNext(drawContext, this.textRenderer, "×  Close", 68, 34, -1184270);
      ScreenComponent.apply(drawContext, 138.0F, 39.0F, 30.0F, false);
      ScreenComponent.apply(drawContext, this.adu - 166, 24.0F, this.adu - 24, 54.0F, 8.0F, -602597857);
      ScreenComponent.applyAlt(
         drawContext, this.adu - 166, 24.0F, this.adu - 24, 54.0F, 8.0F, 0.7F, ScreenComponent20.computeInt(ScreenComponent20.count, 0.35F)
      );
      ScreenComponent.apply(drawContext, this.adu - 150, 39.0F, 4.0F, ScreenComponent20.count);
      ScreenComponent20.applyNext(drawContext, this.textRenderer, "Theme editor", this.adu - 92, 34, -1184270);
   }

   public boolean matches(double d, double e) {
      return d >= 24.0 && d < 112.0 && e >= 24.0 && e < 54.0;
   }

   public void close() {
      GuiComponent18.apply(this.client, null);
   }

   public void updateNext() {
   }

   public boolean check() {
      return adn != null && this.getList().contains(adn);
   }

   public void init() {
      this.updateExtra();
      this.update();
      if (this.ady && this.getClass() == ScreenScreen3.class) {
         this.ady = false;
         adr = false;
         adq = -1;
         adp = -1;

         for (ScreenComponent21 screenComponent21 : this.getList()) {
            screenComponent21.afZ = false;
            screenComponent21.aga.apply(1.0F);
            screenComponent21.QR = 0;
            if (screenComponent21 instanceof ScreenComponent11 screenComponent11) {
               screenComponent11.update();
            }
         }
      }

      if (this.check()) {
         adn.update();
         adn.aaA.flag = false;
      }

      this.updateSub();
      if (this.longVal == 0L) {
         this.longVal = Util.getMeasuringTimeMs();
      }
   }

   public void updateSub() {
      Window window = this.client.getWindow();
      this.adt = ScreenComponent25.computeFloatMain(window);
      this.amount = this.adt / window.getScaleFactor();
      this.adu = (int)(window.getFramebufferWidth() / this.adt);
      this.adv = (int)(window.getFramebufferHeight() / this.adt);
      this.updateAlt();
   }

   public void updateAlt() {
      if (adp != this.adu || adq != this.adv) {
         adp = this.adu;
         adq = this.adv;
         if (!adr) {
            int num = adm.size();

            for (int num2 = 0; num2 < num; num2++) {
               ScreenComponent4.Entry mapEntry = ScreenComponent4.compute(this.adu, this.adv, num, num2, 150);
               adm.get(num2).count = mapEntry.aaxAlt();
               adm.get(num2).countAlt = mapEntry.getInt();
            }

            adr = MenuPositionsConfig.matches(adm, this.adu, this.adv);
         } else {
            for (ScreenComponent21 screenComponent21 : adm) {
               screenComponent21.count = Math.max(0, Math.min(screenComponent21.count, this.adu - 150));
               screenComponent21.countAlt = Math.max(0, Math.min(screenComponent21.countAlt, this.adv - 42));
            }
         }
      }
   }

   public void removed() {
      this.updateMain();
      if (adr) {
         MenuPositionsConfig.apply(adm, this.adu, this.adv);
      }

      WidgetComponent4.get().updateExtra();
   }

   public double computeDoubleAlt(double d) {
      return ScreenComponent25.computeDoubleAlt(this.client.getWindow(), d, this.adt);
   }

   public double computeDouble(double d) {
      return ScreenComponent25.computeDouble(this.client.getWindow(), d, this.adt);
   }

   public float getFloat() {
      return this.adw;
   }

   public String getText() {
      return this.ads.getText();
   }

   public Object getObject() {
      return this.SF;
   }

   public WorldComponent5 get() {
      return this.SG;
   }

   public String getTextAlt() {
      return this.adD.getText();
   }

   public void apply(String string) {
      this.adE = string;
   }

   public boolean matches(float f, float g, float h, float i) {
      for (ScreenComponent21 screenComponent21 : this.getList()) {
         if (screenComponent21.count * this.amount < h
            && (screenComponent21.count + 150) * this.amount > f
            && screenComponent21.countAlt * this.amount < i
            && (screenComponent21.countAlt + screenComponent21.getInt()) * this.amount > g) {
            return true;
         }
      }

      return false;
   }

   public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
   }

   public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
      this.adx = true;
      this.update();
      long longVal2 = Util.getMeasuringTimeMs();
      this.adw = Math.min((float)(longVal2 - this.longVal) / 1000.0F, 0.1F);
      this.longVal = longVal2;
      this.updateExtra();
      this.updateSub();
      Window window = this.client.getWindow();
      int num = (int)this.computeDoubleAlt(this.client.mouse.getScaledX(window));
      int num2 = (int)this.computeDouble(this.client.mouse.getScaledY(window));
      this.adE = null;
      ScreenComponent.apply(context, "gui");
      context.getMatrices().pushMatrix();

      try {
         ScreenComponent6.apply("gui", () -> this.applyMain(context, num, num2));
      } finally {
         context.getMatrices().popMatrix();
         ScreenComponent.update();
         this.updateNext();
      }
   }

   public void applyMain(DrawContext drawContext, int i, int j) {
      drawContext.getMatrices().scale(this.amount, this.amount);
      this.applyAlt(drawContext, i, j);
      int num = 0;
      boolean flag2 = this.adz == null && this.adC == null;

      for (ScreenComponent21 screenComponent21 : this.getList()) {
         screenComponent21.apply(drawContext, this.textRenderer, this, flag2 ? i : -1, flag2 ? j : -1);
         if (screenComponent21 instanceof ScreenComponent11 screenComponent11) {
            num += screenComponent11.computeInt(this.getText());
         }
      }

      int num2 = (int)(this.adv * 0.855F);
      this.ads.apply(drawContext, this.textRenderer, this.adu, num2, num);
      if (this.adE != null && !this.adE.isBlank()) {
         String str = ScreenComponent20.formatText(this.textRenderer, this.adE, Math.min(this.adu - 20, 360));
         ScreenComponent20.applyNext(drawContext, this.textRenderer, str, this.adu / 2, num2 - 17 - 13, ScreenComponent20.computeInt(-1184270, 0.85F));
      }

      this.apply(drawContext, i, j);
   }

   public boolean shouldPause() {
      return false;
   }

   public void apply(ScreenComponent21 arg, double d, double e) {
      this.adz = arg;
      this.adA = d - arg.count;
      this.adB = e - arg.countAlt;
      this.getList().remove(arg);
      this.getList().add(arg);
   }

   public void apply(DoubleConsumer doubleConsumer) {
      this.adC = doubleConsumer;
   }

   public void apply(Object object) {
      this.updateMain();
      this.SF = this.SF == object ? null : object;
   }

   public void apply(WorldComponent5 arg) {
      this.updateMain();
      this.SG = arg;
      this.adD.apply(arg.getText());
      this.adD.flag = true;
   }

   public void updateMain() {
      if (this.SG != null) {
         this.SG.apply(this.adD.getText());
      }

      this.SG = null;
      this.adD.flag = false;
   }

   public void apply(int i) {
      if (this.SF instanceof RegistryComponent4 registryComponent4) {
         registryComponent4.applyMain(i);
      } else if (this.SF instanceof WorldComponent worldComponent) {
         worldComponent.apply(i);
      }

      this.SF = null;
   }

   public int getInt() {
      ClickGUIModule clickGUIModule = RegistryComponent.REF.compute(ClickGUIModule.class);
      return clickGUIModule == null ? 344 : clickGUIModule.getInt();
   }

   public ScreenComponent7 getAlt() {
      if (this.SG != null) {
         return this.adD;
      } else {
         return this.check() && adn.aaA.flag ? adn.aaA : this.ads.agt;
      }
   }

   public boolean checkAlt() {
      return this.SF == null && this.SG == null && !this.getAlt().flag;
   }

   public boolean mouseClicked(Click click, boolean doubled) {
      int num = GlComponent3.computeIntAlt(click.button());
      if (num == 0
         && this.computeDoubleAlt(click.x()) >= this.adu - 166
         && this.computeDoubleAlt(click.x()) < this.adu - 24
         && this.computeDouble(click.y()) >= 24.0
         && this.computeDouble(click.y()) < 54.0) {
         GuiComponent18.apply(this.client, new ScreenScreen5(this));
         return true;
      }

      if (num == 0 && this.matches(this.computeDoubleAlt(click.x()), this.computeDouble(click.y()))) {
         this.close();
         return true;
      }

      if (this.SF != null) {
         if (ScreenComponent22.matches(num)) {
            this.apply(ScreenComponent22.computeInt(num));
         } else {
            this.SF = null;
         }

         return true;
      } else {
         if (this.adx && this.getInt() == ScreenComponent22.computeInt(num)) {
            this.close();
            return true;
         }

         this.updateMain();
         double dVal = this.computeDoubleAlt(click.x());
         double dVal2 = this.computeDouble(click.y());
         if (this.check()) {
            adn.aaA.flag = false;
            adn.aaA.update();
         }

         this.ads.agt.update();
         if (num == 0 && this.ads.matches(dVal, dVal2)) {
            this.ads.agt.updateNext();
            return true;
         }

         this.ads.agt.flag = num == 0 && this.ads.matchesAlt(dVal, dVal2);
         if (this.ads.matchesAlt(dVal, dVal2)) {
            return true;
         }

         List list = this.getList();

         for (int num2 = list.size() - 1; num2 >= 0; num2--) {
            if (((ScreenComponent21)list.get(num2)).matches(this, dVal, dVal2, num)) {
               return true;
            }
         }

         return super.mouseClicked(click, doubled);
      }
   }

   public boolean mouseDragged(Click click, double offsetX, double offsetY) {
      if (GlComponent3.computeIntAlt(click.button()) != 0) {
         return super.mouseDragged(click, offsetX, offsetY);
      } else if (this.adz != null) {
         this.adz.count = Math.clamp((int)(this.computeDoubleAlt(click.x()) - this.adA), 0, Math.max(0, this.adu - 150));
         this.adz.countAlt = Math.clamp((int)(this.computeDouble(click.y()) - this.adB), 0, Math.max(0, this.adv - 42));
         adr = true;
         return true;
      } else if (this.adC != null) {
         this.adC.accept(this.computeDoubleAlt(click.x()));
         return true;
      } else {
         return super.mouseDragged(click, offsetX, offsetY);
      }
   }

   public boolean mouseReleased(Click click) {
      if (GlComponent3.computeIntAlt(click.button()) == 0 && (this.adz != null || this.adC != null)) {
         if (this.adz != null) {
            MenuPositionsConfig.apply(adm, this.adu, this.adv);
         }

         this.adz = null;
         this.adC = null;
         return true;
      } else {
         return super.mouseReleased(click);
      }
   }

   public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
      double dVal = this.computeDoubleAlt(mouseX);
      double dVal2 = this.computeDouble(mouseY);

      for (int num = this.getList().size() - 1; num >= 0; num--) {
         ScreenComponent21 screenComponent21 = this.getList().get(num);
         if (screenComponent21.matches(dVal, dVal2)) {
            screenComponent21.apply(verticalAmount);
            break;
         }
      }

      return true;
   }

   public boolean keyPressed(KeyInput input) {
      int num = GlComponent3.computeIntNext(input.key());
      this.adF = false;
      if (this.SF != null) {
         boolean flag2 = input.isEscape() || num == 259 || num == 261;
         this.apply(flag2 ? -1 : num);
         this.adF = true;
         return true;
      }

      ScreenComponent7 screenComponent7 = this.getAlt();
      if (!input.isEscape() || !screenComponent7.flag && screenComponent7.check()) {
         if (input.isSelectAll() && screenComponent7 == this.ads.agt && !screenComponent7.check()) {
            screenComponent7.flag = true;
         }

         if (screenComponent7.flag && screenComponent7.matches(input)) {
            this.adF = input.isSelectAll();
            return true;
         }

         if (screenComponent7.flag && input.isEnter()) {
            if (screenComponent7 == this.adD) {
               this.updateMain();
            } else {
               if (screenComponent7 == this.ads.agt && ScreenScreen4.matches(this.getText())) {
                  this.ads.agt.updateNext();
                  screenComponent7.flag = false;
                  ScreenScreen4.update();
                  return true;
               }

               if (screenComponent7 == this.ads.agt && !this.getText().isEmpty()) {
                  for (ScreenComponent21 screenComponent21 : this.getList()) {
                     RegistryComponent4 registryComponent4 = screenComponent21 instanceof ScreenComponent11 screenComponent11 ? screenComponent11.compute(this.getText()) : null;
                     if (registryComponent4 != null) {
                        registryComponent4.updateAux();
                        break;
                     }
                  }
               }
            }

            screenComponent7.flag = false;
            screenComponent7.update();
            return true;
         } else if (this.adx && !screenComponent7.flag && num == IdComponent3.getInt()) {
            ScreenComponent28.update();
            return true;
         } else if (this.adx && !screenComponent7.flag && num == this.getInt()) {
            this.close();
            return true;
         } else {
            return super.keyPressed(input);
         }
      } else {
         if (screenComponent7 == this.adD) {
            this.SG = null;
            this.adD.flag = false;
         } else {
            screenComponent7.updateNext();
            screenComponent7.flag = false;
         }

         return true;
      }
   }

   public boolean charTyped(CharInput input) {
      if (this.adF || this.SF != null) {
         this.adF = false;
         return true;
      }

      if (!input.isValidChar()) {
         return false;
      }

      ScreenComponent7 screenComponent7 = this.getAlt();
      screenComponent7.flag = true;
      screenComponent7.applyAlt(input.asString());
      return true;
   }
}
