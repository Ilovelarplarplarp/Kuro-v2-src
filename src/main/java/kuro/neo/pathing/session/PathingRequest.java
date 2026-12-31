package kuro.neo.pathing.session;

import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.lambda.config.blocks.PathingConfig;
import kuro.neo.lambda.config.blocks.PathingRenderConfig;
import kuro.neo.lambda.config.blocks.RotationConfig;
import kuro.neo.lambda.context.Automated;
import kuro.neo.lambda.event.events.TickEvent;
import kuro.neo.lambda.interaction.managers.Request;
import kuro.neo.pathing.core.Stance;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class PathingRequest extends Request implements Automated {
      public kuro.neo.lambda.context.Automated ne;

   @NotNull
   public static final PathingRequest.Companion nd = new PathingRequest.Companion();
   @NotNull
   public final Stance nf;
   @NotNull
   public final List<Stance> ng;
   @Nullable
   public final List<Stance> nh;
   public final int ni;
   @NotNull
   public final Set<TickEvent> nj;
   public final boolean nk;
   public static int nl;

   public PathingRequest(@NotNull Automated arg, @NotNull Stance arg2, @NotNull List<Stance> list, @Nullable List<Stance> list2) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(list, "");
      this.ne = arg;
      this.nf = arg2;
      this.ng = list;
      this.nh = list2;
      int num = nl++;
      this.ni = num;
      this.nj = CollectionsKt.toSet(PathingManager.mU.getList());
      this.nk = false;
   }

   public PathingRequest(Automated arg, Stance arg2, List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
      this(arg, arg2, ((i & 4) != 0 ? CollectionsKt.emptyList() : list), ((i & 8) != 0 ? null : list2));
   }

   @NotNull
   public final Stance getNext() {
      return this.nf;
   }

   @NotNull
   public final List<Stance> getList() {
      return this.ng;
   }

   @Override
   public Request computeAlt(boolean bl) {
      return this;
   }

   @Nullable
   public final List<Stance> getListAlt() {
      return this.nh;
   }

   @Override
   public int getInt() {
      return this.ni;
   }

   @NotNull
   public Set<TickEvent> getSet() {
      return this.nj;
   }

   @Override
   public java.util.Collection<TickEvent> getCollection() {
      return this.nj;
   }

   @Override
   public boolean check() {
      return this.nk;
   }

   @Override
   public boolean checkNext() {
      return PathingManager.mU.matches(this);
   }

   @NotNull
   public PathingRequest compute(boolean bl) {
      return PathingManager.mU.compute(this, bl);
   }

   @NotNull
   @Override
   public RotationConfig getAlt() {
      return this.ne.getAlt();
   }

   @NotNull
   @Override
   public PathingConfig get() {
      return this.ne.get();
   }

   @NotNull
   @Override
   public PathingRenderConfig getSub() {
      return this.ne.getSub();
   }

   public static final class Companion {
      public Companion() {
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
