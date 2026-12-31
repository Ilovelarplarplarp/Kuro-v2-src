package kuro.core.net;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.TreeSet;
import java.util.stream.Stream;

public final class NetComponent9 {
   public static final int COUNT = 50000;
   public static final int COUNTAlt = 3;

   public static void apply(String[] strings) throws IOException {
      Path filePath = Path.of("learned");
      Path filePath2 = Path.of("src/main/resources/assets/kuroplus/learned");
      if (strings.length == 2 && strings[0].equals("share") && strings[1].matches("[A-Za-z0-9_-]+")) {
         Path filePath3 = Path.of(System.getProperty("user.home"), ".kuroplus", "learned");
         Path filePath4 = filePath.resolve("samples").resolve(strings[1]);
         Files.createDirectories(filePath4);
         int num = 0;

         try (Stream<Path> stream2 = Files.list(filePath3)) {
            for (Path filePath5 : (Iterable<Path>)stream2.filter(path -> path.getFileName().toString().endsWith(".samples")).toList()) {
               Files.copy(filePath5, filePath4.resolve(filePath5.getFileName()), StandardCopyOption.REPLACE_EXISTING);
               num++;
            }
         }

         System.out.println("copied " + num + " sample files to " + filePath4 + ": commit and push that folder");
      } else if (strings.length == 1 && strings[0].equals("train")) {
         for (String str : computeList(filePath, filePath2)) {
            System.out.println(str);
         }
      } else {
         System.out.println("usage: SharedTrainer share <your-name> | SharedTrainer train");
      }
   }

   public static List<String> computeList(Path path, Path path2) throws IOException {
      Path filePath = path.resolve("seed");
      Path filePath2 = path.resolve("samples");
      ArrayList list2 = new ArrayList();
      if (Files.isDirectory(filePath2)) {
         try (Stream<Path> stream2 = Files.list(filePath2)) {
            stream2.filter(routeVal -> Files.isDirectory(routeVal)).sorted().forEach(list2::add);
         }
      }

      TreeSet treeSet = new TreeSet();
      if (Files.isDirectory(filePath)) {
         try (Stream<Path> stream3 = Files.list(filePath)) {
            stream3.<String>map(routeVal -> routeVal.getFileName().toString()).filter(string -> string.endsWith(".bin")).forEach(treeSet::add);
         }
      }

      for (Path filePath3 : (Iterable<Path>)list2) {
         try (Stream<Path> stream4 = Files.list(filePath3)) {
            stream4.<String>map(routeVal -> routeVal.getFileName().toString())
               .filter(string -> string.endsWith(".bin.samples"))
               .forEach(string -> treeSet.add(string.substring(0, string.length() - 8)));
         }
      }

      Files.createDirectories(path2);
      ArrayList list3 = new ArrayList();
      StringBuilder sb = new StringBuilder(Long.toString(System.currentTimeMillis())).append('\n');

      for (String str : (Iterable<String>)treeSet) {
         ArrayList list4 = new ArrayList();

         for (Path filePath4 : (Iterable<Path>)list2) {
            NetComponent6.apply(filePath4.resolve(str + ".samples"), 50000, (ds, i, d) -> list4.add(new Object[]{ds, i, d}));
         }

         Collections.shuffle(list4, new Random(1L));
         boolean flag = str.contains("reset");
         NetComponent10 netComponent10 = new NetComponent10(new Random(1L));
         NetComponent3 netComponent3 = new NetComponent3(3, new Random(1L));
         if (flag) {
            netComponent3.matches(filePath.resolve(str));
         } else {
            netComponent10.matches(filePath.resolve(str));
         }

         for (Object[] objArr : (Iterable<Object[]>)list4) {
            if (flag) {
               netComponent3.applyAlt((double[])objArr[0], (Integer)objArr[1], (Double)objArr[2]);
            } else {
               netComponent10.apply((double[])objArr[0], (Double)objArr[2]);
            }
         }

         if (flag) {
            netComponent3.apply(path2.resolve(str));
         } else {
            netComponent10.apply(path2.resolve(str));
         }

         sb.append(str).append('\n');
         list3.add(
            str
               + ": "
               + list4.size()
               + " shared situations from "
               + list2.size()
               + " people, "
               + (flag ? netComponent3.getLong() : netComponent10.getLong())
               + " learned in all"
         );
      }

      Files.writeString(path2.resolve("index.txt"), sb);
      return list3;
   }

   public static void apply(Path path, Path path2) throws IOException {
      if (path2.getFileName().toString().contains("reset")) {
         NetComponent3 netComponent3 = new NetComponent3(3, new Random());
         if (!netComponent3.matches(path)) {
            return;
         }

         NetComponent6.apply(NetComponent6.computePath(path2), 50000, netComponent3::applyAlt);
         netComponent3.apply(path2);
      } else {
         NetComponent10 netComponent10 = new NetComponent10(new Random());
         if (!netComponent10.matches(path)) {
            return;
         }

         NetComponent6.apply(NetComponent6.computePath(path2), 50000, (ds, i, d) -> netComponent10.apply(ds, d));
         netComponent10.apply(path2);
      }
   }
}
