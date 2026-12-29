package cc.mochi;

import net.minecraft.Attribute;
import net.minecraft.Enchantment;
import net.minecraft.Enchantments;
import net.minecraft.Vec3;
import net.minecraft.Minecraft;
import net.minecraft.Attributes;
import net.minecraft.ResourceKey;
import net.minecraft.Holder;
import net.minecraft.LocalPlayer;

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
