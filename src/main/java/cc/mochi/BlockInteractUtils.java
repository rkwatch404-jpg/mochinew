package cc.mochi;

import java.util.concurrent.ThreadLocalRandom;
import java.util.function.BiFunction;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.ClipContext.Block;

public final class BlockInteractUtils implements MinecraftAccess {
   public static boolean testWorld(Level world, LocalPlayer clientPlayerEntity, BlockHitResult blockHitResult, Vec3 vec3d) {
      if (world != null) {
         ThreadLocalRandom.current().nextInt(6);
         if (clientPlayerEntity != null) {
            return testBlockHitResult2(
               blockHitResult,
               vec3d,
               clientPlayerEntity.blockInteractionRange(),
               (objectValue, objectValue2) -> raycast(world, clientPlayerEntity, (Vec3)objectValue, (Vec3)objectValue2)
            );
         }
      }

      return false;
   }

   public static BlockPos computeBlockPosForBlockHitResult(BlockHitResult blockHitResult) {
      if (blockHitResult != null && MinecraftClientAccess4.getWorld(mc) != null) {
         BlockState blockState = mc.level.getBlockState(blockHitResult.getBlockPos());
         byte byteValue;
         if (!blockState.canBeReplaced() && !blockState.lambda$static$1(MinecraftClientAccess4.getFIRE()) && !blockState.lambda$static$1(Blocks.SOUL_FIRE)) {
            byteValue = 0;
         } else {
            byteValue = 1;
         }

         byte byteValue2 = byteValue;
         return byteValue2 != 0 ? blockHitResult.getBlockPos() : blockHitResult.getBlockPos().lambda$static$0(blockHitResult.getDirection());
      } else {
         return null;
      }
   }

   public static BlockPos computeBlockPos() {
      BlockHitResult blockHitResult = computeBlockHitResult2();
      return blockHitResult != null && blockHitResult.getType() == MinecraftClientAccess4.getBLOCK()
         ? computeBlockPosForBlockHitResult(blockHitResult)
         : null;
   }

   public static HitResult computeHitResult(float floatValue, float floatValue2, double doubleValue) {
      if (mc.player != null && mc.level != null) {
         Vec3 eyePos = MinecraftClientAccess4.getPlayer(mc).getEyePosition();
         Vec3 vec3d = computeVec3d(floatValue2, floatValue);
         double blockInteractionRange = mc.player.blockInteractionRange();
         Vec3 vec3d2 = eyePos.reverse(vec3d.z(blockInteractionRange));
         BlockHitResult blockHitResult = MinecraftClientAccess4.getWorld(mc)
            .lambda$isBlockInLine$0(new ClipContext(eyePos, vec3d2, MinecraftClientAccess4.getOUTLINE(), MinecraftClientAccess4.getNONE(), mc.player));
         Vec3 vec3d3 = eyePos.reverse(vec3d.z(doubleValue));
         AABB box = new AABB(eyePos, vec3d3).getBottomCenter(1.0);
         EntityHitResult entityCollision = ProjectileUtil.getMobArrow(
            MinecraftClientAccess4.getWorld(mc), mc.player, eyePos, vec3d3, box, entity -> testEntity(entity), 0.3F
         );
         if (entityCollision != null) {
            double doubleValue2;
            if (blockHitResult != null) {
               doubleValue2 = eyePos.length(blockHitResult.getLocation());
            } else {
               doubleValue2 = Double.MAX_VALUE;
            }

            double doubleValue22 = doubleValue2;
            double doubleValue4 = eyePos.length(entityCollision.getLocation());
            if (doubleValue4 < doubleValue22) {
               return entityCollision;
            }
         }

         return blockHitResult;
      } else {
         return null;
      }
   }

   public static HitResult computeHitResult2() {
      if (mc.player != null && mc.level != null) {
         LocalPlayer player4 = MinecraftClientAccess4.getPlayer(mc);
         return player4.lambda$updateAutoJump$0(1.0F, mc.player);
      } else {
         return null;
      }
   }

   public static BlockHitResult computeBlockHitResult(float floatValue, float floatValue2) {
      if (MinecraftClientAccess4.getPlayer(mc) != null && MinecraftClientAccess4.getWorld(mc) != null) {
         ThreadLocalRandom.current().nextInt(15);
         Vec3 eyePos = mc.player.getEyePosition();
         Vec3 vec3d = computeVec3d(floatValue2, floatValue);
         double blockInteractionRange = MinecraftClientAccess4.getPlayer(mc).blockInteractionRange();
         return MinecraftClientAccess4.getWorld(mc)
            .lambda$isBlockInLine$0(
               new ClipContext(
                  eyePos,
                  eyePos.reverse(vec3d.z(blockInteractionRange)),
                  MinecraftClientAccess4.getOUTLINE(),
                  MinecraftClientAccess4.getNONE(),
                  MinecraftClientAccess4.getPlayer(mc)
               )
            );
      } else {
         return null;
      }
   }

   public static BlockHitResult computeBlockHitResult2() {
      if (MinecraftClientAccess4.getPlayer(mc) != null && mc.level != null) {
         Vec3 eyePos = MinecraftClientAccess4.getPlayer(mc).getEyePosition();
         Vec3 rotationVec = mc.player.getRandomZ(1.0F);
         double blockInteractionRange = mc.player.blockInteractionRange();
         return MinecraftClientAccess4.getWorld(mc)
            .lambda$isBlockInLine$0(
               new ClipContext(
                  eyePos,
                  eyePos.reverse(rotationVec.z(blockInteractionRange)),
                  Block.OUTLINE,
                  Fluid.NONE,
                  MinecraftClientAccess4.getPlayer(mc)
               )
            );
      } else {
         return null;
      }
   }

   public static BlockHitResult computeBlockHitResult3() {
      if (mc.player != null && MinecraftClientAccess4.getWorld(mc) != null) {
         Vec3 eyePos = mc.player.getEyePosition();
         Vec3 vec3d = eyePos.reverse(MinecraftClientAccess4.getPlayer(mc).getRandomZ(1.0F).z(mc.player.blockInteractionRange()));
         BlockHitResult blockHitResult = mc.level
            .lambda$isBlockInLine$0(new ClipContext(eyePos, vec3d, MinecraftClientAccess4.getOUTLINE(), MinecraftClientAccess4.getSOURCE_ONLY(), mc.player));
         return blockHitResult.getType() == MinecraftClientAccess4.getBLOCK() && blockHitResult instanceof BlockHitResult ? blockHitResult : null;
      } else {
         return null;
      }
   }

   private static boolean testEntity(Entity entity) {
      if (!entity.isSpectator() && entity != mc.player && entity.isPickable()) {
         ThreadLocalRandom.current().nextInt(13);
         return true;
      } else {
         return false;
      }
   }

   public static boolean testBlockHitResult(BlockHitResult blockHitResult, Vec3 vec3d) {
      return testWorld(mc.level, mc.player, blockHitResult, vec3d);
   }

   private static BlockHitResult raycast(Level world, LocalPlayer clientPlayerEntity, Vec3 vec3d, Vec3 vec3d2) {
      return world.lambda$isBlockInLine$0(new ClipContext(vec3d, vec3d2, Block.OUTLINE, MinecraftClientAccess4.getNONE(), clientPlayerEntity));
   }

   static boolean testBlockHitResult2(BlockHitResult blockHitResult, Vec3 vec3d, double doubleValue, BiFunction biFunction) {
      if (blockHitResult != null
         && blockHitResult.getType() == Type.BLOCK
         && testVec3d(vec3d)
         && testVec3d(blockHitResult.getLocation())
         && Double.isFinite(doubleValue)
         && !(doubleValue <= 0.0)
         && biFunction != null) {
         Vec3 vec3d2 = blockHitResult.getLocation().multiply(vec3d);
         double doubleValue2 = vec3d2.length();
         if (Double.isFinite(doubleValue2) && !(doubleValue2 < 1.0E-7) && !(doubleValue2 > doubleValue)) {
            Vec3 vec3d3 = blockHitResult.getLocation().reverse(vec3d2.z(1.0E-4 / doubleValue2));
            BlockHitResult blockHitResult2 = (BlockHitResult)biFunction.apply(vec3d, vec3d3);
            return blockHitResult2 != null
               && blockHitResult2.getType() == MinecraftClientAccess4.getBLOCK()
               && blockHitResult2.getBlockPos().equals(blockHitResult.getBlockPos())
               && blockHitResult2.getDirection() == blockHitResult.getDirection();
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static BlockPos computeBlockPos2() {
      BlockHitResult blockHitResult = computeBlockHitResult2();
      return blockHitResult != null && blockHitResult.getType() == Type.BLOCK ? blockHitResult.getBlockPos() : null;
   }

   public static BlockHitResult computeBlockHitResultForBlockPos(BlockPos blockPos) {
      BlockHitResult blockHitResult = computeBlockHitResult3();
      return blockHitResult != null && blockHitResult.getBlockPos().equals(blockPos) ? blockHitResult : null;
   }

   public static BlockHitResult computeBlockHitResultForBlockPos2(BlockPos blockPos) {
      BlockHitResult blockHitResult = computeBlockHitResult2();
      return blockHitResult != null
            && blockHitResult.getType() == MinecraftClientAccess4.getBLOCK()
            && blockPos.equals(computeBlockPosForBlockHitResult(blockHitResult))
         ? blockHitResult
         : null;
   }

   public static HitResult computeHitResult3(float floatValue, float floatValue2) {
      double entityInteractionRange;
      if (MinecraftClientAccess4.getPlayer(mc) != null) {
         entityInteractionRange = MinecraftClientAccess4.getPlayer(mc).entityInteractionRange();
      } else {
         entityInteractionRange = 3.0;
         ThreadLocalRandom.current().nextInt(7);
      }

      double entityInteractionRange2 = entityInteractionRange;
      return computeHitResult(floatValue, floatValue2, entityInteractionRange2);
   }

   public static Vec3 computeVec3d(float floatValue, float floatValue2) {
      float floatValue3 = floatValue * (float) (Math.PI / 180.0);
      float floatValue4 = -floatValue2 * (float) (Math.PI / 180.0);
      float floatValue5 = (float)Math.cos(floatValue4);
      float floatValue6 = (float)Math.sin(floatValue4);
      float floatValue7 = (float)Math.cos(floatValue3);
      float floatValue8 = (float)Math.sin(floatValue3);
      return new Vec3(floatValue6 * floatValue7, -floatValue8, floatValue5 * floatValue7);
   }

   private BlockInteractUtils() {
   }

   public static BlockHitResult computeBlockHitResultForBlockPos3(BlockPos blockPos) {
      BlockHitResult blockHitResult = computeBlockHitResult2();
      if (blockHitResult != null) {
         ThreadLocalRandom.current().nextInt(9);
         if (blockHitResult.getType() == MinecraftClientAccess4.getBLOCK() && blockHitResult.getBlockPos().equals(blockPos)) {
            return blockHitResult;
         }
      }

      return null;
   }

   private static boolean testVec3d(Vec3 vec3d) {
      return vec3d != null
         && Double.isFinite(MinecraftClientAccess4.getX(vec3d))
         && Double.isFinite(MinecraftClientAccess4.getY(vec3d))
         && Double.isFinite(vec3d.z);
   }
}
