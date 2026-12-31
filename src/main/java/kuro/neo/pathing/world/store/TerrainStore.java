package kuro.neo.pathing.world.store;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DynamicOps;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.stream.Stream;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtHelper;
import net.minecraft.nbt.NbtIo;
import net.minecraft.nbt.NbtList;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.NbtSizeTracker;
import net.minecraft.util.collection.IndexedIterable;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.world.chunk.PaletteProvider;
import net.minecraft.world.chunk.PalettedContainer;
import org.jetbrains.annotations.NotNull;

public final class TerrainStore implements AutoCloseable {
   @NotNull
   public static final TerrainStore.Companion yt = new TerrainStore.Companion();
   @NotNull
   public final Path yu;
   @NotNull
   public ScheduledThreadPoolExecutor yv;
   @NotNull
   public final TerrainStore.Tile yw;
   public long yx;
   public boolean yy;
   public static final int yz = 3;
   public static final int yA = 32;
   public static final long yB = 10L;
   @NotNull
   public static final Lazy<Codec<PalettedContainer<BlockState>>> yC = LazyKt.lazy(TerrainStore::getCodec);
   @NotNull
   public static final Regex yD = new Regex("t\\.(-?\\d+)\\.(-?\\d+)\\.dat");

   public TerrainStore(@NotNull Path path) {
      super();
      Intrinsics.checkNotNullParameter(path, "");
      this.yu = path;
      ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, TerrainStore::computeThread);
      ScheduledThreadPoolExecutor scheduledThreadPoolExecutor2 = scheduledThreadPoolExecutor;
      TerrainStore terrainStore = this;
      boolean flag2 = false;
      scheduledThreadPoolExecutor2.setExecuteExistingDelayedTasksAfterShutdownPolicy(false);
      terrainStore.yv = scheduledThreadPoolExecutor;
      this.yw = new TerrainStore.Tile(this);
      this.yx = System.currentTimeMillis();
   }

   @NotNull
   public final Path getPath() {
      return this.yu;
   }

   public final void apply(long l, @NotNull PalettedContainer<BlockState> palettedContainer, long m) {
      Intrinsics.checkNotNullParameter(palettedContainer, "");
      if (!this.yv.isShutdown()) {
         this.yv.execute(() -> apply(this));
      }
   }

   public final void apply(long l) {
      try {
         this.yv.submit(() -> apply(this)).get();
      } catch (InterruptedException ie) {
         Thread.currentThread().interrupt();
         throw new RuntimeException(ie);
      } catch (java.util.concurrent.ExecutionException ee) {
         throw new RuntimeException(ee.getCause() != null ? ee.getCause() : ee);
      }
   }

   public final void updateAlt() {
      if (!this.yv.isShutdown()) {
         try {
            this.yv.submit(() -> applyAlt(this)).get();
         } catch (InterruptedException ie) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(ie);
         } catch (java.util.concurrent.ExecutionException ee) {
            throw new RuntimeException(ee.getCause() != null ? ee.getCause() : ee);
         }
      }
   }

   @Override
   public void close() {
      if (!this.yv.isShutdown()) {
         this.yv.execute(() -> apply(this));
         this.yv.shutdown();
      }
   }

   public final void applyAlt(long l, PalettedContainer<BlockState> palettedContainer, long m) {
      long longVal = yt.computeLongAlt(l);
      Map map = this.yw;
      Long longObj = longVal;
      boolean flag2 = false;
      Object obj = map.get(longObj);
      Object obj2;
      if (obj == null) {
         boolean flag3 = false;
         TerrainStore.Tile2 tile2 = yt.compute(yt.computePath(this.yu, longVal));
         map.put(longObj, tile2);
         obj2 = tile2;
      } else {
         obj2 = obj;
      }

      TerrainStore.Tile2 tile22 = (TerrainStore.Tile2)obj2;
      if (tile22.matches(l, yt.computeNbtCompound(palettedContainer), m, this.yx) && !this.yy) {
         this.yy = true;
         this.yv.schedule(() -> applyNext(this), 10L, TimeUnit.SECONDS);
      }
   }

   public final void update() {
      this.yy = false;

      for (Entry mapEntry : this.yw.entrySet()) {
         long longVal = ((Number)mapEntry.getKey()).longValue();
         TerrainStore.Tile2 tile2 = (TerrainStore.Tile2)mapEntry.getValue();
         this.apply(longVal, tile2);
      }
   }

   public final void apply(long l, TerrainStore.Tile2 arg) {
      if (arg.check()) {
         try {
            Path filePath = yt.computePath(this.yu, l);
            Files.createDirectories(this.yu);
            Path filePath2 = filePath.resolveSibling(filePath.getFileName() + ".tmp");
            NbtIo.writeCompressed(arg.getNbtCompound(), filePath2);
            CopyOption[] copyOptionArr = new CopyOption[]{StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE};
            Files.move(filePath2, filePath, copyOptionArr);
            arg.apply(false);
         } catch (java.io.IOException ioe) {
            throw new java.io.UncheckedIOException(ioe);
         }
      }
   }

   public static final Thread computeThread(Runnable runnable) {
      Thread thread = new Thread(runnable, "NeoPathfinder-TerrainStore");
      Thread thread2 = thread;
      boolean flag2 = false;
      thread2.setDaemon(true);
      thread2.setPriority(1);
      return thread;
   }

   public static final void apply(TerrainStore arg, long l, PalettedContainer palettedContainer, long m) {
      arg.applyAlt(l, palettedContainer, m);
   }

   public static final void apply(TerrainStore arg, long l) {
      arg.yx = Math.max(arg.yx, l);
      arg.update();
   }

   public static final void applyAlt(TerrainStore arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      arg.update();
   }

   public static final void apply(TerrainStore arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      arg.update();
   }

   public static final void applyNext(TerrainStore arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      arg.update();
   }

   public static final Codec getCodec() {
      return PalettedContainer.createPalettedContainerCodec(
         BlockState.CODEC, PaletteProvider.forBlockStates((IndexedIterable)Block.STATE_IDS), Blocks.AIR.getDefaultState()
      );
   }

   public static final class Companion {
      public Companion() {
      }

      public final Codec<PalettedContainer<BlockState>> getCodec() {
         Lazy lazy2 = TerrainStore.yC;
         return (Codec<PalettedContainer<BlockState>>)lazy2.getValue();
      }

      @NotNull
      public final Map<Long, PalettedContainer<BlockState>> computeMap(@NotNull Path path, @NotNull long[] ls, long l) {
         Intrinsics.checkNotNullParameter(path, "");
         Intrinsics.checkNotNullParameter(ls, "");
         HashMap map = new HashMap();
         long[] longValArr = ls;
         boolean flag2 = false;
         long[] longValArr2 = longValArr;
         Map map2 = new LinkedHashMap();
         boolean flag3 = false;
         int num = 0;

         for (int num2 = longValArr2.length; num < num2; num++) {
            long longVal = longValArr2[num];
            long longVal2 = longVal;
            boolean flag4 = false;
            Long longObj = this.computeLongAlt(longVal2);
            Map map3 = map2;
            Long longObj2 = longObj;
            boolean flag5 = false;
            Object obj = map3.get(longObj2);
            Object obj2;
            if (obj == null) {
               boolean flag6 = false;
               List list2 = new ArrayList();
               map3.put(longObj2, list2);
               obj2 = list2;
            } else {
               obj2 = obj;
            }

            List list3 = (List)obj2;
            list3.add(longVal);
         }

         for (Entry mapEntry : (Iterable<Entry>)map2.entrySet()) {
            long longVal3 = ((Number)mapEntry.getKey()).longValue();
            List list4 = (List)mapEntry.getValue();
            TerrainStore.Tile2 tile2 = this.compute(this.computePath(path, longVal3));
            Iterator iter = list4.iterator();

            while (iter.hasNext()) {
               long longVal4 = ((Number)iter.next()).longValue();
               List list5 = (List)tile2.getLong2ObjectOpenHashMap().get(longVal4);
               if (list5 != null) {
                  List list6 = list5;
                  boolean flag7 = false;
                  ListIterator listIterator2 = list6.listIterator(list6.size());

                  Object obj3 = null;
                  label43: {
                     while (listIterator2.hasPrevious()) {
                        Object obj4 = listIterator2.previous();
                        TerrainStore.Version version = (TerrainStore.Version)obj4;
                        boolean flag8 = false;
                        if (version.getLong() <= l) {
                           obj3 = obj4;
                           break label43;
                        }
                     }

                     obj3 = null;
                  }

                  TerrainStore.Version version2 = (TerrainStore.Version)obj3;
                  if ((TerrainStore.Version)obj3 != null) {
                     TerrainStore.Version version3 = version2;
                     map.put(longVal4, this.getCodec().parse((DynamicOps)NbtOps.INSTANCE, version3.getNbtCompound()).getOrThrow());
                  }
               }
            }
         }

         return map;
      }

      @NotNull
      public final List<Long> computeList(@NotNull Path path) {
         Intrinsics.checkNotNullParameter(path, "");
         if (!Files.isDirectory(path)) {
            return CollectionsKt.emptyList();
         }

         Stream<Path> stream2;
         try {
            stream2 = Files.list(path);
         } catch (java.io.IOException ioe) {
            throw new java.io.UncheckedIOException(ioe);
         }
         Throwable err = null;

         try {
            Stream stream3 = (Stream)stream2;
            boolean map = false;
            List obj2 = stream3.toList();
            Intrinsics.checkNotNullExpressionValue(obj2, "");
            Iterable items = obj2;
            boolean longValArr = false;
            Iterable flag2 = items;
            ArrayList longValArr2 = new ArrayList();
            boolean map2 = false;
            Iterable flag3 = flag2;
            boolean num = false;

            for (Object longVal : flag3) {
               Object version3 = longVal;
               boolean longVal2 = false;
               Path filePath = (Path)version3;
               boolean flag4 = false;
               MatchResult obj4 = TerrainStore.yD.matchEntire(filePath.getFileName().toString());
               if (obj4 != null) {
                  MatchResult longObj = obj4;
                  boolean map3 = false;
                  longValArr2.add(longObj);
               }
            }

            items = longValArr2;
            longValArr = false;
            flag2 = items;
            longValArr2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
            map2 = false;

            for (Object list6 : flag2) {
               MatchResult flag7 = (MatchResult)list6;
               ArrayList longObj2 = longValArr2;
               boolean listIterator2 = false;
               longObj2.add(
                  ChunkSectionPos.asLong(Integer.parseInt((String)flag7.getGroupValues().get(1)), 0, Integer.parseInt((String)flag7.getGroupValues().get(2)))
               );
            }

            return longValArr2;
         } catch (Throwable flag6) {
            err = flag6;
            throw flag6;
         } finally {
            AutoCloseableKt.closeFinally(stream2, err);
         }
      }

      @NotNull
      public final Map<Long, TerrainStore.StoredSection> computeMap(@NotNull Path path, long l) {
         Intrinsics.checkNotNullParameter(path, "");
         TerrainStore.Tile2 stream3 = this.compute(this.computePath(path, l));
         HashMap map = new HashMap(stream3.getLong2ObjectOpenHashMap().size());

         for (Entry longValArr : (Iterable<Entry>)((Map)stream3.getLong2ObjectOpenHashMap()).entrySet()) {
            Long flag2 = (Long)longValArr.getKey();
            List longValArr2 = (List)longValArr.getValue();
            Intrinsics.checkNotNull(longValArr2);
            TerrainStore.Version obj2 = (TerrainStore.Version)CollectionsKt.lastOrNull(longValArr2);
            if (obj2 != null) {
               TerrainStore.Version map2 = obj2;
               boolean flag3 = false;
               map.put(flag2, new TerrainStore.StoredSection(map2.getNbtCompound()));
            }
         }

         return map;
      }

      public final long computeLong(long l) {
         return this.computeLongAlt(l);
      }

      public final NbtCompound computeNbtCompound(PalettedContainer<BlockState> palettedContainer) {
         Object obj2 = this.getCodec().encodeStart((DynamicOps)NbtOps.INSTANCE, palettedContainer).getOrThrow();
         Intrinsics.checkNotNull(obj2);
         return (NbtCompound)obj2;
      }

      public final TerrainStore.Tile2 compute(Path path) {
         Long2ObjectOpenHashMap stream2 = new Long2ObjectOpenHashMap();
         if (Files.exists(path)) {
            Iterator<NbtElement> obj2;
            try {
               obj2 = NbtIo.readCompressed(path, NbtSizeTracker.ofUnlimitedBytes()).getListOrEmpty("sections").iterator();
            } catch (java.io.IOException ioe) {
               throw new java.io.UncheckedIOException(ioe);
            }
            Intrinsics.checkNotNullExpressionValue(obj2, "");
            Iterator err = obj2;

            while (err.hasNext()) {
               NbtElement stream3 = (NbtElement)err.next();
               Intrinsics.checkNotNullExpressionValue(stream3, "");
               long longVal5 = ((NbtCompound)stream3).getLong("pos", 0L);
               NbtList nbtList2 = ((NbtCompound)stream3).getListOrEmpty("versions");
               Intrinsics.checkNotNullExpressionValue(nbtList2, "");
               Iterable map = (Iterable)nbtList2;
               Collection items = new ArrayList();
               long num2 = longVal5;
               Long2ObjectOpenHashMap num = stream2;
               boolean longValArr = false;

               for (Object longValArr2 : map) {
                  NbtElement map2 = (NbtElement)longValArr2;
                  Collection version3 = items;
                  boolean flag3 = false;
                  Intrinsics.checkNotNull(map2);
                  long flag4 = ((NbtCompound)map2).getLong("at", 0L);
                  NbtCompound nbt2 = ((NbtCompound)map2).getCompoundOrEmpty("block_states");
                  Intrinsics.checkNotNullExpressionValue(nbt2, "");
                  version3.add(new TerrainStore.Version(flag4, nbt2));
               }

               Collection longVal2 = items;
               num.put(num2, longVal2);
            }
         }

         return new TerrainStore.Tile2(stream2);
      }

      public final long computeLongAlt(long l) {
         return ChunkSectionPos.asLong(ChunkSectionPos.unpackX(l) >> 3, 0, ChunkSectionPos.unpackZ(l) >> 3);
      }

      public final Path computePath(Path path, long l) {
         Path obj2 = path.resolve("t." + ChunkSectionPos.unpackX(l) + "." + ChunkSectionPos.unpackZ(l) + ".dat");
         Intrinsics.checkNotNullExpressionValue(obj2, "");
         return obj2;
      }

      public final void apply(NbtList nbtList, NbtElement nbtElement) {
         Intrinsics.checkNotNullParameter(nbtList, "");
         nbtList.add(nbtElement);
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }

   public static final class StoredSection {
      @NotNull
      public final NbtCompound yE;

      public StoredSection(@NotNull NbtCompound nbtCompound) {
         super();
         Intrinsics.checkNotNullParameter(nbtCompound, "");
         this.yE = nbtCompound;
      }

      @NotNull
      public final List<String> getList() {
         NbtList nbtList2 = this.yE.getListOrEmpty("palette");
         Intrinsics.checkNotNullExpressionValue(nbtList2, "");
         Iterable items = (Iterable)nbtList2;
         boolean flag2 = false;
         Iterable items2 = items;
         ArrayList list2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
         boolean flag3 = false;

         for (Object obj : items2) {
            NbtElement nbtEl = (NbtElement)obj;
            ArrayList list3 = list2;
            boolean flag4 = false;
            Intrinsics.checkNotNull(nbtEl);
            list3.add(((NbtCompound)nbtEl).getString("Name", ""));
         }

         return list2;
      }

      @NotNull
      public final PalettedContainer<BlockState> getPalettedContainer() {
         Object nbtList2 = TerrainStore.yt.getCodec().parse((DynamicOps)NbtOps.INSTANCE, this.yE).getOrThrow();
         Intrinsics.checkNotNullExpressionValue(nbtList2, "");
         return (PalettedContainer<BlockState>)nbtList2;
      }
   }

   public static final class Tile extends LinkedHashMap<Long, TerrainStore.Tile2> {
      public kuro.neo.pathing.world.store.TerrainStore yI;

      public Tile(TerrainStore arg) {
         super(16, 0.75F, true);
         this.yI = arg;
      }

      @Override
      public boolean removeEldestEntry(Entry<Long, TerrainStore.Tile2> entry) {
         Intrinsics.checkNotNullParameter(entry, "");
         if (this.size() <= 32) {
            return false;
         }

         this.yI.apply(((Number)entry.getKey()).longValue(), (TerrainStore.Tile2)entry.getValue());
         return true;
      }

      public boolean matches(TerrainStore.Tile2 arg) {
         return super.containsValue(arg);
      }

      @Override
      public final boolean containsValue(Object object) {
         return !(object instanceof TerrainStore.Tile2) ? false : this.matches((TerrainStore.Tile2)object);
      }

      public TerrainStore.Tile2 computeAlt(Long long_) {
         return (TerrainStore.Tile2)super.get(long_);
      }

      public final TerrainStore.Tile2 compute(Object object) {
         return !(object instanceof Long) ? null : this.computeAlt((Long)object);
      }

      public TerrainStore.Tile2 compute(Long long_, TerrainStore.Tile2 arg) {
         return super.getOrDefault(long_, arg);
      }

      public Collection<TerrainStore.Tile2> getCollection() {
         return super.values();
      }

      @Override
      public final Collection<TerrainStore.Tile2> values() {
         return this.getCollection();
      }

      public int getSize() {
         return super.size();
      }

      @Override
      public final int size() {
         return this.getSize();
      }

      public boolean matches(Long long_) {
         return super.containsKey(long_);
      }

      @Override
      public final boolean containsKey(Object object) {
         return !(object instanceof Long) ? false : this.matches((Long)object);
      }

      public TerrainStore.Tile2 compute(Long long_) {
         return (TerrainStore.Tile2)super.remove(long_);
      }

      public final TerrainStore.Tile2 computeAlt(Object object) {
         return !(object instanceof Long) ? null : this.compute((Long)object);
      }

      public boolean matches(Long long_, TerrainStore.Tile2 arg) {
         return super.remove(long_, arg);
      }

      @Override
      public final boolean remove(Object object, Object object2) {
         if (!(object instanceof Long)) {
            return false;
         } else {
            return !(object2 instanceof TerrainStore.Tile2) ? false : this.matches((Long)object, (TerrainStore.Tile2)object2);
         }
      }

      public Set<Long> getSetAlt() {
         return super.keySet();
      }

      @Override
      public final Set<Long> keySet() {
         return this.getSetAlt();
      }

      public Set<Entry<Long, TerrainStore.Tile2>> getSet() {
         return super.entrySet();
      }

      @Override
      public final Set<Entry<Long, TerrainStore.Tile2>> entrySet() {
         return this.getSet();
      }
   }

   public static final class Tile2 {
      @NotNull
      public final Long2ObjectOpenHashMap<List<TerrainStore.Version>> yF;
      public boolean flag;

      public Tile2(@NotNull Long2ObjectOpenHashMap<List<TerrainStore.Version>> long2ObjectOpenHashMap) {
         super();
         Intrinsics.checkNotNullParameter(long2ObjectOpenHashMap, "");
         this.yF = long2ObjectOpenHashMap;
      }

      @NotNull
      public final Long2ObjectOpenHashMap<List<TerrainStore.Version>> getLong2ObjectOpenHashMap() {
         return this.yF;
      }

      public final boolean check() {
         return this.flag;
      }

      public final void apply(boolean bl) {
         this.flag = bl;
      }

      public final boolean matches(long l, @NotNull NbtCompound nbtCompound, long m, long n) {
         Intrinsics.checkNotNullParameter(nbtCompound, "");
         List list2 = (List)this.yF.computeIfAbsent(l, TerrainStore.Tile2::computeList);
         Intrinsics.checkNotNull(list2);
         TerrainStore.Version version = (TerrainStore.Version)CollectionsKt.lastOrNull(list2);
         if (Intrinsics.areEqual(version != null ? version.getNbtCompound() : null, nbtCompound)) {
            return false;
         }

         if (version != null && version.getLong() > n) {
            list2.set(CollectionsKt.getLastIndex(list2), new TerrainStore.Version(m, nbtCompound));
         } else {
            list2.add(new TerrainStore.Version(m, nbtCompound));
         }

         this.flag = true;
         return true;
      }

      @NotNull
      public final NbtCompound getNbtCompound() {
         NbtList nbtList2 = new NbtList();

         for (Entry mapEntry : (Iterable<Entry>)((Map)this.yF).entrySet()) {
            Long longObj = (Long)mapEntry.getKey();
            List list3 = (List)mapEntry.getValue();
            TerrainStore.Companion companion = TerrainStore.yt;
            NbtCompound nbt2 = new NbtCompound();
            NbtCompound nbt3 = nbt2;
            NbtList nbtList3 = nbtList2;
            TerrainStore.Companion companion2 = companion;
            boolean list2 = false;
            Intrinsics.checkNotNull(longObj);
            nbt3.putLong("pos", longObj);
            NbtList version = new NbtList();
            NbtList nbtList4 = version;
            String str = "versions";
            NbtCompound nbt4 = nbt3;
            boolean flag2 = false;

            for (TerrainStore.Version version2 : (Iterable<TerrainStore.Version>)list3) {
               NbtCompound nbt5 = new NbtCompound();
               NbtCompound nbt6 = nbt5;
               NbtList nbtList5 = nbtList4;
               boolean flag3 = false;
               nbt6.putLong("at", version2.getLong());
               nbt6.put("block_states", (NbtElement)version2.getNbtCompound());
               nbtList5.add(nbt5);
            }

            Unit unit = Unit.INSTANCE;
            nbt4.put(str, (NbtElement)version);
            Unit unit2 = Unit.INSTANCE;
            companion2.apply(nbtList3, (NbtElement)nbt2);
         }

         NbtCompound nbt7 = NbtHelper.putDataVersion(new NbtCompound());
         NbtCompound nbt8 = nbt7;
         boolean flag4 = false;
         nbt8.put("sections", (NbtElement)nbtList2);
         Intrinsics.checkNotNullExpressionValue(nbt7, "");
         return nbt7;
      }

      public static final List computeList(long l) {
         return new ArrayList();
      }
   }

   public static final class Version {
      public final long yG;
      @NotNull
      public final NbtCompound yH;

      public Version(long l, @NotNull NbtCompound nbtCompound) {
         super();
         Intrinsics.checkNotNullParameter(nbtCompound, "");
         this.yG = l;
         this.yH = nbtCompound;
      }

      public final long getLong() {
         return this.yG;
      }

      @NotNull
      public final NbtCompound getNbtCompound() {
         return this.yH;
      }
   }
}
