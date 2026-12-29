package cc.mochi262;

import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;

public class MinecraftClientAccess10 {
   public static KeyMapping getUseKey(Options gameOptions) {
      return gameOptions.keyUse;
   }

   public static Options getOptions(Minecraft minecraftClient) {
      return minecraftClient.options;
   }
}
