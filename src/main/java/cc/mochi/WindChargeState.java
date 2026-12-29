package cc.mochi262;

public enum WindChargeState {
   IDLE,
   FLICK,
   THROW,
   RECOVER;

   public static WindChargeState getIDLE() {
      return IDLE;
   }

   private static WindChargeState[] computeWindChargeStateArray() {
      return new WindChargeState[]{getIDLE(), FLICK, THROW, getRECOVER()};
   }

   public static WindChargeState getRECOVER() {
      return RECOVER;
   }
}
