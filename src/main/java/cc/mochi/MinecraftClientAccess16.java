package cc.mochi262;

import net.minecraft.class_310;
import net.minecraft.class_437;
import net.minecraft.class_642;

public class MinecraftClientAccess16 {
   public static class_437 getCurrentScreen(class_310 minecraftClient) {
      return minecraftClient.field_1755;
   }

   public static String getAddress(class_642 serverInfo) {
      return serverInfo.field_3761;
   }
}
