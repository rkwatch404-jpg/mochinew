package cc.mochi;

import net.minecraft.Minecraft;
import net.minecraft.LocalPlayer;

public class MochiClientAccess2 {
   public static LocalPlayer getPlayer(Minecraft minecraftClient) {
      return minecraftClient.player;
   }

   public static MochiClient getINSTANCE() {
      return MochiClient.INSTANCE;
   }
}
