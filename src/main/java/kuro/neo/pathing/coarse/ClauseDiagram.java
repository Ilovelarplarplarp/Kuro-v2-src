package kuro.neo.pathing.coarse;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.actions.StampProgram;
import org.jetbrains.annotations.NotNull;

public final class ClauseDiagram {
   @NotNull
   public static final ClauseDiagram.Companion REF = new ClauseDiagram.Companion();
   public final int count;
   @NotNull
   public final int[] countArray;
   @NotNull
   public final int[] countArrayAlt;
   @NotNull
   public final int[] countArrayNext;
   @NotNull
   public final int[] countArrayMain;
   public static final int COUNT = -1;
   public static final int COUNTAlt = -2;

   public ClauseDiagram(int i, int[] is, int[] js, int[] ks, int[] ls) {
      this.count = i;
      this.countArray = is;
      this.countArrayAlt = js;
      this.countArrayNext = ks;
      this.countArrayMain = ls;
   }

   public final int getInt() {
      return this.count;
   }

   public final int computeIntAlt(int i) {
      return this.countArray[i];
   }

   public final int computeIntMain(int i) {
      return this.countArrayAlt[i];
   }

   public final int computeInt(int i) {
      return this.countArrayAlt[i + 1];
   }

   public final int computeIntSub(int i) {
      return this.countArrayNext[i];
   }

   public final int computeIntNext(int i) {
      return this.countArrayMain[i];
   }

   public ClauseDiagram(int i, int[] is, int[] js, int[] ks, int[] ls, DefaultConstructorMarker defaultConstructorMarker) {
      this(i, is, js, ks, ls);
   }

   public static final class Companion {
      public Companion() {
      }

      @NotNull
      public final ClauseDiagram compute(@NotNull boolean[] bls, int i) {
         Intrinsics.checkNotNullParameter(bls, "");
         int num = StampProgram.REF.getIntNext();
         ArrayList list = new ArrayList();
         ArrayList list2 = new ArrayList();
         ArrayList list3 = new ArrayList();
         ArrayList list4 = new ArrayList();
         HashMap map = new HashMap();
         int num2 = computeInt(i, bls, num, map, list, list2, list3, list4, 0, 0);
         list2.add(list3.size());
         return new ClauseDiagram(
            num2, CollectionsKt.toIntArray(list), CollectionsKt.toIntArray(list2), CollectionsKt.toIntArray(list3), CollectionsKt.toIntArray(list4), null
         );
      }

      public static final int computeInt(
         int i,
         boolean[] bls,
         int j,
         HashMap<List<Integer>, Integer> hashMap,
         ArrayList<Integer> arrayList,
         ArrayList<Integer> arrayList2,
         ArrayList<Integer> arrayList3,
         ArrayList<Integer> arrayList4,
         int k,
         int l
      ) {
         if (k == i) {
            return bls[l] ? -1 : -2;
         }

         int num3 = 0;
         int[] numArr = new int[j];

         while (num3 < j) {
            int num4 = num3;
            numArr[num4] = computeInt(i, bls, j, hashMap, arrayList, arrayList2, arrayList3, arrayList4, k + 1, l | num4 << 3 * k);
            num3++;
         }

         int[] numArr2 = numArr;
         int[] numArr3 = numArr2;
         boolean flag = false;
         int num5 = 0;
         int num6 = numArr3.length;

         boolean flag2;
         while (true) {
            if (num5 >= num6) {
               flag2 = true;
               break;
            }

            int num7 = numArr3[num5];
            int num8 = num7;
            boolean flag3 = false;
            if (num8 != numArr2[0]) {
               flag2 = false;
               break;
            }

            num5++;
         }

         if (flag2) {
            return numArr2[0];
         }

         List list5 = CollectionsKt.plus(CollectionsKt.listOf(k), ArraysKt.toList(numArr2));
         Integer numObj = (Integer)hashMap.get(list5);
         if (numObj != null) {
            num6 = numObj.intValue();
            boolean flag4 = false;
            return num6;
         }

         int num9 = arrayList.size();
         arrayList.add(k);
         arrayList2.add(arrayList3.size());
         Iterator iter = ArraysKt.distinct(numArr2).iterator();

         while (iter.hasNext()) {
            num6 = ((Number)iter.next()).intValue();
            if (num6 != -2) {
               int num10 = 0;
               int num11 = 0;

               for (int num12 = numArr2.length; num11 < num12; num11++) {
                  if (numArr2[num11] == num6) {
                     num10 |= 1 << num11;
                  }
               }

               arrayList3.add(num10);
               arrayList4.add(num6);
            }
         }

         hashMap.put(list5, num9);
         return num9;
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
