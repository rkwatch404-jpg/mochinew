package cc.mochi262;

import net.minecraft.class_238;
import net.minecraft.class_310;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;

public class MinecraftClientAccess7 {
   public static class_638 getWorld(class_310 minecraftClient) {
      return minecraftClient.field_1687;
   }

   public static class_746 getPlayer(class_310 minecraftClient) {
      return minecraftClient.field_1724;
   }

   public static double getMinY(class_238 box) {
      return box.field_1322;
   }

   public static class_240 getMISS() {
      return class_240.field_1333;
   }
}
