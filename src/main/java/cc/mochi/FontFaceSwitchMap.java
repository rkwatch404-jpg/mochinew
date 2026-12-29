package cc.mochi262;

class FontFaceSwitchMap {
   static final int[] intArray = new int[FontFace.values().length];

   static {
      try {
         intArray[FontFace.SEMIBOLD.ordinal()] = 1;
      } catch (NoSuchFieldError var2) {
      }

      try {
         intArray[FontFace.BOLD.ordinal()] = 2;
      } catch (NoSuchFieldError var1) {
      }
   }
}
