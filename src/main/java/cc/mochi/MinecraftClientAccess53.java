package cc.mochi;

import net.minecraft.class_1268;
import net.minecraft.class_1792;
import net.minecraft.class_1802;
import net.minecraft.class_2248;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_310;
import net.minecraft.class_3481;
import net.minecraft.class_3489;
import net.minecraft.class_437;
import net.minecraft.class_636;
import net.minecraft.class_638;
import net.minecraft.class_6862;
import net.minecraft.class_746;
import net.minecraft.class_9278;
import net.minecraft.class_9331;
import net.minecraft.class_9334;
import net.minecraft.class_1269.class_9861;
import net.minecraft.class_239.class_240;

public class MinecraftClientAccess53 {
   public static class_746 getPlayer(class_310 minecraftClient) {
      return minecraftClient.field_1724;
   }

   public static class_638 getWorld(class_310 minecraftClient) {
      return minecraftClient.field_1687;
   }

   public static class_6862<class_1792> getWOODEN_SLABS() {
      return class_3489.field_15534;
   }

   public static class_1268 getMAIN_HAND() {
      return class_1268.field_5808;
   }

   public static class_240 getBLOCK() {
      return class_240.field_1332;
   }

   public static double getMinX(class_238 box) {
      return box.field_1323;
   }

   public static class_636 getInteractionManager(class_310 minecraftClient) {
      return minecraftClient.field_1761;
   }

   public static ActionPriority getHIGH() {
      return ActionPriority.HIGH;
   }

   public static double getMaxX(class_238 box) {
      return box.field_1320;
   }

   public static class_437 getCurrentScreen(class_310 minecraftClient) {
      return minecraftClient.field_1755;
   }

   public static class_1792 getFIREWORK_ROCKET() {
      return class_1802.field_8639;
   }

   public static class_2350 getUP() {
      return class_2350.field_11036;
   }

   public static double getMinY(class_238 box) {
      return box.field_1322;
   }

   public static class_6862<class_2248> getFIRE() {
      return class_3481.field_21952;
   }

   public static double getMinZ(class_238 box) {
      return box.field_1321;
   }

   public static class_9861 getCLIENT() {
      return class_9861.field_52427;
   }

   public static class_6862<class_2248> getRAILS() {
      return class_3481.field_15463;
   }

   public static class_9331<class_9278> getCHARGED_PROJECTILES() {
      return class_9334.field_49649;
   }
}
