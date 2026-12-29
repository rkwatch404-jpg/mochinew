package cc.mochi262;

import net.minecraft.class_243;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_746;

public class MinecraftClientAccess2 {
   public static class_746 getPlayer(class_310 minecraftClient) {
      return minecraftClient.field_1724;
   }

   public static class_315 getOptions(class_310 minecraftClient) {
      return minecraftClient.field_1690;
   }

   public static class_304 getBackKey(class_315 gameOptions) {
      return gameOptions.field_1881;
   }

   public static double getZ(class_243 vec3d) {
      return vec3d.field_1350;
   }

   public static class_304 getForwardKey(class_315 gameOptions) {
      return gameOptions.field_1894;
   }
}
