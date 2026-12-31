package kuro.hud.widget;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

public final class WidgetComponent5 {
   public static final String TEXT = "r1:";
   public static final int COUNT = 4194304;
   public static final Gson GSON = new Gson();

   public static String formatText(JsonObject jsonObject) {
      if (jsonObject == null) {
         return null;
      }

      try {
         byte[] byteValArr = GSON.toJson(jsonObject).getBytes(StandardCharsets.UTF_8);
         ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();

         try (GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream)) {
            gZIPOutputStream.write(byteValArr);
         }

         return "r1:" + Base64.getEncoder().encodeToString(byteArrayOutputStream.toByteArray());
      } catch (Throwable err) {
         return null;
      }
   }

   public static JsonObject computeJsonObject(String string) {
      if (string == null) {
         return null;
      }

      String str = string.trim().replaceAll("\\s+", "");
      int num = str.indexOf(58);
      if (num > 0 && num <= 8) {
         str = str.substring(num + 1);
      }

      if (str.isEmpty()) {
         return null;
      }

      try {
         byte[] byteValArr = Base64.getDecoder().decode(str);

         try (GZIPInputStream gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(byteValArr))) {
            byte[] byteValArr2 = gZIPInputStream.readNBytes(4194305);
            if (byteValArr2.length > 4194304) {
               return null;
            }

            String str2 = new String(byteValArr2, StandardCharsets.UTF_8);
            JsonElement jsonElement = JsonParser.parseString(str2);
            return jsonElement.isJsonObject() ? jsonElement.getAsJsonObject() : null;
         }
      } catch (Throwable err) {
         return null;
      }
   }
}
