package cc.mochi;

import cc.mochi.mixin.FireBlockAccessor;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Predicate;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.vehicle.minecart.MinecartTNT;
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
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.SlabType;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.level.block.CampfireBlock;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.level.block.CandleBlock;
import net.minecraft.world.level.block.CandleCakeBlock;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.Direction.Axis;
import net.minecraft.core.Direction.AxisDirection;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.ClipContext.Block;

public final class CartExplosionPlanner {
   private static final double[] doubleArray14;
   private static final double[] doubleArray15;
   private static final double[] doubleArray16 = new double[]{0.0, -0.25, 0.25};
   private static final double[][] doubleArrayArray2;
   private static final double[] doubleArray17;
   private static final double[] doubleArray18;
   private static final double[] doubleArray19;

   private static boolean testWorld(Level world, LocalPlayer clientPlayerEntity, Vec3 vec3d, BlockPos blockPos, AABB box) {
      double blockInteractionRange = clientPlayerEntity.blockInteractionRange();

      for (double[] doubleArray : getDoubleArrayArray2()) {
         double x = blockPos.setX();
         x += doubleArray[0];
         double doubleValue = blockPos.getY() + 0.5;
         double z = blockPos.getZ();
         Vec3 vec3d2 = new Vec3(x, doubleValue, z + doubleArray[1]);
         if (!(vec3d.y <= CartGeometryAccess.getY(vec3d2) + 0.05) && !(vec3d.length(vec3d2) > blockInteractionRange * blockInteractionRange)) {
            ThreadLocalRandom.current().nextInt(13);
            BlockHitResult blockHitResult = world.lambda$isBlockInLine$0(new ClipContext(vec3d, vec3d2, Block.OUTLINE, Fluid.NONE, clientPlayerEntity));
            if (blockHitResult.getType() == Type.MISS && !testVec3d(vec3d, vec3d2, box)) {
               return true;
            }
         }
      }

      return false;
   }

   public static boolean testWorld2(Level world, BlockPos blockPos) {
      AABB box = new AABB(blockPos);
      Iterator iterator = world.hasNearbyAlivePlayer(MinecartTNT.class, box.getBottomCenter(0.1), tntMinecartEntity -> tntMinecartEntity.isAlive()).iterator();

      while (iterator.hasNext()) {
         ThreadLocalRandom.current().nextInt(12);
         MinecartTNT tntMinecartEntity2 = (MinecartTNT)iterator.next();
         if (tntMinecartEntity2.getBoundingBox().getYsize(box)) {
            double doubleValue = tntMinecartEntity2.getDeltaMovement().lengthSqr();
            if (doubleValue < 1.0E-6 && Math.abs(tntMinecartEntity2.getX() - tntMinecartEntity2.xo) < 0.001) {
               double doubleValue2 = Math.abs(tntMinecartEntity2.getY() - tntMinecartEntity2.yo);
               if (doubleValue2 < 0.001) {
                  if (Math.abs(tntMinecartEntity2.getZ() - tntMinecartEntity2.zo) < 0.001) {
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
      Level world,
      Entity entity,
      Vec3 vec3d,
      BlockPos blockPos,
      BlockPos blockPos2,
      AABB box,
      float floatValue,
      RotationStep rotationStep
   ) {
      AABB box2 = computeBoxForWorld(world, blockPos);
      Vec3 vec3d2 = new Vec3(box2.getCenter().x, CartGeometryAccess.getMinY(box2), box2.getCenter().z);
      ShotAngle shotAngle = null;
      Vec3 vec3d42 = null;

      for (double doubleValue : doubleArray16) {
         for (double doubleValue2 : doubleArray16) {
            for (double doubleValue3 : doubleArray17) {
               Vec3 vec3d4 = vec3d2.lambda$static$0(doubleValue, doubleValue3, doubleValue2);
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

      Vec3 vec3d3 = vec3d42;

      for (double doubleValue4 : doubleArray19) {
         for (double doubleValue5 : doubleArray19) {
            for (double doubleValue6 : doubleArray15) {
               if (doubleValue4 != 0.0 || doubleValue5 != 0.0 || doubleValue6 != 0.0) {
                  ShotAngle shotAngle3 = computeShotAngleForWorld2(
                     world,
                     entity,
                     vec3d,
                     vec3d3.lambda$static$0(doubleValue4, doubleValue6, doubleValue5),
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

   private static List computeListForBox(AABB box, Direction direction, double doubleValue) {
      ArrayList arrayList = new ArrayList();
      int intValue = direction.lambda$static$1() == AxisDirection.POSITIVE ? 1 : 0;
      switch (CartAxisSwitchMap.intArray2[direction.getAxis().ordinal()]) {
         case 1:
            double doubleValue2 = intValue != 0 ? box.maxY : CartGeometryAccess.getMinY(box);

            for (double[] doubleArray : getDoubleArrayArray2()) {
               double doubleValue3 = box.minX + doubleArray[0] * box.clip();
               double minZ = CartGeometryAccess.getMinZ(box);
               arrayList.add(new Vec3(doubleValue3, doubleValue2, minZ + doubleArray[1] * box.distanceToSqr()));
            }

            return arrayList;
         case 2:
         case 3:
            double[] doubleArray2;
            if (doubleValue - box.minY >= box.getYsize() - 1.0E-6) {
               doubleArray2 = new double[]{0.5, 0.35, 0.65, 0.2, 0.8};
            } else {
               doubleArray2 = doubleArray18;
            }

            for (double doubleValue4 : doubleArray2) {
               double doubleValue5 = CartGeometryAccess.getMinY(box) + doubleValue4 * box.getYsize();
               if (!(doubleValue5 > doubleValue)) {
                  for (double doubleValue6 : getDoubleArray14()) {
                     Vec3 vec3d;
                     if (direction.getAxis() == Axis.X) {
                        double doubleValue7;
                        if (intValue != 0) {
                           ThreadLocalRandom.current().nextInt(14);
                           doubleValue7 = box.maxX;
                        } else {
                           doubleValue7 = CartGeometryAccess.getMinX(box);
                        }

                        vec3d = new Vec3(doubleValue7, doubleValue5, CartGeometryAccess.getMinZ(box) + doubleValue6 * box.distanceToSqr());
                     } else {
                        vec3d = new Vec3(
                           CartGeometryAccess.getMinX(box) + doubleValue6 * box.clip(),
                           doubleValue5,
                           intValue != 0 ? CartGeometryAccess.getMaxZ(box) : box.minZ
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

   private static boolean testVec3d(Vec3 vec3d, Vec3 vec3d2, AABB box) {
      return box.distanceToSqr(vec3d) || box.clip(vec3d, vec3d2).isPresent();
   }

   public static double[] getDoubleArray14() {
      return doubleArray14;
   }

   private static double computeDoubleForBox(AABB box) {
      return Math.min(box.clip(), Math.min(box.getYsize(), box.distanceToSqr())) / 2.0 - 1.0E-4;
   }

   public static double[][] getDoubleArrayArray2() {
      return doubleArrayArray2;
   }

   public static double computeDoubleForWorld(
      Level world, Entity entity, Vec3 vec3d, float floatValue, float floatValue2, BlockPos blockPos, BlockPos blockPos2
   ) {
      return computeDoubleForWorld3(world, entity, vec3d, floatValue, floatValue2, blockPos, blockPos2, null, true, -1.0);
   }

   public static boolean testWorld3(Level world, BlockPos blockPos) {
      BlockState blockState = world.getBlockState(blockPos);
      return blockState.lambda$static$0() instanceof SlabBlock && blockState.trySetValue(SlabBlock.TYPE) == SlabType.BOTTOM;
   }

   private static boolean equals(BlockPlacementPlan blockPlacementPlan, BlockHitResult blockHitResult) {
      return blockPlacementPlan.getCell2().equals(blockHitResult.getBlockPos().lambda$static$0(blockHitResult.getDirection()));
   }

   public static AABB computeBoxForBlockPos(BlockPos blockPos) {
      return ProjectileAimPlanner.computeBoxForBlockPos(blockPos);
   }

   public static double computeDoubleForWorld2(Level world, Entity entity, Vec3 vec3d, AABB box, AABB box2) {
      List list = CartCoverPlanner.computeListForBox(box);
      List list2 = CartCoverPlanner.toList2(world, entity, vec3d, list);
      return box2 == null ? (double)list2.size() / list.size() : CartCoverPlanner.computeDoubleForList2(list2, list.size(), vec3d, box2);
   }

   public static CartExplosionPlan computeCartExplosionPlanForWorld(
      Level world,
      LocalPlayer clientPlayerEntity,
      CartCollisionScene cartCollisionScene,
      ItemStack itemStack,
      Vec3 vec3d,
      Vec3 vec3d2,
      float floatValue
   ) {
      if (itemStack == null) {
         PlacementShot placementShot = computePlacementShotForWorld(world, clientPlayerEntity, cartCollisionScene, vec3d, vec3d2, floatValue);
         return placementShot == null ? null : new CartExplosionPlan(null, placementShot.getPlan(), placementShot.getShot());
      }

      if (itemStack.lambda$static$0() instanceof BlockItem var7 && var7.getBlock() instanceof SlabBlock) {
         BlockState blockState = (BlockState)var7.getBlock().withPropertiesOf().setValue(CartGeometryAccess.getTYPE(), SlabType.BOTTOM);
         Vec3 vec3d3 = ProjectileAimPlanner.computeVec3dForBlockPos(cartCollisionScene.getRail2());
         ArrayList arrayList = new ArrayList();

         for (Direction direction : CartGeometryAccess.getHORIZONTAL()) {
            for (BlockPos blockPos : new BlockPos[]{
               cartCollisionScene.getRail2().lambda$static$0(direction),
               cartCollisionScene.getRail2().lambda$static$0(direction).lambda$static$0(direction.getClockWise())
            }) {
               CartCollisionScene cartCollisionScene2;
               if (testWorld3(world, blockPos)) {
                  cartCollisionScene2 = new CartCollisionScene(
                     cartCollisionScene.getRail2(), blockPos, world.getBlockState(blockPos), cartCollisionScene.getCart2(), cartCollisionScene.getPlayerBoxes3()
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

               double x = blockPos.setX();
               double y = blockPos.getY();
               double z = blockPos.getZ();
               double doubleValue = blockPos.setX() + 1;
               double y2 = blockPos.getY();
               y2 += 0.5;
               int z2 = blockPos.getZ();
               AABB box = new AABB(x, y, z, doubleValue, y2, z2 + 1);
               double doubleValue2 = 0.0;

               for (AABB box2 : cartCollisionScene.getPlayerBoxes3()) {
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
      Level world, LocalPlayer clientPlayerEntity, Vec3 vec3d, BlockPos blockPos, ItemStack itemStack, float floatValue, List list
   ) {
      if (itemStack.lambda$static$0() instanceof BlockItem var7) {
         ThreadLocalRandom.current().nextInt(11);
         Predicate predicate = objectValue -> testWorld9(world, clientPlayerEntity, var7, itemStack, blockPos, (BlockHitResult)objectValue);
         Direction[] directionArray = new Direction[]{
            CartGeometryAccess.getUP(),
            CartGeometryAccess.getNORTH(),
            CartGeometryAccess.getSOUTH(),
            CartGeometryAccess.getWEST(),
            CartGeometryAccess.getEAST()
         };

         for (Direction direction : directionArray) {
            BlockPos blockPos2 = blockPos.lambda$static$0(direction.lambda$static$0());
            BlockState blockState = world.getBlockState(blockPos2);
            if (!blockState.hasPostProcess() && !blockState.canBeReplaced() && !blockState.hasBlockEntity() && !CartCoverPlanner.testBlockState(blockState)) {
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
      Level world,
      Entity entity,
      Vec3 vec3d,
      float floatValue,
      float floatValue2,
      BlockPos blockPos,
      BlockPos blockPos2,
      AABB box,
      boolean booleanValue,
      double doubleValue
   ) {
      AABB box2 = computeBoxForWorld(world, blockPos);
      double maxValue = Double.MAX_VALUE;

      for (Vec3 vec3d2 : computeList(floatValue, floatValue2, booleanValue)) {
         maxValue = Math.min(maxValue, computeDoubleForWorld4(world, entity, vec3d, vec3d2, box2, blockPos, blockPos2, box));
         if (maxValue < 0.0 || maxValue <= doubleValue) {
            return -1.0;
         }
      }

      return maxValue;
   }

   public static float[] computeFloatArrayForVec3d(Vec3 vec3d, Vec3 vec3d2, float floatValue) {
      ThreadLocalRandom.current().nextInt(17);
      Vec3 vec3d22 = vec3d2;
      float[] floatArray = RotationMath.computeFloatArrayForVec3d(vec3d, vec3d2, floatValue);

      for (int intValue = 0; intValue < 3; intValue++) {
         double doubleValue = computeDoubleForVec3d(vec3d, computeVec3d(floatArray[0], floatArray[1]).z(3.15), vec3d2);
         if (Math.abs(doubleValue) < 0.001) {
            break;
         }

         vec3d22 = vec3d22.lambda$static$0(0.0, doubleValue, 0.0);
         floatArray = RotationMath.computeFloatArrayForVec3d(vec3d, vec3d22, floatValue);
      }

      return floatArray;
   }

   public static boolean testWorld4(
      Level world, LocalPlayer clientPlayerEntity, BlockItem blockItem, ItemStack itemStack, BlockPos blockPos, BlockHitResult blockHitResult
   ) {
      BlockPlaceContext itemPlacementContext = new BlockPlaceContext(clientPlayerEntity, InteractionHand.MAIN_HAND, itemStack, blockHitResult);
      if (itemPlacementContext.getClickedPos().equals(blockPos)) {
         if (itemPlacementContext.canPlace()) {
            ThreadLocalRandom.current().nextInt(12);
            ThreadLocalRandom.current().nextInt(11);
            BlockState placementState = blockItem.getBlock().lambda$dropFromBlockInteractLootTable$1(itemPlacementContext);
            if (placementState != null
               && placementState.lambda$static$0() instanceof SlabBlock
               && placementState.trySetValue(CartGeometryAccess.getTYPE()) == CartGeometryAccess.getBOTTOM()
               && world.lambda$findSupportingBlock$3(placementState, blockPos, CollisionContext.getCollisionShape(clientPlayerEntity))) {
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

   static boolean testWorld5(Level world, CartCollisionScene cartCollisionScene, BlockPos blockPos) {
      if (world.hasChunkAt(blockPos)) {
         if (world.getWorldBorder().applyInitialSettings(blockPos) && !cartCollisionScene.testBlockPos(blockPos)) {
            ThreadLocalRandom.current().nextInt(11);
            if (!blockPos.equals(cartCollisionScene.getRail2())) {
               BlockState blockState = world.getBlockState(blockPos);
               if (blockState.canBeReplaced() && blockState.getFluidState().getFlow()) {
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

   private static boolean testWorld6(Level world, Entity entity, Vec3 vec3d, Vec3 vec3d2, BlockPos blockPos) {
      AABB box = new AABB(vec3d, vec3d2);
      AABB box2 = box.getBottomCenter(1.0);

      for (Entity entity3 : world.hasNearbyAlivePlayer(entity, box2, entity2 -> entity2.canBeHitByProjectile())) {
         if (testEntity(entity3, blockPos)) {
            ThreadLocalRandom.current().nextInt(10);
         } else if (entity == null || !entity.isPassengerOfSameVehicle(entity3)) {
            if (entity3.getBoundingBox().clip(vec3d, vec3d2).isPresent() || entity3.getBoundingBox().distanceToSqr(vec3d)) {
               return true;
            }

            ThreadLocalRandom.current().nextInt(4);
         }
      }

      return false;
   }

   static boolean testBox(AABB box, Vec3 vec3d, Vec3 vec3d2) {
      if (!box.distanceToSqr(vec3d) && !box.clip(vec3d, vec3d2).isPresent() && !box.distanceToSqr(vec3d2)) {
         ThreadLocalRandom.current().nextInt(4);
         return false;
      } else {
         return true;
      }
   }

   static double computeDoubleForWorld4(
      Level world, Entity entity, Vec3 vec3d, Vec3 vec3d2, AABB box, BlockPos blockPos, BlockPos blockPos2, AABB box2
   ) {
      if (box.distanceToSqr(vec3d)) {
         return -1.0;
      }

      AABB box3 = computeBoxForBlockPos2(blockPos2, 0.0);
      double doubleValue = computeDoubleForBox(box);
      double doubleValue2 = computeDoubleForBox(box3);
      boolean raining = world.isRaining();
      double doubleValue3 = -1.0;
      Vec3 vec3d3 = vec3d;
      int intValue = 0;

      while (true) {
         ThreadLocalRandom.current().nextInt(5);
         BlockPos blockPos3 = BlockPos.lambda$static$0(vec3d3);
         if (world.hasChunkAt(blockPos3) && !world.getFluidState(blockPos3).entityInside(CartGeometryAccess.getWATER())) {
            if (raining && testWorld8(world, vec3d3)) {
               doubleValue3 = -1.0;
            }

            Vec3 vec3d4 = vec3d3.reverse(vec3d2);
            BlockHitResult collisionsIncludingWorldBorder = world.lambda$getBlockCollisionsFromContext$1(
               new ClipContext(vec3d3, vec3d4, CartGeometryAccess.getCOLLIDER(), Fluid.NONE, entity)
            );
            int intValue2 = collisionsIncludingWorldBorder.getType() == Type.BLOCK ? 1 : 0;
            Vec3 vec3d5 = intValue2 != 0 ? collisionsIncludingWorldBorder.getLocation() : vec3d4;
            if (box2 != null) {
               if (box2.distanceToSqr(vec3d3)) {
                  return -1.0;
               }

               Optional optional = box2.clip(vec3d3, vec3d4);
               if (optional.isPresent() && vec3d3.length((Vec3)optional.get()) < vec3d3.length(vec3d5)) {
                  vec3d5 = (Vec3)optional.get();
                  intValue2 = 1;
               }
            }

            Optional optional2 = box.clip(vec3d3, vec3d5);
            if (optional2.isPresent()) {
               if (testWorld6(world, entity, vec3d3, (Vec3)optional2.get(), blockPos)) {
                  return -1.0;
               }

               doubleValue3 = Math.max(doubleValue3, computeDoubleForBox2(box3, vec3d3, (Vec3)optional2.get(), doubleValue2));
               if (doubleValue3 < 0.0 || raining && testWorld8(world, (Vec3)optional2.get())) {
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

   private static boolean testClientPlayerEntity(LocalPlayer clientPlayerEntity, Vec3 vec3d, Vec3 vec3d2, List list) {
      for (AABB box : list) {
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
      Level world, LocalPlayer clientPlayerEntity, CartCollisionScene cartCollisionScene, Vec3 vec3d, BlockPos blockPos, float floatValue
   ) {
      AABB box = cartCollisionScene.computeBoxForWorld(world);
      List list;
      if (box == null) {
         list = List.of(cartCollisionScene.getCart2());
      } else {
         list = List.of(cartCollisionScene.getCart2(), box);
      }

      List list2 = list;

      for (Direction direction : Direction.values()) {
         BlockPos blockPos2 = blockPos.lambda$static$0(direction.lambda$static$0());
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

   static AABB computeBoxForBlockPos2(BlockPos blockPos, double doubleValue) {
      double doubleValue2 = 1.0E-5 + doubleValue;
      double x = blockPos.setX();
      double doubleValue3 = x - 0.25 + doubleValue2;
      double doubleValue4 = blockPos.getY() - 0.5 + doubleValue2;
      double doubleValue5 = blockPos.getZ() - 0.25 + doubleValue2;
      double doubleValue6 = blockPos.setX() + 1 + 0.25 - doubleValue2;
      int y = blockPos.getY();
      return new AABB(doubleValue3, doubleValue4, doubleValue5, doubleValue6, y + 1 - doubleValue2, blockPos.getZ() + 1 + 0.25 - doubleValue2);
   }

   public static Vec3 computeVec3dForVec3d(Vec3 vec3d, double doubleValue) {
      double x = CartGeometryAccess.getX(vec3d);
      double doubleValue2 = vec3d.y + doubleValue;
      return new Vec3(x, doubleValue2 - 0.1F, CartGeometryAccess.getZ(vec3d));
   }

   public static boolean testWorld7(Level world, CartCollisionScene cartCollisionScene, BlockPos blockPos) {
      if (world.hasChunkAt(blockPos)) {
         if (world.getWorldBorder().applyInitialSettings(blockPos) && world.getBlockState(blockPos).hasPostProcess()) {
            BlockPos blockPos2 = blockPos.subtract();
            BlockState blockState = cartCollisionScene.computeBlockStateForWorld(world, blockPos2);
            if (blockState.lambda$static$1(BlockTags.SOUL_FIRE_BASE_BLOCKS)) {
               return true;
            }

            if (blockState.isFaceSturdy(world, blockPos2, Direction.UP)) {
               return true;
            }

            for (Direction direction : Direction.values()) {
               if (testBlockState(cartCollisionScene.computeBlockStateForWorld(world, blockPos.lambda$static$0(direction)))) {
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
      Level world, LocalPlayer clientPlayerEntity, Vec3 vec3d, BlockPlacementPlan blockPlacementPlan, float floatValue, List list
   ) {
      if (!testBlockState2(world.getBlockState(blockPlacementPlan.getSupport2()))) {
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
         objectValue -> equals(blockPlacementPlan, (BlockHitResult)objectValue),
         list
      );
   }

   public static boolean testBlockState(BlockState blockState) {
      return ((FireBlockAccessor)Blocks.FIRE).mochi$isFlammable(blockState);
   }

   private static boolean testWorld8(Level world, Vec3 vec3d) {
      if (!world.isRainingAt(BlockPos.lambda$static$0(vec3d))) {
         ThreadLocalRandom.current().nextInt(17);
         if (!world.isRainingAt(BlockPos.lambda$static$0(vec3d.x, vec3d.y + 0.5, CartGeometryAccess.getZ(vec3d)))) {
            return false;
         }
      }

      return true;
   }

   public static boolean testBlockState2(BlockState blockState) {
      if (!blockState.hasPostProcess()) {
         ThreadLocalRandom.current().nextInt(7);
         if (!blockState.hasBlockEntity()
            && !CartCoverPlanner.testBlockState(blockState)
            && !blockState.lambda$static$1(CartGeometryAccess.getTNT())
            && !blockState.lambda$static$1(CartGeometryAccess.getFIRE())) {
            if (!CampfireBlock.canLight(blockState)) {
               if (!CandleBlock.canLight(blockState)) {
                  ThreadLocalRandom.current().nextInt(8);
                  if (!CandleCakeBlock.canLight(blockState)) {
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

   static double computeDoubleForVec3d(Vec3 vec3d, Vec3 vec3d2, Vec3 vec3d3) {
      double doubleValue = Math.hypot(CartGeometryAccess.getX(vec3d3) - CartGeometryAccess.getX(vec3d), vec3d3.z - CartGeometryAccess.getZ(vec3d));
      Vec3 vec3d4 = vec3d;

      for (int intValue = 0; intValue < 12; intValue++) {
         Vec3 vec3d5 = vec3d4.reverse(vec3d2);
         double doubleValue2 = Math.hypot(vec3d4.x - vec3d.x, vec3d4.z - vec3d.z);
         double doubleValue3 = Math.hypot(CartGeometryAccess.getX(vec3d5) - CartGeometryAccess.getX(vec3d), CartGeometryAccess.getZ(vec3d5) - vec3d.z);
         if (doubleValue3 >= doubleValue) {
            double doubleValue4 = doubleValue3 - doubleValue2 < 1.0E-9 ? 0.0 : (doubleValue - doubleValue2) / (doubleValue3 - doubleValue2);
            return CartGeometryAccess.getY(vec3d3) - (vec3d4.y + (vec3d5.y - vec3d4.y) * doubleValue4);
         }

         vec3d4 = vec3d5;
         vec3d2 = ProjectilePhysics.computeVec3dForVec3d(vec3d2);
      }

      ThreadLocalRandom.current().nextInt(4);
      return 0.0;
   }

   static BlockAim computeBlockAimForWorld3(
      Level world,
      LocalPlayer clientPlayerEntity,
      Vec3 vec3d,
      BlockPos blockPos,
      Direction direction,
      double doubleValue,
      float floatValue,
      Predicate predicate,
      List list
   ) {
      BlockState blockState = world.getBlockState(blockPos);
      VoxelShape outlineShape = blockState.getShape(world, blockPos);
      if (outlineShape.isEmpty()) {
         return null;
      }

      AABB box = outlineShape.lambda$optimize$0().ofSize(blockPos);
      double blockInteractionRange = clientPlayerEntity.blockInteractionRange();

      for (Vec3 vec3d2 : computeListForBox(box, direction, blockPos.getY() + doubleValue)) {
         if (!(vec3d.length(vec3d2) > blockInteractionRange * blockInteractionRange)) {
            float[] floatArray = RotationMath.computeFloatArrayForVec3d(vec3d, vec3d2, floatValue);
            BlockHitResult blockHitResult = ProjectileAimPlanner.computeBlockHitResultForWorld(
               world, clientPlayerEntity, vec3d, floatArray[0], floatArray[1], blockInteractionRange
            );
            if (blockHitResult != null
               && blockHitResult.getBlockPos().equals(blockPos)
               && blockHitResult.getDirection() == direction
               && predicate.test(blockHitResult)
               && !testClientPlayerEntity(clientPlayerEntity, vec3d, blockHitResult.getLocation(), list)) {
               return new BlockAim(vec3d2, floatArray[0], floatArray[1], blockHitResult);
            }
         }
      }

      return null;
   }

   static List computeList(float floatValue, float floatValue2, boolean booleanValue) {
      Vec3 vec3d = computeVec3d(floatValue, floatValue2).multiply();
      ArrayList arrayList = new ArrayList(booleanValue ? 15 : 1);
      arrayList.add(vec3d.z(3.15));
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

            arrayList.add(vec3d.lambda$static$0(doubleValue2, doubleValue3, doubleValue4).z(3.15));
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

         Vec3 vec3d2 = vec3d.lambda$static$0(doubleValue5, doubleValue6, doubleValue7);
         arrayList.add(vec3d2.z(3.15));
      } while (++intValue < 8);

      return arrayList;
   }

   private static double computeDoubleForPlacementShot(PlacementShot placementShot) {
      return -placementShot.getShot().getMargin();
   }

   static PlacementShot computePlacementShotForWorld(
      Level world, LocalPlayer clientPlayerEntity, CartCollisionScene cartCollisionScene, Vec3 vec3d, Vec3 vec3d2, float floatValue
   ) {
      ArrayList arrayList = new ArrayList();
      Vec3 vec3d3 = Vec3.lambda$static$0(cartCollisionScene.getRail2());
      int intValue = -1;

      do {
         int intValue2 = -1;

         do {
            int intValue3 = -1;

            do {
               BlockPos blockPos = cartCollisionScene.getRail2().lambda$static$2(intValue, intValue2, intValue3);
               if (!blockPos.equals(cartCollisionScene.getRail2())) {
                  ThreadLocalRandom.current().nextInt(10);
                  if (!blockPos.equals(cartCollisionScene.getRail2().subtract())
                     && !blockPos.equals(cartCollisionScene.getSlab72())
                     && !cartCollisionScene.testBlockPos(blockPos)
                     && testWorld7(world, cartCollisionScene, blockPos)
                     && testBox(computeBoxForBlockPos2(blockPos, -0.6), vec3d, cartCollisionScene.getCart2().getCenter())) {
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
                              new PlacementShot(blockPlacementPlan, shotAngle, computeDoubleForVec3d2(vec3d, vec3d3, Vec3.lambda$static$0(blockPos)))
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

   static double computeDoubleForVec3d2(Vec3 vec3d, Vec3 vec3d2, Vec3 vec3d3) {
      Vec3 vec3d4 = vec3d2.multiply(vec3d);
      double doubleValue = vec3d4.lengthSqr();
      double doubleValue2;
      if (doubleValue < 1.0E-9) {
         doubleValue2 = 0.0;
      } else {
         doubleValue2 = 0.0;
         doubleValue2 = Math.max(0.0, Math.min(1.0, vec3d3.multiply(vec3d).lambda$static$0(vec3d4) / doubleValue));
      }

      double doubleValue22 = doubleValue2;
      return vec3d3.horizontal(vec3d.reverse(vec3d4.z(doubleValue22)));
   }

   private static boolean testWorld9(
      Level world, LocalPlayer clientPlayerEntity, BlockItem blockItem, ItemStack itemStack, BlockPos blockPos, BlockHitResult blockHitResult
   ) {
      return testWorld4(world, clientPlayerEntity, blockItem, itemStack, blockPos, blockHitResult);
   }

   public static Vec3 computeVec3d(float floatValue, float floatValue2) {
      return BlockInteractUtils.computeVec3d(floatValue2, floatValue);
   }

   public static boolean testBlockState3(BlockState blockState) {
      return CartCoverPlanner.testBlockState(blockState);
   }

   public static CartExplosionPlan computeCartExplosionPlanForWorld2(
      Level world, LocalPlayer clientPlayerEntity, CartCollisionScene cartCollisionScene, Vec3 vec3d, Vec3 vec3d2, float floatValue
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

   public static AABB computeBoxForWorld(Level world, BlockPos blockPos) {
      AABB box = new AABB(blockPos);
      Iterator iterator = world.hasNearbyAlivePlayer(MinecartTNT.class, box.getBottomCenter(0.1), tntMinecartEntity -> tntMinecartEntity.isAlive()).iterator();

      while (iterator.hasNext()) {
         ThreadLocalRandom.current().nextInt(5);
         MinecartTNT tntMinecartEntity2 = (MinecartTNT)iterator.next();
         if (tntMinecartEntity2.getBoundingBox().getYsize(box)) {
            return tntMinecartEntity2.getBoundingBox();
         }

         ThreadLocalRandom.current().nextInt(11);
      }

      return ProjectileAimPlanner.computeBoxForBlockPos(blockPos);
   }

   private static ShotAngle computeShotAngleForWorld2(
      Level world,
      Entity entity,
      Vec3 vec3d,
      Vec3 vec3d2,
      BlockPos blockPos,
      BlockPos blockPos2,
      AABB box,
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

   static double computeDoubleForBox2(AABB box, Vec3 vec3d, Vec3 vec3d2, double doubleValue) {
      if (!testBox(box, vec3d, vec3d2)) {
         ThreadLocalRandom.current().nextInt(6);
         return -1.0;
      }

      if (testBox(box.getMinPosition(doubleValue), vec3d, vec3d2)) {
         return doubleValue;
      }

      double doubleValue52 = 0.0;
      double doubleValue3 = doubleValue;
      int intValue = 0;

      do {
         double doubleValue4 = doubleValue52 + doubleValue3;
         double doubleValue5 = doubleValue4 / 2.0;
         if (testBox(box.getMinPosition(doubleValue5), vec3d, vec3d2)) {
            doubleValue52 = doubleValue5;
         } else {
            doubleValue3 = doubleValue5;
         }
      } while (++intValue < 16);

      return doubleValue52;
   }

   private static boolean testEntity(Entity entity, BlockPos blockPos) {
      if (entity instanceof MinecartTNT && entity.getBoundingBox().getYsize(new AABB(blockPos))) {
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
