package kuro.neo.pathing.find;

import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.compat.NeoCompat;
import kuro.neo.pathing.world.snapshot.HazardRules;
import kuro.neo.pathing.world.snapshot.ImmutableSnapshotSection;
import kuro.neo.pathing.world.store.BaritoneCache;
import kuro.neo.pathing.world.store.RememberedRegion;
import kuro.neo.pathing.world.store.StoredTerrain;
import kuro.neo.pathing.world.store.TerrainStore;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.world.BlockView;
import net.minecraft.world.EmptyBlockView;
import net.minecraft.world.chunk.PalettedContainer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class CachedBlocks {
   @NotNull
   public static final CachedBlocks.Companion REF = new CachedBlocks.Companion();
   @Nullable
   public final Path path;
   @Nullable
   public final BaritoneCache ref;
   @NotNull
   public final LongOpenHashSet longOpenHashSet;
   public final int count;
   public final int countAlt;
   @NotNull
   public Set<Long> set;
   @NotNull
   public final HashMap<Long, LongOpenHashSet> map;
   @NotNull
   public final LinkedHashMap<Long, Map<Long, TerrainStore.StoredSection>> mapAlt;
   @NotNull
   public final LinkedHashMap<Long, PalettedContainer<BlockState>> mapNext;
   @NotNull
   public final LinkedHashMap<Long, RememberedRegion> mapMain;
   @NotNull
   public final Function3<Integer, Integer, Integer, Boolean> function3;
   @Deprecated
   public static final int COUNT = 512;
   @Deprecated
   public static final int COUNTAlt = 32;
   @Deprecated
   public static final int COUNTNext = 1024;
   @Deprecated
   public static final int COUNTMain = 2;
   @Deprecated
   public static final int COUNTSub = 4;
   @Deprecated
   public static final int COUNTExtra = 8;

   public CachedBlocks(@Nullable Path path, @Nullable BaritoneCache arg, @NotNull LongOpenHashSet longOpenHashSet, int i, int j) {
      super();
      Intrinsics.checkNotNullParameter(longOpenHashSet, "");
      this.path = path;
      this.ref = arg;
      this.longOpenHashSet = longOpenHashSet;
      this.count = i;
      this.countAlt = j;
      CachedBlocks cachedBlocks = this;
      HashSet set2;
      if (this.path != null) {
         Path filePath = this.path;
         CachedBlocks cachedBlocks2 = this;
         boolean flag2 = false;
         set2 = CollectionsKt.toHashSet(TerrainStore.yt.computeList(filePath));
         cachedBlocks = cachedBlocks2;
      } else {
         set2 = null;
      }

      set2 = set2;
      if (set2 == null) {
         set2 = new HashSet<>();
      }

      cachedBlocks.set = set2;
      this.map = new HashMap<>();
      this.mapAlt = REF.computeLinkedHashMap(32);
      this.mapNext = REF.computeLinkedHashMap(1024);
      this.mapMain = REF.computeLinkedHashMap(2);
      this.function3 = (x, y, z) -> this.matches(x, y, z);
   }

   public final void apply(@NotNull BlockQuery arg, @NotNull NearestBlocks arg2, @NotNull Function0<Boolean> function0) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(function0, "");
      short shortVal = 128;
      ArrayList list = new ArrayList();
      Iterator iter = this.set.iterator();

      while (iter.hasNext()) {
         long longVal2 = ((Number)iter.next()).longValue();
         int num = ChunkSectionPos.unpackX(longVal2) * shortVal;
         int num2 = ChunkSectionPos.unpackZ(longVal2) * shortVal;
         list.add(new CachedBlocks.Area(true, longVal2, arg2.computeDouble(num, this.count, num2, num + shortVal - 1, this.countAlt, num2 + shortVal - 1)));
      }

      List list2 = this.ref != null ? this.ref.getList() : null;
      if (list2 == null) {
         list2 = CollectionsKt.emptyList();
      }

      iter = list2.iterator();

      while (iter.hasNext()) {
         long longVal3 = ((Number)iter.next()).longValue();
         int num3 = ChunkSectionPos.unpackX(longVal3) * 512;
         int num4 = ChunkSectionPos.unpackZ(longVal3) * 512;
         list.add(new CachedBlocks.Area(false, longVal3, arg2.computeDouble(num3, this.count, num4, num3 + 512 - 1, this.countAlt, num4 + 512 - 1)));
      }

      List list3 = list;
      boolean flag2 = false;
      if (list3.size() > 1) {
         CollectionsKt.sortWith(list3, new CachedBlocks$Part2());
      }

      ExecutorService executorService = Executors.newFixedThreadPool(4, CachedBlocks::computeThread);

      try {
         ArrayDeque arrayDeque = new ArrayDeque();
         int num5 = 0;

         while (true) {
            while (arrayDeque.size() < 8 && num5 < list.size()) {
               Object obj = list.get(num5++);
               Intrinsics.checkNotNullExpressionValue(obj, "");
               CachedBlocks.Area area = (CachedBlocks.Area)obj;
               Path filePath = this.path;
               ((Collection)arrayDeque)
                  .add(
                     TuplesKt.to(
                        area, area.check() && filePath != null && !this.mapAlt.containsKey(area.getLong()) ? executorService.submit(() -> computeMap(this, filePath, area)) : null
                     )
                  );
            }

            Pair pair = (Pair)arrayDeque.removeFirstOrNull();
            if (pair == null) {
               break;
            }

            Pair pair2 = pair;
            CachedBlocks.Area area2 = (CachedBlocks.Area)pair2.component1();
            Future future = (Future)pair2.component2();
            if ((Boolean)function0.invoke() || area2.getDouble() >= arg2.getDouble()) {
               break;
            }

            if (!area2.check()) {
               this.applyAlt(area2.getLong(), arg, arg2);
            } else {
               if (future != null) {
                  Map map2;
                  try {
                     map2 = (Map)future.get();
                  } catch (InterruptedException ie) {
                     Thread.currentThread().interrupt();
                     throw new RuntimeException(ie);
                  } catch (java.util.concurrent.ExecutionException ee) {
                     throw new RuntimeException(ee.getCause() != null ? ee.getCause() : ee);
                  }
                  if (map2 != null) {
                     Map map3 = map2;
                     boolean flag3 = false;
                     this.apply(area2.getLong(), map3);
                  }
               }

               this.apply(area2.getLong(), arg, arg2);
            }
         }
      } finally {
         executorService.shutdownNow();
      }
   }

   @Nullable
   public final ImmutableSnapshotSection compute(long l, @NotNull HazardRules arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      if (this.matches(l)) {
         PalettedContainer palettedContainer = this.computePalettedContainer(l);
         if (palettedContainer == null) {
            return null;
         }

         PalettedContainer palettedContainer2 = palettedContainer;
         Long2ObjectOpenHashMap long2ObjectOpenHashMap = new Long2ObjectOpenHashMap();
         Long2ObjectOpenHashMap long2ObjectOpenHashMap2 = long2ObjectOpenHashMap;
         boolean flag2 = false;
         long2ObjectOpenHashMap2.put(l, palettedContainer2);
         int num = this.countAlt;
         int num2 = this.count;
         Long2ObjectOpenHashMap long2ObjectOpenHashMap3 = long2ObjectOpenHashMap;
         StoredTerrain storedTerrain = new StoredTerrain(long2ObjectOpenHashMap3, num2, num);
         return storedTerrain.computeMap(arg).get(l);
      } else {
         return this.ref != null ? this.ref.compute(l) : null;
      }
   }

   public final void apply(long l, BlockQuery arg, NearestBlocks arg2) {
      for (Entry mapEntry : this.computeMap(l).entrySet()) {
         long longVal2 = ((Number)mapEntry.getKey()).longValue();
         TerrainStore.StoredSection storedSection = (TerrainStore.StoredSection)mapEntry.getValue();
         if (!this.longOpenHashSet.contains(NeoCompat.computeLong(ChunkSectionPos.unpackX(longVal2), ChunkSectionPos.unpackZ(longVal2))) && this.matches(arg2, longVal2)) {
            List list = storedSection.getList();
            boolean flag2 = false;
            boolean flag3;
            if (list instanceof Collection && ((Collection)list).isEmpty()) {
               flag3 = true;
            } else {
               Iterator iter = list.iterator();

               while (true) {
                  if (!iter.hasNext()) {
                     flag3 = true;
                     break;
                  }

                  Object obj = iter.next();
                  String str = (String)obj;
                  boolean flag4 = false;
                  if (arg.matches(str)) {
                     flag3 = false;
                     break;
                  }
               }
            }

            if (!flag3) {
               PalettedContainer palettedContainer = this.computePalettedContainer(longVal2);
               if (palettedContainer != null) {
                  arg2.apply(longVal2, palettedContainer, arg, BlockSource.REFAlt, this.function3);
               }
            }
         }
      }
   }

   public final void applyAlt(long l, BlockQuery arg, NearestBlocks arg2) {
      RememberedRegion rememberedRegion = this.compute(l);
      if (rememberedRegion != null) {
         RememberedRegion rememberedRegion2 = rememberedRegion;
         RememberedRegion rememberedRegion3 = rememberedRegion2;
         boolean flag2 = false;

         for (int num = 0; num < 1024; num++) {
            RememberedRegion.Chunk chunk2 = rememberedRegion3.compute(num);
            if (chunk2 != null) {
               RememberedRegion.Chunk chunk3 = chunk2;
               int num2 = (rememberedRegion3.getInt() << 5) + (num >>> 5);
               int num3 = (rememberedRegion3.getIntAlt() << 5) + (num & 31);
               RememberedRegion.Chunk chunk4 = chunk3;
               int num4 = num3;
               int num5 = num2;
               boolean flag3 = false;
               if (!this.longOpenHashSet.contains(NeoCompat.computeLong(num5, num4))) {
                  int num6 = num5 << 4;
                  int num7 = num4 << 4;
                  if (!(arg2.computeDouble(num6, this.count, num7, num6 + 15, this.countAlt, num7 + 15) >= arg2.getDouble())) {
                     for (Entry mapEntry : chunk4.getMap().entrySet()) {
                        String str = (String)mapEntry.getKey();
                        int[] numArr = (int[])mapEntry.getValue();
                        if (arg.matches(str)) {
                           int num8 = 0;

                           for (int num9 = numArr.length; num8 < num9; num8++) {
                              int num10 = numArr[num8];
                              int num11 = rememberedRegion2.computeInt(num10);
                              if (!this.matches(ChunkSectionPos.asLong(num5, num11 >> 4, num4))) {
                                 arg2.apply(
                                    num6 + RememberedRegion.xX.computeIntAlt(num10),
                                    num11,
                                    num7 + RememberedRegion.xX.computeInt(num10),
                                    BlockSource.REFNext,
                                    this.function3
                                 );
                              }
                           }
                        }
                     }

                     int num12 = 0;

                     for (int num13 = chunk4.get().length; num12 < num13; num12++) {
                        if (arg.matches(chunk4.get()[num12])) {
                           int num14 = num12 & 15;
                           int num15 = num12 >>> 4;
                           Integer numObj = rememberedRegion2.computeInteger(chunk4, num14, num15);
                           if (numObj != null) {
                              int num16 = numObj;
                              if (!this.matches(ChunkSectionPos.asLong(num5, num16 >> 4, num4))) {
                                 arg2.apply(num6 + num14, num16, num7 + num15, BlockSource.REFNext, this.function3);
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public final boolean matches(int i, int j, int k) {
      if (j >= this.count && j <= this.countAlt) {
         long longVal2 = ChunkSectionPos.asLong(i >> 4, j >> 4, k >> 4);
         if (!this.matches(longVal2)) {
            RememberedRegion rememberedRegion = this.compute(ChunkSectionPos.asLong(i >> 9, 0, k >> 9));
            if (rememberedRegion != null) {
               RememberedRegion.Chunk chunk2 = rememberedRegion.compute(i >> 4, k >> 4);
               if (chunk2 != null) {
                  RememberedRegion.Chunk chunk3 = chunk2;
                  return chunk3.computeInt(i & 15, j - this.count, k & 15) != 3;
               }
            }

            return true;
         } else {
            PalettedContainer palettedContainer = this.computePalettedContainer(longVal2);
            if (palettedContainer != null) {
               BlockState state = (BlockState)palettedContainer.get(i & 15, j & 15, k & 15);
               if (state != null) {
                  BlockState state2 = state;
                  boolean flag2 = false;
                  return !state2.isFullCube((BlockView)EmptyBlockView.INSTANCE, BlockPos.ORIGIN);
               }
            }

            return true;
         }
      } else {
         return true;
      }
   }

   public final RememberedRegion compute(long l) {
      RememberedRegion rememberedRegion;
      if (this.ref == null) {
         rememberedRegion = null;
      } else {
         Map map2 = this.mapMain;
         Long longObj = l;
         boolean flag2 = false;
         Object obj = map2.get(longObj);
         if (obj == null) {
            boolean flag3 = false;
            RememberedRegion rememberedRegion2 = this.ref.computeNext(ChunkSectionPos.unpackX(l), ChunkSectionPos.unpackZ(l));
            map2.put(longObj, rememberedRegion2);
            rememberedRegion = rememberedRegion2;
         } else {
            rememberedRegion = (RememberedRegion)obj;
         }

         rememberedRegion = rememberedRegion;
      }

      return rememberedRegion;
   }

   public final void apply(long l, Map<Long, TerrainStore.StoredSection> map) {
      this.mapAlt.put(l, map);
      this.map.put(l, new LongOpenHashSet(map.keySet()));
   }

   public final Map<Long, TerrainStore.StoredSection> computeMap(long l) {
      Map map2 = this.mapAlt.get(l);
      if (map2 == null) {
         if (this.path != null) {
            Path filePath = this.path;
            boolean flag2 = false;
            map2 = this.computeMap(filePath, l);
         } else {
            map2 = null;
         }

         if (map2 == null) {
            map2 = MapsKt.emptyMap();
         }

         Map map3 = map2;
         Map map4 = map3;
         boolean flag3 = false;
         this.apply(l, map4);
         map2 = map3;
      }

      return map2;
   }

   public final Map<Long, TerrainStore.StoredSection> computeMap(Path path, long l) {
      CachedBlocks cachedBlocks = this;

      Object obj;
      try {
         obj = cachedBlocks;
         boolean flag2 = false;
         obj = (Map)(TerrainStore.yt.computeMap(path, l));
      } catch (Throwable err) {
         obj = (Map)(ResultKt.createFailure(err));
      }

      Object obj2 = obj;
      obj = MapsKt.emptyMap();
      return (Map<Long, TerrainStore.StoredSection>)(((obj2) instanceof kotlin.Result.Failure) ? obj : obj2);
   }

   public final boolean matches(long l) {
      long longVal2 = TerrainStore.yt.computeLong(l);
      if (!this.set.contains(longVal2)) {
         return false;
      }

      LongOpenHashSet longOpenHashSet2 = this.map.get(longVal2);
      if (longOpenHashSet2 == null) {
         Map map2 = this.computeMap(longVal2);
         boolean flag2 = false;
         longOpenHashSet2 = (LongOpenHashSet)MapsKt.getValue(this.map, longVal2);
      }

      LongOpenHashSet longOpenHashSet3 = longOpenHashSet2;
      return longOpenHashSet3.contains(l);
   }

   public final PalettedContainer<BlockState> computePalettedContainer(long l) {
      PalettedContainer palettedContainer = this.mapNext.get(l);
      if (palettedContainer != null) {
         PalettedContainer palettedContainer2 = palettedContainer;
         boolean flag2 = false;
         return palettedContainer2;
      }

      TerrainStore.StoredSection storedSection = this.computeMap(TerrainStore.yt.computeLong(l)).get(l);
      if (storedSection == null) {
         return null;
      }

      TerrainStore.StoredSection storedSection2 = storedSection;
      CachedBlocks cachedBlocks = this;

      Object obj;
      try {
         obj = cachedBlocks;
         boolean flag3 = false;
         obj = (storedSection2.getPalettedContainer());
      } catch (Throwable err) {
         obj = (ResultKt.createFailure(err));
      }

      PalettedContainer palettedContainer3 = (PalettedContainer)obj;
      PalettedContainer palettedContainer4 = (((Object)palettedContainer3) instanceof kotlin.Result.Failure) ? null : (PalettedContainer)palettedContainer3;
      PalettedContainer palettedContainer5;
      if (palettedContainer4 != null) {
         palettedContainer3 = palettedContainer4;
         obj = palettedContainer3;
         boolean flag4 = false;
         this.mapNext.put(l, (PalettedContainer<BlockState>)obj);
         palettedContainer5 = palettedContainer3;
      } else {
         palettedContainer5 = null;
      }

      return palettedContainer5;
   }

   public final boolean matches(NearestBlocks arg, long l) {
      int num = ChunkSectionPos.unpackX(l) << 4;
      int num2 = ChunkSectionPos.unpackY(l) << 4;
      int num3 = ChunkSectionPos.unpackZ(l) << 4;
      return arg.computeDouble(num, num2, num3, num + 15, num2 + 15, num3 + 15) < arg.getDouble();
   }

   public static final Thread computeThread(Runnable runnable) {
      Thread thread = new Thread(runnable, "NeoPathfinder-BlockFinder");
      Thread thread2 = thread;
      boolean flag2 = false;
      thread2.setDaemon(true);
      thread2.setPriority(1);
      return thread;
   }

   public static final Map computeMap(CachedBlocks arg, Path path, CachedBlocks.Area arg2) {
      return arg.computeMap(path, arg2.getLong());
   }

   public static final class Area {
      public final boolean flag;
      public final long longVal;
      public final double value;

      public Area(boolean bl, long l, double d) {
         this.flag = bl;
         this.longVal = l;
         this.value = d;
      }

      public final boolean check() {
         return this.flag;
      }

      public final long getLong() {
         return this.longVal;
      }

      public final double getDouble() {
         return this.value;
      }
   }

   public static final class Companion {
      public Companion() {
      }

      @NotNull
      public final <K, V> LinkedHashMap<K, V> computeLinkedHashMap(int i) {
         return new CachedBlocks.Companion.Part(i);
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }

      public static final class Part<K, V> extends LinkedHashMap<K, V> {
         private final int count;

         public Part(int i) {
            super(16, 0.75F, true);
            this.count = i;
         }

         @Override
         public boolean removeEldestEntry(Entry<K, V> entry) {
            Intrinsics.checkNotNullParameter(entry, "");
            return this.size() > this.count;
         }

         public Collection<V> getCollection() {
            return super.values();
         }

         @Override
         public final Collection<V> values() {
            return this.getCollection();
         }

         public int getSize() {
            return super.size();
         }

         @Override
         public final int size() {
            return this.getSize();
         }

         public Set<K> getSet() {
            return super.keySet();
         }

         @Override
         public final Set<K> keySet() {
            return this.getSet();
         }

         public Set<Entry<K, V>> getSetAlt() {
            return super.entrySet();
         }

         @Override
         public final Set<Entry<K, V>> entrySet() {
            return this.getSetAlt();
         }
      }
   }
}
