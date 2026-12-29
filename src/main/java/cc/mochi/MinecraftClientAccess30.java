package cc.mochi262;

import net.minecraft.class_310;
import net.minecraft.class_638;
import net.minecraft.class_746;

public class MinecraftClientAccess30 {
   public static class_746 getPlayer(class_310 minecraftClient) {
      return minecraftClient.field_1724;
   }

   public static class_638 getWorld(class_310 minecraftClient) {
      return minecraftClient.field_1687;
   }

   public static MochiClient getINSTANCE() {
      return MochiClient.INSTANCE;
   }
}
