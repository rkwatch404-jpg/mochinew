package cc.mochi262;

public enum XbowCartState {
   IDLE,
   RAIL,
   CART,
   SLAB,
   FIRE,
   SHOOT,
   DONE;

   private static final XbowCartState[] ENUM_VALUES = new XbowCartState[]{IDLE, RAIL, CART, SLAB, FIRE, SHOOT, DONE};

   public static XbowCartState getRAIL() {
      return RAIL;
   }

   public static XbowCartState getIDLE() {
      return IDLE;
   }

   private static XbowCartState[] computeXbowCartStateArray() {
      return new XbowCartState[]{getIDLE(), getRAIL(), getCART(), SLAB, getFIRE(), SHOOT, DONE};
   }

   public static XbowCartState[] getENUM_VALUES() {
      return ENUM_VALUES;
   }

   public static XbowCartState getCART() {
      return CART;
   }

   public static XbowCartState getFIRE() {
      return FIRE;
   }
}
