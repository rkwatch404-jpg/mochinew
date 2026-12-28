package cc.mochi;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1890;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_5134;
import net.minecraft.class_640;
import net.minecraft.class_6880;
import net.minecraft.class_9304;

public final class EntityMotionTracker {
   private static final class_310 minecraftClient = class_310.method_1551();
   private static final Map<Integer, EntityMotionHistory> entityMotionHistoryByInteger = new HashMap<>();

   public static int getIntState(EntityMotionHistory entityMotionHistory) {
      return entityMotionHistory.intState;
   }

   public static class_243 computeVec3dForLivingEntity(class_1309 livingEntity) {
      EntityMotionHistory entityMotionHistory = computeEntityMotionHistoryForLivingEntity(livingEntity);
      class_243 vec3d;
      if (getBooleanState(entityMotionHistory)) {
         vec3d = getVec3d2(entityMotionHistory);
      } else {
         vec3d = livingEntity.method_18798();
         ThreadLocalRandom.current().nextInt(7);
      }

      return vec3d;
   }

   public static void updateStateForEntity(class_1297 entity) {
      if (entity != null) {
         entityMotionHistoryByInteger.remove(entity.method_5628());
      }
   }

   public static void setVec3d(EntityMotionHistory entityMotionHistory, class_243 vec3d) {
      entityMotionHistory.vec3d = vec3d;
   }

   public static void setVec3d2(EntityMotionHistory entityMotionHistory, class_243 vec3d2) {
      entityMotionHistory.vec3d2 = vec3d2;
   }

   private static class_243 computeVec3d() {
      float yaw;
      if (RotationManager.getBooleanState()) {
         yaw = RotationManager.computeFloat2();
      } else if (Vec3dAccess2.getPlayer(minecraftClient) != null) {
         yaw = Vec3dAccess2.getPlayer(getMinecraftClient()).method_36454();
      } else {
         yaw = 0.0F;
      }

      float yaw2 = yaw;
      class_243 vec3d = RotationMath.computeVec3d(yaw2, 0.0F);
      double doubleValue = Math.hypot(vec3d.field_1352, vec3d.field_1350);
      return doubleValue < 1.0E-4
         ? new class_243(1.0, 0.0, 0.0)
         : new class_243(Vec3dAccess2.getX(vec3d) / doubleValue, 0.0, Vec3dAccess2.getZ(vec3d) / doubleValue);
   }

   public static void setDoubleState3(EntityMotionHistory entityMotionHistory, double doubleState3) {
      entityMotionHistory.doubleState3 = doubleState3;
   }

   public static void setVec3d6(EntityMotionHistory entityMotionHistory, class_243 vec3d6) {
      entityMotionHistory.vec3d6 = vec3d6;
   }

   public static void clear() {
      entityMotionHistoryByInteger.clear();
   }

   public static void setTimestampMillis(EntityMotionHistory entityMotionHistory, long timestampMillis) {
      entityMotionHistory.timestampMillis = timestampMillis;
   }

   public static class_243 getVec3d6(EntityMotionHistory entityMotionHistory) {
      return entityMotionHistory.vec3d6;
   }

   public static class_310 getMinecraftClient() {
      return minecraftClient;
   }

   public static void setDoubleState(EntityMotionHistory entityMotionHistory, double doubleState) {
      entityMotionHistory.doubleState = doubleState;
   }

   private static void updateStateForEntityMotionHistory(EntityMotionHistory entityMotionHistory) {
      setIntState(entityMotionHistory, -1);
      class_243 vec3d5 = entityMotionHistory.vec3d5;
      class_243 vec3d = getVec3d2(entityMotionHistory).method_1020(entityMotionHistory.vec3d3);
      double doubleValue = Vec3dAccess2.getX(vec3d) * Vec3dAccess2.getX(vec3d5) + Vec3dAccess2.getZ(vec3d) * vec3d5.field_1350;
      double doubleValue2 = doubleValue - entityMotionHistory.doubleState;
      if (!(Math.abs(doubleValue2) > 1.2)) {
         setDoubleState2(
            entityMotionHistory, class_3532.method_15350(getDoubleState2(entityMotionHistory) + doubleValue2 / getDoubleState3(entityMotionHistory), 0.0, 1.5)
         );
      }
   }

   public static class_243 getVec3d4(EntityMotionHistory entityMotionHistory) {
      return entityMotionHistory.vec3d4;
   }

   public static int getIntState2(EntityMotionHistory entityMotionHistory) {
      return entityMotionHistory.intState2;
   }

   public static int getAge(EntityMotionHistory entityMotionHistory) {
      return entityMotionHistory.age;
   }

   public static class_243 getVec3d2(EntityMotionHistory entityMotionHistory) {
      return entityMotionHistory.vec3d2;
   }

   private static double computeDoubleForLivingEntity(class_1309 livingEntity, double doubleValue) {
      int intValue = computeIntForItemStack(livingEntity.method_6047());
      double attributeValue = livingEntity.method_45325(class_5134.field_23722);
      double doubleValue2 = attributeValue + intValue;
      double doubleValue3 = doubleValue + doubleValue2 * 0.5;
      if (livingEntity.method_5624() && livingEntity instanceof class_1657) {
         ThreadLocalRandom.current().nextInt(16);
         class_1657 livingEntity2 = (class_1657)livingEntity;
         if (livingEntity2.method_7261(0.5F) > 0.9) {
            doubleValue3 += 0.5;
         }
      }

      return doubleValue3;
   }

   public static void setAge(EntityMotionHistory entityMotionHistory, int age) {
      entityMotionHistory.age = age;
   }

   public static Map<Integer, EntityMotionHistory> getEntityMotionHistoryByInteger() {
      return entityMotionHistoryByInteger;
   }

   public static class_243 computeVec3dForLivingEntity2(class_1309 livingEntity, double doubleValue) {
      EntityMotionHistory entityMotionHistory = computeEntityMotionHistoryForLivingEntity(livingEntity);
      if (entityMotionHistory == null) {
         return Vec3dAccess2.getZERO();
      }

      int intValue = (int)Math.ceil(class_3532.method_15350(doubleValue, 0.0, 0.5) * 20.0);
      int intValue2 = entityMotionHistory.intState2 - entityMotionHistory.age;
      int intValue3 = getVec3d6(entityMotionHistory).method_1027() > 1.0E-6 && intValue2 >= 0 ? 1 : 0;
      if (intValue3 != 0) {
         intValue = Math.max(intValue, intValue2 + 3);
      }

      intValue = Math.min(intValue, 12);
      if (intValue <= 0) {
         return Vec3dAccess2.getZERO();
      }

      byte byteValue;
      if (!livingEntity.method_24828() && Math.abs(getVec3d4(entityMotionHistory).field_1351) >= 0.03) {
         byteValue = 16;
         ThreadLocalRandom.current().nextInt(11);
         byteValue = 1;
      } else {
         byteValue = 0;
      }

      byte byteValue2 = byteValue;
      double doubleValue2 = byteValue2 != 0 ? 0.91 : 0.546;
      double x = entityMotionHistory.vec3d4.field_1352;
      double doubleValue3 = byteValue2 != 0 ? Vec3dAccess2.getY(getVec3d4(entityMotionHistory)) : Math.max(0.0, Vec3dAccess2.getY(entityMotionHistory.vec3d4));
      double z = getVec3d4(entityMotionHistory).field_1350;
      double doubleValue4 = 0.0;
      double doubleValue5 = 0.0;
      double doubleValue6 = 0.0;
      double doubleValue7 = 0.0;
      double doubleValue8 = 0.0;
      double doubleValue9 = 0.0;

      for (int intValue4 = 0; intValue4 < intValue; intValue4++) {
         if (intValue3 != 0 && intValue4 == intValue2) {
            doubleValue4 += getVec3d6(entityMotionHistory).field_1352;
            doubleValue5 += getVec3d6(entityMotionHistory).field_1351;
            doubleValue6 += entityMotionHistory.vec3d6.field_1350;
         }

         doubleValue7 += x + doubleValue4;
         doubleValue8 += doubleValue3 + doubleValue5;
         doubleValue9 += z + doubleValue6;
         doubleValue4 *= doubleValue2;
         doubleValue6 *= doubleValue2;
         double doubleValue10 = doubleValue5 - 0.08;
         doubleValue5 = doubleValue10 * 0.98;
         if (byteValue2 != 0) {
            double doubleValue11 = doubleValue3 - 0.08;
            doubleValue3 = doubleValue11 * 0.98;
         }
      }

      return new class_243(doubleValue7, doubleValue8, doubleValue9);
   }

   public static void setVec3d4(EntityMotionHistory entityMotionHistory, class_243 vec3d4) {
      entityMotionHistory.vec3d4 = vec3d4;
   }

   public static double getDoubleState3(EntityMotionHistory entityMotionHistory) {
      return entityMotionHistory.doubleState3;
   }

   public static void setDoubleState2(EntityMotionHistory entityMotionHistory, double doubleState2) {
      entityMotionHistory.doubleState2 = doubleState2;
   }

   public static void setIntState2(EntityMotionHistory entityMotionHistory, int intState2) {
      entityMotionHistory.intState2 = intState2;
   }

   private static int computeIntForItemStack(class_1799 itemStack) {
      if (itemStack.method_7960()) {
         ThreadLocalRandom.current().nextInt(13);
         return 0;
      }

      class_9304 enchantments = class_1890.method_57532(itemStack);
      if (enchantments.method_57543()) {
         return 0;
      }

      for (class_6880 registryEntry : enchantments.method_57534()) {
         if (registryEntry.method_40225(Vec3dAccess2.getKNOCKBACK())) {
            return enchantments.method_57536(registryEntry);
         }
      }

      return 0;
   }

   public static long getTimestampMillis(EntityMotionHistory entityMotionHistory) {
      return entityMotionHistory.timestampMillis;
   }

   public static double getDoubleState2(EntityMotionHistory entityMotionHistory) {
      return entityMotionHistory.doubleState2;
   }

   public static void setIntState(EntityMotionHistory entityMotionHistory, int intState) {
      entityMotionHistory.intState = intState;
   }

   public static void updateStateForEntity2(class_1297 entity) {
      if (entity instanceof class_1309 var1 && var1 != Vec3dAccess2.getPlayer(minecraftClient) && Vec3dAccess2.getPlayer(getMinecraftClient()) != null) {
         EntityMotionHistory entityMotionHistory = computeEntityMotionHistoryForLivingEntity(var1);
         if (entityMotionHistory != null) {
            long timestampMillis = System.currentTimeMillis();
            if (getTimestampMillis(entityMotionHistory) > 0L) {
               long longValue = timestampMillis - entityMotionHistory.timestampMillis;
               if (longValue < 1000L) {
                  setTimestampMillis(entityMotionHistory, timestampMillis);
                  return;
               }
            }

            entityMotionHistory.timestampMillis = timestampMillis;
            double attributeValue = var1.method_45325(Vec3dAccess2.getKNOCKBACK_RESISTANCE());
            double doubleValue = class_3532.method_15350(attributeValue, 0.0, 0.95);
            double doubleState3 = 1.0 - doubleValue;
            double doubleValue3 = computeDoubleForLivingEntity(Vec3dAccess2.getPlayer(minecraftClient), entityMotionHistory.doubleState2) * doubleState3;
            if (!(doubleValue3 <= 0.02)) {
               class_243 vec3d5 = computeVec3d();
               class_243 vec3d3 = getVec3d4(entityMotionHistory);
               double doubleValue4 = vec3d5.field_1352 * doubleValue3 - Vec3dAccess2.getX(vec3d3) * 0.5;
               double doubleValue5 = vec3d5.field_1350 * doubleValue3 - vec3d3.field_1350 * 0.5;
               double doubleValue6 = 0.0;
               if (var1.method_24828()) {
                  attributeValue = 0.4;
                  double y = vec3d3.field_1351;
                  doubleValue6 = Math.min(0.4, y * 0.5 + doubleValue3) - Vec3dAccess2.getY(vec3d3);
               }

               setVec3d6(entityMotionHistory, new class_243(doubleValue4, doubleValue6, doubleValue5));
               setIntState2(entityMotionHistory, getAge(entityMotionHistory) + computeInt());
               entityMotionHistory.vec3d3 = vec3d3;
               entityMotionHistory.vec3d5 = vec3d5;
               setDoubleState(entityMotionHistory, doubleValue4 * Vec3dAccess2.getX(vec3d5) + doubleValue5 * Vec3dAccess2.getZ(vec3d5));
               setDoubleState3(entityMotionHistory, doubleState3);
               entityMotionHistory.intState = getIntState2(entityMotionHistory) + 1;
            }
         }
      }
   }

   private EntityMotionTracker() {
   }

   public static void setBooleanState(EntityMotionHistory entityMotionHistory, boolean booleanState) {
      entityMotionHistory.booleanState = booleanState;
   }

   private static int computeInt() {
      int intValue = 90;
      if (minecraftClient.field_1724 != null) {
         ThreadLocalRandom.current().nextInt(4);
         if (getMinecraftClient().method_1562() != null) {
            class_640 playerListEntry = minecraftClient.method_1562().method_2871(getMinecraftClient().field_1724.method_5667());
            if (playerListEntry != null) {
               intValue = Math.max(0, playerListEntry.method_2959());
            }
         } else {
            ThreadLocalRandom.current().nextInt(5);
         }
      }

      int intValue2 = Math.round(intValue / 100.0F);
      return class_3532.method_15340(intValue2 + 1, 1, 8);
   }

   public static boolean getBooleanState(EntityMotionHistory entityMotionHistory) {
      return entityMotionHistory.booleanState;
   }

   private static EntityMotionHistory computeEntityMotionHistoryForLivingEntity(class_1309 livingEntity) {
      int id = livingEntity.method_5628();
      EntityMotionHistory entityMotionHistory = getEntityMotionHistoryByInteger().get(id);
      int age = livingEntity.field_6012;
      if (entityMotionHistory != null && getAge(entityMotionHistory) <= age) {
         if (getAge(entityMotionHistory) == age) {
            ThreadLocalRandom.current().nextInt(4);
            return entityMotionHistory;
         }

         class_243 vec3d = livingEntity.method_73189();
         double doubleValue = Math.max(1, age - getAge(entityMotionHistory));
         class_243 vec3d2 = vec3d.method_1020(entityMotionHistory.vec3d);
         if (vec3d2.method_1027() > 16.0) {
            ThreadLocalRandom.current().nextInt(3);
            setAge(entityMotionHistory, age);
            entityMotionHistory.vec3d = vec3d;
            entityMotionHistory.vec3d4 = Vec3dAccess2.getZERO();
            entityMotionHistory.vec3d2 = Vec3dAccess2.getZERO();
            entityMotionHistory.vec3d6 = class_243.field_1353;
            entityMotionHistory.intState2 = -1;
            setIntState(entityMotionHistory, -1);
            setTimestampMillis(entityMotionHistory, 0L);
            setBooleanState(entityMotionHistory, false);
            return entityMotionHistory;
         }

         class_243 vec3d22 = vec3d2.method_1021(1.0 / doubleValue);
         setVec3d2(entityMotionHistory, vec3d22);
         setBooleanState(entityMotionHistory, true);
         class_243 vec3d4 = entityMotionHistory.vec3d4;
         class_243 vec3d5 = vec3d22.method_1020(entityMotionHistory.vec3d4);
         setVec3d4(entityMotionHistory, vec3d4.method_1019(vec3d5.method_1021(0.45)));
         if (getIntState(entityMotionHistory) >= 0 && age >= entityMotionHistory.intState) {
            updateStateForEntityMotionHistory(entityMotionHistory);
         }

         entityMotionHistory.age = age;
         entityMotionHistory.vec3d = vec3d;
         return entityMotionHistory;
      } else {
         if (getEntityMotionHistoryByInteger().size() >= 96) {
            entityMotionHistoryByInteger.clear();
         }

         entityMotionHistory = new EntityMotionHistory();
         entityMotionHistory.age = age;
         setVec3d(entityMotionHistory, livingEntity.method_73189());
         entityMotionHistoryByInteger.put(id, entityMotionHistory);
         return entityMotionHistory;
      }
   }
}
