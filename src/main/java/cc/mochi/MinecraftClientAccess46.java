package cc.mochi262;

import net.minecraft.class_238;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_437;
import net.minecraft.class_638;
import net.minecraft.class_746;

public class MinecraftClientAccess46 {
   public static class_638 getWorld(class_310 minecraftClient) {
      return minecraftClient.field_1687;
   }

   public static class_437 getCurrentScreen(class_310 minecraftClient) {
      return minecraftClient.field_1755;
   }

   public static class_746 getPlayer(class_310 minecraftClient) {
      return minecraftClient.field_1724;
   }

   public static class_304 getJumpKey(class_315 gameOptions) {
      return gameOptions.field_1903;
   }

   public static double getMaxZ(class_238 box) {
      return box.field_1324;
   }

   public static double getMinX(class_238 box) {
      return box.field_1323;
   }

   public static double getMaxY(class_238 box) {
      return box.field_1325;
   }

   public static class_315 getOptions(class_310 minecraftClient) {
      return minecraftClient.field_1690;
   }
}
