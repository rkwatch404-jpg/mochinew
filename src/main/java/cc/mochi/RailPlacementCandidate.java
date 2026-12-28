package cc.mochi;

import net.minecraft.class_2338;
import net.minecraft.class_243;

public record RailPlacementCandidate(class_2338 rail, class_2338 support, class_243 aimPoint, float yaw, float pitch, int[] intercepts) {
   public static int[] getIntercepts(RailPlacementCandidate railPlacementCandidate) {
      return railPlacementCandidate.intercepts;
   }

   public class_2338 getSupport2() {
      return getSupport(this);
   }

   public float getYaw2() {
      return getYaw(this);
   }

   public class_243 computeVec3d() {
      return ProjectileAimPlanner.computeVec3dForBlockPos(this.rail);
   }

   public class_2338 getRail2() {
      return getRail(this);
   }

   public static class_2338 getRail(RailPlacementCandidate railPlacementCandidate) {
      return railPlacementCandidate.rail;
   }

   public int computeInt() {
      int maxValue = Integer.MAX_VALUE;

      for (int intValue2 : this.intercepts) {
         if (intValue2 > 0) {
            maxValue = Math.min(maxValue, intValue2);
         }
      }

      return maxValue == Integer.MAX_VALUE ? -1 : maxValue;
   }

   public static class_243 getAimPoint(RailPlacementCandidate railPlacementCandidate) {
      return railPlacementCandidate.aimPoint;
   }

   public static float getYaw(RailPlacementCandidate railPlacementCandidate) {
      return railPlacementCandidate.yaw;
   }

   public int computeInt2(int intValue, int intValue2) {
      int intValue3 = 0;

      for (int intValue5 : getIntercepts(this)) {
         if (ColorInterpolation.checkCondition(intValue, intValue5, intValue2)) {
            intValue3++;
         }
      }

      return intValue3;
   }

   public static class_2338 getSupport(RailPlacementCandidate railPlacementCandidate) {
      return railPlacementCandidate.support;
   }

   public int[] getIntercepts32() {
      return getIntercepts(this);
   }

   public class_243 getAimPoint2() {
      return getAimPoint(this);
   }

   public float getPitch2() {
      return getPitch(this);
   }

   public int computeInt3() {
      return getIntercepts(this)[0];
   }

   public static float getPitch(RailPlacementCandidate railPlacementCandidate) {
      return railPlacementCandidate.pitch;
   }
}
