package kuro.neo.pathing.search;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.PriorityQueue;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kuro.core.CoreComponent11;
import kuro.neo.pathing.actions.CoarseEdge;
import kuro.neo.pathing.actions.MotionConstraints;
import kuro.neo.pathing.actions.TrajectoryDecision;
import kuro.neo.pathing.coarse.ValueField;
import kuro.neo.pathing.core.HorizontalPoint2;
import kuro.neo.pathing.core.HorizontalPoint3;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.physics.MovementSimulationState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Frontier {
   @NotNull
   public static final Frontier.Companion ax = new Frontier.Companion();
   @NotNull
   public final ValueField ay;
   @NotNull
   public final MotionConstraints az;
   @NotNull
   public final SearchConfig aA;
   @NotNull
   public Map<Stance, Integer> aB;
   public final int aC;
   @NotNull
   public final PriorityQueue<Frontier.OpenEntry> aD;
   @NotNull
   public final ArrayList<Frontier.OpenEntry> aE;
   @NotNull
   public final ArrayList<Frontier.BlockedAttempt> aF;
   @NotNull
   public final HashMap<AnchorKey, List<ValueAnchor3>> aG;
   public int aH;
   public long aI;
   public int aJ;
   public int aK;
   public int aL;
   @Nullable
   public ValueAnchor3 aM;
   public int aN;
   public int aO;
   @Deprecated
   public static final int aP = 8;
   @Deprecated
   public static final double aQ = 0.01;
   @Deprecated
   public static final double aR = 0.25;
   @Deprecated
   public static final double aS = 0.075;
   @Deprecated
   public static final double aT = 30.0;
   @Deprecated
   public static final double aU = 0.02;
   @Deprecated
   public static final double aV = 0.15;

   public Frontier(@NotNull ValueField arg, @NotNull MotionConstraints arg2, @NotNull SearchConfig arg3, @NotNull Map<Stance, Integer> map, int i) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      Intrinsics.checkNotNullParameter(map, "");
      this.ay = arg;
      this.az = arg2;
      this.aA = arg3;
      this.aB = map;
      this.aC = i;
      this.aD = new PriorityQueue<>(Frontier::computeInt);
      this.aE = new ArrayList<>();
      this.aF = new ArrayList<>();
      this.aG = new HashMap<>();
      this.aH = this.aA.getInt_12();
      this.aN = this.aC > 0 ? this.aC : Integer.MAX_VALUE;
   }

   public final boolean checkAlt() {
      return this.aD.isEmpty() && this.aE.isEmpty();
   }

   public final boolean checkNext() {
      return !this.aF.isEmpty();
   }

   public final boolean checkExtra() {
      return !this.aD.isEmpty();
   }

   public final boolean checkSub() {
      return !this.aE.isEmpty();
   }

   @NotNull
   public final List<Frontier.OpenEntry> getList() {
      return this.aE;
   }

   public final int getIntSub() {
      return this.aD.size();
   }

   public final int getIntMain() {
      return this.aF.size();
   }

   public final int getIntAlt() {
      return this.aJ;
   }

   public final int getIntNext() {
      return this.aK;
   }

   public final int getIntCore() {
      return this.aE.size();
   }

   @NotNull
   public final List<Frontier.OpenEntry> getListAlt() {
      return CollectionsKt.toList(this.aD);
   }

   @Nullable
   public final Frontier.OpenEntry compute(int i) {
      Frontier.OpenEntry openEntry = this.aD.peek();
      if (openEntry == null) {
         return null;
      }

      Frontier.OpenEntry openEntry2 = openEntry;
      if (openEntry2.get().getInt() > i) {
         return openEntry2;
      }

      Frontier.OpenEntry openEntry3 = null;
      Iterator iter = this.aD.iterator();
      Intrinsics.checkNotNullExpressionValue(iter, "");
      Iterator iter2 = iter;

      while (iter2.hasNext()) {
         Frontier.OpenEntry openEntry4 = (Frontier.OpenEntry)iter2.next();
         if (openEntry4.get().getInt() > i && (openEntry3 == null || openEntry4.getDouble() < openEntry3.getDouble())) {
            openEntry3 = openEntry4;
         }
      }

      return openEntry3;
   }

   public final int getIntExtra() {
      return this.aL;
   }

   @Nullable
   public final ValueAnchor3 getAlt() {
      return this.aM;
   }

   public final int getInt() {
      return this.aN;
   }

   public final boolean matches(@NotNull ValueAnchor3 arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      boolean flag;
      if (this.aM != null) {
         ValueAnchor3 valueAnchor3 = this.aM;
         boolean flag2 = false;
         flag = arg.matches(valueAnchor3);
      } else {
         flag = true;
      }

      return flag;
   }

   public final void apply(@NotNull Publications arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      Integer numObj = arg.getInteger();
      if (numObj != null) {
         int num = numObj;
         arg.update();
         Publication publication = arg.getMain();
         if (publication != null) {
            Publication publication2 = publication;
            int num2 = RangesKt.coerceAtMost(num, publication2.getNext().getInt());
            if (num2 > publication2.get().getInt()) {
               ValueAnchor3 valueAnchor3;
               if (this.aM != null) {
                  ValueAnchor3 valueAnchor32 = this.aM;
                  ValueAnchor3 valueAnchor33 = valueAnchor32;
                  boolean flag = false;
                  valueAnchor3 = valueAnchor33 == publication2.getNext() || arg.computeInt(valueAnchor33) >= num2 + 3 ? valueAnchor32 : null;
               } else {
                  valueAnchor3 = null;
               }

               ValueAnchor3 valueAnchor34 = valueAnchor3;
               if (valueAnchor34 == null) {
                  this.applyAlt(publication2.compute(num2 + 20));
               }
            } else {
               ValueAnchor3 valueAnchor35 = publication2.get().compute(num2);
               if (valueAnchor35 != null) {
                  ValueAnchor3 valueAnchor36 = valueAnchor35;
                  ValueAnchor3 valueAnchor37 = this.aM;
                  if (valueAnchor37 == null || valueAnchor36 != valueAnchor37 && valueAnchor36.matches(valueAnchor37)) {
                     this.applyAlt(valueAnchor36);
                  }
               }
            }
         }
      }
   }

   public final void applyAlt(@NotNull ValueAnchor3 arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      this.aM = arg;
      this.applySub(arg);
      this.applyNext(arg);
      if (this.aC > 0) {
         this.aN = arg.getInt() + this.aC;
      }

      this.apply(arg, this.aN);
   }

   public final boolean checkMain() {
      return this.aH < this.aA.getInt_12() * 8;
   }

   public final void updateMain() {
      this.aH *= 2;
   }

   public final boolean check() {
      if (this.aC > 0 && !this.aE.isEmpty()) {
         int num = this.aD.size();
         this.aN = this.aN + this.aC;
         this.apply(this.aM, this.aN);
         return this.aD.size() > num;
      } else {
         return false;
      }
   }

   @Nullable
   public final Frontier.OpenEntry get() {
      return this.aD.poll();
   }

   public final void apply(@NotNull Frontier.OpenEntry arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      this.aE.add(arg);
   }

   public final void applyNext(@NotNull ValueAnchor3 arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      if (this.matches(arg)) {
         PriorityQueue<Frontier.OpenEntry> priorityQueue = this.aD;
         boolean flag = false;
         boolean flag2;
         if (priorityQueue instanceof Collection && priorityQueue.isEmpty()) {
            flag2 = false;
         } else {
            label44: {
               for (Object obj : priorityQueue) {
                  Frontier.OpenEntry openEntry = (Frontier.OpenEntry)obj;
                  boolean flag3 = false;
                  if (openEntry.get() == arg) {
                     flag2 = true;
                     break label44;
                  }
               }

               flag2 = false;
            }
         }

         if (!flag2) {
            this.apply(arg);
         }
      }
   }

   public final void apply(@NotNull ValueAnchor3 arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      Double dObj = ValueAnchor2.computeDouble(this.ay, arg);
      double dVal = dObj.doubleValue();
      boolean flag = false;
      Double dObj2 = Math.abs(dVal) <= Double.MAX_VALUE ? dObj : null;
      if (dObj2 != null) {
         double dVal2 = dObj2;
         this.aD.add(compute(this, arg, dVal2, 0L, 4, null));
      }
   }

   public final void applySub(ValueAnchor3 arg) {
      Iterable items = this.aD;
      ArrayList list = new ArrayList();
      boolean flag = false;

      for (Object obj : items) {
         Frontier.OpenEntry openEntry = (Frontier.OpenEntry)obj;
         boolean flag2 = false;
         if (openEntry.get().matches(arg)) {
            list.add(obj);
         }
      }

      ArrayList list2 = list;
      this.aD.clear();
      this.aD.addAll(list2);
      this.aF.removeIf(item -> !matches(arg, item));
   }

   public final void updateSub() {
      this.aD.clear();
      this.aE.clear();
      this.aF.clear();
      this.aG.clear();
   }

   public final void applyMain(@NotNull ValueAnchor3 arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      Iterable items = this.aD;
      ArrayList list = new ArrayList();
      boolean flag = false;

      for (Object obj : items) {
         Frontier.OpenEntry openEntry = (Frontier.OpenEntry)obj;
         boolean flag2 = false;
         if (!matchesAlt(arg, openEntry.get())) {
            list.add(obj);
         }
      }

      ArrayList list2 = list;
      this.aD.clear();
      this.aD.addAll(list2);
      this.aE.removeIf(item -> matches(arg, item));
      this.aF.removeIf(item -> matchesAlt(arg, item));
      this.update();
   }

   public final void apply(@NotNull ValueAnchor3 arg, @NotNull TrajectoryDecision arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      this.aF.add(new Frontier.BlockedAttempt(arg, arg2));
   }

   public final void apply(@NotNull Map<Stance, Integer> map) {
      Intrinsics.checkNotNullParameter(map, "");
      this.aB = map;
      this.aL = 0;
      Iterable items = this.aD;
      boolean flag = false;

      for (Object obj : items) {
         Frontier.OpenEntry openEntry = (Frontier.OpenEntry)obj;
         boolean flag2 = false;
         this.aL = Math.max(this.aL, this.computeInt(openEntry.get().getMain()));
      }

      items = this.aE;
      flag = false;

      for (Object obj2 : items) {
         Frontier.OpenEntry openEntry2 = (Frontier.OpenEntry)obj2;
         boolean flag3 = false;
         this.aL = Math.max(this.aL, this.computeInt(openEntry2.get().getMain()));
      }

      if (this.aM != null) {
         ValueAnchor3 valueAnchor3 = this.aM;
         boolean flag4 = false;
         this.aL = Math.max(this.aL, this.computeInt(valueAnchor3.getMain()));
      }

      this.updateAlt();
   }

   public final void updateAlt() {
      int num = this.aO++;
      List list = CollectionsKt.toList(this.aD);
      this.aD.clear();
      Iterable items = list;
      boolean flag = false;

      for (Object obj : items) {
         Frontier.OpenEntry openEntry = (Frontier.OpenEntry)obj;
         boolean flag2 = false;
         double dVal = ValueAnchor2.computeDouble(this.ay, openEntry.get());
         if (Math.abs(dVal) <= Double.MAX_VALUE) {
            this.aD.add(this.compute(openEntry.get(), dVal, openEntry.getLong()));
         }
      }

      this.update();
   }

   public final void updateNext() {
      if (!this.aF.isEmpty()) {
         IdentityHashMap identityHashMap = new IdentityHashMap();
         Iterable items = this.aF;
         boolean flag = false;

         for (Object obj : items) {
            Frontier.BlockedAttempt blockedAttempt = (Frontier.BlockedAttempt)obj;
            boolean flag2 = false;
            blockedAttempt.getAlt().apply(blockedAttempt.get());
            identityHashMap.put(blockedAttempt.getAlt(), Unit.INSTANCE);
         }

         this.aF.clear();
         Set set = identityHashMap.keySet();
         Intrinsics.checkNotNullExpressionValue(set, "");
         items = set;
         flag = false;

         for (Object obj2 : items) {
            ValueAnchor3 valueAnchor3 = (ValueAnchor3)obj2;
            boolean flag3 = false;
            Intrinsics.checkNotNull(valueAnchor3);
            this.applyNext(valueAnchor3);
         }
      }
   }

   public final void apply(ValueAnchor3 arg, int i) {
      Iterable items = this.aE;
      boolean flag = false;
      Iterable items2 = items;
      ArrayList list = new ArrayList();
      boolean flag2 = false;

      for (Object obj : items2) {
         Frontier.OpenEntry openEntry = (Frontier.OpenEntry)obj;
         boolean flag3 = false;
         if (arg == null || openEntry.get().matches(arg)) {
            list.add(obj);
         }
      }

      List list2 = list;
      this.aE.clear();
      items = list2;
      flag = false;

      for (Object obj2 : items) {
         Frontier.OpenEntry openEntry2 = (Frontier.OpenEntry)obj2;
         boolean flag4 = false;
         if (openEntry2.get().getInt() < i) {
            this.aD.add(openEntry2);
         } else {
            this.aE.add(openEntry2);
         }
      }

      this.update();
   }

   public final void apply(@NotNull ValueAnchor3 arg, @Nullable Integer integer) {
      Intrinsics.checkNotNullParameter(arg, "");
      Double dObj = ValueAnchor2.computeDouble(this.ay, arg);
      double dVal = dObj.doubleValue();
      int num = 0;
      Double dObj2 = Math.abs(dVal) <= Double.MAX_VALUE ? dObj : null;
      double dVal2;
      if (dObj2 != null) {
         dVal2 = dObj2;
      } else {
         if (arg.getSub() != null) {
            return;
         }

         dVal2 = this.ay.computeDoubleAlt(arg.getMain());
      }

      double dVal3 = dVal2;
      this.aL = Math.max(this.aL, this.computeInt(arg.getMain()));
      if (this.matches(arg)) {
         AnchorKey anchorKey = this.compute(arg);
         int num2 = this.aJ++;
         Map map2 = this.aG;
         AnchorKey anchorKey2 = anchorKey;
         num = 0;
         Object obj = map2.get(anchorKey2);
         Object obj2;
         if (obj == null) {
            boolean flag = false;
            List list = new ArrayList();
            map2.put(anchorKey2, list);
            obj2 = list;
         } else {
            obj2 = obj;
         }

         List list2 = (List)obj2;
         List list3 = list2;
         boolean flag2 = false;
         boolean flag3;
         if (list3 instanceof Collection && ((Collection)list3).isEmpty()) {
            flag3 = false;
         } else {
            Iterator iter = list3.iterator();

            while (true) {
               if (!iter.hasNext()) {
                  flag3 = false;
                  break;
               }

               obj = iter.next();
               ValueAnchor3 valueAnchor3 = (ValueAnchor3)obj;
               boolean flag4 = false;
               if (this.matches(valueAnchor3, arg)) {
                  flag3 = true;
                  break;
               }
            }
         }

         if (flag3) {
            int num3 = this.aK++;
         } else {
            int num4 = list2.size();
            list2.removeIf(item -> matches(this, arg, (ValueAnchor3)item));
            this.aK = this.aK + (num4 - list2.size());
            if (list2.size() >= this.aH) {
               Iterable items = list2;
               obj = false;
               Iterator iter2 = items.iterator();
               if (!iter2.hasNext()) {
                  throw new NoSuchElementException();
               }

               Object obj3 = iter2.next();
               Object obj4;
               if (!iter2.hasNext()) {
                  obj4 = obj3;
               } else {
                  ValueAnchor3 valueAnchor32 = (ValueAnchor3)obj3;
                  boolean flag5 = false;
                  int num5 = valueAnchor32.getInt();

                  do {
                     Object obj5 = iter2.next();
                     ValueAnchor3 valueAnchor33 = (ValueAnchor3)obj5;
                     boolean flag6 = false;
                     int num6 = valueAnchor33.getInt();
                     if (num5 < num6) {
                        obj3 = obj5;
                        num5 = num6;
                     }
                  } while (iter2.hasNext());

                  obj4 = obj3;
               }

               ValueAnchor3 valueAnchor34 = (ValueAnchor3)obj4;
               num = this.aK++;
               if (valueAnchor34.getInt() <= arg.getInt()) {
                  return;
               }

               list2.remove(valueAnchor34);
            }

            list2.add(arg);
            if (integer != null) {
               num = integer.intValue();
               obj = false;
               if (ValueAnchor2.computeDouble(arg, dVal3, 0.0, 2, null) >= num) {
                  return;
               }
            }

            this.aD.add(compute(this, arg, dVal3, 0L, 4, null));
         }
      }
   }

   public final int computeInt(Stance arg) {
      Integer numObj = this.aB.get(arg);
      return numObj != null ? numObj : this.aL;
   }

   public final Frontier.OpenEntry compute(ValueAnchor3 arg, double d, long l) {
      return new Frontier.OpenEntry(
         arg.getInt() + this.computeDouble(arg, d) + arg.getDoubleAlt() + this.az.getDoubleNext() * arg.getIntAux(),
         arg.getInt() + RangesKt.coerceAtLeast(this.ay.computeDoubleAlt(arg.getMain()) - CoreComponent11.getDouble(), 0.0),
         arg,
         l
      );
   }

   public static Frontier.OpenEntry compute(Frontier arg, ValueAnchor3 arg2, double d, long l, int i, Object object) {
      if ((i & 4) != 0) {
         long longVal = (long)(arg.aI++);
         l = longVal;
      }

      return arg.compute(arg2, d, l);
   }

   public final boolean matches(ValueAnchor3 arg, ValueAnchor3 arg2) {
      return arg.getInt() <= arg2.getInt()
         && arg.getDouble() >= arg2.getDouble() - 0.01
         && arg.getIntEx() <= arg2.getIntEx()
         && arg.getIntAlt() <= arg2.getIntAlt();
   }

   public final double computeDouble(ValueAnchor3 arg, double d) {
      if (arg.getIntSub() != this.aO) {
         HorizontalPoint2 horizontalPoint2;
         label21: {
            arg.applyMain(this.aO);
            CoarseEdge coarseEdge = (CoarseEdge)CollectionsKt.firstOrNull(ValueField.computeList(this.ay, arg.getMain(), 1, 0.0, 4, null));
            if (coarseEdge != null) {
               Stance stance = coarseEdge.getCore();
               if (stance != null) {
                  horizontalPoint2 = HorizontalPoint3.compute(stance);
                  break label21;
               }
            }

            horizontalPoint2 = null;
         }

         HorizontalPoint2 horizontalPoint22 = horizontalPoint2;
         if (horizontalPoint22 == null) {
            arg.applyAlt(Double.NaN);
         } else {
            double dVal = HorizontalPoint3.computeDouble(
               arg.getAlt().getVec3dNext().x,
               arg.getAlt().getVec3dNext().z,
               horizontalPoint22.getDoubleExtra() - arg.getAlt().getVec3d().x,
               horizontalPoint22.getDouble() - arg.getAlt().getVec3d().z
            );
            double dVal2 = Math.toDegrees(Math.acos(RangesKt.coerceIn(dVal, -1.0, 1.0)));
            arg.applyAlt(CoreComponent11.computeDouble(arg.getDouble(), dVal));
            arg.apply(CoreComponent11.computeDouble(arg.getDouble(), dVal2, this.az.getDoubleExtra()));
         }
      }

      double dVal3 = arg.getDoubleMain();
      return Double.isNaN(dVal3) ? d : d - dVal3 + arg.getDoubleNext();
   }

   public final int computeIntAlt(double d) {
      return (int)Math.floor((d % 360.0 + 360.0) % 360.0 / 30.0);
   }

   public final int computeInt(double d) {
      return (int)Math.floor((d - Math.floor(d)) / 0.25);
   }

   public final AnchorKey compute(ValueAnchor3 arg) {
      MovementSimulationState movementSimulationState = arg.getAlt();
      int num = arg.getDouble() > 0.02
         ? this.computeIntAlt(Math.toDegrees(Math.atan2(movementSimulationState.getVec3dNext().z, movementSimulationState.getVec3dNext().x)) - 90.0)
         : this.computeIntAlt(movementSimulationState.getNext().getDoubleNext());
      return new AnchorKey(
         arg.getMain(),
         this.computeInt(movementSimulationState.getVec3d().x),
         this.computeInt(movementSimulationState.getVec3d().y),
         this.computeInt(movementSimulationState.getVec3d().z),
         (int)Math.floor(arg.getDouble() / 0.075),
         (int)Math.floor(movementSimulationState.getVec3dNext().y / 0.15),
         num,
         !movementSimulationState.checkNext(),
         movementSimulationState.check(),
         arg.getInteger() != null
      );
   }

   public final void update() {
      this.aG.clear();
      Sequence sequence = SequencesKt.plus(CollectionsKt.asSequence(this.aD), CollectionsKt.asSequence(this.aE));
      boolean flag = false;

      for (Object obj : (Iterable)kotlin.sequences.SequencesKt.asIterable(sequence)) {
         Frontier.OpenEntry openEntry = (Frontier.OpenEntry)obj;
         boolean flag2 = false;
         Map map2 = this.aG;
         AnchorKey anchorKey = this.compute(openEntry.get());
         boolean flag3 = false;
         Object obj2 = map2.get(anchorKey);
         Object obj3;
         if (obj2 == null) {
            boolean flag4 = false;
            List list = new ArrayList();
            map2.put(anchorKey, list);
            obj3 = list;
         } else {
            obj3 = obj2;
         }

         Collection coll = (Collection)obj3;
         coll.add(openEntry.get());
      }
   }

   public static final boolean matchesAlt(ValueAnchor3 arg, ValueAnchor3 arg2) {
      return arg2 != arg && arg2.matches(arg);
   }

   public static final int computeInt(Frontier.OpenEntry arg, Frontier.OpenEntry arg2) {
      int num = Double.compare(arg.getDouble(), arg2.getDouble());
      if (num == 0) {
         num = Double.compare(arg.getDoubleAlt(), arg2.getDoubleAlt());
      }

      if (num == 0) {
         num = Intrinsics.compare(arg.get().getInt(), arg2.get().getInt());
      }

      if (num == 0) {
         num = Intrinsics.compare(arg.getLong(), arg2.getLong());
      }

      return num;
   }

   public static final int computeInt(Function2 function2, Object object, Object object2) {
      return ((Number)function2.invoke(object, object2)).intValue();
   }

   public static final boolean matches(ValueAnchor3 arg, Frontier.BlockedAttempt arg2) {
      Intrinsics.checkNotNullParameter(arg2, "");
      return arg2.getAlt().matches(arg);
   }

   public static final boolean matches(ValueAnchor3 arg, Frontier.OpenEntry arg2) {
      Intrinsics.checkNotNullParameter(arg2, "");
      return matchesAlt(arg, arg2.get());
   }

   public static final boolean matchesAlt(ValueAnchor3 arg, Frontier.BlockedAttempt arg2) {
      Intrinsics.checkNotNullParameter(arg2, "");
      return matchesAlt(arg, arg2.getAlt());
   }

   public static final boolean matches(Frontier arg, ValueAnchor3 arg2, ValueAnchor3 arg3) {
      Intrinsics.checkNotNullParameter(arg3, "");
      return arg.matches(arg2, arg3);
   }

   public static final class BlockedAttempt {
      @NotNull
      public final ValueAnchor3 aW;
      @NotNull
      public final TrajectoryDecision aX;

      public BlockedAttempt(@NotNull ValueAnchor3 arg, @NotNull TrajectoryDecision arg2) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(arg2, "");
         this.aW = arg;
         this.aX = arg2;
      }

      @NotNull
      public final ValueAnchor3 getAlt() {
         return this.aW;
      }

      @NotNull
      public final TrajectoryDecision get() {
         return this.aX;
      }
   }

   public static final class Companion {
      public Companion() {
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }

   public static final class OpenEntry {
      public final double aY;
      public final double aZ;
      @NotNull
      public final ValueAnchor3 ba;
      public final long bb;

      public OpenEntry(double d, double e, @NotNull ValueAnchor3 arg, long l) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         this.aY = d;
         this.aZ = e;
         this.ba = arg;
         this.bb = l;
      }

      public final double getDouble() {
         return this.aY;
      }

      public final double getDoubleAlt() {
         return this.aZ;
      }

      @NotNull
      public final ValueAnchor3 get() {
         return this.ba;
      }

      public final long getLong() {
         return this.bb;
      }
   }
}
