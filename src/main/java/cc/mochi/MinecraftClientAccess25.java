package cc.mochi262;

import net.minecraft.class_1792;
import net.minecraft.class_1802;
import net.minecraft.class_310;
import net.minecraft.class_437;
import net.minecraft.class_638;

public class MinecraftClientAccess25 {
   public static class_1792 getLAVA_BUCKET() {
      return class_1802.field_8187;
   }

   public static class_638 getWorld(class_310 minecraftClient) {
      return minecraftClient.field_1687;
   }

   public static class_437 getCurrentScreen(class_310 minecraftClient) {
      return minecraftClient.field_1755;
   }
}
