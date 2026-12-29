package cc.mochi262;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_1309;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_3486;
import net.minecraft.class_3610;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_2350.class_2353;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class WorldTargetUtils {
   private static final class_310 minecraftClient = class_310.method_1551();

   public static class_243 createVec3d(class_2338 blockPos) {
      return new class_243(blockPos.method_10263() + 0.5, blockPos.method_10264(), blockPos.method_10260() + 0.5);
   }

   public static class_310 getMinecraftClient() {
      return minecraftClient;
   }

   private static List computeListForLivingEntity(class_1309 livingEntity, double doubleValue) {
      ArrayList arrayList = new ArrayList();
      LinkedHashSet linkedHashSet = new LinkedHashSet();

      for (class_2338 blockPos : computeListForLivingEntity2(livingEntity, doubleValue)) {
         updateStateForList(arrayList, linkedHashSet, blockPos);
         updateStateForList(arrayList, linkedHashSet, blockPos.method_10074());

         for (class_2350 direction : class_2353.field_11062) {
            updateStateForList(arrayList, linkedHashSet, blockPos.method_10093(direction));
            updateStateForList(arrayList, linkedHashSet, blockPos.method_10093(direction).method_10074());
         }
      }

      return arrayList;
   }

   public static boolean testBlockPos(class_2338 blockPos, double doubleValue, double doubleValue2) {
      if (getMinecraftClient().field_1687 != null && MinecraftClientAccess34.getPlayer(getMinecraftClient()) != null && blockPos != null) {
         class_2680 blockState = MinecraftClientAccess34.getWorld(minecraftClient).method_8320(blockPos);
         if (!blockState.method_26215()) {
            return false;
         }

         class_2338 blockPos2 = blockPos.method_10074();
         if (!testBlockPos3(blockPos2)) {
            return false;
         }

         if (blockPos.method_10264() >= MinecraftClientAccess34.getPlayer(getMinecraftClient()).method_23320()) {
            return false;
         }

         double doubleValue3 = MinecraftClientAccess34.getPlayer(getMinecraftClient()).method_33571().method_1022(createVec3d(blockPos));
         return doubleValue3 >= doubleValue && doubleValue3 <= doubleValue2;
      } else {
         return false;
      }
   }

   public static ObstacleTarget computeObstacleTargetForLivingEntity(class_1309 livingEntity, double doubleValue, double doubleValue2, double doubleValue3) {
      if (minecraftClient.field_1724 != null && minecraftClient.field_1687 != null && livingEntity != null) {
         class_243 eyePos = getMinecraftClient().field_1724.method_33571();
         double doubleValue4 = max(doubleValue);
         double doubleValue5 = max(Math.max(doubleValue, doubleValue2));
         List list = computeListForLivingEntity2(livingEntity, doubleValue3);

         for (int intValue = 0; intValue < list.size(); intValue++) {
            class_2338 blockPos = (class_2338)list.get(intValue);
            if (testBlockPos(blockPos, doubleValue4, doubleValue5)) {
               class_243 vec3d = createVec3d(blockPos);
               if (testVec3d(eyePos, vec3d)) {
                  return new ObstacleTarget(ObstacleKind.COBWEB, blockPos, vec3d, eyePos.method_1022(vec3d), intValue);
               }
            }
         }

         return null;
      } else {
         return null;
      }
   }

   private static double max(double doubleValue) {
      return Math.max(0.0, Math.min(4.5, doubleValue));
   }

   public static boolean testBlockPos2(class_2338 blockPos) {
      if (getMinecraftClient().field_1687 != null && blockPos != null) {
         class_3610 fluidState = getMinecraftClient().field_1687.method_8316(blockPos);
         return fluidState.method_15769() || !fluidState.method_15771()
            ? false
            : fluidState.method_15767(class_3486.field_15517) || fluidState.method_15767(MinecraftClientAccess34.getLAVA());
      } else {
         return false;
      }
   }

   public static ObstacleTarget computeObstacleTargetForLivingEntity2(class_1309 livingEntity, double doubleValue, double doubleValue2, double doubleValue3) {
      if (getMinecraftClient().field_1724 != null && MinecraftClientAccess34.getWorld(minecraftClient) != null && livingEntity != null) {
         class_243 eyePos = MinecraftClientAccess34.getPlayer(getMinecraftClient()).method_33571();
         double doubleValue4 = max(doubleValue);
         double doubleValue5 = max(Math.max(doubleValue, doubleValue2));
         ObstacleTarget obstacleTarget = null;

         for (class_2338 blockPos : computeListForLivingEntity(livingEntity, doubleValue3)) {
            if (testBlockPos2(blockPos)) {
               class_243 vec3d = class_243.method_24953(blockPos);
               double doubleValue6 = eyePos.method_1022(vec3d);
               if (!(doubleValue6 < doubleValue4)
                  && !(doubleValue6 > doubleValue5)
                  && testVec3d(eyePos, vec3d)
                  && (obstacleTarget == null || doubleValue6 < obstacleTarget.getDistance2())) {
                  ThreadLocalRandom.current().nextInt(14);
                  obstacleTarget = new ObstacleTarget(ObstacleKind.FLUID, blockPos, vec3d, doubleValue6, 0);
               }
            }
         }

         return obstacleTarget;
      } else {
         return null;
      }
   }

   private static void updateStateForList(List list, Set set, class_2338 blockPos) {
      class_2338 blockPos2 = blockPos.method_10062();
      if (set.add(blockPos2)) {
         list.add(blockPos2);
      }
   }

   private static boolean testVec3d(class_243 vec3d, class_243 vec3d2) {
      if (MinecraftClientAccess34.getWorld(minecraftClient) != null && MinecraftClientAccess34.getPlayer(minecraftClient) != null) {
         class_3965 blockHitResult = MinecraftClientAccess34.getWorld(minecraftClient)
            .method_17742(new class_3959(vec3d, vec3d2, class_3960.field_17559, class_242.field_1348, MinecraftClientAccess34.getPlayer(getMinecraftClient())));
         if (blockHitResult != null && blockHitResult.method_17783() == class_240.field_1332) {
            double doubleValue = blockHitResult.method_17784().method_1025(vec3d);
            double doubleValue2 = vec3d2.method_1025(vec3d);
            return doubleValue >= doubleValue2 - 1.0E-4;
         } else {
            return true;
         }
      } else {
         return false;
      }
   }

   private static boolean testBlockPos3(class_2338 blockPos) {
      if (MinecraftClientAccess34.getWorld(getMinecraftClient()) == null) {
         return false;
      }

      class_2680 blockState = getMinecraftClient().field_1687.method_8320(blockPos);
      return !blockState.method_26215() && blockState.method_26227().method_15769()
         ? !blockState.method_26220(MinecraftClientAccess34.getWorld(minecraftClient), blockPos).method_1110()
            || blockState.method_27852(MinecraftClientAccess34.getCOBWEB())
         : false;
   }

   private WorldTargetUtils() {
   }

   public static List computeListForLivingEntity2(class_1309 livingEntity, double doubleValue) {
      ArrayList arrayList = new ArrayList();
      LinkedHashSet linkedHashSet = new LinkedHashSet();
      if (livingEntity == null) {
         return arrayList;
      }

      class_243 entityPos = livingEntity.method_73189();
      updateStateForList2(arrayList, linkedHashSet, entityPos);
      double doubleValue2 = Math.min(Math.max(0.0, doubleValue), 0.6);

      for (double doubleValue3 = 0.05; doubleValue3 <= doubleValue2 + 1.0E-6; doubleValue3 += 0.05) {
         class_243 vec3d = EntityMotionTracker.computeVec3dForLivingEntity2(livingEntity, doubleValue3);
         updateStateForList2(arrayList, linkedHashSet, entityPos.method_1019(vec3d));
      }

      return arrayList;
   }

   private static void updateStateForList2(List list, Set set, class_243 vec3d) {
      updateStateForList(list, set, class_2338.method_49637(vec3d.field_1352, vec3d.field_1351, vec3d.field_1350));
   }
}
