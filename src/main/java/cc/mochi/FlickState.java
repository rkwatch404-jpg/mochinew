package cc.mochi262;

public enum FlickState {
   IDLE,
   PREPARE,
   FLICK,
   DONE;

   private static final FlickState[] ENUM_VALUES = new FlickState[]{IDLE, PREPARE, FLICK, DONE};

   private static FlickState[] computeFlickStateArray() {
      return new FlickState[]{IDLE, getPREPARE(), FLICK, getDONE()};
   }

   public static FlickState[] getENUM_VALUES() {
      return ENUM_VALUES;
   }

   public static FlickState getDONE() {
      return DONE;
   }

   public static FlickState getPREPARE() {
      return PREPARE;
   }
}
