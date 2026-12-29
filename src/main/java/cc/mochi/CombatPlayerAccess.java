package cc.mochi262;

import net.minecraft.class_1268;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2758;
import net.minecraft.class_310;
import net.minecraft.class_4969;
import net.minecraft.class_636;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_2350.class_2353;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public class CombatPlayerAccess {
   public static class_746 getPlayer(class_310 minecraftClient) {
      return minecraftClient.field_1724;
   }

   public static double getZ(class_243 vec3d) {
      return vec3d.field_1350;
   }

   public static class_638 getWorld(class_310 minecraftClient) {
      return minecraftClient.field_1687;
   }

   public static class_1268 getMAIN_HAND() {
      return class_1268.field_5808;
   }

   public static ActionPriority getHIGH() {
      return ActionPriority.HIGH;
   }

   public static double getX(class_243 vec3d) {
      return vec3d.field_1352;
   }

   public static class_240 getBLOCK() {
      return class_240.field_1332;
   }

   public static class_240 getMISS() {
      return class_240.field_1333;
   }

   public static class_2758 getCHARGES() {
      return class_4969.field_23153;
   }

   public static double getY(class_243 vec3d) {
      return vec3d.field_1351;
   }

   public static class_2248 getGLOWSTONE() {
      return class_2246.field_10171;
   }

   public static class_242 getNONE() {
      return class_242.field_1348;
   }

   public static class_3960 getCOLLIDER() {
      return class_3960.field_17558;
   }

   public static class_3960 getOUTLINE() {
      return class_3960.field_17559;
   }

   public static class_636 getInteractionManager(class_310 minecraftClient) {
      return minecraftClient.field_1761;
   }

   public static class_2350 getDOWN() {
      return class_2350.field_11033;
   }

   public static class_2353 getHORIZONTAL() {
      return class_2353.field_11062;
   }

   public static class_2248 getSOUL_FIRE() {
      return class_2246.field_22089;
   }
}
