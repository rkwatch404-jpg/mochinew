package cc.mochi;

import net.minecraft.InteractionHand;
import net.minecraft.GameType;
import net.minecraft.AABB;
import net.minecraft.HitResult;
import net.minecraft.Vec3;
import net.minecraft.Minecraft;
import net.minecraft.Screen;
import net.minecraft.MultiPlayerGameMode;
import net.minecraft.ClientLevel;
import net.minecraft.LocalPlayer;
import net.minecraft.HitResult.Type;
import net.minecraft.ClipContext.Fluid;

public class PlayerHitAccess {
   public static double getY(Vec3 vec3d) {
      return vec3d.y;
   }

   public static Type getBLOCK() {
      return Type.BLOCK;
   }

   public static MultiPlayerGameMode getInteractionManager(Minecraft minecraftClient) {
      return minecraftClient.gameMode;
   }

   public static HitResult getCrosshairTarget(Minecraft minecraftClient) {
      return minecraftClient.hitResult;
   }

   public static double getZ(Vec3 vec3d) {
      return vec3d.z;
   }

   public static double getX(Vec3 vec3d) {
      return vec3d.x;
   }

   public static InteractionHand getMAIN_HAND() {
      return InteractionHand.MAIN_HAND;
   }

   public static Fluid getNONE() {
      return Fluid.NONE;
   }

   public static ClientLevel getWorld(Minecraft minecraftClient) {
      return minecraftClient.level;
   }

   public static Screen getCurrentScreen(Minecraft minecraftClient) {
      return minecraftClient.screen;
   }

   public static double getMaxX(AABB box) {
      return box.maxX;
   }

   public static LocalPlayer getPlayer(Minecraft minecraftClient) {
      return minecraftClient.player;
   }

   public static GameType getSPECTATOR() {
      return GameType.SPECTATOR;
   }
}
