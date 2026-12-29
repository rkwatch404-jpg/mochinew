package cc.mochi262;

import net.minecraft.core.Direction.Axis;

public class ProjectileAxisSwitchMap {
   static final int[] intArray2 = new int[Axis.values().length];

   static {
      try {
         int[] intArray = intArray2;
         int intValue = Axis.X.ordinal();
         intArray[intValue] = 1;
      } catch (NoSuchFieldError failure) {
      }

      try {
         intArray2[Axis.Y.ordinal()] = 2;
      } catch (NoSuchFieldError failure2) {
      }

      try {
         intArray2[Axis.Z.ordinal()] = 3;
      } catch (NoSuchFieldError failure3) {
      }
   }
}
