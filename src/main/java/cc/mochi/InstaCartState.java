package cc.mochi262;

public enum InstaCartState {
   IDLE,
   RAIL,
   CART,
   COVER,
   HOLD,
   TAKEBACK;

   private static InstaCartState[] computeInstaCartStateArray() {
      return new InstaCartState[]{IDLE, RAIL, CART, COVER, HOLD, TAKEBACK};
   }
}
