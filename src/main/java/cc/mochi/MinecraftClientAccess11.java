package cc.mochi262;

import net.minecraft.class_1268;
import net.minecraft.class_1792;
import net.minecraft.class_1802;
import net.minecraft.class_310;
import net.minecraft.class_636;
import net.minecraft.class_746;

public class MinecraftClientAccess11 {
   public static class_746 getPlayer(class_310 minecraftClient) {
      return minecraftClient.field_1724;
   }

   public static class_1268 getMAIN_HAND() {
      return class_1268.field_5808;
   }

   public static class_1792 getCOBWEB() {
      return class_1802.field_8786;
   }

   public static ActionPriority getHIGH() {
      return ActionPriority.HIGH;
   }

   public static class_636 getInteractionManager(class_310 minecraftClient) {
      return minecraftClient.field_1761;
   }
}
