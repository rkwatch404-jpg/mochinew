package cc.mochi;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.tags.TagKey;
import net.minecraft.client.player.LocalPlayer;

public class MinecraftClientAccess34 {
   public static LocalPlayer getPlayer(Minecraft minecraftClient) {
      return minecraftClient.player;
   }

   public static ObstacleKind getFLUID() {
      return ObstacleKind.FLUID;
   }

   public static ClientLevel getWorld(Minecraft minecraftClient) {
      return minecraftClient.level;
   }

   public static Block getCOBWEB() {
      return Blocks.COBWEB;
   }

   public static ObstacleKind getCOBWEB2() {
      return ObstacleKind.COBWEB;
   }

   public static TagKey<Fluid> getLAVA() {
      return FluidTags.LAVA;
   }
}
