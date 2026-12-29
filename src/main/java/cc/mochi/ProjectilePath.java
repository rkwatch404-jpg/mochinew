package cc.mochi262;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_239;
import net.minecraft.class_243;

public record ProjectilePath(int startAge, class_243 start, List<ProjectileSegment> segments) {
   public ProjectileSegment computeProjectileSegment(int intValue) {
      int intValue2 = intValue - this.startAge - 1;
      return intValue2 >= 0 && intValue2 < getSegments(this).size() ? this.segments.get(intValue2) : null;
   }

   public class_239 computeHitResult() {
      class_239 hit;
      if (this.segments.isEmpty()) {
         hit = null;
         ThreadLocalRandom.current().nextInt(11);
      } else {
         hit = getSegments(this).get(this.segments.size() - 1).getHit();
      }

      return hit;
   }

   public List getSegments22() {
      return getSegments(this);
   }

   public static int getStartAge(ProjectilePath projectilePath) {
      return projectilePath.startAge;
   }

   public int getStartAge2() {
      return getStartAge(this);
   }

   public int computeInt() {
      return getStartAge(this) + this.segments.size();
   }

   public static List<ProjectileSegment> getSegments(ProjectilePath projectilePath) {
      return projectilePath.segments;
   }

   public class_243 computeVec3d(int intValue) {
      if (intValue == this.startAge) {
         return this.start;
      }

      ProjectileSegment projectileSegment = this.computeProjectileSegment(intValue);
      return projectileSegment == null ? null : projectileSegment.computeVec3d();
   }

   public static class_243 getStart(ProjectilePath projectilePath) {
      return projectilePath.start;
   }

   public boolean checkCondition(int intValue) {
      ProjectileSegment projectileSegment = this.computeProjectileSegment(intValue);
      return projectileSegment != null && projectileSegment.getLeftOwner();
   }

   public class_243 getStart2() {
      return getStart(this);
   }
}
