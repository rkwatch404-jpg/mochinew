package cc.mochi262;

import net.minecraft.class_1735;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_437;
import net.minecraft.class_636;
import net.minecraft.class_746;
import net.minecraft.class_3675.class_307;

public class MinecraftClientAccess51 {
   public static class_315 getOptions(class_310 minecraftClient) {
      return minecraftClient.field_1690;
   }

   public static class_746 getPlayer(class_310 minecraftClient) {
      return minecraftClient.field_1724;
   }

   public static class_437 getCurrentScreen(class_310 minecraftClient) {
      return minecraftClient.field_1755;
   }

   public static class_304 getRightKey(class_315 gameOptions) {
      return gameOptions.field_1849;
   }

   public static class_304 getForwardKey(class_315 gameOptions) {
      return gameOptions.field_1894;
   }

   public static class_304 getInventoryKey(class_315 gameOptions) {
      return gameOptions.field_1822;
   }

   public static class_636 getInteractionManager(class_310 minecraftClient) {
      return minecraftClient.field_1761;
   }

   public static class_304 getJumpKey(class_315 gameOptions) {
      return gameOptions.field_1903;
   }

   public static class_304 getPickItemKey(class_315 gameOptions) {
      return gameOptions.field_1871;
   }

   public static int getY(class_1735 slot) {
      return slot.field_7872;
   }

   public static class_304 getLeftKey(class_315 gameOptions) {
      return gameOptions.field_1913;
   }

   public static class_304 getDropKey(class_315 gameOptions) {
      return gameOptions.field_1869;
   }

   public static class_307 getSCANCODE() {
      return class_307.field_1671;
   }

   public static int getX(class_1735 slot) {
      return slot.field_7873;
   }

   public static int getId(class_1735 slot) {
      return slot.field_7874;
   }

   public static class_304 getSwapHandsKey(class_315 gameOptions) {
      return gameOptions.field_1831;
   }

   public static class_304[] getHotbarKeys(class_315 gameOptions) {
      return gameOptions.field_1852;
   }
}
