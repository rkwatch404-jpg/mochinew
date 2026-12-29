package cc.mochi262;

import net.minecraft.class_1792;
import net.minecraft.class_1802;
import net.minecraft.class_310;
import net.minecraft.class_638;
import net.minecraft.class_746;

public class MinecraftClientAccess5 {
   public static class_1792 getWATER_BUCKET() {
      return class_1802.field_8705;
   }

   public static class_746 getPlayer(class_310 minecraftClient) {
      return minecraftClient.field_1724;
   }

   public static class_638 getWorld(class_310 minecraftClient) {
      return minecraftClient.field_1687;
   }

   public static class_1792 getBUCKET() {
      return class_1802.field_8550;
   }
}
