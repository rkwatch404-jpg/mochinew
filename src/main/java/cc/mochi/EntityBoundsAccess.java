package cc.mochi262;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;

public class EntityBoundsAccess {
   public static LocalPlayer getPlayer(Minecraft minecraftClient) {
      return minecraftClient.player;
   }

   public static double getMinX(AABB box) {
      return box.minX;
   }

   public static double getX(Vec3 vec3d) {
      return vec3d.x;
   }

   public static boolean getBooleanState() {
      return AutoStunModule.booleanState;
   }

   public static Item getSHIELD() {
      return Items.SHIELD;
   }

   public static double getMinZ(AABB box) {
      return box.minZ;
   }

   public static ClientLevel getWorld(Minecraft minecraftClient) {
      return minecraftClient.level;
   }

   public static void setBooleanState(boolean booleanState) {
      AutoStunModule.booleanState = booleanState;
   }

   public static double getY(Vec3 vec3d) {
      return vec3d.y;
   }

   public static double getMinY(AABB box) {
      return box.minY;
   }

   public static HitResult getCrosshairTarget(Minecraft minecraftClient) {
      return minecraftClient.hitResult;
   }
}
