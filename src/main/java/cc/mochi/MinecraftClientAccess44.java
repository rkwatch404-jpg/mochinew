package cc.mochi;

import cc.mochi.event.types.TransferOrder;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.AABB;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;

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
      return ScreenAccess.getScreen(minecraftClient);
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
