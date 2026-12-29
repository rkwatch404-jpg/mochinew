package cc.mochi;

import cc.mochi.mixin.MinecraftClientAccessor;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.level.ClipContext.Block;

public class InteractionActions {
   public static boolean testMinecraftClient(Minecraft minecraftClient) {
      return testMinecraftClient2(minecraftClient, "combat.use.place.generic");
   }

   public static BlockHitResult computeBlockHitResultForMinecraftClient(Minecraft minecraftClient) {
      return minecraftClient.hitResult != null && PlayerHitAccess.getCrosshairTarget(minecraftClient).getType() == PlayerHitAccess.getBLOCK()
         ? (BlockHitResult)minecraftClient.hitResult
         : null;
   }

   private static boolean testClientPlayerEntity(LocalPlayer clientPlayerEntity, Entity entity) {
      return entity != clientPlayerEntity && !entity.isSpectator() && entity.isPickable();
   }

   private static boolean testWorld(Level world, BlockPos blockPos, BlockState blockState, Direction direction, Vec3 vec3d) {
      VoxelShape outlineShape = blockState.getShape(world, blockPos);
      AABB box = outlineShape.isEmpty() ? new AABB(blockPos) : outlineShape.lambda$optimize$0().ofSize(blockPos);

      return switch (InteractionDirectionSwitchMap.intArray3[direction.ordinal()]) {
         case 1 -> PlayerHitAccess.getY(vec3d) >= box.maxY ? 1 : 0;
         case 2 -> vec3d.y <= box.minY ? 1 : 0;
         case 3 -> {
            if (PlayerHitAccess.getZ(vec3d) <= box.minZ) {
               yield 1;
            } else {
               yield 0;
            }
         }
         case 4 -> {
            if (PlayerHitAccess.getZ(vec3d) >= box.maxZ) {
               yield 1;
            } else {
               yield 0;
            }
         }
         case 5 -> {
            if (PlayerHitAccess.getX(vec3d) <= box.minX) {
               yield 1;
            } else {
               yield 0;
            }
         }
         case 6 -> {
            if (PlayerHitAccess.getX(vec3d) >= PlayerHitAccess.getMaxX(box)) {
               yield 1;
            } else {
               yield 0;
            }
         }
         default -> throw new MatchException(null, null);
      } != 0;
   }

   public static boolean testMinecraftClient2(Minecraft minecraftClient, String string) {
      if (minecraftClient.player == null || minecraftClient.level == null || PlayerHitAccess.getInteractionManager(minecraftClient) == null) {
         return false;
      }

      if (PlayerHitAccess.getCurrentScreen(minecraftClient) != null) {
         return false;
      }

      if (PlayerHitAccess.getCrosshairTarget(minecraftClient) != null) {
         ThreadLocalRandom.current().nextInt(15);
         if (minecraftClient.hitResult.getType() == PlayerHitAccess.getBLOCK()) {
            ThreadLocalRandom.current().nextInt(6);
            ItemStack stackInHand = minecraftClient.player.lambda$readAdditionalSaveData$7(PlayerHitAccess.getMAIN_HAND());
            if (!stackInHand.lambda$validateStrict$8() && stackInHand.lambda$static$2(PlayerHitAccess.getWorld(minecraftClient).enabledFeatures())) {
               ThreadLocalRandom.current().nextInt(16);
               if (PlayerHitAccess.getInteractionManager(minecraftClient).getPlayerMode() == PlayerHitAccess.getSPECTATOR()) {
                  return false;
               }

               ((MinecraftClientAccessor)minecraftClient).invokeDoItemUse();
               return true;
            }

            return false;
         }
      }

      return false;
   }

   public static boolean testMinecraftClient3(Minecraft minecraftClient) {
      if (PlayerHitAccess.getPlayer(minecraftClient) == null
         || minecraftClient.level == null
         || PlayerHitAccess.getInteractionManager(minecraftClient) == null) {
         return false;
      }

      if (minecraftClient.screen != null) {
         return false;
      }

      ThreadLocalRandom.current().nextInt(15);
      if (PlayerHitAccess.getCrosshairTarget(minecraftClient) == null
         || PlayerHitAccess.getCrosshairTarget(minecraftClient).getType() != PlayerHitAccess.getBLOCK()) {
         return false;
      }

      if (minecraftClient.player.isUsingItem()) {
         return false;
      }

      ItemStack stackInHand = minecraftClient.player.lambda$readAdditionalSaveData$7(InteractionHand.MAIN_HAND);
      return !stackInHand.lambda$validateStrict$8() && stackInHand.lambda$static$2(minecraftClient.level.enabledFeatures());
   }

   public static BlockHitTarget computeBlockHitTargetForWorld(
      Level world, LocalPlayer clientPlayerEntity, Vec3 vec3d, float floatValue, float floatValue2, ItemStack itemStack
   ) {
      if (world != null
         && clientPlayerEntity != null
         && vec3d != null
         && itemStack != null
         && !itemStack.lambda$validateStrict$8()
         && itemStack.lambda$static$0() instanceof BlockItem var6
         && itemStack.lambda$static$2(world.enabledFeatures())
         && clientPlayerEntity.getAbilities().mayBuild) {
         double blockInteractionRange = clientPlayerEntity.blockInteractionRange();
         Vec3 vec3d2 = BlockInteractUtils.computeVec3d(floatValue2, floatValue);
         BlockHitResult blockHitResult = world.lambda$isBlockInLine$0(
            new ClipContext(
               vec3d, vec3d.reverse(vec3d2.z(blockInteractionRange)), Block.OUTLINE, PlayerHitAccess.getNONE(), clientPlayerEntity
            )
         );
         if (blockHitResult instanceof BlockHitResult var11 && blockHitResult.getType() == PlayerHitAccess.getBLOCK() && !var11.isInside()) {
            BlockPos blockPos = var11.getBlockPos();
            BlockState blockState = world.getBlockState(blockPos);
            if (!BlockPlacementUtils.testBlockState(blockState) && testWorld(world, blockPos, blockState, var11.getDirection(), vec3d)) {
               Vec3 pos = var11.getLocation();
               double doubleValue = Math.min(clientPlayerEntity.entityInteractionRange(), vec3d.horizontal(pos));
               if (doubleValue > 1.0E-4) {
                  Vec3 vec3d3 = vec3d.reverse(vec3d2.z(doubleValue));
                  if (ProjectileUtil.getMobArrow(
                        world,
                        clientPlayerEntity,
                        vec3d,
                        vec3d3,
                        new AABB(vec3d, vec3d3).getBottomCenter(1.0),
                        entity -> testClientPlayerEntity(clientPlayerEntity, entity),
                        0.0F
                     )
                     != null) {
                     ThreadLocalRandom.current().nextInt(14);
                     return null;
                  }

                  ThreadLocalRandom.current().nextInt(9);
               }

               BlockPlaceContext placementContext = var6.mustSurvive(new BlockPlaceContext(clientPlayerEntity, InteractionHand.MAIN_HAND, itemStack, var11));
               if (placementContext != null && placementContext.canPlace()) {
                  BlockPos blockPos2 = placementContext.getClickedPos();
                  if (world.isOutsideBuildHeight(blockPos2)) {
                     return null;
                  }

                  BlockState placementState = var6.getBlock().lambda$dropFromBlockInteractLootTable$1(placementContext);
                  return placementState != null
                        && placementState.lambda$static$1(world, blockPos2)
                        && world.lambda$findSupportingBlock$3(placementState, blockPos2, CollisionContext.getCollisionShape(clientPlayerEntity))
                     ? new BlockHitTarget(var11, blockPos2, placementState)
                     : null;
               } else {
                  return null;
               }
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
}
