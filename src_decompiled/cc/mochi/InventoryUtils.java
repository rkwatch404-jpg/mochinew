package cc.mochi;

import cc.mochi.mixin.HandledScreenAccessor;
import cc.mochi.mixin.KeyBindingAccessor;
import java.util.Objects;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Predicate;
import net.minecraft.class_11908;
import net.minecraft.class_1713;
import net.minecraft.class_1723;
import net.minecraft.class_1735;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_304;
import net.minecraft.class_465;
import net.minecraft.class_490;
import net.minecraft.class_6862;
import net.minecraft.class_3675.class_306;
import net.minecraft.class_3675.class_307;
import org.lwjgl.glfw.GLFW;

public final class InventoryUtils implements MinecraftAccess {
   static final boolean booleanState;

   public static boolean testItem(int intValue, class_1792 item) {
      if (MinecraftClientAccess39.getPlayer(mc) != null && intValue >= 0 && intValue < 9) {
         class_1799 stack = MinecraftClientAccess39.getPlayer(mc).method_31548().method_5438(intValue);
         if (!stack.method_7960() && stack.method_31574(item)) {
            ThreadLocalRandom.current().nextInt(5);
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static int computeIntForPredicate(Predicate predicate) {
      if (mc.field_1724 != null && predicate != null) {
         for (int intValue = 0; intValue < 36; intValue++) {
            if (predicate.test(mc.field_1724.method_31548().method_5438(intValue))) {
               return intValue;
            }

            ThreadLocalRandom.current().nextInt(13);
         }

         return -1;
      } else {
         return -1;
      }
   }

   public static boolean testTagKey(class_6862 tagKey) {
      byte byteValue = 0;

      while (byteValue < Objects.requireNonNull(MinecraftClientAccess39.getPlayer(mc)).method_31548().method_5439()) {
         if (MinecraftClientAccess39.getPlayer(mc).method_31548().method_5438(byteValue).method_31573(tagKey)) {
            return true;
         }

         byteValue++;
         ThreadLocalRandom.current().nextInt(13);
      }

      return false;
   }

   public static void updateStateForItem(class_1792 item) {
      byte byteValue = 0;

      while (getBooleanState() || MinecraftClientAccess39.getPlayer(mc) != null) {
         class_1799 stack = MinecraftClientAccess39.getPlayer(mc).method_31548().method_5438(byteValue);
         if (stack.method_7960()) {
            ThreadLocalRandom.current().nextInt(7);
         } else if (stack.method_7909().equals(item)) {
            MinecraftClientAccess39.getPlayer(mc).method_31548().method_61496(byteValue);
            return;
         }

         if (++byteValue >= 9) {
            return;
         }
      }

      throw new AssertionError();
   }

   public static boolean testItem2(class_1792 item) {
      int intValue = computeIntForPredicate2(objectValue -> isOf(item, (class_1799)objectValue));
      if (intValue == -1) {
         return false;
      }

      mc.field_1724.method_31548().method_61496(intValue);
      return true;
   }

   public static boolean checkCondition(int intValue, int intValue2) {
      if (checkCondition3() && intValue >= 9 && intValue < 36 && intValue2 >= 0 && intValue2 < 9) {
         class_1735 slot = MinecraftClientAccess39.getPlayer(mc).field_7498.method_7611(computeInt2(intValue));
         class_1735 slot2 = mc.field_1724.field_7498.method_7611(computeInt2(intValue2));
         if (slot.field_7871 == mc.field_1724.method_31548() && slot.method_34266() == intValue && slot.method_7681()) {
            ThreadLocalRandom.current().nextInt(17);
            if (slot.method_7674(mc.field_1724)) {
               if (slot2.method_7674(MinecraftClientAccess39.getPlayer(mc))) {
                  if (slot2.method_7680(slot.method_7677()) && slot.method_7680(slot2.method_7677())) {
                     updateState2(MinecraftClientAccess39.getId(slot), intValue2);
                     return true;
                  }
               } else {
                  ThreadLocalRandom.current().nextInt(3);
               }
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public static boolean testInventoryScreen(class_490 inventoryScreen, class_1735 slot, int intValue) {
      if (MinecraftClientAccess39.getPlayer(mc) != null
         && inventoryScreen == mc.field_1755
         && slot != null
         && MinecraftClientAccess39.getPlayer(mc).field_7512 == inventoryScreen.method_17577()
         && ((class_1723)inventoryScreen.method_17577()).method_34255().method_7960()
         && ((class_1723)inventoryScreen.method_17577()).field_7761.contains(slot)
         && intValue >= 0
         && intValue < 9) {
         class_304 keyBinding = mc.field_1690.field_1852[intValue];
         class_306 boundKey = ((KeyBindingAccessor)keyBinding).getBoundKey();
         if (boundKey != null && boundKey.method_1442() != class_307.field_1672 && boundKey.method_1444() >= 0) {
            int code;
            if (boundKey.method_1442() == MinecraftClientAccess39.getKEYSYM()) {
               code = boundKey.method_1444();
            } else {
               code = -1;
            }

            int code2 = code;
            int intValue2 = boundKey.method_1442() == MinecraftClientAccess39.getSCANCODE() ? boundKey.method_1444() : GLFW.glfwGetKeyScancode(code2);
            class_11908 keyInput = new class_11908(code2, intValue2, 0);
            if (keyBinding.method_1417(keyInput) && code2 != 256) {
               if (!MinecraftClientAccess39.getInventoryKey(MinecraftClientAccess39.getOptions(mc)).method_1417(keyInput)) {
                  if (!MinecraftClientAccess39.getDropKey(mc.field_1690).method_1417(keyInput) && !mc.field_1690.field_1831.method_1417(keyInput)) {
                     if (!mc.field_1690.field_1871.method_1417(keyInput)) {
                        for (int intValue3 = 0; intValue3 < intValue; intValue3++) {
                           if (MinecraftClientAccess39.getHotbarKeys(MinecraftClientAccess39.getOptions(mc))[intValue3].method_1417(keyInput)) {
                              ThreadLocalRandom.current().nextInt(17);
                              return false;
                           }
                        }

                        ((HandledScreenAccessor)inventoryScreen).setFocusedSlot(slot);
                        inventoryScreen.method_25404(keyInput);
                        HotbarSelectionManager.updateState6();
                        return true;
                     }

                     ThreadLocalRandom.current().nextInt(15);
                  }
               } else {
                  ThreadLocalRandom.current().nextInt(12);
               }
            }

            return false;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private static boolean testSlot(class_1735 slot) {
      if (slot.field_7874 == 45) {
         return false;
      }

      if (slot.field_7871 == mc.field_1724.method_31548()) {
         int index = slot.method_34266();
         if (index == 40) {
            return false;
         }
      }

      return true;
   }

   public static int computeIntForPredicate2(Predicate predicate) {
      if (mc.field_1724 != null) {
         ThreadLocalRandom.current().nextInt(17);
         if (predicate != null) {
            ThreadLocalRandom.current().nextInt(17);
            int intValue = 0;

            while (!predicate.test(MinecraftClientAccess39.getPlayer(mc).method_31548().method_5438(intValue))) {
               if (++intValue >= 9) {
                  return -1;
               }
            }

            return intValue;
         }
      }

      return -1;
   }

   public static void updateStateForTagKey(class_6862 tagKey) {
      for (byte byteValue = 0; byteValue < Objects.requireNonNull(mc.field_1724).method_31548().method_5439(); byteValue++) {
         class_1799 stack = mc.field_1724.method_31548().method_5438(byteValue);
         if (stack.method_31573(tagKey)) {
            MinecraftClientAccess39.getPlayer(mc).method_31548().method_61496(byteValue);
            break;
         }
      }
   }

   public static int computeInt() {
      return MinecraftClientAccess39.getPlayer(mc) == null ? -1 : MinecraftClientAccess39.getPlayer(mc).method_31548().method_67532();
   }

   public static boolean testItem3(class_1792 item) {
      class_1799 itemStack = computeItemStack();
      return !itemStack.method_7960() && itemStack.method_31574(item);
   }

   private static boolean isOf(class_1792 item, class_1799 itemStack) {
      return itemStack.method_31574(item);
   }

   public static boolean testItem4(class_1792 item) {
      for (byte byteValue = 0; byteValue < Objects.requireNonNull(mc.field_1724).method_31548().method_5439(); byteValue++) {
         class_1799 stack = MinecraftClientAccess39.getPlayer(mc).method_31548().method_5438(byteValue);
         if (stack.method_7909() == item) {
            return true;
         }
      }

      return false;
   }

   public static boolean checkCondition2(int intValue, int intValue2) {
      if (checkCondition3() && intValue >= 0 && intValue < 36 && intValue2 >= 0 && intValue2 < 9 && intValue != intValue2) {
         class_1735 slot = MinecraftClientAccess39.getPlayer(mc).field_7498.method_7611(computeInt2(intValue));
         class_1735 slot2 = mc.field_1724.field_7498.method_7611(computeInt2(intValue2));
         if (MinecraftClientAccess39.getInventory(slot) == mc.field_1724.method_31548() && slot.method_34266() == intValue) {
            ThreadLocalRandom.current().nextInt(8);
            class_1799 stack = slot.method_7677();
            class_1799 stack2 = slot2.method_7677();
            if (stack.method_7960()) {
               if (stack2.method_7960()) {
                  return true;
               }
            } else {
               ThreadLocalRandom.current().nextInt(5);
            }

            if (stack.method_7960() || slot.method_7674(MinecraftClientAccess39.getPlayer(mc)) && slot2.method_7680(stack)) {
               if (!stack2.method_7960()) {
                  if (!slot.method_7680(stack2)) {
                     return false;
                  }

                  if (stack2.method_7947() > slot.method_7676(stack2)) {
                     return false;
                  }
               }

               updateState2(MinecraftClientAccess39.getId(slot), intValue2);
               return true;
            } else {
               return false;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static void updateState(int intValue) {
      updateState4(intValue, 40);
   }

   public static void updateState2(int intValue, int intValue2) {
      if (intValue2 >= 0 && intValue2 < 9) {
         updateState4(intValue, intValue2);
      }
   }

   private InventoryUtils() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }

   public static void updateStateForClass(Class objectValue) {
      for (byte byteValue = 0; byteValue < Objects.requireNonNull(mc.field_1724).method_31548().method_5439(); byteValue++) {
         class_1799 stack = mc.field_1724.method_31548().method_5438(byteValue);
         if (objectValue.isInstance(stack.method_7909())) {
            MinecraftClientAccess39.getPlayer(mc).method_31548().method_61496(byteValue);
            break;
         }
      }
   }

   public static boolean testClass(Class objectValue) {
      for (byte byteValue = 0; byteValue < Objects.requireNonNull(MinecraftClientAccess39.getPlayer(mc)).method_31548().method_5439(); byteValue++) {
         ThreadLocalRandom.current().nextInt(11);
         class_1799 stack = mc.field_1724.method_31548().method_5438(byteValue);
         if (objectValue.isInstance(stack.method_7909())) {
            ThreadLocalRandom.current().nextInt(7);
            return true;
         }
      }

      return false;
   }

   public static class_1799 computeItemStack() {
      return MinecraftClientAccess39.getPlayer(mc) == null ? class_1799.field_8037 : MinecraftClientAccess39.getPlayer(mc).method_6079();
   }

   public static void updateState3(int intValue) {
      if (mc.field_1724 != null && intValue >= 0 && intValue < 9) {
         MinecraftClientAccess39.getPlayer(mc).method_31548().method_61496(intValue);
      }
   }

   private static void updateState4(int intValue, int intValue2) {
      updateStateForSlotActionType(intValue, intValue2, class_1713.field_7791);
   }

   public static void updateState5(int intValue) {
      updateStateForSlotActionType(intValue, 0, MinecraftClientAccess39.getPICKUP());
   }

   public static boolean checkCondition3() {
      if (mc.field_1724 != null
         && mc.field_1761 != null
         && mc.field_1755 == null
         && mc.field_1724.field_7512 == MinecraftClientAccess39.getPlayer(mc).field_7498) {
         if (MinecraftClientAccess39.getPlayer(mc).field_7498.method_34255().method_7960()) {
            if (!mc.field_1724.method_6115()) {
               ThreadLocalRandom.current().nextInt(7);
               return true;
            }
         } else {
            ThreadLocalRandom.current().nextInt(3);
         }
      }

      return false;
   }

   public static int computeIntForPredicate3(Predicate predicate) {
      if (MinecraftClientAccess39.getPlayer(mc) != null && predicate != null) {
         int intValue = 9;
         ThreadLocalRandom.current().nextInt(10);

         while (!predicate.test(mc.field_1724.method_31548().method_5438(intValue))) {
            if (++intValue >= 36) {
               return -1;
            }
         }

         return intValue;
      } else {
         return -1;
      }
   }

   private static void updateStateForSlotActionType(int intValue, int intValue2, class_1713 slotActionType) {
      if (mc.field_1724 != null && MinecraftClientAccess39.getInteractionManager(mc) != null && intValue >= 0) {
         MinecraftClientAccess39.getInteractionManager(mc)
            .method_2906(
               MinecraftClientAccess39.getSyncId(MinecraftClientAccess39.getPlayer(mc).field_7512),
               intValue,
               intValue2,
               slotActionType,
               MinecraftClientAccess39.getPlayer(mc)
            );
         HotbarSelectionManager.updateState6();
      }
   }

   public static int computeInt2(int intValue) {
      return intValue < 9 ? intValue + 36 : intValue;
   }

   public static boolean getBooleanState() {
      return booleanState;
   }

   public static class_1735 computeSlotForHandledScreen(
      class_465 handledScreen, Predicate predicate, double doubleValue, double doubleValue2, boolean booleanValue
   ) {
      if (handledScreen != null && mc.field_1724 != null && predicate != null) {
         HandledScreenAccessor handledScreen2 = (HandledScreenAccessor)handledScreen;
         class_1735 slot22 = null;
         double maxValue = Double.MAX_VALUE;
         int intValue = Integer.MAX_VALUE;

         for (class_1735 slot2 : MinecraftClientAccess39.getSlots(handledScreen.method_17577())) {
            if (testSlot(slot2) && slot2.method_7681() && predicate.test(slot2.method_7677())) {
               if (booleanValue) {
                  ThreadLocalRandom.current().nextInt(8);
                  double doubleValue3 = handledScreen2.getX() + MinecraftClientAccess39.getX(slot2) + 8.0 - doubleValue;
                  double doubleValue4 = handledScreen2.getY() + slot2.field_7872;
                  double doubleValue5 = doubleValue4 + 8.0 - doubleValue2;
                  double doubleValue6 = doubleValue3 * doubleValue3 + doubleValue5 * doubleValue5;
                  if (!(doubleValue6 >= maxValue)) {
                     maxValue = doubleValue6;
                     slot22 = slot2;
                  }
               } else if (slot2.method_34266() < intValue) {
                  intValue = slot2.method_34266();
                  slot22 = slot2;
               }
            }
         }

         return slot22;
      } else {
         return null;
      }
   }

   static {
      byte byteValue;
      if (!InventoryUtils.class.desiredAssertionStatus()) {
         byteValue = 1;
         ThreadLocalRandom.current().nextInt(3);
      } else {
         byteValue = 0;
      }

      booleanState = byteValue != 0;
   }
}
