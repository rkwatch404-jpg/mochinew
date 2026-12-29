package cc.mochi262;

import net.minecraft.class_1792;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2350;
import net.minecraft.class_239;
import net.minecraft.class_310;
import net.minecraft.class_638;
import net.minecraft.class_746;

public class MinecraftClientAccess23 {
   public static class_746 getPlayer(class_310 minecraftClient) {
      return minecraftClient.field_1724;
   }

   public static class_1792 getGLOWSTONE() {
      return class_1802.field_8801;
   }

   public static class_2248 getRESPAWN_ANCHOR() {
      return class_2246.field_23152;
   }

   public static class_638 getWorld(class_310 minecraftClient) {
      return minecraftClient.field_1687;
   }

   public static void setBooleanState(boolean booleanState) {
      AnchorModule.booleanState = booleanState;
   }

   public static class_1792 getTOTEM_OF_UNDYING() {
      return class_1802.field_8288;
   }

   public static class_239 getCrosshairTarget(class_310 minecraftClient) {
      return minecraftClient.field_1765;
   }

   public static class_2350 getSOUTH() {
      return class_2350.field_11035;
   }

   public static boolean getBooleanState() {
      return AnchorModule.booleanState;
   }
}
