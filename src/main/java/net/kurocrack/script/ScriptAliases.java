package net.kurocrack.script;

import java.util.HashMap;
import java.util.Map;

public final class ScriptAliases {
   public static final String A = "kuro.script.ScriptComponent$";
   public static final Map<String, Map<String, Object>> MAP = new HashMap<>();

   public static void put(String string, String string2, Object object) {
      MAP.computeIfAbsent(string, stringx -> new HashMap<>()).put(string2, object);
   }

   public static Object resolve(Class<?> class_, String string) {
      if (class_ != null && string != null) {
         Map map = MAP.get(class_.getName());
         return map == null ? null : map.get(string);
      } else {
         return null;
      }
   }

   static {
      String str = "kuro.script.ScriptComponent$Part2";
      put(str, "log", "log");
      put(str, "say", "say");
      put(str, "toast", "toast");
      String str2 = "kuro.script.ScriptComponent$Part8";
      put(str2, "log", "debug");
      put(str2, "info", "debug");
      put(str2, "debug", "debug");
      put(str2, "error", "warn");
      put(str2, "warn", "warn");
      String str3 = "kuro.script.ScriptComponent$Part12";
      put(str3, "keyBind", "keyBind");
      put(str3, "keyDown", "keyDown");
      put(str3, "keyUp", "keyUp");
      put(str3, "isPressed", "isPressed");
      put(str3, "getKeyBindings", "getKeys");
      put(str3, "getKeys", "getKeys");
      String str4 = "kuro.script.ScriptComponent$Part6";
      put(str4, "waitTick", new String[]{"update", "apply"});
      put(str4, "getFPS", "fps");
      put(str4, "getFps", "fps");
      put(str4, "fps", "fps");
      put(str4, "runOnMainThread", "waitFor");
      put(str4, "waitFor", "waitFor");
      put(str4, "getVersion", "version");
      put(str4, "version", "version");
      put(str4, "isModLoaded", "isModLoaded");
      String str5 = "kuro.script.ScriptComponent$Part9";
      put(str5, "isWorldLoaded", "isLoaded");
      put(str5, "isLoaded", "isLoaded");
      put(str5, "getTime", "getTime");
      put(str5, "getDimension", "getDimension");
      put(str5, "getBlock", "getBlock");
      put(str5, "getPlayers", "getPlayers");
      put(str5, "nearestPlayer", "nearestPlayer");
      String str6 = "kuro.script.ScriptComponent$Part7";
      put(str6, "sleep", "sleep");
      put(str6, "now", "currentTimeMillis");
      put(str6, "time", "currentTimeMillis");
      put(str6, "currentTimeMillis", "currentTimeMillis");
      String str7 = "kuro.script.ScriptComponent$Part11";
      put(str7, "putString", "putString");
      put(str7, "putInt", "putInt");
      put(str7, "putDouble", "put");
      put(str7, "putBoolean", "put");
      put(str7, "putObject", "put");
      put(str7, "put", "put");
      put(str7, "getString", "getString");
      put(str7, "getInt", "getInt");
      put(str7, "getDouble", "getDouble");
      put(str7, "getBoolean", "getBoolean");
      put(str7, "getObject", "get");
      put(str7, "get", "get");
      put(str7, "remove", "removeVariable");
      put(str7, "removeVariable", "removeVariable");
      put(str7, "increment", "inc");
      put(str7, "inc", "inc");
      put(str7, "decrement", "dec");
      put(str7, "dec", "dec");
      put(str7, "toggle", "toggle");
      String str8 = "kuro.script.ScriptComponent$Part";
      put(str8, "on", "on");
      put(str8, "off", "removeListener");
      put(str8, "removeListener", "removeListener");
      put(str8, "events", "getEvents");
      put(str8, "getEvents", "getEvents");
      String str9 = "kuro.script.ScriptComponent$Part3";
      put(str9, "type", "type");
      put(str9, "toJava", "wrap");
      put(str9, "wrap", "wrap");
      String str10 = "kuro.script.ScriptComponent$Part4";
      put(str10, "isEnabled", "isEnabled");
      put(str10, "setEnabled", "setEnabled");
      put(str10, "toggle", "toggle");
      put(str10, "getModules", "modules");
      put(str10, "modules", "modules");
      put(str10, "setting", new String[]{"computeObject", "computeObject", "computeObject"});
      put(str10, "notify", "notify");
      put(str10, "stop", "stop");
      String str11 = "kuro.script.ScriptComponent$Part10";
      put(str11, "getPlayer", "getPlayer");
      String str12 = "kuro.script.ScriptComponent$Part5";
      put(str12, "getName", "getName");
      put(str12, "getX", "getX");
      put(str12, "getY", "getY");
      put(str12, "getZ", "getZ");
      put(str12, "getYaw", "getYaw");
      put(str12, "getPitch", "getPitch");
      put(str12, "getHealth", "getHealth");
      put(str12, "getMaxHealth", "getMaxHealth");
      put(str12, "getHunger", "getHunger");
      put(str12, "isSneaking", "isSneaking");
      put(str12, "isSprinting", "isSprinting");
      put(str12, "isOnGround", "isOnGround");
      put(str12, "isInWater", "isInWater");
      put(str12, "getMainHand", "getMainHand");
      put(str12, "getMainHandName", "getMainHandName");
      put(str12, "getSlot", "getSelectedSlot");
      put(str12, "getCurrentSlot", "getSelectedSlot");
      put(str12, "getSelectedSlot", "getSelectedSlot");
      put(str12, "selectSlot", "selectSlot");
      put(str12, "lookAt", "lookAt");
      put(str12, "lookAtPos", "lookAtPos");
      String str13 = "kuro.script.DaModule$Entry";
      put(str13, "getName", "OzAlt");
      put(str13, "getFunction", "OAAlt");
   }
}
