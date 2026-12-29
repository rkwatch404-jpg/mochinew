package cc.mochi262;

import net.minecraft.class_1268;
import net.minecraft.class_1656;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_3486;
import net.minecraft.class_3611;
import net.minecraft.class_636;
import net.minecraft.class_638;
import net.minecraft.class_6862;
import net.minecraft.class_746;
import net.minecraft.class_757;
import net.minecraft.class_2350.class_2352;

public class MinecraftClientAccess32 {
   public static class_1792 getBUCKET() {
      return class_1802.field_8550;
   }

   public static class_1792 getAIR() {
      return class_1802.field_8162;
   }

   public static class_2352 getPOSITIVE() {
      return class_2352.field_11056;
   }

   public static class_746 getPlayer(class_310 minecraftClient) {
      return minecraftClient.field_1724;
   }

   public static double getMaxZ(class_238 box) {
      return box.field_1324;
   }

   public static class_638 getWorld(class_310 minecraftClient) {
      return minecraftClient.field_1687;
   }

   public static class_315 getOptions(class_310 minecraftClient) {
      return minecraftClient.field_1690;
   }

   public static class_6862<class_3611> getLAVA() {
      return class_3486.field_15518;
   }

   public static class_1799 getEMPTY() {
      return class_1799.field_8037;
   }

   public static class_6862<class_3611> getWATER() {
      return class_3486.field_15517;
   }

   public static class_636 getInteractionManager(class_310 minecraftClient) {
      return minecraftClient.field_1761;
   }

   public static boolean getAllowModifyWorld(class_1656 playerAbilities) {
      return playerAbilities.field_7476;
   }

   public static class_1268 getMAIN_HAND() {
      return class_1268.field_5808;
   }

   public static ActionPriority getLOW() {
      return ActionPriority.LOW;
   }

   public static class_2248 getCOBWEB() {
      return class_2246.field_10343;
   }

   public static class_1792 getPUFFERFISH_BUCKET() {
      return class_1802.field_8108;
   }

   public static double getMaxY(class_238 box) {
      return box.field_1325;
   }

   public static class_757 getGameRenderer(class_310 minecraftClient) {
      return minecraftClient.field_1773;
   }

   public static double getMinX(class_238 box) {
      return box.field_1323;
   }

   public static double getMinZ(class_238 box) {
      return box.field_1321;
   }

   public static class_1792 getCOBWEB2() {
      return class_1802.field_8786;
   }

   public static double getX(class_243 vec3d) {
      return vec3d.field_1352;
   }

   public static double getZ(class_243 vec3d) {
      return vec3d.field_1350;
   }

   public static class_1792 getWATER_BUCKET() {
      return class_1802.field_8705;
   }

   public static class_304 getAttackKey(class_315 gameOptions) {
      return gameOptions.field_1886;
   }

   public static double getMinY(class_238 box) {
      return box.field_1322;
   }
}
