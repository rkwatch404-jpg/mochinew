package cc.mochi;

import net.minecraft.class_2350.class_2351;

public class ProjectileAxisSwitchMap {
   static final int[] intArray2 = new int[class_2351.values().length];

   static {
      try {
         int[] intArray = intArray2;
         int intValue = class_2351.field_11048.ordinal();
         intArray[intValue] = 1;
      } catch (NoSuchFieldError failure) {
      }

      try {
         intArray2[class_2351.field_11052.ordinal()] = 2;
      } catch (NoSuchFieldError failure2) {
      }

      try {
         intArray2[class_2351.field_11051.ordinal()] = 3;
      } catch (NoSuchFieldError failure3) {
      }
   }
}
