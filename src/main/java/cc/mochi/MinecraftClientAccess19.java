package cc.mochi262;

import net.minecraft.class_1792;
import net.minecraft.class_1802;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_3489;
import net.minecraft.class_6862;
import net.minecraft.class_746;

public class MinecraftClientAccess19 {
   public static class_1792 getSHIELD() {
      return class_1802.field_8255;
   }

   public static class_315 getOptions(class_310 minecraftClient) {
      return minecraftClient.field_1690;
   }

   public static class_746 getPlayer(class_310 minecraftClient) {
      return minecraftClient.field_1724;
   }

   public static class_6862<class_1792> getAXES() {
      return class_3489.field_42612;
   }

   public static class_1792 getMACE() {
      return class_1802.field_49814;
   }

   public static class_304 getUseKey(class_315 gameOptions) {
      return gameOptions.field_1904;
   }

   public static class_6862<class_1792> getSWORDS() {
      return class_3489.field_42611;
   }

   public static class_1792 getTRIDENT() {
      return class_1802.field_8547;
   }
}
