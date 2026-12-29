package cc.mochi;

import net.minecraft.KeyMapping;
import net.minecraft.Minecraft;
import net.minecraft.Options;

public class MinecraftClientAccess10 {
   public static KeyMapping getUseKey(Options gameOptions) {
      return gameOptions.keyUse;
   }

   public static Options getOptions(Minecraft minecraftClient) {
      return minecraftClient.options;
   }
}
