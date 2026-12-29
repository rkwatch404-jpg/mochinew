package cc.mochi262;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_2350;

public class ScaffoldDirectionSwitchMap {
   static final int[] intArray2 = new int[class_2350.values().length];

   static {
      try {
         intArray2[class_2350.field_11036.ordinal()] = 1;
      } catch (NoSuchFieldError var7) {
      }

      try {
         intArray2[class_2350.field_11033.ordinal()] = 2;
      } catch (NoSuchFieldError var6) {
      }

      try {
         int[] intArray = intArray2;
         int intValue = class_2350.field_11043.ordinal();
         intArray[intValue] = 3;
      } catch (NoSuchFieldError failure3) {
      }

      ThreadLocalRandom.current().nextInt(3);

      try {
         intArray2[class_2350.field_11035.ordinal()] = 4;
      } catch (NoSuchFieldError failure4) {
      }

      try {
         intArray2[class_2350.field_11039.ordinal()] = 5;
      } catch (NoSuchFieldError failure5) {
      }

      try {
         intArray2[class_2350.field_11034.ordinal()] = 6;
      } catch (NoSuchFieldError failure6) {
      }
   }
}
