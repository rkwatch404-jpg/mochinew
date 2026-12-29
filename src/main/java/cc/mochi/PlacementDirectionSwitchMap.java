package cc.mochi262;

import net.minecraft.class_2350;
import net.minecraft.class_2350.class_2351;

public class PlacementDirectionSwitchMap {
   static final int[] DIRECTION_CASES = new int[class_2350.values().length];
   static final int[] AXIS_CASES;

   static {
      try {
         int[] directionCases = DIRECTION_CASES;
         int intValue = class_2350.field_11036.ordinal();
         directionCases[intValue] = 1;
      } catch (NoSuchFieldError failure) {
      }

      try {
         int[] directionCases2 = DIRECTION_CASES;
         int intValue2 = class_2350.field_11033.ordinal();
         directionCases2[intValue2] = 2;
      } catch (NoSuchFieldError failure2) {
      }

      try {
         DIRECTION_CASES[class_2350.field_11043.ordinal()] = 3;
      } catch (NoSuchFieldError var8) {
      }

      try {
         DIRECTION_CASES[class_2350.field_11035.ordinal()] = 4;
      } catch (NoSuchFieldError var7) {
      }

      try {
         int[] directionCases3 = DIRECTION_CASES;
         int intValue3 = class_2350.field_11039.ordinal();
         directionCases3[intValue3] = 5;
      } catch (NoSuchFieldError var6) {
      }

      try {
         int[] directionCases4 = DIRECTION_CASES;
         int intValue4 = class_2350.field_11034.ordinal();
         directionCases4[intValue4] = 6;
      } catch (NoSuchFieldError failure6) {
      }

      AXIS_CASES = new int[class_2351.values().length];

      try {
         int[] axisCases = AXIS_CASES;
         int intValue5 = class_2351.field_11048.ordinal();
         axisCases[intValue5] = 1;
      } catch (NoSuchFieldError var4) {
      }

      try {
         AXIS_CASES[class_2351.field_11052.ordinal()] = 2;
      } catch (NoSuchFieldError var3) {
      }

      try {
         AXIS_CASES[class_2351.field_11051.ordinal()] = 3;
      } catch (NoSuchFieldError var2) {
      }
   }
}
