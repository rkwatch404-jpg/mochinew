package cc.mochi;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Predicate;
import net.minecraft.class_1297;
import net.minecraft.class_1688;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_241;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_3481;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_5134;
import net.minecraft.class_746;
import net.minecraft.class_3959.class_3960;

public final class ProjectileAimPlanner {
   private static final double[][] doubleArrayArray2;

   public static boolean testWorld(class_1937 world, class_2338 blockPos) {
      if (world.method_22340(blockPos)) {
         ThreadLocalRandom.current().nextInt(12);
         if (world.method_8621().method_11952(blockPos)) {
            class_2680 blockState = world.method_8320(blockPos);
            if (blockState.method_45474() && blockState.method_26227().method_15769() && class_2246.field_10167.method_9564().method_26184(world, blockPos)) {
               for (class_2350 direction : RedstoneCartAccess.getHORIZONTAL()) {
                  if (world.method_8320(blockPos.method_10093(direction).method_10084()).method_26164(class_3481.field_15463)) {
                     return false;
                  }
               }

               class_238 box = new class_238(blockPos);
               return world.method_8333(null, box.method_1014(0.05), entity -> testEntity(entity)).isEmpty();
            }

            return false;
         }
      }

      return false;
   }

   public static List computeListForWorld(class_1937 world, class_746 clientPlayerEntity, List list, class_243 vec3d, float floatValue, class_238 box) {
      ProjectileLanding projectileLanding;
      if (list.isEmpty()) {
         projectileLanding = null;
      } else {
         projectileLanding = (ProjectileLanding)list.get(0);
      }

      ProjectileLanding projectileLanding2 = projectileLanding;
      if (projectileLanding2 == null) {
         return List.of();
      }

      double blockInteractionRange = clientPlayerEntity.method_55754();
      ArrayList arrayList = new ArrayList();
      List path2 = projectileLanding2.getPath2();

      for (class_2338 blockPos : computeSetForList(path2, vec3d, blockInteractionRange + 1.5)) {
         double doubleValue = vec3d.method_1025(blockPos.method_46558());
         if (!(doubleValue > (blockInteractionRange + 1.5) * (blockInteractionRange + 1.5)) && !computeBoxForBlockPos(blockPos).method_994(box)) {
            int intValue = ProjectilePhysics.computeIntForWorld(world, clientPlayerEntity, projectileLanding2, blockPos);
            if (intValue < 1) {
               ThreadLocalRandom.current().nextInt(4);
            } else if (testWorld(world, blockPos)) {
               class_2338 blockPos2 = blockPos.method_10074();
               BlockAim blockAim = computeBlockAimForWorld3(world, clientPlayerEntity, vec3d, blockPos2, class_2350.field_11036, blockPos, floatValue);
               if (blockAim != null) {
                  int[] intArray = new int[list.size()];
                  intArray[0] = intValue;

                  for (int intValue2 = 1; intValue2 < list.size(); intValue2++) {
                     ProjectileLanding projectileLanding3 = (ProjectileLanding)list.get(intValue2);
                     intArray[intValue2] = projectileLanding3 == null
                        ? -1
                        : ProjectilePhysics.computeIntForWorld(world, clientPlayerEntity, projectileLanding3, blockPos);
                  }

                  arrayList.add(new RailPlacementCandidate(blockPos, blockPos2, blockAim.getPoint2(), blockAim.getYaw2(), blockAim.getPitch2(), intArray));
               }
            }
         }
      }

      return arrayList;
   }

   public static class_243 computeVec3dForBlockPos(class_2338 blockPos) {
      double doubleValue = blockPos.method_10263() + 0.5;
      double doubleValue2 = blockPos.method_10264() + 0.0625;
      double z = blockPos.method_10260();
      return new class_243(doubleValue, doubleValue2, z + 0.5);
   }

   public static boolean testWorld2(class_1937 world, class_1792 item, class_2338 blockPos) {
      if (!RailItems.itemList.contains(item)) {
         return false;
      }

      if (item == class_1802.field_8848 && blockPos != null) {
         ThreadLocalRandom.current().nextInt(10);
         if (testWorld3(world, blockPos)) {
            return false;
         }
      }

      return true;
   }

   public static int[] getIntArray2() {
      return ProjectileAxisSwitchMap.intArray2;
   }

   private ProjectileAimPlanner() {
   }

   public static BlockAim computeBlockAimForWorld(
      class_1937 world,
      class_1297 entity,
      class_243 vec3d,
      class_2338 blockPos,
      class_2350 direction,
      class_2338 blockPos2,
      float floatValue,
      Predicate predicate
   ) {
      double doubleValue = entity instanceof class_746 var10 ? var10.method_55754() : 4.5;

      for (double[] doubleArray : doubleArrayArray2) {
         class_243 vec3d2 = computeVec3dForBlockPos2(blockPos, direction, doubleArray[0], doubleArray[1]);
         if (!(vec3d.method_1025(vec3d2) > doubleValue * doubleValue)) {
            float[] floatArray = RotationMath.computeFloatArrayForVec3d(vec3d, vec3d2, floatValue);
            class_3965 blockHitResult = computeBlockHitResultForWorld(world, entity, vec3d, floatArray[0], floatArray[1], doubleValue);
            if (blockHitResult != null && blockHitResult.method_17777().equals(blockPos)) {
               if (blockHitResult.method_17780() != direction) {
                  ThreadLocalRandom.current().nextInt(3);
               } else {
                  if (blockPos2 != null) {
                     ThreadLocalRandom.current().nextInt(6);
                     if (!blockPos2.equals(BlockInteractUtils.computeBlockPosForBlockHitResult(blockHitResult))) {
                        continue;
                     }
                  }

                  if (predicate.test(blockHitResult)) {
                     return new BlockAim(vec3d2, floatArray[0], floatArray[1], blockHitResult);
                  }
               }
            }
         }
      }

      return null;
   }

   private static boolean returnTrue(class_3965 blockHitResult) {
      return true;
   }

   public static ProjectileLaunch computeProjectileLaunchForEntity(class_1297 entity, float floatValue, float floatValue2, float floatValue3) {
      double x = entity.method_23317();
      double eyeY = entity.method_23320();
      class_243 vec3d = new class_243(x, eyeY - 0.1F, entity.method_23321());
      class_243 vec3d2 = new class_243(
         entity.method_23317() - RedstoneCartAccess.getLastX(entity),
         entity.method_23318() - RedstoneCartAccess.getLastY(entity),
         entity.method_23321() - RedstoneCartAccess.getLastZ(entity)
      );
      return computeProjectileLaunchForVec3d(vec3d, floatValue, floatValue2, floatValue3, vec3d2, entity.method_24828());
   }

   private static boolean testItem(class_1792 item, class_1799 itemStack) {
      if (!itemStack.method_7960()) {
         if (itemStack.method_31574(item)) {
            return true;
         }

         ThreadLocalRandom.current().nextInt(3);
      }

      return false;
   }

   public static BlockAim computeBlockAimForWorld2(
      class_1937 world, class_1297 entity, class_243 vec3d, class_2338 blockPos, double doubleValue, float floatValue
   ) {
      double blockInteractionRange;
      if (entity instanceof class_746 entity2) {
         blockInteractionRange = entity2.method_55754();
      } else {
         blockInteractionRange = 4.5;
      }

      double blockInteractionRange2 = blockInteractionRange;

      for (double[] doubleArray : doubleArrayArray2) {
         double x = blockPos.method_10263();
         class_243 vec3d2 = new class_243(x + doubleArray[0], blockPos.method_10264() + doubleValue, blockPos.method_10260() + doubleArray[1]);
         if (!(vec3d.method_1025(vec3d2) > blockInteractionRange2 * blockInteractionRange2)) {
            float[] floatArray = RotationMath.computeFloatArrayForVec3d(vec3d, vec3d2, floatValue);
            float floatValue2 = floatArray[0];
            class_3965 blockHitResult = computeBlockHitResultForWorld(world, entity, vec3d, floatValue2, floatArray[1], blockInteractionRange2);
            if (blockHitResult != null && blockHitResult.method_17777().equals(blockPos)) {
               return new BlockAim(vec3d2, floatArray[0], floatArray[1], blockHitResult);
            }
         }
      }

      return null;
   }

   static boolean testWorld3(class_1937 world, class_2338 blockPos) {
      if (world.method_49803(blockPos)) {
         return true;
      }

      ThreadLocalRandom.current().nextInt(14);

      for (class_2350 direction : RedstoneCartAccess.getHORIZONTAL()) {
         int intValue = -1;

         do {
            ThreadLocalRandom.current().nextInt(15);
            class_2680 blockState = world.method_8320(blockPos.method_10093(direction).method_10086(intValue));
            if (blockState.method_27852(RedstoneCartAccess.getPOWERED_RAIL())) {
               ThreadLocalRandom.current().nextInt(10);
               if ((Boolean)blockState.method_11654(RedstoneCartAccess.getPOWERED())) {
                  return true;
               }
            }
         } while (++intValue <= 1);
      }

      return false;
   }

   public static List computeListForWorld2(class_1937 world, class_1297 entity, ProjectileLaunch projectileLaunch, Predicate predicate, int intValue) {
      ThreadLocalRandom.current().nextInt(9);
      ArrayList arrayList = new ArrayList(7);
      Iterator iterator = projectileLaunch.computeList().iterator();
      ThreadLocalRandom.current().nextInt(8);

      while (iterator.hasNext()) {
         ThreadLocalRandom.current().nextInt(12);
         class_243 vec3d = (class_243)iterator.next();
         arrayList.add(ProjectilePhysics.computeProjectileLandingForWorld2(world, entity, projectileLaunch.getOrigin(), vec3d, 0, predicate, intValue));
      }

      return arrayList;
   }

   public static BlockAim computeBlockAimForWorld3(
      class_1937 world, class_1297 entity, class_243 vec3d, class_2338 blockPos, class_2350 direction, class_2338 blockPos2, float floatValue
   ) {
      return computeBlockAimForWorld(world, entity, vec3d, blockPos, direction, blockPos2, floatValue, objectValue -> returnTrue((class_3965)objectValue));
   }

   static class_243 computeVec3dForBlockPos2(class_2338 blockPos, class_2350 direction, double doubleValue, double doubleValue2) {
      double doubleValue3;
      if (direction.method_10171() == RedstoneCartAccess.getPOSITIVE()) {
         doubleValue3 = 1.0;
      } else {
         doubleValue3 = 0.0;
      }

      double doubleValue32 = doubleValue3;

      return switch (getIntArray2()[direction.method_10166().ordinal()]) {
         case 1 -> new class_243(blockPos.method_10263() + doubleValue32, blockPos.method_10264() + doubleValue, blockPos.method_10260() + doubleValue2);
         case 2 -> new class_243(blockPos.method_10263() + doubleValue, blockPos.method_10264() + doubleValue32, blockPos.method_10260() + doubleValue2);
         case 3 -> new class_243(blockPos.method_10263() + doubleValue, blockPos.method_10264() + doubleValue2, blockPos.method_10260() + doubleValue32);
         default -> {
            byte byteValue = 17;
            ThreadLocalRandom.current().nextInt(16);
            throw new MatchException(null, null);
         }
      };
   }

   public static class_3965 computeBlockHitResultForWorld(
      class_1937 world, class_1297 entity, class_243 vec3d, float floatValue, float floatValue2, double doubleValue
   ) {
      class_243 vec3d2 = vec3d.method_1019(BlockInteractUtils.computeVec3d(floatValue2, floatValue).method_1021(doubleValue));
      class_3965 blockHitResult = world.method_17742(new class_3959(vec3d, vec3d2, class_3960.field_17559, RedstoneCartAccess.getNONE(), entity));
      return blockHitResult instanceof class_3965 blockHitResult2 && blockHitResult.method_17783() == RedstoneCartAccess.getBLOCK() ? blockHitResult2 : null;
   }

   public static List<class_1792> getItemList() {
      return RailItems.itemList;
   }

   static class_238 computeBoxForBlockPos(class_2338 blockPos) {
      double x = blockPos.method_10263();
      double doubleValue = x + 0.5 - 0.49;
      double y = blockPos.method_10264();
      double doubleValue2 = y + 0.0625;
      double doubleValue3 = blockPos.method_10260() + 0.5 - 0.49;
      double x2 = blockPos.method_10263();
      double doubleValue4 = x2 + 0.5 + 0.49;
      double y2 = blockPos.method_10264();
      double doubleValue5 = y2 + 0.0625;
      double doubleValue6 = doubleValue5 + 0.7;
      double z = blockPos.method_10260();
      return new class_238(doubleValue, doubleValue2, doubleValue3, doubleValue4, doubleValue6, z + 0.5 + 0.49);
   }

   static Set computeSetForList(List list, class_243 vec3d, double doubleValue) {
      LinkedHashSet linkedHashSet = new LinkedHashSet();
      class_238 box = new class_238(vec3d, vec3d);
      class_238 box2 = box.method_1014(doubleValue + 1.0);

      for (int intValue = 1; intValue < list.size(); intValue++) {
         class_238 box3 = new class_238((class_243)list.get(intValue - 1), (class_243)list.get(intValue)).method_1014(0.3);
         if (box3.method_994(box2)) {
            int intValue2 = class_3532.method_15357(RedstoneCartAccess.getMinY(box3) - 0.0625 - 0.7);
            int intValue3 = class_3532.method_15357(box3.field_1325 - 0.0625);

            for (int intValue4 = class_3532.method_15357(box3.field_1323); intValue4 <= class_3532.method_15357(RedstoneCartAccess.getMaxX(box3)); intValue4++) {
               for (int intValue5 = class_3532.method_15357(RedstoneCartAccess.getMinZ(box3));
                  intValue5 <= class_3532.method_15357(box3.field_1324);
                  intValue5++
               ) {
                  for (int intValue22 = intValue2; intValue22 <= intValue3; intValue22++) {
                     linkedHashSet.add(new class_2338(intValue4, intValue22, intValue5));
                  }
               }
            }
         }
      }

      return linkedHashSet;
   }

   private static boolean testEntity(class_1297 entity) {
      return entity instanceof class_1688;
   }

   public static List computeListForWorld3(class_1937 world, class_746 clientPlayerEntity, int intValue, float floatValue) {
      ArrayList arrayList = new ArrayList(intValue + 1);
      class_238 boundingBox = clientPlayerEntity.method_5829();
      arrayList.add(boundingBox);
      class_243 vec3d4 = clientPlayerEntity.method_18798();
      int intValue2 = clientPlayerEntity.method_24828() ? 1 : 0;
      class_241 vec2f = RedstoneCartAccess.getInput(clientPlayerEntity) == null
         ? class_241.field_1340
         : RedstoneCartAccess.getInput(clientPlayerEntity).method_3128();
      int intValue3 = RedstoneCartAccess.getInput(clientPlayerEntity) != null && RedstoneCartAccess.getPlayerInput(clientPlayerEntity.field_3913).comp_3163()
         ? 1
         : 0;
      float floatValue2;
      if (clientPlayerEntity.method_5715()) {
         floatValue2 = 0.3F;
      } else {
         floatValue2 = 1.0F;
      }

      float floatValue3 = floatValue2 * 0.98F;
      double doubleValue = vec2f.field_1343 * floatValue3;
      class_243 vec3d = new class_243(doubleValue, 0.0, vec2f.field_1342 * floatValue3);
      double finalGravity = clientPlayerEntity.method_56989();

      for (int intValue4 = 0; intValue4 < intValue; intValue4++) {
         if (intValue3 != 0 && intValue2 != 0) {
            float floatValue4 = (float)clientPlayerEntity.method_45325(class_5134.field_23728) + clientPlayerEntity.method_37416();
            vec3d4 = new class_243(RedstoneCartAccess.getX(vec3d4), Math.max(floatValue4, vec3d4.field_1351), vec3d4.field_1350);
            if (clientPlayerEntity.method_5624()) {
               float floatValue5 = floatValue * (float) (Math.PI / 180.0);
               double doubleValue2 = -class_3532.method_15374(floatValue5);
               vec3d4 = vec3d4.method_1031(doubleValue2 * 0.2, 0.0, class_3532.method_15362(floatValue5) * 0.2);
            }
         }

         if (intValue2 != 0) {
            ThreadLocalRandom.current().nextInt(8);
            floatValue2 = world.method_8320(
                  class_2338.method_49637(
                     boundingBox.method_1005().field_1352, RedstoneCartAccess.getMinY(boundingBox) - 0.5000001, boundingBox.method_1005().field_1350
                  )
               )
               .method_26204()
               .method_9499();
         } else {
            ThreadLocalRandom.current().nextInt(14);
            floatValue2 = 1.0F;
         }

         float floatValue22 = floatValue2;
         if (intValue2 != 0) {
            floatValue2 = clientPlayerEntity.method_6029();
            floatValue2 *= 0.21600002F / (floatValue22 * floatValue22 * floatValue22);
         } else if (clientPlayerEntity.method_5624()) {
            floatValue2 = 0.025999999F;
         } else {
            floatValue2 = 0.02F;
         }

         float floatValue23 = floatValue2;
         vec3d4 = vec3d4.method_1019(computeVec3dForVec3d(vec3d, floatValue23, floatValue));
         class_243 vec3d2 = class_1297.method_20736(clientPlayerEntity, vec3d4, boundingBox, world, List.of());
         boundingBox = boundingBox.method_997(vec3d2);
         arrayList.add(boundingBox);
         double doubleValue3 = Math.abs(RedstoneCartAccess.getY(vec3d2) - vec3d4.field_1351);
         int intValue5 = doubleValue3 > 1.0E-7 ? 1 : 0;
         intValue2 = intValue5 != 0 && vec3d4.field_1351 < 0.0 ? 1 : 0;
         float floatValue8 = floatValue22 * 0.91F;
         doubleValue = Math.abs(RedstoneCartAccess.getX(vec3d2) - vec3d4.field_1352) > 1.0E-7 ? 0.0 : vec3d4.field_1352 * floatValue8;
         double y;
         if (intValue5 != 0) {
            y = 0.0;
         } else {
            y = RedstoneCartAccess.getY(vec3d4);
         }

         double doubleValue4 = (y - finalGravity) * 0.98;
         double doubleValue5;
         if (Math.abs(RedstoneCartAccess.getZ(vec3d2) - RedstoneCartAccess.getZ(vec3d4)) > 1.0E-7) {
            doubleValue5 = 0.0;
         } else {
            doubleValue5 = RedstoneCartAccess.getZ(vec3d4) * floatValue8;
         }

         class_243 vec3d3 = new class_243(doubleValue, doubleValue4, doubleValue5);
         vec3d4 = vec3d3;
      }

      return arrayList;
   }

   public static int computeIntForWorld(class_1937 world, class_2338 blockPos) {
      Iterator iterator = getItemList().iterator();

      while (iterator.hasNext()) {
         ThreadLocalRandom.current().nextInt(11);
         class_1792 item = (class_1792)iterator.next();
         if (testWorld2(world, item, blockPos)) {
            int intValue = InventoryUtils.computeIntForPredicate2(objectValue -> testItem(item, (class_1799)objectValue));
            if (intValue >= 0) {
               return intValue;
            }
         }
      }

      return -1;
   }

   static class_243 computeVec3dForVec3d(class_243 vec3d, float floatValue, float floatValue2) {
      double doubleValue = vec3d.method_1027();
      if (doubleValue < 1.0E-7) {
         return class_243.field_1353;
      }

      class_243 vec3d2;
      if (doubleValue > 1.0) {
         vec3d2 = vec3d.method_1029();
      } else {
         vec3d2 = vec3d;
      }

      class_243 vec3d3 = vec3d2.method_1021(floatValue);
      float floatValue3 = class_3532.method_15374(floatValue2 * (float) (Math.PI / 180.0));
      float floatValue4 = class_3532.method_15362(floatValue2 * (float) (Math.PI / 180.0));
      return new class_243(
         RedstoneCartAccess.getX(vec3d3) * floatValue4 - RedstoneCartAccess.getZ(vec3d3) * floatValue3,
         RedstoneCartAccess.getY(vec3d3),
         vec3d3.field_1350 * floatValue4 + RedstoneCartAccess.getX(vec3d3) * floatValue3
      );
   }

   public static ProjectileLaunch computeProjectileLaunchForVec3d(
      class_243 vec3d, float floatValue, float floatValue2, float floatValue3, class_243 vec3d2, boolean booleanValue
   ) {
      double doubleValue = -class_3532.method_15374(floatValue * (float) (Math.PI / 180.0)) * class_3532.method_15362(floatValue2 * (float) (Math.PI / 180.0));
      double doubleValue2 = -class_3532.method_15374(floatValue2 * (float) (Math.PI / 180.0));
      double doubleValue3 = class_3532.method_15362(floatValue * (float) (Math.PI / 180.0)) * class_3532.method_15362(floatValue2 * (float) (Math.PI / 180.0));
      double y;
      if (booleanValue) {
         y = 0.0;
      } else {
         y = vec3d2.field_1351;
         ThreadLocalRandom.current().nextInt(7);
      }

      class_243 vec3d3 = new class_243(vec3d2.field_1352, y, RedstoneCartAccess.getZ(vec3d2));
      class_243 vec3d32 = vec3d3;
      return new ProjectileLaunch(vec3d, new class_243(doubleValue, doubleValue2, doubleValue3).method_1029(), floatValue3 * 3.0F, vec3d32, null);
   }

   public static ProjectileLaunch createProjectileLaunch(class_243 vec3d, class_243 vec3d2) {
      return new ProjectileLaunch(vec3d, vec3d2.method_1029(), vec3d2.method_1033(), RedstoneCartAccess.getZERO(), vec3d2);
   }

   public static class_243 createVec3d(class_746 clientPlayerEntity, class_238 box) {
      return new class_243(
         RedstoneCartAccess.getX(box.method_1005()),
         RedstoneCartAccess.getMinY(box) + (clientPlayerEntity.method_23320() - clientPlayerEntity.method_23318()),
         box.method_1005().field_1350
      );
   }

   static {
      double[][] doubleArrayArray = new double[13][];
      double[] doubleArray = new double[]{0.5, 0.5};
      doubleArrayArray[0] = doubleArray;
      double[] doubleArray2 = new double[]{0.35, 0.5};
      doubleArrayArray[1] = doubleArray2;
      double[] doubleArray3 = new double[]{0.65, 0.5};
      doubleArrayArray[2] = doubleArray3;
      double[] doubleArray4 = new double[]{0.5, 0.35};
      doubleArrayArray[3] = doubleArray4;
      double[] doubleArray5 = new double[]{0.5, 0.65};
      doubleArrayArray[4] = doubleArray5;
      double[] doubleArray6 = new double[]{0.3, 0.3};
      doubleArrayArray[5] = doubleArray6;
      double[] doubleArray7 = new double[]{0.7, 0.3};
      doubleArrayArray[6] = doubleArray7;
      double[] doubleArray8 = new double[]{0.3, 0.7};
      doubleArrayArray[7] = doubleArray8;
      doubleArrayArray[8] = new double[]{0.7, 0.7};
      double[] doubleArray9 = new double[]{0.15, 0.5};
      doubleArrayArray[9] = doubleArray9;
      double[] doubleArray10 = new double[]{0.85, 0.5};
      doubleArrayArray[10] = doubleArray10;
      double[] doubleArray11 = new double[]{0.5, 0.15};
      doubleArrayArray[11] = doubleArray11;
      double[] doubleArray12 = new double[]{0.5, 0.85};
      doubleArrayArray[12] = doubleArray12;
      doubleArrayArray2 = doubleArrayArray;
   }
}
