package cc.mochi262;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.AABB;
import net.minecraft.client.Minecraft;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.tags.TagKey;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.item.component.ChargedProjectiles;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.InteractionResult.SwingSource;
import net.minecraft.world.phys.HitResult.Type;

public class MinecraftClientAccess53 {
   public static LocalPlayer getPlayer(Minecraft minecraftClient) {
      return minecraftClient.player;
   }

   public static ClientLevel getWorld(Minecraft minecraftClient) {
      return minecraftClient.level;
   }

   public static TagKey<Item> getWOODEN_SLABS() {
      return ItemTags.WOODEN_SLABS;
   }

   public static InteractionHand getMAIN_HAND() {
      return InteractionHand.MAIN_HAND;
   }

   public static Type getBLOCK() {
      return Type.BLOCK;
   }

   public static double getMinX(AABB box) {
      return box.minX;
   }

   public static MultiPlayerGameMode getInteractionManager(Minecraft minecraftClient) {
      return minecraftClient.gameMode;
   }

   public static ActionPriority getHIGH() {
      return ActionPriority.HIGH;
   }

   public static double getMaxX(AABB box) {
      return box.maxX;
   }

   public static Screen getCurrentScreen(Minecraft minecraftClient) {
      return ScreenAccess.getScreen(minecraftClient);
   }

   public static Item getFIREWORK_ROCKET() {
      return Items.FIREWORK_ROCKET;
   }

   public static Direction getUP() {
      return Direction.UP;
   }

   public static double getMinY(AABB box) {
      return box.minY;
   }

   public static TagKey<Block> getFIRE() {
      return BlockTags.FIRE;
   }

   public static double getMinZ(AABB box) {
      return box.minZ;
   }

   public static SwingSource getCLIENT() {
      return SwingSource.CLIENT;
   }

   public static TagKey<Block> getRAILS() {
      return BlockTags.RAILS;
   }

   public static DataComponentType<ChargedProjectiles> getCHARGED_PROJECTILES() {
      return DataComponents.CHARGED_PROJECTILES;
   }
}
