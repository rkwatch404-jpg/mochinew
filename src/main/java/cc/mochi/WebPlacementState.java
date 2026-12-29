package cc.mochi262;

public enum WebPlacementState {
   IDLE,
   AWAIT_PLACE,
   AWAIT_SWAPBACK;

   private static final WebPlacementState[] ENUM_VALUES = new WebPlacementState[]{IDLE, AWAIT_PLACE, AWAIT_SWAPBACK};

   private static WebPlacementState[] computeWebPlacementStateArray() {
      return new WebPlacementState[]{getIDLE(), AWAIT_PLACE, getAWAIT_SWAPBACK()};
   }

   public static WebPlacementState[] getENUM_VALUES() {
      return ENUM_VALUES;
   }

   public static WebPlacementState getIDLE() {
      return IDLE;
   }

   public static WebPlacementState getAWAIT_SWAPBACK() {
      return AWAIT_SWAPBACK;
   }
}
