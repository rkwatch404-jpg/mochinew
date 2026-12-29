package cc.mochi262;

import net.minecraft.class_1703;
import net.minecraft.class_1735;
import net.minecraft.class_1792;
import net.minecraft.class_1802;
import net.minecraft.class_2371;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_437;
import net.minecraft.class_636;
import net.minecraft.class_746;

public class InventoryPlayerAccess {
   public static class_437 getCurrentScreen(class_310 minecraftClient) {
      return minecraftClient.field_1755;
   }

   public static class_304 getSwapHandsKey(class_315 gameOptions) {
      return gameOptions.field_1831;
   }

   public static int getId(class_1735 slot) {
      return slot.field_7874;
   }

   public static class_1792 getTOTEM_OF_UNDYING() {
      return class_1802.field_8288;
   }

   public static class_746 getPlayer(class_310 minecraftClient) {
      return minecraftClient.field_1724;
   }

   public static class_636 getInteractionManager(class_310 minecraftClient) {
      return minecraftClient.field_1761;
   }

   public static int getX(class_1735 slot) {
      return slot.field_7873;
   }

   public static int getY(class_1735 slot) {
      return slot.field_7872;
   }

   public static class_315 getOptions(class_310 minecraftClient) {
      return minecraftClient.field_1690;
   }

   public static class_2371<class_1735> getSlots(class_1703 screenHandler) {
      return screenHandler.field_7761;
   }
}
