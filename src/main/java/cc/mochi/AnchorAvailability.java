package cc.mochi;

public enum AnchorAvailability {
   EMPTY,
   VISUAL,
   READY,
   MISSING;

   private static AnchorAvailability[] computeAnchorAvailabilityArray() {
      return new AnchorAvailability[]{EMPTY, VISUAL, READY, MISSING};
   }
}
