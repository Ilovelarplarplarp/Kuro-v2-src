package kuro.neo.pathing.coarse;

import kuro.neo.pathing.actions.MotionTemplate;
import org.jetbrains.annotations.NotNull;

public interface PendingFilter {
   boolean wanted(@NotNull MotionTemplate arg);
}
