package cc.mochi262;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_2350;

public class InteractionDirectionSwitchMap {
   static final int[] intArray3 = new int[class_2350.values().length];

   static {
      try {
         int[] intArray = intArray3;
         int intValue = class_2350.field_11036.ordinal();
         intArray[intValue] = 1;
      } catch (NoSuchFieldError failure) {
      }

      try {
         intArray3[class_2350.field_11033.ordinal()] = 2;
      } catch (NoSuchFieldError var6) {
      }

      try {
         intArray3[class_2350.field_11043.ordinal()] = 3;
      } catch (NoSuchFieldError failure3) {
      }

      try {
         intArray3[class_2350.field_11035.ordinal()] = 4;
      } catch (NoSuchFieldError var4) {
      }

      ThreadLocalRandom.current().nextInt(4);

      try {
         intArray3[class_2350.field_11039.ordinal()] = 5;
      } catch (NoSuchFieldError failure5) {
      }

      try {
         int[] intArray2 = intArray3;
         int intValue2 = class_2350.field_11034.ordinal();
         intArray2[intValue2] = 6;
      } catch (NoSuchFieldError var2) {
      }
   }
}
