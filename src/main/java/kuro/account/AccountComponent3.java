package kuro.account;

import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.sun.jna.platform.win32.Crypt32Util;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import kuro.hud.widget.WidgetComponent3;

public final class AccountComponent3 {
   public static final Path PATH = WidgetComponent3.get().getPathAux().resolve("accounts.json");
   public static List<AccountComponent3.Entry> list;

   public static synchronized List<AccountComponent3.Entry> getListAlt() {
      if (list == null) {
         list = getList();
      }

      return List.copyOf(list);
   }

   public static synchronized void apply(AccountComponent3.Entry arg) {
      getListAlt();
      list.removeIf(arg2 -> arg2.uUIDAlt().equals(arg.uUIDAlt()));
      list.add(arg);
      update();
   }

   public static synchronized void apply(UUID uUID) {
      getListAlt();
      list.removeIf(arg -> arg.uUIDAlt().equals(uUID));
      update();
   }

   public static List<AccountComponent3.Entry> getList() {
      ArrayList list2 = new ArrayList();

      try {
         if (!Files.exists(PATH)) {
            return list2;
         }

         JsonObject jsonObject = JsonParser.parseString(Files.readString(PATH)).getAsJsonObject();

         for (JsonElement jsonElement : jsonObject.getAsJsonArray("accounts")) {
            JsonObject jsonObject2 = jsonElement.getAsJsonObject();
            String str = formatText(jsonObject2.get("token").getAsString());
            if (str != null) {
               list2.add(new AccountComponent3.Entry(UUID.fromString(jsonObject2.get("uuid").getAsString()), jsonObject2.get("name").getAsString(), str));
            }
         }
      } catch (Exception err) {
         System.out.println("[Kuro+] could not read accounts.json: " + err);
      }

      return list2;
   }

   public static void update() {
      JsonArray jsonArray = new JsonArray();

      for (AccountComponent3.Entry mapEntry : list) {
         JsonObject jsonObject = new JsonObject();
         jsonObject.addProperty("uuid", mapEntry.uUIDAlt().toString());
         jsonObject.addProperty("name", mapEntry.textAltAlt());
         jsonObject.addProperty("token", formatTextAlt(mapEntry.getText()));
         jsonArray.add(jsonObject);
      }

      JsonObject jsonObject2 = new JsonObject();
      jsonObject2.add("accounts", jsonArray);

      try {
         Files.createDirectories(PATH.getParent());
         Path filePath = PATH.resolveSibling("accounts.json.tmp");
         Files.writeString(filePath, new GsonBuilder().setPrettyPrinting().create().toJson(jsonObject2));
         Files.move(filePath, PATH, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
      } catch (Exception err) {
         System.out.println("[Kuro+] could not save accounts.json: " + err);
      }
   }

   public static boolean check() {
      return System.getProperty("os.name", "").toLowerCase(Locale.ROOT).contains("win");
   }

   public static String formatTextAlt(String string) {
      byte[] byteValArr = string.getBytes(StandardCharsets.UTF_8);
      if (check()) {
         try {
            return "dpapi:" + Base64.getEncoder().encodeToString(Crypt32Util.cryptProtectData(byteValArr));
         } catch (Throwable err) {
            System.out.println("[Kuro+] DPAPI unavailable, saving account token unencrypted: " + err);
         }
      }

      return "plain:" + Base64.getEncoder().encodeToString(byteValArr);
   }

   public static String formatText(String string) {
      try {
         if (string.startsWith("dpapi:")) {
            return new String(Crypt32Util.cryptUnprotectData(Base64.getDecoder().decode(string.substring(6))), StandardCharsets.UTF_8);
         }

         if (string.startsWith("plain:")) {
            return new String(Base64.getDecoder().decode(string.substring(6)), StandardCharsets.UTF_8);
         }
      } catch (Throwable err) {
         System.out.println("[Kuro+] could not decrypt a saved account (copied from another PC or user?): " + err);
      }

      return null;
   }

   public record Entry(UUID uUID, String text, String textAlt) {

      public UUID uUIDAlt() {
         return this.uUID;
      }

      public String textAltAlt() {
         return this.text;
      }

      public String getText() {
         return this.textAlt;
      }
   }
}
