package cc.mochi262;

import net.minecraft.class_1792;
import net.minecraft.class_1802;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_636;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_1269.class_9861;

public class MinecraftClientAccess52 {
   public static class_638 getWorld(class_310 minecraftClient) {
      return minecraftClient.field_1687;
   }

   public static class_1792 getWIND_CHARGE() {
      return class_1802.field_49098;
   }

   public static double getY(class_243 vec3d) {
      return vec3d.field_1351;
   }

   public static class_746 getPlayer(class_310 minecraftClient) {
      return minecraftClient.field_1724;
   }

   public static double getZ(class_243 vec3d) {
      return vec3d.field_1350;
   }

   public static class_636 getInteractionManager(class_310 minecraftClient) {
      return minecraftClient.field_1761;
   }

   public static double getX(class_243 vec3d) {
      return vec3d.field_1352;
   }

   public static class_9861 getCLIENT() {
      return class_9861.field_52427;
   }
}
