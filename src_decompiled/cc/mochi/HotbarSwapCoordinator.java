package cc.mochi;

import net.minecraft.class_1309;
import net.minecraft.class_1661;
import net.minecraft.class_1799;
import net.minecraft.class_3532;
import net.minecraft.class_638;
import net.minecraft.class_746;

public final class HotbarSwapCoordinator implements MinecraftAccess {
   private static Object object;
   private static int intState;
   private static class_1799 itemStack;
   private static long deadlineNanos;
   private static int intState2;
   private static float floatState;
   private static int age;
   private static class_746 clientPlayerEntity;
   private static float handEquippingProgress;
   private static class_638 clientWorld;
   private static boolean booleanState;
   private static class_1799 itemStack2;
   private static long deadlineNanos2;
   private static class_746 clientPlayerEntity2;

   public static int computeIntForPlayerInventory(class_1661 playerInventory, int intValue) {
      return clientPlayerEntity2 != null && playerInventory == clientPlayerEntity2.method_31548() && checkCondition() ? intState : intValue;
   }

   public static void updateState(Object objectValue) {
      if (object == objectValue) {
         object = null;
         clientPlayerEntity2 = null;
         clientWorld = null;
         itemStack = null;
         booleanState = false;
      }
   }

   public static void updateStateForClientPlayerEntity(Object object2, class_746 clientPlayerEntity3, class_638 clientWorld2, int intValue) {
      if (object2 != null
         && clientPlayerEntity3 != null
         && clientWorld2 != null
         && intValue >= 0
         && intValue <= 8
         && (object == null || object == object2 || !checkCondition())) {
         object = object2;
         clientPlayerEntity2 = clientPlayerEntity3;
         clientWorld = clientWorld2;
         itemStack = clientPlayerEntity3.method_31548().method_5438(intValue);
         intState2 = intValue;
         intState = intValue;
         booleanState = false;
         if (clientPlayerEntity != clientPlayerEntity3 || itemStack2 != itemStack) {
            clientPlayerEntity = clientPlayerEntity3;
            itemStack2 = itemStack;
            handEquippingProgress = clientPlayerEntity3.method_75194(0.0F);
            floatState = Math.max(1.0F, clientPlayerEntity3.method_7279());
            age = clientPlayerEntity3.field_6012;
         }

         deadlineNanos = System.nanoTime() + 3000000000L;
      }
   }

   private HotbarSwapCoordinator() {
   }

   private static void updateState2() {
      clientPlayerEntity = null;
      itemStack2 = null;
   }

   public static class_1799 computeItemStackForLivingEntity(class_1309 livingEntity, class_1799 itemStack3) {
      return livingEntity == clientPlayerEntity2 && checkCondition() ? itemStack : itemStack3;
   }

   public static void updateState3(Object objectValue, int intState22) {
      if (object == objectValue && intState22 >= 0 && intState22 < 9) {
         intState2 = intState22;
      }
   }

   public static float computeFloatForClientPlayerEntity(class_746 clientPlayerEntity3, float floatValue, float floatValue2) {
      if (clientPlayerEntity == null || clientPlayerEntity3 != clientPlayerEntity) {
         return floatValue2;
      }

      if (mc.field_1724 == clientPlayerEntity3 && clientPlayerEntity3.method_5805()) {
         float floatValue3 = class_3532.method_15363(handEquippingProgress + (clientPlayerEntity3.field_6012 - age + floatValue) / floatState, 0.0F, 1.0F);
         if (checkCondition()) {
            deadlineNanos = System.nanoTime() + 3000000000L;
            return floatValue3;
         }

         class_1799 mainHandStack = clientPlayerEntity3.method_6047();
         if ((mainHandStack == itemStack2 || class_1799.method_7973(mainHandStack, itemStack2))
            && !(floatValue2 >= floatValue3)
            && System.nanoTime() < deadlineNanos) {
            return floatValue3;
         }

         updateState2();
         return floatValue2;
      } else {
         updateState2();
         return floatValue2;
      }
   }

   public static void updateState4(Object objectValue) {
      if (object == objectValue) {
         booleanState = true;
         deadlineNanos2 = System.nanoTime() + 1000000000L;
         deadlineNanos = System.nanoTime() + 3000000000L;
         if (mc.field_1724 != clientPlayerEntity2 || mc.field_1687 != clientWorld || clientPlayerEntity2.method_31548().method_67532() == intState) {
            updateState(objectValue);
         }
      }
   }

   public static class_1799 computeItemStackForPlayerInventory(class_1661 playerInventory, class_1799 itemStack3) {
      return clientPlayerEntity2 != null && playerInventory == clientPlayerEntity2.method_31548() && checkCondition() ? itemStack : itemStack3;
   }

   private static boolean checkCondition() {
      if (object == null) {
         return false;
      }

      if (mc.field_1724 == clientPlayerEntity2
         && mc.field_1687 == clientWorld
         && clientPlayerEntity2.method_5805()
         && (!booleanState || System.nanoTime() < deadlineNanos2 && clientPlayerEntity2.method_31548().method_67532() != intState)) {
         return mc.field_1755 == null && clientPlayerEntity2.method_31548().method_67532() == intState2;
      }

      updateState(object);
      return false;
   }
}
