package kuro.core.scan;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

public final class ScanComponent {
   public static final int COUNT = 128;
   public static final int COUNTAlt = 1024;
   public static final int COUNTNext = 16;
   public final Map<UUID, ScanComponent.Entry> map = new LinkedHashMap<>();
   public final Set<UUID> set = new HashSet<>();
   public final Set<UUID> setAlt = new HashSet<>();
   public final List<ScanComponent.Entry> list = new ArrayList<>();
   public final List<ScanComponent.Entry2> listAlt = new ArrayList<>();
   public List<ScanComponent.Entry4> listNext = List.of();
   public List<ScanComponent.Entry5> listMain = List.of();
   public ScanComponent.Entry6 ref;
   public ScanComponent.Mode refAlt = ScanComponent.Mode.REF;
   public double value;
   public double valueAlt;
   public double valueNext;
   public double valueMain;
   public double valueSub;
   public long longVal;
   public long longValAlt;
   public long longValNext;
   public long longValMain;
   public long longValSub;
   public boolean flag;
   public int count;
   public int countAlt;
   public String text = "Start a survey near a possible area";

   public void updateAlt() {
      this.refAlt = ScanComponent.Mode.REF;
      this.map.clear();
      this.set.clear();
      this.setAlt.clear();
      this.list.clear();
      this.listAlt.clear();
      this.listNext = List.of();
      this.listMain = List.of();
      this.flag = false;
      this.ref = null;
      this.text = "Start a survey near a possible area";
   }

   public void apply(long l, double d, double e, Collection<ScanComponent.Entry4> collection, ScanComponent.Entry6 arg) {
      if (matches(d, 0.0, e) && arg != null) {
         boolean flag2 = this.ref != null && this.ref.equals(arg) && Math.hypot(d - this.value, e - this.valueAlt) <= 16.0;
         if (!flag2) {
            this.updateAlt();
         }

         if (!flag2 || this.listNext.isEmpty()) {
            this.value = d;
            this.valueAlt = e;
            this.listNext = collection.stream()
               .filter(argVal -> argVal != null && Math.abs((long)argVal.count) <= 1875000L && Math.abs((long)argVal.countAlt) <= 1875000L)
               .distinct()
               .limit(1024L)
               .toList();
            if (this.listNext.isEmpty()) {
               ArrayList list2 = new ArrayList();
               int num = computeInt(d);
               int num2 = computeInt(e);
               int num3 = Math.max(1, arg.countAlt / 16);

               for (int num4 = -num3; num4 <= num3; num4++) {
                  for (int num5 = -num3; num5 <= num3; num5++) {
                     list2.add(new ScanComponent.Entry4(num + num4, num2 + num5));
                  }
               }

               this.listNext = List.copyOf(list2);
            }
         }

         this.ref = arg;
         this.valueNext = Math.sqrt(2.0) * (arg.countAlt + (arg.count + 3) * 16.0);
         this.map.clear();
         this.set.clear();
         this.setAlt.clear();
         this.list.clear();
         this.count = 0;
         this.longValAlt = this.longValNext = this.longValSub = 0L;
         this.longVal = this.longValMain = l;
         this.flag = false;
         this.refAlt = ScanComponent.Mode.REFAlt;
         this.text = "Sampling area for 3 seconds";
      }
   }

   public void apply(long l, double d, double e, Collection<ScanComponent.Entry> collection) {
      if (this.refAlt != ScanComponent.Mode.REF && this.refAlt != ScanComponent.Mode.REFExtra) {
         if (!matches(d, 0.0, e)) {
            this.apply("Survey stopped after invalid coordinates");
         } else if (l >= this.longValMain
            && l - this.longValMain <= 15000L
            && l - this.longVal <= 900000L
            && (!this.flag || !(Math.hypot(d - this.valueMain, e - this.valueSub) > 96.0))) {
            this.valueMain = d;
            this.valueSub = e;
            this.flag = true;
            this.longValMain = l;
            LinkedHashMap map2 = new LinkedHashMap();

            for (ScanComponent.Entry mapEntry : collection) {
               if (map2.size() >= 128) {
                  break;
               }

               if (mapEntry != null && mapEntry.uUID != null && matches(mapEntry.value, mapEntry.valueAlt, mapEntry.valueNext)) {
                  map2.putIfAbsent(mapEntry.uUID, mapEntry);
               }
            }

            double dVal = Math.hypot(d - this.value, e - this.valueAlt);
            switch (this.refAlt) {
               case REFAlt:
                  for (ScanComponent.Entry mapEntry2 : (Iterable<ScanComponent.Entry>)map2.values()) {
                     if ((this.map.containsKey(mapEntry2.uUID) || this.map.size() < 128)
                        && Math.hypot(mapEntry2.value - this.value, mapEntry2.valueNext - this.valueAlt) <= this.ref.countAlt) {
                        this.map.put(mapEntry2.uUID, mapEntry2);
                     }
                  }

                  if (l - this.longVal >= 3000L && this.map.size() >= 2) {
                     this.refAlt = ScanComponent.Mode.REFNext;
                     this.text = "Leave the assumed-range circle";
                  } else if (l - this.longVal >= 30000L) {
                     this.apply("Need more samples near the centre");
                  }
                  break;
               case REFNext:
                  for (ScanComponent.Entry mapEntry3 : (Iterable<ScanComponent.Entry>)map2.values()) {
                     if (this.map.containsKey(mapEntry3.uUID)) {
                        this.map.put(mapEntry3.uUID, mapEntry3);
                     }
                  }

                  this.map.values().removeIf(arg -> Math.hypot(arg.value - this.value, arg.valueNext - this.valueAlt) > this.ref.countAlt);
                  if (dVal > this.valueNext) {
                     this.longValAlt = l;
                     this.refAlt = ScanComponent.Mode.REFMain;
                     this.countAlt = computeInt(d - this.value, e - this.valueAlt);
                     this.set.clear();
                     this.apply(map2);
                     this.text = "Stay outside the assumed-range circle";
                  }
                  break;
               case REFMain:
                  this.apply(map2);
                  if (dVal <= this.valueNext) {
                     this.refAlt = ScanComponent.Mode.REFNext;
                     this.longValAlt = 0L;
                     this.set.clear();
                     this.text = "Away period interrupted; leave the circle again";
                  } else if (l - this.longValAlt >= this.ref.longVal) {
                     this.longValSub = l - this.longValAlt;
                     this.refAlt = ScanComponent.Mode.REFSub;
                     this.text = "Return to the centre to compare";
                  } else {
                     this.text = "Stay outside for " + Math.max(0L, (this.ref.longVal - (l - this.longValAlt) + 999L) / 1000L) + "s";
                  }
                  break;
               case REFSub:
                  for (ScanComponent.Entry mapEntry4 : (Iterable<ScanComponent.Entry>)map2.values()) {
                     ScanComponent.Entry mapEntry5 = this.map.get(mapEntry4.uUID);
                     if (mapEntry5 != null && !this.set.contains(mapEntry4.uUID) && this.setAlt.add(mapEntry4.uUID)) {
                        double dVal2 = Math.sqrt(
                           Math.pow(mapEntry4.value - mapEntry5.value, 2.0)
                              + Math.pow(mapEntry4.valueAlt - mapEntry5.valueAlt, 2.0)
                              + Math.pow(mapEntry4.valueNext - mapEntry5.valueNext, 2.0)
                        );
                        if (!(dVal2 > 64.0)) {
                           this.count++;
                           if (this.longValNext == 0L) {
                              this.longValNext = l;
                           }

                           if (dVal2 >= this.ref.value) {
                              this.list.add(mapEntry5);
                           }
                        }
                     }
                  }

                  if (this.longValNext == 0L && dVal <= this.ref.countAlt) {
                     this.longValNext = l;
                  }

                  if (this.longValNext != 0L && l - this.longValNext >= 10000L) {
                     this.update();
                  }
            }
         } else {
            this.apply("Survey stopped after a teleport, long gap or timeout");
         }
      }
   }

   public void apply(Map<UUID, ScanComponent.Entry> map) {
      for (UUID uUID2 : map.keySet()) {
         if (this.map.containsKey(uUID2)) {
            this.set.add(uUID2);
         }
      }
   }

   public void apply(String string) {
      this.refAlt = ScanComponent.Mode.REFExtra;
      this.text = string;
   }

   public void update() {
      ScanComponent.Entry3 entry3 = new ScanComponent.Entry3(this.count, this.list.size(), this.longValSub, this.countAlt);
      HashSet set2 = new HashSet();
      if (entry3.check()) {
         for (ScanComponent.Entry4 entry4 : this.listNext) {
            long longVal2 = this.list
               .stream()
               .filter(
                  arg2 -> Math.abs(computeInt(arg2.value) - entry4.count) <= this.ref.count
                     && Math.abs(computeInt(arg2.valueNext) - entry4.countAlt) <= this.ref.count
               )
               .count();
            if (longVal2 >= 2L) {
               set2.add(entry4);
            }
         }
      }

      if (this.listAlt.size() == 16) {
         this.listAlt.removeFirst();
      }

      this.listAlt.add(new ScanComponent.Entry2(entry3, Set.copyOf(set2)));
      HashMap map2 = new HashMap();

      for (ScanComponent.Entry2 entry2 : this.listAlt) {
         for (ScanComponent.Entry4 entry42 : entry2.set) {
            map2.merge(entry42, 1, (a, b) -> (Integer)a + (Integer)b);
         }
      }

      this.listMain = this.listNext
         .stream()
         .map(arg -> new ScanComponent.Entry5(arg, (Integer)map2.getOrDefault(arg, 0)))
         .sorted(
            Comparator.comparingInt(ScanComponent.Entry5::countAlt)
               .reversed()
               .thenComparingDouble(arg -> Math.hypot(arg.ref.count * 16 + 8 - this.value, arg.ref.countAlt * 16 + 8 - this.valueAlt))
         )
         .toList();
      this.refAlt = ScanComponent.Mode.REFExtra;
      this.text = this.count < 2
         ? "Check inconclusive; need more samples"
         : this.list.size() + "/" + this.count + " updated across the gap; start again to repeat";
   }

   public ScanComponent.Mode get() {
      return this.refAlt;
   }

   public boolean check() {
      return this.refAlt != ScanComponent.Mode.REF;
   }

   public double getDoubleNext() {
      return this.value;
   }

   public double getDouble() {
      return this.valueAlt;
   }

   public double getDoubleAlt() {
      return this.valueNext;
   }

   public List<ScanComponent.Entry5> getListAlt() {
      return this.listMain;
   }

   public List<ScanComponent.Entry> getList() {
      return List.copyOf(this.list);
   }

   public String getTextAlt() {
      return this.text;
   }

   public int getInt() {
      int[] numArr = new int[4];

      for (ScanComponent.Entry2 entry2 : this.listAlt) {
         if (entry2.ref.check()) {
            numArr[entry2.ref.countNext]++;
         }
      }

      int num = 0;

      for (int num2 = 1; num2 < 4; num2++) {
         if (numArr[num2] < numArr[num]) {
            num = num2;
         }
      }

      return num;
   }

   public String getTextNext() {
      long longVal2 = this.listAlt.stream().filter(arg -> arg.ref.check()).count();
      long longVal3 = this.listAlt.stream().filter(arg -> arg.ref.check() && arg.ref.checkAlt()).count();
      return "Movement on "
         + longVal3
         + "/"
         + longVal2
         + " comparable checks; "
         + this.map.size()
         + " mobs; assumed range "
         + (this.ref == null ? "?" : this.ref.count)
         + " chunks";
   }

   public String getText() {
      StringBuilder sb = new StringBuilder("\nMob return survey\n")
         .append(this.getTextAlt())
         .append('\n')
         .append(this.getTextNext())
         .append('\n')
         .append("Movement is across an observation gap; player cause, exact home and Y remain unconfirmed.\n")
         .append("Positions can change before departure or during return. Range is configured, not measured.\n")
         .append("Mobs still received during the outside wait are excluded: ")
         .append(this.set.size())
         .append('\n');
      if (this.ref != null) {
         sb.append("Centre X/Z: ")
            .append(this.value)
            .append(", ")
            .append(this.valueAlt)
            .append("\nDeparture radius: ")
            .append(Math.round(this.valueNext))
            .append(" blocks\n");
      }

      for (int num = 0; num < this.listAlt.size(); num++) {
         ScanComponent.Entry3 entry3 = this.listAlt.get(num).ref;
         sb.append("Check ")
            .append(num + 1)
            .append(": ")
            .append(entry3.countAlt)
            .append('/')
            .append(entry3.count)
            .append(" moved/matched, outside ")
            .append(entry3.longVal / 1000L)
            .append("s, direction ")
            .append(entry3.countNext)
            .append('\n');
      }

      int num2 = this.listMain.isEmpty() ? 0 : this.listMain.getFirst().count;
      long longVal2 = this.listMain.stream().filter(arg -> arg.count == num2).count();
      sb.append("Highest support: ").append(num2).append(" independent checks, shared by ").append(longVal2).append(" candidate chunks\n");

      for (ScanComponent.Entry5 entry5 : this.listMain.stream().filter(arg -> arg.count > 0).limit(16L).toList()) {
         sb.append("Candidate chunk ")
            .append(entry5.ref.count)
            .append(", ")
            .append(entry5.ref.countAlt)
            .append(": ")
            .append(entry5.count)
            .append(" supporting checks; Y unknown\n");
      }

      return sb.toString();
   }

   public static int computeInt(double d, double e) {
      return Math.abs(d) >= Math.abs(e) ? (d >= 0.0 ? 0 : 2) : (e >= 0.0 ? 1 : 3);
   }

   public static int computeInt(double d) {
      return (int)Math.floor(d / 16.0);
   }

   public static boolean matches(double d, double e, double f) {
      return Double.isFinite(d) && Double.isFinite(e) && Double.isFinite(f) && Math.abs(d) <= 3.0E7 && Math.abs(f) <= 3.0E7 && e >= -2048.0 && e <= 2048.0;
   }

   public record Entry(UUID uUID, double value, double valueAlt, double valueNext) {

      public UUID uUIDAlt() {
         return this.uUID;
      }

      public double valueNextAlt() {
         return this.value;
      }

      public double getDouble() {
         return this.valueAlt;
      }

      public double getDoubleAlt() {
         return this.valueNext;
      }
   }

   public record Entry2(ScanComponent.Entry3 ref, Set<ScanComponent.Entry4> set) {

      public ScanComponent.Entry3 refAlt() {
         return this.ref;
      }

      public Set<ScanComponent.Entry4> setAlt() {
         return this.set;
      }
   }

   public record Entry3(int count, int countAlt, long longVal, int countNext) {

      public boolean check() {
         return this.count >= 2;
      }

      public boolean checkAlt() {
         return this.countAlt >= 2;
      }

      public int countNextAlt() {
         return this.count;
      }

      public int getIntAlt() {
         return this.countAlt;
      }

      public long longValAlt() {
         return this.longVal;
      }

      public int getInt() {
         return this.countNext;
      }
   }

   public record Entry4(int count, int countAlt) {

      public int countAltAlt() {
         return this.count;
      }

      public int getInt() {
         return this.countAlt;
      }
   }

   public record Entry5(ScanComponent.Entry4 ref, int count) {

      public ScanComponent.Entry4 refAlt() {
         return this.ref;
      }

      public int countAlt() {
         return this.count;
      }
   }

   public record Entry6(int count, int countAlt, long longVal, double value) {

      public Entry6 {
         count = Math.clamp(count, 3, 32);
         countAlt = Math.clamp(countAlt, 16, 128);
         longVal = Math.clamp(longVal, 10000, 180000);
         value = Double.isFinite(value) ? Math.clamp(value, 1.0, 16.0) : 3.0;
      }

      public int countAltAlt() {
         return this.count;
      }

      public int getInt() {
         return this.countAlt;
      }

      public long longValAlt() {
         return this.longVal;
      }

      public double valueAlt() {
         return this.value;
      }
   }

   public enum Mode {
      REF,
      REFAlt,
      REFNext,
      REFMain,
      REFSub,
      REFExtra;
   }
}
