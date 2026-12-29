package cc.mochi262;

import java.util.List;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.block.state.BlockState;

public record BlockCollisionData(BlockState state, List<AABB> collisions) {
   public List getCollisions2() {
      return getCollisions(this);
   }

   public BlockState getState2() {
      return getState(this);
   }

   public static BlockState getState(BlockCollisionData blockCollisionData) {
      return blockCollisionData.state;
   }

   public static List<AABB> getCollisions(BlockCollisionData blockCollisionData) {
      return blockCollisionData.collisions;
   }
}
