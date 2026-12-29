package cc.mochi262;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;

public class MochiClientAccess2 {
   public static LocalPlayer getPlayer(Minecraft minecraftClient) {
      return minecraftClient.player;
   }

   public static MochiClient getINSTANCE() {
      return MochiClient.INSTANCE;
   }
}
