package kuro.neo.pathing.coarse;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kuro.neo.pathing.actions.MotionTemplate;
import kuro.neo.pathing.core.MovementId;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class TemplateGroups {
   @NotNull
   public List<TemplateGroups.Key> list;
   @NotNull
   public final List<TemplateGroups.Key> listAlt;
   @NotNull
   public int[] countArray;
   @NotNull
   public int[] countArrayAlt;
   @NotNull
   public int[] countArrayNext;
   @NotNull
   public int[] countArrayMain;
   @NotNull
   public int[] countArraySub;
   @NotNull
   public int[] countArrayExtra;

   public TemplateGroups(@NotNull List<MotionTemplate> list) {
      super();
      Intrinsics.checkNotNullParameter(list, "");
      Iterable items = list;
      TemplateGroups templateGroups = this;
      int num = 0;
      Iterable items2 = items;
      ArrayList list2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
      int num2 = 0;

      for (Object obj : items2) {
         MotionTemplate motionTemplate = (MotionTemplate)obj;
         ArrayList list3 = list2;
         boolean flag = false;
         list3.add(MovementId.matches(motionTemplate.getText(), MovementId.REF.getTextMain()) ? null : new TemplateGroups.Key(motionTemplate.getIntNext(), motionTemplate.getIntAlt()));
      }

      templateGroups.list = list2;
      Iterable items3 = CollectionsKt.distinct(CollectionsKt.filterNotNull(this.list));
      Function1[] fnArr = new Function1[]{k -> ((TemplateGroups.Key)k).getIntMain(), k -> ((TemplateGroups.Key)k).getInt()};
      this.listAlt = CollectionsKt.sortedWith(items3, ComparisonsKt.compareBy(fnArr));
      items = CollectionsKt.withIndex(this.listAlt);
      templateGroups = this;
      num = 0;
      int num3 = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(items, 10)), 16);
      Iterable items4 = items;
      Map map = new LinkedHashMap(num3);
      boolean flag2 = false;

      for (Object obj2 : items4) {
         Map map2 = map;
         IndexedValue indexedValue = (IndexedValue)obj2;
         boolean flag3 = false;
         Pair pair = TuplesKt.to(indexedValue.getValue(), indexedValue.getIndex());
         map2.put(pair.getFirst(), pair.getSecond());
      }

      Map map3 = map;
      templateGroups = templateGroups;
      boolean flag4 = false;
      int num4 = 0;
      num2 = list.size();
      int[] numArr = new int[num2];

      while (num4 < num2) {
         int num5 = num4;
         int[] numArr2 = numArr;
         int num6 = num5;
         TemplateGroups.Key key = this.list.get(num5);
         int num7;
         if (key != null) {
            TemplateGroups.Key key2 = key;
            int num8 = num5;
            int[] numArr3 = numArr;
            boolean flag5 = false;
            int num9 = ((Number)MapsKt.getValue(map3, key2)).intValue();
            numArr2 = numArr3;
            num6 = num8;
            num7 = num9;
         } else {
            num7 = -1;
         }

         numArr2[num6] = num7;
         num4++;
      }

      templateGroups.countArray = numArr;
      int num10 = 0;
      num = this.listAlt.size();
      int[] numArr4 = new int[num];
      templateGroups = this;

      while (num10 < num) {
         int num11 = num10;
         numArr4[num11] = this.listAlt.get(num11).getIntMain();
         num10++;
      }

      templateGroups.countArrayAlt = numArr4;
      int num12 = 0;
      num = this.listAlt.size();
      int[] numArr5 = new int[num];
      templateGroups = this;

      while (num12 < num) {
         int num13 = num12;
         numArr5[num13] = this.listAlt.get(num13).getInt();
         num12++;
      }

      templateGroups.countArrayNext = numArr5;
      int num14 = 0;
      num = this.listAlt.size();
      int[] numArr6 = new int[num];
      templateGroups = this;

      while (num14 < num) {
         int num15 = num14;
         Iterable items5 = (Iterable)CollectionsKt.getIndices(list);
         int num16 = num15;
         int[] numArr7 = numArr6;
         flag2 = false;
         Iterable items6 = items5;
         ArrayList list4 = new ArrayList();
         boolean flag6 = false;

         for (Object obj3 : items6) {
            int num17 = ((Number)obj3).intValue();
            boolean flag7 = false;
            if (this.countArray[num17] == num15) {
               list4.add(obj3);
            }
         }

         List list5 = list4;
         Iterable items7 = list5;
         num16 = num16;
         numArr7 = numArr7;
         Iterator iter = items7.iterator();
         if (!iter.hasNext()) {
            throw new NoSuchElementException();
         }

         int num18 = ((Number)iter.next()).intValue();
         boolean flag8 = false;
         int num19 = ((MotionTemplate)list.get(num18)).getInt();

         while (iter.hasNext()) {
            int num20 = ((Number)iter.next()).intValue();
            flag6 = false;
            int num21 = ((MotionTemplate)list.get(num20)).getInt();
            if (num19 > num21) {
               num19 = num21;
            }
         }

         int num22 = num19;
         numArr7[num16] = num22;
         num14++;
      }

      templateGroups.countArrayMain = numArr6;
      int num23 = 0;
      num = this.listAlt.size();
      int[] numArr8 = new int[num];
      templateGroups = this;

      while (num23 < num) {
         int num24 = num23;
         Iterable items8 = (Iterable)CollectionsKt.getIndices(list);
         int num25 = num24;
         int[] numArr9 = numArr8;
         flag2 = false;
         Iterable items9 = items8;
         ArrayList list6 = new ArrayList();
         boolean flag9 = false;

         for (Object obj4 : items9) {
            int num26 = ((Number)obj4).intValue();
            boolean flag10 = false;
            if (this.countArray[num26] == num24) {
               list6.add(obj4);
            }
         }

         List list7 = list6;
         Iterable items10 = list7;
         num25 = num25;
         numArr9 = numArr9;
         Iterator iter2 = items10.iterator();
         if (!iter2.hasNext()) {
            throw new NoSuchElementException();
         }

         int num27 = ((Number)iter2.next()).intValue();
         boolean flag11 = false;
         int num28 = ((MotionTemplate)list.get(num27)).getInt();

         while (iter2.hasNext()) {
            int num29 = ((Number)iter2.next()).intValue();
            flag9 = false;
            int num30 = ((MotionTemplate)list.get(num29)).getInt();
            if (num28 < num30) {
               num28 = num30;
            }
         }

         int num31 = num28;
         numArr9[num25] = num31;
         num23++;
      }

      templateGroups.countArraySub = numArr8;
      items3 = (Iterable)CollectionsKt.getIndices(list);
      Function1[] fnArr2 = new Function1[]{item -> computeComparable(this, (Integer)item), item -> computeComparable(this, (Integer)item)};
      List list8 = CollectionsKt.sortedWith(items3, ComparisonsKt.compareBy(fnArr2));
      templateGroups = this;
      boolean flag12 = false;
      int[] numArr10 = new int[list.size()];
      int[] numArr11 = numArr10;
      flag2 = false;
      Iterable items11 = list8;
      boolean flag13 = false;
      int num32 = 0;

      for (Object obj5 : items11) {
         int num33 = num32++;
         if (num33 < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         int num34 = ((Number)obj5).intValue();
         int num35 = num33;
         boolean flag14 = false;
         numArr11[num34] = num35;
      }

      templateGroups.countArrayExtra = numArr10;
   }

   @NotNull
   public final int[] getExtra() {
      return this.countArray;
   }

   @NotNull
   public final int[] getAlt() {
      return this.countArrayAlt;
   }

   @NotNull
   public final int[] getNext() {
      return this.countArrayNext;
   }

   @NotNull
   public final int[] getMain() {
      return this.countArrayMain;
   }

   @NotNull
   public final int[] get() {
      return this.countArraySub;
   }

   public final int getInt() {
      return this.listAlt.size();
   }

   @NotNull
   public final int[] getSub() {
      return this.countArrayExtra;
   }

   public static final Comparable computeComparable(TemplateGroups arg, int i) {
      return arg.countArray[i] < 0 ? Integer.MAX_VALUE : arg.countArray[i];
   }

   public static final Comparable computeComparable(int i) {
      return i;
   }

   public static final class Key {
      public final int count;
      public final int countAlt;

      public Key(int i, int j) {
         this.count = i;
         this.countAlt = j;
      }

      public final int getIntMain() {
         return this.count;
      }

      public final int getInt() {
         return this.countAlt;
      }

      public final int getIntNext() {
         return this.count;
      }

      public final int getIntAlt() {
         return this.countAlt;
      }

      @NotNull
      public final TemplateGroups.Key compute(int i, int j) {
         return new TemplateGroups.Key(i, j);
      }

      public static TemplateGroups.Key compute(TemplateGroups.Key arg, int i, int j, int k, Object object) {
         if ((k & 1) != 0) {
            i = arg.count;
         }

         if ((k & 2) != 0) {
            j = arg.countAlt;
         }

         return arg.compute(i, j);
      }

      @NotNull
      @Override
      public String toString() {
         return "Key(dy=" + this.count + ", dz=" + this.countAlt + ")";
      }

      @Override
      public int hashCode() {
         int num = Integer.hashCode(this.count);
         return num * 31 + Integer.hashCode(this.countAlt);
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else if (!(object instanceof TemplateGroups.Key key)) {
            return false;
         } else {
            return this.count != key.count ? false : this.countAlt == key.countAlt;
         }
      }
   }
}
