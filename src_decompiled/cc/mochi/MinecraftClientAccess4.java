package cc.mochi;

import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public class MinecraftClientAccess4 {
   public static class_240 getBLOCK() {
      return class_240.field_1332;
   }

   public static class_638 getWorld(class_310 minecraftClient) {
      return minecraftClient.field_1687;
   }

   public static class_746 getPlayer(class_310 minecraftClient) {
      return minecraftClient.field_1724;
   }

   public static class_3960 getOUTLINE() {
      return class_3960.field_17559;
   }

   public static class_242 getSOURCE_ONLY() {
      return class_242.field_1345;
   }

   public static class_2248 getFIRE() {
      return class_2246.field_10036;
   }

   public static class_242 getNONE() {
      return class_242.field_1348;
   }

   public static double getX(class_243 vec3d) {
      return vec3d.field_1352;
   }

   public static double getY(class_243 vec3d) {
      return vec3d.field_1351;
   }
}
