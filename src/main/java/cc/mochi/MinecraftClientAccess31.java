package cc.mochi262;

import net.minecraft.class_1735;
import net.minecraft.class_1792;
import net.minecraft.class_1802;
import net.minecraft.class_310;
import net.minecraft.class_437;
import net.minecraft.class_636;
import net.minecraft.class_638;
import net.minecraft.class_746;

public class MinecraftClientAccess31 {
   public static class_746 getPlayer(class_310 minecraftClient) {
      return minecraftClient.field_1724;
   }

   public static class_638 getWorld(class_310 minecraftClient) {
      return minecraftClient.field_1687;
   }

   public static int getX(class_1735 slot) {
      return slot.field_7873;
   }

   public static class_437 getCurrentScreen(class_310 minecraftClient) {
      return minecraftClient.field_1755;
   }

   public static int getY(class_1735 slot) {
      return slot.field_7872;
   }

   public static class_636 getInteractionManager(class_310 minecraftClient) {
      return minecraftClient.field_1761;
   }

   public static class_1792 getTNT_MINECART() {
      return class_1802.field_8069;
   }
}
