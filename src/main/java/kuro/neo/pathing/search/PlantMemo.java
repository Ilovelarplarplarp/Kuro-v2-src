package kuro.neo.pathing.search;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class PlantMemo {
   @Nullable
   public ValueAnchor3 dt;
   @Nullable
   public ValueAnchor3 du;

   @Nullable
   public final ValueAnchor3 compute(@NotNull ValueAnchor3 arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      if (this.dt == null) {
         return null;
      }

      ValueAnchor3 valueAnchor3 = this.dt;
      if (this.du == null) {
         return null;
      }

      ValueAnchor3 valueAnchor32 = this.du;
      return Intrinsics.areEqual(arg.getAlt(), valueAnchor3.getAlt())
            && Intrinsics.areEqual(arg.getMain(), valueAnchor3.getMain())
            && Intrinsics.areEqual(CollectionsKt.lastOrNull(arg.getList()), CollectionsKt.lastOrNull(valueAnchor3.getList()))
            && Intrinsics.areEqual(arg.getListSub(), valueAnchor3.getListSub())
         ? new ValueAnchor3(
            valueAnchor32.getAlt(),
            valueAnchor32.getMain(),
            arg.getInt() + valueAnchor32.getInt() - valueAnchor3.getInt(),
            arg.getIntEx() + valueAnchor32.getIntEx() - valueAnchor3.getIntEx(),
            arg.getIntAlt() + valueAnchor32.getIntAlt() - valueAnchor3.getIntAlt(),
            arg,
            valueAnchor32.getList(),
            valueAnchor32.getNext(),
            valueAnchor32.getListNext(),
            arg.getIntAux() + valueAnchor32.getIntAux() - valueAnchor3.getIntAux(),
            valueAnchor32.getListAlt(),
            valueAnchor32.getListSub() == valueAnchor3.getListSub() ? arg.getListSub() : valueAnchor32.getListSub()
         )
         : null;
   }

   public final void apply(@NotNull ValueAnchor3 arg, @NotNull ValueAnchor3 arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      this.dt = arg;
      this.du = arg2;
   }
}
