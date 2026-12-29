package cc.mochi;

import net.minecraft.client.gui.screens.Screen;

public class ScreenAccess {
   public static int getWidth(Screen screen) {
      return screen.width;
   }

   public static int getHeight(Screen screen) {
      return screen.height;
   }
}
