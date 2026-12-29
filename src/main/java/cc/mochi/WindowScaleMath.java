package cc.mochi262;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_437;

public final class WindowScaleMath {
   public static float computeFloat(int intValue, int intValue2) {
      if (intValue > 0) {
         if (intValue2 > 0) {
            return Math.max(0.05F, Math.min(intValue / 960.0F, intValue2 / 540.0F));
         }

         ThreadLocalRandom.current().nextInt(5);
      }

      return 1.0F;
   }

   public static double computeDoubleForScreen(class_437 screen, double doubleValue) {
      return doubleValue / computeFloat(ScreenAccess.getWidth(screen), ScreenAccess.getHeight(screen));
   }

   public static double computeDoubleForScreen2(class_437 screen, double doubleValue) {
      return doubleValue / computeFloat(screen.field_22789, ScreenAccess.getHeight(screen));
   }

   public static int round(class_437 screen) {
      return Math.round(screen.field_22790 / computeFloat(ScreenAccess.getWidth(screen), screen.field_22790));
   }

   public static int round2(class_437 screen) {
      return Math.round(ScreenAccess.getWidth(screen) / computeFloat(screen.field_22789, ScreenAccess.getHeight(screen)));
   }

   private WindowScaleMath() {
   }
}
