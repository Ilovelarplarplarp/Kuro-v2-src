package kuro.neo.pathing.coarse;

import it.unimi.dsi.fastutil.longs.Long2DoubleOpenHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.core.Stance;
import org.jetbrains.annotations.NotNull;

public final class FieldLabels {
   @NotNull
   public static final FieldLabels.Companion REF = new FieldLabels.Companion();
   @NotNull
   public final Long2DoubleOpenHashMap long2DoubleOpenHashMap;

   public FieldLabels(@NotNull Long2DoubleOpenHashMap long2DoubleOpenHashMap) {
      super();
      Intrinsics.checkNotNullParameter(long2DoubleOpenHashMap, "");
      this.long2DoubleOpenHashMap = long2DoubleOpenHashMap;
   }

   public final double computeDouble(@NotNull Stance arg, @NotNull SpeedClass arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      return this.long2DoubleOpenHashMap.get(PackedStance.REF.computeLong(arg, arg2));
   }

   public final boolean matches(@NotNull Stance arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return Math.abs(this.computeDouble(arg, SpeedClass.REFAlt)) <= Double.MAX_VALUE
         || Math.abs(this.computeDouble(arg, SpeedClass.REFNext)) <= Double.MAX_VALUE;
   }

   public static final class Companion {
      public Companion() {
      }

      @NotNull
      public final FieldLabels compute(@NotNull List<FieldLabels> list) {
         Intrinsics.checkNotNullParameter(list, "");
         if (list.size() == 1) {
            return (FieldLabels)CollectionsKt.first(list);
         }

         Iterator iter = list.iterator();
         if (!iter.hasNext()) {
            throw new NoSuchElementException();
         }

         FieldLabels fieldLabels = (FieldLabels)iter.next();
         int num = 0;
         int num2 = fieldLabels.long2DoubleOpenHashMap.size();

         while (iter.hasNext()) {
            FieldLabels fieldLabels2 = (FieldLabels)iter.next();
            boolean flag = false;
            num = fieldLabels2.long2DoubleOpenHashMap.size();
            if (num2 < num) {
               num2 = num;
            }
         }

         int num3 = num2;
         Long2DoubleOpenHashMap long2DoubleOpenHashMap2 = new Long2DoubleOpenHashMap(num3);
         long2DoubleOpenHashMap2.defaultReturnValue(((FieldLabels)CollectionsKt.first(list)).long2DoubleOpenHashMap.defaultReturnValue());

         for (FieldLabels fieldLabels3 : list) {
            long2DoubleOpenHashMap2.putAll((Map)fieldLabels3.long2DoubleOpenHashMap);
         }

         return new FieldLabels(long2DoubleOpenHashMap2);
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
