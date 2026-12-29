package cc.mochi;

import cc.mochi.event.types.TransferOrder;
import net.minecraft.InteractionHand;
import net.minecraft.Item;
import net.minecraft.Items;
import net.minecraft.GameType;
import net.minecraft.Direction;
import net.minecraft.AABB;
import net.minecraft.KeyMapping;
import net.minecraft.Minecraft;
import net.minecraft.Options;
import net.minecraft.Screen;
import net.minecraft.MultiPlayerGameMode;
import net.minecraft.ClientLevel;
import net.minecraft.LocalPlayer;

public class MinecraftClientAccess44 {
   public static LocalPlayer getPlayer(Minecraft minecraftClient) {
      return minecraftClient.player;
   }

   public static ClientLevel getWorld(Minecraft minecraftClient) {
      return minecraftClient.level;
   }

   public static InteractionHand getMAIN_HAND() {
      return InteractionHand.MAIN_HAND;
   }

   public static Item getTNT_MINECART() {
      return Items.TNT_MINECART;
   }

   public static KeyMapping getUseKey(Options gameOptions) {
      return gameOptions.keyUse;
   }

   public static InstaCartState getTAKEBACK() {
      return InstaCartState.TAKEBACK;
   }

   public static TransferOrder getRECEIVE() {
      return TransferOrder.RECEIVE;
   }

   public static Options getOptions(Minecraft minecraftClient) {
      return minecraftClient.options;
   }

   public static GameType getSPECTATOR() {
      return GameType.SPECTATOR;
   }

   public static Direction getUP() {
      return Direction.UP;
   }

   public static MochiClient getINSTANCE() {
      return MochiClient.INSTANCE;
   }

   public static double getMinY(AABB box) {
      return box.minY;
   }

   public static double getMinZ(AABB box) {
      return box.minZ;
   }

   public static Screen getCurrentScreen(Minecraft minecraftClient) {
      return minecraftClient.screen;
   }

   public static double getMinX(AABB box) {
      return box.minX;
   }

   public static InstaCartState getRAIL() {
      return InstaCartState.RAIL;
   }

   public static MultiPlayerGameMode getInteractionManager(Minecraft minecraftClient) {
      return minecraftClient.gameMode;
   }

   public static InstaCartState getHOLD() {
      return InstaCartState.HOLD;
   }

   public static InstaCartState getIDLE() {
      return InstaCartState.IDLE;
   }

   public static ActionPriority getHIGH() {
      return ActionPriority.HIGH;
   }
}
