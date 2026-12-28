package cc.mochi;

import net.minecraft.class_310;
import net.minecraft.class_437;
import net.minecraft.class_746;

public class MinecraftClientAccess35 {
   public static class_746 getPlayer(class_310 minecraftClient) {
      return minecraftClient.field_1724;
   }

   public static MochiClient getINSTANCE() {
      return MochiClient.INSTANCE;
   }

   public static class_437 getCurrentScreen(class_310 minecraftClient) {
      return minecraftClient.field_1755;
   }
}
