package cc.mochi262;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;

public class MinecraftClientAccess18 {
   public static Screen getCurrentScreen(Minecraft minecraftClient) {
      return ScreenAccess.getScreen(minecraftClient);
   }
}
