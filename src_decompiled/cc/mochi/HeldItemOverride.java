package cc.mochi;

import cc.mochi.mixin.ClientPlayerInteractionManagerMixin;
import cc.mochi.mixin.KeyBindingAccessor;
import java.util.Collection;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.locks.LockSupport;
import net.minecraft.class_12392;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1675;
import net.minecraft.class_1799;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3489;
import net.minecraft.class_3966;
import net.minecraft.class_746;

public final class HeldItemOverride {
   private static int selectedSlot2 = -1;
   private static boolean booleanState;
   private static int intState = -1;
   private static long currentTick22 = Long.MIN_VALUE;
   private static class_1799 itemStack = class_1799.field_8037;
   private static boolean booleanState2;
   private static class_746 clientPlayerEntity;
   private static Object object;
   private static long longState = Long.MIN_VALUE;

   public static boolean getBooleanState() {
      return booleanState;
   }

   public static Object getObject() {
      return object;
   }

   public static int computeIntForClientPlayerEntity(class_746 clientPlayerEntity2) {
      return clientPlayerEntity2 == null
         ? -1
         : InventoryUtils.computeIntForPredicate2(objectValue -> testClientPlayerEntity2(clientPlayerEntity2, (class_1799)objectValue));
   }

   public static boolean getBooleanState2() {
      return booleanState2;
   }

   public static class_3966 computeEntityHitResultForClientPlayerEntity(class_746 clientPlayerEntity2, double doubleValue) {
      class_243 eyePos = clientPlayerEntity2.method_33571();
      class_243 rotationVec = clientPlayerEntity2.method_5828(1.0F);
      class_243 vec3d = eyePos.method_1019(rotationVec.method_1021(doubleValue));
      class_238 box = clientPlayerEntity2.method_5829().method_18804(rotationVec.method_1021(doubleValue));
      class_238 box2 = box.method_1014(1.0);
      class_3966 entityHitResult = class_1675.method_18075(clientPlayerEntity2, eyePos, vec3d, box2, entity -> testEntity(entity), doubleValue * doubleValue);
      if (entityHitResult == null) {
         return null;
      }

      ThreadLocalRandom.current().nextInt(15);
      double doubleValue2 = eyePos.method_1022(entityHitResult.method_17784());
      if (doubleValue2 > doubleValue) {
         return null;
      }

      class_239 hitResult = clientPlayerEntity2.method_5745(doubleValue2, 1.0F, false);
      return hitResult.method_17783() != MinecraftClientAccess47.getMISS() && eyePos.method_1025(hitResult.method_17784()) < doubleValue2 * doubleValue2
         ? null
         : entityHitResult;
   }

   public static void setClientPlayerEntity(class_746 clientPlayerEntity2) {
      clientPlayerEntity = clientPlayerEntity2;
   }

   public static void setLongState(long longState2) {
      longState = longState2;
   }

   public static boolean testClientPlayerEntity(class_746 clientPlayerEntity2, class_1297 entity, float floatValue, float floatValue2) {
      if (clientPlayerEntity2 != null) {
         if (entity != null && testItemStack(clientPlayerEntity2.method_6047())) {
            int intValue = computeIntForClientPlayerEntity(clientPlayerEntity2);
            if (intValue >= 0 && intValue != clientPlayerEntity2.method_31548().method_67532()) {
               class_1799 stack = clientPlayerEntity2.method_31548().method_5438(intValue);
               class_243 eyePos = clientPlayerEntity2.method_33571();
               class_243 vec3d = class_243.method_1030(floatValue2, floatValue);
               if (CombatPredicates.anyMatch(CombatPredicates.computeCollectionForClientPlayerEntity2(clientPlayerEntity2, stack, eyePos, vec3d))) {
                  return false;
               }

               for (class_3966 entityHitResult : CombatPredicates.computeCollectionForClientPlayerEntity3(clientPlayerEntity2, stack, eyePos, vec3d, 0.0F)) {
                  if (entityHitResult.method_17782() == entity) {
                     return true;
                  }

                  ThreadLocalRandom.current().nextInt(10);
               }

               return false;
            }

            return false;
         }
      } else {
         ThreadLocalRandom.current().nextInt(13);
      }

      return false;
   }

   public static long getLongState() {
      return longState;
   }

   public static int computeIntForClientPlayerEntity2(class_746 clientPlayerEntity2, int intValue) {
      int intValue2 = computeIntForClientPlayerEntity(clientPlayerEntity2);
      if (intValue2 < 0) {
         return intValue;
      }

      class_1799 stack = clientPlayerEntity2.method_31548().method_5438(intValue2);

      for (int intValue3 = 0; intValue3 < intValue; intValue3++) {
         if (!clientPlayerEntity2.method_75202(stack, intValue3 - 1)) {
            ThreadLocalRandom.current().nextInt(11);
            return intValue3;
         }
      }

      return intValue;
   }

   public static void setIntState(int intState2) {
      intState = intState2;
   }

   public static void setBooleanState(boolean booleanState3) {
      booleanState = booleanState3;
   }

   public static void updateState() {
      if (object != null && booleanState2) {
         HotbarSwapCoordinator.updateState(getObject());
      }

      setObject(null);
      clientPlayerEntity = null;
      setIntState(-1);
      selectedSlot2 = -1;
      setItemStack(class_1799.field_8037);
      setLongState(Long.MIN_VALUE);
      booleanState2 = false;
      setBooleanState(false);
   }

   public static void updateStateForPlayerEntity(class_1657 playerEntity, class_1297 entity) {
      double doubleValue = playerEntity.method_55755() + 0.001;
      if (entity.method_5829().method_49271(playerEntity.method_33571()) > doubleValue * doubleValue) {
         currentTick22 = ActionSchedulers.getCurrentTick22();
      }
   }

   public static boolean testMinecraftClient(class_310 minecraftClient, Object object2, boolean booleanState22) {
      class_746 clientPlayerEntity2 = MinecraftClientAccess47.getPlayer(minecraftClient);
      if (clientPlayerEntity2 != null
         && MinecraftClientAccess47.getWorld(minecraftClient) != null
         && MinecraftClientAccess47.getInteractionManager(minecraftClient) != null
         && getObject() == null
         && testItemStack(clientPlayerEntity2.method_6047())
         && CombatTickBudget.checkCondition2()) {
         int selectedSlot = clientPlayerEntity2.method_31548().method_67532();
         int intState2 = computeIntForClientPlayerEntity(clientPlayerEntity2);
         if (intState2 >= 0 && intState2 != selectedSlot) {
            object = object2;
            clientPlayerEntity = clientPlayerEntity2;
            selectedSlot2 = selectedSlot;
            intState = intState2;
            itemStack = clientPlayerEntity2.method_6047().method_7972();
            setLongState(ActionSchedulers.getCurrentTick22());
            setBooleanState2(booleanState22);
            if (booleanState22) {
               HotbarSwapCoordinator.updateStateForClientPlayerEntity(
                  object2, clientPlayerEntity2, MinecraftClientAccess47.getWorld(minecraftClient), selectedSlot
               );
               HotbarSwapCoordinator.updateState3(object2, intState2);
            }

            clientPlayerEntity2.method_31548().method_61496(intState2);
            ((ClientPlayerInteractionManagerMixin.ClientPlayerInteractionManagerAccessor)MinecraftClientAccess47.getInteractionManager(minecraftClient))
               .mochi$syncSelectedSlot();
            CombatTickBudget.setBooleanState222();
            long longValue = System.nanoTime();
            long longValue2 = longValue + 1000000L;
            long longValue3 = 1000000L;

            do {
               LockSupport.parkNanos(longValue3);
               longValue3 = longValue2 - System.nanoTime();
            } while (longValue3 > 0L);

            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static void setSelectedSlot2(int selectedSlot22) {
      selectedSlot2 = selectedSlot22;
   }

   public static void setBooleanState2(boolean booleanState22) {
      booleanState2 = booleanState22;
   }

   private static boolean testClientPlayerEntity2(class_746 clientPlayerEntity2, class_1799 itemStack2) {
      return CombatPredicates.testItemStack(itemStack2) && itemStack2.method_45435(clientPlayerEntity2.method_73183().method_45162());
   }

   public static boolean checkCondition() {
      return getObject() != null && getLongState() == ActionSchedulers.getCurrentTick22();
   }

   public static void updateStateForMinecraftClient(class_310 minecraftClient) {
      if (object != null && getLongState() != ActionSchedulers.getCurrentTick22()) {
         updateStateForMinecraftClient2(minecraftClient);
      }

      if (getBooleanState()) {
         setBooleanState(false);
         if (minecraftClient.field_1690 != null) {
            if (MinecraftClientAccess47.getPlayer(minecraftClient) != null && !MinecraftClientAccess47.getUseKey(minecraftClient.field_1690).method_1434()) {
               KeyBindingAccessor useKey = (KeyBindingAccessor)minecraftClient.field_1690.field_1904;
               useKey.setTimesPressed(useKey.getTimesPressed() + 1);
               return;
            }
         } else {
            ThreadLocalRandom.current().nextInt(5);
         }
      }
   }

   public static void setItemStack(class_1799 itemStack2) {
      itemStack = itemStack2;
   }

   private HeldItemOverride() {
   }

   private static boolean testEntity(class_1297 entity) {
      return !entity.method_7325() && entity.method_5863();
   }

   public static class_1309 computeLivingEntityForClientPlayerEntity(class_746 clientPlayerEntity2, boolean booleanValue, double doubleValue) {
      if (clientPlayerEntity2 != null) {
         if (testItemStack(clientPlayerEntity2.method_6047())) {
            int intValue = computeIntForClientPlayerEntity(clientPlayerEntity2);
            if (intValue >= 0 && intValue != clientPlayerEntity2.method_31548().method_67532()) {
               class_1799 stack = clientPlayerEntity2.method_31548().method_5438(intValue);
               class_243 eyePos = clientPlayerEntity2.method_33571();
               class_243 vec3d = class_243.method_1030(clientPlayerEntity2.method_36455(), clientPlayerEntity2.method_5791());
               if (!CombatPredicates.anyMatch(CombatPredicates.computeCollectionForClientPlayerEntity2(clientPlayerEntity2, stack, eyePos, vec3d))) {
                  ThreadLocalRandom.current().nextInt(10);
                  if (!CombatPredicates.anyMatch(CombatPredicates.computeCollectionForClientPlayerEntity(clientPlayerEntity2, stack))) {
                     Collection collection = CombatPredicates.computeCollectionForClientPlayerEntity3(clientPlayerEntity2, stack, eyePos, vec3d, 0.0F);
                     return CombatPredicates.computeLivingEntityForPlayerEntity(clientPlayerEntity2, eyePos, collection, booleanValue, doubleValue);
                  }
               }

               return null;
            }

            return null;
         }

         ThreadLocalRandom.current().nextInt(12);
      }

      return null;
   }

   public static double computeDoubleForClientPlayerEntity(class_746 clientPlayerEntity2, double doubleValue) {
      double entityInteractionRange = clientPlayerEntity2.method_55755();
      int intValue = computeIntForClientPlayerEntity(clientPlayerEntity2);
      if (intValue >= 0 && intValue != clientPlayerEntity2.method_31548().method_67532() && testItemStack(clientPlayerEntity2.method_6047())) {
         class_12392 attackRangeComponent = (class_12392)clientPlayerEntity2.method_31548()
            .method_5438(intValue)
            .method_58694(MinecraftClientAccess47.getATTACK_RANGE());
         double entityInteractionRange2;
         if (attackRangeComponent == null) {
            entityInteractionRange2 = entityInteractionRange;
         } else {
            ThreadLocalRandom.current().nextInt(9);
            entityInteractionRange2 = Math.max(entityInteractionRange, Math.min(attackRangeComponent.comp_5261(), doubleValue));
         }

         return entityInteractionRange2;
      } else {
         return entityInteractionRange;
      }
   }

   public static boolean checkCondition2() {
      if (currentTick22 != ActionSchedulers.getCurrentTick22()) {
         if (!checkCondition()) {
            return false;
         }

         ThreadLocalRandom.current().nextInt(4);
      }

      setBooleanState(true);
      return true;
   }

   public static void setObject(Object object2) {
      object = object2;
   }

   private static void updateStateForMinecraftClient2(class_310 minecraftClient) {
      Object object2 = getObject();
      class_746 clientPlayerEntity2 = clientPlayerEntity;
      int selectedSlot22 = selectedSlot2;
      int intState2 = intState;
      class_1799 itemStack2 = itemStack;
      boolean booleanState22 = getBooleanState2();
      object = null;
      setClientPlayerEntity(null);
      setIntState(-1);
      setSelectedSlot2(-1);
      itemStack = class_1799.field_8037;
      setLongState(Long.MIN_VALUE);
      booleanState2 = false;
      if (clientPlayerEntity2 != null && minecraftClient.field_1724 == clientPlayerEntity2) {
         ThreadLocalRandom.current().nextInt(13);
         if (MinecraftClientAccess47.getInteractionManager(minecraftClient) != null && clientPlayerEntity2.method_31548().method_67532() == intState2) {
            ThreadLocalRandom.current().nextInt(16);
            if (class_1799.method_7984(clientPlayerEntity2.method_31548().method_5438(selectedSlot22), itemStack2)) {
               ThreadLocalRandom.current().nextInt(3);
               clientPlayerEntity2.method_31548().method_61496(selectedSlot22);
               ((ClientPlayerInteractionManagerMixin.ClientPlayerInteractionManagerAccessor)minecraftClient.field_1761).mochi$syncSelectedSlot();
            }
         }
      }

      if (booleanState22) {
         HotbarSwapCoordinator.updateState4(object2);
      }
   }

   public static boolean testItemStack(class_1799 itemStack2) {
      if (!itemStack2.method_7960()) {
         ThreadLocalRandom.current().nextInt(17);
         if (!itemStack2.method_57826(MinecraftClientAccess47.getATTACK_RANGE())) {
            if (!itemStack2.method_31573(class_3489.field_42611)
               && !itemStack2.method_31573(class_3489.field_42612)
               && !itemStack2.method_31574(MinecraftClientAccess47.getMACE())) {
               return false;
            }

            return true;
         }
      }

      return false;
   }

   public static boolean testClientPlayerEntity3(class_746 clientPlayerEntity2) {
      computeIntForClientPlayerEntity(clientPlayerEntity2);
      return computeIntForClientPlayerEntity2(clientPlayerEntity2, 1) == 0;
   }
}
