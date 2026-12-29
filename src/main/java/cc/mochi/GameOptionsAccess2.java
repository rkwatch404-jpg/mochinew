package cc.mochi262;

import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_315;

public class GameOptionsAccess2 {
   public static class_315 getOptions(class_310 minecraftClient) {
      return minecraftClient.field_1690;
   }

   public static class_304 getSprintKey(class_315 gameOptions) {
      return gameOptions.field_1867;
   }
}
