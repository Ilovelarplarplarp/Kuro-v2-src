package kuro.neo.pathing.world.snapshot;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.physics.WaterPhysics;
import kuro.neo.pathing.world.CellClass;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkSectionPos;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ImmutableSnapshotSection {
   @NotNull
   public static final ImmutableSnapshotSection.Companion vs = new ImmutableSnapshotSection.Companion();
   @NotNull
   public final SnapshotBlockPhysics[] vt;
   @Nullable
   public final byte[] vu;
   @Nullable
   public final short[] vv;
   public boolean vw;
   public boolean vx;
   public boolean vy;
   public boolean vz;
   public boolean vA;
   public boolean vB;
   public boolean vC;
   public boolean vD;
   public boolean vE;
   public static final int vF = 256;

   public ImmutableSnapshotSection(SnapshotBlockPhysics[] args, byte[] bs, short[] ss) {
      this.vt = args;
      this.vu = bs;
      this.vv = ss;
      SnapshotBlockPhysics[] snapshotBlockPhysicsArr = this.vt;
      ImmutableSnapshotSection immutableSnapshotSection = this;
      boolean flag = false;
      int num = 0;
      int num2 = snapshotBlockPhysicsArr.length;

      boolean flag2;
      while (true) {
         if (num >= num2) {
            flag2 = false;
            break;
         }

         SnapshotBlockPhysics snapshotBlockPhysics = snapshotBlockPhysicsArr[num];
         SnapshotBlockPhysics snapshotBlockPhysics2 = snapshotBlockPhysics;
         boolean flag3 = false;
         if (snapshotBlockPhysics2.get_13().checkAux()) {
            flag2 = true;
            break;
         }

         num++;
      }

      boolean flag4 = flag2;
      immutableSnapshotSection.vw = flag4;
      snapshotBlockPhysicsArr = this.vt;
      immutableSnapshotSection = this;
      flag = false;
      num = 0;
      num2 = snapshotBlockPhysicsArr.length;

      while (true) {
         if (num >= num2) {
            flag2 = false;
            break;
         }

         SnapshotBlockPhysics snapshotBlockPhysics3 = snapshotBlockPhysicsArr[num];
         SnapshotBlockPhysics snapshotBlockPhysics4 = snapshotBlockPhysics3;
         boolean flag5 = false;
         if (snapshotBlockPhysics4.getExt() != null) {
            flag2 = true;
            break;
         }

         num++;
      }

      flag4 = flag2;
      immutableSnapshotSection.vx = flag4;
      snapshotBlockPhysicsArr = this.vt;
      immutableSnapshotSection = this;
      flag = false;
      num = 0;
      num2 = snapshotBlockPhysicsArr.length;

      while (true) {
         if (num >= num2) {
            flag2 = false;
            break;
         }

         SnapshotBlockPhysics snapshotBlockPhysics5 = snapshotBlockPhysicsArr[num];
         SnapshotBlockPhysics snapshotBlockPhysics6 = snapshotBlockPhysics5;
         boolean flag6 = false;
         WaterPhysics waterPhysics = snapshotBlockPhysics6.getExt();
         if ((waterPhysics != null ? waterPhysics.get() : null) != null) {
            flag2 = true;
            break;
         }

         num++;
      }

      flag4 = flag2;
      immutableSnapshotSection.vy = flag4;
      snapshotBlockPhysicsArr = this.vt;
      immutableSnapshotSection = this;
      flag = false;
      num = 0;
      num2 = snapshotBlockPhysicsArr.length;

      while (true) {
         if (num >= num2) {
            flag2 = false;
            break;
         }

         SnapshotBlockPhysics snapshotBlockPhysics7 = snapshotBlockPhysicsArr[num];
         SnapshotBlockPhysics snapshotBlockPhysics8 = snapshotBlockPhysics7;
         boolean flag7 = false;
         if (snapshotBlockPhysics8.checkMain()) {
            flag2 = true;
            break;
         }

         num++;
      }

      flag4 = flag2;
      immutableSnapshotSection.vz = flag4;
      snapshotBlockPhysicsArr = this.vt;
      immutableSnapshotSection = this;
      flag = false;
      num = 0;
      num2 = snapshotBlockPhysicsArr.length;

      while (true) {
         if (num >= num2) {
            flag2 = false;
            break;
         }

         SnapshotBlockPhysics snapshotBlockPhysics9 = snapshotBlockPhysicsArr[num];
         SnapshotBlockPhysics snapshotBlockPhysics10 = snapshotBlockPhysics9;
         boolean flag8 = false;
         if (snapshotBlockPhysics10.checkNext()) {
            flag2 = true;
            break;
         }

         num++;
      }

      flag4 = flag2;
      immutableSnapshotSection.vA = flag4;
      snapshotBlockPhysicsArr = this.vt;
      immutableSnapshotSection = this;
      flag = false;
      num = 0;
      num2 = snapshotBlockPhysicsArr.length;

      while (true) {
         if (num >= num2) {
            flag2 = false;
            break;
         }

         SnapshotBlockPhysics snapshotBlockPhysics11 = snapshotBlockPhysicsArr[num];
         SnapshotBlockPhysics snapshotBlockPhysics12 = snapshotBlockPhysics11;
         boolean flag9 = false;
         if (snapshotBlockPhysics12.check_10()) {
            flag2 = true;
            break;
         }

         num++;
      }

      flag4 = flag2;
      immutableSnapshotSection.vB = flag4;
      snapshotBlockPhysicsArr = this.vt;
      immutableSnapshotSection = this;
      flag = false;
      num = 0;
      num2 = snapshotBlockPhysicsArr.length;

      while (true) {
         if (num >= num2) {
            flag2 = false;
            break;
         }

         SnapshotBlockPhysics snapshotBlockPhysics13 = snapshotBlockPhysicsArr[num];
         SnapshotBlockPhysics snapshotBlockPhysics14 = snapshotBlockPhysics13;
         boolean flag10 = false;
         if (snapshotBlockPhysics14.get_10() != null) {
            flag2 = true;
            break;
         }

         num++;
      }

      flag4 = flag2;
      immutableSnapshotSection.vC = flag4;
      snapshotBlockPhysicsArr = this.vt;
      immutableSnapshotSection = this;
      flag = false;
      num = 0;
      num2 = snapshotBlockPhysicsArr.length;

      while (true) {
         if (num >= num2) {
            flag2 = false;
            break;
         }

         SnapshotBlockPhysics snapshotBlockPhysics15 = snapshotBlockPhysicsArr[num];
         SnapshotBlockPhysics snapshotBlockPhysics16 = snapshotBlockPhysics15;
         boolean flag11 = false;
         if (snapshotBlockPhysics16.getExt() != null || snapshotBlockPhysics16.getCore().checkAlt() && !snapshotBlockPhysics16.get_13().checkAux()) {
            flag2 = true;
            break;
         }

         num++;
      }

      flag4 = flag2;
      immutableSnapshotSection.vD = flag4;
      snapshotBlockPhysicsArr = this.vt;
      immutableSnapshotSection = this;
      flag = false;
      num = 0;
      num2 = snapshotBlockPhysicsArr.length;

      while (true) {
         if (num >= num2) {
            flag2 = false;
            break;
         }

         SnapshotBlockPhysics snapshotBlockPhysics17 = snapshotBlockPhysicsArr[num];
         SnapshotBlockPhysics snapshotBlockPhysics18 = snapshotBlockPhysics17;
         boolean flag12 = false;
         if (snapshotBlockPhysics18.get_11() != null) {
            flag2 = true;
            break;
         }

         num++;
      }

      flag4 = flag2;
      immutableSnapshotSection.vE = flag4;
   }

   public final int getInt() {
      return this.vt.length;
   }

   public final boolean checkExtra() {
      return this.vw;
   }

   public final boolean checkAux() {
      return this.vx;
   }

   public final boolean checkEx() {
      return this.vy;
   }

   public final boolean check() {
      return this.vz;
   }

   public final boolean checkNext() {
      return this.vA;
   }

   public final boolean checkAlt() {
      return this.vB;
   }

   public final boolean checkSub() {
      return this.vC;
   }

   public final boolean checkMain() {
      return this.vD;
   }

   public final boolean checkCore() {
      return this.vE;
   }

   public final int getIntAlt() {
      return this.vu != null ? this.vu.length : (this.vv != null ? this.vv.length * 2 : 0);
   }

   @NotNull
   public final SnapshotBlockPhysics compute(int i, int j, int k) {
      return this.compute(vs.computeInt(i, j, k));
   }

   @NotNull
   public final ImmutableSnapshotSection compute(int i, int j, int k, @NotNull SnapshotBlockPhysics arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      int num = vs.computeInt(i, j, k);
      if (Intrinsics.areEqual(this.compute(num), arg)) {
         return this;
      }

      byte[] byteValArr = this.vu;
      if (this.vu == null) {
         byteValArr = this.vt.length == 1 ? new byte[4096] : null;
      }

      byte[] byteValArr2 = byteValArr;
      int num2 = ArraysKt.indexOf(this.vt, arg);
      if (byteValArr2 != null && (num2 >= 0 || this.vt.length < 256)) {
         if (byteValArr2 == this.vu) {
            byteValArr = Arrays.copyOf(byteValArr2, byteValArr2.length);
            Intrinsics.checkNotNullExpressionValue(byteValArr, "");
         } else {
            byteValArr = byteValArr2;
         }

         byte[] byteValArr3 = byteValArr;
         byteValArr3[num] = (byte)(num2 >= 0 ? num2 : this.vt.length);
         return new ImmutableSnapshotSection(num2 >= 0 ? this.vt : (SnapshotBlockPhysics[])ArraysKt.plus(this.vt, arg), byteValArr3, null);
      } else {
         ImmutableSnapshotSection.Builder builder = new ImmutableSnapshotSection.Builder(this);
         ImmutableSnapshotSection.Builder builder2 = builder;
         boolean flag = false;
         builder2.applyAlt(i, j, k, arg);
         return ImmutableSnapshotSection.Builder.compute(builder, null, 1, null);
      }
   }

   public final void apply(@NotNull ImmutableSnapshotSection arg, @NotNull Function1<? super Integer, Unit> function1) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(function1, "");
      if (this.vt.length == 1 && arg.vt.length == 1) {
         if (!Intrinsics.areEqual(this.vt[0], arg.vt[0])) {
            for (int num = 0; num < 4096; num++) {
               function1.invoke(num);
            }
         }
      } else {
         for (int num2 = 0; num2 < 4096; num2++) {
            if (!Intrinsics.areEqual(this.compute(num2), arg.compute(num2))) {
               function1.invoke(num2);
            }
         }
      }
   }

   public final SnapshotBlockPhysics compute(int i) {
      if (this.vt.length == 1) {
         return this.vt[0];
      }

      byte[] byteValArr = this.vu;
      if (byteValArr != null) {
         byte[] byteValArr2 = byteValArr;
         boolean flag = false;
         return this.vt[byteValArr2[i] & 0xFF];
      }

      if (this.vv == null) {
         throw new IllegalStateException("Non-uniform snapshot section has no indices".toString());
      }

      short[] var2_sh = this.vv;
      return this.vt[var2_sh[i] & 65535];
   }

   public final void apply(@NotNull long[][] ls) {
      Intrinsics.checkNotNullParameter(ls, "");
      if (this.vt.length == 1) {
         this.vt[0].getSub().apply(ls);
      } else {
         int num = 0;
         int num2 = this.vt.length;
         CellClass[] cellClassArr = new CellClass[num2];

         while (num < num2) {
            int num3 = num;
            cellClassArr[num3] = this.vt[num3].getSub();
            num++;
         }

         CellClass[] cellClassArr2 = cellClassArr;
         byte[] byteValArr = this.vu;
         if (byteValArr != null) {
            for (int num4 = 0; num4 < 4096; num4++) {
               cellClassArr2[byteValArr[num4] & 0xFF].apply(ls, num4);
            }
         } else {
            if (this.vv == null) {
               throw new IllegalStateException("Non-uniform snapshot section has no indices".toString());
            }

            short[] shortValArr = this.vv;

            for (int num5 = 0; num5 < 4096; num5++) {
               cellClassArr2[shortValArr[num5] & 65535].apply(ls, num5);
            }
         }
      }
   }

   public ImmutableSnapshotSection(SnapshotBlockPhysics[] args, byte[] bs, short[] ss, DefaultConstructorMarker defaultConstructorMarker) {
      this(args, bs, ss);
   }

   public static final class Builder {
      @NotNull
      public SnapshotBlockPhysics[] vG;
      public int vH;

      public Builder() {
         int num = 0;
         SnapshotBlockPhysics[] snapshotBlockPhysicsArr = new SnapshotBlockPhysics[4096];
         ImmutableSnapshotSection.Builder builder = this;

         while (num < 4096) {
            int num2 = num;
            snapshotBlockPhysicsArr[num2] = SnapshotBlockPhysics.wo.get();
            num++;
         }

         builder.vG = snapshotBlockPhysicsArr;
      }

      public Builder(@NotNull ImmutableSnapshotSection arg) {
         this();
         Intrinsics.checkNotNullParameter(arg, "");

         for (int snapshotBlockPhysicsArr = 0; snapshotBlockPhysicsArr < 4096; snapshotBlockPhysicsArr++) {
            this.vG[snapshotBlockPhysicsArr] = arg.compute(snapshotBlockPhysicsArr);
         }
      }

      public final void apply(int i, int j, int k, @NotNull SnapshotBlockPhysics arg) {
         Intrinsics.checkNotNullParameter(arg, "");
         this.vG[ImmutableSnapshotSection.vs.computeInt(i, j, k)] = arg;
         int num3 = this.vH++;
      }

      public final void applyAlt(int i, int j, int k, @NotNull SnapshotBlockPhysics arg) {
         Intrinsics.checkNotNullParameter(arg, "");
         this.vG[ImmutableSnapshotSection.vs.computeInt(i, j, k)] = arg;
      }

      public final void apply(@NotNull SnapshotBlockPhysics arg) {
         Intrinsics.checkNotNullParameter(arg, "");
         java.util.Arrays.fill(this.vG, arg);
         this.vH = 4096;
      }

      @NotNull
      public final ImmutableSnapshotSection compute(@Nullable Integer integer) {
         if (integer != null) {
            int num2 = integer.intValue();
            boolean builder = false;
            if (this.vH != num2) {
               boolean num3 = false;
               String str = "Snapshot section captured " + this.vH + " cells, expected " + num2;
               throw new IllegalArgumentException(str.toString());
            }
         }

         ArrayList snapshotBlockPhysicsArr = new ArrayList();
         HashMap map2 = new HashMap();
         int[] numArr = new int[4096];
         SnapshotBlockPhysics[] snapshotBlockPhysicsArr2 = this.vG;
         boolean flag = false;
         int num4 = 0;
         int num5 = 0;

         for (int num6 = snapshotBlockPhysicsArr2.length; num5 < num6; num5++) {
            SnapshotBlockPhysics snapshotBlockPhysics = snapshotBlockPhysicsArr2[num5];
            int num7 = num4++;
            SnapshotBlockPhysics snapshotBlockPhysics2 = snapshotBlockPhysics;
            int num8 = num7;
            boolean flag2 = false;
            int[] numArr2 = numArr;
            int num9 = num8;
            Map map3 = map2;
            SnapshotBlockPhysics snapshotBlockPhysics3 = snapshotBlockPhysics2;
            boolean flag3 = false;
            Object obj = map3.get(snapshotBlockPhysics3);
            Object obj2;
            if (obj == null) {
               int num10 = num8;
               int[] numArr3 = numArr;
               boolean flag4 = false;
               snapshotBlockPhysicsArr.add(snapshotBlockPhysics2);
               Integer numObj = CollectionsKt.getLastIndex(snapshotBlockPhysicsArr);
               numArr2 = numArr3;
               num9 = num10;
               Integer numObj2 = numObj;
               map3.put(snapshotBlockPhysics3, numObj2);
               obj2 = numObj2;
            } else {
               obj2 = obj;
            }

            numArr2[num9] = ((Number)obj2).intValue();
         }

         if (snapshotBlockPhysicsArr.size() == 1) {
            snapshotBlockPhysicsArr2 = new SnapshotBlockPhysics[1];
            Object obj3 = snapshotBlockPhysicsArr.get(0);
            Intrinsics.checkNotNullExpressionValue(obj3, "");
            snapshotBlockPhysicsArr2[0] = (SnapshotBlockPhysics)obj3;
            return new ImmutableSnapshotSection(snapshotBlockPhysicsArr2, null, null, null);
         }

         if (snapshotBlockPhysicsArr.size() <= 256) {
            Collection coll = snapshotBlockPhysicsArr;
            flag = false;
            Collection coll2 = coll;
            SnapshotBlockPhysics[] snapshotBlockPhysicsArr3 = (SnapshotBlockPhysics[])coll2.toArray(new SnapshotBlockPhysics[0]);
            int num11 = 0;
            byte[] byteValArr = new byte[4096];
            SnapshotBlockPhysics[] snapshotBlockPhysicsArr4 = snapshotBlockPhysicsArr3;

            while (num11 < 4096) {
               num4 = num11;
               byteValArr[num4] = (byte)numArr[num4];
               num11++;
            }

            Object obj4 = null;
            Object obj5 = null;
            byte[] byteValArr2 = byteValArr;
            SnapshotBlockPhysics[] snapshotBlockPhysicsArr5 = snapshotBlockPhysicsArr4;
            return new ImmutableSnapshotSection(snapshotBlockPhysicsArr5, byteValArr2, (short[])obj5, (DefaultConstructorMarker)obj4);
         } else {
            Collection coll3 = snapshotBlockPhysicsArr;
            flag = false;
            Collection coll4 = coll3;
            SnapshotBlockPhysics[] snapshotBlockPhysicsArr6 = (SnapshotBlockPhysics[])coll4.toArray(new SnapshotBlockPhysics[0]);
            int num12 = 0;
            short[] shortValArr = new short[4096];
            Object obj6 = null;
            SnapshotBlockPhysics[] snapshotBlockPhysicsArr7 = snapshotBlockPhysicsArr6;

            while (num12 < 4096) {
               num4 = num12;
               shortValArr[num4] = (short)numArr[num4];
               num12++;
            }

            Object obj7 = null;
            short[] shortValArr2 = shortValArr;
            Object obj8 = obj6;
            SnapshotBlockPhysics[] snapshotBlockPhysicsArr8 = snapshotBlockPhysicsArr7;
            return new ImmutableSnapshotSection(snapshotBlockPhysicsArr8, (byte[])obj8, shortValArr2, (DefaultConstructorMarker)obj7);
         }
      }

      public static ImmutableSnapshotSection compute(ImmutableSnapshotSection.Builder arg, Integer integer, int i, Object object) {
         if ((i & 1) != 0) {
            integer = null;
         }

         return arg.compute(integer);
      }
   }

   public static final class Companion {
      public Companion() {
      }

      @NotNull
      public final ImmutableSnapshotSection compute(@NotNull SnapshotBlockPhysics arg) {
         Intrinsics.checkNotNullParameter(arg, "");
         SnapshotBlockPhysics[] snapshotBlockPhysicsArr = new SnapshotBlockPhysics[]{arg};
         return new ImmutableSnapshotSection(snapshotBlockPhysicsArr, null, null, null);
      }

      @NotNull
      public final ImmutableSnapshotSection compute(@NotNull SnapshotBlockPhysics[] args, @NotNull int[] is) {
         Intrinsics.checkNotNullParameter(args, "");
         Intrinsics.checkNotNullParameter(is, "");
         ImmutableSnapshotSection immutableSnapshotSection;
         if (args.length == 1) {
            immutableSnapshotSection = this.compute(args[0]);
         } else if (args.length <= 256) {
            int num = 0;
            byte[] byteValArr = new byte[4096];
            SnapshotBlockPhysics[] snapshotBlockPhysicsArr2 = args;

            while (num < 4096) {
               int num2 = num;
               byteValArr[num2] = (byte)is[num2];
               num++;
            }

            Object obj = null;
            Object obj2 = null;
            byte[] byteValArr2 = byteValArr;
            SnapshotBlockPhysics[] snapshotBlockPhysicsArr3 = snapshotBlockPhysicsArr2;
            immutableSnapshotSection = new ImmutableSnapshotSection(snapshotBlockPhysicsArr3, byteValArr2, (short[])obj2, (DefaultConstructorMarker)obj);
         } else {
            int num3 = 0;
            short[] shortValArr = new short[4096];
            Object obj3 = null;
            SnapshotBlockPhysics[] snapshotBlockPhysicsArr4 = args;

            while (num3 < 4096) {
               int num4 = num3;
               shortValArr[num4] = (short)is[num4];
               num3++;
            }

            Object obj4 = null;
            short[] shortValArr2 = shortValArr;
            Object obj5 = obj3;
            SnapshotBlockPhysics[] snapshotBlockPhysicsArr5 = snapshotBlockPhysicsArr4;
            immutableSnapshotSection = new ImmutableSnapshotSection(snapshotBlockPhysicsArr5, (byte[])obj5, shortValArr2, (DefaultConstructorMarker)obj4);
         }

         return immutableSnapshotSection;
      }

      @NotNull
      public final Map<Long, ImmutableSnapshotSection> computeMap(@NotNull Map<BlockPos, SnapshotBlockPhysics> map) {
         Intrinsics.checkNotNullParameter(map, "");
         HashMap snapshotBlockPhysicsArr = new HashMap();
         Map num = map;
         boolean byteValArr = false;

         for (Entry snapshotBlockPhysicsArr2 : (Iterable<Entry>)num.entrySet()) {
            Entry obj3 = snapshotBlockPhysicsArr2;
            boolean obj = false;
            BlockPos obj2 = (BlockPos)obj3.getKey();
            SnapshotBlockPhysics byteValArr2 = (SnapshotBlockPhysics)obj3.getValue();
            Map snapshotBlockPhysicsArr3 = snapshotBlockPhysicsArr;
            Long obj4 = ChunkSectionPos.toLong(obj2);
            boolean shortValArr2 = false;
            Object obj5 = snapshotBlockPhysicsArr3.get(obj4);
            Object immutableSnapshotSection;
            if (obj5 == null) {
               boolean snapshotBlockPhysicsArr5 = false;
               ImmutableSnapshotSection.Builder builder = new ImmutableSnapshotSection.Builder();
               snapshotBlockPhysicsArr3.put(obj4, builder);
               immutableSnapshotSection = builder;
            } else {
               immutableSnapshotSection = obj5;
            }

            ((ImmutableSnapshotSection.Builder)immutableSnapshotSection).apply(obj2.getX(), obj2.getY(), obj2.getZ(), byteValArr2);
         }

         num = snapshotBlockPhysicsArr;
         byteValArr = false;
         Map map2 = num;
         Map map3 = new LinkedHashMap(MapsKt.mapCapacity(num.size()));
         boolean flag = false;
         Iterable items = map2.entrySet();
         Map map4 = map3;
         boolean flag2 = false;

         for (Object obj6 : items) {
            Entry mapEntry = (Entry)obj6;
            Map map5 = map4;
            boolean flag3 = false;
            Object obj7 = mapEntry.getKey();
            Entry num3 = (Entry)obj6;
            Object obj8 = obj7;
            Map snapshotBlockPhysicsArr4 = map5;
            boolean shortValArr = false;
            ImmutableSnapshotSection.Builder num4 = (ImmutableSnapshotSection.Builder)num3.getValue();
            ImmutableSnapshotSection immutableSnapshotSection2 = ImmutableSnapshotSection.Builder.compute(num4, null, 1, null);
            snapshotBlockPhysicsArr4.put(obj8, immutableSnapshotSection2);
         }

         return map4;
      }

      public final int computeInt(int i, int j, int k) {
         return (j & 15) << 8 | (k & 15) << 4 | i & 15;
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
