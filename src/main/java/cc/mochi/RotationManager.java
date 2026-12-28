package cc.mochi;

import java.util.Random;
import java.util.function.Supplier;
import net.minecraft.class_1297;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_746;

public class RotationManager {
   private static final class_310 minecraftClient = class_310.method_1551();
   private static float floatState;
   private static int intState;
   private static final Random random = new Random();
   private static boolean booleanState;
   private static float floatState2;
   private static float floatState3;
   private static boolean booleanState2;
   private static final HumanizedAimController humanizedAimController = new HumanizedAimController(random);
   private static float yaw2;
   private static float pitch2;
   private static float floatState4;
   private static float yaw3;
   private static float pitch3;
   private static float floatState5;
   private static float pitch4;
   private static boolean booleanState3;
   private static ActionPriority actionPriority = ActionPriority.LOWEST;
   private static long longState;
   private static float floatState6;
   private static float floatState7;
   private static long timestampMillis;
   private static long currentTick222 = Long.MIN_VALUE;
   private static float floatState8;
   private static boolean booleanState4;
   private static float floatState9;
   private static boolean booleanState5;
   private static long currentTick223 = Long.MIN_VALUE;
   private static class_746 clientPlayerEntity;
   private static float yaw4;
   private static final float[] floatArray2 = new float[2];
   private static Object object;
   private static boolean booleanState6;
   private static Object object2;
   private static boolean booleanState7;
   private static Supplier<class_243> supplier;
   private static float floatState10;
   private static int age2 = Integer.MIN_VALUE;
   private static float floatState11;
   private static class_746 clientPlayerEntity2;
   private static long longState2;
   private static long longState3;
   private static float floatState12;
   private static boolean booleanState8;
   private static float floatState13;
   private static float floatState14;
   private static double doubleState = 0.016666666666666666;
   private static final Object object3 = new Object();
   private static float floatState15;
   private static long timestampMillis2 = -1L;

   public static boolean checkCondition() {
      return booleanState && booleanState7;
   }

   private static void updateStateForRotationProfile(long longValue, RotationProfile rotationProfile) {
      long longState4 = rotationProfile.getLongState();
      booleanState4 = longState4 <= 0L;
      longState = longValue + longState4;
   }

   public static void updateState(Object objectValue) {
      if (booleanState && (object == null || object == objectValue)) {
         updateState4();
      }
   }

   public static void updateState2(float floatValue) {
      updateState8(false, 0.0F, 0.0F);
   }

   public static void updateState3() {
      updateState9(object3);
   }

   private static double computeDouble(long timestampMillis22) {
      double doubleValue = 1.0;
      if (timestampMillis2 > 0L) {
         double doubleValue2 = timestampMillis22 - timestampMillis2;
         doubleValue = doubleValue2 / 16.666666666666668;
         doubleValue = class_3532.method_15350(doubleValue, 0.05, 3.0);
      }

      timestampMillis2 = timestampMillis22;
      return doubleValue;
   }

   public static void updateStateForClientPlayerEntity(class_746 clientPlayerEntity3, double doubleValue, double doubleValue2) {
      if (checkCondition4() && clientPlayerEntity3 == minecraftClient.field_1724 && clientPlayerEntity3 == clientPlayerEntity2) {
         float yaw = clientPlayerEntity3.method_36454();
         float pitch = clientPlayerEntity3.method_36455();
         float lastYaw = clientPlayerEntity3.field_5982;
         float lastPitch = clientPlayerEntity3.field_6004;
         clientPlayerEntity3.method_36456(yaw3);
         clientPlayerEntity3.method_36457(pitch2);
         clientPlayerEntity3.method_5872(doubleValue, doubleValue2);
         yaw3 = clientPlayerEntity3.method_36454();
         pitch2 = clientPlayerEntity3.method_36455();
         clientPlayerEntity3.method_36456(yaw);
         clientPlayerEntity3.method_36457(pitch);
         clientPlayerEntity3.field_5982 = lastYaw;
         clientPlayerEntity3.field_6004 = lastPitch;
      } else {
         clientPlayerEntity3.method_5872(doubleValue, doubleValue2);
      }
   }

   public static boolean checkCondition2(Object objectValue) {
      if (booleanState && !booleanState7 && object == objectValue && supplier != null && minecraftClient.field_1724 != null) {
         class_243 vec3d;
         try {
            vec3d = supplier.get();
         } catch (RuntimeException failure) {
            return false;
         }

         if (vec3d == null) {
            return false;
         }

         float[] floatArray = computeFloatArrayForVec3d(vec3d, yaw2);
         yaw2 = floatArray[0];
         pitch3 = floatArray[1];
         humanizedAimController.updateState3(false);
         minecraftClient.field_1724.method_36456(yaw2);
         if (!booleanState6) {
            minecraftClient.field_1724.method_36457(pitch3);
         }

         if (!booleanState8) {
            yaw3 = yaw2;
            pitch2 = pitch3;
         }

         yaw4 = yaw2;
         pitch4 = pitch3;
         return true;
      } else {
         return false;
      }
   }

   public static void updateStateForActionPriority(Object object4, ActionPriority actionPriority2, Supplier supplier2, RotationProfile rotationProfile) {
      if (minecraftClient.field_1724 != null && (!booleanState || object == object4 || actionPriority2.ordinal() > actionPriority.ordinal())) {
         long timestampMillis22 = System.currentTimeMillis();
         if (!booleanState || booleanState7 || object != object4) {
            boolean booleanValue = booleanState && object != null && object != object4;
            boolean booleanValue2 = booleanState7 && object == object4;
            boolean booleanValue3 = booleanValue || !booleanValue2 && object2 != object4;
            boolean booleanValue4 = booleanState && booleanState8 && minecraftClient.field_1724 != null;
            booleanState = true;
            booleanState7 = false;
            object = object4;
            actionPriority = actionPriority2;
            clientPlayerEntity2 = minecraftClient.field_1724;
            float lastYaw = minecraftClient.field_1724.method_36454();
            float lastPitch = minecraftClient.field_1724.method_36455();
            if (!booleanValue4) {
               yaw3 = lastYaw;
               pitch2 = lastPitch;
            } else if (!rotationProfile.isSilentAim()) {
               lastYaw = yaw3;
               lastPitch = pitch2;
               minecraftClient.field_1724.method_36456(lastYaw);
               minecraftClient.field_1724.field_5982 = lastYaw;
               minecraftClient.field_1724.method_36457(lastPitch);
               minecraftClient.field_1724.field_6004 = lastPitch;
            }

            yaw2 = lastYaw;
            pitch3 = lastPitch;
            yaw4 = lastYaw;
            pitch4 = lastPitch;
            timestampMillis2 = timestampMillis22;
            if (booleanValue3) {
               humanizedAimController.updateState3(true);
            }

            updateStateForRotationProfile(timestampMillis22, rotationProfile);
         }

         supplier = supplier2;
         booleanState8 = rotationProfile.isSilentAim();
         booleanState6 = rotationProfile.getBooleanState3();
         humanizedAimController.updateStateForRotationProfile(rotationProfile);
         booleanState5 = rotationProfile.getBooleanState() && rotationProfile.getBooleanState4();
      }
   }

   public static float[] computeFloatArrayForVec3d(class_243 vec3d, float floatValue) {
      if (minecraftClient.field_1724 == null) {
         return new float[]{0.0F, 0.0F};
      }

      class_243 eyePos = minecraftClient.field_1724.method_33571();
      return RotationMath.computeFloatArrayForVec3d(eyePos, vec3d, floatValue);
   }

   public static float computeFloat() {
      return booleanState ? pitch2 : (minecraftClient.field_1724 != null ? minecraftClient.field_1724.method_36455() : 0.0F);
   }

   public static float computeFloat2() {
      return booleanState ? yaw2 : (minecraftClient.field_1724 != null ? minecraftClient.field_1724.method_36454() : 0.0F);
   }

   private static void updateState4() {
      booleanState2 = false;
      if (booleanState8 && minecraftClient.field_1724 != null && minecraftClient.field_1724 == clientPlayerEntity2) {
         float yaw = minecraftClient.field_1724.method_36454();
         float lastYaw = yaw3 + 360.0F * Math.round((yaw - yaw3) / 360.0F);
         minecraftClient.field_1724.method_36456(lastYaw);
         minecraftClient.field_1724.field_5982 = lastYaw;
         if (!booleanState6) {
            minecraftClient.field_1724.method_36457(pitch2);
            minecraftClient.field_1724.field_6004 = pitch2;
         }
      }

      if (booleanState6 && booleanState3 && minecraftClient.field_1724 != null && minecraftClient.field_1724 == clientPlayerEntity2) {
         minecraftClient.field_1724.method_36457(RotationMath.clamp(minecraftClient.field_1724.method_36455() - floatState));
         minecraftClient.field_1724.field_6004 = minecraftClient.field_1724.method_36455();
      }

      booleanState = false;
      supplier = null;
      booleanState7 = false;
      object2 = object;
      object = null;
      actionPriority = ActionPriority.LOWEST;
      humanizedAimController.updateState3(false);
      booleanState3 = false;
      intState = 0;
      age2 = Integer.MIN_VALUE;
      clientPlayerEntity2 = null;
   }

   private static float computeFloat3(float floatValue, float floatValue2, float floatValue3, float floatValue4, float floatValue5) {
      float floatValue6 = floatValue5 * floatValue5;
      float floatValue7 = floatValue6 * floatValue5;
      return (2.0F * floatValue7 - 3.0F * floatValue6 + 1.0F) * floatValue
         + (floatValue7 - 2.0F * floatValue6 + floatValue5) * floatValue3
         + (-2.0F * floatValue7 + 3.0F * floatValue6) * floatValue2
         + (floatValue7 - floatValue6) * floatValue4;
   }

   public static boolean checkCondition3(float floatValue) {
      if (booleanState && supplier != null && !booleanState7) {
         class_243 vec3d = supplier.get();
         if (vec3d == null) {
            return false;
         }

         float[] floatArray = computeFloatArrayForVec3d(vec3d, yaw2);
         float floatValue2 = Math.abs(RotationMath.wrapDegrees(yaw2, floatArray[0]));
         float floatValue3 = Math.abs(RotationMath.wrapDegrees(pitch3, floatArray[1]));
         return floatValue2 < floatValue && (booleanState6 || floatValue3 < floatValue);
      } else {
         return false;
      }
   }

   public static float[] computeFloatArray(Object objectValue, float floatValue, float floatValue2, double doubleValue) {
      if (booleanState && !booleanState7 && object == objectValue) {
         double doubleValue2 = Math.max(doubleState, (System.currentTimeMillis() - timestampMillis2) / 1000.0);
         return humanizedAimController.computeFloatArray(yaw2, pitch3, floatValue, floatValue2, doubleValue, doubleValue2);
      } else {
         return null;
      }
   }

   public static class_243 computeVec3d(Object objectValue) {
      return booleanState && object == objectValue && minecraftClient.field_1724 != null
         ? minecraftClient.field_1724.method_33571().method_1019(RotationMath.computeVec3d(yaw2, pitch3).method_1021(100.0))
         : null;
   }

   public static boolean testEntity(class_1297 entity) {
      return booleanState && booleanState8 && minecraftClient.field_1724 != null && entity == minecraftClient.field_1724 && entity == clientPlayerEntity2;
   }

   private static float computeFloat4() {
      double doubleValue = (double)(System.currentTimeMillis() - timestampMillis) / longState3;
      double doubleValue2 = class_3532.method_15350(doubleValue, 0.0, 1.0);
      double doubleValue3 = doubleValue2 * doubleValue2 * doubleValue2 * (doubleValue2 * (doubleValue2 * 6.0 - 15.0) + 10.0);
      return (float)(1.0 - doubleValue3);
   }

   public static void updateStateForClientPlayerEntity2(class_746 clientPlayerEntity3) {
      if (booleanState2) {
         booleanState2 = false;
         if (booleanState
            && clientPlayerEntity3 == minecraftClient.field_1724
            && clientPlayerEntity3 == clientPlayerEntity2
            && currentTick222 == ActionSchedulers.getCurrentTick22()) {
            clientPlayerEntity3.field_5982 = floatState14;
            if (!booleanState6) {
               clientPlayerEntity3.field_6004 = floatState7;
            }
         }
      }
   }

   private static float computeFloat5(float floatValue, float floatValue2) {
      return floatValue2 != 0.0F && Math.signum(floatValue) == Math.signum(floatValue2)
         ? Math.signum(floatValue2) * Math.min(Math.abs(floatValue), 3.0F * Math.abs(floatValue2))
         : 0.0F;
   }

   public static float[] computeFloatArrayForEntity(class_1297 entity, float floatValue) {
      class_746 player = minecraftClient.field_1724;
      if (player != null && entity == player && !player.method_5765() && player == clientPlayerEntity2 && currentTick223 == ActionSchedulers.getCurrentTick22()
         )
       {
         float floatValue2 = class_3532.method_15363(floatValue, 0.0F, 1.0F);
         floatArray2[0] = computeFloat3(floatState2, floatState13, floatState8, floatState6, floatValue2) + (player.method_36454() - floatState13);
         floatArray2[1] = booleanState6
            ? player.method_61414(floatValue)
            : RotationMath.clamp(computeFloat3(floatState12, floatState15, floatState10, floatState9, floatValue2) + (player.method_36455() - floatState15));
         return floatArray2;
      } else {
         return null;
      }
   }

   public static float computeFloatForEntity(class_1297 entity, float floatValue) {
      class_746 player = minecraftClient.field_1724;
      if (player == null || entity != player || player.method_5765()) {
         return Float.NaN;
      } else if (testClientPlayerEntity(player)) {
         return player.method_36454() + floatState4 * computeFloat4();
      } else {
         return testClientPlayerEntity2(player)
            ? class_3532.method_16439(floatValue, floatState14, floatState5) + (player.method_36454() - floatState5)
            : Float.NaN;
      }
   }

   public static void updateState5() {
      updateState4();
   }

   public static boolean getBooleanState() {
      return booleanState;
   }

   public static boolean checkCondition4() {
      return booleanState && booleanState8;
   }

   public static float computeFloat6() {
      return booleanState ? yaw3 : (minecraftClient.field_1724 != null ? minecraftClient.field_1724.method_36454() : 0.0F);
   }

   private static int computeInt(float floatValue) {
      int intValue = class_3532.method_15340((int)(0.35F / floatValue), 1, 2);
      int intValue2 = random.nextBoolean() ? 1 : -1;
      if (intState >= intValue) {
         intValue2 = -1;
      } else if (intState <= -intValue) {
         intValue2 = 1;
      }

      return class_3532.method_15340(intState + intValue2, -intValue, intValue);
   }

   private static void updateState6(float floatValue, float floatValue2) {
      if (minecraftClient.field_1724 != null) {
         if (!booleanState3) {
            floatState = 0.0F;
            intState = 0;
            age2 = minecraftClient.field_1724.field_6012;
            booleanState3 = true;
         }

         float floatValue3 = minecraftClient.field_1724.method_36455() - floatState;
         int age = minecraftClient.field_1724.field_6012;
         boolean booleanValue = floatValue > 0.0F && Math.abs(floatValue2) >= 0.35F && Math.abs(floatValue3) < 88.0F;
         if (booleanValue) {
            if (age != age2) {
               age2 = age;
               intState = computeInt(floatValue);
            }
         } else {
            intState = 0;
            age2 = age;
         }

         float floatValue4 = floatValue3 + intState * floatValue;
         minecraftClient.field_1724.method_36457(RotationMath.clamp(floatValue4));
         floatState = minecraftClient.field_1724.method_36455() - floatValue3;
      }
   }

   private static void updateStateForVec3d(class_243 vec3d, class_243 vec3d2, float floatValue) {
      long currentTick22 = ActionSchedulers.getCurrentTick22();
      float floatValue2 = floatState5 - floatState14;
      float floatValue3 = floatState11 - floatState7;
      boolean booleanValue = currentTick223 == currentTick22 - 1L;
      boolean booleanValue2 = true;
      if (vec3d2 != null) {
         float[] floatArray = RotationMath.computeFloatArrayForVec3d(vec3d, vec3d2, floatState5);
         booleanValue2 = Math.abs(floatArray[0] - floatState5) <= floatValue && (booleanState6 || Math.abs(floatArray[1] - floatState11) <= floatValue);
      }

      floatState8 = computeFloat5(booleanValue ? floatState6 : 0.0F, floatValue2);
      floatState10 = computeFloat5(booleanValue ? floatState9 : 0.0F, floatValue3);
      floatState6 = computeFloat5(booleanValue2 ? 0.0F : floatValue2, floatValue2);
      floatState9 = computeFloat5(booleanValue2 ? 0.0F : floatValue3, floatValue3);
      floatState2 = floatState14;
      floatState13 = floatState5;
      floatState12 = floatState7;
      floatState15 = floatState11;
      currentTick223 = currentTick22;
   }

   private static boolean testClientPlayerEntity(class_746 clientPlayerEntity3) {
      if (longState3 <= 0L) {
         return false;
      }

      if (clientPlayerEntity3 == clientPlayerEntity && System.currentTimeMillis() - timestampMillis < longState3) {
         return true;
      }

      longState3 = 0L;
      clientPlayerEntity = null;
      return false;
   }

   public static float computeFloatForEntity2(class_1297 entity, float floatValue) {
      class_746 player = minecraftClient.field_1724;
      if (player == null || entity != player || player.method_5765()) {
         return Float.NaN;
      } else if (testClientPlayerEntity(player)) {
         return RotationMath.clamp(player.method_36455() + floatState3 * computeFloat4());
      } else {
         return testClientPlayerEntity2(player)
            ? RotationMath.clamp(class_3532.method_16439(floatValue, floatState7, floatState11) + (player.method_36455() - floatState11))
            : Float.NaN;
      }
   }

   public static void updateState7(Object objectValue, long longState22) {
      if (booleanState && object == objectValue && !booleanState8 && longState22 > 0L) {
         longState2 = longState22;
      }
   }

   public static float computeFloat7() {
      return booleanState ? pitch3 : (minecraftClient.field_1724 != null ? minecraftClient.field_1724.method_36455() : 0.0F);
   }

   private static boolean testClientPlayerEntity2(class_746 clientPlayerEntity3) {
      return booleanState && !booleanState8 && clientPlayerEntity3 == clientPlayerEntity2 && currentTick222 == ActionSchedulers.getCurrentTick22();
   }

   private static void updateState8(boolean booleanValue, float floatValue, float floatValue2) {
      if (booleanState && minecraftClient.field_1724 != null) {
         if (minecraftClient.field_1724 != clientPlayerEntity2) {
            updateState4();
         } else {
            long timestampMillis3 = System.currentTimeMillis();
            double doubleValue = computeDouble(timestampMillis3);
            if (!booleanValue) {
               doubleState = doubleValue / 60.0;
            }

            if (!booleanState8) {
               yaw3 = minecraftClient.field_1724.method_36454();
               pitch2 = minecraftClient.field_1724.method_36455();
            }

            boolean booleanValue2 = supplier != null && !booleanState7;
            if (booleanValue2 && !booleanState4) {
               if (timestampMillis3 < longState) {
                  return;
               }

               booleanState4 = true;
            }

            float floatValue3 = class_3532.method_15393(minecraftClient.field_1724.method_36454() - yaw4);
            float floatValue4 = minecraftClient.field_1724.method_36455() - pitch4;
            yaw2 += floatValue3;
            if (!booleanState6) {
               pitch3 = RotationMath.clamp(pitch3 + floatValue4);
            }

            class_243 vec3d = null;
            if (booleanValue2) {
               vec3d = supplier.get();
               if (vec3d == null) {
                  booleanState7 = true;
               }
            } else if (!booleanState7) {
               updateState4();
               return;
            }

            if (!booleanState7 || !(Math.abs(RotationMath.wrapDegrees(yaw2, yaw3)) < 0.5F) || !booleanState6 && !(Math.abs(pitch2 - pitch3) < 0.5F)) {
               class_243 eyePos = minecraftClient.field_1724.method_33571();
               float floatValue5 = RotationMath.computeFloat2((Double)minecraftClient.field_1690.method_42495().method_41753());
               if (booleanValue && !booleanState7) {
                  floatState14 = yaw2;
                  floatState7 = pitch3;
                  booleanState2 = true;
                  currentTick222 = ActionSchedulers.getCurrentTick22();
               }

               double[] doubleArray = booleanValue && !booleanState7
                  ? humanizedAimController.computeDoubleArrayForVec3d(yaw2, pitch3, eyePos, vec3d, floatValue, floatValue2, floatValue5)
                  : humanizedAimController.computeDoubleArrayForVec3d2(
                     yaw2,
                     pitch3,
                     eyePos.field_1352,
                     eyePos.field_1351,
                     eyePos.field_1350,
                     vec3d,
                     yaw3,
                     pitch2,
                     booleanState7,
                     floatValue5,
                     timestampMillis3,
                     doubleValue
                  );
               yaw2 = yaw2 + (float)doubleArray[0];
               if (!booleanState6) {
                  pitch3 = RotationMath.clamp(pitch3 + (float)doubleArray[1]);
               }

               if (booleanValue && !booleanState7) {
                  floatState5 = yaw2;
                  floatState11 = pitch3;
                  if (booleanState5) {
                     updateStateForVec3d(eyePos, vec3d, floatValue5);
                  }

                  if (longState2 > 0L && !booleanState8) {
                     clientPlayerEntity = minecraftClient.field_1724;
                     floatState4 = floatState14 - floatState5;
                     floatState3 = floatState7 - floatState11;
                     timestampMillis = timestampMillis3;
                     longState3 = longState2;
                  }

                  longState2 = 0L;
               }

               minecraftClient.field_1724.method_36456(yaw2);
               if (!booleanState6) {
                  minecraftClient.field_1724.method_36457(pitch3);
               } else {
                  updateState6(floatValue5, (float)doubleArray[0]);
               }

               yaw4 = yaw2;
               pitch4 = pitch3;
            } else {
               updateState4();
            }
         }
      } else if (booleanState) {
         updateState4();
      }
   }

   public static void updateState9(Object objectValue) {
      if (booleanState && !booleanState7 && (object == objectValue || object == null)) {
         supplier = null;
         booleanState7 = true;
      }
   }

   public static void updateState10(Object objectValue) {
      if (booleanState && object == objectValue) {
         humanizedAimController.updateState3(true);
         booleanState4 = false;
         longState = System.currentTimeMillis() + 40L + random.nextInt(81);
      }
   }

   public static void updateState11(Object objectValue, float floatValue, float floatValue2) {
      if (object == objectValue) {
         updateState8(true, floatValue, floatValue2);
      }
   }
}
