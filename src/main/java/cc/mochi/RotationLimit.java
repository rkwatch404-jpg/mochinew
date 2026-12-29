package cc.mochi262;

import net.minecraft.class_3532;

public record RotationLimit(float yaw, float pitch, float maxTurn) {
   public float[] computeFloatArray(float floatValue, float floatValue2) {
      float floatValue3 = class_3532.method_15393(floatValue - this.yaw);
      float floatValue4 = class_3532.method_15363(floatValue2, -90.0F, 90.0F) - getPitch(this);
      float floatValue5 = (float)Math.sqrt(floatValue3 * floatValue3 + floatValue4 * floatValue4);
      float floatValue6;
      if (floatValue5 > this.maxTurn) {
         floatValue6 = this.maxTurn / floatValue5;
      } else {
         floatValue6 = 1.0F;
      }

      float floatValue62 = floatValue6;
      return new float[]{getYaw2(this) + floatValue3 * floatValue62, class_3532.method_15363(getPitch(this) + floatValue4 * floatValue62, -90.0F, 90.0F)};
   }

   public float getPitch5() {
      return getPitch(this);
   }

   public static RotationLimit createRotationLimit(float floatValue, float floatValue2) {
      return new RotationLimit(floatValue, floatValue2, Float.POSITIVE_INFINITY);
   }

   public float computeFloat(float floatValue, float floatValue2) {
      float floatValue3 = class_3532.method_15393(floatValue - this.yaw);
      float floatValue4 = class_3532.method_15363(floatValue2, -90.0F, 90.0F) - getPitch(this);
      return (float)Math.sqrt(floatValue3 * floatValue3 + floatValue4 * floatValue4);
   }

   public static float getPitch(RotationLimit rotationLimit) {
      return rotationLimit.pitch;
   }

   public float getMaxTurn() {
      return this.maxTurn;
   }

   public float getYaw() {
      return this.yaw;
   }

   public static float getYaw2(RotationLimit rotationLimit) {
      return rotationLimit.yaw;
   }
}
