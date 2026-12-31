package kuro.neo.pathing.world.snapshot;

import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongCollection;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap.FastEntrySet;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.Arrays;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.world.TerrainJournal;
import net.minecraft.util.math.ChunkSectionPos;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SectionStore implements SectionSource {
   @NotNull
   public static final SectionStore.Companion vS = new SectionStore.Companion();
   @NotNull
   public final Long2ObjectOpenHashMap<ImmutableSnapshotSection[]> vT;
   public final int vU;
   public final int vV;
   public final int vW;
   public final int vX;
   public final int vY;
   @NotNull
   public final Lazy vZ;
   public static final int wa = 42;
   public static final int wb = 20;
   public static final int wc = 128;
   public static final long wd = -13194142679048L;
   @NotNull
   public static final SectionStore we = new SectionStore(new Long2ObjectOpenHashMap(), 0, 0, 0, 0, 0);

   public SectionStore(Long2ObjectOpenHashMap<ImmutableSnapshotSection[]> long2ObjectOpenHashMap, int i, int j, int k, int l, int m) {
      this.vT = long2ObjectOpenHashMap;
      this.vU = i;
      this.vV = j;
      this.vW = k;
      this.vX = l;
      this.vY = m;
      this.vZ = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> matches(this));
   }

   @Override
   public int getSize() {
      return this.vU;
   }

   public final int getIntMain() {
      return this.vV;
   }

   public final int getIntAlt() {
      return this.vW;
   }

   public final int getIntNext() {
      return this.vX;
   }

   public final int getInt() {
      return this.vY;
   }

   @Nullable
   @Override
   public ImmutableSnapshotSection computeAlt(long l) {
      ImmutableSnapshotSection[] immutableSnapshotSectionArr = (ImmutableSnapshotSection[])this.vT.get(vS.computeLong(l));
      return immutableSnapshotSectionArr != null ? immutableSnapshotSectionArr[vS.computeInt(l)] : null;
   }

   @Override
   public boolean matches(long l) {
      return this.computeAlt(l) != null;
   }

   @NotNull
   @Override
   public Object getObject() {
      return this;
   }

   @Nullable
   @Override
   public TerrainJournal getAlt() {
      return null;
   }

   @Override
   public boolean check() {
      return this.vV > 0;
   }

   @Override
   public boolean checkAlt() {
      return this.vW > 0;
   }

   @Override
   public boolean checkNext() {
      Lazy lazy2 = this.vZ;
      return (Boolean)lazy2.getValue();
   }

   @Override
   public void apply(@NotNull Function1<? super Long, Unit> function1) {
      Intrinsics.checkNotNullParameter(function1, "");
      SectionStore sectionStore = this;
      boolean flag = false;
      ObjectIterator objectIterator = sectionStore.getFastEntrySet().fastIterator();

      while (objectIterator.hasNext()) {
         Entry mapEntry = (Entry)objectIterator.next();
         ImmutableSnapshotSection[] immutableSnapshotSectionArr = (ImmutableSnapshotSection[])mapEntry.getValue();
         int num = 0;

         for (int num2 = immutableSnapshotSectionArr.length; num < num2; num++) {
            ImmutableSnapshotSection immutableSnapshotSection = immutableSnapshotSectionArr[num];
            if (immutableSnapshotSectionArr[num] != null) {
               long longVal = vS.computeLong(mapEntry.getLongKey(), num);
               boolean flag2 = false;
               function1.invoke(longVal);
            }
         }
      }
   }

   @Override
   public void apply(@NotNull Function2<? super Long, ? super ImmutableSnapshotSection, Unit> function2) {
      Intrinsics.checkNotNullParameter(function2, "");
      SectionStore sectionStore = this;
      boolean flag = false;
      ObjectIterator objectIterator = sectionStore.getFastEntrySet().fastIterator();

      while (objectIterator.hasNext()) {
         Entry mapEntry = (Entry)objectIterator.next();
         ImmutableSnapshotSection[] immutableSnapshotSectionArr = (ImmutableSnapshotSection[])mapEntry.getValue();
         int num = 0;

         for (int num2 = immutableSnapshotSectionArr.length; num < num2; num++) {
            ImmutableSnapshotSection immutableSnapshotSection = immutableSnapshotSectionArr[num];
            if (immutableSnapshotSectionArr[num] != null) {
               ImmutableSnapshotSection immutableSnapshotSection2 = immutableSnapshotSection;
               function2.invoke(vS.computeLong(mapEntry.getLongKey(), num), immutableSnapshotSection2);
            }
         }
      }
   }

   @Override
   public boolean matchesMain(int i, int j, int k, int l, int m, int n) {
      if (this.vV > 0) {
         boolean flag;
         label64: {
            SectionStore sectionStore = this;
            int num = i;
            int num2 = j;
            int num3 = k;
            int num4 = l;
            int num5 = m;
            int num6 = n;
            boolean flag2 = false;
            int num7 = num >> 4;
            int num8 = num4 >> 4;
            if (num7 <= num8) {
               while (true) {
                  int num9 = num3 >> 4;
                  int num10 = num6 >> 4;
                  if (num9 <= num10) {
                     while (true) {
                        int num11 = num2 >> 4;
                        int num12 = num5 >> 4;
                        if (num11 <= num12) {
                           while (true) {
                              ImmutableSnapshotSection immutableSnapshotSection = sectionStore.computeAlt(ChunkSectionPos.asLong(num7, num11, num9));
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

                              if (num11 == num12) {
                                 break;
                              }

                              num11++;
                           }
                        }

                        if (num9 == num10) {
                           break;
                        }

                        num9++;
                     }
                  }

                  if (num7 == num8) {
                     break;
                  }

                  num7++;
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
      SectionStore sectionStore = this;
      int num = i;
      int num2 = j;
      int num3 = k;
      int num4 = l;
      int num5 = m;
      int num6 = n;
      boolean flag = false;
      int num7 = num >> 4;
      int num8 = num4 >> 4;
      if (num7 <= num8) {
         while (true) {
            int num9 = num3 >> 4;
            int num10 = num6 >> 4;
            if (num9 <= num10) {
               while (true) {
                  int num11 = num2 >> 4;
                  int num12 = num5 >> 4;
                  if (num11 <= num12) {
                     while (true) {
                        ImmutableSnapshotSection immutableSnapshotSection = sectionStore.computeAlt(ChunkSectionPos.asLong(num7, num11, num9));
                        boolean flag2;
                        if (immutableSnapshotSection != null) {
                           ImmutableSnapshotSection immutableSnapshotSection2 = immutableSnapshotSection;
                           boolean flag3 = false;
                           flag2 = immutableSnapshotSection2.checkAux();
                        } else {
                           flag2 = false;
                        }

                        if (flag2) {
                           return true;
                        }

                        if (num11 == num12) {
                           break;
                        }

                        num11++;
                     }
                  }

                  if (num9 == num10) {
                     break;
                  }

                  num9++;
               }
            }

            if (num7 == num8) {
               break;
            }

            num7++;
         }
      }

      return false;
   }

   @Override
   public boolean matchesAlt(int i, int j, int k, int l, int m, int n) {
      if (this.vX > 0) {
         boolean flag;
         label64: {
            SectionStore sectionStore = this;
            int num = i;
            int num2 = j;
            int num3 = k;
            int num4 = l;
            int num5 = m;
            int num6 = n;
            boolean flag2 = false;
            int num7 = num >> 4;
            int num8 = num4 >> 4;
            if (num7 <= num8) {
               while (true) {
                  int num9 = num3 >> 4;
                  int num10 = num6 >> 4;
                  if (num9 <= num10) {
                     while (true) {
                        int num11 = num2 >> 4;
                        int num12 = num5 >> 4;
                        if (num11 <= num12) {
                           while (true) {
                              ImmutableSnapshotSection immutableSnapshotSection = sectionStore.computeAlt(ChunkSectionPos.asLong(num7, num11, num9));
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

                              if (num11 == num12) {
                                 break;
                              }

                              num11++;
                           }
                        }

                        if (num9 == num10) {
                           break;
                        }

                        num9++;
                     }
                  }

                  if (num7 == num8) {
                     break;
                  }

                  num7++;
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
      if (this.vY > 0) {
         boolean flag;
         label64: {
            SectionStore sectionStore = this;
            int num = i;
            int num2 = j;
            int num3 = k;
            int num4 = l;
            int num5 = m;
            int num6 = n;
            boolean flag2 = false;
            int num7 = num >> 4;
            int num8 = num4 >> 4;
            if (num7 <= num8) {
               while (true) {
                  int num9 = num3 >> 4;
                  int num10 = num6 >> 4;
                  if (num9 <= num10) {
                     while (true) {
                        int num11 = num2 >> 4;
                        int num12 = num5 >> 4;
                        if (num11 <= num12) {
                           while (true) {
                              ImmutableSnapshotSection immutableSnapshotSection = sectionStore.computeAlt(ChunkSectionPos.asLong(num7, num11, num9));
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

                              if (num11 == num12) {
                                 break;
                              }

                              num11++;
                           }
                        }

                        if (num9 == num10) {
                           break;
                        }

                        num9++;
                     }
                  }

                  if (num7 == num8) {
                     break;
                  }

                  num7++;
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
      SectionStore sectionStore = this;
      int num = i;
      int num2 = j;
      int num3 = k;
      int num4 = l;
      int num5 = m;
      int num6 = n;
      boolean flag = false;
      int num7 = num >> 4;
      int num8 = num4 >> 4;
      if (num7 <= num8) {
         while (true) {
            int num9 = num3 >> 4;
            int num10 = num6 >> 4;
            if (num9 <= num10) {
               while (true) {
                  int num11 = num2 >> 4;
                  int num12 = num5 >> 4;
                  if (num11 <= num12) {
                     while (true) {
                        ImmutableSnapshotSection immutableSnapshotSection = sectionStore.computeAlt(ChunkSectionPos.asLong(num7, num11, num9));
                        boolean flag2;
                        if (immutableSnapshotSection != null) {
                           ImmutableSnapshotSection immutableSnapshotSection2 = immutableSnapshotSection;
                           boolean flag3 = false;
                           flag2 = immutableSnapshotSection2.check();
                        } else {
                           flag2 = false;
                        }

                        if (flag2) {
                           return true;
                        }

                        if (num11 == num12) {
                           break;
                        }

                        num11++;
                     }
                  }

                  if (num9 == num10) {
                     break;
                  }

                  num9++;
               }
            }

            if (num7 == num8) {
               break;
            }

            num7++;
         }
      }

      return false;
   }

   @Override
   public boolean matchesExtra(int i, int j, int k, int l, int m, int n) {
      if (this.vW > 0) {
         boolean flag;
         label64: {
            SectionStore sectionStore = this;
            int num = i;
            int num2 = j;
            int num3 = k;
            int num4 = l;
            int num5 = m;
            int num6 = n;
            boolean flag2 = false;
            int num7 = num >> 4;
            int num8 = num4 >> 4;
            if (num7 <= num8) {
               while (true) {
                  int num9 = num3 >> 4;
                  int num10 = num6 >> 4;
                  if (num9 <= num10) {
                     while (true) {
                        int num11 = num2 >> 4;
                        int num12 = num5 >> 4;
                        if (num11 <= num12) {
                           while (true) {
                              ImmutableSnapshotSection immutableSnapshotSection = sectionStore.computeAlt(ChunkSectionPos.asLong(num7, num11, num9));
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

                              if (num11 == num12) {
                                 break;
                              }

                              num11++;
                           }
                        }

                        if (num9 == num10) {
                           break;
                        }

                        num9++;
                     }
                  }

                  if (num7 == num8) {
                     break;
                  }

                  num7++;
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
      int num = i >> 4;
      int num2 = l >> 4;
      if (num <= num2) {
         while (true) {
            int num3 = k >> 4;
            int num4 = n >> 4;
            if (num3 <= num4) {
               while (true) {
                  int num5 = j >> 4;
                  int num6 = m >> 4;
                  if (num5 <= num6) {
                     while (true) {
                        ImmutableSnapshotSection immutableSnapshotSection = this.computeAlt(ChunkSectionPos.asLong(num, num5, num3));
                        if (immutableSnapshotSection != null ? (Boolean)function1.invoke(immutableSnapshotSection) : false) {
                           return true;
                        }

                        if (num5 == num6) {
                           break;
                        }

                        num5++;
                     }
                  }

                  if (num3 == num4) {
                     break;
                  }

                  num3++;
               }
            }

            if (num == num2) {
               break;
            }

            num++;
         }
      }

      return false;
   }

   @NotNull
   public final SectionStore compute(long l, @NotNull ImmutableSnapshotSection arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      Long2ObjectOpenHashMap long2ObjectOpenHashMap2 = new Long2ObjectOpenHashMap(1);
      Long2ObjectOpenHashMap long2ObjectOpenHashMap3 = long2ObjectOpenHashMap2;
      SectionStore sectionStore = this;
      boolean flag = false;
      long2ObjectOpenHashMap3.put(l, arg);
      return sectionStore.compute((Long2ObjectMap<ImmutableSnapshotSection>)long2ObjectOpenHashMap2);
   }

   @NotNull
   public final SectionStore compute(@NotNull Long2ObjectMap<ImmutableSnapshotSection> long2ObjectMap) {
      Intrinsics.checkNotNullParameter(long2ObjectMap, "");
      if (long2ObjectMap.isEmpty()) {
         return this;
      }

      Long2ObjectOpenHashMap long2ObjectOpenHashMap2 = this.vT.clone();
      Intrinsics.checkNotNullExpressionValue(long2ObjectOpenHashMap2, "");
      Long2ObjectOpenHashMap long2ObjectOpenHashMap3 = long2ObjectOpenHashMap2;
      LongOpenHashSet longOpenHashSet = new LongOpenHashSet();
      int num = this.getSize();
      int num2 = this.vV;
      int num3 = this.vW;
      int num4 = this.vX;
      int num5 = this.vY;
      ObjectIterator objectIterator = long2ObjectMap.long2ObjectEntrySet().iterator();
      Intrinsics.checkNotNullExpressionValue(objectIterator, "");
      ObjectIterator objectIterator2 = objectIterator;

      while (objectIterator2.hasNext()) {
         Entry mapEntry = (Entry)objectIterator2.next();
         long longVal = vS.computeLong(mapEntry.getLongKey());
         ImmutableSnapshotSection[] var10000_sec;
         if (longOpenHashSet.add(longVal)) {
            label27: {
               var10000_sec = (ImmutableSnapshotSection[])long2ObjectOpenHashMap3.get(longVal);
               if (var10000_sec != null) {
                  var10000_sec = Arrays.copyOf(var10000_sec, var10000_sec.length);
                  Intrinsics.checkNotNullExpressionValue(var10000_sec, "");
                  if (var10000_sec != null) {
                     break label27;
                  }
               }

               var10000_sec = new ImmutableSnapshotSection[128];
            }

            ImmutableSnapshotSection[] immutableSnapshotSectionArr = var10000_sec;
            ImmutableSnapshotSection[] immutableSnapshotSectionArr2 = immutableSnapshotSectionArr;
            boolean flag = false;
            long2ObjectOpenHashMap3.put(longVal, immutableSnapshotSectionArr2);
            var10000_sec = immutableSnapshotSectionArr;
         } else {
            var10000_sec = (ImmutableSnapshotSection[])long2ObjectOpenHashMap3.get(longVal);
            Intrinsics.checkNotNull(var10000_sec);
         }

         ImmutableSnapshotSection[] immutableSnapshotSectionArr3 = var10000_sec;
         int num6 = vS.computeInt(mapEntry.getLongKey());
         ImmutableSnapshotSection immutableSnapshotSection = immutableSnapshotSectionArr3[num6];
         immutableSnapshotSectionArr3[num6] = (ImmutableSnapshotSection)mapEntry.getValue();
         if (immutableSnapshotSection == null) {
            num++;
         }

         num2 += vS.computeInt((ImmutableSnapshotSection)mapEntry.getValue()) - vS.computeInt(immutableSnapshotSection);
         num3 += vS.computeIntMain((ImmutableSnapshotSection)mapEntry.getValue()) - vS.computeIntMain(immutableSnapshotSection);
         num4 += vS.computeIntNext((ImmutableSnapshotSection)mapEntry.getValue()) - vS.computeIntNext(immutableSnapshotSection);
         num5 += vS.computeIntAlt((ImmutableSnapshotSection)mapEntry.getValue()) - vS.computeIntAlt(immutableSnapshotSection);
      }

      return new SectionStore(long2ObjectOpenHashMap3, num, num2, num3, num4, num5);
   }

   @NotNull
   public final SectionStore compute(@NotNull LongCollection longCollection) {
      Intrinsics.checkNotNullParameter(longCollection, "");
      if (longCollection.isEmpty()) {
         return this;
      }

      Long2ObjectOpenHashMap long2ObjectOpenHashMap2 = this.vT.clone();
      Intrinsics.checkNotNullExpressionValue(long2ObjectOpenHashMap2, "");
      Long2ObjectOpenHashMap long2ObjectOpenHashMap3 = long2ObjectOpenHashMap2;
      LongOpenHashSet longOpenHashSet = new LongOpenHashSet();
      int num = this.getSize();
      int num2 = this.vV;
      int num3 = this.vW;
      int num4 = this.vX;
      int num5 = this.vY;
      LongIterator longIterator = longCollection.iterator();
      Intrinsics.checkNotNullExpressionValue(longIterator, "");
      LongIterator longIterator2 = longIterator;

      while (longIterator2.hasNext()) {
         long longVal = longIterator2.nextLong();
         long longVal2 = vS.computeLong(longVal);
         ImmutableSnapshotSection[] immutableSnapshotSectionArr = (ImmutableSnapshotSection[])long2ObjectOpenHashMap3.get(longVal2);
         if (immutableSnapshotSectionArr != null) {
            ImmutableSnapshotSection[] immutableSnapshotSectionArr2 = immutableSnapshotSectionArr;
            ImmutableSnapshotSection[] immutableSnapshotSectionArr3;
            if (longOpenHashSet.add(longVal2)) {
               Object[] objArr = Arrays.copyOf(immutableSnapshotSectionArr2, immutableSnapshotSectionArr2.length);
               Intrinsics.checkNotNullExpressionValue(objArr, "");
               Object[] objArr2 = objArr;
               ImmutableSnapshotSection[] immutableSnapshotSectionArr4 = (ImmutableSnapshotSection[])objArr2;
               boolean flag = false;
               long2ObjectOpenHashMap3.put(longVal2, immutableSnapshotSectionArr4);
               immutableSnapshotSectionArr3 = (ImmutableSnapshotSection[])objArr2;
            } else {
               immutableSnapshotSectionArr3 = immutableSnapshotSectionArr2;
            }

            ImmutableSnapshotSection[] immutableSnapshotSectionArr5 = immutableSnapshotSectionArr3;
            int num6 = vS.computeInt(longVal);
            ImmutableSnapshotSection immutableSnapshotSection = immutableSnapshotSectionArr5[num6];
            if (immutableSnapshotSectionArr5[num6] != null) {
               ImmutableSnapshotSection immutableSnapshotSection2 = immutableSnapshotSection;
               immutableSnapshotSectionArr5[num6] = null;
               num--;
               num2 -= vS.computeInt(immutableSnapshotSection2);
               num3 -= vS.computeIntMain(immutableSnapshotSection2);
               num4 -= vS.computeIntNext(immutableSnapshotSection2);
               num5 -= vS.computeIntAlt(immutableSnapshotSection2);
            }
         }
      }

      LongIterator longIterator3 = longOpenHashSet.iterator();
      Intrinsics.checkNotNullExpressionValue(longIterator3, "");
      LongIterator longIterator4 = longIterator3;

      while (longIterator4.hasNext()) {
         long longVal3 = longIterator4.nextLong();
         ImmutableSnapshotSection[] immutableSnapshotSectionArr6 = (ImmutableSnapshotSection[])long2ObjectOpenHashMap3.get(longVal3);
         boolean flag2;
         if (immutableSnapshotSectionArr6 == null) {
            flag2 = false;
         } else {
            ImmutableSnapshotSection[] immutableSnapshotSectionArr7 = immutableSnapshotSectionArr6;
            boolean flag3 = false;
            int num7 = 0;
            int num8 = immutableSnapshotSectionArr7.length;

            boolean flag4 = false;
            while (true) {
               if (num7 >= num8) {
                  flag4 = true;
                  break;
               }

               ImmutableSnapshotSection immutableSnapshotSection3 = immutableSnapshotSectionArr7[num7];
               ImmutableSnapshotSection immutableSnapshotSection4 = immutableSnapshotSection3;
               boolean flag5 = false;
               if (immutableSnapshotSection4 != null) {
                  flag4 = false;
                  break;
               }

               num7++;
            }

            flag2 = flag4;
         }

         if (flag2) {
            long2ObjectOpenHashMap3.remove(longVal3);
         }
      }

      return new SectionStore(long2ObjectOpenHashMap3, num, num2, num3, num4, num5);
   }

   public final void applyAlt(@NotNull Function2<? super Long, ? super ImmutableSnapshotSection, Unit> function2) {
      Intrinsics.checkNotNullParameter(function2, "");
      boolean flag = false;
      ObjectIterator objectIterator = this.getFastEntrySet().fastIterator();

      while (objectIterator.hasNext()) {
         Entry mapEntry = (Entry)objectIterator.next();
         ImmutableSnapshotSection[] immutableSnapshotSectionArr = (ImmutableSnapshotSection[])mapEntry.getValue();
         int num = 0;

         for (int num2 = immutableSnapshotSectionArr.length; num < num2; num++) {
            ImmutableSnapshotSection immutableSnapshotSection = immutableSnapshotSectionArr[num];
            if (immutableSnapshotSectionArr[num] != null) {
               ImmutableSnapshotSection immutableSnapshotSection2 = immutableSnapshotSection;
               function2.invoke(vS.computeLong(mapEntry.getLongKey(), num), immutableSnapshotSection2);
            }
         }
      }
   }

   @PublishedApi
   public final FastEntrySet<ImmutableSnapshotSection[]> getFastEntrySet() {
      return this.vT.long2ObjectEntrySet();
   }

   public static final boolean matches(SectionStore arg) {
      boolean flag = false;
      SectionStore sectionStore = arg;
      boolean flag2 = false;
      ObjectIterator objectIterator = sectionStore.getFastEntrySet().fastIterator();

      while (objectIterator.hasNext()) {
         Entry mapEntry = (Entry)objectIterator.next();
         ImmutableSnapshotSection[] immutableSnapshotSectionArr = (ImmutableSnapshotSection[])mapEntry.getValue();
         int num = 0;

         for (int num2 = immutableSnapshotSectionArr.length; num < num2; num++) {
            ImmutableSnapshotSection immutableSnapshotSection = immutableSnapshotSectionArr[num];
            if (immutableSnapshotSectionArr[num] != null) {
               ImmutableSnapshotSection immutableSnapshotSection2 = immutableSnapshotSection;
               vS.computeLong(mapEntry.getLongKey(), num);
               ImmutableSnapshotSection immutableSnapshotSection3 = immutableSnapshotSection2;
               boolean flag3 = false;
               if (immutableSnapshotSection3.checkCore()) {
                  flag = true;
               }
            }
         }
      }

      return flag;
   }

   public static final class Companion {
      public Companion() {
      }

      @NotNull
      public final SectionStore get() {
         return SectionStore.we;
      }

      @NotNull
      public final SectionStore compute(@NotNull Map<Long, ImmutableSnapshotSection> map) {
         Intrinsics.checkNotNullParameter(map, "");
         SectionStore sectionStore = this.get();
         Long2ObjectOpenHashMap long2ObjectOpenHashMap2 = new Long2ObjectOpenHashMap(map.size());
         Long2ObjectOpenHashMap long2ObjectOpenHashMap3 = long2ObjectOpenHashMap2;
         SectionStore sectionStore2 = sectionStore;
         boolean flag = false;
         long2ObjectOpenHashMap3.putAll(map);
         return sectionStore2.compute((Long2ObjectMap<ImmutableSnapshotSection>)long2ObjectOpenHashMap2);
      }

      public final long computeLong(long l) {
         return l & -13194142679048L;
      }

      public final int computeInt(long l) {
         return (int)(l >>> 42 & 3L | (l >>> 20 & 3L) << 2 | (l & 7L) << 4);
      }

      @PublishedApi
      public final long computeLong(long l, int i) {
         return l | (long)(i & 3) << 42 | (long)(i >>> 2 & 3) << 20 | i >>> 4;
      }

      public final int computeInt(ImmutableSnapshotSection arg) {
         return (arg != null ? arg.checkExtra() : false) ? 1 : 0;
      }

      public final int computeIntMain(ImmutableSnapshotSection arg) {
         return (arg != null ? arg.checkMain() : false) ? 1 : 0;
      }

      public final int computeIntNext(ImmutableSnapshotSection arg) {
         return (arg != null ? arg.checkEx() : false) ? 1 : 0;
      }

      public final int computeIntAlt(ImmutableSnapshotSection arg) {
         return (arg != null ? arg.checkNext() : false) ? 1 : 0;
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
