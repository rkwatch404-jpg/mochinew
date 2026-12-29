package cc.mochi;

import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.PiercingWeapon;
import net.minecraft.AttackRange;
import net.minecraft.Entity;
import net.minecraft.LivingEntity;
import net.minecraft.Player;
import net.minecraft.ProjectileUtil;
import net.minecraft.ItemStack;
import net.minecraft.AABB;
import net.minecraft.Vec3;
import net.minecraft.ItemTags;
import net.minecraft.ClipContext;
import net.minecraft.BlockHitResult;
import net.minecraft.EntityHitResult;
import net.minecraft.LocalPlayer;
import net.minecraft.DataComponents;
import net.minecraft.ClipContext.Fluid;
import net.minecraft.ClipContext.Block;

public final class CombatPredicates {
   private CombatPredicates() {
   }

   private static boolean canHit(LocalPlayer clientPlayerEntity, Entity entity) {
      return PiercingWeapon.canHitEntity(clientPlayerEntity, entity);
   }

   public static boolean testItemStack(ItemStack itemStack) {
      return !itemStack.isEmpty()
         && itemStack.is(ItemTags.SPEARS)
         && itemStack.has(DataComponents.PIERCING_WEAPON)
         && itemStack.has(DataComponents.ATTACK_RANGE);
   }

   private static Collection computeCollectionForCollection(Collection collection) {
      return collection;
   }

   private static double squaredMagnitude(Vec3 vec3d, EntityHitResult entityHitResult) {
      return entityHitResult.getEntity().getBoundingBox().distanceToSqr(vec3d);
   }

   private static boolean testEntityHitResult(EntityHitResult entityHitResult) {
      return entityHitResult.getEntity() instanceof Player entity2 && FriendManager.testPlayerEntity(entity2);
   }

   private static boolean canHit2(LocalPlayer clientPlayerEntity, Entity entity) {
      return PiercingWeapon.canHitEntity(clientPlayerEntity, entity);
   }

   public static boolean testVec3d(Vec3 vec3d, AABB box, double doubleValue) {
      ThreadLocalRandom.current().nextInt(8);
      double doubleValue2 = box.distanceToSqr(vec3d);
      return Double.isFinite(doubleValue2)
         && Double.isFinite(doubleValue)
         && doubleValue > 3.0
         && doubleValue2 > 9.0
         && doubleValue2 <= Math.min(4.5, doubleValue) * Math.min(4.5, doubleValue);
   }

   public static Collection computeCollectionForClientPlayerEntity(LocalPlayer clientPlayerEntity, ItemStack itemStack) {
      AttackRange attackRangeComponent = (AttackRange)itemStack.get(DataComponents.ATTACK_RANGE);
      return attackRangeComponent == null
         ? List.of()
         : (Collection)ProjectileUtil.getHitEntitiesAlong(clientPlayerEntity, attackRangeComponent, entity -> canHit(clientPlayerEntity, entity), Block.COLLIDER)
            .map(blockHitResult -> of(blockHitResult), collection -> computeCollectionForCollection(collection));
   }

   public static Collection computeCollectionForClientPlayerEntity2(LocalPlayer clientPlayerEntity, ItemStack itemStack, Vec3 vec3d, Vec3 vec3d2) {
      AttackRange attackRangeComponent = (AttackRange)itemStack.get(DataComponentTypesAccess.getATTACK_RANGE());
      Object objectValue;
      if (attackRangeComponent == null) {
         objectValue = List.of();
      } else {
         objectValue = computeCollectionForClientPlayerEntity3(clientPlayerEntity, itemStack, vec3d, vec3d2, attackRangeComponent.hitboxMargin());
      }

      return (Collection)objectValue;
   }

   private static boolean testEntityHitResult2(EntityHitResult entityHitResult) {
      return entityHitResult.getEntity() instanceof Player var1 && FriendManager.testPlayerEntity(var1);
   }

   public static Collection computeCollectionForClientPlayerEntity3(
      LocalPlayer clientPlayerEntity, ItemStack itemStack, Vec3 vec3d, Vec3 vec3d2, float floatValue
   ) {
      AttackRange attackRangeComponent = (AttackRange)itemStack.get(DataComponentTypesAccess.getATTACK_RANGE());
      if (attackRangeComponent != null && vec3d != null && vec3d2 != null) {
         Vec3 vec3d3 = vec3d.add(vec3d2.scale(attackRangeComponent.effectiveMinRange(clientPlayerEntity)));
         Vec3 pos = vec3d.add(vec3d2.scale(Math.min(4.5, attackRangeComponent.effectiveMaxRange(clientPlayerEntity))));
         BlockHitResult collisionsIncludingWorldBorder = clientPlayerEntity.level()
            .clipIncludingBorder(new ClipContext(vec3d, pos, DataComponentTypesAccess.getCOLLIDER(), Fluid.NONE, clientPlayerEntity));
         if (collisionsIncludingWorldBorder.getType() != DataComponentTypesAccess.getMISS()) {
            pos = collisionsIncludingWorldBorder.getLocation();
            if (vec3d.distanceToSqr(pos) < vec3d.distanceToSqr(vec3d3)) {
               return List.of();
            }
         }

         AABB box = AABB.ofSize(vec3d3, attackRangeComponent.hitboxMargin(), attackRangeComponent.hitboxMargin(), attackRangeComponent.hitboxMargin())
            .expandTowards(pos.subtract(vec3d3));
         AABB box2 = box.inflate(1.0);
         return ProjectileUtil.getManyEntityHitResult(
            clientPlayerEntity.level(),
            clientPlayerEntity,
            vec3d3,
            pos,
            box2,
            entity -> canHit2(clientPlayerEntity, entity),
            floatValue,
            Block.COLLIDER,
            true
         );
      } else {
         return List.of();
      }
   }

   private static Collection of(BlockHitResult blockHitResult) {
      return List.of();
   }

   public static boolean anyMatch(Collection collection) {
      return collection.stream().anyMatch(objectValue -> testEntityHitResult((EntityHitResult)objectValue));
   }

   public static LivingEntity computeLivingEntityForPlayerEntity(
      Player playerEntity, Vec3 vec3d, Collection collection, boolean booleanValue, double doubleValue
   ) {
      if (collection.stream().anyMatch(objectValue -> testEntityHitResult2((EntityHitResult)objectValue))) {
         return null;
      }

      EntityHitResult entityHitResult = collection.stream().min(Comparator.comparingDouble(objectValue2 -> squaredMagnitude(vec3d, objectValue2))).orElse(null);
      if (entityHitResult != null) {
         ThreadLocalRandom.current().nextInt(11);
         if (entityHitResult.getEntity() instanceof LivingEntity entity2) {
            if (booleanValue) {
               ThreadLocalRandom.current().nextInt(15);
               if (!(entity2 instanceof Player)) {
                  return null;
               }
            }

            if (entity2.isAlive() && entity2.isAttackable() && playerEntity.hasLineOfSight(entity2) && testVec3d(vec3d, entity2.getBoundingBox(), doubleValue)) {
               double doubleValue2 = entityHitResult.getLocation().distanceToSqr(vec3d);
               double doubleValue3 = Math.min(4.5, doubleValue);
               if (!(doubleValue2 > doubleValue3 * Math.min(4.5, doubleValue))) {
                  return entity2;
               }
            }
         }
      }

      return null;
   }
}
