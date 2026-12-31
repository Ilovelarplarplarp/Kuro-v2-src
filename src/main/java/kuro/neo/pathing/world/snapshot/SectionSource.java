package kuro.neo.pathing.world.snapshot;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kuro.neo.pathing.world.TerrainJournal;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface SectionSource {
   @Nullable
   ImmutableSnapshotSection computeAlt(long l);

   boolean matches(long l);

   @NotNull
   Object getObject();

   @Nullable
   TerrainJournal getAlt();

   int getSize();

   boolean check();

   boolean checkAlt();

   boolean checkNext();

   boolean matchesMain(int i, int j, int k, int l, int m, int n);

   boolean matchesNext(int i, int j, int k, int l, int m, int n);

   boolean matchesAlt(int i, int j, int k, int l, int m, int n);

   boolean matchesSub(int i, int j, int k, int l, int m, int n);

   boolean matches(int i, int j, int k, int l, int m, int n);

   boolean matchesExtra(int i, int j, int k, int l, int m, int n);

   void apply(@NotNull Function1<? super Long, Unit> function1);

   void apply(@NotNull Function2<? super Long, ? super ImmutableSnapshotSection, Unit> function2);
}
