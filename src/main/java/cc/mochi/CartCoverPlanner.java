package cc.mochi;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.ClipContext.Block;

public final class CartCoverPlanner {
   private static boolean testWorld(Level world, Vec3 vec3d, Entity entity, Vec3 vec3d2) {
      return world.lambda$isBlockInLine$0(new ClipContext(vec3d2, vec3d, Block.COLLIDER, Fluid.NONE, entity)).getType()
         == BlockShapeAccess.getMISS();
   }

   static List computeListForBox(AABB box) {
      double lengthX = box.clip();
      double doubleValue = 1.0 / (lengthX * 2.0 + 1.0);
      double doubleValue2 = box.getYsize() * 2.0;
      double doubleValue3 = 1.0 / (doubleValue2 + 1.0);
      double doubleValue4 = box.distanceToSqr() * 2.0;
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
                  new Vec3(
                     BlockShapeAccess.getMinX(box) + doubleValue9 * box.clip() + doubleValue6,
                     BlockShapeAccess.getMinY(box) + doubleValue10 * box.getYsize(),
                     BlockShapeAccess.getMinZ(box) + doubleValue11 * box.distanceToSqr() + doubleValue8
                  )
               );
            }
         }
      }

      ThreadLocalRandom.current().nextInt(5);
      return List.copyOf(arrayList);
   }

   private static BlockState computeBlockStateForWorld(
      Level world, LocalPlayer clientPlayerEntity, BlockPos blockPos, ItemStack itemStack, BlockHitResult blockHitResult
   ) {
      if (itemStack.lambda$static$0() instanceof BlockItem var5 && blockHitResult != null && blockHitResult.getType() == Type.BLOCK) {
         BlockPlaceContext itemPlacementContext = new BlockPlaceContext(clientPlayerEntity, InteractionHand.MAIN_HAND, itemStack, blockHitResult);
         BlockState blockState = world.getBlockState(blockHitResult.getBlockPos());
         if (itemPlacementContext.getClickedPos().equals(blockPos)
            && itemPlacementContext.canPlace()
            && !blockState.hasBlockEntity()
            && !testBlockState(blockState)
            && world.getBlockState(blockPos).lambda$static$1(itemPlacementContext)
            && world.getFluidState(blockPos).getFlow()) {
            BlockState placementState = var5.getBlock().lambda$dropFromBlockInteractLootTable$1(itemPlacementContext);
            if (placementState != null
               && placementState.lambda$static$1(world, blockPos)
               && world.lambda$findSupportingBlock$3(placementState, blockPos, CollisionContext.getCollisionShape(clientPlayerEntity))) {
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

   public static boolean testItemStack(ItemStack itemStack) {
      if (!itemStack.lambda$validateStrict$8() && itemStack.lambda$static$0() instanceof BlockItem) {
         if (!itemStack.lambda$static$2(ItemTags.PLANKS)) {
            ThreadLocalRandom.current().nextInt(16);
            if (!itemStack.lambda$static$2(ItemTags.LOGS) && !itemStack.lambda$static$2(BlockShapeAccess.getWOODEN_SLABS())) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   private static List toList(Level world, BlockPos blockPos, BlockState blockState) {
      return blockState.getCollisionShape(world, blockPos).toAabbs().stream().map(box -> offset(blockPos, box)).toList();
   }

   private CartCoverPlanner() {
   }

   private static boolean noneMatch(List list, Vec3 vec3d, Vec3 vec3d2) {
      return list.stream().noneMatch(objectValue -> testVec3d(vec3d2, vec3d, (AABB)objectValue));
   }

   public static boolean testWorld2(Level world, LocalPlayer clientPlayerEntity, CoverPlacementPlan coverPlacementPlan, BlockHitResult blockHitResult) {
      byte byteValue;
      if (computeBlockStateForWorld(world, clientPlayerEntity, coverPlacementPlan.getCell(), coverPlacementPlan.getItem2().getDefaultInstance(), blockHitResult)
         == coverPlacementPlan.getState()) {
         byteValue = 17;
         ThreadLocalRandom.current().nextInt(11);
         byteValue = 1;
      } else {
         byteValue = 0;
      }

      return byteValue != 0;
   }

   public static boolean testBlockHitResult(BlockHitResult blockHitResult, CoverPlacementPlan coverPlacementPlan) {
      if (coverPlacementPlan != null) {
         if (blockHitResult != null) {
            if (blockHitResult.getType() == BlockShapeAccess.getBLOCK() && blockHitResult.getBlockPos().equals(coverPlacementPlan.getSupport2())) {
               if (blockHitResult.getDirection() == coverPlacementPlan.getFace()) {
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
      Level world, LocalPlayer clientPlayerEntity, CartInterceptPlan cartInterceptPlan, BlockPos blockPos, BlockState blockState, List list
   ) {
      if (testWorld5(world, cartInterceptPlan, blockPos) && !list.isEmpty()) {
         AABB box = ProjectileAimPlanner.computeBoxForBlockPos(cartInterceptPlan.getRail2());

         for (AABB box2 : list) {
            if (box2.getYsize(box)
               || box2.getYsize(cartInterceptPlan.getServerBox2())
               || box2.getYsize(cartInterceptPlan.getPlaceBox2())
               || box2.getYsize(cartInterceptPlan.getExposedBox2())) {
               return false;
            }
         }

         if (blockState.lambda$static$1(world, blockPos) && world.lambda$findSupportingBlock$3(blockState, blockPos, CollisionContext.getCollisionShape(clientPlayerEntity))) {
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

   static double computeDoubleForList(List list, int intValue, Vec3 vec3d, List list2) {
      long longValue = list.stream().filter(objectValue -> noneMatch(list2, vec3d, (Vec3)objectValue)).count();
      return (double)longValue / intValue;
   }

   static boolean testList(List list, int intValue, AABB box, int intValue2) {
      return testList2(list, intValue, List.of(box), intValue2);
   }

   public static double computeDoubleForWorld(Level world, Entity entity, Vec3 vec3d, AABB box) {
      List list = computeListForBox(box);
      return (double)toList2(world, entity, vec3d, list).size() / list.size();
   }

   public static CoverPlacementPlan computeCoverPlacementPlanForWorld(
      Level world, LocalPlayer clientPlayerEntity, CoverPlacementPlan coverPlacementPlan, Vec3 vec3d, float floatValue
   ) {
      BlockAim blockAim = ProjectileAimPlanner.computeBlockAimForWorld(
         world,
         clientPlayerEntity,
         vec3d,
         coverPlacementPlan.getSupport2(),
         coverPlacementPlan.getFace(),
         coverPlacementPlan.getCell(),
         floatValue,
         objectValue -> testWorld4(world, clientPlayerEntity, coverPlacementPlan, (BlockHitResult)objectValue)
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
         for (AABB box : list2) {
            if (box.distanceToSqr((Vec3)list.get(intValue3 - 1))
               || box.clip((Vec3)list.get(intValue3 - 1), (Vec3)list.get(intValue3)).isPresent()) {
               return true;
            }
         }
      }

      return false;
   }

   private static boolean testWorld4(Level world, LocalPlayer clientPlayerEntity, CoverPlacementPlan coverPlacementPlan, BlockHitResult blockHitResult) {
      return testWorld2(world, clientPlayerEntity, coverPlacementPlan, blockHitResult);
   }

   public static CoverPlacementPlan computeCoverPlacementPlanForWorld2(
      Level world, LocalPlayer clientPlayerEntity, CartInterceptPlan cartInterceptPlan, float floatValue, List list
   ) {
      if (cartInterceptPlan.getIntercept2() >= 1 && !list.isEmpty()) {
         Vec3 vec3d = cartInterceptPlan.computeVec3d();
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
         AABB exposedBox2 = cartInterceptPlan.getExposedBox2();
         double x = BlockShapeAccess.getX(exposedBox2.getCenter());
         double minY = BlockShapeAccess.getMinY(exposedBox2);
         BlockPos blockPos = BlockPos.lambda$static$0(x, minY + 0.001, exposedBox2.getCenter().z);
         int intValue = -2;

         do {
            int intValue2 = -2;

            do {
               int intValue3 = -1;

               do {
                  BlockPos blockPos2 = blockPos.lambda$static$2(intValue, intValue3, intValue2);
                  if (testBox(exposedBox2, vec3d, blockPos2) && testWorld5(world, cartInterceptPlan, blockPos2)) {
                     HashMap hashMap = new HashMap();

                     for (ItemStack itemStack : list) {
                        if (testItemStack(itemStack)) {
                           BlockState defaultState = ((BlockItem)itemStack.lambda$static$0()).getBlock().withPropertiesOf();

                           for (BlockState blockState : defaultState.lambda$static$0() instanceof SlabBlock
                              ? List.of(
                                 (BlockState)defaultState.setValue(SlabBlock.TYPE, BlockShapeAccess.getBOTTOM()),
                                 (BlockState)defaultState.setValue(SlabBlock.TYPE, BlockShapeAccess.getTOP())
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
                                          exposedBox2.getCenter().length(blockPos2.lambda$static$2())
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

   static List toList2(Level world, Entity entity, Vec3 vec3d, List list) {
      return list.stream().filter(objectValue -> testWorld(world, vec3d, entity, (Vec3)objectValue)).toList();
   }

   private static boolean testWorld5(Level world, CartInterceptPlan cartInterceptPlan, BlockPos blockPos) {
      if (!blockPos.equals(cartInterceptPlan.getRail2())) {
         ThreadLocalRandom.current().nextInt(6);
         if (world.hasChunkAt(blockPos)
            && world.getWorldBorder().applyInitialSettings(blockPos)
            && world.getBlockState(blockPos).canBeReplaced()
            && world.getFluidState(blockPos).getFlow()) {
            return true;
         }
      }

      ThreadLocalRandom.current().nextInt(13);
      return false;
   }

   private static boolean testWorld6(
      Level world, LocalPlayer clientPlayerEntity, BlockPos blockPos, ItemStack itemStack, List list, BlockHitResult blockHitResult
   ) {
      BlockState blockState = computeBlockStateForWorld(world, clientPlayerEntity, blockPos, itemStack, blockHitResult);
      return blockState != null && toList(world, blockPos, blockState).equals(list);
   }

   public static boolean testWorld7(Level world, LocalPlayer clientPlayerEntity, CartInterceptPlan cartInterceptPlan, CoverPlacementPlan coverPlacementPlan) {
      if (coverPlacementPlan != null
         && cartInterceptPlan.getIntercept2() >= 1
         && testWorld3(
            world, clientPlayerEntity, cartInterceptPlan, coverPlacementPlan.getCell(), coverPlacementPlan.getState(), coverPlacementPlan.getCollision2()
         )) {
         Vec3 vec3d = cartInterceptPlan.computeVec3d();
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

   private static boolean testVec3d(Vec3 vec3d, Vec3 vec3d2, AABB box) {
      if (!box.distanceToSqr(vec3d) && !box.distanceToSqr(vec3d2)) {
         ThreadLocalRandom.current().nextInt(5);
         if (!box.clip(vec3d, vec3d2).isPresent()) {
            return false;
         }
      }

      return true;
   }

   static boolean testBox(AABB box, Vec3 vec3d, BlockPos blockPos) {
      Vec3 center = box.getCenter();
      double doubleValue = vec3d.x - center.x;
      double doubleValue2 = vec3d.z - BlockShapeAccess.getZ(center);
      double x = blockPos.setX();
      double doubleValue3 = x + 0.5 - center.x;
      double doubleValue4 = blockPos.getZ() + 0.5 - center.z;
      double doubleValue5 = Math.sqrt(doubleValue * doubleValue + doubleValue2 * doubleValue2);
      return doubleValue5 < 0.1 ? true : (doubleValue3 * doubleValue + doubleValue4 * doubleValue2) / doubleValue5 > -0.25;
   }

   private static AABB offset(BlockPos blockPos, AABB box) {
      return box.ofSize(blockPos);
   }

   static double computeDoubleForList2(List list, int intValue, Vec3 vec3d, AABB box) {
      return computeDoubleForList(list, intValue, vec3d, List.of(box));
   }

   static boolean testBlockState(BlockState blockState) {
      if (!blockState.lambda$static$1(BlockShapeAccess.getDOORS())
         && !blockState.lambda$static$1(BlockShapeAccess.getTRAPDOORS())
         && !blockState.lambda$static$1(BlockShapeAccess.getFENCE_GATES())
         && !blockState.lambda$static$1(BlockShapeAccess.getRAILS())
         && !blockState.lambda$static$1(BlockShapeAccess.getCRAFTING_TABLE())
         && !blockState.lambda$static$1(BlockShapeAccess.getSMITHING_TABLE())
         && !blockState.lambda$static$1(Blocks.CARTOGRAPHY_TABLE)
         && !blockState.lambda$static$1(Blocks.LOOM)) {
         ThreadLocalRandom.current().nextInt(7);
         if (!blockState.lambda$static$1(BlockShapeAccess.getSTONECUTTER())
            && !blockState.lambda$static$1(Blocks.GRINDSTONE)
            && !blockState.lambda$static$1(Blocks.ANVIL)
            && !blockState.lambda$static$1(Blocks.CHIPPED_ANVIL)
            && !blockState.lambda$static$1(BlockShapeAccess.getDAMAGED_ANVIL())
            && !blockState.lambda$static$1(Blocks.NOTE_BLOCK)
            && !blockState.lambda$static$1(BlockShapeAccess.getRESPAWN_ANCHOR())
            && !blockState.lambda$static$1(Blocks.DRAGON_EGG)) {
            return false;
         }
      }

      return true;
   }

   private static CoverPlacementPlan computeCoverPlacementPlanForWorld3(
      Level world,
      LocalPlayer clientPlayerEntity,
      CartInterceptPlan cartInterceptPlan,
      BlockPos blockPos,
      ItemStack itemStack,
      List list,
      double doubleValue,
      double doubleValue2,
      float floatValue
   ) {
      Direction[] directionArray = new Direction[]{
         BlockShapeAccess.getUP(), Direction.NORTH, Direction.SOUTH, Direction.WEST, Direction.EAST, BlockShapeAccess.getDOWN()
      };
      Direction[] directionArray2 = directionArray;
      int length = directionArray2.length;

      for (int intValue = 0; intValue < length; intValue++) {
         ThreadLocalRandom.current().nextInt(11);
         Direction direction = directionArray2[intValue];
         BlockPos blockPos2 = blockPos.lambda$static$0(direction.lambda$static$0());
         BlockState blockState = world.getBlockState(blockPos2);
         if (!blockState.canBeReplaced() && !blockState.hasBlockEntity() && !testBlockState(blockState) && blockState.isFaceSturdy(world, blockPos2, direction)) {
            ThreadLocalRandom.current().nextInt(15);
            BlockAim blockAim = ProjectileAimPlanner.computeBlockAimForWorld(
               world,
               clientPlayerEntity,
               cartInterceptPlan.getEye(),
               blockPos2,
               direction,
               blockPos,
               floatValue,
               objectValue -> testWorld6(world, clientPlayerEntity, blockPos, itemStack, list, (BlockHitResult)objectValue)
            );
            if (blockAim != null) {
               BlockState blockState2 = computeBlockStateForWorld(world, clientPlayerEntity, blockPos, itemStack, blockAim.getHit());
               return new CoverPlacementPlan(
                  blockPos,
                  blockPos2,
                  direction,
                  blockAim.getPoint2(),
                  blockAim.getYaw2(),
                  blockAim.getPitch2(),
                  itemStack.lambda$static$0(),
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
      List list, List list2, Vec3 vec3d, double doubleValue, List list3, List list4, double doubleValue2, List list5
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
