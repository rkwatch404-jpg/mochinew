package cc.mochi262;

import net.minecraft.class_239;
import net.minecraft.class_310;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;

public class MinecraftClientAccess15 {
   public static class_240 getMISS() {
      return class_240.field_1333;
   }

   public static class_746 getPlayer(class_310 minecraftClient) {
      return minecraftClient.field_1724;
   }

   public static class_239 getCrosshairTarget(class_310 minecraftClient) {
      return minecraftClient.field_1765;
   }
}
