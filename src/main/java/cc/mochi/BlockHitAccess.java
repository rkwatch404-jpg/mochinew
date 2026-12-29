package cc.mochi262;

import net.minecraft.class_1792;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_239;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_3489;
import net.minecraft.class_638;
import net.minecraft.class_6862;
import net.minecraft.class_746;

public class BlockHitAccess {
   public static class_746 getPlayer(class_310 minecraftClient) {
      return minecraftClient.field_1724;
   }

   public static class_239 getCrosshairTarget(class_310 minecraftClient) {
      return minecraftClient.field_1765;
   }

   public static class_2248 getBEDROCK() {
      return class_2246.field_9987;
   }

   public static class_2248 getOBSIDIAN() {
      return class_2246.field_10540;
   }

   public static class_304 getUseKey(class_315 gameOptions) {
      return gameOptions.field_1904;
   }

   public static class_1792 getSHIELD() {
      return class_1802.field_8255;
   }

   public static class_315 getOptions(class_310 minecraftClient) {
      return minecraftClient.field_1690;
   }

   public static class_638 getWorld(class_310 minecraftClient) {
      return minecraftClient.field_1687;
   }

   public static class_6862<class_1792> getAXES() {
      return class_3489.field_42612;
   }

   public static class_1792 getGLOWSTONE() {
      return class_1802.field_8801;
   }

   public static class_1792 getEND_CRYSTAL() {
      return class_1802.field_8301;
   }
}
