package cc.mochi262;

import net.minecraft.world.phys.Vec3;

public record KnockbackCandidate(float yaw, HazardVolume hazard, Vec3 contact, int ticks, double score) {
   public float getYaw() {
      return this.yaw;
   }

   public HazardVolume getHazard2() {
      return getHazard(this);
   }

   public Vec3 getContact2() {
      return getContact(this);
   }

   public int getTicks() {
      return this.ticks;
   }

   public double getScore() {
      return this.score;
   }

   public static Vec3 getContact(KnockbackCandidate knockbackCandidate) {
      return knockbackCandidate.contact;
   }

   public static HazardVolume getHazard(KnockbackCandidate knockbackCandidate) {
      return knockbackCandidate.hazard;
   }
}
