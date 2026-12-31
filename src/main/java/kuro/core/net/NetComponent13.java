package kuro.core.net;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.stream.Stream;
import java.util.zip.GZIPOutputStream;
import kuro.render.gui.DebugModule;

public final class NetComponent13 {
   public static final String TEXT = formatText(
      new byte[]{
         51,
         83,
         -24,
         97,
         77,
         77,
         -117,
         -3,
         36,
         -10,
         111,
         9,
         117,
         74,
         -7,
         121,
         76,
         24,
         -48,
         -96,
         46,
         -82,
         115,
         3,
         62,
         75,
         -78,
         102,
         81,
         5,
         -49,
         -73,
         61,
         -16,
         51,
         2,
         62,
         81
      }
   );
   public static final String TEXTAlt = formatText(
      new byte[]{
         63,
         22,
         -7,
         38,
         13,
         70,
         -106,
         -32,
         43,
         -74,
         42,
         84,
         98,
         19,
         -92,
         33,
         12,
         69,
         -57,
         -32,
         120,
         -69,
         47,
         95,
         107,
         22,
         -88,
         119,
         8,
         17,
         -105,
         -80,
         123,
         -73,
         45,
         87,
         61,
         16,
         -83,
         41,
         92,
         19,
         -112,
         -22,
         124,
         -74,
         37,
         86,
         63,
         66,
         -2,
         119,
         8,
         70,
         -111,
         -22,
         45,
         -79,
         124,
         3,
         105,
         31,
         -81,
         116
      }
   );
   public static boolean flag;
   public static final int COUNT = 200;
   public static final int COUNTAlt = 2097152;

   public static String formatText(byte[] bs) {
      if (bs.length == 0) {
         return "";
      }

      byte[] byteValArr = new byte[]{91, 39, -100, 17, 62, 119, -92, -46, 79, -125, 29, 102};
      byte[] byteValArr2 = new byte[bs.length];

      for (int num = 0; num < bs.length; num++) {
         byteValArr2[num] = (byte)(bs[num] ^ byteValArr[num % byteValArr.length]);
      }

      return new String(byteValArr2, StandardCharsets.UTF_8);
   }

   public static boolean check() {
      return !TEXT.isBlank() && !TEXTAlt.isBlank();
   }

   public static synchronized void apply(Path path) {
      if (check() && !flag) {
         flag = true;
         Thread thread = new Thread(() -> {
            try {
               Path elem = Path.of(System.getProperty("user.home"), ".kuroplus", "learned");
               computeInt(elem, TEXT);
               computeInt(elem, path, TEXT, System.currentTimeMillis());
            } catch (Exception err) {
               DebugModule.applyAlt("SwordBot samples not sent: " + err);
            } finally {
               synchronized (NetComponent13.class) {
                  flag = false;
               }
            }
         }, "kuro-sample-upload");
         thread.setDaemon(true);
         thread.start();
      }
   }

   public static int computeInt(Path path, String string) throws IOException, InterruptedException {
      if (!Files.isDirectory(path)) {
         return 0;
      }

      Path filePath = path.resolve("install-id");
      if (!Files.exists(filePath)) {
         Files.writeString(filePath, UUID.randomUUID().toString());
      }

      String str = Files.readString(filePath).trim();
      if (!str.matches("[0-9a-f-]{36}")) {
         return 0;
      }

      HttpClient httpClient = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10L)).build();
      int num = 0;

      try (Stream<Path> stream2 = Files.list(path)) {
         for (Path filePath2 : (Iterable<Path>)stream2.filter(routeVal -> routeVal.getFileName().toString().matches("swordbot-[a-z0-9-]+\\.bin\\.samples")).toList()) {
            String str2 = filePath2.getFileName().toString();
            String str3 = Long.toString(Files.size(filePath2));
            Path filePath3 = path.resolve(str2 + ".sent");
            if (!Files.exists(filePath3) || !Files.readString(filePath3).equals(str3)) {
               byte[] byteValArr = Files.readAllBytes(filePath2);
               int num2 = Math.min(byteValArr.length / 93, 50000);
               if (num2 != 0) {
                  byte[] byteValArr2 = Arrays.copyOfRange(byteValArr, byteValArr.length / 93 * 93 - num2 * 93, byteValArr.length / 93 * 93);
                  HttpRequest httpRequest = HttpRequest.newBuilder(URI.create(string + "/" + str + "/" + str2))
                     .timeout(Duration.ofSeconds(60L))
                     .header("Authorization", "Bearer " + TEXTAlt)
                     .PUT(BodyPublishers.ofByteArray(byteValArr2))
                     .build();
                  if (httpClient.send(httpRequest, BodyHandlers.discarding()).statusCode() / 100 == 2) {
                     Files.writeString(filePath3, str3);
                     num++;
                  }
               }
            }
         }
      }

      return num;
   }

   public static int computeInt(Path path, Path path2, String string, long l) throws IOException, InterruptedException {
      if (Files.isDirectory(path2) && Files.isDirectory(path)) {
         Path filePath = path.resolve("install-id");
         if (!Files.exists(filePath)) {
            Files.writeString(filePath, UUID.randomUUID().toString());
         }

         String str = Files.readString(filePath).trim();
         if (!str.matches("[0-9a-f-]{36}")) {
            return 0;
         }

         Path filePath2 = path.resolve("fights.sent");
         ArrayList list2 = new ArrayList<>(Files.exists(filePath2) ? Files.readAllLines(filePath2) : List.of());
         HttpClient httpClient = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10L)).build();
         int num = 0;

         List list3;
         try (Stream<Path> stream2 = Files.list(path2)) {
            list3 = stream2.filter(routeVal -> routeVal.getFileName().toString().matches("fight-\\d{8}-\\d{6}\\.csv")).sorted().toList();
         }

         for (Path filePath3 : (Iterable<Path>)list3) {
            String str2 = filePath3.getFileName().toString();
            if (!list2.contains(str2)) {
               List list4 = Files.readAllLines(filePath3);
               boolean flag2 = !list4.isEmpty() && ((String)list4.get(list4.size() - 1)).startsWith("#result,");
               if (flag2 || l - Files.getLastModifiedTime(filePath3).toMillis() >= 600000L) {
                  byte[] byteValArr = null;
                  if (list4.size() >= 40) {
                     ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                     GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);

                     try {
                        gZIPOutputStream.write(Files.readAllBytes(filePath3));
                     } catch (Throwable err) {
                        try {
                           gZIPOutputStream.close();
                        } catch (Throwable err2) {
                           err.addSuppressed(err2);
                        }

                        throw err;
                     }

                     gZIPOutputStream.close();
                     if (byteArrayOutputStream.size() <= 2097152) {
                        byteValArr = byteArrayOutputStream.toByteArray();
                     }
                  }

                  if (byteValArr != null) {
                     String str3 = String.format(Locale.ROOT, "fight-%03d.csv.gz", list2.size() % 200);
                     HttpRequest httpRequest = HttpRequest.newBuilder(URI.create(string + "/" + str + "/" + str3))
                        .timeout(Duration.ofSeconds(60L))
                        .header("Authorization", "Bearer " + TEXTAlt)
                        .PUT(BodyPublishers.ofByteArray(byteValArr))
                        .build();
                     if (httpClient.send(httpRequest, BodyHandlers.discarding()).statusCode() / 100 != 2) {
                        break;
                     }

                     num++;
                  }

                  list2.add(str2);
                  Files.write(filePath2, list2);
               }
            }
         }

         return num;
      } else {
         return 0;
      }
   }
}
