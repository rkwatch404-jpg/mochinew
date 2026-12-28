package cc.mochi;

import net.minecraft.class_1263;
import net.minecraft.class_1703;
import net.minecraft.class_1713;
import net.minecraft.class_1735;
import net.minecraft.class_2371;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_636;
import net.minecraft.class_746;
import net.minecraft.class_3675.class_307;

public class MinecraftClientAccess39 {
   public static int getX(class_1735 slot) {
      return slot.field_7873;
   }

   public static class_746 getPlayer(class_310 minecraftClient) {
      return minecraftClient.field_1724;
   }

   public static class_1263 getInventory(class_1735 slot) {
      return slot.field_7871;
   }

   public static class_304[] getHotbarKeys(class_315 gameOptions) {
      return gameOptions.field_1852;
   }

   public static class_304 getDropKey(class_315 gameOptions) {
      return gameOptions.field_1869;
   }

   public static class_304 getInventoryKey(class_315 gameOptions) {
      return gameOptions.field_1822;
   }

   public static class_307 getSCANCODE() {
      return class_307.field_1671;
   }

   public static class_636 getInteractionManager(class_310 minecraftClient) {
      return minecraftClient.field_1761;
   }

   public static class_307 getKEYSYM() {
      return class_307.field_1668;
   }

   public static class_315 getOptions(class_310 minecraftClient) {
      return minecraftClient.field_1690;
   }

   public static class_2371<class_1735> getSlots(class_1703 screenHandler) {
      return screenHandler.field_7761;
   }

   public static int getId(class_1735 slot) {
      return slot.field_7874;
   }

   public static int getSyncId(class_1703 screenHandler) {
      return screenHandler.field_7763;
   }

   public static class_1713 getPICKUP() {
      return class_1713.field_7790;
   }
}
