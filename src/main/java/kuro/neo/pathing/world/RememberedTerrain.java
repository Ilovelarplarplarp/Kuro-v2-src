package kuro.neo.pathing.world;

import java.util.List;
import kuro.neo.pathing.core.CellBox;
import kuro.neo.pathing.core.Stance;
import org.jetbrains.annotations.NotNull;

public interface RememberedTerrain {
   @NotNull
   List<CellBox> computeList(@NotNull CellBox arg);

   @NotNull
   List<CellBox> computeList(@NotNull Stance arg);

   boolean checkNext();
}
