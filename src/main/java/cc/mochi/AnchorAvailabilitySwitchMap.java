package cc.mochi262;

public class AnchorAvailabilitySwitchMap {
   static final int[] intArray = new int[AnchorAvailability.values().length];

   static {
      try {
         intArray[AnchorAvailability.READY.ordinal()] = 1;
      } catch (NoSuchFieldError var3) {
      }

      try {
         intArray[AnchorAvailability.MISSING.ordinal()] = 2;
      } catch (NoSuchFieldError var2) {
      }

      try {
         intArray[AnchorAvailability.VISUAL.ordinal()] = 3;
      } catch (NoSuchFieldError var1) {
      }
   }
}
