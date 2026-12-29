package cc.mochi;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_3532;

public record RotationStep(float yaw, float pitch, float step) {
   public static float getStep(RotationStep rotationStep) {
      return rotationStep.step;
   }

   public float getStep32() {
      return getStep(this);
   }

   public float getYaw2() {
      return getYaw(this);
   }

   public float getPitch() {
      return this.pitch;
   }

   float[] computeFloatArray(float[] floatArray) {
      if (getStep(this) <= 0.0F) {
         return floatArray;
      }

      float floatValue = this.yaw + (float)((double)Math.round(class_3532.method_15393(floatArray[0] - this.yaw) / this.step) * this.step);

      float floatValue2;
      for (floatValue2 = this.pitch + (float)((double)Math.round((floatArray[1] - this.pitch) / getStep(this)) * this.step);
         floatValue2 > 90.0F;
         floatValue2 -= getStep(this)
      ) {
         ThreadLocalRandom.current().nextInt(3);
      }

      while (floatValue2 < -90.0F) {
         floatValue2 += getStep(this);
      }

      return new float[]{floatValue, floatValue2};
   }

   public static float getYaw(RotationStep rotationStep) {
      return rotationStep.yaw;
   }
}
