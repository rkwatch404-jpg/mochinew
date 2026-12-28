package cc.mochi;

import net.minecraft.class_243;

public record KnockbackCandidate(float yaw, HazardVolume hazard, class_243 contact, int ticks, double score) {
   public float getYaw() {
      return this.yaw;
   }

   public HazardVolume getHazard2() {
      return getHazard(this);
   }

   public class_243 getContact2() {
      return getContact(this);
   }

   public int getTicks() {
      return this.ticks;
   }

   public double getScore() {
      return this.score;
   }

   public static class_243 getContact(KnockbackCandidate knockbackCandidate) {
      return knockbackCandidate.contact;
   }

   public static HazardVolume getHazard(KnockbackCandidate knockbackCandidate) {
      return knockbackCandidate.hazard;
   }
}
