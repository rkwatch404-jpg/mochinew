package cc.mochi;

import net.minecraft.class_243;
import net.minecraft.class_3532;

public final class RotationMath {
   public static class_243 computeVec3d(float floatValue, float floatValue2) {
      float floatValue3 = (float)Math.toRadians(floatValue);
      float floatValue4 = (float)Math.toRadians(floatValue2);
      double doubleValue = -Math.sin(floatValue3) * Math.cos(floatValue4);
      double doubleValue2 = -Math.sin(floatValue4);
      double doubleValue3 = Math.cos(floatValue3) * Math.cos(floatValue4);
      return new class_243(doubleValue, doubleValue2, doubleValue3).method_1029();
   }

   public static float computeFloat(float floatValue, float floatValue2) {
      return floatValue2 + class_3532.method_15393(floatValue - floatValue2);
   }

   public static float computeFloat2(double doubleValue) {
      float floatValue = (float)doubleValue * 0.6F + 0.2F;
      return floatValue * floatValue * floatValue * 1.2F;
   }

   public static float clamp(float floatValue) {
      return class_3532.method_15363(floatValue, -90.0F, 90.0F);
   }

   public static float wrapDegrees(float floatValue, float floatValue2) {
      return class_3532.method_15393(floatValue2 - floatValue);
   }

   public static float[] computeFloatArray(
      double doubleValue, double doubleValue2, double doubleValue3, double doubleValue4, double doubleValue5, double doubleValue6, float floatValue
   ) {
      double doubleValue7 = doubleValue4 - doubleValue;
      double doubleValue8 = doubleValue5 - doubleValue2;
      double doubleValue9 = doubleValue6 - doubleValue3;
      double doubleValue10 = Math.sqrt(doubleValue7 * doubleValue7 + doubleValue9 * doubleValue9);
      float floatValue2 = (float)Math.toDegrees(Math.atan2(doubleValue9, doubleValue7)) - 90.0F;
      float floatValue3 = (float)(-Math.toDegrees(Math.atan2(doubleValue8, doubleValue10)));
      return new float[]{computeFloat(floatValue2, floatValue), clamp(floatValue3)};
   }

   private RotationMath() {
   }

   public static double computeDouble(double doubleValue, double doubleValue2, boolean booleanValue) {
      return booleanValue ? class_3532.method_15393((float)(doubleValue2 - doubleValue)) : doubleValue2 - doubleValue;
   }

   public static float[] computeFloatArrayForVec3d(class_243 vec3d, class_243 vec3d2, float floatValue) {
      return computeFloatArray(vec3d.field_1352, vec3d.field_1351, vec3d.field_1350, vec3d2.field_1352, vec3d2.field_1351, vec3d2.field_1350, floatValue);
   }
}
