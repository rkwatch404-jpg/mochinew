package cc.mochi;

import net.minecraft.InteractionHand;
import net.minecraft.GameType;
import net.minecraft.HitResult;
import net.minecraft.Minecraft;
import net.minecraft.MultiPlayerGameMode;
import net.minecraft.ClientLevel;
import net.minecraft.LocalPlayer;
import net.minecraft.HitResult.Type;

public class MinecraftClientAccess28 {
   public static InteractionHand getMAIN_HAND() {
      return InteractionHand.MAIN_HAND;
   }

   public static Type getENTITY() {
      return Type.ENTITY;
   }

   public static ClientLevel getWorld(Minecraft minecraftClient) {
      return minecraftClient.level;
   }

   public static LocalPlayer getPlayer(Minecraft minecraftClient) {
      return minecraftClient.player;
   }

   public static GameType getSPECTATOR() {
      return GameType.SPECTATOR;
   }

   public static HitResult getCrosshairTarget(Minecraft minecraftClient) {
      return minecraftClient.hitResult;
   }

   public static MultiPlayerGameMode getInteractionManager(Minecraft minecraftClient) {
      return minecraftClient.gameMode;
   }
}
