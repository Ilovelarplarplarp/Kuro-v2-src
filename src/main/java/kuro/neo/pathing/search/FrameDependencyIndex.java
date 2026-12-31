package kuro.neo.pathing.search;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.core.VoxelPos;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class FrameDependencyIndex<K> {
   @NotNull
   public Map<K, FrameDependencyIndex.ReadWindow> au;

   public FrameDependencyIndex(@NotNull List<? extends Set<VoxelPos>> list, @NotNull Function1<? super VoxelPos, ? extends K> function1) {
      super();
      Intrinsics.checkNotNullParameter(list, "");
      Intrinsics.checkNotNullParameter(function1, "");
      Map map = MapsKt.createMapBuilder();
      Map map2 = map;
      FrameDependencyIndex frameDependencyIndex = this;
      boolean flag = false;
      Iterable items = list;
      boolean flag2 = false;
      int num = 0;

      for (Object obj : items) {
         int num2 = num++;
         if (num2 < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         Set set = (Set)obj;
         int num3 = num2;
         boolean flag3 = false;
         Iterable items2 = set;
         boolean flag4 = false;

         for (Object obj2 : items2) {
            VoxelPos voxelPos = (VoxelPos)obj2;
            boolean flag5 = false;
            Map map3 = map2;
            Object obj3 = function1.invoke(voxelPos);
            boolean flag6 = false;
            Object obj4 = map3.get(obj3);
            Object obj5;
            if (obj4 == null) {
               boolean flag7 = false;
               FrameDependencyIndex.ReadWindow readWindow = new FrameDependencyIndex.ReadWindow(num3, num3);
               map3.put(obj3, readWindow);
               obj5 = readWindow;
            } else {
               obj5 = obj4;
            }

            ((FrameDependencyIndex.ReadWindow)obj5).apply(num3);
         }
      }

      frameDependencyIndex.au = MapsKt.build(map);
   }

   @Nullable
   public final Integer computeInteger(@NotNull K object) {
      Intrinsics.checkNotNullParameter(object, "");
      FrameDependencyIndex.ReadWindow readWindow = this.au.get(object);
      return readWindow != null ? readWindow.getIntAlt() : null;
   }

   public final boolean matches(@NotNull K object, int i, int j) {
      Intrinsics.checkNotNullParameter(object, "");
      FrameDependencyIndex.ReadWindow readWindow = this.au.get(object);
      boolean flag;
      if (readWindow != null) {
         FrameDependencyIndex.ReadWindow readWindow2 = readWindow;
         boolean flag2 = false;
         flag = readWindow2.getInt() >= i && readWindow2.getIntAlt() < j;
      } else {
         flag = false;
      }

      return flag;
   }

   @NotNull
   public final Set<K> computeSet(int i, int j) {
      FrameDependencyIndex frameDependencyIndex = this;
      boolean flag = false;
      Map map = frameDependencyIndex.au;
      LinkedHashSet set = new LinkedHashSet();
      boolean flag2 = false;
      Map map2 = map;
      boolean flag3 = false;

      for (Entry mapEntry : (Iterable<Entry>)map2.entrySet()) {
         Entry mapEntry2 = mapEntry;
         boolean flag4 = false;
         Entry mapEntry3 = mapEntry2;
         boolean flag5 = false;
         Object obj = mapEntry3.getKey();
         FrameDependencyIndex.ReadWindow readWindow = (FrameDependencyIndex.ReadWindow)mapEntry3.getValue();
         Object obj2 = obj;
         boolean flag6 = false;
         FrameDependencyIndex.ReadWindow readWindow2 = readWindow;
         boolean flag7 = false;
         Object obj3 = readWindow2.getInt() >= i && readWindow2.getIntAlt() < j ? obj2 : null;
         if (obj3 != null) {
            Object obj4 = obj3;
            boolean flag8 = false;
            set.add(obj4);
         }
      }

      return set;
   }

   public final Set<K> computeSet(Function1<? super FrameDependencyIndex.ReadWindow, Boolean> function1) {
      boolean flag = false;
      Map map = this.au;
      LinkedHashSet set = new LinkedHashSet();
      boolean flag2 = false;
      Map map2 = map;
      boolean flag3 = false;

      for (Entry mapEntry : (Iterable<Entry>)map2.entrySet()) {
         Entry mapEntry2 = mapEntry;
         boolean flag4 = false;
         Entry mapEntry3 = mapEntry2;
         boolean flag5 = false;
         Object obj = mapEntry3.getKey();
         FrameDependencyIndex.ReadWindow readWindow = (FrameDependencyIndex.ReadWindow)mapEntry3.getValue();
         Object obj2 = obj;
         boolean flag6 = false;
         Object obj3 = function1.invoke(readWindow) ? obj2 : null;
         if (obj3 != null) {
            Object obj4 = obj3;
            boolean flag7 = false;
            set.add(obj4);
         }
      }

      return set;
   }

   public static final class ReadWindow {
      public final int av;
      public int aw;

      public ReadWindow(int i, int j) {
         this.av = i;
         this.aw = j;
      }

      public final int getIntAlt() {
         return this.av;
      }

      public final int getInt() {
         return this.aw;
      }

      public final void apply(int i) {
         this.aw = i;
      }
   }
}
