package cc.mochi262;

import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_5498;
import net.minecraft.class_746;

public class PerspectiveAccess {
   public static class_5498 getFIRST_PERSON() {
      return class_5498.field_26664;
   }

   public static class_243 getZERO() {
      return class_243.field_1353;
   }

   public static class_746 getPlayer(class_310 minecraftClient) {
      return minecraftClient.field_1724;
   }

   public static class_315 getOptions(class_310 minecraftClient) {
      return minecraftClient.field_1690;
   }

   public static double getZ(class_243 vec3d) {
      return vec3d.field_1350;
   }
}
