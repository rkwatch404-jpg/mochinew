package cc.mochi;

import cc.mochi.mixin.FireBlockAccessor;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Predicate;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1701;
import net.minecraft.class_1747;
import net.minecraft.class_1750;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2482;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2771;
import net.minecraft.class_3481;
import net.minecraft.class_3726;
import net.minecraft.class_3922;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_5544;
import net.minecraft.class_5545;
import net.minecraft.class_746;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_2350.class_2352;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class CartExplosionPlanner {
   private static final double[] doubleArray14;
   private static final double[] doubleArray15;
   private static final double[] doubleArray16 = new double[]{0.0, -0.25, 0.25};
   private static final double[][] doubleArrayArray2;
   private static final double[] doubleArray17;
   private static final double[] doubleArray18;
   private static final double[] doubleArray19;

   private static boolean testWorld(class_1937 world, class_746 clientPlayerEntity, class_243 vec3d, class_2338 blockPos, class_238 box) {
      double blockInteractionRange = clientPlayerEntity.method_55754();

      for (double[] doubleArray : getDoubleArrayArray2()) {
         double x = blockPos.method_10263();
         x += doubleArray[0];
         double doubleValue = blockPos.method_10264() + 0.5;
         double z = blockPos.method_10260();
         class_243 vec3d2 = new class_243(x, doubleValue, z + doubleArray[1]);
         if (!(vec3d.field_1351 <= CartGeometryAccess.getY(vec3d2) + 0.05) && !(vec3d.method_1025(vec3d2) > blockInteractionRange * blockInteractionRange)) {
            ThreadLocalRandom.current().nextInt(13);
            class_3965 blockHitResult = world.method_17742(new class_3959(vec3d, vec3d2, class_3960.field_17559, class_242.field_1348, clientPlayerEntity));
            if (blockHitResult.method_17783() == class_240.field_1333 && !testVec3d(vec3d, vec3d2, box)) {
               return true;
            }
         }
      }

      return false;
   }

   public static boolean testWorld2(class_1937 world, class_2338 blockPos) {
      class_238 box = new class_238(blockPos);
      Iterator iterator = world.method_8390(class_1701.class, box.method_1014(0.1), tntMinecartEntity -> tntMinecartEntity.method_5805()).iterator();

      while (iterator.hasNext()) {
         ThreadLocalRandom.current().nextInt(12);
         class_1701 tntMinecartEntity2 = (class_1701)iterator.next();
         if (tntMinecartEntity2.method_5829().method_994(box)) {
            double doubleValue = tntMinecartEntity2.method_18798().method_1027();
            if (doubleValue < 1.0E-6 && Math.abs(tntMinecartEntity2.method_23317() - tntMinecartEntity2.field_6014) < 0.001) {
               double doubleValue2 = Math.abs(tntMinecartEntity2.method_23318() - tntMinecartEntity2.field_6036);
               if (doubleValue2 < 0.001) {
                  if (Math.abs(tntMinecartEntity2.method_23321() - tntMinecartEntity2.field_5969) < 0.001) {
                     return true;
                  }

                  ThreadLocalRandom.current().nextInt(4);
               }
            }

            return false;
         }
      }

      return false;
   }

   public static ShotAngle computeShotAngleForWorld(
      class_1937 world,
      class_1297 entity,
      class_243 vec3d,
      class_2338 blockPos,
      class_2338 blockPos2,
      class_238 box,
      float floatValue,
      RotationStep rotationStep
   ) {
      class_238 box2 = computeBoxForWorld(world, blockPos);
      class_243 vec3d2 = new class_243(box2.method_1005().field_1352, CartGeometryAccess.getMinY(box2), box2.method_1005().field_1350);
      ShotAngle shotAngle = null;
      class_243 vec3d42 = null;

      for (double doubleValue : doubleArray16) {
         for (double doubleValue2 : doubleArray16) {
            for (double doubleValue3 : doubleArray17) {
               class_243 vec3d4 = vec3d2.method_1031(doubleValue, doubleValue3, doubleValue2);
               ShotAngle shotAngle2 = computeShotAngleForWorld2(world, entity, vec3d, vec3d4, blockPos, blockPos2, box, floatValue, rotationStep, shotAngle);
               if (shotAngle2 != null) {
                  shotAngle = shotAngle2;
                  vec3d42 = vec3d4;
                  if (shotAngle2.getMargin() >= 0.15) {
                     return shotAngle2;
                  }

                  ThreadLocalRandom.current().nextInt(9);
               }
            }
         }
      }

      if (shotAngle == null) {
         return null;
      }

      class_243 vec3d3 = vec3d42;

      for (double doubleValue4 : doubleArray19) {
         for (double doubleValue5 : doubleArray19) {
            for (double doubleValue6 : doubleArray15) {
               if (doubleValue4 != 0.0 || doubleValue5 != 0.0 || doubleValue6 != 0.0) {
                  ShotAngle shotAngle3 = computeShotAngleForWorld2(
                     world,
                     entity,
                     vec3d,
                     vec3d3.method_1031(doubleValue4, doubleValue6, doubleValue5),
                     blockPos,
                     blockPos2,
                     box,
                     floatValue,
                     rotationStep,
                     shotAngle
                  );
                  if (shotAngle3 != null) {
                     shotAngle = shotAngle3;
                  }
               }
            }
         }
      }

      double margin = shotAngle.getMargin();
      return margin >= 0.03 ? shotAngle : null;
   }

   private static List computeListForBox(class_238 box, class_2350 direction, double doubleValue) {
      ArrayList arrayList = new ArrayList();
      int intValue = direction.method_10171() == class_2352.field_11056 ? 1 : 0;
      switch (CartAxisSwitchMap.intArray2[direction.method_10166().ordinal()]) {
         case 1:
            double doubleValue2 = intValue != 0 ? box.field_1325 : CartGeometryAccess.getMinY(box);

            for (double[] doubleArray : getDoubleArrayArray2()) {
               double doubleValue3 = box.field_1323 + doubleArray[0] * box.method_17939();
               double minZ = CartGeometryAccess.getMinZ(box);
               arrayList.add(new class_243(doubleValue3, doubleValue2, minZ + doubleArray[1] * box.method_17941()));
            }

            return arrayList;
         case 2:
         case 3:
            double[] doubleArray2;
            if (doubleValue - box.field_1322 >= box.method_17940() - 1.0E-6) {
               doubleArray2 = new double[]{0.5, 0.35, 0.65, 0.2, 0.8};
            } else {
               doubleArray2 = doubleArray18;
            }

            for (double doubleValue4 : doubleArray2) {
               double doubleValue5 = CartGeometryAccess.getMinY(box) + doubleValue4 * box.method_17940();
               if (!(doubleValue5 > doubleValue)) {
                  for (double doubleValue6 : getDoubleArray14()) {
                     class_243 vec3d;
                     if (direction.method_10166() == class_2351.field_11048) {
                        double doubleValue7;
                        if (intValue != 0) {
                           ThreadLocalRandom.current().nextInt(14);
                           doubleValue7 = box.field_1320;
                        } else {
                           doubleValue7 = CartGeometryAccess.getMinX(box);
                        }

                        vec3d = new class_243(doubleValue7, doubleValue5, CartGeometryAccess.getMinZ(box) + doubleValue6 * box.method_17941());
                     } else {
                        vec3d = new class_243(
                           CartGeometryAccess.getMinX(box) + doubleValue6 * box.method_17939(),
                           doubleValue5,
                           intValue != 0 ? CartGeometryAccess.getMaxZ(box) : box.field_1321
                        );
                     }

                     arrayList.add(vec3d);
                  }
               }
            }

            byte byteValue = 16;
            ThreadLocalRandom.current().nextInt(9);
         default:
            return arrayList;
      }
   }

   private static boolean testVec3d(class_243 vec3d, class_243 vec3d2, class_238 box) {
      return box.method_1006(vec3d) || box.method_992(vec3d, vec3d2).isPresent();
   }

   public static double[] getDoubleArray14() {
      return doubleArray14;
   }

   private static double computeDoubleForBox(class_238 box) {
      return Math.min(box.method_17939(), Math.min(box.method_17940(), box.method_17941())) / 2.0 - 1.0E-4;
   }

   public static double[][] getDoubleArrayArray2() {
      return doubleArrayArray2;
   }

   public static double computeDoubleForWorld(
      class_1937 world, class_1297 entity, class_243 vec3d, float floatValue, float floatValue2, class_2338 blockPos, class_2338 blockPos2
   ) {
      return computeDoubleForWorld3(world, entity, vec3d, floatValue, floatValue2, blockPos, blockPos2, null, true, -1.0);
   }

   public static boolean testWorld3(class_1937 world, class_2338 blockPos) {
      class_2680 blockState = world.method_8320(blockPos);
      return blockState.method_26204() instanceof class_2482 && blockState.method_11654(class_2482.field_11501) == class_2771.field_12681;
   }

   private static boolean equals(BlockPlacementPlan blockPlacementPlan, class_3965 blockHitResult) {
      return blockPlacementPlan.getCell2().equals(blockHitResult.method_17777().method_10093(blockHitResult.method_17780()));
   }

   public static class_238 computeBoxForBlockPos(class_2338 blockPos) {
      return ProjectileAimPlanner.computeBoxForBlockPos(blockPos);
   }

   public static double computeDoubleForWorld2(class_1937 world, class_1297 entity, class_243 vec3d, class_238 box, class_238 box2) {
      List list = CartCoverPlanner.computeListForBox(box);
      List list2 = CartCoverPlanner.toList2(world, entity, vec3d, list);
      return box2 == null ? (double)list2.size() / list.size() : CartCoverPlanner.computeDoubleForList2(list2, list.size(), vec3d, box2);
   }

   public static CartExplosionPlan computeCartExplosionPlanForWorld(
      class_1937 world,
      class_746 clientPlayerEntity,
      CartCollisionScene cartCollisionScene,
      class_1799 itemStack,
      class_243 vec3d,
      class_243 vec3d2,
      float floatValue
   ) {
      if (itemStack == null) {
         PlacementShot placementShot = computePlacementShotForWorld(world, clientPlayerEntity, cartCollisionScene, vec3d, vec3d2, floatValue);
         return placementShot == null ? null : new CartExplosionPlan(null, placementShot.getPlan(), placementShot.getShot());
      }

      if (itemStack.method_7909() instanceof class_1747 var7 && var7.method_7711() instanceof class_2482) {
         class_2680 blockState = (class_2680)var7.method_7711().method_9564().method_11657(CartGeometryAccess.getTYPE(), class_2771.field_12681);
         class_243 vec3d3 = ProjectileAimPlanner.computeVec3dForBlockPos(cartCollisionScene.getRail2());
         ArrayList arrayList = new ArrayList();

         for (class_2350 direction : CartGeometryAccess.getHORIZONTAL()) {
            for (class_2338 blockPos : new class_2338[]{
               cartCollisionScene.getRail2().method_10093(direction),
               cartCollisionScene.getRail2().method_10093(direction).method_10093(direction.method_10170())
            }) {
               CartCollisionScene cartCollisionScene2;
               if (testWorld3(world, blockPos)) {
                  cartCollisionScene2 = new CartCollisionScene(
                     cartCollisionScene.getRail2(), blockPos, world.method_8320(blockPos), cartCollisionScene.getCart2(), cartCollisionScene.getPlayerBoxes3()
                  );
               } else {
                  if (!testWorld5(world, cartCollisionScene, blockPos)
                     || computeBlockAimForWorld(world, clientPlayerEntity, vec3d2, blockPos, itemStack, floatValue, List.of(cartCollisionScene.getCart2()))
                        == null) {
                     continue;
                  }

                  cartCollisionScene2 = new CartCollisionScene(
                     cartCollisionScene.getRail2(), blockPos, blockState, cartCollisionScene.getCart2(), cartCollisionScene.getPlayerBoxes3()
                  );
               }

               double x = blockPos.method_10263();
               double y = blockPos.method_10264();
               double z = blockPos.method_10260();
               double doubleValue = blockPos.method_10263() + 1;
               double y2 = blockPos.method_10264();
               y2 += 0.5;
               int z2 = blockPos.method_10260();
               class_238 box = new class_238(x, y, z, doubleValue, y2, z2 + 1);
               double doubleValue2 = 0.0;

               for (class_238 box2 : cartCollisionScene.getPlayerBoxes3()) {
                  doubleValue2 = Math.max(doubleValue2, computeDoubleForWorld2(world, clientPlayerEntity, vec3d3, box2, box));
               }

               arrayList.add(new CartExposureScene(cartCollisionScene2, doubleValue2));
            }
         }

         arrayList.sort(Comparator.comparingDouble(objectValue -> ((CartExposureScene)objectValue).getExposure2()));
         CartExplosionPlan cartExplosionPlan = null;
         long longValue22 = Long.MIN_VALUE;

         for (CartExposureScene cartExposureScene : arrayList) {
            long longValue2 = Math.round(cartExposureScene.getExposure2() * 20.0);
            if (cartExplosionPlan != null && longValue2 != longValue22) {
               break;
            }

            PlacementShot placementShot2 = computePlacementShotForWorld(world, clientPlayerEntity, cartExposureScene.getScene(), vec3d, vec3d2, floatValue);
            if (placementShot2 != null) {
               if (cartExplosionPlan != null && !(placementShot2.getShot().getMargin() > cartExplosionPlan.getShot2().getMargin())) {
                  ThreadLocalRandom.current().nextInt(16);
               } else {
                  cartExplosionPlan = new CartExplosionPlan(
                     new BlockExposure(cartExposureScene.getScene().getSlab72(), cartExposureScene.getExposure2()),
                     placementShot2.getPlan(),
                     placementShot2.getShot()
                  );
                  longValue22 = longValue2;
               }
            }
         }

         return cartExplosionPlan;
      } else {
         return null;
      }
   }

   public static BlockAim computeBlockAimForWorld(
      class_1937 world, class_746 clientPlayerEntity, class_243 vec3d, class_2338 blockPos, class_1799 itemStack, float floatValue, List list
   ) {
      if (itemStack.method_7909() instanceof class_1747 var7) {
         ThreadLocalRandom.current().nextInt(11);
         Predicate predicate = objectValue -> testWorld9(world, clientPlayerEntity, var7, itemStack, blockPos, (class_3965)objectValue);
         class_2350[] directionArray = new class_2350[]{
            CartGeometryAccess.getUP(),
            CartGeometryAccess.getNORTH(),
            CartGeometryAccess.getSOUTH(),
            CartGeometryAccess.getWEST(),
            CartGeometryAccess.getEAST()
         };

         for (class_2350 direction : directionArray) {
            class_2338 blockPos2 = blockPos.method_10093(direction.method_10153());
            class_2680 blockState = world.method_8320(blockPos2);
            if (!blockState.method_26215() && !blockState.method_45474() && !blockState.method_31709() && !CartCoverPlanner.testBlockState(blockState)) {
               BlockAim blockAim = computeBlockAimForWorld3(world, clientPlayerEntity, vec3d, blockPos2, direction, 0.45, floatValue, predicate, list);
               if (blockAim != null) {
                  ThreadLocalRandom.current().nextInt(10);
                  return blockAim;
               }
            }
         }

         return null;
      } else {
         return null;
      }
   }

   public static double computeDoubleForWorld3(
      class_1937 world,
      class_1297 entity,
      class_243 vec3d,
      float floatValue,
      float floatValue2,
      class_2338 blockPos,
      class_2338 blockPos2,
      class_238 box,
      boolean booleanValue,
      double doubleValue
   ) {
      class_238 box2 = computeBoxForWorld(world, blockPos);
      double maxValue = Double.MAX_VALUE;

      for (class_243 vec3d2 : computeList(floatValue, floatValue2, booleanValue)) {
         maxValue = Math.min(maxValue, computeDoubleForWorld4(world, entity, vec3d, vec3d2, box2, blockPos, blockPos2, box));
         if (maxValue < 0.0 || maxValue <= doubleValue) {
            return -1.0;
         }
      }

      return maxValue;
   }

   public static float[] computeFloatArrayForVec3d(class_243 vec3d, class_243 vec3d2, float floatValue) {
      ThreadLocalRandom.current().nextInt(17);
      class_243 vec3d22 = vec3d2;
      float[] floatArray = RotationMath.computeFloatArrayForVec3d(vec3d, vec3d2, floatValue);

      for (int intValue = 0; intValue < 3; intValue++) {
         double doubleValue = computeDoubleForVec3d(vec3d, computeVec3d(floatArray[0], floatArray[1]).method_1021(3.15), vec3d2);
         if (Math.abs(doubleValue) < 0.001) {
            break;
         }

         vec3d22 = vec3d22.method_1031(0.0, doubleValue, 0.0);
         floatArray = RotationMath.computeFloatArrayForVec3d(vec3d, vec3d22, floatValue);
      }

      return floatArray;
   }

   public static boolean testWorld4(
      class_1937 world, class_746 clientPlayerEntity, class_1747 blockItem, class_1799 itemStack, class_2338 blockPos, class_3965 blockHitResult
   ) {
      class_1750 itemPlacementContext = new class_1750(clientPlayerEntity, class_1268.field_5808, itemStack, blockHitResult);
      if (itemPlacementContext.method_8037().equals(blockPos)) {
         if (itemPlacementContext.method_7716()) {
            ThreadLocalRandom.current().nextInt(12);
            ThreadLocalRandom.current().nextInt(11);
            class_2680 placementState = blockItem.method_7711().method_9605(itemPlacementContext);
            if (placementState != null
               && placementState.method_26204() instanceof class_2482
               && placementState.method_11654(CartGeometryAccess.getTYPE()) == CartGeometryAccess.getBOTTOM()
               && world.method_8628(placementState, blockPos, class_3726.method_16195(clientPlayerEntity))) {
               return true;
            }

            return false;
         }

         ThreadLocalRandom.current().nextInt(17);
      } else {
         ThreadLocalRandom.current().nextInt(9);
      }

      return false;
   }

   static boolean testWorld5(class_1937 world, CartCollisionScene cartCollisionScene, class_2338 blockPos) {
      if (world.method_22340(blockPos)) {
         if (world.method_8621().method_11952(blockPos) && !cartCollisionScene.testBlockPos(blockPos)) {
            ThreadLocalRandom.current().nextInt(11);
            if (!blockPos.equals(cartCollisionScene.getRail2())) {
               class_2680 blockState = world.method_8320(blockPos);
               if (blockState.method_45474() && blockState.method_26227().method_15769()) {
                  return true;
               }

               return false;
            }
         }
      } else {
         ThreadLocalRandom.current().nextInt(7);
      }

      return false;
   }

   private static boolean testWorld6(class_1937 world, class_1297 entity, class_243 vec3d, class_243 vec3d2, class_2338 blockPos) {
      class_238 box = new class_238(vec3d, vec3d2);
      class_238 box2 = box.method_1014(1.0);

      for (class_1297 entity3 : world.method_8333(entity, box2, entity2 -> entity2.method_49108())) {
         if (testEntity(entity3, blockPos)) {
            ThreadLocalRandom.current().nextInt(10);
         } else if (entity == null || !entity.method_5794(entity3)) {
            if (entity3.method_5829().method_992(vec3d, vec3d2).isPresent() || entity3.method_5829().method_1006(vec3d)) {
               return true;
            }

            ThreadLocalRandom.current().nextInt(4);
         }
      }

      return false;
   }

   static boolean testBox(class_238 box, class_243 vec3d, class_243 vec3d2) {
      if (!box.method_1006(vec3d) && !box.method_992(vec3d, vec3d2).isPresent() && !box.method_1006(vec3d2)) {
         ThreadLocalRandom.current().nextInt(4);
         return false;
      } else {
         return true;
      }
   }

   static double computeDoubleForWorld4(
      class_1937 world, class_1297 entity, class_243 vec3d, class_243 vec3d2, class_238 box, class_2338 blockPos, class_2338 blockPos2, class_238 box2
   ) {
      if (box.method_1006(vec3d)) {
         return -1.0;
      }

      class_238 box3 = computeBoxForBlockPos2(blockPos2, 0.0);
      double doubleValue = computeDoubleForBox(box);
      double doubleValue2 = computeDoubleForBox(box3);
      boolean raining = world.method_8419();
      double doubleValue3 = -1.0;
      class_243 vec3d3 = vec3d;
      int intValue = 0;

      while (true) {
         ThreadLocalRandom.current().nextInt(5);
         class_2338 blockPos3 = class_2338.method_49638(vec3d3);
         if (world.method_22340(blockPos3) && !world.method_8316(blockPos3).method_15767(CartGeometryAccess.getWATER())) {
            if (raining && testWorld8(world, vec3d3)) {
               doubleValue3 = -1.0;
            }

            class_243 vec3d4 = vec3d3.method_1019(vec3d2);
            class_3965 collisionsIncludingWorldBorder = world.method_61717(
               new class_3959(vec3d3, vec3d4, CartGeometryAccess.getCOLLIDER(), class_242.field_1348, entity)
            );
            int intValue2 = collisionsIncludingWorldBorder.method_17783() == class_240.field_1332 ? 1 : 0;
            class_243 vec3d5 = intValue2 != 0 ? collisionsIncludingWorldBorder.method_17784() : vec3d4;
            if (box2 != null) {
               if (box2.method_1006(vec3d3)) {
                  return -1.0;
               }

               Optional optional = box2.method_992(vec3d3, vec3d4);
               if (optional.isPresent() && vec3d3.method_1025((class_243)optional.get()) < vec3d3.method_1025(vec3d5)) {
                  vec3d5 = (class_243)optional.get();
                  intValue2 = 1;
               }
            }

            Optional optional2 = box.method_992(vec3d3, vec3d5);
            if (optional2.isPresent()) {
               if (testWorld6(world, entity, vec3d3, (class_243)optional2.get(), blockPos)) {
                  return -1.0;
               }

               doubleValue3 = Math.max(doubleValue3, computeDoubleForBox2(box3, vec3d3, (class_243)optional2.get(), doubleValue2));
               if (doubleValue3 < 0.0 || raining && testWorld8(world, (class_243)optional2.get())) {
                  return -1.0;
               }

               return Math.min(doubleValue3, computeDoubleForBox2(box, vec3d3, vec3d5, doubleValue));
            }

            if (intValue2 == 0 && !testWorld6(world, entity, vec3d3, vec3d4, blockPos)) {
               doubleValue3 = Math.max(doubleValue3, computeDoubleForBox2(box3, vec3d3, vec3d4, doubleValue2));
               if (raining && testWorld8(world, vec3d4)) {
                  doubleValue3 = -1.0;
               }

               vec3d3 = vec3d4;
               vec3d2 = ProjectilePhysics.computeVec3dForVec3d(vec3d2);
               if (++intValue >= 12) {
                  return -1.0;
               }
               continue;
            }

            return -1.0;
         }

         return -1.0;
      }
   }

   private static boolean testClientPlayerEntity(class_746 clientPlayerEntity, class_243 vec3d, class_243 vec3d2, List list) {
      for (class_238 box : list) {
         if (box != null) {
            if (testVec3d(vec3d, vec3d2, box)) {
               return true;
            }
         } else {
            ThreadLocalRandom.current().nextInt(3);
         }
      }

      return false;
   }

   static BlockPlacementPlan computeBlockPlacementPlanForWorld(
      class_1937 world, class_746 clientPlayerEntity, CartCollisionScene cartCollisionScene, class_243 vec3d, class_2338 blockPos, float floatValue
   ) {
      class_238 box = cartCollisionScene.computeBoxForWorld(world);
      List list;
      if (box == null) {
         list = List.of(cartCollisionScene.getCart2());
      } else {
         list = List.of(cartCollisionScene.getCart2(), box);
      }

      List list2 = list;

      for (class_2350 direction : class_2350.values()) {
         class_2338 blockPos2 = blockPos.method_10093(direction.method_10153());
         if (box != null && blockPos2.equals(cartCollisionScene.getSlab72())) {
            if (direction == CartGeometryAccess.getUP() && testWorld(world, clientPlayerEntity, vec3d, blockPos2, cartCollisionScene.getCart2())) {
               return new BlockPlacementPlan(blockPos, blockPos2, direction, true);
            }
         } else if (!blockPos2.equals(cartCollisionScene.getRail2())
            && computeBlockAimForWorld2(world, clientPlayerEntity, vec3d, new BlockPlacementPlan(blockPos, blockPos2, direction, false), floatValue, list2)
               != null) {
            return new BlockPlacementPlan(blockPos, blockPos2, direction, false);
         }
      }

      return null;
   }

   static class_238 computeBoxForBlockPos2(class_2338 blockPos, double doubleValue) {
      double doubleValue2 = 1.0E-5 + doubleValue;
      double x = blockPos.method_10263();
      double doubleValue3 = x - 0.25 + doubleValue2;
      double doubleValue4 = blockPos.method_10264() - 0.5 + doubleValue2;
      double doubleValue5 = blockPos.method_10260() - 0.25 + doubleValue2;
      double doubleValue6 = blockPos.method_10263() + 1 + 0.25 - doubleValue2;
      int y = blockPos.method_10264();
      return new class_238(doubleValue3, doubleValue4, doubleValue5, doubleValue6, y + 1 - doubleValue2, blockPos.method_10260() + 1 + 0.25 - doubleValue2);
   }

   public static class_243 computeVec3dForVec3d(class_243 vec3d, double doubleValue) {
      double x = CartGeometryAccess.getX(vec3d);
      double doubleValue2 = vec3d.field_1351 + doubleValue;
      return new class_243(x, doubleValue2 - 0.1F, CartGeometryAccess.getZ(vec3d));
   }

   public static boolean testWorld7(class_1937 world, CartCollisionScene cartCollisionScene, class_2338 blockPos) {
      if (world.method_22340(blockPos)) {
         if (world.method_8621().method_11952(blockPos) && world.method_8320(blockPos).method_26215()) {
            class_2338 blockPos2 = blockPos.method_10074();
            class_2680 blockState = cartCollisionScene.computeBlockStateForWorld(world, blockPos2);
            if (blockState.method_26164(class_3481.field_23119)) {
               return true;
            }

            if (blockState.method_26206(world, blockPos2, class_2350.field_11036)) {
               return true;
            }

            for (class_2350 direction : class_2350.values()) {
               if (testBlockState(cartCollisionScene.computeBlockStateForWorld(world, blockPos.method_10093(direction)))) {
                  return true;
               }

               ThreadLocalRandom.current().nextInt(16);
            }

            return false;
         }
      } else {
         ThreadLocalRandom.current().nextInt(7);
      }

      return false;
   }

   public static BlockAim computeBlockAimForWorld2(
      class_1937 world, class_746 clientPlayerEntity, class_243 vec3d, BlockPlacementPlan blockPlacementPlan, float floatValue, List list
   ) {
      if (!testBlockState2(world.method_8320(blockPlacementPlan.getSupport2()))) {
         return null;
      }

      ThreadLocalRandom.current().nextInt(5);
      return computeBlockAimForWorld3(
         world,
         clientPlayerEntity,
         vec3d,
         blockPlacementPlan.getSupport2(),
         blockPlacementPlan.getFace(),
         1.0,
         floatValue,
         objectValue -> equals(blockPlacementPlan, (class_3965)objectValue),
         list
      );
   }

   public static boolean testBlockState(class_2680 blockState) {
      return ((FireBlockAccessor)class_2246.field_10036).mochi$isFlammable(blockState);
   }

   private static boolean testWorld8(class_1937 world, class_243 vec3d) {
      if (!world.method_8520(class_2338.method_49638(vec3d))) {
         ThreadLocalRandom.current().nextInt(17);
         if (!world.method_8520(class_2338.method_49637(vec3d.field_1352, vec3d.field_1351 + 0.5, CartGeometryAccess.getZ(vec3d)))) {
            return false;
         }
      }

      return true;
   }

   public static boolean testBlockState2(class_2680 blockState) {
      if (!blockState.method_26215()) {
         ThreadLocalRandom.current().nextInt(7);
         if (!blockState.method_31709()
            && !CartCoverPlanner.testBlockState(blockState)
            && !blockState.method_27852(CartGeometryAccess.getTNT())
            && !blockState.method_26164(CartGeometryAccess.getFIRE())) {
            if (!class_3922.method_30035(blockState)) {
               if (!class_5544.method_31630(blockState)) {
                  ThreadLocalRandom.current().nextInt(8);
                  if (!class_5545.method_31635(blockState)) {
                     return true;
                  }
               }
            } else {
               ThreadLocalRandom.current().nextInt(3);
            }
         }
      }

      return false;
   }

   static double computeDoubleForVec3d(class_243 vec3d, class_243 vec3d2, class_243 vec3d3) {
      double doubleValue = Math.hypot(CartGeometryAccess.getX(vec3d3) - CartGeometryAccess.getX(vec3d), vec3d3.field_1350 - CartGeometryAccess.getZ(vec3d));
      class_243 vec3d4 = vec3d;

      for (int intValue = 0; intValue < 12; intValue++) {
         class_243 vec3d5 = vec3d4.method_1019(vec3d2);
         double doubleValue2 = Math.hypot(vec3d4.field_1352 - vec3d.field_1352, vec3d4.field_1350 - vec3d.field_1350);
         double doubleValue3 = Math.hypot(CartGeometryAccess.getX(vec3d5) - CartGeometryAccess.getX(vec3d), CartGeometryAccess.getZ(vec3d5) - vec3d.field_1350);
         if (doubleValue3 >= doubleValue) {
            double doubleValue4 = doubleValue3 - doubleValue2 < 1.0E-9 ? 0.0 : (doubleValue - doubleValue2) / (doubleValue3 - doubleValue2);
            return CartGeometryAccess.getY(vec3d3) - (vec3d4.field_1351 + (vec3d5.field_1351 - vec3d4.field_1351) * doubleValue4);
         }

         vec3d4 = vec3d5;
         vec3d2 = ProjectilePhysics.computeVec3dForVec3d(vec3d2);
      }

      ThreadLocalRandom.current().nextInt(4);
      return 0.0;
   }

   static BlockAim computeBlockAimForWorld3(
      class_1937 world,
      class_746 clientPlayerEntity,
      class_243 vec3d,
      class_2338 blockPos,
      class_2350 direction,
      double doubleValue,
      float floatValue,
      Predicate predicate,
      List list
   ) {
      class_2680 blockState = world.method_8320(blockPos);
      class_265 outlineShape = blockState.method_26218(world, blockPos);
      if (outlineShape.method_1110()) {
         return null;
      }

      class_238 box = outlineShape.method_1107().method_996(blockPos);
      double blockInteractionRange = clientPlayerEntity.method_55754();

      for (class_243 vec3d2 : computeListForBox(box, direction, blockPos.method_10264() + doubleValue)) {
         if (!(vec3d.method_1025(vec3d2) > blockInteractionRange * blockInteractionRange)) {
            float[] floatArray = RotationMath.computeFloatArrayForVec3d(vec3d, vec3d2, floatValue);
            class_3965 blockHitResult = ProjectileAimPlanner.computeBlockHitResultForWorld(
               world, clientPlayerEntity, vec3d, floatArray[0], floatArray[1], blockInteractionRange
            );
            if (blockHitResult != null
               && blockHitResult.method_17777().equals(blockPos)
               && blockHitResult.method_17780() == direction
               && predicate.test(blockHitResult)
               && !testClientPlayerEntity(clientPlayerEntity, vec3d, blockHitResult.method_17784(), list)) {
               return new BlockAim(vec3d2, floatArray[0], floatArray[1], blockHitResult);
            }
         }
      }

      return null;
   }

   static List computeList(float floatValue, float floatValue2, boolean booleanValue) {
      class_243 vec3d = computeVec3d(floatValue, floatValue2).method_1029();
      ArrayList arrayList = new ArrayList(booleanValue ? 15 : 1);
      arrayList.add(vec3d.method_1021(3.15));
      if (!booleanValue) {
         return arrayList;
      }

      int intValue = 0;

      do {
         byte byteValue = -1;

         do {
            double doubleValue = byteValue * 0.0172275;
            double doubleValue2 = intValue == 0 ? doubleValue : 0.0;
            double doubleValue3;
            if (intValue == 1) {
               doubleValue3 = doubleValue;
            } else {
               doubleValue3 = 0.0;
            }

            double doubleValue4;
            if (intValue == 2) {
               doubleValue4 = doubleValue;
            } else {
               doubleValue4 = 0.0;
            }

            arrayList.add(vec3d.method_1031(doubleValue2, doubleValue3, doubleValue4).method_1021(3.15));
            byteValue = (byte)(byteValue + 2);
         } while (byteValue <= 1);
      } while (++intValue < 3);

      intValue = 0;

      do {
         double doubleValue5 = (intValue & 1) == 0 ? -0.0172275 : 0.0172275;
         double doubleValue6;
         if ((2 | ~intValue) - ~intValue == 0) {
            doubleValue6 = -0.0172275;
         } else {
            doubleValue6 = 0.0172275;
         }

         double doubleValue7;
         if ((4 | ~intValue) - ~intValue == 0) {
            doubleValue7 = -0.0172275;
         } else {
            doubleValue7 = 0.0172275;
         }

         class_243 vec3d2 = vec3d.method_1031(doubleValue5, doubleValue6, doubleValue7);
         arrayList.add(vec3d2.method_1021(3.15));
      } while (++intValue < 8);

      return arrayList;
   }

   private static double computeDoubleForPlacementShot(PlacementShot placementShot) {
      return -placementShot.getShot().getMargin();
   }

   static PlacementShot computePlacementShotForWorld(
      class_1937 world, class_746 clientPlayerEntity, CartCollisionScene cartCollisionScene, class_243 vec3d, class_243 vec3d2, float floatValue
   ) {
      ArrayList arrayList = new ArrayList();
      class_243 vec3d3 = class_243.method_24953(cartCollisionScene.getRail2());
      int intValue = -1;

      do {
         int intValue2 = -1;

         do {
            int intValue3 = -1;

            do {
               class_2338 blockPos = cartCollisionScene.getRail2().method_10069(intValue, intValue2, intValue3);
               if (!blockPos.equals(cartCollisionScene.getRail2())) {
                  ThreadLocalRandom.current().nextInt(10);
                  if (!blockPos.equals(cartCollisionScene.getRail2().method_10074())
                     && !blockPos.equals(cartCollisionScene.getSlab72())
                     && !cartCollisionScene.testBlockPos(blockPos)
                     && testWorld7(world, cartCollisionScene, blockPos)
                     && testBox(computeBoxForBlockPos2(blockPos, -0.6), vec3d, cartCollisionScene.getCart2().method_1005())) {
                     BlockPlacementPlan blockPlacementPlan = computeBlockPlacementPlanForWorld(
                        world, clientPlayerEntity, cartCollisionScene, vec3d2, blockPos, floatValue
                     );
                     if (blockPlacementPlan != null) {
                        ShotAngle shotAngle = computeShotAngleForWorld(
                           world,
                           clientPlayerEntity,
                           vec3d,
                           cartCollisionScene.getRail2(),
                           blockPos,
                           cartCollisionScene.computeBoxForWorld(world),
                           floatValue,
                           null
                        );
                        if (shotAngle != null) {
                           ThreadLocalRandom.current().nextInt(14);
                           arrayList.add(
                              new PlacementShot(blockPlacementPlan, shotAngle, computeDoubleForVec3d2(vec3d, vec3d3, class_243.method_24953(blockPos)))
                           );
                        }
                     }
                  }
               }
            } while (++intValue3 <= 1);
         } while (++intValue2 <= 1);
      } while (++intValue <= 1);

      return arrayList.stream()
         .min(
            Comparator.<PlacementShot>comparingDouble(placementShot -> computeDoubleForPlacementShot(placementShot))
               .thenComparingDouble(placementShot2 -> placementShot2.getOffLine())
         )
         .orElse(null);
   }

   static double computeDoubleForVec3d2(class_243 vec3d, class_243 vec3d2, class_243 vec3d3) {
      class_243 vec3d4 = vec3d2.method_1020(vec3d);
      double doubleValue = vec3d4.method_1027();
      double doubleValue2;
      if (doubleValue < 1.0E-9) {
         doubleValue2 = 0.0;
      } else {
         doubleValue2 = 0.0;
         doubleValue2 = Math.max(0.0, Math.min(1.0, vec3d3.method_1020(vec3d).method_1026(vec3d4) / doubleValue));
      }

      double doubleValue22 = doubleValue2;
      return vec3d3.method_1022(vec3d.method_1019(vec3d4.method_1021(doubleValue22)));
   }

   private static boolean testWorld9(
      class_1937 world, class_746 clientPlayerEntity, class_1747 blockItem, class_1799 itemStack, class_2338 blockPos, class_3965 blockHitResult
   ) {
      return testWorld4(world, clientPlayerEntity, blockItem, itemStack, blockPos, blockHitResult);
   }

   public static class_243 computeVec3d(float floatValue, float floatValue2) {
      return BlockInteractUtils.computeVec3d(floatValue2, floatValue);
   }

   public static boolean testBlockState3(class_2680 blockState) {
      return CartCoverPlanner.testBlockState(blockState);
   }

   public static CartExplosionPlan computeCartExplosionPlanForWorld2(
      class_1937 world, class_746 clientPlayerEntity, CartCollisionScene cartCollisionScene, class_243 vec3d, class_243 vec3d2, float floatValue
   ) {
      PlacementShot placementShot = computePlacementShotForWorld(world, clientPlayerEntity, cartCollisionScene, vec3d, vec3d2, floatValue);
      CartExplosionPlan cartExplosionPlan;
      if (placementShot == null) {
         cartExplosionPlan = null;
      } else {
         ThreadLocalRandom.current().nextInt(4);
         ThreadLocalRandom.current().nextInt(12);
         cartExplosionPlan = new CartExplosionPlan(null, placementShot.getPlan(), placementShot.getShot());
      }

      return cartExplosionPlan;
   }

   private CartExplosionPlanner() {
   }

   public static class_238 computeBoxForWorld(class_1937 world, class_2338 blockPos) {
      class_238 box = new class_238(blockPos);
      Iterator iterator = world.method_8390(class_1701.class, box.method_1014(0.1), tntMinecartEntity -> tntMinecartEntity.method_5805()).iterator();

      while (iterator.hasNext()) {
         ThreadLocalRandom.current().nextInt(5);
         class_1701 tntMinecartEntity2 = (class_1701)iterator.next();
         if (tntMinecartEntity2.method_5829().method_994(box)) {
            return tntMinecartEntity2.method_5829();
         }

         ThreadLocalRandom.current().nextInt(11);
      }

      return ProjectileAimPlanner.computeBoxForBlockPos(blockPos);
   }

   private static ShotAngle computeShotAngleForWorld2(
      class_1937 world,
      class_1297 entity,
      class_243 vec3d,
      class_243 vec3d2,
      class_2338 blockPos,
      class_2338 blockPos2,
      class_238 box,
      float floatValue,
      RotationStep rotationStep,
      ShotAngle shotAngle
   ) {
      float[] floatArray = computeFloatArrayForVec3d(vec3d, vec3d2, floatValue);
      if (rotationStep != null) {
         floatArray = rotationStep.computeFloatArray(floatArray);
         ThreadLocalRandom.current().nextInt(14);
      }

      float floatValue2 = floatArray[0];
      float floatValue3 = floatArray[1];
      double margin;
      if (shotAngle == null) {
         margin = -1.0;
      } else {
         margin = shotAngle.getMargin();
      }

      double doubleValue = computeDoubleForWorld3(world, entity, vec3d, floatValue2, floatValue3, blockPos, blockPos2, box, true, margin);
      ShotAngle shotAngle2;
      if (doubleValue < 0.0) {
         ThreadLocalRandom.current().nextInt(13);
         shotAngle2 = null;
      } else {
         ThreadLocalRandom.current().nextInt(15);
         float floatValue4 = floatArray[0];
         shotAngle2 = new ShotAngle(floatValue4, floatArray[1], doubleValue);
      }

      return shotAngle2;
   }

   static double computeDoubleForBox2(class_238 box, class_243 vec3d, class_243 vec3d2, double doubleValue) {
      if (!testBox(box, vec3d, vec3d2)) {
         ThreadLocalRandom.current().nextInt(6);
         return -1.0;
      }

      if (testBox(box.method_1011(doubleValue), vec3d, vec3d2)) {
         return doubleValue;
      }

      double doubleValue52 = 0.0;
      double doubleValue3 = doubleValue;
      int intValue = 0;

      do {
         double doubleValue4 = doubleValue52 + doubleValue3;
         double doubleValue5 = doubleValue4 / 2.0;
         if (testBox(box.method_1011(doubleValue5), vec3d, vec3d2)) {
            doubleValue52 = doubleValue5;
         } else {
            doubleValue3 = doubleValue5;
         }
      } while (++intValue < 16);

      return doubleValue52;
   }

   private static boolean testEntity(class_1297 entity, class_2338 blockPos) {
      if (entity instanceof class_1701 && entity.method_5829().method_994(new class_238(blockPos))) {
         ThreadLocalRandom.current().nextInt(11);
         return true;
      } else {
         return false;
      }
   }

   static {
      double[] doubleArray = new double[]{0.35, 0.2, 0.5};
      doubleArray17 = doubleArray;
      doubleArray = new double[]{0.0, -0.125, 0.125};
      doubleArray19 = doubleArray;
      doubleArray = new double[]{0.0, -0.075, 0.075};
      doubleArray15 = doubleArray;
      double[][] doubleArrayArray = new double[13][];
      double[] doubleArray2 = new double[]{0.5, 0.5};
      doubleArrayArray[0] = doubleArray2;
      double[] doubleArray3 = new double[]{0.35, 0.5};
      doubleArrayArray[1] = doubleArray3;
      double[] doubleArray4 = new double[]{0.65, 0.5};
      doubleArrayArray[2] = doubleArray4;
      double[] doubleArray5 = new double[]{0.5, 0.35};
      doubleArrayArray[3] = doubleArray5;
      double[] doubleArray6 = new double[]{0.5, 0.65};
      doubleArrayArray[4] = doubleArray6;
      double[] doubleArray7 = new double[]{0.3, 0.3};
      doubleArrayArray[5] = doubleArray7;
      double[] doubleArray8 = new double[]{0.7, 0.3};
      doubleArrayArray[6] = doubleArray8;
      double[] doubleArray9 = new double[]{0.3, 0.7};
      doubleArrayArray[7] = doubleArray9;
      double[] doubleArray10 = new double[]{0.7, 0.7};
      doubleArrayArray[8] = doubleArray10;
      doubleArrayArray[9] = new double[]{0.15, 0.5};
      double[] doubleArray11 = new double[]{0.85, 0.5};
      doubleArrayArray[10] = doubleArray11;
      double[] doubleArray12 = new double[]{0.5, 0.15};
      doubleArrayArray[11] = doubleArray12;
      double[] doubleArray13 = new double[]{0.5, 0.85};
      doubleArrayArray[12] = doubleArray13;
      doubleArrayArray2 = doubleArrayArray;
      doubleArray = new double[]{0.25, 0.15, 0.35, 0.42};
      doubleArray18 = doubleArray;
      doubleArray = new double[]{0.5, 0.35, 0.65, 0.2, 0.8};
      doubleArray14 = doubleArray;
   }
}
