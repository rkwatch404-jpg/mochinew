package cc.mochi;

import net.minecraft.Blocks;
import net.minecraft.Block;
import net.minecraft.Direction;
import net.minecraft.AABB;
import net.minecraft.Vec3;
import net.minecraft.SlabBlock;
import net.minecraft.EnumProperty;
import net.minecraft.SlabType;
import net.minecraft.BlockTags;
import net.minecraft.FluidTags;
import net.minecraft.Fluid;
import net.minecraft.TagKey;
import net.minecraft.Direction.Plane;
import net.minecraft.ClipContext.Block;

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

   public static Block getCOLLIDER() {
      return Block.COLLIDER;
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
