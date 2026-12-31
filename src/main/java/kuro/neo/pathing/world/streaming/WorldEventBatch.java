package kuro.neo.pathing.world.streaming;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.Map.Entry;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.core.CellBox;
import kuro.neo.pathing.core.PathingChunk;
import kuro.neo.pathing.core.PathingSection;
import kuro.neo.pathing.core.VoxelPos;
import org.jetbrains.annotations.NotNull;

public final class WorldEventBatch {
   public final long At;
   @NotNull
   public final Set<PathingSection> Au;
   @NotNull
   public final Set<PathingChunk> Av;
   @NotNull
   public final Set<VoxelPos> Aw;
   @NotNull
   public final Lazy Ax;
   @NotNull
   public final Lazy Ay;

   public WorldEventBatch(long l, @NotNull Set<PathingSection> set, @NotNull Set<PathingChunk> set2, @NotNull Set<VoxelPos> set3) {
      super();
      Intrinsics.checkNotNullParameter(set, "");
      Intrinsics.checkNotNullParameter(set2, "");
      Intrinsics.checkNotNullParameter(set3, "");
      this.At = l;
      this.Au = set;
      this.Av = set2;
      this.Aw = set3;
      this.Ax = LazyKt.lazy(() -> computeList(this));
      this.Ay = LazyKt.lazy(() -> computeListAlt(this));
   }

   public final long getLong() {
      return this.At;
   }

   @NotNull
   public final Set<PathingSection> getSet() {
      return this.Au;
   }

   @NotNull
   public final Set<PathingChunk> getSetAlt() {
      return this.Av;
   }

   @NotNull
   public final Set<VoxelPos> getSetNext() {
      return this.Aw;
   }

   public final boolean check() {
      return this.Au.isEmpty() && this.Av.isEmpty() && this.Aw.isEmpty();
   }

   @NotNull
   public final List<CellBox> getList() {
      Lazy lazy2 = this.Ax;
      return (List<CellBox>)lazy2.getValue();
   }

   @NotNull
   public final List<CellBox> getListAlt() {
      Lazy lazy2 = this.Ay;
      return (List<CellBox>)lazy2.getValue();
   }

   public static final List computeList(WorldEventBatch arg) {
      Iterable items = arg.Av;
      CellBox.Companion companion = CellBox.REF;
      boolean flag = false;
      Iterable items2 = items;
      ArrayList list = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
      boolean flag2 = false;

      for (Object obj : items2) {
         PathingChunk pathingChunk = (PathingChunk)obj;
         ArrayList list2 = list;
         boolean flag3 = false;
         list2.add(companion.compute(pathingChunk));
      }

      ArrayList list3 = list;
      items = arg.Aw;
      Collection coll = list3;
      boolean flag4 = false;
      Iterable items3 = items;
      ArrayList var4List = new ArrayList();
      boolean flag5 = false;

      for (Object obj2 : items3) {
         VoxelPos voxelPos = (VoxelPos)obj2;
         boolean flag6 = false;
         if (!arg.Av.contains(PathingChunk.REF.compute(voxelPos))) {
            var4List.add(obj2);
         }
      }

      items = var4List;
      PathingSection.Companion companion2 = PathingSection.REF;
      coll = coll;
      flag = false;
      items2 = items;
      Map map = new LinkedHashMap();
      flag2 = false;

      for (Object obj3 : items2) {
         VoxelPos voxelPos2 = (VoxelPos)obj3;
         boolean flag7 = false;
         PathingSection pathingSection = companion2.compute(voxelPos2);
         Map map2 = map;
         PathingSection pathingSection2 = pathingSection;
         boolean flag8 = false;
         Object obj4 = map2.get(pathingSection2);
         if (obj4 == null) {
            boolean flag9 = false;
            ArrayList list4 = new ArrayList();
            map2.put(pathingSection2, list4);
            list3 = list4;
         } else {
            list3 = (ArrayList)obj4;
         }

         List list5 = list3;
         list5.add(obj3);
      }

      items = map.values();
      companion = CellBox.REF;
      coll = coll;
      flag = false;
      items2 = items;
      list = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
      flag2 = false;

      for (Object obj5 : items2) {
         Collection coll2 = (Collection)obj5;
         ArrayList list6 = list;
         boolean flag10 = false;
         list6.add(companion.compute(coll2));
      }

      return CollectionsKt.plus(coll, list);
   }

   public static final List computeListAlt(WorldEventBatch arg) {
      Iterable items = arg.Au;
      boolean flag = false;
      Iterable items2 = items;
      ArrayList list = new ArrayList();
      boolean flag2 = false;

      for (Object obj : items2) {
         PathingSection pathingSection = (PathingSection)obj;
         boolean flag3 = false;
         if (!arg.Av.contains(new PathingChunk(pathingSection.getIntMain(), pathingSection.getIntNext()))) {
            list.add(obj);
         }
      }

      items = list;
      flag = false;
      items2 = items;
      Map map = new LinkedHashMap();
      flag2 = false;

      for (Object obj2 : items2) {
         PathingSection pathingSection2 = (PathingSection)obj2;
         boolean flag4 = false;
         PathingChunk pathingChunk = new PathingChunk(pathingSection2.getIntMain(), pathingSection2.getIntNext());
         Map map2 = map;
         PathingChunk pathingChunk2 = pathingChunk;
         boolean flag5 = false;
         Object obj3 = map2.get(pathingChunk2);
         Object obj4;
         if (obj3 == null) {
            boolean flag6 = false;
            ArrayList list2 = new ArrayList();
            map2.put(pathingChunk2, list2);
            obj4 = list2;
         } else {
            obj4 = obj3;
         }

         List list3 = (List)obj4;
         list3.add(obj2);
      }

      Map map3 = map;
      flag = false;
      Map map4 = map3;
      list = new ArrayList(map3.size());
      flag2 = false;

      for (Entry mapEntry : (Iterable<Entry>)map4.entrySet()) {
         Entry mapEntry2 = mapEntry;
         ArrayList list4 = list;
         boolean flag7 = false;
         PathingChunk pathingChunk3 = (PathingChunk)mapEntry2.getKey();
         List list5 = (List)mapEntry2.getValue();
         Iterable items3 = list5;
         PathingChunk pathingChunk4 = pathingChunk3;
         CellBox.Companion companion = CellBox.REF;
         Iterator iter = items3.iterator();
         if (!iter.hasNext()) {
            throw new NoSuchElementException();
         }

         PathingSection pathingSection3 = (PathingSection)iter.next();
         int num = 0;
         int num2 = pathingSection3.getInt();

         while (iter.hasNext()) {
            PathingSection pathingSection4 = (PathingSection)iter.next();
            boolean flag8 = false;
            num = pathingSection4.getInt();
            if (num2 > num) {
               num2 = num;
            }
         }

         int num3 = num2;
         items3 = list5;
         num3 = num3;
         pathingChunk4 = pathingChunk4;
         companion = companion;
         iter = items3.iterator();
         if (!iter.hasNext()) {
            throw new NoSuchElementException();
         }

         pathingSection3 = (PathingSection)iter.next();
         int num4 = 0;
         int num5 = pathingSection3.getInt();

         while (iter.hasNext()) {
            PathingSection pathingSection5 = (PathingSection)iter.next();
            boolean flag9 = false;
            num4 = pathingSection5.getInt();
            if (num5 < num4) {
               num5 = num4;
            }
         }

         int num6 = num5;
         list4.add(companion.compute(pathingChunk4, num3, num6));
      }

      return list;
   }
}
