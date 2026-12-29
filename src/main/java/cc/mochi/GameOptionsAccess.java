package cc.mochi262;

import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_315;

public class GameOptionsAccess {
   public static class_315 getOptions(class_310 minecraftClient) {
      return minecraftClient.field_1690;
   }

   public static class_304 getBackKey(class_315 gameOptions) {
      return gameOptions.field_1881;
   }

   public static class_304 getForwardKey(class_315 gameOptions) {
      return gameOptions.field_1894;
   }

   public static class_304 getLeftKey(class_315 gameOptions) {
      return gameOptions.field_1913;
   }

   public static class_304 getRightKey(class_315 gameOptions) {
      return gameOptions.field_1849;
   }
}
