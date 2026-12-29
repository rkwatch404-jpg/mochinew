package cc.mochi;

import java.util.List;
import net.minecraft.AABB;
import net.minecraft.BlockState;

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
