package kuro.neo.pathing.world.snapshot;

import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.world.TerrainJournal;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class EditedSections implements SectionSource {
   @NotNull
   public final SectionSource vh;
   @NotNull
   public final Long2ObjectMap<ImmutableSnapshotSection> vi;
   @Nullable
   public volatile EditedSections.Revision vj;

   public EditedSections(@NotNull SectionSource arg, @NotNull Long2ObjectMap<ImmutableSnapshotSection> long2ObjectMap) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(long2ObjectMap, "");
      this.vh = arg;
      this.vi = long2ObjectMap;
   }

   @Nullable
   @Override
   public ImmutableSnapshotSection computeAlt(long l) {
      ImmutableSnapshotSection immutableSnapshotSection = (ImmutableSnapshotSection)this.vi.get(l);
      if (immutableSnapshotSection == null) {
         immutableSnapshotSection = this.vh.computeAlt(l);
      }

      return immutableSnapshotSection;
   }

   @Override
   public boolean matches(long l) {
      return this.vi.containsKey(l) || this.vh.matches(l);
   }

   @NotNull
   @Override
   public Object getObject() {
      Object obj = this.vh.getObject();
      EditedSections.Revision revision = this.vj;
      if (revision != null) {
         EditedSections.Revision revision2 = revision;
         EditedSections.Revision revision3 = revision2;
         boolean flag = false;
         EditedSections.Revision revision4 = revision3.getObject() == obj ? revision2 : null;
         if (revision4 != null) {
            revision3 = revision4;
            flag = false;
            return revision3;
         }
      }

      revision = new EditedSections.Revision(obj);
      EditedSections.Revision revision5 = revision;
      boolean flag2 = false;
      this.vj = revision5;
      return revision;
   }

   @Nullable
   @Override
   public TerrainJournal getAlt() {
      return this.vh.getAlt();
   }

   @Override
   public int getSize() {
      return this.vh.getSize();
   }

   @Override
   public boolean check() {
      return this.vh.check();
   }

   @Override
   public boolean checkAlt() {
      return this.vh.checkAlt();
   }

   @Override
   public boolean checkNext() {
      return this.vh.checkNext();
   }

   @Override
   public boolean matchesMain(int i, int j, int k, int l, int m, int n) {
      return this.vh.matchesMain(i, j, k, l, m, n);
   }

   @Override
   public boolean matchesNext(int i, int j, int k, int l, int m, int n) {
      return this.vh.matchesNext(i, j, k, l, m, n);
   }

   @Override
   public boolean matchesAlt(int i, int j, int k, int l, int m, int n) {
      return this.vh.matchesAlt(i, j, k, l, m, n);
   }

   @Override
   public boolean matchesSub(int i, int j, int k, int l, int m, int n) {
      return this.vh.matchesSub(i, j, k, l, m, n);
   }

   @Override
   public boolean matches(int i, int j, int k, int l, int m, int n) {
      return this.vh.matches(i, j, k, l, m, n);
   }

   @Override
   public boolean matchesExtra(int i, int j, int k, int l, int m, int n) {
      return this.vh.matchesExtra(i, j, k, l, m, n);
   }

   @Override
   public void apply(@NotNull Function1<? super Long, Unit> function1) {
      Intrinsics.checkNotNullParameter(function1, "");
      this.vh.apply(function1);
   }

   @Override
   public void apply(@NotNull Function2<? super Long, ? super ImmutableSnapshotSection, Unit> function2) {
      Intrinsics.checkNotNullParameter(function2, "");
      this.vh.apply((k, s) -> computeUnit(function2, this, k, s));
   }

   public static final Unit computeUnit(Function2 function2, EditedSections arg, long l, ImmutableSnapshotSection arg2) {
      Intrinsics.checkNotNullParameter(arg2, "");
      Long longObj = l;
      ImmutableSnapshotSection immutableSnapshotSection = (ImmutableSnapshotSection)arg.vi.get(l);
      if (immutableSnapshotSection == null) {
         immutableSnapshotSection = arg2;
      }

      function2.invoke(longObj, immutableSnapshotSection);
      return Unit.INSTANCE;
   }

   public static final class Revision {
      @NotNull
      public final Object vk;

      public Revision(@NotNull Object object) {
         super();
         Intrinsics.checkNotNullParameter(object, "");
         this.vk = object;
      }

      @NotNull
      public final Object getObject() {
         return this.vk;
      }
   }
}
