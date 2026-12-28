package cc.mochi;

import net.minecraft.class_243;

public record ProjectileState(int id, int owner, class_243 position, class_243 velocity) {
   public class_243 getVelocity2() {
      return getVelocity(this);
   }

   public int getOwner() {
      return this.owner;
   }

   public class_243 getPosition2() {
      return getPosition(this);
   }

   public int getId() {
      return this.id;
   }

   public static class_243 getVelocity(ProjectileState projectileState) {
      return projectileState.velocity;
   }

   public static class_243 getPosition(ProjectileState projectileState) {
      return projectileState.position;
   }
}
