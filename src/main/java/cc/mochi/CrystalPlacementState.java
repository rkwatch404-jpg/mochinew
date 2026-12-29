package cc.mochi262;

public enum CrystalPlacementState {
   IDLE,
   OBSIDIAN,
   PLACE,
   BREAK;

   private static CrystalPlacementState[] computeCrystalPlacementStateArray() {
      return new CrystalPlacementState[]{getIDLE(), getOBSIDIAN(), getPLACE(), BREAK};
   }

   public static CrystalPlacementState getOBSIDIAN() {
      return OBSIDIAN;
   }

   public static CrystalPlacementState getPLACE() {
      return PLACE;
   }

   public static CrystalPlacementState getIDLE() {
      return IDLE;
   }
}
