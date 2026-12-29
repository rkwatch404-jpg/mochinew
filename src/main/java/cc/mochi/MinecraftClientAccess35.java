package cc.mochi262;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.player.LocalPlayer;

public class MinecraftClientAccess35 {
   public static LocalPlayer getPlayer(Minecraft minecraftClient) {
      return minecraftClient.player;
   }

   public static MochiClient getINSTANCE() {
      return MochiClient.INSTANCE;
   }

   public static Screen getCurrentScreen(Minecraft minecraftClient) {
      return ScreenAccess.getScreen(minecraftClient);
   }
}
