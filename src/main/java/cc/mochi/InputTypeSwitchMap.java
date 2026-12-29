package cc.mochi262;

import net.minecraft.class_3675.class_307;

public class InputTypeSwitchMap {
   static final int[] intArray2 = new int[class_307.values().length];

   static {
      try {
         int[] intArray = intArray2;
         int intValue = class_307.field_1668.ordinal();
         intArray[intValue] = 1;
      } catch (NoSuchFieldError failure) {
      }

      try {
         intArray2[class_307.field_1672.ordinal()] = 2;
      } catch (NoSuchFieldError failure2) {
      }
   }
}
