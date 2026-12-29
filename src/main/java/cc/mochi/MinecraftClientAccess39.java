package cc.mochi262;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.NonNullList;
import net.minecraft.world.Container;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;

public class MinecraftClientAccess39 {
   public static int getX(Slot slot) {
      return slot.x;
   }

   public static LocalPlayer getPlayer(Minecraft minecraftClient) {
      return minecraftClient.player;
   }

   public static Container getInventory(Slot slot) {
      return slot.container;
   }

   public static KeyMapping[] getHotbarKeys(Options gameOptions) {
      return gameOptions.keyHotbarSlots;
   }

   public static KeyMapping getDropKey(Options gameOptions) {
      return gameOptions.keyDrop;
   }

   public static KeyMapping getInventoryKey(Options gameOptions) {
      return gameOptions.keyInventory;
   }

   public static InputConstants.Type getSCANCODE() {
      return InputConstants.Type.SCANCODE;
   }

   public static MultiPlayerGameMode getInteractionManager(Minecraft minecraftClient) {
      return minecraftClient.gameMode;
   }

   public static InputConstants.Type getKEYSYM() {
      return InputConstants.Type.KEYSYM;
   }

   public static Options getOptions(Minecraft minecraftClient) {
      return minecraftClient.options;
   }

   public static NonNullList<Slot> getSlots(AbstractContainerMenu screenHandler) {
      return screenHandler.slots;
   }

   public static int getId(Slot slot) {
      return slot.index;
   }

   public static int getSyncId(AbstractContainerMenu screenHandler) {
      return screenHandler.containerId;
   }

   public static ContainerInput getPICKUP() {
      return ContainerInput.PICKUP;
   }
}
