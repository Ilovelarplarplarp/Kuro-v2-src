package kuro.neo.pathing.coarse;

import it.unimi.dsi.fastutil.longs.Long2DoubleOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.actions.CoarseEdge;
import kuro.neo.pathing.core.Stance;
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Detours {
   @NotNull
   public static final Detours.Companion REF = new Detours.Companion();
   @NotNull
   public final Long2DoubleOpenHashMap long2DoubleOpenHashMap;
   public static final int COUNT = 5;
   public static final int COUNTAlt = 2;
   public static final int COUNTNext = 1;
   public static final int COUNTMain = 64;
   public static final double VALUE = 0.19999999F;
   public static final double VALUEAlt = 0.8F;

   public Detours(Long2DoubleOpenHashMap long2DoubleOpenHashMap) {
      this.long2DoubleOpenHashMap = long2DoubleOpenHashMap;
   }

   public final double computeDouble(@NotNull Stance arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return this.long2DoubleOpenHashMap.get(BlockPos.asLong(arg.getIntExtra(), arg.getIntSub(), arg.getInt()));
   }

   public Detours(Long2DoubleOpenHashMap long2DoubleOpenHashMap, DefaultConstructorMarker defaultConstructorMarker) {
      this(long2DoubleOpenHashMap);
   }

   public static final class Companion {
      public Companion() {
      }

      public final int computeInt(double d) {
         return (int)Math.floor(d);
      }

      @Nullable
      public final Detours compute(
         @NotNull long[] ls, @NotNull Function1<? super Stance, Double> function1, @NotNull Function1<? super Stance, ? extends List<CoarseEdge>> function12
      ) {
         Intrinsics.checkNotNullParameter(ls, "");
         Intrinsics.checkNotNullParameter(function1, "");
         Intrinsics.checkNotNullParameter(function12, "");
         if (ls.length == 0) {
            return null;
         }

         LongOpenHashSet longOpenHashSet2 = new LongOpenHashSet(ls);
         Long2IntOpenHashMap long2IntOpenHashMap = new Long2IntOpenHashMap();
         Long2IntOpenHashMap long2IntOpenHashMap2 = long2IntOpenHashMap;
         boolean flag = false;
         long2IntOpenHashMap2.defaultReturnValue(-1);
         Long2IntOpenHashMap long2IntOpenHashMap3 = long2IntOpenHashMap;
         ArrayList list = new ArrayList();
         int num = 0;

         for (int num2 = ls.length; num < num2; num++) {
            long longVal = ls[num];
            int num3 = BlockPos.unpackLongX(longVal);
            int num4 = BlockPos.unpackLongY(longVal);
            int num5 = BlockPos.unpackLongZ(longVal);

            for (int num6 = -2; num6 < 2; num6++) {
               for (int num7 = -5; num7 < 6; num7++) {
                  for (int num8 = -5; num8 < 6; num8++) {
                     long longVal2 = BlockPos.asLong(num3 + num8, num4 + num6, num5 + num7);
                     if (!long2IntOpenHashMap3.containsKey(longVal2)) {
                        Stance stance = new Stance(num3 + num8, num4 + num6, num5 + num7);
                        if (Math.abs(((Number)function1.invoke(stance)).doubleValue()) <= Double.MAX_VALUE) {
                           long2IntOpenHashMap3.put(longVal2, list.size());
                           list.add(stance);
                        }
                     }
                  }
               }
            }
         }

         if (list.isEmpty()) {
            return null;
         }

         int num9 = list.size();
         int num10 = 0;
         List[] listArr = new List[num9];

         while (num10 < num9) {
            int num11 = num10;
            Object obj = list.get(num11);
            Intrinsics.checkNotNullExpressionValue(obj, "");
            listArr[num11] = (List)function12.invoke((Stance)obj);
            num10++;
         }

         List[] listArr2 = listArr;
         int num12 = 0;
         boolean[] flagArr = new boolean[num9];

         while (num12 < num9) {
            int num13 = num12;
            Object obj2 = list.get(num13);
            Intrinsics.checkNotNullExpressionValue(obj2, "");
            flagArr[num13] = matches(longOpenHashSet2, (Stance)obj2);
            num12++;
         }

         boolean[] flagArr2 = flagArr;
         int num14 = 0;
         double[] dValArr = new double[num9];

         while (num14 < num9) {
            int num15 = num14;
            Object obj3 = list.get(num15);
            Intrinsics.checkNotNullExpressionValue(obj3, "");
            dValArr[num15] = ((Number)function1.invoke((Stance)obj3)).doubleValue() == 0.0 ? 0.0 : Double.POSITIVE_INFINITY;
            num14++;
         }

         double[] dValArr2 = dValArr;
         int num16 = 0;
         double[] dValArr3 = new double[num9];

         while (num16 < num9) {
            int num17 = num16;
            Object obj4 = list.get(num17);
            Intrinsics.checkNotNullExpressionValue(obj4, "");
            dValArr3[num17] = ((Number)function1.invoke((Stance)obj4)).doubleValue() == 0.0 && !flagArr2[num17] ? 0.0 : Double.POSITIVE_INFINITY;
            num16++;
         }

         double[] dValArr4 = dValArr3;
         int num18 = 0;

         boolean flag2 = false;
         do {
            flag2 = false;
            flag2 = false;

            for (int num19 = 0; num19 < num9; num19++) {
               if (dValArr2[num19] != 0.0) {
                  double dVal = dValArr2[num19];
                  double dVal2 = dValArr4[num19];

                  for (CoarseEdge coarseEdge : (Iterable<CoarseEdge>)listArr2[num19]) {
                     Stance stance2 = coarseEdge.getCore();
                     int num20 = long2IntOpenHashMap3.get(BlockPos.asLong(stance2.getIntExtra(), stance2.getIntSub(), stance2.getInt()));
                     double dVal3 = num20 < 0 ? ((Number)function1.invoke(stance2)).doubleValue() : 0.0;
                     dVal = Math.min(dVal, coarseEdge.getDoubleAlt() + (num20 < 0 ? dVal3 : dValArr2[num20]));
                     if (!flagArr2[num19] && !matches(longOpenHashSet2, stance2)) {
                        Object obj5 = list.get(num19);
                        Intrinsics.checkNotNullExpressionValue(obj5, "");
                        if (!matches(longOpenHashSet2, (Stance)obj5, stance2)) {
                           dVal2 = Math.min(dVal2, coarseEdge.getDoubleAlt() + (num20 < 0 ? dVal3 : dValArr4[num20]));
                        }
                     }
                  }

                  if (dVal < dValArr2[num19]) {
                     dValArr2[num19] = dVal;
                     flag2 = true;
                  }

                  if (dVal2 < dValArr4[num19]) {
                     dValArr4[num19] = dVal2;
                     flag2 = true;
                  }
               }
            }
         } while (flag2 && ++num18 < 64);

         Long2DoubleOpenHashMap long2DoubleOpenHashMap2 = new Long2DoubleOpenHashMap();
         Long2DoubleOpenHashMap long2DoubleOpenHashMap3 = long2DoubleOpenHashMap2;
         boolean flag3 = false;
         long2DoubleOpenHashMap3.defaultReturnValue(0.0);
         Long2DoubleOpenHashMap long2DoubleOpenHashMap4 = long2DoubleOpenHashMap2;

         for (int num21 = 0; num21 < num9; num21++) {
            Object obj6 = list.get(num21);
            Intrinsics.checkNotNullExpressionValue(obj6, "");
            Stance stance3 = (Stance)obj6;
            double dVal4 = flagArr2[num21] ? Double.POSITIVE_INFINITY : (!(Math.abs(dValArr2[num21]) <= Double.MAX_VALUE) ? 0.0 : dValArr4[num21] - dValArr2[num21]);
            if (dVal4 > 0.0) {
               long2DoubleOpenHashMap4.put(BlockPos.asLong(stance3.getIntExtra(), stance3.getIntSub(), stance3.getInt()), dVal4);
            }
         }

         return new Detours(long2DoubleOpenHashMap4, null);
      }

      public static final boolean matches(LongOpenHashSet longOpenHashSet, Stance arg) {
         return longOpenHashSet.contains(BlockPos.asLong(arg.getIntExtra(), arg.getIntSub(), arg.getInt()))
            || longOpenHashSet.contains(BlockPos.asLong(arg.getIntExtra(), arg.getIntSub() + 1, arg.getInt()));
      }

      public static final boolean matches(LongOpenHashSet longOpenHashSet, Stance arg, Stance arg2) {
         int num22 = Detours.REF.computeInt(Math.min(arg.getIntExtra(), arg2.getIntExtra()) + 0.19999999F);
         int longOpenHashSet2 = Detours.REF.computeInt(Math.max(arg.getIntExtra(), arg2.getIntExtra()) + 0.8F);
         if (num22 <= longOpenHashSet2) {
            while (true) {
               int long2IntOpenHashMap3 = Detours.REF.computeInt(Math.min(arg.getInt(), arg2.getInt()) + 0.19999999F);
               int long2IntOpenHashMap = Detours.REF.computeInt(Math.max(arg.getInt(), arg2.getInt()) + 0.8F);
               if (long2IntOpenHashMap3 <= long2IntOpenHashMap) {
                  while (true) {
                     int long2IntOpenHashMap2 = Math.min(arg.getIntSub(), arg2.getIntSub());
                     int flag = Math.max(arg.getIntSub(), arg2.getIntSub()) + 1;
                     if (long2IntOpenHashMap2 <= flag) {
                        while (true) {
                           if (longOpenHashSet.contains(BlockPos.asLong(num22, long2IntOpenHashMap2, long2IntOpenHashMap3))) {
                              return true;
                           }

                           if (long2IntOpenHashMap2 == flag) {
                              break;
                           }

                           long2IntOpenHashMap2++;
                        }
                     }

                     if (long2IntOpenHashMap3 == long2IntOpenHashMap) {
                        break;
                     }

                     long2IntOpenHashMap3++;
                  }
               }

               if (num22 == longOpenHashSet2) {
                  break;
               }

               num22++;
            }
         }

         return false;
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
