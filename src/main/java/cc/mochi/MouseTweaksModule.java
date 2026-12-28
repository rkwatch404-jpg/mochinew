package cc.mochi;

import cc.mochi.mixin.HandledScreenAccessor;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_1713;
import net.minecraft.class_1735;
import net.minecraft.class_1799;
import net.minecraft.class_2371;
import net.minecraft.class_465;

public class MouseTweaksModule extends Module {
   private class_465<?> handledScreen;
   private final BooleanSetting lMBTweakWithoutItemSetting;
   private final BooleanSetting lMBTweakWithItemSetting;
   private final ChoiceSetting wheelScrollDirectionSetting;
   private final BooleanSetting wheelTweakSetting;
   private boolean booleanState;
   private final BooleanSetting rMBTweakSetting = new BooleanSetting("RMB Tweak", true);
   private class_1735 slot;
   private final ChoiceSetting scrollItemScalingSetting;
   private double doubleState;
   private final ChoiceSetting wheelSearchOrderSetting;
   private boolean booleanState2;
   private boolean booleanState3;

   public static void setBooleanState3(MouseTweaksModule mouseTweaksModule, boolean booleanState32) {
      mouseTweaksModule.booleanState3 = booleanState32;
   }

   public static void setDoubleState(MouseTweaksModule mouseTweaksModule, double doubleState2) {
      mouseTweaksModule.doubleState = doubleState2;
   }

   private boolean testHandledScreen(class_465 handledScreen2, class_1735 slot2) {
      int intValue = 0;
      int intValue2 = 0;

      for (class_1735 slot3 : InventorySlotAccess.getSlots(handledScreen2.method_17577())) {
         if (this.testSlot2(slot3) != this.testSlot2(slot2)) {
            if (InventorySlotAccess.getY(slot3) < slot2.field_7872) {
               intValue++;
            } else {
               intValue2++;
            }
         }
      }

      return intValue > intValue2;
   }

   public static void setSlot(MouseTweaksModule mouseTweaksModule, class_1735 slot2) {
      mouseTweaksModule.slot = slot2;
   }

   private List computeListForHandledScreen(class_465 handledScreen2, class_1735 slot2, int intValue) {
      return this.computeListForHandledScreen2(handledScreen2, slot2, intValue, false);
   }

   public boolean testHandledScreen2(class_465 handledScreen2, double doubleValue, double doubleValue2, double doubleValue3) {
      this.updateStateForHandledScreen(handledScreen2);
      class_1735 slot2 = this.invokeGetSlotAt(handledScreen2, doubleValue, doubleValue2);
      if (getWheelTweakSetting(this).isOn() && slot2 != null) {
         double doubleValue32;
         if (getScrollItemScalingSetting(this).equals("Always One")) {
            doubleValue32 = Math.signum(doubleValue3);
         } else {
            doubleValue32 = doubleValue3;
         }

         double doubleValue4 = doubleValue32;
         if (this.doubleState != 0.0 && Math.signum(doubleValue4) != Math.signum(this.doubleState)) {
            setDoubleState(this, 0.0);
         }

         setDoubleState(this, getDoubleState(this) + doubleValue4);
         int doubleState2 = (int)getDoubleState(this);
         setDoubleState(this, this.doubleState - doubleState2);
         if (doubleState2 == 0) {
            return true;
         }

         int intValue2 = doubleState2 < 0 ? 1 : 0;
         int intValue;
         if (!this.wheelScrollDirectionSetting.equals("Position Aware") && !getWheelScrollDirectionSetting(this).equals("Position Aware Inverted")) {
            intValue = 0;
         } else {
            intValue = 1;
         }

         int intValue3 = intValue;
         if (intValue3 != 0 && this.testHandledScreen(handledScreen2, slot2)) {
            intValue2 = intValue2 == 0 ? 1 : 0;
         }

         if (this.wheelScrollDirectionSetting.equals("Inverted") || getWheelScrollDirectionSetting(this).equals("Position Aware Inverted")) {
            intValue2 = intValue2 == 0 ? 1 : 0;
         }

         class_1799 stack = slot2.method_7677();
         if (stack.method_7960()) {
            return true;
         }

         class_1799 cursorStack = handledScreen2.method_17577().method_34255();
         if (!cursorStack.method_7960() && this.testItemStack(stack, cursorStack)) {
            return true;
         }

         if (this.testSlot(slot2)) {
            this.updateStateForHandledScreen8(handledScreen2, slot2, Math.abs(doubleState2), intValue2 != 0, cursorStack);
            return true;
         }

         if (intValue2 != 0) {
            this.updateStateForHandledScreen3(handledScreen2, slot2, Math.abs(doubleState2), cursorStack);
         } else {
            this.updateStateForHandledScreen2(handledScreen2, slot2, Math.abs(doubleState2), cursorStack);
         }

         return true;
      } else {
         return false;
      }
   }

   public MouseTweaksModule() {
      super("Mouse Tweaks", "Adds Mouse Tweaks inventory controls", ModuleCategory.PLAYER);
      this.lMBTweakWithItemSetting = new BooleanSetting("LMB Tweak With Item", true);
      this.lMBTweakWithoutItemSetting = new BooleanSetting("LMB Tweak Without Item", true);
      this.wheelTweakSetting = new BooleanSetting("Wheel Tweak", true);
      this.wheelSearchOrderSetting = new ChoiceSetting("Wheel Search Order", "Last to First", "First to Last", "Last to First");
      String[] stringArray = new String[]{"Normal", "Inverted", "Position Aware", "Position Aware Inverted"};
      this.wheelScrollDirectionSetting = new ChoiceSetting("Wheel Scroll Direction", "Normal", stringArray);
      String[] stringArray2 = new String[]{"Proportional", "Always One"};
      this.scrollItemScalingSetting = new ChoiceSetting("Scroll Item Scaling", "Proportional", stringArray2);
      Setting[] settingArray = new Setting[]{
         this.rMBTweakSetting,
         this.lMBTweakWithItemSetting,
         this.lMBTweakWithoutItemSetting,
         this.wheelTweakSetting,
         this.wheelSearchOrderSetting,
         this.wheelScrollDirectionSetting,
         this.scrollItemScalingSetting
      };
      this.addSettings(settingArray);
   }

   public static boolean getBooleanState(MouseTweaksModule mouseTweaksModule) {
      return mouseTweaksModule.booleanState;
   }

   @Override
   public void onDisable() {
      this.updateState();
   }

   public static boolean getBooleanState3(MouseTweaksModule mouseTweaksModule) {
      return mouseTweaksModule.booleanState3;
   }

   public static BooleanSetting getLMBTweakWithoutItemSetting(MouseTweaksModule mouseTweaksModule) {
      return mouseTweaksModule.lMBTweakWithoutItemSetting;
   }

   public boolean testHandledScreen3(class_465 handledScreen2, int intValue) {
      if (handledScreen2 != getHandledScreen(this)) {
         return false;
      }

      byte byteValue;
      if (intValue == 0 && getBooleanState3(this) || intValue == 1 && getBooleanState(this)) {
         byteValue = 1;
      } else {
         byteValue = 0;
      }

      byte byteValue2 = byteValue;
      if (intValue == 0) {
         this.booleanState3 = false;
      }

      if (intValue == 1) {
         setBooleanState(this, false);
      }

      return byteValue2 != 0;
   }

   private class_1735 invokeGetSlotAt(class_465 handledScreen2, double doubleValue, double doubleValue2) {
      return ((HandledScreenAccessor)handledScreen2).invokeGetSlotAt(doubleValue, doubleValue2);
   }

   public static void setBooleanState2(MouseTweaksModule mouseTweaksModule, boolean booleanState22) {
      mouseTweaksModule.booleanState2 = booleanState22;
   }

   public static ChoiceSetting getWheelScrollDirectionSetting(MouseTweaksModule mouseTweaksModule) {
      return mouseTweaksModule.wheelScrollDirectionSetting;
   }

   private void updateStateForHandledScreen(class_465 handledScreen2) {
      if (handledScreen2 != getHandledScreen(this)) {
         this.updateState();
         setHandledScreen(this, handledScreen2);
      }
   }

   private class_1735 computeSlotForHandledScreen(class_465 handledScreen2, class_1735 slot2) {
      class_2371 slots = handledScreen2.method_17577().field_7761;
      int intValue = this.wheelSearchOrderSetting.equals("First to Last") ? 0 : slots.size() - 1;
      int intValue2;
      if (getWheelSearchOrderSetting(this).equals("First to Last")) {
         intValue2 = slots.size();
      } else {
         intValue2 = -1;
      }

      int intValue22 = intValue2;
      byte byteValue;
      if (this.wheelSearchOrderSetting.equals("First to Last")) {
         byteValue = 1;
      } else {
         byteValue = -1;
      }

      byte byteValue2 = byteValue;
      class_1799 stack = slot2.method_7677();

      for (int intValue3 = intValue; intValue3 != intValue22; intValue3 += byteValue2) {
         class_1735 slot3 = (class_1735)slots.get(intValue3);
         if (this.testSlot2(slot3) != this.testSlot2(slot2) && slot3.method_7681() && this.testItemStack(stack, slot3.method_7677())) {
            return slot3;
         }
      }

      return null;
   }

   private List computeListForHandledScreen2(class_465 handledScreen2, class_1735 slot2, int intValue, boolean booleanValue) {
      ArrayList arrayList = new ArrayList();
      ArrayList arrayList2 = new ArrayList();
      class_1799 stack = slot2.method_7677();
      int intValue2 = intValue;

      for (class_1735 slot3 : InventorySlotAccess.getSlots(handledScreen2.method_17577())) {
         if (slot3 != slot2 && this.testSlot2(slot3) != this.testSlot2(slot2) && !this.testSlot(slot3)) {
            class_1799 stack2 = slot3.method_7677();
            if (stack2.method_7960()) {
               if (slot3.method_7680(stack)) {
                  ThreadLocalRandom.current().nextInt(14);
                  arrayList2.add(slot3);
               }
            } else if (this.testItemStack(stack, stack2) && stack2.method_7947() < slot3.method_7676(stack2)) {
               arrayList.add(slot3);
               intValue2 -= Math.min(intValue2, slot3.method_7676(stack2) - stack2.method_7947());
               if (intValue2 <= 0) {
                  return arrayList;
               }
            }
         }
      }

      for (class_1735 slot4 : arrayList2) {
         arrayList.add(slot4);
         intValue2 -= Math.min(intValue2, slot4.method_7676(stack));
         if (intValue2 <= 0) {
            break;
         }
      }

      ArrayList arrayList3;
      if (booleanValue && intValue2 > 0) {
         arrayList3 = null;
      } else {
         arrayList3 = arrayList;
      }

      return arrayList3;
   }

   public static ChoiceSetting getWheelSearchOrderSetting(MouseTweaksModule mouseTweaksModule) {
      return mouseTweaksModule.wheelSearchOrderSetting;
   }

   public static void setBooleanState(MouseTweaksModule mouseTweaksModule, boolean booleanState4) {
      mouseTweaksModule.booleanState = booleanState4;
   }

   private boolean testSlot(class_1735 slot2) {
      String simpleName = slot2.getClass().getSimpleName();
      if (!simpleName.contains("Result")) {
         ThreadLocalRandom.current().nextInt(14);
         if (!simpleName.contains("Output")) {
            return false;
         }
      }

      ThreadLocalRandom.current().nextInt(10);
      return true;
   }

   public static BooleanSetting getWheelTweakSetting(MouseTweaksModule mouseTweaksModule) {
      return mouseTweaksModule.wheelTweakSetting;
   }

   public static BooleanSetting getRMBTweakSetting(MouseTweaksModule mouseTweaksModule) {
      return mouseTweaksModule.rMBTweakSetting;
   }

   private void updateStateForHandledScreen2(class_465 handledScreen2, class_1735 slot2, int intValue, class_1799 itemStack) {
      class_1799 stack = slot2.method_7677();
      int intValue2 = slot2.method_7676(stack) - stack.method_7947();
      int intValue3 = Math.min(intValue, intValue2);

      while (intValue3 > 0) {
         int count = 10;
         ThreadLocalRandom.current().nextInt(3);
         class_1735 slot3 = this.computeSlotForHandledScreen(handledScreen2, slot2);
         if (slot3 == null) {
            return;
         }

         class_1799 stack2 = slot3.method_7677();
         if (!slot2.method_7680(stack2)) {
            return;
         }

         if (!itemStack.method_7960() && !slot3.method_7680(itemStack)) {
            return;
         }

         byte var18;
         if (!itemStack.method_7960()) {
            var18 = 1;
         } else {
            var18 = 0;
         }

         int count3 = var18;
         byte byteValue = 1;
         if (itemStack.method_7960()) {
            var18 = stack2.method_7947();
            if (var18 == 1) {
               byteValue = 0;
            }
         }

         this.updateStateForHandledScreen4(handledScreen2, slot3, byteValue, class_1713.field_7790);
         int count2 = handledScreen2.method_17577().method_34255().method_7947();
         int intValue4 = Math.min(count2, intValue3);
         if (intValue4 == count2) {
            this.updateStateForHandledScreen4(handledScreen2, slot2, 0, InventorySlotAccess.getPICKUP());
         } else {
            for (int intValue5 = 0; intValue5 < intValue4; intValue5++) {
               this.updateStateForHandledScreen6(handledScreen2, slot2);
            }
         }

         intValue3 -= intValue4;
         int intValue6 = !handledScreen2.method_17577().method_34255().method_7960() ? 1 : 0;
         if (count3 != 0 || intValue6 != 0) {
            byte byteValue2;
            if (count3 != 0 && intValue6 != 0) {
               byteValue2 = 1;
            } else {
               byteValue2 = 0;
            }

            byte byteValue22 = byteValue2;
            this.updateStateForHandledScreen4(handledScreen2, slot3, byteValue22, class_1713.field_7790);
         }
      }
   }

   private void updateState() {
      this.handledScreen = null;
      this.slot = null;
      setBooleanState3(this, false);
      setBooleanState(this, false);
      setBooleanState2(this, false);
      this.doubleState = 0.0;
   }

   private boolean testItemStack(class_1799 itemStack, class_1799 itemStack2) {
      return itemStack.method_7960() || itemStack2.method_7960() || class_1799.method_31577(itemStack, itemStack2);
   }

   private void updateStateForHandledScreen3(class_465 handledScreen2, class_1735 slot2, int intValue, class_1799 itemStack) {
      class_1799 stack = slot2.method_7677();
      if (!itemStack.method_7960()) {
         if (this.testItemStack(stack, itemStack)) {
            return;
         }

         ThreadLocalRandom.current().nextInt(17);
      } else {
         ThreadLocalRandom.current().nextInt(11);
      }

      if (itemStack.method_7960() || slot2.method_7680(itemStack)) {
         List list = this.computeListForHandledScreen(handledScreen2, slot2, intValue);
         if (!list.isEmpty()) {
            byte byteValue;
            if (!itemStack.method_7960()) {
               byteValue = 1;
            } else {
               byteValue = 0;
            }

            byte byteValue2 = byteValue;
            byte var16 = 1;
            byte byteValue3 = 1;
            if (itemStack.method_7960() && stack.method_7947() <= intValue) {
               byteValue3 = 0;
            }

            this.updateStateForHandledScreen4(handledScreen2, slot2, byteValue3, InventorySlotAccess.getPICKUP());
            int intValue2 = Math.min(intValue, handledScreen2.method_17577().method_34255().method_7947());
            class_1799 cursorStack = handledScreen2.method_17577().method_34255();

            for (class_1735 slot3 : list) {
               int intValue3 = Math.min(intValue2, slot3.method_7676(cursorStack) - slot3.method_7677().method_7947());

               for (int intValue4 = 0; intValue4 < intValue3; intValue4++) {
                  this.updateStateForHandledScreen6(handledScreen2, slot3);
               }

               intValue2 -= intValue3;
               if (intValue2 <= 0) {
                  break;
               }
            }

            int intValue5 = !handledScreen2.method_17577().method_34255().method_7960() ? 1 : 0;
            if (byteValue2 != 0 || intValue5 != 0) {
               if (byteValue2 != 0 && intValue5 != 0) {
                  var16 = 1;
               } else {
                  var16 = 0;
               }

               byte byteValue4 = var16;
               this.updateStateForHandledScreen4(handledScreen2, slot2, byteValue4, InventorySlotAccess.getPICKUP());
            }
         }
      }
   }

   private void updateStateForHandledScreen4(class_465 handledScreen2, class_1735 slot2, int intValue, class_1713 slotActionType) {
      if (slot2 != null) {
         ThreadLocalRandom.current().nextInt(5);
         if (InventorySlotAccess.getPlayer(mc) != null && InventorySlotAccess.getInteractionManager(mc) != null) {
            InventorySlotAccess.getInteractionManager(mc)
               .method_2906(
                  InventorySlotAccess.getSyncId(handledScreen2.method_17577()), InventorySlotAccess.getId(slot2), intValue, slotActionType, mc.field_1724
               );
            return;
         }
      }
   }

   public void updateStateForHandledScreen5(class_465 handledScreen2, double doubleValue, double doubleValue2, int intValue) {
      this.updateStateForHandledScreen(handledScreen2);
      setSlot(this, this.invokeGetSlotAt(handledScreen2, doubleValue, doubleValue2));
      class_1799 cursorStack = handledScreen2.method_17577().method_34255();
      if (intValue == 0) {
         setBooleanState3(this, cursorStack.method_7960() && (this.lMBTweakWithItemSetting.isOn() || this.lMBTweakWithoutItemSetting.isOn()));
      } else if (intValue == 1) {
         byte byteValue;
         label42: {
            if (!cursorStack.method_7960()) {
               if (getRMBTweakSetting(this).isOn()) {
                  byteValue = 1;
                  break label42;
               }

               byteValue = 19;
               ThreadLocalRandom.current().nextInt(14);
            }

            byteValue = 0;
         }

         setBooleanState(this, byteValue != 0);
         setBooleanState2(this, false);
      }
   }

   public static double getDoubleState(MouseTweaksModule mouseTweaksModule) {
      return mouseTweaksModule.doubleState;
   }

   private void updateStateForHandledScreen6(class_465 handledScreen2, class_1735 slot2) {
      this.updateStateForHandledScreen4(handledScreen2, slot2, 1, InventorySlotAccess.getPICKUP());
   }

   public static void setHandledScreen(MouseTweaksModule mouseTweaksModule, class_465 handledScreen2) {
      mouseTweaksModule.handledScreen = handledScreen2;
   }

   public static class_465<?> getHandledScreen(MouseTweaksModule mouseTweaksModule) {
      return mouseTweaksModule.handledScreen;
   }

   private boolean testSlot2(class_1735 slot2) {
      return InventorySlotAccess.getPlayer(mc) != null && slot2.field_7871 == InventorySlotAccess.getPlayer(mc).method_31548();
   }

   public static ChoiceSetting getScrollItemScalingSetting(MouseTweaksModule mouseTweaksModule) {
      return mouseTweaksModule.scrollItemScalingSetting;
   }

   private void updateStateForHandledScreen7(class_465 handledScreen2, class_1735 slot2) {
      if (slot2 != null) {
         class_1799 cursorStack = handledScreen2.method_17577().method_34255();
         if (!cursorStack.method_7960()) {
            ThreadLocalRandom.current().nextInt(7);
            class_1799 stack = slot2.method_7677();
            if (!this.testSlot(slot2) && slot2.method_7680(cursorStack)) {
               if (!stack.method_7960() && !this.testItemStack(stack, cursorStack)) {
                  return;
               }

               ThreadLocalRandom.current().nextInt(16);
               if (stack.method_7947() >= slot2.method_7676(cursorStack)) {
                  return;
               }

               this.updateStateForHandledScreen6(handledScreen2, slot2);
               return;
            }
         }
      }
   }

   private void updateStateForHandledScreen8(class_465 handledScreen2, class_1735 slot2, int intValue, boolean booleanValue, class_1799 itemStack) {
      class_1799 stack = slot2.method_7677();
      if (booleanValue || !itemStack.method_7960()) {
         if (itemStack.method_7960() || slot2.method_7680(itemStack)) {
            if (!itemStack.method_7960()) {
               for (int intValue2 = 0; intValue2 < intValue; intValue2++) {
                  this.updateStateForHandledScreen4(handledScreen2, slot2, 0, class_1713.field_7790);
               }
            } else {
               for (int intValue3 = 0; intValue3 < intValue; intValue3++) {
                  int count = stack.method_7947();
                  List list = this.computeListForHandledScreen2(handledScreen2, slot2, count, true);
                  if (list == null) {
                     return;
                  }

                  this.updateStateForHandledScreen4(handledScreen2, slot2, 0, InventorySlotAccess.getPICKUP());

                  for (int intValue4 = 0; intValue4 < list.size(); intValue4++) {
                     ThreadLocalRandom.current().nextInt(12);
                     class_1735 slot3 = (class_1735)list.get(intValue4);
                     if (intValue4 == list.size() - 1) {
                        this.updateStateForHandledScreen4(handledScreen2, slot3, 0, InventorySlotAccess.getPICKUP());
                     } else {
                        ThreadLocalRandom.current().nextInt(12);
                        int intValue5 = slot3.method_7676(slot3.method_7677()) - slot3.method_7677().method_7947();

                        for (int intValue6 = 0; intValue6 < intValue5; intValue6++) {
                           this.updateStateForHandledScreen6(handledScreen2, slot3);
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public boolean testHandledScreen4(class_465 handledScreen2, double doubleValue, double doubleValue2, int intValue, int intValue2) {
      this.updateStateForHandledScreen(handledScreen2);
      if (intValue != 0 && intValue != 1) {
         return false;
      }

      class_1735 slot2 = this.invokeGetSlotAt(handledScreen2, doubleValue, doubleValue2);
      if (slot2 == this.slot) {
         return getBooleanState(this);
      }

      class_1735 slot3 = this.slot;
      setSlot(this, slot2);
      class_1799 cursorStack = handledScreen2.method_17577().method_34255();
      if (getBooleanState(this) && intValue == 1 && !this.booleanState2) {
         setBooleanState2(this, true);
         this.updateStateForHandledScreen6(handledScreen2, slot3);
      }

      if (slot2 == null) {
         return false;
      }

      if (intValue == 1) {
         if (!this.booleanState) {
            return false;
         }

         this.updateStateForHandledScreen7(handledScreen2, slot2);
         return true;
      } else {
         if (intValue != 0 || !getBooleanState3(this)) {
            return false;
         }

         if (!cursorStack.method_7960()) {
            if (this.lMBTweakWithItemSetting.isOn()) {
               if (slot2.method_7681()) {
                  class_1799 stack = slot2.method_7677();
                  if (this.testItemStack(stack, cursorStack) && cursorStack.method_7947() + stack.method_7947() <= cursorStack.method_7914()) {
                     this.updateStateForHandledScreen4(handledScreen2, slot2, 0, InventorySlotAccess.getPICKUP());
                     if (!this.testSlot(slot2)) {
                        this.updateStateForHandledScreen4(handledScreen2, slot2, 0, InventorySlotAccess.getPICKUP());
                     }

                     return true;
                  }

                  return false;
               }

               ThreadLocalRandom.current().nextInt(12);
            }

            return false;
         } else if (getLMBTweakWithoutItemSetting(this).isOn() && (intValue2 & 1) != 0 && slot2.method_7681()) {
            this.updateStateForHandledScreen4(handledScreen2, slot2, 0, class_1713.field_7794);
            return true;
         } else {
            return false;
         }
      }
   }
}
