package cc.mochi;

import net.minecraft.Minecraft;
import net.minecraft.ClientLevel;
import net.minecraft.LocalPlayer;

public class MinecraftClientAccess30 {
   public static LocalPlayer getPlayer(Minecraft minecraftClient) {
      return minecraftClient.player;
   }

   public static ClientLevel getWorld(Minecraft minecraftClient) {
      return minecraftClient.level;
   }

   public static MochiClient getINSTANCE() {
      return MochiClient.INSTANCE;
   }
}
