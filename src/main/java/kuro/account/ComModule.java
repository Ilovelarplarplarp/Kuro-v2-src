package kuro.account;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpRequest.BodyPublisher;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpRequest.Builder;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.time.Duration;
import java.util.Base64;
import java.util.UUID;

public final class ComModule {
   public static final HttpClient HTTPCLIENT = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(15L)).build();
   public static final int COUNT = 1000000;
   public static String text = "https://api.minecraftservices.com/minecraft/profile";
   public static String textAlt = "https://api.mojang.com";
   public static String textNext = "https://sessionserver.mojang.com";

   public static boolean matchesNext(String string) {
      return string != null && string.matches("[A-Za-z0-9_]{3,16}");
   }

   public static String formatTextNext(String string) throws AccountComponent2.Part {
      String str = formatTextAlt(string);
      if (matchesNext(str)) {
         return str;
      }

      if (!matches(str)) {
         return null;
      }

      URI uRI = URI.create(str);
      String str2 = uRI.getHost().toLowerCase();
      if (!str2.equals("namemc.com") && !str2.equals("www.namemc.com")) {
         return null;
      }

      String str3 = uRI.getPath() == null ? "" : uRI.getPath();
      if (str3.startsWith("/profile/")) {
         String str4 = str3.substring("/profile/".length());
         int num = str4.indexOf(47);
         if (num >= 0) {
            str4 = str4.substring(0, num);
         }

         int num2 = str4.indexOf(46);
         if (num2 >= 0) {
            str4 = str4.substring(0, num2);
         }

         if (matchesNext(str4)) {
            return str4;
         }
      }

      throw new AccountComponent2.Part("That NameMC page can't be read. Paste the player's name or their profile link (namemc.com/profile/Name).");
   }

   public static boolean matchesAlt(String string) {
      try {
         return formatTextNext(string) != null;
      } catch (AccountComponent2.Part part) {
         return true;
      }
   }

   public static boolean matches(String string) {
      if (!string.regionMatches(true, 0, "http://", 0, 7) && !string.regionMatches(true, 0, "https://", 0, 8)) {
         return false;
      }

      try {
         return URI.create(string).getHost() != null;
      } catch (IllegalArgumentException illegalArgumentException) {
         return false;
      }
   }

   public static int[] compute(byte[] bs) {
      byte[] byteValArr = new byte[]{-119, 80, 78, 71, 13, 10, 26, 10};
      if (bs != null && bs.length >= 24) {
         for (int num = 0; num < byteValArr.length; num++) {
            if (bs[num] != byteValArr[num]) {
               return null;
            }
         }

         return bs[12] == 73 && bs[13] == 72 && bs[14] == 68 && bs[15] == 82 ? new int[]{computeInt(bs, 16), computeInt(bs, 20)} : null;
      } else {
         return null;
      }
   }

   public static int computeInt(byte[] bs, int i) {
      return (bs[i] & 0xFF) << 24 | (bs[i + 1] & 0xFF) << 16 | (bs[i + 2] & 0xFF) << 8 | bs[i + 3] & 0xFF;
   }

   public static boolean matches(int i, int j) {
      return i == 64 && (j == 64 || j == 32);
   }

   public static String formatTextAlt(String string) {
      String str = string == null ? "" : string.trim();
      if (str.length() > 1 && str.startsWith("\"") && str.endsWith("\"")) {
         str = str.substring(1, str.length() - 1).trim();
      }

      return str;
   }

   public static byte[] compute(String string) throws AccountComponent2.Part, IOException {
      Path filePath;
      try {
         filePath = Path.of(formatTextAlt(string));
      } catch (InvalidPathException invalidPathException) {
         throw new AccountComponent2.Part("That isn't a valid file path.");
      }

      if (!Files.isRegularFile(filePath)) {
         throw new AccountComponent2.Part("There is no file at " + filePath + ".");
      } else if (Files.size(filePath) > 1000000L) {
         throw new AccountComponent2.Part("That file is too big to be a skin.");
      } else {
         byte[] byteValArr = Files.readAllBytes(filePath);
         int[] numArr = compute(byteValArr);
         if (numArr == null) {
            throw new AccountComponent2.Part("That file isn't a PNG.");
         } else if (!matches(numArr[0], numArr[1])) {
            throw new AccountComponent2.Part("Skins are 64x64 (or 64x32) pixels; that image is " + numArr[0] + "x" + numArr[1] + ".");
         } else {
            return byteValArr;
         }
      }
   }

   public static byte[] compute(String string, ComModule.Mode arg, byte[] bs) {
      ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bs.length + 512);
      byteArrayOutputStream.writeBytes(("--" + string + "\r\nContent-Disposition: form-data; name=\"variant\"\r\n\r\n" + arg.text + "\r\n").getBytes(StandardCharsets.UTF_8));
      byteArrayOutputStream.writeBytes(
         ("--" + string + "\r\nContent-Disposition: form-data; name=\"file\"; filename=\"skin.png\"\r\nContent-Type: image/png\r\n\r\n")
            .getBytes(StandardCharsets.UTF_8)
      );
      byteArrayOutputStream.writeBytes(bs);
      byteArrayOutputStream.writeBytes(("\r\n--" + string + "--\r\n").getBytes(StandardCharsets.UTF_8));
      return byteArrayOutputStream.toByteArray();
   }

   public static String formatText(String string, String string2) throws IOException, InterruptedException, AccountComponent2.Part {
      if (!matchesNext(string2)) {
         throw new AccountComponent2.Part("Names are 3 to 16 letters, numbers or underscores.");
      }

      HttpResponse httpResponse2 = computeHttpResponse(string, "GET", text + "/namechange", null, BodyPublishers.noBody());
      if (httpResponse2.statusCode() == 200) {
         JsonObject jsonObject = computeJsonObject((String)httpResponse2.body());
         if (jsonObject.has("nameChangeAllowed") && !jsonObject.get("nameChangeAllowed").getAsBoolean()) {
            String str = jsonObject.has("changedAt") ? " It was last changed " + jsonObject.get("changedAt").getAsString() + "." : "";
            throw new AccountComponent2.Part("This account can't change its name yet." + str);
         }
      }

      HttpResponse httpResponse3 = computeHttpResponse(string, "GET", text + "/name/" + string2 + "/available", null, BodyPublishers.noBody());
      if (httpResponse3.statusCode() == 200) {
         JsonObject jsonObject2 = computeJsonObject((String)httpResponse3.body());
         String str2 = jsonObject2.has("status") ? jsonObject2.get("status").getAsString() : "";
         if (str2.equals("DUPLICATE")) {
            throw new AccountComponent2.Part("The name " + string2 + " is already taken.");
         }

         if (str2.equals("NOT_ALLOWED")) {
            throw new AccountComponent2.Part("The name " + string2 + " isn't allowed.");
         }
      }

      HttpResponse httpResponse4 = computeHttpResponse(string, "PUT", text + "/name/" + string2, null, BodyPublishers.noBody());
      if (httpResponse4.statusCode() != 200) {
         throw compute(httpResponse4, "Name change");
      }

      JsonObject jsonObject3 = computeJsonObject((String)httpResponse4.body());
      return jsonObject3.has("name") ? jsonObject3.get("name").getAsString() : string2;
   }

   public static String formatText(String string, String string2, ComModule.Mode arg) throws IOException, InterruptedException, AccountComponent2.Part {
      String str = formatTextAlt(string2);
      if (str.isEmpty()) {
         throw new AccountComponent2.Part("Enter a player name, a skin link or the path to a .png first.");
      } else {
         String str2 = formatTextNext(str);
         if (str2 != null) {
            ComModule.Entry mapEntry = computeAlt(str2);
            apply(string, mapEntry.textAltAlt(), mapEntry.refAlt());
            return mapEntry.getText() + "'s skin (" + mapEntry.refAlt().getText().toLowerCase() + " model)";
         } else if (matches(str)) {
            apply(string, str, arg);
            return "the linked skin (" + arg.getText().toLowerCase() + " model)";
         } else {
            byte[] byteValArr = compute(str);
            String str3 = "KuroSkin" + UUID.randomUUID().toString().replace("-", "");
            HttpResponse httpResponse2 = computeHttpResponse(
               string, "POST", text + "/skins", "multipart/form-data; boundary=" + str3, BodyPublishers.ofByteArray(compute(str3, arg, byteValArr))
            );
            if (httpResponse2.statusCode() != 200) {
               throw compute(httpResponse2, "Skin change");
            } else {
               return "the .png skin (" + arg.getText().toLowerCase() + " model)";
            }
         }
      }
   }

   public static void apply(String string, String string2, ComModule.Mode arg) throws IOException, InterruptedException, AccountComponent2.Part {
      JsonObject jsonObject = new JsonObject();
      jsonObject.addProperty("variant", arg.text);
      jsonObject.addProperty("url", string2);
      HttpResponse httpResponse2 = computeHttpResponse(string, "POST", text + "/skins", "application/json", BodyPublishers.ofString(jsonObject.toString()));
      if (httpResponse2.statusCode() != 200) {
         throw compute(httpResponse2, "Skin change");
      }
   }

   public static ComModule.Entry computeAlt(String string) throws IOException, InterruptedException, AccountComponent2.Part {
      HttpResponse httpResponse2 = computeHttpResponse(null, "GET", textAlt + "/users/profiles/minecraft/" + string, null, BodyPublishers.noBody());
      if (httpResponse2.statusCode() == 204 || httpResponse2.statusCode() == 404) {
         throw new AccountComponent2.Part("No Minecraft player is named " + string + ".");
      }

      if (httpResponse2.statusCode() == 429) {
         throw get();
      }

      if (httpResponse2.statusCode() != 200) {
         throw compute(httpResponse2, "Looking up " + string);
      }

      JsonObject jsonObject = computeJsonObject((String)httpResponse2.body());
      if (!jsonObject.has("id")) {
         throw new AccountComponent2.Part("No Minecraft player is named " + string + ".");
      }

      String str = jsonObject.has("name") ? jsonObject.get("name").getAsString() : string;
      HttpResponse httpResponse3 = computeHttpResponse(
         null, "GET", textNext + "/session/minecraft/profile/" + jsonObject.get("id").getAsString(), null, BodyPublishers.noBody()
      );
      if (httpResponse3.statusCode() == 429) {
         throw get();
      }

      if (httpResponse3.statusCode() != 200) {
         throw compute(httpResponse3, "Reading " + str + "'s profile");
      }

      JsonObject jsonObject2 = null;
      JsonObject jsonObject3 = computeJsonObject((String)httpResponse3.body());
      if (jsonObject3.has("properties") && jsonObject3.get("properties").isJsonArray()) {
         for (JsonElement jsonElement : jsonObject3.getAsJsonArray("properties")) {
            JsonObject jsonObject4 = jsonElement.getAsJsonObject();
            if (jsonObject4.has("name") && "textures".equals(jsonObject4.get("name").getAsString()) && jsonObject4.has("value")) {
               try {
                  String str2 = new String(Base64.getDecoder().decode(jsonObject4.get("value").getAsString()), StandardCharsets.UTF_8);
                  jsonObject2 = computeJsonObject(str2).getAsJsonObject("textures");
               } catch (IllegalArgumentException illegalArgumentException) {
                  throw new AccountComponent2.Part("Couldn't read " + str + "'s skin data.");
               }
            }
         }
      }

      if (jsonObject2 != null && jsonObject2.has("SKIN")) {
         JsonObject jsonObject5 = jsonObject2.getAsJsonObject("SKIN");
         if (!jsonObject5.has("url")) {
            throw new AccountComponent2.Part("Couldn't read " + str + "'s skin link.");
         }

         JsonObject jsonObject6 = jsonObject5.has("metadata") && jsonObject5.get("metadata").isJsonObject() ? jsonObject5.getAsJsonObject("metadata") : new JsonObject();
         boolean flag = jsonObject6.has("model") && "slim".equals(jsonObject6.get("model").getAsString());
         return new ComModule.Entry(
            jsonObject5.get("url").getAsString().replaceFirst("^http://", "https://"), flag ? ComModule.Mode.REFAlt : ComModule.Mode.REF, str
         );
      } else {
         throw new AccountComponent2.Part(str + " has no custom skin to copy.");
      }
   }

   public static AccountComponent2.Part get() {
      return new AccountComponent2.Part("Mojang is rate limiting skin lookups. Wait a minute and try again.");
   }

   public static void apply(String string) throws IOException, InterruptedException, AccountComponent2.Part {
      HttpResponse httpResponse2 = computeHttpResponse(string, "DELETE", text + "/skins/active", null, BodyPublishers.noBody());
      if (httpResponse2.statusCode() != 200 && httpResponse2.statusCode() != 204) {
         throw compute(httpResponse2, "Skin reset");
      }
   }

   public static HttpResponse<String> computeHttpResponse(String string, String string2, String string3, String string4, BodyPublisher bodyPublisher) throws IOException, InterruptedException {
      Builder builder = HttpRequest.newBuilder(URI.create(string3))
         .header("Accept", "application/json")
         .timeout(Duration.ofSeconds(30L))
         .method(string2, bodyPublisher);
      if (string != null) {
         builder.header("Authorization", "Bearer " + string);
      }

      if (string4 != null) {
         builder.header("Content-Type", string4);
      }

      return HTTPCLIENT.send(builder.build(), BodyHandlers.ofString());
   }

   public static AccountComponent2.Part compute(HttpResponse<String> httpResponse, String string) {
      int num = httpResponse.statusCode();
      if (num == 401) {
         return new AccountComponent2.Part("This session's token is no longer valid. Sign in again.");
      }

      if (num == 429) {
         return new AccountComponent2.Part("Minecraft is rate limiting this account. Wait a bit and try again.");
      }

      String str = formatText((String)httpResponse.body());
      return new AccountComponent2.Part(string + " failed (HTTP " + num + (str.isEmpty() ? "" : ": " + str) + ").");
   }

   public static String formatText(String string) {
      JsonObject jsonObject = computeJsonObject(string);

      for (String str : new String[]{"errorMessage", "error", "message"}) {
         if (jsonObject.has(str) && jsonObject.get(str).isJsonPrimitive()) {
            return jsonObject.get(str).getAsString();
         }
      }

      return "";
   }

   public static JsonObject computeJsonObject(String string) {
      try {
         return string != null && !string.isBlank() ? JsonParser.parseString(string).getAsJsonObject() : new JsonObject();
      } catch (RuntimeException err) {
         return new JsonObject();
      }
   }

   public record Entry(String text, ComModule.Mode ref, String textAlt) {

      public String textAltAlt() {
         return this.text;
      }

      public ComModule.Mode refAlt() {
         return this.ref;
      }

      public String getText() {
         return this.textAlt;
      }
   }

   public enum Mode {
      REF("classic", "Classic"),
      REFAlt("slim", "Slim");

      public final String text;
      public final String textAlt;

      Mode(String string2, String string3) {
         this.text = string2;
         this.textAlt = string3;
      }

      public String getText() {
         return this.textAlt;
      }

      public ComModule.Mode getAlt() {
         return this == REF ? REFAlt : REF;
      }
   }
}
