package kuro.neo.pathing.launch;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.ArraysKt;

public final class ArcSample2 {
   public static final int computeInt(ArcSample arg) {
      int num = 0;
      int num2 = 0;

      for (int num3 = arg.get().length; num2 < num3; num2++) {
         if (arg.get()[num2] < arg.get()[num]) {
            num = num2;
         }
      }

      return num;
   }

   public static final List<Integer> computeList(ArcSample arg) {
      if (arg.getAlt().length != 0) {
         return ArraysKt.toList(arg.getAlt());
      }

      double dVal = arg.get()[computeInt(arg)];
      Iterable items = (Iterable)ArraysKt.getIndices(arg.get());
      boolean flag = false;
      Iterable items2 = items;
      ArrayList list = new ArrayList();
      boolean flag2 = false;

      for (Object obj : items2) {
         int num = ((Number)obj).intValue();
         boolean flag3 = false;
         if (arg.get()[num] == dVal) {
            list.add(obj);
         }
      }

      return list;
   }

   public static final int computeIntAlt(ArcSample arg) {
      return computeInt(arg);
   }

   public static final List computeListAlt(ArcSample arg) {
      return computeList(arg);
   }
}
