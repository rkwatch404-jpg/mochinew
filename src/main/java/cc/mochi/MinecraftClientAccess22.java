package cc.mochi262;

import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_239;
import net.minecraft.class_2758;
import net.minecraft.class_310;
import net.minecraft.class_4969;
import net.minecraft.class_746;

public class MinecraftClientAccess22 {
   public static class_746 getPlayer(class_310 minecraftClient) {
      return minecraftClient.field_1724;
   }

   public static class_2248 getRESPAWN_ANCHOR() {
      return class_2246.field_23152;
   }

   public static class_239 getCrosshairTarget(class_310 minecraftClient) {
      return minecraftClient.field_1765;
   }

   public static class_2758 getCHARGES() {
      return class_4969.field_23153;
   }
}
