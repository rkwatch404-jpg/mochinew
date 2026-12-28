package cc.mochi;

import net.minecraft.class_12392;
import net.minecraft.class_1792;
import net.minecraft.class_1802;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_636;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_9331;
import net.minecraft.class_9334;
import net.minecraft.class_239.class_240;

public class MinecraftClientAccess47 {
   public static class_636 getInteractionManager(class_310 minecraftClient) {
      return minecraftClient.field_1761;
   }

   public static class_240 getMISS() {
      return class_240.field_1333;
   }

   public static class_1792 getMACE() {
      return class_1802.field_49814;
   }

   public static class_9331<class_12392> getATTACK_RANGE() {
      return class_9334.field_64680;
   }

   public static class_638 getWorld(class_310 minecraftClient) {
      return minecraftClient.field_1687;
   }

   public static class_746 getPlayer(class_310 minecraftClient) {
      return minecraftClient.field_1724;
   }

   public static class_304 getUseKey(class_315 gameOptions) {
      return gameOptions.field_1904;
   }
}
