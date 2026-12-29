package cc.mochi262;

import cc.mochi262.event.types.TransferOrder;
import net.minecraft.class_1703;
import net.minecraft.class_1713;
import net.minecraft.class_1792;
import net.minecraft.class_1802;
import net.minecraft.class_310;
import net.minecraft.class_437;
import net.minecraft.class_636;
import net.minecraft.class_638;
import net.minecraft.class_746;

public class MinecraftClientAccess48 {
   public static class_746 getPlayer(class_310 minecraftClient) {
      return minecraftClient.field_1724;
   }

   public static class_638 getWorld(class_310 minecraftClient) {
      return minecraftClient.field_1687;
   }

   public static BooleanSetting getAutoOpenGUISetting() {
      return HoverTotemModule.autoOpenGUISetting;
   }

   public static class_437 getCurrentScreen(class_310 minecraftClient) {
      return minecraftClient.field_1755;
   }

   public static int getSyncId(class_1703 screenHandler) {
      return screenHandler.field_7763;
   }

   public static class_636 getInteractionManager(class_310 minecraftClient) {
      return minecraftClient.field_1761;
   }

   public static BooleanSetting getIgnoreOffhandSetting() {
      return HoverTotemModule.ignoreOffhandSetting;
   }

   public static TransferOrder getSEND() {
      return TransferOrder.SEND;
   }

   public static class_1713 getQUICK_MOVE() {
      return class_1713.field_7794;
   }

   public static class_1713 getSWAP() {
      return class_1713.field_7791;
   }

   public static class_1792 getTOTEM_OF_UNDYING() {
      return class_1802.field_8288;
   }

   public static TransferOrder getRECEIVE() {
      return TransferOrder.RECEIVE;
   }
}
