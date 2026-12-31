package net.kurocrack;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import dev.kuroplus.api.ClientCore;
import dev.kuroplus.api.LicenseGate;
import dev.kuroplus.api.ProfileSetup;
import dev.kuroplus.api.ThemeCatalog;
import dev.kuroplus.api.ProfileSetup.Rule;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.function.IntFunction;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class KuroCrackMod implements ClientModInitializer {
   public static final Logger LOG = LoggerFactory.getLogger("KuroCrack");
   public static volatile ClientCore core;

   public void onInitializeClient() {
      registerPack();
      registerLifecycle();
   }

   public static void registerPack() {
      try {
         Class cls = Class.forName("net.minecraft.class_2960");
         Object obj = cls.getMethod("method_60655", String.class, String.class).invoke(null, "kuroplus", "client");
         Class cls2 = Class.forName("net.minecraft.class_2561");
         Object obj2 = cls2.getMethod("method_43470", String.class).invoke(null, "KuroPlus");
         Class cls3 = Class.forName("net.fabricmc.fabric.api.resource.v1.ResourceLoader");
         Class cls4 = Class.forName("net.fabricmc.fabric.api.resource.v1.pack.PackActivationType");
         Object obj3 = null;

         for (Object obj4 : cls4.getEnumConstants()) {
            if (((Enum)obj4).name().equals("ALWAYS_ENABLED")) {
               obj3 = obj4;
            }
         }

         ModContainer modContainer = (ModContainer)FabricLoader.getInstance().getModContainer("kuroplus").orElseThrow();
         Method method2 = cls3.getMethod("registerBuiltinPack", cls, ModContainer.class, cls2, cls4);
         Object obj5 = method2.invoke(null, obj, modContainer, obj2, obj3);
         LOG.info("Registered built-in resource pack kuroplus:client ({})", obj5);
      } catch (Throwable err) {
         LOG.error("Failed to register built-in resource pack", err);
      }
   }

   public static void registerLifecycle() {
      try {
         Class cls = Class.forName("net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents");
         Class cls2 = Class.forName("net.fabricmc.fabric.api.event.Event");
         Method method2 = cls2.getMethod("register", Object.class);
         Object obj = cls.getField("CLIENT_STARTED").get(null);
         Class cls3 = Class.forName("net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents$ClientStarted");
         Object obj2 = Proxy.newProxyInstance(cls3.getClassLoader(), new Class[]{cls3}, (object, method, objects) -> {
            if (method.getName().equals("onClientStarted")) {
               initCore();
            }

            return null;
         });
         method2.invoke(obj, obj2);
         Object obj3 = cls.getField("CLIENT_STOPPING").get(null);
         Class cls4 = Class.forName("net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents$ClientStopping");
         Object obj4 = Proxy.newProxyInstance(cls4.getClassLoader(), new Class[]{cls4}, (object, method, objects) -> {
            if (method.getName().equals("onClientStopping")) {
               ClientCore elem = core;
               if (elem != null) {
                  try {
                     elem.shutdown();
                  } catch (Throwable elem2) {
                     LOG.error("Shutdown failed", elem2);
                  }
               }
            }

            return null;
         });
         method2.invoke(obj3, obj4);
         LOG.info("Registered client lifecycle hooks");
      } catch (Throwable err) {
         LOG.error("Failed to register lifecycle hooks", err);
      }
   }

   public static void initCore() {
      if (core == null) {
         try {
            Gson gson2 = new Gson();
            JsonObject jsonObject = (JsonObject)gson2.fromJson(res("kurocrack/client.json"), JsonObject.class);
            JsonObject jsonObject2 = (JsonObject)gson2.fromJson(res("kurocrack/profile.json"), JsonObject.class);
            JsonObject jsonObject3 = (JsonObject)gson2.fromJson(res("kurocrack/legacyUi.json"), JsonObject.class);

            Map map = (Map)gson2.fromJson(res("kurocrack/settings.json"), new TypeToken<Map<String, List<Rule>>>() {}.getType());
            ProfileSetup profileSetup = new ProfileSetup(jsonObject, jsonObject2, jsonObject3, map);
            KuroCrackMod.ThemeData themeData = (KuroCrackMod.ThemeData)gson2.fromJson(res("kurocrack/themes.json"), KuroCrackMod.ThemeData.class);
            IntFunction intFunction = i -> CompletableFuture.completedFuture(themeData.colors);
            ThemeCatalog themeCatalog = new ThemeCatalog(themeData.names, themeData.defaultIndex, themeData.colors, intFunction);
            Class cls = Class.forName("kuro.ProtectedClient");
            ClientCore clientCore = (ClientCore)cls.getDeclaredConstructor().newInstance();
            LicenseGate licenseGate = () -> true;
            System.setProperty("kuroplus.license.expires", "0");
            String str = "uelm";
            clientCore.initialize("", str, licenseGate, Collections.emptyMap(), themeCatalog, profileSetup, null);
            core = clientCore;
            LOG.info("Kuro+ cracked core initialized (user={}, session={})", str, sessionName());
         } catch (Throwable err) {
            LOG.error("Failed to initialize cracked core", err);
         }
      }
   }

   public static String sessionName() {
      try {
         Class cls = Class.forName("net.minecraft.class_310");
         Object obj = cls.getMethod("method_1551").invoke(null);
         Object obj2 = cls.getMethod("method_1548").invoke(obj);
         return String.valueOf(obj2.getClass().getMethod("method_1676").invoke(obj2));
      } catch (Throwable err) {
         return "?";
      }
   }

   public static String res(String string) {
      try (InputStream inStream = KuroCrackMod.class.getClassLoader().getResourceAsStream(string)) {
         if (inStream == null) {
            throw new IllegalStateException("missing resource " + string);
         } else {
            return new String(inStream.readAllBytes(), StandardCharsets.UTF_8);
         }
      } catch (IOException ioErr) {
         throw new RuntimeException(ioErr);
      }
   }

   public static final class ThemeData {
      public List<String> names;
      public int defaultIndex;
      public List<Integer> colors;
   }
}
