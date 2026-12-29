package cc.mochi262;

import net.minecraft.class_1268;
import net.minecraft.class_1934;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_437;
import net.minecraft.class_636;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;

public class PlayerHitAccess {
   public static double getY(class_243 vec3d) {
      return vec3d.field_1351;
   }

   public static class_240 getBLOCK() {
      return class_240.field_1332;
   }

   public static class_636 getInteractionManager(class_310 minecraftClient) {
      return minecraftClient.field_1761;
   }

   public static class_239 getCrosshairTarget(class_310 minecraftClient) {
      return minecraftClient.field_1765;
   }

   public static double getZ(class_243 vec3d) {
      return vec3d.field_1350;
   }

   public static double getX(class_243 vec3d) {
      return vec3d.field_1352;
   }

   public static class_1268 getMAIN_HAND() {
      return class_1268.field_5808;
   }

   public static class_242 getNONE() {
      return class_242.field_1348;
   }

   public static class_638 getWorld(class_310 minecraftClient) {
      return minecraftClient.field_1687;
   }

   public static class_437 getCurrentScreen(class_310 minecraftClient) {
      return minecraftClient.field_1755;
   }

   public static double getMaxX(class_238 box) {
      return box.field_1320;
   }

   public static class_746 getPlayer(class_310 minecraftClient) {
      return minecraftClient.field_1724;
   }

   public static class_1934 getSPECTATOR() {
      return class_1934.field_9219;
   }
}
