package cc.mochi262;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;

public record CartCollisionScene(BlockPos rail, BlockPos slab, BlockState slabState, AABB cart, List<AABB> playerBoxes) {
   boolean testBlockPos(BlockPos blockPos) {
      AABB box = new AABB(blockPos);

      for (AABB box2 : getPlayerBoxes(this)) {
         if (box.intersects(box2)) {
            return true;
         }
      }

      return false;
   }

   public static BlockPos getSlab(CartCollisionScene cartCollisionScene) {
      return cartCollisionScene.slab;
   }

   public static AABB getCart(CartCollisionScene cartCollisionScene) {
      return cartCollisionScene.cart;
   }

   public static BlockPos getRail(CartCollisionScene cartCollisionScene) {
      return cartCollisionScene.rail;
   }

   public static BlockState getSlabState(CartCollisionScene cartCollisionScene) {
      return cartCollisionScene.slabState;
   }

   public AABB getCart2() {
      return getCart(this);
   }

   public List<AABB> getPlayerBoxes3() {
      return getPlayerBoxes(this);
   }

   AABB computeBoxForWorld(Level world) {
      if (getSlab(this) != null && !(world.getBlockState(this.slab).getBlock() instanceof SlabBlock)) {
         double x = getSlab(this).getX();
         double y = getSlab(this).getY();
         double z = getSlab(this).getZ();
         double doubleValue = this.slab.getX() + 1;
         double y2 = getSlab(this).getY();
         y2 += 0.5;
         int z2 = getSlab(this).getZ();
         return new AABB(x, y, z, doubleValue, y2, z2 + 1);
      } else {
         return null;
      }
   }

   public BlockState getSlabState2() {
      return this.slabState;
   }

   public BlockPos getSlab72() {
      return getSlab(this);
   }

   public BlockPos getRail2() {
      return getRail(this);
   }

   BlockState computeBlockStateForWorld(Level world, BlockPos blockPos) {
      if (blockPos.equals(this.rail)) {
         return BlocksAccess.getRAIL().defaultBlockState();
      } else if (getSlab(this) != null && blockPos.equals(this.slab)) {
         ThreadLocalRandom.current().nextInt(4);
         return getSlabState(this);
      } else {
         return world.getBlockState(blockPos);
      }
   }

   public static List<AABB> getPlayerBoxes(CartCollisionScene cartCollisionScene) {
      return cartCollisionScene.playerBoxes;
   }
}
