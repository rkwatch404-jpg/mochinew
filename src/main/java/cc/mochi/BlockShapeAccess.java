package cc.mochi262;

import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.block.state.properties.SlabType;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.phys.HitResult.Type;

public class BlockShapeAccess {
   public static double getMinZ(AABB box) {
      return box.minZ;
   }

   public static double getMinY(AABB box) {
      return box.minY;
   }

   public static Block getCRAFTING_TABLE() {
      return Blocks.CRAFTING_TABLE;
   }

   public static SlabType getBOTTOM() {
      return SlabType.BOTTOM;
   }

   public static Type getBLOCK() {
      return Type.BLOCK;
   }

   public static double getZ(Vec3 vec3d) {
      return vec3d.z;
   }

   public static TagKey<Block> getTRAPDOORS() {
      return BlockTags.TRAPDOORS;
   }

   public static TagKey<Item> getWOODEN_SLABS() {
      return ItemTags.WOODEN_SLABS;
   }

   public static SlabType getTOP() {
      return SlabType.TOP;
   }

   public static TagKey<Block> getRAILS() {
      return BlockTags.RAILS;
   }

   public static double getX(Vec3 vec3d) {
      return vec3d.x;
   }

   public static TagKey<Block> getFENCE_GATES() {
      return BlockTags.FENCE_GATES;
   }

   public static Block getDAMAGED_ANVIL() {
      return Blocks.DAMAGED_ANVIL;
   }

   public static TagKey<Block> getDOORS() {
      return BlockTags.DOORS;
   }

   public static Direction getDOWN() {
      return Direction.DOWN;
   }

   public static Block getSMITHING_TABLE() {
      return Blocks.SMITHING_TABLE;
   }

   public static Type getMISS() {
      return Type.MISS;
   }

   public static Direction getUP() {
      return Direction.UP;
   }

   public static Block getRESPAWN_ANCHOR() {
      return Blocks.RESPAWN_ANCHOR;
   }

   public static Block getSTONECUTTER() {
      return Blocks.STONECUTTER;
   }

   public static double getMinX(AABB box) {
      return box.minX;
   }
}
