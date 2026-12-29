package cc.mochi;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.minecraft.util.Mth;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;

public final class HotbarSwapCoordinator implements MinecraftAccess {
   private static Object object;
   private static int intState;
   private static ItemStack itemStack;
   private static long deadlineNanos;
   private static int intState2;
   private static float floatState;
   private static int age;
   private static LocalPlayer clientPlayerEntity;
   private static float handEquippingProgress;
   private static ClientLevel clientWorld;
   private static boolean booleanState;
   private static ItemStack itemStack2;
   private static long deadlineNanos2;
   private static LocalPlayer clientPlayerEntity2;

   public static int computeIntForPlayerInventory(Inventory playerInventory, int intValue) {
      return clientPlayerEntity2 != null && playerInventory == clientPlayerEntity2.getInventory() && checkCondition() ? intState : intValue;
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

   public static void updateStateForClientPlayerEntity(Object object2, LocalPlayer clientPlayerEntity3, ClientLevel clientWorld2, int intValue) {
      if (object2 != null
         && clientPlayerEntity3 != null
         && clientWorld2 != null
         && intValue >= 0
         && intValue <= 8
         && (object == null || object == object2 || !checkCondition())) {
         object = object2;
         clientPlayerEntity2 = clientPlayerEntity3;
         clientWorld = clientWorld2;
         itemStack = clientPlayerEntity3.getInventory().lambda$hasAnyOf$0(intValue);
         intState2 = intValue;
         intState = intValue;
         booleanState = false;
         if (clientPlayerEntity != clientPlayerEntity3 || itemStack2 != itemStack) {
            clientPlayerEntity = clientPlayerEntity3;
            itemStack2 = itemStack;
            handEquippingProgress = clientPlayerEntity3.getItemSwapScale(0.0F);
            floatState = Math.max(1.0F, clientPlayerEntity3.getCurrentItemAttackStrengthDelay());
            age = clientPlayerEntity3.tickCount;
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

   public static ItemStack computeItemStackForLivingEntity(LivingEntity livingEntity, ItemStack itemStack3) {
      return livingEntity == clientPlayerEntity2 && checkCondition() ? itemStack : itemStack3;
   }

   public static void updateState3(Object objectValue, int intState22) {
      if (object == objectValue && intState22 >= 0 && intState22 < 9) {
         intState2 = intState22;
      }
   }

   public static float computeFloatForClientPlayerEntity(LocalPlayer clientPlayerEntity3, float floatValue, float floatValue2) {
      if (clientPlayerEntity == null || clientPlayerEntity3 != clientPlayerEntity) {
         return floatValue2;
      }

      if (mc.player == clientPlayerEntity3 && clientPlayerEntity3.isAlive()) {
         float floatValue3 = Mth.lambda$static$0(handEquippingProgress + (clientPlayerEntity3.tickCount - age + floatValue) / floatState, 0.0F, 1.0F);
         if (checkCondition()) {
            deadlineNanos = System.nanoTime() + 3000000000L;
            return floatValue3;
         }

         ItemStack mainHandStack = clientPlayerEntity3.getMainHandItem();
         if ((mainHandStack == itemStack2 || ItemStack.lambda$static$2(mainHandStack, itemStack2))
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
         if (mc.player != clientPlayerEntity2 || mc.level != clientWorld || clientPlayerEntity2.getInventory().createInventoryUpdatePacket() == intState) {
            updateState(objectValue);
         }
      }
   }

   public static ItemStack computeItemStackForPlayerInventory(Inventory playerInventory, ItemStack itemStack3) {
      return clientPlayerEntity2 != null && playerInventory == clientPlayerEntity2.getInventory() && checkCondition() ? itemStack : itemStack3;
   }

   private static boolean checkCondition() {
      if (object == null) {
         return false;
      }

      if (mc.player == clientPlayerEntity2
         && mc.level == clientWorld
         && clientPlayerEntity2.isAlive()
         && (!booleanState || System.nanoTime() < deadlineNanos2 && clientPlayerEntity2.getInventory().createInventoryUpdatePacket() != intState)) {
         return mc.screen == null && clientPlayerEntity2.getInventory().createInventoryUpdatePacket() == intState2;
      }

      updateState(object);
      return false;
   }
}
