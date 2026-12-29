package cc.mochi262;

import net.minecraft.class_243;

public record MovementSnapshot(class_243 spawn, class_243 movement, boolean onGround) {
   public boolean getOnGround() {
      return this.onGround;
   }

   public static class_243 getSpawn(MovementSnapshot movementSnapshot) {
      return movementSnapshot.spawn;
   }

   public class_243 getMovement2() {
      return getMovement(this);
   }

   public class_243 getSpawn2() {
      return getSpawn(this);
   }

   public static class_243 getMovement(MovementSnapshot movementSnapshot) {
      return movementSnapshot.movement;
   }
}
