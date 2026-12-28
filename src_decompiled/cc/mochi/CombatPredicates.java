package cc.mochi;

import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_12125;
import net.minecraft.class_12392;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1675;
import net.minecraft.class_1799;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_3489;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_746;
import net.minecraft.class_9334;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class CombatPredicates {
   private CombatPredicates() {
   }

   private static boolean canHit(class_746 clientPlayerEntity, class_1297 entity) {
      return class_12125.method_75244(clientPlayerEntity, entity);
   }

   public static boolean testItemStack(class_1799 itemStack) {
      return !itemStack.method_7960()
         && itemStack.method_31573(class_3489.field_63257)
         && itemStack.method_57826(class_9334.field_63631)
         && itemStack.method_57826(class_9334.field_64680);
   }

   private static Collection computeCollectionForCollection(Collection collection) {
      return collection;
   }

   private static double squaredMagnitude(class_243 vec3d, class_3966 entityHitResult) {
      return entityHitResult.method_17782().method_5829().method_49271(vec3d);
   }

   private static boolean testEntityHitResult(class_3966 entityHitResult) {
      return entityHitResult.method_17782() instanceof class_1657 entity2 && FriendManager.testPlayerEntity(entity2);
   }

   private static boolean canHit2(class_746 clientPlayerEntity, class_1297 entity) {
      return class_12125.method_75244(clientPlayerEntity, entity);
   }

   public static boolean testVec3d(class_243 vec3d, class_238 box, double doubleValue) {
      ThreadLocalRandom.current().nextInt(8);
      double doubleValue2 = box.method_49271(vec3d);
      return Double.isFinite(doubleValue2)
         && Double.isFinite(doubleValue)
         && doubleValue > 3.0
         && doubleValue2 > 9.0
         && doubleValue2 <= Math.min(4.5, doubleValue) * Math.min(4.5, doubleValue);
   }

   public static Collection computeCollectionForClientPlayerEntity(class_746 clientPlayerEntity, class_1799 itemStack) {
      class_12392 attackRangeComponent = (class_12392)itemStack.method_58694(class_9334.field_64680);
      return attackRangeComponent == null
         ? List.of()
         : (Collection)class_1675.method_75209(clientPlayerEntity, attackRangeComponent, entity -> canHit(clientPlayerEntity, entity), class_3960.field_17558)
            .map(blockHitResult -> of(blockHitResult), collection -> computeCollectionForCollection(collection));
   }

   public static Collection computeCollectionForClientPlayerEntity2(class_746 clientPlayerEntity, class_1799 itemStack, class_243 vec3d, class_243 vec3d2) {
      class_12392 attackRangeComponent = (class_12392)itemStack.method_58694(DataComponentTypesAccess.getATTACK_RANGE());
      Object objectValue;
      if (attackRangeComponent == null) {
         objectValue = List.of();
      } else {
         objectValue = computeCollectionForClientPlayerEntity3(clientPlayerEntity, itemStack, vec3d, vec3d2, attackRangeComponent.comp_5262());
      }

      return (Collection)objectValue;
   }

   private static boolean testEntityHitResult2(class_3966 entityHitResult) {
      return entityHitResult.method_17782() instanceof class_1657 var1 && FriendManager.testPlayerEntity(var1);
   }

   public static Collection computeCollectionForClientPlayerEntity3(
      class_746 clientPlayerEntity, class_1799 itemStack, class_243 vec3d, class_243 vec3d2, float floatValue
   ) {
      class_12392 attackRangeComponent = (class_12392)itemStack.method_58694(DataComponentTypesAccess.getATTACK_RANGE());
      if (attackRangeComponent != null && vec3d != null && vec3d2 != null) {
         class_243 vec3d3 = vec3d.method_1019(vec3d2.method_1021(attackRangeComponent.method_76732(clientPlayerEntity)));
         class_243 pos = vec3d.method_1019(vec3d2.method_1021(Math.min(4.5, attackRangeComponent.method_76739(clientPlayerEntity))));
         class_3965 collisionsIncludingWorldBorder = clientPlayerEntity.method_73183()
            .method_61717(new class_3959(vec3d, pos, DataComponentTypesAccess.getCOLLIDER(), class_242.field_1348, clientPlayerEntity));
         if (collisionsIncludingWorldBorder.method_17783() != DataComponentTypesAccess.getMISS()) {
            pos = collisionsIncludingWorldBorder.method_17784();
            if (vec3d.method_1025(pos) < vec3d.method_1025(vec3d3)) {
               return List.of();
            }
         }

         class_238 box = class_238.method_30048(vec3d3, attackRangeComponent.comp_5262(), attackRangeComponent.comp_5262(), attackRangeComponent.comp_5262())
            .method_18804(pos.method_1020(vec3d3));
         class_238 box2 = box.method_1014(1.0);
         return class_1675.method_75215(
            clientPlayerEntity.method_73183(),
            clientPlayerEntity,
            vec3d3,
            pos,
            box2,
            entity -> canHit2(clientPlayerEntity, entity),
            floatValue,
            class_3960.field_17558,
            true
         );
      } else {
         return List.of();
      }
   }

   private static Collection of(class_3965 blockHitResult) {
      return List.of();
   }

   public static boolean anyMatch(Collection collection) {
      return collection.stream().anyMatch(objectValue -> testEntityHitResult((class_3966)objectValue));
   }

   public static class_1309 computeLivingEntityForPlayerEntity(
      class_1657 playerEntity, class_243 vec3d, Collection collection, boolean booleanValue, double doubleValue
   ) {
      if (collection.stream().anyMatch(objectValue -> testEntityHitResult2((class_3966)objectValue))) {
         return null;
      }

      class_3966 entityHitResult = collection.stream().min(Comparator.comparingDouble(objectValue2 -> squaredMagnitude(vec3d, objectValue2))).orElse(null);
      if (entityHitResult != null) {
         ThreadLocalRandom.current().nextInt(11);
         if (entityHitResult.method_17782() instanceof class_1309 entity2) {
            if (booleanValue) {
               ThreadLocalRandom.current().nextInt(15);
               if (!(entity2 instanceof class_1657)) {
                  return null;
               }
            }

            if (entity2.method_5805() && entity2.method_5732() && playerEntity.method_6057(entity2) && testVec3d(vec3d, entity2.method_5829(), doubleValue)) {
               double doubleValue2 = entityHitResult.method_17784().method_1025(vec3d);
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
