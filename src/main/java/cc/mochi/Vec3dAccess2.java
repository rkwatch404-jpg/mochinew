package cc.mochi262;

import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.phys.Vec3;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.Holder;
import net.minecraft.client.player.LocalPlayer;

public class Vec3dAccess2 {
   public static double getX(Vec3 vec3d) {
      return vec3d.x;
   }

   public static ResourceKey<Enchantment> getKNOCKBACK() {
      return Enchantments.KNOCKBACK;
   }

   public static Vec3 getZERO() {
      return Vec3.ZERO;
   }

   public static LocalPlayer getPlayer(Minecraft minecraftClient) {
      return minecraftClient.player;
   }

   public static double getY(Vec3 vec3d) {
      return vec3d.y;
   }

   public static double getZ(Vec3 vec3d) {
      return vec3d.z;
   }

   public static Holder<Attribute> getKNOCKBACK_RESISTANCE() {
      return Attributes.KNOCKBACK_RESISTANCE;
   }
}
