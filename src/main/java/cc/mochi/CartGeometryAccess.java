package cc.mochi262;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.SlabType;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.ClipContext;
import net.minecraft.tags.TagKey;
import net.minecraft.core.Direction.Plane;

public class CartGeometryAccess {
   public static SlabType getBOTTOM() {
      return SlabType.BOTTOM;
   }

   public static double getX(Vec3 vec3d) {
      return vec3d.x;
   }

   public static double getMinY(AABB box) {
      return box.minY;
   }

   public static double getMinZ(AABB box) {
      return box.minZ;
   }

   public static EnumProperty<SlabType> getTYPE() {
      return SlabBlock.TYPE;
   }

   public static double getZ(Vec3 vec3d) {
      return vec3d.z;
   }

   public static double getY(Vec3 vec3d) {
      return vec3d.y;
   }

   public static double getMaxZ(AABB box) {
      return box.maxZ;
   }

   public static Direction getUP() {
      return Direction.UP;
   }

   public static Direction getWEST() {
      return Direction.WEST;
   }

   public static Direction getSOUTH() {
      return Direction.SOUTH;
   }

   public static double getMinX(AABB box) {
      return box.minX;
   }

   public static Direction getEAST() {
      return Direction.EAST;
   }

   public static Plane getHORIZONTAL() {
      return Plane.HORIZONTAL;
   }

   public static ClipContext.Block getCOLLIDER() {
      return ClipContext.Block.COLLIDER;
   }

   public static Direction getNORTH() {
      return Direction.NORTH;
   }

   public static TagKey<Fluid> getWATER() {
      return FluidTags.WATER;
   }

   public static TagKey<Block> getFIRE() {
      return BlockTags.FIRE;
   }

   public static Block getTNT() {
      return Blocks.TNT;
   }
}
