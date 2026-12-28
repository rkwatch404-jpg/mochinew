package cc.mochi;

import net.minecraft.class_1268;
import net.minecraft.class_1934;
import net.minecraft.class_239;
import net.minecraft.class_310;
import net.minecraft.class_636;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;

public class MinecraftClientAccess28 {
   public static class_1268 getMAIN_HAND() {
      return class_1268.field_5808;
   }

   public static class_240 getENTITY() {
      return class_240.field_1331;
   }

   public static class_638 getWorld(class_310 minecraftClient) {
      return minecraftClient.field_1687;
   }

   public static class_746 getPlayer(class_310 minecraftClient) {
      return minecraftClient.field_1724;
   }

   public static class_1934 getSPECTATOR() {
      return class_1934.field_9219;
   }

   public static class_239 getCrosshairTarget(class_310 minecraftClient) {
      return minecraftClient.field_1765;
   }

   public static class_636 getInteractionManager(class_310 minecraftClient) {
      return minecraftClient.field_1761;
   }
}
