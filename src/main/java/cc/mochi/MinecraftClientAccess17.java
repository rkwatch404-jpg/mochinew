package cc.mochi;

import net.minecraft.class_1309;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_437;
import net.minecraft.class_636;
import net.minecraft.class_638;
import net.minecraft.class_746;

public class MinecraftClientAccess17 {
   public static class_746 getPlayer(class_310 minecraftClient) {
      return minecraftClient.field_1724;
   }

   public static class_638 getWorld(class_310 minecraftClient) {
      return minecraftClient.field_1687;
   }

   public static class_636 getInteractionManager(class_310 minecraftClient) {
      return minecraftClient.field_1761;
   }

   public static int getHurtTime(class_1309 livingEntity) {
      return livingEntity.field_6235;
   }

   public static void setCrosshairTarget(class_310 minecraftClient, class_239 crosshairTarget) {
      minecraftClient.field_1765 = crosshairTarget;
   }

   public static class_437 getCurrentScreen(class_310 minecraftClient) {
      return minecraftClient.field_1755;
   }

   public static class_315 getOptions(class_310 minecraftClient) {
      return minecraftClient.field_1690;
   }

   public static class_304 getForwardKey(class_315 gameOptions) {
      return gameOptions.field_1894;
   }

   public static double getMinZ(class_238 box) {
      return box.field_1321;
   }

   public static double getMinY(class_238 box) {
      return box.field_1322;
   }

   public static double getY(class_243 vec3d) {
      return vec3d.field_1351;
   }

   public static class_304 getUseKey(class_315 gameOptions) {
      return gameOptions.field_1904;
   }

   public static AttackWaitState getRELEASE_AND_WAIT() {
      return AttackWaitState.RELEASE_AND_WAIT;
   }

   public static double getX(class_243 vec3d) {
      return vec3d.field_1352;
   }

   public static boolean getBooleanState() {
      return AutoStunModule.booleanState;
   }
}
