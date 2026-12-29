package cc.mochi262;

import net.minecraft.class_239;
import net.minecraft.class_243;

public record ProjectileSegment(int age, class_243 from, class_243 sweepEnd, class_243 velocity, float tolerance, class_239 hit, boolean leftOwner) {
   public class_243 getSweepEnd2() {
      return getSweepEnd(this);
   }

   public boolean getLeftOwner() {
      return this.leftOwner;
   }

   public class_243 getVelocity2() {
      return getVelocity(this);
   }

   public float getTolerance2() {
      return getTolerance(this);
   }

   public static class_243 getSweepEnd(ProjectileSegment projectileSegment) {
      return projectileSegment.sweepEnd;
   }

   public class_243 computeVec3d() {
      return this.hit != null ? this.hit.method_17784() : getFrom(this).method_1019(this.velocity);
   }

   public static class_243 getFrom(ProjectileSegment projectileSegment) {
      return projectileSegment.from;
   }

   public int getAge() {
      return this.age;
   }

   public static float getTolerance(ProjectileSegment projectileSegment) {
      return projectileSegment.tolerance;
   }

   public boolean checkCondition() {
      return this.hit != null;
   }

   public static class_243 getVelocity(ProjectileSegment projectileSegment) {
      return projectileSegment.velocity;
   }

   public class_239 getHit() {
      return this.hit;
   }

   public class_243 getFrom2() {
      return this.from;
   }
}
