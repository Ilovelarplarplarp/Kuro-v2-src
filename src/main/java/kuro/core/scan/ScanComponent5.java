package kuro.core.scan;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public final class ScanComponent5 {
   public static final int COUNT = 8192;
   public static final int COUNTAlt = 1024;
   public static final int COUNTNext = 65536;
   public static final ThreadPoolExecutor THREADPOOLEXECUTOR = new ThreadPoolExecutor(1, 1, 30L, TimeUnit.SECONDS, new ArrayBlockingQueue<>(1), runnable -> {
      Thread thread = new Thread(runnable, "KuroPlus pinpoint");
      thread.setDaemon(true);
      thread.setPriority(1);
      return thread;
   }, (runnable, threadPoolExecutor) -> {
      Runnable task = threadPoolExecutor.getQueue().poll();
      if (task instanceof Future future2) {
         future2.cancel(false);
      }

      if (!threadPoolExecutor.isShutdown()) {
         threadPoolExecutor.execute(runnable);
      } else if (runnable instanceof Future future3) {
         future3.cancel(false);
      }
   });
   public final LinkedHashMap<Integer, ScanComponent5.Entry5> map = new LinkedHashMap<>();
   public final LinkedHashSet<Long> linkedHashSet = new LinkedHashSet<>();
   public final LinkedHashSet<Long> linkedHashSetAlt = new LinkedHashSet<>();
   public List<ScanComponent5.Entry4> list = List.of();
   public int count;
   public int countAlt = Integer.MIN_VALUE;
   public int countNext = Integer.MIN_VALUE;
   public boolean flag;
   public long longVal;
   public long longValAlt;
   public long longValNext;
   public long longValMain = Long.MIN_VALUE;
   public long longValSub = Long.MIN_VALUE;
   public Future<ScanComponent5.Entry> future;
   public ScanComponent5.Entry3 ref;
   public ScanComponent4.Entry refAlt;
   public long longValExtra;
   public ScanComponent5.Entry2 refNext;
   public int countMain = 6;
   public long longValCore = 35000L;
   public int countSub = -1;
   public long longValAux = Long.MIN_VALUE;
   public int countExtra = 0;
   public boolean flagAlt = false;
   public long longVal_8 = 0L;

   public void apply(int i, double d) {
      this.countMain = Math.clamp(i, 3, 12);
      double future3 = Double.isFinite(d) && d > 0.0 ? d : 3500.0;
      this.longValCore = Math.clamp(Math.round(future3 * 22.0), 15000L, 350000L);
   }

   public void updateAlt() {
      this.longVal++;
      if (this.future != null) {
         this.future.cancel(true);
      }

      this.future = null;
      this.map.clear();
      this.linkedHashSet.clear();
      this.linkedHashSetAlt.clear();
      this.list = List.of();
      this.flag = false;
      this.ref = null;
      this.refAlt = null;
      this.refNext = null;
      this.longValAlt++;
      this.longValNext = 0L;
      this.longValMain = this.longValSub = Long.MIN_VALUE;
      this.countAlt = this.countNext = Integer.MIN_VALUE;
      this.countSub = -1;
      this.longValAux = Long.MIN_VALUE;
      this.countExtra = 0;
      this.flagAlt = false;
      this.longVal_8 = 0L;
   }

   public List<int[]> getList() {
      ArrayList list2 = new ArrayList(this.linkedHashSetAlt.size());

      for (long longVal2 : this.linkedHashSetAlt) {
         list2.add(new int[]{(int)longVal2, (int)(longVal2 >> 32)});
      }

      return list2;
   }

   public void apply(ScanComponent5.Entry5 arg) {
      if (arg != null && arg.count > 0 && Math.abs((long)arg.countAlt) <= 1875000L && Math.abs((long)arg.countNext) <= 1875000L) {
         if (!this.map.containsKey(arg.count)) {
            if (this.map.size() == 8192) {
               this.map.remove(this.map.keySet().iterator().next());
            }

            this.map.put(arg.count, arg);
            this.longValAlt++;
         }
      }
   }

   public void update() {
      if (!this.list.isEmpty()) {
         int num = 0;

         for (int num2 = 0; num2 < this.list.size(); num2++) {
            if (this.list.get(num2).count == this.count) {
               num = num2 + 1;
               break;
            }
         }

         this.apply(this.list.get(num % this.list.size()).count);
      }
   }

   public void apply(int i) {
      if (!this.flag || this.count != i) {
         this.longVal++;
         if (this.future != null) {
            this.future.cancel(true);
         }

         this.future = null;
         this.count = i;
         this.flag = true;
         this.ref = null;
         this.refAlt = null;
         this.refNext = null;
         this.longValNext = 0L;
         this.longValMain = this.longValSub = Long.MIN_VALUE;
         this.countSub = -1;
         this.longValAux = Long.MIN_VALUE;
         this.countExtra = 0;
         this.flagAlt = false;
         this.longVal_8 = 0L;
      }
   }

   public ScanComponent5.Entry2 get() {
      return this.refNext;
   }

   public int getInt() {
      return this.map.size();
   }

   public int getIntAlt() {
      return this.linkedHashSet.size();
   }

   public boolean check() {
      return this.future != null && !this.future.isDone();
   }

   public static int computeInt(double d) {
      return (int)Math.floor(d / 16.0);
   }

   public static long computeLong(int i, int j) {
      return i & 4294967295L | (long)j << 32;
   }

   public ScanComponent5.Entry2 compute(long l, double d, double e, float f, List<ScanComponent5.Entry4> list) {
      if (Double.isFinite(d) && Double.isFinite(e) && !(Math.abs(d) > 3.0E7) && !(Math.abs(e) > 3.0E7)) {
         int num = computeInt(d);
         int num2 = computeInt(e);
         int num3 = Math.max(2, this.countMain - 1);
         if (num != this.countAlt || num2 != this.countNext) {
            for (int num4 = -num3; num4 <= num3; num4++) {
               for (int num5 = -num3; num5 <= num3; num5++) {
                  this.linkedHashSet.add(computeLong(num + num4, num2 + num5));
               }
            }

            while (this.linkedHashSet.size() > 65536) {
               this.linkedHashSet.remove(this.linkedHashSet.iterator().next());
            }

            this.countAlt = num;
            this.countNext = num2;
         }

         this.list = list.stream()
            .filter(arg -> arg != null && Double.isFinite(arg.value) && Double.isFinite(arg.valueAlt) && !arg.list.isEmpty())
            .limit(32L)
            .toList();
         if (this.list.isEmpty()) {
            if (this.flag) {
               this.longVal++;
               if (this.future != null) {
                  this.future.cancel(true);
               }

               this.future = null;
            }

            this.flag = false;
            this.ref = null;
            this.refAlt = null;
            this.refNext = null;
            return null;
         } else {
            ScanComponent5.Entry4 entry4 = this.flag ? this.list.stream().filter(arg -> arg.count == this.count).findFirst().orElse(null) : null;
            if (entry4 == null) {
               entry4 = this.list.stream().min(Comparator.comparingDouble(arg -> Math.hypot(arg.value - d, arg.valueAlt - e))).orElseThrow();
               this.apply(entry4.count);
            }

            long longVal2 = ((this.longValAlt * 31L + entry4.count) * 31L + this.linkedHashSet.size() / 4) * 31L + this.countMain;

            for (ScanComponent5.Entry5 entry5 : entry4.list) {
               longVal2 = longVal2 * 31L + entry5.count;
            }

            if (this.future != null && this.future.isDone()) {
               try {
                  ScanComponent5.Entry mapEntry = this.future.get();
                  if (mapEntry.longVal == this.longVal && mapEntry.count == this.count) {
                     this.ref = mapEntry.ref;
                     this.longValSub = mapEntry.longValAlt;
                  }
               } catch (CancellationException | ExecutionException executionException) {
                  this.longValMain = Long.MIN_VALUE;
               } catch (InterruptedException interruptedException) {
                  Thread.currentThread().interrupt();
               }

               this.future = null;
            }

            if (this.future == null && longVal2 != this.longValSub && longVal2 != this.longValMain && l - this.longValNext >= 300L) {
               long longVal3 = this.longVal;
               long longVal4 = longVal2;
               int num6 = this.count;
               int num7 = this.countMain;
               long longVal5 = this.longValCore;
               Set set2 = Set.copyOf(this.linkedHashSet);
               List list2 = this.computeList(entry4, longVal5);
               long longVal6 = entry4.longVal;

               for (ScanComponent5.Entry5 entry52 : (Iterable<ScanComponent5.Entry5>)list2) {
                  longVal6 = Math.max(longVal6, entry52.longVal);
               }

               long longVal7 = longVal6;
               this.longValNext = l;
               this.longValMain = longVal2;
               this.future = THREADPOOLEXECUTOR.submit(() -> new ScanComponent5.Entry(longVal3, num6, longVal4, compute(list2, longVal7, num7, longVal5, set2)));
            }

            boolean flag2 = this.ref != null && this.ref.flagAlt && !this.ref.flagMain;
            if (flag2) {
               this.linkedHashSetAlt.add(computeLong(this.ref.count, this.ref.countAlt));
               if (this.countSub < 0) {
                  this.countSub = entry4.list.size();
                  this.longValAux = entry4.longVal;
                  this.countExtra = this.ref.countExtra;
                  this.flagAlt = false;
               } else if (!this.flagAlt) {
                  if (entry4.list.size() > this.countSub || entry4.longVal > this.longValAux) {
                     this.flagAlt = true;
                     this.longVal_8 = l;
                     this.refAlt = null;
                  }
               } else if (this.ref.countExtra >= this.countExtra + 3
                  && l - this.longVal_8 >= 5000L
                  && (entry4.list.size() > this.countSub || entry4.longVal > this.longValAux)) {
                  this.countSub = entry4.list.size();
                  this.longValAux = entry4.longVal;
                  this.countExtra = this.ref.countExtra;
                  this.flagAlt = false;
               }
            }

            boolean flag3 = flag2 && !this.flagAlt;
            double dVal = flag3 ? this.ref.count * 16.0 + 8.0 : (this.ref != null && this.ref.countExtra >= 5 ? this.ref.countNext * 16.0 + 8.0 : entry4.value);
            double dVal2 = flag3
               ? this.ref.countAlt * 16.0 + 8.0
               : (this.ref != null && this.ref.countExtra >= 5 ? this.ref.countMain * 16.0 + 8.0 : entry4.valueAlt);
            int num8 = this.ref != null && this.ref.countExtra >= 5 ? this.ref.countNext : computeInt(entry4.value);
            int num9 = this.ref != null && this.ref.countExtra >= 5 ? this.ref.countMain : computeInt(entry4.valueAlt);
            double dVal3 = flag3 ? Math.sqrt(2.0) * 24.0 : Math.clamp((Math.max(this.countMain, entry4.countNext) + 2) * 16.0, 64.0, 224.0);
            if (!flag3) {
               boolean flag4 = this.refAlt != null && Math.max(Math.abs(this.refAlt.countMainAlt() - num), Math.abs(this.refAlt.getIntNext() - num2)) <= 1;
               boolean flag5 = this.refAlt != null
                  && ScanComponent4.computeInt(num8, num9, this.refAlt.countMainAlt(), this.refAlt.getIntNext(), this.countMain, this.linkedHashSet::contains)
                     < 2;
               if (this.refAlt == null || flag4 || flag5 || l - this.longValExtra >= 16000L) {
                  this.refAlt = ScanComponent4.compute(num8, num9, num, num2, this.countMain, this.linkedHashSet::contains);
                  this.longValExtra = l;
                  if (this.refAlt == null && this.flagAlt) {
                     int num10 = this.countMain + 3;

                     for (int num11 = -num10; num11 <= num10; num11++) {
                        for (int num12 = -num10; num12 <= num10; num12++) {
                           int num13 = num8 + num11;
                           int num14 = num9 + num12;
                           if (Math.max(Math.abs(num13 - num), Math.abs(num14 - num2)) > 2) {
                              this.linkedHashSet.remove(computeLong(num13, num14));
                           }
                        }
                     }

                     this.refAlt = ScanComponent4.compute(num8, num9, num, num2, this.countMain, this.linkedHashSet::contains);
                     this.longValExtra = l;
                  }

                  if (this.refAlt == null && this.ref != null && this.ref.flagNext) {
                     this.refAlt = new ScanComponent4.Entry((this.ref.countCore + this.ref.count_8) / 2, (this.ref.countAux + this.ref.count_9) / 2, 0, 0);
                  }
               }
            } else {
               this.refAlt = null;
            }

            int num15 = this.countMain + 3;
            int num16 = (num15 * 2 + 1) * (num15 * 2 + 1);
            int num17 = 0;

            for (int num18 = -num15; num18 <= num15; num18++) {
               for (int num19 = -num15; num19 <= num15; num19++) {
                  if (!this.linkedHashSet.contains(computeLong(num8 + num18, num9 + num19))) {
                     num17++;
                  }
               }
            }

            double dVal4 = 1.0 - Math.clamp((double)num17 / num16, 0.0, 1.0);
            int num20 = this.ref == null
               ? (int)entry4.list.stream().map(arg -> computeLong(arg.countAlt, arg.countNext)).distinct().count()
               : this.ref.countExtra;
            int num21 = this.ref == null ? Math.min(29, num20 * 6) : this.ref.count_10;
            int num22 = this.countMain <= 4 ? 5 : 6;
            String str = flag3
               ? "Narrowed to 3×3 chunks"
               : (
                  this.ref != null && this.ref.flagMain
                     ? "Sample limit · keep investigating"
                     : (
                        num20 < num22
                           ? "Need more distinct chunks (" + num20 + "/" + num22 + ")"
                           : (
                              this.ref != null && this.ref.flag
                                 ? (this.ref.text != null ? "Need " + this.ref.text : "Sweep outer perimeter")
                                 : "Refining the search area"
                           )
                     )
               );
            long longVal8 = this.ref == null ? entry4.longVal : this.ref.longVal;
            String str2 = flag3
               ? "Search the highlighted 3×3 region · Y unknown"
               : (
                  this.refAlt != null
                     ? "Follow the arrow to bound the area"
                     : (l - longVal8 > 15000L ? "No fresh signals · fly lower / check edges" : "Perimeter covered · checking interior")
               );
            this.refNext = new ScanComponent5.Entry2(
               entry4.countAlt,
               dVal,
               dVal2,
               dVal3,
               this.refAlt == null ? dVal : this.refAlt.countMainAlt() * 16.0 + 8.0,
               this.refAlt == null ? dVal2 : this.refAlt.getIntNext() * 16.0 + 8.0,
               this.refAlt != null,
               d,
               e,
               f,
               num21,
               num20,
               this.ref == null ? Double.NaN : this.ref.value,
               flag3,
               this.ref != null && this.ref.flagNext,
               dVal4,
               str,
               str2,
               longVal8,
               this.check()
            );
            return this.refNext;
         }
      } else {
         this.refNext = null;
         return null;
      }
   }

   public List<ScanComponent5.Entry5> computeList(ScanComponent5.Entry4 arg, long l) {
      LinkedHashMap map2 = new LinkedHashMap();

      for (ScanComponent5.Entry5 entry5 : arg.list) {
         map2.putIfAbsent(entry5.count, entry5);
      }

      int[] numArr = map2.keySet().stream().mapToInt(val -> ((Integer)val).intValue()).sorted().toArray();
      int num = computeInt(arg.value);
      int num2 = computeInt(arg.valueAlt);
      int num3 = Math.max(14, this.countMain * 3);
      long longVal2 = Math.max(10000L, l / 2L);

      for (ScanComponent5.Entry5 entry52 : this.map.values()) {
         if (!map2.containsKey(entry52.count) && Math.max(Math.abs(entry52.countAlt - num), Math.abs(entry52.countNext - num2)) <= num3) {
            int num4 = Arrays.binarySearch(numArr, entry52.count);
            if (num4 < 0) {
               num4 = -num4 - 1;
               if (num4 < numArr.length && (long)numArr[num4] - entry52.count < longVal2 || num4 > 0 && (long)entry52.count - numArr[num4 - 1] < longVal2) {
                  map2.put(entry52.count, entry52);
               }
            }
         }
      }

      return List.copyOf(map2.values());
   }

   public static ScanComponent5.Entry3 compute(List<ScanComponent5.Entry5> list, long l) {
      return compute(list, l, 6, 35000L, Set.of());
   }

   public static ScanComponent5.Entry3 compute(List<ScanComponent5.Entry5> list, long l, int i, long m, Set<Long> set) {
      boolean flag2 = list.size() > 1024;
      List list2 = list;
      if (flag2) {
         ArrayList list3 = new ArrayList(1024);

         for (int num = 0; num < 1024; num++) {
            list3.add((ScanComponent5.Entry5)list.get((int)((long)num * list.size() / 1024L)));
         }

         list2 = list3;
      }

      int num2 = list2.size();
      int[] numArr = new int[num2];
      int[] numArr2 = new int[num2];
      int[] numArr3 = new int[num2];

      for (int num3 = 0; num3 < num2; num3++) {
         ScanComponent5.Entry5 entry5 = (ScanComponent5.Entry5)list2.get(num3);
         numArr[num3] = entry5.count;
         numArr2[num3] = entry5.countAlt;
         numArr3[num3] = entry5.countNext;
      }

      ScanComponent4.Part part = ScanComponent4.compute(numArr, numArr2, numArr3, num2, i, m, set != null ? set::contains : lx -> false);
      return part == null
         ? null
         : new ScanComponent5.Entry3(
            part.count,
            part.countAlt,
            part.countNext,
            part.countMain,
            part.value,
            part.countSub,
            part.flag,
            part.countExtra,
            part.flagAlt && !flag2,
            part.flagNext,
            part.countAux,
            part.count_8,
            part.count_9,
            part.count_10,
            flag2 ? Math.min(85, part.getInt()) : part.getInt(),
            part.getText(),
            flag2,
            l
         );
   }

   public String getText() {
      StringBuilder sb = new StringBuilder("\nEntity-age pinpoint\nObservations: ")
         .append(this.map.size())
         .append("; visited chunks: ")
         .append(this.linkedHashSet.size())
         .append("; computing: ")
         .append(this.check())
         .append('\n');
      if (this.refNext != null) {
         sb.append(
            String.format(
               Locale.ROOT,
               "Find %d X/Z %.1f, %.1f; progress %d%% (heuristic); %d chunks; rank %.3f; narrowed %s; evidence %d; Y unknown\n",
               this.refNext.count,
               this.refNext.value,
               this.refNext.valueAlt,
               this.refNext.countAlt,
               this.refNext.countNext,
               this.refNext.valueAux,
               this.refNext.flagAlt,
               this.refNext.longVal
            )
         );
      }

      return sb.append("Pinpoint labels describe an estimated 3×3-chunk region, not an exact player block or a measured probability.\n").toString();
   }

   public record Entry(long longVal, int count, long longValAlt, ScanComponent5.Entry3 ref) {

      public long longValAltAlt() {
         return this.longVal;
      }

      public int countAlt() {
         return this.count;
      }

      public long getLong() {
         return this.longValAlt;
      }

      public ScanComponent5.Entry3 refAlt() {
         return this.ref;
      }
   }

   public record Entry2(
      int count,
      double value,
      double valueAlt,
      double valueNext,
      double valueMain,
      double valueSub,
      boolean flag,
      double valueExtra,
      double valueCore,
      float amount,
      int countAlt,
      int countNext,
      double valueAux,
      boolean flagAlt,
      boolean flagNext,
      double value_8,
      String text,
      String textAlt,
      long longVal,
      boolean flagMain
   ) {

      public int countNextAlt() {
         return this.count;
      }

      public double value_8Alt() {
         return this.value;
      }

      public double getDoubleAlt() {
         return this.valueAlt;
      }

      public double getDoubleSub() {
         return this.valueNext;
      }

      public double getDoubleNext() {
         return this.valueMain;
      }

      public double getDoubleExtra() {
         return this.valueSub;
      }

      public boolean flagMainAlt() {
         return this.flag;
      }

      public double getDoubleCore() {
         return this.valueExtra;
      }

      public double getDouble() {
         return this.valueCore;
      }

      public float amountAlt() {
         return this.amount;
      }

      public int getInt() {
         return this.countAlt;
      }

      public int getIntAlt() {
         return this.countNext;
      }

      public double getDoubleAux() {
         return this.valueAux;
      }

      public boolean checkAlt() {
         return this.flagAlt;
      }

      public boolean check() {
         return this.flagNext;
      }

      public double getDoubleMain() {
         return this.value_8;
      }

      public String textAltAlt() {
         return this.text;
      }

      public String getText() {
         return this.textAlt;
      }

      public long longValAlt() {
         return this.longVal;
      }

      public boolean checkNext() {
         return this.flagMain;
      }
   }

   public record Entry3(
      int count,
      int countAlt,
      int countNext,
      int countMain,
      double value,
      int countSub,
      boolean flag,
      int countExtra,
      boolean flagAlt,
      boolean flagNext,
      int countCore,
      int countAux,
      int count_8,
      int count_9,
      int count_10,
      String text,
      boolean flagMain,
      long longVal
   ) {

      public int count_10Alt() {
         return this.count;
      }

      public int getInt() {
         return this.countAlt;
      }

      public int getIntExt() {
         return this.countNext;
      }

      public int getIntAlt() {
         return this.countMain;
      }

      public double valueAlt() {
         return this.value;
      }

      public int getIntAux() {
         return this.countSub;
      }

      public boolean flagMainAlt() {
         return this.flag;
      }

      public int getIntNext() {
         return this.countExtra;
      }

      public boolean checkAlt() {
         return this.flagAlt;
      }

      public boolean check() {
         return this.flagNext;
      }

      public int getIntCore() {
         return this.countCore;
      }

      public int getIntEx() {
         return this.countAux;
      }

      public int getIntSub() {
         return this.count_8;
      }

      public int getIntExtra() {
         return this.count_9;
      }

      public int getIntMain() {
         return this.count_10;
      }

      public String textAlt() {
         return this.text;
      }

      public boolean checkNext() {
         return this.flagMain;
      }

      public long longValAlt() {
         return this.longVal;
      }
   }

   public record Entry4(int count, int countAlt, double value, double valueAlt, int countNext, long longVal, List<ScanComponent5.Entry5> list) {

      public Entry4 {
         list = List.copyOf(list);
      }

      public int countNextAlt() {
         return this.count;
      }

      public int getIntAlt() {
         return this.countAlt;
      }

      public double valueAltAlt() {
         return this.value;
      }

      public double getDouble() {
         return this.valueAlt;
      }

      public int getInt() {
         return this.countNext;
      }

      public long longValAlt() {
         return this.longVal;
      }

      public List<ScanComponent5.Entry5> listAlt() {
         return this.list;
      }
   }

   public record Entry5(int count, int countAlt, int countNext, long longVal) {

      public int countNextAlt() {
         return this.count;
      }

      public int getInt() {
         return this.countAlt;
      }

      public int getIntAlt() {
         return this.countNext;
      }

      public long longValAlt() {
         return this.longVal;
      }
   }
}
