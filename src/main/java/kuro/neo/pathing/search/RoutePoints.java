package kuro.neo.pathing.search;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.Map.Entry;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.core.HorizontalPoint2;
import kuro.neo.pathing.world.CoarseVoxelView2;
import kuro.neo.pathing.world.Footing;
import kuro.neo.pathing.world.snapshot.SnapshotSimulationEnvironment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class RoutePoints {
   @NotNull
   public static final RoutePoints.Companion fm = new RoutePoints.Companion();
   @NotNull
   public final SnapshotSimulationEnvironment fn;
   @NotNull
   public final RoutePoints.Stance fo;
   @Nullable
   public Object fp;
   @Nullable
   public volatile RoutePoints.Last fq;
   @Deprecated
   public static final int fr = 4096;

   public RoutePoints(@NotNull SnapshotSimulationEnvironment arg) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      this.fn = arg;
      this.fo = new RoutePoints.Stance();
      this.fp = this.fn.getObject();
   }

   @NotNull
   public final List<HorizontalPoint2> computeListAlt(@NotNull List<kuro.neo.pathing.core.Stance> list) {
      Intrinsics.checkNotNullParameter(list, "");
      Object obj = this.fn.getObject();
      RoutePoints.Last last2 = this.fq;
      if (last2 != null) {
         RoutePoints.Last last3 = last2;
         RoutePoints.Last last4 = last3;
         boolean flag = false;
         RoutePoints.Last last5 = last4.getList() == list && last4.getObject() == obj ? last3 : null;
         if (last5 != null) {
            last4 = last5;
            flag = false;
            return last4.getListAlt();
         }
      }

      List list3 = this.computeList(list);
      List list4 = list3;
      boolean flag2 = false;
      this.fq = new RoutePoints.Last(list, obj, list4);
      return list3;
   }

   // $VF: Extended synchronized range to monitorexit
   public final List<HorizontalPoint2> computeList(List<kuro.neo.pathing.core.Stance> list) {
      List<kuro.neo.pathing.core.Stance> list3 = list;
      boolean flag = false;
      boolean flag2;
      if (list3 instanceof Collection && list3.isEmpty()) {
         flag2 = true;
      } else {
         Iterator iter = list3.iterator();

         while (true) {
            if (!iter.hasNext()) {
               flag2 = true;
               break;
            }

            Object obj = iter.next();
            kuro.neo.pathing.core.Stance stance = (kuro.neo.pathing.core.Stance)obj;
            boolean flag3 = false;
            if (this.matches(stance)) {
               flag2 = false;
               break;
            }
         }
      }

      if (flag2) {
         list3 = list;
         flag = false;
         Iterable items = list3;
         ArrayList list4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
         boolean flag4 = false;

         for (Object obj2 : items) {
            kuro.neo.pathing.core.Stance stance2 = (kuro.neo.pathing.core.Stance)obj2;
            ArrayList list5 = list4;
            boolean flag5 = false;
            list5.add(CoarseVoxelView2.compute(stance2, this.fn));
         }

         return list4;
      } else {
         synchronized (this.fo) {
            boolean flag6 = false;
            Object obj3 = this.fn.getObject();
            if (obj3 != this.fp) {
               this.fo.clear();
               this.fp = obj3;
            }

            List list6 = (List)this.fo.get(list);
            if (list6 != null) {
               List list7 = list6;
               boolean flag7 = false;
               return list7;
            }

            flag6 = false;
         }

         List var2List = this.computeListNext(list);
         synchronized (this.fo) {
            boolean flag8 = false;
            this.fo.put(list, var2List);
            Unit unit = Unit.INSTANCE;
            return var2List;
         }
      }
   }

   public final List<HorizontalPoint2> computeListNext(List<kuro.neo.pathing.core.Stance> list) {
      ArrayList list3 = new ArrayList(list.size());
      HorizontalPoint2 horizontalPoint2 = CoarseVoxelView2.compute((kuro.neo.pathing.core.Stance)CollectionsKt.first(list), this.fn);
      list3.add(horizontalPoint2);
      int num = 1;

      for (int num2 = list.size(); num < num2; num++) {
         kuro.neo.pathing.core.Stance stance = (kuro.neo.pathing.core.Stance)list.get(num);
         List list4 = !this.matches((kuro.neo.pathing.core.Stance)list.get(num - 1)) && !this.matches(stance)
            ? null
            : Footing.sz.computeList(this.fn, horizontalPoint2, stance, stance.getIntSub() > ((kuro.neo.pathing.core.Stance)list.get(num - 1)).getIntSub() ? 1.25 : 0.6F);
         if (list4 != null && list4.size() >= 2) {
            CollectionsKt.addAll(list3, list4.subList(1, list4.size()));
            horizontalPoint2 = (HorizontalPoint2)CollectionsKt.last(list4);
         } else {
            horizontalPoint2 = CoarseVoxelView2.compute(stance, this.fn);
            list3.add(horizontalPoint2);
         }
      }

      return list3;
   }

   public final boolean matches(kuro.neo.pathing.core.Stance arg) {
      return Footing.sz.matches(this.fn, arg.getIntExtra(), arg.getIntSub(), arg.getInt());
   }

   public static final class Companion {
      public Companion() {
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }

   public static final class Last {
      @NotNull
      public final List<kuro.neo.pathing.core.Stance> fs;
      @Nullable
      public final Object ft;
      @NotNull
      public final List<HorizontalPoint2> fu;

      public Last(@NotNull List<kuro.neo.pathing.core.Stance> list, @Nullable Object object, @NotNull List<HorizontalPoint2> list2) {
         super();
         Intrinsics.checkNotNullParameter(list, "");
         Intrinsics.checkNotNullParameter(list2, "");
         this.fs = list;
         this.ft = object;
         this.fu = list2;
      }

      @NotNull
      public final List<kuro.neo.pathing.core.Stance> getList() {
         return this.fs;
      }

      @Nullable
      public final Object getObject() {
         return this.ft;
      }

      @NotNull
      public final List<HorizontalPoint2> getListAlt() {
         return this.fu;
      }
   }

   public static final class Stance extends LinkedHashMap<List<kuro.neo.pathing.core.Stance>, List<HorizontalPoint2>> {
      public Stance() {
         super(256, 0.75F, true);
      }

      @Override
      public boolean removeEldestEntry(Entry<List<kuro.neo.pathing.core.Stance>, List<HorizontalPoint2>> entry) {
         Intrinsics.checkNotNullParameter(entry, "");
         return this.size() > 4096;
      }

      public boolean matchesAlt(List<HorizontalPoint2> list) {
         return super.containsValue(list);
      }

      @Override
      public final boolean containsValue(Object object) {
         return !(object instanceof List) ? false : this.matchesAlt((List<HorizontalPoint2>)object);
      }

      public List<HorizontalPoint2> computeListAlt(List<kuro.neo.pathing.core.Stance> list) {
         return (List<HorizontalPoint2>)super.get(list);
      }

      public final List<HorizontalPoint2> computeList(Object object) {
         return !(object instanceof List) ? null : this.computeListAlt((List<kuro.neo.pathing.core.Stance>)object);
      }

      public List<HorizontalPoint2> computeList(List<kuro.neo.pathing.core.Stance> list, List<HorizontalPoint2> list2) {
         return super.getOrDefault(list, list2);
      }

      public Collection<List<HorizontalPoint2>> getCollection() {
         return super.values();
      }

      @Override
      public final Collection<List<HorizontalPoint2>> values() {
         return this.getCollection();
      }

      public int getSize() {
         return super.size();
      }

      @Override
      public final int size() {
         return this.getSize();
      }

      public boolean matches(List<kuro.neo.pathing.core.Stance> list) {
         return super.containsKey(list);
      }

      @Override
      public final boolean containsKey(Object object) {
         return !(object instanceof List) ? false : this.matches((List<kuro.neo.pathing.core.Stance>)object);
      }

      public List<HorizontalPoint2> computeList(List<kuro.neo.pathing.core.Stance> list) {
         return (List<HorizontalPoint2>)super.remove(list);
      }

      public final List<HorizontalPoint2> computeListAlt(Object object) {
         return !(object instanceof List) ? null : this.computeList((List<kuro.neo.pathing.core.Stance>)object);
      }

      public boolean matches(List<kuro.neo.pathing.core.Stance> list, List<HorizontalPoint2> list2) {
         return super.remove(list, list2);
      }

      @Override
      public final boolean remove(Object object, Object object2) {
         if (!(object instanceof List)) {
            return false;
         } else {
            return !(object2 instanceof List) ? false : this.matches((List<kuro.neo.pathing.core.Stance>)object, (List<HorizontalPoint2>)object2);
         }
      }

      public Set<List<kuro.neo.pathing.core.Stance>> getSetAlt() {
         return super.keySet();
      }

      @Override
      public final Set<List<kuro.neo.pathing.core.Stance>> keySet() {
         return this.getSetAlt();
      }

      public Set<Entry<List<kuro.neo.pathing.core.Stance>, List<HorizontalPoint2>>> getSet() {
         return super.entrySet();
      }

      @Override
      public final Set<Entry<List<kuro.neo.pathing.core.Stance>, List<HorizontalPoint2>>> entrySet() {
         return this.getSet();
      }
   }
}
