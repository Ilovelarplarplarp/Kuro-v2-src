package kuro.neo.pathing.search;

import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kuro.neo.pathing.core.PathingChunk;
import kuro.neo.pathing.core.VoxelPos;
import kuro.neo.pathing.physics.MovementSimulationState3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Publications {
   @NotNull
   public static final Publications.Companion dz = new Publications.Companion();
   @NotNull
   public final ExecutionFeedback dA;
   @NotNull
   public final ArrayDeque<Publication> dB;
   public long bb;
   public int dC;
   @Nullable
   public ValueAnchor3 dD;
   @NotNull
   public final HashSet<ValueAnchor3> dE;
   public static final int dF = 3;
   public static final int dG = 20;
   public static final int dH = 12;

   public Publications(@NotNull ExecutionFeedback arg) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      this.dA = arg;
      this.dB = new ArrayDeque();
      this.dC = -1;
      this.dE = new HashSet<>();
   }

   public final int getInt() {
      return this.dC;
   }

   @Nullable
   public final Publication getNext() {
      return (Publication)this.dB.lastOrNull();
   }

   @Nullable
   public final ValueAnchor3 getAlt() {
      Publication publication = this.getNext();
      return publication != null ? publication.get() : null;
   }

   @Nullable
   public final Publication getMain() {
      List list = (List)this.dB;
      boolean flag = false;
      ListIterator listIterator2 = list.listIterator(list.size());

      Object obj;
      while (true) {
         if (listIterator2.hasPrevious()) {
            Object obj2 = listIterator2.previous();
            Publication publication = (Publication)obj2;
            boolean flag2 = false;
            if (publication.getLong() > this.getLong()) {
               continue;
            }

            obj = obj2;
            break;
         }

         obj = null;
         break;
      }

      return (Publication)obj;
   }

   public final boolean check() {
      Publication publication = this.getNext();
      boolean flag = false;
      return publication == null || publication.getLong() <= this.getLong() || publication.getLong() <= this.dA.getLong();
   }

   public final long getLong() {
      return this.dA.getLongNext();
   }

   @Nullable
   public final Integer getInteger() {
      Integer numObj = this.dA.getInteger();
      if (numObj != null) {
         Integer numObj2 = numObj;
         int num = numObj2.intValue();
         boolean flag = false;
         this.dC = num;
         numObj = numObj2;
      } else {
         numObj = null;
      }

      return numObj;
   }

   public final void apply(@NotNull ValueAnchor3 arg, @NotNull ValueAnchor3 arg2, @NotNull MotionPlanResult.Success arg3) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      Publication publication = this.getMain();
      if (publication != null) {
         Publication publication2 = publication;
         boolean flag = false;
         ((List)this.dB).removeIf(item -> matches(publication2, (Publication)item));
      }

      Collection coll = (Collection)this.dB;
      this.bb++;
      coll.add(new Publication(this.bb, arg, arg2, arg3));
   }

   public final void update() {
      long longVal = this.dA.getLong();

      while (true) {
         Publication publication = (Publication)this.dB.lastOrNull();
         boolean flag;
         if (publication == null) {
            flag = false;
         } else {
            Publication publication2 = publication;
            boolean flag2 = false;
            flag = publication2.getLong() <= longVal && publication2.getLong() > this.getLong();
         }

         if (!flag) {
            return;
         }

         this.dB.removeLast();
      }
   }

   public final boolean matchesAlt(@NotNull ValueAnchor3 arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      Integer numObj = this.getInteger();
      if (numObj == null) {
         return true;
      }

      int num = numObj;
      int num2 = this.computeInt(arg);
      return num2 >= arg.getInt() || num2 - num >= 3;
   }

   public final boolean matches(@NotNull ValueAnchor3 arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      Integer numObj = this.getInteger();
      if (numObj == null) {
         return false;
      }

      int num = numObj;
      int num2 = this.computeInt(arg);
      return num2 != Integer.MAX_VALUE && num2 - num < 15;
   }

   public final int computeInt(@NotNull ValueAnchor3 arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      Publication publication = this.getMain();
      if (publication == null) {
         return Integer.MAX_VALUE;
      }

      Publication publication2 = publication;
      if (arg.getLong() == publication2.getLong()) {
         return arg.getIntExtra();
      }

      int num = MovementSimulationState3.matchesAlt(publication2.getNext().getAlt()) && arg.matches(publication2.getNext())
         ? Integer.MAX_VALUE
         : this.computeInt(publication2.getNext(), arg);
      arg.applyNext(num);
      arg.apply(publication2.getLong());
      return num;
   }

   public final int computeInt(ValueAnchor3 arg, ValueAnchor3 arg2) {
      if (this.dD != arg) {
         this.dE.clear();
         Sequence sequence = SequencesKt.generateSequence(arg, Publications::computeAlt);
         boolean flag = false;

         for (Object obj : (Iterable)kotlin.sequences.SequencesKt.asIterable(sequence)) {
            ValueAnchor3 valueAnchor3 = (ValueAnchor3)obj;
            boolean flag2 = false;
            this.dE.add(valueAnchor3);
         }

         this.dD = arg;
      }

      Sequence sequence2 = SequencesKt.generateSequence(arg2, Publications::compute);
      boolean flag3 = false;
      Iterator iter = sequence2.iterator();

      Object obj2;
      while (true) {
         if (iter.hasNext()) {
            Object obj3 = iter.next();
            ValueAnchor3 valueAnchor32 = (ValueAnchor3)obj3;
            boolean flag4 = false;
            if (!this.dE.contains(valueAnchor32)) {
               continue;
            }

            obj2 = obj3;
            break;
         }

         obj2 = null;
         break;
      }

      return (ValueAnchor3)obj2 != null ? ((ValueAnchor3)obj2).getInt() : 0;
   }

   @Nullable
   public final ValueAnchor3 compute(@NotNull Set<VoxelPos> set, @NotNull Set<PathingChunk> set2) {
      Intrinsics.checkNotNullParameter(set, "");
      Intrinsics.checkNotNullParameter(set2, "");
      if (set.isEmpty() && set2.isEmpty()) {
         return null;
      }

      Publication publication = this.getNext();
      if (publication == null) {
         return null;
      }

      Publication publication2 = publication;
      TrajectoryPlan2 trajectoryPlan2 = publication2.getAlt().getNext();
      Integer numObj = trajectoryPlan2.computeInteger(set, set2);
      if (numObj != null) {
         int num = numObj;
         Integer numObj2 = PlanSegment2.computeInteger(trajectoryPlan2.getListAlt(), num, Math.max(this.dC, 0), 3);
         if (numObj2 != null) {
            int num2 = numObj2;
            return publication2.get().computeAlt(num2);
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   @Nullable
   public final ValueAnchor3 get() {
      Publication publication = this.getNext();
      if (publication == null) {
         return null;
      }

      Publication publication2 = publication;
      int num = Math.max(this.dC, 0) + 3;
      Iterable items = publication2.getAlt().getNext().getListAlt();
      boolean flag = false;
      Iterator iter = items.iterator();

      Object obj = null;
      while (true) {
         if (!iter.hasNext()) {
            obj = null;
            break;
         }

         Object obj2 = iter.next();
         PlanSegment planSegment = (PlanSegment)obj2;
         boolean flag2 = false;
         if (planSegment.getAlt().checkNext() && planSegment.getIntNext() >= num) {
            obj = obj2;
            break;
         }
      }

      PlanSegment planSegment2 = (PlanSegment)obj;
      if ((PlanSegment)obj != null) {
         int num2 = planSegment2.getIntNext();
         return publication2.get().computeAlt(num2);
      } else {
         return null;
      }
   }

   public static final boolean matches(Publication arg, Publication arg2) {
      Intrinsics.checkNotNullParameter(arg2, "");
      return arg2.getLong() < arg.getLong();
   }

   public static final ValueAnchor3 computeAlt(ValueAnchor3 arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return arg.getSub();
   }

   public static final ValueAnchor3 compute(ValueAnchor3 arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return arg.getSub();
   }

   public static final class Companion {
      public Companion() {
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
