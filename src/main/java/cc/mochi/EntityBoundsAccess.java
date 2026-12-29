package cc.mochi;

import net.minecraft.Item;
import net.minecraft.Items;
import net.minecraft.AABB;
import net.minecraft.HitResult;
import net.minecraft.Vec3;
import net.minecraft.Minecraft;
import net.minecraft.ClientLevel;
import net.minecraft.LocalPlayer;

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
