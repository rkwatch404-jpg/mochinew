package cc.mochi262;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.level.GameType;
import net.minecraft.world.phys.HitResult;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.phys.HitResult.Type;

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
