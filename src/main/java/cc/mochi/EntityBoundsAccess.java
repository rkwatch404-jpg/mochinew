package cc.mochi;

import net.minecraft.class_1792;
import net.minecraft.class_1802;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_638;
import net.minecraft.class_746;

public class EntityBoundsAccess {
   public static class_746 getPlayer(class_310 minecraftClient) {
      return minecraftClient.field_1724;
   }

   public static double getMinX(class_238 box) {
      return box.field_1323;
   }

   public static double getX(class_243 vec3d) {
      return vec3d.field_1352;
   }

   public static boolean getBooleanState() {
      return AutoStunModule.booleanState;
   }

   public static class_1792 getSHIELD() {
      return class_1802.field_8255;
   }

   public static double getMinZ(class_238 box) {
      return box.field_1321;
   }

   public static class_638 getWorld(class_310 minecraftClient) {
      return minecraftClient.field_1687;
   }

   public static void setBooleanState(boolean booleanState) {
      AutoStunModule.booleanState = booleanState;
   }

   public static double getY(class_243 vec3d) {
      return vec3d.field_1351;
   }

   public static double getMinY(class_238 box) {
      return box.field_1322;
   }

   public static class_239 getCrosshairTarget(class_310 minecraftClient) {
      return minecraftClient.field_1765;
   }
}
