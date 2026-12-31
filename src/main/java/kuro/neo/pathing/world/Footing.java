package kuro.neo.pathing.world;

import it.unimi.dsi.fastutil.booleans.BooleanArrayList;
import it.unimi.dsi.fastutil.doubles.DoubleArrayList;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectLinkedOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongBidirectionalIterator;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongSet;
import it.unimi.dsi.fastutil.longs.LongSortedSet;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import kuro.neo.pathing.core.CellBox;
import kuro.neo.pathing.core.HorizontalPoint2;
import kuro.neo.pathing.core.Stance;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction.Axis;
import net.minecraft.util.shape.VoxelShape;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Footing {
   @NotNull
   public static final Footing sz = new Footing();
   public static final double sA = 0.6F;
   public static final double sB = 1.25;
   public static final double sC = 1.5;
   public static final double sD = 0.0625;
   public static final double sE = 0.3F;
   public static final double sF = 1.8F;
   public static final double sG = 0.02;
   public static final double sH = 0.5;
   public static final double sI = 1.0E-6;
   public static final int sJ = 5;
   public static final int sK = 32768;
   public static final int sL = 32;
   @NotNull
   public static final long[] sM;
   public static final ThreadLocal<Footing.Cache> sN;

   public final boolean matches(@NotNull CoarseVoxelView arg, int i, int j, int k) {
      Intrinsics.checkNotNullParameter(arg, "");
      return arg.computeNext(i, j, k).checkMain()
         || arg.computeNext(i, j + 1, k).checkMain()
         || arg.computeNext(i, j - 1, k).checkMain()
         || arg.computeNext(i, j - 2, k).checkMain();
   }

   public final boolean matchesNext(@NotNull CoarseVoxelView arg, @NotNull Stance arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      return this.matches(arg, arg2.getIntExtra(), arg2.getIntSub(), arg2.getInt())
         ? this.matches(arg, arg2)
         : arg.computeDoubleAlt(arg2.getIntExtra(), arg2.getIntSub() - 1, arg2.getInt()) != null
            && !arg.computeNext(arg2.getIntExtra(), arg2.getIntSub() - 1, arg2.getInt()).checkCore()
            && arg.computeNext(arg2.getIntExtra(), arg2.getIntSub(), arg2.getInt()).checkEx()
            && arg.computeNext(arg2.getIntExtra(), arg2.getIntSub() + 1, arg2.getInt()).checkEx();
   }

   public final boolean matches(@NotNull CoarseVoxelView arg, @NotNull Stance arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      if (arg.getObject() != null) {
         Footing.Holds holds = (Footing.Holds)this.compute(arg)
            .getLong2ObjectLinkedOpenHashMap()
            .get(BlockPos.asLong(arg2.getIntExtra(), arg2.getIntSub(), arg2.getInt()));
         if (holds != null) {
            Footing.Holds holds2 = holds;
            boolean flag = false;
            return !holds2.check();
         }
      }

      return this.matchesAlt(arg, arg2) && (this.computeAlt(arg, arg2) != null || Footing.Patch.tm.compute(arg, arg2).matches(arg2));
   }

   public final Footing.Cache compute(CoarseVoxelView arg) {
      Object obj = arg.getObject();
      Object obj2 = arg.getObjectAlt();
      TerrainJournal terrainJournal = arg.get();
      Footing.Cache cache = sN.get();
      if (cache.getWeakReferenceAlt().get() != obj2 || cache.getWeakReference().get() != obj) {
         cache.apply(obj2, obj, terrainJournal);
      } else if (terrainJournal != null) {
         cache.apply(terrainJournal);
      }

      Intrinsics.checkNotNull(cache);
      return cache;
   }

   @NotNull
   public final Footing.Holds compute(@NotNull CoarseVoxelView arg, @NotNull Stance arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      if (arg.getObject() == null) {
         Footing.Holds holds;
         if (this.matchesAlt(arg, arg2)) {
            holds = this.computeAlt(arg, arg2);
            if (holds == null) {
               holds = Footing.Patch.tm.compute(arg, arg2).compute(arg2);
            }
         } else {
            holds = Footing.Holds.td.get();
         }

         return holds;
      } else {
         Footing.Cache cache = this.compute(arg);
         long longVal = BlockPos.asLong(arg2.getIntExtra(), arg2.getIntSub(), arg2.getInt());
         Footing.Holds holds2 = (Footing.Holds)cache.getLong2ObjectLinkedOpenHashMap().getAndMoveToLast(longVal);
         if (holds2 != null) {
            Footing.Holds holds3 = holds2;
            boolean flag = false;
            return holds3;
         }

         Footing.Holds holds4;
         if (this.matchesAlt(arg, arg2)) {
            holds4 = this.computeAlt(arg, arg2);
            if (holds4 == null) {
               holds4 = Footing.Patch.tm.compute(arg, arg2).compute(arg2);
            }
         } else {
            holds4 = Footing.Holds.td.get();
         }

         holds2 = holds4;
         if (this.matchesMain(arg, arg2)) {
            cache.getLong2ObjectLinkedOpenHashMap().putAndMoveToLast(longVal, holds2);
            if (cache.getLong2ObjectLinkedOpenHashMap().size() > 32768) {
               cache.getLong2ObjectLinkedOpenHashMap().removeFirst();
            }
         }

         return holds2;
      }
   }

   public final Footing.Holds computeAlt(CoarseVoxelView arg, Stance arg2) {
      double dVal = Double.NaN;
      int num = arg2.getInt() - 1;
      int num2 = arg2.getInt() + 1;
      if (num <= num2) {
         while (true) {
            int num3 = arg2.getIntExtra() - 1;
            int num4 = arg2.getIntExtra() + 1;
            if (num3 <= num4) {
               while (true) {
                  double[] dValArr = arg.computeAux(num3, arg2.getIntSub() - 1, num);
                  if (dValArr == null) {
                     return null;
                  }

                  double[] dValArr2 = dValArr;
                  if (dValArr2.length != 6 || dValArr2[0] != 0.0 || dValArr2[2] != 0.0 || dValArr2[3] != 1.0 || dValArr2[5] != 1.0) {
                     return null;
                  }

                  if (Double.isNaN(dVal)) {
                     dVal = dValArr2[4];
                  } else if (dValArr2[4] != dVal) {
                     return null;
                  }

                  Medium medium = arg.computeNext(num3, arg2.getIntSub() - 1, num).get();
                  int num5 = 0;
                  if (medium == Medium.tB || medium == Medium.tD) {
                     return null;
                  }

                  dValArr = arg.computeAux(num3, arg2.getIntSub(), num);
                  if (dValArr != null ? dValArr.length != 0 : true) {
                     return null;
                  }

                  dValArr = arg.computeAux(num3, arg2.getIntSub() + 1, num);
                  if (dValArr != null ? dValArr.length != 0 : true) {
                     return null;
                  }

                  double[] dValArr3 = arg.computeAux(num3, arg2.getIntSub() - 2, num);
                  if (dValArr3 != null) {
                     IntProgression intProgression = RangesKt.step((IntProgression)RangesKt.until(4, dValArr3.length), 6);
                     num5 = intProgression.getFirst();
                     int num6 = intProgression.getLast();
                     int num7 = intProgression.getStep();
                     if (num7 > 0 && num5 <= num6 || num7 < 0 && num6 <= num5) {
                        while (true) {
                           if (dValArr3[num5] > 1.0) {
                              return null;
                           }

                           if (num5 == num6) {
                              break;
                           }

                           num5 += num7;
                        }
                     }
                  }

                  if (num3 == num4) {
                     break;
                  }

                  num3++;
               }
            }

            if (num == num2) {
               break;
            }

            num++;
         }
      }

      if (dVal > 1.0E-6 && dVal <= 1.0) {
         int num8 = arg2.getIntExtra() * 16 - 5;
         int num9 = arg2.getInt() * 16 - 5;
         double[] dValArr4 = new double[]{arg2.getIntSub() - 1 + dVal};
         return new Footing.Holds(num8, num9, dValArr4, sM);
      } else {
         return null;
      }
   }

   public final boolean matchesAlt(CoarseVoxelView arg, Stance arg2) {
      if (arg.computeMain(arg2.getIntExtra(), arg2.getIntSub(), arg2.getInt()) == CollisionClass.sd) {
         return false;
      }

      CollisionClass collisionClass = arg.computeMain(arg2.getIntExtra(), arg2.getIntSub() - 1, arg2.getInt());
      if (collisionClass != CollisionClass.sc) {
         return true;
      }

      if (arg.computeMain(arg2.getIntExtra(), arg2.getIntSub() - 2, arg2.getInt()) != CollisionClass.se) {
         return false;
      }

      VoxelShape voxelShape = arg.computeVoxelShape(arg2.getIntExtra(), arg2.getIntSub() - 2, arg2.getInt());
      boolean flag;
      if (voxelShape != null) {
         double dVal = voxelShape.getMax(Axis.Y);
         boolean flag2 = false;
         flag = dVal > 1.0;
      } else {
         flag = true;
      }

      return flag;
   }

   public final void apply(@NotNull Stance arg, @NotNull Function3<? super Integer, ? super Integer, ? super Integer, Unit> function3) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(function3, "");
      boolean flag = false;
      int num = arg.getIntExtra() - 1;
      int num2 = arg.getIntExtra() + 1;
      if (num <= num2) {
         while (true) {
            int num3 = arg.getIntSub() - 2;
            int num4 = arg.getIntSub() + 2;
            if (num3 <= num4) {
               while (true) {
                  int num5 = arg.getInt() - 1;
                  int num6 = arg.getInt() + 1;
                  if (num5 <= num6) {
                     while (true) {
                        function3.invoke(num, num3, num5);
                        if (num5 == num6) {
                           break;
                        }

                        num5++;
                     }
                  }

                  if (num3 == num4) {
                     break;
                  }

                  num3++;
               }
            }

            if (num == num2) {
               break;
            }

            num++;
         }
      }
   }

   public final long computeLong(int i, int j) {
      return (long)i << 32 | j & 4294967295L;
   }

   public final boolean matchesMain(CoarseVoxelView arg, Stance arg2) {
      int[] numArr = new int[]{arg2.getIntExtra() - 1, arg2.getIntExtra() + 1};
      int[] numArr2 = numArr;
      int num = 0;

      for (int num2 = numArr2.length; num < num2; num++) {
         int num3 = numArr2[num];
         int[] numArr3 = new int[]{arg2.getIntSub() - 2, arg2.getIntSub() + 2};
         int[] numArr4 = numArr3;
         int num4 = 0;

         for (int num5 = numArr4.length; num4 < num5; num4++) {
            int num6 = numArr4[num4];
            int[] numArr5 = new int[]{arg2.getInt() - 1, arg2.getInt() + 1};
            int[] numArr6 = numArr5;
            int num7 = 0;

            for (int num8 = numArr6.length; num7 < num8; num7++) {
               int num9 = numArr6[num7];
               if (!arg.matchesAlt(num3, num6, num9)) {
                  return false;
               }
            }
         }
      }

      return true;
   }

   public final boolean matchesAlt(@NotNull CoarseVoxelView arg, @NotNull Stance arg2, @NotNull Stance arg3, double d) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      int num = arg3.getIntExtra() - arg2.getIntExtra();
      int num2 = arg3.getIntSub() - arg2.getIntSub();
      int num3 = arg3.getInt() - arg2.getInt();
      if (arg.getObject() != null && Math.abs(num) <= 1 && Math.abs(num2) <= 1 && Math.abs(num3) <= 1) {
         Footing.Cache cache = this.compute(arg);
         boolean flag = false;
         Long2LongOpenHashMap long2LongOpenHashMap2 = d == 0.6F ? cache.getLong2LongOpenHashMap() : (d == 1.25 ? cache.getLong2LongOpenHashMapAlt() : null);
         if (long2LongOpenHashMap2 == null) {
            return this.matches(arg, arg2, arg3, d);
         }

         Long2LongOpenHashMap long2LongOpenHashMap3 = long2LongOpenHashMap2;
         int num4 = (num + 1) * 9 + (num2 + 1) * 3 + num3 + 1;
         long longVal = BlockPos.asLong(arg2.getIntExtra(), arg2.getIntSub(), arg2.getInt());
         long longVal2 = long2LongOpenHashMap3.get(longVal);
         if ((longVal2 & 1L << num4) != 0L) {
            return (longVal2 & 1L << num4 + 32) != 0L;
         }

         boolean flag2 = this.matches(arg, arg2, arg3, d);
         if (this.matchesMain(arg, arg2) && this.matchesMain(arg, arg3)) {
            if (long2LongOpenHashMap3.size() > 32768) {
               long2LongOpenHashMap3.clear();
            }

            long2LongOpenHashMap3.put(longVal, long2LongOpenHashMap3.get(longVal) | 1L << num4 | (flag2 ? 1L << num4 + 32 : 0L));
         }

         return flag2;
      } else {
         return this.matches(arg, arg2, arg3, d);
      }
   }

   public final boolean matches(CoarseVoxelView arg, Stance arg2, Stance arg3, double d) {
      long[] longValArr = this.compute(arg, arg2).getAlt();
      if (longValArr.length == 0) {
         return false;
      }

      long[] longValArr2 = this.compute(arg, arg3).getAlt();
      if (longValArr2.length == 0) {
         return false;
      }

      Footing.Patch patch = Footing.Patch.tm.compute(arg, arg2, arg3);
      return patch.computeIntArrayList(patch.computeIntArrayList(longValArr), d, patch.compute(longValArr2)) != null;
   }

   public final boolean matches(@NotNull CoarseVoxelView arg, @NotNull Stance arg2, @NotNull Stance arg3) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      long[] longValArr = this.compute(arg, arg2).getAlt();
      long[] longValArr2 = this.compute(arg, arg3).getAlt();
      if (longValArr.length != 0 && longValArr2.length != 0) {
         Footing.Patch patch = Footing.Patch.tm.compute(arg, arg2, arg3);
         IntArrayList intArrayList2 = patch.computeIntArrayList(longValArr);
         IntArrayList intArrayList3 = patch.computeIntArrayList(longValArr2);
         int num = 0;

         for (int num2 = intArrayList3.size(); num < num2; num++) {
            int num3 = 0;

            for (int num4 = intArrayList2.size(); num3 < num4; num3++) {
               if (patch.matches(intArrayList2.getInt(num3), intArrayList3.getInt(num))) {
                  return true;
               }
            }
         }

         return false;
      } else {
         return false;
      }
   }

   @Nullable
   public final List<HorizontalPoint2> computeList(@NotNull CoarseVoxelView arg, @NotNull HorizontalPoint2 arg2, @NotNull Stance arg3, double d) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      long[] longValArr = this.compute(arg, arg3).getAlt();
      if (longValArr.length == 0) {
         return null;
      }

      Stance stance = new Stance((int)Math.floor(arg2.getDoubleExtra()), (int)Math.floor(arg2.getDoubleSub() - 1.0E-6) + 1, (int)Math.floor(arg2.getDouble()));
      Footing.Patch patch = Footing.Patch.tm.compute(arg, stance, arg3);
      Integer numObj = patch.computeInteger(arg2);
      if (numObj == null) {
         return null;
      }

      int num = numObj;
      int[] numArr = new int[]{num};
      IntArrayList intArrayList2 = IntArrayList.of(numArr);
      Intrinsics.checkNotNullExpressionValue(intArrayList2, "");
      IntArrayList intArrayList3 = patch.computeIntArrayList(intArrayList2, d, patch.compute(longValArr));
      if (intArrayList3 == null) {
         return null;
      }

      IntArrayList intArrayList4 = intArrayList3;
      Iterable items = patch.computeList(intArrayList4);
      boolean flag = false;
      Iterable items2 = items;
      ArrayList list = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
      boolean flag2 = false;

      for (Object obj : items2) {
         int num2 = ((Number)obj).intValue();
         ArrayList list2 = list;
         boolean flag3 = false;
         list2.add(patch.compute(num2));
      }

      return list;
   }

   @Nullable
   public final HorizontalPoint2 compute(@NotNull CoarseVoxelView arg, @NotNull Stance arg2, @Nullable HorizontalPoint2 arg3) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      return this.compute(arg, arg2)
         .compute(arg3 != null ? arg3.getDoubleExtra() : arg2.getIntExtra() + 0.5, arg3 != null ? arg3.getDouble() : arg2.getInt() + 0.5);
   }

   public static HorizontalPoint2 compute(Footing arg, CoarseVoxelView arg2, Stance arg3, HorizontalPoint2 arg4, int i, Object object) {
      if ((i & 4) != 0) {
         arg4 = null;
      }

      return arg.compute(arg2, arg3, arg4);
   }

   public static final Footing.Cache get() {
      return new Footing.Cache();
   }

   static {
      long[] longValArr = new long[12];
      long[] longValArr2 = longValArr;
      boolean flag = false;

      for (int num = 0; num < 27; num++) {
         for (int num2 = 0; num2 < 27; num2++) {
            double dVal = (num2 - 5) * 0.0625;
            double dVal2 = (num - 5) * 0.0625;
            if (!(Math.min(1.0, dVal + 0.3F) - Math.max(0.0, dVal - 0.3F) < 0.02) && !(Math.min(1.0, dVal2 + 0.3F) - Math.max(0.0, dVal2 - 0.3F) < 0.02)) {
               int num3 = num * 27 + num2;
               longValArr2[num3 >>> 6] = longValArr2[num3 >>> 6] | 1L << num3;
            }
         }
      }

      sM = longValArr;
      sN = ThreadLocal.withInitial(Footing::get);
   }

   public static final class Boxes {
      public final int sO;
      public final int sP;
      public final int sQ;
      public final int sR;
      @NotNull
      public final double[] sS;
      @NotNull
      public final boolean[] sT;
      @NotNull
      public final int[] sU;

      public Boxes(@NotNull CoarseVoxelView arg, int i, int j, int k, int l, int m, int n) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         this.sO = i;
         this.sP = m;
         this.sQ = j - this.sO + 1;
         this.sR = n - this.sP + 1;
         this.sU = new int[this.sQ * this.sR + 1];
         DoubleArrayList doubleArrayList2 = new DoubleArrayList();
         BooleanArrayList booleanArrayList2 = new BooleanArrayList();
         int num = 0;
         int num2 = this.sP;
         if (num2 <= n) {
            while (true) {
               int num3 = this.sO;
               if (num3 <= j) {
                  while (true) {
                     this.sU[num++] = booleanArrayList2.size();
                     int num4 = k;
                     if (num4 <= l) {
                        while (true) {
                           double[] dValArr = arg.computeAux(num3, num4, num2);
                           if (dValArr == null) {
                              apply(doubleArrayList2, booleanArrayList2, num3, num4, num2, 0.0, 0.0, 0.0, 1.0, 1.0, 1.0, false);
                           } else {
                              Medium medium = arg.computeNext(num3, num4, num2).get();
                              int num5 = 0;
                              boolean flag = medium != Medium.tB && medium != Medium.tD;
                              int num6 = 0;

                              for (int num7 = dValArr.length / 6; num6 < num7; num6++) {
                                 num5 = 6 * num6;
                                 apply(
                                    doubleArrayList2,
                                    booleanArrayList2,
                                    num3,
                                    num4,
                                    num2,
                                    dValArr[num5],
                                    dValArr[num5 + 1],
                                    dValArr[num5 + 2],
                                    dValArr[num5 + 3],
                                    dValArr[num5 + 4],
                                    dValArr[num5 + 5],
                                    flag
                                 );
                              }
                           }

                           if (num4 == l) {
                              break;
                           }

                           num4++;
                        }
                     }

                     if (num3 == j) {
                        break;
                     }

                     num3++;
                  }
               }

               if (num2 == n) {
                  break;
               }

               num2++;
            }
         }

         this.sU[num] = booleanArrayList2.size();
         double[] dValArr2 = doubleArrayList2.toDoubleArray();
         Intrinsics.checkNotNullExpressionValue(dValArr2, "");
         this.sS = dValArr2;
         boolean[] flagArr = booleanArrayList2.toBooleanArray();
         Intrinsics.checkNotNullExpressionValue(flagArr, "");
         this.sT = flagArr;
      }

      public final int computeInt(double d) {
         return RangesKt.coerceIn((int)Math.floor(d) - this.sO, 0, this.sQ - 1);
      }

      public final int computeIntAlt(double d) {
         return RangesKt.coerceIn((int)Math.floor(d) - this.sP, 0, this.sR - 1);
      }

      public final double computeDouble(double d, double e, double f, double g) {
         double booleanArrayList2 = Double.NaN;
         int num2 = this.computeIntAlt(e - 0.3F);
         int num3 = this.computeIntAlt(e + 0.3F);
         if (num2 <= num3) {
            while (true) {
               int num4 = this.computeInt(d - 0.3F);
               int dValArr = this.computeInt(d + 0.3F);
               if (num4 <= dValArr) {
                  while (true) {
                     int flag = num2 * this.sQ + num4;
                     int num6 = this.sU[flag];

                     for (int medium = this.sU[flag + 1]; num6 < medium; num6++) {
                        double num5 = this.sS[6 * num6 + 4];
                        if (this.sT[num6]
                           && !(num5 <= f + 1.0E-6)
                           && !(num5 > g + 1.0E-6)
                           && (num5 > booleanArrayList2 || Double.isNaN(booleanArrayList2))
                           && this.matches(num6, d, e)) {
                           booleanArrayList2 = num5;
                        }
                     }

                     if (num4 == dValArr) {
                        break;
                     }

                     num4++;
                  }
               }

               if (num2 == num3) {
                  break;
               }

               num2++;
            }
         }

         return !Double.isNaN(booleanArrayList2) && this.matches(d, d, e, e, booleanArrayList2, booleanArrayList2 + 1.8F) ? booleanArrayList2 : Double.NaN;
      }

      public final boolean matches(double d, double e, double f, int i, int j) {
         int booleanArrayList2 = this.sQ;
         int num = i - this.sO;
         if (0 <= num ? num < booleanArrayList2 : false) {
            booleanArrayList2 = this.sR;
            num = j - this.sP;
            if (0 <= num ? num < booleanArrayList2 : false) {
               booleanArrayList2 = (j - this.sP) * this.sQ + (i - this.sO);
               num = this.sU[booleanArrayList2];

               for (int num2 = this.sU[booleanArrayList2 + 1]; num < num2; num++) {
                  if (this.sT[num] && !(Math.abs(this.sS[6 * num + 4] - f) > 1.0E-6) && this.matches(num, d, e)) {
                     return true;
                  }
               }

               return false;
            }
         }

         return false;
      }

      public final boolean matches(double d, double e, double f, double g, double h, double i) {
         int num4 = this.computeIntAlt(f - 0.3F);
         int dValArr = this.computeIntAlt(g + 0.3F);
         if (num4 <= dValArr) {
            while (true) {
               int flag = this.computeInt(d - 0.3F);
               int num6 = this.computeInt(e + 0.3F);
               if (flag <= num6) {
                  while (true) {
                     int medium = num4 * this.sQ + flag;
                     int num5 = this.sU[medium];

                     for (int num7 = this.sU[medium + 1]; num5 < num7; num5++) {
                        int num8 = 6 * num5;
                        if (!(this.sS[num8] >= e + 0.3F - 1.0E-6)
                           && !(this.sS[num8 + 3] <= d - 0.3F + 1.0E-6)
                           && !(this.sS[num8 + 2] >= g + 0.3F - 1.0E-6)
                           && !(this.sS[num8 + 5] <= f - 0.3F + 1.0E-6)
                           && !(this.sS[num8 + 1] >= i - 1.0E-6)
                           && !(this.sS[num8 + 4] <= h + 1.0E-6)) {
                           return false;
                        }
                     }

                     if (flag == num6) {
                        break;
                     }

                     flag++;
                  }
               }

               if (num4 == dValArr) {
                  break;
               }

               num4++;
            }
         }

         return true;
      }

      public final boolean matches(int i, double d, double e) {
         int num9 = 6 * i;
         return Math.min(this.sS[num9 + 3], d + 0.3F) - Math.max(this.sS[num9], d - 0.3F) >= 0.02
            && Math.min(this.sS[num9 + 5], e + 0.3F) - Math.max(this.sS[num9 + 2], e - 0.3F) >= 0.02;
      }

      public static final void apply(
         DoubleArrayList doubleArrayList,
         BooleanArrayList booleanArrayList,
         int i,
         int j,
         int k,
         double d,
         double e,
         double f,
         double g,
         double h,
         double l,
         boolean bl
      ) {
         doubleArrayList.add(i + d);
         doubleArrayList.add(j + e);
         doubleArrayList.add(k + f);
         doubleArrayList.add(i + g);
         doubleArrayList.add(j + h);
         doubleArrayList.add(k + l);
         booleanArrayList.add(bl);
      }
   }

   public static final class Cache {
      @NotNull
      public static final Footing.Cache.Companion sV = new Footing.Cache.Companion();
      @NotNull
      public WeakReference<Object> sW = new WeakReference<>(null);
      @NotNull
      public WeakReference<Object> sX = new WeakReference<>(null);
      public long sY;
      @NotNull
      public final Long2ObjectLinkedOpenHashMap<Footing.Holds> sZ = new Long2ObjectLinkedOpenHashMap();
      @NotNull
      public final Long2LongOpenHashMap ta = new Long2LongOpenHashMap();
      @NotNull
      public final Long2LongOpenHashMap tb = new Long2LongOpenHashMap();
      @Deprecated
      public static final int tc = 2;

      @NotNull
      public final WeakReference<Object> getWeakReferenceAlt() {
         return this.sW;
      }

      public final void applyAlt(@NotNull WeakReference<Object> weakReference) {
         Intrinsics.checkNotNullParameter(weakReference, "");
         this.sW = weakReference;
      }

      @NotNull
      public final WeakReference<Object> getWeakReference() {
         return this.sX;
      }

      public final void apply(@NotNull WeakReference<Object> weakReference) {
         Intrinsics.checkNotNullParameter(weakReference, "");
         this.sX = weakReference;
      }

      public final long getLong() {
         return this.sY;
      }

      public final void apply(long l) {
         this.sY = l;
      }

      @NotNull
      public final Long2ObjectLinkedOpenHashMap<Footing.Holds> getLong2ObjectLinkedOpenHashMap() {
         return this.sZ;
      }

      @NotNull
      public final Long2LongOpenHashMap getLong2LongOpenHashMap() {
         return this.ta;
      }

      @NotNull
      public final Long2LongOpenHashMap getLong2LongOpenHashMapAlt() {
         return this.tb;
      }

      public final void apply(@NotNull Object object, @Nullable Object object2, @Nullable TerrainJournal arg) {
         Intrinsics.checkNotNullParameter(object, "");
         this.update();
         this.sW = new WeakReference<>(object);
         this.sX = new WeakReference<>(object2);
         this.sY = arg != null ? arg.getLong() : 0L;
      }

      public final void apply(@NotNull TerrainJournal arg) {
         Intrinsics.checkNotNullParameter(arg, "");
         long longVal = arg.getLong();
         if (longVal != this.sY) {
            List list = arg.computeList(this.sY, longVal);
            this.sY = longVal;
            if (list == null) {
               this.update();
            } else {
               for (CellBox cellBox : (Iterable<CellBox>)list) {
                  this.apply(cellBox.compute(-2, 2, -3, 3, -2, 2));
               }
            }
         }
      }

      public final void apply(CellBox arg) {
         LongBidirectionalIterator longBidirectionalIterator = ((LongSortedSet)this.sZ.keySet()).iterator();
         Intrinsics.checkNotNullExpressionValue(longBidirectionalIterator, "");
         LongBidirectionalIterator longVal = longBidirectionalIterator;

         while (longVal.hasNext()) {
            if (this.matches(arg, longVal.nextLong())) {
               longVal.remove();
            }
         }

         this.apply(this.ta, arg);
         this.apply(this.tb, arg);
      }

      public final void apply(Long2LongOpenHashMap long2LongOpenHashMap, CellBox arg) {
         LongIterator longBidirectionalIterator = ((LongSet)long2LongOpenHashMap.keySet()).iterator();
         Intrinsics.checkNotNullExpressionValue(longBidirectionalIterator, "");
         LongIterator longIterator = longBidirectionalIterator;

         while (longIterator.hasNext()) {
            if (this.matches(arg, longIterator.nextLong())) {
               longIterator.remove();
            }
         }
      }

      public final boolean matches(CellBox arg, long l) {
         return arg.matches(BlockPos.unpackLongX(l), BlockPos.unpackLongY(l), BlockPos.unpackLongZ(l));
      }

      public final void update() {
         this.sZ.clear();
         this.ta.clear();
         this.tb.clear();
      }

      public static final class Companion {
         public Companion() {
         }

         public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
         }
      }
   }

   public static final class Holds {
      @NotNull
      public static final Footing.Holds.Companion td = new Footing.Holds.Companion();
      public final int te;
      public final int tf;
      @NotNull
      public final double[] tg;
      @NotNull
      public final long[] th;
      @NotNull
      public final Lazy ti;
      public static final int tj = 27;
      public static final int tk = 12;
      @NotNull
      public static final Footing.Holds tl = new Footing.Holds(0, 0, new double[0], new long[0]);

      public Holds(int i, int j, @NotNull double[] ds, @NotNull long[] ls) {
         super();
         Intrinsics.checkNotNullParameter(ds, "");
         Intrinsics.checkNotNullParameter(ls, "");
         this.te = i;
         this.tf = j;
         this.tg = ds;
         this.th = ls;
         this.ti = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> compute(this));
      }

      public final boolean check() {
         return this.tg.length == 0;
      }

      @Nullable
      public final Double computeDoubleAlt(double d, double e) {
         Double dObj = this.computeDouble(d, e);
         double dVal = dObj.doubleValue();
         boolean flag = false;
         return !Double.isNaN(dVal) ? dObj : null;
      }

      public final double computeDouble(double d, double e) {
         if (this.tg.length == 0) {
            return Double.NaN;
         }

         int dObj = MathKt.roundToInt(d / 0.0625) - this.te;
         int dVal = MathKt.roundToInt(e / 0.0625) - this.tf;
         if (dObj >= 0 && dObj < 27 && dVal >= 0 && dVal < 27) {
            int num = dVal * 27 + dObj;
            long flag = 1L << num;
            int num2 = 0;

            for (int num3 = this.tg.length; num2 < num3; num2++) {
               if ((this.th[num2 * 12 + (num >>> 6)] & flag) != 0L) {
                  return this.tg[num2];
               }
            }

            return Double.NaN;
         } else {
            return Double.NaN;
         }
      }

      @NotNull
      public final long[] getAlt() {
         Lazy lazy2 = this.ti;
         return (long[])lazy2.getValue();
      }

      @Nullable
      public final HorizontalPoint2 compute(double d, double e) {
         HorizontalPoint2 dObj = null;
         double dVal2 = 0.0;
         dVal2 = Double.MAX_VALUE;
         Footing.Holds dVal = this;
         boolean num = false;
         int flag = 0;

         for (int num4 = dVal.tg.length; flag < num4; flag++) {
            for (int num2 = 0; num2 < 12; num2++) {
               long num3 = dVal.th[flag * 12 + num2];

               while (num3 != 0L) {
                  int num5 = (num2 << 6) + Long.numberOfTrailingZeros(num3);
                  num3 &= num3 - 1L;
                  int num6 = dVal.te + num5 % 27;
                  int num7 = dVal.tf + num5 / 27;
                  double dVal3 = dVal.tg[flag];
                  int num8 = num7;
                  int num9 = num6;
                  boolean flag2 = false;
                  double dVal4 = Math.hypot(num9 * 0.0625 - d, num8 * 0.0625 - e);
                  if (dVal4 < dVal2) {
                     dObj = new HorizontalPoint2(num9 * 0.0625, dVal3, num8 * 0.0625);
                     dVal2 = dVal4;
                  }
               }
            }
         }

         return dObj;
      }

      public final void apply(Function3<? super Integer, ? super Integer, ? super Double, Unit> function3) {
         boolean flag3 = false;
         int num10 = 0;

         for (int num11 = this.tg.length; num10 < num11; num10++) {
            for (int dObj = 0; dObj < 12; dObj++) {
               long dVal = this.th[num10 * 12 + dObj];

               while (dVal != 0L) {
                  int flag = (dObj << 6) + Long.numberOfTrailingZeros(dVal);
                  dVal &= dVal - 1L;
                  function3.invoke(this.te + flag % 27, this.tf + flag / 27, this.tg[num10]);
               }
            }
         }
      }

      public static final long[] compute(Footing.Holds arg) {
         long[] flag3 = arg.th;
         int num10 = 0;
         int num11 = 0;

         for (int dObj = flag3.length; num11 < dObj; num11++) {
            long dVal = flag3[num11];
            long flag = dVal;
            int num12 = num10;
            boolean num2 = false;
            int num8 = Long.bitCount(flag);
            num10 = num12 + num8;
         }

         long[] lazy2 = new long[num10];
         int num9 = 0;
         Footing.Holds flag2 = arg;
         boolean dVal4 = false;
         int num13 = 0;

         for (int dVal2 = flag2.tg.length; num13 < dVal2; num13++) {
            for (int num = 0; num < 12; num++) {
               long longVal = flag2.th[num13 * 12 + num];

               while (longVal != 0L) {
                  int num14 = (num << 6) + Long.numberOfTrailingZeros(longVal);
                  longVal &= longVal - 1L;
                  int num6 = flag2.te + num14 % 27;
                  int num7 = flag2.tf + num14 / 27;
                  double dVal5 = flag2.tg[num13];
                  int num3 = num7;
                  int num15 = num6;
                  boolean num5 = false;
                  int dVal3 = num9;
                  num9 = dVal3 + 1;
                  lazy2[dVal3] = Footing.sz.computeLong(num15, num3);
               }
            }
         }

         return lazy2;
      }

      public static final class Companion {
         public Companion() {
         }

         @NotNull
         public final Footing.Holds get() {
            return Footing.Holds.tl;
         }

         public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
         }
      }
   }

   public static final class Patch {
      @NotNull
      public static final Footing.Patch.Companion tm = new Footing.Patch.Companion();
      public final int tn;
      public final int to;
      public final int tp;
      public final int tq;
      @NotNull
      public final Footing.Boxes tr;
      public final double ts;
      public final double tt;
      @NotNull
      public double[] tu;
      public static final int tv = -2;
      public static final int tw = -1;
      public static final double tx = Double.NEGATIVE_INFINITY;
      @NotNull
      public static final int[] ty;

      public Patch(@NotNull CoarseVoxelView arg, int i, int j, int k, int l, int m, int n) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         this.tn = i * 16 - 5;
         this.to = k * 16 - 5;
         this.tp = (j + 1) * 16 + 5 - this.tn + 1;
         this.tq = (l + 1) * 16 + 5 - this.to + 1;
         this.tr = new Footing.Boxes(arg, i - 1, j + 1, m - 2, n + 2, k - 1, l + 1);
         this.ts = m - 1.0;
         this.tt = n;
         int num = 0;
         int num2 = this.tp * this.tq;
         double[] dValArr = new double[num2];
         Footing.Patch patch = this;

         while (num < num2) {
            int num3 = num;
            dValArr[num3] = Double.NEGATIVE_INFINITY;
            num++;
         }

         patch.tu = dValArr;
      }

      public final double computeDouble(int i) {
         double dVal = this.tu[i];
         if (dVal != Double.NEGATIVE_INFINITY) {
            return dVal;
         }

         double dVal2 = this.tr.computeDouble(this.computeDoubleNext(i), this.computeDoubleAlt(i), this.ts, this.tt);
         double dVal3 = dVal2;
         boolean num = false;
         this.tu[i] = dVal3;
         return dVal2;
      }

      public final double computeDoubleNext(int i) {
         return (this.tn + i % this.tp) * 0.0625;
      }

      public final double computeDoubleAlt(int i) {
         return (this.to + i / this.tp) * 0.0625;
      }

      @NotNull
      public final HorizontalPoint2 compute(int i) {
         return new HorizontalPoint2(this.computeDoubleNext(i), this.computeDouble(i), this.computeDoubleAlt(i));
      }

      public final boolean matches(@NotNull Stance arg) {
         Intrinsics.checkNotNullParameter(arg, "");
         int[] dVal = ty;
         int num4 = 0;

         for (int dVal2 = dVal.length; num4 < dVal2; num4++) {
            int num5 = dVal[num4];
            if (this.matches(num5, arg)) {
               return true;
            }
         }

         return false;
      }

      public final boolean matches(int i, Stance arg) {
         double num4 = this.computeDouble(i);
         return !Double.isNaN(num4)
            && num4 > arg.getIntSub() - 1.0 + 1.0E-6
            && num4 <= arg.getIntSub() + 1.0E-6
            && this.tr.matches(this.computeDoubleNext(i), this.computeDoubleAlt(i), num4, arg.getIntExtra(), arg.getInt());
      }

      public final IntArrayList computeIntArrayList(Stance arg) {
         int num4 = 0;
         int dVal2 = this.tp * this.tq;
         boolean[] num5 = new boolean[dVal2];

         while (num4 < dVal2) {
            int dVal3 = num4;
            num5[dVal3] = this.matches(dVal3, arg);
            num4++;
         }

         boolean[] dVal = num5;
         boolean[] flagArr = new boolean[this.tp * this.tq];
         IntArrayList intArrayList2 = new IntArrayList();
         double dVal4 = Double.MAX_VALUE;
         int num6 = 0;

         for (int num = dVal.length; num6 < num; num6++) {
            if (dVal[num6] && !flagArr[num6]) {
               IntArrayList num2 = new IntArrayList();
               double dValArr = Double.MAX_VALUE;
               IntArrayList patch = this.computeIntArrayList(num6, flagArr);
               int num7 = 0;

               for (int num8 = patch.size(); num7 < num8; num7++) {
                  int num9 = patch.getInt(num7);
                  if (dVal[num9]) {
                     num2.add(num9);
                     dValArr = Math.min(
                        dValArr, Math.hypot(this.computeDoubleNext(num9) - arg.getIntExtra() - 0.5, this.computeDoubleAlt(num9) - arg.getInt() - 0.5)
                     );
                  }
               }

               if (num2.size() > intArrayList2.size() || num2.size() == intArrayList2.size() && dValArr < dVal4) {
                  intArrayList2 = num2;
                  dVal4 = dValArr;
               }
            }
         }

         return intArrayList2;
      }

      @NotNull
      public final Footing.Holds compute(@NotNull Stance arg) {
         Intrinsics.checkNotNullParameter(arg, "");
         IntArrayList dVal = this.computeIntArrayList(arg);
         if (dVal.isEmpty()) {
            return Footing.Holds.td.get();
         }

         DoubleArrayList num4 = new DoubleArrayList();
         LongArrayList dVal2 = new LongArrayList();
         int num5 = 0;

         for (int dVal3 = dVal.size(); num5 < dVal3; num5++) {
            int num6 = dVal.getInt(num5);
            int num = num4.indexOf(this.computeDouble(num6));
            if (num < 0) {
               num = num4.size();
               num4.add(this.computeDouble(num6));
               byte num2 = 12;

               for (int dValArr = 0; dValArr < num2; dValArr++) {
                  boolean patch = false;
                  dVal2.add(0L);
               }
            }

            int num7 = num * 12 + (num6 >>> 6);
            dVal2.set(num7, dVal2.getLong(num7) | 1L << num6);
         }

         int num10 = this.tn;
         int num11 = this.to;
         double[] dValArr2 = num4.toDoubleArray();
         Intrinsics.checkNotNullExpressionValue(dValArr2, "");
         long[] longValArr = dVal2.toLongArray();
         Intrinsics.checkNotNullExpressionValue(longValArr, "");
         return new Footing.Holds(num10, num11, dValArr2, longValArr);
      }

      @NotNull
      public final IntArrayList computeIntArrayList(@NotNull long[] ls) {
         Intrinsics.checkNotNullParameter(ls, "");
         IntArrayList dVal = new IntArrayList(ls.length);
         int num4 = 0;

         for (int dVal2 = ls.length; num4 < dVal2; num4++) {
            long num5 = ls[num4];
            int num6 = this.computeInt(num5);
            if (num6 >= 0 && !Double.isNaN(this.computeDouble(num6))) {
               dVal.add(num6);
            }
         }

         return dVal;
      }

      @NotNull
      public final boolean[] compute(@NotNull long[] ls) {
         Intrinsics.checkNotNullParameter(ls, "");
         boolean[] dVal = new boolean[this.tp * this.tq];
         int num4 = 0;

         for (int dVal2 = ls.length; num4 < dVal2; num4++) {
            long num5 = ls[num4];
            int num6 = this.computeInt(num5);
            if (num6 >= 0) {
               dVal[num6] = true;
            }
         }

         return dVal;
      }

      @Nullable
      public final Integer computeInteger(@NotNull HorizontalPoint2 arg) {
         Intrinsics.checkNotNullParameter(arg, "");
         int dVal = MathKt.roundToInt(arg.getDoubleExtra() / 0.0625) - this.tn;
         int num4 = MathKt.roundToInt(arg.getDouble() / 0.0625) - this.to;
         Integer dVal2 = null;
         double num5 = Double.MAX_VALUE;
         int num6 = Math.max(0, num4 - 5);
         int num = Math.min(this.tq - 1, num4 + 5);
         if (num6 <= num) {
            while (true) {
               int num2 = Math.max(0, dVal - 5);
               int dValArr = Math.min(this.tp - 1, dVal + 5);
               if (num2 <= dValArr) {
                  while (true) {
                     int num3 = num6 * this.tp + num2;
                     if (!Double.isNaN(this.computeDouble(num3)) && !(Math.abs(this.computeDouble(num3) - arg.getDoubleSub()) > 0.6F)) {
                        double patch = Math.hypot(this.computeDoubleNext(num3) - arg.getDoubleExtra(), this.computeDoubleAlt(num3) - arg.getDouble());
                        if (patch < num5) {
                           dVal2 = num3;
                           num5 = patch;
                        }
                     }

                     if (num2 == dValArr) {
                        break;
                     }

                     num2++;
                  }
               }

               if (num6 == num) {
                  break;
               }

               num6++;
            }
         }

         return dVal2;
      }

      @Nullable
      public final IntArrayList computeIntArrayList(@NotNull IntArrayList intArrayList, double d, @NotNull boolean[] bls) {
         Intrinsics.checkNotNullParameter(intArrayList, "");
         Intrinsics.checkNotNullParameter(bls, "");
         int dVal3 = 0;
         int num6 = this.tp * this.tq;
         int[] num = new int[num6];

         while (dVal3 < num6) {
            int num2 = dVal3;
            num[num2] = -2;
            dVal3++;
         }

         int[] num5 = num;
         IntArrayList num9 = new IntArrayList();
         num6 = 0;

         for (int dVal4 = intArrayList.size(); num6 < dVal4; num6++) {
            int num12 = intArrayList.getInt(num6);
            if (num5[num12] == -2) {
               num5[num12] = -1;
               num9.add(num12);
            }
         }

         num6 = 0;

         while (num6 < num9.size()) {
            int num13 = num9.getInt(num6++);
            if (bls[num13]) {
               IntArrayList intArrayList3 = new IntArrayList();

               for (int num14 = num13; num14 != -1; num14 = num5[num14]) {
                  intArrayList3.add(num14);
               }

               CollectionsKt.reverse((List)intArrayList3);
               return intArrayList3;
            }

            Footing.Patch patch2 = this;
            int dValArr = num13;
            boolean num3 = false;
            int patch = dValArr % patch2.tp;
            if (patch > 0) {
               int num7 = dValArr - 1;
               boolean num8 = false;
               if (num5[num7] == -2 && this.matches(num13, num7, d)) {
                  num5[num7] = num13;
                  num9.add(num7);
               }
            }

            if (patch < patch2.tp - 1) {
               int num15 = dValArr + 1;
               boolean flag = false;
               if (num5[num15] == -2 && this.matches(num13, num15, d)) {
                  num5[num15] = num13;
                  num9.add(num15);
               }
            }

            if (dValArr >= patch2.tp) {
               int num16 = dValArr - patch2.tp;
               boolean flag2 = false;
               if (num5[num16] == -2 && this.matches(num13, num16, d)) {
                  num5[num16] = num13;
                  num9.add(num16);
               }
            }

            if (dValArr < patch2.tp * (patch2.tq - 1)) {
               int num17 = dValArr + patch2.tp;
               boolean flag3 = false;
               if (num5[num17] == -2 && this.matches(num13, num17, d)) {
                  num5[num17] = num13;
                  num9.add(num17);
               }
            }
         }

         return null;
      }

      public final IntArrayList computeIntArrayList(int i, boolean[] bls) {
         int[] dVal2 = new int[]{i};
         IntArrayList num4 = IntArrayList.of(dVal2);
         bls[i] = true;
         int patch = 0;

         while (patch < num4.size()) {
            int num5 = num4.getInt(patch++);
            Footing.Patch dVal3 = this;
            int num6 = num5;
            boolean num = false;
            int num2 = num6 % dVal3.tp;
            if (num2 > 0) {
               int dValArr = num6 - 1;
               boolean num3 = false;
               if (!bls[dValArr] && this.matches(num5, dValArr, 0.6F) && this.matches(dValArr, num5, 0.6F)) {
                  bls[dValArr] = true;
                  num4.add(dValArr);
               }
            }

            if (num2 < dVal3.tp - 1) {
               int num7 = num6 + 1;
               boolean flagArr = false;
               if (!bls[num7] && this.matches(num5, num7, 0.6F) && this.matches(num7, num5, 0.6F)) {
                  bls[num7] = true;
                  num4.add(num7);
               }
            }

            if (num6 >= dVal3.tp) {
               int num8 = num6 - dVal3.tp;
               boolean intArrayList2 = false;
               if (!bls[num8] && this.matches(num5, num8, 0.6F) && this.matches(num8, num5, 0.6F)) {
                  bls[num8] = true;
                  num4.add(num8);
               }
            }

            if (num6 < dVal3.tp * (dVal3.tq - 1)) {
               int num9 = num6 + dVal3.tp;
               boolean dVal4 = false;
               if (!bls[num9] && this.matches(num5, num9, 0.6F) && this.matches(num9, num5, 0.6F)) {
                  bls[num9] = true;
                  num4.add(num9);
               }
            }
         }

         Intrinsics.checkNotNull(num4);
         return num4;
      }

      public final boolean matches(int i, int j) {
         double num4 = this.computeDouble(j) - this.computeDouble(i);
         if (!(num4 <= 1.0E-6) && !(num4 > 1.250001)) {
            return !(Math.abs(this.computeDoubleNext(j) - this.computeDoubleNext(i)) > 0.5)
                  && !(Math.abs(this.computeDoubleAlt(j) - this.computeDoubleAlt(i)) > 0.5)
               ? this.tr
                     .matches(
                        this.computeDoubleNext(i),
                        this.computeDoubleNext(i),
                        this.computeDoubleAlt(i),
                        this.computeDoubleAlt(i),
                        this.computeDouble(i),
                        this.computeDouble(j) + 1.8F
                     )
                  && this.tr
                     .matches(
                        Math.min(this.computeDoubleNext(i), this.computeDoubleNext(j)),
                        Math.max(this.computeDoubleNext(i), this.computeDoubleNext(j)),
                        Math.min(this.computeDoubleAlt(i), this.computeDoubleAlt(j)),
                        Math.max(this.computeDoubleAlt(i), this.computeDoubleAlt(j)),
                        this.computeDouble(j),
                        this.computeDouble(j) + 1.8F
                     )
               : false;
         } else {
            return false;
         }
      }

      @NotNull
      public final List<Integer> computeList(@NotNull IntArrayList intArrayList) {
         Intrinsics.checkNotNullParameter(intArrayList, "");
         if (intArrayList.size() <= 2) {
            return CollectionsKt.toList((Iterable)intArrayList);
         }

         Integer[] num4 = new Integer[]{intArrayList.getInt(0)};
         ArrayList dVal = CollectionsKt.arrayListOf(num4);
         int num = 1;

         for (int dVal2 = intArrayList.size() - 1; num < dVal2; num++) {
            int num5 = intArrayList.getInt(num - 1);
            int dVal3 = intArrayList.getInt(num);
            int num6 = intArrayList.getInt(num + 1);
            if (dVal3 - num5 != num6 - dVal3 || Math.abs(this.computeDouble(dVal3) - this.computeDouble(num5)) > 1.0E-6) {
               dVal.add(dVal3);
            }
         }

         dVal.add(intArrayList.getInt(intArrayList.size() - 1));
         return dVal;
      }

      public final int computeInt(long l) {
         int num4 = (int)(l >> 32) - this.tn;
         int dVal2 = (int)l - this.to;
         return (0 <= num4 ? num4 < this.tp : false) && (0 <= dVal2 ? dVal2 < this.tq : false) ? dVal2 * this.tp + num4 : -1;
      }

      public final boolean matches(int i, int j, double d) {
         if (Double.isNaN(this.computeDouble(j))) {
            return false;
         }

         double num5 = this.computeDouble(j) - this.computeDouble(i);
         return num5 <= d + 1.0E-6 && -num5 <= 1.500001;
      }

      public final void apply(int i, Function1<? super Integer, Unit> function1) {
         boolean num4 = false;
         int dVal2 = i % this.tp;
         if (dVal2 > 0) {
            function1.invoke(i - 1);
         }

         if (dVal2 < this.tp - 1) {
            function1.invoke(i + 1);
         }

         if (i >= this.tp) {
            function1.invoke(i - this.tp);
         }

         if (i < this.tp * (this.tq - 1)) {
            function1.invoke(i + this.tp);
         }
      }

      static {
         Iterable items = (Iterable)RangesKt.until(0, 729);
         boolean flag4 = false;
         ty = CollectionsKt.toIntArray(CollectionsKt.sortedWith(items, new Footing$Patch$Part()));
      }

      public static final class Companion {
         public Companion() {
         }

         @NotNull
         public final int[] get() {
            return Footing.Patch.ty;
         }

         @NotNull
         public final Footing.Patch compute(@NotNull CoarseVoxelView arg, @NotNull Stance arg2) {
            Intrinsics.checkNotNullParameter(arg, "");
            Intrinsics.checkNotNullParameter(arg2, "");
            return new Footing.Patch(arg, arg2.getIntExtra(), arg2.getIntExtra(), arg2.getInt(), arg2.getInt(), arg2.getIntSub(), arg2.getIntSub());
         }

         @NotNull
         public final Footing.Patch compute(@NotNull CoarseVoxelView arg, @NotNull Stance arg2, @NotNull Stance arg3) {
            Intrinsics.checkNotNullParameter(arg, "");
            Intrinsics.checkNotNullParameter(arg2, "");
            Intrinsics.checkNotNullParameter(arg3, "");
            return new Footing.Patch(
               arg,
               Math.min(arg2.getIntExtra(), arg3.getIntExtra()),
               Math.max(arg2.getIntExtra(), arg3.getIntExtra()),
               Math.min(arg2.getInt(), arg3.getInt()),
               Math.max(arg2.getInt(), arg3.getInt()),
               Math.min(arg2.getIntSub(), arg3.getIntSub()),
               Math.max(arg2.getIntSub(), arg3.getIntSub())
            );
         }

         public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
         }
      }
   }
}
