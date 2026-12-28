package cc.mochi;

import cc.mochi.event.types.TransferOrder;
import net.minecraft.class_310;
import net.minecraft.class_638;
import net.minecraft.class_746;

public class MinecraftClientAccess26 {
   public static class_746 getPlayer(class_310 minecraftClient) {
      return minecraftClient.field_1724;
   }

   public static TransferOrder getRECEIVE() {
      return TransferOrder.RECEIVE;
   }

   public static class_638 getWorld(class_310 minecraftClient) {
      return minecraftClient.field_1687;
   }
}
