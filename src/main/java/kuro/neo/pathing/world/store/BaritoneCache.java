package kuro.neo.pathing.world.store;

import java.io.DataInputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.LongBuffer;
import java.nio.file.Files;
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
import java.util.stream.Stream;
import java.util.zip.GZIPInputStream;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.io.CloseableKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.physics.UnsupportedPhysics;
import kuro.neo.pathing.physics.UnsupportedPhysicsKind;
import kuro.neo.pathing.physics.WaterPhysics;
import kuro.neo.pathing.world.CoarseVoxel;
import kuro.neo.pathing.world.snapshot.SnapshotBlockPhysics;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.server.integrated.IntegratedServer;
import net.minecraft.util.Identifier;
import net.minecraft.util.WorldSavePath;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.World;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class BaritoneCache {
   @NotNull
   public static final BaritoneCache.Companion xy = new BaritoneCache.Companion();
   @NotNull
   public final Path xz;
   public final int xA;
   public final int xB;
   public final int xC;
   public final int xD;
   @NotNull
   public final BaritoneCache.RememberedChunk2 xE;
   @NotNull
   public final BaritoneCache.ImmutableSnapshotSection xF;
   public static final int xG = 456022911;
   public static final int xH = 0;
   public static final int xI = 1;
   public static final int xJ = 64;
   public static final int xK = 128;
   public static final long xL = 6148914691236517205L;
   public static final int xM = 32768;
   public static final int xN = 256;
   public static final int xO = 65536;
   @NotNull
   public static final Regex xP = new Regex("r\\.(-?\\d+)\\.(-?\\d+)\\.bcr");
   public static final int xQ = 8;
   public static final int xR = 4096;
   @NotNull
   public static final SnapshotBlockPhysics[] xS;
   @NotNull
   public static final kuro.neo.pathing.world.snapshot.ImmutableSnapshotSection[] xT;

   public BaritoneCache(@NotNull Path path, int i, int j) {
      super();
      Intrinsics.checkNotNullParameter(path, "");
      this.xz = path;
      this.xA = i;
      this.xB = j;
      this.xC = this.xB >> 4;
      this.xD = this.xB * 64;
      this.xE = new BaritoneCache.RememberedChunk2();
      this.xF = new BaritoneCache.ImmutableSnapshotSection();
   }

   @NotNull
   public final Function1<Long, kuro.neo.pathing.world.snapshot.ImmutableSnapshotSection> computeFunction1(@NotNull Collection<Stance> collection) {
      Intrinsics.checkNotNullParameter(collection, "");
      Iterable items = collection;
      HashSet set = new HashSet();
      boolean flag = false;

      for (Object obj : items) {
         Stance stance = (Stance)obj;
         boolean flag2 = false;
         Iterable items2 = (Iterable)(new IntRange(stance.getIntSub() - 1, stance.getIntSub() + 1));
         boolean flag3 = false;
         Iterable items3 = items2;
         ArrayList list2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items2, 10));
         boolean flag4 = false;
         Iterator iter = items3.iterator();

         while (iter.hasNext()) {
            int num = ((IntIterator)iter).nextInt();
            int num2 = num;
            ArrayList list3 = list2;
            boolean flag5 = false;
            list3.add(ChunkSectionPos.asLong(stance.getIntExtra() >> 4, num2 >> 4, stance.getInt() >> 4));
         }

         ArrayList list4 = list2;
         CollectionsKt.addAll(set, list4);
      }

      HashSet set2 = set;
      return l -> compute(set2, this, l);
   }

   @Nullable
   public final synchronized kuro.neo.pathing.world.snapshot.ImmutableSnapshotSection compute(long l) {
      int num = ChunkSectionPos.unpackY(l) - (this.xA >> 4);
      if (0 <= num ? num >= this.xC : true) {
         return null;
      }

      BaritoneCache.RememberedChunk rememberedChunk = this.computeAlt(ChunkSectionPos.unpackX(l), ChunkSectionPos.unpackZ(l));
      if (rememberedChunk == null) {
         return null;
      }

      BaritoneCache.RememberedChunk rememberedChunk2 = rememberedChunk;
      long[] longValArr = rememberedChunk2.getAlt()[num];
      if (longValArr == null) {
         return xT[rememberedChunk2.get()[num]];
      }

      long[] longValArr2 = longValArr;
      Map map = this.xF;
      Long longObj = l;
      boolean flag = false;
      Object obj = map.get(longObj);
      Object obj2;
      if (obj == null) {
         boolean flag2 = false;
         kuro.neo.pathing.world.snapshot.ImmutableSnapshotSection.Builder builder = new kuro.neo.pathing.world.snapshot.ImmutableSnapshotSection.Builder();

         for (int num2 = 0; num2 < 16; num2++) {
            for (int num3 = 0; num3 < 16; num3++) {
               for (int num4 = 0; num4 < 16; num4++) {
                  int num5 = num4 << 1 | num3 << 5 | num2 << 9;
                  builder.apply(num4, num2, num3, xS[(int)(longValArr2[num5 >>> 6] >>> (num5 & 63) & 3L)]);
               }
            }
         }

         kuro.neo.pathing.world.snapshot.ImmutableSnapshotSection immutableSnapshotSection = kuro.neo.pathing.world.snapshot.ImmutableSnapshotSection.Builder.compute(
            builder, null, 1, null
         );
         map.put(longObj, immutableSnapshotSection);
         obj2 = immutableSnapshotSection;
      } else {
         obj2 = obj;
      }

      return (kuro.neo.pathing.world.snapshot.ImmutableSnapshotSection)obj2;
   }

   @NotNull
   public final List<Long> getList() {
      if (!Files.isDirectory(this.xz)) {
         return CollectionsKt.emptyList();
      }

      Stream<Path> stream2;
      try {
         stream2 = Files.list(this.xz);
      } catch (java.io.IOException ioe) {
         throw new java.io.UncheckedIOException(ioe);
      }
      Throwable err = null;

      try {
         Stream stream3 = (Stream)stream2;
         boolean flag = false;
         List list2 = stream3.toList();
         Intrinsics.checkNotNullExpressionValue(list2, "");
         Iterable items = list2;
         boolean flag2 = false;
         Iterable items2 = items;
         ArrayList list3 = new ArrayList();
         boolean flag3 = false;
         Iterable items3 = items2;
         boolean flag4 = false;

         for (Object obj : items3) {
            Object obj2 = obj;
            boolean flag5 = false;
            Path filePath = (Path)obj2;
            boolean flag6 = false;
            MatchResult match = xP.matchEntire(filePath.getFileName().toString());
            if (match != null) {
               MatchResult match2 = match;
               boolean flag7 = false;
               list3.add(match2);
            }
         }

         items = list3;
         flag2 = false;
         items2 = items;
         list3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
         flag3 = false;

         for (Object obj3 : items2) {
            MatchResult match3 = (MatchResult)obj3;
            ArrayList list4 = list3;
            boolean flag8 = false;
            list4.add(
               ChunkSectionPos.asLong(Integer.parseInt((String)match3.getGroupValues().get(1)), 0, Integer.parseInt((String)match3.getGroupValues().get(2)))
            );
         }

         return list3;
      } catch (Throwable err2) {
         err = err2;
         throw err2;
      } finally {
         AutoCloseableKt.closeFinally(stream2, err);
      }
   }

   @Nullable
   public final RememberedRegion computeNext(int i, int j) {
      Path filePath = this.xz.resolve("r." + i + "." + j + ".bcr");
      if (!Files.isRegularFile(filePath)) {
         return null;
      }

      BaritoneCache baritoneCache = this;

      BaritoneCache baritoneCache2;
      try {
         baritoneCache2 = baritoneCache;
         boolean flag = false;
         DataInputStream dataIn = new DataInputStream(new GZIPInputStream(Files.newInputStream(filePath), 32768));
         Throwable err = null;

         RememberedRegion rememberedRegion;
         try {
            DataInputStream dataIn2 = dataIn;
            boolean flag2 = false;
            if (dataIn2.readInt() != 456022911) {
               return null;
            }

            byte[] byteValArr = new byte[baritoneCache2.xD];
            long[][] longValArr = new long[1024][];

            for (int num = 0; num < 1024; num++) {
               switch (dataIn2.read()) {
                  case 1:
                     dataIn2.readFully(byteValArr);
                     long[] longValArr2 = new long[baritoneCache2.xD / 8];
                     long[] longValArr3 = longValArr2;
                     int num2 = num;
                     long[][] longValArr4 = longValArr;
                     boolean flag3 = false;
                     ByteBuffer.wrap(byteValArr).order(ByteOrder.LITTLE_ENDIAN).asLongBuffer().get(longValArr3);
                     Unit unit = Unit.INSTANCE;
                     longValArr4[num2] = longValArr2;
                     break;
                  case 0:
                  default:
                     return null;
               }
            }

            Iterable items = (Iterable)ArraysKt.getIndices((Object[])longValArr);
            boolean flag4 = false;
            Iterable items2 = items;
            ArrayList list2 = new ArrayList();
            int num3 = 0;

            for (Object obj : items2) {
               int num4 = ((Number)obj).intValue();
               boolean flag5 = false;
               if (longValArr[num4] != null) {
                  list2.add(obj);
               }
            }

            List list3 = list2;
            Iterable items3 = list3;
            boolean flag6 = false;
            LinkedHashMap map = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(items3, 10)), 16));
            Iterable items4 = items3;
            Map map2 = map;
            boolean flag7 = false;

            for (Object obj2 : items4) {
               int num5 = ((Number)obj2).intValue();
               Object obj3 = obj2;
               Map map3 = map2;
               boolean flag8 = false;
               int num6 = 0;
               String[] strArr = new String[256];

               while (num6 < 256) {
                  int num7 = num6;
                  strArr[num7] = dataIn2.readUTF();
                  num6++;
               }

               String[] strArr2 = strArr;
               map3.put(obj3, strArr2);
            }

            Map map4 = map2;
            items2 = list3;
            boolean flag9 = false;
            LinkedHashMap map5 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(items2, 10)), 16));
            Iterable items5 = items2;
            Map map6 = map5;
            boolean flag10 = false;

            for (Object obj4 : items5) {
               int num8 = ((Number)obj4).intValue();
               Object obj5 = obj4;
               Map map7 = map6;
               boolean flag11 = false;
               int num9 = dataIn2.readUnsignedShort();
               HashMap map8 = new HashMap(num9);
               HashMap map9 = map8;
               boolean flag12 = false;

               for (int num10 = 0; num10 < num9; num10++) {
                  boolean flag13 = false;
                  String str = dataIn2.readUTF();
                  int num11 = dataIn2.readUnsignedShort();
                  int num12 = 0;
                  int num13 = num11 == 0 ? 65536 : num11;
                  int num14 = 0;
                  int[] numArr = new int[num13];
                  String str2 = str;
                  HashMap map10 = map9;

                  while (num14 < num13) {
                     num12 = num14;
                     byte byteVal = dataIn2.readByte();
                     numArr[num12] = RememberedRegion.xX.computeInt(byteVal & 15, dataIn2.readInt(), byteVal >> 4 & 15);
                     num14++;
                  }

                  map10.put(str2, numArr);
               }

               HashMap map11 = map8;
               map7.put(obj5, map11);
            }

            Map map12 = map6;
            RememberedRegion.Chunk[] chunkArr = new RememberedRegion.Chunk[1024];
            Iterator iter = list3.iterator();

            while (iter.hasNext()) {
               num3 = ((Number)iter.next()).intValue();
               long[] longValArr5 = longValArr[num3];
               Intrinsics.checkNotNull(longValArr[num3]);
               chunkArr[num3] = new RememberedRegion.Chunk(
                  longValArr5, (String[])MapsKt.getValue(map4, num3), (Map<String, int[]>)MapsKt.getValue(map12, num3), dataIn2.readLong()
               );
            }

            rememberedRegion = new RememberedRegion(i, j, baritoneCache2.xA, baritoneCache2.xB, chunkArr);
         } catch (Throwable err2) {
            err = err2;
            throw err2;
         } finally {
            CloseableKt.closeFinally(dataIn, err);
         }

         return (RememberedRegion)rememberedRegion;
      } catch (Throwable err3) {
         return null;
      }
   }

   public final BaritoneCache.RememberedChunk computeAlt(int i, int j) {
      long longVal = ChunkSectionPos.asLong(i >> 5, 0, j >> 5);
      BaritoneCache.RememberedChunk[] rememberedChunkArr;
      if (this.xE.containsKey(longVal)) {
         rememberedChunkArr = (BaritoneCache.RememberedChunk[])this.xE.get(longVal);
      } else {
         BaritoneCache.RememberedChunk[] rememberedChunkArr2 = this.compute(i >> 5, j >> 5);
         BaritoneCache.RememberedChunk[] rememberedChunkArr3 = rememberedChunkArr2;
         boolean flag = false;
         this.xE.put(longVal, rememberedChunkArr3);
         rememberedChunkArr = rememberedChunkArr2;
      }

      BaritoneCache.RememberedChunk[] rememberedChunkArr4 = rememberedChunkArr;
      return rememberedChunkArr4 != null ? rememberedChunkArr4[(i & 31) << 5 | j & 31] : null;
   }

   public final BaritoneCache.RememberedChunk[] compute(int i, int j) {
      Path filePath = this.xz.resolve("r." + i + "." + j + ".bcr");
      if (!Files.isRegularFile(filePath)) {
         return null;
      }

      BaritoneCache baritoneCache = this;

      Object obj;
      try {
         obj = baritoneCache;
         boolean flag = false;
         DataInputStream dataIn = new DataInputStream(new GZIPInputStream(Files.newInputStream(filePath), 32768));
         Throwable err = null;

         BaritoneCache.RememberedChunk[] rememberedChunkArr;
         try {
            DataInputStream dataIn2 = dataIn;
            boolean flag2 = false;
            if (dataIn2.readInt() != 456022911) {
               return null;
            }

            byte[] byteValArr = new byte[baritoneCache.xD];
            int num = 0;
            BaritoneCache.RememberedChunk[] rememberedChunkArr2 = new BaritoneCache.RememberedChunk[1024];

            while (num < 1024) {
               int num2 = num;
               BaritoneCache.RememberedChunk rememberedChunk;
               switch (dataIn2.read()) {
                  case 0:
                     rememberedChunk = null;
                     break;
                  case 1:
                     dataIn2.readFully(byteValArr);
                     rememberedChunk = BaritoneCache.RememberedChunk.xU.compute(byteValArr, baritoneCache.xC);
                     break;
                  default:
                     return null;
               }

               rememberedChunkArr2[num2] = rememberedChunk;
               num++;
            }

            rememberedChunkArr = rememberedChunkArr2;
         } catch (Throwable err2) {
            err = err2;
            throw err2;
         } finally {
            CloseableKt.closeFinally(dataIn, err);
         }

         obj = rememberedChunkArr;
      } catch (Throwable err3) {
         obj = ResultKt.createFailure(err3);
      }

      Object obj2 = obj;
      return (BaritoneCache.RememberedChunk[])(((obj2) instanceof kotlin.Result.Failure) ? null : obj2);
   }

   public static final kuro.neo.pathing.world.snapshot.ImmutableSnapshotSection compute(HashSet hashSet, BaritoneCache arg, long l) {
      return hashSet.contains(l) ? null : arg.compute(l);
   }

   static {
      SnapshotBlockPhysics[] snapshotBlockPhysicsArr = new SnapshotBlockPhysics[4];
      snapshotBlockPhysicsArr[0] = SnapshotBlockPhysics.wo.get();
      VoxelShape voxelShape = VoxelShapes.empty();
      Intrinsics.checkNotNullExpressionValue(voxelShape, "");
      snapshotBlockPhysicsArr[1] = new SnapshotBlockPhysics(
         voxelShape,
         0.0,
         0.0,
         0.0,
         new UnsupportedPhysics(UnsupportedPhysicsKind.REF, "baritone:avoid"),
         null,
         false,
         0.0,
         false,
         null,
         false,
         null,
         false,
         false,
         null,
         null,
         65518,
         null
      );
      voxelShape = VoxelShapes.empty();
      Intrinsics.checkNotNullExpressionValue(voxelShape, "");
      CoarseVoxel coarseVoxel = CoarseVoxel.rD.getExtra();
      Vec3d vec = Vec3d.ZERO;
      Intrinsics.checkNotNullExpressionValue(Vec3d.ZERO, "");
      snapshotBlockPhysicsArr[2] = new SnapshotBlockPhysics(
         voxelShape,
         0.0,
         0.0,
         0.0,
         null,
         coarseVoxel,
         false,
         0.0,
         false,
         new WaterPhysics(0.8888889F, vec, null, 4, null),
         false,
         null,
         false,
         false,
         null,
         null,
         64990,
         null
      );
      snapshotBlockPhysicsArr[3] = SnapshotBlockPhysics.wo.getAlt();
      xS = snapshotBlockPhysicsArr;
      int num = 0;
      int num2 = xS.length;
      kuro.neo.pathing.world.snapshot.ImmutableSnapshotSection[] immutableSnapshotSectionArr = new kuro.neo.pathing.world.snapshot.ImmutableSnapshotSection[num2];

      while (num < num2) {
         int num3 = num;
         kuro.neo.pathing.world.snapshot.ImmutableSnapshotSection.Builder builder = new kuro.neo.pathing.world.snapshot.ImmutableSnapshotSection.Builder();
         kuro.neo.pathing.world.snapshot.ImmutableSnapshotSection.Builder builder2 = builder;
         int num4 = num3;
         kuro.neo.pathing.world.snapshot.ImmutableSnapshotSection[] immutableSnapshotSectionArr2 = immutableSnapshotSectionArr;
         boolean flag = false;
         builder2.apply(xS[num3]);
         Unit unit = Unit.INSTANCE;
         immutableSnapshotSectionArr2[num4] = kuro.neo.pathing.world.snapshot.ImmutableSnapshotSection.Builder.compute(builder, null, 1, null);
         num++;
      }

      xT = immutableSnapshotSectionArr;
   }

   public static final class Companion {
      public Companion() {
      }

      @Nullable
      public final BaritoneCache compute(@NotNull World world) {
         Path filePath;
         label34: {
            Intrinsics.checkNotNullParameter(world, "");
            MinecraftClient minecraftClient = MinecraftClient.getInstance();
            Intrinsics.checkNotNullExpressionValue(minecraftClient, "");
            MinecraftClient minecraftClient2 = minecraftClient;
            IntegratedServer integratedServer = minecraftClient2.getServer();
            if (integratedServer != null) {
               filePath = integratedServer.getSavePath(WorldSavePath.ROOT);
               if (filePath != null) {
                  filePath = filePath.normalize();
                  if (filePath != null) {
                     filePath = filePath.resolve("baritone");
                     if (filePath != null) {
                        break label34;
                     }
                  }
               }
            }

            ServerInfo serverInfo = minecraftClient2.getCurrentServerEntry();
            if (serverInfo != null) {
               ServerInfo serverInfo2 = serverInfo;
               boolean flag = false;
               filePath = minecraftClient2.runDirectory.toPath().resolve("baritone");
               String str;
               if (serverInfo2.isRealm()) {
                  str = "realms";
               } else {
                  str = serverInfo2.address;
                  Intrinsics.checkNotNullExpressionValue(serverInfo2.address, "");
               }

               filePath = filePath.resolve(str);
            } else {
               filePath = null;
            }

            if (filePath == null) {
               return null;
            }
         }

         Path filePath2 = filePath;
         Identifier id = world.getRegistryKey().getValue();
         Intrinsics.checkNotNullExpressionValue(id, "");
         Identifier id2 = id;
         Path filePath3 = filePath2.resolve(id2.getNamespace()).resolve(id2.getPath() + "_" + world.getDimension().logicalHeight()).resolve("cache");
         if (!Files.isDirectory(filePath3)) {
            return null;
         }

         Intrinsics.checkNotNull(filePath3);
         return new BaritoneCache(filePath3, world.getDimension().minY(), world.getDimension().height());
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }

   public static final class ImmutableSnapshotSection extends LinkedHashMap<Long, kuro.neo.pathing.world.snapshot.ImmutableSnapshotSection> {
      public ImmutableSnapshotSection() {
         super(256, 0.75F, true);
      }

      @Override
      public boolean removeEldestEntry(Entry<Long, kuro.neo.pathing.world.snapshot.ImmutableSnapshotSection> entry) {
         Intrinsics.checkNotNullParameter(entry, "");
         return this.size() > 4096;
      }

      public boolean matches(kuro.neo.pathing.world.snapshot.ImmutableSnapshotSection arg) {
         return super.containsValue(arg);
      }

      @Override
      public final boolean containsValue(Object object) {
         return !(object instanceof kuro.neo.pathing.world.snapshot.ImmutableSnapshotSection)
            ? false
            : this.matches((kuro.neo.pathing.world.snapshot.ImmutableSnapshotSection)object);
      }

      public kuro.neo.pathing.world.snapshot.ImmutableSnapshotSection computeAlt(Long long_) {
         return (kuro.neo.pathing.world.snapshot.ImmutableSnapshotSection)super.get(long_);
      }

      public final kuro.neo.pathing.world.snapshot.ImmutableSnapshotSection compute(Object object) {
         return !(object instanceof Long) ? null : this.computeAlt((Long)object);
      }

      public kuro.neo.pathing.world.snapshot.ImmutableSnapshotSection compute(Long long_, kuro.neo.pathing.world.snapshot.ImmutableSnapshotSection arg) {
         return super.getOrDefault(long_, arg);
      }

      public Collection<kuro.neo.pathing.world.snapshot.ImmutableSnapshotSection> getCollection() {
         return super.values();
      }

      @Override
      public final Collection<kuro.neo.pathing.world.snapshot.ImmutableSnapshotSection> values() {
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

      public kuro.neo.pathing.world.snapshot.ImmutableSnapshotSection compute(Long long_) {
         return (kuro.neo.pathing.world.snapshot.ImmutableSnapshotSection)super.remove(long_);
      }

      public final kuro.neo.pathing.world.snapshot.ImmutableSnapshotSection computeAlt(Object object) {
         return !(object instanceof Long) ? null : this.compute((Long)object);
      }

      public boolean matches(Long long_, kuro.neo.pathing.world.snapshot.ImmutableSnapshotSection arg) {
         return super.remove(long_, arg);
      }

      @Override
      public final boolean remove(Object object, Object object2) {
         if (!(object instanceof Long)) {
            return false;
         } else {
            return !(object2 instanceof kuro.neo.pathing.world.snapshot.ImmutableSnapshotSection)
               ? false
               : this.matches((Long)object, (kuro.neo.pathing.world.snapshot.ImmutableSnapshotSection)object2);
         }
      }

      public Set<Long> getSet() {
         return super.keySet();
      }

      @Override
      public final Set<Long> keySet() {
         return this.getSet();
      }

      public Set<Entry<Long, kuro.neo.pathing.world.snapshot.ImmutableSnapshotSection>> getSetAlt() {
         return super.entrySet();
      }

      @Override
      public final Set<Entry<Long, kuro.neo.pathing.world.snapshot.ImmutableSnapshotSection>> entrySet() {
         return this.getSetAlt();
      }
   }

   public static final class RememberedChunk {
      @NotNull
      public static final BaritoneCache.RememberedChunk.Companion xU = new BaritoneCache.RememberedChunk.Companion();
      @NotNull
      public final byte[] xV;
      @NotNull
      public final long[][] xW;

      public RememberedChunk(@NotNull byte[] bs, @NotNull long[][] ls) {
         super();
         Intrinsics.checkNotNullParameter(bs, "");
         Intrinsics.checkNotNullParameter(ls, "");
         this.xV = bs;
         this.xW = ls;
      }

      @NotNull
      public final byte[] get() {
         return this.xV;
      }

      @NotNull
      public final long[][] getAlt() {
         return this.xW;
      }

      public static final class Companion {
         public Companion() {
         }

         @NotNull
         public final BaritoneCache.RememberedChunk compute(@NotNull byte[] bs, int i) {
            Intrinsics.checkNotNullParameter(bs, "");
            LongBuffer longBuffer = ByteBuffer.wrap(bs).order(ByteOrder.LITTLE_ENDIAN).asLongBuffer();
            byte[] byteValArr = new byte[i];
            long[][] longValArr = new long[i][];

            for (int num = 0; num < i; num++) {
               int num2 = 0;
               long[] longValArr2 = new long[128];

               while (num2 < 128) {
                  int num3 = num2;
                  longValArr2[num3] = longBuffer.get(num * 128 + num3);
                  num2++;
               }

               long[] longValArr3 = longValArr2;
               long longVal = longValArr3[0] & 3L;
               long[] longValArr4 = longValArr3;
               boolean flag = false;
               int num4 = 0;

               boolean flag2;
               label42: {
                  for (int num5 = longValArr4.length; num4 < num5; num4++) {
                     long longVal2 = longValArr4[num4];
                     long longVal3 = longVal2;
                     boolean flag3 = false;
                     if (longVal3 != longVal * 6148914691236517205L) {
                        flag2 = false;
                        break label42;
                     }
                  }

                  flag2 = true;
               }

               if (flag2) {
                  byteValArr[num] = (byte)longVal;
               } else {
                  longValArr[num] = longValArr3;
               }
            }

            return new BaritoneCache.RememberedChunk(byteValArr, longValArr);
         }

         public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
         }
      }
   }

   public static final class RememberedChunk2 extends LinkedHashMap<Long, BaritoneCache.RememberedChunk[]> {
      public RememberedChunk2() {
         super(16, 0.75F, true);
      }

      @Override
      public boolean removeEldestEntry(Entry<Long, BaritoneCache.RememberedChunk[]> entry) {
         Intrinsics.checkNotNullParameter(entry, "");
         return this.size() > 8;
      }

      public boolean matches(BaritoneCache.RememberedChunk[] args) {
         return super.containsValue(args);
      }

      @Override
      public final boolean containsValue(Object object) {
         return (object == null ? false : !(object instanceof BaritoneCache.RememberedChunk[])) ? false : this.matches((BaritoneCache.RememberedChunk[])object);
      }

      public BaritoneCache.RememberedChunk[] computeAlt(Long long_) {
         return (BaritoneCache.RememberedChunk[])super.get(long_);
      }

      public final BaritoneCache.RememberedChunk[] computeAlt(Object object) {
         return !(object instanceof Long) ? null : this.computeAlt((Long)object);
      }

      public BaritoneCache.RememberedChunk[] compute(Long long_, BaritoneCache.RememberedChunk[] args) {
         return super.getOrDefault(long_, args);
      }

      public Collection<BaritoneCache.RememberedChunk[]> getCollection() {
         return super.values();
      }

      @Override
      public final Collection<BaritoneCache.RememberedChunk[]> values() {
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

      public BaritoneCache.RememberedChunk[] compute(Long long_) {
         return (BaritoneCache.RememberedChunk[])super.remove(long_);
      }

      public final BaritoneCache.RememberedChunk[] compute(Object object) {
         return !(object instanceof Long) ? null : this.compute((Long)object);
      }

      public boolean matches(Long long_, BaritoneCache.RememberedChunk[] args) {
         return super.remove(long_, args);
      }

      @Override
      public final boolean remove(Object object, Object object2) {
         if (!(object instanceof Long)) {
            return false;
         } else {
            return (object2 == null ? false : !(object2 instanceof BaritoneCache.RememberedChunk[]))
               ? false
               : this.matches((Long)object, (BaritoneCache.RememberedChunk[])object2);
         }
      }

      public Set<Long> getSetAlt() {
         return super.keySet();
      }

      @Override
      public final Set<Long> keySet() {
         return this.getSetAlt();
      }

      public Set<Entry<Long, BaritoneCache.RememberedChunk[]>> getSet() {
         return super.entrySet();
      }

      @Override
      public final Set<Entry<Long, BaritoneCache.RememberedChunk[]>> entrySet() {
         return this.getSet();
      }
   }
}
