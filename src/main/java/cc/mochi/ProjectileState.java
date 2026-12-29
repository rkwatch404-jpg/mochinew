package cc.mochi262;

import net.minecraft.world.phys.Vec3;

public record ProjectileState(int id, int owner, Vec3 position, Vec3 velocity) {
   public Vec3 getVelocity2() {
      return getVelocity(this);
   }

   public int getOwner() {
      return this.owner;
   }

   public Vec3 getPosition2() {
      return getPosition(this);
   }

   public int getId() {
      return this.id;
   }

   public static Vec3 getVelocity(ProjectileState projectileState) {
      return projectileState.velocity;
   }

   public static Vec3 getPosition(ProjectileState projectileState) {
      return projectileState.position;
   }
}
