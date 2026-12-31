package kuro.neo.pathing.physics;

public final class SnapshotSectionUnavailableException extends SimulationEnvironmentException {
   public final int count;
   public final int countAlt;
   public final int countNext;

   public SnapshotSectionUnavailableException(int i, int j, int k) {
      super("Movement simulation read unloaded terrain in section (" + i + ", " + j + ", " + k + ")", null);
      this.count = i;
      this.countAlt = j;
      this.countNext = k;
   }

   public final int getIntNext() {
      return this.count;
   }

   public final int getIntAlt() {
      return this.countAlt;
   }

   public final int getInt() {
      return this.countNext;
   }
}
