package cc.mochi;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.BiFunction;
import java.util.function.Predicate;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.arrow.Arrow;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.level.Level;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraft.world.level.ClipContext.Block;

public final class ProjectilePhysics {
   static int computeIntForList(List list, BlockPos blockPos, double doubleValue, double doubleValue2) {
      return computeIntForList3(list, blockPos, doubleValue, doubleValue2, 0);
   }

   private static Vec3 computeVec3dForWorld(Level world, Entity entity, Vec3 vec3d, Vec3 vec3d2) {
      BlockHitResult collisionsIncludingWorldBorder = world.lambda$getBlockCollisionsFromContext$1(new ClipContext(vec3d, vec3d2, Block.COLLIDER, EntityTypeAccess.getNONE(), entity));
      return collisionsIncludingWorldBorder.getType() == Type.BLOCK ? collisionsIncludingWorldBorder.getLocation() : vec3d2;
   }

   public static Vec3 computeVec3dForVec3d(Vec3 vec3d) {
      Vec3 vec3d2 = vec3d.z(0.99F);
      return vec3d2.lambda$static$0(0.0, -0.05, 0.0);
   }

   public static ProjectileLanding computeProjectileLandingForWorld(Level world, Entity entity, Vec3 vec3d, Vec3 vec3d2, int intValue) {
      return computeProjectileLandingForWorld3(world, entity, vec3d, vec3d2, intValue, objectValue -> returnFalse((Entity)objectValue));
   }

   private ProjectilePhysics() {
   }

   private static Vec3 computeVec3dForVec3d2(Vec3 vec3d, Vec3 vec3d2) {
      return vec3d2;
   }

   static int computeIntForList2(List list, BlockPos blockPos, double doubleValue, double doubleValue2, int intValue, BiFunction biFunction) {
      double doubleValue3 = doubleValue / 2.0;
      double y = blockPos.getY();
      double doubleValue4 = y + 0.0625;
      double doubleValue5 = blockPos.setX() + 0.5 - doubleValue3;
      double z = blockPos.getZ();
      z = z + 0.5 - doubleValue3;
      double x = blockPos.setX();
      AABB box = new AABB(
         doubleValue5, doubleValue4, z, x + 0.5 + doubleValue3, doubleValue4 + doubleValue2, blockPos.getZ() + 0.5 + doubleValue3
      );

      for (int intValue2 = 1; intValue2 < list.size(); intValue2++) {
         Vec3 vec3d = (Vec3)list.get(intValue2 - 1);
         Vec3 vec3d2 = (Vec3)list.get(intValue2);
         int intValue3 = intValue + intValue2;
         int intValue4 = intValue3 - 1;
         float floatValue = intValue4 - 2;
         float floatValue2 = Math.max(0.0F, Math.min(0.3F, floatValue / 20.0F));
         if (box.clip(vec3d, vec3d2).isPresent()) {
            return intValue2;
         }

         if (!(floatValue2 <= 0.0F)) {
            Optional optional = box.getBottomCenter(floatValue2).clip(vec3d, vec3d2);
            if (optional.isPresent()
               && box.clip((Vec3)optional.get(), (Vec3)biFunction.apply((Vec3)optional.get(), box.getCenter())).isPresent()) {
               return intValue2;
            }
         }
      }

      return -1;
   }

   private static boolean testPredicate(Predicate predicate, boolean booleanValue, Entity entity, Entity entity2) {
      if (!predicate.test(entity2) && entity2.canBeHitByProjectile()) {
         if (booleanValue) {
            ThreadLocalRandom.current().nextInt(11);
            return true;
         }

         if (!entity.isPassengerOfSameVehicle(entity2)) {
            return true;
         }
      }

      return false;
   }

   public static ProjectileLanding computeProjectileLandingForWorld2(
      Level world, Entity entity, Vec3 vec3d, Vec3 vec3d2, int intValue, Predicate predicate, int intValue2
   ) {
      Arrow arrowEntity = new Arrow(EntityType.ARROW, world);
      arrowEntity.shoot(entity);
      Vec3 vec3d3 = vec3d;
      Vec3 vec3d22 = vec3d2;
      AABB boundingBox = entity.getBoundingBox();
      byte byteValue;
      if (!boundingBox.getBottomCenter(1.0).distanceToSqr(vec3d)) {
         byteValue = 1;
      } else {
         byteValue = 0;
      }

      int byteValue3 = byteValue;
      ArrayList arrayList = new ArrayList();
      arrayList.add(vec3d);
      boolean raining = world.isRaining();
      int intValue4 = 0;

      do {
         Vec3 vec3d5 = vec3d3.reverse(vec3d22);
         if (!world.hasChunkAt(BlockPos.lambda$static$0(vec3d3)) || !world.hasChunkAt(BlockPos.lambda$static$0(vec3d5))) {
            return null;
         }

         if (raining) {
            if (world.isRainingAt(BlockPos.lambda$static$0(vec3d3))) {
               return null;
            }

            double x = vec3d3.x;
            double y = vec3d3.y;
            if (world.isRainingAt(BlockPos.lambda$static$0(x, y + 0.5, vec3d3.z))) {
               return null;
            }
         }

         int intValue5 = Math.max(1, (int)Math.ceil(vec3d22.length() * 8.0));

         for (int intValue6 = 0; intValue6 <= intValue5; intValue6++) {
            BlockPos blockPos = BlockPos.lambda$static$0(vec3d3.lambda$static$1(vec3d5, (double)intValue6 / intValue5));
            if (!world.hasChunkAt(blockPos) || world.getFluidState(blockPos).entityInside(EntityTypeAccess.getWATER())) {
               return null;
            }
         }

         arrowEntity.lambda$load$2(vec3d3);
         arrowEntity.setDeltaMovement(vec3d22);
         arrowEntity.tickCount = intValue + intValue4;
         byte byteValue2;
         if (!entity.getBoundingBox().getYsize(arrowEntity.getBoundingBox().clip(vec3d22).getBottomCenter(1.0))) {
            ThreadLocalRandom.current().nextInt(10);
            byteValue2 = 1;
         } else {
            byteValue2 = 0;
         }

         byteValue3 = byteValue2 + (byteValue3 & ~byteValue2);
         if (intValue4 < intValue2) {
            vec3d3 = vec3d5;
            arrayList.add(vec3d5);
            vec3d22 = computeVec3dForVec3d(vec3d22);
         } else {
            BlockHitResult collisionsIncludingWorldBorder = world.lambda$getBlockCollisionsFromContext$1(
               new ClipContext(vec3d3, vec3d5, EntityTypeAccess.getCOLLIDER(), EntityTypeAccess.getNONE(), arrowEntity)
            );
            Vec3 vec3d4;
            if (collisionsIncludingWorldBorder.getType() == Type.BLOCK) {
               vec3d4 = collisionsIncludingWorldBorder.getLocation();
            } else {
               vec3d4 = vec3d5;
            }

            Vec3 vec3d6 = vec3d4;
            boolean escapedOwner = byteValue3 != 0;
            Collection collection = ProjectileUtil.getMobArrow(
               world,
               arrowEntity,
               vec3d3,
               vec3d6,
               arrowEntity.getBoundingBox().clip(vec3d22).getBottomCenter(1.0),
               entity2 -> testPredicate(predicate, escapedOwner, entity, entity2),
               false
            );
            if (!collection.isEmpty()) {
               return null;
            }

            if (collisionsIncludingWorldBorder.getType() == EntityTypeAccess.getBLOCK()) {
               arrayList.add(collisionsIncludingWorldBorder.getLocation());
               return new ProjectileLanding(collisionsIncludingWorldBorder, List.copyOf(arrayList), intValue);
            }

            vec3d3 = vec3d5;
            arrayList.add(vec3d5);
            vec3d22 = computeVec3dForVec3d(vec3d22);
         }
      } while (++intValue4 < 80);

      return null;
   }

   public static ProjectileLanding computeProjectileLandingForWorld3(
      Level world, Entity entity, Vec3 vec3d, Vec3 vec3d2, int intValue, Predicate predicate
   ) {
      return computeProjectileLandingForWorld2(world, entity, vec3d, vec3d2, intValue, predicate, 0);
   }

   public static ProjectileLanding computeProjectileLandingForWorld4(Level world, Entity entity, Vec3 vec3d, Vec3 vec3d2) {
      return computeProjectileLandingForWorld(world, entity, vec3d, vec3d2, 0);
   }

   static int computeIntForList3(List list, BlockPos blockPos, double doubleValue, double doubleValue2, int intValue) {
      return computeIntForList2(
         list,
         blockPos,
         doubleValue,
         doubleValue2,
         intValue,
         (objectValue, objectValue2) -> computeVec3dForVec3d2((Vec3)objectValue, (Vec3)objectValue2)
      );
   }

   private static boolean returnFalse(Entity entity) {
      return false;
   }

   public static int computeIntForWorld(Level world, Entity entity, ProjectileLanding projectileLanding, BlockPos blockPos) {
      return computeIntForList2(
         projectileLanding.getPath2(),
         blockPos,
         EntityTypeAccess.getTNT_MINECART().getWidth(),
         EntityTypeAccess.getTNT_MINECART().getHeight(),
         projectileLanding.getInitialAge(),
         (objectValue, objectValue2) -> computeVec3dForWorld(world, entity, (Vec3)objectValue, (Vec3)objectValue2)
      );
   }

   public static int computeIntForProjectileLanding(ProjectileLanding projectileLanding, BlockPos blockPos) {
      return computeIntForList3(
         projectileLanding.getPath2(),
         blockPos,
         EntityType.TNT_MINECART.getWidth(),
         EntityTypeAccess.getTNT_MINECART().getHeight(),
         projectileLanding.getInitialAge()
      );
   }

   public static int computeIntForList4(List list, BlockPos blockPos) {
      return computeIntForList3(list, blockPos, EntityTypeAccess.getTNT_MINECART().getWidth(), EntityTypeAccess.getTNT_MINECART().getHeight(), 0);
   }
}
