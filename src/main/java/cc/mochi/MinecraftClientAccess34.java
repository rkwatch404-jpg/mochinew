package cc.mochi262;

import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_310;
import net.minecraft.class_3486;
import net.minecraft.class_3611;
import net.minecraft.class_638;
import net.minecraft.class_6862;
import net.minecraft.class_746;

public class MinecraftClientAccess34 {
   public static class_746 getPlayer(class_310 minecraftClient) {
      return minecraftClient.field_1724;
   }

   public static ObstacleKind getFLUID() {
      return ObstacleKind.FLUID;
   }

   public static class_638 getWorld(class_310 minecraftClient) {
      return minecraftClient.field_1687;
   }

   public static class_2248 getCOBWEB() {
      return class_2246.field_10343;
   }

   public static ObstacleKind getCOBWEB2() {
      return ObstacleKind.COBWEB;
   }

   public static class_6862<class_3611> getLAVA() {
      return class_3486.field_15518;
   }
}
