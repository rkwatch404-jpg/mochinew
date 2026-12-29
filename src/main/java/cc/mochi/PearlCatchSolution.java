package cc.mochi262;

import net.minecraft.class_243;

public record PearlCatchSolution(
   float yaw, float pitch, class_243 velocity, int throwAge, int catchAge, class_243 catchPos, class_243 windPos, float confidence, float slip
) {
   public float getSlip() {
      return this.slip;
   }

   public float getPitch() {
      return this.pitch;
   }

   public float getYaw() {
      return this.yaw;
   }

   public float getConfidence2() {
      return getConfidence(this);
   }

   public static int getThrowAge(PearlCatchSolution pearlCatchSolution) {
      return pearlCatchSolution.throwAge;
   }

   public static float getConfidence(PearlCatchSolution pearlCatchSolution) {
      return pearlCatchSolution.confidence;
   }

   public static class_243 getWindPos(PearlCatchSolution pearlCatchSolution) {
      return pearlCatchSolution.windPos;
   }

   public class_243 getWindPos2() {
      return getWindPos(this);
   }

   public class_243 getVelocity() {
      return this.velocity;
   }

   public class_243 getCatchPos2() {
      return getCatchPos(this);
   }

   public int getCatchAge() {
      return this.catchAge;
   }

   public double computeDouble() {
      return this.confidence * (0.8 + 0.2 * getSlip2(this));
   }

   public int getThrowAge2() {
      return getThrowAge(this);
   }

   public static class_243 getCatchPos(PearlCatchSolution pearlCatchSolution) {
      return pearlCatchSolution.catchPos;
   }

   public static float getSlip2(PearlCatchSolution pearlCatchSolution) {
      return pearlCatchSolution.slip;
   }
}
