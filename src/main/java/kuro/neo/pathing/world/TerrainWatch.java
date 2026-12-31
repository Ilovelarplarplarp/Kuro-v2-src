package kuro.neo.pathing.world;

import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.core.CellBox;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class TerrainWatch {
   @NotNull
   public static final TerrainWatch.Companion tW = new TerrainWatch.Companion();
   @NotNull
   public final CoarseVoxelView tX;
   @Nullable
   public Object fp;
   public long sY;
   @NotNull
   public static final List<CellBox> tY = CollectionsKt.emptyList();

   public TerrainWatch(@NotNull CoarseVoxelView arg) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      this.tX = arg;
      this.fp = this.tX.getObject();
      TerrainJournal terrainJournal = this.tX.get();
      this.sY = terrainJournal != null ? terrainJournal.getLong() : 0L;
   }

   public final void apply(@NotNull Function0<Unit> function0, @NotNull Function1<? super CellBox, Unit> function1) {
      Intrinsics.checkNotNullParameter(function0, "");
      Intrinsics.checkNotNullParameter(function1, "");
      boolean flag = false;
      List list = this.getList();
      if (list == null) {
         function0.invoke();
      } else {
         for (CellBox cellBox : (Iterable<CellBox>)list) {
            function1.invoke(cellBox);
         }
      }
   }

   @Nullable
   public final List<CellBox> getList() {
      Object obj = this.tX.getObject();
      TerrainJournal terrainJournal = this.tX.get();
      if (obj != this.fp) {
         this.fp = obj;
         this.sY = terrainJournal != null ? terrainJournal.getLong() : 0L;
         return null;
      }

      if (terrainJournal == null) {
         return tY;
      }

      long longVal = terrainJournal.getLong();
      if (longVal == this.sY) {
         return tY;
      }

      List list = terrainJournal.computeList(this.sY, longVal);
      this.sY = longVal;
      return list;
   }

   public static final class Companion {
      public Companion() {
      }

      @NotNull
      public final List<CellBox> getList() {
         return TerrainWatch.tY;
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
