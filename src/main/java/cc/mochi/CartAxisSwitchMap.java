package cc.mochi;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_2350.class_2351;

public class CartAxisSwitchMap {
   static final int[] intArray2 = new int[class_2351.values().length];

   static {
      try {
         intArray2[class_2351.field_11052.ordinal()] = 1;
      } catch (NoSuchFieldError failure) {
      }

      try {
         int[] intArray = intArray2;
         int intValue = class_2351.field_11048.ordinal();
         intArray[intValue] = 2;
      } catch (NoSuchFieldError failure2) {
         ThreadLocalRandom.current().nextInt(15);
      }

      try {
         intArray2[class_2351.field_11051.ordinal()] = 3;
      } catch (NoSuchFieldError failure3) {
      }
   }
}
