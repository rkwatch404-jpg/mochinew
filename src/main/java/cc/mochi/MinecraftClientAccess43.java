package cc.mochi262;

import net.minecraft.class_1268;
import net.minecraft.class_1792;
import net.minecraft.class_1802;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_636;
import net.minecraft.class_638;
import net.minecraft.class_746;

public class MinecraftClientAccess43 {
   public static class_746 getPlayer(class_310 minecraftClient) {
      return minecraftClient.field_1724;
   }

   public static class_1792 getWIND_CHARGE() {
      return class_1802.field_49098;
   }

   public static class_1268 getMAIN_HAND() {
      return class_1268.field_5808;
   }

   public static ActionPriority getHIGH() {
      return ActionPriority.HIGH;
   }

   public static class_636 getInteractionManager(class_310 minecraftClient) {
      return minecraftClient.field_1761;
   }

   public static class_304 getJumpKey(class_315 gameOptions) {
      return gameOptions.field_1903;
   }

   public static class_638 getWorld(class_310 minecraftClient) {
      return minecraftClient.field_1687;
   }
}
