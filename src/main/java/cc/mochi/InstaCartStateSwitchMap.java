package cc.mochi262;

public class InstaCartStateSwitchMap {
   static final int[] intArray2 = new int[InstaCartState.values().length];

   static {
      try {
         intArray2[InstaCartState.RAIL.ordinal()] = 1;
      } catch (NoSuchFieldError var4) {
      }

      try {
         int[] intArray = intArray2;
         int intValue = InstaCartState.CART.ordinal();
         intArray[intValue] = 2;
      } catch (NoSuchFieldError failure2) {
      }

      try {
         intArray2[InstaCartState.COVER.ordinal()] = 3;
      } catch (NoSuchFieldError failure3) {
      }
   }
}
