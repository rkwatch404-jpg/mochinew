package cc.mochi;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.gui.screens.Screen;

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

   public static double computeDoubleForScreen(Screen screen, double doubleValue) {
      return doubleValue / computeFloat(ScreenAccess.getWidth(screen), ScreenAccess.getHeight(screen));
   }

   public static double computeDoubleForScreen2(Screen screen, double doubleValue) {
      return doubleValue / computeFloat(screen.width, ScreenAccess.getHeight(screen));
   }

   public static int round(Screen screen) {
      return Math.round(screen.height / computeFloat(ScreenAccess.getWidth(screen), screen.height));
   }

   public static int round2(Screen screen) {
      return Math.round(ScreenAccess.getWidth(screen) / computeFloat(screen.width, ScreenAccess.getHeight(screen)));
   }

   private WindowScaleMath() {
   }
}
