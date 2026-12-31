package kuro.neo.pathing.launch;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class FallReach {
   @NotNull
   public static final FallReach REF = new FallReach();
   @NotNull
   public static final BallisticProfile REFAlt = BallisticProfile.REF.get();
   @NotNull
   public static final ConcurrentHashMap<Long, FallReach.Flight> CONCURRENTHASHMAP = new ConcurrentHashMap<>();
   @NotNull
   public static final ConcurrentHashMap<Long, FallReach.Plunge> CONCURRENTHASHMAPAlt = new ConcurrentHashMap<>();
   @NotNull
   public static final FallReach.Flight REFNext = new FallReach.Flight(0, 0.0, Double.NaN, 0.0, 0.0);
   public static final int COUNT = 1200;
   public static final int COUNTAlt = 200;
   public static final double VALUE = 0.8F;
   public static final double VALUEAlt = 0.1111111111111111;
   public static final double VALUENext = 0.8F;
   public static final double VALUEMain = 0.005;
   public static final int COUNTNext = 5;
   public static final double VALUESub = 64.0;
   public static final int COUNTMain = 50000;

   @Nullable
   public final FallReach.Flight compute(boolean bl, double d) {
      long longVal = MathKt.roundToLong(d * 64.0) << 1 | (bl ? 1L : 0L);
      FallReach.Flight flight = CONCURRENTHASHMAP.get(longVal);
      if (flight == null) {
         flight = this.computeAlt(bl, d);
         if (flight == null) {
            flight = REFNext;
         }

         FallReach.Flight flight2 = flight;
         FallReach.Flight flight3 = flight2;
         boolean flag = false;
         if (CONCURRENTHASHMAP.size() > 50000) {
            CONCURRENTHASHMAP.clear();
         }

         CONCURRENTHASHMAP.put(longVal, flight3);
         flight = flight2;
      }

      FallReach.Flight flight4 = flight;
      FallReach.Flight flight5 = flight4;
      FallReach.Flight flight6 = flight5;
      boolean flag2 = false;
      return flight6 != REFNext ? flight5 : null;
   }

   public final FallReach.Flight computeAlt(boolean bl, double d) {
      LaunchMode launchMode = bl ? LaunchMode.REFAlt : LaunchMode.REFMain;
      double dVal = -d;
      ArcSample arcSample = BallisticProfile.compute(REFAlt, launchMode, 0.0, dVal, true, 1200, 0, 0.0, 96, null);
      if (arcSample == null) {
         return null;
      }

      ArcSample arcSample2 = arcSample;
      arcSample = BallisticProfile.compute(REFAlt, launchMode, 1.0, dVal, true, 1200, 0, 0.0, 96, null);
      if (arcSample == null) {
         return null;
      }

      ArcSample arcSample3 = arcSample;
      return new FallReach.Flight(arcSample2.getInt(), this.computeDouble(bl, dVal), arcSample2.getDoubleAlt(), arcSample3.getDoubleAlt() - arcSample2.getDoubleAlt(), 0.8F);
   }

   public final double computeDouble(boolean bl, double d) {
      double dVal = 0.0;
      double dVal2 = 0.0;
      dVal2 = bl ? REFAlt.getDoubleExt() : 0.0;
      dVal += dVal2;
      dVal2 = (dVal2 - REFAlt.getDouble_12()) * 0.98F;
      short shortVal = 1200;

      for (int num = 0; num < shortVal; num++) {
         boolean flag = false;
         if (dVal2 < 0.0 && dVal + dVal2 <= d) {
            return -dVal2;
         }

         dVal += dVal2;
         dVal2 = (dVal2 - REFAlt.getDouble_12()) * 0.98F;
      }

      return -dVal2;
   }

   @NotNull
   public final FallReach.Plunge computeAlt(double d, int i) {
      long longVal = MathKt.roundToLong(d * 64.0) << 8 | RangesKt.coerceIn(i, 0L, 255L);
      FallReach.Plunge plunge = CONCURRENTHASHMAPAlt.get(longVal);
      if (plunge == null) {
         FallReach.Plunge plunge2 = this.compute(d, i);
         FallReach.Plunge plunge3 = plunge2;
         boolean flag = false;
         if (CONCURRENTHASHMAPAlt.size() > 50000) {
            CONCURRENTHASHMAPAlt.clear();
         }

         CONCURRENTHASHMAPAlt.put(longVal, plunge3);
         plunge = plunge2;
      }

      return plunge;
   }

   public final FallReach.Plunge compute(double d, int i) {
      double dVal = -(i - 0.1111111111111111);
      double dVal2 = 0.0;
      double dVal3 = -d;
      double dVal4 = 0.0;

      for (int num = 1; num < 201; num++) {
         dVal3 += 0.04F;
         dVal2 += dVal3;
         if (dVal2 <= dVal) {
            dVal2 = dVal;
            dVal3 = 0.0;
         }

         dVal4 = Math.min(dVal4, dVal2);
         dVal3 = dVal3 * 0.8F - 0.005;
         if (dVal2 >= 0.0 && dVal3 >= 0.0) {
            return new FallReach.Plunge(-dVal4, num);
         }
      }

      return new FallReach.Plunge(-dVal4, 200);
   }

   public static final class Flight {
      public final int count;
      public final double value;
      public final double valueAlt;
      public final double valueNext;
      public final double valueMain;

      public Flight(int i, double d, double e, double f, double g) {
         this.count = i;
         this.value = d;
         this.valueAlt = e;
         this.valueNext = f;
         this.valueMain = g;
      }

      public final int getInt() {
         return this.count;
      }

      public final double getDoubleAlt() {
         return this.value;
      }

      public final double getDouble() {
         return this.valueMain;
      }

      public final double computeDouble(double d) {
         return this.valueMain + this.valueAlt + this.valueNext * d;
      }
   }

   public static final class Plunge {
      public final double value;
      public final int count;

      public Plunge(double d, int i) {
         this.value = d;
         this.count = i;
      }

      public final double getDouble() {
         return this.value;
      }

      public final int getInt() {
         return this.count;
      }
   }
}
