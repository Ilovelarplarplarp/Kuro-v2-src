package kuro.neo.pathing.coarse;

import kuro.neo.pathing.actions.MotionTemplate;
import org.jetbrains.annotations.NotNull;

public interface EdgeVisitor {
   void visit(@NotNull MotionTemplate arg, double d, boolean bl);
}
