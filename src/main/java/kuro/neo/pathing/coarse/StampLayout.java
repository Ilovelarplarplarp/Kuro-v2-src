package kuro.neo.pathing.coarse;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.actions.StampProgram;
import kuro.neo.pathing.core.MovementId;
import kuro.neo.pathing.core.VoxelPos;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class StampLayout {
   @NotNull
   public static final StampLayout.Companion REF = new StampLayout.Companion();
   @NotNull
   public final int[] countArray;
   @NotNull
   public int[] countArrayAlt;
   @NotNull
   public int[] countArrayNext;
   @NotNull
   public final int[] countArrayMain;
   @NotNull
   public final int[] countArraySub;
   @NotNull
   public StampLayout.Program[] refArray;
   public final int count;
   public final int countAlt;
   public final int countNext;
   public final int countMain;
   @NotNull
   public int[][] countArrayArray;
   @NotNull
   public StampLayout.Clause[] refArrayAlt;
   @NotNull
   public int[] countArrayExtra;
   @NotNull
   public final int[] countArrayCore;
   @NotNull
   public final int[] countArrayAux;
   @NotNull
   public final int[] countArray_8;
   @NotNull
   public final int[] countArray_9;
   @NotNull
   public final int[] countArray_10;
   @NotNull
   public int[] countArray_11;
   @NotNull
   public int[] countArray_12;
   public static final int COUNT = 1;
   public static final int COUNTAlt = 2;
   @NotNull
   public static final List<VoxelPos> LIST;

   public StampLayout(@NotNull SimpleMoveLibrary arg) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      HashMap map = new HashMap();
      HashMap map2 = new HashMap();
      ArrayList list3 = new ArrayList();
      ArrayList list4 = new ArrayList();
      ArrayList list5 = new ArrayList();
      HashMap map3 = new HashMap();
      HashMap map4 = new HashMap();
      ArrayList list6 = new ArrayList();
      this.countArray = compute(map, list4, map2, list5, list3, LIST);
      this.countMain = list3.size();
      int num = 0;
      int num2 = 0;
      int num3 = 0;
      int num4 = arg.getListNext().size();
      StampLayout.Program[] programArr = new StampLayout.Program[num4];
      StampLayout stampLayout = this;

      while (num3 < num4) {
         int num5 = num3;
         int num6 = num5;
         StampLayout.Program[] programArr2 = programArr;
         StampProgram stampProgram = arg.getListAlt().get(num5);
         StampLayout.Program program;
         if (stampProgram == null) {
            program = null;
         } else {
            StampProgram stampProgram2 = stampProgram;
            List list7 = stampProgram2.getListNext();
            Iterable items = stampProgram2.getListAlt();
            int num7 = 0;

            for (Object obj : items) {
               List list8 = (List)obj;
               int num8 = num7;
               boolean flag = false;
               int num9 = list8.size();
               num7 = num8 + num9;
            }

            int num10 = num7;
            Iterable items2 = stampProgram2.getList();
            byte byteVal = 0;
            Iterable items3 = items2;
            ArrayList list9 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items2, 10));
            int num11 = 0;

            for (Object obj2 : items3) {
               StampProgram.Clause clause = (StampProgram.Clause)obj2;
               ArrayList list10 = list9;
               boolean flag2 = false;
               StampLayout.Clause clause2 = compute(map3, map4, map, list4, map2, list5, list3, list6, clause);
               list10.add(clause2);
            }

            ArrayList list11 = list9;
            byteVal = 0;
            StampLayout.Clause[] clauseArr = (StampLayout.Clause[])list11.toArray(new StampLayout.Clause[0]);
            StampLayout.Clause[] clauseArr2 = clauseArr;
            byteVal = 0;
            StampLayout.Clause[] clauseArr3 = clauseArr;
            boolean flag3 = false;
            int num12 = byteVal;
            num11 = 0;

            for (int num13 = clauseArr2.length; num11 < num13; num11++) {
               StampLayout.Clause clause3 = clauseArr2[num11];
               StampLayout.Clause clause4 = clause3;
               int num14 = num12;
               boolean flag4 = false;
               num12 = num14 | clause4.getIntAlt();
            }

            int num15 = num12;
            int[] numArr = compute(map, list4, map2, list5, list3, stampProgram2.getSet());
            List list12 = list7;
            if (list7 == null) {
               list12 = CollectionsKt.emptyList();
            }

            Iterable items4 = list12;
            List list13 = list7;
            int[] numArr2 = numArr;
            num15 = num15;
            clauseArr3 = clauseArr3;
            boolean flag5 = false;
            items3 = items4;
            list9 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items4, 10));
            boolean flag6 = false;

            for (Object obj3 : items3) {
               StampProgram.Candidate candidate = (StampProgram.Candidate)obj3;
               ArrayList list14 = list9;
               boolean flag7 = false;
               Set set = CollectionsKt.toSet(candidate.getListAlt());
               int num16 = 0;
               int num17 = candidate.getList().size();
               int[] numArr3 = new int[num17];

               while (num16 < num17) {
                  int num18 = num16;
                  numArr3[num18] = computeInt(map, list4, map2, list5, list3, candidate.getList().get(num18)) << 1
                     | (set.contains(candidate.getList().get(num18)) ? 1 : 0);
                  num16++;
               }

               int[] numArr4 = numArr3;
               list14.add(numArr4);
            }

            int[][] numArr5 = (int[][])list9.toArray(new int[0][]);
            List list15 = list7;
            if (list7 == null) {
               list15 = CollectionsKt.emptyList();
            }

            Iterable items5 = list15;
            int[][] numArr6 = numArr5;
            list13 = list13;
            numArr2 = numArr2;
            num15 = num15;
            clauseArr3 = clauseArr3;
            flag5 = false;
            items3 = items5;
            list9 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items5, 10));
            flag6 = false;

            for (Object obj4 : items3) {
               StampProgram.Candidate candidate2 = (StampProgram.Candidate)obj4;
               ArrayList list16 = list9;
               boolean flag8 = false;
               int[] numArr7 = compute(map, list4, map2, list5, list3, candidate2.getListAlt());
               list16.add(numArr7);
            }

            int[][] numArr8 = (int[][])list9.toArray(new int[0][]);
            List list17 = list7;
            if (list7 == null) {
               list17 = CollectionsKt.emptyList();
            }

            Iterable items6 = list17;
            int[][] numArr9 = numArr8;
            int[][] numArr10 = numArr6;
            list13 = list13;
            numArr2 = numArr2;
            num15 = num15;
            clauseArr3 = clauseArr3;
            flag5 = false;
            items3 = items6;
            list9 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items6, 10));
            flag6 = false;

            for (Object obj5 : items3) {
               StampProgram.Candidate candidate3 = (StampProgram.Candidate)obj5;
               ArrayList list18 = list9;
               boolean flag9 = false;
               int[] numArr11 = compute(map, list4, map2, list5, list3, candidate3.getListNext());
               list18.add(numArr11);
            }

            List list19 = list9;
            StampLayout.Clause[] clauseArr4 = clauseArr3;
            int num19 = num15;
            numArr = numArr2;
            List list20 = list13;
            int[][] numArr12 = numArr10;
            int[][] numArr13 = numArr9;
            int[][] numArr14 = (int[][])list9.toArray(new int[0][]);
            StampProgram.Clause clause5 = stampProgram2.get();
            StampLayout.Clause clause6;
            if (clause5 != null) {
               StampProgram.Clause clause7 = clause5;
               StampProgram.Clause clause8 = clause7;
               int[][] numArr15 = numArr14;
               int[][] numArr16 = numArr9;
               int[][] numArr17 = numArr10;
               list13 = list13;
               numArr2 = numArr2;
               num15 = num15;
               clauseArr3 = clauseArr3;
               boolean flag10 = false;
               StampLayout.Clause clause9 = compute(map3, map4, map, list4, map2, list5, list3, list6, clause8);
               clauseArr4 = clauseArr3;
               num19 = num15;
               numArr = numArr2;
               list20 = list13;
               numArr12 = numArr17;
               numArr13 = numArr16;
               numArr14 = numArr15;
               clause6 = clause9;
            } else {
               clause6 = null;
            }

            List list21;
            label326: {
               if (list7 != null) {
                  StampProgram.Candidate candidate4 = (StampProgram.Candidate)CollectionsKt.firstOrNull(list7);
                  if (candidate4 != null) {
                     list21 = candidate4.getListAlt();
                     break label326;
                  }
               }

               list21 = null;
            }

            List list22 = list21;
            list21 = list22;
            if (list22 == null) {
               list21 = CollectionsKt.emptyList();
            }

            int[] numArr18 = compute(map, list4, map2, list5, list3, list21);
            Iterable items7 = stampProgram2.getListAlt();
            int[] numArr19 = stampProgram2.getAlt();
            int[] numArr20 = numArr18;
            StampLayout.Clause clause10 = clause6;
            int[][] numArr21 = numArr14;
            int[][] numArr22 = numArr13;
            int[][] numArr23 = numArr12;
            list13 = list20;
            numArr2 = numArr;
            num15 = num19;
            clauseArr3 = clauseArr4;
            flag5 = false;
            items3 = items7;
            list9 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items7, 10));
            flag6 = false;

            for (Object obj6 : items3) {
               List list23 = (List)obj6;
               ArrayList list24 = list9;
               boolean flag11 = false;
               Collection coll = list23;
               boolean flag12 = false;
               Collection coll2 = coll;
               ArrayList list25 = new ArrayList(CollectionsKt.collectionSizeOrDefault(coll, 10));
               boolean flag13 = false;

               for (Object obj7 : coll2) {
                  StampProgram.Candidate candidate5 = (StampProgram.Candidate)obj7;
                  ArrayList list26 = list25;
                  boolean flag14 = false;
                  list26.add(compute(map, list4, map2, list5, list3, candidate5.getListAlt()));
               }

               int[][] numArr24 = (int[][])list25.toArray(new int[0][]);
               list24.add(numArr24);
            }

            int[][][] numArr25 = (int[][][])list9.toArray(new int[0][][]);
            Iterable items8 = stampProgram2.getListAlt();
            int[][][] numArr26 = numArr25;
            numArr19 = numArr19;
            numArr20 = numArr20;
            clause10 = clause10;
            int[][] numArr27 = numArr21;
            int[][] numArr28 = numArr22;
            int[][] numArr29 = numArr23;
            list13 = list13;
            numArr2 = numArr2;
            num15 = num15;
            clauseArr3 = clauseArr3;
            flag5 = false;
            items3 = items8;
            list9 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items8, 10));
            flag6 = false;

            for (Object obj8 : items3) {
               List list27 = (List)obj8;
               ArrayList list28 = list9;
               boolean flag15 = false;
               Collection coll3 = list27;
               boolean flag16 = false;
               Collection coll4 = coll3;
               ArrayList list29 = new ArrayList(CollectionsKt.collectionSizeOrDefault(coll3, 10));
               boolean flag17 = false;

               for (Object obj9 : coll4) {
                  StampProgram.Candidate candidate6 = (StampProgram.Candidate)obj9;
                  ArrayList list30 = list29;
                  boolean flag18 = false;
                  list30.add(compute(map, list4, map2, list5, list3, candidate6.getList()));
               }

               int[][] numArr30 = (int[][])list29.toArray(new int[0][]);
               list28.add(numArr30);
            }

            int[][][] numArr31 = (int[][][])list9.toArray(new int[0][][]);
            Iterable items9 = stampProgram2.getListAlt();
            Integer numObj = 0;
            int[][][] numArr32 = numArr31;
            int[][][] numArr33 = numArr26;
            numArr19 = numArr19;
            numArr20 = numArr20;
            clause10 = clause10;
            int[][] numArr34 = numArr27;
            int[][] numArr35 = numArr28;
            int[][] numArr36 = numArr29;
            list13 = list13;
            numArr2 = numArr2;
            num15 = num15;
            clauseArr3 = clauseArr3;
            boolean flag19 = false;
            int num20 = CollectionsKt.collectionSizeOrDefault(items9, 9);
            List list31;
            if (num20 == 0) {
               list31 = CollectionsKt.listOf(numObj);
            } else {
               ArrayList list32 = new ArrayList(num20 + 1);
               ArrayList list33 = list32;
               boolean flag20 = false;
               list33.add(numObj);
               ArrayList list34 = list32;
               Integer numObj2 = numObj;

               for (Object obj10 : items9) {
                  List list35 = (List)obj10;
                  int num21 = numObj2.intValue();
                  boolean flag21 = false;
                  numObj2 = num21 + list35.size();
                  list34.add(numObj2);
               }

               list31 = list34;
            }

            List list36 = list31;
            int[] numArr37 = CollectionsKt.toIntArray(list36);
            list21 = CollectionsKt.flatten(stampProgram2.getListAlt());
            int num22 = 32 - Integer.numberOfLeadingZeros(num10);
            int num23 = num;
            int num24 = num22;
            List list37 = list21;
            int[] numArr38 = numArr37;
            int[][][] numArr39 = numArr32;
            int[][][] numArr40 = numArr33;
            int[] numArr41 = numArr19;
            int[] numArr42 = numArr20;
            StampLayout.Clause clause11 = clause10;
            int[][] numArr43 = numArr34;
            int[][] numArr44 = numArr35;
            int[][] numArr45 = numArr36;
            List list38 = list13;
            int[] numArr46 = numArr2;
            int num25 = num15;
            StampLayout.Clause[] clauseArr5 = clauseArr3;
            StampLayout.Program program2 = new StampLayout.Program(
               clauseArr5, num25, numArr46, list38, numArr45, numArr44, numArr43, clause11, numArr42, numArr41, numArr40, numArr39, numArr38, list37, num24, num23
            );
            StampLayout.Program program3 = program2;
            boolean flag22 = false;
            num += program3.getIntAlt();
            num2 = Math.max(num2, stampProgram2.getListAlt().size());
            program = program2;
         }

         programArr2[num6] = program;
         num3++;
      }

      stampLayout.refArray = programArr;
      this.count = num;
      this.countAlt = map3.size();
      StampLayout.Clause[] clauseArr6 = new StampLayout.Clause[this.countAlt];
      StampLayout.Program[] programArr3 = this.refArray;
      int num26 = 0;

      for (int num27 = programArr3.length; num26 < num27; num26++) {
         StampLayout.Program program4 = programArr3[num26];
         if (program4 != null) {
            StampLayout.Clause[] clauseArr7 = program4.get();
            if (clauseArr7 != null) {
               StampLayout.Clause[] clauseArr8 = clauseArr7;
               boolean flag23 = false;
               int num28 = 0;

               for (int num29 = clauseArr8.length; num28 < num29; num28++) {
                  StampLayout.Clause clause12 = clauseArr8[num28];
                  StampLayout.Clause clause13 = clause12;
                  boolean flag24 = false;
                  int num30 = clause13.getInt();
                  StampLayout.Clause clause14 = clauseArr6[clause13.getInt()];
                  if (clause14 == null) {
                     clause14 = clause13;
                  }

                  clauseArr6[num30] = clause14;
               }
               continue;
            }
         }

         Object obj11 = null;
      }

      num4 = 0;
      int num31 = this.countAlt;
      StampLayout.Clause[] clauseArr9 = new StampLayout.Clause[num31];
      stampLayout = this;

      while (num4 < num31) {
         int num32 = num4;
         StampLayout.Clause clause15 = clauseArr6[num32];
         StampLayout.Clause clause16 = clause15;
         if (clause15 == null) {
            clause16 = new StampLayout.Clause(new int[0], null, num32, null, 0);
         }

         clauseArr9[num32] = clause16;
         num4++;
      }

      stampLayout.refArrayAlt = clauseArr9;
      num4 = 0;
      int num33 = this.refArray.length;
      int[] numArr47 = new int[num33];
      stampLayout = this;

      while (num4 < num33) {
         int num34 = num4;
         StampLayout.Program program5 = this.refArray[num34];
         int num35;
         if (program5 != null) {
            int num36 = program5.getInt();
            num35 = num36;
         } else {
            num35 = 0;
         }

         numArr47[num34] = num35;
         num4++;
      }

      stampLayout.countArrayExtra = numArr47;
      this.countArrayCore = new int[this.refArray.length + 1];
      num4 = 0;

      for (int num37 = this.refArray.length; num4 < num37; num4++) {
         int num38;
         int num39;
         int num40;
         label258: {
            num38 = num4 + 1;
            num39 = this.countArrayCore[num4];
            StampLayout.Program program6 = this.refArray[num4];
            if (program6 != null) {
               StampLayout.Clause[] clauseArr10 = program6.get();
               if (clauseArr10 != null) {
                  int num41 = clauseArr10.length;
                  num40 = num41;
                  break label258;
               }
            }

            num40 = 0;
         }

         this.countArrayCore[num38] = num39 + num40;
      }

      this.countArrayAux = new int[this.countArrayCore[this.refArray.length]];
      num4 = 0;

      for (int num42 = this.refArray.length; num4 < num42; num4++) {
         StampLayout.Program program7 = this.refArray[num4];
         if (program7 != null) {
            StampLayout.Clause[] clauseArr11 = program7.get();
            if (clauseArr11 != null) {
               StampLayout.Clause[] clauseArr12 = clauseArr11;
               boolean flag25 = false;
               int num43 = 0;
               int num44 = 0;

               for (int num45 = clauseArr12.length; num44 < num45; num44++) {
                  StampLayout.Clause clause17 = clauseArr12[num44];
                  int num46 = num43++;
                  StampLayout.Clause clause18 = clause17;
                  int num47 = num46;
                  boolean flag26 = false;
                  this.countArrayAux[this.countArrayCore[num4] + num47] = clause18.getInt();
               }
               continue;
            }
         }

         Object obj12 = null;
      }

      this.countArray_8 = new int[this.countAlt + 1];
      num4 = 0;

      for (int num48 = this.countAlt; num4 < num48; num4++) {
         this.countArray_8[num4 + 1] = this.countArray_8[num4] + (this.refArrayAlt[num4].getAlt() != null ? this.refArrayAlt[num4].get().length : 0);
      }

      this.countArray_9 = new int[this.countArray_8[this.countAlt]];
      this.countArray_10 = new int[this.countArray_8[this.countAlt]];
      num4 = 0;

      for (int num49 = this.countAlt; num4 < num49; num4++) {
         int[] numArr48 = this.refArrayAlt[num4].getAlt();
         if (numArr48 != null) {
            int[] numArr49 = numArr48;
            java.lang.System.arraycopy(numArr49, 0, this.countArray_10, this.countArray_8[num4], numArr49.length);
            java.lang.System.arraycopy(this.refArrayAlt[num4].get(), 0, this.countArray_9, this.countArray_8[num4], this.refArrayAlt[num4].get().length);
         }
      }

      this.countNext = num2;
      num4 = 0;
      int num50 = list3.size();
      int[] numArr50 = new int[num50];
      stampLayout = this;

      while (num4 < num50) {
         int num51 = num4;
         numArr50[num51] = ((Number)((Pair)list3.get(num51)).getFirst()).intValue();
         num4++;
      }

      stampLayout.countArrayAlt = numArr50;
      num4 = 0;
      int num52 = list3.size();
      int[] numArr51 = new int[num52];
      stampLayout = this;

      while (num4 < num52) {
         int num53 = num4;
         numArr51[num53] = ((Number)((Pair)list3.get(num53)).getSecond()).intValue();
         num4++;
      }

      stampLayout.countArrayNext = numArr51;
      this.countArrayMain = CollectionsKt.toIntArray(list4);
      this.countArraySub = CollectionsKt.toIntArray(list5);
      int num54 = 0;
      int num55 = this.countArrayMain.length;
      ArrayList[] listArr = new ArrayList[num55];

      while (num54 < num55) {
         int num56 = num54;
         listArr[num56] = new ArrayList();
         num54++;
      }

      ArrayList[] listArr2 = listArr;
      Iterator iter = list6.iterator();
      int num57 = 0;

      while (iter.hasNext()) {
         int num58 = num57++;
         int[] numArr52 = (int[])iter.next();
         Iterator iter2 = ArraysKt.distinct(numArr52).iterator();

         while (iter2.hasNext()) {
            int num59 = ((Number)iter2.next()).intValue();
            listArr2[num59].add(num58);
         }
      }

      int num60 = 0;
      int num61 = this.countArrayMain.length;
      int[][] numArr53 = new int[num61][];
      stampLayout = this;

      while (num60 < num61) {
         int num62 = num60;
         numArr53[num62] = CollectionsKt.toIntArray(listArr2[num62]);
         num60++;
      }

      stampLayout.countArrayArray = numArr53;
      Iterable items10 = (Iterable)ArraysKt.getIndices(this.refArray);
      stampLayout = this;
      boolean flag27 = false;
      Iterable items11 = items10;
      list4 = new ArrayList();
      boolean flag28 = false;

      for (Object obj13 : items11) {
         int num63 = ((Number)obj13).intValue();
         boolean flag29 = false;
         if (this.refArray[num63] != null) {
            list4.add(obj13);
         }
      }

      List list39 = list4;
      stampLayout.countArray_11 = CollectionsKt.toIntArray(list39);
      Iterable items12 = (Iterable)ArraysKt.getIndices(this.refArray);
      stampLayout = this;
      boolean flag30 = false;
      items11 = items12;
      list4 = new ArrayList();
      boolean flag31 = false;

      for (Object obj14 : items11) {
         int num64 = ((Number)obj14).intValue();
         boolean flag32 = false;
         if (this.refArray[num64] == null && !MovementId.matches(arg.getListNext().get(num64).getText(), MovementId.REF.getTextMain())) {
            list4.add(obj14);
         }
      }

      list39 = list4;
      stampLayout.countArray_12 = CollectionsKt.toIntArray(list39);
   }

   @NotNull
   public final int[] get_13() {
      return this.countArray;
   }

   @NotNull
   public final int[] get() {
      return this.countArrayAlt;
   }

   @NotNull
   public final int[] getExt() {
      return this.countArrayNext;
   }

   @NotNull
   public final int[] getAux() {
      return this.countArrayMain;
   }

   @NotNull
   public final int[] getNext() {
      return this.countArraySub;
   }

   @NotNull
   public final StampLayout.Program[] get_12() {
      return this.refArray;
   }

   public final int getInt() {
      return this.count;
   }

   public final int getIntMain() {
      return this.countAlt;
   }

   public final int getIntNext() {
      return this.countNext;
   }

   public final int getIntAlt() {
      return this.countMain;
   }

   @NotNull
   public final int[][] getCore() {
      return this.countArrayArray;
   }

   @NotNull
   public final StampLayout.Clause[] get_10() {
      return this.refArrayAlt;
   }

   @NotNull
   public final int[] get_15() {
      return this.countArrayExtra;
   }

   @NotNull
   public final int[] getAlt() {
      return this.countArrayCore;
   }

   @NotNull
   public final int[] get_11() {
      return this.countArrayAux;
   }

   @NotNull
   public final int[] get_14() {
      return this.countArray_8;
   }

   @NotNull
   public final int[] getEx() {
      return this.countArray_9;
   }

   @NotNull
   public final int[] getExtra() {
      return this.countArray_10;
   }

   @NotNull
   public final int[] getSub() {
      return this.countArray_11;
   }

   @NotNull
   public final int[] getMain() {
      return this.countArray_12;
   }

   public static final int computeInt(
      HashMap<VoxelPos, Integer> hashMap,
      ArrayList<Integer> arrayList,
      HashMap<Pair<Integer, Integer>, Integer> hashMap2,
      ArrayList<Integer> arrayList2,
      ArrayList<Pair<Integer, Integer>> arrayList3,
      VoxelPos arg
   ) {
      Map map = hashMap;
      VoxelPos voxelPos = arg;
      boolean flag = false;
      Object obj = map.get(voxelPos);
      Object obj2;
      if (obj == null) {
         boolean flag2 = false;
         Collection coll = arrayList;
         Map map2 = hashMap2;
         Pair pair = TuplesKt.to(arg.getIntAlt(), arg.getInt());
         boolean flag3 = false;
         Object obj3 = map2.get(pair);
         if (obj3 == null) {
            boolean flag4 = false;
            arrayList3.add(TuplesKt.to(arg.getIntAlt(), arg.getInt()));
            Integer numObj = CollectionsKt.getLastIndex(arrayList3);
            map2.put(pair, numObj);
            obj2 = numObj;
         } else {
            obj2 = obj3;
         }

         Object obj4 = obj2;
         coll.add(obj4);
         arrayList2.add(arg.getIntExtra());
         Integer numObj2 = CollectionsKt.getLastIndex(arrayList);
         map.put(voxelPos, numObj2);
         obj2 = numObj2;
      } else {
         obj2 = obj;
      }

      return ((Number)obj2).intValue();
   }

   public static final int[] compute(
      HashMap<VoxelPos, Integer> hashMap,
      ArrayList<Integer> arrayList,
      HashMap<Pair<Integer, Integer>, Integer> hashMap2,
      ArrayList<Integer> arrayList2,
      ArrayList<Pair<Integer, Integer>> arrayList3,
      Collection<VoxelPos> collection
   ) {
      Iterable items = collection;
      boolean flag = false;
      Iterable items2 = items;
      ArrayList list3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
      boolean flag2 = false;

      for (Object obj : items2) {
         VoxelPos voxelPos = (VoxelPos)obj;
         ArrayList list4 = list3;
         boolean flag3 = false;
         list4.add(computeInt(hashMap, arrayList, hashMap2, arrayList2, arrayList3, voxelPos));
      }

      return CollectionsKt.toIntArray(list3);
   }

   public static final StampLayout.Clause compute(
      HashMap<List<Object>, Integer> hashMap,
      HashMap<Integer, ClauseDiagram> hashMap2,
      HashMap<VoxelPos, Integer> hashMap3,
      ArrayList<Integer> arrayList,
      HashMap<Pair<Integer, Integer>, Integer> hashMap4,
      ArrayList<Integer> arrayList2,
      ArrayList<Pair<Integer, Integer>> arrayList3,
      ArrayList<int[]> arrayList4,
      StampProgram.Clause arg
   ) {
      int[] numArr = compute(hashMap3, arrayList, hashMap4, arrayList2, arrayList3, arg.getList());
      Map map = hashMap;
      List[] listArr = new List[]{ArraysKt.toList(numArr), ArraysKt.toList(arg.get())};
      List list3 = CollectionsKt.listOf(listArr);
      boolean flag = false;
      Object obj = map.get(list3);
      Object obj2;
      if (obj == null) {
         boolean flag2 = false;
         arrayList4.add(numArr);
         Integer numObj = hashMap.size();
         map.put(list3, numObj);
         obj2 = numObj;
      } else {
         obj2 = obj;
      }

      int num = ((Number)obj2).intValue();
      ClauseDiagram clauseDiagram;
      if (arg.getAlt() != null) {
         clauseDiagram = null;
      } else {
         Map map2 = hashMap2;
         Integer numObj2 = num;
         obj = false;
         Object obj3 = map2.get(numObj2);
         if (obj3 == null) {
            boolean flag3 = false;
            ClauseDiagram clauseDiagram2 = ClauseDiagram.REF.compute(arg.get(), numArr.length);
            map2.put(numObj2, clauseDiagram2);
            clauseDiagram = clauseDiagram2;
         } else {
            clauseDiagram = (ClauseDiagram)obj3;
         }

         clauseDiagram = clauseDiagram;
      }

      ClauseDiagram clauseDiagram3 = clauseDiagram;
      return new StampLayout.Clause(numArr, arg.getAlt(), num, clauseDiagram3, REF.computeInt(arg.get(), numArr.length));
   }

   static {
      VoxelPos[] voxelPosArr = new VoxelPos[]{new VoxelPos(0, -2, 0), new VoxelPos(0, -1, 0), new VoxelPos(0, 0, 0), new VoxelPos(0, 1, 0)};
      LIST = CollectionsKt.listOf(voxelPosArr);
   }

   public static final class Clause {
      @NotNull
      public final int[] countArray;
      @Nullable
      public int[] countArrayAlt;
      public final int count;
      @Nullable
      public final ClauseDiagram ref;
      public final int countAlt;

      public Clause(@NotNull int[] is, @Nullable int[] js, int i, @Nullable ClauseDiagram arg, int j) {
         super();
         Intrinsics.checkNotNullParameter(is, "");
         this.countArray = is;
         this.countArrayAlt = js;
         this.count = i;
         this.ref = arg;
         this.countAlt = j;
      }

      @NotNull
      public final int[] get() {
         return this.countArray;
      }

      @Nullable
      public final int[] getAlt() {
         return this.countArrayAlt;
      }

      public final int getInt() {
         return this.count;
      }

      @Nullable
      public final ClauseDiagram getNext() {
         return this.ref;
      }

      public final int getIntAlt() {
         return this.countAlt;
      }
   }

   public static final class Companion {
      public Companion() {
      }

      public final int computeInt(boolean[] bls, int i) {
         byte byteVal = 3;
         boolean flag = false;
         int num = 0;

         for (int num2 = bls.length; num < num2; num++) {
            if (bls[num]) {
               flag = true;
               int num3 = 0;

               for (int num4 = 0; num4 < i; num4++) {
                  num3 |= 1 << StampProgram.Clause.REF.computeInt(num, num4);
               }

               if ((num3 & 1 << StampProgram.REF.getInt()) == 0) {
                  byteVal &= -2;
               }

               if ((num3 & 1 << StampProgram.REF.getIntAlt()) == 0) {
                  byteVal &= -3;
               }

               if (byteVal == 0) {
                  break;
               }
            }
         }

         return flag ? byteVal : 0;
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }

   public static final class Program {
      @NotNull
      public StampLayout.Clause[] refArray;
      public final int count;
      @NotNull
      public final int[] countArray;
      @Nullable
      public final List<StampProgram.Candidate> list;
      @NotNull
      public int[][] countArrayArray;
      @NotNull
      public final int[][] countArrayArrayAlt;
      @NotNull
      public final int[][] countArrayArrayNext;
      @Nullable
      public final StampLayout.Clause ref;
      @NotNull
      public int[] countArrayAlt;
      @NotNull
      public int[] countArrayNext;
      @NotNull
      public final int[][][] countArrayArrayArray;
      @NotNull
      public final int[][][] countArrayArrayArrayAlt;
      @NotNull
      public final int[] countArrayMain;
      @NotNull
      public final List<StampProgram.Candidate> listAlt;
      public final int countAlt;
      public final int countNext;

      public Program(
         @NotNull StampLayout.Clause[] args,
         int i,
         @NotNull int[] is,
         @Nullable List<StampProgram.Candidate> list,
         @NotNull int[][] js,
         @NotNull int[][] ks,
         @NotNull int[][] ls,
         @Nullable StampLayout.Clause arg,
         @NotNull int[] ms,
         @NotNull int[] ns,
         @NotNull int[][][] os,
         @NotNull int[][][] ps,
         @NotNull int[] qs,
         @NotNull List<StampProgram.Candidate> list2,
         int j,
         int k
      ) {
         super();
         Intrinsics.checkNotNullParameter(args, "");
         Intrinsics.checkNotNullParameter(is, "");
         Intrinsics.checkNotNullParameter(js, "");
         Intrinsics.checkNotNullParameter(ks, "");
         Intrinsics.checkNotNullParameter(ls, "");
         Intrinsics.checkNotNullParameter(ms, "");
         Intrinsics.checkNotNullParameter(ns, "");
         Intrinsics.checkNotNullParameter(os, "");
         Intrinsics.checkNotNullParameter(ps, "");
         Intrinsics.checkNotNullParameter(qs, "");
         Intrinsics.checkNotNullParameter(list2, "");
         this.refArray = args;
         this.count = i;
         this.countArray = is;
         this.list = list;
         this.countArrayArray = js;
         this.countArrayArrayAlt = ks;
         this.countArrayArrayNext = ls;
         this.ref = arg;
         this.countArrayAlt = ms;
         this.countArrayNext = ns;
         this.countArrayArrayArray = os;
         this.countArrayArrayArrayAlt = ps;
         this.countArrayMain = qs;
         this.listAlt = list2;
         this.countAlt = j;
         this.countNext = k;
      }

      @NotNull
      public final StampLayout.Clause[] get() {
         return this.refArray;
      }

      public final int getInt() {
         return this.count;
      }

      @NotNull
      public final int[] getCore() {
         return this.countArray;
      }

      @Nullable
      public final List<StampProgram.Candidate> getListAlt() {
         return this.list;
      }

      @NotNull
      public final int[][] getAlt() {
         return this.countArrayArray;
      }

      @NotNull
      public final int[][] get_10() {
         return this.countArrayArrayAlt;
      }

      @NotNull
      public final int[][] getSub() {
         return this.countArrayArrayNext;
      }

      @Nullable
      public final StampLayout.Clause getExtra() {
         return this.ref;
      }

      @NotNull
      public final int[] getNext() {
         return this.countArrayAlt;
      }

      @NotNull
      public final int[] getEx() {
         return this.countArrayNext;
      }

      @NotNull
      public final int[][][] getAux() {
         return this.countArrayArrayArray;
      }

      @NotNull
      public final int[][][] getExt() {
         return this.countArrayArrayArrayAlt;
      }

      @NotNull
      public final int[] getMain() {
         return this.countArrayMain;
      }

      @NotNull
      public final List<StampProgram.Candidate> getList() {
         return this.listAlt;
      }

      public final int getIntMain() {
         return this.countAlt;
      }

      public final int getIntNext() {
         return this.countNext;
      }

      public final int getIntAlt() {
         return 2 + (this.list != null ? this.list.size() : 0) + this.countAlt;
      }
   }
}
