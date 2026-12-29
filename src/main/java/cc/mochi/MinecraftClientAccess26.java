package cc.mochi;

import cc.mochi.event.types.TransferOrder;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;

public class MinecraftClientAccess26 {
   public static LocalPlayer getPlayer(Minecraft minecraftClient) {
      return minecraftClient.player;
   }

   public static TransferOrder getRECEIVE() {
      return TransferOrder.RECEIVE;
   }

   public static ClientLevel getWorld(Minecraft minecraftClient) {
      return minecraftClient.level;
   }
}
