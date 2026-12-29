package cc.mochi262;

public enum PotionRefillState {
   IDLE,
   SILENT,
   OPENING,
   SETTLE,
   PLAN,
   SOURCE,
   TARGET,
   RETURN,
   CLOSING;

   public static PotionRefillState getRETURN() {
      return RETURN;
   }

   public static PotionRefillState getSETTLE() {
      return SETTLE;
   }

   private static PotionRefillState[] computePotionRefillStateArray() {
      return new PotionRefillState[]{IDLE, SILENT, getOPENING(), getSETTLE(), PLAN, SOURCE, TARGET, getRETURN(), getCLOSING()};
   }

   public static PotionRefillState getOPENING() {
      return OPENING;
   }

   public static PotionRefillState getCLOSING() {
      return CLOSING;
   }
}
