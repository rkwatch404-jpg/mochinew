package cc.mochi262;

import net.minecraft.world.item.Item;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.tags.ItemTags;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.tags.TagKey;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;

public class MinecraftClientAccess38 {
   public static LocalPlayer getPlayer(Minecraft minecraftClient) {
      return minecraftClient.player;
   }

   public static double getX(Vec3 vec3d) {
      return vec3d.x;
   }

   public static double getMinY(AABB box) {
      return box.minY;
   }

   public static double getZ(Vec3 vec3d) {
      return vec3d.z;
   }

   public static KeyMapping getUseKey(Options gameOptions) {
      return gameOptions.keyUse;
   }

   public static double getY(Vec3 vec3d) {
      return vec3d.y;
   }

   public static double getMaxZ(AABB box) {
      return box.maxZ;
   }

   public static TagKey<Item> getSPEARS() {
      return ItemTags.SPEARS;
   }

   public static ClientLevel getWorld(Minecraft minecraftClient) {
      return minecraftClient.level;
   }

   public static Options getOptions(Minecraft minecraftClient) {
      return minecraftClient.options;
   }

   public static HitResult getCrosshairTarget(Minecraft minecraftClient) {
      return minecraftClient.hitResult;
   }

   public static void setCrosshairTarget(Minecraft minecraftClient, HitResult crosshairTarget) {
      minecraftClient.hitResult = crosshairTarget;
   }

   public static MochiClient getINSTANCE() {
      return MochiClient.INSTANCE;
   }

   public static double getMaxY(AABB box) {
      return box.maxY;
   }

   public static double getMaxX(AABB box) {
      return box.maxX;
   }

   public static DataComponentType<ItemEnchantments> getENCHANTMENTS() {
      return DataComponents.ENCHANTMENTS;
   }

   public static double getMinZ(AABB box) {
      return box.minZ;
   }

   public static TagKey<Item> getSWORDS() {
      return ItemTags.SWORDS;
   }

   public static ActionPriority getHIGH() {
      return ActionPriority.HIGH;
   }

   public static Vec3 getZERO() {
      return Vec3.ZERO;
   }

   public static double getMinX(AABB box) {
      return box.minX;
   }
}
