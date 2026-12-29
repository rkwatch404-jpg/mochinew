package cc.mochi;

import net.minecraft.Minecraft;
import net.minecraft.Screen;
import net.minecraft.LocalPlayer;

public class MinecraftClientAccess35 {
   public static LocalPlayer getPlayer(Minecraft minecraftClient) {
      return minecraftClient.player;
   }

   public static MochiClient getINSTANCE() {
      return MochiClient.INSTANCE;
   }

   public static Screen getCurrentScreen(Minecraft minecraftClient) {
      return minecraftClient.screen;
   }
}
