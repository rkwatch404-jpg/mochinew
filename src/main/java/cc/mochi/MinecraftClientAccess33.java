package cc.mochi262;

import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_437;
import net.minecraft.class_746;

public class MinecraftClientAccess33 {
   public static class_315 getOptions(class_310 minecraftClient) {
      return minecraftClient.field_1690;
   }

   public static class_746 getPlayer(class_310 minecraftClient) {
      return minecraftClient.field_1724;
   }

   public static class_437 getCurrentScreen(class_310 minecraftClient) {
      return minecraftClient.field_1755;
   }
}
