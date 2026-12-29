package cc.mochi262;

import net.minecraft.class_1309;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_638;
import net.minecraft.class_746;

public class MinecraftClientAccess49 {
   public static class_746 getPlayer(class_310 minecraftClient) {
      return minecraftClient.field_1724;
   }

   public static int getHurtTime(class_1309 livingEntity) {
      return livingEntity.field_6235;
   }

   public static double getZ(class_243 vec3d) {
      return vec3d.field_1350;
   }

   public static class_638 getWorld(class_310 minecraftClient) {
      return minecraftClient.field_1687;
   }
}
