package cc.mochi262;

import net.minecraft.class_1657;
import net.minecraft.class_310;

public final class EntityAccess {
   public static boolean testPlayerEntity(class_1657 playerEntity) {
      if (playerEntity == null) {
         return false;
      } else {
         class_310 minecraftClient = class_310.method_1551();
         if (minecraftClient.field_1724 == null) {
            return false;
         } else if (FriendManager.testUUID(playerEntity.method_5667())) {
            return true;
         } else {
            return playerEntity.method_5781() == null ? false : playerEntity.method_5781() == MinecraftClientAccess6.getPlayer(minecraftClient).method_5781();
         }
      }
   }

   private EntityAccess() {
   }
}
