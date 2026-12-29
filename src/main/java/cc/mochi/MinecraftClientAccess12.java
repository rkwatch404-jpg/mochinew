package cc.mochi;

import net.minecraft.KeyMapping;
import net.minecraft.Minecraft;
import net.minecraft.Options;
import net.minecraft.LocalPlayer;

public class MinecraftClientAccess12 {
   public static Options getOptions(Minecraft minecraftClient) {
      return minecraftClient.options;
   }

   public static KeyMapping getForwardKey(Options gameOptions) {
      return gameOptions.keyUp;
   }

   public static KeyMapping getLeftKey(Options gameOptions) {
      return gameOptions.keyLeft;
   }

   public static KeyMapping getSprintKey(Options gameOptions) {
      return gameOptions.keySprint;
   }

   public static LocalPlayer getPlayer(Minecraft minecraftClient) {
      return minecraftClient.player;
   }

   public static KeyMapping getRightKey(Options gameOptions) {
      return gameOptions.keyRight;
   }
}
