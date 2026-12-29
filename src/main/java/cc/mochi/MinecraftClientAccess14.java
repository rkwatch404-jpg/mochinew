package cc.mochi262;

import net.minecraft.class_1656;
import net.minecraft.class_1792;
import net.minecraft.class_1802;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_437;
import net.minecraft.class_746;

public class MinecraftClientAccess14 {
   public static class_304 getJumpKey(class_315 gameOptions) {
      return gameOptions.field_1903;
   }

   public static class_304 getSprintKey(class_315 gameOptions) {
      return gameOptions.field_1867;
   }

   public static class_315 getOptions(class_310 minecraftClient) {
      return minecraftClient.field_1690;
   }

   public static class_746 getPlayer(class_310 minecraftClient) {
      return minecraftClient.field_1724;
   }

   public static boolean getFlying(class_1656 playerAbilities) {
      return playerAbilities.field_7479;
   }

   public static class_437 getCurrentScreen(class_310 minecraftClient) {
      return minecraftClient.field_1755;
   }

   public static class_1792 getELYTRA() {
      return class_1802.field_8833;
   }
}
