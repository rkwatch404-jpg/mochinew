package cc.mochi;

import net.minecraft.Item;
import net.minecraft.AABB;
import net.minecraft.HitResult;
import net.minecraft.Vec3;
import net.minecraft.KeyMapping;
import net.minecraft.Minecraft;
import net.minecraft.Options;
import net.minecraft.ItemTags;
import net.minecraft.ClientLevel;
import net.minecraft.TagKey;
import net.minecraft.LocalPlayer;
import net.minecraft.ItemEnchantments;
import net.minecraft.DataComponentType;
import net.minecraft.DataComponents;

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
