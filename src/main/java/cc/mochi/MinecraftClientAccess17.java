package cc.mochi;

import net.minecraft.LivingEntity;
import net.minecraft.AABB;
import net.minecraft.HitResult;
import net.minecraft.Vec3;
import net.minecraft.KeyMapping;
import net.minecraft.Minecraft;
import net.minecraft.Options;
import net.minecraft.Screen;
import net.minecraft.MultiPlayerGameMode;
import net.minecraft.ClientLevel;
import net.minecraft.LocalPlayer;

public class MinecraftClientAccess17 {
   public static LocalPlayer getPlayer(Minecraft minecraftClient) {
      return minecraftClient.player;
   }

   public static ClientLevel getWorld(Minecraft minecraftClient) {
      return minecraftClient.level;
   }

   public static MultiPlayerGameMode getInteractionManager(Minecraft minecraftClient) {
      return minecraftClient.gameMode;
   }

   public static int getHurtTime(LivingEntity livingEntity) {
      return livingEntity.hurtTime;
   }

   public static void setCrosshairTarget(Minecraft minecraftClient, HitResult crosshairTarget) {
      minecraftClient.hitResult = crosshairTarget;
   }

   public static Screen getCurrentScreen(Minecraft minecraftClient) {
      return minecraftClient.screen;
   }

   public static Options getOptions(Minecraft minecraftClient) {
      return minecraftClient.options;
   }

   public static KeyMapping getForwardKey(Options gameOptions) {
      return gameOptions.keyUp;
   }

   public static double getMinZ(AABB box) {
      return box.minZ;
   }

   public static double getMinY(AABB box) {
      return box.minY;
   }

   public static double getY(Vec3 vec3d) {
      return vec3d.y;
   }

   public static KeyMapping getUseKey(Options gameOptions) {
      return gameOptions.keyUse;
   }

   public static AttackWaitState getRELEASE_AND_WAIT() {
      return AttackWaitState.RELEASE_AND_WAIT;
   }

   public static double getX(Vec3 vec3d) {
      return vec3d.x;
   }

   public static boolean getBooleanState() {
      return AutoStunModule.booleanState;
   }
}
