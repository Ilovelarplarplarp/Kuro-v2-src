package kuro.neo.pathing.world.streaming;

import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.core.CoreComponent15;
import kuro.neo.pathing.core.VoxelPos;
import kuro.neo.pathing.world.TerrainJournal;
import kuro.neo.pathing.world.snapshot.BlockPhysicsTable;
import kuro.neo.pathing.world.snapshot.ImmutableSnapshotSection;
import kuro.neo.pathing.world.snapshot.SectionSource;
import kuro.neo.pathing.world.snapshot.SectionStore;
import kuro.neo.pathing.world.snapshot.SimulationSnapshotBounds;
import kuro.neo.pathing.world.snapshot.SnapshotBlockPhysics;
import net.minecraft.util.math.ChunkSectionPos;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;

public final class LiveSections implements SectionSource {
   @NotNull
   public static final LiveSections.Companion yN = new LiveSections.Companion();
   @NotNull
   public final TerrainSource yO;
   @NotNull
   public final BlockPhysicsTable yP;
   @NotNull
   public final Function1<Long, Unit> yQ;
   @NotNull
   public volatile Long2ObjectOpenHashMap<LiveSections.Region> vT;
   @NotNull
   public final AtomicInteger yR;
   @NotNull
   public final AtomicLong yS;
   @NotNull
   public final AtomicLong yT;
   @NotNull
   public final AtomicInteger yU;
   public volatile boolean yV;
   public final int yW;
   public final int yX;
   @NotNull
   public final TerrainJournal yY;
   @NotNull
   public final Object yZ;
   @NotNull
   public static final Object za = new Object();
   @Deprecated
   public static final int zb = 4;
   @Deprecated
   public static final int zc = 8;
   @Deprecated
   public static final int zd = 256;

   public LiveSections(
      @NotNull TerrainSource arg, @NotNull BlockPhysicsTable arg2, @NotNull SimulationSnapshotBounds arg3, @NotNull Function1<? super Long, Unit> function1
   ) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      Intrinsics.checkNotNullParameter(function1, "");
      this.yO = arg;
      this.yP = arg2;
      this.yQ = (Function1<Long,Unit>)function1;
      this.vT = new Long2ObjectOpenHashMap();
      this.yR = new AtomicInteger();
      this.yS = new AtomicLong();
      this.yT = new AtomicLong();
      this.yU = new AtomicInteger();
      this.yW = arg3.getIntExt() >> 4;
      this.yX = arg3.getIntAlt() >> 4;
      this.yY = new TerrainJournal(0, 1, null);
      this.yZ = new Object();
   }

   public LiveSections(
      TerrainSource arg, BlockPhysicsTable arg2, SimulationSnapshotBounds arg3, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(arg, arg2, arg3, ((i & 8) != 0 ? LiveSections::computeUnit : function1));
   }

   @NotNull
   @Override
   public TerrainJournal getAlt() {
      return this.yY;
   }

   @NotNull
   @Override
   public Object getObject() {
      return this.yZ;
   }

   @Override
   public int getSize() {
      return this.yR.get();
   }

   public final long getLong() {
      return this.yS.get() / 1000000L;
   }

   public final long getLongAlt() {
      return this.yT.get();
   }

   @Nullable
   @Override
   public ImmutableSnapshotSection computeAlt(long l) {
      LiveSections.Region region = (LiveSections.Region)this.vT.get(SectionStore.vS.computeLong(l));
      if (region != null) {
         Object obj = region.getAtomicReferenceArray().get(SectionStore.vS.computeInt(l));
         if (obj instanceof ImmutableSnapshotSection) {
            return (ImmutableSnapshotSection)obj;
         }

         if (obj == za) {
            return null;
         }
      }

      return this.compute(l);
   }

   @Override
   public boolean matches(long l) {
      LiveSections.Region region = (LiveSections.Region)this.vT.get(SectionStore.vS.computeLong(l));
      if (region != null) {
         Object obj = region.getAtomicReferenceArray().get(SectionStore.vS.computeInt(l));
         if (obj instanceof ImmutableSnapshotSection) {
            return true;
         }

         if (obj == za) {
            return false;
         }
      }

      return this.yO.matchesMain(ChunkSectionPos.unpackX(l), ChunkSectionPos.unpackZ(l));
   }

   public final boolean matchesAlt(long l) {
      LiveSections.Region region = (LiveSections.Region)this.vT.get(SectionStore.vS.computeLong(l));
      if (region != null) {
         AtomicReferenceArray atomicReferenceArray = region.getAtomicReferenceArray();
         if (atomicReferenceArray != null) {
            return atomicReferenceArray.get(SectionStore.vS.computeInt(l)) instanceof ImmutableSnapshotSection;
         }
      }

      return null instanceof ImmutableSnapshotSection;
   }

   public final ImmutableSnapshotSection compute(long l) {
      LiveSections.Region region = this.computeNext(l);
      int num = SectionStore.vS.computeInt(l);
      byte byteVal = 4;

      for (int num2 = 0; num2 < byteVal; num2++) {
         boolean flag = false;
         int num3 = region.getAtomicIntegerArray().get(num);
         long longVal = System.nanoTime();

         ImmutableSnapshotSection immutableSnapshotSection;
         try {
            immutableSnapshotSection = this.yO.compute(l, this.yP);
         } catch (RuntimeException err) {
            if (this.yT.incrementAndGet() <= 8L) {
               Logger logger = CoreComponent15.getLogger();
               Object[] objArr = new Object[]{ChunkSectionPos.unpackX(l), ChunkSectionPos.unpackY(l), ChunkSectionPos.unpackZ(l), err};
               logger.warn("Reading section ({}, {}, {}) failed; retrying", objArr);
            }
            continue;
         }

         ImmutableSnapshotSection immutableSnapshotSection2 = immutableSnapshotSection;
         boolean flag2;
         synchronized (region) {
            flag2 = false;
            Object obj = region.getAtomicReferenceArray().get(num);
            if (obj instanceof ImmutableSnapshotSection) {
               return (ImmutableSnapshotSection)obj;
            }

            boolean flag3;
            if (region.getAtomicIntegerArray().get(num) != num3) {
               flag3 = false;
            } else {
               if (immutableSnapshotSection2 == null) {
                  region.getAtomicReferenceArray().set(num, za);
                  return null;
               }

               region.getAtomicReferenceArray().set(num, immutableSnapshotSection2);
               flag3 = true;
            }

            flag2 = flag3;
         }

         boolean flag4 = flag2;
         if (flag4) {
            this.yR.incrementAndGet();
            this.yS.addAndGet(System.nanoTime() - longVal);
            this.yQ.invoke(l);
            return immutableSnapshotSection2;
         }
      }

      return null;
   }

   public final LiveSections.Region computeNext(long l) {
      long longVal = SectionStore.vS.computeLong(l);
      LiveSections.Region region = (LiveSections.Region)this.vT.get(longVal);
      if (region != null) {
         LiveSections.Region region2 = region;
         boolean flag = false;
         return region2;
      }

      synchronized (this) {
         boolean flag2 = false;
         region = (LiveSections.Region)this.vT.get(longVal);
         if (region != null) {
            LiveSections.Region region3 = region;
            boolean flag3 = false;
            return region3;
         } else {
            LiveSections.Region region4 = new LiveSections.Region();
            Long2ObjectOpenHashMap long2ObjectOpenHashMap = this.vT.clone();
            Long2ObjectOpenHashMap long2ObjectOpenHashMap2 = long2ObjectOpenHashMap;
            LiveSections liveSections = this;
            boolean flag4 = false;
            long2ObjectOpenHashMap2.put(longVal, region4);
            Intrinsics.checkNotNullExpressionValue(long2ObjectOpenHashMap, "");
            liveSections.vT = long2ObjectOpenHashMap;
            return region4;
         }
      }
   }

   // $VF: Extended synchronized range to monitorexit
   public final boolean matches(int i, int j, int k, boolean bl) {
      long longVal = ChunkSectionPos.asLong(i >> 4, j >> 4, k >> 4);
      LiveSections.Region region = (LiveSections.Region)this.vT.get(SectionStore.vS.computeLong(longVal));
      if (region == null) {
         return false;
      }

      LiveSections.Region region2 = region;
      int num = SectionStore.vS.computeInt(longVal);
      ImmutableSnapshotSection immutableSnapshotSection;
      synchronized (region2) {
         boolean flag = false;
         region2.getAtomicIntegerArray().incrementAndGet(num);
         Object obj = region2.getAtomicReferenceArray().get(num);
         ImmutableSnapshotSection immutableSnapshotSection2 = obj instanceof ImmutableSnapshotSection ? (ImmutableSnapshotSection)obj : null;
         immutableSnapshotSection = immutableSnapshotSection2;
      }

      if (immutableSnapshotSection == null) {
         return false;
      }

      ImmutableSnapshotSection immutableSnapshotSection3 = immutableSnapshotSection;
      if (bl && immutableSnapshotSection3.compute(i, j, k).getExt() == null) {
         return false;
      }

      SnapshotBlockPhysics snapshotBlockPhysics = this.yO.compute(i, j, k, this.yP);
      if (snapshotBlockPhysics == null) {
         return false;
      }

      SnapshotBlockPhysics snapshotBlockPhysics2 = snapshotBlockPhysics;
      if (Intrinsics.areEqual(immutableSnapshotSection3.compute(i, j, k), snapshotBlockPhysics2)) {
         return false;
      }

      synchronized (region2) {
         int num2 = 0;
         region2.getAtomicReferenceArray().set(num, immutableSnapshotSection3.compute(i, j, k, snapshotBlockPhysics2));
         num2 = region2.getAtomicIntegerArray().incrementAndGet(num);
      }

      this.apply(BlockPhysicsTable.uF.computeInt(snapshotBlockPhysics2));
      this.getAlt().apply(i, j, k, i, j, k);
      this.yQ.invoke(longVal);
      return true;
   }

   public static boolean matches(LiveSections arg, int i, int j, int k, boolean bl, int l, Object object) {
      if ((l & 8) != 0) {
         bl = false;
      }

      return arg.matches(i, j, k, bl);
   }

   // $VF: Extended synchronized range to monitorexit
   @NotNull
   public final LiveSections.ChunkReload compute(int i, int j, boolean bl) {
      ArrayList list2 = new ArrayList();
      boolean flag = false;
      int num = this.yW;
      int num2 = this.yX;
      if (num <= num2) {
         while (true) {
            long longVal = ChunkSectionPos.asLong(i, num, j);
            LiveSections.Region region = (LiveSections.Region)this.vT.get(SectionStore.vS.computeLong(longVal));
            if (region != null) {
               LiveSections.Region region2 = region;
               int num3 = SectionStore.vS.computeInt(longVal);
               ImmutableSnapshotSection immutableSnapshotSection;
               synchronized (region2) {
                  boolean flag2 = false;
                  region2.getAtomicIntegerArray().incrementAndGet(num3);
                  Object obj = region2.getAtomicReferenceArray().get(num3);
                  if (obj == za) {
                     region2.getAtomicReferenceArray().set(num3, null);
                  }

                  ImmutableSnapshotSection immutableSnapshotSection2 = obj instanceof ImmutableSnapshotSection ? (ImmutableSnapshotSection)obj : null;
                  immutableSnapshotSection = immutableSnapshotSection2;
               }

               if (immutableSnapshotSection != null) {
                  ImmutableSnapshotSection immutableSnapshotSection3 = immutableSnapshotSection;
                  ImmutableSnapshotSection immutableSnapshotSection4 = this.yO.compute(longVal, this.yP);
                  if (immutableSnapshotSection4 != null) {
                     ImmutableSnapshotSection immutableSnapshotSection5 = immutableSnapshotSection4;
                     IntArrayList intArrayList2 = new IntArrayList();
                     immutableSnapshotSection3.apply(immutableSnapshotSection5, LiveSections::computeUnit);
                     if (!intArrayList2.isEmpty()) {
                        synchronized (region2) {
                           int num4 = 0;
                           region2.getAtomicReferenceArray().set(num3, immutableSnapshotSection5);
                           num4 = region2.getAtomicIntegerArray().incrementAndGet(num3);
                        }

                        this.getAlt().apply(i << 4, num << 4, j << 4, (i << 4) + 15, (num << 4) + 15, (j << 4) + 15);
                        this.yQ.invoke(longVal);
                        if (!flag && intArrayList2.size() <= 256) {
                           int num5 = 0;

                           for (int num6 = intArrayList2.size(); num5 < num6; num5++) {
                              int num7 = intArrayList2.getInt(num5);
                              Collection coll = list2;
                              coll.add(new VoxelPos((i << 4) + (num7 & 15), (num << 4) + (num7 >>> 8), (j << 4) + (num7 >>> 4 & 15)));
                           }
                        } else {
                           flag = true;
                        }
                     }
                  }
               }
            }

            if (num == num2) {
               break;
            }

            num++;
         }
      }

      if (!bl) {
         this.getAlt().apply(i << 4, this.yW << 4, j << 4, (i << 4) + 15, (this.yX << 4) + 15, (j << 4) + 15);
      }

      this.apply(this.yO.computeInt(i, j, this.yP));
      return new LiveSections.ChunkReload(list2, flag);
   }

   // $VF: Extended synchronized range to monitorexit
   public final void apply(int i, int j) {
      int num = this.yW;
      int num2 = this.yX;
      if (num <= num2) {
         while (true) {
            long longVal = ChunkSectionPos.asLong(i, num, j);
            LiveSections.Region region = (LiveSections.Region)this.vT.get(SectionStore.vS.computeLong(longVal));
            if (region != null) {
               LiveSections.Region region2 = region;
               synchronized (region2) {
                  int num3 = 0;
                  num3 = region2.getAtomicIntegerArray().incrementAndGet(SectionStore.vS.computeInt(longVal));
               }
            }

            if (num == num2) {
               break;
            }

            num++;
         }
      }

      this.getAlt().apply(i << 4, this.yW << 4, j << 4, (i << 4) + 15, (this.yX << 4) + 15, (j << 4) + 15);
   }

   public final void apply(int i) {
      if ((i & ~this.yU.get()) != 0) {
         this.yU.getAndUpdate(v -> computeInt(i, v));
      }
   }

   // $VF: Extended synchronized range to monitorexit
   public final int getInt() {
      if (!this.yV) {
         synchronized (this) {
            boolean flag = false;
            if (!this.yV) {
               this.yO.applyNext((item0, item1) -> computeUnit(this, item0, item1));
               this.apply((k, s) -> computeUnit(this, k, s));
               this.yV = true;
            }

            Unit unit = Unit.INSTANCE;
         }
      }

      return this.yU.get();
   }

   @Override
   public boolean check() {
      return (this.getInt() & 1) != 0;
   }

   @Override
   public boolean checkAlt() {
      return (this.getInt() & 32) != 0;
   }

   @Override
   public boolean checkNext() {
      return this.yP.get().checkSub();
   }

   @Override
   public boolean matchesMain(int i, int j, int k, int l, int m, int n) {
      if (this.check()) {
         boolean flag;
         label64: {
            LiveSections liveSections = this;
            int num = i;
            int num2 = j;
            int num3 = k;
            int num4 = l;
            int num5 = m;
            int num6 = n;
            boolean flag2 = false;
            int num7 = num2 >> 4;
            int num8 = liveSections.yW;
            int num9 = Math.max(num7, num8);
            num8 = num5 >> 4;
            int num10 = liveSections.yX;
            num7 = Math.min(num8, num10);
            num8 = num >> 4;
            num10 = num4 >> 4;
            if (num8 <= num10) {
               while (true) {
                  int num11 = num3 >> 4;
                  int num12 = num6 >> 4;
                  if (num11 <= num12) {
                     while (true) {
                        int num13 = num9;
                        if (num13 <= num7) {
                           while (true) {
                              ImmutableSnapshotSection immutableSnapshotSection = liveSections.computeAlt(ChunkSectionPos.asLong(num8, num13, num11));
                              if (immutableSnapshotSection != null) {
                                 ImmutableSnapshotSection immutableSnapshotSection2 = immutableSnapshotSection;
                                 boolean flag3 = false;
                                 flag = immutableSnapshotSection2.checkExtra();
                              } else {
                                 flag = false;
                              }

                              if (flag) {
                                 flag = true;
                                 break label64;
                              }

                              if (num13 == num7) {
                                 break;
                              }

                              num13++;
                           }
                        }

                        if (num11 == num12) {
                           break;
                        }

                        num11++;
                     }
                  }

                  if (num8 == num10) {
                     break;
                  }

                  num8++;
               }
            }

            flag = false;
         }

         if (flag) {
            return true;
         }
      }

      return false;
   }

   @Override
   public boolean matchesNext(int i, int j, int k, int l, int m, int n) {
      if ((this.getInt() & 2) != 0) {
         boolean flag;
         label64: {
            LiveSections liveSections = this;
            int num = i;
            int num2 = j;
            int num3 = k;
            int num4 = l;
            int num5 = m;
            int num6 = n;
            boolean flag2 = false;
            int num7 = num2 >> 4;
            int num8 = liveSections.yW;
            int num9 = Math.max(num7, num8);
            num8 = num5 >> 4;
            int num10 = liveSections.yX;
            num7 = Math.min(num8, num10);
            num8 = num >> 4;
            num10 = num4 >> 4;
            if (num8 <= num10) {
               while (true) {
                  int num11 = num3 >> 4;
                  int num12 = num6 >> 4;
                  if (num11 <= num12) {
                     while (true) {
                        int num13 = num9;
                        if (num13 <= num7) {
                           while (true) {
                              ImmutableSnapshotSection immutableSnapshotSection = liveSections.computeAlt(ChunkSectionPos.asLong(num8, num13, num11));
                              if (immutableSnapshotSection != null) {
                                 ImmutableSnapshotSection immutableSnapshotSection2 = immutableSnapshotSection;
                                 boolean flag3 = false;
                                 flag = immutableSnapshotSection2.checkAux();
                              } else {
                                 flag = false;
                              }

                              if (flag) {
                                 flag = true;
                                 break label64;
                              }

                              if (num13 == num7) {
                                 break;
                              }

                              num13++;
                           }
                        }

                        if (num11 == num12) {
                           break;
                        }

                        num11++;
                     }
                  }

                  if (num8 == num10) {
                     break;
                  }

                  num8++;
               }
            }

            flag = false;
         }

         if (flag) {
            return true;
         }
      }

      return false;
   }

   @Override
   public boolean matchesAlt(int i, int j, int k, int l, int m, int n) {
      if ((this.getInt() & 4) != 0) {
         boolean flag;
         label64: {
            LiveSections liveSections = this;
            int num = i;
            int num2 = j;
            int num3 = k;
            int num4 = l;
            int num5 = m;
            int num6 = n;
            boolean flag2 = false;
            int num7 = num2 >> 4;
            int num8 = liveSections.yW;
            int num9 = Math.max(num7, num8);
            num8 = num5 >> 4;
            int num10 = liveSections.yX;
            num7 = Math.min(num8, num10);
            num8 = num >> 4;
            num10 = num4 >> 4;
            if (num8 <= num10) {
               while (true) {
                  int num11 = num3 >> 4;
                  int num12 = num6 >> 4;
                  if (num11 <= num12) {
                     while (true) {
                        int num13 = num9;
                        if (num13 <= num7) {
                           while (true) {
                              ImmutableSnapshotSection immutableSnapshotSection = liveSections.computeAlt(ChunkSectionPos.asLong(num8, num13, num11));
                              if (immutableSnapshotSection != null) {
                                 ImmutableSnapshotSection immutableSnapshotSection2 = immutableSnapshotSection;
                                 boolean flag3 = false;
                                 flag = immutableSnapshotSection2.checkEx();
                              } else {
                                 flag = false;
                              }

                              if (flag) {
                                 flag = true;
                                 break label64;
                              }

                              if (num13 == num7) {
                                 break;
                              }

                              num13++;
                           }
                        }

                        if (num11 == num12) {
                           break;
                        }

                        num11++;
                     }
                  }

                  if (num8 == num10) {
                     break;
                  }

                  num8++;
               }
            }

            flag = false;
         }

         if (flag) {
            return true;
         }
      }

      return false;
   }

   @Override
   public boolean matchesSub(int i, int j, int k, int l, int m, int n) {
      if ((this.getInt() & 16) != 0) {
         boolean flag;
         label64: {
            LiveSections liveSections = this;
            int num = i;
            int num2 = j;
            int num3 = k;
            int num4 = l;
            int num5 = m;
            int num6 = n;
            boolean flag2 = false;
            int num7 = num2 >> 4;
            int num8 = liveSections.yW;
            int num9 = Math.max(num7, num8);
            num8 = num5 >> 4;
            int num10 = liveSections.yX;
            num7 = Math.min(num8, num10);
            num8 = num >> 4;
            num10 = num4 >> 4;
            if (num8 <= num10) {
               while (true) {
                  int num11 = num3 >> 4;
                  int num12 = num6 >> 4;
                  if (num11 <= num12) {
                     while (true) {
                        int num13 = num9;
                        if (num13 <= num7) {
                           while (true) {
                              ImmutableSnapshotSection immutableSnapshotSection = liveSections.computeAlt(ChunkSectionPos.asLong(num8, num13, num11));
                              if (immutableSnapshotSection != null) {
                                 ImmutableSnapshotSection immutableSnapshotSection2 = immutableSnapshotSection;
                                 boolean flag3 = false;
                                 flag = immutableSnapshotSection2.checkNext();
                              } else {
                                 flag = false;
                              }

                              if (flag) {
                                 flag = true;
                                 break label64;
                              }

                              if (num13 == num7) {
                                 break;
                              }

                              num13++;
                           }
                        }

                        if (num11 == num12) {
                           break;
                        }

                        num11++;
                     }
                  }

                  if (num8 == num10) {
                     break;
                  }

                  num8++;
               }
            }

            flag = false;
         }

         if (flag) {
            return true;
         }
      }

      return false;
   }

   @Override
   public boolean matches(int i, int j, int k, int l, int m, int n) {
      if ((this.getInt() & 8) != 0) {
         boolean flag;
         label64: {
            LiveSections liveSections = this;
            int num = i;
            int num2 = j;
            int num3 = k;
            int num4 = l;
            int num5 = m;
            int num6 = n;
            boolean flag2 = false;
            int num7 = num2 >> 4;
            int num8 = liveSections.yW;
            int num9 = Math.max(num7, num8);
            num8 = num5 >> 4;
            int num10 = liveSections.yX;
            num7 = Math.min(num8, num10);
            num8 = num >> 4;
            num10 = num4 >> 4;
            if (num8 <= num10) {
               while (true) {
                  int num11 = num3 >> 4;
                  int num12 = num6 >> 4;
                  if (num11 <= num12) {
                     while (true) {
                        int num13 = num9;
                        if (num13 <= num7) {
                           while (true) {
                              ImmutableSnapshotSection immutableSnapshotSection = liveSections.computeAlt(ChunkSectionPos.asLong(num8, num13, num11));
                              if (immutableSnapshotSection != null) {
                                 ImmutableSnapshotSection immutableSnapshotSection2 = immutableSnapshotSection;
                                 boolean flag3 = false;
                                 flag = immutableSnapshotSection2.check();
                              } else {
                                 flag = false;
                              }

                              if (flag) {
                                 flag = true;
                                 break label64;
                              }

                              if (num13 == num7) {
                                 break;
                              }

                              num13++;
                           }
                        }

                        if (num11 == num12) {
                           break;
                        }

                        num11++;
                     }
                  }

                  if (num8 == num10) {
                     break;
                  }

                  num8++;
               }
            }

            flag = false;
         }

         if (flag) {
            return true;
         }
      }

      return false;
   }

   @Override
   public boolean matchesExtra(int i, int j, int k, int l, int m, int n) {
      if (this.checkAlt()) {
         boolean flag;
         label64: {
            LiveSections liveSections = this;
            int num = i;
            int num2 = j;
            int num3 = k;
            int num4 = l;
            int num5 = m;
            int num6 = n;
            boolean flag2 = false;
            int num7 = num2 >> 4;
            int num8 = liveSections.yW;
            int num9 = Math.max(num7, num8);
            num8 = num5 >> 4;
            int num10 = liveSections.yX;
            num7 = Math.min(num8, num10);
            num8 = num >> 4;
            num10 = num4 >> 4;
            if (num8 <= num10) {
               while (true) {
                  int num11 = num3 >> 4;
                  int num12 = num6 >> 4;
                  if (num11 <= num12) {
                     while (true) {
                        int num13 = num9;
                        if (num13 <= num7) {
                           while (true) {
                              ImmutableSnapshotSection immutableSnapshotSection = liveSections.computeAlt(ChunkSectionPos.asLong(num8, num13, num11));
                              if (immutableSnapshotSection != null) {
                                 ImmutableSnapshotSection immutableSnapshotSection2 = immutableSnapshotSection;
                                 boolean flag3 = false;
                                 flag = immutableSnapshotSection2.checkMain();
                              } else {
                                 flag = false;
                              }

                              if (flag) {
                                 flag = true;
                                 break label64;
                              }

                              if (num13 == num7) {
                                 break;
                              }

                              num13++;
                           }
                        }

                        if (num11 == num12) {
                           break;
                        }

                        num11++;
                     }
                  }

                  if (num8 == num10) {
                     break;
                  }

                  num8++;
               }
            }

            flag = false;
         }

         if (flag) {
            return true;
         }
      }

      return false;
   }

   public final boolean matches(int i, int j, int k, int l, int m, int n, Function1<? super ImmutableSnapshotSection, Boolean> function1) {
      boolean flag = false;
      int num = j >> 4;
      int num2 = this.yW;
      int num3 = Math.max(num, num2);
      num2 = m >> 4;
      int num4 = this.yX;
      num = Math.min(num2, num4);
      num2 = i >> 4;
      num4 = l >> 4;
      if (num2 <= num4) {
         while (true) {
            int num5 = k >> 4;
            int num6 = n >> 4;
            if (num5 <= num6) {
               while (true) {
                  int num7 = num3;
                  if (num7 <= num) {
                     while (true) {
                        ImmutableSnapshotSection immutableSnapshotSection = this.computeAlt(ChunkSectionPos.asLong(num2, num7, num5));
                        if (immutableSnapshotSection != null ? (Boolean)function1.invoke(immutableSnapshotSection) : false) {
                           return true;
                        }

                        if (num7 == num) {
                           break;
                        }

                        num7++;
                     }
                  }

                  if (num5 == num6) {
                     break;
                  }

                  num5++;
               }
            }

            if (num2 == num4) {
               break;
            }

            num2++;
         }
      }

      return false;
   }

   @Override
   public void apply(@NotNull Function1<? super Long, Unit> function1) {
      Intrinsics.checkNotNullParameter(function1, "");
      LongOpenHashSet longOpenHashSet2 = new LongOpenHashSet();
      this.apply((k, s) -> computeUnit(longOpenHashSet2, function1, k, s));
      this.yO.applyNext((item0, item1) -> computeUnit(this, item0, item1));
   }

   @Override
   public void apply(@NotNull Function2<? super Long, ? super ImmutableSnapshotSection, Unit> function2) {
      Intrinsics.checkNotNullParameter(function2, "");
      ObjectIterator objectIterator = this.vT.long2ObjectEntrySet().fastIterator();

      while (objectIterator.hasNext()) {
         Entry mapEntry = (Entry)objectIterator.next();
         AtomicReferenceArray atomicReferenceArray = ((LiveSections.Region)mapEntry.getValue()).getAtomicReferenceArray();
         int num = 0;

         for (int num2 = atomicReferenceArray.length(); num < num2; num++) {
            Object obj = atomicReferenceArray.get(num);
            ImmutableSnapshotSection immutableSnapshotSection = obj instanceof ImmutableSnapshotSection ? (ImmutableSnapshotSection)obj : null;
            if ((obj instanceof ImmutableSnapshotSection ? (ImmutableSnapshotSection)obj : null) != null) {
               ImmutableSnapshotSection immutableSnapshotSection2 = immutableSnapshotSection;
               function2.invoke(SectionStore.vS.computeLong(mapEntry.getLongKey(), num), immutableSnapshotSection2);
            }
         }
      }
   }

   public static final Unit computeUnit(long l) {
      return Unit.INSTANCE;
   }

   public static final Unit computeUnit(IntArrayList intArrayList, int i) {
      intArrayList.add(i);
      return Unit.INSTANCE;
   }

   public static final int computeInt(int i, int j) {
      return j | i;
   }

   public static final Unit computeUnit(LiveSections arg, int i, int j) {
      arg.apply(arg.yO.computeInt(i, j, arg.yP));
      return Unit.INSTANCE;
   }

   public static final Unit computeUnit(LiveSections arg, long l, ImmutableSnapshotSection arg2) {
      Intrinsics.checkNotNullParameter(arg2, "");
      arg.apply(yN.computeInt(arg2));
      return Unit.INSTANCE;
   }

   public static final Unit computeUnit(LongOpenHashSet longOpenHashSet, Function1 function1, long l, ImmutableSnapshotSection arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      longOpenHashSet.add(l);
      function1.invoke(l);
      return Unit.INSTANCE;
   }

   public static final Unit computeUnit(LiveSections arg, LongOpenHashSet longOpenHashSet, Function1 function1, int i, int j) {
      int num = arg.yW;
      int num2 = arg.yX;
      if (num <= num2) {
         while (true) {
            long longVal = ChunkSectionPos.asLong(i, num, j);
            if (longOpenHashSet.add(longVal)) {
               function1.invoke(longVal);
            }

            if (num == num2) {
               break;
            }

            num++;
         }
      }

      return Unit.INSTANCE;
   }

   public static final class ChunkReload {
      @NotNull
      public final List<VoxelPos> ze;
      public final boolean zf;

      public ChunkReload(@NotNull List<VoxelPos> list, boolean bl) {
         super();
         Intrinsics.checkNotNullParameter(list, "");
         this.ze = list;
         this.zf = bl;
      }

      @NotNull
      public final List<VoxelPos> getList() {
         return this.ze;
      }

      public final boolean check() {
         return this.zf;
      }
   }

   public static final class Companion {
      public Companion() {
      }

      @NotNull
      public final Object getObject() {
         return LiveSections.za;
      }

      public final int computeInt(@NotNull ImmutableSnapshotSection arg) {
         Intrinsics.checkNotNullParameter(arg, "");
         byte byteVal = 0;
         if (arg.checkExtra()) {
            byteVal |= 1;
         }

         if (arg.checkAux()) {
            byteVal |= 2;
         }

         if (arg.checkEx()) {
            byteVal |= 4;
         }

         if (arg.check()) {
            byteVal |= 8;
         }

         if (arg.checkNext()) {
            byteVal |= 16;
         }

         if (arg.checkMain()) {
            byteVal |= 32;
         }

         return byteVal;
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }

   public static final class Region {
      @NotNull
      public final AtomicReferenceArray<Object> zg = new AtomicReferenceArray<>(128);
      @NotNull
      public final AtomicIntegerArray zh = new AtomicIntegerArray(128);

      @NotNull
      public final AtomicReferenceArray<Object> getAtomicReferenceArray() {
         return this.zg;
      }

      @NotNull
      public final AtomicIntegerArray getAtomicIntegerArray() {
         return this.zh;
      }
   }
}
