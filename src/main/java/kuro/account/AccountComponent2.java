package kuro.account;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpRequest.Builder;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Map;
import java.util.StringJoiner;
import java.util.UUID;
import java.util.function.BooleanSupplier;

public final class AccountComponent2 {
   public static final String TEXT = "00000000402b5328";
   public static final String TEXTAlt = "service::user.auth.xboxlive.com::MBI_SSL";
   public static final HttpClient HTTPCLIENT = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(15L)).build();

   public static AccountComponent2.Entry get() throws IOException, InterruptedException, AccountComponent2.Part {
      JsonObject jsonObject = computeJsonObject(
         "https://login.live.com/oauth20_connect.srf",
         Map.of("client_id", "00000000402b5328", "scope", "service::user.auth.xboxlive.com::MBI_SSL", "response_type", "device_code")
      );
      if (!jsonObject.has("user_code")) {
         throw new AccountComponent2.Part("Microsoft didn't return a sign-in code: " + jsonObject);
      } else {
         return new AccountComponent2.Entry(
            jsonObject.get("user_code").getAsString(),
            jsonObject.get("device_code").getAsString(),
            jsonObject.get("verification_uri").getAsString(),
            jsonObject.has("interval") ? jsonObject.get("interval").getAsInt() : 5,
            System.currentTimeMillis() + jsonObject.get("expires_in").getAsLong() * 1000L
         );
      }
   }

   public static AccountComponent2.Entry2 compute(AccountComponent2.Entry arg, BooleanSupplier booleanSupplier) throws IOException, InterruptedException, AccountComponent2.Part {
      int num = Math.max(1, arg.countAlt());

      while (System.currentTimeMillis() < arg.longValAlt()) {
         Thread.sleep(num * 1000L);
         if (booleanSupplier.getAsBoolean()) {
            throw new AccountComponent2.Part("Sign-in cancelled.");
         }

         JsonObject jsonObject = computeJsonObject(
            "https://login.live.com/oauth20_token.srf",
            Map.of("client_id", "00000000402b5328", "device_code", arg.getText(), "grant_type", "urn:ietf:params:oauth:grant-type:device_code")
         );
         if (jsonObject.has("access_token")) {
            return compute(jsonObject.get("access_token").getAsString(), jsonObject.get("refresh_token").getAsString());
         }

         String str = jsonObject.has("error") ? jsonObject.get("error").getAsString() : "";
         if (str.equals("slow_down")) {
            num += 5;
         } else if (!str.equals("authorization_pending")) {
            throw new AccountComponent2.Part("Microsoft sign-in failed: " + str);
         }
      }

      throw new AccountComponent2.Part("The sign-in code expired. Try again.");
   }

   public static AccountComponent2.Entry2 computeAlt(String string) throws IOException, InterruptedException, AccountComponent2.Part {
      JsonObject jsonObject = computeJsonObject(
         "https://login.live.com/oauth20_token.srf",
         Map.of("client_id", "00000000402b5328", "refresh_token", string, "grant_type", "refresh_token", "scope", "service::user.auth.xboxlive.com::MBI_SSL")
      );
      if (!jsonObject.has("access_token")) {
         throw new AccountComponent2.Part("This account's sign-in expired. Remove it and add it again.");
      } else {
         return compute(jsonObject.get("access_token").getAsString(), jsonObject.get("refresh_token").getAsString());
      }
   }

   public static AccountComponent2.Entry2 compute(String string) throws IOException, InterruptedException, AccountComponent2.Part {
      String str = string == null ? "" : string.trim();
      if (str.regionMatches(true, 0, "bearer ", 0, 7)) {
         str = str.substring(7).trim();
      }

      if (str.startsWith("\"") && str.endsWith("\"") && str.length() > 1) {
         str = str.substring(1, str.length() - 1);
      }

      String[] strArr = str.split(":");
      if (strArr.length == 3) {
         str = strArr[2].trim();
      }

      if (str.length() >= 20 && !str.chars().anyMatch(Character::isWhitespace)) {
         HttpResponse httpResponse = HTTPCLIENT.send(
            HttpRequest.newBuilder(URI.create("https://api.minecraftservices.com/minecraft/profile"))
               .header("Authorization", "Bearer " + str)
               .timeout(Duration.ofSeconds(20L))
               .GET()
               .build(),
            BodyHandlers.ofString()
         );
         if (httpResponse.statusCode() == 401 || httpResponse.statusCode() == 403) {
            throw new AccountComponent2.Part("That token is invalid or expired.");
         }

         if (httpResponse.statusCode() == 404) {
            throw new AccountComponent2.Part("That account doesn't own Minecraft: Java Edition.");
         }

         JsonObject jsonObject;
         try {
            jsonObject = JsonParser.parseString((String)httpResponse.body()).getAsJsonObject();
         } catch (RuntimeException err) {
            throw new AccountComponent2.Part("Couldn't read the Minecraft profile (HTTP " + httpResponse.statusCode() + ").");
         }

         if (jsonObject.has("id") && jsonObject.has("name")) {
            return new AccountComponent2.Entry2(computeUUID(jsonObject.get("id").getAsString()), jsonObject.get("name").getAsString(), str, null, null);
         } else {
            throw new AccountComponent2.Part("Couldn't load the Minecraft profile.");
         }
      } else {
         throw new AccountComponent2.Part("That doesn't look like a Minecraft access token. Copy the token first, then try again.");
      }
   }

   public static AccountComponent2.Entry2 compute(String string, String string2) throws IOException, InterruptedException, AccountComponent2.Part {
      JsonObject jsonObject = computeJsonObject(
         "https://user.auth.xboxlive.com/user/authenticate",
         "{\"Properties\":{\"AuthMethod\":\"RPS\",\"SiteName\":\"user.auth.xboxlive.com\",\"RpsTicket\":%s},\n \"RelyingParty\":\"http://auth.xboxlive.com\",\"TokenType\":\"JWT\"}"
            .formatted(formatText(string)),
         null
      );
      if (!jsonObject.has("Token")) {
         throw new AccountComponent2.Part("Xbox Live sign-in failed.");
      } else {
         JsonObject jsonObject2 = computeJsonObject(
            "https://xsts.auth.xboxlive.com/xsts/authorize",
            "{\"Properties\":{\"SandboxId\":\"RETAIL\",\"UserTokens\":[%s]},\n \"RelyingParty\":\"rp://api.minecraftservices.com/\",\"TokenType\":\"JWT\"}"
               .formatted(formatText(jsonObject.get("Token").getAsString())),
            null
         );
         if (!jsonObject2.has("Token")) {
            long longVal2 = jsonObject2.has("XErr") ? jsonObject2.get("XErr").getAsLong() : 0L;
            throw new AccountComponent2.Part(
               longVal2 == 2148916233L
                  ? "This Microsoft account has no Xbox profile. Sign in once at minecraft.net first."
                  : (
                     longVal2 == 2148916238L
                        ? "This is a child account. An adult needs to add it to a Microsoft family first."
                        : "Xbox sign-in was refused (" + longVal2 + ")."
                  )
            );
         } else {
            JsonObject jsonObject3 = jsonObject2.getAsJsonObject("DisplayClaims").getAsJsonArray("xui").get(0).getAsJsonObject();
            String str = jsonObject3.get("uhs").getAsString();
            String str2 = jsonObject3.has("xid") ? jsonObject3.get("xid").getAsString() : null;
            JsonObject jsonObject4 = computeJsonObject(
               "https://api.minecraftservices.com/authentication/login_with_xbox",
               "{\"identityToken\":" + formatText("XBL3.0 x=" + str + ";" + jsonObject2.get("Token").getAsString()) + "}",
               null
            );
            if (!jsonObject4.has("access_token")) {
               throw new AccountComponent2.Part("Minecraft refused the sign-in: " + jsonObject4);
            } else {
               String str3 = jsonObject4.get("access_token").getAsString();
               HttpResponse httpResponse = HTTPCLIENT.send(
                  HttpRequest.newBuilder(URI.create("https://api.minecraftservices.com/minecraft/profile"))
                     .header("Authorization", "Bearer " + str3)
                     .timeout(Duration.ofSeconds(20L))
                     .GET()
                     .build(),
                  BodyHandlers.ofString()
               );
               if (httpResponse.statusCode() == 404) {
                  throw new AccountComponent2.Part("This account doesn't own Minecraft: Java Edition.");
               } else {
                  JsonObject jsonObject5 = JsonParser.parseString((String)httpResponse.body()).getAsJsonObject();
                  if (!jsonObject5.has("id")) {
                     throw new AccountComponent2.Part("Couldn't load the Minecraft profile.");
                  } else {
                     return new AccountComponent2.Entry2(computeUUID(jsonObject5.get("id").getAsString()), jsonObject5.get("name").getAsString(), str3, str2, string2);
                  }
               }
            }
         }
      }
   }

   public static UUID computeUUID(String string) {
      return UUID.fromString(string.replaceFirst("(\\w{8})(\\w{4})(\\w{4})(\\w{4})(\\w{12})", "$1-$2-$3-$4-$5"));
   }

   public static String formatText(String string) {
      return new JsonPrimitive(string).toString();
   }

   public static JsonObject computeJsonObject(String string, Map<String, String> map) throws IOException, InterruptedException {
      StringJoiner stringJoiner = new StringJoiner("&");
      map.forEach((stringx, string2) -> stringJoiner.add(URLEncoder.encode(stringx, StandardCharsets.UTF_8) + "=" + URLEncoder.encode(string2, StandardCharsets.UTF_8)));
      return computeJsonObject(
         HttpRequest.newBuilder(URI.create(string)).header("Content-Type", "application/x-www-form-urlencoded").POST(BodyPublishers.ofString(stringJoiner.toString()))
      );
   }

   public static JsonObject computeJsonObject(String string, String string2, String string3) throws IOException, InterruptedException {
      Builder builder2 = HttpRequest.newBuilder(URI.create(string))
         .header("Content-Type", "application/json")
         .header("Accept", "application/json")
         .POST(BodyPublishers.ofString(string2));
      if (string3 != null) {
         builder2.header("Authorization", string3);
      }

      return computeJsonObject(builder2);
   }

   public static JsonObject computeJsonObject(Builder builder) throws IOException, InterruptedException {
      String str = HTTPCLIENT.send(builder.timeout(Duration.ofSeconds(20L)).build(), BodyHandlers.ofString()).body();

      try {
         return str.isBlank() ? new JsonObject() : JsonParser.parseString(str).getAsJsonObject();
      } catch (RuntimeException err) {
         return new JsonObject();
      }
   }

   public record Entry(String text, String textAlt, String textNext, int count, long longVal) {

      public String textNextAlt() {
         return this.text;
      }

      public String getText() {
         return this.textAlt;
      }

      public String getTextAlt() {
         return this.textNext;
      }

      public int countAlt() {
         return this.count;
      }

      public long longValAlt() {
         return this.longVal;
      }
   }

   public record Entry2(UUID uUID, String text, String textAlt, String textNext, String textMain) {

      public UUID uUIDAlt() {
         return this.uUID;
      }

      public String textMainAlt() {
         return this.text;
      }

      public String getTextAlt() {
         return this.textAlt;
      }

      public String getText() {
         return this.textNext;
      }

      public String getTextNext() {
         return this.textMain;
      }
   }

   public static final class Part extends Exception {
      public Part(String string) {
         super(string);
      }
   }
}
