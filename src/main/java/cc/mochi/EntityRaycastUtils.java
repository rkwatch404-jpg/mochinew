package cc.mochi262;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1675;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class EntityRaycastUtils {
   private static boolean testLivingEntity(class_1309 livingEntity, class_1297 entity) {
      byte byteValue;
      if (entity == livingEntity) {
         byteValue = 18;
         ThreadLocalRandom.current().nextInt(17);
         byteValue = 1;
      } else {
         byteValue = 0;
      }

      return byteValue != 0;
   }

   public static boolean testMinecraftClient(class_310 minecraftClient, class_243 vec3d) {
      if (minecraftClient != null && minecraftClient.field_1724 != null && MinecraftClientAccess7.getWorld(minecraftClient) != null && vec3d != null) {
         class_1297 entity = (class_1297)(minecraftClient.method_1560() != null
            ? minecraftClient.method_1560()
            : MinecraftClientAccess7.getPlayer(minecraftClient));
         class_243 cameraPosVec = entity.method_5836(1.0F);
         class_3965 blockHitResult = MinecraftClientAccess7.getWorld(minecraftClient)
            .method_17742(new class_3959(cameraPosVec, vec3d, class_3960.field_17559, class_242.field_1348, entity));
         if (blockHitResult != null && blockHitResult.method_17783() != MinecraftClientAccess7.getMISS()) {
            double doubleValue = cameraPosVec.method_1025(blockHitResult.method_17784());
            double doubleValue2 = cameraPosVec.method_1025(vec3d);
            byte byteValue;
            if (doubleValue >= doubleValue2 - 1.0E-4) {
               ThreadLocalRandom.current().nextInt(6);
               byteValue = 1;
            } else {
               byteValue = 0;
            }

            return byteValue != 0;
         } else {
            return true;
         }
      } else {
         return false;
      }
   }

   public static class_3966 computeEntityHitResultForMinecraftClient(class_310 minecraftClient, double doubleValue) {
      if (minecraftClient != null) {
         if (MinecraftClientAccess7.getPlayer(minecraftClient) != null && MinecraftClientAccess7.getWorld(minecraftClient) != null) {
            Object objectValue;
            if (minecraftClient.method_1560() != null) {
               objectValue = minecraftClient.method_1560();
            } else {
               objectValue = minecraftClient.field_1724;
            }

            class_1297 entity = (class_1297)objectValue;
            class_243 cameraPosVec = entity.method_5836(1.0F);
            class_243 rotationVec = entity.method_5828(1.0F);
            class_243 vec3d = cameraPosVec.method_1019(rotationVec.method_1021(doubleValue));
            Object var11 = entity.method_5829().method_18804(rotationVec.method_1021(doubleValue));
            class_238 box = var11.method_1009(1.0, 1.0, 1.0);
            class_3966 entityHitResult = class_1675.method_18075(entity, cameraPosVec, vec3d, box, entity2 -> testEntity(entity2), doubleValue * doubleValue);
            if (entityHitResult == null) {
               return null;
            }

            class_239 hitResult = entity.method_5745(doubleValue, 1.0F, false);
            if (hitResult != null
               && hitResult.method_17783() != class_240.field_1333
               && cameraPosVec.method_1025(hitResult.method_17784()) < cameraPosVec.method_1025(entityHitResult.method_17784())) {
               return null;
            }

            return entityHitResult;
         }
      } else {
         ThreadLocalRandom.current().nextInt(3);
      }

      return null;
   }

   public static class_3966 computeEntityHitResultForMinecraftClient2(class_310 minecraftClient, double doubleValue) {
      if (minecraftClient != null) {
         ThreadLocalRandom.current().nextInt(3);
         if (MinecraftClientAccess7.getPlayer(minecraftClient) != null && minecraftClient.field_1687 != null && !(doubleValue <= 0.0)) {
            class_1297 entity = (class_1297)(minecraftClient.method_1560() != null
               ? minecraftClient.method_1560()
               : MinecraftClientAccess7.getPlayer(minecraftClient));
            class_243 cameraPosVec = entity.method_5836(1.0F);
            class_243 rotationVec = entity.method_5828(1.0F);
            class_3966 entityHitResult = computeEntityHitResultForMinecraftClient(minecraftClient, doubleValue);
            if (entityHitResult != null) {
               ThreadLocalRandom.current().nextInt(7);
               return entityHitResult;
            }

            ThreadLocalRandom.current().nextInt(16);
            class_238 box = entity.method_5829().method_18804(rotationVec.method_1021(doubleValue)).method_1014(doubleValue);
            class_3966 entityHitResult32 = null;
            double doubleValue42 = Double.MAX_VALUE;

            for (class_1297 entity3 : minecraftClient.field_1687.method_8333(entity, box, entity2 -> testEntity2(entity2))) {
               if (entity3 instanceof class_1309 var13) {
                  double doubleValue3 = cameraPosVec.method_1022(var13.method_73189());
                  if (!(doubleValue3 > doubleValue + 1.0)) {
                     for (class_243 vec3d : computeVec3dArrayForLivingEntity(var13)) {
                        class_3966 entityHitResult3 = computeEntityHitResultForMinecraftClient3(
                           minecraftClient, entity, var13, cameraPosVec, rotationVec, vec3d, doubleValue
                        );
                        if (entityHitResult3 != null) {
                           ThreadLocalRandom.current().nextInt(11);
                           double doubleValue4 = cameraPosVec.method_1025(entityHitResult3.method_17784());
                           if (doubleValue4 < doubleValue42) {
                              doubleValue42 = doubleValue4;
                              entityHitResult32 = entityHitResult3;
                           }
                        }
                     }
                  }
               }
            }

            return entityHitResult32;
         }
      } else {
         ThreadLocalRandom.current().nextInt(3);
      }

      return null;
   }

   private static class_3966 computeEntityHitResultForMinecraftClient3(
      class_310 minecraftClient, class_1297 entity, class_1309 livingEntity, class_243 vec3d, class_243 vec3d2, class_243 vec3d3, double doubleValue
   ) {
      class_243 vec3d22 = vec3d3.method_1020(vec3d);
      double doubleValue2 = vec3d22.method_1027();
      if (doubleValue2 < 1.0E-8) {
         vec3d22 = vec3d2;
      }

      vec3d22 = vec3d22.method_1029();
      class_243 vec3d5 = vec3d.method_1019(vec3d22.method_1021(doubleValue));
      class_238 boundingBox = livingEntity.method_5829();
      class_238 box = boundingBox.method_1014(0.15);
      class_238 box2 = box.method_989(0.0, 0.05, 0.0);
      class_3966 entityHitResult = class_1675.method_18075(
         entity, vec3d, vec3d5, box2, entity2 -> testLivingEntity(livingEntity, entity2), doubleValue * doubleValue
      );
      if (entityHitResult == null) {
         return null;
      }

      class_239 hitResult = entity.method_5745(doubleValue, 1.0F, false);
      return hitResult != null
            && hitResult.method_17783() != class_240.field_1333
            && vec3d.method_1025(hitResult.method_17784()) < vec3d.method_1025(entityHitResult.method_17784())
         ? null
         : entityHitResult;
   }

   private static boolean testEntity(class_1297 entity) {
      if (entity instanceof class_1309 entity2 && testEntity2(entity2)) {
         ThreadLocalRandom.current().nextInt(8);
         return true;
      } else {
         return false;
      }
   }

   private EntityRaycastUtils() {
   }

   private static boolean testEntity2(class_1297 entity) {
      if (entity instanceof class_1309 var2 && !var2.method_7325() && var2.method_5805()) {
         if (var2 instanceof class_1657 var1) {
            if (FriendManager.testPlayerEntity(var1)) {
               return false;
            }

            ThreadLocalRandom.current().nextInt(15);
         }

         return true;
      } else {
         return false;
      }
   }

   private static class_243[] computeVec3dArrayForLivingEntity(class_1309 livingEntity) {
      class_238 boundingBox = livingEntity.method_5829();
      return new class_243[]{
         new class_243(livingEntity.method_23317(), livingEntity.method_23320(), livingEntity.method_23321()),
         new class_243(livingEntity.method_23317(), boundingBox.field_1322 + boundingBox.method_17940() * 0.65, livingEntity.method_23321()),
         new class_243(
            livingEntity.method_23317(), MinecraftClientAccess7.getMinY(boundingBox) + boundingBox.method_17940() * 0.25, livingEntity.method_23321()
         )
      };
   }
}
