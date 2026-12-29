package cc.mochi;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.Vec3;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.ClipContext.Block;

public class MinecraftClientAccess4 {
   public static Type getBLOCK() {
      return Type.BLOCK;
   }

   public static ClientLevel getWorld(Minecraft minecraftClient) {
      return minecraftClient.level;
   }

   public static LocalPlayer getPlayer(Minecraft minecraftClient) {
      return minecraftClient.player;
   }

   public static Block getOUTLINE() {
      return Block.OUTLINE;
   }

   public static Fluid getSOURCE_ONLY() {
      return Fluid.SOURCE_ONLY;
   }

   public static Block getFIRE() {
      return Blocks.FIRE;
   }

   public static Fluid getNONE() {
      return Fluid.NONE;
   }

   public static double getX(Vec3 vec3d) {
      return vec3d.x;
   }

   public static double getY(Vec3 vec3d) {
      return vec3d.y;
   }
}
