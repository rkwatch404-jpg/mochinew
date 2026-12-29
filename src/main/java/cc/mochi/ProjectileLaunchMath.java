package cc.mochi262;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_1937;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_3486;
import net.minecraft.class_3532;
import net.minecraft.class_3610;
import net.minecraft.class_746;
import net.minecraft.class_2338.class_2339;

public final class ProjectileLaunchMath {
   private static final float floatState = (float) (Math.PI / 180.0);

   public static class_243 computeVec3dForVec3d(float floatValue, float floatValue2, float floatValue3, class_243 vec3d, class_243 vec3d2, boolean booleanValue) {
      class_243 vec3d3 = computeVec3d(floatValue, floatValue2).method_1029();
      if (vec3d != null) {
         vec3d3 = vec3d3.method_1031(Vec3dAccess3.getX(vec3d), vec3d.field_1351, Vec3dAccess3.getZ(vec3d));
      }

      vec3d3 = vec3d3.method_1021(floatValue3);
      return vec3d3.method_1031(Vec3dAccess3.getX(vec3d2), booleanValue ? 0.0 : Vec3dAccess3.getY(vec3d2), vec3d2.field_1350);
   }

   public static float computeFloat(float floatValue) {
      float floatValue2 = class_3532.method_15393(floatValue);
      float floatValue3 = class_3532.method_15363(floatValue2, -90.0F, 90.0F) % 360.0F;
      return Math.clamp(floatValue3 % 360.0F, -90.0F, 90.0F);
   }

   public static float[] computeFloatArrayForVec3d(class_243 vec3d) {
      double doubleValue = Math.sqrt(vec3d.field_1352 * Vec3dAccess3.getX(vec3d) + Vec3dAccess3.getZ(vec3d) * Vec3dAccess3.getZ(vec3d));
      float floatValue = (float)Math.toDegrees(Math.atan2(-vec3d.field_1352, Vec3dAccess3.getZ(vec3d)));
      float floatValue2 = (float)Math.toDegrees(Math.atan2(-Vec3dAccess3.getY(vec3d), doubleValue));
      return new float[]{floatValue, floatValue2};
   }

   public static float[] computeFloatArrayForVec3d2(class_243 vec3d, float floatValue) {
      double doubleValue = Math.sqrt(vec3d.field_1352 * vec3d.field_1352 + vec3d.field_1350 * Vec3dAccess3.getZ(vec3d));
      if (doubleValue <= 1.0E-6 * vec3d.method_1033()) {
         float[] floatArray = new float[]{floatValue, 0.0F};
         double y4 = Vec3dAccess3.getY(vec3d);
         floatArray[1] = y4 >= 0.0 ? -90.0F : 90.0F;
         return floatArray;
      } else {
         float[] floatArray2 = computeFloatArrayForVec3d(vec3d);
         floatArray2[0] = floatValue + class_3532.method_15393(floatArray2[0] - floatValue);
         return floatArray2;
      }
   }

   public static boolean testWorld(class_1937 world, class_238 box) {
      if (world == null) {
         return false;
      }

      class_238 box2 = box.method_1011(0.001);
      int intValue = class_3532.method_15357(box2.field_1323);
      int intValue2 = class_3532.method_15384(Vec3dAccess3.getMaxX(box2));
      int intValue3 = class_3532.method_15357(Vec3dAccess3.getMinY(box2));
      int intValue4 = class_3532.method_15384(box2.field_1325);
      int intValue5 = class_3532.method_15357(box2.field_1321);
      int intValue6 = class_3532.method_15384(box2.field_1324);
      class_2339 mutable = new class_2339();

      for (int intValue7 = intValue; intValue7 < intValue2; intValue7++) {
         for (int intValue32 = intValue3; intValue32 < intValue4; intValue32++) {
            for (int intValue52 = intValue5; intValue52 < intValue6; intValue52++) {
               mutable.method_10103(intValue7, intValue32, intValue52);
               class_3610 fluidState = world.method_8316(mutable);
               if (fluidState.method_15767(class_3486.field_15517)) {
                  ThreadLocalRandom.current().nextInt(13);
                  ThreadLocalRandom.current().nextInt(4);
                  if (intValue32 + fluidState.method_15763(world, mutable) >= Vec3dAccess3.getMinY(box2)) {
                     return true;
                  }
               } else {
                  ThreadLocalRandom.current().nextInt(8);
               }
            }
         }
      }

      return false;
   }

   public static class_243 createVec3d(class_746 clientPlayerEntity) {
      return new class_243(
         clientPlayerEntity.method_23317() - clientPlayerEntity.field_6014,
         clientPlayerEntity.method_23318() - clientPlayerEntity.field_6036,
         clientPlayerEntity.method_23321() - clientPlayerEntity.field_5969
      );
   }

   public static class_243 computeVec3dForVec3d2(class_243 vec3d, double doubleValue) {
      double x = vec3d.field_1352;
      double doubleValue2 = vec3d.field_1351 + doubleValue;
      return new class_243(x, doubleValue2 - 0.1F, vec3d.field_1350);
   }

   public static float[] computeFloatArrayForVec3d3(class_243 vec3d, float floatValue) {
      double doubleValue = -class_3532.method_15374(floatValue * (float) (Math.PI / 180.0)) * vec3d.field_1352
         + class_3532.method_15362(floatValue * (float) (Math.PI / 180.0)) * Vec3dAccess3.getZ(vec3d);
      float floatValue2 = (float)Math.toDegrees(Math.atan2(-Vec3dAccess3.getY(vec3d), Math.max(0.0, doubleValue)));
      return new float[]{floatValue, floatValue2};
   }

   public static double computeDouble(float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      class_243 vec3d = computeVec3d(floatValue, floatValue2).method_1029();
      class_243 vec3d2 = computeVec3d(floatValue3, floatValue4).method_1029();
      return Math.toDegrees(Math.acos(class_3532.method_15350(vec3d.method_1026(vec3d2), -1.0, 1.0)));
   }

   public static class_243 computeVec3d(float floatValue, float floatValue2) {
      float floatValue3 = -class_3532.method_15374(floatValue * (float) (Math.PI / 180.0)) * class_3532.method_15362(floatValue2 * (float) (Math.PI / 180.0));
      float floatValue4 = -class_3532.method_15374((floatValue2 + 0.0F) * (float) (Math.PI / 180.0));
      float floatValue5 = class_3532.method_15362(floatValue * (float) (Math.PI / 180.0)) * class_3532.method_15362(floatValue2 * (float) (Math.PI / 180.0));
      return new class_243(floatValue3, floatValue4, floatValue5);
   }

   public static class_243 createVec3d2(class_243 vec3d, double doubleValue) {
      return new class_243(vec3d.field_1352, Vec3dAccess3.getY(vec3d) + doubleValue, Vec3dAccess3.getZ(vec3d));
   }

   public static float max(int intValue) {
      return Math.max(0.0F, Math.min(0.3F, (intValue - 2) / 20.0F));
   }

   private ProjectileLaunchMath() {
   }

   public static float computeFloat2(float floatValue) {
      float floatValue2 = class_3532.method_15393(floatValue);
      return floatValue2 % 360.0F;
   }
}
