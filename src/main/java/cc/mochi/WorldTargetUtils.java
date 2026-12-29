package cc.mochi;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.core.Direction.Plane;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.ClipContext.Block;

public final class WorldTargetUtils {
   private static final Minecraft minecraftClient = Minecraft.getInstance();

   public static Vec3 createVec3d(BlockPos blockPos) {
      return new Vec3(blockPos.setX() + 0.5, blockPos.getY(), blockPos.getZ() + 0.5);
   }

   public static Minecraft getMinecraftClient() {
      return minecraftClient;
   }

   private static List computeListForLivingEntity(LivingEntity livingEntity, double doubleValue) {
      ArrayList arrayList = new ArrayList();
      LinkedHashSet linkedHashSet = new LinkedHashSet();

      for (BlockPos blockPos : computeListForLivingEntity2(livingEntity, doubleValue)) {
         updateStateForList(arrayList, linkedHashSet, blockPos);
         updateStateForList(arrayList, linkedHashSet, blockPos.subtract());

         for (Direction direction : Plane.HORIZONTAL) {
            updateStateForList(arrayList, linkedHashSet, blockPos.lambda$static$0(direction));
            updateStateForList(arrayList, linkedHashSet, blockPos.lambda$static$0(direction).subtract());
         }
      }

      return arrayList;
   }

   public static boolean testBlockPos(BlockPos blockPos, double doubleValue, double doubleValue2) {
      if (getMinecraftClient().level != null && MinecraftClientAccess34.getPlayer(getMinecraftClient()) != null && blockPos != null) {
         BlockState blockState = MinecraftClientAccess34.getWorld(minecraftClient).getBlockState(blockPos);
         if (!blockState.hasPostProcess()) {
            return false;
         }

         BlockPos blockPos2 = blockPos.subtract();
         if (!testBlockPos3(blockPos2)) {
            return false;
         }

         if (blockPos.getY() >= MinecraftClientAccess34.getPlayer(getMinecraftClient()).getEyeY()) {
            return false;
         }

         double doubleValue3 = MinecraftClientAccess34.getPlayer(getMinecraftClient()).getEyePosition().horizontal(createVec3d(blockPos));
         return doubleValue3 >= doubleValue && doubleValue3 <= doubleValue2;
      } else {
         return false;
      }
   }

   public static ObstacleTarget computeObstacleTargetForLivingEntity(LivingEntity livingEntity, double doubleValue, double doubleValue2, double doubleValue3) {
      if (minecraftClient.player != null && minecraftClient.level != null && livingEntity != null) {
         Vec3 eyePos = getMinecraftClient().player.getEyePosition();
         double doubleValue4 = max(doubleValue);
         double doubleValue5 = max(Math.max(doubleValue, doubleValue2));
         List list = computeListForLivingEntity2(livingEntity, doubleValue3);

         for (int intValue = 0; intValue < list.size(); intValue++) {
            BlockPos blockPos = (BlockPos)list.get(intValue);
            if (testBlockPos(blockPos, doubleValue4, doubleValue5)) {
               Vec3 vec3d = createVec3d(blockPos);
               if (testVec3d(eyePos, vec3d)) {
                  return new ObstacleTarget(ObstacleKind.COBWEB, blockPos, vec3d, eyePos.horizontal(vec3d), intValue);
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

   public static boolean testBlockPos2(BlockPos blockPos) {
      if (getMinecraftClient().level != null && blockPos != null) {
         FluidState fluidState = getMinecraftClient().level.getFluidState(blockPos);
         return fluidState.getFlow() || !fluidState.is()
            ? false
            : fluidState.entityInside(FluidTags.WATER) || fluidState.entityInside(MinecraftClientAccess34.getLAVA());
      } else {
         return false;
      }
   }

   public static ObstacleTarget computeObstacleTargetForLivingEntity2(LivingEntity livingEntity, double doubleValue, double doubleValue2, double doubleValue3) {
      if (getMinecraftClient().player != null && MinecraftClientAccess34.getWorld(minecraftClient) != null && livingEntity != null) {
         Vec3 eyePos = MinecraftClientAccess34.getPlayer(getMinecraftClient()).getEyePosition();
         double doubleValue4 = max(doubleValue);
         double doubleValue5 = max(Math.max(doubleValue, doubleValue2));
         ObstacleTarget obstacleTarget = null;

         for (BlockPos blockPos : computeListForLivingEntity(livingEntity, doubleValue3)) {
            if (testBlockPos2(blockPos)) {
               Vec3 vec3d = Vec3.lambda$static$0(blockPos);
               double doubleValue6 = eyePos.horizontal(vec3d);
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

   private static void updateStateForList(List list, Set set, BlockPos blockPos) {
      BlockPos blockPos2 = blockPos.west();
      if (set.add(blockPos2)) {
         list.add(blockPos2);
      }
   }

   private static boolean testVec3d(Vec3 vec3d, Vec3 vec3d2) {
      if (MinecraftClientAccess34.getWorld(minecraftClient) != null && MinecraftClientAccess34.getPlayer(minecraftClient) != null) {
         BlockHitResult blockHitResult = MinecraftClientAccess34.getWorld(minecraftClient)
            .lambda$isBlockInLine$0(new ClipContext(vec3d, vec3d2, Block.OUTLINE, Fluid.NONE, MinecraftClientAccess34.getPlayer(getMinecraftClient())));
         if (blockHitResult != null && blockHitResult.getType() == Type.BLOCK) {
            double doubleValue = blockHitResult.getLocation().length(vec3d);
            double doubleValue2 = vec3d2.length(vec3d);
            return doubleValue >= doubleValue2 - 1.0E-4;
         } else {
            return true;
         }
      } else {
         return false;
      }
   }

   private static boolean testBlockPos3(BlockPos blockPos) {
      if (MinecraftClientAccess34.getWorld(getMinecraftClient()) == null) {
         return false;
      }

      BlockState blockState = getMinecraftClient().level.getBlockState(blockPos);
      return !blockState.hasPostProcess() && blockState.getFluidState().getFlow()
         ? !blockState.getCollisionShape(MinecraftClientAccess34.getWorld(minecraftClient), blockPos).isEmpty()
            || blockState.lambda$static$1(MinecraftClientAccess34.getCOBWEB())
         : false;
   }

   private WorldTargetUtils() {
   }

   public static List computeListForLivingEntity2(LivingEntity livingEntity, double doubleValue) {
      ArrayList arrayList = new ArrayList();
      LinkedHashSet linkedHashSet = new LinkedHashSet();
      if (livingEntity == null) {
         return arrayList;
      }

      Vec3 entityPos = livingEntity.position();
      updateStateForList2(arrayList, linkedHashSet, entityPos);
      double doubleValue2 = Math.min(Math.max(0.0, doubleValue), 0.6);

      for (double doubleValue3 = 0.05; doubleValue3 <= doubleValue2 + 1.0E-6; doubleValue3 += 0.05) {
         Vec3 vec3d = EntityMotionTracker.computeVec3dForLivingEntity2(livingEntity, doubleValue3);
         updateStateForList2(arrayList, linkedHashSet, entityPos.reverse(vec3d));
      }

      return arrayList;
   }

   private static void updateStateForList2(List list, Set set, Vec3 vec3d) {
      updateStateForList(list, set, BlockPos.lambda$static$0(vec3d.x, vec3d.y, vec3d.z));
   }
}
