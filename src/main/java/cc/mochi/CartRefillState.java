package cc.mochi262;

public enum CartRefillState {
   IDLE,
   HOVER,
   SILENT,
   VERIFY;

   public static CartRefillState getHOVER() {
      return HOVER;
   }

   private static CartRefillState[] computeCartRefillStateArray() {
      return new CartRefillState[]{IDLE, getHOVER(), SILENT, VERIFY};
   }
}
