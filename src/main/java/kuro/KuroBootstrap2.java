package kuro;

import com.google.gson.JsonPrimitive;
import dev.kuroplus.api.GameplayService;
import dev.kuroplus.api.LicenseGate;
import dev.kuroplus.api.ProfileSetup;
import java.util.Map;
import kuro.config.QolConfig;
import kuro.core.color.ColorComponent;
import kuro.core.id.IdComponent;
import kuro.core.id.IdComponent3;
import kuro.core.id.IdComponent4;
import kuro.core.ref.RefComponent;
import kuro.event.KuroEvent2;
import kuro.hud.HudComponent;
import kuro.hud.widget.WidgetComponent4;
import kuro.input.InputComponent6;
import kuro.module.client.ClickGUIModule;
import kuro.module.registry.ClickguiModule;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent2;
import kuro.render.gui.DebugModule;
import kuro.render.gui.GuiComponent20;
import kuro.render.gui.GuiComponent9;
import kuro.script.ScriptComponent2;
import kuro.ui.model.TargetModule;
import kuro.ui.notify.NotifyComponent;
import kuro.ui.screen.RegionmapModule;
import kuro.ui.screen.ScreenComponent17;
import kuro.ui.screen.ScreenComponent19;
import kuro.ui.screen.ScreenComponent9;
import kuro.ui.theme.ThemeComponent23;
import kuro.util.text.TextComponent;
import net.minecraft.client.MinecraftClient;

public final class KuroBootstrap2 {
   public static final String TEXT = "Kuro+";
   public static final String TEXTAlt = "1.0.0";
   public static final String TEXTNext = "kuroplus";
   public static KuroBootstrap2 ref;
   public boolean flag = false;
   public LicenseGate licenseGate;
   public long longVal = 0L;

   public static synchronized KuroBootstrap2 getMain() {
      if (ref == null) {
         ref = new KuroBootstrap2();
      }

      return ref;
   }

   public synchronized void apply(LicenseGate licenseGate, Map<Integer, Integer> map, ProfileSetup profileSetup, GameplayService gameplayService) {
      int num;
      if (licenseGate != null) {
         if (!licenseGate.permitted()) {
            throw new IllegalStateException("Protected client authorization is unavailable");
         }

         num = 327826939 + 71686088;

         label53:
         while (true) {
            switch (num) {
               case 399513027:
               default:
                  if (this.flag) {
                     return;
                  }

                  num = -999792434 - 1798279538;
                  break;
               case 1496895324:
                  this.licenseGate = licenseGate;
                  RegistryComponent2.apply(gameplayService, licenseGate);
                  if (System.getProperty("kuroplus.license.expires") == null
                     && profileSetup != null
                     && profileSetup.legacyUi() != null
                     && profileSetup.legacyUi().get("licenseExpires") instanceof JsonPrimitive jsonPrimitive
                     && jsonPrimitive.isNumber()) {
                     System.setProperty("kuroplus.license.expires", Long.toString(jsonPrimitive.getAsLong()));
                  }

                  IdComponent4.REF.update();
                  TextComponent.REF.update();
                  GuiComponent9.updateAlt();
                  GuiComponent20.updateAlt();
                  HudComponent.get().updateAlt();
                  IdComponent3.updateMain();
                  IdComponent3.updateAlt();
                  IdComponent.update();
                  ColorComponent.update();
                  updateAlt();
                  QolConfig.updateCore();
                  ScreenComponent9.update();
                  ScriptComponent2.update();
                  RegionmapModule.update();
                  ScreenComponent17.update();
                  ScreenComponent19.update();
                  ClickguiModule.update();
                  WidgetComponent4.get().apply(map, profileSetup);
                  TargetModule targetModule = RegistryComponent.REF.compute(TargetModule.class);
                  if (targetModule != null && targetModule.ref_9.getBoolean() && !targetModule.check_36()) {
                     targetModule.applyExt(true);
                  }

                  IdComponent3.updateAlt();
                  this.flag = true;
                  if (Boolean.getBoolean("kuro.selftest")) {
                     KuroBootstrap.update();
                     return;
                  }

                  num = -301348663 - -559549020;
                  break label53;
            }
         }
      } else {
         num = 258615721 ^ 2135017791;
      }

      switch (num) {
         case 258200357:
         default:
            return;
         case 1881923734:
            throw new IllegalStateException("Protected client authorization is unavailable");
      }
   }

   public void update() {
      int num;
      if (this.flag) {
         if (!this.licenseGate.permitted()) {
            return;
         }

         num = 1095227734 - -1281197518;

         label50:
         while (true) {
            switch (num) {
               case -1918542044:
               default:
                  label44: {
                     if (ThemeComponent23.check()) {
                        ClickGUIModule clickGUIModule = RegistryComponent.REF.compute(ClickGUIModule.class);
                        if (clickGUIModule != null) {
                           clickGUIModule.updateNext();
                           break label44;
                        }
                     }

                     num = 66496312 ^ 1118491981;
                     continue;
                  }
               case 1096577653:
                  break;
               case 2128832184:
                  break label50;
            }

            try {
               WidgetComponent4.get().update_12();
            } catch (Throwable err) {
               break;
            }

            num = 789360293 + 1339471891;
         }

         long longVal2 = System.currentTimeMillis();
         if (longVal2 - this.longVal > 60000L) {
            this.longVal = longVal2;
            MinecraftClient minecraftClient = MinecraftClient.getInstance();
            if (minecraftClient != null && minecraftClient.player != null) {
               WidgetComponent4.get().update_10();
               return;
            }
         }

         num = 2012733336 - 669626254;
      } else {
         num = 1465925253 ^ 236103677;
      }

      switch (num) {
         case 1343107082:
         default:
            return;
         case 1500682616:
      }
   }

   public void shutdown() {
      try {
         WidgetComponent4.get().update_10();
      } catch (Throwable err) {
      }
   }

   public boolean check() {
      return this.flag;
   }

   public RegistryComponent getExtra() {
      return RegistryComponent.REF;
   }

   public TextComponent getCore() {
      return TextComponent.REF;
   }

   public WidgetComponent4 getAlt() {
      return WidgetComponent4.get();
   }

   public RefComponent getAux() {
      return RefComponent.REF;
   }

   public IdComponent4 getNext() {
      return IdComponent4.REF;
   }

   public InputComponent6 get() {
      return InputComponent6.KK;
   }

   public NotifyComponent getEx() {
      return NotifyComponent.BK;
   }

   public KuroEvent2 getSub() {
      return KuroEvent2.REF;
   }

   public static void updateAlt() {
      try {
         Class.forName("kp.ay.k7b55bd818482a504").getMethod("k154e90b19de8261f").invoke(null);
      } catch (ClassNotFoundException classNotFoundException) {
      } catch (ReflectiveOperationException | LinkageError linkageError) {
         DebugModule.apply("Neo pathfinder failed to start", linkageError);
      }
   }
}
