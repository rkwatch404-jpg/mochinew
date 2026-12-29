package cc.mochi;

import cc.mochi.mixin.HandledScreenAccessor;
import cc.mochi.mixin.KeyBindingAccessor;
import java.util.Objects;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Predicate;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.tags.TagKey;
import com.mojang.blaze3d.platform.InputConstants.Key;
import com.mojang.blaze3d.platform.InputConstants.Type;
import org.lwjgl.glfw.GLFW;

public final class InventoryUtils implements MinecraftAccess {
   static final boolean booleanState;

   public static boolean testItem(int intValue, Item item) {
      if (MinecraftClientAccess39.getPlayer(mc) != null && intValue >= 0 && intValue < 9) {
         ItemStack stack = MinecraftClientAccess39.getPlayer(mc).getInventory().lambda$hasAnyOf$0(intValue);
         if (!stack.lambda$validateStrict$8() && stack.lambda$static$2(item)) {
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
      if (mc.player != null && predicate != null) {
         for (int intValue = 0; intValue < 36; intValue++) {
            if (predicate.test(mc.player.getInventory().lambda$hasAnyOf$0(intValue))) {
               return intValue;
            }

            ThreadLocalRandom.current().nextInt(13);
         }

         return -1;
      } else {
         return -1;
      }
   }

   public static boolean testTagKey(TagKey tagKey) {
      byte byteValue = 0;

      while (byteValue < Objects.requireNonNull(MinecraftClientAccess39.getPlayer(mc)).getInventory().canPlaceItem()) {
         if (MinecraftClientAccess39.getPlayer(mc).getInventory().lambda$hasAnyOf$0(byteValue).lambda$static$2(tagKey)) {
            return true;
         }

         byteValue++;
         ThreadLocalRandom.current().nextInt(13);
      }

      return false;
   }

   public static void updateStateForItem(Item item) {
      byte byteValue = 0;

      while (getBooleanState() || MinecraftClientAccess39.getPlayer(mc) != null) {
         ItemStack stack = MinecraftClientAccess39.getPlayer(mc).getInventory().lambda$hasAnyOf$0(byteValue);
         if (stack.lambda$validateStrict$8()) {
            ThreadLocalRandom.current().nextInt(7);
         } else if (stack.lambda$static$0().equals(item)) {
            MinecraftClientAccess39.getPlayer(mc).getInventory().addResource(byteValue);
            return;
         }

         if (++byteValue >= 9) {
            return;
         }
      }

      throw new AssertionError();
   }

   public static boolean testItem2(Item item) {
      int intValue = computeIntForPredicate2(objectValue -> isOf(item, (ItemStack)objectValue));
      if (intValue == -1) {
         return false;
      }

      mc.player.getInventory().addResource(intValue);
      return true;
   }

   public static boolean checkCondition(int intValue, int intValue2) {
      if (checkCondition3() && intValue >= 9 && intValue < 36 && intValue2 >= 0 && intValue2 < 9) {
         Slot slot = MinecraftClientAccess39.getPlayer(mc).inventoryMenu.findSlot(computeInt2(intValue));
         Slot slot2 = mc.player.inventoryMenu.findSlot(computeInt2(intValue2));
         if (slot.container == mc.player.getInventory() && slot.getContainerSlot() == intValue && slot.hasItem()) {
            ThreadLocalRandom.current().nextInt(17);
            if (slot.tryRemove(mc.player)) {
               if (slot2.tryRemove(MinecraftClientAccess39.getPlayer(mc))) {
                  if (slot2.tryRemove(slot.getItem()) && slot.tryRemove(slot2.getItem())) {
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

   public static boolean testInventoryScreen(InventoryScreen inventoryScreen, Slot slot, int intValue) {
      if (MinecraftClientAccess39.getPlayer(mc) != null
         && inventoryScreen == mc.screen
         && slot != null
         && MinecraftClientAccess39.getPlayer(mc).containerMenu == inventoryScreen.getMenu()
         && ((InventoryMenu)inventoryScreen.getMenu()).getCarried().lambda$validateStrict$8()
         && ((InventoryMenu)inventoryScreen.getMenu()).slots.contains(slot)
         && intValue >= 0
         && intValue < 9) {
         KeyMapping keyBinding = mc.options.keyHotbarSlots[intValue];
         Key boundKey = ((KeyBindingAccessor)keyBinding).getBoundKey();
         if (boundKey != null && boundKey.lambda$new$0() != Type.MOUSE && boundKey.getValue() >= 0) {
            int code;
            if (boundKey.lambda$new$0() == MinecraftClientAccess39.getKEYSYM()) {
               code = boundKey.getValue();
            } else {
               code = -1;
            }

            int code2 = code;
            int intValue2 = boundKey.lambda$new$0() == MinecraftClientAccess39.getSCANCODE() ? boundKey.getValue() : GLFW.glfwGetKeyScancode(code2);
            KeyEvent keyInput = new KeyEvent(code2, intValue2, 0);
            if (keyBinding.lambda$set$1(keyInput) && code2 != 256) {
               if (!MinecraftClientAccess39.getInventoryKey(MinecraftClientAccess39.getOptions(mc)).lambda$set$1(keyInput)) {
                  if (!MinecraftClientAccess39.getDropKey(mc.options).lambda$set$1(keyInput) && !mc.options.keySwapOffhand.lambda$set$1(keyInput)) {
                     if (!mc.options.keyPickItem.lambda$set$1(keyInput)) {
                        for (int intValue3 = 0; intValue3 < intValue; intValue3++) {
                           if (MinecraftClientAccess39.getHotbarKeys(MinecraftClientAccess39.getOptions(mc))[intValue3].lambda$set$1(keyInput)) {
                              ThreadLocalRandom.current().nextInt(17);
                              return false;
                           }
                        }

                        ((HandledScreenAccessor)inventoryScreen).setFocusedSlot(slot);
                        inventoryScreen.nextFocusPath(keyInput);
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

   private static boolean testSlot(Slot slot) {
      if (slot.index == 45) {
         return false;
      }

      if (slot.container == mc.player.getInventory()) {
         int index = slot.getContainerSlot();
         if (index == 40) {
            return false;
         }
      }

      return true;
   }

   public static int computeIntForPredicate2(Predicate predicate) {
      if (mc.player != null) {
         ThreadLocalRandom.current().nextInt(17);
         if (predicate != null) {
            ThreadLocalRandom.current().nextInt(17);
            int intValue = 0;

            while (!predicate.test(MinecraftClientAccess39.getPlayer(mc).getInventory().lambda$hasAnyOf$0(intValue))) {
               if (++intValue >= 9) {
                  return -1;
               }
            }

            return intValue;
         }
      }

      return -1;
   }

   public static void updateStateForTagKey(TagKey tagKey) {
      for (byte byteValue = 0; byteValue < Objects.requireNonNull(mc.player).getInventory().canPlaceItem(); byteValue++) {
         ItemStack stack = mc.player.getInventory().lambda$hasAnyOf$0(byteValue);
         if (stack.lambda$static$2(tagKey)) {
            MinecraftClientAccess39.getPlayer(mc).getInventory().addResource(byteValue);
            break;
         }
      }
   }

   public static int computeInt() {
      return MinecraftClientAccess39.getPlayer(mc) == null ? -1 : MinecraftClientAccess39.getPlayer(mc).getInventory().createInventoryUpdatePacket();
   }

   public static boolean testItem3(Item item) {
      ItemStack itemStack = computeItemStack();
      return !itemStack.lambda$validateStrict$8() && itemStack.lambda$static$2(item);
   }

   private static boolean isOf(Item item, ItemStack itemStack) {
      return itemStack.lambda$static$2(item);
   }

   public static boolean testItem4(Item item) {
      for (byte byteValue = 0; byteValue < Objects.requireNonNull(mc.player).getInventory().canPlaceItem(); byteValue++) {
         ItemStack stack = MinecraftClientAccess39.getPlayer(mc).getInventory().lambda$hasAnyOf$0(byteValue);
         if (stack.lambda$static$0() == item) {
            return true;
         }
      }

      return false;
   }

   public static boolean checkCondition2(int intValue, int intValue2) {
      if (checkCondition3() && intValue >= 0 && intValue < 36 && intValue2 >= 0 && intValue2 < 9 && intValue != intValue2) {
         Slot slot = MinecraftClientAccess39.getPlayer(mc).inventoryMenu.findSlot(computeInt2(intValue));
         Slot slot2 = mc.player.inventoryMenu.findSlot(computeInt2(intValue2));
         if (MinecraftClientAccess39.getInventory(slot) == mc.player.getInventory() && slot.getContainerSlot() == intValue) {
            ThreadLocalRandom.current().nextInt(8);
            ItemStack stack = slot.getItem();
            ItemStack stack2 = slot2.getItem();
            if (stack.lambda$validateStrict$8()) {
               if (stack2.lambda$validateStrict$8()) {
                  return true;
               }
            } else {
               ThreadLocalRandom.current().nextInt(5);
            }

            if (stack.lambda$validateStrict$8() || slot.tryRemove(MinecraftClientAccess39.getPlayer(mc)) && slot2.tryRemove(stack)) {
               if (!stack2.lambda$validateStrict$8()) {
                  if (!slot.tryRemove(stack2)) {
                     return false;
                  }

                  if (stack2.getCount() > slot.getMaxStackSize(stack2)) {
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
      for (byte byteValue = 0; byteValue < Objects.requireNonNull(mc.player).getInventory().canPlaceItem(); byteValue++) {
         ItemStack stack = mc.player.getInventory().lambda$hasAnyOf$0(byteValue);
         if (objectValue.isInstance(stack.lambda$static$0())) {
            MinecraftClientAccess39.getPlayer(mc).getInventory().addResource(byteValue);
            break;
         }
      }
   }

   public static boolean testClass(Class objectValue) {
      for (byte byteValue = 0; byteValue < Objects.requireNonNull(MinecraftClientAccess39.getPlayer(mc)).getInventory().canPlaceItem(); byteValue++) {
         ThreadLocalRandom.current().nextInt(11);
         ItemStack stack = mc.player.getInventory().lambda$hasAnyOf$0(byteValue);
         if (objectValue.isInstance(stack.lambda$static$0())) {
            ThreadLocalRandom.current().nextInt(7);
            return true;
         }
      }

      return false;
   }

   public static ItemStack computeItemStack() {
      return MinecraftClientAccess39.getPlayer(mc) == null ? ItemStack.EMPTY : MinecraftClientAccess39.getPlayer(mc).getOffhandItem();
   }

   public static void updateState3(int intValue) {
      if (mc.player != null && intValue >= 0 && intValue < 9) {
         MinecraftClientAccess39.getPlayer(mc).getInventory().addResource(intValue);
      }
   }

   private static void updateState4(int intValue, int intValue2) {
      updateStateForSlotActionType(intValue, intValue2, ClickType.SWAP);
   }

   public static void updateState5(int intValue) {
      updateStateForSlotActionType(intValue, 0, MinecraftClientAccess39.getPICKUP());
   }

   public static boolean checkCondition3() {
      if (mc.player != null
         && mc.gameMode != null
         && mc.screen == null
         && mc.player.containerMenu == MinecraftClientAccess39.getPlayer(mc).inventoryMenu) {
         if (MinecraftClientAccess39.getPlayer(mc).inventoryMenu.getCarried().lambda$validateStrict$8()) {
            if (!mc.player.isUsingItem()) {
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

         while (!predicate.test(mc.player.getInventory().lambda$hasAnyOf$0(intValue))) {
            if (++intValue >= 36) {
               return -1;
            }
         }

         return intValue;
      } else {
         return -1;
      }
   }

   private static void updateStateForSlotActionType(int intValue, int intValue2, ClickType slotActionType) {
      if (mc.player != null && MinecraftClientAccess39.getInteractionManager(mc) != null && intValue >= 0) {
         MinecraftClientAccess39.getInteractionManager(mc)
            .lambda$startDestroyBlock$1(
               MinecraftClientAccess39.getSyncId(MinecraftClientAccess39.getPlayer(mc).containerMenu),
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

   public static Slot computeSlotForHandledScreen(
      AbstractContainerScreen handledScreen, Predicate predicate, double doubleValue, double doubleValue2, boolean booleanValue
   ) {
      if (handledScreen != null && mc.player != null && predicate != null) {
         HandledScreenAccessor handledScreen2 = (HandledScreenAccessor)handledScreen;
         Slot slot22 = null;
         double maxValue = Double.MAX_VALUE;
         int intValue = Integer.MAX_VALUE;

         for (Slot slot2 : MinecraftClientAccess39.getSlots(handledScreen.getMenu())) {
            if (testSlot(slot2) && slot2.hasItem() && predicate.test(slot2.getItem())) {
               if (booleanValue) {
                  ThreadLocalRandom.current().nextInt(8);
                  double doubleValue3 = handledScreen2.getX() + MinecraftClientAccess39.getX(slot2) + 8.0 - doubleValue;
                  double doubleValue4 = handledScreen2.getY() + slot2.y;
                  double doubleValue5 = doubleValue4 + 8.0 - doubleValue2;
                  double doubleValue6 = doubleValue3 * doubleValue3 + doubleValue5 * doubleValue5;
                  if (!(doubleValue6 >= maxValue)) {
                     maxValue = doubleValue6;
                     slot22 = slot2;
                  }
               } else if (slot2.getContainerSlot() < intValue) {
                  intValue = slot2.getContainerSlot();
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
