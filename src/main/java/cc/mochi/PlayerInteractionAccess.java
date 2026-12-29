package cc.mochi262;

import net.minecraft.class_1792;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_636;
import net.minecraft.class_746;

public class PlayerInteractionAccess {
   public static class_636 getInteractionManager(class_310 minecraftClient) {
      return minecraftClient.field_1761;
   }

   public static class_746 getPlayer(class_310 minecraftClient) {
      return minecraftClient.field_1724;
   }

   public static class_2350 getUP() {
      return class_2350.field_11036;
   }

   public static double getX(class_243 vec3d) {
      return vec3d.field_1352;
   }

   public static class_2248 getCOBWEB() {
      return class_2246.field_10343;
   }

   public static double getZ(class_243 vec3d) {
      return vec3d.field_1350;
   }

   public static class_1792 getCOBWEB2() {
      return class_1802.field_8786;
   }

   public static class_2248 getWATER() {
      return class_2246.field_10382;
   }
}
