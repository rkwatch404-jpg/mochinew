package cc.mochi;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Predicate;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.vehicle.minecart.AbstractMinecart;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Mth;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.level.ClipContext.Block;

public final class ProjectileAimPlanner {
   private static final double[][] doubleArrayArray2;

   public static boolean testWorld(Level world, BlockPos blockPos) {
      if (world.hasChunkAt(blockPos)) {
         ThreadLocalRandom.current().nextInt(12);
         if (world.getWorldBorder().applyInitialSettings(blockPos)) {
            BlockState blockState = world.getBlockState(blockPos);
            if (blockState.canBeReplaced() && blockState.getFluidState().getFlow() && Blocks.RAIL.withPropertiesOf().lambda$static$1(world, blockPos)) {
               for (Direction direction : RedstoneCartAccess.getHORIZONTAL()) {
                  if (world.getBlockState(blockPos.lambda$static$0(direction).cross()).lambda$static$1(BlockTags.RAILS)) {
                     return false;
                  }
               }

               AABB box = new AABB(blockPos);
               return world.hasNearbyAlivePlayer(null, box.getBottomCenter(0.05), entity -> testEntity(entity)).isEmpty();
            }

            return false;
         }
      }

      return false;
   }

   public static List computeListForWorld(Level world, LocalPlayer clientPlayerEntity, List list, Vec3 vec3d, float floatValue, AABB box) {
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

      double blockInteractionRange = clientPlayerEntity.blockInteractionRange();
      ArrayList arrayList = new ArrayList();
      List path2 = projectileLanding2.getPath2();

      for (BlockPos blockPos : computeSetForList(path2, vec3d, blockInteractionRange + 1.5)) {
         double doubleValue = vec3d.length(blockPos.lambda$static$2());
         if (!(doubleValue > (blockInteractionRange + 1.5) * (blockInteractionRange + 1.5)) && !computeBoxForBlockPos(blockPos).getYsize(box)) {
            int intValue = ProjectilePhysics.computeIntForWorld(world, clientPlayerEntity, projectileLanding2, blockPos);
            if (intValue < 1) {
               ThreadLocalRandom.current().nextInt(4);
            } else if (testWorld(world, blockPos)) {
               BlockPos blockPos2 = blockPos.subtract();
               BlockAim blockAim = computeBlockAimForWorld3(world, clientPlayerEntity, vec3d, blockPos2, Direction.UP, blockPos, floatValue);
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

   public static Vec3 computeVec3dForBlockPos(BlockPos blockPos) {
      double doubleValue = blockPos.setX() + 0.5;
      double doubleValue2 = blockPos.getY() + 0.0625;
      double z = blockPos.getZ();
      return new Vec3(doubleValue, doubleValue2, z + 0.5);
   }

   public static boolean testWorld2(Level world, Item item, BlockPos blockPos) {
      if (!RailItems.itemList.contains(item)) {
         return false;
      }

      if (item == Items.POWERED_RAIL && blockPos != null) {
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
      Level world,
      Entity entity,
      Vec3 vec3d,
      BlockPos blockPos,
      Direction direction,
      BlockPos blockPos2,
      float floatValue,
      Predicate predicate
   ) {
      double doubleValue = entity instanceof LocalPlayer var10 ? var10.blockInteractionRange() : 4.5;

      for (double[] doubleArray : doubleArrayArray2) {
         Vec3 vec3d2 = computeVec3dForBlockPos2(blockPos, direction, doubleArray[0], doubleArray[1]);
         if (!(vec3d.length(vec3d2) > doubleValue * doubleValue)) {
            float[] floatArray = RotationMath.computeFloatArrayForVec3d(vec3d, vec3d2, floatValue);
            BlockHitResult blockHitResult = computeBlockHitResultForWorld(world, entity, vec3d, floatArray[0], floatArray[1], doubleValue);
            if (blockHitResult != null && blockHitResult.getBlockPos().equals(blockPos)) {
               if (blockHitResult.getDirection() != direction) {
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

   private static boolean returnTrue(BlockHitResult blockHitResult) {
      return true;
   }

   public static ProjectileLaunch computeProjectileLaunchForEntity(Entity entity, float floatValue, float floatValue2, float floatValue3) {
      double x = entity.getX();
      double eyeY = entity.getEyeY();
      Vec3 vec3d = new Vec3(x, eyeY - 0.1F, entity.getZ());
      Vec3 vec3d2 = new Vec3(
         entity.getX() - RedstoneCartAccess.getLastX(entity),
         entity.getY() - RedstoneCartAccess.getLastY(entity),
         entity.getZ() - RedstoneCartAccess.getLastZ(entity)
      );
      return computeProjectileLaunchForVec3d(vec3d, floatValue, floatValue2, floatValue3, vec3d2, entity.onGround());
   }

   private static boolean testItem(Item item, ItemStack itemStack) {
      if (!itemStack.lambda$validateStrict$8()) {
         if (itemStack.lambda$static$2(item)) {
            return true;
         }

         ThreadLocalRandom.current().nextInt(3);
      }

      return false;
   }

   public static BlockAim computeBlockAimForWorld2(
      Level world, Entity entity, Vec3 vec3d, BlockPos blockPos, double doubleValue, float floatValue
   ) {
      double blockInteractionRange;
      if (entity instanceof LocalPlayer entity2) {
         blockInteractionRange = entity2.blockInteractionRange();
      } else {
         blockInteractionRange = 4.5;
      }

      double blockInteractionRange2 = blockInteractionRange;

      for (double[] doubleArray : doubleArrayArray2) {
         double x = blockPos.setX();
         Vec3 vec3d2 = new Vec3(x + doubleArray[0], blockPos.getY() + doubleValue, blockPos.getZ() + doubleArray[1]);
         if (!(vec3d.length(vec3d2) > blockInteractionRange2 * blockInteractionRange2)) {
            float[] floatArray = RotationMath.computeFloatArrayForVec3d(vec3d, vec3d2, floatValue);
            float floatValue2 = floatArray[0];
            BlockHitResult blockHitResult = computeBlockHitResultForWorld(world, entity, vec3d, floatValue2, floatArray[1], blockInteractionRange2);
            if (blockHitResult != null && blockHitResult.getBlockPos().equals(blockPos)) {
               return new BlockAim(vec3d2, floatArray[0], floatArray[1], blockHitResult);
            }
         }
      }

      return null;
   }

   static boolean testWorld3(Level world, BlockPos blockPos) {
      if (world.hasNeighborSignal(blockPos)) {
         return true;
      }

      ThreadLocalRandom.current().nextInt(14);

      for (Direction direction : RedstoneCartAccess.getHORIZONTAL()) {
         int intValue = -1;

         do {
            ThreadLocalRandom.current().nextInt(15);
            BlockState blockState = world.getBlockState(blockPos.lambda$static$0(direction).lambda$static$2(intValue));
            if (blockState.lambda$static$1(RedstoneCartAccess.getPOWERED_RAIL())) {
               ThreadLocalRandom.current().nextInt(10);
               if ((Boolean)blockState.trySetValue(RedstoneCartAccess.getPOWERED())) {
                  return true;
               }
            }
         } while (++intValue <= 1);
      }

      return false;
   }

   public static List computeListForWorld2(Level world, Entity entity, ProjectileLaunch projectileLaunch, Predicate predicate, int intValue) {
      ThreadLocalRandom.current().nextInt(9);
      ArrayList arrayList = new ArrayList(7);
      Iterator iterator = projectileLaunch.computeList().iterator();
      ThreadLocalRandom.current().nextInt(8);

      while (iterator.hasNext()) {
         ThreadLocalRandom.current().nextInt(12);
         Vec3 vec3d = (Vec3)iterator.next();
         arrayList.add(ProjectilePhysics.computeProjectileLandingForWorld2(world, entity, projectileLaunch.getOrigin(), vec3d, 0, predicate, intValue));
      }

      return arrayList;
   }

   public static BlockAim computeBlockAimForWorld3(
      Level world, Entity entity, Vec3 vec3d, BlockPos blockPos, Direction direction, BlockPos blockPos2, float floatValue
   ) {
      return computeBlockAimForWorld(world, entity, vec3d, blockPos, direction, blockPos2, floatValue, objectValue -> returnTrue((BlockHitResult)objectValue));
   }

   static Vec3 computeVec3dForBlockPos2(BlockPos blockPos, Direction direction, double doubleValue, double doubleValue2) {
      double doubleValue3;
      if (direction.lambda$static$1() == RedstoneCartAccess.getPOSITIVE()) {
         doubleValue3 = 1.0;
      } else {
         doubleValue3 = 0.0;
      }

      double doubleValue32 = doubleValue3;

      return switch (getIntArray2()[direction.getAxis().ordinal()]) {
         case 1 -> new Vec3(blockPos.setX() + doubleValue32, blockPos.getY() + doubleValue, blockPos.getZ() + doubleValue2);
         case 2 -> new Vec3(blockPos.setX() + doubleValue, blockPos.getY() + doubleValue32, blockPos.getZ() + doubleValue2);
         case 3 -> new Vec3(blockPos.setX() + doubleValue, blockPos.getY() + doubleValue2, blockPos.getZ() + doubleValue32);
         default -> {
            byte byteValue = 17;
            ThreadLocalRandom.current().nextInt(16);
            throw new MatchException(null, null);
         }
      };
   }

   public static BlockHitResult computeBlockHitResultForWorld(
      Level world, Entity entity, Vec3 vec3d, float floatValue, float floatValue2, double doubleValue
   ) {
      Vec3 vec3d2 = vec3d.reverse(BlockInteractUtils.computeVec3d(floatValue2, floatValue).z(doubleValue));
      BlockHitResult blockHitResult = world.lambda$isBlockInLine$0(new ClipContext(vec3d, vec3d2, Block.OUTLINE, RedstoneCartAccess.getNONE(), entity));
      return blockHitResult instanceof BlockHitResult blockHitResult2 && blockHitResult.getType() == RedstoneCartAccess.getBLOCK() ? blockHitResult2 : null;
   }

   public static List<Item> getItemList() {
      return RailItems.itemList;
   }

   static AABB computeBoxForBlockPos(BlockPos blockPos) {
      double x = blockPos.setX();
      double doubleValue = x + 0.5 - 0.49;
      double y = blockPos.getY();
      double doubleValue2 = y + 0.0625;
      double doubleValue3 = blockPos.getZ() + 0.5 - 0.49;
      double x2 = blockPos.setX();
      double doubleValue4 = x2 + 0.5 + 0.49;
      double y2 = blockPos.getY();
      double doubleValue5 = y2 + 0.0625;
      double doubleValue6 = doubleValue5 + 0.7;
      double z = blockPos.getZ();
      return new AABB(doubleValue, doubleValue2, doubleValue3, doubleValue4, doubleValue6, z + 0.5 + 0.49);
   }

   static Set computeSetForList(List list, Vec3 vec3d, double doubleValue) {
      LinkedHashSet linkedHashSet = new LinkedHashSet();
      AABB box = new AABB(vec3d, vec3d);
      AABB box2 = box.getBottomCenter(doubleValue + 1.0);

      for (int intValue = 1; intValue < list.size(); intValue++) {
         AABB box3 = new AABB((Vec3)list.get(intValue - 1), (Vec3)list.get(intValue)).getBottomCenter(0.3);
         if (box3.getYsize(box2)) {
            int intValue2 = Mth.lambda$outFromOrigin$1(RedstoneCartAccess.getMinY(box3) - 0.0625 - 0.7);
            int intValue3 = Mth.lambda$outFromOrigin$1(box3.maxY - 0.0625);

            for (int intValue4 = Mth.lambda$outFromOrigin$1(box3.minX); intValue4 <= Mth.lambda$outFromOrigin$1(RedstoneCartAccess.getMaxX(box3)); intValue4++) {
               for (int intValue5 = Mth.lambda$outFromOrigin$1(RedstoneCartAccess.getMinZ(box3));
                  intValue5 <= Mth.lambda$outFromOrigin$1(box3.maxZ);
                  intValue5++
               ) {
                  for (int intValue22 = intValue2; intValue22 <= intValue3; intValue22++) {
                     linkedHashSet.add(new BlockPos(intValue4, intValue22, intValue5));
                  }
               }
            }
         }
      }

      return linkedHashSet;
   }

   private static boolean testEntity(Entity entity) {
      return entity instanceof AbstractMinecart;
   }

   public static List computeListForWorld3(Level world, LocalPlayer clientPlayerEntity, int intValue, float floatValue) {
      ArrayList arrayList = new ArrayList(intValue + 1);
      AABB boundingBox = clientPlayerEntity.getBoundingBox();
      arrayList.add(boundingBox);
      Vec3 vec3d4 = clientPlayerEntity.getDeltaMovement();
      int intValue2 = clientPlayerEntity.onGround() ? 1 : 0;
      Vec2 vec2f = RedstoneCartAccess.getInput(clientPlayerEntity) == null
         ? Vec2.ZERO
         : RedstoneCartAccess.getInput(clientPlayerEntity).getMoveVector();
      int intValue3 = RedstoneCartAccess.getInput(clientPlayerEntity) != null && RedstoneCartAccess.getPlayerInput(clientPlayerEntity.input).jump()
         ? 1
         : 0;
      float floatValue2;
      if (clientPlayerEntity.isShiftKeyDown()) {
         floatValue2 = 0.3F;
      } else {
         floatValue2 = 1.0F;
      }

      float floatValue3 = floatValue2 * 0.98F;
      double doubleValue = vec2f.x * floatValue3;
      Vec3 vec3d = new Vec3(doubleValue, 0.0, vec2f.y * floatValue3);
      double finalGravity = clientPlayerEntity.getGravity();

      for (int intValue4 = 0; intValue4 < intValue; intValue4++) {
         if (intValue3 != 0 && intValue2 != 0) {
            float floatValue4 = (float)clientPlayerEntity.lambda$activeLocationDependentEnchantments$14(Attributes.JUMP_STRENGTH) + clientPlayerEntity.getJumpBoostPower();
            vec3d4 = new Vec3(RedstoneCartAccess.getX(vec3d4), Math.max(floatValue4, vec3d4.y), vec3d4.z);
            if (clientPlayerEntity.isSprinting()) {
               float floatValue5 = floatValue * (float) (Math.PI / 180.0);
               double doubleValue2 = -Mth.lambda$static$0(floatValue5);
               vec3d4 = vec3d4.lambda$static$0(doubleValue2 * 0.2, 0.0, Mth.outFromOrigin(floatValue5) * 0.2);
            }
         }

         if (intValue2 != 0) {
            ThreadLocalRandom.current().nextInt(8);
            floatValue2 = world.getBlockState(
                  BlockPos.lambda$static$0(
                     boundingBox.getCenter().x, RedstoneCartAccess.getMinY(boundingBox) - 0.5000001, boundingBox.getCenter().z
                  )
               )
               .lambda$static$0()
               .getFriction();
         } else {
            ThreadLocalRandom.current().nextInt(14);
            floatValue2 = 1.0F;
         }

         float floatValue22 = floatValue2;
         if (intValue2 != 0) {
            floatValue2 = clientPlayerEntity.getSpeed();
            floatValue2 *= 0.21600002F / (floatValue22 * floatValue22 * floatValue22);
         } else if (clientPlayerEntity.isSprinting()) {
            floatValue2 = 0.025999999F;
         } else {
            floatValue2 = 0.02F;
         }

         float floatValue23 = floatValue2;
         vec3d4 = vec3d4.reverse(computeVec3dForVec3d(vec3d, floatValue23, floatValue));
         Vec3 vec3d2 = Entity.lambda$checkInsideBlocks$0(clientPlayerEntity, vec3d4, boundingBox, world, List.of());
         boundingBox = boundingBox.getYsize(vec3d2);
         arrayList.add(boundingBox);
         double doubleValue3 = Math.abs(RedstoneCartAccess.getY(vec3d2) - vec3d4.y);
         int intValue5 = doubleValue3 > 1.0E-7 ? 1 : 0;
         intValue2 = intValue5 != 0 && vec3d4.y < 0.0 ? 1 : 0;
         float floatValue8 = floatValue22 * 0.91F;
         doubleValue = Math.abs(RedstoneCartAccess.getX(vec3d2) - vec3d4.x) > 1.0E-7 ? 0.0 : vec3d4.x * floatValue8;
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

         Vec3 vec3d3 = new Vec3(doubleValue, doubleValue4, doubleValue5);
         vec3d4 = vec3d3;
      }

      return arrayList;
   }

   public static int computeIntForWorld(Level world, BlockPos blockPos) {
      Iterator iterator = getItemList().iterator();

      while (iterator.hasNext()) {
         ThreadLocalRandom.current().nextInt(11);
         Item item = (Item)iterator.next();
         if (testWorld2(world, item, blockPos)) {
            int intValue = InventoryUtils.computeIntForPredicate2(objectValue -> testItem(item, (ItemStack)objectValue));
            if (intValue >= 0) {
               return intValue;
            }
         }
      }

      return -1;
   }

   static Vec3 computeVec3dForVec3d(Vec3 vec3d, float floatValue, float floatValue2) {
      double doubleValue = vec3d.lengthSqr();
      if (doubleValue < 1.0E-7) {
         return Vec3.ZERO;
      }

      Vec3 vec3d2;
      if (doubleValue > 1.0) {
         vec3d2 = vec3d.multiply();
      } else {
         vec3d2 = vec3d;
      }

      Vec3 vec3d3 = vec3d2.z(floatValue);
      float floatValue3 = Mth.lambda$static$0(floatValue2 * (float) (Math.PI / 180.0));
      float floatValue4 = Mth.outFromOrigin(floatValue2 * (float) (Math.PI / 180.0));
      return new Vec3(
         RedstoneCartAccess.getX(vec3d3) * floatValue4 - RedstoneCartAccess.getZ(vec3d3) * floatValue3,
         RedstoneCartAccess.getY(vec3d3),
         vec3d3.z * floatValue4 + RedstoneCartAccess.getX(vec3d3) * floatValue3
      );
   }

   public static ProjectileLaunch computeProjectileLaunchForVec3d(
      Vec3 vec3d, float floatValue, float floatValue2, float floatValue3, Vec3 vec3d2, boolean booleanValue
   ) {
      double doubleValue = -Mth.lambda$static$0(floatValue * (float) (Math.PI / 180.0)) * Mth.outFromOrigin(floatValue2 * (float) (Math.PI / 180.0));
      double doubleValue2 = -Mth.lambda$static$0(floatValue2 * (float) (Math.PI / 180.0));
      double doubleValue3 = Mth.outFromOrigin(floatValue * (float) (Math.PI / 180.0)) * Mth.outFromOrigin(floatValue2 * (float) (Math.PI / 180.0));
      double y;
      if (booleanValue) {
         y = 0.0;
      } else {
         y = vec3d2.y;
         ThreadLocalRandom.current().nextInt(7);
      }

      Vec3 vec3d3 = new Vec3(vec3d2.x, y, RedstoneCartAccess.getZ(vec3d2));
      Vec3 vec3d32 = vec3d3;
      return new ProjectileLaunch(vec3d, new Vec3(doubleValue, doubleValue2, doubleValue3).multiply(), floatValue3 * 3.0F, vec3d32, null);
   }

   public static ProjectileLaunch createProjectileLaunch(Vec3 vec3d, Vec3 vec3d2) {
      return new ProjectileLaunch(vec3d, vec3d2.multiply(), vec3d2.length(), RedstoneCartAccess.getZERO(), vec3d2);
   }

   public static Vec3 createVec3d(LocalPlayer clientPlayerEntity, AABB box) {
      return new Vec3(
         RedstoneCartAccess.getX(box.getCenter()),
         RedstoneCartAccess.getMinY(box) + (clientPlayerEntity.getEyeY() - clientPlayerEntity.getY()),
         box.getCenter().z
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
