package cc.mochi;

import java.util.List;
import net.minecraft.class_238;
import net.minecraft.class_2680;

public record BlockCollisionData(class_2680 state, List<class_238> collisions) {
   public List getCollisions2() {
      return getCollisions(this);
   }

   public class_2680 getState2() {
      return getState(this);
   }

   public static class_2680 getState(BlockCollisionData blockCollisionData) {
      return blockCollisionData.state;
   }

   public static List<class_238> getCollisions(BlockCollisionData blockCollisionData) {
      return blockCollisionData.collisions;
   }
}
