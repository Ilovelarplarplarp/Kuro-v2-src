package kuro.neo.pathing.launch;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class BounceSolver {
   @NotNull
   public static final BounceSolver REF = new BounceSolver();
   @NotNull
   public static final BallisticProfile REFAlt = BallisticProfile.REF.get();
   public static final int COUNT = 3;
   public static final double VALUE = 0.8F;
   public static final double VALUEAlt = 0.02;
   public static final double VALUENext = 1.0;
   public static final double VALUEMain = 0.8F;

   @Nullable
   public final BounceSolution compute(
      double d, double e, double f, boolean bl, boolean bl2, boolean bl3, int i, double g, double h, int j, double k, @Nullable double[] ds
   ) {
      double dVal = d - h;
      if (dVal <= 0.0) {
         return null;
      }

      ArcSample arcSample = compute(e, ds, f, bl2, bl, bl3, i, j, g, k, 0.0);
      if (arcSample == null) {
         return null;
      }

      ArcSample arcSample2 = arcSample;
      arcSample = compute(e, ds, f, bl2, bl, bl3, i, j, g, k, 1.0);
      if (arcSample == null) {
         return null;
      }

      ArcSample arcSample3 = arcSample;
      double dVal2 = arcSample3.getDoubleAlt() - arcSample2.getDoubleAlt();
      if (dVal2 <= 0.0) {
         return null;
      }

      double dVal3 = (dVal - arcSample2.getDoubleAlt()) / dVal2;
      if (!(dVal3 < 0.0) && !(dVal3 > REFAlt.computeDoubleMain(bl))) {
         arcSample = compute(e, ds, f, bl2, bl, bl3, i, j, g, k, dVal3);
         if (arcSample == null) {
            return null;
         }

         ArcSample arcSample4 = arcSample;
         double dVal4 = 0.5 / dVal2;
         return new BounceSolution(bl, bl2, bl3, i, dVal3, Math.min(dVal4, dVal3), h, arcSample4, ds != null ? ArraysKt.maxOrThrow(ds) : e, false, null, 1536, null);
      } else {
         return null;
      }
   }

   public static BounceSolution compute(
      BounceSolver arg,
      double d,
      double e,
      double f,
      boolean bl,
      boolean bl2,
      boolean bl3,
      int i,
      double g,
      double h,
      int j,
      double k,
      double[] ds,
      int l,
      Object object
   ) {
      if ((l & 8) != 0) {
         bl = true;
      }

      if ((l & 16) != 0) {
         bl2 = true;
      }

      if ((l & 32) != 0) {
         bl3 = false;
      }

      if ((l & 64) != 0) {
         i = Integer.MAX_VALUE;
      }

      if ((l & 128) != 0) {
         g = Double.POSITIVE_INFINITY;
      }

      if ((l & 256) != 0) {
         h = 0.8F;
      }

      if ((l & 512) != 0) {
         j = 1;
      }

      if ((l & 1024) != 0) {
         k = Double.POSITIVE_INFINITY;
      }

      if ((l & 2048) != 0) {
         ds = null;
      }

      return arg.compute(d, e, f, bl, bl2, bl3, i, g, h, j, k, ds);
   }

   @Nullable
   public final BounceSolution compute(double d, double e, double f, boolean bl, boolean bl2, double g, double h, int i, double j) {
      double dVal = d - h;
      if (dVal <= 0.0) {
         return null;
      }

      ArcSample arcSample = BallisticProfile.compute(REFAlt, 0.0, e, f, true, bl, bl2, 0, 0.0, i, 0, g, j, 704, null);
      if (arcSample == null) {
         return null;
      }

      ArcSample arcSample2 = arcSample;
      return arcSample2.getDoubleAlt() < dVal
         ? compute(this, d, e, f, bl, false, bl2, 0, g, h, i, j, null, 2128, null)
         : new BounceSolution(bl, true, bl2, Integer.MAX_VALUE, 0.0, 0.02, h, arcSample2, e, false, null, 1536, null);
   }

   public static BounceSolution compute(
      BounceSolver arg, double d, double e, double f, boolean bl, boolean bl2, double g, double h, int i, double j, int k, Object object
   ) {
      if ((k & 128) != 0) {
         i = 1;
      }

      if ((k & 256) != 0) {
         j = Double.POSITIVE_INFINITY;
      }

      return arg.compute(d, e, f, bl, bl2, g, h, i, j);
   }

   @Nullable
   public final BounceSolution compute(
      double d,
      boolean bl,
      boolean bl2,
      double e,
      double f,
      @NotNull Function2<? super Integer, ? super Double, Double> function2,
      double g,
      double h,
      int i,
      double j,
      @Nullable double[] ds
   ) {
      Intrinsics.checkNotNullParameter(function2, "");
      double dVal = d - h;
      if (dVal <= 0.0) {
         return null;
      }

      int num = bl2 ? 2 : (bl ? 0 : 1);
      int num2 = 64 * (ds != null ? ds.length : i);
      int num3 = num;
      int num4 = num2;
      ArcSample arcSample = compute(e, ds, f, bl2, bl, i, g, j, num3);
      if (arcSample != null) {
         double dVal2 = arcSample.getDoubleAlt();
         arcSample = compute(e, ds, f, bl2, bl, i, g, j, num4);
         if (arcSample == null) {
            return null;
         }

         double dVal3 = arcSample.getDoubleAlt();
         if (!(dVal < dVal2 - 0.8F) && !(dVal > dVal3 + 0.8F)) {
            while (num4 - num3 > 1) {
               int num5 = (num3 + num4) / 2;
               arcSample = compute(e, ds, f, bl2, bl, i, g, j, num5);
               Double dObj = arcSample != null ? arcSample.getDoubleAlt() : null;
               if (dObj != null && !(dObj < dVal)) {
                  num4 = num5;
               } else {
                  num3 = num5;
               }
            }

            int num6 = -1;
            ArcSample arcSample2 = null;
            double dVal4 = Double.POSITIVE_INFINITY;
            double dVal5 = Double.POSITIVE_INFINITY;
            int num7 = num3 - 3;
            int num8 = num4 + 3;
            if (num7 <= num8) {
               while (true) {
                  if (num7 >= num && num7 <= num2) {
                     arcSample = compute(e, ds, f, bl2, bl, i, g, j, num7);
                     if (arcSample != null) {
                        ArcSample arcSample3 = arcSample;
                        double dVal6 = Math.abs(arcSample3.getDoubleAlt() - dVal);
                        if (!(dVal6 > 0.8F)) {
                           Iterator iter = CollectionsKt.withIndex(ArcSample2.computeListAlt(arcSample3)).iterator();
                           if (!iter.hasNext()) {
                              throw new NoSuchElementException();
                           }

                           IndexedValue indexedValue = (IndexedValue)iter.next();
                           boolean flag = false;
                           int num9 = indexedValue.component1();
                           int num10 = ((Number)indexedValue.component2()).intValue();
                           double dVal7 = ((Number)function2.invoke(num9, h + arcSample3.getNext()[num10])).doubleValue();

                           while (iter.hasNext()) {
                              IndexedValue indexedValue2 = (IndexedValue)iter.next();
                              boolean flag2 = false;
                              int num11 = indexedValue2.component1();
                              int num12 = ((Number)indexedValue2.component2()).intValue();
                              double dVal8 = ((Number)function2.invoke(num11, h + arcSample3.getNext()[num12])).doubleValue();
                              dVal7 = Math.max(dVal7, dVal8);
                           }

                           double dVal9 = dVal7;
                           if (Math.abs(dVal9) <= Double.MAX_VALUE && (dVal9 < dVal4 || dVal9 == dVal4 && dVal6 < dVal5)) {
                              num6 = num7;
                              arcSample2 = arcSample3;
                              dVal4 = dVal9;
                              dVal5 = dVal6;
                           }
                        }
                     }
                  }

                  if (num7 == num8) {
                     break;
                  }

                  num7++;
               }
            }

            if (arcSample2 == null) {
               return null;
            }

            ArcSample arcSample4 = arcSample2;
            return new BounceSolution(bl2, num6 > 0, bl, num6, 0.0, 0.02, h, arcSample4, ds != null ? ArraysKt.maxOrThrow(ds) : e, false, null, 1536, null);
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public static BounceSolution compute(
      BounceSolver arg,
      double d,
      boolean bl,
      boolean bl2,
      double e,
      double f,
      Function2 function2,
      double g,
      double h,
      int i,
      double j,
      double[] ds,
      int k,
      Object object
   ) {
      if ((k & 256) != 0) {
         i = 1;
      }

      if ((k & 512) != 0) {
         j = Double.POSITIVE_INFINITY;
      }

      if ((k & 1024) != 0) {
         ds = null;
      }

      return arg.compute(d, bl, bl2, e, f, function2, g, h, i, j, ds);
   }

   public final ArcSample compute(double d, double e, double[] ds, double f, boolean bl, boolean bl2, boolean bl3, int i, int j, double g, double h) {
      return ds == null
         ? BallisticProfile.compute(REFAlt, d, e, f, bl, bl2, bl3, i, 0.0, j, 0, g, h, 640, null)
         : BallisticProfile.compute(REFAlt, d, ds, f, bl, bl2, bl3, i, 0, g, h, 128, null);
   }

   @Nullable
   public final ClosedFloatingPointRange<Double> computeClosedFloatingPointRange(int i, int j, int k, double d) {
      double dVal = i;
      double dVal2 = j - d;
      double dVal3 = Double.POSITIVE_INFINITY;
      double dVal4 = Double.NEGATIVE_INFINITY;
      Boolean[] flagObjArr = new Boolean[]{true, false};

      for (boolean flag : CollectionsKt.listOf(flagObjArr)) {
         ArcSample arcSample = BallisticProfile.compute(REFAlt, 0.0, dVal, dVal2, true, true, flag, 0, 0.0, k, 0, 0.0, 0.0, 3776, null);
         if (arcSample != null) {
            ArcSample arcSample2 = arcSample;
            arcSample = BallisticProfile.compute(REFAlt, 1.0, dVal, dVal2, true, true, flag, 0, 0.0, k, 0, 0.0, 0.0, 3776, null);
            if (arcSample != null) {
               ArcSample arcSample3 = arcSample;
               double dVal5 = arcSample3.getDoubleAlt() - arcSample2.getDoubleAlt();
               if (!(dVal5 <= 0.0)) {
                  ArcSample arcSample4 = BallisticProfile.compute(REFAlt, 0.0, dVal, dVal2, false, false, flag, 0, 0.0, k, 0, 0.0, 0.0, 3776, null);
                  ArcSample arcSample5 = arcSample4;
                  if (arcSample4 == null) {
                     arcSample5 = arcSample2;
                  }

                  dVal3 = Math.min(dVal3, arcSample5.getDoubleAlt() + 0.8F);
                  dVal4 = Math.max(dVal4, arcSample2.getDoubleAlt() + 0.8F + dVal5 * REFAlt.computeDoubleMain(true));
               }
            }
         }
      }

      return dVal3 <= dVal4 ? RangesKt.rangeTo(dVal3, dVal4) : null;
   }

   public static ClosedFloatingPointRange computeClosedFloatingPointRange(BounceSolver arg, int i, int j, int k, double d, int l, Object object) {
      if ((l & 4) != 0) {
         k = 1;
      }

      if ((l & 8) != 0) {
         d = 0.0;
      }

      return arg.computeClosedFloatingPointRange(i, j, k, d);
   }

   @Nullable
   public final Integer computeInteger(int i, int j, double d, int k, double e) {
      double dVal = i;
      double dVal2 = j - e;
      double dVal3 = d - 0.8F;
      Integer numObj = null;
      Boolean[] flagObjArr = new Boolean[]{false, true};

      for (boolean flag : CollectionsKt.listOf(flagObjArr)) {
         ArcSample arcSample = BallisticProfile.compute(REFAlt, 0.0, dVal, dVal2, true, true, flag, 0, 0.0, k, 0, 0.0, 0.0, 3776, null);
         if (arcSample != null) {
            ArcSample arcSample2 = arcSample;
            arcSample = BallisticProfile.compute(REFAlt, 1.0, dVal, dVal2, true, true, flag, 0, 0.0, k, 0, 0.0, 0.0, 3776, null);
            if (arcSample != null) {
               ArcSample arcSample3 = arcSample;
               double dVal4 = arcSample3.getDoubleAlt() - arcSample2.getDoubleAlt();
               if (!(dVal4 <= 0.0)) {
                  ArcSample arcSample4 = BallisticProfile.compute(REFAlt, 0.0, dVal, dVal2, false, false, flag, 0, 0.0, k, 0, 0.0, 0.0, 3776, null);
                  ArcSample arcSample5 = arcSample4;
                  if (arcSample4 == null) {
                     arcSample5 = arcSample2;
                  }

                  if (!(dVal3 < arcSample5.getDoubleAlt()) && !(dVal3 > arcSample2.getDoubleAlt() + dVal4 * REFAlt.computeDoubleMain(true))) {
                     int num = arcSample2.getInt() + (flag ? 1 : 0);
                     numObj = Math.min(numObj != null ? numObj : num, num);
                  }
               }
            }
         }
      }

      return numObj;
   }

   public static Integer computeInteger(BounceSolver arg, int i, int j, double d, int k, double e, int l, Object object) {
      if ((l & 8) != 0) {
         k = 1;
      }

      if ((l & 16) != 0) {
         e = 0.0;
      }

      return arg.computeInteger(i, j, d, k, e);
   }

   public static final ArcSample compute(double d, double[] ds, double e, boolean bl, boolean bl2, boolean bl3, int i, int j, double f, double g, double h) {
      return REF.compute(h, d, ds, e, bl, bl2, bl3, i, j, f, g);
   }

   public static final ArcSample compute(double d, double[] ds, double e, boolean bl, boolean bl2, int i, double f, double g, int j) {
      return REF.compute(0.0, d, ds, e, j > 0, bl, bl2, j, i, f, g);
   }
}
