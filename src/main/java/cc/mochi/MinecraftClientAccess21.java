package cc.mochi;

import net.minecraft.Minecraft;
import net.minecraft.LocalPlayer;

public class MinecraftClientAccess21 {
   public static LocalPlayer getPlayer(Minecraft minecraftClient) {
      return minecraftClient.player;
   }
}
