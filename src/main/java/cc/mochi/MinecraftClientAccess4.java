package cc.mochi262;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.Vec3;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraft.world.level.ClipContext;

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

   public static ClipContext.Block getOUTLINE() {
      return ClipContext.Block.OUTLINE;
   }

   public static ClipContext.Fluid getSOURCE_ONLY() {
      return ClipContext.Fluid.SOURCE_ONLY;
   }

   public static Block getFIRE() {
      return Blocks.FIRE;
   }

   public static ClipContext.Fluid getNONE() {
      return ClipContext.Fluid.NONE;
   }

   public static double getX(Vec3 vec3d) {
      return vec3d.x;
   }

   public static double getY(Vec3 vec3d) {
      return vec3d.y;
   }
}
