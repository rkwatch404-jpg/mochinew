package cc.mochi262;

public enum AnchorAvailability {
   EMPTY,
   VISUAL,
   READY,
   MISSING;

   private static AnchorAvailability[] computeAnchorAvailabilityArray() {
      return new AnchorAvailability[]{EMPTY, VISUAL, READY, MISSING};
   }
}
