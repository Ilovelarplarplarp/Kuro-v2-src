package kuro.neo.pathing.search;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.coarse.CoarseRoutePlan;
import kuro.neo.pathing.core.MovementId;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.rollout.SimulatedTrajectoryFrame;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class PublishedPath2 {
   @NotNull
   public static final PublishedPath2.Companion dI = new PublishedPath2.Companion();
   @NotNull
   public final CoarseRoutePlan dJ;
   @NotNull
   public final TrajectoryPlan2 dK;
   @NotNull
   public final Stance dL;
   public final int dM;
   public final int dN;
   public final long longVal;
   @NotNull
   public final Stance dP;
   public final boolean dQ;
   public final int dR;
   @NotNull
   public final List<LegTouch> dS;
   @NotNull
   public final Lazy dT;
   @NotNull
   public final Lazy dU;
   @Deprecated
   public static final double dV = 16.0;
   @Deprecated
   public static final int dW = 4;

   public PublishedPath2(
      @NotNull CoarseRoutePlan arg,
      @NotNull TrajectoryPlan2 arg2,
      @NotNull Stance arg3,
      int i,
      int j,
      long l,
      @NotNull Stance arg4,
      boolean bl,
      int k,
      @NotNull List<LegTouch> list
   ) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      Intrinsics.checkNotNullParameter(arg4, "");
      Intrinsics.checkNotNullParameter(list, "");
      this.dJ = arg;
      this.dK = arg2;
      this.dL = arg3;
      this.dM = i;
      this.dN = j;
      this.longVal = l;
      this.dP = arg4;
      this.dQ = bl;
      this.dR = k;
      this.dS = list;
      this.dT = LazyKt.lazy(() -> computeList(this));
      this.dU = LazyKt.lazy(() -> computeArrayList(this));
   }

   public PublishedPath2(
      CoarseRoutePlan arg,
      TrajectoryPlan2 arg2,
      Stance arg3,
      int i,
      int j,
      long l,
      Stance arg4,
      boolean bl,
      int k,
      List list,
      int m,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(arg, arg2, arg3, i, j, l, arg4, bl, k, ((m & 512) != 0 ? CollectionsKt.emptyList() : list));
   }

   @NotNull
   public final CoarseRoutePlan getExtra() {
      return this.dJ;
   }

   @NotNull
   public final TrajectoryPlan2 getAlt() {
      return this.dK;
   }

   @NotNull
   public final Stance getMain() {
      return this.dL;
   }

   public final int getIntSub() {
      return this.dM;
   }

   public final int getIntAux() {
      return this.dN;
   }

   public final long getLong() {
      return this.longVal;
   }

   @NotNull
   public final Stance getCore() {
      return this.dP;
   }

   public final boolean check() {
      return this.dQ;
   }

   public final int getInt() {
      return this.dR;
   }

   @NotNull
   public final List<LegTouch> getListNext() {
      return this.dS;
   }

   public final int getIntExt() {
      return this.dK.getListAlt().size();
   }

   @NotNull
   public final List<Integer> getList() {
      Lazy lazy2 = this.dT;
      return (List<Integer>)lazy2.getValue();
   }

   public final double getDouble() {
      double dVal = this.dJ.getDouble() + 16.0;
      boolean flag = false;
      return dVal > 0.0 ? this.dK.get().getInt() / dVal : Double.NaN;
   }

   @NotNull
   public final String getTextAlt() {
      double dVal = this.dP.getIntExtra() + 0.5;
      double dVal2 = this.dP.getInt() + 0.5;
      Iterable items = this.dK.getListMain();
      boolean flag = false;
      Iterable items2 = items;
      ArrayList list2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
      boolean flag2 = false;

      for (Object obj : items2) {
         SimulatedTrajectoryFrame simulatedTrajectoryFrame = (SimulatedTrajectoryFrame)obj;
         ArrayList list3 = list2;
         boolean flag3 = false;
         list3.add(Math.hypot(simulatedTrajectoryFrame.getAlt().getVec3d().x - dVal, simulatedTrajectoryFrame.getAlt().getVec3d().z - dVal2));
      }

      List list4 = list2;
      List list5 = list4;
      boolean flag4 = false;
      int num = 0;
      Iterator iter = list5.iterator();

      int num2;
      while (true) {
         if (!iter.hasNext()) {
            num2 = -1;
            break;
         }

         Object obj2 = iter.next();
         double dVal3 = ((Number)obj2).doubleValue();
         boolean flag5 = false;
         if (dVal3 <= 1.0) {
            num2 = num;
            break;
         }

         num++;
      }

      int num3 = num2;
      if (num3 < 0) {
         String str = "approach: never within a block of the goal (final %.2f)";
         Object[] objArr = new Object[1];
         Double dObj = (Double)CollectionsKt.lastOrNull(list4);
         objArr[0] = dObj != null ? dObj : Double.NaN;
         Object[] objArr2 = objArr;
         String str2 = String.format(str, Arrays.copyOf(objArr2, objArr2.length));
         Intrinsics.checkNotNullExpressionValue(str2, "");
         return str2;
      }

      List list6 = list4.subList(num3, list4.size());
      boolean flag6 = false;
      int num4 = 0;
      Iterable items3 = list6;
      boolean flag7 = false;

      for (Object obj3 : items3) {
         double dVal4 = ((Number)obj3).doubleValue();
         boolean flag8 = false;
         if (dVal4 > 1.5) {
            flag6 = true;
         }

         if (flag6 && dVal4 <= 1.0) {
            num4++;
            flag6 = false;
         }
      }

      String str3 = "approach: near@%d tail=%d stray=%.2f loops=%d final=%.2f";
      Object[] objArr3 = new Object[]{num3, list6.size(), CollectionsKt.maxOrThrow((Iterable<Double>)list6), num4, CollectionsKt.last(list4)};
      Object[] objArr4 = objArr3;
      String str4 = String.format(str3, Arrays.copyOf(objArr4, objArr4.length));
      Intrinsics.checkNotNullExpressionValue(str4, "");
      return str4;
   }

   @NotNull
   public final String getText() {
      Iterable items = this.dK.getListAlt();
      boolean flag = false;
      Iterable items2 = items;
      Map map = new LinkedHashMap();
      boolean flag2 = false;

      for (Object obj : items2) {
         PlanSegment planSegment = (PlanSegment)obj;
         boolean flag3 = false;
         MovementId movementId = MovementId.compute(planSegment.getText());
         Map map2 = map;
         MovementId movementId2 = movementId;
         boolean flag4 = false;
         Object obj2 = map2.get(movementId2);
         Object obj3;
         if (obj2 == null) {
            boolean flag5 = false;
            List list2 = new ArrayList();
            map2.put(movementId2, list2);
            obj3 = list2;
         } else {
            obj3 = obj2;
         }

         List list3 = (List)obj3;
         list3.add(obj);
      }

      Map map3 = map;
      flag = false;
      Map map4 = map3;
      map = new LinkedHashMap(MapsKt.mapCapacity(map3.size()));
      flag2 = false;
      Iterable items3 = map4.entrySet();
      Map map5 = map;
      boolean flag6 = false;

      for (Object obj4 : items3) {
         Entry mapEntry = (Entry)obj4;
         Map map6 = map5;
         boolean flag7 = false;
         Object obj5 = mapEntry.getKey();
         Entry mapEntry2 = (Entry)obj4;
         Object obj6 = obj5;
         Map map7 = map6;
         boolean flag8 = false;
         List list4 = (List)mapEntry2.getValue();
         Iterable items4 = list4;
         int num = 0;

         for (Object obj7 : items4) {
            PlanSegment planSegment2 = (PlanSegment)obj7;
            int num2 = num;
            boolean flag9 = false;
            int num3 = planSegment2.getInt();
            num = num2 + num3;
         }

         Pair pair = TuplesKt.to(num, list4.size());
         map7.put(obj6, pair);
      }

      items = map5.entrySet();
      flag = false;
      return CollectionsKt.joinToString(CollectionsKt.sortedWith(items, new PublishedPath2$Part()), " ", "", "", -1, "...", PublishedPath2::computeCharSequence);
   }

   public final List<Integer> getListAlt() {
      Lazy lazy2 = this.dU;
      return (List<Integer>)lazy2.getValue();
   }

   public final int getIntNext() {
      return CollectionsKt.sumOfInt(this.getListAlt());
   }

   public final int getIntExtra() {
      return this.getListAlt().size();
   }

   public final int getIntCore() {
      int num = this.dK.get().getInt();
      return num <= 0 ? 0 : this.getIntNext() * 100 / num;
   }

   @NotNull
   public final CoarseRoutePlan getAux() {
      return this.dJ;
   }

   @NotNull
   public final TrajectoryPlan2 getSub() {
      return this.dK;
   }

   @NotNull
   public final Stance get() {
      return this.dL;
   }

   public final int getIntAlt() {
      return this.dM;
   }

   public final int getIntEx() {
      return this.dN;
   }

   public final long getLongAlt() {
      return this.longVal;
   }

   @NotNull
   public final Stance getNext() {
      return this.dP;
   }

   public final boolean checkAlt() {
      return this.dQ;
   }

   public final int getIntMain() {
      return this.dR;
   }

   @NotNull
   public final List<LegTouch> getListMain() {
      return this.dS;
   }

   @NotNull
   public final PublishedPath2 compute(
      @NotNull CoarseRoutePlan arg,
      @NotNull TrajectoryPlan2 arg2,
      @NotNull Stance arg3,
      int i,
      int j,
      long l,
      @NotNull Stance arg4,
      boolean bl,
      int k,
      @NotNull List<LegTouch> list
   ) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      Intrinsics.checkNotNullParameter(arg4, "");
      Intrinsics.checkNotNullParameter(list, "");
      return new PublishedPath2(arg, arg2, arg3, i, j, l, arg4, bl, k, list);
   }

   public static PublishedPath2 compute(
      PublishedPath2 arg,
      CoarseRoutePlan arg2,
      TrajectoryPlan2 arg3,
      Stance arg4,
      int i,
      int j,
      long l,
      Stance arg5,
      boolean bl,
      int k,
      List list,
      int m,
      Object object
   ) {
      if ((m & 1) != 0) {
         arg2 = arg.dJ;
      }

      if ((m & 2) != 0) {
         arg3 = arg.dK;
      }

      if ((m & 4) != 0) {
         arg4 = arg.dL;
      }

      if ((m & 8) != 0) {
         i = arg.dM;
      }

      if ((m & 16) != 0) {
         j = arg.dN;
      }

      if ((m & 32) != 0) {
         l = arg.longVal;
      }

      if ((m & 64) != 0) {
         arg5 = arg.dP;
      }

      if ((m & 128) != 0) {
         bl = arg.dQ;
      }

      if ((m & 256) != 0) {
         k = arg.dR;
      }

      if ((m & 512) != 0) {
         list = arg.dS;
      }

      return arg.compute(arg2, arg3, arg4, i, j, l, arg5, bl, k, list);
   }

   @NotNull
   @Override
   public String toString() {
      return "PublishedPath(route="
         + this.dJ
         + ", plan="
         + this.dK
         + ", safeAnchorStance="
         + this.dL
         + ", safeAnchorFrame="
         + this.dM
         + ", attempts="
         + this.dN
         + ", planMillis="
         + this.longVal
         + ", finalGoal="
         + this.dP
         + ", partial="
         + this.dQ
         + ", publicationSequence="
         + this.dR
         + ", legTouches="
         + this.dS
         + ")";
   }

   @Override
   public int hashCode() {
      int num = this.dJ.hashCode();
      num = num * 31 + this.dK.hashCode();
      num = num * 31 + this.dL.hashCode();
      num = num * 31 + Integer.hashCode(this.dM);
      num = num * 31 + Integer.hashCode(this.dN);
      num = num * 31 + Long.hashCode(this.longVal);
      num = num * 31 + this.dP.hashCode();
      num = num * 31 + Boolean.hashCode(this.dQ);
      num = num * 31 + Integer.hashCode(this.dR);
      return num * 31 + this.dS.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object object) {
      if (this == object) {
         return true;
      } else if (!(object instanceof PublishedPath2 publishedPath2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.dJ, publishedPath2.dJ)) {
         return false;
      } else if (!Intrinsics.areEqual(this.dK, publishedPath2.dK)) {
         return false;
      } else if (!Intrinsics.areEqual(this.dL, publishedPath2.dL)) {
         return false;
      } else if (this.dM != publishedPath2.dM) {
         return false;
      } else if (this.dN != publishedPath2.dN) {
         return false;
      } else if (this.longVal != publishedPath2.longVal) {
         return false;
      } else if (!Intrinsics.areEqual(this.dP, publishedPath2.dP)) {
         return false;
      } else if (this.dQ != publishedPath2.dQ) {
         return false;
      } else {
         return this.dR != publishedPath2.dR ? false : Intrinsics.areEqual(this.dS, publishedPath2.dS);
      }
   }

   public static final List computeList(PublishedPath2 arg) {
      Iterable items = arg.dK.getListAlt();
      boolean flag = false;
      Iterable items2 = items;
      ArrayList list2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
      boolean flag2 = false;

      for (Object obj : items2) {
         PlanSegment planSegment = (PlanSegment)obj;
         ArrayList list3 = list2;
         boolean flag3 = false;
         list3.add(planSegment.getIntNext());
      }

      items = list2;
      flag = false;
      items2 = items;
      list2 = new ArrayList();
      flag2 = false;

      for (Object obj2 : items2) {
         int num = ((Number)obj2).intValue();
         boolean flag4 = false;
         if (1 <= num ? num < arg.dK.get().getInt() : false) {
            list2.add(obj2);
         }
      }

      return list2;
   }

   public static final CharSequence computeCharSequence(Entry entry) {
      Intrinsics.checkNotNullParameter(entry, "");
      String str = ((MovementId)entry.getKey()).getText_16();
      Pair pair = (Pair)entry.getValue();
      return MovementId.formatTextAlt(str) + "=" + pair.getFirst() + "/" + pair.getSecond();
   }

   public static final ArrayList computeArrayList(PublishedPath2 arg) {
      Iterable items = (Iterable)arg.dK.getListMain();
      int num = 0;
      Iterable items2 = items;
      ArrayList list2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
      boolean flag = false;

      for (Object obj : items2) {
         SimulatedTrajectoryFrame simulatedTrajectoryFrame = (SimulatedTrajectoryFrame)obj;
         ArrayList list3 = list2;
         boolean flag2 = false;
         list3.add(simulatedTrajectoryFrame.getAlt().getVec3dNext().horizontalLength() <= 0.012);
      }

      List list4 = list2;
      ArrayList<Integer> var2List = new ArrayList<>();
      num = 0;

      while (num < list4.size()) {
         if (!(Boolean)list4.get(num)) {
            num++;
         } else {
            int num2 = num;

            while (num2 < list4.size() && (Boolean)list4.get(num2)) {
               num2++;
            }

            if (num2 - num >= 4 && num2 < list4.size()) {
               var2List.add(num2 - num);
            }

            num = num2;
         }
      }

      return var2List;
   }

   public static final class Companion {
      public Companion() {
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
