package cc.mochi;

import net.minecraft.InteractionHand;
import net.minecraft.Item;
import net.minecraft.Items;
import net.minecraft.Block;
import net.minecraft.Direction;
import net.minecraft.AABB;
import net.minecraft.Minecraft;
import net.minecraft.BlockTags;
import net.minecraft.ItemTags;
import net.minecraft.Screen;
import net.minecraft.MultiPlayerGameMode;
import net.minecraft.ClientLevel;
import net.minecraft.TagKey;
import net.minecraft.LocalPlayer;
import net.minecraft.ChargedProjectiles;
import net.minecraft.DataComponentType;
import net.minecraft.DataComponents;
import net.minecraft.InteractionResult.SwingSource;
import net.minecraft.HitResult.Type;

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
      return minecraftClient.screen;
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
