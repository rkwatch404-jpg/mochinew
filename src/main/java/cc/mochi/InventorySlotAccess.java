package cc.mochi262;

import net.minecraft.class_1703;
import net.minecraft.class_1713;
import net.minecraft.class_1735;
import net.minecraft.class_2371;
import net.minecraft.class_310;
import net.minecraft.class_636;
import net.minecraft.class_746;

public class InventorySlotAccess {
   public static class_746 getPlayer(class_310 minecraftClient) {
      return minecraftClient.field_1724;
   }

   public static int getId(class_1735 slot) {
      return slot.field_7874;
   }

   public static class_1713 getPICKUP() {
      return class_1713.field_7790;
   }

   public static int getY(class_1735 slot) {
      return slot.field_7872;
   }

   public static class_2371<class_1735> getSlots(class_1703 screenHandler) {
      return screenHandler.field_7761;
   }

   public static int getSyncId(class_1703 screenHandler) {
      return screenHandler.field_7763;
   }

   public static class_636 getInteractionManager(class_310 minecraftClient) {
      return minecraftClient.field_1761;
   }
}
