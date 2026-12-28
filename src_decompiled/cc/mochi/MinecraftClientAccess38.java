package cc.mochi;

import net.minecraft.class_1792;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_3489;
import net.minecraft.class_638;
import net.minecraft.class_6862;
import net.minecraft.class_746;
import net.minecraft.class_9304;
import net.minecraft.class_9331;
import net.minecraft.class_9334;

public class MinecraftClientAccess38 {
   public static class_746 getPlayer(class_310 minecraftClient) {
      return minecraftClient.field_1724;
   }

   public static double getX(class_243 vec3d) {
      return vec3d.field_1352;
   }

   public static double getMinY(class_238 box) {
      return box.field_1322;
   }

   public static double getZ(class_243 vec3d) {
      return vec3d.field_1350;
   }

   public static class_304 getUseKey(class_315 gameOptions) {
      return gameOptions.field_1904;
   }

   public static double getY(class_243 vec3d) {
      return vec3d.field_1351;
   }

   public static double getMaxZ(class_238 box) {
      return box.field_1324;
   }

   public static class_6862<class_1792> getSPEARS() {
      return class_3489.field_63257;
   }

   public static class_638 getWorld(class_310 minecraftClient) {
      return minecraftClient.field_1687;
   }

   public static class_315 getOptions(class_310 minecraftClient) {
      return minecraftClient.field_1690;
   }

   public static class_239 getCrosshairTarget(class_310 minecraftClient) {
      return minecraftClient.field_1765;
   }

   public static void setCrosshairTarget(class_310 minecraftClient, class_239 crosshairTarget) {
      minecraftClient.field_1765 = crosshairTarget;
   }

   public static MochiClient getINSTANCE() {
      return MochiClient.INSTANCE;
   }

   public static double getMaxY(class_238 box) {
      return box.field_1325;
   }

   public static double getMaxX(class_238 box) {
      return box.field_1320;
   }

   public static class_9331<class_9304> getENCHANTMENTS() {
      return class_9334.field_49633;
   }

   public static double getMinZ(class_238 box) {
      return box.field_1321;
   }

   public static class_6862<class_1792> getSWORDS() {
      return class_3489.field_42611;
   }

   public static ActionPriority getHIGH() {
      return ActionPriority.HIGH;
   }

   public static class_243 getZERO() {
      return class_243.field_1353;
   }

   public static double getMinX(class_238 box) {
      return box.field_1323;
   }
}
