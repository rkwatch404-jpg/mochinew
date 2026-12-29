package cc.mochi262;

import net.minecraft.class_1268;
import net.minecraft.class_1291;
import net.minecraft.class_1294;
import net.minecraft.class_1792;
import net.minecraft.class_1802;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_3489;
import net.minecraft.class_437;
import net.minecraft.class_636;
import net.minecraft.class_638;
import net.minecraft.class_6862;
import net.minecraft.class_6880;
import net.minecraft.class_746;
import net.minecraft.class_1269.class_9861;
import net.minecraft.class_239.class_240;

public class MinecraftClientAccess8 {
   public static class_638 getWorld(class_310 minecraftClient) {
      return minecraftClient.field_1687;
   }

   public static class_1268 getOFF_HAND() {
      return class_1268.field_5810;
   }

   public static class_6862<class_1792> getHOES() {
      return class_3489.field_42613;
   }

   public static class_636 getInteractionManager(class_310 minecraftClient) {
      return minecraftClient.field_1761;
   }

   public static class_1268 getMAIN_HAND() {
      return class_1268.field_5808;
   }

   public static class_437 getCurrentScreen(class_310 minecraftClient) {
      return minecraftClient.field_1755;
   }

   public static class_6862<class_1792> getSHOVELS() {
      return class_3489.field_42615;
   }

   public static class_315 getOptions(class_310 minecraftClient) {
      return minecraftClient.field_1690;
   }

   public static class_9861 getCLIENT() {
      return class_9861.field_52427;
   }

   public static class_304 getAttackKey(class_315 gameOptions) {
      return gameOptions.field_1886;
   }

   public static class_1792 getEND_CRYSTAL() {
      return class_1802.field_8301;
   }

   public static class_240 getBLOCK() {
      return class_240.field_1332;
   }

   public static class_746 getPlayer(class_310 minecraftClient) {
      return minecraftClient.field_1724;
   }

   public static class_6880<class_1291> getSTRENGTH() {
      return class_1294.field_5910;
   }
}
