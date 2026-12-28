package cc.mochi;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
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
import net.minecraft.class_2680;
import net.minecraft.class_3489;
import net.minecraft.class_3726;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class CartCoverPlanner {
   private static boolean testWorld(class_1937 world, class_243 vec3d, class_1297 entity, class_243 vec3d2) {
      return world.method_17742(new class_3959(vec3d2, vec3d, class_3960.field_17558, class_242.field_1348, entity)).method_17783()
         == BlockShapeAccess.getMISS();
   }

   static List computeListForBox(class_238 box) {
      double lengthX = box.method_17939();
      double doubleValue = 1.0 / (lengthX * 2.0 + 1.0);
      double doubleValue2 = box.method_17940() * 2.0;
      double doubleValue3 = 1.0 / (doubleValue2 + 1.0);
      double doubleValue4 = box.method_17941() * 2.0;
      double doubleValue5 = 1.0 / (doubleValue4 + 1.0);
      double doubleValue6 = (1.0 - Math.floor(1.0 / doubleValue) * doubleValue) / 2.0;
      double doubleValue7 = 1.0 - Math.floor(1.0 / doubleValue5) * doubleValue5;
      double doubleValue8 = doubleValue7 / 2.0;
      ArrayList arrayList = new ArrayList();

      for (double doubleValue9 = 0.0; doubleValue9 <= 1.0; doubleValue9 += doubleValue) {
         for (double doubleValue10 = 0.0; doubleValue10 <= 1.0; doubleValue10 += doubleValue3) {
            ThreadLocalRandom.current().nextInt(17);

            for (double doubleValue11 = 0.0; doubleValue11 <= 1.0; doubleValue11 += doubleValue5) {
               arrayList.add(
                  new class_243(
                     BlockShapeAccess.getMinX(box) + doubleValue9 * box.method_17939() + doubleValue6,
                     BlockShapeAccess.getMinY(box) + doubleValue10 * box.method_17940(),
                     BlockShapeAccess.getMinZ(box) + doubleValue11 * box.method_17941() + doubleValue8
                  )
               );
            }
         }
      }

      ThreadLocalRandom.current().nextInt(5);
      return List.copyOf(arrayList);
   }

   private static class_2680 computeBlockStateForWorld(
      class_1937 world, class_746 clientPlayerEntity, class_2338 blockPos, class_1799 itemStack, class_3965 blockHitResult
   ) {
      if (itemStack.method_7909() instanceof class_1747 var5 && blockHitResult != null && blockHitResult.method_17783() == class_240.field_1332) {
         class_1750 itemPlacementContext = new class_1750(clientPlayerEntity, class_1268.field_5808, itemStack, blockHitResult);
         class_2680 blockState = world.method_8320(blockHitResult.method_17777());
         if (itemPlacementContext.method_8037().equals(blockPos)
            && itemPlacementContext.method_7716()
            && !blockState.method_31709()
            && !testBlockState(blockState)
            && world.method_8320(blockPos).method_26166(itemPlacementContext)
            && world.method_8316(blockPos).method_15769()) {
            class_2680 placementState = var5.method_7711().method_9605(itemPlacementContext);
            if (placementState != null
               && placementState.method_26184(world, blockPos)
               && world.method_8628(placementState, blockPos, class_3726.method_16195(clientPlayerEntity))) {
               ThreadLocalRandom.current().nextInt(10);
               return placementState;
            } else {
               return null;
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean testItemStack(class_1799 itemStack) {
      if (!itemStack.method_7960() && itemStack.method_7909() instanceof class_1747) {
         if (!itemStack.method_31573(class_3489.field_15537)) {
            ThreadLocalRandom.current().nextInt(16);
            if (!itemStack.method_31573(class_3489.field_15539) && !itemStack.method_31573(BlockShapeAccess.getWOODEN_SLABS())) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   private static List toList(class_1937 world, class_2338 blockPos, class_2680 blockState) {
      return blockState.method_26220(world, blockPos).method_1090().stream().map(box -> offset(blockPos, box)).toList();
   }

   private CartCoverPlanner() {
   }

   private static boolean noneMatch(List list, class_243 vec3d, class_243 vec3d2) {
      return list.stream().noneMatch(objectValue -> testVec3d(vec3d2, vec3d, (class_238)objectValue));
   }

   public static boolean testWorld2(class_1937 world, class_746 clientPlayerEntity, CoverPlacementPlan coverPlacementPlan, class_3965 blockHitResult) {
      byte byteValue;
      if (computeBlockStateForWorld(world, clientPlayerEntity, coverPlacementPlan.getCell(), coverPlacementPlan.getItem2().method_7854(), blockHitResult)
         == coverPlacementPlan.getState()) {
         byteValue = 17;
         ThreadLocalRandom.current().nextInt(11);
         byteValue = 1;
      } else {
         byteValue = 0;
      }

      return byteValue != 0;
   }

   public static boolean testBlockHitResult(class_3965 blockHitResult, CoverPlacementPlan coverPlacementPlan) {
      if (coverPlacementPlan != null) {
         if (blockHitResult != null) {
            if (blockHitResult.method_17783() == BlockShapeAccess.getBLOCK() && blockHitResult.method_17777().equals(coverPlacementPlan.getSupport2())) {
               if (blockHitResult.method_17780() == coverPlacementPlan.getFace()) {
                  ThreadLocalRandom.current().nextInt(14);
                  if (coverPlacementPlan.getCell().equals(BlockInteractUtils.computeBlockPosForBlockHitResult(blockHitResult))) {
                     return true;
                  }
               } else {
                  ThreadLocalRandom.current().nextInt(6);
               }
            }
         } else {
            ThreadLocalRandom.current().nextInt(7);
         }
      }

      return false;
   }

   private static boolean testWorld3(
      class_1937 world, class_746 clientPlayerEntity, CartInterceptPlan cartInterceptPlan, class_2338 blockPos, class_2680 blockState, List list
   ) {
      if (testWorld5(world, cartInterceptPlan, blockPos) && !list.isEmpty()) {
         class_238 box = ProjectileAimPlanner.computeBoxForBlockPos(cartInterceptPlan.getRail2());

         for (class_238 box2 : list) {
            if (box2.method_994(box)
               || box2.method_994(cartInterceptPlan.getServerBox2())
               || box2.method_994(cartInterceptPlan.getPlaceBox2())
               || box2.method_994(cartInterceptPlan.getExposedBox2())) {
               return false;
            }
         }

         if (blockState.method_26184(world, blockPos) && world.method_8628(blockState, blockPos, class_3726.method_16195(clientPlayerEntity))) {
            if (!testList2(cartInterceptPlan.getPath(), cartInterceptPlan.getIntercept2(), list, cartInterceptPlan.getPlaceOffset2())) {
               return true;
            }

            ThreadLocalRandom.current().nextInt(17);
         }

         return false;
      } else {
         return false;
      }
   }

   static double computeDoubleForList(List list, int intValue, class_243 vec3d, List list2) {
      long longValue = list.stream().filter(objectValue -> noneMatch(list2, vec3d, (class_243)objectValue)).count();
      return (double)longValue / intValue;
   }

   static boolean testList(List list, int intValue, class_238 box, int intValue2) {
      return testList2(list, intValue, List.of(box), intValue2);
   }

   public static double computeDoubleForWorld(class_1937 world, class_1297 entity, class_243 vec3d, class_238 box) {
      List list = computeListForBox(box);
      return (double)toList2(world, entity, vec3d, list).size() / list.size();
   }

   public static CoverPlacementPlan computeCoverPlacementPlanForWorld(
      class_1937 world, class_746 clientPlayerEntity, CoverPlacementPlan coverPlacementPlan, class_243 vec3d, float floatValue
   ) {
      BlockAim blockAim = ProjectileAimPlanner.computeBlockAimForWorld(
         world,
         clientPlayerEntity,
         vec3d,
         coverPlacementPlan.getSupport2(),
         coverPlacementPlan.getFace(),
         coverPlacementPlan.getCell(),
         floatValue,
         objectValue -> testWorld4(world, clientPlayerEntity, coverPlacementPlan, (class_3965)objectValue)
      );
      if (blockAim == null) {
         return null;
      }

      ThreadLocalRandom.current().nextInt(9);
      return new CoverPlacementPlan(
         coverPlacementPlan.getCell(),
         coverPlacementPlan.getSupport2(),
         coverPlacementPlan.getFace(),
         blockAim.getPoint2(),
         blockAim.getYaw2(),
         blockAim.getPitch2(),
         coverPlacementPlan.getItem2(),
         coverPlacementPlan.getState(),
         coverPlacementPlan.getCollision2(),
         coverPlacementPlan.getExposureBefore(),
         coverPlacementPlan.getExposureAfter2()
      );
   }

   static boolean testList2(List list, int intValue, List list2, int intValue2) {
      for (int intValue3 = Math.max(1, intValue2 + 1); intValue3 <= intValue && intValue3 < list.size(); intValue3++) {
         for (class_238 box : list2) {
            if (box.method_1006((class_243)list.get(intValue3 - 1))
               || box.method_992((class_243)list.get(intValue3 - 1), (class_243)list.get(intValue3)).isPresent()) {
               return true;
            }
         }
      }

      return false;
   }

   private static boolean testWorld4(class_1937 world, class_746 clientPlayerEntity, CoverPlacementPlan coverPlacementPlan, class_3965 blockHitResult) {
      return testWorld2(world, clientPlayerEntity, coverPlacementPlan, blockHitResult);
   }

   public static CoverPlacementPlan computeCoverPlacementPlanForWorld2(
      class_1937 world, class_746 clientPlayerEntity, CartInterceptPlan cartInterceptPlan, float floatValue, List list
   ) {
      if (cartInterceptPlan.getIntercept2() >= 1 && !list.isEmpty()) {
         class_243 vec3d = cartInterceptPlan.computeVec3d();
         List list2 = computeListForBox(cartInterceptPlan.getExposedBox2());
         List list3 = toList2(world, clientPlayerEntity, vec3d, list2);
         List list4 = computeListForBox(cartInterceptPlan.getPlaceBox2());
         List list5 = toList2(world, clientPlayerEntity, vec3d, list4);
         double doubleValue = (double)list3.size() / list2.size();
         if (doubleValue <= 0.0) {
            return null;
         }

         double doubleValue2 = (double)list5.size() / list4.size();
         ArrayList arrayList = new ArrayList();
         class_238 exposedBox2 = cartInterceptPlan.getExposedBox2();
         double x = BlockShapeAccess.getX(exposedBox2.method_1005());
         double minY = BlockShapeAccess.getMinY(exposedBox2);
         class_2338 blockPos = class_2338.method_49637(x, minY + 0.001, exposedBox2.method_1005().field_1350);
         int intValue = -2;

         do {
            int intValue2 = -2;

            do {
               int intValue3 = -1;

               do {
                  class_2338 blockPos2 = blockPos.method_10069(intValue, intValue3, intValue2);
                  if (testBox(exposedBox2, vec3d, blockPos2) && testWorld5(world, cartInterceptPlan, blockPos2)) {
                     HashMap hashMap = new HashMap();

                     for (class_1799 itemStack : list) {
                        if (testItemStack(itemStack)) {
                           class_2680 defaultState = ((class_1747)itemStack.method_7909()).method_7711().method_9564();

                           for (class_2680 blockState : defaultState.method_26204() instanceof class_2482
                              ? List.of(
                                 (class_2680)defaultState.method_11657(class_2482.field_11501, BlockShapeAccess.getBOTTOM()),
                                 (class_2680)defaultState.method_11657(class_2482.field_11501, BlockShapeAccess.getTOP())
                              )
                              : List.of(defaultState)) {
                              List list6 = toList(world, blockPos2, blockState);
                              if (testWorld3(world, clientPlayerEntity, cartInterceptPlan, blockPos2, blockState, list6)) {
                                 ExposureScore exposureScore = hashMap.computeIfAbsent(
                                    list6,
                                    objectValue -> computeExposureScoreForList(list3, list2, vec3d, doubleValue, list5, list4, doubleValue2, objectValue)
                                 );
                                 if (Double.isFinite(exposureScore.getScore())) {
                                    arrayList.add(
                                       new CoverPlacementScore(
                                          blockPos2,
                                          itemStack,
                                          list6,
                                          exposureScore.getAfter2(),
                                          exposureScore.getScore(),
                                          exposedBox2.method_1005().method_1025(blockPos2.method_46558())
                                       )
                                    );
                                 }
                              }
                           }
                        }
                     }
                  }
               } while (++intValue3 <= 2);
            } while (++intValue2 <= 2);
         } while (++intValue <= 2);

         arrayList.sort(
            Comparator.<Object>comparingDouble(objectValue2 -> ((CoverPlacementScore)objectValue2).getScore())
               .thenComparingDouble(objectValue3 -> ((CoverPlacementScore)objectValue3).getDistance())
         );

         for (CoverPlacementScore coverPlacementScore : arrayList) {
            CoverPlacementPlan coverPlacementPlan = computeCoverPlacementPlanForWorld3(
               world,
               clientPlayerEntity,
               cartInterceptPlan,
               coverPlacementScore.getCell(),
               coverPlacementScore.getStack(),
               coverPlacementScore.getCollision(),
               doubleValue,
               coverPlacementScore.getAfter2(),
               floatValue
            );
            if (coverPlacementPlan != null) {
               return coverPlacementPlan;
            }
         }

         return null;
      } else {
         return null;
      }
   }

   static List toList2(class_1937 world, class_1297 entity, class_243 vec3d, List list) {
      return list.stream().filter(objectValue -> testWorld(world, vec3d, entity, (class_243)objectValue)).toList();
   }

   private static boolean testWorld5(class_1937 world, CartInterceptPlan cartInterceptPlan, class_2338 blockPos) {
      if (!blockPos.equals(cartInterceptPlan.getRail2())) {
         ThreadLocalRandom.current().nextInt(6);
         if (world.method_22340(blockPos)
            && world.method_8621().method_11952(blockPos)
            && world.method_8320(blockPos).method_45474()
            && world.method_8316(blockPos).method_15769()) {
            return true;
         }
      }

      ThreadLocalRandom.current().nextInt(13);
      return false;
   }

   private static boolean testWorld6(
      class_1937 world, class_746 clientPlayerEntity, class_2338 blockPos, class_1799 itemStack, List list, class_3965 blockHitResult
   ) {
      class_2680 blockState = computeBlockStateForWorld(world, clientPlayerEntity, blockPos, itemStack, blockHitResult);
      return blockState != null && toList(world, blockPos, blockState).equals(list);
   }

   public static boolean testWorld7(class_1937 world, class_746 clientPlayerEntity, CartInterceptPlan cartInterceptPlan, CoverPlacementPlan coverPlacementPlan) {
      if (coverPlacementPlan != null
         && cartInterceptPlan.getIntercept2() >= 1
         && testWorld3(
            world, clientPlayerEntity, cartInterceptPlan, coverPlacementPlan.getCell(), coverPlacementPlan.getState(), coverPlacementPlan.getCollision2()
         )) {
         class_243 vec3d = cartInterceptPlan.computeVec3d();
         List list = computeListForBox(cartInterceptPlan.getExposedBox2());
         List list2 = toList2(world, clientPlayerEntity, vec3d, list);
         if (!list2.isEmpty()) {
            if (computeDoubleForList(list2, list.size(), vec3d, coverPlacementPlan.getCollision2()) < (double)list2.size() / list.size()) {
               return true;
            }

            ThreadLocalRandom.current().nextInt(16);
         }

         return false;
      } else {
         return false;
      }
   }

   private static boolean testVec3d(class_243 vec3d, class_243 vec3d2, class_238 box) {
      if (!box.method_1006(vec3d) && !box.method_1006(vec3d2)) {
         ThreadLocalRandom.current().nextInt(5);
         if (!box.method_992(vec3d, vec3d2).isPresent()) {
            return false;
         }
      }

      return true;
   }

   static boolean testBox(class_238 box, class_243 vec3d, class_2338 blockPos) {
      class_243 center = box.method_1005();
      double doubleValue = vec3d.field_1352 - center.field_1352;
      double doubleValue2 = vec3d.field_1350 - BlockShapeAccess.getZ(center);
      double x = blockPos.method_10263();
      double doubleValue3 = x + 0.5 - center.field_1352;
      double doubleValue4 = blockPos.method_10260() + 0.5 - center.field_1350;
      double doubleValue5 = Math.sqrt(doubleValue * doubleValue + doubleValue2 * doubleValue2);
      return doubleValue5 < 0.1 ? true : (doubleValue3 * doubleValue + doubleValue4 * doubleValue2) / doubleValue5 > -0.25;
   }

   private static class_238 offset(class_2338 blockPos, class_238 box) {
      return box.method_996(blockPos);
   }

   static double computeDoubleForList2(List list, int intValue, class_243 vec3d, class_238 box) {
      return computeDoubleForList(list, intValue, vec3d, List.of(box));
   }

   static boolean testBlockState(class_2680 blockState) {
      if (!blockState.method_26164(BlockShapeAccess.getDOORS())
         && !blockState.method_26164(BlockShapeAccess.getTRAPDOORS())
         && !blockState.method_26164(BlockShapeAccess.getFENCE_GATES())
         && !blockState.method_26164(BlockShapeAccess.getRAILS())
         && !blockState.method_27852(BlockShapeAccess.getCRAFTING_TABLE())
         && !blockState.method_27852(BlockShapeAccess.getSMITHING_TABLE())
         && !blockState.method_27852(class_2246.field_16336)
         && !blockState.method_27852(class_2246.field_10083)) {
         ThreadLocalRandom.current().nextInt(7);
         if (!blockState.method_27852(BlockShapeAccess.getSTONECUTTER())
            && !blockState.method_27852(class_2246.field_16337)
            && !blockState.method_27852(class_2246.field_10535)
            && !blockState.method_27852(class_2246.field_10105)
            && !blockState.method_27852(BlockShapeAccess.getDAMAGED_ANVIL())
            && !blockState.method_27852(class_2246.field_10179)
            && !blockState.method_27852(BlockShapeAccess.getRESPAWN_ANCHOR())
            && !blockState.method_27852(class_2246.field_10081)) {
            return false;
         }
      }

      return true;
   }

   private static CoverPlacementPlan computeCoverPlacementPlanForWorld3(
      class_1937 world,
      class_746 clientPlayerEntity,
      CartInterceptPlan cartInterceptPlan,
      class_2338 blockPos,
      class_1799 itemStack,
      List list,
      double doubleValue,
      double doubleValue2,
      float floatValue
   ) {
      class_2350[] directionArray = new class_2350[]{
         BlockShapeAccess.getUP(), class_2350.field_11043, class_2350.field_11035, class_2350.field_11039, class_2350.field_11034, BlockShapeAccess.getDOWN()
      };
      class_2350[] directionArray2 = directionArray;
      int length = directionArray2.length;

      for (int intValue = 0; intValue < length; intValue++) {
         ThreadLocalRandom.current().nextInt(11);
         class_2350 direction = directionArray2[intValue];
         class_2338 blockPos2 = blockPos.method_10093(direction.method_10153());
         class_2680 blockState = world.method_8320(blockPos2);
         if (!blockState.method_45474() && !blockState.method_31709() && !testBlockState(blockState) && blockState.method_26206(world, blockPos2, direction)) {
            ThreadLocalRandom.current().nextInt(15);
            BlockAim blockAim = ProjectileAimPlanner.computeBlockAimForWorld(
               world,
               clientPlayerEntity,
               cartInterceptPlan.getEye(),
               blockPos2,
               direction,
               blockPos,
               floatValue,
               objectValue -> testWorld6(world, clientPlayerEntity, blockPos, itemStack, list, (class_3965)objectValue)
            );
            if (blockAim != null) {
               class_2680 blockState2 = computeBlockStateForWorld(world, clientPlayerEntity, blockPos, itemStack, blockAim.getHit());
               return new CoverPlacementPlan(
                  blockPos,
                  blockPos2,
                  direction,
                  blockAim.getPoint2(),
                  blockAim.getYaw2(),
                  blockAim.getPitch2(),
                  itemStack.method_7909(),
                  blockState2,
                  list,
                  doubleValue,
                  doubleValue2
               );
            }
         }
      }

      return null;
   }

   private static ExposureScore computeExposureScoreForList(
      List list, List list2, class_243 vec3d, double doubleValue, List list3, List list4, double doubleValue2, List list5
   ) {
      double doubleValue3 = computeDoubleForList(list, list2.size(), vec3d, list5);
      if (doubleValue3 >= doubleValue - 1.0E-9) {
         return new ExposureScore(doubleValue3, Double.POSITIVE_INFINITY);
      }

      double doubleValue4 = computeDoubleForList(list3, list4.size(), vec3d, list5);
      double doubleValue5 = doubleValue3 * 0.7;
      double doubleValue6 = Math.min(doubleValue4, doubleValue2);
      return new ExposureScore(doubleValue3, doubleValue5 + doubleValue6 * 0.3);
   }
}
