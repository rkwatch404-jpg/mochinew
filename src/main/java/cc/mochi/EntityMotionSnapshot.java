package cc.mochi262;

import net.minecraft.class_243;

public record EntityMotionSnapshot(int id, class_243 position, class_243 velocity) {
   public static class_243 getPosition(EntityMotionSnapshot entityMotionSnapshot) {
      return entityMotionSnapshot.position;
   }

   public class_243 getVelocity() {
      return this.velocity;
   }

   public class_243 getPosition2() {
      return getPosition(this);
   }

   public int getId() {
      return this.id;
   }
}
