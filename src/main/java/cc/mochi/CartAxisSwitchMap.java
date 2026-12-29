package cc.mochi262;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.core.Direction.Axis;

public class CartAxisSwitchMap {
   static final int[] intArray2 = new int[Axis.values().length];

   static {
      try {
         intArray2[Axis.Y.ordinal()] = 1;
      } catch (NoSuchFieldError failure) {
      }

      try {
         int[] intArray = intArray2;
         int intValue = Axis.X.ordinal();
         intArray[intValue] = 2;
      } catch (NoSuchFieldError failure2) {
         ThreadLocalRandom.current().nextInt(15);
      }

      try {
         intArray2[Axis.Z.ordinal()] = 3;
      } catch (NoSuchFieldError failure3) {
      }
   }
}
