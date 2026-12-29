package cc.mochi262;

import net.minecraft.class_1297;
import net.minecraft.class_1792;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3489;
import net.minecraft.class_437;
import net.minecraft.class_638;
import net.minecraft.class_6862;
import net.minecraft.class_746;

public class MinecraftClientAccess20 {
   public static class_746 getPlayer(class_310 minecraftClient) {
      return minecraftClient.field_1724;
   }

   public static class_638 getWorld(class_310 minecraftClient) {
      return minecraftClient.field_1687;
   }

   public static double getLastRenderX(class_1297 entity) {
      return entity.field_6038;
   }

   public static class_6862<class_1792> getSWORDS() {
      return class_3489.field_42611;
   }

   public static class_437 getCurrentScreen(class_310 minecraftClient) {
      return minecraftClient.field_1755;
   }

   public static class_239 getCrosshairTarget(class_310 minecraftClient) {
      return minecraftClient.field_1765;
   }

   public static double getX(class_243 vec3d) {
      return vec3d.field_1352;
   }

   public static double getZ(class_243 vec3d) {
      return vec3d.field_1350;
   }
}
