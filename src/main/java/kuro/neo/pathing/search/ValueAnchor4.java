package kuro.neo.pathing.search;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ValueAnchor4 {
   public static final int hJ = 4096;
   public static final int hK = 12;

   @NotNull
   public static final SearchTreeView compute(
      @NotNull List<ValueAnchor3> list,
      @NotNull List<Frontier.OpenEntry> list2,
      @NotNull List<Frontier.OpenEntry> list3,
      @Nullable ValueAnchor3 arg,
      @Nullable ValueAnchor3 arg2
   ) {
      Intrinsics.checkNotNullParameter(list, "");
      Intrinsics.checkNotNullParameter(list2, "");
      Intrinsics.checkNotNullParameter(list3, "");
      HashMap map = new HashMap();
      List list4 = list;
      boolean flag = false;

      for (Object obj : list4) {
         ValueAnchor3 valueAnchor3 = (ValueAnchor3)obj;
         boolean flag2 = false;
         apply(map, valueAnchor3, SearchNodeRole.hC);
      }

      list4 = list2;
      flag = false;

      for (Object obj2 : list4) {
         Frontier.OpenEntry openEntry = (Frontier.OpenEntry)obj2;
         boolean flag3 = false;
         apply(map, openEntry.get(), SearchNodeRole.hB);
      }

      list4 = list3;
      flag = false;

      for (Object obj3 : list4) {
         Frontier.OpenEntry openEntry2 = (Frontier.OpenEntry)obj3;
         boolean flag4 = false;
         apply(map, openEntry2.get(), SearchNodeRole.hA);
      }

      Set set = map.keySet();
      Intrinsics.checkNotNullExpressionValue(set, "");
      list4 = CollectionsKt.toList(set);
      flag = false;

      for (Object obj4 : list4) {
         ValueAnchor3 valueAnchor32 = (ValueAnchor3)obj4;
         boolean flag5 = false;
         applyAlt(map, valueAnchor32.getSub(), SearchNodeRole.hD);
      }

      applyAlt(map, arg, SearchNodeRole.hz);
      applyAlt(map, arg2, SearchNodeRole.hy);
      list4 = new ArrayList(map.size());
      ArrayList list5 = new ArrayList(map.size());
      Map map2 = map;
      boolean flag6 = false;

      for (Entry mapEntry : (Iterable<Entry>)map2.entrySet()) {
         Entry mapEntry2 = mapEntry;
         boolean flag7 = false;
         ValueAnchor3 valueAnchor33 = (ValueAnchor3)mapEntry2.getKey();
         SearchNodeRole searchNodeRole = (SearchNodeRole)mapEntry2.getValue();
         list4.add(new SearchTreeNode(valueAnchor33.getAlt().getVec3d(), searchNodeRole));
         ValueAnchor3 valueAnchor34 = valueAnchor33.getSub();
         if (valueAnchor34 != null) {
            ValueAnchor3 valueAnchor35 = valueAnchor34;
            if (map.containsKey(valueAnchor35)) {
               list5.add(new SearchTreeEdge(valueAnchor35.getAlt().getVec3d(), valueAnchor33.getAlt().getVec3d(), searchNodeRole, valueAnchor33.getListNext()));
            }
         }
      }

      return new SearchTreeView(list4, list5);
   }

   @NotNull
   public static final List<CandidatePath> computeList(@NotNull List<Frontier.OpenEntry> list, @Nullable ValueAnchor3 arg) {
      Intrinsics.checkNotNullParameter(list, "");
      ArrayList list4 = new ArrayList(13);

      for (Frontier.OpenEntry openEntry : list) {
         int num = list4.size();

         while (num > 0 && Double.compare(openEntry.getDouble(), ((Frontier.OpenEntry)list4.get(num - 1)).getDouble()) < 0) {
            num--;
         }

         if (num != 12) {
            list4.add(num, openEntry);
            if (list4.size() > 12) {
               list4.remove(12);
            }
         }
      }

      Set set = Collections.newSetFromMap(new IdentityHashMap());
      ValueAnchor3 valueAnchor3 = null;
      valueAnchor3 = arg;
      Iterable items = list4;
      boolean flag = false;
      Iterable items2 = items;
      ArrayList list5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
      boolean flag2 = false;

      for (Object obj : items2) {
         Frontier.OpenEntry openEntry2 = (Frontier.OpenEntry)obj;
         ArrayList list6 = list5;
         boolean flag3 = false;
         ArrayList list7 = new ArrayList();

         ValueAnchor3 valueAnchor32;
         for (valueAnchor32 = openEntry2.get(); valueAnchor32 != null; valueAnchor32 = valueAnchor32.getSub()) {
            while (valueAnchor3 != null && valueAnchor3.getInt() >= valueAnchor32.getInt()) {
               Intrinsics.checkNotNull(set);
               set.add(valueAnchor3);
               valueAnchor3 = valueAnchor3.getSub();
            }

            if (set.contains(valueAnchor32)) {
               break;
            }

            list7.add(valueAnchor32);
         }

         ArrayList list8 = new ArrayList();
         if (valueAnchor32 != null) {
            ValueAnchor3 valueAnchor33 = valueAnchor32;
            boolean flag4 = false;
            list8.add(valueAnchor33.getAlt().getVec3d());
         }

         int num2 = list7.size() + -1;
         if (0 <= num2) {
            do {
               int num3 = num2--;
               CollectionsKt.addAll(list8, ((ValueAnchor3)list7.get(num3)).getListNext());
               list8.add(((ValueAnchor3)list7.get(num3)).getAlt().getVec3d());
            } while (0 <= num2);
         }

         list6.add(new CandidatePath(list8, openEntry2 == CollectionsKt.first(list4)));
      }

      return list5;
   }

   public static final void apply(HashMap<ValueAnchor3, SearchNodeRole> hashMap, ValueAnchor3 arg, SearchNodeRole arg2) {
      SearchNodeRole searchNodeRole = (SearchNodeRole)hashMap.get(arg);
      if (searchNodeRole == null || arg2.compareTo(searchNodeRole) < 0) {
         hashMap.put(arg, arg2);
      }
   }

   public static final void applyAlt(HashMap<ValueAnchor3, SearchNodeRole> hashMap, ValueAnchor3 arg, SearchNodeRole arg2) {
      for (ValueAnchor3 valueAnchor3 = arg; valueAnchor3 != null && hashMap.size() < 4096; valueAnchor3 = valueAnchor3.getSub()) {
         if (arg2 == SearchNodeRole.hD && hashMap.containsKey(valueAnchor3)) {
            return;
         }

         apply(hashMap, valueAnchor3, arg2);
      }
   }
}
