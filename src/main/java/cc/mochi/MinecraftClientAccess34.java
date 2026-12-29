package cc.mochi;

import net.minecraft.Blocks;
import net.minecraft.Block;
import net.minecraft.Minecraft;
import net.minecraft.FluidTags;
import net.minecraft.Fluid;
import net.minecraft.ClientLevel;
import net.minecraft.TagKey;
import net.minecraft.LocalPlayer;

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
