package cc.mochi262;

import net.minecraft.class_1792;
import net.minecraft.class_1802;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_3489;
import net.minecraft.class_6862;
import net.minecraft.class_746;

public class MinecraftClientAccess37 {
   public static class_315 getOptions(class_310 minecraftClient) {
      return minecraftClient.field_1690;
   }

   public static class_746 getPlayer(class_310 minecraftClient) {
      return minecraftClient.field_1724;
   }

   public static class_6862<class_1792> getSWORDS() {
      return class_3489.field_42611;
   }

   public static class_1792 getTOTEM_OF_UNDYING() {
      return class_1802.field_8288;
   }

   public static class_304 getAttackKey(class_315 gameOptions) {
      return gameOptions.field_1886;
   }
}
