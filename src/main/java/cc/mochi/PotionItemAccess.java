package cc.mochi262;

import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1844;
import net.minecraft.class_310;
import net.minecraft.class_746;
import net.minecraft.class_9331;
import net.minecraft.class_9334;

public class PotionItemAccess {
   public static class_1799 getEMPTY() {
      return class_1799.field_8037;
   }

   public static class_1792 getSPLASH_POTION() {
      return class_1802.field_8436;
   }

   public static class_9331<class_1844> getPOTION_CONTENTS() {
      return class_9334.field_49651;
   }

   public static AnchorAvailability getREADY() {
      return AnchorAvailability.READY;
   }

   public static class_1792 getAIR() {
      return class_1802.field_8162;
   }

   public static AnchorAvailability getEMPTY2() {
      return AnchorAvailability.EMPTY;
   }

   public static class_9331<Boolean> getENCHANTMENT_GLINT_OVERRIDE() {
      return class_9334.field_49641;
   }

   public static class_746 getPlayer(class_310 minecraftClient) {
      return minecraftClient.field_1724;
   }

   public static class_1792 getPOTION() {
      return class_1802.field_8574;
   }

   public static class_1792 getLINGERING_POTION() {
      return class_1802.field_8150;
   }

   public static AnchorAvailability getMISSING() {
      return AnchorAvailability.MISSING;
   }
}
