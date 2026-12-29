package cc.mochi262;

import cc.mochi262.event.types.TransferOrder;
import net.minecraft.class_1268;
import net.minecraft.class_1792;
import net.minecraft.class_1802;
import net.minecraft.class_1934;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_437;
import net.minecraft.class_636;
import net.minecraft.class_638;
import net.minecraft.class_746;

public class MinecraftClientAccess44 {
   public static class_746 getPlayer(class_310 minecraftClient) {
      return minecraftClient.field_1724;
   }

   public static class_638 getWorld(class_310 minecraftClient) {
      return minecraftClient.field_1687;
   }

   public static class_1268 getMAIN_HAND() {
      return class_1268.field_5808;
   }

   public static class_1792 getTNT_MINECART() {
      return class_1802.field_8069;
   }

   public static class_304 getUseKey(class_315 gameOptions) {
      return gameOptions.field_1904;
   }

   public static InstaCartState getTAKEBACK() {
      return InstaCartState.TAKEBACK;
   }

   public static TransferOrder getRECEIVE() {
      return TransferOrder.RECEIVE;
   }

   public static class_315 getOptions(class_310 minecraftClient) {
      return minecraftClient.field_1690;
   }

   public static class_1934 getSPECTATOR() {
      return class_1934.field_9219;
   }

   public static class_2350 getUP() {
      return class_2350.field_11036;
   }

   public static MochiClient getINSTANCE() {
      return MochiClient.INSTANCE;
   }

   public static double getMinY(class_238 box) {
      return box.field_1322;
   }

   public static double getMinZ(class_238 box) {
      return box.field_1321;
   }

   public static class_437 getCurrentScreen(class_310 minecraftClient) {
      return minecraftClient.field_1755;
   }

   public static double getMinX(class_238 box) {
      return box.field_1323;
   }

   public static InstaCartState getRAIL() {
      return InstaCartState.RAIL;
   }

   public static class_636 getInteractionManager(class_310 minecraftClient) {
      return minecraftClient.field_1761;
   }

   public static InstaCartState getHOLD() {
      return InstaCartState.HOLD;
   }

   public static InstaCartState getIDLE() {
      return InstaCartState.IDLE;
   }

   public static ActionPriority getHIGH() {
      return ActionPriority.HIGH;
   }
}
