package cc.mochi262;

import net.minecraft.class_2350;

public class HorizontalDirectionSwitchMap {
   static final int[] intArray = new int[class_2350.values().length];

   static {
      try {
         intArray[class_2350.field_11043.ordinal()] = 1;
      } catch (NoSuchFieldError var4) {
      }

      try {
         intArray[class_2350.field_11035.ordinal()] = 2;
      } catch (NoSuchFieldError var3) {
      }

      try {
         intArray[class_2350.field_11034.ordinal()] = 3;
      } catch (NoSuchFieldError var2) {
      }

      try {
         intArray[class_2350.field_11039.ordinal()] = 4;
      } catch (NoSuchFieldError var1) {
      }
   }
}
