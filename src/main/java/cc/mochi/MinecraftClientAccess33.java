package cc.mochi;

import net.minecraft.Minecraft;
import net.minecraft.Options;
import net.minecraft.Screen;
import net.minecraft.LocalPlayer;

public class MinecraftClientAccess33 {
   public static Options getOptions(Minecraft minecraftClient) {
      return minecraftClient.options;
   }

   public static LocalPlayer getPlayer(Minecraft minecraftClient) {
      return minecraftClient.player;
   }

   public static Screen getCurrentScreen(Minecraft minecraftClient) {
      return minecraftClient.screen;
   }
}
