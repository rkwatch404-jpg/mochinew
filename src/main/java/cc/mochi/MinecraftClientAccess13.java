package cc.mochi262;

import net.minecraft.class_1792;
import net.minecraft.class_239;
import net.minecraft.class_310;
import net.minecraft.class_3489;
import net.minecraft.class_638;
import net.minecraft.class_6862;
import net.minecraft.class_746;

public class MinecraftClientAccess13 {
   public static boolean getBooleanState() {
      return AutoStunModule.booleanState;
   }

   public static class_746 getPlayer(class_310 minecraftClient) {
      return minecraftClient.field_1724;
   }

   public static class_6862<class_1792> getSWORDS() {
      return class_3489.field_42611;
   }

   public static void setCrosshairTarget(class_310 minecraftClient, class_239 crosshairTarget) {
      minecraftClient.field_1765 = crosshairTarget;
   }

   public static class_239 getCrosshairTarget(class_310 minecraftClient) {
      return minecraftClient.field_1765;
   }

   public static class_638 getWorld(class_310 minecraftClient) {
      return minecraftClient.field_1687;
   }
}
