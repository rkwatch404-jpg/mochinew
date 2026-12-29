package cc.mochi262;

import cc.mochi262.event.types.TransferOrder;
import java.awt.Color;
import net.minecraft.class_1268;
import net.minecraft.class_1291;
import net.minecraft.class_1294;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_437;
import net.minecraft.class_636;
import net.minecraft.class_638;
import net.minecraft.class_6880;

public class WorldRenderAccess {
   public static class_638 getWorld(class_310 minecraftClient) {
      return minecraftClient.field_1687;
   }

   public static double getMaxX(class_238 box) {
      return box.field_1320;
   }

   public static FontFace getMEDIUM() {
      return FontFace.MEDIUM;
   }

   public static double getX(class_243 vec3d) {
      return vec3d.field_1352;
   }

   public static double getMaxY(class_238 box) {
      return box.field_1325;
   }

   public static double getMinY(class_238 box) {
      return box.field_1322;
   }

   public static class_304 getJumpKey(class_315 gameOptions) {
      return gameOptions.field_1903;
   }

   public static class_304 getRightKey(class_315 gameOptions) {
      return gameOptions.field_1849;
   }

   public static class_636 getInteractionManager(class_310 minecraftClient) {
      return minecraftClient.field_1761;
   }

   public static class_315 getOptions(class_310 minecraftClient) {
      return minecraftClient.field_1690;
   }

   public static Color getWHITE() {
      return Color.WHITE;
   }

   public static double getMaxZ(class_238 box) {
      return box.field_1324;
   }

   public static class_1268 getMAIN_HAND() {
      return class_1268.field_5808;
   }

   public static class_437 getCurrentScreen(class_310 minecraftClient) {
      return minecraftClient.field_1755;
   }

   public static HudHorizontalAlignment getCENTRE() {
      return HudHorizontalAlignment.CENTRE;
   }

   public static double getY(class_243 vec3d) {
      return vec3d.field_1351;
   }

   public static double getZ(class_243 vec3d) {
      return vec3d.field_1350;
   }

   public static double getMinZ(class_238 box) {
      return box.field_1321;
   }

   public static Boolean getTRUE() {
      return Boolean.TRUE;
   }

   public static FontFace getSEMIBOLD() {
      return FontFace.SEMIBOLD;
   }

   public static double getMinX(class_238 box) {
      return box.field_1323;
   }

   public static class_304 getLeftKey(class_315 gameOptions) {
      return gameOptions.field_1913;
   }

   public static TransferOrder getRECEIVE() {
      return TransferOrder.RECEIVE;
   }

   public static Boolean getFALSE() {
      return Boolean.FALSE;
   }

   public static class_6880<class_1291> getJUMP_BOOST() {
      return class_1294.field_5913;
   }

   public static HudVerticalAlignment getBOTTOM() {
      return HudVerticalAlignment.BOTTOM;
   }
}
